package com.misys.portal.webservices.apis.services;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.PasswordMismatchException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.finastra.openapi.exception.ValidationFieldException;
import com.finastra.openapi.model.validation.ValidationFailure;
import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.common.actions.TermsAndConditionsModeHandler;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.services.ILoginHandler;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.db.ExtendableGTPUserImpl;
import com.misys.portal.security.util.PasswordInvalidException;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.exception.ExceptionUtils;
import com.misys.portal.webservices.apis.pojo.request.LoginRequest;
import com.misys.portal.webservices.apis.pojo.response.LoginResponseData;

public class LoginApiServiceImpl extends TurbineBaseService implements LoginApiService
{
	
	private static final String  NEW_PASS_WORD = "newPassword";
	
	private static final String  NEW_PASS_WORD_CONFIRM = "newPasswordConfirm";
	
	private static final String  EMAIL = "email";
	
	private static final String  PHONE = "phone";
	
	private static final String  NEW_USERNAME = "newUserName";
	
	private static final String  PASS_WORD_ERROR_MESSAGE = "Password cannot be empty and must be in the format : " + DefaultResourceProvider.PASSWORD_CHARSET;
	
	private static final String OLD_PASWORD = "old_password";
	
	private static final String OLD_PASWORD_ERROR_MESSAGE = "Old Password is Incorrect";
	public static final String VASCO_PRIMARY_KEY_WEB = "vasco_primary_key_web";
	
	public static final String VASCO_MOBILE_NUMBER_WEB = "vasco_mobile_number_web";
	
	public static final String VASCO_TOKEN_WEB = "vasco_token_web";
	
	public static final String VASCO_SERIAL_NUMBER_WEB = "vasco_serial_number_web";
	
	public static final String VASCO_FINGER_PRINT_WEB = "vasco_finger_print_web";
	
	public static final String VASCO_ACCOUNT_NAME_WEB = "vasco_account_name_web";
	
	public static final String VASCO_OTP_WEB = "vasco_OTP_web";
	
	public static final String VASCO_PRIMARY_KEY = "vasco_primary_key";
	
	public static final String VASCO_MOBILE_NUMBER = "vasco_mobile_number";
	
	public static final String VASCO_TOKEN = "vasco_token";
	
	public static final String VASCO_SERIAL_NUMBER = "vasco_serial_number";
	
	public static final String VASCO_FINGER_PRINT = "vasco_finger_print";
	
	public static final String VASCO_ACCOUNT_NAME = "vasco_account_name";
	
	public static final String VASCO_OTP = "vasco_OTP";
	
	private static final Logger LOG = LoggerFactory.getLogger(LoginApiServiceImpl.class);
	
	
	/**
	 * Validates all the parameters of Login Change Password Request
	 * 
	 * @param loginRequest
	 * @param user
	 * @throws DataBackendException
	 * @throws CompanyNotFoundException
	 * @throws GTPException
	 */
	public void validateChangePasswordRequest(LoginRequest loginRequest, GTPUser user, RunData runData) throws GTPException, DataBackendException {
		
		String email = loginRequest.getRequestData().getEmail();
		String phone = loginRequest.getRequestData().getPhone();
		
		String currentUserName = user.getUserName();
		String newUserName = loginRequest.getRequestData().getNewUserName();
		List<ValidationFailure> validationList = new ArrayList<>();
        
		if(null != loginRequest.getRequestData().getEmail())
		{
			validateEmailUniqueness(loginRequest,validationList, user);
		}
		
		validatePasswordFields(loginRequest,validationList,runData);
		
		if(StringUtils.isBlank(email) || !Utils.performRegexValidation(email, DefaultResourceProvider.EMAIL_FORMAT_REGEX))
		{
			ExceptionUtils.addToValidationList(validationList,EMAIL, "Email must be in format : " + DefaultResourceProvider.EMAIL_FORMAT_REGEX);
		}
		if(StringUtils.isBlank(phone) || !Utils.performRegexValidation(phone, DefaultResourceProvider.MOBILE_FORMAT_REGEX) || phone.length() > DefaultResourceProvider.MOBILE_FORMAT_MAXLENGTH)
		{
			ExceptionUtils.addToValidationList(validationList,PHONE, "Phone must be in format : " + DefaultResourceProvider.MOBILE_FORMAT_REGEX + " and lenght cannot exceed beyond " + DefaultResourceProvider.MOBILE_FORMAT_MAXLENGTH +" characters");
		}
		if (StringUtils.isNotBlank(newUserName) && !Utils.validateLoginId(newUserName))
		{
			ExceptionUtils.addToValidationList(validationList,NEW_USERNAME, "New User Id must be in the format :" + DefaultResourceProvider.LOGINID_VALIDATION_REGEX);
		}
		if (StringUtils.isNotBlank(newUserName) && StringUtils.isNotBlank(currentUserName) && StringUtils.equals(newUserName.toUpperCase(), currentUserName.toUpperCase()))
		{
			ExceptionUtils.addToValidationList(validationList,NEW_USERNAME, "New user ID cannot be same as old user ID");
		}
		if (StringUtils.isNotBlank(newUserName) && GTPSecurity.accountExists(newUserName.toUpperCase(), GTPSecurity.getCompany(user.getCompany())))
		{
			ExceptionUtils.addToValidationList(validationList,NEW_USERNAME, "New user name already exists");
		}
		
		if(!validationList.isEmpty()){
			LOG.debug("");
			throw new ValidationFieldException(validationList);	 	
		}
	
	}
	
