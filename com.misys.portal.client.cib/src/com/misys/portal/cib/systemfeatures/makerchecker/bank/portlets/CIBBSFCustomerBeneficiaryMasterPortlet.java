package com.misys.portal.cib.systemfeatures.makerchecker.bank.portlets;

import java.sql.Timestamp;
import java.text.MessageFormat;

import java.util.List;
import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.BR;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.beneficiary.validate.BeneficiaryValidateService;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.MakerCheckerTools;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.SystemFeaturesUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPMessage;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.product.util.generator.TransactionIdGenerator;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.common.StaticAccount;
import com.misys.portal.systemfeatures.common.StaticAccountSet;
import com.misys.portal.systemfeatures.common.StaticAccountTnx;
import com.misys.portal.systemfeatures.common.StaticAccountTnxSet;
import com.misys.portal.systemfeatures.makerchecker.bank.portlets.BSFCustomerBeneficiaryMasterPortlet;
import org.apache.ecs.html.A;
import org.apache.ecs.html.Div;
import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.widgets.dijit.form.DojoButton;
import com.misys.portal.services.rundata.GTPRunData;

public class CIBBSFCustomerBeneficiaryMasterPortlet extends BSFCustomerBeneficiaryMasterPortlet {

	private static final Logger LOG = LoggerFactory.getLogger(CIBBSFCustomerBeneficiaryMasterPortlet.class);

	private static final String LOCALE_KEY_ERROR_ACTION_TRANSACTION_NOT_FOUND = "ERROR_ACTION_TRANSACTION_NOT_FOUND";

	private static final String LOG_MSG_ERROR_WHILE_APPROVING_BENEFICIARY_MASTER_ACCOUNT = "Error while approving Beneficiary Master Account";

	private static final String LOG_MSG_APPROVE_CUSTOMER_USER = "Approve Customer User";

	private static final String LOG_MSG_ERROR_OCCURED_WHILE_TRANSACTION_ROLLBACK = "Error occured while transaction rollback.";

	private static final String LOG_MSG_UNABLE_TO_RETRIEVE_USER_ACL = "Unable to retrieve User ACL";

	private static final String LOG_MSG_MAKER_CHECKER_APPROVE_MAKER_OR_CHECKER_UNKNOWN = "Maker checker Approve: Maker or checker Unknown";

	private static final String LOG_MSG_SAVE_CUSTOMER_BENEFICIARY_ACCOUNT = "Save Customer Beneficiary Account";

	private static final String LOG_MSG_ERROR_WHILE_SAVING_NEW_BENEFICIARY_ACCOUNT = "Error while saving new Beneficiary account";

	private static final String LOG_MSG_ERROR_WHILE_SAVING_BENEFICIARY_MASTER_ACCOUNT = "Error while Saving Beneficiary Master Account";

	private final boolean makerCheckerEnabled = GTPSecurity.isMakerCheckerEnabled();
	
	protected static final String BENEFICIARY_VALIDATION_REGEX = "BENEFICIARY_VALIDATION_REGEX";
	
	protected static final String BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX = "BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX";
	
