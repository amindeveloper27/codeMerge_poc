package com.misys.portal.common.actions;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.services.db.PoolBrokerService;

public class GetTDType extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(GetTDType.class);

	private static final String DEBIT_ACCOUNT_CURRENCY = "debitaccountcurrency";

	public void doPerform(RunData data) throws Exception
	{
		ParameterParser params = data.getParameters();
		String debitAccountCurrency = params.getString(DEBIT_ACCOUNT_CURRENCY);

		JSONArray resultJSON = new JSONArray();
		Connection con = null;
		Statement stmt;

		LOG.info("Base Currency EGP - Fetching Rates");
		con = PoolBrokerService.getConnection();
		
		String query = "SELECT DATA_1 FROM GTP_PARAM_DATA WHERE PARM_ID ='P653' AND DATA_6 = '"
					+ debitAccountCurrency
					+ "'";
		LOG.info("GetTDType - Query for Retrieval " + query);
		stmt = con.createStatement();
		ResultSet rset = stmt.executeQuery(query.toString());
		while (rset.next())
		{
			JSONObject itemsJSONArray = new JSONObject();
			String tdType = rset.getString(1);
			itemsJSONArray.put("ID", tdType);
				itemsJSONArray.put("name",Localization.getDecode("en", "N414", tdType));
				resultJSON.put(itemsJSONArray);
		}
		PoolBrokerService.releaseConnection((Connection) con);
		stmt.close();
		rset.close();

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
	}
}
