package com.misys.portal.cib.common.resources;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.util.RunData;

import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.ResourceProvider;
import com.misys.portal.common.resources.StaticResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.util.GTPAccessControlList;

/**
 * Technical Codes for MTP
 * <p>
 *
 * @author Neomalogic
 * @see StaticResourceProvider
 * @see ResourceProvider
 * @see ResourceManager
 */

public class CIBTechnicalResourceProvider extends TechnicalResourceProvider {
	private static Map<String, String> dbCache = new HashMap<String, String>();
	private static final Log LOG = LogFactory.getLog(TechnicalResourceProvider.class);
	public static final String FT_CRD_SCREEN = "FundTransferScreen";

	public static final String TABLE_TEMPLATE_IC = "GTP_TEMPLATE_IC"; // ADD BY INFOTECH For Create IC From Template

	public static final String TABLE_BENEFICIARY_TNX = "GTP_BENEFICIARY_TNX";

	public static final String CLASS_TEMPLATE_IC = "com.misys.portal.cib.product.ic.common.TemplateImportCollection"; // ADD
																														// BY
																														// INFOTECH

	public static final String CLASS_BENEFICIARY_TNX = "com.misys.portal.systemfeatures.common.StaticBeneficiaryTnx";

	public static final String TF_ECRBP_SCREEN = "EXPORT";

	public static final String LC_LCSTD_OPTION = "LCSTD";
	public static final String PIPE_OPERATOR_CHARACTER = "|";

	public static final String COMMA_CHARACTER = ",";

	public static final String SEMICOLON_CHARACTER = ";";
	public static final String CUSTOM_TENOR = "custom_tenor";
	public static final String NARRATIVE = "Narrative";
	public static final String FETCH_ALL_DATA = "fetchAllData";
	public static final String ATT_IDS = "attids";
	public static final String ENABLE_MULTIPLE_DOWNLOAD_FORMAT = "enableMultipeDownloadFormat";
	public static final String BOREFID = "bo_ref_id";
	public static final String ATTACHMENT_USER = "attachmentuser";
	public static final String AUDIT_XLS_EXPORT_FILE_NAME = "audit.xls";
	public static final String PREVIEW_REPORT = "previewReport";
	public static final String ADHOC_BENEFICIARY = "adhoc_beneficiary";
	public static final String BILL_DUE_DATE = "bill_dueDate";

	public static final String BILL_DUE_DATE2 = "bill_dueDate2";

	public static final String BORROWER_REF = "borrowerRef";
	public static final String DEPARTMENT = "DEPARTMENT";

	public static final String SUB_DEPARTMENT = "SUB_DEPARTMENT";

	public static final String BUILDING_NUMBER = "BUILDING_NUMBER";

	public static final String BUILDING_NAME = "BUILDING_NAME";

	public static final String FLOOR = "FLOOR";

	public static final String POST_BOX = "POST_BOX";

	public static final String ROOM = "ROOM";

	public static final String TOWN_LOCATION_NAME = "TOWN_LOCATION_NAME";

	public static final String DISTRICT_NAME = "DISTRICT_NAME";
	public static final String SE_LNCDS_SCREEN = "SecureEmailScreen";
	public static final String PRODUCT_LISTING_SCREEN = "productListing";
	public static final String FT_LNFP_SCREEN = "LoanFeePaymentScreen";

	public static final String BK_BLFP_SCREEN = "LoanFeePaymentScreen";
	public static final String SET_ENTITY_SCREEN = "SetEntityScreen";
	// UDE
	public static final String UDE_SCREEN = "UDEScreen";
	public static final String AL_SCREEN = "AlertsScreen";

