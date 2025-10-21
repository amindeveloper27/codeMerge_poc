package com.misys.portal.webservices.apis.controller;

import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import com.misys.portal.common.security.GTPSecurityCheck;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.Turbine;
import org.apache.turbine.TurbineConstants;
import org.apache.turbine.modules.ActionLoader;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.services.cache.CachedObject;
import org.apache.turbine.services.rundata.TurbineRunDataFacade;
import org.apache.turbine.services.session.TurbineSession;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.finastra.openapi.exception.ValidationFieldException;
import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.services.ILoginHandler;
import com.misys.portal.common.services.ReCaptchaValidationService;
import com.misys.portal.common.services.UniqueUserSessionService;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.RestAPIUtils;
import com.misys.portal.common.tools.SecuredTokenUtils;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.AuditItem;
import com.misys.portal.common.tracer.Auditable;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.LoginAuditItem;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.core.cache.ApplicationCache;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.device.TargetDeviceUtils;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.core.Bundle;
import com.misys.portal.interfaces.services.Interfaces;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.actions.RestAPISessionHandler;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.config.SSOConstants;
import com.misys.portal.webservices.apis.exception.ExceptionUtils;
import com.misys.portal.webservices.apis.exception.RestExceptionBuilder;
import com.misys.portal.webservices.apis.pojo.request.LoginRequest;
import com.misys.portal.webservices.apis.pojo.response.LoginResponseData;
import com.misys.portal.webservices.apis.services.AppendJSONResponse;
import com.misys.portal.webservices.apis.services.GetUserDetails;
import com.misys.portal.webservices.apis.services.LoginApiService;
import com.misys.portal.webservices.apis.services.RequestParametersValidator;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.client.util.builder.SSORequestParameter;

import io.swagger.annotations.Api;

@Controller
@Api(value = "", description = "Helps the User Log-in different Modes")
public class LoginController extends HttpServlet
{

	private static final Logger LOG = LoggerFactory.getLogger(LoginController.class);
	
	protected static final String QUERY_STRING = "queryString";

	protected static final String NEXT_SCREEN = "nextScreen";

	protected static final String SMS_BUNDLE = "SendSMSNotification";

	protected static final String EMAIL_BUNDLE = "SendEmailNotification";

	private static final long serialVersionUID = -5591093599347113168L;

	protected static final String VALID = "valid";
	
	protected static final String OTP_EXPIRE = "otpExpired";
	
	private static final String RESEND_OTP_MAX_COUNT = "resendCount";
	
	private static final String INVALIATE_SESSION = "inValidateSession";
	
	private static final String TRUE = "true";
	
	private static final String OTP_INVALID_MAX_COUNT = "invalidOTPCount";
	
	private static final String PASS_KEY = "password";

	private static final String PASS_KEY_VALUE = "password_value";

	private static final String PASS_KEY_CONFIRM = "password_confirm";
	
	private static final String INVALID_CAPTCHA = "INVALID_CAPTCHA";
public static final String VASCO_PRIMARY_KEY_WEB = "vasco_primary_key_web";
	
	public static final String VASCO_MOBILE_NUMBER_WEB = "vasco_mobile_number_web";
	
	public static final String VASCO_TOKEN_WEB = "vasco_token_web";
	
	public static final String VASCO_SERIAL_NUMBER_WEB = "vasco_serial_number_web";
	
	public static final String VASCO_FINGER_PRINT_WEB = "vasco_finger_print_web";
	
	public static final String VASCO_ACCOUNT_NAME_WEB = "vasco_account_name_web";
	
	public static final String VASCO_OTP_WEB = "vasco_OTP_web";
	
	public static final String SSO_LOGIN_ENABLE = "true";
	
	private static final String CUSTOMER_USER_PERMISSION = "access_customer_user_mc";


	@Autowired
	RestAPISessionHandler restAPISessionHandler;

	@Autowired
	GetUserDetails getUserDetails;

	@Autowired
	RestExceptionBuilder restExceptionBuilder;

	@Autowired
	RequestParametersValidator requestParametersService;

	@Autowired
	AppendJSONResponse appendJSONResponse;

