package com.misys.portal.cib.product.ab.portlets;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.Element;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.BR;
import org.apache.ecs.html.Button;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.H2;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Label;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.Script;
import org.apache.ecs.html.Span;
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
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoDropDownButton;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dijit.form.Form;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.core.project.util.DateUtils;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.ab.portlets.AccountSummarySearchPortlet;
import com.misys.portal.security.GTPUser;
import com.misys.portal.systemfeatures.account.AccountSet;

/**
 * This portlet is used to display a list of Statements
 */
public class CIBAccountSummarySearchPortlet extends AccountSummarySearchPortlet
{
	private static final Logger LOG = LoggerFactory.getLogger(AccountSummarySearchPortlet.class);
	
	private static final String EXTERNAL_ACCOUNT = "External Account";

	private static final String INQUIRY_RETAIL_LEDGER_PL_ACCOUNT = "Inquiry Retail / Ledger(PL) Account";

	private static final String CREDIT_CARD_ACCOUNT = "Credit Card Account";

	private static final String TERM_DEPOSIT_ACCOUNT = "Term Deposit Account";

	private static final String LOAN_ACCOUNT = "Loan Account";

	private static final String SAVINGS_ACCOUNT = "Savings Account";

	private static final String CURRENT_ACCOUNT = "Current Account";

	private static final String ACCOUNT_TYPE3 = "ACCOUNT_TYPE";

	private static final String ACCOUNT_TYPE2 = "account_type2";
	

	public ConcreteElement getDateInformation(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = null;
		String requestedEntity = data.getParameters().get("entity");
		Entity entity = user.getEntity(requestedEntity);
		try
		{
			if(requestedEntity != null && requestedEntity.equals("*"))
			{
				String displayDate = DateUtils.getTimezoneDate(data);
				H2 Title = new H2(Localization.getFormattedString(
						language,
							"ACCOUNT_SUMMARY_INFORMATION",
							new Object[]
							{ displayDate }));
				root = new ElementContainer();
				root.addElement(Title);
				return root;
				
			}
			else
			{
				if ((user.hasEntities() && (entity != null))
						|| !(user.hasEntities())
							|| (user.getEntities().size() == 1))
				{
					String displayDate = DateUtils.getTimezoneDate(data);
					H2 Title = new H2(Localization.getFormattedString(
							language,
								"ACCOUNT_SUMMARY_INFORMATION",
								new Object[]
								{ displayDate }));
					root = new ElementContainer();
					root.addElement(Title);
					return root;
				}
			}
		}
		catch (Exception e)
		{
			GTPException gtpException = new GTPException(data, "AccountSummarySearchPortlet", e);
			return gtpException.toECS(user.getLanguage(), "ERROR_MSG_GLOGAL_LIST");
		}
		return null;
	}

	/**
	 * To display the search criteria related to Account Statement
	 * 
	 * @param data
	 * @return
	 */
	public ConcreteElement openAccountSummarySearch(RunData data)
	{
		LOG.debug("entity parameter: " + data.getParameters().get("entity"));

		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer container = new ElementContainer();

		Div pane = new Div();
		pane.setClass("widgetContainer");
		pane.setID("searchCriteria");
		Script script = new Script();
		script.addElement("dojo.ready(function(){dojo.require('misys.binding.cash.account_summary_search');});");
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

		Div columnWrapperOne = new Div();
		columnWrapperOne.setClass("search-column-wrapper");

		// Company
		FormFieldRow row = new FormFieldRow("company", Localization.getGTPString(
				language,
					"COMPANY_LABEL"));
		row.addElement(new Div().addElement(user.getCompany()).setClass("content"));
		columnWrapperOne.addElement(row);

		// Search criteria for entity
		String name = "";
		FormFieldRow searchParameter = null;
		if (user.hasEntities())
		{
			name = "entity";
			searchParameter = new FormFieldRow(name,
					Localization.getGTPString(language, "SEARCH_ENTITY"));
			TextBox field = new TextBox(name);
			field.addAttribute("size", 15);
			field.addAttribute("maxlength", 34);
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
				if (data.getParameters().get("entity") != null)
				{
					field.setValue(data.getParameters().get("entity"));
					searchParameter.addElement(field);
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
									+ "'entityName','entityAddrLine1','entityAddrLine2','entityDom']\",'*','USER_WITH_ENTITY_WILDCARD', '"
									+ user.getCompany_abbv_name()
									+ "', '','', 'width:650px;height:350px;', '"
									+ Localization.getGTPString(language, "TABLE_SUMMARY_ENTITIES_LIST")
									+ "','','','')")
						.addElement(aEntity);
				searchParameter.addElement(anchorEntity);

				columnWrapperOne.addElement(searchParameter);
			}
			else
			{
				columnWrapperOne.addElement(searchParameter);
			}

		}

