package com.finastra.internal.api.genericproduct.details;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;
import org.apache.turbine.util.RunData;
import org.jfree.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.finastra.internal.api.genericproduct.GenericProductService;
import com.finastra.openapi.common.OpenAPIUtil;
import com.finastra.openapi.model.AdditionalField;
import com.finastra.openapi.model.AdditionalFields;
import com.finastra.openapi.model.exceptions.internal.ValidationFailureForRestAPI;
import com.finastra.openapi.model.exceptions.internal.ValidationFieldExceptionForRestAPI;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cash.product.ft.common.MasterFundTransferFile;
import com.misys.portal.cash.product.ft.common.TemplateFundTransferFile;
import com.misys.portal.cib.product.ic.common.TemplateImportCollectionFile;
import com.misys.portal.cash.product.ft.portlets.FundTransferPortlet;
import com.misys.portal.cash.product.td.common.TermDeposit;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.CurrencyAmountFormatService;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.Auditable;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.bk.common.TemplateBulkFile;
import com.misys.portal.product.bk.portlets.BulkPortlet;
import com.misys.portal.product.common.CrossReference;
import com.misys.portal.product.common.MasterCrossReference;
import com.misys.portal.product.ec.common.ExportCollectionFile;
import com.misys.portal.product.ec.common.MasterExportCollection;
import com.misys.portal.product.ec.common.MasterExportCollectionFile;
import com.misys.portal.product.ec.common.TemplateExportCollectionFile;
import com.misys.portal.product.el.common.ExportLetterOfCredit;
import com.misys.portal.product.el.common.ExportLetterOfCreditFile;
import com.misys.portal.product.el.common.MasterExportLetterOfCredit;
import com.misys.portal.product.el.common.MasterExportLetterOfCreditFile;
import com.misys.portal.product.ic.common.ImportCollectionFile;
import com.misys.portal.product.ic.common.MasterImportCollectionFile;
import com.misys.portal.product.ir.common.InwardRemittanceFile;
import com.misys.portal.product.ir.common.MasterInwardRemittanceFile;
import com.misys.portal.product.iu.common.IssuedUndertaking;
import com.misys.portal.product.iu.common.IssuedUndertakingFile;
import com.misys.portal.product.iu.common.MasterIssuedUndertakingFile;
import com.misys.portal.product.iu.common.TemplateIssuedUndertakingFile;
import com.misys.portal.product.lc.common.LetterOfCredit;
import com.misys.portal.product.lc.common.LetterOfCreditFile;
import com.misys.portal.product.lc.common.MasterLetterOfCredit;
import com.misys.portal.product.lc.common.MasterLetterOfCreditFile;
import com.misys.portal.product.lc.common.TemplateLetterOfCreditFile;
import com.misys.portal.product.ln.common.LoanFile;
import com.misys.portal.product.ln.common.MasterLoanFile;
import com.misys.portal.product.sg.common.MasterShippingGuaranteeFile;
import com.misys.portal.product.sg.common.ShippingGuaranteeFile;
import com.misys.portal.product.si.common.MasterStandbyIssuedFile;
import com.misys.portal.product.si.common.StandbyIssuedFile;
import com.misys.portal.product.si.common.TemplateStandbyIssuedFile;
import com.misys.portal.product.sr.common.MasterStandbyReceivedFile;
import com.misys.portal.product.sr.common.StandbyReceivedFile;
import com.misys.portal.product.tf.common.FinancingRequestFile;
import com.misys.portal.product.tf.common.MasterFinancingRequestFile;
import com.misys.portal.product.tf.common.TemplateFinancingRequestFile;
import com.misys.portal.product.util.File;
import com.misys.portal.product.util.MasterProductFile;
import com.misys.portal.product.util.ProductFile;
import com.misys.portal.product.util.TemplateFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.exception.UnauthorizedException;

@Service
public class GenericProductDetailsServiceImpl implements GenericProductDetailsService
{
	
	private static final Logger LOG = LoggerFactory.getLogger(GenericProductDetailsServiceImpl.class);
	
	@Autowired
	@Qualifier("amountFieldMap")
	Map<String,Map<String,Map<String,String>>> amountFieldMap;
	
	@Autowired
	@Qualifier("amountXMLMap")
	Map<String,Map<String,Map<String,String>>> amountXMLMap;
	
	@Autowired
    GenericProductService genericProductService;
	
	private static final String REFID = "Reference Id";
	private static final String EVENTID = "Event Id";
	private static final String ADDITIONAL_FIELDS = "additionalFields";
	private static final String PRODUCT_CODE = "Product Code";
	private static final String UNAUTHORIZED = "UNAUTHORIZED";
	private static final String REGEX_SIGNLE_EMPTY_TAG = "\\s*<\\w+/>";
	private static final String REGEX_MULTIPLE_EMPTY_TAG = "\\s*<\\w+>\n*\\s*</\\w+>";
	private static final String REGEX_NULL_TAG = "\\s*<\\w+>null</\\w+>";
	private static final String ORIGINAL_XML = "original_xml";
	private static final String CHARGE = "charge";
	private static final String VARIATIONLINEITEM = "variation_line_item";
	private static final String LICENSE = "license";
	private static final String TEMPLATE_ID = "template_id";
	private static final String PARENT_TNX_DETAILS = "parent_tnx_details";
	private static final String TNX_RECORD = "_tnx_record";
	private static final String TNX_AMT = "tnx_amt";
	private static final String LN_AMT = "ln_amt";
	private static final String BK_CUR_CODE = "bk_cur_code";
	private static final String LN_TNX_RECORD = "ln_tnx_record";
	private static final String PRODUCT_FILE_SET = "product_file_set";
	private static final String CODE_C055 = "C055";
	private static final String CODE_C055_FOR_SINGLE_TIME_UNIT = "C055_S";
	private static final String CUSTOM_TENOR = "custom_tenor";
	private static final String NO = "N";
	private static final String VALUE_CONST = "value";
	private static final String LC_TNX_RECORD = "lc_tnx_record";
	private static final String CREDIT_AVIALABLE_WITH_BANK = "credit_available_with_bank";
	private static final String TYPE = "type";
	private static final String CREDIT_AVIALABLE_WITH_BANK_TYPE = "credit_available_with_bank_type";
	private static final String TENOR_TYPE_01 = "01";
	private static final String TENOR_TYPE_02 = "02";
	private static final String TENOR_TYPE_03 = "03";
	private static final String TENOR_TYPE_99 = "99";

	@Override
	public JSONObject getEventDetails(GTPRunData gtpRunData) throws GTPException
	{
		String tnxId = gtpRunData.getParameters().get(TechnicalResourceProvider.TRANSACTION_ID);
		String productCode = gtpRunData.getParameters().get(TechnicalResourceProvider.PRODUCT_CODE);
		String subProductCode = gtpRunData.getParameters().get(TechnicalResourceProvider.SUB_PRODUCT_CODE);
		String refId = gtpRunData.getParameters().get(TechnicalResourceProvider.REFERENCE_ID);
        boolean enableAmountSeparator = DefaultResourceProvider.ENABLE_AMOUNT_SEPARATOR;
		List<String> allProducts = ProductFactory.getAvailableProductsList();
		List<ValidationFailureForRestAPI> vf = new ArrayList<>();
		if(!allProducts.contains(productCode))
		{
			OpenAPIUtil.addFailureDetailsForRestAPI(gtpRunData, "GET_DETAILS_PRODCODE_INVALID", PRODUCT_CODE, productCode, vf, null);
			throw new ValidationFieldExceptionForRestAPI(vf);
		}
		if(StringUtils.isEmpty(refId)) {
			refId = Utils.getRefIdfromTnxId(tnxId, productCode);
		}
		if(StringUtils.isEmpty(refId))
		{
			OpenAPIUtil.addFailureDetailsForRestAPI(gtpRunData, "GET_DETAILS_EVENTID_INVALID", EVENTID, tnxId ,vf , null);
			throw new ValidationFieldExceptionForRestAPI(vf);
		}
		TransactionProductFile tnxFile = ProductFactory
				.newTransactionProductFile(productCode);
		// Using below flag to load the parent transaction details only.
		// Currently the flag has been used for Bulk only.
		tnxFile.setOnlyParentDataRequired(true);
		tnxFile.retrieveFileFromTnx(refId, tnxId); 
		// Validating transaction belong to user's company Id
		if(gtpRunData.getGtpUser().getCompanyId() != tnxFile.getCompany_id().getValue()){
			LOG.error("Unauthorized access to resource  - " + tnxFile.getTnx_id().getValue() + " from userId - "+ gtpRunData.getGtpUser().getId() + " of corporate - " + gtpRunData.getGtpUser().getCompanyId());
			throw new UnauthorizedException(UNAUTHORIZED);
		}
		setMasterNarrativeForTnx(productCode,tnxFile,refId);
		String entity = tnxFile.getEntity().getStringValue();
		if(StringUtils.isNotBlank(entity))
		{
			OpenAPIUtil.checkProductPermission(productCode, subProductCode, gtpRunData, entity);
		}
		else
		{
			OpenAPIUtil.checkProductPermission(productCode,subProductCode, gtpRunData, null);
		}
			OpenAPIUtil.validateSetup(gtpRunData, tnxFile);
		String subProdCode = gtpRunData.getParameters().get(TechnicalResourceProvider.SUB_PRODUCT_CODE);
		boolean pendingApprovalValidationCheck = false;
		if(BusinessCodes.N001_FT.equals(productCode) && !(BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(subProdCode) || 
				BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(subProdCode))
				&& (BusinessCodes.N015_PENDING_AUTHORISE.equals(tnxFile.getSub_tnx_stat_code().getValue()) ||
				BusinessCodes.N015_PENDING_VERIFY.equals(tnxFile.getSub_tnx_stat_code().getValue()) ||
				BusinessCodes.N015_PENDING_SEND.equals(tnxFile.getSub_tnx_stat_code().getValue()) ||
				BusinessCodes.N015_DRAFT.equals(tnxFile.getSub_tnx_stat_code().getValue()) ||
				BusinessCodes.N015_RETURNED.equals(tnxFile.getSub_tnx_stat_code().getValue()))) {
			FundTransferPortlet ft = new FundTransferPortlet();
			gtpRunData.getParameters().add(TechnicalResourceProvider.MODE_CODE, BindingCodesResourceProvider.MODE_UNSIGNED);
			pendingApprovalValidationCheck = true;
			ft.openPendingFT(gtpRunData);
		}
		if(BusinessCodes.N001_BK.equals(productCode)
				&& (BusinessCodes.N015_DRAFT.equals(tnxFile.getSub_tnx_stat_code().getValue()) ||
						BusinessCodes.N015_PENDING_VERIFY.equals(tnxFile.getSub_tnx_stat_code().getValue()) ||
						BusinessCodes.N015_PENDING_SEND.equals(tnxFile.getSub_tnx_stat_code().getValue())
						|| BusinessCodes.N015_PENDING_AUTHORISE.equals(tnxFile.getSub_tnx_stat_code().getValue()))) {
			pendingApprovalValidationCheck = true;
			checkPendingBK(gtpRunData, tnxFile, refId);
		}
		
		if(!BusinessCodes.N047_LNCDS.equals(tnxFile.getSub_product_code().toString())) {
			validateEntity(gtpRunData, tnxFile.getEntity().getValue());
		}
		setUtilizedAmount(productCode, tnxFile, refId, tnxId, tnxFile.getTnx_type_code().getValue(), tnxFile.getSub_tnx_type_code().getValue());
		retrieveNtrfFlagVal(productCode, tnxFile);
		setPaymentDraftAtVal(productCode, tnxFile);
		AdditionalFields additionalFields = OpenAPIUtil.addAdditionalFields(tnxFile, ((GTPUser) gtpRunData.getUser()).getLanguage());
		GTPUser user = (GTPUser) gtpRunData.getUser();
		CurrencyAmountFormatService currencyAmountFormatService = new CurrencyAmountFormatService();
		currencyAmountFormatService.setUser(user);
		String responseData = tnxFile.toXML(((GTPUser) gtpRunData.getUser()).getLanguage());
		JSONObject resultJSON = XML.toJSONObject(responseData.replaceAll(REGEX_SIGNLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY)
				.replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_NULL_TAG, StringUtils.EMPTY),true);
		JSONObject responseJSON = new JSONObject(resultJSON.getJSONObject(resultJSON.keys().next()).toString());
		setAdditionalFields(responseJSON, additionalFields);
		String userLanguage = ((GTPUser) gtpRunData.getUser()).getLanguage();
	    setBackToBackTnx(productCode, tnxFile.getProduct().getObjectData(), responseJSON, userLanguage);
	    if (BusinessCodes.N001_LN.equals(productCode)) {
			setMasterLoanData(responseJSON, userLanguage, tnxFile);
		}
	    setDocsSendModeForEc(productCode, responseJSON, tnxFile);
		if (StringUtils.equals(BusinessCodes.N002_AMEND, tnxFile.getTnx_type_code().getValue()) ||
				StringUtils.equals(BusinessCodes.N003_AMENDMENT_ADVICE_ACK, tnxFile.getSub_tnx_type_code().getValue()) ||
				StringUtils.equals(BusinessCodes.N003_AMENDMENT_ADVICE_NACK, tnxFile.getSub_tnx_type_code().getValue())) {
			getAmountDetailsForAmend(productCode,tnxFile,refId,responseJSON);
		}
		if (BusinessCodes.N001_TD.equals(productCode) && StringUtils.equals(BusinessCodes.N002_NEW, tnxFile.getTnx_type_code().getValue())) {
			setTenorPeriodValue(tnxFile,responseJSON, userLanguage);
		}
		if (BusinessCodes.N001_SI.equals(productCode) || BusinessCodes.N001_LC.equals(productCode) || BusinessCodes.N001_BG.equals(productCode)) {
			setParentAttachmentForTnx(tnxFile,responseJSON,userLanguage);
		}
		if (BusinessCodes.N001_SR.equals(productCode) || BusinessCodes.N001_SG.equals(productCode) || BusinessCodes.N001_BG.equals(productCode) || BusinessCodes.N001_LC.equals(productCode)|| BusinessCodes.N001_EL.equals(productCode)) {
			setParentBankCommentsForTnx(tnxFile, responseJSON, userLanguage);
		}
		String parentRefId = getParentReferenceIdIfAny(productCode, refId, tnxFile);
		if (parentRefId != null) {
		String parentProductCode = parentRefId.substring(0,2);
		if ((BusinessCodes.N001_TF.equals(productCode) && (BusinessCodes.N001_EC.equals(parentProductCode)  || BusinessCodes.N001_IC.equals(parentProductCode))) || 
				BusinessCodes.N001_FT.equals(productCode) || BusinessCodes.N001_SG.equals(productCode) || BusinessCodes.N001_LI.equals(productCode) || BusinessCodes.N001_LN.equals(productCode)) {
			setParentTransactionDetailsForOtherProducts(productCode, parentRefId, responseJSON, userLanguage);
		}
		if (BusinessCodes.N001_TF.equals(productCode) && 
				(BusinessCodes.N001_EL.equals(parentProductCode) || BusinessCodes.N001_LC.equals(parentProductCode))) {
			String parentTnxId = Utils.getParentTnxId(parentRefId,refId);
			setParentTransactionDetailsForTF(tnxFile, parentRefId, parentTnxId, responseJSON, userLanguage);
		}
		}
		if ((BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_EC.equals(productCode)) &&
		   (((BusinessCodes.N005_ACCEPTED).equals(tnxFile.getProd_stat_code().getValue())
			|| (BusinessCodes.N005_FINANCED).equals(tnxFile.getProd_stat_code().getValue())
			|| (BusinessCodes.N005_FINANCE_REJECTED).equals(tnxFile.getProd_stat_code().getValue())) && 
		    (BusinessCodes.N002_REPORTING).equals(tnxFile.getTnx_type_code().getValue()))){
			HashMap<String, String> childDetails = getChildReferenceIdIfAny(productCode, refId, tnxFile);
			setChildTransactionDetailsForOtherProducts(productCode, childDetails, responseJSON, userLanguage);
		} 
		if (BusinessCodes.N001_BG.equals(productCode) && StringUtils.equals(BusinessCodes.N002_AMEND,tnxFile.getTnx_type_code().getValue())) {
			setUndertakingAmountForAmend(tnxFile, refId, responseJSON); 
		}
		
