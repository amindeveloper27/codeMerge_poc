package com.finastra.openapi.api.transaction;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import org.apache.commons.lang3.StringUtils;
import org.apache.turbine.modules.ActionLoader;
import org.apache.turbine.util.TurbineException;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONArray;
import org.json.JSONObject;
import org.owasp.esapi.errors.EncodingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finastra.openapi.api.services.TransactionServices;
import com.finastra.openapi.api.transaction.validation.ValidateTransactionInformation;
import com.finastra.openapi.common.OpenAPIUtil;
import com.finastra.openapi.model.exceptions.ErrorResponse;
import com.finastra.openapi.model.exceptions.ValidationFailure;
import com.finastra.openapi.model.exceptions.ValidationsFieldsException;
import com.finastra.openapi.model.transaction.MyPendingTransactionList;
import com.finastra.openapi.model.transaction.TransactionDetails;
import com.finastra.openapi.model.transaction.TransactionHistoryList;
import com.finastra.openapi.model.transaction.TransactionList;
import com.misys.portal.common.ajax.actions.GetTransactionsList;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.exception.ExceptionHandlerController;
import com.misys.portal.webservices.apis.services.AjaxActionProvider;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

import io.swagger.annotations.ApiParam;

@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2019-04-09T07:59:20.348Z")

@Controller
public class TransactionsApiController implements TransactionsApi {
	
	private static final String INVALID_INPUT = "Invalid Input";


	@Autowired
	TransactionServices transactionService;

	@Autowired
	AjaxActionProvider ajaxActionProvider;
	
	@Autowired
	ObjectMapper objectMapper;	
	
	@Autowired
    OpenApiRunData openAPIRunData;

	private final HttpServletRequest request;

	private final HttpServletResponse response;

	@Autowired
	public TransactionsApiController(HttpServletRequest request, HttpServletResponse response) {
		this.request = request;
		this.response = response;
	}

	public ResponseEntity<TransactionDetails> getTransactionDetails(@ApiParam(value = "The unique transaction Id for a transaction", required = true) @PathVariable("transactionId") String transactionId)
			throws Exception 
	{
		GTPUser user = (GTPUser) openAPIRunData.getGtpRundata().getUser();
		String referenceId = TransactionServices.retrieveRefIdFromTnxId(transactionId,user.getCompanyId());
		List<ValidationFailure> vf = new ArrayList();
		if (referenceId.isEmpty())
		{
			vf.addAll(OpenAPIUtil.addFailureDetails("INVALID_INPUT","transactionId",transactionId,vf, null));
		}
		if (!vf.isEmpty()) 
		{
			throw new ValidationsFieldsException(vf);
		}
		TransactionDetails transactionDetails = TransactionServices.getTransactionDetails(referenceId,transactionId,RestAPIConstants.EN);
		return new ResponseEntity<TransactionDetails>(transactionDetails, HttpStatus.OK);
	}

