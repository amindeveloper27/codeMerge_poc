/*
 * Copyright (c) 2000-2012 Misys.  All rights reserved.
 * 
 * For more information, please see <http://www.misysbanking.com/>.
 */
package com.misys.portal.common.ajax.actions;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.util.RunData;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Ajax action to get the additional posting details if the details exists
 */

public class CIBAdditionalPostingDetailsAction extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(AdditionalPostingDetailsAction.class);

	public void doPerform(RunData data) throws Exception
	{
		String additionalPostingDetails = "";
		String ref_id = data.getParameters().getString("ref_id");
		//Add 'BG' to skip the security validation.
		ref_id = "BG"+ref_id;

		try
		{
			if(!StringUtils.isEmpty(ref_id) && StringUtils.isAlphanumeric(ref_id))
			{
			additionalPostingDetails += "<br /><span onClick=\"misys.popup.showReporting('FULL','FT','"+ref_id+"_dr','111');\" style=\"cursor: pointer;\" class=\"dradvise\" id=\""+ref_id+"\">Debit Advise</span><br />";
			additionalPostingDetails += "<br /><span onClick=\"misys.popup.showReporting('FULL','FT','"+ref_id+"_cr','222');\" style=\"cursor: pointer;\" class=\"cradvise\" id=\""+ref_id+"\">Credit Advise</span><br />";
			additionalPostingDetails += "<br /><span onClick=\"misys.popup.showReporting('FULL','FT','"+ref_id+"_sw','333');\" style=\"cursor: pointer;\" class=\"swift_confirmation\" id=\""+ref_id+"\">Swift Confirmation</span><br />";			
			}
		}
		catch (Exception e)
		{
			LOG.debug(
						"AdditionalPostingDetailsAction Ajax -> Error in Getting the Additional posting details",
						e);

		}

		setResponse(data, additionalPostingDetails, RESPONSE_MIME_TYPE_HTML, true);

	}

}