		// AB Customization Start
		// Account Type Dropdown Field

		String name1 = ACCOUNT_TYPE2;
		searchParameter = new FormFieldRow(name1, Localization.getGTPString(language, ACCOUNT_TYPE3));
		Option emptyOption = new Option("*").addElement(" ");
		if (data.getParameters().get(ACCOUNT_TYPE2) != null)
		{

			emptyOption.addElement((Element) new Option("01").addElement(CURRENT_ACCOUNT).setSelected(
					data.getParameters().get(ACCOUNT_TYPE2).equals("01")));
			emptyOption.addElement((Element) new Option("03").addElement(SAVINGS_ACCOUNT).setSelected(
					data.getParameters().get(ACCOUNT_TYPE2).equals("03")));
			emptyOption.addElement((Element) new Option("04").addElement(LOAN_ACCOUNT).setSelected(
					data.getParameters().get(ACCOUNT_TYPE2).equals("04")));
			emptyOption.addElement((Element) new Option("05").addElement(TERM_DEPOSIT_ACCOUNT)
					.setSelected(data.getParameters().get(ACCOUNT_TYPE2).equals("05")));
			emptyOption.addElement((Element) new Option("06").addElement(CREDIT_CARD_ACCOUNT)
					.setSelected(data.getParameters().get(ACCOUNT_TYPE2).equals("06")));
			emptyOption.addElement((Element) new Option("19").addElement(
					INQUIRY_RETAIL_LEDGER_PL_ACCOUNT).setSelected(
					data.getParameters().get(ACCOUNT_TYPE2).equals("19")));
			// emptyOption.addElement((Element) new Option("13").addElement("Inquiry Retail Account"));
			// emptyOption.addElement((Element) new Option("18").addElement(MUTUAL_FUNDS_ACCOUNT));
			emptyOption.addElement((Element) new Option("255").addElement(EXTERNAL_ACCOUNT).setSelected(
					data.getParameters().get(ACCOUNT_TYPE2).equals("255")));
			
		}
		else
		{

			emptyOption.addElement((Element) new Option("01").addElement(CURRENT_ACCOUNT));
			emptyOption.addElement((Element) new Option("03").addElement(SAVINGS_ACCOUNT));
			emptyOption.addElement((Element) new Option("04").addElement(LOAN_ACCOUNT));
			emptyOption.addElement((Element) new Option("05").addElement(TERM_DEPOSIT_ACCOUNT));
			emptyOption.addElement((Element) new Option("06").addElement(CREDIT_CARD_ACCOUNT));
			emptyOption.addElement((Element) new Option("19").addElement(INQUIRY_RETAIL_LEDGER_PL_ACCOUNT));
			// emptyOption.addElement((Element) new Option("13").addElement("Inquiry Retail Account"));
			//emptyOption.addElement((Element) new Option("18").addElement(MUTUAL_FUNDS_ACCOUNT));
			emptyOption.addElement((Element) new Option("255").addElement(EXTERNAL_ACCOUNT));
		}
		FilteringSelect field = new FilteringSelect(name1);
		field.addElement((Element) emptyOption);

