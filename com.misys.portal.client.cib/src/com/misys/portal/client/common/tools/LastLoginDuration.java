package com.misys.portal.client.common.tools;

import java.util.Date;

import org.apache.turbine.services.pull.RunDataApplicationTool;
import org.apache.turbine.util.RunData;

import com.misys.portal.Version;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.db.ExtendableGTPUserImpl;

public class LastLoginDuration implements RunDataApplicationTool
{
	
	private RunData data;

	public final static String LOGIN = "LOGIN";

	public final static String LOGOUT = "LOGOUT";

	public final static String YES = "Y";

	public final static String LOGIN_TIME = "loginTime";

	public final static String LOGOUT_TIME = "logoutTime";

	public final static String LAST_LOGIN_DURATION_NA = "Last Login Duration Not Available";

	public final static String DURATION_AVAILABLE = "Duration Available";
	
	protected static final String SSO_LOGIN_ENABLE = "true";
	
	private static final String NBSP = " ";
	
	public String getContextPath()
	{
		return EngineContext.getContextPath();
	}

	public String getLastLoginDuration() throws Exception
	{
		ExtendableGTPUserImpl user = (ExtendableGTPUserImpl) data.getUser();
		String msg = "";
		
		try
		{
			String language = user.getLanguage();
			String LoginDuration = "";
			boolean DigitDuration = false;
			try
			{
				LoginDuration = user.getObjectData().getField("last_login_duration").getValue().toString();
				DigitDuration = true;
			}
			catch(Exception e)
			{
				LoginDuration = user.getObjectData().getField("login_duration").getValue().toString().trim();
			}
			if(DigitDuration == true)
			{
				String[] LoginDurationArr =LoginDuration.split(","); 
				String diffInHours = LoginDurationArr[0];
				String diffInMin = LoginDurationArr[1];
				String diffInSec = LoginDurationArr[2];
				
				LoginDuration = diffInHours
				
				+ NBSP
				+ Localization.getGTPString(language, "TIME_HOURS")
				+ ", "
				+ diffInMin
				+ NBSP
				+ Localization.getGTPString(language, "TIME_MINS")
				+ " , "
				+ diffInSec
				+ NBSP
				+ Localization.getGTPString(language, "TIME_SECONDS");
			}
			msg = "<span style='font-weight:bold;'>Last Login Duration:</span> " + LoginDuration;
		}
		catch(Exception ex)
		{
			msg = "<span style='font-weight:bold;'>Last Login Duration:</span> " ;
		}
		
		return msg;
	}

	public String getLastUnsucessfullAttempts() throws Exception
	{		
		ExtendableGTPUserImpl user = (ExtendableGTPUserImpl) data.getUser();
		String msg = null;
		
		try
		{
			if(JetspeedResources.getString(ClientConstants.SSO_LOGIN_ENABLE).equals(SSO_LOGIN_ENABLE))
			{
				msg = "<span style='font-weight:bold;'>Unsucessfull Login Attempts:</span> " + user.getObjectData().getField("failed_attempts").getValue().toString();
			}
			else
			{
				if(user.getLoginAttempts() > 0)
				{
					msg = "<span style='font-weight:bold;'>Unsucessfull Login Attempts:</span> " + String.valueOf(user.getLoginAttempts());
				}
				else
				{
					msg = "<span style='font-weight:bold;'>Unsucessfull Login Attempts:</span> ";
				}
			}
		}
		catch(Exception ex)
		{
			msg = "<span style='font-weight:bold;'>Unsucessfull Login Attempts:</span> ";
		}
		return msg;
	}

	public String getFailedAttemptDateTime() throws Exception
	{
		
		ExtendableGTPUserImpl user = (ExtendableGTPUserImpl) data.getUser();
		String msg = null;
		
		try
		{
			msg = "<span style='font-weight:bold;'>Last Failed Login Time:</span> " + user.getObjectData().getField("last_failed_login").getValue().toString();
		}
		catch(Exception ex)
		{
			msg = "<span style='font-weight:bold;'>Last Failed Login Time:</span> ";
		}
		return msg;
	}

	public long getPresentTime()
	{
		Date date = new Date();
		return date.getTime();
	}

	public String getServletPath()
	{
		return EngineContext.getServletPath();
	}

	public String getVersion()
	{
		return Version.getVersion();
	}

	public void init(Object rundata)
	{
		this.data = (RunData) rundata;
	}

	public void refresh(RunData rundata)
	{
		this.data = rundata;
	}
}
