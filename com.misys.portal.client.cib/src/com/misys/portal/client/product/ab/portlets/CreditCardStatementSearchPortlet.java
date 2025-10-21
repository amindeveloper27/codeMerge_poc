package com.misys.portal.client.product.ab.portlets;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.B;
import org.apache.ecs.html.BR;
import org.apache.ecs.html.Button;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Input;
import org.apache.ecs.html.Label;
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
import com.misys.portal.common.portlets.ActionPortlet;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoDropDownButton;
import com.misys.portal.common.widgets.dijit.form.Form;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.security.GTPUser;

public class CreditCardStatementSearchPortlet extends ActionPortlet
{
	private static final String ACTION_USER_SEARCH2 = "ACTION_USER_SEARCH";

	private static final String SUBMIT2 = "submit";

	private static final String DIJIT_FORM_BUTTON = "dijit.form.Button";

	private static final String OUTPUT_FORMAT_MT940_MSG = "OUTPUT_FORMAT_MT940_MSG";

	private static final String MISYS_EXPORT_LIST_FORMAT_SWIFT = "misys.exportListFormat('swift');";

	private static final String MISYS_EXPORT_LIST_FORMAT_CSV = "misys.exportListFormat('csv');";

	private static final String OUTPUT_FORMAT_CSV = "OUTPUT_FORMAT_CSV";

	private static final String OUTPUT_FORMAT_PDF = "OUTPUT_FORMAT_PDF";

	private static final String MISYS_EXPORT_LIST_FORMAT_PDF = "misys.exportListFormat('pdf');";

	private static final String TOOL_TIP_FROM_DROP_DOWN = "toolTipFromDropDown";

	private static final String DIJIT_TOOLTIP_DIALOG = "dijit.TooltipDialog";

	private static final String ACTION_USER_DOWNLOAD_FILE = "ACTION_USER_DOWNLOAD_FILE";

	private static final String IN_MEMORY_EXPORT = "in_memory_export";

	private static final String RANGE_OPTION = "rangeOption";

	private static final String FILENAME2 = "filename";

	private static final String HIDE = "hide";

	private static final String EXPORT_LIST = "export_list";

	private static final String ACCOUNT_POSTING_RANGE_NOTE = "ACCOUNT_POSTING_RANGE_NOTE";

	private static final String SEARCH_DIV = "search_div";

	private static final String LIMIT_RANGE = "limit_range";

	private static final String NOTE_DIV = "note_div";

	private static final String ACCOUNT_STMT_RANGE_NOTE = "ACCOUNT_STMT_RANGE_NOTE";

	private static final String ACCOUNT_STATEMENT_SEARCH_PERIOD = "account.statement.search.period";

	private static final String RANGE_PARAMETERS_DIV = "rangeParametersDiv";

	private static final String PREVIOUS_MONTH_START = "previousMonthStart";

	private static final String PREVIOUS_MONTH_END = "previousMonthEnd";

	private static final String CURRENT_MONTH_START = "currentMonthStart";

	private static final String YESTERDAY = "yesterday";

	private static final String TODAY = "today";

	private static final String DD_MM_YYYY = "dd/MM/yyyy";

	private static final String DATETO_LABEL = "DATETO_LABEL";

	private static final String TO_DATE = "to_date";

	private static final String DATEFROM_LABEL = "DATEFROM_LABEL";

	private static final String SMALL = "small";

	private static final String CONSTRAINTS = "constraints";

	private static final String DIJIT_FORM_DATE_TEXT_BOX = "dijit.form.DateTextBox";

	private static final String FROM_DATE = "from_date";

	private static final String DATE_FORMAT = "DATE_FORMAT";

	private static final String NULL_VALUE = "";

	private static final String DATE_RANGE = "dateRange";

	private static final String RADIO = "radio";

	private static final String CHECKED = "checked";

	private static final String STMT_RANGE = "stmtRange";

	private static final String DIJIT_FORM_RADIO_BUTTON = "dijit.form.RadioButton";

	private static final String DOJO_TYPE = "dojoType";

	private static final String NAME2 = "name";

