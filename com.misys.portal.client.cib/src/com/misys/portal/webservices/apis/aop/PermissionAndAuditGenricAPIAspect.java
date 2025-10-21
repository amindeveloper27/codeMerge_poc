package com.misys.portal.webservices.apis.aop;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.finastra.internal.api.genericproduct.linkentityapi.model.LinkEntityRequest;
import com.finastra.openapi.common.OpenAPIUtil;
import com.finastra.portal.webservices.apis.utils.ProductGroupMapUtils;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.GTPScreenDescriptor;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.BusinessCodesResourceProvider;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.common.validation.PermissionNotFoundException;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.exception.UnauthorizedException;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

/**
 * Aspect class for checking permissions for an genericAPI endpoint access
 *  
 */

@Order(8)
@Aspect
public class PermissionAndAuditGenricAPIAspect
{
	private static final String OPEN_DELETE_EXT_STMT_UPLOAD_CSFMC = "OpenDeleteExtStmtUploadCSFMC";

	private static final String OPEN_DELETE_BENEFICIARY_UPLOAD_BSFMC = "OpenDeleteBeneficiaryUploadBSFMC";

	private static final String OPEN_DELETE_BENEFICIARY_MASTER_BSFMC = "OpenDeleteBeneficiaryMasterBSFMC";

	private static final String OPEN_TEMPLATE_BK_LIST = "OpenTemplateBKList";

	@Autowired
	OpenApiRunData openApiRunData;

	private static final Logger LOG = LoggerFactory.getLogger(PermissionAndAuditGenricAPIAspect.class);

	private static final String OPEN_DRAFT_LC_INITIATION_LIST = "OpenDraftLCInitiationList";

	private static final String OPEN_DRAFT_EL_FREEFORMAT_LIST = "OpenDraftELFreeFormatList";
	
	private static final String OPEN_INQUIRE_TD_HISTORY_LIST = "InquiryTDTransactionsHistoryView";
		
	private static final String OPEN_DRAFT_SECQS_FREEFORMAT_LIST = "OpenDraftCSList";

	private static final String OPEN_DRAFT_IC_FREEFORMAT_LIST = "OpenDraftICFreeFormatList";
	
	private static final String OPEN_DRAFT_IR_FREEFORMAT_LIST = "OpenDraftIRFreeFormatList";

	private static final String OPEN_DRAFT_EC_INITIATION_LIST = "OpenDraftECInitiationList";
	
	private static final String OPEN_DRAFT_SG_INITIATION_LIST = "OpenDraftSGInitiationList";
	
	private static final String OPEN_DRAFT_UI_INITIATION_LIST = "OpenDraftIUInitiationList";

	private static final String OPEN_TEMPLATE_LC_LIST = "OpenTemplateLCList";

	private static final String OPEN_TEMPLATE_EC_LIST = "OpenTemplateECList";

	private static final String OPEN_TEMPLATE_BG_LIST = "OpenTemplateBGList";
	
	private static final String OPEN_TEMPLATE_UI_LIST = "OpenTemplateIUList";
	
	private static final String OPEN_DRAFT_TF_INITIATION_LIST = "InquiryTFTransactions";

	// private static final String OPEN_DRAFT_FT_INITIATION_LIST = "OpenDraftFTInitiationList";
	
	private static final String OPEN_DRAFT_FT_TRADE_INITIATION_LIST = "OpenDraftFTTradeInitiationList";
	
	private static final String OPEN_TEMPLATE_FT_LIST = "OpenTemplateFTTradeList";

	private static final String OPEN_TEMPLATE_CASH_FT_LIST = "OpenTemplateFTList";
	
	private static final String OPEN_TEMPLATE_TF_LIST = "OpenTemplateTFList";
	
	private static final String PRODCUT_CODE = "productCode";
	
	private static final String NO_AUDIT = "N";
	
	private static final String OPEN_DRAFT_LI_INITIATION_LIST = "OpenDraftLIInitiationList";

	private static final String OPEN_DRAFT_SI_INITIATION_LIST = "OpenDraftSIInitiationList";
	
	private static final String OPEN_DRAFT_SR_FREEFORMAT_LIST = "OpenDraftSRFreeFormatList";
	
