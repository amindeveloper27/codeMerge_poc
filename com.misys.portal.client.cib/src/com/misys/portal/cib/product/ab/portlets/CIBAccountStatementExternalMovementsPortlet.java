package com.misys.portal.cib.product.ab.portlets;

import java.text.SimpleDateFormat;
import java.util.List;

import org.apache.ecs.ClearElement;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.Element;
import org.apache.ecs.ElementContainer;
import org.apache.turbine.util.RunData;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.EntityAccountSet;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.ab.portlets.AccountStatementExternalMovementsPortlet;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;

/**
 * This portlet is used to display movement of statements of an external account(MT940)
 */
public class CIBAccountStatementExternalMovementsPortlet extends AccountStatementExternalMovementsPortlet
{

	private static final String CURRENT_DAY = "1";

	public static final String LISTDEF_FOLDER = "cash/listdef/customer/AB/";

	public static final String LISTDEF_EXT = ".xml";

	private final static String VIEWER = "viewer";
	
	/**
	 * To display movement details of the request external account
	 * 
	 * @param data
	 * @return element container
	 */
	public ConcreteElement getContent(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();

		// Fetch Account from the account id/ account no
		Account searchAcct = getRequestedAccount(data);
		String searchEntity = data.getParameters().get("entity");
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		String requestedDateRange = data.getParameters().get("stmtrange");
		String viewer = getPortletConfig().getInitParameter(VIEWER);
		if ((requestedDateRange != null) && (searchAcct != null))
		{
			try
			{
				String permissionGroup;
				// check if user has permission to access this list
				if ((searchEntity != null))
				{
					Entity entity = user.getEntity(searchEntity);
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
							PermissionsResourceProvider.AB_EXTERNAL_ACCOUNT_STATEMENT_ACCESS,
							permissionGroup))
				{
					String accountOwnerType = searchAcct.getOwner_type().getValue();
					UserAccountSet userAccounts = user.getAccounts();

					// Check view statement property of the user account
					List<String> viewStmt = userAccounts.getAccountProperties(searchAcct.getAccount_id()
							.getValue(), (searchEntity == null ? null : (user.getEntity(searchEntity)
							.getEntity_id().getValue())), UserAccountSet.ViewSTMT);
					if ((viewStmt.size() <= 0)
							|| ((viewStmt.size() > 0) && !viewStmt.get(0).equals(BusinessCodes.N034_YES)))
					{
						return null;
					}

					if (BusinessCodes.N081_OTHER_BANK.equals(accountOwnerType))
					{
						String create_date_from = data.getParameters().get("create_date");
						String create_date_to = data.getParameters().get("create_date2");
						String create_date_fromv = data.getParameters().get("create_datev");
						String create_date_to2v = data.getParameters().get("create_date2v");

						// range: previous day

						try
						{
							create_date_from = sdf2.format(
									sdf1.parse(data.getParameters().getString("create_date")))
									.toString();

							create_date_to = sdf2.format(
									sdf1.parse(data.getParameters().getString("create_date2")))
									.toString();
							
							if(!create_date_fromv.equals("") && create_date_fromv != null)
							{
								create_date_fromv = sdf2.format(
										sdf1.parse(data.getParameters().getString("create_datev")))
										.toString();
							}
							if(!create_date_to2v.equals("") && create_date_to2v != null)
							{
								create_date_to2v = sdf2.format(
										sdf1.parse(data.getParameters().getString("create_date2v")))
										.toString();
							}
						}
						catch (Exception e)
						{
							create_date_from = sdf2.format(
									sdf2.parse(data.getParameters().getString("create_date")))
									.toString();

							create_date_to = sdf2.format(
									sdf2.parse(data.getParameters().getString("create_date2")))
									.toString();
							if(!create_date_fromv.equals("") && create_date_fromv != null)
							{
								create_date_fromv = sdf2.format(
									sdf1.parse(data.getParameters().getString("create_datev")))
									.toString();
							}
							if(!create_date_to2v.equals("") && create_date_to2v != null)
							{
								create_date_to2v = sdf2.format(
										sdf1.parse(data.getParameters().getString("create_date2v")))
										.toString();
							}
						}

						data.getParameters().setString("create_date", create_date_from);
						data.getParameters().setString("create_date2", create_date_to);
						data.getParameters().setString("create_datev", create_date_fromv);
						data.getParameters().setString("create_date2v", create_date_to2v);

						String listDefFilename = "accountStatementExternalMovements";
						ListDef listdef = new ListDef(new ClassPathInputSource(LISTDEF_FOLDER
								+ listDefFilename
									+ LISTDEF_EXT));
						// need specific viewer for output format, fetch from portletregistry.xml
						listdef.setViewerType(viewer);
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
			catch (Exception e)
			{
				GTPException gtpException = new GTPException(data,
						"AccountStatementExternalMovementsPortlet", e);
				return gtpException.toECS((user).getLanguage(), "ERROR_MSG_GLOGAL_LIST");
			}
		}
		return null;
	}

	@Override
	public Element getTitle(RunData data)
	{
		String language = ((GTPUser) data.getUser()).getLanguage();
		String title;
		Account searchAccount = getRequestedAccount(data);
		SimpleDateFormat dateRangeParser = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat dateRangeFormatter = new SimpleDateFormat("dd MMM yyyy");
		// Current day statements not applicable for external account
		if ((searchAccount != null))
		{
			if ((getPortletConfig() != null)
					&& (getPortletConfig().getInitParameter("title_key") != null))
			{
				title = Localization.getGTPString(
						language,
							getPortletConfig().getInitParameter("title_key"));
			}
			else
			{
				title = Localization.getGTPString(
						language,
							"PORTLET_EXTERNAL_ACCOUNT_STATEMENT_MOVEMENTS");
			}

			String dateFrom = data.getParameters().getString("create_date").toString();
			String dateTo = data.getParameters().getString("create_date2").toString();
			try
			{
				dateFrom = dateRangeFormatter.format(
						dateRangeParser.parse(data.getParameters().getString("create_date"))).toString();
				dateTo = dateRangeFormatter.format(
						dateRangeParser.parse(data.getParameters().getString("create_date2")))
						.toString();
			}
			catch (Exception e)
			{
				GTPException.log("Error formatting title dates", e);
			}
			title = title
					+ " - "
						+ Localization.getGTPString(language, "DATEFROM_LABEL")
						+ " "
						+ dateFrom
						+ " "
						+ Localization.getGTPString(language, "DATETO_LABEL")
						+ " "
						+ dateTo;
			data.getUser().getTempStorage().put("account_statement_movements_title", title);
			return new ClearElement(title);
		}
		else
		{
			return null;
		}
	}

	/**
	 * Fetches the Account from account id or account no
	 */
	private Account getRequestedAccount(RunData data)
	{
		final String  ACCOUNT_NO = "account_no";
		GTPUser user = (GTPUser) data.getUser();
		UserAccountSet userAccounts = user.getAccounts();
		String featureId = data.getParameters().getString("featureid");
		String accountNumber = data.getParameters().get(ACCOUNT_NO);
		String entity = data.getParameters().get("entity");
		String ownerType = data.getParameters().get("owner_type");
		String bicCode = data.getParameters().getString("bic_code");
		String accountId = data.getParameters().get("account_id");
		

		Entity userEntity = user.getEntity(entity);
		Account searchAcct = null;
		// if navigation is from account statement screen, feature id is null
		if (featureId == null)
		{
			// get the account from the input account number
			for (Account acc : userAccounts.getAccounts().values())
			{
				if (((null != accountNumber) && !"".equals(accountNumber))
						&& accountNumber.equals(acc.getAccount_no().getValue())
							&& ownerType.equals(acc.getOwner_type().getValue())
							&& ("".equals(bicCode) ? true : bicCode.equals(acc.getIso_code().getValue())))
				{
					if (userEntity != null)
					{
						if (EntityAccountSet.checkEntityHasAccount(
								userEntity.getEntity_id().getValue(),
									acc.getAccount_id().getValue(),
									userAccounts))
						{
							searchAcct = acc;
							break;
						}
					}
					else
					{
						searchAcct = acc;
						break;

					}
				}
				else if (accountId != null && !"".equals(accountId))
				{
					searchAcct = userAccounts.getAccounts().get(Integer.parseInt(accountId));
					data.getParameters().setString(ACCOUNT_NO, searchAcct.getAccount_no().getValue());
				}
			}
		}
		else
		{
			searchAcct = userAccounts.getAccounts().get(Integer.parseInt(featureId));
			if (searchAcct != null)
			{
				data.getParameters().setString(ACCOUNT_NO, searchAcct.getAccount_no().getValue());
			}
		}
		return searchAcct;
	}
}