	private static final String VALUE = "value";

	private static final String DATERANGE_LABEL = "DATERANGE_LABEL";

	private static final String PREVIOUS_MONTH = "Previous Month";

	private static final String CURRENT_DAY = "Current Day";

	private static final String PREVIOUS_DAY = "Previous Day";

	private static final String CURRENT_MONTH = "Current Month";

	private static final String DATERANGE_PREVIOUS_MONTH = "DATERANGE_PREVIOUS_MONTH";

	private static final String DATERANGE_CURRENT_MONTH = "DATERANGE_CURRENT_MONTH";

	private static final String DATERANGE_PREVIOUS_DAY = "DATERANGE_PREVIOUS_DAY";

	private static final String DATERANGE_CURRENT_DAY = "DATERANGE_CURRENT_DAY";

	private static final String ACCOUNT_STATEMENT_ACCOUNT_TYPES = "account.statement.account.types";

	private static final String BIC_CODE = "bic_code";

	private static final String OWNER_TYPE = "owner_type";

	private static final String ID = "id";

	private static final String TYPE = "type";

	private static final String ACCOUNT_TYPE = "account_type";

	private static final String ACTION_USER_ACCOUNT = "ACTION_USER_ACCOUNT";

	private static final String ACCOUNT_ID = "account_id";

	private static final String WIDTH_15EM = "width: 15em";

	private static final String READONLY = "readonly";

	private static final String ACCOUNT_NUMBER_LABEL = "ACCOUNT_NUMBER_LABEL";

	private static final String ACCOUNT_NO = "account_no";

	private static final String SEARCH = "SEARCH";

	private static final String ACTION_USER_ENTITY = "ACTION_USER_ENTITY";

	private static final String HIDDEN = "hidden";

	private static final String TRUE = "true";

	private static final String SIZE = "size";

	private static final String MAXLENGTH = "maxlength";

	private static final String REQUIRED = "required";

	private static final String SEARCH_ENTITY = "SEARCH_ENTITY";

	private static final String CONTENT = "content";

	private static final String COMPANY_LABEL = "COMPANY_LABEL";

	private static final String COMPANY = "company";

	private static final String POST = "POST";

	private static final String METHOD = "method";

	private static final String ACTION = "action";

	private static final String OPERATION = "operation";

	private static final String TRANSACTION_SEARCH_FORM = "TransactionSearchForm";

	private static final String SEARCH_CRITERIA = "searchCriteria";

	private static final String WIDGET_CONTAINER = "widgetContainer";

	private static final String CREATE_DATE2 = "create_date2";

	private static final String CREATE_DATE = "create_date";

	private static final String STMTRANGE = "stmtrange";

	private static final String ENTITY = "entity";

	private static final String FEATUREID = "featureid";

	private static final String AB_ACCOUNT_STATEMENT_ACCESS = "ab_account_statement_access";

	private static final String ENTITY_INQUIRY_QUERY = "select b.abbv_name from GTP_USER_ACCOUNT a JOIN gtp_entity b ON a.entity_id = b.entity_id where a.account_id = ? and a.user_id = ? and a.context_key = ? and a.context_value = ?";

	private static final Log LOG = LogFactory.getLog(CreditCardStatementSearchPortlet.class);