	// option
	public static final String ALERT_MAINTENANCE = "ALERT_MAINTENANCE";
	public static final String TABLE_PRODUCT_LC_TNX_EVENT = "GTP_PRODUCT_LC_TNX_EVENT";
	public static final String TABLE_PRODUCT_SG_TNX_EVENT = "GTP_PRODUCT_SG_TNX_EVENT";
	public static final String TABLE_PRODUCT_TF_TNX_EVENT = "GTP_PRODUCT_TF_TNX_EVENT";
	public static final String TABLE_PRODUCT_EL_TNX_EVENT = "GTP_PRODUCT_EL_TNX_EVENT";
	public static final String TABLE_PRODUCT_EC_TNX_EVENT = "GTP_PRODUCT_EC_TNX_EVENT";
	public static final String TABLE_PRODUCT_IC_TNX_EVENT = "GTP_PRODUCT_IC_TNX_EVENT";
	public static final String TABLE_PRODUCT_BG_TNX_EVENT = "GTP_PRODUCT_BG_TNX_EVENT";
	public static final String TABLE_PRODUCT_BR_TNX_EVENT = "GTP_PRODUCT_BR_TNX_EVENT";
	public static final String TABLE_PRODUCT_IR_TNX_EVENT = "GTP_PRODUCT_IR_TNX_EVENT";
	public static final String TABLE_TEMPLATE_TF = "GTP_TEMPLATE_TF";
	public static final String TABLE_PRODUCT_LI_TNX_EVENT = "GTP_PRODUCT_LI_TNX_EVENT";
	// User Saved Preference
	public static final String TABLE_USER_SAVED_PREFERENCE = "GTP_USER_SAVED_PREFERENCE";

	// column customization
	public static final String TABLE_CUSTOMIZED_COLUMN = "GTP_CUSTOMIZED_COLUMN";

	public static final String TABLE_USER_SAVED_PREFERENCE_DETAILS = "GTP_USER_SAVED_PREF_DETAIL";
	public static final String TABLE_PRODUCT_STRUCTURED_ADDRESS = "GTP_PRODUCT_STR_ADDR";

	public static final String TABLE_PRODUCT_STRUCTURED_ADDRESS_TNX = "GTP_PRODUCT_STR_ADDR_TNX";

	public static final String TABLE_TEMPLATE_STRUCTURED_ADDRESS = "GTP_TEMPLATE_STR_ADDR";
	public static final String TABLE_PRODUCT_PAYMENT_TENOR = "GTP_PRODUCT_PAYMENT_TENOR";

	public static final String TABLE_PRODUCT_PAYMENT_TENOR_TNX = "GTP_PRODUCT_PAYMENT_TENOR_TNX";

	public static final String TABLE_TEMPLATE_PAYMENT_TENOR = "GTP_TEMPLATE_PAYMENT_TENOR";
	public static final String TABLE_TODO_LIST_PRODUCT_TXN = "GTP_TODO_LIST_PRODUCT_TNX";
	public static final String TABLE_COMPANY_ALERT = "GTP_COMPANY_ALERT";

	public static final String TABLE_COMPANY_ALERT_KEY_VALUE = "GTP_COMPANY_ALERT_KEY_VALUE";
	public static final String GTP_THREEDOTS = "GTP_THREEDOTS";
	public static final String STANDARD_REPORT = "STANDARD_REPORT";

	public static final int STANDARD_REPORT_BANKGROUP_ID = 2;
	public static final String DASHBOARD_TYPE_TRADE = "TRADE";
	// Table for managing multi node user session and node information.
	public static final String GTP_USER_NODE_SESSION = "GTP_USER_NODE_SESSION";

	// Alert Template Table
	public static final String TABLE_ALERT_TEMPLATE = "GTP_ALERT_TEMPLATE";

	public static final String TABLE_ALERT_TEMPLATE_COLUMN_TEMPLATE_ID = "TEMPLATE_ALERT_ID";

	public static final String TABLE_ALERT_TEMPLATE_COLUMN_TEMPLATE_NAME = "TEMPLATE_NAME";

	public static final String TABLE_ALERT_TEMPLATE_COLUMN_OWNER = "OWNER";

	public static final String TABLE_ALERT_TEMPLATE_DETAILS = "GTP_ALERT_TEMPLATE_DETAILS";

	public static final String TABLE_COMPANY_ALERTS_TEMPLATE = "GTP_COMPANY_ALERTS_TEMPLATE";
	public static final String SEQUENCE_PAYMENT_TENOR = "GTP_PAYMENT_TENOR_SEQ";
	public static final String SEQUENCE_BENEFICIARY_GROUP = "GTP_BENEFICIARY_GROUP_SEQ";
	public static final String SEQUENCE_ALERT_TEMPLATE = "GTP_ALERT_TEMPLATE_SEQ";

