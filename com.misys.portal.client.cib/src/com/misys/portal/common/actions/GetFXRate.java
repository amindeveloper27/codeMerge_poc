package com.misys.portal.common.actions;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.services.db.PoolBrokerService;

public class GetFXRate extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(GetFXRate.class);

	private static final String TO_CURRENCY = "toCurrency";

	private static final String FROM_CURRENCY = "fromCurrency";

	private static final String RATE = "rate";

	private static final String EGP = "EGP";

	public void doPerform(RunData data) throws Exception
	{
		ParameterParser params = data.getParameters();
		String fromCurrency = params.getString(FROM_CURRENCY);
		String toCurrency = params.getString(TO_CURRENCY);
		JSONObject resultJSON = new JSONObject();
		Connection con = null;
		Statement stmt;
		if (!fromCurrency.equals(toCurrency) && (fromCurrency.equals(EGP)))
		{
			LOG.info("Base Currency EGP - Fetching Rates");
			con = PoolBrokerService.getConnection();
			String query = "SELECT RATE FROM GTP_CCY_RATES WHERE FROM_CCY ='"
					+ fromCurrency
						+ "' AND TO_CCY = '"
						+ toCurrency
						+ "'";
			LOG.info("GET FX RATE - Query for Retrieval " + query);
			stmt = con.createStatement();
			ResultSet rset = stmt.executeQuery(query.toString());
			if (rset.next())
			{
				resultJSON.put(RATE, rset.getString(1));
			}
			PoolBrokerService.releaseConnection((Connection) con);
		}else{
			LOG.info("Base Currency Is Not EGP");
		}
		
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