	/**
	 * This method allows the checker to approve the Subscription Package.
	 * 
	 * @param data org.apache.turbine.util.RunData
	 * @return org.apache.ecs.ElementContainer
	 */
	public ElementContainer approveCustomerBeneficiaryMasterMC(RunData data)
	{

		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		String accountId = data.getParameters().getString(TechnicalResourceProvider.FEATURE_ID, null);
		String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID, null);
		String companyId = data.getParameters().getString(TechnicalResourceProvider.COMPANY, null);
		Object[] args = MakerCheckerTools.getLocalizationArguments(
				language,
					operation,
					"FEATURES_BENEFICIARY_ACCOUNT",
					accountId);
		// Validation 2. Validating the required request parameters.
		if ((accountId == null) || (tnxId == null) || (companyId == null))
		{
			MakerCheckerTools.LogException(getClass(), "FEATURES_KO", user, operation);
			return new ElementContainer(
					new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
		}
		StaticAccountTnx staticAccountTnx = new StaticAccountTnx();
		try
		{
			BulkReferencesSet referenceSet = new BulkReferencesSet();
			referenceSet.add(new BulkReference("account_id", accountId));
			referenceSet.add(new BulkReference("tnx_id", tnxId));
			// referenceSet.add(new BulkReference("company_id", companyId));
			boolean exists = staticAccountTnx.retrieveFromDB(referenceSet);
			// Validation 3. Validating the existence of transaction record.
			if (!exists)
			{
				MakerCheckerTools.LogException(
						getClass(),
							LOCALE_KEY_ERROR_ACTION_TRANSACTION_NOT_FOUND,
							user,
							operation);
				return new ElementContainer(new ClearElement(MessageFormat.format(
						Localization
								.getGTPString(language, LOCALE_KEY_ERROR_ACTION_TRANSACTION_NOT_FOUND),
							args)));
			}
			String tnxStatCode = staticAccountTnx.getTnx_stat_code().getValue();
			String tnxTypeCode = staticAccountTnx.getTnx_type_code().getValue();
			Integer makerId = staticAccountTnx.getMaker_id().getValue();
			Integer checkerId = staticAccountTnx.getChecker_id().getValue();
			// Validation 4. Validating the status of the existing transaction record.
			if (!MakerCheckerTools.isValidOperation(operation, tnxStatCode, tnxTypeCode))
			{
				MakerCheckerTools
						.LogException(getClass(), "ERROR_ACTION_NOT_IN_VALID_STATE", user, operation);
				return new ElementContainer(new ClearElement(
						Localization.getGTPString(language, "ERROR_ACTION_NOT_IN_VALID_STATE")));
			}
			// Validation 5. Validating Maker & Checker is not the same.
			try
			{
				if (MakerCheckerTools.isMakerCheckerSame(
						data,
							operation,
							makerId,
							checkerId,
							tnxStatCode,
							tnxTypeCode))
				{
					MakerCheckerTools.LogException(getClass(), "MAKER_CHECKER_SAME_KO", user, operation);
					return new ElementContainer(new ClearElement(
							Localization.getGTPString(language, MAKER_CHECKER_SAME_KO)));
				}
			}
			catch (Exception exception)
			{
				LOG.error(LOG_MSG_UNABLE_TO_RETRIEVE_USER_ACL, exception);
				return new GTPException(data, LOG_MSG_UNABLE_TO_RETRIEVE_USER_ACL, exception)
						.toECS(language, "FEATURES_KO");
			}
			// Validation 6. Validating Maker & checker belong to the same company.
			try
			{
				if (!MakerCheckerTools.isMakerCheckerCompanySame(data, operation, makerId, checkerId))
				{
					MakerCheckerTools
							.LogException(getClass(), "MAKER_CHECKER_SAME_COMPANY_KO", user, operation);
					return new ElementContainer(new ClearElement(
							Localization.getGTPString(language, MAKER_CHECKER_SAME_COMPANY_KO)));
				}
			}
			catch (GTPException e)
			{
				LOG.error(LOG_MSG_MAKER_CHECKER_APPROVE_MAKER_OR_CHECKER_UNKNOWN, e);
				return new GTPException(data, LOG_MSG_MAKER_CHECKER_APPROVE_MAKER_OR_CHECKER_UNKNOWN)
						.toECS(language, "FEATURES_KO");
			}
			// Validation 7. Validating the concurrent modification of the same record. Raja: Do we need
			// to implement this? we do required to check makerDTTM as maker can modify after at the time
			// of checker approve/revert/return
			try
			{
				if (MakerCheckerTools.isAlreadyModified(
						data,
							staticAccountTnx.getMaker_dttm().getValue(),
							staticAccountTnx.getChecker_dttm().getValue()))
				{
					MakerCheckerTools.LogException(
							getClass(),
								"ERROR_ACTION_CONCURRENT_MODIFICATION",
								user,
								operation);
					return new ElementContainer(new ClearElement(Localization
							.getGTPString(language, "ERROR_ACTION_CONCURRENT_MODIFICATION")));
				}
			}
			catch (GTPException e)
			{
				LOG.error(LOG_MSG_APPROVE_CUSTOMER_USER, e);
				return new GTPException(data, LOG_MSG_APPROVE_CUSTOMER_USER, e)
						.toECS(language, "FEATURES_KO");
			}

			StaticAccountTnxSet staticAccountTnxSet = new StaticAccountTnxSet();
			StaticAccount staticAccount = staticAccountTnxSet.convertTnxToMaster(staticAccountTnx);
			StaticAccountSet staticAccountSet = new StaticAccountSet();
			staticAccountSet.setStaticAccount(staticAccount);
			/* To check for duplicate beneficiary name */
			if (DefaultResourceProvider.DUPLICATE_BENEFICIARY_NAME_VALIDATION_FLAG)
			{
				boolean checkduplicateBeneExists = Utils.checkBeneficiaryDuplicateName(
						language,
							staticAccount.getCounterparty_name().getValue(),
							companyId,
							staticAccount.getAccount_no().getStringValue(),
							staticAccount.getBeneficiary_id().getStringValue(),
							staticAccount.getEntity().getStringValue(),
							staticAccount.getProduct_type().getStringValue(),
							staticAccount.getAccount_id().getStringValue());
				if (checkduplicateBeneExists)
				{

					return new GTPMessage(language, "ERROR_MSG_BENEFICIARY_ALREADY_EXISTS_CIB", new Object[]
					{ 
					staticAccount.getCounterparty_name().getValue(),
							staticAccount.getAccount_no().getStringValue() 
					});

				}

			}
			// Check if Beneficiary Account Number Already Exists
			if (DefaultResourceProvider.DUPLICATE_BENEFICIARY_ACCOUNT_VALIDATION_FLAG)
			{
				boolean checkduplicateBeneAccNumberExists = Utils.checkDuplicateAccNo(
						language,
						staticAccount.getAccount_no().getValue(),
						String.valueOf(user.getCompanyId()),
						staticAccount.getAccount_id().getStringValue());
				if (checkduplicateBeneAccNumberExists)
				{
					return Utils.messageForBeneficiaryDuplicateAccountNumber(language, staticAccount);
				}
			}
			staticAccountSet.validate();
			staticAccountTnxSet.validateBusiness();
			// Saves the modified date and time to identify the last modified date and time in
			// transactions
			Timestamp time = new Timestamp(System.currentTimeMillis());
			staticAccount.getModified_dttm().setValue(time);
			staticAccountTnx.getChecker_id().setValue(user.getId());
			staticAccountTnx.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
			staticAccountTnx.getChecker_dttm().setValue(time);
			// Update the transaction record as acknowledge
			if (staticAccountTnx.getTnx_type_code().getValue().equals(BusinessCodes.N002_NEW)
					|| staticAccountTnx.getTnx_type_code().getValue().equals(BusinessCodes.N002_UPDATE))
			{
				if (DefaultResourceProvider.BENEFICIARY_MODIFICATION_HAVING_ACTIVE_TRANSACTION_VALIDATION_FLAG
						&& BusinessCodes.N002_UPDATE
								.equals(staticAccountTnx.getTnx_type_code().getValue()))
				{
					BeneficiaryValidateService service = (BeneficiaryValidateService) TurbineServices
							.getInstance()
							.getService(BeneficiaryValidateService.SERVICE_NAME);
					// check is there any FT records under pending for this bene
					if (service.isTransactionExisting(staticAccount))
					{
						MakerCheckerTools.LogException(
								BSFCustomerBeneficiaryMasterPortlet.class,
									"DATA_MAINTENANCE_B_ERROR_003",
									user,
									operation);
						throw new GTPBusinessValidationException("DATA_MAINTENANCE_B_ERROR_003",
								ErrorCodes.DATA_MAINTENANCE_B_ERROR_003);
					}
				}
				staticAccountTnxSet.validateBusiness();
				// put the begin transaction after the validations to support auditing of the validation
				// failures correctly
				PoolBrokerService.beginTransaction();
				BeneficiaryValidateService beneValidateService = (BeneficiaryValidateService) TurbineServices
						.getInstance()
						.getService(BeneficiaryValidateService.SERVICE_NAME);
				beneValidateService.updateBulkFTasInvalid(staticAccount);
				// Save into master table
				staticAccount.saveIntoDB();
				// Update Transaction details with checker details
				staticAccountTnx.saveIntoDB();
			}
			else if (staticAccountTnx.getTnx_type_code().getValue().equals(BusinessCodes.N002_DELETE))
			{
				BeneficiaryValidateService service = (BeneficiaryValidateService) TurbineServices
						.getInstance()
						.getService(BeneficiaryValidateService.SERVICE_NAME);
				// check is there any FT records under pending for this bene
				if (service.isTransactionExisting(staticAccount))
				{
					MakerCheckerTools.LogException(
							BSFCustomerBeneficiaryMasterPortlet.class,
								"DATA_MAINTENANCE_B_ERROR_002",
								user,
								operation);
					throw new GTPBusinessValidationException("DATA_MAINTENANCE_B_ERROR_002",
							ErrorCodes.DATA_MAINTENANCE_B_ERROR_002);
				}
				else
				{
					// put the begin transaction after the validations to support auditing of the
					// validation failures correctly
					PoolBrokerService.beginTransaction();
					// Delete Master Record
					staticAccount.deletePrevious();
					// Update Transaction details with checker details
					staticAccountTnx.saveIntoDB();
				}
			}
			else
			{
				// Adding this default else to add the begin transaction
				PoolBrokerService.beginTransaction();
			}
			args = MakerCheckerTools.getLocalizationArguments(
					language,
						operation,
						"FEATURES_BENEFICIARY_ACCOUNT",
						getFeatureName(staticAccountTnx, language));
			// Audit
			Audit.updateContext(data, staticAccountTnx, BusinessCodes.N019_ACKNOWLEGMENT, true);
			PoolBrokerService.commitTransaction();
			return new ElementContainer(new ClearElement(MessageFormat
					.format(Localization.getGTPString(language, FEATURES_ACTION_OK), args)));
		}
		catch (GTPBusinessValidationException e)
		{
			try
			{
				// Add failed audit for business validation error
				Audit.audit(data, BusinessCodes.N019_CONTEXT_FAILURE);
				Audit.updateContext(data, staticAccountTnx, BusinessCodes.N019_CONTEXT_FAILURE, true);
				// Rollback
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				new GTPException(data, ee.toString());
			}
			return new ElementContainer(new ClearElement(
					MessageFormat.format(Localization.getGTPString(language, e.getMessageKey()), args)));
		}
		catch (Exception e)
		{
			try
			{
				// Add audit for any technical error
				Audit.audit(data, BusinessCodes.N019_TECHNICAL_ERROR);
				Audit.updateContext(data, staticAccountTnx, BusinessCodes.N019_TECHNICAL_ERROR, true);
				// Rollback
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				LOG.error(LOG_MSG_ERROR_OCCURED_WHILE_TRANSACTION_ROLLBACK + ee.getMessage(), ee);
			}
			LOG.error(LOG_MSG_ERROR_WHILE_APPROVING_BENEFICIARY_MASTER_ACCOUNT, e);
			return new GTPException(data, LOG_MSG_ERROR_WHILE_APPROVING_BENEFICIARY_MASTER_ACCOUNT, e)
					.toECS(language, FEATURES_ACTION_KO, args);
		}
	}
	
