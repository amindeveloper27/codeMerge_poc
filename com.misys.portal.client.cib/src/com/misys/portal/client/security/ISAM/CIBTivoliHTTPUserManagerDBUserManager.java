package com.misys.portal.client.security.ISAM;

import javax.xml.ws.http.HTTPException;

import org.apache.commons.configuration.Configuration;
import org.apache.commons.httpclient.util.HttpURLConnection;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.EntityExistsException;
import org.apache.turbine.util.security.PasswordMismatchException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.GTPUserTnx;
import com.misys.portal.security.util.PasswordInvalidException;
import com.misys.portal.services.security.db.DBUserManagerWithObjectData;

public class CIBTivoliHTTPUserManagerDBUserManager extends DBUserManagerWithObjectData 
{
	private static final Logger LOG = LoggerFactory.getLogger(CIBTivoliHTTPUserManagerDBUserManager.class);
			
	private boolean isTivoliUserEnable = false;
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
			
	private static final String VASCO_TOKEN = "vasco_token";

    private static final String ISAM_OTP_FLAG = "isam_otp_flag";

    protected final boolean makerCheckerEnabled = GTPSecurity.isMakerCheckerEnabled();
    
    public void init(Configuration conf)
	{
		
		if(JetspeedResources.getString(TIVOLI_USER_ENABLE).equals(TIVOLI_USER_ENABLE_VALUE))
		{
			isTivoliUserEnable = true;
		}
	}


	private boolean createTivoliAccount(GTPUser user, String clearTextPassword) throws DataBackendException
	{
		LOG.error("ISAM HTTP> Executing createTivoliAccount ");
		boolean httpRespone = false;
		
		try
		{
			httpRespone = SendHTTPRequesttoISAMForCreateUser(user.getName(),clearTextPassword,user.getFirstName()+ " " + user.getLastName(),user.getCompany_abbv_name(),false);
			if (httpRespone == false)
			{
				//throw new DataBackendException("Failed to create account " + user.getName());
				httpRespone = false;
			}
			else
			{
				LOG.info("ISAM HTTP> User Create Successfully ");
				httpRespone = true;
			}
		}
		catch(Exception e)
		{
			//throw new DataBackendException("Failed to create account " + user.getName());
			httpRespone = false;
		}
		
		return httpRespone;
	}
	
	private void changeTivoliPassword(GTPUser user, String newPassword) throws DataBackendException
	{
	}
	
	private boolean removeTivoliAccount(GTPUser user, String previousName) throws DataBackendException
	{
		LOG.error("ISAM HTTP> Executing removeTivoliAccount ");
		boolean httpRespone = false;
		
		try
		{
			httpRespone = SendHTTPRequesttoISAMForDeleteUser(previousName,user.getCompany_abbv_name());
			if (httpRespone == false)
			{
				//throw new DataBackendException("User Not Deleted on ISAM");
				httpRespone = false;
			}
			else
			{
				LOG.info("ISAM HTTP> User Deleted Successfully ");
				httpRespone = true;
			}
		}
		catch(Exception e)
		{
			//throw new DataBackendException("Failed to update account " + user.getName());
			httpRespone = false;
		}
		
		return httpRespone;
	}