	public ConcreteElement getContent(RunData data)
	{
		try
		{
			GTPUser user = (GTPUser) data.getUser();
			if (GTPSecurityCheck.hasPermission(
					user.getACL(),
						AB_ACCOUNT_STATEMENT_ACCESS,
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

	public Entity getEntity(int accountId, RunData data)
	{

		return null;
	}

	public ConcreteElement openAccountStatementSearch(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		UserAccountSet accountSet = null;
		Account selectedAccount = null;
		String accountId = data.getParameters().get(FEATUREID);
		String searchEntity = data.getParameters().get(ENTITY);

		if ((searchEntity == null) && (accountId != null))
		{
			int acctId = Integer.parseInt(accountId);
			Entity entity = getEntity(acctId, data);
			data.getParameters().add(STMTRANGE, "3");
			data.getParameters().add(ENTITY, entity.getAbbv_name().getValue());
			Calendar calFirstDay = Calendar.getInstance();
			calFirstDay.set(5, 1);
			String monthStartIso = ConvertTools.timestampToIsoDateString(new Timestamp(
					calFirstDay.getTimeInMillis()));
			data.getParameters().add(CREATE_DATE, monthStartIso);
			Calendar calToday = Calendar.getInstance();
			calToday.add(5, 0);
			String todayIso = ConvertTools.timestampToIsoDateString(new Timestamp(
					calToday.getTimeInMillis()));
			data.getParameters().add(CREATE_DATE2, todayIso);
		}

		LOG.info("entity parameter: " + data.getParameters().get(ENTITY));

		if (data.getParameters().get(FEATUREID) != null)
		{
			int featureId = Integer.parseInt(data.getParameters().get(FEATUREID));
			accountSet = user.getAccounts();
			if (accountSet.getAccounts().containsKey(Integer.valueOf(featureId)))
			{
				selectedAccount = (Account) accountSet.getAccounts().get(Integer.valueOf(featureId));
			}
		}
		ElementContainer container = new ElementContainer();

		Div pane = new Div();
		pane.setClass(WIDGET_CONTAINER);
		pane.setID(SEARCH_CRITERIA);
		Script script = new Script();
		script.addElement("dojo.ready(function(){dojo.require('misys.binding.cash.account_statement_search');});");
		pane.addElement(script);
		container.addElement(pane);

		Form form = new Form(TRANSACTION_SEARCH_FORM);
		String operation = data.getParameters().get(OPERATION);

		RequestParametersSet paramsAddSet = new RequestParametersSet().add(new RequestParameter(
				OPERATION, operation));
		GTPScreen gtpScreen = GTPRequestActionBinder.getGTPScreen(data.getScreen());
		String action = AnchorBuilder.getRelativeURL(gtpScreen.getScreenName(), paramsAddSet);

		form.addAttribute(ACTION, action);
		form.addAttribute(METHOD, POST);
		pane.addElement(form);

		Div fieldDiv = new Div();
		fieldDiv.setClass(WIDGET_CONTAINER);
		form.addElement(fieldDiv);

		FormFieldRow row = new FormFieldRow(COMPANY, Localization.getGTPString(
				language,
					COMPANY_LABEL));
		row.addElement(new Div().addElement(user.getCompany()).setClass(CONTENT));
		fieldDiv.addElement(row);

		String name = ENTITY;
		FormFieldRow searchParameter = new FormFieldRow(name, Localization.getGTPString(
				language,
					SEARCH_ENTITY));
		if (!user.getEntities().isEmpty())
		{

			TextBox field = new TextBox(name);
			field.addAttribute(SIZE, 15);
			field.addAttribute(MAXLENGTH, 34);
			field.addAttribute(REQUIRED, TRUE);
			field.setStyle(WIDTH_15EM);
			if (user.getEntities().size() == 1)
			{
				field.setValue(((Entity) user.getEntities().get(0)).getAbbv_name().getValue());
				field.setType(HIDDEN);
				searchParameter.addElement(new Div().addElement(
						((Entity) user.getEntities().get(0)).getAbbv_name().getValue()).setClass(
						CONTENT));

			}
			else if (data.getParameters().get(ENTITY) != null)
			{
				field.setValue(data.getParameters().get(ENTITY));
			}

			searchParameter.addElement(field);

			IMG aEntity = new IMG(ImageResourceProvider.getImage(SEARCH)).setBorder(0);
			aEntity.setTitle(Localization.getGTPString(language, ACTION_USER_ENTITY));
			aEntity.setAlt(Localization.getGTPString(language, ACTION_USER_ENTITY));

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

		String accountNo = ACCOUNT_NO;
		searchParameter = new FormFieldRow(accountNo, Localization.getGTPString(
				language,
					ACCOUNT_NUMBER_LABEL));
		TextBox field2 = new TextBox(accountNo);

		field2.addAttribute(SIZE, 15);
		field2.addAttribute(MAXLENGTH, 19);
		field2.addAttribute(REQUIRED, TRUE);
		field2.addAttribute(READONLY, TRUE);
		field2.setStyle(WIDTH_15EM);
		if (data.getParameters().get(accountNo) != null)
		{
			field2.setValue(data.getParameters().get(accountNo));
		}
		if (selectedAccount != null)
		{
			field2.setValue(selectedAccount.getAccount_no().getStringValue());
		}

		if ((data.getParameters().get(accountNo) == null)
				|| (NULL_VALUE.equals(data.getParameters().get(accountNo))))
		{
			if ((data.getParameters().get(ACCOUNT_ID) != null)
					&& (!NULL_VALUE.equals(data.getParameters().get(ACCOUNT_ID))))
			{
				accountSet = user.getAccounts();
				Account acc = (Account) accountSet.getAccounts().get(
						Integer.valueOf(Integer.parseInt(data.getParameters().get(ACCOUNT_ID))));
				field2.setValue(acc.getAccount_no().getStringValue());
			}
		}
		IMG aAccount = new IMG(ImageResourceProvider.getImage(SEARCH)).setBorder(0);
		aAccount.setTitle(Localization.getGTPString(language, ACTION_USER_ACCOUNT));
		aAccount.setAlt(Localization.getGTPString(language, ACTION_USER_ACCOUNT));

		String accType = ACCOUNT_TYPE;
		TextBox accountType = new TextBox(accType);
		accountType.addAttribute(TYPE, HIDDEN);
		accountType.addAttribute(ID, accType);
		if (data.getParameters().get(accType) != null)
		{
			accountType.setValue(data.getParameters().get(accType));
		}
		searchParameter.addElement(accountType);

		String accID = ACCOUNT_ID;
		TextBox accId = new TextBox(accID);
		accId.addAttribute(TYPE, HIDDEN);
		accId.addAttribute(ID, accID);
		if (data.getParameters().get(ACCOUNT_ID) != null)
		{
			accId.setValue(data.getParameters().get(ACCOUNT_ID));
		}
		if (data.getParameters().get(FEATUREID) != null)
		{
			accId.setValue(data.getParameters().get(FEATUREID));
		}
		searchParameter.addElement(accId);

		String acctOwnerType = OWNER_TYPE;
		TextBox ownerType = new TextBox(acctOwnerType);
		ownerType.addAttribute(TYPE, HIDDEN);
		ownerType.addAttribute(ID, acctOwnerType);
		if (data.getParameters().get(acctOwnerType) != null)
		{
			ownerType.setValue(data.getParameters().get(acctOwnerType));

		}
		else if ((data.getParameters().get(acctOwnerType) == null)
				&& (data.getParameters().get(FEATUREID) != null))
		{
			try
			{
				Account acc = new Account();
				acc.retrieve(data.getParameters().get(FEATUREID));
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

		String bicCode = BIC_CODE;
		TextBox bicCodeTextBox = new TextBox(bicCode);
		bicCodeTextBox.addAttribute(TYPE, HIDDEN);
		bicCodeTextBox.addAttribute(ID, bicCode);
		if (data.getParameters().get(bicCode) != null)
		{
			bicCodeTextBox.setValue(data.getParameters().get(bicCode));

		}
		else if (selectedAccount != null)
		{
			data.getParameters().add(bicCode, selectedAccount.getIso_code().getStringValue());
			bicCodeTextBox.setValue(selectedAccount.getIso_code().getStringValue());
		}
		searchParameter.addElement(bicCodeTextBox);

		String accountTypes = JetspeedResources.getString(ACCOUNT_STATEMENT_ACCOUNT_TYPES);
		searchParameter.addElement(field2);
		if (!user.getEntities().isEmpty())
		{
			A anchorAccount = new A().setHref(
					"javascript:misys.showSearchUserAccountsDialog('useraccount',\"['','"
							+

							accountNo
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
								+ "View STMT"
								+ "','','','','','','"
								+ accountTypes
								+ "')").addElement(aAccount);
			searchParameter.addElement(anchorAccount);
		}
		else
		{
			A anchorAccount = new A().setHref(
					"javascript:misys.showSearchUserAccountsDialog('useraccount',\"['','"
							+

							accountNo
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
								+ "View STMT"
								+ "','','','','','','"
								+ accountTypes
								+ "')").addElement(aAccount);
			searchParameter.addElement(anchorAccount);
		}

		fieldDiv.addElement(searchParameter);

		Div dateRanges = new Div();
		dateRanges.addAttribute(ID, "dateRanges");
		String statementRange = STMTRANGE;

		List<String> availableDateRange = new ArrayList();
		List<String> dateRangeId = new ArrayList();
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_CURRENT_DAY));
		dateRangeId.add(CURRENT_DAY);
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_PREVIOUS_DAY));
		dateRangeId.add(PREVIOUS_DAY);
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_CURRENT_MONTH));
		dateRangeId.add(CURRENT_MONTH);
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_PREVIOUS_MONTH));
		dateRangeId.add(PREVIOUS_MONTH);
		for (int i = 0; i < availableDateRange.size(); i++)
		{
			if (i == 0)
			{
				searchParameter = new FormFieldRow(statementRange, Localization.getGTPString(
						language,
							DATERANGE_LABEL));
			}
			else
			{
				searchParameter = new FormFieldRow(statementRange, NULL_VALUE);
			}
			Input parameterSelector = new Input(statementRange);
			parameterSelector.addAttribute(VALUE, i + 1);
			parameterSelector.addAttribute(TYPE, RADIO);
			parameterSelector.addAttribute(DOJO_TYPE, DIJIT_FORM_RADIO_BUTTON);
			parameterSelector.addAttribute(NAME2, statementRange);
			parameterSelector.addAttribute(ID, (String) dateRangeId.get(i));
			if ((data.getParameters().get(STMT_RANGE) != null)
					&& (data.getParameters().get(STMT_RANGE).equals(new Integer(i + 1).toString())))
			{
				parameterSelector.addAttribute(CHECKED, TRUE);
			}

			Label label = new Label();

			label.addElement((String) availableDateRange.get(i));
			label.addAttribute("style", "width:150px;text-align: left");
			searchParameter.addElement(parameterSelector);

			searchParameter.addElement(label);
			dateRanges.addElement(searchParameter);
		}

