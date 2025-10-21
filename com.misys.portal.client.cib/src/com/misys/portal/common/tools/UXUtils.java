package com.misys.portal.common.tools;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

import javax.crypto.Cipher;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.html.Div;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.Version;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.product.bk.services.BulkMapper;
import com.misys.portal.product.util.builder.ProductCashBuilder;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.CryptoService;
import com.misys.portal.systemfeatures.makerchecker.customer.portlets.CSFDualControlCheck;

import java.util.Arrays;

/**
 * @author kpasumar
 *
 */
public class UXUtils {
	private static final String RESTPORTAL = "restportal";

	private static final String LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF = "<link rel='stylesheet' type='text/css' href='";

	private static final Logger LOG = LoggerFactory.getLogger(UXUtils.class);

	private static final String DOJO_ANGULAR_LANGUAGE = "dojolanguage";
	private static final String PATH_START = "<script type=\"text/javascript\" src = \"";
	private static final String PATH_END = "\"></script>";
	private static final String DOJO_DEBUG_MODE = JetspeedResources.getString(JetspeedResources.DOJO_DEBUG_MODE);
	private static final String PRODUCTION_MODE = "PROD";
	private static final String SUB_DOMAIN_THEME_FOLDER = "/content/js-src/misys/themes/";
	private static final String SUB_DOMAIN_THEME_FOLDER_PROD = SUB_DOMAIN_THEME_FOLDER.replace(
			URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL, URLAliasesResourceProvider.JAVASCRIPT_SRC_URL);
	private static final String FORWARD_SLASH = "/";

	private static final String RUNTIME_ES5 = "runtime-es5.";
	private static final String RUNTIME_ES2015 = "runtime-es2015.";
	private static final String RUNTIME_NOES = "runtime.";
	private static final String POLLYFILLS_ES5 = "polyfills-es5.";
	private static final String POLLYFILLS_ES2015 = "polyfills-es2015.";
	private static final String POLLYFILLS_NOES = "polyfills.";
	private static final String SCRIPTS = "scripts.";
	private static final String SCRIPTS_NOES = "scripts.";
	private static final String MAIN_ES2015 = "main-es2015.";
	private static final String MAIN_ES5 = "main-es5.";
	private static final String MAIN_NOES = "main.";
	private static final String STYLES_ES5 = "styles-es5.";
	private static final String STYLES_ES2015 = "styles-es2015.";
	private static final String STYLES_NOES = "styles.";
	private static final String STYLES = "styles.";
	private static final String VENDOR_ES5 = "vendor-es5.";
	private static final String VENDOR_ES2015 = "vendor-es2015.";
	private static final String VENDOR_NOES = "vendor.";
	private static final String JS_FILE_EXT = ".js";
	private static final String CSS_FILE_EXT = ".css";
	
	private static String FCCUI_CONTENT_LOCATION = EngineContext.getContextPath() + URLAliasesResourceProvider.UXUI_CONTENT_LOCATION ;

	public static final String RUNTIME_ES5_JS_PATH;
	public static final String RUNTIME_ES2015_JS_PATH;
	public static final String RUNTIME_NOES_JS_PATH;
	public static final String POLLYFILLS_ES5_JS_PATH;
	public static final String POLLYFILLS_ES2015_JS_PATH;
	public static final String POLLYFILLS_NOES_JS_PATH;
	public static final String SCRIPTS_JS_PATH;
	public static final String SCRIPTS_NOES_JS_PATH;
	public static final String MAIN_ES2015_JS_PATH;
	public static final String MAIN_ES5_JS_PATH;
	public static final String MAIN_NOES_JS_PATH;
	public static final String STYLES_ES5_JS_PATH;
	public static final String STYLES_ES2015_JS_PATH;
	public static final String STYLES_NOES_JS_PATH;
	public static final String STYLES_CSS_PATH;
	public static final String VENDOR_ES5_JS_PATH;
	public static final String VENDOR_ES2015_JS_PATH;
	public static final String VENDOR_NOES_JS_PATH;

	public static final String CRYPTO_HTML;	
	public static final String WIDGET_HTML;
	public static final String VIDEO_CHAT ;
	
	public static final String FALSE = "false";
	
	public static final String PONYFILL_CDN = FCCUI_CONTENT_LOCATION + "/assets/js/css-vars-ponyfill@2/";
	public static final String CSS_VAR_PONYFILL_CDN ; 
	
	public static boolean LATEST_NON_ES_BUILDS = true; 
	
	public static List<String> angularProductScreens = null; 
	
	public static final boolean MAKER_CHECKER_ENABLED = GTPSecurity.isMakerCheckerEnabled();
	
	public static final String[] MAKER_CHECKER_ENABLED_TABS = {BindingCodesResourceProvider.DRAFT_TAB, BindingCodesResourceProvider.PENDING_APPROVAL_TAB, BindingCodesResourceProvider.APPROVED_TAB};

	public static final String[] MAKER_CHECKER_DISABLED_TABS = {BindingCodesResourceProvider.PENDING_APPROVAL_TAB};
	
	public static final String COMPANY_SAME_OPERATION = "COMPANY_SAME_OPERATION";
	
	public static final String LOCKED_BY_BANK = "LOCKED_BY_BANK";

	public static final String LOCKED_BY_BANK_GRP = "LOCKED_BY_BANK_GRP";

	public static final String LOCKED_BY_CUSTOMER = "LOCKED_BY_CUSTOMER";
	
	public static final String BENEFICIARY_FILE_UPLOAD_MC = "BENEFICIARY_FILE_UPLOAD_MC";
	
	private static final String TEMPLATE_NAME_REGEX = "^[^\\,:\\~\"/%`]*$";
	
	public static final int DEFAULT_CONV_HISTORY_OBJECTS = 10;

	public static final String SERVICE = "ServiceImpl";
	public static final String IF_MATCH = "If-Match";
	public static final String TNX_ID = "tnxid";
	public static final String REF_ID = "referenceid";
	public static final String ACCOUNT_ID = "accountid";
	public static final String VERSION_TAG_MISMATCH = "VERSION_TAG_MISMATCH";
	public static final String MT940_FILE_UPLOAD_MC = "MT940_FILE_UPLOAD_MC";
	
