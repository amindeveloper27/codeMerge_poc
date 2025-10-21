package com.misys.portal.cib.common.actions;

import java.io.IOException;

import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.security.GTPUser;
import com.misys.portal.systemfeatures.common.CIBStaticAccount;
import com.misys.portal.systemfeatures.common.StaticAccount;

public class GetClearingSystem extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(GetClearingSystem.class);
			
	public void doPerform(RunData data) throws Exception {
		
		String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
		String strClSystem = null;
		String beneclearingsystemid = null;
		String intermbankswiftbiccode = null;
		String clearingsystemid = null;
		String intermbankname = null;
		String intermbankaddressline1 = null;
		String intermbankaddressline2 = null;
		String intermbankdom = null;
		String intermbankcountry = null;
		String accountwithbeneficiarybank = null;
		String strIBAN = null;
		
		LOG.info("GetClearingSystem - Class Initiated");
		CIBStaticAccount StAcc = new CIBStaticAccount();
		GTPUser user = (GTPUser)data.getUser();
		String elemtID=data.getParameters().getString("Beneficiary_account");
		String entity =data.getParameters().getString("entity");
		StAcc.retrieveByAccountNumberAndEntity(elemtID,user.getCompanyId(),entity);
		
		try
		{
			strClSystem = StAcc.getObjectData().getField("clearing_system").getStringValue();
		}
		catch(Exception ex)
		{
			strClSystem = "";
		}
		
		try
		{
			beneclearingsystemid = StAcc.getObjectData().getField("beneficiary_clearing_system_id").getStringValue();
		}
		catch(Exception ex)
		{
			beneclearingsystemid = "";
		}

		try
		{
			intermbankswiftbiccode = StAcc.getObjectData().getField("intermediary_bank_swift_bic_code").getStringValue();
		}
		catch(Exception ex)
		{
			intermbankswiftbiccode = "";
		}

		try
		{
			clearingsystemid = StAcc.getObjectData().getField("clearing_system_id").getStringValue();
		}
		catch(Exception ex)
		{
			clearingsystemid = "";
		}

		try
		{
			intermbankname = StAcc.getObjectData().getField("intermediary_bank_name").getStringValue();
		}
		catch(Exception ex)
		{
			intermbankname = "";
		}

		try
		{
			intermbankaddressline1 = StAcc.getObjectData().getField("intermediary_bank_address_line_1").getStringValue();
		}
		catch(Exception ex)
		{
			intermbankaddressline1 = "";
		}

		try
		{
			intermbankaddressline2 = StAcc.getObjectData().getField("intermediary_bank_address_line_2").getStringValue();
		}
		catch(Exception ex)
		{
			intermbankaddressline2 = "";
		}

		try
		{
			intermbankdom = StAcc.getObjectData().getField("intermediary_bank_dom").getStringValue();
		}
		catch(Exception ex)
		{
			intermbankdom = "";
		}

		try
		{
			intermbankcountry = StAcc.getObjectData().getField("intermediary_bank_country").getStringValue();
		}
		catch(Exception ex)
		{
			intermbankcountry = "";
		}

		try
		{
			accountwithbeneficiarybank = StAcc.getObjectData().getField("account_with_beneficiary_bank").getStringValue();
		}
		catch(Exception ex)
		{
			accountwithbeneficiarybank = "";
		}
		
		try
		{
			strIBAN = StAcc.getObjectData().getField("sy_iban_no_mt202").getStringValue();
		}
		catch(Exception ex)
		{
			strIBAN = "";
		}
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		itemsJSONArray.put("ClSystem",strClSystem);
		itemsJSONArray.put("beneclearingsystemid",beneclearingsystemid);
		itemsJSONArray.put("intermbankswiftbiccode",intermbankswiftbiccode);
		itemsJSONArray.put("clearingsystemid",clearingsystemid);
		itemsJSONArray.put("intermbankname",intermbankname);
		itemsJSONArray.put("intermbankaddressline1",intermbankaddressline1);
		itemsJSONArray.put("intermbankaddressline2",intermbankaddressline2);
		itemsJSONArray.put("intermbankdom",intermbankdom);
		itemsJSONArray.put("intermbankcountry",intermbankcountry);
		itemsJSONArray.put("accountwithbeneficiarybank",accountwithbeneficiarybank);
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