		searchParameter.addElement(new Div().addElement(new P().addElement(new B())).addAttribute(
				"style",
					"text-align:center"));
		searchParameter = new FormFieldRow(statementRange, NULL_VALUE);
		Input parameterSelector = new Input(statementRange);
		parameterSelector.addAttribute(VALUE, 5);
		parameterSelector.addAttribute(TYPE, RADIO);
		parameterSelector.addAttribute(DOJO_TYPE, DIJIT_FORM_RADIO_BUTTON);
		parameterSelector.addAttribute(NAME2, statementRange);
		parameterSelector.addAttribute(ID, DATE_RANGE);
		searchParameter.addElement(parameterSelector);

		String datePatternConstraint = "{datePattern:'"
				+ Localization.getGTPString(language, DATE_FORMAT)
					+ "'}";
		TextBox fromfield = new TextBox(FROM_DATE);
		fromfield.addAttribute(DOJO_TYPE, DIJIT_FORM_DATE_TEXT_BOX);
		fromfield.setMaxlength(10);
		fromfield.addAttribute(CONSTRAINTS, datePatternConstraint);
		fromfield.setClass(SMALL);

		Label label = new Label();

		label.addElement(Localization.getGTPString(language, DATEFROM_LABEL));
		label.addAttribute("style", "text-align:left;width:35px;");
		searchParameter.addElement(label);
		searchParameter.addElement(fromfield);

