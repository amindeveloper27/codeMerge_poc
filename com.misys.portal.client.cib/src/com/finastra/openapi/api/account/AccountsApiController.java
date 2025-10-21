package com.finastra.openapi.api.account;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.apache.turbine.util.RunData;
import org.apache.turbine.util.TurbineException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finastra.openapi.api.account.validation.ValidateAccountInformation;
import com.finastra.openapi.api.services.AccountsAndBalancesService;
import com.finastra.openapi.exception.ValidationFieldException;
import com.finastra.openapi.model.account.AccountBalance;
import com.finastra.openapi.model.account.AccountBalanceByTypeList;
import com.finastra.openapi.model.account.AccountDetails;
import com.finastra.openapi.model.account.AccountFormat;
import com.finastra.openapi.model.account.AccountList;
import com.finastra.openapi.model.account.AccountStatement;
import com.finastra.openapi.model.validation.ValidationFailure;
import com.misys.portal.cash.common.services.AdditionalPostingDetails;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

import io.swagger.annotations.ApiParam;

@javax.annotation.Generated(value = "io.swagger.codegen.languages.SpringCodegen", date = "2019-03-21T09:35:22.267Z")

@Controller
public class AccountsApiController implements AccountsApi
{

	@Autowired
	AccountsAndBalancesService accountsAndBalancesService;

	@Autowired
	OpenApiRunData openAPIRunData;

	@Autowired
	HttpServletRequest request;

	@Autowired
	private ObjectMapper objectMapper;
	
	@Autowired
	AccountStatementsServiceImpl accountStatementServiceImpl;
	
	public static String defaultCurrency = "USD";

	@Autowired
	public AccountsApiController(HttpServletRequest request)
	{
		this.request = request;
	}

	public ResponseEntity<AccountDetails> getAccountDetailsByAccountID(
			@ApiParam(value = "Unique Identifier of a bank account.", required = true) @PathVariable("accountId") String accountId)
			throws TurbineException, JsonParseException, JsonMappingException, IOException
	{

		GTPRunData data = openAPIRunData.getGtpRundata();

		if (!ValidateAccountInformation.validateAccountIdisNumber(accountId))
		{
			throw new GTPBusinessValidationException("Unauthorized access to account");

		}
		if (!ValidateAccountInformation.validateAccountIdExist(accountId))
		{
			throw new GTPBusinessValidationException("Unauthorized access to account");
		}

		JSONObject jsonObject = accountsAndBalancesService.getAccountDetails(data, accountId);
		updateAccountDetailsResponse(jsonObject, data);
		return new ResponseEntity<AccountDetails>(
				objectMapper.readValue(jsonObject.toString(), AccountDetails.class), HttpStatus.OK);
	}

	private void updateAccountDetailsResponse(JSONObject jsonObject, RunData data)
			throws GTPBusinessValidationException
	{

		if (StringUtils.isEmpty(jsonObject.get("id")))
		{
			throw new GTPBusinessValidationException("Unauthorized access to account");
		}

		jsonObject.put(
				"status",
					jsonObject.get("status").equals("Y") ? AccountDetails.StatusEnum.ACTIVE
							: AccountDetails.StatusEnum.INACTIVE);

		switch (jsonObject.get("type").toString())
		{
			case "01":
				jsonObject.put("type", "CURRENT");
				break;
			case "03":
				jsonObject.put("type", "SAVINGS");
				break;
			case "05":
				jsonObject.put("type", "DEPOSIT");
				break;
			case "04":
				jsonObject.put("type", "LOAN");
				break;
			default:
				jsonObject.put("type", "OTHER");
				break;
		}

		switch (jsonObject.get("format").toString())
		{
			case "99":
				jsonObject.put("format", AccountFormat.BBAN);
				break;
			case "02":
				jsonObject.put("format", AccountFormat.IBAN);
				break;
			default:
				jsonObject.put("format", AccountFormat.OTHER);
				break;
		}

	}

	public ResponseEntity<AccountBalance> getAccountBalancesByAccountID(
			@ApiParam(value = "Unique Identifier of a bank account.", required = true) @PathVariable("accountId") String accountId)
			throws Exception
	{
		GTPRunData data = openAPIRunData.getGtpRundata();

		if (!ValidateAccountInformation.validateAccountIdisNumber(accountId))
		{
			throw new GTPBusinessValidationException("Unauthorized access to account");

		}
		if (!ValidateAccountInformation.validateAccountIdExist(accountId))
		{

			throw new GTPBusinessValidationException("Unauthorized access to account");

		}

		
		data.getParameters().add("account_id", data.getParameters().get("accounts"));

		return new ResponseEntity<AccountBalance>(objectMapper.readValue(
				accountsAndBalancesService.fetchBalancesForAllSources(data, accountId).toString(),
					AccountBalance.class),
				HttpStatus.OK);

	}

