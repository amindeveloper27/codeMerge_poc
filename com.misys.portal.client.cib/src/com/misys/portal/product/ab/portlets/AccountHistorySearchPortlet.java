package com.misys.portal.product.ab.portlets;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.Button;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Label;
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
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.Form;
import com.misys.portal.common.widgets.dijit.form.HiddenField;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.systemfeatures.account.AccountSet;

/**
 * This portlet is used to display a list of Statements
 */
public class AccountHistorySearchPortlet extends ActionPortlet
{
	
	private static final String ENTITY_INQUIRY_QUERY = "select b.abbv_name from "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
				+ " a JOIN gtp_entity b ON a.entity_id = b.entity_id where a.account_id = ? and a.user_id = ? and a.context_key = ? and a.context_value = ?";
		
	private static final String ACCOUNT_TYPE2 = "account_type2";
	
	public static final String RESPONSE_MIME_TYPE_HTML = "text/html";

	private static final Logger LOG = LoggerFactory.getLogger(AccountHistorySearchPortlet.class);
	
	
	private static final String Website_Historical = "Website_Historical";	
		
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
			rset.close();
		}
		catch (Exception e)
		{
			LOG.error("Unable to retrieve Entity from account : " + accountId, e);
		}
		finally
		{
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception e)
				{
					GTPException.log(TechnicalResourceProvider.CLOSING_RESOURCE_ERROR_MSG, e);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception e)
			{
				GTPException.log(TechnicalResourceProvider.CLOSING_RESOURCE_ERROR_MSG, e);
			}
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
		//Log.debug(this.getClass(), "entity parameter: " + data.getParameters().get("entity"));

		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer container = new ElementContainer();

		Div pane = new Div();
		pane.setClass("widgetContainer");
		pane.setID("searchCriteria");
		Script script = new Script();
		script.addElement("dojo.ready(function(){dojo.require('misys.client.binding.cash.get_history_account');});");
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
	
		columnWrapperOne.addElement(searchParameter);

		// Customization End

		fieldDiv.addElement(columnWrapperOne);

		//Div columnWrapperTwo = new Div();
		columnWrapperOne.setClass("search-column-wrapper");

		// Search Criteria for User Account
		name1 = "account_no";
		searchParameter = new FormFieldRow(name1, Localization.getGTPString(
				language,
					"ACCOUNT_NUMBER_LABEL"));
		TextBox field21 = new TextBox(name1);
		
		HiddenField hiddenfield = new HiddenField("WebSiteURL");
		
		hiddenfield.setValue(JetspeedResources.getString(Website_Historical));
		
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
		searchParameter.addElement(hiddenfield);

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

		columnWrapperOne.addElement(searchParameter);

		
		// A parameter to indicate the export result is stored in the memory
		TextBox inMemoryExport1 = new TextBox("in_memory_export1");
		inMemoryExport1.addAttribute("type", "hidden");
		inMemoryExport1.addAttribute("id", "in_memory_export1");
		inMemoryExport1.setValue("true");
		searchParameter.addElement(inMemoryExport1);

		columnWrapperOne.addElement(searchParameter);

		fieldDiv.addElement(columnWrapperOne);

		// end

		Div exportContainer = new Div();
		exportContainer.setClass("widgetContainer clear exportContainer");

		

		// For alignment of search button
		Div actions = new Div();
		actions.setStyle("float: left;");
		Label emptylabel = new Label();
		emptylabel.addAttribute("style", "width:250px;");

		Button searchButton = new Button();
		searchButton.addAttribute("dojoType", "dijit.form.Button");
		searchButton.addAttribute("type", "submit");
		searchButton.addAttribute("id", "submit");
		actions.addElement(emptylabel);
		searchButton.addElement(Localization.getGTPString(language, "ACTION_USER_SEARCH"));
		
		actions.addElement(searchButton);
		columnWrapperOne.addElement(actions);
		Div frame = new Div();
		frame.addAttribute("id", "WebSiteFrame");
		frame.setStyle("float: left;");
		frame.setStyle("width:650px;");
		frame.setStyle("height:600px;");
		fieldDiv.addElement(frame);

		return container;
	}

}
