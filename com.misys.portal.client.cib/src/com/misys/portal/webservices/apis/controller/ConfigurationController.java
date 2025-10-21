package com.misys.portal.webservices.apis.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.configuration.Configuration;
import org.apache.commons.lang.StringUtils;
import org.apache.turbine.Turbine;
import org.apache.turbine.om.security.User;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.finastra.openapi.exception.ValidationFieldException;
import com.finastra.openapi.model.validation.ValidationFailure;
import com.misys.portal.common.localization.db.DatabaseResourceBundle;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.CodeData;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.PatternCompileUtils;
import com.misys.portal.common.tools.RestAPIUtils;
import com.misys.portal.common.tools.UXUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.webservices.apis.aop.Cached;
import com.misys.portal.webservices.apis.exception.RestExceptionBuilder;
import com.misys.portal.webservices.apis.services.AppendJSONResponse;
import com.misys.portal.webservices.apis.services.GetUserDetails;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

import io.swagger.annotations.Api;

@Api(value = "", description = "This service will provide the portal configuration details")
@Controller
public class ConfigurationController
{

	@Autowired
	AppendJSONResponse appendJSONResponse;

	@Autowired
	GetUserDetails userDetails;

	@Autowired
	RestExceptionBuilder restExceptionBuilder;

    @Autowired
	OpenApiRunData openAPIRunData;

	private static final Logger LOG = LoggerFactory.getLogger(ConfigurationController.class);

	private static List<String> publicConfigWhitelistKeys = new ArrayList<>(
			Arrays.asList(JetspeedResources.getStringAsArray(JetspeedResources.PUBLIC_WHITELIST_CONFIGKEYS)));

	private static List<String> secureConfigCustomerWhiteListKeys = new ArrayList<>(
			Arrays.asList(JetspeedResources.getStringAsArray(JetspeedResources.SECURE_CUSTOMER_WHITELIST_CONFIGKEYS)));
	
	private static List<String> secureConfigBeneWhiteListKeys = new ArrayList<>(
			Arrays.asList(JetspeedResources.getStringAsArray(JetspeedResources.SECURE_BENE_WHITELIST_CONFIGKEYS)));
	
	private static List<String> secureConfigPaymentsWhiteListKeys = new ArrayList<>(
			Arrays.asList(JetspeedResources.getStringAsArray(JetspeedResources.SECURE_PAYMENTS_WHITELIST_CONFIGKEYS)));

	private static final String PRODUCTION_MODE = "PROD";

	private static final String SUBDOMAIN_BANK_NAME="subdomianbankname";

	private static final String SUBDOMAIN_TRADE_MESSAGE_LOGIN="sudomaintradeMessagelogin";

	private static final String SUBDOMAIN_HOME_URL="subdomainhomeurls";

	private static final String SUBDOMAIN_LOGIN_PAGE_SUPPORT_URL="subdomainloginPageSupportUs";

	private static final String SUBDOMAIN_THEME_NAME="subdomianthemename";

	private static final String SUBDOMAIN_LOGIN_ALLOWED="subdomainloginallowed";

	private static final String SUBDOMAIN_LOGIN_IMAGE_NAME_HEADER="subdomainloginimagenameheader";

	private static final String DEFAULT_BANK="demobank";

	private static final String SUBDOMAIN_ABOUTUS_URL="subdomainaboutusurl";

	private static final String SUBDOMAIN_PRI_POL_URL="subdomainpripolurl";

	private static final String SUBDOMAIN_TERMS_URL="subdomaintermsurl";

	private static final String SUBDOMAIN_COCKIE_URL="subdomaincockieurl";

	private static final String SUBDOMAIN_CONTACT_US_URL="subdomaincontactusurl";

	private static final String DOT=".";

	private static Map<String,DatabaseResourceBundle> languagesMap=null;

	private static Map<String,Map<String,ArrayList<CodeData>>> codeDataLanguageMap=null;
	
	private static final String CHOOSE_BANK_THEME = "chooseBankTheme";
	
	private static final String DATE_FORMAT = "DATE_FORMAT";
	
	private static final String TIMEZONE_DATE_TIME_FORMAT = "TIMEZONE_DATE_TIME_FORMAT";
	
	private static final String SHOW_DATE_PICKER = "showDatePickerInAddDocuments";
		
	private static final String EQUIVALENT_CURRENCY_LIST = "equivalentCurrencyList";
	
	private static final String MT700_MAX_FILE_LIMIT = "MT700FileUploadMaxLimit";
	
	private static final String MT701_MAX_FILE_LIMIT = "MT701FileUploadMaxLimit";
	
	private static final String MT700_ALLOWED_FILE_EXTENSIONS = "MT700AllowedFileExtensions";
	
	private static final String HIDE_PAB_COLUMN_FOR_PRODUCTS = "hidePABColumnForProducts";
	
	private static final String HIDE_SAVE_BUTTON_FOR_PRODUCTS = "hideSaveButtonForProducts";
	
	private static final String SSO_ENABLE = "ssoEnable";

	static {

		secureConfigCustomerWhiteListKeys.addAll(publicConfigWhitelistKeys);
		List<String> availableLanguages=DefaultResourceProvider.AVAILABLE_LANGUAGES;
			languagesMap=new HashMap<>();
			for(String lan:availableLanguages)
			{
				languagesMap.put(lan, new DatabaseResourceBundle(
					TechnicalResourceProvider.TABLE_LOCALIZATION, new Locale(lan)));
			}

		codeDataLanguageMap=new HashMap<>();
		for(String lan: availableLanguages) {
			codeDataLanguageMap.put(lan, CodeData.fetchListLanguage(lan,null));
		}

	}

