package com.misys.portal.client.common.resources;

import java.lang.reflect.Field;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ClientBindingCodesResourceProvider
{
	
	private static final Logger LOG = LoggerFactory.getLogger(ClientBindingCodesResourceProvider.class);
			
	public static final String OPERATION_UPLOAD_TEMPLATE_MAINTAIN_BK = "UPLOAD_TEMPLATE_MAINTAIN_BK";
	
	// Neye Level Transaction actions

	public final static String LEVEL_CREATION = "C";

	public final static String LEVEL_PARTAUTHORIZATION = "PA";

	public final static String LEVEL_FULLAUTHORIZATION = "FA";

	public final static String LEVEL_AMENDMENT = "A";

	public final static String LEVEL_CREATION_PARTAUTHORIZATION = "CP";

	public final static String LEVEL_CREATION_FULLAUTHORIZATION = "CF";

	public final static String LEVEL_AMENDMENT_PARTAUTHORIZATION = "AP";

	public final static String LEVEL_AMENDMENT_FULLAUTHORIZATION = "AF";
	
	public static final String OPTION_COUNTERPARTY_CUST_MAINTENANCE_MC = "COUNTERPARTY_CUST_MAINTENANCE_MC";
	
	public static final String COUNTERPARTY_CUSTOMER_ASC = "COUNTERPARTY_CUSTOMER_ASC";

	//New option code added for Counterparty disassociation
	public static final String OPTION_DISASSOCIATE_CUSTOMER_TO_COUNTERPARTY = "DISASSOCIATE_CUSTOMER_TO_COUNTERPARTY";

	public static String getBindingCodeResource(String key)
	{
		try
		{
			Field field = ClientBindingCodesResourceProvider.class.getDeclaredField(key);
			if (field.getType().equals(String.class))
			{
				return (String) field.get(null);
			}
		}
		catch (Exception e)
		{
			LOG.debug("Exception in getBindingCodeResource method in ClientBindingCodesResourcesProvider");
		}
		return null;
	}

}
