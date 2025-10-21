package com.misys.portal.common.actions;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.BR;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Label;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.P;
import org.apache.ecs.html.Span;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.CodeData;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.ListComparator;
import com.misys.portal.common.tools.ListElement;
import com.misys.portal.common.tools.ListElementSet;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.StaticDataUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoButton;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.common.widgets.dijit.form.ValidationTextBox;
import com.misys.portal.common.widgets.dojox.grid.DataGrid;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.common.widgets.dojox.grid.EnhancedDataGrid;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.viewer.ViewerDialogDojo;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.common.Phrase;
import com.misys.portal.systemfeatures.common.StaticBank;
import com.misys.portal.systemfeatures.common.StaticBeneficiary;

/**
 * Retrieves the HTML for a static data popup ie. a popup from which the user chooses an entity, bank,
 * phrase, etc. We have to pass via an Ajax action, rather than loading the URL conventionally, otherwise
 * the returned HTML will be contained within an <html><head>...</head><body> ... </body></html>. This
 * causes CSS issues and, potentionally, layout and stability problems in some browsers.
 *
 */
public class CIBGetStaticDataPopup extends GetStaticDataPopup
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBGetStaticDataPopup.class);

	private static final String ABBV_NAME_FIELD = "abbv_name";

	private static final String NAME_FIELD = "name";

	protected static final String ACCOUNT_FIELD = "act_no";

	private static final String CURRENCY_FIELD = "currency";

	public static final String LIST_HELP_SDATA = "LIST_HELP_SDATA";

	public static final String FORMPLUS = "FORMPLUS";

	private static final String FIELDS_PARAMETER = "fields";

	private static final String SWIFT_BANK = "swift_bank";

	/**
	 * Returns the HTML fragment based on the type of popup
	 */
	public void doPerform(final RunData data) throws Exception
	{
		StaticDataUtils.validate(data);
		String option = data.getParameters().getString("option");
		String popupType = data.getParameters().getString("popupType");
		String html = "";
		
		if(("beneficiary_accounts".equals(option) && "LIST_DATA".equals(popupType))) {
			html = listOfBeneficiaryAccounts(data);
			data.getTemplateInfo()
			.setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE, html.getBytes("UTF-8"));
		}
		else if ("mt103bank".equals(option) && "LIST_DATA".equals(popupType))
		{
			html = listOfBanksMT103(data);
			data.getTemplateInfo()
			.setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE, html.getBytes("UTF-8"));
		}
		/*
		 * Add Column ISO Code in External Account POPUP
		 * listOfExternalAccounts
		 */
		else if ("exteranlaccount".equals(option) && "LIST_DATA".equals(popupType))
		{
			html = listOfExternalAccounts(data);
			data.getTemplateInfo()
			.setTemp(TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE, html.getBytes("UTF-8"));
		}
		//End 
		else {
			super.doPerform(data);
		}		
	}

	/**
	 * List of Banks For MT103
	 *
	 * @param data
	 * @return ElementContainer
	 */
	private String listOfBanksMT103(RunData data)
	{
		LOG.info("Inside listofBanksMT03 method -- Start");
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ParameterParser params = data.getParameters();

		// Container for Both Grids
		Div bankTypeContainer = new Div();
		bankTypeContainer.setID("bankTypeContainer");
		// The main element which will be returned to the caller
		Div root = new Div();

		// Set a unique ID on the root DIV, so that the Dojo parser can create
		// the widgets
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE).replace("mt103bank", "bank");
		String rootID = SecurityUtils.encodeJavaScript(option) + "data";
		String gridID = rootID + "_grid";
		root.setID(rootID);
		String dimensions = params.getString(TechnicalResourceProvider.DIMENSIONS);
		if (dimensions != null)
		{
			root.setStyle(dimensions + "overflow:auto;position:relative");
		}
		// Banks Switching
		if ("true".equals(params.getString("swiftcode")))
		{
			Div switchGrid = new Div();
			switchGrid.setClass("switchGridDiv");

			Div fieldDivUserBank = new Div();
			fieldDivUserBank.setClass("inlineComponent");
			fieldDivUserBank.setID("fieldDivUserBank");
			Label labelUserBank = new Label();
			labelUserBank.setClass("inlineComponent");
			labelUserBank.addElement(Localization.getString(language, "USER_BANKS"));
			fieldDivUserBank.addElement(labelUserBank);

			Div fieldDivSwiftBank = new Div();
			fieldDivSwiftBank.setClass("inlineComponent");
			fieldDivSwiftBank.setID("fieldDivSwiftBank");
			Label labelSwiftBank = new Label();
			labelSwiftBank.setClass("inlineComponent");
			labelSwiftBank.addElement(Localization.getString(language, "SWIFT_BANKS"));
			fieldDivSwiftBank.addElement(labelSwiftBank);

			Div bank = new Div();
			bank.addAttribute("dojoType", "dijit.form.RadioButton");
			bank.addAttribute("name", "bank_switch");
			bank.addAttribute("onClick", "misys.toggleBankGrids();");
			bank.setID("bankRadioId");
			bank.addAttribute("checked", "true");
			fieldDivUserBank.addElement(bank);

			Div swiftBank = new Div();
			swiftBank.addAttribute("dojoType", "dijit.form.RadioButton");
			swiftBank.addAttribute("name", "bank_switch");
			swiftBank.setID("swiftBankRadioId");
			swiftBank.addAttribute("onClick", "misys.toggleBankGrids();");
			fieldDivSwiftBank.addElement(swiftBank);
			switchGrid.addElement(fieldDivUserBank);
			switchGrid.addElement(fieldDivSwiftBank);
			bankTypeContainer.addElement(switchGrid);
			bankTypeContainer.addElement(listOfBanksForSwift(data));
		}

		if ("false".equals(params.getString("bankcode")))
		{
			bankTypeContainer.addElement(listOfBanksForSwift(data));
		}
		else
		{
			// Setup search boxes & submit button
			Div searchInputs = new Div();
			searchInputs.setClass("popupSearchInputs");
			if (JetspeedResources.getBoolean(ListDef.SHOW_HINT, true))
			{
				P searchHelp = new P();
				searchHelp.setClass("searchhelp");
				searchHelp.addElement(Localization.getString(language, LIST_HELP_SDATA));
				searchInputs.addElement(searchHelp);
			}
			FormFieldRow abbvNameInputRow = new FormFieldRow(ABBV_NAME_FIELD,
					Localization.getString(language, "XSL_JURISDICTION_ABBV_NAME"));
			abbvNameInputRow.addElement(new TextBox(ABBV_NAME_FIELD));
			FormFieldRow nameInputRow = new FormFieldRow(NAME_FIELD,
					Localization.getString(language, "XSL_JURISDICTION_NAME"));
			nameInputRow.addElement(new TextBox(NAME_FIELD));
			DojoButton submitButton = new DojoButton(
					Localization.getString(language, "ACTION_USER_SEARCH"));
			submitButton.addAttribute(
					"onclick",
						"misys.grid.filter(dijit.byId('"
								+ gridID
									+ "'), ['ABBVNAME', 'NAME'], ['abbv_name', 'name']);");
			// row with an empty label, for the submit button
			FormFieldRow submitButtonRow = new FormFieldRow();
			submitButtonRow.addElement(submitButton);

			searchInputs.addElement(abbvNameInputRow);
			searchInputs.addElement(nameInputRow);
			searchInputs.addElement(submitButtonRow);
			searchInputs.addElement(new BR());
			root.addElement(searchInputs);

			// 1. Setup Grid table
			DataGridHeader[] headers = new DataGridHeader[7];
			headers[0] = new DataGridHeader("ABBVNAMELINK", "15%",
					Localization.getGTPString(language, "ABBVNAME"), "misys.grid.formatHTML");
			headers[1] = new DataGridHeader("ENTITY", "15%",
					Localization.getGTPString(language, "ENTITY"), "misys.grid.formatHTML");
			headers[2] = new DataGridHeader("NAME", "15%", Localization.getGTPString(language, "NAME"));
			headers[3] = new DataGridHeader("ADDRESSLINE1", "15%",
					Localization.getGTPString(language, "ADDRESSLINE1"));
			headers[4] = new DataGridHeader("ADDRESSLINE2", "15%",
					Localization.getGTPString(language, "ADDRESSLINE2"));
			headers[5] = new DataGridHeader("DOMICILE", "10%",
					Localization.getGTPString(language, "DOMICILE"));
			headers[6] = new DataGridHeader("BICCODE", "15%",
					Localization.getGTPString(language, "BICCODE"));

			// 3. Prepare custom attributes
			Map customAttributes = new HashMap();
			customAttributes
					.put("caption", Localization.getString(language, "TABLE_SUMMARY_BANKS_LIST"));
			customAttributes
					.put("loadingMessage", Localization.getString(language, "TABLE_LOADING_BANK_DATA"));
			customAttributes
					.put("noDataMessage", Localization.getString(language, "TABLE_NO_BANK_DATA"));
			customAttributes.put("rowsPerPage", "5");
			customAttributes.put(
					"plugins",
						"{ paginationEnhanced: {description: true,sizeSwitch: false,"
								+ "pageStepper: true,gotoButton: true,maxPageStep: 7,position: ' top '}}");
			customAttributes.put("escapeHTMLInData", "false");

			// 4. Create the grid. No store defined for popups, at this point
			EnhancedDataGrid grid = new EnhancedDataGrid(gridID, headers, customAttributes);
			root.addElement(grid);

			// Add bank button
			if (GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
						PermissionsResourceProvider.POPUP_BANK_ADD,
						((GTPUser) data.getUser()).getEntities()))
			{
				String FIELDS = params.getString(FIELDS_PARAMETER);
				StringBuffer addData = new StringBuffer();
				addData.append("misys.populateStaticDataDialog('bank', 'ADD_FEATURES',")
						.append("&quot;")
						.append(FIELDS)
						.append("&quot;, '")
						.append(data.getScreen())
						.append("'");
				if (data.getParameters().containsKey(TechnicalResourceProvider.PRODUCT_CODE))
				{
					addData.append(",'")
							.append(
									data.getParameters()
											.getString(TechnicalResourceProvider.PRODUCT_CODE))
							.append("'");
				}
				addData.append(");");

				Div container = new Div();
				container.setClass("menu clear");
				DojoButton addBankButton = new DojoButton(
						Localization.getString(language, "TABLE_ADD_NEW_BANK"));
				addBankButton.addAttribute("onclick", addData.toString());
				container.addElement(addBankButton);
				root.addElement(container);
			}
			bankTypeContainer.addElement(root);
		}

		LOG.info("Inside listofBanksMT03 method -- End");

		return bankTypeContainer.toString();
	}
	/**
	 * List of Banks
	 *
	 * @param data
	 * @return ElementContainer
	 */
	private Div listOfBanksForSwift(RunData data)
	{
		LOG.info("Inside listOfBanksForSwift method -- Start");

		// The main element which will be returned to the caller
		Div root = new Div();
		ParameterParser params = data.getParameters();
		// Set a unique ID on the root DIV, so that the Dojo parser can create the widgets
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE);
		String rootID = SecurityUtils.encodeJavaScript(option.replace("mt103bank", "bank")) + "_swift_data";
		root.setID(rootID);
		String dimensions = params.getString(TechnicalResourceProvider.DIMENSIONS);
		if ("false".equals(params.getString("bankcode")))
		{
			root.setStyle("overflow:auto;position:relative;");
		}
		else if (dimensions != null)
		{
			root.setStyle(dimensions + "overflow:auto;position:relative;display:none;");
		}
		String folder = "";
		if (option.equals("mt103bank"))
		{
			// ListDef xml for SWIFT Banks without country
			folder = URLAliasesResourceProvider.LISTDEF_LIST_OF_SWIFT_BANKS_MT103_DIALOG;
		}
		else if ("false".equals(params.getString("showCountry")))
		{
			// ListDef xml for SWIFT Banks without country
			folder = URLAliasesResourceProvider.LISTDEF_LIST_OF_SWIFT_BANKS_NO_COUNTRY_DIALOG;
		}
		else
		{
			// ListDef xml for SWIFT Banks
			folder = URLAliasesResourceProvider.LISTDEF_LIST_OF_SWIFT_BANKS_DIALOG;
		}
		// ListDef Obj
		ListDef list = new ListDef(new ClassPathInputSource(folder));
		// Viewer for rendering the dialog content
		list.setViewerType(ViewerDialogDojo.TYPE);
		// set the type of dialog
		list.setDialogType(SWIFT_BANK);
		// Execute the ListDef to parse and build content
		ElementContainer result = (ElementContainer) list.execute(data);
		root.addElement(result.toString());
		
		LOG.info("Inside listOfBanksForSwift method -- End");

		return root;
	}

	/**
	 * Returns list of Beneficiary master Accounts Header for a given entity and product type
	 *
	 * @param data
	 * @return
	 */
	private String listOfBeneficiaryAccounts(RunData data)
	{
		LOG.info("Inside listOfBeneficiaryAccounts method -- Start");

		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ParameterParser params = data.getParameters();
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE);
		// The main element which will be returned to the caller
		Div root = new Div();
		// Set a unique ID on the root DIV, so that the Dojo parser can create the widgets
		String rootID = option + "data";
		String gridID = rootID + "_grid";
		root.setID(rootID);
		String dimensions = params.getString(TechnicalResourceProvider.DIMENSIONS);
		if (dimensions != null)
		{
			root.setStyle(dimensions + "overflow:auto;position:relative");
		}
		// Setup search boxes & submit button
		Div searchInputs = new Div();
		searchInputs.setClass("popupSearchInputs");
		if (JetspeedResources.getBoolean(ListDef.SHOW_HINT, true))
		{
			P searchHelp = new P();
			searchHelp.setClass("searchhelp");
			searchHelp.addElement(Localization.getString(language, LIST_HELP_SDATA));
			searchInputs.addElement(searchHelp);
		}
		FormFieldRow abbvNameInputRow = new FormFieldRow(ABBV_NAME_FIELD,
				Localization.getString(language, "XSL_BENEFICIARY_LOOKUP_NAME"));
		abbvNameInputRow.addElement(new TextBox(ABBV_NAME_FIELD));
		FormFieldRow nameInputRow = new FormFieldRow(NAME_FIELD,
				Localization.getString(language, "XSL_BENEFICIARY_LOOKUP_ACCOUNT"));
		nameInputRow.addElement(new TextBox(NAME_FIELD));
		FormFieldRow DescriptionInputRow = new FormFieldRow("description",
				Localization.getString(language, "XSL_BENEFICIARY_DESCRIPTION"));
		DescriptionInputRow.addElement(new TextBox("description"));

		FormFieldRow accountCurrencyInputRow = new FormFieldRow(CURRENCY_FIELD,
				Localization.getString(language, "XSL_BENEFICIARY_ACCOUNT_LOOKUP_CURRENCY"));
		TextBox currencyTextBox = new TextBox(CURRENCY_FIELD);
		currencyTextBox.setClass("xx-small");
		currencyTextBox.addAttribute("maxLength", "3");
		IMG serachImg = new IMG();
		String title = Localization.getString(language, "OpenListOfCurrencies");
		serachImg.addAttribute("src", ImageResourceProvider.getImage("SEARCH"));
		serachImg.setOnClick(
				"misys.showCurrencyCodeDialog('currency', \"['currency']\", '', '', '','', 'width:400px;height:375px', '"
						+ title
							+ "', true);return false;");
		accountCurrencyInputRow.addElement(currencyTextBox);
		accountCurrencyInputRow.addElement(serachImg);
		DojoButton submitButton = new DojoButton(Localization.getString(language, "ACTION_USER_SEARCH"));
		submitButton.addAttribute(
				"onclick",
					"misys.grid.filter(dijit.byId('"
							+ gridID
								+ "'), ['BENEFICIARY_NAME', 'HEADER_BENEFICIARY_ACCOUNT', 'HEADER_BENEFICIARY_DESCRIPTION','HEADER_BENEFICIARY_ACCOUNT_CURRENCY'], ['abbv_name', 'name', 'description' ,'currency']);");
		// row with an empty label, for the submit button
		FormFieldRow submitButtonRow = new FormFieldRow();
		submitButtonRow.addElement(submitButton);
		searchInputs.addElement(abbvNameInputRow);
		searchInputs.addElement(nameInputRow);
		searchInputs.addElement(DescriptionInputRow);
		searchInputs.addElement(accountCurrencyInputRow);
		searchInputs.addElement(submitButtonRow);
		searchInputs.addElement(new BR());
		root.addElement(searchInputs);
		// 1. Setup Grid table
		DataGridHeader[] headers = new DataGridHeader[6];

		headers[0] = new DataGridHeader("ABBVNAMELINK", "15%",
				Localization.getGTPString(language, "HEADER_BENEFICIARY_NAME"), "misys.grid.formatHTML");
		headers[1] = new DataGridHeader("HEADER_BENEFICIARY_ACCOUNT", "15%",
				Localization.getGTPString(language, "HEADER_BENEFICIARY_ACCOUNT"));
		DataGridHeader currencyHeader = new DataGridHeader("HEADER_BENEFICIARY_ACCOUNT_CURRENCY", "5%",
				Localization.getGTPString(language, "HEADER_BENEFICIARY_ACCOUNT_CURRENCY"));
		currencyHeader.addAttribute("classes", "align-center");
		headers[2] = currencyHeader;
		headers[3] = new DataGridHeader("HEADER_BENEFICIARY_ADDRESS", "25%",
				Localization.getGTPString(language, "HEADER_BENEFICIARY_ADDRESS"),
				"misys.grid.formatHTML");
		headers[4] = new DataGridHeader("HEADER_BENEFICIARY_DESCRIPTION", "25%",
				Localization.getGTPString(language, "HEADER_BENEFICIARY_DESCRIPTION"),
				"misys.grid.formatHTML");
		DataGridHeader pabHeader = new DataGridHeader("HEADER_BENEFICIARY_PRE_APPROVED", "15%",
				Localization.getGTPString(language, "HEADER_BENEFICIARY_PRE_APPROVED"));
		pabHeader.addAttribute("classes", "align-center");
		headers[5] = pabHeader;

		// 3. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes
				.put("caption", Localization.getString(language, "TABLE_SUMMARY_COUNTERPARTIES_LIST"));
		customAttributes.put(
				"loadingMessage",
					Localization.getString(language, "TABLE_LOADING_BENEFICIARY_MASTER_DATA"));
		customAttributes.put(
				"noDataMessage",
					Localization.getString(language, "TABLE_NO_BENEFICIARY_MASTER_DATA"));
		customAttributes.put("autoHeight", "5");
		customAttributes.put("escapeHTMLInData", "false");
		// 4. Create the grid. No store defined for popups, at this point
		DataGrid grid = new DataGrid(gridID, headers, customAttributes);
		root.addElement(grid);
		// Add counterparties button
		ElementContainer container = new ElementContainer();
		container.addElement(root);
		LOG.info("Inside listOfBeneficiaryAccounts method -- End");

		return container.toString();
	}



	/*
	 * Change By QAMAR(INFOTECH)
	 * Add Column ISO Code in External Account POPUP
	 * listOfExternalAccounts
	 */
	private String listOfExternalAccounts(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ParameterParser params = data.getParameters();

		// The main element which will be returned to the caller
		Div root = new Div();

		// Set a unique ID on the root DIV, so that the Dojo parser can create
		// the widgets
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE);
		String rootID = option + "data";
		String gridID = rootID + "_grid";
		root.setID(rootID);
		String dimensions = params.getString(TechnicalResourceProvider.DIMENSIONS);
		if (dimensions != null)
		{
			root.setStyle(dimensions + "overflow:auto;position:relative;");
		}

		// Setup search boxes & submit button
		Div searchInputs = new Div();
		searchInputs.setClass("popupSearchInputs");
		if (JetspeedResources.getBoolean(ListDef.SHOW_HINT, true))
		{
			P searchHelp = new P();
			searchHelp.setClass("searchhelp");
			searchHelp.addElement(Localization.getString(language, LIST_HELP_SDATA));
			searchInputs.addElement(searchHelp);
		}
		FormFieldRow accountNoInputRow = new FormFieldRow("accountNo", Localization.getString(
				language,
					"ACCOUNTNO"));
		accountNoInputRow.addElement(new TextBox("accountNo"));

		FormFieldRow currencyInputRow = new FormFieldRow("curCode", Localization.getString(
				language,
					"CURCODE"));
		TextBox currencyTextBox = new TextBox("curCode");
		currencyTextBox.setClass("xx-small");
		currencyTextBox.addAttribute("maxLength", "3");

		IMG serachImg = new IMG();
		serachImg.addAttribute("src", ImageResourceProvider.getImage("SEARCH"));
		serachImg.setOnClick("misys.showCurrencyCodeDialog('currency', \"['curCode']\", '', '', '','', 'width:400px;height:375px', '', true);return false;");

		currencyInputRow.addElement(currencyTextBox);
		currencyInputRow.addElement(serachImg);

		FormFieldRow descriptionInputRow = new FormFieldRow("description", Localization.getString(
				language,
					"DESCRIPTION"));
		descriptionInputRow.addElement(new TextBox("descriptionDialog"));


		FormFieldRow BankNameInputRow = new FormFieldRow("bankName", Localization.getString(
				language,
					"XSL_BANK_NAME"));
		BankNameInputRow.addElement(new TextBox("bankName"));

		FormFieldRow bankCodeInputRow = new FormFieldRow("bankCode", Localization.getString(
				language,
					"XSL_BANK_CODE"));
		bankCodeInputRow.addElement(new TextBox("bankCode"));

		DojoButton submitButton = new DojoButton(Localization.getString(language, "ACTION_USER_SEARCH"));
		submitButton.addAttribute(
				"onclick",
					"misys.grid.filter(dijit.byId('"
							+ gridID
								+ "'), ['ACCOUNTNOTEMP', 'CURCODE', 'DESCRIPTION', 'BANKNAME','ISOCODE'], ['accountNo', 'curCode', 'descriptionDialog', 'bankName','bankCode']);");
		// row with an empty label, for the submit button
		FormFieldRow submitButtonRow = new FormFieldRow();
		submitButtonRow.addElement(submitButton);
		searchInputs.addElement(accountNoInputRow);
		searchInputs.addElement(currencyInputRow);
		searchInputs.addElement(descriptionInputRow);
		searchInputs.addElement(BankNameInputRow);
		searchInputs.addElement(bankCodeInputRow);
		searchInputs.addElement(submitButtonRow);
		searchInputs.addElement(new BR());
		root.addElement(searchInputs);

		// 1. Setup Grid table
		DataGridHeader[] headers = new DataGridHeader[6];
		headers[0] = new DataGridHeader("ACCOUNTNO", "15%", Localization.getGTPString(
				language,
					"ACCOUNTNO"), "misys.grid.formatHTML");

		DataGridHeader curHeader = new DataGridHeader("CURCODE", "10%", Localization.getGTPString(
				language,
					"CURCODE"), "misys.grid.formatHTML");
		curHeader.addAttribute("classes", "align-center");

		headers[1] = curHeader;
		headers[2] = new DataGridHeader("DESCRIPTION", "25%", Localization.getGTPString(
				language,
					"DESCRIPTION"), "misys.grid.formatSimpleHTML");

		DataGridHeader accTempHeader = new DataGridHeader("ACCOUNTNOTEMP", "10%",
				Localization.getGTPString(language, "ACCOUNTNO"), "misys.grid.formatHTML");

		accTempHeader.addAttribute("hidden", "true");
		headers[3] = accTempHeader;

		headers[4] = new DataGridHeader("BANKNAME", "25%", Localization.getGTPString(
				language,
					"XSL_BANK_NAME"), "misys.grid.formatSimpleHTML");

		headers[5] = new DataGridHeader("ISOCODE", "15%", Localization.getGTPString(
				language,
					"XSL_BANK_CODE"), "misys.grid.formatSimpleHTML");

		// 3. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes.put("caption", Localization.getString(language, "TABLE_SUMMARY_ACCOUNTS_LIST"));
		customAttributes.put(
				"loadingMessage",
					Localization.getString(language, "TABLE_LOADING_ACCOUNT_DATA"));
		customAttributes.put("noDataMessage", Localization.getString(language, "TABLE_NO_ACCOUNT_DATA"));
		customAttributes.put("autoHeight", "15");

		// 4. Create the grid. No store defined for popups, at this point
		DataGrid grid = new DataGrid(gridID, headers, customAttributes);
		root.addElement(grid);

		return root.toString();
	}

}
