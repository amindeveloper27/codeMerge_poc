package com.misys.portal.cib.product.ab.portlets;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.Element;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.B;
import org.apache.ecs.html.BR;
import org.apache.ecs.html.Button;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Input;
import org.apache.ecs.html.Label;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.P;
import org.apache.ecs.html.Span;
import org.apache.ecs.vxml.Script;
import org.apache.turbine.util.RunData;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.GTPScreen;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoDropDownButton;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dijit.form.Form;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.ab.portlets.AccountStatementSearchPortlet;
import com.misys.portal.security.GTPUser;

/**
 * This portlet is used to display a list of Statements
 */
public class CIBAccountStatementSearchPortlet extends AccountStatementSearchPortlet
{

	private static final String BOTH = "Both";

	private static final String CREDIT = "Credit";

	private static final String DEBIT = "Debit";

	private static final String TRANTYPE = "trantype";

	private static final String TRANS_TYPE_FK = "TRANS_TYPE_FK";

	private static final String DESC_FK = "DESC_FK";

	private static final String DESCRIPTIONROW = "descriptionf";

	private static final String AMOUNT_TO = "amountto";

	private static final String TO2 = "To: ";

	private static final String FROM2 = "From: ";

	private static final String CHEQUE_TRANS_AMT_FK = "CHEQUE_TRANS_AMT_FK";
	
	private static final String CHEQUE_TRANS_AMT_FROM_FK = "CHEQUE_TRANS_AMT_FROM_FK";

	private static final String AMOUNT_FROM = "amountfrom";

	private static final String ACCOUNT_ID = "account_id";

	private static final String PREVIOUS_MONTH_START1 = "previousMonthStart1";

	private static final String PREVIOUS_MONTH_END1 = "previousMonthEnd1";

	private static final String CURRENT_MONTH_START1 = "currentMonthStart1";

	private static final String YESTERDAY1 = "yesterday1";

	private static final String YESTERDAY = "yesterday";

	private static final String TODAY1 = "today1";

	private static final String DATETO_LABEL = "DATETO_LABEL";

	private static final String DATEFROM_LABEL = "DATEFROM_LABEL";

	private static final String FROM_DATE1 = "from_date1";

	private static final String DATE_RANGE1 = "dateRange1";

	private static final String DATERANGE_LABEL2 = "DATERANGE_LABEL2";

	private static final String STMT_RANGE1 = "stmtRange1";

	private static final String PREVIOUS_MONTH1 = "Previous Month1";

	private static final String DATERANGE_PREVIOUS_MONTH = "DATERANGE_PREVIOUS_MONTH";

	private static final String CURRENT_MONTH1 = "Current Month1";

	private static final String DATERANGE_CURRENT_MONTH = "DATERANGE_CURRENT_MONTH";

	private static final String PREVIOUS_DAY1 = "Previous Day1";

	private static final String DATERANGE_PREVIOUS_DAY = "DATERANGE_PREVIOUS_DAY";

	private static final String CURRENT_DAY1 = "Current Day1";

	private static final String DATERANGE_CURRENT_DAY = "DATERANGE_CURRENT_DAY";

	private static final String STMTRANGE1 = "stmtrange1";

	private static final String DATE_RANGES1 = "dateRanges1";

	private static final String CHEQUEROW2 = "chequerow";

	private static final String CHEQUE_NUMBER_LABE_FK = "CHEQUE_NUMBER_LABE_FK";

	private static final String CREATE_DATE2 = "create_date2";

	private static final String ANY_DATE_DESC = "ANY_DATE";
	private static final String ANY_DATE  = "any_date";

	private static final String ENTITY_INQUIRY_QUERY = "select b.abbv_name from "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
				+ " a JOIN gtp_entity b ON a.entity_id = b.entity_id where a.account_id = ? and a.user_id = ? and a.context_key = ? and a.context_value = ?";

	private static final Log LOG = LogFactory.getLog(CIBAccountStatementSearchPortlet.class);

