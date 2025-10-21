package com.misys.portal.cib.product.se.portlets;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.Element;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.BR;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.Script;
import org.apache.ecs.html.Span;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;

import com.misys.portal.client.interfaces.incoming.CIBBulkFileUploadUtils;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPAuthorisation;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.ReauthTool;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.GTPMessage;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.DojoDropDownButton;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dijit.form.TextBox;
import com.misys.portal.common.widgets.dijit.form.ValidationTextBox;
import com.misys.portal.common.widgets.dojox.grid.DataGridHeader;
import com.misys.portal.common.widgets.dojox.grid.EnhancedDataGrid;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.entity.common.UserEntity;
import com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService;
import com.misys.portal.openaccount.product.baseline.util.upload.common.UploadTemplate;
import com.misys.portal.product.common.Attachment;
import com.misys.portal.product.ft.util.FundTransferUtils;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.se.portlets.SecureEmailPortlet;
import com.misys.portal.product.services.ProductInitializerService;
import com.misys.portal.product.util.ProductTool;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.CryptoUtility;
import com.misys.portal.security.util.CompanySet;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.services.security.authentication.GTPAuthentication;
import com.misys.portal.services.security.authentication.GTPAuthenticationService;
import com.misys.portal.systemfeatures.entity.UserEntityFile;
import com.misys.portal.webservices.apis.config.RestAPIConstants;

public class CIBSecureEmailPortlet extends SecureEmailPortlet{
	
	private static final String EXPORT_TYPES = "exportTypes";

	private static final String ACTION_USER_DOWNLOAD_FILE = "ACTION_USER_DOWNLOAD_FILE";

	private static final String CHEQUE_DATA = "chequeData";

	private static final String XSL_GENERALDETAILS_INQUIRY_CUSTOMER_REF_NO = "XSL_GENERALDETAILS_INQUIRY_CUSTOMER_REF_NO";

	private static final String XSL_CHEQUEDETAILS_RETURN_CHEQUE_TYPE = "XSL_CHEQUEDETAILS_RETURN_CHEQUE_TYPE";

	private static final String RTNCHQ_TYPE = "rtnchqType";

	private static final String CUSTOMER_NO = "customerNo";

	private static final String XSL_GENERALDETAILS_CUST_NO = "XSL_GENERALDETAILS_CUST_NO";

	private static final String CUSTOMER_REF_NO = "customerRefNo";

	private static final String XSL_CHEQUEDETAILS_CHEQUE_TYPE = "XSL_CHEQUEDETAILS_CHEQUE_TYPE";

	private static final String CHQ_TYPE = "chqType";

	private static final String CHQ_RANGE = "chqRange";

	private static final String CHQ_NUMBER_TO = "chqNumberTo";

	private static final String XSL_GENERALDETAILS_INQUIRY_CHEQUE_NUMBER_FROM = "XSL_GENERALDETAILS_INQUIRY_CHEQUE_NUMBER_FROM";

	private static final String CHQ_NUMBER_FROM = "chqNumberFrom";

	private static final String XSL_GENERALDETAILS_CHQ_DATE = "XSL_GENERALDETAILS_CHQ_DATE";

	private static final String CHQ_DATE = "chqDate";

	private static final String MATURITY_TO = "maturityTo";

	private static final String XSL_GENERALDETAILS_CHEQUE_NUMBER_TO = "XSL_GENERALDETAILS_CHEQUE_NUMBER_TO";

	private static final String MAT_DATE_TO = "matDateTo";

	private static final String MATURITY_FROM = "maturityFrom";

	private static final String XSL_GENERALDETAILS_MATURITY_RANGE = "XSL_GENERALDETAILS_MATURITY_RANGE";

	private static final String MAT_DATE_FROM = "matDateFrom";

	private static final String XSL_GENERALDETAILS_VALUE_DATE_CHQ = "XSL_GENERALDETAILS_VALUE_DATE_CHQ";

	private static final String VALUEDATE2 = "valuedate";

	private static final String DATE_FORMAT = "DATE_FORMAT";

	private static final Logger LOG = LoggerFactory.getLogger(CIBSecureEmailPortlet.class);

	public static final String IMG_SEARCH = "SEARCH";
	
	public static final String CHEQUE_NUMBER_COLUMN = "CHEQUE_NUMBER";
	
	public static final String BANKNAME = "BANKNAME";
	
	public static final String TRANS_DATE_COLUMN = "TRANS_DATE";
	
	private static final String CHQ_DATE_COLUMN = "CHQ_DATE";
	
	private static final String MAT_DATE_COLUMN = "MAT_DATE";
	
	private static final String ACCOUNT_NO_COLUMN = "ACCOUNT_NO";
	
	private static final String CHQ_AMOUNT_COLUMN = "CHQ_AMOUNT";
	
	private static final String CHQ_STATUS_COLUMN = "CHEQUE_STATUS";
	
	private static final String RETURN_CHEQUE_COLUMN = "RETURN_CHEQUE";
	
	private static final String IMMEDIATE_CHEQUE_COLUMN = "IMMEDIATE_CHEQUE";

	private static final String CURRENCY_CHEQUE_COLUMN = "CURRENCY_CHEQUE";
	
	private static final String RETURN_SESSION_CHEQUE_COLUMN = "RETURN_SESSION";
	
	private static final String PRINT_CHEQUE_COLUMN = "PRINT_CHEQUE";

	private static final String FILE_HASH_CODE = "file_hash_code";

	private static final String ENTITY_CHECK_FILE_HASH_VALUE = "entity_check_file_hash_value";

	private static final String CHECK_FILE_HASH_VALUE = "check_file_hash_value";

	private static final String ORGINAL_DATE_CREATION = "org_file_creation";

	private static final String UPLOAD_TIME = "upload_time";

	private static final String FILE_SIZE = "file_size";

	private static final String FILE_NAME = "file_name";

	private static String FILE_UPLOAD_HASHCODE = "";

	public static final String CHEQUE_BOOK_REQUEST_MIN = "CHEQUE_BOOK_REQUEST_MIN";

	public static final String CHEQUE_BOOK_REQUEST_MAX = "CHEQUE_BOOK_REQUEST_MAX";

	public static final String NO_OF_CHEQUE_BOOKS_REQUESTED = "no_of_cheque_books";

	protected static final String AVAIL_PRODUCTS = "avail_products";

	protected static final String FORMAT = "format";

	public static final String LISTDEF_FOLDER = "cash/listdef/customer/FT/";

	private final ElementContainer hiddenParameters = new ElementContainer();

	/**
	 * get data grid headers for cheque status
	 *
	 * @param language
	 * @return
	 */

	 

