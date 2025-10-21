package com.misys.portal.cib.common.actions;

import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cib.common.actions.MFCommonFunctions;
import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.security.GTPUser;

import java.io.IOException;


public class GetUnitPrice extends AjaxAction  {
		
	private static final Logger LOG = LoggerFactory.getLogger(GetUnitPrice.class);
	
	public void doPerform(RunData data) throws Exception {
		String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
		GTPUser user = (GTPUser) data.getUser();
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("GetUnitPrice - Class Initiated");
		}
		MFCommonFunctions mfc = new MFCommonFunctions();
		String strID=data.getParameters().getString("Fund_mf");
		String bs = "BUY";
		CReturnVal crv;
		try {
			crv = mfc.getFundWorkingDay(strID,bs,user.getLanguage());
		} catch (Exception e1) {
			LOG.info("IO Exception GetUnitPrice");
			e1.printStackTrace();
			throw new IOException("IO Exception");
		}
		String errorMsg = null;
		String MFType_UP = null;
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		String strAvailableFund=null;
		try
		{	
			if (crv.errormessage !=null)
			{
				errorMsg = crv.getErrorMessage().toString();
				strAvailableFund="";
			}
			else
			{
				if (crv.returnval.equalsIgnoreCase("false"))
					{
					if (LogInfoFlag.equalsIgnoreCase("1")){	
						LOG.info("Selected Fund" + strID + " is not available on the mentioned date ");
					}	
					strAvailableFund=crv.returnval;
					}
				else
				{
					if (LogInfoFlag.equalsIgnoreCase("1")){	
						LOG.info("Selected Fund" + strID + " is available on the mentioned date ");
						}	
				try {
					crv= mfc.getFundNAV(strID, user.getLanguage());
				} catch (Exception e) {
					LOG.info("GetFundNAV" + e.getMessage());
					throw new IOException("Exception GetFundNAV");
				}
				if (crv.errormessage != null)
				{
					errorMsg= crv.errormessage;
					if (LogInfoFlag.equalsIgnoreCase("1")){	
						LOG.info(errorMsg);
					}
				}
				else{
					MFType_UP = crv.returnval;
					}
				}
			}
			if (LogInfoFlag.equalsIgnoreCase("1")){
				LOG.info("-------------Return Values GetUnitPrice -------" );			
				LOG.info("Fund_Available=" + strAvailableFund);
				LOG.info("MFType_UP=" + MFType_UP);
				LOG.info("error_MSG=" + errorMsg);
				LOG.info("-------------Return Values GetUnitPrice -------" );
				}		  
		itemsJSONArray.put("Fund_Available", strAvailableFund);
		itemsJSONArray.put("MFType_UP",MFType_UP);
		itemsJSONArray.put("error_MSG",errorMsg);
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
		LOG.debug("Function doperform of class GetUnitPrice is  finished");
		}
		
		catch (IOException e)
		{
			LOG.error(e.getMessage());
			errorMsg = e.getMessage();
		} catch (JSONException e) {
			LOG.error(e.getMessage());
			errorMsg = e.getMessage();
		}
		
		}
}

