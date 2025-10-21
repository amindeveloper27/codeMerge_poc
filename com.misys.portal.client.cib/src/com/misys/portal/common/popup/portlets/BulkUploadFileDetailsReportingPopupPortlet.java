package com.misys.portal.common.popup.portlets;

import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.util.Hashtable;

import javax.xml.transform.stream.StreamSource;

import org.apache.ecs.ClearElement;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Button;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.Option;
import org.apache.turbine.services.InstantiationException;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService;
import com.misys.portal.product.bk.validation.ErrorHandler;
import com.misys.portal.product.se.common.MasterSecureEmailFile;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.util.MasterProductFile;
import com.misys.portal.product.util.ProductFile;
import com.misys.portal.product.util.ProductTool;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.viewer.ViewerCSV;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.resources.PortalResources;

/**
 * Class responsible for display list of errors occured while processing the bulk <br>
 * Error may be captured either at file level or bulk transaction level.<br>
 * Error must be displayed in the file upload list. Error at bulk child transaction level can be
 * retrieved as follows <br>
 * 1. SE Record has child cross reference to bulk reference, and each of the bulk child transaction will
 * have this bulk reference in respective table
 *
 * @author pavkumar
 */
public class BulkUploadFileDetailsReportingPopupPortlet extends GTPPopupPortlet
{

	private static final Logger LOG = LoggerFactory
			.getLogger(BulkUploadFileDetailsReportingPopupPortlet.class);

	private static String EXPORT_FIELD = "export_field";

	private static String EXPORT_FIELD_BOTTOM = "export_field_bottom";

	@Override
	public ConcreteElement getContent(final RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		try
		{
			return getErrorLog(data);
		}
		catch (InstantiationException e)
		{
			LOG.error("Error occured", e);
		}
		catch (IOException e)
		{
			return new GTPException(data, "Could not Retreive Bulk File Upload Details", e)
					.toECS(user.getLanguage(), "BULK_UPLOAD_SUMMARY_ERROR");
		}
		catch (Exception e)
		{
			return new GTPException(data, "Could not Retreive Bulk File Upload Details", e)
					.toECS(user.getLanguage(), "BULK_UPLOAD_SUMMARY_ERROR");
		}
		return null;
	}

	public ConcreteElement getErrorLog(final RunData data)
			throws InstantiationException, IOException, Exception
	{
		ParameterParser params = data.getParameters();
		GTPUser user = (GTPUser) data.getUser();
		params.getString(TechnicalResourceProvider.PRODUCT_CODE);
		String refId = params.getString(TechnicalResourceProvider.REFERENCE_ID);
		String tnxId = params.getString(TechnicalResourceProvider.TRANSACTION_ID);
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE);
		String language = user.getLanguage();
		ProductFile tnxFile = null;
		Hashtable dic = new Hashtable();
		ElementContainer root = new ElementContainer();
		// div to add export buttons
		Div toolsDiv = new Div();
		toolsDiv.setClass("menu widgetContainer");
		prepareBulkExport(language, BusinessCodes.N001_SE, refId, tnxId, toolsDiv, false);
		root.addElement(toolsDiv);
		BulkUploadFileFormatService service = (BulkUploadFileFormatService) TurbineServices.getInstance()
				.getService(BulkUploadFileFormatService.SERVICE_NAME);
		String serviceformat = service.getServiceFormat();
		// file details xml
		StringBuilder fileDetailsXml = new StringBuilder();
		// root details
		fileDetailsXml.append("<bulk_upload_file_details>");
		// Set the display mode to view, to switch the XSLT to view mode
		dic.put("displaymode", "view");
		dic.put("collaborationmode", "none");
		dic.put("language", language);
		if ((tnxId != null) && !"".equals(tnxId))
		{
			TransactionProductFile tnxFileTemp = ProductFactory
					.newTransactionProductFile(BusinessCodes.N001_SE);
			tnxFileTemp.retrieveFileFromTnx(refId, tnxId);
			tnxFile = tnxFileTemp;
		}
		else
		{
			MasterProductFile masterFileTemp = ProductFactory
					.newMasterProductFile(BusinessCodes.N001_SE);
			masterFileTemp.retrieveFileFromExisting(refId);
			tnxFile = masterFileTemp;
		}
		// get only required information into the xml
		fileDetailsXml.append("<se_tnx_record>");
		fileDetailsXml.append(tnxFile.getProduct().toXML(language));
		// populate bulk related information
		fileDetailsXml.append(fillBulkDetails(tnxFile));
		// fill the uploaded user details
		GTPUser uploadedUser = null;
		if (tnxFile instanceof TransactionProductFile) {
			uploadedUser = GTPSecurity.getUser(((SecureEmailFile) tnxFile).getInp_user_id().getStringValue());
			fileDetailsXml.append(fillUserDetails(uploadedUser));
		}
		fileDetailsXml.append(fillUserDetails(uploadedUser));
		fileDetailsXml.append("</se_tnx_record>");
		
