package com.misys.portal.cib.common.actions;



import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPUser;

import java.io.IOException;
import java.util.List;

public class GetSubProductCodes extends AjaxAction  {
		
	private static final Logger LOG = LoggerFactory.getLogger(GetSubProductCodes.class);
			
	public void doPerform(RunData data) throws IOException 
	{
		LOG.info("GetSubProductCodes - Class Initiated");
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String currentProductCode= data.getParameters().getString("product_code");
		List<String> subProductCodes = ProductFactory.getSubProductCode(currentProductCode.substring(0,2));
		LOG.info("GetSubProductCodes" + subProductCodes.toString());
		LOG.info("GetSubProductCodes" + data.toString());
        try
		{			
		
		JSONArray resultJSON = new JSONArray();
		try {
			LOG.info("GetSubProductCodes - Before the Loop for Sub Product Codes");
		for (String currentSubProductCode : subProductCodes)
		{
				
			JSONObject itemsJSONArray = new JSONObject();
			itemsJSONArray.put("ID", currentSubProductCode);
				itemsJSONArray.put("name",Localization.getDecode(language, "N047", currentSubProductCode));
				resultJSON.put(itemsJSONArray);
		}
		LOG.info("GetSubProductCodes - After the Loop for Sub Product Codes");
		
		}
		catch (JSONException e) {
			LOG.info(e.getMessage());
				
		}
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
			LOG.info(e.getMessage());
		} 
		}
}

