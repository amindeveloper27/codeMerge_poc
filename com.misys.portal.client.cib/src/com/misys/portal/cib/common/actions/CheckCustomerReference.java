package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.misys.portal.services.db.PoolBrokerService;

public class CheckCustomerReference extends AjaxAction
{

	private static final Logger LOG = LoggerFactory.getLogger(CheckCustomerReference.class);
			
	public void doPerform(RunData data) throws IOException
	{
		String Customer_reference = data.getParameters().getString("CUSTOMER_REFERENCE");
		Connection con = null;
		PreparedStatement pstmt;

		JSONObject resultJSON = new JSONObject();
		try
		{
			LOG.info(
						"CheckCustomerReference - Data Extraction for PoolBrokerService");
			String query = "";

			query = "SELECT CR.REFERENCE, CR.CUSTOMER_ID, CR.CUSTOMER_ABBV_NAME, CO.NAME FROM GTP_CUSTOMER_REFERENCE CR LEFT OUTER JOIN GTP_COMPANY CO on CR.CUSTOMER_ID = CO.COMPANY_ID WHERE CR.REFERENCE=?";

			LOG.info("CheckCustomerReference - Query for Retrieval "
					+ query);
			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(query);

			pstmt.setString(1, Customer_reference);

			ResultSet rset = pstmt.executeQuery();
			JSONObject itemsJSONArray = new JSONObject();
			boolean isDuplicate = false;
			String CustomerAbbvName = "";
			String CustomerName = "";
			while (rset.next())
			{
				isDuplicate = true;
				CustomerAbbvName = rset.getString(3);
				CustomerName = rset.getString(4);
			}

			rset.close();

			itemsJSONArray.put("DUPLICATE", isDuplicate ? true : false);
			itemsJSONArray.put("CUSTOMERABBVNAME", CustomerAbbvName);
			itemsJSONArray.put("CUSTOMERNAME", CustomerName);

			resultJSON.put("items",itemsJSONArray);

			PoolBrokerService.releaseConnection((Connection) con);

			LOG.info( "CheckCustomerReference - Value of Customer Nummber "
					+ Customer_reference);
			LOG.info("CheckCustomerReference - Connection Released");

		}
		catch (Exception e1)
		{
			LOG.info( e1.getMessage());
		}
		LOG.info(
					"CheckCustomerReference - After Select Statement Execution Block");
		try
		{
			data.getResponse().setHeader(
					"Cache-Control",
						"max-age=0,no-cache,no-store,post-check=0,pre-check=0");
			data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
			data.getTemplateInfo().setTemp(
					TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
						"application/json; charset=utf-8");
			data.getTemplateInfo().setTemp(
					TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
						resultJSON.toString().getBytes("UTF-8"));
			LOG.info("Function doperform of class CheckCustomerReference is  finished");
		}

		catch (IOException e)
		{
			LOG.info("Error Message: " + e.getMessage());
		}
	}
}