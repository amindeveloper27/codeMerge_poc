package com.misys.portal.cib.product.validator;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.services.TurbineServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cash.product.ft.common.FundTransfer;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cash.product.ft.common.MasterFundTransferFile;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.currency.Currency;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.payee.CustomerPayee;
import com.misys.portal.common.payee.CustomerPayeeUtil;
import com.misys.portal.common.payee.MasterPayee;
import com.misys.portal.common.payee.MasterPayeeFile;
import com.misys.portal.common.payee.Payee;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.ft.util.FundTransferUtils;
import com.misys.portal.product.services.ProductInitializerService;
import com.misys.portal.product.util.ProductValidator;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.product.validator.FTValidatorService;
import com.misys.portal.product.validator.FTValidatorServiceImpl;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.systemfeatures.common.StaticAccount;

public class ClientFTValidatorServiceImpl extends FTValidatorServiceImpl {
	
	private static final Logger LOG = LoggerFactory.getLogger(ClientFTValidatorServiceImpl.class);
	
	private static final String VAL_MF_SUB_PRODUCT = "MF";
	
	public static final String FT_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID = "beneficiary_clearing_system_id";
	
	public static final String FT_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE = "intermediary_bank_swift_bic_code";
	
	public static final String FT_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID = "clearing_system_id";
	
	public static final String FT_OBJDATA_INTERMEDIARY_BANK_NAME = "intermediary_bank_name";
	
	public static final String FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1 = "intermediary_bank_address_line_1";
	
	public static final String FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2 = "intermediary_bank_address_line_2";
	
	public static final String FT_OBJDATA_INTERMEDIARY_BANK_DOM = "intermediary_bank_dom";
	
	public static final String FT_OBJDATA_INTERMEDIARY_BANK_COUNTRY = "intermediary_bank_country";
	
	public static final String FT_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK = "account_with_beneficiary_bank";

	public static final String PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID = "beneficiary_clearing_system_id";
	
	public static final String PAB_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE = "intermediary_bank_swift_bic_code";
	
	public static final String PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID = "clearing_system_id";
	
	public static final String PAB_OBJDATA_INTERMEDIARY_BANK_NAME = "intermediary_bank_name";
	
	public static final String PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1 = "intermediary_bank_address_line_1";
	
	public static final String PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2 = "intermediary_bank_address_line_2";
	
	public static final String PAB_OBJDATA_INTERMEDIARY_BANK_DOM = "intermediary_bank_dom";
	
	public static final String PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY = "intermediary_bank_country";
	
	public static final String PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK = "account_with_beneficiary_bank";
	
	private static final String PRE_APPROVED = "pre_approved";
	
	private static final String PRE_APPROVED_STATUS = "pre_approved_status";
	
	private static final String FIELD_RECURRING_PAYMENT_ENABLED = "recurring_payment_enabled";
	
	private static final String FIELD_RECURRING_START_DATE = "recurring_start_date";
	
	private static final String FIELD_RECURRING_END_DATE = "recurring_end_date";

	private static final String FIELD_RECURRING_ON = "recurring_on";
	
	private static final String RECURRING_FREQUENCY = "recurring_frequency";

	private static final String RECURRING_NUMBER_TRANSFERS = "recurring_number_transfers";
	
	public static final String VALIDATION_MODE = "1";
	
	private static final String BUSINESS_VALIDATION_EXCEPTION_CANCELATION_REQUEST_ON_CANCELED_TRANSACTION = "BUSINESS_ERROR_CANCELATION_REQUEST_ON_CANCELED_TRANSACTION";

	private static final String BUSINESS_VALIDATION_EXCEPTION_RECURRING_INPROGRESS_NO_TERMINATION = "BUSINESS_ERROR_RECURRING_INPROGRESS_NO_TERMINATION";

	private static final String BUSINESS_VALIDATION_EXCEPTION_POSTDATED_INPROGRESS_NO_CANCELATION = "BUSINESS_ERROR_POSTDATED_INPROGRESS_NO_CANCELATION";
	
	private static final String BUSINESS_VALIDATION_EXCEPTION_DUPLICATE_CANCEL_POSTDATED_REQUEST = "BUSINESS_ERROR_DUPLICATE_CANCEL_POST_DATED_REQUEST";

	private static final String BUSINESS_VALIDATION_EXCEPTION_DUPLICATE_TERMINATE_RECURRING_PAYMENT_REQUEST = "BUSINESS_ERROR_DUPLICATE_TERMINATE_RECURRING_PAYMENT_REQUEST";
	
	private static final String BUSINESS_VALIDATION_EXCEPTION_TERMINATION_REQUEST_ON_TERMINATED_TRANSACTION = "BUSINESS_ERROR_TERMINATION_REQUEST_ON_TERMINATED_TRANSACTION";
	
	private static final String TPF_ERROR_01 = "TPF_ERROR_01";

	private static final List<String> PABCurrencyValidationExcludedProducts = Arrays
			.asList(new String[] { BusinessCodes.N047_INTERNAL_TRANSFER, BusinessCodes.N047_THIRD_PARTY_TRANSFER, 
									BusinessCodes.N047_DOMESTIC_TRANSFER, BusinessCodes.N047_HK_RTGS, 
									BusinessCodes.N047_MT103, BusinessCodes.N047_MT101});
	
	/**
	 * Technical error while processing the product file
	 */
	private static final String TPF_ERROR_02 = "TPF_ERROR_02";

	/**
	 * Number of attachments is greater than the allowed limit.
	 */
	private static final String TPF_ERROR_03 = "TPF_ERROR_03";
	
	public static final String EXTERNAL_ACCOUNT = "05";
		
	static final String[] subProductList = new String[] { BusinessCodes.N047_DOMESTIC_TRANSFER,BusinessCodes.N047_THIRD_PARTY_TRANSFER, BusinessCodes.N047_MT103,BusinessCodes.N047_MT101,BusinessCodes.N047_FI103,
			BusinessCodes.N047_PICO,BusinessCodes.N047_PIDD, BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER, BusinessCodes.N047_DDA};

