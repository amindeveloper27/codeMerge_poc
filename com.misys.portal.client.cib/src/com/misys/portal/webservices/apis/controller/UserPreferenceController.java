package com.misys.portal.webservices.apis.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.finastra.openapi.model.corporateprofile.UserDetails;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.tools.RestAPIUtils;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.actions.RestAPISessionHandler;
import com.misys.portal.webservices.apis.aop.Cached;
import com.misys.portal.webservices.apis.exception.RestExceptionBuilder;
import com.misys.portal.webservices.apis.pojo.request.UserPreferenceRequest;
import com.misys.portal.webservices.apis.pojo.request.UserReportPreferenceRequest;
import com.misys.portal.webservices.apis.pojo.response.ResultData;
import com.misys.portal.webservices.apis.pojo.response.UserPreferenceResponse;
import com.misys.portal.webservices.apis.services.AjaxActionProvider;
import com.misys.portal.webservices.apis.services.AppendJSONResponse;
import com.misys.portal.webservices.apis.services.GetUserDetails;
import com.misys.portal.webservices.apis.services.OpenApiRunData;
import com.misys.portal.webservices.apis.services.RequestParametersValidator;
import com.misys.portal.webservices.apis.services.UserPreferenceService;

import io.swagger.annotations.Api;

/**
 * @author anmandal  UserPreferenceGetController is API controller used to get user preferences for logged in user.
 *
 */
@Api(value = "")
@Controller
public class UserPreferenceController extends HttpServlet{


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
	UserPreferenceService userPreferenceService;
	
    @Autowired
	OpenApiRunData openAPIRunData;	

	private static final String USERSTATUS = BusinessCodes.N020_ACTIVE;

	private static final Logger LOG = LoggerFactory.getLogger(UserPreferenceController.class); 
	/*
	 * @ApiOperation(httpMethod = "GET",value = "LandingPageAvailableController",
	 * notes = "This service will provide to get the landing page check "
	 * , responseClass = "String")
	 * 
	 * @ApiErrors(errors = { @ApiError(code = 400, reason =
	 * "Invalid"),@ApiError(code = 403, reason = "Forbidden"),@ApiError(code = 500,
	 * reason = "Internal Server Error")})
	 * 
	 * @ApiParam(value =
	 * "Change Request Object. Request-Params:[Mandatory(@key:count,@val:any value >0),Mandatory(@key:start,@val:starts from VALUE'th record)]"
	 * , required = true)
	 */

	/**
	 * This method will fetch the user preference data as per the user input using getUserPreference method in UserPreferenceService class
	 * @param request
	 * @param response
	 * @param username
	 * @param company
	 * @param userPreference
	 * @return
	 * @throws Exception
	 */
	@GetMapping(value = "/getUserPreference", produces = MediaType.APPLICATION_JSON_VALUE)
	@Cached
	public @ResponseBody UserPreferenceResponse getUserPreference(HttpServletRequest request, HttpServletResponse response,
            @RequestParam(value = "userPreference", required = false) String userPreference) throws Exception {
		LOG.info("Entered into UserPreferenceController: getUserPreference");
		JSONObject resultJSON = new JSONObject();
		GTPUser user = null;
		GTPRunData data = null;

			if(null != openAPIRunData && null != openAPIRunData.getGtpRundata()) {
		user = openAPIRunData.getGtpRundata().getGtpUser();
			}
		UserPreferenceResponse resultData = new UserPreferenceResponse();
			if (null == user || !user.hasLoggedIn() || !user.getActvFlag().equals(USERSTATUS)) {
			LOG.debug("UNAUTHORIZED");
			return (UserPreferenceResponse) RestAPIUtils.validateInputDetails(resultJSON, resultData,
					restExceptionBuilder, ErrorCodes.USER_NOT_AUTHORISED);
		}
		data = openAPIRunData.getGtpRundata();
		
		LOG.info("validating the user");
		ResultData validationResult = RestAPIUtils.validateLoggedinUser(request, resultJSON, user, data,
				resultData, user.getCompany(),
				user.getName());
		if (validationResult.getResponse() != null || validationResult.getErrorMessage() != null) {
			LOG.info("User is not logged in Company and/or Username is not proper;");
			return (UserPreferenceResponse) validationResult;
		}
		if(StringUtils.isEmpty(userPreference)) {
			userPreference = "";
		}
		LOG.info("validating input user preferences");
		if (StringUtils.isNotEmpty(userPreference) && !userPreferenceService.validateUserPreference(userPreference.toLowerCase())) {
			LOG.info("user preference not found");
			return (UserPreferenceResponse) RestAPIUtils.validateInputDetails(resultJSON, resultData,
					restExceptionBuilder, ErrorCodes.USER_PREFERENCE_NOT_FOUND);
		}
		
		LOG.info("calling UserPreferenceService to get user preferences");
		resultJSON=userPreferenceService.getUserPreference(user, userPreference.toLowerCase());
		LOG.info("finished the service and got the result json");
		resultData = (UserPreferenceResponse) RestAPIUtils.buildAPIResponse(resultJSON,user,data, UserPreferenceResponse.class);
		return resultData;
	}
	
	
	/**
	 * This method will update the user preference data as per the user input using updateUserPreference method in UserPreferenceService class
	 * @param request
	 * @param response
	 * @param userPreferenceRequest
	 * @param errors
	 * @return
	 * @throws Exception
	 */
	@PostMapping(value = "/updateUserPreference", consumes =MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)