	static {
		Map<String, String> listOfHashes = new HashMap<>();
		// Trying to initialize the crypto service
		try {
			if (TurbineServices.getInstance().getService(CryptoService.SERVICE_NAME).getInit()) {
				TurbineServices.getInstance().getService(CryptoService.SERVICE_NAME).init();
			}
		} catch (Exception ex) {
			LOG.error("Exception in initializing the crypto service", ex);
		}
		LOG.info("fcc ui content_localization, context root: " + FCCUI_CONTENT_LOCATION);
		
		LOG.info("fcc ui content_localization, context root: " + EngineContext.getContextPath());
		
		FCCUI_CONTENT_LOCATION = EngineContext.getContextPath() + URLAliasesResourceProvider.UXUI_CONTENT_LOCATION ;
		LOG.info("fcc ui content_localization: " + FCCUI_CONTENT_LOCATION);
		
		try (InputStream in = URLAliasesResourceProvider
				.resolveURL(URLAliasesResourceProvider.UXUI_CONTENT_LOCATION + "/index.html").openStream()) {
			byte[] bites = new byte[in.available()];
			in.read(bites);
			String strIndexFileContent = new String(bites);
			listOfHashes.put(RUNTIME_ES5, retrieveHash(strIndexFileContent, RUNTIME_ES5, JS_FILE_EXT));
			listOfHashes.put(RUNTIME_ES2015, retrieveHash(strIndexFileContent, RUNTIME_ES2015, JS_FILE_EXT));
			listOfHashes.put(POLLYFILLS_ES5, retrieveHash(strIndexFileContent, POLLYFILLS_ES5, JS_FILE_EXT));
			listOfHashes.put(POLLYFILLS_ES2015, retrieveHash(strIndexFileContent, POLLYFILLS_ES2015, JS_FILE_EXT));
			listOfHashes.put(SCRIPTS, retrieveHash(strIndexFileContent, SCRIPTS, JS_FILE_EXT));
			listOfHashes.put(SCRIPTS_NOES, retrieveHash(strIndexFileContent, SCRIPTS_NOES, JS_FILE_EXT));
			listOfHashes.put(MAIN_ES2015, retrieveHash(strIndexFileContent, MAIN_ES2015, JS_FILE_EXT));
			listOfHashes.put(MAIN_ES5, retrieveHash(strIndexFileContent, MAIN_ES5, JS_FILE_EXT));
			listOfHashes.put(STYLES_ES5, retrieveHash(strIndexFileContent, STYLES_ES5, JS_FILE_EXT));
			listOfHashes.put(STYLES_ES2015, retrieveHash(strIndexFileContent, STYLES_ES2015, JS_FILE_EXT));
			listOfHashes.put(STYLES, retrieveHash(strIndexFileContent, STYLES, CSS_FILE_EXT));
			if(strIndexFileContent.contains("<script src=\"styles.")) {
				listOfHashes.put(STYLES_NOES, retrieveHash(strIndexFileContent.substring(strIndexFileContent.indexOf("<script src=\"styles.")), STYLES, JS_FILE_EXT));
			}
			listOfHashes.put(VENDOR_ES5, retrieveHash(strIndexFileContent, VENDOR_ES5, JS_FILE_EXT));
			listOfHashes.put(VENDOR_ES2015, retrieveHash(strIndexFileContent, VENDOR_ES2015, JS_FILE_EXT));
			listOfHashes.put(RUNTIME_NOES, retrieveHash(strIndexFileContent, RUNTIME_NOES, JS_FILE_EXT));
			listOfHashes.put(POLLYFILLS_NOES, retrieveHash(strIndexFileContent, POLLYFILLS_NOES, JS_FILE_EXT));
			listOfHashes.put(MAIN_NOES, retrieveHash(strIndexFileContent, MAIN_NOES, JS_FILE_EXT));
			listOfHashes.put(VENDOR_NOES, retrieveHash(strIndexFileContent, VENDOR_NOES, JS_FILE_EXT));
			
			if( "".contentEquals(listOfHashes.get(RUNTIME_ES5).toString())
					&& "".contentEquals(listOfHashes.get(RUNTIME_ES2015).toString())
					&& !(strIndexFileContent.contains("es2015") || strIndexFileContent.contains("es5"))) {
				LATEST_NON_ES_BUILDS = true; 
			}
			
		} catch (IOException e) {
			LOG.debug(e.getMessage());
		}
		//<script src="runtime-es5.js" nomodule defer></script>
		RUNTIME_ES5_JS_PATH = PATH_START + buildPathForFile(listOfHashes, RUNTIME_ES5, JS_FILE_EXT) + PATH_END; 
		//<script src="runtime-es2015.js" type="module"></script>
		RUNTIME_ES2015_JS_PATH = PATH_START + buildPathForFile(listOfHashes, RUNTIME_ES2015, JS_FILE_EXT) + PATH_END;
		//<script src="polyfills-es5.js" nomodule defer></script>
		POLLYFILLS_ES5_JS_PATH = PATH_START + buildPathForFile(listOfHashes, POLLYFILLS_ES5, JS_FILE_EXT) + PATH_END;
		//<script src="polyfills-es2015.js" type="module"></script>
		POLLYFILLS_ES2015_JS_PATH = PATH_START + buildPathForFile(listOfHashes, POLLYFILLS_ES2015, JS_FILE_EXT) + PATH_END;
		//<script src="scripts.js" defer></script>
		SCRIPTS_JS_PATH = PATH_START + buildPathForFile(listOfHashes, SCRIPTS, JS_FILE_EXT) + PATH_END;
		//<script src="main-es2015.js" type="module"></script>
		MAIN_ES2015_JS_PATH = PATH_START + buildPathForFile(listOfHashes, MAIN_ES2015, JS_FILE_EXT) + PATH_END;
		//<script src="main-es5.js" nomodule defer></script>
		MAIN_ES5_JS_PATH = PATH_START + buildPathForFile(listOfHashes, MAIN_ES5, JS_FILE_EXT) + PATH_END;
		//<script src="styles-es5.js" nomodule defer></script>
		STYLES_ES5_JS_PATH = PATH_START + buildPathForFile(listOfHashes, STYLES_ES5, JS_FILE_EXT) + PATH_END;
		//<script src="styles-es2015.js" type="module"></script>
		STYLES_ES2015_JS_PATH = PATH_START + buildPathForFile(listOfHashes, STYLES_ES2015, JS_FILE_EXT) + PATH_END;
		//<link rel="stylesheet" href="styles.3957ef0f3a2333d5e7bc.css">
		STYLES_CSS_PATH = LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF + buildPathForFile(listOfHashes, STYLES, CSS_FILE_EXT) +"'>";
		//<script src="vendor-es5.js" nomodule defer></script>
		VENDOR_ES5_JS_PATH = PATH_START + buildPathForFile(listOfHashes, VENDOR_ES5, JS_FILE_EXT) + PATH_END;
		//<script src="vendor-es2015.js" type="module"></script>
		VENDOR_ES2015_JS_PATH = PATH_START + buildPathForFile(listOfHashes, VENDOR_ES2015, JS_FILE_EXT) + PATH_END;
		
		//<script src="runtime.d6c52737d4587c65265f.js" defer></script>
		//<script src="runtime.js" defer></script>
		RUNTIME_NOES_JS_PATH = PATH_START + buildPathForFile(listOfHashes, RUNTIME_NOES, JS_FILE_EXT) + PATH_END; 
		//<script src="polyfills.b47c9afb64f341416aed.js" defer></script>
		//<script src="polyfills.js" defer></script>
		POLLYFILLS_NOES_JS_PATH = PATH_START + buildPathForFile(listOfHashes, POLLYFILLS_NOES, JS_FILE_EXT) + PATH_END;
		//<script src="scripts.6b1c8fdab8293439cb43.js" defer></script>
		//<script src="scripts.js" defer></script>
		SCRIPTS_NOES_JS_PATH = PATH_START + buildPathForFile(listOfHashes, SCRIPTS_NOES, JS_FILE_EXT) + PATH_END;
		STYLES_NOES_JS_PATH = PATH_START + buildPathForFile(listOfHashes, STYLES_NOES, JS_FILE_EXT) + PATH_END;
		
		//<script src="main.c402fd848c8b1c9b9149.js" defer>
		//<script src="main.js" defer></script>
		MAIN_NOES_JS_PATH = PATH_START + buildPathForFile(listOfHashes, MAIN_NOES, JS_FILE_EXT) + PATH_END;
		//<script src="vendor.js" defer></script>
		VENDOR_NOES_JS_PATH = PATH_START + buildPathForFile(listOfHashes, VENDOR_NOES, JS_FILE_EXT) + PATH_END;

		listOfHashes.clear();
		listOfHashes = null;
		String buildNum = Version.getBuildNumber();
		String cryptoJSPath = FCCUI_CONTENT_LOCATION + "/assets/js/crypto/";
		String widgetJSPath = FCCUI_CONTENT_LOCATION + "/assets/js/widget/";
		String videoChatJSPath = FCCUI_CONTENT_LOCATION + "/assets/js/chat/";
		
		CRYPTO_HTML = PATH_START + cryptoJSPath + "rsa.js?" + buildNum + PATH_END
					+ PATH_START + cryptoJSPath + "jsbn.js?" + buildNum + PATH_END
					+ PATH_START + cryptoJSPath + "prng4.js?" + buildNum + PATH_END
					+ PATH_START + cryptoJSPath + "rng.js?" + buildNum + PATH_END;
		
		WIDGET_HTML = PATH_START + widgetJSPath + "fcmwidget.js?" + buildNum + PATH_END;
		
		VIDEO_CHAT = PATH_START + videoChatJSPath + "videoChat.js?" + buildNum + PATH_END;
		
		CSS_VAR_PONYFILL_CDN = PATH_START + PONYFILL_CDN + "css-vars-ponyfill@2.js?" + buildNum + PATH_END;
		
		try {
			Class technicalResourceProvider = Class.forName("com.misys.portal.common.resources.TechnicalResourceProvider");
			angularProductScreens = new ArrayList<>();
			for (String strProduct: JetspeedResources.getStringAsArray(JetspeedResources.ANGULAR_PRODUCTS)) {
				if(!strProduct.equals("FT") && !strProduct.equals("BG") && !strProduct.equals("BR") && !strProduct.equals("BK") && !BusinessCodes.N001_SE.equals(strProduct)) {
					angularProductScreens.add(technicalResourceProvider.getDeclaredField(strProduct + "_SCREEN").get(null).toString());
				}
			}
		} catch(Exception ex) {
			LOG.debug(ex.getMessage());
		}
	}

