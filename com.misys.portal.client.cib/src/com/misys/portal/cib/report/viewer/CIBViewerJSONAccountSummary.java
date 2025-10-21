package com.misys.portal.cib.report.viewer;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

import org.apache.commons.collections.map.HashedMap;
import org.apache.commons.lang.StringUtils;
import org.apache.turbine.util.uri.TurbineURI;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cib.report.processor.cc.CRDSummaryInputSource;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.report.AggregateRecord;
import com.misys.portal.report.Column;
import com.misys.portal.report.GroupInfo;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Parameter;
import com.misys.portal.report.ParameterCounterCurrency;
import com.misys.portal.report.Record;
import com.misys.portal.report.processor.Cell;
import com.misys.portal.report.processor.Columns;
import com.misys.portal.report.processor.GroupNode;
import com.misys.portal.common.tools.UXUtils;
import com.misys.portal.report.candidate.Candidate;
import com.misys.portal.report.processor.List;
import com.misys.portal.report.processor.ProcessorNode;
import com.misys.portal.report.viewer.ViewerJSON;
import com.misys.portal.report.viewer.ViewerJSONAccountSummary;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.common.StaticAccountTnxSet;

/**
 * @author Sangeetha
 */
public class CIBViewerJSONAccountSummary extends ViewerJSON
{
	private static final String STATIC_ACCOUNT_MASTER = "StaticAccountMaster";
	private static final String CREDIT_CARD_FLAG = "XXXXXX";
	private static final Logger LOG = LoggerFactory.getLogger(CIBViewerJSONAccountSummary.class);

	private static final String ACCOUNT_ATTR_DISP_FOR_PDF = "accountName";
	private static final String ACTION = "action";
	
	JSONArray exportItemsFormat = new JSONArray();

	private static final String OTHER_BANK = "N081_05";
	
	private static final String ACCOUNT_STATEMENT = "account_statement";

	private static final String ACCOUNT_NO = "account_no";

	Map<String, JSONObject> accountRecordPairs = new HashedMap();

	ParameterCounterCurrency parameterCurrency = new ParameterCounterCurrency();

	BigDecimal aggregateLedgerBalance = BigDecimal.ZERO, aggregateAvailableBalance = BigDecimal.ZERO, aggregateReservedBalance = BigDecimal.ZERO,
			principalAmount = BigDecimal.ZERO, ZERO_VALUE = BigDecimal.ZERO;

	BigDecimal outstandingAmount = BigDecimal.ZERO;

	private String currentAccountNickname = "", currentAccountId = "", currentEntity = "",
			currentAccount = "", currentAccCurrency = "";

	private static final String CREDIT_CARD_ACCT_TYPE = "06";
	
	private final ArrayList<String> currencies = new ArrayList<String>();

	private Map<String, Integer> columnIndexStore = null;