	private static DataGridHeader[] getDataGridHeaders(final String language, RunData rundata)
	{
		GTPUser user = (GTPUser) rundata.getUser();
		List headers = new ArrayList();
		DataGridHeader chqNumberHeader = new DataGridHeader(CHEQUE_NUMBER_COLUMN, "35%",
				Localization.getGTPString(language, CHEQUE_NUMBER_COLUMN),
				"misys.grid.formatHTMLInteger");
		chqNumberHeader.addAttribute("classes", "align-center");
		headers.add(chqNumberHeader);
		if (GTPSecurity.isGroupCustomer(user))
		{
			DataGridHeader bankNameHeader = new DataGridHeader(BANKNAME, "35%",
					Localization.getGTPString(language, BANKNAME), "misys.grid.formatHTML");
			bankNameHeader.addAttribute("classes", "align-center");
			headers.add(bankNameHeader);
		}
		
		DataGridHeader chqDateHeader = new DataGridHeader(CHQ_DATE_COLUMN, "35%",
				Localization.getGTPString(language, CHQ_DATE_COLUMN), "misys.grid.formatHTML");
		chqDateHeader.addAttribute("classes", "align-center");
		headers.add(chqDateHeader);
		
		DataGridHeader transactionDateHeader = new DataGridHeader(TRANS_DATE_COLUMN, "35%",
				Localization.getGTPString(language, TRANS_DATE_COLUMN), "misys.grid.formatHTML");
		transactionDateHeader.addAttribute("classes", "align-center");
		headers.add(transactionDateHeader);
		
		DataGridHeader maturityDateHeader = new DataGridHeader(MAT_DATE_COLUMN, "35%",
				Localization.getGTPString(language, MAT_DATE_COLUMN), "misys.grid.formatHTML");
		maturityDateHeader.addAttribute("classes", "align-center");
		headers.add(maturityDateHeader);			

		DataGridHeader chqStatusHeader = new DataGridHeader(CHQ_STATUS_COLUMN, "35%",
				Localization.getGTPString(language, CHQ_STATUS_COLUMN), "misys.grid.formatHTML");
		chqStatusHeader.addAttribute("classes", "align-center");
		headers.add(chqStatusHeader);
		
		DataGridHeader accountNoHeader = new DataGridHeader(ACCOUNT_NO_COLUMN, "35%",
				Localization.getGTPString(language, ACCOUNT_NO_COLUMN), "misys.grid.formatHTML");
		accountNoHeader.addAttribute("classes", "align-center");
		headers.add(accountNoHeader);
		
		DataGridHeader chqAmountHeader = new DataGridHeader(CHQ_AMOUNT_COLUMN, "35%",
				Localization.getGTPString(language, CHQ_AMOUNT_COLUMN), "misys.grid.formatHTML");
		chqAmountHeader.addAttribute("classes", "align-center");
		headers.add(chqAmountHeader);
		
		DataGridHeader returnChequeHeader = new DataGridHeader(RETURN_CHEQUE_COLUMN, "35%",
				Localization.getGTPString(language, RETURN_CHEQUE_COLUMN), "misys.grid.formatHTML");
		returnChequeHeader.addAttribute("classes", "align-center");
		headers.add(returnChequeHeader);
		

		DataGridHeader immediateHeader = new DataGridHeader(IMMEDIATE_CHEQUE_COLUMN, "35%",
				Localization.getGTPString(language, IMMEDIATE_CHEQUE_COLUMN), "misys.grid.formatHTML");
		immediateHeader.addAttribute("classes", "align-center");
		headers.add(immediateHeader);
		
		
		
		DataGridHeader currencyHeader = new DataGridHeader(CURRENCY_CHEQUE_COLUMN, "35%",
				Localization.getGTPString(language, CURRENCY_CHEQUE_COLUMN), "misys.grid.formatHTML");
		currencyHeader.addAttribute("classes", "align-center");
		headers.add(currencyHeader);
		
		DataGridHeader printoutHeader = new DataGridHeader(PRINT_CHEQUE_COLUMN, "35%",
				Localization.getGTPString(language, PRINT_CHEQUE_COLUMN), "misys.grid.formatHTML");
		printoutHeader.addAttribute("classes", "align-center");
		headers.add(printoutHeader);
		
//		DataGridHeader returnSessionHeader = new DataGridHeader(RETURN_SESSION_CHEQUE_COLUMN, "35%",
//				Localization.getGTPString(language, RETURN_SESSION_CHEQUE_COLUMN), "misys.grid.formatHTML");
//		returnSessionHeader.addAttribute("classes", "align-center");
//		headers.add(returnSessionHeader);
		
		return (DataGridHeader[]) headers.toArray(new DataGridHeader[0]);
	}

	public static String bulkMapperListAsXML(RunData data) throws GTPException
	{
		CompanySet relations = GTPSecurity.getRelations(GTPSecurity.getCompany(((GTPUser) data.getUser()).getCompany_abbv_name()));

		StringBuilder mapperListAsXml = new StringBuilder();
		Iterator iterator = relations.elements();
		while (iterator.hasNext())
		{
			GTPCompany tmpBank = (GTPCompany) iterator.next();
			tmpBank.getAbbv_name();
			mapperListAsXml.append(CIBBulkFileUploadUtils.getMapperListAsXml(data, tmpBank));
		}
		return mapperListAsXml.toString();
	}
	

	private void initializeTopicDetails(SecureEmailFile theFile, RunData data)

	{
		String topicId = "";
		String emailId = "";
		String topicDescription = "";
		String bankAbbvName = "";
		String mainBankAbbvName = "";
		StringBuilder xmlBuffer = new StringBuilder();
		ParameterKey keys = new ParameterKey();
		String topicLanguage = "";
		String language = ((GTPUser) data.getUser()).getLanguage();
		keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
		if (BusinessCodes.N047_SEEML.equals(theFile.getSub_product_code().getValue()))
		{
			keys.setParm_id(Parameters.SECURE_EMAIL_TOPICS);
		}
		else
		{
			keys.setParm_id(Parameters.CONTACT_HELPDESK);
		}
		keys.setCompany_id(ParameterKey.KEY_NOT_SET);
		if (theFile.getMain_bank_abbv_name() != null)
		{
			mainBankAbbvName = theFile.getMain_bank_abbv_name().getValue();
		}

		try
		{
			for (Iterator itr = ParameterData.retrieveAllParameterSet(keys).iterator(); itr.hasNext();)
			{
				ParameterData paramData = (ParameterData) itr.next();
				topicId = paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_1);

				emailId = paramData.getData(ParameterData.PARAMETER_DATA_1);
				topicDescription = paramData.getData(ParameterData.PARAMETER_DATA_2);
				topicLanguage = paramData.getData(ParameterData.PARAMETER_DATA_3);
				bankAbbvName = paramData.getKeys().getKey(ParameterKey.PARAMETER_KEY_2);
				if ((bankAbbvName != null)
						&& (bankAbbvName.equals(mainBankAbbvName) || bankAbbvName.contains(ParameterKey.KEY_NOT_SET)) && StringUtils.endsWithIgnoreCase(topicLanguage, language))
				{
					xmlBuffer.append("<contact_helpdesk>");
					xmlBuffer.append("<topic_id>").append(topicId).append("</topic_id>");
					xmlBuffer.append("<emailId>").append(emailId).append("</emailId>");
					xmlBuffer.append("<topic_description>")
							.append(topicDescription)
							.append("</topic_description>");
					xmlBuffer.append("</contact_helpdesk>");
				}
			}
		}
		catch (GTPException e)
		{
			new GTPException(e);
		}
		XMLTextField contactHelpdeskField = (XMLTextField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		contactHelpdeskField.setValue(xmlBuffer.toString());
		contactHelpdeskField.setName("contact_helpdesk");
		theFile.getPresentationFields().addField("contact_helpdesk", contactHelpdeskField);

	}
	
	/**
	 * The Method creates a new file upload form for bulk file upload
	 *
	 * @return org.apache.ecs.ElementContainer
	 * @param data org.apache.turbine.util.RunData
	 */