	private void addMandatory(RunData data, StringBuilder xmlResult, String prefix, String model, String subProductCode) {
	GTPUser user = (GTPUser) data.getUser();
		ParameterKey keys = new ParameterKey();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		keys.setParm_id(Parameters.STRUCTURED_ADDRESS);
		keys.setCompany_id(user.getCompanyId());
		keys.addKey(ParameterKey.PARAMETER_KEY_1, user.getOwnerBankAbbvname());
		keys.addKey(ParameterKey.PARAMETER_KEY_2, "FT");
		keys.addKey(ParameterKey.PARAMETER_KEY_3, subProductCode==null ? "MT103" : subProductCode);
		keys.addKey(ParameterKey.PARAMETER_KEY_4, model);
		String mandatoryFields = "";
		try {
			List<ParameterData> paramDataList = ParameterData.retrieveBestMatchParameterSet(keys);
			for (ParameterData parameterData : paramDataList) { 
		mandatoryFields = parameterData.getData(ParameterData.PARAMETER_DATA_1);
		break;
		
			}
		} catch (GTPException e) {
			
			LOG.info("Unable to get Parameter Data", e);
		}
		
		
		  if(StringUtils.isEmpty(mandatoryFields)) { 
			 String otherMandatoryFields = DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.toString();
			 mandatoryFields = otherMandatoryFields.replaceAll("[\\[\\] ]", "");
			  }
		  
		appendMandatorySNAFields(xmlResult,prefix,mandatoryFields);

	
	}
	
	public static void appendMandatorySNAFields(StringBuilder xmlResult, String prefix, String mandatoryFields) {
		
		String[] mandatorySNA = mandatoryFields.split(",");
		
		for (String id : mandatorySNA)
		{
			xmlResult.append("<value>");
			switch(id) {
			
			case "townName" : xmlResult.append(prefix).append("town_name");
			break;
			case "country": xmlResult.append(prefix).append("country");
			break;
			case "streetName": xmlResult.append(prefix).append("street_name");
			break;
			case "districtName": xmlResult.append(prefix).append("district_name");
			break;
			case "postCode": xmlResult.append(prefix).append("post_code");
			break;
			case "department": xmlResult.append(prefix).append("department");
			break;
			case "subDepartment": xmlResult.append(prefix).append("sub_department");
			break;
			case "buildingNumber": xmlResult.append(prefix).append("building_number");
			break;
			case "buildingName": xmlResult.append(prefix).append("building_name");
			break;
			case "floor": xmlResult.append(prefix).append("floor");
			break;
			case "postBox": xmlResult.append(prefix).append("post_box");
			break;
			case "room": xmlResult.append(prefix).append("room");
			break;
			case "townLocation": xmlResult.append(prefix).append("town_location_name");
			break;
			case "countrySubDiv": xmlResult.append(prefix).append("country_sub_div");
			break;
			case "firstAddress": xmlResult.append(prefix).append("address_sna_line_1");
			break;
			case "secondAddress": xmlResult.append(prefix).append("address_sna_line_2");
			break;
			}
			xmlResult.append("</value>");
		}
	 
	}
	
