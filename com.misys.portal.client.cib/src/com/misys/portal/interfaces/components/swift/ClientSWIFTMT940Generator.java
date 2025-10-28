package com.misys.portal.interfaces.components.swift;

import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Vector;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.axis2.AxisFault;
import org.apache.commons.lang.StringUtils;

import org.apache.turbine.Turbine;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.cibeg.www.mt940_download.MT940MessageCreatorStub;
import com.misys.portal.cib.common.utility.MT940MessageCreator11;
import com.misys.portal.common.actions.GetOwnerType;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tools.XMLUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.interfaces.core.InitializationException;
import com.misys.portal.security.GTPSecurity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.tempuri.GetMT940MessageDocument;
import org.tempuri.GetMT940MessageDocument.GetMT940Message;
import org.tempuri.GetMT940MessageResponseDocument;
import org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse;

public class ClientSWIFTMT940Generator extends com.misys.portal.interfaces.components.swift.SWIFTMT940Generator
{
	private static final String ACCOUNT_NO = "ACCOUNT_NO";
	
	private static final String account_statement_title = "account_statement_title";
		
	private static final String URL_STRING = JetspeedResources.getString("mt940.webservice.url");

	private static final Logger LOG = LoggerFactory.getLogger(ClientSWIFTMT940Generator.class);
	
	protected static final String SWIFT_XML_FILE_PATH = "/swift/swifts.xml";
	
	protected static final String CRLF = "\r\n";
	
	protected static final String EMPTY_STRING = "";
	
	public ClientSWIFTMT940Generator() throws InitializationException
	{
		
			String swiftsxmlfile = DefaultResourceProvider.SWIFT_URL;
			if ((swiftsxmlfile != null) && (swiftsxmlfile.length() > 0))
			{
				try
				{
					MTFactory.getInstance().initialize(SWIFT_XML_FILE_PATH);
				}
				catch (Exception e)
				{
					throw new InitializationException("Unable to initialize SWIFT.", e);
				}
			}
			else
			{
				String msg = "Unable to configure the SWIFT layer, the property file at: "
						+ SWIFT_XML_FILE_PATH
							+ " is not set or contain an invalid value.";
				LOG.error(msg);
				throw new InitializationException(msg);
			}
		
	}
	
