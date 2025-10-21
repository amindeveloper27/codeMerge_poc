package com.misys.portal.common.actions;
import org.apache.commons.lang.StringUtils;
import org.apache.turbine.om.security.User;
import org.apache.turbine.util.RunData;
import org.json.JSONObject;

import com.misys.portal.client.util.builder.SSORequestParameter;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.webservices.apis.services.UserPreferenceService;

public class SSOLoginAction extends GTPLoginAction
{
	protected static final String NEXT_SCREEN = "nextScreen";
	
	protected static final String QUERY_STRING = "queryString";
	
	private static final String SHOW_LANDING_FLAG = "showlandingpage";

	private static final String LANDING_PAGE_URL = DefaultResourceProvider.LANDING_PAGE_OIDC_SSO_REDIRECT_URL;
	
	private static final String GLOBAL_DASHBOARD_URL = DefaultResourceProvider.GLOBAL_DASHBOARD_OIDC_SSO_REDIRECT_URL;
	
	@Override
	public void doPerform(RunData data) throws Exception {
		super.doPerform(data);
		GTPUser user = (GTPUser)data.getUserFromSession();
		createSessionFromAndLogin(data, user);
	}
	
	private static void createSessionFromAndLogin(RunData data, GTPUser user) throws GTPException {
		// TODO Auto-generated method stub

		data.getParameters().add(LoginUtils.COMPANYNAME, (String)user.getCompany());
		data.getParameters().add(LoginUtils.USERNAME, (String)user.getUserName());
		data.getParameters().setString(NEXT_SCREEN, data.getScreen());
		
		//GTPUser gtpUser = LoginUtils.getLoginHandler(LoginUtils.MODE_NORMAL).handleMyMode(data);
		//performPostAuthenticationCore(data, gtpUser);
		Audit.audit(data, BusinessCodes.N019_ACKNOWLEGMENT);
		String nextScreen = data.getScreen();
		String queryString = data.getParameters().getString(QUERY_STRING, "");
		StringBuilder redirectURL;
		
		//changes if oidc sso for new UI
		GTPCompany company = GTPSecurity.getCompany(user.getCompany());
		String dashboardScreenType = company.getDashboard_screen_type();
		boolean classicUXHome = false;
		boolean classicUXHomeCorporateCheck = false;	
		
		UserPreferenceService userPreferenceService = new UserPreferenceService();
		JSONObject resultJSON = new JSONObject();
		
		try
		{
			resultJSON = userPreferenceService.getUserPreference(user, SHOW_LANDING_FLAG);
		}
		catch (Exception e)
		{
			throw new GTPException("Unable to find landing preference user preference", e);
		}
		
		
		if (BusinessCodes.N010_CUSTOMER.equalsIgnoreCase(user.getCompanyType())
						&& (StringUtils.isBlank(dashboardScreenType)
								|| (StringUtils.isNotBlank(dashboardScreenType)
										&& BusinessCodes.N446_CLASSIC_UX_DASHBOARD
												.equalsIgnoreCase(dashboardScreenType))))
		{
			classicUXHomeCorporateCheck = true;
		}
		if (BusinessCodes.N010_BANK.equalsIgnoreCase(user.getCompanyType())
				|| BusinessCodes.N010_BANK_GROUP.equalsIgnoreCase(user.getCompanyType())
					|| classicUXHomeCorporateCheck)
		{
			classicUXHome = true;
		}
		
		if(!classicUXHome) {
			if(DefaultResourceProvider.LANDING_PAGE_ENABLE) {
				if (resultJSON.has(SHOW_LANDING_FLAG) && resultJSON.get(SHOW_LANDING_FLAG).equals("N")) {
					redirectURL = new StringBuilder(EngineContext.getContextPath())
							.append(EngineContext.getServletPath())
							.append(GLOBAL_DASHBOARD_URL);
				} else{
					redirectURL = new StringBuilder(EngineContext.getContextPath())
							.append(EngineContext.getServletPath())
							.append(LANDING_PAGE_URL);
				}
			} else {
				redirectURL = new StringBuilder(EngineContext.getContextPath())
						.append(EngineContext.getServletPath())
						.append(LANDING_PAGE_URL);
			}
		} else {
			if (DefaultResourceProvider.ANGULAR_HOMEPAGE ) {//TODO : Revisit this after deeplinking changes done for SSO
					redirectURL = new StringBuilder(EngineContext.getContextPath())
							.append(EngineContext.getServletPath())
							.append("/screen").append("?").append("classicUXHome=true");
				
			} else {
				if (StringUtils.isNotBlank(nextScreen) && !nextScreen.equals(LoginUtils.HOME_SCREEN_CLASS))
				{
					redirectURL = new StringBuilder(EngineContext.getContextPath())
							.append(EngineContext.getServletPath())
							.append("/screen/")
							.append(nextScreen);
					if ((queryString != null) && !"".equals(queryString))
					{
						redirectURL.append("?").append(SecurityUtils.decodeHTML(queryString));
					}
				}else{
					redirectURL = new StringBuilder(EngineContext.getContextPath())
							.append(EngineContext.getServletPath())
							.append("/")
							.append(LoginUtils.HOME_SCREEN_CLASS);
				}
			}
		}
		data.setRedirectURI(redirectURL.toString());
	}
}