	@PostMapping(value =
	{ "/http-servlet-response", "/login", "/login/mode/termsandconditions/",
		"/login/mode/changepassword/" }, consumes = "application/json", produces = "application/json")
	/*@ApiOperation(httpMethod = "POST",value = "User Log-in", notes = "User can Login different modes like First Time Login|Accept Terms and Conditions|Change Password", responseClass = "String")
		@ApiErrors(errors =
	{ @ApiError(code = 400, reason = "Invalid"),@ApiError(code = 403, reason = "Forbidden"),@ApiError(code = 500, reason = "Internal Server Error")})*/
	@ResponseBody
	public LoginResponseData login(HttpServletRequest request, HttpServletResponse response,
			@Valid /*@ApiParam(value = "Change Request Object. Request-Params:[Mandatory(@key:mode,@val:accept_terms|''),Mandatory(@key:tandCflag,@val:on|off),
					Mandatory(@key:newPasswordValue,@val:new password),Mandatory(@key:newPasswordConfirm,@val:Re-enter Password),Optinal(@key:newUserName,@val:new username 
					if needs to be changed),Mandatory(@key:phone,@val:Phone number of the user),Mandatory(@key:email,@val:email-id of the user),Mandatory(@key:password,@val:user password)]", 
					required = true)*/
			@RequestBody LoginRequest loginRequest) throws Exception
	{
		JSONObject resJSON = new JSONObject();
		String username = loginRequest.getUserData().getUsername();
		String companyName = loginRequest.getUserData().getCompany();
		String password = loginRequest.getRequestData().getPassword();
		String mode = loginRequest.getRequestData().getMode();
		String captcha = loginRequest.getRequestData().getCaptcha();
		String redirectionURL = loginRequest.getRequestData().getNextScreen();
		String preferredMode = loginRequest.getRequestData().getPreferredMode();
		String firstName;
		String lastName;
		String nextMode = "";
		String currentMode = "";
		String email = null;
		String phone = null;
		GTPUser gtpUser = null;
		GTPUser loggedInUser = null;
		GTPCompany company = null;
		GTPRunData runData = null;
		boolean inValidateSession = false;
		LoginResponseData resultData = new LoginResponseData();
		final StringBuilder msgText = new StringBuilder("User ");
		String userSelectedLanguage = RestAPIConstants.EN;
		boolean classicUXHome = false;

		// service initialization
		LoginApiService loginApiService = (LoginApiService) TurbineServices.getInstance()
				.getService(RestAPIConstants.LOGIN_API_SERVICE);
		
		userSelectedLanguage = loginApiService.getUserSelectedLanguage(loginRequest, request);
		loggedInUser = restAPISessionHandler.getGTPUserFromSession(request, loginRequest.getUserData());
		runData = (GTPRunData) TurbineRunDataFacade.getService()
				.getRunData(request, response, Turbine.getTurbineServletConfig());
		
		// set rundata params from request
		loginApiService.setRundataParamsFromRequest(runData, loginRequest);
		
		if (org.apache.commons.lang3.StringUtils.isNotBlank(preferredMode)) {
			runData.getParameters().add(TechnicalResourceProvider.PREFERRED_MODE, preferredMode);
		}
		runData.setAction("LOGIN");
		/**
		 * Captcha Validation
		 */
		if (DefaultResourceProvider.ENABLE_RECPATCHA_FOR_LOGIN)
		{
			ReCaptchaValidationService captchaService = (ReCaptchaValidationService) 
					TurbineServices.getInstance().getService(TechnicalResourceProvider.CAPTCHA_SERVICE_NAME);
            if (!captchaService.validateCaptcha(captcha))
            {
               LOG.debug(INVALID_CAPTCHA);
               throw new GTPBusinessValidationException(INVALID_CAPTCHA);			
            }
		}
		if (DefaultResourceProvider.ENABLE_CLIENT_SIDE_ENCRYPTION)
		{
			List passwordList = new ArrayList<String>();
			passwordList.add(PASS_KEY);
			passwordList.add(PASS_KEY_VALUE);
			passwordList.add(PASS_KEY_CONFIRM);
			Utils.handleDecryptionForEncryptedData(runData, passwordList, userSelectedLanguage);
		}
		
		// doesn't look maintainable, rewrite the logic and move the processing to a service?.
		if (loggedInUser == null)
		{			
			if (hasUserCredentailMissingErrors(request, resJSON, username, companyName, password, resultData)) 
			{
				return resultData;
			}
			try 
			{
			gtpUser = LoginUtils.getLoginHandler(LoginUtils.MODE_NORMAL).handleMyMode(runData);
			email = gtpUser.getEmail();
			phone = gtpUser.getPhone();
			}
			catch (Exception exception)
			{
				String msg = runData.getMessage() != null ? runData.getMessage().toString() : "";
				throw new GTPException(msg, exception); //NOPMD
			}
			loginApiService.setUserSelectedLanguage(
					gtpUser,
						loginRequest.getUserData().getUserSelectedLanguage(),
						request);
			currentMode = LoginUtils.MODE_NORMAL;
			// Set SSO secret token in header if login API is called in unification context
			setSecurityToken(runData, response, false);
		}
		else
		{
			loginApiService.setUserSelectedLanguage(
					loggedInUser,
						loginRequest.getUserData().getUserSelectedLanguage(),
						request);
			runData.setUser(loggedInUser);
			email = loggedInUser.getEmail();
			phone = loggedInUser.getPhone();
			Audit.audit(runData, BusinessCodes.N019_ACKNOWLEGMENT);
			if (mode != null && StringUtils.isNotEmpty(mode))
			{
				// hook to process any preconditions/validations for custom implemented login handler for current mode
				gtpUser = loginApiService.processCustomLoginHandler(runData, loginRequest, resultData, mode);
				currentMode = null != gtpUser ? mode : currentMode;
				if (mode.equals(RestAPIConstants.OTP_AUTH))
				{
					resultData = sendOTPForUser(runData,request,resJSON,loggedInUser);
					if(StringUtils.isNotEmpty(resultData.getCompany())){
						gtpUser = runData.getGtpUser();
						companyName = gtpUser.getCompany();
						currentMode = RestAPIConstants.OTP_AUTH;
						String sess_val = runData.getParameters().getString(INVALIATE_SESSION);
						inValidateSession = (StringUtils.isNotEmpty(sess_val) && Boolean.parseBoolean(sess_val));
					}else {
						return resultData;
					}
				  
				 }else if (mode.equals(RestAPIConstants.OTP_AUTH_VALIDATE))
						{
						resultData=	validateUserOTP(runData,request,resJSON);
						if(StringUtils.isNotEmpty(resultData.getCompany())){
							currentMode = RestAPIConstants.OTP_AUTH_VALIDATE;
							gtpUser = runData.getGtpUser();
							companyName = gtpUser.getCompany();
						}else {
							Audit.saveContext(runData);
							return resultData;
						}
						
					}
				else if (mode.equals(RestAPIConstants.ACCEPT_TERMS))
				{
					gtpUser = loginApiService.processAcceptTermsHandler(runData, loginRequest, resultData, mode);
					if (null != gtpUser) {
						companyName = gtpUser.getCompany();
					}
					inValidateSession = loginApiService.isSessionValid(runData, loginRequest, currentMode);
					currentMode = inValidateSession ? currentMode : RestAPIConstants.ACCEPT_TERMS;
				}
				else if (mode.equals(RestAPIConstants.CHANGE_PASSWORD_QA))
				{
					gtpUser = loginApiService.processChangePasswordQAHandler(runData, loginRequest, resultData, mode);	
					currentMode = RestAPIConstants.CHANGE_PASSWORD_QA;
					companyName = gtpUser.getCompany();
					inValidateSession = loginApiService.isSessionValid(runData, loginRequest, currentMode);
				}
				else if (mode.equals(RestAPIConstants.CHANGE_PASS_KEY))
				{
					try {
						gtpUser = loginApiService.processChangePasswordHandler(runData, loginRequest, resultData, mode);
					} catch (ValidationFieldException e) {
						throw e;
					} catch (Exception e) {
						restExceptionBuilder.buildErrorMessage(
								request,
									resJSON,
									RestAPIConstants.RESPONSE,
									RestAPIConstants.FAILED);
						if(e.getMessage() != null && e.getMessage().contains("PasswordHistoryException")) {
							resJSON.put(RestAPIConstants.ERROR_MESSAGE, runData.getMessage());
						}else {
							restExceptionBuilder.buildErrorMessage(request, resJSON, RestAPIConstants.ERROR_MESSAGE, "CHANGE_PASSWORD_ERROR");
						}
						restExceptionBuilder.buildErrorMessage(resJSON, resultData);
						return resultData;
					}
					currentMode = RestAPIConstants.CHANGE_PASS_KEY;
					companyName = gtpUser.getCompany();
					inValidateSession = loginApiService.isSessionValid(runData, loginRequest, currentMode);
				} 
				else if (mode.equals(RestAPIConstants.VASCO_STEP_ONE))
				{
					gtpUser = loginApiService.processVascoRegOneHandler(runData, loginRequest, resultData, mode);
					currentMode = RestAPIConstants.VASCO_STEP_ONE;
					companyName = gtpUser.getCompany();
					inValidateSession = loginApiService.isSessionValid(runData, loginRequest, currentMode);
				}
				else if (mode.equals(RestAPIConstants.VASCO_STEP_TWO))
				{
					gtpUser = loginApiService.processVascoRegTwoHandler(runData, loginRequest, resultData, mode);
					currentMode = RestAPIConstants.VASCO_STEP_TWO;
					companyName = gtpUser.getCompany();
					inValidateSession = loginApiService.isSessionValid(runData, loginRequest, currentMode);
				}
				else if (mode.equals(RestAPIConstants.VASCO_STEP_THREE))
				{
					gtpUser = loginApiService.processVascoRegThreeHandler(runData, loginRequest, resultData, mode);
					currentMode = RestAPIConstants.VASCO_STEP_THREE;
					companyName = gtpUser.getCompany();
					inValidateSession = loginApiService.isSessionValid(runData, loginRequest, currentMode);
				}
				Audit.saveContext(runData);

			}
			else
			{
				String msg = msgText.append(loggedInUser.getName()).append(" has already logged in.").toString();
				LOG.error(msg);
				Object[] args =
				{ loggedInUser.getName() };
				restExceptionBuilder.buildErrorMessage(
						request,
							resJSON,
							RestAPIConstants.RESPONSE,
							RestAPIConstants.FAILED);
				restExceptionBuilder.buildErrorMessage(
						request,
							resJSON,
							RestAPIConstants.ERROR_MESSAGE,
							RestAPIConstants.USER_LOGGED_IN,
							args);
				restExceptionBuilder.buildErrorMessage(resJSON, resultData);
				// Set SSO secret token in header if login API is called in unification context
				setSecurityToken(runData, response, true);
				return resultData;
			}
		}
		if (hasInvalidUserErrors(request, resJSON, gtpUser, resultData)) 
		{
			return resultData;
		}
		if (hasUserInactiveOrLockedErrors(request, resJSON, gtpUser, resultData, msgText))
		{
			return resultData;
		}
		// next mode handling
		ILoginHandler nextHandler = LoginUtils.getNextLoginHandler(runData, gtpUser, currentMode);
		if (null != nextHandler)
		{
			nextMode = nextHandler.myModeName();
			if (hasNextmodeErrors(request, resJSON, nextMode, currentMode, gtpUser, loggedInUser, resultData, msgText)) {
				return resultData;
			}
		}
		
		// Retrieve the company
		if(JetspeedResources.getString(ClientConstants.SSO_LOGIN_ENABLE).equals(SSO_LOGIN_ENABLE)) {
			SSORequestParameter param = new SSORequestParameter(runData);
			company = GTPSecurity.getCompany(param.Get_Company_Abbv_Name());
		} else {
		company = GTPSecurity.getCompany(gtpUser.getCompany_abbv_name());
		}
		//Adding userId into session to use it as identifier when user object is been removed from session
		runData.getSession().setAttribute(RestAPIConstants.USERID, gtpUser.getIdAsObj().toString());
		ActionLoader.getInstance().exec(
				runData,
				JetspeedResources.getString(
						TurbineConstants.ACTION_ACCESS_CONTROLLER_KEY,
						TurbineConstants.ACTION_ACCESS_CONTROLLER_DEFAULT));
		
		// BoardRateService boardRateService = (BoardRateService) TurbineServices.getInstance().getService(BoardRateService.SERVICE_NAME);
		// boardRateService.setDirty();
		firstName = StringUtils.isEmpty(gtpUser.getFirstName()) ? "" : gtpUser.getFirstName();
		lastName = StringUtils.isEmpty(gtpUser.getLastName()) ? "" : gtpUser.getLastName();

		if(inValidateSession){
			nextMode = (!LoginUtils.getLoginmodes().isEmpty()) ? LoginUtils.getLoginmodes().get(0) : LoginUtils.MODE_NORMAL;
		}
		
		if(StringUtils.isBlank(nextMode)){
			performPostAuthenticationCore(runData, gtpUser, response);	
		}
		runData.save();
		String dashboardScreenType = company.getDashboard_screen_type();
		boolean classicUXHomeCorporateCheck = false;
		if (BusinessCodes.N010_CUSTOMER.equalsIgnoreCase(gtpUser.getCompanyType())
						&& (!DefaultResourceProvider.ENABLE_UXADDON
							||	(StringUtils.isBlank(dashboardScreenType)
									|| (StringUtils.isNotBlank(dashboardScreenType)
											&& BusinessCodes.N446_CLASSIC_UX_DASHBOARD
													.equalsIgnoreCase(dashboardScreenType)))))
		{
			classicUXHomeCorporateCheck = true;
		}
		if (BusinessCodes.N010_BANK.equalsIgnoreCase(gtpUser.getCompanyType())
				|| BusinessCodes.N010_BANK_GROUP.equalsIgnoreCase(gtpUser.getCompanyType())
					|| classicUXHomeCorporateCheck)
		{
			classicUXHome = true;
		}
		resJSON.put("mode", nextMode);
		resJSON.put("company", companyName);
		resJSON.put("user", companyName + " / " + firstName + " " + lastName);
		resJSON.put("classicUXHome", classicUXHome);
		resJSON.put("redirectionURL", redirectionURL);
		resJSON.put("tokentype", gtpUser.getReauthMode());
		resJSON.put("baseCurrency", Utils.getBaseCurrency(runData));
	    resJSON.put(RestAPIConstants.LANGUAGE, gtpUser.getLanguage());
		if (RestAPIConstants.CHANGE_PASSWORD_QA.equalsIgnoreCase(nextMode))
		{
			resJSON.put("email", email);
			resJSON.put("phone", phone);
		}
		runData.getTemplateInfo()
				.setTemp(
						TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
							resJSON.toString().getBytes(StandardCharsets.UTF_8));
		resultData = appendJSONResponse.addSuccessResponse(runData, gtpUser, LoginResponseData.class);
	
		if (RestAPIConstants.ACCEPT_TERMS.equalsIgnoreCase(nextMode))
		{
			Map<String, Object> tandcMap = new HashMap<>();
			tandcMap.put("tandctext", loginApiService.getTermsAndCondtionsText(userSelectedLanguage,gtpUser.getOwnerBankAbbvname()));
			loginApiService.addToObjectData(resultData, tandcMap);
		}
		if (RestAPIConstants.OTP_AUTH.equalsIgnoreCase(nextMode) || RestAPIConstants.OTP_AUTH_VALIDATE.equalsIgnoreCase(nextMode))
		{
			if(gtpUser.getEmail() != null) {
				Map<String, Object> emailMap = new HashMap<>();
				emailMap.put("email", SecurityUtils.maskEmailId(gtpUser.getEmail()));
				if (gtpUser.getPhone() != null) {
					emailMap.put("phone", SecurityUtils.maskPhoneNumber(gtpUser.getPhone()));
				}
				loginApiService.addToObjectData(resultData, emailMap);
			}

			/* The below code is kept only for the purpose of debug and get the OTP value for Developers
			   Please don't enable the below code and check-in */
			
			/*if(runData.getSession().getAttribute("otpvalue") != null)
			{
				Map<String, Object> otpMap = new HashMap<>();
				otpMap.put(PASS_KEY,runData.getSession().getAttribute("otpvalue"));
				loginApiService.addToObjectData(resultData, otpMap);
			}*/
		}
		if (RestAPIConstants.VASCO_STEP_ONE.equalsIgnoreCase(nextMode))
		{
			LOG.info("After exit handler "+nextMode+"  :  Mode type"+ gtpUser.getReauthMode());
			loginApiService.addParametersToLog(runData);
			Map<String, Object> vascoStepMap = populateaVascoStepDetails(loginRequest, gtpUser);
			loginApiService.addToObjectData(resultData, vascoStepMap);
		}
		if(RestAPIConstants.VASCO_STEP_TWO.equalsIgnoreCase(nextMode)) {
			LOG.info("After exit handler "+nextMode+"  :  Mode type"+ gtpUser.getReauthMode());
			Map<String, Object> vascoStepMap = populateaVascoStepDetails(loginRequest, gtpUser);
			loginApiService.populateDateForSecondScreen(vascoStepMap, gtpUser);
			loginApiService.addToObjectData(resultData, vascoStepMap);
		}
		if(RestAPIConstants.VASCO_STEP_THREE.equalsIgnoreCase(nextMode)) {
			LOG.info("After exit handler "+nextMode+"  :  Mode type"+ gtpUser.getReauthMode());
			Map<String, Object> vascoStepMap = populateaVascoStepDetails(loginRequest, gtpUser);
			loginApiService.populateDateForThridScreen(vascoStepMap, gtpUser);
			loginApiService.addToObjectData(resultData, vascoStepMap);
		}
		// hook to process any post processing required for login response/next mode handling for custom implmented login handler
		loginApiService.postProcessCustomLoginHandler(runData, loginRequest, resultData, currentMode, nextMode);
		if(inValidateSession && DefaultResourceProvider.INVALIDATE_SESSION_AFTER_PASS_WORD_CHANGE){
			TurbineSession.removeSession(runData.getSession());
			runData.getSession().invalidate();
		}
		
		LOG.info(" Triggering the user session procerssing  ...");
		if (DefaultResourceProvider.ENABLE_LOGIN_LOGOUT_SESSION) {
			UniqueUserSessionService uniqueUserSessionService = (UniqueUserSessionService) 
					TurbineServices.getInstance().getService(TechnicalResourceProvider.UNIQUE_USER_SESSION_NAME);
			uniqueUserSessionService.handleUserSession(runData, gtpUser);
		}
		return resultData;
	}
    