	public ElementContainer initiateBulkFileUploadFromScratch(RunData data)
	{
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		GTPUser user = (GTPUser) data.getUser();
		// Connection con = null;
		// Statement stmt = null;
		StringBuilder query = new StringBuilder();
		try
		{
			// master object
			TransactionProductFile scratchFile = ProductFactory.newTransactionProductFile(BusinessCodes.N001_SE);

			scratchFile.defaultValues(data, BusinessCodes.N001_SE);
			((SecureEmailFile) scratchFile).getSecureEmail()
					.getSub_product_code()
					.setValue(BusinessCodes.N047_BKUPL);
			// Define default stylesheet
			scratchFile.initializeListOfMainBanks(data);
			String stylesheet = URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_URL;
			String bankAbbvName = scratchFile.getMain_bank_abbv_name().getValue();

			BulkUploadFileFormatService service = (BulkUploadFileFormatService) TurbineServices.getInstance()
					.getService(BulkUploadFileFormatService.SERVICE_NAME);
			String serviceformat = service.getServiceFormat();

			Map dic = new HashMap();
			dic.put(OPTION, option);
			dic.put(
					TechnicalResourceProvider.IS_MULTIBANK,
						GTPSecurity.isGroupCustomer(user) ? BusinessCodes.N034_YES
								: BusinessCodes.N034_NO);

			StringBuilder xmlString = new StringBuilder();

			XMLTextField fieldAvailProducts = (XMLTextField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			fieldAvailProducts.setValue(bulkMapperListAsXML(data));
			fieldAvailProducts.setName(AVAIL_PRODUCTS);
			scratchFile.getPresentationFields().addField(AVAIL_PRODUCTS, fieldAvailProducts);

			XMLTextField fileformat = (XMLTextField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			fileformat.setValue(serviceformat);
			fileformat.setName(FORMAT);
			scratchFile.getPresentationFields().addField(FORMAT, fileformat);

			XMLTextField field = (XMLTextField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			field.setValue(xmlString.toString());
			field.setName("upload_file_type");
			scratchFile.getPresentationFields().addField("upload_file_type", field);
			IntegerField iField = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			iField.setValue(new Integer(user.getEntities(BusinessCodes.N001_SE).size()));
			iField.setName(XML_ENTITIES_NODE);
			scratchFile.getPresentationFields().addField(XML_ENTITIES_NODE, iField);
			
			/////////Upload Template
			int companyId = ((GTPUser) data.getUser()).getCompanyId();

			// get list of import types.
			UploadTemplate[] uploadTemplates = UploadTemplate.getExecutableInstances(companyId);

			StringBuffer xml = new StringBuffer();
			for (int i = 0; i < uploadTemplates.length; i++)
			{
				UploadTemplate uploadTemplate = uploadTemplates[i];
				xml.append("<upload_template>");
				xml.append("<"+uploadTemplate.getUpload_template_id().getName() +">"+ uploadTemplate.getUpload_template_id().getValue() +"</"+uploadTemplate.getUpload_template_id().getName() +">");
				xml.append("<"+uploadTemplate.getName().getName() +">"+ uploadTemplate.getName().getValue() +"</"+uploadTemplate.getName().getName() +">");
				xml.append("<"+uploadTemplate.getProduct_code().getName() +">"+ uploadTemplate.getProduct_code().getValue() +"</"+uploadTemplate.getProduct_code().getName() +">");
				xml.append("</upload_template>");
			}

			// add the XML to the file
			XMLTextField yfield = (XMLTextField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
			yfield.setValue(xml.toString());
			yfield.setName(TechnicalResourceProvider.XML_UPLOAD_TYPE_NODE);
			scratchFile.getPresentationFields().addField(
					TechnicalResourceProvider.XML_UPLOAD_TYPE_NODE,
						yfield);

			/////////Upload Template


			// Return result
			return ProductTool.parseToECS(scratchFile, data, stylesheet, dic);
		}
		catch (Exception e)
		{
			GTPException gtpException = new GTPException(data, "List of Static Accounts -"
					+ query.toString(), e);
			return gtpException.toECS(((GTPUser) data.getUser()).getLanguage(), RETRIEVE_ERROR_MSG);
		}

	}
	

	
	
	
	

	/**
	 * /** get cheque status list
	 *
	 * @throws GTPException
	 */

	public ElementContainer inquiryChqStatus(RunData rundata) throws GTPException
	{
		GTPUser user = (GTPUser) rundata.getUser();
		String option = rundata.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String language = user.getLanguage();
		String bank_abbv_name = rundata.getParameters().getString("customer_bank");
		ElementContainer divRoot = new ElementContainer();
		String isMultiBank = GTPSecurity.isGroupCustomer(user) ? "true" : "false";

		String companyAbbvName = user.getCompany_abbv_name();

		// 1. Prepare the search form rows
		FormFieldRow[] searchFormRows = new FormFieldRow[30];
		int index = 0;
		Span span = new Span(Localization.getGTPString(language, "REQUIRED_PREFIX"));
		span.setClass("required-field-symbol");
		// Entity
		List<UserEntity> userEntities = UserEntityFile.retrieveFromUserWithEntityName(user.getIdAsString());
		int currentUserEntityCount = userEntities.size();
		if (userEntities.size() > 0)
		{
			FormFieldRow entityRow = new FormFieldRow("entity", span
					+ Localization.getGTPString(language, "ENTITY_LABEL"));
			ValidationTextBox entityTextBox = new ValidationTextBox("entity");
			entityTextBox.addAttribute("size", "35");
			entityTextBox.addAttribute("maxlength", "35");
			entityTextBox.addAttribute("readonly", "true");
			entityTextBox.addAttribute("required", "true");
			Entity entity = null;
			List<Entity> entities = user.getEntities(BusinessCodes.N001_SE, option);
			
			if ((1 == entities.size()))
			{
				entity = entities.get(0);
				if (entity != null)
				{
					entityTextBox.addAttribute("value", entity.getAbbv_name().getStringValue());
				}
			}
			entityRow.addElement(entityTextBox);
			if (entity == null)
			{
				IMG aEntity = new IMG(ImageResourceProvider.getImage(IMG_SEARCH)).setBorder(0);
				aEntity.setTitle(Localization.getGTPString(language, "ACTION_USER_ENTITY"));
				aEntity.setAlt(Localization.getGTPString(language, "ACTION_USER_ENTITY"));

				A anchorEntity = new A().setHref(
						"javascript:misys.showEntityDialog('entity',\"['entity',"
								+ "'entityName','entityAddrLine1','entityAddrLine2','entityDom']\",'SE','USER', '"
									+ companyAbbvName
									+ "', '','', 'width:650px;height:350px;', '"
									+ Localization.getGTPString(language, "TABLE_SUMMARY_ENTITIES_LIST")
									+ "','COCQI','','','')")
						.addElement(aEntity);
				entityRow.addElement(anchorEntity);
			}
			searchFormRows[index++] = entityRow;

		}

		// Bank Name
		if (GTPSecurity.isGroupCustomer(user))
		{
			FormFieldRow bankNameRow = new FormFieldRow("customer_bank",
					span + Localization.getGTPString(language, "BANK_NAME"));

			Div scripts = new Div();

			// Bank or bank group
			FilteringSelect bankNames = new FilteringSelect("customer_bank");

			bankNameRow.addElement(bankNames);
			StringBuilder entityBanksMap = Utils.getEntityBanksJSONforScript(rundata,currentUserEntityCount);
			scripts.addElement(
					"<script>"
							+ "dojo.ready(function(){"
								+ "misys._config = misys._config || {};"
								+ "dojo.mixin(misys._config, {"
								+ "entityBanksMap : "
								+ entityBanksMap
								+ "}); "
								+ "}); "
								+ "</script>");
			scripts.addElement(
					"<script>"
							+ "dojo.ready(function(){"
								+ "misys._config = misys._config || {};"
								+ "dojo.mixin(misys._config, {"
								+ "isMultiBank : "
								+ isMultiBank
								+ "}); "
								+ "}); "
								+ "</script>");
			bankNameRow.addElement(scripts);
			TextBox field = new TextBox("customer_bank_hidden");
			if (bank_abbv_name != null)
			{
				field.setValue(bank_abbv_name);
			}
			field.setType("hidden");
			bankNameRow.addElement(field);
			searchFormRows[index++] = bankNameRow;
		}
		// Account Number
		FormFieldRow row = new FormFieldRow("account_no", span
				+ Localization.getGTPString(language, "ACCOUNT_NUMBER_LABEL"));
		ValidationTextBox field = new ValidationTextBox("account_no");
		field.addAttribute("size", "20");
		field.addAttribute("maxlength", "19");
		field.addAttribute("readonly", "true");
		field.addAttribute("required", "true");
		field.setStyle("width: 20em");

		// Account currency
		TextBox ccyField = new TextBox("act_cur_code");
		ccyField.addAttribute("type", "hidden");

		TextBox hidden = new TextBox(field.getAttribute("name"));
		hidden.addAttribute("type", "hidden");
		this.hiddenParameters.addElement(hidden);

		IMG aAcctNumber = new IMG(ImageResourceProvider.getImage("SEARCH")).setBorder(0);
		aAcctNumber.setTitle(Localization.getGTPString(language, "XSL_ALT_ACCOUNT"));
		aAcctNumber.setAlt(Localization.getGTPString(language, "XSL_ALT_ACCOUNT"));

		row.addElement(field);
		row.addElement(ccyField);
		A anchorAcctNum = new A().setHref(
				"javascript:misys.showSearchUserAccountsDialog('useraccount',\"['act_name',"
						+ "'"
							+ "account_no"
							+ "','act_cur_code','act_description','act_pab','act_product_types']\",'','entity', '','SE:COCQI','width:650px;height:400px;', '"
							+ Localization.getGTPString(language, "TABLE_SUMMARY_LIST_OF_USER_ACCOUNTS")
							+ "','&amp;ownerType=')")
				.addElement(aAcctNumber);

		row.addElement(anchorAcctNum);

		searchFormRows[index++] = row;
		
		//AB Customization Starts
		//Chq Date Entry Range Starts
		String datePatternConstraint = "{datePattern:'"
				+ Localization.getGTPString(language, DATE_FORMAT)
					+ "'}";
		FormFieldRow issueFromRow = new FormFieldRow("issueFrom", Localization.getGTPString(
				language,
					"XSL_GENERALDETAILS_ISSUE_DATE_RANGE"));
		TextBox issueFrom = new TextBox("issueFrom");
		issueFrom.addAttribute("dojoType", "dijit.form.DateTextBox");
		issueFrom.addAttribute("constraints", datePatternConstraint);
		issueFrom.setClass("small");
		issueFromRow.setClass("inlineBlock");
		issueFromRow.addElement(issueFrom);
		searchFormRows[(index++)] = issueFromRow;

		TextBox issueTo = new TextBox("issueTo");
		issueTo.addAttribute("dojoType", "dijit.form.DateTextBox");
		issueTo.addAttribute("constraints", datePatternConstraint);
		issueTo.setClass("small");
		issueTo.setStyle("margin-left:20px;");
		issueFromRow.setClass("inlineBlock");
		issueFromRow.addElement(issueTo);
		searchFormRows[(index++)] = issueFromRow;

			//Chq Date Entry Range ends
//		Customization Start
		//Value Date
		String datePatternConstraint1 = "{datePattern:'"
				+ Localization.getGTPString(language, DATE_FORMAT)
					+ "'}";
		FormFieldRow valuedaterow = new FormFieldRow(VALUEDATE2, Localization.getGTPString(
				language,
					XSL_GENERALDETAILS_VALUE_DATE_CHQ));
		TextBox valuedate = new TextBox(VALUEDATE2);
		valuedate.addAttribute("dojoType", "dijit.form.DateTextBox");
		valuedate.addAttribute("constraints", datePatternConstraint1);
		valuedate.setClass("small");
		//valuedaterow.setClass("inlineBlock");
		valuedaterow.addElement(valuedate);
		searchFormRows[(index++)] = valuedaterow;

			//Value Date ends
		
		//Maturity Date Starts
				String datePatternConstraint2 = "{datePattern:'"
						+ Localization.getGTPString(language, DATE_FORMAT)
							+ "'}";
				FormFieldRow maturityFromRow = new FormFieldRow(MAT_DATE_FROM, Localization.getGTPString(
						language,
							XSL_GENERALDETAILS_MATURITY_RANGE));
				TextBox maturityFrom = new TextBox(MATURITY_FROM);
				maturityFrom.addAttribute("dojoType", "dijit.form.DateTextBox");
				maturityFrom.addAttribute("constraints", datePatternConstraint2);
				maturityFrom.setClass("small");
				maturityFromRow.setClass("inlineBlock");
				maturityFromRow.addElement(maturityFrom);
				searchFormRows[(index++)] = maturityFromRow;
				

				FormFieldRow maturityToRow = new FormFieldRow(MAT_DATE_TO, Localization.getGTPString(
						language,
							XSL_GENERALDETAILS_CHEQUE_NUMBER_TO));
				
				TextBox maturityTo = new TextBox(MATURITY_TO);
				maturityTo.addAttribute("dojoType", "dijit.form.DateTextBox");
				maturityTo.addAttribute("constraints", datePatternConstraint2);
				maturityTo.setClass("small");
				maturityTo.setStyle("margin-left:20px;");
				maturityToRow.addElement(maturityTo);
				maturityToRow.setClass("inlineBlock");
				searchFormRows[index++] = maturityToRow;
				

					//Maturity Date ends
		
				//Cheque Date Starts
				String datePatternConstraint3 = "{datePattern:'"
						+ Localization.getGTPString(language, DATE_FORMAT)
							+ "'}";
				FormFieldRow chqDaterow = new FormFieldRow(CHQ_DATE, Localization.getGTPString(
						language,
							XSL_GENERALDETAILS_CHQ_DATE));
				TextBox chqDate = new TextBox(CHQ_DATE);
				chqDate.addAttribute("dojoType", "dijit.form.DateTextBox");
				chqDate.addAttribute("constraints", datePatternConstraint3);
				chqDate.setClass("small");
				//valuedaterow.setClass("inlineBlock");
				chqDaterow.addElement(chqDate);
				searchFormRows[(index++)] = chqDaterow;

					//Cheque Date ends
		
		// Cheque Numbers
		FormFieldRow chqNumberFromRow = new FormFieldRow(CHQ_NUMBER_FROM, span
				+ Localization.getGTPString(language, XSL_GENERALDETAILS_INQUIRY_CHEQUE_NUMBER_FROM));
		ValidationTextBox chqNumberFrom = new ValidationTextBox(CHQ_NUMBER_FROM);
		chqNumberFrom.addAttribute("size", "6");
		chqNumberFrom.addAttribute("maxlength", "6");
		chqNumberFrom.addAttribute("required", "true");
		chqNumberFrom.addAttribute("regExp", "[0-9]{1,6}");
		chqNumberFrom.setClass("x-small");
		chqNumberFromRow.addElement(chqNumberFrom);
		chqNumberFromRow.setClass("inlineBlock");
		searchFormRows[index++] = chqNumberFromRow;

		FormFieldRow chqNumberToRow = new FormFieldRow(CHQ_NUMBER_TO, Localization.getGTPString(
				language,
					XSL_GENERALDETAILS_CHEQUE_NUMBER_TO));
		ValidationTextBox chqNumberTo = new ValidationTextBox(CHQ_NUMBER_TO);
		chqNumberTo.addAttribute("size", "6");
		chqNumberTo.addAttribute("maxlength", "6");
		chqNumberTo.addAttribute("regExp", "[0-9]{1,6}");
		chqNumberTo.setClass("x-small");
		chqNumberToRow.addElement(chqNumberTo);
		chqNumberToRow.setClass("inlineBlock");
		searchFormRows[index++] = chqNumberToRow;

		FormFieldRow chqRangeRow = new FormFieldRow(CHQ_RANGE, "");
		TextBox chqRange = new TextBox(CHQ_RANGE);
		try
		{
			// Fetch Cheque Book Number Range Configuration from DB
			Map<String, String> chequeBookNumberRangeConfigMap = FundTransferUtils.getChequeBookNumberRangeConfiguration();
			if (chequeBookNumberRangeConfigMap.size() > 0)
			{
				chqRange.addAttribute(
						"value",
							chequeBookNumberRangeConfigMap.get(FundTransferUtils.CHEQUE_BOOK_NUMBER_RANGE));
			}
			else
			{
				new GTPException(null, "Cheque Book Number Range Configuration Missing");
			}
		}
		catch (GTPException e)
		{
			new GTPException(null, "Cheque Book Number Range Configuration Missing", e);
			}

		chqRange.addAttribute("type", "hidden");
		chqRangeRow.addElement(chqRange);
		searchFormRows[index++] = chqRangeRow;
		
		
		
		// Cheque Type
		FormFieldRow chqTypeRow = new FormFieldRow(CHQ_TYPE, span
				+ Localization.getGTPString(language, XSL_CHEQUEDETAILS_CHEQUE_TYPE));
		Option emptyOption = new Option("*").addElement(" ");
		
		Option postDated = new Option(ClientConstants.N115_POST_DATED).addElement(Localization.getDecode(
				language,
					"N115",
					ClientConstants.N115_POST_DATED));
		Option chqUCollect = new Option(ClientConstants.N115_CHQ_UNDER_COLLECT).addElement(Localization.getDecode(
				language,
					"N115",
					ClientConstants.N115_CHQ_UNDER_COLLECT));
		Option chqCollect1 = new Option(ClientConstants.N115_CHQ_COLLECT).addElement(Localization.getDecode(
				language,
					"N115",
					ClientConstants.N115_CHQ_COLLECT));
//		Option chqReject1 = new Option(BusinessCodes.N115_CHQ_REJECT).addElement(Localization.getDecode(
//				language,
//					"N115",
//					BusinessCodes.N115_CHQ_REJECT));

		FilteringSelect chequeTypes = new FilteringSelect(CHQ_TYPE);
		chequeTypes.addElement(emptyOption);
		chequeTypes.addElement(postDated);
		chequeTypes.addElement(chqUCollect);
		chequeTypes.addElement(chqCollect1);
		//chequeTypes.addElement(chqReject1);
		chequeTypes.addAttribute("size", "35");
		chequeTypes.addAttribute("maxlength", "35");
		chqTypeRow.addElement(chequeTypes);
		searchFormRows[index++] = chqTypeRow;
		
		//Customer Number
		FormFieldRow customerNoRow = new FormFieldRow(CUSTOMER_REF_NO, Localization.getGTPString(
				language,
					XSL_GENERALDETAILS_CUST_NO));
		TextBox customerNo = new TextBox(CUSTOMER_NO);
		customerNo.addAttribute("size", "10");
		customerNo.addAttribute("maxlength", "20");
		customerNoRow.addElement(customerNo);
		searchFormRows[(index++)] = customerNoRow;

		//end 
		
		//Return Cheque
		
		FormFieldRow rtnchqTypeRow = new FormFieldRow(RTNCHQ_TYPE, span
				+ Localization.getGTPString(language, XSL_CHEQUEDETAILS_RETURN_CHEQUE_TYPE));
		Option emptyOption1 = new Option("*").addElement(" ");
		emptyOption1.addElement((Element) new Option("00").addElement("Y"));
		emptyOption1.addElement((Element) new Option("01").addElement("N"));

		FilteringSelect rtnchequeTypes = new FilteringSelect(RTNCHQ_TYPE);
		rtnchequeTypes.addElement(emptyOption1);
		rtnchequeTypes.addElement(emptyOption1);
		rtnchequeTypes.addElement(emptyOption1);
		rtnchequeTypes.addAttribute("size", "35");
		rtnchequeTypes.addAttribute("maxlength", "35");
		rtnchqTypeRow.addElement(rtnchequeTypes);
		searchFormRows[index++] = rtnchqTypeRow;
		
		//end
		
		//Reference Number
		FormFieldRow customerRefNoRow = new FormFieldRow(CUSTOMER_REF_NO, Localization.getGTPString(
				language,
					XSL_GENERALDETAILS_INQUIRY_CUSTOMER_REF_NO));
		TextBox customerRefNo = new TextBox(CUSTOMER_REF_NO);
		customerRefNo.addAttribute("size", "10");
		customerRefNo.addAttribute("maxlength", "20");
		customerRefNoRow.addElement(customerRefNo);
		searchFormRows[(index++)] = customerRefNoRow;
		
		
		
		
		// Disclaimers for cheque / cashier order inquiry
		FormFieldRow disclaimer = new FormFieldRow("disclaimer", "");
		Div chqInquiryDiv = new Div();
		chqInquiryDiv.addElement(Localization.getGTPString(language, "XSL_CHQ_INQUIRY_DISCLAIMER"));
		chqInquiryDiv.setClass("cochqDisclaimer");
		chqInquiryDiv.setID("chq_inquiry_disclaimer");
		chqInquiryDiv.addAttribute("style", "display:none;");
		disclaimer.addElement(chqInquiryDiv);

		Div coInquiryDiv = new Div();
		coInquiryDiv.addElement(Localization.getGTPString(language, "XSL_CO_INQUIRY_DISCLAIMER"));
		coInquiryDiv.setClass("cochqDisclaimer");
		coInquiryDiv.setID("co_inquiry_disclaimer");
		coInquiryDiv.addAttribute("style", "display:none;");
		disclaimer.addElement(coInquiryDiv);

		searchFormRows[index++] = disclaimer;
		
		
		// Export Start
				
		FormFieldRow exportFile = new FormFieldRow(EXPORT_TYPES, "");
		Div exportContainer = new Div();
		exportContainer.setClass("widgetContainer clear exportContainer");

		DojoDropDownButton dropDownButton = new DojoDropDownButton();
		dropDownButton.addElement(new Span(Localization.getGTPString(
				language,
					ACTION_USER_DOWNLOAD_FILE)));
		dropDownButton.setStyle("float:right;");

		Div tooltipDialog = new Div();
		tooltipDialog.addAttribute("dojoType", "dijit.TooltipDialog");
		tooltipDialog.setStyle("outline: none;cursor:pointer;");
		tooltipDialog.setClass("toolTipFromDropDown");

		A pdfOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_PDF"));
		pdfOption.setOnClick("misys.exportListFormat('" + BusinessCodes.N031_EXPORT_PDF + "');");
		pdfOption.setID("pdfDownload");

		A csvOption = new A().addElement(Localization.getGTPString(language, "OUTPUT_FORMAT_CSV"));
		csvOption.setOnClick("misys.exportListFormat('" + BusinessCodes.N031_EXPORT_CSV + "');");
		csvOption.setID("csvDownload");

//		A mt940MsgOption = new A().addElement(Localization.getGTPString(
//				language,
//					"OUTPUT_FORMAT_MT940_MSG"));
//		mt940MsgOption.setOnClick("misys.exportListFormat('"
//				+ BusinessCodes.N031_EXPORT_SWIFT_MSG
//					+ "');");

		Div bookmarkContent = new Div();
		bookmarkContent.addElement(pdfOption)
				.addElement(new BR())
				.addElement(csvOption);		
		tooltipDialog.addElement(bookmarkContent);

		dropDownButton.addElement(tooltipDialog);
		exportContainer.addElement(dropDownButton);
		exportFile.addElement(exportContainer);
		searchFormRows[index++] = exportFile;

		// Export End
		
		FormFieldRow chequeDataRow= new FormFieldRow(CHEQUE_DATA, "");
		Div chequeDataDiv = new Div();
		chequeDataDiv.setClass("widgetContainer clear exportContainer");
		chequeDataDiv.addElement("Total No of Cheque = 100<br /> Total Amount = 90000");
		chequeDataRow.addElement(chequeDataDiv);
		chequeDataRow.addAttribute("display", "none");
		

		DataGridHeader[] headers = getDataGridHeaders(language, rundata);

		// Add the search form
		divRoot.addElement(getSearchForm(searchFormRows, "CHQINQ", rundata, false));
		divRoot.addElement(chequeDataRow);
		
		

		
		// Prepare custom attributes
		Map customAttributes = new HashMap();
		customAttributes.put("caption", Localization.getString(language, "TABLE_CAPTION_CHEQUE_LIST"));
		customAttributes.put("noDataMessage", Localization.getString(language, "TABLE_NO_CHEQUE"));
		customAttributes.put("loadingMessage", Localization.getString(language, "TABLE_LOADING_CHEQUE"));

		// Create the grid for the given store
		EnhancedDataGrid grid = new EnhancedDataGrid("chqInquiryGrid", headers, customAttributes);
		divRoot.addElement("<script>dojo.ready(function(){dojo.require('misys.binding.cash.create_chqService');});</script>");
		// divRoot.addElement(grid);
		Div chqInquiryGridDIV = new Div();
		chqInquiryGridDIV.setID("chq_inquiry_grid_div");
		chqInquiryGridDIV.setStyle("display:none;overflow:visible;");
		chqInquiryGridDIV.addElement(grid);
		divRoot.addElement("<br/>");
		divRoot.addElement(chqInquiryGridDIV);
		
		divRoot.addElement("<br/>");
		//Customization Ends
		return divRoot;

	}

	/**
	 * submit the bulk file upload transaction
	 *
	 * @param data
	 * @return
	 * @throws Exception
	 */
	public ConcreteElement submitBulkFileUploadSE(RunData data) throws Exception
	{
		GTPUser user = (GTPUser) data.getUser();
		
		String language = user.getLanguage();
		String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
		String xmlString = data.getParameters().getString(TechnicalResourceProvider.DOCUMENT_DATA);
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String tnxTypeCode = data.getParameters()
				.getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String fileHashCode = null;
		Long fileSize = null;
		String fileName = null;
		TransactionProductFile theFile = null;
		try
		{
			// Build main file
			theFile = ProductFactory.newTransactionProductFile(
					BusinessCodes.N001_SE,
						xmlString,
						user.getLanguage(),
						mode);
			theFile.populateAttachments(data.getParameters().get("attids"));
			theFile.getSub_product_code().setValue(BusinessCodes.N047_BKUPL);
			String[] buffer = data.getParameters().get("attids").split("\\|");
			if (data.getParameters().get("attids") != null)
			{
				for (String attId : buffer)
				{
					Attachment attachments = new Attachment();
					attachments.retrieveAttachmentsFromTnx(
							theFile.getRef_id().getStringValue(),
								theFile.getTnx_id().getStringValue(),
								attId);
					attachments.retrieveAttachmentData();
					fileSize = new Long(attachments.getFile_attachment().getValue().length);
					fileName = attachments.getFile_name().getStringValue();
					fileHashCode = getFileHashCode((SecureEmailFile) theFile, data, attId);
				}
			}
			// Validate file
			try
			{
				GTPSecurityCheck.validateFile(data, theFile);
			}
			catch (GTPBusinessValidationException e)
			{
				if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
					throw e;
				}
				// Populate error message from the exception
				ElementContainer root = new ElementContainer();
				root.addElement(e.getMessageFromKey(user.getLanguage()));
				return root;
			}
			// original file creation date time
			Date orgCreationDate = new Date();
			SimpleDateFormat sf = new SimpleDateFormat("HHmmss");
			String uploadTime = sf.format(orgCreationDate);
			// upload time field
			StringField uploadTimeStringField = new StringField(uploadTime.length());
			uploadTimeStringField.setValue(uploadTime);
			// Original creation date
			theFile.getProduct()
					.getObjectData()
					.addField(
							ORGINAL_DATE_CREATION,
								new DateField(new Timestamp(orgCreationDate.getTime())));
			String productGroup = theFile.getProduct().getObjectData().contains("product_group") ? theFile.getProduct().getObjectData().getField("product_group").getStringValue() : "";
			String payrollType =  theFile.getProduct().getObjectData().contains("payroll_type") ? theFile.getProduct().getObjectData().getField("payroll_type").getStringValue() : "";
			if("PAYMT".equals(productGroup))
			{
				theFile.getProduct().getObjectData().getField("file_type").setValue("PAYMT", language);
				if(theFile.getProduct().getObjectData().getField("upload_file_type").getStringValue()==null)
				theFile.getProduct().getObjectData().getField("upload_file_type").setValue("PAYMT", language);
			}
			if ("PAYRL".equals(productGroup) && "EMPL".equals(payrollType))
			{
				theFile.getProduct().getObjectData().getField("file_type").setValue("PAYRL_EMPL", language);
				if(theFile.getProduct().getObjectData().getField("upload_file_type").getStringValue()==null)
				theFile.getProduct().getObjectData().getField("upload_file_type").setValue("PAYRL_EMPL", language);
			}
			if ("PAYRL".equals(productGroup) && "EXEC".equals(payrollType))
			{
				theFile.getProduct().getObjectData().getField("file_type").setValue("PAYRL_EXEC", language);
				if(theFile.getProduct().getObjectData().getField("upload_file_type").getStringValue()==null)
				theFile.getProduct().getObjectData().getField("upload_file_type").setValue("PAYRL_EXEC", language);
			}
			theFile.getProduct().getObjectData().addField(UPLOAD_TIME, uploadTimeStringField);
			// by default set the authorization as authorized for all the users
			GTPAuthorisation authorised = new GTPAuthorisation(true);
			theFile.getProduct().getObjectData().addField(FILE_HASH_CODE, new StringField(fileHashCode));
			// set the size of the file as additional fields
			if (fileSize != null)
			{
				theFile.getProduct()
						.getObjectData()
						.addField(FILE_SIZE, new IntegerField(fileSize.intValue()));
			}
			// set the name of the file as additional field
			if (fileName != null)
			{
				theFile.getProduct().getObjectData().addField(FILE_NAME, new StringField(fileName));
			}
			// get the entity object to get the 'check_file_hash_value'
			String entityAbbvName = theFile.getEntity().getStringValue();
			if (StringUtils.isEmpty(entityAbbvName))
			{
				// with out entity scenario
				GTPCompany company = GTPSecurity.getCompany(theFile.getCompany_id().getValue());
				String checkFileHashValue = company.getCheckFileHashValue();
				// set the check file hash value to the file please note that the field name changed from
				// entity_check_file_hash_value to check_file_hash_value in the case of without entity
				if (!(StringUtils.isEmpty(checkFileHashValue)))
				{
					theFile.getProduct()
							.getObjectData()
							.addField(CHECK_FILE_HASH_VALUE, new StringField(checkFileHashValue));
				}
			}
			else
			{
				Entity entityObj = Entity
						.retrieveFromAbbvName(entityAbbvName, theFile.getCompany_id().getStringValue());
				// set the check file hash value to the file
				BulkField checkFileHashValueField = entityObj.getObjectData()
						.getField(CHECK_FILE_HASH_VALUE);
				if ((checkFileHashValueField != null)
						&& (!TechnicalResourceProvider.EMPTY_STRING
								.equals(checkFileHashValueField.getStringValue())))
				{
					theFile.getProduct()
							.getObjectData()
							.addField(
									ENTITY_CHECK_FILE_HASH_VALUE,
										new StringField(checkFileHashValueField.getStringValue()));
				}
			}
			theFile.saveFile(
					authorised,
						BusinessCodes.N001_SE,
						BindingCodesResourceProvider.OPERATION_SUBMIT,
						mode,
						tnxTypeCode,
						user);
			// Audit : MPS-59459 - Added Audit for Upload Button in Bulk File Upload screen.
			Audit.updateContext(data, theFile, BusinessCodes.N019_ACKNOWLEGMENT, true);
			// export file could be integrated into signProductFile/saveFile?
			data.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE, theFile);
			if (authorised.isAuthorised())
			{
				Object[] args =
				{ theFile.getRef_id().getStringValue() };
				// Build confirmation message
				if(RestAPIConstants.OPEN_API_CHANNEL.equals(channel))
				{
					data.getTemplateInfo().setTemp(RestAPIConstants.MESSAGE, DefaultResourceProvider.ACTION_UPLOAD_FILE_SUCCESSFULL);
				}
				return new GTPMessage(user.getLanguage(), "ACTION_UPLOAD_FILE_SUCCESSFULL", args);
			}
			else if (authorised.hasStatus(BusinessCodes.N078_DAILY_LIMIT_EXCEEDED))
			{
				if(RestAPIConstants.OPEN_API_CHANNEL.equals(channel))
				{
					data.getTemplateInfo().setTemp(RestAPIConstants.MESSAGE, BusinessCodes.N078_DAILY_LIMIT_EXCEEDED);
				}

				return GTPMessage.getDailyTransactionLimitMessage(data, theFile);
			}
			// Prepare the confirmation message with an hyperlink to open a popup window with the
			// capability to review the current unsigned transaction details
			if(RestAPIConstants.OPEN_API_CHANNEL.equals(channel))
			{
				data.getTemplateInfo().setTemp(RestAPIConstants.MESSAGE, BusinessCodes.N019_SIGN_FAILURE);
			}
			return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
		}
		catch (GTPBusinessValidationException e)
		{
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
				throw new GTPBusinessValidationException("Bulk Validation Error Message:" + e.getMessage(),e);
			}
			return new GTPMessage(language, e.getMessageKey(), e.getMessageArgs());
		}
		catch (GTPException gtpException)
		{
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
				throw gtpException;
			}
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		}
	}
	
