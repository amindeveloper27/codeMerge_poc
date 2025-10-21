package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.security.GTPUser;

import java.io.IOException;


public class GetCustomerData extends AjaxAction  {
		
	private static final Logger LOG = LoggerFactory.getLogger(GetCustomerData.class);
			
	public void doPerform(RunData data) throws IOException {
		LOG.info("GetCustomerData -class initiated");
		GTPUser user = (GTPUser) data.getUser();
		String strAddress1 = user.getAddress_line_1();
		String strAddress2 = user.getAddress_line_2();
		String strAddress=null;
		String strFirstName=user.getFirstName();
		String strLastName=user.getLastName();
		String strName=null;

		LOG.info("GetCustomerData" + "Address1 = " + strAddress1 + "Address2 = " + strAddress2 + "First Name = " + strFirstName + "Last Name = " + strLastName);
            strAddress = strAddress1 + ' ' + strAddress2 ;
            strName = strFirstName + ' ' + strLastName;   
        LOG.info("GetCustomerData - After Select Statement Execution Block");
        try
		{			
		String MFAddress_CR = strAddress;		
		String MFName_CR = strName;
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		itemsJSONArray.put("MFAddress_CR",MFAddress_CR);
		itemsJSONArray.put("MFName_CR",MFName_CR);
		resultJSON.put("items", itemsJSONArray);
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
			// TODO Auto-generated catch block
			LOG.info("Error Message: " + e.getMessage());
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			LOG.info("Error Message: " + e.getMessage());
		}
		}
}