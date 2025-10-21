package com.misys.portal.client.product.bk.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.MissingResourceException;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.util.RunData;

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
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.bk.common.TemplateBulkFile;
import com.misys.portal.product.bk.services.BulkMapperService;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.services.rundata.GTPRunData;

public class CIBParameterBulkMapper extends TurbineBaseService 
{
	private static final Log LOG = LogFactory.getLog(CIBParameterBulkMapper.class);

	private static final String INTIATION_TYPE = "bulk_intiation_type";

//	public List<String> getAllSubproductCodes() throws GTPException
//	{
//
//		List subCodeList = new ArrayList<String>(75);
//		ParameterKey keys = new ParameterKey();
//		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
//		keys.setParm_id(Parameters.BULK_MAPPER);
//		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
//
//		ParameterDataSet dataSet = new ParameterDataSet(keys);
//
//		Iterator iterator = dataSet.iterator();
//		while (iterator.hasNext())
//		{
//			ParameterData data = (ParameterData) iterator.next();
//			String subCode = (String) data.getData().get(ParameterData.PARAMETER_DATA_1);
//			subCode = subCode.trim();
//			if (!subCodeList.contains(subCode))
//			{
//				subCodeList.add(subCode);
//			}
//		}
//
//		return subCodeList;
//
//	}
//
//	public String getMapperListAsXml(RunData runData, GTPCompany bank, boolean bManual)
//			throws GTPException
//	{
//		LOG.info("generating bulk subproductcode list");
//		GTPAccessControlList internalACL = ((GTPRunData) runData).getUserAcl();
//		GTPUser user = (GTPUser) runData.getUser();
//		String language = user.getLanguage();
//		ParameterKey keys = new ParameterKey();
//		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
//		keys.setParm_id(Parameters.BULK_MAPPER);
//		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
//		keys.addKey(ParameterKey.PARAMETER_KEY_1, bank.getAbbv_name());
//		keys.addKey(ParameterKey.PARAMETER_KEY_2, bManual ? "M" : "U");
//
//		//Change By Qamar
//		GTPCompany company = GTPSecurity.getCompany(user.getCompany_abbv_name());
//		//End Change By Qamar
//		LOG.debug("retrieiving list of bulk subproduct code");
//		ParameterDataSet dataSet = new ParameterDataSet(keys);
//
//		Iterator iterator = dataSet.iterator();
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
//		while (iterator.hasNext())
//		{
//			ParameterData bulkMapperRecord = (ParameterData) iterator.next();
//			String bkType = bulkMapperRecord.getKeys().getKey(ParameterKey.PARAMETER_KEY_3).trim();
//			String payRollType = bulkMapperRecord.getKeys().getKey(ParameterKey.PARAMETER_KEY_4).trim();
//			String ftType = bulkMapperRecord.getKeys().getKey(ParameterKey.PARAMETER_KEY_5).trim();
//
//			/* todo -- need to validate the bktype, payrollType and ft type
//			 *
//			 *
//			 */
//
//			String subCode = (String) bulkMapperRecord.getData().get(ParameterData.PARAMETER_DATA_1);
//			String subCodeDesc = (String) bulkMapperRecord.getData().get(ParameterData.PARAMETER_DATA_2);
//
//			if (LOG.isDebugEnabled())
//			{
//				LOG.debug("bk type: "
//						+ bkType
//							+ " payRollType:"
//							+ payRollType
//							+ " ftType:"
//							+ ftType
//							+ " subCode: "
//							+ subCode
//							+ " subCodeDesc: "
//							+ subCodeDesc);
//			}
//
//			List<String> subCodeList = new ArrayList<String>(2);
//			subCodeList.add(subCode);
//			subCodeList.add(subCodeDesc);
//			// get the list entities user assigned to and entity has access
//			// for the sub product, build the xml on the entity
//			List<Entity> userEntities = user.getEntities(BusinessCodes.N001_BK, subCode);
//			if (!userEntities.isEmpty())
//			{
//				for (Entity entity : userEntities)
//				{
//					String entityAbbvName = entity.getAbbv_name().getStringValue();
//
//					buildMapperListForEntity(
//							internalACL,
//								user,
//								bkTypes,
//								paymentPermittedEntityList,
//								execuPayrollPermittedEntityList,
//								emplPayrollPermittedEntityList,
//								collectonPermittedEntityList,
//								cashierorderPermittedEntityList,
//								demanddraftPermittedEntityList,
//								bkType,
//								payRollType,
//								ftType,
//								subCode,
//								subCodeDesc,
//								subCodeList,
//								entityAbbvName,
//								//bank);
//								company);
//				}
//			}
//			else
//			{
//				String entityAbbvName = TechnicalResourceProvider.WILDCARD;
//
//				buildMapperListForEntity(
//						internalACL,
//							user,
//							bkTypes,
//							paymentPermittedEntityList,
//							execuPayrollPermittedEntityList,
//							emplPayrollPermittedEntityList,
//							collectonPermittedEntityList,
//							cashierorderPermittedEntityList,
//							demanddraftPermittedEntityList,
//							bkType,
//							payRollType,
//							ftType,
//							subCode,
//							subCodeDesc,
//							subCodeList,
//							entityAbbvName,
//							//bank);
//							company);
//
//			}
//		}
//		// create a map entity list for each of the bulk types having entity permission
//		entityMap.put(BusinessCodes.N089_PAYMENT, paymentPermittedEntityList);
//		entityMap.put(BusinessCodes.N090_EXECUTIVE, execuPayrollPermittedEntityList);
//		entityMap.put(BusinessCodes.N090_EMPLOYEE, emplPayrollPermittedEntityList);
//		entityMap.put(BusinessCodes.N089_COLLECTION, collectonPermittedEntityList);
//		entityMap.put(ClientConstants.N089_CASHIER_ORDER, cashierorderPermittedEntityList);
//		entityMap.put(ClientConstants.N089_DEMAND_DRAFT, demanddraftPermittedEntityList);
//		String bulkXml = buildBulkXML(language, runData, bkTypes, entityMap, bank);
//		LOG.info("completed generating bulk subproductcode list");
//		LOG.debug(" generated xml :" + bulkXml);
//		return bulkXml;
//	}
//
//	/*
//	 *  This method will read the parameter P340 and identify the subproduct code for bulk
//	 * (non-Javadoc)
//	 * @see com.misys.portal.product.bk.services.BulkMapperService#getSubProductCode(com.misys.portal.product.bk.common.BulkFile)
//	 */
//	public String getSubProductCode(BulkFile file) throws GTPException
//	{
//
//		String issuingBank = file.getIssuing_Bank().getAbbv_name().getValue();
//
//		file.getBulk().getSub_product_code().getValue();
//		// String manualOrUpload = file.getBulk().getChild_product_code().getValue(); // needs to pass as
//
//		String bulkType = file.getBulk().getBk_type().getValue();
//		String manualOrUpload = file.getBulk().getObjectData().getField(INTIATION_TYPE) == null ? "M"
//				: file.getBulk().getObjectData().getField(INTIATION_TYPE).getStringValue();
//
//		String payRollType = null;
//		if (BusinessCodes.N089_PAYROLL.equals(bulkType))
//		{
//			payRollType = file.getBulk().getObjectData().getField("payroll_type").getStringValue();
//		}
//		else
//		{
//			payRollType = ParameterData.DATA_NOT_SET;
//		}
//		String ftType = file.getBulk().getChild_sub_product_code().getValue();
//
//		ParameterKey keys = new ParameterKey();
//		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
//		keys.setParm_id(Parameters.BULK_MAPPER);
//		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
//		keys.addKey(ParameterKey.PARAMETER_KEY_1, issuingBank);
//		keys.addKey(ParameterKey.PARAMETER_KEY_2, manualOrUpload);
//		keys.addKey(ParameterKey.PARAMETER_KEY_3, bulkType);
//		keys.addKey(
//				ParameterKey.PARAMETER_KEY_4,
//					StringUtils.isEmpty(payRollType) ? ParameterData.DATA_NOT_SET : payRollType);
//		keys.addKey(ParameterKey.PARAMETER_KEY_5, ftType);
//
//		ParameterData data = new ParameterData(keys);
//
//		String subProductCode = null;
//		if (data.exactMatch)
//		{
//			subProductCode = data.getData(ParameterData.PARAMETER_DATA_1).trim();
//		}
//		else
//		{
//			// error scenario
//			//
//			LOG.error("error in retreiving subproduct code : keys ");
//
//		}
//		return subProductCode;
//	}
//
//	/*
//	 *  This method will read the parameter P340 and identify the subproduct code for bulk
//	 * (non-Javadoc)
//	 * @see com.misys.portal.product.bk.services.BulkMapperService#getSubProductCode(com.misys.portal.product.bk.common.BulkFile)
//	 */
//	public String getSubProductCode(TemplateBulkFile file) throws GTPException
//	{
//
//		String issuingBank = file.getIssuing_Bank().getAbbv_name().getValue();
//
//		file.getBulk().getSub_product_code().getValue();
//		// String manualOrUpload = file.getBulk().getChild_product_code().getValue(); // needs to pass as
//
//		String bulkType = file.getBulk().getBk_type().getValue();
//		String manualOrUpload = file.getBulk().getObjectData().getField(INTIATION_TYPE) == null ? "M"
//				: file.getBulk().getObjectData().getField(INTIATION_TYPE).getStringValue();
//
//		String payRollType = null;
//		if (BusinessCodes.N089_PAYROLL.equals(bulkType))
//		{
//			payRollType = file.getBulk().getObjectData().getField("payroll_type").getStringValue();
//		}
//		else
//		{
//			payRollType = ParameterData.DATA_NOT_SET;
//		}
//		String ftType = file.getBulk().getChild_sub_product_code().getValue();
//
//		ParameterKey keys = new ParameterKey();
//		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
//		keys.setParm_id(Parameters.BULK_MAPPER);
//		keys.setCompany_id(ParameterKey.KEY_WILDCARD);
//		keys.addKey(ParameterKey.PARAMETER_KEY_1, issuingBank);
//		keys.addKey(ParameterKey.PARAMETER_KEY_2, manualOrUpload);
//		keys.addKey(ParameterKey.PARAMETER_KEY_3, bulkType);
//		keys.addKey(
//				ParameterKey.PARAMETER_KEY_4,
//					StringUtils.isEmpty(payRollType) ? ParameterData.DATA_NOT_SET : payRollType);
//		keys.addKey(ParameterKey.PARAMETER_KEY_5, ftType);
//
//		ParameterData data = new ParameterData(keys);
//
//		String subProductCode = null;
//		if (data.exactMatch)
//		{
//			subProductCode = data.getData(ParameterData.PARAMETER_DATA_1).trim();
//		}
//		else
//		{
//			// error scenario
//			//
//			LOG.error("error in retreiving subproduct code : keys ");
//
//		}
//		return subProductCode;
//	}
//
//	private String buildBulkXML(String language, RunData runData, Map<String, Map> bkTypes,
//			Map<String, List<String>> entityMap, GTPCompany bank)
//	{
//		// form the xml
//		StringBuilder bulkXml = new StringBuilder();
//		bulkXml.append("<product>");
//		bulkXml.append("<product_code>");
//		bulkXml.append(BusinessCodes.N001_BK);
//		bulkXml.append("</product_code>");
//		bulkXml.append("<configured_customer_bank>");
//		bulkXml.append(bank.getAbbv_name());
//		bulkXml.append("</configured_customer_bank>");
//
//		for (String bkType : bkTypes.keySet())
//		{
//			bkType = bkType.trim();
//			if (!bkType.equalsIgnoreCase(BusinessCodes.N089_PAYROLL))
//			{
//				List<String> permittedEntityList = entityMap.get(bkType);
//				for (String entity : permittedEntityList)
//				{
//					bulkXml.append("<bktype>");
//					bulkXml.append("<code>");
//					bulkXml.append(bkType);
//					bulkXml.append("</code>");
//					bulkXml.append("<entity>");
//					bulkXml.append(entity);
//					bulkXml.append("</entity>");
//					bulkXml.append("<description>");
//					bulkXml.append(Localization.getDecode(language, "N089", bkType));
//					bulkXml.append("</description>");
//
//					Map<String, List<String>> ftTypes = bkTypes.get(bkType);
//					bulkXml.append(buildFtTypesXML(ftTypes, language));
//
//					bulkXml.append("</bktype>");
//				}
//			}
//			else if (BusinessCodes.N089_PAYROLL.equals(bkType))
//			{
//				bulkXml.append("<bktype>");
//				bulkXml.append("<code>");
//				bulkXml.append(bkType);
//				bulkXml.append("</code>");
//				bulkXml.append("<description>");
//				bulkXml.append(Localization.getDecode(language, "N089", bkType));
//				bulkXml.append("</description>");
//				Map<String, Map<String, List<String>>> payRollTypes = bkTypes.get(bkType);
//				StringBuilder payrollXML = buildPayrollTypesXML(
//						language,
//							runData,
//							payRollTypes,
//							entityMap);
//				bulkXml.append(payrollXML);
//				bulkXml.append("</bktype>");
//			}
//		}
//
//		bulkXml.append("</product>");
//		return bulkXml.toString();
//	}
//
//	private String buildFtTypesXML(Map<String, List<String>> ftTypes, String language)
//	{
//		StringBuilder ftTypesXML = new StringBuilder();
//		for (String ftType : ftTypes.keySet())
//		{
//			ftType = ftType.trim();
//			ftTypesXML.append("<ft_sub_product_code>");
//			ftTypesXML.append("<code>");
//			ftTypesXML.append(ftType);
//			ftTypesXML.append("</code>");
//			ftTypesXML.append("<description>");
//			// to be flexiable enough to differentiate between single transaction and bulk
//			// append BK to ft type (sub product of ft) to get independent bulk ft type localization
//			// but still technically FT sub products would remain same
//			ftTypesXML.append(Localization.getDecode(language, "N047", ftType
//					+ "_"
//						+ BusinessCodes.N001_BK));
//			ftTypesXML.append("</description>");
//			List<String> values = ftTypes.get(ftType);
//			ftTypesXML.append("<sub_product_code>");
//			ftTypesXML.append(values.get(0).trim());
//			ftTypesXML.append("</sub_product_code>");
//			ftTypesXML.append("<sub_product_code_description>");
//			String subProdcutDescription;
//			try
//			{
//				subProdcutDescription = Localization.getString(language, "N047"
//						+ "_"
//							+ values.get(0).trim());
//			}
//			catch (MissingResourceException mre)
//			{
//				LOG.error(mre.getMessage(), mre);
//				subProdcutDescription = values.get(1);
//			}
//			ftTypesXML.append(subProdcutDescription);
//			ftTypesXML.append("</sub_product_code_description>");
//			ftTypesXML.append("</ft_sub_product_code>");
//		}
//		return ftTypesXML.toString();
//	}
//
//	private void buildMapperListForEntity(GTPAccessControlList internalACL, GTPUser user,
//			Map<String, Map> bkTypes, List paymentPermittedEntityList,
//			List execuPayrollPermittedEntityList, List emplPayrollPermittedEntityList,
//			List collectonPermittedEntityList, 	List cashierOrderPermittedEntityList, 
//			List demandDraftPermittedEntityList, String bkType, String payRollType, String ftType,
//			String subCode, String subCodeDesc, List<String> subCodeList,String  entityAbbvName, GTPCompany bank)
//	{
//
//		if (!paymentPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(BusinessCodes.N089_PAYMENT))
//		{
//			paymentPermittedEntityList.add(entityAbbvName);
//		}
//		else if (!execuPayrollPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(BusinessCodes.N089_PAYROLL)
//					&& payRollType.equals(BusinessCodes.N090_EXECUTIVE))
//		{
//
//			execuPayrollPermittedEntityList.add(entityAbbvName);
//		}
//		else if (!emplPayrollPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(BusinessCodes.N089_PAYROLL)
//					&& payRollType.equals(BusinessCodes.N090_EMPLOYEE))
//		{
//
//			emplPayrollPermittedEntityList.add(entityAbbvName);
//		}
//		else if (!collectonPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(BusinessCodes.N089_COLLECTION))
//		{
//			collectonPermittedEntityList.add(entityAbbvName);
//		}
//		else if (!cashierOrderPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(ClientConstants.N089_CASHIER_ORDER))
//		{
//			cashierOrderPermittedEntityList.add(entityAbbvName);
//		}
//		else if (!demandDraftPermittedEntityList.contains(entityAbbvName)
//				&& bkType.equals(ClientConstants.N089_DEMAND_DRAFT))
//		{
//			demandDraftPermittedEntityList.add(entityAbbvName);
//		}
//
//		if (GTPSecurityCheck.hasProductPermission(
//				internalACL,
//					user.getCompanyType(),
//					BusinessCodes.N001_BK,
//					subCode,
//					user.getEntities())
//				&& GTPSecurityCheck.hasCompanyProductPermission(bank, BusinessCodes.N001_BK, subCode))
//		{
//			if (LOG.isDebugEnabled())
//			{
//				LOG.debug("bk type: "
//						+ bkType
//							+ " payRollType:"
//							+ payRollType
//							+ " ftType:"
//							+ ftType
//							+ " subCode: "
//							+ subCode
//							+ " subCodeDesc: "
//							+ subCodeDesc);
//			}
//			// add the record to the map;
//			if (BusinessCodes.N089_PAYROLL.equals(bkType))
//			{
//				Map<String, Map<String, List<String>>> payrollTypes = null;
//				if (bkTypes.containsKey(bkType))
//				{
//					// bktype already existing
//					payrollTypes = bkTypes.get(bkType);
//
//				}
//				else
//				{
//
//					payrollTypes = new HashMap<String, Map<String, List<String>>>();
//					bkTypes.put(bkType, payrollTypes);// map of payroll types or ft_sub_code;
//				}
//
//				Map<String, List<String>> ftTypes = null;
//				if (payrollTypes.containsKey(payRollType))
//				{
//					ftTypes = payrollTypes.get(payRollType);
//
//				}
//				else
//				{
//					ftTypes = new HashMap<String, List<String>>();
//					payrollTypes.put(payRollType, ftTypes);
//
//				}
//				/*if (ftTypes.containsKey(ftType))
//				{
//					// error scenario. ftType repeated
//					throw new GTPException("Duplicate FT types for same payroll type");
//				}*/
//				ftTypes.put(ftType, subCodeList);
//
//			}
//			else
//			{
//				Map<String, List<String>> ftTypes = null;
//				if (bkTypes.containsKey(bkType))
//				{
//					ftTypes = bkTypes.get(bkType);
//
//				}
//				else
//				{
//					ftTypes = new HashMap<String, List<String>>();
//					bkTypes.put(bkType, ftTypes);
//				}
//				/*if (ftTypes.containsKey(ftType))
//				{
//					// error scenario. ftType repeated
//					throw new GTPException("Duplicate FT types for same payroll type");
//				}*/
//				ftTypes.put(ftType, subCodeList);
//
//			}
//		}
//		else
//		{
//
//			if (LOG.isDebugEnabled())
//			{
//				LOG.debug("No permission for the subcode for the user. skipping the subcode");
//			}
//
//		}
//	}
//
//	private StringBuilder buildPayrollTypesXML(String language, RunData runData,
//			Map<String, Map<String, List<String>>> payRollTypes, Map<String, List<String>> entityMap)
//	{
//		final GTPAccessControlList userACL = ((GTPRunData) runData).getUserAcl();
//		final List<Entity> userEntities = ((GTPUser) runData.getUser()).getEntities();
//		Map<String, Entity> entMap = new HashMap<String, Entity>();
//		for (Iterator<Entity> itr = userEntities.iterator(); itr.hasNext();)
//		{
//			Entity temp = itr.next();
//			entMap.put(temp.getAbbv_name().getValue(), temp);
//		}
//
//		StringBuilder payrollXML = new StringBuilder();
//		for (String payRollType : payRollTypes.keySet())
//		{
//			List<String> permittedEntityList = entityMap.get(payRollType);
//
//			for (String entity : permittedEntityList)
//			{
//				payRollType = payRollType.trim();
//				payrollXML.append("<payroll_type>");
//				payrollXML.append("<code>");
//				payrollXML.append(payRollType);
//				payrollXML.append("</code>");
//				payrollXML.append("<entity>");
//				payrollXML.append(entity);
//				payrollXML.append("</entity>");
//				payrollXML.append("<description>");
//				payrollXML.append(Localization.getDecode(language, "N090", payRollType));
//				payrollXML.append("</description>");
//				// getting amount access and txn list access for payroll type
//
//				final String amtAccessPermission = PermissionsResourceProvider.BK_PAYRL_AMOUNT_ACCESS
//						+ '_'
//							+ payRollType;
//
//				final String itemAccessPermission = PermissionsResourceProvider.BK_PAYRL_TXNLIST_ACCESS
//						+ '_'
//							+ payRollType;
//
//				boolean hasAmountAccessPermission = false;
//				boolean hasItemAccessPermission = false;
//
//				List entityList = new ArrayList();
//				Entity temp = entMap.get(entity);
//				if (temp != null)
//				{
//					entityList.add(temp);
//					hasAmountAccessPermission = GTPSecurityCheck.hasPermission(
//							userACL,
//								amtAccessPermission.toLowerCase(),
//								entityList);
//
//					hasItemAccessPermission = GTPSecurityCheck.hasPermission(
//							userACL,
//								itemAccessPermission.toLowerCase(),
//								entityList);
//				}
//				else
//				{
//					hasAmountAccessPermission = GTPSecurityCheck.hasPermission(
//							runData,
//								amtAccessPermission.toLowerCase());
//
//					hasItemAccessPermission = GTPSecurityCheck.hasPermission(
//							runData,
//								itemAccessPermission.toLowerCase());
//				}
//
//				payrollXML.append("<amount_access>");
//				payrollXML.append(Boolean.toString(hasAmountAccessPermission));
//				payrollXML.append("</amount_access>");
//				payrollXML.append("<item_access>");
//				payrollXML.append(Boolean.toString(hasItemAccessPermission));
//				payrollXML.append("</item_access>");
//
//				Map<String, List<String>> ftTypes = payRollTypes.get(payRollType);
//				payrollXML.append(buildFtTypesXML(ftTypes, language));
//				payrollXML.append("</payroll_type>");
//			}
//		}
//		return payrollXML;
//	}
}
