package com.misys.portal.common.layouts;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.Head;
import org.apache.ecs.html.Link;
import org.apache.ecs.html.Meta;
import org.apache.ecs.html.P;
import org.apache.ecs.html.Script;
import org.apache.turbine.Turbine;
import org.apache.turbine.modules.Layout;
import org.apache.turbine.modules.NavigationLoader;
import org.apache.turbine.modules.ScreenLoader;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.Version;
import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.GTPApplicationData;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.PatternCompileUtils;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.DefaultGTPRunData;

/**
 * Base class for the general layout of all non-popup pages. This layout class is used by the Home page
 * (both secure and insecure) and its methods are overridden by other layout classes. In
 * <em>initHTMLPage</em>, we initialise the main HTML page by
 * <ol>
 * <li>Setting the HTMl 4.01 Strict doctype;</li>
 * <li>Setting the Charset;</li>
 * <li>Setting the top and bottom navigation;</li>
 * <li>Setting the main content;</li>
 * <li>Displaying any messages.</li>
 * </ol>
 * In <em>setCommonPageHeader</em>, we setup the CSS and JS imports, initialise Dojo and add any required
 * JS parameters into the page. Thus we
 * <ol>
 * <li></li>
 * </ol>
 *
 * @author Flynnc
 */
public class DefaultGTPLayout extends Layout
{
	protected static final String BROWSER_CACHE = "browser.cache";

	protected static final String CSS_TYPE = "text/css";

	protected static final String CHARSET_PREAMBLE = "text/html;charset=";

	protected static final String DOJO_TYPE_ATTRIBUTE = "dojoType";

	protected static final String PAGETYPE_KEY = "PAGETYPE";

	protected static final String POPUP_PAGE = "POPUP";

	protected static final String OVERLAY_PAGE = "OVERLAY";

	protected static final String HELP_POPUP_PAGE = "HELP_POPUP";

	protected static final String HOME_PAGE = "HOME";

	protected static final String FORWARD_SLASH = "/";

	protected static final String USER_THEME_KEY = "theme_key";

	protected static final String USER_NAVIGATIONS_KEY = "navigations_key";

	protected static final String DEBUG_ALL_MODE = "DEBUG_ALL";

	protected static final String PRODUCTION_MODE = "PROD";

	protected static final String DEBUG_MODE = "DEBUG";

	protected static final String MEDIA_SCREEN = "screen";

	protected static final String MEDIA_PRINT = "print";
	
	/** The default header class used in HTML pages. */
	protected static final String HEAD = JetspeedResources.getString(JetspeedResources.DEFAULT_HEADER);

	/** Default character set. */
	protected static final String CHARSET = JetspeedResources
			.getString(JetspeedResources.DEFAULT_CHARSET, "UTF-8");

	/** Top header class. */
	protected static final String TOP = JetspeedResources
			.getString(JetspeedResources.NAVIGATIONS_TOP_KEY);

	/** Bottom header. */
	protected static final String BOTTOM = JetspeedResources
			.getString(JetspeedResources.NAVIGATIONS_BOTTOM_KEY);

	/** Default locale (EN-US) */
	// TODO Should probably be in the properties somewhere
	protected static final String DEFAULT_DOJO_LOCALE = "'en-us'";

	protected static final String VERSION_SUFFIX = "?v=" + Version.getVersion();

	protected static final String WELCOME_PAGE_CSS = "welcome.css";

	protected static final String WELCOME_PAGE_CSS_RTL = "welcome_rtl.css";
	
	protected static final String PRNG_ALGORITHM = "SHA1PRNG";
	
	protected String lang;

	protected String pageType;
	
	protected static final String ANGULAR_CSS_ADD = "angularcssadd";	
	
	protected static final String ANGULAR_OVERRIDE = "angular_override.css";
	
	protected static final String UNDERSCORE = "_";	
	
	private static final Logger LOG = LoggerFactory.getLogger(DefaultGTPRunData.class);

	protected void addCustomerHeader(Head head)
	{
		// nothing
	}

	/**
	 * Set up Caching details
	 *
	 * @param data
	 */
	protected void browserCache(RunData data) throws Exception
	{
		// Browser cache
		if (!JetspeedResources.getBoolean(BROWSER_CACHE, false))
		{
			HttpServletResponse hsr = data.getResponse();
			if ("true".equals(data.getParameters().get("csvExport")))
			{
				data.getParameters().remove("csvExport");
			}
			else
			{
				hsr.setHeader("Cache-Control", "no-cache, no-store, must-revalidate, private"); // HTTP
																								// 1.1.
				hsr.setHeader("Pragma", "no-cache"); // HTTP 1.0.
			}
			hsr.setDateHeader("Expires", 0); // Proxies
		}
	}

	/**
	 * Set up cacheControl
	 *
	 * @param data
	 * @return
	 * @throws Exception
	 */
	protected Meta cacheControl(RunData data) throws Exception
	{
		Meta cacheControl = new Meta();
		cacheControl.setHttpEquiv("Cache-Control");
		cacheControl.setContent("max-age=0,no-cache,no-store,post-check=0,pre-check=0");
		return cacheControl;
	}

