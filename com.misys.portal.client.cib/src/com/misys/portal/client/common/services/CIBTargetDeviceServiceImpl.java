package com.misys.portal.client.common.services;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.mobile.device.Device;
import org.springframework.mobile.device.DeviceUtils;

import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.device.TargetDevice;
import com.misys.portal.device.service.TargetDeviceServiceImpl;


public class CIBTargetDeviceServiceImpl extends TargetDeviceServiceImpl {

	
	public TargetDevice getTargetDevice(HttpServletRequest request)
	{
		
		
		Device currentDevice = DeviceUtils.getCurrentDevice(request);
		if (currentDevice != null)
		{
			if (BusinessCodes.N034_YES.equals(request.getSession().getAttribute(DESKTOP_MODE)))
			{
				return new TargetDevice(currentDevice, true);
			}
			return new TargetDevice(currentDevice);
		}
		else if (StringUtils.isNotEmpty(request.getRequestURI())
				&& request.getRequestURI().contains(JetspeedResources.getString("restapi.servleturi")))
		{
			return new TargetDevice(currentDevice, true);
		}
		else
		{
			throw new IllegalStateException(
					"No current device is set in this request and one is required - have you configured a DeviceResolvingHandlerInterceptor?");
		}
	}
	
}