	@Cached
	@GetMapping(value = "/configuration",			produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String getConfiguration(HttpServletRequest request, HttpServletResponse response) throws Exception
	{
		LOG.debug("Enter getConfiguration method ");

		boolean isUserLoggedIn = RestAPIUtils.isUserLoggedInFromRequest(request);

		JSONObject resultJson = new JSONObject();
		Configuration turbineConfig = Turbine.getConfiguration();

		boolean bUserLoggedIn = RestAPIUtils.isUserLoggedInFromRequest(request);
		String debugMode = DefaultResourceProvider.DOJO_DEBUG_MODE;

		String subdomainame = "";
		String loginLogoFilePath = "";
		String loginImageFilePath = "";
		String dashboardBg="";
		String landingFooterBG="";
		String pdfImagePath="";
		String pdfWatermarkImagePath="";
		Map dateFormat = UXUtils.dateFormatMap(DATE_FORMAT); //Property to read from localization file to set same date across the application
		Map timezoneDateTimeFormat = UXUtils.dateFormatMap(TIMEZONE_DATE_TIME_FORMAT);
		if (PRODUCTION_MODE.equalsIgnoreCase(debugMode))
		{

			loginLogoFilePath = DefaultResourceProvider.SITE_HEADER_LOGO_KEY
					.replace(
							URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL,
								URLAliasesResourceProvider.JAVASCRIPT_SRC_URL);
			
			loginImageFilePath = DefaultResourceProvider.LOGIN_BACKGROUND_IMAGE_FILE_PATH
					.replace(
							URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL,
								URLAliasesResourceProvider.JAVASCRIPT_SRC_URL);
			

			dashboardBg=DefaultResourceProvider.DASHBOARD_BACKGROUND_IMAGE
					.replace(URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL,
							URLAliasesResourceProvider.JAVASCRIPT_SRC_URL);
			
			landingFooterBG=DefaultResourceProvider.LANDING_FOOTER_BACKGROUND
					.replace(URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL,
							URLAliasesResourceProvider.JAVASCRIPT_SRC_URL);
			
			pdfImagePath= DefaultResourceProvider.MINI_STATEMENT_IMAGE
					.replace(URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL,
							URLAliasesResourceProvider.JAVASCRIPT_SRC_URL);
		
			pdfWatermarkImagePath = DefaultResourceProvider.PDF_WATERMARK_IMAGE
					.replace(URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL,
							URLAliasesResourceProvider.JAVASCRIPT_SRC_URL);
			
		}
		else
		{
			
			loginLogoFilePath = DefaultResourceProvider.SITE_HEADER_LOGO_KEY;
			loginImageFilePath = DefaultResourceProvider.LOGIN_BACKGROUND_IMAGE_FILE_PATH;
			dashboardBg=DefaultResourceProvider.DASHBOARD_BACKGROUND_IMAGE;
			landingFooterBG=DefaultResourceProvider.LANDING_FOOTER_BACKGROUND;
			pdfImagePath= DefaultResourceProvider.MINI_STATEMENT_IMAGE;
			pdfWatermarkImagePath= DefaultResourceProvider.PDF_WATERMARK_IMAGE;

		}

		if (DefaultResourceProvider.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED)
		{
			GTPUser user=null;
			String bankAbbvaName=null;
			String userCompType=null;
			if(isUserLoggedIn)
			{
				user = ((GTPUser)request.getSession().getAttribute(User.SESSION_KEY));

				userCompType=user.getCompanyType();

				if (userCompType.equals(BusinessCodes.N010_CUSTOMER))
				{
					bankAbbvaName=user.getOwnerBankAbbvname();
				}
				else if (userCompType.equals(BusinessCodes.N010_BANK_GROUP) || userCompType.equals(BusinessCodes.N010_BANK))
				{
					bankAbbvaName=user.getCompany_abbv_name();
				}

			}

			subdomainame = PatternCompileUtils.getSubDomainName(request.getServerName());
			Map<String, String> paramdataMap = getSubdomainParameters(subdomainame,isUserLoggedIn,bankAbbvaName,userCompType);
			String themeName= paramdataMap.get(SUBDOMAIN_THEME_NAME);

			loginLogoFilePath = loginLogoFilePath.replace(DEFAULT_BANK,themeName);
			loginImageFilePath = loginImageFilePath.replace(DEFAULT_BANK,themeName);
			dashboardBg = dashboardBg.replace(DEFAULT_BANK, themeName);
			landingFooterBG=landingFooterBG.replace(DEFAULT_BANK,  themeName);
			pdfImagePath=pdfImagePath.replace(DEFAULT_BANK,  themeName);
			pdfWatermarkImagePath = pdfWatermarkImagePath.replace(DEFAULT_BANK,  themeName);
			resultJson.put(SUBDOMAIN_LOGIN_ALLOWED, true);
			resultJson.put(SUBDOMAIN_BANK_NAME, paramdataMap.get(SUBDOMAIN_BANK_NAME));
			resultJson.put(SUBDOMAIN_TRADE_MESSAGE_LOGIN, paramdataMap.get(SUBDOMAIN_TRADE_MESSAGE_LOGIN));
			resultJson.put(SUBDOMAIN_HOME_URL, paramdataMap.get(SUBDOMAIN_HOME_URL));
			resultJson.put(SUBDOMAIN_LOGIN_PAGE_SUPPORT_URL, paramdataMap.get(SUBDOMAIN_LOGIN_PAGE_SUPPORT_URL));
			resultJson.put(SUBDOMAIN_LOGIN_IMAGE_NAME_HEADER, paramdataMap.get(SUBDOMAIN_LOGIN_IMAGE_NAME_HEADER));
			resultJson.put(SUBDOMAIN_ABOUTUS_URL, paramdataMap.get(SUBDOMAIN_ABOUTUS_URL));
			resultJson.put(SUBDOMAIN_PRI_POL_URL, paramdataMap.get(SUBDOMAIN_PRI_POL_URL));
			resultJson.put(SUBDOMAIN_TERMS_URL, paramdataMap.get(SUBDOMAIN_TERMS_URL));
			resultJson.put(SUBDOMAIN_COCKIE_URL, paramdataMap.get(SUBDOMAIN_COCKIE_URL));
			resultJson.put(SUBDOMAIN_CONTACT_US_URL, paramdataMap.get(SUBDOMAIN_CONTACT_US_URL));
			resultJson.put(SUBDOMAIN_CONTACT_US_URL, paramdataMap.get(SUBDOMAIN_CONTACT_US_URL));
			resultJson.put(CHOOSE_BANK_THEME, themeName);
			resultJson.put(SSO_ENABLE, turbineConfig.getString("sso.login.enable"));

		}
		else
		{

			resultJson.put(SUBDOMAIN_LOGIN_ALLOWED, false);

		}
		
		resultJson.put(MT700_MAX_FILE_LIMIT, DefaultResourceProvider.MT700_MAX_FILES_ALLOWED);
		resultJson.put(MT701_MAX_FILE_LIMIT, DefaultResourceProvider.MT701_MAX_FILES_ALLOWED);
		resultJson.put(MT700_ALLOWED_FILE_EXTENSIONS, DefaultResourceProvider.MT700_FILE_EXTENSIONS_ALLOWED);
		resultJson.put("displayLocalizationKeys", DefaultResourceProvider.LOCALIZATION_DISPLAY_KEYS);

		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "BulkUploadFileFormat",
				DefaultResourceProvider.BULK_UPLOAD_FILE_FORMAT_SERVICE,"services.BulkUploadFileFormatService.classname");

		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "BulkUploadFileExtensionsAllowed",
				DefaultResourceProvider.BULK_UPLOAD_FILE_EXTENSIONS_ALLOWED,JetspeedResources.BULK_UPLOAD_FILE_EXTENSIONS_ALLOWED);

		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "notifyBeneMaxEmailCount",
				DefaultResourceProvider.NOTIFY_BENE_EMAIL_MAXLIMIT,"notify.beneficiary.max.email.count");
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "sessionIdleTimeout",
	    		turbineConfig.getString("session.idle.timeout"), "session.idle.timeout");

		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "angularProducts",
	    		DefaultResourceProvider.ANGULAR_PRODUCTS, JetspeedResources.ANGULAR_PRODUCTS);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "invalidSessionLandingPages",
	    		DefaultResourceProvider.SESSION_INVALID_LANDING_PAGES, JetspeedResources.SESSION_INVALID_LANDING_PAGES);

		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "angularSubProducts",
	    		DefaultResourceProvider.ANGULAR_SUB_PRODUCTS, JetspeedResources.ANGULAR_SUB_PRODUCTS);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "angularCategories",
	    		DefaultResourceProvider.ANGULAR_CATEGORIES, JetspeedResources.ANGULAR_CATEGORIES);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ValidationCustomerReference",
	    		DefaultResourceProvider.VALIDATE_DUPLICATE_CUSTOMER_REFERENCE, JetspeedResources.VALIDATE_DUPLICATE_CUSTOMER_REFERENCE);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableUxAddOn",
				DefaultResourceProvider.ENABLE_UXADDON, JetspeedResources.ENABLE_UXADDON);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "productCardsRoutingEnable",
	    		DefaultResourceProvider.PRODUCT_CARDS_ROUTING_ENABLE, JetspeedResources.PRODUCT_CARDS_ROUTING_ENABLE);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "LOCALIZATION_DISPLAY_KEYS",
	    		DefaultResourceProvider.LOCALIZATION_DISPLAY_KEYS, JetspeedResources.LOCALIZATION_DISPLAY_KEYS);
		
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "useMidRate",
	    		DefaultResourceProvider.USE_MIDRATE_EXCHANGERATE, JetspeedResources.USE_MIDRATE_EXCHANGERATE);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "logoFilePath",
	    		loginLogoFilePath, "site.header.logo");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "documentAllowedSize",
	    		DefaultResourceProvider.COLLECTION_DOCUMENT_ALLOWED_SIZE,JetspeedResources.COLLECTION_DOCUMENT_ALLOWED_SIZE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "collectionDocumentMandatory",
	    		DefaultResourceProvider.COLLECTION_DOCUMENT_MANDATORY,JetspeedResources.COLLECTION_DOCUMENT_MANDATORY);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "landingContainer1Url",
	    		turbineConfig.getString("landingpage.mediaurl.first"), "landingpage.mediaurl.first");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "landingContainer2Url",
	    		turbineConfig.getString("landingpage.mediaurl.second"), "landingpage.mediaurl.second");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "loginImageFilePath",
	    		loginImageFilePath, "login.backgroundimage.file.path");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "starRatingSize",
	    		DefaultResourceProvider.STAR_RATING_SIZE, JetspeedResources.STAR_RATING_SIZE);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableLogoutRating",
	    		DefaultResourceProvider.ENABLE_LOGOUT_RATING_FEATURE, JetspeedResources.ENABLE_LOGOUT_RATING_FEATURE);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "feedbackCharLength",
	    		DefaultResourceProvider.FEEDBACK_CHAR_LENGTH, JetspeedResources.FEEDBACK_CHAR_LENGTH);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "homeUrl",
	    		DefaultResourceProvider.HOME_URL, JetspeedResources.HOME_URL);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "currencyDecimalplacesThree",
	    		DefaultResourceProvider.CURRENCY_DECIMALPLACES_THREE, JetspeedResources.CURRENCY_DECIMALPLACES_THREE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "currencyDecimalplacesZero",
	    		DefaultResourceProvider.CURRENCY_DECIMALPLACES_ZERO, JetspeedResources.CURRENCY_DECIMALPLACES_ZERO);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "globalDashboardUrl",
	    		DefaultResourceProvider.GLOBAL_DASHBOARD_URL,"global.dashboard.url");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "hideGlobalDashboard",
	    		DefaultResourceProvider.HIDE_GLOBAL_DASHBOARD, "hide.global.dashboard");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showLandingPage",
	    		DefaultResourceProvider.LANDING_PAGE_ENABLE, "show.landing.page");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showTenorDescTextArea",
	    		DefaultResourceProvider.TENOR_DESCRIPTION_TEXT_AREA_ENABLED, "show.DA.tenor.description.text.area");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "passwordMinLength" ,
	    		DefaultResourceProvider.PASSWORD_MIMIMUM_LENGTH, "services.GTPSecurityService.secure.passwords.minlength");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "passwordMaxLength" ,
	    		DefaultResourceProvider.PASSWORD_MAXIMUM_LENGTH, "services.GTPSecurityService.secure.passwords.maxlength");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "loginPageSupportUs",
	    		turbineConfig.getString("login.page.supportUs"),"login.page.supportUs");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "landingFooterBG",
	    		landingFooterBG,"landing.footer.BG");
	   
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "dashboardBG",
	    		dashboardBg,"dashboard.backgroundimage");
	  
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "aboutUs",
	    		turbineConfig.getString("footer.aboutUs"),"footer.aboutUs");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "minUserAccounts",
	    		turbineConfig.getString("min.user.accounts"),"min.user.accounts");
	   
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "maxNumberOfGroups",
	    		turbineConfig.getString("maxValue.account.group"),"maxValue.account.group");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "privacyPolicy",
	    		turbineConfig.getString("footer.privacy.policy"),"footer.privacy.policy");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "demandIndicator",
	    		DefaultResourceProvider.DEMAND_INDICATOR_UNDERTAKING_ISSUED,JetspeedResources.DEMAND_INDICATOR_UNDERTAKING_ISSUED);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isSplitChargeEnabled",DefaultResourceProvider.CHARGE_SPLITTING_LC,JetspeedResources.CHARGE_SPLITTING_LC);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "nameTradeLength",DefaultResourceProvider.NAME_TRADE_LENGTH,JetspeedResources.NAME_TRADE_LENGTH);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "address1TradeLength",DefaultResourceProvider.ADDRESS1_TRADE_LENGTH,JetspeedResources.ADDRESS1_TRADE_LENGTH);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "address2TradeLength",DefaultResourceProvider.ADDRESS2_TRADE_LENGTH,JetspeedResources.ADDRESS2_TRADE_LENGTH);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "domTradeLength",DefaultResourceProvider.DOM_TRADE_LENGTH,JetspeedResources.DOM_TRADE_LENGTH);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "attachmentTitleRegex",DefaultResourceProvider.ATTACHMENT_SECTION_FILE_DETAILS_TITLE_REGEX,JetspeedResources.ATTACHMENT_SECTION_FILE_DETAILS_TITLE_REGEX);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "address4TradeLength",DefaultResourceProvider.ADDRESS4_TRADE_LENGTH,JetspeedResources.ADDRESS4_TRADE_LENGTH);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "termsConditions",
	    		turbineConfig.getString("footer.terms.conditions"),"footer.terms.conditions");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "cookiePolicy",
	    		turbineConfig.getString("footer.cookie.policy"),"footer.cookie.policy");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "contactUs",
	    		turbineConfig.getString("footer.contactUs"),"footer.contactUs");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "selectedLayout",
	    		turbineConfig.getList("layout.option"),"layout.option");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "dhlTrackingURL",
	    		turbineConfig.getString("dhl.awb.tracking.url"),"dhl.awb.tracking.url");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "BeneficiaryAddressRegex" ,
	    		turbineConfig.getString("beneficiary.address.regex"),"beneficiary.address.regex");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "BeneficiaryNameRegex" ,
	    		turbineConfig.getString("beneficiary.name.regex"),"beneficiary.name.regex");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "BeneficiaryNameLength" ,
	    		turbineConfig.getString("beneficiary.name.length"),"beneficiary.name.length");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "swiftZChar",
	    		DefaultResourceProvider.getResource("SWIFT_VALIDATION_REGEX_ZCHAR"),"SWIFT_VALIDATION_REGEX_ZCHAR");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "BeneficiaryAbbvNameRegex",
	    		turbineConfig.getString("bank.abbvname.validation.regex"),"bank.abbvname.validation.regex");	    		
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "customerReferenceIdRegex",
	    		DefaultResourceProvider.GENERIC_PRODUCT_FIELD_WHITELIST_REGEX_LIST,JetspeedResources.GENERIC_PRODUCT_FIELD_WHITELIST_REGEX_LIST);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "genericDescRegex",
	    		DefaultResourceProvider.GENERIC_DESCRIPTION_WHITELIST_REGEX_LIST,JetspeedResources.GENERIC_DESCRIPTION_WHITELIST_REGEX_LIST);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "swiftXChar",
	    		DefaultResourceProvider.getResource("SWIFT_VALIDATION_REGEX"),"SWIFT_VALIDATION_REGEX");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "LEIValidationRegex",
	    		DefaultResourceProvider.getResource("LEI_VALIDATION_REGEX"),"LEI_VALIDATION_REGEX");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "weekStartDay",
	    		DefaultResourceProvider.getResource("CALENDAREVENTS_WEEK_START_DAY"),"CALENDAREVENTS_WEEK_START_DAY");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "descOfGoodsMandatory",
	    		turbineConfig.getBoolean("stand.by.lc.desc.of.goods.mandatory"),"stand.by.lc.desc.of.goods.mandatory");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "placementAccountEnabled",
	    		turbineConfig.getBoolean("td.placementaccount.enabled"),"td.placementaccount.enabled");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "docReqMandatory",
	    		turbineConfig.getBoolean("stand.by.lc.documents.required.mandatory"),"stand.by.lc.documents.required.mandatory");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "swiftExtendedNarrativeEnable",
	    		turbineConfig.getBoolean("swift.extended.narrative.enable"),"swift.extended.narrative.enable");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showOneIssuingBankType",
	    		turbineConfig.getBoolean("show.one.issuingBankType"),"show.one.issuingBankType");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "narrativeLinebreakEnable",
	    		DefaultResourceProvider.NARRATIVE_LINEBREAK_ENABLE,"narrative.linebreak.enable");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "charactercountNarrativeIncludingNewLine",
	    		DefaultResourceProvider.CHARACTERCOUNT_NARRATIVE_INCLUDING_NEWLINE,"charactercount.narrative.including.newline");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "paymentDraftsAtFreeText",
	    		DefaultResourceProvider.PAYMENTS_DRAFTSAT_FREETEXT,"payments.draftsat.freetext");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "swiftXCharacterSet",
	    		turbineConfig.getString("swift.validation.regex"),"swift.validation.regex");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "customerReferenceRegex",
	    		turbineConfig.getString("customer.reference.regex"),"customer.reference.regex");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "customerReferenceLength",
	    		turbineConfig.getString("customer.reference.length"),"customer.reference.length");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "customerReferenceTradeLength",
	    		turbineConfig.getString("customer.reference.trade.length"),"customer.reference.trade.length");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ContactPersonPhoneNumber",
	    		turbineConfig.getString("ec.bankdetails.contactperson.phonenumber"),"ec.bankdetails.contactperson.phonenumber");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ShipmentPeriodConfig",
	    		turbineConfig.getString("shipment.period.standard"),"shipment.period.standard");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "purchaseOrderReference",
	    		DefaultResourceProvider.PURCHASE_ORDER_REFERENCE_ENABLED,JetspeedResources.PURCHASE_ORDER_REFERENCE_ENABLED);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "purchaseOrderAssistanceEnable",
	    		DefaultResourceProvider.PURCHASE_ORDER_ASSISTANT,JetspeedResources.PURCHASE_ORDER_ASSISTANT);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "nonNumericCurrencyValidator",
	    		DefaultResourceProvider.NON_NUMERIC_CURRENCY_VALIDATOR,JetspeedResources.NON_NUMERIC_CURRENCY_VALIDATOR);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "customerReferenceTradeRegex",
	    		turbineConfig.getString("customer.reference.trade.validation.regex"),"customer.reference.trade.validation.regex");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "nonSwiftAddrLength",
	    		turbineConfig.getString("nonSwift.address.length"),"nonSwift.address.length");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "bigSwiftCode" ,
	    		turbineConfig.getString("swiftCode.regex"),"swiftCode.regex");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "counterpartyEmailRequired" ,
	    		DefaultResourceProvider.COUNTERPARTY_EMAIL_REQUIRED,JetspeedResources.COUNTERPARTY_EMAIL_REQUIRED);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "bankApprovalAndRejectionDays" ,
	    		DefaultResourceProvider.BANK_APPROVAL_AND_REJECTION_DAYS,JetspeedResources.BANK_APPROVAL_AND_REJECTION_DAYS);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "EventListPageOptions",
	    		DefaultResourceProvider.EVENT_LISITNG_PAGESIZEOPTIONS,JetspeedResources.EVENT_LISITNG_PAGESIZEOPTIONS);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "FileUploadMaxLimit",
	    		DefaultResourceProvider.FILE_UPLOAD_MAX_LIMIT,JetspeedResources.FILE_UPLOAD_MAX_LIMIT);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "FileUploadMaxSize",
	    		DefaultResourceProvider.FILE_UPLOAD_SIZE_PER_FILE_MAX_LIMIT.toString(),"FILE_UPLOAD_SIZE_PER_FILE_MAX_LIMIT");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "FileUploadRegex",
	    		DefaultResourceProvider.ATTACHMENT_SECTION_FILE_DETAILS_TITLE_REGEX,JetspeedResources.ATTACHMENT_SECTION_FILE_DETAILS_TITLE_REGEX);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "TradeIssuingBankNameOrAbbvName",
	    		DefaultResourceProvider.ISSUINGBANK_NAME_OR_ABBVNAME.toString(), JetspeedResources.ISSUINGBANK_NAME_OR_ABBVNAME);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableRecaptchaForLogin",
	    		DefaultResourceProvider.ENABLE_RECPATCHA_FOR_LOGIN, JetspeedResources.ENABLE_RECPATCHA_FOR_LOGIN);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableForgotPasswordRecaptcha", DefaultResourceProvider.ENABLE_FORGOTPASSWORD_RECAPTCHA, JetspeedResources.ENABLE_FORGOTPASSWORD_RECAPTCHA);

		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "docViewerMimeType",
	    		DefaultResourceProvider.DOC_VIEWER_MIME_TYPES, JetspeedResources.DOC_VIEWER_MIME_TYPES);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isBillReferenceEnabled",
	    		DefaultResourceProvider.BILL_REFERENCE_ENABLED, JetspeedResources.BILL_REFERENCE_ENABLED);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "phraseNameValidationRegex", 
	    		turbineConfig.getString("phrasename.validation.regex"),"phrasename.validation.regex");
	    
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showAvailableAmount",
				DefaultResourceProvider.AVAILABLE_AMOUNT_ENABLED,"display.available.amount");
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "customerReferenceMandatory",
				DefaultResourceProvider.CUSTOMER_REFERENCE_MANDATORY,"customer.reference.mandatory");
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isApplicableRulesMandatory",
	    		turbineConfig.getBoolean("applicablerules.mandatory"),"applicablerules.mandatory");	    
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "currencyDecimalplacesThree",
	    		DefaultResourceProvider.CURRENCY_DECIMALPLACES_THREE, JetspeedResources.CURRENCY_DECIMALPLACES_THREE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "currencyDecimalplacesZero",
	    		DefaultResourceProvider.CURRENCY_DECIMALPLACES_ZERO, JetspeedResources.CURRENCY_DECIMALPLACES_ZERO);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "nonNumericCurrencyValidator",
	    		DefaultResourceProvider.NON_NUMERIC_CURRENCY_VALIDATOR,JetspeedResources.NON_NUMERIC_CURRENCY_VALIDATOR);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isCashAttachmentVisible",
	    		DefaultResourceProvider.CASH_ATTACHMENT_SECTION,JetspeedResources.CASH_ATTACHMENT_SECTION);
	    
