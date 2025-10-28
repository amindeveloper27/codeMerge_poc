package com.misys.portal.webservices.apis.controller;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType;
import com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType;
import com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentRequestDocument;
import com.cibeg.www.valid_account.CurrentAccountFulfilmentServiceStub;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cib.common.utility.CurrentAccountFulfilmentService11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.client.common.MockPartyAccountResponse;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.product.ab.portlets.AccountDetailsWebService;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

import io.swagger.annotations.Api;

@Api(value = "")
@Controller
public class CIBCommonApi {
	private static final String BALANCE_DETAILS_QUERY = "SELECT a.type, a.amt FROM gtp_account_balance a INNER JOIN gtp_account_statement b ON b.statement_id = a.statement_id WHERE b.account_id = ?";
	private static final String LEDGER_BALANCE = "ledgerBalance";
	private static final String AVAILABLE_BALANCE = "availableBalance";
	
	@Autowired
	OpenApiRunData openApiRunData;
	
	private static final Logger LOG = LoggerFactory.getLogger(CIBCommonApi.class);

	@PostMapping(value = "/getAccountValid", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Map<String, Object>> getAccountValid(@RequestBody Map<String, String> map)
			throws GTPException {
		try {
			GTPRunData data = openApiRunData.getGtpRundata();
			String account_no = map.get("account_number");
			boolean mock = JetspeedResources.getBoolean("mock.api.enabled", false);
			JSONObject response = MockPartyAccountResponse.accountResponse();
			boolean isBank = GTPSecurity.isBank(data);
			if (!mock) {
				JSONObject responses = validateAccountNumberESB(account_no, isBank);
				Map<String, Object> responseMap = responses.toMap();

				return new ResponseEntity<>(responseMap, HttpStatus.OK);
			} else {
				validateAccountNumber(account_no, response, isBank);
				Map<String, Object> okResponse = new HashMap<>();
				okResponse.put("Status", "OK");
				return new ResponseEntity<>(okResponse, HttpStatus.OK);

			}
		} catch (Exception e) {
			throw new GTPException(e);
		}

	}

	public JSONObject validateAccountNumber(String account_no, JSONObject mockResponse, boolean isBank)
			throws GTPException {
		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();

		try {
			JSONObject acctKeys = mockResponse.optJSONObject("PartyAcctRelInqRs").optJSONArray("PartyAcctRelRec")
					.optJSONObject(0).optJSONObject("PartyAcctRelInfo").optJSONObject("AcctRef")
					.optJSONObject("AcctKeys");

			if (acctKeys == null) {
				itemsJSONArray.put("StatusCode", "ERR_ACCOUNT_DATA_MISSING");
				resultJSON.put("items", itemsJSONArray);
				return resultJSON;
			}

			String number = acctKeys.optString("AcctNum");
			String AccountCurrency = acctKeys.optString("AcctCur");
			String AccountTitle = acctKeys.optString("AcctTitle");

			boolean accountInvalid = false;
			boolean allOk = false;

			if (number.equals(account_no)) {
				allOk = true;
			} else {
				accountInvalid = true;
			}

			if (accountInvalid) {
				itemsJSONArray.put("StatusCode", "ERR_INVALID_ACCOUNT_NUMBER");
			} else if (allOk) {
				itemsJSONArray.put("StatusCode", "OK");
				itemsJSONArray.put("AcctTitle", AccountTitle);
				itemsJSONArray.put("AcctCur", AccountCurrency);
				itemsJSONArray.put("isbank", isBank ? "YES" : "NO");
			}

			resultJSON.put("items", itemsJSONArray);
		} catch (Exception e) {
			throw new GTPException(e);
		}

		return itemsJSONArray;
	}

	public JSONObject validateAccountNumberESB(String account_no, boolean isBank) throws GTPException {

		boolean accountInvalid = false;

		JSONObject resultJSON = new JSONObject();
		JSONObject itemsJSONArray = new JSONObject();
		// Get product category based on account numbers 4 & 5th digit
		try {
//				String account_no = data.getParameters().getString("account_number");
			String urlString = JetspeedResources.getString("VALID_ACCOUNT");
			String partyIdent = JetspeedResources.getString("VALID_ACCOUNT_PARTY_IDENT");
			String number = "";
			String AccountCurrency = "";
			String AccountTitle = "";
//				boolean isbank = GTPSecurity.isBank(data);
			CurrentAccountFulfilmentService11 stub = new CurrentAccountFulfilmentService11(urlString);
			com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentResponseDocument responseDoc = com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentResponseDocument.Factory
					.newInstance();
			RetrieveCurrentAccountFulfilmentRequestDocument request = RetrieveCurrentAccountFulfilmentRequestDocument.Factory
					.newInstance();
			AccountSelKeysType accountReq = AccountSelKeysType.Factory.newInstance();
			accountReq.setAcctNum(account_no);
			accountReq.setPartyIdent(partyIdent);
			com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory
					.newInstance();
			WebServiceUtil.fillMsgHeader(msgHdr);
			request.setRetrieveCurrentAccountFulfilmentRequest(accountReq);
			LOG.info("Header & Request\n" + msgHdr + "\n" + request);
			try {
				responseDoc = stub.currentaccountfulfilment(request, msgHdr);
				AccountInfoDetailsType response = responseDoc.getRetrieveCurrentAccountFulfilmentResponse();
				number = response.getAcctNum();
				AccountTitle = response.getAcctShortTitle();
				AccountCurrency = response.getCurCode().getCurCodeValue();
				LOG.info(responseDoc.toString());

			} catch (RemoteException e) {
				LOG.info(e.toString());
			}
			boolean interfaceError = false;
			boolean allOk = false;
			if (number.equals(account_no)) {
				allOk = true;
			} else {
				accountInvalid = true;
			}

			// This is just a sample class. Is not performing any actual validation at this
			// point

			if (accountInvalid) {
				itemsJSONArray.put("StatusCode", "ERR_INVALID_ACCOUNT_NUMBER");
			} else if (interfaceError) {
				itemsJSONArray.put("StatusCode", "ERR_INVALID_INTERFACE_PROCESSING_ERROR");
			} else if (allOk) {
				itemsJSONArray.put("StatusCode", "OK");
				itemsJSONArray.put("AcctTitle", AccountTitle);
				itemsJSONArray.put("AcctCur", AccountCurrency);
				if (isBank == true) {
					itemsJSONArray.put("isbank", "YES");
				} else {
					itemsJSONArray.put("isbank", "NO");
				}
			}

			resultJSON.put("items", itemsJSONArray);

			resultJSON.toString();

		} catch (Exception e) {
			new GTPException(e);
		}

		return resultJSON;

	}
	
	@PostMapping(value = "/getAccountBalance", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Map<String, Object>> getAccountBalance(@RequestBody Map<String, String> map)
			throws GTPException {
		try {
			Map balance = getBalance(Integer.parseInt(map.get("accountId")));
			return new ResponseEntity<>(balance, HttpStatus.OK);
		} catch (Exception e) {
			throw new GTPException(e);
		}
	}
	
	public Map getBalance(Integer accountId)
	{
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rset = null;
		Map result = new HashMap();

		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(BALANCE_DETAILS_QUERY);
			stmt.setInt(1, accountId);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				if (rset.getString(1).equals(BusinessCodes.N420_STATEMENT_BALANCE_LEDGER))
				{
					result.put(LEDGER_BALANCE, rset.getString(2));
				}
				else if (rset.getString(1)
						.equals(BusinessCodes.N420_STATEMENT_BALANCE_CLOSING_AVAILABLE))
				{
					result.put(AVAILABLE_BALANCE, rset.getString(2));
				}
				else
				{
					continue;
				}
			}
		}
		catch (Exception e)
		{
			LOG.error("Unable to retrieve available and ledger balance from account : "
					+ accountId, e);
		}

		finally
		{

			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception e)
				{
					GTPException.log("Error in closing resource", e);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception e)
			{
				GTPException.log("Error in closing resource", e);
			}
		}
		return result;

	}
}