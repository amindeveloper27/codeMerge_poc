package com.misys.portal.cib.common.actions;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

public class MaintainMFRegister {

	 private static final Logger LOG = LoggerFactory.getLogger(MaintainMFRegister.class);
	
	 public String InsertMFRecord(SecureEmailFile theFile,RunData data) throws GTPException
	 {
		 LOG.info("MaintainMFRegister - Class Initiated");
		 GTPUser user = (GTPUser) data.getUser();
		 String strRefID= theFile.getRef_id().getValue();
		 int intUserID = user.getId();
		 int CompID = user.getCompanyId();
		 //user.
		 String CustRef = theFile.getCust_ref_id().getValue();	
		 String CustNameAr = theFile.getSecureEmail().getObjectData().getField("mf_customer_name").getStringValue();
		 String CustAddrAr = theFile.getSecureEmail().getObjectData().getField("mf_customer_address").getStringValue();
		 String strEmail =theFile.getSecureEmail().getObjectData().getField("mf_customer_email").getStringValue(); 
		 String strMailAdd = theFile.getSecureEmail().getObjectData().getField("mf_customer_mailing_address").getStringValue();
		 String strCity = theFile.getSecureEmail().getObjectData().getField("mf_city").getStringValue();
		 String strPostCode =theFile.getSecureEmail().getObjectData().getField("mf_customer_zip_code").getStringValue(); 
		 String strSector =theFile.getSecureEmail().getObjectData().getField("mf_sector").getStringValue(); 
		 String strCRNum =theFile.getSecureEmail().getObjectData().getField("mf_customer_cr_number").getStringValue(); 
		 String strPOI =theFile.getSecureEmail().getObjectData().getField("mf_customer_cr_place_issuance").getStringValue(); 
		 String strIssdate = theFile.getSecureEmail().getObjectData().getField("mf_customer_cr_issuance_date").getStringValue();
		 String strCtryCitz = theFile.getSecureEmail().getObjectData().getField("mf_citizenship_country").getStringValue();
		 String strSTFreq = theFile.getSecureEmail().getObjectData().getField("mf_statement_frequency").getStringValue();
		 String strBranch = theFile.getSecureEmail().getObjectData().getField("mf_customer_branch").getStringValue();
		 StringBuffer sbQueryInsertReg = new StringBuffer();
		 Connection connection = null;
		 Statement stmt = null;
		 sbQueryInsertReg.append("INSERT INTO GTP_MUTUAL_FUND_REGISTRY (MF_REF_ID, MF_USER_ID,MF_COMPANY_ID,MF_CUST_REF_ID, ");
		 sbQueryInsertReg.append("MF_CUST_NAME_ARABIC,MF_CUST_ADDR_ARABIC, MF_EMAIL,MF_MAILING_ADDR,MF_MF_CITY,MF_POSTAL_CODE, ");
		 sbQueryInsertReg.append("MF_MF_SECTOR,MF_CR_NUM,MF_CR_PLACE_OF_ISS,MF_CRR_ISS_DATE, MF_COUNTRY_CITIZENSHIP, MF_STMT_FREQ,MF_BRANCH) VALUES ( ");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strRefID);
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(intUserID);
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(CompID);
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(CustRef);
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(CustNameAr);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(CustAddrAr);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strEmail);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strMailAdd);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strCity);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strPostCode);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strSector);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strCRNum);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strPOI);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strIssdate);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strCtryCitz);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strSTFreq);	 
		 sbQueryInsertReg.append("',");
		 sbQueryInsertReg.append("'");
		 sbQueryInsertReg.append(strBranch);	 
		 sbQueryInsertReg.append("')");
		 LOG.info(sbQueryInsertReg.toString());
		 try
		 {
			 connection = PoolBrokerService.getConnection();
			// PoolBrokerService.beginTransaction();
			 stmt = connection.createStatement();
			 stmt.executeUpdate(sbQueryInsertReg.toString());
			 //stmt.
			PoolBrokerService.commitTransaction();
			LOG.info("Insert Statement Executed Records updated in GTP_MUTUAL_FUND_REGISTRY");
			 return null;		 
		 }
		 catch (Exception e)
			{
			 try {
				PoolBrokerService.rollbackTransaction();
			} catch (Exception e1) {
				LOG.info(e1.getMessage());
			}
			 LOG.info(e.getMessage());
			 throw new GTPException(data, e.getMessage());
			}
		 finally
		 {
			 if (stmt != null)
				{
					try
					{
						stmt.close();
					}
					catch (Exception exc)
					{
						GTPException.log("Error in closing resource", exc);
					}
				}
				try
				{
					PoolBrokerService.releaseConnection(connection);
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
	
		 }
	 }
	 //@SuppressWarnings("null")
	public boolean RegistrationStatus(int strCustID)
	 {
		 Connection con = null;
		 Statement stmt;
		 StringBuffer sbSelect = new StringBuffer();
		 boolean result = false;
		sbSelect.append("SELECT MF_COMPANY_ID FROM GTP_MUTUAL_FUND_REGISTRY WHERE MF_COMPANY_ID = " + strCustID );
		try {
			try {
				con=PoolBrokerService.getConnection();
			} catch (Exception e) {
				LOG.info(e.getMessage());
			}
			stmt = con.createStatement();
			ResultSet rset = stmt.executeQuery(sbSelect.toString());
			if (rset.next())
			{
				result =true;
				
			}
			else
			{
				result =false;
			}		
		} catch (SQLException e) {
			LOG.info(e.getMessage());
		}
		return result;
	 }
}