//	    Replacing below constants as compiler was not able to find it after extending the class. 
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "remittanceInstForRepayment",
	    		JetspeedResources.getString("remittance.instruction.section.required.for.repayment", "false"),"remittance.instruction.section.required.for.repayment");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "remittanceInstForQuickRepricing",
	    		JetspeedResources.getString("remittance.instruction.section.required.for.quick.repricing", "false"),"remittance.instruction.section.required.for.quick.repricing");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "remittanceInst",
	    		JetspeedResources.getString("remittance.instruction.section.required", ""),"remittance.instruction.section.required");

	    if (StringUtils.contains(DefaultResourceProvider.UPLOADSERVICE_EXTENSIONS_ALLOWED, "\"zip\"") && !DefaultResourceProvider.UPLOADSERVICE_ALLOW_ZIP) {
	    	String allowedExtensions = StringUtils.remove(DefaultResourceProvider.UPLOADSERVICE_EXTENSIONS_ALLOWED, ", \"zip\"");
	    	chkWhiteListAndAdd(resultJson, bUserLoggedIn, "validFileExtensions",
	    			allowedExtensions,JetspeedResources.UPLOADSERVICE_EXTENSIONS_ALLOWED);
	    } else {
	    	chkWhiteListAndAdd(resultJson, bUserLoggedIn, "validFileExtensions",
		    		DefaultResourceProvider.UPLOADSERVICE_EXTENSIONS_ALLOWED,JetspeedResources.UPLOADSERVICE_EXTENSIONS_ALLOWED);
	    }
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ministatementImageFilePath",
	    		turbineConfig.getString("ministatement.backgroundimage.file.path"),"ministatement.backgroundimage.file.path");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "Minimonth",
	    		turbineConfig.getString("ministatment.month.difference"),"ministatment.month.difference");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "MiniCount",
	    		turbineConfig.getString("ministatment.row.count"),"ministatment.row.count");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ministatementCreditImage",
	    		turbineConfig.getString("ministatment.credit.image"),"ministatment.credit.image");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ministatementDebitImage",
	    		turbineConfig.getString("ministatment.debit.image"),"ministatment.debit.image");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "bankAdressMiniStmt",
	    		turbineConfig.getString("bankadrrs.pdf.ministmt"),"bankadrrs.pdf.ministmt");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "pdfDateFormat",
	    		turbineConfig.getString("ministmt.PDFDateFormat"),"ministmt.PDFDateFormat");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "pdfImagePath",
	    		pdfImagePath,"ministmt.PDFImage");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "pdfWatermarkImagePath",
	    		pdfWatermarkImagePath,"pdf.watermark.path");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "namedminLength" ,
	    		turbineConfig.getString("named.minLength"),"named.minLength");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "namedmaxLength" ,
	    		turbineConfig.getString("named.maxLength"),"named.maxLength");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "minGroupAccounts",
	    		turbineConfig.getString("min.accounts.group.user"),"min.accounts.group.user");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "namedregex" ,
	    		turbineConfig.getString("named.regex"),"named.regex");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "blacklistSpecialcharRegex" ,
	    		turbineConfig.getString("blacklist.specialchar.regex"),"blacklist.specialchar.regex");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showStepper",
	    		turbineConfig.getString("enable.stepper"),"enable.stepper");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "deepLinkUrl",
	    		turbineConfig.getString("deep.link.url.params"),"deep.link.url.params");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableFccui",
	    		DefaultResourceProvider.ANGULAR_HOMEPAGE,JetspeedResources.ANGULAR_HOMEPAGE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableUxaddon",
	    		DefaultResourceProvider.ENABLE_UXADDON,JetspeedResources.ENABLE_UXADDON);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "displayInactiveAccounts",
	    		turbineConfig.getBoolean("customer.inactive.account.UserAccount.display"),"customer.inactive.account.UserAccount.display");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showLicenseSection",
	    		DefaultResourceProvider.SHOW_LICENSE_SECTION_TRADE_PRODUCT,"show.license.section.trade.products");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "forgotpasswordShow",
	    		DefaultResourceProvider.FORGOTPASSWORD_SHOW,"FORGOTPASSWORD_SHOW");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "captchaversion",
	    		DefaultResourceProvider.CAPTCHA_VERSION,JetspeedResources.CAPTCHA_VERSION);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "captchaprovider",
	    		DefaultResourceProvider.CAPTCHA_PROVIDER,JetspeedResources.CAPTCHA_PROVIDER);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "emailRegex",
	    		DefaultResourceProvider.EMAIL_FORMAT_REGEX,"EMAIL_FORMAT_REGEX");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "loginIdRegex",
	    		DefaultResourceProvider.LOGINID_VALIDATION_REGEX,"LOGINID_VALIDATION_REGEX");


	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "tradeGoodsDescFieldLength",
	    		DefaultResourceProvider.TRADE_GOODS_DESCRIPTION_FIELD_LENGTH,JetspeedResources.TRADE_GOODS_DESCRIPTION_FIELD_LENGTH);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "swiftVersion",
	    		DefaultResourceProvider.SWIFT_VERSION,"swift.version");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "swiftNarrativeFilterValue",
	    		DefaultResourceProvider.SWIFT_NARRATIVE_FILTER_VALUES,"swift.narrative.filter.values");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "courierTrackingFeatureEnabled",
	    		DefaultResourceProvider.COURIER_TRACKING_FEATURE_ENABLED,"courier.tracking.feature.enabled");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "viewBanksPreviousComments",
	    		DefaultResourceProvider.VIEW_BANKS_PREVIOUS_COMMENTS,"enable.bank.previous.comments");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showCustomHeader",
	   	    		DefaultResourceProvider.SHOW_CUSTOM_HEADER,"show.custom.header");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableCounterSection",
	    		DefaultResourceProvider.IS_COUNTER_UNDERTAKING_ENABLED,JetspeedResources.IS_COUNTER_UNDERTAKING_ENABLED);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "confChargesEnabled",
	    		DefaultResourceProvider.CONFIRMATION_CHARGES_ENABLED,JetspeedResources.CONFIRMATION_CHARGES_ENABLED);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "shipmentNamedPlaceLength",
	    		DefaultResourceProvider.SHIPMENT_NAMED_PLACE_LENGTH,JetspeedResources.SHIPMENT_NAMED_PLACE_LENGTH);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "viewBanksPreviousComments",
	    		DefaultResourceProvider.VIEW_BANKS_PREVIOUS_COMMENTS,"enable.bank.previous.comments");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableSettlementAmount",
	    		DefaultResourceProvider.IS_SETTLEMENT_AMT_EDITABLE,JetspeedResources.IS_SETTLEMENT_AMT_EDITABLE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "displayConfirmationDialog",
	    		DefaultResourceProvider.CONFIRMATION_DIALOG_DISPLAY,JetspeedResources.CONFIRMATION_DIALOG_DISPLAY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "tradeStaticAccounts",
	    		DefaultResourceProvider.TRADE_ACCOUNT_SOURCE_STATIC,JetspeedResources.TRADE_ACCOUNT_SOURCE_STATIC);
	  
