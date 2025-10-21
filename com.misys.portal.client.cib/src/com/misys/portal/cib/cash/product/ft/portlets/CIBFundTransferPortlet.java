package com.misys.portal.cib.cash.product.ft.portlets;

import java.io.StringReader;
import java.math.BigDecimal;
import java.util.Arrays;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Option;
import org.apache.turbine.modules.ActionLoader;
import org.apache.ecs.html.Option;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.TurbineSecurityException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.cash.product.ft.common.FundTransfer;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cash.product.ft.common.MasterFundTransferFile;
import com.misys.portal.cash.product.ft.common.TemplateFundTransferFile;
import com.misys.portal.cash.product.ft.portlets.FundTransferPortlet;
import com.misys.portal.cib.product.se.portlets.CIBSecureEmailPortlet;
import com.misys.portal.common.ajax.actions.GetFeeAPIAction;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.GTPScreen;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.bulk.field.AmountField;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.CurrencyField;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.ReferenceIdField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.TimeField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.payee.CustomerPayeeUtil;
import com.misys.portal.common.payee.MasterPayee;
import com.misys.portal.common.payee.MasterPayeeFile;
import com.misys.portal.common.portlets.ActionPortlet;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPAuthorisation;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.security.PortalSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.services.TransactionResponseService;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.AccountUtils;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.LargeParameterData;
import com.misys.portal.common.tools.MakerCheckerTools;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterDataSet;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.ReauthTool;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.GTPMessage;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.common.widgets.dojo.data.ItemFileReadStore;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeaderFactory;
import com.misys.portal.common.widgets.dojox.grid.EnhancedDataGrid;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.bk.portlets.BulkPortlet;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.Correspondent;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.common.CrossReference;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.common.TemplateCounterparty;
import com.misys.portal.product.fb.common.FeesAndBillingUtils;
import com.misys.portal.product.ft.util.FundTransferUtils;
import com.misys.portal.product.lc.common.MasterLetterOfCreditFile;
import com.misys.portal.product.se.portlets.SecureEmailPortlet;
import com.misys.portal.product.services.ProductInitializerService;
import com.misys.portal.product.util.PayeeUtil;
import com.misys.portal.product.util.ProductTool;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.product.util.generator.TransactionIdGenerator;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.security.crypto.CryptoUtility;
import com.misys.portal.security.util.CompanySet;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.services.security.authentication.AuthenticationUtil;
import com.misys.portal.services.security.authentication.GTPAuthentication;
import com.misys.portal.services.security.authentication.GTPAuthenticationService;
import com.misys.portal.systemfeatures.common.StaticAccount;
import com.misys.portal.systemfeatures.common.UserAccountTools;
import com.misys.portal.webservices.apis.config.RestAPIConstants;

public class CIBFundTransferPortlet extends FundTransferPortlet {

	private static final Logger LOG = LoggerFactory.getLogger(CIBFundTransferPortlet.class);

	private static final String PAB_THRESHOLD_AMOUNT_EXCEEDED = "PAB_THRESHOLD_AMOUNT_EXCEEDED";

	private static final String PRE_APPROVED = "pre_approved";

	private static final String APPLICANT_ACT_PAB = "applicant_act_pab";

	private static final String PRE_APPROVED_STATUS = "pre_approved_status";
	
	private static final String IS_FROM_LOCAL_SERVICE = "is_from_local_service";

	private static final String AUTO_FORWARD_SUBMIT = "AUTO_FORWARD_SUBMIT";

	public static final String TRANSFER_DATE = "transfer_date";

	public static final String START_DATE = "start_date";

	public static final String END_DATE = "end_date";

	private static final String TODAYS_DATE = "todays_date";

	protected static final String REMITTANCE_TEXT = "remittance_details";

	protected static final String TRANSFER_PURPOSE = "transfer_purpose_list";
	
	protected static final String NON_PAB_AUTH_MESSAGE = "nonpabAuthMessage";

	private static final String ON_SUBMIT_PAB_CHANGED_MESSAGE = "ON_SUBMIT_PAB_CHANGED_MESSAGE";
	
	private static final String RECURRING_PAYMENT_ENABLED = "recurring_payment_enabled";
	
	private static final String ON_SUBMIT_PAB_TO_NON_PAB_MESSAGE = "ON_SUBMIT_PAB_TO_NON_PAB_MESSAGE";

	private static final String ON_SUBMIT_PAB_TO_NON_PAB_MESSAGE_UNSIGNED = "ON_SUBMIT_PAB_TO_NON_PAB_MESSAGE_UNSIGNED";
	
	public static String mandatory_payment_narrative_value = "false";
	
	private static final String BANK_ABBV_NAME = "bank_abbv_name";
	private static final String COMPANY_ID = "company_id";
	private static final String PRODUCT_CODE = "productcode";
	private static final String SUB_PDT_CODE = "sub_product_code";
	
	private static final String MF_SUB_PRODUCT = "MF";

	private static final String CRD_SUB_PRODUCT = "CRD";
	
	private static final String BENEFICIARY_NICKNAME_ENABLED="beneficiaryNicknameEnabled";

	private static final String ISS_DATE_UNSIGNED = "iss_date_unsigned";
	
	private static final String CUR_RESTRICTION_XSL = "currency_res";

	private static String GET_CUSTOMER_PAYEE_URL = EngineContext.getContextPath()
			+ EngineContext.getServletPath()
				+ "/screen/AjaxScreen/action/GetCustomerPayeeSearchAction";

	private static final String SQL_CHECK_BANK_EXISTENCE = "Select count(*) from "
			+ TechnicalResourceProvider.TABLE_BANK_DATA
				+ " where bank_name = ? ";

	private static final String modifiedBeneficiary = "modifiedBeneficiary";

	/**
	 * The Method creates a new FT form (standard, two modes) from scratch.
	 *
	 * @return org.apache.ecs.ElementContainer
	 * @param data org.apache.turbine.util.RunData
	 */
	public ElementContainer initiateFTFromScratch(RunData data)
	{

		data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String local_language = DefaultResourceProvider.LOCAL_LANGUAGE;
		String stroption = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
		try {
			// master object
			FundTransferFile scratchFile = new FundTransferFile();
			// set default values such as reference id, tnx_id, place of exp,
			scratchFile.defaultValues(data, BusinessCodes.N001_FT);
			// Initialize entities field TODO Verify real necessity of this entities field
			IntegerField field = (IntegerField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			Integer noOfEntity = new Integer((user.getEntities(BusinessCodes.N001_FT).size()));
			final String entityAbbvName = scratchFile.getEntity().getValue();
			if ((1 < noOfEntity) && !StringUtils.isEmpty(entityAbbvName))
			{
				noOfEntity = Integer.valueOf(1);
			}
			field.setValue(noOfEntity);
			field.setName(XML_ENTITIES_NODE);
			scratchFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
			// set list of issuing banks
			scratchFile.initializeListOfMainBanks(data, entityAbbvName);
			// now call pluggable services
			ProductInitializerService ftService = (ProductInitializerService) TurbineServices
					.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);
			String stylesheet = ftService.getStyleSheet(data, user, scratchFile);
			ftService.initialize(data, user, scratchFile);
			// Add current date to the file (could be in default values???)
			DateField currentDate = new DateField(Utils.getBankBusinessDate(data));
			scratchFile.getPresentationFields().addField(TODAYS_DATE, currentDate);
			// TODO Move to service???
			FundTransferUtils.addBaseCurCode(scratchFile, data);
			Hashtable dic = new Hashtable();
			if (operation != null)
			{
				if (!(operation.equals("SCRATCH")))
				{
					String option = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
					if ((option != null) && ((option.equals("MT101")) || (option.equals("MT103"))))
					{
						data.getParameters().setString("option", "REMITTANCE_CORP");
					}
					else if ((option != null) && ((option.equals("FI103")) || (option.equals("FI202"))))
					{
						data.getParameters().setString("option", "REMITTANCE_FI");
					}
				}
			}
			if (operation != null)
			{
				String option = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
				if (DefaultResourceProvider.getResource("FT_FR_DISPLAY") != null)
				{
					if ((option != null)
							&& ((option.equals("MT103"))
									|| (option.equals("FI103"))
										|| (option.equals("FI202"))))
					{
						String xmlBuffer = FundTransferUtils.remittancDetails(scratchFile, data);
						XMLTextField remittanceField = (XMLTextField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
						remittanceField.setValue(xmlBuffer);
						remittanceField.setName(REMITTANCE_TEXT);
						scratchFile.getPresentationFields().addField(REMITTANCE_TEXT, remittanceField);
					}
				}
			}
			if (data.getParameters().get(TechnicalResourceProvider.OPTION_CODE) != null)
			{
				String option = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
				if ((option != null) && 
						(option.equals(BindingCodesResourceProvider.OPTION_SCRATCH_DOM) 
								|| option.equals(BindingCodesResourceProvider.OPTION_SCRATCH_RTGS)))
				{
					String xmlBuffer = FundTransferUtils.transferProposalDetails(scratchFile, data);
					XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
							.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
					transferPurposeField.setValue(xmlBuffer);
					transferPurposeField.setName(TRANSFER_PURPOSE);
					scratchFile.getPresentationFields().addField(TRANSFER_PURPOSE, transferPurposeField);
				}
			}
			boolean transactionConfirmationDetailsEnable = isConfirmationDetailsEnabled(
					scratchFile.getProduct_code(),
						scratchFile.getSub_product_code(),
						BindingCodesResourceProvider.OPTION_SCRATCH,
						user);
			GTPRunData rundata = (GTPRunData) data;
			setGppFeeConfigDetails(rundata,scratchFile,dic);
			dic.put("transaction_confirmation_details_enable", transactionConfirmationDetailsEnable);
			dic.put("user_language", language);
			dic.put("local_language", local_language);
			dic.put("option_for_app_date", "SCRATCH");
			dic.put(
					TechnicalResourceProvider.IS_MULTIBANK,
						GTPSecurity.isGroupCustomer(user) ? BusinessCodes.N034_YES
								: BusinessCodes.N034_NO);
			dic.put("nicknameEnabled", DefaultResourceProvider.NICKNAME_ENABLED);
			dic.put(BENEFICIARY_NICKNAME_ENABLED, DefaultResourceProvider.BENEFICIARY_NICKNAME_ENABLED);
			
			// TODO Move out??? E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);
			// Make payment narrative mandatory if issuing bank is defined in client.properties file
			String issuingBank = scratchFile.getIssuing_Bank().getAbbv_name().getValue();

			String currency_restriction_value = Boolean.toString(Utils.hasCrossCurrencyRestriction(issuingBank));
			StringField cur_restriction_field = (StringField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			cur_restriction_field.setValue(currency_restriction_value);
			cur_restriction_field.setName(CUR_RESTRICTION_XSL);
			scratchFile.getPresentationFields().addField(CUR_RESTRICTION_XSL, cur_restriction_field);
			// since it is a single FT there is no question of not having amount access,
			// this property is only set to false in case of payroll child FT, and payroll
			// amount permission is removed fromt the user.
			scratchFile.getPresentationFields()
					.addField(BulkPortlet.AMOUNT_ACCESS, new StringField(Boolean.toString(true)));
			// return result
			if ((stroption != null) && ((stroption.equals("BUY_MF") || stroption.equals("SELL_MF")
					|| stroption.equals("SCRATCHL_MF")))) {
				ReferenceIdField refIDMF = scratchFile.getFundTransfer().getRef_id();
				String strVal = refIDMF.getStringValue();
				String strVAlue = strVal.replace("FT", MF_SUB_PRODUCT);
				refIDMF.setValue(strVAlue);
				scratchFile.getFundTransfer().setRef_id(refIDMF);
			}
			return ProductTool.parseToECS(scratchFile, data, stylesheet, dic);
		}
		catch (GTPBusinessValidationException e)
		{
			return new GTPMessage(language, e.getMessageKey(), e.getMessageArgs());
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(((GTPUser) data.getUser()).getLanguage(), RETRIEVE_ERROR_MSG);
		}
	
	}
	private void setGppFeeConfigDetails(GTPRunData rundata,FundTransferFile scratchFile,Hashtable dic) {
		rundata.getParameters().setString(BANK_ABBV_NAME, scratchFile.getIssuing_Bank().getAbbv_name().toString());
		rundata.getParameters().setString(COMPANY_ID, scratchFile.getCompany_id().toString());
		rundata.getParameters().setString(PRODUCT_CODE, scratchFile.getProduct_code().toString());
		rundata.getParameters().setString(SUB_PDT_CODE, scratchFile.getSub_product_code().toString());
		String subProductCode = scratchFile.getSub_product_code().toString();
		if ((BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode) ||
				BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode) ||
				BusinessCodes.N047_MT103.equals(subProductCode) ||
				BusinessCodes.N047_HK_RTGS.equals(subProductCode))) {
		String[] feeConfigDetails;
		try {
			feeConfigDetails = (Utils.getFeeConfigValues(rundata)).split("_");
			if(feeConfigDetails.length > 1) {
				dic.put("gpp_payment_flag", "true");
				dic.put("gpp_fee_config_cur_code",feeConfigDetails[1]);
				dic.put("gpp_fee_config_amt",feeConfigDetails[2]);
				} else {
					dic.put("gpp_payment_flag", "false");
					dic.put("gpp_fee_config_cur_code","");
					dic.put("gpp_fee_config_amt","");	
				}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			LOG.error("", e);		}

		}
		
	}
	/**
	 * The Method creates a form based on a pending (draft/unsigned) file (initiation): retrieve file, if
	 * necessary compute org fields, choose the right stylesheet and return result.
	 *
	 * @return org.apache.ecs.ElementContainer
	 * @param data org.apache.turbine.util.RunData
	 */
	public ElementContainer openPendingFT(RunData data)
	{

		// user context
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String localLanguage = DefaultResourceProvider.LOCAL_LANGUAGE;
		// parameters
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String referenceId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID);
		String tnxType = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String productCode = ProductFactory.getProductCode(referenceId);
		String strMFvalue = null;
		strMFvalue = referenceId.substring(0, 2);
		String parentRefId = data.getParameters()
				.getString(TechnicalResourceProvider.PARENT_REFERENCE_ID);
		// new Financing Request file
		FundTransferFile pendingFile = new FundTransferFile();
		DateField beneficiaryLastModifiedDate = null;
		// message field
		StringField message = (StringField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_STRING);
		StaticAccount masterBeneficiary = new StaticAccount();
		String serverMessage = "";
		final Hashtable dic = new Hashtable();
		dic.put("user_language", language);
		dic.put("local_language", localLanguage);
		dic.put(
				TechnicalResourceProvider.IS_MULTIBANK,
					GTPSecurity.isGroupCustomer(user) ? BusinessCodes.N034_YES : BusinessCodes.N034_NO);
		dic.put("nicknameEnabled", DefaultResourceProvider.NICKNAME_ENABLED);
		dic.put(BENEFICIARY_NICKNAME_ENABLED, DefaultResourceProvider.BENEFICIARY_NICKNAME_ENABLED);
		
