package com.finastra.openapi.api.services;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.modules.ActionLoader;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finastra.openapi.common.OpenAPIUtil;
import com.finastra.openapi.common.ValidationUtils;
import com.finastra.openapi.exception.ValidationFieldException;
import com.finastra.openapi.model.exceptions.ValidationsFieldsException;
import com.finastra.openapi.model.validation.ValidationFailure;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccount;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.ajax.actions.GetAccountSummaryJSONData;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.CashUtils;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.components.CreditCardAccountAPIHandler;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.interfaces.SynchronousInterfaceService;
import com.misys.portal.services.interfaces.SynchronousInterfaceServiceManager;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.account.AccountSet;
import com.misys.portal.util.db.SearchCriteria;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.services.AjaxActionProvider;
import com.misys.portal.webservices.apis.services.AppendJSONResponse;

@Component
public class AccountsAndBalancesService {
	
	private static final Logger LOG = LoggerFactory.getLogger(AccountsAndBalancesService.class);
	
	private static GetAccountSummaryJSONData instanceAccountSummary = null;
	
	private static final String CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_XML = "cash/listdef/customer/AB/accountSummaryByIdOpenApi.xml";
	
	private static final String CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_XML_BY_TYPE = "cash/listdef/customer/AB/accountSummaryByTypeOpenAPI.xml";
	
	private static final String CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_XML_BY_TYPE_OTHERS ="cash/listdef/customer/AB/accountSummaryByTypeOtherOpenApi.xml";
	
	private static final String CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_STATEMENT_XML ="cash/listdef/customer/AB/openapiAccountStatement.xml";
	
	private static final String OTHER = "OTHER"; 
	
	private static final String ITEM_COUNT = "itemCount";
	
	private static final String META = "_meta";
	
	private static final String LIMIT = "limit";
	
	private static final String PAGE_COUNT = "pageCount";
	
	private static final String AVAILABLE_BAL = "RunningStatement@AvailableBalance@value_date";
	
	private static final String VIEW_ACCOUNT = "ViewAccount";
	
	private static final String RUN_DATA = "data";
	
	private static final String ACCOUNT_KEY = "account";
	
	private static final String EXTERNAL_SOURCE_INTERFACE = "ExterAccountSource";
	
	private static final String EXTERNAL_SOURCE_KEY = "EXTERNAL";
	
	private static final String INTERNAL_SOURCE_KEY = "INTERNAL";
	
	private static final String ACCOUNT_CCY_PARAM = "account_ccy";
	
	@Autowired
	AjaxActionProvider ajaxActionProvider;
	
	@Autowired
	AppendJSONResponse appendJSONResponse;
	public JSONObject getAccountDetails(RunData data, String accountId) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		JSONObject jsonObj = new JSONObject();
		
		List<SearchCriteria> searchCriteriaList = new ArrayList<>();
		// default criteria for company
		
