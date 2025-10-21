package com.misys.portal.cib.common.actions;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.TurbineConstants;
import org.apache.turbine.om.security.User;
import org.apache.turbine.services.session.TurbineSession;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.PasswordMismatchException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.client.common.tools.ClientUtils;
import com.misys.portal.common.actions.LoginSessionUtils;
import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.common.actions.NormalModeHandler;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.RelativeURI;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.AuditItem;
import com.misys.portal.common.tracer.Auditable;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.services.LoginModeStatus.Status;
import com.misys.portal.common.tracer.InvalidDataException;
import com.misys.portal.common.tracer.LoginAuditItem;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.device.TargetDeviceUtils;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.db.ExtendableGTPUserImpl;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.services.security.authentication.MobileLoginException;

public class CIBNormalModeHandler extends NormalModeHandler {

	private static final Logger LOG = LoggerFactory.getLogger(CIBNormalModeHandler.class);

	private static final String STATUS = "status";

	protected final static String resetPasswordScreen = JetspeedResources.getString("screen.reset.password.login");

	private static final String UN_AUTHORIZED = "unAuthorized";

	private static final String MOBILE_NOT_CONFIURED = "MOBILE_NOT_CONFIURED";

	private static final String FIRST_LOGIN = "first_login";

	private static final String LOGIN_DENIED = "Login Denied";
	public static final String ACTION_DUPLICATE_USER_LOGIN_SESSION_EXCEPTION = "ACTION_DUPLICATE_USER_LOGIN_SESSION_EXCEPTION";

	/**
	 * {@inheritDoc}
	 */
	public boolean amINext(RunData data, GTPUser user) throws GTPException {
		// Nothing
		user.setTemp(LoginUtils.USER_MODE, myModeName());
		return true;

	}

	/**
	 * {@inheritDoc}
	 */
	public URL buildMyScreen(RunData data, StringBuilder xmlResult, HashMap dic) throws GTPException {
		URL stylesheet = null;
		try {
			if (StringUtils.isEmpty(data.getAction()) && dic.get("queryString") != null) {
				dic.put("queryString", SecurityUtils.encodeHTML(dic.get("queryString").toString()));
			}
			populateDataForMyScreen(data, xmlResult, dic);
			stylesheet = myScreen();
		} catch (IOException e) {
			// TODO Review this
			throw new GTPException("", false, e);
		}
		return stylesheet;

	}

	/**
	 * {@inheritDoc}
	 */
	public GTPUser handleMyMode(RunData data) throws GTPException {
		GTPSecurity.validateAllPreviousModes(this.getClass(), data);
		GTPUser user = null;
		try {
			GTPCompany company = getValidCompany(data);
			user = getAuthenticatedUser(data, company);
			/*
			 * Method to check the existing sessions for this user. When duplicate login is
			 * disabled , second login attempt raises Exception.
			 */
			getSessionchecks(user, data, company);
			performPost1FACore(user, data);
			performPost1FACustom(user, data);
			GTPSecurity.setCurrentModeStatus(this.getClass(), Status.PASSED, data);
		} catch (Exception e) {
			GTPSecurity.setCurrentModeStatus(this.getClass(), Status.FAILED, data);
			throw e;
		}

		return user;
	}

	/**
	 * {@inheritDoc}
	 */
	public String myModeName() {
		return LoginUtils.MODE_NORMAL;
	}

