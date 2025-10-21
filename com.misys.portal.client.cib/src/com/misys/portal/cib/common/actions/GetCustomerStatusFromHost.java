package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.services.db.PoolBrokerService;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class GetCustomerStatusFromHost extends AjaxAction  {
		
	private static final Logger LOG = LoggerFactory.getLogger(GetCustomerStatusFromHost.class);
			
	public void doPerform(RunData data) throws IOException, SQLException {
		LOG.info("GetCustomerStatusFromHost - Class Initiated");
		String strID=data.getParameters().getString("cust_ref_id");
		String strAcct = data.getParameters().getString("acct_no");
		Connection con = null;
		PreparedStatement pstmt;
		String query= ""; 
		ResultSet rset = null;
		
		boolean WCFRes = false;
		try {
			LOG.info("GetCustomerStatusFromHost - ");
			LOG.info("GetCustomerStatusFromHost - Value of Customer Number " + strID );
			LOG.info("GetCustomerStatusFromHost - Value of Account No " + strAcct );
			
			query= "select account_no from gtp_account where account_no = ? and bo_cust_number = ?";
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query);
			pstmt.setString(1, strAcct);
			pstmt.setString(2, strID);

			rset = pstmt.executeQuery();
			while(rset.next())
			{	
				WCFRes = true;
			}
			
			
            LOG.info("GetCustomerStatusFromHost - ");
		} catch (Exception e1) {
			LOG.info( e1.getMessage());
		}finally
		{
			if(rset!= null)
			{
				rset.close();
			}
			PoolBrokerService.releaseConnection((Connection)con);
		}
		LOG.info("GetCustomerStatusFromHost -");
        try
		{			
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		itemsJSONArray.put("valid", WCFRes);
		resultJSON.put("items", itemsJSONArray);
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
		} catch (JSONException e) {
			LOG.info("Error Message: " + e.getMessage());
		}
		
		}
}