		SearchCriteria searchCriteria = new SearchCriteria();
		searchCriteria.setColumnName("a.account_id");
		searchCriteria.setValue(String.valueOf(accountId));
		searchCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_NUMBER);
		searchCriteria.setOperator(SearchCriteria.OPERATOR_EQUAL);
		searchCriteriaList.add(searchCriteria);
		AccountSet accountSet = new AccountSet();
		Account account = null;
		boolean hasEntity = user.hasEntities(); 
		account = accountSet.retrieveOpenApiUserAccount(accountId, hasEntity, data.getUser().getId(), data);
		jsonObj.put("id",account.getAccount_id().getStringValue());
		jsonObj.put("number",account.getAccount_no().getStringValue());
		jsonObj.put("type",account.getAccount_type().getStringValue());
		jsonObj.put("format",account.getFormat().getStringValue());
		jsonObj.put("currency",account.getCur_code().getStringValue());
		jsonObj.put("country",account.getCountry().getStringValue());
		jsonObj.put("status",account.getActv_flag().getStringValue());
		jsonObj.put("customerReference",account.getBo_cust_number().getStringValue());
		jsonObj.put("interestRate",account.getInterest_rate().getStringValue());
		jsonObj.put("debitInterestRate",account.getInterest_rate_debit().getStringValue());
		jsonObj.put("creditInterestRate",account.getInterest_rate_credit().getStringValue());
		jsonObj.put("principalAmount",account.getPrincipal_amount().getStringValue());
		jsonObj.put("maturityAmount",account.getMaturity_amount().getStringValue());
		jsonObj.put("accountStartDate",ConvertTools.timestampToIsoDateString(account.getStart_date().getValue()));
		jsonObj.put("accountEndDate",ConvertTools.timestampToIsoDateString(account.getEnd_date().getValue()));
		jsonObj.put("bankShortName",account.getBank_abbv_name().getStringValue());
		jsonObj.put("overDraftLimit",account.getOverdraft_limit().getStringValue());
		jsonObj.put("acctName",account.getAcct_name().getStringValue());
		jsonObj.put("bankAddress1",account.getBank_address_line_1().getStringValue());
		jsonObj.put("bankAddress2",account.getBank_address_line_2().getStringValue());
		jsonObj.put("description",account.getDescription().getStringValue());
		jsonObj.put("name",account.getName().getStringValue());
		jsonObj.put("accountType",account.getAccount_type().getStringValue());
		jsonObj.put("ownerType",account.getOwner_type().getStringValue());
		jsonObj.put("bankName",account.getBank_name().getStringValue());
		jsonObj.put("isoCode",account.getIso_code().getStringValue());
		GTPCompany userSelectedBank = null;
		try
		{
			if (StringUtils.isNotBlank(account.getBank_abbv_name().getStringValue()))
			{
				userSelectedBank = GTPSecurity.getCompany(account.getBank_abbv_name().getStringValue());
			}
		}
		catch (CompanyNotFoundException e)
		{
			LOG.error(e.getMessage(), e);
		}
		catch (GTPException e)
		{
			LOG.error(e.getMessage(), e);
		}
		String userBankTimeZone = null;
		if (userSelectedBank != null)
		{
			userBankTimeZone = userSelectedBank.getTimeZone();
		}
		TimeZone timeZone = TimeZone.getTimeZone(userBankTimeZone);
		Calendar calendar = Calendar.getInstance(timeZone);

		account.setBankDateTime(calendar);
		account.setBankTimeZone(timeZone);
		jsonObj.put("bankTimeZone",timeZone.getID().toString());
		jsonObj.put("bankDateTime",calendar.getTimeInMillis());
		if(DefaultResourceProvider.NICKNAME_ENABLED) {
			jsonObj.put("nickName", account.getNickname().getStringValue());
		}
		if(hasEntity && account.getEntityList().size() > 0) {
			List<JSONObject> entityList = new ArrayList();
			ArrayList<Entity> entity = account.getEntityList();
			String ps = "";
			String expiryDate = "";
			String totalLimit = "";
			String creditLeftToUse = "";
			if("06".equals(account.getAccount_type().getStringValue())) {
				ps = data.getParameters().getString("ps", jsonObj.optString("ps", ""));
				expiryDate = data.getParameters().getString("expiryDate", jsonObj.optString("expiryDate", ""));
				totalLimit = data.getParameters().getString("totalLimit", jsonObj.optString("totalLimit", ""));
				creditLeftToUse = data.getParameters().getString("creditLeftToUse", jsonObj.optString("creditLeftToUse", ""));
				jsonObj.put("ps", ps);
				jsonObj.put("expiryDate", expiryDate);
				jsonObj.put("totalLimit", totalLimit);
				jsonObj.put("creditLeftToUse", creditLeftToUse);
			}
			for(int i=0; i < entity.size(); i++) {
				JSONObject entityJsonObj = new JSONObject();
				entityJsonObj.put("entityId",entity.get(i).getEntity_id().getStringValue());
				entityJsonObj.put("entityName",entity.get(i).getName().getStringValue());
				entityJsonObj.put("entityShortName", entity.get(i).getAbbv_name().getStringValue());
				// Add selected values for credit card accounts
				if("06".equals(account.getAccount_type().getStringValue())) {
					entityJsonObj.put("ps", ps);
					entityJsonObj.put("expiryDate", expiryDate);
					entityJsonObj.put("totalLimit", totalLimit);
					entityJsonObj.put("creditLeftToUse", creditLeftToUse);
				}
				entityList.add(entityJsonObj);
			}
			jsonObj.put("entity", entityList);
		}
		return jsonObj;
	}
	
	public JSONObject getAccountList(RunData data,String accountContext,Integer limit, Integer offset, String ownerType, String product, String subProduct) throws Exception
	{
		GTPUser user = (GTPUser) data.getUser();
		JSONObject jsonResult = new JSONObject();
		JSONArray jsonArray = new JSONArray();
		JSONArray jsonParrentArray ;
		JSONObject jMetaObj = new JSONObject();
		int itemCount = 0;
		UserAccountSet userAccounts = user.getAccounts();
		
		Map<String,String> stmtMap = new HashMap();
	
			if(!accountContext.equals(VIEW_ACCOUNT)) {
				StringBuilder productTypes = new StringBuilder();
				String prodType = productTypes.append("FT").append(":").append(getAccountContextFromCore(accountContext)).toString();
				data.getParameters().add(TechnicalResourceProvider.OPTION_CODE , "useraccount");
				data.getParameters().add(RestAPIConstants.REST_API_CHANNEL_CONSTANT, RestAPIConstants.OPEN_API_CHANNEL);
				data.getParameters().add("entity", TechnicalResourceProvider.WILDCARD);
				data.getParameters().add(RestAPIConstants.PRODUCT_TYPES , prodType);
				data.setAction(ajaxActionProvider.getActionName("GetStaticData"));
				ActionLoader.getInstance().exec(data, data.getAction());
				String resultData = appendJSONResponse.addSuccessResponse((GTPRunData) data, user);
				JSONObject jsonObject = new JSONObject(resultData);
				JSONArray array = jsonObject.getJSONArray("items");
				for (int i = 0; i < array.length(); i++) {
					JSONObject obj = (JSONObject) array.get(i);
					JSONObject jsonObj = new JSONObject();
					String OWNER_TYPE = obj.has("OWNER_TYPE") ? obj.getString("OWNER_TYPE") : ""; 
					jsonObj= getJsonResponseForAccountList(jsonObj, obj.getString("ACCOUNT_ID"), obj.getString("ACCOUNTNOTEMP"),
							obj.getString("ACCOUNT_TYPE"), accountContext, obj.getString("CURCODE"), OWNER_TYPE);
					jsonArray.put(jsonObj);
			
				}
			}
			else {
				for(Map<Integer, List<UserAccount>> userMap : userAccounts.getUserAccounts().values())
				  {
					for(List<UserAccount> account : userMap.values()) {
						ListIterator<UserAccount> iterator = account.listIterator();
						boolean productflag = false;
						boolean stmtflag = false;
						String stmtValue = "";
						while (iterator.hasNext()) { 
							UserAccount userAccount = iterator.next();
							if(product!= null && !product.isEmpty() && subProduct!=null && !subProduct.isEmpty() && userAccount.getContext_key().getStringValue().equals("product")
									&& userAccount.getContext_value().getStringValue().equals(product+":"+subProduct)) {
								productflag = true;
							}
							if(userAccount.getContext_key().getStringValue().equals(UserAccountSet.ViewSTMT))
							{
								stmtflag = true;
								stmtValue = userAccount.getContext_value().getStringValue();
							}
							if(product!= null && !product.isEmpty() && subProduct!=null && !subProduct.isEmpty() && productflag && stmtflag) {
								stmtMap.put(userAccount.getAccount_id().getStringValue(), stmtValue);
								break;
							}else if((null == product || product.isEmpty() || null==subProduct || subProduct.isEmpty()) && stmtflag) {
								stmtMap.put(userAccount.getAccount_id().getStringValue(), stmtValue);
								break;
							}
						}
					}
				  }
				
			for(Account account : userAccounts.getAccounts().values()) {
			if("Y".equalsIgnoreCase(stmtMap.get(account.getAccount_id().getStringValue())) 
					&& (null == ownerType || ownerType.equalsIgnoreCase(account.getOwner_type().getStringValue()) || ownerType.equals("null") || ownerType.isEmpty())){
				JSONObject jsonObj = new JSONObject();
				if(data.getParameters().get("accountType") != null && !data.getParameters().get("accountType").isEmpty()) {
					if(data.getParameters().get("accountType").equals(account.getAccount_type().getStringValue())) {
						jsonObj = getJsonResponseForAccountList(jsonObj, account.getAccount_id().getStringValue(),
								account.getAccount_no().getStringValue(), account.getAccount_type().getStringValue(), 
								accountContext, account.getCur_code().getStringValue(), account.getOwner_type().getStringValue());
						jsonArray.put(jsonObj);					
					}
				} else {
					if(data.getParameters().get("screenType") != null && "ACCOUNT_STATEMENT".equals(data.getParameters().get("screenType"))) {
						String allowedAccountTypes = DefaultResourceProvider.ACCOUNT_STATEMENT_SHOW_DETAILS;
						if(allowedAccountTypes.indexOf(account.getAccount_type().getStringValue()) < 0) {
							jsonObj = getJsonResponseForAccountList(jsonObj, account.getAccount_id().getStringValue(),
									account.getAccount_no().getStringValue(), account.getAccount_type().getStringValue(), 
									accountContext, account.getCur_code().getStringValue(), account.getOwner_type().getStringValue());
							jsonArray.put(jsonObj);
						}
					} else {
						jsonObj = getJsonForAccountWithDescription(jsonObj, account.getAccount_id().getStringValue(),
								account.getAccount_no().getStringValue(), account.getAccount_type().getStringValue(), 
								accountContext, account.getCur_code().getStringValue(), account.getOwner_type().getStringValue(), account.getDescription().getStringValue());
						jsonArray.put(jsonObj);											
					}
				}
			}
		}
			}
		//pagination
		jsonParrentArray = offsetLimitRequest(jsonArray,limit,offset);
	
		itemCount = jsonArray.length();
	    jMetaObj.put(ITEM_COUNT, itemCount);
		jMetaObj.put(LIMIT, limit);
		jMetaObj.put(PAGE_COUNT, OpenAPIUtil.getPageCount(itemCount, limit.intValue()));
		jsonResult.put("items",jsonParrentArray);
		jsonResult.put(META, jMetaObj);
		
		return jsonResult;
	}
	
	
	public JSONObject getJsonResponseForAccountList(JSONObject json,String accountId, String accountNo , String accountType , String accountContext , String currency, 
			String ownerType){
		json.put("id", accountId);
		json.put("number", accountNo);
		json.put("type", getAccountTypeFromCode(accountType, ownerType));
		json.put("accountContext", accountContext);
		json.put("currency", currency);
		return json;
	}
	
	public JSONObject getJsonForAccountWithDescription(JSONObject json,String accountId, String accountNo , String accountType , String accountContext , String currency, 
			String ownerType, String description){
		json.put("id", accountId);
		json.put("number", accountNo);
		json.put("type", getAccountTypeFromCode(accountType, ownerType));
		json.put("accountContext", accountContext);
		json.put("currency", currency);
		json.put("description", description);
		return json;
	}
	
	private String getAccountContextFromCore(String accountContext){
		String coreAccountContext = StringUtils.EMPTY;
		switch(accountContext) {
			case VIEW_ACCOUNT:
				coreAccountContext = "ViewAccount";
				break;
			case "INTERNAL-TRANSFER":
				coreAccountContext = "INT";
				break;
			case "THIRD-PARTY-TRANSFER":
				coreAccountContext = "TPT";
				break;
			case "DOMESTIC-TRANSFER":
				coreAccountContext = "DOM";
				break;
			case "MT103":
				coreAccountContext = "MT103";
				break;
			default:
				coreAccountContext = StringUtils.EMPTY;
				break;
		}
		return coreAccountContext;
	}
	
	public JSONObject getAccountType(JSONObject json)
	{
		
		
		switch(json.get("type").toString()){
		case "01":
			json.put("type", "CURRENT");
			break;
		case "02":
			json.put("type", "DEPOSIT");
			break;
		case "03":
			json.put("type", "SAVINGS");
			break;
		case "05":
			json.put("type", "TERM-DEPOSIT");
			break;
		case "04":
			json.put("type", "LOAN");
			break;
		case "06":
			json.put("type", "CREDIT-CARD");
			break;
		default:
		 json.put("type", "OTHER");
		 break;
    	}
		return json;
    	 
	}

	public  JSONObject getAccountBalancesByAccountID(RunData data, String accountId, String curCode) throws GTPException
	{
		// Create rundata and populate User into it
		
		GTPUser user = (GTPUser)data.getUser();
		String language = user.getLanguage();
		Hashtable storage = user.getTempStorage();
		removeFromTempStorage(storage, "in_memory_details_export");
		
		JSONObject resultObj = new JSONObject();
		
		data.getParameters().setString(ACCOUNT_CCY_PARAM, curCode);
		
		ListDef list;

		list = new ListDef(new ClassPathInputSource(CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_XML));		
		list.setViewerType("com.misys.portal.report.viewer.ViewerJSONAccountSummary");

		JSONObject resultJSON = (JSONObject) list.execute(data);
	
		JSONArray itemArray = resultJSON.getJSONArray("items");
		if(itemArray.length()==0)
		{
			resultObj.put("id",accountId);
			
			boolean hasEntity = user.hasEntities(); 
			AccountSet accountSet = new AccountSet();

			Account account = null;
			account = accountSet.retrieveOpenApiUserAccount(accountId, hasEntity, data.getUser().getId(), data);
			
			if(StringUtils.isEmpty(account.getAccount_no().getValue())){
	    		throw new GTPBusinessValidationException("Unauthorized access to account");
	    	}
	    	
			
			
			resultObj.put("id",accountId);

			resultObj.put("number",account.getAccount_no());
			
			resultObj.put("ledgerBalance", "0.0");

			resultObj.put("availableBalance",	"0.0");

			resultObj.put("balanceAsOn", "");
			
			resultObj.put("currency",  account.getCur_code());

			resultObj.put("type",   getAccountTypeFromCode(account.getAccount_type().toString(), account.getOwner_type().toString()));

		}
		else
		{
		for(int i=0; i < itemArray.length(); i++)
		{
		JSONObject obj = itemArray.getJSONObject(i);
		
		if(obj.get("account_no")!=null && StringUtils.isEmpty(obj.get("account_no").toString())){
    		throw new GTPBusinessValidationException("Unauthorized access to account");
    	}
		
		resultObj.put("id",accountId);

		resultObj.put("number",obj.get("account_no").toString());

		resultObj.put("ledgerBalance",obj.get("RunningStatement@LedgerBalance@amt").toString());

		resultObj.put("availableBalance",		obj.get("RunningStatement@AvailableBalance@amt").toString());
		
		
		resultObj.put("balanceAsOn",  fixDateTimeFormat(obj.get(AVAILABLE_BAL).toString()));
		
		resultObj.put("currency",  obj.get("cur_code").toString());

		resultObj.put("type",  getAccountType(obj.get("account_type").toString(),language));
		}
		}
		JSONObject accountObj = getAccountDetails(data, accountId);
		JSONObject obj = new JSONObject();
		obj.put("ACCOUNT_NAME", accountObj.get("acctName"));
		obj.put("STATUS", accountObj.get("status").equals("Y") ? "Active" : "Inactive");
		Object entity = null;
		if(accountObj.has("entity")){
			entity = ((JSONArray) accountObj.get("entity")).getJSONObject(0).get("entityShortName");
		}
		obj.put("ENTITY", entity);
		obj.put("ACCOUNT_TYPE", resultObj.get("type"));
		obj.put("LEDGER_BALANCE", resultObj.get("ledgerBalance"));
		obj.put("AVAILABLE_BALANCE", resultObj.get("availableBalance"));
		obj.put("ACCOUNT_CURRENCY", resultObj.get("currency"));
		obj.put("ACCOUNT_NO",resultObj.get("number"));
		obj.put("COMPANY", user.getCompany_abbv_name());
		obj.put("BANK_ABBV_NAME", accountObj.get("bankName"));
		obj.put("FORMAT", accountObj.get("format"));
		obj.put("ISO_CODE", accountObj.get("isoCode"));

		obj.put("OpeningBalanceamt",resultObj.get("ledgerBalance"));
		obj.put("OpeningBalancevalue_date", resultObj.get("balanceAsOn"));
		obj.put("ClosingBalanceamt",resultObj.get("availableBalance"));
		obj.put("ClosingBalancevalue_date", resultObj.get("balanceAsOn"));
		data.getUser()
		.getTempStorage()
		.put("in_memory_details_export", new JSONArray().put(obj));
		
		return resultObj;
	}
	
	private String fixDateTimeFormat(String balanceAsOn) {
		String returnBalalnceAsOn = balanceAsOn.toUpperCase();
		returnBalalnceAsOn = StringUtils.reverse(returnBalalnceAsOn);
		returnBalalnceAsOn = returnBalalnceAsOn.replaceFirst(":", "\\.");
		return StringUtils.reverse(returnBalalnceAsOn);
	}
	
	
	public static GetAccountSummaryJSONData getInstanceAccountSummary()
	{
		if (instanceAccountSummary == null)
		{
			instanceAccountSummary = new GetAccountSummaryJSONData();
		}

		return instanceAccountSummary;
	}
	
	public JSONArray offsetLimitRequest (JSONArray jsonArray,Integer limit, Integer offset)
	{
		int limitCount = 0;
		int offSetCount = 0;
		//Validate offset range
		
		List<ValidationFailure> validateFields = ValidationUtils.validateInputParameters(limit, offset, "en");
		validateFields.addAll(ValidationUtils.validateLimitAndOffset(limit, offset, jsonArray.length(),DefaultResourceProvider.OPENAPI_ACCOUNTS_LIMIT));
		
		if (!validateFields.isEmpty()) 
		{
			throw new ValidationFieldException(validateFields);
		}
		JSONArray jsonParrentArray = new JSONArray();
		//Iterating over JSONArray
		Iterator it = jsonArray.iterator();
		while(it.hasNext() && limitCount < limit.intValue()) {
			if(offSetCount < offset.intValue())
			{
				offSetCount++;
				it.next();
				continue;
			}
			jsonParrentArray.put(it.next());
			limitCount++;
		}
		
		return jsonParrentArray;
    	 
	}
	
	private String getAccountTypeCode(String accountType)
	{
		
		String typeCode ="";
		switch(accountType)
		{
		case "CURRENT":
			typeCode = "01";
			break;
		case "DEPOSIT":
			typeCode = "02";
			break;
		case "SAVINGS":
			typeCode = "03";
			break;
		case "TERM-DEPOSIT":
			typeCode = "05";
			break;
		case "CREDIT-CARD":
			typeCode="06";
			break;
		case "LOAN":
			typeCode = "04";
		break;
		default:
		typeCode = "";
		break;
		}
		
		return typeCode;
	}
	
	private String getAccountTypeFromCode(String accountType, String ownerType)
	{
		
		String typeCode ="";
		switch(accountType)
		{
		case "01":
			if(ownerType.equals("05")){
				typeCode = "EXTERNAL";
			}else{
				typeCode = "CURRENT";
			}	
			break;
		case "02":
			typeCode = "DEPOSIT";
			break;
		case "03":
			typeCode = "SAVINGS";
			break;
		case "05":
			typeCode = "TERM-DEPOSIT";
			break;
		case "06":
			typeCode="CREDIT-CARD";
			break;
		case "04":
			typeCode = "LOAN";
		break;
		default:
		typeCode = "";
		break;
		}
		
		return typeCode;
	}
	
	public JSONObject getAccountBalancesByType(RunData data, String accountType, String equiCurrency, int limit, int offset) throws GTPException 
	{
		
		GTPUser user = (GTPUser) data.getUser();
		JSONObject jMetaObj = new JSONObject();
		int itemCount = 0;

		
		if(null != accountType )
		{
			String accountTypeCode = getAccountTypeCode(accountType);

		data.getParameters().add("account_type", accountTypeCode);
		}
		if(null != equiCurrency )
		{
		data.getParameters().add("account_ccy", equiCurrency);
		}

		JSONObject json = new JSONObject();
		
		ListDef list;
		
		if(accountType != null)
		{
			
			if(!accountType.equals(OTHER))
			{
		list = new ListDef(new ClassPathInputSource(CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_XML_BY_TYPE));
			}
			else
			{
				list = new ListDef(new ClassPathInputSource(CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_XML_BY_TYPE_OTHERS));
			}	
			}
		else
		{
			list = new ListDef(new ClassPathInputSource(CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_SUMMARY_XML_BY_TYPE));

		}
		list.setViewerType("com.misys.portal.report.viewer.ViewerJSONAccountSummary");

		JSONObject resultJSON = (JSONObject) list.execute(data);
		
		JSONArray jsonArray = new JSONArray();


		JSONArray jsonParrentArray;
		
	JSONArray itemArray = resultJSON.getJSONArray("items");
	
	if("CURRENT".equalsIgnoreCase(accountType))
	{
	json.put("type",BusinessCodes.N068_CURRENT_ACCOUNT);
	}
	else if("SAVINGS".equalsIgnoreCase(accountType))
	{
		json.put("type",BusinessCodes.N068_SAVINGS_ACCOUNT);
	}
	else if("DEPOSIT".equalsIgnoreCase(accountType))
	{
		json.put("type",BusinessCodes.N068_DEPOSIT_ACCOUNT);

	}
	else if("LOAN".equalsIgnoreCase(accountType))
	{
		json.put("type",BusinessCodes.N068_LOAN_ACCOUNT);

	}
	else if("TERM-DEPOSIT".equalsIgnoreCase(accountType))
	{
		json.put("type",BusinessCodes.N068_TERM_DEPOSIT_ACCOUNT);

	}
	else if("CREDIT-CARD".equalsIgnoreCase(accountType))
	{
		json.put("type",BusinessCodes.N068_CREDIT_CARD_ACCOUNT);

	}
	
		for(int i=0; i < itemArray.length(); i++)
		{

		JSONObject resultObj = new JSONObject();

		JSONObject obj = itemArray.getJSONObject(i);


	    
	    
	    String id = obj.get("account_id").toString();


	    		AccountSet accountSet = new AccountSet();
		Account account = null;
		boolean hasEntity = user.hasEntities(); 
		account = accountSet.retrieveOpenApiUserAccount(id, hasEntity, data.getUser().getId(), data);
		JSONObject result  = new JSONObject();
	    result = result.put("type", account.getAccount_type().getStringValue());
	    result = getAccountType(result);
	    
	    		
	    
	    resultObj.put("type", result.get("type"));

	    resultObj.put("id", id);

		resultObj.put("ledgerBalance", obj.get("RunningStatement@LedgerBalance@amt"));

		resultObj.put("availableBalance",	 obj.get("RunningStatement@AvailableBalance@amt"));

		resultObj.put("availableBalanceEquivalent",	  obj.get("RunningStatement@AvailableBalance@convertedAmt"));
		
		resultObj.put("balanceAsOn", fixDateTimeFormat(obj.get(AVAILABLE_BAL).toString()));
		
		resultObj.put("equivalentCurrency", null==equiCurrency?StringUtils.EMPTY:equiCurrency);

		resultObj.put("currency", obj.get("cur_code").toString());
		
		jsonArray.put(resultObj);
		}
		
		
		list.pageSize =10;

		//pagination
		JSONObject jsonResult = new JSONObject();	

				jsonParrentArray = offsetLimitRequest(jsonArray,limit,offset);
				
				itemCount = itemArray.length();
			    jMetaObj.put(ITEM_COUNT, itemCount);
				jMetaObj.put(LIMIT, limit);
				jMetaObj.put(PAGE_COUNT, OpenAPIUtil.getPageCount(itemCount, limit));
				
				jsonResult.put("items",jsonParrentArray);
				jsonResult.put(META, jMetaObj);
				return jsonResult;
				

		
	
	}
	
	private String getAccountType(String accountType,String language)
	{
		String response="";
		if(accountType.toLowerCase().contains(Localization.getGTPString(language,"CURRENT"))){
			response = "CURRENT";
		}else if(accountType.toLowerCase().contains(Localization.getGTPString(language,"SAVINGS"))){
			response = "SAVINGS";
		}else if(accountType.toLowerCase().contains(Localization.getGTPString(language,"LOAN"))){
			response = "LOAN";
		}else if(accountType.toLowerCase().contains(Localization.getGTPString(language,"TERM"))){
			response = "TERM-DEPOSIT";
		}else if(accountType.toLowerCase().contains(Localization.getGTPString(language,"CREDIT"))){
			response = "CREDIT-CARD";
		}else  if(accountType.toLowerCase().contains(Localization.getGTPString(language,"OTHER"))){
			response = "OTHER";
		}
		return response;
	}
	
	public  JSONObject getAccountStatement(RunData data,Integer limit ,Integer offset) throws GTPException
	{
		JSONObject jsonResult = new JSONObject();
		JSONArray jsonArray = new JSONArray();
		JSONObject jMetaObj = new JSONObject();
		ListDef list;
		int itemCount = 0;

		list = new ListDef(new ClassPathInputSource(CASH_LISTDEF_CUSTOMER_AB_ACCOUNT_STATEMENT_XML));
		list.setViewerType("com.misys.portal.report.viewer.ViewerJSONAccountStatement");
		
		if (limit!=null) {
			list.pageSize = limit+1;
		}
		data.getParameters().add("page", offset);

		JSONObject resultJSON = (JSONObject) list.execute(data);
		JSONArray itemArray = resultJSON.getJSONArray("items");
		
		for(int i=0; i < itemArray.length(); i++)
		{
			JSONObject jsonObj = new JSONObject();
			try {
			jsonObj.put("postingDate",ConvertTools.stringDateToIsoDateString(itemArray.getJSONObject(i).get("line@post_date").toString()));
			jsonObj.put("valueDate",ConvertTools.stringDateToIsoDateString(itemArray.getJSONObject(i).get("line@value_date").toString()));
			jsonObj.put("currency",  itemArray.getJSONObject(i).get("line@cur_code").toString());
			
			if(!itemArray.getJSONObject(i).get("line@deposit").toString().equals(StringUtils.EMPTY)) {
				jsonObj.put("amount",itemArray.getJSONObject(i).get("line@deposit").toString());
				jsonObj.put("transactionType","CREDIT");
			}
			else {
				jsonObj.put("amount",itemArray.getJSONObject(i).get("line@withdrawal").toString());
				jsonObj.put("transactionType","DEBIT");
			}
	
			jsonObj.put("balance",itemArray.getJSONObject(i).get("line@runbal_booked").toString());
			jsonObj.put("backOfficeReference",itemArray.getJSONObject(i).get("line@cust_ref_id").toString());
			jsonObj.put("ref1",  itemArray.getJSONObject(i).get("line@reference_1").toString());
			jsonObj.put("ref2",  itemArray.getJSONObject(i).get("line@reference_2").toString());
			}
			catch (JSONException e)
			{
				throw new JSONException("Failed to store formatting details of column: ",e);
			}
			jsonArray.put(jsonObj);
		}
		itemCount = resultJSON.getInt("numRows");
		List<com.finastra.openapi.model.exceptions.ValidationFailure>  validateFields = OpenAPIUtil.validateLimitAndOffset(limit, offset, itemCount,DefaultResourceProvider.OPENAPI_ACCOUNTS_LIMIT);
		if (!validateFields.isEmpty()) {
			throw new ValidationsFieldsException(validateFields);
		}
		// only to hack false sonar report, limit defaults to 10 if not passed in request
		if (limit == null) {
			limit = 1;
		}
	    jMetaObj.put(ITEM_COUNT, itemCount);
		jMetaObj.put(LIMIT , limit);
		jMetaObj.put(PAGE_COUNT, OpenAPIUtil.getPageCount(itemCount, limit));
		jsonResult.put("items",jsonArray);
		jsonResult.put(META, jMetaObj);
		if(jsonResult.isEmpty()) {
			throw new GTPException("Data does not exist");
		}
		return jsonResult;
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
	
	public  JSONObject fetchBalancesForAllSources(RunData data, String accountId) throws GTPException
	{
		GTPUser user = (GTPUser)data.getUser();
		JSONObject responseObject = null;
		boolean hasEntity = user.hasEntities(); 
		AccountSet accountSet = new AccountSet();
		Account account = accountSet.retrieveOpenApiUserAccount(accountId, hasEntity, user.getId(), data);
		ParameterData paramData = CashUtils.getAccountTypePermission(user, account);
		String sourceType = paramData.getData(ParameterData.PARAMETER_DATA_1);
		switch(sourceType) {
			case INTERNAL_SOURCE_KEY:
				responseObject = getAccountBalancesByAccountID(data, accountId, account.getCur_code().getStringValue());
				break;
			case EXTERNAL_SOURCE_KEY:
				responseObject = fetchBalancesFromExternalSource(data, account);
				break;
			default:
				responseObject = getAccountBalancesByAccountID(data, accountId, account.getCur_code().getStringValue());
				break;
		}
		return responseObject;
	}
	
	public  JSONObject fetchBalancesFromExternalSource(RunData data, Account account)
	{
		JSONObject responseObj = null;
		String msgResponse = null;
		JSONObject requestObj = new JSONObject();
		requestObj.put(RUN_DATA, data);
		requestObj.put(ACCOUNT_KEY, account);
		ObjectMapper mapper = new ObjectMapper();
        mapper.setSerializationInclusion(Include.NON_NULL);
		SynchronousInterfaceService service = SynchronousInterfaceServiceManager.getInstance();
        msgResponse = (String) service.process(EXTERNAL_SOURCE_INTERFACE, null, requestObj);
        
        if(null !=msgResponse )
        {
        	responseObj = new JSONObject(msgResponse);
        }
		return responseObj;
	}

}