	/**
	 * Save Beneficiary Master Account details.
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @return org.apache.ecs.ElementContainer
	 */
	public ElementContainer saveCustomerBeneficiaryMasterMC(RunData data)
	{

		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String operation = data.getParameters()
				.getString(TechnicalResourceProvider.OPERATION_CODE, null);
		String accountId = data.getParameters().getString(TechnicalResourceProvider.FEATURE_ID, null);
		String companyId = data.getParameters().getString(TechnicalResourceProvider.COMPANY, null);
		String xmlString = data.getParameters().getString(TechnicalResourceProvider.DOCUMENT_DATA, null);
		String productType = "";
		Object[] args = MakerCheckerTools.getLocalizationArguments(
				language,
					operation,
					"FEATURES_BENEFICIARY_ACCOUNT",
					accountId);
		// Validation 2. Validating the required request parameters.
		if ((accountId == null) || (companyId == null) || (xmlString == null))
		{
			MakerCheckerTools.LogException(getClass(), "FEATURES_KO", user, operation);
			return new ElementContainer(
					new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
		}
		String bankIsoCode = Utils.extractXmlTagValue(xmlString, "bank_iso_code");

		if(!(Utils.performRegexValidation(bankIsoCode, DefaultResourceProvider.BIC_CHARSET) && Utils.ValidateSwiftCode(bankIsoCode, null))){
			return new ElementContainer(
					new ClearElement(Localization.getGTPString(language, "INVALID_BIC_CODE")));
		}
		// Get the user data from the database.
		StaticAccount existingStaticAccount = new StaticAccount();
		try
		{
			// Retrieve existing Beneficiary account from master table
			BulkReferencesSet referenceSet = new BulkReferencesSet();
			referenceSet.add(new BulkReference("account_id", accountId));
			existingStaticAccount.retrieveFromDB(referenceSet);
			boolean exists = existingStaticAccount.retrieveFromDB(referenceSet);
			// Validation 3. Validating the existence of transaction record.
			if (!exists)
			{
				MakerCheckerTools.LogException(
						getClass(),
							LOCALE_KEY_ERROR_ACTION_TRANSACTION_NOT_FOUND,
							user,
							operation);
				return new ElementContainer(new ClearElement(MessageFormat.format(
						Localization
								.getGTPString(language, LOCALE_KEY_ERROR_ACTION_TRANSACTION_NOT_FOUND),
							args)));
			}

			// If it is PAB account then check whether the logged in user has PAB access
			String preApproved = existingStaticAccount.getPre_approved().getStringValue();
			boolean isThisGroupAndHasPABAccess = (GTPSecurity.isGroup(user)
					&& GTPSecurityCheck.hasCompanyPermission(
							data,
								PermissionsResourceProvider.PAB_BENEFICIARY_ACCESS)) ? true : false;
			if (BusinessCodes.N034_YES.equals(preApproved)
					&& !(GTPSecurityCheck.hasPermission(
							((GTPRunData) data).getUserAcl(),
								"pab_beneficiary_access",
								((GTPUser) data.getUser()).getEntities())
							|| isThisGroupAndHasPABAccess))
			{
				return new ElementContainer(new ClearElement(
						Localization.getGTPString(language, "NO_PRE_APPROVED_BENEFICIARY_ACCESS")));
			}
			Timestamp time = new Timestamp(System.currentTimeMillis());
			if (this.makerCheckerEnabled)
			{
				if(Utils.hasPendingCounterpartyTransactionsCheck(accountId))
				{
					return new ElementContainer(new ClearElement(Localization.getGTPString(
							language,
								"ERROR_MSG_PRODUCTFILE_SYNCHRONISATION")));
				}
				// save the Account into the GTP_MASTER_ACCOUNT_TNX table
				StaticAccountTnxSet staticAccountTnxSet = new StaticAccountTnxSet(xmlString, language);
				StaticAccountTnx staticAccountTnx = staticAccountTnxSet.getStaticAccountTnx();
				productType = staticAccountTnx.getProduct_type().getStringValue();
				staticAccountTnx.getCompany_id()
						.setValue(existingStaticAccount.getCompany_id().getValue());
				staticAccountTnx.getAccount_id()
						.setValue(existingStaticAccount.getAccount_id().getValue());
				staticAccountTnx.getTnx_id().setValue(TransactionIdGenerator.generate());
				staticAccountTnx.getMaker_id().setValue(user.getId());
				staticAccountTnx.getTnx_type_code().setValue(BusinessCodes.N002_UPDATE);
				if (operation.equals(BindingCodesResourceProvider.OPERATION_DRAFT_FEATURES))
				{
					staticAccountTnx.getTnx_stat_code().setValue(BusinessCodes.N004_INCOMPLETE);
				}
				else
				{
					staticAccountTnx.getTnx_stat_code().setValue(BusinessCodes.N004_UNCONTROLLED);
					// validate the beneficiery in case of submit
					staticAccountTnxSet.validate();
					staticAccountTnxSet.validateBusiness();
				}
				if (DefaultResourceProvider.BENEFICIARY_MODIFICATION_HAVING_ACTIVE_TRANSACTION_VALIDATION_FLAG)
				{
					BeneficiaryValidateService service = (BeneficiaryValidateService) TurbineServices
							.getInstance()
							.getService(BeneficiaryValidateService.SERVICE_NAME);
					// check is there any FT records under pending for this bene
					if (service.isTransactionExisting(existingStaticAccount))
					{
						MakerCheckerTools.LogException(
								BSFCustomerBeneficiaryMasterPortlet.class,
									"DATA_MAINTENANCE_B_ERROR_003",
									user,
									operation);
						throw new GTPBusinessValidationException("DATA_MAINTENANCE_B_ERROR_003",
								ErrorCodes.DATA_MAINTENANCE_B_ERROR_003);
					}
				}
				// Perform beneficiary name validation with regex
				String allowedProducts = DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS;
				boolean productExcluded = false;
				if (!StringUtils.isEmpty(allowedProducts))
				{
					productExcluded = allowedProducts.contains(productType);
				}
				if (!productExcluded)
				{
					// Perform beneficiary name validation with regex
					String regex = Utils.getProductSpecificRegex(BENEFICIARY_VALIDATION_REGEX, DefaultResourceProvider.BENEFICIARY_VALIDATION_REGEX, productType);
					boolean isValid = Utils.performRegexValidation(
							staticAccountTnx.getCounterparty_name().getStringValue(),regex);
					if (!isValid)
					{
						LOG.info("Beneficiary Name Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				// Perform IBAN Validation if required on product
				String allowedIBANproducts = DefaultResourceProvider.BENEFICIARY_IBAN_VALIDATION_INCLUDED_PRODUCTS;
				boolean isIBANIncludedProduct = false;
				if (!StringUtils.isEmpty(allowedIBANproducts))
				{
					isIBANIncludedProduct = allowedIBANproducts.contains(productType);
				}
				if (isIBANIncludedProduct)
				{
					String account = staticAccountTnx.getAccount_no().toString();
					String branchCode = DefaultResourceProvider.BRANCH_CODE;
					String country = staticAccountTnx.getCountry().toString();
					String currency = staticAccountTnx.getCur_code().toString();
					if (!Utils.isIBAN(account, branchCode, country, currency))
					{
						LOG.info("IBAN Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				else
				{
					String account = staticAccountTnx.getAccount_no().toString();

					if (!Utils.performRegexValidation(
							account,
								DefaultResourceProvider.BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX))
					{
						LOG.info("Account no Validation Failed.");
						return new ElementContainer(new ClearElement(Localization.getGTPString(
								language,
									"FEATURES_KO")));
					}
				}
				staticAccountTnx.getMaker_dttm().setValue(time);
				args = MakerCheckerTools.getLocalizationArguments(
						language,
							operation,
							"FEATURES_BENEFICIARY_ACCOUNT",
							getFeatureName(staticAccountTnx, language));
				staticAccountTnx.saveIntoDB();
				// Audit
				Audit.updateContext(data, staticAccountTnx, BusinessCodes.N019_ACKNOWLEGMENT, true);
			}
			else
			{
				StaticAccountSet staticAccountSet = new StaticAccountSet(xmlString, language);
				StaticAccount staticAccount = staticAccountSet.getStaticAccount();
				staticAccount.setCompany_id(existingStaticAccount.getCompany_id());
				staticAccount.setAccount_id(existingStaticAccount.getAccount_id());
				productType = staticAccount.getProduct_type().getStringValue();

				/*
				 * Retrieve the list of static accounts, and check that the counterparty name exists already
				 */
				/*To check for duplicate beneficiary name*/
				if (DefaultResourceProvider.DUPLICATE_BENEFICIARY_NAME_VALIDATION_FLAG)
				{
					boolean checkduplicateBeneExists = Utils.checkBeneficiaryDuplicateName(
							language,
								staticAccount.getCounterparty_name().getValue(),
								companyId,
								staticAccount.getAccount_no().getStringValue(),
								staticAccount.getBeneficiary_id().getStringValue(),
								staticAccount.getEntity().getStringValue(),
								staticAccount.getProduct_type().getStringValue(),
								staticAccount.getAccount_id().getStringValue());
					if (checkduplicateBeneExists)
					{
						return new GTPMessage(language, "ERROR_MSG_BENEFICIARY_ALREADY_EXISTS_CIB",
								new Object[]
								{ 
									staticAccount.getCounterparty_name().getValue(),
									staticAccount.getAccount_no().getStringValue() 
								});
					}
				}
				// Check if Beneficiary Account Number Already Exists
				if (DefaultResourceProvider.DUPLICATE_BENEFICIARY_ACCOUNT_VALIDATION_FLAG)
				{
					boolean checkduplicateBeneAccNumberExists = Utils.checkDuplicateAccNo(
							language,
							staticAccount.getAccount_no().getValue(),
							String.valueOf(user.getCompanyId()),
							staticAccount.getAccount_id().getStringValue());
					if (checkduplicateBeneAccNumberExists)
					{
						return Utils.messageForBeneficiaryDuplicateAccountNumber(language, staticAccount);
					}
				}
				// Saving the modified date and time
				staticAccount.getModified_dttm().setValue(time);
				args = MakerCheckerTools.getLocalizationArguments(
						language,
							operation,
							"FEATURES_BENEFICIARY_ACCOUNT",
							getFeatureName(staticAccount, language));
				if (DefaultResourceProvider.BENEFICIARY_MODIFICATION_HAVING_ACTIVE_TRANSACTION_VALIDATION_FLAG)
				{
					BeneficiaryValidateService service = (BeneficiaryValidateService) TurbineServices
							.getInstance()
							.getService(BeneficiaryValidateService.SERVICE_NAME);
					// check is there any FT records under pending for this bene
					if (service.isTransactionExisting(existingStaticAccount))
					{
						MakerCheckerTools.LogException(
								BSFCustomerBeneficiaryMasterPortlet.class,
									"DATA_MAINTENANCE_B_ERROR_003",
									user,
									operation);
						throw new GTPBusinessValidationException("DATA_MAINTENANCE_B_ERROR_003",
								ErrorCodes.DATA_MAINTENANCE_B_ERROR_003);
					}
				}
				// Perform beneficiary name validation with regex
				String allowedProducts = DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS;
				boolean productExcluded = false;
				if (!StringUtils.isEmpty(allowedProducts))
				{
					productExcluded = allowedProducts.contains(productType);
				}
				if (!productExcluded)
				{
					// validate the benefiery Perform beneficiary name validation with regex
					boolean isValid = Utils.performRegexValidation(
							staticAccount.getCounterparty_name().getStringValue(),
								DefaultResourceProvider.BENEFICIARY_VALIDATION_REGEX);
					if (!isValid)
					{
						LOG.info("Beneficiary Name Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				// Perform IBAN Validation if required on product
				String allowedIBANproducts = DefaultResourceProvider.BENEFICIARY_IBAN_VALIDATION_INCLUDED_PRODUCTS;
				boolean isIBANIncludedProduct = false;
				if (!StringUtils.isEmpty(allowedIBANproducts))
				{
					isIBANIncludedProduct = allowedIBANproducts.contains(productType);
				}
				if (isIBANIncludedProduct)
				{
					String account = staticAccount.getAccount_no().toString();
					String branchCode = DefaultResourceProvider.BRANCH_CODE;
					String country = staticAccount.getCountry().toString();
					String currency = staticAccount.getCur_code().toString();
					if (!Utils.isIBAN(account, branchCode, country, currency))
					{
						LOG.info("IBAN Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				else
				{
					String account = staticAccount.getAccount_no().toString();
					
					if (!Utils.performRegexValidation(
							account,
								DefaultResourceProvider.BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX))
					{
						LOG.info("Account no Validation Failed.");
						return new ElementContainer(
									new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
					
				}
				staticAccountSet.validate();
				staticAccountSet.validateBusiness();
				staticAccount.save();
				BeneficiaryValidateService beneValidateService = (BeneficiaryValidateService) TurbineServices
						.getInstance()
						.getService(BeneficiaryValidateService.SERVICE_NAME);
				beneValidateService.updateBulkFTasInvalid(staticAccount);
				// Audit
				Audit.updateContext(data, staticAccount, BusinessCodes.N019_ACKNOWLEGMENT, true);
			}
			String successMessage = MakerCheckerTools
					.getSuccessMessage(operation, this.makerCheckerEnabled);
			return new ElementContainer(new ClearElement(
					MessageFormat.format(Localization.getGTPString(language, successMessage), args)));
		}
		catch (GTPBusinessValidationException e)
		{
			try
			{
				// Add failed audit for business validation error
				Audit.audit(data, BusinessCodes.N019_CONTEXT_FAILURE);
				Audit.updateContext(
						data,
							existingStaticAccount,
							BusinessCodes.N019_CONTEXT_FAILURE,
							true);
				// Rollback
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				new GTPException(data, ee.toString());
			}
			return new ElementContainer(new ClearElement(
					MessageFormat.format(Localization.getGTPString(language, e.getMessageKey()), args)));
		}
		catch (Exception e)
		{
			try
			{
				// Add failed audit for business validation error
				Audit.audit(data, BusinessCodes.N019_TECHNICAL_ERROR);
				Audit.updateContext(
						data,
							existingStaticAccount,
							BusinessCodes.N019_TECHNICAL_ERROR,
							true);
				// Rollback
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				LOG.error(LOG_MSG_ERROR_OCCURED_WHILE_TRANSACTION_ROLLBACK + ee.getMessage(), ee);
			}
			LOG.error(LOG_MSG_ERROR_WHILE_SAVING_BENEFICIARY_MASTER_ACCOUNT, e);
			return new GTPException(data, LOG_MSG_ERROR_WHILE_SAVING_BENEFICIARY_MASTER_ACCOUNT, e)
					.toECS(language, FEATURES_ACTION_KO, args);
		}
	
	}
	
	/**
	 * This method allows to Save a new customer user's profile information into the transaction table if
	 * maker checker enabled.
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @return org.apache.ecs.ElementContainer
	 */
	public ElementContainer saveNewCustomerBeneficiaryMasterMC(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String operation = data.getParameters()
				.getString(TechnicalResourceProvider.OPERATION_CODE, null);
		String productType = "";
		String featureName = "";
		Object[] args = null;
		// Input validation
		String companyName = data.getParameters().getString(TechnicalResourceProvider.COMPANY, null);
		String xmlDocument = data.getParameters()
				.getString(TechnicalResourceProvider.DOCUMENT_DATA, null);
		String bankIsoCode = Utils.extractXmlTagValue(xmlDocument, "bank_iso_code");
		String productTypeCode = Utils.extractXmlTagValue(xmlDocument, "product_type");

		if ((xmlDocument == null) || (companyName == null))
		{
			MakerCheckerTools.LogException(getClass(), "FEATURES_KO", user, operation);
			return new ElementContainer(
					new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
		}
		if(!BusinessCodes.N117_MUPS.equals(productTypeCode) && !BusinessCodes.N117_MEPS.equals(productTypeCode) 
				&& !BusinessCodes.N117_RTGS.equals(productTypeCode) &&!(Utils.performRegexValidation(bankIsoCode, DefaultResourceProvider.BIC_CHARSET) && Utils.ValidateSwiftCode(bankIsoCode, null))){
			return new ElementContainer(
					new ClearElement(Localization.getGTPString(language, "INVALID_BIC_CODE")));
		}
		// Get the user data from the database.
		GTPCompany accountCompany;
		try
		{
			accountCompany = GTPSecurity
					.getCompany(companyName, DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST);
		}
		catch (Exception e)
		{
			LOG.error(LOG_MSG_SAVE_CUSTOMER_BENEFICIARY_ACCOUNT, e);
			return new GTPException(data, LOG_MSG_SAVE_CUSTOMER_BENEFICIARY_ACCOUNT, e)
					.toECS(language, MSG_FEATURES_IDENTIFY_KO, args);
		}
		// Allow edition for owned customers
		if ((accountCompany == null) || (user.getCompanyId() != accountCompany.getOwner_id().intValue()))
		{
			return new GTPException(data,
					"Save Customer Beneficiary Account, company : " + accountCompany + ".")
							.toECS(language, FEATURES_BELONG_KO, args);
		}
		// Pull the user information out of the form data and add it to the criteria.
		try
		{
			// Begin Transaction
			if (this.makerCheckerEnabled)
			{
				// save the Account into the GTP_MASTER_ACCOUNT_TNX table
				StaticAccountTnxSet staticAccountTnxSet = new StaticAccountTnxSet(xmlDocument, language);
				StaticAccountTnx staticAccountTnx = staticAccountTnxSet.getStaticAccountTnx();
				productType = staticAccountTnx.getProduct_type().getStringValue();
				GTPCompany newUserCompany;
				try
				{
					newUserCompany = GTPSecurity.getCompany(
							companyName,
								DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST);
				}
				catch (Exception e)
				{
					return new GTPException(data, "Add Customer Beneficiary Account", e)
							.toECS(language, MSG_FEATURES_IDENTIFY_KO, args);
				}
				staticAccountTnx.getCompany_id().setValue(accountCompany.getIdAsInt());
				staticAccountTnx.getMaker_id().setValue(user.getId());
				staticAccountTnx.getTnx_type_code().setValue(BusinessCodes.N002_NEW);
				if (operation.equals(BindingCodesResourceProvider.OPERATION_DRAFT_FEATURES))
				{
					staticAccountTnx.getTnx_stat_code().setValue(BusinessCodes.N004_INCOMPLETE);
				}
				else
				{
					staticAccountTnx.getTnx_stat_code().setValue(BusinessCodes.N004_UNCONTROLLED);
					staticAccountTnxSet.validate();
					staticAccountTnxSet.validateBusiness();
				}
				// Perform beneficiary name validation with regex
				String allowedProducts = DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS;
				boolean productExcluded = false;
				if (!StringUtils.isEmpty(allowedProducts))
				{
					productExcluded = allowedProducts.contains(productType);
				}
				if (!productExcluded)
				{
					// validate the benefiery Perform beneficiary name validation with regex
					String regex = Utils.getProductSpecificRegex(BENEFICIARY_VALIDATION_REGEX, DefaultResourceProvider.BENEFICIARY_VALIDATION_REGEX, productType);
					boolean isValid = Utils.performRegexValidation(
							staticAccountTnx.getCounterparty_name().getStringValue(),regex);
					if (!isValid)
					{
						LOG.info("Beneficiary Name Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				// Perform IBAN Validation if required on product
				String allowedIBANproducts = DefaultResourceProvider.BENEFICIARY_IBAN_VALIDATION_INCLUDED_PRODUCTS;
				boolean isIBANIncludedProduct = false;
				if (!StringUtils.isEmpty(allowedIBANproducts))
				{
					isIBANIncludedProduct = allowedIBANproducts.contains(productType);
				}
				if (isIBANIncludedProduct)
				{
					String account = staticAccountTnx.getAccount_no().toString();
					String branchCode = DefaultResourceProvider.BRANCH_CODE;
					String country = staticAccountTnx.getCountry().toString();
					String currency = staticAccountTnx.getCur_code().toString();
					if (!Utils.isIBAN(account, branchCode, country, currency))
					{
						LOG.info("IBAN Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				else
				{
					String account = staticAccountTnx.getAccount_no().toString();
					String regex = Utils.getProductSpecificRegex(BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX, DefaultResourceProvider.BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX, productType);
					if (!Utils.performRegexValidation(
								account,regex))
					{
						LOG.info("Account no Validation Failed.");
						return new ElementContainer(new ClearElement(
								Localization.getGTPString(language, "FEATURES_KO")));
					}
				
				}
				staticAccountTnx.getTnx_id().setValue(TransactionIdGenerator.generate());
				Timestamp time = new Timestamp(System.currentTimeMillis());
				staticAccountTnx.getMaker_dttm().setValue(time);
				featureName = getFeatureName(staticAccountTnx, language);
				staticAccountTnxSet.save();
				// Audit
				Audit.updateContext(data, staticAccountTnx, BusinessCodes.N019_ACKNOWLEGMENT, true);
			}
			else
			{
				StaticAccountSet staticAccountSet = new StaticAccountSet(xmlDocument, language);
				// Save the Account into GTP_MASTER_ACCOUNT table
				StaticAccount staticAccount = staticAccountSet.getStaticAccount();
				productType = staticAccount.getProduct_type().getStringValue();
				staticAccount.getCompany_id().setValue(accountCompany.getIdAsInt());
				// Saving the modified date and time
				Timestamp time = new Timestamp(System.currentTimeMillis());
				staticAccount.getModified_dttm().setValue(time);
		
				// Perform beneficiary name validation with regex
				String allowedProducts = DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS;
				boolean productExcluded = false;
				if (!StringUtils.isEmpty(allowedProducts))
				{
					productExcluded = allowedProducts.contains(productType);
				}
				if (!productExcluded)
				{
					// validate the benefiery Perform beneficiary name validation with regex
					boolean isValid = Utils.performRegexValidation(
							staticAccount.getCounterparty_name().getStringValue(),
								DefaultResourceProvider.BENEFICIARY_VALIDATION_REGEX);
					if (!isValid)
					{
						LOG.info("Beneficiary Name Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				// * Retrieve the list of static accounts, and check that the counterparty name exists *
				// already To check for duplicate beneficiary name
				if (DefaultResourceProvider.DUPLICATE_BENEFICIARY_NAME_VALIDATION_FLAG)
				{
					boolean checkduplicateBeneExists = Utils.checkBeneficiaryDuplicateName(
							language,
								staticAccount.getCounterparty_name().getValue(),
								accountCompany.getIdAsString(),
								staticAccount.getAccount_no().getStringValue(),
								staticAccount.getBeneficiary_id().getStringValue(),
								staticAccount.getEntity().getStringValue(),
								staticAccount.getProduct_type().getStringValue(),
								staticAccount.getAccount_id().getStringValue());
					if (checkduplicateBeneExists)
					{
						return new GTPMessage(language, "ERROR_MSG_BENEFICIARY_ALREADY_EXISTS_CIB",
							new Object[]
							{ 
								staticAccount.getCounterparty_name().getValue(),
								staticAccount.getAccount_no().getStringValue() 
							});


					}
				}
				// Check if Beneficiary Account Number Already Exists
				if (DefaultResourceProvider.DUPLICATE_BENEFICIARY_ACCOUNT_VALIDATION_FLAG)
				{
					boolean checkduplicateBeneAccNumberExists = Utils.checkDuplicateAccNo(
							language,
							staticAccount.getAccount_no().getValue(),
							String.valueOf(user.getCompanyId()),
							staticAccount.getAccount_id().getStringValue());
					if (checkduplicateBeneAccNumberExists)
					{
						return Utils.messageForBeneficiaryDuplicateAccountNumber(language, staticAccount);
					}
				}
				// Perform IBAN Validation if required on product
				String allowedIBANproducts = DefaultResourceProvider.BENEFICIARY_IBAN_VALIDATION_INCLUDED_PRODUCTS;
				boolean isIBANIncludedProduct = false;
				if (!StringUtils.isEmpty(allowedIBANproducts))
				{
					isIBANIncludedProduct = allowedIBANproducts.contains(productType);
				}
				if (isIBANIncludedProduct)
				{
					String account = staticAccount.getAccount_no().toString();
					String branchCode = DefaultResourceProvider.BRANCH_CODE;
					String country = staticAccount.getCountry().toString();
					String currency = staticAccount.getCur_code().toString();
					if (!Utils.isIBAN(account, branchCode, country, currency))
					{
						LOG.info("IBAN Validation Failed.");
						return new ElementContainer(
								new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				else
				{
					String account = staticAccount.getAccount_no().toString();
					if (!Utils.performRegexValidation(
							account,
							DefaultResourceProvider.BENEFICIARY_ACCOUNT_NO_VALIDATION_REGEX))
					{
							LOG.info("Account no Validation Failed.");
							return new ElementContainer(
									new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
					}
				}
				staticAccountSet.validate();
				staticAccountSet.validateBusiness();
				featureName = getFeatureName(staticAccount, language);
				staticAccount.save();
				// Audit
				Audit.updateContext(data, staticAccount, BusinessCodes.N019_ACKNOWLEGMENT, true);
			}
		}
		catch (Exception e)
		{
			try
			{
				// Rollback Transaction
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				LOG.error(LOG_MSG_ERROR_OCCURED_WHILE_TRANSACTION_ROLLBACK + ee.getMessage(), ee);
			}
			LOG.error(LOG_MSG_ERROR_WHILE_SAVING_NEW_BENEFICIARY_ACCOUNT, e);
			return new GTPException(data, LOG_MSG_ERROR_WHILE_SAVING_NEW_BENEFICIARY_ACCOUNT, e)
					.toECS(language, FEATURES_ACTION_KO, args);
		}
		// All done
		ElementContainer root = new ElementContainer();
		args = MakerCheckerTools.getLocalizationArguments(
				language,
					operation,
					"FEATURES_BENEFICIARY_ACCOUNT",
					featureName);
		String successMessage = MakerCheckerTools.getSuccessMessage(operation, this.makerCheckerEnabled);
		root.addElement(MessageFormat.format(Localization.getGTPString(language, successMessage), args));
		root.addElement(new BR());
		return new ElementContainer(new ClearElement(root.toString()));
	
	}

	void addNewBeneficiaryMaster(RunData data,ElementContainer root,String language, String companyAbbvName ) 
	{
		RequestParametersSet paramsAddSet = (new RequestParametersSet()).add(
					new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
							BindingCodesResourceProvider.OPERATION_ADD_FEATURES))
					.add(
							new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
									BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC))
					.add(
							new RequestParameter(TechnicalResourceProvider.COMPANY,
									SecurityUtils.encodeHTML(companyAbbvName)));

			if (GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
						GTPRequestActionBinder.getPermissionFromParameters("BankSystemFeaturesScreen", paramsAddSet),
						((GTPUser) data.getUser()).getEntities()))
			{
				Div actions = new Div();
				actions.setClass("widgetContainer portlet-list-screen-button");
				String name = Localization.getGTPString(language, "TABLE_ADD_NEW_BENEFICIARY_MASTER_FOR").concat(" ").concat(companyAbbvName);
				DojoButton addButton = new DojoButton(name);
				A anchorAdd = AnchorBuilder.newGETAnchor(addButton, "BankSystemFeaturesScreen", paramsAddSet);
				addButton.addAttribute("onClick", "location.href='" + anchorAdd.getAttribute("href") + "'");
				actions.addElement(addButton);
				root.addElement(actions);
			}
	}
	void addBeneficiaryListButton (RunData data,ElementContainer root,String language ,String companyAbbvName)
	{
		RequestParametersSet paramsAddSet = (new RequestParametersSet())
				.add(
						new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
								BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC))
				.add(
						new RequestParameter(TechnicalResourceProvider.COMPANY,
								SecurityUtils.encodeHTML(companyAbbvName)));

		if (GTPSecurityCheck.hasPermission(
				((GTPRunData) data).getUserAcl(),
					GTPRequestActionBinder.getPermissionFromParameters("BankSystemFeaturesScreen", paramsAddSet),
					((GTPUser) data.getUser()).getEntities()))
		{
			Div actions = new Div();
			actions.setClass("widgetContainer portlet-list-screen-button");
			String name = Localization.getGTPString(language, "TABLE_ADD_NEW_BENEFICIARY_MASTER_LIST").concat(" ").concat(companyAbbvName);
			DojoButton addButton = new DojoButton(name);
			A anchorAdd = AnchorBuilder.newGETAnchor(addButton, "BankSystemFeaturesScreen", paramsAddSet);
			addButton.addAttribute("onClick", "location.href='" + anchorAdd.getAttribute("href") + "'");
			actions.addElement(addButton);
			root.addElement(actions);
		}
	}
}
