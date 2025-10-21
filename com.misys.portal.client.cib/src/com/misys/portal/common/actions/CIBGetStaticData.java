package com.misys.portal.common.actions;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.ecs.html.A;
import org.apache.ecs.html.IMG;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.CustomerAccountSet;
import com.misys.portal.cash.product.ab.common.EntityAccount;
import com.misys.portal.cash.product.ab.common.EntityAccountSet;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
//import com.misys.portal.client.product.ab.portlets.AccountStatementCCDetailsPortlet;
import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.currency.Currency;
import com.misys.portal.common.currency.CurrencyComparator;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.AccountUtils;
import com.misys.portal.common.tools.CodeData;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.LargeParameterData;
import com.misys.portal.common.tools.ListComparator;
import com.misys.portal.common.tools.ListElement;
import com.misys.portal.common.tools.ListElementSet;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.StaticDataUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.openaccount.product.baseline.common.BaseLineFile;
import com.misys.portal.openaccount.product.in.common.InvoiceFile;
import com.misys.portal.openaccount.product.ip.common.InvoicePayableFile;
import com.misys.portal.product.util.CustomerReferenceSet;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.security.util.CompanySet;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.security.util.GTPUserSet;
import com.misys.portal.security.util.UserComparator;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.account.AccountSet;
import com.misys.portal.systemfeatures.common.FSCMProgram;
import com.misys.portal.systemfeatures.common.FSCMProgramFile;
import com.misys.portal.systemfeatures.common.UserAccountTools;
import com.misys.portal.util.db.SearchCriteria;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.misys.portal.systemfeatures.common.StaticBeneficiary;
import com.misys.portal.systemfeatures.common.StaticBeneficiarySet;
import com.misys.portal.webservices.apis.config.RestAPIConstants;


/**
 * Client Specific customization on User Accounts popup
 */
public class CIBGetStaticData extends GetStaticData
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBGetStaticData.class);

	private static final String COLON = ":";

	private static final List<String> SWIFT_TRANSFER_TYPES = Arrays.asList(
			BusinessCodes.N047_MT101,
				BusinessCodes.N047_MT103,
				BusinessCodes.N047_FI103,
				BusinessCodes.N047_FI202);

	private static final String EMPTY_STRING = "";

	private static final String CREDIT = "credit";

	private static final String DEBIT = "debit";

	private static final String PLACEMENT = "placement";

	private static final String ENTITY = "ENTITY";

	private static final String CCY_CODES = "ccy_codes";

	private static final String ACCOUNTTYPE = "accountType";

	private static final String CUSTOMER_REFERENCE = "customer_reference";

	private static final String SUB_PRODUCT_CODE = "sub_product_code";

	private static final String EXPIRY_DATE = "exp_date";

	private static final String LAST_SHIPMENT_DATE = "last_ship_date";

	private static final String PRODUCT_TYPE_CODE = "product_type_code";

	private static final String BANK_ABBV_NAME = "bank_abbv_name";

	private static final String PROGRAM_ID = "program_id";

	private static final String CN_CUR_CODE = "cn_cur_code";
	private static final String BALANCE_DETAILS_QUERY = "SELECT a.type, a.amt FROM gtp_account_balance a INNER JOIN gtp_account_statement b ON b.statement_id = a.statement_id WHERE b.account_id = ?";
	private static final String LEDGER_BALANCE = "ledgerBalance";
	private static final String AVAILABLE_BALANCE = "availableBalance";
	
//	Below came in 6.3
	private static final String _1 = "1";

	private static final String SORTFIELD = "sortfield";

	private static final String HEADER_BENEFICIARY_PRE_APPROVED = "header_beneficiary_pre_approved";

	private static final String HEADER_BENEFICIARY_ADDRESS = "header_beneficiary_address";

	private static final String HEADER_BENEFICIARY_ACCOUNT = "header_beneficiary_account";

	private static final String HEADER_BENEFICIARY_ACCOUNT_CURRENCY = "header_beneficiary_account_currency";

	private static final String HEADER_BENEFICIARY_NAME = "header_beneficiary_name";

	private static final String PAB = "pab";

	private static final String DESCRIPTION = "description";

	private static final String ACCOUNT_TYPE_DESCRIPTION = "account_type_description";

	private static final String CURCODE = "curcode";

	private static final String ACCOUNTNOTEMP = "accountnotemp";

	private static final String SORTORDER = "sortorder";

	private static final String CHANNEL = "channel";

	private static final String REST_API = "restAPI";

	private static final String XML_HTTP_REQUEST_RESPONSE_JSON = "xmlHttpRequestResponseJSON";

	private static final String NO = "No";

	private static final String YES = "Yes";
	
	private static final String CC_ACCOUNT_TYPE = "06";
	
	private static final String EGP = "EGP";


	public void doPerform(RunData data) throws UnsupportedEncodingException
	{
		StaticDataUtils.validate(data);
		ParameterParser params = data.getParameters();
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE);
		String jsonString = "";
		/*
		 * Change By QAMAR(INFOTECH)
		 * Add Column ISO Code in External Account POPUP
		 * listOfExternalAccounts
		 */
