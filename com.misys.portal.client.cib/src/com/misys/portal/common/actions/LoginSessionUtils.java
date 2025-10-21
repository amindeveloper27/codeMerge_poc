package com.misys.portal.common.actions;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.turbine.om.security.User;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.db.ExtendableGTPUserImpl;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.util.db.adapter.DBAdapter;

public class LoginSessionUtils {
	
	private static final Logger LOG = LoggerFactory.getLogger(LoginSessionUtils.class);

	private static final String LAST_ACTION_TIME_QUERY = "SELECT DISTINCT  max (a.date_time) FROM "
			+ TechnicalResourceProvider.TABLE_COMPANY
			+ " b , "
			+ TechnicalResourceProvider.TABLE_USER
			+ " c, "
			+ TechnicalResourceProvider.TABLE_AUDIT
			+ " a LEFT OUTER JOIN "
			+ TechnicalResourceProvider.TABLE_AUDIT_ITEM
			+ " d ON a.audit_id    = d.audit_id AND d.master     = 'Y' "
			+ " WHERE a.user_id  = c.user_id AND a.company_id = b.company_id AND "
			+ "(b.owner_id  = ? OR b.company_id  = ? )  AND c.user_id = ? ";
	
	private static final String SECOND_LAST_ACTION_TIME_QUERY = LAST_ACTION_TIME_QUERY
			+ " AND a.date_time NOT IN ( " + LAST_ACTION_TIME_QUERY + " )";	
	
	private static final String NBSP = " ";
	
	protected static final String SSO_LOGIN_ENABLE = "true";
	
	protected static final String LOGOUT_TIME = "logout_time";
	
	protected static final String LOGIN_DURATION = "login_duration";
	
	protected static final String LAST_LOGIN_DURATION = "last_login_duration";
	
	
	/**
	 * Updates previous login duration time when user closes the browser instead logging out.
	 * the time will be difference of last login and present login because present login will
	 * be logout of previous active session
	 * @param data
	 */
	public static void updatePreviousLoginDurationTime(RunData data)
	{
		String language = null;
		GTPUser gtpUser = (GTPUser) data.getUser();
		User user = data.getUser();

		if(gtpUser!=null)
		{
			language = gtpUser.getLanguage();
		}
		else
		{
			language = DefaultResourceProvider.LANGUAGE;
		}
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		ExtendableGTPUserImpl userExt = (ExtendableGTPUserImpl) data.getUser();
		String LastSuccesfullLogin = userExt.getObjectData().getField("last_successful_login").getValue().toString();
		Date currentTime = new Date();
		Date lastLogin =null;
		
		String FormattedcurrentTime = Utils.transformNiceDateTimeZone(
				new Timestamp(currentTime.getTime()),
				(GTPUser) user,
					Utils.SHORT,
					Utils.SHORT);
		
		try {
			
				lastLogin = format.parse(LastSuccesfullLogin);
				currentTime = format.parse(FormattedcurrentTime);
				
			}
		catch (ParseException e) {
		
			LOG.error("ParseException while parsing the data",
						e);
		}

		long diff = currentTime.getTime() - lastLogin.getTime();
		double diffInHours = diff / ((double) 1000 * 60 * 60);
		double diffInMin = (diffInHours - (int) diffInHours) * 60;
		double diffInSec = (diffInMin - (int) diffInMin) * 60;

		String formattedLogin = Utils.transformNiceDateTimeZone(
				new Timestamp(lastLogin.getTime()),
					(GTPUser) user,
					Utils.SHORT,
					Utils.SHORT);
		String formattedLogout = Utils.transformNiceDateTimeZone(
				new Timestamp(currentTime.getTime()),
				(GTPUser) user,
					Utils.SHORT,
					Utils.SHORT);

		data.getParameters().add("loginTime", formattedLogin);
		data.getParameters().add("logoutTime", formattedLogout);
		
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
	
	}
	
	
	/**
	 * This method updates the login duration in case of session time out
	 * @param data
	 */
	public static void UpdateLoginDurationForSessionTimeOut(RunData data) {
		
		
		String language = null;
		GTPUser gtpUser = (GTPUser) data.getUser();
		User user = data.getUser();

		if(gtpUser!=null)
		{
			language = gtpUser.getLanguage();
		}
		else
		{
			language = DefaultResourceProvider.LANGUAGE;
		}
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		ExtendableGTPUserImpl userExt = (ExtendableGTPUserImpl) data.getUser();
		Date currentTime = new Date();
		Date lastLogin =null;
		
		try 
		{
			if(userExt.getObjectData().getField("last_successful_login") != null )
			{
				String LastSuccesfullLogin = userExt.getObjectData().getField("last_successful_login").getValue().toString();
				lastLogin = format.parse(LastSuccesfullLogin);
			} 
			else
			{
				lastLogin = new java.util.Date();
			}
		} 
		catch (ParseException e) {
			LOG.error("ParseException while parsing the data for lastlogin and last successfull logout",
					e);
		}catch (Exception e)
		{
			LOG.error("Exception while parsing the data for lastlogin and last successfull logout",
					e);
		}
		

		String FormattedcurrentTime = Utils.transformNiceDateTimeZone(
				new Timestamp(currentTime.getTime()),
				(GTPUser) user,
					Utils.SHORT,
					Utils.SHORT);
		
		try {
			
			currentTime = format.parse(FormattedcurrentTime);
				
	     }
		catch (ParseException e) {
			
			LOG.error("ParseException while parsing the data",
						e);
		}
	
		long diff = calculateActiveSessionTime(data,lastLogin);
		double diffInHours = diff / ((double) 1000 * 60 * 60);
		double diffInMin = (diffInHours - (int) diffInHours) * 60;
		double diffInSec = (diffInMin - (int) diffInMin) * 60;

		String formattedLogin = Utils.transformNiceDateTimeZone(
				new Timestamp(lastLogin.getTime()),
					(GTPUser) user,
					Utils.SHORT,
					Utils.SHORT);
		String formattedLogout = Utils.transformNiceDateTimeZone(
				new Timestamp(lastLogin.getTime() + diff),
				(GTPUser) user,
					Utils.SHORT,
					Utils.SHORT);

		data.getParameters().add("loginTime", formattedLogin);
		data.getParameters().add("logoutTime", formattedLogout);
		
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
		
	}
	
