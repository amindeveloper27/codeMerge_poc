package com.misys.portal.product.validator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cash.product.ft.common.FundTransfer;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.AccountUtils;
import com.misys.portal.common.tools.CashUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.systemfeatures.common.StaticAccount;

public class NCFundTransferValidatorServiceImpl implements NCTransactionProductFileValidatorService
{

	private static final Logger LOG = LoggerFactory.getLogger(NCFundTransferValidatorServiceImpl.class);

	private static final String ENTITY_ACCOUNT_NOT_EXISTS = "Account not belongs to this Entity.";

	private static final String CREDIT_DEBIT_ACCOUNT_SAME = "Debit Account and Credit Account are same.";

	private static final String DEBIT_ACCOUNT_NULL = "Debit Account should not be blank.";

	private static final String CREDIT_ACCOUNT_NULL = "Credit Account should not be blank.";

	private static final String FT_CCY_DEBIT_CCY_CREDIT_CCY = "Debit Account Currency or Credit Account Currency is not matching with the Funds Transfer Currency.";

	private static final String FT_AMT_ZERO = "Fund Transfer Amount can't be Zero or Less than Zero";

	public static final String EXTERNAL_ACCOUNT = "05";

	public static final String VALIDATION_MODE = "1";
	
	public static final String CHARGE_OPTION = "charge_option";
	
	static final String[] SUB_PRODUCT_LIST = new String[] { BusinessCodes.N047_DOMESTIC_TRANSFER,BusinessCodes.N047_THIRD_PARTY_TRANSFER, BusinessCodes.N047_MT103,BusinessCodes.N047_MT101,BusinessCodes.N047_FI103,
			BusinessCodes.N047_PICO,BusinessCodes.N047_PIDD, BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER, BusinessCodes.N047_DDA};


	public void validate(TransactionProductFile file) throws GTPBusinessValidationException
	{
		// Validation on Transaction Product File goes here.
		if (file instanceof FundTransferFile)
		{
			FundTransferFile theFile = (FundTransferFile) file;
			validateSwiftBICCode(theFile);
			validateCountryCode(theFile);
			validateRecurringTerminate(theFile);
		}
	}

	public void validateContext(TransactionProductFile file, Map<String, Object> context)
			throws GTPBusinessValidationException
	{
		if (file instanceof FundTransferFile)
		{
			FundTransferFile theFile = (FundTransferFile) file;
			if (!context.containsKey(TechnicalResourceProvider.USER))
			{
				throw new GTPBusinessValidationException("User name not found.",
						ErrorCodes.FT_ERROR_001);
			}
			GTPUser gtpUser = (GTPUser) context.get(TechnicalResourceProvider.USER);
			validateSubProduct(theFile, gtpUser);
			if(theFile.getSub_product_code().getStringValue() != null && 
			   (BusinessCodes.N047_MT101.equals(theFile.getSub_product_code().getStringValue()) ||
				BusinessCodes.N047_MT103.equals(theFile.getSub_product_code().getStringValue())	||
				BusinessCodes.N047_FI103.equals(theFile.getSub_product_code().getStringValue()) ||
				BusinessCodes.N047_FI202.equals(theFile.getSub_product_code().getStringValue())) )
			{
				validateChargeOption(theFile, gtpUser); 
			} 
			if(theFile.getSub_product_code() != null && 
			   BusinessCodes.N047_DOMESTIC_TRANSFER.equals(theFile.getSub_product_code().getStringValue()))
			{
				validatePurposeOfTransfer(theFile, gtpUser);
			}
		}
		else
		{
			throw new GTPBusinessValidationException("The file is not a Fund Transfer File.",
					TPF_ERROR_01);
		}
	}

	/**
	 * This method is to return the matching account from the list of accounts
	 * <li>{@link FTValidatorServiceImpl#getMatchedAccount(accountMap, matchAccountNumber)}</li>
	 *
	 * @param accountMap
	 * @param matchAccountNumber Account number to compare with the set of accounts.
	 */
	private Account getMatchedAccount(Map<Integer, Account> accountMap, String matchAccountNumber)
	{
		Account matchedAccount = null;
		for (Map.Entry<Integer, Account> entry : accountMap.entrySet())
		{
			Account account = entry.getValue();
			if (matchAccountNumber.equals(account.getAccount_no().getValue()))
			{
				matchedAccount = account;
				break;
			}
		}
		return matchedAccount;
	}