	public void validateEmailUniqueness(LoginRequest loginRequest,List<ValidationFailure> validationList, GTPUser user) throws GTPException{
		
		String emailToValidate = loginRequest.getRequestData().getEmail();
		String company = user.getCompany_abbv_name();
		boolean isFirstLogin = LoginUtils.checkUserFirstLoggedIn(user);
		if(DefaultResourceProvider.FORGOTPASSWORD_SHOW)
		{
			if(emailToValidate!=null && isFirstLogin && !Utils.checkUniqueEmail(emailToValidate, user.getEmail(), company, user.getId()))
			{
				ExceptionUtils.addToValidationList(validationList,EMAIL, "Email Id: " + emailToValidate + " already exists.");	
				throw new ValidationFieldException(validationList);	 
			}
		}
	}
	public void validatePasswordFields(LoginRequest loginRequest, List<ValidationFailure> validationList,
			RunData runData){
		
		String oldPassword = runData.getParameters().getString(LoginUtils.PASSWORD);
		String newPassword = runData.getParameters().getString(RestAPIConstants.PASS_KEY_VAL);
		String confirmNewPassword  = runData.getParameters().getString(RestAPIConstants.PASS_KEY_CONFIRM);
		
		GTPUser user = (GTPUser) runData.getUser();
		
		if(StringUtils.isBlank(oldPassword))
		{
			ExceptionUtils.addToValidationList(validationList, "password", "Current Password cannot be empty");
		}else {
			try {
				GTPSecurity.authenticate(user, oldPassword);
			} catch (PasswordMismatchException | UnknownEntityException | DataBackendException e) {
				ExceptionUtils.addToValidationList(validationList,OLD_PASWORD, OLD_PASWORD_ERROR_MESSAGE);
			}
		}
		if(StringUtils.isNotBlank(newPassword))
		{
			validatePassword(validationList,newPassword,NEW_PASS_WORD);
		}else{
			ExceptionUtils.addToValidationList(validationList,NEW_PASS_WORD, PASS_WORD_ERROR_MESSAGE);
		}
		if(StringUtils.isNotBlank(confirmNewPassword))
		{
			validatePassword(validationList,confirmNewPassword,NEW_PASS_WORD_CONFIRM);
		}else{
			ExceptionUtils.addToValidationList(validationList,NEW_PASS_WORD_CONFIRM, PASS_WORD_ERROR_MESSAGE);
		}
		if(StringUtils.equals(oldPassword, newPassword))
		{
			ExceptionUtils.addToValidationList(validationList, NEW_PASS_WORD, "New Password cannot be same as current password");
		}
		if(StringUtils.isNotBlank(newPassword) &&  StringUtils.isNotBlank(confirmNewPassword) && !StringUtils.equals(newPassword, confirmNewPassword))
		{
			ExceptionUtils.addToValidationList(validationList,NEW_PASS_WORD_CONFIRM, "New password and confirm new password must be same");
		}
		
		
		if(!validationList.isEmpty()){
			throw new ValidationFieldException(validationList);	 	
		}
		
	}
	private void validatePassword(List<ValidationFailure> validationList, String password, String fieldName){
		try{
			GTPSecurity.validatePassword(password);	
		}catch(PasswordInvalidException e){
			ExceptionUtils.addToValidationList(validationList,fieldName, PASS_WORD_ERROR_MESSAGE);	
		}
	}
	