	public static final String SEQUENCE_ALERT_MAINTENANCE = "GTP_ALERT_MAINTENANCE_SEQ";
	public static final String SEQUENCE_USER_SAVED_PREFERENCE = "GTP_USER_SAVED_PREFERENCE_SEQ";

	public static final String SEQUENCE_CUSTOMIZED_COLUMN = "GTP_CUSTOMIZED_COLUMN_SEQ";

	public static final String SEQUENCE_USER_SAVED_PREFERENCE_DETAILS = "GTP_USER_SAVED_PRE_DETAILS_SEQ";
	public static final String SEQUENCE_ADHOC_BENE_ID_SEQ = "GTP_ADHOC_BENE_ID_SEQ";
	public static final String CLASS_TEMPLATE_TF = "com.misys.portal.product.tf.common.TemplateFinancingRequest";
	public static final String CATEGORY_CASH = "CASH";

	public static final String CATEGORY = "category";

	public static final String OTHER_ID = "otherid";

	public static final String CATEGORY_CSF = "CSF";

	public static final String PRODUCT_BK = "BK";

	public static final String PRODUCT_BM = "BM";

	public static final String PRODUCT_FT = "FT";
	public static final String CLASS_PRODUCT_STRUCTURED_ADDRESS = "com.misys.portal.product.common.MasterStructuredAddress";

	public static final String CLASS_PRODUCT_STRUCTURED_ADDRESS_TNX = "com.misys.portal.product.common.StructuredAddress";

	public static final String CLASS_TEMPLATE_STRUCTURED_ADDRESS = "com.misys.portal.product.common.TemplateStructuredAddress";
	public static final String CLASS_PRODUCT_PAYMENT_TENOR_TNX = "com.misys.portal.product.common.PaymentTenor";

	public static final String CLASS_TEMPLATE_PAYMENT_TENOR = "com.misys.portal.product.common.TemplatePaymentTenor";
	// Alert Template Class Files
	public static final String CLASS_ALERT_TEMPLATE = "com.misys.portal.alert.common.AlertTemplate";

	public static final String CLASS_ALERT_TEMPLATE_DETAILS = "com.misys.portal.alert.common.AlertTemplateDetails";

	public static final String CLASS_COMPANY_ALERT_TEMPLATE = "com.misys.portal.alert.common.CompanyAlertTemplate";

	public static final String CLASS_COMPANY_ALERT = "com.misys.portal.alert.common.CompanyAlert";

	public static final String CLASS_COMPANY_ALERT_KEY_VALUE = "com.misys.portal.alert.common.CompanyAlertKeyValue";
	public static final String AUDIT_SENDER = "auditSender";
	public static final String BANK_NAME = "BANK_NAME";
	public static final String SEQUENCE_ACCOUNT_GROUP_ID = "GTP_USER_GROUP_SEQ";

	public static final String TABLE_GTP_USER_GROUP = "GTP_USER_GROUP";

	public static final String SEQUENCE_ACCOUNT_GROUP_MAPPING_ID = "GTP_USER_GROUP_MAPPING_SEQ";

	public static final String TABLE_GTP_USER_GROUP_MAPPING = "GTP_USER_GROUP_MAPPING";

	public static final String GTP_BORROWERLIMIT_SEQ = "GTP_BORROWERLIMIT_SEQ";

	public static final String TABLE_GTP_AUTOSAVE = "GTP_AUTOSAVE";

	public static final String TABLE_GTP_UPLOAD_TEMPLATE_TNX = "GTP_UPLOAD_TEMPLATE_TNX";

	public static final String TABLE_GTP_MASTER_UPLOAD_TEMPLATE = "GTP_MASTER_UPLOAD_TEMPLATE";

	public static final String GTP_REPRICINGFREQUENCY_SEQ = "GTP_REPRICINGFREQUENCY_SEQ";

	public static final String CSV_CONTENT_TYPE = "text/csv";

	public static final String CSV_CONTENT_TYPE_FIREFOX = "application/vnd.ms-excel";

	public static final String INTERNAL_SESSION_ID = "INTERNAL_SESSION_ID";

