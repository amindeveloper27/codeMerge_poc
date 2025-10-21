package com.misys.portal.cib.common.actions;

import java.io.IOException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;

import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.services.ILoginHandler;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.AuditItem;
import com.misys.portal.common.tracer.Auditable;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.Log;
import com.misys.portal.common.tracer.LoginAuditItem;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.resources.PortalResources;


public class CIBTermsAndConditionsModeHandler  implements ILoginHandler
{

	private boolean isfound = false;
	protected boolean isCIBTermsAndConditions = false;
	protected static final String CIB_TERMS_AND_CONDITIONS = "true";
	/**
	 * {@inheritDoc}
	 */
	GetTermsAndConditions CIBTermsAndConditions = new GetTermsAndConditions();
	
	public CIBTermsAndConditionsModeHandler()
	{
		if(JetspeedResources.getString(ClientConstants.CIB_TERMS_AND_CONDITIONS).equals(CIB_TERMS_AND_CONDITIONS))
		{
			isCIBTermsAndConditions = true;
		}
			
	}
	
	public boolean amINext(RunData data, GTPUser user) throws GTPException
	{

		if (DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST.contains(user.getCompanyType()))
		{
			java.sql.Timestamp termsCondModifiedTimeStamp;
			// terms and condition updated date
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");

			java.util.Date termsCondModifiedDate = null;
			try
			{
				termsCondModifiedDate = sdf.parse(Turbine.getConfiguration().getString(
						"terms_condition_date",
							"02-02-1999 00:00")
						+ ":00");
				if(isCIBTermsAndConditions == true)
				{
					isfound = CIBTermsAndConditions.GetTermsAndConditionContent();
				}
				
			}
			catch (ParseException e)
			{
				LoginUtils.setErrorMessageOnScreen(data, "ACTION_USER_LOGIN_TECHNICAL_ERROR");
				throw new GTPException("ParseException at validateTermdAndConditions", e);
			}
			
			if(isCIBTermsAndConditions == true)
			{
				if(isfound == true)
				{
					termsCondModifiedTimeStamp = new java.sql.Timestamp(CIBTermsAndConditions.getTerm_Date().getTime());
				}
				else
				{
					termsCondModifiedTimeStamp = new java.sql.Timestamp(termsCondModifiedDate.getTime());
				}
			}
			else
			{
				termsCondModifiedTimeStamp = new java.sql.Timestamp(termsCondModifiedDate.getTime());
			}
			

			if ((user.getTermsCondAcceptDate() == null)
					|| termsCondModifiedTimeStamp.after(user.getTermsCondAcceptDate()))
			{
				user.setTemp(LoginUtils.USER_MODE, myModeName());
				LoginUtils.setErrorMessageOnScreen(data, "ACCEPT_TERMS_CONDITION");
				Log.debug(getClass(), "Terms Conditions to be accepted for the user "
						+ user.getName()
							+ " - Sending it to Terms and Conditions Page.");
				return true;

			}
		}
		return false;

	}

	/**
	 * {@inheritDoc}
	 */
	public URL buildMyScreen(RunData data, StringBuilder xmlResult, HashMap dic) throws GTPException
	{
		URL stylesheet = null;
		try
		{
			populateDataForMyScreen(data, xmlResult, dic);
			stylesheet = myScreen();
		}
		catch (IOException e)
		{
			// TODO Review this
			throw new GTPException("", false, e);
		}
		return stylesheet;

	}

