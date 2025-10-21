package com.misys.portal.webservices.apis.config;

import java.math.BigDecimal;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;

import com.misys.portal.core.util.JetspeedResources;

/**
 * @author pradeekm This class holds constants required for Rest API module.
 */
public interface RestAPIConstants
{

	// RestAPI related properties
	@Value(value = "companyId is REST API constant used to reference username")
	public static final String USERNAME = "username";

	@Value(value = "companyId is REST API constant used to reference Company Name")
	public static final String COMPANY_NAME = "REST_API_COMPANY_NAME";

	@Value(value = "companyId is REST API constant used to reference password")
	public static final String PASSWORD = "password";

	@Value(value = "companyId is REST API constant used to reference user-id")
	public static final String USERID = "userId";

	@Value(value = "companyId is REST API constant used to reference company id constant")
	public static final String COMPANYID = "companyId";

	@Value(value = "RESTAPI constant used as a subsititute or constant when an empty string needs to be passed")
	public static final String EMPTY_STRING = "";
	
	@Value(value = "companyId is REST API constant used to reference password")
	public static final String OTP = "password";

	@Value(value = "This is a REST API constant used to configure restapi.properties")
	public static final String REST_API_CONFIG = "config/restapi.properties";

	@Value(value = "This is a REST API constant used to reference 'restapi.'")
	public static final String REST_API = "restapi.";

	@Value(value = "This is a REST API constant used to reference error message")
	public static final String ERROR_MESSAGE = "errorMessage";

	@Value(value = "This is a REST API constant used to reference not Logged-in error message")
	public static final String LOGGEDIN_ERROR_MESSAGE = "LOGGEDIN_ERROR_MESSAGE";

	@Value(value = "This is a REST API constant used to reference language error message")
	public static final String INPUT_LAUNGUAGE_ERROR_MESSAGE = "INPUT_LAUNGUAGE_ERROR_MESSAGE";

	@Value(value = "This is a REST API constant used to reference count error message")
	public static final String INPUT_COUNT_ERROR_MESSAGE = "INPUT_COUNT_ERROR_MESSAGE";
	
	@Value(value = "This is a REST API constant used to reference start error message")
	public static final String INPUT_START_ERROR_MESSAGE = "INPUT_START_ERROR_MESSAGE";
	
	@Value(value = "This is a REST API constant used to reference date error message")
	public static final String INPUT_DATE_ERROR_MESSAGE = "INPUT_DATE_ERROR_MESSAGE";
	
	@Value(value = "This is a REST API constant used to reference mode error message")
	public static final String INPUT_MODE_ERROR_MESSAGE = "INPUT_MODE_ERROR_MESSAGE";
	
	@Value(value = "This is a REST API constant used to reference invalid start error message")
	public static final String TRANSACTION_NOT_FOUND = "TRANSACTION_NOT_FOUND";
	
	@Value(value = "This is a REST API constant used to reference invalid input error message")
	public static final String INVALID_INPUT_FORMAT = "INVALID_INPUT_FORMAT";
	
	@Value(value = "This is a REST API constant used to reference currency not found error message")
	public static final String CURRENCY_NOT_FOUND = "CURRENCY_NOT_FOUND";
	
	@Value(value = "This is a REST API constant used to reference message")
	public static final String MESSAGE = "REST_API_MESSAGE";

	@Value(value = "This is a REST API constant used to reference status")
	public static final String STATUS = "REST_API_STATUS";

	@Value(value = "This is a REST API constant used to reference user-language")
	public static final String USER_LANGUAGE = "USER_LANGUAGE";

	@Value(value = "This is a REST API constant used to reference reference-id")
	public static final String REFERENCE_ID = "referenceid";

	@Value(value = "This is a REST API constant used to reference tnxid")
	public static final String TNX_ID = "tnxid";

	@Value(value = "This is a REST API constant used to reference error message when authentication problem occurs")
	public static final String AUTHENTICATION_ERROR_MESSAGE = "Company or Username is not correct";

