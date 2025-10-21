package com.misys.portal.admin.audit.portlets;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.Vector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.B;
import org.apache.ecs.html.BR;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.Script;
import org.apache.ecs.html.Select;
import org.apache.ecs.html.Span;
import org.apache.ecs.html.Table;
import org.apache.turbine.Turbine;
import org.apache.turbine.services.InstantiationException;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.calendar.common.GTPDojoCalendar;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.portlets.ActionPortlet;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.AuditService;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.ExportListTable;
import com.misys.portal.common.tools.ExternalProductUtils;
import com.misys.portal.common.tools.JSONUtils;
import com.misys.portal.common.tools.LargeParameterData;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.DojoUtils;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoButton;
import com.misys.portal.common.widgets.dijit.form.DojoDropDownButton;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.common.widgets.dojox.data.QueryReadStore;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.common.widgets.dojox.grid.EnhancedDataGrid;
import com.misys.portal.common.xmltools.FOTools;
import com.misys.portal.core.portal.PortletException;
import com.misys.portal.core.portal.factory.PortletFactory;
import com.misys.portal.core.project.util.DateUtils;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.core.util.StringUtil;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.util.db.adapter.DBAdapter;
import com.misys.portal.util.db.adapter.DBMSSQL;
import com.misys.portal.webservices.apis.config.RestAPIConstants;

/**
 * The portlet dedicated to the display of lists related to the audit.
 */
public class AuditListPortlet extends ActionPortlet
{

	private static final Logger LOG = LoggerFactory.getLogger(AuditListPortlet.class);

	private static final String LIST_PRODUCT = "LIST_PRODUCT";

	private static final String LIST_SYSTEM_FEATURES = "LIST_SYSTEM_FEATURES";

	private static final String USER_TIME_ZONE = "userBankTimeZone";

	public static final String OPTION_VALUE = "";

	private static String GET_AUDIT_DATA_URL = EngineContext.getContextPath()
			+ EngineContext.getServletPath()
				+ "/screen/AjaxScreen/action/AuditSearchAction";

	private static final String AUDIT_REQUEST = "AUDIT";

	private static final String AUDIT_LOGIN_REQUEST = "AUDITLOGIN";

	private static final int LIST_SPLIT_SIZE = 1000;

	private static final String AUDIT_QUERY_1 = "Select a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr, b.abbv_name, c.login_id as login_id, d.item_id1, d.context, d.audit_item_id from GTP_COMPANY b, GTP_USER c, "
			+ TechnicalResourceProvider.TABLE_AUDIT
				+ " a left outer join "
				+ TechnicalResourceProvider.TABLE_AUDIT_ITEM
				+ " d on a.audit_id = d.audit_id and d.master = '"
				+ BusinessCodes.N034_YES
				+ "' where a.user_id != 0 and a.user_id = c.user_id and   a.company_id = b.company_id";

	private static final String AUDIT_QUERY_2 = "Select a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr, b.abbv_name, "
			+ "NULL"
				+ " as login_id, d.item_id1, d.context, d.audit_item_id from GTP_COMPANY b, "
				+ TechnicalResourceProvider.TABLE_AUDIT
				+ " a left outer join "
				+ TechnicalResourceProvider.TABLE_AUDIT_ITEM
				+ " d on a.audit_id = d.audit_id and d.master = '"
				+ BusinessCodes.N034_YES
				+ "' where a.user_id = 0 and  a.company_id = b.company_id";
	
	private static final String AUDIT_QUERY_API_1 = "Select a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr, b.abbv_name, c.login_id as login_id, d.item_id1, d.item_id2, d.type , d.context from GTP_COMPANY b, GTP_USER c, "
			+ TechnicalResourceProvider.TABLE_AUDIT
				+ " a left outer join "
				+ TechnicalResourceProvider.TABLE_AUDIT_ITEM
				+ " d on a.audit_id = d.audit_id and d.master = '"
				+ BusinessCodes.N034_YES
				+ "' where a.user_id != 0 and a.user_id = c.user_id and   a.company_id = b.company_id";
	
	private static final String AUDIT_QUERY_API_2 = "Select a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr, b.abbv_name, "
			+ "NULL"
				+ " as login_id, d.item_id1, d.item_id2, d.type, d.context from GTP_COMPANY b, "
				+ TechnicalResourceProvider.TABLE_AUDIT
				+ " a left outer join "
				+ TechnicalResourceProvider.TABLE_AUDIT_ITEM
				+ " d on a.audit_id = d.audit_id and d.master = '"
				+ BusinessCodes.N034_YES
				+ "' where a.user_id = 0 and  a.company_id = b.company_id";

	private static final String UTF_8 = "UTF-8";
	
	private static final String MODULE_PRODUCT = "module_product";
	
	private static final String MODULE_SYSTEM_FEATURES = "module_systemFeatures";

	//private static final String START = "start";
	
	//private static final String COUNT = "count";
	
	private static final String BANKANDCOMPANY = "BANKANDCOMPANY";
	
	private static Map<String, String> headerColumnMap = initializeMap();
	
	private static final List<String> CASH_MODULES = initializeCashModules();
	
	private static final List<String> FCM_MODULES = initializeFCMModules();
	
	private static final String KTP_MODULE = "module_ktp";
	
	private static final String LIQUIDITY_MODULE = "module_liquidity";
	
	public static final String AUDIT_EXTERNAL_PRODUCT_TRUE = "true";
	