	private static final String OPEN_DRAFT_UA_FREEFORMAT_LIST = "OpenDraftRUFreeFormatList";
	private static final String SBLC_TEMPLATE_DETAILS = "SelectStandByIssuedForInit";
	private static final String BG_TEMPLATE_DETAILS =  "InitBGFromBankTemplate";
	private static final String DELETE_UT_TEMPLATE =  "DeleteUTTemplate";
	private static final String CANCLE_UT_TEMPLATE = "CancelUTTemplate";
	
	private static final String OPEN_DRAFT_LN_FREEFORMAT_LIST = "OpenDraftLNInitiationList";
	private static final String OPEN_DRAFT_BK_FREEFORMAT_LIST = "OpenDraftBKInitiationList";
	private static final String OPEN_DRAFT_BK_ROLLOVER_LIST = "OpenExistingLNRepricingList";
	private static final String OPEN_DRAFT_BK_FEE_PAYMENT_LIST = "feePaymentDraftListing";
	private static final String SUB_PRODUCT_CODE = "subProductCode";
	
	private static final String OPEN_GENERAL_IC="OpenGeneralIC";
	private static final String OPEN_GENERAL_EC="OpenGeneralEC";
	private static final String OPEN_GENERAL_EL="OpenGeneralEL";

	private static final String OPEN_TEMPLATE_IC_LIST = "OpenTemplateICList";
	
	private static final String OPEN_DRAFT_SEEML_FREEFORMAT_LIST = "OpenDraftSEEMLList";
    private static final String OPEN_DRAFT_CTCHP_FREEFORMAT_LIST = "OpenDraftHelpdeskList";
    private static final String OPEN_DRAFT_ULOAD_FREEFORMAT_LIST = "OpenDraftFileUploadList";
	private static final String OPEN_ADVNO_FREE_FORMAT_EIXSTING_LIST = "OpenDraftADVNOList";
	private static final String OPEN_DRAFT_SE_OTHER_FREE_FORMAT_EIXSTING_LIST = "OpenDraftOTHERList";
	private static final String OPEN_DRAFT_COMPLIANCE_DOCUMENT_LIST = "OpenDraftDTInitiationList";
	
	private static final String OPEN_CANCEL_BENEFICIARY_UPLOAD_BSFMC = "OpenCancelCustomerBeneficiaryUploadBSFMC";
	private static final String OPEN_CANCEL_STATEMENT_UPLOAD_CSFMC = "OpenCancelExtStmtUploadCSFMC";
	private static final String OPEN_CANCEL_EXTERNAL_ACCT_CSFMC = "OpenCancelExternalAccountCSFMC";
	private static final String OPEN_DELETE_EXTERNAL_ACCT_CSFMC = "OpenDeleteExternalAccountCSFMC";
	
	private static final String OPEN_CANCEL_BENEFICIARY_MASTER_BSFMC = "OpenCancelCustomerBeneficiaryMasterBSFMC";
	
	private static final String OPEN_DRAFT_SE_FREEFORMAT_LIST = "OpenDraftSEFreeFormatList";
	 
	
	@Pointcut("within(@org.springframework.stereotype.Controller *)")
	public void controller()
	{
		//Added as part of pointcut method
	}

	@Pointcut("execution(* com.finastra.internal.api..*.*(..)) && !execution(* com.finastra.internal.api.els..*.*(..)) && !execution(* com.finastra.internal.api.genericSytemFeature.details.SystemFeatureDetailsApiController.*(..))")
	public void includePackages() {
		/*
		 * includes logging for all methods in openapi packages append pointcut
		 * expression to include more packages
		 */
	}
	

