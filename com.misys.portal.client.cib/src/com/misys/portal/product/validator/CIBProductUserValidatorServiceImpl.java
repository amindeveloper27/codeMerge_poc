package com.misys.portal.product.validator;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.services.TurbineServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.BusinessDateException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService;
import com.misys.portal.product.bk.error.BulkErrorLevel;
import com.misys.portal.product.bk.error.BulkValidationErrorCodes;
import com.misys.portal.product.bk.validation.ErrorHandler;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.util.MasterProductFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.CompanySet;
import com.misys.portal.services.holidayscutoff.BusinessCalendar;
import com.misys.portal.services.holidayscutoff.HolidaysAndCutOff;
import com.misys.portal.services.rundata.DefaultGTPRunData;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.common.StaticAccount;
import com.misys.portal.webservices.apis.config.RestAPIConstants;

/**
 * This service will implement all the business validations defined in
 * ProductValidator.
 *
 * 
 * @author shyamcha
 *
 */
public class CIBProductUserValidatorServiceImpl extends TurbineBaseService implements ProductUserValidatorService
{
	private static final Logger LOG = LoggerFactory.getLogger(CIBProductUserValidatorServiceImpl.class);

	private static final String PRODUCT_VALIDATOR = "Product Validator, user entity check, user: ";
	
	private static final String IN_CONTEXT = " in the context of product: ";
	
	private static final String FROM_COMPANY = " from company: ";
	
