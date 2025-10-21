package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import  com.misys.portal.services.db.PoolBrokerService;


public class GetCustomerNo extends AjaxAction  {

	private static final Logger LOG = LoggerFactory.getLogger(GetCustomerNo.class);
			
	public void doPerform(RunData data) throws IOException {
		Connection con = null;
		Statement stmt;
		String strID=data.getParameters().getString("applicant_act_no");
		String strCustNo="";
		try {
			con = PoolBrokerService.getConnection();
			String query="SELECT BO_CUST_NUMBER FROM GTP_ACCOUNT WHERE ACCOUNT_NO='" + strID + "'";
			stmt = con.createStatement();
            ResultSet rset = stmt.executeQuery(query.toString());
            if (rset.next())
            {
            	strCustNo = rset.getString(1);
            }
            PoolBrokerService.releaseConnection((Connection)con);
		} 
		catch (Exception e1) 
		{
			strCustNo = "";
			LOG.info(e1.getMessage());
		}

        try
		{			
			String MFType_CR =strCustNo;
			boolean Exists = true;
			JSONObject resultJSON = new JSONObject();
			JSONObject itemsJSONArray = new JSONObject();
			itemsJSONArray.put("valid", Exists);
			itemsJSONArray.put("MFType_CR",MFType_CR);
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

