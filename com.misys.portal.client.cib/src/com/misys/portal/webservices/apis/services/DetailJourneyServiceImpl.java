package com.misys.portal.webservices.apis.services;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.misys.portal.common.bulk.BulkFields;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tools.UXUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.product.common.ValidationStep;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.util.db.adapter.DBAdapter;
import com.misys.portal.webservices.apis.config.RestAPIConstants;

/**
 * @author snehajar
 * This service implementation will provide the detail journey response for a particular reference id for all products
 *
 */
@Service
public class DetailJourneyServiceImpl implements DetailJourneyService {
	
	private static final Logger LOG = LoggerFactory.getLogger(DetailJourneyServiceImpl.class);
	
	public static final String LIST_ERROR_MSG = "ERROR_MSG_GLOGAL_LIST";
	
	public static final String NBSP = "&nbsp;";
	
	private static final String LOCALISATION_PREFIX = "VALIDATION_STEP_";
	
	private static final String OPEN_API_SELECT_TNX_ID = "select tnx_id from "
			+ TechnicalResourceProvider.TABLE_PRODUCT_BANK_TNX + " where ref_id = ? and company_id = ?";
	
	private static final String PRODUCT_MF = "MF";
	
	private static final String PRODUCT_FT = "FT";


	@Override
	public String getApprovedTransactions(GTPRunData data, String refId, String eventId)
			throws Exception {
		JSONObject responseBody = null;
		String productCode = refId.substring(0, 2);
		
		// MF customization
		if(productCode.equals(PRODUCT_MF)) {
			productCode = PRODUCT_FT;
		}
		// MF customization
		
		responseBody = getTransactionDetailsHistory(productCode, refId, eventId, data);
		return (responseBody.toString());
	}

	public JSONObject getTransactionDetailsHistory(String productCode, String refId, String eventId, RunData data) throws Exception {
		JSONObject items = fetchTransactionsFromDB(productCode, refId, eventId, data);
		return items;
	}
	