		TextBox tofield = new TextBox(TO_DATE);
		tofield.addAttribute(DOJO_TYPE, DIJIT_FORM_DATE_TEXT_BOX);
		tofield.setMaxlength(10);
		tofield.addAttribute(CONSTRAINTS, datePatternConstraint);
		tofield.setClass(SMALL);

		label = new Label();

		label.addElement(Localization.getGTPString(language, DATETO_LABEL));
		label.addAttribute("style", "width:30px;");
		searchParameter.addElement(label);
		searchParameter.addElement(tofield);

		if ((data.getParameters().get(STMT_RANGE) != null)
				&& (data.getParameters().get(STMT_RANGE).equals(new Integer(5).toString())))
		{
			parameterSelector.addAttribute(CHECKED, TRUE);
			fromfield.setValue(data.getParameters().get(CREATE_DATE));
			tofield.setValue(data.getParameters().get(CREATE_DATE2));
		}
		dateRanges.addElement(searchParameter);
		fieldDiv.addElement(dateRanges);

		Calendar calendar = Calendar.getInstance();

		SimpleDateFormat sdf1 = new SimpleDateFormat(DD_MM_YYYY);
		TextBox todaysDate = new TextBox(TODAY);
		todaysDate.addAttribute(TYPE, HIDDEN);
		todaysDate.addAttribute(ID, TODAY);
		todaysDate.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(todaysDate);

