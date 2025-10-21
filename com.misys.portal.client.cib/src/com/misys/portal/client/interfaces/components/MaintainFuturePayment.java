package com.misys.portal.client.interfaces.components;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.xml.transform.TransformerFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.product.util.TransactionProduct;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * A GTP interface framework compatible Producer�component.<br>
 * It modifies the envionment with the different product values read before the component.<br>
 * The component is specific to the back office module.
 * 
 * @see com.misys.portal.interfaces.xml.incoming.GTPOutPutProcessor
 */
public class MaintainFuturePayment extends AbstractObjectProducer implements ObjectConsumer
{
	protected static final Logger LOG = LoggerFactory.getLogger(MaintainFuturePayment.class);			
	
	// Output language and filename of the PDF
	private String language;

	private static final String LANGUAGE = "language";

	private static final String FILETYPE = "filetype";
	
	private static final Object MFP = "mantainfuturepayments";

	/*
	 * @see com.misys.portal.interfaces.core.ObjectConsumer#handle(java.lang.Object)
	 */
	public void handle(Object object) throws InterfaceException
	{
		TransactionProductFile product;
		if (object instanceof TransactionProductFile)
		{
			product = (TransactionProductFile) object;
		}
		else
		{
			// fire(object);
			return;
		}

		try
		{

			String ProductCode = product.getProduct().getProduct_code().getValue();
			String recurring = "";
			
			if (ProductCode.equals(BusinessCodes.N001_FT))
			{
				if (product.getProduct().getObjectData().getField("recurring_payment_enabled") == null)
				{
					recurring = "N";
				}else
				{
					recurring = product.getProduct().getObjectData().getField("recurring_payment_enabled").getStringValue();
				}
				if(!recurring.equals("Y"))
				{
					CheckandUpdateSubTnxCodeofFuturePayment(product);
				}
			}
			else
			{
				CheckandUpdateSubTnxCodeofFuturePayment(product);
			}
		}
		catch (Exception e)
		{
			throw new InterfaceException("Future Payment, unable to Process Future Payment. ref_id="
					+ product.getRef_id()
						+ ", tnx_id="
						+ product.getTnx_id(), e);
		}

		getEnvironment().setEntry(FILETYPE, MFP);
		fire(-1);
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
	 * @throws Exception 
	 * @see BindingCodesResourceProvider
	 */
	
	public String getIssDate(String refId, String ProductCode) throws Exception{

		String issDate = null;
		String Query = "";
		
		if(ProductCode.equals(BusinessCodes.N001_FT))
		{
			Query = "select iss_date from " + TechnicalResourceProvider.TABLE_PRODUCT_FT_TNX + " where ref_id = ?";
		}
		else if(ProductCode.equals(BusinessCodes.N001_TD))
		{
			Query = "select value_date from " + TechnicalResourceProvider.TABLE_PRODUCT_TD_TNX + " where ref_id = ?";
		}
		else if(ProductCode.equals(BusinessCodes.N001_BK))
		{
			Query = "select value_date from " + TechnicalResourceProvider.TABLE_PRODUCT_BK_TNX + " where ref_id = ?";
		}
		else
		{
			return "";
		}
		
		Connection con = PoolBrokerService.getConnection();		
		PreparedStatement pstmt = con.prepareStatement(Query.toString());
		pstmt.setString(1, refId);
		ResultSet rset = pstmt.executeQuery();
        if (rset.next())
        {
        	issDate = rset.getString(1);        	
        }
        
        PoolBrokerService.releaseConnection((Connection)con);
        return issDate;
	}
	
	public void updateSubTnxCode(String refId, String ProductCode) throws Exception{
		
		String Query = "";
		if(ProductCode.equals(BusinessCodes.N001_FT))
		{
			Query = "update " + TechnicalResourceProvider.TABLE_PRODUCT_FT_TNX + " set tnx_stat_code = '02', sub_tnx_stat_code = '06' where ref_id = ?";
		}
		else if(ProductCode.equals(BusinessCodes.N001_TD))
		{
			Query = "update " + TechnicalResourceProvider.TABLE_PRODUCT_TD_TNX + " set tnx_stat_code = '02', sub_tnx_stat_code = '06' where ref_id = ?";
		}
		else if(ProductCode.equals(BusinessCodes.N001_BK))
		{
			Query = "update " + TechnicalResourceProvider.TABLE_PRODUCT_BK_TNX + " set tnx_stat_code = '02', sub_tnx_stat_code = '06' where ref_id = ?";
		}
		else
		{
			return;
		}
		Connection con = PoolBrokerService.getConnection();		
		PreparedStatement pstmt = con.prepareStatement(Query.toString());
		pstmt.setString(1, refId);
		try
		{
			pstmt.executeUpdate();	
		}
		catch (Exception e)
		{
			LOG.info("Error while updating the status code");	
		}
		
		try
		{
			PoolBrokerService.commitTransaction();
		}
		catch (Exception e)
		{
			LOG.info("Error while updated the sub tnx code for future payment - commit transaction");	
		}
		finally {
			Utils.closeResources(con, pstmt);
		}
	}
	
	public void CheckandUpdateSubTnxCodeofFuturePayment(TransactionProductFile file)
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
				TransactionProduct ok = father.getTransactionProduct();
				
				List<String> iss_date = father.getBusinessDates();
				String iss = iss_date.get(0);
				father.getSub_tnx_stat_code();
				father.getTnx_val_date();
				XMLTextField field = (XMLTextField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
				field.setValue(Utils.cutXMLHeader(father.toXML(language)));
				field.setName("org_discrepant_file");
				file.getPresentationFields().addField("org_discrepant_file", field);
			}
		}
		
		try
		{
			
			String ref_id = file.getRef_id().getValue();
			//String appl_date = file.getAppl_date().getValue().toString();			
			String postDate = getIssDate(ref_id,product_code);
			Date CurrentDate = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

			//Date todayDate = formatter.parse(appl_date);
			Date postingDate = formatter.parse(postDate);
			int result = CurrentDate.compareTo(postingDate);
			if(result < 0)
			{
				updateSubTnxCode(ref_id, product_code);
				file.getSub_tnx_stat_code().setValue("06");
				file.getTnx_stat_code().setValue("02");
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
									+ ", unable to process product for Future Payment, check CLASSPATH and JAXP configuration",
						ee);
			}
		}
	}
}
