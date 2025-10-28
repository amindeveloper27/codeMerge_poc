package com.misys.portal.client.security.authentication;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument;
import com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType;
import com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType;
import com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestDocument;
import com.cibeg.www.esb.financial.services.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseDocument;
import com.cibeg.www.vasco.PartyAuthenticationAssessmentServiceStub;
import com.misys.portal.cib.common.actions.VASCOWebServiceImpl;
import com.misys.portal.cib.common.utility.PartyAuthenticationAssessmentService11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.product.util.ProductFile;
import com.misys.portal.product.util.TemplateFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.security.db.ExtendableGTPUserImpl;
import com.misys.portal.services.security.authentication.AuthenticationException;
import com.misys.portal.services.security.authentication.Credentials;
import com.misys.portal.services.security.authentication.GTPAuthentication;
import com.misys.portal.services.security.authentication.GTPAuthenticationService;
import com.misys.portal.services.security.authentication.GTPBaseAuthenticationService;

public class VASCOAuthenticationService extends GTPBaseAuthenticationService
{
	private static final Logger LOG = LoggerFactory.getLogger(VASCOAuthenticationService.class);
			
    private PartyAuthenticationAssessmentServiceStub vascoOTP = null;
	private MsgHdrDocument msgHdrdoc = MsgHdrDocument.Factory.newInstance();
	
	private static final String URL_EVALUATE_PARTY_AUTHENTICATION_ASSESSMENT = JetspeedResources.getString("vasco.evaluatepartyauthenticationassessment.url");
	
	private static final String VASCO_DOMAIN = JetspeedResources.getString("vasco.domain.name");
	private static final String VASCO_OU = JetspeedResources.getString("vasco.ou.name");
	private static final String HARDTOKEN = "HARD_TOKEN";
	private static final String SOFTTOKEN = "SOFT_TOKEN";
	private static final String VASCO_SUCCESS_CODE = JetspeedResources.getString("vasco.success.code");
    private static final String VASCO_PRIMARY_KEY = "vasco_primary_key";
    private static final String VASCO_ACCOUNT_NAME = "vasco_account_name";
    private static final String REAUTH_OPERATION = "reauth_operation";
    private static final String GET_REAUTH_DIALOG = "GET_REAUTH_DIALOG";
    private static final String REAUTH_PASSWORD = "reauth_password";
    private static final String REAUTH_OTP_RESPONSE = "reauth_otp_response";
    private static final String REAUTH_E2EE_PUBKEY = "reauth_e2ee_pubkey";
    private static final String REAUTH_E2EE_SERVER_RANDOM = "reauth_e2ee_server_random";
    private static final String REAUTH_E2EE_PKI = "reauth_e2ee_pki";
    
