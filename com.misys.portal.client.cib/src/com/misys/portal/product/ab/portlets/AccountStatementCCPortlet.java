package com.misys.portal.product.ab.portlets;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoDropDownButton;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dijit.form.Form;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * This portlet is used to display a list of Statements
 */
public class AccountStatementCCPortlet extends ActionPortlet
{
	
	
	private static final String BOTH = "Both";

	private static final String CREDIT = "Deposit";

	private static final String DEBIT = "Withdrawal";

	private static final String TRANS_TYPE_FK = "TRANS_TYPE_FK";

	private static final String TRANTYPE = "trantype";

	private static final String DESC_FK = "DESC_FK";

	private static final String DESCRIPTIONROW = "description";

	private static final String TOFIELD2 = "transaction_amt_to";

	private static final String FROM2 = "CHEQUE_TRANS_AMT_FROM";

	private static final String TO2 = "CHEQUE_TRANS_AMT_TO";

	private static final String CHEQUE_TRANS_AMT_FK = "CHEQUE_TRANS_AMT_FK";

	private static final String CHEQUEAMTROW2 = "transaction_amt_from";

	private static final String FILENAME2 = "filename";

	private static final String RANGE_OPTION = "rangeOption";

	private static final String EXPORT_LIST = "export_list";

	private static final String SEARCH_DIV = "search_div";

	private static final String ACCOUNT_POSTING_RANGE_NOTE = "ACCOUNT_POSTING_RANGE_NOTE";

	private static final String ACCOUNT_STMT_RANGE_NOTE = "ACCOUNT_STMT_RANGE_NOTE";

	private static final String NOTE_DIV = "note_div";

	private static final String LIMIT_RANGE = "limit_range";

	private static final String PREVIOUS_MONTH_START = "previousMonthStart";

	private static final String PREVIOUS_MONTH_END = "previousMonthEnd";

	private static final String CURRENT_MONTH_START = "currentMonthStart";

	private static final String YESTERDAY = "yesterday";

	private static final String DD_MM_YYYY = "dd/MM/yyyy";

	private static final String DATETO_LABEL = "DATETO_LABEL";

	private static final String TO_DATE = "to_date";

	private static final String DATEFROM_LABEL = "DATEFROM_LABEL";

	private static final String FROM_DATE = "from_date";

	private static final String STMT_RANGE = "stmtRange";

	private static final String TRANSACTION_DATE_LABEL_CC = "TRANSACTION_DATE_LABEL_CC";

	private static final String PREVIOUS_MONTH = "Previous Month";

	private static final String CURRENT_MONTH = "Current Month";

	private static final String CURRENT_DAY = "Current Day";

	private static final String PREVIOUS_DAY = "Previous Day";

	private static final String DATERANGE_PREVIOUS_MONTH = "DATERANGE_PREVIOUS_MONTH";

	private static final String DATERANGE_CURRENT_MONTH = "DATERANGE_CURRENT_MONTH";

	private static final String DATERANGE_PREVIOUS_DAY = "DATERANGE_PREVIOUS_DAY";

	private static final String DATERANGE_CURRENT_DAY = "DATERANGE_CURRENT_DAY";

	private static final String DATE_RANGES = "dateRanges";

	private static final String BIC_CODE = "bic_code";

	private static final String OWNER_TYPE = "owner_type";

	private static final String ACCOUNT_TYPE2 = "account_type";

	private static final String ACTION_USER_ACCOUNT = "ACTION_USER_ACCOUNT";

	private static final String ACCOUNT_ID = "account_id";

	private static final String CREDIT_CARD_LABEL = "CREDIT_CARD_LABEL";

	private static final String ACCOUNT_NO = "account_no";

	private static final String ACTION_USER_ENTITY = "ACTION_USER_ENTITY";

	private static final String SEARCH = "SEARCH";

	private static final String SEARCH_ENTITY = "SEARCH_ENTITY";

	private static final String COMPANY = "company";

	private static final String COMPANY_LABEL = "COMPANY_LABEL";

	private static final String CREATE_DATE2 = "create_date2";

	private static final String CREATE_DATE = "create_date";

	private static final String STMTRANGE = "stmtrange";

	private static final String ENTITY_INQUIRY_QUERY = "select b.abbv_name from "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
				+ " a JOIN gtp_entity b ON a.entity_id = b.entity_id where a.account_id = ? and a.user_id = ? and a.context_key = ? and a.context_value = ?";

	private static final Logger LOG = LoggerFactory.getLogger(AccountStatementCCPortlet.class);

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