	/**
	 * This method is used for retrieve unsaved draft
	 */

	public ConcreteElement openPendingSEFileUpload(RunData data)
	{						
		// parameters
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String referenceId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID);

		// new Financing Request file
		SecureEmailFile pendingFile = new SecureEmailFile();
		GTPUser user = (GTPUser) data.getUser();
		final Map dic = new HashMap();
		try
		{
			// retrieve pending file.
			pendingFile.retrieveFileFromTnx(referenceId, tnxId);
			
			// Check whether the user has access to the transaction
			if (!GTPSecurityCheck.checkUserAccessToTransaction(user, pendingFile))
			{
				throw new GTPException(data, "The user doesnot have access to the file - ref_id= "
						+ referenceId);
			}

			// choose the right stylesheet
			String stylesheet = null;
			if (BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
			{
				dic.put("displaymode", "edit");
				dic.put("mode", BindingCodesResourceProvider.MODE_DRAFT);

				stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_FILE_UPLOAD_URL;
			}
			else if (BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
			{
				// Set the displaymode to view, to switch the XSLT to view mode
				dic.put("displaymode", "view");
				dic.put("mode", BindingCodesResourceProvider.MODE_UNSIGNED);

				stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_FILE_UPLOAD_URL;
			}
			dic.put("nicknameEnabled", DefaultResourceProvider.NICKNAME_ENABLED);

			// Testing
			String subproduct = pendingFile.getSub_product_code().getValue();
			if (subproduct.equals("SFWD")
					|| subproduct.equals("SSPOT")
						|| subproduct.equals("SSWAP")
						|| subproduct.equals("DEL")
						|| subproduct.equals("TBIA")
						|| subproduct.equals("TBOA")
						|| subproduct.equals("TBSI")
						|| subproduct.equals("TBSO")
						|| subproduct.equals("EBBO")
						|| subproduct.equals("EBSO")
						|| subproduct.equals("SSUB"))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_FI_URL;
			}
			if(subproduct.equals("MFREG")){
				stylesheet = URLAliasesResourceProvider.STYLESHEET_SE_MFREG_DETAILS_URL;
			}
			pendingFile.initializeListOfMainBanks(data);
			IntegerField iField = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			iField.setValue(new Integer(user.getEntities(BusinessCodes.N001_SE).size()));
			iField.setName(XML_ENTITIES_NODE);
			pendingFile.getPresentationFields().addField(XML_ENTITIES_NODE, iField);
			// Encrypt the applicant reference in the transaction
			pendingFile.buildEncryptedApplicantReferenceIntoRequest();

			return ProductTool.parseToECS(pendingFile, data, stylesheet, dic);
		}
		catch (Exception e)
		{
			GTPException gtpException = new GTPException(data, "List of Reports", e);
			return gtpException.toECS(((GTPUser) data.getUser()).getLanguage(), RETRIEVE_ERROR_MSG);
		}

	}

