package com.misys.portal.cib.common.actions;

import org.apache.turbine.util.RunData;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.util.parser.ParameterParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument;
import com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.*;
import com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType.Enum;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestDocument;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseDocument;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestDocument;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestDocument;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseDocument;
import com.cibeg.www.vasco.PartyAuthenticationAssessmentServiceStub;
import com.misys.portal.cib.common.utility.PartyAuthenticationAssessmentService11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.core.util.JetspeedResources;

public class VASCOWebServiceImpl
{
	private static final Logger LOG = LoggerFactory.getLogger(VASCOWebServiceImpl.class);
	
	org.apache.xmlbeans.SchemaType sType;

	static final String HARDTOKEN = "HARD_TOKEN";
	static final String SOFTTOKEN = "SOFT_TOKEN";
	
    static final Enum HARD_TOKEN = Enum.forString("HardToken");
    static final Enum SOFT_TOKEN = Enum.forString("SoftToken");

    private PartyAuthenticationAssessmentServiceStub vascoreg = null;
	private MsgHdrDocument msgHdrdoc = MsgHdrDocument.Factory.newInstance();
	
	private static final String URL_CONFIGURE_PARTY_AUTHENTICATION_ASSESSMENT = JetspeedResources.getString("vasco.configurepartyauthenticationassessment.url");
	private static final String URL_AUTHORIZE_PARTY_AUTHENTICATION_ASSESSMENT = JetspeedResources.getString("vasco.authorizepartyauthenticationassessment.url");
	private static final String URL_ACTIVE_PARTY_AUTHENTICATION_ASSESSMENT = JetspeedResources.getString("vasco.activatepartyauthenticationassessment.url");
	
	private static final String VASCO_DOMAIN = JetspeedResources.getString("vasco.domain.name");
	private static final String VASCO_OU = JetspeedResources.getString("vasco.ou.name");
	private static final String VASCO_SUCCESS_CODE = JetspeedResources.getString("vasco.success.code");

	private static final String VASCO_PRIMARY_KEY_WEB = "vasco_primary_key_web";
	private static final String VASCO_SERIAL_NUMBER_WEB = "vasco_serial_number_web";
	private static final String VASCO_MOBILE_NUMBER_WEB = "vasco_mobile_number_web";
	private static final String VASCO_OTP_WEB = "vasco_OTP_web";
	private static final String VASCO_ACCOUNT_NAME_WEB = "vasco_account_name_web";
	private static final String VASCO_FINGER_PRINT_WEB = "vasco_finger_print_web";
	private static final String VASCO_TOKEN_WEB = "vasco_token_web";
	private static final String VASCO_REG_STEP = "vascoregstep";
	private static final String VASCO_REG_STEP_ONE = "one";
	private static final String VASCO_REG_STEP_TWO = "two";
	