	public ResponseEntity<TransactionHistoryList> getTransactionHistory(
			@ApiParam(value = "The unique transaction Id for a transaction", required = true) @PathVariable("transactionId") String transactionId)
			throws Exception {
		GTPRunData data = openAPIRunData.getGtpRundata();
		GTPUser user = (GTPUser) data.getUser();
		String refId = TransactionServices.retrieveRefIdFromTnxId(transactionId,user.getCompanyId());
		String productCode = refId.substring(0, 2);

		data.getParameters().add(RestAPIConstants.GETVALIDATIONUSERSLIST_REFID, refId);
		data.getParameters().add(RestAPIConstants.GETVALIDATIONUSERSLIST_TNXID, transactionId);
		data.getParameters().add(RestAPIConstants.GETVALIDATIONUSERSLIST_PRODUCTCODE, productCode);
		data.getParameters().add(RestAPIConstants.REST_API_CHANNEL_CONSTANT, RestAPIConstants.REST_API_CHANNEL);
		data.getParameters().add(RestAPIConstants.GETVALIDATIONUSERSLIST_TNXTYPE, "01");

		try {
			data.setResponse(response);
			data.setAction(ajaxActionProvider.getActionName("GetValidationUsersListAction"));
			ActionLoader.getInstance().exec(data, data.getAction());
			byte[] bytes = (byte[]) (data.getTemplateInfo()
					.getTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE));
			JSONObject jsonParenObj = new JSONObject();
			JSONArray jsonArr = new JSONArray();
			String s = new String(bytes);
			JSONObject jsonTemp = new JSONObject(s);
			JSONArray jsonArray = jsonTemp.getJSONArray(RestAPIConstants.ITEMS);
			boolean isFirst = false;
			for (int i = 0, size = jsonArray.length(); i < size; i++) {
				JSONObject jsonObj = new JSONObject();
				JSONObject objectInArray = (JSONObject) jsonArray.get(i);

				String date = "";
				boolean isDev = JetspeedResources.getBoolean("env.dev.enabled", false);
				
				if(isDev) {					
					String rawDate = objectInArray.get("DATE").toString();
					// Replace narrow no-break space with regular space
					rawDate = rawDate.replace("\u202F", " ");
					date = Utils.formatDateAndTime(rawDate, "MMM dd, yyyy, hh:mm:ss a zzzz", "dd/MM/yyyy HH:mm:ss (z)", user);
				}else {					
					date = Utils.formatDateAndTime(objectInArray.get("DATE").toString(),"MMM dd, YYYY HH:mm:ss a z","dd/MM/yyyy HH:mm:ss (z)",user);
				}

				jsonObj.put("date", date);
				jsonObj.put("fullName", objectInArray.get("FULL_NAME"));
				if (objectInArray.get("DESCRIPTION") != null) {
					String description = objectInArray.get("DESCRIPTION").toString();
					if ("CONTROLLER".equalsIgnoreCase(description)) {
						jsonObj.put("role", Localization.getGTPString(RestAPIConstants.EN, "ROLE_AUTHORIZER").toUpperCase());
					} 
					else if (isFirst && "INPUTTER".equalsIgnoreCase(description)) {
						jsonObj.put("role", Localization.getGTPString(RestAPIConstants.EN, "ACTION_RESUBMITTED").toUpperCase());
					} else {
						jsonObj.put("role", description.toUpperCase().trim());
					}
					
					if("INPUTTER".equalsIgnoreCase(description)){
						isFirst = true;
					}
				}
				
				jsonArr.put(jsonObj);
			}
			jsonParenObj.put(RestAPIConstants.ITEMS, jsonArr);
			return new ResponseEntity<TransactionHistoryList>(
					objectMapper.readValue(jsonParenObj.toString(), TransactionHistoryList.class), HttpStatus.OK);
		} catch (Exception e) {
			throw new GTPException(e);
		}
	}

	@Override
	public ResponseEntity<TransactionList> getTransactionsList(
			@Size(max=35) @ApiParam(value = "The unique name of the entity associated to the user. This can be null in case of a user not associated to an entity. In case of a user being linked to all entities, the field should be sent as *") @Valid @RequestParam(value = "EntityShortName", required = false) String entityShortName,
			@ApiParam(value = "The status of a transaction", allowableValues = "DRAFT, PENDING-APPROVAL, SUBMITTED, ACKNOWLEDGED, ERROR, CANCELLED, BANK-PENDING, FAILED, REVISE, REJECTED") @Valid @RequestParam(value = "transactionStatus", required = false) String transactionStatus,
			@ApiParam(value = "The Product Code under which the transaction was created", allowableValues = "FUND-TRANSFER, BANKERS-GUARANTEE, BULK-ORDER, BANKERS-GUARANTEE-RECEIVED, EXPORT-COLLECTION, EXPORT-LETTER-OF-CREDIT, OPEN-ACCOUNT-FOLDER, IMPORT-COLLECTION, INWARD-REMITTANCE, IMPORT-LETTER-OF-CREDIT, ISSUED-LETTER-OF-INDEMNITY, PURCHASE-ORDER-APPLY, SHIPPING-GUARANTEE, ISSUED-STANDBY-LC, PURCHASE-ORDER-ADVISE, RECEIVED-STANDBY-LC, TRADE-FINANCING-REQUEST, LICENSE, SECURE-EMAIL, TERM-DEPOSIT, LOAN, FOREIGN-EXCHANGE, RECEIVED-LETTER-OF-INDEMNITY, ISSUED-UNDERTAKINGS, ADVISED-UNDERTAKINGS, PURCHASE-ORDER-ISSUED, PURCHASE-ORDER-ADVISED, INVOICE-RECEIVABLE, INVOICE-PAYABLE, DOCUMENT-TRACKING, CREDIT-NOTE-ISSUED, CREDIT-NOTE-RECEIVED") @Valid @RequestParam(value = "productCode", required = false) String productCode,
			@ApiParam(value = "The Sub Product Code under which the transaction was created", allowableValues = "INTERNAL-TRANSFER, THIRD-PARTY-TRANSFER, DOMESTIC-TRANSFER, MT103, STANDARD-LC, CASH-TERM-DEPOSIT, FINANCIAL-INSTITUTION-202, FINANCIAL-INSTITUTION-103, MT101, CONTACT-HELPDESK, TREASURY-SPOT, TREASURY-FORWARD, TREASURY-WINDOW-FORWARD, DOCUMENT-TRACKING, TREASURY-INTERNAL, TREASURY-EXTERNAL, LOAN-DRAWDOWN, LOAN-SWINGLINE") @Valid @RequestParam(value = "subProductCode", required = false) String subProductCode,
			@Size(max=34) @ApiParam(value = "The account number of the account associated to the user") @Valid @RequestParam(value = "Account", required = false) String account,
			@ApiParam(value = "The From date in the date range search for value date . The From Date should be less than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "fromValueDate", required = false) String fromValueDate,
			@ApiParam(value = "The To date in the date range search for value date. The To Date should be greater than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "toValueDate", required = false) String toValueDate,
			@ApiParam(value = "The From date in the date range search for application date. The From Date should be less than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "fromApplicationDate", required = false) String fromApplicationDate,
			@ApiParam(value = "The To date in the date range search for application date. The To Date should be greater than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "toApplicationDate", required = false) String toApplicationDate,
			@Size(max=16) @ApiParam(value = "The Min Amount in the amount range search for Transaction Amount. The Min Amount should be less than or equal to Max Amount") @Valid @RequestParam(value = "minAmount", required = false) String minAmount,
			@Min(3) @Max(3) @ApiParam(value = "ISO 4217 currency code") @Valid @RequestParam(value = "currency", required = false) String currency,
			@Size(max=16) @ApiParam(value = "The Max Amount in the amount range search for Transaction Amount. The Max Amount should be greater than or equal to Min Amount") @Valid @RequestParam(value = "maxAmount", required = false) String maxAmount,
			@Size(max=35) @ApiParam(value = "The unique Transaction Id for searching a specific transaction") @Valid @RequestParam(value = "transactionIdForSearch", required = false) String transactionIdForSearch,
			@Size(max=16) @ApiParam(value = "Unique Identifier of a Transaction displayed to the user. This will be used by the corporate customers to search or view details of a particular transaction") @Valid @RequestParam(value = "referenceId", required = false) String referenceId,
			@Size(max=16) @ApiParam(value = "The Back Office Reference Id assigned by the bank") @Valid @RequestParam(value = "boReferenceId", required = false) String boReferenceId,
			@Min(1) @Max(1000) @ApiParam(value = "The maximum number of rows that may be returned. This parameter can be thought of as the page size.", defaultValue = "10") @Valid @RequestParam(value = "limit", required = false, defaultValue="10") Integer limit,
			@Min(0) @Max(999) @ApiParam(value = "Set to offset the results to a particular row count. for eg., offset=100 will return the records 101 and more.", defaultValue = "0") @Valid @RequestParam(value = "offset", required = false, defaultValue="0") Integer offset,
			@Size(max=150) @ApiParam(value = "The full name of the counterparty") @Valid @RequestParam(value = "counterparty", required = false) String counterparty,@Size(max=100) @ApiParam(value = "The sub classification of a trade transaction. For ex    COLLECTIONS-REGULAR, COLLECTIONS-DIRECT-BANK, COLLECTIONS-DIRECT-CUSTOMER, GUARANTEES-ADVANCE-PAYMENT, GUARANTEES-BID-BOND, GUARANTEES-BILL-OFLADING, GUARANTEES-CREDIT-FACILITIES, GUARANTEES-CUSTOMS, GUARANTEES-DEFERRED-PAYMENT, GUARANTEES-LEASE, GUARANTEES-MAINTENANCE, GUARANTEES-PAYMENT, GUARANTEES-PERFORMANCE, GUARANTEES-CONTRACTUAL-OBLIGATION, GUARANTEES-DELIVERY-OBLIGATION, GUARANTEES-WARRANTY-OBLIGATION, GUARANTEES-REPAYMENT, GUARANTEES-RETENTION, GUARANTEES-TENDER ") @Valid @RequestParam(value = "TradeType", required = false) String tradeType)  throws TurbineException, Exception
	{
		GetTransactionsList transactionsList = new GetTransactionsList();
		request.setAttribute(RestAPIConstants.LANGUAGE, RestAPIConstants.EN);
		GTPRunData data = openAPIRunData.getGtpRundata();
		ParameterParser params = data.getParameters();
	    List<ValidationFailure>  vf  = new ArrayList<ValidationFailure>();
		boolean isAmountValid = true;
		boolean isDateValid = true;
		
		
		if (minAmount !=null && !ValidateTransactionInformation.validateAmount(minAmount)) {
			
			OpenAPIUtil.addFailureDetails("INVALID_AMOUNT", "minAmount", minAmount, vf, new Object[] { minAmount });
			isAmountValid = false;
		}
		
		if (maxAmount !=null && !ValidateTransactionInformation.validateAmount(maxAmount)) {
			
			OpenAPIUtil.addFailureDetails("INVALID_AMOUNT", "minAmount", minAmount, vf, new Object[] { minAmount });
			isAmountValid = false;
		}
	
		if(isAmountValid && !ValidateTransactionInformation.validateTransactionAmountInformation(minAmount, maxAmount))
		{
			OpenAPIUtil.addFailureDetails("MIN_AMT_GREATOR_MAX_AMT", "minAmount", minAmount, vf, new Object[] { minAmount,maxAmount });
		}
		
		
		if(fromValueDate !=null && !ValidateTransactionInformation.isValidDateFormat(fromValueDate))
		{
			OpenAPIUtil.addFailureDetails("MIN_AMT_GREATOR_MAX_AMT", "minAmount", minAmount, vf, new Object[] { minAmount });
			isDateValid = false;
		}
		
	
		if(toValueDate !=null && !ValidateTransactionInformation.isValidDateFormat(toValueDate))
		{
			OpenAPIUtil.addFailureDetails("INVALID_DATE_FORMAT", "toValueDate", toValueDate, vf, new Object[] { toValueDate });
			isDateValid = false;
		}
		
		if(isDateValid && !ValidateTransactionInformation.validateTransactionDateInformation(toValueDate , fromValueDate))
		{
			OpenAPIUtil.addFailureDetails("TO_DATE_GREATOR_FROM_DATE", "toValueDate", toValueDate, vf, new Object[] { toValueDate,fromValueDate });
		}
		
		if(!ValidateTransactionInformation.validateTransactionProductCode(productCode))
		{
			OpenAPIUtil.addFailureDetails("PRODUCT_CODE_DOES_NOT_EXIST", "productCode", productCode, vf, new Object[] { productCode });
		}
		
		
		if(!ValidateTransactionInformation.validateTransactionStatusCode(transactionStatus))
		{
			OpenAPIUtil.addFailureDetails("TRANSACTION_STATUS_CODE_DOES_NOT_EXIST", "transactionStatus", transactionStatus, vf, new Object[] { transactionStatus });
		}
		
		
		if(!ValidateTransactionInformation.validateTransactionSubProductCode(subProductCode))
		{
			OpenAPIUtil.addFailureDetails("SUB_PRODUCT_CODE_DOES_NOT_EXIST", "subProductCode", subProductCode, vf, new Object[] { subProductCode });
		}
		
		if(!ValidateTransactionInformation.validateTransactionDateInformation(toApplicationDate , fromApplicationDate))
		{
			OpenAPIUtil.addFailureDetails("TO_DATE_GREATOR_FROM_DATE", "toApplicationDate", toApplicationDate, vf, new Object[] { toApplicationDate });
		}
		
		if(StringUtils.isNotBlank(tradeType) && StringUtils.isBlank(GetTransactionsList.getTradeTypeCodeFromDesc(tradeType)))
		{
			OpenAPIUtil.addFailureDetails("INVALID_TRADETYPE", "TradeType", tradeType, vf, null);
		}
		 if (StringUtils.isNotBlank(currency) && !ValidateTransactionInformation.validateCurrency(currency)) {
				OpenAPIUtil.addFailureDetails("INVALID_CURRECY", "currency", currency, vf, null);
			}
		if(vf.size() > 0)
		{
			throw new ValidationsFieldsException(vf);
		}

		String strProductCode = null;
		if(productCode!=null){
			strProductCode = transactionsList.getProductCodeFromDesc(productCode);
		}
		params.add("count", limit);
		params.add("start", offset);
		params.add("product_code", strProductCode);
		if(subProductCode!=null){
			params.add("sub_product_code", transactionsList.getSubProductCodeFromDesc(subProductCode));
		}
		if(BusinessCodes.N001_SE.equals(strProductCode)) {
			params.add("sub_product_code",BusinessCodes.N047_CTCHP);
		}
		params.add("create_date", fromValueDate);
		params.add("create_date2", toValueDate);
		params.add("AmountRange", minAmount);
		params.add("AmountRange2", maxAmount);
		params.add("appl_date", fromApplicationDate);
		params.add("appl_date2", toApplicationDate);
		params.add("account_no", account);
		params.add("counterparty_name", counterparty);
		params.add("entity", entityShortName);
		params.add("tnx_cur_code", currency);
		if (StringUtils.isNotBlank(tradeType)  ) {
			if(tradeType.toLowerCase().contains("guarantee")) {
				params.add("parameter1","BGTnx");
			}
			else if(tradeType.toLowerCase().contains("collection")) {
				params.add("parameter1","ECTnx");
			}
			params.add("trade_type", GetTransactionsList.getTradeTypeCodeFromDesc(tradeType));
		}
		
		if(strProductCode!=null && !"".equals(strProductCode)){
			params.add("parameter1",params.get("product_code")+"Tnx");
		}
		if(transactionStatus != null)
		{
			params.add("tnx_stat_code", GetTransactionsList.mappedStatusToTnx(transactionStatus));
		}
		params.add("tnx_id", transactionIdForSearch);

		params.add("ref_id", referenceId);
		params.add("bo_ref_id", boReferenceId);
		params.add(RestAPIConstants.REST_API_CHANNEL_CONSTANT, RestAPIConstants.REST_API_CHANNEL);

		TransactionList response = objectMapper
				.readValue(transactionsList.getTransactionsList(data), TransactionList.class);
		return new ResponseEntity<TransactionList>(response, HttpStatus.OK);
	}
	
	@ExceptionHandler(GTPException.class)
	public ResponseEntity<ErrorResponse> exceptionHandler(GTPException ex) throws EncodingException {
		ErrorResponse errorResponse = new ErrorResponse();
		errorResponse.setDetail(INVALID_INPUT);
		errorResponse.setTitle(INVALID_INPUT);
		errorResponse.status(400);
		ExceptionHandlerController.encodeErrorResponse(ex, errorResponse);
		return new ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ErrorResponse> exceptionHandler(MethodArgumentTypeMismatchException ex) throws EncodingException {
		ErrorResponse errorResponse = new ErrorResponse();
		errorResponse.setDetail(INVALID_INPUT);
		errorResponse.setTitle(INVALID_INPUT);
		errorResponse.setType(INVALID_INPUT);
		errorResponse.status(400);
		ExceptionHandlerController.encodeErrorResponse(ex, errorResponse);
		return new ResponseEntity(errorResponse, HttpStatus.BAD_REQUEST);
	}
	
	@Override
	public ResponseEntity<MyPendingTransactionList> getPendingTransactionsList(
			@Size(max = 35) @ApiParam(value = "The unique name of the entity associated to the user. This can be null in case of a user not associated to an entity. In case of a user being linked to all entities, the field should be sent as *") @Valid @RequestParam(value = "EntityShortName", required = false) String entityShortName,
			@ApiParam(value = "The status of a transaction", allowableValues = "DRAFT, PENDING-APPROVAL, SUBMITTED, ACKNOWLEDGED, ERROR, CANCELLED, BANK-PENDING, FAILED, REVISE, REJECTED") @Valid @RequestParam(value = "transactionStatus", required = false) String transactionStatus,
			@ApiParam(value = "The Product Code under which the transaction was created", allowableValues = "FUND-TRANSFER, BANKERS-GUARANTEE, BULK-ORDER, BANKERS-GUARANTEE-RECEIVED, EXPORT-COLLECTION, EXPORT-LETTER-OF-CREDIT, OPEN-ACCOUNT-FOLDER, IMPORT-COLLECTION, INWARD-REMITTANCE, IMPORT-LETTER-OF-CREDIT, ISSUED-LETTER-OF-INDEMNITY, PURCHASE-ORDER-APPLY, SHIPPING-GUARANTEE, ISSUED-STANDBY-LC, PURCHASE-ORDER-ADVISE, RECEIVED-STANDBY-LC, TRADE-FINANCING-REQUEST, LICENSE, SECURE-EMAIL, TERM-DEPOSIT, LOAN") @Valid @RequestParam(value = "productCode", required = false) String productCode,
			@ApiParam(value = "The Sub Product Code under which the transaction was created", allowableValues = "INTERNAL-TRANSFER, THIRD-PARTY-TRANSFER, DOMESTIC-TRANSFER, MT103, STANDARD-LC, CASH-TERM-DEPOSIT, FINANCIAL-INSTITUTION-202, FINANCIAL-INSTITUTION-103, MT101, CONTACT-HELPDESK, LOAN-DRAWDOWN, LOAN-SWINGLINE") @Valid @RequestParam(value = "subProductCode", required = false) String subProductCode,
			@Size(max = 34) @ApiParam(value = "The account number of the account associated to the user") @Valid @RequestParam(value = "Account", required = false) String account,
			@ApiParam(value = "The From date in the date range search for value date . The From Date should be less than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "fromValueDate", required = false) String fromValueDate,
			@ApiParam(value = "The To date in the date range search for value date. The To Date should be greater than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "toValueDate", required = false) String toValueDate,
			@ApiParam(value = "The From date in the date range search for application date. The From Date should be less than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "fromApplicationDate", required = false) String fromApplicationDate,
			@ApiParam(value = "The To date in the date range search for application date. The To Date should be greater than or equal to the From Date. This can be a future date as well. The date is in ISO 8601 date format yyyy-mm-dd") @Valid @RequestParam(value = "toApplicationDate", required = false) String toApplicationDate,
			@Size(max = 16) @ApiParam(value = "The Min Amount in the amount range search for Transaction Amount. The Min Amount should be less than or equal to Max Amount") @Valid @RequestParam(value = "minAmount", required = false) String minAmount,
			@Size(max = 16) @ApiParam(value = "The Max Amount in the amount range search for Transaction Amount. The Max Amount should be greater than or equal to Min Amount") @Valid @RequestParam(value = "maxAmount", required = false) String maxAmount,
			@Size(max = 35) @ApiParam(value = "The unique Transaction Id for searching a specific transaction") @Valid @RequestParam(value = "transactionIdForSearch", required = false) String transactionIdForSearch,
			@Size(max=16) @ApiParam(value = "Unique Identifier of a Transaction displayed to the user. This will be used by the corporate customers to search or view details of a particular transaction") @Valid @RequestParam(value = "referenceId", required = false) String referenceId,
			@Size(max=16) @ApiParam(value = "The Back Office Reference Id assigned by the bank") @Valid @RequestParam(value = "boReferenceId", required = false) String boReferenceId,
			@Min(3) @Max(3) @ApiParam(value = "ISO 4217 currency code") @Valid @RequestParam(value = "currency", required = false) String currency,
			@Size(max = 150) @ApiParam(value = "The full narme of the counterparty") @Valid @RequestParam(value = "counterparty", required = false) String counterparty,
			@Min(1) @Max(1000) @ApiParam(value = "The maximum number of rows that may be returned. This parameter can be thought of as the page size.", defaultValue = "10") @Valid @RequestParam(value = "limit", required = false, defaultValue = "10") Integer limit,
			@Min(0) @Max(999) @ApiParam(value = "Set to offset the results to a particular row count. for eg., offset=100 will return the records 101 and more.", defaultValue = "0") @Valid @RequestParam(value = "offset", required = false, defaultValue = "0") Integer offset,
			@Size(max = 100) @ApiParam(value = "The sub classification of a trade transaction. For ex    COLLECTIONS-REGULAR, COLLECTIONS-DIRECT-BANK, COLLECTIONS-DIRECT-CUSTOMER, GUARANTEES-ADVANCE-PAYMENT, GUARANTEES-BID-BOND, GUARANTEES-BILL-OFLADING, GUARANTEES-CREDIT-FACILITIES, GUARANTEES-CUSTOMS, GUARANTEES-DEFERRED-PAYMENT, GUARANTEES-LEASE, GUARANTEES-MAINTENANCE, GUARANTEES-PAYMENT, GUARANTEES-PERFORMANCE, GUARANTEES-CONTRACTUAL-OBLIGATION, GUARANTEES-DELIVERY-OBLIGATION, GUARANTEES-WARRANTY-OBLIGATION, GUARANTEES-REPAYMENT, GUARANTEES-RETENTION, GUARANTEES-TENDER ") @Valid @RequestParam(value = "TradeType", required = false) String tradeType)  throws TurbineException, Exception 
	{
		request.setAttribute(RestAPIConstants.LANGUAGE, RestAPIConstants.EN);
		
		MyPendingTransactionList pendingList = transactionService.getPendingTransactionsList(entityShortName, transactionStatus, productCode, 
				subProductCode, account, fromValueDate, toValueDate, 
				fromApplicationDate, toApplicationDate, minAmount, maxAmount, 
				transactionIdForSearch,referenceId,boReferenceId, counterparty,currency,tradeType, limit, offset, openAPIRunData.getGtpRundata());
		return new ResponseEntity<MyPendingTransactionList>(pendingList, HttpStatus.OK);

    }
	
}
