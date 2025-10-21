package com.misys.portal.cib.product.ab.portlets;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Month;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.map.HashedMap;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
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

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.EntityAccount;
import com.misys.portal.cash.product.ab.common.EntityAccountSet;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.ab.portlets.AccountStatementDetailsPortlet;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * This portlet is used to display the account details of accounts - Current and Fixed Deposit
 * 
 */
public class CIBAccountStatementDetailsPortlet  extends AccountStatementDetailsPortlet
{
	private static final String ACCOUNT_CUR_LABEL = "ACCOUNT_CUR_LABEL";

	private static final String ACCOUNT_CURCODE = "account_curcode";

	private static final String ACCOUNT_TYPE3 = "account_type";

	private static final String AB_ACCOUNT_TYPE_LABEL = "AB_ACCOUNT_TYPE_LABEL";

	private static final String ENTITY2 = "ENTITY";

	private static final String COMPANY = "COMPANY";

	private static final String AVAILABLE_BALANCE = "AVAILABLE_BALANCE";

	private static final String LEDGER_BALANCE = "LEDGER_BALANCE";

	private static final String STATUS2 = "STATUS";

	private static final String ACCOUNT_TYPE2 = "ACCOUNT_TYPE";

	private static final String ACCOUNT_CURRENCY = "ACCOUNT_CURRENCY";

	private static final String ACCOUNT_NAME = "ACCOUNT_NAME";

	private static final String ACCOUNT_NO = "ACCOUNT_NO";

	private static final String CURRENT_DAY = "1";

	private static final String PREVIOUS_DAY = "2";

	private static final String CURRENT_MONTH = "3";

	private static final String PREVIOUS_MONTH = "4";

	private static final String INPUT_DATE_RANGE = "5";

	private static final String EXTERNAL_ACCOUNT = "EXTERNAL ACCOUNT";
	
	private static final Log LOG = LogFactory.getLog(CIBAccountStatementDetailsPortlet.class);

	//Added the below Query inorder to show the amount of 60F and 62F tag for the selected date and also if the amount is  0 on particularDate, so for that we written a query so that it select the transaction for nearby date.
		private static final String BALANCE_DETAILS_QUERY = "SELECT a.type, a.amt, a.value_date FROM gtp_account_balance a INNER JOIN gtp_account_statement b ON b.statement_id = a.statement_id WHERE b.account_id = ?";
		
		private static final String OPENING_BALANCE_QUERY = "SELECT RUNBAL_BOOKED FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MIN(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE = ?)";
		
		private static final String CLOSING_BALANCE_QUERY = "SELECT RUNBAL_BOOKED FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MAX(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE = ?)";
		
		private static final String DEPOSIT_AMOUNT = "SELECT DEPOSIT FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MIN(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE = ?)";
		
		private static final String WITHDRAW_AMOUNT = "SELECT WITHDRAWAL FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MIN(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE = ?)";

		private static final String OPENING_BALANCE_QUERY1 = "SELECT RUNBAL_BOOKED FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MIN(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE BETWEEN ? AND ?)";

		private static final String CLOSING_BALANCE_QUERY1 = "SELECT RUNBAL_BOOKED FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MAX(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE BETWEEN ? AND ?)";
		
		private static final String DEPOSIT_AMOUNT1 = "SELECT DEPOSIT FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MIN(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE BETWEEN ? AND ?)";

		private static final String WITHDRAW_AMOUNT1 = "SELECT WITHDRAWAL FROM GTP_ACCOUNT_STATEMENT_LINE WHERE LINE_ID = ( SELECT MIN(LINE_ID) FROM GTP_ACCOUNT_STATEMENT_LINE WHERE STATEMENT_ID IN ( SELECT STATEMENT_ID FROM GTP_ACCOUNT_STATEMENT WHERE ACCOUNT_ID = ? ) AND POST_DATE BETWEEN ? AND ?)";

	// accountRecordPair and currentAccount are used by ViewerJSONAccountStatementTD, as statements and
	// details for TD accounts share the same interface call
	public static Map<String, ArrayList<JSONObject>> accountRecordPair = new HashedMap();

	public static Account currentAccount = new Account();

	public static JSONArray jArray;

