package com.misys.portal.cib.product.ab.portlets;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.apache.ecs.ClearElement;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.Element;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Div;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.ab.portlets.AccountStatementListPortlet;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;

/**
 * This portlet is used to display a list of Statements
 */
public class CIBAccountStatementListPortlet extends AccountStatementListPortlet
{

	private static final Logger LOG = LoggerFactory.getLogger(AccountStatementListPortlet.class);

	private static final String CREATE_DATE2 = "create_date2";
	
	private static final String CREATE_DATE2V = "create_date2v";
	
	private static final String CREATE_DATEV = "create_datev";

	private static final String CREATE_DATE = "create_date";

	private static final String ACCOUNT_TYPE2 = "account_type";
	
	private static final String DESCRIPTION = "description";

	private static final String ACCOUNT_ID = "account_id";

	private static final String ACCOUNT_NO = "account_no";

	private static final String ACCOUNT_TYPES = "accountTypes";

	private static final String OWNER_TYPE = "owner_type";

	private static final String ENTITY2 = "entity";

	private static final String YYYY_MM_DD = "yyyy-MM-dd";

	private static final String DD_MM_YYYY = "dd/MM/yyyy";

	private static final String STMTRANGE = "stmtrange";	

	private static final String ACCOUNT_STATEMENT = "accountStatement";

	private static final String ACCOUNT_STATEMENT_EXTERNAL = "accountStatementExternal";
	
	private static final String ACCOUNT_STATEMENT_CREDITCARD = "accountStatementCreditCard";

	public static final String LISTDEF_FOLDER = "cash/listdef/customer/AB/";

	public static final String LISTDEF_EXT = ".xml";
	
	private final static String VIEWER = "viewer";

