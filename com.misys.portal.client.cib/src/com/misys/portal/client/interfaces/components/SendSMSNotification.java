package com.misys.portal.client.interfaces.components;


import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.xml.transform.TransformerFactory;

import org.apache.axis2.AxisFault;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.correspondence.ESB_CorrespondenceStub;
import com.cibeg.www.esb.common.v5_0.enums.DeliveryMethodEnumType.Enum;
import com.misys.portal.cib.common.utility.ESBCorrespondence11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.NextAuthoriser;
import com.misys.portal.product.util.ProductFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * A GTP interface framework compatible Producer�component.<br>
 * It modifies the envionment with the different product values read before the component.<br>
 * The component is specific to the back office module.
 * 
 * @see com.misys.portal.interfaces.xml.incoming.GTPOutPutProcessor
 */
public class SendSMSNotification extends AbstractObjectProducer implements ObjectConsumer
{
	protected static final Logger LOG = LoggerFactory.getLogger(SendSMSNotification.class);
	
	String urlString = JetspeedResources.getString("sms.webservice.url");
	
	// Output language and filename of the PDF
	private String language;

	private static final String LANGUAGE = "language";

	private static final String FILETYPE = "filetype";

	private static final String SMS = "sms";

	private List<NextAuthoriser> listOfNextAuthorisers = new ArrayList();

	TransactionProductFile product;
	
	/*
	 * @see com.misys.portal.interfaces.core.ObjectConsumer#handle(java.lang.Object)
	 */
	public void handle(Object object) throws InterfaceException
	{
		if (object instanceof TransactionProductFile)
		{
			product = (TransactionProductFile) object;
		}
		else
		{
			return;
		}

		String option = "SMSExport";

		// Update remitting bank if it belongs to the GTP Company table !!!
		Bank bankName = product.getMain_bank();
		try
		{
			// Default bank type to BANK
			// pdfBankName = bankPDF.getAbbv_name();
			GTPCompany company = Utils.retrieveCompanyData(bankName.getAbbv_name().getValue());
			if ((company != null) && (company.getIdAsInt() != -1))
			{
				Bank tempBank = new Bank(company);
				bankName.completeWith(tempBank);
			}
		}
		catch (GTPException exc)
		{
			LOG.error("Error while retriving Comany. But this can be ignored.");
		}

		ByteArrayOutputStream out = new ByteArrayOutputStream();

		try
		{
			SMSProductdoBuild(language, product, option, out);			
		}
		catch (Exception e)
		{
			throw new InterfaceException("PDF generator, unable to generate the PDF. ref_id="
					+ product.getRef_id()
						+ ", tnx_id="
						+ product.getTnx_id(), e);
		}

		getEnvironment().setEntry(FILETYPE, SMS);
		fire(out.toByteArray());
	}

	/*
	 * @see Processor#init(Environment, Configuration, EventDispatcher)
	 */
	public void init()
	{
		this.language = getConfiguration().getProperty(LANGUAGE);		
	}

