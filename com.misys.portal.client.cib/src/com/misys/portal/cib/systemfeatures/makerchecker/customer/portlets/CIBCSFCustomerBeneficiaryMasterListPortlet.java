package com.misys.portal.cib.systemfeatures.makerchecker.customer.portlets;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.Div;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.MakerCheckerStatus;
import com.misys.portal.common.tools.MakerCheckerTools;
import com.misys.portal.common.tools.ReauthTool;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.UXUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoButton;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.common.widgets.dojo.data.ItemFileReadStore;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeaderFactory;
import com.misys.portal.common.widgets.dojox.grid.EnhancedDataGrid;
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
import com.misys.portal.systemfeatures.makerchecker.customer.portlets.CSFCustomerBeneficiaryMasterListPortlet;
import com.misys.portal.systemfeatures.makerchecker.customer.portlets.CSFDualControlCheck;
import com.misys.portal.util.db.SearchCriteria;

public class CIBCSFCustomerBeneficiaryMasterListPortlet extends CSFCustomerBeneficiaryMasterListPortlet
{

	private static final Log LOG = LogFactory.getLog(CIBCSFCustomerBeneficiaryMasterListPortlet.class);

	private static String SCREEN_NAME = "";

	private static final String BENEFICIARY_MASTER_REQUEST_MC = "CSTMRBENMASTERC";

	private static final boolean makerCheckerEnabled = GTPSecurity.isMakerCheckerEnabled();

	private static String GET_CUSTOMER_DATA_URL = EngineContext.getContextPath()
			+ EngineContext.getServletPath()
				+ "/screen/AjaxScreen/action/MCCustomerSystemSearchAction";

