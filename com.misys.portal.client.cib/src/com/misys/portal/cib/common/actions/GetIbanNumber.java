package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.security.GTPUser;
import com.misys.portal.systemfeatures.common.StaticAccount;

public class GetIbanNumber extends AjaxAction
{
	
	private static final Logger LOG = LoggerFactory.getLogger(GetIbanNumber.class);
			
	public void doPerform(RunData data) throws Exception {
		
		String strIBAN = null;
		LOG.info("GetIbanNumber - Class Initiated");
		StaticAccount StAcc = new StaticAccount();
		GTPUser user = (GTPUser)data.getUser();
		String elemtID=data.getParameters().getString("Beneficiary_account");
		StAcc.retrieveByAccountNumber(elemtID, user.getCompanyId());
		strIBAN = StAcc.getObjectData().getField("sy_iban_no_mt202").getStringValue();
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		itemsJSONArray.put("IBAN",strIBAN);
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
}