	/**
	 * This Method calculates total time when the user is logged when he doesnt 
	 * sign out and session timeout happens
	 * @param data
	 * @param lastlogin
	 * @return
	 */
	public static long calculateActiveSessionTime(RunData data,Date lastlogin)
	{	
		GTPUser user = (GTPUser) data.getUser();
		int currentCompanyId = user.getCompanyId();
		int userId = user.getId();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String timestamp = null;
		Date lastSessionActive = null;
		long totalActiveSessionTime = 0;
		
		// And we build the list
		// Get a connection
		try
		{
		con = PoolBrokerService.getConnection();

		// Get the DB adapter
		DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();

		// Store bind values to set to prepared statement
		List<Object> bindVarList = new ArrayList<Object>();
		bindVarList.add(currentCompanyId);
		bindVarList.add(currentCompanyId);
		bindVarList.add(userId);
		bindVarList.add(currentCompanyId);
		bindVarList.add(currentCompanyId);
		bindVarList.add(userId);
		
		stmt = con.prepareStatement(dbAdapter.getQueryWithOuterJoins(SECOND_LAST_ACTION_TIME_QUERY));
		Utils.bindValueToPreparedStatement(stmt, bindVarList);
		rset = stmt.executeQuery();
		
		while (rset.next())
		{
			 timestamp = String.valueOf(rset.getTimestamp(1));
		}
		
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		SimpleDateFormat formatLocal = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		lastSessionActive  = format.parse(timestamp);
		String lastSessionActiveTimeLocalFormat = Utils.transformNiceDateTimeZone(
				new Timestamp(lastSessionActive.getTime()),
				(GTPUser) user,
					Utils.SHORT,
					Utils.SHORT);
		Date lastSessionActiveTime  = formatLocal.parse(lastSessionActiveTimeLocalFormat);
		totalActiveSessionTime = lastSessionActiveTime.getTime() - lastlogin.getTime();
		}
		catch (Exception e)
		{
			LOG.error("Error While retrieving value from query " + LAST_ACTION_TIME_QUERY);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		
		return totalActiveSessionTime;
		
	}
	
}