	/**
	 * Empty Implementation provided. The client which extend this class and override this method will
	 * provide the implementation logic.
	 */
	public void validate(TransactionProductFile file) throws GTPBusinessValidationException
	{
		
	}

	public void validate(TransactionProductFile file, GTPUser customerUser) throws GTPException
	{

	}

	/**
	 * Empty Implementation provided. The client which extend this class and override this method will
	 * provide the implementation logic.
	 */
	public void validateContext(TransactionProductFile file, Map<String, Object> context)
			throws GTPBusinessValidationException
	{
		if (file instanceof FundTransferFile)
		{
			FundTransferFile theFile = (FundTransferFile) file;
			GTPUser gtpUser = (GTPUser) context.get(TechnicalResourceProvider.USER);
			validateProduct(theFile, gtpUser);
			validateCommon(theFile, gtpUser);
		}
	}
	
	/**
	 * This method is to validate common fields .This method Validates the recurring payment details and
	 * Post Dated Transaction.For Recurring transactions it checks if Start Date is valid or not,If it is
	 * in the valid range or not .It also validates number of transactions allowed.For Post Dated it
	 * checks if transaction can be cancelled or not.
	 * <li>
	 * {@link FTValidatorServiceImpl#checkCancelPostDatedOrRecurringRequestDuplicate(FundTransferFile, GTPUser)}
	 * </li>
	 * <li>{@link FTValidatorServiceImpl#checkRecurringPaymentDetails(FundTransferFile, GTPUser)}</li>
	 *
	 * @param file Fund Transfer File
	 * @param customerUser
	 * @throws GTPException Thrown if </br>
	 *             Start date is missing </br>
	 *             Recurring Date is Not in the specified range </br>
	 *             No of Transactions Exceeded</br>
	 *             If Cancellation is not allowed for the Post Dated Transaction
	 */
	public void validateCommon(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		if (!file.getSub_product_code().getStringValue().equalsIgnoreCase(VAL_MF_SUB_PRODUCT))
		{
		checkRecurringPaymentDetails(file, customerUser);
		checkCancelPostDatedOrRecurringRequestDuplicate(file);
		validateCurrency(file);
		}
	}
	
