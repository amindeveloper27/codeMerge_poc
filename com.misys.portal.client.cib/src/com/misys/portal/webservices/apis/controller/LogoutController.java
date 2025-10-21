package com.misys.portal.webservices.apis.controller;

import java.nio.charset.StandardCharsets;
import java.util.Hashtable;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import org.apache.turbine.Turbine;
import org.apache.turbine.modules.ActionLoader;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.actions.RestAPISessionHandler;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.exception.RestExceptionBuilder;
import com.misys.portal.webservices.apis.pojo.request.LogoutRequest;
import com.misys.portal.webservices.apis.pojo.response.LogoutResponseData;
import com.misys.portal.webservices.apis.services.AjaxActionProvider;
import com.misys.portal.webservices.apis.services.AppendJSONResponse;
import com.misys.portal.webservices.apis.services.GetUserDetails;
import com.misys.portal.webservices.apis.services.OpenApiRunData;
import com.misys.portal.webservices.apis.services.RequestParametersValidator;

import io.swagger.annotations.Api;

@Controller
@Api(value = "", description = "Helps User Log-out")
public class LogoutController extends HttpServlet
{
	private static final Logger LOG = LoggerFactory.getLogger(LogoutController.class);

	@Autowired
	RestAPISessionHandler restAPISessionHandler;

	@Autowired
	RequestParametersValidator requestParametersService;

	@Autowired
	GetUserDetails getUserDetails;

	@Autowired
	RestExceptionBuilder restExceptionBuilder;

	@Autowired
	AppendJSONResponse appendJSONResponse;

	@Autowired
	AjaxActionProvider ajaxActionProvider;
	
    @Autowired
	OpenApiRunData openAPIRunData;

	private static final long serialVersionUID = 584610888766277915L;

	@PostMapping(value = "/fbcclogout/", consumes = "application/json", produces = "application/json")
	/*@ApiOperation(httpMethod = "POST",value = "User Log-out", notes = "User can logout", responseClass = "String")
	@ApiErrors(errors =
{ @ApiError(code = 400, reason = "Invalid"),@ApiError(code = 403, reason = "Forbidden"),@ApiError(code = 500, reason = "Internal Server Error")})*/
	public @ResponseBody LogoutResponseData gtpExtendedLogoutUser(HttpServletRequest request, HttpServletResponse response,
			@RequestBody LogoutRequest logoutRequest, Errors errors) throws Exception {
		GTPUser user = null;
		LogoutResponseData resultData = new LogoutResponseData();

		JSONObject resJSON = new JSONObject();
		request.setAttribute(RestAPIConstants.LANGUAGE, RestAPIConstants.EN);
		
		GTPRunData data = null;
		data = openAPIRunData.getGtpRundata();
		if (data == null)
		{
			/*
			 * Build response error message.
			 */
			buildErrorMessage(request, resultData, resJSON);
			return resultData;
		}
		user = openAPIRunData.getGtpRundata().getGtpUser();
		
		/*
		 * Clear the  user temp storage.
		 */
		clearTempStorage(user);
		
		if (requestParametersService.validateInputParameters(errors, resJSON, request, user, response))
		{
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			return resultData;
		}

		data.getParameters().add(RestAPIConstants.REST_API_CHANNEL_CONSTANT, RestAPIConstants.REST_API_CHANNEL);
		
		/*
		 * Set the Logout action and execute as configured.
		 */
		resultData = handleLogOutAction(user, resJSON, data);
		
		/*
		 * Get the OIDC token in HttpServletResponse cookie . 
		 */
		handleOIDCCookie(response);
		return  resultData;
	}

	/**
	 * Add the OIDC token to Cookie and set to response.
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param response
	 */
	protected void handleOIDCCookie(HttpServletResponse response) {
		if (JetspeedResources.getBoolean(JetspeedResources.OIDC_ENABLED, false) && DefaultResourceProvider.UX_ENABLE_ACCESS_TOKEN)
		{
			Cookie cookie = new Cookie(RestAPIConstants.ACCESSTOKEN, "");
			cookie.setMaxAge(0);
			cookie.setPath("/");
			cookie.setHttpOnly(true);
			if (DefaultResourceProvider.UX_COOKIE_ACCESS_TOKEN_SECURE)
			{
				cookie.setSecure(true);
			}
			response.addCookie(cookie);
		}
	}

	/**
	 * This method is used for handling the Logout action scenarios.
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param user
	 * @param resJSON
	 * @param data
	 * @return
	 * @throws Exception
	 */
	protected LogoutResponseData handleLogOutAction(GTPUser user, JSONObject resJSON, GTPRunData data)
			throws Exception {
		LogoutResponseData resultData;
		String actionLogoutClass = Turbine.getConfiguration().getString("action.logout");
		data.setAction(Turbine.getConfiguration().getString("action.logout"));
		ActionLoader.getInstance().exec(data, data.getAction());

		resJSON.put("response", Localization.getString(user.getLanguage(),RestAPIConstants.SUCCESS));
		resJSON.put("message",
				Localization.getString(user.getLanguage(),"LOGGED_OUT"));
					if(data.getRedirectURI() != null) {
			resJSON.put("redirectURI",	data.getRedirectURI());
		}
		data.getTemplateInfo().setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
				resJSON.toString().getBytes(StandardCharsets.UTF_8) );
		resultData = appendJSONResponse.addSuccessResponse(data,user, LogoutResponseData.class);
		return resultData;
	}

	/**
	 * This method is to clear the temporary storage.
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param user
	 */
	protected void clearTempStorage(GTPUser user) {
		Hashtable storage = user.getTempStorage();
		removeFromTempStorage(storage, "in_memory_details_export");
		removeFromTempStorage(storage, "in_memory_statement_export");
		removeFromTempStorage(storage, "in_memory_external_movements");
		removeFromTempStorage(storage, "in_memory_export");
	}

	/**
	 * This method is to create the error messages .
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param request
	 * @param resultData
	 * @param resJSON
	 */
	protected void buildErrorMessage(HttpServletRequest request, LogoutResponseData resultData, JSONObject resJSON) {
		restExceptionBuilder.buildErrorMessage(
				request,
					resJSON,
					RestAPIConstants.RESPONSE,
					RestAPIConstants.FAILED);
		restExceptionBuilder.buildErrorMessage(
				request,
					resJSON,
					RestAPIConstants.ERROR_MESSAGE,
					RestAPIConstants.LOGGEDIN_ERROR_MESSAGE);
		restExceptionBuilder.buildErrorMessage(resJSON, resultData);
	}

	private void removeFromTempStorage(Hashtable storage, String parameterName)
	{
		// remove all temporary data
		try
		{
			storage.remove(parameterName);
		}
		catch (Exception e)
		{
			LOG.error("Could not remove parameter from memory: " + parameterName, e);
		}
	}
}