	public static final String EMAIL_MASKING_FIELD = "emaildata";

	public static final String PII_MASKING_FIELD = "piidata";

	public static final String SCHEDULE_TYPE_FLEX = "FLEX";

	public static final String ACTION_REQ_CODE = "action_req_code";
	public static final String BULK_TNX_ID = "bulk_tnx_id";
	public static final String DELETE_BENEFICIARY_MASTER = "OpenDeleteCustomerBeneficiaryMasterBSFMC";
	public static final String SAVE_CUSTOMER_BENEFICIARY_NEW_MC = "OpenSaveNewCustomerBeneficiaryMasterBSFMC";

	public static final String FCM_APPROVAL_BENEFICIARY = "FcmApprovalBeneficiary";
	public static final String CREATEREPORTINGFORRU = "CreateReportingForRU";

	public static final String SUBMITCOREREPORTINGRU = "SubmitCoreReportingRU";

	public static final String SAVECOREREPORTINGRU = "SaveCoreReportingRU";
	public static final String BK_LOAN_FEE_PAYMENT = "BK_LOAN_FEE_PAYMENT";
	public static final String MODULE_LOAN_DEALS = "MODULE_LOAN_DEALS";

	public static final String MODULE_REGIONAL_ACCOUNT_VIEW = "MODULE_REGIONAL_ACCOUNT_VIEW";

	public static final String MODULE_REGIONAL_ACCOUNT_VIEW_URL = EngineContext.getContextPath()
			+ EngineContext.getServletPath() + "/screen/AccountBalanceScreen?operation=OPERATION_REGIONALACCTVIEW";

	public static final String MODULE_FEE_PAYMENT = "MODULE_FEE_PAYMENT";

	public static final String LOAN_DEALS = "loanDeals";

	public static final String ACC_SUMMARY = "accSummary";

	public static final String LOAN = "loan";
	public static final String FILTER_FOR_CASH_FT = " SUB_PRODUCT_CODE NOT IN ('PICO','PIDD') ";

	public static final String CODE_FIELD_SPLIT_STATUS = "01";
	public static final String UNIQUE_USER_SESSION_NAME = "UniqueUserSessionService";

	public static final String SSO_TOKEN_AUTHENTICATION_SERVICE = "SSOTokenAuthenticationService";
	public static final String LDAP_SERVICE = "LDAPService";
	public static final String BG_VARIATION_TYPE = "type";
	public static final String BG_VARIATION_OPERATION = "operation";
	public static final String BG_VARIATION_FIRST_DATE = "first_date";
	public static final String BG_VARIATION_ADVISE = "advise_reduction_days";
	public static final String BG_VARIATION_ADVISE_FLAG = "advise_flag";
	public static final String BG_VARIATION_FREQUENCY = "frequency";
	public static final String BG_VARIATION_PERIOD = "period";
	public static final String BG_VARIATION_NB_DAYS = "maximum_nb_days";
	public static final String BG_VARIATION_DAY_IN_MONTH = "day_in_month";
	public static final String BG_VARIATION_PCT = "percentage";
	public static final String BG_VARIATION_CCY = "cur_code";
	public static final String BG_VARIATION_AMT = "amount";
	public static final String CU_VARIATION_TYPE = "type";
	public static final String CU_VARIATION_OPERATION = "operation";
	public static final String CU_VARIATION_FIRST_DATE = "first_date";
	public static final String CU_VARIATION_ADVISE = "advise_reduction_days";
	public static final String CU_VARIATION_ADVISE_FLAG = "advise_flag";
	public static final String CU_VARIATION_FREQUENCY = "frequency";
	public static final String CU_VARIATION_PERIOD = "period";
	public static final String CU_VARIATION_NB_DAYS = "maximum_nb_days";
	public static final String CU_VARIATION_DAY_IN_MONTH = "day_in_month";
	public static final String CU_VARIATION_PCT = "percentage";
	public static final String CU_VARIATION_CCY = "cur_code";
	public static final String CU_VARIATION_AMT = "amount";
	public static final String USER_ID_COUNT = "count(user_id)";