	@Before("controller() && includePackages()")
	public void permissionCheck(JoinPoint joinPoint) throws GTPException, JsonProcessingException {
		GTPRunData data = openApiRunData.getGtpRundata();
		String interceptedMethod = joinPoint.getSignature().getName();
		if (data!= null && (!interceptedMethod.toLowerCase().contains("exceptionhandler") && !interceptedMethod.contains("getAuditDomainDetails") && !interceptedMethod.contains("getMetroline"))
				&& isAuditRequired(joinPoint) 
				&& !interceptedMethod.contains(TechnicalResourceProvider.FETCH_ALL_CALENDAR_DATED_TYPE_METHOD)
				&& !interceptedMethod.contains(TechnicalResourceProvider.AVAILABLE_PRODUCTS_LIST_DATA)
				&& !interceptedMethod.contains(TechnicalResourceProvider.GENERIC_SYSTEM_FEATURE_METHOD) && !interceptedMethod.contains(TechnicalResourceProvider.GENERIC_SYSTEM_FEATURE_DETAILS_METHOD)) {
			String actionCode = getActionCode(joinPoint, data,interceptedMethod);
			data.setAction(actionCode);
			// permission check to resources defined only in matrix
			if (actionCode != null) {
				LOG.info("checking user access permissions to resource");
				Audit.audit(data, BusinessCodes.N019_ACKNOWLEGMENT);
				String apiPermission = null;
				if("SAVE_TEMPLATE".equalsIgnoreCase(data.getParameters().getString("operation")))
				{
					Object[] detailsArguments=joinPoint.getArgs();
					JSONObject requestPayload = new JSONObject(detailsArguments[2].toString());
					String productCode = requestPayload.getJSONObject("transaction").getString("product_code");
					apiPermission = productCode.toLowerCase().concat("_save");
				}
				else if("DELETE_TEMPLATE".equalsIgnoreCase(data.getParameters().getString("operation"))&&(BusinessCodes.N064_FT.equals(data.getParameters().getString(PRODCUT_CODE))||BusinessCodes.N064_LC.equals(data.getParameters().getString(PRODCUT_CODE))))
				{
				  apiPermission =setPermissionForDeleteTemplate(data);
				}
				else {
					apiPermission = GTPRequestActionBinder.getPermissionFromAction(actionCode);
				}
				if(PermissionsResourceProvider.SI_SAVE.equals(apiPermission))
				{
					//to fix permission issue
					apiPermission = PermissionsResourceProvider.SI_STANDARD;
				}
				if (!OpenAPIUtil.validPermission(apiPermission, data)) {
					Audit.audit(data, BusinessCodes.N019_JURISDICTION_FAILURE);
					throw new PermissionNotFoundException("INVALID_PERMISSION");
				}
			}
			// still exit execution if package is included but not defined in
			// apiActionCodeMatrix map
			else {
				throw new UnauthorizedException(
						Localization.getString(RestAPIConstants.EN, "MISSING_ACCESS_CONFIG"));
			}
		}
	}
	
	private boolean isAuditRequired(JoinPoint joinPoint) {
		Object[] arguments = joinPoint.getArgs();
		String undefined = "undefined";
		if(arguments.length > 5 && arguments[5] != null && StringUtils.isNotEmpty(String.valueOf(arguments[5])) &&
				!undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
			return !(NO_AUDIT.equalsIgnoreCase(arguments[5].toString()));
        }
		return true;
	}

