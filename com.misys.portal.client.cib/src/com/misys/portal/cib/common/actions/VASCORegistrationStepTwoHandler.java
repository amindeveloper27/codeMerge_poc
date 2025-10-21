package com.misys.portal.cib.common.actions;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

import javax.net.ssl.HttpsURLConnection;
import javax.xml.ws.http.HTTPException;

import org.apache.commons.httpclient.util.HttpURLConnection;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.alert.common.Alert;
import com.misys.portal.cib.common.actions.VASCOWebServiceImpl;
import com.misys.portal.common.actions.LoginUtils;
import com.misys.portal.client.security.ISAM.ISAMUserOption;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.services.ILoginHandler;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.AuditItem;
import com.misys.portal.common.tracer.Auditable;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.LoginAuditItem;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.db.ExtendableGTPUserImpl;
import com.misys.portal.services.resources.PortalResources;
public class VASCORegistrationStepTwoHandler implements ILoginHandler
{
	private static final Logger LOG = LoggerFactory.getLogger(VASCORegistrationStepTwoHandler.class);
    private static final String VASCO_REGISTERED_FLAG = "vasco_token_reg_step_two";
    private static final String VASCO_REGISTERED_FLAG_ONE = "vasco_token_reg_step_one";
    private static final String VASCO_REGISTERED_FLAG_THREE = "vasco_token_reg_step_three";
    private static final String ISAM_OTP_FLAG = "isam_otp_flag";
    private static final String ISAM_OTP_FLAG_DATE = "isam_otp_flag_date";
    private static final String VASCO_TOKEN_REGISTER = "VASCO_TOEK_REGISTER_STEP_TWO";
    private static final String NO_REAUTH = "NO_REAUTH";
    private static final String VASCO_STEP = "two";
    private static final String VASCO_REG_STEP = "vascoregstep";
    private static final String VASCO_TOEK_REGISTER_STEP_FAIL = "VASCO_TOEK_REGISTER_STEP_FAIL";
    private static final String VASCO_REG_CURRENT_MODE = "tokenregistersteptwo";
	private static final String VASCO_TOKEN = "vasco_token";
	private static final String VASCO_TOKEN_WEB = "vasco_token_web";
	private static final String VASCO_ACCOUNT_NAME = "vasco_account_name";
	private static final String VASCO_ACCOUNT_NAME_WEB = "vasco_account_name_web";
	private static final String VASCO_FINGER_PRINT = "vasco_finger_print";
	private static final String VASCO_FINGER_PRINT_WEB = "vasco_finger_print_web";
	private static final String HARDTOKEN = "HARD_TOKEN";
	private static final String SOFTTOKEN = "SOFT_TOKEN";

	//For Tivoli Account
	private static final String TIVOLI_USER_ENABLE = "tivoli.user.enable";
	protected static final String TIVOLI_USER_ENABLE_VALUE = "true";
	private String TIVOLI_HTTPS_URL_CONFIG = "tivoli.http.url";
	private String TIVOLI_HTTPS_HEADER_USER_CONFIG = "tivoli.http.header.user";
	private String TIVOLI_HTTPS_HEADER_PASSWORD_CONFIG = "tivoli.http.header.password";
	private String TIVOLI_HTTPS_HEADER_SNLASTNAME_CONFIG = "tivoli.http.header.snlastuser";
	private String TIVOLI_HTTPS_HEADER_COMPANY_ID_CONFIG = "tivoli.http.header.companyID";
	private String TIVOLI_HTTPS_HEADER_OTP_CONFIG = "tivoli.http.header.otp";
	private String TIVOLI_HTTPS_HEADER_ACTION_CONFIG = "tivoli.http.header.action";
	private String HTTPS_URL = JetspeedResources.getString(TIVOLI_HTTPS_URL_CONFIG);
	private String HTTPS_HEADER_USER = JetspeedResources.getString(TIVOLI_HTTPS_HEADER_USER_CONFIG);
	private String HTTPS_HEADER_PASSWORD = JetspeedResources.getString(TIVOLI_HTTPS_HEADER_PASSWORD_CONFIG);
	private String HTTPS_HEADER_SNLASTNAME = JetspeedResources.getString(TIVOLI_HTTPS_HEADER_SNLASTNAME_CONFIG);
	private String HTTPS_HEADER_COMPANY_ID = JetspeedResources.getString(TIVOLI_HTTPS_HEADER_COMPANY_ID_CONFIG);
	private String HTTPS_HEADER_OTP = JetspeedResources.getString(TIVOLI_HTTPS_HEADER_OTP_CONFIG);
	private String HTTPS_HEADER_ACTION = JetspeedResources.getString(TIVOLI_HTTPS_HEADER_ACTION_CONFIG);

