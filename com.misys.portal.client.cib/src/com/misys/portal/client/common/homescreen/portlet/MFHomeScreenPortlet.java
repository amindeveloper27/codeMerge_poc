package com.misys.portal.client.common.homescreen.portlet;

import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.turbine.util.RunData;

import com.misys.portal.common.binder.GTPRequestActionBinder;
import com.misys.portal.common.portlets.GTPRootPortlet;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.portal.PortletException;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;

public class MFHomeScreenPortlet extends GTPRootPortlet
{

	public final static String LIST_ERROR_MSG = "ERROR_MSG_GLOGAL_LIST";

	public static final String LISTDEF_FOLDER_PARAMETER = "listdef_folder";

	public static final String LISTDEF_NAME_PARAMETER = "listdef_name";

	public static final String LISTDEF_EXT = ".xml";

	private static final String PERMISSION = "permission";

	private String permission;

	/**
	 * Compute Rate. Return null if rate should not be displayed.
	 * 
	 * @param sameCurcode
	 * @param curCode
	 * @param refCurCode
	 * @param language
	 * @return
	 * @throws GTPException
	 * @throws UnknownCurrencyException
	 * @throws RateNotFoundException
	 */
	/**
	 * {@inheritDoc}
	 * 
	 * @return
	 */
	public ConcreteElement getContent(RunData data)
	{
		// if permission defined, check user rights
		if ((this.permission != null)
				&& (((CharSequence) this.permission).length() != 0)
					&& !GTPSecurityCheck.hasPermission(
							((GTPRunData) data).getUserAcl(),
								this.permission,
								((GTPUser) ((RunData) data).getUser()).getEntities()))
		{
			return null;
		}
		
        String defFileName = getPortletConfig().getInitParameter(LISTDEF_NAME_PARAMETER);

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
	              String folder = getPortletConfig().getInitParameter(LISTDEF_FOLDER_PARAMETER);
	              if (folder == null)
	              {
	                    folder = getListdefRootFolder();
	              }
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
	
		// DataStore store = null;
		// DataGridHeader[] headers = null;
		// Map customAttributes = null;
		// // 4. Create the grid for the given store
		// DataGrid rates3 = new DataGrid("ratesGrid3", store, headers, customAttributes);
		// content.addElement(rates3);
	
		// profiler.stop(this.getClass(), "MFHomeScreenPortlet");
		// profiler.print(this.getClass(), "MFHomeScreenPortlet", "User has not required permission ");
		// profiler.release(this.getClass(), "MFHomeScreenPortlet");
	
		// return content;
	
		/**
		 * Get css class
		 * 
		 * @return
		 */
		public String getDataFont()
		{
			return "";
		}
	
		/*
		 * public Element getTitle(RunData data) { return getTitleFromPortletContext(data); }
		 */
	
		/**
		 * {@inheritDoc}
		 */
		public void init() throws PortletException
		{
			this.permission = this.getPortletConfig().getInitParameter(PERMISSION);
	
		}
		
		public String getListdefRootFolder(){
		 return null;	
		}
}