	/**
	 * Returns the localized Terms and conditions for the user based on language selected
	 * 
	 * @param language
	 * @param bankName
	 * @return
	 */
	public Map<Integer, String> getTermsAndCondtionsText(String language,String bankName){
		String baseKey = "TERMS_AND_CONDITIONS_";
		Map<Integer, String> tandcMap = new HashMap<>();
		if(bankLocalizationExists(language, bankName)){
			baseKey = bankName.toUpperCase() + "_" + baseKey;
		}
		for(int i = 1;;i++){
			String key = baseKey + i;
			String text = Localization.getGTPString(language, key);
			if(StringUtils.isBlank(text) || StringUtils.equals(text, key)){
				break;		
			}else{
				tandcMap.put(i, text);
			}
		}
		return tandcMap;
	}
	
	private static boolean bankLocalizationExists(String language, String bankName){
		String bankKey = bankName.toUpperCase() + "_TERMS_AND_CONDITIONS_1";
		String text = Localization.getGTPString(language, bankKey);
		return (StringUtils.isNotBlank(text) && !StringUtils.equals(bankKey, text));
	}
	
	/**
	 * init rundata parameters from login request 
	 */
	public void setRundataParamsFromRequest(GTPRunData runData, LoginRequest loginRequest) {
		runData.getParameters().add(LoginUtils.COMPANYNAME, loginRequest.getUserData().getCompany());
		runData.getParameters().add(LoginUtils.USERNAME, loginRequest.getUserData().getUsername());
		runData.getParameters().add(LoginUtils.PASSWORD, loginRequest.getRequestData().getPassword());
		runData.getParameters().add(RestAPIConstants.PASS_KEY_VAL,loginRequest.getRequestData().getNewPasswordValue());
		runData.getParameters().add(RestAPIConstants.PASS_KEY_CONFIRM,loginRequest.getRequestData().getNewPasswordConfirm());
			if(loginRequest.getVascoData() !=null) {
			runData.getParameters().add(VASCO_PRIMARY_KEY_WEB, loginRequest.getVascoData().getVasco_primary_key_web());
			runData.getParameters().add(VASCO_SERIAL_NUMBER_WEB, loginRequest.getVascoData().getVasco_serial_number_web());
			runData.getParameters().add(VASCO_MOBILE_NUMBER_WEB, loginRequest.getVascoData().getVasco_mobile_number_web());
			runData.getParameters().add(VASCO_TOKEN_WEB, loginRequest.getVascoData().getVasco_token_web());
			runData.getParameters().add(VASCO_ACCOUNT_NAME_WEB, loginRequest.getVascoData().getVasco_account_name_web());
			runData.getParameters().add(VASCO_FINGER_PRINT_WEB, loginRequest.getVascoData().getVasco_finger_print_web());
			runData.getParameters().add(VASCO_OTP_WEB, loginRequest.getVascoData().getVasco_OTP_web());
		}
		
	}
	