//		if ("beneficiary_accounts".equals(option))
//		{
//			jsonString = getBeneficiaryAccounts(data, params);
//			data.getTemplateInfo().setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,jsonString.getBytes("UTF-8"));
//			if (REST_API.equals(data.getParameters().getString(CHANNEL))) {
//				data.getTemplateInfo()
//				.setTemp(
//						XML_HTTP_REQUEST_RESPONSE_JSON,
//						jsonString);
//			}
//		}
//		else if ("exteranlaccount".equals(option))
//		{
//			jsonString = getExternalAccounts(data, params);
//			data.getTemplateInfo().setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,jsonString.getBytes("UTF-8"));
//			if (REST_API.equals(data.getParameters().getString(CHANNEL))) {
//				data.getTemplateInfo()
//				.setTemp(
//						XML_HTTP_REQUEST_RESPONSE_JSON,
//						jsonString);
//			}
//		}
//		else 
			if ("useraccount".equals(option))
		{
			jsonString = getUserAccounts(data, params);
			data.getTemplateInfo().setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,jsonString.getBytes("UTF-8"));
			if (REST_API.equals(data.getParameters().getString(CHANNEL))) {
				data.getTemplateInfo()
				.setTemp(
						XML_HTTP_REQUEST_RESPONSE_JSON,
						jsonString);
			}
		}
		//End Change By QAMAR(INFOTECH)
		//Finastra code logic
		else {
			super.doPerform(data);
		}
	}
	
	//adding a new function here
	//getting account balance author by maged elbanna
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
			LOG.error("Unable to retrieve available and ledger balance from account : "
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
	//end
	

	/**
	 * Returns list of Beneficiary master Accounts JSON for a given entity and product type
	 *
	 * @param data
	 * @param params
	 * @return
	 */
	private String getBeneficiaryAccounts(RunData data, ParameterParser params)
	{
		GTPUser user = (GTPUser) data.getUser();
		GTPCompany company = null;
		CustomerReferenceSet customerSet = null;
		String language = user.getLanguage();
		String bank_abbv_name = params.getString("bank_abbv_name");
		String entity = params.getString("entity_name");
		String productType = params.getString("productcode");
		String debitAcctNo = params.getString("debitAcctNo");
		String pabAccStat = params.getString("pabAccStat");

		boolean isGroupCust = false;
		boolean isPAB = false;
		String debitAccountId = null;
		
		if (GTPSecurity.isGroupCustomer(user))
		{
			isGroupCust = true;
		}
		// RESULT LIST ----------- And we build the list
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		String ORDER_COL = params.getString("order_col");
		String ORDER_TYPE = params.getString("order_type");
		String FIELDS = params.getString("fields");
		JSONObject jsonParentObject = new JSONObject();
		try
		{
			company = Utils.retrieveCompanyData(user.getCompanyId());
			if(null != company)
			{
				customerSet = GTPSecurity.getReferences(company);
			}
			// retrieving debit account_id
			if(null != debitAcctNo)
			{
				debitAccountId = AccountUtils.getAccountIdFromAccountNoUsingReference(debitAcctNo,customerSet);
				isPAB = Utils.isPAB(user.getIdAsString(), debitAccountId, user.getEntity(entity));
			}
			jsonParentObject.put("identifier", "ID");
			jsonParentObject.put("label", "ABBVNAME1");
			JSONArray jsonParentArray = new JSONArray();
			// Get a connection
			con = PoolBrokerService.getConnection();
			List<Object> bindVarList = new ArrayList<Object>();
			query.append(
					"select account_id, account_no, address_line_1, address_line_2, address_line_3, bank_name, counterparty_name, country, dom, entity, iso_code,");
			query.append(
					" counterparty_name_2, counterparty_name_3, bank_address_line_1, bank_address_line_2, bank_dom, branch_address_line_1, ");
			query.append(
					" branch_address_line_2, branch_dom, product_type, bank_iso_code, bank_code, brch_code, cur_code, branch_name, ");
			query.append(
					"pre_approved,threshold_amt,threshold_cur_code,beneficiary_id,mailing_name,mailing_address_line_1,mailing_address_line_2, ");
			query.append(
					"mailing_address_line_3,mailing_address_line_4,mailing_address_line_5,postal_code,beneficiary_country,email_1,email_2,bene_details_postal_code, ");
			query.append("bene_details_country,fax,phone,counterparty_nickname, ");
			query.append(
					"department, sub_department, street_name, building_number, building_name, floor, room, post_box, post_code, town_name, town_location_name, district_name, country_sub_division, lei_code, ");
			query.append(
					"int_bank_department, int_bank_sub_department, int_bank_street_name, int_bank_building_number, int_bank_building_name, int_bank_floor, int_bank_room, int_bank_post_box, int_bank_post_code, int_bank_town_name, int_bank_town_location_name, int_bank_district_name, int_bank_country_sub_division, ");
			query.append(
					"bank_department, bank_sub_department, bank_street_name, bank_building_number, bank_building_name, bank_floor, bank_room, bank_post_box, bank_post_code, bank_town_name, bank_town_location_name, bank_district_name, bank_country_sub_division, bank_country, ");
			query.append(
					"hybrid_line_1, hybrid_line_2, bank_hybrid_line_1, bank_hybrid_line_2,int_bank_hybrid_line_1,int_bank_hybrid_line_2");
			query.append("bene_details_country,fax,phone,description");
			if (isGroupCust && StringUtils.isNotBlank(bank_abbv_name))
			{
				query.append(",customer_bank");
			}
			query.append(" from ")
					.append(TechnicalResourceProvider.TABLE_MASTER_ACCOUNT)
					.append(" account");
			// Create query string The account has to be active.
			query.append(" where active_flag = ?");
			bindVarList.add(BusinessCodes.N034_YES);
			// Add the where clause on the companyId An exception will be returned if no company is
			// found...
			query.append(" and company_id = ?");
			bindVarList.add(user.getCompanyId());
			if (BusinessCodes.N047_PICO.equals(productType)
					|| BusinessCodes.N047_PIDD.equals(productType))
			{
				query.append(" and product_type in (?)");
				bindVarList.add("DD");
			}
			else
			{
				query.append(" and product_type = ?");
				bindVarList.add(productType);
			}
			if (entity != null)
			{
				query.append(" and entity in ('*', ?)");
				bindVarList.add(entity);
			}
			if (isGroupCust && StringUtils.isNotBlank(bank_abbv_name))
			{
				if (SWIFT_TRANSFER_TYPES.contains(productType))
				{
					query.append(" and customer_bank IN ('*',?)");
					bindVarList.add(bank_abbv_name);
				}
				else
				{
					query.append(" and customer_bank = ?");
					bindVarList.add(bank_abbv_name);
				}
			}
			// Add the order by statement based on the parameters
			addSortingToSQLQuery(query, ORDER_COL, ORDER_TYPE, bindVarList);
			stmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(stmt, bindVarList);
			rset = stmt.executeQuery();
			List<String> accountIds = new ArrayList<>();
			for (int count = 0; rset.next(); count++)
			{
				int index = 0;
				String accountId = rset.getString(++index);
				String accountNo = rset.getString(++index);
				String addressLineOne = rset.getString(++index);
				String addressLineTwo = rset.getString(++index);
				String addressLineThree = rset.getString(++index);
				String bankName = rset.getString(++index);
				String counterPartyName = rset.getString(++index);
				String country = rset.getString(++index);
				String dom = rset.getString(++index);
				++index;
				String isoCode = rset.getString(++index);
				String counterPartyNameTwo = rset.getString(++index);
				String counterPartyNameThree = rset.getString(++index);
				String bankAddressLineOne = rset.getString(++index);
				String bankAddressLineTwo = rset.getString(++index);
				String bankDom = rset.getString(++index);
				String branchAddressLineOne = rset.getString(++index);
				String branchAddressLineTwo = rset.getString(++index);
				String branchDom = rset.getString(++index);
				++index;
				String bankIsoCode = rset.getString(++index);
				String bankCode = rset.getString(++index);
				String branchCode = rset.getString(++index);
				String curCode = rset.getString(++index);
				String branchName = rset.getString(++index);
				String preApproved = rset.getString(++index);
				// Done show the NON PAB account if the logged in user doesn't have
				// ft_regular_beneficiary_access if ((preApproved != null) &&
				// BusinessCodes.N034_NO.equals(preApproved)) { if (!GTPSecurityCheck.hasPermission(
				// ((GTPRunData) data).getUserAcl(), "ft_regular_beneficiary_access", ((GTPUser)
				// data.getUser()).getEntities()) || BusinessCodes.N034_YES.equals(pabAccStat)) {
				// continue; } } validating PAB
				if (null != debitAccountId)
				{
//					Below line is Removed in 6.3
//					isPAB = Utils.isPAB(user.getIdAsString(), debitAccountId, user.getEntity(entity));
					if ((null != preApproved) && BusinessCodes.N034_NO.equals(preApproved))
					{
						if (!GTPSecurityCheck.hasPermission(
								((GTPRunData) data).getUserAcl(),
									"ft_regular_beneficiary_access",
									((GTPUser) data.getUser()).getEntities())
								|| isPAB || BusinessCodes.N034_YES.equals(pabAccStat))
						{
							
							LOG.debug("This debit account doesn't allow Non PAB");
							continue;
						}
						
					}
				}
				String thresholdAmount = rset.getString(++index);
				String thresholdCurrency = rset.getString(++index);
				// Beneficiary Advice Additional Fields
				String beneId = rset.getString(++index);
				String mailingName = rset.getString(++index);
				String mailingAdd1 = rset.getString(++index);
				String mailingAdd2 = rset.getString(++index);
				String mailingAdd3 = rset.getString(++index);
				String mailingAdd4 = rset.getString(++index);
				String mailingAdd5 = rset.getString(++index);
				String postalCode = rset.getString(++index);
				String beneCountry = rset.getString(++index);
				String beneEmail1 = rset.getString(++index);
				String beneEmail2 = rset.getString(++index);
				// Beneficiary Details Aditional Fields
				String beneDetailPostalCode = rset.getString(++index);
				String beneDetailCountry = rset.getString(++index);
				String beneFax = rset.getString(++index);
				String benePhone = rset.getString(++index);
				String beneDescription = rset.getString(++index);
				
//				Below came in 6.3
				String department = rset.getString(++index);
				String subDepartment = rset.getString(++index);
				String streetName = rset.getString(++index);
				String buildingNumber = rset.getString(++index);
				String buildingName = rset.getString(++index);
				String floor = rset.getString(++index);
				String room = rset.getString(++index);
				String postBox = rset.getString(++index);
				String postCode = rset.getString(++index);
				String townName = rset.getString(++index);
				String townLocationName = rset.getString(++index);
				String districtName = rset.getString(++index);
				String countrySubDivision = rset.getString(++index);
				String leiCode = rset.getString(++index);
				// Intermediary Bank Details
		        String intBankDepartment = rset.getString(++index);
		        String intBankSubDepartment = rset.getString(++index);
		        String intBankStreetName = rset.getString(++index);
		        String intBankBuildingNumber = rset.getString(++index);
		        String intBankBuildingName = rset.getString(++index);
		        String intBankFloor = rset.getString(++index);
		        String intBankRoom = rset.getString(++index);
		        String intBankPostBox = rset.getString(++index);
		        String intBankPostCode = rset.getString(++index);
		        String intBankTownName = rset.getString(++index);
		        String intBankTownLocationName = rset.getString(++index);
		        String intBankDistrictName = rset.getString(++index);
		        String intBankCountrySubDivision = rset.getString(++index);
		     // Beneficiary Bank Details
		        String BankDepartment = rset.getString(++index);
		        String BankSubDepartment = rset.getString(++index);
		        String BankStreetName = rset.getString(++index);
		        String BankBuildingNumber = rset.getString(++index);
		        String BankBuildingName = rset.getString(++index);
		        String BankFloor = rset.getString(++index);
		        String BankRoom = rset.getString(++index);
		        String BankPostBox = rset.getString(++index);
		        String BankPostCode = rset.getString(++index);
		        String BankTownName = rset.getString(++index);
		        String BankTownLocationName = rset.getString(++index);
		        String BankDistrictName = rset.getString(++index);
		        String BankCountrySubDivision = rset.getString(++index);
		        String BankCountry = rset.getString(++index);
				String hybridLine1 = rset.getString(++index);
				String hybridLine2 = rset.getString(++index);
				String bankHybridLine1 = rset.getString(++index);
				String bankHybridLine2 = rset.getString(++index);
				String intBankHybridLine1 = rset.getString(++index);
				String intBankHybridLine2 = rset.getString(++index);

		        String intermediaryBankDetails = null;
		        String intermediaryBankSwiftBicCode = null;
		        String intermediaryBankName = null;
		        String intermediaryBankAddressLine1 = null;
		        String intermediaryBankAddressLine2 = null;
		        String intermediaryBankDom = null;
		        String intermediaryBankCountry = null;
		        if (!REST_API.equals(data.getParameters().getString(CHANNEL))) {
			        intermediaryBankDetails = getIntermediaryBankDetails(accountId);
			        String[] details = intermediaryBankDetails.split(",");
			        intermediaryBankSwiftBicCode = details[0].replace("'", "");
			        intermediaryBankName = details[1].replace("'", "");
			        intermediaryBankAddressLine1 = details[2].replace("'", "");
			        intermediaryBankAddressLine2 = details[3].replace("'", "");
			        intermediaryBankDom = details[4].replace("'", "");
			        intermediaryBankCountry = details[5].replace("'", "");
		        } else {
		        	accountIds.add(accountId);
		        }
				// Prepare a string to hold a JavaScript array storing the
				// values of the fields
				StringBuilder fieldsValues = new StringBuilder();
				String AcNo;
				if (productType.toString().equals("CC"))
					AcNo = accountNo.substring(0, 4)+"XXXXXXXX"+accountNo.substring(12, 16);
				else
					AcNo = accountNo;
				fieldsValues.append("['")
						.append(ConvertTools.filterString(counterPartyName))
						.append("','")
						.append(ConvertTools.filterString(accountNo))
						.append("','")
						.append(ConvertTools.filterString(curCode))
						.append("','")
						.append(ConvertTools.filterString(addressLineOne))
						.append("','")
						.append(ConvertTools.filterString(addressLineTwo))
						.append("','")
						.append(ConvertTools.filterString(addressLineThree))
						.append("','")
						.append(ConvertTools.filterString(dom))
						.append("','")
						.append(ConvertTools.filterString(preApproved))
						.append("','")
						.append(ConvertTools.filterString(counterPartyNameTwo))
						.append("','")
						.append(ConvertTools.filterString(counterPartyNameThree))
						.append("','")
						.append(ConvertTools.filterString(bankName))
						.append("','")
						.append(ConvertTools.filterString(bankAddressLineOne))
						.append("','")
						.append(ConvertTools.filterString(bankAddressLineTwo))
						.append("','")
						.append(ConvertTools.filterString(bankDom))
						.append("','")
						.append(ConvertTools.filterString(branchAddressLineOne))
						.append("','")
						.append(ConvertTools.filterString(branchAddressLineTwo))
						.append("','")
						.append(ConvertTools.filterString(branchDom))
						.append("','")
						.append(ConvertTools.filterString(country))
						.append("','")
						.append(ConvertTools.filterString(isoCode))
						.append("','")
						.append(ConvertTools.filterString(bankIsoCode))
						.append("','")
						.append(ConvertTools.filterString(bankCode))
						.append("','")
						.append(ConvertTools.filterString(branchCode))
						.append("','")
						.append(ConvertTools.filterString(branchName))
						.append("','")
						.append(ConvertTools.filterString(accountId))
						.append("','")
						.append(ConvertTools.filterString(thresholdAmount))
						.append("','")
						.append(ConvertTools.filterString(thresholdCurrency))
						.append("','")
						.append(ConvertTools.filterString(beneId))
						.append("','")
						.append(ConvertTools.filterString(mailingName))
						.append("','")
						.append(ConvertTools.filterString(mailingAdd1))
						.append("','")
						.append(ConvertTools.filterString(mailingAdd2))
						.append("','")
						.append(ConvertTools.filterString(mailingAdd3))
						.append("','")
						.append(ConvertTools.filterString(mailingAdd4))
						.append("','")
						.append(ConvertTools.filterString(mailingAdd5))
						.append("','")
						.append(ConvertTools.filterString(postalCode))
						.append("','")
						.append(ConvertTools.filterString(beneCountry))
						.append("','")
						.append(ConvertTools.filterString(beneEmail1))
						.append("','")
						.append(ConvertTools.filterString(beneEmail2))
						.append("','")
						.append(ConvertTools.filterString(beneDetailPostalCode))
						.append("','")
						.append(ConvertTools.filterString(beneDetailCountry))
						.append("','")
						.append(ConvertTools.filterString(beneFax))
						.append("','")
						.append(// Added to map bene_adv_ivr_no_send
								"','")
						.append(ConvertTools.filterString(benePhone))
						.append("','")
						.append(ConvertTools.filterString(beneDescription))
						.append("','");
						if (!REST_API.equals(data.getParameters().getString(CHANNEL))) {
							fieldsValues.append(intermediaryBankDetails).append("','");
						}
						if(DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS_CASH) {
							fieldsValues.append(ConvertTools.filterString(department))
							.append("','")
							.append(ConvertTools.filterString(subDepartment))
							.append("','")
							.append(ConvertTools.filterString(streetName))
							.append("','")
							.append(ConvertTools.filterString(buildingNumber))
							.append("','")
							.append(ConvertTools.filterString(buildingName))
							.append("','")
							.append(ConvertTools.filterString(floor))
							.append("','")
							.append(ConvertTools.filterString(postBox))
							.append("','")
							.append(ConvertTools.filterString(room))
							.append("','")
							.append(ConvertTools.filterString(postCode))
							.append("','")
							.append(ConvertTools.filterString(townName))
							.append("','")
							.append(ConvertTools.filterString(townLocationName))
							.append("','")
							.append(ConvertTools.filterString(districtName))
							.append("','")
							.append(ConvertTools.filterString(countrySubDivision))
							.append("','")
							.append(ConvertTools.filterString(country))
							.append("','") 
							.append(ConvertTools.filterString(intBankDepartment))
				            .append("','")
				            .append(ConvertTools.filterString(intBankSubDepartment))
				            .append("','")
				            .append(ConvertTools.filterString(intBankStreetName))
				            .append("','")
				            .append(ConvertTools.filterString(intBankBuildingNumber))
				            .append("','")
				            .append(ConvertTools.filterString(intBankBuildingName))
				            .append("','")
				            .append(ConvertTools.filterString(intBankFloor))
				            .append("','")
				            .append(ConvertTools.filterString(intBankPostBox))
				            .append("','")
				            .append(ConvertTools.filterString(intBankRoom))
				            .append("','")
				            .append(ConvertTools.filterString(intBankPostCode))
				            .append("','")
				            .append(ConvertTools.filterString(intBankTownName))
				            .append("','")
				            .append(ConvertTools.filterString(intBankTownLocationName))
				            .append("','")
				            .append(ConvertTools.filterString(intBankDistrictName))
				            .append("','")
				            .append(ConvertTools.filterString(intBankCountrySubDivision))
				            .append("','")
				            .append(ConvertTools.filterString(BankDepartment))
				            .append("','")
				            .append(ConvertTools.filterString(BankSubDepartment))
				            .append("','")
 				            .append(ConvertTools.filterString(BankStreetName))
				            .append("','")
				            .append(ConvertTools.filterString(BankBuildingNumber))
				            .append("','")
				            .append(ConvertTools.filterString(BankBuildingName))
				            .append("','")
				            .append(ConvertTools.filterString(BankFloor))
				            .append("','")
				            .append(ConvertTools.filterString(BankPostBox))
				            .append("','")
				            .append(ConvertTools.filterString(BankRoom))
				            .append("','")
				            .append(ConvertTools.filterString(BankPostCode))
				            .append("','")
				            .append(ConvertTools.filterString(BankTownName))
				            .append("','")
				            .append(ConvertTools.filterString(BankTownLocationName))
				            .append("','")
				            .append(ConvertTools.filterString(BankDistrictName))
				            .append("','")
				            .append(ConvertTools.filterString(BankCountrySubDivision))
							.append("','")
				            .append(ConvertTools.filterString(BankCountry))
				            .append("','")
				            .append(ConvertTools.filterString(hybridLine1))
				            .append("','")
				            .append(ConvertTools.filterString(hybridLine2))
				            .append("','")
				            .append(ConvertTools.filterString(bankHybridLine1))
				            .append("','")
				            .append(ConvertTools.filterString(bankHybridLine2))
				            .append("','")
				            .append(ConvertTools.filterString(intBankHybridLine1))
				            .append("','")
				            .append(ConvertTools.filterString(intBankHybridLine2));
							}
						if(DefaultResourceProvider.ENABLE_LEI) {
							fieldsValues.append("','")
							.append(ConvertTools.filterString(leiCode));
							
						}
						fieldsValues.append("']");
				// Prepare the string of the URL to associate with the selectable cell of the table as a
				// call to the JavaScript function contained within the page.
				StringBuilder jsPassBackCall = new StringBuilder();
				jsPassBackCall.append("javascript:misys.dialog.passBack(")
						.append(FIELDS)
						.append(", ")
						.append(fieldsValues.toString())
						.append(", ")
						.append(false)
						.append(", ")
						.append("'beneficiary_accounts'")
						.append(")");
				JSONObject jsonObj = new JSONObject();

				A link = new A(jsPassBackCall.toString()).addElement(counterPartyName);
				String href = link.toString();
				String hreflink = href.substring(0,2) + " data-name = " + "\"" + counterPartyName.toUpperCase() + "\"" + " " + href.substring(2);
				jsonObj.put("ABBVNAMELINK", hreflink);
				// Hidden,
				jsonObj.put("BENEFICIARY_NAME", ConvertTools.filterNull(counterPartyName));
				// not displayed
				jsonObj.put("HEADER_BENEFICIARY_NAME", ConvertTools.filterNull(counterPartyName));
				// For IBG, the currency should always be defaulted to local currency
				if ((curCode == null) && BusinessCodes.N047_DOMESTIC_TRANSFER.equals(productType))
				{
					// fetching the bank base currency
					company = GTPSecurity.getCompany(user.getCompany_abbv_name());
					CompanySet bankSet = GTPSecurity.getRelations(company);
					Iterator itr = bankSet.elements();
					if (itr.hasNext())
					{
						GTPCompany bank = (GTPCompany) itr.next();
						jsonObj.put(
								"HEADER_BENEFICIARY_ACCOUNT_CURRENCY",
									bank.getBase_cur_code() == null ? "" : bank.getBase_cur_code());
					}
				}
				else if ((curCode == null)
						&& (BusinessCodes.N047_PICO.equals(productType)
								|| BusinessCodes.N047_PIDD.equals(productType)))
				{
					jsonObj.put(
							"HEADER_BENEFICIARY_ACCOUNT_CURRENCY",
								Localization.getGTPString(language, "NOT_APPLICABLE"));
				}
				else
				{
					jsonObj.put("HEADER_BENEFICIARY_ACCOUNT_CURRENCY", ConvertTools.filterNull(curCode));
				}
				jsonObj.put("HEADER_BENEFICIARY_ADDRESS", ConvertTools.filterNull(addressLineOne));
				if ((accountNo == null)
						&& (BusinessCodes.N047_PICO.equals(productType)
								|| BusinessCodes.N047_PIDD.equals(productType)))
				{
					jsonObj.put(
							"HEADER_BENEFICIARY_ACCOUNT",
								Localization.getGTPString(language, "NOT_APPLICABLE"));
				}
				else
				{
					jsonObj.put("HEADER_BENEFICIARY_ACCOUNT", ConvertTools.filterNull(AcNo));
				}
				
				jsonObj.put("HEADER_BENEFICIARY_DESCRIPTION", ConvertTools.filterNull(beneDescription));
				if (preApproved != null)
				{
					jsonObj.put(
							"HEADER_BENEFICIARY_PRE_APPROVED",
								Localization.getDecode(
										language,
											"N034",
											ConvertTools.filterNull(preApproved)));
				}
				jsonObj.put("BANKNAME", ConvertTools.filterNull(bankName));
				jsonObj.put("ADDRESS_LINE_1", ConvertTools.filterNull(addressLineOne));
				jsonObj.put("ADDRESS_LINE_2", ConvertTools.filterNull(addressLineTwo));
				jsonObj.put("ADDRESS_LINE_3", ConvertTools.filterNull(addressLineThree));
				jsonObj.put("DOM", ConvertTools.filterNull(dom));
				jsonObj.put("BANK_ADDRESS_LINE_1", ConvertTools.filterNull(bankAddressLineOne));
				jsonObj.put("BANK_ADDRESS_LINE_2", ConvertTools.filterNull(bankAddressLineTwo));
				jsonObj.put("BANK_DOM", ConvertTools.filterNull(bankDom));
				jsonObj.put("BANK_COUNTRY", ConvertTools.filterNull(country));
				jsonObj.put("BANK_ISO_CODE", ConvertTools.filterNull(bankIsoCode));
				jsonObj.put("BRANCH_NAME", ConvertTools.filterNull(branchName));
				jsonObj.put("BRANCH_ADDRESS_LINE_1", ConvertTools.filterNull(branchAddressLineOne));
				jsonObj.put("BRANCH_ADDRESS_LINE_2", ConvertTools.filterNull(branchAddressLineTwo));
				jsonObj.put("BRANCH_DOM", ConvertTools.filterNull(branchDom));
				jsonObj.put("COUNTRY", ConvertTools.filterNull(beneDetailCountry));
				if (!REST_API.equals(data.getParameters().getString(CHANNEL))) {
					jsonObj.put("INTERMEDIARY_BANK_SWIFT_BIC_CODE", ConvertTools.filterNull(intermediaryBankSwiftBicCode));
					jsonObj.put("INTERMEDIARY_BANK_NAME", ConvertTools.filterNull(intermediaryBankName));
					jsonObj.put("INTERMEDIARY_BANK_ADDRESS_LINE_1", ConvertTools.filterNull(intermediaryBankAddressLine1));
					jsonObj.put("INTERMEDIARY_BANK_ADDRESS_LINE_2", ConvertTools.filterNull(intermediaryBankAddressLine2));
					jsonObj.put("INTERMEDIARY_BANK_DOM", ConvertTools.filterNull(intermediaryBankDom));
					jsonObj.put("INTERMEDIARY_BANK_COUNTRY", ConvertTools.filterNull(intermediaryBankCountry));
				}
				jsonObj.put("THRESHOLD_AMT", ConvertTools.filterNull(thresholdAmount));
				jsonObj.put("THRESHOLD_CUR_CODE", ConvertTools.filterNull(thresholdCurrency));				
				if (DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS_CASH) 
				{
					jsonObj.put("DEPARTMENT", ConvertTools.filterNull(department));
					jsonObj.put("SUB_DEPARTMENT", ConvertTools.filterNull(subDepartment));
					jsonObj.put("STREET_NAME", ConvertTools.filterNull(streetName));
					jsonObj.put("BUILDING_NUMBER", ConvertTools.filterNull(buildingNumber));
					jsonObj.put("BUILDING_NAME", ConvertTools.filterNull(buildingName));
					jsonObj.put("FLOOR", ConvertTools.filterNull(floor));
					jsonObj.put("ROOM", ConvertTools.filterNull(room));
					jsonObj.put("POST_BOX", ConvertTools.filterNull(postBox));
					jsonObj.put("POST_CODE", ConvertTools.filterNull(postCode));
					jsonObj.put("TOWN_NAME", ConvertTools.filterNull(townName));
					jsonObj.put("TOWN_LOCATION_NAME", ConvertTools.filterNull(townLocationName));
					jsonObj.put("DISTRICT_NAME", ConvertTools.filterNull(districtName));
					jsonObj.put("COUNTRY_SUB_DIVISION", ConvertTools.filterNull(countrySubDivision));
					jsonObj.put("INT_BANK_DEPARTMENT", ConvertTools.filterNull(intBankDepartment));
					jsonObj.put("INT_BANK_SUB_DEPARTMENT", ConvertTools.filterNull(intBankSubDepartment));
					jsonObj.put("INT_BANK_STREET_NAME", ConvertTools.filterNull(intBankStreetName));
					jsonObj.put("INT_BANK_BUILDING_NUMBER", ConvertTools.filterNull(intBankBuildingNumber));
					jsonObj.put("INT_BANK_BUILDING_NAME", ConvertTools.filterNull(intBankBuildingName));
					jsonObj.put("INT_BANK_FLOOR", ConvertTools.filterNull(intBankFloor));
					jsonObj.put("INT_BANK_ROOM", ConvertTools.filterNull(intBankRoom));
					jsonObj.put("INT_BANK_POST_BOX", ConvertTools.filterNull(intBankPostBox));
					jsonObj.put("INT_BANK_POST_CODE", ConvertTools.filterNull(intBankPostCode));
					jsonObj.put("INT_BANK_TOWN_NAME", ConvertTools.filterNull(intBankTownName));
					jsonObj.put("INT_BANK_TOWN_LOCATION_NAME", ConvertTools.filterNull(intBankTownLocationName));
					jsonObj.put("INT_BANK_DISTRICT_NAME", ConvertTools.filterNull(intBankDistrictName));
					jsonObj.put("INT_BANK_COUNTRY_SUB_DIVISION", ConvertTools.filterNull(intBankCountrySubDivision));
					jsonObj.put("BANK_DEPARTMENT", ConvertTools.filterNull(BankDepartment));
					jsonObj.put("BANK_SUB_DEPARTMENT", ConvertTools.filterNull(BankSubDepartment));
					jsonObj.put("BANK_STREET_NAME", ConvertTools.filterNull(BankStreetName));
					jsonObj.put("BANK_BUILDING_NUMBER", ConvertTools.filterNull(BankBuildingNumber));
					jsonObj.put("BANK_BUILDING_NAME", ConvertTools.filterNull(BankBuildingName));
					jsonObj.put("BANK_FLOOR", ConvertTools.filterNull(BankFloor));
					jsonObj.put("BANK_ROOM", ConvertTools.filterNull(BankRoom));
					jsonObj.put("BANK_POST_BOX", ConvertTools.filterNull(BankPostBox));
					jsonObj.put("BANK_POST_CODE", ConvertTools.filterNull(BankPostCode));
					jsonObj.put("BANK_TOWN_NAME", ConvertTools.filterNull(BankTownName));
					jsonObj.put("BANK_TOWN_LOCATION_NAME", ConvertTools.filterNull(BankTownLocationName));
					jsonObj.put("BANK_DISTRICT_NAME", ConvertTools.filterNull(BankDistrictName));
					jsonObj.put("BANK_COUNTRY_SUB_DIVISION", ConvertTools.filterNull(BankCountrySubDivision));
					jsonObj.put("HYBRID_LINE_1", ConvertTools.filterNull(hybridLine1));
					jsonObj.put("HYBRID_LINE_2", ConvertTools.filterNull(hybridLine2));
					jsonObj.put("BANK_HYBRID_LINE_1", ConvertTools.filterNull(bankHybridLine1));
					jsonObj.put("BANK_HYBRID_LINE_2", ConvertTools.filterNull(bankHybridLine2));
					jsonObj.put("INT_BANK_HYBRID_LINE_1", ConvertTools.filterNull(intBankHybridLine1));
					jsonObj.put("INT_BANK_HYBRID_LINE_2", ConvertTools.filterNull(intBankHybridLine2));
				}
				if (DefaultResourceProvider.ENABLE_LEI) 
				{
					jsonObj.put("LEI_CODE", ConvertTools.filterNull(leiCode));
				}
			
				jsonObj.put("ID", "CP_" + count);
				if (REST_API.equals(data.getParameters().getString(CHANNEL))) {
					jsonObj.put("EMAIL_ID_1", beneEmail1);
					jsonObj.put("EMAIL_ID_2", beneEmail2);
					jsonObj.put("BRANCHCODE", branchCode);
					jsonObj.put("BRANCHNAME", branchName);
					jsonObj.put("BANKCODE", bankCode);
					jsonObj.put("BANKNAME", bankName);
					if (BusinessCodes.N047_PIDD.equals(productType) || BusinessCodes.N047_PICO.equals(productType)) {
						jsonObj.put("COUNTERPARTY_ADDRESS_LINE_1", addressLineOne);
						jsonObj.put("COUNTERPARTY_ADDRESS_LINE_2", addressLineTwo);
						jsonObj.put("COUNTERPARTY_ADDRESS_LINE_3", addressLineThree);
						jsonObj.put("BENEFICIARY_NAME_2", counterPartyNameTwo);
						jsonObj.put("BENEFICIARY_NAME_3", counterPartyNameThree);
						jsonObj.put("BENEFICIARY_POSTAL_CODE", beneDetailPostalCode);
						jsonObj.put("BENEFICIARY_COUNTRY", beneDetailCountry);
						jsonObj.put("BENEFICIARY_ADDRESS_LINE_4", dom);
					}
					if(getFilteredBeneficiaryAccounts(data,jsonObj)) {
						jsonObj.put("ACCOUNT_ID", accountId);
						jsonParentArray.put(jsonObj);
					}	
				} else {
					jsonParentArray.put(jsonObj);
				}
			}
			if (REST_API.equals(data.getParameters().getString(CHANNEL))
					&& (BusinessCodes.N047_MT103.equals(productType) || BusinessCodes.N047_MT101.equals(productType))) {
				updateIntermediaryBankDetails(jsonParentArray, accountIds);
			}
			
			if (data.getParameters().containsKey(SORTORDER)) {
				jsonParentArray = sortJSONArray(data,jsonParentArray);
			}
			jsonParentObject.put("items", jsonParentArray);
			rset.close();
			stmt.close();
			// prevent closing twice
			stmt = null;
		}
		catch (Exception e)
		{
			LOG.error("Error on List of Static Counterparties : ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return jsonParentObject.toString();
	
	}
	
	/**
	 * Updates the intermediary bank details in the provided JSON array based on the given beneficiary account IDs.
	 *
	 * @param jsonParentArray the JSON array containing beneficiary account information
	 * @param accountIds the list of beneficiary account IDs to retrieve intermediary bank details for
	 */
	private void updateIntermediaryBankDetails(JSONArray jsonParentArray, List<String> accountIds)
	{
		Map<String, Map<String, String>> intermediaryBankDetailsMap = getBeneficiaryIntermediaryBankDetails(accountIds);
		for (int i = 0; i < jsonParentArray.length(); i++) {
			JSONObject jsonObj = jsonParentArray.getJSONObject(i);
			String accountId = jsonObj.getString("ACCOUNT_ID");
			if (intermediaryBankDetailsMap.containsKey(accountId)) {
				Map<String, String> details = intermediaryBankDetailsMap.get(accountId);
				for (Map.Entry<String, String> entry : details.entrySet()) {
					String key = entry.getKey();
					String value = entry.getValue();
					if (value != null) {
						jsonObj.put(key.toUpperCase(), ConvertTools.filterNull(value.replace("'", "")));
					}
				}
			}
		}
	}
	
	private String getIntermediaryBankDetails(String accountId)
	{
		String intermediaryBankSwiftBicCode = StringUtils.EMPTY;
		String intermediaryBankName = StringUtils.EMPTY;
		String intermediaryBankAddressLine1 = StringUtils.EMPTY;
		String intermediaryBankAddressLine2 = StringUtils.EMPTY;
		String intermediaryBankDom = StringUtils.EMPTY;
		String intermediaryBankCountry = StringUtils.EMPTY;
		StringBuilder returnParams = new StringBuilder();
		Connection con = null;
		StringBuilder query = new StringBuilder();
		List<Object> bindVarList = new ArrayList<Object>();
		PreparedStatement stmt = null;
		ResultSet rset = null;
		query.append("select name, string_value ");
		query.append(" from ").append(TechnicalResourceProvider.TABLE_MASTER_OBJECTDATA);
		query.append(" where element_id = ?");
		bindVarList.add(accountId);
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(stmt, bindVarList);
			rset = stmt.executeQuery();
			String temp;
			for (; rset.next();)
			{
				int index = 0;
				temp = rset.getString(++index);
				if (temp.equals("intermediary_bank_swift_bic_code"))
				{
					intermediaryBankSwiftBicCode = rset.getString(++index);
				}
				else if (temp.equals("intermediary_bank_name"))
				{
					intermediaryBankName = rset.getString(++index);
				}
				else if (temp.equals("intermediary_bank_address_line_1"))
				{
					intermediaryBankAddressLine1 = rset.getString(++index);
				}
				else if (temp.equals("intermediary_bank_address_line_2"))
				{
					intermediaryBankAddressLine2 = rset.getString(++index);
				}
				else if (temp.equals("intermediary_bank_dom"))
				{
					intermediaryBankDom = rset.getString(++index);
				}
				else if (temp.equals("intermediary_bank_country"))
				{
					intermediaryBankCountry = rset.getString(++index);
				}
				/*else if(temp.equals("intermediary_bank_clearing_code"))
					{
						intermediaryBankClearingCode  = rset.getString(++index);
					}
					else if(temp.equals("intermediary_bank_clearing_code_desc"))
					{
						intermediaryBankClearingCodeDesc  = rset.getString(++index);
					}*/
			}
			returnParams.append(ConvertTools.filterString(intermediaryBankSwiftBicCode))
					.append("','")
					.append(ConvertTools.filterString(intermediaryBankName))
					.append("','")
					.append(ConvertTools.filterString(intermediaryBankAddressLine1))
					.append("','")
					.append(ConvertTools.filterString(intermediaryBankAddressLine2))
					.append("','")
					.append(ConvertTools.filterString(intermediaryBankDom))
					.append("','")
					.append(ConvertTools.filterString(intermediaryBankCountry));
			/*.append("','")
			.append(ConvertTools.filterString(intermediaryBankClearingCode))
			.append("','")
			.append(ConvertTools.filterString(intermediaryBankClearingCodeDesc));*/
			return returnParams.toString();
		}
		catch (Exception e)
		{
			LOG.error("Error on List of Static Counterparties : ", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return intermediaryBankSwiftBicCode;
	}
	
	/**
	 * Retrieves beneficiary intermediary bank details for a list of account IDs.
	 *
	 * @param accountIds a list of account IDs for which to retrieve the details.
	 * @return a map where the key is the account ID and the value is another map containing the details
	 *         with the detail name as the key and the detail value as the value.
	 */
	private Map<String, Map<String, String>> getBeneficiaryIntermediaryBankDetails(List<String> accountIds) {
	    Map<String, Map<String, String>> accountDetailsMap = new HashMap<>();
	    Connection con = null;
	    PreparedStatement stmt = null;
	    ResultSet rset = null;

	    try {
	        con = PoolBrokerService.getConnection();
	        int batchSize = 1000;
	        for (int i = 0; i < accountIds.size(); i += batchSize) {
	            int end = Math.min(i + batchSize, accountIds.size());
	            List<String> batch = accountIds.subList(i, end);
	            StringBuilder query = new StringBuilder();
	            query.append("select element_id, name, string_value ");
	            query.append(" from ").append(TechnicalResourceProvider.TABLE_MASTER_OBJECTDATA);
	            query.append(" where element_id in (");
	            query.append(batch.stream().map(id -> " ? ").collect(Collectors.joining(",")));
	            query.append(")");
	            
	            List<Object> bindVarList = batch.stream().collect(Collectors.toList());
				try {
					stmt = con.prepareStatement(query.toString());
					Utils.bindValueToPreparedStatement(stmt, bindVarList);
					rset = stmt.executeQuery();
					while (rset.next()) {
						String elementId = rset.getString("element_id");
						String name = rset.getString("name");
						String value = rset.getString("string_value");

						Map<String, String> detailsMap = accountDetailsMap.getOrDefault(elementId, new HashMap<>());
						detailsMap.put(name, ConvertTools.filterString(value));

						accountDetailsMap.put(elementId, detailsMap);
					}
				} finally {
					Utils.closeResources(con, stmt, rset);
				}
	        }
	    } catch (Exception e) {
	        LOG.error("Error on List of Static Counterparties : ", e);
	    } finally {
	        Utils.closeResources(con, stmt, rset);
	    }
	    return accountDetailsMap;
	}

	/**
	 * @param data
	 * @param params
	 * @return
	 */
	private String getUserAccounts(RunData data, ParameterParser params)
	{
		LOG.info("getUserAccounts method starts");
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		UserAccountSet userAccounts = user.getAccounts();
		JSONObject jsonGridParentObject = new JSONObject();
		String FIELDS = params.getString(FIELDS_PARAMETER);
		String entity = params.getString(ENTITY);
		String bankAbbvName = params.getString(BANK_ABBV_NAME);
		String excludedValue = params.getString(EXCLUDED_VALUE);
		String productTypesParam = params.getString(PRODUCTS_PARAMETER);
		String debitOrCreditOrPlacement = params.getString(DEBIT_OR_CREDIT);
		String parameter = params.getString(PARAMETER);
		String ccy_codes = params.getString(CCY_CODES);
		String subproductcode = params.getString("subproductcode");
		boolean isForFtCreditAcct = false;
		if(BusinessCodes.N001_FT.equals(productTypesParam) && !StringUtils.isEmpty(subproductcode)) {
			productTypesParam = productTypesParam.concat(COLON +subproductcode);
		}
		String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
		
		if (((BusinessCodes.N001_FT.concat(COLON + BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL))
				.equals(productTypesParam)
				|| (BusinessCodes.N001_FT.concat(COLON + BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL))
						.equals(productTypesParam))
				&& (FIELDS.contains("beneficiary_reference"))) {
			//is this get account function called for FT credit account list
			isForFtCreditAcct = true;
		}
		String accountType = "", accountOwnerType = "", bicCode = "";
		LOG.info("entity id added to fetch the entity nicknames:");
		int entityId = 0;
		List<String> emptyNicknameAccList = new ArrayList<String>();
		// This parameter holds value only when non-cash (other than FT)products searching for User
		// Accounts
		String ownerType = params.getString(OWNERTYPE);
		String requiredAccountTypes = params.getString(ACCOUNTTYPE);
		boolean isSearchScreen = params.getBoolean("isSearchScreen");
		if (entity != null && StringUtils.isBlank(entity) && isSearchScreen)
		{
			entity = TechnicalResourceProvider.WILDCARD;
		}
		LOG.info("current entity id is fetched from the list of entities:");
		List<Entity> entityList = user.getEntities();
		for (Entity ent : entityList)
		{
			if (ent.getAbbv_name() != null && ent.getAbbv_name().getValue().equals(entity))
			{
				entityId = ent.getEntity_id().getValue();
				break;
			}
		}
		String[] accountTypes = StringUtils.split(requiredAccountTypes, ",");
		List accountTypesList = null;
		if (accountTypes != null)
		{
			accountTypesList = Arrays.asList(accountTypes);
		}
		boolean productFlag = true;
		try
		{
			if (entity != null
					&& entity.equals(TechnicalResourceProvider.WILDCARD)
						&& GTPSecurityCheck.hasPermission(
								data,
									PermissionsResourceProvider.ACCOUNT_NICKNAME_ACCESS))
			{
				jsonGridParentObject.put("identifier", "ACCOUNTNOENTITYID");
			}
			else
			{
				jsonGridParentObject.put("identifier", "ACCOUNTNO");
			}
			/*jsonGridParentObject.put("identifier", "ACCOUNTNOENTITYID");*/
			jsonGridParentObject.put("label", "ACCOUNTNO");
			JSONArray jsonGridItemsParentArray = new JSONArray();
			String[] productTypes = StringUtils.split(productTypesParam, ",");
			String[] ccyCodes = StringUtils.split(ccy_codes, ",");
			List ccyCodesList = null;
			if (ccyCodes != null)
			{
				ccyCodesList = Arrays.asList(ccyCodes);
			}
			Entity userEntity = user.getEntity(entity);
			Comparator accountComparator = new Comparator<Account>()
			{

				public int compare(Account a1, Account a2)
				{
					return a1.getAccount_id()
							.getStringValue()
							.compareTo(a2.getAccount_id().getStringValue());
				}
			};
			Set<Account> accounts;
			accounts = userAccounts.getAccountsFromEntity(entity, bankAbbvName, accountComparator);
			// accounts from singleBank customer, if any
			if (!GTPSecurity.isGroupCustomer(user)
					|| (GTPSecurity.isGroupCustomer(user)
							&& TechnicalResourceProvider.WILDCARD.equalsIgnoreCase(bankAbbvName)))
			{
				accounts.addAll(userAccounts.getAccounts().values());
			}
			Integer customerId = user.getCompanyId();
			CustomerAccountSet customerAccountSet = new CustomerAccountSet();
			customerAccountSet.retrieveAccountNoReferenceByCustomerId(customerId.toString());
			HashMap<String, String> accountReferenceMap = customerAccountSet.getAccountReferenceMap();
			List<EntityAccount> entityAccounts = new ArrayList<EntityAccount>();
			List<EntityAccount> finalList = new ArrayList<EntityAccount>();
			int entityAccountsSize = userAccounts.getUserEntityAccounts().size();
			Map<Integer, List<EntityAccount>> entityAccountsList = userAccounts.getUserEntityAccounts();
			if (entity != null)
			{
				if (entity.equals(TechnicalResourceProvider.WILDCARD))
				{
					for (int i = 0; i < entityAccountsSize; i++)
					{
						int key = entityList.get(i).getEntity_id().getValue();
						List<EntityAccount> li = entityAccountsList.get(key);
						if (li != null)
						{
							finalList.addAll(li);
						}
						entityAccounts.addAll(finalList);
						finalList.clear();
					}
				}
				else
				{
					entityAccounts = userAccounts.getUserEntityAccounts().get(entityId);
				}
			}
			String nickName = null;
			for (Account account : accounts)
			{
//				CRD account type customization
				if(
						(
								account.getAccount_type().getValue().equals(CC_ACCOUNT_TYPE) &&
								(!productTypesParam.equals("FT:CRD") || !CREDIT.equals(debitOrCreditOrPlacement))
						) ||
						(
								!account.getAccount_type().getValue().equals(CC_ACCOUNT_TYPE) && 
								(productTypesParam.equals("FT:CRD") && CREDIT.equals(debitOrCreditOrPlacement))
						)
					)
				{
					continue;
					// do not display this account
				}
				
//				MF product type customization(Only show EGP accounts)
				if (productTypesParam.equals("FT:MF")){
					if(!account.getCur_code().getValue().equals(EGP)) {
						continue;
						// do not display this account
					}
				}
				
				if ((productTypesParam.equals("FT:MF") || productTypesParam.equals("TD:CSTD")) && parameter != null && !parameter.equals(""))
				{
					if(account.getBo_cust_number().getValue() != null)
					{
						if(!account.getBo_cust_number().getValue().equals(parameter))
						{
							continue;
						}
					}
					else
					{
						continue;
					}
				}
				if (StringUtils.isNotEmpty(entity) && DefaultResourceProvider.NICKNAME_ENABLED
							&& GTPSecurityCheck.hasPermission(
									data,
										PermissionsResourceProvider.ACCOUNT_NICKNAME_ACCESS))
				{
					for (EntityAccount entityAccountPair : entityAccounts)
					{
						if (entityAccountPair.getAccount_id()
								.getValue()
								.equals(account.getAccount_id().getValue())
								&& entity != null)
						{
							nickName = entityAccountPair.getBulkField("nick_name").getStringValue();
							entityId = entityAccountPair.getEntity_id().getValue();
							// if entity is *, consider all entities and find out to which entity the
							// account being processed belongs to.
							if (TechnicalResourceProvider.WILDCARD.equals(entity))
							{
								userEntity = userAccounts.getEntityOfAccount(user, account);
							}
							// specific to account summary and balances, allow only accounts with
							// permission to view statement
							if (UserAccountSet.ViewSTMT.equals(parameter))
							{
								boolean acctStmtDisplayFlag = DefaultResourceProvider.CUSTOMER_INACTIVE_ACOCUNTSUMMARY_DISPLAY;
								if (!acctStmtDisplayFlag
										&& BusinessCodes.N034_NO
												.equals(account.getActv_flag().getValue()))
								{
									continue;
								}
								List<String> viewStmt = userAccounts.getAccountProperties(
										account.getAccount_id().getValue(),
											userEntity == null ? null
													: userEntity.getEntity_id().getValue(),
											UserAccountSet.ViewSTMT);
								if ((viewStmt.isEmpty())
										|| ((!viewStmt.isEmpty())
												&& !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
								{
									continue;
								}
							}
							else
							{
								// Inactive Account will not display as part of Fund transfer.
								if (BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
								{
									continue;
								}
							}
							if ((ccyCodesList != null)
									&& !ccyCodesList.contains(account.getCur_code().getValue()))
							{
								continue;
							}
							Set subProductSet = new HashSet();
							String accountId = account.getAccount_id().getStringValue();
							String accountNo = account.getAccount_no().getStringValue();
							accountType = account.getAccount_type().getValue();
							accountOwnerType = account.getOwner_type().getValue();
							bicCode = account.getIso_code().getValue();
							List<String> accountProducts = userAccounts.getAccountProperties(
									account.getAccount_id().getValue(),
										userEntity == null ? null : userEntity.getEntity_id().getValue(),
										UserAccountSet.PRODUCT);
							String excludedaccttype = account.getAccount_type().getStringValue();
							if ((accountTypesList != null)
									&& (!accountTypesList.isEmpty())
										&& (!accountTypesList.contains(accountType)))
							{
								continue;
							}
							boolean isValidProductAccount = false;
							if ("*".equals(productTypesParam)
									&& (accountProducts != null)
										&& !accountProducts.isEmpty())
							{
								isValidProductAccount = true;
							}
							else
							{
								for (int i = 0; (i < productTypes.length) && !isValidProductAccount; i++)
								{
									if ((accountProducts != null)
											&& accountProducts.contains(productTypes[i]))
									{
										isValidProductAccount = true;
									}
								}
							}
							// pab
							List<String> pab = userAccounts.getAccountProperties(
									account.getAccount_id().getValue(),
										userEntity == null ? null : userEntity.getEntity_id().getValue(),
										UserAccountSet.PAB);
							String pabFlag;
							if ((pab != null)
									&& (!pab.isEmpty())
										&& pab.get(0).equals(BusinessCodes.N034_YES))
							{
								pabFlag = BusinessCodes.N034_YES;
							}
							else
							{
								pabFlag = BusinessCodes.N034_NO;
							}
							// If the request contains internal/external parameter then the following
							// block will be executed
							if ((ownerType != null) && (ownerType.length() > 0))
							{
								if (INTERNAL.equalsIgnoreCase(ownerType))
								{
									ownerType = BusinessCodes.N081_CUSTOMER;
								}
								else if (EXTERNAL.equalsIgnoreCase(ownerType))
								{
									ownerType = BusinessCodes.N081_OTHER_BANK;
								}
								// If request sent for internal accounts, if the current account is
								// external account then skip this iteration. Or,if request sent for
								// external accounts, if the current account is internal account then
								// skip this iteration.
								if ((BusinessCodes.N081_CUSTOMER.equals(ownerType)
										&& BusinessCodes.N081_OTHER_BANK
												.equals(account.getOwner_type().getValue()))
										|| (BusinessCodes.N081_OTHER_BANK.equals(ownerType)
												&& BusinessCodes.N081_CUSTOMER
														.equals(account.getOwner_type().getValue())))
								{
									continue;
								}
							}
							String debitEnabled = null;
							String creditEnabled = null;
							String depositType = null;
							String productType = null;
							String placementEnabled = null;
							// filtering accounts based on credit/debit should be for Cash products.For
							// non-cash (other than FT) products will be showing the internal accounts
							// irrespective of credit/debit.
							if ((ownerType == null) && !"*".equals(productTypesParam))
							{
								ObjectData actObjData = account.getObjectData();
								String bankAcctType = actObjData
										.getField(UserAccountTools.BANK_ACCOUNT_TYPE) == null
												? LargeParameterData.DATA_NOT_SET
												: account.getObjectData()
														.getField(UserAccountTools.BANK_ACCOUNT_TYPE)
														.getStringValue();
								String bankAcctProductType = actObjData
										.getField(UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE) == null
												? LargeParameterData.DATA_NOT_SET
												: actObjData.getField(
														UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE)
														.getStringValue();
								String custAcctType = actObjData
										.getField(UserAccountTools.CUSTOMER_ACCOUNT_TYPE) == null
												? LargeParameterData.DATA_NOT_SET
												: actObjData
														.getField(UserAccountTools.CUSTOMER_ACCOUNT_TYPE)
														.getStringValue();
								String actCurCode = account.getCur_code() == null
										? LargeParameterData.DATA_NOT_SET
										: account.getCur_code().getStringValue();
								String acctOwnType = account.getOwner_type() == null
										? LargeParameterData.DATA_NOT_SET
										: account.getOwner_type().getStringValue();
								// Retrieves the best match for the current account parameters
								LargeParameterData accountsLData = UserAccountTools
										.getProductTypeMapping(
												bankAcctType,
													bankAcctProductType,
													custAcctType,
													actCurCode,
													acctOwnType);
								List<String> productCodeList = new ArrayList<String>();
								List<String> subProductCodeList = new ArrayList<String>();
								for (int i = 0; i < productTypes.length; i++)
								{
									StringTokenizer st = new StringTokenizer(productTypes[i], COLON);
									if (st.hasMoreElements())
									{
										productCodeList.add(i, st.nextElement().toString());
									}
									if (st.hasMoreElements())
									{
										subProductCodeList.add(i, st.nextElement().toString());
									}
								}
								if (!UserAccountSet.ViewSTMT.equals(parameter))
								{
									boolean matchingParameterFound = false;
									for (Iterator<Map<String, String>> iter = accountsLData.getData()
											.iterator(); iter.hasNext();)
									{
										Map<String, String> ldata = iter.next();
										String productCode = ldata
												.get(LargeParameterData.PARAMETER_DATA_5);
										String subProductCode = ldata
												.get(LargeParameterData.PARAMETER_DATA_1);
										if ((productCodeList.contains(productCode)
												|| "*".equals(productCode)
													|| "**".equals(productCode))
												&& (subProductCodeList.contains(subProductCode)
														|| "*".equals(subProductCode)
															|| "**".equals(subProductCode)))
										{
											debitEnabled = ldata
													.get(LargeParameterData.PARAMETER_DATA_2);
											creditEnabled = ldata
													.get(LargeParameterData.PARAMETER_DATA_3);
											depositType = ldata.get(LargeParameterData.PARAMETER_DATA_4);
											productType = ldata.get(LargeParameterData.PARAMETER_DATA_5);
											placementEnabled = ldata
													.get(LargeParameterData.PARAMETER_DATA_6);
											matchingParameterFound = true;
											break;
										}
									}
									if (!matchingParameterFound)
									{
										continue;
									}
								}
								// If debit account only, check account if enabled for debit
								if ((debitOrCreditOrPlacement != null)
										&& DEBIT.equals(debitOrCreditOrPlacement)
											&& !BusinessCodes.N034_YES.equals(debitEnabled))
								{
									continue;
									// do not display this account
								}
								else if ((debitOrCreditOrPlacement != null)
										&& CREDIT.equals(debitOrCreditOrPlacement)
											&& !BusinessCodes.N034_YES.equals(creditEnabled))
								{
									continue;
									// do not display this account
								}
								else if ((debitOrCreditOrPlacement != null)
										&& PLACEMENT.equals(debitOrCreditOrPlacement)
											&& !BusinessCodes.N034_YES.equals(placementEnabled))
								{
									continue;
									// do not display this account
								}
							}
							// } do not display this account if it has to be excluded
							if ((excludedValue != null) && accountNo.equals(excludedValue))
							{
								// do not display this account
								continue;
							}
							// do not display DDA account in account summary lookup
							if (excludedaccttype.equals(BusinessCodes.N068_SETTLEMENT_ACCOUNT)
									&& ((requiredAccountTypes != null)
											&& !requiredAccountTypes
													.contains(BusinessCodes.N068_SETTLEMENT_ACCOUNT)))
							{
								continue;
							}
							// do not include term deposit account in the list of debit accounts if it is
							// term deposit initiation
							if ((debitOrCreditOrPlacement != null)
									&& (DEBIT.equals(debitOrCreditOrPlacement)
											|| CREDIT.equals(debitOrCreditOrPlacement))
										&& (productTypesParam != null)
										&& productTypesParam
												.contains(BusinessCodes.N047_CASH_TERM_DEPOSIT)
										&& excludedaccttype
												.equals(BusinessCodes.N068_TERM_DEPOSIT_ACCOUNT))
							{
								continue;
							}
							else if ((productTypes.length != 0)
									&& !isValidProductAccount
										&& !UserAccountSet.ViewSTMT.equals(parameter))
							{
								// For Cash products only it should validate whether the current account
								// is valid for product.From Non-cash products lookup there won't be
								// product code available. do not display this account
								continue;
							}
							else // do not display this account if it is not enabled for the specified
									// products
							{
								String curCode = account.getCur_code().getStringValue();
								String description = account.getDescription().getStringValue();
								String accountName = account.getAcct_name().getStringValue();
								if (entity == null)
								{
									nickName = account.getNickname().getStringValue();
								}
								String bankName = null;
								if (GTPSecurity.isGroupCustomer(user))
								{
									bankName = account.getBank_abbv_name().getStringValue();
								}
								// Get the customer reference for a given account
								String custRef = accountReferenceMap
										.get(account.getAccount_no().getStringValue());
								
								if ((BusinessCodes.N001_FT.concat(COLON+BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL)).equals(productTypesParam)
										|| (BusinessCodes.N001_FT.concat(COLON+BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL)).equals(productTypesParam))
									{
									String ApptRefOfTheTransaction = data.getParameters()
											.getString("issuing_bank_customer_reference");
									//if the account does not belong to the issuing bank reference chosen by the customer, 
									//then no need to display the account.
									if (!(Crypto.decrypt(ApptRefOfTheTransaction).equals(custRef))) {
										continue;
									}
									else if(!isForFtCreditAcct){
										//We do not want the custRef to have encrypted value for Credit account(beneficiaries)
										//as we need to save this value directly as counterparty(beneficiary) reference
										custRef=ApptRefOfTheTransaction;
									}
								}
								JSONArray jsonLinkArr = new JSONArray();
								if (BusinessCodes.N001_TD.equalsIgnoreCase(productTypesParam)
										&& (parameter != null)
											&& (parameter.length() > 0))
								{
									if ((productType != null)
											&& productType.equalsIgnoreCase(productTypesParam)
												&& (depositType != null)
												&& (depositType.length() > 0)
												&& depositType.equals(parameter))
									{
										productFlag = true;
									}
									else
									{
										productFlag = false;
									}
								}
								if (productFlag)
								{
									for (String subProduct : userAccounts.getAccountProperties(
											account.getAccount_id().getValue(),
												userEntity == null ? null
														: userEntity.getEntity_id().getValue(),
												UserAccountSet.PRODUCT))
									{
										subProductSet.add(subProduct);
									}
									List listProductTypes = Arrays.asList(productTypes);
									if (!listProductTypes.contains("*"))
									{
										subProductSet.retainAll(listProductTypes);
									}
									for (Iterator ite = subProductSet.iterator(); ite.hasNext();)
									{
										JSONObject jsonData = new JSONObject();
										String subProduct = (String) ite.next();
										int index = subProduct.indexOf(COLON);
										if (index == -1)
										{
											subProduct = "*";
										}
										else
										{
											subProduct = subProduct.substring(index + 1);
										}
										jsonData.put("value", subProduct);
										String name = Localization
												.getDecode(language, "N047", subProduct);
										jsonData.put("name", name.replace("'", "&#92;&#39;"));
										jsonLinkArr.put(jsonData);
									}
									// }
									String tempJson = jsonLinkArr.toString();
									// Prepare a string to hold a JavaScript array storing the values of
									// the fields
									String replacedJson = tempJson.replace("\"", "'");
									StringBuilder fieldsValues = new StringBuilder();
						//calling the get balance function to return the available balance for the account 
						
						Map balance = getBalance(account);
						String availableBalance = balance.get(AVAILABLE_BALANCE) == null ? "" : balance.get(
								AVAILABLE_BALANCE).toString();
						//end
						//Added by bank Feb13
						List<String> viewStmt = userAccounts.getAccountProperties(account.getAccount_id()
								.getValue(), userEntity == null ? null : userEntity.getEntity_id()
								.getValue(), UserAccountSet.ViewSTMT);
						if ((viewStmt.size() <= 0)
								|| ((viewStmt.size() > 0) && !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
						{
							availableBalance = "" ;
						}
						
						// End - Added by bank Feb13
						
						
						String AcNo;
						if (accountType.toString().equals("06"))
							AcNo = accountNo.substring(0, 4)+"XXXXXXXX"+accountNo.substring(12, 16);
						else
							AcNo = accountNo;
									fieldsValues.append("['")
											.append(ConvertTools.filterString(accountName))
											.append("','")
											.append(ConvertTools.filterString(accountNo))
											.append("','")
											.append(ConvertTools.filterString(accountId))
											.append("','")
											.append(ConvertTools.filterString(curCode))
											.append("','")
											.append(ConvertTools.filterString(description))
											.append("','")
											.append(ConvertTools.filterString(pabFlag))
											.append("',")
											.append(replacedJson)
											.append(",'")
											.append(ConvertTools.filterString(accountType))
											.append("','")
											.append(ConvertTools.filterString(accountOwnerType))
											.append("','")
											.append(ConvertTools.filterString(custRef))
											.append("','")
											.append(ConvertTools.filterString(bicCode))
											.append("','")
											.append(nickName);
						fieldsValues.append("','").append(ConvertTools.filterString(bankName));
						//adding the reutrn field here to return the balance here 
						fieldsValues.append(ConvertTools.filterString(availableBalance));
						//end
									fieldsValues.append("']");
									StringBuilder jsPassBackCall = new StringBuilder();
									jsPassBackCall.append("javascript:misys.dialog.passBack(")
											.append(FIELDS)
											.append(", ")
											.append(fieldsValues.toString())
											.append(")");
									A link = new A(jsPassBackCall.toString())
											.addElement(SecurityUtils.encodeHTML(accountNo));
									JSONObject jsonLinkObj = new JSONObject();
									if (!StringUtils.isEmpty(nickName))
									{
										jsonLinkObj.put("ACCOUNTNO", link);
										jsonLinkObj.put("CURCODE", curCode);
										jsonLinkObj.put("DESCRIPTION", description);
										jsonLinkObj.put("ACCOUNT_TYPE_DESCRIPTION", description);
										jsonLinkObj.put("NICKNAME", nickName);
										jsonLinkObj.put("ACCOUNTNOENTITYID", accountNo + "_" + entityId);
										jsonLinkObj.put("REFERENCE", custRef);
										jsonLinkObj.put("ACCT_NAME", accountName);
										jsonLinkObj.put("PAB", "Y".equals(pabFlag)? YES: NO);
										if (GTPSecurity.isGroupCustomer(user))
										{
											jsonLinkObj.put("BANKNAME", bankName);
										}
										jsonLinkObj.put(
												"ACCOUNTNOTEMP",
													ConvertTools.filterNull(accountNo));
									}
									else if (!emptyNicknameAccList.contains(accountNo))
									{
										jsonLinkObj.put("PAB", "Y".equals(pabFlag)? YES: NO);
										jsonLinkObj.put("ACCOUNTNO", link);
										jsonLinkObj.put("CURCODE", curCode);
										jsonLinkObj.put("DESCRIPTION", description);
										jsonLinkObj.put("ACCOUNT_TYPE_DESCRIPTION", description);
										jsonLinkObj.put("NICKNAME", nickName);
										jsonLinkObj.put("ACCOUNTNOENTITYID", accountNo + "_" + entityId);
										jsonLinkObj.put("REFERENCE", custRef);
										jsonLinkObj.put("ACCT_NAME", accountName);
										if (GTPSecurity.isGroupCustomer(user))
										{
											jsonLinkObj.put("BANKNAME", bankName);
										}
										emptyNicknameAccList.add(accountNo);
										jsonLinkObj.put(
												"ACCOUNTNOTEMP",
													ConvertTools.filterNull(accountNo));
									}
									if (jsonLinkObj.length() != 0)
									{
										if (REST_API.equals(data.getParameters().getString(CHANNEL))) {
											if(getFilteredUserAccounts(data,jsonLinkObj)) {
												jsonGridItemsParentArray.put(jsonLinkObj);
											}
										} else {
											jsonGridItemsParentArray.put(jsonLinkObj);
										}
									}
								}
							}
						}
					}
				}
				else
				{
					// if entity is *, consider all entities and find out to which entity the account
					// being processed belongs to.
					if (TechnicalResourceProvider.WILDCARD.equals(entity))
					{
						userEntity = userAccounts.getEntityOfAccount(user, account);
					}
					// specific to account summary and balances, allow only accounts with permission to
					// view statement
					if (UserAccountSet.ViewSTMT.equals(parameter))
					{
						boolean acctStmtDisplayFlag = DefaultResourceProvider.CUSTOMER_INACTIVE_ACOCUNTSUMMARY_DISPLAY;
						if (!acctStmtDisplayFlag
								&& BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
						{
							continue;
						}
						List<String> viewStmt = userAccounts.getAccountProperties(
								account.getAccount_id().getValue(),
									userEntity == null ? null : userEntity.getEntity_id().getValue(),
									UserAccountSet.ViewSTMT);
						//205 fix account issue
						if (viewStmt==null) {
							continue;
						}
						if ((viewStmt.size() <= 0)
								|| ((viewStmt.size() > 0)
										&& !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
						{
							continue;
						}
					}
					else
					{
						// Inactive Account will not display as part of Fund transfer.
						if (BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
						{
							continue;
						}
					}
					if ((ccyCodesList != null)
							&& !ccyCodesList.contains(account.getCur_code().getValue()))
					{
						continue;
					}
					Set subProductSet = new HashSet();
					String accountId = account.getAccount_id().getStringValue();
					String accountNo = account.getAccount_no().getStringValue();
					accountType = account.getAccount_type().getValue();
					accountOwnerType = account.getOwner_type().getValue();
					bicCode = account.getIso_code().getValue();
					List<String> accountProducts = userAccounts.getAccountProperties(
							account.getAccount_id().getValue(),
								userEntity == null ? null : userEntity.getEntity_id().getValue(),
								UserAccountSet.PRODUCT);
					String excludedaccttype = account.getAccount_type().getStringValue();
					if ((accountTypesList != null) && (!accountTypesList.isEmpty()))
					{
						if (!accountTypesList.contains(accountType))
						{
							continue;
						}
					}
					boolean isValidProductAccount = false;
					if ("*".equals(productTypesParam)
							&& (accountProducts != null)
								&& !accountProducts.isEmpty())
					{
						isValidProductAccount = true;
					}
					else
					{
						for (int i = 0; (i < productTypes.length) && !isValidProductAccount; i++)
						{
							if ((accountProducts != null) && accountProducts.contains(productTypes[i]))
							{
								isValidProductAccount = true;
							}
						}
					}
					// pab
					List<String> pab = userAccounts.getAccountProperties(
							account.getAccount_id().getValue(),
								userEntity == null ? null : userEntity.getEntity_id().getValue(),
								UserAccountSet.PAB);
					String pabFlag;
					if ((pab != null) && (pab.size() > 0) && pab.get(0).equals(BusinessCodes.N034_YES))
					{
						pabFlag = BusinessCodes.N034_YES;
					}
					else
					{
						pabFlag = BusinessCodes.N034_NO;
					}
					// If the request contains internal/external parameter then the following block will
					// be executed
					if ((ownerType != null) && (ownerType.length() > 0))
					{
						if (INTERNAL.equalsIgnoreCase(ownerType))
						{
							ownerType = BusinessCodes.N081_CUSTOMER;
						}
						else if (EXTERNAL.equalsIgnoreCase(ownerType))
						{
							ownerType = BusinessCodes.N081_OTHER_BANK;
						}
						// If request sent for internal accounts, if the current account is external
						// account then skip this iteration. Or,if request sent for external accounts, if
						// the current account is internal account then skip this iteration.
						if ((BusinessCodes.N081_CUSTOMER.equals(ownerType)
								&& BusinessCodes.N081_OTHER_BANK
										.equals(account.getOwner_type().getValue()))
								|| (BusinessCodes.N081_OTHER_BANK.equals(ownerType)
										&& BusinessCodes.N081_CUSTOMER
												.equals(account.getOwner_type().getValue())))
						{
							continue;
						}
					}
					String debitEnabled = null;
					String creditEnabled = null;
					String depositType = null;
					String productType = null;
					String placementEnabled = null;
					// filtering accounts based on credit/debit should be for Cash products.For non-cash
					// (other than FT) products will be showing the internal accounts irrespective of
					// credit/debit.
					if ((ownerType == null) && !"*".equals(productTypesParam))
					{
						ObjectData actObjData = account.getObjectData();
						String bankAcctType = actObjData
								.getField(UserAccountTools.BANK_ACCOUNT_TYPE) == null
										? LargeParameterData.DATA_NOT_SET
										: account.getObjectData()
												.getField(UserAccountTools.BANK_ACCOUNT_TYPE)
												.getStringValue();
						String bankAcctProductType = actObjData
								.getField(UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE) == null
										? LargeParameterData.DATA_NOT_SET
										: actObjData.getField(UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE)
												.getStringValue();
						String custAcctType = actObjData
								.getField(UserAccountTools.CUSTOMER_ACCOUNT_TYPE) == null
										? LargeParameterData.DATA_NOT_SET
										: actObjData.getField(UserAccountTools.CUSTOMER_ACCOUNT_TYPE)
												.getStringValue();
						String actCurCode = account.getCur_code() == null
								? LargeParameterData.DATA_NOT_SET
								: account.getCur_code().getStringValue();
						String acctOwnType = account.getOwner_type() == null
								? LargeParameterData.DATA_NOT_SET
								: account.getOwner_type().getStringValue();
						// Retrieves the best match for the current account parameters
						LargeParameterData accountsLData = UserAccountTools.getProductTypeMapping(
								bankAcctType,
									bankAcctProductType,
									custAcctType,
									actCurCode,
									acctOwnType);
						List<String> productCodeList = new ArrayList<String>();
						List<String> subProductCodeList = new ArrayList<String>();
						for (int i = 0; i < productTypes.length; i++)
						{
							StringTokenizer st = new StringTokenizer(productTypes[i], COLON);
							if (st.hasMoreElements())
							{
								productCodeList.add(i, st.nextElement().toString());
							}
							if (st.hasMoreElements())
							{
								subProductCodeList.add(i, st.nextElement().toString());
							}
						}
						if (!UserAccountSet.ViewSTMT.equals(parameter))
						{
							boolean matchingParameterFound = false;
							for (Iterator<Map<String, String>> iter = accountsLData.getData()
									.iterator(); iter.hasNext();)
							{
								Map<String, String> ldata = iter.next();
								String productCode = ldata.get(LargeParameterData.PARAMETER_DATA_5);
								String subProductCode = ldata.get(LargeParameterData.PARAMETER_DATA_1);
								if ((productCodeList.contains(productCode)
										|| productCode.equals("*")
											|| productCode.equals("**"))
										&& (subProductCodeList.contains(subProductCode)
												|| subProductCode.equals("*")
													|| subProductCode.equals("**")))
								{
									debitEnabled = ldata.get(LargeParameterData.PARAMETER_DATA_2);
									creditEnabled = ldata.get(LargeParameterData.PARAMETER_DATA_3);
									depositType = ldata.get(LargeParameterData.PARAMETER_DATA_4);
									productType = ldata.get(LargeParameterData.PARAMETER_DATA_5);
									placementEnabled = ldata.get(LargeParameterData.PARAMETER_DATA_6);
									matchingParameterFound = true;
									break;
								}
							}
							if (!matchingParameterFound)
							{
								continue;
							}
						}
						// If debit account only, check account if enabled for debit
						if ((debitOrCreditOrPlacement != null)
								&& DEBIT.equals(debitOrCreditOrPlacement)
									&& !BusinessCodes.N034_YES.equals(debitEnabled))
						{
							continue;
							// do not display this account
						}
						else if ((debitOrCreditOrPlacement != null)
								&& CREDIT.equals(debitOrCreditOrPlacement)
									&& !BusinessCodes.N034_YES.equals(creditEnabled))
						{
							continue;
							// do not display this account
						}
						else if ((debitOrCreditOrPlacement != null)
								&& PLACEMENT.equals(debitOrCreditOrPlacement)
									&& !BusinessCodes.N034_YES.equals(placementEnabled))
						{
							continue;
							// do not display this account
						}
					}
					// } do not display this account if it has to be excluded
					if ((excludedValue != null) && accountNo.equals(excludedValue))
					{
						// do not display this account
						continue;
					}
					if (entity == null)
					{
						nickName = account.getNickname().getStringValue();
					}
					// do not display DDA account in account summary lookup
					if (excludedaccttype.equals(BusinessCodes.N068_SETTLEMENT_ACCOUNT)
							&& ((requiredAccountTypes != null)
									&& !requiredAccountTypes
											.contains(BusinessCodes.N068_SETTLEMENT_ACCOUNT)))
					{
						continue;
					}
					// do not include term deposit account in the list of debit accounts if it is term
					// deposit initiation
					if ((debitOrCreditOrPlacement != null)
							&& (DEBIT.equals(debitOrCreditOrPlacement)
									|| CREDIT.equals(debitOrCreditOrPlacement))
								&& (productTypesParam != null)
								&& productTypesParam.contains(BusinessCodes.N047_CASH_TERM_DEPOSIT)
								&& excludedaccttype.equals(BusinessCodes.N068_TERM_DEPOSIT_ACCOUNT))
					{
						continue;
					}
					else if ((productTypes.length != 0)
							&& !isValidProductAccount
								&& !UserAccountSet.ViewSTMT.equals(parameter))
					{
						// For Cash products only it should validate whether the current account is valid
						// for product.From Non-cash products lookup there won't be product code
						// available. do not display this account
						continue;
					}
					else // do not display this account if it is not enabled for the specified products
					{
						String curCode = account.getCur_code().getStringValue();
						String description = account.getDescription().getStringValue();
						String accountName = account.getAcct_name().getStringValue();
						String bankName = null;
						if (GTPSecurity.isGroupCustomer(user))
						{
							bankName = account.getBank_abbv_name().getStringValue();
						}
						// Get the customer reference for a given account
						String custRef = accountReferenceMap
								.get(account.getAccount_no().getStringValue());
						
						if ((BusinessCodes.N001_FT.concat(COLON+BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL)).equals(productTypesParam)
								|| (BusinessCodes.N001_FT.concat(COLON+BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL)).equals(productTypesParam))
						{
							String ApptRefOfTheTransaction = data.getParameters()
									.getString("issuing_bank_customer_reference");
							//if the account does not belong to the issuing bank reference chosen by the customer, 
							//then no need to display the account.
							if (!(Crypto.decrypt(ApptRefOfTheTransaction).equals(custRef))) {
								continue;
							}
							else if(!isForFtCreditAcct){
								//We do not want the custRef to have encrypted value for Credit account(beneficiaries)
								//as we need to save this value directly as counterparty(beneficiary) reference
								custRef=ApptRefOfTheTransaction;
							}						
						}
						
						JSONArray jsonLinkArr = new JSONArray();
						if (BusinessCodes.N001_TD.equalsIgnoreCase(productTypesParam)
								&& (parameter != null)
									&& (parameter.length() > 0))
						{
							if ((productType != null)
									&& productType.equalsIgnoreCase(productTypesParam)
										&& (depositType != null)
										&& (depositType.length() > 0)
										&& depositType.equals(parameter))
							{
								productFlag = true;
							}
							else
							{
								productFlag = false;
							}
						}
						if (productFlag)
						{
							for (String subProduct : userAccounts.getAccountProperties(
									account.getAccount_id().getValue(),
										userEntity == null ? null : userEntity.getEntity_id().getValue(),
										UserAccountSet.PRODUCT))
							{
								subProductSet.add(subProduct);
							}
							List listProductTypes = Arrays.asList(productTypes);
							if (!listProductTypes.contains("*"))
							{
								subProductSet.retainAll(listProductTypes);
							}
							for (Iterator ite = subProductSet.iterator(); ite.hasNext();)
							{
								JSONObject jsonData = new JSONObject();
								String subProduct = (String) ite.next();
								int index = subProduct.indexOf(COLON);
								if (index == -1)
								{
									subProduct = "*";
								}
								else
								{
									subProduct = subProduct.substring(index + 1);
								}
								jsonData.put("value", subProduct);
								String name = Localization.getDecode(language, "N047", subProduct);
								jsonData.put("name", name.replace("'", "&#92;&#39;"));
								jsonLinkArr.put(jsonData);
							}
							// }
							String tempJson = jsonLinkArr.toString();
							//new change here

							Map balance = getBalance(account);
							String availableBalance = balance.get(AVAILABLE_BALANCE) == null ? "" : balance.get(
									AVAILABLE_BALANCE).toString();
							//end
							
							//Added by bank Feb13
							List<String> viewStmt = userAccounts.getAccountProperties(account.getAccount_id()
									.getValue(), userEntity == null ? null : userEntity.getEntity_id()
									.getValue(), UserAccountSet.ViewSTMT);
							if ((viewStmt.size() <= 0)
									|| ((viewStmt.size() > 0) && !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
							{
								availableBalance = "" ;
							}
							//End - Added by bank Feb13
							
							// Prepare a string to hold a JavaScript array storing the values of the
							// fields
							String replacedJson = tempJson.replace("\"", "'");
							StringBuilder fieldsValues = new StringBuilder();
							fieldsValues.append("['")
									.append(ConvertTools.filterString(accountName))
									.append("','")
									.append(ConvertTools.filterString(accountNo))
									.append("','")
									.append(ConvertTools.filterString(accountId))
									.append("','")
									.append(ConvertTools.filterString(curCode))
									.append("','")
									.append(ConvertTools.filterString(description))
									.append("','")
									.append(ConvertTools.filterString(pabFlag))
									.append("',")
									.append(replacedJson)
									.append(",'")
									.append(ConvertTools.filterString(accountType))
									.append("','")
									.append(ConvertTools.filterString(accountOwnerType))
									.append("','")
									.append(ConvertTools.filterString(custRef))
									.append("','")
									.append(ConvertTools.filterString(bicCode))
									.append("','")
									.append(nickName);
							fieldsValues.append("','").append(bankName != null ? ConvertTools.filterString(bankName):"");
							//adding the reutrn field here to return the balance here
							
							fieldsValues.append("','").append(ConvertTools.filterString(availableBalance));
							//end
							fieldsValues.append("']");
							StringBuilder jsPassBackCall = new StringBuilder();
							jsPassBackCall.append("javascript:misys.dialog.passBack(")
									.append(FIELDS)
									.append(", ")
									.append(fieldsValues.toString())
									.append(")");
							A link = new A(jsPassBackCall.toString()).addElement(accountNo);
							JSONObject jsonLinkObj = new JSONObject();
							jsonLinkObj.put("PAB", "Y".equals(pabFlag)? YES: NO);
							jsonLinkObj.put("ACCOUNTNO", link);
							jsonLinkObj.put("CURCODE", curCode);
							jsonLinkObj.put("DESCRIPTION", description);
							jsonLinkObj.put("ACCOUNT_TYPE_DESCRIPTION", description);
							jsonLinkObj.put("NICKNAME", nickName);
							jsonLinkObj.put("ACCOUNTNOENTITYID", accountNo + "_" + entityId);
							jsonLinkObj.put("REFERENCE", custRef);
							jsonLinkObj.put("ACCT_NAME", accountName);
							jsonLinkObj.put("AVAILABLE_BALANCE", availableBalance);
							if(RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
							jsonLinkObj.put("ACCOUNT_ID", accountId);
							jsonLinkObj.put("ACCOUNT_TYPE", accountType);
							}
							if (GTPSecurity.isGroupCustomer(user))
							{
								jsonLinkObj.put("BANKNAME", bankName);
							}
							jsonLinkObj.put("ACCOUNTNOTEMP", ConvertTools.filterNull(accountNo));
							if (REST_API.equals(data.getParameters().getString(CHANNEL))) {
								if(getFilteredUserAccounts(data,jsonLinkObj)) {
									jsonGridItemsParentArray.put(jsonLinkObj);
								}
							} else {
								jsonGridItemsParentArray.put(jsonLinkObj);
							}
						}
					}
				}
			}
			if (data.getParameters().containsKey(SORTORDER)) {
				jsonGridItemsParentArray = sortJSONArray(data,jsonGridItemsParentArray);
			}
			jsonGridParentObject.put("items", jsonGridItemsParentArray);
		}
		catch (Exception e)
		{
			LOG.error("unable to retreive User Accounts", e);
		}
		LOG.info("getUserAccounts method end");
		return jsonGridParentObject.toString();
	
	}
	
	/*
	 * Add Column ISO Code in External Account POPUP
	 * getExternalAccounts
	 */
	private String getExternalAccounts(RunData data, ParameterParser params)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		UserAccountSet userAccounts = user.getAccounts();

		JSONObject jsonGridParentObject = new JSONObject();
		String FIELDS = params.getString(FIELDS_PARAMETER);
		String entity = params.getString(ENTITY);
		String excludedValue = params.getString(EXCLUDED_VALUE);
		String productTypesParam = params.getString(PRODUCTS_PARAMETER);
		String debitOrCreditOrPlacement = params.getString(DEBIT_OR_CREDIT);
		String parameter = params.getString(PARAMETER);
		String ccy_codes = params.getString(CCY_CODES);
		String accountType = "", accountOwnerType = "", bicCode = "";
		// This parameter holds value only when non-cash (other than FT)products searching for User
		// Accounts
		String ownerType = params.getString(OWNERTYPE);
		String requiredAccountTypes = params.getString(ACCOUNTTYPE);
		String[] accountTypes = StringUtils.split(requiredAccountTypes, ",");
		List accountTypesList = null;
		if (accountTypes != null)
		{
			accountTypesList = Arrays.asList(accountTypes);
		}
		boolean productFlag = true;
		try
		{

			jsonGridParentObject.put("identifier", "ACCOUNTNO");
			jsonGridParentObject.put("label", "ACCOUNTNO");

			JSONArray jsonGridItemsParentArray = new JSONArray();

			String[] productTypes = StringUtils.split(productTypesParam, ",");
			String[] ccyCodes = StringUtils.split(ccy_codes, ",");
			List ccyCodesList = null;
			if (ccyCodes != null)
			{
				ccyCodesList = Arrays.asList(ccyCodes);
			}

			Entity userEntity = user.getEntity(entity);

			Comparator accountComparator = new Comparator<Account>()
			{
				public int compare(Account a1, Account a2)
				{
					return a1.getAccount_id()
							.getStringValue()
							.compareTo(a2.getAccount_id().getStringValue());
				}
			};
			Set<Account> accounts;
			// accounts from entity, if any
			accounts = userAccounts.getAccountsFromEntity(entity, accountComparator);
			// accounts from customer level, if any
			accounts.addAll(userAccounts.getAccounts().values());
			Integer customerId = user.getCompanyId();
			CustomerAccountSet customerAccountSet = new CustomerAccountSet();
			customerAccountSet.retrieveAccountNoReferenceByCustomerId(customerId.toString());
			HashMap<String, String> accountReferenceMap = customerAccountSet.getAccountReferenceMap();
			for (Account account : accounts)
			{

				// if entity is *, consider all entities and find out to which entity the account being
				// processed belongs to.
				if (TechnicalResourceProvider.WILDCARD.equals(entity))
				{
					userEntity = userAccounts.getEntityOfAccount(user, account);
				}
				// specific to account summary and balances, allow only accounts with permission to view
				// statement
				if (UserAccountSet.ViewSTMT.equals(parameter))
				{
					boolean acctStmtDisplayFlag = DefaultResourceProvider.CUSTOMER_INACTIVE_ACOCUNTSUMMARY_DISPLAY;
					if (!acctStmtDisplayFlag
							&& BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
					{
						continue;
					}
					List<String> viewStmt = userAccounts.getAccountProperties(account.getAccount_id()
							.getValue(), userEntity == null ? null : userEntity.getEntity_id()
							.getValue(), UserAccountSet.ViewSTMT);
					if ((viewStmt.size() <= 0)
							|| ((viewStmt.size() > 0) && !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
					{
						continue;
					}
				}
				else
				{
					// Inactive Account will not display as part of Fund transfer.
					if (BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
					{
						continue;
					}
				}

				if ((ccyCodesList != null) && !ccyCodesList.contains(account.getCur_code().getValue()))
				{
					continue;
				}
				Set subProductSet = new HashSet();
				String accountId = account.getAccount_id().getStringValue();
				String accountNo = account.getAccount_no().getStringValue();
				String BankName = account.getBank_name().getStringValue();
				String ISOCode = account.getIso_code().getStringValue();
				accountType = account.getAccount_type().getValue();
				accountOwnerType = account.getOwner_type().getValue();
				bicCode = account.getIso_code().getValue();
				List<String> accountProducts = userAccounts.getAccountProperties(
						account.getAccount_id().getValue(),
							userEntity == null ? null : userEntity.getEntity_id().getValue(),
							UserAccountSet.PRODUCT);
				String excludedaccttype = account.getAccount_type().getStringValue();
				if ((accountTypesList != null) && (!accountTypesList.isEmpty()))
				{
					if (!accountTypesList.contains(accountType))
					{
						continue;
					}
				}

				boolean isValidProductAccount = false;
				if ("*".equals(productTypesParam)
						&& (accountProducts != null)
							&& !accountProducts.isEmpty())
				{
					isValidProductAccount = true;
				}
				else
				{
					for (int i = 0; (i < productTypes.length) && !isValidProductAccount; i++)
					{
						if ((accountProducts != null) && accountProducts.contains(productTypes[i]))
						{
							isValidProductAccount = true;
						}
					}
				}

				// pab
				List<String> pab = userAccounts.getAccountProperties(
						account.getAccount_id().getValue(),
							userEntity == null ? null : userEntity.getEntity_id().getValue(),
							UserAccountSet.PAB);

				String pabFlag;
				if ((pab != null) && (pab.size() > 0) && pab.get(0).equals(BusinessCodes.N034_YES))
				{
					pabFlag = BusinessCodes.N034_YES;
				}
				else
				{
					pabFlag = BusinessCodes.N034_NO;
				}
				// If the request contains internal/external parameter then the following block will be
				// executed
				if ((ownerType != null) && (ownerType.length() > 0))
				{
					if (INTERNAL.equalsIgnoreCase(ownerType))
					{
						ownerType = BusinessCodes.N081_CUSTOMER;
					}
					else if (EXTERNAL.equalsIgnoreCase(ownerType))
					{
						ownerType = BusinessCodes.N081_OTHER_BANK;
					}
					// If request sent for internal accounts, if the current account is external account
					// then skip this iteration.
					// Or,if request sent for external accounts, if the current account is internal
					// account then skip this iteration.
					if ((BusinessCodes.N081_CUSTOMER.equals(ownerType) && BusinessCodes.N081_OTHER_BANK.equals(account.getOwner_type()
							.getValue()))
							|| (BusinessCodes.N081_OTHER_BANK.equals(ownerType) && BusinessCodes.N081_CUSTOMER.equals(account.getOwner_type()
									.getValue())))
					{
						continue;
					}
				}
				String debitEnabled = null;
				String creditEnabled = null;
				String depositType = null;
				String productType = null;
				String placementEnabled = null;
				// filtering accounts based on credit/debit should be for Cash products.For non-cash
				// (other than FT) products will be showing the internal
				// accounts irrespective of credit/debit.
				if ((ownerType == null) && !"*".equals(productTypesParam))
				{
					ObjectData actObjData = account.getObjectData();
					String bankAcctType = actObjData.getField(UserAccountTools.BANK_ACCOUNT_TYPE) == null ? LargeParameterData.DATA_NOT_SET
							: account.getObjectData()
									.getField(UserAccountTools.BANK_ACCOUNT_TYPE)
									.getStringValue();
					String bankAcctProductType = actObjData.getField(UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE) == null ? LargeParameterData.DATA_NOT_SET
							: actObjData.getField(UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE)
									.getStringValue();
					String custAcctType = actObjData.getField(UserAccountTools.CUSTOMER_ACCOUNT_TYPE) == null ? LargeParameterData.DATA_NOT_SET
							: actObjData.getField(UserAccountTools.CUSTOMER_ACCOUNT_TYPE)
									.getStringValue();
					String actCurCode = account.getCur_code() == null ? LargeParameterData.DATA_NOT_SET
							: account.getCur_code().getStringValue();
					String acctOwnType = account.getOwner_type() == null ? LargeParameterData.DATA_NOT_SET
							: account.getOwner_type().getStringValue();

					// Retrieves the best match for the current account parameters
					LargeParameterData accountsLData = UserAccountTools.getProductTypeMapping(
							bankAcctType,
								bankAcctProductType,
								custAcctType,
								actCurCode,
								acctOwnType);

					List<String> productCodeList = new ArrayList<String>();
					List<String> subProductCodeList = new ArrayList<String>();
					for (int i = 0; i < productTypes.length; i++)
					{
						StringTokenizer st = new StringTokenizer(productTypes[i], COLON);
						if (st.hasMoreElements())
						{
							productCodeList.add(i, st.nextElement().toString());
						}
						if (st.hasMoreElements())
						{
							subProductCodeList.add(i, st.nextElement().toString());
						}

					}
					if (!UserAccountSet.ViewSTMT.equals(parameter))
					{
						boolean matchingParameterFound = false;
						for (Iterator<Map<String, String>> iter = accountsLData.getData().iterator(); iter.hasNext();)
						{
							Map<String, String> ldata = iter.next();
							String productCode = ldata.get(LargeParameterData.PARAMETER_DATA_5);
							String subProductCode = ldata.get(LargeParameterData.PARAMETER_DATA_1);
							if ((productCodeList.contains(productCode) || productCode.equals("*") || productCode.equals("**"))
									&& (subProductCodeList.contains(subProductCode)
											|| subProductCode.equals("*") || subProductCode.equals("**")))
							{
								debitEnabled = ldata.get(LargeParameterData.PARAMETER_DATA_2);
								creditEnabled = ldata.get(LargeParameterData.PARAMETER_DATA_3);
								depositType = ldata.get(LargeParameterData.PARAMETER_DATA_4);
								productType = ldata.get(LargeParameterData.PARAMETER_DATA_5);
								placementEnabled = ldata.get(LargeParameterData.PARAMETER_DATA_6);
								matchingParameterFound = true;
								break;
							}
						}
						if (!matchingParameterFound)
						{
							continue;
						}
					}
					// If debit account only, check account if enabled for debit
					if ((debitOrCreditOrPlacement != null)
							&& DEBIT.equals(debitOrCreditOrPlacement)
								&& !BusinessCodes.N034_YES.equals(debitEnabled))
					{
						continue;
						// do not display this account
					}
					// If credit account only, check account if enabled for credit
					else if ((debitOrCreditOrPlacement != null)
							&& CREDIT.equals(debitOrCreditOrPlacement)
								&& !BusinessCodes.N034_YES.equals(creditEnabled))
					{
						continue;
						// do not display this account
					}
					// If placement account only, check account if enabled for placement
					else if ((debitOrCreditOrPlacement != null)
							&& PLACEMENT.equals(debitOrCreditOrPlacement)
								&& !BusinessCodes.N034_YES.equals(placementEnabled))
					{
						continue;
						// do not display this account
					}
				}
				// }
				// do not display this account if it has to be excluded
				if ((excludedValue != null) && accountNo.equals(excludedValue))
				{
					// do not display this account
					continue;
				}
				// do not display DDA account in account summary lookup
				if (excludedaccttype.equals(BusinessCodes.N068_SETTLEMENT_ACCOUNT)
						&& ((requiredAccountTypes != null) && !requiredAccountTypes.contains(BusinessCodes.N068_SETTLEMENT_ACCOUNT)))
				{
					continue;
				}
				// For Cash products only it should validate whether the current account is valid for
				// product.From Non-cash products lookup there won't
				// be product code available.
				else if ((productTypes.length != 0)
						&& !isValidProductAccount
							&& !UserAccountSet.ViewSTMT.equals(parameter))
				{
					// do not display this account
					continue;
				}
				// do not display this account if it is not enabled for the
				// specified products
				else
				{
					String curCode = account.getCur_code().getStringValue();
					String description = account.getDescription().getStringValue();
					String accountName = account.getAcct_name().getStringValue();

					// Get the customer reference for a given account
					String custRef = accountReferenceMap.get(account.getAccount_no().getStringValue());

					JSONArray jsonLinkArr = new JSONArray();
					if (BusinessCodes.N001_TD.equalsIgnoreCase(productTypesParam)
							&& (parameter != null)
								&& (parameter.length() > 0))
					{
						if ((productType != null)
								&& productType.equalsIgnoreCase(productTypesParam)
									&& (depositType != null)
									&& (depositType.length() > 0)
									&& depositType.equals(parameter))
						{
							productFlag = true;
						}
						else
						{
							productFlag = false;
						}

					}

					if (productFlag)
					{
						for (String subProduct : userAccounts.getAccountProperties(
								account.getAccount_id().getValue(),
									userEntity == null ? null : userEntity.getEntity_id().getValue(),
									UserAccountSet.PRODUCT))
						{
							subProductSet.add(subProduct);
						}

						List listProductTypes = Arrays.asList(productTypes);

						if (!listProductTypes.contains("*"))
						{
							subProductSet.retainAll(listProductTypes);
						}

						for (Iterator ite = subProductSet.iterator(); ite.hasNext();)
						{
							JSONObject jsonData = new JSONObject();
							String subProduct = (String) ite.next();
							int index = subProduct.indexOf(COLON);
							if (index == -1)
							{
								subProduct = "*";
							}
							else
							{
								subProduct = subProduct.substring(index + 1);
							}
							jsonData.put("value", subProduct);
							String name = Localization.getDecode(language, "N047", subProduct);
							jsonData.put("name", name.replace("'", "&#92;&#39;"));

							jsonLinkArr.put(jsonData);
						}
						// }
						String tempJson = jsonLinkArr.toString();

						// Prepare a string to hold a JavaScript array storing
						// the values of the fields
						String replacedJson = tempJson.replace("\"", "'");
						StringBuilder fieldsValues = new StringBuilder();
						
						String AcNo;
						if (accountType.toString().equals("06"))
							AcNo = accountNo.substring(0, 4)+"XXXXXXXX"+accountNo.substring(12, 16);
						else
							AcNo = accountNo;
						
						fieldsValues.append("['")
								.append(ConvertTools.filterString(accountName))
								.append("','")
								.append(ConvertTools.filterString(accountNo))
								.append("','")
								.append(ConvertTools.filterString(accountId))
								.append("','")
								.append(ConvertTools.filterString(curCode))
								.append("','")
								.append(ConvertTools.filterString(description))
								.append("','")
								.append(ConvertTools.filterString(BankName))
								.append("','")
								.append(ConvertTools.filterString(ISOCode))
								.append("','")
								.append(ConvertTools.filterString(pabFlag))
								.append("',")
								.append(replacedJson)
								.append(",'")
								.append(ConvertTools.filterString(accountType))
								.append("','")
								.append(ConvertTools.filterString(accountOwnerType))
								.append("','")
								.append(ConvertTools.filterString(custRef))
								.append("','")
								.append(ConvertTools.filterString(bicCode))
								.append("']");

						StringBuilder jsPassBackCall = new StringBuilder();
						jsPassBackCall.append("javascript:misys.dialog.passBack(")
								.append(FIELDS)
								.append(", ")
								.append(fieldsValues.toString())
								.append(")");

						A link = new A(jsPassBackCall.toString()).addElement(SecurityUtils.encodeHTML(AcNo));
						JSONObject jsonLinkObj = new JSONObject();
						jsonLinkObj.put("ACCOUNTNO", link);
						jsonLinkObj.put("CURCODE", curCode);
						jsonLinkObj.put("DESCRIPTION", description);
						jsonLinkObj.put("ACCOUNTNOTEMP", ConvertTools.filterNull(accountNo));
						jsonLinkObj.put("BANKNAME", ConvertTools.filterNull(BankName));
						jsonLinkObj.put("ISOCODE", ConvertTools.filterNull(ISOCode));
						jsonGridItemsParentArray.put(jsonLinkObj);
					}
				}
			}

			jsonGridParentObject.put("items", jsonGridItemsParentArray);
		}
		catch (Exception e)
		{
			LOG.error("unable to retreive User Accounts", e);
		}

		return jsonGridParentObject.toString();
	}
}