	public static final String GROUPID = "group_id";
	public static final String CREATE_GROUPS = "CreateGroups";
	public static final String EDIT_ACCOUNT_GROUPS = "ModifyAccountGroups";
	public static final String DELETE_GROUP = "DeleteGroup";

	public static final String LOAN_EXIST_FLAG = "LoanExistFlag";

	public static final String CASH_MANAGEMENT_SERVICE = "01";

	public static final String IS_RETRY_STATIC_DATA_FILE = "isRetryCandidate";

	public static final String STATIC_DATA_FILE_PRODUCT_TYPE = "productType";

	public static final String STATIC_DATA_FILE = "StaticDataFile";

	public static final String RETRY_KEY_1 = "KEY_1";

	public static final String RETRY_KEY_2 = "KEY_2";

	public static final String RETRY_KEY_5 = "KEY_5";

	public static final String YES = "y";

	public static final String CLASS_FACILITY_LN_COMMON = "com.misys.portal.product.ln.common.Facility";

	public static final String CLASS_RISKTYPE_LN_COMMON = "com.misys.portal.product.ln.common.RiskType";

	public static final String CLASS_PRICING_OPTION_LN_COMMON = "com.misys.portal.product.ln.common.PricingOption";

	public static final String CLASS_REPRICING_FREQUENCY_LN_COMMON = "com.misys.portal.product.ln.common.RepricingFrequency";

	public static final String CLASS_LOANFACILITY_FILE = "com.misys.portal.product.ln.common.LoanFacilityFile";

	public static final String DASHBOARD_TYPE = "dashboardType";

	public static final String DASHBOARD_TYPE_GLOBAL = "GLOBAL";

	public static final String PRODUCT_LISTING = "productListing";

	public static final String CLASS_CURRENCY_LN_COMMON = "com.misys.portal.product.ln.common.Currency";

	public static final String CLASS_BORROWER_LN_COMMON = "com.misys.portal.product.ln.common.Borrower";

	public static final String CLASS_REMITTANCE_LN_COMMON = "com.misys.portal.product.ln.common.RemittanceInstruction";

	public static final String CLASS_BORROWER_LIMITS_LN_COMMON = "com.misys.portal.product.ln.common.BorrowerLimit";

	public static final String NO_REAUTH = "NO_REAUTH";

	public static final String GTP_EXT_LOGOUT_ACTION = "GTPExtendedLogoutUser";

	// To move to FCMConstants
	public static final String PAYMENTS_FROM_DATE = "fromDate";

	public static final String PAYMENTS_TO_DATE = "toDate";

	public static final String SELECTED_DATE = "selectedDateParam";

	public static final String FCM_AUDIT_IDENTIFIER = "auditIdentifier";

	public static final String FCM_AUDIT_CONTEXT = "auditContext";

	public static final String CLASS_PURCHASE_LINE_ITEM = "com.misys.portal.product.common.PurchaseLineItem";

	public static final String ASYNC_DOWNLOAD_STATEMENT_SKIP_PAGINATION = "true";

	public static final String TRADE_TF_CUSTOMER_DRAFT_LIST = "/trade/listdef/customer/TF/customerDraftTFList";

	public static final String SQL_INPUT_SRC_LIST_NUMBER_OF_ROWS_KEY_FLAG = "list.numberOfRows";

	public static final String VERIFY_TOKEN = "verifyToken";

	public static final String ALERT_PRODUCTCODE = "AL";

	public static final String ALERT_TEMPLATE = "SY_ALERT_TEMPLATE";

	public static final String GENERIC_SYSTEM_FEATURE_METHOD = "submitGenericSystemFeature";

	public static final String TEMPLATE_ALERT_ID = "template_alert_id";

	public static final String CAMELCASED_ALERT_TEMPLATE_ID = "alertTemplateId";

	public static final String GENERIC_SYSTEM_FEATURE_DETAILS_METHOD = "getSystemFeatureDetails";

	public static final String FETCH_ALL_CALENDAR_DATED_TYPE_METHOD = "getCalendarDatesData";

	public static final String AVAILABLE_PRODUCTS_LIST_DATA = "getAvailableProductsList";

	public static final String COMPANY_ALERT_ID = "company_alert_id";

