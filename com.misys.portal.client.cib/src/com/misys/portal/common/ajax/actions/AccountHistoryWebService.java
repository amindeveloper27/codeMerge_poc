package com.misys.portal.common.ajax.actions;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.util.RunData;

import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.core.util.JetspeedResources;

public class AccountHistoryWebService extends AjaxAction

{
	
	public static final String RESPONSE_MIME_TYPE_HTML = "text/html";

	private static final Log LOG = LogFactory.getLog(AccountHistoryWebService.class);
	
	private static final String WebServiceURL = "WebServiceURL";
	private static final String Username = "Username";
	private static final String Password = "Password";
	
	
		public void doPerform(RunData data) throws Exception{
		
		
		String urlParameters = "strUserName="+JetspeedResources.getString(Username)+"&strPassword="+JetspeedResources.getString(Password)+"&strAccount="+data.getParameters().getString("urlParameters")+"&strAccountType=1";
		
		  HttpURLConnection connection = null;

		  try {
		    //Create connection
		    URL url = new URL(JetspeedResources.getString(WebServiceURL));
		    connection = (HttpURLConnection) url.openConnection();
		    connection.setRequestMethod("POST");
		    connection.setRequestProperty("Content-Type", 
		        "application/x-www-form-urlencoded");
		    connection.setRequestProperty("Content-Length", 
		        Integer.toString(urlParameters.getBytes().length));
		    connection.setRequestProperty("Content-Language", "en-US");  

		    connection.setUseCaches(false);
		    connection.setDoOutput(true);

		    //Send request
		    DataOutputStream wr = new DataOutputStream (
		        connection.getOutputStream());
		    wr.writeBytes(urlParameters);
		    wr.close();

		    //Get Response  
		    InputStream is = connection.getInputStream();
		    BufferedReader rd = new BufferedReader(new InputStreamReader(is));
		    StringBuilder response = new StringBuilder(); // or StringBuffer if Java version 5+
		    String line;
		    while ((line = rd.readLine()) != null) {
		      response.append(line);
		      response.append('\r');
		    }
		    rd.close();
		 
			setResponse(data, response.toString(), RESPONSE_MIME_TYPE_HTML, true);
		    
		    
		  } catch (Exception e) {
		   
		    setResponse(data, "NULL" , RESPONSE_MIME_TYPE_HTML, true);
		    LOG.error(e.getMessage());
		    //return null;
		  } finally {
		    if (connection != null) {
		      connection.disconnect();
		    }
		  }
		}
}