	@Value(value = "This is a REST API constant used to reference error if inputs are not sufficient to make a request")
	public static final String INSUFFICIENT_INPUT_ERROR_MESSAGE = "Insufficient Inputs to make the request to the server";

	@Value(value = "This is a REST API constant used to reference application/json type")
	public static final String APPLICATION_JSON = "application/json";

	@Value(value = "This is a REST API constant used to reference language")
	public static final String LANGUAGE = "language";

	@Value(value = "This is a REST API constant used to reference the screen type i.e AjaxScreen")
	public static final String AJAX_SCREEN = "AjaxScreen";

	@Value(value = "This is a REST API constant used to reference invalid language error message")
	public static final String INVALID_LANGUAGE = "INVALID_LANGUAGE";

	@Value(value = "This is a REST API constant used to reference same language message ")
	public static final String SAME_LANGUAGE = "SAME_LANGUAGE";

	@Value(value = "This is a REST API constant used to reference changepassword")
	public static final String PASSWORD_VALUE = "changepassword";

	@Value(value = "This is a REST API constant used to reference confirmpassword")
	public static final String PASSWORD_CONFIRM = "confirmpassword";

	@Value(value = "This is a REST API constant used to reference password mismatch")
	public static final String PASSWORD_ERROR = "PASSWORD_ERROR";

	@Value(value = "This is a REST API constant used to reference userSelectedLanguage")
	public static final String USER_SELECTED_LANGUAGE = "userSelectedLanguage";

	@Value(value = "This is a REST API constant used to reference value")
	public static final String VALUE = "value";

	@Value(value = "This is a REST API constant used to reference account_id")
	public static final String ACCOUNT_ID = "account_id";

	@Value(value = "This is a REST API constant used to reference account_type")
	public static final String ACCOUNT_TYPE = "account_type";

	@Value(value = "This is a REST API constant used to reference account_ccy")
	public static final String ACCOUNT_CCY = "account_ccy";

	@Value(value = "This is a REST API constant used to refer FundTransferScreen")
	public static final String FUND_TRANSFER = "FundTransferScreen";

	@Value(value = "This is a REST API constant used to refer module_ajax_mobile")
	public static final String AJAX_SCREEN_MODULE = "module_ajax_mobile";

	@Value(value = "This is a REST API constant used to refer module_fundTransfer")
	public static final String FUND_TRANSFER_MODULE = "module_fundTransfer";

	@Value(value = "This is a REST API constant used to refer count")
	public static final String COUNT = "count";

	@Value(value = "This is a REST API constant used to refer start")
	public static final String START = "start";

	@Value(value = "This is a REST API constant used to refer entity")
	public static final String ENTITY = "entity";

	@Value(value = "This is a REST API constant used to refer autoForward")
	public static String AUTO_FORWARD = "autoForward";

	@Value(value = "This is a REST API constant used to refer reauth_otp_response")
	public static String REAUTH_OTP_RESPONSE = "reauth_otp_response";

	@Value(value = "This is a REST API constant used to refer list_keys")
	public static String LIST_KEYS = "list_keys";

	@Value(value = "This is a REST API constant used to refer token")
	public static String TOKEN = "token";

	@Value(value = "This is a REST API constant used to refer userBankTimeZone")
	public static String USER_TIME_ZONE = "userBankTimeZone";

	@Value(value = "This is a REST API constant used to refer returnComments")
	public static final String RETURN_COMMENTS = "returnComments";

	@Value(value = "This is a REST API constant used to refer mode")
	public static final String MODE = "mode";
	
	@Value(value = "This is a REST API constant used to refer category")
	public static final String CATEGORY = "category";

	@Value(value = "This is a REST API constant used to refer mode")
	public static final String LOGIN_MODE = "LOGIN_MODE";

	@Value(value = "This is a REST API constant used to refer user")
	public static final String USER = "REST_API_USER";
	
	@Value(value = "This is a REST API constant used to refer otp_auth")
	public static final String OTP_AUTH = "otp_auth";
	
