package com.misys.portal.common.actions;
import java.util.Date;

import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cib.common.actions.CIBNormalModeHandler;
import com.misys.portal.client.common.services.SSOUserAuthenticationService;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.client.util.builder.SSORequestParameter;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPUser;


public class SSONormalModeHandler extends CIBNormalModeHandler {
	
	private static final Logger LOG = LoggerFactory.getLogger(SSONormalModeHandler.class);
	
	protected static final String SSO_LOGIN_ENABLE = "true";
	
	protected static final String LAST_FAILED_LOGIN = "last_failed_login";
	
	protected static final String FAILED_ATTEMPTS = "failed_attempts";
	
	protected static final String SSO_LOGIN_TIME = "isam_login";
	

	public GTPUser handleMyMode(RunData data) throws GTPException {
		
		GTPUser user = null;
		SSORequestParameter ssoReqparm = new SSORequestParameter(data);
		LOG.info("Calling handleMyMode of SSONormalModeHandler");

		if(JetspeedResources.getString(ClientConstants.SSO_LOGIN_ENABLE).equals(SSO_LOGIN_ENABLE))
		{
			//If request has SAML message invoke the SSOAuthenticationService to validate SAML Message
			if(ssoReqparm.CheckSSORequestParameters(data))
			{
				SSOUserAuthenticationService ssoUserAuthenticationService = (SSOUserAuthenticationService) TurbineServices.getInstance().getService(
						SSOUserAuthenticationService.SERVICE_NAME);
				user = ssoUserAuthenticationService.authenticateSSORequest(data);
				if(user != null)
				{
					LOG.info("User exist for SSONormalModeHandler");
					Date currentTime = new Date();
					if(user.getLastLogin()!= null)
					{
						user.getLastLogin().setTime(currentTime.getTime());
					}
					LOG.info("Time set");
					user.setPerm(LAST_FAILED_LOGIN, ssoReqparm.Get_Last_Failed_Login_Time().replaceAll("%20", " "));
					LOG.info("Failed Login set"+ ssoReqparm.Get_Last_Failed_Login_Time());

					user.setPerm(FAILED_ATTEMPTS, ssoReqparm.Get_Failed_Attempts());
					LOG.info("Failed Attempts set"+ ssoReqparm.Get_Failed_Attempts());

					user.setPerm(SSO_LOGIN_TIME, ssoReqparm.Get_Last_Login_Time());
					LOG.info("LastLoginTime set"+ ssoReqparm.Get_Last_Login_Time());

					LOG.info("complete");

				}else
				{
					return null;
				}
				//data.setUser(user);
				performPost1FACore(user, data);
				performPost1FACustom(user, data);
				
				

			}
		}
		//Otherwise invoke core handler 
		else
		{
			user = super.handleMyMode(data);
			performPost1FACore(user, data);
			performPost1FACustom(user, data);
		}
		LOG.info("End Calling handleMyMode of SSONormalModeHandler");

		return user;
	}
}