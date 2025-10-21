package com.misys.portal.common.ajax.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONObject;

import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.core.portal.factory.PortletFactory;
import com.misys.portal.openaccount.product.bk.portlets.BulkFileListPortlet;

public class CIBBaseLineTemplateSearchAction extends BaseLineTemplateSearchAction
{
	public void doPerform(RunData data) throws Exception
	{
		String option = data.getParameters().getString("ajaxoption");
		JSONObject json = new JSONObject();
		if ((option != null) && !"".equals(option))
		{
			if (option.startsWith("BKTEMPLATESREQ"))
			{
				data.getParameters().add("Product_Group", option.split("_")[1]);
				json = ((BulkFileListPortlet) PortletFactory.getPortlet("BulkFileListPortlet", data)).getUploadTemplateJSON(data);

				if (json.length() == 0)
				{
					json.put("items", new JSONArray());
				}
				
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
			else {
				super.doPerform(data);
			}
		}
	}
}
