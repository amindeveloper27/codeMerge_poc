package com.misys.portal.common.screens;

// * * Copyright (c) 1998 The Java Apache Project.  All rights reserved. * * Redistribution and use in source and binary forms, with or without * modification, are permitted provided that the following conditions * are met: * * 1. Redistributions of source code must retain the above copyright *    notice, this list of conditions and the following disclaimer. * * 2. Redistributions in binary form must reproduce the above copyright *    notice, this list of conditions and the following disclaimer in *    the documentation and/or other materials provided with the *    distribution. * * 3. Every modification must be notified to the Java Apache Project *    and redistribution of the modified code without prior notification *    is not permitted in any form. * * 4. All advertising materials mentioning features or use of this *    software must display the following acknowledgment: *    "This product includes software developed by the Java Apache Project *    (http://java.apache.org/)." * * 5. The names "Jetspeed", "Apache Jetspeed" and "Apache Jetspeed *    Project" must not be used to endorse or promote products *    derived from this software without prior written permission. * * 6. Redistributions of any form whatsoever must retain the following *    acknowledgment: *    "This product includes software developed by the Java Apache Project *    (http://java.apache.org/)." * * THIS SOFTWARE IS PROVIDED BY THE JAVA APACHE PROJECT "AS IS" AND ANY * EXPRESSED OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR * PURPOSE ARE DISCLAIMED.  IN NO EVENT SHALL THE JAVA APACHE PROJECT OR * ITS CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, * SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT * NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) * HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, * STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED * OF THE POSSIBILITY OF SUCH DAMAGE. * * License version 1.0 *  java stuff
import java.io.IOException;
import java.io.StringWriter;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.html.Comment;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.H1;
import org.apache.turbine.Turbine;
import org.apache.turbine.modules.Screen;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.client.util.builder.SSORequestParameter;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tools.RelativeURI;
import com.misys.portal.common.tools.UXUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.portal.Portlet;
import com.misys.portal.core.portal.factory.PortletFactory;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;

public class ClientGTPHome extends Screen
{

	private static final String HOME_MESSAGE = "homeMessage";

	private static final Logger LOG = LoggerFactory.getLogger(ClientGTPHome.class);

	private static final String REDIRECTED = "redirected";

	protected static final String USER_THEME_KEY = "theme_key";		
	
	public static final String SSO_LOGIN_ENABLE = "true";

	/**
	 * @author <a href="mailto:burton@apache.org">Kevin A. Burton</a>
	 * @version $Id: GTPHome.java,v 1.2 2011-06-01 14:32:19 mm Exp $
	 * @throws GTPException 
	 */
	@Override
	public ConcreteElement doBuild(RunData data) throws GTPException
	{
		Div root = new Div();
		if (data.getParameters().getBoolean("classicUXHome"))
		{
			data.getSession().setAttribute(REDIRECTED, true);
		}
		if(DefaultResourceProvider.ANGULAR_HOMEPAGE) {
			root.addElement(UXUtils.setAngularConfig(data));
		}

		GTPUser user = (GTPUser) data.getUser();
		String dojoAngularLang = user.getLanguage() != null ? user.getLanguage() : "";
		if (isAngularHome(user, data))
		{
			String subDomainThemeFolder = UXUtils.getSubdomianCssThemeFolder(data, user);
			root.setID("layoutRootDiv");
			root.addElement(UXUtils.buildAngularHomeHtml(data, subDomainThemeFolder, dojoAngularLang, true));
			return root;
		}
		if (Boolean.TRUE.equals(data.getSession().getAttribute(REDIRECTED)))
		{
			String language = user.getLanguage();
			data.setTitle(Localization.getGTPString(language, "MAIN_TITLE"));
			root.addAttribute("class", "maincontent homepage");
			if (DefaultResourceProvider.ACCESSIBILITY_ENABLED)
			{
				root.setElementType("main");
				H1 dummyH1 = new H1();
				dummyH1.setClass("sr-only");
				dummyH1.setTagText(Localization.getGTPString(language, "HOME"));
				root.addElement(dummyH1);
			}
			try
			{
				Portlet portlet = PortletFactory.getPortlets(user, data);
				if (portlet != null)
				{
					/*
					 * Check if any error/message that needs to be displayed on homescreen exists in
					 * Session Copy the error message into the RunData message attribute
					 */
					if (data.getSession().getAttribute(HOME_MESSAGE) != null)
					{
						data.setMessage((String) data.getSession().getAttribute(HOME_MESSAGE));
						data.getSession().removeAttribute(HOME_MESSAGE);
					}
					if (data.getParameters().getBoolean("classicUXHome") || !DefaultResourceProvider.ANGULAR_HOMEPAGE) {
						root.addElement(portlet.getContent(data));
					}
				}
				else
				{
					String message = Localization
							.getGTPString(user.getLanguage(), "ERROR_MSG_MISSING_PSML_ENTRY");
					data.setMessage(message);
					setDataWithEmptyUser(data);
				}
			}
			catch (Exception e)
			{
				StringWriter ostr = new StringWriter();
				LOG.error("Exception caught in Class - GTPHome, Method - doBuild()", e);
				root.addElement(ostr.toString());
			}

			root.addElement(new Comment("END GTP ROOT DOCUMENT"));
		}
		else
		{
			redirectToHome(data);
		}
		return root;
	}
	