	/**
	 * Validates all the Recurring Payment details
	 * <li>{@link FTValidatorServiceImpl#validateNumberOfTransfer(FundTransferFile)}</li>
	 * <li>{@link GTPSecurity#isCustomer(org.apache.turbine.om.security.User)}</li>
	 *
	 * @param fundTransferFile
	 * @param customerUser
	 */
	public void checkRecurringPaymentDetails(FundTransferFile fundTransferFile, GTPUser customerUser)
			throws GTPBusinessValidationException
	{

		if (!GTPSecurity.isCustomer(customerUser))
		{
			return;
		}

		FundTransfer ft = fundTransferFile.getFundTransfer();
		// If the transaction contains Recurring Payment details
		StringField isRecurringPaymentEnabledField = (StringField) ft.getObjectData()
				.getField(FIELD_RECURRING_PAYMENT_ENABLED);
		// it is not required to validate the startdate during cancelling recurring payment
		if (!BusinessCodes.N002_CANCEL.equals(ft.getTnx_type_code().getValue())
				&& (isRecurringPaymentEnabledField != null)
					&& (isRecurringPaymentEnabledField.getValue() != null)
					&& BusinessCodes.N034_YES.equals(isRecurringPaymentEnabledField.getValue()))
		{
			//Validate recurring payment Enabled.
			List<ParameterData> recurringPaymentSet = null;
			try
			{
				recurringPaymentSet = FundTransferUtils.getRecurringPayment(fundTransferFile.getProduct_code().getValue(), fundTransferFile.getSub_product_code().getValue(), fundTransferFile.getMain_bank_abbv_name()
						.getValue());
				if (recurringPaymentSet.isEmpty()) {
					throw new GTPBusinessValidationException("FT Validator, Recurring Payment not enabled ",
							ErrorCodes.FT_ERROR_037);
				}
				for(ParameterData paramData : recurringPaymentSet)
				{
					if(!BusinessCodes.N034_YES.equals(paramData.getData(ParameterData.PARAMETER_DATA_1)))
					{
						throw new GTPBusinessValidationException(
								"FT Validator, Recurring Payment not enabled ",
								ErrorCodes.FT_ERROR_037);
					}
				}
			}
			catch (GTPBusinessValidationException businessValidationException)
			{
				throw businessValidationException;
			}
			catch (GTPException e)
			{
				throw new GTPBusinessValidationException(
						"Technical Error encountered while retriving recurring payment setup :: " + e.getMessage(),
						ErrorCodes.FT_ERROR_099, e);
			}
			// Step1: Validate Recurring Start Date Field
			DateField recurringStartDateField = (DateField) ft.getObjectData()
					.getField(FIELD_RECURRING_START_DATE);
			if ((recurringStartDateField == null) || (recurringStartDateField.getValue() == null))
			{
				throw new GTPBusinessValidationException(
						"FT Validator, Recurring Payment, [Validate Start Date]: Missing Start Date",
						ErrorCodes.FT_ERROR_032);
			}
			else
			{
				// Validate Recurring Start Date with current server date having minimum and maximum
				// offset
				// P658
				Calendar recurringStartDate = Calendar.getInstance();
				recurringStartDate.setTime(recurringStartDateField.getValue());
				Utils.resetTimeToZero(recurringStartDate);

				Calendar recurringMinStartDateCalendar = Calendar.getInstance();
				Calendar recurringMaxStartDateCalendar = Calendar.getInstance();

				// Start date should be validated against Current server date instead of Application date
				// because application date can be back dated.
				Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());

				recurringMinStartDateCalendar.setTime(currentTimestamp);
				Utils.resetTimeToZero(recurringMinStartDateCalendar);

				recurringMaxStartDateCalendar.setTime(currentTimestamp);
				Utils.resetTimeToZero(recurringMaxStartDateCalendar);

				int minimumOffset = 0;
				int maximumOffset = 0;
				// Retrieve and iterate the min and max offset configuration if exists by product
				List<ParameterData> recurringOffsetList = null;
				try
				{
					recurringOffsetList = FundTransferUtils.getRecurringOffsetDetails(fundTransferFile.getMain_bank_abbv_name()
							.getValue());
				}
				catch (GTPException e)
				{
					throw new GTPBusinessValidationException("Technical Error encountered", null, e);
				}
				for (ParameterData parameterData : recurringOffsetList)
				{
					String subProdTypeOffset = parameterData.getKeys().getKey(ParameterKey.PARAMETER_KEY_3);
					// If configuration exists for the sub product
					if (subProdTypeOffset.equals(fundTransferFile.getSub_product_code().getValue()))
					{
						minimumOffset = Integer.valueOf(parameterData.getData(ParameterData.PARAMETER_DATA_1));
						maximumOffset = Integer.valueOf(parameterData.getData(ParameterData.PARAMETER_DATA_2));
						if (minimumOffset != 0)
						{
							recurringMinStartDateCalendar.add(Calendar.DATE, minimumOffset);
						}
						if (maximumOffset != 0)
						{
							recurringMaxStartDateCalendar.add(Calendar.DATE, maximumOffset);
						}
						// If the recurring start date is before to minimum offset date or after maximum
						// offset then throw error
						if (recurringStartDate.before(recurringMinStartDateCalendar)
								|| recurringStartDate.after(recurringMaxStartDateCalendar))
						{
							throw new GTPBusinessValidationException(
									"FT Validator, Recurring Payment, [Validate Start Date]: The Start Date should be between "
											+ recurringMinStartDateCalendar.getTime()
												+ " and "
												+ recurringMaxStartDateCalendar.getTime(),
									ErrorCodes.FT_ERROR_033,
									new Object[]
									{ recurringMinStartDateCalendar.getTime(),
											recurringMaxStartDateCalendar.getTime() });
						}

					}
				}
				// Recur on: Last day of month option should be selected if date selected as 31st
				StringField sfield = (StringField) ft.getObjectData().getField(FIELD_RECURRING_ON);
				String recurringFrequency = ft.getObjectData().getField(RECURRING_FREQUENCY) != null
						? ft.getObjectData().getField(RECURRING_FREQUENCY).getStringValue()
						: null;
				String lastDay = null;
				Calendar calendar = Calendar.getInstance();
				int lastDate = calendar.getActualMaximum(Calendar.DATE);
				
				// validate only for monthly and quarterly
				if ((sfield != null)
						&& (recurringFrequency != null)
							&& (BusinessCodes.N416_MONTHLY.equalsIgnoreCase(recurringFrequency)
									|| BusinessCodes.N416_QUARTERLY
											.equalsIgnoreCase(recurringFrequency)))
				{
					lastDay = sfield.getStringValue();
					// 01 - Exact day and 02 - Last day of month
					if(!(lastDay.equals("01")) && (lastDate == 31 && !"02".equals(lastDay)) ||
							(lastDate == 30 && !"02".equals(lastDay))||
							(lastDate == 28 && !"02".equals(lastDay))||
							(lastDate == 29 && !"02".equals(lastDay)))
					{
						throw new GTPBusinessValidationException(
								"FT Validator, Recurring Payment, [Validate Recur on]: The Last	Day of Month option should be selected on 31st",
								ErrorCodes.FT_ERROR_034);
					}
				}
			}
			if (!validateNumberOfTransfer(fundTransferFile))
			{
				throw new GTPBusinessValidationException(
						"FT Validator, Recurring Payment, [Validate Recur on]:  No of Transfer's Limit is exceeded or invalid",
						ErrorCodes.FT_ERROR_035);
			}
		} else if (!BusinessCodes.N002_CANCEL.equals(ft.getTnx_type_code().getValue())
				&& (isRecurringPaymentEnabledField == null || isRecurringPaymentEnabledField.getValue() != null
						|| !BusinessCodes.N034_YES.equals(isRecurringPaymentEnabledField.getValue()))) {
			ft.getObjectData().removeField(RECURRING_FREQUENCY);
			ft.getObjectData().removeField(FIELD_RECURRING_START_DATE);
			ft.getObjectData().removeField(RECURRING_NUMBER_TRANSFERS);
			ft.getObjectData().removeField(FIELD_RECURRING_END_DATE);
			ft.getObjectData().removeField(FIELD_RECURRING_ON);
		}
	}
	
	/**
	 * This method is to validate Product.This method validates the Beneficiary for the Fund
	 * Transfer.Also it checks if Debit Account is valid or not.
	 * <li>{@link FTValidatorServiceImpl#beneficiary(FundTransferFile, GTPUser)}</li>
	 *
	 * @param file FundTransferFile to be validated
	 * @param customerUser
	 * @throws GTPException When Debit Account is null
	 */
	public void validateProduct(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		ProductInitializerService productService = (ProductInitializerService) TurbineServices.getInstance()
				.getService(ProductInitializerService.SERVICE_NAME);
		if (productService.isUserAccountCheckRequired(
				file.getProduct_code().getStringValue(),
					file.getSub_product_code().getStringValue()))
		{
			String strSubProduct = file.getSub_product_code().getStringValue();
			if (!VAL_MF_SUB_PRODUCT.equalsIgnoreCase(file.getSub_product_code().getStringValue())){
			validateBeneficiary(file, customerUser);
			}
		}
		

	}
	/**
	 * 
	 * @param file
	 * @param customerUser
	 * @throws GTPBusinessValidationException
	 */
	
	private void validatePayBenfDetailRequiredFiled(FundTransferFile file, GTPUser customerUser) throws GTPBusinessValidationException {
		
		String language = customerUser.getLanguage();
		
		if (file.getFundTransfer().getObjectData().getField("payment_details_to_beneficiary").getValue()==null) {
			
			
			throw new GTPBusinessValidationException(Localization.getGTPString(language, "FT_MT03_ERROR_01"), "FT_MT03_ERROR_01");	
		}
		
	}

	/**
	 * Check Pre approved beneficiary exists. Check user has access to pre approved beneficiary for this
	 * debit account.
	 * <li>{@link FTValidatorServiceImpl#bill(FundTransferFile, GTPUser, Account)}</li>
	 * <li>{@link FTValidatorServiceImpl#bills(FundTransferFile, GTPUser, Account)}</li>
	 * <li>{@link FTValidatorServiceImpl#validateCashierOrder(FundTransferFile, GTPUser, Account)}</li>
	 * <li>{@link FTValidatorServiceImpl#vpab(FundTransferFile, GTPUser, Account, String)}</li>
	 * <li>{@link FTValidatorServiceImpl#dda(FundTransferFile, GTPUser, Account)}</li>
	 * <li>{@link FTValidatorServiceImpl#demanddraft(FundTransferFile, GTPUser, Account)}</li>
	 *
	 * @param file Fund Transfer File
	 * @param customerUser
	 * @throws GTPException Thrown if Debit Account is null or Beneficiary is not a PAB
	 */
	public void validateBeneficiary(FundTransferFile file, GTPUser customerUser)
			throws GTPBusinessValidationException
	{
		if (!isCustOrCounterPartyUser(customerUser))
		{
			return;
		}
		Account debitAccount = null, creditAccount = null;
		boolean isPAB = false;
		UserAccountSet userAccounts = customerUser.getAccounts();
		String entity = file.getEntity().getValue();
		
		Entity userEntity=null;
		if(null!=entity)
		{
			userEntity = customerUser.getEntity(entity);
		}
		
		for (Iterator<Account> ite = userAccounts.getAccounts().values().iterator(); ite.hasNext()
				&& (debitAccount == null);)
		{
			Account account = ite.next();
			if ((file.getAccount().getValue().equals(account.getAccount_no().getValue())) 
					&& (null != file.getFundTransfer().getApplicant_act_name().getValue()
						&& file.getFundTransfer().getApplicant_act_name().getValue().equals(account.getAcct_name().getValue())))
			{
				debitAccount = account;
			}

		}
		if (debitAccount == null)
		{
			StringBuilder logMsg = new StringBuilder("Product Validator, bill, debit account: ").append(
					Obfuscation.obfuscate(file.getAccount().getValue()))
					.append(" does not exist: ")
					.append(Obfuscation.obfuscate(file.getAccount().getValue()))
					.append(" in the context of product: ")
					.append(file.getRef_id().getValue())
					.append(" (")
					.append(file.getCompany_id().getValue())
					.append(").");
			throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_002,
					new Object[]
			{ Obfuscation.obfuscate(file.getAccount().getValue()), file.getRef_id().getValue() });
		}

		List<String> pab = userAccounts.getAccountProperties(
				debitAccount.getAccount_id().getValue(),
					userEntity == null ? null : userEntity.getEntity_id().getValue(),
					UserAccountSet.PAB);

		boolean pre_approved_status_account = false;
		if (null != pab && (!pab.isEmpty()) && BusinessCodes.N034_YES.equals(pab.get(0)))
		{
			pre_approved_status_account = true;
		}

		// Validating the Credit Account in the case of Internal transfer
		String fileSubProductType = file.getSub_product_code().getValue();
		if (fileSubProductType.equals(BusinessCodes.N047_INTERNAL_TRANSFER))
		{
			Counterparty counterParty = (file.getListOfCounterparties().get(0));
			if ((counterParty != null) && (counterParty.getCounterparty_act_no() != null))
			{
				for (Iterator<Account> ite = userAccounts.getAccounts().values().iterator(); ite.hasNext()
						&& (creditAccount == null);)
				{
					Account account = ite.next();
					if (counterParty.getCounterparty_act_no()
							.getValue()
							.equals(account.getAccount_no().getValue())
							&& counterParty.getCounterparty_cur_code()
									.getValue()
									.equals(account.getCur_code().getValue()))
					{
						creditAccount = account;
					}
				}
				if (creditAccount == null)
				{
					StringBuilder logMsg = new StringBuilder("Product Validator, bill, credit account: ").append(
							Obfuscation.obfuscate(counterParty.getCounterparty_act_no().getValue()))
							.append(" does not exist: ")
							.append(
									Obfuscation.obfuscate(counterParty.getCounterparty_act_no()
											.getValue()))
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(" (")
							.append(file.getCompany_id().getValue())
							.append(").");
					throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_003,
							new Object[]
							{ Obfuscation.obfuscate(counterParty.getCounterparty_act_no().getValue()),
									file.getRef_id().getValue() });
				}
			}
		}

		// Case of PAB
		String pre_approved = (StringField) file.getProduct().getObjectData().getField(PRE_APPROVED) == null ? null
				: ((StringField) file.getProduct().getObjectData().getField(PRE_APPROVED)).getStringValue();
		String pre_approved_status = (StringField) file.getProduct()
				.getObjectData()
				.getField(PRE_APPROVED_STATUS) == null ? null : ((StringField) file.getProduct()
				.getObjectData()
				.getField(PRE_APPROVED_STATUS)).getStringValue();
		
		
		FundTransfer fundTransfer = (FundTransfer) file.getProduct();
		
		// validating PAB
		isPAB = Utils.isPAB(customerUser.getIdAsString(), debitAccount.getAccount_id().getStringValue(), userEntity);
		LOG.info("validating, either pre_approved or pre_approved_status is null or empty...");
		if((!fileSubProductType.equals(BusinessCodes.N047_INTERNAL_TRANSFER)
				&& !fileSubProductType.equals(BusinessCodes.N047_BILLP)
				&& !fileSubProductType.equals(BusinessCodes.N047_BILLS)
				&& !fileSubProductType.equals(BusinessCodes.N047_FI202)
				//Add new sub product type to skip
				&& !fileSubProductType.equals("CRD")
				&& !fileSubProductType.equals("MF")
				)
			&& ((!DefaultResourceProvider.NON_PAB_ALLOWED || isPAB) && (StringUtils.isEmpty(pre_approved) && StringUtils.isEmpty(pre_approved_status))))
		{
			LOG.error("either pre_approved or pre_approved_status is null or empty");
			throw new GTPBusinessValidationException("Product Validator, pre approved beneficiariy has been modified", ErrorCodes.FT_ERROR_013);
		}
		if((null != pre_approved_status) && 
						(pre_approved_status.equals(BusinessCodes.N034_NO) && isPAB))
		{
			throw new GTPBusinessValidationException("Product Validator, pre approved beneficiariy has been modified", ErrorCodes.FT_ERROR_013);
			
		}
		
		if ((pre_approved_status != null)
				&& BusinessCodes.N034_YES.equals(pre_approved_status)
					&& (pre_approved != null)
					&& (pre_approved.length() != 0))
		{
			validatePab(file, customerUser, debitAccount, pre_approved);

			if (!BusinessCodes.N047_INTERNAL_TRANSFER.equals(fileSubProductType)) {
				validateBeneficiaryEntity(file);
			}
		}
		else
		{
			// here the beneficiary is non pab and debit account is pab
			// identify for  what all sub products the beneficiary is applicable
			if (pre_approved_status_account)
			{
				String pbProductType = fundTransfer.getFt_type().getValue();

				boolean validProductCodeForBeneficiery = ((fileSubProductType.equals(BusinessCodes.N047_PICO) || fileSubProductType.equals(BusinessCodes.N047_PIDD)) && pbProductType.equals(BusinessCodes.N117_DD))
						|| (fileSubProductType.equals(pbProductType));
				if (validProductCodeForBeneficiery)
				{
					StringBuilder logMsg = new StringBuilder("Pab validator: The account ").append(
							debitAccount)
							.append(" is a pre-approved account but the beneficiary")
							.append(pre_approved)
							.append(" is not a pre-approved beneficiary. ");
					throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_004,
							new Object[]
							{ debitAccount, pre_approved });
				}
			}
		}

		// Case of Bill Payment
		if (BusinessCodes.N047_BILLP.equals(file.getSub_product_code().getValue()))
		{
			validateBillPayment(file, customerUser, debitAccount);
		}
		// Case of Bill Service
		else if (BusinessCodes.N047_BILLS.equals(file.getSub_product_code().getValue()))
		{
			validateBillService(file, debitAccount);
		}

		// Case of Direct Debit Authorization
		else if (BusinessCodes.N047_DDA.equals(file.getSub_product_code().getValue()))
		{
			validateDDA(file, customerUser, debitAccount);
		}

		// Case of Cash Order
		if (BusinessCodes.N047_PICO.equals(file.getSub_product_code().getValue()))
		{
			validateCashierOrder(file, customerUser, debitAccount);
		}

		// Case of Demand Draft
		if (BusinessCodes.N047_PIDD.equals(file.getSub_product_code().getValue()))
		{
			// demanddraft(file, customerUser, debitAccount);
		}

		LOG.debug("Beneficiary validated successfully for transaction: " + file.getRef_id() + ".");
		return;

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
	 * This method is to validate PAB
	 * <li>{@link FTValidatorServiceImpl#comparePAB(FundTransferFile, StaticAccount)}</li>
	 *
	 * @param file
	 * @param customerUser
	 * @param debitAccount
	 * @param pre_approved
	 * @throws GTPException
	 */
	public void validatePab(FundTransferFile file, GTPUser customerUser, Account debitAccount,
			String pre_approved) throws GTPBusinessValidationException
	{
		StaticAccount pab = new StaticAccount();
		// retrieve master beneficiary details
		BulkReferencesSet referencesSet = new BulkReferencesSet();
		referencesSet.add(new BulkReference("account_id", pre_approved));
		try
		{
			pab.retrieveFromDB(referencesSet);
		}
		catch (GTPException e)
		{
			throw new GTPBusinessValidationException("Technical Error encountered :: " + e.getMessage(),
					ErrorCodes.FT_ERROR_099, e);
		}
		if (!pab.isValid())
		{
			StringBuilder logMsg = new StringBuilder("FT Validator, pre approved beneficiary: ").append(
					pre_approved)
					.append(" does not exist in the context of product: ")
					.append(file.getRef_id().getValue())
					.append(".");
			throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_010,
					new Object[]
			{ pre_approved, file.getRef_id().getValue() });
		}

		// The pre approved beneficiary should be defined for the FT sub product code
		String pbProductType = pab.getProduct_type().getValue();
		String fileSubProductType = file.getSub_product_code().getValue();
		boolean validProductCode = ((fileSubProductType.equals(BusinessCodes.N047_PICO) || fileSubProductType.equals(BusinessCodes.N047_PIDD)) && pbProductType.equals(BusinessCodes.N117_DD))
				|| (fileSubProductType.equals(pbProductType));
		if (!validProductCode)
		{
			StringBuilder logMsg = new StringBuilder("FT Validator, pre approved beneficiary: ").append(
					pab.getAccount_no().getValue())
					.append(" is not defined for product: ")
					.append(file.getSub_product_code().getValue())
					.append(" in the context of product: ")
					.append(file.getRef_id().getValue())
					.append(".");
			throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_011,
					new Object[]
			{ pab.getAccount_no().getValue(), file.getSub_product_code().getValue(), file.getRef_id().getValue() });

		}

		if (pab.getCompany_id().getValue() != customerUser.getCompanyId())
		{
			StringBuilder logMsg = new StringBuilder("FT Validator, pre approved beneficiary: ").append(
					pre_approved)
					.append(" does not exist in the context of company : ")
					.append(file.getCompany_name().getValue())
					.append(".");
			throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_012,
					new Object[]
			{ pre_approved, file.getCompany_name().getValue() });
		}

		// FT details must match pre-approved beneficiary details including empty values
		// This validation is not required for Recurring Termination and Cancel Posted transactions.
		if (!BusinessCodes.N002_CANCEL.equals(file.getTnx_type_code().getValue()))
		{
			comparePAB(file, pab);
		}

		// Pre-approved beneficiary should not have been updated
		// Retrieve the stored PAB modification date time from the transaction file
		DateField pre_approved_dttm = ((DateField) file.getProduct()
				.getObjectData()
				.getField("pre_approved_dttm"));
		DateField pabLastModifiedDate = pab.getModified_dttm();

		// check if beneficiary details have been changed, compare dates.
		if (StringUtils.isNotEmpty(pre_approved)
				&& !FundTransferUtils.dateEqual(pre_approved_dttm, pabLastModifiedDate))
		{
			StringBuilder logMsg = new StringBuilder(
					"Product Validator, pre approved beneficiariy has been updated: ").append(
					pab.getAccount_id())
					.append(", pab date: ")
					.append(pabLastModifiedDate)
					.append(", Ft date: ")
					.append(pre_approved_dttm)
					.append(" in the context of product: ")
					.append(file.getRef_id().getValue())
					.append(" (")
					.append(file.getSub_product_code().getValue())
					.append("/")
					.append(debitAccount.getAccount_no().getValue())
					.append(").");
			throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_013);
		}
	}
	
	/**
	 * This method is to validate PAB details
	 *
	 * @param file
	 * @param pab
	 * @throws GTPException
	 */
	public void comparePAB(FundTransferFile file, StaticAccount pab)
			throws GTPBusinessValidationException
	{
		for (Iterator<Counterparty> ite = file.getListOfCounterparties().iterator(); ite.hasNext();)
		{
			Counterparty counterparty = ite.next();
			StringBuilder logMsg = null;

			if ((pab.getAccount_no().getValue() != null)
					&& !pab.getAccount_no()
							.getValue()
							.equals(counterparty.getCounterparty_act_no().getValue()))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, account: ").append(
						pab.getAccount_no().getValue())
						.append(" does not match transfer account:")
						.append(Obfuscation.obfuscate(file.getProduct().getAccount().getValue()))
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_014,
						new Object[]
				{ pab.getAccount_no().getValue(),
						Obfuscation.obfuscate(file.getProduct().getAccount().getValue()),
						file.getRef_id().getValue() });
			}

			if (((pab.getAddress_line_1().getValue() == null) && (counterparty.getCounterparty_address_line_1()
					.getValue() != null))
					|| ((pab.getAddress_line_1().getValue() != null) && !pab.getAddress_line_1()
							.getValue()
							.equals(counterparty.getCounterparty_address_line_1().getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, address line 1: ").append(
						pab.getAddress_line_1().getValue())
						.append(" does not match beneficiary address line 1:")
						.append(counterparty.getCounterparty_address_line_1().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_015,
						new Object[]
				{ pab.getAddress_line_1().getValue(),
						counterparty.getCounterparty_address_line_1().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getAddress_line_2().getValue() == null) && (counterparty.getCounterparty_address_line_2()
					.getValue() != null))
					|| ((pab.getAddress_line_2().getValue() != null) && !pab.getAddress_line_2()
							.getValue()
							.equals(counterparty.getCounterparty_address_line_2().getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, address line 2: ").append(
						pab.getAddress_line_2().getValue())
						.append(" does not match beneficiary address line 2:")
						.append(counterparty.getCounterparty_address_line_2().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_016,
						new Object[]
				{ pab.getAddress_line_2().getValue(),
						counterparty.getCounterparty_address_line_2().getValue(),
						file.getRef_id().getValue() });
			}
			if (!PABCurrencyValidationExcludedProducts.contains(file.getSub_product_code().getValue())
					&& (pab.getCur_code().getValue() != null)
					&& !pab.getCur_code()
							.getValue()
							.equals(counterparty.getCounterparty_cur_code().getValue()))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, currency : ").append(
						pab.getCur_code().getValue())
						.append(" does not match transfer account currency : ")
						.append(counterparty.getCounterparty_cur_code().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_017,
						new Object[]
				{ pab.getCur_code().getValue(), counterparty.getCounterparty_cur_code().getValue(),
						file.getRef_id().getValue() });
			}
			
			/*if(pab.getAddress_line_3().getValue().equals(file.getFundTransfer().getApplicant_address_line_3().getValue()))
			{
				throw new GTPException("FT Validator, pre approved beneficiary, address line 2: "
						+ pab.getAddress_line_2().getValue()
							+ " does not match address line 2:"
							+ file.getFundTransfer().getApplicant_address_line_2().getValue()
							+ " in the context of product: "
							+ file.getRef_id().getValue()
							+ ".");
			}
			if (((pab.getCountry().getValue() == null) && (counterparty.getCpty_bank_country()
					.getValue() != null))
					|| ((pab.getCountry().getValue() != null) && !pab.getCountry()
							.getValue()
							.equals(counterparty.getCpty_bank_country().getValue())))
			{
				throw new GTPException("FT Validator, pre approved beneficiary, country: "
						+ pab.getCountry().getValue()
							+ " does not match beneficiary country:"
							+ counterparty.getCpty_bank_country().getValue()
							+ " in the context of product: "
							+ file.getRef_id().getValue()
							+ ".");
			}
			*/
			if (((pab.getDom().getValue() == null) && (counterparty.getCounterparty_dom().getValue() != null))
					|| ((pab.getDom().getValue() != null) && !pab.getDom()
							.getValue()
							.equals(counterparty.getCounterparty_dom().getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, dom: ").append(
						pab.getDom().getValue())
						.append(" does not match beneficiary dom:")
						.append(file.getFundTransfer().getApplicant_dom().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_018,
						new Object[]
				{ pab.getDom().getValue(), file.getFundTransfer().getApplicant_dom().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBank_address_line_1().getValue() == null) && (counterparty.getCpty_bank_address_line_1()
					.getValue() != null))
					|| ((pab.getBank_address_line_1().getValue() != null) && !pab.getBank_address_line_1()
							.getValue()
							.equals(counterparty.getCpty_bank_address_line_1().getValue())))
			{
				logMsg = new StringBuilder(
						"FT Validator, pre approved beneficiary, bank address line 1: ").append(
						pab.getBank_address_line_1().getValue())
						.append(" does not match beneficiary bank address line 1:")
						.append(counterparty.getCpty_branch_address_line_1().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_019,
						new Object[]
				{ pab.getBank_address_line_1().getValue(),
						counterparty.getCpty_branch_address_line_1().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBank_address_line_2().getValue() == null) && (counterparty.getCpty_bank_address_line_2()
					.getValue() != null))
					|| ((pab.getBank_address_line_2().getValue() != null) && !pab.getBank_address_line_2()
							.getValue()
							.equals(counterparty.getCpty_bank_address_line_2().getValue())))
			{
				logMsg = new StringBuilder(
						"FT Validator, pre approved beneficiary, bank address line 2: ").append(
						pab.getBank_address_line_2().getValue())
						.append(" does not match beneficiary bank address line 2:")
						.append(counterparty.getCpty_branch_address_line_2().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_020,
						new Object[]
				{ pab.getBank_address_line_2().getValue(),
						counterparty.getCpty_branch_address_line_2().getValue(),
						file.getRef_id().getValue() });
			}

			// test for MEPS
			if (((pab.getBank_code().getValue() == null) && (counterparty.getCpty_bank_code()
					.getValue() != null))
					|| ((pab.getBank_code().getValue() != null) && !pab.getBank_code()
							.getValue()
							.equals(counterparty.getCpty_bank_code()
									.getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, bank code: ").append(
						pab.getBank_code().getValue())
						.append(" does not match beneficiary bank code:")
						.append(counterparty.getCpty_bank_code().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_021,
						new Object[]
				{ pab.getBank_code().getValue(),
						counterparty.getCpty_bank_code().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBrch_code().getValue() == null) && (counterparty.getCpty_branch_code()
					.getValue() != null))
					|| ((pab.getBrch_code().getValue() != null) && !pab.getBrch_code()
							.getValue()
							.equals(counterparty.getCpty_branch_code()
									.getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, branch code: ").append(
						pab.getBrch_code().getValue())
						.append(" does not match beneficiary branch code:")
						.append(counterparty.getCpty_branch_code().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_021,
						new Object[]
				{ pab.getBrch_code().getValue(),
						counterparty.getCpty_branch_code().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBank_iso_code().getValue() == null) && (counterparty.getCpty_bank_swift_bic_code()
					.getValue() != null))
					|| ((pab.getBank_iso_code().getValue() != null) && !pab.getBank_iso_code()
							.getValue()
							.equals(counterparty.getCpty_bank_swift_bic_code().getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, bank iso code: ").append(
						pab.getBank_iso_code().getValue())
						.append(" does not match beneficiary bank iso code:")
						.append(counterparty.getCpty_bank_swift_bic_code().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_021,
						new Object[]
				{ pab.getBank_iso_code().getValue(),
						counterparty.getCpty_bank_swift_bic_code().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBank_name().getValue() == null) && (counterparty.getCpty_bank_name().getValue() != null))
					|| ((pab.getBank_name().getValue() != null) && !pab.getBank_name()
							.getValue()
							.equals(counterparty.getCpty_bank_name().getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, bank name: ").append(
						pab.getBank_name().getValue())
						.append(" does not match beneficiary bank name:")
						.append(counterparty.getCpty_bank_name().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_022,
						new Object[]
				{ pab.getBank_name().getValue(), counterparty.getCpty_bank_name().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBranch_address_line_1().getValue() == null) && (counterparty.getCpty_branch_address_line_1()
					.getValue() != null))
					|| ((pab.getBranch_address_line_1().getValue() != null) && !pab.getBranch_address_line_1()
							.getValue()
							.equals(counterparty.getCpty_branch_address_line_1().getValue())))
			{
				logMsg = new StringBuilder(
						"FT Validator, pre approved beneficiary, branch address line 1: ").append(
						pab.getBranch_address_line_1().getValue())
						.append(" does not match beneficiary branch address line 1:")
						.append(counterparty.getCpty_branch_address_line_1().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_023,
						new Object[]
				{ pab.getBranch_address_line_1().getValue(),
						counterparty.getCpty_branch_address_line_1().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBranch_address_line_2().getValue() == null) && (counterparty.getCpty_branch_address_line_2()
					.getValue() != null))
					|| ((pab.getBranch_address_line_2().getValue() != null) && !pab.getBranch_address_line_2()
							.getValue()
							.equals(counterparty.getCpty_branch_address_line_2().getValue())))
			{
				logMsg = new StringBuilder(
						"FT Validator, pre approved beneficiary, branch address line 2: ").append(
						pab.getBranch_address_line_2().getValue())
						.append(" does not match beneficiary branch address line 2:")
						.append(counterparty.getCpty_branch_address_line_2().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_024,
						new Object[]
				{ pab.getBranch_address_line_2().getValue(),
						counterparty.getCpty_branch_address_line_2().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBranch_dom().getValue() == null) && (counterparty.getCpty_branch_dom()
					.getValue() != null))
					|| ((pab.getBranch_dom().getValue() != null) && !pab.getBranch_dom()
							.getValue()
							.equals(counterparty.getCpty_branch_dom().getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, branch dom: ").append(
						pab.getBranch_dom().getValue())
						.append(" does not match beneficiary branch dom:")
						.append(counterparty.getCpty_branch_dom().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_025,
						new Object[]
				{ pab.getBranch_dom().getValue(), counterparty.getCpty_branch_dom().getValue(),
						file.getRef_id().getValue() });
			}
			if (((pab.getBranch_name().getValue() == null) && (counterparty.getCpty_branch_name()
					.getValue() != null))
					|| ((pab.getBranch_name().getValue() != null) && !pab.getBranch_name()
							.getValue()
							.equals(counterparty.getCpty_branch_name().getValue())))
			{
				logMsg = new StringBuilder("FT Validator, pre approved beneficiary, branch name: ").append(
						pab.getBranch_name().getValue())
						.append(" does not match beneficiary branch name:")
						.append(counterparty.getCpty_branch_name().getValue())
						.append(" in the context of product: ")
						.append(file.getRef_id().getValue())
						.append(".");
				throw new GTPBusinessValidationException(logMsg.toString(), ErrorCodes.FT_ERROR_026,
						new Object[]
				{ pab.getBranch_name().getValue(), counterparty.getCpty_branch_name().getValue(),
						file.getRef_id().getValue() });
			}
			/*
			 * Start Validation for intermideate Bank Detail
			 */
			ObjectData pabObjData = pab.getObjectData();
			ObjectData ftObjData = file.getFundTransfer().getObjectData();

			//Validate Beneficiary clearing system ID
			if(file.getSub_product_code().equals(BusinessCodes.N047_MT103))
			{
				if(pabObjData.getField(PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID) == null)
				{
					pabObjData.addField(PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID, new StringField(35));
				}
					
				if (((pabObjData.getField(PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved beneficiary, Clearing System ID: ").append(
							pabObjData.getField(PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue())
							.append(" does not match beneficiary Clearing System id:")
							.append(ftObjData.getField(FT_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue())
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_923",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID).getValue(), 
						ftObjData.getField(FT_OBJDATA_BENEFICIARY_CLEARING_SYSTEM_ID),file.getRef_id().getValue() });
				}
	
				//Validate intermediary Bank Swift BIC Code
				if(pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE) == null)
				{
					pabObjData.addField(PAB_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, SWIFT BIC Code: ").append(
							pabObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue())
							.append(" does not match beneficiary Intermediary Bank SWIFT BIC Code:")
							.append(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue())
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_924",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE).getValue(), 
						ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_SWIFT_BIC_CODE),file.getRef_id().getValue() });
				}
				
				//Validate intermediary Bank Clearing System ID
				if(pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID) == null)
				{
					pabObjData.addField(PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, Clearing System ID: ").append(
							pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID))
							.append(" does not match beneficiary Intermediary Bank Clearing System ID:")
							.append(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID).getValue())
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_925",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID).getValue(), 
						ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_CLEARING_SYSTEM_ID),file.getRef_id().getValue() });
				}
	
				//Validate intermediary Bank Name
				if(pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_NAME) == null)
				{
					pabObjData.addField(PAB_OBJDATA_INTERMEDIARY_BANK_NAME, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_NAME).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_NAME).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_NAME).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_NAME).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_NAME).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, Bank Name: ").append(
							pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_NAME).getValue())
							.append(" does not match beneficiary Intermediary Bank Name:")
							.append(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_NAME))
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_926",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_NAME).getValue(), 
						ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_NAME),file.getRef_id().getValue() });
				}
	
				//Validate intermediary Bank Address Line 1
				if(pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1) == null)
				{
					pabObjData.addField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, Address Line 1: ").append(
							pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1).getValue())
							.append(" does not match beneficiary Intermediary Bank Address Line 1:")
							.append(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1))
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_927",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1).getValue(), 
						ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_1),file.getRef_id().getValue() });
				}
	
				//Validate intermediary Bank Address Line 2
				if(pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2) == null)
				{
					pabObjData.addField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, Address Line 2: ").append(
							pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2).getValue())
							.append(" does not match beneficiary Intermediary Bank Address Line 2:")
							.append(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2))
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_928",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2).getValue(), 
						ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_ADDRESS_LINE_2),file.getRef_id().getValue() });
				}
				
				//Validate intermediary Bank DOM
				if(pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_DOM) == null)
				{
					pabObjData.addField(PAB_OBJDATA_INTERMEDIARY_BANK_DOM, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_DOM).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_DOM).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_DOM).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_DOM).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_DOM).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, Line 3: ").append(
							pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_DOM).getValue())
							.append(" does not match beneficiary Intermediary Bank Address Line 3:")
							.append(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_DOM))
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_929",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_DOM).getValue(), 
						ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_DOM),file.getRef_id().getValue() });
				}
	
				//Validate intermediary Bank Country
				if(pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY) == null)
				{
					pabObjData.addField(PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_COUNTRY).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_COUNTRY).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, Country: ").append(
							pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY).getValue())
							.append(" does not match beneficiary Intermediary Bank Country:")
							.append(ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_COUNTRY))
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_930",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_INTERMEDIARY_BANK_COUNTRY).getValue(), 
						ftObjData.getField(FT_OBJDATA_INTERMEDIARY_BANK_COUNTRY),file.getRef_id().getValue() });
				}
	
				//Validate intermediary Bank account with beneficiary bank
				if(pabObjData.getField(PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK) == null)
				{
					pabObjData.addField(PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK, new StringField(35));
				}
				if (((pabObjData.getField(PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK).getValue() == null) && 
						(ftObjData.getField(FT_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK).getValue() != null))
						|| ((pabObjData.getField(PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK).getValue() != null) && 
								!pabObjData.getField(PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK).getValue()
								.equals(ftObjData.getField(FT_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK).getValue())))
				{
					logMsg = new StringBuilder("FT Validator, pre approved Intermediary Bank, account with beneficiary bank: ").append(
							pabObjData.getField(PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK).getValue())
							.append(" does not match beneficiary Intermediary Bank account with beneficiary bank:")
							.append(ftObjData.getField(FT_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK))
							.append(" in the context of product: ")
							.append(file.getRef_id().getValue())
							.append(".");
					throw new GTPBusinessValidationException(logMsg.toString(), "FT_ERROR_931",
							new Object[]
					{ pabObjData.getField(PAB_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK).getValue(), 
						ftObjData.getField(FT_OBJDATA_ACCOUNT_WITH_BENEFICIARY_BANK),file.getRef_id().getValue() });
				}
			}
			/*
			 * Edn Validation for intermideate Bank Detail
			 */
		}
		return;
	}
	
}