	protected boolean isCustOrCounterPartyUser(GTPUser customerUser)
	{
		// Next value setup if user is a customer user only
		boolean returnValue = false;
		if (GTPSecurity.isCustomer(customerUser) || GTPSecurity.isCounterparty(customerUser))
		{
			returnValue = true;
		}
		return returnValue;
	}

	/**
	 * This method is used for the Business validation of input value Credit Account or Debit Account
	 * belongs to the same Entity selected by the customer user.<br>
	 *
	 * @param file FundTransferFile cannot be null {@link FundTransferFile}
	 * @param customerUser cannot be null {@link GTPUser}
	 * @throws GTPBusinessValidationException Thrown if the Account is not listed under the selected
	 *             Entity
	 */
	protected void validateAccountBelongsToEntity(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		String entity = file.getEntity().getValue();
		String accountNo = file.getAccount().getValue();
		boolean isEntityAcctExists = false;
		if (StringUtils.isNotEmpty(entity))
		{
			UserAccountSet userAccounts = customerUser.getAccounts();
			Comparator accountComparator = new Comparator<Account>()
			{

				public int compare(Account a1, Account a2)
				{
					return a1.getAccount_id()
							.getStringValue()
							.compareTo(a2.getAccount_id().getStringValue());
				}
			};
			// accounts from entity, if any
			Set<Account> accountsbyEnity = userAccounts.getAccountsFromEntity(entity, accountComparator);
			for (Account account : accountsbyEnity)
			{
				if (account.getAccount_no().getValue().equals(accountNo))
				{
					isEntityAcctExists = true;
					break;
				}
			}
			if (!isEntityAcctExists)
			{
				throw new GTPBusinessValidationException(ENTITY_ACCOUNT_NOT_EXISTS,
						ErrorCodes.FT_ERROR_041, new Object[]
						{ entity });
			}
		}
	}

	/**
	 * This method validates the Fund Transfer Amount entered by the user for Zero or Less than Zero
	 * Amount .</br>
	 * If the Fund Transfer type is:</br>
	 * </br>
	 * FT Internal Transfer then
	 * <li>Funds Transfer Amount is validated for validated for the Zero or Less than Zero Amount.</br>
	 * </br>
	 * Outgoing FT Payment then</br>
	 * </br>
	 * <li>Debit Amount or Payment Amount is validated for the Zero or Less than Zero Amount.
	 */
	protected void validateAmount(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		FundTransfer product = file.getFundTransfer();
		// Check the ft amount is greater than zero
		AmountField ftAmount = new AmountField(product.getApplicant_act_cur_code().getValue());
		ftAmount.setValue(product.getFt_amt().getValue());
		if (StringUtils.isEmpty(ftAmount.getStringValue())
				|| (ftAmount.getValue().compareTo(new BigDecimal(0)) <= 0))
		{
			throw new GTPBusinessValidationException(FT_AMT_ZERO, ErrorCodes.FX_ERROR_06);
		}
	}

	/**
	 * This method is used for the Business validation of the user input values Debit Account and Credit
	 * Account. </br>
	 * If the Debit Account and Credit Account are similar for the Fund Transfer, then
	 * GTPBusinessValidationException is thrown.
	 *
	 * @param file FundTransferFile cannot be null {@link FundTransferFile}
	 * @param customerUser cannot be null {@link GTPUser}
	 * @throws GTPBusinessValidationException Thrown when Debit Account is null or Credit Account is null
	 *             or Debit Account and Credit Account are same.
	 */
	protected void validateDebitCreditAccountNotSimilar(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		Account debitAccount = null;
		Account creditAccount = null;
		debitAccount = getMatchedAccount(
				customerUser.getAccounts().getAccounts(),
					file.getAccount().getValue());
		if (debitAccount == null)
		{
			throw new GTPBusinessValidationException(DEBIT_ACCOUNT_NULL, ErrorCodes.FX_ERROR_02);
		}
		if (!file.getListOfCounterparties().isEmpty())
		{
			Counterparty counterParty = (file.getListOfCounterparties().get(0));
			if ((counterParty != null) && (counterParty.getCounterparty_act_no() != null))
			{
				creditAccount = getMatchedAccount(
						customerUser.getAccounts().getAccounts(),
							counterParty.getCounterparty_act_no().getValue());
				if (creditAccount == null)
				{
					throw new GTPBusinessValidationException(CREDIT_ACCOUNT_NULL,
							ErrorCodes.FX_ERROR_03);
				}
			}
		}
		if ((creditAccount != null) && creditAccount.equals(debitAccount))
		{
			throw new GTPBusinessValidationException(CREDIT_DEBIT_ACCOUNT_SAME, ErrorCodes.FX_ERROR_04);
		}
	}

