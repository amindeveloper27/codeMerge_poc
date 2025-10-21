package com.misys.portal.common.actions;

import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;

public class GetOwnerType extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(GetOwnerType.class);

	public void doPerform(RunData data) throws Exception
	{
		ParameterParser params = data.getParameters();
		String accountNo = params.getString("account_no");
		JSONObject resultJSON = new JSONObject();
		if (accountNo.equals("255"))
		{
			LOG.info("Owner Type In");
			resultJSON.put("ownerType", "05");
		}else{
			resultJSON.put("ownerType", "01");
			LOG.info("Account NO is empty");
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