	/**
	 * 
	 */
	private UXUtils() {
	}

	/**
	 * @param productCode
	 * @param companyId
	 * @return
	 * @throws GTPException
	 */
	public static boolean isAngularProductUrl(String productCode, String subProductCode, Integer companyId) throws GTPException {
		GTPCompany company = GTPSecurity.getCompany(companyId);
		boolean isModernDashboard = false;
		if(Objects.nonNull(company.getDashboard_screen_type())) {
			isModernDashboard = company.getDashboard_screen_type().equals(BusinessCodes.N446_MODERN_UX_DASHBOARD);
		}
		List<String> availableProducts = DefaultResourceProvider.ANGULAR_PRODUCTS;
		List<String> availableSubProducts = DefaultResourceProvider.ANGULAR_SUB_PRODUCTS;
		boolean isAngularProduct = availableProducts.contains(productCode);
		boolean isAngularSubProduct = availableSubProducts.contains(subProductCode);
		if(StringUtils.isBlank(subProductCode)) {
			return DefaultResourceProvider.ANGULAR_HOMEPAGE && isModernDashboard && isAngularProduct;
		} else {
			return DefaultResourceProvider.ANGULAR_HOMEPAGE && isModernDashboard && isAngularProduct && isAngularSubProduct;
		}
		
	}
	
	/**
	 * @throws GTPException  
	 */
	public static boolean isAngularProductUrlCheck(String productCode, String subProductCode, Integer companyId) throws GTPException {
		List<String> availableProducts = DefaultResourceProvider.ANGULAR_PRODUCTS;
		List<String> availableSubProducts = DefaultResourceProvider.ANGULAR_SUB_PRODUCTS;
		boolean isAngularProduct = availableProducts.contains(productCode);
		boolean isAngularSubProduct = availableSubProducts.contains(subProductCode);
		if(StringUtils.isBlank(subProductCode)) {
			return DefaultResourceProvider.ANGULAR_HOMEPAGE && isAngularProduct;
		} else {
			return DefaultResourceProvider.ANGULAR_HOMEPAGE && isAngularProduct && isAngularSubProduct;
		}
	}
	
	/**
	 * @throws GTPException  
	 */
	public static boolean approvePermissionExist(String productCode, String subProductCode) throws GTPException {
		List<String> availableProducts = DefaultResourceProvider.PRODUCTS_APPROVE_PERMISSION;
		List<String> availableSubProducts = DefaultResourceProvider.SUB_PRODUCTS_APPROVE_PERMISSION;
		boolean productHasPermission = availableProducts.contains(productCode);
		boolean subProductHasPermission = availableSubProducts.contains(subProductCode);
		if(StringUtils.isBlank(subProductCode)) {
			return productHasPermission;
		} else {
			return productHasPermission && subProductHasPermission;
		}
	}
	

	/**
	 * @param listOfHashes
	 * @param fileName
	 * @param fileExtension
	 * @return
	 */
	private static String buildPathForFile(Map<String, String> listOfHashes, String fileName, String fileExtension) {
		String strHash = listOfHashes.get(fileName);
		if (StringUtils.isNotBlank(strHash) && strHash.length() > 1) {
			return getPathForFileWithHash(strHash, fileName, fileExtension);
		} else {
			return getPathForFileWithBuildNumber(fileName, fileExtension);
		}
	}

	/**
	 * Returns the angular style hash file path
	 * 
	 * @param hash
	 * @param fileName
	 * @param fileExtension
	 * @return
	 */
	private static String getPathForFileWithHash(String hash, String fileName, String fileExtension) {
		if (StringUtils.isNotBlank(hash)) {
			// Returns the angular style file with hash included
			// for e.g. /content/FCCUI/runtime-es2015.5ff103b3dfbd528f0fe8.js
			return new StringBuilder().append(EngineContext.getContextPath())
					.append(URLAliasesResourceProvider.UXUI_CONTENT_LOCATION).append("/").append(fileName).append(hash)
					.append(fileExtension).toString();
		}
		return "";
	}

	/**
	 * Returns the angular style hash file path
	 * 
	 * @param hash
	 * @param fileName
	 * @param fileExtension
	 * @return
	 */
	private static String getPathForFileWithBuildNumber(String fileName, String fileExtension) {
		String buildNum = Version.getBuildNumber();
		if (StringUtils.isNotBlank(buildNum)) {
			// Returns the normal file with build number appended
			// for e.g. /content/FCCUI/runtime-es2015.js?570
			return new StringBuilder().append(EngineContext.getContextPath())
					.append(URLAliasesResourceProvider.UXUI_CONTENT_LOCATION).append("/")
					.append(fileName.substring(0, fileName.length() - 1)).append(fileExtension).append("?")
					.append(buildNum).toString();
		}
		return "";
	}