	/**
	 * {@inheritDoc}
	 */
	public GTPUser handleMyMode(RunData data) throws GTPException
	{

		GTPUser user = (GTPUser) data.getUser();

		if ((data.getParameters().getString("tandcflag") == null)
				|| !data.getParameters().getString("tandcflag").equals("on"))
		{

			LoginUtils.setErrorMessageOnScreen(data, "ACCEPT_TERMS_CONDITION");
			Log.debug(getClass(), "Terms Conditions to be accepted for the user "
					+ user.getName()
						+ " - Sending it to Terms and Conditions Page.");
			throw new GTPException("", false);
		}

		// terms and condition updated date from configuration
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");
		java.util.Date termsCondModifiedDate;
		try
		{
			termsCondModifiedDate = sdf.parse(Turbine.getConfiguration().getString(
					"terms_condition_date",
						"02-02-1999 00:00")
					+ ":00");
		}
		catch (ParseException e)
		{
			LoginUtils.setErrorMessageOnScreen(data, "ACCEPT_TERMS_CONDITION");
			throw new GTPException("", e);
		}
		java.sql.Timestamp termsCondModifiedTimeStamp = new java.sql.Timestamp(
				termsCondModifiedDate.getTime());

		// below code is to update the user's TermsConditionAcceptedDate
		java.sql.Timestamp termsCondAcceptedTimeStamp = new java.sql.Timestamp(
				new java.util.Date().getTime());
		termsCondAcceptedTimeStamp = termsCondModifiedTimeStamp.after(termsCondAcceptedTimeStamp) ? termsCondModifiedTimeStamp
				: termsCondAcceptedTimeStamp;

		user.setTermsCondtAcceptDate(termsCondAcceptedTimeStamp);
		// update the user so that date is update
		try
		{
			GTPSecurity.updateUser(user);
		}
		catch (UnknownEntityException e)
		{
			LoginUtils.setErrorMessageOnScreen(data, "ACCEPT_TERMS_CONDITION");
			throw new GTPException("", e);
		}
		catch (DataBackendException e)
		{
			LoginUtils.setErrorMessageOnScreen(data, "ACCEPT_TERMS_CONDITION");
			throw new GTPException("", e);
		}

		Audit.updateContext(
				data,
					getLoginTandCAcceptanceAuditContext(data),
					BusinessCodes.N019_ACKNOWLEGMENT);

		return user;
	}

	/**
	 * {@inheritDoc}
	 */
	public String myModeName()
	{
		return "accept_terms";
	}

	/**
	 * {@inheritDoc}
	 */
	public URL myScreen() throws IOException
	{
		return PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_SY_ACCEPT_TERMS_CONDITION_URL);
	}

	/**
	 * {@inheritDoc}
	 */
	public void populatePreRequisitsForMyMode(RunData data)
	{
		data.setScreen(LoginUtils.LOGIN_SCREEN_CLASS);

	}

	/**
	 * Build and returns the Auditable object with the content to be audited.
	 * 
	 * @param data
	 * @return Auditable with context
	 */
	protected Auditable getLoginTandCAcceptanceAuditContext(RunData data)
	{
		Date tandcacceptance = ((GTPUser) data.getUser()).getTermsCondAcceptDate();
		AuditItem item = new LoginAuditItem();
		item.getItem_id1().setValue(
				LoginUtils.getUserNameFromDataParameters(data) + "-" + "T&C Acceptance");
		item.getItem_id2().setValue(LoginUtils.getCompanyNameFromDataParameters(data));
		item.getType().setValue(BusinessCodes.N087_USER);
		StringBuffer buffer = new StringBuffer();
		buffer.append("login_id".toUpperCase())
				.append(": ")
				.append(item.getItem_id1().getValue())
				.append("\n");
		buffer.append("company_abbv_name".toUpperCase())
				.append(": ")
				.append(item.getItem_id2().getValue())
				.append("\n");
		buffer.append("terms_conds_accept_date".toUpperCase())
				.append(": ")
				.append(tandcacceptance)
				.append("\n");
		item.getContext().setValue(buffer.toString());
		return item;
	}

	/**
	 * Populate the required data to render the screen for this handlers's mode/state.
	 * 
	 * @param data
	 * @param xmlResult
	 * @param dic
	 */
	protected void populateDataForMyScreen(RunData data, StringBuilder xmlResult, HashMap dic)
	{

		String username = data.getUser().getName();
		String companyname = ((GTPUser) data.getUser()).getCompany_abbv_name();
		xmlResult.append("<username>").append(SecurityUtils.encodeHTML(username)).append("</username>");
		xmlResult.append("<company>").append(SecurityUtils.encodeHTML(companyname)).append("</company>");
		if(isCIBTermsAndConditions == true && isfound == true)
		{
			xmlResult.append("<cibterms>").append("true").append("</cibterms>");
			//xmlResult.append("<htmlcontent>").append(SecurityUtils.encodeHTML(CIBTermsAndConditions.getTerms_And_Condition_Content_Plain())).append("</htmlcontent>");
			xmlResult.append("<htmlcontent>").append(CIBTermsAndConditions.getTerms_And_Condition_Content()).append("</htmlcontent>");
		}
		else
		{
			xmlResult.append("<cibterms>").append("false").append("</cibterms>");
			xmlResult.append("<htmlcontent/>");
			
		}

	}

}
