package com.misys.portal.common.actions;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONObject;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tracer.Log;
import com.misys.portal.services.db.PoolBrokerService;

public class GetAlternateCodeFromBankData extends AjaxAction
{
	
	private static final String BIC_CODE = "biccode";
	private static final String ALTERNATE_CODE = "alternatecode";


	public void doPerform(RunData data) throws Exception
	{
		ParameterParser params = data.getParameters();
		String BICCODE = params.getString(BIC_CODE);
		String ALTERNATECODE = params.getString(ALTERNATE_CODE);
		String BANKNAME = params.getString("bankname");
		JSONObject resultJSON = new JSONObject();
		Connection con = null;
		PreparedStatement stmt;
		con = PoolBrokerService.getConnection();
		String query = "";
		
		if (BICCODE != null && !BICCODE.equals(""))
		{
			query =  "SELECT ALTERNATE_CODE FROM GTP_BANK_DATA where type = '01' and bic = ? and bank_name = ?";
		}
		else
		{
			query =  "SELECT BIC FROM GTP_BANK_DATA where type = '01' and ALTERNATE_CODE = ?";
		}
		
		stmt = con.prepareStatement(query);
		
		if (BICCODE != null && !BICCODE.equals(""))
		{
			stmt.setString(1, BICCODE);
			stmt.setString(2, BANKNAME);
		}
		else
		{
			stmt.setString(1, ALTERNATECODE);
		}
		
		ResultSet rset = stmt.executeQuery();
		if (rset.next())
		{
			if (BICCODE != null && !BICCODE.equals(""))
			{
				resultJSON.put("alternate_code", rset.getString(1));
			}
			else
			{
				resultJSON.put("bic_code", rset.getString(1));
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
