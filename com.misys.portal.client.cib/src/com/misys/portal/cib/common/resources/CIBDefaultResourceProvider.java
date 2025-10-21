package com.misys.portal.cib.common.resources;

import java.lang.reflect.Field;

import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;

public class CIBDefaultResourceProvider {
	
private static final CIBDefaultResourceProvider MYSELF = new CIBDefaultResourceProvider();
	
	public static final String FILE_UPLOAD_REQUIRED_CUSTOM1 = "file.upload.required.custom";
	public static final String ACCESSIBILITY_LINKS_ENABLED1 = "accessibility.links.enabled";
	public static final String GENERATE_CPTY_COMP1 = "generate.counterparty.customer";
	
	public static final boolean ACCESSIBILITY_LINKS_ENABLED = JetspeedResources
			.getBoolean(CIBDefaultResourceProvider.ACCESSIBILITY_LINKS_ENABLED1, false);

	public static final String FILE_UPLOAD_REQUIRED_CUSTOM = JetspeedResources.getString(CIBDefaultResourceProvider.FILE_UPLOAD_REQUIRED_CUSTOM1);
	//FILE_UPLOAD_REQUIRED_CUSTOM
	
	//Property to identify whether default company has to be generated for an fscm counterparty 
	public static final boolean GENERATE_CPTY_COMP = JetspeedResources.getBoolean(
			CIBDefaultResourceProvider.GENERATE_CPTY_COMP1,
				true);
	
	public static String getResource(String key)
	{
		try
		{
			Field field = MYSELF.getClass().getDeclaredField(key);
			if (field.getType().equals(String.class))
			{
				return (String) field.get(null);
			}
			else if (field.get(null) != null)
			{
				return field.get(null).toString();
			}
		}
		catch (SecurityException e)
		{
			GTPException.log("Error on get resource: ", e);
		}
		catch (NoSuchFieldException e)
		{
			GTPException.log("Error on get resource: ", e);
		}
		catch (IllegalArgumentException e)
		{
			GTPException.log("Error on get resource: ", e);
		}
		catch (IllegalAccessException e)
		{
			GTPException.log("Error on get resource: ", e);
		}

		return null;

	}
	/**
	 * Provides way to initialize its domain, the <tt>ResourceManager</tt> call this method when the
	 * domain is added
	 * <p>
	 * <i>Creation date: (00/08/30 15:22:23)</i>
	 * <p>
	 */
	public void initialize()
	{}

}