		// TextBox field = new TextBox("account");
		field.addAttribute("size", 15);
		field.addAttribute("maxlength", 34);
		field.setStyle("width: " + 15 + "em");
		// if (data.getParameters().get(ACCOUNT_TYPE2) != null)
		// {
		// int testval = emptyOption.getTagPosition();
		// String val = emptyOption.getValue();
		// String test = emptyOption.getTagText();
		// // setSelected(data.getParameters().get(ACCOUNT_TYPE2));
		// field.selectOption(testval);// setValue(data.getParameters().get("account_type"));
		// emptyOption.setSelected(true);
		// emptyOption.setValue(data.getParameters().get("account_type2"));
		// }
		//

		searchParameter.addElement(field);

		columnWrapperOne.addElement(searchParameter);
		// columnWrapperOne.addElement(field);

		// Customization End

		fieldDiv.addElement(columnWrapperOne);

		Div columnWrapperTwo = new Div();
		columnWrapperOne.setClass("search-column-wrapper");

		// Search Criteria for User Account
		name1 = "account_no";
		searchParameter = new FormFieldRow(name1, Localization.getGTPString(
				language,
					"ACCOUNT_NUMBER_LABEL"));
		TextBox field21 = new TextBox(name1);

		field21.addAttribute("size", 15);
		field21.addAttribute("maxlength", 19);
		field21.setStyle("width: " + 15 + "em");
		if (data.getParameters().get("account_no") != null)
		{
			field21.setValue(data.getParameters().get("account_no"));
		}
		else if (data.getParameters().get("featureid") != null)
		{
			AccountSet accountSet = new AccountSet();
			try
			{
				accountSet.retrieveAccountSetFromAccountId(
						data.getParameters().get("featureid"),
							Integer.toString(user.getCompanyId()));
				field21.setValue(accountSet.getAccount().getAccount_no().getStringValue());
			}
			catch (GTPException e)
			{
				new GTPException(null,
						"AccountSummarySearchPortlet : Error  while retrieving account) ", e);
			}
		}

		if (((data.getParameters().get("account_no") == null) || ("").equals(data.getParameters().get(
				"account_no")))
				&& (data.getParameters().get("account_id") != null)
					&& !("").equals(data.getParameters().get("account_id")))
		{
			UserAccountSet accountSet = new UserAccountSet(user);
			Account acc = new Account();
			accountSet = user.getAccounts();
			acc = accountSet.getAccounts().get(Integer.parseInt(data.getParameters().get("account_id")));
			field21.setValue(acc.getAccount_no().getStringValue());
		}

		IMG aAccount = new IMG(ImageResourceProvider.getImage("SEARCH")).setBorder(0);
		aAccount.setTitle(Localization.getGTPString(language, "ACTION_USER_ACCOUNT"));
		aAccount.setAlt(Localization.getGTPString(language, "ACTION_USER_ACCOUNT"));

		searchParameter.addElement(field21);

		String accID = "account_id";
		TextBox accId = new TextBox(accID);
		accId.addAttribute("type", "hidden");
		accId.addAttribute("id", accID);
		if (data.getParameters().get("account_id") != null)
		{
			accId.setValue(data.getParameters().get("account_id"));
		}
		searchParameter.addElement(accId);

		// FK For External Account Search

		String ownerTYPE = "owner_type2";
		TextBox ownerType = new TextBox(ownerTYPE);
		ownerType.addAttribute("type", "hidden");
		ownerType.addAttribute("id", ownerTYPE);
		searchParameter.addElement(ownerType);

		A anchorAccount = new A().setHref(
				"javascript:misys.checkEntityForAccount('"
						+ name1
							+ "', '"
							+ accID
							+ "','"
							+ StringEscapeUtils.escapeJavaScript(Localization.getGTPString(
									language,
										"TABLE_SUMMARY_ACCOUNTS_LIST"))
							+ "','"
							+ StringEscapeUtils.escapeJavaScript(UserAccountSet.ViewSTMT)
							+ "')").addElement(aAccount);
		searchParameter.addElement(anchorAccount);

		columnWrapperTwo.addElement(searchParameter);

