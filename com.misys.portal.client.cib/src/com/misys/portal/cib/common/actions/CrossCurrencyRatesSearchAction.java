package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONObject;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.currency.portlet.RatePortlet;
import com.misys.portal.client.common.currency.portlet.CrossCurrencyRatePortlet;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.core.portal.factory.PortletFactory;

public class CrossCurrencyRatesSearchAction extends AjaxAction
{
	public void doPerform(RunData data) throws Exception
	{
		JSONObject json = ((CrossCurrencyRatePortlet) PortletFactory.getPortlet("CrossCCYRatePortlet", data)).getGridData(data);

		// AJAX responses should never be cached by the browser
		data.getResponse().setHeader(
				"Cache-Control",
					"max-age=0,no-cache,no-store,post-check=0,pre-check=0");
		data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");

		data.getTemplateInfo().setTemp(
				TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
					"application/json; charset=utf-8");
		data.getTemplateInfo().setTemp(
				TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
					json.toString().getBytes("UTF-8"));
	}
}