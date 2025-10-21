package com.misys.portal.client.util.builder;

import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;

import com.misys.portal.core.util.JetspeedResources;

public class SSORequestParameter
{
	private String[] SSO_REQUEST_PARAM = null;
	private String USER_ID;
	private String COMPANY_ID;
	private String COMPANY_ABBV_NAME;
	private String LAST_FAILED_LOGIN_TIME;
	private String FAILED_ATTEMPTS;
	private String LAST_LOGIN_TIME;
	
	public SSORequestParameter()
	{
		USER_ID = "";
	}
	
	public SSORequestParameter(RunData rundata)
	{
		SSO_REQUEST_PARAM = Turbine.getConfiguration().getStringArray("sso.request.parameters.require");
		this.USER_ID =  rundata.getRequest().getHeader(JetspeedResources.getString(ClientConstants.SSO_REQUEST_PARAMETER_USER_ID, "iv-user"));
		this.COMPANY_ABBV_NAME = rundata.getRequest().getHeader(JetspeedResources.getString(ClientConstants.SSO_REQUEST_PARAMETER_COMPANY_ABBV_NAME));
		this.FAILED_ATTEMPTS = rundata.getRequest().getHeader(JetspeedResources.getString(ClientConstants.SSO_REQUEST_PARAMETER_FAILED_ATTEMPTS));
		this.LAST_FAILED_LOGIN_TIME = rundata.getRequest().getHeader(JetspeedResources.getString(ClientConstants.SSO_REQUEST_PARAMETER_LAST_FAILED_LOGIN_TIME));
		this.LAST_LOGIN_TIME = rundata.getRequest().getHeader(JetspeedResources.getString(ClientConstants.SSO_REQUEST_PARAMETER_LAST_LOGIN_TIME));
	}
	
	public String Get_SSO_Request_Param(int index)
	{
		return SSO_REQUEST_PARAM[index];
	}
	
	public String Get_User_ID()
	{
		return USER_ID;
	}
	
	public String Get_Company_ID()
	{
		return COMPANY_ID;
	}

	public String Get_Company_Abbv_Name()
	{
		return COMPANY_ABBV_NAME;
	}

	public String Get_Last_Failed_Login_Time()
	{
		return LAST_FAILED_LOGIN_TIME;
	}

	public String Get_Failed_Attempts()
	{
		return FAILED_ATTEMPTS;
	}
	
	public String Get_Last_Login_Time()
	{
		return LAST_LOGIN_TIME;
	}

	public boolean CheckSSORequestParameters(RunData rundata)
	{
		boolean hasRequestParameters = true;
		try
		{
			// Look for the currently looged webseal user in the headers.
			String webSEALUser = rundata.getRequest().getHeader(JetspeedResources.getString(ClientConstants.SSO_REQUEST_PARAMETER_USER_ID, "iv-user"));
			String webSEALCompany = rundata.getRequest().getHeader(JetspeedResources.getString(ClientConstants.SSO_REQUEST_PARAMETER_COMPANY_ABBV_NAME));
		
			if((webSEALUser == null || "".equals(webSEALUser) || "unauthenticated".equalsIgnoreCase(webSEALUser)) ||
					(webSEALCompany == null || "".equals(webSEALCompany) || "unauthenticated".equalsIgnoreCase(webSEALCompany))	)
			{
				hasRequestParameters = false;
			}
			return hasRequestParameters;
		}
		catch(Exception ex)
		{
			return false;
		}
	}

}