	public ConcreteElement getContent(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String searchEntity = data.getParameters().get(ENTITY2);
		SimpleDateFormat dateRangeParser = new SimpleDateFormat(YYYY_MM_DD);
		SimpleDateFormat dateRangeFormatter = new SimpleDateFormat(DD_MM_YYYY);
		String requestedDateRange = data.getParameters().get(STMTRANGE);
		String ownerType = data.getParameters().get(OWNER_TYPE);
		String description = data.getParameters().get(DESCRIPTION);
		String[] accountTypesShowDetailsOnly = data.getParameters().getStrings(ACCOUNT_TYPES);
		String viewer = getPortletConfig().getInitParameter(VIEWER);
		List accountTypesShowDetailsOnlyList = null;
		if (accountTypesShowDetailsOnly != null)
		{
			accountTypesShowDetailsOnlyList = Arrays.asList(accountTypesShowDetailsOnly);
		}
		try
		{
			// check if user has permission to access this list
			Entity entity = user.getEntity(searchEntity);
			String permissionGroup;
			if (entity != null)
			{
				permissionGroup = entity.getCompany_abbv_name().getStringValue()
						+ "/"
							+ entity.getAbbv_name().getValue();
			}
			else
			{
				permissionGroup = PermissionsResourceProvider.GTP_DEFAULT_GROUP;
			}
			if (GTPSecurityCheck.hasPermission(
					user.getACL(),
						PermissionsResourceProvider.AB_ACCOUNT_STATEMENT_ACCESS,
						permissionGroup))
			{
				UserAccountSet userAccounts = user.getAccounts();
				// Fetch Account from the account id if navigation is from account summary screen
				Account searchAcct = null;
				String searchAcctId = null;
				// if navigation is from account statement screen
				if (data.getParameters().getString("featureid") == null)
				{
					searchAcctId = data.getParameters().get(ACCOUNT_ID);
					String bicCode = data.getParameters().getString("bic_code");
					// get the account from the input account number
					for (Account acc : userAccounts.getAccounts().values())
					{
						if ((searchAcctId != null)
								&& searchAcctId.equals(acc.getAccount_id().getStringValue())
									&& ownerType.equals(acc.getOwner_type().getValue())
									&& ("".equals(bicCode) ? true : bicCode.equals(acc.getIso_code()
											.getValue())))
						{
							searchAcct = acc;
							break;
						}
					}
				}
				else
				{
					searchAcct = userAccounts.getAccounts().get(
							Integer.parseInt(data.getParameters().getString("featureid")));
				}

				// if a date range is selected
				//Customization Start
				if ((searchAcct != null) && (requestedDateRange != null))
				{
					String accountOwnerType = searchAcct.getOwner_type().getValue();
					String accountType = searchAcct.getAccount_type().getValue();
					data.getParameters().add(ACCOUNT_NO, searchAcct.getAccount_no().getValue());
					data.getParameters().add(ACCOUNT_ID, searchAcct.getAccount_id().getStringValue());
					data.getParameters().add(ACCOUNT_TYPE2, accountType);
					data.getParameters().add(DESCRIPTION, description);
					String create_date_from = data.getParameters().get(CREATE_DATE);
					String create_date_to = data.getParameters().get(CREATE_DATE2);
					String create_date_tov = data.getParameters().get(CREATE_DATEV);
					String create_date_to2v = data.getParameters().get(CREATE_DATE2V);
					// Check if account is a fixed deposit account
					if ((accountTypesShowDetailsOnlyList != null)
							&& (!accountTypesShowDetailsOnlyList.isEmpty())
								&& accountTypesShowDetailsOnlyList.contains(accountType))
					{
						return null;
					}
					// Check view statement property of the user account
					List<String> viewStmt = userAccounts.getAccountProperties(
							searchAcct.getAccount_id().getValue(),
								(entity == null ? null : (entity.getEntity_id().getValue())),
								UserAccountSet.ViewSTMT);
					if ((viewStmt.size() <= 0)
							|| ((viewStmt.size() > 0) && !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
					{
						return null;
					}

					if (((accountTypesShowDetailsOnlyList != null)
							&& (!accountTypesShowDetailsOnlyList.isEmpty()) && !(accountTypesShowDetailsOnlyList.contains(accountType))))
					{
						// Check if account is external
						boolean isExternal = BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType) ? true
								: false;

						// Check if user has permission to view current account statements if account
						// is an internal current account
						if ((!isExternal)
								&& (!GTPSecurityCheck.hasPermission(
										user.getACL(),
											PermissionsResourceProvider.AB_CURRENT_ACCOUNT_STATEMENT_ACCESS,
											permissionGroup)))
						{
							return null;
						}
						// Check if user has permission to view current account statements if account
						// is an external current account
						if ((isExternal)
								&& (!GTPSecurityCheck.hasPermission(
										user.getACL(),
											PermissionsResourceProvider.AB_EXTERNAL_ACCOUNT_STATEMENT_ACCESS,
											permissionGroup)))
						{
							return null;
						}

						// range: specified by the user
						try
						{
							if ((data.getParameters().getString(CREATE_DATE) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATE))))
							{
								create_date_from = dateRangeFormatter.format(
										dateRangeParser.parse(data.getParameters().getString(CREATE_DATE)))
										.toString();
							}
							else
							{
								create_date_from = "";
							}

							if ((data.getParameters().getString(CREATE_DATE2) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATE2))))
							{
								create_date_to = dateRangeFormatter.format(
										dateRangeParser.parse(data.getParameters().getString(
												CREATE_DATE2))).toString();
							}
							else
							{
								create_date_to = "";
							}
							if ((data.getParameters().getString(CREATE_DATEV) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATEV))))
							{
								create_date_tov = dateRangeFormatter.format(
										dateRangeParser.parse(data.getParameters().getString(
												CREATE_DATEV))).toString();
							}
							else
							{
								create_date_tov = "";
							}
							if ((data.getParameters().getString(CREATE_DATE2V) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATE2V))))
							{
								create_date_to2v = dateRangeFormatter.format(
										dateRangeParser.parse(data.getParameters().getString(
												CREATE_DATE2V))).toString();
							}
							else
							{
								create_date_to2v = "";
							}

						}
						catch (Exception e)
						{
							if ((data.getParameters().getString(CREATE_DATE) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATE))))
							{
							create_date_from = dateRangeFormatter.format(
									dateRangeFormatter.parse(data.getParameters().getString(
											CREATE_DATE))).toString();
							}
							else
							{
								create_date_from = "";
							}
							
							if ((data.getParameters().getString(CREATE_DATE2) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATE2))))
							{
							create_date_to = dateRangeFormatter.format(
									dateRangeFormatter.parse(data.getParameters().getString(
											CREATE_DATE2))).toString();
							}
							else
							{
								create_date_to = "";
							}
							
							if ((data.getParameters().getString(CREATE_DATEV) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATEV))))
							{
							create_date_tov = dateRangeFormatter.format(
									dateRangeFormatter.parse(data.getParameters().getString(
											CREATE_DATEV))).toString();
							}
							else
							{
								create_date_tov = "";
							}
							
							if ((data.getParameters().getString(CREATE_DATE2V) != null)
									&& !("".equals(data.getParameters().getString(CREATE_DATE2V))))
							{
							create_date_to2v = dateRangeFormatter.format(
									dateRangeFormatter.parse(data.getParameters().getString(
											CREATE_DATE2V))).toString();
							}
							else
							{
								create_date_to2v = "";
							}
						}

						data.getParameters().setString(CREATE_DATE, create_date_from);
						data.getParameters().setString(CREATE_DATE2, create_date_to);
						data.getParameters().setString(CREATE_DATEV, create_date_tov);
						data.getParameters().setString(CREATE_DATE2V, create_date_to2v);
						//Customization End
						LOG.info(requestedDateRange
								+ "   date   "
									+ create_date_from
									+ "  to "
									+ create_date_to);

						// execute the appropriate listdef depending on the account
						// String listDefFilename = isExternal ? ACCOUNT_STATEMENT_EXTERNAL
						// : ACCOUNT_STATEMENT;

						/*String listDefFilename = isExternal ? ACCOUNT_STATEMENT_EXTERNAL
								: ACCOUNT_STATEMENT;*/
						
						String listDefFilename = null;
						
						if(isExternal){
							listDefFilename = ACCOUNT_STATEMENT_EXTERNAL;
						}else if(!isExternal && "06".equals(accountType)){
							listDefFilename = ACCOUNT_STATEMENT_CREDITCARD;
						}else{
							listDefFilename =  ACCOUNT_STATEMENT;
						}

						ListDef listdef = new ListDef(new ClassPathInputSource(LISTDEF_FOLDER
								+ listDefFilename
									+ LISTDEF_EXT));
						listdef.setViewerType(viewer);
						
						if (BusinessCodes.N031_EXPORT_PDF.equalsIgnoreCase(data.getParameters()
								.getString("export_list")))
						{
							data.getParameters().add(
									"export_list_option",
										Localization.getGTPString(
												user.getLanguage(),
													"OUTPUT_FORMAT_PDF"));
						}

						if ((data.getParameters().getString("export_list_option") != null)
								&& !(data.getParameters().getString("export_list_option")).equalsIgnoreCase("screen"))
						{
							data.getParameters().add(
									"export_list",
										data.getParameters().getString("export_list_option"));
							data.getParameters().add(
									"filename",
										data.getParameters().getString("filename_option"));
							listdef.setDescription(this.getDescription());
						}
						return (ElementContainer) listdef.execute(data);
					}
				}
			}
		}
		catch (Exception e)
		{
			GTPException gtpException = new GTPException(data, "AccountStatementListPortlet", e);
			return gtpException.toECS(user.getLanguage(), "ERROR_MSG_GLOGAL_LIST");
		}
		return null;
	}

	@Override
	public Element getTitle(RunData data)
	{
		try
		{
			GTPUser user = (GTPUser) data.getUser();
			if (GTPSecurityCheck.hasPermission(
					user.getACL(),
						PermissionsResourceProvider.AB_ACCOUNT_STATEMENT_ACCESS,
						user.getEntities()))
			{
				String language = ((GTPUser) data.getUser()).getLanguage();
				String title;
				SimpleDateFormat titleDateFormat = new SimpleDateFormat("dd MMM yyyy",new Locale(language));
				
				if ((getPortletConfig() != null)
						&& (getPortletConfig().getInitParameter("title_key") != null))
				{
					title = Localization.getGTPString(
							language,
								getPortletConfig().getInitParameter("title_key"));
				}
				else
				{
					title = Localization.getGTPString(language, "PORTLET_ACCOUNT_STATEMENT");
				}
				String completeTitle = title;
				if ((data.getParameters().get(CREATE_DATE) != null)
						&& (data.getParameters().get(CREATE_DATE2) != null))
				{
					completeTitle += " - ";
					SimpleDateFormat dateRangeFormatter = new SimpleDateFormat(DD_MM_YYYY);
					if ((data.getParameters().get(CREATE_DATE2) != null)
							&& !("".equals(data.getParameters().get(CREATE_DATE2))))
					{
						Date createFrom = dateRangeFormatter.parse(data.getParameters().get(
								CREATE_DATE));
						Date createTo = dateRangeFormatter.parse(data.getParameters()
								.get(CREATE_DATE2));

						completeTitle = completeTitle
								+ Localization.getGTPString(language, "DATEFROM_LABEL")
									+ "&nbsp;"
									+ titleDateFormat.format(createFrom)
									+ "&nbsp;"
									+ Localization.getGTPString(language, "DATETO_LABEL")
									+ "&nbsp;"
									+ titleDateFormat.format(createTo);
					}
					else
					{
						completeTitle = completeTitle
								+ Localization.getGTPString(language, "DATEFROM_LABEL")
									+ "&nbsp;"
									+ titleDateFormat.format(dateRangeFormatter.parse(data.getParameters()
											.get(CREATE_DATE)))
									+ "&nbsp;"
									+ Localization.getGTPString(language, "DATETO_LABEL")
									+ "&nbsp;";
					}

				}
				// add title in temp storage for output format
				data.getUser().getTempStorage().put("account_statement_title", completeTitle);

				Div container = new Div();
				container.setStyle("clear:both;float:none;");
				container.addElement(new ClearElement(completeTitle));
				return container;
			}
		}
		catch (Exception e)
		{
			new GTPException(data, "AccountStatementListPortlet", e);
		}
		return null;
	}
}