	public JSONObject fetchTransactionsFromDB(String productCode, String refId, String eventId, RunData data) throws Exception {
		Connection con = null;
		PreparedStatement transactionsQueryStmt = null;
		ResultSet transactionsQueryRset = null;
		StringBuilder query = new StringBuilder();
		String getTransactionsQuery = null;
		String getTransactionsQueryWithOutOrderBy = null;
		
		PreparedStatement validationStepsQueryStmt = null;
		ResultSet validationStepsRset = null;
		
		JSONObject tnxsJson = new JSONObject();
		JSONArray auditJson = null;
		GTPUser currentUser = (GTPUser) data.getUser();
		if (UXUtils.isAdminProduct(productCode)|| productCode.equalsIgnoreCase("un")) {
			return tnxsJson;
		}
		try
		{
			List<Object> bindVariable = new ArrayList<Object>();
			// Get a connection
			con = PoolBrokerService.getConnection();
			// Get DB adapter
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
			JSONArray tnxsArr = new JSONArray();
			// Build query Use generic product factory
			String liabAmtLabel = null;
			if (StringUtils.equals(productCode, BusinessCodes.N001_IN)
					|| StringUtils.equals(productCode, BusinessCodes.N001_IP))
			{
				liabAmtLabel = "inquiry.liab_total_net_amt";
			}
			else
			{
				liabAmtLabel = ProductFactory.getTnxLiabAmtName(productCode) == null ? "null"
						: "inquiry." + ProductFactory.getTnxLiabAmtName(productCode);
			}
			String curCodeLabel = ProductFactory.getTnxCurCodeName(productCode) == null ? "null"
					: "inquiry." + ProductFactory.getTnxCurCodeName(productCode);
			String companyLabel = ProductFactory.getCustomerName(productCode) == null ? "null"
					: "inquiry." + ProductFactory.getCustomerName(productCode);
			String counterpartyLabel = ProductFactory.getCounterpartyName(productCode) == null ? "null"
					: "inquiry." + ProductFactory.getCounterpartyName(productCode);
			/*
			 * Reverting to tnx amount, since this is amount for every transaction, and not total amount.
			 */
			String amtField = "inquiry.tnx_amt AS tnx_amt";
			// select
			query.append("Select inquiry.appl_date AS appl_date,inquiry.release_dttm AS release_dttm,inquiry.bo_release_dttm AS bo_release_dttm,inquiry.inp_dttm AS inp_dttm,inquiry.tnx_type_code AS tnx_type_code,inquiry.sub_tnx_type_code AS sub_tnx_type_code, ")
					.append("inquiry.tnx_stat_code AS tnx_stat_code,inquiry.prod_stat_code AS prod_stat_code, ")
					.append("inquiry.tnx_id AS tnx_id, ")
					.append(amtField)
					.append(", inquiry.tnx_cur_code AS tnx_cur_code, ")
					.append(dbAdapter.nullValue("inputter.last_name", "' '"))
					.append(" AS inputter_last_name, ")
					.append(dbAdapter.nullValue("inputter.first_name", "' '"))
					.append(" AS inputter_first_name, ")
					.append(dbAdapter.nullValue("releaser.last_name", "' '"))
					.append(" AS releaser_last_name, ")
					.append(dbAdapter.nullValue("releaser.first_name", "' '"))
					.append(" AS releaser_first_name, ")
					.append(curCodeLabel)
					.append(" as lc_cur_code, ")
					.append(liabAmtLabel)
					.append(" AS lc_liab_amt, inquiry.cust_ref_id AS cust_ref_id,inquiry.entity AS entity,inquiry.bo_ref_id AS bo_ref_id, ")
					.append(companyLabel)
					.append(" AS company_label, ")
					.append(counterpartyLabel)
					.append(
							" AS counter_party_label, actionreq.child_tnx_id AS child_tnx_id,actionreq.type_code AS type_code,inquiry.action_req_code AS action_req_code,master.prod_stat_code AS master_prod_stat_code,inquiry.bo_tnx_id AS bo_tnx_id ")
					.append(
							BusinessCodes.N001_IP.equals(productCode) ? ", inquiry.fscm_programme_code as fscm_programme_code"
									: "")
					.append(
							(BusinessCodes.N001_SI.equals(productCode)
									|| BusinessCodes.N001_BG.equals(productCode)
										|| BusinessCodes.N001_LC.equals(productCode))
												? ", inquiry.claim_reference as claim_reference"
												: "")
					.append(
							(BusinessCodes.N001_LC.equals(productCode)
									|| BusinessCodes.N001_SI.equals(productCode)
										|| BusinessCodes.N001_BG.equals(productCode)
										||BusinessCodes.N001_EL.equals(productCode)
									|| BusinessCodes.N001_SR.equals(productCode)
										|| BusinessCodes.N001_BR.equals(productCode))
												? ", inquiry.amd_no as amd_no"
												: "")
					.append(
							(BusinessCodes.N001_LC.equals(productCode)
									|| BusinessCodes.N001_SI.equals(productCode)
										|| BusinessCodes.N001_BG.equals(productCode))
												? ", inquiry.claim_amt as claim_amt"
												: "")
					.append(
							(BusinessCodes.N001_TM.equals(productCode))
									? ", inquiry.baseline_stat_code as baseline_stat_code, inquiry.message_type as message_type, inquiry.report_type as report_type"
									: "")
				.append((BusinessCodes.N001_LN.equals(productCode) || BusinessCodes.N001_BK.equals(productCode)) ? ", inquiry.sub_tnx_stat_code as sub_tnx_stat_code": "")
				.append(", inquiry.ref_id AS ref_id");
			query.append(" from ((((")
					.append(ProductFactory.getTransactionTableName(productCode))
					.append(" inquiry ");
			// cross reference (action required)
			query.append(" left outer join ")
					.append(TechnicalResourceProvider.TABLE_PRODUCT_CROSS_REFERENCE_TNX)
					.append(" actionreq on inquiry.product_code = actionreq.product_code ")
					.append(" and inquiry.ref_id = actionreq.ref_id ")
					.append(" and inquiry.tnx_id = actionreq.tnx_id ")
					.append(" and actionreq.type_code = '")
					.append(BusinessCodes.N043_ACTION_REQUIRED)
					.append("')");
			// user
			query.append(" left outer join ")
					.append(TechnicalResourceProvider.TABLE_USER)
					.append(" inputter on inquiry.inp_user_id = inputter.user_id) ");
			query.append(" left outer join ")
					.append(TechnicalResourceProvider.TABLE_USER)
					.append(" releaser on inquiry.release_user_id = releaser.user_id) ");
			// master
			query.append(" left outer join ")
					.append(ProductFactory.getMasterTableName(productCode))
					.append(" master on inquiry.ref_id = master.ref_id) ");
			// where
			query.append(" where inquiry.ref_id = ? ");
			bindVariable.add(refId);
			if (eventId != null){
				query.append(" and inquiry.tnx_id = ? ");
				bindVariable.add(eventId);
			} 
			else if(data.getParameters() == null || (data.getParameters() != null && !"true".equalsIgnoreCase(data.getParameters().get(TechnicalResourceProvider.FETCH_ALL_DATA)))){
				if (BusinessCodes.N001_EA.equalsIgnoreCase(productCode))
				{
					query.append(" and ( inquiry.tnx_stat_code  in ( ? , ? )");
					bindVariable.add(BusinessCodes.N004_ACKNOWLEDGED);
					bindVariable.add(BusinessCodes.N004_REVISE);
				}
				else
				{
					query.append(" and ( inquiry.tnx_stat_code in (?, ? , ? , ?, ? , ?, ?, ? ,?)");
					bindVariable.add(BusinessCodes.N004_ACKNOWLEDGED);
					bindVariable.add(BusinessCodes.N004_INCOMPLETE);
					bindVariable.add(BusinessCodes.N004_UNCONTROLLED);
					bindVariable.add(BusinessCodes.N004_CONTROLLED);
					bindVariable.add(BusinessCodes.N004_INCOMPLETE_BANK);
					bindVariable.add(BusinessCodes.N004_UNCONTROLLED_BANK);
					bindVariable.add(BusinessCodes.N004_BUSINESS_REJECT);
					bindVariable.add(BusinessCodes.N004_FINANCIAL_REJECT);
					bindVariable.add(BusinessCodes.N004_CHECKER_RETURN);
				}
				query.append(" or inquiry.tnx_stat_code  = ? )");
				bindVariable.add(BusinessCodes.N004_ERROR);
			}
			
			query.append(" and inquiry.product_code = ? ");
			bindVariable.add(productCode);
			// This is specific to loan
			query.append(" and inquiry.tnx_type_code != ? ");
			bindVariable.add(BusinessCodes.N002_BACKOFFICE_UPDATE);
			if (BusinessCodes.N001_TM.equalsIgnoreCase(productCode))
			{
				query.append(" and ( inquiry.error_code = '")
						.append(BusinessCodes.N305_BVF)
						.append("' or inquiry.error_code is null )");
			}
			getTransactionsQueryWithOutOrderBy = dbAdapter.getQueryWithOuterJoins(query.toString());
			// order by
			query.append(" order by 2, 12");
			getTransactionsQuery = dbAdapter.getQueryWithOuterJoins(query.toString());
			transactionsQueryStmt = con.prepareStatement(getTransactionsQuery,
						ResultSet.TYPE_SCROLL_INSENSITIVE,
						ResultSet.CONCUR_READ_ONLY);
			Utils.bindValueToPreparedStatement(transactionsQueryStmt, bindVariable);
			transactionsQueryStmt.setFetchSize(DefaultResourceProvider.PREPAREDSTATEMENT_DEFAULT_FETCH_SIZE);
			transactionsQueryRset = transactionsQueryStmt.executeQuery();
			while (transactionsQueryRset.next())
			{
				Timestamp applDate = transactionsQueryRset.getTimestamp(1);
				Timestamp boReleaseDttm = transactionsQueryRset.getTimestamp(3);
				Timestamp inpDttm = transactionsQueryRset.getTimestamp(4);
				String tnxTypeCode = transactionsQueryRset.getString(5);
				String subTnxTypeCode = transactionsQueryRset.getString(6);
				String tnxStatCode = transactionsQueryRset.getString(7);
				String prodStatCode = transactionsQueryRset.getString(8);
				String tnxId = transactionsQueryRset.getString(9);
				String amdNo = null;
				String subTnxStatCode= null;
				if (BusinessCodes.N001_SR.equals(productCode)
						|| BusinessCodes.N001_BR.equals(productCode)
							|| BusinessCodes.N001_EL.equals(productCode))
				{
					if (prodStatCode != null && BusinessCodes.N005_AMENDED.equals(prodStatCode)){
						amdNo = transactionsQueryRset.getString(29);
					}
					
				}
				if (BusinessCodes.N001_SI.equals(productCode)
						|| BusinessCodes.N001_BG.equals(productCode)
							|| BusinessCodes.N001_LC.equals(productCode))
				{
					if (prodStatCode != null && BusinessCodes.N005_AMENDED.equals(prodStatCode))
					{
						amdNo = transactionsQueryRset.getString(30);
					}
				}
				if (BusinessCodes.N001_LN.equals(productCode) || BusinessCodes.N001_BK.equals(productCode)) 
				{
					subTnxStatCode = transactionsQueryRset.getString(29);
				}
				
				JSONObject tnxObj = new JSONObject();
				tnxObj.put("tnx_id", tnxId);
				if (boReleaseDttm != null) {
					tnxObj.put("bo_release_dttm", 
							Utils.transformNiceDate(
									boReleaseDttm,
										currentUser,
										Utils.SHORT,
										Utils.SHORT));
				} else if(applDate != null){
					tnxObj.put("appl_date", 
							Utils.transformNiceDate(
									applDate,
										currentUser,
										Utils.SHORT,
										Utils.SHORT));
				} 
				if (inpDttm != null) {
					tnxObj.put("inp_dttm", 
							Utils.transformNiceDate(
									inpDttm,
										currentUser,
										Utils.SHORT,
										Utils.SHORT));
				}
				
				tnxObj.put("tnx_type_code", tnxTypeCode);
				tnxObj.put("sub_tnx_type_code", subTnxTypeCode);
				tnxObj.put("tnx_stat_code", tnxStatCode);
				tnxObj.put("prod_stat_code", prodStatCode);
				tnxObj.put("sub_tnx_stat_code", subTnxStatCode);
				tnxObj.put("amd_no", amdNo);
				if(BusinessCodes.N004_INCOMPLETE.equals(tnxStatCode)) {
					tnxObj.put("inputterName", transactionsQueryRset.getString(13) +" "+ transactionsQueryRset.getString(12));	
				}
				tnxsArr.put(tnxObj);
			}
			
			ValidationStep tempVs = new ValidationStep();
			Field[] fields = BulkFields.getAllfields(tempVs);
			Field field = null;
			StringBuilder fieldsClause = new StringBuilder();
			String validationStepTableName = tempVs.getDatabaseTableName();
			// Build query to retrieve select
			boolean isFirstField = true;
			for (int counter = 0; counter < fields.length; counter++)
			{
				if (!isFirstField)
				{
					fieldsClause.append(",");
				}
				field = fields[counter];
				fieldsClause.append("jurisdiction").append(".").append(field.getName());
				if (counter == 0)
				{
					isFirstField = false;
				}
			}
			
			String validationStepsQuery = "select " + fieldsClause.toString() + " from " + validationStepTableName + " jurisdiction where jurisdiction.ref_id = ? and jurisdiction.tnx_id in ("
					+ "select transactions.tnx_id from ("+ getTransactionsQueryWithOutOrderBy +") transactions"
					+ ")  order by jurisdiction.tnx_id, jurisdiction.validation_no";
			validationStepsQueryStmt = con.prepareStatement(validationStepsQuery,
					ResultSet.TYPE_SCROLL_INSENSITIVE,
					ResultSet.CONCUR_READ_ONLY);
			List<Object> validationStepsQueryBindVariables = new ArrayList<>();
			validationStepsQueryBindVariables.add(refId);
			validationStepsQueryBindVariables.addAll(bindVariable);
			Utils.bindValueToPreparedStatement(validationStepsQueryStmt, validationStepsQueryBindVariables);
			validationStepsQueryStmt.setFetchSize(DefaultResourceProvider.PREPAREDSTATEMENT_DEFAULT_FETCH_SIZE);
			validationStepsRset = validationStepsQueryStmt.executeQuery();

			List<ValidationStep> validationStepList = new ArrayList<>();
			while(validationStepsRset.next()) {
				ValidationStep vs = new ValidationStep();
				for (int counter = 0; counter < fields.length; counter++)
				{
					field = fields[counter];
					BulkField bulkField = (BulkField) field.get(vs);
					bulkField.retrieve(vs, validationStepsRset, counter + 1, field.getName());
				}
				validationStepList.add(vs);
			}
			
			Map<String, List<ValidationStep>> validationStepMap = new HashMap<>();
			for (ValidationStep validationStep : validationStepList)
			{
				String tnxId = validationStep.getTnx_id().getValue();
				if(!validationStepMap.containsKey(tnxId)) {
					validationStepMap.put(tnxId, new ArrayList<>());
				}
				validationStepMap.get(tnxId).add(validationStep);
			}
 			
			Iterator<Object> jsonIterator = tnxsArr.iterator();
			while (jsonIterator.hasNext())
			{
				JSONObject tnxJson = (JSONObject) jsonIterator.next();
				String tnxId = tnxJson.getString("tnx_id");
				List<ValidationStep> tnxValidationSteps = validationStepMap.get(tnxId);
				auditJson = retrieveAuditList (refId, tnxId, tnxValidationSteps,data);				
				tnxJson.put("validationSteps", auditJson);
			}
			
			List<JSONObject> tnxList = sortEvents(tnxsArr);
			tnxsJson.put("items", tnxList.toArray());
		}
		catch (Exception e)
		{
			LOG.error("", e);
		} finally {
			Utils.closeResources(con, transactionsQueryStmt, transactionsQueryRset);
			Utils.closeResources(con, validationStepsQueryStmt, validationStepsRset);
		}
		return tnxsJson;
	}