	public ResponseEntity<AccountList> getAccountsForCustomerUser(
			@NotNull @ApiParam(value = "The Account Context mapped to the user account permission. This can be account statements or account access mapping to product. Ex INT, TPT, ViewAccount", required = true, allowableValues = "ViewAccount, INTERNAL-TRANSFER, THIRD-PARTY-TRANSFER, DOMESTIC-TRANSFER, MT103", defaultValue = "ViewAccount") @Valid @RequestParam(value = "accountContext", required = true, defaultValue = "ViewAccount") String accountContext,
			@ApiParam(value = "The maximum number of rows that may be returned. This parameter can be thought of as the page size.", defaultValue = "10") @Valid @RequestParam(value = "limit", required = false, defaultValue = "10") Integer limit,
			@ApiParam(value = "Set to offset the results to a particular row count. for eg., offset=0 will return the records 1 and more.", defaultValue = "0") @Valid @RequestParam(value = "offset", required = false, defaultValue = "0") Integer offset,
			@ApiParam(value = "Filter accounts based on account type") @RequestParam(value = "accountType", required = false) String accountType, 
			@ApiParam(value = "Filter accounts based on account owner type") @RequestParam(value = "ownerType", required = false) String ownerType,
			@ApiParam(value = "Filter accounts based on product") @RequestParam(value = "productCode", required = false) String productCode,
			@ApiParam(value = "Filter accounts based on subProduct") @RequestParam(value = "subProductCode", required = false) String subProductCode
			)
			throws Exception
	{

		List<ValidationFailure> vf = new ArrayList<ValidationFailure>();
		GTPRunData data = openAPIRunData.getGtpRundata();

		if(accountType != null && !accountType.isEmpty()) {
			data.getParameters().add("accountType", accountType);			
		}
		
		if (!accountContext.isEmpty()
				&& !ValidateAccountInformation.validateAccountContext(accountContext))
		{
			ValidationFailure vfid = new ValidationFailure();
			vfid.setField("Account Context");
			vfid.setDescription("Invalid Account Context");
			vf.add(vfid);

		}
		if (vf.size() > 0)
		{
			throw new ValidationFieldException(vf);
		}

		
		return new ResponseEntity<AccountList>(objectMapper.readValue(
				accountsAndBalancesService.getAccountList(data, accountContext, limit, offset, ownerType, productCode, subProductCode)
						.toString(),
					AccountList.class),
				HttpStatus.OK);
	}

	public ResponseEntity<AccountBalanceByTypeList> getAccountBalancesByAccountType(
			@ApiParam(value = "Defines the account type, like Current Account, Savings Account ", allowableValues = "CURRENT, DEPOSIT, SAVINGS, LOAN, TERMDEPOSIT, CREDITCARD, OTHER") @Valid @RequestParam(value = "accountTypeForBalance", required = false) String accountTypeForBalance,
			@ApiParam(value = "Equivalent Currency for Balances. The account balance amounts will be converted to the equivalent amounts in that particular currency") @Valid @RequestParam(value = "equivalentCurrency", required = false) String equivalentCurrency,
			@ApiParam(value = "The maximum number of rows that may be returned. This parameter can be thought of as the page size.", defaultValue = "10") @Valid @RequestParam(value = "limit", required = false, defaultValue = "10") Integer limit,
			@ApiParam(value = "Set to offset the results to a particular row count. for eg., offset=0 will return the records 1 and more.", defaultValue = "0") @Valid @RequestParam(value = "offset", required = false, defaultValue = "0") Integer offset)
			throws JsonParseException, JsonMappingException, IOException, Exception
	{

		GTPRunData data = openAPIRunData.getGtpRundata();
		String bankAbbvName = Utils.getBankAbbvName(data);
		List<ValidationFailure> vf = new ArrayList<ValidationFailure>();

		if (!ValidateAccountInformation.validateAccountType(accountTypeForBalance))
		{
			ValidationFailure vfid = new ValidationFailure();
			vfid.setField("Account Type");
			vfid.setDescription(Localization.getGTPString("en", "NOT_A_VALID_ACCOUNT_TYPE"));
			vf.add(vfid);
		}
		boolean isValid = true;

		if (equivalentCurrency != null)
		{
			isValid = ValidateAccountInformation
					.validateAccountEquiCurrency(equivalentCurrency, bankAbbvName);
		}
		else
		{
			isValid = ValidateAccountInformation
					.validateAccountEquiCurrency(defaultCurrency, bankAbbvName);
		}
		if (!isValid)
		{
			ValidationFailure vfid = new ValidationFailure();
			vfid.setField("Equivalent currency");
			vfid.setDescription(Localization.getGTPString("en", "NOT_A_VALID_CURRENCY"));
			vf.add(vfid);

		}

		if (vf.size() > 0)
		{
			throw new ValidationFieldException(vf);
		}
		return new ResponseEntity<AccountBalanceByTypeList>(objectMapper.readValue(
				accountsAndBalancesService
						.getAccountBalancesByType(
								data,
									accountTypeForBalance,
									equivalentCurrency,
									limit,
									offset)
						.toString(),
					AccountBalanceByTypeList.class),
				HttpStatus.OK);

	}