	@Override
	public void businessDates(TransactionProductFile file, GTPUser customerUser) throws GTPException
	{
		// No business date
		List<String> dates = file.getBusinessDates();
		if (dates == null)
		{
			return;
		}
		String userBankTimeZone = String.valueOf(customerUser.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
		
		for (Iterator<String> ite = dates.iterator(); ite.hasNext();)
		{
			String date = ite.next();
			DateField dateF;
			try
			{
				dateF = (DateField) file.getProduct().getClass().getField(date).get(file.getProduct());
			}
			catch (Exception e)
			{
				throw new GTPException("Product Validator, business calendar, unable to get date: "
						+ date
							+ " for "
							+ file.getRef_id().getValue()
							+ ".",
						e);
			}
			if (dateF.getValue() == null)
			{
				return;
			}
			String subProductCode = file.getSub_product_code().getValue();
			if (file instanceof FundTransferFile)
			{
				FundTransferFile ftFile = (FundTransferFile) file;
				GTPCompany bank = null;
				if (ftFile.getIssuing_Bank().getAbbv_name() != null)
				{
					bank = GTPSecurity
							.getCompany(ftFile.getIssuing_Bank().getAbbv_name().getStringValue());
				}
				if (bank != null)
				{
					userBankTimeZone = (StringUtils.isNotBlank(bank.getTimeZone())) ? bank.getTimeZone()
							: userBankTimeZone;
				}
				if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
						|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode))
				{
					if (ftFile.getCur_code()
							.getStringValue()
							.equals(
									ftFile.getFundTransfer()
											.getApplicant_act_cur_code()
											.getStringValue()))
					{
						subProductCode = subProductCode + "S";
					}
					else
					{
						subProductCode = subProductCode + "D";
					}
				}
			}
			// As trade funds transfers have multi bank implementation, they don't support holiday cutoff
			// validations Portal side Business Day Validation is not required for Treasury products as
			// Back office will take care of this.
			if (!BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode)
					&& !BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProductCode)
						&& !BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL.equals(subProductCode)
						&& !BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL.equals(subProductCode))
			{
				if (StringUtils.isNotEmpty(file.getProduct().getBulk_ref_id().getStringValue()))
				{
					checkBusinessDate(
							dateF,
								file.getMain_bank_abbv_name().getValue(),
								BusinessCodes.N001_BK,
								subProductCode,
								file.getCur_code().getValue(),
								userBankTimeZone);
				}
				else
				{
					checkBusinessDate(
							dateF,
								file.getMain_bank_abbv_name().getValue(),
								file.getProduct_code().getValue(),
								subProductCode,
								file.getCur_code().getValue(),
								userBankTimeZone);
				}
			}
		}
		if(LOG.isDebugEnabled())
		{
			LOG.debug("Business Dates validated successfully for transaction: " + file.getRef_id() + ".");
		}
	}
	
	/**
	 * Check if dates are a valid business dates.
	 *
	 * @param file
	 */
	public void businessDates(TransactionProductFile file) throws GTPException
	{
		// No business date
		List<String> dates = file.getBusinessDates();
		if (dates == null)
		{
			return;
		}
		for (Iterator<String> ite = dates.iterator(); ite.hasNext();)
		{
			String date = ite.next();
			DateField dateF;
			try
			{
				dateF = (DateField) file.getProduct().getClass().getField(date).get(file.getProduct());
			}
			catch (Exception e)
			{
				throw new GTPBusinessValidationException(
						"Product Validator, business calendar, unable to get date: "
								+ date
									+ " for "
									+ file.getRef_id().getValue()
									+ ".",
						BulkValidationErrorCodes.PROD_VALIDATOR_ERROR_UNABLE_TO_GET_BUSINESS_DATE, e);
			}
			if (dateF.getValue() == null)
			{
				return;
			}
			String subProductCode = file.getSub_product_code().getValue();
			if (file instanceof FundTransferFile)
			{
				FundTransferFile ftFile = (FundTransferFile) file;
				if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
						|| BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode))
				{
					if (ftFile.getCur_code()
							.getStringValue()
							.equals(
									ftFile.getFundTransfer()
											.getApplicant_act_cur_code()
											.getStringValue()))
					{
						subProductCode = subProductCode + "S";
					}
					else
					{
						subProductCode = subProductCode + "D";
					}
				}
			}
			// As trade funds transfers have multi bank implementation, they don't support holiday cutoff
			// validations Portal side Business Day Validation is not required for Treasury products as
			// Back office will take care of this.
			if (!BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProductCode)
					&& !BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProductCode)
						&& !BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL.equals(subProductCode)
						&& !BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL.equals(subProductCode))
			{
				checkBusinessDate(
						dateF,
							file.getMain_bank_abbv_name().getValue(),
							file.getProduct_code().getValue(),
							subProductCode);
			}
		}
		if(LOG.isDebugEnabled())
		{
			LOG.debug("Business Dates validated successfully for transaction: " + file.getRef_id() + ".");
		}
	}

	@Override
	public void checkBusinessDate(DateField date, String bankAbbvName, String productCode,
			String subProductCode, String currency, String userBankTimeZone) throws GTPException
	{
		BusinessCalendar businessCalendar = HolidaysAndCutOff
				.getBusinessCalendar(bankAbbvName, null, currency, productCode, subProductCode);
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date(date.getValue().getTime()));
		if (!HolidaysAndCutOff.isBusinessDay(businessCalendar, calendar, userBankTimeZone))
		{
			throw new BusinessDateException("Product Validator, business calendar, the following date: "
					+ date.getName()
						+ ", value: "
						+ date.getValue().toString()
						+ " is not a valid business date.");
		}
	}
	
	@Override
	public void checkBusinessDate(DateField date, String bankAbbvName, String productCode,
			String subProductCode) throws GTPException
	{
		BusinessCalendar businessCalendar = HolidaysAndCutOff
				.getBusinessCalendar(bankAbbvName, null, null, productCode, subProductCode);
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date(date.getValue().getTime()));
		if (!HolidaysAndCutOff.isBusinessDay(businessCalendar, calendar))
		{
			throw new GTPBusinessValidationException(
					"Product Validator, business calendar, the following date: "
							+ date.getName()
								+ ", value: "
								+ date.getValue().toString()
								+ " is not a valid business date.",
					BulkValidationErrorCodes.INVALID_BUSINESS_DATE);
		}
	}
	

	@Override
	public void companyBank(TransactionProductFile file, GTPUser customerUser) throws GTPException
	{
		if ((file.getMain_bank_abbv_name().getValue() == null)
				|| (file.getMain_bank_abbv_name().getValue().length() == 0))
		{
			return;
		}
		GTPCompany customer = GTPSecurity.getCompany(file.getCompany_name().getValue());
		for (Iterator<GTPCompany> ite = GTPSecurity.getRelations(customer).elements(); ite.hasNext();)
		{
			if (ite.next().getAbbv_name().equals(file.getMain_bank_abbv_name().getValue()))
			{
				LOG.debug(
						"Customer Bank validated successfully for transaction: "
								+ file.getRef_id()
									+ ".");
				return;
			}
		}
		throw new GTPException("Product Validator, company bank, bank: "
				+ file.getMain_bank_abbv_name().getValue()
					+ " is not linked to customer: "
					+ customerUser.getCompany_abbv_name()
					+ IN_CONTEXT
					+ file.getRef_id().getValue()
					+ ".");
	}

	@Override
	public void userAccount(TransactionProductFile file, GTPUser customerUser) throws GTPException
	{
		if(file.getSub_product_code().getValue().equals("CRD")) return;
		if ((file.getAccount() == null) || file.getAccount().isNull())
		{
			return;
		}
		String accountNo = file.getAccount().getValue().trim();
		UserAccountSet userAccounts = customerUser.getAccounts();
		for (Iterator<Account> ite = userAccounts.getAccounts().values().iterator(); ite.hasNext();)
		{
			Account account = ite.next();
			// find the matching account
			if (!accountNo.equals(account.getAccount_no().getValue()))
			{
				continue;
			}
			Object acctName = file.getTransactionProduct().getBulkField("applicant_act_name").getValue();
			// check for account name only if it is not external account ( As user cann't initiate any payment from external account)
			if ((acctName != null) && !BusinessCodes.N081_OTHER_BANK.equals(account.getOwner_type().getValue()) && !acctName.equals(account.getAcct_name().getValue()))
			{
				throw new GTPException("Account name " + acctName + " is not valid");
			}
			// Credit account or beneficiary account check active flag check
			if (BusinessCodes.N001_FT.equals(file.getProduct_code().getValue()))
			{
				FundTransferFile ftFile = (FundTransferFile) file;
				Counterparty counterParty = (ftFile.getListOfCounterparties().get(0));
				if ((counterParty != null) && (counterParty.getCounterparty_act_no() != null))
				{
					if ((BusinessCodes.N047_INTERNAL_TRANSFER)
							.equals(file.getProduct().getSub_product_code().getValue()) ||
							(BusinessCodes.N047_MT103)
							.equals(file.getProduct().getSub_product_code().getValue()))
					{
						for (Iterator<Account> itr = userAccounts.getAccounts().values().iterator(); itr
								.hasNext();)
						{
							Account counterpartyAccount = itr.next();
							if (!counterParty.getCounterparty_act_no().isNull() && !(counterParty.getCounterparty_act_no().getValue())
									.equals(counterpartyAccount.getAccount_no().getValue()))
							{
								continue;
							}
							if (BusinessCodes.N034_NO
									.equals(counterpartyAccount.getActv_flag().getValue()))
							{
								if (BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
								{
									file.getProd_stat_code().setValue(BusinessCodes.N005_EXPIRED);
									throw new GTPBusinessValidationException(
											"Both Debit Account "
													+ account.getAccount_no().getValue()
														+ " and Credit Account "
														+ counterpartyAccount.getAccount_no().getValue()
														+ " are inactive",
											BulkValidationErrorCodes.PROD_VALIDATOR_ERROR_CREDIT_DEBIT_ACCOUNT_IS_INACTIVE);
								}
								else
								{
									file.getProd_stat_code().setValue(BusinessCodes.N005_EXPIRED);
									throw new GTPBusinessValidationException(
											"Credit Account "
													+ counterpartyAccount.getAccount_no().getValue()
														+ " is inactive",
											BulkValidationErrorCodes.PROD_VALIDATOR_ERROR_CREDIT_ACCOUNT_IS_INACTIVE);
								}
							}
						}
					}
					else
					{
						if ((counterParty != null) && (counterParty.getCounterparty_act_no() != null))
						{
							StaticAccount beneAccount = new StaticAccount();
							try
							{
								beneAccount.retrieveByAccountNumber(
										counterParty.getCounterparty_act_no().getStringValue(),
											customerUser.getCompanyId());
							}
							
							catch (Exception e)
							{
								LOG.debug(
										"Beneficiary Account :( "
												+ counterParty.getCounterparty_act_no().getStringValue()
													+ ") is open beneficiary");					
							}
							BulkUploadFileFormatService fomatService = (BulkUploadFileFormatService) TurbineServices
									.getInstance().getService(
											com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService.SERVICE_NAME);
							if (fomatService.getServiceFormat().equals("STANDARD") && 
									!Utils.performRegexValidation(counterParty.getCounterparty_act_no().getStringValue(),
									DefaultResourceProvider.BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX))
							{
								ErrorHandler.createError(
										file,
										BulkValidationErrorCodes.INVALID_BENE_ACC_NO,
										BulkErrorLevel.TRANSACTION_LEVEL_ERROR,
										BusinessCodes.N004_ERROR);
							}
							
							String beneAccActiveFlag = beneAccount.getActive_flag().getStringValue();
							if (BusinessCodes.N034_NO.equals(beneAccActiveFlag))
							{
								if (BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
								{
									file.getProd_stat_code().setValue(BusinessCodes.N005_EXPIRED);
									throw new GTPBusinessValidationException("Both Debit Account "
											+ account.getAccount_no().getValue()
												+ " and Beneficiary Account "
												+ beneAccount.getAccount_no().getValue()
												+ " are inactive",
											"V0020");
								}
								else
								{
									file.getProd_stat_code().setValue(BusinessCodes.N005_EXPIRED);
									throw new GTPBusinessValidationException("Beneficiary Account "
											+ beneAccount.getAccount_no().getValue()
												+ " is inactive",
											"V0019");
								}
							}
						}
					}
				}
			}
			if (BusinessCodes.N034_NO.equals(account.getActv_flag().getValue()))
			{
				file.getProd_stat_code().setValue(BusinessCodes.N005_EXPIRED);
				throw new GTPBusinessValidationException(
						"Debit Account is " + account.getAccount_no().getValue() + " inactive",
						BulkValidationErrorCodes.PROD_VALIDATOR_ERROR_ACCOUNT_IS_INACTIVE);
			}
			Entity entity = customerUser.getEntity(file.getEntity().getValue());
			List<String> accountProducts = userAccounts.getAccountProperties(
					account.getAccount_id().getValue(),
						entity == null ? null : entity.getEntity_id().getValue(),
						UserAccountSet.PRODUCT);
			if (file.getSub_product_code().getValue() == null)
			{
				if (accountProducts.contains(file.getProduct_code().getValue()) || checkIfProductCodePresent(accountProducts, file.getProduct_code().getValue()))
				{
					LOG.debug(
							"User Account validated successfully for transaction: "
									+ file.getRef_id()
										+ ".");
					return;
				}
			}
			else if (accountProducts.contains(
					file.getProduct_code().getValue() + ":" + file.getSub_product_code().getValue()))
			{
				LOG.debug(
						"User Account validated successfully for transaction: "
								+ file.getRef_id()
									+ ".");
				return;
			}
		}
		throw new GTPBusinessValidationException(
				PRODUCT_VALIDATOR
						+ customerUser.getUserName()
							+ FROM_COMPANY
							+ customerUser.getCompany_abbv_name()
							+ " does not have access to account: "
							+ accountNo
							+ IN_CONTEXT
							+ file.getRef_id().getValue()
							+ "	 ("
							+ file.getProduct_code().getValue()
							+ "/"
							+ file.getSub_product_code().getValue()
							+ ").",
				BulkValidationErrorCodes.PROD_VALIDATOR_ERROR_USER_HAS_NO_ACCESS_TO_ACCOUNT);
	}

	private boolean checkIfProductCodePresent(List<String> accountProducts, String value) {
		Iterator<String> itr = accountProducts.iterator();
		while(itr.hasNext()) {
			String account = itr.next();
			if (account.indexOf(value) > -1) {
				return true;
			}
		}
		return false;
	}

	@Override
	public void userEntity(TransactionProductFile file, GTPUser customerUser) throws GTPException
	{
		String entity = file.getEntity().getValue();
		if ((entity == null) || (entity.length() == 0) || entity.equals("*") || StringUtils.isBlank(entity))
		{
			return;
		}
		/*
		 * for(Iterator<Entity> ite = entities.iterator();ite.hasNext();) { throw new
		 * GTPException(PRODUCT_VALIDATOR + customerUser.getUserName() +
		 * FROM_COMPANY + customerUser.getCompany_abbv_name() + ". unable to retrieve user ACL.",
		 * e); }
		 */
		try
		{
			List<Entity> entities = customerUser.getEntities(
					file.getProduct_code().getValue(),
						file.getSub_product_code().getValue());
			for (Entity tempEntity : entities)
			{
				if (entity.equals(tempEntity.getAbbv_name().getValue()))
				{
					if(LOG.isDebugEnabled())
					{
						LOG.debug("User Entity validated successfully for transaction: " + file.getRef_id() + ".");
					}
					return;
				}
			}
		}
		catch (Exception e)
		{
			throw new GTPException(PRODUCT_VALIDATOR
					+ customerUser.getUserName()
						+ FROM_COMPANY
						+ customerUser.getCompany_abbv_name()
						+ ". unable to retrieve user ACL.",
					e);
		}
		throw new GTPException(PRODUCT_VALIDATOR
				+ customerUser.getUserName()
					+ FROM_COMPANY
					+ customerUser.getCompany_abbv_name()
					+ " does not have access to entity: "
					+ entity
					+ IN_CONTEXT
					+ file.getRef_id().getValue()
					+ " ("
					+ file.getSub_product_code().getValue()
					+ ").");
	}

	@Override
	public void validateClaim(TransactionProductFile file) throws GTPBusinessValidationException 
	{
		// Check master is under claim
		String productCode = file.getProduct_code().getValue();
		MasterProductFile masterFile = null;
		try
		{
			masterFile = ProductFactory.newMasterProductFile(productCode);
			masterFile.retrieveFileFromExisting(file.getRef_id().getValue());
		}
		catch (GTPException e)
		{
			throw new GTPBusinessValidationException("Technical error while validating the file",
					NCTransactionProductFileValidatorService.TPF_ERROR_02, e);
		}
		// The claim should be presented first, then only accept or reject action can be taken on the
		// product.
		if (!DefaultResourceProvider.ANGULAR_HOMEPAGE && !BusinessCodes.N005_CLAIM_PRESENTATION.equals(masterFile.getProd_stat_code().getValue()))
		{
			throw new GTPBusinessValidationException(
					"The claim cannot be accepted or rejected before its been presented. Need to present the claim first.",
					productCode + "_ERROR_001");
		}
		// Validate the correct transaction status code
		if (BusinessCodes.N004_CONTROLLED.equals(file.getTnx_stat_code().getValue()))
		{
			throw new GTPBusinessValidationException(
					"Claim Acceptance or Rejection doesnot need approval from the bank. Incorrect transaction status code.",
					productCode + "_ERROR_002");
		}
		// Checking the combinations of status codes.
		String actionRequired = file.getActionRequired().getValue();
		String subTnxTypeCode = file.getSub_tnx_type_code().getValue();
		String productStatusCode = file.getProd_stat_code().getValue();
		boolean isValid = false;
		if (StringUtils.isNotEmpty(actionRequired))
		{
			if ((BusinessCodes.N003_CLAIM_ACK.equals(subTnxTypeCode)
					&& BusinessCodes.N005_CLAIM_ACCEPTED.equals(productStatusCode))
					|| (BusinessCodes.N003_CLAIM_NACK.equals(subTnxTypeCode)
							&& BusinessCodes.N005_CLAIM_REJECTED.equals(productStatusCode)))
			{
				isValid = true;
			}
			else if ((BusinessCodes.N005_CLAIM_PRESENTATION.equals(productStatusCode) 
					   && BusinessCodes.N003_CLAIM_ACK.equals(subTnxTypeCode))
					   || (BusinessCodes.N005_CLAIM_PRESENTATION.equals(productStatusCode) 
							   && BusinessCodes.N003_CLAIM_NACK.equals(subTnxTypeCode)))
					  
			{
				isValid = true;
			}
		}
		else if ((BusinessCodes.N003_SETTLEMENT_REQUEST.equals(subTnxTypeCode) || BusinessCodes.N003_CORRESPONDENCE.equals(subTnxTypeCode))
				&& BusinessCodes.N005_CLAIM_ACCEPTED.equals(productStatusCode))
		{
			isValid = true;
		}
		if (!isValid)
		{
			throw new GTPBusinessValidationException(
					"The file has a invalid combination of sub transaction type code, product status code and action required.",
					productCode + "_ERROR_003");
		}
	}
	
	@Override
	public void validateUserIsAttachedToBank(TransactionProductFile file, GTPUser user, String mainBank)
			throws GTPBusinessValidationException
	{
		CompanySet companyset = null;
		GTPCompany recBank = null;
		String productCode = file.getProduct_code().getValue();
		try
		{
			GTPCompany company = GTPSecurity.getCompany(user.getCompany());
			companyset = GTPSecurity.getRelations(company);
			recBank = GTPSecurity.getCompany(mainBank);
		}
		catch (GTPException e)
		{
			throw new GTPBusinessValidationException("Technical error while validating the file",
					NCTransactionProductFileValidatorService.TPF_ERROR_02, e);
		}
		if (!companyset.contains(recBank))
		{
			Object[] args = new Object[]
			{ file.getRef_id(), recBank.getAbbv_name() };
			throw new GTPBusinessValidationException("The user is not linked to the bank",
					productCode + "_ERROR_004", args);
		}
	}

	@Override
	public void userEntity(TransactionProductFile file, GTPUser customerUser, GTPRunData data)
			throws GTPException
	{

		if(customerUser.getTemp(RestAPIConstants.REST_API_CHANNEL_CONSTANT) != null && data == null) {
			data = new DefaultGTPRunData();
			data.setUser(customerUser);
		}
		String entity = file.getEntity().getValue();
		if ((entity == null) || (entity.length() == 0) || entity.equals("*") || StringUtils.isBlank(entity))
		{
			return;
		}
		/*
		 * for(Iterator<Entity> ite = entities.iterator();ite.hasNext();) { throw new
		 * GTPException(PRODUCT_VALIDATOR + customerUser.getUserName() +
		 * FROM_COMPANY + customerUser.getCompany_abbv_name() + ". unable to retrieve user ACL.",
		 * e); }
		 */
		try
		{
			List<Entity> entities = customerUser.getEntities(
					file.getProduct_code().getValue(),
						file.getSub_product_code().getValue(),
						data);
			for (Entity tempEntity : entities)
			{
				if (entity.equals(tempEntity.getAbbv_name().getValue()))
				{
					if(LOG.isDebugEnabled())
					{
						LOG.debug("User Entity validated successfully for transaction: " + file.getRef_id() + ".");
					}
					return;
				}
			}
		}
		catch (Exception e)
		{
			throw new GTPException(PRODUCT_VALIDATOR
					+ customerUser.getUserName()
						+ FROM_COMPANY
						+ customerUser.getCompany_abbv_name()
						+ ". unable to retrieve user ACL.",
					e);
		}
		throw new GTPException(PRODUCT_VALIDATOR
				+ customerUser.getUserName()
					+ FROM_COMPANY
					+ customerUser.getCompany_abbv_name()
					+ " does not have access to entity: "
					+ entity
					+ IN_CONTEXT
					+ file.getRef_id().getValue()
					+ " ("
					+ file.getSub_product_code().getValue()
					+ ").");	
	}
}