	/**
	 * This method is used for the Business validation of the user input values Fund Transfer Currency,
	 * Credit Account Currency and Debit Account Currency.<br>
	 * The Credit Account Currency or Debit Account Currency should match with the Fund Transfer Currency
	 * otherwise GTPBusinessValidationException is thrown.
	 *
	 * @param file FundTransferFile cannot be null {@link TransactionProductFile}
	 * @param customerUser cannot be null {@link GTPUser}
	 * @throws GTPBusinessValidationException Thrown when customer selected currency not match with the
	 *             Credit Account Currency or Debit Account Currency.
	 */
	protected void validateDebitCreditTransferCurrency(TransactionProductFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		FundTransfer product = (FundTransfer) file.getProduct();
		Counterparty counterParty = (((FundTransferFile) file).getListOfCounterparties().get(0));
		String ftCCY = product.getCur_code().getValue();
		String creditAcctCCY = counterParty.getCounterparty_cur_code().getValue();
		String debitAcctCCY = product.getApplicant_act_cur_code().getValue();
		if (StringUtils.isNotEmpty(ftCCY)
				&& StringUtils.isNotEmpty(creditAcctCCY)
					&& StringUtils.isNotEmpty(debitAcctCCY)
					&& !(ftCCY.equalsIgnoreCase(debitAcctCCY) || ftCCY.equalsIgnoreCase(creditAcctCCY)))
		{
			throw new GTPBusinessValidationException(FT_CCY_DEBIT_CCY_CREDIT_CCY,
					ErrorCodes.FX_ERROR_05);
		}
	}

	/**
	 * This method is used for the Business validation of the user input values, Sub Product Treasury
	 * Internal Fund Transfer (TRINT) and Treasury External Fund Transfer (TRTPT). <br>
	 * <br>
	 * {@link FTValidatorServiceImpl#validateTRINT(FundTransferFile, GTPUser)} for the Treasury Internal
	 * Fund Transfer method validates the <br>
	 * <br>
	 * <li>Credit Account and Debit Account selected for Fund Transfer are from the selected Entity.</li>
	 * <li>Credit Account and Debit Account are not similar</li>
	 * <li>Currency with the Credit Account Currency or Debit Account Currency. The Credit Account
	 * Currency or Debit Account Currency should match with the Fund Transfer Currency. <br>
	 * <br>
	 * {@link FTValidatorServiceImpl#validateTRTPT(FundTransferFile, GTPUser)} for the Treasury External
	 * Fund Transfer (TRTPT) method validates the <br>
	 * <br>
	 * <li>Credit Account and Debit Account selected for Fund Transfer are from the selected Entity.</li>
	 *
	 * @param file FundTransferFile cannot be null {@link FundTransferFile}
	 * @param customerUser cannot be null {@link GTPUser}
	 * @throws GTPBusinessValidationException Thrown when Debit Account or Credit Account is null or
	 *             Debit Account and Credit Account are similar</br>
	 *             Credit Account and Debit Account selected for Fund Transfer are from the selected
	 *             Entity.</br>
	 *             If Funds Transfer Currency is not matching with the Credit Account Currency or Debit
	 *             Account Currency.
	 */
	protected void validateSubProduct(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		if (BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL.equals(file.getSub_product_code().getValue())
				&& isCustOrCounterPartyUser(customerUser))
		{
			validateTRINT(file, customerUser);
		}
		if (BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL.equals(file.getSub_product_code().getValue())
				&& isCustOrCounterPartyUser(customerUser))
		{
			validateTRTPT(file, customerUser);
		}
	}
	
