package com.misys.portal.common.actions;

import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONObject;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.core.util.JetspeedResources;

public class GetMinimumAmount extends AjaxAction
{

	private static final String PROPERTY_NAME = "propertyName";

	private static final String AMOUNT = "amount";

	public void doPerform(RunData data) throws Exception
	{
		ParameterParser params = data.getParameters();
		String propertyName = params.getString(PROPERTY_NAME);
		String amount = JetspeedResources.getString(propertyName);
		JSONObject resultJSON = new JSONObject();
		resultJSON.put(AMOUNT, amount);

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