	/**
	 * Returns the angular style hash from the given file name and file extension
	 * inputs from the index.html for e.g. runtime-es2015.5ff103b3dfbd528f0fe8.js if
	 * there is no hash then returns empty string.
	 * 
	 * @param strIndexFileContent
	 * @param fileName
	 * @param fileExtension
	 * @return
	 */
	private static final String retrieveHash(String strIndexFileContent, String fileName, String fileExtension) {
		String strRet = "";
		try {
			strRet = (strIndexFileContent.contains(fileName)
					? strIndexFileContent.substring(strIndexFileContent.indexOf(fileName) + fileName.length(),
							strIndexFileContent.indexOf(fileExtension, strIndexFileContent.indexOf(fileName)))
					: "");
			if (LOG.isDebugEnabled()) {
				LOG.debug(String.format("HASH value for the fileName %s with fileExtension %s is  %s ", fileName,
						fileExtension, strRet));
			}
		} catch (Exception ex) {
			LOG.debug(ex.getMessage());
		}
		return strRet;
	}

	/**
	 * Returns if the browser is modern browser or not (IE/Opera)
	 * 
	 * @param data
	 * @return
	 */
	public static boolean isLegacyBrowser(RunData data) {
		try
		{
			final String userAgent = data.getRequest().getHeader("User-Agent");
			return ((userAgent.indexOf("MSIE") != -1) || (userAgent.indexOf("Opera") != -1)
					|| (userAgent.indexOf("Trident") != -1));
		}
		catch (Exception e)
		{
			return false;
		}
	}

	/**
	 * @param dataContextPath
	 * @param data
	 * @param user
	 * @return
	 */
	private static String getStyleCSS(String subdmoainCSSThemeFolder) {
		if(DefaultResourceProvider.SUBDOMAIN_ANGULAR) {
			return UXUtils.STYLES_CSS_PATH;
		} else if (DefaultResourceProvider.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED) {
			if (PRODUCTION_MODE.equals(DOJO_DEBUG_MODE)) {
				return LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF + EngineContext.getContextPath() + SUB_DOMAIN_THEME_FOLDER_PROD + subdmoainCSSThemeFolder
						+ FORWARD_SLASH + "styles.css?" + Version.getBuildNumber() + "'/>";
			} else {
				return LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF + EngineContext.getContextPath() + SUB_DOMAIN_THEME_FOLDER + subdmoainCSSThemeFolder
						+ FORWARD_SLASH + "styles.css?" + Version.getBuildNumber()+ "'/>";
			}
		} else {
			return UXUtils.STYLES_CSS_PATH;
		}
	}


	/**
	 * @param data
	 * @param subDomainThemeFolderName
	 * @param dojoAngularLang
	 * @param isUserLoggedIn
	 * @return
	 */
	public static String buildAngularHomeHtml(RunData data, String subDomainThemeFolderName, String dojoAngularLang, boolean isUserLoggedIn ) {
		GTPUser user = (GTPUser) data.getUser();
		String userCompanyType = user.getCompanyType();
		String screenName = data.getParameters().getString(TechnicalResourceProvider.SCREEN);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_KEY);

		boolean isLoggedInUserBank = GTPSecurity.isBank(user);
		String dashboardUrl = JetspeedResources.getString("global.dashboard.url");
		String globalDashboard = EngineContext.getServletPath() + '#' + dashboardUrl;
		String stylesjs = null;
		String vendorjs = null;
		String stylescss = null; 
		String runtimejs = null;
		String polyfillsjs = null;
		String scriptsjs = null; 
		String mainjs = null;
		String strHtml = null; 
		Boolean insighstPage=false;
		if(data.getSession().getAttribute(Utils.INSIGHTS_PAGE)!=null){
			insighstPage = (Boolean)data.getSession().getAttribute(Utils.INSIGHTS_PAGE);
		}
		