		try
		{
			// Special Case, as Cheque book request belong to Fundtransfer module , but is a request and
			// its a secure email product , redirect the control to respective portlet(SE) when opened
			// from pending to show the details
			if (productCode.equalsIgnoreCase(BusinessCodes.N001_SE))
			{
				CIBSecureEmailPortlet sePortlet = (CIBSecureEmailPortlet) Class
						.forName(TechnicalResourceProvider.CLASS_SECUREEMAIL_PORTLET)
						.newInstance();
				return sePortlet.openPendingSE(data);
			}
			// retrieve pending file.
			pendingFile.retrieveFileFromTnx(referenceId, tnxId);
			// Changes to Get the Mode for Mutal Funds - MF
			String strMFMode = null;

			if (strMFvalue.equalsIgnoreCase(MF_SUB_PRODUCT)) {
				strMFMode = pendingFile.getFundTransfer().getObjectData().getField("mf_mode").getStringValue();
				data.getParameters().remove("option");
				data.getParameters().add("option", strMFMode + "_" + MF_SUB_PRODUCT);
			}
			String subTnxTypeCode = pendingFile.getSub_tnx_type_code().toString();
			// For BP and DDA setPayeeRegistrationDetails for both modes (DRAFT and UNSIGNED)
			String subProductCode = pendingFile.getSub_product_code().toString();
			if ((BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode) ||
					BusinessCodes.N047_THIRD_PARTY_TRANSFER.equals(subProductCode) ||
					BusinessCodes.N047_MT103.equals(subProductCode) ||
					BusinessCodes.N047_HK_RTGS.equals(subProductCode))
					&& pendingFile.getProduct().getObjectData().contains("payment_fee_details")
					&& StringUtils.isNotBlank(pendingFile.getProduct().getObjectData().getField("payment_fee_details").getStringValue())
					&& BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
			{
				JSONObject paymentFeeDetails =  new JSONObject(pendingFile.getProduct().getObjectData().getField("payment_fee_details").getStringValue());
				XMLTextField field = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				field.setValue(Utils.getPaymentFeesXml(paymentFeeDetails, language));
				field.setName("payment_fee_details");
				pendingFile.getPresentationFields().addField("payment_fee_details", field);
			}
			
			if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode)
					&& BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
			{
				// Validate file
				try
				{
					Map<String, Object> context = new HashMap<String, Object>();
					context.put(TechnicalResourceProvider.USER, data.getUser());
					context.put(TechnicalResourceProvider.RUNDATA_ENVIRONMENT_PROPERTY, data);
					Set<String> paramKeys = data.getParameters().keySet();
					for (String key : paramKeys)
					{
						context.put(key, data.getParameters().getObject(key));
					}
					pendingFile.validateContext(context);
				}
				catch (GTPBusinessValidationException e)
				{
					// Populate error message from the exception
					ElementContainer root = new ElementContainer();
					root.addElement(e.getMessageFromKey(user.getLanguage()));
					return root;
				}
			}
			pendingFile.preparePresentationFields(data);
			StringField parentReferenceIdField = (StringField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			parentReferenceIdField.setValue(parentRefId);
			parentReferenceIdField.setName(FB_REF_ID);
			pendingFile.getPresentationFields().addField(FB_REF_ID, parentReferenceIdField);
			// Service to pick stylesheet
			ProductInitializerService ftService = (ProductInitializerService) TurbineServices
					.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);
			if (StringUtils.isNotEmpty(subProductCode)
					&& BusinessCodes.N047_BANKB.equalsIgnoreCase(subProductCode))
			{
				ElementContainer ec = FeesAndBillingUtils
						.getInvoiceDetails(parentRefId, data, language, pendingFile);
				if (ec != null)
				{
					return ec;
				}
			}
			// Validations for PAB check if the transaction has a regular beneficiary
			String pre_approved = (StringField) pendingFile.getProduct()
					.getObjectData()
					.getField(PRE_APPROVED) == null
							? null
							: ((StringField) pendingFile.getProduct()
									.getObjectData()
									.getField(PRE_APPROVED)).getValue();
			String pre_approved_status = (StringField) pendingFile.getProduct()
					.getObjectData()
					.getField(PRE_APPROVED_STATUS) == null
							? null
							: ((StringField) pendingFile.getProduct()
									.getObjectData()
									.getField(PRE_APPROVED_STATUS)).getValue();
			DateField pre_approved_dttm = ((DateField) pendingFile.getProduct()
					.getObjectData()
					.getField("pre_approved_dttm"));
			// Retrieve the stored beneficiary modification date time from the
			// transaction file
			String is_from_local_service = (StringField) pendingFile.getProduct()
					.getObjectData()
					.getField(IS_FROM_LOCAL_SERVICE) == null ? null
							: ((StringField) pendingFile.getProduct()
									.getObjectData()
									.getField(IS_FROM_LOCAL_SERVICE)).getValue();
			
