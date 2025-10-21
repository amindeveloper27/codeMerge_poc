package com.misys.portal.client.security.authentication;

import org.apache.turbine.util.security.DataBackendException;

public class AuthenticationManagementException extends DataBackendException
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String msgKey;
	
	private Object[] msgArgs;
	
	public AuthenticationManagementException(String message, Throwable exception, String msgKey, Object[] msgArgs)
	{
		super(message, (exception == null ? null : new Exception(exception.toString())));
		this.msgKey = msgKey;
		this.msgArgs = msgArgs;
		
	}
	
	public String getMsgKey()
	{
		return msgKey;
	}
	
	public Object[] getMsgArgs()
	{
		return msgArgs;
	}
}