		Utils.getBankDetailsofAccount(data, user, 0, true);
		
		// populate the bank information required to show on screen
		fileDetailsXml.append("<issuing_bank>");
		if (tnxFile instanceof TransactionProductFile)
		{
			fileDetailsXml.append(((SecureEmailFile) tnxFile).getIssuing_bank().toXML(language));
		}
		else if (tnxFile instanceof MasterProductFile)
		{
			fileDetailsXml.append(((MasterSecureEmailFile) tnxFile).getIssuing_bank().toXML(language));
		}
		fileDetailsXml.append("</issuing_bank>");
		fileDetailsXml.append(ErrorHandler.generateErrorLogFlexiXml(refId, tnxId, language));
		/*
		 * if (!ErrorHandler.generateErrorLogFlexiXml(refId, tnxId, language) .toString()
		 * .contains("<ref_id>")) { fileDetailsXml.append("<bo_comment>");
		 * fileDetailsXml.append(((SecureEmailFile) tnxFile).getBo_comment().getText().getValue());
		 * fileDetailsXml.append("</bo_comment>"); }
		 */
		if (tnxFile instanceof TransactionProductFile)
		{
			fileDetailsXml.append("<bo_comment>");
			fileDetailsXml.append(((SecureEmailFile) tnxFile).getBo_comment().getText().getValue());
			fileDetailsXml.append("</bo_comment>");
		}
		else if (tnxFile instanceof MasterProductFile)
		{
			fileDetailsXml.append("<bo_comment>");
			fileDetailsXml
					.append(((MasterSecureEmailFile) tnxFile).getBo_comment().getText().getValue());
			fileDetailsXml.append("</bo_comment>");
		}
		fileDetailsXml.append("<format>");
		fileDetailsXml.append(serviceformat);
		fileDetailsXml.append("</format>");
		fileDetailsXml.append("<bank_details>");
		fileDetailsXml.append(org.json.XML.toString(data.getUser().getTempStorage().get("bank_details")));
		fileDetailsXml.append("</bank_details>");
		fileDetailsXml.append("</bulk_upload_file_details>");
		// PDF Product details generation
		if (BindingCodesResourceProvider.OPTION_BK_UPLOAD_PDF_DETAILS.equals(option))
		{
			String styleSheet = URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_FO_URL;
			return PDFProductdoBuild(
					data,
						fileDetailsXml.toString(),
						styleSheet,
						tnxFile.getRef_id().getStringValue());
		}
		if (BindingCodesResourceProvider.OPTION_BK_UPLOAD_CSV_DETAILS.equals(option))
		{
			return buildCSVBulkFileUpload(data, tnxFile, option);
		}
		// build the button at the bottom
		Div toolsDivBottom = new Div();
		toolsDivBottom.setClass("menu widgetContainer");
		String content = ((XSLTService) TurbineServices.getInstance()
				.getService(XSLTService.SERVICE_NAME)).transform(
						new StreamSource(new StringReader(fileDetailsXml.toString())),
							PortalResources.getResource(
									URLAliasesResourceProvider.STYLESHEET_BK_FILE_UPLOAD_DETAILS),
							dic);
		root.addElement(new ClearElement(content));
		// pdf csv buttons
		prepareBulkExport(language, BusinessCodes.N001_SE, refId, tnxId, toolsDivBottom, true);
		root.addElement(toolsDivBottom);
		return root;
	}

	/**
	 * Output a product file into a PDF stream.
	 *
	 * @param data
	 * @param file
	 * @param option OPTION_PRODUCT_PDF_FULL or OPTION_PRODUCT_PDF_DETAILS or OPTION_PRODUCT_PDF_SUMMARY
	 * @throws JSONException
	 * @see BindingCodesResourceProvider
	 */
	public ConcreteElement PDFProductdoBuild(RunData data, String xmlBuffer, String styleSheet,
			String fileName) throws GTPException
	{
		try
		{
			OutputStream httpOutput = data.getResponse().getOutputStream();
			ProductTool.PDFProductDoBuild(data, xmlBuffer, styleSheet, httpOutput, fileName);
		}
		catch (IOException e)
		{
			throw new GTPException(data, "ReportingPopup, unable to retrieve output stream", e);
		}
		data.declareDirectResponse();
		return null;
	}

	/**
	 * Builds the drop down values for export like pdf,csv
	 *
	 * @param language
	 * @param productCode
	 * @param refId
	 * @param tnxId
	 * @param toolsDiv
	 * @param secondDiv
	 */
	public void prepareBulkExport(String language, String productCode, String refId, String tnxId,
			Div toolsDiv, boolean secondDiv)
	{
		String onclick = "misys.popup.showBulkSummary('export', '"
				+ ConvertTools.filterString("CSV_BK_DETAILS")
					+ "', '"
					+ ConvertTools.filterString(refId)
					+ "','"
					+ ConvertTools.filterString((tnxId == null ? "" : tnxId))
					+ "','"
					+ ConvertTools.filterString(productCode)
					+ "',"
					+ secondDiv
					+ ")";
		Button exportTransactionButton = new Button();
		exportTransactionButton.addAttribute("dojoType", "dijit.form.Button");
		exportTransactionButton.addAttribute("onclick", onclick);
		exportTransactionButton.addElement(Localization.getGTPString(language, "ACTION_USER_EXPORT_AS"));
		toolsDiv.addElement(exportTransactionButton);
		String filteringSelectId = secondDiv != true ? EXPORT_FIELD : EXPORT_FIELD_BOTTOM;
		// build a drop down value with export parameters
		FilteringSelect selectOutput = new FilteringSelect(filteringSelectId);
		// set the size
		selectOutput.setClass("small");
		// add PDF and set it to selected
		selectOutput.addElement(
				new Option(BindingCodesResourceProvider.OPTION_BK_UPLOAD_PDF_DETAILS).setSelected(true)
						.addElement(Localization.getDecode(language, "N031", "pdf")));
		// add CSV
		selectOutput.addElement(
				new Option(BindingCodesResourceProvider.OPTION_BK_UPLOAD_CSV_DETAILS)
						.addElement(Localization.getDecode(language, "N031", "csv")));
		toolsDiv.addElement(selectOutput);
		Button printButton = new Button();
		printButton.addAttribute("dojoType", "dijit.form.Button");
		printButton.addAttribute("onclick", "javascript:misys.popup.showSummary('print')");
		printButton.addElement(Localization.getGTPString(language, "ACTION_USER_PRINT"));
		toolsDiv.addElement(printButton);
		Button closeButton = new Button();
		closeButton.addAttribute("dojoType", "dijit.form.Button");
		closeButton.addAttribute("onclick", "javascript:misys.popup.showSummary('close')");
		closeButton.addElement(Localization.getGTPString(language, "ACTION_USER_CLOSE"));
		toolsDiv.addElement(closeButton);
	}

	/**
	 * Exports the bulk inquiry transactions as a csv file.
	 */
	private ConcreteElement buildCSVBulkFileUpload(RunData data, ProductFile productFile, String option)
	{
		ParameterParser params = data.getParameters();
		String tnx_id = params.getString(TechnicalResourceProvider.TRANSACTION_ID);
		String APPLICATION_CSV = "application/x-comma-separated-values";
		String APPLICATION_DEFAULT = "application/octet-stream";
		data.getResponse().setHeader("Accept-Ranges", "bytes");
		data.getResponse()
				.setHeader(
						"Content-disposition",
							"attachment; filename=" + productFile.getRef_id().getValue() + ".csv");
		if (BindingCodesResourceProvider.OPTION_BK_UPLOAD_CSV_DETAILS.equals(option))
		{
			data.getResponse().setContentType(APPLICATION_CSV);
		}
		else
		{
			data.getResponse().setContentType(APPLICATION_DEFAULT);
		}
		String ref_id = productFile.getRef_id().getValue();
		String productStatusCode = productFile.getProd_stat_code().getValue();
		data.declareDirectResponse();
		ListDef list;
		if(BusinessCodes.N005_REJECTED.equals(productStatusCode) ||
				BusinessCodes.N005_PART_APPROVED.equals(productStatusCode))
		{
			list = new ListDef(new ClassPathInputSource("core/listdef/customer/BK/listBKUploadErrorCSV.xml"));
		}
		else
		{
			list = new ListDef(new ClassPathInputSource("core/listdef/customer/BK/listBKUploadCSV.xml"));
		}
		data.getParameters().add("ref_id", ref_id);
		if (tnx_id != null)
		{
			data.getParameters().add("tnx_id", tnx_id);
		}
		list.setViewerType(ViewerCSV.TYPE);
		try
		{
			list.execute(data, data.getResponse().getOutputStream());
		}
		catch (IOException e)
		{
			new GTPException(e);
		}
		return null;
	}

	/**
	 * Fill the bulk details along with uploaded details
	 *
	 * @param tnxFile
	 * @return
	 * @throws GTPException
	 */
	private String fillBulkDetails(ProductFile tnxFile) throws GTPException
	{
		StringBuilder bulkDetails = new StringBuilder();
		// fill the required details in xml
		//For rejected SE blk upload count should always be 0.Preventive fix for upload_resulting_bulk issue
		if(tnxFile.getProduct().getProd_stat_code().getStringValue().equals(BusinessCodes.N005_REJECTED)) {
			bulkDetails.append("<upload_resulting_bulk>")
			.append(0).append("</upload_resulting_bulk>");
		}else {
			bulkDetails.append("<upload_resulting_bulk>")
				.append(tnxFile.getCrossReferences().size())
			.append("</upload_resulting_bulk>");
		}
	
		return bulkDetails.toString();
	}

	/**
	 * Fill the details of the user
	 *
	 * @param user
	 * @return
	 * @throws GTPException
	 * @throws CompanyNotFoundException
	 */
	private String fillUserDetails(GTPUser user) throws CompanyNotFoundException, GTPException
	{
		StringBuilder userDetails = new StringBuilder();
		String userCompanyAbbvName = user.getCompany_abbv_name();
		GTPCompany userCompany = GTPSecurity.getCompany(userCompanyAbbvName);
		userDetails.append("<user>")
				.append(user.getLastName())
				.append(" ")
				.append(user.getFirstName())
				.append("</user>");
		if (userCompany.getCountry() != null)
		{
			userDetails.append("<user_country>")
					.append(userCompany.getCountry())
					.append("</user_country>");
		}
		return userDetails.toString();
	}
}