	// To get the available , Ledger Balance and Reserved Balance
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
					result.put("ledgerBalance", rset.getString(2));
					result.put("ledgerBalancedate", rset.getString(3));
					result.put("ledgerBalance_date", rset.getString(3));
				}
				else if (rset.getString(1)
						.equals(BusinessCodes.N420_STATEMENT_BALANCE_CLOSING_AVAILABLE))
				{
					result.put("availableBalance", rset.getString(2));
					result.put("availableBalancedate", rset.getString(3));
					result.put("availableBalance_date", rset.getString(3));
				}
				else if (rset.getString(1)
						.equals(BusinessCodes.N420_STATEMENT_BALANCE_RESERVED))
				{
					result.put("reservedBalance", rset.getString(2));
					result.put("reservedBalance_date", rset.getString(3));
				}
				else
				{
					continue;
				}
			}
		}
		catch (Exception e)
		{
			LOG.error("Unable to retrieve available, ledger and reserved balance from account : "
					+ account.getAccount_id().getValue(), e);
		}

		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return result;

	}
	// This method is added to convert yyyy/mm/dd to dd-mm'-yy, here mm-is in number and mm' is in string, i.e for eg, 2024/01/15 to 15-jan-24
		public String dateConversion(String date)
		{
			String[] outputDateParts = date.split("-");
		 	int monthNumber = Integer.parseInt(outputDateParts[1]);
		 	String monthName = Month.of(monthNumber).name().substring(0, 3);
		 	outputDateParts[1] = monthName;
		 	List<String> list = Arrays.asList(outputDateParts);
		 	Collections.reverse(list);
		 	String joinedString = String.join("-", list);
		 	String[] outYear = joinedString.split("-");
		 	String yy = outYear[2];
		 	String year = (yy).substring(2);
		 	outYear[2] = year;
		 	String outputDate = String.join("-", outYear);
		 	joinedString = outputDate.concat("%");
		 	return joinedString;
		}
			// Added the method to get balance from account on condition having min line_Id	
		public BigDecimal getMT940Opening(Account account, String date)
		{	
			String date1 = dateConversion(date);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(OPENING_BALANCE_QUERY);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2, date1);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					return rset.getBigDecimal(1);
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Runbalance from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;
				
		}
		
		// Added the method to get balance from account having max Line_Id.
		public BigDecimal getMT940Closing(Account account, String date)
		{
			String date1 = dateConversion(date);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(CLOSING_BALANCE_QUERY);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2,date1);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					return rset.getBigDecimal(1);
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Runbalance from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;		
		}
		
		// Added the method to get depositedAmount from account.
		public BigDecimal getDepositAmt(Account account, String date)
		{	
			String date1 = dateConversion(date);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(DEPOSIT_AMOUNT);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2, date1);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					return rset.getBigDecimal(1);
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Deposit_amt from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;
				
		}
		
		// Added the method to get withDrawlAmount from account.
		public BigDecimal getWithdrawlAmt(Account account, String date)
		{	
			String date1 = dateConversion(date);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(WITHDRAW_AMOUNT);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2, date1);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					return rset.getBigDecimal(1);
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Withdraw_amt from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;
				
		}
		// Added the method to get Open balance  from account on condition, in which date selected having no transaction so we fetch amount from nearby transaction having min(pos_date)
		public BigDecimal getMT940OpeningBalance(Account account, String date1, String date2)
		{	
			String dfield1 = dateConversion(date1);
			String dfield2 = dateConversion(date2);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(OPENING_BALANCE_QUERY1);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2, dfield1);
				stmt.setString(3, dfield2);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					return rset.getBigDecimal(1);
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Runbalance from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;
				
		}
		
		// Added the method to get Open balance  from account on condition, in which date selected having no transaction so we fetch amount from nearby transaction having max(pos_date)
		public BigDecimal getMT940ClosingBalance(Account account, String date1, String date2)
		{	
			String dfield1 = dateConversion(date1);
			String dfield2 = dateConversion(date2);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(CLOSING_BALANCE_QUERY1);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2, dfield1);
				stmt.setString(3, dfield2);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					return rset.getBigDecimal(1);
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Runbalance from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;
				
		}
		
		// Added the method to get DepositAmt from account on condition, in which date selected having no transaction so we fetch amount from nearby transaction having min(pos_date)
		public BigDecimal getDepositBalance(Account account, String date1, String date2)
		{	
			String dfield1 = dateConversion(date1);
			String dfield2 = dateConversion(date2);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(DEPOSIT_AMOUNT1);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2, dfield1);
				stmt.setString(3, dfield2);
				rset = stmt.executeQuery();
				if (rset.next())
				{
					BigDecimal depositAmount = rset.getBigDecimal(1);
		            if (depositAmount == null) {
		                return BigDecimal.ZERO; // Return default value if null
		            }
		            return depositAmount;
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Deposit_amt from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;
				
		}
		
		// Added the method to get withdrawlAmt from account on condition, in which date selected having no transaction so we fetch amount from nearby transaction having min(pos_date)
		public BigDecimal getWithdrawlBalance(Account account, String date1, String date2)
		{	
			String dfield1 = dateConversion(date1);
			String dfield2 = dateConversion(date2);
			Connection con = null;
			PreparedStatement stmt = null;
			ResultSet rset = null;
			try
			{
				con = PoolBrokerService.getConnection();
				stmt = con.prepareStatement(WITHDRAW_AMOUNT1);
				stmt.setString(1, account.getAccount_id().getStringValue());
				stmt.setString(2, dfield1);
				stmt.setString(3, dfield2);
				rset = stmt.executeQuery();
				if (rset.next())
				{
		            BigDecimal withdrawalAmount = rset.getBigDecimal(1);
		            if (withdrawalAmount == null) {
		                return BigDecimal.ZERO; // Return default value if null
		            }
		            return withdrawalAmount;
				}
			}	
			catch (Exception e)
			{
				LOG.error(
						"Unable to retrieve Withdraw_amt from account : "
								+ account.getAccount_id().getValue(),
							e);
			}
			finally
			{
					Utils.closeResources(con, stmt, rset);
			}
			return BigDecimal.ZERO;
				
		}

	@Override
	public Element getTitle(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String title = "";
		data.getParameters().getString("entity");
		data.getParameters().getString("account_no");
		String accountOwnerType = data.getParameters().getString("owner_type");
		String option = data.getParameters().get("stmtRange");
		SimpleDateFormat dateRangeParser = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat dateRangeFormatter = new SimpleDateFormat("dd MMM yyyy");
		if (data.getParameters().get("stmtrange") != null)
		{
			// if external account
			if (BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))
			{
				title = Localization.getGTPString(language, "PORTLET_ACCOUNT_DETAILS_EXTERNAL_SUMMARY");
				// Store title in memory for output format
				data.getUser().getTempStorage().put("account_details_title", title);
				return new ClearElement(title);
			}

			if ((getPortletConfig() != null)
					&& (getPortletConfig().getInitParameter("title_key") != null))
			{
				title = Localization.getGTPString(
						language,
							getPortletConfig().getInitParameter("title_key"));
			}
			else
			{
				title = Localization.getGTPString(language, "PORTLET_ACCOUNT_DETAILS_SUMMARY");
			}

			title += " - ";

			if (CURRENT_DAY.equals(option))
			{
				title = title + Localization.getGTPString(language, "DATERANGE_CURRENT_DAY");
			}
			else if (PREVIOUS_DAY.equals(option))
			{
				title = title + Localization.getGTPString(language, "DATERANGE_PREVIOUS_DAY");
			}
			else if (CURRENT_MONTH.equals(option))
			{
				title = title + Localization.getGTPString(language, "DATERANGE_CURRENT_MONTH");
			}
			else if (PREVIOUS_MONTH.equals(option))
			{
				title = title + Localization.getGTPString(language, "DATERANGE_PREVIOUS_MONTH");
			}
			else if (INPUT_DATE_RANGE.equals(option))
			{
				String dateFrom = data.getParameters().getString("create_date").toString();
				String dateTo = data.getParameters().getString("create_date2").toString();
				try
				{
					dateFrom = dateRangeFormatter.format(
							dateRangeParser.parse(data.getParameters().getString("create_date")))
							.toString();
					if (((data.getParameters().getString("create_date2")) != null)
							&& !("".equals(data.getParameters().getString("create_date2"))))
					{
						dateTo = dateRangeFormatter.format(
								dateRangeParser.parse(data.getParameters().getString("create_date2")))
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
						+ Localization.getGTPString(language, "DATEFROM_LABEL")
							+ " "
							+ dateFrom
							+ " "
							+ Localization.getGTPString(language, "DATETO_LABEL")
							+ " "
							+ dateTo;
			}
		}
		// Store title in memory for output format
		data.getUser().getTempStorage().put("account_details_title", title);
		return new ClearElement(title);
	}

	/**
	 * Fetches the Account from account id or account no
	 */
	protected Account getRequestedAccount(RunData data, List accountTypesShowDetailsOnlyList)
	{
		GTPUser user = (GTPUser) data.getUser();
		UserAccountSet userAccounts = new UserAccountSet(user);
		try {
			userAccounts.retrieveFromDB();
		} catch (GTPException e) {
			LOG.error("Unable to retrieve userAccounts from DB", e);
			return null;
		}
		String featureId = data.getParameters().getString("featureid");
		String accountId = data.getParameters().get("account_id");
		String entity = data.getParameters().get("entity");
		String ownerType = data.getParameters().getString("owner_type");
		String bicCode = data.getParameters().getString("bic_code");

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
	 */
	protected ConcreteElement openAccountStatementDetails(RunData data)
	{
		try
		{
			LOG.info("openAccountStatementDetails start");
			GTPUser user = (GTPUser) data.getUser();
			String language = user.getLanguage();
			String account_types_show_details_only = DefaultResourceProvider.getResource("ACCOUNT_STATEMENT_SHOW_DETAILS");
			String[] accountTypesShowDetailsOnly = StringUtils.split(
					account_types_show_details_only,
						",");
			data.getParameters().add("accountTypes", accountTypesShowDetailsOnly);
			// add mt940 for download format
			data.getParameters().setString(BusinessCodes.N031_EXPORT_SWIFT_MSG, "true");
			List accountTypesShowDetailsOnlyList = null;
			if (accountTypesShowDetailsOnly != null)
			{
				accountTypesShowDetailsOnlyList = Arrays.asList(accountTypesShowDetailsOnly);
			}
			String searchEntityId = data.getParameters().getString("entity");
			Entity entity = null;

			Account account = getRequestedAccount(data, accountTypesShowDetailsOnlyList);
			if ((account != null) && (data.getParameters().get("stmtrange") != null))
			{
				String permissionGroup;
				// check if user has permission to access this list
				if ((searchEntityId != null))
				{
					entity = user.getEntity(searchEntityId);
					List<EntityAccount> entityAccounts = EntityAccountSet.retrieveEntityAccountWithNickName(entity.getEntity_id().getValue());
					for(int i=0; i<entityAccounts.size(); i++){
						if(entityAccounts.get(i).getAccount_id().getValue().equals(account.getAccount_id().getValue())){
							account.setNickname(entityAccounts.get(i).getNick_Name());
						}
					}
					permissionGroup = entity.getCompany_abbv_name().getStringValue()
							+ "/"
								+ entity.getAbbv_name().getValue();
				}
				else
				{
					permissionGroup = PermissionsResourceProvider.GTP_DEFAULT_GROUP;
				}
				UserAccountSet userAccounts = new UserAccountSet(user);
				try {
					userAccounts.retrieveFromDB();
				} catch (GTPException e) {
					LOG.error("Unable to retrieve userAccounts from DB", e);
					return null;
				}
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
								"N068",
								account.getType().getValue());

				}
				else
				{
					accountType = EXTERNAL_ACCOUNT;
				}
				String accountCurrency = account.getCur_code().getValue();
				String customerNumber = account.getBo_cust_number().getValue();
				String accountOwnerType = account.getOwner_type().getValue();
				String overDraftLimit = account.getOverdraft_limit().getStringValue();
				String oldAccountid = getAdditionalFields("old_account_id", account.getAccount_id().getValue().toString());
				String utilisedAmount = getAdditionalFields("limit_utilization", account.getAccount_id().getValue().toString());
				String heldAmount  = getAdditionalFields("held_amount", account.getAccount_id().getValue().toString());
				String groupLimit  = getAdditionalFields("group_limit", account.getAccount_id().getValue().toString());
				String actualBalance  = getAdditionalFields("online_actual_bal", account.getAccount_id().getValue().toString());
				String expirenewalDate  = getAdditionalFields("exp_renewal_date", account.getAccount_id().getValue().toString());
				String accountNumber = account.getAccount_no().getValue();
				String accountName = account.getNickname().getValue();
				String status = account.getActv_flag().getValue();
				String bankName = account.getBank_name().getValue();
				String bankCode = account.getIso_code().getValue();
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
				String ledgerBalance = balance.get("ledgerBalance") == null ? "" : balance.get(
						"ledgerBalance").toString();
				String ledgerBalancedate = balance.get("ledgerBalancedate") == null ? "" : balance.get(
						"ledgerBalancedate").toString();
				String availableBalance = balance.get("availableBalance") == null ? "" : balance.get(
						"availableBalance").toString();
				String availableBalancedate = balance.get("availableBalancedate") == null ? "" : balance.get(
						"availableBalancedate").toString();
				String reservedBalance = balance.get("reservedBalance") == null ? "" : balance.get(
						"reservedBalance").toString();
				String totalFloat = "";
				// added the condition to get from_date and to_date and also create_date and create_date2.
				String openDate = "";
				String closeDate = "";
				if(StringUtils.isNotEmpty(data.getParameters().get("from_date")))
				{
					openDate = data.getParameters().get("from_date").replace('/', '-');
				}
				else
				{
					openDate = data.getParameters().get("create_date").replace('/', '-');
				}
				if (StringUtils.isNotEmpty(data.getParameters().get("to_date")))
				{
					closeDate = data.getParameters().get("to_date").replace('/', '-');
				}	
				else
				{
					closeDate = data.getParameters().get("create_date2").replace('/', '-');
				}
				// added condition to get the balances
				String openbal = "";
				String closebal = "";
				String deposit = "";
				String withdraw = "";
				String netBalance = "";
				
				if(StringUtils.isEmpty(openbal) && StringUtils.isEmpty(closebal) ) {
					openbal = getMT940OpeningBalance(account, openDate, closeDate).toString();
					closebal = getMT940ClosingBalance(account, openDate, closeDate).toString();
					deposit = getDepositBalance(account, openDate, closeDate).toString();
					withdraw = getWithdrawlBalance(account, openDate, closeDate).toString();
				}
				else if(StringUtils.isEmpty(openbal) && StringUtils.isNotEmpty(closebal))
				{
					openbal = getMT940OpeningBalance(account, openDate, closeDate).toString();
					deposit = getDepositBalance(account, openDate, closeDate).toString();
					withdraw = getWithdrawlBalance(account, openDate, closeDate).toString();
				}
				else if(StringUtils.isEmpty(closebal) && StringUtils.isNotEmpty(openbal))
				{
					closebal = getMT940OpeningBalance(account, openDate, closeDate).toString();
				}
				else
				{
					openbal = getMT940Opening(account,openDate).toString();
					closebal = getMT940Closing(account,closeDate).toString();
					deposit = getDepositAmt(account,closeDate).toString();
					withdraw = getWithdrawlAmt(account,closeDate).toString();
				}
				
				// added the condition to get the net amount.
				if(StringUtils.isNotEmpty(deposit))
				{
					netBalance = (new BigDecimal(openbal).subtract(new BigDecimal(deposit))).toString();
				}	
				else if(StringUtils.isNotEmpty(withdraw))
				{
					netBalance = (new BigDecimal(openbal).add(new BigDecimal(withdraw))).toString();
				}
				else
				{
					netBalance = openbal;
				}
				jsonAccount = new JSONObject();
//Customization Start
				// adding all account details into json for output format
				if (!user.getEntities().isEmpty())
				{
					jsonAccount.put(ENTITY2, searchEntityId);
				}

				jsonAccount.put(COMPANY, companyName);
				
				String acno;
				String acName;
				if (accountType.equals("Credit Card Account"))
				{
					acno = accountNumber.substring(0, 4)+ "XXXXXXXX" + accountNumber.substring(12, 16);
					acName = accountName.replaceAll(accountNumber, acno);
				}
				else
				{
					acno = accountNumber;
					acName = accountName;
				}

				jsonAccount.put(ACCOUNT_NO, acno);
				jsonAccount.put(ACCOUNT_NAME, acName);
				jsonAccount.put(ACCOUNT_CURRENCY, accountCurrency);
				jsonAccount.put(ACCOUNT_TYPE2, accountType);
				jsonAccount.put("OpeningBalanceamt", netBalance);
				jsonAccount.put("OpeningBalancevalue_date", openDate);
				jsonAccount.put("ClosingBalanceamt", closebal);
				jsonAccount.put("ClosingBalancevalue_date", closeDate);
				jsonAccount.put(
						STATUS2,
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
				if (!"".equals(reservedBalance) && Utils.checkReservedBalanceAllow(Parameters.ACCOUNT_TYPE_MAPPING, account.getType().getStringValue()))
				{
					reservedBalance = ConvertTools.bigDecimalToAmountString(new BigDecimal(
							reservedBalance), accountCurrency, language);
					jsonAccount.put("RESERVED_BALANCE", reservedBalance);
				}

				// add JSON into the temporary storage of user to be used for export
				data.getUser()
						.getTempStorage()
						.put("in_memory_details_export", new JSONArray().put(jsonAccount));

				// Constructing the form
				FormFieldRow row;
				Div mainDiv = new Div();
				mainDiv.setClass("column-container");

				Div col1 = new Div();
				Div col2 = new Div();

				col1.setClass("column-wrapper");
				if ((searchEntityId != null) && (!user.getEntities().isEmpty()))
				{
					if (!BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType)){
					// Entity
					row = new FormFieldRow("entityName", Localization.getGTPString(
							language,
								"SEARCH_ENTITY"));
					row.addElement(new Div().addElement(searchEntityId).setClass("content"));
					col1.addElement(row);
					}
				}
				
					//AB Customization
				//Customer Number
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
					row = new FormFieldRow("bo_cust_number", Localization.getGTPString(
							language,
								"AB_CUS_NUMBER_LABEL"));
					row.addElement(new Div().addElement(customerNumber).setClass("content"));
					col1.addElement(row);
				}
				
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
					row = new FormFieldRow("old_account_id", Localization.getGTPString(
							language,
								"AB_OLD_ACCT_ID"));
					if ((oldAccountid != null) && !oldAccountid.equals(""))
					{
					row.addElement(new Div().addElement(SecurityUtils.encodeHTML(oldAccountid)).setClass("content"));
					}
					col1.addElement(row);
					}
				
				// Account Type
				row = new FormFieldRow(ACCOUNT_TYPE3, Localization.getGTPString(
						language,
							AB_ACCOUNT_TYPE_LABEL));
				row.addElement(new Div().addElement(accountType).setClass("content"));
				col1.addElement(row);

				/*if (isDeposit)
				{
					// Deposit Type
					row = new FormFieldRow("type", Localization.getGTPString(language, "TYPE"));

					row.addElement(new Div().addElement(group).setClass("content"));
					col1.addElement(row);
				}*/
				// Account cur code
				row = new FormFieldRow(ACCOUNT_CURCODE, Localization.getGTPString(
						language,
							ACCOUNT_CUR_LABEL));
				row.addElement(new Div().addElement(accountCurrency).setClass("content"));
				col1.addElement(row);

				// Status - Active or Inactive
				row = new FormFieldRow("status", Localization.getGTPString(
						language,
							"XSL_JURISDICTION_ACTIVE_LABEL"));
				row.addElement(new Div().addElement(status).setClass("content"));
				col1.addElement(row);
				
				if (BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType)){
					row = new FormFieldRow("bank_swift", Localization.getGTPString(
							language,
								"BANK_NAME_EXT"));
					row.addElement(new Div().addElement(bankName).setClass("content"));
					col1.addElement(row);
				
				}
				if (BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType)){
					row = new FormFieldRow("bank_stmt", Localization.getGTPString(
							language,
								"BANK_CODE_EXT"));
					row.addElement(new Div().addElement(bankCode).setClass("content"));
					col1.addElement(row);
				
				}
				// Account Branch
				if ((!"".equals(branch)))
				{
					row = new FormFieldRow("account_branch", Localization.getGTPString(
							language,
								"ACCOUNT_BRANCH_LABEL"));

					row.addElement(new Div().addElement(branch).setClass("content"));
					col1.addElement(row);
				}
				//OverDraft Limit
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
					row = new FormFieldRow("overdraft_limit", Localization.getGTPString(
							language,
								"AB_OVERDRAFT_LIMIT"));
					row.addElement(new Div().addElement(overDraftLimit).setClass("content"));
					col1.addElement(row);
				}
				//Held Amount
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
				row = new FormFieldRow("held_amount", Localization.getGTPString(
						language,
							"AB_HELD_AMT"));
				if ((heldAmount != null) && !heldAmount.equals(""))
				{
				row.addElement(new Div().addElement(SecurityUtils.encodeHTML(heldAmount)).setClass("content"));
				}
				col1.addElement(row);
				}
				// Overdraft Facility
				if ((!"".equals(overdraftFacility)))
				{
					overdraftFacility = ConvertTools.bigDecimalToAmountString(new BigDecimal(
							overdraftFacility), accountCurrency, language);
					row = new FormFieldRow("overdraft_facility", Localization.getGTPString(
							language,
								"OVERDRAFT_FACILITY_LABEL"));
					row.addElement(new Div().addElement(overdraftFacility).setClass("content"));
					col1.addElement(row);
				}
				// Overdraft Interest Rate
				if ((!"".equals(overdraftInterest)))
				{
					overdraftInterest = ConvertTools.bigDecimalToAmountString(new BigDecimal(
							overdraftInterest), accountCurrency, language);
					row = new FormFieldRow("overdraft_interest_rate", Localization.getGTPString(
							language,
								"OVERDRAFT_INTEREST_RATE_LABEL"));
					row.addElement(new Div().addElement(overdraftInterest).setClass("content"));
					col1.addElement(row);
				}
				col2.setClass("column-wrapper");

				// Account Number
				row = new FormFieldRow("account_number", Localization.getGTPString(
						language,
							"ACCOUNT_NUMBER_LABEL"));
				// row.addElement(new Div().addElement(accountNumber).setClass("content"));

				String generateHRef = "<a href=\"javascript:misys.openAccountDetails("
						+ account.getAccount_id().getValue()
							+ ",'"
							+ ((entity != null) && (entity.getEntity_id() != null) ? entity.getEntity_id()
									: "")
							+ "')\">"
							+ acno
							+ "</a>";

				row.addElement(new Div().addElement(generateHRef).setClass("content"));

				col2.addElement(row);
				// Account Name
				row = new FormFieldRow("account_name", Localization.getGTPString(
						language,
							"ACCOUNT_NAME_LABEL"));
				if ((accountName != null) && !accountName.equals(""))
				{
					row.addElement(new Div().addElement(acName).setClass("content"));
				}
				col2.addElement(row);

				//Expire Renewal Date
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
				row = new FormFieldRow("expire_renewal_date", Localization.getGTPString(
						language,
							"EXPIRE_RENEW_DATE"));
				if ((expirenewalDate != null) && !expirenewalDate.equals(""))
				{
					//Object objdate = null;
					//objdate = Timestamp.valueOf(expirenewalDate);
					
					SimpleDateFormat formatterStoD = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
					SimpleDateFormat formatterDtoS = new SimpleDateFormat(Localization
							.getGTPString(language, "DATE_FORMAT")
							.trim());
					
					Date objdate = formatterStoD.parse(expirenewalDate);
					expirenewalDate = formatterDtoS.format(objdate);
					row.addElement(new Div().addElement(expirenewalDate).setClass("content"));
				}
				col2.addElement(row);
				}
				// Online Actual Balance
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
				row = new FormFieldRow("actual_balance", Localization.getGTPString(
						language,
							"ACCOUNT_ACTUAL_BAL"));
				if ((actualBalance != null) && !actualBalance.equals(""))
				{
					row.addElement(new Div().addElement(SecurityUtils.encodeHTML(actualBalance)).setClass("content"));
				}
				col2.addElement(row);
				}
				
				//AB Customization
				//Group Limit
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
				row = new FormFieldRow("group_limit", Localization.getGTPString(
						language,
							"AB_GRP_LIMIT"));
				if ((groupLimit != null) && !groupLimit.equals(""))
				{
				row.addElement(new Div().addElement(SecurityUtils.encodeHTML(groupLimit)).setClass("content"));
				}
				col2.addElement(row);
				}
				
				// // Account Ledger Balance
				if ((!"".equals(ledgerBalance)))
				{
					row = new FormFieldRow("ledger_balance", Localization.getGTPString(
							language,
								"LEDGER_BALANCE_LABEL"));
					Object objdate = null;
					objdate = Timestamp.valueOf(ledgerBalancedate);
					
					if (objdate instanceof Date)
					{
						SimpleDateFormat formatter = new SimpleDateFormat(Localization
								.getGTPString(language, "DATE_FORMAT")
								.trim());
						objdate = formatter.format(((Date) objdate));
					}

					ledgerBalance = objdate+" "+ledgerBalance;
					row.addElement(new Div().addElement(SecurityUtils.encodeHTML(ledgerBalance)).setClass("content"));
					col2.addElement(row);
				}
				
				//AB Customization
				//Limit Utilization
				if (!(BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))){
				row = new FormFieldRow("utilised_amt", Localization.getGTPString(
						language,
							"AB_UTILIZED_AMT"));
				if ((utilisedAmount != null) && !utilisedAmount.equals(""))
				{
				row.addElement(new Div().addElement(SecurityUtils.encodeHTML(utilisedAmount)).setClass("content"));
				}
				col2.addElement(row);
				}
				// Available Balance
				if ((!"".equals(availableBalance)))
				{
					row = new FormFieldRow("available_balance", Localization.getGTPString(
							language,
								"AVAILABLE_BALANCE_LABEL"));
					Object objdate = null;
					objdate = Timestamp.valueOf(availableBalancedate);
					
					if (objdate instanceof Date)
					{
						SimpleDateFormat formatter = new SimpleDateFormat(Localization
								.getGTPString(language, "DATE_FORMAT")
								.trim());
						objdate = formatter.format(((Date) objdate));
					}

					availableBalance = objdate + " " + availableBalance;
					row.addElement(new Div().addElement(SecurityUtils.encodeHTML(availableBalance)).setClass("content"));
					col2.addElement(row);
				}

				// Total Float
				if ((!"".equals(totalFloat)))
				{
					totalFloat = ConvertTools.bigDecimalToAmountString(
							new BigDecimal(totalFloat),
								accountCurrency,
								language);
					row = new FormFieldRow("total_float", Localization.getGTPString(
							language,
								"TOTAL_FLOAT_LABEL"));
					row.addElement(new Div().addElement(totalFloat).setClass("content"));
					col2.addElement(row);
				}
//Customization End
				mainDiv.addElement(col1);
				mainDiv.addElement(col2);

				FormFieldRow mainrow = new FormFieldRow();
				mainrow.addElement(mainDiv);
				LOG.info("openAccountStatementDetails end");
				return new ElementContainer().addElement(mainrow)
						.addElement(new Div().setClass("clear"));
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
	public String getAdditionalFields(String fieldName, String AccountID) throws Exception{
		ResultSet rset = null;
		String Query = "SELECT STRING_VALUE FROM GTP_ACCOUNT_OBJECTDATA WHERE ACCOUNT_ID = ? AND NAME = ?";
		
		
		String value = null;
		Connection con = PoolBrokerService.getConnection();		
		PreparedStatement pstmt = con.prepareStatement(Query.toString());
		pstmt.setString(1, AccountID);
		pstmt.setString(2, fieldName);
		try
		{
			rset = pstmt.executeQuery();	
		}
		catch (Exception e)
		{
			LOG.info("error in db query"+e.toString());
		}
		
     if (rset.next())
     {
     	value = rset.getString(1);     	
     }else{
    	 value = null;
     }
     
     PoolBrokerService.releaseConnection((Connection)con);
		return value;
	}
}