	/**
	 * This method is to frame the Next mode related errors.
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param request
	 * @param resJSON
	 * @param nextMode
	 * @param currentMode
	 * @param gtpUser
	 * @param loggedInUser
	 * @param resultData
	 * @param msgText
	 * @return
	 */
	protected boolean hasNextmodeErrors(HttpServletRequest request, JSONObject resJSON, String nextMode,
			String currentMode, GTPUser gtpUser, GTPUser loggedInUser, LoginResponseData resultData,
			final StringBuilder msgText) {
		boolean nextModeErrorFlg = false;
		if (currentMode.equals(nextMode) && loggedInUser != null)
		{
			Object[] args =
			{ gtpUser.getName(), currentMode };
			String msg = msgText.append(gtpUser.getName())
					.append(" has already logged in ")
					.append(currentMode)
					.append(".")
					.toString();
			LOG.error(msg);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.RESPONSE,
						RestAPIConstants.FAILED);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.ERROR_MESSAGE,
						RestAPIConstants.USER_CURRENT_MODE,
						args);
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			nextModeErrorFlg = true;
		}
		return nextModeErrorFlg;
	}


	/**
	 * This method is for handling the errors User Inactive or Loacked scenarios.
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param request
	 * @param resJSON
	 * @param gtpUser
	 * @param resultData
	 * @param msgText
	 * @return
	 */
	protected boolean hasUserInactiveOrLockedErrors(HttpServletRequest request, JSONObject resJSON, GTPUser gtpUser,
			LoginResponseData resultData, final StringBuilder msgText) {
		boolean userLockedOrInactiveFlg = false;
		if (((BusinessCodes.N020_LOCK).equals(gtpUser.getActvFlag())))
		{
			String msg = msgText.append(gtpUser.getName()).append(" Locked.").toString();
			LOG.error(msg);
			Object[] args =
			{ gtpUser.getName() };
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.RESPONSE,
						RestAPIConstants.FAILED);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.ERROR_MESSAGE,
						RestAPIConstants.USER_INACTIVE,
						args);
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			userLockedOrInactiveFlg = true;
		}
		else if (!((BusinessCodes.N020_ACTIVE).equals(gtpUser.getActvFlag())))
		{
			String msg = msgText.append(gtpUser.getName()).append(" not active.").toString();
			LOG.error(msg);
			Object[] args =
			{ gtpUser.getName() };
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.RESPONSE,
						RestAPIConstants.FAILED);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.ERROR_MESSAGE,
						RestAPIConstants.USER_INACTIVE,
						args);
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			userLockedOrInactiveFlg = true;
		}
		return userLockedOrInactiveFlg;
	}


	/**
	 * This method is for handling the invalid user scenario.
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param request
	 * @param resJSON
	 * @param gtpUser
	 * @param resultData
	 * @return
	 */
	protected boolean hasInvalidUserErrors(HttpServletRequest request, JSONObject resJSON, GTPUser gtpUser,
			LoginResponseData resultData) {
		boolean invalidUserFlg = false;
		if (gtpUser == null)
		{
			String msg = "Insufficient inputs to process the request.";
			LOG.error(msg);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.RESPONSE,
						RestAPIConstants.FAILED);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.ERROR_MESSAGE,
						RestAPIConstants.INSUFFICIENT_DATA);
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			invalidUserFlg = true;
		}
		return invalidUserFlg;
	}

	/**
	 * Check the User credentials missing and generate the errors.
	 * This method could be overwritten for customization scenarios.
	 * 
	 * @param request
	 * @param resJSON
	 * @param username
	 * @param companyName
	 * @param password
	 * @param resultData
	 * @return
	 */
	protected boolean hasUserCredentailMissingErrors(HttpServletRequest request, JSONObject resJSON, String username,
			String companyName, String password, LoginResponseData resultData) {
		boolean usercredentialsMissingFlg = false;
		if ((!DefaultResourceProvider.SSO_ENABLED) && (StringUtils.isEmpty(companyName)
				|| StringUtils.isEmpty(username)
					|| StringUtils.isEmpty(password)))
		{
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.RESPONSE,
						RestAPIConstants.FAILED);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.ERROR_MESSAGE,
						RestAPIConstants.INSUFFICIENT_DATA);
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			usercredentialsMissingFlg = true;
		}
		return usercredentialsMissingFlg;
	}


	private LoginResponseData validateUserOTP(GTPRunData runData, HttpServletRequest request, JSONObject resJSON ) throws GTPException
	{
	GTPUser gtpUser = runData.getGtpUser();
	LoginResponseData resultData = new LoginResponseData();
	 if (StringUtils.isNotEmpty(gtpUser.getEmail()))
		{
			runData.getParameters().add(RestAPIConstants.EMAIL, runData.getUser().getEmail());
			ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.OTP_AUTH_VALIDATE);
			gtpUser = loginHandler.handleMyMode(runData);
			if(StringUtils.isNotEmpty(runData.getParameters().getString("OTP_VERIFY_ERROR")) &&
    				StringUtils.equalsIgnoreCase(runData.getParameters().getString("OTP_VERIFY_ERROR"), TRUE)) {
    			restExceptionBuilder.buildErrorMessage(
    					request,
    						resJSON,
    						RestAPIConstants.RESPONSE,
    						RestAPIConstants.FAILED);
    			restExceptionBuilder.buildErrorMessage(
    					request,
    						resJSON,
    						RestAPIConstants.ERROR_MESSAGE,
    						"OTP_VERIFY_ERROR");
    			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
    			return resultData;
    		}else if(StringUtils.isNotEmpty(runData.getParameters().getString(OTP_EXPIRE)))
			{
				restExceptionBuilder.buildErrorMessage(
						request,
							resJSON,
							RestAPIConstants.RESPONSE,
							RestAPIConstants.FAILED);
				restExceptionBuilder.buildErrorMessage(
						request,
							resJSON,
							RestAPIConstants.ERROR_MESSAGE,
							RestAPIConstants.OTP_EXPIRE_TIMEOUT);
				restExceptionBuilder.buildErrorMessage(resJSON, resultData);
				return resultData;
			}
			else if((StringUtils.isEmpty(runData.getParameters().getString(VALID)) && StringUtils.isNotEmpty(runData.getSession().getAttribute(OTP_INVALID_MAX_COUNT).toString()) && Integer.parseInt(runData.getSession().getAttribute(OTP_INVALID_MAX_COUNT)
					.toString()) <= DefaultResourceProvider.RESEND_OTP_MAX_COUNT))
			{
				restExceptionBuilder.buildErrorMessage(
						request,
							resJSON,
							RestAPIConstants.RESPONSE,
							RestAPIConstants.FAILED);
				restExceptionBuilder.buildErrorMessage(
						request,
							resJSON,
							RestAPIConstants.ERROR_MESSAGE,
							RestAPIConstants.INVALID_OTP);
				restExceptionBuilder.buildErrorMessage(resJSON, resultData);
				return resultData;
			}
			else if(runData.getSession().getAttribute(OTP_INVALID_MAX_COUNT)!=null && Integer.parseInt(runData.getSession().getAttribute(OTP_INVALID_MAX_COUNT)
					.toString()) > DefaultResourceProvider.RESEND_OTP_MAX_COUNT)
        	{
				gtpUser.setActvFlag(BusinessCodes.N020_LOCK);
			saveUserToDB(runData, gtpUser);
        	}
			resultData.setCompany(gtpUser.getCompany());
		}
		else
		{
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.RESPONSE,
						RestAPIConstants.FAILED);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.ERROR_MESSAGE,
						RestAPIConstants.INSUFFICIENT_DATA);
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			return resultData;
		}
	 return resultData;
	}


	protected LoginResponseData sendOTPForUser(GTPRunData runData,
			HttpServletRequest request, JSONObject resJSON ,GTPUser loggedInUser) throws GTPException
	{
		LoginResponseData resultData = new LoginResponseData();
		GTPUser gtpUser = runData.getGtpUser();
		if (StringUtils.isNotEmpty(gtpUser.getEmail()))
		{
			String resendOtpSession = runData.getSession().getAttribute(RESEND_OTP_MAX_COUNT) != null ? runData.getSession().getAttribute(RESEND_OTP_MAX_COUNT).toString(): "";
        	if(StringUtils.isEmpty(resendOtpSession) || Integer.parseInt(runData.getSession().getAttribute(RESEND_OTP_MAX_COUNT)
					.toString()) <= DefaultResourceProvider.RESEND_OTP_MAX_COUNT)
        	{
				runData.getParameters()
				.add(RestAPIConstants.EMAIL, runData.getUser().getEmail());
				ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.OTP_AUTH);
				gtpUser = loginHandler.handleMyMode(runData);
			}
			else
			{
				gtpUser = loggedInUser;
				runData.getParameters().add(INVALIATE_SESSION, TRUE);
			}
    		if(StringUtils.isNotEmpty(runData.getParameters().getString("OTP_SEND_ERROR")) &&
    				StringUtils.equalsIgnoreCase(runData.getParameters().getString("OTP_SEND_ERROR"), TRUE)) {
    			restExceptionBuilder.buildErrorMessage(
    					request,
    						resJSON,
    						RestAPIConstants.RESPONSE,
    						RestAPIConstants.FAILED);
    			restExceptionBuilder.buildErrorMessage(
    					request,
    						resJSON,
    						RestAPIConstants.ERROR_MESSAGE,
    						"OTP_SEND_ERROR");
    			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
    			return resultData;
    		}
        	resultData.setCompany(gtpUser.getCompany());
		}
		else
		{
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.RESPONSE,
						RestAPIConstants.FAILED);
			restExceptionBuilder.buildErrorMessage(
					request,
						resJSON,
						RestAPIConstants.ERROR_MESSAGE,
						RestAPIConstants.INSUFFICIENT_DATA);
			restExceptionBuilder.buildErrorMessage(resJSON, resultData);
			return resultData;
		}
		return resultData;
	}
	


	@GetMapping(value = "/login/username", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> isUniqueUserId(HttpServletRequest request,
			HttpServletResponse response,
			@RequestParam(value = "newusername", required = true) String newusername)
			throws DataBackendException, GTPException
	{
		GTPUser user = null;
		boolean userExists = false;
		user = restAPISessionHandler.getGTPUserFromSession(request, null);
		JSONObject json = new JSONObject();
		if (user == null)
		{
			ExceptionUtils.throwException("User Login", "User not logged in");
		}
		else
		{
			// Check the user has the correct permissions to access this screen
			String permission = CUSTOMER_USER_PERMISSION;
			if (!GTPSecurityCheck.hasPermission(user.getACL(), permission, user.getEntities())) 
			{
		        return new ResponseEntity<>("User does not have the required permission.", HttpStatus.FORBIDDEN);
		    }
			if (StringUtils.isBlank(newusername) || !Utils.validateLoginId(newusername))
			{
				ExceptionUtils.throwException("newusername", "User Id cannot contain empty or special characters");
			}

			userExists = GTPSecurity.accountExists(newusername.toUpperCase(), GTPSecurity.getCompany(user.getCompany()));
		}
				// accountExists will return true if given user id already exists, we need to return false if
		// user id is not unique, hence negating the result and passing in response
		json.put("userNameExists", userExists);
		return new ResponseEntity<>(json.toString(), HttpStatus.OK);

	}

	private void performPostAuthenticationCore(GTPRunData data, GTPUser user, HttpServletResponse response) throws GTPException {

		try
		{
			// Manage language - Sets to Perm Storage
			user.setLanguage(LoginUtils.getToBeStoredLanguage(user));
			// Retrieve user's entities - Sets to Temp Storage
			user.setEntities(
					Entity.retrieveFromUser(Integer.toString(user.getCompanyId()), user.getName()));
			// Set the last_login date and time - Sets to Perm Storage
			user.updateLastLogin();
			// Mark the user as being logged in. - Sets to Temp Storage
			user.setHasLoggedIn(Boolean.TRUE);
			// Remove the USER_MODE
			user.setTemp(LoginUtils.USER_MODE, "");
			// The login is succesfull, we reset the login attempts - Sets to Perm Storage
			user.setLoginAttempts(0);
			saveUserToDB(data, user);
			// Reset jurisidction to synchronized groups, roles, permissions set.
			GTPSecurity.resetJurisdictionCache();
			//CSRF Check
			RestAPIUtils.setCSRFSecurityToken(data, response);
		    
			// set access token
			if (JetspeedResources.getBoolean(JetspeedResources.OIDC_ENABLED, false) && DefaultResourceProvider.UX_ENABLE_ACCESS_TOKEN)
			{
				RestAPIUtils.setAccessToken(data);
			}
			// The action was successfully executed, remove it from the data
			data.setAction(null);
		}
		catch (Exception e)
		{
			// catch any kind of exception and throw it back as GTPException so we take care of logging
			// and auditing the exception
			throw new GTPException(data, "Exception in performing post authentication tasks...", e);
		}
	
	}	

	
	/**
	 * Build and returns the Auditable object with the content to be audited.
	 *
	 * @param item1
	 * @param message
	 * @param data
	 * @return Auditable with context
	 */
	protected Auditable getLoginAuditContext(String item1, String message, RunData data)
	{
		AuditItem item = new LoginAuditItem();
		GTPUser logedInUser = (GTPUser) data.getUser();
		String userName = LoginUtils.getUserNameFromDataParameters(data);
		String companyName = LoginUtils.getCompanyNameFromDataParameters(data);
		if ((null != logedInUser) && !StringUtils.isEmpty(logedInUser.getUserName()))
		{
			userName = logedInUser.getUserName();
			companyName = logedInUser.getCompany_abbv_name();
		}
		item.getItem_id1().setValue(userName + "-" + item1);
		item.getItem_id2().setValue(companyName);
		item.getType().setValue(BusinessCodes.N087_USER);
		StringBuilder buffer = new StringBuilder();
		buffer.append("login_id".toUpperCase())
				.append(": ")
				.append(item.getItem_id1().getValue())
				.append("\n");
		buffer.append("company_abbv_name".toUpperCase())
				.append(": ")
				.append(item.getItem_id2().getValue())
				.append("\n");
		if (null != message)
		{
			buffer.append("message".toUpperCase()).append(": ").append(message).append("\n");
		}
		else
		{
			buffer.append("message".toUpperCase()).append(": ").append(data.getMessage()).append("\n");
		}
		item.getContext().setValue(buffer.toString());
		return item;
	}
	
	/**
	 * Performs all the required settings and not meant for persistence of user object to DB after the
	 * complete authentication.
	 *
	 * @param data
	 * @param user
	 * @param company
	 * @param isFirstLogin
	 * @throws GTPException
	 */
	protected void performPostAuthenticationCustom(RunData data, GTPUser user, GTPCompany company,
			boolean isFirstLogin) throws GTPException
	{
		// send notification for first time login
		if (DefaultResourceProvider.ALERT_MESSAGE_ENABLED && isFirstLogin)
		{
			// send notifications
			sendNotifications(user);
		}
		// set the max file upload limit for the logged in user
		if (StringUtils.isNotEmpty(company.getAttachmentMaxUploadSize()))
		{
			data.getSession().setAttribute("maxFileUploadLimit", company.getAttachmentMaxUploadSize());
		}
		if (!TargetDeviceUtils.getTargetDeviceService().getTargetDevice(data).isMobile())
		{
			populateDeepLinkingSetUp(data);
		}
	}
	
	/**
	 * Send notification to the user. Notification can be e-mail or SMS
	 *
	 * @param user
	 * @throws GTPException
	 */
	@SuppressWarnings("rawtypes")
	protected void sendNotifications(GTPUser user) throws GTPException
	{
		try
		{
			Bundle emailBundle = Interfaces.getBundle(EMAIL_BUNDLE);
			Bundle smsBundle = Interfaces.getBundle(SMS_BUNDLE);
			Timestamp currentDateTime = new Timestamp(System.currentTimeMillis());
			if (emailBundle != null)
			{
				HashMap emailMap = new HashMap();
				emailBundle.getEnvironment()
						.setEntry(
								TechnicalResourceProvider.INTERFACE_USER_ENVIRONMENT,
									Interfaces.clone(user));
				Object[] args =
				{ user.getFirstName(), user.getName(),
						ConvertTools.timestampToDateTimeString(currentDateTime, user.getLanguage()) };
				emailMap.put("USER", user);
				emailMap.put("ARGS", args);
				emailBundle.run(emailMap);
			}
			if (smsBundle != null)
			{
				HashMap smsMap = new HashMap();
				smsBundle.getEnvironment()
						.setEntry(
								TechnicalResourceProvider.INTERFACE_USER_ENVIRONMENT,
									Interfaces.clone(user));
				Object[] args =
				{ user.getFirstName(), user.getName(),
						ConvertTools.timestampToDateTimeString(currentDateTime, user.getLanguage()) };
				smsMap.put("USER", user);
				smsMap.put("ARGS", args);
				smsBundle.run(smsMap);
			}
		}
		catch (Exception e)
		{
			LOG.error("An error occured during the interfaces jobs at sendNotifications call", e);
		}
	}
	
	/**
	 * Populate the required information into rundata for deeplinking facilitation.
	 *
	 * @param data
	 */
	protected void populateDeepLinkingSetUp(RunData data)
	{
		String nextScreen = data.getParameters().getString(NEXT_SCREEN, "");
		String landingPageProduct = (String) data.getUser().getPerm("landing_product");
		String companyType = (String) data.getUser().getPerm("COMPANY_TYPE");
		String queryString = data.getParameters().getString(QUERY_STRING, "");
		StringBuilder redirectURL;
		if (!nextScreen.isEmpty()
				&& nextScreen.equals("GTPHome")
					&& companyType.equals("03")
					&& DefaultResourceProvider.LANDING_PAGE_ENABLE
					&& StringUtils.isNotEmpty(landingPageProduct))
		{
			nextScreen = Utils.getScreenName(landingPageProduct, null);
		}
		if ((nextScreen != null) && !nextScreen.equals(LoginUtils.HOME_SCREEN_CLASS))
		{
			// This is a redirect request. The user would have bookmarked a Portal deeplink clicked on it
			redirectURL = new StringBuilder(EngineContext.getContextPath())
					.append(EngineContext.getServletPath())
					.append("/screen/")
					.append(nextScreen);
			if ((queryString != null) && !"".equals(queryString))
			{
				redirectURL.append("?").append(SecurityUtils.decodeHTML(queryString));
			}
			data.setRedirectURI(redirectURL.toString());
		}
	}
	
	/**
	 * Set SSO secret token in header if login API is called in unification context
	 * @param runData RunData object
	 * @param response HttpServletResponse object
	 * @param userLoggedIn whether user is already logged in or not
	 * @throws GTPException
	 */
	protected void setSecurityToken(GTPRunData runData, HttpServletResponse response, boolean userLoggedIn) throws GTPException
	{
		GTPUser gtpUser = null;

		if (DefaultResourceProvider.CASH_UNIFICATION)
		{
			ApplicationCache applicationCache = ApplicationCache.getInstance();
			gtpUser = runData.getGtpUser();
			
			LOG.info("Setting the security token for user {}" , gtpUser.getName());

			// remove the cached data for existing session and invalidate the session
			if (userLoggedIn)
			{
				Collection activeSessions = TurbineSession.getSessionsForUser(gtpUser);
				Iterator iterator = activeSessions.iterator();
				HttpSession session = null;
				while (iterator.hasNext())
				{
					session = (HttpSession) iterator.next();
					if (session != null && applicationCache.getCachedData(session.getId()) != null)
					{
						applicationCache.removeFromCache(session.getId());
						session.invalidate();
					}
				}
			}
			
			// create a new security token
			String securedToken = SecuredTokenUtils.generateSecurityToken(gtpUser);
			String sessionId = runData.getRequest().getSession().getId();
			final CachedObject cachedObject = new CachedObject(sessionId);
			applicationCache.updateCacheData(securedToken, cachedObject);
			response.setHeader(SSOConstants.TOKEN, securedToken);
			LOG.info("Security token set for user {}" , gtpUser.getName());
		}
	}
		
	/**
	 * Save the user to DB.
	 *
	 * @param data Turbine information.
	 * @exception GTPException
	 */
	protected void saveUserToDB(RunData data, GTPUser user)
	{
		try
		{
			// Begin Transaction
			PoolBrokerService.beginTransaction();
			GTPSecurity.updateUser(user);
			// commit Transaction
			PoolBrokerService.commitTransaction();
		}
		catch (Exception e)
		{
			try
			{
				LOG.error("Exception while updating/saving the user into DB", e);
				// Rollback Transaction
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				LOG.error(
						"Exception while rollback - due to Exception while updating/saving the user into DB",
							ee);
			}
		}
		}
		/**
		 * Populate the Vasco details for successive steps
		 * 
		 * @param loginRequest
		 * @param gtpUser
		 * @return
		 */
		private Map<String, Object> populateaVascoStepDetails(LoginRequest loginRequest, GTPUser gtpUser) {
			String accountUserName = gtpUser.getName();
	        String accountCompanyName = gtpUser.getCompany_abbv_name();
	        String accountName = accountCompanyName+"."+accountUserName;
			Map<String, Object> vascoStepMap = new HashMap<>();
			vascoStepMap.put(VASCO_PRIMARY_KEY_WEB, loginRequest.getVascoData().getVasco_primary_key_web());
			vascoStepMap.put(VASCO_SERIAL_NUMBER_WEB, loginRequest.getVascoData().getVasco_serial_number_web());
			vascoStepMap.put(VASCO_MOBILE_NUMBER_WEB, loginRequest.getVascoData().getVasco_mobile_number_web());
			vascoStepMap.put(VASCO_TOKEN_WEB, loginRequest.getVascoData().getVasco_token_web());
			vascoStepMap.put(VASCO_ACCOUNT_NAME_WEB, accountName);
			vascoStepMap.put(VASCO_FINGER_PRINT_WEB, loginRequest.getVascoData().getVasco_finger_print_web());
			vascoStepMap.put(VASCO_OTP_WEB, loginRequest.getVascoData().getVasco_OTP_web());
			return vascoStepMap;
	}
}