	@Value(value = "This is a REST API constant used to refer otp_auth_validate")
	public static final String OTP_AUTH_VALIDATE = "otp_auth_validate";

	@Value(value = "This is a REST API constant used to refer accept_terms")
	public static final String ACCEPT_TERMS = "accept_terms";

	@Value(value = "This is a REST API constant used to refer change_password_qa")
	public static final String CHANGE_PASSWORD_QA = "change_password_qa";
	
	@Value(value = "This is a REST API constant used to refer change_passwor")
	public static final String CHANGE_PASS_KEY = "change_password";
	
	@Value(value = "This is a REST API constant used to refer password_value")
	public static final String PASS_KEY_VAL = "password_value";

	@Value(value = "This is a REST API constant used to refer password_confirm")
	public static final String PASS_KEY_CONFIRM = "password_confirm";

	@Value(value = "This is a REST API constant used to refer password_value")
	public static final String PASSWORD_VALUE_QA = "new_password_value";

	@Value(value = "This is a REST API constant used to refer password_confirm")
	public static final String PASSWORD_CONFIRM_QA = "new_password_confirm";

	@Value(value = "This is a REST API constant used to refer new_user_name")
	public static final String NEW_USER_NAME = "new_user_name";

	@Value(value = "This is a REST API constant used to refer new_user_name")
	public static final String T_AND_C_FLAG = "tandcflag";

	@Value(value = "This is a REST API constant used to refer phone")
	public static final String PHONE = "phone";

	@Value(value = "This is a REST API constant used to refer email")
	public static final String EMAIL = "email";

	@Value(value = "This is a regular expression used to validate date format")
	public static final String DATE_VALIDATION_REGEX = "dd/MM/yyyy";

	@Value(value = "This is a REST API constant used to refer start date")
	public static final String START_DATE = "start_date";

	@Value(value = "This is a REST API constant used to refer end date")
	public static final String END_DATE = "end_date";

	@Value(value = "This is a REST API constant used to refer refId")
	public static final String GETVALIDATIONUSERSLIST_REFID = "refId";

	@Value(value = "This is a REST API constant used to refer tnxId")
	public static final String GETVALIDATIONUSERSLIST_TNXID = "tnxId";

	@Value(value = "This is a REST API constant used to refer productCode")
	public static final String GETVALIDATIONUSERSLIST_PRODUCTCODE = "productCode";

	@Value(value = "This is a REST API constant used to refer productCode")
	public static final String GETVALIDATIONUSERSLIST_TNXTYPE = "tnxType";

	@Value(value = "This is a REST API constant used to refer min_amount")
	public static final String MIN_AMOUNT = "min_amount";

	@Value(value = "This is a REST API constant used to refer max_amount")
	public static final String MAX_AMOUNT = "max_amount";
	
	@Value(value = "This is a REST API constant used to refer box_ref")
	public static final String BOX_REF = "box_ref";

	@Value(value = "This is a REST API constant used to refer cur_code")
	public static final String CUR_CODE = "cur_code";

	@Value(value = "This is a REST API constant used to refer product_code")
	public static final String PRODUCT_CODE = "product_code";
	
	@Value(value = "This is a REST API constant used to refer sub product_code")
	public static final String SUB_PRODUCT_CODE = "sub_product_code";

	@Value(value = "This is a REST API constant used to refer date pattern regex in restapi.properties")
	public static final String CURRENCY_VALIDATION_REGEX_PROPERTY = "restapi.currency.pattern";

	@Value(value = "This is a regular expression used to validate currency format")
	public static final String CURRENCY_VALIDATION_REGEX = JetspeedResources.getString(
			CURRENCY_VALIDATION_REGEX_PROPERTY,
				"^(([1-9]\\d{0,2}(,\\d{3})*)|(([1-9]\\d*)?\\d))(\\.\\d\\d)?");

	@Value(value = "This is a REST API constant used to reference error message for Minimum Amount is not in correct format")
	public static final String CURRENCY_PATTERN_MIN_AMOUNT_ERROR_MESSAGE = "CURRENCY_PATTERN_MIN_AMOUNT_ERROR_MESSAGE";

