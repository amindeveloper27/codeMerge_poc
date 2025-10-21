package com.misys.portal.common.actions;
import java.sql.Timestamp;

import java.util.Date;
import java.util.Enumeration;

import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.client.util.builder.SSORequestParameter;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;


public class SSOSessionValidator extends GTPExtendedSessionValidator {
	
	private static final Logger LOG = LoggerFactory.getLogger(SSOSessionValidator.class);

	protected static final String SSO_LOGIN_ENABLE = "true";
	
	protected static final String SCREEN = "Screen";
	
	protected static final String NEXT_SCREEN = "nextScreen";
	
	protected static final String QUERY_STRING = "queryString";
	
	protected static final String LOGOUT_TIME = "logout_time";
	
	protected static final String LOGIN_DURATION = "login_duration";
	
	private static final String LOGOUT_ACTION = Turbine.getConfiguration().getString("action.logout");
	
	private static final String NBSP = " ";
	
	public void doPerform(RunData data)throws Exception
	{
		SSORequestParameter ssoReqparm = new SSORequestParameter(data);

		GTPUser user = (GTPUser) data.getUserFromSession();
		String userNametmp = "";
		String httpUser = "";
		String fbccuser = "";

		if(user != null)
		{
			fbccuser = user.getCompany_abbv_name() + "." + user.getName();
			if(ssoReqparm.Get_User_ID() != null)
			{
				userNametmp = ssoReqparm.Get_User_ID();
				if(userNametmp.contains("."))
				{
					httpUser = userNametmp;
				}
				else
				{
					httpUser = userNametmp + "." + ssoReqparm.Get_Company_Abbv_Name();
				}
				
				if(!httpUser.equalsIgnoreCase(fbccuser))
				{
					data.getSession().invalidate();
				}
			}
		}
		super.doPerform(data);
	}
	@Override
	protected void invalidateSession(RunData data)
	{

		/*
		 * Save Logout Time in User_Object_data
		 */
		
		GTPUser user = (GTPUser) data.getUser();
		Date currentTime = new Date();
		Date lastLogin = user.getLastLogin();
		String language = null;
		if (user != null)
		{
			language = user.getLanguage();
		}
		else
		{
			language = DefaultResourceProvider.LANGUAGE;
		}

		long diff = currentTime.getTime() - lastLogin.getTime();
		double diffInHours = diff / ((double) 1000 * 60 * 60);
		double diffInMin = (diffInHours - (int) diffInHours) * 60;
		double diffInSec = (diffInMin - (int) diffInMin) * 60;

		String formattedLogout = Utils.transformNiceDate(
				new Timestamp(currentTime.getTime()),
					user,
					Utils.SHORT,
					Utils.SHORT);

		String LoginDuration = (int) diffInHours
		+ NBSP
		+ Localization.getGTPString(language, "TIME_HOURS")
		+ ", "
		+ (int) diffInMin
		+ NBSP
		+ Localization.getGTPString(language, "TIME_MINS")
		+ " , "
		+ (int) diffInSec
		+ NBSP
		+ Localization.getGTPString(language, "TIME_SECONDS");
		user.setPerm(LOGOUT_TIME, formattedLogout);
		user.setPerm(LOGIN_DURATION, LoginDuration);
    	
		try
        {
            GTPSecurity.updateUser(user);
        }
        catch (UnknownEntityException e)
        {
        	LOG.error( "Unable to save Session Time " + e.toString());
        }
        catch (DataBackendException e)
        {
        	LOG.error( "Unable to save Session Time " + e.toString());
        }
		/*
		 * End Save Logout Time in User_Object_data
		 */

		data.setAction(LOGOUT_ACTION);
		data.getSession().invalidate();
	}
	@Override
	protected void handleUnauthorizedRequest(RunData data) {

		LOG.info( "End Validate User and Company for SSO Login rundata parameters are " + data.getParameters().toString());
		super.handleUnauthorizedRequest(data);

		if(!data.getParameters().containsKey(QUERY_STRING))
		{
			LOG.info( "End Validate User and Company for SSO Login Executeing Function body");
	
			if(JetspeedResources.getString(ClientConstants.SSO_LOGIN_ENABLE).equals(SSO_LOGIN_ENABLE))
			{
				SSORequestParameter ssoReqparm = new SSORequestParameter();
	
				if(ssoReqparm.CheckSSORequestParameters(data))
				{
					data.setScreen(LoginUtils.LOGIN_SCREEN_CLASS);
					data.setAction(LoginUtils.LOGIN_ACTION_CLASS);
					data.getParameters().setString(SCREEN, LoginUtils.LOGIN_SCREEN_CLASS);
					data.getParameters().setString(NEXT_SCREEN, LoginUtils.LOGIN_SCREEN_CLASS);
				}
			}
		}
	}
	@Override
	protected void redirectToLoginPage(RunData data) 
	{
		LOG.info( "End Validate User and Company for SSO Login rundata parameters are " + data.getParameters().toString());
		super.redirectToLoginPage(data);
		if(!data.getParameters().containsKey(QUERY_STRING))
		{
			LOG.info(" End Validate User and Company for SSO Login Executeing Function body");

			if(JetspeedResources.getString(ClientConstants.SSO_LOGIN_ENABLE).equals(SSO_LOGIN_ENABLE))
			{
				LOG.info("Parameters from HTTP Request: " + data.getParameters().toString());
				if (LOG.isInfoEnabled())
				{
					Enumeration headerNames = data.getRequest().getHeaderNames();
					while (headerNames.hasMoreElements())
					{
						String currentHeaderName = headerNames.nextElement().toString();
						String currentValue = data.getRequest().getHeader(currentHeaderName);
						LOG.info( "WEBSEAL> Headers: " + currentHeaderName + "=" + currentValue);
					}
				}
				
				SSORequestParameter ssoReqparm = new SSORequestParameter();
				if(ssoReqparm.CheckSSORequestParameters(data))
				{
					data.setScreen(LoginUtils.LOGIN_SCREEN_CLASS);
					data.setAction(LoginUtils.LOGIN_ACTION_CLASS);	
					data.getParameters().setString(SCREEN, LoginUtils.LOGIN_SCREEN_CLASS);
					data.getParameters().setString(NEXT_SCREEN, LoginUtils.LOGIN_SCREEN_CLASS);
				}
			}
		}
	}
}