	public Entity getEntity(int accountId, RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		PreparedStatement stmt = null;
		Connection con = null;
		ResultSet rset = null;
		Entity entity = new Entity();
		try
		{
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement(ENTITY_INQUIRY_QUERY);
			stmt.setInt(1, accountId);
			stmt.setInt(2, user.getId());
			stmt.setString(3, UserAccountSet.ViewSTMT);
			stmt.setString(4, BusinessCodes.N034_YES);
			rset = stmt.executeQuery();
			while (rset.next())
			{
				entity = user.getEntity(rset.getString(1));
			}
		}
		catch (Exception e)
		{
			LOG.error("Unable to retrieve Entity from account : " + accountId, e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return entity;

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
			data.getParameters().add(STMTRANGE, "3");
			data.getParameters().add(TechnicalResourceProvider.ENTITY, entity.getAbbv_name().getValue());
			Calendar calFirstDay = Calendar.getInstance();
			calFirstDay.set(Calendar.DAY_OF_MONTH, 1);
			String monthStartIso = ConvertTools.timestampToIsoDateString(new Timestamp(
					calFirstDay.getTimeInMillis()));
			data.getParameters().add(CREATE_DATE, monthStartIso);
			Calendar calToday = Calendar.getInstance();
			calToday.add(Calendar.DATE, 0);
			String todayIso = ConvertTools.timestampToIsoDateString(new Timestamp(
					calToday.getTimeInMillis()));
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
		FormFieldRow row = new FormFieldRow(COMPANY, Localization.getGTPString(
				language,
					COMPANY_LABEL));
		row.addElement(new Div().addElement(user.getCompany()).setClass("content"));
		fieldDiv.addElement(row);

		String name = TechnicalResourceProvider.ENTITY;
		FormFieldRow searchParameter = new FormFieldRow(name, Localization.getGTPString(
				language,
					SEARCH_ENTITY));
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

		// Search Criteria for User Account
		String accountNo = ACCOUNT_NO;
		//accountId.substring(1, 4);
		searchParameter = new FormFieldRow(accountNo, Localization.getGTPString(
				language,
					CREDIT_CARD_LABEL));
		TextBox field2 = new TextBox(accountNo);

		field2.addAttribute("size", 15);
		field2.addAttribute("maxlength", 19);
		field2.addAttribute("required", "true");
		field2.addAttribute("readonly", "true");
		field2.addAttribute("type", "text");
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

		IMG aAccount = new IMG(ImageResourceProvider.getImage(SEARCH)).setBorder(0);
		aAccount.setTitle(Localization.getGTPString(language, ACTION_USER_ACCOUNT));
		aAccount.setAlt(Localization.getGTPString(language, ACTION_USER_ACCOUNT));

		String accType = ACCOUNT_TYPE2;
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

		String acctOwnerType = OWNER_TYPE;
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

		String bicCode = BIC_CODE;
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

		String accountTypes = "06";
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
		dateRanges.addAttribute("id", DATE_RANGES);
		String statementRange = STMTRANGE;

		List<String> availableDateRange = new ArrayList<String>();
		List<String> dateRangeId = new ArrayList<String>();
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_CURRENT_DAY));
		dateRangeId.add(CURRENT_DAY);
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_PREVIOUS_DAY));
		dateRangeId.add(PREVIOUS_DAY);
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_CURRENT_MONTH));
		dateRangeId.add(CURRENT_MONTH);
		availableDateRange.add(Localization.getGTPString(language, DATERANGE_PREVIOUS_MONTH));
		dateRangeId.add(PREVIOUS_MONTH);
		int i;
		for (i = 0;i < availableDateRange.size(); i++)
		{
			if (i == 0)
			{
				searchParameter = new FormFieldRow(statementRange, Localization.getGTPString(
						language,
							TRANSACTION_DATE_LABEL_CC));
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
			if ((data.getParameters().get(STMT_RANGE) != null)
					&& data.getParameters().get(STMT_RANGE).equals((new Integer(i + 1)).toString()))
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
		parameterSelector.addAttribute("value", i);
		parameterSelector.addAttribute("type", "radio");
		parameterSelector.addAttribute("dojoType", "dijit.form.RadioButton");
		parameterSelector.addAttribute("name", statementRange);
		parameterSelector.addAttribute("id", "dateRange");
		searchParameter.addElement(parameterSelector);

		String datePatternConstraint = "{datePattern:'"
				+ Localization.getGTPString(language, TechnicalResourceProvider.DATE_FORMAT)
					+ "'}";
		TextBox fromfield = new TextBox(FROM_DATE);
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

		TextBox tofield = new TextBox(TO_DATE);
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

		if ((data.getParameters().get(STMT_RANGE) != null)
				&& data.getParameters().get(STMT_RANGE).equals((new Integer(i)).toString()))
		{
			parameterSelector.addAttribute("checked", "true");
			fromfield.setValue(data.getParameters().get(CREATE_DATE));
			tofield.setValue(data.getParameters().get(CREATE_DATE2));
		}
		dateRanges.addElement(searchParameter);
		fieldDiv.addElement(dateRanges);

		Calendar calendar = Calendar.getInstance();

		SimpleDateFormat sdf1 = new SimpleDateFormat(DD_MM_YYYY);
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
		TextBox currentMonthStart = new TextBox(CURRENT_MONTH_START);
		currentMonthStart.addAttribute("type", "hidden");
		currentMonthStart.addAttribute("id", CURRENT_MONTH_START);
		currentMonthStart.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(currentMonthStart);

		// previous month end
		calendar.set(java.util.Calendar.DAY_OF_MONTH, 1);
		calendar.add(java.util.Calendar.DAY_OF_MONTH, -1);
		TextBox previousMonthEnd = new TextBox(PREVIOUS_MONTH_END);
		previousMonthEnd.addAttribute("type", "hidden");
		previousMonthEnd.addAttribute("id", PREVIOUS_MONTH_END);
		previousMonthEnd.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(previousMonthEnd);

		// previous month start
		calendar.set(java.util.Calendar.DAY_OF_MONTH, 1);
		TextBox previousMonthStart = new TextBox(PREVIOUS_MONTH_START);
		previousMonthStart.addAttribute("type", "hidden");
		previousMonthStart.addAttribute("id", PREVIOUS_MONTH_START);
		previousMonthStart.setValue(sdf1.format(new Date(calendar.getTimeInMillis())));
		dateRanges.addElement(previousMonthStart);

		Div rangeParametersDiv = new Div();
		rangeParametersDiv.setID("rangeParametersDiv");
		TextBox createDateFrom = new TextBox(CREATE_DATE);
		createDateFrom.addAttribute("dojoType", "dijit.form.DateTextBox");
		if (data.getParameters().containsKey(CREATE_DATE))
		{
			createDateFrom.setValue(data.getParameters().get(CREATE_DATE));
		}
		createDateFrom.addAttribute("hidden", "true");
		createDateFrom.addAttribute("constraints", datePatternConstraint);
		rangeParametersDiv.addElement(createDateFrom);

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

		TextBox limitRange = new TextBox(LIMIT_RANGE);
		limitRange.addAttribute("type", "hidden");
		limitRange.addAttribute("id", LIMIT_RANGE);
		limitRange.setValue(JetspeedResources.getInt(JetspeedResources.ACCOUNT_STATEMENT_SEARCH_PERIOD));
		dateRanges.addElement(limitRange);

		Div range = new Div();
		range.addAttribute("id", NOTE_DIV);
		FormFieldRow date_range_note = new FormFieldRow();
		date_range_note.addElement(
				new Div().addElement(Localization.getGTPString(language, ACCOUNT_STMT_RANGE_NOTE)))
				.setClass("content");
		range.addElement(date_range_note);
		dateRanges.addElement(range);

		// disclaimer for date range
		Div searchPeriod = new Div();
		searchPeriod.addAttribute("id", SEARCH_DIV);
		FormFieldRow searchPeriodNote = new FormFieldRow();
		date_range_note.addElement(new Div().addElement(
				Localization.getFormattedString(language, ACCOUNT_POSTING_RANGE_NOTE, new String[]
				{ JetspeedResources.getString(JetspeedResources.ACCOUNT_STATEMENT_SEARCH_PERIOD) }))
				.setClass("content"));
		searchPeriod.addElement(searchPeriodNote);
		dateRanges.addElement(searchPeriod);

	

		TextBox rangeValue = new TextBox(RANGE_OPTION);
		rangeValue.addAttribute("type", "hidden");
		rangeValue.addAttribute("id", RANGE_OPTION);
		searchParameter.addElement(rangeValue);

		Div fieldDiv21 = new Div();
		fieldDiv21.setClass("widgetContainer");
		form.addElement(fieldDiv21);
		Div columnWrapperOne21 = new Div();
		columnWrapperOne21.setClass("search-column-wrapper");	
		
		
		FormFieldRow chequeamtrow = new FormFieldRow();
		
		String transactionAmt = CHEQUEAMTROW2;
		FormFieldRow searchParameter1 = new FormFieldRow(transactionAmt, Localization.getGTPString(
				language,
					CHEQUE_TRANS_AMT_FK));
		label = new Label();
		// label for the 'TO' field
		label.addElement(Localization.getGTPString(language, DATETO_LABEL));

		label.addAttribute("style", "width:30px;");
		Label labelTag = new Label();
		labelTag.setStyle("width: 4em");
		labelTag.addElement(Localization.getGTPString(language, FROM2));
		
		Label labelTagto = new Label();
		labelTagto.setStyle("width: 4em");
		labelTagto.addElement(Localization.getGTPString(language, TO2));
		
		
		TextBox field4 = new TextBox(transactionAmt);
		field4.addAttribute("size", 15);
		field4.setStyle("width: " + 10 + "em");
		
		String chequetofield = TOFIELD2;
		TextBox field5 = new TextBox(chequetofield);
		field5.addAttribute("size", 15);
		field5.setStyle("width: " + 10 + "em");
		if(data.getParameters().get(CHEQUEAMTROW2) != null){
			field4.setValue(data.getParameters().get(CHEQUEAMTROW2));
		}
		searchParameter1.addElement(field4);
		searchParameter1.addElement(labelTagto);
		searchParameter1.addElement(field5);
		if(data.getParameters().get(TOFIELD2)!= null){
			field5.setValue(data.getParameters().get(TOFIELD2));
		}
		chequeamtrow.addElement(new Div().addElement(searchParameter1).setClass("content"));

		searchParameter1.addElement(field5);
					
		fieldDiv21.addElement(searchParameter1);
			
		//Transaction Amount End
		
		//Description Starts
			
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
		field6.setStyle("width: " + 10 + "em");
		searchParameter12.setStyle("font-weigth:normal");
		searchParameter12.addElement(field6);
		descrow.addElement(new Div().addElement(searchParameter12).setClass("content"));
		fieldDiv1.addElement(searchParameter12);
		if(data.getParameters().get(DESCRIPTIONROW) != null){
			field6.setValue(data.getParameters().get(DESCRIPTIONROW));
		}
			fieldDiv1.addElement(columnWrapperOne1);
		//Ends

			
			//Transaction Type Starts
		Div fieldDiv11 = new Div();
		fieldDiv11.setClass("widgetContainer");
		form.addElement(fieldDiv11);

		Div columnWrapperOne11 = new Div();
		columnWrapperOne11.setClass("search-column-wrapper");
		String name11 = TRANTYPE;
		FormFieldRow searchParameter3 = new FormFieldRow(name11, Localization.getGTPString(
				language,
					TRANS_TYPE_FK));

		String tType = data.getParameters().get(TRANTYPE);
		Boolean dStatus =false, cStatus =false , bStatus = false;
		if(tType != null){
			if(tType.equals("01")){
				dStatus=true;
			}else if(tType.equals("02")){
				cStatus=true;
			}else if(tType.equals("03")){
				bStatus=true;
			}	
		}
		
		
		Option emptyOption = new Option("*").addElement(" ");		
		emptyOption.addElement((Element) new Option("01").addElement(DEBIT).setSelected(dStatus));
		emptyOption.addElement((Element) new Option("02").addElement(CREDIT).setSelected(cStatus));
		emptyOption.addElement((Element) new Option("03").addElement(BOTH).setSelected(bStatus));
		FilteringSelect field1 = new FilteringSelect(name11);
		field1.addElement((Element) emptyOption);

		// TextBox field = new TextBox("account");
		field1.addAttribute("size", 15);
		field1.addAttribute("maxlength", 34);
		field1.setStyle("width: " + 15 + "em");
		if (data.getParameters().get(TRANTYPE) != null)
		{
			field1.addAttribute("selected",data.getParameters().get(TRANTYPE));// setValue(data.getParameters().get("account_type"));
		}
		searchParameter3.addElement(field1);
		columnWrapperOne11.addElement(searchParameter3);

		// Ends

		fieldDiv11.addElement(columnWrapperOne11);
		//FK Transaction End

		//Transaction Type//end

		// A parameter to indicate the export result is stored in the memory
		
		
		TextBox export = new TextBox(EXPORT_LIST);
		export.setClass("hide");
		searchParameter.addElement(export);

		TextBox filename = new TextBox(FILENAME2);
		filename.addAttribute("type", "hidden");
		searchParameter.addElement(filename);
		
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

		A csvOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_CSV"));
		csvOption.setOnClick("misys.exportListFormat('" + BusinessCodes.N031_EXPORT_CSV + "');");
		
		A xlsOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_XLS"));
		xlsOption.setOnClick("misys.exportListFormat('" + BusinessCodes.N031_EXPORT_XLS + "');");

		Div bookmarkContent = new Div();
		bookmarkContent.addElement(pdfOption)
				.addElement(new BR())
				.addElement(csvOption)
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
