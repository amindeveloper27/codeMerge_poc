package com.misys.portal.client.common.services;

import org.apache.turbine.services.Service;
import org.apache.turbine.util.RunData;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.security.GTPUser;

public interface SSOUserAuthenticationService extends Service 
{
	public static final String SERVICE_NAME = "SSOUserAuthenticationService";
	
	public GTPUser authenticateSSORequest(RunData data) throws GTPException;
}