	public static final String EMAIL_DATA_LOCAL_ALERT = "emailDataLocalAlert";
	// MAIL_DESTINATION_BANK, MAIL_DESTINATION_CUSTOMER,
	// MAIL_DESTINATION_CUSTOMER_COUNTERPARTY are dojo EMAIL_DATA_LOCAL_ALERT types
	public static final String MAIL_DESTINATION_BANK = "01";

	public static final String MAIL_DESTINATION_CUSTOMER = "00";

	public static final String MAIL_DESTINATION_CUSTOMER_COUNTERPARTY = "02";

	public static final String CLASS_PRODUCT_UT_TNX = "com.misys.portal.product.ut.common.UploadTemplate";

	public static final String CLASS_PRODUCT_UT_MASTER = "com.misys.portal.product.common.MasterUploadTemplate";

	public static final String TABLE_MASTER_UPLOAD_TEMPLATE = "GTP_MASTER_UPLOAD_TEMPLATE";

	public static final String DEFAULT_LANGUAGE = "defaultLanguage";

	public static final String FT_DOM_DYNAMIC_FORM_SERVICE = "FTDOMDynamicFormService";

	public static final String FT_BILLP_DYNAMIC_FORM_SERVICE = "FTBILLPDynamicFormService";

	public static final String FT_BILLS_DYNAMIC_FORM_SERVICE = "FTBILLSDynamicFormService";

	public static final String TABLE_GTP_MULTI_LDAP_CONFIG = "GTP_MULTI_LDAP_CONFIG";

	//public static final List CSF_SCREEN_PRODUCTS = Arrays.asList(new String[] { "BM", "BU" });
	public static final List CSF_SCREEN_PRODUCTS = Arrays.asList(new String[] {"BM", "BU", "EX", "EU"});
	public static String[] PRODUCT_CODE_WITH_SAVE_PERMISSION;

	public static final String SAVE_PERMISSION_CHECK = "_save";

	/**
	 * This value is used to represent the line items in audit. This tag will
	 * scanned in Audiportlet and render different sections in Audit Dialogue.
	 */
	public static final String AUDIT_LINE_ITEMS = "line-items";

	// ADD BY QAMAR For BulkUpload Template
	// Common Fields for Bulk Upload
	public static final String UPLOAD_TYPE = "bulk.sub_product_code";
	public static final String BK_APPLICANT_ACT_NO = "bulk.applicant_act_no";
	public static final String BK_APPLICANT_ACT_CUR_CODE = "bulk.bk_cur_code";
	public static final String TXN_VALUE_DATE = "bulk.value_date";
	public static final String BULK_CUSTOMER_REFERENCE = "bulk.cust_ref_id";
	public static final String TRANSACTION_AMOUNT = "fundTransfer.tnx_amt";
//	public static final String NARRATIVE = "narrative_additional_instructions.text";

	// Payment Template Fields
	public static final String BENEFICIARY_ACCOUNT_NUMBER = "listOfCounterparties.counterparty_act_no";
	public static final String FT_CUSTOMER_REFERENCE = "fundTransfer.cust_ref_id";
	public static final String BENEFICIARY_REFERENCE = "listOfCounterparties.counterparty_reference";
	public static final String BENEFICIARY_BANK_CODE = "listOfCounterparties.cpty_bank_code";
	public static final String TRANSFER_PURPOSE = "fundTransfer.transfer_purpose";
	public static final String FT_PAYMENT_DETAIL = "fundTransfer.objectData.fieldsCollector.payment_details_ft";
	public static final String FT_NOTIFY_BENEF = "fundTransfer.objectData.fieldsCollector.notify_beneficiary_email";

	// MT103 Fields
//	public static final String MT103_COUNTERPARTY_ACTISO_CODE = "listOfCounterparties.counterparty_actiso_code";
	public static final String MT103_CHARGE_OPTION = "fundTransfer.objectData.fieldsCollector.charge_option";
	public static final String MT103_BENEFICIARY_REFERENCE = "fundTransfer.objectData.fieldsCollector.payment_details_to_beneficiary";
//	public static final String MT103_REMITTANCE_CODE = "fundTransfer.objectData.fieldsCollector.remittance_code";