	@Value(value = "This is a REST API constant used to reference error message for Minimum Amount is not in correct format")
	public static final String CURRENCY_PATTERN_MAX_AMOUNT_ERROR_MESSAGE = "CURRENCY_PATTERN_MAX_AMOUNT_ERROR_MESSAGE";

	@Value(value = "This is a regular expression used to validate if end_date is greater than start_date")
	public static final String INVALID_DATE_ERROR_MESSAGE = "INVALID_DATE_ERROR_MESSAGE";

	@Value(value = "This is a REST API constant used to refer failed.")
	public static final String FAILED = "REST_API_FAILED";

	@Value(value = "This is a REST API constant used to refer success.")
	public static final String SUCCESS = "REST_API_SUCCESS";

	@Value(value = "This is a REST API constant used to refer user has logged in.")
	public static final String USER_LOGGED_IN = "USER_LOGGED_IN";

	@Value(value = "This is a REST API constant used to refer user is inactive.")
	public static final String USER_INACTIVE = "USER_INACTIVE";

	@Value(value = "This is a REST API constant used to refer user is inactive.")
	public static final String USER_CURRENT_MODE = "USER_CURRENT_MODE";
	
	@Value(value = "This is a REST API constant used to refer user has entered wrong otp.")
	public static final String INVALID_OTP = "INVALID_OTP";

	@Value(value = "This is a REST API constant used to refer user otp is expired.")
	public static final String OTP_EXPIRE_TIMEOUT = "OTP_EXPIRE_TIMEOUT";

	@Value(value = "This is a REST API constant used to refer response.")
	public static final String RESPONSE = "response";

	@Value(value = "This is a REST API constant used to display error message.")
	public static final String INSUFFICIENT_DATA = "INSUFFICIENT_DATA";

	@Value(value = "This is a REST API constant used to refer operation.")
	public static final String OPERATION = "operation";

	@Value(value = "This is a REST API constant used to refer tnxtype.")
	public static final String TNX_TYPE = "tnxtype";

	@Value(value = "This is a REST API constant used to refer option.")
	public static final String OPTION = "option";

	@Value(value = "This is a REST API constant used to refer SubmitHelpdeskInitiation.")
	public static final String CONTACT_HELP_DESK_BUNDLE = "SubmitHelpdeskInitiation";

	@Value(value = "This is an error message to be displayed if END_DATE does not match dd/mm/yyyy pattern")
	public static final String INVALID_PATTERN_END_DATE_MESSAGE = "INVALID_PATTERN_END_DATE_MESSAGE";

	@Value(value = "This is an error message to be displayed if START_DATE do matches the pattern")
	public static final String INVALID_PATTERN_START_DATE_MESSAGE = "INVALID_PATTERN_START_DATE_MESSAGE";

	@Value(value = "This is a REST API constant used to refer EN.")
	public static final String EN = "en";

	@Value(value = "This is a REST API constant used to refer PAB_THRESHOLD_AMOUNT_EXCEEDED.")
	public static final String PAB_THRESHOLD_AMOUNT_EXCEEDED = "PAB_THRESHOLD_AMOUNT_EXCEEDED";

	@Value(value = "This is a REST API constant used to refer PRE_APPROVED.")
	public static final String PRE_APPROVED = "pre_approved";

	@Value(value = "This is a REST API constant used to refer APPLICANT_ACT_PAB.")
	public static final String APPLICANT_ACT_PAB = "applicant_act_pab";

	@Value(value = "This is a REST API constant used to refer PRE_APPROVED_STATUS.")
	public static final String PRE_APPROVED_STATUS = "pre_approved_status";

	@Value(value = "This is a REST API constant used to refer AUTO_FORWARD_SUBMIT.")
	public static final String AUTO_FORWARD_SUBMIT = "AUTO_FORWARD_SUBMIT";

	@Value(value = "This is a REST API constant used to refer TRANSFER_DATE.")
	public static final String TRANSFER_DATE = "transfer_date";

