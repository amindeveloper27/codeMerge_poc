package com.misys.portal.cib.common.actions;

import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.security.GTPUser;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GetFundDetails extends AjaxAction
{

	private static final Logger LOG = LoggerFactory.getLogger(GetFundDetails.class);
			
	public void doPerform(RunData data) throws IOException, JSONException
	{
		String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
			LOG.info("GetFundDetails - Class Initiated");
		}
		GTPUser user = (GTPUser) data.getUser();
		// String CustRef= data
		String strID = data.getParameters().getString("Cust_ref_id");
		String strFundCode = data.getParameters().getString("Fund_mf_sell");
		String bs = "SELL";
		MFCommonFunctions mfc = new MFCommonFunctions();
		CReturnVal crv = null;
		String errorMsg = null;
		String MFType_UP = null;
		String MFType_UH = null;
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		try
		{
			crv = mfc.getFundWorkingDay(strFundCode,bs, user.getLanguage());
			if (crv.errormessage != null)
			{
				errorMsg = crv.errormessage;
			}
			else
			{
				if (crv.returnval.equalsIgnoreCase("false"))
				{
					if (LogInfoFlag.equalsIgnoreCase("1"))
					{
						LOG.info("Selected Fund"
								+ strID
									+ " is not available on the mentioned date ");
					}
					itemsJSONArray.put("MFType_UP", "");
					itemsJSONArray.put("MFType_UH", "");
					itemsJSONArray.put("error_MSG", "Selected Fund Is not available");
					itemsJSONArray.put("valid", false);
					resultJSON.put("items", itemsJSONArray);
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
					LOG.info("Function doperform of class GetUnitDetails is  finished");
				}
				else
				{
					if (LogInfoFlag.equalsIgnoreCase("1"))
					{
						LOG.info("Selected Fund"
								+ strID
									+ " is available on the mentioned date ");
					}

					List<String> fundsDetails = new ArrayList<String>();
					CReturnVal fundInfo = new CReturnVal();
					fundsDetails = mfc.getMFUnitByCustomerNoAndFundCodes(strID, strFundCode);
					if(fundsDetails != null && !fundsDetails.get(0).equals("Error"))
					{
						fundInfo.setReturnVal(fundsDetails.get(10));
						fundInfo.setErrorMessage(null);
					}
					else
					{
						fundInfo.setReturnVal(fundsDetails.get(0));
						fundInfo.setErrorMessage(fundsDetails.get(1));
					}
					
					crv = fundInfo;
					
					if (crv.errormessage != null)
					{
						errorMsg = crv.errormessage;
					}
					else
					{
						MFType_UP = mfc.getUnitPriceOnSell(strFundCode,bs);
						MFType_UH = crv.getReturnVal();
					}
					if (LogInfoFlag.equalsIgnoreCase("1"))
					{
						LOG.info("-------------Return Values GetFundDetails -------");
						LOG.info("MFType_UH=" + MFType_UH);
						LOG.info("MFType_UP=" + MFType_UP);
						LOG.info("error_MSG=" + errorMsg);
						LOG.info("-------------Return Values GetFundDetails -------");
					}
					itemsJSONArray.put("MFType_UP", MFType_UP);
					itemsJSONArray.put("MFType_UH", MFType_UH);
					itemsJSONArray.put("error_MSG", errorMsg);

					if(crv.getReturnVal().equals("Error"))
						itemsJSONArray.put("valid", false);

					resultJSON.put("items", itemsJSONArray);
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
					LOG.info("Function doperform of class GetUnitDetails is  finished");
				}
			}
		}
		catch (Exception e1)
		{
			LOG.error("Error in GetFundDetails e1" + e1.getMessage());
			throw new IOException("GetFundDetails Exception");
		}

	}
}
