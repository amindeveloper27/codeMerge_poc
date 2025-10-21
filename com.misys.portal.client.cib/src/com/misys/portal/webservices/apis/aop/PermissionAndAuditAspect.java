package com.misys.portal.webservices.apis.aop;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;

import com.finastra.openapi.api.services.AdminService;
import com.finastra.openapi.api.services.TransactionsService;
import com.finastra.openapi.common.OpenAPIUtil;
import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.PermissionNotFoundException;
import com.misys.portal.product.bk.services.BulkMapper;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.webservices.apis.exception.UnauthorizedException;
import com.misys.portal.webservices.apis.services.OpenApiRunData;

/**
 * Aspect class for checking permissions for an endpoint access
 * 
 * @author shyamcha
 * 
 */
@Order(3)
@Aspect
public class PermissionAndAuditAspect {

	@Autowired
	OpenApiRunData openApiRunData;
	
	@Autowired
	TransactionsService transactionService;
	
	@Autowired
	AdminService adminService;

	private static final Logger LOG = LoggerFactory.getLogger(PermissionAndAuditAspect.class);
	
	private static final String ACTION_CODE_SAVE_LC= "SaveLCTemplate";
	
	private static final String SAVE_PERMISSION= "lc_save";
	
	private static final String APPROVETRANSACTION= "approveTransaction";
	
	private static final String RETURNTRANSACTION= "rejectTransaction";
	
	private static final String APPROVEADMINTRANSACTION= "approveAdminTransaction";
	
	private static final String RETURNADMINTRANSACTION= "rejectAdminTransaction";
	
	private static final String REVERTADMINTRANSACTION= "revertAdminTransaction";
	
	private static final String REJECT_CHEQUES_PERMISSION= "se_chequeservices_approve";
	
	private static final String APPROVE_PERMISSION = "_approve";
	
	private static final String VERIFY_PERMISSION = "_verify";
	
	private static final String SEND_PERMISSION = "_send";
	
	private static final String SUB_TNX_STAT_CODE = "sub_tnx_stat_code";
	