	private String getActionCode(JoinPoint joinPoint,GTPRunData data,String interceptedMethod) throws JsonProcessingException, GTPException
	{
		Object[] arguments=joinPoint.getArgs();
		String undefined = "undefined";
		if(interceptedMethod.equals("getBatchDetails")){
			String productCode = null;
			 String subProductCode = null;
			if(arguments[0] != null && StringUtils.isNotEmpty(String.valueOf(arguments[0])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
				productCode = arguments[0].toString().substring(0, 2);
				if(arguments.length >= 4 && arguments[4] != null && StringUtils.isNotEmpty(String.valueOf(arguments[4])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
                   subProductCode = arguments[4].toString();
               }
				return setActionCodeForGetDetails(productCode, subProductCode);
			}
			else if(arguments[1] != null && StringUtils.isNotEmpty(String.valueOf(arguments[1])) && arguments[2] != null && StringUtils.isNotEmpty(String.valueOf(arguments[2]))&& !undefined.equalsIgnoreCase(String.valueOf(arguments[2]))) {
				productCode = arguments[2].toString();
				if(arguments[4] != null && StringUtils.isNotEmpty(String.valueOf(arguments[4])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
					subProductCode = arguments[4].toString();
               }
				return setActionCodeForGetDetails(productCode, subProductCode);
			}
			else if(arguments[3] != null && StringUtils.isNotEmpty(String.valueOf(arguments[3])) && arguments[2] != null && StringUtils.isNotEmpty(String.valueOf(arguments[2])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[2]))) {
				productCode = arguments[2].toString();
				return setActionCodeForTemplateDetails(productCode, subProductCode);
			}
			else {
				throw new GTPBusinessValidationException(
						Localization.getString(data.getGtpUser().getLanguage(), "GET_DETAILS_NOT_NULL_PARAMS"));
			}
		}
		else if(interceptedMethod.equals("getDetails") || interceptedMethod.equals("getAdminDetails")){
			String productCode = null;
			 String subProductCode = null;
			if(arguments[0] != null && StringUtils.isNotEmpty(String.valueOf(arguments[0])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
				productCode = arguments[0].toString().substring(0, 2);
				if(arguments[2] != null && StringUtils.isNotEmpty(String.valueOf(arguments[2])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[2])) &&
						BusinessCodes.N502_BENEFICIARYMASTER.equalsIgnoreCase( arguments[2].toString()) ) {
					productCode = arguments[2].toString();
				}
				if(arguments[4] != null && StringUtils.isNotEmpty(String.valueOf(arguments[4])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
					subProductCode = arguments[4].toString();
               }
				return setActionCodeForGetDetails(productCode, subProductCode);
			}
			else if(arguments[1] != null && StringUtils.isNotEmpty(String.valueOf(arguments[1])) && arguments[2] != null && StringUtils.isNotEmpty(String.valueOf(arguments[2]))&& !undefined.equalsIgnoreCase(String.valueOf(arguments[2]))) {
				productCode = arguments[2].toString();
				if(arguments[4] != null && StringUtils.isNotEmpty(String.valueOf(arguments[4])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
					subProductCode = arguments[4].toString();
               }
				return setActionCodeForGetDetails(productCode, subProductCode);
			}
			else if(arguments[3] != null && StringUtils.isNotEmpty(String.valueOf(arguments[3])) && arguments[2] != null && StringUtils.isNotEmpty(String.valueOf(arguments[2])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[2]))) {
				productCode = arguments[2].toString();
				if(arguments[4] != null && StringUtils.isNotEmpty(String.valueOf(arguments[4])) && !undefined.equalsIgnoreCase(String.valueOf(arguments[0]))) {
					subProductCode = arguments[4].toString();
               }
				return setActionCodeForTemplateDetails(productCode, subProductCode);
			}
			else {
				throw new GTPBusinessValidationException(
						Localization.getString(data.getGtpUser().getLanguage(), "GET_DETAILS_NOT_NULL_PARAMS"));
			}
		}
		else if(interceptedMethod.equals("getBankDetails")){
			Object[] detailsArguments=joinPoint.getArgs();
			String productCode = null;
			if(detailsArguments[0] != null) {
				productCode = detailsArguments[0].toString().substring(0, 2);
				return setActionCodeForGetBankDetails(productCode);
			}
			else {
				throw new GTPBusinessValidationException(
						Localization.getString(data.getGtpUser().getLanguage(), "GET_DETAILS_NOT_NULL_PARAMS"));
			}
		} 

		else if(interceptedMethod.equals("updateReference")) 
		{
	      return getActionCodeforUpdatereference(arguments,data);	
		}
		else if(interceptedMethod.equals("linkEntity") && arguments[0]!=null) {
			LinkEntityRequest linkEntityRequest = (LinkEntityRequest)arguments[0];
			if(StringUtils.isNotBlank(linkEntityRequest.getId())){
				String productCode = linkEntityRequest.getId().substring(0, 2);
				if(StringUtils.isNotBlank(productCode) && BusinessCodesResourceProvider.checkBusinessCode("N001", productCode)) {
					GTPScreenDescriptor screenDescriptor=(GTPScreenDescriptor) OpenAPIUtil.getscreenDescriptor(data, productCode, "UPDATE_ENTITY").getTemplateInfo().getTemp("screenDescriptor");
					if(screenDescriptor != null) {
						return screenDescriptor.getActionCode();
					}
				}
			}
		}
		
		else if(interceptedMethod.equals("genericdeleteTemplate"))
		{
			String tempalteId = (String) arguments[0];
			String productCode = (String) arguments[1];
			String subProductCode = (String) arguments[2];
			GTPScreenDescriptor screenDescriptor=(GTPScreenDescriptor) OpenAPIUtil.preProcessdeleteTemplate(tempalteId,productCode,subProductCode,data).getTemplateInfo().getTemp("screenDescriptor");
			return screenDescriptor.getActionCode();
		}
		else if(interceptedMethod.equals("deleteAdminFeature")) {
			String productCode = (String) arguments[1];
			String actioncode = getActionCodeForDeleteFeature(productCode);
			return actioncode;
		}
		else if(interceptedMethod.equals("cancelAdminFeature")) {
			String productCode = (String) arguments[2];
			String actioncode = getActionCodeForCancelFeature(productCode);
			return actioncode;
		}
		else if (arguments.length> 2 && arguments[2] != null && interceptedMethod.equals("submitGenericProduct"))
		{
			String payload =(String) arguments[2];
			GTPScreenDescriptor screenDescriptor=(GTPScreenDescriptor) OpenAPIUtil.preProcessStringPayload(payload,data).getTemplateInfo().getTemp("screenDescriptor");
			return screenDescriptor.getActionCode();
		}
		else if(interceptedMethod.equals("getDocumentData")){
			Object[] detailsArguments=joinPoint.getArgs();
			String productCode = null;
			if(detailsArguments[0] != null) {
				productCode = detailsArguments[0].toString().substring(0, 2);
				return setActionCodeForGetDocumentData(productCode);
			}
			else
			{
				return OPEN_GENERAL_EC;
			}
		} else if (arguments.length> 2 && arguments[2] != null && interceptedMethod.equals("submitGenericFeature"))
		{
			String payload =(String) arguments[2];
			GTPScreenDescriptor screenDescriptor=(GTPScreenDescriptor) OpenAPIUtil.preProcessStringPayload(payload,data).getTemplateInfo().getTemp("screenDescriptor");
			return screenDescriptor.getActionCode();
		}
		else {
			return GTPRequestActionBinder.getActionCodeForGenericAPIS(interceptedMethod);
		}
		return null;
		
	}
	
	private String setActionCodeForGetBankDetails(String productCode)
	{
		String actionCode = null;
		if(productCode.equalsIgnoreCase(BusinessCodes.N001_SI))
		{
			actionCode = SBLC_TEMPLATE_DETAILS;
		}
		if(productCode.equalsIgnoreCase(BusinessCodes.N001_BG))
		{
			actionCode = BG_TEMPLATE_DETAILS;
		}
		return actionCode;
	}
	
	
	
	private String getActionCodeForDeleteTemplate(String productCode)
	{
		String actionCode = null;
		if(productCode.equalsIgnoreCase(BusinessCodes.N001_UT))
		{
			actionCode = DELETE_UT_TEMPLATE;
		}
		return actionCode;
	}
	
	private String getActionCodeForDeleteFeature(String productCode)
	{
		String actionCode = null;
		if(productCode.equalsIgnoreCase(BusinessCodes.N502_BENEFICIARYMASTER))
		{
			actionCode = OPEN_DELETE_BENEFICIARY_MASTER_BSFMC;
		} else if(productCode.equalsIgnoreCase(BusinessCodes.N502_BENEFICIARYUPLOAD))
		{
			actionCode = OPEN_DELETE_BENEFICIARY_UPLOAD_BSFMC;
		} else if(productCode.equalsIgnoreCase(BusinessCodes.N502_EXTERNALSTATEMENTUPLOAD))
		{
			actionCode = OPEN_DELETE_EXT_STMT_UPLOAD_CSFMC;
		} else if(productCode.equalsIgnoreCase(BusinessCodes.N001_UT))
		{
			actionCode = DELETE_UT_TEMPLATE;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N502_EXTERNALACCOUNTS))
		{
			actionCode = OPEN_DELETE_EXTERNAL_ACCT_CSFMC;
		}
		return actionCode;
	}
	
	private String getActionCodeForCancelFeature(String productCode)
	{
		String actionCode = null;
		switch (productCode) {
			case BusinessCodes.N502_BENEFICIARYMASTER:
				actionCode = OPEN_CANCEL_BENEFICIARY_MASTER_BSFMC;
				break;
			case BusinessCodes.N502_BENEFICIARYUPLOAD:
				actionCode = OPEN_CANCEL_BENEFICIARY_UPLOAD_BSFMC;
				break;
			case BusinessCodes.N502_EXTERNALSTATEMENTUPLOAD:
				actionCode = OPEN_CANCEL_STATEMENT_UPLOAD_CSFMC;
				break;
			case BusinessCodes.N502_EXTERNALACCOUNTS:
				actionCode = OPEN_CANCEL_EXTERNAL_ACCT_CSFMC;
				break;
			case BusinessCodes.N001_UT:
				actionCode = CANCLE_UT_TEMPLATE;
				break;
			default:
				break;
		}
		return actionCode;
	}
	
	private String getActionCodeforUpdatereference(Object[] arg,GTPRunData data)
	{
		if(arg[0]!=null) 
		{
			String refId=arg[0].toString();
			if(OpenAPIUtil.isValidRefId(refId)) 
			{
			   String productCode=arg[0].toString().substring(0, 2);
			   String operation="SUBMIT";
			   String option="UPDATE_CUSTOMER_REF";
			   GTPScreenDescriptor screenDescriptor=(GTPScreenDescriptor) OpenAPIUtil.getscreenDescriptor(data, productCode,null,operation,option,null).getTemplateInfo().getTemp(OpenAPIUtil.SCREEN_DESCRIPTOR);
			   return screenDescriptor.getActionCode();
		}
	  }
		return null;
	}

	private String setActionCodeForGetDetails(String productCode, String subProductCode)
	{
		String actionCode = null;
		if(productCode.equalsIgnoreCase(BusinessCodes.N001_LC))
		{
			actionCode = OPEN_DRAFT_LC_INITIATION_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_TD))
		{
			actionCode = OPEN_INQUIRE_TD_HISTORY_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_UT)) {
			actionCode = "OpenDraftUTInitiationList";
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N502_BENEFICIARYMASTER)) {
			actionCode = "OpenDisplayBeneficiaryMasterBSFMC";
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N502_EXTERNALACCOUNTS)) {
			actionCode = "OpenDisplayExternalAccountCSFMC";
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N502_BENEFICIARYUPLOAD)) {
			actionCode = "OpenDisplayBeneficiaryUploadTnxBSFMC";
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N502_EXTERNALSTATEMENTUPLOAD)) {
			actionCode = "OpenDisplayExtStmtUploadCSFMC";
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_SE))
		{
			 if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_SEEML))
             {
                     actionCode = OPEN_DRAFT_SEEML_FREEFORMAT_LIST;
             }
			 else if ((subProductCode!= null) && subProductCode.trim().equalsIgnoreCase("MFREG"))
             {
                     actionCode = OPEN_DRAFT_SEEML_FREEFORMAT_LIST;
                     actionCode = OPEN_DRAFT_SEEML_FREEFORMAT_LIST;
             }
             else if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_CTCHP))
             {
                     actionCode = OPEN_DRAFT_CTCHP_FREEFORMAT_LIST;
             }
             else if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_ULOAD))
             {
                     actionCode = OPEN_DRAFT_ULOAD_FREEFORMAT_LIST;
             } 
             else if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_ADVNO))
             {
                     actionCode = OPEN_ADVNO_FREE_FORMAT_EIXSTING_LIST;
             }
             else if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_OTHER))
             {
                     actionCode = OPEN_DRAFT_SE_OTHER_FREE_FORMAT_EIXSTING_LIST;
             }
             else  if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_LNCDS))
             {
                     actionCode = OPEN_DRAFT_COMPLIANCE_DOCUMENT_LIST;
             }
			 else if ((subProductCode != null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_CQS))
			 {
				     actionCode = OPEN_DRAFT_SECQS_FREEFORMAT_LIST;
			 }
			 else
			 {
				     actionCode = OPEN_DRAFT_SE_FREEFORMAT_LIST;
			 }
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_EL))
		{
			actionCode = OPEN_DRAFT_EL_FREEFORMAT_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_IC))
		{
			actionCode = OPEN_DRAFT_IC_FREEFORMAT_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_EC))
		{
			actionCode = OPEN_DRAFT_EC_INITIATION_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_TF))
		{
			actionCode = OPEN_DRAFT_TF_INITIATION_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_SG))
		{
			actionCode = OPEN_DRAFT_SG_INITIATION_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_FT))
		{
			actionCode = OPEN_DRAFT_FT_TRADE_INITIATION_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_IR))
		{
			actionCode = OPEN_DRAFT_IR_FREEFORMAT_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_LI))
		{
			actionCode = OPEN_DRAFT_LI_INITIATION_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_SI))
		{
			actionCode = OPEN_DRAFT_SI_INITIATION_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_SR))
		{
			actionCode = OPEN_DRAFT_SR_FREEFORMAT_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_LN))
		{
			actionCode = OPEN_DRAFT_LN_FREEFORMAT_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_BK))
		{
			 if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_BK_LOAN_REPRICING))
             {
                     actionCode = OPEN_DRAFT_BK_ROLLOVER_LIST;
             }else if ((subProductCode!= null) && subProductCode.equalsIgnoreCase(BusinessCodes.N047_BK_FEE_PAYMENT))
            	 {
            		 actionCode = OPEN_DRAFT_BK_FEE_PAYMENT_LIST;
            	 }else
			actionCode = OPEN_DRAFT_BK_FREEFORMAT_LIST;
		}
		else if(DefaultResourceProvider.isSwift2019Enabled() &&
				productCode.equalsIgnoreCase(BusinessCodes.N001_BG))
		{
			actionCode = OPEN_DRAFT_UI_INITIATION_LIST;
		}
		else if(DefaultResourceProvider.isSwift2019Enabled() &&
				productCode.equalsIgnoreCase(BusinessCodes.N001_BR))
		{
			actionCode = OPEN_DRAFT_UA_FREEFORMAT_LIST;
		}
		return actionCode;
	}
	
	private String setActionCodeForTemplateDetails(String productCode, String subProductCode)
	{
		String actionCode = null;
		List<String> cashSubProducts = ProductGroupMapUtils.getSubProductsForCashFT();
		boolean isCashProduct = cashSubProducts.contains(subProductCode);
		if(productCode.equalsIgnoreCase(BusinessCodes.N001_LC) || productCode.equalsIgnoreCase(BusinessCodes.N001_SI))
		{
			actionCode = OPEN_TEMPLATE_LC_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_EC))
		{
			actionCode = OPEN_TEMPLATE_EC_LIST;
		}
		else if(!DefaultResourceProvider.isSwift2019Enabled() &&
				productCode.equalsIgnoreCase(BusinessCodes.N001_BG))
		{
			actionCode = OPEN_TEMPLATE_BG_LIST;
		}
		else if(DefaultResourceProvider.isSwift2019Enabled() &&
				productCode.equalsIgnoreCase(BusinessCodes.N001_BG))
		{
			actionCode = OPEN_TEMPLATE_UI_LIST;
		}
		else if(isCashProduct && productCode.equalsIgnoreCase(BusinessCodes.N001_FT))
		{
			actionCode = OPEN_TEMPLATE_CASH_FT_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_FT))
		{
			actionCode = OPEN_TEMPLATE_FT_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N064_BK))
		{
			actionCode = OPEN_TEMPLATE_BK_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_TF))
		{
			actionCode = OPEN_TEMPLATE_TF_LIST;
		}
		else if(productCode.equalsIgnoreCase(BusinessCodes.N001_IC))
		{
			actionCode = OPEN_TEMPLATE_IC_LIST;
		}
		return actionCode;
	}
	
	private String setPermissionForDeleteTemplate(GTPRunData data)
	{
		 StringBuilder permission = new StringBuilder();
		   if(BusinessCodes.N001_FT.equals(data.getParameters().getString(PRODCUT_CODE))&&(BusinessCodes.N047_TRADE_INTERNAL_TRANSFER.equals(data.getParameters().getString(SUB_PRODUCT_CODE))||BusinessCodes.N047_TRADE_OUTGOING_TRANSFER.equals(data.getParameters().getString(SUB_PRODUCT_CODE))))
		   {
			   permission.append(BusinessCodes.N048_TRADE.toLowerCase());
			   permission.append('_');
		   }
		   permission.append(data.getParameters().getString(PRODCUT_CODE).toLowerCase());
		   permission.append("_save");
		   return permission.toString();
	}

	 private String setActionCodeForGetDocumentData(String productCode)
	 {
		 String actionCode = null;
			if(productCode.equalsIgnoreCase(BusinessCodes.N001_EC))
			{
				actionCode = OPEN_GENERAL_EC;
			} 
			else if(productCode.equalsIgnoreCase(BusinessCodes.N001_IC))
			{
				actionCode = OPEN_GENERAL_IC;
			}
			else if(productCode.equalsIgnoreCase(BusinessCodes.N001_EL))
			{
				actionCode = OPEN_GENERAL_EL;
			}
			return actionCode;
	 }
	 
	
}

