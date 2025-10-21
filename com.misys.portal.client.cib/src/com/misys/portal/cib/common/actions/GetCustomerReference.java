package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.security.GTPUser;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import  com.misys.portal.services.db.PoolBrokerService;


public class GetCustomerReference extends AjaxAction  {
		
	private static final Logger LOG = LoggerFactory.getLogger(GetCustomerReference.class);
			
	public void doPerform(RunData data) throws IOException {
		GTPUser user = (GTPUser) data.getUser();
		String intCompanyId = String.valueOf(user.getCompanyId());
		String ENTITY_ABV_NAME = data.getParameters().getString("entity_abbv_name");
		String UserId = String.valueOf(user.getId());
		String[] args = null;
		Connection con = null;
		PreparedStatement pstmt;
		String strCustRef=null;
		
		JSONArray resultJSON = new JSONArray();		
		try {
			LOG.info("GetCustomerReference - Data Extraction for PoolBrokerService");
			String query= ""; 

			//String query="SELECT DISTINCT(ga.BO_CUST_NUMBER) as REFERENCE from GTP_ACCOUNT ga INNER JOIN GTP_CUSTOMER_ACCOUNT gc  ON  ga.ACCOUNT_ID = gc.ACCOUNT_ID WHERE ga.BO_CUST_NUMBER IS NOT NULL  AND gc.CUSTOMER_ID=" + intCompanyId;
			
			if(ENTITY_ABV_NAME != null)
			{
				if(!ENTITY_ABV_NAME.equals(""))
				{
					query= "SELECT DISTINCT(CR.REFERENCE) as REFERENCE FROM GTP_CUSTOMER_REFERENCE CR INNER JOIN GTP_ENTITY_REFERENCE ER ON CR.REFERENCE = ER.REFERENCE INNER JOIN GTP_ENTITY E ON E.ENTITY_ID = ER.ENTITY_ID INNER JOIN GTP_USER_ENTITY UE ON E.ENTITY_ID = UE.ENTITY_ID WHERE CR.CUSTOMER_ID = ? AND E.ABBV_NAME = ? And UE.USER_ID = ?";
					args= new String[3];
					args[0] = intCompanyId;
					args[1] = ENTITY_ABV_NAME;
					args[2] = UserId;
				}
				else
				{
					if(Utils.getUserEntities(data).size()>0)
					{
						query= "SELECT DISTINCT(CR.REFERENCE) as REFERENCE FROM GTP_CUSTOMER_REFERENCE CR INNER JOIN GTP_ENTITY_REFERENCE ER ON CR.REFERENCE = ER.REFERENCE INNER JOIN GTP_ENTITY E ON E.ENTITY_ID = ER.ENTITY_ID INNER JOIN GTP_USER_ENTITY UE ON E.ENTITY_ID = UE.ENTITY_ID WHERE CR.CUSTOMER_ID = ? And UE.USER_ID = ?";
						args= new String[2];
						args[0] = intCompanyId;
						args[1] = UserId;
						
					}
					else
					{
						query= "SELECT DISTINCT(REFERENCE) as REFERENCE from GTP_CUSTOMER_REFERENCE WHERE CUSTOMER_ID = ?";
						args= new String[1];
						args[0] = intCompanyId;
					}
				}
			}
			else
			{
				if(Utils.getUserEntities(data).size()>0)
				{
					query= "SELECT DISTINCT(CR.REFERENCE) as REFERENCE FROM GTP_CUSTOMER_REFERENCE CR INNER JOIN GTP_ENTITY_REFERENCE ER ON CR.REFERENCE = ER.REFERENCE INNER JOIN GTP_ENTITY E ON E.ENTITY_ID = ER.ENTITY_ID INNER JOIN GTP_USER_ENTITY UE ON E.ENTITY_ID = UE.ENTITY_ID WHERE CR.CUSTOMER_ID = ? And UE.USER_ID = ?";
					args= new String[2];
					args[0] = intCompanyId;
					args[1] = UserId;
					
				}
				else
				{
					query= "SELECT DISTINCT(REFERENCE) as REFERENCE from GTP_CUSTOMER_REFERENCE WHERE CUSTOMER_ID = ?";
					args= new String[1];
					args[0] = intCompanyId;
				}
			}
			
			LOG.info("GetCustomerReference - Query for Retrieval " + query );
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query);
			
			if(args.length == 1)
			{
				pstmt.setInt(1, Integer.parseInt(args[0]));
			}
			else if(args.length == 2)
			{
				pstmt.setInt(1, Integer.parseInt(args[0]));
				pstmt.setString(2, args[1]);
			}
			else if(args.length == 3)
			{
				pstmt.setInt(1, Integer.parseInt(args[0]));
				pstmt.setString(2, args[1]);
				pstmt.setString(3, args[2]);
			}
			
            ResultSet rset = pstmt.executeQuery();
			while(rset.next())
			{	
				JSONObject itemsJSONArray = new JSONObject();
				strCustRef = rset.getString("REFERENCE");
				
				itemsJSONArray.put("ID",rset.getString(1));
				itemsJSONArray.put("name",rset.getString(1));
					
				resultJSON.put(itemsJSONArray);
			}
			
			rset.close();

			PoolBrokerService.releaseConnection((Connection)con);

			LOG.info("GetCustomerReference - Value of Customer Nummber " + strCustRef );
            LOG.info("GetCustomerReference - Connection Released");

		} catch (Exception e1) {
			LOG.info(e1.getMessage());
		}
		LOG.info("GetCustomerReference - After Select Statement Execution Block");
        try
		{			
		data.getResponse().setHeader("Cache-Control",
				"max-age=0,no-cache,no-store,post-check=0,pre-check=0");
		data.getResponse()
				.setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
		data.getTemplateInfo()
				.setTemp(
						TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
						"application/json; charset=utf-8");
		data.getTemplateInfo().setTemp(
				TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
				resultJSON.toString().getBytes("UTF-8"));
		LOG.info("Function doperform of class GetUnitPrice is  finished");
		}
		
		catch (IOException e)
		{
			LOG.info("Error Message: " + e.getMessage());
		} 		
		}
}