	/**
	 * Output a product file into a PDF stream.
	 * 
	 * @param data
	 * @param file
	 * @param option OPTION_PRODUCT_PDF_FULL or OPTION_PRODUCT_PDF_DETAILS or OPTION_PRODUCT_PDF_SUMMARY
	 * @see BindingCodesResourceProvider
	 */
	public void SMSProductdoBuild(String language, ProductFile file, String option, OutputStream out)
			throws GTPException
	{
		String product_code = file.getProduct_code().getValue();
		file.getRef_id().getValue();

		HashMap<String, Object> parameters = new HashMap<String, Object>();
		String time = ConvertTools.timestampToDateTimeString(new Timestamp(System.currentTimeMillis()))
				.substring(0, 8);
		time = time.substring(6) + "/" + time.substring(4, 6) + "/" + time.substring(0, 4);
		parameters.put("systemDate", time);
		parameters.put(
				"base_url",
					URLAliasesResourceProvider.resolveURL(URLAliasesResourceProvider.IMAGES_FOLDER_URL));
		
		TransformerFactory.newInstance();

		if (file instanceof TransactionProductFile)
		{
			TransactionProductFile father = ((TransactionProductFile) file).getActionRequiredRequest(BusinessCodes.N042_DISCREPANCY_RESPONSE);
			if (father != null)
			{
				XMLTextField field = (XMLTextField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				field.setValue(Utils.cutXMLHeader(father.toXML(language)));
				field.setName("org_discrepant_file");
				file.getPresentationFields().addField("org_discrepant_file", field);
			}
		}

		try
		{
			
				String ref_id = file.getRef_id().getValue();				
				int userId = file.getCompany_id().getValue();
				GTPUser userData = Utils.retrieveUserData(userId);
				String phone_number = userData.getPhone();
				String name = userData.getName();
//				Web Service Call to send message with Parameters
				try
				{
					if(StringUtils.isEmpty(phone_number)){
						LOG.info("Number Not Defined, SMS Web Service Will Not Call");
					}else{
						ESBCorrespondence11 smsstub = null;
						if (smsstub == null)
						{
							try
							{
								smsstub = new ESBCorrespondence11(urlString);
							}
							catch (AxisFault e)
							{
								LOG.error("SMS Stub Call Failed"+e.toString());
							}					
						}				
						com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationRequestDocument smsRequestDoc = com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationRequestDocument.Factory.newInstance();
						com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType  executeCorrespondenceOperationRequest = com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType.Factory.newInstance();
						com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseDocument smsResponseDoc = null;
						com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType smsresponseType = null;
						executeCorrespondenceOperationRequest.setPartyName(name);
						executeCorrespondenceOperationRequest.setCorrespondenceIdent(ref_id);
						Enum deliveryMethod =  Enum.forString("SMS");
						String bankName = file.getMain_bank_abbv_name().getValue();
	
						Object[] args = new Object[10];
	                    args[0]=ref_id;
	                    args[1]=file.getSub_product_code().getValue();                    
	                    args[4]=file.getProduct_code().getValue();
	                    args[5]=name;
	                    args[6] = bankName;
	//                    SMS: Your bank {6} has just sent you a message of type "{4}" on the {1} file bearing the system reference {0}.
	//                    You may now connect to the portal to review its details.
	                    String key = "CUSTOMER_SUBMISSION_ALERT_SMS_BODY";
	                    String message =Localization.getFormattedString(language, key, args);
	
	                    executeCorrespondenceOperationRequest.setMessageBody(message);
						executeCorrespondenceOperationRequest.setDeliveryMethod(deliveryMethod);
						executeCorrespondenceOperationRequest.setDeliveryData(phone_number);
						smsRequestDoc.setExecuteCorrespondenceOperationRequest(executeCorrespondenceOperationRequest);
						com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
						WebServiceUtil.fillMsgHeader(msgHdr1);
						LOG.info("SMS Header = "+msgHdr1);
						LOG.info("SMS Request"+smsRequestDoc);
						smsResponseDoc =  smsstub.correspondence(smsRequestDoc, msgHdr1);
						smsresponseType = smsResponseDoc.getExecuteCorrespondenceOperationResponse();
						String smsStatus = smsresponseType.getStatus();
						LOG.info(smsStatus);	
					}
					
				}
				catch (Exception e)
				{
					LOG.error("Error SMS Web Service ="+e.toString());
				}
				ArrayList<String> nextAuthoriser = retrieveListOfNextAuthorisers(product.getRef_id().getValue(), product.getTnx_id().getValue());
				for(int i = 0; i< nextAuthoriser.size();i++){
					sendSMSToNextAuthoriser(nextAuthoriser.get(i));
				}
		}
		catch (Exception e)
		{
			
			
			try
			{
				if (!parameters.containsKey("rundata")
						&& getEnvironment().getEntry(
								TechnicalResourceProvider.RUNDATA_ENVIRONMENT_PROPERTY) != null)
				{
					parameters.put(
							"rundata",
								getEnvironment().getEntry(
										TechnicalResourceProvider.RUNDATA_ENVIRONMENT_PROPERTY));
				}
				
			}
			catch (Exception ee)
			{
				throw new GTPException(
						"Product "
								+ product_code
									+ ", SMS Generation, unable to process product, check CLASSPATH and JAXP configuration",
						ee);
			}
		}
	}
	
	
	
	private void sendSMSToNextAuthoriser(String userID) throws GTPException
	{
		String ref_id = product.getRef_id().getValue();				
		GTPUser userData = Utils.retrieveUserData(Integer.parseInt(userID));
		GTPUser customerData = Utils.retrieveUserData(product.getInp_user_id().getValue());
		String phone_number = userData.getPhone();
		String name = customerData.getName();
		
		try
		{
			if(StringUtils.isEmpty(phone_number)){
				LOG.info("Number Not Defined, SMS Web Service Will Not Call");
			}else{
				ESBCorrespondence11 smsstub = null;
				if (smsstub == null)
				{
					try
					{
						smsstub = new ESBCorrespondence11(urlString);
					}
					catch (AxisFault e)
					{
						LOG.error("SMS Stub Failed"+e.toString());
					}					
				}				
				com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationRequestDocument smsRequestDoc = com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationRequestDocument.Factory.newInstance();
				com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType  executeCorrespondenceOperationRequest = com.cibeg.www.esb.financial.objects.v5_0.correspondence.CrospendanceType.Factory.newInstance();
				com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseDocument smsResponseDoc = null;
				com.cibeg.www.esb.financial.services.v5_0.correspondence.ExecuteCorrespondenceOperationResponseType smsresponseType = null;
				executeCorrespondenceOperationRequest.setPartyName(name);
				executeCorrespondenceOperationRequest.setCorrespondenceIdent(ref_id);
				Enum deliveryMethod =  Enum.forString("SMS");
				Object[] args = new Object[10];
	            args[0]=ref_id;
	            args[1]=product.getSub_product_code().getValue();                    
	//            args[2] = "22";
	//            args[3] = "USD";
	            args[4]=product.getProduct_code().getValue();
	            args[5]=name;
	//            args[6] = product.getCompany_name().getValue();
	            String key = "BANK_SUBMISSION_ALERT_SMS_BODY";
	//            SMS: The customer {5} has submitted a transaction of type "{4}" on the {1} file bearing the system reference {0}. 
	//            
	//            You may now connect to the middle-office to review its details.            
	            String message =Localization.getFormattedString(language, key, args);
	//            # 0=ref_id, 1=product code (full), 2=amount, 3=currency, 4=tnx type code, 5=customer's name, 6=bank's name
	            executeCorrespondenceOperationRequest.setMessageBody(message);
				executeCorrespondenceOperationRequest.setDeliveryMethod(deliveryMethod);
				executeCorrespondenceOperationRequest.setDeliveryData(phone_number);
				smsRequestDoc.setExecuteCorrespondenceOperationRequest(executeCorrespondenceOperationRequest);
				com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
				WebServiceUtil.fillMsgHeader(msgHdr1);
				LOG.info("SMS Header = "+msgHdr1);
				LOG.info("SMS Request"+smsRequestDoc);
				smsResponseDoc =  smsstub.correspondence(smsRequestDoc, msgHdr1);
				smsresponseType = smsResponseDoc.getExecuteCorrespondenceOperationResponse();
				String smsStatus = smsresponseType.getStatus();
				LOG.info(smsStatus);	
			}
			
		}
		catch (Exception e)
		{
			LOG.error("Error SMS Web Service ="+e.toString());
		}
		
	}

	public ArrayList<String> retrieveListOfNextAuthorisers(String referenceId, String tnxId) throws GTPException
	{

		ArrayList<String> authoriser = new ArrayList<String>();

		Connection con = null;
		PreparedStatement preparedStmt = null;
		ResultSet rset = null;

		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();

			// execute the query
			preparedStmt = con.prepareStatement("select distinct u.user_id from gtp_user u " + 
												"INNER JOIN GTP_PRODUCT_AUTHORISER_TNX a on u.company_id  = ?" +
												"inner join gtp_user_group_role g ON g.role_id = a.role_alias where a.ref_id = ? and a.tnx_id = ?");

			preparedStmt.setString(1, product.getCompany_id().getValue().toString());
			preparedStmt.setString(2, referenceId);
			preparedStmt.setString(3, tnxId);
			rset = preparedStmt.executeQuery();
			while (rset.next())
			{
				authoriser.add(rset.getString(1));
			}
			rset.close();
			preparedStmt.close();
			PoolBrokerService.releaseConnection(con);
		}
		catch (Exception e)
		{
			throw new GTPException(null,
					"retrieveListOfCharges - Select from gtp_product_charge_tnx with ref_id = "
							+ referenceId
								+ " and tnx_id = "
								+ tnxId, e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt, rset);
		}
		return authoriser;
	}
	

}