	/**
	 * submit a file upload
	 */

	public ConcreteElement submitFileUploadSE(RunData data) throws Exception
	{
		GTPUser user = (GTPUser) data.getUser();
		String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
		String xmlString = data.getParameters().getString(TechnicalResourceProvider.DOCUMENT_DATA);
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String tnxTypeCode = data.getParameters().getString(
				TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		Long fileSize = null;

		SecureEmailFile theFile = null;
		try
		{
			// Build main file
			theFile = (SecureEmailFile) ProductFactory.newTransactionProductFile(
					BusinessCodes.N001_SE,
						xmlString,
						user.getLanguage(),
						mode);

			theFile.populateAttachments(data.getParameters().get("attids"));
			theFile.getSub_product_code().setValue(BusinessCodes.N047_ULOAD);

			// Validate file
			try
			{
				GTPSecurityCheck.validateFile(data, theFile);
			}
			catch (GTPBusinessValidationException e)
			{
				// Populate error message from the exception
				ElementContainer root = new ElementContainer();
				root.addElement(e.getMessageFromKey(user.getLanguage()));
				return root;
			}

			if (!uploadPermission(data))
			{
				LOG.error("The user: "
						+ user.getId()
							+ " does not have the permission: "
							+ " to upload the selected file ");
				return new GTPMessage(user.getLanguage(), "message.ko.genericFileUpload", null);
			}
			String buffer = data.getParameters().get("attids").toString();
			String[] buf = buffer.toString().split("\\|");
			if (data.getParameters().get("attids") != null)
			{
				for (String attId : buf)
				{
				Attachment attachments = new Attachment();
				attachments.retrieveAttachmentsFromTnx(
						theFile.getRef_id().getStringValue(),
							theFile.getTnx_id().getStringValue(),
								attId);
				attachments.retrieveAttachmentData();
				attachments.getFile_attachment().getValue();
				// This condition is add Don't force user to upload file
					if(attachments.getFile_attachment().getValue() != null)
					{
					fileSize = new Long(attachments.getFile_attachment().getValue().length);
	
						FILE_UPLOAD_HASHCODE = getFileHashCode(theFile, data, attId);
					}
					// End This condition is add Don't force user to upload file

				}

			}

			// Check if the user has enough privileges to release the file and
			// release it in that case after setting additional fields
			if (fileSize != null)
			{
				theFile.getProduct()
						.getObjectData()
						.addField(FILE_SIZE, new IntegerField(fileSize.intValue()));
			}

			GTPAuthorisation authorised = theFile.signProductFile(data, mode, tnxTypeCode);

			// Update audit
			if (authorised.isAuthorised())
			{
				Audit.audit(data, BusinessCodes.N019_SIGN_AUTHORISATION);
			}
			else
			{
				Audit.audit(data, BusinessCodes.N019_SIGN_FAILURE);
			}

			theFile.getProduct()
					.getObjectData()
					.addField("fileHashCode", new StringField(FILE_UPLOAD_HASHCODE));
			if (GTPSecurityCheck.isReauthenticationEnabled(authorised.isAuthorised()))
			{
			
				String reAuthType = GTPSecurityCheck.getReAuthType(
						user,
							GTPAuthenticationService.ACTION_SUBMIT_TNX,
							ReauthTool.getReAuthConfigParams(theFile, tnxTypeCode));

	
				if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType))
				{
					GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(
							data,
								user,
								GTPSecurity.getReAuthCredentials(data),
								reAuthType);
	
					if (!authentication.isAuthenticated())
					{
						String referenceId = data.getParameters().getString(
								TechnicalResourceProvider.REFERENCE_ID);
						String tnxId = data.getParameters().getString(
								TechnicalResourceProvider.TRANSACTION_ID);
						SecureEmailFile newFile = new SecureEmailFile();
						newFile.retrieveFileFromTnx(referenceId, tnxId);
						if (!newFile.getReturn_comments().isEmpty())
						{
							theFile.setReturn_comments(newFile.getReturn_comments());
						}
						// Audit the authentication
						if (data.getParameters().get("attids") != null)
						{
							for (String attId : buf)
							{
								Attachment att = new Attachment();
								att.retrieveAttachmentsFromTnx(
										theFile.getRef_id().getStringValue(),
											theFile.getTnx_id().getStringValue(),
											attId);
								if(theFile.getListOfAttachments().size() >0 )
								{
									theFile.getListOfAttachments().remove(0);
									theFile.getListOfAttachments().add(0, att);
								}
							}
						}
						IntegerField iField = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
						iField.setValue(new Integer(user.getEntities(BusinessCodes.N001_SE).size()));
						iField.setName(XML_ENTITIES_NODE);
						theFile.getPresentationFields().addField(XML_ENTITIES_NODE, iField);
						if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)
								&& !BusinessCodes.N019_JURISDICTION_FAILURE.equals(
										data.getTemplateInfo().getTemp(RestAPIConstants.MESSAGE)))
						{
							data.getTemplateInfo()
									.setTemp(
											RestAPIConstants.MESSAGE,
												BusinessCodes.N019_REAUTHENTICATION_FAILURE);
							return null;
						}
						return returnFailedReauthenticationContent(
								data,
									user,
									theFile,
									authentication.getMessage().toString());
					}
				}
			}
				// Save File. Update technical values.
			theFile.saveFile(
					authorised,
						BusinessCodes.N001_SE,
						BindingCodesResourceProvider.OPERATION_SUBMIT,
						mode,
						tnxTypeCode,
						user);

			// export file could be integrated into signProductFile/saveFile?
			data.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE, theFile);
			if (channel != null && channel.equals(RestAPIConstants.OPEN_API_CHANNEL) && authorised.isAuthorised()){
				data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, BusinessCodes.N019_SIGN_AUTHORISATION);
			}
			if (authorised.isAuthorised())
			{
				// Build confirmation message
				return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_AUTHORISATION);
			}
			else if (authorised.hasStatus(BusinessCodes.N078_DAILY_LIMIT_EXCEEDED))
			{
				GTPMessage message = new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
				ElementContainer ec = new ElementContainer(message);
				ec.addElement(new Div().addElement(Localization.getGTPString(
						user.getLanguage(),
							"DAILY_LIMIT_EXCEEDED")));
				return ec;
			}
			else if (authorised.hasStatus(BusinessCodes.N078_AUTHORISER_IS_INPUTTER))
			{
				GTPMessage message = new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
				ElementContainer ec = new ElementContainer(message);
				ec.addElement(new Div().addElement(Localization.getGTPString(
						user.getLanguage(),
							"NO_AUTHORISE_OWN_TRANSACTION")));
				return ec;
			}
			else {
				data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, BusinessCodes.N019_SIGN_FAILURE);
			}
			return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
		}
		catch (GTPException gtpException)
		{
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		}
	}

	/**
	 * This method is used to check user permission while submitting
	 */
	private boolean uploadPermission(RunData data) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		String xmlString = data.getParameters().getString(TechnicalResourceProvider.DOCUMENT_DATA);
		TransactionProductFile theFile = null;
		theFile = ProductFactory
				.newTransactionProductFile(BusinessCodes.N001_SE, xmlString, user.getLanguage());
		StringField fileType = (StringField) theFile.getProduct()
				.getObjectData()
				.getField("upload_file_type");
		Connection connection = null;
		PreparedStatement ps = null;
		ResultSet rset = null;
		try
		{
			connection = PoolBrokerService.getConnection();
			// getting permission for the file type
			ps = connection.prepareStatement(
					"select data_2 from "
							+ TechnicalResourceProvider.TABLE_PARAM_DATA
								+ " where data_1 = ? and key_1 = ? and parm_id = '"
								+ Parameters.GENERIC_FILE_UPLOAD
								+ "'");
			ps.setString(1, fileType.getStringValue());
			ps.setString(2, theFile.getMain_bank_abbv_name().getValue());
			rset = ps.executeQuery();
			while (rset.next())
			{
				String permission = rset.getString(1);
				if (!GTPSecurityCheck.hasPermission(
						((GTPRunData) data).getUserAcl(),
							permission,
							((GTPUser) data.getUser()).getEntities()))
				{
					return false;
				}
			}
			rset.close();
			ps.close();
			// prevent closing twice
			ps = null;
		}
		catch (SQLException sqle)
		{
			throw new GTPException(null, "ReferenceIdGenerator", sqle);
		}
		catch (Exception exception)
		{
			throw new GTPException(null, "ReferenceIdGenerator", exception);
		}
		finally
		{
			Utils.closeResources(connection, ps, rset);
		}
		return true;
	}
	
	private ConcreteElement returnFailedReauthenticationContent(RunData data, GTPUser user,
			SecureEmailFile theFile, final String errorMessageKey) throws GTPException
	{
		IntegerField iField = (IntegerField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		iField.setValue(new Integer(user.getEntities(BusinessCodes.N001_SE).size()));
		iField.setName(XML_ENTITIES_NODE);
		theFile.getPresentationFields().addField(XML_ENTITIES_NODE, iField);
		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String subProductCode = theFile.getSecureEmail().getSub_product_code().getStringValue();
		// initialize issuing bank begining with the issuing bank of the Master LC
		theFile.initializeListOfMainBanks(data);
		if (BindingCodesResourceProvider.OPTION_COCQS.equals(subProductCode))
		{
			// build cheque type
			FundTransferUtils.buildChequeTypes(theFile);
			// cheque_number_range
			FundTransferUtils.buildChequeNumRange(theFile);
		}
		else if (BindingCodesResourceProvider.OPTION_CQBKR.equals(subProductCode))
		{
			FundTransferUtils.buildDeliveryModesForPI(theFile);
		}
		Map dic = new HashMap();
		dic.put(OPTION, subProductCode);
		if (BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode))
		{
			dic.put("displaymode", "view");
			dic.put("mode", BindingCodesResourceProvider.MODE_UNSIGNED);
		}
		dic.put(
				TechnicalResourceProvider.IS_MULTIBANK,
					GTPSecurity.isGroupCustomer(user) ? BusinessCodes.N034_YES : BusinessCodes.N034_NO);
		// MPS-21929: Encrypt the applicant reference in the transaction
		theFile.buildEncryptedApplicantReferenceIntoRequest();
		// E2EE of transaction data
		CryptoUtility.populateTransactionCryptoParams(data, dic);
		// Call pluggable service
		ProductInitializerService intService = (ProductInitializerService) TurbineServices.getInstance()
				.getService(ProductInitializerService.SERVICE_NAME);
		intService.initialize(data, user, theFile);
		String stylesheet = intService.getStyleSheet(data, user, theFile);
		ElementContainer productContainer;
		try
		{
			productContainer = ProductTool.parseToECS(theFile, data, stylesheet, dic);
		}
		catch (final GTPException e)
		{
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		}
		Object[] args = new Object[1];
		args[0] = theFile.getRef_id();
		String key = "REAUTHENTICATION_ERROR_PRODUCT_MSG";
		if ((errorMessageKey != null) && (errorMessageKey.length() != 0))
		{
			key += "_" + errorMessageKey;
		}
		String content = ConvertTools
				.formatMessage(Localization.getGTPString(user.getLanguage(), key), args)
				.replaceAll("\\n", "<br>");
		Script script = new Script();
		content = StringEscapeUtils.escapeJavaScript(content);
		script.removeAttribute("language");
		script.addElement("setTimeout(function(){misys.dialog.show('ALERT', '" + content + "');},800);");
		productContainer.addElement(script);
		// Return result
		return productContainer;
	}
	
	/**
	 * Display the general message (=static html page) about the module.
	 *
	 * @return org.apache.ecs.ConcreteElement
	 */
	public ConcreteElement openFileUploadHomeModule(final RunData data)
	{
		final ElementContainer root = new ElementContainer();
		final String language = ((GTPUser) data.getUser()).getLanguage();
		// final GTPScreen gtpScreen = GTPRequestActionBinder.getGTPScreen(data.getScreen());
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String path = data.getScreen();
		try
		{
			if ("FILE_UPLOAD_HOME_ACTION".equals(option) || "SCRATCH_SEFI".equals(option))
			{
				path = PortalResources.getResource(
						"/cash/text/home_file_upload" + "_" + language + ".html").toString();
			}
			root.addElement(URLAliasesResourceProvider.getPage(
					path,
						Localization.getDefaultCharSet(language)));
		}
		catch (final Exception e)
		{
			final String error = "Open General, Exception, Path : " + path;
			final GTPException gtpException = new GTPException(data, error, e);
			return gtpException.toECS(language, "ERROR_MSG_GLOGAL_FORM");
		}
		return root;
	}
	
	
}