		if (BusinessCodes.N047_BK_LOAN_REPRICING.equals(subProductCode)) {
			setOldLoansInProductFileSet(responseJSON, ((GTPUser) gtpRunData.getUser()).getLanguage(), tnxFile);
			formatProductFileSetAmt(responseJSON);
		}
		if(BusinessCodes.N001_LN.equals(productCode)) {
			getAmountDetailsForLoanAmend(productCode,tnxFile,refId,responseJSON, gtpRunData);
			if(BusinessCodes.N002_INQUIRE.equals(tnxFile.getTnx_type_code().toString())) {
				getScheduledAmountDetailsForLoanPaymant(productCode,tnxFile,refId,responseJSON, gtpRunData);
			}
		}
		if (BusinessCodes.N001_BG.equals(productCode)) {
			setChargeDetails(responseJSON, tnxFile);
		}
		responseJSON = XML.toJSONObject(XML.toString(responseJSON).replaceAll(REGEX_SIGNLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY)
				.replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_NULL_TAG, StringUtils.EMPTY),true);
		if(pendingApprovalValidationCheck && StringUtils.isNotBlank(gtpRunData.getParameters().getString("serverMessage"))) {
			responseJSON.put("serverMessage", gtpRunData.getParameters().getString("serverMessage"));
		}
		if (BusinessCodes.N001_BG.equals(productCode) || BusinessCodes.N001_LC.equals(productCode)) {
			setProvisionalStatus(tnxFile, responseJSON); 
		}
		setPropertyValues(responseJSON, productCode);
		updateAuditDetails(tnxFile, gtpRunData);
		if (!enableAmountSeparator) {
		    formatAmountDetails(responseJSON, productCode);
		}
		genericProductService.encodeSpecialCharactersForNestedFields(responseJSON, gtpRunData);
		genericProductService.encodeSpecialCharacters(responseJSON, gtpRunData);
		// converting bo_release_dttm and release_dttm date format ex: Tuesday, February 21, 2023 12:04:03 PM IST
		setBoReleaseDTTM(responseJSON,tnxFile,userLanguage, gtpRunData);
		setReleaseDTTM(responseJSON,tnxFile,userLanguage, gtpRunData);
		return responseJSON;
	}
	
	private void checkPendingBK(GTPRunData gtpRunData,TransactionProductFile tnxFile, String refId) {
		BulkPortlet bk = new BulkPortlet();
		gtpRunData.getParameters().add(TechnicalResourceProvider.REFERENCE_ID, refId);
		if(BusinessCodes.N015_DRAFT.equals(tnxFile.getSub_tnx_stat_code().getValue())) {
			gtpRunData.getParameters().add(TechnicalResourceProvider.MODE_CODE, BindingCodesResourceProvider.MODE_DRAFT);
		} else {
			gtpRunData.getParameters().add(TechnicalResourceProvider.MODE_CODE, BindingCodesResourceProvider.MODE_UNSIGNED);
		}
		bk.openPendingBK(gtpRunData);
	}
	

	private void setPropertyValues(JSONObject responseJSON, String productCode) {
		// TODO Auto-generated method stub
		if (BusinessCodes.N001_EL.equals(productCode)) {	
			responseJSON.put("displayElNarrative", DefaultResourceProvider.DISPLAY_EL_NARRATIVE);
		}
	}

	private void setUndertakingAmountForAmend(TransactionProductFile tnxFile, String refId, JSONObject responseJSON) throws GTPException  {
		MasterIssuedUndertakingFile bankerGuarantee = new MasterIssuedUndertakingFile();
		IssuedUndertakingFile bankerGuaranteeTnx = (IssuedUndertakingFile) tnxFile ;
		bankerGuarantee.retrieveFileFromExisting(refId);
		String orgBgAmt;
		String amtField = "bg_amt";
		String orgAmt = bankerGuarantee.getIssuedUndertaking().getBg_amt().getValue().toString();
		String currencyCode = bankerGuarantee.getIssuedUndertaking().getBg_cur_code().getValue();
		if ((((BusinessCodes.N003_AMEND_INC)
				.equals(tnxFile.getSub_tnx_type_code().getValue())) || ((BusinessCodes.N003_AMEND_DEC)
				.equals(tnxFile.getSub_tnx_type_code().getValue())))
				&& ((tnxFile.getTnx_amt().getValue() != null)
				&& tnxFile.getTnx_amt().getValue().compareTo(BigDecimal.ZERO) > 0))
		{
			if((BusinessCodes.N004_ACKNOWLEDGED).equals(tnxFile.getTnx_stat_code().getValue()) 
					&& !(BusinessCodes.N005_AMENDMENT_AWAITING_BENEFICIARY_APPROVAL).equals(tnxFile.getProd_stat_code().getValue())) {	
			orgBgAmt =  getFormattedAmount(getValueFromOriginalXML(responseJSON,tnxFile.getProduct_code().getValue(),amtField).toString(), 
					currencyCode);
			// orgBgDispVal = orgBgAmt;
			}
			else
			{
				orgBgAmt = orgAmt;
				orgBgAmt =  getFormattedAmount(orgBgAmt, currencyCode)	;
				// orgBgDispVal = (currencyCode.concat(" ").concat(orgBgAmt));
			}
			String newBgAmtDispVal = getFormattedAmount(bankerGuaranteeTnx.getIssuedUndertaking().getBg_amt().getValue().toString(), bankerGuaranteeTnx.getIssuedUndertaking().getBg_cur_code().getValue());
			responseJSON.put("bg_amt",newBgAmtDispVal);
			responseJSON.put("org_bg_amt", orgBgAmt);
		}
		
	}
	
	private void setTenorPeriodValue(TransactionProductFile tnxFile, JSONObject responseJSON, String userLanguage) {
		if(tnxFile.getProduct().getObjectData().getField(CUSTOM_TENOR) != null) {
			String customTenor = ((TermDeposit) tnxFile.getProduct()).getObjectData().getField(CUSTOM_TENOR).getStringValue();
			if (customTenor.equalsIgnoreCase(NO)) {
				String termCode = ((TermDeposit) tnxFile.getProduct()).getValue_date_term_code().getStringValue();
				String termValue = ((TermDeposit) tnxFile.getProduct()).getValue_date_term_number().getStringValue();
				String translationCode = null;
				if (StringUtils.isNotBlank(termValue) && Integer.valueOf(termValue) <= 1) {
					translationCode = CODE_C055_FOR_SINGLE_TIME_UNIT;
				} else {
					translationCode = CODE_C055;
				}
				try {
				String tenorPeriod = termValue.concat(" ").concat(Localization.getString(userLanguage, translationCode + "_" + termCode));
				responseJSON.put("tenor_period", tenorPeriod);
				} catch(MissingResourceException e) {
					LOG.error("Missing Resource Exception in setTenorPeriodValue " , e);
				}
			}
		}
	}

	private void setOldLoansInProductFileSet(JSONObject responseJSON, String language, TransactionProductFile tnxFile) {
		List crossReferences = tnxFile.getCrossReferences();
		String childRefId = null;
		if (crossReferences.size() > 0) {
			if (!responseJSON.has(PRODUCT_FILE_SET) || !(responseJSON.get(PRODUCT_FILE_SET) instanceof JSONObject)) {
				JSONObject productFileSet = new JSONObject();
				responseJSON.put(PRODUCT_FILE_SET, productFileSet);
			}
			for (Iterator iter = crossReferences.iterator(); iter.hasNext();) {
				CrossReference crossReference = (CrossReference) iter.next();
				childRefId = crossReference.getChild_ref_id().toString();
				MasterLoanFile masterFile = new MasterLoanFile();
				// Retrieve master file
				try {
					masterFile.retrieveFileFromExisting(childRefId);
					JSONObject jsonObject = XML.toJSONObject(masterFile.toXML(language)).getJSONObject(LN_TNX_RECORD);
					responseJSON.getJSONObject(PRODUCT_FILE_SET).accumulate(LN_TNX_RECORD, jsonObject);
				} catch (GTPException e) {
					LOG.error("Error while setting the old loans in product file set ", e);
				}
			}
		}
	}
	private void setMasterLoanData(JSONObject responseJSON, String language, TransactionProductFile tnxFile) {
		MasterLoanFile masterFile = new MasterLoanFile();
		if (!responseJSON.has("MASTER_DETAILS") || !(responseJSON.get("MASTER_DETAILS") instanceof JSONObject)) {
			JSONObject productFileSet = new JSONObject();
			responseJSON.put("MASTER_DETAILS", productFileSet);
		}
		// Retrieve master file
		try {
			masterFile.retrieveFileFromExisting(tnxFile.getRef_id().getValue());//LN2352135646541
			JSONObject jsonObject = XML.toJSONObject(masterFile.toXML(language)).getJSONObject(LN_TNX_RECORD);
			responseJSON.getJSONObject("MASTER_DETAILS").put(LN_TNX_RECORD, jsonObject);
		} catch (GTPException e) {
			LOG.error("Error while setting the master loans in master details", e);
		}
	}
	private String getParentReferenceIdIfAny(String productCode, String refId, TransactionProductFile tnxFile) throws GTPException {
		boolean areProductsAcceptable = (BusinessCodes.N001_FT.equals(productCode) || BusinessCodes.N001_TF.equals(productCode) || BusinessCodes.N001_SG.equals(productCode) || BusinessCodes.N001_LI.equals(productCode) || BusinessCodes.N001_LN.equals(productCode));
		String parentRefId = null;
		if (areProductsAcceptable)
		{
			parentRefId = getParentRefId(productCode, refId, tnxFile, null);
		}
		return parentRefId;
	}
	
	private HashMap<String, String> getChildReferenceIdIfAny(String productCode, String refId, TransactionProductFile tnxFile) throws GTPException {
		boolean areProductsAcceptable = (BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_EC.equals(productCode));
		HashMap<String,String> childDetails = null;
		if (areProductsAcceptable)
		{
			childDetails = getChildRefId(productCode, refId, tnxFile, null);
		}
		return childDetails;
	}
	private HashMap<String, String> getChildRefId(String productCode, String refId, TransactionProductFile tnxFile, MasterProductFile masterTnxFile) throws GTPException {
		boolean areProductsAcceptable = (BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_EC.equals(productCode));
		
		if(areProductsAcceptable) {
			List crossReferencesList = null;
			boolean isTnxHavingReqCrossRef = false;
			if (tnxFile != null) {
				crossReferencesList = tnxFile.getCrossReferences();
				boolean isCrossReferenceEmpty = (crossReferencesList == null || crossReferencesList.isEmpty() || crossReferencesList.size() == 0);
				if (!isCrossReferenceEmpty) {
					for (Iterator iter = crossReferencesList.iterator(); iter.hasNext();)
					{
						CrossReference crossReference = (CrossReference) iter.next();
						if (crossReference.getType_code().getValue().equals(BusinessCodes.N043_INITIATION_FROM)) {
							isTnxHavingReqCrossRef = true;
							break;
						}
					}
				}
				if (isCrossReferenceEmpty || !isTnxHavingReqCrossRef) {
					crossReferencesList = getCrossReferencesFromMasterFile(productCode, refId, masterTnxFile);
				}
			}
			if (BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_EC.equals(productCode)){
				String childRefId = null;
				String childTnxId = null;
				HashMap<String,String> childDetails = new HashMap<String,String>();
				boolean isCrossReferenceEmpty = (crossReferencesList == null || crossReferencesList.isEmpty() || crossReferencesList.size() == 0);
				if (!isCrossReferenceEmpty) {
					for (Iterator iter = crossReferencesList.iterator(); iter.hasNext();)
					{
						if (isTnxHavingReqCrossRef) {
							CrossReference crossReference = (CrossReference) iter.next();
							if (BusinessCodes.N001_TF.equals(crossReference.getChild_product_code().getValue())) {
							    childRefId = crossReference.getChild_ref_id().getValue();
							    childTnxId = crossReference.getChild_tnx_id().getValue();
								break;
							}
						} else {
							MasterCrossReference crossReference = (MasterCrossReference) iter.next();
							if (BusinessCodes.N001_TF.equals(crossReference.getChild_product_code().getValue())) {
								Integer crossRefID = crossReference.getCross_reference_id().getValue();
								CrossReference crossReferenceTnx = new CrossReference();
								crossReferenceTnx.retrieveFromDB(Integer.toString(crossRefID));
								if (crossReferenceTnx.getTnx_id() != null) {
									childRefId = crossReferenceTnx.getChild_ref_id().getValue();
								} 
								break;
							}
						}
					}
				}
				childDetails.put("childRefId",childRefId);
				childDetails.put("childTnxId",childTnxId);
				return childDetails;
			}
		}
		return null;
	}

	private String getParentRefId(String productCode, String refId, TransactionProductFile tnxFile, MasterProductFile masterTnxFile) throws GTPException {
		boolean areProductsAcceptable = (BusinessCodes.N001_FT.equals(productCode) || BusinessCodes.N001_TF.equals(productCode) || BusinessCodes.N001_SG.equals(productCode) || BusinessCodes.N001_LI.equals(productCode) || BusinessCodes.N001_LN.equals(productCode));
		
		if(areProductsAcceptable) {
			List crossReferencesList = null;
			boolean isMasterCrossRef = false;
			boolean isTnxHavingReqCrossRef = false;
			if (tnxFile != null) {
				crossReferencesList = tnxFile.getCrossReferences();
				boolean isCrossReferenceEmpty = (crossReferencesList == null || crossReferencesList.isEmpty() || crossReferencesList.size() == 0);
				if (!isCrossReferenceEmpty) {
					for (Iterator iter = crossReferencesList.iterator(); iter.hasNext();)
					{
						CrossReference crossReference = (CrossReference) iter.next();
						if (crossReference.getType_code().getValue().equals(BusinessCodes.N043_INITIATION_FROM)) {
							isTnxHavingReqCrossRef = true;
							break;
						}
					}
				}
				if (isCrossReferenceEmpty || !isTnxHavingReqCrossRef) {
					crossReferencesList = getCrossReferencesFromMasterFile(productCode, refId, masterTnxFile);
					isMasterCrossRef = true;
				}
			}
			String parentRefId = getRefIdFromCrossReferences(isMasterCrossRef, crossReferencesList);
			return parentRefId;
		}
		return null;
	}
	
	private String getRefIdFromCrossReferences(boolean isMasterCrossRef, List crossReferencesList) {
		boolean isCrossReferenceEmpty = (crossReferencesList == null || crossReferencesList.isEmpty() || crossReferencesList.size() == 0);
		if (isCrossReferenceEmpty) {
			return null;
		}
		if (isMasterCrossRef) {
			for (Iterator iter = crossReferencesList.iterator(); iter.hasNext();)
			{
				MasterCrossReference crossReference = (MasterCrossReference) iter.next();
				if (crossReference.getType_code().getValue().equals(BusinessCodes.N043_INITIATION_FROM) || crossReference.getType_code().getValue().equals(BusinessCodes.N043_REPRICING_OF)) {
					if(crossReference.getProduct_code() != null && crossReference.getChild_product_code() != null && 
							BusinessCodes.N001_SG.equals(crossReference.getProduct_code().getValue())) {
						if (crossReference.getProduct_code().getValue().equals(crossReference.getChild_product_code().getValue())) {
							return null;
						}
					}
					else {
						return crossReference.getRef_id().toString();
					}
				}
			}
		} else {
			for (Iterator iter = crossReferencesList.iterator(); iter.hasNext();)
			{
				CrossReference crossReference = (CrossReference) iter.next();
				if (crossReference.getType_code().getValue().equals(BusinessCodes.N043_INITIATION_FROM) || crossReference.getType_code().getValue().equals(BusinessCodes.N043_REPRICING_OF)) {
					if(crossReference.getProduct_code() != null && crossReference.getChild_product_code() != null && 
							BusinessCodes.N001_SG.equals(crossReference.getProduct_code().getValue())) {
						if (crossReference.getProduct_code().getValue().equals(crossReference.getChild_product_code().getValue())) {
							return null;
						}
					}
					else {
						return crossReference.getRef_id().toString();
					}				
				}
			}
		}
		return null;
	}

	private List getCrossReferencesFromMasterFile(String productCode, String refId, MasterProductFile masterTnxFile) throws GTPException {
		List crossReferencesList = null;
		if (masterTnxFile == null) {
			/**
			 * Retreiving master tnx file for getting the cross references since they are missing in product tnx file 
			 */
			MasterProductFile masterFile = ProductFactory.newMasterProductFile(productCode);
			masterFile.retrieveFileFromExisting(refId);
			crossReferencesList = masterFile.getCrossReferences();
		} else {
			crossReferencesList = masterTnxFile.getCrossReferences();
		}
		return crossReferencesList;
	}
	
	private void setChildTransactionDetailsForOtherProducts(String productCode, HashMap<String, String> childDetails, JSONObject responseJSON,
			String userLanguage) throws GTPException {
		boolean areProductsAcceptable = (BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_EC.equals(productCode));
		String childRefId = childDetails.get("childRefId");
		String childTnxId = childDetails.get("childTnxId");
		String proStatCode = responseJSON.getString("prod_stat_code").toString();
		if (areProductsAcceptable && childRefId != null)
		{
				String childProductCode = childRefId.substring(0,2);
				StringBuilder parentTagBuilder = new StringBuilder(childProductCode.toLowerCase());
				parentTagBuilder.append(TNX_RECORD);
				String childRecordTag = parentTagBuilder.toString();
				MasterProductFile masterFile;
				TransactionProductFile tnxFile;
				String childResponseData = null;
				try {
					if (childTnxId == null && !(proStatCode.equalsIgnoreCase(BusinessCodes.N005_FINANCE_REJECTED))) {
						masterFile = ProductFactory.newMasterProductFile(childProductCode);
						masterFile.retrieveFileFromExisting(childRefId);
						if (StringUtils.isNoneEmpty(masterFile.getRef_id().getStringValue())) {
						childResponseData = masterFile.toXML(userLanguage);
						}
					}
					else if (childTnxId != null) {
						tnxFile = ProductFactory.newTransactionProductFile(childProductCode);
						tnxFile.retrieveFileFromTnx(childRefId, childTnxId); 
						if (StringUtils.isNoneEmpty(tnxFile.getRef_id().getStringValue())) {
							childResponseData = tnxFile.toXML(userLanguage);
						}
					}					
				} catch (GTPException e) {
					LOG.error("GTP Exception Occurred");
					throw e;
				}
				if(childResponseData != null) {
				JSONObject childResultJSON = XML.toJSONObject(childResponseData);
				JSONObject tfRecord = (JSONObject)childResultJSON.get("tf_tnx_record");
				String tfType = Localization.getDecode(userLanguage, "N047", tfRecord.get("sub_product_code").toString());
				tfRecord.put("sub_product_code", tfType);
				childResultJSON.put("tf_tnx_record", tfRecord);
				responseJSON.put("child_details", childResultJSON.get(childRecordTag));
				}
		}
	}
	
	private void setParentTransactionDetailsForOtherProducts(String productCode, String parentRefId, JSONObject responseJSON,
			String userLanguage) throws GTPException {
		boolean areProductsAcceptable = (BusinessCodes.N001_FT.equals(productCode) || BusinessCodes.N001_TF.equals(productCode) ||
				BusinessCodes.N001_SG.equals(productCode) || BusinessCodes.N001_LI.equals(productCode) || 
				BusinessCodes.N001_LN.equals(productCode));

		if (areProductsAcceptable && parentRefId != null)
		{
				String parentProductCode = parentRefId.substring(0,2);
				StringBuilder parentTagBuilder = new StringBuilder(parentProductCode.toLowerCase());
				parentTagBuilder.append(TNX_RECORD);
				String parentRecordTag = parentTagBuilder.toString();
				MasterProductFile masterFile;
				try {
					masterFile = ProductFactory.newMasterProductFile(parentProductCode);
					masterFile.retrieveFileFromExisting(parentRefId);
					}
			    catch (GTPException e) {
					LOG.error("GTP Exception Occurred");
					throw e;
				}
				String parentResponseData = masterFile.toXML(userLanguage);
				JSONObject parentResultJSON = XML.toJSONObject(parentResponseData); 
				Object parentResultJSONObj = parentResultJSON.get(parentRecordTag);
				// Temp fix, set the bill amount from additional details. Ideal fix is to fetch complete data from tnx 
				if(BusinessCodes.N001_TF.equals(productCode) && (BusinessCodes.N001_LC.equals(parentProductCode) || BusinessCodes.N001_EL.equals(parentProductCode))) {
					JSONObject lcParentJSON = (JSONObject) parentResultJSONObj;
					parentResultJSONObj = lcParentJSON;
					 JSONArray addFields = (JSONArray) responseJSON.get(ADDITIONAL_FIELDS);
					 addFields.forEach(val -> {
						 JSONObject field = (JSONObject) val;
						 if (field.has("name") && field.get("name").equals("bill_amt_cur_code")) {
							 lcParentJSON.put("tnx_cur_code", field.get("value"));
						 }
						 if (field.has("name") && field.get("name").equals("bill_amt")) {
							 lcParentJSON.put("tnx_amt", field.get("value"));
						 }
						 
					 });
				}
				else if (BusinessCodes.N001_LC.equals(parentProductCode) && !BusinessCodes.N001_TF.equals(productCode)) {
					JSONObject lcParentJSON = (JSONObject) parentResultJSONObj;
					lcParentJSON.put("tnx_amt", masterFile.getAmt().getStringValue());
					lcParentJSON.put("tnx_cur_code", masterFile.getCur_code().getStringValue());
					parentResultJSONObj = lcParentJSON;
				}
				responseJSON.put("parent_details", parentResultJSONObj);
		}
	}
	
	private void setParentTransactionDetailsForTF(TransactionProductFile existingTnxFile, String parentRefId, String parentTnxId, JSONObject responseJSON, String userLanguage) throws GTPException {

	    if (parentRefId != null && parentTnxId != null) {
	        String parentProductCode = parentRefId.substring(0, 2);
	                StringBuilder parentTagBuilder = new StringBuilder(parentProductCode.toLowerCase());
	                parentTagBuilder.append(TNX_RECORD);
	                String parentRecordTag = parentTagBuilder.toString();

	                TransactionProductFile tnxFile = ProductFactory.newTransactionProductFile(parentProductCode);
	                tnxFile.retrieveFileFromTnx(parentRefId, parentTnxId);
	                String parentResponseData = tnxFile.toXML(userLanguage);
	                JSONObject parentResultJSON = XML.toJSONObject(parentResponseData);
	                responseJSON.put("parent_details", parentResultJSON.get(parentRecordTag));
	            }
	}
	
    private void getAmountDetailsForLoanAmend(String productCode, TransactionProductFile tnxFile, String refId,JSONObject responseJSON, RunData gtpRunData) throws GTPException {		
			if(BusinessCodes.N002_AMEND.equals(tnxFile.getTnx_type_code().getValue()) || BusinessCodes.N002_INQUIRE.equals(tnxFile.getTnx_type_code().getValue())
					|| BusinessCodes.N002_QUICK_LOAN_REPRICING.equals(tnxFile.getTnx_type_code().getValue()) || BusinessCodes.N002_REVERSE.equals(tnxFile.getTnx_type_code().getValue()) 
					&& responseJSON.has("ln_liab_amt")) {
				LoanFile file = (LoanFile) tnxFile;
 				if(!(BusinessCodes.N005_REJECTED).equals(tnxFile.getProd_stat_code().getValue())) {
					String lnLiabAmt = "0";
					String principal_amt = "0";
					String increase_amt ="0";
	                String convertedCalculatedValue = "";
	                BigDecimal calculatedValue = new BigDecimal("0");
	                BigDecimal tnxamtValue = new BigDecimal("0");
	                lnLiabAmt = responseJSON.get("ln_liab_amt").toString();
	
	                BigDecimal lnLiabAmtValue  = ConvertTools.stringAmountToBigDecimal(lnLiabAmt, gtpRunData);
	                
	                // In case of Increase tnx principal_amt will not be present Increase value will be mapped to tnx_amt  
	                if(BusinessCodes.N002_AMEND.equals(tnxFile.getTnx_type_code().getValue())|| BusinessCodes.N002_QUICK_LOAN_REPRICING.equals(tnxFile.getTnx_type_code().getValue()) ) {
	                	if(responseJSON.has("tnx_amt")) {
	                		increase_amt = responseJSON.get("tnx_amt").toString();
	                	}
	                	tnxamtValue = ConvertTools.stringAmountToBigDecimal(increase_amt, gtpRunData);
	                	// As current liab_Amt at tnx level also have increase amt added, Subtracting the increase amt 
	                	calculatedValue = lnLiabAmtValue.subtract(tnxamtValue);     
	                }
	                if(BusinessCodes.N002_INQUIRE.equals(tnxFile.getTnx_type_code().getValue())) {
	                	if(responseJSON.has("principal_amt")) {
		                    principal_amt = responseJSON.get("principal_amt").toString();
						}
	                	tnxamtValue = ConvertTools.stringAmountToBigDecimal(principal_amt, gtpRunData);
	                	calculatedValue = lnLiabAmtValue.add(tnxamtValue);
	                }	
	                try {                    
	                    convertedCalculatedValue = ConvertTools.bigDecimalToAmountString(calculatedValue,null ,((GTPUser) gtpRunData.getUser()).getLanguage());
		                if(BusinessCodes.N002_REVERSE.equals(tnxFile.getTnx_type_code().getValue())) {
		                	convertedCalculatedValue = lnLiabAmt;
		                }
	               }catch(Exception e) {
	                   convertedCalculatedValue = "";
	               }					
					responseJSON.put("org_ln_liab_amt", convertedCalculatedValue);	
					} else {
					responseJSON.put("org_ln_liab_amt", responseJSON.get("ln_liab_amt").toString());
				}
			}
	}
    
    private void getScheduledAmountDetailsForLoanPaymant(String productCode, TransactionProductFile tnxFile, String refId,JSONObject responseJSON, RunData gtpRunData) throws GTPException {		

		LoanFile file = (LoanFile) tnxFile;
		BigDecimal schedulePrincipal = BigDecimal.ZERO;
		BigDecimal scheduleInterest = BigDecimal.ZERO;
		 if (file.getLoan().getScheduled_principal_amount() != null &&
				 file.getLoan().getScheduled_principal_amount().getValue() != null) {
			 schedulePrincipal = file.getLoan().getScheduled_principal_amount().getValue();
		 }
		
		 if (file.getLoan().getScheduled_interest_amount() != null &&
				 file.getLoan().getScheduled_interest_amount().getValue() != null) {
			 scheduleInterest = file.getLoan().getScheduled_interest_amount().getValue();
		 }	
		responseJSON.put("totalScheduleAmount", schedulePrincipal.add(scheduleInterest));
	
}
	
    private void getAmountDetailsForAmend(String productCode, TransactionProductFile tnxFile, String refId,JSONObject responseJSON) throws GTPException {
		if(DefaultResourceProvider.isSwift2019Enabled() && (productCode.equals(BusinessCodes.N001_LC) || productCode.equals(BusinessCodes.N001_SI) || productCode.equals(BusinessCodes.N001_EC)
			|| productCode.equals(BusinessCodes.N001_EL))) {
			MasterProductFile existingFile = ProductFactory.newMasterProductFile(productCode);
			// retrieve values from existing existing file
			existingFile.retrieveFileFromExisting(refId);
			MasterLetterOfCredit letterOfCredit = null;
			MasterExportLetterOfCredit exportLetterOfCredit = null;
			ExportLetterOfCredit elTnx = null;
			LetterOfCredit lcTnx = null;
			MasterExportCollection exportCollection = null;
			String amtField = "lc_amt";
			String currencyCode = "";
			String orgAMt = "";
			String newAvlAmt = "";
			if((BusinessCodes.N001_LC).equals(productCode))
			{
				MasterLetterOfCreditFile masterFile = (MasterLetterOfCreditFile) existingFile ;
				letterOfCredit = masterFile.getLetterOfCredit();
				currencyCode = letterOfCredit.getCur_code().getValue().toString();
				lcTnx = (LetterOfCredit) tnxFile.getProduct();
				if (lcTnx.getLc_available_amt() != null && lcTnx.getLc_available_amt().getValue() != null) {					
					newAvlAmt = lcTnx.getLc_available_amt().getValue().toString();
				}
				orgAMt = letterOfCredit.getLc_amt().getValue().toString();
			}
			if((BusinessCodes.N001_EL).equals(productCode))
			{
				MasterExportLetterOfCreditFile masterFile = (MasterExportLetterOfCreditFile) existingFile ;
				exportLetterOfCredit = masterFile.getExportLetterOfCredit();
				currencyCode = exportLetterOfCredit.getCur_code().getValue().toString();
				elTnx = (ExportLetterOfCredit) tnxFile.getProduct();	
				if (elTnx.getLc_available_amt() != null && elTnx.getLc_available_amt().getValue() != null) {					
					newAvlAmt = elTnx.getLc_available_amt().getValue().toString();
				}
				
				orgAMt = exportLetterOfCredit.getLc_amt().getValue().toString();
			}
			if((BusinessCodes.N001_SI).equals(productCode)) 
			{
				MasterStandbyIssuedFile masterFile = (MasterStandbyIssuedFile) existingFile ;
				letterOfCredit = masterFile.getLetterOfCredit();
				currencyCode = letterOfCredit.getCur_code().getValue().toString();
				orgAMt = letterOfCredit.getLc_amt().getValue().toString();
			}
			if((BusinessCodes.N001_EC).equals(productCode))
			{
				MasterExportCollectionFile  masterFile = (MasterExportCollectionFile) existingFile;
				exportCollection = masterFile.getExportCollection();
				amtField = "ec_amt";
				currencyCode = exportCollection.getCur_code().getValue().toString();
				orgAMt = exportCollection.getEc_amt().getValue().toString();
			}
			
			String orgLcDispVal;
			String orgLcAmt;
			String newAvlDisplayAmt = "";
			
			if ((((BusinessCodes.N003_AMEND_INC).equals(tnxFile.getSub_tnx_type_code().getValue()))
					|| ((BusinessCodes.N003_AMEND_DEC).equals(tnxFile.getSub_tnx_type_code().getValue())))
					&& ((tnxFile.getTnx_amt().getValue() != null)
					&& tnxFile.getTnx_amt().getValue().compareTo(BigDecimal.ZERO) > 0))
			{
				if((BusinessCodes.N004_ACKNOWLEDGED).equals(tnxFile.getTnx_stat_code().getValue()) 
						&& !(BusinessCodes.N005_AMENDMENT_AWAITING_BENEFICIARY_APPROVAL).equals(tnxFile.getProd_stat_code().getValue())) {			
					
					if((BusinessCodes.N001_EC).equals(productCode))
                    {   
						ExportCollectionFile exportCollectionFile = (ExportCollectionFile) tnxFile;
						String originalAmount = getOriginalECAmountFromSubTnxTypeCode(exportCollectionFile.getExportCollection().getEc_amt().getValue(),tnxFile.getTnx_amt().getValue(),tnxFile.getSub_tnx_type_code().getValue());
						orgLcAmt = getFormattedAmount(originalAmount,currencyCode);
                    }
					else
					{
						orgLcAmt =  getFormattedAmount(getValueFromOriginalXML(responseJSON,productCode,amtField).toString(), 
								currencyCode);
					}
					orgLcDispVal = (currencyCode.concat(" ").concat(orgLcAmt));
				  } else {
					  if(newAvlAmt != null) {
						  newAvlDisplayAmt = getFormattedAmount(newAvlAmt, currencyCode);
					  }
					orgLcAmt = orgAMt;
					orgLcAmt =  getFormattedAmount(orgLcAmt, currencyCode);
					orgLcDispVal = (currencyCode.concat(" ").concat(orgLcAmt));
				  }
				String tnxAmtDispVal = getFormattedAmount(tnxFile.getTnx_amt().getValue().toString(), tnxFile.getCur_code().getValue());
				tnxAmtDispVal = ((tnxFile.getCur_code().getValue().toString()).
						concat(" ").concat(tnxAmtDispVal));
				String newLcAmtDispVal = getFormattedAmount(tnxFile.getAmt().getValue().toString(), tnxFile.getCur_code().getValue());
				newLcAmtDispVal = ((tnxFile.getCur_code().getValue().toString()).
						concat(" ").concat(newLcAmtDispVal));
				newAvlDisplayAmt = ((tnxFile.getCur_code().getValue().toString()).
						concat(" ").concat(newAvlDisplayAmt));
				
				responseJSON.put("org_lc_amt", orgLcDispVal);
				responseJSON.put("tnx_disp_amt",tnxAmtDispVal);
				responseJSON.put("newLc_disp_amt",newLcAmtDispVal);
				responseJSON.put("new_avl_disp_amt", newAvlDisplayAmt);
			}
			if((BusinessCodes.N001_EL).equals(productCode) &&
				(StringUtils.equals(BusinessCodes.N003_AMENDMENT_ADVICE_ACK, tnxFile.getSub_tnx_type_code().getValue()) ||
				StringUtils.equals(BusinessCodes.N003_AMENDMENT_ADVICE_NACK, tnxFile.getSub_tnx_type_code().getValue()))) {
				if(newAvlAmt != null) {
					  newAvlDisplayAmt = getFormattedAmount(newAvlAmt, currencyCode);
					  newAvlDisplayAmt = ((tnxFile.getCur_code().getValue().toString()).
								concat(" ").concat(newAvlDisplayAmt));
					  responseJSON.put("new_avl_disp_amt", newAvlDisplayAmt);
				  }

				if(tnxFile.getCrossReferences().size()>0) {
					List crossReference = tnxFile.getCrossReferences();
					String parentTnxId;
					for (Iterator iter = crossReference.iterator(); iter.hasNext();)
					{
						CrossReference crossRef = (CrossReference) iter.next();
						parentTnxId = crossRef.getTnx_id().getValue();
						TransactionProductFile crossRefTnxFile = ProductFactory.newTransactionProductFile(BusinessCodes.N001_EL);
						crossRefTnxFile.retrieveFileFromTnx(refId, parentTnxId);
						ExportLetterOfCredit elc = (ExportLetterOfCredit) crossRefTnxFile.getProduct();
						
						if(DefaultResourceProvider.AVAILABLE_AMOUNT_ENABLED && elc.getLc_available_amt().getValue() != null ) {
							newAvlDisplayAmt = elc.getLc_available_amt().getValue().toString();
							newAvlDisplayAmt= getFormattedAmount(newAvlDisplayAmt, tnxFile.getCur_code().getValue());
							newAvlDisplayAmt = ((tnxFile.getCur_code().getValue().toString()).
									concat(" ").concat(newAvlDisplayAmt));
							responseJSON.put("new_avl_disp_amt", newAvlDisplayAmt);
							
						}
						String newLcAmtDispVal = getFormattedAmount(tnxFile.getAmt().getValue().toString(), tnxFile.getCur_code().getValue());
						newLcAmtDispVal = ((tnxFile.getCur_code().getValue().toString()).
								concat(" ").concat(newLcAmtDispVal));
						
						responseJSON.put("newLc_disp_amt", newLcAmtDispVal);
						
					}
				}
				}
			}
	}

	
	private String getOriginalECAmountFromSubTnxTypeCode(BigDecimal ecAmount, BigDecimal tnxAmt,String subTnxTypdeCode )
	{   
		BigDecimal originalAmt = new BigDecimal("0.0") ;
		if((BusinessCodes.N003_AMEND_INC).equals(subTnxTypdeCode))
		{
			originalAmt = ecAmount.subtract(tnxAmt);
		}
		else if((BusinessCodes.N003_AMEND_DEC).equals(subTnxTypdeCode))
		{
			originalAmt = ecAmount.add(tnxAmt);
		}
		return originalAmt.toString();
	}
	
	private Object getValueFromOriginalXML (JSONObject responseJSON,String productCode, String field) {
        Object value = null;
        if(responseJSON.has(ORIGINAL_XML) && responseJSON.get(ORIGINAL_XML) != null && responseJSON.get(ORIGINAL_XML) instanceof JSONObject) {
            JSONObject originalXMLJsonObj = responseJSON.getJSONObject(ORIGINAL_XML);
            StringBuilder sb = new StringBuilder(productCode.toLowerCase());
            sb.append(TNX_RECORD);
            JSONObject orgXMLProductObject = originalXMLJsonObj.getJSONObject(sb.toString());
            if (orgXMLProductObject.has(field)) {
                value = orgXMLProductObject.get(field);
            }
        }
        else if(responseJSON.has(field) && responseJSON.get(field) != null)
        {
        	value = responseJSON.get(field);
        }
        return value;
    }
	
	private void setBoReleaseDTTM(JSONObject responseJSON, TransactionProductFile tnxFile, String userLanguage, GTPRunData gtpRunData) {
		Timestamp timestampDate = null;
		
		if(responseJSON.has("bo_release_dttm"))  {
			if ((tnxFile.getBo_release_dttm()) != null && (tnxFile.getBo_release_dttm().getValue()) != null) {
		     responseJSON.remove("bo_release_dttm");
		     String convertedDate = Utils.transformNiceDate(tnxFile.getBo_release_dttm().getValue(),userLanguage);
		     timestampDate =  ConvertTools.stringDateTimeToTimestamp(convertedDate,userLanguage);
		     responseJSON.put("bo_release_dttm", Utils.transformNiceDate(
						timestampDate,gtpRunData.getGtpUser(),Utils.FULL,Utils.FULL));
		    }
		}
		else {
		   if((tnxFile.getBo_release_dttm()) != null && (tnxFile.getBo_release_dttm().getValue()) != null ) {
			   String timestampDate11 = Utils.transformNiceDate(tnxFile.getBo_release_dttm().getValue(),userLanguage);
			     timestampDate =  ConvertTools.stringDateTimeToTimestamp(timestampDate11,userLanguage);
			     responseJSON.put("bo_release_dttm", Utils.transformNiceDate(
							timestampDate,gtpRunData.getGtpUser(),Utils.FULL,Utils.FULL));
		   }
		}
    }
	
	private void setReleaseDTTM(JSONObject responseJSON, TransactionProductFile tnxFile, String userLanguage, GTPRunData gtpRunData) {
		Timestamp timestampDate = null;
		if(responseJSON.has("release_dttm"))  {
			if ((tnxFile.getRelease_dttm()) != null && (tnxFile.getRelease_dttm().getValue()) != null) {
		     responseJSON.remove("release_dttm");
		     String convertedDate = new SimpleDateFormat(
		    		 Localization.getGTPString(userLanguage, TechnicalResourceProvider.DATE_TIME_FORMAT).trim()).format(tnxFile.getRelease_dttm().getValue());
		     timestampDate =  ConvertTools.stringDateTimeToTimestamp(convertedDate,userLanguage);
		     responseJSON.put("release_dttm", Utils.transformNiceDate(
						timestampDate,gtpRunData.getGtpUser(),Utils.FULL,Utils.FULL));
		    }
		}
		else {
		   if((tnxFile.getRelease_dttm()) != null && (tnxFile.getRelease_dttm().getValue()) != null ) {
			   String timestampDate11 = Utils.transformNiceDate(tnxFile.getRelease_dttm().getValue());
			     timestampDate =  ConvertTools.stringDateTimeToTimestamp(timestampDate11,userLanguage);
			     responseJSON.put("release_dttm", Utils.transformNiceDate(
							timestampDate,gtpRunData.getGtpUser(),Utils.FULL,Utils.FULL));
		   }
		}
    }

	private void setMasterNarrativeForTnx(String productCode, TransactionProductFile tnxFile, String refId) throws GTPException {
	  
		MasterProductFile existingFile = ProductFactory.newMasterProductFile(productCode);
	  
	  if (StringUtils.equals(BusinessCodes.N002_AMEND, tnxFile.getTnx_type_code().getValue())|| StringUtils.equals(BusinessCodes.N002_REPORTING, tnxFile.getTnx_type_code().getValue()))
	  {
		existingFile.retrieveFileFromExisting(refId);
		if(DefaultResourceProvider.isSwift2018Enabled() && productCode.equals(BusinessCodes.N001_LC))
		{
			MasterLetterOfCreditFile masterFile = (MasterLetterOfCreditFile) existingFile ;
			  
			((LetterOfCreditFile)tnxFile).getNarrative_goods_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_goods().getText(),existingFile,productCode));
			((LetterOfCreditFile)tnxFile).getNarrative_additional_instuction_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_additional_instructions().getText(),existingFile,productCode));
			((LetterOfCreditFile)tnxFile).getNarrative_documents_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_documents_required().getText(),existingFile,productCode));
			((LetterOfCreditFile)tnxFile).getNarrative_spcl_bene_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_beneficiary().getText(),existingFile,productCode));
			((LetterOfCreditFile)tnxFile).getNarrative_special_recvbank_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_beneficiary().getText(),existingFile,productCode));

		}
		if(DefaultResourceProvider.isSwift2018Enabled() && productCode.equals(BusinessCodes.N001_SI))
		{
			MasterStandbyIssuedFile masterFile = (MasterStandbyIssuedFile) existingFile ;
			((StandbyIssuedFile)tnxFile).getNarrative_goods_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_goods().getText(),existingFile,productCode));
			((StandbyIssuedFile)tnxFile).getNarrative_additional_instuction_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_additional_instructions().getText(),existingFile,productCode));
			((StandbyIssuedFile)tnxFile).getNarrative_documents_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_documents_required().getText(),existingFile,productCode));
			((StandbyIssuedFile)tnxFile).getNarrative_spcl_bene_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_beneficiary().getText(),existingFile,productCode));
			((StandbyIssuedFile)tnxFile).getNarrative_special_recvbank_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_recvbank().getText(),existingFile,productCode));

		}
	  }
		if(DefaultResourceProvider.isSwift2018Enabled() && productCode.equals(BusinessCodes.N001_SR))
		{
			existingFile.retrieveFileFromExisting(refId);
			MasterStandbyReceivedFile masterFile = (MasterStandbyReceivedFile) existingFile ;
			((StandbyReceivedFile)tnxFile).getNarrative_goods_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_goods().getText(),existingFile,productCode));
			((StandbyReceivedFile)tnxFile).getNarrative_additional_instructions_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_additional_instructions().getText(),existingFile,productCode));
			((StandbyReceivedFile)tnxFile).getNarrative_documents_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_documents_required().getText(),existingFile,productCode));
			((StandbyReceivedFile)tnxFile).getNarrative_special_beneficiary_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_beneficiary().getText(),existingFile,productCode));
			((StandbyReceivedFile)tnxFile).getNarrative_special_recvbank_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_recvbank().getText(),existingFile,productCode));
			  if (StringUtils.isEmpty(((StandbyReceivedFile)tnxFile).getNarrative_goods().getText().getStringValue()))
			  {
				((StandbyReceivedFile)tnxFile).getNarrative_goods().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_goods().getText(),existingFile,productCode));
			  }
			  if (StringUtils.isEmpty(((StandbyReceivedFile)tnxFile).getNarrative_documents_required().getText().getStringValue()))
			  {
				((StandbyReceivedFile)tnxFile).getNarrative_documents_required().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_documents_required().getText(),existingFile,productCode));
			  }
			  if (StringUtils.isEmpty(((StandbyReceivedFile)tnxFile).getNarrative_additional_instructions().getText().getStringValue()))
			  {
				((StandbyReceivedFile)tnxFile).getNarrative_additional_instructions().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_additional_instructions().getText(),existingFile,productCode));
			  }
			  if (StringUtils.isEmpty(((StandbyReceivedFile)tnxFile).getNarrative_special_beneficiary().getText().getStringValue()))
			  {
				((StandbyReceivedFile)tnxFile).getNarrative_special_beneficiary().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_beneficiary().getText(),existingFile,productCode));
			  }
			  if (StringUtils.isEmpty(((StandbyReceivedFile)tnxFile).getNarrative_special_recvbank().getText().getStringValue()))
			  {
				((StandbyReceivedFile)tnxFile).getNarrative_special_recvbank().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_recvbank().getText(),existingFile,productCode));
			  }
		}
		if(DefaultResourceProvider.isSwift2018Enabled() && productCode.equals(BusinessCodes.N001_EL))
		{
			existingFile.retrieveFileFromExisting(refId);
			MasterExportLetterOfCreditFile masterFile = (MasterExportLetterOfCreditFile) existingFile ;
			((ExportLetterOfCreditFile)tnxFile).getNarrative_goods_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_goods().getText(),existingFile,productCode));
			((ExportLetterOfCreditFile)tnxFile).getNarrative_additional_instructions_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_additional_instructions().getText(),existingFile,productCode));
			((ExportLetterOfCreditFile)tnxFile).getNarrative_documents_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_documents_required().getText(),existingFile,productCode));
			((ExportLetterOfCreditFile)tnxFile).getNarrative_special_beneficiary_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_beneficiary().getText(),existingFile,productCode));
			((ExportLetterOfCreditFile)tnxFile).getNarrative_special_recvbank_master().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_recvbank().getText(),existingFile,productCode));
			if (StringUtils.equals(BusinessCodes.N002_AMEND, tnxFile.getTnx_type_code().getValue()) || StringUtils.equals(BusinessCodes.N002_REPORTING, tnxFile.getTnx_type_code().getValue())) {
				
			  if (StringUtils.isEmpty(((ExportLetterOfCreditFile)tnxFile).getNarrative_goods().getText().getStringValue()))
			  {
				((ExportLetterOfCreditFile)tnxFile).getNarrative_goods().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_goods().getText(),existingFile,productCode));
			  } 
			  if (StringUtils.isEmpty(((ExportLetterOfCreditFile)tnxFile).getNarrative_documents_required().getText().getStringValue()))
			  {
				((ExportLetterOfCreditFile)tnxFile).getNarrative_documents_required().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_documents_required().getText(),existingFile,productCode));
			  }
			  if (StringUtils.isEmpty(((ExportLetterOfCreditFile)tnxFile).getNarrative_additional_instructions().getText().getStringValue()))
			  {
				((ExportLetterOfCreditFile)tnxFile).getNarrative_additional_instructions().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_additional_instructions().getText(),existingFile,productCode));
			  }
			  if (StringUtils.isEmpty(((ExportLetterOfCreditFile)tnxFile).getNarrative_special_beneficiary().getText().getStringValue()))
			  {
				((ExportLetterOfCreditFile)tnxFile).getNarrative_special_beneficiary().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_beneficiary().getText(),existingFile,productCode));
			  } 
			  if (StringUtils.isEmpty(((ExportLetterOfCreditFile)tnxFile).getNarrative_special_recvbank().getText().getStringValue()))
			  {
				((ExportLetterOfCreditFile)tnxFile).getNarrative_special_recvbank().setText(Utils.getMasterDataForTnx(tnxFile , masterFile.getNarrative_special_recvbank().getText(),existingFile,productCode));
			  }
			}
	  }
	}