	public static final String MT103_CLEARING_SYSTEM = "fundTransfer.objectData.fieldsCollector.clearing_system";
	public static final String MT103_SY_IBAN_NO_MT202 = "fundTransfer.objectData.fieldsCollector.sy_iban_no_mt202";
	public static final String MT103_CPTY_BANK_SWIFT_BIC_CODE = "listOfCounterparties.cpty_bank_swift_bic_code";
	public static final String MT103_CPTY_BANK_NAME = "listOfCounterparties.cpty_bank_name";
	public static final String MT103_CPTY_BANK_ADDRESS_LINE_1 = "listOfCounterparties.cpty_bank_address_line_1";
	public static final String MT103_CPTY_BANK_ADDRESS_LINE_2 = "listOfCounterparties.cpty_bank_address_line_2";
	public static final String MT103_CPTY_BANK_DOM = "listOfCounterparties.cpty_bank_dom";
	public static final String MT103_CPTY_BANK_COUNTRY = "listOfCounterparties.cpty_bank_country";
	public static final String MT103_BRANCH_ADDRESS_FLAG = "fundTransfer.objectData.fieldsCollector.branch_address_flag";
	public static final String MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_1 = "listOfCounterparties.cpty_bank_branch_address_line_1";
	public static final String MT103_BENEFICIARY_BANK_BRANCH_ADDRESS_LINE_2 = "listOfCounterparties.cpty_bank_branch_address_line_2";
	public static final String MT103_BENEFICIARY_BANK_BRANCH_DOM = "listOfCounterparties.cpty_bank_branch_dom";
	public static final String MT103_BENEFICIARY_BANK_CLEARING_CODE = "fundTransfer.objectData.fieldsCollector.beneficiary_bank_clearing_code";
	public static final String MT103_BENEFICIARY_BANK_CLEARING_CODE_DESC = "fundTransfer.objectData.fieldsCollector.beneficiary_bank_clearing_code_desc";
	public static final String MT103_INTERMEDIARY_BANK_SWIFT_BIC_CODE = "fundTransfer.objectData.fieldsCollector.intermediary_bank_swift_bic_code";
	public static final String MT103_INTERMEDIARY_BANK_NAME = "fundTransfer.objectData.fieldsCollector.intermediary_bank_name";
	public static final String MT103_INTERMEDIARY_BANK_ADDRESS_LINE_1 = "fundTransfer.objectData.fieldsCollector.intermediary_bank_address_line_1";
	public static final String MT103_INTERMEDIARY_BANK_ADDRESS_LINE_2 = "fundTransfer.objectData.fieldsCollector.intermediary_bank_address_line_2";
	public static final String MT103_INTERMEDIARY_BANK_DOM = "fundTransfer.objectData.fieldsCollector.intermediary_bank_dom";
	public static final String MT103_INTERMEDIARY_BANK_COUNTRY = "fundTransfer.objectData.fieldsCollector.intermediary_bank_country";
	public static final String MT103_INTERMEDIARY_BANK_CLEARING_CODE = "fundTransfer.objectData.fieldsCollector.intermediary_bank_clearing_code";
	public static final String MT103_INTERMEDIARY_BANK_CLEARING_CODE_DESC = "fundTransfer.objectData.fieldsCollector.intermediary_bank_clearing_code_desc";

	// Cashier Order / Demand Draft / MT103 Common Fields for Bulk Upload Template
	public static final String COUNTERPARTY_NAME = "listOfCounterparties.counterparty_name";
	public static final String COUNTERPARTY_ADDRESS_LINE_1 = "listOfCounterparties.counterparty_address_line_1";
	public static final String COUNTERPARTY_ADDRESS_LINE_2 = "listOfCounterparties.counterparty_address_line_2";
	public static final String COUNTERPARTY_COUNTRY = "listOfCounterparties.counterparty_country";
	public static final String COUNTERPARTY_DOM = "listOfCounterparties.counterparty_dom";

