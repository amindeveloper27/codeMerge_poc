package com.misys.portal.cib.product.ab.portlets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Dictionary;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.turbine.util.RunData;

import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.ab.portlets.GenericAccountSummaryListPortlet;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Parameter;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;

/**
 * This portlet is used to display a list of account balances on the Account Balances screen
 * 
 */
public class CIBGenericAccountSummaryListPortlet extends GenericAccountSummaryListPortlet
{
	private static final String DESC = "description";

	private static final String SCREEN = "screen";

	private static final String OWNER_TYPE = "owner_type";

	private static final String ACCOUNT_TYPE = "account_type";

	private static final String LISTDEF_SOURCE = "listDefSource";

	private static final String ENTITY = "entity";

	private static final String EXPORT_LIST = "export_list";

	private static final String GENERIC_ACCOUNT_SUMMARY = "genericAccountSummary";

	public static final String LISTDEF_FOLDER = "cash/listdef/customer/AB/";

	public static final String LISTDEF_EXT = ".xml";

	public static final String VIEWER = "viewer";

	public static final List<String> accountTypeList = new ArrayList<String>();

	private static final String ENTITY_SELECTED = "entity_selected";

	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.common.portlets.GTPRootPortlet#getContent(org.apache.turbine.util.RunData)
	 */
	@Override
	public ConcreteElement getContent(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();

		try
		{
			String exportList = data.getParameters().getString(EXPORT_LIST);
			String requestedEntity = data.getParameters().get(ENTITY);
			
			/*
			 * if Entity selected Parameter is not blank or null then 
			 * requestedEntity will be the entity selected 
			 */
			
			if(data.getParameters().get(ENTITY_SELECTED) != null)
			{
				requestedEntity = data.getParameters().get(ENTITY_SELECTED);
			}

			Dictionary initParams = this.getPortletConfig().getInitParameters();

			String viewer = (String) initParams.get(VIEWER);
			String description = (String) initParams.get(DESC);
			String listDefFile = null;

			listDefFile = StringUtils.isNotEmpty((String) initParams.get(LISTDEF_SOURCE)) ? (String) initParams.get(LISTDEF_SOURCE)
					: GENERIC_ACCOUNT_SUMMARY;

			String accountType = (String) initParams.get(ACCOUNT_TYPE);
			String ownerType = (String) initParams.get(OWNER_TYPE);
			String accountPermission = (String) initParams.get(PERMISSION);

			if (!accountTypeList.contains(description))
			{
				if(this.getPortletConfig().getPosition() >= accountTypeList.size())
				{
					accountTypeList.add(description);
				}
				else
				{
					accountTypeList.add(this.getPortletConfig().getPosition() - 1, description);
				}
			}

			if(requestedEntity != null && requestedEntity.equals("*"))
			{
				List<Entity> entityList = user.getEntities();
				
				boolean isUserHasAccountType = false;

				for (Entity entity : entityList)
				{
					if (CIBAccountSummarySearchPortlet.checkHasPermission(user, entity, accountPermission))
					{
						// If the user has not access to any current accounts, return empty content
						if (Utils.hasAccountType(
								user,
									entity.getAbbv_name().getValue(),
									StringUtils.isNotEmpty(accountType) ? Arrays.asList(accountType.split(","))
											: null,
									ownerType))
						{
							isUserHasAccountType = true;
						}
		
					}
				}
				
				if(isUserHasAccountType == false)
				{
					return null;
				}

				/*
				 *Remove entiy parameters when entity '*' select
				 *and add it not the other parameter  "entity_selected"
				 */
				data.getParameters().remove(ENTITY);
				if(data.getParameters().get(ENTITY_SELECTED) == null || !data.getParameters().get(ENTITY_SELECTED).equals("*"))
				{
					data.getParameters().add(ENTITY_SELECTED, "*");
				}
				
				ListDef list = new ListDef(new ClassPathInputSource(LISTDEF_FOLDER
						+ listDefFile
							+ LISTDEF_EXT));
				if ((exportList != null)
						&& !"".equals(exportList)
							&& !SCREEN.equalsIgnoreCase(exportList))
				{
					list.setDescription(this.getDescription());
				}
				list.setViewerType(viewer);
				list.setReportId(description);

				// force the user to pick an entity if there's more than one, and do not immediately
				// display the list
				if ((user.getEntities().size() > 1)
						&& ((requestedEntity == null) || "".equals(requestedEntity)))
				{
					list.setHugeMode(true);
				}

				if (listDefFile.contains(GENERIC_ACCOUNT_SUMMARY))
				{
					data.getParameters().remove(OWNER_TYPE);
					data.getParameters().remove(ACCOUNT_TYPE);

					if (StringUtils.isNotEmpty(ownerType))
					{
						Parameter ownerTypeParam = new Parameter();
						ownerTypeParam.setName(OWNER_TYPE);
						ownerTypeParam.setValue(ownerType);

						list.addParameter(OWNER_TYPE, ownerTypeParam);
						data.getParameters().add(OWNER_TYPE, ownerType);
					}

					if (StringUtils.isNotEmpty(accountType))
					{
						Parameter accountTypeParam = new Parameter();
						accountTypeParam.setName(ACCOUNT_TYPE);
						accountTypeParam.setValue(accountType);

						list.addParameter(ACCOUNT_TYPE, accountTypeParam);
						data.getParameters().add(ACCOUNT_TYPE, accountType);
					}

				}

				if (!GTPSecurity.isGroupCustomer(data))
				{
					for (Iterator ite = list.getColumnsIterator(); ite.hasNext();)
					{
						Column column = (Column) ite.next();

						if ("bank_abbv_name".equalsIgnoreCase(column.getName()))
						{
							column.hidden = true;
						}
					}
				}

				return (ElementContainer) list.execute(data);
			}
			else
			{
				Entity entity = user.getEntity(requestedEntity);
				if (CIBAccountSummarySearchPortlet.checkHasPermission(user, entity, accountPermission))
				{
					// If the user has not access to any current accounts, return empty content
					if (!Utils.hasAccountType(
							user,
								requestedEntity,
								StringUtils.isNotEmpty(accountType) ? Arrays.asList(accountType.split(","))
										: null,
								ownerType))
					{
						return null;
					}
	
					ListDef list = new ListDef(new ClassPathInputSource(LISTDEF_FOLDER
							+ listDefFile
								+ LISTDEF_EXT));
					if ((exportList != null)
							&& !"".equals(exportList)
								&& !SCREEN.equalsIgnoreCase(exportList))
					{
						list.setDescription(this.getDescription());
					}
					list.setViewerType(viewer);
					list.setReportId(description);
	
					// force the user to pick an entity if there's more than one, and do not immediately
					// display the list
					if ((user.getEntities().size() > 1)
							&& ((requestedEntity == null) || "".equals(requestedEntity)))
					{
						list.setHugeMode(true);
					}
	
					if (listDefFile.contains(GENERIC_ACCOUNT_SUMMARY))
					{
						data.getParameters().remove(OWNER_TYPE);
						data.getParameters().remove(ACCOUNT_TYPE);
	
						if (StringUtils.isNotEmpty(ownerType))
						{
							Parameter ownerTypeParam = new Parameter();
							ownerTypeParam.setName(OWNER_TYPE);
							ownerTypeParam.setValue(ownerType);
	
							list.addParameter(OWNER_TYPE, ownerTypeParam);
							data.getParameters().add(OWNER_TYPE, ownerType);
						}
	
						if (StringUtils.isNotEmpty(accountType))
						{
							Parameter accountTypeParam = new Parameter();
							accountTypeParam.setName(ACCOUNT_TYPE);
							accountTypeParam.setValue(accountType);
	
							list.addParameter(ACCOUNT_TYPE, accountTypeParam);
							data.getParameters().add(ACCOUNT_TYPE, accountType);
						}
	
					}
	
					if (!GTPSecurity.isGroupCustomer(data))
					{
						for (Iterator ite = list.getColumnsIterator(); ite.hasNext();)
						{
							Column column = (Column) ite.next();
	
							if ("bank_abbv_name".equalsIgnoreCase(column.getName()))
							{
								column.hidden = true;
							}
						}
					}
					if(!Utils.checkReservedBalanceAllow(Parameters.ACCOUNT_TYPE_MAPPING,accountType))
					{
						for (Iterator ite = list.getColumnsIterator(); ite.hasNext();)
						{
							Column column = (Column) ite.next();

							if ("RunningStatement@ReservedBalance@amt".equalsIgnoreCase(column.getName()))
							{
								column.hidden = true;
								break;
							}
						}
					}

					return (ElementContainer) list.execute(data);
				}
			}
		}
		catch (Exception e)
		{
			GTPException gtpException = new GTPException(data, "GenericAccountSummaryListPortlet", e);
			return gtpException.toECS(user.getLanguage(), "ERROR_MSG_GLOGAL_LIST");
		}
		return null;
	}
}