	/**
	 * Generates String MT940 message
	 * @param xml
	 * @param msgName
	 * @param msgType
	 * @return MT940 message as string
	 * @throws GTPException
	 */
	@SuppressWarnings("finally")
	public String createMessage(String xml, String msgName,String msgType) throws GTPException
	{
		
		String stringResponse = null, msg = null;
		LOG.info("[SWIFTMT940Generator] createMessage method() : start");
		StringBuffer strBuf = new StringBuffer();
		MT mt = retrieveMT(msgName);
		Document doc = null;
		try
		{
			doc = XMLUtils.parse(xml);
		}
		catch (ParserConfigurationException pce)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : ParserConfigurationException",pce);
			return null;
		}
		catch (SAXException se)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : SAXException");
			return null;
		}
		catch (IOException ioe)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : IOException");
			return null;
		}

		LOG.info("[SWIFTMT940Generator] createMessage method() : end");
		
		DocumentBuilder builder = null;
		Document docXML = null;
		try
		{
			builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		}
		catch (ParserConfigurationException e1)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : ParserConfigurationException");
		}
		InputSource src = new InputSource();
		src.setCharacterStream(new StringReader(xml));

		try
		{
			docXML = builder.parse(src);
		}
		catch (SAXException e1)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : SAXException");
		}
		catch (IOException e1)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : IOException");
		}
		
		
		String accountNo = docXML.getElementsByTagName(ACCOUNT_NO).item(0).getTextContent();
		String get_date = docXML.getElementsByTagName(account_statement_title).item(0).getTextContent();
		
		String []month_array = get_date.split("\\s+");
		
		month_array[5] = getMonthByName (month_array[5]) ;
		month_array[9] = getMonthByName (month_array[9]) ;
		String DateFrom = month_array[6]+'-'+month_array[5]+'-'+month_array[4];
		String DateTo = month_array[10]+'-'+month_array[9]+'-'+month_array[8];
		
		
		MT940MessageCreator11 mtsub = null;
		if (mtsub == null)
		{
			try
			{

				mtsub = new MT940MessageCreator11(URL_STRING);
			}
			catch (AxisFault e)
			{
				LOG.info("FK Stub ERROR = " + e.toString());
			}
			mtsub._getServiceClient()
					.getOptions()
					.setTimeOutInMilliSeconds(
							(Turbine.getConfiguration().getInt("ws.client.timeout.inseconds", 60) * 1000));
		}
		try
		{
			
			
			GetMT940MessageDocument MTRequestDocument = GetMT940MessageDocument.Factory.newInstance();
			GetMT940Message MTDetail = GetMT940Message.Factory.newInstance();
			MTDetail.setAccountNo(accountNo);
			MTDetail.setDateFrom(DateFrom);
			MTDetail.setDateTo(DateTo);
			
			MTRequestDocument.setGetMT940Message(MTDetail);
			LOG.info("FK MT940 Document = " + MTRequestDocument.toString());
			try
			{
				
				GetMT940MessageResponseDocument mtff = mtsub.getMT940Message(MTRequestDocument);
				GetMT940MessageResponse  response = mtff.getGetMT940MessageResponse();
				
				String response_xml =  response.toString();
				Document doc_response = DocumentBuilderFactory.newInstance()
                        .newDocumentBuilder()
                        .parse(new InputSource(new StringReader(response_xml)));								
				try
				{
					stringResponse = doc_response.getElementsByTagName("tem:string").item(0).getTextContent();
				}
				catch (Exception e)
				{
					LOG.error("FK MT940 Response Document " + e.toString());
				}
				
				LOG.info("FK MT940 Response Document = " + response.toString());
				

			}
			catch (Exception e)
			{
				LOG.info("FK Error In Response = " + e.toString());
			}

		}
		catch (Exception e)
		{
			LOG.info("FK Error MT940 = " + e.toString());
		}

		return stringResponse;
		
	}

	public String createMessageExternal(String xml, String msgName, String msgType) throws GTPException
	{

		LOG.info("[SWIFTMT940Generator] createMessage method() : start");
		StringBuffer strBuf = new StringBuffer();
		MT mt = retrieveMT(msgName);
		Document doc = null;
		try
		{
			doc = XMLUtils.parse(xml);
		}
		catch (ParserConfigurationException pce)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : ParserConfigurationException", pce);
			return null;
		}
		catch (SAXException se)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : SAXException");
			return null;
		}
		catch (IOException ioe)
		{
			LOG.error("[SWIFTMT940Generator] createMessage() : IOException");
			return null;
		}
		Message message = transform(doc, mt, msgType);
		String msg = formatHeader(doc, message);
		strBuf.append(msg);
		strBuf.append("{4:").append(CRLF);
		strBuf.append(message);
		strBuf.append("-}");
		strBuf.append("{5:X}");
		LOG.info("[SWIFTMT940Generator] createMessage method() : end");
		return strBuf.toString();

	}

	
	public static String getMonthByName(String month) {
	    if (month.equals("Jan")) {
	      return "01";
	    }
	    if (month.equals("Feb")) {
	      return "02";
	    }
	    if (month.equals("Mar")) {
	      return "03";
	    }
	    if (month.equals("Apr")) {
	      return "04";
	    }
	    if (month.equals("May")) {
	      return "05";
	    }
	    if (month.equals("Jun")) {
	      return "06";
	    }
	    if (month.equals("Jul")) {
	      return "07";
	    }
	    if (month.equals("Aug")) {
	      return "08";
	    }
	    if (month.equals("Sep")) {
	      return "09";
	    }
	    if (month.equals("Oct")) {
	      return "10";
	    }
	    if (month.equals("Nov")) {
	      return "11";
	    }
	    if (month.equals("Dec")) {
	      return "12";
	    } else {
	      return null;
	    }
	  }
}