	// Cashier Order / Demand Draft Common Fields for Bulk Upload Template
	public static final String ADV_SEND_MODE = "fundTransfer.adv_send_mode";
	public static final String BENEFICIARY_ADDRESS_LINE_4 = "fundTransfer.objectData.fieldsCollector.beneficiary_address_line_4";
	public static final String BENEFICIARY_NAME_2 = "fundTransfer.objectData.fieldsCollector.beneficiary_name_2";
	public static final String BENEFICIARY_NAME_3 = "fundTransfer.objectData.fieldsCollector.beneficiary_name_3";
	public static final String BENEFICIARY_POSTAL_CODE = "fundTransfer.objectData.fieldsCollector.beneficiary_postal_code";
	public static final String COLLECTING_BANK_CODE = "fundTransfer.objectData.fieldsCollector.collecting_bank_code";
	public static final String COLLECTING_BRANCH_CODE = "fundTransfer.objectData.fieldsCollector.collecting_branch_code";
	public static final String COLLECTORS_ID = "fundTransfer.objectData.fieldsCollector.collectors_id";
	public static final String COLLECTORS_NAME = "fundTransfer.objectData.fieldsCollector.collectors_name";

	// Demand Draft Fields for Bulk Upload Template
	public static final String DRAWN_ON_COUNTRY = "fundTransfer.objectData.fieldsCollector.drawn_on_country";

	// BULK UPLOAD TEMPLATE END

	public static final String PARAMETER_ID_RESOURCE_KEY = "P131";

	// CSS Theme
	public static final String PARAMETER_ID_CSS_THEME = "P240";

	// PMSL template
	public static final String PARAMETER_ID_CUSTOMER_PSML_TEMPLATE = "P241";

	// Velocity Templates (top & bottom)
	public static final String PARAMETER_ID_NAVIGATION_TEMPLATE_VELOCITY = "P242";

	/**
	 * Retrieve technical resource value for provided key
	 *
	 * @param key
	 * @return
	 */
	private static String getResourceFromDB(String key) {
		String result = null;
		// case of screen name

		// look at the cache

		if (dbCache.containsKey(key)) {
			if (!"notfound".equals(dbCache.get(key))) {
				result = dbCache.get(key);
			}

		} else {

			// else into DB
			ParameterKey keys = new ParameterKey();
			keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			keys.setCompany_id(ParameterKey.KEY_WILDCARD);
			keys.setParm_id(Parameters.RESOURCE_KEY);
			keys.addKey(ParameterKey.PARAMETER_KEY_1, key);

			List<ParameterData> paramSet;
			try {
				paramSet = ParameterData.retrieveAllParameterSet(keys);

				if (paramSet.size() == 1) {
					result = paramSet.get(0).getData(ParameterData.PARAMETER_DATA_1);
					dbCache.put(key, result);

				} else {
					dbCache.put(key, "notfound");
					// result is null
				}
			} catch (Exception ee) {
				if (LOG.isDebugEnabled()) {
					LOG.debug("Exception in getBindingCodeResource method in BindingCodesResourcesProvider", ee);
				}
			}
		}
		return result;
	}

	/**
	 * Get a technical resource. <br>
	 * <b>Don't use this method unless your key is dynamic. </b>
	 *
	 * @param key the key
	 * @return a constant.
	 */
	public static String getTechnicalResource(final String key) {

		String resourceKey = getResourceFromDB(key);
		if (resourceKey != null) {

			return resourceKey;

		}

		try {
			final Field field = TechnicalResourceProvider.class.getDeclaredField(key);
			if (field.getType().equals(String.class)) {
				return (String) field.get(null);
			}
		} catch (final Exception e) {
			try {
				final Field field = CIBTechnicalResourceProvider.class.getDeclaredField(key);
				if (field.getType().equals(String.class)) {
					return (String) field.get(null);
				}
			} catch (final Exception ex) {
				if (LOG.isDebugEnabled()) {
					LOG.debug("Key not found: " + key, ex);
				}
			}

			if (LOG.isDebugEnabled()) {
				LOG.debug("Key not found: " + key, e);
			}
		}
		return null;
	}

	/**
	 * Must return a unique identifier
	 *
	 * @return The domain name
	 */
	public String getDomain() {
		return "technical";
	}

	/**
	 * Provides way to initialize its domain, the <tt>ResourceManager</tt> call this
	 * method when the domain is added
	 */
	public void initialize() {
		// Nothing to do.
	}
}