	private static Map<String, String> initializeMap() {
	    Map<String,String> map = new HashMap<>();
		map.put(DojoWidget.ACTION_USER_COLUMN, "action_code");
		map.put(DojoWidget.DATE_COLUMN, "date_time");
		map.put(DojoWidget.USER_COLUMN, "login_id");
		map.put(DojoWidget.BANK_COMPANY_COLUMN, "abbv_name");
		map.put(DojoWidget.IDENTIFIER, "item_id1");
		map.put(DojoWidget.RESULT_COLUMN, "result");
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			map.put(DojoWidget.IPADDRESS_COLUMN, "ip_addr");
		}
		return map;
	}
	
	private static List<String> initializeCashModules()
	{
		List<String> cashModules = new ArrayList<>();
		cashModules.add("module_billPayment");
		cashModules.add("module_bulk");
		cashModules.add("module_cancelPostDated");
		cashModules.add("module_cancelPostDatedBulk");
		cashModules.add("module_cancelPostDated_TD");
		cashModules.add("module_fundTransfer");
		cashModules.add("module_paperinstruments");
		cashModules.add("module_postDated");
		cashModules.add("module_recurringPayment");
		cashModules.add("module_remittance");
		cashModules.add("module_termDeposit");
		cashModules.add("module_chequeservices");
		cashModules.add("module_bill"); 
		return cashModules;
		
	}
	
	private static List<String> initializeFCMModules()
	{
		List<String> fcmModules = new ArrayList<>();
		fcmModules.add("module_fcm_balance_reporting");
		fcmModules.add("module_fcm_payments");
		fcmModules.add("module_fcm_liquidity");
		fcmModules.add("module_fcm_receivables");
		fcmModules.add("module_fcm_SCF");
		fcmModules.add("module_fcm_loan");
		fcmModules.add("module_fcm_cashflow_forecast");
		fcmModules.add("module_fcm_positive_pay");
		fcmModules.add("module_fcm_check_management");
		fcmModules.add("module_fcm_bank_reports");
		fcmModules.add("module_fcm_imaging");
		fcmModules.add("module_fcm_limits");
		fcmModules.add("module_fcm_portal");
		fcmModules.add("module_fcm_mobile_banking");
		fcmModules.add("module_fcm_sub_accounts");
		fcmModules.add("module_fcm_TPFA");
		return fcmModules;
		
	}
	

	/**
	 * List of audited actions.
	 */
	public ElementContainer auditActionList(RunData data, String scope)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String currentCompanyType = user.getCompanyType();
		String option = data.getParameters().getString(OPTION);
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		
		// Get the modules eligible for AuditLog View
		Set modules = getModulesForAudit(user, scope);
		
		boolean isCustomer = GTPSecurity.isCustomer(data);
    
		String exportList = data.getParameters().getString("export_list");
		if (exportList == null)
		{
			exportList = "";
		}
		try
		{
			if (exportList.equals(BusinessCodes.N031_EXPORT_CSV)
					|| exportList.equals(BusinessCodes.N031_EXPORT_XLS)
					|| exportList.equals(BusinessCodes.N031_EXPORT_PDF))
			{
				JSONObject jsonData;
				String servicePortlet = Turbine.getConfiguration()
						.getString(JetspeedResources.AUDIT_SERVICE_CLASSNAME_KEY);
				if (TechnicalResourceProvider.MODULE_LOGIN.equals(scope))
				{
					jsonData = (JetspeedResources.AUDIT_SERVICE_PORTLET_CLASSNAME.equalsIgnoreCase(servicePortlet))
							? ((GTPAuditServiceListPortlet) PortletFactory.getPortlet("GTPAuditServiceListPortlet", data))
									.getAuditLoginJSON(data)
							: ((AuditListPortlet) PortletFactory.getPortlet("AuditListPortlet", data))
									.getAuditLoginJSON(data);
				}
				else
				{
					jsonData = (JetspeedResources.AUDIT_SERVICE_PORTLET_CLASSNAME.equalsIgnoreCase(servicePortlet))
							? ((GTPAuditServiceListPortlet) PortletFactory.getPortlet("GTPAuditServiceListPortlet", data))
									.getAuditJSON(data)
							: ((AuditListPortlet) PortletFactory.getPortlet("AuditListPortlet", data))
									.getAuditJSON(data);
				}
				if (exportList.equals(BusinessCodes.N031_EXPORT_CSV))
				{
					List<String> arrayList = new ArrayList<String>();
					arrayList.add(DojoWidget.ACTION_USER_COLUMN);
					arrayList.add(DojoWidget.DATE_COLUMN);
					arrayList.add(DojoWidget.USER_COLUMN);
					if (!GTPSecurity.isCustomer(user))
					{
						arrayList.add(DojoWidget.BANK_COMPANY_COLUMN);
					}
          if (!TechnicalResourceProvider.MODULE_LOGIN.equals(scope))
					{
							arrayList.add(DojoWidget.IDENTIFIER);
					}
			 	    arrayList.add(DojoWidget.RESULT_COLUMN);
			 	    if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			 	    	arrayList.add(DojoWidget.IPADDRESS_COLUMN);
			 	    }
					Table table = JSONUtils.toTable(jsonData, language, arrayList);
					data.getTemplateInfo().setTemp(TechnicalResourceProvider.EXPORT_FILE_NAME, "audit.csv");
					ExportListTable.exportTable(data, table, BusinessCodes.N031_EXPORT_CSV);
				}
				else if (exportList.equals(BusinessCodes.N031_EXPORT_XLS))
				{
					data.getResponse().setContentType("application/vnd.ms-excel");
					data.getResponse()
							.setHeader(
									"Content-Disposition",
										"attachment; filename="
												+ TechnicalResourceProvider.AUDIT_XLS_EXPORT_FILE_NAME);
					OutputStream output = data.getResponse().getOutputStream();
					List<String> arrayList = new ArrayList<String>();
					arrayList.add(DojoWidget.ACTION_USER_COLUMN);
					arrayList.add(DojoWidget.DATE_COLUMN);
					arrayList.add(DojoWidget.USER_COLUMN);
					if (!GTPSecurity.isCustomer(user))
					{
						arrayList.add(DojoWidget.BANK_COMPANY_COLUMN);
					}
				  if (!TechnicalResourceProvider.MODULE_LOGIN.equals(scope))
					{
							arrayList.add(DojoWidget.IDENTIFIER);
					}
				  	arrayList.add(DojoWidget.RESULT_COLUMN);
				  	if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
				  		arrayList.add(DojoWidget.IPADDRESS_COLUMN);
				  	}
					JSONUtils.toXLS(jsonData, language, output, arrayList);
				}
				else
				{
				
					jsonData = (JetspeedResources.AUDIT_SERVICE_PORTLET_CLASSNAME.equalsIgnoreCase(servicePortlet))
							? ((GTPAuditServiceListPortlet) PortletFactory.getPortlet("GTPAuditServiceListPortlet", data))
									.auditActionExport(jsonData,scope,GTPSecurity.isBank(data))
							: ((AuditListPortlet) PortletFactory.getPortlet("AuditListPortlet", data))
									.auditActionExport(data);
					
					String xsl_fo = null;
					try {
						String fileName="audit";
						StringBuffer xmlString = new StringBuffer();
						String xml = XML.toString(new JSONObject(jsonData.toString()));
						xmlString.append("<audit_item>");
						xmlString.append(xml);
						xmlString.append("</audit_item>");
						data.getResponse().setHeader("Accept-Ranges", "bytes");
						data.getResponse().setContentType("application/pdf");
						data.getResponse().setHeader(
								"Content-disposition",
									"attachment; filename=" + fileName + ".pdf");

						HashMap parameters = new HashMap();
						String time = ConvertTools.timestampToDateTimeString(new Timestamp(System.currentTimeMillis())).substring(0,8);
						time = time.substring(6) + "/" + time.substring(4, 6) + "/" + time.substring(0, 4);
						parameters.put("systemDate", time);
						parameters.put("operation", operation);
						parameters.put(
								"base_url",
									URLAliasesResourceProvider.resolveURL(URLAliasesResourceProvider.IMAGES_FOLDER_URL));
						parameters.putAll(getCriteriaDescriptions(data, language));
						parameters.put("user", data.getUser());
						parameters.put("isIPAddress", DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED);
						parameters.put("language", language);
						
						String styleSheet = URLAliasesResourceProvider.STYLESHEET_AUDIT_IP_PDF_URL;
						URL stylesheetURL = PortalResources.getResource(styleSheet);
						try 
						{
							xsl_fo = ((XSLTService) TurbineServices.getInstance().getService(XSLTService.SERVICE_NAME)).transform(
									new StreamSource(xmlString.toString()),
									stylesheetURL,
										parameters);
						} 
						catch (InstantiationException e) 
						{
							LOG.error(e.getMessage(), e);
						} 
						catch (Exception e) 
						{
							LOG.error(e.getMessage(), e);
						}
						FOTools.buildPDFfromFO(xsl_fo, data.getResponse().getOutputStream());
						
					} 
					catch (JSONException e) 
					{
						LOG.error(e.getMessage(), e);
					} 
					catch (Exception ee) 
					{
						LOG.error(ee.getMessage(), ee);
					}

				}
			}
		}
		catch (final GTPException e)
		{
			LOG.error("Maintain AuditList", e);
			new GTPException(data, "Maintain AuditList", e).toECS(language, LIST_ERROR_MSG);
		}
		catch (IOException e)
		{
			LOG.error("Maintain AuditList", e);
			new GTPException(data, "Maintain AuditList", e).toECS(language, LIST_ERROR_MSG);
		}
		catch (PortletException e)
		{
			LOG.error("Maintain AuditList", e);
			new GTPException(data, "Maintain AuditList", e).toECS(language, LIST_ERROR_MSG);
		}
		// Convert Set to map for sorting based on module values
		Map<String, String> tempMap = new HashMap<String, String>();
		for (Iterator itr = modules.iterator(); itr.hasNext();)
		{
			String module = (String) itr.next();
			// Check if the company has one of the module permissions
			if (hasCompanyModulePermissions(data, module))
			{
				tempMap.put(module, Localization.getGTPString(language, module));
			}
		}
		//
		Set<Entry<String, String>> moduleEntrySet = tempMap.entrySet();
		List<Entry<String, String>> moduleEntryList = new ArrayList<Entry<String, String>>(
				moduleEntrySet);
		Collections.sort(moduleEntryList, new Comparator<Map.Entry<String, String>>()
		{

			public int compare(Map.Entry<String, String> o1, Map.Entry<String, String> o2)
			{
				if (o1.getValue().equals(o2.getValue()))
				{
					return 1;
				}
				else
				{
					return o1.getValue().compareTo(o2.getValue());
				}
			}
		});
		// The main element which will be returned to the caller
		ElementContainer root = new ElementContainer();
		String userBankTimeZone =null;
		if(!DefaultResourceProvider.DISPLAY_DATETIME_IN_USER_TIMEZONE)
		{
			 userBankTimeZone = String.valueOf(
					data.getSession()
							.getAttribute(GTPAccessControlList.SESSION_KEY + "." + USER_TIME_ZONE));
		}
		else
		{
			userBankTimeZone = (String) user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE);
		}
		Timestamp searchDateBegin = null;
		Timestamp searchDateEnd = null;
		String dateFromValue = "";
		String dateToValue = "";
		try
		{
			dateFromValue = URLDecoder.decode(data.getParameters().getString("dttm_begin", ""), UTF_8);
			if (!StringUtils.isEmpty(dateFromValue))
			{
				searchDateBegin = ConvertTools.stringDateToTimestamp(dateFromValue, language);
				searchDateBegin = DateUtils
						.convertTimeZoneDate(searchDateBegin, userBankTimeZone, TimeZone.getDefault());
			}
			else
			{
				searchDateBegin = Utils.getUserDate(userBankTimeZone);
				dateFromValue = ConvertTools.timestampToDateString(searchDateBegin, language);
			}
			dateToValue = URLDecoder.decode(data.getParameters().getString("dttm_end", ""), UTF_8);
			if (!StringUtils.isEmpty(dateToValue))
			{
				searchDateEnd = ConvertTools.stringDateToTimestamp(dateToValue, language);
				searchDateEnd.setHours(23);
				searchDateEnd.setMinutes(59);
				searchDateEnd.setSeconds(59);
				searchDateEnd = DateUtils
						.convertTimeZoneDate(searchDateEnd, userBankTimeZone, TimeZone.getDefault());
			}
			else
			{
				searchDateEnd = Utils.getUserDate(userBankTimeZone);
				dateToValue = ConvertTools.timestampToDateString(searchDateBegin, language);
			}
		}
		catch (final UnsupportedEncodingException encodingExc)
		{
			dateFromValue = URLDecoder.decode(data.getParameters().getString("dttm_begin", ""));
			dateToValue = URLDecoder.decode(data.getParameters().getString("dttm_end", ""));
			LOG.error("Decoding using supplied scheme(" + UTF_8 + ") was failed. ", encodingExc);
		}
		catch (final Exception exception)
		{
			LOG.error("Error occured in the conversion of Date/Timestamp.", exception);
		}
		// 1. Prepare the search form rows
		FormFieldRow[] searchFormRows = null;
		int index = 0;
		if (!TechnicalResourceProvider.MODULE_LOGIN.equals(scope))
		{
			if (!(BusinessCodes.N010_CUSTOMER.equals(currentCompanyType)))
			{
				searchFormRows = new FormFieldRow[9];
			}
			else
			{
				searchFormRows = new FormFieldRow[8];
			}
			// Build the selection list of action codes
			FormFieldRow actionRow = null;
			if (TechnicalResourceProvider.MODULE_SCOPE_PRODUCT.equals(scope))
			{
				actionRow = new FormFieldRow("result",
						Localization.getGTPString(language, "XSL_JURISDICTION_PRODUCT"));
			}
			else
			{
				actionRow = new FormFieldRow("result",
						Localization.getGTPString(language, "ACTION_USER_LABEL"));
			}
			FilteringSelect selectProductCode = new FilteringSelect("searchaction");
			selectProductCode.addAttribute("required", "false");
			// Loop on all modules
			if (!("LIST_OTHER").equalsIgnoreCase(operation))
			{
				selectProductCode.addElement(new Option("*").addElement(OPTION_VALUE));
			}
			for (Iterator modulesIterator = moduleEntryList.iterator(); modulesIterator.hasNext();)
			{
				Entry<String, String> m = (Entry<String, String>) modulesIterator.next();
				String module = m.getKey();
				boolean fcmFlag = false;
				boolean liquidityKTPFCCFlag= false;
				boolean liquidityFcmFlag= false;
				fcmFlag = isFCMmodule(module);
				liquidityFcmFlag = isExternalLiquidity(module);
				liquidityKTPFCCFlag = isKTPLiquidityEnabled(module);

				// Check if the company has one of the module permissions
				if((hasCompanyModulePermissions(data, module) && (DefaultResourceProvider.CASH_UNIFICATION && !CASH_MODULES.contains(module)) && liquidityFcmFlag)
				  ||(hasCompanyModulePermissions(data, module) && !DefaultResourceProvider.CASH_UNIFICATION && !fcmFlag && liquidityKTPFCCFlag)) {
					if(! (MODULE_PRODUCT.equals(module) || MODULE_SYSTEM_FEATURES.equals(module) ) )
					{
						selectProductCode.addElement(
								new Option(module).addElement(Localization.getGTPString(language, module)));
					}
				}
				
			}
			selectProductCode.addElement(
					new Option(TechnicalResourceProvider.INTERFACE_PROCESSING).addElement(
							Localization.getGTPString(
									language,
										TechnicalResourceProvider.INTERFACE_PROCESSING)));
			if (LIST_PRODUCT.equalsIgnoreCase(operation))
			{
				selectProductCode.addElement(
						new Option(TechnicalResourceProvider.RUN_SUBMISSION).addElement(
								Localization.getGTPString(
										language,
											TechnicalResourceProvider.RUN_SUBMISSION)));
				selectProductCode.addElement(
						new Option(TechnicalResourceProvider.RUN_SUBMISSION_MOBILE).addElement(
								Localization.getGTPString(
										language,
											TechnicalResourceProvider.RUN_SUBMISSION_MOBILE)));
				if (hasCompanyModulePermissions(data, "module_foreignExchange") && isCustomer)
				{
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.TREASURY_MULTIPLE_FX_SUBMISSION)
									.addElement(
											Localization.getGTPString(
													language,
														TechnicalResourceProvider.TREASURY_MULTIPLE_FX_SUBMISSION)));
				}
				if (hasCompanyModulePermissions(data, "module_treasuryFundTransfer") && isCustomer)
				{
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.TREASURY_MULTIPLE_FT_SUBMISSION)
									.addElement(
											Localization.getGTPString(
													language,
														TechnicalResourceProvider.TREASURY_MULTIPLE_FT_SUBMISSION)));
				}
				if (hasCompanyModulePermissions(data, "module_treasuryTermDeposit") && isCustomer)
				{
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.TREASURY_MULTIPLE_TD_SUBMISSION)
									.addElement(
											Localization.getGTPString(
													language,
														TechnicalResourceProvider.TREASURY_MULTIPLE_TD_SUBMISSION)));
				}
				selectProductCode.addElement(
						new Option(TechnicalResourceProvider.RUN_RE_SUBMISSION).addElement(
								Localization.getGTPString(
										language,
											TechnicalResourceProvider.RUN_RE_SUBMISSION)));
				// code to be uncommented when OA-BPO is enabled selectProductCode.addElement( new
				// Option(TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION)
				// .addElement(Localization.getGTPString( language,
				// TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION)));
				selectProductCode.addElement(
						new Option(TechnicalResourceProvider.RUN_DELETION).addElement(
								Localization.getGTPString(
										language,
											TechnicalResourceProvider.RUN_DELETION)));
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.BATCH_INITIATION).addElement(
									Localization.getGTPString(
											language,
												TechnicalResourceProvider.BATCH_INITIATION)));
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.RUN_BATCH).addElement(
									Localization.getGTPString(
											language,
												TechnicalResourceProvider.RUN_BATCH)));
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.RUN_DELETE_BATCH).addElement(
									Localization.getGTPString(
											language,
												TechnicalResourceProvider.RUN_DELETE_BATCH)));
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.BATCH_INQUIRY).addElement(
									Localization.getGTPString(
											language,
												TechnicalResourceProvider.BATCH_INQUIRY)));
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.SUBMIT_BATCH).addElement(
									Localization.getGTPString(
											language,
												TechnicalResourceProvider.SUBMIT_BATCH)));
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.BATCH_INFO).addElement(
									Localization.getGTPString(
											language,
												TechnicalResourceProvider.BATCH_INFO)));
					selectProductCode.addElement(
							new Option(TechnicalResourceProvider.RUN_CANCEL).addElement(
									Localization.getGTPString(
											language,
												TechnicalResourceProvider.RUN_CANCEL)));
					if(AUDIT_EXTERNAL_PRODUCT_TRUE.equals(DefaultResourceProvider.AUDIT_EXTERNAL_PRODUCT)) {
						LargeParameterData auditaction = ExternalProductUtils.auditFCMactionSearch(user,ExternalProductUtils.AUDIT_PRODUCT);
						List<Map<String, String>> result = auditaction.getData();
						Iterator <Map<String, String>> ite = result.iterator();
						while (ite.hasNext())
						{
							Map<String, String> obj = ite.next();
							selectProductCode.addElement(
									new Option(obj.get(LargeParameterData.PARAMETER_DATA_1)).addElement(Localization.getGTPString(language, obj.get(LargeParameterData.PARAMETER_DATA_1))));
						}
					}
			}
			else if(LIST_SYSTEM_FEATURES.equalsIgnoreCase(operation))
			{
				selectProductCode.addElement(
						new Option(TechnicalResourceProvider.DEACTIVATE_INACTIVE_USER_PROFILE).addElement(
								Localization.getGTPString(
										language,
											TechnicalResourceProvider.DEACTIVATE_INACTIVE_USER_PROFILE)));
				selectProductCode.addElement(
						new Option(TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION)
								.addElement(
										Localization.getGTPString(
												language,
													TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION)));
			}
			actionRow.addElement(selectProductCode);
			actionRow.addElement(GTPDojoCalendar.addBankBusinessDateConfig(data));
			searchFormRows[index] = actionRow;
			index++;
		}
		else if (!(BusinessCodes.N010_CUSTOMER.equals(currentCompanyType)))
		{
			searchFormRows = new FormFieldRow[7];
		}
		else
		{
			searchFormRows = new FormFieldRow[6];
		}
		String datePatternConstraint = "{datePattern:'"
				+ Localization.getGTPString(language, TechnicalResourceProvider.DATE_FORMAT)
					+ "'}";
		// Date from
		FormFieldRow dateFromRow = new FormFieldRow("dttm_begin",
				Localization.getGTPString(language, "DATEFROM_LABEL"));
		TextBox dateFrom = new TextBox("dttm_begin");
		dateFrom.addAttribute("dojoType", "dijit.form.DateTextBox");
		dateFrom.addAttribute("size", "10");
		dateFrom.addAttribute("maxlength", "10");
		dateFrom.addAttribute("displayedValue", dateFromValue);
		dateFrom.addAttribute("isValid", "misys.validateSearchStartEndDates");
		dateFrom.addAttribute("constraints", datePatternConstraint);
		dateFrom.setClass("nofocusonerror");
		dateFrom.setValue(dateFromValue);
		dateFromRow.addElement(dateFrom);
		searchFormRows[index] = dateFromRow;
		index++;
		// Date to
		FormFieldRow dateToRow = new FormFieldRow("dttm_end",
				Localization.getGTPString(language, "DATETO_LABEL"));
		TextBox dateTo = new TextBox("dttm_end");
		dateTo.addAttribute("dojoType", "dijit.form.DateTextBox");
		dateTo.addAttribute("size", "10");
		dateTo.addAttribute("maxlength", "10");
		dateTo.addAttribute("displayedValue", dateToValue);
		dateTo.addAttribute("isValid", "misys.validateSearchStartEndDates");
		dateTo.addAttribute("constraints", datePatternConstraint);
		dateTo.setClass("nofocusonerror");
		dateTo.setValue(dateToValue);
		dateToRow.addElement(dateTo);
		searchFormRows[index] = dateToRow;
		index++;
		// Login User
		FormFieldRow userRow = new FormFieldRow("login",
				Localization.getGTPString(language, "USER_LABEL"));
		TextBox userField = new TextBox("login");
		userField.addAttribute("size", "10");
		userField.addAttribute("maxlength", "32");
		userRow.addElement(userField);
		searchFormRows[index] = userRow;
		index++;
		// Company name
		if (!(BusinessCodes.N010_CUSTOMER.equals(currentCompanyType)))
		{
			FormFieldRow companyNameRow = new FormFieldRow("company",
					Localization.getGTPString(language, "COMPANY_LABEL"));
			TextBox companyName = new TextBox("company");
			companyName.addAttribute("size", "10");
			companyName.addAttribute("maxlength", "35");
			companyNameRow.addElement(companyName);
			searchFormRows[index] = companyNameRow;
			index++;
		}
		// Reference
		if (!TechnicalResourceProvider.MODULE_LOGIN.equals(scope))
		{
			FormFieldRow refIdRow = new FormFieldRow("reference",
					Localization.getGTPString(language, "IDENTIFIER_LABEL"));
			TextBox refId = new TextBox("reference");
			refId.addAttribute("size", "20");
			refId.addAttribute("maxlength", "200");
			refIdRow.addElement(refId);
			searchFormRows[index] = refIdRow;
			index++;
		}
		// Result
		FormFieldRow actionResultRow = new FormFieldRow("result",
				Localization.getGTPString(language, "AUDIT_RESULT_LABEL"));
		FilteringSelect selectActionResult = new FilteringSelect("result");
		selectActionResult.addElement(new Option("*").addElement(OPTION_VALUE));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_ACKNOWLEGMENT).addElement(
						Localization.getDecode(language, "N019", BusinessCodes.N019_ACKNOWLEGMENT)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_JURISDICTION_FAILURE).addElement(
						Localization
								.getDecode(language, "N019", BusinessCodes.N019_JURISDICTION_FAILURE)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_TECHNICAL_ERROR).addElement(
						Localization.getDecode(language, "N019", BusinessCodes.N019_TECHNICAL_ERROR)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_MIXED_SIGN_AUTHORISATION).addElement(
						Localization.getDecode(
								language,
									"N019",
									BusinessCodes.N019_MIXED_SIGN_AUTHORISATION)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_PENDING).addElement(
						Localization.getDecode(language, "N019", BusinessCodes.N019_PENDING)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_SIGN_UNAUTHENTICATED).addElement(
						Localization
								.getDecode(language, "N019", BusinessCodes.N019_SIGN_UNAUTHENTICATED)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_SIGN_PARTIAL_AUTHORISATION).addElement(
						Localization.getDecode(
								language,
									"N019",
									BusinessCodes.N019_SIGN_PARTIAL_AUTHORISATION)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_BUSINESS_VALIDATION_HOLIDAYNCTOFF_FAILURE).addElement(
						Localization.getDecode(
								language,
									"N019",
									BusinessCodes.N019_BUSINESS_VALIDATION_HOLIDAYNCTOFF_FAILURE)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_BUSINESS_VALIDATION_ERROR).addElement(
						Localization.getDecode(
								language,
									"N019",
									BusinessCodes.N019_BUSINESS_VALIDATION_ERROR)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_SIGN_AUTHORISATION).addElement(
						Localization
								.getDecode(language, "N019", BusinessCodes.N019_SIGN_AUTHORISATION)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_SIGN_FAILURE).addElement(
						Localization.getDecode(language, "N019", BusinessCodes.N019_SIGN_FAILURE)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_CONTEXT_FAILURE).addElement(
						Localization.getDecode(language, "N019", BusinessCodes.N019_CONTEXT_FAILURE)));
		selectActionResult.addElement(
				new Option(BusinessCodes.N019_FAILURE).addElement(
						Localization.getDecode(language, "N019", BusinessCodes.N019_FAILURE)));
		/*
		 * selectActionResult.addElement( new
		 * Option(BusinessCodes.N019_BUSINESS_ERROR).addElement(Localization.getDecode( language, "N019",
		 * BusinessCodes.N019_BUSINESS_ERROR)));
		 */
		if (TechnicalResourceProvider.MODULE_SCOPE_SYSTEMFEATURES.equals(scope)|| TechnicalResourceProvider.MODULE_SCOPE_OTHER.equals(scope)||
				TechnicalResourceProvider.MODULE_SCOPE_PRODUCT.equals(scope))
		{
			selectActionResult.addElement(
					new Option(BusinessCodes.N019_REAUTHENTICATION_FAILURE).addElement(
							Localization.getDecode(
									language,
										"N019",
										BusinessCodes.N019_REAUTHENTICATION_FAILURE)));
			selectActionResult.addElement(
					new Option(BusinessCodes.N019_REAUTHENTICATION_SUCCESS).addElement(
							Localization.getDecode(
									language,
										"N019",
										BusinessCodes.N019_REAUTHENTICATION_SUCCESS)));
			
			//Add a new option Partly Authorized option in the result drop down only when valid controller functionality is enabled 
			if(DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW) {
				
			selectActionResult.addElement(
					new Option(BusinessCodes.N019_SIGN_PART_AUTHORIZATION).addElement(Localization.getDecode(
							language,
								"N019",
								BusinessCodes.N019_SIGN_PART_AUTHORIZATION)));
			}
		}
		actionResultRow.addElement(selectActionResult);
		searchFormRows[index] = actionResultRow;
		index++;
		
		// IP Address
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			FormFieldRow ipAddressRow = new FormFieldRow("IPaddress", Localization.getGTPString(
					language,
						"AUDIT_IPADDRESS_LABEL"));
			TextBox ipAddressField = new TextBox("IPaddress");
			ipAddressField.addAttribute("size", "10");
			ipAddressField.addAttribute("maxlength", "60");
			ipAddressRow.addElement(ipAddressField);
			searchFormRows[index] = ipAddressRow;
			index++;
		}
		
		FormFieldRow outputFormatRow = new FormFieldRow();
		TextBox export = new TextBox("export_list");
		export.setClass("hide");
		export.setValue("screen");
		outputFormatRow.addElement(export);
		searchFormRows[index++] = outputFormatRow;
		Div exportContainer = new Div();
		exportContainer.setClass("widgetContainer clear exportContainer");
		DojoDropDownButton dropDownButton = new DojoDropDownButton();
		dropDownButton
				.addElement(new Span(Localization.getGTPString(language, "ACTION_USER_DOWNLOAD_FILE")));
		dropDownButton.setStyle("float:right;");
		Div tooltipDialog = new Div();
		tooltipDialog.addAttribute("dojoType", "dijit.TooltipDialog");
		tooltipDialog.setStyle("outline: none;cursor:pointer;");
		tooltipDialog.setClass("toolTipFromDropDown");
		A csvOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_CSV"));
		csvOption.setOnClick("misys.exportListToFormat('" + BusinessCodes.N031_EXPORT_CSV + "');");
		csvOption.setHref(TechnicalResourceProvider.JS_VOID_HREF_STRING);
		A xlsOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_XLS"));
		xlsOption.setOnClick("misys.exportListToFormat('" + BusinessCodes.N031_EXPORT_XLS + "');");
		xlsOption.setHref(TechnicalResourceProvider.JS_VOID_HREF_STRING);
		A pdfOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_PDF"));
		pdfOption.setOnClick("misys.exportListToFormat('" + BusinessCodes.N031_EXPORT_PDF + "');");	
		pdfOption.setHref(TechnicalResourceProvider.JS_VOID_HREF_STRING);
		Div bookmarkContent = new Div();
		bookmarkContent.addElement(csvOption).addElement(new BR()).addElement(pdfOption).addElement(new BR()).addElement(xlsOption);
		tooltipDialog.addElement(bookmarkContent);
		dropDownButton.addElement(tooltipDialog);
		exportContainer.addElement(dropDownButton);
		root.addElement(
				getSearchForm(
						searchFormRows,
							TechnicalResourceProvider.MODULE_LOGIN.equals(scope) ? AUDIT_LOGIN_REQUEST
									: AUDIT_REQUEST,
							data,
							true));
		root.addElement(exportContainer);
		// 1. Prepare the data store
		String encoding = JetspeedResources.getString("default.charset");
		String encodedDateFrom = "";
		String encodedDateTo = "";
		try
		{
			encodedDateFrom = URLEncoder.encode(dateFromValue, encoding);
			encodedDateTo = URLEncoder.encode(dateToValue, encoding);
		}
		catch (final UnsupportedEncodingException e)
		{
			encodedDateFrom = URLEncoder.encode(dateFromValue);
			encodedDateTo = URLEncoder.encode(dateToValue);
			LOG.error("Encoding using supplied scheme(" + encoding + ") failed. ", e);
		}
		// 1. Prepare data store
		String ajaxoption = TechnicalResourceProvider.MODULE_LOGIN.equals(scope) ? AUDIT_LOGIN_REQUEST
				: AUDIT_REQUEST;
		DataStore store = new QueryReadStore("productAuditStore",
				GET_AUDIT_DATA_URL
						+ "?ajaxoption="
							+ ajaxoption
							+ "&dttm_begin="
							+ encodedDateFrom
							+ "&dttm_end="
							+ encodedDateTo
							+ "&option="
							+ option
							+ "&operation="
							+ operation);
		// 2. Prepare headers
		DataGridHeader[] headers = new DataGridHeader[7];
		DataGridHeader actionHeader = new DataGridHeader(DojoWidget.ACTION_USER_COLUMN, "13%",
				Localization.getGTPString(language, DojoWidget.ACTION_USER_COLUMN),
				"misys.grid.formatHTML");
		actionHeader.addAttribute("classes", "align-center");
		headers[0] = actionHeader;
		DataGridHeader dateHeader = new DataGridHeader(DojoWidget.DATE_COLUMN, "13%",
				Localization.getGTPString(language, DojoWidget.DATE_COLUMN));
		dateHeader.addAttribute("classes", "align-center");
		headers[1] = dateHeader;
		DataGridHeader userHeader = new DataGridHeader(DojoWidget.USER_COLUMN, "15%",
				Localization.getGTPString(language, DojoWidget.USER_COLUMN),
				"misys.grid.formatSimpleHTML");
		userHeader.addAttribute("classes", "align-center");
		headers[2] = userHeader;
		DataGridHeader companyHeader = new DataGridHeader(DojoWidget.BANK_COMPANY_COLUMN, "15%",
				Localization.getGTPString(language, DojoWidget.BANK_COMPANY_COLUMN));
		if (BusinessCodes.N010_CUSTOMER.equals(currentCompanyType))
		{
			companyHeader.addAttribute("hidden", "true");
		}
		else
		{
			companyHeader.addAttribute("classes", "align-center");
		}
		headers[3] = companyHeader;
		DataGridHeader systemIdHeader = new DataGridHeader(DojoWidget.IDENTIFIER, "14%",
				Localization.getGTPString(language, DojoWidget.IDENTIFIER),
				"misys.grid.formatSimpleHTML");
		if (TechnicalResourceProvider.MODULE_LOGIN.equals(scope))
		{
			systemIdHeader.addAttribute("hidden", "true");
		}
		else
		{
			systemIdHeader.addAttribute("classes", "align-center");
		}
		headers[4] = systemIdHeader;
		DataGridHeader resultHeader = new DataGridHeader(DojoWidget.RESULT_COLUMN, "15%",
				Localization.getGTPString(language, DojoWidget.RESULT_COLUMN));
		resultHeader.addAttribute("classes", "align-center");
		headers[5] = resultHeader;
		
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			DataGridHeader IPAddressHeader = new DataGridHeader(DojoWidget.IPADDRESS_COLUMN, "15%",
					Localization.getGTPString(language, DojoWidget.IPADDRESS_COLUMN));
			IPAddressHeader.addAttribute("classes", "align-center");
			headers[6] = IPAddressHeader;
		}
		
		// 3. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes.put(
				"caption",
					Localization.getString(language, "TABLE_CAPTION_AUDIT_LOGIN_ACTIONS_LIST"));
		customAttributes.put("noDataMessage", Localization.getString(language, "TABLE_NO_AUDIT_DATA"));
		customAttributes
				.put("loadingMessage", Localization.getString(language, "TABLE_LOADING_AUDIT_DATA"));
		customAttributes.put("escapeHTMLInData", "false");
		Map comparators = new HashMap();
		comparators.put(DojoWidget.ACTION_USER_COLUMN, DojoUtils.MISYS_GRID_SORTLINKCOLUMN);
		addGridComparator(data, "productAuditGrid", comparators);
		// 4 Create the grid
		EnhancedDataGrid grid = new EnhancedDataGrid("productAuditGrid", store, headers,
				customAttributes);
		root.addElement(grid);
		root.addElement(auditDialog(data));
		Script script = new Script();
		script.removeAttribute("language");
		script.addElement("dojo.ready(function(){dojo.require('misys.system.audit');});");
		root.addElement(script);
		return root;
	}

	private boolean isExternalLiquidity(String module)
	{
		return (!KTP_MODULE.contains(module) && !LIQUIDITY_MODULE.contains(module));
	}

	private boolean isKTPLiquidityEnabled(String module)
	{
		boolean liquidityFlag = false;
		if(DefaultResourceProvider.LIQUIDITY_BACK_OFFICE_KTP && !LIQUIDITY_MODULE.contains(module)) {
			liquidityFlag = true;
		} else if (!DefaultResourceProvider.LIQUIDITY_BACK_OFFICE_KTP && !KTP_MODULE.contains(module)) {
			liquidityFlag = true;
		}
		return liquidityFlag;
	}

	/**
	 * List of audited login actions.
	 */
	public ElementContainer auditActionLoginList(RunData data)
	{
		return auditActionList(data, TechnicalResourceProvider.MODULE_LOGIN);
	}

	/**
	 * List of other audited actions.
	 */
	public ElementContainer auditActionOtherList(RunData data)
	{
		return auditActionList(data, TechnicalResourceProvider.MODULE_SCOPE_OTHER);
	}

	/**
	 * List of audited actions related to the products handling.
	 */
	public ElementContainer auditActionProductList(RunData data)
	{
		return auditActionList(data, TechnicalResourceProvider.MODULE_SCOPE_PRODUCT);
	}

	/**
	 * List of audit actions related to the System Features handling.
	 */
	public ElementContainer auditActionSystemFeaturesList(RunData data)
	{
		return auditActionList(data, TechnicalResourceProvider.MODULE_SCOPE_SYSTEMFEATURES);
	}

	/**
	 * @param data
	 * @return
	 */
	public Div auditDialog(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		Div container = new Div();
		container.setID("auditContainer");
		container.setClass("hide");
		Div auditDialogContent = new Div();
		auditDialogContent.setID("auditDialogContent");
		Div tableContainer = new Div();
		tableContainer.setID("tableContainer");
		Div dateDiv = new Div();
		dateDiv.setID("dateDiv");
		dateDiv.addElement(new B().addElement(Localization.getGTPString(language, "DATE") + ": &nbsp;"))
				.addElement(new Span().setID("dateSpan"));
		tableContainer.addElement(dateDiv);
		Div actionDiv = new Div();
		actionDiv.setID("actionDiv");
		actionDiv.addElement(
				new B().addElement(Localization.getGTPString(language, "ACTION_USER") + ": &nbsp;"))
				.addElement(new Span().setID("actionSpan"));
		tableContainer.addElement(actionDiv);
		Div userDiv = new Div();
		userDiv.setID("userDiv");
		userDiv.addElement(new B().addElement(Localization.getGTPString(language, "USER_LABEL") + NBSP))
				.addElement(new Span().setID("userSpan"));
		tableContainer.addElement(userDiv);
		Div companyDiv = new Div();
		companyDiv.setID("companyDiv");
		companyDiv
				.addElement(
						new B().addElement(Localization.getGTPString(language, "COMPANY") + ": &nbsp;"))
				.addElement(new Span().setID("companySpan"));
		tableContainer.addElement(companyDiv);
		Div resultDiv = new Div();
		resultDiv.setID("resultDiv");
		resultDiv.addElement(
				new B().addElement(Localization.getGTPString(language, "AUDIT_RESULT_LABEL") + NBSP))
				.addElement(new Span().setID("resultSpan"));
		tableContainer.addElement(resultDiv);
		
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			Div ipaddressDiv = new Div();
			ipaddressDiv.setID("ipaddressDiv");
			ipaddressDiv.addElement(
					new B().addElement(Localization.getGTPString(language, "AUDIT_IPADDRESS_LABEL") + NBSP))
					.addElement(new Span().setID("ipaddressSpan"));
			tableContainer.addElement(ipaddressDiv);
		}
		
		Div contextDiv = new Div();
		contextDiv.setID("contextDiv");
		contextDiv.addElement(
				new B().addElement(Localization.getGTPString(language, "AUDIT_CONTEXT") + " &nbsp;"))
				.addElement(new Span().setID("contextSpan"))
				.addElement(new BR())
				.addElement("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
				.addElement(new Span().setID("contextSpan"));
		tableContainer.addElement(contextDiv);
		Div productDiv = new Div();
		productDiv.setID("productDiv");
		productDiv.addElement(
				new B().addElement(Localization.getGTPString(language, "PRODUCTCODE_LABEL") + NBSP))
				.addElement(new Span().setID("productSpan"));
		tableContainer.addElement(productDiv);
		Div itemsDiv = new Div();
		itemsDiv.setID("itemsDiv");
		tableContainer.addElement(itemsDiv);
		auditDialogContent.addElement(tableContainer);
		Div buttons = new Div();
		buttons.setID("auditDialogButtons");
		buttons.setClass("dijitDialogPaneActionBar");
		DojoButton okButton = new DojoButton(Localization.getGTPString(language, "OK"));
		okButton.addAttribute("onmouseup", "dijit.byId('xhrDialog').hide()");
		okButton.setID("auditButton");
		buttons.addElement(okButton);
		container.addElement(auditDialogContent);
		container.addElement(buttons);
		return container;
	}

	/**
	 * List of audit item but login
	 *
	 * @param data
	 * @return
	 */
	public JSONObject getAuditJSON(RunData data)
	{
		// current user
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		SimpleDateFormat indfm = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		SimpleDateFormat outdfm = new SimpleDateFormat(
				Localization.getGTPString(language, "AUDIT_DATE_FORMAT"));
		// current company
		int currentCompanyId = user.getCompanyId();
		String currentCompanyType = user.getCompanyType();
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String orderCol = data.getParameters().getString(TechnicalResourceProvider.ORDER_COLUMN);
		if (StringUtils.isEmpty(orderCol)) {
			orderCol = data.getParameters().getString(TechnicalResourceProvider.CONTENT_SORT);
		}
		String searchLogin = data.getParameters().getString("login");
		String searchLogindeletedUser = data.getParameters().getString("login");
		String searchCompany = data.getParameters().getString("company");
		String searchAction = data.getParameters().getString("searchaction");
		String searchReference = data.getParameters().getString("reference");
		String searchResult = data.getParameters().getString("result");
		String finalQuery = null;
		String searchIPAddress = null;
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			searchIPAddress = data.getParameters().getString("ipaddress");
		}
		String searchSecondaryReference = data.getParameters().getString("secondaryReference");
		if ("*".equals(searchResult))
		{
			searchResult = "";
		}
		// Search Date
		Timestamp searchDateBegin = null;
		Timestamp searchDateEnd = null;
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		JSONObject jsonData = new JSONObject();
		String userBankTimeZone=null;
		
		if(!DefaultResourceProvider.DISPLAY_DATETIME_IN_USER_TIMEZONE)
		{
			 userBankTimeZone = String.valueOf(
					data.getSession()
							.getAttribute(GTPAccessControlList.SESSION_KEY + "." + USER_TIME_ZONE));
		}
		else
		{
			userBankTimeZone = (String) user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE);
		}
		try
		{
			String dateBeginString = URLDecoder
					.decode(data.getParameters().getString("dttm_begin", ""), UTF_8);
			String dateEndString = URLDecoder
					.decode(data.getParameters().getString("dttm_end", ""), UTF_8);
			if (!StringUtils.isEmpty(dateBeginString))
			{
				searchDateBegin = ConvertTools.stringDateToTimestamp(dateBeginString, language);
				searchDateBegin = DateUtils
						.convertTimeZoneDate(searchDateBegin, userBankTimeZone, TimeZone.getDefault());
			}
			if (!StringUtils.isEmpty(dateEndString))
			{
				searchDateEnd = ConvertTools.stringDateToTimestamp(dateEndString, language);
				searchDateEnd.setHours(23);
				searchDateEnd.setMinutes(59);
				searchDateEnd.setSeconds(59);
				searchDateEnd = DateUtils
						.convertTimeZoneDate(searchDateEnd, userBankTimeZone, TimeZone.getDefault());
			}
			// Build the selection list of action codes
			Select selectAction = new Select();
			selectAction.setName("searchaction");
			// Use TreeSet to delete duplicated entries
			SortedSet modules = new TreeSet(GTPRequestActionBinder.getModules(
					LIST_PRODUCT.equalsIgnoreCase(operation)
							? TechnicalResourceProvider.MODULE_SCOPE_PRODUCT
							: TechnicalResourceProvider.MODULE_SCOPE_SYSTEMFEATURES,
						TechnicalResourceProvider.MODULE_DOMAIN_CUSTOMER));
			// handling of undertaking and guarantee module as per swift version
			if(DefaultResourceProvider.isSwift2019Enabled()) {
				if(modules.contains(TechnicalResourceProvider.MODULE_BG)) {
				modules.remove(TechnicalResourceProvider.MODULE_BG);
				}
				if(modules.contains(TechnicalResourceProvider.MODULE_BR)) {
				modules.remove(TechnicalResourceProvider.MODULE_BR);
				}
			} else {
				if(modules.contains(TechnicalResourceProvider.MODULE_IU)) {
				modules.remove(TechnicalResourceProvider.MODULE_IU);
				}
				if(modules.contains(TechnicalResourceProvider.MODULE_RU)) {
				modules.remove(TechnicalResourceProvider.MODULE_RU);
				}				
			}
			// on bank side add bank's modules
			if (BusinessCodes.N010_BANK.equals(currentCompanyType)
					|| BusinessCodes.N010_BANK_GROUP.equals(currentCompanyType))
			{
				modules.addAll(
						GTPRequestActionBinder.getModules(
								LIST_PRODUCT.equalsIgnoreCase(operation)
										? TechnicalResourceProvider.MODULE_SCOPE_PRODUCT
										: TechnicalResourceProvider.MODULE_SCOPE_SYSTEMFEATURES,
									TechnicalResourceProvider.MODULE_DOMAIN_BANK));
			}
			// Loop on all modules
			if (!("LIST_OTHER".equalsIgnoreCase(operation)))
			{
				selectAction.addElement(
						new Option("*").setSelected("*".equals(searchAction)).addElement(NBSP));
			}
			StringBuilder methodsList = new StringBuilder();
			List<String> md = new ArrayList<String>();
			StringBuilder allModulesList = new StringBuilder();
			List<List<String>> choppedLists = null;
			if ((searchAction == null) || "*".equals(searchAction) || searchAction.isEmpty())
			{
				if (("LIST_OTHER".equalsIgnoreCase(operation)))
				{
					searchAction = TechnicalResourceProvider.MODULE_AJAX;
				}
				for (Iterator modulesIterator = modules.iterator(); modulesIterator.hasNext();)
				{
					String module = (String) modulesIterator.next();
					boolean fcmFlag = false;
					boolean liquidityKTPFCCFlag= false;
					boolean liquidityFcmFlag= false;
					fcmFlag = isFCMmodule(module);
					liquidityFcmFlag = isExternalLiquidity(module);
					liquidityKTPFCCFlag = isKTPLiquidityEnabled(module);
					// Check if the company has one of the module permissions
					if((hasCompanyModulePermissions(data, module) && (DefaultResourceProvider.CASH_UNIFICATION && !CASH_MODULES.contains(module)) && liquidityFcmFlag)
					   ||(hasCompanyModulePermissions(data, module) && !DefaultResourceProvider.CASH_UNIFICATION && !fcmFlag && liquidityKTPFCCFlag))
					{
						selectAction.addElement(
								new Option(module).setSelected((module).equals(searchAction))
										.addElement(Localization.getGTPString(language, module)));
					List actionsList = (List) GTPRequestActionBinder.getActionCodes().get(module);
					for (Iterator actionsIterator = actionsList.iterator(); actionsIterator.hasNext();)
					{
						md.add((String) actionsIterator.next());
					}
				 }
				}
				if (LIST_PRODUCT.equalsIgnoreCase(operation))
				{
					// code to be uncommented when OA-BPO is enabled
					// md.add(TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION);
					md.add(TechnicalResourceProvider.DELETE_BENEFICIARY_MASTER);
					md.add(TechnicalResourceProvider.SAVE_CUSTOMER_BENEFICIARY_NEW_MC);
					md.add(TechnicalResourceProvider.BATCH_INITIATION);
					md.add(TechnicalResourceProvider.BATCH_INQUIRY);
					md.add(TechnicalResourceProvider.SUBMIT_BATCH);
					md.add(TechnicalResourceProvider.BATCH_INFO);
					md.add(TechnicalResourceProvider.REJECT_SUBMISSION);
					md.add(TechnicalResourceProvider.CREATE_GROUPS);
					md.add(TechnicalResourceProvider.EDIT_ACCOUNT_GROUPS);
					md.add(TechnicalResourceProvider.DELETE_GROUP);
				}
				//Internal API to be available in the other but not in the system features 
				/*List actionsList = (List) GTPRequestActionBinder.getActionCodes().get(TechnicalResourceProvider.MODULE_INTERNAL_API);
				boolean bIsSystemFeatures = LIST_SYSTEM_FEATURES.equalsIgnoreCase(operation);
				boolean bIsOther = "LIST_OTHER".equalsIgnoreCase(operation);
				if(bIsSystemFeatures || bIsOther) {
					for (Iterator actionsIterator = actionsList.iterator(); actionsIterator.hasNext();)
					{
						if(bIsSystemFeatures) {
							md.remove(actionsIterator.next());
						} else if (bIsOther) {
							md.add((String) actionsIterator.next());
						}
					}
				}*/
				
				md.add(TechnicalResourceProvider.HISTORY_LIST_SEARCH_ACTION);
				choppedLists = StringUtil.chopped(md, LIST_SPLIT_SIZE);
				int orSize = choppedLists.size();
				for (List<String> list : choppedLists)
				{
					allModulesList.append("a.action_code");
					allModulesList.append(" IN ");
					allModulesList.append(StringUtil.listToQuotedString(list));
					if (--orSize != 0)
					{
						allModulesList.append(" OR ");
					}
				}
			}
			boolean isDefault = ((searchAction == null)
					|| "*".equals(searchAction)
						|| searchAction.isEmpty())
					&& ((dateBeginString != null) && getDefaultDate(user).equals(dateBeginString))
						&& ((dateEndString != null) && getDefaultDate(user).equals(dateEndString))
						&& ((searchReference == null) || "".equals(searchReference))
						&& ((searchResult == null) || "".equals(searchResult))
						&& ((searchLogin == null) || "".equals(searchLogin))
						&& ((searchIPAddress == null) || "".equals(searchIPAddress));
			// List of functions
			if ((searchAction != null) && !"*".equals(searchAction) && !searchAction.isEmpty() && !(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT))))
			{
				List actionsList = (List) GTPRequestActionBinder.getActionCodes().get(searchAction);
				if ((TechnicalResourceProvider.MODULE_AJAX).equals(searchAction)
						&& !actionsList.contains(TechnicalResourceProvider.GETVALIDATIONUSERSPOPUP))
				{
					actionsList.add(TechnicalResourceProvider.GETVALIDATIONUSERSPOPUP);
				}
				if ((TechnicalResourceProvider.MODULE_RU).equals(searchAction))
				{
					actionsList.add(TechnicalResourceProvider.CREATEREPORTINGFORRU);
					actionsList.add(TechnicalResourceProvider.SUBMITCOREREPORTINGRU);
					actionsList.add(TechnicalResourceProvider.SAVECOREREPORTINGRU);
				}
				if ((TechnicalResourceProvider.RUN_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_SUBMISSION).append("'");
				}
				else if ((TechnicalResourceProvider.INTERFACE_PROCESSING).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.INTERFACE_PROCESSING)
							.append("'");
				}
				else if ((TechnicalResourceProvider.DEACTIVATE_INACTIVE_USER_PROFILE).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.DEACTIVATE_INACTIVE_USER_PROFILE)
							.append("'");
				}				
				else if ((TechnicalResourceProvider.RUN_RE_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.RUN_RE_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION)
						.equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.TREASURY_MULTIPLE_FT_SUBMISSION)
						.equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.TREASURY_MULTIPLE_FT_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.TREASURY_MULTIPLE_TD_SUBMISSION)
						.equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.TREASURY_MULTIPLE_TD_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.TREASURY_MULTIPLE_FX_SUBMISSION)
						.equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.TREASURY_MULTIPLE_FX_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.RUN_DELETION).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_DELETION).append("'");
				}
				else if ((TechnicalResourceProvider.HISTORY_LIST_SEARCH_ACTION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.HISTORY_LIST_SEARCH_ACTION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.BATCH_INITIATION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.BATCH_INITIATION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.RUN_BATCH).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_BATCH).append("'");
				}
				else if ((TechnicalResourceProvider.RUN_DELETE_BATCH).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.RUN_DELETE_BATCH)
							.append("'");
				}
				else if ((TechnicalResourceProvider.BATCH_INQUIRY).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.BATCH_INQUIRY).append("'");
				}
				else if ((TechnicalResourceProvider.SUBMIT_BATCH).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.SUBMIT_BATCH).append("'");
				}
				else if ((TechnicalResourceProvider.BATCH_INFO).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.BATCH_INFO).append("'");
				}
				else if ((TechnicalResourceProvider.RUN_CANCEL).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_CANCEL).append("'");
				}
				else if(AUDIT_EXTERNAL_PRODUCT_TRUE.equals(DefaultResourceProvider.AUDIT_EXTERNAL_PRODUCT)) {
					LargeParameterData auditaction = ExternalProductUtils.auditFCMactionSearch(user,ExternalProductUtils.AUDIT_ACTION);
                    List<Map<String, String>> result = auditaction.getData();
                    Iterator <Map<String, String>> ite = result.iterator();
                    while (ite.hasNext())
                    {
                        Map<String, String> obj = ite.next();
                        if(obj.get(LargeParameterData.PARAMETER_DATA_1).equals(searchAction))
                        {
                            methodsList.append(" '").append(obj.get(LargeParameterData.PARAMETER_DATA_2)).append("' ");
                        }
                    }
            }
				else
				{
					for (Iterator actionsIterator = actionsList.iterator(); actionsIterator.hasNext();)
					{
						methodsList.append(" '").append(actionsIterator.next()).append("' ");
						if (actionsIterator.hasNext())
						{
							methodsList.append(",");
						}
					}
				}
			}
			else if (isDefault)
			{
				// code to be uncommented when OA-BPO is enabled else if
				// ((TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION) .equals(searchAction))
				// { methodsList.append("'")
				// .append(TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION) .append("'"); }
				// No data load for default search Due to SQL limitation (so many actioncodes...)
				methodsList.append("''");
			}
			// In the special case of the inquiries where the list can be huge, we build it only if at
			// least one of the search criteria offered to the user is not null RESULT LIST -----------
			// And we build the list Get a connection
			con = PoolBrokerService.getConnection();
			// Get the DB adapter
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
			// Store bind values to set to prepared statement
			List<Object> bindVarList = new ArrayList<Object>();
			// Build audit query.
			if(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT)))
			{
				query.append("(")
				.append(AUDIT_QUERY_API_1);
				if((searchAction != null) && !"*".equals(searchAction) && !searchAction.isEmpty())
				{
					query.append(" and d.product_code = ?");
					bindVarList.add(searchAction);
				}
				if((searchSecondaryReference != null) && !"*".equals(searchSecondaryReference) && !searchSecondaryReference.isEmpty())
				{
					query.append(" and d.item_id2 = ?");
					bindVarList.add(searchSecondaryReference);
				}
			}
			else
			{
				query.append("(")
					.append(AUDIT_QUERY_1);
					
			}
			query.append(" and (b.owner_id = ? or b.company_id = ? ) ");
			bindVarList.add(currentCompanyId);
			bindVarList.add(currentCompanyId);
			List<Object> localBindVarList = new ArrayList<Object>();
			StringBuilder tempQuery = null;
			if(!(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT))))
			{
				List actionsList = (List) GTPRequestActionBinder.getActionCodes().get(searchAction);
				if(actionsList != null || TechnicalResourceProvider.INTERFACE_PROCESSING.equals(searchAction)) {
				    tempQuery = commonquery(
						searchAction,
							choppedLists,
							localBindVarList,
							actionsList,
							dbAdapter);
				}
				else {
					tempQuery = auditSDKactionSearch(user, searchAction, choppedLists, localBindVarList, dbAdapter);
				}
				
				query.append(tempQuery);
				bindVarList.addAll(localBindVarList);
			}
			// We check if there are some additional parameters (inherited from the search form)
			if ((searchLogin != null) && !("".equals(searchLogin)))
			{
				query.append(" and (UPPER(c.login_id) like ? or UPPER(c.login_id) like ? ) ");
				searchLogindeletedUser = '#' + searchLogindeletedUser + '#';
				bindVarList.add(searchLogin.replace('*', '%').toUpperCase());
				bindVarList.add(searchLogindeletedUser.replace('*', '%').toUpperCase());
			}
			List<Object> localSearchBindVarList = new ArrayList<Object>();
			StringBuilder tempsearchquery = fromSearchFormQuery(
					searchCompany,
						searchReference,
						searchResult,
						searchDateBegin,
						searchDateEnd,
						dbAdapter,
						localSearchBindVarList, searchIPAddress);
			query.append(tempsearchquery);
			bindVarList.addAll(localSearchBindVarList);
			/*
			 * Fetch Interface Processing Audit Records. Login id is not available for Interface
			 * Processing actions. For all interface processing actions set the login as null.
			 */
			if (!((searchLogin != null) && !("".equals(searchLogin))))
			{
				if(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT)))
				{
					query.append(" UNION ALL(").append(AUDIT_QUERY_API_2);
					if((searchAction != null) && !"*".equals(searchAction) && !searchAction.isEmpty())
					{
						query.append(" and d.product_code = ?");
						bindVarList.add(searchAction);
					}
					if((searchSecondaryReference != null) && !"*".equals(searchSecondaryReference) && !searchSecondaryReference.isEmpty())
					{
						query.append(" and d.item_id2 = ?");
						bindVarList.add(searchSecondaryReference);
					}
				}
				else
				{
					query.append(" UNION ALL (").append(AUDIT_QUERY_2);
				}
				query.append("  and b.company_id = ? ");
				bindVarList.add(currentCompanyId);
				if(!(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT))))
				{
					query.append(tempQuery);
					bindVarList.addAll(localBindVarList);
				}
				// We check if there are some additional parameters (inherited from the search form)
				query.append(tempsearchquery);
				bindVarList.addAll(localSearchBindVarList);
			}
			// order Add the order by statement based on the parameters
			StringBuilder orderByClause = new StringBuilder();
			orderByClause.append(" order by ");
			if (StringUtils.isNotEmpty(orderCol))
			{	
				orderByClause.append(orderCol.startsWith("-") ? headerColumnMap.get(orderCol.substring(1)) + " desc ": headerColumnMap.get(orderCol) + " asc ");				
			}
			else if ((data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST))
                    && (data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST)
                            && !(data.getParameters().get(TechnicalResourceProvider.EXPORT_LIST).equals(TechnicalResourceProvider.SCREEN)))) 
			{
			  orderByClause.append(" date_time asc");
			}
			else
			{
				orderByClause.append(" date_time asc");
			}
			if ((!data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST))
					|| (data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST)
							&& data.getParameters().get(TechnicalResourceProvider.EXPORT_LIST).equals(TechnicalResourceProvider.SCREEN))) {
				String start = data.getParameters().getString("start");
				String count = data.getParameters().getString("count");
				int startIndex = Integer.parseInt(start) + 1;
				int countIndex = Integer.parseInt(count) + 1;
				int endIndex = startIndex + countIndex;
				bindVarList.add(endIndex);
				bindVarList.add(startIndex);
				finalQuery = dbAdapter.getLimitedRowsQuery(dbAdapter.getQueryWithOuterJoins(query.toString()), orderByClause.toString());
			} else {
				finalQuery = dbAdapter.getQueryWithOuterJoins(query.append(orderByClause).toString());
			}
			stmt = con.prepareStatement(finalQuery);
			Utils.bindValueToPreparedStatement(stmt, bindVarList);
			rset = stmt.executeQuery();
			jsonData.put("identifier", DojoWidget.ID_COLUMN);
			jsonData.put("label", DojoWidget.ID_COLUMN);
			JSONArray arr = new JSONArray();
			while (rset.next())
			{
				BigDecimal auditId = new BigDecimal(rset.getString(1));
				Timestamp timestamp = rset.getTimestamp(2);
				String actionCode = rset.getString(4);
				String result = rset.getString(5);
				String companyName = rset.getString(7);
				String login = rset.getString(8);
				if((!data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST))
						|| (data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST)
						  && data.getParameters().get(TechnicalResourceProvider.EXPORT_LIST).equals(TechnicalResourceProvider.SCREEN))) {
					jsonData.put("numRows", rset.getInt("count"));
				}
				// MPS-40722: Removing # from user name (which indicates deleted user) as special char
				// should not reflect in UI
				if (StringUtils.isNotEmpty(login))
				{
					login = login.replaceAll("[#]", "");
				}
				String systemId = rset.getString(9);
				String auditItemId = rset.getString("audit_item_id");
				String ipaddress = null;
				if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
					ipaddress = rset.getString(6);
				}
				String secondaryIdentifier = null;
				String eventType = null;
				String context = null;
				if(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT)))
				{
					secondaryIdentifier = rset.getString(10);
					eventType = rset.getString(11);
					context =  rset.getString(12);
					secondaryIdentifier = secondaryIdentifier != null ? SecurityUtils.encodeHTML(secondaryIdentifier) : NBSP;
					eventType = eventType != null ? eventType : NBSP;
					context = context != null ? context: NBSP;
				}else {
					context = dbAdapter.retrieveCLOB(rset, 10);
				}
				
				if(!StringUtils.isEmpty(context) && null!=context && context.indexOf(BusinessCodes.N047_LNCDS) > -1) {
					actionCode = actionCode+"_"+BusinessCodes.N047_LNCDS;
				}
				//numRows = rset.getInt(COUNT);
				(new RequestParametersSet())
						.add(new RequestParameter(TechnicalResourceProvider.OPERATION_CODE, operation))
						.add(new RequestParameter(TechnicalResourceProvider.OPTION_CODE, option))
						.add(
								new RequestParameter(TechnicalResourceProvider.FEATURE_ID,
										auditId.toString()));
				A anchorActionCode = new A("javascript:misys.showAuditDialog('"
						+ auditId.toString()
							+ "','"
							+ AUDIT_REQUEST
							+ "');");
				if(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT)))
				{
					result = result != null ? result : NBSP;
				}
				else 
				{
					if(!DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW) {
						if(result != null &&  result.equalsIgnoreCase(BusinessCodes.N019_SIGN_PART_AUTHORIZATION)) {
							result = Localization.getDecode(language, "N019", BusinessCodes.N019_SIGN_FAILURE);
						}
						else {
							result = result != null ? Localization.getDecode(language, "N019", result):NBSP;
						}
					}
					else {
							result = result != null ? Localization.getDecode(language, "N019", result):NBSP;
					}
				}
				login = login != null ? SecurityUtils.encodeHTML(login) : NBSP;
				String strtimestamp = timestamp != null ? DateUtils.convertTimeZoneDate(
						timestamp.toString(),
							TimeZone.getDefault(), 
							indfm,
							userBankTimeZone,
							outdfm)
						: NBSP;
				String productCode = StringUtils.substringBetween(systemId,"Product Code - "," ,");
				if(BusinessCodes.N001_BG.equals(productCode) && DefaultResourceProvider.isSwift2019Enabled())
				{
					String replaceProductCode = systemId.replace(BusinessCodes.N001_BG, BusinessCodes.N001_IU);
					systemId = replaceProductCode;
				}
				
				systemId = systemId != null ? SecurityUtils.encodeHTML(systemId) : NBSP;
				if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
					ipaddress = (ipaddress!= null && Utils.isValidIPAddress(ipaddress)) ? ipaddress : NBSP;
				}
				Map extraJSONProperties = new HashMap();
				if (TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION.equals(actionCode) && auditItemId != null) {
					extraJSONProperties.put(DojoWidget.ID_COLUMN, auditItemId);
				} else {
					extraJSONProperties.put(DojoWidget.ID_COLUMN, auditId);
				}
				extraJSONProperties.put(DojoWidget.DATE_COLUMN, strtimestamp);
				extraJSONProperties.put(DojoWidget.IDENTIFIER, systemId);
				if (!BusinessCodes.N010_CUSTOMER.equals(currentCompanyType))
				{
					companyName = companyName != null ? SecurityUtils.encodeHTML(companyName) : NBSP;
					extraJSONProperties.put(DojoWidget.BANK_COMPANY_COLUMN, companyName);
				}
				extraJSONProperties.put(
						DojoWidget.ACTION_USER_COLUMN,
							anchorActionCode
									.addElement(Localization.getGTPString(language, actionCode)).toString());
				extraJSONProperties.put(DojoWidget.USER_COLUMN, login);
				extraJSONProperties.put(DojoWidget.RESULT_COLUMN, result);
				if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
					extraJSONProperties.put(DojoWidget.IPADDRESS_COLUMN, ipaddress);
				}
				if(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT)))
				{
					extraJSONProperties.put(
							DojoWidget.ACTION_USER_COLUMN,actionCode);
					extraJSONProperties.put("SECONDARY_IDENTIFIER", secondaryIdentifier);
					extraJSONProperties.put("EVENTTYPE", eventType);
					extraJSONProperties.put("CONTEXT", context);
				}
				arr.put(JSONUtils.toJSON(extraJSONProperties));
				
			}
			if (GTPSecurityCheck.hasPermission(data, PermissionsResourceProvider.AUDIT_ACCESS)) {
				removeDuplicates(arr);
				jsonData.put("items", arr);
				
			}
			rset.close();
			stmt.close();
			// prevent closing twice
			stmt = null;
		}
		catch (Exception e)
		{
			String error = "Audit Action List, Query: " + query.toString();
			GTPException gtpException = new GTPException(data, error, e);
			gtpException.toECS(language, "ERROR_MSG_GLOGAL_LIST");
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return jsonData;
	}


	private boolean isFCMmodule(String module)
	{
		boolean fcmFlag =false;
		if(FCM_MODULES.contains(module))
		{
			fcmFlag = true;
		}
		return fcmFlag;
	}

	private StringBuilder fromSearchFormQuery(String searchCompany, String searchReference,
			String searchResult, Timestamp searchDateBegin, Timestamp searchDateEnd, DBAdapter dbAdapter,
			List<Object> localSearchBindVarList, String searchIPAddress)
	{
		StringBuilder query = new StringBuilder();
		if ((searchCompany != null) && !("".equals(searchCompany)))
		{
			query.append(" and UPPER(b.abbv_name) like ? ");
			localSearchBindVarList.add(searchCompany.replace('*', '%').toUpperCase());
		}
		if ((searchReference != null) && !("".equals(searchReference)))
		{
			query.append(" and UPPER(d.item_id1) like ? ");
			localSearchBindVarList.add(searchReference.replace('*', '%').toUpperCase());
		}
		if ((searchResult != null) && !("".equals(searchResult)))
		{
			query.append(" and a.result in (?) ");
			localSearchBindVarList.add(searchResult);
		}
		if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
		{
			query.append(" and a.ip_addr like ? ");
			localSearchBindVarList.add(searchIPAddress.replace('*', '%').toUpperCase());
		}
		if (searchDateBegin != null)
		{
			query.append(" and ")
					.append("a.date_time")
					.append(" >= ")
					.append(dbAdapter.toTimestamp(searchDateBegin));
		}
		if (searchDateEnd != null)
		{
			query.append(" and ")
					.append("a.date_time")
					.append(" <= ")
					.append(dbAdapter.toTimestamp(searchDateEnd));
		}
		query.append(")");
		return query;
	}

	private static StringBuilder commonquery(String searchAction, List<List<String>> choppedLists,
			List<Object> localBindVarList, List actionsList, DBAdapter dbAdapter)
	{
		StringBuilder query = new StringBuilder();
		if ((searchAction != null) && !"*".equals(searchAction) && !searchAction.isEmpty())
		{
			if (actionsList != null && (!actionsList.isEmpty()))
			{
				query.append(" and a.action_code in (");
				if(dbAdapter instanceof DBMSSQL)
				{
					query.append("'"+StringUtils.join(actionsList, "','")+"'");
				}
				else 
				{
					for (Iterator actionsIterator = actionsList.iterator(); actionsIterator.hasNext();)
					{
						query.append(" ? ");
						localBindVarList.add(actionsIterator.next());
						if (actionsIterator.hasNext())
						{
							query.append(",");
						}
					}
				}
				query.append(")");
			}
			else
			{
				query.append(" and a.action_code in (?)");
				localBindVarList.add(searchAction);
			}
		}
		else if ((choppedLists != null) && (choppedLists.size() > 0))
		{
			int orSize = choppedLists.size();
			query.append(" and (");
			for (List<String> list : choppedLists)
			{
				query.append("a.action_code IN (");	
				if(dbAdapter instanceof DBMSSQL)
				{
					query.append("'"+StringUtils.join(list, "','")+"'");
				}
				else 
				{
					for (Iterator listIterator = list.iterator(); listIterator.hasNext();)
					{
						query.append(" ? ");
						localBindVarList.add(listIterator.next());
						if (listIterator.hasNext())
						{
							query.append(",");
						}
					}
				}
				query.append(")");
				if (--orSize != 0)
				{
					query.append(" OR ");
				}
			}
			query.append(")");
		}
		return query;
	}

	/**
	 * @param data
	 * @return
	 */
	public JSONObject getAuditLoginJSON(RunData data)
	{
		// current user
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		SimpleDateFormat indfm = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		SimpleDateFormat outdfm = new SimpleDateFormat(
				Localization.getGTPString(language, "AUDIT_DATE_FORMAT"));
		// current company
		int currentCompanyId = user.getCompanyId();
		String currentCompanyType = user.getCompanyType();
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String orderCol = data.getParameters().getString(TechnicalResourceProvider.ORDER_COLUMN);
		if (StringUtils.isEmpty(orderCol)) {
			orderCol = data.getParameters().getString(TechnicalResourceProvider.CONTENT_SORT);
		}
		String searchLogin = data.getParameters().getString("login");
		String searchLogindeletedUser = data.getParameters().getString("login");
		String searchCompany = data.getParameters().getString("company");
		String searchResult = data.getParameters().getString("result");
		String searchIPAddress = null;
		String finalQuery = null;
		int numRows = 0;
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			searchIPAddress = data.getParameters().getString("ipaddress");
		}
		
		if ("*".equals(searchResult))
		{
			searchResult = "";
		}
		// Search Date
		Timestamp searchDateBegin = null;
		Timestamp searchDateEnd = null;
		StringBuilder query = new StringBuilder();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		JSONObject jsonData = new JSONObject();
		try
		{
			String userBankTimeZone =null;
			if(!DefaultResourceProvider.DISPLAY_DATETIME_IN_USER_TIMEZONE)
			{
				 userBankTimeZone = String.valueOf(
						data.getSession()
								.getAttribute(GTPAccessControlList.SESSION_KEY + "." + USER_TIME_ZONE));
			}
			else
			{
				userBankTimeZone = (String) user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE);
			}
			
			String dateBeginString = URLDecoder
					.decode(data.getParameters().getString("dttm_begin", ""), UTF_8);
			String dateEndString = URLDecoder
					.decode(data.getParameters().getString("dttm_end", ""), UTF_8);
			if (!StringUtils.isEmpty(dateBeginString))
			{
				searchDateBegin = ConvertTools.stringDateToTimestamp(dateBeginString, language);
				searchDateBegin = DateUtils
						.convertTimeZoneDate(searchDateBegin, userBankTimeZone, TimeZone.getDefault());
			}
			if (!StringUtils.isEmpty(dateEndString))
			{
				searchDateEnd = ConvertTools.stringDateToTimestamp(dateEndString, language);
				searchDateEnd.setHours(23);
				searchDateEnd.setMinutes(59);
				searchDateEnd.setSeconds(59);
				searchDateEnd = DateUtils
						.convertTimeZoneDate(searchDateEnd, userBankTimeZone, TimeZone.getDefault());
			}
			// List of functions
			StringBuilder methodsList = new StringBuilder();
			methodsList.append("'").append(AuditService.LOGIN_ACTION_CODE).append("',");
			methodsList.append("'").append(AuditService.LOGOUT_ACTION_CODE).append("'");
			// In the special case of the inquiries where the list can be huge, we build it only if at
			// least one of the search criteria offered to the user is not null RESULT LIST -----------
			// And we build the list Get a connection
			con = PoolBrokerService.getConnection();
			// Get the DB adapter
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
			// Store bind values to set to prepared statement
			List<Object> bindVarList = new ArrayList<Object>();
			// Create query string select
			query.append("Select distinct a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr,");
			query.append(" b.abbv_name, ");
			query.append(" c.login_id, d.item_id1 ");
			// from
			query.append(" from ");
			query.append(" GTP_COMPANY b, GTP_USER c, ");
			query.append(TechnicalResourceProvider.TABLE_AUDIT);
			query.append(" a ");
			query.append(" left outer join ").append(TechnicalResourceProvider.TABLE_AUDIT_ITEM);
			query.append(" d on a.audit_id = d.audit_id and d.master = '")
					.append(BusinessCodes.N034_YES)
					.append("' ");
			// where
			query.append(" where ");
			query.append(" a.user_id = c.user_id ");
			query.append(" and   a.company_id = b.company_id");
			// and audit record belongs to current company or a client/office of the current company
			query.append(" and (b.owner_id = ? or b.company_id = ? ) ");
			bindVarList.add(currentCompanyId);
			bindVarList.add(currentCompanyId);
			query.append(" and   a.action_code in (").append(methodsList.toString()).append(")");
			// We check if there are some additional parameters (inherited from the search form)
			if ((searchLogin != null) && !("".equals(searchLogin)))
			{
				query.append(" and (UPPER(c.login_id) like ? or UPPER(c.login_id) like ? ) ");
				searchLogindeletedUser = '#' + searchLogindeletedUser + '#';
				bindVarList.add(searchLogin.replace('*', '%').toUpperCase());
				bindVarList.add(searchLogindeletedUser.replace('*', '%').toUpperCase());
			}
			if ((searchCompany != null) && !("".equals(searchCompany)))
			{
				query.append(" and UPPER(b.abbv_name) like ? ");
				bindVarList.add(searchCompany.replace('*', '%').toUpperCase());
			}
			if ((searchResult != null) && !("".equals(searchResult)))
			{
				query.append(" and a.result in (?) ");
				bindVarList.add(searchResult);
			}
			if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
			{
				query.append(" and a.ip_addr like ? ");
				bindVarList.add(searchIPAddress.replace('*', '%').toUpperCase());
			}
			if (searchDateBegin != null)
			{
				query.append(" and ")
						.append("a.date_time")
						.append(" >= ")
						.append(dbAdapter.toTimestamp(searchDateBegin));
			}
			if (searchDateEnd != null)
			{
				query.append(" and ")
						.append("a.date_time")
						.append(" <= ")
						.append(dbAdapter.toTimestamp(searchDateEnd));
			}
			if (BusinessCodes.N010_BANK_GROUP.equals(currentCompanyType)
					&& ((searchLogin == null) || "".equals(searchLogin))
						&& ((searchCompany == null) || "".equals(searchCompany)))
			{
				// union anonymous user's actions is available for bankgroup
				query.append(" union ");
				query.append(
						"Select distinct a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr, ");
				query.append(" NULL, ");
				query.append(" NULL, d.item_id1 ");
				// from
				query.append(" from ");
				query.append(TechnicalResourceProvider.TABLE_AUDIT);
				query.append(" a left outer join ");
				query.append(TechnicalResourceProvider.TABLE_AUDIT_ITEM);
				query.append(" d on a.audit_id = d.audit_id and d.master = '")
						.append(BusinessCodes.N034_YES)
						.append("' ");
				// where
				query.append(" where ");
				query.append(" (a.user_id = 0 OR a.user_id is null) ");
				// ANONYMOUS USER'S ID IS 0
				query.append(" and   a.action_code in (").append(methodsList.toString()).append(")");
				if (searchDateBegin != null)
				{
					query.append(" and ")
							.append("a.date_time")
							.append(" >= ")
							.append(dbAdapter.toTimestamp(searchDateBegin));
				}
				if (searchDateEnd != null)
				{
					query.append(" and ")
							.append("a.date_time")
							.append(" <= ")
							.append(dbAdapter.toTimestamp(searchDateEnd));
				}
				if ((searchResult != null) && !("".equals(searchResult)))
				{
					query.append(" and a.result in (?) ");
					bindVarList.add(searchResult);
				}
			}
			// order Add the order by statement based on the parameters
			StringBuilder orderByClause = new StringBuilder();
			orderByClause.append(" order by ");
			if (StringUtils.isNotEmpty(orderCol))
			{
				orderByClause.append(orderCol.startsWith("-") ? headerColumnMap.get(orderCol.substring(1)) + " desc ": headerColumnMap.get(orderCol) + " asc ");
			}
			else if ((data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST))
                    && (data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST)
                      && !(data.getParameters().get(TechnicalResourceProvider.EXPORT_LIST).equals(TechnicalResourceProvider.SCREEN)))) 
			{
                orderByClause.append(" date_time asc");
            }
			else
			{
				orderByClause.append(" date_time asc");
			}			

			/*if(StringUtils.isBlank(exportList) || TechnicalResourceProvider.SCREEN.equals(exportList))
			{
				Integer start = Integer.parseInt(data.getParameters().getString(START));
				Integer count = Integer.parseInt(data.getParameters().getString(COUNT));
				bindVarList.add(start + count + 1);
				bindVarList.add(start);
			}*/
			if ((!data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST))
					|| (data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST)
							&& data.getParameters().get(TechnicalResourceProvider.EXPORT_LIST).equals(TechnicalResourceProvider.SCREEN))) {
				String start = data.getParameters().getString("start");
				String count = data.getParameters().getString("count");
				int startIndex = Integer.parseInt(start) + 1;
				int countIndex = Integer.parseInt(count) + 1;
				int endIndex = startIndex + countIndex;
				bindVarList.add(endIndex);
				bindVarList.add(startIndex);
				finalQuery = dbAdapter.getLimitedRowsQuery(dbAdapter.getQueryWithOuterJoins(query.toString()), orderByClause.toString());
			} else {
				finalQuery = dbAdapter.getQueryWithOuterJoins(query.append(orderByClause).toString());
				
			}
			stmt = con.prepareStatement(finalQuery);
			Utils.bindValueToPreparedStatement(stmt, bindVarList);
			rset = stmt.executeQuery();
			jsonData.put("identifier", DojoWidget.ID_COLUMN);
			jsonData.put("label", DojoWidget.ID_COLUMN);
			JSONArray arr = new JSONArray();
			while (rset.next())
			{
 				BigDecimal auditId = new BigDecimal(rset.getString(1));
				Timestamp timestamp = rset.getTimestamp(2);
				String actionCode = rset.getString(4);
				String result = rset.getString(5);
				String companyName = rset.getString(7);
				String login = rset.getString(8);
				// MPS-40722: Removing # from user name (which indicates deleted user) as special char
				// should not reflect in UI
				if (StringUtils.isNotEmpty(login))
				{
					login = login.replaceAll("[#]", "");
				}
				String systemId = rset.getString(9);
				String ipAddress = rset.getString(6);
				if ((!data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST))
						|| (data.getParameters().containsKey(TechnicalResourceProvider.EXPORT_LIST)
								&& data.getParameters().get(TechnicalResourceProvider.EXPORT_LIST).equals(TechnicalResourceProvider.SCREEN))) {
					numRows = rset.getInt("count");
				}
				(new RequestParametersSet())
						.add(new RequestParameter(TechnicalResourceProvider.OPERATION_CODE, operation))
						.add(new RequestParameter(TechnicalResourceProvider.OPTION_CODE, option))
						.add(
								new RequestParameter(TechnicalResourceProvider.FEATURE_ID,
										auditId.toString()));
				A anchorActionCode = new A("javascript:misys.showAuditDialog('"
						+ auditId.toString()
							+ "','"
							+ AUDIT_REQUEST
							+ "');");
				if(!DefaultResourceProvider.ENABLE_VALID_AUTHORIZERS_VIEW) {
					if( result != null &&  result.equalsIgnoreCase(BusinessCodes.N019_SIGN_PART_AUTHORIZATION)) {
						result = Localization.getDecode(language, "N019", BusinessCodes.N019_SIGN_FAILURE);
					}
					else {
						result = result != null ? Localization.getDecode(language, "N019", result):ConvertTools.EMPTY_STRING;
					}
				}
				else {
					result = result != null ? Localization.getDecode(language, "N019", result)
							: ConvertTools.EMPTY_STRING;
				}
				ipAddress = (ipAddress != null && Utils.isValidIPAddress(ipAddress)) ? ipAddress : ConvertTools.EMPTY_STRING;
				login = login != null ? SecurityUtils.encodeHTML(login) : ConvertTools.EMPTY_STRING;
				String strtimestamp = timestamp != null ? DateUtils.convertTimeZoneDate(
						timestamp.toString(),
							TimeZone.getDefault(),
							indfm,
							userBankTimeZone,
							outdfm)
						: ConvertTools.EMPTY_STRING;
				systemId = systemId != null ? SecurityUtils.encodeHTML(systemId)
						: ConvertTools.EMPTY_STRING;
				Map extraJSONProperties = new HashMap();
				extraJSONProperties.put(DojoWidget.ID_COLUMN, auditId);
				extraJSONProperties.put(DojoWidget.DATE_COLUMN, strtimestamp);
				extraJSONProperties.put(DojoWidget.IDENTIFIER, systemId);
				if (!BusinessCodes.N010_CUSTOMER.equals(currentCompanyType))
				{
					companyName = companyName != null ? SecurityUtils.encodeHTML(companyName)
							: ConvertTools.EMPTY_STRING;
					extraJSONProperties.put(DojoWidget.BANK_COMPANY_COLUMN, companyName);
				}
				extraJSONProperties.put(
						DojoWidget.ACTION_USER_COLUMN,
							anchorActionCode
									.addElement(Localization.getGTPString(language, actionCode)).toString());
				extraJSONProperties.put(DojoWidget.USER_COLUMN, login);
				extraJSONProperties.put(DojoWidget.RESULT_COLUMN, result);
				if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
					extraJSONProperties.put(DojoWidget.IPADDRESS_COLUMN, ipAddress);
				}
				arr.put(JSONUtils.toJSON(extraJSONProperties));
			}
			removeDuplicates(arr);
			jsonData.put("items", arr);
			jsonData.put("numRows", numRows);
			rset.close();
			stmt.close();
			stmt = null;
			// prevent closing twice
		}
		catch (Exception e)
		{
			String error = "Audit Action List, Query: " + query.toString();
			GTPException gtpException = new GTPException(data, error, e);
			gtpException.toECS(language, "ERROR_MSG_GLOGAL_LIST");
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return jsonData;
	}

	/**
	 * Gets the default date in string format for specified user.
	 *
	 * @param user The {@link GTPUser} user.
	 * @return the current date for the user.
	 */
	private String getDefaultDate(GTPUser user)
	{
		String userBankTimeZone = String
				.valueOf(user.getTemp(TechnicalResourceProvider.USER_BANK_TIME_ZONE));
		Timestamp searchDateBegin = Utils.getUserDate(userBankTimeZone);
		return ConvertTools.timestampToDateString(searchDateBegin, user.getLanguage());
	}

	/**
	 * Get the modules eligible for AuditLog View
	 *
	 * @param user
	 * @param scope
	 * @return
	 */
	public Set getModulesForAudit(GTPUser user, String scope)
	{
		// Use TreeSet to delete duplicated entries
		SortedSet modules = new TreeSet(GTPRequestActionBinder
				.getModules(scope, TechnicalResourceProvider.MODULE_DOMAIN_CUSTOMER));
		// handling of undertaking and guarantee module as per swift version
		if(DefaultResourceProvider.isSwift2019Enabled()) {
			if(modules.contains(TechnicalResourceProvider.MODULE_BG)) {
			modules.remove(TechnicalResourceProvider.MODULE_BG);
			}
			if(modules.contains(TechnicalResourceProvider.MODULE_BR)) {
			modules.remove(TechnicalResourceProvider.MODULE_BR);
			}
		} else {
			if(modules.contains(TechnicalResourceProvider.MODULE_IU)) {
			modules.remove(TechnicalResourceProvider.MODULE_IU);
			}
			if(modules.contains(TechnicalResourceProvider.MODULE_RU)) {
			modules.remove(TechnicalResourceProvider.MODULE_RU);
			}				
		}
		// on bank side add bank's modules
		if (BusinessCodes.N010_BANK.equals(user.getCompanyType())
				|| BusinessCodes.N010_BANK_GROUP.equals(user.getCompanyType()))
		{
			modules.addAll(
					GTPRequestActionBinder
							.getModules(scope, TechnicalResourceProvider.MODULE_DOMAIN_BANK));
		}
		return modules;
	}

	/**
	 * Check that the company has one of the module permissions
	 *
	 * @param data
	 * @param module
	 * @return true if the company has one of the module permissions, false otherwise.
	 */
	private boolean hasCompanyModulePermissions(RunData data, String module)
	{
		// Check if the company has one of the module permissions
		Vector permissions = GTPRequestActionBinder.getModulePermissions(module);
		for (int i = 0; i < permissions.size(); i++)
		{
			// if company has one of the permission
			if (GTPSecurityCheck.hasCompanyPermission(data, (String) permissions.get(i)))
			{
				return true;
			}
		}
		return false;
	}
	
	public JSONObject auditActionExport(RunData data)
	{
		JSONObject jsonData = new JSONObject();
		GTPUser user = (GTPUser)data.getUser();
		String language = user.getLanguage();
		
		String orderCol 	= data.getParameters().getString(TechnicalResourceProvider.ORDER_COLUMN);
		String orderType 	= data.getParameters().getString(TechnicalResourceProvider.ORDER_TYPE);
		String searchLogin 		= data.getParameters().getString("login");
		String searchCompany 	= data.getParameters().getString("company");
		String searchResult 	= data.getParameters().getString("result");
		String searchReference = data.getParameters().getString("reference"); 
		if ("*".equals(searchResult))
		{
			searchResult = "";
		}
		String searchIPAddress = null;
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			searchIPAddress = data.getParameters().getString("ipaddress");
		}
		String dateBeginString = null;
		String dateEndString = null;
		int currentCompanyId = user.getCompanyId();
		boolean isBank = GTPSecurity.isBank(data);
		String currentCompanyType = user.getCompanyType();
		boolean paramFirstTime 		= ((orderCol == null) && (orderType == null) && (searchLogin == null) && (searchResult == null) && (searchCompany == null) && (searchIPAddress == null));
		Timestamp searchDateBegin 	= null;
		Timestamp searchDateEnd 	= null;
		if (paramFirstTime)
		{
			searchDateBegin = searchDateEnd = Utils.getUserDate(user.getTimeZone());
		}
		else
		{
			dateBeginString = data.getParameters().getString("dttm_begin");
			
			if ((dateBeginString != null) && (! "null".equals(dateBeginString)))
			{
				searchDateBegin = ConvertTools.stringDateToTimestamp(dateBeginString, language);				
			}
			
			dateEndString = data.getParameters().getString("dttm_end");
			if ((dateEndString != null) && (! "null".equals(dateEndString)))
			{
				searchDateEnd =	ConvertTools.stringDateToTimestamp(dateEndString, language);
			}
		}
		
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		String query = null;

		try
		{
			con = PoolBrokerService.getConnection();
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
			StringBuffer methodsList = new StringBuffer();
			// Vector is never null.
			Iterator actionsIterator = ((Vector) GTPRequestActionBinder.getActionCodes().get(TechnicalResourceProvider.MODULE_LOGIN)).iterator();
			while (actionsIterator.hasNext())
			{
				methodsList.append(" '").append(actionsIterator.next()).append("' ");
				if (actionsIterator.hasNext())
				{
					methodsList.append(",");
				}
			
			}
			
			String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
			
			if (BindingCodesResourceProvider.OPERATION_LIST_LOGIN.equals(operation))
			{
				List<Object> bindVarList = new ArrayList<Object>();
				bindVarList.add(currentCompanyId);
				bindVarList.add(currentCompanyId);
				if ((searchLogin != null) && !("".equals(searchLogin)))
				{
					bindVarList.add(searchLogin.replace('*', '%').toUpperCase());
				}
				if ((searchCompany != null) && !("".equals(searchCompany)))
				{
					bindVarList.add(searchCompany.replace('*', '%').toUpperCase());
				}
				if ((searchResult != null) && !("".equals(searchResult)))
				{
					bindVarList.add(searchResult);
				}
				if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
				{
					bindVarList.add(searchIPAddress.replace('*', '%').toUpperCase());
				}
				
				if (BusinessCodes.N010_BANK_GROUP.equals(currentCompanyType)
						&& ((searchLogin == null) || "".equals(searchLogin))
							&& ((searchCompany == null) || "".equals(searchCompany)))
				{
					if ((searchLogin != null) && !("".equals(searchLogin)))
					{
						bindVarList.add(searchLogin.replace('*', '%').toUpperCase());
					}
					if ((searchCompany != null) && !("".equals(searchCompany)))
					{
						bindVarList.add(searchCompany.replace('*', '%').toUpperCase());
					}
					if ((searchResult != null) && !("".equals(searchResult)))
					{
						bindVarList.add(searchResult);
					}
					if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
					{
						bindVarList.add(searchIPAddress.replace('*', '%').toUpperCase());
					}
				}
				stmt = con.prepareStatement(dbAdapter.getQueryWithOuterJoins(getLoginQuery(data)));
				Utils.bindValueToPreparedStatement(stmt, bindVarList);			
			}
			else
			{
				List<Object> bindVarList = new ArrayList<>();
				bindVarList.add(currentCompanyId);
				bindVarList.add(currentCompanyId);

				// We check if there are some additional parameters (inherited
				// from the search form)
				if ((searchLogin != null) && !("".equals(searchLogin)))
				{
					bindVarList.add(searchLogin.replace('*', '%').toUpperCase());
				}
				if ((searchCompany != null) && !("".equals(searchCompany)))
				{
					bindVarList.add(searchCompany.replace('*', '%').toUpperCase());
				}
				if ((searchReference != null) && !("".equals(searchReference)))
				{
					bindVarList.add(searchReference.replace('*', '%').toUpperCase());
				}
				if ((searchResult != null) && !("".equals(searchResult)))
				{
					bindVarList.add(searchResult);
				}
				if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
				{
					bindVarList.add(searchIPAddress.replace('*', '%').toUpperCase());
				}
				
				if (!((searchLogin != null) && !("".equals(searchLogin))))
				{
					bindVarList.add(currentCompanyId);
					if ((searchCompany != null) && !("".equals(searchCompany)))
					{
						bindVarList.add(searchCompany.replace('*', '%').toUpperCase());
					}
					if ((searchReference != null) && !("".equals(searchReference)))
					{
						bindVarList.add(searchReference.replace('*', '%').toUpperCase());
					}
					if ((searchResult != null) && !("".equals(searchResult)))
					{
						bindVarList.add(searchResult);
					}
					if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
					{
						bindVarList.add(searchIPAddress.replace('*', '%').toUpperCase());
					}
				}
				
				stmt = con.prepareStatement(dbAdapter.getQueryWithOuterJoins(getQuery(data)));
				Utils.bindValueToPreparedStatement(stmt, bindVarList);
			}
			
			String output = data.getParameters().getString("export_list");
			int maxLines = output.equals(BusinessCodes.N031_EXPORT_PDF) ? 10000 : 65000; // more for csv and xls
			maxLines = JetspeedResources.getInt("balance.export." + output, maxLines);
			
			rset = stmt.executeQuery();
			
			JSONArray jsonArray = new JSONArray();
			String exportList = data.getParameters().getString("export_list");
			if (exportList != null && !exportList.equals(BusinessCodes.N031_EXPORT_PDF))
			{
					jsonData.put("identifier", DojoWidget.ID_COLUMN);
					jsonData.put("label", DojoWidget.ID_COLUMN);
			}
			
			while (rset.next())
			{
				Timestamp timestamp = rset.getTimestamp(2);
				SimpleDateFormat indfm = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				SimpleDateFormat outdfm = new SimpleDateFormat(Localization.getGTPString(
						language,
							"AUDIT_DATE_FORMAT"));
				String strtimestamp = timestamp != null ? DateUtils.convertTimeZoneDate(
						timestamp.toString(),
							TimeZone.getDefault(),
							indfm,
							user.getTimeZone(),
							outdfm) : ConvertTools.EMPTY_STRING;
				Calendar calendar = Calendar.getInstance();
		        TimeZone fromTimeZone = calendar.getTimeZone();
		        boolean blnBeginDisplay = true;
		        boolean blnEndDisplay = true;
		        	        
		        String tz = user.getTimeZone();
		        TimeZone toTimeZone = TimeZone.getTimeZone(tz);
		        
		        Date usrActionDate = Utils.ConvertTimeZone(timestamp.getTime(), fromTimeZone, toTimeZone);				        
		        Date usrActionDatePart = new Date(usrActionDate.getYear(), usrActionDate.getMonth(), usrActionDate.getDate());
		        
		        if (searchDateBegin != null)
		        {
		        	Date searchBeginDatePart = new Date(searchDateBegin.getYear(), searchDateBegin.getMonth(), searchDateBegin.getDate());
		        	if(!(usrActionDatePart.equals(searchBeginDatePart) || usrActionDatePart.after(searchBeginDatePart)))
		        	{
		        		blnBeginDisplay = false;
		        	}
		        }
		        
		        if (searchDateEnd != null)
				{
					Date searchEndDatePart = new Date(searchDateEnd.getYear(), searchDateEnd.getMonth(), searchDateEnd.getDate());
					if(!(usrActionDatePart.equals(searchEndDatePart) || usrActionDatePart.before(searchEndDatePart)))
		        	{
						blnEndDisplay = false;
		        	}
					
				}
		        if(!(blnBeginDisplay && blnEndDisplay))
		        {
		        	continue;
		        }			        
				
		        JSONObject jsonObj = new JSONObject();
				if (BindingCodesResourceProvider.OPERATION_LIST_LOGIN.equals(operation))
				{
					jsonObj.put("ACTION", Localization.getGTPString(language, rset.getString(4)));
					jsonObj.put("DATE", strtimestamp);
					if ((rset.getString(8) != null) && !(rset.getString(8).isEmpty())) 
					{
						jsonObj.put("USER", rset.getString(8));
					}
					else
					{
						jsonObj.put("USER", "");
					}
					if (isBank)
					{	
						String companyName = rset.getString(7);
						companyName = companyName != null ? SecurityUtils.encodeHTML(companyName) : "";
						jsonObj.put(BANKANDCOMPANY, companyName);
					}
					String result = rset.getString(5);
					result = result != null ? Localization.getDecode(language, "N019", result) : NBSP;
					jsonObj.put("RESULT", result);
					if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
						String ipAddress = rset.getString(6);
						if ((ipAddress != null) && !(ipAddress.isEmpty()) && Utils.isValidIPAddress(ipAddress)) 
						{
							jsonObj.put("IPADDRESS", ipAddress);
						}
						else
						{
							jsonObj.put("IPADDRESS", "");
						}
					}
					jsonObj.put("IDENTIFIER", "");
				}
				else if (BindingCodesResourceProvider.OPERATION_LIST_PRODUCT.equals(operation) || BindingCodesResourceProvider.OPERATION_LIST_OTHER.equals(operation))
				{
					jsonObj.put("ACTION", Localization.getGTPString(language, rset.getString(4)));
					jsonObj.put("DATE", strtimestamp);
					if ((rset.getString(8) != null) && !(rset.getString(8).isEmpty())) 
					{
						jsonObj.put("USER", rset.getString(8));
					}
					else
					{
						jsonObj.put("USER", "");
					}
					if (isBank)
					{	
						String companyName = rset.getString(7);
						companyName = companyName != null ? SecurityUtils.encodeHTML(companyName) : "";
						jsonObj.put(BANKANDCOMPANY, companyName);
					}
					if ((rset.getString(9) != null) && !(rset.getString(9).isEmpty())) 
					{
						jsonObj.put("IDENTIFIER", rset.getString(9));
					}
					else {
						jsonObj.put("IDENTIFIER", "");
					}
					String result = rset.getString(5);
					result = result != null ? Localization.getDecode(language, "N019", result) : NBSP;
					jsonObj.put("RESULT", result);
					if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
						String ipAddress = rset.getString(6);
						if ((ipAddress != null) && !(ipAddress.isEmpty()) && Utils.isValidIPAddress(ipAddress)) 
						{
							jsonObj.put("IPADDRESS", ipAddress);
						}
						else
						{
							jsonObj.put("IPADDRESS", "");
						}
					}
				}
				else if (BindingCodesResourceProvider.OPERATION_LIST_SYSTEM_FEATURES.equals(operation))
				{
					jsonObj.put("ACTION", Localization.getGTPString(language, rset.getString(4)));
					jsonObj.put("DATE", strtimestamp);
					if ((rset.getString(8) != null) && !(rset.getString(8).isEmpty())) 
					{
						jsonObj.put("USER", rset.getString(8));
					}
					else
					{
						jsonObj.put("USER", "");
					}
					if (isBank)
					{	
						String companyName = rset.getString(7);
						companyName = companyName != null ? SecurityUtils.encodeHTML(companyName) : "";
						jsonObj.put(BANKANDCOMPANY, companyName);
					}
					String result = rset.getString(5);
					result = result != null ? Localization.getDecode(language, "N019", result) : NBSP;
					jsonObj.put("RESULT", result);
					if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
						String ipAddress = rset.getString(6);
						if ((ipAddress != null) && !(ipAddress.isEmpty()) && Utils.isValidIPAddress(ipAddress)) 
						{
							jsonObj.put("IPADDRESS", ipAddress);
						}
						else
						{
							jsonObj.put("IPADDRESS", "");
						}
					}
					if ((rset.getString(9) != null) && !(rset.getString(9).isEmpty())) 
					{
						jsonObj.put("IDENTIFIER", rset.getString(9));
					}
					else
						jsonObj.put("IDENTIFIER", "");
				}
				jsonArray.put(jsonObj);
			}
			removeDuplicates(jsonArray);
			jsonData.put("items", jsonArray);

			 
			
		}
		catch (Exception e)
		{
			query = (query == null ? "??" : query);
			String error = "Audit Action List Export - Query: " + query;
			//GTPException gtpException = new GTPException(data, error, e);
			//return gtpException.toECS(language, "ERROR_MSG_GLOGAL_LIST");
			LOG.error(error, e);
		}
		finally
		{
			Utils.closeResources(con, stmt,rset);               
		}

		return jsonData;	
	}

	protected void removeDuplicates(JSONArray jsonArray) {
        Set<JSONObject> uniqueObjects = IntStream.range(0, jsonArray.length())
                .mapToObj(jsonArray::getJSONObject)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        jsonArray.clear();
        uniqueObjects.forEach(jsonArray::put);
	}
	
	private String getLoginQuery(RunData data)
	{	
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		StringBuffer query = new StringBuffer();
		// current company
		int currentCompanyId = user.getCompanyId();
		String currentCompanyType = user.getCompanyType();
		String orderType = " asc ";
		String orderColumn = "date_time";
		String orderCol = data.getParameters().getString(TechnicalResourceProvider.CONTENT_SORT);
		String exportList = data.getParameters().getString(TechnicalResourceProvider.EXPORT_LIST);
		String searchLogin = data.getParameters().getString("login");
		String searchLogindeletedUser = data.getParameters().getString("login");
		String searchCompany = data.getParameters().getString("company");
		String searchIPAddress = null;
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			searchIPAddress = data.getParameters().getString("ipaddress");
		}
		String searchResult = data.getParameters().getString("result");
		if ("*".equals(searchResult))
		{
			searchResult = "";
		}
		
		Timestamp searchDateBegin = null;
		Timestamp searchDateEnd = null;
		// Get the DB adapter
		DBAdapter dbAdapter = null;
		try {
		
			
		dbAdapter = PoolBrokerService.getDBAdapter();
		
		String dateBeginString = URLDecoder.decode(
				data.getParameters().getString("dttm_begin", ""),
					UTF_8);
		String dateEndString = URLDecoder.decode(
				data.getParameters().getString("dttm_end", ""),
					UTF_8);

		if (!StringUtils.isEmpty(dateBeginString))
		{
			searchDateBegin = ConvertTools.stringDateToTimestamp(dateBeginString, language);
			searchDateBegin = DateUtils.convertTimeZoneDate(
					searchDateBegin,
						user.getTimeZone(),
						TimeZone.getDefault());
		}
		/*else
		{
			searchDateBegin = Utils.getUserDate(user.getTimeZone());
			dateBeginString = ConvertTools.timestampToDateString(searchDateBegin, language);
		}*/

		if (!StringUtils.isEmpty(dateEndString))
		{
			searchDateEnd = ConvertTools.stringDateToTimestamp(dateEndString, language);
			searchDateEnd.setHours(23);
			searchDateEnd.setMinutes(59);
			searchDateEnd.setSeconds(59);
			searchDateEnd = DateUtils.convertTimeZoneDate(
					searchDateEnd,
						user.getTimeZone(),
						TimeZone.getDefault());
		}

		// List of functions
					StringBuffer methodsList = new StringBuffer();
					methodsList.append("'").append(AuditService.LOGIN_ACTION_CODE).append("',");
					methodsList.append("'").append(AuditService.LOGOUT_ACTION_CODE).append("'");

					// In the special case of the inquiries where the list can be huge,
					// we build it
					// only if at least one of the search criteria offered to the user
					// is not null
					// RESULT LIST
					// -----------

					// And we build the list


					// Store bind values to set to prepared statement
					List<Object> bindVarList = new ArrayList<Object>();

					// Create query string
					// select
					query.append("Select distinct a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr,");
					query.append(" b.abbv_name, ");
					query.append(" c.login_id, d.item_id1 ");
					// from
					query.append(" from ");

					query.append(" GTP_COMPANY b, GTP_USER c, ");
					query.append(TechnicalResourceProvider.TABLE_AUDIT);
					query.append(" a ");
					query.append(" left outer join ").append(TechnicalResourceProvider.TABLE_AUDIT_ITEM);
					query.append(" d on a.audit_id = d.audit_id and d.master = '")
							.append(BusinessCodes.N034_YES)
							.append("' ");
					// where
					query.append(" where ");
					query.append(" a.user_id = c.user_id ");
					query.append(" and   a.company_id = b.company_id");
					// and audit record belongs to current company or a
					// client/office of the current company
					query.append(" and (b.owner_id = ? or b.company_id = ? ) ");
					bindVarList.add(currentCompanyId);
					bindVarList.add(currentCompanyId);
					query.append(" and   a.action_code in (").append(methodsList.toString()).append(")");
					// We check if there are some additional parameters (inherited
					// from the search form)
					if ((searchLogin != null) && !("".equals(searchLogin)))
					{
						query.append(" and (UPPER(c.login_id) like ? or UPPER(c.login_id) like ? ) ");
						searchLogindeletedUser = '#' + searchLogindeletedUser + '#';
						bindVarList.add(searchLogin.replace('*', '%').toUpperCase());
						bindVarList.add(searchLogindeletedUser.replace('*', '%').toUpperCase());
					}
					if ((searchCompany != null) && !("".equals(searchCompany)))
					{
						query.append(" and UPPER(b.abbv_name) like ? ");
						bindVarList.add(searchCompany.replace('*', '%').toUpperCase());
					}
					if ((searchResult != null) && !("".equals(searchResult)))
					{
						query.append(" and a.result in (?) ");
						bindVarList.add(searchResult);
					}
					if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
					{
						query.append(" and a.ip_addr like ? ");
						bindVarList.add(searchIPAddress.replace('*', '%').toUpperCase());
					}
					if (searchDateBegin != null)
					{
						query.append(" and ")
								.append("a.date_time")
								.append(" >= ")
								.append(dbAdapter.toTimestamp(searchDateBegin));
					}
					if (searchDateEnd != null)
					{
						query.append(" and ")
								.append("a.date_time")
								.append(" <= ")
								.append(dbAdapter.toTimestamp(searchDateEnd));
					}

					if (BusinessCodes.N010_BANK_GROUP.equals(currentCompanyType)
							&& ((searchLogin == null) || "".equals(searchLogin))
								&& ((searchCompany == null) || "".equals(searchCompany)))
					{
						query.append(" union ");
						// select
						query.append("Select distinct a.audit_id, a.date_time, a.type, a.action_code, a.result, a.ip_addr, ");
						query.append(" NULL, ");
						query.append(" NULL, d.item_id1 ");
						// from
						query.append(" from ");
						query.append(TechnicalResourceProvider.TABLE_AUDIT);
						query.append(" a left outer join ");
						query.append(TechnicalResourceProvider.TABLE_AUDIT_ITEM);
						query.append(" d on a.audit_id = d.audit_id and d.master = '")
								.append(BusinessCodes.N034_YES)
								.append("' ");
						// where
						query.append(" where ");
						query.append(" (a.user_id = 0 OR a.user_id is null) ");
						// ANONYMOUS USER'S ID IS 0

						query.append(" and   a.action_code in (").append(methodsList.toString()).append(")");
						if ((searchLogin != null) && !("".equals(searchLogin)))
						{
							query.append(" and UPPER(c.login_id) like ? ");
						}
						if ((searchCompany != null) && !("".equals(searchCompany)))
						{
							query.append(" and UPPER(b.abbv_name) like ? ");
						}
						if ((searchResult != null) && !("".equals(searchResult)))
						{
							query.append(" and a.result in (?) ");
						}
						if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
						{
							query.append(" and a.ip_addr like ? ");
						}
						if (searchDateBegin != null)
						{
							query.append(" and ")
									.append("a.date_time")
									.append(" >= ")
									.append(dbAdapter.toTimestamp(searchDateBegin));
						}
						if (searchDateEnd != null)
						{
							query.append(" and ")
									.append("a.date_time")
									.append(" <= ")
									.append(dbAdapter.toTimestamp(searchDateEnd));
						}
					}
					// order
					// Add the order by statement based on the parameters
					if (StringUtils.isNotBlank(orderCol))
					{
						if(orderCol.startsWith("-"))
						{
							orderType = " desc ";
							orderColumn = headerColumnMap.get(orderCol.substring(orderCol.indexOf('-')+1));
						}
						else
						{
							orderColumn = headerColumnMap.get(orderCol);
						}
						
					}
					if(StringUtils.isBlank(orderColumn))
					{
						orderColumn = "date_time";
					}
	
		}catch (Exception e) {
			LOG.error("Error while quering Audit data for login ", e);				
		}
		if(StringUtils.isBlank(exportList) || TechnicalResourceProvider.SCREEN.equals(exportList))
		{
			return dbAdapter.getLimitedRowsQuery(dbAdapter.getQueryWithOuterJoins(query.toString()), "order by "+  orderColumn+orderType);
		}
		else
		{
			query.append(" order by 2 asc ");
			return query.toString();
		}
		
	}
	
	private String getQuery(RunData data)
	{	
		// current user
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();

		// current company
		String currentCompanyType = user.getCompanyType();
		String orderType = " asc ";
		String orderColumn = "date_time";
		String exportList = data.getParameters().getString(TechnicalResourceProvider.EXPORT_LIST);
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		String orderCol = data.getParameters().getString(TechnicalResourceProvider.CONTENT_SORT);

		String searchLogin = data.getParameters().getString("login");
		String searchCompany = data.getParameters().getString("company");
		String searchAction = data.getParameters().getString("searchaction");
		String searchReference = data.getParameters().getString("reference");
		String searchResult = data.getParameters().getString("result");
		String searchIPAddress = null;
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			searchIPAddress = data.getParameters().getString("ipaddress");
		}
		if ("*".equals(searchResult))
		{
			searchResult = "";
		}

		// Search Date
		Timestamp searchDateBegin = null;
		Timestamp searchDateEnd = null;
		// Get the DB adapter
		DBAdapter dbAdapter = null;
		StringBuffer query = new StringBuffer(); 
		try {
		
			
			dbAdapter = PoolBrokerService.getDBAdapter();
		
			String dateBeginString = URLDecoder.decode(
					data.getParameters().getString("dttm_begin", ""),
						UTF_8);
			String dateEndString = URLDecoder.decode(
					data.getParameters().getString("dttm_end", ""),
						UTF_8);

			if (!StringUtils.isEmpty(dateBeginString))
			{
				searchDateBegin = ConvertTools.stringDateToTimestamp(dateBeginString, language);
				searchDateBegin = DateUtils.convertTimeZoneDate(
						searchDateBegin,
							user.getTimeZone(),
							TimeZone.getDefault());
			}
			if (!StringUtils.isEmpty(dateEndString))
			{
				searchDateEnd = ConvertTools.stringDateToTimestamp(dateEndString, language);
				searchDateEnd.setHours(23);
				searchDateEnd.setMinutes(59);
				searchDateEnd.setSeconds(59);
				searchDateEnd = DateUtils.convertTimeZoneDate(
						searchDateEnd,
							user.getTimeZone(),
							TimeZone.getDefault());
			}

			// Build the selection list of action codes
			Select selectAction = new Select();
			selectAction.setName("searchaction");

			// Use TreeSet to delete duplicated entries
			TreeSet modules = new TreeSet(
					GTPRequestActionBinder.getModules(
							"LIST_PRODUCT".equalsIgnoreCase(operation) ? TechnicalResourceProvider.MODULE_SCOPE_PRODUCT
									: TechnicalResourceProvider.MODULE_SCOPE_SYSTEMFEATURES,
								TechnicalResourceProvider.MODULE_DOMAIN_CUSTOMER));

			// on bank side add bank's modules
			if (BusinessCodes.N010_BANK.equals(currentCompanyType)
					|| BusinessCodes.N010_BANK_GROUP.equals(currentCompanyType))
			{
				modules.addAll(GTPRequestActionBinder.getModules(
						"LIST_PRODUCT".equalsIgnoreCase(operation) ? TechnicalResourceProvider.MODULE_SCOPE_PRODUCT
								: TechnicalResourceProvider.MODULE_SCOPE_SYSTEMFEATURES,
							TechnicalResourceProvider.MODULE_DOMAIN_BANK));
			}

			// Loop on all modules
			selectAction.addElement(new Option("*").setSelected("*".equals(searchAction)).addElement(
					NBSP));

			StringBuilder methodsList = new StringBuilder();
			List<String> md = new ArrayList<>();
			StringBuilder allModulesList = new StringBuilder();
			List<List<String>> choppedLists = null;

			if ((searchAction == null) || "*".equals(searchAction) || searchAction.isEmpty())
			{
				for (Iterator modulesIterator = modules.iterator(); modulesIterator.hasNext();)
				{
					String module = (String) modulesIterator.next();

					// Check if the company has one of the module permissions
					if (hasCompanyModulePermissions(data, module))
					{
						selectAction.addElement(new Option(module).setSelected(
								(module).equals(searchAction)).addElement(
								Localization.getGTPString(language, module)));
					}
					List actionsList = (List) GTPRequestActionBinder.getActionCodes().get(module);
					for (Iterator actionsIterator = actionsList.iterator(); actionsIterator.hasNext();)
					{
						md.add((String) actionsIterator.next());

					}
				}
				md.add("ReportDesignerMultipleTemplateSubmission");
				md.add(TechnicalResourceProvider.RUN_SUBMISSION);
				md.add(TechnicalResourceProvider.RUN_RE_SUBMISSION);
				md.add(TechnicalResourceProvider.INTERFACE_PROCESSING);
				md.add(TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION);
				md.add(TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION);
				md.add(TechnicalResourceProvider.TREASURY_MULTIPLE_FT_SUBMISSION);
				md.add(TechnicalResourceProvider.TREASURY_MULTIPLE_FX_SUBMISSION);
				md.add(TechnicalResourceProvider.TREASURY_MULTIPLE_TD_SUBMISSION);
				md.add(TechnicalResourceProvider.RUN_DELETION);
				md.add(TechnicalResourceProvider.HISTORY_LIST_SEARCH_ACTION);
				md.add(TechnicalResourceProvider.RUN_BATCH);
				md.add(TechnicalResourceProvider.RUN_DELETE_BATCH);
				md.add(TechnicalResourceProvider.RUN_CANCEL);
				md.add(TechnicalResourceProvider.SAVE_CUSTOMER_BENEFICIARY_UPLOAD_MC);
				choppedLists = StringUtil.chopped(md, LIST_SPLIT_SIZE);
				int orSize = choppedLists.size();
				for (List<String> list : choppedLists)
				{
					allModulesList.append("a.action_code");
					allModulesList.append(" IN ");
					allModulesList.append(StringUtil.listToQuotedString(list));
					if (--orSize != 0)
					{
						allModulesList.append(" OR ");
					}
				}
			}

			boolean isDefault = ((searchAction == null) || "*".equals(searchAction) || searchAction.isEmpty())
					&& ((dateBeginString != null) && getDefaultDate(user).equals(dateBeginString))
						&& ((dateEndString != null) && getDefaultDate(user).equals(dateEndString))
						&& ((searchReference == null) || "".equals(searchReference))
						&& ((searchResult == null) || "".equals(searchResult))
						&& ((searchLogin == null) || "".equals(searchLogin))
						&& ((searchIPAddress == null) || "".equals(searchIPAddress));

			// List of functions
			if ((searchAction != null) && !"*".equals(searchAction) && !searchAction.isEmpty())
			{
				List actionsList = (List) GTPRequestActionBinder.getActionCodes().get(searchAction);
				if ((TechnicalResourceProvider.RUN_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_SUBMISSION).append("'");
				}
				else if ((TechnicalResourceProvider.INTERFACE_PROCESSING).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.INTERFACE_PROCESSING)
							.append("'");
				}
				else if ((TechnicalResourceProvider.RUN_RE_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.RUN_RE_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.ENTITY_MIGRATION_MULTIPLE_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.ASSIGN_ENTITY_MULTIPLE_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.TREASURY_MULTIPLE_FT_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.TREASURY_MULTIPLE_FT_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.TREASURY_MULTIPLE_TD_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.TREASURY_MULTIPLE_TD_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.TREASURY_MULTIPLE_FX_SUBMISSION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.TREASURY_MULTIPLE_FX_SUBMISSION)
							.append("'");
				}
				else if ((TechnicalResourceProvider.RUN_DELETION).equals(searchAction))
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_DELETION).append("'");
				}
				else if ((TechnicalResourceProvider.HISTORY_LIST_SEARCH_ACTION).equals(searchAction))
				{
					methodsList.append("'")
							.append(TechnicalResourceProvider.HISTORY_LIST_SEARCH_ACTION)
							.append("'");
				}else if ((TechnicalResourceProvider.RUN_BATCH).equals(searchAction)) 
				{
					
					methodsList.append("'").append(TechnicalResourceProvider.RUN_BATCH).append("'");
					
				} else if ((TechnicalResourceProvider.RUN_DELETE_BATCH).equals(searchAction)) 
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_DELETE_BATCH).append("'");
				} else if ((TechnicalResourceProvider.RUN_CANCEL).equals(searchAction)) 
				{
					methodsList.append("'").append(TechnicalResourceProvider.RUN_CANCEL).append("'");
				} 
				
				else
				{
					for (Iterator actionsIterator = actionsList.iterator(); actionsIterator.hasNext();)
					{
						methodsList.append(" '").append(actionsIterator.next()).append("' ");
						if (actionsIterator.hasNext())
						{
							methodsList.append(",");
						}
					}
				}
			}
			else if (isDefault)
			{
				// No data load for default search
				// Due to SQL limitation (so many actioncodes...)
				methodsList.append("''");
			}

			// Build audit query.
			query.append("(")
					.append(AUDIT_QUERY_1)
					.append(" and (b.owner_id = ? or b.company_id = ? ) ");

			if ((searchAction != null) && !"*".equals(searchAction) && !searchAction.isEmpty())
			{
				query.append(" and a.action_code in (").append(methodsList.toString()).append(")");
			}
			else if ((choppedLists != null) && !choppedLists.isEmpty())
			{
				query.append(new StringBuffer(" and (").append(allModulesList.toString()).append(")"));
			}

			// We check if there are some additional parameters (inherited
			// from the search form)
			if ((searchLogin != null) && !("".equals(searchLogin)))
			{
				query.append(" and UPPER(c.login_id) like ? ");
			}
			if ((searchCompany != null) && !("".equals(searchCompany)))
			{
				query.append(" and UPPER(b.abbv_name) like ? ");
			}
			if ((searchReference != null) && !("".equals(searchReference)))
			{
				query.append(" and UPPER(d.item_id1) like ? ");
			}
			if ((searchResult != null) && !("".equals(searchResult)))
			{
				query.append(" and a.result in (?) ");
			}
			if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
			{
				query.append(" and a.ip_addr like ? ");
			}
			if (searchDateBegin != null)
			{
				query.append(" and ")
						.append("a.date_time")
						.append(" >= ")
						.append(dbAdapter.toTimestamp(searchDateBegin));
			}
			if (searchDateEnd != null)
			{
				query.append(" and ")
						.append("a.date_time")
						.append(" <= ")
						.append(dbAdapter.toTimestamp(searchDateEnd));
			}
			query.append(")");

			/*
			 * Fetch Interface Processing Audit Records.
			 * Login id is not available for Interface Processing actions.
			 * For all interface processing actions set the login as null.
			 */
			if (!((searchLogin != null) && !("".equals(searchLogin))))
			{
				query.append(" UNION ALL (").append(AUDIT_QUERY_2).append("  and b.company_id = ? ");

				if ((searchAction != null) && !"*".equals(searchAction) && !searchAction.isEmpty())
				{
					query.append(" and a.action_code in (").append(methodsList.toString()).append(")");
				}
				else if ((choppedLists != null) && !choppedLists.isEmpty())
				{
					query.append(new StringBuffer(" and (").append(allModulesList.toString())
							.append(")"));
				}

				// We check if there are some additional parameters (inherited
				// from the search form)
				if ((searchCompany != null) && !("".equals(searchCompany)))
				{
					query.append(" and UPPER(b.abbv_name) like ? ");
				}
				if ((searchReference != null) && !("".equals(searchReference)))
				{
					query.append(" and UPPER(d.item_id1) like ? ");
				}
				if ((searchResult != null) && !("".equals(searchResult)))
				{
					query.append(" and a.result in (?)");
				}
				if ((searchIPAddress != null) && !("".equals(searchIPAddress)))
				{
					query.append(" and a.ip_addr like ? ");
				}
				if (searchDateBegin != null)
				{
					query.append(" and ")
							.append("a.date_time")
							.append(" >= ")
							.append(dbAdapter.toTimestamp(searchDateBegin));
				}
				if (searchDateEnd != null)
				{
					query.append(" and ")
							.append("a.date_time")
							.append(" <= ")
							.append(dbAdapter.toTimestamp(searchDateEnd));
				}

				query.append(")");
			}
			// order
			// Add the order by statement based on the parameters
			if (StringUtils.isNotBlank(orderCol))
			{
				if(orderCol.startsWith("-"))
				{
					orderType = " desc ";
					orderColumn = headerColumnMap.get(orderCol.substring(orderCol.indexOf('-')+1));
				}
				else
				{
					orderColumn = headerColumnMap.get(orderCol);
				}
				
			}
			if(StringUtils.isBlank(orderColumn))
			{
				orderColumn = "date_time";
			}

		}catch (Exception e) {
			LOG.error("Error while quering Audit data ", e);				
		}
		if(StringUtils.isBlank(exportList) || TechnicalResourceProvider.SCREEN.equals(exportList))
		{
			return dbAdapter.getLimitedRowsQuery(dbAdapter.getQueryWithOuterJoins(query.toString()),  " order by "+orderColumn+orderType);
			
		}
		else
		{
			query.append(" order by 2 asc ");
			return query.toString();
		}
	}
	
	private HashMap getCriteriaDescriptions(RunData data, String language) throws Exception
	{
		HashMap results = new HashMap();
		String searchLogin 		= data.getParameters().getString("login");
		String searchCompany 	= data.getParameters().getString("company");
		String searchResult 	= data.getParameters().getString("result");
		String searchIPAddress = null;
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			searchIPAddress = data.getParameters().getString("ipaddress");
		}
		String searchReference 		= data.getParameters().getString("reference");
		String searchAction 	= data.getParameters().getString("searchaction");
		String dateBeginString = data.getParameters().getString("dttm_begin");
		String dateEndString = data.getParameters().getString("dttm_end");
		
		String searchResultStr = searchResult!=null && !"".equals(searchResult) ? Localization.getDecode(language, "N019", searchResult) : null;

		results.put("isbank", GTPSecurity.isBank(data));

		if (searchLogin != null && !"".equals(searchLogin)) results.put("login", searchLogin);
		if (searchCompany != null && !"".equals(searchCompany)) results.put("company", searchCompany);
		if (searchResultStr != null && !"".equals(searchResultStr)) results.put("result", searchResultStr);		
		if(DefaultResourceProvider.AUDITING_IPADDRESS_ENABLED) {
			if (searchIPAddress!= null && !"".equals(searchIPAddress)) results.put("ipaddress", searchIPAddress);
		}
		if (searchReference != null && !"".equals(searchReference)) results.put("reference", searchReference);
		if (searchAction != null && !"".equals(searchAction) && !"*".equals(searchAction)) results.put("actioncode", Localization.getGTPString(language, searchAction));
		
		Timestamp searchDateBegin = null; 
		if ((dateBeginString != null) && (! "null".equals(dateBeginString)))
		{
			searchDateBegin = ConvertTools.stringDateToTimestamp(dateBeginString, language);
		}
		Timestamp searchDateEnd = null; 
		if ((dateEndString != null) && (! "null".equals(dateEndString)))
		{
			searchDateEnd =	ConvertTools.stringDateToTimestamp(dateEndString, language);
		}
		if (searchDateBegin != null || searchDateEnd != null)
		{
			String beginDate = ConvertTools.timestampToDateString(searchDateBegin, language);
			String endDate = ConvertTools.timestampToDateString(searchDateEnd, language);
			StringBuilder date = new StringBuilder();
			date.append(Localization.getGTPString(language, "DATEFROM"));
			date.append(" ");
			date.append("".equals(beginDate) ? "-" : beginDate);
			date.append(" ");
			date.append(Localization.getGTPString(language, "DATETO"));
			date.append(" ");
			date.append("".equals(endDate) ? "-" : endDate);
			results.put("search_date", date.toString());
		}
		return results;
	}
	
	private static StringBuilder auditSDKactionSearch(GTPUser user, String searchAction, List<List<String>> choppedLists, List<Object> localBindVarList, DBAdapter dbAdapter)
	{
		StringBuilder tempQuery = null;
		List<Object> actionsList = new ArrayList<>();
	    if(AUDIT_EXTERNAL_PRODUCT_TRUE.equals(DefaultResourceProvider.AUDIT_EXTERNAL_PRODUCT)) { 
	    	LargeParameterData auditaction = ExternalProductUtils.auditFCMactionSearch(user, ExternalProductUtils.AUDIT_ACTION);
	    	List<Map<String, String>> result = auditaction.getData();
            Iterator <Map<String, String>> ite = result.iterator();
            while (ite.hasNext())
            {
                Map<String, String> obj = ite.next();
                if(obj.get(LargeParameterData.PARAMETER_DATA_1).equals(searchAction))
                {
                    actionsList.add(obj.get(LargeParameterData.PARAMETER_DATA_2));
                }
            }
	    }
	    tempQuery = commonquery(
				searchAction,
					choppedLists,
					localBindVarList,
					actionsList,
					dbAdapter);
	    return tempQuery;
	}
	
}