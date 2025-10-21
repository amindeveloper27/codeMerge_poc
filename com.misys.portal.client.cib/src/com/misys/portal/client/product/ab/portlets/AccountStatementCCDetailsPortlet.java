package com.misys.portal.client.product.ab.portlets;

import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.axis2.AxisFault;
import org.apache.commons.collections.map.HashedMap;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.LogFactory;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.Element;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Div;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentStub;
import com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType;
import com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType;
import com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument;
import com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument;
import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.EntityAccountSet;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.portlets.ActionPortlet;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * This portlet is used to display the account details of Credit Card accounts
 */
public class AccountStatementCCDetailsPortlet extends ActionPortlet
{
	private static final Logger LOG =  LoggerFactory.getLogger(AccountStatementCCDetailsPortlet.class);
			
	private static final String AMT = "AMT";

	private static final String CLEAR = "clear";

	private static final String CONTENT = "content";

	private static final String N068 = "N068";

	private static final String TRUE = "true";

	private static final String ACCOUNT_TYPES = "accountTypes";

	private static final String ACCOUNT_STATEMENT_SHOW_DETAILS = "ACCOUNT_STATEMENT_SHOW_DETAILS";

	private static final String BIC_CODE = "bic_code";

	private static final String DATERANGE_PREVIOUS_MONTH = "DATERANGE_PREVIOUS_MONTH";

	private static final String DATERANGE_CURRENT_MONTH = "DATERANGE_CURRENT_MONTH";

	private static final String DATERANGE_PREVIOUS_DAY = "DATERANGE_PREVIOUS_DAY";

	private static final String DATERANGE_CURRENT_DAY = "DATERANGE_CURRENT_DAY";

	private static final String TITLE_KEY = "title_key";

	private static final String ACCOUNT_ID = "account_id";

	private static final String DATETO_LABEL = "DATETO_LABEL";

	private static final String DATEFROM_LABEL = "DATEFROM_LABEL";

	private static final String CREATE_DATE = "create_date";

	private static final String CREATE_DATE2 = "create_date2";

	private static final String ENTITY = "entity";

	private static final String STMTRANGE = "stmtrange";

	private static final String STMT_RANGE = "stmtRange";

	private static final String OWNER_TYPE = "owner_type";

	private static final String PORTLET_ACCOUNT_DETAILS_EXTERNAL_SUMMARY = "PORTLET_ACCOUNT_DETAILS_EXTERNAL_SUMMARY";

	private static final String ACCOUNT_DETAILS_TITLE = "account_details_title";

	private static final String PORTLET_ACCOUNT_DETAILS_SUMMARY = "PORTLET_ACCOUNT_DETAILS_SUMMARY";

	private static final String ACCOUNT_NO2 = "account_no";

	private static final String TOTAL_FLOAT_LABEL = "TOTAL_FLOAT_LABEL";

	private static final String TOTAL_FLOAT = "total_float";

	private static final String AVAILABLE_BALANCE_LABEL = "AVAILABLE_BALANCE_LABEL";

	private static final String AVAILABLE_BALANCE2 = "available_balance";

	private static final String AB_UTILIZED_AMT = "AB_UTILIZED_AMT";

	private static final String UTILISED_AMT = "utilised_amt";

	private static final String LEDGER_BALANCE_LABEL = "LEDGER_BALANCE_LABEL";

	private static final String LEDGER_BALANCE2 = "ledger_balance";

	private static final String AB_GRP_LIMIT = "AB_GRP_LIMIT";

	private static final String GROUP_LIMIT = "group_limit";

	private static final String AB_HELD_AMT = "AB_HELD_AMT";

	private static final String HELD_AMOUNT = "held_amount";

	private static final String ACCOUNT_ACTUAL_BAL = "ACCOUNT_ACTUAL_BAL";

	private static final String ACTUAL_BALANCE = "actual_balance";

	private static final String EXPIRE_RENEW_DATE = "EXPIRE_RENEW_DATE";

	private static final String EXPIRE_RENEWAL_DATE = "expire_renewal_date";

	private static final String CREDIT_LEFT_CC_LABEL = "CREDIT_LEFT_CC_LABEL";

	private static final String CREDIT_LEFT = "credit_left";

	private static final String TOTAL_LIMIT_CC_LABEL = "TOTAL_LIMIT_CC_LABEL";

	private static final String TOTAL_LIMIT = "total_limit";

