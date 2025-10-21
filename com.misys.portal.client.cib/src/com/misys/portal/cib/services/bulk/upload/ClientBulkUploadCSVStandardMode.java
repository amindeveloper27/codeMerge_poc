package com.misys.portal.cib.services.bulk.upload;
import java.io.StringReader;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.text.DecimalFormatSymbols;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.MethodUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;

import org.apache.turbine.Turbine;
import org.apache.turbine.services.TurbineServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.supercsv.cellprocessor.ConvertNullTo;
import org.supercsv.cellprocessor.Optional;
import org.supercsv.cellprocessor.ParseBigDecimal;
import org.supercsv.cellprocessor.ParseDate;
import org.supercsv.cellprocessor.constraint.IsIncludedIn;
import org.supercsv.cellprocessor.constraint.NotNull;
import org.supercsv.cellprocessor.constraint.StrMinMax;
import org.supercsv.cellprocessor.constraint.StrNotNullOrEmpty;
import org.supercsv.cellprocessor.constraint.StrRegEx;
import org.supercsv.cellprocessor.constraint.Strlen;
import org.supercsv.cellprocessor.ift.CellProcessor;
import org.supercsv.exception.SuperCsvCellProcessorException;
import org.supercsv.exception.SuperCsvException;
import org.supercsv.io.CsvMapReader;
import org.supercsv.io.ICsvMapReader;
import org.supercsv.prefs.CsvPreference;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.client.util.builder.ClientConstants;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.CurrencyField;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.currency.Currency;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.components.BulkFileProcessor;
import com.misys.portal.interfaces.components.ValidateBankCode;
import com.misys.portal.interfaces.incoming.BulkUploadHolder;
import com.misys.portal.interfaces.services.bulk.upload.BulkUploadCSVStandardMode;
import com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService;
import com.misys.portal.product.bk.common.Bulk;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.bk.error.BulkErrorLevel;
import com.misys.portal.product.bk.error.BulkValidationErrorCodes;
import com.misys.portal.product.bk.validation.ErrorHandler;
import com.misys.portal.product.common.Attachment;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.common.ProductError;
import com.misys.portal.product.se.common.SecureEmail;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.services.db.PoolBrokerService;
//import com.sun.org.apache.xerces.internal.parsers.DOMParser;
import com.sun.xml.bind.StringInputStream;

/**
 * add the extension of standard class, just to by pass the compilation error. 
 * 
 * 
 * @author wuhualiu
 *
 */
public class ClientBulkUploadCSVStandardMode extends BulkUploadCSVStandardMode implements BulkUploadFileFormatService
{

	protected static final Logger LOG = LoggerFactory.getLogger(ClientBulkUploadCSVStandardMode.class);

	private static String PAYROLL_UPLOAD_TYPE = JetspeedResources.getString("direct.debit.uploadtype");
	final static String DIRECT_DEBIT_TYPE = JetspeedResources.getString("direct.debit.uploadtype");
	final static String DIRECT_DEBIT_DELIMITER = JetspeedResources.getString("direct.debit.delimiter");
	final static String DIRECT_DEBIT_CURRENCY = JetspeedResources.getString("direct.debit.currency");
	/*
	 * in addition, map �CIB� to cpty_bank_code , �Commercial International Bank� to cpty_bank_name , �Branch �+ branch code to �cpty_branch_name� ( The purpose is to avoid empty value in the FT screen for those mandatory fields) for payroll 
	 */
	
	final String CPTY_BANK_CODE = JetspeedResources.getString("bulk.payroll.upload.cpty_bank_code");
	final String CPTY_BANK_NAME = JetspeedResources.getString("bulk.payroll.upload.cpty_bank_name");
	final String CPTY_BRANCH_NAME = JetspeedResources.getString("bulk.payroll.upload.cpty_bank_name");

	//final String DIRECT_DEBIT_CURRENCY = "USD";

	//For Email Notification in Bulk UPload
	final String NOTIFY_BENEFICIARY_CHOICE = "alternative_email";
	final String NOTIFY_BENEFICIARY = "Y";
	/**
	 * File Type - Portal internal CSV format
	 */
	public static final String FILETYPE_CSV = "CSV";

	final String MAP_MODE_HEADER = "mode_header";

	final String MAP_MODE_TRANSACTION = "mode_transaction";

	final String INVALID = "invalid";

	final String PROCESSOR = "loader";

	public static final String UPMT3 = "UPMT3";

	public static final String ULM3M = "ULM3M";

	public static final String UPDOM = "UPDOM";

	public static final String ULDOM = "ULDOM";

	public static final String FORMAT = "STANDARD";

	public static final String ULM3X = "ULM3X";

	public static final String ULDOX = "ULDOX";

	public static final String ULTPT = "ULTPT";

	public static final String ULTPX = "ULTPX";

	private String UPLOAD_FILE_TYPE = "";
	private String TEMPLATE_ID = "";
	private String DELIMITER = "";
	private String DELIMITER_TYPE = "";
	private int AMOUNT_FIELD_POS;
	private String DECIMAL_SEPARATOR = "";
	private String[] csvColumnsFromTemplate = null;
	private String[] csvColumnsStartEndLengthForFixed = null;
	private String[] csvColumnsFormat = null;
	private CellProcessor[] processorsColumnsFromTemplate = null;
	
	private final static String[] HeaderColumnsFormatPayroll = new String[]
		{"bulk.sub_product_code", 
		"ignore.1",													// Value for This field will be "H"
		"bulk.objectData.fieldsCollector(company_code)",			//Customer Number
		"bulk.objectData.fieldsCollector(file_creation_date)",		//File Creation Date
		"bulk.value_date",											//Value Date
		"bulk.applicant_act_no", 									//Company Account No (EGP) 
		"ignore.2",	//Company Account No (USD) 
		"bulk.objectData.fieldsCollector(filler)",
		"bulk.bk_cur_code"
		};
		
		/*"bulk.sub_product_code", 
		"bulk.applicant_act_no", 
		"bulk.bk_cur_code", 
		"bulk.value_date",
		"bulk.cust_ref_id",
		"narrative_additional_instructions.text"*/

	private final static String[] HeaderColumnsFormatDirect = new String[]
			{"bulk.sub_product_code", 
			"ignore.1",													// ignore case Value for This field will be "H"
			"bulk.objectData.fieldsCollector(file_creation_date)",		//File Creation Date
			"bulk.value_date",											//Value Date
			"bulk.applicant_act_no", 									//Company Account No (EGP) 
			"bulk.objectData.fieldsCollector(sender_name)",				//Sender Name
			"bulk.objectData.fieldsCollector(category_purpose)",		//Category Purpose
			"bulk.bk_cur_code" //"ignore.2"
			};

	private final static String[] TransactionColumnsFormatPayroll = new String[]
		{"ignore.1",			//Record ID Value Will be "D"
		"listOfCounterparties[0].cpty_branch_code",						//cpty_branch_code 	Branch Code
		"listOfCounterparties[0].counterparty_act_no",					//Employee Account Number
		"fundTransfer.ft_cur_code",										//Currency Code
		"fundTransfer.tnx_amt",											//Amount
		"fundTransfer.objectData.fieldsCollector(debit_credit_flag)",	//Debit/Credit Value D/R
		"fundTransfer.objectData.fieldsCollector(reason_code)",			//Resone Code
		"fundTransfer.objectData.fieldsCollector(filler)"				//Filer
		
		/*"listOfCounterparties[0].counterparty_act_no", 
		"fundTransfer.tnx_amt", 
		"fundTransfer.cust_ref_id",
		"listOfCounterparties[0].counterparty_reference"*/};
	

	private final static String[] TransactionColumnsFormatDirect = new String[]
		{"ignore.1",															//Record Type
		"listOfCounterparties[0].cpty_bank_code",					//Payers bank BIC code
		//"listOfCounterparties[0].cpty_bank_code",								//Payers bank BIC code
		"listOfCounterparties[0].cpty_branch_code",								//Payers branch code
		"listOfCounterparties[0].cpty_branch_name",								//Payers branch name
		"listOfCounterparties[0].counterparty_name",							//Payers name
		"listOfCounterparties[0].counterparty_address_line_1",					//Payers address
		"listOfCounterparties[0].counterparty_address_line_2",					//Payers city
		"listOfCounterparties[0].counterparty_act_no",							//Payers account number
		"fundTransfer.tnx_amt",													//Credit amount
		"fundTransfer.ft_cur_code",												//Currency
		"fundTransfer.objectData.fieldsCollector(remittance_information)",		//Remittance information
		"fundTransfer.objectData.fieldsCollector(customer_reference_number)",	//Customer reference number
		"fundTransfer.objectData.fieldsCollector(mandate_id)",					//Mandate ID
		"fundTransfer.objectData.fieldsCollector(identification)",				//Identification
		"fundTransfer.objectData.fieldsCollector(identification_type)",			//Identification Type
		"fundTransfer.objectData.fieldsCollector(frequency)",					//Frequency
		"fundTransfer.objectData.fieldsCollector(date_of_signature)",			//Date Of Signature
		"fundTransfer.objectData.fieldsCollector(electronic_signature)",		//Electronic Signature
		"fundTransfer.objectData.fieldsCollector(first_collection_date)",		//First Collection Date
		"fundTransfer.objectData.fieldsCollector(final_collection_date)",		//Final Collection Date
		"ignore.2",																//Reserved Field 1
		"ignore.3",																//Reserved Field 2
		"ignore.4",																//Reserved Field 3
		"ignore.5"																//Status
		};
	
	@SuppressWarnings("serial")
	private static Set<Object> UPLOAD_TYPES = new HashSet<Object>(Arrays.asList("UPMT3", "UPTPT", "UPINT","UPDOM","ULDOM","ULM3M","ULINT","ULTPT","ULDOX","ULM3X","ULTPX","UCDOM","ULINX"));
	
	private static Set<Object> CURR_CODES = new HashSet<Object>();

	private static Set<Object> getCurrCodes()
	{
		if (CURR_CODES.isEmpty())
		{
			Collection currCodes = CurrencyData.getAllCurrencies(null);
			for (Object curr : currCodes)
			{
				CURR_CODES.add(((Currency) curr).getIso_code().getValue());
			}
		}
		return CURR_CODES;
	}

	@SuppressWarnings("serial")
	private static Set<Object> CHARGE_OPTION_TYPES = new HashSet<Object>(Arrays.asList("BEN", "OUR", "SHA"));
	

	public String[] getHeaderColumns(String fileFormat)
	{

		LOG.info("BULKUPLOAD INTERFACE > Executing Method getHeaderColumns()");

		String[] headerColumns = null;

		if (UPLOAD_FILE_TYPE.equals("PAYMT") || UPLOAD_FILE_TYPE.equals("COLCO") || UPLOAD_FILE_TYPE.equals("COLDD"))
		{
			if (FILETYPE_CSV.equals(fileFormat))
			{
				if(csvColumnsFromTemplate == null)
					csvColumnsFromTemplate  = getColumnForTemplate();
				
				headerColumns = csvColumnsFromTemplate;
			}
		}
		else if(UPLOAD_FILE_TYPE.equals("PAYRL"))
		{
			headerColumns = HeaderColumnsFormatPayroll;
		}
		else if(UPLOAD_FILE_TYPE.equals("COLLE"))
		{
			headerColumns = HeaderColumnsFormatDirect;
		}

		return headerColumns;

	}

