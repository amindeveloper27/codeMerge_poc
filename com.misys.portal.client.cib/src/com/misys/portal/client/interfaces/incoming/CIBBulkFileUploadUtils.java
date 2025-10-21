package com.misys.portal.client.interfaces.incoming;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterDataSet;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tools.XMLUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.misys.portal.interfaces.incoming.BulkFileUploadUtils;

public class CIBBulkFileUploadUtils extends BulkFileUploadUtils {

	private static final Logger LOG = LoggerFactory.getLogger(BulkFileUploadUtils.class);

	private static final String FLEXI = "FLEXI";

//	public static String getMapperListAsXml(RunData runData, GTPCompany bank) throws GTPException {
//		LOG.info("generating bulk subprodctcode list");
//		GTPAccessControlList internalACL = ((GTPRunData) runData).getUserAcl();
//		GTPUser user = (GTPUser) runData.getUser();
//		String language = user.getLanguage();
//		Map<String, Map> bkTypes = new HashMap();
//		// entity map
//		Map<String, List<String>> entityMap = new HashMap();
//		// prepare list of each bulk type to maintain list of permitted entities
//		List paymentPermittedEntityList = new ArrayList();
//		List execuPayrollPermittedEntityList = new ArrayList();
//		List emplPayrollPermittedEntityList = new ArrayList();
//		List collectonPermittedEntityList = new ArrayList();
//		List cashierorderPermittedEntityList = new ArrayList();
//		List demanddraftPermittedEntityList = new ArrayList();
//
//		BulkUploadFileFormatService bulkuploadService = null;
//		bulkuploadService = (BulkUploadFileFormatService) TurbineServices.getInstance()
//				.getService(BulkUploadFileFormatService.SERVICE_NAME);
//		String format = bulkuploadService.getServiceFormat();
//		String uploadFormat = runData.getParameters().getString("uploadFormat");
//		if (uploadFormat != null) {
//			format = uploadFormat;
//		}
//		ParameterKey pKeyReport = new ParameterKey();
//		pKeyReport.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
//		pKeyReport.setParm_id(Parameters.BULK_FILE_UPLOAD_TYPE);
//		pKeyReport.addKey(ParameterKey.PARAMETER_KEY_1, bank.getAbbv_name());
//
//		if (format.equals(FLEXI)) {
//			pKeyReport.addKey(ParameterKey.PARAMETER_KEY_2, "*");
//		}
//		pKeyReport.setCompany_id(ParameterKey.KEY_WILDCARD);
//
//		for (Iterator iteReports = ParameterData.retrieveAllParameterSet(pKeyReport).iterator(); iteReports
//				.hasNext();) {
//			ParameterData reportParamData = (ParameterData) iteReports.next();
//			// paymt/payroll
//			String bkType = reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_3).trim();
//			String payRollType = (String) reportParamData.getData().get(ParameterData.PARAMETER_DATA_12);
//			String subCode = reportParamData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2).trim();
//			String subCodeDesc = (String) reportParamData.getData().get(ParameterData.PARAMETER_DATA_1);
//			String uniqueKey = reportParamData.getData(ParameterData.PARAMETER_DATA_20);
//			String langdata1 = Localization.getDecode(language, "P119", uniqueKey);
//			if (!langdata1.equals(uniqueKey) && !langdata1.isEmpty()) {
//				subCodeDesc = langdata1;
//			}
//			if (format.equals("STANDARD")) {
//				if (subCode.equals("*")) {
//					continue;
//				}
//			}
//			if (LOG.isDebugEnabled()) {
//				LOG.debug("bk type: " + bkType + " payRollType:" + payRollType + " subCode: " + subCode
//						+ " subCodeDesc: " + subCodeDesc);
//			}
//			List<String> paramdataList = new ArrayList<String>(14);
//			// 0
//			paramdataList.add(subCode);
//			// 1
//			paramdataList.add(subCodeDesc);
//			// 2
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_2));
//			// 3
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_3));
//			// 4
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_5));
//			// 5
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_6));
//			// 6
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_7));
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_8));
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_11));
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_14));
//			paramdataList.add(reportParamData.getData(ParameterData.PARAMETER_DATA_12));
//			paramdataList.add((String) reportParamData.getKeys().get(ParameterKey.PARAMETER_KEY_3));
//			paramdataList.add((String) reportParamData.getKeys().get(ParameterKey.PARAMETER_KEY_4));
//			// get the list entities user assigned to and entity has access for the sub
//			// product, build
//			// the xml on the entity
//			List<Entity> userEntities = user.getEntities(BusinessCodes.N001_BK, subCode);
//			if (userEntities.size() > 0) {
//				for (Entity entity : userEntities) {
//					String entityAbbvName = entity.getAbbv_name().getStringValue();
//
//					buildMapperListForEntity(internalACL, user, bkTypes, paymentPermittedEntityList,
//							execuPayrollPermittedEntityList, emplPayrollPermittedEntityList,
//							collectonPermittedEntityList, cashierorderPermittedEntityList,
//							demanddraftPermittedEntityList, bkType, payRollType, subCode, subCodeDesc, paramdataList,
//							entityAbbvName, bank, payrollTypes, runData);
//				}
//			} else {
//				String entityAbbvName = TechnicalResourceProvider.WILDCARD;
//
//				buildMapperListForEntity(internalACL, user, bkTypes, paymentPermittedEntityList,
//						execuPayrollPermittedEntityList, emplPayrollPermittedEntityList, collectonPermittedEntityList,
//						cashierorderPermittedEntityList, demanddraftPermittedEntityList, bkType, payRollType, subCode,
//						subCodeDesc, paramdataList, entityAbbvName, bank, payrollTypes, runData);
//
//			}
//		}
//		// create a map entity list for each of the bulk types having entity permission
//		entityMap.put(BusinessCodes.N089_PAYMENT, paymentPermittedEntityList);
//		entityMap.put(BusinessCodes.N090_EXECUTIVE, execuPayrollPermittedEntityList);
//		entityMap.put(BusinessCodes.N090_EMPLOYEE, emplPayrollPermittedEntityList);
//		entityMap.put(BusinessCodes.N089_COLLECTION, collectonPermittedEntityList);
//		entityMap.put(ClientConstants.N089_CASHIER_ORDER, collectonPermittedEntityList);
//		entityMap.put(ClientConstants.N089_DEMAND_DRAFT, collectonPermittedEntityList);
//		String bulkXml = buildBulkXML(language, runData, bkTypes, entityMap, bank);
//		LOG.info("completed generating bulk subprodctcode list");
//		LOG.debug(" generated xml :" + bulkXml);
//		return bulkXml;
//	}
//
//	private static String buildBulkXML(String language, RunData runData, Map<String, Map> bkTypes,
//			Map<String, List<String>> entityMap, GTPCompany bank) {
//		// form the xml
//		StringBuilder bulkXml = new StringBuilder();
//		bulkXml.append("<product>");
//		bulkXml.append("<product_code>");
//		bulkXml.append(BusinessCodes.N001_BK);
//		bulkXml.append("</product_code>");
//		bulkXml.append("<configured_customer_bank>");
//		bulkXml.append(bank.getAbbv_name());
//		bulkXml.append("</configured_customer_bank>");
//		for (String bkType : bkTypes.keySet()) {
//			bkType = bkType.trim();
//			if (!bkType.equalsIgnoreCase(BusinessCodes.N089_PAYROLL)) {
//				List<String> permittedEntityList = entityMap.get(bkType);
//				if (permittedEntityList != null) {
//					for (String entity : permittedEntityList) {
//						bulkXml.append("<bktype>");
//						bulkXml.append("<code>");
//						bulkXml.append(bkType);
//						bulkXml.append("</code>");
//						bulkXml.append("<entity>");
//						bulkXml.append(SecurityUtils.encodeXML(entity));
//						bulkXml.append("</entity>");
//						bulkXml.append("<description>");
//						bulkXml.append(Localization.getDecode(language, "N089", bkType));
//						bulkXml.append("</description>");
//						Map<String, List<String>> ftTypes = bkTypes.get(bkType);
//						bulkXml.append(builDBKTypesXML(ftTypes, language));
//						bulkXml.append("</bktype>");
//					}
//				}
//			} else if (BusinessCodes.N089_PAYROLL.equals(bkType)) {
//				bulkXml.append("<bktype>");
//				bulkXml.append("<code>");
//				bulkXml.append(bkType);
//				bulkXml.append("</code>");
//				bulkXml.append("<description>");
//				bulkXml.append(Localization.getDecode(language, "N089", bkType));
//				bulkXml.append("</description>");
//				Map<String, Map<String, List<String>>> payRollTypes = bkTypes.get(bkType);
//				StringBuilder payrollXML = buildPayrollTypesXML(language, runData, payRollTypes, entityMap);
//				bulkXml.append(payrollXML);
//				bulkXml.append("</bktype>");
//			}
//		}
//		bulkXml.append("</product>");
//		return bulkXml.toString();
//	}
//
//	private static void buildMapperListForEntity(GTPAccessControlList internalACL, GTPUser user,
//			Map<String, Map> bkTypes, List paymentPermittedEntityList, List execuPayrollPermittedEntityList,
//			List emplPayrollPermittedEntityList, List CashierOrderPermittedEntityList,
//			List DemandDraftPermittedEntityList, List collectonPermittedEntityList, String bkType, String payRollType,
//			String subCode, String subCodeDesc, List<String> subCodeList, String entityAbbvName, GTPCompany bank) {
//
//		if (!paymentPermittedEntityList.contains(entityAbbvName) && bkType.equals(BusinessCodes.N089_PAYMENT)) {
//			paymentPermittedEntityList.add(entityAbbvName);
//		} else if (!execuPayrollPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(BusinessCodes.N089_PAYROLL) && payRollType.equals(BusinessCodes.N090_EXECUTIVE)) {
//
//			execuPayrollPermittedEntityList.add(entityAbbvName);
//		} else if (!emplPayrollPermittedEntityList.contains(entityAbbvName) && bkType.equals(BusinessCodes.N089_PAYROLL)
//				&& payRollType.equals(BusinessCodes.N090_EMPLOYEE)) {
//
//			emplPayrollPermittedEntityList.add(entityAbbvName);
//		} else if (!collectonPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(BusinessCodes.N089_COLLECTION)) {
//			collectonPermittedEntityList.add(entityAbbvName);
//		} else if (!CashierOrderPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(ClientConstants.N089_CASHIER_ORDER)) {
//			CashierOrderPermittedEntityList.add(entityAbbvName);
//		} else if (!DemandDraftPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(ClientConstants.N089_DEMAND_DRAFT)) {
//			DemandDraftPermittedEntityList.add(entityAbbvName);
//		}
//
//		if (GTPSecurityCheck.hasProductPermission(internalACL, user.getCompanyType(), BusinessCodes.N001_BK, subCode,
//				user.getEntities())
//				&& GTPSecurityCheck.hasCompanyProductPermission(bank, BusinessCodes.N001_BK, subCode)) {
//			if (LOG.isDebugEnabled()) {
//				LOG.debug("bk type: " + bkType + " payRollType:" + payRollType + " subCode: " + subCode
//						+ " subCodeDesc: " + subCodeDesc);
//			}
//			// add the record to the map;
//			if (BusinessCodes.N089_PAYROLL.equals(bkType)) {
//				Map<String, Map<String, List<String>>> payrollTypes = null;
//				if (bkTypes.containsKey(bkType)) {
//					// bktype already existing
//					payrollTypes = bkTypes.get(bkType);
//
//				} else {
//
//					payrollTypes = new HashMap<String, Map<String, List<String>>>();
//					bkTypes.put(bkType, payrollTypes);// map of payroll types or ft_sub_code;
//				}
//
//				Map<String, List<String>> ftTypes = null;
//				if (payrollTypes.containsKey(payRollType)) {
//					ftTypes = payrollTypes.get(payRollType);
//
//				} else {
//					ftTypes = new HashMap<String, List<String>>();
//					payrollTypes.put(payRollType, ftTypes);
//
//				}
//
//				ftTypes.put(subCode, subCodeList);
//
//			} else {
//				Map<String, List<String>> ftTypes = null;
//				if (bkTypes.containsKey(bkType)) {
//					ftTypes = bkTypes.get(bkType);
//
//				} else {
//					ftTypes = new HashMap<String, List<String>>();
//					bkTypes.put(bkType, ftTypes);
//				}
//
//				ftTypes.put(subCode, subCodeList);
//
//			}
//		} else {
//
//			if (LOG.isDebugEnabled()) {
//				LOG.debug("No permission for the subcode for the user. skipping the subcode");
//			}
//
//		}
//	}
//
//	private static StringBuilder buildPayrollTypesXML(String language, RunData runData,
//			Map<String, Map<String, List<String>>> payRollTypes, Map<String, List<String>> entityMap) {
//		final GTPAccessControlList userACL = ((GTPRunData) runData).getUserAcl();
//		final List<Entity> userEntities = ((GTPUser) runData.getUser()).getEntities();
//		Map<String, Entity> entMap = new HashMap<String, Entity>();
//		for (Iterator<Entity> itr = userEntities.iterator(); itr.hasNext();) {
//			Entity temp = itr.next();
//			entMap.put(temp.getAbbv_name().getValue(), temp);
//		}
//		StringBuilder payrollXML = new StringBuilder();
//		for (String payRollType : payRollTypes.keySet()) {
//			List<String> permittedEntityList = entityMap.get(payRollType);
//			if (permittedEntityList != null) {
//				for (String entity : permittedEntityList) {
//					payRollType = payRollType.trim();
//					payrollXML.append("<payroll_type>");
//					payrollXML.append("<code>");
//					payrollXML.append(payRollType);
//					payrollXML.append("</code>");
//					payrollXML.append("<entity>");
//					payrollXML.append(SecurityUtils.encodeXML(entity));
//					payrollXML.append("</entity>");
//					payrollXML.append("<description>");
//					payrollXML.append(Localization.getDecode(language, "N090", payRollType));
//					payrollXML.append("</description>");
//					// getting amount access and txn list access for payroll type
//					final String amtAccessPermission = PermissionsResourceProvider.BK_PAYRL_AMOUNT_ACCESS + '_'
//							+ payRollType;
//					final String itemAccessPermission = PermissionsResourceProvider.BK_PAYRL_TXNLIST_ACCESS + '_'
//							+ payRollType;
//					boolean hasAmountAccessPermission = false;
//					boolean hasItemAccessPermission = false;
//					List entityList = new ArrayList();
//					Entity temp = entMap.get(entity);
//					if (temp != null) {
//						entityList.add(temp);
//						hasAmountAccessPermission = GTPSecurityCheck.hasPermission(userACL,
//								amtAccessPermission.toLowerCase(), entityList);
//						hasItemAccessPermission = GTPSecurityCheck.hasPermission(userACL,
//								itemAccessPermission.toLowerCase(), entityList);
//					} else {
//						hasAmountAccessPermission = GTPSecurityCheck.hasPermission(runData,
//								amtAccessPermission.toLowerCase());
//						hasItemAccessPermission = GTPSecurityCheck.hasPermission(runData,
//								itemAccessPermission.toLowerCase());
//					}
//					payrollXML.append("<amount_access>");
//					payrollXML.append(Boolean.toString(hasAmountAccessPermission));
//					payrollXML.append("</amount_access>");
//					payrollXML.append("<item_access>");
//					payrollXML.append(Boolean.toString(hasItemAccessPermission));
//					payrollXML.append("</item_access>");
//					Map<String, List<String>> ftTypes = payRollTypes.get(payRollType);
//					payrollXML.append(builDBKTypesXML(ftTypes, language));
//					payrollXML.append("</payroll_type>");
//				}
//			}
//		}
//		return payrollXML;
//	}
//
//	private static String builDBKTypesXML(Map<String, List<String>> bkTypes, String language) {
//		StringBuilder bkTypesXML = new StringBuilder();
//		for (String bkType : bkTypes.keySet()) {
//			bkType = bkType.trim();
//			bkTypesXML.append("<bk_sub_product_code>");
//			List<String> values = bkTypes.get(bkType);
//			bkTypesXML.append("<file_type>");
//			bkTypesXML.append(values.get(1).trim());
//			bkTypesXML.append("</file_type>");
//			bkTypesXML.append("<file_type_description>");
//			bkTypesXML.append(values.get(1).trim());
//			bkTypesXML.append("</file_type_description>");
//			bkTypesXML.append("<file_type_permission>");
//			bkTypesXML.append(values.get(2).trim());
//			bkTypesXML.append("</file_type_permission>");
//			bkTypesXML.append("<format_name>");
//			bkTypesXML.append(values.get(3).trim());
//			bkTypesXML.append("</format_name>");
//			bkTypesXML.append("<format_type>");
//			bkTypesXML.append(values.get(4).trim());
//			bkTypesXML.append("</format_type>");
//			bkTypesXML.append("<account_flag>");
//			bkTypesXML.append(values.get(5).trim());
//			bkTypesXML.append("</account_flag>");
//			bkTypesXML.append("<value_date_flag>");
//			bkTypesXML.append(values.get(6).trim());
//			bkTypesXML.append("</value_date_flag>");
//			bkTypesXML.append("<amendable>");
//			bkTypesXML.append(values.get(7).trim());
//			bkTypesXML.append("</amendable>");
//			bkTypesXML.append("<file_encrypted>");
//			bkTypesXML.append(values.get(8).trim());
//			bkTypesXML.append("</file_encrypted>");
//			bkTypesXML.append("<override_duplicate_reference>");
//			bkTypesXML.append(values.get(9).trim());
//			bkTypesXML.append("</override_duplicate_reference>");
//			bkTypesXML.append("<payroll_type>");
//			bkTypesXML.append(values.get(10).trim());
//			bkTypesXML.append("</payroll_type>");
//			bkTypesXML.append("<product_group>");
//			bkTypesXML.append(values.get(11).trim());
//			bkTypesXML.append("</product_group>");
//			bkTypesXML.append("<product_type>");
//			bkTypesXML.append(values.get(0).trim());
//			bkTypesXML.append("</product_type>");
//			bkTypesXML.append("<map_code>");
//			bkTypesXML.append(values.get(12).trim());
//			bkTypesXML.append("</map_code>");
//			bkTypesXML.append("</bk_sub_product_code>");
//		}
//		return bkTypesXML.toString();
//	}

}