//	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "portalChatBotEnable",
//	    		DefaultResourceProvider.PORTAL_CHATBOT_ENABLE,JetspeedResources.PORTAL_CHATBOT_ENABLE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ssoEnable",
	    		turbineConfig.getString("sso.login.enable"),"sso.login.enable");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "displayExitButton",
	    		DefaultResourceProvider.FORM_EXIT_DISPLAY,JetspeedResources.FORM_EXIT_DISPLAY);	  

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listDataDownloadOptions",
	    		DefaultResourceProvider.LIST_DATA_DOWNLOAD_OPTIONS,"listData.download.options");

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listDataDownloadOptionsIncludeMT940",
	    		DefaultResourceProvider.LIST_DATA_DOWNLOAD_OPTIONS_INCLUDE_MT940,"listData.download.options.include.mt940");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listDataPDFMaxColForPortraitMode",
	    		DefaultResourceProvider.LIST_DATA_PDF_MODE_PORTRAIT_COLUMN_COUNT,"listData.pdf.mode.portrait.column.count");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listDataExcelDateFormat",
	    		DefaultResourceProvider.LIST_DATA_EXCEL_DATE_FORMATE,"listData.excel.dateFormat");
	
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listDataMaxRecordsDownload",
	    		DefaultResourceProvider.LIST_DATA_MAX_RECORDS_DOWNLOAD,"listData.max.records.download");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "accountStatementPdfLimit",
	    		DefaultResourceProvider.ACCOUNT_STATEMENT_PDF_RECORD_LIMIT,"account.statement.pdf.limit");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "accountStatementShowDetails",
	    		DefaultResourceProvider.ACCOUNT_STATEMENT_SHOW_DETAILS,"account.statement.show.details");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, EQUIVALENT_CURRENCY_LIST,
	    		DefaultResourceProvider.BANK_EQUIVALENT_CURRENCY_LIST, JetspeedResources.BANK_EQUIVALENT_CURRENCY_LIST);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "billStatusList",
	    		DefaultResourceProvider.ALLOWED_STATUS_FOR_LOAN_BILLS, JetspeedResources.ALLOWED_STATUS_FOR_LOAN_BILLS);
	    
	   chkWhiteListAndAdd(resultJson, bUserLoggedIn, "favrouiteAccountTypes",
	    		DefaultResourceProvider.FAVROUITE_ACCOUNTTYPES, "favrouite.accounttypes");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "groupAccountTypes",
	    		DefaultResourceProvider.ALLOWED_ACCOUNT_TYPES_FOR_GROUP, "accounttypes.allowed.for.group");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "statementsFromPastNDays",
	    		DefaultResourceProvider.STATEMENTS_FROM_PAST_N_DAYS,"statements.from.past.n.days");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "freezeColumnMaxLimit",
   	    		DefaultResourceProvider.FREEZE_COLUMN_MAXLIMIT,"freeze.column.maxLimit");
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "companySearchCaseSensitiveEnable",
	    		DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_CASE_SENSITIVE_ENABLE,JetspeedResources.COMPANY_ABBV_NAME_SEARCH_CASE_SENSITIVE_ENABLE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "userSearchCaseSensitiveEnable",
	    		DefaultResourceProvider.USER_SEARCH_CASE_SENSITIVE_ENABLE,JetspeedResources.USER_SEARCH_CASE_SENSITIVE_ENABLE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "interestRateUrl", 
	    		turbineConfig.getString("fixed.deposit.interest.link"),"fixed.deposit.interest.link");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "chequeNumberLength", 
	    		turbineConfig.getString("cheque.number.length"),"cheque.number.length");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "tradeStaticAccounts",
	    		DefaultResourceProvider.TRADE_ACCOUNT_SOURCE_STATIC,JetspeedResources.TRADE_ACCOUNT_SOURCE_STATIC);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "duplicateBeneNameValidation", 
	    		turbineConfig.getBoolean("duplicate.beneficiary.name.validation"),"duplicate.beneficiary.name.validation");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "collectorNameMaxLength", 
	    		turbineConfig.getString("collector.name.max.length"),"collector.name.max.length");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "collectorIdMaxLength", 
	    		turbineConfig.getString("collector.id.max.length"),"collector.id.max.length");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isIBANAccountNumberValidationEnabled", 
	    		turbineConfig.getBoolean("iban.accountnumber.validation.enabled"),"iban.accountnumber.validation.enabled");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "iBANAccoutNumberRegex", 
	    		turbineConfig.getString("iban.accountnumber.validation.regex"),"iban.accountnumber.validation.regex");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "duplicateBeneAccValidation", 
	    		turbineConfig.getBoolean("duplicate.beneficiary.account.validation"),"duplicate.beneficiary.account.validation");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneValidationAccNoRegex", 
	    		turbineConfig.getString("beneficiary.validation.accountno.regex"),"beneficiary.validation.accountno.regex");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneValidationExcludedProducts", 
	    		turbineConfig.getString("beneficiary.validation.excluded.products"),"beneficiary.validation.excluded.products");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneNameValidationRegex", 
	    		turbineConfig.getString("beneficiary.validation.regex"),"beneficiary.validation.regex");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneAddValidationRegex", 
	    		turbineConfig.getString("beneficiary.validation.address.regex"),"beneficiary.validation.address.regex");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneIBANIncludedProducts", 
	    		turbineConfig.getStringArray("beneficiary.IBANvalidation.included.products"),"beneficiary.IBANvalidation.included.products");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "originalCopyRequired",
	    		DefaultResourceProvider.COLLECTION_DOCUMENTDETAILS_FIRST_MAIL_REQUIRED,JetspeedResources.COLLECTION_DOCUMENTDETAILS_FIRST_MAIL_REQUIRED);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "photoCopyRequired",
	    		DefaultResourceProvider.DOCUMENTDETAILS_SECOND_MAIL_REQUIRED,JetspeedResources.COLLECTION_DOCUMENTDETAILS_SECOND_MAIL_REQUIRED);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "documentAllowedSize",
	    		DefaultResourceProvider.COLLECTION_DOCUMENT_ALLOWED_SIZE,JetspeedResources.COLLECTION_DOCUMENT_ALLOWED_SIZE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "collectionDocumentMandatory",
	    		DefaultResourceProvider.COLLECTION_DOCUMENT_MANDATORY,JetspeedResources.COLLECTION_DOCUMENT_MANDATORY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "documentAllowedSize",
	    		DefaultResourceProvider.COLLECTION_DOCUMENT_ALLOWED_SIZE,JetspeedResources.COLLECTION_DOCUMENT_ALLOWED_SIZE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "collectionType",
	    		DefaultResourceProvider.ALLOWED_COLLECTION_TYPE_FOR_COVERLETTER_DISPLAY,JetspeedResources.ALLOWED_COLLECTION_TYPE_FOR_COVERLETTER_DISPLAY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "collectionDocumentMandatory",
	    		DefaultResourceProvider.COLLECTION_DOCUMENT_MANDATORY,JetspeedResources.COLLECTION_DOCUMENT_MANDATORY);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "viewAllScreens",
				DefaultResourceProvider.ANGULAR_VIEW_ALL_SCREENS, JetspeedResources.ANGULAR_VIEW_ALL_SCREENS);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showListdefSearch",
	    		DefaultResourceProvider.SHOW_LISTDEF_SEARCH, JetspeedResources.SHOW_LISTDEF_SEARCH);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableCustomizeColumn",
	    		DefaultResourceProvider.ENABLE_CUSTOMIZE_COLUMN,JetspeedResources.ENABLE_CUSTOMIZE_COLUMN);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneMaxFavLimit",
	    		DefaultResourceProvider.FCM_BENE_FAV_MAX_LIMIT,JetspeedResources.FCM_BENE_FAV_MAX_LIMIT);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "dateRangeFormat",
	    		DefaultResourceProvider.DATE_RANGE_FORMAT,JetspeedResources.DATE_RANGE_FORMAT);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "accstmtSearchPeriod",
    		DefaultResourceProvider.ACCOUNT_STATEMENT_SEARCH_PERIOD,JetspeedResources.ACCOUNT_STATEMENT_SEARCH_PERIOD);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "noTopBene",
	    		DefaultResourceProvider.FCM_BENE_TOP_MAX_LIMIT,JetspeedResources.FCM_BENE_TOP_MAX_LIMIT);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "topBeneRecodslimit",
	    		DefaultResourceProvider.FCM_BENE_TOP_MAX_RECORD_LIMIT,JetspeedResources.FCM_BENE_TOP_MAX_RECORD_LIMIT);
  	  
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "fcmUpcomingPaymentsDurationInDays",
	    		DefaultResourceProvider.UPCOMING_PAYMENTS_DURATION_IN_DAYS, JetspeedResources.UPCOMING_PAYMENTS_DURATION_IN_DAYS);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "DisplayIssuerRefName",
	    		DefaultResourceProvider.ISSUER_REFERENCE_NAME, JetspeedResources.ISSUER_REFERENCE_NAME);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "trustedTypeEnable",
	    		DefaultResourceProvider.TRUSTED_TYPES_ENABLE, JetspeedResources.TRUSTED_TYPES_ENABLE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "angularAccountScreens",
	    		DefaultResourceProvider.ANGULAR_ACCOUNT_SCREENS,"angular.account.screens");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "AdvancedFilter",
	    		DefaultResourceProvider.MAX_ADVANCED_FILTER,"maximize.advancedfilter");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "DisplayDocumentAmtField",
	    		DefaultResourceProvider.DISPLAY_DOCUMENT_AMT_FIELD, JetspeedResources.DISPLAY_DOCUMENT_AMT_FIELD);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "RecurringPaymentEndDate",
	    		DefaultResourceProvider.RECURRING_PAYMENT_BY_END_DATE,"recurring.payment.by.endDate");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "RecurringPaymentBothFields",
	    		DefaultResourceProvider.RECURRING_PAYMENT_ALLOW_BOTH_FIELDS,"recurring.payment.allow.both.fields");
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableGlobalRoleCheck",
	    		DefaultResourceProvider.ENABLE_GLOBAL_LVL_ROLE_CHECK,"enable.global.lvl.role.check");
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "DisplayIssuerRefName",
	    		DefaultResourceProvider.ISSUER_REFERENCE_NAME, JetspeedResources.ISSUER_REFERENCE_NAME);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "BackMinDateEnable",
	    		DefaultResourceProvider.BACKDATE_MINDATE_ENABLE, JetspeedResources.BACKDATE_MINDATE_ENABLE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "pdfFontFilePath",
	    		DefaultResourceProvider.PDF_FONT_FILE_PATH, JetspeedResources.PDF_FONT_FILE_PATH);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ssoEnabled",
	    		DefaultResourceProvider.SSO_ENABLED , JetspeedResources.SSO_ENABLED);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "rowsInReportWidgetDefault",
	    		DefaultResourceProvider.ROWS_IN_REPORT_WIDGET_DEFAULT , JetspeedResources.ROWS_IN_REPORT_WIDGET_DEFAULT);
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "attachmentFileTitleRegex",
	    		DefaultResourceProvider.ATTACHMENT_SECTION_FILE_DETAILS_TITLE_REGEX,JetspeedResources.ATTACHMENT_SECTION_FILE_DETAILS_TITLE_REGEX);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "clientSideSensitiveFieldsEncryption",
	    		DefaultResourceProvider.ENABLE_CLIENT_SIDE_SENSITIVE_FIELDS_ENCRYPTION, JetspeedResources.ENABLE_CLIENT_SIDE_SENSITIVE_FIELDS_ENCRYPTION);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "clientSideEncryptionKeyTimeOut",
	    		DefaultResourceProvider.CLIENT_SIDE_ENCRYPTION_KEY_TIMEOUT, JetspeedResources.CLIENT_SIDE_ENCRYPTION_KEY_TIMEOUT);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listClientSideFieldsEncryption",
	    		DefaultResourceProvider.LIST_CLIENT_SIDE_FIELDS_ENCRYPTION, JetspeedResources.LIST_CLIENT_SIDE_SENSITIVE_FIELDS_ENCRYPTION);
	   
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "exportFinanceDefaultCurrency",
	    		DefaultResourceProvider.EXPORT_FINANCE_DEFAULT_CURRENCY,JetspeedResources.EXPORT_FINANCE_DEFAULT_CURRENCY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "importFinanceDefaultCurrency",
	    		DefaultResourceProvider.IMPORT_FINANCE_DEFAULT_CURRENCY,JetspeedResources.IMPORT_FINANCE_DEFAULT_CURRENCY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "accountStatementDeleteFrequency",
	    		DefaultResourceProvider.ACCOUNT_STATEMENT_DELETE_FREQUENCY ,JetspeedResources.ACCOUNT_STATEMENT_DELETE_FREQUENCY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "invalidateSessionAfterPwdChange", 
	    		DefaultResourceProvider.INVALIDATE_SESSION_AFTER_PASS_WORD_CHANGE, JetspeedResources.INVALIDATE_SESSION_AFTER_PASS_WORD_CHANGE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "amendChargesDefault",
	    		DefaultResourceProvider.AMEND_CHARGES_DEFAULT, JetspeedResources.AMEND_CHARGES_DEFAULT);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showDialogBoxAfterPwdChange", 
	    		DefaultResourceProvider.SHOW_DIALOG_BOX_AFTER_PASSWORD_CHANGE, JetspeedResources.SHOW_DIALOG_BOX_AFTER_PASSWORD_CHANGE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "tradeAmendRestricted", 
	    		DefaultResourceProvider.TRADE_AMEND_RESTRICTED, JetspeedResources.TRADE_AMEND_RESTRICTED);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "sgCurrencyModification", 
	    		DefaultResourceProvider.SG_CURRENCY_MODIFICATION, JetspeedResources.SG_CURRENCY_MODIFICATION);

	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "currencyDecimalplacesThree", 
	    		DefaultResourceProvider.CURRENCY_DECIMALPLACES_THREE, JetspeedResources.CURRENCY_DECIMALPLACES_THREE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "currencyDecimalplacesZero", 
	    		DefaultResourceProvider.CURRENCY_DECIMALPLACES_ZERO, JetspeedResources.CURRENCY_DECIMALPLACES_ZERO);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "currencyExchangeratewidgetDisplay", 
	    		DefaultResourceProvider.CURRENCY_EXCHANGERATEWIDGET_DISPLAY, JetspeedResources.CURRENCY_EXCHANGERATEWIDGET_DISPLAY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listdefActionIconsDisplay",
                DefaultResourceProvider.LISTDEF_ACTION_ICONS_ENABLE, JetspeedResources.LISTDEF_ACTION_ICONS_ENABLE);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableamountseparator",
                DefaultResourceProvider.ENABLE_AMOUNT_SEPARATOR, JetspeedResources.ENABLE_AMOUNT_SEPARATOR);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "clientSideSensitiveFieldsEncryption",
	    		DefaultResourceProvider.ENABLE_CLIENT_SIDE_SENSITIVE_FIELDS_ENCRYPTION, JetspeedResources.ENABLE_CLIENT_SIDE_SENSITIVE_FIELDS_ENCRYPTION);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "clientSideEncryptionKeyTimeOut",
	    		DefaultResourceProvider.CLIENT_SIDE_ENCRYPTION_KEY_TIMEOUT, JetspeedResources.CLIENT_SIDE_ENCRYPTION_KEY_TIMEOUT);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "listClientSideFieldsEncryption",
	    		DefaultResourceProvider.LIST_CLIENT_SIDE_FIELDS_ENCRYPTION, JetspeedResources.LIST_CLIENT_SIDE_SENSITIVE_FIELDS_ENCRYPTION);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableStructuredAddress",
	    		DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS, JetspeedResources.ENABLE_STRUCTURED_ADDRESS);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableStructuredAddressCash",
	    		DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS_CASH, JetspeedResources.ENABLE_STRUCTURED_ADDRESS_CASH);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableHybridAddress",
	    		DefaultResourceProvider.ENABLE_HYBRID_ADDRESS, JetspeedResources.ENABLE_HYBRID_ADDRESS);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isBeneficiaryAddressReadOnly",
	    		DefaultResourceProvider.SET_BENEFICIARY_ADDRESS_FIELDS_READONLY, JetspeedResources.SET_BENEFICIARY_ADDRESS_FIELDS_READONLY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "mt103InterBankDisplay",
	    		DefaultResourceProvider.MT103_INTER_BANK_DETAILS_DISPLAY, JetspeedResources.MT103_INTER_BANK_DETAILS_DISPLAY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "mt101InterBankDisplay",
	    		DefaultResourceProvider.MT101_INTER_BANK_DETAILS_DISPLAY, JetspeedResources.MT101_INTER_BANK_DETAILS_DISPLAY);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "mt103ChargeAccShow",
	    		DefaultResourceProvider.CUSTOMER_MT103_CHARGE_ACC_SHOW, JetspeedResources.CUSTOMER_MT103_CHARGE_ACC_SHOW);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enabledBeneficiaryContactDetails",
	    		DefaultResourceProvider.ENABLED_BENEFICAIRY_CONTACT_DETAILS, JetspeedResources.ENABLED_BENEFICIARY_CONTACT_DETAILS);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "nameLengthSNA",
	    		DefaultResourceProvider.SNA_NAME_LENGTH, JetspeedResources.SNA_NAME_LENGTH);
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableLei",
	    		DefaultResourceProvider.ENABLE_LEI, JetspeedResources.ENABLE_LEI);
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "fccAiButtonDisplay",
	    		DefaultResourceProvider.FCCAI_BUTTON_DISPLAY,JetspeedResources.FCCAI_BUTTON_DISPLAY);
		
	    
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "additionalCustRefEnable",
                DefaultResourceProvider.ADDITIONALCUSTREF_ENABLE, JetspeedResources.ADDITIONALCUSTREF_ENABLE);
		
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "alertChannelEmailBodyLength",
	    		DefaultResourceProvider.ALERT_CHANNEL_EMAIL_BODY_LENGTH,JetspeedResources.ALERT_CHANNEL_EMAIL_BODY_LENGTH);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "alertChannelEmailSubjectLength",
	    		DefaultResourceProvider.ALERT_CHANNEL_EMAIL_SUBJECT_LENGTH,JetspeedResources.ALERT_CHANNEL_EMAIL_SUBJECT_LENGTH);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "alertChannelSMSBodyLength",
	    		DefaultResourceProvider.ALERT_CHANNEL_SMS_BODY_LENGTH,JetspeedResources.ALERT_CHANNEL_SMS_BODY_LENGTH);
	    
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "uploadServiceImgExtensionsAllowed",
				turbineConfig.getList(JetspeedResources.SERVICES_UPLOADSERVICE_IMG_EXTENSIONS_ALLOWED), JetspeedResources.SERVICES_UPLOADSERVICE_IMG_EXTENSIONS_ALLOWED);
		
	    if (!DefaultResourceProvider.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED && !isUserLoggedIn) {
			chkWhiteListAndAdd(resultJson, bUserLoggedIn, CHOOSE_BANK_THEME, DefaultResourceProvider.CHOOSE_BANK_THEME,
					JetspeedResources.CHOOSE_BANK_THEME);
			
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "clientSidePasswordEncryption",
		    		DefaultResourceProvider.ENABLE_CLIENT_SIDE_ENCRYPTION, JetspeedResources.ENABLE_CLIENT_SIDE_ENCRYPTION);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isOIDCEnabled",
	    		DefaultResourceProvider.OIDC_ENABLED, JetspeedResources.OIDC_ENABLED);
		}
	    chkWhiteListAndAdd(resultJson, bUserLoggedIn, "undertakingShowSpecialTerms",
	    		DefaultResourceProvider.ENABLE_SPECIAL_TERMS_UNDERTAKING, JetspeedResources.ENABLE_SPECIAL_TERMS_UNDERTAKING);
		
    	chkWhiteListAndAdd(resultJson, bUserLoggedIn, "navigateToExternalUrl",
	    		DefaultResourceProvider.NAVIGATE_TO_EXTERNAL_URL, JetspeedResources.NAVIGATE_TO_EXTERNAL_URL);
	
    	chkWhiteListAndAdd(resultJson, bUserLoggedIn, "externalLoginUrl",
	    		DefaultResourceProvider.EXTERNAL_LOGIN_URL, JetspeedResources.EXTERNAL_LOGIN_URL);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "externalLogoutUrl",
	    		DefaultResourceProvider.EXTERNAL_LOGOUT_URL, JetspeedResources.EXTERNAL_LOGOUT_URL);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "breadcrumbModulesWithNoParams",
	    		DefaultResourceProvider.BREADCRUMB_MODULES_WITH_NO_PARAMS, JetspeedResources.BREADCRUMB_MODULES_WITH_NO_PARAMS);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "breadcrumbCashBKProducts",
	    		DefaultResourceProvider.BREADCRUMB_CASH_BK_PRODUCTS, JetspeedResources.BREADCRUMB_CASH_BK_PRODUCTS);
		
		 chkWhiteListAndAdd(resultJson, bUserLoggedIn, "enableCollectionMultipayment",
		    		DefaultResourceProvider.ENABLE_COLLECTION_MULTIPAYMENT, JetspeedResources.ENABLE_COLLECTION_MULTIPAYMENT);
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "nonPABallowed",
	    		DefaultResourceProvider.NON_PAB_ALLOWED, JetspeedResources.NON_PAB_ALLOWED);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneLevelEnableIntBankDetails",
	    		DefaultResourceProvider.BENEFICIARY_LEVEL_ENABLE_INTERMEDIARY_BANK_DETAILS, 
	    		JetspeedResources.BENEFICIARY_LEVEL_ENABLE_INTERMEDIARY_BANK_DETAILS);
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "beneEmailValidationRegex",
	    		DefaultResourceProvider.COUNTERPARTY_EMAILID_VALIDATION_REGEX, JetspeedResources.COUNTERPARTY_EMAILID_VALIDATION_REGEX);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "phraseDescriptionValidationRegex", 
				DefaultResourceProvider.PHRASEDESCRIPTION_VALIDATION_REGEX, JetspeedResources.PHRASEDESCRIPTION_VALIDATION_REGEX);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "phraseContentValidationRegex", 
				DefaultResourceProvider.PHRASECONTENT_VALIDATION_REGEX, JetspeedResources.PHRASECONTENT_VALIDATION_REGEX);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "showRemoveActionForDraftMode", 
				DefaultResourceProvider.SHOW_REMOVE_ACTION_FOR_DRAFT_MODE, JetspeedResources.SHOW_REMOVE_ACTION_FOR_DRAFT_MODE);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, HIDE_SAVE_BUTTON_FOR_PRODUCTS,
	    		DefaultResourceProvider.HIDE_SAVE_PRODUCT_CODES, JetspeedResources.HIDE_SAVE_PRODUCT_CODES);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "isTenorDescriptionAreaEnabled",
	    		DefaultResourceProvider.TENOR_DESCRIPTION_TEXT_AREA_ENABLED, JetspeedResources.TENOR_DESCRIPTION_TEXT_AREA_ENABLED);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ftRemittanceDisplay",
	    		DefaultResourceProvider.FT_FR_DISPLAY, JetspeedResources.FT_FR_DISPLAY);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "ftRemittancePerBank",
	    		DefaultResourceProvider.FT_FR_PER_BANK, JetspeedResources.FT_FR_PER_BANK);
		
		chkWhiteListAndAdd(resultJson, bUserLoggedIn, "localLanguage", 
	    		DefaultResourceProvider.LOCAL_LANGUAGE,JetspeedResources.LOCAL_LANGUAGE);
		
		if (isUserLoggedIn)
		{
			GTPUser user = null;
			String bankAbbvaName = null;
			String userCompType = null;
			user =  ((GTPUser)request.getSession().getAttribute(User.SESSION_KEY));

			userCompType = user.getCompanyType();

			if (userCompType.equals(BusinessCodes.N010_CUSTOMER))
			{
				bankAbbvaName = user.getOwnerBankAbbvname();
			}
			else if (userCompType.equals(BusinessCodes.N010_BANK_GROUP)
					|| userCompType.equals(BusinessCodes.N010_BANK))
			{
				bankAbbvaName = user.getCompany_abbv_name();
			}

			// subdomainame = PatternCompileUtils.getSubDomainName(request.getServerName());
			Map<String, String> paramdataMap = getSubdomainParameters(
					subdomainame,
						isUserLoggedIn,
						bankAbbvaName,
						userCompType);
			String themeName = paramdataMap.get(SUBDOMAIN_THEME_NAME);

			if (!StringUtils.isEmpty(themeName))
			{
				resultJson.put(CHOOSE_BANK_THEME, themeName);
			}
			else
			{
				resultJson.put(CHOOSE_BANK_THEME, DefaultResourceProvider.CHOOSE_BANK_THEME);
			}
		}
		
		resultJson.put("dateFormat", dateFormat);
		resultJson.put("timezoneDateTimeFormat", timezoneDateTimeFormat);
		resultJson.put(SHOW_DATE_PICKER, DefaultResourceProvider.SET_SHOW_DOCUMENT_DATE_PICKER);
		resultJson.put("currencyList", DefaultResourceProvider.ALL_CURRENCY_LIST_ISO_CODES);
		resultJson.put("rowDisplayLimit", DefaultResourceProvider.PAGINATION_DISPLAY_LIMIT);
		resultJson.put("showLimitColumns", DefaultResourceProvider.LIMIT_DISPLAY_COLUMNS);
		resultJson.put("headerSelectorTag", DefaultResourceProvider.HEADER_SELECTOR_TAG);
		resultJson.put(HIDE_PAB_COLUMN_FOR_PRODUCTS, DefaultResourceProvider.HIDE_PAB_COLUMN_FOR_PRODUCTS);
		return appendJSONResponse.addSuccessResponse(resultJson);
	}

	private static void chkWhiteListAndAdd(JSONObject rJSON, boolean bUserLoggedIn, String key,
											Object value, String contextKey) {
		try {
			if ( (bUserLoggedIn && secureConfigCustomerWhiteListKeys.contains(contextKey))
					|| (!bUserLoggedIn && publicConfigWhitelistKeys.contains(contextKey)) ) {
				rJSON.put(key, value);
			}
		} catch (JSONException | SecurityException | IllegalArgumentException e) {
			rJSON.put (key,JSONObject.NULL);
		}
	}

	@Cached
	@GetMapping(value = "/getConfigurationDetails", produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String getConfigurationDetails(HttpServletRequest request, HttpServletResponse response,
			@RequestParam(value = "configuredKey", required = true) String configuredKey) throws Exception {
		LOG.info("Entered into getConfigurationDetails: method");
		JSONObject resultJSON = new JSONObject();
		ArrayList<String> configuredKeysList;
		List<ValidationFailure> validationObjList = new ArrayList();
		if(configuredKey.isEmpty()) {
			throw new ValidationFieldException(validationObjList);
		}
		configuredKeysList= (ArrayList<String>) RestAPIUtils.getStringTokenList(configuredKey);
		boolean userLoggedIn = RestAPIUtils.isUserLoggedInFromRequest(request);
		configuredKeysList.forEach(key -> {
			try {
				if ((userLoggedIn && secureConfigCustomerWhiteListKeys.contains(key))
						|| (userLoggedIn && secureConfigBeneWhiteListKeys.contains(key))
						|| (!userLoggedIn && publicConfigWhitelistKeys.contains(key))
						|| (userLoggedIn && secureConfigPaymentsWhiteListKeys.contains(key))) {
					resultJSON.put(key, DefaultResourceProvider.getResourceValue(key));
				} else {
					if(DefaultResourceProvider.getResourceValue(key) != null)
					{
						resultJSON.put(key, JSONObject.NULL);
					}
				}
			} catch (JSONException | NoSuchFieldException | SecurityException | IllegalArgumentException
					| IllegalAccessException e) {
				resultJSON.put (key, Turbine.getConfiguration().getString(key));
			}
		});

		return appendJSONResponse.addSuccessResponse(resultJSON);
	}


	/**
	 * @param subdomainName
	 * @return
	 */
	private Map<String,String> getSubdomainParameters(String subdomainName,boolean isUserloggenIn,String bankAbbvname,String companyType) throws GTPException {

		Map<String, String> paramDataMap=new HashMap<String, String>();

		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.CSS_THEME);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
		// company type

		if(isUserloggenIn)
		{
			if (companyType.equals("03") || companyType.equals("01"))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_2,bankAbbvname);
			}
			else if(companyType.equals("02"))
			{
				keys.addKey(ParameterKey.PARAMETER_KEY_3, bankAbbvname);
			}
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_1, subdomainName);
		}

		List paramData = ParameterData.retrieveBestMatchParameterSetFromCache(keys);
		if ((paramData != null) && (paramData.size() != 0))
		{

			paramDataMap=new HashMap<>();
			paramDataMap.put(SUBDOMAIN_THEME_NAME, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_1));
			paramDataMap.put(SUBDOMAIN_BANK_NAME, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_2));
			paramDataMap.put(SUBDOMAIN_TRADE_MESSAGE_LOGIN, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_3));
			paramDataMap.put(SUBDOMAIN_HOME_URL, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_4));
			paramDataMap.put(SUBDOMAIN_LOGIN_PAGE_SUPPORT_URL, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_5));
			paramDataMap.put(SUBDOMAIN_LOGIN_IMAGE_NAME_HEADER, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_6));
			paramDataMap.put(SUBDOMAIN_ABOUTUS_URL, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_7));
			paramDataMap.put(SUBDOMAIN_PRI_POL_URL, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_8));
			paramDataMap.put(SUBDOMAIN_TERMS_URL, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_9));
			paramDataMap.put(SUBDOMAIN_COCKIE_URL, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_10));
			paramDataMap.put(SUBDOMAIN_CONTACT_US_URL, ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_11));

		}

		return paramDataMap;
	}


	@Cached
	@GetMapping(value = "/getlocalizationdetails", produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody String getlocalizationdetails(HttpServletRequest request, HttpServletResponse response,
			@RequestParam(value = "language", required = true) String language) throws Exception
	{

		boolean isUserLoggedIn = RestAPIUtils.isUserLoggedInFromRequest(request);

		JSONObject resultJSON = new JSONObject();
		addCodeDataLocalization(resultJSON, language, null);

		if (DefaultResourceProvider.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED)
		{

			GTPUser user=null;
			String bankAbbvName=null;
			String userCompType=null;

			if(isUserLoggedIn)
			{
				user = ((GTPUser)request.getSession().getAttribute(User.SESSION_KEY));
				userCompType=user.getCompanyType();
				bankAbbvName=getBankAbbName(userCompType, user);

			}

			Map<String, String> paramdataMap = getSubdomainParameters(
					PatternCompileUtils.getSubDomainName(request.getServerName()),isUserLoggedIn,bankAbbvName,userCompType);

			String ownerbankAbbvName = paramdataMap.get(SUBDOMAIN_BANK_NAME);
			DatabaseResourceBundle databaseResourceBundle = languagesMap.get(language);

			if (databaseResourceBundle != null)
			{
				Enumeration keynum = databaseResourceBundle.getKeys(new Locale(language));
				List<String> allkeys = Collections.list(keynum);

				if (!allkeys.isEmpty())
				{
					List<String> filteredList = allkeys.stream().filter(str -> str.contains(ownerbankAbbvName + DOT))
							.collect(Collectors.toList());

					for (int i = 0; i < filteredList.size(); i++)
					{
						resultJSON.put(filteredList.get(i).replace(ownerbankAbbvName + DOT, ""),
								databaseResourceBundle.handleGetObject(filteredList.get(i)));
					}

				}
			}

			String ownerCompanyId=GTPSecurity.getCompany(ownerbankAbbvName).getIdAsString();
			if(ownerCompanyId!=null)
			{
				//Adding bank specific localization from code data
				addCodeDataLocalization(resultJSON, language,
						GTPSecurity.getCompany(ownerbankAbbvName).getIdAsString());


			}


		} else {
			DatabaseResourceBundle databaseResourceBundle = languagesMap.get(language);

			if (databaseResourceBundle != null)
			{
				Enumeration keynum = databaseResourceBundle.getKeys(new Locale(language));
				List<String> allkeys = Collections.list(keynum);

				if (!allkeys.isEmpty())
				{
					for (int i = 0; i < allkeys.size(); i++)
					{
						resultJSON.put(allkeys.get(i),
								databaseResourceBundle.handleGetObject(allkeys.get(i)));
					}

				}
			}
		}
		
		return appendJSONResponse.addSuccessResponse(resultJSON);

	}

	private String getBankAbbName(String userCompType,GTPUser user) {
		switch (userCompType)
		{
			case "03":
				return user.getOwnerBankAbbvname();
			case "02":
				return user.getCompany_abbv_name();
			case "01":
				return user.getCompany_abbv_name();
			default:
				return null;
		}
	}

	/**
	 * @param resultJSON
	 * @param language
	 * @param compnayId
	 */
	private void addCodeDataLocalization(JSONObject resultJSON,String language,String  compnayId)
	{
		Map<String, ArrayList<CodeData>> codeDataLocalizationMap=null;
		if(compnayId!=null) {
			codeDataLocalizationMap = codeDataLanguageMap.get(language);
		}
		else
		{
			codeDataLocalizationMap= CodeData.fetchListLanguage(language,compnayId);
		}

		Iterator<String> it = codeDataLocalizationMap.keySet().iterator();

		while (it.hasNext())
		{
			String codeId = it.next();
			ArrayList<CodeData> codedatavalues = codeDataLocalizationMap.get(codeId);
			for (int i = 0; i < codedatavalues.size(); i++)
			{
				CodeData codeData = codedatavalues.get(i);
				String keylocal = codeData.getCode_id() + "_" + codeData.getCode_val() + "_"
						+ codeData.getProduct_code() + "_" + codeData.getSub_product_code();
				resultJSON.put(keylocal, codeData.getLong_desc());
			}

		}
	}

}