	public void redirectToHome(RunData data) {
		// MPS-20104: Login Info Cached In Memory
		HttpServletResponse response = data.getResponse();
		String screen = Turbine.getConfiguration().getString("screen.homepage");
		//Redirect to classicUXHome URL
		String url = null;
		StringBuilder redirectURL = null;
		if(isClassicUXHomeURLToRedirect(data)) {
			redirectURL = new StringBuilder(EngineContext.getContextPath())
					.append(EngineContext.getServletPath())
					.append("/screen").append("?").append("classicUXHome=true");
			data.getSession().setAttribute("classicUXHome", true);
			url = redirectURL.toString();
		} else {
			url = new RelativeURI(data, screen, true).getAbsoluteLink();
		}
		// Hardcode url to https when using SSL
		if (JetspeedResources.getBoolean("client.to.portal.ssl.enable", false))
		{
			url = url.replaceFirst("http:", "https:");
		}
		try
		{
			data.getSession().setAttribute(REDIRECTED, true);
			/*
			 * If any error/message is to be displayed on the home screen, it will be lost because of
			 * redirect Hence copying the error/message to a session attribute
			 */
			if (data.getMessage() != null)
			{
				data.getSession().setAttribute(HOME_MESSAGE, data.getMessage());
			}
			response.sendRedirect(url);
		}
		catch (IOException e)
		{
			LOG.error("Error while re-directing to Home Page", e);
		}
	}
	
	private boolean isClassicUXHomeURLToRedirect(RunData data) {
		GTPCompany company = null;
		boolean classicUXHomeCorporateCheck = false;
		boolean classicUXHome =false;
		if(data.getUser()!=null && JetspeedResources.getString(ClientConstants.SSO_LOGIN_ENABLE).equals(SSO_LOGIN_ENABLE)) {
			SSORequestParameter param = new SSORequestParameter(data);
			try {
				company = GTPSecurity.getCompany(param.Get_Company_Abbv_Name());
				
				GTPUser gtpUser = (GTPUser) data.getUser();
				String dashboardScreenType = company.getDashboard_screen_type();
				if (BusinessCodes.N010_CUSTOMER.equalsIgnoreCase(gtpUser.getCompanyType())
						&& (!DefaultResourceProvider.ENABLE_UXADDON
							||	(StringUtils.isBlank(dashboardScreenType)
									|| (StringUtils.isNotBlank(dashboardScreenType)
											&& BusinessCodes.N446_CLASSIC_UX_DASHBOARD
													.equalsIgnoreCase(dashboardScreenType)))))
					{
						classicUXHomeCorporateCheck = true;
					}
					if (BusinessCodes.N010_BANK.equalsIgnoreCase(gtpUser.getCompanyType())
							|| BusinessCodes.N010_BANK_GROUP.equalsIgnoreCase(gtpUser.getCompanyType())
								|| classicUXHomeCorporateCheck)
					{
						classicUXHome = true;
					}
					return classicUXHome;
			} catch (CompanyNotFoundException e) {
				e.printStackTrace();
			} catch (GTPException e) {
				e.printStackTrace();
			}
		}
		return classicUXHome;
	}

	/**
	 * @param user
	 * @param data
	 * @return
	 */
	private boolean isAngularHome(GTPUser user, RunData data) {
		boolean classicUXHomeCorporateCheck = false;
		GTPCompany company = null;
		boolean classicUXHome = false; 
		try {
			company = GTPSecurity.getCompany(user.getCompany());
			String dashboardScreenType = company.getDashboard_screen_type();
			if (BusinessCodes.N010_CUSTOMER.equalsIgnoreCase(user.getCompanyType())
					&& (StringUtils.isBlank(dashboardScreenType) || (StringUtils.isNotBlank(dashboardScreenType)
							&& BusinessCodes.N446_CLASSIC_UX_DASHBOARD.equalsIgnoreCase(dashboardScreenType)))) {
				classicUXHomeCorporateCheck = true;
			}
			if (BusinessCodes.N010_BANK.equalsIgnoreCase(user.getCompanyType())
					|| BusinessCodes.N010_BANK_GROUP.equalsIgnoreCase(user.getCompanyType())
					|| classicUXHomeCorporateCheck) {
				classicUXHome = true;
			}
		} catch (CompanyNotFoundException e1) {
			LOG.error("Exception caught in Class - GTPHome, Method - doBuild() - Company not found", e1);
		} catch (GTPException e1) {
			LOG.error("Exception caught in Class - GTPHome, Method - doBuild()", e1);
		}
		return DefaultResourceProvider.ANGULAR_HOMEPAGE
				&& DefaultResourceProvider.ENABLE_UXADDON
				&& !data.getParameters().getBoolean("classicUXHome")
				&& !classicUXHome || Boolean.TRUE.equals(data.getSession().getAttribute(Utils.INSIGHTS_PAGE));
	}
	
	/**
	 * @param data
	 */
	private void setDataWithEmptyUser(RunData data) {

		String companyname = data.getParameters().getString("company", "");
		GTPCompany company = null;
		// Retrieve an anonymous user.
		GTPUser emptyUser;
		try
		{
			emptyUser = GTPSecurity.getAnonymousUser();
			company = GTPSecurity.getCompany(companyname);
			// Affect the company, if the specified company has been found
			if (company != null)
			{
				emptyUser.setCompanyId(company.getIdAsInt());
				emptyUser.setCompany_abbv_name(company.getAbbv_name());
			}
			data.setUser(emptyUser);
			data.setScreen(Turbine.getConfiguration().getString("screen.login"));
		}
		catch (Exception e)
		{
			LOG.error("Error while Login", e);
		}		
	}
	
}