		// For Account Currency to view field
		name1 = "account_ccy";
		searchParameter = new FormFieldRow(name1,
				Localization.getGTPString(language, "ACCT_CUR_TO_VIEW"));
		TextBox field3 = new TextBox(name1);
		field3.addAttribute("size", 3);
		field3.addAttribute("maxlength", 3);
		field3.addAttribute("required", true);
		field3.setStyle("width: " + 3 + "em");
		field3.addAttribute("dojoType", "dijit.form.ValidationTextBox");
		field3.addAttribute("uppercase", "true");
		if (data.getParameters().get("account_ccy") != null)
		{
			field3.setValue(data.getParameters().get("account_ccy"));
		}
		else
		{
			field3.setValue(user.getCur_code());
			data.getParameters().add("account_ccy", user.getCur_code());
		}
		IMG aCurrency = new IMG(ImageResourceProvider.getImage("SEARCH")).setBorder(0);
		aCurrency.setTitle(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));
		aCurrency.setAlt(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));

		searchParameter.addElement(field3);
		A anchorCurrency = new A().setHref(
				"javascript:misys.showSearchDialog('currency',&quot;['"
						+ name1
							+ "']&quot;, '', '', '', 'width:400px;height:400px', '"
							+ Localization.getGTPString(language, "TABLE_SUMMARY_CURRENCIES_LIST")
							+ "');").addElement(aCurrency);
		searchParameter.addElement(anchorCurrency);

		TextBox export = new TextBox("export_list");
		export.setClass("hide");
		searchParameter.addElement(export);

		TextBox filename = new TextBox("filename");
		filename.addAttribute("type", "hidden");
		searchParameter.addElement(filename);

		// A parameter to indicate the export result is stored in the memory
		TextBox inMemoryExport = new TextBox("in_memory_export");
		inMemoryExport.addAttribute("type", "hidden");
		inMemoryExport.addAttribute("id", "in_memory_export");
		inMemoryExport.setValue("true");
		searchParameter.addElement(inMemoryExport);

		columnWrapperTwo.addElement(searchParameter);

		// Kazim start
		name1 = "account_ccy2";
		searchParameter = new FormFieldRow(name1, Localization.getGTPString(language, "ACCT_CUR"));
		TextBox field4 = new TextBox(name1);
		field4.addAttribute("size", 3);
		field4.addAttribute("maxlength", 3);
		field4.setStyle("width: " + 3 + "em");
		field4.addAttribute("dojoType", "dijit.form.ValidationTextBox");
		field4.addAttribute("uppercase", "true");
		if (data.getParameters().get("account_ccy2") != null)
		{
			field4.setValue(data.getParameters().get("account_ccy2"));
		}
		else
		{
			field4.setValue(user.getCur_code());
			data.getParameters().add("account_ccy2", user.getCur_code());
		}
		IMG bCurrency = new IMG(ImageResourceProvider.getImage("SEARCH")).setBorder(0);
		bCurrency.setTitle(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));
		bCurrency.setAlt(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));

		searchParameter.addElement(field4);
		A banchorCurrency = new A().setHref(
				"javascript:misys.showSearchDialog('currency',&quot;['"
						+ name1
							+ "']&quot;, '', '', '', 'width:400px;height:400px', '"
							+ Localization.getGTPString(language, "TABLE_SUMMARY_CURRENCIES_LIST")
							+ "');").addElement(bCurrency);

		TextBox bexporet = new TextBox("bexporet_list");
		bexporet.setClass("hide");
		searchParameter.addElement(bexporet);

		TextBox bfilename = new TextBox("bfilename");
		bfilename.addAttribute("type", "hidden");
		searchParameter.addElement(bfilename);

		searchParameter.addElement(banchorCurrency);

		columnWrapperTwo.addElement(searchParameter);
		// Kazim End

		// A parameter to indicate the export result is stored in the memory
		TextBox inMemoryExport1 = new TextBox("in_memory_export1");
		inMemoryExport1.addAttribute("type", "hidden");
		inMemoryExport1.addAttribute("id", "in_memory_export1");
		inMemoryExport1.setValue("true");
		searchParameter.addElement(inMemoryExport1);

		columnWrapperTwo.addElement(searchParameter);

		fieldDiv.addElement(columnWrapperTwo);

		// end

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
		actions.setStyle("text-align:right;");
		Label emptylabel = new Label();
		emptylabel.addAttribute("style", "width:250px;");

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