	private static final String OVERDRAFT_INTEREST_RATE_LABEL = "OVERDRAFT_INTEREST_RATE_LABEL";

	private static final String OVERDRAFT_INTEREST_RATE = "overdraft_interest_rate";

	private static final String OVERDRAFT_FACILITY_LABEL = "OVERDRAFT_FACILITY_LABEL";

	private static final String OVERDRAFT_FACILITY = "overdraft_facility";

	private static final String ACCOUNT_BRANCH_LABEL = "ACCOUNT_BRANCH_LABEL";

	private static final String ACCOUNT_BRANCH = "account_branch";

	private static final String EXPIRY_DATE_LABEL = "EXPIRY_DATE_LABEL";

	private static final String EXPIRY_DATE = "expiry_date";

	private static final String P_S = "p_s";

	private static final String PS_CC_LABEL = "PS_CC_LABEL";

	private static final String CARD_CC_TYPE = "CARD_CC_TYPE";

	private static final String CARD_TYPE = "card_type";

	private static final String AB_CUS_NUMBER_LABEL = "AB_CUS_NUMBER_LABEL";

	private static final String BO_CUST_NUMBER = "bo_cust_number";

	private static final String SEARCH_ENTITY = "SEARCH_ENTITY";

	private static final String IN_MEMORY_DETAILS_EXPORT = "in_memory_details_export";

	private static final String ACCOUNT_CURRENCY = "ACCOUNT_CURRENCY";

	private static final String ACCOUNT_NAME = "ACCOUNT_NAME";

	private static final String ACCOUNT_NO = "ACCOUNT_NO";

	private static final String CREDIT_CARD_LABEL = "CREDIT_CARD_LABEL";

	private static final String CURRENT_DAY = "1";

	private static final String PREVIOUS_DAY = "2";

	private static final String CURRENT_MONTH = "3";

	private static final String PREVIOUS_MONTH = "4";

	private static final String INPUT_DATE_RANGE = "5";

	private static final String EXTERNAL_ACCOUNT = "EXTERNAL ACCOUNT";

	private static final String BALANCE_DETAILS_QUERY = "SELECT a.type, a.amt FROM gtp_account_balance a INNER JOIN gtp_account_statement b ON b.statement_id = a.statement_id WHERE b.account_id = ?";

	private static final String LEDGER_BALANCE = "ledgerBalance";

	private static final String AVAILABLE_BALANCE = "availableBalance";

	private static final String MASKED_CC = "XXXXXXXX";

	private static final String STATUS = "STATUS";

	private static final String FEATUREID = "featureid";

	private static final Object CURRENCY_CHECK = "CUR";

	private static final Object AMOUNT_CHECK = "AMT";

	private static org.apache.commons.logging.Log log = LogFactory.getLog(AccountStatementCCDetailsPortlet.class);

	// accountRecordPair and currentAccount are used by ViewerJSONAccountStatementTD, as statements and
	// details for TD accounts share the same interface call
	public static Map<String, ArrayList<JSONObject>> accountRecordPair = new HashedMap();

	public static Account currentAccount = new Account();

	public static JSONArray jArray;

	// To get the available and Ledger Balance
	public Map getBalance(Account account)
	{
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rset = null;
		Map result = new HashMap();

		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(BALANCE_DETAILS_QUERY);
			stmt.setInt(1, account.getAccount_id().getValue());
			rset = stmt.executeQuery();
			while (rset.next())
			{
				if (rset.getString(1).equals(BusinessCodes.N420_STATEMENT_BALANCE_LEDGER))
				{
					result.put(LEDGER_BALANCE, rset.getString(2));
				}
				else if (rset.getString(1)
						.equals(BusinessCodes.N420_STATEMENT_BALANCE_CLOSING_AVAILABLE))
				{
					result.put(AVAILABLE_BALANCE, rset.getString(2));
				}
				else
				{
					continue;
				}
			}
		}
		catch (Exception e)
		{
			log.error("Unable to retrieve available and ledger balance from account : "
					+ account.getAccount_id().getValue(), e);
		}

