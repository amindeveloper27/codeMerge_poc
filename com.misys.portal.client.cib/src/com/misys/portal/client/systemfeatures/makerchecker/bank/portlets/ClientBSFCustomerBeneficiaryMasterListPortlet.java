package com.misys.portal.client.systemfeatures.makerchecker.bank.portlets;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.MakerCheckerTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.common.StaticAccount;
import com.misys.portal.systemfeatures.common.StaticAccountSet;
import com.misys.portal.systemfeatures.common.StaticAccountTnx;
import com.misys.portal.systemfeatures.common.StaticAccountTnxSet;
import com.misys.portal.systemfeatures.makerchecker.bank.portlets.BSFCustomerBeneficiaryMasterListPortlet;
import com.misys.portal.util.db.SearchCriteria;

public class ClientBSFCustomerBeneficiaryMasterListPortlet extends BSFCustomerBeneficiaryMasterListPortlet{
	
	private static String SCREEN_NAME = "";


	private static final String BANK_CUSTOMER_BENEFICIARY_MASTER_REQUEST_MC = "BCSTMRBENMASTERC";


	private final boolean makerCheckerEnabled = GTPSecurity
			.isMakerCheckerEnabled();
	
	protected void buildSearchFrom(final RunData data, String language,
			ElementContainer root, GTPCompany company) throws GTPException {
		
		SCREEN_NAME = data.getScreen();
		
		String companyAbbvName = company.getAbbv_name();
		List entities = null;
		try {
			entities = Entity.retrieveFromCompany(company.getIdAsString());
		} catch (final GTPException e) {
			throw new GTPException(data, "Change Authorisations", e);
		}

		// 1. Prepare the search form rows
		FormFieldRow[] searchFormRows = null;
		boolean showCustomerBankSearchRow = GTPSecurity.isGroup(data);
		int numberOfRows = showCustomerBankSearchRow? 6:5;
		if (this.makerCheckerEnabled) {
			searchFormRows = new FormFieldRow[numberOfRows+2];
		} else {
			searchFormRows = new FormFieldRow[numberOfRows];
		}

		int index = 0;

		FormFieldRow companyRow = new FormFieldRow("",
				Localization.getGTPString(language, "COMPANY_LABEL"));
		companyRow.addElement(companyAbbvName);
		searchFormRows[index++] = companyRow;

		if ((entities != null) && (entities.size() > 0)) {
			FormFieldRow entityRow = new FormFieldRow("entity",
					Localization.getGTPString(language, "ENTITY_LABEL"));
			TextBox entityName = new TextBox("entity");
			entityName.addAttribute("size", "20");
			entityName.addAttribute("maxlength", "20");
			entityRow.addElement(entityName);
			searchFormRows[index++] = entityRow;
		}

		if(showCustomerBankSearchRow)
		{
			FormFieldRow CustomerBankRow = new FormFieldRow("customer_bank",
					Localization.getGTPString(language, "LISTDEF_CUSTOMER_BANK_LABEL"));
			TextBox customerBank = new TextBox("customer_bank");
			customerBank.addAttribute("size", "15");
			customerBank.addAttribute("maxlength", "35");
			CustomerBankRow.addElement(customerBank);
			searchFormRows[index++] = CustomerBankRow;
		}

		FormFieldRow productTypeRow = MakerCheckerTools.getProductTypeField(
				data, false);
		searchFormRows[index++] = productTypeRow;
		// Beneficiary Name
		FormFieldRow beneficiaryNameRow = new FormFieldRow("counterparty_name",
				Localization.getGTPString(language, "BENEFICIARY_NAME_LABEL"));
		TextBox counterPartyName = new TextBox("counterparty_name");
		counterPartyName.addAttribute("size", "15");
		counterPartyName.addAttribute("maxlength", "35");
		beneficiaryNameRow.addElement(counterPartyName);
		searchFormRows[index++] = beneficiaryNameRow;
		

		//Account Number
		FormFieldRow accountRow = new FormFieldRow("account_no",
				Localization.getGTPString(language, "ACCOUNT"));
		TextBox accountNo = new TextBox("account_no");
		accountNo.addAttribute("size", "15");
		accountNo.addAttribute("maxlength", "35");
		accountRow.addElement(accountNo);
		searchFormRows[index++] = accountRow;
				
		if (this.makerCheckerEnabled) {
			MakerCheckerTools.buildSearchFormCommon(language, searchFormRows,
					index, null);
		}

		// Add the search form
		root.addElement(getSearchForm(searchFormRows,
				BANK_CUSTOMER_BENEFICIARY_MASTER_REQUEST_MC, data, false));
	}
	/**
	 * Create data for the customer data grid on json format.
	 * 
	 * @param data
	 *            org.apache.turbine.util.RunData
	 * @return JSONObject org.json.JSONObject
	 */
	public JSONObject getCustomerBeneficiaryMasterMCJSON(final RunData data) {
		GTPUser user = (GTPUser) data.getUser();
		StringBuilder query = new StringBuilder();

		String language = user.getLanguage();

		String searchEntity = data.getParameters().getString("entity");
		String searchCustomerBank = data.getParameters().getString("customer_bank");
		String searchProductType = data.getParameters().getString(
				"product_type");
		String searchBeneficaryName = data.getParameters().getString(
				"counterparty_name");

		String companyAbbvName = data.getParameters().getString(
				TechnicalResourceProvider.COMPANY, null);

		GTPCompany beneficiaryCompany = null;
		try {
			beneficiaryCompany = GTPSecurity.getCompany(companyAbbvName);
		} catch (GTPException e) {
			new GTPException(data, "getCustomerBeneficiaryMasterMCJSON", e)
					.toECS(language, MSG_FEATURES_IDENTIFY_KO);
		}

		JSONObject jsonData = new JSONObject();
		try {

			// jsonData.put("identifier",
			// DojoWidget.BENEICIARY_MASTER_ACCOUNT_COLUMN);
			jsonData.put("identifier", "ACCOUNT_ID");
			jsonData.put("label", DojoWidget.ENTITY_COLUMN);

			List beneficiaryAccountList = retrieveAllBySearchCriteria(
					searchEntity, searchProductType, searchBeneficaryName,
					beneficiaryCompany, searchCustomerBank, data);

			if (this.makerCheckerEnabled) {
				MakerCheckerTools.filterOnSearchCriteriaBulk(data,
						this.makerCheckerEnabled, beneficiaryAccountList);
			}

			// parse the file as a object as this list may contain EntityFile or
			// entityfietnx
			JSONArray arr = getDisplayableList(data, companyAbbvName,
					beneficiaryAccountList);
			jsonData.put("items", arr);
		} catch (Exception e) {
			query = (query.length() == 0) ? query.append("??") : query;
			String error = "Change Entity (" + query.toString() + ").";
			new GTPException(data, error, e).toECS(language, LIST_ERROR_MSG);
		}
		return jsonData;

	}
	private JSONArray getDisplayableList(RunData data, String companyAbbvName,
			List beneficiaryAccountList) throws JSONException, Exception {
		JSONArray jsonArray = new JSONArray();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		StaticAccount staticAccount = null;
		StaticAccountTnx staticAccountTnx = null;
		
		for (Object accountObject : beneficiaryAccountList) {
			// declare the variables
			String accountId = null;
			String entityName = null	;
			String customerBankName = "";
			String productType = null;
			String beneficiaryAccount = null;
			String beneficiaryName = "";
			String preApprovedBeneficiary = "";
			String thresholdAmount = "";
			String thresholdAmountCurrency = "";
			BigDecimal thresholdAmountBigDecimal = null;

			boolean hasPabPermission = false;
			boolean allowIconDisplay = false;
			if (GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
					PermissionsResourceProvider.PAB_BENEFICIARY_ACCESS,
					user.getEntities())) {
				hasPabPermission = true;
			}
			
			// convert the file object to respective files
			if (accountObject instanceof StaticAccountTnx) {
				staticAccountTnx = (StaticAccountTnx) accountObject;
				accountId = staticAccountTnx.getAccount_id().getStringValue();
				staticAccountTnx.getTnx_id().getValue();
				entityName = staticAccountTnx.getEntity().getValue();
				customerBankName = StringUtils.isEmpty(staticAccountTnx.getCustomer_bank().getStringValue()) ? ""
						: staticAccountTnx.getCustomer_bank().getStringValue();
				productType = staticAccountTnx.getProduct_type().getValue();
				beneficiaryName = SecurityUtils.encodeHTML(staticAccountTnx.getCounterparty_name().getValue());
				beneficiaryAccount = staticAccountTnx.getAccount_no()
						.getValue();
				preApprovedBeneficiary = StringUtils.isEmpty(staticAccountTnx
						.getPre_approved().getStringValue()) ? BusinessCodes.N034_NO
						: staticAccountTnx.getPre_approved().getStringValue();
				thresholdAmount = StringUtils.isEmpty(staticAccountTnx
						.getThreshold_amt().getStringValue()) ? ""
						: staticAccountTnx.getThreshold_amt().getStringValue();
				thresholdAmountCurrency = StringUtils.isEmpty(staticAccountTnx
						.getThreshold_cur_code().getStringValue()) ? ""
						: staticAccountTnx.getThreshold_cur_code()
								.getStringValue();
				if ((thresholdAmount != null) && (StringUtils.isNotBlank(thresholdAmount)))
				{
					thresholdAmountBigDecimal = new BigDecimal(thresholdAmount);
				}
			} else {
				staticAccount = (StaticAccount) accountObject;
				accountId = staticAccount.getAccount_id().getStringValue();
				entityName = staticAccount.getEntity().getValue();
				customerBankName = StringUtils.isEmpty(staticAccount.getCustomer_bank().getStringValue()) ? ""
						: staticAccount.getCustomer_bank().getStringValue();
				productType = staticAccount.getProduct_type().getValue();
				beneficiaryName = SecurityUtils.encodeHTML(staticAccount.getCounterparty_name().getValue());
				staticAccount.getAddress_line_1().getValue();
				beneficiaryAccount = staticAccount.getAccount_no().getValue();
				preApprovedBeneficiary = StringUtils.isEmpty(staticAccount
						.getPre_approved().getStringValue()) ? BusinessCodes.N034_NO
						: staticAccount.getPre_approved().getStringValue();
				thresholdAmount = StringUtils.isEmpty(staticAccount
						.getThreshold_amt().getStringValue()) ? ""
						: staticAccount.getThreshold_amt().getStringValue();
				thresholdAmountCurrency = StringUtils.isEmpty(staticAccount
						.getThreshold_cur_code().getStringValue()) ? ""
						: staticAccount.getThreshold_cur_code()
								.getStringValue();
				if ((thresholdAmount != null) && (StringUtils.isNotBlank(thresholdAmount)))
				{
					thresholdAmountBigDecimal = new BigDecimal(thresholdAmount);
				}
			}
			if (preApprovedBeneficiary.equals("N")) {
				allowIconDisplay = true;
			} else if (preApprovedBeneficiary.equals("Y") && hasPabPermission) {
				allowIconDisplay = true;
			}
			// If non-PAB accounts are not allowed, skip if non-PAB
			if (BusinessCodes.N034_NO.equals(preApprovedBeneficiary)
					&& !DefaultResourceProvider.NON_PAB_ALLOWED) {
				continue;
			}

			// build action's URLs
			// modify actions

			String statusColumn = "";
			String makerUserNameColumn = "";

			StringBuilder actions = new StringBuilder();

			if ((staticAccountTnx != null)
					&& !BusinessCodes.N004_ACKNOWLEDGED.equals(staticAccountTnx
							.getTnx_stat_code().getStringValue())) {
				// Raja: This means accessing the Tnx object(Tnx)
				Integer makerId = staticAccountTnx.getMaker_id().getValue();
				Integer checkerId = staticAccountTnx.getChecker_id().getValue() == null ? 0
						: staticAccountTnx.getChecker_id().getValue();
				String tnxStatCode = staticAccountTnx.getTnx_stat_code()
						.getValue();
				String tnxTypeCode = staticAccountTnx.getTnx_type_code()
						.getValue();
				String tnxId = staticAccountTnx.getTnx_id().getValue();
				if (MakerCheckerTools.isMakerCheckerCompanySame(data,
						MakerCheckerTools.COMPANY_SAME_OPERATION, makerId,
						staticAccountTnx.getChecker_id().getValue())) {
					makerUserNameColumn = staticAccountTnx.getMakerUserName() == null ? ""
							: staticAccountTnx.getMakerUserName();

					statusColumn = MakerCheckerTools.getTransactionStatus(
							tnxTypeCode, tnxStatCode, language);
				} else {
					statusColumn = MakerCheckerTools.getLockedStatusMessage(
							data, BusinessCodes.N010_CUSTOMER);
				}
				if (this.makerCheckerEnabled) {
					// add all possible Icons here
					if (allowIconDisplay) {
						// 1.1 Draft_Modify
						A anchorModifyDraft = MakerCheckerTools
								.buildAnchor(
										data,
										SCREEN_NAME,
										BindingCodesResourceProvider.OPERATION_MODIFY_DRAFT_FEATURES,
										BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
										accountId, companyAbbvName, tnxId,
										null,
										MakerCheckerTools.ANCHOR_TYPE_EDIT,
										null);
						if ((null != anchorModifyDraft)
								&& MakerCheckerTools
										.isValidOperation(
												BindingCodesResourceProvider.OPERATION_MODIFY_DRAFT_FEATURES,
												tnxStatCode, tnxTypeCode)
								&& MakerCheckerTools
										.isMakerCheckerCompanySame(
												data,
												BindingCodesResourceProvider.OPERATION_MODIFY_DRAFT_FEATURES,
												makerId, checkerId)) {
							actions.append(anchorModifyDraft);
						}

						// 1.2 Awaiting_Modify
						A anchorModifyAwaiting = MakerCheckerTools
								.buildAnchor(
										data,
										SCREEN_NAME,
										BindingCodesResourceProvider.OPERATION_MODIFY_AWAITING_FEATURES,
										BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
										accountId, companyAbbvName, tnxId,
										null,
										MakerCheckerTools.ANCHOR_TYPE_EDIT,
										null);

						if ((null != anchorModifyAwaiting)
								&& MakerCheckerTools
										.isValidOperation(
												BindingCodesResourceProvider.OPERATION_MODIFY_AWAITING_FEATURES,
												tnxStatCode, tnxTypeCode)
								&& MakerCheckerTools
										.isMakerCheckerCompanySame(
												data,
												BindingCodesResourceProvider.OPERATION_MODIFY_AWAITING_FEATURES,
												makerId, checkerId)) {
							actions.append(anchorModifyAwaiting);
						}

						// 1.3 Returned_Modify
						A anchorModifyReturned = MakerCheckerTools
								.buildAnchor(
										data,
										SCREEN_NAME,
										BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
										BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
										accountId, companyAbbvName, tnxId,
										null,
										MakerCheckerTools.ANCHOR_TYPE_EDIT,
										null);
						if ((null != anchorModifyReturned)
								&& MakerCheckerTools
										.isValidOperation(
												BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
												tnxStatCode, tnxTypeCode)
								&& !MakerCheckerTools
										.isMakerCheckerSame(
												data,
												BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
												makerId, checkerId,
												tnxStatCode, tnxTypeCode)
								&& MakerCheckerTools
										.isMakerCheckerCompanySame(
												data,
												BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
												makerId, checkerId)) {
							actions.append(anchorModifyReturned);
						}

						// 2. Cancel
						A anchorCancel = MakerCheckerTools
								.buildAnchor(
										data,
										SCREEN_NAME,
										BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
										BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
										accountId, companyAbbvName, tnxId,
										null,
										MakerCheckerTools.ANCHOR_TYPE_CANCEL,
										beneficiaryName);
						if ((null != anchorCancel)
								&& MakerCheckerTools
										.isValidOperation(
												BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
												tnxStatCode, tnxTypeCode)
								&& !MakerCheckerTools
										.isMakerCheckerSame(
												data,
												BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
												makerId, checkerId,
												tnxStatCode, tnxTypeCode)
								&& MakerCheckerTools
										.isMakerCheckerCompanySame(
												data,
												BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
												makerId, checkerId)) {
							actions.append(anchorCancel);
						}

						// 3. Approve or Reject or Return
						A anchorApproveOrRejectOrReturn = MakerCheckerTools
								.buildAnchor(
										data,
										SCREEN_NAME,
										BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
										BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
										accountId, companyAbbvName, tnxId,
										null,
										MakerCheckerTools.ANCHOR_TYPE_CHECK,
										null);

						if ((null != anchorApproveOrRejectOrReturn)
								&& MakerCheckerTools
										.isValidOperation(
												BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
												tnxStatCode, tnxTypeCode)
								&& !MakerCheckerTools
										.isMakerCheckerSame(
												data,
												BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
												makerId, checkerId,
												tnxStatCode, tnxTypeCode)
								&& MakerCheckerTools
										.isMakerCheckerCompanySame(
												data,
												BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
												makerId, checkerId)) {
							actions.append(anchorApproveOrRejectOrReturn);
						}

					} else {
						// Raja: This is because There is a Tnx record and we
						// shouldn't be giving any
						// action Icons on this record
						// It might happened because of Bank Admin created a Tnx
						// record or
						// Cust Admin created a Tnx record while dual control is
						// on.
					}
				} else {
					// Raja: This is because There is a Tnx record and we
					// shouldn't be giving any
					// action Icons on this record
					// It might happened because of Bank Admin created a Tnx
					// record or
					// Cust Admin created a Tnx record while dual control is on.
				}

				// 4. Display - this Icon shows the Master details
				A anchorDisplay = MakerCheckerTools
						.buildAnchor(
								data,
								SCREEN_NAME,
								BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES,
								BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
								accountId, companyAbbvName, null, null,
								MakerCheckerTools.ANCHOR_TYPE_DISPLAY, null);
				if ((null != anchorDisplay)
						&& MakerCheckerTools
								.isValidOperation(
										BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES,
										tnxStatCode, tnxTypeCode)) {
					actions.append(anchorDisplay);
				}
			} else {
				// This means accessing the Master object (Master)

				// Raja: add all possible Icons here
				if (allowIconDisplay) {
					// 1. Modify
					A anchorModify = MakerCheckerTools
							.buildAnchor(
									data,
									SCREEN_NAME,
									BindingCodesResourceProvider.OPERATION_MODIFY_FEATURES,
									BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
									accountId, companyAbbvName, null, null,
									MakerCheckerTools.ANCHOR_TYPE_EDIT, null);

					if (null != anchorModify) {
						actions.append(anchorModify);
					}

					// 2. Delete
					A anchorDelete = MakerCheckerTools
							.buildAnchor(
									data,
									SCREEN_NAME,
									BindingCodesResourceProvider.OPERATION_DELETE_FEATURES,
									BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
									accountId, companyAbbvName, null, null,
									MakerCheckerTools.ANCHOR_TYPE_DELETE,
									beneficiaryName);

					if (null != anchorDelete) {
						actions.append(anchorDelete);
					}
				}
				// 3. Display
				A anchorDisplay = MakerCheckerTools
						.buildAnchor(
								data,
								SCREEN_NAME,
								BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES,
								BindingCodesResourceProvider.OPTION_CUSTOMER_BENEFICIARY_MASTER_MAINTENANCE_MC,
								accountId, companyAbbvName, null, null,
								MakerCheckerTools.ANCHOR_TYPE_DISPLAY, null);
				if (null != anchorDisplay) {
					actions.append(anchorDisplay);
				}

			}

			JSONObject jsonObj = new JSONObject();
			jsonObj.put("ACCOUNT_ID", accountId);
			jsonObj.put(DojoWidget.ENTITY_COLUMN, entityName);
			jsonObj.put(DojoWidget.BENEICIARY_MASTER_CUSTOMER_BANK_NAME_COLUMN, customerBankName);
			jsonObj.put(DojoWidget.BENEICIARY_MASTER_PRODUCT_TYPE_COLUMN,
					Localization.getDecode(language, "N117", productType));
			jsonObj.put(DojoWidget.BENEICIARY_MASTER_NAME_COLUMN,
					beneficiaryName);

			if (beneficiaryAccount == null) {
				jsonObj.put(DojoWidget.BENEICIARY_MASTER_ACCOUNT_COLUMN,
						Localization.getGTPString(language, "NOT_APPLICABLE"));
			} else {
				jsonObj.put(DojoWidget.BENEICIARY_MASTER_ACCOUNT_COLUMN,
						beneficiaryAccount);
			}

			// Display PAB column only if non-PAB accounts are allowed
			if (DefaultResourceProvider.NON_PAB_ALLOWED) {
				jsonObj.put(DojoWidget.BENEICIARY_MASTER_PRE_APPROVED_COLUMN,
						Localization.getDecode(language, "N034",
								preApprovedBeneficiary));
			}
			jsonObj.put(
					DojoWidget.BENEICIARY_MASTER_THRESHOLD_COLUMN,
					thresholdAmountCurrency
							+ " "
							+ ConvertTools.bigDecimalToAmountString(
									thresholdAmountBigDecimal,
									thresholdAmountCurrency));
			jsonObj.put(DojoWidget.MAKER_CHECKER_STATUS_COLUMN, "status");
			if (this.makerCheckerEnabled) {
				jsonObj.put(DojoWidget.MAKER_CHECKER_STATUS_COLUMN,
						statusColumn);
				jsonObj.put(DojoWidget.MAKER_USER_COLUMN, makerUserNameColumn);
			}
			jsonObj.put(DojoWidget.ACTION_COLUMN, actions.toString());
			jsonArray.put(jsonObj);
		}
		return jsonArray;
	}
	private List retrieveAllBySearchCriteria(String searchEntity,
			String searchProductType, String searchBeneficaryName,
			GTPCompany beneficiaryCompany, String searchCustomerBank, RunData data) throws Exception {
		List<SearchCriteria> searchCriteriaList = new ArrayList<SearchCriteria>();
		//Get Account Number from Run Data
		String searchAccountNo = data.getParameters().getString("account_no");
		if ((searchEntity != null) && !("".equals(searchEntity))) {
			SearchCriteria searchEntityCriteria = new SearchCriteria();
			searchEntityCriteria.setColumnName("account.entity");
			searchEntityCriteria.setValue(searchEntity);
			searchEntityCriteria
					.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchEntityCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchEntityCriteria);
		}

		// Display only for Group
		if (GTPSecurity.isGroup(data) && StringUtils.isNotEmpty(searchCustomerBank))
		{
			SearchCriteria searchCustomerBankCriteria = new SearchCriteria();
			if (DefaultResourceProvider.COMPANY_ABBV_NAME_SEARCH_CASE_SENSITIVE_ENABLE == true)
			{
				searchCustomerBankCriteria.setColumnName("account.customer_bank");
				searchCustomerBankCriteria.setValue(searchCustomerBank);
			}
			else
			{
				searchCustomerBankCriteria.setColumnName("upper(account.customer_bank)");
				searchCustomerBankCriteria.setValue(searchCustomerBank.toUpperCase());
			}
			searchCustomerBankCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchCustomerBankCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchCustomerBankCriteria);
		}

		if ((searchProductType != null) && !("".equals(searchProductType))) {
			SearchCriteria searchProductTypeCriteria = new SearchCriteria();
			searchProductTypeCriteria.setColumnName("account.product_type");
			searchProductTypeCriteria.setValue(searchProductType);
			searchProductTypeCriteria
					.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchProductTypeCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchProductTypeCriteria);
		}

		if ((searchBeneficaryName != null)
				&& !("".equals(searchBeneficaryName))) {
			SearchCriteria searchBeneficiaryNameCriteria = new SearchCriteria();
			searchBeneficiaryNameCriteria
					.setColumnName("upper(account.counterparty_name)");
			searchBeneficiaryNameCriteria.setValue(searchBeneficaryName
					.toUpperCase());
			searchBeneficiaryNameCriteria
					.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchBeneficiaryNameCriteria
					.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchBeneficiaryNameCriteria);
		}

		SearchCriteria searchCompanyCriteria = new SearchCriteria();
		searchCompanyCriteria.setColumnName("account.company_id");
		if (beneficiaryCompany != null) {
			searchCompanyCriteria.setValue(beneficiaryCompany.getIdAsString());
		}
		searchCompanyCriteria
				.setColumnDataType(SearchCriteria.DATA_TYPE_NUMBER);
		searchCompanyCriteria.setOperator(SearchCriteria.OPERATOR_EQUAL);
		searchCriteriaList.add(searchCompanyCriteria);
		//Search by account no
		if(StringUtils.isNotEmpty(searchAccountNo))
		{
			SearchCriteria searchAccountNoCriteria = new SearchCriteria();
			searchAccountNoCriteria.setColumnName("account.account_no");
			searchAccountNoCriteria.setValue(searchAccountNo);
			searchAccountNoCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchAccountNoCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchAccountNoCriteria);
		}
		StaticAccountTnxSet staticAccountTnxSet = null;
		StaticAccountSet staticAccountSet = null;
		List beneficiaryAccountList = new ArrayList();
		if (this.makerCheckerEnabled) {
			staticAccountTnxSet = new StaticAccountTnxSet();
			// fetch list of records with UI search criteria filter
			staticAccountTnxSet.retrieveAll(searchCriteriaList);
			beneficiaryAccountList = staticAccountTnxSet
					.getStaticAccountTnxList();
		} else {
			staticAccountSet = new StaticAccountSet();
			// fetch list of records with UI search criteria filter
			staticAccountSet.retrieveAll(searchCriteriaList);
			beneficiaryAccountList = staticAccountSet.getStaticAccountList();
		}
		return beneficiaryAccountList;
	}
	
	
}