	@Value(value = "This is a REST API constant used to refer TODAYS_DATE.")
	public static final String TODAYS_DATE = "todays_date";

	@Value(value = "This is a REST API constant used to refer REMITTANCE_TEXT.")
	public static final String REMITTANCE_TEXT = "remittance_details";

	@Value(value = "This is a REST API constant used to refer TRANSFER_PURPOSE.")
	public static final String TRANSFER_PURPOSE = "transfer_purpose_list";

	@Value(value = "This is a REST API constant used to refer PRODUCT_TYPES.")
	public static final String PRODUCT_TYPES = "product-types";

	@Value(value = "This is a REST API constant used to refer DR_CR.")
	public static final String DR_CR = "dr-cr";

	@Value(value = "This is a REST API constant used to refer BANK_ABBV_NAME.")
	public static final String BANK_ABBV_NAME = "bank_abbv_name";

	@Value(value = "This is a REST API constant used to refer CURRENCYTYPE.")
	public static final String CURRENCYTYPE = "currencyType";

	@Value(value = "This is a REST API constant used to refer password_value.")
	public static final String PASSWORDVALUE = "password_value";
	
	@Value(value = "This is a REST API constant used to refer Rest API channel.")
	public static final String REST_API_CHANNEL = "restAPI";
	
	@Value(value = "This is a REST API constant used to refer Rest API channel constant.")
	public static final String REST_API_CHANNEL_CONSTANT = "channel";
	
	@Value(value = "This is a REST API constant used to refer Rest API channel constant.")
	public static final String REST_API_TNX_CUR_CODE = "tnx_cur_code";
	
	@Value(value = "This is a REST API constant used to refer action constant.")
	public static final String REST_API_ACTION = "action";
	
	@Value(value = "This is an OPEN API constant used to refer Open API channel.")
	public static final String OPEN_API_CHANNEL = "openAPI";
	
	public static final BigDecimal BIG_DECIMAL_AMOUNT_ZERO = BigDecimal.ZERO;
	
	@Value(value = "This is an OPEN API constant used to refer ajaxoption in usertasks.")
	public static final String AJAX_OPTION = "ajaxoption";
	
	@Value(value = "This is an OPEN API constant used to refer item type in usertasks.")
	public static final String ITEM_TYPE = "item_type";
	
	@Value(value = "This is a REST API constant used to refer option in SG.")
	public static final String SG_OPTION = "sg_option";
	
	public static final String ITEMS = "items";
	
	public static final String STORE = "store";
		
	public static final String LIST_VALUE = "listValues";
	
	public static final String AMOUNT = "amount";

	public static final String ISO_CODE = "iso_code";
	
	public static final String BUY_TT_RATE = "buy_tt_rate";
	
	public static final String MID_TT_RATE = "mid_tt_rate";
	
	public static final String SELL_TT_RATE = "sell_tt_rate";
	
	public static final String DELIMETER_TOKENIZER = ",";
	
	@Value(value = "This is a REST API constant used to reference invalid portal properties configuaration  error message")
	public static final String INVALID_PROVIDER_NAME_PROPERTIES = "INVALID_PROVIDER_NAME_PROPERTIES";
	
	public static final String SQL_LIKE_FUNCTION = "%";
	 	
	public static final String PRODUCT_TABLE_INIT = "GTP_PRODUCT_";
	
	 public static final String PRODUCT_TABLE_END = "_TNX";
		
	@Value(value = "This is an OPEN API constant used to refer action status.")
	public static final String ACTION_STATUS = "actionStatus";
	
	@Value(value = "This is an OPEN API constant used to refer the return type for IssuedUndertaking.")
	public static final String CLASS_PRODUCT_IU = "com.misys.portal.trade.webservices.apis.pojo.request.IssuedUndertaking";
	
	@Value(value = "This is an OPEN API constant used to refer the return type for ReceivedUndertaking.")
	public static final String CLASS_PRODUCT_RU = "com.misys.portal.trade.webservices.apis.pojo.ReceivedUndertaking";
	