	public boolean CallRegistrationStep(RunData data) throws Exception
	{
		
		WebServiceUtil.fillMsgHeader(msgHdrdoc);
		ParameterParser params = data.getParameters();
		String vascoprimarykey = params.getString(VASCO_PRIMARY_KEY_WEB);
		String vascoserialno = params.getString(VASCO_SERIAL_NUMBER_WEB);
		String vascomobileno = params.getString(VASCO_MOBILE_NUMBER_WEB);
		String vascootp = params.getString(VASCO_OTP_WEB);
		String vascoaccountname = params.getString(VASCO_ACCOUNT_NAME_WEB);
		String vascofingerprint = params.getString(VASCO_FINGER_PRINT_WEB);
		String vascotoken = params.getString(VASCO_TOKEN_WEB);
		String vascoregstep = params.getString(VASCO_REG_STEP);
		
		boolean isOK = false;

		try
		{
			if (vascoregstep.equals(VASCO_REG_STEP_ONE))
			{
				
				///Call VASCO WEB Service Here (call the 'configurepartyauthenticationassessment' service)
				
				vascoreg = new PartyAuthenticationAssessmentService11(URL_CONFIGURE_PARTY_AUTHENTICATION_ASSESSMENT);
				ConfigurePartyAuthenticationAssessmentRequestDocument confiPartyAuthAssReqDoc = ConfigurePartyAuthenticationAssessmentRequestDocument.Factory.newInstance();
				ConfigurePartyAuthenticationAssessmentResponseDocument confiPartyAuthAssResDoc = ConfigurePartyAuthenticationAssessmentResponseDocument.Factory.newInstance();
				ConfigurePartyAuthenticationAssessmentRequestType confiPartyReqType = ConfigurePartyAuthenticationAssessmentRequestType.Factory.newInstance();
				ConfigurePartyAuthenticationAssessmentResponseType confiPartyResType = ConfigurePartyAuthenticationAssessmentResponseType.Factory.newInstance();
				PersonDataTyp persondata = PersonDataTyp.Factory.newInstance();
				ContactTyp contact = ContactTyp.Factory.newInstance();
				
				confiPartyReqType.setPartyID(vascoprimarykey);
				if (StringUtils.isNotEmpty(vascoserialno))
					confiPartyReqType.setSerialNumber(vascoserialno);
				
				if(vascotoken.equals(HARDTOKEN))
				{
					confiPartyReqType.setTokenType(HARD_TOKEN);
				}
				else if(vascotoken.equals(SOFTTOKEN))
				{
					confiPartyReqType.setTokenType(SOFT_TOKEN);
				}
				
				if (StringUtils.isNotEmpty(vascomobileno))
					contact.setMobile(vascomobileno);

				if (!contact.isNil())
					persondata.setContact(contact);
				
				if (!persondata.isNil())
					confiPartyReqType.setPersonData(persondata);
				
				if (StringUtils.isNotEmpty(vascootp))
					confiPartyReqType.setSubjectPassCode(vascootp);
				
				//confiPartyReqType.setSubjectPswd("");
				
				confiPartyAuthAssReqDoc.setConfigurePartyAuthenticationAssessmentRequest(confiPartyReqType);
				com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO Request Step One For Registration of VASCO TOKEN " + vascotoken + "\n" + confiPartyAuthAssReqDoc.toString());
				WebServiceUtil.fillMsgHeader(msgHdrdoc);
				try
				{
					confiPartyAuthAssResDoc = vascoreg.configurepartyauthenticationassessment(confiPartyAuthAssReqDoc, msgHdrdoc);
					confiPartyResType = confiPartyAuthAssResDoc.getConfigurePartyAuthenticationAssessmentResponse();
					com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO Response Step One For Registration of VASCO TOKEN " + vascotoken + "\n" + confiPartyAuthAssResDoc.toString());
					if (confiPartyResType.getStatus().getStatusCode().equals(VASCO_SUCCESS_CODE))
					{
						isOK = true;
					}
				}
				catch(org.apache.axis2.AxisFault ex)
				{
					com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "AxisFault: "+ ex.toString());
					
					if(JetspeedResources.getString("vasco_error_code_trusted", "E091109309").equalsIgnoreCase(ex.getFaultCode().toString()))
					{
						com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "Registration Step One for VASCO TOKEN " + vascotoken + "\n" + " Token is already registered, continue to step 2");
						isOK = true;
					}
					else
					{
						com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail On Step One for VASCO TOKEN " + vascotoken + "\n" + ex.getMessage().toString() + "\n" + ex.getFaultCode().toString());
						isOK = false;
					}
				}
								
			}
			else if (vascoregstep.equals(VASCO_REG_STEP_TWO))
			{
				if (vascotoken.equals(HARDTOKEN))
				{
					///Call VASCO WEB Service Here
					///if Hard Token then call 'authorizepartyauthenticationassessment' services

					vascoreg = new PartyAuthenticationAssessmentService11(URL_AUTHORIZE_PARTY_AUTHENTICATION_ASSESSMENT);
					AuthorizePartyAuthenticationAssessmentRequestDocument authPartyAuthAssReqDoc = AuthorizePartyAuthenticationAssessmentRequestDocument.Factory.newInstance();
					AuthorizePartyAuthenticationAssessmentResponseDocument authPartyAuthAssResDoc = AuthorizePartyAuthenticationAssessmentResponseDocument.Factory.newInstance();
					AuthorizePartyAuthenticationAssessmentRequestType authReqType = AuthorizePartyAuthenticationAssessmentRequestType.Factory.newInstance();
					AuthorizePartyAuthenticationAssessmentResponseType authResType = AuthorizePartyAuthenticationAssessmentResponseType.Factory.newInstance();
					PersonDataTyp persondata = PersonDataTyp.Factory.newInstance();
					ContactTyp contact = ContactTyp.Factory.newInstance();
					
					authReqType.setPrimaryPartyID(vascoprimarykey);
					authReqType.setDOMAIN(VASCO_DOMAIN);
					authReqType.setOU(VASCO_OU);
					authReqType.setChannelPartyID(vascoaccountname);
					authReqType.setSubjectPassCode(vascootp);

					contact.setMobile(vascomobileno);
					persondata.setContact(contact);
					authReqType.setPersonalData(persondata);
					
					authPartyAuthAssReqDoc.setAuthorizePartyAuthenticationAssessmentRequest(authReqType);
					com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "Re VASCO Request of Step Two For Registration of VASCO TOKEN " + vascotoken + "\n" + authPartyAuthAssReqDoc.toString());
					WebServiceUtil.fillMsgHeader(msgHdrdoc);
					try
					{
						authPartyAuthAssResDoc = vascoreg.authorizepartyauthenticationassessment(authPartyAuthAssReqDoc, msgHdrdoc);
						authResType = authPartyAuthAssResDoc.getAuthorizePartyAuthenticationAssessmentResponse();
						com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO Response of Step Two For Registration of VASCO TOKEN " + vascotoken + "\n" + authPartyAuthAssResDoc.toString());
						if (authResType.getStatus().getStatusCode().equals(VASCO_SUCCESS_CODE))
						{
							isOK = true;
						}
					}
					catch(org.apache.axis2.AxisFault ex)
					{
						if(VASCO_SUCCESS_CODE.equalsIgnoreCase(ex.getFaultCode().toString()))
						{
							com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "Registration Step Two for VASCO TOKEN " + vascotoken + "\nSuccessful operation");
							isOK = true;						
						}
						else
						{
							com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail on Step Two for VASCO TOKEN " + vascotoken + "\n" + ex.getMessage().toString());
							isOK = false;						
							
						}
						
					}
					catch(Exception ex)
					{
						//TODO : change the logic after ESB fix the issue
						com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail on Step Two for VASCO TOKEN " + vascotoken + "\n" + ex.getMessage().toString());
						isOK = false;						
						
					}
					
	
				}
				else
				{
					///Call VASCO WEB Service Here
					///if Sfot Token then call 'activatepartyauthenticationassessment' service
	
					vascoreg = new PartyAuthenticationAssessmentService11(URL_ACTIVE_PARTY_AUTHENTICATION_ASSESSMENT);
					ActivatePartyAuthenticationAssessmentRequestDocument activPartyAuthAssReqDoc = ActivatePartyAuthenticationAssessmentRequestDocument.Factory.newInstance();
					ActivatePartyAuthenticationAssessmentResponseDocument activPartyAuthAssResDoc = ActivatePartyAuthenticationAssessmentResponseDocument.Factory.newInstance();
					ActivatePartyAuthenticationAssessmentRequestType activReqType = ActivatePartyAuthenticationAssessmentRequestType.Factory.newInstance();
					ActivatePartyAuthenticationAssessmentResponseType activResType = ActivatePartyAuthenticationAssessmentResponseType.Factory.newInstance();
					
					activReqType.setPartyId(vascoprimarykey);
					activReqType.setDERIVATIONCODE(vascofingerprint);
					//activReqType.setDomain("FBCC");
					//activReqType.setOU("Corporate");
					
					activPartyAuthAssReqDoc.setActivatePartyAuthenticationAssessmentRequest(activReqType);
					com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO Request of Step Two For Registration of VASCO TOKEN " + vascotoken + "\n" + activPartyAuthAssReqDoc.toString());
					WebServiceUtil.fillMsgHeader(msgHdrdoc);
					try
					{
						activPartyAuthAssResDoc = vascoreg.activatepartyauthenticationassessment(activPartyAuthAssReqDoc, msgHdrdoc);
						activResType = activPartyAuthAssResDoc.getActivatePartyAuthenticationAssessmentResponse();
						com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO Response of Step Two For Registration of VASCO TOKEN " + vascotoken + "\n" + activPartyAuthAssResDoc.toString());
						if (activResType.getStatus().getStatusCode().equals(VASCO_SUCCESS_CODE))
						{
							isOK = true;
						}
					}
					catch(Exception ex)
					{
						com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail On Step Two for VASCO TOKEN " + vascotoken + "\n" + ex.getMessage().toString());
						isOK = false;						
					}
					
	
				}
			}
			else
			{
				///Vasco Third Step
				///Call VASCO WEB Service Here
				///if Hard Token then call 'authorizepartyauthenticationassessment' services

				vascoreg = new PartyAuthenticationAssessmentService11(URL_AUTHORIZE_PARTY_AUTHENTICATION_ASSESSMENT);
				AuthorizePartyAuthenticationAssessmentRequestDocument authPartyAuthAssReqDoc = AuthorizePartyAuthenticationAssessmentRequestDocument.Factory.newInstance();
				AuthorizePartyAuthenticationAssessmentResponseDocument authPartyAuthAssResDoc = AuthorizePartyAuthenticationAssessmentResponseDocument.Factory.newInstance();
				AuthorizePartyAuthenticationAssessmentRequestType authReqType = AuthorizePartyAuthenticationAssessmentRequestType.Factory.newInstance();
				AuthorizePartyAuthenticationAssessmentResponseType authResType = AuthorizePartyAuthenticationAssessmentResponseType.Factory.newInstance();
				PersonDataTyp persondata = PersonDataTyp.Factory.newInstance();
				ContactTyp contact = ContactTyp.Factory.newInstance();
				
				authReqType.setPrimaryPartyID(vascoprimarykey);
				authReqType.setDOMAIN(VASCO_DOMAIN);
				authReqType.setOU(VASCO_OU);
				authReqType.setChannelPartyID(vascoaccountname);
				authReqType.setSubjectPassCode(vascootp);

				contact.setMobile(vascomobileno);
				persondata.setContact(contact);
				authReqType.setPersonalData(persondata);
				
				authPartyAuthAssReqDoc.setAuthorizePartyAuthenticationAssessmentRequest(authReqType);
				com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "Re VASCO Request of Step Two For Registration of VASCO TOKEN " + vascotoken + "\n" + authPartyAuthAssReqDoc.toString());
				WebServiceUtil.fillMsgHeader(msgHdrdoc);
				try
				{
					authPartyAuthAssResDoc = vascoreg.authorizepartyauthenticationassessment(authPartyAuthAssReqDoc, msgHdrdoc);
					authResType = authPartyAuthAssResDoc.getAuthorizePartyAuthenticationAssessmentResponse();
					com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO Response of Step Two For Registration of VASCO TOKEN " + vascotoken + "\n" + authPartyAuthAssResDoc.toString());
					if (authResType.getStatus().getStatusCode().equals(VASCO_SUCCESS_CODE))
					{
						isOK = true;
					}
				}
				catch(org.apache.axis2.AxisFault ex)
				{
					if(VASCO_SUCCESS_CODE.equalsIgnoreCase(ex.getFaultCode().toString()))
					{
						com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "Registration Step Two for VASCO TOKEN " + vascotoken + "\nSuccessful operation");
						isOK = true;						
					}
					else
					{
						com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail on Step Two for VASCO TOKEN " + vascotoken + "\n" + ex.getMessage().toString());
						isOK = false;						
						
					}
					
				}
				catch(Exception ex)
				{
					//TODO : change the logic after ESB fix the issue
					com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail on Step Two for VASCO TOKEN " + vascotoken + "\n" + ex.getMessage().toString());
					isOK = false;						
					
				}
				

			}

		}
		catch(Exception ex)
		{
			com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "Response from VASCOWebServiceImpl - Start");
			com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "Error on VASCOO Registrasiont Step \n" + ex.getMessage());
			com.misys.portal.common.tracer.Log.error(VASCOWebServiceImpl.class, "Response from VASCOWebServiceImpl - End");
			isOK = false;
		}
		
		return isOK;
		
		
	}

}
