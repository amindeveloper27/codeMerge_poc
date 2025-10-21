package com.misys.portal.client.common.tools;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import org.apache.commons.lang.StringUtils;

import com.misys.portal.client.common.resources.ClientBindingCodesResourceProvider;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.services.db.PoolBrokerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class ClientUtils
{

	private static final Logger LOG = LoggerFactory.getLogger(ClientUtils.class);
	
	private static final String SQL_SELECT_PO_RECORDS_WITH_ACTIVE_FSCM_PROGRAMME ="select count(*) from "
			+ TechnicalResourceProvider.TABLE_PRODUCT_PO +" po , " + TechnicalResourceProvider.TABLE_COMPANY 
			+" company where company.company_id = ? and (po.buyer_abbv_name = ? or po.seller_abbv_name = ?)"
			+ " and po.fscm_programme_code = ? and po.product_code = ? and po.prod_stat_code <> ?"; 
	
	private static final String SQL_SELECT_CPTY_WITH_ACTIVE_FSCM_PROGRAMME = "select count(*) from "
			+TechnicalResourceProvider.TABLE_PRODUCT_PO+ "  where (buyer_abbv_name = ? or seller_abbv_name = ?)"
			+ " and fscm_programme_code = ?  and product_code = ?  and prod_stat_code <> ?"; 

	
	public String GetDateFromLongDate(String LongDate, String language)
	{
		SimpleDateFormat formatter = new SimpleDateFormat(Localization
				.getGTPString(language, "DATE_TIME_FORMAT")
				.trim());
		
		Date actionDate = new Date(Long.parseLong(LongDate));
		
		return formatter.format(actionDate);
	}
	
	public String GetUserActionForV3(String ActionCode, String language)
	{
		String ActionDescription = "";
		
		if (ClientBindingCodesResourceProvider.LEVEL_CREATION.equals(ActionCode)) 
		{
			ActionDescription = Localization.getGTPString(language, "Transfer_Details_Creation");
			
		}
		else if (ClientBindingCodesResourceProvider.LEVEL_CREATION_PARTAUTHORIZATION.equals(ActionCode)) 
		{
			ActionDescription = Localization.getGTPString(language,"Transfer_Details_Creation_Part_authorisation");
		}
		else if (ClientBindingCodesResourceProvider.LEVEL_CREATION_FULLAUTHORIZATION.equals(ActionCode))
		{
			ActionDescription = Localization.getGTPString(language,"Transfer_Details_Creation_authorisation");
		}
		else if (ClientBindingCodesResourceProvider.LEVEL_AMENDMENT.equals(ActionCode)) 
		{
			ActionDescription = Localization.getGTPString(language, "Transfer_Details_Amendment");
		}
		else if (ClientBindingCodesResourceProvider.LEVEL_AMENDMENT_PARTAUTHORIZATION.equals(ActionCode)) 
		{
			ActionDescription = Localization.getGTPString(language,"Transfer_Details_Amendment_Part_authorisation");
		}
		else if (ClientBindingCodesResourceProvider.LEVEL_AMENDMENT_FULLAUTHORIZATION.equals(ActionCode))
		{
			ActionDescription = Localization.getGTPString(language,"Transfer_Details_Amendment_authorisation");
		}
		else if (ClientBindingCodesResourceProvider.LEVEL_PARTAUTHORIZATION.equals(ActionCode))
		{
			ActionDescription = Localization.getGTPString(language,"Transfer_Details_Part_Authorisaion");
		}
		else if (ClientBindingCodesResourceProvider.LEVEL_FULLAUTHORIZATION.equals(ActionCode))
		{
			ActionDescription = Localization.getGTPString(language, "Transfer_Details_Authorisaion");
		}
		
		return ActionDescription;
	}
	
	/**
	 * This method returns true if the FSCM programme that user wants to disassociate, has any active transactions.
	 * @param companyId
	 * @param abbvName
	 * @param fscmProgramme
	 * @return boolean
	 * @throws GTPException
	 */
	public static boolean isFSCMPrgmInUse(int companyId, String abbvName, String fscmProgramme) throws GTPException
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		List<Object> bindValues = new ArrayList<Object>();
		boolean hasActiveTnx = false;
		try
		{
			//Get a connection
			con = PoolBrokerService.getConnection();
			query.append(SQL_SELECT_PO_RECORDS_WITH_ACTIVE_FSCM_PROGRAMME);
			bindValues.add(companyId);
			bindValues.add(abbvName);
			bindValues.add(abbvName);
			bindValues.add(fscmProgramme);
			bindValues.add(BusinessCodes.N001_IN);
			bindValues.add(BusinessCodes.N005_ACCEPTED);
			
			
			//execute the query
			pstmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(pstmt, bindValues);
			rset = pstmt.executeQuery();
			if(rset.next() && rset.getInt(1)>0)
			{
					hasActiveTnx=  true;
			}
			return hasActiveTnx;
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retrieving transactions with fscm programme in use", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
	}

	/**
	 * 
	 * @param value
	 * @param value2
	 * @param program
	 * @return
	 * @throws GTPException 
	 */
	public static boolean isCptyInUse(String beneficiaryAbbvName , String program) throws GTPException
	{
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		List<Object> bindValues = new ArrayList<Object>();
		boolean hasActiveTnx = false;
		try
		{
			//Get a connection
			con = PoolBrokerService.getConnection();
			query.append(SQL_SELECT_CPTY_WITH_ACTIVE_FSCM_PROGRAMME);
			bindValues.add(beneficiaryAbbvName);
			bindValues.add(beneficiaryAbbvName);
			bindValues.add(program);
			bindValues.add(BusinessCodes.N001_IN);
			bindValues.add(BusinessCodes.N005_ACCEPTED);
			
			
			//execute the query
			pstmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(pstmt, bindValues);
			rset = pstmt.executeQuery();
			if(rset.next() && rset.getInt(1)>0)
			{
					hasActiveTnx=  true;
			}
			return hasActiveTnx;
		}
		catch (Exception e)
		{
			throw new GTPException("Error while retrieving counterparty having fscm programme associated", e);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
	}
	
	public GTPUser getUser(String userId) throws GTPException
	{
		return Utils.retrieveUserData(Integer.parseInt(userId));		
	}
	
	public boolean IsUserExist(com.misys.portal.security.GTPUser User)
	{
		boolean IsExist = false;
		if(!StringUtils.isEmpty(User.getName()))
		{
			IsExist = true;
		}

		return IsExist;
	}
	
	/**
	 * This method returns a list of Permissions any Entity of a User has.
	 * @param entityId
	 * @param userId
	 * @return
	 * @throws GTPException
	 */
	public static List getPermissionsForEntity(String entityId, String userId) throws GTPException
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		List entityPermissions = new ArrayList();
		try
		{
			con = PoolBrokerService.getConnection();
			StringBuilder query = new StringBuilder();
			query.setLength(0);
			query.append("SELECT DISTINCT p.PERMISSION");
			query.append(" from ")
			.append(TechnicalResourceProvider.TABLE_GTP_PERMISSION)
			.append(" p INNER JOIN ")
			.append(TechnicalResourceProvider.TABLE_GTP_ROLE_PERMISSION)
			.append(" rp ON rp.PERMISSION_ID = p.PERMISSION_ID INNER JOIN ")
			.append(TechnicalResourceProvider.TABLE_GTP_ROLE)
			.append(" r ON rp.ROLE_ID = r.ROLE_ID INNER JOIN ")
			.append(TechnicalResourceProvider.TABLE_GTP_ENTITY_ROLE)
			.append(" er ON r.ROLE_ID = er.ROLE_ID INNER JOIN ")
			.append(TechnicalResourceProvider.TABLE_GTP_USER_GROUP_ROLE)
			.append(" gr ON gr.ROLE_ID = er.ROLE_ID WHERE er.entity_id = ? AND gr.USER_ID = ?");
			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, entityId);
			stmt.setString(2, userId);
			rset = stmt.executeQuery();
			while(rset.next())
			{
				entityPermissions.add(rset.getString(1));
			}
		} 
		catch (Exception e)
		{
			LOG.error("Exception while checking role permission", e);
			throw new GTPException("Exception while checking role permission", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return entityPermissions;
	}
	/**
	 * Validating loginid as per regex value.
	 *
	 * @param value loginId
	 * @return flag
	 */
	public static boolean isAlphaNumeric(String value) {
		Pattern pattern = Pattern.compile(DefaultResourceProvider.LOGINID_VALIDATION_REGEX, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(value);
		boolean b = matcher.find();
		return b;
	}
	
	public static String encryptApplicantReference(String applicantReference)
	{

		String encryptApplicantReference = null;
		try
		{
			encryptApplicantReference = Crypto.encrypt(applicantReference);
		}
		catch (GTPException e)
		{
			encryptApplicantReference = applicantReference;
		}
		return encryptApplicantReference;
	}
	
	public String formatPDFDate(String date)
	{
		if (date.length() > 0) {
			Timestamp timestampDate = null;
			String stringDate = "";
			String language = DefaultResourceProvider.LANGUAGE;
			String timeZone = DefaultResourceProvider.TIMEZONE;

			try {
				timestampDate = ConvertTools.stringDateTimeToTimestamp(date, language, timeZone);
				stringDate = Utils.transformNiceDate(ConvertTools.timestampToDateTimeString(timestampDate), null,
						Utils.FULL, Utils.FULL);
			} catch (Exception e) {

				LOG.warn("Error in formatPDFDate", e);
			}
			return stringDate;
		} else {
			return date;
		}

	}

	public static boolean checkGivenDateIsPastDate(Date inputDate) {
		boolean isValid = false;
		Date currentDate = getLocalDate();
		if (isValidObject(inputDate)) {
			isValid = inputDate.before(currentDate);
		}
		LOG.debug("line no 487 : isValid DateValue is " +  isValid);
		return isValid;
	}
	
	public static Date getLocalDate() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date datewithoutTime = new Date();
		try {
			datewithoutTime = sdf.parse(sdf.format(new Date()));
		} catch (ParseException e) {
			LOG.error("Not able to parse the date");
		}
		return datewithoutTime;
	}
	
	public static boolean isValidObject(Object object) {
		if (object == null)
			return false;
		return true;
	}
}