		if(LATEST_NON_ES_BUILDS) {
			runtimejs = RUNTIME_NOES_JS_PATH;
			polyfillsjs = POLLYFILLS_NOES_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			else
			{
				stylesjs = STYLES_NOES_JS_PATH;
				scriptsjs = SCRIPTS_NOES_JS_PATH;
				vendorjs = VENDOR_NOES_JS_PATH;
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			mainjs = MAIN_NOES_JS_PATH;			
			
		} else  if (isLegacyBrowser(data)) {
			runtimejs = RUNTIME_ES5_JS_PATH;
			polyfillsjs = POLLYFILLS_ES5_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			else
			{
				stylesjs = STYLES_ES5_JS_PATH;
				vendorjs = VENDOR_ES5_JS_PATH;
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			mainjs = MAIN_ES5_JS_PATH;
		}
		else
		{
			runtimejs = RUNTIME_NOES_JS_PATH;
			polyfillsjs = POLLYFILLS_NOES_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			else
			{
				stylesjs = STYLES_NOES_JS_PATH;
				scriptsjs = SCRIPTS_NOES_JS_PATH;
				vendorjs = VENDOR_NOES_JS_PATH;
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			mainjs = MAIN_NOES_JS_PATH;
		}
		
		strHtml = getHeadPartOfAngularHTML(data, dojoAngularLang, stylescss);
		
		if (BusinessCodes.N010_BANK_GROUP.equals(userCompanyType) || BusinessCodes.N010_BANK.equals(userCompanyType)){
			strHtml+= ";var SYSTEM_FEATURE_TYPE='" + TechnicalResourceProvider.BSF_SCREEN + "'";

			strHtml += ";var elementIds = ['GTPRootPortlet', 'MenuBuilder'];";
			strHtml += "elementIds.forEach(function(id) { setTimeout(function() { var ele = document.getElementById(id); if (ele) { ele.style.display = ''; } }, 2000); });";
		}
		else if ((BusinessCodes.N010_CUSTOMER.equals(userCompanyType)
				|| BusinessCodes.N010_COUNTERPARTY.equals(userCompanyType))
				&& TechnicalResourceProvider.CSF_SCREEN.equals(screenName)
				&& ("ALERT_MAINTENANCE".equals(option) ||
						BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC.equals(option) || 
						BindingCodesResourceProvider.OPTION_BENEFICIARY_UPLOAD_MC.equals(option) 
						|| BindingCodesResourceProvider.OPTION_EXTERNAL_ACCOUNT_MC.equals(option) || BindingCodesResourceProvider.OPTION_MT940_FILE_UPLOAD_MC.equals(option)))
		{
			strHtml+= ";var SYSTEM_FEATURE_TYPE='" + TechnicalResourceProvider.CSF_SCREEN + "'";
		}
		else if (!insighstPage && !isLoggedInUserBank) {
			strHtml+= ";var GLOBAL_DASHBOARD='" + globalDashboard + "'";
		}
		strHtml+= ";var LOGIN_USER_COMPANY_TYPE='" + user.getCompanyType() + "'";
		
		strHtml +=";</script></head>";

		strHtml = strHtml + getBodyPartOfAngularHtml(runtimejs, polyfillsjs, stylesjs, scriptsjs, vendorjs, mainjs, true);		
		
		return strHtml;
	}

	private static final String PRIMEICONS_CSS_PATH = LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF
			+ FCCUI_CONTENT_LOCATION +"/assets/primeicons.css?" + Version.getBuildNumber()
			+ "'/>";

	private static final String JS_SCRIPT_ONE = "<script>document.getElementsByClassName('header')[0] ? document.getElementsByClassName('header')[0].style.display = 'none' : '';</script>";
	
	

	private static final String FONT_AWESOME_CSS_PATH = LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF
			+ FCCUI_CONTENT_LOCATION +"/assets/font-awesome/font-awesome-all.css?"
			+ Version.getBuildNumber() + "'/>";

	private static final String JS_SCRIPT_TWO = "var CONTEXT_PATH='" + EngineContext.getContextPath() + "'"
			+ ";var SERVLET_NAME=" + "'" + EngineContext.getServletPath() + "'" + ";var RESTPORTAL_NAME=" + "'/"
			+ JetspeedResources.getString(JetspeedResources.RESTPORTAL_NAME, RESTPORTAL) + "'";

	/**
	 * @param data
	 * @param dojoAngularLang
	 * @param stylecss
	 * @return
	 */
	private static String getHeadPartOfAngularHTML(RunData data, String dojoAngularLang, String stylecss) {

		return "<html><head><meta charset='utf-8'><base href=''/>" + PRIMEICONS_CSS_PATH
				+ stylecss
				+ (GTPSecurity.isCustomer(data) ? JS_SCRIPT_ONE : "") + FONT_AWESOME_CSS_PATH + CSS_VAR_PONYFILL_CDN + "<script>" + JS_SCRIPT_TWO + ";var DOJO_ANGULAR_LANGUAGE= "
				+ "'"
				+ (data.getParameters().getString(DOJO_ANGULAR_LANGUAGE) != null
						? data.getParameters().getString(DOJO_ANGULAR_LANGUAGE)
						: dojoAngularLang)
				+ "'";
	}
	
	private static final String JS_SCRIPT_LOGIN_ONE = "<script>document.getElementsByTagName('app-root')[0].style.display = 'block';</script>";
	
	/**
	 * @param data
	 * @param stylescss
	 * @param dojoLogoutCheck
	 * @param nextScreen
	 * @param siteKey 
	 * @param siteKey
	 * @param captchaVersion
	 * @return
	 */
	private static String getHeadPartOfAngularLogin(String stylescss, String dojoLogoutCheck, String nextScreen, String siteKey) { 
		return "<html><head><meta charset='utf-8'><base href='" + EngineContext.getContextPath() + DefaultResourceProvider.ANGULAR_SERVLET_URLPATTERN +"'/>" 
				+ PRIMEICONS_CSS_PATH
				+ stylescss
				+ JS_SCRIPT_ONE 
				+ JS_SCRIPT_LOGIN_ONE
				+ FONT_AWESOME_CSS_PATH 
				// + CSS_VAR_PONYFILL_CDN
				+ "<script>var CONTEXT_PATH="+"'"+ EngineContext.getContextPath() +"'" +";var LOGOUT_CHECK="+"'"+ dojoLogoutCheck +"'" +";"
				+ "var SERVLET_NAME="+"'"+ EngineContext.getServletPath() +"';"	
				+ "var RESTPORTAL_NAME="+"'/"+ JetspeedResources.getString(JetspeedResources.RESTPORTAL_NAME, RESTPORTAL) +"';"
				+ "var NEXT_SCREEN= "+ "'"+ SecurityUtils.encodeJavaScript(nextScreen) + "'" + ";var SITE_KEY= "+ "'"+ siteKey + "'" 
				+ ";var CAPTCHA_VERSION= "+ "'"+ DefaultResourceProvider.CAPTCHA_VERSION + "'" + ";</script>"
				+ "</head>";
	}

	/**
	 * @param runtimejs
	 * @param polyfillsjs
	 * @param stylesjs
	 * @param vendorjs
	 * @param mainjs
	 * @return
	 */
	private static String getBodyPartOfAngularHtml(String runtimejs, String polyfillsjs, String stylesjs, String scriptsjs, 
			String vendorjs, String mainjs, boolean isUserLoggedIn) {
		String scripts = scriptsjs != null ? scriptsjs : TechnicalResourceProvider.EMPTY_STRING;
		return "<body><app-root></app-root>"
				+ (DefaultResourceProvider.ENABLE_CLIENT_SIDE_ENCRYPTION ? CRYPTO_HTML : "") 
				+ (isUserLoggedIn ? (WIDGET_HTML+VIDEO_CHAT) : "")
				+ runtimejs 
				+ polyfillsjs 
				+ (!DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE ? 
						stylesjs + vendorjs + scripts
						: "")
				+ mainjs 
				+ "</body></html>";
	}
	
	/**
	 * @param data
	 * @param subDomainThemeFolderName
	 * @param dojoLogoutCheck
	 * @param nextScreen
	 * @param siteKey
	 * @param captchaVersion
	 * @return
	 */
	public static String buildLoginPageAngularHTML(RunData data, String subDomainThemeFolderName, String dojoLogoutCheck, String nextScreen, String siteKey, int captchaVersion) {
		String runtimejs = null;
		String polyfillsjs = null;
		String stylesjs = null;
		String stylescss = null; 
		String vendorjs = null;
		String mainjs = null; 
		String scriptsjs = null; 
		if(LATEST_NON_ES_BUILDS) {
			runtimejs = RUNTIME_NOES_JS_PATH;
			polyfillsjs = POLLYFILLS_NOES_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			else
			{
				stylesjs = STYLES_NOES_JS_PATH; 
				scriptsjs = SCRIPTS_NOES_JS_PATH;
				vendorjs = VENDOR_NOES_JS_PATH;
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			mainjs = MAIN_NOES_JS_PATH;			
			
		}else if (isLegacyBrowser(data)) {
			runtimejs = RUNTIME_ES5_JS_PATH;
			polyfillsjs = POLLYFILLS_ES5_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylescss = getStyleCSS(subDomainThemeFolderName);
			} else {
				stylesjs = STYLES_ES5_JS_PATH;
				vendorjs = VENDOR_ES5_JS_PATH;
			}
			mainjs = MAIN_ES5_JS_PATH;
		}
		else
		{
			runtimejs = RUNTIME_NOES_JS_PATH;
			polyfillsjs = POLLYFILLS_NOES_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			else
			{
				stylesjs = STYLES_NOES_JS_PATH; 
				scriptsjs = SCRIPTS_NOES_JS_PATH;
				vendorjs = VENDOR_NOES_JS_PATH;
				stylescss = getStyleCSS(subDomainThemeFolderName);
			}
			mainjs = MAIN_NOES_JS_PATH;
		}	
		
		String strHtml = getHeadPartOfAngularLogin(stylescss, dojoLogoutCheck, nextScreen, siteKey);
		strHtml = strHtml + getBodyPartOfAngularHtml(runtimejs, polyfillsjs, stylesjs, scriptsjs, vendorjs, mainjs, false);
		return strHtml; 
	}
	
	private static final String VIEW_PORT = "<meta name=''viewport' content=''width=device-width, initial-scale=1'>";
	private static final String FAV_ICON = "<link rel='icon' type='image/x-icon' href='favicon.ico'>";
	//<link rel="stylesheet" href="$contextPath/content/js/misys/themes/modern/angular_override.css?$buildNum"/>
	private static final String ANGULAR_OVERRIDES_CSS_PATH = (PRODUCTION_MODE.equals(DOJO_DEBUG_MODE))  
			? LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF + EngineContext.getContextPath() + "/content/js/misys/themes/"+DefaultResourceProvider.FCCUI_DOJO_CSS_THEME+"/angular_override.css?" + Version.getBuildNumber() +"'>"
			: LINK_REL_STYLESHEET_TYPE_TEXT_CSS_HREF + EngineContext.getContextPath() + "/content/js-src/misys/themes/"+DefaultResourceProvider.FCCUI_DOJO_CSS_THEME+"/angular_override.css?" + Version.getBuildNumber() +"'>";
	private static final String HEADER_JS_ONE = "<script>" 
			+ "dontShowAngularFooterComponent = true; "
			+ "window.dontShowRouter=true;"
			+ "window.dontShowAngularFooterComponent=true;"
			+ "window.CONTEXT_PATH='" + EngineContext.getContextPath() + "';"
			+ "window.SERVLET_NAME='" + EngineContext.getServletPath() + "';"
			+ "window.RESTPORTAL_NAME='/" + JetspeedResources.getString(JetspeedResources.RESTPORTAL_NAME, RESTPORTAL) + "';"
			+ "</script>";
	private static final String COMMON_HEADER_HTML_HEADER_PART = VIEW_PORT + FAV_ICON + PRIMEICONS_CSS_PATH
	   +  STYLES_CSS_PATH
	   + ANGULAR_OVERRIDES_CSS_PATH + FONT_AWESOME_CSS_PATH + "<body>" + HEADER_JS_ONE;
			
	private static final String ZONE_SCRIPT_STATEMENT="<script>__Zone_enable_cross_context_check = true;</script>";
	
	/**
	 * @return
	 */
	public static String buildCommonHeaderHTML(RunData data) {
		String runtimejs = null;
		String polyfillsjs = null;
		String stylesjs = null;
		String vendorjs = null;
		String mainjs = null; 
		String strHtml = null; 
		String scriptsjs = null; 
		if(LATEST_NON_ES_BUILDS) {
			runtimejs = RUNTIME_NOES_JS_PATH;
			polyfillsjs = POLLYFILLS_NOES_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylesjs = getStyleCSS("");
			} else {
				stylesjs = STYLES_NOES_JS_PATH;
				scriptsjs = SCRIPTS_NOES_JS_PATH;
				vendorjs = VENDOR_NOES_JS_PATH;
			}
			mainjs = MAIN_NOES_JS_PATH;			
		}else if (isLegacyBrowser(data))
		{
			runtimejs = RUNTIME_ES5_JS_PATH;
			polyfillsjs = POLLYFILLS_ES5_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylesjs = getStyleCSS("");
			} else {
				stylesjs = STYLES_ES5_JS_PATH;
				vendorjs = VENDOR_ES5_JS_PATH;
			}
			mainjs = MAIN_ES5_JS_PATH;
		}
		else
		{
			runtimejs = RUNTIME_NOES_JS_PATH;
			polyfillsjs = POLLYFILLS_NOES_JS_PATH;
			if (DefaultResourceProvider.FCCUI_ANGULAR_PROD_MODE)
			{
				stylesjs = getStyleCSS("");
			} else {
				stylesjs = STYLES_NOES_JS_PATH;
				scriptsjs = SCRIPTS_NOES_JS_PATH;
				vendorjs = VENDOR_NOES_JS_PATH;
			}
			mainjs = MAIN_NOES_JS_PATH;	
		}
		strHtml=  COMMON_HEADER_HTML_HEADER_PART 
				+ (isLegacyBrowser(data) ? ZONE_SCRIPT_STATEMENT : "")
				+ "<app-root></app-root>";
		return strHtml + getBodyPartOfAngularHtml(runtimejs, polyfillsjs, stylesjs, scriptsjs, vendorjs, mainjs, true);
		
	}
	
