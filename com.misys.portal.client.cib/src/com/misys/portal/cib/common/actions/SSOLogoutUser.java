package com.misys.portal.cib.common.actions;

import java.sql.Timestamp;
import java.util.Date;

import javax.servlet.http.HttpServletResponse;

import org.apache.turbine.Turbine;
import org.apache.turbine.modules.Action;
import org.apache.turbine.services.session.TurbineSession;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.actions.SSOSessionValidator;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.RelativeURI;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.device.TargetDeviceUtils;
import com.misys.portal.device.service.TargetDeviceService;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;

public class SSOLogoutUser extends Action
{
	private static final Logger LOG = LoggerFactory.getLogger(SSOLogoutUser.class);
	private static final String NBSP = " ";
	protected static final String SSO_LOGIN_ENABLE = "true";
	protected static final String LOGOUT_TIME = "logout_time";
	protected static final String LOGIN_DURATION = "login_duration";
	protected static final String LAST_LOGIN_DURATION = "last_login_duration";

	@Override
	public void doPerform(RunData data) throws Exception
	{

		// Pull user from session.
		if (data.getUser() == null)
		{
			data.populate();
		}

		// If the request for logout is from desktop mode of a mobile
		boolean isDesktopMode = false;
		if ((null != data.getRequest())
				&& (null != data.getRequest().getSession())
					&& (null != data.getRequest()
							.getSession()
							.getAttribute(TargetDeviceService.DESKTOP_MODE)))
		{

			isDesktopMode = "Y".equals(data.getRequest()
					.getSession()
					.getAttribute(TargetDeviceService.DESKTOP_MODE)
					.toString());
		}

		// This prevents a second Logout hit, when the user does not exist in session any more
		if (data.getUserFromSession() != null)
		{

			GTPUser user = (GTPUser) data.getUser();
			String language = null;
			if (user != null)
			{
				language = user.getLanguage();
			}
			else
			{
				language = DefaultResourceProvider.LANGUAGE;
			}

			// log action
			Audit.audit(data, BusinessCodes.N019_ACKNOWLEGMENT);
			Audit.saveContext(data);

			if (user != null)
			{

				if (user.hasLoggedIn())
				{
					data.getParameters().add("user_logged_out", "true");
					data.getParameters().add("user_language", user.getLanguage());
					Date lastLogin = user.getLastLogin();
					Date currentTime = new Date();

					long diff = currentTime.getTime() - lastLogin.getTime();
					double diffInHours = diff / ((double) 1000 * 60 * 60);
					double diffInMin = (diffInHours - (int) diffInHours) * 60;
					double diffInSec = (diffInMin - (int) diffInMin) * 60;

					// [MPS-20061]: Start: Display logout time in user's timezone
					String formattedLogin = Utils.transformNiceDate(
							new Timestamp(lastLogin.getTime()),
								user,
								Utils.SHORT,
								Utils.SHORT);
					String formattedLogout = Utils.transformNiceDate(
							new Timestamp(currentTime.getTime()),
								user,
								Utils.SHORT,
								Utils.SHORT);

					data.getParameters().add("loginTime", formattedLogin);
					data.getParameters().add("logoutTime", formattedLogout);
					// [MPS-20061]: End
					data.getParameters().add("duration",""
										+ (int) diffInHours
											+ NBSP
											+ Localization.getGTPString(language, "TIME_HOURS")
											+ ", "
											+ (int) diffInMin
											+ NBSP
											+ Localization.getGTPString(language, "TIME_MINS")
											+ " , "
											+ (int) diffInSec
											+ NBSP
											+ Localization.getGTPString(language, "TIME_SECONDS"));
					
					data.getParameters().add("LastLoginduration",""
							+ (int) diffInHours
								+ ","
								+ (int) diffInMin
								+ ","
								+ (int) diffInSec);
					/*
					 * Save Logout Time in User_Object_data
					 */
					user.setPerm(LOGOUT_TIME, formattedLogout);
					user.setPerm(LOGIN_DURATION, data.getParameters().get("duration"));
					user.setPerm(LAST_LOGIN_DURATION, data.getParameters().get("LastLoginduration"));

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
					 * End Save Logout Time
					 */
			    	
				}
				user.setHasLoggedIn(Boolean.FALSE);
			}
		}

		data.setACL(null);

		TurbineSession.removeSession(data.getSession());
		data.getSession().invalidate();

		if (isDesktopMode && TargetDeviceUtils.getTargetDeviceService().getTargetDevice(data).isMobile())
		{
			data.setScreen("MobileResourceScreen");
			HttpServletResponse response = data.getResponse();
			String screen = Turbine.getConfiguration().getString("screen.login");
			String url = new RelativeURI(data, screen, true).getAbsoluteLink();
			// Hardcode url to https when using SSL
			if (JetspeedResources.getBoolean("client.to.portal.ssl.enable", false))
			{
				url = url.replaceFirst("http:", "https:");
			}
			url = TargetDeviceUtils.getTargetDeviceService().getMobileURL(url);
			response.sendRedirect(url);
		}
		else
		{
			
			if(JetspeedResources.getString(ClientConstants.SSO_LOGIN_ENABLE).equals(SSO_LOGIN_ENABLE))
			{
				String redirectURL = JetspeedResources.getString("services.GTPSecurityService.webseal.logout.url");
			
				LOG.info( "WEBSEAL> Logout calculated url:" + redirectURL);
	
				data.setStatusCode(302);
				data.setRedirectURI(redirectURL);
			}
			else
			{
				data.setScreen(JetspeedResources.getString("screen.logout"));
			}
		}

	}

}
