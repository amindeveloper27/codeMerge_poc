package com.misys.portal.webservices.apis.services;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.turbine.services.Service;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;

import com.finastra.openapi.model.validation.ValidationFailure;
import com.misys.portal.common.services.ILoginHandler;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.pojo.request.LoginRequest;
import com.misys.portal.webservices.apis.pojo.response.LoginResponseData;

/**
 * @author shyamcha
 * 
 * login API service
 */
public interface LoginApiService extends Service {
	
	public static final String SERVICE_NAME = "LoginApiService";
	
	
	/**
	 * init rundata parameters from login request 
	 * 
	 * @param loginRequest 
	 * @param runData 
	 * 
	 */
	public void setRundataParamsFromRequest(GTPRunData runData, @Valid LoginRequest loginRequest);
	
	
	/**
	 * to handle if any post-processing of current mode/pre-processing of next mode 
	 * required for custom login handler implementation.
	 * 
	 * </br>
	 * any data required for consuming at client side for processing, 
	 * update json response object {@link LoginResponseData} using {@link LoginApiService#addToObjectData(LoginResponseData, Map)}
	 *  
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param currentMode
	 * @param nextMode
	 */
	public void postProcessCustomLoginHandler(GTPRunData runData, LoginRequest loginRequest, LoginResponseData resultData, String currentMode, String nextMode);
	
	/**
	 * to handle any preconditions/validations for processing custom login handler </br>
	 * 
	 * initialize custom login handler and invoke {@link ILoginHandler#handleMyMode(RunData)}
	 * based on requirements
	 * 
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param currentMode
	 */
	public GTPUser processCustomLoginHandler(GTPRunData runData, LoginRequest loginRequest, LoginResponseData resultData, String currentMode);
	
	/**
	 * Validates all the parameters of Login Change Password Request
	 * 
	 * @param loginRequest
	 * @param user
	 * @throws DataBackendException
	 * @throws GTPException
	 */
	public void validateChangePasswordRequest(LoginRequest loginRequest, GTPUser user, RunData runData) throws GTPException, DataBackendException;

	/**
	 * @param loginRequest
	 * @param validationList
	 * @param runData
	 */
	public void validatePasswordFields(LoginRequest loginRequest, List<ValidationFailure> validationList,
			RunData runData);

	/**
	 * Returns the localized Terms and conditions for the user based on language selected
	 * 
	 * @param language
	 * @param bankName
	 * @return
	 */
	public Object getTermsAndCondtionsText(String userSelectedLanguage, String ownerBankAbbvname);
	
	/**
	 * to add any required objectdata to login response object
	 * 
	 * @param responseObject
	 * @param map
	 */
	void addToObjectData(LoginResponseData responseObject, Map<String, Object> map);

	
	/**
	 * validates email uniqueness
	 * 
	 * @param loginRequest
	 * @param validationList
	 * @param gtpUser
	 * @throws GTPException 
	 */
	public void validateEmailUniqueness(LoginRequest loginRequest, List<ValidationFailure> validationList,
			GTPUser gtpUser) throws GTPException;


	/**
	 * change password mode processing.
	 * 
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param currentMode
	 * @return
	 * @throws GTPException
	 */
	public GTPUser processChangePasswordHandler(GTPRunData runData, @Valid LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException;


	/**
	 * change password QA mode processing
	 * 
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param mode
	 * @return
	 * @throws GTPException
	 */
	public GTPUser processChangePasswordQAHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String mode) throws GTPException;


	/**
	 * Accept terms mode handling
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param currentMode
	 * @return
	 * @throws GTPException
	 */
	public GTPUser processAcceptTermsHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException;
	
	
	/**
	 * is current mode session valid after handler processing.
	 * 
	 * currently, session is set invalid for change password, change password QA modes.
	 * 
	 * @param runData
	 * @param loginRequest
	 * @param currentMode
	 * @return
	 */
	public boolean isSessionValid(GTPRunData runData, LoginRequest loginRequest, String currentMode);
		/**
	 * Vasco step one mode handling
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param currentMode
	 * @return
	 * @throws GTPException
	 */
	public GTPUser processVascoRegOneHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException;
			/**
	 * Vasco step two mode handling
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param currentMode
	 * @return
	 * @throws GTPException
	 */
	public GTPUser processVascoRegTwoHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException;
			/**
	 * Vasco step three mode handling
	 * @param runData
	 * @param loginRequest
	 * @param resultData
	 * @param currentMode
	 * @return
	 * @throws GTPException
	 */
	public GTPUser processVascoRegThreeHandler(GTPRunData runData, LoginRequest loginRequest,
			LoginResponseData resultData, String currentMode) throws GTPException;
			/**
	 * Adding parameters to log
	 * @param runData
	 */
	public void addParametersToLog(GTPRunData runData);
	
	
	/**
	 * Populate the second vasco screen
	 * 
	 * @param currentMode
	 * @param gtpUser 
	 */
	public void populateDateForSecondScreen(Map<String, Object> vascoStepMap, GTPUser gtpUser);
	
	/**
	 * Populate the third vasco screen
	 * 
	 * @param currentMode
	 * @param gtpUser
	 */
	public void populateDateForThridScreen(Map<String, Object> vascoStepMap, GTPUser gtpUser);
	
	
	public String  getUserSelectedLanguage(LoginRequest loginRequest, HttpServletRequest request);
	
	public void setUserSelectedLanguage(GTPUser user, String userSelectedLanguage, HttpServletRequest request);
;	
}