	/**
	 * List Users in order to Change Account's Properties.
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @return org.apache.ecs.ElementContainer
	 */
	public ElementContainer changeCustomerBeneficiaryMasterMC(final RunData data) throws Exception
	{
		SCREEN_NAME = data.getScreen();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = new ElementContainer();
		String companyAbbvName = user.getCompany_abbv_name();
		List<Entity> entities = Entity.retrieveFromCompany(String.valueOf(user.getCompanyId()));
		if (DefaultResourceProvider.ANGULAR_HOMEPAGE && DefaultResourceProvider.ANGULAR_PRODUCTS.contains(BusinessCodes.N502_BENEFICIARYMASTER)) {
			String subDomainThemeFolder = UXUtils.getSubdomianCssThemeFolder(data, user);
			String dojoAngularLang = user.getLanguage() != null ? user.getLanguage() : "";
			Div returnDiv = new Div(UXUtils.buildAngularHomeHtml(data, subDomainThemeFolder, dojoAngularLang, true));
			return new ElementContainer(returnDiv);
		}
		// 1. Build the search Form
		buildSearchFrom(data, language, root, entities);
		// 2. Prepare the data store
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		DataStore store = new ItemFileReadStore("bankCustomerUserProfileStore",
				GET_CUSTOMER_DATA_URL
						+ "?ajaxoption="
							+ BENEFICIARY_MASTER_REQUEST_MC
							+ "&option="
							+ option);
		// 3. Prepare the headers
		List headersToExclude = new ArrayList();
		if (entities.isEmpty())
		{
			headersToExclude.add(DojoWidget.ENTITY_COLUMN);
		}
		// Display Customer Bank column only for Group customer/MultiBank customer.
		if (!GTPSecurity.isGroupCustomer(user))
		{
			headersToExclude.add(DojoWidget.BENEICIARY_MASTER_CUSTOMER_BANK_NAME_COLUMN);
		}
		// Display PAB column only if non-PAB accounts are allowed
		if (!DefaultResourceProvider.NON_PAB_ALLOWED)
		{
			headersToExclude.add(DojoWidget.BENEICIARY_MASTER_PRE_APPROVED_COLUMN);
		}
		DataGridHeader[] headers = DataGridHeaderFactory.getDataGridHeaders(
				((makerCheckerEnabled && CSFDualControlCheck.isDualControlEnabled(user))
						? DataGridHeaderFactory.CUSTOMER_BENEFICIARY_MASTER_MC
						: DataGridHeaderFactory.CUSTOMER_BENEFICIARY_MASTER),
					headersToExclude,
					language);
		// 4. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes.put(
				"caption",
					Localization.getString(language, "TABLE_CAPTION_BENEFICIARY_MASTER_LIST"));
		customAttributes.put(
				"noDataMessage",
					Localization.getString(language, "TABLE_NO_BENEFICIARY_MASTER_DATA"));
		customAttributes.put(
				"loadingMessage",
					Localization.getString(language, "TABLE_LOADING_BENEFICIARY_MASTER_DATA"));
		customAttributes.put("canSort", "misys.grid.noSortOnLastColumn");
		LOG.info("Added comparator to sort the column based on Case Insensativity");
		Map comparators = new HashMap();
		comparators
				.put(DojoWidget.BENEICIARY_MASTER_ACCOUNT_COLUMN, "misys.grid.sortCaseSensetiveColumn");
		addGridComparator(data, "bankCustomerUserProfileGrid", comparators);
		// 5. Create the grid for the given store
		EnhancedDataGrid grid = new EnhancedDataGrid("bankCustomerUserProfileGrid", store, headers,
				customAttributes);
		root.addElement(grid);
		RequestParametersSet paramsAddSet = (new RequestParametersSet())
				.add(
						new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
								BindingCodesResourceProvider.OPERATION_ADD_FEATURES))
				.add(
						new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
								BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC))
				.add(
						new RequestParameter(TechnicalResourceProvider.COMPANY,
								SecurityUtils.encodeHTML(companyAbbvName)));
		if (GTPSecurityCheck.hasPermission(
				((GTPRunData) data).getUserAcl(),
					GTPRequestActionBinder.getPermissionFromParameters(SCREEN_NAME, paramsAddSet),
					((GTPUser) data.getUser()).getEntities()))
		{
			Div actions = new Div();
			actions.setClass("widgetContainer portlet-list-screen-button");
			DojoButton addButton = new DojoButton(
					Localization.getGTPString(language, "TABLE_ADD_NEW_BENEFICIARY_MASTER"));
			A anchorAdd = AnchorBuilder.newGETAnchor(addButton, SCREEN_NAME, paramsAddSet);
			addButton.addAttribute("onClick", "location.href='" + anchorAdd.getAttribute("href") + "'");
			actions.addElement(addButton);
			root.addElement(actions);
		}
		// below method calls are to set the required for re authentication
		if (GTPSecurityCheck.isReauthenticationEnabled(true))
		{
			root.addElement(ReauthTool.getReAuthDialog(data));
			root.addElement(ReauthTool.addReAuthJSImports(data));
		}
		return root;
	}

	/**
	 * Create data for the customer data grid on json format.
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @return JSONObject org.json.JSONObject
	 */
	public JSONObject getCustomerBeneficiaryMasterMCJSON(final RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		StringBuilder query = new StringBuilder();
		String language = user.getLanguage();
		String searchEntity = data.getParameters().getString("entity");
		String searchProductType = data.getParameters().getString("product_type");
		String searchBeneficaryName = data.getParameters().getString("counterparty_name");
		String searchCustomerBank = data.getParameters().getString("customer_bank");
		String searchAccountNo = data.getParameters().getString("account_no");
		GTPCompany beneficiaryCompany = null;
		try
		{
			beneficiaryCompany = GTPSecurity.getCompany(user.getCompany_abbv_name());
		}
		catch (GTPException e)
		{
			new GTPException(data, "getCustomerBeneficiaryMasterMCJSON", e)
					.toECS(language, MSG_FEATURES_IDENTIFY_KO);
		}
		JSONObject jsonData = new JSONObject();
		try
		{
			jsonData.put("identifier", "ACCOUNT_ID");
			jsonData.put("label", DojoWidget.ENTITY_COLUMN);
			JSONArray arr = new JSONArray();
			List beneficiaryAccountList = retrieveAllBySearchCriteria(
					searchEntity,
						searchProductType,
						searchBeneficaryName,
						beneficiaryCompany,
						searchCustomerBank,
						user,searchAccountNo);

			if (makerCheckerEnabled && CSFDualControlCheck.isDualControlEnabled(user))
			{
				MakerCheckerTools.filterOnSearchCriteriaBulk(
						data,
							makerCheckerEnabled && CSFDualControlCheck.isDualControlEnabled(user),
							beneficiaryAccountList);
			}
			// parse the file as a object as this list may contain EntityFile or entityfietnx
			arr = getDisplayableList(data, beneficiaryAccountList);
			jsonData.put("items", arr);
		}
		catch (Exception e)
		{
			query = (query.length() == 0) ? query.append("??") : query;
			String error = "Change Entity (" + query.toString() + ").";
			new GTPException(data, error, e).toECS(language, LIST_ERROR_MSG);
		}
		return jsonData;
	}

	private JSONArray getDisplayableList(RunData data, List beneficiaryAccountList)
			throws JSONException, Exception
	{
		GTPUser user = (GTPUser) data.getUser();
		JSONArray jsonArray = new JSONArray();
		String language = ((GTPUser) data.getUser()).getLanguage();
		StaticAccount staticAccount = null;
		boolean isCustomer = GTPSecurity.isCustomer(data);
		boolean hasPermissions =false;
		StaticAccountTnx staticAccountTnx = null;
		for (Object accountObject : beneficiaryAccountList)
		{
			// declare the variables
			String accountId = null;
			String entityName = null;
			String productType = null;
			String beneficiaryAccount = null;
			String beneficiaryName = "";
			String preApprovedBeneficiary = "";
			String thresholdAmount = "";
			String thresholdAmountCurrency = "";
			BigDecimal thresholdAmountBigDecimal = null;
			String customerBankName = "";
			//Customization Start
			String biccode = "";
			String bankname = "";
			String threshcur = "";
			//Customization End

			boolean hasPabPermission = false;
			boolean hasRegBenPermission = false;
			boolean allowDisplay = false;
			if (GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
						PermissionsResourceProvider.PAB_BENEFICIARY_ACCESS,
						((GTPUser) data.getUser()).getEntities()))
			{
				hasPabPermission = true;
			}
			if (GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
						PermissionsResourceProvider.FT_REGULAR_BENEFICIARY_ACCESS,
						((GTPUser) data.getUser()).getEntities()))
			{
				hasRegBenPermission = true;
			}
			// convert the file object to respective files
			if (accountObject instanceof StaticAccountTnx)
			{
				staticAccountTnx = (StaticAccountTnx) accountObject;
				productType = staticAccountTnx.getProduct_type().getValue();
				String permission1 = GTPSecurityCheck.getProductPermission(
						BusinessCodes.N001_FT,
						productType,
							isCustomer);
				hasPermissions = GTPSecurityCheck.hasBeneficiaryPermission(data, productType, isCustomer, permission1);
				accountId = staticAccountTnx.getAccount_id().getStringValue();
				staticAccountTnx.getTnx_id().getValue();
				entityName = staticAccountTnx.getEntity().getValue();
				customerBankName = StringUtils
						.isEmpty(staticAccountTnx.getCustomer_bank().getStringValue()) ? ""
								: staticAccountTnx.getCustomer_bank().getStringValue();
				productType = staticAccountTnx.getProduct_type().getValue();
				beneficiaryName = SecurityUtils.encodeHTML(staticAccountTnx.getCounterparty_name().getValue());//				Customization Start
				biccode = staticAccountTnx.getBank_iso_code().getValue();
				//biccode = staticAccountTnx.getIso_code().getValue();
				bankname = staticAccountTnx.getBank_name().getValue();
				threshcur = staticAccountTnx.getCur_code().getValue();
				beneficiaryAccount = staticAccountTnx.getAccount_no().getValue();
				preApprovedBeneficiary = StringUtils.isEmpty(
						staticAccountTnx.getPre_approved().getStringValue()) ? BusinessCodes.N034_NO
								: staticAccountTnx.getPre_approved().getStringValue();
				thresholdAmount = StringUtils
						.isEmpty(staticAccountTnx.getThreshold_amt().getStringValue()) ? ""
								: staticAccountTnx.getThreshold_amt().getStringValue();
				thresholdAmountCurrency = StringUtils
						.isEmpty(staticAccountTnx.getThreshold_cur_code().getStringValue()) ? ""
								: staticAccountTnx.getThreshold_cur_code().getStringValue();
				if (StringUtils.isNotEmpty(thresholdAmount))
				{
					thresholdAmountBigDecimal = new BigDecimal(thresholdAmount);
				}
			}
			else
			{
				staticAccount = (StaticAccount) accountObject;
				productType = staticAccount.getProduct_type().getValue();
				String permission1 = GTPSecurityCheck.getProductPermission(
						BusinessCodes.N001_FT,
						productType,
							isCustomer);
				hasPermissions = GTPSecurityCheck.hasBeneficiaryPermission(data, productType, isCustomer, permission1);
				accountId = staticAccount.getAccount_id().getStringValue();
				entityName = staticAccount.getEntity().getValue();
				customerBankName = StringUtils.isEmpty(staticAccount.getCustomer_bank().getStringValue())
						? ""
						: staticAccount.getCustomer_bank().getStringValue();
				productType = staticAccount.getProduct_type().getValue();
				beneficiaryName = SecurityUtils.encodeHTML(staticAccount.getCounterparty_name().getValue());//				Customization Start
				biccode = staticAccount.getBank_iso_code().getValue();
				//biccode = staticAccount.getIso_code().getValue();
				bankname = staticAccount.getBank_name().getValue();
				threshcur = staticAccount.getCur_code().getValue();
				staticAccount.getAddress_line_1().getValue();
				beneficiaryAccount = staticAccount.getAccount_no().getValue();
				preApprovedBeneficiary = StringUtils.isEmpty(
						staticAccount.getPre_approved().getStringValue()) ? BusinessCodes.N034_NO
								: staticAccount.getPre_approved().getStringValue();
				thresholdAmount = StringUtils.isEmpty(staticAccount.getThreshold_amt().getStringValue())
						? ""
						: staticAccount.getThreshold_amt().getStringValue();
				thresholdAmountCurrency = StringUtils
						.isEmpty(staticAccount.getThreshold_cur_code().getStringValue()) ? ""
								: staticAccount.getThreshold_cur_code().getStringValue();
				if (StringUtils.isNotEmpty(thresholdAmount))
				{
					thresholdAmountBigDecimal = new BigDecimal(thresholdAmount);
				}
			}
			if (BusinessCodes.N117_TRSRY.equals(productType)) {
				 allowDisplay = true;
			}
			else if (preApprovedBeneficiary.equals("N") && hasRegBenPermission)
			{
				allowDisplay = true;
			}
			else if (preApprovedBeneficiary.equals("Y") && hasPabPermission)
			{
				allowDisplay = true;
			}
			// If non-PAB accounts are not allowed, skip if non-PAB
			if (!BusinessCodes.N117_TRSRY.equals(productType) && BusinessCodes.N034_NO.equals(preApprovedBeneficiary)
					&& !DefaultResourceProvider.NON_PAB_ALLOWED)
			{
				continue;
			}
			// build action's URLs modify actions
			int checkerId = staticAccountTnx == null ? 0
					: (staticAccountTnx.getChecker_id().getValue() == null ? 0
							: staticAccountTnx.getChecker_id().getValue());
			String statusColumn = "";
			String makerUserNameColumn = "";
			StringBuilder actions = new StringBuilder();
			if ((staticAccountTnx != null)
					&& !BusinessCodes.N004_ACKNOWLEDGED
							.equals(staticAccountTnx.getTnx_stat_code().getStringValue()))
			{
				// Raja: This means accessing the GTPUserTnx object(Tnx) from the GTPUserTnxSet
				Integer makerId = staticAccountTnx.getMaker_id().getValue();
				String tnxStatCode = staticAccountTnx.getTnx_stat_code().getValue();
				String tnxTypeCode = staticAccountTnx.getTnx_type_code().getValue();
				String tnxId = staticAccountTnx.getTnx_id().getValue();
				if (MakerCheckerTools.isMakerCheckerCompanySame(
						data,
							MakerCheckerTools.COMPANY_SAME_OPERATION,
							makerId,
							staticAccountTnx.getChecker_id().getValue()))
				{
					makerUserNameColumn = staticAccountTnx.getMakerUserName() == null ? ""
							: staticAccountTnx.getMakerUserName();
					statusColumn = MakerCheckerTools
							.getTransactionStatus(tnxTypeCode, tnxStatCode, language);
				}
				else
				{
					statusColumn = MakerCheckerTools
							.getLockedStatusMessage(data, BusinessCodes.N010_BANK);
				}
				if (makerCheckerEnabled && CSFDualControlCheck.isDualControlEnabled(user))
				{
					// add all possible Icons here
					if (allowDisplay)
					{
						// 1.1 Draft_Modify MakerCheckerTools.buildAnchor(data, operationCode,
						// optionCode, featureId, companyName, imageType, toolTip)
						A anchorModifyDraft = MakerCheckerTools.buildAnchor(
								data,
									SCREEN_NAME,
									BindingCodesResourceProvider.OPERATION_MODIFY_DRAFT_FEATURES,
									BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
									accountId,
									null,
									tnxId,
									null,
									MakerCheckerTools.ANCHOR_TYPE_EDIT,
									null);
						if ((null != anchorModifyDraft)
								&& MakerCheckerTools.isValidOperation(
										BindingCodesResourceProvider.OPERATION_MODIFY_DRAFT_FEATURES,
											tnxStatCode,
											tnxTypeCode)
									&& MakerCheckerTools.isMakerCheckerCompanySame(
											data,
												BindingCodesResourceProvider.OPERATION_MODIFY_DRAFT_FEATURES,
												makerId,
												checkerId))
						{
							actions.append(anchorModifyDraft);
						}
						// 1.2 Awaiting_Modify
						A anchorModifyAwaiting = MakerCheckerTools.buildAnchor(
								data,
									SCREEN_NAME,
									BindingCodesResourceProvider.OPERATION_MODIFY_AWAITING_FEATURES,
									BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
									accountId,
									null,
									tnxId,
									null,
									MakerCheckerTools.ANCHOR_TYPE_EDIT,
									null);
						if ((null != anchorModifyAwaiting)
								&& MakerCheckerTools.isValidOperation(
										BindingCodesResourceProvider.OPERATION_MODIFY_AWAITING_FEATURES,
											tnxStatCode,
											tnxTypeCode)
									&& MakerCheckerTools.isMakerCheckerCompanySame(
											data,
												BindingCodesResourceProvider.OPERATION_MODIFY_AWAITING_FEATURES,
												makerId,
												checkerId))
						{
							actions.append(anchorModifyAwaiting);
						}
						// 1.3 Returned_Modify
						A anchorModifyReturned = MakerCheckerTools.buildAnchor(
								data,
									SCREEN_NAME,
									BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
									BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
									accountId,
									null,
									tnxId,
									null,
									MakerCheckerTools.ANCHOR_TYPE_EDIT,
									null);
						if ((null != anchorModifyReturned)
								&& MakerCheckerTools.isValidOperation(
										BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
											tnxStatCode,
											tnxTypeCode)
									&& !MakerCheckerTools.isMakerCheckerSame(
											data,
												BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
												makerId,
												checkerId,
												tnxStatCode,
												tnxTypeCode)
									&& MakerCheckerTools.isMakerCheckerCompanySame(
											data,
												BindingCodesResourceProvider.OPERATION_MAKER_MODIFY_FEATURES,
												makerId,
												checkerId))
						{
							actions.append(anchorModifyReturned);
						}
						// 2. Cancel
						A anchorCancel = MakerCheckerTools.buildAnchor(
								data,
									SCREEN_NAME,
									BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
									BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
									accountId,
									null,
									tnxId,
									null,
									MakerCheckerTools.ANCHOR_TYPE_CANCEL,
									beneficiaryName);
						if ((null != anchorCancel)
								&& MakerCheckerTools.isValidOperation(
										BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
											tnxStatCode,
											tnxTypeCode)
									&& !MakerCheckerTools.isMakerCheckerSame(
											data,
												BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
												makerId,
												checkerId,
												tnxStatCode,
												tnxTypeCode)
									&& MakerCheckerTools.isMakerCheckerCompanySame(
											data,
												BindingCodesResourceProvider.OPERATION_CANCEL_FEATURES,
												makerId,
												checkerId))
						{
							actions.append(anchorCancel);
						}
						// 3. Approve or Reject or Return
						A anchorApproveOrRejectOrReturn = MakerCheckerTools.buildAnchor(
								data,
									SCREEN_NAME,
									BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
									BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
									accountId,
									null,
									tnxId,
									null,
									MakerCheckerTools.ANCHOR_TYPE_CHECK,
									null);
						if ((null != anchorApproveOrRejectOrReturn)
								&& MakerCheckerTools.isValidOperation(
										BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
											tnxStatCode,
											tnxTypeCode)
									&& !MakerCheckerTools.isMakerCheckerSame(
											data,
												BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
												makerId,
												checkerId,
												tnxStatCode,
												tnxTypeCode)
									&& MakerCheckerTools.isMakerCheckerCompanySame(
											data,
												BindingCodesResourceProvider.OPERATION_CHECK_FEATURES,
												makerId,
												checkerId))
						{
							actions.append(anchorApproveOrRejectOrReturn);
						}
						else
						{
							// Raja: This is because There is a Tnx record and
							// we shouldn't be giving any
							// action Icons on this record
							// It might happened because of Bank Admin created a
							// Tnx record or
							// Cust Admin created a Tnx record while dual
							// control is on.
						}
					}
				}
				else
				{
					// Raja: This is because There is a Tnx record and we
					// shouldn't be giving any
					// action Icons on this record
					// It might happened because of Bank Admin created a Tnx
					// record or
					// Cust Admin created a Tnx record while dual control is on.
				}
				// 4. Display - this Icon shows the Master details
				A anchorDisplay = MakerCheckerTools.buildAnchor(
						data,
							SCREEN_NAME,
							BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES,
							BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
							accountId,
							null,
							null,
							null,
							MakerCheckerTools.ANCHOR_TYPE_DISPLAY,
							null);
				if ((null != anchorDisplay)
						&& MakerCheckerTools.isValidOperation(
								BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES,
									tnxStatCode,
									tnxTypeCode))
				{
					actions.append(anchorDisplay);
				}
			}
			else
			{
				// This means accessing the GTPUser object (Master) Raja: add all possible Icons here
				if (allowDisplay)
				{
					// 1. Modify
					A anchorModify = MakerCheckerTools.buildAnchor(
							data,
								SCREEN_NAME,
								BindingCodesResourceProvider.OPERATION_MODIFY_FEATURES,
								BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
								accountId,
								null,
								null,
								null,
								MakerCheckerTools.ANCHOR_TYPE_EDIT,
								null);
					if (null != anchorModify)
					{
						actions.append(anchorModify);
					}
					// 2. Delete
					A anchorDelete = MakerCheckerTools.buildAnchor(
							data,
								SCREEN_NAME,
								BindingCodesResourceProvider.OPERATION_DELETE_FEATURES,
								BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
								accountId,
								null,
								null,
								null,
								MakerCheckerTools.ANCHOR_TYPE_DELETE,
								beneficiaryName);
					// If Re Authentication is enabled, add the javascript function to href (function
					// adds reauth params into page which are used at delete click.
					if ((null != anchorDelete) && GTPSecurityCheck.isReauthenticationEnabled(true))
					{
						String account_no = null;
						String product_type = null;
						if (makerCheckerEnabled)
						{
							account_no = staticAccountTnx.getAccount_no().getStringValue();
							product_type = staticAccountTnx.getProduct_type().getStringValue();
						}
						else
						{
							account_no = staticAccount.getAccount_no().getStringValue();
							product_type = staticAccount.getProduct_type().getStringValue();
						}
						StringBuilder javascriptCall = new StringBuilder();
						if (BusinessCodes.N034_YES.equals(preApprovedBeneficiary)
								|| (BusinessCodes.N034_NO.equals(preApprovedBeneficiary)
										&& DefaultResourceProvider.REAUTH_POPUP_NONPAB_FLAG == true))
						{
							javascriptCall.append("javascript:misys._config.setReAuthParams('BM','")
									.append(product_type + "','01','")
									.append(account_no + "','');");
						}
						else
						{
							javascriptCall
									.append("javascript:dijit.byId('reauth_perform').set('value','N');");
						}
						javascriptCall.append(anchorDelete.getAttribute("href"));
						anchorDelete.setHref(javascriptCall.toString());
					}
					if (null != anchorDelete)
					{
						actions.append(anchorDelete);
					}
				}
				// 3. Display
				A anchorDisplay = MakerCheckerTools.buildAnchor(
						data,
							SCREEN_NAME,
							BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES,
							BindingCodesResourceProvider.OPTION_BENEFICIARY_MASTER_MAINTENANCE_MC,
							accountId,
							null,
							null,
							null,
							MakerCheckerTools.ANCHOR_TYPE_DISPLAY,
							null);
				if (null != anchorDisplay)
				{
					actions.append(anchorDisplay);
				}
			}
			JSONObject jsonObj = new JSONObject();
			jsonObj.put("ACCOUNT_ID", accountId);
			jsonObj.put(DojoWidget.ENTITY_COLUMN, entityName);
			jsonObj.put(DojoWidget.BENEICIARY_MASTER_CUSTOMER_BANK_NAME_COLUMN, customerBankName);
			jsonObj.put(
					DojoWidget.BENEICIARY_MASTER_PRODUCT_TYPE_COLUMN,
						Localization.getDecode(language, "N117", productType));
			jsonObj.put(Localization.getGTPString(language, "BENEICIARY_MASTER_BIC_COLUMN"), biccode);
			jsonObj.put(Localization.getGTPString(language, "BENEICIARY_MASTER_BANK_NAME_COLUMN"), bankname);
			jsonObj.put(Localization.getGTPString(language, "BENEICIARY_MASTER_CUR_COLUMN"), threshcur);
			jsonObj.put(DojoWidget.BENEICIARY_MASTER_NAME_COLUMN, beneficiaryName);
			if (beneficiaryAccount == null)
			{
				jsonObj.put(
						DojoWidget.BENEICIARY_MASTER_ACCOUNT_COLUMN,
							Localization.getGTPString(language, "NOT_APPLICABLE"));
			}
			else
			{
				jsonObj.put(DojoWidget.BENEICIARY_MASTER_ACCOUNT_COLUMN, beneficiaryAccount);
			}
			// Display PAB column only if non-PAB accounts are allowed
			if (DefaultResourceProvider.NON_PAB_ALLOWED)
			{
				jsonObj.put(
						DojoWidget.BENEICIARY_MASTER_PRE_APPROVED_COLUMN,
							Localization.getDecode(language, "N034", preApprovedBeneficiary));
			}
			jsonObj.put(
					DojoWidget.BENEICIARY_MASTER_THRESHOLD_COLUMN,
						thresholdAmountCurrency
								+ " "
									+ ConvertTools.bigDecimalToAmountString(
											thresholdAmountBigDecimal,
												thresholdAmountCurrency));
			jsonObj.put(DojoWidget.MAKER_CHECKER_STATUS_COLUMN, "status");
			if (makerCheckerEnabled && CSFDualControlCheck.isDualControlEnabled(user))
			{
				jsonObj.put(DojoWidget.MAKER_CHECKER_STATUS_COLUMN, statusColumn);
				jsonObj.put(DojoWidget.MAKER_USER_COLUMN, makerUserNameColumn);
			}
			jsonObj.put(DojoWidget.ACTION_COLUMN, actions.toString());
			if(hasPermissions){
				jsonArray.put(jsonObj);	
			}
		}
		return jsonArray;
	}

	/**
	 * @param searchEntity
	 * @param searchProductType
	 * @param searchBeneficaryName
	 * @param beneficiaryCompany
	 * @param user
	 * @return
	 * @throws Exception
	 */
	private List retrieveAllBySearchCriteria(String searchEntity, String searchProductType,
			String searchBeneficaryName, GTPCompany beneficiaryCompany, String searchCustomerBank, GTPUser user, String searchAccountNo) throws Exception
	{
		List<SearchCriteria> searchCriteriaList = new ArrayList<SearchCriteria>();
		if ((searchEntity != null) && !("".equals(searchEntity)))
		{
			SearchCriteria searchEntityCriteria = new SearchCriteria();
			searchEntityCriteria.setColumnName("account.entity");
			searchEntityCriteria.setValue(searchEntity);
			searchEntityCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchEntityCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchEntityCriteria);
		}
		// Display only for MultiBank customer
		if (GTPSecurity.isGroupCustomer(user) && StringUtils.isNotEmpty(searchCustomerBank))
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
		if ((searchProductType != null) && !("".equals(searchProductType)))
		{
			SearchCriteria searchProductTypeCriteria = new SearchCriteria();
			searchProductTypeCriteria.setColumnName("account.product_type");
			searchProductTypeCriteria.setValue(searchProductType);
			searchProductTypeCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchProductTypeCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchProductTypeCriteria);
		}
		if ((searchBeneficaryName != null) && !("".equals(searchBeneficaryName)))
		{
			SearchCriteria searchBeneficiaryNameCriteria = new SearchCriteria();
			searchBeneficiaryNameCriteria.setColumnName("upper(account.counterparty_name)");
			searchBeneficiaryNameCriteria.setValue(searchBeneficaryName.toUpperCase());
			searchBeneficiaryNameCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchBeneficiaryNameCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchBeneficiaryNameCriteria);
		}
		SearchCriteria searchCompanyCriteria = new SearchCriteria();
		searchCompanyCriteria.setColumnName("account.company_id");
		if (beneficiaryCompany != null)
		{
			searchCompanyCriteria.setValue(beneficiaryCompany.getIdAsString());
		}
		searchCompanyCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_NUMBER);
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
		if (makerCheckerEnabled)
		{
			staticAccountTnxSet = new StaticAccountTnxSet();
			staticAccountTnxSet.retrieveAll(searchCriteriaList);
			beneficiaryAccountList = staticAccountTnxSet.getStaticAccountTnxList();
		}
		else
		{
			staticAccountSet = new StaticAccountSet();
			staticAccountSet.retrieveAll(searchCriteriaList);
			beneficiaryAccountList = staticAccountSet.getStaticAccountList();
		}
		return beneficiaryAccountList;
	}

	/**
	 * @param data
	 * @param language
	 * @param root
	 * @throws GTPException
	 */
	protected void buildSearchFrom(final RunData data, String language, ElementContainer root,
			List<Entity> entities) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		boolean beneficiaryNicknameEnabled = DefaultResourceProvider.BENEFICIARY_NICKNAME_ENABLED;
		// 1. Prepare the search form rows
		FormFieldRow[] searchFormRows = null;
		boolean showCustomerBankSearchRow = GTPSecurity.isGroupCustomer(user);
		int numberOfRows = showCustomerBankSearchRow? 5:4;
		if(beneficiaryNicknameEnabled){
			numberOfRows = showCustomerBankSearchRow? 6:5;
		}
		int index = 0;
		if (makerCheckerEnabled && CSFDualControlCheck.isDualControlEnabled(user))
		{
			searchFormRows = new FormFieldRow[numberOfRows+2];
		}
		else
		{
			searchFormRows = new FormFieldRow[numberOfRows];
		}
		// Last name
		if (!entities.isEmpty())
		{
			FormFieldRow entityRow = new FormFieldRow("entity",
					Localization.getGTPString(language, "ENTITY_LABEL"));
			TextBox entityName = new TextBox("entity");
			entityName.addAttribute("size", "20");
			entityName.addAttribute("maxlength", "20");
			entityName.addAttribute("hidden", "true");
			entityRow.addElement(entityName);
			searchFormRows[index++] = entityRow;
		}
		if (showCustomerBankSearchRow)
		{
			FormFieldRow customerBankRow = new FormFieldRow("customer_bank",
					Localization.getGTPString(language, "LISTDEF_CUSTOMER_BANK_LABEL"));
			TextBox customerBank = new TextBox("customer_bank");
			customerBank.addAttribute("size", "15");
			customerBank.addAttribute("maxlength", "35");
			customerBankRow.addElement(customerBank);
			searchFormRows[index++] = customerBankRow;
		}
		// First name
		FormFieldRow productTypeRow = MakerCheckerTools.getProductTypeField(data, false);
		searchFormRows[index++] = productTypeRow;
		// Beneficiary Name
		FormFieldRow beneficiaryNameRow = new FormFieldRow("counterparty_name",
				Localization.getGTPString(language, "BENEFICIARY_NAME_LABEL"));
		TextBox counterPartyName = new TextBox("counterparty_name");
		counterPartyName.addAttribute("size", "15");
		counterPartyName.addAttribute("maxlength", DefaultResourceProvider.MAXIMUM_ALLOWED_BENEFICIARY_NAME);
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

		if (makerCheckerEnabled && CSFDualControlCheck.isDualControlEnabled(user))
		{
			// filter status and actor
			List<MakerCheckerStatus> specialCases = new ArrayList<MakerCheckerStatus>();
			List<MakerCheckerStatus> excludeSpecialCases = new ArrayList<MakerCheckerStatus>();
			excludeSpecialCases.add(MakerCheckerStatus.N002_AAM);
			excludeSpecialCases.add(MakerCheckerStatus.N002_BPM);
			excludeSpecialCases.add(MakerCheckerStatus.N002_BAM);
			excludeSpecialCases.add(MakerCheckerStatus.N002_BAD);
			excludeSpecialCases.add(MakerCheckerStatus.N002_BAC);
			excludeSpecialCases.add(MakerCheckerStatus.N002_BAP);
			excludeSpecialCases.add(MakerCheckerStatus.N002_BPC);
			MakerCheckerTools.excludeSelfAdminBankSideOptions(excludeSpecialCases);
			MakerCheckerTools.buildSearchFormCommon(
					language,
						searchFormRows,
						4,
						specialCases,
						excludeSpecialCases);
		}
		// Add the search form
		root.addElement(getSearchForm(searchFormRows, BENEFICIARY_MASTER_REQUEST_MC, data, false));
	}
}

	