	private static final String EU_01= "EU_01";
	private static final String EX_01= "EX_01";
	private static final String EU_12= "EU_12";
	private static final String EU_02= "EU_02";
	private static final String EX_12= "EX_12";
	private static final String EX_02= "EX_02";
	private static final String UT_02= "UT_02";
	private static final String UT_12= "UT_12";
	private static final String UT_01= "UT_01";
	private static final String BM_01= "BM_01";
	private static final String BM_02= "BM_02";
	private static final String BM_12= "BM_12";
	private static final String BU_01= "BU_01";
	private static final String BU_02= "BU_02";
	private static final String BU_12= "BU_12";
	private static final String LC_01= "LC_01";
	private static final String SE_13 = "SE_13";
	private static final String LC_03= "LC_03";
	private static final String LC_13= "LC_13";
	private static final String SI_01= "SI_01";
	private static final String SI_03= "SI_03";
	private static final String SI_13= "SI_13";
	private static final String EL_13= "EL_13";
	private static final String EL_01= "EL_01";
	private static final String SR_13= "SR_13";
	private static final String IR_13= "IR_13";
	private static final String IC_13= "IC_13";
	private static final String BR_13= "BR_13";
	private static final String EC_01= "EC_01";
	private static final String EC_03= "EC_03";
	private static final String EC_13= "EC_13";
	private static final String SG_01= "SG_01";
	private static final String SG_13= "SG_13";
	private static final String TF_01= "TF_01";
	private static final String TF_13= "TF_13";
	private static final String LI_01= "LI_01";
	private static final String LI_13= "LI_13";
	private static final String FT_01= "FT_01";
	private static final String FT_14= "FT_14";
	private static final String TD_01= "TD_01";
	private static final String TD_03= "TD_03";
	private static final String TD_13= "TD_13";
	private static final String BG_03= "BG_03";
	private static final String BG_13="BG_13";
	private static final String BK_01= "BK_01";
	private static final String LN_01= "LN_01";
	private static final String LN_03= "LN_03";	
	private static final String LN_13= "LN_13";	
	private static final String LN_88= "LN_88";	
	private static final String EL_13_12 = "EL_13_12";
	private static final String EL_13_19 = "EL_13_19";
	private static final String SR_13_12 = "SR_13_12";
	private static final String SR_13_19 = "SR_13_19";
	private static final String BG_01 = "BG_01";
	private static final String IC_01 = "IC_01";
	private static final String SE_01 = "SE_01";
	private static final String SE_APPROVE = "SubmitSEInitiation";
	private static final String SE_ULOAD_APPROVE ="SubmitFileUploadSEInitiation";
	private static final String SE_SUBMIT_REJECT = "OpenUnsignedSEInitiation";
	private static final String SE_CHEQUE_SUBMIT_REJECT = "ReturnUnsignedCSInitiation";
	private static final String SE_ULOAD_REJECT = "OpenUnsignedSEFileUploadList";
	private static final String LCSUBMIT_APPROVE= "SubmitLCInitiation";
	private static final String BKSUBMIT_APPROVE= "SubmitRepricingLN";
	private static final String BKSUBMIT_RETURN= "ReturnUnsignedLNRepricingInitiation";
	private static final String LNSUBMIT_APPROVE= "SubmitLNInitiation";
	private static final String LNAMEND_APPROVE= "SubmitLNAmendment";
	private static final String LNAMEND_RETURN= "ReturnUnsignedLNIncrease";
	private static final String LNPAYMENT_APPROVE= "SubmitLNFreeFormat";
	private static final String LNPAYMENT_RETURN= "ReturnUnsignedLNPayment";
	private static final String LNQuickLoanRepricing_APPROVE= "SubmitLNQuickRepricing";
	private static final String LNQuickLoanRepricing_RETURN= "ReturnUnsignedLNQuickLoanRepricing";
	private static final String LNSUBMIT_RETURN= "ReturnUnsignedLNInitiation";
	private static final String LCAMEND_APPROVE= "SubmitLCAmendment";
	private static final String LCMTB_APPROVE= "SubmitLCFreeFormat";
	private static final String LCSUBMIT_RETURN= "ReturnUnsignedLCInitiation";
	private static final String LCAMEND_RETURN= "ReturnUnsignedLCAmendment";
	private static final String LCMTB_RETURN= "ReturnUnsignedLCMessageToBank";
	private static final String SISUBMIT_APPROVE= "SubmitSIInitiation";
	private static final String SIAMEND_APPROVE= "SubmitSIAmendment";
	private static final String SIMTB_APPROVE= "SubmitSIFreeFormat";
	private static final String SISUBMIT_RETURN= "ReturnUnsignedSIInitiation";
	private static final String SIAMEND_RETURN= "ReturnUnsignedSIAmendment";
	private static final String SIMTB_RETURN= "ReturnUnsignedSIMessageToBank";
	private static final String ELMTB_SUBMIT= "SubmitELFreeFormat";
	private static final String EL_SUBMIT= "SubmitELInitiation";
	private static final String ELMTB_RETURN= "ReturnUnsignedELMessageToBank";
	private static final String EL_RETURN= "ReturnUnsignedELInitiation";
	private static final String ELTRANSFER_SUBMIT= "SubmitELTransfer";
	private static final String ELTRANSFER_RETURN= "ReturnUnsignedELTransfer";
	private static final String SRTRANSFER_SUBMIT= "SubmitSRTransfer";
	private static final String SRASSIGN_SUBMIT= "SubmitSRAssignee";
	private static final String SRTRANSFER_RETURN= "ReturnUnsignedSRTransfer";
	private static final String SRASSIGN_RETURN= "ReturnUnsignedSRAssignee";
	private static final String SRMTB_SUBMIT= "SubmitSRFreeFormat";
	private static final String SRMTB_RETURN= "ReturnUnsignedSRMessageToBank";
	private static final String IRMTB_APPROVE= "SubmitIRFreeFormat";
	private static final String IRMTB_RETURN= "ReturnUnsignedIR";
	private static final String ICMTB_APPROVE= "SubmitICFreeFormat";
	private static final String ICMTB_RETURN= "ReturnUnsignedICMessageToBank";
	private static final String ECSUBMIT_APPROVE= "SubmitECInitiation";
	private static final String ECSUBMIT_RETURN= "ReturnUnsignedECInitiation";
	private static final String ECAMEND_APPROVE= "SubmitECAmendment";
	private static final String ECAMEND_RETURN= "ReturnUnsignedECAmendment";
	private static final String ECMTB_APPROVE= "SubmitECUpdate";
	private static final String ECMTB_RETURN= "ReturnUnsignedECMessageToBank";
	private static final String SGSUBMIT_APPROVE= "SubmitSGInitiation";
	private static final String SGSUBMIT_RETURN= "ReturnUnsignedSGInitiation";
	private static final String SGMTB_APPROVE= "SubmitSGUpdate";
	private static final String SGMTB_RETURN= "ReturnUnsignedSGMessageToBank";
	private static final String LISUBMIT_APPROVE= "SubmitLIInitiation";
	private static final String LISUBMIT_RETURN= "ReturnUnsignedLIInitiation";
	private static final String LIMTB_APPROVE= "SubmitLIUpdate";
	private static final String LIMTB_RETURN= "ReturnUnsignedLIMessageToBank";
	private static final String TFSUBMIT_APPROVE= "SubmitTFInitiation";
	private static final String TFSUBMIT_RETURN= "ReturnUnsignedTFInitiation";
	private static final String TFUPDATE_APPROVE= "SubmitTFUpdate";
	private static final String TFUPDATE_RETURN= "ReturnUnsignedTFMessageToBank";
	private static final String FTSUBMIT_APPROVE= "SubmitFTTradeInitiation";
	private static final String FT_RECURRING_SUBMIT_APPROVE= "SubmitRecurring";
	private static final String FTSUBMIT_RETURN= "ReturnUnsignedFTTradeInitiation";
	private static final String FT_RECURRING_SUBMIT_RETURN= "ReturnUnsignedRecurring";
	private static final String FTSUBMIT_CASH_APPROVE= "SubmitFTInitiation";
	private static final String FTSUBMIT_CASH_RETURN= "ReturnUnsignedFTInitiation";
	private static final String TDSUBMIT_CASH_APPROVE = "SubmitTDInitiation";
	private static final String TDUPDATESUBMIT_CASH_APPROVE = "SubmitTDUpdate";
	private static final String TDLIQUIDATESUBMIT_CASH_APPROVE = "SubmitTDWithdrawal";
	private static final String TDSUBMIT_CASH_RETURN= "ReturnUnsignedTDInitiation";
	private static final String TDUPDATESUBMIT_CASH_RETURN="ReturnUnsignedTDUpdate";
	private static final String TDLIQUIDATESUBMIT_CASH_RETURN="ReturnUnsignedTDWithdrawal";
	private static final String UNDERSCORE_ATTRIBUTE = "_";
	private static final String ASTERISK_ATTRIBUTE = "*";
	private static final String ELASSIGN_SUBMIT= "SubmitELAssignee";
	private static final String ELASSIGN_RETURN= "ReturnUnsignedELAssignee";
	private static final String BGSUBMITDGAR_RETURN= "ReturnUnsignedIUDGARInitiation";
	private static final String BGSUBMITDEPU_RETURN= "ReturnUnsignedIUDEPUInitiation";
	private static final String BGSUBMITSTBY_RETURN= "ReturnUnsignedIUSTBYInitiation";
	private static final String BGSUBMITDGAR_APPROVE= "SubmitIUDGARInitiation";
	private static final String BGSUBMITSTBY_APPROVE= "SubmitIUSTBYInitiation";
	private static final String BGSUBMITDEPU_APPROVE= "SubmitIUDEPUInitiation";
	private static final String BGMTB_DGAR_APPROVE= "SubmitIUDGARFreeFormat";
	private static final String BGMTB_STBY_APPROVE= "SubmitIUSTBYFreeFormat";
	private static final String BGMTB_DEPU_APPROVE= "SubmitIUDEPUFreeFormat";
	private static final String BGMTB_DGAR_RETURN= "ReturnUnsignedIUDGARFreeFormat";
	private static final String BGMTB_STBY_RETURN= "ReturnUnsignedIUSTBYFreeFormat";
	private static final String BGMTB_DEPU_RETURN= "ReturnUnsignedIUDEPUFreeFormat";
	private static final String BGAMEND_DGAR_APPROVE= "SubmitIUDGARAmendment";
	private static final String BGAMEND_DGAR_RETURN= "ReturnUnsignedIUDGARAmendment";
	private static final String BGAMEND_DEPU_APPROVE= "SubmitIUDEPUAmendment";
	private static final String BGAMEND_DEPU_RETURN= "ReturnUnsignedIUDEPUAmendment";
	private static final String BGAMEND_STBY_APPROVE= "SubmitIUSTBYAmendment";
	private static final String BGAMEND_STBY_RETURN= "ReturnUnsignedIUSTBYAmendment";
	private static final String BRMTB_DGAR_RETURN= "ReturnUnsignedRUDGARFreeFormat";
	private static final String BRMTB_STBY_RETURN= "ReturnUnsignedRUSTBYFreeFormat";
	private static final String BRMTB_DEPU_RETURN= "ReturnUnsignedRUDEPUFreeFormat";
	private static final String BRMTB_DGAR_APPROVE= "SubmitRUDGARFreeFormat";
	private static final String BRMTB_STBY_APPROVE= "SubmitRUSTBYFreeFormat";
	private static final String BRMTB_DEPU_APPROVE= "SubmitRUDEPUFreeFormat";
		private static final String ICSUBMIT_APPROVE= "SubmitICInitiation";
	private static final String ICSUBMIT_RETURN= "ReturnUnsignedICInitiation";
	private static final String CREATEGROUPS= "CreateGroups";
	private static final String MODIFYACCOUNTGROUPS= "ModifyAccountGroups";
	private static final String DELETEGROUP= "DeleteGroup";
	private static final String GETUSERGROUPDETAILS= "GetUserGroupDetails";
	private static final String NO_PERMISSION = "no_permission";
	private static final String FTSUBMIT_FEE_APPROVE = "SubmitMultipleFee";
	private static final String FTSUBMIT_FEE_RETURN = "ReturnMultipleFee";
	private static final String CREATE_AUTOSAVE = "CreateAutoSave";
	private static final String UPDATE_AUTOSAVE = "UpdateAutoSave";
	private static final String GET_AUTOSAVE_DATA = "GetAutoSavedData";
	private static final String DELETE_AUTOSAVE_DATA = "DeleteAutosavedFormData";
	private static final String GET_FILE_UPLOAD_METHOD = "getFileMetadata";
	private static final String REQUEST_ACCOUNT_STATEMENT = "RequestAccountStatement";
	private static final String SE_SEEML_SUBMIT_REJECT = "ReturnSEInitiation";
	private static final String SE_SEEML_13_APPROVE = "SubmitSecureEmailExisting";
	private static final String SE_SEEML_13_REJECT = "ReturnUnsignedSESEEMLMessageToBank";
	private static final String SE_ADVNO_13_APPROVE = "SubmitAdviseAndNotificationExisting";
	private static final String SE_ADVNO_13_REJECT = "ReturnUnsignedSEADVNOMessageToBank";
	private static final String SE_OTHER_13_APPROVE = "SubmitSEOTHERExisting";
	private static final String SE_OTHER_13_REJECT = "ReturnUnsignedSEOTHERMessageToBank";
	private static final String CATEGORY_CASH = "CASH";
	private static final String BK_CASH_SUBMIT_RETURN = "ReturnBKInitiation";
	private static final String BK_CASH_SUBMIT_APPROVE= "SubmitBKInitiation";
	private static final String BK_CASH_01 = "BK_CASH_01";
	
	
	