	public String[] getTransactionColumns(String fileFormat, String SubproductCode)
	{
		LOG.info("BULKUPLOAD INTERFACE > Executing Method getTransactionColumns() ");

		String[] transactionColumns = null;
		
		if (UPLOAD_FILE_TYPE.equals("PAYMT") || UPLOAD_FILE_TYPE.equals("COLCO") || UPLOAD_FILE_TYPE.equals("COLDD"))
		{
			if (FILETYPE_CSV.equals(fileFormat))
			{
				if(csvColumnsFromTemplate == null)
					csvColumnsFromTemplate  = getColumnForTemplate();
				
				transactionColumns = csvColumnsFromTemplate;
			}
		}
		else if (UPLOAD_FILE_TYPE.equals("PAYRL"))
		{
			transactionColumns = TransactionColumnsFormatPayroll;	
		}
		else if (UPLOAD_FILE_TYPE.equals("COLLE"))
		{
			transactionColumns = TransactionColumnsFormatDirect;
		}
		return transactionColumns;
	}

	public CellProcessor[] getHeaderProcessor()
	{
		LOG.info("BULKUPLOAD INTERFACE > Executing Method  getHeaderProcessor() ");

		if (UPLOAD_FILE_TYPE.equals("PAYMT") || UPLOAD_FILE_TYPE.equals("COLCO") || UPLOAD_FILE_TYPE.equals("COLDD"))
		{
			if(processorsColumnsFromTemplate == null)
				processorsColumnsFromTemplate = getColumnProcessorForTemplate();
			
			return processorsColumnsFromTemplate;
		}
		else if (UPLOAD_FILE_TYPE.equals("PAYRL"))
		{
			final CellProcessor[] processors = new CellProcessor[]
			{ new IsIncludedIn(UPLOAD_TYPES), // UPLOAD TYPE (UPMT3, UPTPT, UPINT, UPDOM)
					new StrNotNullOrEmpty(new StrMinMax(1, 1)), // Record ID
					new StrNotNullOrEmpty(new StrMinMax(1, 10)), // Company Code
					new NotNull(new ParseDate("dd/MM/yyyy")), // File Creation Date
					new NotNull(new ParseDate("dd/MM/yyyy")), // Value Date
					new StrNotNullOrEmpty(new StrMinMax(1, 12)), // Account number EGP
					//new StrNotNullOrEmpty(new StrMinMax(1, 12)), // Account number USD
					new Optional(new StrMinMax(1, 12)), // Account number USD
					new Optional(new StrMinMax(1, 31)), // Filler
					//new Optional(new StrMinMax(1, 16)), // Bulk Narrative
					new IsIncludedIn(getCurrCodes()) // Currency Code
			};
	
			return processors;
		}
		else if (UPLOAD_FILE_TYPE.equals("COLLE"))
		{
			final CellProcessor[] processors = new CellProcessor[]
					{ new IsIncludedIn(UPLOAD_TYPES), 					 // UPLOAD TYPE (UPMT3, UPTPT, UPINT, UPDOM)
							new StrNotNullOrEmpty(new StrMinMax(1, 1)),  // Record ID
							new NotNull(new ParseDate("dd/MM/yyyy")), 	 // File Creation Date
							new NotNull(new ParseDate("dd/MM/yyyy")), 	 // Value Date
							new StrNotNullOrEmpty(new StrMinMax(1, 12)), // Account number EGP
							new NotNull(new StrMinMax(1, 30)), 			 // Sender name
							new NotNull(new StrMinMax(1, 4)),  			 // Category Purpose
							new IsIncludedIn(getCurrCodes())   			 // Currency Code
							//new Optional(new StrMinMax(1, 5))
					};
			
					return processors;		
		}
		else
		{
			return null;
		}
	}

	public CellProcessor[] getTransactionProcessor(Map<String, Object> headerMap)
	{
		LOG.info("BULKUPLOAD INTERFACE > Executing Method getTransctionProcessor()");

		if (UPLOAD_FILE_TYPE.equals("PAYMT") || UPLOAD_FILE_TYPE.equals("COLCO") || UPLOAD_FILE_TYPE.equals("COLDD"))
		{
			if(processorsColumnsFromTemplate == null)
				processorsColumnsFromTemplate = getColumnProcessorForTemplate();
			
			return processorsColumnsFromTemplate;
		}
		else if (UPLOAD_FILE_TYPE.equals("PAYRL"))
		{
			DecimalFormatSymbols fmtSymbols = new DecimalFormatSymbols();
			fmtSymbols.setDecimalSeparator('.');
			CellProcessor[] processors = new CellProcessor[]
					{ new StrNotNullOrEmpty(new StrMinMax(1, 1)), // Record ID
					  new StrNotNullOrEmpty(new StrMinMax(1, 3)), // Branch Code
					  new StrNotNullOrEmpty(new StrMinMax(1, 12)), // account number (must exist)
					  new IsIncludedIn(getCurrCodes()), // Currency Code
					  new NotNull(new ParseBigDecimal(fmtSymbols)), // Transaction Amount
					  new StrNotNullOrEmpty(new StrMinMax(1, 1)), // Debit or Credit
					  new Optional(new StrMinMax(1, 1)), // Reason Code
					  new Optional(new StrMinMax(1, 38)) // Filer
					};
			return processors;
		}
		else if (UPLOAD_FILE_TYPE.equals("COLLE"))
		{
			DecimalFormatSymbols fmtSymbols = new DecimalFormatSymbols();
			fmtSymbols.setDecimalSeparator('.');
			CellProcessor[] processors = new CellProcessor[]
					{ new StrNotNullOrEmpty(new StrMinMax(1, 1)),   // Record ID
					  new StrNotNullOrEmpty(new StrMinMax(1, 11)),  // Payers bank BIC code
					  new Optional(new StrMinMax(1, 4)), 			// Payers branch code
					  new Optional(new StrMinMax(1, 35)), 			// Payers branch name
					  new StrNotNullOrEmpty(new StrMinMax(1, 35)),  // Payers name
					  new Optional(new StrMinMax(1, 35)), 			// Payers address
					  new Optional(new StrMinMax(1, 35)), 			// Payers city
					  new StrNotNullOrEmpty(new StrMinMax(1, 35)),  // Payers account number
					  new NotNull(new ParseBigDecimal(fmtSymbols)), // Transaction Amount
					  new IsIncludedIn(getCurrCodes()), 			// Currency Code
					  new Optional(new StrMinMax(1, 140)), 			// Remittance information
					  new Optional(new StrMinMax(1, 35)), 			// Customer reference number
					  new StrNotNullOrEmpty(new StrMinMax(1, 35)),  // Mandate ID
					  new StrNotNullOrEmpty(new StrMinMax(1, 35)),  // Identification
					  new StrNotNullOrEmpty(new StrMinMax(1, 35)),  // Identification Type
					  new Optional(new StrMinMax(1, 10)), 			// Frequency
					  new Optional(new StrMinMax(1, 35)), 			// Date Of Signature
					  new Optional(new StrMinMax(1, 1025)),			// Electronic Signature
					  new Optional(new StrMinMax(1, 35)), 			// First Collection Date
					  new Optional(new StrMinMax(1, 35)), 			// Final Collection Date
					  new Optional(new StrMinMax(1, 50)), 			// Reserved Field 1
					  new Optional(new StrMinMax(1, 50)), 			// Reserved Field 2
					  new Optional(new StrMinMax(1, 50)), 			// Reserved Field 3
					  new Optional(new StrMinMax(1, 50)) 			// Status
					};
			return processors;
		}
		else
		{
			return null;
		}
	}

	public void processUploadedBulkFile(String object, String fileFormat, BulkUploadHolder holder,
			TransactionProductFile file) throws Exception
	{
		DECIMAL_SEPARATOR = com.misys.portal.common.localization.Localization.getGTPString("ar", "BULK_FRENCH_DECIMAL_SEPARATOR");

		LOG.info("BULKUPLOAD INTERFACE > Executing Main Method Call");
		SecureEmailFile SeFile = (SecureEmailFile) file;
		UPLOAD_FILE_TYPE = SeFile.getSecureEmail().getObjectData().getField("product_group").getValue().toString();
		try
		{
			if (UPLOAD_FILE_TYPE.equals("PAYMT") || UPLOAD_FILE_TYPE.equals("COLCO") || UPLOAD_FILE_TYPE.equals("COLDD")) 
			{
				LOG.info("BULKUPLOAD INTERFACE > Executing Method Upload From Template 123");
				TEMPLATE_ID = SeFile.getSecureEmail().getObjectData().getField("upload_file_type").getValue().toString();
				//Process Upload Bulk File From Template
				processUploadedBulkFileForTemplate(object, fileFormat, holder, file);
			}
			else
			{
				if (UPLOAD_FILE_TYPE.equals("PAYRL"))
				{
					PAYROLL_UPLOAD_TYPE = SeFile.getSecureEmail().getObjectData().getField("product_type").getValue().toString();
				}
				//Process Upload Bulk FIle For Fix Format of Payroll and Direct Debit / Collection
				LOG.info("BULKUPLOAD INTERFACE > Executing Method Upload From Fix Formate");
				processUploadedBulkFileForFixFormat(object, fileFormat, holder, file);
			}
			LOG.info("BULKUPLOAD INTERFACE > End Executing Main Method");
		}
		catch(Exception ex)
		{
			LOG.error("ClientBulkUPloadCSVStandardMode :" + ex.getMessage());
		}
	}

