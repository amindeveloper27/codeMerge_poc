package com.misys.portal.cib.product.ab.portlets;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.IMG;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.CustomerAccountSet;
import com.misys.portal.cash.product.ab.common.UserAccount;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.JSONUtils;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.DojoWidget;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.common.widgets.dojo.data.ItemFileReadStore;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.common.widgets.dojox.grid.EnhancedDataGrid;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.entity.common.UserEntity;
import com.misys.portal.product.ab.portlets.AccountDetailsPortlet;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.systemfeatures.account.AccountSet;
import com.misys.portal.systemfeatures.entity.EntityFile;
import com.misys.portal.systemfeatures.entity.UserEntityFile;
import com.misys.portal.util.db.SearchCriteria;

/**
 * This class file is used for List of Accounts (Internal) and the Account Details screen.
 *
 */
public class CIBAccountDetailsPortlet extends AccountDetailsPortlet
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBAccountDetailsPortlet.class);

	private static final String SELECT_CUSTOMER_USER_ENTITY_REQUEST = "CSTUSRENTITIESACTDISPLAY";

	private static final String SELECT_CUSTOMER_USER_ACCOUNT_REQUEST = "CSTUSRACCOUNTDISPLAY";

	private static String GET_CUSTOMER_DATA_URL = EngineContext.getContextPath()
			+ EngineContext.getServletPath()
				+ "/screen/AjaxScreen/action/MCCustomerSystemSearchAction";

	private static String SCREEN_NAME = "";

	private static final String ENTITY = "custentity";

	private static final String FEATURE_ID = "accountfeatureid";

	public static final String NEXT_SCREEN = "nextscreen";

	private static final String DRAFT_MODE = "draftMode";

	private static final String SEARCH = "SEARCH";
	
	public static final String ERROR_MSG_ACCOUNT_RETRIEVE = "ERROR_MSG_ACCOUNT_RETRIEVE";

	/**
	 * Constructing the grid headers
	 *
	 * @param language
	 * @return
	 */
	public static DataGridHeader[] getDataGridHeaders(final String language)
	{
		List headers = new ArrayList();
		headers.add(
				new DataGridHeader(DojoWidget.ACCOUNT_NUMBER, "30%",
						Localization.getGTPString(language, DojoWidget.ACCOUNT_NUMBER),
						"misys.grid.formatHTML"));
		headers.add(
				new DataGridHeader(DojoWidget.ACCOUNT_CCY, "10%",
						Localization.getGTPString(language, "XSL_COL_CURRENCY"),
						"misys.grid.formatSimpleHTML"));
		headers.add(
				new DataGridHeader(DojoWidget.ACCOUNT_DESCRIPTION, "20%",
						Localization.getGTPString(language, DojoWidget.ACCOUNT_DESCRIPTION),
						"misys.grid.formatSimpleHTML"));
		if(DefaultResourceProvider.NICKNAME_ENABLED){
			headers.add(new DataGridHeader(DojoWidget.NICK_NAME, "30%", Localization.getGTPString(
					language,
						DojoWidget.NICK_NAME), "misys.grid.formatHTML"));
		}
		return (DataGridHeader[]) headers.toArray(new DataGridHeader[0]);
	}

	public static DataGridHeader[] getDataGridHeadersForEntities(final String language)
	{
		List headers = new ArrayList();
		headers.add(
				new DataGridHeader(DojoWidget.ABBVNAME_COLUMN, "50%",
						Localization.getGTPString(language, "ENTITY")));
		headers.add(
				new DataGridHeader(DojoWidget.NAME_COLUMN, "70%",
						Localization.getGTPString(language, DojoWidget.NAME_COLUMN),
						"misys.grid.formatSimpleHTML"));
		return (DataGridHeader[]) headers.toArray(new DataGridHeader[0]);
	}
	/**
	 * lists the entity accounts to a json object - list of account (jason)
	 *
	 * @param data
	 * @return
	 */
	public JSONObject getAccountsJSONForDisplay(final RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String entityId = data.getParameters().getString("accountfeatureid", "");
		String companyAbbvName = user.getCompany_abbv_name();
		String companyId = new Integer(user.getCompanyId()).toString();
		String entityAbbvName = "";
		JSONObject companiesJson = new JSONObject();
		if (StringUtils.isNotEmpty(entityId))
		{
		try
		{
			EntityFile entityFile = new EntityFile();
			entityFile.retrieveEntityFileFromEntityId(entityId, companyId);
			Entity userEntity = entityFile.getEntity();
			entityAbbvName = userEntity.getAbbv_name().getStringValue();
			// Validating whether Entity belongs to company or not
			if (!GTPSecurityCheck.isEntityBelongsToCompany(entityAbbvName, companyId))
			{
				LOG.debug("Unable to list the account  because entity "
						+ entityAbbvName
							+ " does not belongs to company "
							+ companyAbbvName);
				return companiesJson;
			}
		
		}
		catch (Exception e)
		{
			return companiesJson;
		}
		}
		try
		{
			String searchAct = data.getParameters().getString("account_number");
			String searchCcy = data.getParameters().getString("ccy");
			String searchDesc = data.getParameters().getString("description");
			//String bankName = data.getParameters().getString("bank_abbv_name");
			GTPCompany company = GTPSecurity.getCompany(companyAbbvName);

			LOG.debug("Retrieving the Accounts list of the Entity "
					+ entityAbbvName);
			String active = company.getActvFlag();
			if (!"A".equals(active))
			{
				// invalid company
				return companiesJson;
			}
			// Set the sorting: ascending / descending property, and field
			RequestParametersSet paramsDetailSet = new RequestParametersSet()
					.add(
							new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
									"ENTITY_ACCOUNT_DETAILS_DISPLAY"))
					.add(new RequestParameter(ENTITY, TechnicalResourceProvider.NOT_NULL))
					.add(new RequestParameter(FEATURE_ID, TechnicalResourceProvider.NOT_NULL));
			boolean canDisplay = GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
						GTPRequestActionBinder.getPermissionFromParameters(SCREEN_NAME, paramsDetailSet),
						((GTPUser) data.getUser()).getEntities());

			companiesJson.put("label", DojoWidget.ACCOUNT_NUMBER);
			companiesJson.put("identifier", DojoWidget.ACCOUNT_NUMBER);
			JSONArray accountArray = new JSONArray();
			// check for number of entity exits
			List<Account> accountList = new ArrayList<Account>();

			accountList = retrieveAllBySearchCriteria(
					user,
						searchAct,
						searchCcy,
						searchDesc,
						companyAbbvName,
						entityId);
			LOG.debug( "Preparing the JSON of Account List for entity :"
					+ entityAbbvName);

			for (Account account : accountList)
			{
				String accountId = account.getAccount_id().getStringValue();
				String accountNo = account.getAccount_no().getStringValue();
				String currency = account.getCur_code().getStringValue();
				String description = account.getDescription().getStringValue();
				String nickName = account.getNickname().getStringValue();
				String AcNO;
				String AcTYpe;
				if (account.getAccount_type().toString().equals("06"))
					AcNO = StringUtils.substring(accountNo, 0, 4) + "XXXXXXXX" + StringUtils.substring(accountNo, 12, 16);
				else
					AcNO = accountNo;
					
				// 1.Action - Edit account nick name
				IMG aModify = new IMG(ImageResourceProvider.getImage(IMG_EDIT)).setBorder(0);
				aModify.setTitle(Localization.getGTPString(language, ACTION_USER_MODIFY));
				aModify.setClass("gridItemEdit");
				// 2.Action - Display account details
				IMG aDetails = new IMG(ImageResourceProvider.getImage(IMG_DETAILS)).setBorder(0);
				aDetails.setTitle(Localization.getGTPString(language, ACTION_USER_DISPLAY));
				// This condition is included so that to display account details if there are no entities
				// available for the customer user.
				if ((entityId == null) || entityId.equals(""))
				{
					entityId = companyId;
				}
				paramsDetailSet = (new RequestParametersSet())
						.add(
								new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
										"ENTITY_ACCOUNT_DETAILS_DISPLAY"))
						.add(new RequestParameter(ENTITY, SecurityUtils.encodeHTML(entityId)))
						.add(new RequestParameter(FEATURE_ID, SecurityUtils.encodeHTML(accountId)));
				A anchorDisplay = AnchorBuilder.newPOSTAnchor(accountNo, SCREEN_NAME, paramsDetailSet);
				StringBuilder actions = new StringBuilder();
				if (canDisplay)
				{
					actions.append(anchorDisplay);
				}
				new Hashtable();
				Map extraJSONProperties = new Hashtable();
				StringBuilder result = new StringBuilder();
				result.append("javascript:misys.post(")
						.append((AnchorBuilder.newPOSTArguments(SCREEN_NAME, paramsDetailSet)))
						.append(");");
				extraJSONProperties.put(DojoWidget.ACCOUNT_NUMBER, anchorDisplay);
				extraJSONProperties.put(DojoWidget.ACCOUNT_CCY, currency);
				extraJSONProperties.put(DojoWidget.ACCOUNT_DESCRIPTION, description);
				extraJSONProperties.put("NICKNAME", nickName);
				JSONObject tmpCompanyJSONObj = JSONUtils.toJSON(extraJSONProperties);
				accountArray.put(tmpCompanyJSONObj);
			}
			companiesJson.put("items", accountArray);
			LOG.debug("JSON Account List :" + accountArray);
		}
		catch (Exception e)
		{
			new GTPException(data, "Select Customer Account", e).toECS(language, LIST_ERROR_MSG);
		}
		return companiesJson;
	}

	/**
	 * lists the customers entities to a json object - list of entities
	 *
	 * @param data
	 * @return
	 */
	public JSONObject getCustomerAccountList(final RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String companyAbbvName = user.getCompany_abbv_name();
		String companyId = new Integer(user.getCompanyId()).toString();
		String entityAbbvName = "";
		JSONObject companiesJson = new JSONObject();
		try
		{
			data.getParameters().getString("account_number");
			data.getParameters().getString("ccy");
			data.getParameters().getString("description");
			GTPCompany company = GTPSecurity.getCompany(companyAbbvName);
			LOG.debug("Retrieving the Accounts list of the Entity " + entityAbbvName);
			String active = company.getActvFlag();
			if (!"A".equals(active))
			{
				// invalid company
				return companiesJson;
			}
			// Set the sorting: ascending / descending property, and field
			RequestParametersSet paramsDetailSet = new RequestParametersSet()
					.add(
							new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
									"ENTITY_ACCOUNT_DETAILS_DISPLAY"))
					.add(new RequestParameter(ENTITY, TechnicalResourceProvider.NOT_NULL))
					.add(new RequestParameter(FEATURE_ID, TechnicalResourceProvider.NOT_NULL));
			boolean canDisplay = GTPSecurityCheck.hasPermission(
					((GTPRunData) data).getUserAcl(),
						GTPRequestActionBinder.getPermissionFromParameters(SCREEN_NAME, paramsDetailSet),
						((GTPUser) data.getUser()).getEntities());
			companiesJson.put("label", DojoWidget.ACCOUNT_NUMBER);
			companiesJson.put("identifier", DojoWidget.ACCOUNT_NUMBER);
			JSONArray accountArray = new JSONArray();
			List<Account> accountList = null;
			// get accounts for the customer
			CustomerAccountSet customeraccountSet = new CustomerAccountSet();
			List<String> accountTypes = new ArrayList<String>();
			accountTypes.add(BusinessCodes.N081_CUSTOMER);
			boolean isBank = GTPSecurity.isBank(user);
			customeraccountSet.retrieveAccountsByCustomerId(
					String.valueOf(user.getCompanyId()),
						accountTypes,
						isBank);
			accountList = customeraccountSet.getAccountsList();
			LOG.debug("Preparing the JSON of Account List for entity :" + entityAbbvName);
			for (Account account : accountList)
			{
				String accountId = account.getAccount_id().getStringValue();
				String accountNo = account.getAccount_no().getStringValue();
				String currency = account.getCur_code().getStringValue();
				String description = account.getDescription().getStringValue();
				// 1.Action - Edit account nick name
				IMG aModify = new IMG(ImageResourceProvider.getImage(IMG_EDIT)).setBorder(0);
				aModify.setTitle(Localization.getGTPString(language, ACTION_USER_MODIFY));
				aModify.setClass("gridItemEdit");
				// 2.Action - Display account details
				IMG aDetails = new IMG(ImageResourceProvider.getImage(IMG_DETAILS)).setBorder(0);
				aDetails.setTitle(Localization.getGTPString(language, ACTION_USER_DISPLAY));
				paramsDetailSet = (new RequestParametersSet())
						.add(
								new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
										"ENTITY_ACCOUNT_DETAILS_DISPLAY"))
						.add(new RequestParameter(ENTITY, SecurityUtils.encodeHTML(companyId)))
						.add(new RequestParameter(FEATURE_ID, SecurityUtils.encodeHTML(accountId)));
				A anchorDisplay = AnchorBuilder.newPOSTAnchor(accountNo, SCREEN_NAME, paramsDetailSet);
				StringBuilder actions = new StringBuilder();
				if (canDisplay)
				{
					actions.append(anchorDisplay);
				}
				new Hashtable();
				Map extraJSONProperties = new Hashtable();
			    StringBuilder result = new StringBuilder();
				result.append("javascript:misys.post(")
						.append((AnchorBuilder.newPOSTArguments(SCREEN_NAME, paramsDetailSet)))
						.append(");");
				extraJSONProperties.put(DojoWidget.ACCOUNT_NUMBER, anchorDisplay);
				extraJSONProperties.put(DojoWidget.ACCOUNT_CCY, currency);
				extraJSONProperties.put(DojoWidget.ACCOUNT_DESCRIPTION, description);
				JSONObject tmpCompanyJSONObj = JSONUtils.toJSON(extraJSONProperties);
				accountArray.put(tmpCompanyJSONObj);
			}
			companiesJson.put("items", accountArray);
			LOG.debug("JSON Account List :" + accountArray);
		}
		catch (Exception e)
		{
			new GTPException(data, "Select Customer Account", e).toECS(language, LIST_ERROR_MSG);
		}
		return companiesJson;
	}

	/**
	 * lists the customers entities to a json object - list of entities
	 *
	 * @param data
	 * @return
	 */
	public JSONObject getEntityJSONForAcctDisplay(final RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String companyAbbvName = user.getCompany_abbv_name();
		JSONObject companiesJson = new JSONObject();
		try
		{
			LOG.debug("Retrieving the Entity list of the company " + companyAbbvName);
			data.getParameters().getString(TechnicalResourceProvider.ORDER_COLUMN);
			data.getParameters().getString(TechnicalResourceProvider.ORDER_TYPE);
			String searchEntityAbbv = data.getParameters().getString("abbv_name");
			String searchEntity = data.getParameters().getString("name");
			data.getParameters().setString(TechnicalResourceProvider.COMPANY, companyAbbvName);
			GTPCompany company = GTPSecurity.getCompany(companyAbbvName);
			String active = company.getActvFlag();
			if (!"A".equals(active))
			{
				// invalid company
				return companiesJson;
			}
			// get list of entities for the company
			List<UserEntity> entities = null;
			entities = UserEntityFile.retrieveFromUserWithEntityNameAbbvName(
					user.getIdAsString(),
						searchEntityAbbv,
						searchEntity);
			// Set the sorting: ascending / descending property, and field
			RequestParametersSet paramsModifySet = new RequestParametersSet()
					.add(
							new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
									SecurityUtils.encodeHTML(option)))
					.add(
							new RequestParameter(TechnicalResourceProvider.COMPANY,
									TechnicalResourceProvider.NOT_NULL))
					.add(new RequestParameter(ENTITY, TechnicalResourceProvider.NOT_NULL));
			Iterator itr = entities.iterator();
			companiesJson.put("identifier", DojoWidget.ID_COLUMN);
			companiesJson.put("label", DojoWidget.NAME_COLUMN);
			JSONArray entityArr = new JSONArray();
			LOG.debug("Preparing thhe JSON of Entities list of the company " + companyAbbvName);
			while (itr.hasNext())
			{
				UserEntity entity = (UserEntity) itr.next();
				String entityId = entity.getEntity_id().getStringValue();
				String abbvName = entity.getAbbv_name().getStringValue();
				String entityName = entity.getEntity_name();
				abbvName = abbvName != null ? abbvName : NBSP;
				paramsModifySet = (new RequestParametersSet())
						.add(
								new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
										SecurityUtils.encodeHTML(option)))
						.add(
								new RequestParameter(TechnicalResourceProvider.COMPANY,
										SecurityUtils.encodeHTML(companyAbbvName)))
						.add(new RequestParameter(FEATURE_ID, SecurityUtils.encodeHTML(entityId)));
				Map extraJSONProperties = new Hashtable();
				extraJSONProperties.put(
						DojoWidget.SCREEN_COLUMN,
							AnchorBuilder.getRelativeURL(SCREEN_NAME, paramsModifySet));
				extraJSONProperties.put(DojoWidget.ABBVNAME_COLUMN, SecurityUtils.encodeHTML(abbvName));
				extraJSONProperties.put(DojoWidget.NAME_COLUMN, SecurityUtils.encodeHTML(entityName));
				extraJSONProperties.put(DojoWidget.ID_COLUMN, SecurityUtils.encodeHTML(abbvName));
				JSONObject tmpCompanyJSONObj = JSONUtils.toJSON(extraJSONProperties);
				entityArr.put(tmpCompanyJSONObj);
			}
			companiesJson.put("items", entityArr);
			LOG.debug("JSON Entity List:" + entityArr);
		}
		catch (Exception e)
		{
			LOG.error("Select Customer Account", e);
		}
		return companiesJson;
	}

	/**
	 * Open the account details screen for the selected account and entity - account details
	 *
	 * @param data
	 * @return
	 */
	public ElementContainer openAccountDisplayForEntity(final RunData data)
	{
		SCREEN_NAME = data.getScreen();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String entityId = data.getParameters().getString(ENTITY, "");
		String accountId = data.getParameters().getString(FEATURE_ID);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String companyId = new Integer(user.getCompanyId()).toString();
		String entityAbbvName = "";
		StringBuilder xmlResult = new StringBuilder();
		Object[] args =
		{ Localization.getGTPString(language, "FEATURES_ACCOUNT_NAME"),
				Localization.getGTPString(language, "FEATURES_ACTION_DISPLAY") };
		if ((accountId == null) || (entityId == null))
		{
			return new ElementContainer(
					new ClearElement(Localization.getGTPString(language, "FEATURES_KO")));
		}
		try
		{
			List<UserEntity> userEntities = UserEntityFile
					.retrieveFromUserWithEntityName(user.getIdAsString());
			List<Account> accountList = null;
			// If the user is not assigned any entity
			if (userEntities.size() > 0)
			{
				EntityFile entityFile = new EntityFile();
				entityFile.retrieveEntityFileFromEntityId(entityId, companyId);
				Entity userEntity = entityFile.getEntity();
				entityAbbvName = userEntity.getAbbv_name().getStringValue();
				// Validating whether Entity belongs to company or not
				if (StringUtils.isEmpty(entityAbbvName)
						|| !GTPSecurityCheck.isEntityBelongsToCompany(entityAbbvName, companyId))
				{
					LOG.debug(
							"Unable to access the account because entity "
									+ entityAbbvName
										+ " does not belongs to company "
										+ user.getCompany_abbv_name());
					return new GTPException(data,
							"Unable to access the account because entity does not belongs to company"
									+ entityAbbvName
										+ ".").toECS(language, FEATURES_BELONG_KO, args);
				}
				if (!GTPSecurityCheck.doesAccountBelongsToEntity(
						new Integer(accountId),
							userEntity.getEntity_id().getValue(),
							user.getCompanyId()))
				{
					LOG.debug(
							"Unable to save the account name because account "
									+ accountId
										+ " does not belongs to Entity "
										+ entityAbbvName);
					return new GTPException(data,
							"Unable to access the account because account does not belongs to entity"
									+ entityAbbvName
										+ ".").toECS(language, FEATURES_BELONG_KO, args);
				}
				LOG.debug("constructing the entity account record xml");
				xmlResult.append("<entity_account_record>");
				xmlResult.append("<entity>");
				xmlResult.append("<entity_id>")
						.append(userEntity.getEntity_id().getStringValue())
						.append("</entity_id>");
				xmlResult.append("<company_id>")
						.append(userEntity.getCompany_id().getStringValue())
						.append("</company_id>");
				xmlResult.append("<company_abbv_name>")
						.append(userEntity.getCompany_abbv_name().getStringValue())
						.append("</company_abbv_name>");
				xmlResult.append("<abbv_name>")
						.append(userEntity.getAbbv_name().getStringValue())
						.append("</abbv_name>");
				xmlResult.append("<name>")
						.append(userEntity.getName().getStringValue())
						.append("</name>");
				xmlResult.append("</entity>");
				LOG.debug("constructing the entity information to the entity account record xml");
				UserAccountSet useraccountSet = new UserAccountSet(user);
				useraccountSet.retrieveFromDB();
				Map<Integer, Map<Integer, List<UserAccount>>> entityUserAccounts = useraccountSet
						.getUserAccounts();
				Map<Integer, List<UserAccount>> userAccountMap = entityUserAccounts
						.get(Integer.valueOf(entityId));
				accountList = new ArrayList<Account>();
				for (Integer account_id : userAccountMap.keySet())
				{
					Account account = useraccountSet.getAccounts().get(account_id);
					accountList.add(account);
				}
				for (Account account : accountList)
				{
					if ((account != null) && accountId.equals(account.getAccount_id().getStringValue()))
					{
						xmlResult.append(account.toXML(language));

					}
				}
				LOG.debug(
							"constructing the account information for entity account record xml");
				xmlResult.append("</entity_account_record>");
				LOG.debug("Entity account record xml:" + xmlResult);
			}
			else
			{
				if (!GTPSecurityCheck
						.doesAccountBelongsToCompany(new Integer(accountId), user.getCompanyId()))
				{
					LOG.debug(
							"Unable to fetch the account name because account "
									+ accountId
										+ " does not belongs to customer "
										+ entityAbbvName);
					return new GTPException(data,
							"Unable to access the account because account does not belongs to customer"
									+ entityAbbvName
										+ ".").toECS(language, FEATURES_BELONG_KO, args);
				}
				xmlResult.append("<entity_account_record>");
				UserAccountSet useraccountSet = new UserAccountSet(user);
				useraccountSet.retrieveFromDB();
				Map<Integer, Account> accountMap = useraccountSet.getAccounts();
				accountList = new ArrayList<Account>(accountMap.values());
				for (Account account : accountList)
				{
					if (accountId.equals(account.getAccount_id().getStringValue()))
					{
						xmlResult.append(account.toXML(language));
					}
				}
				xmlResult.append("</entity_account_record>");
			}
			// Update Audit
			Audit.updateContext(data, user);
		} 
		catch (GTPException e) {
			LOG.error("Unable to retrieve userAccounts from DB", e);
			String context = (xmlResult.length() == 0) ? "??" : xmlResult.toString();
			return new GTPException(data, "Unable to retrieve your account: " + context, e)
					.toECS(language, ERROR_MSG_ACCOUNT_RETRIEVE);
		}
		catch (Exception e)
		{
			String context = (xmlResult.length() == 0) ? "??" : xmlResult.toString();
			return new GTPException(data, "Modify Account NickName: " + context, e)
					.toECS(language, ERROR_MSG_GLOGAL_FORM);
		}
		// Apply the stylesheet
		try
		{
			Map dic = new HashMap();
			dic.put(RUNDATA, data);
			dic.put(NEXT_SCREEN, data.getScreen());
			dic.put(DRAFT_MODE, "EXISTING");
			dic.put(OPTION, option);
			dic.put(OPERATION, "LIST_FEATURES");
			dic.put(DRAFT_MODE, "EXISTING");
			dic.put(
					TechnicalResourceProvider.SECURITY_TOKEN,
						SecurityUtils.generateSecurityToken(
								user.getCompany_abbv_name() + user.getIdAsString(),
									data));
			// get the xml value and parse file
			String content = ((XSLTService) TurbineServices.getInstance()
					.getService(XSLTService.SERVICE_NAME)).transform(
							new StreamSource(new StringReader(xmlResult.toString())),
								PortalResources.getResource(
										URLAliasesResourceProvider.STYLESHEET_SY_ACCOUNT_DETAILS_DISPLAY_URL),
								dic);
			return new ElementContainer(new ClearElement(content));
		}
		catch (Exception e)
		{
			String context = (xmlResult.length() == 0) ? "??" : xmlResult.toString();
			return new GTPException(data, "Modify Account NickName: " + context, e)
					.toECS(language, ERROR_MSG_GLOGAL_FORM);
		}
	}

	/**
	 * lists all the customers entity attached to the logged in user
	 *
	 * @param data
	 * @return
	 */
	public ElementContainer selectEntityForAcctDetails(final RunData data)
	{
		SCREEN_NAME = data.getScreen();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = new ElementContainer();
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		try
		{
			List<UserEntity> userEntities = UserEntityFile
					.retrieveFromUserWithEntityName(user.getIdAsString());
			// If the user is not assigned any entity
			if (userEntities.size() == 0)
			{
				return selectListAccountForDisplayByCompanyID(data);
			}
		}
		catch (GTPException e1)
		{
			LOG.error(
					"Exception while listing all the customers entity attached to the logged in user",
						e1);
		}
		// 1. Prepare the search form rows
		FormFieldRow[] searchFormRows = new FormFieldRow[3];
		// Abbv name
		FormFieldRow abbvNameRow = new FormFieldRow("abbv_name",
				Localization.getGTPString(language, "ENTITY_LABEL"));
		TextBox abbvName = new TextBox("abbv_name");
		abbvName.addAttribute("size", "10");
		abbvName.addAttribute("maxlength", "15");
		abbvNameRow.addElement(abbvName);
		searchFormRows[0] = abbvNameRow;
		// Name
		FormFieldRow nameRow = new FormFieldRow("name",
				Localization.getGTPString(language, "NAME_LABEL"));
		TextBox name = new TextBox("name");
		name.addAttribute("size", "35");
		name.addAttribute("maxlength", "35");
		nameRow.addElement(name);
		searchFormRows[1] = nameRow;

		// Add the search form
		root.addElement(getSearchForm(searchFormRows, SELECT_CUSTOMER_USER_ENTITY_REQUEST, data, false));
		// 1. Prepare the data store
		DataStore store = new ItemFileReadStore("selectCustomerEntityStore",
				GET_CUSTOMER_DATA_URL
						+ "?ajaxoption="
							+ SELECT_CUSTOMER_USER_ENTITY_REQUEST
							+ "&option="
							+ option);
		// 2. Prepare the headers
		List headersToExclude = new ArrayList();
		headersToExclude.add(DojoWidget.ACTION_COLUMN);
		DataGridHeader[] headers = null;
		headers = getDataGridHeadersForEntities(language);
		// 3. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes.put("caption", Localization.getString(language, "TABLE_CAPTION_ENTITIES_LIST"));
		customAttributes
				.put("noDataMessage", Localization.getString(language, "TABLE_NO_ENTITIES_DATA"));
		customAttributes
				.put("loadingMessage", Localization.getString(language, "TABLE_LOADING_ENTITIES_DATA"));
		customAttributes.put("class", "grid linkableGrid");
		customAttributes.put("onRowClick", "misys.grid.redirect");
		customAttributes.put("canSort", "misys.grid.noSortOnThirdColumn");
		// 4. Create the grid for the given store
		EnhancedDataGrid grid = new EnhancedDataGrid("selectCustomerGrid", store, headers,
				customAttributes);
		root.addElement(grid);
		return root;
	}

	/**
	 * It lists the account on click of entity for showing - list of accounts
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @return org.apache.ecs.ElementContainer
	 */
	public ElementContainer selectListAccountForDisplay(final RunData data)
	{
		SCREEN_NAME = data.getScreen();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = new ElementContainer();
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		String entityId = data.getParameters().getString(FEATURE_ID, "");
		String companyId = new Integer(user.getCompanyId()).toString();
		String entityAbbvName = "";

		Object[] args =
		{ Localization.getGTPString(language, "FEATURES_ACCOUNT_NAME"),
				Localization.getGTPString(language, "FEATURES_ACTION_DISPLAY") };
		// Validating whether Entity belongs to company or not
		try
		{
			EntityFile entityFile = new EntityFile();
			entityFile.retrieveEntityFileFromEntityId(entityId, companyId);
			Entity entity = entityFile.getEntity();
			entityAbbvName = entity.getAbbv_name().getStringValue();
			if (!GTPSecurityCheck.isEntityBelongsToCompany(entityAbbvName, companyId))
			{
				LOG.debug(
						"Unable to fetch the account list because entity "
								+ entityAbbvName
									+ " does not belongs to company "
									+ user.getCompany_abbv_name());
				return new GTPException(data,
						"Unable to access the account because entity does not belongs to company"
								+ entityAbbvName
									+ ".").toECS(language, FEATURES_BELONG_KO, args);
			}
		}
		catch (Exception e)
		{
			LOG.debug(
					"Unable to fetch the account name because entity "
							+ entityAbbvName
								+ " does not belongs to company "
								+ user.getCompany_abbv_name());
		}
		FormFieldRow[] searchFormRows = null;
		// 1. Prepare the search form rows
		searchFormRows = new FormFieldRow[4];
		// entity abbreviated name
		FormFieldRow entityAbbvNameRow = new FormFieldRow("entity",
				Localization.getGTPString(language, "SEARCH_LABEL_ENTITY_NAME"));
		entityAbbvNameRow.addElement(entityAbbvName);
		searchFormRows[0] = entityAbbvNameRow;

		FormFieldRow accountNumberRow = new FormFieldRow("account_number",
				Localization.getGTPString(language, "ACCOUNT_NUMBER"));
		TextBox accountNumber = new TextBox("account_number");
		accountNumber.addAttribute("size", "19");
		accountNumber.addAttribute("maxlength", "34");
		accountNumberRow.addElement(accountNumber);
		searchFormRows[1] = accountNumberRow;
		// Currency
		String name = "ccy";
		FormFieldRow ccyRow = new FormFieldRow(name, Localization.getGTPString(language, "ACCOUNT_CCY"));
		TextBox ccy = new TextBox(name);
		ccy.addAttribute("size", 3);
		ccy.addAttribute("maxlength", 3);
		ccy.setStyle("width: " + 3 + "em");
		ccy.addAttribute("dojoType", "dijit.form.ValidationTextBox");
		ccy.addAttribute("uppercase", "true");
		IMG aCurrency = new IMG(ImageResourceProvider.getImage(SEARCH)).setBorder(0);
		aCurrency.setTitle(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));
		aCurrency.setAlt(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));
		ccy.setClass("x-small");
		ccyRow.addElement(ccy);
		A anchorCurrency = new A()
				.setHref(
						"javascript:misys.showSearchDialog('currency',&quot;['"
								+ name
									+ "']&quot;, '', '', '', 'width:400px;height:400px', '"
									+ Localization
											.getGTPString(language, "TABLE_SUMMARY_CURRENCIES_LIST")
									+ "');")
				.addElement(aCurrency);
		ccyRow.addElement(anchorCurrency);
		searchFormRows[2] = ccyRow;
		// account description
		FormFieldRow descriptionRow = new FormFieldRow("description",
				Localization.getGTPString(language, "ACCOUNT_DESCRIPTION"));
		TextBox description = new TextBox("description");
		description.addAttribute("size", "35");
		description.addAttribute("maxlength", "35");
		descriptionRow.addElement(description);
		searchFormRows[3] = descriptionRow;
		root.addElement(
				getSearchForm(searchFormRows, SELECT_CUSTOMER_USER_ACCOUNT_REQUEST, data, false));
		// 1. Prepare the data store
		DataStore store = new ItemFileReadStore("customerAccountsStore",
				GET_CUSTOMER_DATA_URL
						+ "?ajaxoption="
							+ SELECT_CUSTOMER_USER_ACCOUNT_REQUEST
							+ "&option="
							+ option
							+ /*+ "&entity="*/
						"&accountfeatureid="
							+ entityId);
		// 2. Prepare the headers

		DataGridHeader[] headers = getDataGridHeaders(language);
		// 3. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes
				.put("caption", Localization.getString(language, "TABLE_CAPTION_ENTITY_ACCOUNTS_LIST"));
		customAttributes
				.put("noDataMessage", Localization.getString(language, "TABLE_NO_ENTITY_ACCOUNTS_DATA"));
		customAttributes
				.put("loadingMessage", Localization.getString(language, "TABLE_LOADING_ACCOUNTS"));
	        customAttributes.put("canSort", "misys.grid.noSortOnFourthColumn");
		
		// HotFix from Core MP5.4.1.5_HF
				Map comparators = new HashMap();
				comparators.put(DojoWidget.ACCOUNT_NUMBER, "misys.grid.sortAccountNumberColumn");
				addGridComparator(data, "customerEntityAccountGrid", comparators);
		// HotFix from Core MP5.4.1.5_HF

		// 4. Create the grid for the given store
		EnhancedDataGrid grid = new EnhancedDataGrid("customerEntityAccountGrid", store, headers,
				customAttributes);
		root.addElement(grid);
		return root;
	}

	/**
	 * It lists the account on click of entity for showing - list of accounts
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @return org.apache.ecs.ElementContainer
	 */
	public ElementContainer selectListAccountForDisplayByCompanyID(final RunData data)
	{
		SCREEN_NAME = data.getScreen();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = new ElementContainer();
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE, "");
		new Integer(user.getCompanyId()).toString();
		FormFieldRow[] searchFormRows = null;
		// 1. Prepare the search form rows
		searchFormRows = new FormFieldRow[4];

		FormFieldRow accountNumberRow = new FormFieldRow("account_number",
				Localization.getGTPString(language, "ACCOUNT_NUMBER"));
		TextBox accountNumber = new TextBox("account_number");
		accountNumber.addAttribute("size", "19");
		accountNumber.addAttribute("maxlength", "19");
		accountNumberRow.addElement(accountNumber);
		searchFormRows[1] = accountNumberRow;
		// Currency
		String name = "ccy";
		FormFieldRow ccyRow = new FormFieldRow(name, Localization.getGTPString(language, "ACCOUNT_CCY"));
		TextBox ccy = new TextBox(name);
		ccy.addAttribute("size", "3");
		ccy.addAttribute("maxlength", "3");
		ccy.addAttribute("dojoType", "dijit.form.ValidationTextBox");
		IMG aCurrency = new IMG(ImageResourceProvider.getImage(SEARCH)).setBorder(0);
		aCurrency.setTitle(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));
		aCurrency.setAlt(Localization.getGTPString(language, "ACTION_USER_CURRENCY"));
		ccy.setClass("x-small");
		ccyRow.addElement(ccy);
		A anchorCurrency = new A()
				.setHref(
						"javascript:misys.showSearchDialog('currency',&quot;['"
								+ name
									+ "']&quot;, '', '', '', 'width:400px;height:400px', '"
									+ Localization
											.getGTPString(language, "TABLE_SUMMARY_CURRENCIES_LIST")
									+ "');")
				.addElement(aCurrency);
		ccyRow.addElement(anchorCurrency);
		searchFormRows[2] = ccyRow;
		// account description
		FormFieldRow descriptionRow = new FormFieldRow("description",
				Localization.getGTPString(language, "ACCOUNT_DESCRIPTION"));
		TextBox description = new TextBox("description");
		description.addAttribute("size", "35");
		description.addAttribute("maxlength", "35");
		descriptionRow.addElement(description);
		searchFormRows[3] = descriptionRow;
		root.addElement(
				getSearchForm(searchFormRows, SELECT_CUSTOMER_USER_ACCOUNT_REQUEST, data, false));
		// 1. Prepare the data store
		DataStore store = new ItemFileReadStore("customerAccountsStore",
				GET_CUSTOMER_DATA_URL
						+ "?ajaxoption="
							+ SELECT_CUSTOMER_USER_ACCOUNT_REQUEST
							+ "&option="
							+ option);
		// 2. Prepare the headers

		DataGridHeader[] headers = getDataGridHeaders(language);
		// 3. Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes
				.put("caption", Localization.getString(language, "TABLE_CAPTION_ENTITY_ACCOUNTS_LIST"));
		customAttributes
				.put("noDataMessage", Localization.getString(language, "TABLE_NO_ENTITY_ACCOUNTS_DATA"));
		customAttributes
				.put("loadingMessage", Localization.getString(language, "TABLE_LOADING_ACCOUNTS"));
		customAttributes.put("canSort", "misys.grid.noSortOnFourthColumn");
		// HotFix from Core MP5.4.1.5_HF
		Map comparators = new HashMap();
		comparators.put(DojoWidget.ACCOUNT_NUMBER, "misys.grid.sortAccountNumberColumn");
		addGridComparator(data, "customerEntityAccountGrid", comparators);
		// HotFix from Core MP5.4.1.5_HF
		
		// 4. Create the grid for the given store
		EnhancedDataGrid grid = new EnhancedDataGrid("customerEntityAccountGrid", store, headers,
				customAttributes);
		root.addElement(grid);
		return root;
	}

	/**
	 * Search criteria to fetch the accounts based on the account number, account currency, description
	 * 
	 * @param user
	 * @param accountNumber
	 * @param accountCurrency
	 * @param accountDescription
	 * @param companyAbbvName
	 * @param entityId
	 * @return
	 * @throws GTPException
	 * @throws CompanyNotFoundException
	 */
	protected List retrieveAllBySearchCriteria(GTPUser user, String accountNumber,
			String accountCurrency, String accountDescription, String companyName, String entityId)
			throws GTPException, CompanyNotFoundException
	{
	List<SearchCriteria> searchCriteriaList = new ArrayList<SearchCriteria>();
		boolean isInactiveAcctDisplayAllowed = DefaultResourceProvider.CUSTOMER_INACTIVE_ACOCUNTSUMMARY_DISPLAY;
		// put account number in search criteria
		if ((accountNumber != null) && !("".equals(accountNumber)))
		{
			SearchCriteria searchAccountCriteria = new SearchCriteria();
			searchAccountCriteria.setColumnName("a.account_no");
			searchAccountCriteria.setValue(accountNumber);
			searchAccountCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchAccountCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchAccountCriteria);
		}
		// put account currency in search
		if ((accountCurrency != null) && !("".equals(accountCurrency)))
		{
			SearchCriteria searchAccountCCYCriteria = new SearchCriteria();
			searchAccountCCYCriteria.setColumnName("a.cur_code");
			searchAccountCCYCriteria.setValue(accountCurrency);
			searchAccountCCYCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchAccountCCYCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchAccountCCYCriteria);
		}
		// put account description in search
		if ((accountDescription != null) && !("".equals(accountDescription)))
		{
			SearchCriteria searchAccountDescriptionCriteria = new SearchCriteria();
			searchAccountDescriptionCriteria.setColumnName("a.description");
			searchAccountDescriptionCriteria.setValue(accountDescription);
			searchAccountDescriptionCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchAccountDescriptionCriteria.setOperator(SearchCriteria.OPERATOR_LIKE);
			searchCriteriaList.add(searchAccountDescriptionCriteria);
		}
		if ((entityId != null) && !("".equals(entityId)))
		{
			// default criteria for company
			SearchCriteria searchCompanyCriteria = new SearchCriteria();
			searchCompanyCriteria.setColumnName("ua.entity_id");
			searchCompanyCriteria.setValue(entityId);
			searchCompanyCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_NUMBER);
			searchCompanyCriteria.setOperator(SearchCriteria.OPERATOR_EQUAL);
			searchCriteriaList.add(searchCompanyCriteria);
		}
		if (!isInactiveAcctDisplayAllowed)
		{
			SearchCriteria searchAccountDescriptionCriteria = new SearchCriteria();
			searchAccountDescriptionCriteria.setColumnName("a.actv_flag");
			searchAccountDescriptionCriteria.setValue(BusinessCodes.N034_YES);
			searchAccountDescriptionCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
			searchAccountDescriptionCriteria.setOperator(SearchCriteria.OPERATOR_EQUAL);
			searchCriteriaList.add(searchAccountDescriptionCriteria);
		}
		// default account as owner type 01 and 10
		SearchCriteria searchAccount = new SearchCriteria();
		searchAccount.setColumnName("a.owner_type");
		searchAccount.setValue(DefaultResourceProvider.CUSTOMER_TREASURY_ACCOUNT_TYPE_LIST);
		searchAccount.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
		searchAccount.setOperator(SearchCriteria.OPERATOR_IN);
		searchCriteriaList.add(searchAccount);
		// Filter SETA account
		SearchCriteria searchAccountDescriptionCriteria = new SearchCriteria();
		searchAccountDescriptionCriteria.setColumnName("a.account_type");
		searchAccountDescriptionCriteria.setValue(BusinessCodes.N068_SETTLEMENT_ACCOUNT);
		searchAccountDescriptionCriteria.setColumnDataType(SearchCriteria.DATA_TYPE_STRING);
		searchAccountDescriptionCriteria.setOperator(SearchCriteria.OPERATOR_NOT_EQUAL);
		searchCriteriaList.add(searchAccountDescriptionCriteria);
		List<Account> accountList = new ArrayList<Account>();
		AccountSet accountSet = new AccountSet();
		SearchCriteria searchUser = new SearchCriteria();
		searchUser.setColumnName("ua.user_id");
		searchUser.setValue(user.getIdAsString());
		searchUser.setColumnDataType(SearchCriteria.DATA_TYPE_NUMBER);
		searchUser.setOperator(SearchCriteria.OPERATOR_EQUAL);
		searchCriteriaList.add(searchUser);
		if (!entityId.equals(""))
		{
			accountSet.retrieveUserAccounts(searchCriteriaList);
		}
		else
		{
			accountSet.retrieveNoEntityAccounts(searchCriteriaList);
		}
		accountList = accountSet.getListAccount();
		return accountList;
	}
}