	public @ResponseBody ResultData updateUserPreference(HttpServletRequest request, HttpServletResponse response, 
			@Valid @RequestBody UserPreferenceRequest userPreferenceRequest , Errors errors) throws Exception {
		LOG.info("Entered into UserPreferenceController: updateUserPreference");
		JSONObject resultJSON = new JSONObject();
		GTPUser user = null;
		GTPRunData data = null;
		ResultData resultData = new ResultData();
		String userPreference = userPreferenceRequest.getUserPreference();
		String userPreferenceValue = userPreferenceRequest.getUserPreferenceValue();
		user = openAPIRunData.getGtpRundata().getGtpUser();
		data = openAPIRunData.getGtpRundata();
		LOG.info("validating the user");
		ResultData validationResult = RestAPIUtils.validateLoggedinUser(request, resultJSON, user, data, resultData, user.getCompany(),
                user.getName());
				
		if (validationResult.getResponse() != null || validationResult.getErrorMessage() != null) {
			LOG.info("User is not logged in Company and/or Username is not proper;");
			return validationResult;
		}
		
		LOG.info("validating input user preferences");
		if (StringUtils.isEmpty(userPreference) || StringUtils.isEmpty(userPreferenceValue)) {
			LOG.info("Mandatory parameter missing");
			return RestAPIUtils.validateUserManditoryParams(resultJSON, resultData, restExceptionBuilder);
		}
		
		if (!userPreferenceService.validateUserPreferenceToUpdate(userPreference.toLowerCase()) || (!userPreferenceValue.equalsIgnoreCase("Y") && !userPreferenceValue.equalsIgnoreCase("N"))) {
			LOG.info("invalid input");
			return RestAPIUtils.validateInputDetails(resultJSON, resultData, restExceptionBuilder, ErrorCodes.INVALID_INPUT_FORMAT);
		}
		
		LOG.info("calling UserPreferenceService to update user preferences");
		userPreferenceService.updateUserPreference(user, userPreference.toLowerCase(), userPreferenceValue.toUpperCase());
		LOG.info("user preference updated");
		resultData = RestAPIUtils.buildAPIResponse(resultJSON, user, data, ResultData.class);
		return resultData;
	}
	/**
	 * This method will update the user preference data as per the user input using saveUserPreference method in UserPreferenceService class
	 * @param request
	 * @param response
	 * @param userPreferenceRequest
	 * @param errors
	 * @return
	 * @throws Exception
	 */
	@PostMapping(value = "/saveUserPreference", consumes =MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)

	public @ResponseBody ResultData saveUserPreference(HttpServletRequest request, HttpServletResponse response, 
			@Valid @RequestBody UserReportPreferenceRequest userPreferenceRequest , Errors errors) throws Exception {
		LOG.info("Entered into UserPreferenceController: updateUserPreference");
		JSONObject resultJSON = new JSONObject();
		GTPUser user = null;
		GTPRunData data = null;
		ResultData resultData = new ResultData();
		String userPreference = userPreferenceRequest.getUserPreference();
		String[] userPreferenceValue = userPreferenceRequest.getUserPreferenceValue();
		user = openAPIRunData.getGtpRundata().getGtpUser();
		data = openAPIRunData.getGtpRundata();
		LOG.info("validating the user");
		ResultData validationResult = RestAPIUtils.validateLoggedinUser(request, resultJSON, user, data, resultData, user.getCompany(),
                user.getName());
				
		if (validationResult.getResponse() != null || validationResult.getErrorMessage() != null) {
			LOG.info("User is not logged in Company and/or Username is not proper;");
			return validationResult;
		}
		
		LOG.info("validating input user preferences");
		if (StringUtils.isEmpty(userPreference) || userPreferenceValue.length == 0) {
			LOG.info("Mandatory parameter missing");
			return RestAPIUtils.validateUserManditoryParams(resultJSON, resultData, restExceptionBuilder);
		}
		
		ArrayList<String> userPreferenceListToUpdate = new ArrayList<>();
		userPreferenceListToUpdate.add("report");
		
		  if (!userPreferenceListToUpdate.contains(userPreference)) {   
			  LOG.info("invalid input"); 
			  return RestAPIUtils.validateInputDetails(resultJSON, resultData, restExceptionBuilder, ErrorCodes.INVALID_INPUT_FORMAT); 
		}
		LOG.info("calling UserPreferenceService to update user preferences");
		userPreferenceService.saveUserPreference(user, userPreference.toLowerCase(), userPreferenceValue);
		LOG.info("user preference updated");
		resultData = RestAPIUtils.buildAPIResponse(resultJSON, user, data, ResultData.class);
		return resultData;
	}

}
