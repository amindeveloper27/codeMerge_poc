package com.misys.portal.openaccount.product.bk.portlets;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.Font;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Input;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.P;
import org.apache.ecs.html.Script;
import org.apache.ecs.html.Select;
import org.apache.ecs.html.Span;
import org.apache.ecs.html.TBody;
import org.apache.ecs.html.TD;
import org.apache.ecs.html.TR;
import org.apache.ecs.html.Table;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.portlets.AbstractHistoryPortlet;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ColorResourceProvider;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.ExportListTable;
import com.misys.portal.common.tools.RelativeURI;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoButton;
import com.misys.portal.common.widgets.dijit.form.Form;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.common.widgets.dojox.data.QueryReadStore;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.common.widgets.dojox.grid.EnhancedDataGrid;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.openaccount.product.baseline.util.upload.common.UploadTemplate;
import com.misys.portal.openaccount.product.ip.common.BaseLineTemplateSet;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.product.util.thread.TransactionThread;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.util.db.adapter.DBAdapter;
import com.misys.portal.client.common.resources.ClientBindingCodesResourceProvider;

/**
 * This portlet is used to display a list of Invoices.
 */
public class BulkFileListPortlet extends AbstractHistoryPortlet
{
	private static final Logger LOG = LoggerFactory.getLogger(BulkFileListPortlet.class);
	
	public static final String LISTDEF_FOLDER = "openaccount/listdef/customer/BK/";

	public static int DESCRIPTION_OF_GOODS_SIZE = 65;

	public static String SEPARATOR = " ";

	public static String POSITION_CENTER = "center";

	public static String POSITION_RIGHT = "right";

	public static String POSITION_LEFT = "left";

	// Number of lines for a line item in the lc description of goods
	public static int DESCRIPTION_OF_GOODS_FORMAT_ONE_LINE = 1;

	public static int DESCRIPTION_OF_GOODS_FORMAT_TWO_LINES = 2;

	public static int DESCRIPTION_OF_GOODS_FORMAT_FOUR_LINES = 4;

	private static String SCREEN_NAME = "";

	/**
	 * The HTTP parameter used to transmit the Baseline upload template name.
	 */
	private static final String PARAMETER_UTEMPLATE_NAME = "upload_template_name";

	private static final String TEMPLATE_REQUEST_MC = "BKTEMPLATESREQ";

	private static String GET_BK_DATA_URL = EngineContext.getContextPath()
			+ EngineContext.getServletPath()
				+ "/screen/AjaxScreen/action/BaseLineTemplateSearchAction";

	// private static final String EMPTY_STRING = "";

	/**
	 * Creates a form to maintain an existing Baseline upload template.
	 *
	 * @param data the current run data
	 * @return the HTML form
	 */
	public ElementContainer changeUploadTemplates(final RunData data)
	{

		SCREEN_NAME = data.getScreen();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = new ElementContainer();
		String TEMPLATE_TYPE = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);

		// 1. Prepare the search form rows
		FormFieldRow[] searchFormRows = new FormFieldRow[1];
		// Last name
		FormFieldRow templateNameRow = new FormFieldRow("template_name", Localization.getGTPString(
				language,
					"XSL_REPORT_TEMPLATE_NAME"));
		TextBox searchTemplateName = new TextBox(PARAMETER_UTEMPLATE_NAME);
		searchTemplateName.addAttribute("size", "15");
		searchTemplateName.addAttribute("maxlength", "15");
		templateNameRow.addElement(searchTemplateName);
		searchFormRows[0] = templateNameRow;

		// Add the search form
		root.addElement(getSearchForm(searchFormRows, TEMPLATE_REQUEST_MC, data, false));
		DataStore store = new QueryReadStore("inStore", GET_BK_DATA_URL
				+ "?ajaxoption="
					+ TEMPLATE_REQUEST_MC+"_"+TEMPLATE_TYPE);
		// 2. Prepare the headers
		DataGridHeader[] headers = new DataGridHeader[5];
		DataGridHeader templateNameHeader = new DataGridHeader("NAME", "25%", Localization.getGTPString(
				language,
					DojoWidget.NAME_COLUMN));
		headers[0] = templateNameHeader;
		headers[1] = new DataGridHeader("DESCRIPTION", "45%", Localization.getGTPString(
				language,
					DojoWidget.DESCRIPTION_COLUMN), "misys.grid.formatSimpleHTML");
		headers[2] = new DataGridHeader("RELEASE", "15%", Localization.getGTPString(
				language,
					"BK_TEMPLATE_RELEASE"), "misys.grid.formatSimpleHTML");
		headers[2].addAttribute("classes", "align-center");
		DataGridHeader actionHeader = new DataGridHeader(DojoWidget.ACTION_COLUMN, "10%", "&nbsp;",
				"misys.grid.formatHTML");
		actionHeader.addAttribute("classes", "align-center");
		headers[3] = actionHeader;