		finally
		{

			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception e)
				{
					GTPException.log("Error in closing resource", e);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception e)
			{
				GTPException.log("Error in closing resource", e);
			}
		}
		return result;

	}

	public ConcreteElement getContent(RunData data)
	{
		try
		{
			GTPUser user = (GTPUser) data.getUser();
			String requestedEntity = data.getParameters().get(ENTITY);
			Entity entity = user.getEntity(requestedEntity);
			String permissionGroup;
			if (entity != null)
			{
				permissionGroup = entity.getCompany_abbv_name().getStringValue()
						+ "/"
							+ entity.getAbbv_name().getValue();
			}
			else
			{
				permissionGroup = PermissionsResourceProvider.GTP_DEFAULT_GROUP;
			}
			if (GTPSecurityCheck.hasPermission(
					user.getACL(),
						PermissionsResourceProvider.AB_ACCOUNT_STATEMENT_ACCESS,
						permissionGroup))
			{
				return openAccountStatementDetails(data);
			}
		}
		catch (Exception e)
		{
			GTPException.log("Error while fetching json data) ", e);
		}
		return null;
	}

	@Override
	public Element getTitle(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String title = "";
		data.getParameters().getString(ENTITY);
		data.getParameters().getString(ACCOUNT_NO2);
		String accountOwnerType = data.getParameters().getString(OWNER_TYPE);
		String option = data.getParameters().get(STMT_RANGE);
		SimpleDateFormat dateRangeParser = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat dateRangeFormatter = new SimpleDateFormat("dd MMM yyyy");
		if (data.getParameters().get(STMTRANGE) != null)
		{
			// if external account
			if (BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))
			{
				title = Localization.getGTPString(language, PORTLET_ACCOUNT_DETAILS_EXTERNAL_SUMMARY);
				// Store title in memory for output format
				data.getUser().getTempStorage().put(ACCOUNT_DETAILS_TITLE, title);
				return new ClearElement(title);
			}

			if ((getPortletConfig() != null) && (getPortletConfig().getInitParameter(TITLE_KEY) != null))
			{
				title = Localization.getGTPString(
						language,
							getPortletConfig().getInitParameter(TITLE_KEY));
			}
			else
			{
				title = Localization.getGTPString(language, PORTLET_ACCOUNT_DETAILS_SUMMARY);
			}

			title += " - ";

			if (CURRENT_DAY.equals(option))
			{
				title = title + Localization.getGTPString(language, DATERANGE_CURRENT_DAY);
			}
			else if (PREVIOUS_DAY.equals(option))
			{
				title = title + Localization.getGTPString(language, DATERANGE_PREVIOUS_DAY);
			}
			else if (CURRENT_MONTH.equals(option))
			{
				title = title + Localization.getGTPString(language, DATERANGE_CURRENT_MONTH);
			}
			else if (PREVIOUS_MONTH.equals(option))
			{
				title = title + Localization.getGTPString(language, DATERANGE_PREVIOUS_MONTH);
			}
			else if (INPUT_DATE_RANGE.equals(option))
			{
				String dateFrom = data.getParameters().getString(CREATE_DATE).toString();
				String dateTo = data.getParameters().getString(CREATE_DATE2).toString();
				try
				{
					dateFrom = dateRangeFormatter.format(
							dateRangeParser.parse(data.getParameters().getString(CREATE_DATE)))
							.toString();
					if (((data.getParameters().getString(CREATE_DATE2)) != null)
							&& !("".equals(data.getParameters().getString(CREATE_DATE2))))
					{
						dateTo = dateRangeFormatter.format(
								dateRangeParser.parse(data.getParameters().getString(CREATE_DATE2)))
								.toString();
					}
					else
					{
						dateTo = "";
					}
				}
				catch (Exception e)
				{
					GTPException.log("Error formatting title dates", e);
				}
				title = title
						+ Localization.getGTPString(language, DATEFROM_LABEL)
							+ " "
							+ dateFrom
							+ " "
							+ Localization.getGTPString(language, DATETO_LABEL)
							+ " "
							+ dateTo;
			}
		}
		// Store title in memory for output format
		data.getUser().getTempStorage().put(ACCOUNT_DETAILS_TITLE, title);
		return new ClearElement(title);
	}

	/**
	 * Fetches the Account from account id or account no
	 */
	protected Account getRequestedAccount(RunData data, List accountTypesShowDetailsOnlyList)
	{
		GTPUser user = (GTPUser) data.getUser();
		UserAccountSet userAccounts = user.getAccounts();
		String featureId = data.getParameters().getString(FEATUREID);
		String accountId = data.getParameters().get(ACCOUNT_ID);
		String entity = data.getParameters().get(ENTITY);
		String ownerType = data.getParameters().getString(OWNER_TYPE);
		String bicCode = data.getParameters().getString(BIC_CODE);

		Entity userEntity = user.getEntity(entity);

		Account searchAcct = null;
		// if navigation is from account statement screen, feature id is null
		if (featureId == null)
		{
			// get the account from the input account number
			for (Account acc : userAccounts.getAccounts().values())
			{
				if (((null != accountId) && !"".equals(accountId))
						&& accountId.equals(acc.getAccount_id().getStringValue())
							&& ownerType.equals(acc.getOwner_type().getValue())
							&& ("".equals(bicCode) ? true : bicCode.equals(acc.getIso_code().getValue())))
				{
					if (userEntity != null)
					{

						if (EntityAccountSet.checkEntityHasAccount(
								userEntity.getEntity_id().getValue(),
									acc.getAccount_id().getValue(),
									userAccounts))
						{
							searchAcct = acc;
							break;
						}
					}
					else
					{
						searchAcct = acc;
						break;

					}
				}
			}
		}
		else
		{
			searchAcct = userAccounts.getAccounts().get(Integer.parseInt(featureId));
		}
		if ((accountTypesShowDetailsOnlyList != null)
				&& (!accountTypesShowDetailsOnlyList.isEmpty())
					&& (searchAcct != null))
		{
			if ((accountTypesShowDetailsOnlyList.contains(searchAcct.getAccount_type().getValue())))
			{
				return null;
			}
		}

		return searchAcct;
	}

	/**
	 * To display account details of the requested account
	 * 
	 * @param data
	 * @return element container
	 * @throws Exception
	 */
	protected ConcreteElement openAccountStatementDetails(RunData data) throws Exception
	{
		String urlString = JetspeedResources.getString("CC_CARD_FULFILMENT");
		ESB_CardsFulfilmentStub cardStub = null;
		String expiryDate = null;
		String limit = null;
		String ps = null;
		String totalLimit = null;
		String creditLeft = null;
		String cardType = null;
		String accountNo = data.getParameters().getString("account_id");
		if(data.getParameters().getString("account_id") != null){
			accountNo = data.getParameters().getString("account_id");
		}else if(data.getParameters().getString("featureid") != null){
			accountNo = data.getParameters().getString("featureid");
		}
				
		String cardIdent = getIdentNo(accountNo);
		String cardPartyIdent = getCardPartyIdent(accountNo);

		try
		{
			cardStub = new ESB_CardsFulfilmentStub(urlString);
		}
		catch (AxisFault e)
		{
			log.error("Stub Call Failed");
		}
		try
		{
			GTPUser user = (GTPUser) data.getUser();
			String language = user.getLanguage();
			String account_types_show_details_only = DefaultResourceProvider.getResource(ACCOUNT_STATEMENT_SHOW_DETAILS);
			String[] accountTypesShowDetailsOnly = StringUtils.split(
					account_types_show_details_only,
						",");
			data.getParameters().add(ACCOUNT_TYPES, accountTypesShowDetailsOnly);
			// add mt940 for download format
			data.getParameters().setString(BusinessCodes.N031_EXPORT_SWIFT_MSG, TRUE);
			List accountTypesShowDetailsOnlyList = null;
			if (accountTypesShowDetailsOnly != null)
			{
				accountTypesShowDetailsOnlyList = Arrays.asList(accountTypesShowDetailsOnly);
			}
			String searchEntityId = data.getParameters().getString(ENTITY);
			Entity entity = null;

			String k = user.getReference();
			LOG("ref " + k);

			Account account = getRequestedAccount(data, accountTypesShowDetailsOnlyList);			
			if ((account != null) && (data.getParameters().get(STMTRANGE) != null))
			{
				String permissionGroup;
				// check if user has permission to access this list
				if ((searchEntityId != null))
				{
					entity = user.getEntity(searchEntityId);
					permissionGroup = entity.getCompany_abbv_name().getStringValue()
							+ "/"
								+ entity.getAbbv_name().getValue();
				}
				else
				{
					permissionGroup = PermissionsResourceProvider.GTP_DEFAULT_GROUP;
				}
				UserAccountSet userAccounts = user.getAccounts();
				// Check view statement property of the user account
				List<String> viewStmt = userAccounts.getAccountProperties(account.getAccount_id()
						.getValue(), (searchEntityId == null ? null : (user.getEntity(searchEntityId)
						.getEntity_id().getValue())), UserAccountSet.ViewSTMT);
				if ((viewStmt.size() <= 0)
						|| ((viewStmt.size() > 0) && !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
				{
					return null;
				}
				boolean isExternal = BusinessCodes.N081_OTHER_BANK.equals(account.getOwner_type()
						.getValue()) ? true : false;
				/*boolean isDeposit = (BusinessCodes.N068_DEPOSIT_ACCOUNT.equals(account.getAccount_type()
						.getValue()) || BusinessCodes.N068_TERM_DEPOSIT_ACCOUNT.equals(account.getAccount_type()
						.getValue()));*/
				JSONObject jsonAccount = null;
				String accountType = "";

				// Current Day statement not applicable for external accounts
				if (isExternal)
				{
					// Check if user has permission to view current account statements if account
					// is an external current account
					if ((!GTPSecurityCheck.hasPermission(
							user.getACL(),
								PermissionsResourceProvider.AB_EXTERNAL_ACCOUNT_STATEMENT_ACCESS,
								permissionGroup)))
					{
						return null;

					}
				}
				// Limited data, fetched from Db is shown for external accounts, interface not needed.
				if (!isExternal)
				{
					if (BusinessCodes.N068_CURRENT_ACCOUNT.equalsIgnoreCase(account.getType().getValue()))
					{
						// Check if user has permission to view current account statements if account
						// is an internal current account
						if ((!GTPSecurityCheck.hasPermission(
								user.getACL(),
									PermissionsResourceProvider.AB_CURRENT_ACCOUNT_STATEMENT_ACCESS,
									permissionGroup)))
						{
							return null;
						}
					}
					else
					{
						// Must be a deposit account
						if ((accountTypesShowDetailsOnlyList != null)
								&& (!accountTypesShowDetailsOnlyList.isEmpty())
									&& accountTypesShowDetailsOnlyList.contains(account.getType()
											.getValue()))
						{
							// account statement for deposit accounts must be accessed from account
							// summary screen only
							return null;
						}
					}

					accountType = account.getType() == null ? "" : Localization.getDecode(
							language,
								N068,
								account.getType().getValue());

				}
				else
				{
					accountType = EXTERNAL_ACCOUNT;
				}
				String accountCurrency = account.getCur_code().getValue();
				String customerNumber = account.getBo_cust_number().getValue();

				String utilisedAmount = "";
				String heldAmount = "";
				String groupLimit = "";
				String actualBalance = "";
				String expirenewalDate = "";
				String accountNumber = account.getAccount_no().getValue();

				if (account!=null)
				{
					LOG("Credit Card Account Details WebService Start");
					// Credit Card Details Web Service Start

					// com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType.Enum cardType1 = null;

					// Init the request document

					RetrieveCardsFulfilmentRequestDocument cardinfoDoc = RetrieveCardsFulfilmentRequestDocument.Factory.newInstance();

					// Init the request body
					CardSelKeysType retrieveCardsFulfilmentRequest = CardSelKeysType.Factory.newInstance();

					// Init Response Doc
					RetrieveCardsFulfilmentResponseDocument ccResponseDoc = null;

					try
					{
						// Init the soap header

						ProductTypesEnumType.Enum ccCardType = ProductTypesEnumType.Enum.forString("CreditCard");

						retrieveCardsFulfilmentRequest.setCardIdent(cardIdent);
						retrieveCardsFulfilmentRequest.setCardPartyIdent(cardPartyIdent);
						retrieveCardsFulfilmentRequest.setCardType(ccCardType);
						com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
						WebServiceUtil.fillMsgHeader(msgHdr1);
						cardinfoDoc.setRetrieveCardsFulfilmentRequest(retrieveCardsFulfilmentRequest);
						LOG("FK => msgHdr1 = \n" + msgHdr1);
						LOG("FK => cardinfoDoc = \n" + cardinfoDoc);
						LOG("FK => cardStub = \n" + cardStub.toString());
						ccResponseDoc = cardStub.cardsfulfilment(cardinfoDoc, msgHdr1);
						LOG(ccResponseDoc.toString());
						com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType ccResponseDetails = ccResponseDoc.getRetrieveCardsFulfilmentResponse();
						com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType amountType = ccResponseDetails.getTotalLimit();
						totalLimit = amountType.getAmt().toString();
						expiryDate = ccResponseDetails.getExpDt();
						try
						{
							limit = amountCurrency(ccResponseDetails.getTotalLimit(), AMT);
						}
						catch (Exception e)
						{
							log.error("Limit = " + e.toString());
						}

						ps = ccResponseDetails.getOwnerParty();
						try
						{
							creditLeft = amountCurrency(ccResponseDetails.getAvailCred(), AMT);
						}
						catch (Exception e)
						{
							log.error("Credit Left = " + e.toString());
						}

//						
//						ccResponseDetails.getBrand();

					}
					catch (RemoteException e)
					{

						log.error("FKERROR => Credit Card Details = " + e.toString());
						// TODO: handle exception
					}
				}
				cardType = account.getObjectData().getField("cc_card_type").getStringValue();
				String accountName = account.getNickname().getValue();
				String status = account.getActv_flag().getValue();
				if ((accountName == null) || "".equals(accountName.trim()))
				{
					accountName = account.getAcct_name().getValue();
				}
				String companyName = user.getCompany_abbv_name();
				String branch = "";
				String overdraftFacility = "";
				String overdraftInterest = "";
				// changes to externalize the getting balances from the service
				Map balance = getBalance(account);
				String ledgerBalance = balance.get(LEDGER_BALANCE) == null ? "" : balance.get(
						LEDGER_BALANCE).toString();
				String availableBalance = balance.get(AVAILABLE_BALANCE) == null ? "" : balance.get(
						AVAILABLE_BALANCE).toString();
				String totalFloat = "";

				jsonAccount = new JSONObject();

				// adding all account details into json for output format
				if (!user.getEntities().isEmpty())
				{
					jsonAccount.put("ENTITY", searchEntityId);
				}

				jsonAccount.put("COMPANY", companyName);

				String acno = accountNumber.substring(0, 4)
						+ MASKED_CC
							+ accountNumber.substring(12, 16);
				String acName = accountName.replaceAll(accountNumber, acno);
				jsonAccount.put(ACCOUNT_NO, acno);
				jsonAccount.put(ACCOUNT_NAME, acName);
				jsonAccount.put(ACCOUNT_CURRENCY, accountCurrency);
				jsonAccount.put(ACCOUNT_TYPE, accountType);
				jsonAccount.put(
						STATUS,
							status = BusinessCodes.N034_YES.equals(status) ? Localization.getGTPString(
									language,
										"XSL_JURISDICTION_ACTIVE_YES") : Localization.getGTPString(
									language,
										"XSL_JURISDICTION_ACTIVE_NO"));

				if (!"".equals(ledgerBalance))
				{
					ledgerBalance = ConvertTools.bigDecimalToAmountString(
							new BigDecimal(ledgerBalance),
								accountCurrency,
								language);
					jsonAccount.put(LEDGER_BALANCE, ledgerBalance);
				}
				if (!"".equals(availableBalance))
				{
					availableBalance = ConvertTools.bigDecimalToAmountString(new BigDecimal(
							availableBalance), accountCurrency, language);
					jsonAccount.put(AVAILABLE_BALANCE, availableBalance);
				}

				// add JSON into the temporary storage of user to be used for export
				data.getUser()
						.getTempStorage()
						.put(IN_MEMORY_DETAILS_EXPORT, new JSONArray().put(jsonAccount));

				// Constructing the form
				FormFieldRow row;
				Div mainDiv = new Div();
				mainDiv.setClass("column-container");

				Div col1 = new Div();
				Div col2 = new Div();

				col1.setClass("column-wrapper");
				if ((searchEntityId != null) && (!user.getEntities().isEmpty()))
				{
					// Entity
					row = new FormFieldRow("entityName", Localization.getGTPString(
							language,
								SEARCH_ENTITY));
					row.addElement(new Div().addElement(searchEntityId).setClass(CONTENT));
					// col1.addElement(row);
				}

				// AB Customization
				// Customer Number
				row = new FormFieldRow(BO_CUST_NUMBER, Localization.getGTPString(
						language,
							AB_CUS_NUMBER_LABEL));
				row.addElement(new Div().addElement(customerNumber).setClass(CONTENT));
				// col1.addElement(row);

				// Card No
				row = new FormFieldRow(ACCOUNT_NO2, Localization.getGTPString(
						language,
							CREDIT_CARD_LABEL));
				String generateHRef = "<a href=\"javascript:misys.openAccountDetails("
						+ account.getAccount_id().getValue()
							+ ",'"
							+ ((entity != null) && (entity.getEntity_id() != null) ? entity.getEntity_id()
									: "")
							+ "')\">"
							+ acno
							+ "</a>";
				row.addElement(new Div().addElement(generateHRef).setClass(CONTENT));
				col1.addElement(row);

				/*if (isDeposit)
				{
					// Deposit Type
					row = new FormFieldRow("type", Localization.getGTPString(language, "TYPE"));

					row.addElement(new Div().addElement(group).setClass("content"));
					col1.addElement(row);
				}*/
				// Account cur code
				row = new FormFieldRow(CARD_TYPE, Localization.getGTPString(language, CARD_CC_TYPE));
				row.addElement(new Div().addElement(cardType).setClass(CONTENT));
				col1.addElement(row);

				// Status - Active or Inactive
				row = new FormFieldRow(P_S, Localization.getGTPString(language, PS_CC_LABEL));
				row.addElement(new Div().addElement(ps).setClass(CONTENT));
				col1.addElement(row);

				// Expiry Date
				row = new FormFieldRow(EXPIRY_DATE, Localization.getGTPString(
						language,
							EXPIRY_DATE_LABEL));
				row.addElement(new Div().addElement(expiryDate).setClass(CONTENT));
				col1.addElement(row);

				// Account Branch
				if ((!"".equals(branch)))
				{
					row = new FormFieldRow(ACCOUNT_BRANCH, Localization.getGTPString(
							language,
								ACCOUNT_BRANCH_LABEL));

					row.addElement(new Div().addElement(branch).setClass(CONTENT));
					col1.addElement(row);
				}

				// Overdraft Facility
				if ((!"".equals(overdraftFacility)))
				{
					overdraftFacility = ConvertTools.bigDecimalToAmountString(new BigDecimal(
							overdraftFacility), accountCurrency, language);
					row = new FormFieldRow(OVERDRAFT_FACILITY, Localization.getGTPString(
							language,
								OVERDRAFT_FACILITY_LABEL));
					row.addElement(new Div().addElement(overdraftFacility).setClass(CONTENT));
					col1.addElement(row);
				}
				// Overdraft Interest Rate
				if ((!"".equals(overdraftInterest)))
				{
					overdraftInterest = ConvertTools.bigDecimalToAmountString(new BigDecimal(
							overdraftInterest), accountCurrency, language);
					row = new FormFieldRow(OVERDRAFT_INTEREST_RATE, Localization.getGTPString(
							language,
								OVERDRAFT_INTEREST_RATE_LABEL));
					row.addElement(new Div().addElement(overdraftInterest).setClass(CONTENT));
					col1.addElement(row);
				}
				col2.setClass("column-wrapper");

				// Total Limit
				row = new FormFieldRow(TOTAL_LIMIT, Localization.getGTPString(
						language,
							TOTAL_LIMIT_CC_LABEL));
				// row.addElement(new Div().addElement(accountNumber).setClass("content"));

				/*String generateHRef = "<a href=\"javascript:misys.openAccountDetails("
						+ account.getAccount_id().getValue()
							+ ",'"
							+ ((entity != null) && (entity.getEntity_id() != null) ? entity.getEntity_id()
									: "")
							+ "')\">"
							+ accountNumber
							+ "</a>";*/

				row.addElement(new Div().addElement(totalLimit).setClass(CONTENT));

				col2.addElement(row);

				// Account Name
				row = new FormFieldRow(CREDIT_LEFT, Localization.getGTPString(
						language,
							CREDIT_LEFT_CC_LABEL));
				row.addElement(new Div().addElement(creditLeft).setClass(CONTENT));

				col2.addElement(row);
				// Expire Renewal Date

				row = new FormFieldRow(EXPIRE_RENEWAL_DATE, Localization.getGTPString(
						language,
							EXPIRE_RENEW_DATE));
				if ((expirenewalDate != null) && !expirenewalDate.equals(""))
				{
					row.addElement(new Div().addElement(expirenewalDate).setClass(CONTENT));
				}
				// col2.addElement(row);

				// Online Actual Balance

				if (!actualBalance.equals(""))
				{
					row = new FormFieldRow(ACTUAL_BALANCE, Localization.getGTPString(
							language,
								ACCOUNT_ACTUAL_BAL));
					row.addElement(new Div().addElement(actualBalance).setClass(CONTENT));
					col2.addElement(row);
				}

				// AB Customization
				// Held Amount
				row = new FormFieldRow(HELD_AMOUNT, Localization.getGTPString(language, AB_HELD_AMT));
				if ((heldAmount != null) && !heldAmount.equals(""))
				{
					row.addElement(new Div().addElement(heldAmount).setClass(CONTENT));
				}
				// col2.addElement(row);

				// AB Customization
				// Group Limit
				row = new FormFieldRow(GROUP_LIMIT, Localization.getGTPString(language, AB_GRP_LIMIT));
				if ((groupLimit != null) && !groupLimit.equals(""))
				{
					row.addElement(new Div().addElement(groupLimit).setClass(CONTENT));
				}
				// col2.addElement(row);

				// // Account Ledger Balance
				if ((!"".equals(ledgerBalance)))
				{
					row = new FormFieldRow(LEDGER_BALANCE2, Localization.getGTPString(
							language,
								LEDGER_BALANCE_LABEL));
					row.addElement(new Div().addElement(SecurityUtils.encodeHTML(ledgerBalance)).setClass(CONTENT));
					// col2.addElement(row);
				}

				// AB Customization
				// Limit Utilization
				row = new FormFieldRow(UTILISED_AMT,
						Localization.getGTPString(language, AB_UTILIZED_AMT));
				if ((utilisedAmount != null) && !utilisedAmount.equals(""))
				{
					row.addElement(new Div().addElement(utilisedAmount).setClass(CONTENT));
				}
				// col2.addElement(row);
				// Available Balance
				if ((!"".equals(availableBalance)))
				{
					row = new FormFieldRow(AVAILABLE_BALANCE2, Localization.getGTPString(
							language,
								AVAILABLE_BALANCE_LABEL));
					row.addElement(new Div().addElement(SecurityUtils.encodeHTML(availableBalance)).setClass(CONTENT));
					// col2.addElement(row);
				}

				// Total Float
				if ((!"".equals(totalFloat)))
				{
					totalFloat = ConvertTools.bigDecimalToAmountString(
							new BigDecimal(totalFloat),
								accountCurrency,
								language);
					row = new FormFieldRow(TOTAL_FLOAT, Localization.getGTPString(
							language,
								TOTAL_FLOAT_LABEL));
					row.addElement(new Div().addElement(totalFloat).setClass(CONTENT));
					col2.addElement(row);
				}

				mainDiv.addElement(col1);
				mainDiv.addElement(col2);

				FormFieldRow mainrow = new FormFieldRow();
				mainrow.addElement(mainDiv);
				return new ElementContainer().addElement(mainrow).addElement(new Div().setClass(CLEAR));
			}
		}
		catch (JSONException e)
		{
			GTPException.log(" Error while fetching json data) ", e);
		}

		catch (GTPException e)
		{
			GTPException.log("Error while fetching json data) ", e);

		}
		catch (Exception e)
		{
			GTPException.log("Error while fetching json data) ", e);
		}
		return null;
	}

	public String amountCurrency(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType CurAmtType, String parameter)
	{
		String value = null;
		if (parameter.equals(AMOUNT_CHECK))
		{
			value = CurAmtType.getAmt().toString();
		}
		else if (parameter.equals(CURRENCY_CHECK))
		{
			value = CurAmtType.getCurCode().getCurCodeValue();
		}

		return value;
	}

	private String getCardPartyIdent(String accountNo)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try
		{
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement("select string_value from gtp_account_objectdata where account_id = ? and name = 'bo_owner_number'");
			stmt.setString(1, accountNo);

			rs = stmt.executeQuery();
			while (rs.next())
			{
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " is not unique.");
			}
			if (count == 0)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " not found.");
			}
			else
			{
				return accountId;
			}
		}
		catch (Exception exception)
		{

		}
		finally
		{
			if(rs!= null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					GTPException.log("Error in closing resultset",e);
				}
			}
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}
		return accountId;
	}

	public static String getIdentNo(String accountNo) throws Exception
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try
		{
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement("select string_value from gtp_account_objectdata where account_id = ? and name = 'bo_card_id'");
			stmt.setString(1, accountNo);

			rs = stmt.executeQuery();
			while (rs.next())
			{
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " is not unique.");
			}
			if (count == 0)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " not found.");
			}
			else
			{
				return accountId;
			}
		}
		catch (Exception exception)
		{
			throw exception;
		}
		finally
		{
			if(rs!= null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					GTPException.log("Error in closing resultset",e);
				}
			}
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}

	}

	private void LOG(String string)
	{
		LOG.info( string);
	}
}
