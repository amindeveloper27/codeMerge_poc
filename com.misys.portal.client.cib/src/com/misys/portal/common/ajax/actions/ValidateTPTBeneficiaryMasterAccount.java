package com.misys.portal.common.ajax.actions;

import java.rmi.RemoteException;

import org.apache.turbine.util.RunData;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType;
import com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType;
import com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentRequestDocument;
import com.cibeg.www.valid_account.CurrentAccountFulfilmentServiceStub;
import com.misys.portal.cib.common.utility.CurrentAccountFulfilmentService11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPSecurity;

public class ValidateTPTBeneficiaryMasterAccount extends AjaxAction
{

	private static final Logger LOG = LoggerFactory.getLogger(ValidateTPTBeneficiaryMasterAccount.class);

	/**
	 * Checks whether the Beneficiary account is a valid account, maybe using an external service. <br>
	 * If valid then might collect elements from the good reply which are required in cash transaction.
	 */
	public void doPerform(RunData data) throws Exception
	{

		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		// Get product category based on account numbers 4 & 5th digit
		try
		{
			String account_no = data.getParameters().getString("account_number");
			String urlString = JetspeedResources.getString("VALID_ACCOUNT");
			String partyIdent = JetspeedResources.getString("VALID_ACCOUNT_PARTY_IDENT");
			String number = "";
			String AccountCurrency = "";
			String AccountTitle = "";
			boolean isbank = GTPSecurity.isBank(data);
			CurrentAccountFulfilmentService11 stub = new CurrentAccountFulfilmentService11(urlString);			
			com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentResponseDocument responseDoc = com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentResponseDocument.Factory.newInstance();	
			RetrieveCurrentAccountFulfilmentRequestDocument request = RetrieveCurrentAccountFulfilmentRequestDocument.Factory.newInstance();						
			AccountSelKeysType accountReq = AccountSelKeysType.Factory.newInstance();
			accountReq.setAcctNum(account_no);
			accountReq.setPartyIdent(partyIdent);			
			com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
			WebServiceUtil.fillMsgHeader(msgHdr);						
			request.setRetrieveCurrentAccountFulfilmentRequest(accountReq);
			LOG.info( "Header & Request\n"+msgHdr+"\n"+request);
			try{
				responseDoc = stub.currentaccountfulfilment(request , msgHdr);
				AccountInfoDetailsType response = responseDoc.getRetrieveCurrentAccountFulfilmentResponse();
				number = response.getAcctNum();
				AccountTitle = response.getAcctShortTitle();
				AccountCurrency = response.getCurCode().getCurCodeValue();
				LOG.info( responseDoc.toString());
				
			}catch(RemoteException e){
				LOG.info( e.toString());
			}						
			boolean accountInvalid = false;
			boolean interfaceError = false;
			boolean allOk = false;
			if(number.equals(account_no)){
				allOk = true;
			}else{
				accountInvalid = true;
			}
			
			// This is just a sample class. Is not performing any actual validation at this point

			if (accountInvalid)
			{
				itemsJSONArray.put("StatusCode", "ERR_INVALID_ACCOUNT_NUMBER");
			}
			else if (interfaceError)
			{
				itemsJSONArray.put("StatusCode", "ERR_INVALID_INTERFACE_PROCESSING_ERROR");
			}
			else if (allOk)
			{
				itemsJSONArray.put("StatusCode", "OK");
				itemsJSONArray.put("AcctTitle", AccountTitle);
				itemsJSONArray.put("AcctCur", AccountCurrency);
				if(isbank == true)
				{
					itemsJSONArray.put("isbank", "YES");
				}
				else
				{
					itemsJSONArray.put("isbank", "NO");
				}
			}

			resultJSON.put("items", itemsJSONArray);

			String items = resultJSON.toString();

			setResponse(data, items.getBytes("UTF-8"), RESPONSE_MIME_TYPE_JSON, true);

		}
		catch (Exception e)
		{
			new GTPException(e);
		}
	}
}