    public String getReauthScreenXML(RunData data) throws GTPException
    {
        String responseXML = null;

        try
        {
            //vascoOTP = new PartyAuthenticationAssessmentServiceStub();
    		//WebServiceUtil.fillMsgHeader(msgHdrdoc);

    		String reauthOperation = data.getParameters().getString(REAUTH_OPERATION);
            if ((reauthOperation != null) && reauthOperation.equals(GET_REAUTH_DIALOG))
            {
                responseXML = "<reauthentication></reauthentication>";
            }
            else
            {
                responseXML = "<root></root>";
                GTPUser user = (GTPUser) data.getUser();
                String language = user.getLanguage();

                try
                {
                	Random rand = new Random();
                    int num = rand.nextInt(999999);

                	//END Call VASCO Reauthentication Service for Send OTP to Customer
                    Object[] args = { num };
                    LOG.debug("Request Sent successfully ");
                }
                catch (Exception mex)
                {
                	LOG.error("Error while trying to send VASCO Request for OTP",
                                mex);
                }
            }
        }
        catch (Exception e)
        {
        	LOG.error("VASCOAuthenticationService -> Error in ReAuthentication XML building",
                        e);
        }
        return responseXML;
    }
    public Credentials getReAuthCredentials(RunData data) throws GTPException
    {
        Hashtable<String, String> credentials = buildCredentials(data);
        for (Iterator ite = data.getParameters().keySet().iterator(); ite.hasNext();)
        {
            String key = ite.next().toString();
            credentials.put(key, data.getParameters().getObject(key).toString());
        }
        return new Credentials(credentials);
    }
    public Credentials getReAuthCredentials(RunData data, ProductFile productFile) throws GTPException
    {
        TransactionProductFile file;
        if (productFile instanceof TransactionProductFile)
        {
            file = (TransactionProductFile) productFile;
            LOG.debug("tnxid " + file.getTnx_id().getValue());
        }
        Hashtable<String, String> credentials = new Hashtable<String, String>();
        credentials.put(
                REAUTH_PASSWORD,
                    null == data.getParameters().getString(REAUTH_OTP_RESPONSE) ? ""
                            : data.getParameters().getString(REAUTH_OTP_RESPONSE));
        return new Credentials(credentials);
    }
    public Credentials getReAuthCredentials(RunData data, TemplateFile templateFile) throws GTPException
    {
        return initCredentials(templateFile.getTemplate().getObjectData().getFieldsCollector());
    }
    private Credentials initCredentials(Hashtable<String, BulkField> map)
    {
        final Hashtable<String, String> credentials = new Hashtable<String, String>();
        for (Iterator ite = map.keySet().iterator(); ite.hasNext();)
        {
            String name = ite.next().toString();
            String value = map.get(name).getStringValue();
            if (value != null)
            {
                credentials.put(name, value);
            }
        }
        return new Credentials(credentials);
    }
    public Credentials getReAuthCredentials(RunData data, List<TransactionProductFile> tnxFileList)
            throws GTPException
    {
        Hashtable<String, String> credentials = buildCredentials(data);
        return new Credentials(credentials);
    }
    public Credentials getReAuthCredentials(RunData data, BulkObject bulkObject) throws GTPException
    {
        Hashtable<String, String> credentials = buildCredentials(data);
        return new Credentials(credentials);
    }
    private Hashtable<String, String> buildCredentials(RunData data)
    {
        Hashtable<String, String> credentials = new Hashtable<String, String>();
        credentials.put(
                REAUTH_PASSWORD,
                    null == data.getParameters().getString(REAUTH_OTP_RESPONSE) ? ""
                            : data.getParameters().getString(REAUTH_OTP_RESPONSE));
        credentials.put(
                REAUTH_OTP_RESPONSE,
                    null == data.getParameters().getString(REAUTH_OTP_RESPONSE) ? ""
                            : data.getParameters().getString(REAUTH_OTP_RESPONSE));
        credentials.put(
                REAUTH_E2EE_PUBKEY,
                    null == data.getParameters().getString(REAUTH_E2EE_PUBKEY) ? ""
                            : data.getParameters().getString(REAUTH_E2EE_PUBKEY));
        credentials.put(
                REAUTH_E2EE_SERVER_RANDOM,
                    null == data.getParameters().getString(REAUTH_E2EE_SERVER_RANDOM) ? ""
                            : data.getParameters().getString(REAUTH_E2EE_SERVER_RANDOM));
        credentials.put(
                REAUTH_E2EE_PKI,
                    null == data.getParameters().getString(REAUTH_E2EE_PKI) ? ""
                            : data.getParameters().getString(REAUTH_E2EE_PKI));
        return credentials;
    }
    @Override
    public GTPAuthentication reauthenticate(RunData data, GTPUser user, Credentials credentials,
            String reareAuthTypeuthType) throws AuthenticationException, GTPException
    {

    	GTPAuthentication reauthentication = null;
        Integer otpuser = null;
        String otpfromuser = null;
        if (DefaultResourceProvider.ENABLE_CLIENT_SIDE_ENCRYPTION)
        {
        	otpfromuser = Crypto.decryptKeys(data,credentials.getCredential(REAUTH_PASSWORD),user.getLanguage());
        }
        else
        {
        	otpfromuser = credentials.getCredential(REAUTH_PASSWORD);
        }
        
        try{
        	ExtendableGTPUserImpl userext = (ExtendableGTPUserImpl)data.getUser();
        	vascoOTP = new PartyAuthenticationAssessmentService11(URL_EVALUATE_PARTY_AUTHENTICATION_ASSESSMENT);
        	WebServiceUtil.fillMsgHeader(msgHdrdoc);
        	otpuser = new Integer(otpfromuser);

        	SecTokenLoginTyp secTokenLogin = SecTokenLoginTyp.Factory.newInstance();
        	EvaluatePartyAuthenticationAssessmentRequestDocument evaluatePartyAuthAssReqDoc = EvaluatePartyAuthenticationAssessmentRequestDocument.Factory.newInstance();
        	EvaluatePartyAuthenticationAssessmentResponseDocument evaluatePartyAuthAssResDoc = EvaluatePartyAuthenticationAssessmentResponseDocument.Factory.newInstance();
        	EvaluatePartyAuthenticationAssessmentRequestType evaluateReqType = EvaluatePartyAuthenticationAssessmentRequestType.Factory.newInstance();
        	EvaluatePartyAuthenticationAssessmentResponseType evaluateResType = EvaluatePartyAuthenticationAssessmentResponseType.Factory.newInstance();

        	if(user.getReauthMode().equals(HARDTOKEN))
        	{
        		//secTokenLogin.setPartyID(user.getCompany_abbv_name().toString()+"."+user.getName().toString());
        		secTokenLogin.setPartyID(userext.getObjectData().getField(VASCO_ACCOUNT_NAME).getValue().toString());
        	}
        	else
        	{
        		secTokenLogin.setPartyID(userext.getObjectData().getField(VASCO_PRIMARY_KEY).getValue().toString());
        	}
        	secTokenLogin.setSubjectPassCode(otpfromuser);
        	evaluateReqType.setSecTokenLogin(secTokenLogin);
        	evaluateReqType.setDomain(VASCO_DOMAIN);
        	evaluateReqType.setOU(VASCO_OU);

        	evaluatePartyAuthAssReqDoc.setEvaluatePartyAuthenticationAssessmentRequest(evaluateReqType);
        	LOG.info("VASCO Authentication Request \n" + evaluatePartyAuthAssReqDoc.toString());
        	try
        	{
	        	evaluatePartyAuthAssResDoc = vascoOTP.evaluatepartyauthenticationassessment(evaluatePartyAuthAssReqDoc, msgHdrdoc); //(activPartyAuthAssReqDoc, msgHdrdoc);
	        	LOG.info("VASCO Authentication Response \n" + evaluatePartyAuthAssResDoc.toString());
	        	evaluateResType = evaluatePartyAuthAssResDoc.getEvaluatePartyAuthenticationAssessmentResponse();
	
	        	//Integer otpvalue = (Integer) data.getSession().getAttribute("otpvalue");
		        //if (otpuser != null && (otpuser.equals(otpvalue)))
	
	        	if (evaluateResType.getStatus().getStatusCode().equals(VASCO_SUCCESS_CODE))
		        {
		            reauthentication = super.buildAndAuditAuthentication(
		                    data,
		                        user,
		                        reareAuthTypeuthType,
		                        credentials,
		                        true);// reauthentication.setAuthenticated(true);
		            //me be call vasco reauthentication service
		        }
		        else
		        {
		            reauthentication = super.buildAndAuditAuthentication(
		                    data,
		                        user,
		                        reareAuthTypeuthType,
		                        credentials,
		                        false);
		            reauthentication.setMessage("04");
		        }
        	}
			catch(Exception ex)
			{
				LOG.error("VASCO Authentication Fail With Error Description :" + ex.getMessage().toString());
	            reauthentication = super.buildAndAuditAuthentication(
	                    data,
	                        user,
	                        reareAuthTypeuthType,
	                        credentials,
	                        false);
	            reauthentication.setMessage("04");
			}
        }
        catch(Exception ex)
        {
        	reauthentication = super.buildAndAuditAuthentication(
                    data,
                        user,
                        reareAuthTypeuthType,
                        credentials,
                        false);
            reauthentication.setMessage("04");
            
            LOG.debug(ex.getMessage());
        }
        
        return reauthentication;
        
    }
}
