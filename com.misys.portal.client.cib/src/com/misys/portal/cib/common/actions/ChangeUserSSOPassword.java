package com.misys.portal.cib.common.actions;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.util.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.ws.http.HTTPException;

import org.apache.http.HttpHeaders;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.turbine.Turbine;
import org.apache.turbine.modules.Action;
import org.apache.turbine.services.session.TurbineSession;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.client.security.ISAM.ISAMUserOption;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.actions.SSOSessionValidator;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.RelativeURI;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.EngineData;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.device.TargetDeviceUtils;
import com.misys.portal.device.service.TargetDeviceService;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;

public class ChangeUserSSOPassword extends Action
{
	private static final Logger LOG = LoggerFactory.getLogger(ChangeUserSSOPassword.class);
			
	private static final String NBSP = " ";
	protected static final String SSO_LOGIN_ENABLE = "true";
	protected static final String LOGOUT_TIME = "logout_time";
	protected static final String LOGIN_DURATION = "login_duration";

	private String TIVOLI_CHANGE_PASS_HTTP_URL_CONFIG = "tivoli.change.pass.http.url";
	private String TIVOLI_FORCE_CHANGE_PASS_HTTP_URL_CONFIG = "tivoli.force.change.pass.http.url";
	private String TIVOLI_CHANGE_PASS_HTTPS_HEADER_USER_CONFIG = "tivoli.change.pass.http.header.user";
	private String TIVOLI_CHANGE_PASS_HTTPS_HEADER_COMPANY_ABBV_CONFIG = "tivoli.change.pass.http.header.company_abbv";
	
	private String CHANGE_PASS_HTTPS_URL = JetspeedResources.getString(TIVOLI_CHANGE_PASS_HTTP_URL_CONFIG);
	private String FORCE_CHANGE_PASS_HTTPS_URL = JetspeedResources.getString(TIVOLI_FORCE_CHANGE_PASS_HTTP_URL_CONFIG);
	private String CHANGE_PASS_HTTPS_HEADER_USER = JetspeedResources.getString(TIVOLI_CHANGE_PASS_HTTPS_HEADER_USER_CONFIG);
	private String CHANGE_PASS_HTTPS_HEADER_COMPANY_ABBV = JetspeedResources.getString(TIVOLI_CHANGE_PASS_HTTPS_HEADER_COMPANY_ABBV_CONFIG);

	@Override
	public void doPerform(RunData data) throws Exception
	{
		String url = "";
		String userID = (data.getParameters().getString("USER_LOGIN_ID")).toUpperCase();
		String CompanyABBVName = data.getParameters().getString("SEL_USER_COMPANY_ABBV_NAME").toUpperCase();
		String PasswordChangeOption = data.getParameters().getString("PasswordChangeOption");
		//As per the new API Format, the user name will be CompanyName.UserName
		String userName = data.getParameters().getString("USERNAME").toUpperCase();
		HttpServletRequest req = data.getRequest();
		HttpServletRequest req1;
		
		
		try
		{
			HttpServletResponse response = data.getResponse();
			HttpServletRequest request = data.getRequest();
			InputStream requestStream = request.getInputStream();
			if(PasswordChangeOption.equals("ChangePassword"))
			{
				url = CHANGE_PASS_HTTPS_URL;
			}
			else
			{
				url = FORCE_CHANGE_PASS_HTTPS_URL + "?"+CHANGE_PASS_HTTPS_HEADER_USER+"="+userName;
				response.addHeader(CHANGE_PASS_HTTPS_HEADER_USER, userName);
				//data.getCookies().add(CHANGE_PASS_HTTPS_HEADER_USER, userName);
				//Cookie Usernameheader = new Cookie(CHANGE_PASS_HTTPS_HEADER_USER, userName);
				//response.setHeader("Location",url);
				//response.addCookie(Usernameheader);
				//dataresponse.addHeader(CHANGE_PASS_HTTPS_HEADER_COMPANY_ABBV, CompanyABBVName);
				//req.getRequestDispatcher(url).forward(req, response);
				
			}
			LOG.info("Change Password HTTP> Sending Request to ISAM");
			data.setStatusCode(response.SC_MOVED_TEMPORARILY);
			response.sendRedirect(url);
			 
		}
		catch(HTTPException httpex)
		{
			LOG.error("Error while Processing Change Password http request <-->" + httpex.getMessage());
			HttpServletResponse dataresponse = data.getResponse();
			dataresponse.addHeader(CHANGE_PASS_HTTPS_HEADER_USER, userName);
			dataresponse.addHeader(CHANGE_PASS_HTTPS_HEADER_COMPANY_ABBV, CompanyABBVName);
			dataresponse.sendRedirect(url);
		}
		catch (Exception e)
		{
			LOG.error("Error while Processing Tivoli http request is" + e.getMessage());
			HttpServletResponse dataresponse = data.getResponse();
			dataresponse.addHeader(CHANGE_PASS_HTTPS_HEADER_USER, userName);
			dataresponse.addHeader(CHANGE_PASS_HTTPS_HEADER_COMPANY_ABBV, CompanyABBVName);
			dataresponse.sendRedirect(url);
			
		}

	}

}