		calendar.add(5, -1);
		TextBox yesterdaysDate = new TextBox(YESTERDAY);
		yesterdaysDate.addAttribute(TYPE, HIDDEN);
		yesterdaysDate.addAttribute(ID, YESTERDAY);
		yesterdaysDate.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(yesterdaysDate);

		calendar.set(5, 1);
		TextBox currentMonthStart = new TextBox(CURRENT_MONTH_START);
		currentMonthStart.addAttribute(TYPE, HIDDEN);
		currentMonthStart.addAttribute(ID, CURRENT_MONTH_START);
		currentMonthStart.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(currentMonthStart);

		calendar.set(5, 1);
		calendar.add(5, -1);
		TextBox previousMonthEnd = new TextBox(PREVIOUS_MONTH_END);
		previousMonthEnd.addAttribute(TYPE, HIDDEN);
		previousMonthEnd.addAttribute(ID, PREVIOUS_MONTH_END);
		previousMonthEnd.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(previousMonthEnd);

		calendar.set(5, 1);
		TextBox previousMonthStart = new TextBox(PREVIOUS_MONTH_START);
		previousMonthStart.addAttribute(TYPE, HIDDEN);
		previousMonthStart.addAttribute(ID, PREVIOUS_MONTH_START);
		previousMonthStart.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(previousMonthStart);

		Div rangeParametersDiv = new Div();
		rangeParametersDiv.setID(RANGE_PARAMETERS_DIV);
		TextBox createDateFrom = new TextBox(CREATE_DATE);
		createDateFrom.addAttribute(DOJO_TYPE, DIJIT_FORM_DATE_TEXT_BOX);
		if (data.getParameters().containsKey(CREATE_DATE))
		{
			createDateFrom.setValue(data.getParameters().get(CREATE_DATE));
		}
		createDateFrom.addAttribute(HIDDEN, TRUE);
		createDateFrom.addAttribute(CONSTRAINTS, datePatternConstraint);
		rangeParametersDiv.addElement(createDateFrom);

		TextBox createDateTo = new TextBox(CREATE_DATE2);
		createDateTo.addAttribute(DOJO_TYPE, DIJIT_FORM_DATE_TEXT_BOX);
		if (data.getParameters().containsKey(CREATE_DATE2))
		{
			createDateTo.setValue(data.getParameters().get(CREATE_DATE2));
		}
		createDateTo.addAttribute(HIDDEN, TRUE);
		createDateTo.addAttribute(CONSTRAINTS, datePatternConstraint);
		rangeParametersDiv.addElement(createDateTo);
		dateRanges.addElement(rangeParametersDiv);

		TextBox limitRange = new TextBox(LIMIT_RANGE);
		limitRange.addAttribute(TYPE, HIDDEN);
		limitRange.addAttribute(ID, LIMIT_RANGE);
		limitRange.setValue(JetspeedResources.getInt(ACCOUNT_STATEMENT_SEARCH_PERIOD));
		dateRanges.addElement(limitRange);