	private static final Set<String> actionSet = new HashSet<>(Arrays.asList(LCSUBMIT_APPROVE,LCAMEND_APPROVE,LCMTB_APPROVE,LCSUBMIT_RETURN,LCAMEND_RETURN,LCMTB_RETURN,ELMTB_SUBMIT, EL_SUBMIT, ELMTB_RETURN, EL_RETURN,ELTRANSFER_SUBMIT,ELTRANSFER_RETURN,IRMTB_APPROVE,IRMTB_RETURN,ICMTB_APPROVE,ICMTB_RETURN,ECSUBMIT_APPROVE,ECSUBMIT_RETURN,ECAMEND_APPROVE,ECAMEND_RETURN,ECMTB_APPROVE,ECMTB_RETURN,SGSUBMIT_APPROVE,SGSUBMIT_RETURN,SGMTB_APPROVE,SGMTB_RETURN,TFSUBMIT_APPROVE,TFSUBMIT_RETURN,TFUPDATE_APPROVE,TFUPDATE_RETURN,FTSUBMIT_APPROVE,FTSUBMIT_RETURN,ELASSIGN_SUBMIT,ELASSIGN_RETURN
			,LISUBMIT_APPROVE,LISUBMIT_RETURN,LIMTB_APPROVE,LIMTB_RETURN,SRASSIGN_SUBMIT,SRASSIGN_RETURN,SRMTB_SUBMIT,SRMTB_RETURN,SRTRANSFER_SUBMIT,SRTRANSFER_RETURN,SISUBMIT_APPROVE,SIAMEND_APPROVE,SIMTB_APPROVE,SISUBMIT_RETURN,SIAMEND_RETURN,SIMTB_RETURN
			,BGSUBMITDGAR_RETURN, BGSUBMITDEPU_RETURN, BGSUBMITSTBY_RETURN, BGSUBMITDGAR_APPROVE, BGSUBMITDEPU_APPROVE, BGSUBMITSTBY_APPROVE,BGMTB_DGAR_APPROVE,BGMTB_STBY_APPROVE,BGMTB_DEPU_APPROVE, BGAMEND_DGAR_APPROVE, BGAMEND_DEPU_APPROVE, BGAMEND_STBY_APPROVE,
			BGAMEND_DEPU_RETURN, BGAMEND_DGAR_RETURN, BGAMEND_STBY_RETURN, BRMTB_DGAR_RETURN, BRMTB_STBY_RETURN, BRMTB_DEPU_RETURN, BRMTB_DGAR_APPROVE, BRMTB_STBY_APPROVE, BRMTB_DEPU_APPROVE,BGMTB_DGAR_RETURN,BGMTB_STBY_RETURN,BGMTB_DEPU_RETURN,BKSUBMIT_APPROVE, BKSUBMIT_RETURN, LNAMEND_APPROVE, LNAMEND_RETURN, LNPAYMENT_APPROVE, LNPAYMENT_RETURN, LNQuickLoanRepricing_APPROVE, LNQuickLoanRepricing_RETURN, LNSUBMIT_APPROVE, LNSUBMIT_RETURN, FTSUBMIT_FEE_APPROVE, FTSUBMIT_FEE_RETURN,
			SE_SEEML_13_APPROVE, SE_SEEML_13_REJECT, SE_ADVNO_13_APPROVE, SE_ADVNO_13_REJECT, SE_OTHER_13_APPROVE, SE_OTHER_13_REJECT, FTSUBMIT_CASH_APPROVE, FTSUBMIT_CASH_RETURN, BK_CASH_SUBMIT_APPROVE, BK_CASH_SUBMIT_RETURN,ICSUBMIT_APPROVE,ICSUBMIT_RETURN));

	
	private static final Set<String> noPermissionActionCodes = new HashSet<>(Arrays.asList(CREATEGROUPS,MODIFYACCOUNTGROUPS,DELETEGROUP,GETUSERGROUPDETAILS, SE_SUBMIT_REJECT , SE_APPROVE, SE_ULOAD_APPROVE, CREATE_AUTOSAVE, UPDATE_AUTOSAVE, GET_AUTOSAVE_DATA, DELETE_AUTOSAVE_DATA, REQUEST_ACCOUNT_STATEMENT));