	public boolean amINext(RunData data, GTPUser user) throws GTPException
    {
    	String ReAuthMode = user.getReauthMode();
        if (DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST.contains(user.getCompanyType()))
        {
        	if (!ReAuthMode.equals(NO_REAUTH))
        	{
	            ObjectData objData = ((BulkObject) user).getObjectData();
	            if (objData != null)
	            {
	                if ((objData.getField(VASCO_REGISTERED_FLAG) == null)
	                        || !BusinessCodes.N034_YES.equals(objData.getField(VASCO_REGISTERED_FLAG)
	                                .getStringValue()))
	                {
	                    user.setTemp(LoginUtils.USER_MODE, myModeName());
	                    LoginUtils.setErrorMessageOnScreen(data, VASCO_TOKEN_REGISTER);
	                    LOG.debug("Registration to be done for the user "
	                            + user.getName()
	                                + " - Sending it to Registration Page.");
	                    return true;
	                }
	            }
        	}
        }
        return false;
    }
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
            throw new GTPException("", false);
        }
        return stylesheet;
    }
    public GTPUser handleMyMode(RunData data) throws GTPException
    {
        GTPUser user = (GTPUser) data.getUser();
        
        VASCOWebServiceImpl VascoCall = new VASCOWebServiceImpl();
        data.getParameters().add(VASCO_REG_STEP, VASCO_STEP);
        boolean isOk = false;
        
        try
		{
			isOk = VascoCall.CallRegistrationStep(data);
		}
		catch (Exception ex)
		{
			com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail on Step Two for VASCO TOKEN " + ex.getMessage().toString());
		}
        
//        if ((data.getParameters().getString(VASCO_REGISTERED_FLAG) != null)
//                && data.getParameters().getString(VASCO_REGISTERED_FLAG).equals("true"))
        if(isOk == true)
        {
        	if(data.getParameters().getString(VASCO_TOKEN_WEB).equals(HARDTOKEN))
        	{
	        	boolean isisamOk = SendHTTPRequesttoISAMForUpdateOTPFlag(user.getName(), user.getCompany_abbv_name(), true);
	            
	            if (isisamOk == true)
	            {
	            	java.sql.Timestamp isamflagupdateTimeStamp = new java.sql.Timestamp(new java.util.Date().getTime());
	                user.setPerm(ISAM_OTP_FLAG, BusinessCodes.N034_YES);
	            	user.setPerm(ISAM_OTP_FLAG_DATE, isamflagupdateTimeStamp);
	            	
	            }
        	}
            user.setPerm(VASCO_REGISTERED_FLAG_ONE, BusinessCodes.N034_YES);
        	user.setPerm(VASCO_REGISTERED_FLAG, BusinessCodes.N034_YES);
            user.setPerm(VASCO_REGISTERED_FLAG_THREE, BusinessCodes.N034_NO);
    		if(data.getParameters().getString(VASCO_TOKEN_WEB).equals(HARDTOKEN))
    		{
    			user.setPerm(VASCO_ACCOUNT_NAME, data.getParameters().getString(VASCO_ACCOUNT_NAME_WEB));
    			user.setPerm(VASCO_FINGER_PRINT, "");
    		}
    		else
    		{
    			user.setPerm(VASCO_ACCOUNT_NAME, "");
    			user.setPerm(VASCO_FINGER_PRINT, data.getParameters().getString(VASCO_FINGER_PRINT_WEB));
    		}

    		try
            {
                GTPSecurity.updateUser(user);
            }
            catch (UnknownEntityException e)
            {
                LoginUtils.setErrorMessageOnScreen(data, VASCO_TOKEN_REGISTER);
                throw new GTPException("", e);
            }
            catch (DataBackendException e)
            {
                LoginUtils.setErrorMessageOnScreen(data, VASCO_TOKEN_REGISTER);
                throw new GTPException("", e);
            }
            Audit.updateContext(
                    data,
                        getRegistrationAuditContext(data),
                        BusinessCodes.N019_ACKNOWLEGMENT);
            
        }
        else
        {
        	//user.setPerm(VASCO_REGISTERED_FLAG_ONE, BusinessCodes.N034_NO);
        	user.setPerm(VASCO_REGISTERED_FLAG, BusinessCodes.N034_NO);
        	//data.getUser().setTemp(LoginUtils.USER_MODE,"tokenregisterstepone");

        	try
            {
                GTPSecurity.updateUser(user);
            }
            catch (UnknownEntityException e)
            {
                LoginUtils.setErrorMessageOnScreen(data, VASCO_TOKEN_REGISTER);
                throw new GTPException("", e);
            }
            catch (DataBackendException e)
            {
                LoginUtils.setErrorMessageOnScreen(data, VASCO_TOKEN_REGISTER);
                throw new GTPException("", e);
            }
        	
            LoginUtils.setErrorMessageOnScreen(data, VASCO_TOEK_REGISTER_STEP_FAIL);
        	
			throw new GTPException("", false);

        }
        return user;
    }
    public String myModeName()
    {
        return VASCO_REG_CURRENT_MODE;
    }
    public URL myScreen() throws IOException
    {
        return PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_SY_VASCO_REG_TOEK_TWO_URL);
    }
    public void populatePreRequisitsForMyMode(RunData data) throws GTPException
    {
        data.setScreen(LoginUtils.LOGIN_SCREEN_CLASS);
    }
    protected Auditable getRegistrationAuditContext(RunData data)
    {
    	ExtendableGTPUserImpl user = (ExtendableGTPUserImpl)data.getUser();
        AuditItem item = new LoginAuditItem();
        item.getItem_id1().setValue(user.getName()+ "-VASCORegistrationStepTwo");
        item.getItem_id2().setValue(user.getCompany_abbv_name());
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
		buffer.append(VASCO_TOKEN.toUpperCase())
		.append(": ")
		.append(data.getParameters().getString(VASCO_TOKEN_WEB))
		.append("\n");

		if(data.getParameters().getString(VASCO_TOKEN_WEB).equals(HARDTOKEN))
		{
			buffer.append(VASCO_ACCOUNT_NAME.toUpperCase())
					.append(": ")
					.append(data.getParameters().getString(VASCO_ACCOUNT_NAME_WEB))
					.append("\n");
		}
		else
		{
			buffer.append(VASCO_FINGER_PRINT.toUpperCase())
					.append(": ")
					.append(data.getParameters().getString(VASCO_FINGER_PRINT_WEB))
					.append("\n");
			
		}

        item.getContext().setValue(buffer.toString());
        return item;
    }
    protected void populateDataForMyScreen(RunData data, StringBuilder xmlResult, HashMap dic)
    {
    	ExtendableGTPUserImpl user = (ExtendableGTPUserImpl)data.getUser();
        String username = data.getUser().getName();
        String companyname = ((GTPUser) data.getUser()).getCompany_abbv_name();
        xmlResult.append("<username>").append(ConvertTools.normalizeXML(username)).append("</username>");
        xmlResult.append("<company>")
                .append(ConvertTools.normalizeXML(companyname))
                .append("</company>");
        xmlResult.append("<vasco_authenication_mode>")
        	.append(user.getReauthMode().toString())
        	.append("</vasco_authenication_mode>");
        xmlResult.append("<vasco_account_name>")
	    	.append(companyname + "." + user.getName().toString())
	    	.append("</vasco_account_name>");
        xmlResult.append("<vasco_primary_key>");
        try
        {
        	xmlResult.append(user.getObjectData().getField("vasco_primary_key").getValue().toString());
        }
        catch(Exception ex)
        {
        	xmlResult.append("");
        }
	    	
        xmlResult.append("</vasco_primary_key>");

       xmlResult.append("<vasco_mobile_number>");
        try
        {
        	xmlResult.append(user.getObjectData().getField("vasco_mobile_number").getValue().toString());
        }
        catch(Exception ex)
        {
        	xmlResult.append("");
        }
	    	
        xmlResult.append("</vasco_mobile_number>");
       
    }
    
	private boolean SendHTTPRequesttoISAMForUpdateOTPFlag(String UserID, String CompanyID, boolean OTPFlag)
	{
		String url = HTTPS_URL;
		String OTPOption = OTPFlag == true ? "true" : "false";
		
		try
		{
			com.misys.portal.common.tracer.Log.error(this.getClass(), "TIVOLI HTTP> Sending Request to ISAM fo OPT Flag Update");
			HttpClient client = HttpClientBuilder.create().build();
			HttpPost request = new HttpPost(url);
			
			// add request header
			request.addHeader(HTTPS_HEADER_USER, UserID);
			request.addHeader(HTTPS_HEADER_COMPANY_ID, CompanyID);
			request.addHeader(HTTPS_HEADER_OTP, OTPOption);
			
			request.addHeader(HTTPS_HEADER_ACTION, "update");
			
			com.misys.portal.common.tracer.Log.error(this.getClass(), "Tivoli http request is <-->" + request.getRequestLine());
			
			HttpResponse response = client.execute(request);
	
			com.misys.portal.common.tracer.Log.error(this.getClass(), "Tivoli http Response is <-->" + response.getStatusLine().getStatusCode());
	
			if(response.getStatusLine().getStatusCode() == HttpURLConnection.HTTP_OK)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		catch(HTTPException httpex)
		{
			com.misys.portal.common.tracer.Log.error(this.getClass(), "Error while Processing Tivoli http request <-->" + httpex.getMessage());
			return false;
		}
		catch (Exception e)
		{
			com.misys.portal.common.tracer.Log.error(this.getClass(), "Error while Processing Tivoli http request is" + e.getMessage());
			return false;
		}
	}

}