	public ResponseEntity<AccountStatement> getAccountStatementByAccountID(
			@ApiParam(value = "Unique Identifier of a bank account.", required = true) @PathVariable("accountId") String accountId,
			@NotNull @ApiParam(value = "Retrieve all transactions from  this date.", required = true) @Valid @RequestParam(value = "fromDate", required = true) String fromDate,
			@NotNull @ApiParam(value = "Retrieve all transactions until  this date.", required = true) @Valid @RequestParam(value = "toDate", required = true) String toDate,
			@ApiParam(value = "The maximum number of rows that may be returned. This parameter can be thought of as the page size.", defaultValue = "10") @Valid @RequestParam(value = "limit", required = false, defaultValue = "10") Integer limit,
			@ApiParam(value = "Set to offset the results to a particular row count. for eg., offset=0 will return the records 1 and more.", defaultValue = "0") @Valid @RequestParam(value = "offset", required = false, defaultValue = "0") Integer offset)
			throws Exception
	{
		List<ValidationFailure> vf = new ArrayList<ValidationFailure>();

		GTPRunData data = openAPIRunData.getGtpRundata();

		if (!ValidateAccountInformation.validateAccountIdisNumber(accountId)) {
			throw new GTPBusinessValidationException("Unauthorized access to account");
		}
		if (!ValidateAccountInformation.validateAccountIdExist(accountId)) {
			throw new GTPBusinessValidationException("Unauthorized access to account");
		}
		if (!ValidateAccountInformation.validateDateFormat(fromDate)
				|| !ValidateAccountInformation.validateDateFormat(toDate)) {
			ValidationFailure vfid = new ValidationFailure();
			vfid.setField("Value Date");
			vfid.setDescription("Invalid date format");
			vf.add(vfid);
		}
		if (vf.size() == 0 && !ValidateAccountInformation.validateFromDateTodate(fromDate, toDate)) {
			ValidationFailure vfid = new ValidationFailure();
			vfid.setField("Value Date");
			vfid.setDescription(Localization.getString(RestAPIConstants.EN, "DATE_VALIDATION_ERROR"));
			vf.add(vfid);
		}
		if (vf.size() > 0) {
			throw new ValidationFieldException(vf);
		}
			data.getParameters().add("account_id", data.getParameters().get("accounts"));
			data.getParameters().add("create_date", ConvertTools.stringIsoDateToInternalDate(fromDate));
			data.getParameters().add("create_date2", ConvertTools.stringIsoDateToInternalDate(toDate));
			return new ResponseEntity<AccountStatement>(objectMapper.readValue(accountsAndBalancesService.getAccountStatement(data,limit,offset).toString(), AccountStatement.class), HttpStatus.OK);

	}
	
	@Override
	public ResponseEntity<Object> requestAccountStatement(@Valid String accountStatementPayload)
			throws Exception {
		JSONObject requestPayload = new JSONObject(accountStatementPayload);
		JSONObject messageResponse = accountStatementServiceImpl.generateAccountStatement(requestPayload, openAPIRunData.getGtpRundata());
		return new ResponseEntity<>(messageResponse.toString(), HttpStatus.OK);
	}

	public ResponseEntity<Object> getAdditionalPostingDetails(
			@ApiParam(value = "Filter accounts based on account type") @RequestParam(value = "lineId", required = false) String lineId, 
    		@ApiParam(value = "Filter accounts based on account owner type") @RequestParam(value = "statementId", required = false) String statementId)
			throws Exception
	{
		GTPRunData data = openAPIRunData.getGtpRundata();
		
		data.getParameters().add("account_id", data.getParameters().get("accounts"));
		Map<String,String> keys= new HashMap<String,String>();
		keys.put("line_id",lineId);
		keys.put("statement_id",statementId);
		Object messageResponse = AdditionalPostingDetails.getStatementAdditionalPostingDetails(keys,data);

		return new ResponseEntity<>(messageResponse.toString(), HttpStatus.OK);

	}

}