	public void changePassword(GTPUser user, String oldPassword, String newPassword)
			throws PasswordMismatchException, PasswordInvalidException, UnknownEntityException,
			DataBackendException
	{
		
		super.changePassword(user, oldPassword, newPassword);
		if(isTivoliUserEnable==true)
		{
			try
			{
				changeTivoliPassword(user, newPassword);
			}
			catch (Exception e)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to change password of account " + user.getName(), e);
				throw new DataBackendException("Failed to change password of account " + user.getName());
			}
		}
		
	}

	public void createAccount(GTPUser user, String initialPassword) throws PasswordInvalidException,
	EntityExistsException, DataBackendException
	{
		boolean IsOk = false;
		LOG.error("ISAM HTTP> Executing Method createAccount");
		super.createAccount(user, initialPassword);

		if(isTivoliUserEnable==true)
		{
			try
			{
				LOG.error("ISAM HTTP> Executing Method createAccount");
				IsOk = createTivoliAccount(user, initialPassword);
			}
			catch (Exception e)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to create account " + user.getName(), e);
				throw new DataBackendException("Failed to create account " + user.getName());
			}
			
			if(IsOk==false)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to create account " + user.getName());
				throw new DataBackendException("Failed to create account " + user.getName() + " In ISAM");
			}
		}
	}
	public void createAccount(GTPUserTnx userTnx, String initialPassword)
			throws PasswordInvalidException, EntityExistsException, DataBackendException
	{
		boolean IsOk = false;
		LOG.error("ISAM HTTP> Executing Method createAccount GTPUserTNX");
		super.createAccount(userTnx, initialPassword);

		if(makerCheckerEnabled == true && userTnx.getCheckerId() == null)
			return;
		
		if(isTivoliUserEnable==true)
		{
			try
			{
				GTPUser user = (GTPUser) userTnx;
				LOG.error("ISAM HTTP> Executing Method createAccount");
				IsOk = createTivoliAccount(user, initialPassword);
			}
			catch (Exception e)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to create account " + userTnx.getName(), e);
				throw new DataBackendException("Failed to create account " + userTnx.getName() + " In ISAM");
			}
			if(IsOk==false)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to create account " + userTnx.getName());
				throw new DataBackendException("Failed to create account " + userTnx.getName() + " In ISAM");
			}
		}
	}
	
	public void createAccountTnx(GTPUserTnx userTnx, String initialPassword, boolean validatePassword)
			throws PasswordInvalidException, EntityExistsException, DataBackendException
	{
		boolean IsOk = false;
		LOG.error("ISAM HTTP> Executing Method createAccount");
		super.createAccountTnx(userTnx, initialPassword, validatePassword);

		if(makerCheckerEnabled == true && userTnx.getCheckerId() == null)
			return;
		
		if(isTivoliUserEnable==true)
		{
			try
			{
				GTPUser user = (GTPUser) userTnx;
				LOG.error("ISAM HTTP> Executing Method createAccount");
				IsOk = createTivoliAccount(user, initialPassword);
			}
			catch (Exception e)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to create account " + userTnx.getName(), e);
				throw new DataBackendException("Failed to create account " + userTnx.getName() + " In ISAM");
			}
			if(IsOk==false)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to create account " + userTnx.getName());
				throw new DataBackendException("Failed to create account " + userTnx.getName() + " In ISAM");
			}
		}
		
	}

	public void removeAccount(GTPUser user) throws UnknownEntityException, DataBackendException
	{
		boolean IsOk = false;
		String UserName = user.getName();
		super.removeAccount(user);
		if(isTivoliUserEnable==true)
		{
			try
			{
				String previousName = UserName; //user.getName(); 
				IsOk = removeTivoliAccount(user, previousName);
			}
			catch (Exception e)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to remove account " + UserName, e);
				throw new DataBackendException("Failed to remove account " + UserName + " From ISAM");
			}
			if(IsOk==false)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to remove account " + UserName);
				throw new DataBackendException("Failed to remove account " + UserName + " From ISAM");
			}
		}
	}

	public void update(GTPUser user) throws UnknownEntityException, DataBackendException
	{
		super.update(user);
		if(isTivoliUserEnable==true)
		{
			ObjectData objData = ((BulkObject) user).getObjectData();
			String isam_otp_flag = "";
			String TOKENTYPE = "";
			String ReAuthMode = user.getReauthMode();
			boolean UPDATE_ISAM_FLAG = false;
			boolean Update_ISAM = false;

			try
			{
				isam_otp_flag = objData.getField(ISAM_OTP_FLAG).toString();
			}
			catch(Exception ex)
			{
				isam_otp_flag = "N";
			}
			
			try
        	{
        		TOKENTYPE = objData.getField(VASCO_TOKEN).toString();
        	}
        	catch(Exception ex)
        	{
        		TOKENTYPE = ReAuthMode; 
        	}

			try
			{
				
				if(isam_otp_flag.equals(BusinessCodes.N034_YES))
				{
					if (!user.getReauthMode().equals(TOKENTYPE))
					{
						UPDATE_ISAM_FLAG = false;
						objData.getField(ISAM_OTP_FLAG).setValue(BusinessCodes.N034_NO, user.getLanguage());
						Update_ISAM = true;
					}
					
				}

			}
			catch (Exception e)
			{
				new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to update account " + user.getName(), e);
				throw new DataBackendException("Failed to update account " + user.getName());
			}
				
			if(Update_ISAM == true)
			{
				try
				{
					boolean httpRespone = SendHTTPRequesttoISAMForUpdateOTPFlag(user.getName(),user.getCompany_abbv_name(),UPDATE_ISAM_FLAG);
					if (httpRespone == false)
					{
						throw new DataBackendException("User Not Update on ISAM");
					}
					else
					{
						LOG.info("ISAM HTTP> User Update Successfully ");
					}
				}
				catch(Exception e)
				{
					new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to update account " + user.getName(), e);
					throw new DataBackendException("Failed to update account " + user.getName());
				}
			}
		}
	}
	public void updateAccountTnx(GTPUserTnx userTnx, String initialPassword, boolean validatePassword)
			throws PasswordInvalidException, EntityExistsException, DataBackendException
	{
		if (userTnx instanceof BulkObject)
		{
			if(isTivoliUserEnable==true)
			{
				GTPUser user =  (GTPUser) userTnx;
				ObjectData objData = ((BulkObject) user).getObjectData();
				String isam_otp_flag = "";
				String TOKENTYPE = "";
				String ReAuthMode = user.getReauthMode();
				boolean UPDATE_ISAM_FLAG = false;
				boolean Update_ISAM = false;
	
				try
				{
					isam_otp_flag = objData.getField(ISAM_OTP_FLAG).toString();
				}
				catch(Exception ex)
				{
					isam_otp_flag = "N";
				}
				
				try
	        	{
	        		TOKENTYPE = objData.getField(VASCO_TOKEN).toString();
	        	}
	        	catch(Exception ex)
	        	{
	        		TOKENTYPE = ReAuthMode; 
	        	}
	
				try
				{
					
					if(isam_otp_flag.equals(BusinessCodes.N034_YES))
					{
						if (!user.getReauthMode().equals(TOKENTYPE))
						{
							UPDATE_ISAM_FLAG = false;
							objData.getField(ISAM_OTP_FLAG).setValue(BusinessCodes.N034_NO, user.getLanguage());
							Update_ISAM = true;
						}
						
					}
	
				}
				catch (Exception e)
				{
					new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to update account " + user.getName(), e);
					throw new DataBackendException("Failed to update account " + user.getName());
				}
					
				super.updateAccountTnx(userTnx,initialPassword,validatePassword);
	
				if(Update_ISAM == true)
				{
					try
					{
						boolean httpRespone = SendHTTPRequesttoISAMForUpdateOTPFlag(user.getName(),user.getCompany_abbv_name(),UPDATE_ISAM_FLAG);
						if (httpRespone == false)
						{
							throw new DataBackendException("User Not Update on ISAM");
						}
						else
						{
							LOG.info("ISAM HTTP> User Update Successfully ");
						}
					}
					catch(Exception e)
					{
						new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to update account " + user.getName(), e);
						throw new DataBackendException("Failed to update account " + user.getName());
					}
				}
			}
			else
			{
				super.updateAccountTnx(userTnx,initialPassword,validatePassword);
			}
		}
		else
		{
			throw new DataBackendException("User implementation is incompatible. User update failed.");
		}
	}

	/**
	 * Updates the user transaction record.
	 *
	 * @param userTnx Tnx User to be updated
	 */
	public void updateTnx(GTPUserTnx userTnx) throws UnknownEntityException, DataBackendException
	{
		if (userTnx instanceof BulkObject)
		{
			if(isTivoliUserEnable==true)
			{
				GTPUser user =  (GTPUser) userTnx;
				ObjectData objData = ((BulkObject) user).getObjectData();
				String isam_otp_flag = "";
				String TOKENTYPE = "";
				String ReAuthMode = user.getReauthMode();
				boolean UPDATE_ISAM_FLAG = false;
				boolean Update_ISAM = false;
	
				try
				{
					isam_otp_flag = objData.getField(ISAM_OTP_FLAG).toString();
				}
				catch(Exception ex)
				{
					isam_otp_flag = "N";
				}
				
				try
	        	{
	        		TOKENTYPE = objData.getField(VASCO_TOKEN).toString();
	        	}
	        	catch(Exception ex)
	        	{
	        		TOKENTYPE = ReAuthMode; 
	        	}
	
				try
				{
					
					if(isam_otp_flag.equals(BusinessCodes.N034_YES))
					{
						if (!user.getReauthMode().equals(TOKENTYPE))
						{
							UPDATE_ISAM_FLAG = false;
							objData.getField(ISAM_OTP_FLAG).setValue(BusinessCodes.N034_NO, user.getLanguage());
							Update_ISAM = true;
						}
						
					}
	
				}
				catch (Exception e)
				{
					new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to update account " + user.getName(), e);
					throw new DataBackendException("Failed to update account " + user.getName());
				}
					
				super.updateTnx(userTnx);
	
				if(Update_ISAM == true)
				{
					try
					{
						boolean httpRespone = SendHTTPRequesttoISAMForUpdateOTPFlag(user.getName(),user.getCompany_abbv_name(),UPDATE_ISAM_FLAG);
						if (httpRespone == false)
						{
							throw new DataBackendException("User Not Update on ISAM");
						}
						else
						{
							LOG.info("ISAM HTTP> User Update Successfully ");
						}
					}
					catch(Exception e)
					{
						new GTPException(null, "CIBTivoliHTTPUserManagerDBUserManager : Failed to update account " + user.getName(), e);
						throw new DataBackendException("Failed to update account " + user.getName());
					}
				}
			}
			else
			{
				super.updateTnx(userTnx);
			}
		}
		else
		{
			throw new DataBackendException("User implementation is incompatible. User update failed.");
		}
	}
	
	private boolean SendHTTPRequesttoISAMForCreateUser(String UserID, String Password, String snLastName,String CompanyID, boolean OTPFlag)
	{
		String url = HTTPS_URL;
		String OTPOption = OTPFlag == true ? "true" : "false";
		
		try
		{
			LOG.info("ISAM HTTP> Sending Request to ISAM");
			HttpClient client = HttpClientBuilder.create().build();
			HttpPost request = new HttpPost(url);
			
			// add request header
			request.addHeader(HTTPS_HEADER_USER, UserID);
			request.addHeader(HTTPS_HEADER_PASSWORD, Password);
			request.addHeader(HTTPS_HEADER_SNLASTNAME, snLastName);
			request.addHeader(HTTPS_HEADER_COMPANY_ID, CompanyID);
			request.addHeader(HTTPS_HEADER_OTP, OTPOption);
			
			request.addHeader(HTTPS_HEADER_ACTION, "create");
			
			LOG.info("ISAM http request is <-->" + request.getRequestLine());
			
			LOG.info("HTTP Header " + HTTPS_HEADER_USER + " " + UserID);
			LOG.info("HTTP Header " + HTTPS_HEADER_PASSWORD + " " + Password);
			LOG.info("HTTP Header " + HTTPS_HEADER_SNLASTNAME + " " + snLastName);
			LOG.info("HTTP Header " + HTTPS_HEADER_COMPANY_ID + " " + CompanyID);
			LOG.info("HTTP Header " + HTTPS_HEADER_ACTION + " " +  "create");

			HttpResponse response = client.execute(request);
	
			LOG.info("ISAM http Response is <-->" + response.getStatusLine().getStatusCode());
	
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
			LOG.error("Error while Processing ISAM http request <-->" + httpex.getMessage());
			return false;
		}
		catch (Exception e)
		{
			LOG.error("Error while Processing ISAM http request is" + e.getMessage());
			return false;
		}
	}
	
	private boolean SendHTTPRequesttoISAMForUpdateOTPFlag(String UserID, String CompanyID, boolean OTPFlag)
	{
		String url = HTTPS_URL;
		String OTPOption = OTPFlag == true ? "true" : "false";
		
		try
		{
			LOG.info("ISAM HTTP> Sending Request to ISAM");
			HttpClient client = HttpClientBuilder.create().build();
			HttpPost request = new HttpPost(url);
			
			// add request header
			request.addHeader(HTTPS_HEADER_USER, UserID);
			request.addHeader(HTTPS_HEADER_COMPANY_ID, CompanyID);
			request.addHeader(HTTPS_HEADER_OTP, OTPOption);
			
			request.addHeader(HTTPS_HEADER_ACTION, "update");
			
			LOG.info("ISAM http request is <-->" + request.getRequestLine());
			
			HttpResponse response = client.execute(request);
	
			LOG.info("ISAM http Response is <-->" + response.getStatusLine().getStatusCode());
	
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
			LOG.error("Error while Processing ISAM http request <-->" + httpex.getMessage());
			return false;
		}
		catch (Exception e)
		{
			LOG.error("Error while Processing ISAM http request is" + e.getMessage());
			return false;
		}
	}

	private boolean SendHTTPRequesttoISAMForDeleteUser(String UserID, String CompanyID)
	{
		String url = HTTPS_URL;
		
		try
		{
			LOG.info("ISAM HTTP> Sending Request to ISAM  for Delete User ");
			HttpClient client = HttpClientBuilder.create().build();
			HttpPost request = new HttpPost(url);
			
			// add request header
			request.addHeader(HTTPS_HEADER_USER, UserID);
			request.addHeader(HTTPS_HEADER_COMPANY_ID, CompanyID);
			
			request.addHeader(HTTPS_HEADER_ACTION, "delete");
			
			LOG.info( "ISAM http request for Delete User is <-->" + request.getRequestLine());
			LOG.info( "ISAM http Request for Delete User Header " + request.getAllHeaders()[0].getName() + "  " + request.getAllHeaders()[0].getValue());  
			LOG.info( "ISAM http Request for Delete User Header " + request.getAllHeaders()[1].getName() + "  " + request.getAllHeaders()[1].getValue());  
			LOG.info( "ISAM http Request for Delete User Header " + request.getAllHeaders()[2].getName() + "  " + request.getAllHeaders()[2].getValue());  
			
			HttpResponse response = client.execute(request);
	
			LOG.info("ISAM http Response is  for Delete User <-->" + response.getStatusLine().getStatusCode());
	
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
			LOG.error("Error while Processing Tivoli http request <-->" + httpex.getMessage());
			return false;
		}
		catch (Exception e)
		{
			LOG.error("Error while Processing Tivoli http request is" + e.getMessage());
			return false;
		}
	}

}