	/**
	 * @param data
	 * @param gtpUser
	 * @return
	 */
	public static String getSubdomianCssThemeFolder(RunData data, GTPUser gtpUser)
	{
		String subdomainname = ""; 
		if (DefaultResourceProvider.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED) 
		{
			try {
				subdomainname = Utils.getSubdomianTheme(PatternCompileUtils.getSubDomainName(data.getServerName()),
						gtpUser,gtpUser.hasLoggedIn());
				if (subdomainname != null) {
					return subdomainname;
				} else {
					return ""; 
				}
			} catch (GTPException e) {
				LOG.error("Subdomain return null theme name");
			}
		}
		return subdomainname; 

	}
	
	public static Div setAngularConfig(RunData data) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();		
		GTPCompany company = GTPSecurity.getCompany(user.getCompanyId());
		boolean isClassicDashboard = false;
		if(Objects.nonNull(company.getDashboard_screen_type()) && DefaultResourceProvider.ENABLE_UXADDON) {
			isClassicDashboard = company.getDashboard_screen_type().equals(BusinessCodes.N446_CLASSIC_UX_DASHBOARD);
		}
		
		Div scripts = new Div();
		String angularProducts = DefaultResourceProvider.getResource("ANGULAR_PRODUCTS");
		boolean isFirst = true;
		
		if (("FundTransferScreen").equals(data.getParameters().getString("screen")))
		{
			String[] strAngularProdArray = angularProducts.replace("[", "").replace("]", "").split(",");
			
			for(int iAngularProd = 0; iAngularProd < strAngularProdArray.length; iAngularProd++) {
			    if (!isFirst)
				{							
					if (!(strAngularProdArray[iAngularProd].contains(BusinessCodes.N001_FT)
							|| strAngularProdArray[iAngularProd].contains(BusinessCodes.N001_SE)))
					{
						angularProducts = angularProducts + "," + strAngularProdArray[iAngularProd];
					}
				}
				else
				{
					if (!(strAngularProdArray[iAngularProd].contains(BusinessCodes.N001_FT)
							|| strAngularProdArray[iAngularProd].contains(BusinessCodes.N001_SE)))
					{
						angularProducts = strAngularProdArray[iAngularProd];
						isFirst = false;
					}
				}			
			}
		}		
		