	/**
	 * {@inheritDoc}
	 */
	public URL myScreen() throws IOException {
		return PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_SY_LOGIN_URL);
	}

	/**
	 * {@inheritDoc}
	 */
	public void populatePreRequisitsForMyMode(RunData data) throws GTPException {

		// Retrieve an anonymous user.
		GTPUser emptyUser;
		try {
			emptyUser = GTPSecurity.getAnonymousUser();
		} catch (UnknownEntityException e) {
			throw new GTPException("", e);
		}
		// Affect the company, if the specified company has been found
		/*
		 * if (company != null) { emptyUser.setCompanyId(company.getIdAsInt());
		 * emptyUser.setCompany_abbv_name(company.getAbbv_name()); }
		 */
		data.setUser(emptyUser);

		emptyUser.setTemp(LoginUtils.UNBOUND_OVERRIDE, true);
		data.getSession().invalidate();
		setSessionTimeOut(data);

		data.setScreen(LoginUtils.LOGIN_SCREEN_CLASS);

	}

	/**
	 * @param data
	 * @param user
	 * @throws ParseException
	 */
	private void manageConcurrentMPSession(RunData data, GTPUser user) {
		// Remove previous sessions from same user
		boolean hasUserSessionBeenFound = false;
		final Collection activeSessions = TurbineSession.getActiveSessions();

		/*
		 * Finding last succesfull login time and last successfull logout time To
		 * capture session Timeout is when last successfull logout is less than last
		 * successfull login
		 */
		ExtendableGTPUserImpl userLast = (ExtendableGTPUserImpl) data.getUser();
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Date lastLogin = null, logoutFormatted = null;
		try {
			if (userLast.getObjectData().getField("last_successful_login") != null) {
				String LastSuccesfullLogin = userLast.getObjectData().getField("last_successful_login").getValue()
						.toString();
				lastLogin = format.parse(LastSuccesfullLogin);
			} else {
				lastLogin = new java.util.Date();
			}
		} catch (ParseException e) {
			LOG.error("ParseException while parsing the data for lastlogin and last successfull logout", e);
		} catch (Exception e) {
			LOG.error("Exception while parsing the data for lastlogin and last successfull logout", e);
		}

		try {
			if (userLast.getObjectData().getField("logout_time") != null) {
				String LastSuccesfullLogout = userLast.getObjectData().getField("logout_time").getValue().toString();
				logoutFormatted = format.parse(LastSuccesfullLogout);
			} else {
				logoutFormatted = new java.util.Date();
			}
		} catch (ParseException e) {
			LOG.error("ParseException while parsing the data for lastlogin and last successfull logout", e);
		} catch (Exception e) {
			LOG.error("Exception while parsing the data for lastlogin and last successfull logout", e);
		}

		if (!activeSessions.isEmpty()) {
			final Iterator iterator = activeSessions.iterator();
			while (iterator.hasNext()) {
				final HttpSession session = (HttpSession) iterator.next();
				try {
					final User attachedUser = (User) session.getAttribute(User.SESSION_KEY);
					if ((attachedUser != null) && (attachedUser.getId() == user.getId())
							&& !session.getId().equals(data.getSession().getId())) {
						Audit.audit(data, BusinessCodes.N019_JURISDICTION_FAILURE);
						Audit.updateContext(data, getLoginAuditContext(LOGIN_DENIED, "User Session Exists", data),
								BusinessCodes.N019_JURISDICTION_FAILURE);
						Audit.saveContext(data);
						data.getUser().setTemp("BrowserExit", true);
						LoginSessionUtils.updatePreviousLoginDurationTime(data);
						TurbineSession.removeSession(session);
						session.invalidate();
						hasUserSessionBeenFound = true;
						if (!JetspeedResources.getBoolean(JetspeedResources.INTERMEDIATE_SCREEN_BROWSER_CLOSE)) {
							data.getTemplateInfo().removeTemp(TechnicalResourceProvider.AUDIT_ITEMS);
							data.getTemplateInfo().removeTemp(TechnicalResourceProvider.AUDIT_ITEM);
						}
					}
				} catch (IllegalStateException e) {
					// check why the session is invalid
					TurbineSession.removeSession(session);
					LOG.info("Found an invalid but Turbine's Active Session", e);
				}

			}
			if (hasUserSessionBeenFound) {
				LoginUtils.setErrorMessageOnScreen(data, "LOGIN_SESSIONS_REMOVED");
			}
		} else if (logoutFormatted.getTime() < lastLogin.getTime()) {
			LoginSessionUtils.UpdateLoginDurationForSessionTimeOut(data);
		}
		/*
		 * Note the time when user logins and saves it in user objectdata required when
		 * user closed browser and logs in again,lastduration should be proper
		 */
		Date currentTime = new Date();
		String userLastLogin = Utils.transformNiceDateTimeZone(new Timestamp(currentTime.getTime()), user, Utils.SHORT,
				Utils.SHORT);
		user.setPerm("last_successful_login", userLastLogin);
		try {
			GTPSecurity.updateUser(user);

		} catch (UnknownEntityException e) {

			LOG.error("Exception while updating the user while saving loginTime", e);
		} catch (DataBackendException e) {

			LOG.error("Exception while updating the user while saving loginTime", e);
		}

		// Add current session in the list of active sessions
		if (TurbineSession.getSession(data.getSession().getId()) == null) {
			TurbineSession.addSession(data.getSession());
		}
	}

	/**
	 * @param user
	 * @param data
	 * @throws ParseException
	 */
	private void recreateSessionAndCookie(GTPUser user, RunData data) {
		user.setTemp(LoginUtils.UNBOUND_OVERRIDE, true);
		TurbineSession.removeSession(data.getSession());
		data.getSession().invalidate();
		setSessionTimeOut(data);
		data.setUser(user);
		// below line data.save() bind the user to session.
		data.save();
		manageConcurrentMPSession(data, user);
	}

	private void setSessionTimeOut(RunData data) {
		LOG.debug("In GTPLoginUserQA - before performing the setSessionTimeOut activity: - START");
		if (null != data.getUser()) {
			LOG.debug("In GTPLoginUserQA - setSessionTimeOutGTP - session ID and User: " + data.getSession().getId()
					+ " ----- " + data.getUser().getName());
		}
		LOG.debug("In GTPLoginUserQA - session creation time: " + new Date(data.getSession().getCreationTime()));
		LOG.debug("In GTPLoginUserQA - session last access time: " + new Date(data.getSession().getLastAccessedTime()));
		LOG.debug("In GTPLoginUserQA - session max interval: " + data.getSession().getMaxInactiveInterval());
		LOG.debug("In GTPLoginUserQA - session is New: " + data.getSession().isNew());
		LOG.debug("In GTPLoginUserQA - before performing the setSessionTimeOut activity: - END");

		int timeout = JetspeedResources.getInt(TurbineConstants.SESSION_TIMEOUT_KEY,
				TurbineConstants.SESSION_TIMEOUT_DEFAULT);
		if (timeout != TurbineConstants.SESSION_TIMEOUT_DEFAULT) {
			data.getSession().setMaxInactiveInterval(timeout);
		}

		LOG.debug("In GTPLoginUserQA - after performing the setSessionTimeOut activity: - START");
		if (null != data.getUser()) {
			LOG.debug("In GTPLoginUserQA - setSessionTimeOutGTP - session ID and User: " + data.getSession().getId()
					+ " ----- " + data.getUser().getName());
		}
		LOG.debug("In GTPLoginUserQA - session creation time: " + new Date(data.getSession().getCreationTime()));
		LOG.debug("In GTPLoginUserQA - session last access time: " + new Date(data.getSession().getLastAccessedTime()));
		LOG.debug("In GTPLoginUserQA - session max interval: " + data.getSession().getMaxInactiveInterval());
		LOG.debug("In GTPLoginUserQA - session is New: " + data.getSession().isNew());
		LOG.debug("In GTPLoginUserQA - after performing the setSessionTimeOut activity: - END");

	}

	/**
	 * Retrieves the user object based on the passed credentials. Throws
	 * GTPException If credentials are wrong.
	 * 
	 * @param data
	 * @param company
	 * @return authenticated GTPUser
	 * @throws GTPException
	 */
	protected GTPUser getAuthenticatedUser(RunData data, GTPCompany company) throws GTPException {
		String username = LoginUtils.getUserNameFromDataParameters(data);
		String password = LoginUtils.getPasswordFromDataParameters(data);

		GTPUser user = null;
		try {
			if (!ClientUtils.isAlphaNumeric(username)) {
				throw new InvalidDataException("Special Characters are not allowed in username");
			}
			user = GTPSecurity.getUser(username, company);
			if (DefaultResourceProvider.SOFTLOCK_ENABLE) {
				// GTPSecurity.updateUser(user);
				if (user.getActvFlag().equalsIgnoreCase(BusinessCodes.N020_ACTIVE)) {
					setLockedTimeToNull(user);
				}
			}

			// Verify if user is active
			if (BusinessCodes.N020_LOCK.equals(user.getActvFlag())) {
				// show the general Account locked exception message back to the user -
				// To Avoid the Account harvesting attack.
				// Raja: (can we really prevent it in this case?? or the message should be
				// ACTION_USER_LOGIN_NACK ?)
				LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_LOCKED");
				LOG.info(" User " + user.getName() + "/" + user.getCompany() + " is locked.");
				throw new GTPException("", false);
			}

			else if (!BusinessCodes.N020_ACTIVE.equals(user.getActvFlag())) {
				// show the general NACK exception message back to user - To Avoid the Account
				// harvesting
				// attack
				LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_INACT");
				LOG.info(" User " + user.getName() + "/" + user.getCompany() + " is not active.");
				throw new GTPException("", false);
			}

			user = GTPSecurity.getAuthenticatedUser(username, password, company);

		}
		// Exception in retrieving the user with the given username for the given
		// company
		catch (UnknownEntityException e) {
			// Handle the login attempts counter and the message to be displayed
			increaseLoginAttempts(data, user);
			// show the general NACK exception message back to user - To Avoid the Account
			// harvesting
			// attack
			LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_NACK");

			LOG.info("User with the name" + username + " is not existing for the company " + company.getAbbv_name());

			throw new GTPException(e.getMessage(), false, e);
		}
		// Handle the mismatched (not a correct) password
		catch (PasswordMismatchException pme) {
			checkSoftLock(user);
			// Handle the login attempts counter and the message to be displayed
			increaseLoginAttempts(data, user);

			// ErrormessageOnScreen should have been done inside method
			// increaseLoginAttempts

			LOG.info("Password for the user " + username + "/" + company.getAbbv_name() + " is not correct.");

			throw new GTPException(
					"Password for the user " + username + "/" + company.getAbbv_name() + " is not correct.", false);
		} catch (DataBackendException e) {
			throw new GTPException(e);
		} catch (InvalidDataException inve) {
			LOG.error("Special characters are not allowed in username", inve);
			LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_ATTEMPT");
		}

		return user;

	}
	
	private void checkSoftLock(GTPUser user) 
	{
		if (DefaultResourceProvider.SOFTLOCK_ENABLE) 
		{
			try {
				long timeLapse = 0;
				if(user != null && user.getLastLockedTime()!=null) 
				{
					//Time difference (in minutes) between currentTime and lockedTime of the user
					timeLapse = TimeUnit.MILLISECONDS.toMinutes(new Timestamp(new Date().getTime()).getTime() - user.getLastLockedTime().getTime());
				}
				if (user != null && user.getActvFlag().equalsIgnoreCase(BusinessCodes.N020_SOFTLOCK) && timeLapse >= Long.parseLong(DefaultResourceProvider.MAX_LOCKED_OUT_TIME)) 
				{
					//Time has been lapsed.
					if(user.getLoginAttempts() >= Integer.parseInt(DefaultResourceProvider.MAX_LOGIN_ATTEMPTS)) 
					{
						user.setLoginAttempts(0);
					}
					user.setActvFlag(BusinessCodes.N020_ACTIVE);
				}
			} catch (Exception e) {
				LOG.error("User error when checking for softlock", e);
			}
		}
	}

	private void setLockedTimeToNull(GTPUser user) 
	{
		Connection con = null;
		PreparedStatement ps = null;
		
		try
		{
			con = PoolBrokerService.getConnection();
			ps = con.prepareStatement("UPDATE GTP_USER SET LOCKED_TIME = NULL, ACTV_FLAG = ?, LOGIN_ATTEMPTS = ? WHERE USER_ID = ?");
			ps.setString(1, user.getActvFlag());
			ps.setInt(2, user.getLoginAttempts());
			ps.setInt(3, user.getId());
			ps.executeUpdate();
		} 
		catch(Exception e) 
		{
			LOG.error("Exception while updating timestamp", e);
		}
		finally
		{
			Utils.closeResources(con, ps);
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
	protected Auditable getLoginAuditContext(String item1, String message, RunData data) {
		AuditItem item = new LoginAuditItem();
		item.getItem_id1().setValue(LoginUtils.getUserNameFromDataParameters(data) + "-" + item1);
		item.getItem_id2().setValue(LoginUtils.getCompanyNameFromDataParameters(data));
		item.getType().setValue(BusinessCodes.N087_USER);
		StringBuffer buffer = new StringBuffer();
		buffer.append("login_id".toUpperCase()).append(": ").append(item.getItem_id1().getValue()).append("\n");
		buffer.append("company_abbv_name".toUpperCase()).append(": ").append(item.getItem_id2().getValue())
				.append("\n");
		if (null != message) {
			buffer.append("message".toUpperCase()).append(": ").append(message).append("\n");
		} else {
			buffer.append("message".toUpperCase()).append(": ").append(data.getMessage()).append("\n");
		}
		item.getContext().setValue(buffer.toString());
		return item;
	}

	/**
	 * Returns the company object based on the company name passed in the login
	 * screen.
	 * 
	 * @param data
	 * @return GTPCompany
	 * @throws GTPException
	 */
	protected GTPCompany getValidCompany(RunData data) throws GTPException {

		// Retrieve the company
		GTPCompany company = null;
		String pCompanyType = DefaultResourceProvider.LOGIN_TYPE;
		String companyType = "";
		try {
			String companyAbbvName = LoginUtils.getCompanyNameFromDataParameters(data);
			if (!Utils.isCharactersExcludeSpace(companyAbbvName)) {
				throw new InvalidDataException("Space is not allowed in company");
			}
			company = GTPSecurity.getCompany(companyAbbvName);
		} catch (CompanyNotFoundException e) {
			Audit.audit(data, BusinessCodes.N019_JURISDICTION_FAILURE);
			if (data.getUser() == null) {
				data.setMessage("CompanyNotFoundException");
			}
			Audit.updateContext(data, getLoginAuditContext(LOGIN_DENIED, "Invalid Company", data),
					BusinessCodes.N019_JURISDICTION_FAILURE);
			Audit.saveContext(data);
			LOG.debug("Company with the name" + LoginUtils.getCompanyNameFromDataParameters(data) + " is not existing");
			// show the general NACK exception message back to user - To Avoid the Account
			// harvesting
			// attack
			LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_NACK");

			throw new GTPException(e.getMessage(), false, e);

		} catch (InvalidDataException in) {
			LOG.error("Space is not allowed in company", in);
			LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_ATTEMPT");
		} catch (GTPException e) {
			LOG.debug("Error at method getValidCompany", e);

			if (!StringUtils.isEmpty(e.getMessage())
					&& (e.getMessage().contains("SQL Error") || e.getMessage().contains("E10002"))) {
				LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_TECHNICAL_ERROR");
			} else {
				// show the general NACK exception message back to user - To Avoid the Account
				// harvesting
				// attack
				LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_NACK");
			}

			throw new GTPException(e.getMessage(), false);
		}
		if (company != null) {

			companyType = company.getType();
			if ("CUSTOMER".equalsIgnoreCase(pCompanyType)) {
				if (!(BusinessCodes.N010_CUSTOMER.equals(companyType)
						|| BusinessCodes.N010_CUSTOMER_GROUP.equals(companyType)
						|| BusinessCodes.N010_COUNTERPARTY.equals(companyType))) {
					// show the general NACK exception message back to user - To Avoid
					// the Account harvesting
					// attack
					LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_NACK");
					LOG.error("Company with the name" + company.getName() + " is not associated with customer site.");
					throw new GTPException("", false);
				}
			} else if ("BANK".equalsIgnoreCase(pCompanyType)) {
				if (!(BusinessCodes.N010_BANK.equals(companyType)
						|| BusinessCodes.N010_BANK_GROUP.equals(companyType))) {
					// show the general NACK exception message back to user - To Avoid
					// the Account harvesting
					// attack
					LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_NACK");
					LOG.error("Company with the name" + data.getParameters().getString("company", "")
							+ " is not existing in Bank ");
					throw new GTPException("", false);
				}
			}

			// Verify the status of the company - do this only in case of the
			// type:customer
			if (DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST.contains(company.getType())) {
				if (!BusinessCodes.N020_ACTIVE.equals(company.getActvFlag())) {
					LOG.debug("Company " + company.getAbbv_name() + " is not active.");

					// show the general NACK exception message back to user - To Avoid the Account
					// harvesting
					// attack
					LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_NACK");

					throw new GTPException("", false);
				}
			}
		}
		return company;
	}

	/**
	 * Increase the login attempts in the case of wrong password.
	 * 
	 * @param data Turbine information.
	 * @exception GTPException
	 */
	protected void increaseLoginAttempts(RunData data, GTPUser user) {
		// Handle the login attempts counter
		Integer count = user.getLoginAttempts();

		if (count == 0) {
			count = new Integer("1");
		} else {
			count = new Integer(count.intValue() + 1);
		}
		user.setLoginAttempts(count);

		// If user is already locked (this is not the case in reality)
		if (BusinessCodes.N020_LOCK.equals(user.getActvFlag())) {
			LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_LOCKED");
		} else if (count.compareTo(new Integer(DefaultResourceProvider.MAX_LOGIN_ATTEMPTS)) >= 0) {
			if (!DefaultResourceProvider.SOFTLOCK_ENABLE) {
				user.setActvFlag(BusinessCodes.N020_LOCK);
				user.setLastLocedTime(new java.sql.Timestamp(new java.util.Date().getTime()));
				LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_LOCKED");
			} else {
				user.setActvFlag(BusinessCodes.N020_SOFTLOCK);
				LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_SOFTLOCKED");
			}
			user.setLastLocedTime(new java.sql.Timestamp(new java.util.Date().getTime()));
		} else {
			LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_NACK");
		}

		saveUserToDB(data, user);
	}

	/**
	 * Performs the required settings and persistence of user object to DB after the
	 * completion of 1FA authentication.
	 * 
	 * @param user
	 * @param data
	 * @throws GTPException
	 */
	protected void performPost1FACore(GTPUser user, RunData data) throws GTPException {
		try {
			String userBankTimeZone = String
					.valueOf(data.getSession().getAttribute(TechnicalResourceProvider.SESSION_USER_BANK_TIME_ZONE));
			if ("null".equals(userBankTimeZone)) {
				userBankTimeZone = DefaultResourceProvider.TIMEZONE;
				GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());

				if (GTPSecurity.isBank(company)) {
					userBankTimeZone = (!StringUtils.isEmpty(company.getTimeZone())) ? company.getTimeZone()
							: userBankTimeZone;
				} else {
					GTPCompany bank = GTPSecurity.getCompany(company.getOwner_id());
					userBankTimeZone = (!StringUtils.isEmpty(bank.getTimeZone())) ? bank.getTimeZone()
							: userBankTimeZone;
				}
			}

			if (TargetDeviceUtils.getTargetDeviceService().getTargetDevice(data).isMobile()) {
				hasMobilePermssions(user, data);
			}

			// Manage language - Sets to Perm Storage
			user.setLanguage(LoginUtils.getToBeStoredLanguage(user));

			// Set has1FALoggedIn Flag - Sets to Temp Storage
			user.getTempStorage().put("HAS_ONE_FA_LOGGED_IN", true);

			String datePattern = "E MMM dd HH:mm:ss yyyy";
			SimpleDateFormat formatter = new SimpleDateFormat(datePattern);
			TimeZone t = TimeZone.getTimeZone(userBankTimeZone);
			formatter.setTimeZone(t);
			Date currentTime = new Date();
			String currentBankTime = formatter.format(currentTime);
			SimpleDateFormat parser = new SimpleDateFormat(datePattern);
			Date currentBankDate = parser.parse(currentBankTime);

			// Set the IFA Last Login - Sets to Perm Storage
			user.setOneFALastLogin(currentBankDate);

			// The login is succesfull, we reset the login attempts - Sets to
			// Perm Storage
			user.setLoginAttempts(0);

			saveUserToDB(data, user);

			data.setUser(user);

			Audit.audit(data, BusinessCodes.N019_ACKNOWLEGMENT);
			Audit.updateContext(data, getLoginAuditContext("1FA Success", "1FA Success", data),
					BusinessCodes.N019_ACKNOWLEGMENT);
		}
		// Catch Mobile Login Exception which is throwed when no permission or mobile
		// web disabled
		// This will be caught in GTPLoginAction
		catch (MobileLoginException mobileLoginException) {
			throw mobileLoginException;
		} catch (Exception e) {
			throw new GTPException(data, "Exception in setting the User into RunData's Session after 1FA", e);
		}
	}

	/**
	 * Performs the required settings and not meant for persistence of user object
	 * to DB after the completion of 1FA authentication.
	 * 
	 * @param user
	 * @param data
	 */
	protected void performPost1FACustom(GTPUser user, RunData data) {
		// 1. create new session after user 1fa login artf924757
		// 2. add the E2EECookie
		// 3. Save the User object into the new session.
		recreateSessionAndCookie(user, data);

		// set the max file upload limit for the logged in user
		try {
			GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
			if (StringUtils.isNotEmpty(company.getAttachmentMaxUploadSize())) {
				data.getSession().setAttribute("maxFileUploadLimit", company.getAttachmentMaxUploadSize());
			}
		} catch (Exception ex) {
			LOG.error("No company found", ex);
		}
	}

	private static void hasMobilePermssions(GTPUser user, RunData data)
			throws GTPException, DataBackendException, UnknownEntityException

	{
		GTPAccessControlList acl = (GTPAccessControlList) data.getSession()
				.getAttribute(GTPAccessControlList.SESSION_KEY + ".user");
		// If Acl is null first fetch it.
		if ((acl == null)) {
			acl = GTPSecurity.getACL(user);
		}
		// Check if Customer has Mobile Permissions
		if (!DefaultResourceProvider.MOBILE_WEB_ENABLED) {
			data.getTemplateInfo().setTemp(MOBILE_NOT_CONFIURED, BusinessCodes.N034_NO);
			LoginUtils.setErrorMessageOnScreen(data, "MOBILE_NOT_CONFIURED");
			throw new MobileLoginException(data, "Mobile Web not enabled", new GTPException(data));
		}
		if (!acl.hasPermission(PermissionsResourceProvider.MOBILE_ACCESS)) {
			data.getTemplateInfo().setTemp(STATUS, UN_AUTHORIZED);
			data.getTemplateInfo().setTemp(FIRST_LOGIN, BusinessCodes.N034_NO);
			LoginUtils.setErrorMessageOnScreen(data, "NO_MOBILE_ACCESS");
			throw new MobileLoginException(data, "No access to Mobile Web", new GTPException(data));
		} else if (LoginUtils.checkUserFirstLoggedIn(user)
				&& !acl.hasPermission(PermissionsResourceProvider.MOBILE_FIRST_LOGIN_ALLOWED,
						PermissionsResourceProvider.GTP_DEFAULT_GROUP)) {
			data.getTemplateInfo().setTemp(STATUS, UN_AUTHORIZED);
			data.getTemplateInfo().setTemp(FIRST_LOGIN, BusinessCodes.N034_YES);
			LoginUtils.setErrorMessageOnScreen(data, "NO_FIRST_MOBILE_LOGIN_PERMISSION");
			throw new MobileLoginException(data, "No access to Mobile Web first Login", new GTPException(data));
		}
	}

	/**
	 * Populate the required data to render the screen for this handlers's
	 * mode/state.
	 * 
	 * @param data
	 * @param xmlResult
	 * @param dic
	 */
	protected void populateDataForMyScreen(RunData data, StringBuilder xmlResult, HashMap dic) {

		// set the language change url
		String languageChangeUrl = new RelativeURI(data, LoginUtils.LOGIN_SCREEN_CLASS).toString();
		dic.put("languageChangeUrl", SecurityUtils.encodeHTML(languageChangeUrl));
	}

	/**
	 * Save the user to DB.
	 * 
	 * @param data Turbine information.
	 * @exception GTPException
	 */
	protected void saveUserToDB(RunData data, GTPUser user) {

		try {
			// Begin Transaction
			PoolBrokerService.beginTransaction();

			GTPSecurity.updateUser(user);

			// commit Transaction
			PoolBrokerService.commitTransaction();
		} catch (Exception e) {
			try {
				LOG.error("Exception while updating/saving the user into DB", e);
				// Rollback Transaction
				PoolBrokerService.rollbackTransaction();
			} catch (Exception ee) {
				LOG.error("Exception while rollback - due to Exception while updating/saving the user into DB", ee);
			}
		}
	}

	/**
	 * Validates the duplicate sessions with same user credentials across server
	 * nodes, (Applicable for a multi node scenario).
	 * 
	 * @param user
	 * @param data
	 * @param company
	 * @throws GTPException
	 */
	protected void getSessionchecks(GTPUser user, RunData data, GTPCompany company) throws GTPException {
		try {
			if ((!DefaultResourceProvider.PORTAL_DUPLICATE_SESSIONS_ALLOWED)
					&& (!DefaultResourceProvider.SESSIONS_RETENTION_POLICY_DISCARD_OLD)
					&& (GTPSecurity.checkAnySessionExistsinDBForCurrenTuser(user))) {
				data.setUser(user);
				String errorMsg = "User with the name " + user.getName() + " for the company " + company.getAbbv_name()
						+ " is already logged in ";
				data.setMessage(ACTION_DUPLICATE_USER_LOGIN_SESSION_EXCEPTION);
				Audit.updateContext(data, getLoginAuditContext(LOGIN_DENIED, "Duplicate login atempt", data),
						BusinessCodes.N019_JURISDICTION_FAILURE);
				Audit.audit(data, BusinessCodes.N019_JURISDICTION_FAILURE);
				LOG.info(errorMsg);
				GTPException exception = new GTPException(ACTION_DUPLICATE_USER_LOGIN_SESSION_EXCEPTION, false);
				exception.appendUserMessage(ACTION_DUPLICATE_USER_LOGIN_SESSION_EXCEPTION);
				throw exception;
			}
		} catch (DataBackendException e) {
			LOG.error(" Error in accessing the user session from DB ", e);
			throw new GTPException(" Error in accessing the user session from DB  ", e);
		}

	}

}