	@Value(value = "This is an OPEN API constant used to refer the API response.")
	public static final String RESPONSE_SUCCESS = "SUCCESS";
	
	@Value(value = "This is an OPEN API constant used to refer the API response.")
	public static final String RESPONSE_FAILURE = "FAILURE";
	
	@Value(value = "This is an OPEN API constant used to refer the API response.")
	public static final String RESPONSE_REAUTH_FAILURE = "REAUTH_FAILURE";
	
	@Value(value = "This is an OPEN API constant used to refer the API response.")
	public static final String RESPONSE_VALIDATION_FAILURE = "VALIDATION_FAILURE";
	
	@Value(value = "This is an OPEN API constant used to refer the API response.")
	public static final String RESPONSE_AUTHORISATION_FAILURE = "AUTHORISATION_FAILURE";
	@Value(value = "This is an OPEN API constant used to refer the API response.")
	public static final String GTPMESSAGE_HTML = "<p id='gtpMessage'>";
	
	@Value(value = "This is an OPEN API constant used to refer transaction status")
	public static final String TNX_STATUS = "tnxStatus";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e beneficiary")
	public static final String BENEFICIARY = "beneficiary";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e beneficiary_name")
	public static final String BENEFICIARY_NAME = "beneficiary_name";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e beneficiary_abbv_name")
	public static final String BENEFICIARY_ABBV_NAME = "beneficiary_abbv_name";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e GetJSONData")
	public static final String GET_JSON_DATA = "GetJSONData";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e listdef")
	public static final String LISTDEF = "listdef";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e tnx")
	public static final String TNX = "tnx";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e boRefId")
	public static final String BOREFID = "boRefId";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e bo_ref_id")
	public static final String BO_REF_ID="bo_ref_id";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e referenceId")
	public static final String REFERENCEID = "referenceId";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e address_line_1")
	public static final String ADDRESS_LINE_1 = "address_line_1";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e address_line_2")
	public static final String ADDRESS_LINE_2 = "address_line_2";
	
	@Value(value = "This is a REST API constant used to reference account_no")
	public static final String ACCOUNT_NO = "account_no";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e dom")
	public static final String DOM = "dom";
	
	@Value(value = "This is a REST API constant used to reference the screen type i.e key")
	public static final String KEY = "key";
	
	public static final String PAYMENT_STATUS = "payment_status";
	
	public static final String PAGE = "page";

	public static final String ROWS_COUNT = "numRows";
	
	@Value(value = "This is a REST API Pattern match string which can be used to fetch Access Tokens from response body of a B2B external API call")
	public static final Pattern accessTokenPattern = Pattern.compile(".*\"access_token\"\\s*:\\s*\"([^\"]+)\".*");
	
	@Value(value = "This is a REST API Pattern match string which can be used to fetch Embed Tokens from response body of a B2B external API call")
	public static final Pattern embedTokenPattern = Pattern.compile(".*\"token\"\\s*:\\s*\"([^\"]+)\".*");
	
	@Value(value = "This is a Open API post method string value which can be passed while making REST API calls")
	public static final String POST = "post";
	
	@Value(value = "This is a Open API get method string value which can be passed while making REST API calls")
	public static final String GET = "get";
	
	@Value(value = "This is a Open API scope request parameter used for getting accesstokens when Authorization flow is Oauth 2.0")
	public static final String SCOPE = "scope";
	
	@Value(value = "This is a Open API client_id request paramter used for getting accesstokens when Authorization flow is Oauth 2.0")
	public static final String CLIENT_ID = "client_id";
	
	@Value(value = "This is a Open API client_secret request paramter used for getting accesstokens when Authorization flow is Oauth 2.0")
	public static final String CLIENT_SECRET = "client_secret";
	
	@Value(value = "This is a Open API grant_type request paramter used for getting accesstokens when Authorization flow is Oauth 2.0")
	public static final String GRANT_TYPE = "grant_type";
	
	@Value(value = "This is a Open API resource request paramter used for getting accesstokens when Authorization flow is Oauth 2.0")
	public static final String RESOURCE = "resource";
	