		Div range = new Div();
		range.addAttribute(ID, NOTE_DIV);
		FormFieldRow date_range_note = new FormFieldRow();
		date_range_note.addElement(
				new Div().addElement(Localization.getGTPString(language, ACCOUNT_STMT_RANGE_NOTE)))
				.setClass(CONTENT);
		range.addElement(date_range_note);
		dateRanges.addElement(range);

		Div searchPeriod = new Div();
		searchPeriod.addAttribute(ID, SEARCH_DIV);
		FormFieldRow searchPeriodNote = new FormFieldRow();
		date_range_note.addElement(new Div().addElement(
				Localization.getFormattedString(language, ACCOUNT_POSTING_RANGE_NOTE, new String[]
				{ JetspeedResources.getString(ACCOUNT_STATEMENT_SEARCH_PERIOD) })).setClass(CONTENT));
		searchPeriod.addElement(searchPeriodNote);
		dateRanges.addElement(searchPeriod);

		TextBox export = new TextBox(EXPORT_LIST);
		export.setClass(HIDE);
		searchParameter.addElement(export);

		TextBox filename = new TextBox(FILENAME2);
		filename.addAttribute(TYPE, HIDDEN);
		searchParameter.addElement(filename);

		TextBox rangeValue = new TextBox(RANGE_OPTION);
		rangeValue.addAttribute(TYPE, HIDDEN);
		rangeValue.addAttribute(ID, RANGE_OPTION);
		searchParameter.addElement(rangeValue);

		TextBox inMemoryExport = new TextBox(IN_MEMORY_EXPORT);
		inMemoryExport.addAttribute(TYPE, HIDDEN);
		inMemoryExport.addAttribute(ID, IN_MEMORY_EXPORT);
		inMemoryExport.setValue(TRUE);
		searchParameter.addElement(inMemoryExport);

		Div exportContainer = new Div();
		exportContainer.setClass("widgetContainer clear exportContainer");

		DojoDropDownButton dropDownButton = new DojoDropDownButton();
		dropDownButton.addElement(new Span(Localization.getGTPString(
				language,
					ACTION_USER_DOWNLOAD_FILE)));
		dropDownButton.setStyle("float:right;");

		Div tooltipDialog = new Div();
		tooltipDialog.addAttribute(DOJO_TYPE, DIJIT_TOOLTIP_DIALOG);
		tooltipDialog.setStyle("outline: none;cursor:pointer;");
		tooltipDialog.setClass(TOOL_TIP_FROM_DROP_DOWN);

		A pdfOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_PDF"));
		pdfOption.setOnClick(MISYS_EXPORT_LIST_FORMAT_PDF);

		A csvOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_CSV"));
		csvOption.setOnClick(MISYS_EXPORT_LIST_FORMAT_CSV);
		
		A mt940MsgOption = new A().addElement(Localization.getGTPString(
				language,
					OUTPUT_FORMAT_MT940_MSG));
		mt940MsgOption.setOnClick(MISYS_EXPORT_LIST_FORMAT_SWIFT);

		Div bookmarkContent = new Div();
		bookmarkContent.addElement(pdfOption)
				.addElement(new BR())
				.addElement(csvOption)
				.addElement(new BR())
				.addElement(mt940MsgOption);
		tooltipDialog.addElement(bookmarkContent);

		dropDownButton.addElement(tooltipDialog);
		exportContainer.addElement(dropDownButton);

		container.addElement(exportContainer);

		Div actions = new Div();
		Label emptylabel = new Label();
		emptylabel.addAttribute("style", "text-align:left");
		emptylabel.addAttribute("style", "width:250px");

		Button searchButton = new Button();
		searchButton.addAttribute(DOJO_TYPE, DIJIT_FORM_BUTTON);
		searchButton.addAttribute(TYPE, SUBMIT2);
		searchButton.addAttribute(ID, SUBMIT2);
		actions.addElement(emptylabel);
		searchButton.addElement(Localization.getGTPString(language, ACTION_USER_SEARCH2));

		actions.addElement(searchButton);
		form.addElement(actions);

		return container;
	}
}