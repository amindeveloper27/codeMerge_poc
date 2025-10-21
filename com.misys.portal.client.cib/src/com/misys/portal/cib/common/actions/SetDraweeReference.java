package com.misys.portal.cib.common.actions;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.services.db.PoolBrokerService;

public class SetDraweeReference extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(SetDraweeReference.class);
			
	private static final String REF_ID = "refID";

	public void doPerform(RunData data) throws Exception
	{
		ParameterParser params = data.getParameters();
		String refID = params.getString(REF_ID);
		JSONObject resultJSON = new JSONObject();
		Connection con = null;
		Statement stmt;
		String query = "" ;
		String reference = "";
		boolean isBankUser = GTPSecurity.isBank(data);
		if (refID != null && refID.length()>0 && refID.startsWith("IC"))
		{
			LOG.info("Set Drawee Reference");
			con = PoolBrokerService.getConnection();
			query = "SELECT DRAWEE_REFERENCE FROM GTP_PRODUCT_IC_TNX WHERE REF_ID ='" + refID + "'";
			LOG.info("GET FX RATE - Query for Retrieval " + query);
			stmt = con.createStatement();
			ResultSet rset = stmt.executeQuery(query.toString());
			if (rset.next())
			{
				reference = rset.getString(1);
			}
			if(isBankUser && StringUtils.isNotEmpty(reference))
			{
				resultJSON.put("DR", reference);
			}
			else if(StringUtils.isNotEmpty(reference))
			{
				resultJSON.put("DR", Crypto.encrypt(reference));
			}
		}
		if(refID != null && refID.length()>0 && refID.startsWith("TF"))
		{
			LOG.info("Set Drawee Reference");
			con = PoolBrokerService.getConnection();
			query = "SELECT DRAWEE_REFERENCE FROM GTP_PRODUCT_TF_TNX WHERE REF_ID ='" + refID + "'";
			LOG.info("GET FX RATE - Query for Retrieval " + query);
			stmt = con.createStatement();
			ResultSet rset = stmt.executeQuery(query.toString());
			if (rset.next())
			{
				resultJSON.put("DR", rset.getString(1));
			}
		}		
		
		PoolBrokerService.releaseConnection((Connection) con);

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