		headers[4] = new DataGridHeader("TEMPLATE_ID", "0%", "");
		headers[4].addAttribute("hidden", "true");
		// 3. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes.put(
				"caption",
					Localization.getString(language, "TABLE_CAPTION_BK_TEMPLATES_LIST"));
		customAttributes.put(
				"noDataMessage",
					Localization.getString(language, "TABLE_NO_BK_TEMPLATES_DATA"));
		customAttributes.put(
				"loadingMessage",
					Localization.getString(language, "TABLE_LOADING_BK_TEMPLATES_DATA"));
		customAttributes.put("canSort", "misys.grid.noSortOnThirdColumn");

		// 4. Create the grid for the given store
		EnhancedDataGrid grid = new EnhancedDataGrid("bkUploadTemplatesGrid", store, headers,
				customAttributes);
		root.addElement(grid);

		RequestParametersSet paramsAddSet = (new RequestParametersSet()).add(
				new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
						ClientBindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_BK))
				.add(
						new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
								BindingCodesResourceProvider.OPTION_SCRATCH + "_" + TEMPLATE_TYPE))
				.add(new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE, BusinessCodes.N001_BK));
				//.add(new RequestParameter("PRODUCT_GROUP", TEMPLATE_TYPE));

		if (GTPSecurityCheck.hasPermission(
				((GTPRunData) data).getUserAcl(),
					GTPRequestActionBinder.getPermissionFromParameters(SCREEN_NAME, paramsAddSet),
					((GTPUser) data.getUser()).getEntities()))
		{
			Div actions = new Div();
			actions.setClass("widgetContainer");
			actions.setStyle("float:right");
			DojoButton addButton = new DojoButton(Localization.getGTPString(
					language,
						"TABLE_ADD_NEW_BK_TEMPLATES"));
			A anchorAdd = AnchorBuilder.newGETAnchor(addButton, SCREEN_NAME, paramsAddSet);
			addButton.addAttribute("onClick", "location.href='" + anchorAdd.getAttribute("href") + "'");
			actions.addElement(addButton);
			root.addElement(actions);
		}

		return root;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.misys.portal.common.portlets.ListdefPortlet#getListdefRootFolder()
	 */
	public String getListdefRootFolder()
	{
		return LISTDEF_FOLDER;
	}

	/**
	 * Create data for the upload template data grid on JSON format.
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @return JSONObject org.json.JSONObject
	 */
	public JSONObject getUploadTemplateJSON(final RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		StringBuffer query = new StringBuffer();

		String language = user.getLanguage();
		String searchTemplateName = data.getParameters().getString(PARAMETER_UTEMPLATE_NAME);
		String TEMPALTE_OPTION = data.getParameters().getString("product_group");
		JSONObject jsonData = new JSONObject();
		try
		{
			RequestParametersSet paramsModifySet = (new RequestParametersSet()).add(
					new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
							ClientBindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_BK))
					.add(
							new RequestParameter(TechnicalResourceProvider.FEATURE_ID,
									TechnicalResourceProvider.NOT_NULL))
					.add(
							new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
									"MODIFY_" + TEMPALTE_OPTION ))
					.add(
							new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE,
									BusinessCodes.N001_BK))							
							.add(new RequestParameter("permission" , "no_permission"));
			
			RequestParametersSet paramsDeleteSet = new RequestParametersSet().add(
					new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
							BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_DELETE)).add(
					new RequestParameter(TechnicalResourceProvider.FEATURE_ID,
							TechnicalResourceProvider.NOT_NULL));

			RequestParametersSet paramsDisplaySet = new RequestParametersSet().add(
					new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
							BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES))
					.add(
							new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
									ClientBindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_BK))
					.add(
							new RequestParameter(TechnicalResourceProvider.FEATURE_ID,
									TechnicalResourceProvider.NOT_NULL))
					.add(
							new RequestParameter(TechnicalResourceProvider.COMPANY,
									TechnicalResourceProvider.NOT_NULL));

			boolean canModify = GTPSecurityCheck.hasPermission(
					    ((GTPRunData) data).getUserAcl(),GTPRequestActionBinder.getPermissionFromParameters(SCREEN_NAME, paramsModifySet),
						((GTPUser) data.getUser()).getEntities());
			boolean canDelete = GTPSecurityCheck.hasPermission(
					    ((GTPRunData) data).getUserAcl(),GTPRequestActionBinder.getPermissionFromParameters(SCREEN_NAME, paramsDeleteSet),
						((GTPUser) data.getUser()).getEntities());
			boolean canDisplay = GTPSecurityCheck.hasPermission(
					    ((GTPRunData) data).getUserAcl(),GTPRequestActionBinder.getPermissionFromParameters(SCREEN_NAME, paramsDisplaySet),
						((GTPUser) data.getUser()).getEntities());

			// jsonData.put("identifier", DojoWidget.BENEICIARY_MASTER_ACCOUNT_COLUMN);
			jsonData.put("identifier", "TEMPLATE_ID");
			jsonData.put("label", "template_name");
			JSONArray arr = new JSONArray();
			String[] ftTempArr;
			ftTempArr = "FP,FR,FU".split(",");
			
			if(!data.getParameters().getString("product_group").equals(""))
			{
				ftTempArr = null;
				ftTempArr = "".split("");
				ftTempArr[0] = data.getParameters().getString("product_group").toString();
			}

			for (String ftTempName : ftTempArr)
			{
				BaseLineTemplateSet baseLineTemplateSet = new BaseLineTemplateSet();
				List<UploadTemplate> uploadTemplateList = baseLineTemplateSet.getTemplatesList(
						user,
						ftTempName,
							searchTemplateName,
							BusinessCodes.N001_BK);
	
				for (UploadTemplate uploadTemplate : uploadTemplateList)
				{
					String templateId = uploadTemplate.getUpload_template_id().getStringValue();
					String templateName = uploadTemplate.getName().getStringValue();
					String templateDescription = uploadTemplate.getDescription().getStringValue();
					String templateExecutable = uploadTemplate.getExecutable().getStringValue();
					// declare the variables
					int accountId = 0;
					String entityName = null;
					// build action's URLs
					// modify actions
					IMG aModify = new IMG(ImageResourceProvider.getImage(IMG_EDIT)).setBorder(0);
					aModify.setTitle(Localization.getGTPString(language, ACTION_USER_MODIFY));
					aModify.setClass("gridItemEdit");
					paramsModifySet = (new RequestParametersSet()).add(
							new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
									ClientBindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_BK))
							.add(new RequestParameter(TechnicalResourceProvider.FEATURE_ID, templateId))
							.add(new RequestParameter(TechnicalResourceProvider.OPTION_CODE, "MODIFY_" + TEMPALTE_OPTION ))
							.add(
									new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE,
											BusinessCodes.N001_BK));
					A anchorModify = AnchorBuilder.newPOSTAnchor(aModify, SCREEN_NAME, paramsModifySet);
	
					// delete action
					IMG aDelete = new IMG(ImageResourceProvider.getImage(IMG_TRASH)).setBorder(0);
					aDelete.setTitle(Localization.getGTPString(language, "ACTION_USER_DELETE"));
					aDelete.setAlt(Localization.getGTPString(language, "ACTION_USER_DELETE"));
					paramsDeleteSet = (new RequestParametersSet()).add(
							new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
									BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_DELETE)).add(
							new RequestParameter(TechnicalResourceProvider.FEATURE_ID,
									SecurityUtils.encodeHTML(templateId)));
	
					A anchorDelete = new A().setHref(
							"javascript:misys.confirmDelete('"
									+ ConvertTools.filterString(entityName)
										+ "',"
										+ AnchorBuilder.newPOSTArguments(SCREEN_NAME, paramsDeleteSet)
										+ ')').addElement(aDelete);
	
					// display actions
					IMG aDisplay = new IMG(ImageResourceProvider.getImage(IMG_DETAILS)).setBorder(0);
					aDisplay.setTitle(Localization.getGTPString(language, ACTION_USER_DISPLAY));
	
					paramsDisplaySet = (new RequestParametersSet()).add(
							new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
									BindingCodesResourceProvider.OPERATION_DISPLAY_FEATURES))
							.add(new RequestParameter(
											TechnicalResourceProvider.OPTION_CODE,
											ClientBindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_BK))
							.add(new RequestParameter(TechnicalResourceProvider.FEATURE_ID,	templateId))
							.add(new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE,
											BusinessCodes.N001_BK))
							.add(
									new RequestParameter(TechnicalResourceProvider.COMPANY,
											SecurityUtils.encodeHTML("")));
	
					A anchorDisplay = AnchorBuilder.newPOSTAnchor(aDisplay, SCREEN_NAME, paramsDisplaySet);
	
					StringBuffer actions = new StringBuffer();
					if (canModify)
					{
						actions.append(anchorModify);
					}
					if (canDelete)
					{
						actions.append(anchorDelete);
					}
	
					if (canDisplay)
					{
						actions.append(anchorDisplay);
					}
					JSONObject jsonObj = new JSONObject();
					jsonObj.put("TEMPLATE_ID", templateId);
					jsonObj.put(DojoWidget.NAME_COLUMN, templateName);
					jsonObj.put(DojoWidget.DESCRIPTION_COLUMN, templateDescription);
					jsonObj.put("RELEASE", Localization.getDecode(language, "N034", templateExecutable));
					jsonObj.put(DojoWidget.ACTION_COLUMN, actions.toString());
					arr.put(jsonObj);
				}
			}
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

	/**
	 * File History
	 *
	 * @param data
	 * @return ElementContainer
	 */
	public ElementContainer inquiryBKHistory(RunData data)
	{
		String language = ((GTPUser) data.getUser()).getLanguage();
		String refId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		// String productCode = BusinessCodes.N001_BK; xx
		String outputFormat = data.getParameters().getString(TechnicalResourceProvider.EXPORT_LIST);

		ElementContainer root = new ElementContainer();

		// We create the URL string of the thread history
		final RelativeURI duriThreadHistory = new RelativeURI(EngineContext.getServerData());
		duriThreadHistory.setScreen(data.getScreen());
		duriThreadHistory.addQueryData(
				TechnicalResourceProvider.MODE_CODE,
					BindingCodesResourceProvider.MODE_THREAD);
		duriThreadHistory.addQueryData(
				TechnicalResourceProvider.OPERATION_CODE,
					BindingCodesResourceProvider.OPERATION_LIST_INQUIRY);
		duriThreadHistory.addQueryData(
				TechnicalResourceProvider.OPTION_CODE,
					BindingCodesResourceProvider.OPTION_HISTORY);
		duriThreadHistory.addQueryData(TechnicalResourceProvider.REFERENCE_ID, refId);

		A threadA = new A(duriThreadHistory.toString());

		threadA.addElement(Localization.getGTPString(language, "SWITCH_TO_THREADHISTORY"));

		// header
		Table tableHeader = new Table().setCellSpacing(CELLSPACING_1)
				.setCellPadding(CELLPADDING_0)
				.setBorder(BORDER_0)
				.setWidth("100%")
				.addElement(new TR().addElement(new TD().setColSpan(1).addElement(NBSP)))
				.addElement(new TR().addElement(new TD().addElement(threadA).setAlign(TD_ALIGN_RIGHT)));

		// The table containing the list of values and their headers
		Table top_table = null;
		Table list_table = null;

		Connection con = null;
		Statement stmt = null;
		StringBuffer query = new StringBuffer();

		// RESULT LIST
		// -----------

		// And we build the list
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();

			// Get DB adapter
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();

			// Prepare the list of Banks
			top_table = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_0)
					.setCellSpacing(CELLSPACING_0)
					.setBorder(BORDER_0)
					.setWidth("100%");

			list_table = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_3)
					.setCellSpacing(CELLSPACING_1)
					.setBorder(BORDER_0)
					.setWidth("100%");

			TBody list = new TBody();

			list.addElement(new TR().setBgColor(ColorResourceProvider.getResource("ROW_LIST_TITLE"))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("10%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "RELEASE_DTTM"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "TYPE"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("17%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "STATUS"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("3%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "CURCODE"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("10%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "AMOUNT"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "INP_USER"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "CTL_USER"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "RLS_USER"))
													.setStyle(FONT_SIZE_8))));

			// Create query string
			// select
			query.append("Select a.release_dttm, a.bo_release_dttm, a.tnx_type_code, a.sub_tnx_type_code, a.tnx_stat_code, a.prod_stat_code, a.tnx_id,");
			query.append(" a.tnx_amt, a.tnx_cur_code, ");
			query.append(dbAdapter.nullValue("b.last_name", "' '")).append(", ");
			query.append(dbAdapter.nullValue("b.first_name", "' '")).append(", ");
			query.append(dbAdapter.nullValue("c.last_name", "' '")).append(", ");
			query.append(dbAdapter.nullValue("c.first_name", "' '")).append(", ");
			query.append(dbAdapter.nullValue("d.last_name", "' '")).append(", ");
			query.append(dbAdapter.nullValue("d.first_name", "' '")).append(" ");
			// from
			query.append(" from (( ")
					.append(TechnicalResourceProvider.TABLE_PRODUCT_BK_TNX)
					.append("  a left outer join GTP_USER b on a.inp_user_id = b.user_id) ");
			query.append("  left outer join GTP_USER c on a.ctl_user_id = c.user_id) ");
			query.append("  left outer join GTP_USER d on a.release_user_id = d.user_id ");
			// where
			query.append(" where a.ref_id = '")
					.append(ConvertTools.prepareStringForQuery(refId))
					.append("'");
			// query.append(" and a.tnx_type_code <>
			// '").append(BusinessCodes.N002_REPORTING).append("'");
			query.append(" and   a.tnx_stat_code  = '")
					.append(BusinessCodes.N004_ACKNOWLEDGED)
					.append("'");
			query.append(" and   a.product_code  = '").append(BusinessCodes.N001_BK).append("'");

			// order by
			query.append(" order by 2 ");

			stmt = con.createStatement();
			ResultSet rset = stmt.executeQuery(dbAdapter.getQueryWithOuterJoins(query.toString()));

			int modulo = 0;
			while (rset.next())
			{
				Timestamp release_dttm = rset.getTimestamp(1);
				Timestamp bo_release_dttm = rset.getTimestamp(2);
				String tnxTypeCode = rset.getString(3);
				String subTnxTypeCode = rset.getString(4);
				String prodStatCode = rset.getString(6);
				String tnxId = rset.getString(7);
				BigDecimal tnxAmt = rset.getBigDecimal(8);
				String tnxCurCode = rset.getString(9);

				String inpUserName = NBSP;
				if (rset.getString(11) != null)
				{
					StringBuffer inpUserNameBuf = new StringBuffer();
					inpUserNameBuf.append(SecurityUtils.encodeHTML(rset.getString(11)))
							.append(NBSP)
							.append(SecurityUtils.encodeHTML(rset.getString(10)));
					inpUserName = inpUserNameBuf.toString();
				}

				String ctlUserName = NBSP;
				if (rset.getString(13) != null)
				{
					StringBuffer ctlUserNameBuf = new StringBuffer();
					ctlUserNameBuf.append(SecurityUtils.encodeHTML(rset.getString(13)))
							.append(NBSP)
							.append(SecurityUtils.encodeHTML(rset.getString(12)));
					ctlUserName = ctlUserNameBuf.toString();
				}

				String rlsUserName = NBSP;
				if (rset.getString(15) != null)
				{
					StringBuffer rlsUserNameBuf = new StringBuffer();
					rlsUserNameBuf.append(SecurityUtils.encodeHTML(rset.getString(15)))
							.append(NBSP)
							.append(SecurityUtils.encodeHTML(rset.getString(14)));
					rlsUserName = rlsUserNameBuf.toString();
				}

				String subTnxTypeCodeValue = subTnxTypeCode == null ? NBSP : Localization.getDecode(
						language,
							"N003",
							subTnxTypeCode);

				String color = (modulo == 0 ? COLOR_BG_LIST1 : COLOR_BG_LIST2);
				if (modulo == 0)
				{
					modulo = 1;
				}
				else
				{
					modulo = 0;
				}

				String optionReporting = (BusinessCodes.N002_NEW.equals(tnxTypeCode) ? BindingCodesResourceProvider.OPTION_FULL
						: BindingCodesResourceProvider.OPTION_SUMMARY);

				String amt = (ConvertTools.normalizeXML(tnxAmt, tnxCurCode, language).length() != 0 ? ConvertTools.normalizeXML(
						tnxAmt,
							tnxCurCode,
							language) : NBSP);

				Timestamp time;
				// All transactions (reporting, initiation, ...) initiated from
				// Middle Office
				if (BusinessCodes.N002_REPORTING.equals(tnxTypeCode) || (release_dttm == null))
				{
					time = bo_release_dttm;
				}
				else
				{
					time = release_dttm;
				}
				list.addElement(new TR().setBgColor(color)
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new A("javascript:misys.popup.showReporting('"
														+ optionReporting
															+ "','"
															+ BusinessCodes.N001_BK
															+ "','"
															+ ConvertTools.filterString(refId)
															+ "','"
															+ ConvertTools.filterString(tnxId)
															+ "')").addElement(new Font().addElement(
														ConvertTools.normalizeXML(time, data)).setStyle(
														FONT_SIZE_8))))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(
														Localization.getDecode(
																language,
																	"N002",
																	tnxTypeCode))
														.addElement(NBSP)
														.addElement(subTnxTypeCodeValue)
														.setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(
														Localization.getDecode(
																language,
																	"N005",
																	prodStatCode)).setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(
														SecurityUtils.encodeHTML(tnxCurCode)).setStyle(
														FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_RIGHT)
										.setNoWrap(true)
										.addElement(new Font().addElement(SecurityUtils.encodeHTML(amt)).setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(inpUserName).setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(ctlUserName).setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(rlsUserName).setStyle(FONT_SIZE_8))));
			}

			list_table.addElement(list);

			// We encapsulate the table in the surrounding table
			// to have the cross-browser framing effect
			top_table.addElement(new TBody().addElement(tableHeader).addElement(
					new TR().addElement(new TD().addElement(list_table))));

			// We create the URL string of the window to open
			RelativeURI duriReportingPopup = new RelativeURI(EngineContext.getServerData());
			duriReportingPopup.setScreen(TechnicalResourceProvider.REPORTING_POPUP_SCREEN);
			rset.close();
			stmt.close();
			stmt = null; // prevent closing twice
		}
		catch (Exception e)
		{
			query = (query.length() == 0) ? query.append("??") : query;

			GTPException gtpException = new GTPException(data,
					"Inquiry IN History -" + query.toString(), e);
			return gtpException.toECS(language, LIST_ERROR_MSG);
		}
		finally
		{
			try
			{
				if (stmt != null)
				{
					try
					{
						stmt.close();
					}
					catch (Exception ee)
					{
						LOG.error("Error closing resource");
					}
				}
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception eee)
			{
				LOG.error("Error closing resource");
			}
		}

		// And finally the table and the selectbox for the optional output
		// format
		// Create a selection for the output format
		// select list for export output format
		Select selectOutput = new Select().setName(TechnicalResourceProvider.EXPORT_LIST)
				.addElement(
						new Option(BusinessCodes.N031_EXPORT_SCREEN).addElement(NBSP).setSelected(
								BusinessCodes.N031_EXPORT_SCREEN.equals(outputFormat)))
				.addElement(
						new Option(BusinessCodes.N031_EXPORT_CSV).addElement(
								Localization.getGTPString(language, "OUTPUT_FORMAT_CSV")).setSelected(
								BusinessCodes.N031_EXPORT_CSV.equals(outputFormat)));

		StringBuffer javaScriptCmd = new StringBuffer();
		// current output format
		javaScriptCmd.append("strCurrentFormat = document.TransactionSearchForm.")
				.append(TechnicalResourceProvider.EXPORT_LIST)
				.append(".options[document.TransactionSearchForm.")
				.append(TechnicalResourceProvider.EXPORT_LIST)
				.append(".selectedIndex].value ;");
		// if output != standard screen => create filename
		javaScriptCmd.append(" if (strCurrentFormat != '")
				.append(BusinessCodes.N031_EXPORT_SCREEN)
				.append("') ")
				.append(" {document.TransactionSearchForm.action = '")
				.append(getCurrentURI(data).toString())
				.append("?filename=")
				.append(ConvertTools.filterString(refId))
				.append(".' + strCurrentFormat;}");

		selectOutput.setOnChange(javaScriptCmd.toString());

		// Add the elements to the root
		root.addElement(new Script().addElement("var strCurrentFormat = '")
				.addElement(BusinessCodes.N031_EXPORT_SCREEN)
				.addElement("';")
				.addElement("function fncExportHistory() {")
				.addElement("  if ( strCurrentFormat != '")
				.addElement(BusinessCodes.N031_EXPORT_SCREEN)
				.addElement("') ")
				.addElement(" document.TransactionSearchForm.submit(); }"));
		Table search_table = new Table();
		search_table.addElement(Localization.getGTPString(language, "OUTPUT_FORMAT") + ":" + NBSP)
				.addElement(selectOutput)
				.addElement(NBSP + NBSP)
				.addElement(
						new A("javascript:fncExportHistory()").addElement(new IMG(
								ImageResourceProvider.getImage("FORMEXPORT")).setBorder(0).setTitle("")));
		root.addElement(top_table)
				.addElement(new P())
				.addElement(new P())
				.addElement(completeForm(data, new ElementContainer(search_table)));

		// May not expire this page
		Utils.expireList(data);

		if (data.getParameters().getString(TechnicalResourceProvider.EXPORT_LIST) == null)
		{
			return root;
		}

		try
		{
			ExportListTable.exportTable(data, list_table, outputFormat);
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(
					((GTPUser) data.getUser()).getLanguage(),
						"ERROR_MSG_GLOGAL_EXPORT");
		}
		return null;
	}

	/*
	 * Format the po data to fill the lc description of goods. @param the format
	 * @param the list of the field to format
	 */
	/*
	 * private String format(int formatType, List fields) { StringBuffer result
	 * = new StringBuffer(); int size = fields.size(); int halfSize = size / 2;
	 * boolean isFirst = true; // All data in the same line if
	 * (DESCRIPTION_OF_GOODS_FORMAT_ONE_LINE == formatType) { for (Iterator iter
	 * = fields.iterator(); iter.hasNext();) { Vector fieldData = (Vector)
	 * iter.next(); // Add a separator between the field if (!isFirst) {
	 * result.append(SEPARATOR); } if (POSITION_CENTER.equals(fieldData.get(2)))
	 * { result.append(StringUtils.center( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } else if
	 * (POSITION_RIGHT.equals(fieldData.get(2))) {
	 * result.append(StringUtils.leftPad( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } else if
	 * (POSITION_LEFT.equals(fieldData.get(2))) {
	 * result.append(StringUtils.rightPad( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } isFirst = false; }
	 * result.append("\n"); } // two lines for a line item else if
	 * (DESCRIPTION_OF_GOODS_FORMAT_TWO_LINES == formatType) { int i = 0; for
	 * (Iterator iter = fields.iterator(); iter.hasNext();) { Vector fieldData =
	 * (Vector) iter.next(); if (!isFirst) { result.append(SEPARATOR); } // Add
	 * an indentation for the second line if (i == halfSize) {
	 * result.append("\n").append(" "); } if
	 * (POSITION_CENTER.equals(fieldData.get(2))) {
	 * result.append(StringUtils.center( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } else if
	 * (POSITION_RIGHT.equals(fieldData.get(2))) {
	 * result.append(StringUtils.leftPad( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } else if
	 * (POSITION_LEFT.equals(fieldData.get(2))) {
	 * result.append(StringUtils.rightPad( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } isFirst = false; i++; }
	 * result.append("\n"); } else // DESCRIPTION_OF_GOODS_FORMAT_FOUR_LINES
	 * case, four lines for a line item { int i = 0; for (Iterator iter =
	 * fields.iterator(); iter.hasNext();) { Vector fieldData = (Vector)
	 * iter.next(); // Add a sperator if (i > halfSize && i < size - 1) {
	 * result.append(SEPARATOR); } if (POSITION_CENTER.equals(fieldData.get(2)))
	 * { result.append(StringUtils.center( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } else if
	 * (POSITION_RIGHT.equals(fieldData.get(2))) {
	 * result.append(StringUtils.leftPad( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } else if
	 * (POSITION_LEFT.equals(fieldData.get(2))) {
	 * result.append(StringUtils.rightPad( (String) fieldData.get(0), ((Integer)
	 * fieldData.get(1)).intValue(), " ")); } isFirst = false; if (i < halfSize)
	 * { result.append("\n"); } i++; } result.append("\n"); } return
	 * result.toString(); }
	 */
	/**
	 * Existing PO to access history.
	 *
	 * @param data
	 * @return ElementContainer
	 */
	/*
	 * public ElementContainer initiatePOFolderFromScratch(RunData data) { try {
	 * ElementContainer result = new ElementContainer(); String listRef =
	 * data.getParameters().getString("list_keys"); if(listRef != null) {
	 * PoolBrokerService.beginTransaction(); StringField mark = new
	 * StringField("Y"); mark.setName("registered"); URLListKeys keys = new
	 * URLListKeys(listRef); for (int i=0; i<keys.size();i++) { String refId=
	 * keys.getRef_id(i); String tnxId= keys.getTnx_id(i); PurchaseOrderFile
	 * po_tnx = new PurchaseOrderFile(); po_tnx.retrieveFileFromTnx(refId,
	 * tnxId); po_tnx.getProduct().getObjectData().addField("registered", mark);
	 * MasterPurchaseOrderFile po_master = new MasterPurchaseOrderFile();
	 * po_master.retrieveFileFromExisting(refId);
	 * po_master.getProduct().getObjectData().addField("registered", mark); //
	 * Generate PO Advise if receiver exist as company String receiver =
	 * po_tnx.getReceiver().getAbbv_name(); if (receiver != null &&
	 * GTPSecurity.companyExists(receiver)) { GTPCompany company =
	 * GTPSecurity.getCompany(receiver); TransactionProductFile po_advise_tnx =
	 * new SellOrderFile(data, po_tnx, company);
	 * po_advise_tnx.setMainBank(po_tnx.getMainBank()); MasterProductFile
	 * po_advise_master = ProductFactory.newMasterProductFile(po_advise_tnx);
	 * po_advise_tnx.save(); po_advise_master.save(); StringField sorefId = new
	 * StringField(po_advice_tnx.getRef_id()); sorefId.setName("so_ref_id");
	 * sorefId.setTransactionOnly(false);
	 * po_tnx.getProduct().getObjectData().addField("so_ref_id", sorefId);
	 * po_master.getProduct().getObjectData().addField("so_ref_id", sorefId); }
	 * po_tnx.save(); po_master.save(); } PoolBrokerService.commitTransaction();
	 * } String defFileName = "inquiryPO2Folder"; ListDef list = new ListDef(
	 * PortalResources.getResource( LISTDEF_FOLDER + defFileName +
	 * LISTDEF_EXT)); if(listRef != null) { result.addElement("The following
	 * references have been registered successfully:"); }
	 * result.addElement((ElementContainer)list.execute(data)); return result; }
	 * catch (Exception e) { try { PoolBrokerService.rollbackTransaction(); }
	 * catch (Exception ee) { // } GTPException gtpException = new
	 * GTPException(data, "initiatePOFolderFromScratch List", e); return
	 * gtpException.toECS(((GTPUser)data.getUser()).getLanguage(),
	 * LIST_ERROR_MSG); } }
	 */

	/**
	 * File history by thread
	 *
	 * @param data
	 * @return
	 */
	public ElementContainer inquiryBKThreadHistory(RunData data)
	{
		final String language = ((GTPUser) data.getUser()).getLanguage();
		final String refId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		final String productCode = BusinessCodes.N001_BK;
		final String outputFormat = data.getParameters()
				.getString(TechnicalResourceProvider.EXPORT_LIST);

		// The main element which will be returned to the caller
		ElementContainer root = new ElementContainer();

		// We create the URL string of the thread history
		final RelativeURI duriThreadHistory = new RelativeURI(EngineContext.getServerData());
		duriThreadHistory.setScreen(data.getScreen());
		duriThreadHistory.addQueryData(
				TechnicalResourceProvider.OPERATION_CODE,
					BindingCodesResourceProvider.OPERATION_LIST_INQUIRY);
		duriThreadHistory.addQueryData(
				TechnicalResourceProvider.OPTION_CODE,
					BindingCodesResourceProvider.OPTION_HISTORY);
		duriThreadHistory.addQueryData(TechnicalResourceProvider.REFERENCE_ID, refId);

		A threadA = new A(duriThreadHistory.toString());

		threadA.addElement(Localization.getGTPString(language, "SWITCH_TO_STANDARDHISTORY"));

		// header
		Table tableHeader = new Table().setCellSpacing(CELLSPACING_1)
				.setCellPadding(CELLPADDING_0)
				.setBorder(BORDER_0)
				.setWidth("100%")
				.addElement(new TR().addElement(new TD().setColSpan(1).addElement(NBSP)))
				.addElement(new TR().addElement(new TD().addElement(threadA).setAlign(TD_ALIGN_RIGHT)));

		// The table containing the list of values and their headers
		Table top_table = null;
		Table list_table = null;

		Connection con = null;
		Statement stmt = null;
		StringBuffer query = new StringBuffer();

		// RESULT LIST
		// -----------

		// And we build the list
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();

			// Get DB adapter
			final DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();

			// Prepare the list of Banks
			top_table = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_0)
					.setCellSpacing(CELLSPACING_0)
					.setBorder(BORDER_0)
					.setWidth("100%");

			list_table = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_3)
					.setCellSpacing(CELLSPACING_1)
					.setBorder(BORDER_0)
					.setWidth("100%");

			final TBody list = new TBody();

			list.addElement(new TR().setBgColor(COLOR_ROW_LIST_TITLE)
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "RELEASE_DTTM"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("10%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "TYPE"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("10%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "STATUS"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("5%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "CURCODE"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("10%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "AMOUNT"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "INP_USER"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "CTL_USER"))
													.setStyle(FONT_SIZE_8)))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("20%")
									.setNoWrap(true)
									.addElement(
											new Font().addElement(
													Localization.getGTPString(language, "RLS_USER"))
													.setStyle(FONT_SIZE_8))));

			// Create a new string buffer for the common where clause
			final StringBuffer whereClause = new StringBuffer();
			final String liabAmtLabel = ProductFactory.getTnxLiabAmtName(productCode) == null ? "null"
					: "a." + ProductFactory.getTnxLiabAmtName(productCode);
			final String curCodeLabel = ProductFactory.getTnxCurCodeName(productCode) == null ? "null"
					: "a." + ProductFactory.getTnxCurCodeName(productCode);

			String companyLabel = ProductFactory.getCustomerName(productCode) != null ? "a."
					+ ProductFactory.getCustomerName(productCode) : "null";
			String counterpartyLabel = ProductFactory.getCounterpartyName(productCode) != null ? "a."
					+ ProductFactory.getCounterpartyName(productCode) : "null";

			whereClause.append(" where a.ref_id = '")
					.append(ConvertTools.prepareStringForQuery(refId))
					.append("' ");
			// and product is controlled or acknowledged
			whereClause.append("  and a.tnx_stat_code  = '")
					.append(BusinessCodes.N004_ACKNOWLEDGED)
					.append("'");
			whereClause.append(" and a.product_code ='")
					.append(ConvertTools.prepareStringForQuery(productCode))
					.append("'");

			//
			// Create a second string buffer for the common selection of columns
			// and common tables
			//
			final StringBuffer selectColumns = new StringBuffer();
			// select
			selectColumns.append(" Select a.release_dttm, a.bo_release_dttm, a.tnx_type_code, a.tnx_stat_code, a.prod_stat_code, ");
			selectColumns.append(" a.tnx_amt, a.tnx_cur_code, a.sub_tnx_type_code, a.tnx_id,");
			selectColumns.append(dbAdapter.nullValue("b.last_name", "' '")).append(", ");
			selectColumns.append(dbAdapter.nullValue("b.first_name", "' '")).append(", ");
			selectColumns.append(dbAdapter.nullValue("c.last_name", "' '")).append(", ");
			selectColumns.append(dbAdapter.nullValue("c.first_name", "' '")).append(", ");
			selectColumns.append(dbAdapter.nullValue("d.last_name", "' '")).append(", ");
			selectColumns.append(dbAdapter.nullValue("d.first_name", "' '")).append(" ");
			selectColumns.append(",").append(liabAmtLabel);
			selectColumns.append(",").append(curCodeLabel);
			selectColumns.append(", a.cust_ref_id, a.entity, a.bo_ref_id");
			selectColumns.append(",").append(companyLabel);
			selectColumns.append(",").append(counterpartyLabel);
			selectColumns.append(",").append("cross_ref.tnx_id");

			//
			// Build query
			//
			// select
			query.append(selectColumns.toString());
			// from
			query.append(" from (((( ");
			query.append(ProductFactory.getTransactionTableName(productCode)).append(" a ");
			// cross reference
			query.append(" left outer join ")
					.append(TechnicalResourceProvider.TABLE_PRODUCT_CROSS_REFERENCE_TNX)
					.append(
							" cross_ref on a.product_code = cross_ref.child_product_code and a.ref_id = cross_ref.child_ref_id and a.tnx_id = cross_ref.child_tnx_id and cross_ref.type_code = '01') ");
			// user
			query.append(" left outer join ")
					.append(TechnicalResourceProvider.TABLE_USER)
					.append(" b on a.inp_user_id = b.user_id) ");
			query.append(" left outer join ")
					.append(TechnicalResourceProvider.TABLE_USER)
					.append(" c on a.ctl_user_id = c.user_id) ");
			query.append(" left outer join ")
					.append(TechnicalResourceProvider.TABLE_USER)
					.append(" d on a.release_user_id = d.user_id) ");

			// where
			query.append(whereClause.toString());

			// order by
			query.append(" order by 2 ");

			stmt = con.createStatement();
			final ResultSet rset = stmt.executeQuery(dbAdapter.getQueryWithOuterJoins(query.toString()));

			HashMap rows = new HashMap();
			// ArrayList tnxList = new ArrayList();
			TransactionThread rootThread = new TransactionThread("root");
			while (rset.next())
			{
				// final Timestamp release_dttm = rset.getTimestamp(1);
				final Timestamp bo_release_dttm = rset.getTimestamp(2);
				final String tnxTypeCode = rset.getString(3);
				final String prodStatCode = rset.getString(5);
				final BigDecimal tnxAmt = rset.getBigDecimal(6);
				final String tnxCurCode = rset.getString(7);
				final String subTnxTypeCode = rset.getString(8);
				final String tnxId = rset.getString(9);
				final String fatherId = rset.getString(23);

				final String inputUser = SecurityUtils.encodeHTML(rset.getString(10))
						+ NBSP
							+ SecurityUtils.encodeHTML(rset.getString(11));
				final String controlUser = SecurityUtils.encodeHTML(rset.getString(12))
						+ NBSP
							+ SecurityUtils.encodeHTML(rset.getString(13));
				final String releaseUser = SecurityUtils.encodeHTML(rset.getString(14))
						+ NBSP
							+ SecurityUtils.encodeHTML(rset.getString(15));

				final String subTnxTypeCodeValue = subTnxTypeCode != null ? Localization.getDecode(
						language,
							"N003",
							subTnxTypeCode) : NBSP;

				Timestamp date = bo_release_dttm;

				final String optionReporting = BusinessCodes.N002_NEW.equals(tnxTypeCode) ? BindingCodesResourceProvider.OPTION_FULL
						: BindingCodesResourceProvider.OPTION_SUMMARY;

				final String amt = tnxAmt != null ? ConvertTools.normalizeXML(
						tnxAmt,
							tnxCurCode,
							((GTPUser) data.getUser()).getLanguage()) : NBSP;

				ArrayList cells = new ArrayList();
				cells.add(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setNoWrap(true)
						.addElement(
								new Span().addElement(new A("javascript:misys.popup.showReporting('"
										+ optionReporting
											+ "','"
											+ productCode
											+ "','"
											+ ConvertTools.filterString(refId)
											+ "','"
											+ ConvertTools.filterString(tnxId)
											+ "')").addElement(new Font().addElement(
										ConvertTools.normalizeXML(date, data)).setStyle(FONT_SIZE_8)))));
				cells.add(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setNoWrap(true)
						.addElement(
								new Font().addElement(Localization.getDecode(
										language,
											"N002",
											tnxTypeCode)))
						.addElement(NBSP)
						.addElement(subTnxTypeCodeValue)
						.setStyle(FONT_SIZE_8));
				cells.add(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setNoWrap(true)
						.addElement(
								new Font().addElement(Localization.getDecode(
										language,
											"N005",
											prodStatCode)))
						.setStyle(FONT_SIZE_8));
				cells.add(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setNoWrap(true)
						.addElement(
								new Font().addElement(SecurityUtils.encodeHTML(tnxCurCode)).setStyle(
										FONT_SIZE_8)));
				cells.add(new TD().setAlign(TD_ALIGN_RIGHT)
						.setNoWrap(true)
						.addElement(new Font().addElement(SecurityUtils.encodeHTML(amt)).setStyle(FONT_SIZE_8)));
				cells.add(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setNoWrap(true)
						.addElement(new Font().addElement(inputUser).setStyle(FONT_SIZE_8)));
				cells.add(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setNoWrap(true)
						.addElement(new Font().addElement(controlUser).setStyle(FONT_SIZE_8)));
				cells.add(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setNoWrap(true)
						.addElement(new Font().addElement(releaseUser).setStyle(FONT_SIZE_8)));

				rows.put(tnxId, cells);
				TransactionThread thread = new TransactionThread(tnxId);
				thread.setAge(bo_release_dttm);
				thread.setFatherName(fatherId);
				TransactionThread result = rootThread.insertMember(thread);

				if (result == null)
				{
					rootThread.getChildren().add(thread);
				}
			}

			// Last loop for display
			int modulo = 0;
			List t_list = new ArrayList();
			rootThread.elements(t_list);
			for (Iterator ite = t_list.iterator(); ite.hasNext();)
			{
				TransactionThread thread = (TransactionThread) ite.next();
				if ("root".equals(thread.getName()))
				{
					continue;
				}

				final String color = modulo == 0 ? ColorResourceProvider.getBackGroundList1()
						: ColorResourceProvider.getBackGroundList2();
				if (modulo == 0)
				{
					modulo = 1;
				}
				else
				{
					modulo = 0;
				}

				List cells = (List) rows.get(thread.getName());

				TR row = new TR().setBgColor(color);
				boolean isFirstCell = true;
				for (Iterator ite3 = cells.iterator(); ite3.hasNext();)
				{
					TD td = (TD) ite3.next();
					if (isFirstCell)
					{
						String f_cell_content = td.elements().nextElement().toString();
						StringBuffer offset = new StringBuffer(NBSP);
						for (int i = 0; i < thread.getDepth(); i++)
						{
							offset.append(NBSP + NBSP + NBSP);
						}
						td = new TD().addElement(offset.toString());
						if (thread.getDepth() > 0)
						{
							td.addElement(new IMG(ImageResourceProvider.getImage("THEAD_ARROW_IMAGE")))
									.addElement(NBSP);
						}
						td.addElement(f_cell_content);
						isFirstCell = false;
					}

					row.addElement(td);
				}

				list.addElement(row);

			}

			list_table.addElement(list);

			// We encapsulate the table in the surrounding table
			// to have the cross-browser framing effect
			top_table.addElement(new TBody().addElement(
					new TR(new TD(tableHeader).setBgColor(ColorResourceProvider.getBackGroundColor())))
					.addElement(new TR().addElement(new TD().addElement(list_table))));

			// We create the URL string of the window to open
			final RelativeURI duriReportingPopup = new RelativeURI(EngineContext.getServerData());
			duriReportingPopup.setScreen(TechnicalResourceProvider.REPORTING_POPUP_SCREEN);
			rset.close();
			stmt.close();
			stmt = null; // prevent closing twice
		}
		catch (final Exception e)
		{
			query = (query.length() == 0) ? query.append("??") : query;

			final GTPException gtpException = new GTPException(data, "Middle Office History List"
					+ query.toString(), e);
			return gtpException.toECS(language, "ERROR_MSG_GLOGAL_LIST");
		}
		finally
		{
			try
			{
				if (stmt != null)
				{
					try
					{
						stmt.close();
					}
					catch (final Exception ee)
					{
						LOG.error( "Error closing resource");
					}
				}
				PoolBrokerService.releaseConnection(con);
			}
			catch (final Exception eee)
			{
				LOG.error( "Error closing resource");
			}

		}

		// And finally the table and the selectbox for the optional output
		// format
		// Create a selection for the output format
		// select list for export output format
		final Select selectOutput = new Select().setName(TechnicalResourceProvider.EXPORT_LIST)
				.addElement(
						new Option(BusinessCodes.N031_EXPORT_SCREEN).addElement(NBSP).setSelected(
								BusinessCodes.N031_EXPORT_SCREEN.equals(outputFormat)))
				.addElement(
						new Option(BusinessCodes.N031_EXPORT_CSV).addElement(
								Localization.getGTPString(language, "OUTPUT_FORMAT_CSV")).setSelected(
								BusinessCodes.N031_EXPORT_CSV.equals(outputFormat)));

		final StringBuffer javaScriptCmd = new StringBuffer();
		// current output format
		javaScriptCmd.append("strCurrentFormat = document.TransactionSearchForm.")
				.append(TechnicalResourceProvider.EXPORT_LIST)
				.append(".options[document.TransactionSearchForm.")
				.append(TechnicalResourceProvider.EXPORT_LIST)
				.append(".selectedIndex].value ;");
		// if output != standard screen => create filename
		javaScriptCmd.append(" if (strCurrentFormat != '")
				.append(BusinessCodes.N031_EXPORT_SCREEN)
				.append("') ")
				.append(" {document.TransactionSearchForm.action = '")
				.append(getCurrentURI(data).toString())
				.append("?filename=")
				.append(ConvertTools.filterString(refId))
				.append(".' + strCurrentFormat;}");

		selectOutput.setOnChange(javaScriptCmd.toString());

		// Add the elements to the root
		root.addElement(new Script().addElement("var strCurrentFormat = '")
				.addElement(BusinessCodes.N031_EXPORT_SCREEN)
				.addElement("';")
				.addElement("function fncExportHistory() {")
				.addElement("  if ( strCurrentFormat != '")
				.addElement(BusinessCodes.N031_EXPORT_SCREEN)
				.addElement("') ")
				.addElement(" document.TransactionSearchForm.submit(); }"));
		final Table search_table = new Table();
		search_table.addElement(Localization.getGTPString(language, "OUTPUT_FORMAT") + ":&nbsp;")
				.addElement(selectOutput)
				.addElement("&nbsp;&nbsp;")
				.addElement(
						new A("javascript:fncExportHistory()").addElement(new IMG(
								ImageResourceProvider.getImage("FORMEXPORT")).setBorder(0).setTitle("")));
		root.addElement(top_table)
				.addElement(new P())
				.addElement(new P())
				.addElement(completeForm(data, new ElementContainer(search_table)));

		// May not expire this page
		Utils.expireList(data);

		if (data.getParameters().getString(TechnicalResourceProvider.EXPORT_LIST) == null)
		{
			return root;
		}

		try
		{
			ExportListTable.exportTable(data, list_table, outputFormat);
		}
		catch (final GTPException gtpException)
		{
			return gtpException.toECS(
					((GTPUser) data.getUser()).getLanguage(),
						"ERROR_MSG_GLOGAL_EXPORT");
		}
		return null;

	}

	/**
	 * List of discrepant without response.
	 *
	 * @param data
	 * @return ElementContainer
	 */
	public ElementContainer openExistingBKDiscrepantList(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		// The main element which will be returned to the caller
		ElementContainer root = new ElementContainer();

		// The form for the search criteria
		Form search_form = null;
		Table search_table = null;

		// The table containing the list of values and their headers
		Table top_table = null;
		Table list_table = null;

		Connection con = null;
		Statement stmt = null;
		ResultSet rset = null;
		StringBuffer query = new StringBuffer();

		String language = user.getLanguage();

		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String tnxType = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);

		String orderCol = data.getParameters().getString(TechnicalResourceProvider.ORDER_COLUMN);
		String orderType = data.getParameters().getString(TechnicalResourceProvider.ORDER_TYPE);

		String searchRefId = data.getParameters().getString("ref_id");
		String searchSellerName = data.getParameters().getString("seller_name");
		String searchCurCode = data.getParameters().getString("tnx_cur_code");
		String searchEntity = data.getParameters().getString("entity");

		// SEARCH FORM
		// -----------

		// We first build the table which will contain the search form input
		// fields:
		search_table = new Table().setCellSpacing(CELLSPACING_0)
				.setCellPadding(CELLPADDING_0)
				.setBorder(CELLSPACING_0);
		if (JetspeedResources.getBoolean(ListDef.SHOW_HINT, true))
		{
			search_table.addElement(new TR().addElement(new TD().addElement(NBSP))).addElement(
					new TR().addElement(new TD().setColSpan(2)
							.addElement(
									new Font().addElement(
											Localization.getGTPString(language, "LIST_HELP_SDATA"))
											.setStyle(FONT_SIZE_8))));
		}
		search_table.addElement(new TR().addElement(new TD().addElement(NBSP))).addElement(
				new TR().addElement(
						new TD().setNoWrap(true).addElement(
								Localization.getGTPString(language, "REFERENCEID") + ":&nbsp;"))
						.addElement(
								new TD().addElement(new Input().setName("ref_id")
										.setSize(12)
										.setMaxlength(12)
										.setValue(searchRefId != null ? searchRefId : ""))));
		if (((GTPUser) data.getUser()).hasEntities())
		{
			search_table.addElement(new TR().addElement(
					new TD().setNoWrap(true).addElement(
							Localization.getGTPString(language, "ENTITY") + ":&nbsp;")).addElement(
					new TD().addElement(new Input().setName("entity")
							.setSize(12)
							.setMaxlength(12)
							.setValue(searchEntity != null ? searchEntity : ""))));
		}
		search_table.addElement(
				new TR().addElement(
						new TD().setNoWrap(true).addElement(
								Localization.getGTPString(language, "SELLER_NAME") + ":&nbsp;"))
						.addElement(
								new TD().addElement(new Input().setName("seller_name")
										.setSize(35)
										.setMaxlength(35)
										.setValue(
												searchSellerName != null ? SecurityUtils.encodeHTML(searchSellerName)
														: ""))))
				.addElement(
						new TR().addElement(
								new TD().setNoWrap(true).addElement(
										Localization.getGTPString(language, "CURCODE") + ":&nbsp;"))
								.addElement(
										new TD().addElement(new Input().setName("tnx_cur_code")
												.setSize(3)
												.setMaxlength(3)
												.setValue(
														searchCurCode != null ? SecurityUtils.encodeHTML(searchCurCode)
																: ""))))
				.addElement(new TR().addElement(new TD().addElement(NBSP)))
				.addElement(
						new TR().addElement(new TD().setColSpan(2)
								.addElement(
										new Input().setName("SUBMIT")
												.setType("SUBMIT")
												.setValue(
														Localization.getGTPString(
																language,
																	"ACTION_USER_SEARCH")))));

		search_form = completeForm(data, new ElementContainer(search_table));

		// RESULT LIST
		// -----------

		// And we build the list
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();

			// Get DB adapter
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();

			// Prepare the list of Banks
			top_table = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_0)
					.setCellSpacing(CELLSPACING_0)
					.setBorder(CELLSPACING_0)
					.setWidth("100%");

			list_table = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_3)
					.setCellSpacing(CELLSPACING_1)
					.setBorder(CELLSPACING_0)
					.setWidth("100%");

			TBody list = new TBody();

			// Define the anchors of each line
			IMG imageUp = new IMG(ImageResourceProvider.getImage(IMG_UP)).setBorder(0);
			imageUp.setTitle(Localization.getGTPString(language, "SORT_ASC"));
			IMG imageDown = new IMG(ImageResourceProvider.getImage(IMG_DOWN)).setBorder(0);
			imageDown.setTitle(Localization.getGTPString(language, "SORT_DESC"));

			A anchorRefIdAsc = buildAnchorSort("", data, "1", "asc").addElement(imageUp);
			A anchorRefIdDesc = buildAnchorSort("", data, "1", "desc").addElement(imageDown);

			A anchorSellerNameAsc = buildAnchorSort("", data, "3", "asc").addElement(imageUp);
			A anchorSellerNameDesc = buildAnchorSort("", data, "3", "desc").addElement(imageDown);

			A anchorCurCodeAsc = buildAnchorSort("", data, "4", "asc").addElement(imageUp);
			A anchorCurCodeDesc = buildAnchorSort("", data, "4", "desc").addElement(imageDown);

			A anchorAmtAsc = buildAnchorSort("", data, "5", "asc").addElement(imageUp);
			A anchorAmtDesc = buildAnchorSort("", data, "5", "desc").addElement(imageDown);

			A anchorIssDateAsc = buildAnchorSort("", data, "6", "asc").addElement(imageUp);
			A anchorIssDateDesc = buildAnchorSort("", data, "6", "desc").addElement(imageDown);

			A anchorEntityAsc = buildAnchorSort("", data, "7", "asc").addElement(imageUp);
			A anchorEntityDesc = buildAnchorSort("", data, "7", "desc").addElement(imageDown);

			TR titleRow = new TR().setBgColor(ColorResourceProvider.getResource("ROW_LIST_TITLE"))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("5%")
									.setNoWrap(true)
									.addElement(anchorRefIdAsc)
									.addElement(
											new Font().addElement(
													NBSP
															+ Localization.getGTPString(
																	language,
																		"REFERENCEID") + NBSP).setStyle(
													FONT_SIZE_8))
									.addElement(anchorRefIdDesc));
			if (((GTPUser) data.getUser()).hasEntities())
			{
				titleRow.addElement(new TD().setAlign(TD_ALIGN_MIDDLE)
						.setWidth("20%")
						.setNoWrap(true)
						.addElement(anchorEntityAsc)
						.addElement(
								new Font().addElement(
										NBSP + Localization.getGTPString(language, "ENTITY") + NBSP)
										.setStyle(FONT_SIZE_8))
						.addElement(anchorEntityDesc));
			}
			titleRow.addElement(
					new TD().setAlign(TD_ALIGN_MIDDLE)
							.setWidth("20%")
							.setNoWrap(true)
							.addElement(anchorSellerNameAsc)
							.addElement(
									new Font().addElement(
											NBSP
													+ Localization.getGTPString(language, "SELLER_NAME")
														+ NBSP).setStyle(FONT_SIZE_8))
							.addElement(anchorSellerNameDesc))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("5%")
									.setNoWrap(true)
									.addElement(anchorCurCodeAsc)
									.addElement(
											new Font().addElement(
													NBSP
															+ Localization.getGTPString(
																	language,
																		"CURCODE") + NBSP).setStyle(
													FONT_SIZE_8))
									.addElement(anchorCurCodeDesc))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("10%")
									.setNoWrap(true)
									.addElement(anchorAmtAsc)
									.addElement(
											new Font().addElement(
													NBSP
															+ Localization.getGTPString(
																	language,
																		"AMOUNT") + NBSP).setStyle(
													FONT_SIZE_8))
									.addElement(anchorAmtDesc))
					.addElement(
							new TD().setAlign(TD_ALIGN_MIDDLE)
									.setWidth("10%")
									.setNoWrap(true)
									.addElement(anchorIssDateAsc)
									.addElement(
											new Font().addElement(
													NBSP
															+ Localization.getGTPString(
																	language,
																		"ISS_DATE") + NBSP).setStyle(
													FONT_SIZE_8))
									.addElement(anchorIssDateDesc));

			list.addElement(titleRow);

			// Create query string
			query = new StringBuffer();
			// select
			query.append("Select a.ref_id, a.tnx_id, a.seller_name, ");
			query.append(" a.tnx_cur_code, a.tnx_amt, a.iss_date, a.entity ");
			// from
			query.append(" from ").append(TechnicalResourceProvider.TABLE_PRODUCT_BK_TNX).append(" a ");
			// where
			// Add the where clause on the companyId
			// An exception will be returned if no company is found...
			query.append(" where a.company_id = ");
			query.append(user.getCompanyId());
			// and entities
			query.append(" and (a.entity is null ");
			if (user.hasEntities())
			{
				boolean isFirst = true;
				query.append(" or a.entity in ( ");
				for (Iterator ite = user.getEntities().iterator(); ite.hasNext();)
				{
					if (!isFirst)
					{
						query.append(",");
					}
					query.append("'")
							.append(
									ConvertTools.prepareStringForQuery(((Entity) ite.next()).getAbbv_name()
											.getValue()))
							.append("'");
					isFirst = false;
				}
				query.append(") ");
			}
			query.append(")");

			query.append(" and a.product_code = '").append(BusinessCodes.N001_BK).append("'");
			query.append(" and (a.prod_stat_code ='").append(BusinessCodes.N005_DISCREPANT).append("'");
			query.append(" or a.prod_stat_code ='").append(BusinessCodes.N005_UTILIZED).append("')");

			// send by bank
			query.append(" and a.tnx_stat_code ='").append(BusinessCodes.N004_ACKNOWLEDGED).append("'");

			// and no response has been initiated by the customer (or rejected).
			query.append(" and a.tnx_id not in (");
			query.append("Select distinct ")
					.append(dbAdapter.nullValue("ORG_TNX_ID", "'null'"))
					.append(" ");
			// from
			query.append(" from ")
					.append(TechnicalResourceProvider.TABLE_PRODUCT_BK_TNX)
					.append(" product ");
			// where
			// Add the where clause on the companyId
			query.append(" where product.company_id = ").append(user.getCompanyId());
			query.append(" and product.ref_id = a.ref_id");
			query.append(" and product.product_code = '").append(BusinessCodes.N001_BK).append("'");
			// the response is pending or is returned by the bank without being
			// rejected
			query.append(" and ( (product.tnx_stat_code ='")
					.append(BusinessCodes.N004_ACKNOWLEDGED)
					.append("'");
			query.append("        and product.prod_stat_code <> '")
					.append(BusinessCodes.N005_REJECTED)
					.append("')");
			query.append("     or (product.tnx_stat_code <>'")
					.append(BusinessCodes.N004_ACKNOWLEDGED)
					.append("'))");
			// where clause on gtp_product_object_data
			query.append(" ) ");

			// We check if there are some additional parameters (inherited from
			// the search form)
			if ((searchRefId != null) && !("".equals(searchRefId)))
			{
				query.append(" and UPPER(a.ref_id) like '");
				query.append(ConvertTools.prepareStringForQuery(searchRefId.replace('*', '%')
						.toUpperCase()));
				query.append("%' ");
			}
			if ((searchEntity != null) && !("".equals(searchEntity)))
			{
				query.append(" and UPPER(a.entity) like '");
				query.append(ConvertTools.prepareStringForQuery(searchEntity.replace('*', '%')
						.toUpperCase()));
				query.append("%' ");
			}
			if ((searchSellerName != null) && !("".equals(searchSellerName)))
			{
				query.append(" and UPPER(a.seller_name) like '");
				query.append(ConvertTools.prepareStringForQuery(searchSellerName.replace('*', '%')
						.toUpperCase()));
				query.append("%' ");
			}
			if ((searchCurCode != null) && !("".equals(searchCurCode)))
			{
				query.append(" and UPPER(a.tnx_cur_code) like '");
				query.append(ConvertTools.prepareStringForQuery(searchCurCode.replace('*', '%')
						.toUpperCase()));
				query.append("%' ");
			}

			// Add the order by statement based on the parameters
			if ((orderCol != null) && !("".equals(orderCol)))
			{
				query.append(" order by ");
				query.append(orderCol);
			}
			if ((orderType != null) && !("".equals(orderType)))
			{
				query.append(" ");
				query.append(orderType);
			}

			stmt = con.createStatement();
			rset = stmt.executeQuery(query.toString());

			int modulo = 0;
			while (rset.next())
			{
				String refId = rset.getString(1);
				String tnxId = rset.getString(2);
				String sellerName = rset.getString(3);
				String curCode = rset.getString(4);
				BigDecimal amt = rset.getBigDecimal(5);
				Timestamp issDate = rset.getTimestamp(6);
				String entity = rset.getString(7);

				String color = (modulo == 0 ? COLOR_BG_LIST1 : COLOR_BG_LIST2);
				if (modulo == 0)
				{
					modulo = 1;
				}
				else
				{
					modulo = 0;
				}

				// And we complete the creation of the input form:
				RelativeURI duri_refId = new RelativeURI(EngineContext.getServerData());
				duri_refId.setScreen(data.getScreen());
				// We must not forget to add the current values to the form
				// action we create:
				duri_refId.addQueryData(TechnicalResourceProvider.OPTION_CODE, option);
				duri_refId.addQueryData(TechnicalResourceProvider.TRANSACTION_TYPE_CODE, tnxType);
				duri_refId.addQueryData(TechnicalResourceProvider.REFERENCE_ID, refId);
				duri_refId.addQueryData(TechnicalResourceProvider.TRANSACTION_ID, SecurityUtils.encodeHTML(tnxId));
				duri_refId.addQueryData(
						TechnicalResourceProvider.MODE_CODE,
							BindingCodesResourceProvider.MODE_DISCREPANT);

				TR row = new TR().setBgColor(color)
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new A(duri_refId.toString()).addElement(new Font().addElement(
														SecurityUtils.encodeHTML(refId))
														.setStyle(FONT_SIZE_8))));
				if (((GTPUser) data.getUser()).hasEntities())
				{
					row.addElement(new TD().setAlign(TD_ALIGN_MIDDLE)
							.setNoWrap(true)
							.addElement(
									new Font().addElement(SecurityUtils.encodeHTML(entity)).setStyle(
											FONT_SIZE_8)));
				}
				row/*
					 * .addElement( new
					 * TD().setAlign(TD_ALIGN_MIDDLE).setNoWrap(
					 * true).addElement( new
					 * Font().addElement(ConvertTools.normalizeXML
					 * (boRefId)).setStyle(FONT_SIZE_8)))
					 */
				.addElement(
						new TD().setAlign("left")
								.setNoWrap(true)
								.addElement(
										new Font().addElement(SecurityUtils.encodeHTML(sellerName))
												.setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(SecurityUtils.encodeHTML(curCode))
														.setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign("right")
										.setNoWrap(true)
										.addElement(
												new Font().addElement(
														ConvertTools.normalizeXML(amt, curCode, language))
														.setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.addElement(
												new Font().addElement(
														ConvertTools.normalizeXML(issDate, data))
														.setStyle(FONT_SIZE_8)));

				list.addElement(row);

			}
			list_table.addElement(list);

			// We encapsulate the table in the surrounding table
			// to have the cross-browser framing effect
			top_table.addElement(new TBody().addElement(new TR().addElement(new TD().addElement(list_table))));
			rset.close();
			stmt.close();
			stmt = null; // prevent closing twice
		}
		catch (Exception e)
		{
			query = (query.length() == 0) ? query.append("??") : query;

			GTPException gtpException = new GTPException(data, "Open Existing Discrepant IN List -"
					+ query.toString(), e);
			return gtpException.toECS(language, LIST_ERROR_MSG);
		}
		finally
		{
			Utils.closeResources(con, stmt);
		}

		// We add the search form
		root.addElement(search_form);
		root.addElement(new P());

		// And finally the table
		root.addElement(top_table);

		// May not expire this page
		Utils.expireList(data);

		return root;
	}
}