	private List<JSONObject> sortEvents(JSONArray tnxsArr)
	{
		List<JSONObject> tnxList = new ArrayList<>();			 
		 for (Object tnxObj: tnxsArr) {
			 tnxList.add((JSONObject) tnxObj);
		 }			
		
		Collections.sort(tnxList, new Comparator<JSONObject>() {
		    @Override
		    public int compare(JSONObject jsonObjectA, JSONObject jsonObjectB) {
		        int compare = 0;
		        try
		        {
		        	
		        	String firstDate = jsonObjectA.has("inp_dttm") && StringUtils.isNotEmpty(jsonObjectA.getString("inp_dttm")) 
		        			? jsonObjectA.getString("inp_dttm") : jsonObjectA.getString("bo_release_dttm");
		        	String secondDate = jsonObjectB.has("inp_dttm") && StringUtils.isNotEmpty(jsonObjectB.getString("inp_dttm")) 
		        			? jsonObjectB.getString("inp_dttm") : jsonObjectB.getString("bo_release_dttm");
		        	
		            DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss"); 
		            
		            Date date = formatter.parse(firstDate); 
		            Timestamp timeStampFirstDate = new Timestamp(date.getTime()); 
		            
		            date = formatter.parse(secondDate); 
		            Timestamp timeStampSecondDate = new Timestamp(date.getTime()); 
		            compare = timeStampFirstDate.compareTo(timeStampSecondDate);
		        }
		        catch(JSONException e)
		        {
		        	LOG.error(" Exception while processig events sorting  ", e);
		        }
				catch (ParseException e)
				{
					LOG.error(" Exception while processig events sorting  ", e);
				}
		        return compare;
		    }
		});
		return tnxList;
	}
	
	
	private JSONArray retrieveAuditList(String refId, String tnxId, List<ValidationStep> validationSteps, RunData data) throws Exception
	{
		GTPUser currentUser = ((GTPUser) data.getUser());
		String language = currentUser.getLanguage();
		JSONObject json = new JSONObject();
		JSONArray jsonArr = new JSONArray();
		JSONArray jsonArray = new JSONArray();
		
		if(validationSteps == null || validationSteps.size() == 0) {
			return jsonArray;
		}
		
		JSONObject jsonObj = null;
		for (ValidationStep validationStep : validationSteps)
		{
			GTPUser validatorUser = Utils.retrieveUserData(validationStep.getUser_id().getValue());
			String status = validationStep.getStatus().getValue();
			validationStep.getAction().getValue();

			// avoid the user details if the validation step is s
			if(status != null && status.equalsIgnoreCase(BusinessCodes.N019_SIGN_PART_AUTHORIZATION)) {
				continue;
			}
			
			//Additional check to see if the logged-in user is bank/customer user. If its bank user, the authorizers list of those transactions initiated by this bank's customer should also be visible to current user.
			GTPCompany ownerCompany = Utils.retrieveCompanyData(validatorUser.getCompanyId());
			if ((GTPSecurity.isBank(currentUser) && DefaultResourceProvider.DISPLAY_AUTHORIZERS_LIST_FOR_BANK_IN_AUDIT_USERS_POPUP) && (validatorUser.getCompanyId() == currentUser.getCompanyId() || currentUser.getCompanyId() == ownerCompany.getOwner_id()))
			{
				jsonObj = auditTrailUser(
						currentUser,
							language,
							validationStep,
							validatorUser,
							LOCALISATION_PREFIX + status);
				if (jsonObj != null)
				{
					jsonArr.put(jsonObj);
				}
			}
			else if (validatorUser.getCompanyId() == currentUser.getCompanyId())
			{
				jsonObj = auditTrailUser(
						currentUser,
							language,
							validationStep,
							validatorUser,
							LOCALISATION_PREFIX + status);
				if (jsonObj != null)
				{
					jsonArr.put(jsonObj);
				}
			} 
		}
		json.put("items", jsonArr);
		
		try {
			JSONArray jsonArrayItems = json.getJSONArray(RestAPIConstants.ITEMS);
			boolean isFirst = false;
			for (int i = 0, size = jsonArrayItems.length(); i < size; i++) {
				JSONObject jsonObject = new JSONObject();
				JSONObject objectInArray = (JSONObject) jsonArrayItems.get(i);
				
				jsonObject.put("date", objectInArray.get("DATE").toString());
				jsonObject.put("fullName", objectInArray.get("FULL_NAME"));
//				if (objectInArray.get("DESCRIPTION") != null) {
//					String description = objectInArray.get("DESCRIPTION").toString();
//					String action = objectInArray.get("ACTION_LABEL").toString();
//					if ("CONTROLLER".equalsIgnoreCase(description)) {
//						jsonObject.put("role", Localization.getGTPString(language, "ROLE_AUTHORIZER").toUpperCase());
//					} else {
//						jsonObject.put("role", description.toUpperCase().trim());
//					}
//				}
				jsonObject.put("description", ((String) objectInArray.get("DESCRIPTION")).toUpperCase().trim());
				jsonObject.put("userId", objectInArray.get("USER_ID"));
				jsonObject.put("validationNo", objectInArray.get("VALIDATION_NO"));
				if (isFirst && "VALIDATION_STEP_R".equalsIgnoreCase((String) objectInArray.get("ACTION_LABEL"))) {
					jsonObject.put("actionLabel", "VALIDATION_STEP_RESUBMITTED");
				} else {
					jsonObject.put("actionLabel", objectInArray.get("ACTION_LABEL"));
				}
				if(objectInArray.get("ACTION_LABEL") != null && "VALIDATION_STEP_R".equalsIgnoreCase((String) objectInArray.get("ACTION_LABEL"))){
					isFirst = true;
				}
				jsonArray.put(jsonObject);
			}
			
			return jsonArray;
		} catch (Exception e) {
			throw new GTPException(e);
		}
	}
	
	
	/**
	 * add a user to the list of users who performed an action on a transaction
	 */
	private JSONObject auditTrailUser(GTPUser currentUser, String language,
			ValidationStep validationStep, GTPUser validatorUser, String role) throws JSONException
	{
		String roleValue ="";
		if (role.equalsIgnoreCase("VALIDATION_STEP_N"))
		{
			roleValue = "ROLE_AUTHORIZER";	
		} else {
			roleValue = role;
		}
		String label = Localization.getGTPString(language, roleValue);
		if (!StringUtils.isEmpty(label))
		{
			JSONObject jsonObj = new JSONObject();
			jsonObj.put(
					"FULL_NAME",
						Utils.getFirstNameLastName(
								validatorUser.getFirstName(),
									validatorUser.getLastName(),
									false));
			jsonObj.put(
					"DATE",
						Utils.transformNiceDate(
								validationStep.getValidation_dttm().getValue(),
									currentUser,
									Utils.SHORT,
									Utils.SHORT));
			
			jsonObj.put("DESCRIPTION", label);
			jsonObj.put("USER_ID", validatorUser.getId());
			jsonObj.put("VALIDATION_NO", validationStep.getValidation_no());
			jsonObj.put("ACTION_LABEL", roleValue);
			return jsonObj;
		}
		return null;
	}
	
}