// to reset the narrative and freeformat text empty
	private MasterProductFile resetMasterNarrative(MasterProductFile masterFile, String productCode) {
		if (productCode.equals(BusinessCodes.N001_LC)) {
			((MasterLetterOfCreditFile) masterFile).getFree_format_text().getText().setValue("");
		} else if (productCode.equals(BusinessCodes.N001_BG)) {
			((MasterIssuedUndertakingFile) masterFile).getFree_format_text().getText().setValue("");
			((MasterIssuedUndertakingFile) masterFile).getAmd_details().getText().setValue("");
		}
		return masterFile;
	}
	
	@Override
	public JSONObject getMasterDetails(GTPRunData gtpRunData) throws GTPException
	{	
		String refId = gtpRunData.getParameters().get(TechnicalResourceProvider.REFERENCE_ID);
		String productCode = gtpRunData.getParameters().get(TechnicalResourceProvider.PRODUCT_CODE);
        boolean enableAmountSeparator = DefaultResourceProvider.ENABLE_AMOUNT_SEPARATOR;
		List<String> allProducts = ProductFactory.getAvailableProductsList();
		List<ValidationFailureForRestAPI> vf = new ArrayList<>();
		if(!allProducts.contains(productCode) || !Utils.checkReferenceIdExists(refId, "master"))
		{
			OpenAPIUtil.addFailureDetailsForRestAPI(gtpRunData, "GET_DETAILS_REFID_INVALID", REFID, refId ,vf , null);
			throw new ValidationFieldExceptionForRestAPI(vf);
		}
		if(!Utils.validateRefId(String.valueOf(gtpRunData.getGtpUser().getCompanyId()),productCode, refId, null))
		{
			throw new UnauthorizedException(UNAUTHORIZED);
		}
		MasterProductFile masterFile = ProductFactory
				.newMasterProductFile(productCode);
		// Using below flag to load the parent transaction details only.
		// Currently the flag has been used for Bulk only.
		masterFile.setOnlyParentDataRequired(true);
		masterFile.retrieveFileFromExisting(refId);
		this.setMainBankList(productCode, gtpRunData, masterFile);
		String entity = masterFile.getEntity().getStringValue();
		String subProductCode = masterFile.getSub_product_code().getValue();
		if(StringUtils.isNotBlank(entity))
		{
			OpenAPIUtil.checkProductPermission(productCode, subProductCode, gtpRunData, entity);
		}
		else
		{
			OpenAPIUtil.checkProductPermission(productCode, subProductCode, gtpRunData, null);
		}
		masterFile = resetMasterNarrative(masterFile, productCode);
		TransactionProductFile tnxFile = getTnxFileFRomMasterFile(productCode, masterFile, refId);
		OpenAPIUtil.validateSetup(gtpRunData, tnxFile);
		validateEntity(gtpRunData, masterFile.getEntity().getValue());
		setUtilizedAmount(productCode, masterFile, refId, "00000000000000", null, null);
		retrieveNtrfFlagVal(productCode, masterFile);
		AdditionalFields additionalFields = OpenAPIUtil.addAdditionalFields(masterFile, ((GTPUser) gtpRunData.getUser()).getLanguage());
		String responseData = masterFile.toXML(((GTPUser) gtpRunData.getUser()).getLanguage());
		JSONObject resultJSON = XML.toJSONObject(responseData.replaceAll(REGEX_SIGNLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY)
				.replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_NULL_TAG, StringUtils.EMPTY),true);
		if(productCode.equals(BusinessCodes.N001_LC)) {
		checkCreditAvaialbleWith(resultJSON,gtpRunData);
		}
		JSONObject responseJSON = new JSONObject(resultJSON.getJSONObject(resultJSON.keys().next()).toString());
		if (!enableAmountSeparator) {
		    formatAmountDetails(responseJSON, productCode);
		}
		setAdditionalFields(responseJSON, additionalFields);
		String userLanguage = ((GTPUser) gtpRunData.getUser()).getLanguage();
		setBackToBackTnx(productCode, tnxFile.getProduct().getObjectData(), responseJSON, userLanguage);
		setDocsSendModeForEc(productCode, responseJSON, masterFile);
		if (BusinessCodes.N001_TD.equals(productCode) && StringUtils.equals(BusinessCodes.N002_NEW, tnxFile.getTnx_type_code().getValue())) {
			setTenorPeriodValue(tnxFile,responseJSON, userLanguage);
		}
		if (BusinessCodes.N001_SR.equals(productCode) || BusinessCodes.N001_SG.equals(productCode)) {
			setParentBankCommentsForTnx(tnxFile, responseJSON, userLanguage);
		}
		String parentRefId = getParentReferenceIdIfAny(productCode, refId, tnxFile);
		if (parentRefId != null) {
		String parentProductCode = parentRefId.substring(0,2);
		if ((BusinessCodes.N001_TF.equals(productCode) && (BusinessCodes.N001_EC.equals(parentProductCode)  || BusinessCodes.N001_IC.equals(parentProductCode))) || 
				BusinessCodes.N001_SG.equals(productCode) || BusinessCodes.N001_LI.equals(productCode) || BusinessCodes.N001_LN.equals(productCode)) {
			setParentTransactionDetailsForOtherProducts(productCode, parentRefId, responseJSON, userLanguage);
		}
		
		if (BusinessCodes.N001_TF.equals(productCode) && 
				(BusinessCodes.N001_EL.equals(parentProductCode) || BusinessCodes.N001_LC.equals(parentProductCode))) {
			String parentTnxId = Utils.getParentTnxId(parentRefId,refId);
			setParentTransactionDetailsForTF(tnxFile, parentRefId, parentTnxId, responseJSON, userLanguage);
		}
		}
		if (BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_EC.equals(productCode)) {
			HashMap<String, String> childDetails = getChildReferenceIdIfAny(productCode, refId, tnxFile);
			setChildTransactionDetailsForOtherProducts(productCode, childDetails, responseJSON, userLanguage);
		}
		if (BusinessCodes.N047_BK_LOAN_REPRICING.equals(subProductCode)) {
			setOldLoansInProductFileSet(responseJSON, ((GTPUser) gtpRunData.getUser()).getLanguage(), tnxFile);
		}
		if (BusinessCodes.N001_LN.equals(productCode)) {
			setMasterLoanData(responseJSON, ((GTPUser) gtpRunData.getUser()).getLanguage(), tnxFile);
		}
		if (BusinessCodes.N001_BG.equals(productCode) || BusinessCodes.N001_LC.equals(productCode)) {
			setProvisionalStatus(tnxFile, responseJSON); 
		}
		if (BusinessCodes.N001_BG.equals(productCode)) {
			setChargeDetails(responseJSON, tnxFile);
		}
		boolean pendingApprovalValidationCheck = false;
		if(BusinessCodes.N001_FT.equals(productCode)) {
			FundTransferPortlet ft = new FundTransferPortlet();
			gtpRunData.getParameters().add(TechnicalResourceProvider.MODE_CODE, BindingCodesResourceProvider.MODE_UNSIGNED);
			pendingApprovalValidationCheck = true;
			ft.openExistingFT(gtpRunData);
		}
		if(pendingApprovalValidationCheck && StringUtils.isNotBlank(gtpRunData.getParameters().getString("serverMessage"))) {
			responseJSON.put("serverMessage", gtpRunData.getParameters().getString("serverMessage"));
		}
		updateAuditDetails(masterFile, gtpRunData);
		genericProductService.encodeSpecialCharactersForNestedFields(responseJSON, gtpRunData);
		genericProductService.encodeSpecialCharacters(responseJSON, gtpRunData);
		return responseJSON;
	}
	
	private void checkCreditAvaialbleWith(JSONObject resultJSON, GTPRunData gtpRunData)
	{
		if(resultJSON.getJSONObject(LC_TNX_RECORD).has(CREDIT_AVIALABLE_WITH_BANK) && !resultJSON.getJSONObject(LC_TNX_RECORD).getJSONObject(CREDIT_AVIALABLE_WITH_BANK).has(TYPE)) {
			if(resultJSON.getJSONObject(LC_TNX_RECORD).has(CREDIT_AVIALABLE_WITH_BANK_TYPE)) {
			String type = resultJSON.getJSONObject(LC_TNX_RECORD).getString(CREDIT_AVIALABLE_WITH_BANK_TYPE);
			resultJSON.getJSONObject(LC_TNX_RECORD).getJSONObject(CREDIT_AVIALABLE_WITH_BANK).put(TYPE, getCreditAvailableWithType(type,gtpRunData));
		}
		}
	}

	private String getCreditAvailableWithType(String type, GTPRunData gtpRunData)
	{
		GTPUser user = (GTPUser) gtpRunData.getUser();
		if(type.equals(Localization.getGTPString(user.getLanguage(), "ISSUING_BANK"))) {
			return BusinessCodes.N008_ISSUING_BANK;
		}
		if(type.equals(Localization.getGTPString(user.getLanguage(), "ADVISING_BANK"))) {
			return BusinessCodes.N008_ADVISING_BANK;
		}
		if(type.equals(Localization.getGTPString(user.getLanguage(), "ANY_BANK"))) {
			return BusinessCodes.N008_ADVISE_THRU_BANK;
		}
		return type;
	}

	private void setMainBankList(String productCode, GTPRunData gtpRunData, MasterProductFile masterFile) {
		if (BusinessCodes.N001_IR.equals(productCode)) {
		try {
			masterFile.initializeListOfMainBanks(gtpRunData);
		} catch (GTPException e) {
			// TODO Auto-generated catch block
			Log.info("No Main Bank Listed");
		}
		}
	}

	private JSONObject setAdditionalFields(JSONObject responseJSON, AdditionalFields additionalFields)
	{
		if(additionalFields.isEmpty())
			return responseJSON;
		for(AdditionalField field : additionalFields)
		{
			if(responseJSON.has(field.getName()))
				responseJSON.remove(field.getName());
		}
		responseJSON.put(ADDITIONAL_FIELDS, additionalFields);
		return responseJSON;
	}

	private void formatOriginalXMLObjAmountField(JSONObject obj,String productCode){
		Map<String,Map<String,String>> mapXmlField = amountXMLMap.get("amountXMLMap");
		Map<String,String> xmlCurrencyMap = mapXmlField.get(productCode);
		StringBuilder sb = new StringBuilder(productCode.toLowerCase());
		sb.append(TNX_RECORD);
		JSONObject childObj = obj.has(sb.toString()) ? obj.getJSONObject(sb.toString()): null ;
		if(xmlCurrencyMap != null) {
			callGenericAmountFormatter(childObj,xmlCurrencyMap);
		}
	}
	
	private void callGenericAmountFormatter(JSONObject obj, Map<String, String> productMap){
			for (Map.Entry<String,String> entry : productMap.entrySet()) {
				String key = entry.getKey();
				if (obj != null && obj.has(key)) {
					Object value = obj.get(key);
					if (value instanceof String) {
						String mapValue = productMap.get(key);
						if(obj.has(mapValue) && !obj.isNull(mapValue) && StringUtils.isNotBlank(obj.getString(mapValue))) {
						String currencyValue = obj.getString(mapValue);
						obj.put(key,getFormattedAmount(value.toString(), currencyValue));
						}
					}
					 if(value instanceof JSONObject && key.equals("charges")) {
						 formatArrayJSONObject(value,productMap,key,CHARGE,obj);
					 }
					 if(value instanceof JSONObject && key.equals("linked_licenses")) {
						 formatArrayJSONObject(value,productMap,key,LICENSE,obj);
					}
					 if(value instanceof JSONObject && key.equals("variation")) {
						 formatArrayJSONObject(value,productMap,key,VARIATIONLINEITEM,obj);
					}
					 if(value instanceof JSONObject && key.equals("parent_details")) {
						 formatJSONObject(value,productMap,key);
					}
					 if(value instanceof JSONArray && key.equals("additionalFields")) {
						 formatAdditionalFieldAmount(value,productMap,key);
					 }
			}
		}
	}
	
	private void formatProductFileSetAmt(JSONObject obj) {
		if (obj.has(PRODUCT_FILE_SET) && obj.get(PRODUCT_FILE_SET) instanceof JSONObject) {
			Object lnTnxRecord = obj.getJSONObject(PRODUCT_FILE_SET).get(LN_TNX_RECORD);
			if (lnTnxRecord instanceof JSONObject) {
				JSONObject lnTnxRecordObject = obj.getJSONObject(PRODUCT_FILE_SET).getJSONObject(LN_TNX_RECORD);
				if(lnTnxRecordObject.has(TNX_AMT)) {
					String tnxAmt = lnTnxRecordObject.get(TNX_AMT).toString();
					lnTnxRecordObject.put(TNX_AMT,
							getFormattedAmount(tnxAmt, obj.getString(BK_CUR_CODE)));	
				}
				if(lnTnxRecordObject.has(LN_AMT)) {
					String lnAmt = lnTnxRecordObject.get(LN_AMT).toString();
					lnTnxRecordObject.put(LN_AMT,
							getFormattedAmount(lnAmt, obj.getString(BK_CUR_CODE)));
				}
			}

			if (lnTnxRecord instanceof JSONArray) {
				JSONArray lnTnxRecordArray = obj.getJSONObject(PRODUCT_FILE_SET).getJSONArray(LN_TNX_RECORD);
				for (int i = 0; i < lnTnxRecordArray.length(); i++) {
					if(lnTnxRecordArray.getJSONObject(i).has(TNX_AMT)) {
						String tnxAmt = lnTnxRecordArray.getJSONObject(i).get(TNX_AMT).toString();
						lnTnxRecordArray.getJSONObject(i).put(TNX_AMT,
								getFormattedAmount(tnxAmt, obj.getString(BK_CUR_CODE)));	
					}
					if(lnTnxRecordArray.getJSONObject(i).has(LN_AMT)) {
						String lnAmt = lnTnxRecordArray.getJSONObject(i).get(LN_AMT).toString();
						lnTnxRecordArray.getJSONObject(i).put(LN_AMT,
								getFormattedAmount(lnAmt, obj.getString(BK_CUR_CODE)));
					}
				}
			}
		}
	}
	
	private void formatAdditionalFieldAmount(Object value,Map<String,String> productMap,String key) {
		String currencyValue = null;
		String amountValue = null;
		 Map<String,String> additionalFieldMap = new HashMap<String,String>();
		 JSONArray additionalJsonFieldArray = (JSONArray)value;
		 if(Objects.nonNull(additionalJsonFieldArray) && additionalJsonFieldArray.length()>0) {
		 String additionalFieldmapValue = productMap.get(key);
		 for(int i =0; i<additionalJsonFieldArray.length();i++) {
			 JSONObject additionalFieldObj = additionalJsonFieldArray.getJSONObject(i);
			 additionalFieldMap.put(additionalFieldObj.getString("name"), additionalFieldObj.has(VALUE_CONST) ? additionalFieldObj.getString(VALUE_CONST): "");
		 }
		 String[] mapValueArray = additionalFieldmapValue.split(",");
		 for(String s : mapValueArray) {
			 String[] amountCurrency = s.split("#");
			 if(additionalFieldMap.containsKey(amountCurrency[0])) {
				 currencyValue = additionalFieldMap.get(amountCurrency[0]);
			 }
			 if(additionalFieldMap.containsKey(amountCurrency[1])) {
				 amountValue = additionalFieldMap.get(amountCurrency[1]);
			 }
			 for(int i =0; i<additionalJsonFieldArray.length();i++) {
				 JSONObject additionalFieldObj = additionalJsonFieldArray.getJSONObject(i);
				 if(additionalFieldObj.getString("name").equals(amountCurrency[1])) {
					 additionalFieldObj.put(VALUE_CONST, getFormattedAmount(amountValue, currencyValue));
				 }
			 }
		 }
	}
	}
	
	private void formatChargeAmount(JSONObject obj,Map<String,String> productMap,String key){
		
		 String chargeMapValue = productMap.get(key);
		 String[] chargeMapArray = chargeMapValue.split("#");
		 for(String arr1 : chargeMapArray) {
			 String amtField = arr1.split(",")[0];
			 String currencyField = arr1.split(",")[1];
			if (obj.has(amtField)) {
				Object amtValue = obj.get(amtField);
				if(obj.has(currencyField) && !obj.isNull(currencyField) && StringUtils.isNotBlank(obj.getString(currencyField))) {
				String currencyValue = obj.getString(currencyField);
				obj.put(amtField, getFormattedAmount(amtValue.toString(), currencyValue));
				}
			}
		 }
	}
	
	@Override
	public void formatAmountDetails(JSONObject obj,String productCode) throws GTPException {
		
	Map<String,Map<String,String>> mapAmountField = amountFieldMap.get("amountFieldMap");
		Map<String,String> amountCurrencyMap = mapAmountField.get(productCode);
		if(obj.has(ORIGINAL_XML) && obj.get(ORIGINAL_XML) != null && obj.get(ORIGINAL_XML) instanceof JSONObject) {
				JSONObject originalXMLJsonObj = obj.getJSONObject(ORIGINAL_XML);
				formatOriginalXMLObjAmountField(originalXMLJsonObj,productCode);
			
		}
		if(amountCurrencyMap!=null) {
			callGenericAmountFormatter(obj,amountCurrencyMap);
		}
	}
	
	private void formatLicenseAmount(JSONObject obj,Map<String,String> productMap,String key,JSONObject parentObj) {
		 if(obj != null) {
			 String[] linkedLicensesArray = productMap.get(key).split(",");
			 for(int i =0;i<linkedLicensesArray.length-1;i++) {
				 if(obj.has(linkedLicensesArray[i])) {
					 Object amtValue = obj.get(linkedLicensesArray[i]);
					 if(parentObj.has(linkedLicensesArray[linkedLicensesArray.length-1]) && !parentObj.isNull(linkedLicensesArray[linkedLicensesArray.length-1]) &&
							 StringUtils.isNotBlank(parentObj.getString(linkedLicensesArray[linkedLicensesArray.length-1]))) {
					 String currencyValue = parentObj.getString(linkedLicensesArray[linkedLicensesArray.length-1]);
					 obj.put(linkedLicensesArray[i], getFormattedAmount(amtValue.toString(), currencyValue));
					 }
				 }
				 
			 }
		 }
	}
	
	private void formatArrayJSONObject(Object value,Map<String,String> productMap,String key,String blockName,JSONObject parentObj){
		JSONObject blocksObj = (JSONObject)value;
		 if(blocksObj.get(blockName) != null && blocksObj.get(blockName) instanceof JSONArray) {
			 JSONArray blockArrays = blocksObj.getJSONArray(blockName);
			 for(int i =0; i<blockArrays.length();i++) {
				 JSONObject blockObj = blockArrays.getJSONObject(i);
				 if(CHARGE.equals(blockName)) {
					 formatChargeAmount(blockObj,productMap,key);
				 }else if(VARIATIONLINEITEM.equals(blockName)) {
					 formatChargeAmount(blockObj,productMap,key);
				 }else {
					 formatLicenseAmount(blockObj,productMap,key,parentObj);
				 }
					 
			 }
		 }
		 if(blocksObj.get(blockName) != null && blocksObj.get(blockName) instanceof JSONObject) {
			 JSONObject blockObj = blocksObj.getJSONObject(blockName);
			 if(CHARGE.equals(blockName)) {
				 formatChargeAmount(blockObj,productMap,key);
			 }else if(VARIATIONLINEITEM.equals(blockName)) {
				 formatChargeAmount(blockObj,productMap,key);
			 }else {
				 formatLicenseAmount(blockObj,productMap,key,parentObj);
			 }
		 }
	}
	
	private void formatJSONObject(Object value,Map<String,String> productMap,String key){
		if (value != null) {
			JSONObject blockObj = (JSONObject)value;
			formatChargeAmount(blockObj,productMap,key);
		}
		
	}
	
	
	
	private void validateEntity(RunData data, String entityName) throws UnauthorizedException {
		
		GTPUser user = (GTPUser) data.getUser();
		List<Entity> entitiesList = user.getEntities();
		if (entitiesList.stream().findAny().isPresent() && StringUtils.isNotBlank(entityName)) {
			if (entitiesList.stream().noneMatch(i -> i.getAbbv_name().getValue().equals(entityName))) {
				throw new UnauthorizedException(UNAUTHORIZED);
			}
		}
		else if (!entitiesList.isEmpty() && StringUtils.isBlank(entityName)) {
			if(!DefaultResourceProvider.ENABLE_DISPLAY_NON_ENTITY_TNX_TO_ALL_USERS) {
				throw new UnauthorizedException(UNAUTHORIZED);
			}
		} 
		else if (entitiesList.isEmpty() && StringUtils.isNotBlank(entityName)) {
			throw new UnauthorizedException(UNAUTHORIZED);
		}
	}

	@Override
	public JSONObject getTemplateDetails(GTPRunData gtpRunData) throws GTPException
	{
		String templateName = gtpRunData.getParameters().get(TechnicalResourceProvider.TEMPLATE_NAME);
		String productCode = gtpRunData.getParameters().get(TechnicalResourceProvider.PRODUCT_CODE);
		String subProductCode = gtpRunData.getParameters().get(TechnicalResourceProvider.SUB_PRODUCT_CODE);
		if(StringUtils.isBlank(subProductCode)) {
			subProductCode = TechnicalResourceProvider.WILDCARD;
		}
		List<String> allProducts = ProductFactory.getAvailableProductsList();
		List<ValidationFailureForRestAPI> vf = new ArrayList<>();
		String decodedTemplateName = templateName;
		decodedTemplateName = SecurityUtils.decodeHTML(templateName);
		if(!allProducts.contains(productCode))
		{
			OpenAPIUtil.addFailureDetailsForRestAPI(gtpRunData, "GET_DETAILS_PRODCODE_INVALID", PRODUCT_CODE, productCode, vf, null);
			throw new ValidationFieldExceptionForRestAPI(vf);
		}
		GTPUser user = (GTPUser) gtpRunData.getUser();
		if (StringUtils.isNotEmpty(decodedTemplateName) && !Utils.checkTemplateIdExists(decodedTemplateName, productCode, user.getCompanyId(), subProductCode))
		{
			OpenAPIUtil.addFailureDetailsForRestAPI(gtpRunData, "TEMPLATE_NOT_EXISTS", TEMPLATE_ID, decodedTemplateName, vf, null);
			throw new UnauthorizedException(UNAUTHORIZED);
		}
		TemplateFile templateFile = getTemplateFileInstance(productCode);
		templateFile.retrieveFileFromTemplate(
				decodedTemplateName,
					user.getCompanyId(),
					productCode,
					subProductCode);
		TransactionProductFile tnxFile = getTransactionProductFileInstance(productCode, templateFile, gtpRunData);
		
		String entity = tnxFile.getEntity().getStringValue();
		if(StringUtils.isNotBlank(entity))
		{
			OpenAPIUtil.checkProductPermission(productCode, subProductCode, gtpRunData, entity);
		}
		else
		{
			OpenAPIUtil.checkProductPermission(productCode, subProductCode, gtpRunData, null);
		}
		OpenAPIUtil.validateSetup(gtpRunData, tnxFile);
		String entityName = tnxFile.getEntity().getValue();
		if( StringUtils.isNotBlank(entityName)) {
			validateEntity(gtpRunData, entityName);
		}
		AdditionalFields additionalFields = OpenAPIUtil.addAdditionalFields(tnxFile);
		setTemplateDescription(tnxFile, templateFile);
		retrieveNtrfFlagValTemplate(productCode, tnxFile);
		
		String responseData = tnxFile.toXML(((GTPUser) gtpRunData.getUser()).getLanguage());
		JSONObject resultJSON = XML.toJSONObject(responseData);
		JSONObject responseJSON = new JSONObject(resultJSON.getJSONObject(resultJSON.keys().next()).toString());
		responseJSON = XML.toJSONObject(XML.toString(responseJSON).replaceAll(REGEX_SIGNLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY)
				.replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_NULL_TAG, StringUtils.EMPTY),true);
		
		formatAmountDetails(responseJSON,productCode);
		setAdditionalFields(responseJSON, additionalFields);
		updateAuditDetails(templateFile, gtpRunData);
		genericProductService.encodeSpecialCharactersForNestedFields(responseJSON, gtpRunData);
		genericProductService.encodeSpecialCharacters(responseJSON, gtpRunData);
		if(BusinessCodes.N001_BK.equalsIgnoreCase(productCode)) {
			JSONObject ids = OpenAPIUtil.retrieveBulkDetailsFromTemplateId(decodedTemplateName);
			responseJSON.put("ref_id",ids.get("ref_id"));
			responseJSON.put("tnx_id",ids.get("tnx_id"));
			
		}
		return responseJSON;
	}
	
	public TemplateFile getTemplateFileInstance(String productCode)
	{
		TemplateFile templateFile = null;
		if(productCode.equalsIgnoreCase(BusinessCodes.N001_LC))
		{
			templateFile = new TemplateLetterOfCreditFile();
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_EC))
		{
			templateFile = new TemplateExportCollectionFile();
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_FT))
		{
			templateFile = new TemplateFundTransferFile();
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_SI))
		{
			templateFile = new TemplateStandbyIssuedFile();
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_BG))
		{
			templateFile = new TemplateIssuedUndertakingFile();
		} 
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_IC))
		{
			templateFile = new TemplateImportCollectionFile();
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_BK))
		{
			templateFile = new TemplateBulkFile();
		} 
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_TF))
		{
			templateFile = new TemplateFinancingRequestFile();
		}
		else {
			templateFile = new TemplateLetterOfCreditFile();
		}
		return templateFile;
	}
	
	public TransactionProductFile getTransactionProductFileInstance(String productCode, TemplateFile templateFile, GTPRunData data) throws GTPException
	{
		TransactionProductFile tnxFile = null;
		if(productCode.equalsIgnoreCase(BusinessCodes.N001_LC))
		{
			tnxFile = new LetterOfCreditFile((TemplateLetterOfCreditFile)templateFile);
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_EC))
		{
			tnxFile = new ExportCollectionFile((TemplateExportCollectionFile)templateFile);
		}
		
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_FT))
		{
			tnxFile = new FundTransferFile((TemplateFundTransferFile)templateFile);
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_SI))
		{
			tnxFile = new StandbyIssuedFile((TemplateStandbyIssuedFile)templateFile, data);
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_BG))
		{
			tnxFile = new IssuedUndertakingFile((TemplateIssuedUndertakingFile)templateFile);
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_IC))
		{
			tnxFile = new ImportCollectionFile((TemplateImportCollectionFile)templateFile);
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_BK))
		{
			tnxFile = new BulkFile((TemplateBulkFile)templateFile);
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_TF))
		{
			tnxFile = new FinancingRequestFile((TemplateFinancingRequestFile)templateFile);
		}
		else {
			tnxFile = new LetterOfCreditFile();
		}
		return tnxFile;
	}
	
	private void setUtilizedAmount(String productCode, ProductFile tnxFile, String refId, String tnxId, String tnxType, String subTnxTypeCode)
			throws GTPException 
	{
		StringField utilizedAmt = null;
		StringField masterAvailableAmt = null;
		if (BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_SR.equals(productCode)
				|| (BusinessCodes.N001_SI.equals(productCode) && 
				    (StringUtils.equals(BusinessCodes.N002_AMEND, tnxType)) &&
				    (StringUtils.equals(BusinessCodes.N003_AMEND_RELEASE, subTnxTypeCode))))
		{
			BigDecimal elcUtilizedAmt = null;
			BigDecimal availableAmt = null;
			if (BusinessCodes.N001_SI.equals(productCode)) 
			{
				elcUtilizedAmt = Utils.getLCUtilizedAmt(refId);
			} else {
				elcUtilizedAmt = Utils.getELCUtilizedAmt(refId, tnxId);
			}
			utilizedAmt = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			utilizedAmt.setValue(elcUtilizedAmt.toString());
			masterAvailableAmt = (StringField)BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			availableAmt = Utils.getELAvailableAmtFromReference(refId);
			masterAvailableAmt.setName("master_available_amt");
			utilizedAmt.setName("utilized_amt");
			masterAvailableAmt.setValue(availableAmt.toString());
			tnxFile.getPresentationFields().addField("utilized_amt", utilizedAmt);
			tnxFile.getPresentationFields().addField("master_available_amt", masterAvailableAmt);
			StringField utilizedAmtCurCode = (StringField) BulkFieldFactory
					.newAdditionalField(BulkFieldFactory.TYPE_STRING);
			utilizedAmtCurCode.setValue(tnxFile.getAmt().getCurrencyValue());
			utilizedAmtCurCode.setName("utilized_amt_cur_code");
			tnxFile.getPresentationFields().addField("utilized_amt_cur_code", utilizedAmtCurCode);
		}
		if ((BusinessCodes.N001_EL.equals(productCode) || BusinessCodes.N001_SR.equals(productCode))
				&& (DefaultResourceProvider.isSwift2019Enabled())) 
		{
			BigDecimal utilAmt = null;
			if (utilizedAmt != null) {
				utilAmt = new BigDecimal(utilizedAmt.toString());
			}
			ExportLetterOfCredit el;
			MasterExportLetterOfCredit mel;
			BigDecimal lcAmt = null;
			BigDecimal tnxAmt = null;
			String subTnxType = null;
			if (tnxFile.getProduct() instanceof ExportLetterOfCredit) {
				el = (ExportLetterOfCredit) tnxFile.getProduct();
				lcAmt = el.getLc_amt().getValue();
				tnxAmt = el.getTnx_amt().getValue();
				subTnxType = el.getSub_tnx_type_code().getValue();
			}
			if (tnxFile.getProduct() instanceof MasterExportLetterOfCredit)
			{
				mel = (MasterExportLetterOfCredit) tnxFile.getProduct();
				lcAmt = mel.getLc_amt().getValue();
			}
			if (subTnxType != null && (BusinessCodes.N003_TRANSFER).equals(subTnxType)
					|| ((BusinessCodes.N003_ASSIGNEE).equals(subTnxType))) {
				if ((lcAmt != null) && tnxAmt != null) 
				{
					BigDecimal availableAmt = lcAmt.subtract(tnxAmt);	
					if (BigDecimal.ZERO.equals(availableAmt)) 
					{
						StringField yes = new StringField("Y");
						tnxFile.getPresentationFields().addField("full_trf_flag", yes);
					} else 
					{
						StringField no = new StringField("N");
						tnxFile.getPresentationFields().addField("full_trf_flag", no);
					}
				}
			}
		}
	}
	
	private void retrieveNtrfFlagVal(String productCode, ProductFile productFile) {
		if (BusinessCodes.N001_LC.equals(productCode)) {
			if(productFile instanceof MasterLetterOfCreditFile) {
				if (((MasterLetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag() != null ) {
					if(BusinessCodes.N034_YES.equals(((MasterLetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((MasterLetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
					} else if(BusinessCodes.N034_NO.equals(((MasterLetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((MasterLetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
					}
				}
			} else if(productFile instanceof LetterOfCreditFile) {
				if (((LetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag() != null) {
					if(BusinessCodes.N034_YES.equals(((LetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((LetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
					} else if(BusinessCodes.N034_NO.equals(((LetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((LetterOfCreditFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
					}
				}
			}
		} else if (BusinessCodes.N001_SI.equals(productCode)) {
			if(productFile instanceof MasterStandbyIssuedFile) {
				if (((MasterStandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag() != null) {
					if(BusinessCodes.N034_YES.equals(((MasterStandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((MasterStandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
					} else if(BusinessCodes.N034_NO.equals(((MasterStandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((MasterStandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
					}
				}
				
			} else if(productFile instanceof StandbyIssuedFile) {
				if (((StandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag() != null) {
					if(BusinessCodes.N034_YES.equals(((StandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((StandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
					} else if(BusinessCodes.N034_NO.equals(((StandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((StandbyIssuedFile)productFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
					}
				}
				
			}
		} else if (BusinessCodes.N001_EL.equals(productCode)) {
			if(productFile instanceof MasterExportLetterOfCreditFile) {
				MasterExportLetterOfCreditFile masterFile = ((MasterExportLetterOfCreditFile)productFile);
				if(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
						&& BusinessCodes.N034_YES.equals(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((MasterExportLetterOfCreditFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
				} else if(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
						&& BusinessCodes.N034_NO.equals(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((MasterExportLetterOfCreditFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
				}
			} else if(productFile instanceof ExportLetterOfCreditFile) {
				ExportLetterOfCreditFile file = ((ExportLetterOfCreditFile) productFile);
				if(file.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
						&& BusinessCodes.N034_YES.equals(file.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((ExportLetterOfCreditFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
				} else if(file.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
						&& BusinessCodes.N034_NO.equals(file.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((ExportLetterOfCreditFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
				}
			}
		} else if (BusinessCodes.N001_SR.equals(productCode)) {
			if(productFile instanceof MasterStandbyReceivedFile) {
				MasterStandbyReceivedFile masterFile = ((MasterStandbyReceivedFile)productFile);
				if(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
						&& BusinessCodes.N034_YES.equals(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((MasterStandbyReceivedFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
				} else if(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
							&& BusinessCodes.N034_NO.equals(masterFile.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((MasterStandbyReceivedFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
				}
			} else if(productFile instanceof StandbyReceivedFile) {
				StandbyReceivedFile file = ((StandbyReceivedFile)productFile);
				
				if(file.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
						&& BusinessCodes.N034_YES.equals(file.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((StandbyReceivedFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
				} else if(file.getExportLetterOfCredit().getNtrf_flag().getValue() != null 
						&& BusinessCodes.N034_NO.equals(file.getExportLetterOfCredit().getNtrf_flag().getValue())) {
					((StandbyReceivedFile)productFile).getExportLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
				}
			}
		}
		
	}
	
	private void retrieveNtrfFlagValTemplate(String productCode, TransactionProductFile templateFile) {
		if (BusinessCodes.N001_LC.equals(productCode)) {
			if(templateFile instanceof LetterOfCreditFile) {
				if (((LetterOfCreditFile)templateFile).getLetterOfCredit().getNtrf_flag() != null) {
					if(BusinessCodes.N034_YES.equals(((LetterOfCreditFile)templateFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((LetterOfCreditFile)templateFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_NO);
					} else if(BusinessCodes.N034_NO.equals(((LetterOfCreditFile)templateFile).getLetterOfCredit().getNtrf_flag().getValue())) {
						((LetterOfCreditFile)templateFile).getLetterOfCredit().getNtrf_flag().setValue(BusinessCodes.N034_YES);
					}
				}
			}
		} 
	}

	
	private void setDocsSendModeForEc(String productCode, JSONObject responseJSON, ProductFile productFile) throws GTPException {
		if (BusinessCodes.N001_EC.equals(productCode)
				&& productFile instanceof ExportCollectionFile)
		{
			ExportCollectionFile file = ((ExportCollectionFile)productFile);
			if (null != file.getExportCollection().getDocs_send_mode() 
					&& null != file.getExportCollection().getDocs_send_mode().getValue() 
					&& BusinessCodes.N039_COURIER.equals(file.getExportCollection().getDocs_send_mode().getValue())) {
				responseJSON.put("ec_docs_send_mode", BusinessCodes.N034_YES);		
			} else {
				responseJSON.put("ec_docs_send_mode", BusinessCodes.N034_NO);
			}
		} else if (BusinessCodes.N001_EC.equals(productCode)
				&& productFile instanceof MasterExportCollectionFile)
		{
			MasterExportCollectionFile file = ((MasterExportCollectionFile)productFile);
			if (file.getExportCollection().getDocs_send_mode().getValue() != null 
					&& BusinessCodes.N039_COURIER.equals(file.getExportCollection().getDocs_send_mode().getValue())) {
				responseJSON.put("ec_docs_send_mode", BusinessCodes.N034_YES);		
			} else {
				responseJSON.put("ec_docs_send_mode", BusinessCodes.N034_NO);
			}
		}
	}
	
	private void setBackToBackTnx(String productCode, ObjectData objectData, JSONObject responseJSON, String userLanguage) throws GTPException {
		String parentBoRefId = "parent_bo_ref_id";
		String parentRefId = "parent_ref_id";
		
		if ((BusinessCodes.N001_LC.equals(productCode) || BusinessCodes.N001_SI.equals(productCode))
				&& objectData.contains(parentBoRefId)
				&& StringUtils.isNotEmpty(objectData.getField(parentBoRefId).getStringValue())
				&& objectData.contains(parentRefId)
				&& StringUtils.isNotEmpty(objectData.getField(parentRefId).getStringValue())						
				)
		{
			String parentProductCode = objectData.getField(parentRefId).getStringValue().substring(0,2);
			StringBuilder parentTagBuilder = new StringBuilder(parentProductCode.toLowerCase());
			parentTagBuilder.append(TNX_RECORD);
			String parentRecordTag = parentTagBuilder.toString();
			responseJSON.put("back_to_back_tnx", BusinessCodes.N034_YES);
				MasterProductFile masterFile;
				try {
					masterFile = ProductFactory.newMasterProductFile(parentProductCode);
					masterFile.retrieveFileFromExisting(objectData.getField(parentRefId).getStringValue());
				} catch (GTPException e) {
					throw e;
				}	
				
				String parentResponseData = masterFile.toXML(userLanguage);
				JSONObject parentResultJSON = XML.toJSONObject(parentResponseData);
				
				responseJSON.put("parent_details", parentResultJSON.get(parentRecordTag));			
		}
	}
	
	private void setTemplateDescription(ProductFile tnxFile, TemplateFile templateFile){
		if (templateFile != null && StringUtils.isNotBlank(templateFile.getTemplate_description().getStringValue())) {
			tnxFile.getPresentationFields().addField("template_description", templateFile.getTemplate_description());
		}
	}

	private void updateAuditDetails(File file, GTPRunData gtpRunData)
	{
		if(null == gtpRunData.getTemplateInfo().getTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE)){
			Audit.updateContext(gtpRunData, (Auditable)file, BusinessCodes.N019_ACKNOWLEGMENT, true);
			gtpRunData.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE, file);
		}
	}
	
	private TransactionProductFile getTnxFileFRomMasterFile(String productCode , MasterProductFile masterFile , String refId) throws GTPException
	{
		TransactionProductFile tnxFile = null;
		if(BusinessCodes.N001_LC.equals(productCode))
		{
			MasterLetterOfCreditFile masterLCFile = (MasterLetterOfCreditFile) masterFile;
			tnxFile = new LetterOfCreditFile(masterLCFile);
		}
		else if(BusinessCodes.N001_EL.equals(productCode))
		{
			MasterExportLetterOfCreditFile masterELFile = (MasterExportLetterOfCreditFile)masterFile;
			tnxFile = new ExportLetterOfCreditFile(masterELFile);
		}
		else if(BusinessCodes.N001_EC.equals(productCode))
		{
			MasterExportCollectionFile masterECFile = (MasterExportCollectionFile)masterFile;
			tnxFile = new ExportCollectionFile(masterECFile);
		}
		else if(BusinessCodes.N001_IC.equals(productCode))
		{
			MasterImportCollectionFile masterICFile = (MasterImportCollectionFile)masterFile;
			tnxFile = new ImportCollectionFile(masterICFile);
		}
		else if(BusinessCodes.N001_FT.equals(productCode))
		{
			MasterFundTransferFile masterFTFile = (MasterFundTransferFile)masterFile;
			tnxFile = new FundTransferFile(masterFTFile);
		}
		else if(BusinessCodes.N001_SG.equals(productCode))
		{
			MasterShippingGuaranteeFile masterELFile = (MasterShippingGuaranteeFile)masterFile;
			tnxFile = new ShippingGuaranteeFile(masterELFile);
		}
		else if(BusinessCodes.N001_TF.equals(productCode))
		{
			MasterFinancingRequestFile masterTFFile = (MasterFinancingRequestFile)masterFile;
			tnxFile = new FinancingRequestFile(masterTFFile);
		}
		 else if (BusinessCodes.N001_IR.equals(productCode)) {
	        	MasterInwardRemittanceFile masterIRFile = (MasterInwardRemittanceFile)masterFile;
	            tnxFile = new InwardRemittanceFile(masterIRFile);
	        }
		else
		{
			String transactionId = masterFile.getFirstTnxId();
			tnxFile = ProductFactory
					.newTransactionProductFile(productCode);
			tnxFile.retrieveFileFromTnx(refId, transactionId); 
		}
		return tnxFile;
	}
	
	private String getFormattedAmount(String strAmount,String strCurrencyValue){
		String finalAmount;
		try {
			if(StringUtils.isNotBlank(strAmount)){
				Double.parseDouble(strAmount);
			}
			finalAmount = OpenAPIUtil.getFormattedAmount(strAmount, strCurrencyValue);
		} catch (Exception e) {
			return strAmount;
		}
		return finalAmount;
	}
	
	
	private void setParentBankCommentsForTnx(TransactionProductFile existingTnxFile, JSONObject responseJSON, String userLanguage) throws GTPException {
		
		String prodCode = existingTnxFile.getProduct_code().getValue();
		String refId = existingTnxFile.getRef_id().getValue();
		List crossReferences = existingTnxFile.getCrossReferences();
		String parentTnxId = null;
		String crossRefType = null;
		if (crossReferences.size() > 0)
		{
				for (Iterator iter = crossReferences.iterator(); iter.hasNext();)
				{
					CrossReference crossReference = (CrossReference) iter.next();
					parentTnxId = crossReference.getTnx_id().getValue();
					crossRefType = crossReference.getType_code().getValue();
					StringBuilder parentTagBuilder = new StringBuilder(prodCode.toLowerCase());
					parentTagBuilder.append(TNX_RECORD);
					String parentRecordTag = parentTagBuilder.toString();
					if(crossRefType.equals(BusinessCodes.N043_ACTION_REQUIRED)) 
					if(crossRefType.equals(BusinessCodes.N043_ACTION_REQUIRED) && 
							!(existingTnxFile.getTnx_id().getValue()).equals(crossReference.getTnx_id().getValue())) 
					{
						TransactionProductFile tnxFile = ProductFactory.newTransactionProductFile(prodCode);
						tnxFile.retrieveFileFromTnx(refId, parentTnxId);
						String parentResponseData = tnxFile.toXML(userLanguage);
						JSONObject parentResultJSON = XML.toJSONObject(parentResponseData);
						responseJSON.put(PARENT_TNX_DETAILS, parentResultJSON.get(parentRecordTag));	
					}
				}
		}
	}
	
	private void setParentAttachmentForTnx(TransactionProductFile existingTnxFile, JSONObject responseJSON, String userLanguage) throws GTPException {
		String prodCode = existingTnxFile.getProduct_code().getValue();
		StringBuilder parentTagBuilder = new StringBuilder(prodCode.toLowerCase());
		parentTagBuilder.append(TNX_RECORD);
		String parentRecordTag = parentTagBuilder.toString();
		TransactionProductFile tnxFile =
				existingTnxFile.getActionRequiredRequest(BusinessCodes.N042_DISCREPANCY_RESPONSE);
		if(tnxFile != null) {
			if(tnxFile.getProduct().isValid()) {
				String parentResponseData = tnxFile.toXML(userLanguage);
				JSONObject parentResultJSON = XML.toJSONObject(parentResponseData);
				responseJSON.put(PARENT_TNX_DETAILS, parentResultJSON.get(parentRecordTag));
			}
		}
	} 
	
	/*
	 * The DB field is a code field, and UI field is a radio button. There is no option to handle this code in a generic way in summary-details.component.ts file.
	 * Hence adding this mapping in the backend as a temp workaround.
	 */
	protected void setChargeDetails(JSONObject responseJSON, TransactionProductFile tnxFile) {
		IssuedUndertakingFile iuFile = ((IssuedUndertakingFile)tnxFile);
		IssuedUndertaking iu = ((IssuedUndertaking)iuFile.getProduct());
		if (StringUtils.equals(iu.getOpen_chrg_brn_by_code().getValue(), "02")) {
			responseJSON.put("issuing_bank_charges_to_bene", "Y");
		} else {
			responseJSON.put("issuing_bank_charges_to_bene", "N");
		}
		if (StringUtils.equals(iu.getCorr_chrg_brn_by_code().getValue(), "02")) {
			responseJSON.put("corr_charges_to_bene", "Y");
		} else {
			responseJSON.put("corr_charges_to_bene", "N");
		}
		if (StringUtils.equals(iu.getConf_chrg_brn_by_code().getValue(), "02")) {
			responseJSON.put("conf_charges_to_bene", "Y");
		} else {
			responseJSON.put("conf_charges_to_bene", "N");
		}
	}
	
	private void setProvisionalStatus(TransactionProductFile tnxFile, JSONObject responseJSON) throws GTPException  {
		if (BusinessCodes.N005_WORDING_UNDER_REVIEW.equals(tnxFile.getProd_stat_code().getValue())
				|| BusinessCodes.N005_FINAL_WORDING.equals(tnxFile.getProd_stat_code().getValue())) {
			responseJSON.put("provisional_status", "Y");
		}
	}
	
	
	@Override
	public JSONObject getEventDetailsForSubmitTransaction(TransactionProductFile tnxFile, GTPRunData gtpRunData) throws GTPException {
		
		String tnxId = gtpRunData.getParameters().get(TechnicalResourceProvider.TRANSACTION_ID);
		String productCode = gtpRunData.getParameters().get(TechnicalResourceProvider.PRODUCT_CODE);
		String refId = gtpRunData.getParameters().get(TechnicalResourceProvider.REFERENCE_ID);
		String mode = gtpRunData.getParameters().get(TechnicalResourceProvider.MODE_CODE);
        boolean enableAmountSeparator = DefaultResourceProvider.ENABLE_AMOUNT_SEPARATOR;
		String entity = tnxFile.getEntity().getStringValue();
		String subProductCode = tnxFile.getSub_product_code().getValue();
		if(StringUtils.isNotBlank(entity))
		{
			OpenAPIUtil.checkProductPermission(productCode, subProductCode, gtpRunData, entity);
		}
		else
		{
			OpenAPIUtil.checkProductPermission(productCode, subProductCode, gtpRunData, null);
		}
		setMasterNarrativeForTnx(productCode,tnxFile,refId);
		setUtilizedAmount(productCode, tnxFile, refId, tnxId, tnxFile.getTnx_type_code().getValue(), tnxFile.getSub_tnx_type_code().getValue());
		AdditionalFields additionalFields = OpenAPIUtil.addAdditionalFields(tnxFile, ((GTPUser) gtpRunData.getUser()).getLanguage());
		String responseData = tnxFile.toXML(((GTPUser) gtpRunData.getUser()).getLanguage());
		JSONObject resultJSON = XML.toJSONObject(responseData.replaceAll(REGEX_SIGNLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY)
				.replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_NULL_TAG, StringUtils.EMPTY),true);
		JSONObject responseJSON = new JSONObject(resultJSON.getJSONObject(resultJSON.keys().next()).toString());
		setAdditionalFields(responseJSON, additionalFields);
		String userLanguage = ((GTPUser) gtpRunData.getUser()).getLanguage();
	    setBackToBackTnx(productCode, tnxFile.getProduct().getObjectData(), responseJSON, userLanguage);
	    setDocsSendModeForEc(productCode, responseJSON, tnxFile);
		if (StringUtils.equals(BusinessCodes.N002_AMEND, tnxFile.getTnx_type_code().getValue()) ||
				StringUtils.equals(BusinessCodes.N003_AMENDMENT_ADVICE_ACK, tnxFile.getSub_tnx_type_code().getValue()) ||
				StringUtils.equals(BusinessCodes.N003_AMENDMENT_ADVICE_NACK, tnxFile.getSub_tnx_type_code().getValue())) {
			getAmountDetailsForAmend(productCode,tnxFile,refId,responseJSON);
		}
		if (BusinessCodes.N001_TD.equals(productCode) && StringUtils.equals(BusinessCodes.N002_NEW, tnxFile.getTnx_type_code().getValue())) {
			setTenorPeriodValue(tnxFile,responseJSON, userLanguage);
		}
		if (BusinessCodes.N001_SR.equals(productCode) || BusinessCodes.N001_SG.equals(productCode)) {
			setParentBankCommentsForTnx(tnxFile, responseJSON, userLanguage);
		}
		String parentRefId = getParentReferenceIdIfAny(productCode, refId, tnxFile);
		if (parentRefId != null) {
		String parentProductCode = parentRefId.substring(0,2);
		if ((BusinessCodes.N001_TF.equals(productCode) && (BusinessCodes.N001_EC.equals(parentProductCode)  || BusinessCodes.N001_IC.equals(parentProductCode)))
				|| BusinessCodes.N001_SG.equals(productCode) || BusinessCodes.N001_LI.equals(productCode) || BusinessCodes.N001_LN.equals(productCode)) {
			setParentTransactionDetailsForOtherProducts(productCode, parentRefId, responseJSON, userLanguage);
		}
		if (BusinessCodes.N001_TF.equals(productCode) && 
				(BusinessCodes.N001_EL.equals(parentProductCode) || BusinessCodes.N001_LC.equals(parentProductCode))) {
			String parentTnxId = Utils.getParentTnxId(parentRefId,refId);
			setParentTransactionDetailsForTF(tnxFile, parentRefId, parentTnxId, responseJSON, userLanguage);
		}
		}
		if (BusinessCodes.N047_BK_LOAN_REPRICING.equals(subProductCode)) {
			setOldLoansInProductFileSet(responseJSON, ((GTPUser) gtpRunData.getUser()).getLanguage(), tnxFile);
			formatProductFileSetAmt(responseJSON);
		}
		if(BusinessCodes.N001_LN.equals(productCode)) {
			getAmountDetailsForLoanAmend(productCode,tnxFile,refId,responseJSON, gtpRunData);
			if(BusinessCodes.N002_INQUIRE.equals(tnxFile.getTnx_type_code().toString())) {
				getScheduledAmountDetailsForLoanPaymant(productCode,tnxFile,refId,responseJSON, gtpRunData);
			}
		}
		if (BusinessCodes.N001_BG.equals(productCode)) {
			setChargeDetails(responseJSON, tnxFile);
		}
		responseJSON = XML.toJSONObject(XML.toString(responseJSON).replaceAll(REGEX_SIGNLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY)
				.replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_MULTIPLE_EMPTY_TAG, StringUtils.EMPTY).replaceAll(REGEX_NULL_TAG, StringUtils.EMPTY),true);
		updateAuditDetails(tnxFile, gtpRunData);
		if (enableAmountSeparator) {
			if(!"INITIATE".equals(mode) && !"EXISTING".equals(mode) && !"DRAFT".equals(mode)) {
			    formatAmountDetails(responseJSON, productCode);
			}
		}
		else {
			formatAmountDetails(responseJSON, productCode);
		}
		genericProductService.encodeSpecialCharactersForNestedFields(responseJSON, gtpRunData);
		genericProductService.encodeSpecialCharacters(responseJSON, gtpRunData);
		return responseJSON;
	}
	
	private void setPaymentDraftAtVal(String productCode, ProductFile productFile) {
		if(DefaultResourceProvider.PAYMENTS_DRAFTSAT_FREETEXT) {
			String crVal,tenorType,draftTerm;
			if (BusinessCodes.N001_LC.equals(productCode)) {
				if(productFile instanceof MasterLetterOfCreditFile) {
					MasterLetterOfCreditFile file=(MasterLetterOfCreditFile)productFile;
					crVal=file.getLetterOfCredit().getCr_avl_by_code().getValue();
					tenorType=file.getLetterOfCredit().getTenor_type().getValue();
					draftTerm=file.getLetterOfCredit().getDraft_term().getValue();
					tenorType=retrieveTenorTypeBasedOnCreditAvailByCode(crVal,tenorType,draftTerm);
					file.getLetterOfCredit().getTenor_type().setValue(tenorType);
				} else if(productFile instanceof LetterOfCreditFile) {
					LetterOfCreditFile file=(LetterOfCreditFile)productFile;
					crVal=file.getLetterOfCredit().getCr_avl_by_code().getValue();
					tenorType=file.getLetterOfCredit().getTenor_type().getValue();
					draftTerm=file.getLetterOfCredit().getDraft_term().getValue();
					tenorType=retrieveTenorTypeBasedOnCreditAvailByCode(crVal,tenorType,draftTerm);
					file.getLetterOfCredit().getTenor_type().setValue(tenorType);
				}
			} else if (BusinessCodes.N001_SI.equals(productCode)) {
				if(productFile instanceof MasterStandbyIssuedFile) {
					MasterStandbyIssuedFile file=(MasterStandbyIssuedFile)productFile;
					crVal=file.getLetterOfCredit().getCr_avl_by_code().getValue();
					tenorType=file.getLetterOfCredit().getTenor_type().getValue();
					draftTerm=file.getLetterOfCredit().getDraft_term().getValue();
					tenorType=retrieveTenorTypeBasedOnCreditAvailByCode(crVal,tenorType,draftTerm);
					file.getLetterOfCredit().getTenor_type().setValue(tenorType);
				} else if(productFile instanceof StandbyIssuedFile) {
					StandbyIssuedFile file = (StandbyIssuedFile)productFile;
					crVal=file.getLetterOfCredit().getCr_avl_by_code().getValue();
					tenorType=file.getLetterOfCredit().getTenor_type().getValue();
					draftTerm=file.getLetterOfCredit().getDraft_term().getValue();
					tenorType=retrieveTenorTypeBasedOnCreditAvailByCode(crVal,tenorType,draftTerm);
					file.getLetterOfCredit().getTenor_type().setValue(tenorType);
				}
			}
		}
	}

	private String retrieveTenorTypeBasedOnCreditAvailByCode(String crVal, String tenorType, String draftTerm) {
		// TODO Auto-generated method stub
		if((BusinessCodes.N053_ACCEPTANCE.equals(crVal) || BusinessCodes.N053_NEGOTIATION.equals(crVal) || BusinessCodes.N053_DEFERRED_PAYMENT.equals(crVal)) 
				&& !StringUtils.EMPTY.equals(draftTerm) && (!TENOR_TYPE_01.equals(tenorType) && !TENOR_TYPE_02.equals(tenorType) && !TENOR_TYPE_03.equals(tenorType))) {
			return TENOR_TYPE_99;
		}else {
			return tenorType;
		}
	}
}
