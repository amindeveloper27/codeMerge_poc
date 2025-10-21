package com.misys.portal.client.interfaces.components;

import java.io.OutputStream;
import java.io.StringReader;
import java.net.URL;
import java.sql.Timestamp;
import java.util.HashMap;

import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamSource;

import org.apache.turbine.services.TurbineServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.xmltools.FOTools;
import com.misys.portal.interfaces.components.PDFGenerator;
import com.misys.portal.product.util.ProductFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.services.resources.PortalResources;

/**
 * A GTP interface framework compatible Producer�component.<br>
 * It modifies the envionment with the different product values read before the component.<br>
 * The component is specific to the back office module.
 * 
 * @see com.misys.portal.interfaces.xml.incoming.GTPOutPutProcessor
 */
public class CIBPDFGenerator extends PDFGenerator
{
	protected static final Logger LOG = LoggerFactory.getLogger(CIBPDFGenerator.class);

	// Output language and filename of the PDF

	/**
	 * Output a product file into a PDF stream.
	 * 
	 * @param data
	 * @param file
	 * @param option OPTION_PRODUCT_PDF_FULL or OPTION_PRODUCT_PDF_DETAILS or OPTION_PRODUCT_PDF_SUMMARY
	 * @see BindingCodesResourceProvider
	 */
	public void PDFProductdoBuild(String language, ProductFile file, String option, OutputStream out)
			throws GTPException
	{
		LOG.info("Inside PDF generator do build method.. ");
		String product_code = file.getProduct_code().getValue();
		file.getRef_id().getValue();
		String bankName = null;

		if (file instanceof TransactionProductFile)
		{
			bankName = ((TransactionProductFile) file).getMain_bank().getAbbv_name().getValue();
		}

		HashMap<String, Object> parameters = new HashMap<String, Object>();
		String time = ConvertTools.timestampToDateTimeString(new Timestamp(System.currentTimeMillis()))
				.substring(0, 8);
		time = time.substring(6) + "/" + time.substring(4, 6) + "/" + time.substring(0, 4);
		parameters.put("systemDate", time);
		parameters.put(
				"base_url",
					URLAliasesResourceProvider.resolveURL(URLAliasesResourceProvider.IMAGES_FOLDER_URL));
		parameters.put("pdf_logo_url", DefaultResourceProvider.LOGO_IMAGE_PDF);

		String xsl_fo = null;
		URL stylesheetURL = null;
		TransformerFactory.newInstance();

		// Case of discrepant : generate details and choose the right
		// place
		// to insert result according to the mode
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

		if (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_FULL.equals(option)
				|| BindingCodesResourceProvider.OPTION_PRODUCT_PDF_DETAILS.equals(option))
		{
			try
			{

				stylesheetURL = PortalResources.getResource(URLAliasesResourceProvider.getURLFromCode("STYLESHEET_"
						+ product_code
							+ "_FO_URL"));
			}
			catch (Exception ee)
			{
				throw new GTPException("Product "
						+ product_code
							+ ", PDF Generation, unable to get the stylesheetURL", ee);
			}
		}
		else if (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_SUMMARY.equals(option))
		{
			stylesheetURL = URLAliasesResourceProvider.resolveURL(URLAliasesResourceProvider.STYLESHEET_PDF_SUMMARY_URL);
		}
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
			xsl_fo = ((XSLTService) TurbineServices.getInstance().getService(
					XSLTService.SERVICE_NAME)).transform(
					new StreamSource(new StringReader(file.toXML(language))),
						stylesheetURL,
						parameters);
		}
		catch (Exception ee)
		{
			throw new GTPException(
					"Product "
							+ product_code
								+ ", PDF Generation, unable to process product, check CLASSPATH and JAXP configuration",
					ee);
		}
		FOTools.buildPDFfromFO(xsl_fo, out);
	}
}