	/**
	 * This method validates the SWIFT BIC Code.
	 *  to do : implementation for other products
	 * @param file {@link FundTransferFile}, the transaction file.
	 * @throws GTPBusinessValidationException
	 */

	protected void validateSwiftBICCode(FundTransferFile file)
			throws GTPBusinessValidationException
	{	
		//intermediary_bank_swift_bic_code
		List<String> intermediaryBankSubProducts= new ArrayList<>();
		intermediaryBankSubProducts.add(BusinessCodes.N047_MT103);
		intermediaryBankSubProducts.add(BusinessCodes.N047_MT101);
		intermediaryBankSubProducts.add(BusinessCodes.N047_FI103);
		intermediaryBankSubProducts.add(BusinessCodes.N047_FI202);
		
		if (intermediaryBankSubProducts.contains(String.valueOf(file.getSub_product_code())))  
		{
			String intermediarySwiftBICCode=file.getFundTransfer().getObjectData().getField("intermediary_bank_swift_bic_code")!=null ? String.valueOf(file.getFundTransfer().getObjectData().getField("intermediary_bank_swift_bic_code")): null;
			String intermediaryBankCountry=file.getFundTransfer().getObjectData().getField("intermediary_bank_country")!=null ? String.valueOf(file.getFundTransfer().getObjectData().getField("intermediary_bank_country")):null;
			
			if(!StringUtils.isBlank(intermediarySwiftBICCode)&&
					!StringUtils.isBlank(intermediaryBankCountry)&&
					!Utils.ValidateSwiftCode(intermediarySwiftBICCode,intermediaryBankCountry))
			{
				throw new GTPBusinessValidationException("Invalid intermediary SwiftBICCode", ErrorCodes.FT_ERROR_105);
			}
		}
		if (BusinessCodes.N047_FI202.equals(String.valueOf(file.getSub_product_code()))) 
		{
			String swiftBICCode=file.getFundTransfer().getObjectData().getField("ordering_institution_swift_bic_code")!=null ?String.valueOf(file.getFundTransfer().getObjectData().getField("ordering_institution_swift_bic_code")):null;
			String bankCountry=file.getFundTransfer().getObjectData().getField("ordering_institution_country")!=null ? String.valueOf(file.getFundTransfer().getObjectData().getField("ordering_institution_country")): null;
			
			if(!StringUtils.isBlank(swiftBICCode)&&
					!StringUtils.isBlank(bankCountry)&&
					!Utils.ValidateSwiftCode(swiftBICCode,bankCountry))
			{
				throw new GTPBusinessValidationException("Invalid SWIFT BIC Code", ErrorCodes.FT_ERROR_105);
			}
		}
		else if (BusinessCodes.N047_FI103.equals(String.valueOf(file.getSub_product_code()))) 
		{
			String swiftBICCode=file.getFundTransfer().getObjectData().getField("ordering_customer_bank_swift_bic_code")!=null ?String.valueOf(file.getFundTransfer().getObjectData().getField("ordering_customer_bank_swift_bic_code")):null;
			String bankCountry=file.getFundTransfer().getObjectData().getField("ordering_customer_bank_country")!=null ? String.valueOf(file.getFundTransfer().getObjectData().getField("ordering_customer_bank_country")):null;
			
			if(!StringUtils.isBlank(swiftBICCode)&&
					!StringUtils.isBlank(bankCountry)&&
					!Utils.ValidateSwiftCode(swiftBICCode,bankCountry))
			{
				throw new GTPBusinessValidationException("Invalid SWIFT BIC Code", ErrorCodes.FT_ERROR_105);
			}
		}
	}
	/**
	 * This method is to validate Sub Product TRINT (Treasury Internal Fund Transfer) Business validation
	 * for the user input values.<br>
	 * The following validations are performed: <br>
	 * <li>{@link FTValidatorServiceImpl#validateDebitCreditTransferCurrency(FundTransferFile, GTPUser)}
	 * , which validates the Funds Transfer Currency with the Credit Account Currency and Debit Account
	 * Currency.<br>
	 * </li>
	 * <li>{@link FTValidatorServiceImpl#validateAccountBelongsToEntity(FundTransferFile, GTPUser)} ,
	 * which validates the Credit Account and Debit Account selected for Fund Transfer are from the
	 * selected Entity.<br>
	 * </li>
	 * <li>{@link FTValidatorServiceImpl#validateDebitCreditAccountNotSimilar(FundTransferFile, GTPUser)}
	 * , which validates the Credit Account and Debit Account selected for Fund Transfer are not
	 * similar.</br>
	 * </li>
	 * <li>{@link FTValidatorServiceImpl#validateAmount(FundTransferFile, GTPUser)} , which validates the
	 * Fund Transfer Amount entered by the user.</li>
	 *
	 * @param file FundTransferFile cannot be null {@link FundTransferFile}
	 * @param customerUser cannot be null {@link GTPUser}
	 * @throws GTPBusinessValidationException Thrown if Customer selected currency not match with the
	 *             Credit Account Currency or Debit Account Currency</br>
	 *             the Account is not listed under the selected Entity.</br>
	 *             Debit Account is null or Credit Account is null or Debit Account and Credit Account
	 *             are same.</br>
	 *             Fund Transfer amount is Zero or less than Zero.</br>
	 */
	protected void validateTRINT(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		validateAmount(file, customerUser);
		validateAccountBelongsToEntity(file, customerUser);
		validateDebitCreditAccountNotSimilar(file, customerUser);
		validateDebitCreditTransferCurrency(file, customerUser);
	}