	@Pointcut("within(@org.springframework.stereotype.Controller *)")
	public void controller()
	{
		//Added as part of pointcut method
	}

	@Pointcut("execution(* com.finastra.openapi.api..*.*(..))")
	public void includePackages() {
		/*
		 * includes logging for all methods in openapi packages append pointcut
		 * expression to include more packages
		 */
	}
	

	@Before("controller() && includePackages()")
	public void permissionCheck(JoinPoint joinPoint) throws Throwable {
		GTPRunData data = openApiRunData.getGtpRundata();
		String apiPermission = null;
		String interceptedMethod = joinPoint.getSignature().getName();
		if (data!= null && !interceptedMethod.toLowerCase().contains("exceptionhandler")) {
			String actionCode=null;
			if(interceptedMethod.equals(APPROVETRANSACTION) || interceptedMethod.equals(RETURNTRANSACTION))
			{
				actionCode = getActionCodeForTransactionAPI(joinPoint, data, actionCode, interceptedMethod);
			} 
			else if (interceptedMethod.equals(APPROVEADMINTRANSACTION) || interceptedMethod.equals(RETURNADMINTRANSACTION) || 
					interceptedMethod.equals(REVERTADMINTRANSACTION)) {
				actionCode = getActionCodeForAdminAPI(joinPoint, data, actionCode, interceptedMethod);
			}
			else
			{
				actionCode = GTPRequestActionBinder.getActionCodeFromMethodName(interceptedMethod);
			}
			data.setAction(actionCode);
			// permission check to resources defined only in matrix
			if (actionCode != null) {
				LOG.info("checking user access permissions to resource");
				if (!(GET_FILE_UPLOAD_METHOD.equals(interceptedMethod)))
				{
					Audit.audit(data, BusinessCodes.N019_ACKNOWLEGMENT);
				}
				apiPermission = checkProductPermission(data, interceptedMethod, actionCode);
				if (ACTION_CODE_SAVE_LC.equals(actionCode))
				{
					apiPermission = SAVE_PERMISSION;
				}
				if (SE_CHEQUE_SUBMIT_REJECT.equals(actionCode))
				{
					apiPermission = REJECT_CHEQUES_PERMISSION;
				}
				if(noPermissionActionCodes.contains(actionCode))
				{
					apiPermission = NO_PERMISSION;
				}
				GTPUser user = (GTPUser)data.getUser();
				boolean isFirstLogin = LoginUtils.checkUserFirstLoggedIn(user);
				if (!OpenAPIUtil.validPermission(apiPermission, data) && !isFirstLogin) {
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

	private String checkProductPermission(GTPRunData data, String interceptedMethod, String actionCode)
	{
		String apiPermission;
		String permissionSuffix = APPROVE_PERMISSION;
		if (BusinessCodes.N015_PENDING_VERIFY.equals(data.getParameters().get(SUB_TNX_STAT_CODE))) {
			permissionSuffix = VERIFY_PERMISSION;
		}
		else if (BusinessCodes.N015_PENDING_SEND.equals(data.getParameters().get(SUB_TNX_STAT_CODE))) {
			permissionSuffix = SEND_PERMISSION;
		}
		if ((interceptedMethod.equals(APPROVETRANSACTION) || interceptedMethod.equals(RETURNTRANSACTION))
				&& actionSet.contains(data.getAction())) {
			if(StringUtils.isNotBlank(data.getParameters().getString(RestAPIConstants.SUB_PRODUCT_CODE)) && !data.getParameters().getString(RestAPIConstants.SUB_PRODUCT_CODE).equalsIgnoreCase(ASTERISK_ATTRIBUTE)) {
				String subProductCode = data.getParameters().getString(RestAPIConstants.SUB_PRODUCT_CODE).toLowerCase();
				apiPermission = (data.getParameters().getString(RestAPIConstants.PRODUCT_CODE).toLowerCase())
						.concat(UNDERSCORE_ATTRIBUTE)
						.concat(subProductCode)
						.concat(permissionSuffix);
			} else {
				apiPermission = data.getParameters().getString(RestAPIConstants.PRODUCT_CODE).toLowerCase().concat(APPROVE_PERMISSION);
			}
		} else {
			apiPermission = GTPRequestActionBinder.getPermissionFromAction(actionCode);
		}
		return apiPermission;
	}
	
	private String getActionCodeForAdminAPI(JoinPoint joinPoint, GTPRunData data,
			String actionCode, String interceptedMethod) throws GTPException
	{
		Object[] detailsArguments=joinPoint.getArgs();
		String transctionId= null;
		
		if(!ArrayUtils.isEmpty(detailsArguments) && detailsArguments[0] != null) {
			transctionId = detailsArguments[0].toString();
			String listKeys = adminService.retrieveOpenApiFTTransactionDetails(transctionId, detailsArguments[1].toString(), data);
			data.getParameters().setString(RestAPIConstants.LIST_KEYS, listKeys);
			String productCode = data.getParameters().getString(RestAPIConstants.PRODUCT_CODE);
			String tnxType = data.getParameters().getString("tnxType");
			// String getTransactionTypeForProductTransfer = String.join("_", productCode,tnxType,subTnxtype);
			String getTransactionTypeForProduct = String.join("_", productCode,tnxType);
			if (null != productCode && (interceptedMethod.equals(APPROVEADMINTRANSACTION) || interceptedMethod.equals(RETURNADMINTRANSACTION) || interceptedMethod.equals(REVERTADMINTRANSACTION))
					&& null != getTransactionTypeForProduct) {
				switch(getTransactionTypeForProduct) {
					case UT_01: 
					case UT_02:
					case UT_12:
						return "SubmitUTInitiation";
					case BM_01: 
					case BM_02: 
					case BM_12: return interceptedMethod.equals(APPROVEADMINTRANSACTION) ? "OpenApproveBeneficiaryMasterBSFMC" :
						interceptedMethod.equals(RETURNADMINTRANSACTION) ? "OpenReturnBeneficiaryMasterBSFMC" : "OpenRevertBeneficiaryMasterBSFMC";
					case BU_01: 
					case BU_02: 
					case BU_12: return interceptedMethod.equals(APPROVEADMINTRANSACTION) ? "OpenApproveBeneficiaryUploadBSFMC" :
						interceptedMethod.equals(RETURNADMINTRANSACTION) ? "OpenReturnBeneficiaryUploadBSFMC" : "OpenRevertBeneficiaryUploadBSFMC";
					case EX_01: 
					case EX_02: 
					case EX_12: return interceptedMethod.equals(APPROVEADMINTRANSACTION) ? "OpenApproveExternalAccountCSFMC" :
						interceptedMethod.equals(RETURNADMINTRANSACTION) ? "OpenReturnExternalAccountCSFMC" : "OpenRevertExternalAccountCSFMC";
					case EU_01: 
					case EU_02: 
					case EU_12: return interceptedMethod.equals(APPROVEADMINTRANSACTION) ? "OpenApproveExtStmtUploadCSFMC" :
						interceptedMethod.equals(RETURNADMINTRANSACTION) ? "OpenReturnExtStmtUploadCSFMC" : "OpenRevertExtStmtUploadCSFMC";
					default : return actionCode;
				}
			}
		}
		return actionCode;
	}
	private String getActionCodeForTransactionAPI(JoinPoint joinPoint, GTPRunData data,
			String actionCode, String interceptedMethod) throws GTPException
	{
		Object[] detailsArguments=joinPoint.getArgs();
		String transctionId= null;
		if(!ArrayUtils.isEmpty(detailsArguments) && detailsArguments[0] != null) {
		transctionId = detailsArguments[0].toString();
		String listKeys = transactionService.retrieveOpenApiFTTransactionDetails(transctionId,data);
		data.getParameters().setString(RestAPIConstants.LIST_KEYS, listKeys);
		String productCode = data.getParameters().getString(RestAPIConstants.PRODUCT_CODE);
		String tnxType = data.getParameters().getString("tnxType");
		String subTnxtype = data.getParameters().getString(RestAPIConstants.SUB_TNX_TYPE_CODE);
		String getTransactionTypeForProductTransfer = String.join("_", productCode,tnxType,subTnxtype);
		String getTransactionTypeForProduct = String.join("_", productCode,tnxType);
		String subproductCode = null;
        if(StringUtils.isNotBlank(data.getParameters().getString(RestAPIConstants.SUB_PRODUCT_CODE))) {
            subproductCode = data.getParameters().getString(RestAPIConstants.SUB_PRODUCT_CODE);
        }
        if(StringUtils.isNotBlank(productCode) && StringUtils.isNotBlank(subproductCode) 
        		&& BusinessCodes.N001_BK.equals(productCode) && BulkMapper.getAllCashBulkSubproductCodes().contains(subproductCode)){
        	getTransactionTypeForProduct = String.join("_", productCode,CATEGORY_CASH,tnxType);
        }
		if(null!=productCode && null!=getTransactionTypeForProductTransfer && productCode.equals(BusinessCodes.N001_EL) && (EL_13_12.equals(getTransactionTypeForProductTransfer) || EL_13_19.equals(getTransactionTypeForProductTransfer))) {
				if(interceptedMethod.equals(APPROVETRANSACTION)) {
					switch(getTransactionTypeForProductTransfer)
					{
						case EL_13_12 :return ELTRANSFER_SUBMIT;
						case EL_13_19 :return ELASSIGN_SUBMIT;
						     default  :return actionCode;
					}
				}
				else 
				{
					if(interceptedMethod.equals(RETURNTRANSACTION)) {
						switch(getTransactionTypeForProductTransfer)
						{
							case EL_13_12 :return ELTRANSFER_RETURN;
							case EL_13_19 :return ELASSIGN_RETURN;
								default   :return actionCode;
						}
					}
				}
		}
		if(null!=productCode && null!=getTransactionTypeForProductTransfer && productCode.equals(BusinessCodes.N001_SR) && (SR_13_12.equals(getTransactionTypeForProductTransfer) || SR_13_19.equals(getTransactionTypeForProductTransfer))) {
			if(interceptedMethod.equals(APPROVETRANSACTION)) {
				switch(getTransactionTypeForProductTransfer)
				{
					case SR_13_12 :return SRTRANSFER_SUBMIT;
					case SR_13_19 :return SRASSIGN_SUBMIT;
					     default  :return actionCode;
				}
			}
			else 
			{
				if(interceptedMethod.equals(RETURNTRANSACTION)) {
					switch(getTransactionTypeForProductTransfer)
					{
						case SR_13_12 :return SRTRANSFER_RETURN;
						case SR_13_19 :return SRASSIGN_RETURN;
							default   :return actionCode;
					}
				}
			}
	}	
		if(interceptedMethod.equals(APPROVETRANSACTION) && FT_01.equals(getTransactionTypeForProduct) && !(listKeys.contains("TTPT") || listKeys.contains("TINT"))) {
			return FTSUBMIT_CASH_APPROVE;
		}
		if(interceptedMethod.equals(RETURNTRANSACTION) && FT_01.equals(getTransactionTypeForProduct) && !(listKeys.contains("TTPT") || listKeys.contains("TINT"))) {
			return FTSUBMIT_CASH_RETURN;
		}
		if(interceptedMethod.equals(APPROVETRANSACTION) && BK_01.equals(getTransactionTypeForProduct) && (listKeys.contains("BLFP"))) {
			return FTSUBMIT_FEE_APPROVE;
		}
		if(interceptedMethod.equals(RETURNTRANSACTION) && BK_01.equals(getTransactionTypeForProduct) && listKeys.contains("BLFP")) {
			return FTSUBMIT_FEE_RETURN;
		}
		if(interceptedMethod.equals(APPROVETRANSACTION) && null!=getTransactionTypeForProduct) {
			switch(getTransactionTypeForProduct) 
			{
				case LC_01: return LCSUBMIT_APPROVE;
				case LC_03: return LCAMEND_APPROVE;
				case LC_13: return LCMTB_APPROVE;
				case EL_13 : return ELMTB_SUBMIT;
				case EL_01 : return EL_SUBMIT;
				case SR_13 : return SRMTB_SUBMIT;
				case IR_13 : return IRMTB_APPROVE;
				case IC_13 :return ICMTB_APPROVE;
				case EC_01 :return ECSUBMIT_APPROVE;
				case EC_03: return ECAMEND_APPROVE;
				case EC_13: return ECMTB_APPROVE;
				case SG_01 : return SGSUBMIT_APPROVE;
				case SG_13 : return SGMTB_APPROVE;
				case LI_01 : return LISUBMIT_APPROVE;
				case LI_13 : return LIMTB_APPROVE;
				case TF_01: return TFSUBMIT_APPROVE;
				case TF_13: return TFUPDATE_APPROVE;
				case FT_01:return FTSUBMIT_APPROVE;
				case FT_14: return FT_RECURRING_SUBMIT_APPROVE;
				case TD_01: return TDSUBMIT_CASH_APPROVE;
				case TD_03: return TDUPDATESUBMIT_CASH_APPROVE;
				case TD_13: return TDLIQUIDATESUBMIT_CASH_APPROVE;
				case SI_01: return SISUBMIT_APPROVE;
				case SI_03: return SIAMEND_APPROVE;
				case SI_13: return SIMTB_APPROVE;
				case IC_01: return ICSUBMIT_RETURN;
				case LN_01: return LNSUBMIT_APPROVE;
				case BK_01: return BKSUBMIT_APPROVE;
				case LN_03: return LNAMEND_APPROVE;
				case LN_88: return LNQuickLoanRepricing_APPROVE;
				case LN_13: return LNPAYMENT_APPROVE;
				case BK_CASH_01: return BK_CASH_SUBMIT_APPROVE;
				case SE_13: {
					if(subproductCode != null) {
						switch(subproductCode) {
							case BusinessCodes.N047_SEEML:
								return SE_SEEML_13_APPROVE;
							case BusinessCodes.N047_ADVNO :
								return SE_ADVNO_13_APPROVE;
							case BusinessCodes.N047_OTHER :
								return SE_OTHER_13_APPROVE;
						}
					}
				}
					break;
				case SE_01: {
					switch (subproductCode) {
					case "ULOAD":
					return SE_ULOAD_APPROVE;
					}
				return SE_APPROVE;
				}
				case BG_03: {
					switch (subproductCode) {
					case "DGAR":
					return BGAMEND_DGAR_APPROVE;
					case "DEPU":
					return BGAMEND_DEPU_APPROVE;
					case "STBY":
					return BGAMEND_STBY_APPROVE;
					}
				}
					break;
				case BR_13 :{
					switch (subproductCode) {
					case "DGAR":
						return BRMTB_DGAR_APPROVE;
					case "DEPU":
						return BRMTB_DEPU_APPROVE;
					case "STBY":
						return BRMTB_STBY_APPROVE;
					}
				}
				case BG_01: {
					switch (subproductCode) {
					case "DGAR":
					return BGSUBMITDGAR_APPROVE;
					case "DEPU":
					return BGSUBMITDEPU_APPROVE;
					case "STBY":
					return BGSUBMITSTBY_APPROVE;
					}
					}
					break;
				case BG_13: {
					switch (subproductCode) {
					case "DGAR":
						return BGMTB_DGAR_APPROVE;
					case "DEPU":
						return BGMTB_DEPU_APPROVE;
					case "STBY":
						return BGMTB_STBY_APPROVE;
					}
				}
					break;
				default : return actionCode;
			}
		}
		if(interceptedMethod.equals(RETURNTRANSACTION) && null!=getTransactionTypeForProduct)
		{
			switch(getTransactionTypeForProduct) 
			{
				case LC_01: return LCSUBMIT_RETURN;
				case LC_03: return LCAMEND_RETURN;
				case LC_13: return LCMTB_RETURN;
				case EL_13:return ELMTB_RETURN;
				case EL_01:return EL_RETURN;
				case SR_13:return SRMTB_RETURN;
				case IR_13 :return IRMTB_RETURN;
				case IC_13 :return ICMTB_RETURN;
				case EC_01 : return ECSUBMIT_RETURN;
				case EC_03: return ECAMEND_RETURN;
				case EC_13 :return ECMTB_RETURN;
				case SG_01:return SGSUBMIT_RETURN;
				case LI_01 : return LISUBMIT_RETURN;
				case LI_13 : return LIMTB_RETURN;
				case SG_13 : return SGMTB_RETURN;
				case TF_01: return TFSUBMIT_RETURN;
				case TF_13: return TFUPDATE_RETURN;
				case FT_01:return FTSUBMIT_RETURN;
				case FT_14: return FT_RECURRING_SUBMIT_RETURN;
				case TD_01: return TDSUBMIT_CASH_RETURN;
				case TD_03: return TDUPDATESUBMIT_CASH_RETURN;
				case TD_13: return TDLIQUIDATESUBMIT_CASH_RETURN;
				case SI_01: return SISUBMIT_RETURN;
				case SI_03: return SIAMEND_RETURN;
				case SI_13: return SIMTB_RETURN;
				case IC_01: return ICSUBMIT_APPROVE;
				case LN_01: return LNSUBMIT_RETURN;
				case LN_03: return LNAMEND_RETURN;
				case LN_88: return LNQuickLoanRepricing_RETURN;
				case BK_01: return BKSUBMIT_RETURN;
				case LN_13: return LNPAYMENT_RETURN;
				case BK_CASH_01: return BK_CASH_SUBMIT_RETURN; 
				case SE_01: {
					if(StringUtils.isNotEmpty(subproductCode)) {
						switch (subproductCode) {
						case BusinessCodes.N047_CQBKR:
						case BusinessCodes.N047_COCQS:
						return SE_CHEQUE_SUBMIT_REJECT;	
						case BusinessCodes.N047_ULOAD:
							return SE_ULOAD_REJECT;
						case BusinessCodes.N047_SEEML:
							return SE_SEEML_SUBMIT_REJECT;
						}
					}
					return SE_SUBMIT_REJECT;
				}
				case SE_13: {
					if(subproductCode != null) {
						switch(subproductCode) {
							case BusinessCodes.N047_SEEML:
								return SE_SEEML_13_REJECT;
							case BusinessCodes.N047_ADVNO:
								return SE_ADVNO_13_REJECT;
							case BusinessCodes.N047_OTHER:
								return SE_OTHER_13_REJECT;
						}
					}
				}
					break;
				case BG_03: {
					switch (subproductCode) {
					case "DGAR":
					return BGAMEND_DGAR_RETURN;
					case "DEPU":
					return BGAMEND_DEPU_RETURN;
					case "STBY":
					return BGAMEND_STBY_RETURN;
					}
				}
				case BR_13: {
					switch (subproductCode) {
					case "DGAR":
						return BRMTB_DGAR_RETURN;
					case "DEPU":
						return BRMTB_DEPU_RETURN;
					case "STBY":
						return BRMTB_STBY_RETURN;
					}
				}
				case BG_01: {
					switch (subproductCode) {
					case "DGAR":
					return BGSUBMITDGAR_RETURN;
					case "DEPU":
					return BGSUBMITDEPU_RETURN;
					case "STBY":
					return BGSUBMITSTBY_RETURN;
					}
					}
				break;
				case BG_13: {
					switch (subproductCode) {
					case "DGAR":
						return BGMTB_DGAR_RETURN;
					case "DEPU":
						return BGMTB_DEPU_RETURN;
					case "STBY":
						return BGMTB_STBY_RETURN;
					}
				}
					break;
			default :return actionCode;
			}
		}
		
		}
		return actionCode;
	}

}