	public void postProcessCustomLoginHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode, String nextMode) {
		// TODO Auto-generated method stub
	}
	public GTPUser processCustomLoginHandler(GTPRunData runData, LoginRequest loginRequest, LoginResponseData resultData,
			String currentMode) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/**
	 * to add objectdata to login response object for handling further at client side 
	 * 
	 * @param responseObject
	 * @param map
	 */
	public void addToObjectData(LoginResponseData responseObject, Map<String, Object> map)
	{
		Map<String, Object> objectDataMap;
		if (responseObject.getObjectData().isEmpty())
		{
			objectDataMap = map;
		}
		else
		{
			objectDataMap = responseObject.getObjectData();
			for (Map.Entry<String, Object> entry : map.entrySet())
			{
				objectDataMap.put(entry.getKey(), entry.getValue());
			}
		}
		responseObject.setObjectData(objectDataMap);
	}

	public GTPUser processChangePasswordHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentmode) throws GTPException {
		
		if (null != currentmode && RestAPIConstants.CHANGE_PASS_KEY.equalsIgnoreCase(currentmode)) {
			GTPUser gtpUser = runData.getGtpUser();
			ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.CHANGE_PASS_KEY);
			List<ValidationFailure> validationList = new ArrayList<>();
			String newEmail = loginRequest.getRequestData().getEmail();
			if (StringUtils.isNotBlank(newEmail) && GTPSecurity.isCustomer(gtpUser)) {
				validateEmailUniqueness(loginRequest, validationList, gtpUser);
			}
			validatePasswordFields(loginRequest, validationList, runData);

			runData.getGtpUser().setTemp(LoginUtils.USER_MODE, RestAPIConstants.CHANGE_PASS_KEY);
			return loginHandler.handleMyMode(runData);
		}
		return null;
	}


	public GTPUser processChangePasswordQAHandler(GTPRunData runData, @Valid LoginRequest loginRequest,
			LoginResponseData resultData, String currentmode) throws GTPException {
		if (null != currentmode && RestAPIConstants.CHANGE_PASSWORD_QA.equalsIgnoreCase(currentmode)) {
			GTPUser gtpUser = runData.getGtpUser();
			ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.CHANGE_PASSWORD_QA);
			try {
				validateChangePasswordRequest(loginRequest, gtpUser, runData);
			} catch (DataBackendException e) {
				// TODO Auto-generated catch block
				throw new GTPException(e);
			}
			runData.getParameters().add(RestAPIConstants.NEW_USER_NAME, loginRequest.getRequestData().getNewUserName());
			runData.getParameters().add(RestAPIConstants.PHONE, loginRequest.getRequestData().getPhone());
			runData.getParameters().add(RestAPIConstants.EMAIL, loginRequest.getRequestData().getEmail());
			runData.getGtpUser().setTemp(LoginUtils.USER_MODE, RestAPIConstants.CHANGE_PASSWORD_QA);
			return loginHandler.handleMyMode(runData);
		}
		return null;
	}

	public GTPUser processAcceptTermsHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String mode) throws GTPException {
		if (null != mode && RestAPIConstants.ACCEPT_TERMS.equalsIgnoreCase(mode)) {
			if (loginRequest.getRequestData().getTandCflag() != null) {
				Boolean termsAndCondflag = loginRequest.getRequestData().getTandCflag();
				String tAndCFlagText = termsAndCondflag ? "on" : "off";
				if (termsAndCondflag) {
					runData.getParameters().add(RestAPIConstants.T_AND_C_FLAG, tAndCFlagText);
					ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.ACCEPT_TERMS);
					return loginHandler.handleMyMode(runData);
				} else {
					Audit.updateContext(runData,
							TermsAndConditionsModeHandler.getDeclinedTandCAcceptanceAuditContext(runData),
							BusinessCodes.N019_ACKNOWLEGMENT);

				}
			} else {
				List<ValidationFailure> validationList = new ArrayList<>();
				ExceptionUtils.addToValidationList(validationList, RestAPIConstants.T_AND_C_FLAG,
						"tandcflag Cannot be null. It can be either true or false");
				throw new ValidationFieldException(validationList);
			}
		}
		return null;
	}

	/**
	 * by default, session is set invalid for change password, change password QA modes and decline of accept terms.
	 *
	 */
	public boolean isSessionValid(GTPRunData runData, LoginRequest loginRequest, String currentMode) {

		return (null != currentMode && (DefaultResourceProvider.INVALIDATE_SESSION_AFTER_PASS_WORD_CHANGE 
				&& (RestAPIConstants.CHANGE_PASS_KEY.equalsIgnoreCase(currentMode)
				|| RestAPIConstants.CHANGE_PASSWORD_QA.equalsIgnoreCase(currentMode)
				|| (RestAPIConstants.ACCEPT_TERMS.equalsIgnoreCase(currentMode)
						&& !loginRequest.getRequestData().getTandCflag()))));
	}

	@Override
	public GTPUser processVascoRegOneHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException {
		if (null != currentMode && RestAPIConstants.VASCO_STEP_ONE.equalsIgnoreCase(currentMode)) {
			ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.VASCO_STEP_ONE);
			runData.getGtpUser().setTemp(LoginUtils.USER_MODE, RestAPIConstants.VASCO_STEP_ONE);
			LOG.info("Entering Vasco step one");
			this.addParametersToLog(runData);
			return loginHandler.handleMyMode(runData);
		}
		return null;
	}

	@Override
	public GTPUser processVascoRegTwoHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException {
		if (null != currentMode && RestAPIConstants.VASCO_STEP_TWO.equalsIgnoreCase(currentMode)) {
			ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.VASCO_STEP_TWO);
			runData.getGtpUser().setTemp(LoginUtils.USER_MODE, RestAPIConstants.VASCO_STEP_TWO);
			LOG.info("Entering Vasco step two");
			this.addParametersToLog(runData);
			return loginHandler.handleMyMode(runData);
		}
		return null;
	}

	@Override
	public GTPUser processVascoRegThreeHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException {
		if (null != currentMode && RestAPIConstants.VASCO_STEP_THREE.equalsIgnoreCase(currentMode)) {
			ILoginHandler loginHandler = LoginUtils.getLoginHandler(RestAPIConstants.VASCO_STEP_THREE);
			runData.getGtpUser().setTemp(LoginUtils.USER_MODE, RestAPIConstants.VASCO_STEP_THREE);
			LOG.info("Entering Vasco step three");
			this.addParametersToLog(runData);
			return loginHandler.handleMyMode(runData);
		}
		return null;
	}

	@Override
	public void addParametersToLog(GTPRunData runData) {
		for (Object parameterKey : runData.getParameters().getKeys()) {
			String key =(String) parameterKey;
			String value =(String) runData.getParameters().get(key);
			LOG.info("Parameter  :  Key " + key +" Value : "+ value);
		}
	}

	@Override
	public void populateDateForSecondScreen(Map<String, Object> vascoStepMap, GTPUser gtpUser) {
		ExtendableGTPUserImpl user = (ExtendableGTPUserImpl)gtpUser;
		if(user.getObjectData().getField(VASCO_TOKEN)!=null && user.getObjectData().getField(VASCO_TOKEN).getValue()!=null) {
			vascoStepMap.put(VASCO_TOKEN_WEB, user.getObjectData().getField(VASCO_TOKEN).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_PRIMARY_KEY)!=null && user.getObjectData().getField(VASCO_PRIMARY_KEY).getValue()!=null) {
			vascoStepMap.put(VASCO_PRIMARY_KEY_WEB, user.getObjectData().getField(VASCO_PRIMARY_KEY).getValue().toString());
			vascoStepMap.put(VASCO_PRIMARY_KEY, user.getObjectData().getField(VASCO_PRIMARY_KEY).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_ACCOUNT_NAME)!=null && user.getObjectData().getField(VASCO_ACCOUNT_NAME).getValue()!=null) {
			vascoStepMap.put(VASCO_ACCOUNT_NAME_WEB, user.getObjectData().getField(VASCO_ACCOUNT_NAME).getValue().toString());
			vascoStepMap.put(VASCO_ACCOUNT_NAME, user.getObjectData().getField(VASCO_ACCOUNT_NAME).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_MOBILE_NUMBER)!=null && user.getObjectData().getField(VASCO_MOBILE_NUMBER).getValue()!=null) {
			vascoStepMap.put(VASCO_MOBILE_NUMBER_WEB, user.getObjectData().getField(VASCO_MOBILE_NUMBER).getValue().toString());
			vascoStepMap.put(VASCO_MOBILE_NUMBER, user.getObjectData().getField(VASCO_MOBILE_NUMBER).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_SERIAL_NUMBER)!=null && user.getObjectData().getField(VASCO_SERIAL_NUMBER).getValue()!=null) {
			vascoStepMap.put(VASCO_SERIAL_NUMBER_WEB, user.getObjectData().getField(VASCO_SERIAL_NUMBER).getValue().toString());
			vascoStepMap.put(VASCO_SERIAL_NUMBER, user.getObjectData().getField(VASCO_SERIAL_NUMBER).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_FINGER_PRINT)!=null && user.getObjectData().getField(VASCO_FINGER_PRINT).getValue()!=null) {
			vascoStepMap.put(VASCO_FINGER_PRINT_WEB, user.getObjectData().getField(VASCO_FINGER_PRINT).getValue().toString());
			vascoStepMap.put(VASCO_FINGER_PRINT, user.getObjectData().getField(VASCO_FINGER_PRINT).getValue().toString());
		}
	}

	@Override
	public void populateDateForThridScreen(Map<String, Object> vascoStepMap, GTPUser gtpUser) {
		ExtendableGTPUserImpl user = (ExtendableGTPUserImpl)gtpUser;
		if(user.getObjectData().getField(VASCO_TOKEN)!=null && user.getObjectData().getField(VASCO_TOKEN).getValue()!=null) {
			vascoStepMap.put(VASCO_TOKEN_WEB, user.getObjectData().getField(VASCO_TOKEN).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_PRIMARY_KEY)!=null && user.getObjectData().getField(VASCO_PRIMARY_KEY).getValue()!=null) {
			vascoStepMap.put(VASCO_PRIMARY_KEY_WEB, user.getObjectData().getField(VASCO_PRIMARY_KEY).getValue().toString());
			vascoStepMap.put(VASCO_PRIMARY_KEY, user.getObjectData().getField(VASCO_PRIMARY_KEY).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_ACCOUNT_NAME)!=null && user.getObjectData().getField(VASCO_ACCOUNT_NAME).getValue()!=null) {
			vascoStepMap.put(VASCO_ACCOUNT_NAME_WEB, user.getObjectData().getField(VASCO_ACCOUNT_NAME).getValue().toString());
			vascoStepMap.put(VASCO_ACCOUNT_NAME, user.getObjectData().getField(VASCO_ACCOUNT_NAME).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_MOBILE_NUMBER)!=null && user.getObjectData().getField(VASCO_MOBILE_NUMBER).getValue()!=null) {
			vascoStepMap.put(VASCO_MOBILE_NUMBER_WEB, user.getObjectData().getField(VASCO_MOBILE_NUMBER).getValue().toString());
			vascoStepMap.put(VASCO_MOBILE_NUMBER, user.getObjectData().getField(VASCO_MOBILE_NUMBER).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_SERIAL_NUMBER)!=null && user.getObjectData().getField(VASCO_SERIAL_NUMBER).getValue()!=null) {
			vascoStepMap.put(VASCO_SERIAL_NUMBER_WEB, user.getObjectData().getField(VASCO_SERIAL_NUMBER).getValue().toString());
			vascoStepMap.put(VASCO_SERIAL_NUMBER, user.getObjectData().getField(VASCO_SERIAL_NUMBER).getValue().toString());
		}
		if(user.getObjectData().getField(VASCO_FINGER_PRINT)!=null && user.getObjectData().getField(VASCO_FINGER_PRINT).getValue()!=null) {
			vascoStepMap.put(VASCO_FINGER_PRINT_WEB, user.getObjectData().getField(VASCO_FINGER_PRINT).getValue().toString());
			vascoStepMap.put(VASCO_FINGER_PRINT, user.getObjectData().getField(VASCO_FINGER_PRINT).getValue().toString());
		}
	}
	
	@Override
	public String getUserSelectedLanguage(LoginRequest loginRequest, HttpServletRequest request)
	{   
		String userSelectedLanguage = DefaultResourceProvider.LANGUAGE;
		List<String> availableLanguages = DefaultResourceProvider.AVAILABLE_LANGUAGES;
		if(DefaultResourceProvider.SSO_ENABLED)
		{
		  if( StringUtils.isNotBlank(request.getHeader(RestAPIConstants.LANGUAGE)) &&
			  availableLanguages.contains(request.getHeader(RestAPIConstants.LANGUAGE)))
		  {
	           userSelectedLanguage = request.getHeader(RestAPIConstants.LANGUAGE);
		  }
		}
		else
		{
			if (loginRequest.getUserData().getUserSelectedLanguage() != null
					&& availableLanguages.contains(loginRequest.getUserData().getUserSelectedLanguage()))
			{
				userSelectedLanguage = loginRequest.getUserData().getUserSelectedLanguage();
			}
		}
		request.setAttribute(RestAPIConstants.LANGUAGE, userSelectedLanguage);

		return userSelectedLanguage;
	}

	@Override
	public void setUserSelectedLanguage(GTPUser user, String userSelectedLanguage, HttpServletRequest request) {
		List<String> availableLanguages = DefaultResourceProvider.AVAILABLE_LANGUAGES;
		String userLanguage = DefaultResourceProvider.LANGUAGE;
		if(DefaultResourceProvider.SSO_ENABLED)
		{  
			if (DefaultResourceProvider.SSO_LOGIN_USER_LANGUAGE) 
			{
				userLanguage = user.getLanguage();
			}
			else if (!DefaultResourceProvider.SSO_LOGIN_USER_LANGUAGE && 
			StringUtils.isNotBlank(request.getHeader(RestAPIConstants.LANGUAGE))
						&& availableLanguages.contains(request.getHeader(RestAPIConstants.LANGUAGE)))
			{
				userLanguage = request.getHeader(RestAPIConstants.LANGUAGE);
			}
		}
		else
		{
			if (userSelectedLanguage != null
						&& availableLanguages.contains(userSelectedLanguage))
			{
				userLanguage = userSelectedLanguage;
			}
		}
		if(user != null)
		{
			user.setLanguage(userLanguage);
		}
		request.setAttribute(RestAPIConstants.LANGUAGE, userLanguage);
	}
	
}