		scripts.addElement(
				"<script>"
				+ "dojo.ready(function(){"
				+ "misys._config = misys._config || {};"
				+ "dojo.mixin(misys._config, {"
				+ "fccuiEnabled : '"
				+ (isClassicDashboard?FALSE:DefaultResourceProvider.getResource("ANGULAR_HOMEPAGE"))
				+ "', swift2018Enabled : '"
				+ DefaultResourceProvider.isSwift2018Enabled()
				+ "', swift2019Enabled : '"
				+ DefaultResourceProvider.isSwift2019Enabled()
				+ "', angularProducts : '"
				+ angularProducts
				+ "', restrictedangularproductcode : '"
				+ DefaultResourceProvider.getResource("RESTRICTED_ANGULAR_PRODUCTCODE")
				+ "', restrictedangularscreen : '"
				+ DefaultResourceProvider.getResource("RESTRICTED_ANGULAR_SCREEN")
				+ "', angularSubProducts : '"
				+ DefaultResourceProvider.getResource("ANGULAR_SUB_PRODUCTS")
				+ "', angularCashSubProducts : '"
				+ getCashSubProductCodes()
				+ "', uxaddonEnabled: '"
				+ DefaultResourceProvider.getResource("ENABLE_UXADDON")
				+ "' }); "
				+ "}); "
				+ "</script>");
		return scripts;
	}

	public static Map dateFormatMap(String format)
	{
		Map<String, String> listOfFormat = new HashMap<>();
		List<String> availableLanguages = DefaultResourceProvider.AVAILABLE_LANGUAGES;

		for (String lan : availableLanguages)
		{
			listOfFormat.put(lan, Localization.getFormattedString(lan, format, null));
		}
		return listOfFormat;

	}
	
	public static List<String> getAngularProductScreens() {
		return angularProductScreens;
	}
	
	public static boolean isAngularHome(GTPUser user, RunData data) {
		boolean classicUXHomeCorporateCheck = false;
		GTPCompany company = null;
		boolean classicUXHome = false;
		boolean isClassicUXHome = false;
		try {
			if(DefaultResourceProvider.ANGULAR_HOMEPAGE && DefaultResourceProvider.ENABLE_UXADDON) {
			company = GTPSecurity.getCompany(user.getCompany());
			String dashboardScreenType = company.getDashboard_screen_type();
			if (BusinessCodes.N010_CUSTOMER.equalsIgnoreCase(user.getCompanyType())
					&& (StringUtils.isBlank(dashboardScreenType) || (StringUtils.isNotBlank(dashboardScreenType)
							&& BusinessCodes.N446_CLASSIC_UX_DASHBOARD.equalsIgnoreCase(dashboardScreenType)))) {
				classicUXHomeCorporateCheck = true;
			}
			if (BusinessCodes.N010_BANK.equalsIgnoreCase(user.getCompanyType())
					|| BusinessCodes.N010_BANK_GROUP.equalsIgnoreCase(user.getCompanyType())
					|| classicUXHomeCorporateCheck) {
				classicUXHome = true;
			}
			isClassicUXHome = (!(classicUXHome));
			if((StringUtils.isNotBlank(dashboardScreenType) && BusinessCodes.N446_MODERN_UX_DASHBOARD.equalsIgnoreCase(dashboardScreenType))) {
				isClassicUXHome =  true;
			}
		} else if(DefaultResourceProvider.ANGULAR_HOMEPAGE && !DefaultResourceProvider.ENABLE_UXADDON) {
			isClassicUXHome =  true;
		}
		} catch (CompanyNotFoundException e1) {
			LOG.error("Exception caught in Class - GTPHome, Method - doBuild() - Company not found", e1);
		} catch (GTPException e1) {
			LOG.error("Exception caught in Class - GTPHome, Method - doBuild()", e1);
		}

		return isClassicUXHome;
	}
	
	/**
	 * @param productCode
	 * @param companyId
	 * @return
	 * @throws GTPException
	 */
	public static boolean enableTabsForMakerChecker(String option, GTPUser user, String tabName) throws GTPException {
		
		boolean isMakerChecker = MAKER_CHECKER_ENABLED;
	    boolean isDualControlEnabled = CSFDualControlCheck.isDualControlEnabled(user);
	    boolean isMakerCheckerEnabled = isMakerChecker && isDualControlEnabled;
		List<String> angularMakerCheckerScreens = DefaultResourceProvider.ANGULAR_MAKER_CHECKER_SCREENS;
		if(StringUtils.isNotBlank(tabName) && StringUtils.isNotBlank(option) && angularMakerCheckerScreens!=null && angularMakerCheckerScreens.contains(option)) {
			if(isMakerChecker && isDualControlEnabled && Arrays.asList(MAKER_CHECKER_ENABLED_TABS).contains(tabName.substring(2))) {
				return true;
			}else if (!isMakerCheckerEnabled) {
				
				List<String> mutableDisabledTabsList = new ArrayList<>(Arrays.asList(MAKER_CHECKER_DISABLED_TABS));
				//Appending draft tab to disabled array ONLY for Bene and Statement Upload
				if (BENEFICIARY_FILE_UPLOAD_MC.equalsIgnoreCase(option) || MT940_FILE_UPLOAD_MC.equalsIgnoreCase(option)) {
					mutableDisabledTabsList.add(BindingCodesResourceProvider.DRAFT_TAB);
				}
				
				if( mutableDisabledTabsList.contains(tabName.substring(2))){
					return false;
				}
				return true;
			}
		}
		return true;
		
	}
	
	public static boolean isNewUXEnabled(String product) {
		return DefaultResourceProvider.ANGULAR_HOMEPAGE && DefaultResourceProvider.ANGULAR_PRODUCTS.contains(product);
	}
	
	public static boolean isMakerCheckerScreen(String option)  {
		boolean isMakerCheckerScreen = false;
		List<String> angularMakerCheckerScreens = DefaultResourceProvider.ANGULAR_MAKER_CHECKER_SCREENS;
		if(StringUtils.isNotBlank(option) && angularMakerCheckerScreens.contains(option)) {
			isMakerCheckerScreen = true;
		}
		return isMakerCheckerScreen;
	}
	
	public static boolean isAdminProduct(String productCode) {
		boolean isAdminProduct = false;
		List<String> adminProducts = DefaultResourceProvider.ADMIN_PRODUCT_CODES;
		if(StringUtils.isNotBlank(productCode) && adminProducts.contains(productCode)) {
			isAdminProduct = true;
		}
		return isAdminProduct;
	}
	
	/**
	 * To decrypt the encoded key
	 */
	public static String decryptSecretKey(String encrptedSecret) {		
		LOG.debug("Entered GTPLoginScreen.decryptSecretKey() ... ");
		String decryptedValue = "";
		try {
			KeyStore keyStore = KeyStore.getInstance("JCEKS");
			loadKeystore(keyStore);
			KeyStore.PasswordProtection keyPassword = new KeyStore.PasswordProtection(
					DefaultResourceProvider.OIDC_SSO_ENCRYPTION_KEYENTRY_PSWD.toCharArray());
			KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStore.getEntry(
					DefaultResourceProvider.OIDC_SSO_ENCRYPTION_KEYENTRY_ALIAS,keyPassword);
			Key pKey = privateKeyEntry.getPrivateKey();
			
			byte[] bytes = java.util.Base64.getDecoder().decode(encrptedSecret);
			Cipher decriptCipher = Cipher.getInstance(pKey.getAlgorithm());
			decriptCipher.init(Cipher.DECRYPT_MODE, pKey);
			decryptedValue =  new String(decriptCipher.doFinal(bytes), StandardCharsets.UTF_8);
		} catch(Exception e) {
			LOG.error("Exception occurred in decryption of key "+e.getMessage());
		}
		LOG.debug("Exit GTPLoginScreen.decryptSecretKey() ...");		
		return decryptedValue;
	}
	
	private static void loadKeystore(KeyStore keyStore)
	{
		LOG.debug("Enter GTPLoginScreen.loadKeystore");
		try (FileInputStream fis = new FileInputStream(DefaultResourceProvider.OIDC_SSO_ENCRYPTION_KEYSTORE_LOCATION)) {
			keyStore.load(fis,DefaultResourceProvider.OIDC_SSO_ENCRYPTION_KEYSTORE_PSWD.toCharArray());
		} catch (Exception e) {
			LOG.error("Exception occurred in keystore loading");
			if(LOG.isDebugEnabled())
			{
				LOG.debug("Exception occurred in keystore loading",e);
			}
		}
		LOG.debug("Exit GTPLoginScreen.loadKeystore");
	}
	public static boolean isMakerCheckerCompanySame(RunData data, String operation, Integer makerId,
			Integer checkerId) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		if (COMPANY_SAME_OPERATION.equals(operation))
		{
			GTPUser maker = com.misys.portal.common.tools.Utils.retrieveUserData(makerId);
			if (null == maker)
			{
				throw new GTPException("Customer User Account: Maker Unknown");
			}
			if (user.getCompanyId() == maker.getCompanyId())
			{
				return true;
			}
		}
		else if (BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES.equals(operation)
				|| BindingCodesResourceProvider.OPERATION_MODIFY_DRAFT_FEATURES.equals(operation)
					|| BindingCodesResourceProvider.OPERATION_MODIFY_AWAITING_FEATURES.equals(operation))
		{
			GTPUser maker = com.misys.portal.common.tools.Utils.retrieveUserData(makerId);
			if (null == maker)
			{
				throw new GTPException("Customer User Account: Maker Unknown");
			}
			if (user.getCompanyId() == maker.getCompanyId())
			{
				return true;
			}
		}
		else if (BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES.equals(operation)
				|| BindingCodesResourceProvider.OPERATION_MAKER_SAVE_FEATURES.equals(operation))
		{
			GTPUser checker = com.misys.portal.common.tools.Utils.retrieveUserData(checkerId);
			if (null == checker)
			{
				throw new GTPException("Customer User Account: checker Unknown");
			}
			if (user.getCompanyId() == checker.getCompanyId())
			{
				return true;
			}
		}
		else if (BindingCodesResourceProvider.OPERATION_CHECK_FEATURES.equals(operation)
				|| BindingCodesResourceProvider.OPERATION_RETURN_FEATURES.equals(operation)
					|| BindingCodesResourceProvider.OPERATION_REVERT_FEATURES.equals(operation)
					|| BindingCodesResourceProvider.OPERATION_APPROVE_FEATURES.equals(operation))
		{
			GTPUser maker = com.misys.portal.common.tools.Utils.retrieveUserData(makerId);
			if (null == maker)
			{
				throw new GTPException("Customer User Account: Maker Unknown");
			}
			if (user.getCompanyId() == maker.getCompanyId())
			{
				return true;
			}
		}
		return false;
	}
	
	public static String getLockedStatusMessage(RunData data, String context)
	{
		GTPUser loggedInUser = (GTPUser) data.getUser();
		String language = loggedInUser.getLanguage();
		if (GTPSecurity.isCustomer(data))
		{
			if (context.equals(BusinessCodes.N010_BANK))
			{
				return Localization.getGTPString(language, LOCKED_BY_BANK);
			}
			if (context.equals(BusinessCodes.N010_BANK_GROUP))
			{
				return Localization.getGTPString(language, LOCKED_BY_BANK_GRP);
			}
		}
		if (GTPSecurity.isGroup(data))
		{
			if (context.equals(BusinessCodes.N010_BANK))
			{
				return Localization.getGTPString(language, LOCKED_BY_BANK);
			}
			else if (context.equals(BusinessCodes.N010_CUSTOMER))
			{
				return Localization.getGTPString(language, LOCKED_BY_CUSTOMER);
			}
		}
		if (GTPSecurity.isBank(data))
		{
			if (context.equals(BusinessCodes.N010_BANK_GROUP))
			{
				return Localization.getGTPString(language, LOCKED_BY_BANK_GRP);
			}
			else if (context.equals(BusinessCodes.N010_CUSTOMER))
			{
				return Localization.getGTPString(language, LOCKED_BY_CUSTOMER);
			}
		}
		return "";
	}

	
	/**
	 * Returns the configuration for number of Conversation History Objects to be stored
	 * @param compId
	 * @param abbvname
	 * @return
	 * @throws GTPException
	 */
	public static int getMaxNumberOfConfiguredObjects(Integer compId, String abbvname) throws GTPException{
		int numberOfConvHistObjects = 0;
		try {
			ParameterKey paramKeys = new ParameterKey();
			paramKeys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
			paramKeys.setCompany_id(compId);
			paramKeys.setParm_id(Parameters.MAX_CONVERSATION_HISTORY_OBJECTS);
			paramKeys.addKey(ParameterKey.PARAMETER_KEY_1, abbvname);
		
			List<ParameterData> paramDataList= ParameterData.retrieveBestMatchParameterSetFromCache(paramKeys);
			if (!paramDataList.isEmpty()) {
				
				numberOfConvHistObjects = Integer.valueOf(paramDataList.get(0).getData(ParameterData.PARAMETER_DATA_1));
				return numberOfConvHistObjects;
			}
		} catch (GTPException e) {
			LOG.error("Error while fetching param data for 855 from cache ", e);
		}
		return DEFAULT_CONV_HISTORY_OBJECTS;
	}
	
	public static boolean isSystemFeaturesProduct(String category, String otherId) {
		if (null != category && !category.equals("undefined") &&
				null != otherId && !otherId.equals("undefined") &&
				StringUtils.isNotBlank(category) && 
				StringUtils.isNotBlank(otherId) && TechnicalResourceProvider.CATEGORY_CSF.equalsIgnoreCase(category)) {
			return true;
		}
		return false;
	}
	
	//Regex pattern validation for template name
	public static boolean isValidTemplateName(String templateName) {
		return Pattern
				.compile(TEMPLATE_NAME_REGEX)
				.matcher(templateName)
				.matches();	
	}
	
	/**
	 * Retrieves a combined list of cash subproduct codes from BulkMapper and ProductCashBuilder.
	 *
	 * @return List<String> - A list of cash subproduct codes.
	 * @throws GTPException - If there is an error retrieving the subproduct codes.
	 */
	public static List<String> getCashSubProductCodes() throws GTPException {
	    List<String> cashSubProductCodes = new ArrayList<>();
	    try {
	        // Retrieve subproduct codes from BulkMapper
	        cashSubProductCodes.addAll(BulkMapper.getAllCashBulkSubproductCodes());

	        // Retrieve subproduct codes from ProductCashBuilder
	        ProductCashBuilder productCashBuilder = new ProductCashBuilder();
	        Map<String, List<String>> subProductCodesMap = productCashBuilder.getSubProductCodes();
	        if (subProductCodesMap.containsKey(BusinessCodes.N001_FT)) {
	            cashSubProductCodes.addAll(subProductCodesMap.get(BusinessCodes.N001_FT));
	        }
	    } catch (InstantiationException e) {
	        throw new GTPException("Error instantiating ProductCashBuilder", e);
	    }
	    return cashSubProductCodes;
	}

	
}