			List<Counterparty> counterpartyList = pendingFile.getListOfCounterparties();
			String name;
			if (!subProductCode.equals(BusinessCodes.N047_INTERNAL_TRANSFER)
					&& !subProductCode.equals(BusinessCodes.N047_BILLP)
						&& !subProductCode.equals(BusinessCodes.N047_BILLS)
						&& !BusinessCodes.N047_BANKB.equals(subProductCode))
			{
				for (Counterparty curCounterparty : counterpartyList)
				{
					name = curCounterparty.counterparty_name.toString();
					if ((name != null) && !name.equals(""))
					{
						// check if user has access to regular beneficiary
						if (((pre_approved_status == null)
								|| "".equals(pre_approved_status)
									|| pre_approved_status.equals("N"))
								&& !GTPSecurityCheck.hasPermission(
										Utils.getUserACL(data),
											PermissionsResourceProvider.FT_REGULAR_BENEFICIARY_ACCESS,
											Utils.getUserEntities(data)))
						{
							return new GTPMessage(language, "NO_REGULAR_BENEFICIARY_ACCESS", null);
						}
						else
						{
							BulkReferencesSet referencesSet = new BulkReferencesSet();
							if (pre_approved != null) {								
								// retrieve master beneficiary details
								referencesSet.add(new BulkReference("account_id", pre_approved));
								masterBeneficiary.retrieveFromDB(referencesSet);
							} else {
								if (!Arrays.asList(BusinessCodes.N015_PENDING_VERIFY,
										BusinessCodes.N015_PENDING_SEND,
										BusinessCodes.N015_PENDING_AUTHORISE).contains(pendingFile.getSub_tnx_stat_code().getStringValue())) {									
									String accountNo = counterpartyList.get(0).getCounterparty_act_no().toString();
									referencesSet.add(new BulkReference("counterparty_name", name));
									try {
										masterBeneficiary.retrieveByAccountNumber(accountNo, name, user.getCompanyId());
									} catch (Exception e) {
										LOG.error("Error while fetching account id", e);
									}
								}
							}
							// Get the last date of modification of the beneficiary
							beneficiaryLastModifiedDate = masterBeneficiary.getModified_dttm();
						}
					}
				}
				if(!validatePABtoNONPAB(user, pendingFile)) {
					
					if(BindingCodesResourceProvider.MODE_DRAFT.equals(mode)) {
						serverMessage = Localization.getGTPString(language, ON_SUBMIT_PAB_TO_NON_PAB_MESSAGE);
						FundTransferUtils.setBeneChangedAndNoLongerValidFields(pendingFile, serverMessage);
					}
					else if (BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
					{
						ObjectData theObj = pendingFile.getProduct().getObjectData();
						Counterparty beneficiary = pendingFile.getListOfCounterparties().get(0);
						serverMessage = Localization.getGTPString(language, ON_SUBMIT_PAB_TO_NON_PAB_MESSAGE_UNSIGNED);
						FundTransferUtils.setBeneChangedFields(pendingFile,serverMessage);
						FundTransferUtils.setBeneChangedFieldsForViewMode(theObj, masterBeneficiary, beneficiary);
					}
				
				}
			}
			IntegerField field = (IntegerField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			field.setValue(
					new Integer((((GTPUser) data.getUser()).getEntities(BusinessCodes.N001_FT).size())));
			field.setName(XML_ENTITIES_NODE);
			pendingFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
			
			
			GTPRunData rundata = (GTPRunData) data;
			//setGppFeeConfigDetails(rundata,pendingFile,dic);
			// check if beneficiary entry exists, beneficiary id is not
			// null.
			if (StringUtils.isNotEmpty(pre_approved)
					&& (masterBeneficiary.getAccount_id().getValue() == null))
			{
				FundTransferUtils.setBeneChangedAndNoLongerValidFields(pendingFile, Localization.getGTPString(language, "ON_SUBMIT_PAB_DELETED_MESSAGE"));
			}
			// check if beneficiary details have been changed, compare dates.
			String pre_approved_value = pre_approved != null ? pre_approved : pre_approved_status;
			if (FundTransferUtils.hasBeneChanged(beneficiaryLastModifiedDate, pre_approved_value, pre_approved_dttm))
			{
				ObjectData theObj = pendingFile.getProduct().getObjectData();

				// refresh transaction with new details of beneficiary
				Counterparty beneficiary = pendingFile.getListOfCounterparties().get(0);
				
				if(BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
				{
					FundTransferUtils.setBeneChangedFieldsForDraftMode(
							language,
								pendingFile,
								masterBeneficiary,
								theObj);
				}
				else if (BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
				{
					FundTransferUtils.setBeneChangedFields(pendingFile, Localization.getGTPString(language, ON_SUBMIT_PAB_CHANGED_MESSAGE));
					FundTransferUtils.setBeneChangedFieldsForViewMode(theObj, masterBeneficiary, beneficiary);
				}
			}
			if (BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
			{
				if(is_from_local_service!=null && is_from_local_service.equals("Y") && !DefaultResourceProvider.EDITABLE_ENABLE)
				{
					dic.put("is_from_local_service",is_from_local_service);
					dic.put("displaymode", "view");
				}
				else
				{
					 dic.put("is_from_local_service",BusinessCodes.N034_NO);
					 dic.put("displaymode", "edit");
				}
				
				dic.put("mode", BindingCodesResourceProvider.MODE_DRAFT);
				//for recurring payments
				if ((tnxType != null) && BusinessCodes.N002_CANCEL.equals(tnxType) 
						 && (BusinessCodes.N003_TERMINATE.equals(subTnxTypeCode)))
					{
						data.getParameters().setString(TechnicalResourceProvider.OPTION_CODE,
						BindingCodesResourceProvider.OPTION_TERMINATE);
					}
					
				pendingFile.initializeListOfMainBanks(data);
				FundTransferUtils.setClearingCodesAndIbanCodes(pendingFile);
				// check if beneficiary entry exists, beneficiary id is not null.
				if (!BusinessCodes.N047_BANKB.equalsIgnoreCase(subProductCode)
						&& StringUtils.isNotEmpty(pre_approved)
							&& (masterBeneficiary.getAccount_id().getValue() == null))
				{
					serverMessage = Localization.getGTPString(language, "ON_SUBMIT_PAB_DELETED_MESSAGE");
					// clear counterparties details
					pendingFile.getListOfCounterparties().clear();
					message.setValue(serverMessage);
					message.setName("message");
					pendingFile.getPresentationFields().addField("message", message);
					String stylesheet = ftService.getStyleSheet(data, user, pendingFile);
					return ProductTool.parseToECS(pendingFile, data, stylesheet, dic);
				}
			}
			else if (BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
			{
				// Set the displaymode to view, to switch the XSLT to view mode
				dic.put("displaymode", "view");
				dic.put("mode", BindingCodesResourceProvider.MODE_UNSIGNED);
				StringField issDateUnsingnedField = (StringField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_STRING);
				String issDateUnsingned = ConvertTools
						.timestampToDateString(pendingFile.getFundTransfer().getIss_date().getValue(),language);
				issDateUnsingnedField.setValue(issDateUnsingned);
				pendingFile.getPresentationFields().addField(ISS_DATE_UNSIGNED, issDateUnsingnedField);
				pendingFile.prepareCustomerReferencesPresentationFields(data);
				// For cancel post dated transaction option mode set to cancel
				if ((tnxType != null) && BusinessCodes.N002_CANCEL.equals(tnxType))
				{
					if (BusinessCodes.N003_TERMINATE.equals(subTnxTypeCode))
					{
						dic.put("optionmode", BindingCodesResourceProvider.OPTION_TERMINATE);
						data.getParameters().setString(TechnicalResourceProvider.OPTION_CODE,
								BindingCodesResourceProvider.OPTION_TERMINATE);
					}
					else
					{
						dic.put("optionmode", BindingCodesResourceProvider.OPTION_CANCEL);
					}
				}
				// check if beneficiary entry exists, beneficiary id is not null.
				if (!BusinessCodes.N047_BANKB.equalsIgnoreCase(subProductCode)
						&& StringUtils.isNotEmpty(pre_approved)
							&& (masterBeneficiary.getAccount_id().getValue() == null))
				{
					serverMessage = Localization.getGTPString(language, "ON_SUBMIT_PAB_DELETED_MESSAGE");
					message.setValue(serverMessage);
					message.setName("message");
					pendingFile.getPresentationFields().addField("message", message);
					String stylesheet = ftService.getStyleSheet(data, user, pendingFile);
					return ProductTool.parseToECS(pendingFile, data, stylesheet, dic);
				}
				if ((!BusinessCodes.N047_INTERNAL_TRANSFER
						.equals(pendingFile.getSub_product_code().getValue())
						&& (!BusinessCodes.N047_THIRD_PARTY_TRANSFER
								.equals(pendingFile.getSub_product_code().getValue()))
						&& (!BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER
								.equals(pendingFile.getSub_product_code().getValue()))
						&& (!BusinessCodes.N047_HK_RTGS
								.equals(pendingFile.getSub_product_code().getValue()))
							&& (!BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER
								.equals(pendingFile.getSub_product_code().getValue()))
							&& (!BusinessCodes.N047_DOMESTIC_TRANSFER
									.equals(pendingFile.getSub_product_code().getValue()))
							&& !MF_SUB_PRODUCT.equals(pendingFile.getSub_product_code().getValue())
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_MT101))
							&& (!BusinessCodes.N047_HVPS
									.equals(pendingFile.getSub_product_code().getValue()))
							&& (!BusinessCodes.N047_HVXB
									.equals(pendingFile.getSub_product_code().getValue()))
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_MT103))
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_FI202))
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_FI103))
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_BILLP))
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_BILLS))
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_PICO))
							&& (!pendingFile.getSub_product_code()
									.getValue()
									.equals(BusinessCodes.N047_PIDD))
							&& (!pendingFile.getSub_product_code()
											.getValue()
											.equals(CRD_SUB_PRODUCT)))
						&& !checkBankDataExistence(
								masterBeneficiary.getBank_name(),
									masterBeneficiary.getBank_iso_code()))
				{
					serverMessage = Localization
							.getGTPString(language, "ON_SUBMIT_BENE_BANKDATA_DELETED_MESSAGE");
					message.setValue(serverMessage);
					message.setName("message");
					pendingFile.getPresentationFields().addField("message", message);
					String stylesheet = ftService.getStyleSheet(data, user, pendingFile);
					return ProductTool.parseToECS(pendingFile, data, stylesheet, dic);
				}
			}
			String stylesheet = null;
			if (BusinessCodes.N002_AMEND.equals(tnxType))
			{
				if (BindingCodesResourceProvider.OPTION_DDA.equals(subProductCode))
				{
					// In Case of amendment: compute org fields retrieve previous accepted transaction to
					// compare values
					FundTransferFile previousFile = new FundTransferFile();
					String previousTnxId = pendingFile.previousAcceptedTnx();
					// retrieve values from previous file
					previousFile.retrieveFileFromTnx(referenceId, previousTnxId);
					XMLTextField yfield = (XMLTextField) BulkFieldFactory
							.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
					yfield.setValue(
							Utils.cutXMLHeader(
									previousFile.toXML(((GTPUser) data.getUser()).getLanguage())));
					yfield.setName(TechnicalResourceProvider.ORG_PREVIOUS_FILE);
					pendingFile.getPresentationFields()
							.addField(TechnicalResourceProvider.ORG_PREVIOUS_FILE, yfield);
				}
			}
			// check if beneficiary details have been changed, compare dates.
			if (FundTransferUtils.hasBeneChanged(beneficiaryLastModifiedDate, pre_approved, pre_approved_dttm))
			{
				StringField modifiedBeneMessage = (StringField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_STRING);
				String modifiedBene = BusinessCodes.N034_NO;
				if (BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
				{
					modifiedBene = BusinessCodes.N034_YES;
					modifiedBeneMessage.setName(modifiedBeneficiary);
					modifiedBeneMessage.setValue(modifiedBene);
					pendingFile.getPresentationFields()
							.addField(modifiedBeneficiary, modifiedBeneMessage);
					serverMessage = Localization.getGTPString(language, ON_SUBMIT_PAB_CHANGED_MESSAGE);
				}
				else
				{
					serverMessage = Localization
							.getGTPString(language, "ON_SUBMIT_PAB_CHANGED_MESSAGE_DRAFT");
				}
				
			}
			if ((BusinessCodes.N047_MT103.equals(pendingFile.getSub_product_code().getValue())
					|| BusinessCodes.N047_MT101.equals(pendingFile.getSub_product_code().getValue())
					|| BusinessCodes.N047_FI103.equals(pendingFile.getSub_product_code().getValue())
						|| BusinessCodes.N047_FI202.equals(pendingFile.getSub_product_code().getValue()))
					&& ((DefaultResourceProvider.getResource("FT_FR_DISPLAY") != null)))
			{
				String xmlBuffer = FundTransferUtils.remittancDetails(pendingFile, data);
				XMLTextField remittanceField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				remittanceField.setValue(xmlBuffer);
				remittanceField.setName(REMITTANCE_TEXT);
				pendingFile.getPresentationFields().addField(REMITTANCE_TEXT, remittanceField);
			}
			if (BusinessCodes.N047_DOMESTIC_TRANSFER
					.equals(pendingFile.getSub_product_code().getValue()) 
					|| BusinessCodes.N047_HK_RTGS.equals(pendingFile.getSub_product_code().getValue()))
			{
				String xmlBuffer = FundTransferUtils.transferProposalDetails(pendingFile, data);
				XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
						.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				transferPurposeField.setValue(xmlBuffer);
				transferPurposeField.setName(TRANSFER_PURPOSE);
				pendingFile.getPresentationFields().addField(TRANSFER_PURPOSE, transferPurposeField);
			}
			message.setValue(serverMessage);
			message.setName("message");
			pendingFile.getPresentationFields().addField("message", message);
			ftService.initialize(data, user, pendingFile);
			stylesheet = ftService.getStyleSheet(data, user, pendingFile);
			boolean transactionConfirmationDetailsEnable = isConfirmationDetailsEnabled(
					pendingFile.getProduct_code(),
						pendingFile.getSub_product_code(),
						mode,
						user);
			dic.put("transaction_confirmation_details_enable", transactionConfirmationDetailsEnable);
			dic.put(BENEFICIARY_NICKNAME_ENABLED, DefaultResourceProvider.BENEFICIARY_NICKNAME_ENABLED);
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);
			// Encrypt the applicant reference in the transaction
			pendingFile.buildEncryptedApplicantReferenceIntoRequest();
			//START - MPG-2217 - Added  below code for making payment narrative mandatory property true. 
			String issuingBank = pendingFile.getIssuing_Bank().getAbbv_name().getStringValue();
			 		
			//Enabling currency restriction for drafts
			String currency_restriction_value = Boolean.toString(Utils.hasCrossCurrencyRestriction(issuingBank));
			StringField cur_restriction_field = (StringField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			cur_restriction_field.setValue(currency_restriction_value);
			cur_restriction_field.setName(CUR_RESTRICTION_XSL);
			pendingFile.getPresentationFields().addField(CUR_RESTRICTION_XSL, cur_restriction_field);
			
			//END - MPG-2217 - Added  below code for making payment narrative mandatory property true.
			// since it is a single FT there is no question of not having amount access,
			// this property is only set to false in case of payroll child FT, and payroll
			// amount permission is removed fromt the user.
			pendingFile.getPresentationFields().addField(BulkPortlet.AMOUNT_ACCESS,
					new StringField(Boolean.toString(true)));
			return ProductTool.parseToECS(pendingFile, data, stylesheet, dic);
		}
		catch (GTPBusinessValidationException e)
		{
			return new GTPMessage(language, e.getMessageKey(), e.getMessageArgs());
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(language, RETRIEVE_ERROR_MSG);
		}
		catch (Exception e)
		{
			GTPException gtpException = new GTPException(e);
			return gtpException.toECS(language, RETRIEVE_ERROR_MSG);
		}
		
	}
	
	/**
	 * Save a FT as Draft Creation date: (09/12/2000 03:17:06)
	 */
	public ConcreteElement saveFT(RunData data)
	{

		GTPUser user = (GTPUser) data.getUser();
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String refId = data.getParameters().getString(TechnicalResourceProvider.PARENT_REFERENCE_ID);
		// Get the document data
		String xmlString;
		// Decrypt the data if cryptography enabled
		try
		{
			xmlString = Crypto.decrypt(data);
		}
		catch (DataBackendException de)
		{
			return new GTPException(de).toECS(user.getLanguage(), RETRIEVE_ERROR_MSG);
		}
		catch (TurbineSecurityException te)
		{
			return new GTPException(te).toECS(user.getLanguage(), RETRIEVE_ERROR_MSG);
		}
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String language = user.getLanguage();
		FundTransferFile theFile = null;
		String key = null;
		try
		{
			// Instantiate the File
			theFile = new FundTransferFile(xmlString, user.getLanguage());
			// Add the key in the list
			key = TransactionResponseService.getTransactionService().lockResponse(user, theFile);
			theFile.populateAttachments(data.getParameters().get("attids"));
			String subProductCodeMF = data.getParameters().getString("subproductcode");
			if ((subProductCodeMF != null) && ((subProductCodeMF.equals("MF") ))) {
				ReferenceIdField refIDMF = theFile.getFundTransfer().getRef_id();
				String strVal = refIDMF.getStringValue();
				String strVAlue = strVal.replace("FT", MF_SUB_PRODUCT);
				refIDMF.setValue(strVAlue);
				theFile.getFundTransfer().setRef_id(refIDMF);
			}

			// Start this Change is made for Edit Future Payment Transaction Modification
			try {
				if (theFile.getTnx_stat_code().toString().equals(BusinessCodes.N004_UNCONTROLLED)
						&& theFile.getSub_tnx_stat_code().toString().equals(BusinessCodes.N015_POST_DATED)) {
					// theProduct.getProd_stat_code().setValue(BusinessCodes.N005_INPROGRESS);
					theFile.getRelease_dttm().setValue(null);
					theFile.getRelease_user_id().setValue(null);
				}
			} catch (Exception e) {
				LOG.info("Future Payment Error" + e.toString());
			}

			// End Change is made for Edit Future Payment Transaction Modification

			// Set the company id and the company abbreviated name
			theFile.getCompany_id().setValue(user.getCompanyId());
			theFile.getCompany_name().setValue(user.getCompany_abbv_name());
			// TODO Check if the Charging Account has been modified
			String subProductCode = theFile.getSub_product_code().getValue();
			// persisting cross reference for bank invoice with fund transfer
			if (BusinessCodes.N047_BANKB.equals(subProductCode))
			{
				CrossReference crossRef = new CrossReference();
				crossRef.getRef_id().setValue(refId);
				crossRef.getChild_ref_id().setValue(theFile.getRef_id().getStringValue());
				crossRef.getChild_tnx_id().setValue(theFile.getTnx_id().getStringValue());
				crossRef.getProduct_code().setValue(BusinessCodes.N001_FB);
				crossRef.getChild_product_code().setValue(BusinessCodes.N001_FT);
				crossRef.getType_code().setValue(BusinessCodes.N043_ACTION_REQUIRED);
				theFile.getCrossReferences().add(crossRef);
			}
			if (BusinessCodes.N047_MT103.equals(subProductCode)
					|| BusinessCodes.N047_MT101.equals(subProductCode)
						|| BusinessCodes.N047_FI103.equals(subProductCode)
						|| BusinessCodes.N047_FI202.equals(subProductCode))
			{
				if (theFile.getProduct().getObjectData().getField("charge_act_no") != null)
				{
					String chargeAct = theFile.getProduct()
							.getObjectData()
							.getField("charge_act_no")
							.getStringValue();
					if (StringUtils.isNotEmpty(chargeAct)
							&& !validateChargeAccounts(data, theFile, chargeAct))
					{
						return new ElementContainer(new ClearElement(Localization
								.getGTPString(language, "ERROR_MSG_CHARGE_ACCOUNT_MODIFIED")));
					}
				}
			}
			// Check if the user is the owner of the file
			if (!GTPSecurityCheck.checkProductContext(theFile, data))
			{
				throw new GTPException(data,
						"Security Exception, Save FT, ref_id=" + theFile.getRef_id());
			}
			// Security Checks
			if (!PortalSecurityCheck.validate(theFile, data))
			{
				throw new GTPException(data,
						"Security Exception, Save FT, ref_id=" + theFile.getRef_id());
			}
			// check if the transaction status has changed
			TimeField oldCtlDate = (TimeField) theFile.getProduct()
					.getObjectData()
					.getField("old_ctl_dttm");
			if ((oldCtlDate != null)
					&& (!GTPSecurityCheck.checkTransactionContext(data, theFile, oldCtlDate.getValue())))
			{
				return (new GTPException(data,
						"The file status has changed, you should refresh your transaction details."))
								.toECS(
										((GTPUser) data.getUser()).getLanguage(),
											"ERROR_MSG_PRODUCTFILE_SYNCHRONISATION");
			}
			if (GTPSecurityCheck.isReauthenticationEnabled(true))
			{
				String reAuthType = GTPSecurityCheck.getReAuthType(
						user,
							GTPAuthenticationService.ACTION_SAVE_TNX,
							ReauthTool.getReAuthConfigParams(theFile, tnxTypeCode));
				if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType))
				{
					// String eSignField1 = Utils.trimAmount(theFile.getAmt().getStringValue()); String
					// eSignField2 = null;
					GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(
							data,
								user,
								GTPSecurity.getReAuthCredentials(data, theFile),
								reAuthType);
					if (!authentication.isAuthenticated())
					{
						// Setup theFile
						if (theFile.getTnx_type_code().getValue() == null)
						{
							theFile.getTnx_type_code()
									.setValue(
											data.getParameters()
													.getString(
															TechnicalResourceProvider.TRANSACTION_TYPE_CODE));
						}
						theFile.initializeListOfMainBanks(data);
						IntegerField field = (IntegerField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
						field.setValue(new Integer((user.getEntities(BusinessCodes.N001_FT).size())));
						field.setName(XML_ENTITIES_NODE);
						theFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
						ProductInitializerService ftService = (ProductInitializerService) TurbineServices
								.getInstance()
								.getService(ProductInitializerService.SERVICE_NAME);
						String stylesheet = ftService.getStyleSheet(data, user, theFile);
						return getFailedReauthenticationContent(
								data,
									theFile,
									stylesheet,
									authentication.getMessage());
					}
				}
			}
			DateField beneficiaryLastModifiedDate = null;
			StaticAccount masterBeneficiary = new StaticAccount();
			String pre_approved = (StringField) theFile.getProduct()
					.getObjectData()
					.getField(PRE_APPROVED) == null ? null
							: ((StringField) theFile.getProduct().getObjectData().getField(PRE_APPROVED))
									.getValue();
			// retrieve master beneficiary details
			BulkReferencesSet referencesSet = new BulkReferencesSet();
			referencesSet.add(new BulkReference("account_id", pre_approved));
			masterBeneficiary.retrieveFromDB(referencesSet);
			// Get the last date of modification of the beneficiary
			beneficiaryLastModifiedDate = masterBeneficiary.getModified_dttm();
			// save as incomplete draft
			theFile.getFundTransfer().getSub_tnx_stat_code().setValue(BusinessCodes.N015_DRAFT);
			ObjectData theObjData = theFile.getProduct().getObjectData();
			if (((beneficiaryLastModifiedDate != null) && !beneficiaryLastModifiedDate.isNull())
					&& BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
			{
				theObjData.addField("pre_approved_dttm", beneficiaryLastModifiedDate);
			}
			theFile.getTnx_val_date().setValue(theFile.getFundTransfer().getIss_date().getValue());
			// Save the ProductFile into the database
			theFile.saveFile(
					new GTPAuthorisation(true),
						BusinessCodes.N001_FT,
						BindingCodesResourceProvider.OPERATION_SAVE,
						mode,
						data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE),
						user);
			// Populate tnx to the interfaces framework
			data.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE, theFile);
			// Output message
			return new GTPMessage(data, theFile, BusinessCodes.N019_ACKNOWLEGMENT);
		}
		catch (GTPBusinessValidationException e)
		{
			return new GTPMessage(language, e.getMessageKey(), e.getMessageArgs());
		}
		catch (GTPException gtpException)
		{
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		}
		finally
		{
			// Remove the key from the list
			TransactionResponseService.getTransactionService().unlockResponse(key);
		}
		
	}
	
	/**
	 * Submit a FT. The method checks user's rights and if user isn't authorised the transaction is saved
	 * as uncontrolled else it's send to the bank. The FT is exported to a disk file (depending on
	 * configuration). Creation date: (09/12/2000 03:17:06)
	 * @throws GTPException 
	 */
	public ConcreteElement submitFT(RunData data) throws GTPException
	{

		GTPUser user = (GTPUser) data.getUser();
		String refId = data.getParameters().getString(TechnicalResourceProvider.PARENT_REFERENCE_ID);
		int ftCount = FeesAndBillingUtils.getFtCountForInvoice(refId);
		if (ftCount > 0)
		{
			Object[] args =
			{ data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID) };
			return new ElementContainer(new ClearElement(Localization
					.getFormattedString(user.getLanguage(), "BANK_INVOICE_PAYMENT_IN_ACTION", args)));
		}
		// Get the document data
		String xmlString;
		// Decrypt the data if cryptography enabled
		try
		{
			xmlString = Crypto.decrypt(data);
		}
		catch (DataBackendException de)
		{
			return new GTPException(de).toECS(user.getLanguage(), RETRIEVE_ERROR_MSG);
		}
		catch (TurbineSecurityException te)
		{
			return new GTPException(te).toECS(user.getLanguage(), RETRIEVE_ERROR_MSG);
		}
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String language = user.getLanguage();
		DateField beneficiaryLastModifiedDate = null;
		CurrencyField thresholdCurCode = null;
		AmountField thresholdAmt = null;
		// message field
		StringField message = (StringField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_STRING);
		StaticAccount masterBeneficiary = new StaticAccount();
		String serverMessage = "";
		String bank_abbv_name = null;
		FundTransferFile theFile = null;
		String key=null;
		try
		{
			theFile = (FundTransferFile) ProductFactory
					.newTransactionProductFile(BusinessCodes.N001_FT, xmlString, language, mode);
			// Add the key in the list
			key = TransactionResponseService.getTransactionService().lockResponse(user, theFile);
			String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
			if (!(channel != null && channel.equals(RestAPIConstants.REST_API_CHANNEL))){
				// Resets the FX rate related data from DB again, discarding data from client side
				FundTransferUtils.resetFXRates(data, theFile, language);

			}
      	StringField issDateUnsingnedField = (StringField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			String issDateUnsingned = ConvertTools
					.timestampToDateString(theFile.getFundTransfer().getIss_date().getValue());
			issDateUnsingnedField.setValue(issDateUnsingned);
			theFile.getPresentationFields().addField(ISS_DATE_UNSIGNED, issDateUnsingnedField);
			
			if (GTPSecurity.isGroupCustomer(user))
			{
				bank_abbv_name = theFile.getIssuing_Bank().getAbbv_name().getStringValue();
			}
			else
			{
				bank_abbv_name = GTPSecurity.getCompany(
						GTPSecurity.getCompany(((GTPUser) data.getUser()).getCompanyId()).getOwner_id())
						.getAbbv_name();
			}
			// Makes the default init
			ProductInitializerService ftService = (ProductInitializerService) TurbineServices
					.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);
			FundTransfer theProduct = theFile.getFundTransfer();

			// Start this Change is made for Edit Future Payment Transaction Modification
			try {
				if (theProduct.getTnx_stat_code().toString().equals(BusinessCodes.N004_UNCONTROLLED)
						&& theProduct.getSub_tnx_stat_code().toString().equals(BusinessCodes.N015_POST_DATED)) {
					// theProduct.getProd_stat_code().setValue(BusinessCodes.N005_INPROGRESS);
					theProduct.getRelease_dttm().setValue(null);
					theProduct.getRelease_user_id().setValue(null);
				}
			} catch (Exception e) {
				LOG.info("Future Payment Error" + e.toString());
			}

			// End Change is made for Edit Future Payment Transaction Modification
			AmountField ftAmount = new AmountField(theProduct.getCur_code().getValue());
			ftAmount.setValue(theProduct.getFt_amt().getValue());
			String subProductCode = theFile.getSub_product_code().getValue();
			if ((!MF_SUB_PRODUCT.equalsIgnoreCase(subProductCode)) && (StringUtils.isEmpty(ftAmount.getStringValue())
					|| ftAmount.getValue().compareTo(new BigDecimal(0)) <= 0)) {
				return new ElementContainer(
						new ClearElement(Localization.getGTPString(language, "AMOUNT_NOT_CORRECT")));
			}
			// Check if the Charging Account has been modified
			// persisting cross reference for bank invoice with fund transfer
			if (BusinessCodes.N047_BANKB.equals(subProductCode))
			{
				CrossReference crossRef = new CrossReference();
				crossRef.getRef_id().setValue(refId);
				crossRef.getChild_ref_id().setValue(theFile.getRef_id().getStringValue());
				crossRef.getChild_tnx_id().setValue(theFile.getTnx_id().getStringValue());
				crossRef.getProduct_code().setValue(BusinessCodes.N001_FB);
				crossRef.getChild_product_code().setValue(BusinessCodes.N001_FT);
				crossRef.getType_code().setValue(BusinessCodes.N043_ACTION_REQUIRED);
				theFile.getCrossReferences().add(crossRef);
			}
			if (BusinessCodes.N047_MT103.equals(subProductCode)
					|| BusinessCodes.N047_MT101.equals(subProductCode)
						|| BusinessCodes.N047_FI103.equals(subProductCode)
						|| BusinessCodes.N047_FI202.equals(subProductCode))
			{
				if ((theFile.getProduct().getObjectData().getField("branch_address_flag") != null
						&& theFile.getProduct()
								.getObjectData()
								.getField("branch_address_flag")
								.getValue() == "Y")
						&& (BusinessCodes.N047_MT103.equals(subProductCode)
								|| BusinessCodes.N047_FI103.equals(subProductCode)))
				{
					Counterparty beneficiary = theFile.getListOfCounterparties().get(0);
					StringField fieldBranchLine1 = (StringField) theFile.getProduct()
							.getObjectData()
							.getField("beneficiary_bank_branch_address_line_1");
					if (fieldBranchLine1.getValue() != null)
					{
						beneficiary.getCpty_branch_address_line_1()
								.setValue(fieldBranchLine1.getValue());
					}
					StringField fieldBranchLine2 = (StringField) theFile.getProduct()
							.getObjectData()
							.getField("beneficiary_bank_branch_address_line_2");
					if (fieldBranchLine2.getValue() != null)
					{
						beneficiary.getCpty_branch_address_line_2()
								.setValue(fieldBranchLine2.getValue());
					}
					StringField fieldBranchDom = (StringField) theFile.getProduct()
							.getObjectData()
							.getField("beneficiary_bank_branch_dom");
					if (fieldBranchDom.getValue() != null)
					{
						beneficiary.getCpty_branch_dom().setValue(fieldBranchDom.getValue());
					}
				}
				if (theFile.getProduct().getObjectData().getField("charge_act_no") != null)
				{
					String chargeAct = theFile.getProduct()
							.getObjectData()
							.getField("charge_act_no")
							.getStringValue();
					if (StringUtils.isNotEmpty(chargeAct)
							&& !validateChargeAccounts(data, theFile, chargeAct))
					{
						return new ElementContainer(new ClearElement(Localization
								.getGTPString(language, "ERROR_MSG_CHARGE_ACCOUNT_MODIFIED")));
					}
				}
			}
			if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(subProductCode))
			{
				Entity entity = Entity.retrieveFromAbbvName(
						theFile.getEntity().getStringValue(),
							((Integer) user.getCompanyId()).toString());
				List<String> availableAccounts = AccountUtils.getAvailableAccounts(
						user.getAccounts(),
							BusinessCodes.N001_FT,
							BusinessCodes.N047_INTERNAL_TRANSFER,
							entity);
				if (!availableAccounts.contains(
						theFile.getListOfCounterparties()
								.get(0)
								.getCounterparty_act_no()
								.getStringValue()))
				{
					return new ElementContainer(new ClearElement(
							Localization.getGTPString(language, "ERROR_MSG_CREDIT_ACCOUNT_NO_ACCESS")));
				}
			}
			String stylesheet = ftService.getStyleSheet(data, user, theFile);

			theFile.populateAttachments(data.getParameters().get("attids"));
			// Set the company id and the company abbreviated name
			theFile.getCompany_id().setValue(user.getCompanyId());
			theFile.getCompany_name().setValue(user.getCompany_abbv_name());
			// input user changes if mode is the transaction is being submitted from draft
			if (BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
			{
				String userBankTimeZone = String.valueOf(
						data.getSession().getAttribute(TechnicalResourceProvider.SESSION_USER_BANK_TIME_ZONE));
				Date date = Utils.getUserDateTime(userBankTimeZone);
				Timestamp currentDate = new Timestamp(date.getTime());
				theFile.getInp_user_id().setValue(user.getId());
				theFile.getInp_dttm().setValue(currentDate);
			}
			//Return Comments
			String referenceId = data.getParameters()
					.getString(TechnicalResourceProvider.REFERENCE_ID);
			String tnxId = data.getParameters()
					.getString(TechnicalResourceProvider.TRANSACTION_ID);
			FundTransferFile fileFromDB = new FundTransferFile();
			fileFromDB.retrieveFileFromTnx(referenceId, tnxId);
			if (!fileFromDB.getReturn_comments().isEmpty())
			{
				theFile.setReturn_comments(fileFromDB.getReturn_comments());
			}
			GTPAuthorisation authorised = theFile.signProductFile(data, mode, tnxTypeCode);
			// Check if the user has enough privileges to release the file and release it in that case
			// after setting additional fields Check if the user should re-authenticate
			if (GTPSecurityCheck.isReauthenticationEnabled(authorised.isAuthorised()))
			{
				String reAuthType = GTPSecurityCheck.getReAuthType(
						user,
							GTPAuthenticationService.ACTION_SUBMIT_TNX,
							ReauthTool.getReAuthConfigParams(theFile, tnxTypeCode));
				if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType))
				{
					GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(
							data,
								user,
								GTPSecurity.getReAuthCredentials(data, theFile),
								reAuthType);
					if (!authentication.isAuthenticated())
					{
						// Setup theFile
						if (theFile.getTnx_type_code().getValue() == null)
						{
							theFile.getTnx_type_code()
									.setValue(
											data.getParameters()
													.getString(
															TechnicalResourceProvider.TRANSACTION_TYPE_CODE));
						}
						theFile.initializeListOfMainBanks(data);
						IntegerField field = (IntegerField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
						field.setValue(new Integer((user.getEntities(BusinessCodes.N001_FT).size())));
						field.setName(XML_ENTITIES_NODE);
						theFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
						buildPresentationFields(data, theFile);
						// Adding the transfer purpose in presentation field, if user enters wrong
						// password the field will be editable.
						if (BusinessCodes.N047_DOMESTIC_TRANSFER
								.equals(theFile.getSub_product_code().getValue()) 
									|| BusinessCodes.N047_HK_RTGS.equals(theFile.getSub_product_code().getValue()))
						{
							String xmlBuffer = FundTransferUtils.transferProposalDetails(theFile, data);
							XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
									.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
							transferPurposeField.setValue(xmlBuffer);
							transferPurposeField.setName(TRANSFER_PURPOSE);
							theFile.getPresentationFields()
									.addField(TRANSFER_PURPOSE, transferPurposeField);
						}
						if (StringUtils.isNotEmpty(subProductCode)
								&& BusinessCodes.N047_BANKB.equalsIgnoreCase(subProductCode))
						{
							StringField parentReferenceIdField = (StringField) BulkFieldFactory
									.newAdditionalField(BulkFieldFactory.TYPE_STRING);
							parentReferenceIdField.setValue(refId);
							parentReferenceIdField.setName(FB_REF_ID);
							theFile.getPresentationFields().addField(FB_REF_ID, parentReferenceIdField);
							ElementContainer ec = FeesAndBillingUtils.getInvoiceDetails(
									data.getParameters()
											.getString(TechnicalResourceProvider.PARENT_REFERENCE_ID),
										data,
										language,
										theFile);
							if (ec != null)
							{
								return ec;
							}
						}
						if (BusinessCodes.N047_MT103.equals(theFile.getSub_product_code().getValue())
								|| BusinessCodes.N047_FI103
										.equals(theFile.getSub_product_code().getValue())
									|| BusinessCodes.N047_FI202
											.equals(theFile.getSub_product_code().getValue()))
						{
							String xmlBuffer = FundTransferUtils.remittancDetails(theFile, data);
							XMLTextField remittanceField = (XMLTextField) BulkFieldFactory
									.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
							remittanceField.setValue(xmlBuffer);
							remittanceField.setName(REMITTANCE_TEXT);
							theFile.getPresentationFields().addField(REMITTANCE_TEXT, remittanceField);
						}
						ftService.initialize(data, user, theFile);
						String issuingBank = theFile.getIssuing_Bank().getAbbv_name().getValue().toString();
						String currency_restriction_value = Boolean.toString(Utils.hasCrossCurrencyRestriction(issuingBank));
						StringField cur_restriction_field = (StringField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_STRING);
						cur_restriction_field.setValue(currency_restriction_value);
						cur_restriction_field.setName(CUR_RESTRICTION_XSL);
						theFile.getPresentationFields().addField(CUR_RESTRICTION_XSL, cur_restriction_field);
						
						return getFailedReauthenticationContent(
								data,
									theFile,
									stylesheet,
									authentication.getMessage());
					}
				}
			}
			if (!BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
			{
				final ElementContainer elementContainer = preSubmitValidations(
						theFile,
							data,
							user,
							mode,
							language,
							message,
							ftService.getStyleSheet(data, user, theFile));
				if (null != elementContainer)
				{
					return elementContainer;
				}
			}
			ObjectData theObjData = theProduct.getObjectData();
			String pre_approved = (StringField) theObjData.getField(PRE_APPROVED) == null ? null
					: ((StringField) theObjData.getField(PRE_APPROVED)).getStringValue();
			String pre_approved_status = (StringField) theObjData.getField(PRE_APPROVED_STATUS) == null
					? null
					: ((StringField) theObjData.getField(PRE_APPROVED_STATUS)).getStringValue();
			// check if user has access to regular beneficiary. This check is excluded only for Internal
			// Transfer
			if ((((pre_approved_status == null)
					|| pre_approved_status.equals("N")
						|| "".equals(pre_approved_status))
					&& ftService.isFTPermissionCheckRequired(theFile))
					&& !GTPSecurityCheck.hasPermission(
							Utils.getUserACL(data),
								PermissionsResourceProvider.FT_REGULAR_BENEFICIARY_ACCESS,
								Utils.getUserEntities(data)))
			{
				return new GTPMessage(language, "NO_REGULAR_BENEFICIARY_ACCESS", null);
			}
			else
			{
				// Perform beneficiary name validation with regex
				boolean isValid = true;
				String allowedProducts = DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS;
				boolean productExcluded = false;
				String productType = theFile.getProduct().getSub_product_code().getStringValue();
				if (!StringUtils.isEmpty(allowedProducts))
				{
					if (productType.equalsIgnoreCase(MF_SUB_PRODUCT)) {
						productExcluded = true;
					} else {
						productExcluded = allowedProducts.contains(productType);
					}
				}
				if (BusinessCodes.N047_BANKB.equalsIgnoreCase(subProductCode))
				{
					Counterparty counterParty = FeesAndBillingUtils.getCreditAccount(bank_abbv_name);
					if (StringUtils.isNotEmpty(counterParty.getCounterparty_act_no().getStringValue()))
					{
						theFile.getListOfCounterparties()
								.get(0)
								.getCounterparty_act_no()
								.setValue(counterParty.getCounterparty_act_no().getStringValue());
						theFile.getListOfCounterparties()
								.get(0)
								.getCounterparty_name()
								.setValue(bank_abbv_name);
						theFile.getListOfCounterparties()
								.get(0)
								.getCounterparty_cur_code()
								.setValue(counterParty.getCounterparty_cur_code().getStringValue());
					}
					else
					{
						return new ElementContainer(new ClearElement(Localization
								.getGTPString(language, "BANK_INVOICE_PAYMENT_BANK_ACCOUNT_ERROR")));
					}
				}
				if (BusinessCodes.N117_MUPS.equals(productType))
				{
					// Perform beneficiary name validation with regex for India Domestic
					isValid = Utils.performRegexValidation(
							theFile.getListOfCounterparties()
									.get(0)
									.getCounterparty_name()
									.getStringValue(),
								DefaultResourceProvider.getResource("BENEFICIARY_ACCOUNT_NAME_VALIDATION_REGEX_MUPS"));
				}
				if (BusinessCodes.N117_MEPS.equals(productType))
				{
					// Perform beneficiary name validation with regex for Singapore Payment
					isValid = Utils.performRegexValidation(
							theFile.getListOfCounterparties()
									.get(0)
									.getCounterparty_name()
									.getStringValue(),
								DefaultResourceProvider.getResource("BENEFICIARY_ACCOUNT_NAME_VALIDATION_REGEX_MEPS"));
				}
				if (BusinessCodes.N117_RTGS.equals(productType))
				{
					// Perform beneficiary name validation with regex for HK Payments
					isValid = Utils.performRegexValidation(
							theFile.getListOfCounterparties()
									.get(0)
									.getCounterparty_name()
									.getStringValue(),
								DefaultResourceProvider.getResource("BENEFICIARY_VALIDATION_REGEX_RTGS"));
				}
				if (!productExcluded && !BusinessCodes.N117_MUPS.equals(productType) && !BusinessCodes.N117_MEPS.equals(productType) && !BusinessCodes.N117_RTGS.equals(productType))
				{
					// Perform beneficiary name validation with regex
					isValid = Utils.performRegexValidation(
							theFile.getListOfCounterparties()
									.get(0)
									.getCounterparty_name()
									.getStringValue(),
								DefaultResourceProvider.getResource("BENEFICIARY_VALIDATION_REGEX"));
				}
				if (!isValid)
				{
					LOG.info("Beneficiary Name Validation Failed.");
					serverMessage = new String("Beneficiary Name Validation Failed. Beneficiary Name "
							+ theFile.getListOfCounterparties()
									.get(0)
									.getCounterparty_name()
									.getStringValue()
								+ " is not valid");
					message.setValue(serverMessage);
					message.setName("message");
					theFile.getPresentationFields().addField("message", message);
					// set list of issuing banks
					theFile.getListOfCounterparties().get(0).getCounterparty_name().setValue(null);
					theFile.initializeListOfMainBanks(data);
					IntegerField field = (IntegerField) BulkFieldFactory
							.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
					field.setValue(new Integer((user.getEntities(BusinessCodes.N001_FT).size())));
					field.setName(XML_ENTITIES_NODE);
					theFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
					ftService.initialize(data, user, theFile);
					// Encrypt the applicant reference in the transaction
					theFile.buildEncryptedApplicantReferenceIntoRequest();
					buildPresentationFields(data, theFile);
					// Adding the transfer purpose in presentation field, if user enters wrong password
					// the field will be editable.
					if (BusinessCodes.N047_DOMESTIC_TRANSFER
							.equals(theFile.getSub_product_code().getValue()) || BusinessCodes.N047_HK_RTGS.equals(theFile.getSub_product_code().getValue()))
					{
						String xmlBuffer = FundTransferUtils.transferProposalDetails(theFile, data);
						XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
						transferPurposeField.setValue(xmlBuffer);
						transferPurposeField.setName(TRANSFER_PURPOSE);
						theFile.getPresentationFields().addField(TRANSFER_PURPOSE, transferPurposeField);
					}
					if (BusinessCodes.N047_MT103.equals(theFile.getSub_product_code().getValue())
							|| BusinessCodes.N047_FI103.equals(theFile.getSub_product_code().getValue())
								|| BusinessCodes.N047_FI202
										.equals(theFile.getSub_product_code().getValue()))
					{
						String xmlBuffer = FundTransferUtils.remittancDetails(theFile, data);
						XMLTextField remittanceField = (XMLTextField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
						remittanceField.setValue(xmlBuffer);
						remittanceField.setName(REMITTANCE_TEXT);
						theFile.getPresentationFields().addField(REMITTANCE_TEXT, remittanceField);
					}
					return ProductTool.parseToECS(theFile, data, stylesheet);
				}
				if ((pre_approved != null && !pre_approved.isEmpty())
						&& ((!BusinessCodes.N047_INTERNAL_TRANSFER
								.equals(theFile.getSub_product_code().getValue()))
								&& (!CRD_SUB_PRODUCT.equals(theFile.getSub_product_code().getValue()))
								&& (!BusinessCodes.N047_BILLP
										.equals(theFile.getSub_product_code().getValue()))
									&& (!BusinessCodes.N047_BILLS
											.equals(theFile.getSub_product_code().getValue()))))
				{
					// retrieve master beneficiary details
					BulkReferencesSet referencesSet = new BulkReferencesSet();
					referencesSet.add(new BulkReference("account_id", pre_approved));
					masterBeneficiary.retrieveFromDB(referencesSet);
					// Get the last date of modification of the beneficiary
					beneficiaryLastModifiedDate = masterBeneficiary.getModified_dttm();
					// * If the transaction uses a pre approved beneficiary, * <p> * 1.Check if ft_amt
					// exceeds PAB threshold amount<br> * 2.In case of submit from draft, store the
					// master beneficiary modification * date-time (todo: pab may have changed)<br> *
					// 3.In case of submit from unsigned, check if Master beneficiary still exists<br> *
					// 4.In case of submit from unsigned, check if Master beneficiary details have *
					// changed since the last time user has save/submit the transaction PAB threshold
					// amount check if PAB account having threshold cur code.
					thresholdCurCode = masterBeneficiary.getThreshold_cur_code();
					if (StringUtils.isNotEmpty(thresholdCurCode.toString()))
					{
						AmountField PABThresholdAmt = new AmountField(thresholdCurCode.getStringValue());
						PABThresholdAmt.setValue(
								new BigDecimal(masterBeneficiary.getThreshold_amt().getStringValue()));
						// check if transaction amount exceeds Threshold amount
						boolean amtExceedsThreshold = FundTransferUtils
								.checkTransactionAmtExceedsPABThresholdAmt(
										PABThresholdAmt,
											ftAmount,
											bank_abbv_name);
						if (amtExceedsThreshold)
						{
							Object[] args =
							{ ftAmount.getCurrencyName(), ftAmount.getValue(),
									PABThresholdAmt.getCurrencyName(), PABThresholdAmt.getValue() };
							message.setValue(
									Localization.getFormattedString(
											user.getLanguage(),
												PAB_THRESHOLD_AMOUNT_EXCEEDED,
												args));
							message.setName("message");
							theFile.getPresentationFields().addField("message", message);
							// clearing the invalid transaction amount
							theProduct.getFt_amt().setValue(null);
							// set list of issuing banks
							theFile.initializeListOfMainBanks(data);
							IntegerField field = (IntegerField) BulkFieldFactory
									.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
							field.setValue(
									new Integer((user.getEntities(BusinessCodes.N001_FT).size())));
							field.setName(XML_ENTITIES_NODE);
							theFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
							ftService.initialize(data, user, theFile);
							// Encrypt the applicant reference in the transaction
							theFile.buildEncryptedApplicantReferenceIntoRequest();
							Map dic = new HashMap();
							CryptoUtility.populateTransactionCryptoParams(data, dic);
							buildPresentationFields(data, theFile);
							data.getParameters().setString("isBusinessValidationError", String.valueOf(amtExceedsThreshold));

							return ProductTool.parseToECS(theFile, data, stylesheet, dic);
						}
					}
					// check if beneficiary details have been changed, compare dates.
					// Retrieve the stored beneficiary modification date time from the
					// transaction file and compare with last modified beneficiary datetime
					// stored pre_approved_dttm - when can this be null? Ans: first time submit , If it
					// is open beneficiary
					DateField pre_approved_dttm = ((DateField) theObjData
							.getField("pre_approved_dttm") == null ? null
									: ((DateField) theObjData.getField("pre_approved_dttm")));
					if (BusinessCodes.N004_UNCONTROLLED.equals(theFile.getTnx_stat_code().getValue())
							&& BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode)
								&& StringUtils.isNotEmpty(pre_approved)
								&& !FundTransferUtils
										.dateEqual(pre_approved_dttm, beneficiaryLastModifiedDate))
					{
						throw new GTPBusinessValidationException(
								Localization.getGTPString(language, "ON_SUBMIT_PAB_CHANGED_MESSAGE"),
								"ON_SUBMIT_PAB_CHANGED_MESSAGE");
					}
					// Store PAB modification date when submit from DRAFT
					if (((beneficiaryLastModifiedDate != null) && !beneficiaryLastModifiedDate.isNull())
							&& BindingCodesResourceProvider.MODE_DRAFT.equals(mode)
								&& StringUtils.isNotEmpty(pre_approved))
					{
						theObjData.addField("pre_approved_dttm", beneficiaryLastModifiedDate);
						// refresh Transaction beneficiary details with master beneficiary details
						Counterparty beneficiary = theFile.getListOfCounterparties().get(0);
						FundTransferUtils.fillBeneficiaryWithMasterBeneficiaryDetails(
								theObjData,
									masterBeneficiary,
									beneficiary);
					}
					else
					{
						 pre_approved_dttm = (DateField) theObjData.getField("pre_approved_dttm");
						if (!productType.equalsIgnoreCase(MF_SUB_PRODUCT)) {
						IntegerField field = (IntegerField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
						field.setValue(new Integer((user.getEntities(BusinessCodes.N001_FT).size())));
						field.setName(XML_ENTITIES_NODE);
						theFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
						// In case of submit from UNSIGNED, compare dates
						//pre_approved_dttm = (DateField) theObjData
						//		.getField("pre_approved_dttm");
						// check if beneficiary entry exists, beneficiary id is not null.
						}
						if (StringUtils.isNotEmpty(pre_approved)
								&& !BusinessCodes.N047_BANKB.equalsIgnoreCase(subProductCode)
									&& (masterBeneficiary.getAccount_id().getValue() == null)
									&& !productType.equalsIgnoreCase(MF_SUB_PRODUCT))
						{
							// display beneficiary deleted message
							serverMessage = Localization
									.getGTPString(language, "ON_SUBMIT_PAB_DELETED_MESSAGE");
							message.setValue(serverMessage);
							message.setName("message");
							theFile.getPresentationFields().addField("message", message);
							// set list of issuing banks
							theFile.initializeListOfMainBanks(data);
							// Adding the transfer purpose in presentation field, if user enters wrong
							// password the field will be editable.
							buildPresentationFields(data, theFile);
							if (BusinessCodes.N047_DOMESTIC_TRANSFER
									.equals(theFile.getSub_product_code().getValue()) 
										|| BusinessCodes.N047_HK_RTGS.equals(theFile.getSub_product_code().getValue()) )
							{
								String xmlBuffer = FundTransferUtils
										.transferProposalDetails(theFile, data);
								XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
										.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
								transferPurposeField.setValue(xmlBuffer);
								transferPurposeField.setName(TRANSFER_PURPOSE);
								theFile.getPresentationFields()
										.addField(TRANSFER_PURPOSE, transferPurposeField);
							}
							if ((!BusinessCodes.N047_INTERNAL_TRANSFER
									.equals(theFile.getSub_product_code().getValue())
									&& (!BusinessCodes.N047_DOMESTIC_TRANSFER
											.equals(theFile.getSub_product_code().getValue()))
									&& (!BusinessCodes.N047_HVPS
											.equals(theFile.getSub_product_code().getValue()))
									&& (!BusinessCodes.N047_HVXB
											.equals(theFile.getSub_product_code().getValue()))
									&& (!BusinessCodes.N047_THIRD_PARTY_TRANSFER
											.equals(theFile.getSub_product_code().getValue()))
									&& (!BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER
											.equals(theFile.getSub_product_code().getValue()))
									&& (!theFile.getSub_product_code()
												.getValue()
												.equals(BusinessCodes.N047_MT101))
										&& (!theFile.getSub_product_code()
												.getValue()
												.equals(BusinessCodes.N047_BILLP))
										&& (!theFile.getSub_product_code()
												.getValue()
												.equals(BusinessCodes.N047_BILLS))
										&& (!theFile.getSub_product_code()
												.getValue()
												.equals(BusinessCodes.N047_PICO))
										&& (!theFile.getSub_product_code()
												.getValue()
												.equals(BusinessCodes.N047_PIDD)))
									&& !checkBankDataExistence(
											masterBeneficiary.getBank_name(),
												masterBeneficiary.getBank_iso_code()))
							{
								// display beneficiary deleted message
								serverMessage = Localization.getGTPString(
										language,
											"ON_SUBMIT_BENE_BANKDATA_DELETED_MESSAGE");
								message.setValue(serverMessage);
								message.setName("message");
								theFile.getPresentationFields().addField("message", message);
								// set list of issuing banks
								theFile.initializeListOfMainBanks(data);
								// Adding the transfer purpose in presentation field, if user enters
								// wrong password the field will be editable.
								buildPresentationFields(data, theFile);
								return ProductTool.parseToECS(theFile, data, stylesheet);
							}
							// check if beneficiary details have been changed, compare dates of
							// modification.
							if (!FundTransferUtils
									.dateEqual(pre_approved_dttm, beneficiaryLastModifiedDate)
										&& !MF_SUB_PRODUCT.equalsIgnoreCase(productType))
							{
								serverMessage = Localization
										.getGTPString(language, ON_SUBMIT_PAB_CHANGED_MESSAGE);
								message.setValue(serverMessage);
								message.setName("message");
								theFile.getPresentationFields().addField("message", message);
								// set list of issuing banks
								theFile.initializeListOfMainBanks(data);
								// Adding the transfer purpose in presentation field, if user enters
								// wrong password the field will be editable.
								if (BusinessCodes.N047_DOMESTIC_TRANSFER
										.equals(theFile.getSub_product_code().getValue()) 
										|| BusinessCodes.N047_HK_RTGS.equals(theFile.getSub_product_code().getValue()))
								{
									String xmlBuffer = FundTransferUtils
											.transferProposalDetails(theFile, data);
									XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
											.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
									transferPurposeField.setValue(xmlBuffer);
									transferPurposeField.setName(TRANSFER_PURPOSE);
									theFile.getPresentationFields()
											.addField(TRANSFER_PURPOSE, transferPurposeField);
								}
								if (BusinessCodes.N047_MT103
										.equals(theFile.getSub_product_code().getValue())
										|| BusinessCodes.N047_FI103
												.equals(theFile.getSub_product_code().getValue())
											|| BusinessCodes.N047_FI202
													.equals(theFile.getSub_product_code().getValue()))
								{
									String xmlBuffer = FundTransferUtils.remittancDetails(theFile, data);
									XMLTextField remittanceField = (XMLTextField) BulkFieldFactory
											.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
									remittanceField.setValue(xmlBuffer);
									remittanceField.setName(REMITTANCE_TEXT);
									theFile.getPresentationFields()
											.addField(REMITTANCE_TEXT, remittanceField);
								}
								return ProductTool.parseToECS(theFile, data, stylesheet);
							}
						}
					}
				}
				// For the internal transfer we will not check the non-pab transaction
				if (DefaultResourceProvider.NON_PAB_USER_ALLOW_ONLY_NON_PAB_TRANSACTION && BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode)
						&& (theFile.getFundTransfer().getApplicant_act_no() != null) && 
						ftService.isFTSubProductRequiredNonPABCheck(theFile))
				{
					Integer accountId = Utils.getAccountIdForCustomer(
							theFile.getFundTransfer().getApplicant_act_no().toString(),
								user.getCompanyId());
					Integer entityId = null;
					if (!theFile.getEntity().toString().isEmpty())
					{
						entityId = user.getEntity(theFile.getEntity().toString())
								.getEntity_id()
								.getValue()
								.intValue();
					}
					if (theObjData.getField(APPLICANT_ACT_PAB).getStringValue().equals("N"))
					{
						UserAccountSet userAccountSet = user.getAccounts();
						userAccountSet.retrieveFromDB();
						List<String> accountPAB = userAccountSet
								.getAccountProperties(accountId, entityId, UserAccountSet.PAB);
						if (!accountPAB.isEmpty())
						{
							return new GTPMessage(data, theFile,
									BusinessCodes.N019_JURISDICTION_FAILURE, NON_PAB_AUTH_MESSAGE);
						}
					}
					else if (theObjData.getField(APPLICANT_ACT_PAB).getStringValue().equals("Y"))
					{
						UserAccountSet userAccountSet = user.getAccounts();
						userAccountSet.retrieveFromDB();
						List<String> accountPAB = userAccountSet
								.getAccountProperties(accountId, entityId, UserAccountSet.PAB);
						if (accountPAB.isEmpty())
						{
							return new GTPMessage(data, theFile,
									BusinessCodes.N019_JURISDICTION_FAILURE, NON_PAB_AUTH_MESSAGE);
						}
					}
				}
				// Validate file
				try
				{
					GTPSecurityCheck.validateFile(data, theFile);
				}
				catch (GTPBusinessValidationException e)
				{
					channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
					if (!(channel != null && channel.equals(RestAPIConstants.REST_API_CHANNEL))){
						// Populate error message from the exception
						ElementContainer root = new ElementContainer();
						root.addElement(e.getMessageFromKey(user.getLanguage()));
						return root;
					} else {
						throw e;
					}
				}
				// Check that the TNX_AMT is non-negative and matches the counterparties TODO This should
				// be in the FundTransferFile class, but throwing an exception in the initialisation of
				// this object wouldn't be consistent with its current behaviour, which is to perform no
				// validation at all. Check if the user has enough privileges to release the file and
				// release it in that case after setting additional fields GTPAuthorisation authorised =
				// theFile.signProductFile(data, mode, tnxTypeCode); Update audit
				if (authorised.isAuthorised())
				{
					Audit.audit(data, BusinessCodes.N019_SIGN_AUTHORISATION);
				}
				/* MPS-55591 - Added a new Audit code when a valid controller has acted. */
				else if (authorised.hasStatus(BusinessCodes.N078_PART_AUTHORISED)
						&& DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW)
				{
					Audit.audit(data, BusinessCodes.N019_SIGN_PART_AUTHORIZATION);
				}
				else
				{
					Audit.audit(data, BusinessCodes.N019_SIGN_FAILURE);
				}
				// Auto Forward Dates
				if (AUTO_FORWARD_SUBMIT.equals(data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE))
						&& BusinessCodes.N034_YES.equals(Utils.isAutoForwardFromEntityOrCompany(data, theFile)))
				{
					FundTransferUtils.autoForwardTheDatesAndSetPostDatedFlag(theFile, data, true);
					// Need not to audit the autoforward at this place as this is
					// being audited inside the
					// method.
				}
				else
				{
					if (!BusinessCodes.N002_CANCEL
							.equals(theFile.getFundTransfer().getTnx_type_code().getValue())
							&& !FundTransferUtils
									.validateHolidayCutOffAndSetPostDatedFlag(theFile, data, true))
					{
						LOG.info("cutoff time is over, so send back.");
						return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
					}
				}
				theFile.getTnx_val_date().setValue(theFile.getFundTransfer().getIss_date().getValue());
				// Save File. Update technical values.
				theFile.saveFile(
						authorised,
							BusinessCodes.N001_FT,
							BindingCodesResourceProvider.OPERATION_SUBMIT,
							mode,
							tnxTypeCode,
							user);
				// export file could be integrated into signProductFile/saveFile?
				if(RestAPIConstants.OPEN_API_CHANNEL.equals(channel))
				{
				String tnxStatus = theFile.getTnx_stat_code().getValue();
				String transactionStatus = Localization.getDecode(language, "N004", tnxStatus);
				data.getTemplateInfo().setTemp(RestAPIConstants.TNX_STATUS, transactionStatus);
				data.getTemplateInfo().setTemp("message", "The transaction has been released to the bank successfully");
				}
				data.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE, theFile);
				data.getTemplateInfo().setTemp("prod_stat_code", theFile.getProd_stat_code().getValue());
				data.getTemplateInfo().setTemp("processing_date", theFile.getFundTransfer().getIss_date().getValue());
				
				if (authorised.isAuthorised())
				{
					if(RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
						data.getTemplateInfo().setTemp("message", "The transaction has been released to the bank successfully");
					}
					else {
					data.getTemplateInfo().setTemp("message", Localization.getString(user.getLanguage(), "message.ok.SubmitFTInitiation"));
					}
					// Build confirmation message
					return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_AUTHORISATION);
				}
				/* MPS-55591 - Confirmation Message when there's S as a Audit Result. */
				else if (authorised.hasStatus(BusinessCodes.N078_PART_AUTHORISED)
						&& DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW)
				{
					return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_PART_AUTHORIZATION);
				}
				else if (authorised.hasStatus(BusinessCodes.N078_DAILY_LIMIT_EXCEEDED))
				{
					if(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getTemplateInfo().getTemp(RestAPIConstants.REST_API_CHANNEL_CONSTANT)))
					{
						data.getTemplateInfo().setTemp("message", Localization.getString(user.getLanguage(), "DAILY_LIMIT_EXCEEDED"));
					} else {
						return GTPMessage.getDailyTransactionLimitMessage(data, theFile);
					}
				}
				else {
				data.getTemplateInfo().setTemp("message", Localization.getString(user.getLanguage(), "message.ko.SubmitFTInitiation"));
				}
				// Prepare the confirmation message with an hyperlink to open a popup window with the
				// capability to review the current unsigned transaction details
				return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
			}
		}
		catch (GTPBusinessValidationException e)
		{
			String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
			if (!(channel != null && channel.equals(RestAPIConstants.REST_API_CHANNEL))){
				return new GTPMessage(language, e.getMessageKey(), e.getMessageArgs());
			} else {
				throw e;
			}
		}
		catch (GTPException gtpException)
		{
			String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
			if (!(channel != null && channel.equals(RestAPIConstants.REST_API_CHANNEL))){
				if (null!=theFile && BusinessCodes.N005_EXPIRED.equals(theFile.getProd_stat_code().getValue()))
				{
					return new GTPMessage(data, theFile, BusinessCodes.N019_BUSINESS_ERROR);
				}
				else
				{
					return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
				}
			} else {
				throw gtpException;
			}
		}
		catch (Exception gtpException)
		{
			LOG.error("Technical Error in submitting FT", gtpException);
			String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
			if (!(channel != null && channel.equals(RestAPIConstants.REST_API_CHANNEL))){
				return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
			} else {
				throw new GTPException(gtpException);
			}
		}
		finally
		{
			// Remove the key from the list
			TransactionResponseService.getTransactionService().unlockResponse(key);
		}
	
	}
	
	public ElementContainer initiateMFFromScratch(RunData data) {
		data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String local_language = DefaultResourceProvider.LOCAL_LANGUAGE;
		try {
			// master object
			FundTransferFile scratchFile = new FundTransferFile();

			// set default values such as reference id, tnx_id, place of exp,

			BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			Integer noOfEntity = new Integer((user.getEntities(BusinessCodes.N001_FT).size()));
			final String entityAbbvName = scratchFile.getEntity().getValue();
			if ((1 < noOfEntity) && !StringUtils.isEmpty(entityAbbvName)) {
				noOfEntity = Integer.valueOf(1);
			}
			// field.setValue(noOfEntity);
			// field.setName(XML_ENTITIES_NODE);
			// scratchFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);

			// set list of issuing banks
			scratchFile.initializeListOfMainBanks(data, entityAbbvName);

			// now call pluggable services
			ProductInitializerService ftService = (ProductInitializerService) TurbineServices.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);

			String stylesheet = ftService.getStyleSheet(data, user, scratchFile);

			ftService.initialize(data, user, scratchFile);

			// Add current date to the file (could be in default values???)
			DateField currentDate = new DateField(new Timestamp(System.currentTimeMillis()));
			scratchFile.getPresentationFields().addField(TODAYS_DATE, currentDate);

			FundTransferUtils.addBaseCurCode(scratchFile, data);

			Hashtable dic = new Hashtable();
			if (operation != null) {
				if (!(operation.equals(BindingCodesResourceProvider.OPTION_SCRATCH))) {
					String option = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
					if ((option != null) && ((option.equals(BusinessCodes.N047_MT101)) || (option.equals(BusinessCodes.N047_MT103)))) {
						data.getParameters().setString(TechnicalResourceProvider.OPTION_CODE, "REMITTANCE_CORP");
					} else if ((option != null) && ((TechnicalResourceProvider.OPTION_CODE.equals(BusinessCodes.N047_FI103)) || (option.equals(BusinessCodes.N047_FI202)))) {
						data.getParameters().setString(TechnicalResourceProvider.OPTION_CODE, "REMITTANCE_FI");
					}
				}
			}
			if (operation != null) {
				String option = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
				if (DefaultResourceProvider.getResource("FT_FR_DISPLAY") != null) {
					if ((option != null)
							&& ((option.equals(BusinessCodes.N047_MT103)) || (option.equals(BusinessCodes.N047_FI103)) || (option.equals(BusinessCodes.N047_FI202)))) {
						String xmlBuffer = FundTransferUtils.remittancDetails(scratchFile, data);
						XMLTextField remittanceField = (XMLTextField) BulkFieldFactory
								.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
						remittanceField.setValue(xmlBuffer);
						remittanceField.setName(REMITTANCE_TEXT);
						scratchFile.getPresentationFields().addField(REMITTANCE_TEXT, remittanceField);

					}
				}
			}
			if (data.getParameters().get(TechnicalResourceProvider.OPTION_CODE) != null) {
				String option = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
				if ((option != null) && (option.equals(BindingCodesResourceProvider.OPTION_SCRATCH_DOM))) {
					String xmlBuffer = FundTransferUtils.transferProposalDetails(scratchFile, data);
					XMLTextField transferPurposeField = (XMLTextField) BulkFieldFactory
							.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
					transferPurposeField.setValue(xmlBuffer);
					transferPurposeField.setName(TRANSFER_PURPOSE);
					scratchFile.getPresentationFields().addField(TRANSFER_PURPOSE, transferPurposeField);

				}
			}
			boolean transactionConfirmationDetailsEnable = isConfirmationDetailsEnabled(scratchFile.getProduct_code(),
					scratchFile.getSub_product_code(), BindingCodesResourceProvider.OPTION_SCRATCH, user);
			dic.put("transaction_confirmation_details_enable", transactionConfirmationDetailsEnable);
			dic.put("user_language", language);
			dic.put("local_language", local_language);

			// TODO Move out???
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);

			// return result
			return ProductTool.parseToECS(scratchFile, data, stylesheet, dic);
		} catch (GTPException gtpException) {
			return gtpException.toECS(((GTPUser) data.getUser()).getLanguage(), RETRIEVE_ERROR_MSG);
		}
	}
}