	@Override
	public ConcreteElement getContent(RunData data)
	{
		try
		{
			GTPUser user = (GTPUser) data.getUser();
			if (GTPSecurityCheck.hasPermission(
					user.getACL(),
						PermissionsResourceProvider.AB_ACCOUNT_STATEMENT_ACCESS,
						user.getEntities()))
			{
				return openAccountStatementSearch(data);
			}
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage());
		}
		return null;
	}

	/**
	 * To display the search criteria related to Account Statement
	 *
	 * @param data
	 * @return
	 */
	public ConcreteElement openAccountStatementSearch(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		UserAccountSet accountSet = null;
		int featureId;
		Account selectedAccount = null;
		String accountId = data.getParameters().get(TechnicalResourceProvider.FEATURE_ID);
		String searchEntity = data.getParameters().get(TechnicalResourceProvider.ENTITY);
		Entity entity;
		// check if user has permission to access this list
		if ((searchEntity == null) && (accountId != null))
		{
			int acctId = Integer.parseInt(accountId);
			entity = getEntity(acctId, data);
			data.getParameters().add("stmtrange", "3");
			data.getParameters().add(TechnicalResourceProvider.ENTITY, entity.getAbbv_name().getValue());
			Calendar calFirstDay = Calendar.getInstance();
			calFirstDay.set(Calendar.DAY_OF_MONTH, 1);
			String monthStartIso = ConvertTools.timestampToIsoDateString(new Timestamp(
					calFirstDay.getTimeInMillis()));
			data.getParameters().add("create_date", monthStartIso);
			Calendar calToday = Calendar.getInstance();
			calToday.add(Calendar.DATE, 0);
			String todayIso = ConvertTools.timestampToIsoDateString(new Timestamp(
					calToday.getTimeInMillis()));
			// Customization
			data.getParameters().add(CREATE_DATE2, todayIso);
		}

		LOG.info("entity parameter: " + data.getParameters().get(TechnicalResourceProvider.ENTITY));

		// if navigation is from Account Summary screen, populate account and entity fields
		if (data.getParameters().get(TechnicalResourceProvider.FEATURE_ID) != null)
		{
			featureId = Integer.parseInt(data.getParameters().get(TechnicalResourceProvider.FEATURE_ID));
			accountSet = user.getAccounts();
			if (accountSet.getAccounts().containsKey(featureId))
			{
				selectedAccount = accountSet.getAccounts().get(featureId);
			}
		}
		ElementContainer container = new ElementContainer();

		Div pane = new Div();
		pane.setClass("widgetContainer");
		pane.setID("searchCriteria");
		Script script = new Script();
		script.addElement("dojo.ready(function(){dojo.require('misys.binding.cash.account_statement_search');});");
		pane.addElement(script);
		container.addElement(pane);

		Form form = new Form("TransactionSearchForm");
		String operation = data.getParameters().get(TechnicalResourceProvider.OPERATION_CODE);

		RequestParametersSet paramsAddSet = (new RequestParametersSet()).add(new RequestParameter(
				TechnicalResourceProvider.OPERATION_CODE, operation));
		GTPScreen gtpScreen = GTPRequestActionBinder.getGTPScreen(data.getScreen());
		String action = AnchorBuilder.getRelativeURL(gtpScreen.getScreenName(), paramsAddSet);

		form.addAttribute("action", action);
		form.addAttribute("method", "POST");
		pane.addElement(form);

		Div fieldDiv = new Div();
		fieldDiv.setClass("widgetContainer");
		form.addElement(fieldDiv);

		// Company
		FormFieldRow row = new FormFieldRow("company", Localization.getGTPString(
				language,
					"COMPANY_LABEL"));
		row.addElement(new Div().addElement(user.getCompany()).setClass("content"));
		fieldDiv.addElement(row);

		String name = TechnicalResourceProvider.ENTITY;
		FormFieldRow searchParameter = new FormFieldRow(name, Localization.getGTPString(
				language,
					"SEARCH_ENTITY"));
		if (!user.getEntities().isEmpty())
		{
			// Search criteria for entity

			TextBox field = new TextBox(name);
			field.addAttribute("size", 15);
			field.addAttribute("maxlength", 34);
			field.addAttribute("required", "true");
			field.setStyle("width: " + 15 + "em");
			if (user.getEntities().size() == 1)
			{
				field.setValue(((Entity) user.getEntities().get(0)).getAbbv_name().getValue());
				field.setType("hidden");
				searchParameter.addElement(new Div().addElement(
						((Entity) user.getEntities().get(0)).getAbbv_name().getValue()).setClass(
						"content"));
			}
			else
			{
				if (data.getParameters().get(TechnicalResourceProvider.ENTITY) != null)
				{
					field.setValue(data.getParameters().get(TechnicalResourceProvider.ENTITY));
				}
			}
			
			searchParameter.addElement(field);

			IMG aEntity = new IMG(ImageResourceProvider.getImage("SEARCH")).setBorder(0);
			aEntity.setTitle(Localization.getGTPString(language, "ACTION_USER_ENTITY"));
			aEntity.setAlt(Localization.getGTPString(language, "ACTION_USER_ENTITY"));

			if (user.getEntities().size() > 1)
			{
				A anchorEntity = new A().setHref(
						"javascript:misys.showEntityDialog('entity',\"['"
								+ name
									+ "',"
									+ "'entityName','entityAddrLine1','entityAddrLine2','entityDom']\",'*','USER', '"
									+ user.getCompany_abbv_name()
									+ "', '','', 'width:650px;height:350px;', '"
									+ Localization.getGTPString(language, "TABLE_SUMMARY_ENTITIES_LIST")
									+ "','','','')")
						.addElement(aEntity);
				searchParameter.addElement(anchorEntity);

			}
			fieldDiv.addElement(searchParameter);
		}

		// Search Criteria for User Account
		String accountNo = "account_no";
		searchParameter = new FormFieldRow(accountNo, Localization.getGTPString(
				language,
					"ACCOUNT_NUMBER_LABEL"));
		TextBox field2 = new TextBox(accountNo);

		field2.addAttribute("size", 15);
		field2.addAttribute("maxlength", 19);
		field2.addAttribute("required", "true");
		field2.addAttribute("readonly", "true");
		field2.setStyle("width: " + 15 + "em");
		if (data.getParameters().get(accountNo) != null)
		{
			field2.setValue(data.getParameters().get(accountNo));
		}
		if (selectedAccount != null)
		{
			field2.setValue(selectedAccount.getAccount_no().getStringValue());
		}

		if (((data.getParameters().get(accountNo) == null) || ("").equals(data.getParameters().get(
				accountNo)))
				&& (data.getParameters().get(ACCOUNT_ID) != null)
					&& !("").equals(data.getParameters().get(ACCOUNT_ID)))
		{
			accountSet = user.getAccounts();
			Account acc = accountSet.getAccounts().get(
					Integer.parseInt(data.getParameters().get(ACCOUNT_ID)));
			field2.setValue(acc.getAccount_no().getStringValue());
		}

		IMG aAccount = new IMG(ImageResourceProvider.getImage("SEARCH")).setBorder(0);
		aAccount.setTitle(Localization.getGTPString(language, "ACTION_USER_ACCOUNT"));
		aAccount.setAlt(Localization.getGTPString(language, "ACTION_USER_ACCOUNT"));

		String accType = "account_type";
		TextBox accountType = new TextBox(accType);
		accountType.addAttribute("type", "hidden");
		accountType.addAttribute("id", accType);
		if (data.getParameters().get(accType) != null)
		{
			accountType.setValue(data.getParameters().get(accType));
		}
		searchParameter.addElement(accountType);

		// Account ID Search Parameter..
		String accID = ACCOUNT_ID;
		TextBox accId = new TextBox(accID);
		accId.addAttribute("type", "hidden");
		accId.addAttribute("id", accID);
		if (data.getParameters().get(ACCOUNT_ID) != null)
		{
			accId.setValue(data.getParameters().get(ACCOUNT_ID));
		}
		if (data.getParameters().get(TechnicalResourceProvider.FEATURE_ID) != null)
		{
			accId.setValue(data.getParameters().get(TechnicalResourceProvider.FEATURE_ID));
		}
		searchParameter.addElement(accId);
		// END of Account no.

		String acctOwnerType = "owner_type";
		TextBox ownerType = new TextBox(acctOwnerType);
		ownerType.addAttribute("type", "hidden");
		ownerType.addAttribute("id", acctOwnerType);
		if (data.getParameters().get(acctOwnerType) != null)
		{
			ownerType.setValue(data.getParameters().get(acctOwnerType));
		}
		// Add owner_type when navigating from Account Summary
		else if ((data.getParameters().get(acctOwnerType) == null)
				&& (data.getParameters().get(TechnicalResourceProvider.FEATURE_ID) != null))
		{
			try
			{
				Account acc = new Account();
				acc.retrieve(data.getParameters().get(TechnicalResourceProvider.FEATURE_ID));
				data.getParameters().add(acctOwnerType, acc.getOwner_type().getStringValue());
				ownerType.setValue(acc.getOwner_type().getStringValue());
			}
			catch (GTPException e)
			{
				LOG.warn(
						"Exception occured while retrieving the account via feature-id. "
								+ e.getMessage(),
							e);
			}
		}
		searchParameter.addElement(ownerType);

		String bicCode = "bic_code";
		TextBox bicCodeTextBox = new TextBox(bicCode);
		bicCodeTextBox.addAttribute("type", "hidden");
		bicCodeTextBox.addAttribute("id", bicCode);
		if (data.getParameters().get(bicCode) != null)
		{
			bicCodeTextBox.setValue(data.getParameters().get(bicCode));
		}
		// Add bic_code when navigating from Account Summary
		else if (selectedAccount != null)
		{
			data.getParameters().add(bicCode, selectedAccount.getIso_code().getStringValue());
			bicCodeTextBox.setValue(selectedAccount.getIso_code().getStringValue());
		}
		searchParameter.addElement(bicCodeTextBox);

		String accountTypes = JetspeedResources.getString(JetspeedResources.ACCOUNT_STATEMENT_SEARCH_TYPE);
		searchParameter.addElement(field2);
		if (!user.getEntities().isEmpty())
		{
			A anchorAccount = new A().setHref(
					"javascript:misys.showSearchUserAccountsDialog('useraccount',\"['',"
							+ "'"
								+ accountNo
								+ "','"
								+ accID
								+ "','','','','','"
								+ accType
								+ "','"
								+ acctOwnerType
								+ "','','"
								+ bicCode
								+ "']\",'','entity', '','','width:650px;height:400px;', '"
								+ Localization.getGTPString(language, "TABLE_SUMMARY_ACCOUNTS_LIST")
								+ "','"
								+ UserAccountSet.ViewSTMT
								+ "','','','','','','"
								+ accountTypes
								+ "')").addElement(aAccount);
			searchParameter.addElement(anchorAccount);
		}
		else
		{
			A anchorAccount = new A().setHref(
					"javascript:misys.showSearchUserAccountsDialog('useraccount',\"['',"
							+ "'"
								+ accountNo
								+ "','"
								+ accID
								+ "','','','','','"
								+ accType
								+ "','"
								+ acctOwnerType
								+ "','','"
								+ bicCode
								+ "']\",'','*', '','','width:650px;height:400px;', '"
								+ Localization.getGTPString(language, "TABLE_SUMMARY_ACCOUNTS_LIST")
								+ "','"
								+ UserAccountSet.ViewSTMT
								+ "','','','','','','"
								+ accountTypes
								+ "')").addElement(aAccount);
			searchParameter.addElement(anchorAccount);
		}

		fieldDiv.addElement(searchParameter);

		// Search Criteria for Range Period
		// Ranges : 1 :current day, 2: previous day, 3: current month, 4: previous month, 5 : manual
		Div dateRanges = new Div();
		dateRanges.addAttribute("id", "dateRanges");
		String statementRange = "stmtrange";

		List<String> availableDateRange = new ArrayList<String>();
		List<String> dateRangeId = new ArrayList<String>();
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_CURRENT_DAY));
		dateRangeId.add("Current Day");
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_PREVIOUS_DAY));
		dateRangeId.add("Previous Day");
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_CURRENT_MONTH));
		dateRangeId.add("Current Month");
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_PREVIOUS_MONTH));
		dateRangeId.add("Previous Month");
		for (int i = 0; i < availableDateRange.size(); i++)
		{
			if (i == 0)
			{
				searchParameter = new FormFieldRow(statementRange, Localization.getGTPString(
						language,
							"DATERANGE_LABEL1"));
			}
			else
			{
				searchParameter = new FormFieldRow(statementRange, "");
			}
			Input parameterSelector = new Input(statementRange);
			parameterSelector.addAttribute("value", i + 1);
			parameterSelector.addAttribute("type", "radio");
			parameterSelector.addAttribute("dojoType", "dijit.form.RadioButton");
			parameterSelector.addAttribute("name", statementRange);
			parameterSelector.addAttribute("id", dateRangeId.get(i));
			if ((data.getParameters().get("stmtRange") != null)
					&& data.getParameters().get("stmtRange").equals((new Integer(i + 1)).toString()))
			{
				parameterSelector.addAttribute("checked", "true");
			}

			Label label = new Label();
			// label for the radio button
			label.addElement(availableDateRange.get(i));
			label.addAttribute("style", "width:150px;text-align: left");
			searchParameter.addElement(parameterSelector);

			searchParameter.addElement(label);
			dateRanges.addElement(searchParameter);
		}

		// Create radio button for manual input of date range
		searchParameter.addElement(new Div().addElement(new P().addElement(new B())).addAttribute(
				"style",
					"text-align:center"));
		searchParameter = new FormFieldRow(statementRange, "");
		Input parameterSelector = new Input(statementRange);
		parameterSelector.addAttribute("value", 5);
		parameterSelector.addAttribute("type", "radio");
		parameterSelector.addAttribute("dojoType", "dijit.form.RadioButton");
		parameterSelector.addAttribute("name", statementRange);
		parameterSelector.addAttribute("id", "dateRange");
		searchParameter.addElement(parameterSelector);

		String datePatternConstraint = "{datePattern:'"
				+ Localization.getGTPString(language, TechnicalResourceProvider.DATE_FORMAT)
					+ "'}";
		TextBox fromfield = new TextBox("from_date");
		fromfield.addAttribute("dojoType", "dijit.form.DateTextBox");
		fromfield.setMaxlength(10);
		fromfield.addAttribute("constraints", datePatternConstraint);
		fromfield.setClass("small");

		Label label = new Label();
		// label for the 'FROM' field
		label.addElement(Localization.getGTPString(language, DATEFROM_LABEL));
		label.addAttribute("style", "text-align:left;width:35px;");
		searchParameter.addElement(label);
		searchParameter.addElement(fromfield);

		TextBox tofield = new TextBox("to_date");
		tofield.addAttribute("dojoType", "dijit.form.DateTextBox");
		tofield.setMaxlength(10);
		tofield.addAttribute("constraints", datePatternConstraint);
		tofield.setClass("small");

		label = new Label();
		// label for the 'TO' field
		label.addElement(Localization.getGTPString(language, DATETO_LABEL));
		label.addAttribute("style", "width:30px;");
		searchParameter.addElement(label);
		searchParameter.addElement(tofield);

		if ((data.getParameters().get("stmtRange") != null)
				&& data.getParameters().get("stmtRange").equals((new Integer(5)).toString()))
		{
			parameterSelector.addAttribute("checked", "true");
			fromfield.setValue(data.getParameters().get("create_date"));
			tofield.setValue(data.getParameters().get(CREATE_DATE2));
		}
		dateRanges.addElement(searchParameter);
		fieldDiv.addElement(dateRanges);

		Calendar calendar = Calendar.getInstance();

		SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy");
		TextBox todaysDate = new TextBox("today");
		todaysDate.addAttribute("type", "hidden");
		todaysDate.addAttribute("id", "today");
		todaysDate.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(todaysDate);

		// previous day and current month end
		calendar.add(Calendar.DATE, -1);
		TextBox yesterdaysDate = new TextBox(YESTERDAY);
		yesterdaysDate.addAttribute("type", "hidden");
		yesterdaysDate.addAttribute("id", YESTERDAY);
		yesterdaysDate.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(yesterdaysDate);

		// send all dates for date range options
		// current month start
		calendar.set(Calendar.DAY_OF_MONTH, 1);
		TextBox currentMonthStart = new TextBox("currentMonthStart");
		currentMonthStart.addAttribute("type", "hidden");
		currentMonthStart.addAttribute("id", "currentMonthStart");
		currentMonthStart.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(currentMonthStart);

		// previous month end
		calendar.set(java.util.Calendar.DAY_OF_MONTH, 1);
		calendar.add(java.util.Calendar.DAY_OF_MONTH, -1);
		TextBox previousMonthEnd = new TextBox("previousMonthEnd");
		previousMonthEnd.addAttribute("type", "hidden");
		previousMonthEnd.addAttribute("id", "previousMonthEnd");
		previousMonthEnd.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(previousMonthEnd);

		// previous month start
		calendar.set(java.util.Calendar.DAY_OF_MONTH, 1);
		TextBox previousMonthStart = new TextBox("previousMonthStart");
		previousMonthStart.addAttribute("type", "hidden");
		previousMonthStart.addAttribute("id", "previousMonthStart");
		previousMonthStart.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(previousMonthStart);

		Div rangeParametersDiv = new Div();
		rangeParametersDiv.setID("rangeParametersDiv");
		TextBox createDateFrom = new TextBox("create_date");
		createDateFrom.addAttribute("dojoType", "dijit.form.DateTextBox");
		if (data.getParameters().containsKey("create_date"))
		{
			createDateFrom.setValue(data.getParameters().get("create_date"));
		}
		createDateFrom.addAttribute("hidden", "true");
		createDateFrom.addAttribute("constraints", datePatternConstraint);
		rangeParametersDiv.addElement(createDateFrom);
		
		TextBox createDateFromV = new TextBox("create_datev");
		createDateFromV.addAttribute("dojoType", "dijit.form.DateTextBox");
		if (data.getParameters().containsKey("create_datev"))
		{
			createDateFromV.setValue(data.getParameters().get("create_datev"));
		}
		createDateFromV.addAttribute("hidden", "true");
		createDateFromV.addAttribute("constraints", datePatternConstraint);
		rangeParametersDiv.addElement(createDateFromV); 
		
		TextBox createDateTo2V = new TextBox("create_date2v");
		createDateTo2V.addAttribute("dojoType", "dijit.form.DateTextBox");
		if (data.getParameters().containsKey("create_date2v"))
		{
			createDateTo2V.setValue(data.getParameters().get("create_date2v"));
		}
		createDateTo2V.addAttribute("hidden", "true");
		createDateTo2V.addAttribute("constraints", datePatternConstraint);
		rangeParametersDiv.addElement(createDateTo2V);
		
		TextBox createDateTo = new TextBox(CREATE_DATE2);
		createDateTo.addAttribute("dojoType", "dijit.form.DateTextBox");
		if (data.getParameters().containsKey(CREATE_DATE2))
		{
			createDateTo.setValue(data.getParameters().get(CREATE_DATE2));
		}
		createDateTo.addAttribute("hidden", "true");
		createDateTo.addAttribute("constraints", datePatternConstraint);
		rangeParametersDiv.addElement(createDateTo);
		dateRanges.addElement(rangeParametersDiv);

		TextBox limitRange = new TextBox("limit_range");
		limitRange.addAttribute("type", "hidden");
		limitRange.addAttribute("id", "limit_range");
		limitRange.setValue(JetspeedResources.getInt(JetspeedResources.ACCOUNT_STATEMENT_SEARCH_PERIOD));
		dateRanges.addElement(limitRange);

		// Value Date
		// Customization Start
		Div dateRanges1 = new Div();
		dateRanges1.addAttribute("id", DATE_RANGES1);
		String statementRange1 = STMTRANGE1;
		ArrayList<String> availableDateRange1 = new ArrayList<String>();
		ArrayList<String> dateRangeId1 = new ArrayList<String>();
		availableDateRange1.add(Localization.getGTPString(
				(String) language,
					(String) ANY_DATE_DESC));
		dateRangeId1.add(ANY_DATE);
		availableDateRange1.add(Localization.getGTPString(
				(String) language,
					(String) DATERANGE_CURRENT_DAY));
		dateRangeId1.add(CURRENT_DAY1);
		availableDateRange1.add(Localization.getGTPString(
				(String) language,
					(String) DATERANGE_PREVIOUS_DAY));
		dateRangeId1.add(PREVIOUS_DAY1);
		availableDateRange1.add(Localization.getGTPString(
				(String) language,
					(String) DATERANGE_CURRENT_MONTH));
		dateRangeId1.add(CURRENT_MONTH1);
		availableDateRange1.add(Localization.getGTPString(
				(String) language,
					(String) DATERANGE_PREVIOUS_MONTH));
		dateRangeId1.add(PREVIOUS_MONTH1);
		int i = 0;
		while (i < availableDateRange1.size())
		{
			searchParameter = i == 0 ? new FormFieldRow(statementRange1, Localization.getGTPString(
					(String) language,
						(String) DATERANGE_LABEL2)) : new FormFieldRow(statementRange1, "");
			Input parameterSelector1 = new Input(statementRange1);
			parameterSelector1.addAttribute("value", i + 1);
			parameterSelector1.addAttribute("type", "radio");
			parameterSelector1.addAttribute("dojoType", "dijit.form.RadioButton");
			parameterSelector1.addAttribute("name", statementRange1);
			parameterSelector1.addAttribute("id", (String) dateRangeId1.get(i));
			if (data.getParameters().get(STMT_RANGE1) != null
					&& data.getParameters().get(STMT_RANGE1).equals(new Integer(i + 1).toString()))
			{
				parameterSelector1.addAttribute("checked", "true");
			}
			Label label1 = new Label();
			label1.addElement((String) availableDateRange1.get(i));
			label1.addAttribute("style", "width:150px;text-align: left");
			searchParameter.addElement((Element) parameterSelector1);
			searchParameter.addElement((Element) label1);
			dateRanges1.addElement((Element) searchParameter);
			++i;
		}
		searchParameter.addElement(new Div().addElement((Element) new P().addElement((Element) new B()))
				.addAttribute("style", "text-align:center"));
		searchParameter = new FormFieldRow(statementRange1, "");
		Input parameterSelector1 = new Input(statementRange1);
		parameterSelector1.addAttribute("value", i);
		parameterSelector1.addAttribute("type", "radio");
		parameterSelector1.addAttribute("dojoType", "dijit.form.RadioButton");
		parameterSelector1.addAttribute("name", statementRange1);
		parameterSelector1.addAttribute("id", DATE_RANGE1);
		searchParameter.addElement((Element) parameterSelector1);
		String datePatternConstraint1 = "{datePattern:'"
				+ Localization.getGTPString((String) language, (String) "DATE_FORMAT")
					+ "'}";
		TextBox fromfield1 = new TextBox(FROM_DATE1);
		fromfield1.addAttribute("dojoType", "dijit.form.DateTextBox");
		fromfield1.setMaxlength(10);
		fromfield1.addAttribute("constraints", datePatternConstraint1);
		fromfield1.setClass("small");
		Label label1 = new Label();
		label1.addElement(Localization.getGTPString((String) language, (String) DATEFROM_LABEL));
		label1.addAttribute("style", "text-align:left");
		label1.addAttribute("style", "width:35px");
		searchParameter.addElement((Element) label1);
		searchParameter.addElement((Element) fromfield1);
		TextBox tofield1 = new TextBox("to_date1");
		tofield1.addAttribute("dojoType", "dijit.form.DateTextBox");
		tofield1.setMaxlength(10);
		tofield1.addAttribute("constraints", datePatternConstraint1);
		tofield1.setClass("small");
		label1 = new Label();
		label1.addElement(Localization.getGTPString((String) language, (String) DATETO_LABEL));
		label1.addAttribute("style", "text-align:left");
		label1.addAttribute("style", "width:30px");
		searchParameter.addElement((Element) label1);
		searchParameter.addElement((Element) tofield1);
		if (data.getParameters().get(STMT_RANGE1) != null
				&& data.getParameters().get(STMT_RANGE1).equals(new Integer(i).toString()))
		{
			parameterSelector1.addAttribute("checked", "true");
			fromfield1.setValue(data.getParameters().get("create_datev"));
			tofield1.setValue(data.getParameters().get("create_date2v"));
		}
		dateRanges1.addElement((Element) searchParameter);
		fieldDiv.addElement((Element) dateRanges1);
		Calendar calendar1 = Calendar.getInstance();
		SimpleDateFormat sdf11 = new SimpleDateFormat("dd/MM/yyyy");
		TextBox todaysDate1 = new TextBox("today");
		todaysDate1.addAttribute("type", "hidden");
		todaysDate1.addAttribute("id", TODAY1);
		todaysDate1.setValue(sdf11.format(new Date(calendar1.getTimeInMillis())));
		dateRanges1.addElement((Element) todaysDate1);
		calendar1.add(5, -1);
		TextBox yesterdaysDate1 = new TextBox(YESTERDAY);
		yesterdaysDate1.addAttribute("type", "hidden");
		yesterdaysDate1.addAttribute("id", YESTERDAY1);
		yesterdaysDate1.setValue(sdf11.format(new Date(calendar1.getTimeInMillis())));
		dateRanges1.addElement((Element) yesterdaysDate1);
		calendar1.set(5, 1);
		TextBox currentMonthStart1 = new TextBox(CURRENT_MONTH_START1);
		currentMonthStart1.addAttribute("type", "hidden");
		currentMonthStart1.addAttribute("id", CURRENT_MONTH_START1);
		currentMonthStart1.setValue(sdf11.format(new Date(calendar1.getTimeInMillis())));
		dateRanges1.addElement((Element) currentMonthStart1);
		calendar1.set(5, 1);
		calendar1.add(5, -1);
		TextBox previousMonthEnd1 = new TextBox(PREVIOUS_MONTH_END1);
		previousMonthEnd1.addAttribute("type", "hidden");
		previousMonthEnd1.addAttribute("id", PREVIOUS_MONTH_END1);
		previousMonthEnd1.setValue(sdf11.format(new Date(calendar1.getTimeInMillis())));
		dateRanges1.addElement((Element) previousMonthEnd1);
		calendar1.set(5, 1);
		TextBox previousMonthStart1 = new TextBox(PREVIOUS_MONTH_START1);
		previousMonthStart1.addAttribute("type", "hidden");
		previousMonthStart1.addAttribute("id", PREVIOUS_MONTH_START1);
		previousMonthStart1.setValue(sdf11.format(new Date(calendar1.getTimeInMillis())));
		dateRanges1.addElement((Element) previousMonthStart1);
		Div rangeParametersDiv1 = new Div();
		rangeParametersDiv1.setID("rangeParametersDiv");
		/*TextBox createDateFrom1 = new TextBox("create_date1");
		createDateFrom1.addAttribute("dojoType", "dijit.form.DateTextBox");
		if (data.getParameters().containsKey((Object)"create_date1")) {
		    createDateFrom1.setValue(data.getParameters().get("create_date1"));
		}
		createDateFrom1.addAttribute("hidden", "true");
		createDateFrom1.addAttribute("constraints", datePatternConstraint1);
		rangeParametersDiv1.addElement((Element)createDateFrom1);
		TextBox createDateTo1 = new TextBox("create_date3");
		createDateTo1.addAttribute("dojoType", "dijit.form.DateTextBox");
		if (data.getParameters().containsKey((Object)"create_date3")) {
		    createDateTo1.setValue(data.getParameters().get("create_date3"));
		}
		createDateTo1.addAttribute("hidden", "true");
		createDateTo1.addAttribute("constraints", datePatternConstraint1);
		rangeParametersDiv1.addElement((Element)createDateTo1);*/
		dateRanges1.addElement((Element) rangeParametersDiv1);
		TextBox limitRange1 = new TextBox("limit_range");
		limitRange1.addAttribute("type", "hidden");
		limitRange1.addAttribute("id", "limit_range1");
		limitRange1.setValue(JetspeedResources.getInt((String) "account.statement.search.period"));
		dateRanges1.addElement((Element) limitRange1);

		// Customization Ends

		Div range = new Div();
		range.addAttribute("id", "note_div");
		FormFieldRow date_range_note = new FormFieldRow();
		date_range_note.addElement(
				new Div().addElement(Localization.getGTPString(language, "ACCOUNT_STMT_RANGE_NOTE")))
				.setClass("content");
		range.addElement(date_range_note);
		dateRanges.addElement(range);

		// disclaimer for date range
		Div searchPeriod = new Div();
		searchPeriod.addAttribute("id", "search_div");
		FormFieldRow searchPeriodNote = new FormFieldRow();
		date_range_note.addElement(new Div().addElement(
				Localization.getFormattedString(language, "ACCOUNT_POSTING_RANGE_NOTE", new String[]
				{ JetspeedResources.getString(JetspeedResources.ACCOUNT_STATEMENT_SEARCH_PERIOD) }))
				.setClass("content"));
		searchPeriod.addElement(searchPeriodNote);
		dateRanges.addElement(searchPeriod);

		TextBox export = new TextBox("export_list");
		export.setClass("hide");
		searchParameter.addElement(export);

		TextBox filename = new TextBox("filename");
		filename.addAttribute("type", "hidden");
		searchParameter.addElement(filename);

		TextBox rangeValue = new TextBox("rangeOption");
		rangeValue.addAttribute("type", "hidden");
		rangeValue.addAttribute("id", "rangeOption");
		searchParameter.addElement(rangeValue);

		TextBox rangeValue1 = new TextBox("rangeOption1");
		rangeValue1.addAttribute("type", "hidden");
		rangeValue1.addAttribute("id", "rangeOption1");
		searchParameter.addElement(rangeValue1);

		// Cheque Number Start

		// AB Customization Start

		Div fieldDiv2 = new Div();
		fieldDiv2.setClass("widgetContainer");
		form.addElement(fieldDiv2);
		Div columnWrapperOne2 = new Div();
		columnWrapperOne2.setClass("search-column-wrapper");

		FormFieldRow chequerow = new FormFieldRow();
		// Search Code Start
		String chequeNo = CHEQUEROW2;
		searchParameter = new FormFieldRow(chequeNo, Localization.getGTPString(
				language,
					CHEQUE_NUMBER_LABE_FK));
		TextBox field3 = new TextBox(chequeNo);

		field3.addAttribute("size", 15);
		field3.addAttribute("maxlength", 19);
		// field3.addAttribute("required", "true");
		// field3.addAttribute("readonly", "true");
		field3.setStyle("width: " + 15 + "em");
		if (data.getParameters().get(chequeNo) != null)
		{
			field3.setValue(data.getParameters().get(chequeNo));
		}
		if (selectedAccount != null)
		{
			// field3.setValue(selectedAccount.getcheque_no().getStringValue());
		}

		if (((data.getParameters().get(chequeNo) == null) || ("").equals(data.getParameters().get(
				chequeNo)))
				&& (data.getParameters().get(ACCOUNT_ID) != null)
					&& !("").equals(data.getParameters().get(ACCOUNT_ID)))
		{
			accountSet = user.getAccounts();
			Account acc = accountSet.getAccounts().get(
					Integer.parseInt(data.getParameters().get(ACCOUNT_ID)));
			// field2.setValue(acc.getcheque_no().getStringValue());
		}

		searchParameter.setStyle("font-weigth:normal");
		searchParameter.addElement(field3);

		fieldDiv2.addElement(searchParameter);

		fieldDiv2.addElement(columnWrapperOne2);

		// Search Code End

		// chequerow.addElement(new Div().addElement(searchParameter).setClass("content"));
		// fieldDiv.addElement(chequerow);
		// Cheque Number End

		// Transaction Amount Start

		Div fieldDiv21 = new Div();
		fieldDiv21.setClass("widgetContainer");
		form.addElement(fieldDiv21);
		Div columnWrapperOne21 = new Div();
		columnWrapperOne21.setClass("search-column-wrapper");

		FormFieldRow chequeamtrow = new FormFieldRow();

		String transactionAmt = AMOUNT_FROM;
		FormFieldRow searchParameter1 = new FormFieldRow(transactionAmt, Localization.getGTPString(
				language,
				CHEQUE_TRANS_AMT_FROM_FK));
		String from = FROM2;
		Label labelTag = new Label();
		labelTag.setStyle("width: 4em");
		labelTag.addElement(from);

		String to = TO2;
		Label labelTagto = new Label();
		labelTagto.setStyle("width: 4em");
		labelTagto.addElement(to);

		TextBox field4 = new TextBox(transactionAmt);
		field4.addAttribute("size", 15);
		field4.setStyle("width: " + 10 + "em");

		String chequetofield = AMOUNT_TO;
		TextBox field5 = new TextBox(chequetofield);
		field5.addAttribute("size", 15);
		field5.setStyle("width: " + 10 + "em");
		if(data.getParameters().get(AMOUNT_FROM) != null){
			field4.setValue(data.getParameters().get(AMOUNT_FROM));
		}
		if(data.getParameters().get(AMOUNT_TO) != null){
			field5.setValue(data.getParameters().get(AMOUNT_TO));
		}
		// searchParameter1.setStyle("font-weigth:normal");
		// searchParameter.addElement(labelTag);
		searchParameter1.addElement(field4);
		searchParameter1.addElement(labelTagto);
		searchParameter1.addElement(field5);
		chequeamtrow.addElement(new Div().addElement(searchParameter1).setClass("content"));
		// fieldDiv21.addElement(chequeamtrow);

		searchParameter1.addElement(field5);

		fieldDiv21.addElement(searchParameter1);

		// Transaction Amount End

		// Description Starts

		Div fieldDiv1 = new Div();
		fieldDiv1.setClass("widgetContainer");
		form.addElement(fieldDiv1);
		Div columnWrapperOne1 = new Div();
		columnWrapperOne1.setClass("search-column-wrapper");

		FormFieldRow descrow = new FormFieldRow();

		String descfieldlabel = DESCRIPTIONROW;
		FormFieldRow searchParameter12 = new FormFieldRow(descfieldlabel, Localization.getGTPString(
				language,
					DESC_FK));

		
		TextBox field6 = new TextBox(descfieldlabel);
		field6.addAttribute("size", 15);
		field6.setStyle("width: " + 24.8 + "em");
		searchParameter12.setStyle("font-weigth:normal");
		searchParameter12.addElement(field6);
		descrow.addElement(new Div().addElement(searchParameter12).setClass("content"));
		fieldDiv1.addElement(searchParameter12);
		if(data.getParameters().get("descriptionf") != null){
			String description = data.getParameters().get("descriptionf");
			field6.setValue(description);
		}
		// searchParameter12.addElement(field6);

		fieldDiv1.addElement(columnWrapperOne1);
		// columnWrapperOne1.addElement(searchParameter12);
		// Ends

		// Transaction Type Starts
		Div fieldDiv11 = new Div();
		fieldDiv11.setClass("widgetContainer");
		form.addElement(fieldDiv11);

		Div columnWrapperOne11 = new Div();
		columnWrapperOne11.setClass("search-column-wrapper");
		String name11 = TRANTYPE;
		FormFieldRow searchParameter3 = new FormFieldRow(name11, Localization.getGTPString(
				language,
					TRANS_TYPE_FK));

		Option emptyOption = new Option("**").addElement(" ");
		if(data.getParameters().get(TRANTYPE) != null){
		emptyOption.addElement((Element) new Option("910").addElement(DEBIT).setSelected(data.getParameters().get(TRANTYPE).equals("910")));
		emptyOption.addElement((Element) new Option("900").addElement(CREDIT).setSelected(data.getParameters().get(TRANTYPE).equals("900")));
		emptyOption.addElement((Element) new Option("*").addElement(BOTH).setSelected(data.getParameters().get(TRANTYPE).equals("*")));
		}else{
			emptyOption.addElement((Element) new Option("910").addElement(DEBIT));
			emptyOption.addElement((Element) new Option("900").addElement(CREDIT));
			emptyOption.addElement((Element) new Option("*").addElement(BOTH));
		}
		FilteringSelect field1 = new FilteringSelect(name11);
		field1.addElement((Element) emptyOption);

		// TextBox field = new TextBox("account");
		field1.addAttribute("size", 15);
		field1.addAttribute("maxlength", 34);
		field1.setStyle("width: " + 15 + "em");
		searchParameter3.addElement(field1);
		columnWrapperOne11.addElement(searchParameter3);
		// columnWrapperOne.addElement(field);

		// Ends

		fieldDiv11.addElement(columnWrapperOne11);
		// FK Transaction End
		// Customization End
		// Transaction Type//end

		// A parameter to indicate the export result is stored in the memory
		TextBox inMemoryExport = new TextBox("in_memory_export");
		inMemoryExport.addAttribute("type", "hidden");
		inMemoryExport.addAttribute("id", "in_memory_export");
		inMemoryExport.setValue("true");
		searchParameter1.addElement(inMemoryExport);

		Div exportContainer = new Div();
		exportContainer.setClass("widgetContainer clear exportContainer");

		DojoDropDownButton dropDownButton = new DojoDropDownButton();
		dropDownButton.addElement(new Span(Localization.getGTPString(
				language,
					"ACTION_USER_DOWNLOAD_FILE")));
		dropDownButton.setStyle("float:right;");

		Div tooltipDialog = new Div();
		tooltipDialog.addAttribute("dojoType", "dijit.TooltipDialog");
		tooltipDialog.setStyle("outline: none;cursor:pointer;");
		tooltipDialog.setClass("toolTipFromDropDown");

		A pdfOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_PDF"));
		pdfOption.setOnClick("misys.exportListFormat('" + BusinessCodes.N031_EXPORT_PDF + "');");
		pdfOption.setHref(TechnicalResourceProvider.JS_VOID_HREF_STRING);
		
		A csvOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_CSV"));
		csvOption.setOnClick("misys.exportListFormat('" + BusinessCodes.N031_EXPORT_CSV + "');");
		csvOption.setHref(TechnicalResourceProvider.JS_VOID_HREF_STRING);
		
		A xlsOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_XLS"));
		xlsOption.setOnClick("misys.exportListFormat('" + BusinessCodes.N031_EXPORT_XLS + "');");
		xlsOption.setHref(TechnicalResourceProvider.JS_VOID_HREF_STRING);

		A mt940MsgOption = new A().addElement(Localization.getGTPString(
				language,
					"OUTPUT_FORMAT_MT940_MSG"));
		mt940MsgOption.setOnClick("misys.exportListFormat('"
				+ BusinessCodes.N031_EXPORT_SWIFT_MSG
					+ "');");

		Div bookmarkContent = new Div();
		bookmarkContent.addElement(pdfOption)
				.addElement(new BR())
				.addElement(csvOption)
				.addElement(new BR())
				.addElement(mt940MsgOption)
				.addElement(new BR())
				.addElement(xlsOption);
		tooltipDialog.addElement(bookmarkContent);

		dropDownButton.addElement(tooltipDialog);
		exportContainer.addElement(dropDownButton);

		container.addElement(exportContainer);

		// For alignment of search button
		Div actions = new Div();
		Label emptylabel = new Label();
		emptylabel.addAttribute("style", "text-align:left");
		emptylabel.addAttribute("style", "width:250px");

		Button searchButton = new Button();
		searchButton.addAttribute("dojoType", "dijit.form.Button");
		searchButton.addAttribute("type", "submit");
		searchButton.addAttribute("id", "submit");
		actions.addElement(emptylabel);
		searchButton.addElement(Localization.getGTPString(language, "ACTION_USER_SEARCH"));

		actions.addElement(searchButton);
		form.addElement(actions);

		return container;
	}

}