	public CIBViewerJSONAccountSummary()
	{}
	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.report.viewer.ViewerJSON#visit(com.misys.portal.report.processor.Cell) *
	 * Updating balances with balances received from B/O
	 */
	@Override
	public Object visit(Cell node)
	{
		LOG.info("visit method start");
		String content = node.getValue();
		boolean isRealTimeValue = false;
		String sourceCurrency = this.currentAccCurrency;
		try
		{
			String ownerBank = this.user.getOwnerBankAbbvname();
			if (!this.accountRecordPairs.isEmpty()
					&& (this.accountRecordPairs.get(this.currentAccount) != null))
			{
				isRealTimeValue = true;
				sourceCurrency = (this.accountRecordPairs.get(this.currentAccount))
						.getString("ACCOUNT_CURRENCY");
			}
			// Display blank for no-balance accounts, while display zero for zero-balance accounts,
			// regardless if decimal or non-decimal currency.
			if ("RunningStatement@LedgerBalance@amt".equals(node.getColumn().getName()))
			{
				// initialize to zero
				BigDecimal amount = new BigDecimal(0);
				LOG.debug(
						"currentAccCurrency is >>> "
								+ this.currentAccCurrency
									+ " content >>> "
									+ content);
				if (isRealTimeValue)
				{
					amount = new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
							.getString("LEDGER_BALANCE"));
					content = ConvertTools
							.bigDecimalToAmountString(amount, sourceCurrency, this.language);
					// Log.info(getClass(), "isRealTimeValue is set to TRUE, amount is = " + amount);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						amount = new BigDecimal(content);
						content = ConvertTools
								.bigDecimalToAmountString(amount, sourceCurrency, this.language);
					}
					else
					{
						// set content to blank so that in screen will display as blank instead of
						// displaying zero this is to identify separately between a zero balance
						// (displayed as zero) and an account with no balance record (displayed as blank)
						// content = "";
						content = "";
					}
				}
				LOG.debug(
						"currentAccount is >>> "
								+ this.currentAccount
									+ " with ledger balance AFTER >>> "
									+ content);
			}
			else if ("RunningStatement@AvailableBalance@amt".equals(node.getColumn().getName()))
			{
				// initialize to zero
				BigDecimal amount = new BigDecimal(0);
				LOG.debug(
						"currentAccCurrency is >>> "
								+ this.currentAccCurrency
									+ " content >>> "
									+ content);
				if (isRealTimeValue)
				{
					amount = new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
							.getString("AVAILABLE_BALANCE"));
					content = ConvertTools
							.bigDecimalToAmountString(amount, sourceCurrency, this.language);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						amount = new BigDecimal(content);
						content = ConvertTools
								.bigDecimalToAmountString(amount, sourceCurrency, this.language);
					}
					else
					{
						content = content = new BigDecimal(0).toString();;
					}
				}
				LOG.debug(
						"currentAccount is >>> "
								+ this.currentAccount
									+ " with avail balance AFTER >>> "
									+ content);
			}
			else if ("RunningStatement@ReservedBalance@amt".equals(node.getColumn().getName()))
			{
				// initialize to zero
				BigDecimal amount = new BigDecimal(0);
				LOG.debug(
						"currentAccCurrency is >>> "
								+ this.currentAccCurrency
									+ " content >>> "
									+ content);
				if (isRealTimeValue)
				{
					amount = new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
							.getString("RESERVED_BALANCE"));
					content = ConvertTools
							.bigDecimalToAmountString(amount, sourceCurrency, this.language);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						amount = new BigDecimal(content);
						content = ConvertTools
								.bigDecimalToAmountString(amount, sourceCurrency, this.language);
					}
					else
					{
						content = content = new BigDecimal(0).toString();;
					}
				}
				LOG.debug(
						"currentAccount is >>> "
								+ this.currentAccount
									+ " with reserved balance AFTER >>> "
									+ content);
			}
			
			else if ("RunningStatement@LedgerBalance@convertedAmt".equals(node.getColumn().getName()))
			{
				// Log.info(getClass(), "isRealTimeValue is set to TRUE, amount is = " + amount); Display
				// blank for no-balance accounts, while display zero for zero-balance accounts,
				// regardless if decimal or non-decimal currency initialize to zero
				BigDecimal equivalentLedgerAmt = new BigDecimal(0);
				if (isRealTimeValue)
				{
					equivalentLedgerAmt = CurrencyData.convertAmount(
							new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
									.getString("LEDGER_BALANCE")),
								sourceCurrency,
								this.parameterCurrency.getCurrency(),
								ownerBank);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						equivalentLedgerAmt = new BigDecimal(content);
						this.aggregateLedgerBalance = this.aggregateLedgerBalance
								.add(equivalentLedgerAmt);
						content = (ConvertTools.bigDecimalToAmountString(
								(equivalentLedgerAmt),
									this.parameterCurrency.getCurrency(),
									this.language));
					}
					else
					{
						content = "";
					}
				}
				LOG.debug(
						"currentAccount is >>> "
								+ this.currentAccount
									+ " with ledger converted balance AFTER >>> "
									+ content);
			}
			else if ("RunningStatement@AvailableBalance@convertedAmt".equals(node.getColumn().getName()))
			{
				// initialize to zero
				BigDecimal equivalentAvailableAmt = new BigDecimal(0);
				if (isRealTimeValue)
				{
					equivalentAvailableAmt = CurrencyData.convertAmount(
							new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
									.getString("AVAILABLE_BALANCE")),
								sourceCurrency,
								this.parameterCurrency.getCurrency(),
								ownerBank);
					this.aggregateAvailableBalance = this.aggregateAvailableBalance
							.add(equivalentAvailableAmt);
					content = ConvertTools.bigDecimalToAmountString(
							(equivalentAvailableAmt),
								this.parameterCurrency.getCurrency(),
								this.language);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						equivalentAvailableAmt = new BigDecimal(content);
						this.aggregateAvailableBalance = this.aggregateAvailableBalance
								.add(equivalentAvailableAmt);
						content = ConvertTools.bigDecimalToAmountString(
								(equivalentAvailableAmt),
									this.parameterCurrency.getCurrency(),
									this.language);
					}
					else
					{
						content = new BigDecimal(0).toString(); //If content is empty, make the content to 0, otherwise the amount convert below will throw exception. 
					}
					//equivalentAvailableAmt = new BigDecimal(content);
				}
			}
			
			// if value is 0, don't display anything, otherwise convert to equivalent amount and format
			// the value
			else if ("RunningStatement@ReservedBalance@convertedAmt".equals(node.getColumn().getName()))
			{
				// initialize to zero
				BigDecimal equivalentReservedAmt = new BigDecimal(0);
				if (isRealTimeValue)
				{
					equivalentReservedAmt = CurrencyData.convertAmount(
							new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
									.getString("RESERVED_BALANCE")),
								sourceCurrency,
								this.parameterCurrency.getCurrency(),
								ownerBank);
					this.aggregateReservedBalance = this.aggregateAvailableBalance
							.add(equivalentReservedAmt);
					content = ConvertTools.bigDecimalToAmountString(
							(equivalentReservedAmt),
								this.parameterCurrency.getCurrency(),
								this.language);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						equivalentReservedAmt = new BigDecimal(content);
						this.aggregateReservedBalance = this.aggregateReservedBalance
								.add(equivalentReservedAmt);
						content = ConvertTools.bigDecimalToAmountString(
								(equivalentReservedAmt),
									this.parameterCurrency.getCurrency(),
									this.language);
					}
					else
					{
						content = new BigDecimal(0).toString();
					}
					equivalentReservedAmt = new BigDecimal(content);
				}
			}

			else if ("convertedPrincipal_amount".equals(node.getColumn().getName()))
			{
				// initialize to zero
				BigDecimal equivalentPrincipal_amount = new BigDecimal(0);
				if (isRealTimeValue)
				{
					equivalentPrincipal_amount = CurrencyData.convertAmount(
							new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
									.getString("principal_amount")),
								sourceCurrency,
								this.parameterCurrency.getCurrency(),
								ownerBank);
					this.principalAmount = this.principalAmount.add(equivalentPrincipal_amount);
					content = ConvertTools.bigDecimalToAmountString(
							(equivalentPrincipal_amount),
								this.parameterCurrency.getCurrency(),
								this.language);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						equivalentPrincipal_amount = new BigDecimal(content);
						this.principalAmount = this.principalAmount.add(equivalentPrincipal_amount);
						content = ConvertTools.bigDecimalToAmountString(
								(equivalentPrincipal_amount),
									this.parameterCurrency.getCurrency(),
									this.language);
					}
					else
					{
						content = "";
					}
				}
			}
			else if ("ObjectDataAmount@convertedOutstanding_amount".equals(node.getColumn().getName()))
			{
				// initialize to zero
				BigDecimal equivalentOut_amount = new BigDecimal(0);
				if (isRealTimeValue)
				{
					equivalentOut_amount = CurrencyData.convertAmount(
							new BigDecimal((this.accountRecordPairs.get(this.currentAccount))
									.getString("outstanding_amount")),
								sourceCurrency,
								this.parameterCurrency.getCurrency(),
								ownerBank);
					this.outstandingAmount = this.outstandingAmount.add(equivalentOut_amount);
					content = ConvertTools.bigDecimalToAmountString(
							(equivalentOut_amount),
								this.parameterCurrency.getCurrency(),
								this.language);
				}
				else
				{
					if (!StringUtils.isEmpty(content))
					{
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "GROUPING_SEPARATOR")
												.trim()).intValue()),
									"");
						content = content.replace(
								String.valueOf(
										(char) new Integer(Localization
												.getGTPString(this.language, "DECIMAL_SEPARATOR")
												.trim()).intValue()),
									String.valueOf(ConvertTools.INTERNAL_DIGIT_DECIMAL_DELIMITER));
						equivalentOut_amount = new BigDecimal(content);
						this.outstandingAmount = this.outstandingAmount.add(equivalentOut_amount);
						content = ConvertTools.bigDecimalToAmountString(
								(equivalentOut_amount),
									this.parameterCurrency.getCurrency(),
									this.language);
					}
					else
					{
						content = "";
					}
				}
			}
			if (BusinessCodes.N034_YES.equals(node.getColumn().getAbbreviation()))
			{
				if ((content != null) && (content.length() > ABBREVIATED_COLUMN_LENGTH))
				{
					content = content.substring(0, ABBREVIATED_COLUMN_LENGTH) + ABBREVIATION_SYMBOL;
				}
			}
			else if ("UserAccount@EntityAccount@nick_name".equals(node.getColumn().getName()))
			{
				this.currentAccountNickname = content;
			}
			else if (this.user.getEntities().isEmpty() && "nickname".equals(node.getColumn().getName()))
			{
				this.currentAccountNickname = content;
			}
			else if ("account_id".equals(node.getColumn().getName()))
			{
				this.currentAccountId = content;
			}
			else if ("UserAccount@EntityAccount@entity@abbv_name".equals(node.getColumn().getName()))
			{
				this.currentEntity = content;
			}
			else if (TechnicalResourceProvider.CUR_CODE.equals(node.getColumn().getName()))
			{
				this.currencies.add(content);
			}
		}
		catch (Exception e)
		{
			GTPException.log(" Error while updating cell values) ", e);
		}
		Map value = new HashMap();
		value.put(node.getColumn().getName(), content);
		LOG.info("visit method end");
		return value;
	}

	@Override
	public Object visit(Record node)
	{
		if (columnIndexStore == null)
		{
			columnIndexStore = node.getCellIndices();
		}


		// TODO Refactor all this! This breaks if we change the order of the columns
		// in the listdef xml!
		String test = ((Cell) node.getChild(0)).getValue();
				
		int accountId = 0;
		
//		accountId = Integer.parseInt(((Cell) node.getChild(9)).getValue());
		this.currentAccount =((Cell) node.getChild(columnIndexStore.get(ACCOUNT_NO))).getValue();
		try
		{
			this.currentAccCurrency =((Cell) node.getChild(columnIndexStore.get("cur_code"))).getValue();
		}
		catch (Exception e)
		{
			LOG.info("Currency Error "+e.toString());

		}
		

		String account_types_show_details_only = DefaultResourceProvider.getResource("ACCOUNT_STATEMENT_SHOW_DETAILS");
		String[] accountTypesShowDetailsOnly = StringUtils.split(account_types_show_details_only, ",");
		java.util.List<String> accountTypesShowDetailsOnlyList = null;
		if (accountTypesShowDetailsOnly != null)
		{
			accountTypesShowDetailsOnlyList = Arrays.asList(accountTypesShowDetailsOnly);
		}
		JSONObject item = (JSONObject) super.visit(node);
		if(test.contains(CREDIT_CARD_FLAG)){
			try
			{
				accountId = Integer.parseInt(((Cell) node.getChild(6)).getValue());	
				String ent = CRDSummaryInputSource.getEntityID(Integer.toString(accountId));
				this.currentEntity = ent; 
			}
			catch (Exception e)
			{
				// TODO: handle exception
			}
			
		}else{
			accountId =Integer.parseInt(((Cell) node.getChild(columnIndexStore.get("account_id"))).getValue());
		}
//		Log.info(ViewerJSONAccountSummary.class,"FK"+test);
		String permissionGroup = this.user.getCompany_abbv_name() + "/";
		Integer entityId = null;
		if (this.user.hasEntities() && StringUtils.isNotEmpty(this.currentEntity))
		{
			Entity entity = this.user.getEntity(this.currentEntity);
			entityId = entity.getEntity_id().getValue();
			permissionGroup = permissionGroup + entity.getAbbv_name().getValue();
		}
		try
		{
			if (GTPSecurityCheck.hasPermission(
					this.user.getACL(),
						PermissionsResourceProvider.AB_CURRENT_ACCOUNT_STATEMENT_ACCESS,
						permissionGroup))
			{
				String generateHRef = item.getString("acct_name");
				// Check view statement property of the user account
				UserAccountSet userAccounts = ((GTPUser) this.runData.getUser()).getAccounts();
				ArrayList<String> viewStmt = (ArrayList<String>) userAccounts
						.getAccountProperties(accountId, entityId, UserAccountSet.ViewSTMT);
				Account currentAccountObj = userAccounts.getAccounts().get(accountId);
				String acctType = currentAccountObj.getAccount_type().getValue();
				if ((entityId == null) && (viewStmt == null))
				{
					if ((accountTypesShowDetailsOnlyList != null)
							&& (!accountTypesShowDetailsOnlyList.isEmpty())
								&& accountTypesShowDetailsOnlyList.contains(acctType))
					{
						generateHRef = "<a href=\"javascript:misys.openAccountDetails("
								+ accountId
									+ ")\">"
									+ item.getString("acct_name")
									+ "</a>";
					}
				}
				else if ((viewStmt != null)
						&& (viewStmt.size() > 0)
							&& viewStmt.get(0).equals(BusinessCodes.N034_YES))
				{
					if ((accountTypesShowDetailsOnlyList != null)
							&& (!accountTypesShowDetailsOnlyList.isEmpty())
								&& accountTypesShowDetailsOnlyList.contains(acctType))
					{
						// generate a link to the popup for those acctTypes
						generateHRef = "<a href=\"javascript:misys.openAccountDetails("
								+ accountId
									+ ")\">"
									+ item.getString("acct_name")
									+ "</a>";
					}
					else
					{
						// Generate link to account statements if the user has permission to view the
						// statements for this account
						TurbineURI uri = new TurbineURI(EngineContext.getServerData());
						if(acctType.equals(CREDIT_CARD_ACCT_TYPE)){
							uri.addQueryData("operation", "LIST_CC_STATEMENT");
						}else{
							uri.addQueryData("operation", "LIST_STATEMENTS");
						}
						
//						uri.addQueryData("operation", "LIST_STATEMENTS");
						uri.addQueryData("featureid", this.currentAccountId);
						uri.addQueryData("entity", this.currentEntity);
						// Setting parameters to start the statement in the current month settings
						Calendar calFirstDay = Calendar.getInstance();
						calFirstDay.set(Calendar.DAY_OF_MONTH, 1);
						String monthStart = ConvertTools
								.timestampToDateString(new Timestamp(calFirstDay.getTimeInMillis()));
						String monthStartIso = ConvertTools
								.timestampToIsoDateString(new Timestamp(calFirstDay.getTimeInMillis()));
						uri.addQueryData("currentmonthstart", monthStart);
						uri.addQueryData("create_date", monthStartIso);
						uri.addQueryData("stmtrange", 3);
						Calendar calYesterday = Calendar.getInstance();
						calYesterday.add(Calendar.DATE, -1);
						String yesterday = ConvertTools
								.timestampToDateString(new Timestamp(calYesterday.getTimeInMillis()));
						uri.addQueryData("yesterday", yesterday);
						Calendar calToday = Calendar.getInstance();
						String today = ConvertTools
								.timestampToDateString(new Timestamp(calToday.getTimeInMillis()));
						String todayIso = ConvertTools
								.timestampToIsoDateString(new Timestamp(calToday.getTimeInMillis()));
						uri.addQueryData("create_date2", todayIso);
						uri.addQueryData("today", today);
						Calendar calPreviousMonth = Calendar.getInstance();
						calPreviousMonth.add(Calendar.MONTH, -1);
						calPreviousMonth.set(Calendar.DATE, 1);
						String previousMonthStart = ConvertTools.timestampToDateString(
								new Timestamp(calPreviousMonth.getTimeInMillis()));
						calPreviousMonth
								.set(Calendar.DATE, calPreviousMonth.getActualMaximum(Calendar.DATE));
						String previousMonthEnd = ConvertTools.timestampToDateString(
								new Timestamp(calPreviousMonth.getTimeInMillis()));
						uri.addQueryData("previousmonthstart", previousMonthStart);
						uri.addQueryData("previousmonthend", previousMonthEnd);
						uri.setScreen("AccountBalanceScreen");
						generateHRef = "<a href="
								+ uri.getRelativeLink()
									+ ">"
									+ item.getString("acct_name")
									+ "</a>";
					}
				}
				// For output format (excluding the generated href)
				String acctName = item.getString("acct_name");
				if ((this.currentAccountNickname != null)
						&& !"".equalsIgnoreCase(this.currentAccountNickname.trim()))
				{
					acctName = acctName + "\n" + this.currentAccountNickname;
					generateHRef = generateHRef + "<br>" + this.currentAccountNickname;
				}
				item.put(ACCOUNT_ATTR_DISP_FOR_PDF, acctName);
				// Add the generated uri along with account nickname in the account name field
				item.put("acct_name", generateHRef);
			}
			else
			{
				String acctName = item.getString("acct_name");
				if ((this.currentAccountNickname != null)
						&& "".equalsIgnoreCase(this.currentAccountNickname.trim()))
				{
					acctName = acctName + "\n" + this.currentAccountNickname;
				}
				item.put(ACCOUNT_ATTR_DISP_FOR_PDF, acctName);
			}
		}
		catch (JSONException e)
		{
			LOG.error("Could not set nickname for account " + this.currentAccount);
		}
		catch (Exception e)
		{
			LOG.error(
					"Error while checking permission "
							+ PermissionsResourceProvider.AB_CURRENT_ACCOUNT_STATEMENT_ACCESS
								+ " for user"
								+ this.user.getFirstName()
								+ " "
								+ this.user.getLastName());
		}
		return item;
	}

	/**
	 * Populate hashmap in rundata with data we need to display in the export(pdf/csv)
	 *
	 * @param items
	 */
	private void PopulateSummaryDataForExport(JSONArray items)
	{
		// Format the json in the way we want to see in the output format if account summary is exported.
		// * By default when any new field it would be available in PDF/CSV, if you wish not to display *
		// then remove it from row data. However if the rowdata contains field name containing '@' then *
		// make sure u replace it empty charater, in other cases no need to make any entry * TODO the
		// below way of removing '@' keyword can be generalized automatically where we need not * have to
		// add new entries manually
		JSONArray exportItemsData = new JSONArray();
		for (int i = 0; i < items.length(); i++)
		{
			try
			{
				JSONObject rowData = new JSONObject(items.get(i).toString());
				if (rowData.has("RunningStatement@LedgerBalance@amt"))
				{
					rowData.put(
							"RunningStatement@LedgerBalance@amt".replace("@", ""),
								rowData.get("RunningStatement@LedgerBalance@amt"));
					rowData.remove("RunningStatement@LedgerBalance@amt");
				}
				if (rowData.has("RunningStatement@AvailableBalance@amt"))
				{
					rowData.put(
							"RunningStatement@AvailableBalance@amt".replace("@", ""),
								rowData.get("RunningStatement@AvailableBalance@amt"));
					rowData.remove("RunningStatement@AvailableBalance@amt");
				}
				if (rowData.has("RunningStatement@ReservedBalance@amt"))
				{
					rowData.put(
							"RunningStatement@ReservedBalance@amt".replace("@", ""),
								rowData.get("RunningStatement@ReservedBalance@amt"));
					rowData.remove("RunningStatement@ReservedBalance@amt");
				}
				if (rowData.has("RunningStatement@LedgerBalance@convertedAmt"))
				{
					rowData.put(
							"RunningStatement@LedgerBalance@convertedAmt".replace("@", ""),
								rowData.get("RunningStatement@LedgerBalance@convertedAmt"));
					rowData.remove("RunningStatement@LedgerBalance@convertedAmt");
				}
				if (rowData.has("RunningStatement@AvailableBalance@convertedAmt"))
				{
					rowData.put(
							"RunningStatement@AvailableBalance@convertedAmt".replace("@", ""),
								rowData.get("RunningStatement@AvailableBalance@convertedAmt"));
					rowData.remove("RunningStatement@AvailableBalance@convertedAmt");
				}
				if (rowData.has("RunningStatement@ReservedBalance@convertedAmt"))
				{
					rowData.put(
							"RunningStatement@ReservedBalance@convertedAmt".replace("@", ""),
								rowData.get("RunningStatement@ReservedBalance@convertedAmt"));
					rowData.remove("RunningStatement@ReservedBalance@convertedAmt");
				}
				rowData.remove("RunningStatement@AvailableBalance@value_date");
				rowData.remove("acct_name");
				rowData.remove("owner_type");
				rowData.remove("branch_no");
				rowData.remove("bank_id");
				//rowData.remove("account_no");
				rowData.remove("account_id");
				rowData.remove("useraccount@context_key");
				rowData.remove("useraccount@context_value");
				rowData.remove("account_id");
				//rowData.remove("UserAccount@EntityAccount@entity@abbv_name");
				if (rowData.has("UserAccount@EntityAccount@entity@abbv_name"))
				{
					rowData.put(
							"UserAccount@EntityAccount@entity@abbv_name".replace("@", ""),
								rowData.get("UserAccount@EntityAccount@entity@abbv_name"));
					rowData.remove("UserAccount@EntityAccount@entity@abbv_name");
				}

				rowData.remove("UserAccount@EntityAccount@nick_name");
				rowData.remove("_row_type");
				rowData.remove("acct_name_uri");
				if (rowData.has("ObjectDataAmount@outstanding_amount"))
				{
					rowData.put(
							"ObjectDataAmount@outstanding_amount".replace("@", ""),
								rowData.get("ObjectDataAmount@outstanding_amount"));
					rowData.remove("ObjectDataAmount@outstanding_amount");
				}
				if (rowData.has("ObjectDataAmount@convertedOutstanding_amount"))
				{
					rowData.put(
							"ObjectDataAmount@convertedOutstanding_amount".replace("@", ""),
								rowData.get("ObjectDataAmount@convertedOutstanding_amount"));
					rowData.remove("ObjectDataAmount@convertedOutstanding_amount");
				}
				exportItemsData.put(rowData);
				try
				{
					// group aggregates
					if (rowData.has("group-0"))
					{
						JSONObject aggregateRow = new JSONObject();
						aggregateRow.put("aggregate-0", rowData.get("group-0"));
						rowData.remove("group-0");
						if (rowData.has("group-1"))
						{
							aggregateRow.put("aggregate-1", rowData.get("group-1"));
							rowData.remove("group-1");
						}
						if (rowData.has("group-2"))
						{
							aggregateRow.put("aggregate-2", rowData.get("group-2"));
							rowData.remove("group-2");
						}
						exportItemsData.put(aggregateRow);
					}
				}
				catch (JSONException e)
				{
					LOG.debug("[ViewerJSONAccountSummary] - No Aggregates found");
				}
			}
			catch (JSONException e)
			{
				GTPException.log(
						CIBViewerJSONAccountSummary.class + "Failed to format data for output format",
							e);
			}
		}
		String inMemoryField = "in_memory_export";
		// Appending the report id to the name of the in memory structure This allows the summary export
		// portlet to identify multiple structures to export
		if (this.listDef.getReportId() != null)
		{
			inMemoryField = inMemoryField + "." + this.getListDef().getReportId();
		}
		this.runData.getUser()
				.getTempStorage()
				.put(inMemoryField, new JSONArray().put(exportItemsData).put(this.exportItemsFormat));
	}
	
	public Object visit(GroupNode node)
	{
		this.aggregateLedgerBalance = BigDecimal.ZERO;
		this.aggregateAvailableBalance = BigDecimal.ZERO;
		this.aggregateReservedBalance = BigDecimal.ZERO;
		this.principalAmount = BigDecimal.ZERO;
		GroupInfo groupInfo = node.getGroupInfo();
		String layoutposition = "";
		if (groupInfo.column != null)
		{
			// content of the group, the last record will contain a group separator with summary if any
			// and aggregate(s) summary if any
			ArrayList items = new ArrayList();
			try
			{
				ProcessorNode lastRecord = null;
				String aggregateSummary = "";
				JSONObject aggregates = new JSONObject();
				for (Iterator ite = node.iterator(); ite.hasNext();)
				{
					lastRecord = (ProcessorNode) ite.next();
					JSONObject item = (JSONObject) lastRecord.accept(this);
					if (item != null)
					{
						String permissionGroup = this.user.getCompany_abbv_name() + "/";
						if (this.user.hasEntities())
						{
							Entity entity = this.user.getEntity(this.currentEntity);
							
							//YLA 292 being
							
							LOG.info("entity: "+this.currentEntity);
							LOG.info("permissionGroup : "+this.user.getCompany_abbv_name());
							try {
								if(entity.getAbbv_name()==null) {
									LOG.warn("Entity is null");	
								}else {
									//end 
									permissionGroup = permissionGroup + entity.getAbbv_name().getValue();
									}
							} catch(Exception e ) {
								LOG.warn("Entity is null");	
							}
							
						}
						// check if the entity has permission if not, don't display values
						boolean hasPermission = (GTPSecurityCheck.hasPermission(
								this.user.getACL(),
									PermissionsResourceProvider.AB_CURRENT_ACCOUNT_SUMMARY_ACCESS,
									permissionGroup));
						// if line is an aggregate, add it to the correct column or generate a summary
						if ((items.size() > 0) && (lastRecord instanceof AggregateRecord))
						{
							// test if aggregate is displayed in a specific column
							if (item.has("colName"))
							{
								// save in which column the value has to be displayed
								aggregates.put(
										item.getString("colName"),
											hasPermission == true ? item.get("value") : "");
							}
							else
							{
								// add the aggregate summary to the group summary
								aggregateSummary += "<br>"
										+ item.get("name")
											+ ' '
											+ item.get("value")
											+ item.get("extra");
							}
						}
						else
						{
							if (!hasPermission)
							{
								item.put("RunningStatement@AvailableBalance@convertedAmt", "");
								item.put("RunningStatement@AvailableBalance@amt", "");
								item.put("RunningStatement@LedgerBalance@amt", "");
								item.put("RunningStatement@ReservedBalance@amt", "");
								item.put("convertedPrincipal_amount", "");
								item.put("ObjectDataAmount@convertedOutstanding_amount", "");
							}
							items.add(item);
						}
					}
				}
				// add sub row to the last record to prevent this summary to be displayed at the end of
				// each page if the group contains more than one page, we try to load one more record,
				// see: GetJSONData.java: list.pageSize = Integer.parseInt(count) + 1; check both items
				// size and lastRecord because lastRecord may be a global aggregate only which is added
				// later in visit(List)
				if ((items.size() > 0) && (lastRecord != null))
				{
					// generate the group summary from optional group title and aggregate(s) summary
					String value = null;
					if (groupInfo.getLocalizationKey() != null)
					{
						value = Localization.getFormattedString(
								this.language,
									groupInfo.getLocalizationKey(),
									new Object[]
									{ this.parameterCurrency, groupInfo.getColumnValue(),
											this.currentEntity });
					}
					else
					{
						value = groupInfo.getColumnValue();
					}
					if (aggregateSummary.length() > 0)
					{
						if ((value == null) && (aggregateSummary.length() > 4))
						{
							value = aggregateSummary.substring(4);
						}
						else
						{
							value += aggregateSummary;
						}
					}
					JSONObject lastItem = (JSONObject) items.get(items.size() - 1);
					lastItem.put(ROW_TYPE, 2);
					lastItem.put("_group_id", this.groupId);
					lastItem.put("group-0", value == null ? "&nbsp;" : value);
					// if aggregates is not empty, it means we need to add values to specific column
					if (aggregates.length() > 0)
					{
						// We first need to map column names to the grid layout like in
						// ViewerDojo#visit(List) initialize sub row with all columns to later span
						// columns together all null entries will be spanned together at the end
						JSONObject[] subrow = new JSONObject[this.displayedColumns.size()];
						subrow[0] = lastItem;
						// for each aggregate, find in which column it is displayed and add it to the
						// subrow
						for (Iterator ite = aggregates.keys(); ite.hasNext();)
						{
							String name = (String) ite.next();
							// find in which column this aggregate is displayed
							int j = this.displayedColumns.get(name);
							if ((j > 0) && (j < subrow.length))
							{
								subrow[j] = new JSONObject().put("value", aggregates.get(name));
							}
						}
						// subrows now contains group summary and aggregates, remove columns that are
						// spanned together and insert empty columns if needed the group summary can be
						// spanned
						boolean spannableCol = true;
						int colIndex = 1;
						for (int i = 1; i < subrow.length; i++)
						{
							// append 0 if node has no value
							layoutposition = layoutposition.concat("0");
							// the column does not contain anything
							if (subrow[i] == null)
							{
								// check if the previous column span it or not
								if (!spannableCol)
								{
									spannableCol = true;
									lastItem.put("group-" + colIndex++, "&nbsp;");
								}
							}
							else // the column contains an aggregate
							{
								// append 1 for every node with value
								layoutposition = layoutposition.concat("1");
								spannableCol = false;
								lastItem.put("group-" + colIndex++, subrow[i].get("value"));
							}
						}
						lastItem.put("_layout", layoutposition);
					}
				}
			}
			catch (JSONException e)
			{
				GTPException gtpException = new GTPException(this.runData, "JSonException", e);
				return gtpException.toECS(this.language, "ERROR_MSG_GLOBAL_SUBMIT");
			}
			return items;
		}
		else
		{
			// no grouping, this is the root group
			ArrayList items = new ArrayList();
			for (Iterator ite = node.iterator(); ite.hasNext();)
			{
				Object object = ((ProcessorNode) ite.next()).accept(this);
				if (object != null)
				{
					items.add(object);
				}
			}
			return items;
		}
	}
	@Override
	public Object visit(Columns node)
	{
		this.displayedColumns = new HashMap<String, Integer>();
		for (int i = 0; i < node.getChildren().size(); i++)
		{
			this.displayedColumns.put((String) node.getChild(i).accept(this), i);
			Column column = (Column) node.getChild(i);
			if (!column.isHidden())
			{
				try
				{
					JSONObject object = new JSONObject();
					// Append currency to label in converted amounts
					if ("RunningStatement@AvailableBalance@convertedAmt".equals(column.getName())
							|| "RunningStatement@LedgerBalance@convertedAmt".equals(column.getName())
							|| "RunningStatement@ReservedBalance@convertedAmt".equals(column.getName())
								|| "convertedPrincipal_amount".equals(column.getName())
								|| "ObjectDataAmount@convertedOutstanding_amount"
										.equals(column.getName()))
					{
						ParameterCounterCurrency localParameterCurrency = new ParameterCounterCurrency();
						Parameter currrencyToView = (Parameter) this.listDef.getParameters()
								.get("account_ccy");
						Parameter export_list = (Parameter) this.listDef.getParameters()
								.get("export_list");
						// Get the parameter currency for equivalent amount
						if ((this.listDef.getParameters().get("account_ccy") != null)
								&& !"".equals(currrencyToView.getValue()))
						{
							localParameterCurrency.setCurrency(currrencyToView.getValue());
						}
						else
						{
							localParameterCurrency.setCurrency(super.user.getCur_code());
						}
						String equivalentCurrencyName = "";
						if ((export_list != null) && export_list.getValue().equals("screen"))
						{
							equivalentCurrencyName = SecurityUtils
									.encodeHTML(column.getLocalizedName(this.language))
									+ " ("
										+ localParameterCurrency
										+ ") ";
						}
						else
						{
							equivalentCurrencyName = column.getLocalizedName(this.language)
									+ " ("
										+ localParameterCurrency
										+ ") ";
						}
						object.put("column_label", equivalentCurrencyName);
					}
					else
					{
						object.put("column_label", column.getLocalizedName(this.language));
					}
					object.put("column_alignment", column.align);
					object.put("column_order", i + 1);
					object.put("column_width", column.width);
					if (!column.getName().toString().equalsIgnoreCase("acct_name"))
					{
						object.put("column_name", column.getName().toString().replace("@", ""));
					}
					else
					{
						/*
						 * Account name is specially handled since its used as Hyperlink, However its not
						 * dependenton the localazation value and uses local variable for linking value
						 * to the column
						 */
						object.put("column_name", ACCOUNT_ATTR_DISP_FOR_PDF);
					}
					this.exportItemsFormat.put(object);
				}
				catch (JSONException e)
				{
					GTPException.log(
							ViewerJSONAccountSummary.class
									+ "Failed to store formatting details of column: "
										+ node.getName(),
								e);
				}
			}
		}
		return null;
	}
	@Override
	public Object visit(List node)
	{
		JSONArray items = new JSONArray();
		for (Iterator ite = node.iterator(); ite.hasNext();)
		{
			ArrayList child = (ArrayList) ((ProcessorNode) ite.next()).accept(this);
			if (child != null)
			{
				for (Iterator ite2 = child.iterator(); ite2.hasNext();)
				{
					items.put(ite2.next());
				}
			}
		}
		// if global aggregates exist, add one more sub row
		if ((items.length() > 0)
				&& this.listDef.isAggregated()
					&& (this.listDef.getAggregates().size() > 0)
					&& (this.globalAggregates.length() > 0))
		{
			try
			{
				JSONObject lastItem = (JSONObject) items.get(items.length() - 1);
				JSONObject[] subrow = new JSONObject[this.displayedColumns.size()];
				subrow[0] = lastItem;
				lastItem.put(AGGREGATE_0, "");
				if (lastItem.has(ROW_TYPE))
				{
					lastItem.put(ROW_TYPE, lastItem.getInt(ROW_TYPE) + 2);
				}
				else
				{
					lastItem.put(ROW_TYPE, 3);
				}
				// for each aggregate, find in which column it is displayed and add it to the subrow
				for (int i = 0; i < this.globalAggregates.length(); i++)
				{
					JSONObject aggregate = this.globalAggregates.getJSONObject(i);
					// find in which column this aggregate is displayed
					int j = 0;
					String name = aggregate.getString("colName");
					lastItem.put("aggregateColumnName-" + i, name);
					if (name.length() > 0)
					{
						j = this.displayedColumns.get(name);
					}
					if ((j > 0) && (j < subrow.length))
					{
						subrow[j] = new JSONObject().put("value", aggregate.get("value"));
						// if an aggregate has a description in the list, display it as summary TODO:
						// what about if multiple aggregates have description
						if (aggregate.has("name") && (aggregate.getString("name").length() > 0))
						{
							lastItem.put(AGGREGATE_0, aggregate.getString("name"));
						}
					}
					else
					{
						// aggregate is not displayed into a column, add it to the aggregate summary
						String aggregateSummary = lastItem.getString(AGGREGATE_0);
						if (aggregateSummary.length() > 0)
						{
							aggregateSummary += "<br>";
						}
						aggregateSummary += aggregate.getString("name")
								+ ' '
									+ aggregate.get("value")
									+ aggregate.get("extra");
						lastItem.put(AGGREGATE_0, aggregateSummary);
					}
				}
				// subrows now contains group summary and aggregates, remove columns that are spanned
				// together and insert empty columns if needed the group summary can be spanned
				boolean spannableCol = true;
				int colIndex = 1;
				for (int i = 1; i < subrow.length; i++)
				{
					// the column does not contain anything
					if (subrow[i] == null)
					{
						// check if the previous column span it or not
						if (!spannableCol)
						{
							spannableCol = true;
							lastItem.put("aggregate-" + colIndex++, "&nbsp;");
						}
					}
					else // the column contains an aggregate
					{
						spannableCol = false;
						lastItem.put("aggregate-" + colIndex++, subrow[i].get("value"));
					}
				}
			}
			catch (JSONException e)
			{
				GTPException gtpException = new GTPException(this.runData, "JSSOException", e);
				return gtpException.toECS(this.language, "ERROR_MSG_GLOBAL_SUBMIT");
			}
		}
		PopulateSummaryDataForExport(items);
		return items;
	}

	/**
	 * To set the parameter currency and call the B/O
	 */
	@Override
	public Object visit(ListDef node)
	{
		super.globalAggregates = new JSONArray();
		JSONObject list = new JSONObject();
		JSONArray items = new JSONArray();
		Parameter currrencyToView = (Parameter) node.getParameters().get("account_ccy");
		try
		{
			// Get the parameter currency for equivalent amount
			if ((node.getParameters().get("account_ccy") != null)
					&& !"".equals(currrencyToView.getValue()))
			{
				this.parameterCurrency.setCurrency(SecurityUtils.encodeHTML(currrencyToView.getValue()));
			}
			else
			{
				this.parameterCurrency.setCurrency(super.user.getCur_code());
			}
			for (Iterator ite = node.iterator(); ite.hasNext();)
			{
				Object child = ((ProcessorNode) ite.next()).accept(this);
				if (// skip null nodes
				child != null)
				{
					list.put("items", child);
					items = (JSONArray) child;
				}
			}
			list.put("label", "label");
			// Must tell how many rows are returned: numRows
			list.put("numRows", node.numberOfRows);
			if (StringUtils.isNotBlank(node.amountBalanceColumnName))
			{
				list.put("amtBalanceColumnName", node.amountBalanceColumnName);
			}
			GTPRunData data = (GTPRunData) this.listDef.getRunData();
			if ((data.getParameters().getString("screen") != null && !data.getParameters().getString("screen").equals("AccountBalanceScreen"))
                    || data.getParameters().getString("screen") == null) {
			    for (int i = 0; i < node.getCandidate().size(); i++)
			    {
			        Candidate as = (Candidate) node.getCandidate().get(i);
			        String name = as.getName();
			        if (name.equalsIgnoreCase(ACCOUNT_STATEMENT))
			        {
			            setInMemoryStatementData(items);
			        } else if (name.equalsIgnoreCase(STATIC_ACCOUNT_MASTER) && TechnicalResourceProvider.YES.equalsIgnoreCase(node.isLockedbyBankCheck))
			        {
						try
						{
							items = StaticAccountTnxSet.updateTnxDetailsInMasterAccounts(items, this.language,data);
						}
						catch (Exception e)
						{
							LOG.error("Failed to update tnx details in master accounts", e);
						}
			        }
			    }
			}
			this.runData.getUser().getTempStorage().put("CurrenciesList", this.currencies);
		}
		catch (JSONException e)
		{
			GTPException.log(" Error  while visiting Listdef node) ", e);
		}
		return list;
	}
	/**
	 * Formats the json data and stores in memory, used by Output format
	 *
	 * @param items
	 */
	private void setInMemoryStatementData(JSONArray items)
	{
		Hashtable storage = this.runData.getUser().getTempStorage();
		removeFromTempStorage(storage, "in_memory_statement_export");
		JSONArray exportItemsData = new JSONArray();
		for (int i = 0; i < items.length(); i++)
		{
			try
			{
				JSONObject rowData = new JSONObject(items.get(i).toString());
				if (rowData.has("line@description"))
				{
					String desc = rowData.get("line@description") == null ? ""
							: (String) rowData.get("line@description");
					desc = desc.replace("<br>", "\n");
					rowData.put("line@description".replace("@", ""), desc);
					rowData.remove("line@description");
				}
				if (rowData.has("line@reference_1"))
				{
					rowData.put("line@reference_1".replace("@", ""), rowData.get("line@reference_1"));
					rowData.remove("line@reference_1");
				}
				if (rowData.has("line@cust_ref_id"))
				{
					rowData.put("line@cust_ref_id".replace("@", ""), rowData.get("line@cust_ref_id"));
					rowData.remove("line@cust_ref_id");
				}
				if (rowData.has("line@bo_ref_id"))
				{
					rowData.put("line@bo_ref_id".replace("@", ""), rowData.get("line@bo_ref_id"));
					rowData.remove("line@bo_ref_id");
				}
				if (rowData.has("line@value_date"))
				{
					rowData.put("line@value_date".replace("@", ""), rowData.get("line@value_date"));
					rowData.remove("line@value_date");
				}
				if (rowData.has("line@supplementary_details"))
				{
					rowData.put(
							"line@supplementary_details".replace("@", ""),
								rowData.get("line@supplementary_details"));
					rowData.remove("line@supplementary_details");
				}
				if (rowData.has("line@tnx_type"))
                {
                        rowData.put(
                                        "line@tnx_type".replace("@", ""),
                                                rowData.get("line@tnx_type"));
                        rowData.remove("line@tnx_type");
                }
				if (rowData.has("line@cheque_number"))
				{
					rowData.put(
							"line@cheque_number".replace("@", ""),
								rowData.get("line@cheque_number"));
					rowData.remove("line@cheque_number");
				}
				if (rowData.has("line@branch_teller"))
				{
					rowData.put(
							"line@branch_teller".replace("@", ""),
								rowData.get("line@branch_teller"));
					rowData.remove("line@branch_teller");
				}
				for (int x = 1; x <= 7; x++)
				{
					String columnName = "line@reference_" + x;
					String exportColumnName = "Reference" + x;
					if (rowData.has(columnName))
					{
						// References 3-7
						rowData.put(exportColumnName, rowData.get(columnName));
						rowData.remove(columnName);
					}
					else
					{
						rowData.put(exportColumnName, "");
					}
				}
				if (rowData.has("line@deposit"))
				{
					rowData.put("line@deposit".replace("@", ""), rowData.get("line@deposit"));
					rowData.remove("line@deposit");
				}
				if (rowData.has("line@withdrawal"))
				{
					rowData.put("line@withdrawal".replace("@", ""), rowData.get("line@withdrawal"));
					rowData.remove("line@withdrawal");
				}
				if (rowData.has("line@statement_id"))
				{
					rowData.put("line@statement_id".replace("@", ""), rowData.get("line@statement_id"));
					rowData.remove("line@statement_id");
				}
				if (rowData.has("line@cur_code"))
				{
					rowData.put("line@cur_code".replace("@", ""), rowData.get("line@cur_code"));
				}
				rowData.remove("line@cur_code");
				// Exclusive to Current Accounts
				try
				{
					rowData.put("Timestamp", rowData.get("time"));
					rowData.remove("time");
					rowData.put(
							"line@runbal_booked".replace("@", ""),
								rowData.get("line@runbal_booked"));
					rowData.remove("line@runbal_booked");
					if (rowData.has("line@post_date"))
					{
						rowData.put("line@post_date".replace("@", ""), rowData.get("line@post_date"));
						rowData.remove("line@post_date");
					}
				}
				catch (Exception e)
				{
					LOG.debug("Timestamp/Balance value does not exists");
				}
				// Exclusive to External Accounts
				try
				{
					if (rowData.has("line@post_date"))
					{
						rowData.put("line@post_date".replace("@", ""), rowData.get("line@post_date"));
						rowData.remove("line@post_date");
					}
					if (rowData.has("line@value_date"))
					{
						rowData.put("line@value_date".replace("@", ""), rowData.get("line@value_date"));
						rowData.remove("line@value_date");
					}
				}
				catch (Exception e)
				{
					LOG.debug("Value date/post date does not exist");
				}
				rowData.remove("account@owner_type");
				rowData.remove("account_id");
				rowData.remove("group_id");
				rowData.remove("_row_type");
				if (rowData.has("account@account_no"))
				{
					rowData.put(
							"account@account_no".replace("@", ""),
								rowData.get("account@account_no"));
					rowData.remove("account@account_no");
				}
				rowData.remove("EntityAccount@entity@abbv_name");
				rowData.remove("line@line_id");
				rowData.remove(ACTION);
				rowData.remove("action_uri");
				rowData.remove("account@iso_code");
				exportItemsData.put(rowData);
				try
				{
					// group aggregates
					if (rowData.has("aggregate-0"))
					{
						JSONObject aggregateRow = new JSONObject();
						aggregateRow.put("Aggregate-0", rowData.get("aggregate-0"));
						rowData.remove("aggregate-0");
						if (rowData.has("aggregate-1"))
						{
							aggregateRow.put("Aggregate-1", rowData.get("aggregate-1"));
							rowData.remove("aggregate-1");
						}
						if (rowData.has("aggregate-2"))
						{
							aggregateRow.put("Aggregate-2", rowData.get("aggregate-2"));
							rowData.remove("aggregate-2");
						}
						exportItemsData.put(aggregateRow);
					}
				}
				catch (JSONException e)
				{
					LOG.debug("[ViewerJSONAccountStatement] - No Aggregates found");
				}
			}
			catch (JSONException e)
			{
				LOG.error("Failed to format json data for output format" + e);
			}
			// if external account, then store statement movements data in memory
			try
			{
				JSONObject rowData = new JSONObject(items.get(i).toString());
				String ownerType = null;
				String ownerTypeValue = Localization.getGTPString(this.language, OTHER_BANK);
				if (rowData.has("account@owner_type"))
				{
					ownerType = rowData.get("account@owner_type").toString();
				}
				if ((ownerType != null)
						&& ownerType.equalsIgnoreCase(ownerTypeValue)
							&& (rowData.has("OpeningBalance@value_date")
									|| rowData.has("OpeningBalance@amt")))
				{
					setExternalMovementsData(items);
				}
			}
			catch (JSONException e)
			{
				LOG.error("Failed to format json data for output format" + e);
			}
		}
		this.runData.getUser()
				.getTempStorage()
				.put(
						"in_memory_statement_export",
							new JSONArray().put(exportItemsData).put(this.exportItemsFormat));
		exportItemsData = null;
		this.exportItemsFormat = null;
	}
	
	/**
	 * Stores external account Statement movements in memory
	 *
	 * @param items
	 */
	private void setExternalMovementsData(JSONArray items)
	{
		try
		{
			Hashtable storage = this.runData.getUser().getTempStorage();
			removeFromTempStorage(storage, "in_memory_external_movements");
			JSONArray exportMovementsItemsData = new JSONArray();
			for (int i = 0; i < items.length(); i++)
			{
				JSONObject rowData = new JSONObject(items.get(i).toString());
				if (rowData.has("line@post_date"))
				{
					rowData.put("line@post_date".replace("@", ""), rowData.get("line@post_date"));
				}
				if (rowData.has("OpeningBalance@value_date"))
				{
					rowData.put(
							"OpeningBalance@value_date".replace("@", ""),
								rowData.get("OpeningBalance@value_date"));
				}
				if (rowData.has("OpeningBalance@amt"))
				{
					rowData.put(
							"OpeningBalance@amt".replace("@", ""),
								rowData.get("OpeningBalance@amt"));
				}
				if (rowData.has("ClosingBalance@value_date"))
				{
					rowData.put(
							"ClosingBalance@value_date".replace("@", ""),
								rowData.get("ClosingBalance@value_date"));
				}
				if (rowData.has("ClosingBalance@amt"))
				{
					rowData.put(
							"ClosingBalance@amt".replace("@", ""),
								rowData.get("ClosingBalance@amt"));
				}
				if (rowData.has("AvailableBalance@amt"))
				{
					rowData.put(
							"AvailableBalance@amt".replace("@", ""),
								rowData.get("AvailableBalance@amt"));
				}
				rowData.remove("line@post_date");
				rowData.remove("OpeningBalance@value_date");
				rowData.remove("OpeningBalance@amt");
				rowData.remove("ClosingBalance@value_date");
				rowData.remove("ClosingBalance@amt");
				rowData.remove("AvailableBalance@amt");
				rowData.remove("account_id");
				rowData.remove("account@account_no");
				rowData.remove("EntityAccount@entity@abbv_name");
				rowData.remove("account@owner_type");
				rowData.remove("line@supplementary_details");
				rowData.remove(ACTION);
				rowData.remove("action_uri");
				rowData.remove("account@iso_code");
				if (rowData.has("line@line_id"))
				{
					rowData.put("line@line_id".replace("@", ""), rowData.get("line@line_id"));
				}
				rowData.remove("line@line_id");
				if (rowData.has("line@bo_ref_id"))
				{
					rowData.put("line@bo_ref_id".replace("@", ""), rowData.get("line@bo_ref_id"));
				}
				rowData.remove("line@bo_ref_id");
				if (rowData.has("line@reference_5"))
				{
					rowData.put("line@reference_5".replace("@", ""), rowData.get("line@reference_5"));
				}
				rowData.remove("line@reference_5");
				if (rowData.has("line@reference_4"))
				{
					rowData.put("line@reference_4".replace("@", ""), rowData.get("line@reference_4"));
				}
				rowData.remove("line@reference_4");
				if (rowData.has("line@reference_1"))
				{
					rowData.put("line@reference_1".replace("@", ""), rowData.get("line@reference_1"));
				}
				rowData.remove("line@reference_1");
				if (rowData.has("line@reference_3"))
				{
					rowData.put("line@reference_3".replace("@", ""), rowData.get("line@reference_3"));
				}
				rowData.remove("line@reference_3");
				if (rowData.has("line@reference_2"))
				{
					rowData.put("line@reference_2".replace("@", ""), rowData.get("line@reference_2"));
				}
				rowData.remove("line@reference_2");
				if (rowData.has("line@runbal_booked"))
				{
					rowData.put(
							"line@runbal_booked".replace("@", ""),
								rowData.get("line@runbal_booked"));
				}
				rowData.remove("line@runbal_booked");
				if (rowData.has("line@value_date"))
				{
					rowData.put("line@value_date".replace("@", ""), rowData.get("line@value_date"));
				}
				rowData.remove("line@value_date");
				if (rowData.has("line@cust_ref_id"))
				{
					rowData.put("line@cust_ref_id".replace("@", ""), rowData.get("line@cust_ref_id"));
				}
				rowData.remove("line@cust_ref_id");
				if (rowData.has("line@description"))
				{
					rowData.put("line@description".replace("@", ""), rowData.get("line@description"));
				}
				rowData.remove("line@description");
				if (rowData.has("line@withdrawal"))
				{
					rowData.put("line@withdrawal".replace("@", ""), rowData.get("line@withdrawal"));
				}
				rowData.remove("line@withdrawal");
				if (rowData.has("line@deposit"))
				{
					rowData.put("line@deposit".replace("@", ""), rowData.get("line@deposit"));
				}
				rowData.remove("line@deposit");
				if (rowData.has("line@cur_code"))
				{
					rowData.put("line@cur_code".replace("@", ""), rowData.get("line@cur_code"));
				}
				rowData.remove("line@cur_code");
				exportMovementsItemsData.put(rowData);
			}
			this.runData.getUser()
					.getTempStorage()
					.put(
							"in_memory_external_movements",
								new JSONArray().put(exportMovementsItemsData)
										.put(this.exportItemsFormat));
			exportMovementsItemsData = null;
		}
		catch (JSONException e)
		{
			LOG.debug(
					"Failed to format json data for external account statement movements output format"
							+ e);
		}
	}
	
	private void removeFromTempStorage(Hashtable storage, String parameterName)
	{
		// remove all temporary data
		try
		{
			storage.remove(parameterName);
		}
		catch (Exception e)
		{
			LOG.error("Could not remove parameter from memory: " + parameterName, e);
		}
	}
}