	protected void mapToBulkForTemplate(Map<String, Object> map, BulkFile bulk, String mode, String linenum,
			TransactionProductFile file) throws Exception
	{
		try
		{
			LOG.info("BULKUPLOAD INTERFACE > Executing Method mapToBulkForTemplate()");

			Object bean = null;
			//if (MAP_MODE_TRANSACTION.equals(mode))
			//{
				bulk.getBulk().getChild_product_code().setValue(BusinessCodes.N001_FT);
				bean = bulk;

				for (String key : map.keySet())
				{
					if(key.startsWith("bulk") || key.startsWith("narrative_additional_instructions"))
					{
						Object value = map.get(key);
						if (value instanceof Date)
						{
							value = new Timestamp(((Date) value).getTime());
						}
						if (LOG.isDebugEnabled())
						{
							LOG.debug("key: " + key + ", value:" + value);
						}
						Object field = PropertyUtils.getProperty(bean, key);
						if (field instanceof BulkField && value != null)
						{
							/* As the BulkField objects have multiple "setValue" 
							methods, bean utils cannot set it directly */
							//StringField myfiel = (StringField) field;
							MethodUtils.invokeMethod(field, "setValue", value);
						}
						else if (StringUtils.isNotEmpty((String) value))
						{
							// If not a BulkField, try to set directly
							BeanUtils.setProperty(bean, key, value);
						}
					}
				}

				/////////////////////////////////////////////////////////
				FundTransferFile ftfile = (FundTransferFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_FT);
				ObjectData objDataFt = ftfile.getFundTransfer().getObjectData();
				
				if (UPLOAD_FILE_TYPE.equals("PAYMT"))
				{
					objDataFt.addField("payment_details_to_beneficiary", new StringField(35));
					objDataFt.addField("charge_option", new StringField(3));
					objDataFt.addField("remittance_code", new StringField(35));
					objDataFt.addField("payment_details_ft", new StringField(140));
					objDataFt.addField("notify_beneficiary_email", new StringField(35));
					objDataFt.addField("notify_beneficiary", new StringField(10));
					objDataFt.addField("notify_beneficiary_choice", new StringField(35));
					objDataFt.addField("clearing_system", new StringField(35));
					objDataFt.addField("beneficiary_clearing_system_id", new StringField(35));
					objDataFt.addField("sy_iban_no_mt202", new StringField(35));
					objDataFt.addField("clearing_system_id", new StringField(35));
					objDataFt.addField("account_with_beneficiary_bank", new StringField(35));
					objDataFt.addField("branch_address_flag", new StringField(35));
					objDataFt.addField("beneficiary_bank_clearing_code", new StringField(35));
					objDataFt.addField("beneficiary_bank_clearing_code_desc", new StringField(35));
					objDataFt.addField("intermediary_bank_swift_bic_code", new StringField(35));
					objDataFt.addField("intermediary_bank_name", new StringField(34));
					objDataFt.addField("intermediary_bank_address_line_1", new StringField(35));
					objDataFt.addField("intermediary_bank_address_line_2", new StringField(35));
					objDataFt.addField("intermediary_bank_dom", new StringField(35));
					objDataFt.addField("intermediary_bank_country", new StringField(35));
					objDataFt.addField("intermediary_bank_clearing_code", new StringField(35));
					objDataFt.addField("intermediary_bank_clearing_code_desc", new StringField(35));
					objDataFt.addField("beneficiary_bank_swift_bic_code", new StringField(35));
					objDataFt.addField("beneficiary_bank_branch_address_line_1", new StringField(35));
					objDataFt.addField("beneficiary_bank_branch_address_line_2", new StringField(35));
					objDataFt.addField("beneficiary_bank_branch_dom", new StringField(35));
					
				}
				else if (UPLOAD_FILE_TYPE.equals("COLCO"))
				{
					objDataFt.addField("beneficiary_address_line_4", new StringField(35));
					objDataFt.addField("beneficiary_name_2", new StringField(35));
					objDataFt.addField("beneficiary_name_3", new StringField(35));
					objDataFt.addField("beneficiary_postal_code", new StringField(16));
					objDataFt.addField("collecting_bank_code", new StringField(16));
					objDataFt.addField("collecting_branch_code", new StringField(10));
					objDataFt.addField("collectors_id", new StringField(35));
					objDataFt.addField("collectors_name", new StringField(35));
					
				}
				else if (UPLOAD_FILE_TYPE.equals("COLDD"))
				{
					objDataFt.addField("beneficiary_address_line_4", new StringField(35));
					objDataFt.addField("beneficiary_name_2", new StringField(35));
					objDataFt.addField("beneficiary_name_3", new StringField(35));
					objDataFt.addField("beneficiary_postal_code", new StringField(16));
					objDataFt.addField("collecting_bank_code", new StringField(16));
					objDataFt.addField("collecting_branch_code", new StringField(10));
					objDataFt.addField("collectors_id", new StringField(35));
					objDataFt.addField("collectors_name", new StringField(35));
					objDataFt.addField("drawn_on_country", new StringField(35));	
					
				}
				// Set the sub-product code
				String bulkType = bulk.getSub_product_code().getStringValue();
				if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_INT.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk()
							.getChild_sub_product_code()
							.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
					ftfile.getFundTransfer()
							.getSub_product_code()
							.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
				}
				else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_TPT.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk()
							.getChild_sub_product_code()
							.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
					ftfile.getFundTransfer()
							.getSub_product_code()
							.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
				}
				else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_MT103.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk().getChild_sub_product_code().setValue(BusinessCodes.N047_MT103);
					ftfile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_MT103);
					ftfile.getFundTransfer().getObjectData().getField("remittance_code").setValue("Remittance Code", "en");
				}
				else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_DOM.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk()
							.getChild_sub_product_code()
							.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
					ftfile.getFundTransfer()
							.getSub_product_code()
							.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
				}
				else if (ClientConstants.N047_CASHIER_ORDER_TYPE.equals(bulkType))
				{
					bulk.getBulk()
						.getChild_sub_product_code()
						.setValue(BusinessCodes.N047_PICO);
					ftfile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N047_PICO);
					
				}
				else if (ClientConstants.N047_DEMAND_DRAFT_TYPE.equals(bulkType))
				{
					bulk.getBulk()
						.getChild_sub_product_code()
						.setValue(BusinessCodes.N047_PIDD);
					ftfile.getFundTransfer()
						.getSub_product_code()
						.setValue(BusinessCodes.N047_PIDD);
					
				}
				StringField linenumfield = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
				linenumfield.setValue(linenum);
				linenumfield.setName("line_number");
				ftfile.getFundTransfer().getObjectData().addField("line_number", linenumfield);
				ftfile.getFundTransfer()
						.getObjectData()
						.getField("line_number")
						.setTransactionOnly(true);
				
				
				//Added by Mahesh
				SecureEmail se = null;
				Entity entity = null;
				if (file.getProduct() instanceof SecureEmail)
				{
					se = (SecureEmail) file.getProduct();
				}
				if (se != null
						&& StringUtils.isNotEmpty(se.getInp_user_id().getStringValue()))
				{
										
					if(se.getEntity().getValue() != null)
					{
						entity = new Entity();
						entity.setAbbv_name(new StringField(se.getEntity().getValue()));
					}
					String pabFlag = Utils.getUserAccountPABFlag(
							se.getInp_user_id().getStringValue(),
								bulk.getBulk().getApplicant_act_no().getStringValue(),
								se.getEntity().getStringValue());
					if (StringUtils.isNotEmpty(pabFlag) && "Y".equals(pabFlag))
					{
						StringField pabField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						pabField.setName("applicant_act_pab");
						StringField preApprovedStatusField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						preApprovedStatusField.setName("pre_approved_status");
						pabField.setValue("Y");
						ftfile.getFundTransfer().getObjectData().addField("applicant_act_pab", pabField);
						ftfile.getFundTransfer().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						bulk.getBulk().getObjectData().addField("applicant_act_pab", pabField);
						bulk.getBulk().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						preApprovedStatusField.setValue("Y");
						bulk.getBulk().getObjectData().addField("pre_approved_status", preApprovedStatusField);
						bulk.getBulk().getObjectData().getField("pre_approved_status").setTransactionOnly(true);
						objDataFt.addField("applicant_act_pab", pabField);
					}else {
						StringField pabField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						pabField.setName("applicant_act_pab");
						StringField preApprovedStatusField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						preApprovedStatusField.setName("pre_approved_status");
						pabField.setValue("N");
						ftfile.getFundTransfer().getObjectData().addField("applicant_act_pab", pabField);
						ftfile.getFundTransfer().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						bulk.getBulk().getObjectData().addField("applicant_act_pab", pabField);
						bulk.getBulk().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						preApprovedStatusField.setValue("N");
						bulk.getBulk().getObjectData().addField("pre_approved_status", preApprovedStatusField);
						bulk.getBulk().getObjectData().getField("pre_approved_status").setTransactionOnly(true);
						objDataFt.addField("applicant_act_pab", pabField);
					}
				}
				
				
				//changed by Mahesh objDataFt.addField("applicant_act_pab", new StringField(""));
				//changed by Mahesh ftfile.getFundTransfer().getObjectData().addField("applicant_act_pab", new StringField(""));				
				bulk.getProduct_file_set().add(ftfile);
				//changed by Mahesh bulk.getBulk().getObjectData().addField("applicant_act_pab", new StringField(""));
				ftfile.getListOfCounterparties().add(new Counterparty());
				bean = ftfile;
			//}
			//else if (MAP_MODE_HEADER.equals(mode))
			//{
				/*Account acct = retrieveDebitAccount(map.get("bulk.applicant_act_no")==null?"":(String)map.get("bulk.applicant_act_no"), file.getCompany_id().getValue());
				if(acct==null)
				{
					ErrorHandler.createError(
							bulk,
							"V00013",											
								Integer.parseInt(linenum),
								BulkErrorLevel.VALIDATION_LEVEL_ERROR);					
					
				}
				if(acct !=null &&acct.getAcct_name().getValue() !=null) 
				{
					bulk.getBulk().getApplicant_act_name().setValue(acct.getAcct_name().getValue());
					bulk.getBulk().getApplicant_act_cur_code().setValue(acct.getCur_code().getValue());
					bulk.getBulk().getApplicant_reference().setValue(acct.getBo_cust_number().getValue());
				
				}*/

				//bulk.getBulk().getChild_product_code().setValue(BusinessCodes.N001_FT);
				//bean = bulk;
			//}
			for (String key : map.keySet())
			{
				if(!key.startsWith("bulk") && !key.startsWith("narrative_additional_instructions"))
				{
					Object value = map.get(key);
					if (value instanceof Date)
					{
						value = new Timestamp(((Date) value).getTime());
					}
					if (LOG.isDebugEnabled())
					{
						LOG.debug("key: " + key + ", value:" + value);
					}
					Object field = PropertyUtils.getProperty(bean, key);
					if (field instanceof BulkField && value != null)
					{
						/* As the BulkField objects have multiple "setValue" 
						methods, bean utils cannot set it directly */
						//StringField myfiel = (StringField) field;
						MethodUtils.invokeMethod(field, "setValue", value);
					}
					else if (StringUtils.isNotEmpty((String) value))
					{
						// If not a BulkField, try to set directly
						BeanUtils.setProperty(bean, key, value);
					}
					
					if (key.equals("fundTransfer.objectData.fieldsCollector(notify_beneficiary_email)"))
					{
						String keypayroll;
						Object field1;
						Object value1;
						keypayroll = "fundTransfer.objectData.fieldsCollector(notify_beneficiary)";
						value1 = NOTIFY_BENEFICIARY;
						field1 = PropertyUtils.getProperty(bean, keypayroll);
						MethodUtils.invokeMethod(field1, "setValue", value1);

						keypayroll = "fundTransfer.objectData.fieldsCollector(notify_beneficiary_choice)";
						value1 = NOTIFY_BENEFICIARY_CHOICE;
						field1 = PropertyUtils.getProperty(bean, keypayroll);
						MethodUtils.invokeMethod(field1, "setValue", value1);

					}

				}
			}
			LOG.info("BULKUPLOAD INTERFACE > End Executing Method mapToBulkForTemplate()");

		}
		catch (Exception e)
		{
			LOG.error("ClientBulkUPloadCSVStandardMode :" + e.getMessage());
			throw e;
		}
	}

	/**
	 * Create the appropriate error based on the csv exception type
	 * 
	 * @param bulkFile
	 * @param sccp
	 * @param errorLevel
	 * @throws GTPException
	 */
	protected void createError(TransactionProductFile bulkFile, SuperCsvCellProcessorException sccp,
			String errorLevel) throws GTPException
	{
		LOG.info("BULKUPLOAD INTERFACE > Executing Method CreateError");
		if (sccp.getProcessor() instanceof StrNotNullOrEmpty || sccp.getProcessor() instanceof NotNull)
		{
			addError(bulkFile, "D0002", sccp, errorLevel);
		}
		else if (sccp.getProcessor() instanceof StrMinMax || sccp.getProcessor() instanceof Strlen)
		{
			addError(bulkFile, "D0012", sccp, errorLevel);
		}
		else if (sccp.getProcessor() instanceof ParseDate
				|| sccp.getProcessor() instanceof ParseBigDecimal)
		{
			addError(bulkFile, "D0003", sccp, errorLevel);
		}
		else if (sccp.getProcessor() instanceof StrRegEx)
		{
			addError(bulkFile, "D0004", sccp, errorLevel);
		}
		else if (sccp.getProcessor() instanceof IsIncludedIn)
		{
			addError(bulkFile, "D0001", sccp, errorLevel);
		}
		else if (sccp.getProcessor() instanceof ValidateBankCode)
		{
			addError(bulkFile, "I0012", sccp, errorLevel);
		}
	}

	/**
	 * Creates an ProductError based on the error code and error level provided
	 * 
	 * @param tnxFile
	 * @param errorCode
	 * @param csvException
	 * @param errorLevel
	 * @throws GTPException
	 */
	protected void addError(TransactionProductFile tnxFile, String errorCode,
			SuperCsvCellProcessorException csvException, String errorLevel) throws GTPException
	{
		LOG.info("BULKUPLOAD INTERFACE > Executing Method AddError()");
		Integer sourceId = null;
		ProductError error = new ProductError();
		// iterate to get the attachment id which will be the source id
		for (Iterator<Attachment> itr = tnxFile.getListOfAttachments().iterator(); itr.hasNext();)
		{
			Attachment attch = itr.next();
			sourceId = attch.getAttachment_id().getValue();

		}

		Object[] args =
		{ csvException.getCsvContext().getColumnNumber() };

		String error_val = MessageFormat.format(
				Localization.getFormattedString(DefaultResourceProvider.LANGUAGE, errorCode, args),
					"");

		error.getGravity().setValue(INVALID);
		error.getSource_id().setValue(sourceId);
		error.getProcess().setValue(PROCESSOR);
		error.getRef_id().setValue(tnxFile.getRef_id().getStringValue());
		error.getTnx_id().setValue(tnxFile.getTnx_id().getStringValue());
		error.getError_value().setValue(error_val);
		error.getColumn_number().setValue(csvException.getCsvContext().getColumnNumber());
		error.getLine_number().setValue(csvException.getCsvContext().getLineNumber());
		// validation error always in portal
		error.getError_level().setValue(errorLevel);
		// generate the error id for errors by loader (portal).
		error.getError_id().setValue(ProductError.generateId());
		// add this to the set of errors for a file
		tnxFile.getErrors().add(error);

	}

	/**
	 * Returns the format used by the implementation class
	 */

	public String getServiceFormat()
	{

		return FORMAT;
	}

	public String[] getColumnForTemplate(){
		
		//csvData = object;
		String[] xmldata = null;
		// Bulk File Upload Start
		Connection con = null;
		PreparedStatement pstmt;
		String xml = null;

		try
		{
			con = PoolBrokerService.getConnection();
			String Query = "SELECT definition FROM GTP_BASELINE_UPLOAD_TEMPLATE WHERE upload_template_id = ?";
			pstmt = con.prepareStatement(Query.toString());
			pstmt.setString(1, TEMPLATE_ID);

			ResultSet rset = pstmt.executeQuery();
			while (rset.next())
			{
				xml = rset.getString(1);
			}
			PoolBrokerService.releaseConnection((Connection) con);

			xml = "<data>" + xml + "</data>";
			try
			{
				javax.xml.parsers.DocumentBuilderFactory dbFactory = javax.xml.parsers.DocumentBuilderFactory.newInstance();
				javax.xml.parsers.DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
				 
				Document doc = dBuilder.parse(new StringInputStream(xml));  //parser.getDocument();
				
				NodeList delimiter = doc.getDocumentElement().getElementsByTagName("delimiter");
				DELIMITER = delimiter.item(0).getTextContent();
				DELIMITER_TYPE = delimiter.item(0).getAttributes().getNamedItem("type").getNodeValue();
				
				NodeList message = doc.getDocumentElement().getElementsByTagName("column");
				xmldata = new String[message.getLength()];
				
				if (DELIMITER_TYPE.equals("dynamic"))
				{
					csvColumnsFormat =new String[message.getLength()];
					
					for (int i = 0; i < message.getLength(); i++)
					{
						Node data = message.item(i);
	
						if (data.getNodeType() == Node.ELEMENT_NODE)
						{
							Element e = (Element) data;
							
							String colName = e.getElementsByTagName("name").item(0).getTextContent();
							String colFormat = e.getElementsByTagName("format").item(0).getTextContent();
							
							if(colName.startsWith("listOfCounterparties"))
							{
								colName = colName.replace("listOfCounterparties", "listOfCounterparties[0]");
							}
							else if(colName.equals("fundTransfer.objectData.fieldsCollector."))
							{
								colName = colName.replace("fundTransfer.objectData.fieldsCollector.","fundTransfer.objectData.fieldsCollector(").trim();
								colName = colName + ")";
							}
						
								
							
							/*if(colName.equals("listOfCounterparties.counterparty_act_no"))
								colName = "listOfCounterparties[0].counterparty_act_no";
							else if(colName.equals("listOfCounterparties.counterparty_reference"))
								colName = "listOfCounterparties[0].counterparty_reference";
							else if(colName.equals("listOfCounterparties.cpty_bank_code"))
								colName = "listOfCounterparties[0].cpty_bank_code";
							else if(colName.equals("listOfCounterparties.counterparty_actiso_code"))
								colName = "listOfCounterparties[0].counterparty_actiso_code";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.charge_option"))
								colName = "fundTransfer.objectData.fieldsCollector(charge_option)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.payment_details_to_beneficiary"))
								colName = "fundTransfer.objectData.fieldsCollector(payment_details_to_beneficiary)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.remittance_code"))
								colName = "fundTransfer.objectData.fieldsCollector(remittance_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.payment_details_ft"))
								colName = "fundTransfer.objectData.fieldsCollector(payment_details_ft)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.notify_beneficiary_email"))
								colName = "fundTransfer.objectData.fieldsCollector(notify_beneficiary_email)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_address_line_4"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_address_line_4)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_name_2"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_name_2)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_name_3"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_name_3)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_postal_code"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_postal_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collecting_bank_code"))
								colName = "fundTransfer.objectData.fieldsCollector(collecting_bank_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collecting_branch_code"))
								colName = "fundTransfer.objectData.fieldsCollector(collecting_branch_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collectors_id"))
								colName = "fundTransfer.objectData.fieldsCollector(collectors_id)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collectors_name"))
								colName = "fundTransfer.objectData.fieldsCollector(collectors_name)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.drawn_on_country"))
								colName = "fundTransfer.objectData.fieldsCollector(drawn_on_country)";
							else if(colName.equals("listOfCounterparties.counterparty_address_line_1"))
								colName = "listOfCounterparties[0].counterparty_address_line_1";
							else if(colName.equals("listOfCounterparties.counterparty_address_line_2"))
								colName = "listOfCounterparties[0].counterparty_address_line_2";
							else if(colName.equals("listOfCounterparties.counterparty_country"))
								colName = "listOfCounterparties[0].counterparty_country";
							else if(colName.equals("listOfCounterparties.counterparty_dom"))
								colName = "listOfCounterparties[0].counterparty_dom";
							else if(colName.equals("listOfCounterparties.counterparty_name"))
								colName = "listOfCounterparties[0].counterparty_name";
							*/
							xmldata[i] =  colName;
							csvColumnsFormat[i] = colFormat;
	
						}
					}
				}
				else if (DELIMITER_TYPE.equals("fixed"))
				{
					csvColumnsStartEndLengthForFixed =new String[message.getLength()];
					csvColumnsFormat =new String[message.getLength()];
					
					for (int i = 0; i < message.getLength(); i++)
					{
						Node data = message.item(i);
	
						if (data.getNodeType() == Node.ELEMENT_NODE)
						{
							Element e = (Element) data;
							
							String colName = e.getElementsByTagName("name").item(0).getTextContent();
							String colStartPos = e.getElementsByTagName("start").item(0).getTextContent();
							String colLength = e.getElementsByTagName("length").item(0).getTextContent();
							String colFormat = e.getElementsByTagName("format").item(0).getTextContent();
							
							if(colName.startsWith("listOfCounterparties"))
							{
								colName = colName.replace("listOfCounterparties", "listOfCounterparties[0]");
							}
							else if(colName.equals("fundTransfer.objectData.fieldsCollector."))
							{
								colName = colName.replace("fundTransfer.objectData.fieldsCollector.","fundTransfer.objectData.fieldsCollector(").trim();
								colName = colName + ")";
							}

							/*if(colName.equals("listOfCounterparties.counterparty_act_no"))
								colName = "listOfCounterparties[0].counterparty_act_no";
							else if(colName.equals("listOfCounterparties.counterparty_reference"))
								colName = "listOfCounterparties[0].counterparty_reference";
							else if(colName.equals("listOfCounterparties.cpty_bank_code"))
								colName = "listOfCounterparties[0].cpty_bank_code";
							else if(colName.equals("listOfCounterparties.counterparty_actiso_code"))
								colName = "listOfCounterparties[0].counterparty_actiso_code";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.charge_option"))
								colName = "fundTransfer.objectData.fieldsCollector(charge_option)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.payment_details_to_beneficiary"))
								colName = "fundTransfer.objectData.fieldsCollector(payment_details_to_beneficiary)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.remittance_code"))
								colName = "fundTransfer.objectData.fieldsCollector(remittance_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.payment_details_ft"))
								colName = "fundTransfer.objectData.fieldsCollector(payment_details_ft)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.notify_beneficiary_email"))
								colName = "fundTransfer.objectData.fieldsCollector(notify_beneficiary_email)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_address_line_4"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_address_line_4)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_name_2"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_name_2)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_name_3"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_name_3)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.beneficiary_postal_code"))
								colName = "fundTransfer.objectData.fieldsCollector(beneficiary_postal_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collecting_bank_code"))
								colName = "fundTransfer.objectData.fieldsCollector(collecting_bank_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collecting_branch_code"))
								colName = "fundTransfer.objectData.fieldsCollector(collecting_branch_code)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collectors_id"))
								colName = "fundTransfer.objectData.fieldsCollector(collectors_id)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.collectors_name"))
								colName = "fundTransfer.objectData.fieldsCollector(collectors_name)";
							else if(colName.equals("fundTransfer.objectData.fieldsCollector.drawn_on_country"))
								colName = "fundTransfer.objectData.fieldsCollector(drawn_on_country)";
							else if(colName.equals("listOfCounterparties.counterparty_address_line_1"))
								colName = "listOfCounterparties[0].counterparty_address_line_1";
							else if(colName.equals("listOfCounterparties.counterparty_address_line_2"))
								colName = "listOfCounterparties[0].counterparty_address_line_2";
							else if(colName.equals("listOfCounterparties.counterparty_country"))
								colName = "listOfCounterparties[0].counterparty_country";
							else if(colName.equals("listOfCounterparties.counterparty_dom"))
								colName = "listOfCounterparties[0].counterparty_dom";
							else if(colName.equals("listOfCounterparties.counterparty_name"))
								colName = "listOfCounterparties[0].counterparty_name";
							*/
							xmldata[i] =  colName;
							csvColumnsStartEndLengthForFixed[i] = colStartPos+"||"+colLength;
							csvColumnsFormat[i] = colFormat;
	
						}
					}
					
				}
			}
			catch (Exception e)
			{
				LOG.error("ClientBulkUPloadCSVStandardMode :" + e.getMessage());
			}
			com.misys.portal.common.tracer.Log.info(this.getClass(), "BULKUPLOAD INTERFACE > End Executing Method getColumnForTemplate() Try 1");

		}
		catch (Exception e)
		{
			LOG.error( e.getMessage());
			LOG.info("BULKUPLOAD INTERFACE > Error In getColumnForTemplate()" + e.getMessage());
		}

		return xmldata;
	}
	
	public CellProcessor[] getColumnProcessorForTemplate()
	{
		if (csvColumnsFromTemplate == null)
		{	
			try
			{
				csvColumnsFromTemplate  = getColumnForTemplate();
			}
			catch(Exception e)
			{
				LOG.info("BULKUPLOAD INTERFACE > Error While Get Template Defination" + e.getStackTrace().toString());
			}
		}
		
		if (csvColumnsFromTemplate == null)
		{
			return null;
		}
		
		final CellProcessor[] processors = new CellProcessor[csvColumnsFromTemplate.length];
		DecimalFormatSymbols fmtSymbols = new DecimalFormatSymbols();
		fmtSymbols.setDecimalSeparator('.');

		try
		{
			if(csvColumnsFromTemplate !=null){
				
			
				for (int i = 0; i < csvColumnsFromTemplate.length; i++)
				{
					/*String ColumnsName = null;
					if (DELIMITER_TYPE.equals("dynamic"))
					{
						ColumnsName = csvColumnsFromTemplate[i];
					}
					else if (DELIMITER_TYPE.equals("fixed"))
					{
						ColumnsName = csvColumnsFromTemplate[i].split("\\|\\|")[0];
					}*/
					
					if (csvColumnsFromTemplate[i].equals("bulk.sub_product_code"))
					{
						processors[i] = new IsIncludedIn(UPLOAD_TYPES); // UPLOAD TYPE (UPMT3, UPTPT, UPINT,
																		// UPDOM)
					}
					else if (csvColumnsFromTemplate[i].equals("bulk.applicant_act_no") || 
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].counterparty_act_no") ||
							//csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(remittance_code)") ||
							csvColumnsFromTemplate[i].equals("fundTransfer.adv_send_mode") ||
							csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(collectors_name)") ||
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].counterparty_name") ||
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].cpty_bank_name") ||
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].cpty_bank_address_line_1") ||
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].counterparty_address_line_1"))
					{
						processors[i] = new StrNotNullOrEmpty(new StrMinMax(1, 35));
					}
					else if (csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(collectors_id)"))
					{
						processors[i] = new StrNotNullOrEmpty(new StrMinMax(1, 20));
					}
					else if (csvColumnsFromTemplate[i].equals("bulk.bk_cur_code"))
					{
						processors[i] = new IsIncludedIn(getCurrCodes()); // Bulk Narrative
					}
					else if (csvColumnsFromTemplate[i].equals("bulk.value_date"))
					{
						processors[i] = new ParseDate(csvColumnsFormat[i]); // Value Date					
					}
					else if (csvColumnsFromTemplate[i].equals("fundTransfer.tnx_amt"))
					{
						AMOUNT_FIELD_POS = i;
						if(csvColumnsFormat[i].equals("english") || csvColumnsFormat[i].equals(""))
						{
							processors[i] = new NotNull(new ParseBigDecimal(fmtSymbols)); // // Transaction Amount
						}
						else if(csvColumnsFormat[i].equals("french"))
						{
							fmtSymbols.setDecimalSeparator('.');
							processors[i] = new NotNull(new ParseBigDecimal(fmtSymbols)); // // Transaction Amount
						}
					}
					else if (csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(charge_option)"))
					{
						processors[i] = new Optional(new IsIncludedIn(CHARGE_OPTION_TYPES, new ConvertNullTo("BEN",new Strlen(3))));// Charge type for MT103: OUR, BEN, SHA;
					}
					else if (csvColumnsFromTemplate[i].equals("listOfCounterparties[0].counterparty_actiso_code"))
					{
						processors[i] = new StrMinMax(1, 5); // // Beneficiary's Bank Code (BIC code if MT103)
					}
					else if (csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(notify_beneficiary_email)") ||
							csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(beneficiary_name_2)") ||
							csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(beneficiary_address_line_4)") ||
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].counterparty_address_line_2") ||
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].counterparty_dom)") ||
							csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector(beneficiary_name_3)"))
					{
						processors[i] = new Optional(new StrMinMax(1, 35));// Notify Beneficiary Email
					}
					else if (csvColumnsFromTemplate[i].equals("listOfCounterparties[0].counterparty_country") ||
							csvColumnsFromTemplate[i].equals("listOfCounterparties[0].cpty_bank_country"))
					{
						processors[i] = new Optional(new StrMinMax(1, 2));
					}
					else if (csvColumnsFromTemplate[i].equals("fundTransfer.objectData.fieldsCollector.payment_details_ft"))
					{
						processors[i] = new Optional(new StrMinMax(1, 140));
					}
					else
					{
						processors[i] = new Optional(new StrMinMax(1, 35));
					}
				}
			}
			LOG.info("BULKUPLOAD INTERFACE > End Executing Method getColumnProcessorForTemplate() in Try");
		}
		catch(Exception ex)
		{
			LOG.error("ClientBulkUPloadCSVStandardMode :" + ex.getMessage());
		}
		return processors;
	}
	protected ArrayList<String[]> GetBulkFiles(String object,String[] columns, CellProcessor[] processorcolumns,BulkFile bulkFile) throws Exception
	{
		List<String> mlist = new ArrayList<String>();
		List<String> olist = new ArrayList<String>();
		List<String> Arvalues = new ArrayList<String>();
		Map<String, Object> map = null;
		boolean bContinue = true;
		ICsvMapReader mapReader = null;
		String[] objectArr = object.split("\n");
		String[] newobject = null;
		//String csvDelimiter = ","; 
		char csvDelimiter = ','; 
		int bkfile = 0;
		String[] linenumber = null;
		ArrayList<String[]> ReturnList = new ArrayList<String[]>();
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		
		LOG.info("BULKUPLOAD INTERFACE > Executing Method GetBulkFiles() in Try");

		try
		{
			
			//Convert FIXED/Other delimiter File to SCV
			if(!DELIMITER.equals(String.valueOf(csvDelimiter)))
			{
				if(DELIMITER_TYPE.equals("dynamic"))
				{
					for(int i = 0;i<objectArr.length;i++)
					{
						int noofOcc = csvColumnsFromTemplate.length;
						
						/*for(char cc : objectArr[i].toCharArray())
						{
							if(cc == csvDelimiter)
							{
								noofOcc++;
							}
						}*/
						
						String[] fields = objectArr[i]. split("\\"+DELIMITER,noofOcc);
						String csvConvertString = "";
						
						for(int a=0;a<fields.length;a++)
						{
							if(a== AMOUNT_FIELD_POS)
							{
								if(csvColumnsFormat[AMOUNT_FIELD_POS].equals("french"))
								{
									fields[a] = fields[a].replaceAll("U066B", ".");
									fields[a] = fields[a].replaceAll(",", ".");
								}
							}

							if (csvConvertString.equals(""))
							{
								csvConvertString = fields[a];
							}
							else
							{
								csvConvertString = csvConvertString + csvDelimiter + fields[a];
							}
						}
						
						objectArr[i] = csvConvertString;
					}
				}
				else if(DELIMITER_TYPE.equals("fixed"))
				{
					for(int i=0;i<objectArr.length;i++)
					{
						String csvConvertString = "";
	
						for(int a=0;a<csvColumnsStartEndLengthForFixed.length;a++)
						{
							String[] LegthArr = csvColumnsStartEndLengthForFixed[a].split("\\|\\|");
							String field = objectArr[i].substring(Integer.parseInt(LegthArr[0])-1,Integer.parseInt(LegthArr[1]));
							if(a== AMOUNT_FIELD_POS)
							{
								if(csvColumnsFormat[AMOUNT_FIELD_POS].equals("french"))
								{
									field = field.replaceAll("U066B", ".");
									field = field.replaceAll(",", ".");
								}
							}
							if (csvConvertString.equals(""))
							{
								csvConvertString = field; //objectArr[i].substring(Integer.parseInt(LegthArr[0])-1,Integer.parseInt(LegthArr[1]));
							}
							else
							{
								csvConvertString = csvConvertString + csvDelimiter + field;
							}
						}
						
						objectArr[i] = csvConvertString;
					}
				}
				
				String newStringObject = "";
	
				for(int i = 0; i<objectArr.length;i++)
				{
					if (newStringObject.equals(""))
					{
						newStringObject = objectArr[i];
					}
					else
					{	
						newStringObject = newStringObject + "\n" + objectArr[i];
					}
				}
				object = newStringObject;
			}
		}
		catch(Exception ex)
		{
			LOG.error("ClientBulkUPloadCSVStandardMode :" + ex.getMessage());			
		}
		//EndConvert FIXED delimiter File to SCV
		
		try
		{
			mapReader = new CsvMapReader(new StringReader((String) object),CsvPreference.STANDARD_PREFERENCE);
			 
			while (bContinue)
			{
				
				map = mapReader.read(columns, processorcolumns);
				String myvalues = "";
				if (map != null)
				{
					for (String key : map.keySet())
					{
						if(key.startsWith("bulk") || key.startsWith("narrative_additional_instructions"))
						{
							Object value = map.get(key);
							
							//if (value instanceof Date)
							//{
								//value = new Timestamp(((Date) value).getTime());
								//value = dateFormat.format(value);
							//}
							if(StringUtils.isEmpty(myvalues))
								myvalues = key + "=" + value;
							else
								myvalues = myvalues + ", " + key + "=" + value;
						}
					}
					
					Arvalues.add(map.toString());
					
					if (!mlist.contains(myvalues))
					{
						mlist.add(myvalues);
						mlist.indexOf(myvalues);
						olist.add(Integer.toString(mlist.indexOf(myvalues)));
						bkfile += 1;
					}
					else if (mlist.contains(myvalues))
					{
						olist.add(Integer.toString(mlist.indexOf(myvalues)));
					}
					 
				}
				else
					bContinue = false;
			}
			 
			if(mlist.size() > 0)
			{
				newobject = new String[mlist.size()];
				linenumber = new String[mlist.size()];
				int bki = 0;
				for (String LineNo : olist)
				{
					if(newobject[Integer.valueOf(LineNo)] == null)
					{
						newobject[Integer.valueOf(LineNo)] = objectArr[bki];
						linenumber[Integer.valueOf(LineNo)] = String.valueOf(bki + 1);
					}
					else
					{
						newobject[Integer.valueOf(LineNo)] = newobject[Integer.valueOf(LineNo)] + "\n" + objectArr[bki];
						linenumber[Integer.valueOf(LineNo)] = linenumber[Integer.valueOf(LineNo)] + "\n" + String.valueOf(bki + 1);
					}
					
					bki += 1;
				}
				
				ReturnList.add(newobject);
				ReturnList.add(linenumber);
			}
			 
		}
		catch (SuperCsvCellProcessorException sccp)
		{
			createError(bulkFile, sccp, BulkErrorLevel.BATCH_LEVEL_ERROR);
			String[] ErrorArry = new String[1];
			ErrorArry[0] = object;
			ReturnList.add(ErrorArry);
			ErrorArry[0] = "error";
			ReturnList.add(ErrorArry);
			return ReturnList;  
		}
		catch (SuperCsvException sce)
		{
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			String[] ErrorArry = new String[1];
			ErrorArry[0] = object;
			ReturnList.add(ErrorArry);
			ErrorArry[0] = "error";
			ReturnList.add(ErrorArry);
			return ReturnList;  
		}
		catch (Exception e)
		{
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			String[] ErrorArry = new String[1];
			ErrorArry[0] = object;
			ReturnList.add(ErrorArry);
			ErrorArry[0] = "error";
			ReturnList.add(ErrorArry);
			return ReturnList;  
		}
		finally
		{
			if (mapReader != null)
			{
				mapReader.close();
			}
		}

		return ReturnList;  
		//return newobject;
	}

	public void processUploadedBulkFileForTemplate(String object, String fileFormat, BulkUploadHolder holder,
			TransactionProductFile file) throws Exception
	{

		CellProcessor[] headerProcessor = null;
		
		LOG.info("BULKUPLOAD INTERFACE > Executing Method Upload From Template");

		csvColumnsFromTemplate = null;
		processorsColumnsFromTemplate = null;

		LOG.info( "BULKUPLOAD INTERFACE > Executing Method Upload From Tempalte GetColumnPorcess");
		if (processorsColumnsFromTemplate == null)
			processorsColumnsFromTemplate  = getColumnProcessorForTemplate();
		
		LOG.info("BULKUPLOAD INTERFACE > Executing Method Upload From Tempalte");
		if(csvColumnsFromTemplate != null)
		{
			LOG.info("Template Defination > " + csvColumnsFromTemplate.toString());
		}
		
		BulkFile bulkFile = null;
		bulkFile = (BulkFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_BK);
		String bulkType = "1";
		String[] objectArr = null;
		ArrayList<String[]> objectArrList = new ArrayList<String[]>();
		String[] BatchlinenumberArr = null;
		if(UPLOAD_FILE_TYPE.equals("PAYMT"))
		{
			objectArrList = GetBulkFiles(object,csvColumnsFromTemplate,processorsColumnsFromTemplate, bulkFile);
			objectArr = objectArrList.get(0);
			BatchlinenumberArr = objectArrList.get(1);
		}
		else
		{
			
			objectArr = new String[1];
			objectArr[0] = object;
		}

		LOG.info("Batch Information > " + objectArr.toString());

		BulkUploadFileFormatService bulkuploadService = null;

		if (processorsColumnsFromTemplate == null)
		{
			objectArr = null;
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.BATCH_LEVEL_ERROR);
		}

		if(objectArr == null || objectArr.equals("error"))
		{
			
			holder.getBulkfiles().put(bulkType, bulkFile);
		}
		else
		{
			LOG.info("BULKUPLOAD INTERFACE > Executing Method Upload From Tempalte Main Body");
			for (int i = 0; i < objectArr.length; i++)
			{
				
				ICsvMapReader mapReader = null;
				boolean bContinue = true;
				String newobject = objectArr[i];
				String[] linenumberArr = null;
				int Line = 0;
				String LineNumber = "";
				
				if(UPLOAD_FILE_TYPE.equals("PAYMT"))
				{
					if(BatchlinenumberArr != null)
					{
						linenumberArr = BatchlinenumberArr[i].split("\n");
					}
					else
					{
						linenumberArr = new String[1];
						linenumberArr[0] = "SingleBatch";
					}
				}
				else
				{
					linenumberArr = new String[1];
					linenumberArr[0] = "SingleBatch";
				}
				
				try
				{
					if(i>0) //Create New Bulkfile When Multipul batches
					{
						bulkFile = (BulkFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_BK);
					}
					
					Bulk bulk = bulkFile.getBulk();
					
					mapReader = new CsvMapReader(new StringReader((String) newobject),
							CsvPreference.STANDARD_PREFERENCE);
					try
					{
						bulkuploadService = (BulkUploadFileFormatService) TurbineServices.getInstance()
								.getService(BulkUploadFileFormatService.SERVICE_NAME);
		
						headerProcessor = bulkuploadService.getHeaderProcessor();
		
					}
					catch (Exception e)
					{
						GTPException.log("Exception while calling the service", e);
		
					}
		
					String[] headerColumns = bulkuploadService.getHeaderColumns(fileFormat);
					Map<String, Object> headerMap = null;
					try
					{
						headerMap = mapReader.read(headerColumns, headerProcessor);
						if (headerMap != null)
						{
							
							if(!linenumberArr[0].equals("SingleBatch"))
							{
								if(Line == 0)
								{
									StringField linenumfield = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
									linenumfield.setValue(BatchlinenumberArr[i]);
									linenumfield.setName("line_number");
									bulk.getObjectData().addField("line_number", linenumfield);
									bulk.getObjectData().getField("line_number").setTransactionOnly(true);
								}

								LineNumber = linenumberArr[Line]; 
							}
							else
							{
								LineNumber = String.valueOf(mapReader.getLineNumber());
							}

							mapToBulkForTemplate(
									headerMap,
										bulkFile,
										MAP_MODE_HEADER,
										//String.valueOf(mapReader.getLineNumber()),
										LineNumber,
										file);
						
							Line += 1;
							
							if (LOG.isDebugEnabled())
							{
								LOG.debug(String.format(
										"lineNo=%s, rowNo=%s, headerMap=%s",
											mapReader.getLineNumber(),
											mapReader.getRowNumber(),
											headerMap));
							}
						}
					}
					catch (SuperCsvCellProcessorException sccp)
					{
						createError(bulkFile, sccp, BulkErrorLevel.BATCH_LEVEL_ERROR);
						bContinue = false;
					}
					catch (SuperCsvException sce)
					{
						ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
						bContinue = false;
					}
					
					String[] transactionColumns = null;
					CellProcessor[] transactionProcessor = null;
					
					if (bContinue)
					{
						bulkType = bulk.getSub_product_code().getValue();
						
						if(UPLOAD_FILE_TYPE.equals("PAYMT"))
						{
							file.getProduct().getObjectData().getField("product_type").setValue(bulkType,"en");
						}
						
						String uploadType = file.getProduct()
								.getObjectData()
								.getField("product_type")
								.getStringValue();
						
						//String uploadType = bulkType;
						
						if (StringUtils.isNotEmpty(bulkType)
								&& StringUtils.isNotEmpty(uploadType)
									&& !bulkType.equals(uploadType))
						{
							ErrorHandler.createError(
									bulkFile,
										BulkValidationErrorCodes.FILE_TYPES_DONOT_MATCH,
										BulkErrorLevel.FILE_LEVEL_ERROR);
							bContinue = false;
						}
					}
		
					if (bContinue)
					{
						transactionColumns = bulkuploadService.getTransactionColumns(fileFormat, bulkType);
		
						transactionProcessor = bulkuploadService.getTransactionProcessor(headerMap);
					}
		
					Map<String, Object> transactionMap = null;
					while (bContinue)
					{
						try
						{
							if (transactionColumns != null && transactionProcessor != null)
							{
								transactionMap = mapReader.read(transactionColumns, transactionProcessor);
							}
							if (transactionMap != null)
							{
								if(!linenumberArr[0].equals("SingleBatch"))
								{
									LineNumber = linenumberArr[Line]; 
								}
								else
								{
									LineNumber = String.valueOf(mapReader.getLineNumber());
								}

								mapToBulkForTemplate(
										transactionMap,
											bulkFile,
											MAP_MODE_TRANSACTION,
											//String.valueOf(mapReader.getLineNumber()),
											LineNumber,
											file);
								Line += 1;
								if (LOG.isDebugEnabled())
								{
									LOG.debug(String.format(
											"lineNo=%s, rowNo=%s, transactionMap=%s",
												//mapReader.getLineNumber(),
												LineNumber,
												mapReader.getRowNumber(),
												transactionMap));
								}
							}
							else
							{
								// EOF reached
								break;
							}
						}
						catch (SuperCsvCellProcessorException sccp)
						{
							FundTransferFile ftfile = (FundTransferFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_FT);
							ftfile.getListOfCounterparties().add(new Counterparty());
							ftfile.getFundTransfer().getTnx_amt().setValue(new BigDecimal(0));
							// Initiate object data fields for MT103
							if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_MT103.equals(bulkType)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EMPLOYEE.equals(bulkType)
										|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EXECUTIVE.equals(bulkType))
							{
								ObjectData objDataFt = ftfile.getFundTransfer().getObjectData();
								objDataFt.addField("payment_details_to_beneficiary", new StringField(35));
								objDataFt.addField("charge_option", new StringField(3));
								objDataFt.addField("payment_details_ft", new StringField(140));
							}
							createError(ftfile, sccp, BulkErrorLevel.TRANSACTION_LEVEL_ERROR);
							StringField linenumfield = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
							linenumfield.setValue(String.valueOf(mapReader.getLineNumber()));
							linenumfield.setName("line_number");
							ftfile.getFundTransfer().getObjectData().addField("line_number", linenumfield);
							ftfile.getFundTransfer()
									.getObjectData()
									.getField("line_number")
									.setTransactionOnly(true);
		
							String bulkTypeError = bulk.getSub_product_code().getStringValue();
							if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_INT.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EMPLOYEE.equals(bulkTypeError)
										|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EXECUTIVE.equals(bulkTypeError))
							{
								bulkFile.getBulk()
										.getChild_sub_product_code()
										.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
								ftfile.getFundTransfer()
										.getSub_product_code()
										.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
							}
							else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_TPT.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EMPLOYEE.equals(bulkTypeError)
										|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EXECUTIVE.equals(bulkTypeError))
							{
								bulkFile.getBulk()
										.getChild_sub_product_code()
										.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
								ftfile.getFundTransfer()
										.getSub_product_code()
										.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
							}
							else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_MT103.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EMPLOYEE.equals(bulkTypeError)
										|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EXECUTIVE.equals(bulkTypeError))
							{
								bulkFile.getBulk().getChild_sub_product_code().setValue(BusinessCodes.N047_MT103);
								ftfile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_MT103);
							}
							else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_DOM.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EMPLOYEE.equals(bulkTypeError)
										|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EXECUTIVE.equals(bulkTypeError))
							{
								bulkFile.getBulk()
										.getChild_sub_product_code()
										.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
								ftfile.getFundTransfer()
										.getSub_product_code()
										.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
							}
							else if(BusinessCodes.N047_BK_UPLOAD_COLLECTION_DOM.equals(bulkTypeError))
							{
								bulkFile.getBulk()
								.getChild_sub_product_code()
								.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
								ftfile.getFundTransfer()
										.getSub_product_code()
										.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
							}

							bulkFile.getProduct_file_set().add(ftfile);
							if (LOG.isInfoEnabled())
							{
								LOG.info(String.format(
										"lineNo=%s, rowNo=%s, headerMap=%s",
											mapReader.getLineNumber(),
											mapReader.getRowNumber(),
											transactionMap));
							}
						}
						catch (SuperCsvException sce)
						{
							if (LOG.isInfoEnabled())
							{
		
								ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
							}
							bContinue = false;
						}
					} // end while
		
				}
				finally
				{
					if (mapReader != null)
					{
						mapReader.close();
					}
				}
				String newbulkType = bulkType + i;
				holder.getBulkfiles().put(newbulkType, bulkFile);
					
				/*Attachment originalFile = new Attachment();
				bulkFile.getListOfAttachments().add(originalFile);
		
				// Set the bulk total
				BigDecimal bulkTotal = new BigDecimal(0);
				for (TransactionProductFile tpFile : bulkFile.getProduct_file_set())
				{
					FundTransferFile ftFile = (FundTransferFile) tpFile;
					bulkTotal = bulkTotal.add(ftFile.getFundTransfer().getTnx_amt().getValue());
				}
				bulkFile.getBulk().getBk_total_amt().setValue(bulkTotal);
		
				originalFile.getFile_attachment().setValue(
						object.toString().getBytes(DefaultResourceProvider.DEFAULT_ENCODING));
				holder.getListOfTransactionProductFiles().add(bulkFile);*/
		
				if (LOG.isDebugEnabled())
				{
					LOG.debug("Bulk generated: " + bulkFile.toXML(DefaultResourceProvider.LANGUAGE));
				}
			}
		}	
	}
	
	public void processUploadedBulkFileForFixFormat(String object, String fileFormat, BulkUploadHolder holder,
			TransactionProductFile file) throws Exception
	{

		Object RequestContent = object;
		
		
		BulkFile bulkFile = null;
		bulkFile = (BulkFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_BK);
		String bulkType = "1";
		String OrignalObject = object;
		
		if(UPLOAD_FILE_TYPE.equals("PAYRL"))
		{
			object = ConvertPayrollToCSV(object,bulkFile);
		}
		else if(UPLOAD_FILE_TYPE.equals("COLLE"))
		{
			object = ConvertDirectDebitToCSV(object,bulkFile);
		}
		else
		{
			object = "";
		}
		
		if(object == null)
		{
			holder.getBulkfiles().put(bulkType, bulkFile);
		}
		else
		{
		
			CellProcessor[] headerProcessor = null;
	
			BulkUploadFileFormatService bulkuploadService = null;
	
	
			ICsvMapReader mapReader = null;
			boolean bContinue = true;
			bulkType = "";
			try
			{
	
				Bulk bulk = bulkFile.getBulk();
				mapReader = new CsvMapReader(new StringReader((String) object),
						CsvPreference.STANDARD_PREFERENCE);
				try
				{
					bulkuploadService = (BulkUploadFileFormatService) TurbineServices.getInstance()
							.getService(BulkUploadFileFormatService.SERVICE_NAME);
	
					headerProcessor = bulkuploadService.getHeaderProcessor();
	
				}
				catch (Exception e)
				{
					GTPException.log("Exception while calling the service", e);
	
				}
	
				String[] headerColumns = bulkuploadService.getHeaderColumns(fileFormat);
				Map<String, Object> headerMap = null;
				try
				{
					headerMap = mapReader.read(headerColumns, headerProcessor);
					if (headerMap != null)
					{
						mapToBulkForFixFormat(
								headerMap,
									bulkFile,
									MAP_MODE_HEADER,
									String.valueOf(mapReader.getLineNumber()),
									file);
						if (LOG.isDebugEnabled())
						{
							LOG.debug(String.format(
									"lineNo=%s, rowNo=%s, headerMap=%s",
										mapReader.getLineNumber(),
										mapReader.getRowNumber(),
										headerMap));
						}
					}
				}
				catch (SuperCsvCellProcessorException sccp)
				{
					createError(bulkFile, sccp, BulkErrorLevel.BATCH_LEVEL_ERROR);
					bContinue = false;
				}
				catch (SuperCsvException sce)
				{
					ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
					bContinue = false;
				}
	
				String[] transactionColumns = null;
				CellProcessor[] transactionProcessor = null;
	
				if (bContinue)
				{
					bulkType = bulk.getSub_product_code().getValue();
	
					String uploadType = file.getProduct()
							.getObjectData()
							.getField("product_type")
							.getStringValue();
	
					if (StringUtils.isNotEmpty(bulkType)
							&& StringUtils.isNotEmpty(uploadType)
								&& !bulkType.equals(uploadType))
					{
						ErrorHandler.createError(
								bulkFile,
									BulkValidationErrorCodes.FILE_TYPES_DONOT_MATCH,
									BulkErrorLevel.FILE_LEVEL_ERROR);
						bContinue = false;
					}
				}
	
				if (bContinue)
				{
					transactionColumns = bulkuploadService.getTransactionColumns(fileFormat, bulkType);
	
					transactionProcessor = bulkuploadService.getTransactionProcessor(headerMap);
				}
	
				Map<String, Object> transactionMap = null;
				while (bContinue)
				{
					try
					{
						if (transactionColumns != null && transactionProcessor != null)
						{
							transactionMap = mapReader.read(transactionColumns, transactionProcessor);
						}
						if (transactionMap != null)
						{
							mapToBulkForFixFormat(
									transactionMap,
										bulkFile,
										MAP_MODE_TRANSACTION,
										String.valueOf(mapReader.getLineNumber()),
										file);
							if (LOG.isDebugEnabled())
							{
								LOG.debug(String.format(
										"lineNo=%s, rowNo=%s, transactionMap=%s",
											mapReader.getLineNumber(),
											mapReader.getRowNumber(),
											transactionMap));
							}
						}
						else
						{
							// EOF reached
							break;
						}
					}
					catch (SuperCsvCellProcessorException sccp)
					{
						FundTransferFile ftfile = (FundTransferFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_FT);
						ftfile.getListOfCounterparties().add(new Counterparty());
						ftfile.getFundTransfer().getTnx_amt().setValue(new BigDecimal(0));
						// Initiate object data fields for MT103
						if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_MT103.equals(bulkType)
								|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EMPLOYEE.equals(bulkType)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EXECUTIVE.equals(bulkType))
						{
							ObjectData objDataFt = ftfile.getFundTransfer().getObjectData();
							objDataFt.addField("payment_details_to_beneficiary", new StringField(35));
							objDataFt.addField("charge_option", new StringField(3));
						}
						createError(ftfile, sccp, BulkErrorLevel.TRANSACTION_LEVEL_ERROR);
						StringField linenumfield = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
						linenumfield.setValue(String.valueOf(mapReader.getLineNumber()));
						linenumfield.setName("line_number");
						ftfile.getFundTransfer().getObjectData().addField("line_number", linenumfield);
						ftfile.getFundTransfer()
								.getObjectData()
								.getField("line_number")
								.setTransactionOnly(true);
	
						String bulkTypeError = bulk.getSub_product_code().getStringValue();
						if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_INT.equals(bulkTypeError)
								|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EMPLOYEE.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EXECUTIVE.equals(bulkTypeError))
						{
							bulkFile.getBulk()
									.getChild_sub_product_code()
									.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
							ftfile.getFundTransfer()
									.getSub_product_code()
									.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
						}
						else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_TPT.equals(bulkTypeError)
								|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EMPLOYEE.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EXECUTIVE.equals(bulkTypeError))
						{
							bulkFile.getBulk()
									.getChild_sub_product_code()
									.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
							ftfile.getFundTransfer()
									.getSub_product_code()
									.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
						}
						else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_MT103.equals(bulkTypeError)
								|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EMPLOYEE.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EXECUTIVE.equals(bulkTypeError))
						{
							bulkFile.getBulk().getChild_sub_product_code().setValue(BusinessCodes.N047_MT103);
							ftfile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_MT103);
						}
						else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_DOM.equals(bulkTypeError)
								|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EMPLOYEE.equals(bulkTypeError)
									|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EXECUTIVE.equals(bulkTypeError))
						{
							bulkFile.getBulk()
									.getChild_sub_product_code()
									.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
							ftfile.getFundTransfer()
									.getSub_product_code()
									.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
						}
						else if(BusinessCodes.N047_BK_UPLOAD_COLLECTION_DOM.equals(bulkTypeError))
						{
							bulkFile.getBulk()
							.getChild_sub_product_code()
							.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
							ftfile.getFundTransfer()
									.getSub_product_code()
									.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
						}

						bulkFile.getProduct_file_set().add(ftfile);
						if (LOG.isInfoEnabled())
						{
							LOG.info(String.format(
									"lineNo=%s, rowNo=%s, headerMap=%s",
										mapReader.getLineNumber(),
										mapReader.getRowNumber(),
										transactionMap));
						}
					}
					catch (SuperCsvException sce)
					{
						if (LOG.isInfoEnabled())
						{
	
							ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
						}
						bContinue = false;
					}
				} // end while
	
			}
			finally
			{
				if (mapReader != null)
				{
					mapReader.close();
				}
			}
	
			holder.getBulkfiles().put(bulkType, bulkFile);
	
			/*Attachment originalFile = new Attachment();
			bulkFile.getListOfAttachments().add(originalFile);
	
			// Set the bulk total
			BigDecimal bulkTotal = new BigDecimal(0);
			for (TransactionProductFile tpFile : bulkFile.getProduct_file_set())
			{
				FundTransferFile ftFile = (FundTransferFile) tpFile;
				bulkTotal = bulkTotal.add(ftFile.getFundTransfer().getTnx_amt().getValue());
			}
			bulkFile.getBulk().getBk_total_amt().setValue(bulkTotal);
	
			originalFile.getFile_attachment().setValue(
					object.toString().getBytes(DefaultResourceProvider.DEFAULT_ENCODING));
			holder.getListOfTransactionProductFiles().add(bulkFile);*/
	
			if (LOG.isDebugEnabled())
			{
				LOG.debug("Bulk generated: " + bulkFile.toXML(DefaultResourceProvider.LANGUAGE));
			}
		}
	}

	protected void mapToBulkForFixFormat(Map<String, Object> map, BulkFile bulk, String mode, String linenum,
			TransactionProductFile file) throws Exception
	{
		String regex = "^0*";
		try
		{
			Object bean = null;
			if (MAP_MODE_TRANSACTION.equals(mode))
			{
				FundTransferFile ftfile = (FundTransferFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_FT);
				ObjectData objDataFt = ftfile.getFundTransfer().getObjectData();
				objDataFt.addField("payment_details_to_beneficiary", new StringField(35));
				objDataFt.addField("charge_option", new StringField(3));
				objDataFt.addField("remittance_code", new StringField(35));
				objDataFt.addField("debit_credit_flag", new StringField(1));
				objDataFt.addField("reason_code", new StringField(1));
				objDataFt.addField("filler", new StringField(38));
				objDataFt.addField("remittance_information", new StringField(140));
				objDataFt.addField("customer_reference_number", new StringField(35));
				objDataFt.addField("mandate_id", new StringField(35));
				objDataFt.addField("identification", new StringField(35));
				objDataFt.addField("identification_type", new StringField(35));
				objDataFt.addField("frequency", new StringField(10));
				objDataFt.addField("date_of_signature", new StringField(35));
				objDataFt.addField("electronic_signature", new StringField(1025));
				objDataFt.addField("first_collection_date", new StringField(35));
				objDataFt.addField("final_collection_date", new StringField(35));
				// Set the sub-product code
				String bulkType = bulk.getSub_product_code().getStringValue();
				if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_INT.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_INT_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk()
							.getChild_sub_product_code()
							.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
					ftfile.getFundTransfer()
							.getSub_product_code()
							.setValue(BusinessCodes.N047_INTERNAL_TRANSFER);
				}
				else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_TPT.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_TPT_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk()
							.getChild_sub_product_code()
							.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
					ftfile.getFundTransfer()
							.getSub_product_code()
							.setValue(BusinessCodes.N047_THIRD_PARTY_TRANSFER);
				}
				else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_MT103.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_MT103_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk().getChild_sub_product_code().setValue(BusinessCodes.N047_MT103);
					ftfile.getFundTransfer().getSub_product_code().setValue(BusinessCodes.N047_MT103);
				}
				else if (BusinessCodes.N047_BK_UPLOAD_PAYMENT_DOM.equals(bulkType)
						|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EMPLOYEE.equals(bulkType)
							|| BusinessCodes.N047_BK_UPLOAD_PAYROLL_DOM_EXECUTIVE.equals(bulkType))
				{
					bulk.getBulk()
							.getChild_sub_product_code()
							.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
					ftfile.getFundTransfer()
							.getSub_product_code()
							.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
				}
				else if(BusinessCodes.N047_BK_UPLOAD_COLLECTION_DOM.equals(bulkType))
				{
					bulk.getBulk()
					.getChild_sub_product_code()
					.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
					ftfile.getFundTransfer()
							.getSub_product_code()
							.setValue(BusinessCodes.N047_DOMESTIC_TRANSFER);
				}
				StringField linenumfield = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
				linenumfield.setValue(linenum);
				linenumfield.setName("line_number");
				ftfile.getFundTransfer().getObjectData().addField("line_number", linenumfield);
				ftfile.getFundTransfer()
						.getObjectData()
						.getField("line_number")
						.setTransactionOnly(true);
				
				//Added by Mahesh for PAB
				
				SecureEmail se = null;
				Entity entity = null ;
				if (file.getProduct() instanceof SecureEmail)
				{
					se = (SecureEmail) file.getProduct();
				}
				if (se != null
						&& StringUtils.isNotEmpty(se.getInp_user_id().getStringValue()))
				{					
					if(se.getEntity().getValue() != null)
					{
						entity = new Entity();
						entity.setAbbv_name(new StringField(se.getEntity().getValue()));
					}					
					String pabFlag = Utils.getUserAccountPABFlag(
							se.getInp_user_id().getStringValue(),
								bulk.getBulk().getApplicant_act_no().getStringValue(),
								se.getEntity().getStringValue());
					if (StringUtils.isNotEmpty(pabFlag) && "Y".equals(pabFlag))
					{
						StringField pabField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						pabField.setName("applicant_act_pab");
						StringField preApprovedStatusField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						preApprovedStatusField.setName("pre_approved_status");
						pabField.setValue("Y");
						ftfile.getFundTransfer().getObjectData().addField("applicant_act_pab", pabField);
						ftfile.getFundTransfer().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						bulk.getBulk().getObjectData().addField("applicant_act_pab", pabField);
						bulk.getBulk().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						preApprovedStatusField.setValue("Y");
						bulk.getBulk().getObjectData().addField("pre_approved_status", preApprovedStatusField);
						bulk.getBulk().getObjectData().getField("pre_approved_status").setTransactionOnly(true);
					}else {
						StringField pabField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						pabField.setName("applicant_act_pab");
						StringField preApprovedStatusField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);					
						preApprovedStatusField.setName("pre_approved_status");
						pabField.setValue("N");
						ftfile.getFundTransfer().getObjectData().addField("applicant_act_pab", pabField);
						ftfile.getFundTransfer().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						bulk.getBulk().getObjectData().addField("applicant_act_pab", pabField);
						bulk.getBulk().getObjectData().getField("applicant_act_pab").setTransactionOnly(true);
						preApprovedStatusField.setValue("N");
						bulk.getBulk().getObjectData().addField("pre_approved_status", preApprovedStatusField);
						bulk.getBulk().getObjectData().getField("pre_approved_status").setTransactionOnly(true);
					}
				}			
				
				bulk.getProduct_file_set().add(ftfile);
				Counterparty cpty = new Counterparty();
				//cpty.getCpty_bank_code().setValue("CIB");
				ftfile.getListOfCounterparties().add(cpty);
				bean = ftfile;
			}
			else if (MAP_MODE_HEADER.equals(mode))
			{
				/*Account acct = retrieveDebitAccount(map.get("bulk.applicant_act_no")==null?"":(String)map.get("bulk.applicant_act_no"), file.getCompany_id().getValue());
				if(acct==null)
				{
					ErrorHandler.createError(
							bulk,
							"V00013",											
								Integer.parseInt(linenum),
								BulkErrorLevel.VALIDATION_LEVEL_ERROR);					
					
				}
				if(acct !=null &&acct.getAcct_name().getValue() !=null) 
				{
					bulk.getBulk().getApplicant_act_name().setValue(acct.getAcct_name().getValue());
					bulk.getBulk().getApplicant_act_cur_code().setValue(acct.getCur_code().getValue());
					bulk.getBulk().getApplicant_reference().setValue(acct.getBo_cust_number().getValue());
				
				}*/

				bulk.getBulk().getChild_product_code().setValue(BusinessCodes.N001_FT);
				ObjectData objDataBk = bulk.getBulk().getObjectData();
				objDataBk.addField("company_code", new StringField(10));
				objDataBk.addField("file_creation_date", new DateField());
				objDataBk.addField("filler", new StringField(31));
				objDataBk.addField("sender_name", new StringField(30));
				objDataBk.addField("category_purpose", new StringField(4));
				
				bean = bulk;
			}
			for (String key : map.keySet())
			{
				Object value = map.get(key);
				
				if(!key.startsWith("ignore"))
				{
					
					if (value instanceof Date)
					{
						value = new Timestamp(((Date) value).getTime());
					}
					else if (value instanceof String && !key.equals("fundTransfer.objectData.fieldsCollector(branch_code)") && UPLOAD_FILE_TYPE.equals("PAYRL"))
					{
						value = ((String) value).replaceAll(regex, "");
					}
					if (LOG.isDebugEnabled())
					{
						LOG.debug("key: " + key + ", value:" + value);
					}
					Object field = PropertyUtils.getProperty(bean, key);
					if (field instanceof CurrencyField && value != null)
					{
						/* As the BulkField objects have multiple "setValue" 
						methods, bean utils cannot set it directly */
						MethodUtils.invokeMethod(field, "setValue", value);
					}
					else if (field instanceof BulkField && value != null)
					{
						/* As the BulkField objects have multiple "setValue" 
						methods, bean utils cannot set it directly */
						MethodUtils.invokeMethod(field, "setValue", value);
					}
					else if (StringUtils.isNotEmpty((String) value))
					{
						// If not a BulkField, try to set directly
						BeanUtils.setProperty(bean, key, value);
					}
					
					if (UPLOAD_FILE_TYPE.equals("PAYRL") && key.equals("listOfCounterparties[0].cpty_branch_code"))
					{
						String keypayroll;
						Object field1;
						Object value1;
						keypayroll = "listOfCounterparties[0].cpty_bank_code";
						value1 = CPTY_BANK_CODE;
						field1 = PropertyUtils.getProperty(bean, keypayroll);
						MethodUtils.invokeMethod(field1, "setValue", value1);

						keypayroll = "listOfCounterparties[0].cpty_bank_name";
						value1 = CPTY_BANK_NAME;
						field1 = PropertyUtils.getProperty(bean, keypayroll);
						MethodUtils.invokeMethod(field, "setValue", value1);

						keypayroll = "listOfCounterparties[0].cpty_branch_name";
						value1 = CPTY_BRANCH_NAME;
						field1 = PropertyUtils.getProperty(bean, keypayroll);
						MethodUtils.invokeMethod(field, "setValue", value1);
					}
				}
			}
		}
		catch (Exception e)
		{
			LOG.error("ClientBulkUPloadCSVStandardMode :" + e.getMessage());
			throw e;
		}
	}
	
	protected String ConvertPayrollToCSV(String object,BulkFile bulkFile) throws Exception
	{
		String[] objectArr = object.split("\n");
		String[] objectreturn = new String[objectArr.length-1];
		String currencycode = "";
		String regex = "^0*";
		
		try
		{
			
			for (int i = 0; i < objectArr.length; i++)
			{
				if (objectArr[i].substring(0, 1).equals("H"))
				{
					//objectreturn[i] =  "ULINT,";
					
					objectreturn[i] =  PAYROLL_UPLOAD_TYPE + "," + objectArr[i].substring(0, 1) + "," +
									objectArr[i].substring(1, 11) + "," + 
									objectArr[i].substring(11, 13)  + "/" + objectArr[i].substring(13, 15) + "/20" + objectArr[i].substring(15, 17) + "," +
									objectArr[i].substring(17, 19) + "/" + objectArr[i].substring(19, 21) + "/20" + objectArr[i].substring(21, 23) + "," +
									objectArr[i].substring(23, 35);//  + "," +
									//objectArr[i].substring(35, 47)  + "," +
									//objectArr[i].substring(47) ;

					objectreturn[i] = objectreturn[i] + ",";
					
					if(objectArr[i].length() > 35)
					{
						if(objectArr[i].length() < 47)
							objectreturn[i] = objectreturn[i] + objectArr[i].substring(35, objectArr[i].length());
						else
							objectreturn[i] = objectreturn[i] + objectArr[i].substring(35, 47);
					}
					
					objectreturn[i] = objectreturn[i] + ",";
					
					if(objectArr[i].length() > 47)
					{
						if(objectArr[i].length() < 78)
							objectreturn[i] = objectreturn[i] + objectArr[i].substring(47, objectArr[i].length());
						else
							objectreturn[i] = objectreturn[i] + objectArr[i].substring(47, 78);
					}

				}
				else if (objectArr[i].substring(0, 1).equals("D"))
				{
					objectreturn[i] =  objectArr[i].substring(0, 1) + "," +
									objectArr[i].substring(1, 4) +  "," +
									objectArr[i].substring(4, 16) + "," +
									objectArr[i].substring(16, 19) + "," +
									objectArr[i].substring(19, 30) + "." + objectArr[i].substring(30, 32)+ "," +
									objectArr[i].substring(32, 33) + "," +
									objectArr[i].substring(33, 34);// + "," +
									//objectArr[i].substring(34);
					objectreturn[i] =  objectreturn[i] + ",";
					
					if(objectArr[i].length() > 34)
					{
						objectreturn[i] = objectreturn[i] + objectArr[i].substring(34,objectArr[i].length());
					}
					
					if (currencycode.equals(""))
					{
						currencycode = objectArr[i].substring(16, 19);
						objectreturn[0] =  objectreturn[0] + "," + currencycode; 
					}
				}
				else if (objectArr[i].substring(0, 1).equals("T"))
				{
					objectArr[i] =  objectArr[i].substring(0, 1) + ",";/* +
									objectArr[i].substring(1, 9) +  "," +
									objectArr[i].substring(9, 24) + "," +
									objectArr[i].substring(24, 27) + "," +
									objectArr[i].substring(27, 42) + "," +
									objectArr[i].substring(42, 45) + "," +
									objectArr[i].substring(45);*/ 
				}
			}
		}
		catch(Exception e)
		{
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			return null;			
		}
		String ReturnStr = "";
		
		try
		{
			for (int i = 0; i < objectreturn.length; i++)
			{
				if (ReturnStr.equals(""))
					ReturnStr = objectreturn[i];
				else
					ReturnStr = ReturnStr + "\n" + objectreturn[i];
			}
		}
		catch (SuperCsvCellProcessorException sccp)
		{
			createError(bulkFile, sccp, BulkErrorLevel.BATCH_LEVEL_ERROR);
			return null;			
		}
		catch (SuperCsvException sce)
		{
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			return null;			
		}
		catch (Exception e)
		{
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			return null;			
		}

		return ReturnStr;
	}

	protected String ConvertDirectDebitToCSV(String object, BulkFile bulkFile) throws Exception
	{
		String[] objectArr = object.split("\n");
		String[] objectreturn = new String[objectArr.length-1];
		String currencycode = "";
		String regex = "^0*";
		String[] FREQUENCY_CODE = Turbine.getConfiguration().getStringArray("direct.debit.frequency.code");
		String[] FREQUENCY_NAME = Turbine.getConfiguration().getStringArray("direct.debit.frequency.code.name");
		
		try
		{
			
			for (int i = 0; i < objectArr.length-1; i++)
			{
				//objectArr[i].replaceAll("|", "||");
				String MyString = objectArr[i];
				String[] LineArr = null; 

				if (objectArr[i].substring(0, 1).equals("H"))
				{
					LineArr = MyString.split("\\"+DIRECT_DEBIT_DELIMITER,7);
					LineArr[0] = DIRECT_DEBIT_TYPE +"," + LineArr[0]; 
					LineArr[1] = LineArr[1].substring(6,8) + "/" + LineArr[1].substring(4,6) + "/" + LineArr[1].substring(0,4);
					LineArr[2] = LineArr[2].substring(6,8) + "/" + LineArr[2].substring(4,6) + "/" + LineArr[2].substring(0,4);
					LineArr[LineArr.length -1] = LineArr[LineArr.length -1] + DIRECT_DEBIT_CURRENCY;
				}
				else if (objectArr[i].substring(0, 1).equals("D"))
				{
					LineArr = MyString.split("\\"+DIRECT_DEBIT_DELIMITER,24);
					/*if(LineArr[16] != null && !"".equals(LineArr[16]))
					{
						LineArr[16] = LineArr[16].substring(6,9) + "/" + LineArr[16].substring(4,7) + "/" + LineArr[16].substring(0,4);
					}
					if(LineArr[18] != null && !"".equals(LineArr[18]))
					{
						LineArr[18] = LineArr[18].substring(6,9) + "/" + LineArr[18].substring(4,7) + "/" + LineArr[18].substring(0,4);
					}
					if(LineArr[19] != null && !"".equals(LineArr[19]))
					{
						LineArr[19] = LineArr[19].substring(6,9) + "/" + LineArr[19].substring(4,7) + "/" + LineArr[19].substring(0,4);
					}*/
					int pak = Arrays.asList(FREQUENCY_CODE).indexOf(LineArr[15]);
					LineArr[15] = FREQUENCY_NAME[pak];
					
				}

				for(int b = 0; b < LineArr.length; b++)
				{
					if (objectreturn[i] == null )
					{
						objectreturn[i] = LineArr[b];
					}
					else
					{
						objectreturn[i] = objectreturn[i] + "," + LineArr[b];
					}
				}
			}
		}
		catch(Exception e)
		{
			LOG.error("ClientBulkUPloadCSVStandardMode :" + e.getMessage());
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			return null;			
//			throw e;			
		}
		
		String ReturnStr = "";
		
		try
		{
			for (int i = 0; i < objectreturn.length; i++)
			{
				if (ReturnStr.equals(""))
					ReturnStr = objectreturn[i];
				else
					ReturnStr = ReturnStr + "\n" + objectreturn[i];
			}
		}
		catch (SuperCsvCellProcessorException sccp)
		{
			createError(bulkFile, sccp, BulkErrorLevel.BATCH_LEVEL_ERROR);
			return null;			
		}
		catch (SuperCsvException sce)
		{
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			return null;			
		}
		catch (Exception e)
		{
			ErrorHandler.createError(bulkFile, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
			return null;			
		}
		
		return ReturnStr;
	}

	
}