	/**
	 * Set up charsetMeta
	 *
	 * @param data
	 * @return
	 * @throws Exception
	 */
	protected Meta charsetMeta(RunData data) throws Exception
	{
		Meta charsetMeta = new Meta();
		charsetMeta.setHttpEquiv("content-type");
		charsetMeta.setContent(CHARSET_PREAMBLE + CHARSET.toLowerCase());
		return charsetMeta;
	}

	/**
	 * Builds a standard page.
	 *
	 * @param data RunData
	 */
	@Override
	public void doBuild(RunData data) throws Exception
	{
		GTPUser user = (GTPUser) data.getUser();

		// Set the page type to HOME, if it hasn't already been set
		this.pageType = data.getParameters().getString(PAGETYPE_KEY);
		if ((this.pageType == null) || this.pageType.equals(""))
		{
			data.getParameters().setString(PAGETYPE_KEY, HOME_PAGE);
			this.pageType = HOME_PAGE;
		}

		// Determine whether this is a popup overlay
		this.lang = (user == null) ? DefaultResourceProvider.LANGUAGE : user.getLanguage();

		String userselectedLanguage = data.getParameters().getString("userselectedLanguage", "");
		String userLanguageOnLoginFlow = LoginUtils.getUserLanguageOnLoginFlow(data);
		if (StringUtils.isEmpty(userselectedLanguage) && StringUtils.isNotEmpty(userLanguageOnLoginFlow))
		{
			userselectedLanguage = userLanguageOnLoginFlow;
		}
		// MPS-21308 : Check that the user selected language is a valid one
		String[] languages = Turbine.getConfiguration().getStringArray("languages");
		if (StringUtils.isNotEmpty(userselectedLanguage)
				&& !Arrays.asList(languages).contains(userselectedLanguage))
		{
			userselectedLanguage = DefaultResourceProvider.LANGUAGE;
		}
		// check if user has selected any language explicitly. If set, override the user language.
		if (StringUtils.isNotEmpty(userselectedLanguage))
		{
			this.lang = userselectedLanguage;
		}

		// Initialise the HTML page for our layout
		setupUserDashboard(data);
		initHTMLPage(data);
		setupPageResources(data);
	}

	/**
	 * Set up expiresMeta
	 *
	 * @param data
	 * @return
	 * @throws Exception
	 */
	protected Meta expiresMeta(RunData data) throws Exception
	{
		Meta expires = new Meta();
		expires.setHttpEquiv("Expires");
		expires.setContent("Mon, 26 Jul 1997 05:00:00 GMT");
		return expires;
	}

	/**
	 * Add a specific theme based on paramdata best match brch code company_id : not used key_1 = company
	 * type (none customer) key_2 = bank (owner) if customer key_3 = company abbv name Theme is stored
	 * into rundata to avoid database access
	 *
	 * @param data
	 * @return
	 */
	public List getSpecificNavigations(RunData data) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();

		List result = new ArrayList();
		result.add(0, JetspeedResources.getString(JetspeedResources.NAVIGATIONS_TOP_TEMPLATE_KEY));
		result.add(1, JetspeedResources.getString(JetspeedResources.NAVIGATIONS_BOTTOM_TEMPLATE_KEY));

		if (!user.hasLoggedIn())
		{
			return result;
		}
		if (user.getTemp(USER_NAVIGATIONS_KEY) != null && !Utils.isSmartPortalEnabled(user))
		{
			return (List) user.getTemp(USER_NAVIGATIONS_KEY);
		}

		GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());

		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.NAVIGATION_TEMPLATE_VELOCITY);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
		// company type
		keys.addKey(ParameterKey.PARAMETER_KEY_1, company.getType());
		// owner
		if (!GTPSecurity.isGroup(user))
		{
			GTPCompany owner = Utils.retrieveCompanyData(company.getOwner_id().intValue());
			keys.addKey(ParameterKey.PARAMETER_KEY_2, owner.getAbbv_name());
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_2, ParameterKey.KEY_WILDCARD);
		}
		// company abbv name
		keys.addKey(ParameterKey.PARAMETER_KEY_3, company.getAbbv_name());

		if(Utils.isSmartPortalEnabled(user))
		{
			String userDashboard = JetspeedResources.getString("smartPortal.default.dashboard","CUSTOMER");
			if (user.getTemp("DashboardPSML") != null && (!user.getTemp("DashboardPSML").toString().isEmpty())) 
			{
				userDashboard = (String) user.getTemp("DashboardPSML");
			}
			else if(user.getPerm("home_dashboard") != null && (!user.getPerm("home_dashboard").toString().isEmpty()))
			{
				userDashboard = (String) user.getPerm("home_dashboard");
			}
			
			keys.addKey(ParameterKey.PARAMETER_KEY_4, userDashboard);			
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_4, ParameterKey.KEY_WILDCARD);
		}
		
		List templates = ParameterData.retrieveBestMatchParameterSetFromCache(keys);
		if ((templates != null) && (templates.size() != 0))
		{
			String top = ((ParameterData) templates.get(0)).getData(ParameterData.PARAMETER_DATA_1);
			String bottom = ((ParameterData) templates.get(0)).getData(ParameterData.PARAMETER_DATA_2);
			if (!ParameterData.DATA_NOT_SET.equals(top))
			{
				result.set(0, top);
			}
			if (!ParameterData.DATA_NOT_SET.equals(bottom))
			{
				result.set(1, bottom);
			}
		}

		user.getTempStorage().put(USER_NAVIGATIONS_KEY, result);
		return result;
	}

	/**
	 * Add a specific theme based on paramdata best match brch code company_id : not used key_1 = company
	 * type (none customer) key_2 = bank (owner) if customer key_3 = company abbv name Theme is stored
	 * into rundata to avoid database access
	 *
	 * @param data
	 * @return
	 */
	public String getSpecificTheme(RunData data) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();

		String subdomainame=null;
		
		if (JetspeedResources.getBoolean(JetspeedResources.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED,false))
		{
			subdomainame = PatternCompileUtils.getSubDomainName(data.getServerName());
		}		
		
		if (!user.hasLoggedIn())
		{
			if (JetspeedResources.getBoolean(JetspeedResources.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED, false))
			{
				return JetspeedResources
						.getString(JetspeedResources.DOJO_CSS_THEME + "." + subdomainame);
			}
			return JetspeedResources.getString(JetspeedResources.DOJO_CSS_THEME);
		}
		
		if (user.getTemp(USER_THEME_KEY) != null && !Utils.isSmartPortalEnabled(user) && !DefaultResourceProvider.ANGULAR_HOMEPAGE)
		{
			return user.getTemp(USER_THEME_KEY).toString();
		}
		GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());

		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.CSS_THEME);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
		// company type
		keys.addKey(ParameterKey.PARAMETER_KEY_1, company.getType());
		// owner
		if (!GTPSecurity.isGroup(user))
		{
			GTPCompany owner = Utils.retrieveCompanyData(company.getOwner_id().intValue());
			keys.addKey(ParameterKey.PARAMETER_KEY_2, owner.getAbbv_name());
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_2, ParameterKey.KEY_WILDCARD);
		}
		// company abbv name
		keys.addKey(ParameterKey.PARAMETER_KEY_3, company.getAbbv_name());
		
		if(Utils.isSmartPortalEnabled(user))
		{
			String userDashboard = JetspeedResources.getString("smartPortal.default.dashboard","CUSTOMER");
			if (user.getTemp("DashboardPSML") != null && (!user.getTemp("DashboardPSML").toString().isEmpty())) 
			{
				userDashboard = (String) user.getTemp("DashboardPSML");
			}
			else if(user.getPerm("home_dashboard") != null && (!user.getPerm("home_dashboard").toString().isEmpty()))
			{
				userDashboard = (String) user.getPerm("home_dashboard");
			}
			keys.addKey(ParameterKey.PARAMETER_KEY_4, userDashboard);			
		}
		else
		{
			keys.addKey(ParameterKey.PARAMETER_KEY_4, ParameterKey.KEY_WILDCARD);
		}
		
		List themes = ParameterData.retrieveBestMatchParameterSetFromCache(keys);
		if ((themes != null) && (themes.size() != 0) && !DefaultResourceProvider.ANGULAR_HOMEPAGE)
		{
			String specificTheme = ((ParameterData) themes.get(0))
					.getData(ParameterData.PARAMETER_DATA_1);
			if (specificTheme != null)
			{
				user.getTempStorage().put(USER_THEME_KEY, specificTheme);
				return specificTheme;
			}
		}

		return getThemeName(data);
	}
	
	private String getThemeName(RunData data) {
		GTPUser user = (GTPUser) data.getUser();
		String themeName = null;
		
		if(DefaultResourceProvider.ANGULAR_HOMEPAGE) {
			user.getTempStorage().put(USER_THEME_KEY, JetspeedResources.getString(JetspeedResources.ENABLE_FCCUI_DOJO_CSS_THEME));
			themeName = getBankThemeName(data);
			if (StringUtils.isEmpty(themeName)) {
				themeName = JetspeedResources.getString(JetspeedResources.ENABLE_FCCUI_DOJO_CSS_THEME);
			}
		} else {
			user.getTempStorage().put(USER_THEME_KEY, JetspeedResources.getString(JetspeedResources.DOJO_CSS_THEME));
			themeName = JetspeedResources.getString(JetspeedResources.DOJO_CSS_THEME);
		}
		
		return themeName;
	}
	
	public String getBankThemeName(RunData data) {
		GTPUser user = null;
		String themeName = null;
		String bankAbbvaName = null;
		String userCompType = null;
		String subdomainame = null;
		boolean isUserLoggedIn = false;
		if (data.getUserFromSession() != null)
			isUserLoggedIn = data.getUserFromSession().hasLoggedIn();
		if (isUserLoggedIn) {
			user = (GTPUser) data.getUser();
			userCompType = user.getCompanyType();

			if (userCompType.equals(BusinessCodes.N010_CUSTOMER)) {
				bankAbbvaName = user.getOwnerBankAbbvname();
			} else if (userCompType.equals(BusinessCodes.N010_BANK_GROUP) || userCompType.equals(BusinessCodes.N010_BANK)) {
				bankAbbvaName = user.getCompany_abbv_name();
			}
		} else {
			subdomainame = PatternCompileUtils.getSubDomainName(data.getServerName());
		}
		try {
			themeName = getSubdomainParameters(subdomainame, bankAbbvaName, userCompType);
		} catch (Exception e) {
			LOG.debug(" Exception thrown from Default GTP layout : getBankThemeName Method");
		}
		return themeName;
	}

	
	/**
	 * @param subdomainName
	 * @return
	 */
	private String getSubdomainParameters(String subdomainName,String bankAbbvname,
			String companyType) throws GTPException {

		String themeValue = "";
		ParameterKey keys = new ParameterKey();
		keys.setParm_id(Parameters.CSS_THEME);
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
		// company type

		if (!StringUtils.isEmpty(bankAbbvname)) {
			if (companyType.equals(BusinessCodes.N010_CUSTOMER) || companyType.equals(BusinessCodes.N010_BANK)) {
				keys.addKey(ParameterKey.PARAMETER_KEY_2, bankAbbvname);
			} else if (companyType.equals(BusinessCodes.N010_BANK_GROUP)) {
				keys.addKey(ParameterKey.PARAMETER_KEY_3, bankAbbvname);
			}
		} else if (!StringUtils.isEmpty(subdomainName)) {

			keys.addKey(ParameterKey.PARAMETER_KEY_1, subdomainName);
		} else {
			return null;
		}

		List paramData = ParameterData.retrieveBestMatchParameterSetFromCache(keys);
		if ((paramData != null) && (paramData.size() != 0)) {
			themeValue = ((ParameterData) paramData.get(0)).getData(ParameterData.PARAMETER_DATA_1);
		}

		return themeValue;
	}

	/**
	 * To set the IE11 and above versions to IE10 compatibility mode. This is needed as the current DOJO
	 * version 1.6 does not support IE11.
	 *
	 * @param data
	 * @return
	 * @throws Exception
	 */
	protected Meta ie10Downgrade(RunData data) throws Exception
	{
		Meta ie10Downgrade = null;
		if (isIe10AndAbove(data) && (DefaultResourceProvider.IE11_DOWNGRADE_ACCESSIBILITY == true))
		{
			ie10Downgrade = new Meta();
			ie10Downgrade.setHttpEquiv("X-UA-Compatible");
			ie10Downgrade.setContent("IE=EmulateIE9");
		}
		return ie10Downgrade;
	}

	/**
	 * Set up ieParserCompatibility
	 *
	 * @param data
	 * @return
	 * @throws Exception
	 */
	protected Meta ieParserCompatibility(RunData data) throws Exception
	{
		// Force IE to use the most standard's compliant parser. Moreover, if ChromeFrame
		// is found, use it in preference to IE's Trident
		// See http://code.google.com/intl/fr/chrome/chromeframe/ for more info on ChromeFrame
		Meta ieParserCompatibility = new Meta();
		GTPApplicationData applicationData = new GTPApplicationData();
		
		if (applicationData.isCommonHeader(data) || DefaultResourceProvider.CHROMEFRAME_ENABLE == true)
		{
			ieParserCompatibility.setContent("IE=edge");
		} else if ("PHRASES_MAINTENANCE".equals(data.getParameters().getString("option"))
				|| "NewsScreen".equals(data.getScreen())
					|| "BankSystemFeaturesScreen".equals(data.getScreen())
					|| (TechnicalResourceProvider.CSF_SCREEN.equals(data.getScreen()) && !"BENEFICIARY_FILE_UPLOAD_MC".equals(data.getParameters().getString("option")))
					|| "LetterOfCreditScreen".equals(data.getScreen())
					|| TechnicalResourceProvider.TRADEADMIN_SCREEN.equals(data.getScreen())
					|| "StandbyIssuedScreen".equals(data.getScreen())
					|| "CUSTOMER_ACCOUNT_MAINTENANCE_MC"
							.equals(data.getParameters().getString("option")))
		{
			ieParserCompatibility.setContent("IE=10,chrome=1");
		}
		else
		{
			ieParserCompatibility.setContent("IE=edge,chrome=1");
		}
		ieParserCompatibility.setHttpEquiv("X-UA-Compatible");
		return ieParserCompatibility;
	}

	/**
	 * Initialises the HTML page, setting the HTML doctype, the charset, and the top and bottom headers.
	 *
	 * @param data RunData
	 * @throws Exception
	 */
	protected void initHTMLPage(RunData data) throws Exception
	{
		boolean hasNavigation = true;
		if (POPUP_PAGE.equalsIgnoreCase(this.pageType)
				|| HELP_POPUP_PAGE.equalsIgnoreCase(this.pageType))
		{
			hasNavigation = false;
		}

		ConcreteElement screen = null;
		try
		{
			screen = ScreenLoader.getInstance().eval(data, data.getScreen());
		}
		catch (final ClassNotFoundException e)
		{
			// TODO : This is a GTP Hack
			if (!"StandardScreen".equals(data.getScreen()))
			{
				screen = ScreenLoader.getInstance().eval(data, "StandardScreen");
			}
		}

		// Not in a popup overlay, so build a full screen
		if (!OVERLAY_PAGE.equalsIgnoreCase(this.pageType))
		{
			// Init current layout in RunData, so that other processing - such as
			// the error screen - know the expected layout.
			data.setLayout(data.getLayout());

			List templates = getSpecificNavigations(data);

			data.getTemplateInfo().setNavigationTemplate(templates.get(0).toString());

			ConcreteElement topNav = NavigationLoader.getInstance().eval(data, TOP);

			// The screen should have attempted to set a Title
			// for itself, otherwise, a default title is set
			data.getPage().getTitle().addElement(data.getTitle());

			// Set template for bottom header (benign even if this is not a
			// template-based header))
			data.getTemplateInfo().setNavigationTemplate(templates.get(1).toString());

			ConcreteElement bottomNav = NavigationLoader.getInstance().eval(data, BOTTOM);

			// Include Top, Screen, Bottom into a single element to ease formatting page body
			Div layout = new Div();
			layout.setID("layout");

			// Execute the Top Navigation portion for this Layout
			data.getPage().getBody().removeAttribute("bgcolor");
			if ((topNav != null) && hasNavigation)
			{
				layout.addElement(topNav);
			}

			// SN 291100 Handle messages output part 1
			// If an Action has defined a message, attempt to display it here
			// This EC element is then used later on if there is a message to
			// display
			ElementContainer sm = new ElementContainer();
			if (data.hasMessage())
			{
				sm.addElement(new P());
				ConcreteElement message = ScreenLoader.getInstance().eval(data, "ShowMessage");
				message.addAttribute("aria-label", data.getMessage());
				message.addAttribute("tabindex", 0);
				sm.addElement(message);
				sm.addElement(new P());
			}

			layout.addElement(sm);

			// Core screen
			if (screen != null)
			{
				layout.addElement(screen);
			}

			// Execute the Bottom Navigation portion for this Layout
			if ((bottomNav != null) && hasNavigation)
			{
				layout.addElement(bottomNav);
			}

			// Add rendered layout to the page
			data.getPage().getBody().addElement(layout);
		}
		else
		{
			// A page loaded into a popup overlay does not require an entire HTML page
			// to be created.
			data.getPage().setDoctype(null);
			data.getPage().setHead(null);
			data.getPage().getBody().setClass("popup");

			// Core screen
			if (screen != null)
			{
				data.getPage().getBody().addElement(screen);
			}
		}
	}

	/**
	 * Method which checks whether the user is using IE11 or not
	 *
	 * @param data
	 * @return
	 */
	private boolean isIe10AndAbove(RunData data)
	{
		boolean returnValue = false;
		if(StringUtils.isNotBlank(data.getUserAgent()))
		{
			String uaString = data.getUserAgent().toLowerCase().trim();
			if (uaString.contains("mozilla") && uaString.contains("trident"))
			{
				returnValue = true;
			}
			else if (uaString.contains("msie 10"))
			{
				returnValue = true;
			}
		}
		return returnValue;
	}

	/**
	 * Sets up the CSS required for a Page
	 *
	 * @param data
	 * @param media
	 * @return
	 * @throws Exception
	 */
	protected Link setUpCSS(RunData data, String media, GTPUser user, String clientTheme,
			String debugMode) throws Exception
	{
		// Add specific additional CSS for the homepage
		String CSS_BASE_URL = URLAliasesResourceProvider.JAVASCRIPT_SRC_URL
				+ URLAliasesResourceProvider.CSS_SRC_URL;
		if (!PRODUCTION_MODE.equalsIgnoreCase(debugMode))
		{
			CSS_BASE_URL = URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL
					+ URLAliasesResourceProvider.CSS_SRC_URL;

		}

		// Only really need to set the "dir" attribute if the page is RTL
		String textDir = Localization.getGTPString(this.lang, TechnicalResourceProvider.TEXT_DIRECTION);
		String textDirSuffix;
		if (!StringUtils.isEmpty(textDir)
				&& TechnicalResourceProvider.TEXT_DIRECTION_RTL.equals(textDir.toLowerCase()))
		{
			textDir = textDir.toLowerCase();
			data.getPage().getHtml().setDir(textDir);
			textDirSuffix = "_" + textDir;
		}
		else
		{
			textDir = "";
			textDirSuffix = "";
		}

		String themeName = clientTheme + textDirSuffix + ".css";
		if ((user == null) || !user.hasLoggedIn())
		{
			themeName = TechnicalResourceProvider.TEXT_DIRECTION_RTL.equals(textDir)
					? WELCOME_PAGE_CSS_RTL : WELCOME_PAGE_CSS;
		}

		if(ANGULAR_CSS_ADD.equals(media)) 
		{

			Link customPrintCss = new Link();
			customPrintCss.setRel("stylesheet");
			customPrintCss.setType(CSS_TYPE);
			customPrintCss.setMedia(MEDIA_SCREEN);
			customPrintCss.setHref(
					URLAliasesResourceProvider.getWebSource(
							CSS_BASE_URL + FORWARD_SLASH + clientTheme + FORWARD_SLASH + clientTheme+"_"+ANGULAR_OVERRIDE)
							+ VERSION_SUFFIX);

			return customPrintCss;			
	
		}
							
		if (MEDIA_PRINT.equals(media))
		{
			Link customPrintCss = new Link();
			customPrintCss.setRel("stylesheet");
			customPrintCss.setType(CSS_TYPE);
			customPrintCss.setMedia(MEDIA_PRINT);
			customPrintCss.setHref(
					URLAliasesResourceProvider.getWebSource(
							CSS_BASE_URL + FORWARD_SLASH + clientTheme + FORWARD_SLASH + themeName)
							+ VERSION_SUFFIX);

			return customPrintCss;
		}
		else
		{
			Link customCss = new Link();
			customCss.setRel("stylesheet");
			customCss.setType(CSS_TYPE);
			customCss.setMedia(MEDIA_SCREEN);
			customCss.setHref(
					URLAliasesResourceProvider.getWebSource(
							CSS_BASE_URL + FORWARD_SLASH + clientTheme + FORWARD_SLASH + themeName)
							+ VERSION_SUFFIX);

			// Set common header CSS and JavaScript resources
			// Set class as same name as theme
			String bodyClass = data.getPage().getBody().getAttribute("class");
			bodyClass = (bodyClass == null) ? "" : bodyClass + " ";

			// Get the base theme
			String baseTheme = JetspeedResources.getString(JetspeedResources.DOJO_CSS_BASE_THEME);
			if (baseTheme != null)
			{
				clientTheme = baseTheme + " " + clientTheme;
			}

			data.getPage().getBody().setClass(bodyClass + clientTheme + " notready");
			data.getPage().getBody().setID("body");

			return customCss;
		}
	}

	/**
	 * Sets up the JS required for a Page
	 *
	 * @param data
	 * @return
	 * @throws Exception
	 */
	protected Script setUpJavaScript(RunData data, GTPUser user, String includeFirebugLite,
			String debugMode) throws Exception
	{
		// Add dojo standard JS and then custom build JS, if we have to
		Script dojoJs = new Script();
		dojoJs.removeAttribute("language");
		String bankAbbvName = Utils.getBankAbbvName(data);
		boolean isBankSpecificLocalizationEnabled = DefaultResourceProvider.BANK_SPECIFIC_LOCALIZATION_ENABLED;
		String dojoCDN = JetspeedResources.getString(JetspeedResources.DOJO_CDN_URL);
		if ((dojoCDN != null) && !"".equals(dojoCDN))
		{
			dojoJs.setSrc(dojoCDN + VERSION_SUFFIX);
		}
		else if (DEBUG_ALL_MODE.equalsIgnoreCase(debugMode))
		{
			dojoJs.setSrc(
					URLAliasesResourceProvider.getWebSource(
							URLAliasesResourceProvider.JAVASCRIPT_DEBUG_SRC_URL
									+ URLAliasesResourceProvider.JAVASCRIPT_DOJO_BASE_URL)
							+ VERSION_SUFFIX);
		}
		else
		{
			dojoJs.setSrc(
					URLAliasesResourceProvider.getWebSource(
							URLAliasesResourceProvider.JAVASCRIPT_SRC_URL
									+ URLAliasesResourceProvider.JAVASCRIPT_DOJO_BASE_URL)
							+ VERSION_SUFFIX);
		}

		// Set the base local
		// TODO CF This shouldn't be hardcoded
		String locale = DEFAULT_DOJO_LOCALE;
		if ("en".equalsIgnoreCase(this.lang))
		{
			locale = "'en-gb'";
		}
		else if ("us".equalsIgnoreCase(this.lang))
		{
			locale = "'en-us'";
		}
		else if ("zh".equalsIgnoreCase(this.lang))
		{
			locale = "'zh-cn'";
		}
		else if (this.lang != null)
		{
			locale = "'" + this.lang.toLowerCase() + "-" + this.lang.toLowerCase() + "'";
		}

		String cacheBust = Version.getBuildNumber();
		boolean reloadJs = JetspeedResources.getBoolean(JetspeedResources.DEV_BROWSER_NOCACHE, false);
		if (!PRODUCTION_MODE.equalsIgnoreCase(debugMode) && reloadJs)
		{
			SecureRandom randomno = SecureRandom.getInstance(PRNG_ALGORITHM);
			Integer random = randomno.nextInt(Integer.MAX_VALUE) + 1;
			cacheBust = random.toString();
		}

		dojoJs.addAttribute(
				"djConfig",
					"parseOnLoad: false,"
							+ "locale:"
								+ locale
								+ ",isDebug: "
								+ includeFirebugLite
								+ ", popup: false"
								+ ", cacheBust: "
								+ cacheBust);

		String bundle = "misys";
		Script script = new Script();
		script.removeAttribute("language");
		// Retrieve the set of resource locations and add as a dojo header
		String MODULES_SRC_URL = JetspeedResources.DOJO_MODULES_SRC_LIST;
		if (!PRODUCTION_MODE.equalsIgnoreCase(debugMode))
		{
			MODULES_SRC_URL = JetspeedResources.DOJO_MODULES_SRC_DEBUG_LIST;
		}

		Iterator iter = Turbine.getConfiguration().getList(MODULES_SRC_URL).iterator();
		while (iter.hasNext())
		{
			String path = (String) iter.next();
			String namespace = path;
			if (path.lastIndexOf(FORWARD_SLASH) != -1)
			{
				// Trim character, if its a separator
				if (path.charAt(path.length() - 1) == '/')
				{
					path = path.substring(0, path.length() - 1);
				}

				namespace = path.substring(path.lastIndexOf(FORWARD_SLASH) + 1);
			}
			script.addElement(
					"dojo.registerModulePath('"
							+ namespace
								+ "', '"
								+ EngineContext.getContextPath()
								+ path
								+ "');");
		}
		script.addElement("dojo.requireLocalization('" + bundle + "', 'common', " + locale + ");");
		script.addElement("dojo.requireLocalization('" + bundle + "', 'client', " + locale + ");");

		script.addElement(
				"misys._config = (misys._config) || {};dojo.mixin(misys._config, { context: '"
						+ EngineContext.getContextPath()
							+ "', servlet: '"
							+ EngineContext.getServletPath()
							+ "', client:'"
							+ bundle
							+ "'});");
		script.addElement(
				"misys._config = (misys._config) || {};dojo.mixin(misys._config, {"
						+ "bankBusinessDate : '"
							+ Utils.getBankBusinessDate(data)
							+ "'});");
		String mixinFunction = "dojo.ready(function(){"
				+ "misys._config = misys._config || {};"
					+ "misys._config.businessDateForBank = misys._config.businessDateForBank || {"
					+ Utils.getAllBankBusinessDate(data)
					+ "};});";
		script.addElement(mixinFunction);
		
		script.addElement(
				"misys._config = (misys._config) || {};dojo.mixin(misys._config, {"
						+ "isBank : '"
							+ GTPSecurity.isBank(user)
							+ "'});");
		script.addElement(
				"misys._config = (misys._config) || {};dojo.mixin(misys._config, { showKey:'"
						+ "true"
							+ "', fbccVersion : '"
							+ Version.getVersion() 
							
							+ "'});");
		
		if (JetspeedResources.getBoolean(JetspeedResources.LOCALIZATION_DISPLAY_KEYS, false))
		{
			script.addElement(
					"misys._config = (misys._config) || {};dojo.mixin(misys._config, { showKey:'"
							+ "true"
								+ "', bankAbbvNamePrefix : '"
								+ SecurityUtils.encodeJavaScript(bankAbbvName)
								+ "', bankSpecificLocalizationEnabled : '"
								+ isBankSpecificLocalizationEnabled
								+ "'});");
		}
		else
		{
			script.addElement(
					"misys._config = (misys._config) || {};dojo.mixin(misys._config, { showKey:'"
							+ "false"
								+ "', bankAbbvNamePrefix : '"
								+ SecurityUtils.encodeJavaScript(bankAbbvName)
								+ "', bankSpecificLocalizationEnabled : '"
								+ isBankSpecificLocalizationEnabled
								+ "'});");
		}

		script.addElement("dojo.ready(function(){misys.onLoad();});");

		List layers = new ArrayList();
		if (PRODUCTION_MODE.equalsIgnoreCase(debugMode))
		{
			layers.add("misys_base");
			if (!"LOGIN".equalsIgnoreCase(this.pageType) && user.hasLoggedIn())
			{
				layers.addAll(
						Turbine.getConfiguration().getList(JetspeedResources.DOJO_LAYERS_CUSTOM_LIST));
			}
		}
		// In DEBUG mode, load all the required Dojo packages in a single bundle
		else if (DEBUG_MODE.equalsIgnoreCase(debugMode))
		{
			layers.add("dojo_core");
		}

		iter = layers.iterator();
		ElementContainer layerScripts = new ElementContainer();
		while (iter.hasNext())
		{
			String layerName = (String) iter.next();
			Script layer = new Script();
			layer.removeAttribute("language");
			layer.setSrc(
					URLAliasesResourceProvider.getWebSource(
							URLAliasesResourceProvider.JAVASCRIPT_SRC_URL
									+ "/dojo/"
										+ layerName
										+ ".js"
										+ VERSION_SUFFIX));
			layerScripts.addElement(layer);
		}

		if (!PRODUCTION_MODE.equalsIgnoreCase(debugMode))
		{
			data.getPage().getBody().addElement(layerScripts);
			script.addElement("dojo.require('misys._base');");
			if (user.hasLoggedIn())
			{
				script.addElement("dojo.require('misys.common');");
			}
			script.addElement("dojo.require('misys._bootstrap');");
			data.getPage().getBody().addElement(script);
		}
		else
		{
			data.getPage().getBody().addElement(script);
			data.getPage().getBody().addElement(layerScripts);
		}

		return dojoJs;
	}

	/**
	 * Set the common page headers, such as charset, language etc.
	 *
	 * @param data
	 * @param language
	 * @throws Exception
	 */
	protected void setupPageResources(RunData data) throws Exception
	{
		ConcreteElement header = NavigationLoader.getInstance().eval(data, HEAD);

		browserCache(data);

		if ((header != null) && !OVERLAY_PAGE.equalsIgnoreCase(this.pageType))
		{
			// First setup the page HEADER, which will contain the Dojo JS, CSS and Dojo configuration
			// calls.
			GTPUser user = (GTPUser) data.getUser();
			String debugMode = JetspeedResources.getString(JetspeedResources.DOJO_DEBUG_MODE);
			String includeFirebugLite = JetspeedResources.getString(JetspeedResources.DOJO_FIREBUG_LITE);
			String clientTheme=null;
			if (DefaultResourceProvider.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED) {
				clientTheme = getSpecificThemeSubDomain(data);
			} else {
				 clientTheme = getSpecificTheme(data);
			}

			if (this.lang != null)
			{
				data.getPage().getHtml().addAttribute("lang", this.lang);
			}
			data.setCharSet(CHARSET);

			Head head = new Head();

			// HTML Page Title
			head.addElement(data.getPage().getTitle());

			// IE compatibility HTML Meta Data
			Meta ie11DowngradeStr = ie10Downgrade(data);
			if (null != ie11DowngradeStr)
			{
				head.addElement(ie11DowngradeStr);
			}
			else
			{
				head.addElement(ieParserCompatibility(data));
			}

			// This is not required, since its a call to empty method
			addCustomerHeader(head);

			// Browser cache
			if (!JetspeedResources.getBoolean(BROWSER_CACHE, false))
			{
				// Cache Control HTML Meta Data
				head.addElement(cacheControl(data));
				// Cache Expiry HTML Meta Data
				head.addElement(expiresMeta(data));
			}

			// Character Set HTML Meta Data
			head.addElement(charsetMeta(data));

			// Add CSS to the Page with media : "screen"
			head.addElement(setUpCSS(data, MEDIA_SCREEN, user, clientTheme, debugMode));

			if ((user != null) && user.hasLoggedIn())
			{
				// Add CSS to the Page with media : "print"
				head.addElement(setUpCSS(data, MEDIA_PRINT, user, clientTheme, debugMode));
			}

			if(DefaultResourceProvider.DOJO_CSS_THEME_SUBDOMAIN_ALLOWED 
					&& DefaultResourceProvider.ANGULAR_HOMEPAGE) 
			{
				head.addElement(setUpCSS(data, ANGULAR_CSS_ADD, user, clientTheme, debugMode));
			}			
			
			// Add the navigation header
			head.addElement(header);

			// Add JavaScript to the Page
			head.addElement(setUpJavaScript(data, user, includeFirebugLite, debugMode));

			data.getPage().setHead(head);
		}
	}

	protected void setupUserDashboard(RunData data) throws Exception 
	{
		GTPUser user = (GTPUser) data.getUser();
		if(!Utils.isSmartPortalEnabled(user))
		{
			return;
		}
		String psml = data.getParameters().get("PSML");
		
		if ((null != psml) && (!psml.isEmpty())) 
		{
			user.setTemp("DashboardPSML", data.getParameters().get("PSML"));
		}
	}
	
	
	/**
	 * @param data
	 * @return
	 */
	public String getSpecificThemeSubDomain(RunData data) throws GTPException {
		GTPUser user = (GTPUser) data.getUser();

		String subdomaiName = PatternCompileUtils.getSubDomainName(data.getServerName());

		if (!user.hasLoggedIn()) {
			return Utils.getSubdomianTheme(subdomaiName, user,user.hasLoggedIn());
		}

		if (user.getTemp(USER_THEME_KEY) != null) {
			return user.getTemp(USER_THEME_KEY).toString();
		}

		return Utils.getSubdomianTheme(subdomaiName, user,user.hasLoggedIn());

	}
	
}