	/**
	 * This method is to validate Sub Product TRTPT (Treasury External Fund Transfer) Business validation
	 * for the user input values.<br>
	 * The following validations are performed:<br>
	 * <li>{@link FTValidatorServiceImpl#validateAccountBelongsToEntity(FundTransferFile, GTPUser)} ,
	 * This method is used for the Business validation of input value Credit Account or Debit Account
	 * belongs to the same Entity selected by the customer user.<br>
	 * <li>{@link FTValidatorServiceImpl#validateAmount(FundTransferFile, GTPUser)} , which validates the
	 * Fund Transfer Amount entered by the user.</li>
	 *
	 * @param file FundTransferFile cannot be null {@link FundTransferFile}
	 * @param customerUser cannot be null {@link GTPUser}
	 * @throws GTPBusinessValidationException Thrown
	 *             <li>if Credit Account and Debit Account selected for Fund Transfer are not from the
	 *             selected Entity.</br>
	 *             <li>Fund Transfer amount is Zero or less than Zero.</br>
	 */
	protected void validateTRTPT(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		validateAmount(file, customerUser);
		validateAccountBelongsToEntity(file, customerUser);
	}

	/**
	 * Validates to see if transfer currency (ft_cur_code) equals either from (Applicant_act_cur_code)or
	 * to (Counterparty_cur_code) currency
	 *
	 * @param ftFile
	 * @throws GTPBusinessValidationException
	 */
	protected void validateCurrencyMatchesFromToCurrency(FundTransferFile ftFile)
			throws GTPBusinessValidationException
	{
		FundTransfer ft = ftFile.getFundTransfer();
		String subProdCode = ft.getSub_product_code().getValue();
		String creditCurrency = null;
		String fileSubProductType = ft.getSub_product_code().getValue();
		String entity = ft.getEntity().getValue();
		Entity userEntity = null;
		try
		{
			if (null != entity)
			{
				userEntity = Entity.retrieveFromAbbvName(entity, ft.getCompany_id().getStringValue());
			}
		}
		catch (GTPException e)
		{
			LOG.error("error while retreiving entity details.");
			throw new GTPBusinessValidationException("Error while retreiving debit account details",
					ErrorCodes.CFB_ERROR_52, e);
		}
		Account debitAc = new Account();
		StaticAccount creditAc = new StaticAccount();
		LOG.info("retreiving debit account details from DB by account number...");
		try
		{
			debitAc.retrieve(
					AccountUtils.getAccountIdFromAccountNoAndBOCustNumber(
							ft.getApplicant_act_no().getStringValue(),
								ft.getApplicant_reference().getStringValue()));
		}
		catch (GTPException e1)
		{
			LOG.error("Error while retreiving debit account details");
			throw new GTPBusinessValidationException("Error while retreiving debit account details",
					ErrorCodes.L0006, e1);
		}
		boolean isPAB = Utils.isPAB(
				ft.getInp_user_id().getStringValue(),
					debitAc.getAccount_id().getStringValue(),
					userEntity);
		// Validating the condition only for Defined Sub product list as it might not be applicable for different sub product code defined in customization.
		if (isPAB && (Arrays.asList(SUB_PRODUCT_LIST).contains(fileSubProductType)))
		{
			LOG.info("retreiving credit account details from DB by account number...");
			try
			{
				creditAc.retrieveByAccountNumber(
						ftFile.getListOfCounterparties().get(0).getCounterparty_act_no().getValue(),
							ft.getCompany_id().getValue().intValue());
				creditCurrency = creditAc.getCur_code().getValue();
			}
			catch (Exception e)
			{
				LOG.error("Error while retreiving credit account details");
				throw new GTPBusinessValidationException("Error while retreiving credit account details",
						ErrorCodes.L0006,e);
			}
		}
		else
		{
			creditCurrency = ftFile.getListOfCounterparties()
					.get(0)
					.getCounterparty_cur_code()
					.getValue();
		}
		String bulkRefId = ft.getBulk_ref_id().getValue();
		String bankBaseCurrency = null;
		try
		{
			bankBaseCurrency = GTPSecurity
					.getCompany(ftFile.getIssuing_Bank().getAbbv_name().getStringValue())
					.getBase_cur_code();
		}
		catch (CompanyNotFoundException e)
		{
			LOG.error(
					"Company " + ftFile.getIssuing_Bank().getAbbv_name().getStringValue() + " not found",
						e);
		}
		catch (GTPException e)
		{
			LOG.error(e.getMessage(), e);
		}
		if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProdCode)
				|| BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProdCode)
					|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProdCode))
		{
			String debitCurrency = debitAc.getCur_code().getValue();
			String transferCurrency = ft.getFt_cur_code().getValue();
			// String creditCurrency = creditAc.getCur_code().getValue();
			if (StringUtils.isNotEmpty(bulkRefId))
			{
				if ((BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProdCode)
						|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProdCode))
						&& !(transferCurrency.equals(debitCurrency)
								|| transferCurrency.equals(creditCurrency)))
				{
					throw new GTPBusinessValidationException(
							"Transfer Currency does not match either From or To Currency",
							ErrorCodes.FT_ERROR_039);
				}
				else if (BusinessCodes.N047_DOMESTIC_TRANSFER.equals(subProdCode)
						&& StringUtils.isNotEmpty(bankBaseCurrency)
						&& !transferCurrency.equals(bankBaseCurrency))
				{
					
					throw new GTPBusinessValidationException(
								"Transfer Currency does not match to Bank Base Currency",
								ErrorCodes.FT_ERROR_039);
				}
			}
			else
			{
				if (StringUtils.isEmpty(transferCurrency)
						|| !(transferCurrency.equals(debitCurrency)
								|| transferCurrency.equals(creditCurrency)))
				{
					throw new GTPBusinessValidationException(
							"Transfer Currency does not match either From or To Currency",
							ErrorCodes.FT_ERROR_039);
				}
			}
		}
	}

	/**
	 * This method validates whether the beneficiary belongs to the entity selected for the transaction.
	 *
	 * @param file {@link FundTransferFile}, the transaction file.
	 * @throws GTPBusinessValidationException Thrown when Beneficiary doesn't belong to the entity
	 *             selected for the transaction.
	 */
	protected void validateBeneficiaryEntity(FundTransferFile file) throws GTPBusinessValidationException
	{
		StaticAccount beneficiary = new StaticAccount();
		String beneAcctNo = file.getListOfCounterparties().get(0).getCounterparty_act_no().getValue();
		String beneAcctName = file.getListOfCounterparties().get(0).getCounterparty_name().getValue();
		int companyId = file.getFundTransfer().getCompany_id().getValue();
		try
		{
			// retrieve master beneficiary details
			beneficiary.retrieveByAccountNumber(beneAcctNo, beneAcctName, companyId);
		}
		catch (Exception e)
		{
			throw new GTPBusinessValidationException("Technical Error encountered :: " + e.getMessage(),
					ErrorCodes.FT_ERROR_099, e);
		}
		String beneEntity = beneficiary.getEntity().getValue();
		String fileEntity = file.getEntity().getValue();
		if (StringUtils.isNotEmpty(fileEntity)
				&& StringUtils.isNotEmpty(beneEntity)
					&& (!TechnicalResourceProvider.WILDCARD.equals(beneEntity)
							&& !fileEntity.equals(beneEntity)))
		{
			throw new GTPBusinessValidationException(
					"Beneficiary doesn't belong to the entity " + fileEntity, ErrorCodes.FT_ERROR_040,
					new Object[]
					{ fileEntity });
		}
	}
	
	/**
	 * validating charge_option for MT103, MT101, FI103, FI202
	 * 
	 * @param ftFile
	 * @throws GTPBusinessValidationException
	 */
	protected void validateChargeOption(FundTransferFile ftFile, GTPUser gtpUser)
			throws GTPBusinessValidationException
	{
		String language = gtpUser.getLanguage();
		if(ftFile.getProduct().getObjectData().getField(CHARGE_OPTION) != null
		   && !Utils.isValidRemittanceChargeOption(ftFile.getProduct().getObjectData().getField(CHARGE_OPTION).getStringValue(), language))
		{
			throw new GTPBusinessValidationException("invalid charge option", ErrorCodes.FT_ERROR_103);
		}
	}
	
	/**
	 * This method validates the country code.
	 *  to do : implementation for other products
	 * @param file {@link FundTransferFile}, the transaction file.
	 * @throws GTPBusinessValidationException
	 */

	protected void validateCountryCode(FundTransferFile file)
			throws GTPBusinessValidationException
	{
		if (BusinessCodes.N047_PIDD.equals(file.getSub_product_code().getStringValue())) {
			if(file.getFundTransfer().getObjectData().contains("drawn_on_country")) {
				String drawnOnCountryCode = file.getFundTransfer().getObjectData().getField("drawn_on_country")
						.getStringValue();
				if (StringUtils.isNotEmpty(drawnOnCountryCode)) {
					if (!Utils.isValidCountryCode(drawnOnCountryCode)) {
				throw new GTPBusinessValidationException("Invalid drawn on country code", ErrorCodes.FT_ERROR_104);
			}
				}	
			}
		}
	}
	
	/**
	 * validating charge_option for DOM FT
	 * 
	 * @param ftFile
	 * @throws GTPBusinessValidationException
	 */
	protected void validatePurposeOfTransfer(FundTransferFile ftFile, GTPUser gtpUser)
			throws GTPBusinessValidationException
	{
		String language = gtpUser.getLanguage();
		if(ftFile.getFundTransfer().getTransfer_purpose() != null 
				&& StringUtils.isNotBlank(ftFile.getFundTransfer().getTransfer_purpose().getStringValue())
				&& !Utils.isValidPurposeOfTransfer(ftFile.getFundTransfer().getTransfer_purpose().getStringValue(), language))
		{
			throw new GTPBusinessValidationException("invalid Purpose of Transfer", ErrorCodes.FT_ERROR_108);
		}
	}
	
	protected void validateRecurringTerminate(FundTransferFile file)
			throws GTPBusinessValidationException{
		String tnxTypeCode = file.getFundTransfer().getTnx_type_code().getStringValue();
		String refId = file.getFundTransfer().getRef_id().getStringValue();
		String tnxId = file.getFundTransfer().getTnx_id().getStringValue();
		if(StringUtils.isNotBlank(tnxTypeCode) 
				&& BusinessCodes.N002_CANCEL.equals(tnxTypeCode)){
			String existingTnxId = null;
			try
			{
				existingTnxId = CashUtils.retrieveTnxIdFromRefIdNTnxType(refId, tnxTypeCode, 
						BusinessCodes.N015_DRAFT);
			}
			catch ( Exception e)
			{
				LOG.error(
						"retrieveTnxIdFromRefIdNTnxType - fetching tnx_id with ref_id = "
								+ refId,
						e);
			}
			if(StringUtils.isNotBlank(existingTnxId) 
					&& StringUtils.isNotBlank(tnxId)
					&& !tnxId.equals(existingTnxId)){
				throw new GTPBusinessValidationException(
						"Recurring transfer termination is in progress for reference id "
						+ refId,
						ErrorCodes.ERROR_ACTION_REQUIRED_MULTIPLE_RESPONSE);
			}
		}
	}
}