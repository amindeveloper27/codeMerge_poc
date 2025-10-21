package com.misys.portal.cib.product.ic.portlets;

import org.apache.ecs.ElementContainer;
import org.apache.turbine.util.RunData;

import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;


/**
 * This portlet is used to display a list of Import Collections.
 */
public class ImportCollectionListPortlet extends
com.misys.portal.product.ic.portlets.ImportCollectionListPortlet {
	
	private static final String LISTDEF_FOLDER = "trade/listdef/customer/IC/";
	/**
	 * 
	 * @param data
	 * @return
	 */
	public ElementContainer openPendingICsList(RunData data)
	{
		try
		{
			String defFileName = null;

			String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
			String tnxType =
				data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);

			//SPECIFIC CIB : START
			if (tnxType.equalsIgnoreCase(BusinessCodes.N021_REGULAR_COLLECTION))
			{
				if (mode.equalsIgnoreCase(BindingCodesResourceProvider.MODE_DRAFT))
				{
					defFileName = "draftInitiationIC";
				}
				else if (mode.equalsIgnoreCase(BindingCodesResourceProvider.MODE_UNSIGNED))
				{
					defFileName = "unsignedInitiationIC";
				}
			}
			//SPECIFIC CIB : END			
			if (tnxType.equalsIgnoreCase(BusinessCodes.N002_INQUIRE))
			{
				if (mode.equalsIgnoreCase(BindingCodesResourceProvider.MODE_DRAFT))
				{
					defFileName = "draftInquireIC";
				}
				else if (mode.equalsIgnoreCase(BindingCodesResourceProvider.MODE_UNSIGNED))
				{
					defFileName = "unsignedInquireIC";
				}
			}

			if (defFileName == null)
			{
				throw new GTPException(data, "No proper ListDef file");
			} 

			ListDef list =
				new ListDef(new ClassPathInputSource(LISTDEF_FOLDER + defFileName + LISTDEF_EXT));
			
			return (ElementContainer) list.execute(data);

		}
		catch (Exception e)
		{
			GTPException gtpException = new GTPException(data, "Open Pending IC List", e);
			return gtpException.toECS(((GTPUser)data.getUser()).getLanguage(), LIST_ERROR_MSG);
		}
	}

}
