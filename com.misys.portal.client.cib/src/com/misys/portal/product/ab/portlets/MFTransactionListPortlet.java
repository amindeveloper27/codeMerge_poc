package com.misys.portal.product.ab.portlets;

import java.util.Arrays;

import com.misys.portal.cib.product.ab.portlets.CIBAccountSummarySearchPortlet;
import com.misys.portal.report.Parameter;

import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.turbine.util.RunData;

import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.portlets.ActionPortlet;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;

/**
 * This portlet is used to display a list of account balances on the Account Balances screen
 */
public class MFTransactionListPortlet extends ActionPortlet
{
	public static final String LISTDEF_FOLDER = "cash/listdef/customer/AB/";

	public static final String LISTDEF_EXT = ".xml";

	public static final String VIEWER = "viewer";


	public ElementContainer actionCodeListdef(RunData data)
	{
		String actionCode = GTPRequestActionBinder.getActionFromParameters(
				data.getScreen(),
					data.getParameters());

		String fullFilePath = getPortletConfig().getInitParameter(actionCode);

		if (fullFilePath != null)
		{
			ListDef list;
			list = new ListDef(new ClassPathInputSource(fullFilePath));

			ElementContainer result = (ElementContainer) list.execute(data);

			return result;
		}
		else
		{
			String defFileName = "linkMFAccountList.xml";

			if (defFileName == null)
			{
				defFileName = GTPRequestActionBinder.getActionFromParameters(
						data.getScreen(),
							data.getParameters());
				if (defFileName.length() > 1)
				{
					defFileName = defFileName.substring(0, 1).toLowerCase() + defFileName.substring(1);
				}
				defFileName += LISTDEF_EXT;
			}

			try
			{
				String folder = LISTDEF_FOLDER;
				ListDef list = new ListDef(new ClassPathInputSource(folder + defFileName));

				list.setListKeys(data.getParameters().getString(TechnicalResourceProvider.LIST_KEYS));

				ElementContainer result = (ElementContainer) list.execute(data);

				return result;
			}
			catch (Exception e)
			{
				GTPException gtpException = new GTPException(data, defFileName, e);
				return gtpException.toECS(((GTPUser) data.getUser()).getLanguage(), LIST_ERROR_MSG);
			}
		}
	}

}