	@Value(value = "This is a Open API tenantid request paramter used for getting accesstokens when Authorization flow is Oauth 2.0")
	public static final String TENANT_ID = "tenant_id";
	
	@Value(value = "This is a Open API authorization request header paramter used for getting accesstokens when Authorization flow is Oauth 2.0")
	public static final String AUTHORIZATION_HEADER = "Authorization";
	
	public static final String SUB_MENUS = "subMenus";
	
	public static final String SUB_MENU_URL = "subMenuUrl";
	
	public static final String SUB_MENU_LABEL = "subMenuLabel";
	
	public static final String SUCCESS_MSG = "success";
	
	public static final String TEMPLATE_SAVED_MSG = "Template Saved";
	public static final String MESSAGE_SUBMITTED = "Message Submitted";
	
	public static final String STATUS_MESSAGE = "This {0} has been already saved or submitted";
	
	public static final String SAVE_MESSAGE = "The ELC number {0} has been saved as a draft";
	
	public static final String CAPTCHA = "captcha";
	
	public static final String ACTION_CODE_SAVE = "SaveELFreeFormat";
	
	public static final String ACTION_CODE = "actionCode";	
	
	public static final String ACTION_REQ_CODE = "actionReqCode";	
	
	public static final String MESSAGE_KEY="messageKey";
	
	public static final String MESSAGE_ARGS="messageArgs";
	
	public static final String FACILITY_REFERENCE = "facility";
	
	public static final String FACILITY_ID = "facilityId";
	
	public static final String SUB_PRODUCT = "subProduct";
	
	public static final String PRODUCT_TYPE_CODE = "productTypeCode";
	
	public static final String BENEFICIARY_COUNTRY = "beneficiaryCountry";
	
	public static final String PRODUCTCODE = "productCode";
	
	public static final String MODEL = "model";
	
	public static final String SUBMIT = "SUBMIT";
	
	public static final String EVENT_DETAILS = "EVENT-DETAILS";
	
	public static final String CASH = "CASH";
	
	public static final String USER_FIRST_NAME = "userFirstName";
	
	public static final String USER_LAST_NAME = "userLastName";
	
	public static final String COMPANY_ABBV_NAME = "companyAbbvName";
	
	public static final String COMPANY_EMAIL = "companyEmail";
	
	public static final String USER_EMAIL = "userEmail";
	
	public static final String REAUTHTYPE = "reauthType";
	
	public static final String SUB_TNX_TYPE_CODE = "subtnxTypeCode";
	
	public static final String PARM_ID = "parmId";
	
  	public static final String SUBPRODUCTCODE = "subProductCode";
  	
  	public static final String TNX_TYPE_CODE = "tnxTypeCode";
  	
  	public static final String OTHER_ID = "otherId";
  	
  	public static final String SUBTNX_TYPE_CODE = "subTnxTypeCode";

	public static final String LOGIN_API_SERVICE = "LoginApiService";
	
	public static final String DEFAULT_ENTITY_CONFIGURED = "Y";

	public static final String GROUPID = "groupId";
	
	public static final String BENEGROUP_REAUTH = "reauthValid";
	
	public static final String DEFAULT_FLAG = "Y";
	
	public static final String NOT_FLAG = "N";
	
	public static final String ENQUIRY = "ENQUIRY";

	public static final String LENIDNG = "LOAN";
	
	public static final String ACCESSTOKEN = "ACCESSTOKEN";
	
	public static final String IS_FOR_API_PARAM_ENCRYPTION = "isForAPIParamEncryption";
	@Value(value = "This is a REST API constant used to refer vasco first registraion screen")
	public static final String VASCO_STEP_ONE = "tokenregisterstepone";
  	
  	@Value(value = "This is a REST API constant used to refer vasco second registraion screen")
	public static final String VASCO_STEP_TWO = "tokenregistersteptwo";
  	
  	@Value(value = "This is a REST API constant used to refer vasco third registraion screen")
	public static final String VASCO_STEP_THREE = "tokenregisterstepthree";
}
