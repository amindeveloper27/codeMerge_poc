package com.misys.portal.client.common.services;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.opensaml.DefaultBootstrap;
import org.opensaml.saml2.core.Assertion;
import org.opensaml.saml2.core.Attribute;
import org.opensaml.saml2.core.Response;
import org.opensaml.xml.ConfigurationException;
import org.opensaml.xml.XMLObject;
import org.opensaml.xml.io.Unmarshaller;
import org.opensaml.xml.io.UnmarshallerFactory;
import org.opensaml.xml.io.UnmarshallingException;
import org.opensaml.xml.parse.BasicParserPool;
import org.opensaml.xml.parse.XMLParserException;
import org.opensaml.xml.security.x509.BasicX509Credential;
import org.opensaml.xml.signature.Signature;
import org.opensaml.xml.signature.SignatureValidator;
import org.opensaml.xml.validation.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.misys.portal.cib.common.actions.GetCustomerList;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.client.util.builder.SSORequestParameter;
import com.misys.portal.common.actions.SSOSessionValidator;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.product.util.CustomerReference;
import com.misys.portal.product.util.CustomerReferenceSet;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.customerreference.CustomerReferenceDetails;
public class ISAMUserAuthenticationServiceImpl extends TurbineBaseService
		implements SSOUserAuthenticationService 
{
 
	private static final Logger LOG = LoggerFactory.getLogger(ISAMUserAuthenticationServiceImpl.class);
			
	public GTPUser authenticateSSORequest(RunData data) throws GTPException {
			try {
				return	processISAMAssertion(data);
			} catch (GTPException e) {
				throw new GTPException(data, "Failed to Process ISAM Message", e);
			}
	}
	protected static final String LOGOUT_TIME = "logout_time";
	public static Date revertDateFormat(String inputDate) throws ParseException
	{
		Date dt = null;
		if (!StringUtils.isEmpty(inputDate))
		{
			SimpleDateFormat tmaDateTimeFormat = new SimpleDateFormat(Localization.getString(
					"en",
					"TIMEZONE_DATE_TIME_FORMAT").trim());
			

			try
			{
				dt = tmaDateTimeFormat.parse(inputDate);
			}
			catch (ParseException pe)
			{
				String inputFormat = "yyyy-MM-dd";
				tmaDateTimeFormat = new SimpleDateFormat(inputFormat);
				dt = tmaDateTimeFormat.parse(inputDate);
			}
		}
		return dt;
	}
	private GTPUser processISAMAssertion(RunData data) throws GTPException {
		try
		{
			LOG.info("Validate User and Company for SSO Login");

			SSORequestParameter ssoReqparm = new SSORequestParameter(data);
			String userNametmp = ssoReqparm.Get_User_ID(); //data.getParameters().get("UserId");
			String userName;
			if(userNametmp.contains("."))
			{
				userName = userNametmp.substring(userNametmp.indexOf('.')+1);
			}
			else
			{
				userName = userNametmp;
			}
			String CompayAbbvName = ssoReqparm.Get_Company_Abbv_Name(); //data.getParameters().get("CompanyId");
			LOG.info("Company + Username:" + CompayAbbvName + "+" + userName);
			GTPCompany company = null;
			GTPUser user = null;
			//company = GTPSecurity.getCompany(Integer.parseInt(CompayAbbvName));
			company = GTPSecurity.getCompany(CompayAbbvName);
			user = GTPSecurity.getUser(userName, company);
			
			String lastLogouttime = (String) user.getPerm(LOGOUT_TIME);
			boolean isLoginTooClose = false;
			try {
				Date lastlogoutDate = revertDateFormat(lastLogouttime);
				if(lastlogoutDate != null)
				{
					Date currentTime = new Date();
					
					isLoginTooClose = (currentTime.getTime() - lastlogoutDate.getTime() < 3000)? true: false;
					
					if(isLoginTooClose )
					{
						user = null;
					}
				}else
				{
					LOG.info("Can not find last logout info of this user, assume logout login time gap checking as false, procee for other checking");
				}
			} catch (ParseException e) {
				LOG.error("Exception when calculate the Last Logout timestampe.");
				
			}
			if(isLoginTooClose )
			{
				LOG.info( "processISAMAssertion - Login Logout too close");

			}else if (user == null)
			{
				LOG.info( "processISAMAssertion - User not Exists");
			}
			LOG.info(" End Validate User and Company for SSO Login");
			return user;
		}
		catch (DataBackendException e)
		{
			throw new GTPException(data, "Invalid ISAM Request", e);
		}
		catch (UnknownEntityException e) 
		{
			throw new GTPException(data, "Invalid ISAM Request", e);
		}
	}
}