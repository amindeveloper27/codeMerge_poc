package com.misys.portal.cib.common.actions;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cib.common.actions.VASCOWebServiceImpl;
import com.misys.portal.common.actions.LoginUtils;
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
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.db.ExtendableGTPUserImpl;
import com.misys.portal.services.resources.PortalResources;

public class VASCORegistrationStepOneHandler implements ILoginHandler
{
	private static final Logger LOG = LoggerFactory.getLogger(VASCORegistrationStepOneHandler.class);
    private static final String VASCO_REGISTERED_FLAG = "vasco_token_reg_step_one";
    private static final String VASCO_REGISTERED_FLAG_TWO = "vasco_token_reg_step_two";
    private static final String VASCO_REGISTERED_FLAG_THREE = "vasco_token_reg_step_three";
    private static final String VASCO_TOKEN_REGISTER = "VASCO_TOEK_REGISTER_STEP_ONE";
    private static final String VASCO_STEP = "one";
    private static final String VASCO_REG_STEP = "vascoregstep";
    private static final String NO_REAUTH = "NO_REAUTH";
    private static final String VASCO_PRIMARY_KEY = "vasco_primary_key";
    private static final String VASCO_PRIMARY_KEY_WEB = "vasco_primary_key_web";
    private static final String VASCO_SERIAL_NUMBER = "vasco_serial_number";
    private static final String VASCO_SERIAL_NUMBER_WEB = "vasco_serial_number_web";
    private static final String VASCO_MOBILE_NUMBER = "vasco_mobile_number";
    private static final String VASCO_MOBILE_NUMBER_WEB = "vasco_mobile_number_web";
    private static final String VASCO_TOEK_REGISTER_STEP_FAIL = "VASCO_TOEK_REGISTER_STEP_FAIL";
    private static final String VASCO_REG_CURRENT_MODE = "tokenregisterstepone";
	private static final String VASCO_TOKEN = "vasco_token";
	private static final String VASCO_TOKEN_WEB = "vasco_token_web";
	private static final String HARDTOKEN = "HARD_TOKEN";
	private static final String SOFTTOKEN = "SOFT_TOKEN";
    
    public boolean amINext(RunData data, GTPUser user) throws GTPException
    {
    	String ReAuthMode = user.getReauthMode();
        if (DefaultResourceProvider.CUSTOMER_COUNTERPARTY_TYPE_LIST.contains(user.getCompanyType()))
        {
        	if (!ReAuthMode.equals(NO_REAUTH))
        	{
	            ObjectData objData = ((BulkObject) user).getObjectData();
	            String TOKENTYPE = "";
	            
	            if (objData != null)
	            {
	            	try
	            	{
	            		TOKENTYPE = objData.getField(VASCO_TOKEN).toString();
	            	}
	            	catch(Exception ex)
	            	{
	            		TOKENTYPE = ReAuthMode; 
	            	}
	                if ((objData.getField(VASCO_REGISTERED_FLAG) == null || !TOKENTYPE.equals(ReAuthMode))
	                        || !BusinessCodes.N034_YES.equals(objData.getField(VASCO_REGISTERED_FLAG)
	                                .getStringValue()) /*|| !BusinessCodes.N034_YES.equals(objData.getField(VASCO_REGISTERED_FLAG_TWO)
	                                .getStringValue())*/)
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
        ExtendableGTPUserImpl impuser = (ExtendableGTPUserImpl)data.getUser();
        
        VASCOWebServiceImpl VascoCall = new VASCOWebServiceImpl();
        data.getParameters().add(VASCO_REG_STEP, VASCO_STEP);
        boolean isOk = false;
        
        try
		{
			isOk = VascoCall.CallRegistrationStep(data);
		}
		catch (Exception ex)
		{
			com.misys.portal.common.tracer.Log.info(VASCOWebServiceImpl.class, "VASCO WEB Service Error Registration Fail on Step One for VASCO TOKEN " + ex.getMessage().toString());
		}
        
        //if ((data.getParameters().getString(VASCO_REGISTERED_FLAG) != null)
        //        && data.getParameters().getString(VASCO_REGISTERED_FLAG).equals("true"))
        if(isOk == true)
        {
            user.setPerm(VASCO_REGISTERED_FLAG, BusinessCodes.N034_YES);
            user.setPerm(VASCO_REGISTERED_FLAG_TWO, BusinessCodes.N034_NO);
            user.setPerm(VASCO_REGISTERED_FLAG_THREE, BusinessCodes.N034_NO);
            user.setPerm(VASCO_PRIMARY_KEY, data.getParameters().getString(VASCO_PRIMARY_KEY_WEB));
            user.setPerm(VASCO_MOBILE_NUMBER, data.getParameters().getString(VASCO_MOBILE_NUMBER_WEB));
            user.setPerm(VASCO_TOKEN, data.getParameters().getString(VASCO_TOKEN_WEB));
    		if(data.getParameters().getString(VASCO_TOKEN_WEB).equals(HARDTOKEN))
    		{
    			user.setPerm(VASCO_SERIAL_NUMBER, data.getParameters().getString(VASCO_SERIAL_NUMBER_WEB));
    		}
    		else
    		{
    			user.setPerm(VASCO_SERIAL_NUMBER, "");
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
            user.setPerm(VASCO_REGISTERED_FLAG, BusinessCodes.N034_NO);
            user.setPerm(VASCO_REGISTERED_FLAG_TWO, BusinessCodes.N034_NO);
            user.setPerm(VASCO_REGISTERED_FLAG_THREE, BusinessCodes.N034_NO);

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
        return PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_SY_VASCO_REG_TOKE_ONE_URL);
    }
    public void populatePreRequisitsForMyMode(RunData data) throws GTPException
    {
        data.setScreen(LoginUtils.LOGIN_SCREEN_CLASS);
    }
    protected Auditable getRegistrationAuditContext(RunData data)
    {
    	ExtendableGTPUserImpl user = (ExtendableGTPUserImpl)data.getUser();
        AuditItem item = new LoginAuditItem();
        item.getItem_id1().setValue(user.getName() + "-VASCORegistrationStepOne");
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
		buffer.append(VASCO_PRIMARY_KEY.toUpperCase())
				.append(": ")
				.append(data.getParameters().getString(VASCO_PRIMARY_KEY_WEB))
				.append("\n");
		if(data.getParameters().getString(VASCO_TOKEN_WEB).equals(HARDTOKEN))
		{
			buffer.append(VASCO_SERIAL_NUMBER.toUpperCase())
					.append(": ")
					.append(data.getParameters().getString(VASCO_SERIAL_NUMBER_WEB))
					.append("\n");
		}
		else
		{
			buffer.append(VASCO_SERIAL_NUMBER.toUpperCase())
					.append(": ")
					.append("\n");
			
		}
		buffer.append(VASCO_MOBILE_NUMBER.toUpperCase())
				.append(": ")
				.append(data.getParameters().getString(VASCO_MOBILE_NUMBER_WEB))
				.append("\n");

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
    }
}

