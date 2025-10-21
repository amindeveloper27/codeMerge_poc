package com.misys.portal.client.interfaces.services.beneficiary.upload;

import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.services.TurbineBaseService;

import com.misys.portal.client.common.tools.CIBBeneficiaryUploadUtils;
import com.misys.portal.common.bulk.field.AccountField;
import com.misys.portal.common.bulk.field.CodeField;
import com.misys.portal.common.bulk.field.CurrencyField;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.currency.UnknownCurrencyException;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.BeneficiaryUploadUtils;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.incoming.BeneficiaryFileUploadHolder;
import com.misys.portal.interfaces.services.beneficiary.upload.BeneficiaryUploadValidateService;
import com.misys.portal.product.common.Attachment;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.systemfeatures.common.CSVReader;
import com.misys.portal.systemfeatures.common.StaticAccount;

public class BeneficiaryUploadValidateServiceImpl extends TurbineBaseService implements
		BeneficiaryUploadValidateService
{
	private static final String COUNTERPARTY_NAME = "counterparty_name";
	private static final String BENEFICIARY_ID = "beneficiary_id";
	private static final String ADDRESS_LINE_1 = "address_line_1";
	private static final String ADDRESS_LINE_2 = "address_line_2";
	private static final String DOM = "dom";
	private static final String ACCOUNT_NO = "account_no";
	private static final String BENE_COUNTRY = "bene_country";
	private static final String BANK_ISO_CODE = "bank_iso_code";
	private static final String ACCOUNT_CUR_CODE = "account_cur_code";
	private ParameterKey map;
	private static final String ADDRESS_LINE_3 = "address_line_3";
	private static final Log LOG = LogFactory.getLog(BeneficiaryUploadValidateServiceImpl.class);
	private static final String DUPLICATE_BENEFICIARY = "DUPLICATE_BENEFICIARY";
	private static final String BANK_NAME = "bank_name";
	private static final String BANK_ADDRESS_LINE_1 = "bank_address_line_1";
	private static final String BANK_ADDRESS_LINE_2 = "bank_address_line_2";
	private static final String BANK_DOM = "bank_dom";
	private static final String BRANCH_DOM = "branch_dom";
	private static final String BRANCH_ADDRESS_LINE_2 = "branch_address_line_2";
	private static final String BRANCH_ADDRESS_LINE_1 = "branch_address_line_1";
	private static final String BRANCH_ADDRESS = "branch_address";
	private static final String THRESHOLD_CUR_CODE = "threshold_cur_code";
	private static final String THRESHOLD_AMT = "threshold_amt";
	private static final String INTERMEDIARY_BANK_SWIFT_BIC_CODE = "intermediary_bank_swift_bic_code";
	private static final String INTERMEDIARY_BANK_NAME = "intermediary_bank_name";
	private static final String INTERMEDIARY_BANK_ADDRESS_LINE_1 = "intermediary_bank_address_line_1";
	private static final String INTERMEDIARY_BANK_ADDRESS_LINE_2 = "intermediary_bank_address_line_2";
	private static final String INTERMEDIARY_BANK_DOM = "intermediary_bank_dom";
	private static final String INTERMEDIARY_BANK_COUNTRY = "intermediary_bank_country";
	private static final String IFSC_CODE = "ifsc_code";
	private static final String BANK_CITY = "bank_city";
	private static final String BENEFICIARY_ADDRESS ="mailing_address";
	private static final String BENEFICIARY_COUNTRY = "beneficiary_country";
	private static final String POSTAL_CODE = "postal_code";
	/**
	 * 
	 * This method parse the entries from the uploaded file and validates the fields as required and
	 * prepare StaticAccount objects for valid entries and error details for failed entries
	 */

	public void processStaticAccount(BeneficiaryFileUploadHolder holderFile, Attachment attachment)
			throws GTPException
	{
		LOG.info("START  service method validateandSetUploadedStaticAccnt");

		byte byteArr[] = attachment.getFile_attachment().getValue();
		GTPCompany userCompany = GTPSecurity.getCompany(holderFile.getBeneficiaryUpload().getCompany_id().getValue());
		String companyType = GTPSecurity.getCompany(userCompany.getOwner_id()).getType();
		String filecontent = null;
		try
		{
			filecontent = new String(byteArr, DefaultResourceProvider.DEFAULT_ENCODING);
		}
		catch (UnsupportedEncodingException e2)
		{
			LOG.info("Exception while reading the file", e2);
		}
		CSVReader csvr = null;
		csvr = new CSVReader(new StringReader(filecontent));
		String[] row = null;
		List staticAccntList = null;
		Map<String, Integer> headerColumnIndexMap = new HashMap<String, Integer>();
		List<String> benelist = new ArrayList<String>();
		List<String> beneIdlist = new ArrayList<String>();
		Integer rownum = 0;

		int numNew = 0;
		int numModified = 0;
		int numFailed = 0;
		int numTotal = 0;

		StringBuilder errors = new StringBuilder();

		List<Integer> lineNumberList = new ArrayList();
		try
		{
			staticAccntList = csvr.readAll();
		}
		catch (IOException e1)
		{
			LOG.info("Exception while reading the file", e1);

			Map<String, Map<String, String>> errorlist = new HashMap<String, Map<String, String>>();

			Map<String, String> errorMap = new HashMap<String, String>();

			errorMap.put(
					"ProcessingError",
						Localization.getGTPString(DefaultResourceProvider.LANGUAGE, "PROCESSING_ERROR"));

			errorlist.put("00", errorMap);

			if (!errorlist.isEmpty())
			{
				errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML("", 0, "", errorlist));
				numTotal = staticAccntList == null ? -1 : staticAccntList.size();
				numFailed = staticAccntList == null ? -1 : staticAccntList.size();
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.setlineNumberList(lineNumberList);
				holderFile.getBeneficiaryUpload().getNum_total().setValue(numTotal);
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.getBeneficiaryUpload().getNum_failed().setValue(numFailed);

				if (numFailed == numTotal)
				{
					// All errors - Failure
					holderFile.getBeneficiaryUpload().getStatus().setValue(BusinessCodes.N801_FAIL_1);
				}

				return;
			}

			LOG.info("Invalid file");
		}
		Iterator itr = null;
		int maxRecords = 0;
		if (DefaultResourceProvider.BENEFICIARY_UPLOAD_MAX_LIMIT != null)
		{
			maxRecords = Integer.parseInt(DefaultResourceProvider.BENEFICIARY_UPLOAD_MAX_LIMIT);
		}

		if ((staticAccntList == null) || ((staticAccntList.size() - 1) > maxRecords))
		{
			Map<String, Map<String, String>> maxRecordsList = new HashMap<String, Map<String, String>>();

			Map<String, String> errorMap = new HashMap<String, String>();

			if (staticAccntList == null)
			{

				errorMap.put(
						"Empty",
							Localization.getGTPString(DefaultResourceProvider.LANGUAGE, "BLANK_FILE"));

			}

			if ((staticAccntList.size() - 1) > maxRecords)
			{

				errorMap.put(String.valueOf(staticAccntList.size() - 1), Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"MAX_CONFIGURATION_EXCEDED"));

			}

			maxRecordsList.put("002", errorMap);

			if (!maxRecordsList.isEmpty())
			{
				errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML("", 00, "", maxRecordsList));
				numTotal = staticAccntList == null ? -1 : staticAccntList.size() - 1;
				numFailed = staticAccntList == null ? -1 : staticAccntList.size() - 1;
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.setlineNumberList(lineNumberList);
				holderFile.getBeneficiaryUpload().getNum_total().setValue(numTotal);
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.getBeneficiaryUpload().getNum_failed().setValue(numFailed);

				if (numFailed == numTotal)
				{
					// All errors - Failure
					holderFile.getBeneficiaryUpload().getStatus().setValue(BusinessCodes.N801_FAIL_1);
				}

				return;
			}

			LOG.info("Invalid file");

		}
		else
		{

			if (LOG.isDebugEnabled())
			{
				LOG.debug("Number of records in the file" + (staticAccntList.size() - 1));
			}
			// Store the number of records
			holderFile.getBeneficiaryUpload()
					.getNum_total()
					.setValue(Integer.valueOf(staticAccntList.size() - 1));
			itr = staticAccntList.iterator();

			String[] headerRow = null;
			String[] mandatoryHeaderRow = null;

			// Check whether the map contains the headers retrieved

			Map<String, Set<String>> headerMap = getHeaderMapForAllProducts();
			String ProductType = holderFile.getBeneficiaryUpload().getProduct_type().getStringValue();
			Set headermap1 = headerMap.get(ProductType);
			if (LOG.isDebugEnabled())
			{
				LOG.debug("List of headers size" + headermap1.size());
			}

			Map<String, List<String>> manheaderMap = getMandatoryHeaderMapForAllProducts(companyType);
			List<String> manheaderMap1 = manheaderMap.get(ProductType);
			if (LOG.isDebugEnabled())
			{
				LOG.debug("List of mandatory headers size" + manheaderMap1.size());
			}
			Integer colNum = 1;
			Map<String, Map<String, String>> mandatoryheadermsgList = new HashMap<String, Map<String, String>>();

			// Creating the header row

			Map<String, Map<String, String>> headermsgList = new HashMap<String, Map<String, String>>();
			if (itr.hasNext())
			{
				headerRow = (String[]) itr.next();

				Integer l = 0;
				for (String headerVal : headerRow)
				{
					if (LOG.isDebugEnabled())
					{
						LOG.debug("header" + headerVal);
					}

					if (!headermap1.contains(headerVal.trim()))
					{

						Map<String, String> errorMap = new HashMap<String, String>();

						errorMap.put(headerVal, Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"WRONG_HEADER"));

						headermsgList.put(String.valueOf(colNum++), errorMap);

					}
					headerColumnIndexMap.put(headerVal, l++);
				}
			}

			holderFile.setHeaderColumnIndexMap(headerColumnIndexMap);

			if (!headermsgList.isEmpty())
			{
				errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML("", 0, "", headermsgList));
				numTotal = staticAccntList.size() - 1;
				numFailed = staticAccntList.size() - 1;
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.setlineNumberList(lineNumberList);
				holderFile.getBeneficiaryUpload().getNum_total().setValue(numTotal);
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.getBeneficiaryUpload().getNum_failed().setValue(numFailed);

				if (numFailed == numTotal)
				{
					// All errors - Failure
					holderFile.getBeneficiaryUpload().getStatus().setValue(BusinessCodes.N801_FAIL_1);
				}

				return;
			}
			List arr = new ArrayList(headerColumnIndexMap.keySet());
			if (("MT103").equals(ProductType))
			{
				if (arr.contains("bank_iso_code"))
				{
					manheaderMap1.remove("bank_name");
					manheaderMap1.remove("country");
					manheaderMap1.remove("bank_address_line_1");
				}
				else if (arr.contains("bank_name")
						|| arr.contains("country")
							|| arr.contains("bank_address_line_1"))
				{
					manheaderMap1.remove("bank_iso_code");
				}
			}
			if ((arr.contains("pre_approved"))
					&& ((arr.contains("threshold_cur_code")) || (arr.contains("threshold_amt"))))
			{
				manheaderMap1.add("threshold_cur_code");
				manheaderMap1.add("threshold_amt");
			}
			if (!arr.containsAll(manheaderMap1))
			{
				Map<String, String> errorMap = new HashMap<String, String>();

				errorMap.put("", Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"NO_MANDATORY_FIELDS"));

				mandatoryheadermsgList.put("00", errorMap);
			}

			if (!mandatoryheadermsgList.isEmpty())
			{
				errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML("", 0, "", mandatoryheadermsgList));
				numTotal = staticAccntList.size() - 1;
				numFailed = staticAccntList.size() - 1;
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.setlineNumberList(lineNumberList);
				holderFile.getBeneficiaryUpload().getNum_total().setValue(numTotal);
				holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
				holderFile.getBeneficiaryUpload().getNum_failed().setValue(numFailed);

				if (numFailed == numTotal)
				{
					// All errors - Failure
					holderFile.getBeneficiaryUpload().getStatus().setValue(BusinessCodes.N801_FAIL_1);
				}

				return;

			}
			// For Number of beneficiaries zero
			if (staticAccntList.size() < 2)
			{

				Map<String, Map<String, String>> errorlist = new HashMap<String, Map<String, String>>();

				Map<String, String> errorMap = new HashMap<String, String>();

				errorMap.put(
						"ZeroRecordsfound",
							Localization.getGTPString(DefaultResourceProvider.LANGUAGE, "EMPTY_FILE"));

				errorlist.put("003", errorMap);

				if (!errorlist.isEmpty())
				{
					errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML("", rownum, "", errorlist));
					numTotal = -1;
					numFailed = -1;
					holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
					holderFile.setlineNumberList(lineNumberList);
					holderFile.getBeneficiaryUpload().getNum_total().setValue(numTotal);
					holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
					holderFile.getBeneficiaryUpload().getNum_failed().setValue(numFailed);

					if (numFailed == numTotal)
					{
						// All errors - Failure
						holderFile.getBeneficiaryUpload()
								.getStatus()
								.setValue(BusinessCodes.N801_FAIL_1);
					}

					return;
				}

			}
			// Preparing Map for Header and values
			Map<String, List<String[]>> rowList = new HashMap<String, List<String[]>>();
			while (itr.hasNext())
			{
				row = (String[]) itr.next();
				if (row.length >= 1)
				{
					try{

					rownum++;
					numTotal++;
					
						if (beneIdlist.contains(row[headerColumnIndexMap.get("beneficiary_id")]) || row[headerColumnIndexMap.get("beneficiary_id")].equals(""))
						{
						numFailed++;
						Map<String, Map<String, String>> beneErrorList = new HashMap<String, Map<String, String>>();

					Map<String, String> beneErrorMap = new HashMap<String, String>();
							String msg = "";
							if(row[headerColumnIndexMap.get("beneficiary_id")].equals("")){
								msg = Localization.getGTPString(DefaultResourceProvider.LANGUAGE,"NO_PROPER_RECORD");
							}else{
								msg = Localization.getGTPString(DefaultResourceProvider.LANGUAGE,"DUPLICATE_BENEFICIARY_ID");
							}
					beneErrorMap.put(
							row[headerColumnIndexMap.get("beneficiary_id")],msg);
							beneErrorList.put(
									headerColumnIndexMap.get("beneficiary_id").toString(),
										beneErrorMap);
					errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
									"",
										rownum,
										row[headerColumnIndexMap.get("beneficiary_id")],
										beneErrorList));
							continue;
						}
						
						//START : ADDED TO CHECK BENEDICIARY_ID COLUMN VALUE LENGTH VERIFICATION
						
						if (!row[headerColumnIndexMap.get("beneficiary_id")].equals("") 
								&& row[headerColumnIndexMap.get("beneficiary_id")].length() > 20)
						{
						numFailed++;
						Map<String, Map<String, String>> beneErrorList = new HashMap<String, Map<String, String>>();

						Map<String, String> beneErrorMap = new HashMap<String, String>();
						String msg = Localization.getFormattedString(DefaultResourceProvider.LANGUAGE,"BENE_ID_LENGTH_VALIDATION"
								,new Object[] {row[headerColumnIndexMap.get("beneficiary_id")].length()});	
						beneErrorMap.put(row[headerColumnIndexMap.get("beneficiary_id")],msg);
						beneErrorList.put(headerColumnIndexMap.get("beneficiary_id").toString(),beneErrorMap);
						errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
									"",
										rownum,
										row[headerColumnIndexMap.get("beneficiary_id")],
										beneErrorList));
							continue;
						}
						
						
						//END 
						// removed !DefaultResourceProvider.BENEFICIARY_NAME_DUPLICATE_ALLOWED
						if ((benelist.contains(row[headerColumnIndexMap.get("counterparty_name")])) || row[headerColumnIndexMap.get("counterparty_name")].equals(""))
						{
							numFailed++;
							Map<String, Map<String, String>> beneErrorList = new HashMap<String, Map<String, String>>();

							Map<String, String> beneErrorMap = new HashMap<String, String>();
							String msg = "";
							
							if(row[headerColumnIndexMap.get("counterparty_name")].equals("")){
								msg = Localization.getGTPString(DefaultResourceProvider.LANGUAGE,"NO_PROPER_RECORD");
							}
							else{
								msg = Localization.getGTPString(DefaultResourceProvider.LANGUAGE,DUPLICATE_BENEFICIARY);
							}
							
							beneErrorMap.put(
							row[headerColumnIndexMap.get("counterparty_name")],msg);
							
							beneErrorList.put(
									headerColumnIndexMap.get("counterparty_name").toString(),
										beneErrorMap);
							errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
									"",
										rownum,
										row[headerColumnIndexMap.get("beneficiary_id")],
										beneErrorList));
							continue;
						}

					if(!(BusinessCodes.N047_MT103.equals(ProductType)) && arr.contains("customer_bank") &&( row[headerColumnIndexMap.get("customer_bank")].isEmpty() || row[headerColumnIndexMap.get("customer_bank")].equals(ParameterKey.KEY_WILDCARD)))
						{
							numFailed++;
							Map<String, Map<String, String>> beneErrorList = new HashMap<String, Map<String, String>>();

							Map<String, String> beneErrorMap = new HashMap<String, String>();
							beneErrorMap.put(
									row[headerColumnIndexMap.get("customer_bank")],
										Localization.getGTPString(
												DefaultResourceProvider.LANGUAGE,
													"BANK_MANDATORY"));
							beneErrorList.put(
								headerColumnIndexMap.get("customer_bank").toString(),
									beneErrorMap);
							errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
									"",
										rownum,
										row[headerColumnIndexMap.get("beneficiary_id")],
										beneErrorList));
							continue;

						}
				
						// check for threshold cur code
						String threshCurCode = null;
						if(arr.contains("threshold_cur_code"))
						{
							threshCurCode = row[headerColumnIndexMap.get("threshold_cur_code")];
							try
							{
								if (!threshCurCode.isEmpty() && !CurrencyData.containsIsoCode(threshCurCode))
								{
									Map<String, Map<String, String>> errorMsgList = new HashMap<String, Map<String, String>>();

									Map<String, String> errorMap = new HashMap<String, String>();
								errorMap.put(threshCurCode, Localization.getGTPString(
											DefaultResourceProvider.LANGUAGE,
												"INVALID_THRESHOLD_CUR"));
								errorMsgList.put(headerColumnIndexMap.get("threshold_cur_code").toString(), errorMap);
									errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
									"",
										rownum,
										row[headerColumnIndexMap.get("threshold_cur_code")],
										errorMsgList));							
						}
					}
							catch (UnknownCurrencyException e2)
							{
								LOG.info("Exception while validation threshold cur code", e2);
							}
						}
						String accountCurCode = null;
						if(arr.contains("account_cur_code"))
						{
							accountCurCode = row[headerColumnIndexMap.get("account_cur_code")];
							try
							{
							if (!accountCurCode.isEmpty() && !CurrencyData.containsIsoCode(accountCurCode))
								{
									Map<String, Map<String, String>> errorMsgList = new HashMap<String, Map<String, String>>();

									Map<String, String> errorMap = new HashMap<String, String>();
								errorMap.put(accountCurCode, Localization.getGTPString(
											DefaultResourceProvider.LANGUAGE,
												"INVALID_ACCOUNT_CURRENCY"));
								errorMsgList.put(headerColumnIndexMap.get("account_cur_code").toString(), errorMap);
							errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
											"",
												rownum,
												accountCurCode,
												errorMsgList));
								}
							}
							catch (UnknownCurrencyException e2)
							{
								LOG.info("Exception while validation threshold cur code", e2);
							}
						}
				
								try
						{
						if ((accountCurCode!= null && !CurrencyData.containsIsoCode(accountCurCode)) || (threshCurCode!=null && !CurrencyData.containsIsoCode(threshCurCode)))
							{
								numFailed++;
								itr.remove();
							}
							else
							{
								List<String[]> benList = new ArrayList<String[]>();
								benList.add(row);
								if(rowList.containsKey(row[headerColumnIndexMap.get("counterparty_name")].toString())){
									List<String[]> bene = rowList.get(row[headerColumnIndexMap.get("counterparty_name")].toString());
									bene.add(row);
									rowList.put(row[headerColumnIndexMap.get("counterparty_name")].toString(), bene);
								}else{
									rowList.put(row[headerColumnIndexMap.get("counterparty_name")].toString(), benList);	
								}
								beneIdlist.add(row[headerColumnIndexMap.get("beneficiary_id")]);
								benelist.add(row[headerColumnIndexMap.get("counterparty_name")]);
							}
						}
						catch (UnknownCurrencyException e)
						{
				LOG.info("Exception while validation threshold or account cur code", e);
						}
				
					}catch (Exception ex){
					numFailed++;
Map<String, Map<String, String>> errorlist = new HashMap<String, Map<String, String>>();
						Map<String, String> errorMap = new HashMap<String, String>();

					errorMap.put(
								"NoProperRecordFound",
									Localization.getGTPString(DefaultResourceProvider.LANGUAGE, "NO_PROPER_RECORD"));
errorlist.put("003", errorMap);
	if (!errorlist.isEmpty())
						{
							errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML("", rownum, "", errorlist));
							holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
							holderFile.setlineNumberList(lineNumberList);
							holderFile.getBeneficiaryUpload().getNum_total().setValue(numTotal);
							holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
							holderFile.getBeneficiaryUpload().getNum_failed().setValue(numFailed);
						}
					LOG.info("The uploaded file doesn't have the required data", ex);
					}
				}
			}
			List<String[]> newRowList = new ArrayList(rowList.values());
			newRowList.toArray();

			ListIterator itr1 = newRowList.listIterator();
			int i = 0;
			ArrayList<String[]> rowRecord = new ArrayList<String[]>();
			while (itr1.hasNext())
			{
				rowRecord = (ArrayList<String[]>) itr1.next();
				ListIterator<String[]> recordsIte = rowRecord.listIterator();
				while(recordsIte.hasNext()){
				row = (String[]) recordsIte.next();
				i++;
				Map<String, Map<String, String>> errormsgList = new HashMap<String, Map<String, String>>();

				Map<String, String> errorMap = new HashMap<String, String>();
				try
				{
					String xml = null;
					xml = getXMLforStaticAccount(headerColumnIndexMap, row);

					StaticAccount staticAccount = new StaticAccount(xml,
							DefaultResourceProvider.LANGUAGE);
					staticAccount.getProduct_type().setValue(
							holderFile.getBeneficiaryUpload().getProduct_type().getStringValue());
					staticAccount.getCompany_id().setValue(
							holderFile.getBeneficiaryUpload().getCompany_id().getValue());

					holderFile.add(staticAccount);
				}
				catch (GTPException e)
				{
					lineNumberList.add(i);
					String acct_num = "";
					String finalmsg = "";
					String errormsg = e.getMessage();
					String startmsg = "com.misys.portal.common.tracer.InvalidDataException:";
					int startindex = errormsg.indexOf("com.misys.portal.common.tracer.InvalidDataException:")
							+ startmsg.length()
								+ 1;
					String vallen = "value:";
					String val = "";

					if (errormsg.indexOf("Currency field") > -1)
					{
						String currerrormsg = errormsg.substring(startindex);
						int curStartindex = currerrormsg.indexOf("com.misys.portal.common.tracer.InvalidDataException:");
						finalmsg = errormsg.substring(startindex, curStartindex + startindex);

						int valStartindex = finalmsg.indexOf("value:") + vallen.length();
						int valEndindex = finalmsg.indexOf(" is not allowed");
						val = finalmsg.substring(valStartindex, valEndindex);
					}
					else if (errormsg.indexOf("NumberFormatException") > -1)
					{
						finalmsg = "Amount must contain only numbers";
						String message = "<threshold_amt>";
						int firstindex = errormsg.indexOf("<threshold_amt>") + message.length();
						int lastindex = errormsg.indexOf("</threshold_amt>");
						val = errormsg.substring(firstindex, lastindex);
					}
					else if (errormsg.indexOf("com.misys.portal.common.tracer.InvalidDataException:") > -1)
					{

						if (errormsg.indexOf("is too long for") > -1)
						{
							String obj = "object:";
							int endindex = errormsg.indexOf("object:") + obj.length();
							finalmsg = errormsg.substring(startindex, endindex);
							int valStartindex = finalmsg.indexOf("value:") + vallen.length() + 1;
							int valEndindex = finalmsg.indexOf("is too long");
							val = finalmsg.substring(valStartindex, valEndindex);

						}
						else if (errormsg.indexOf("Code field") > -1)
						{
							int endindex = errormsg.indexOf(", object:");
							finalmsg = errormsg.substring(startindex, endindex);
							int valStartindex = finalmsg.indexOf("value:") + vallen.length() + 1;
							int valEndindex = finalmsg.indexOf("for code");
							val = finalmsg.substring(valStartindex, valEndindex);
						}
						else if (errormsg.indexOf("Country field") > -1)
						{
							int endindex = errormsg.indexOf(", object:");
							finalmsg = errormsg.substring(startindex, endindex);
							int valStartindex = finalmsg.indexOf("value:") + vallen.length() + 1;
							int valEndindex = finalmsg.indexOf("is not allowed for");
							val = finalmsg.substring(valStartindex, valEndindex);
						}
					}
					else
					{
						finalmsg = Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"FILE_FORMAT_ERROR");

					}

					errorMap.put(val, finalmsg);
					errormsgList.put(
							headerColumnIndexMap.get("bene_details_country").toString(),
								errorMap);

					if (!errormsgList.isEmpty())
					{

						errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
								"",
									i,
									row[headerColumnIndexMap.get("beneficiary_id")],
									errormsgList));
					}
					LOG.info("Invalid file");

					numFailed++;

					LOG.error("Error in transforming xml");
				}
				catch (Exception e)
				{
					String finalmsg = Localization.getGTPString(
							DefaultResourceProvider.LANGUAGE,
								"INVALID_NO_COLUMNS");

					errorMap.put("invaliddata", finalmsg);

					errormsgList.put("00" + colNum++, errorMap);

					numFailed++;

					if (!errormsgList.isEmpty())
					{

						errors.append(CIBBeneficiaryUploadUtils.prepareErrorXML(
								"",
									i,
									row[headerColumnIndexMap.get("beneficiary_id")],
									errormsgList));
					}
				}
			  }
			}
			holderFile.setlineNumberList(lineNumberList);
			holderFile.getBeneficiaryUpload().getNum_total().setValue(numTotal);
			holderFile.getBeneficiaryUpload().getError_details().setValue(errors.toString());
			holderFile.getBeneficiaryUpload().getNum_failed().setValue(numFailed);

			if (numFailed == numTotal)
			{
				// All errors - Failure
				holderFile.getBeneficiaryUpload().getStatus().setValue(BusinessCodes.N801_FAIL_1);
			}
			else if (numFailed == 0)
			{
				// No errors - Success
				LOG.info("Beneficiary Upload success");
				holderFile.getBeneficiaryUpload().getStatus().setValue(BusinessCodes.N801_SUCCESSFUL);
			}
		}
		LOG.info("END of the service method validateandSetUploadedStaticAccnt");
	}

	protected Map<String, List<String>> getMandatoryHeaderMapForAllProducts(String companyType)
	{

		Map<String, List<String>> manHeaderMap = new HashMap<String, List<String>>();
		manHeaderMap.put(BusinessCodes.N117_TPT, getTPTMandatoryHeaderList(companyType));
		manHeaderMap.put(BusinessCodes.N117_DOM, getDOMMandatoryHeaderList(companyType));
		manHeaderMap.put(BusinessCodes.N117_MT103, getMT103MandatoryHeaderList(companyType));
		manHeaderMap.put(BusinessCodes.N117_DD, getDDMandatoryHeaderList(companyType));
		manHeaderMap.put(BusinessCodes.N117_MEPS, getMEPSMandatoryHeaderList(companyType));
		manHeaderMap.put(BusinessCodes.N117_RTGS, getRTGSMandatoryHeaderList(companyType));
		return manHeaderMap;
	}
	protected List<String> getRTGSMandatoryHeaderList(String companyType)
	{
		List<String> rtgsmset = new ArrayList<String>();
		if (companyType != null && BusinessCodes.N010_BANK_GROUP.equals(companyType))
		{
			rtgsmset.add("customer_bank");
		}
		rtgsmset.add(COUNTERPARTY_NAME);
		rtgsmset.add(BENEFICIARY_ID);
		rtgsmset.add(ADDRESS_LINE_1);
		rtgsmset.add(ADDRESS_LINE_2);
		rtgsmset.add(DOM);
		rtgsmset.add(ACCOUNT_NO);
		rtgsmset.add(BENE_COUNTRY);
		rtgsmset.add(BANK_ISO_CODE);
		rtgsmset.add(ACCOUNT_CUR_CODE);
		
		return rtgsmset;
	}
	protected List<String> getMEPSMandatoryHeaderList(String companyType)
	{
		List<String> mepsmset = new ArrayList<String>();
		if (companyType != null && BusinessCodes.N010_BANK_GROUP.equals(companyType))
		{
			mepsmset.add("customer_bank");
		}
		mepsmset.add(COUNTERPARTY_NAME);
		mepsmset.add(BENEFICIARY_ID);
		mepsmset.add(ADDRESS_LINE_1);
		mepsmset.add(ADDRESS_LINE_2);
		mepsmset.add(DOM);
		mepsmset.add(ACCOUNT_NO);
		mepsmset.add(BENE_COUNTRY);
		mepsmset.add(BANK_ISO_CODE);
		return mepsmset;
	}

	protected List<String> getDDMandatoryHeaderList(String companyType)
	{
		List<String> ddmset = new ArrayList<String>();
		if(companyType!=null && BusinessCodes.N010_BANK_GROUP.equals(companyType))
		{
			ddmset.add("customer_bank");
		}
		ddmset.add("counterparty_name");
		ddmset.add("address_line_1");
		ddmset.add("beneficiary_id");
		
		return ddmset;
	}

	protected List<String> getMT103MandatoryHeaderList(String companyType)
	{
		List<String> mt103mset = new ArrayList<String>();
		mt103mset.add("counterparty_name");
		mt103mset.add("beneficiary_id");
		mt103mset.add("address_line_1");
		mt103mset.add("account_no");
		mt103mset.add("account_cur_code");
		mt103mset.add("bank_iso_code");
		mt103mset.add("bank_name");
		mt103mset.add("bank_address_line_1");
		mt103mset.add("country");
		mt103mset.add("clearing_system");
		mt103mset.add("description");
		return mt103mset;

	}

	protected List<String> getDOMMandatoryHeaderList(String companyType)
	{

		List<String> dommset = new ArrayList<String>();
		if(companyType!=null && BusinessCodes.N010_BANK_GROUP.equals(companyType))
		{
			dommset.add("customer_bank");
		}
		dommset.add("counterparty_name");
		dommset.add("beneficiary_id");
		dommset.add("brch_code");
		dommset.add("bank_code");
		dommset.add("description");
		//dommset.add("clearing_system");
		dommset.add("bank_code");
		dommset.add("brch_code");
		
		return dommset;
	}

	protected List<String> getTPTMandatoryHeaderList(String companyType)
	{
		List<String> tptmset = new ArrayList<String>();
		if(companyType!=null && BusinessCodes.N010_BANK_GROUP.equals(companyType))
		{
			tptmset.add("customer_bank");
		}
		
		tptmset.add("beneficiary_id");
		tptmset.add("account_no");
		tptmset.add("account_cur_code");
		tptmset.add("description");
		return tptmset;
	}

	public boolean validateStaticAccount(BeneficiaryFileUploadHolder holderFile,StaticAccount staticaccount,
			Map<String, Map<String, String>> errorMsgList, Map<String, Integer> headerColumnIndexMap)
			throws GTPException
	{
		boolean isValid = true;
		String subProductCode = staticaccount.getProduct_type().getStringValue();
		String preApprovedBeneficiary = BusinessCodes.N034_YES;
		if (DefaultResourceProvider.NON_PAB_ALLOWED)
		{
			if ((staticaccount.getPre_approved() == null)
					|| ((staticaccount.getPre_approved() != null) && StringUtils.isEmpty(staticaccount.getPre_approved()
							.getStringValue())))
			{
				preApprovedBeneficiary = BusinessCodes.N034_NO;
			}
			else
			{
				preApprovedBeneficiary = "Y".equals(staticaccount.getPre_approved().getStringValue()) ? BusinessCodes.N034_YES
						: BusinessCodes.N034_NO;
			}
		}

		staticaccount.getPre_approved().setValue(preApprovedBeneficiary);

		if ("Y".equals(preApprovedBeneficiary))
		{
			String thresholdAmount = staticaccount.getThreshold_amt() == null ? ""
					: staticaccount.getThreshold_amt().getStringValue();
			if (StringUtils.isNotEmpty(thresholdAmount))
			{
				BigDecimal thresholdAmountBigDecimal = new BigDecimal(thresholdAmount);
				staticaccount.getThreshold_amt().setValue(thresholdAmountBigDecimal);
			}
		}
		else
		{

			if (staticaccount.getThreshold_amt() != null)
			{
				staticaccount.getThreshold_amt().setValue("", DefaultResourceProvider.LANGUAGE);
			}
			if (staticaccount.getThreshold_cur_code() != null)
			{
				staticaccount.getThreshold_cur_code().setValue("", DefaultResourceProvider.LANGUAGE);
			}
		}
		// End : Pre-approved Beneficiary validation
		// START -Entity validation
		if (((staticaccount.getEntity() == null) || ((staticaccount.getEntity() != null) && StringUtils.isEmpty(staticaccount.getEntity()
				.getStringValue()))))
		{
			staticaccount.getEntity().setValue(ParameterKey.KEY_WILDCARD);
		}
		else
		{

			boolean isValidEntity = false;
			Entity companyEntity = Entity.retrieveFromAbbvName(staticaccount.getEntity()
					.getStringValue(), staticaccount.getCompany_id().getStringValue());
			if (companyEntity.exist())
			{
				isValidEntity = true;
			}
			if (!isValidEntity)
			{
				isValid = false;

				String entity = staticaccount.getEntity() == null ? "Empty" : staticaccount.getEntity()
						.getStringValue();
				Map<String, String> errorMap = new HashMap<String, String>();
				errorMap.put(
						entity,
							Localization.getGTPString(DefaultResourceProvider.LANGUAGE, "INVALID_ENTITY"));
				errorMsgList.put(headerColumnIndexMap.get("entity").toString(), errorMap);
			}

		}
		if (LOG.isDebugEnabled())
		{
			LOG.debug("Enity is valid" + isValid);

		}
		// END-Entity Validation

		// Bank validation
		GTPCompany userCompany = GTPSecurity.getCompany(holderFile.getBeneficiaryUpload().getCompany_id().getValue());
		String companyType = GTPSecurity.getCompany(userCompany.getOwner_id()).getType();
		if (((staticaccount.getCustomer_bank() == null) || ((staticaccount.getCustomer_bank() != null) && StringUtils.isEmpty(staticaccount.getCustomer_bank()
				.getStringValue()))))
		{
			staticaccount.getCustomer_bank().setValue(ParameterKey.KEY_WILDCARD);
		}
		else if((subProductCode!= BusinessCodes.N047_MT103) && companyType!=null && BusinessCodes.N010_BANK_GROUP.equals(companyType) && !(staticaccount.getCustomer_bank().getValue().equals(ParameterKey.KEY_WILDCARD)))
		{
			boolean isLinkedBank = false;
			isLinkedBank = checkForLinkedEntityAndBank(userCompany, staticaccount);

			if (!isLinkedBank)
			{
				isValid = false;
				Map<String, String> errorMap = new HashMap<String, String>();
				errorMap.put(
						staticaccount.getCustomer_bank().getValue(),
							Localization.getGTPString(DefaultResourceProvider.LANGUAGE, "INVALID_LINKED_ENTITY_OR_BANK"));
				errorMsgList.put(headerColumnIndexMap.get("customer_bank").toString(), errorMap);
			}
		}

		// START - Threshold Amount
		if (staticaccount.getThreshold_amt() != null
				&& StringUtils.isNotEmpty(staticaccount.getThreshold_amt().getStringValue()))
		{

			try
			{
				BigDecimal thresholdAmount = new BigDecimal(staticaccount.getThreshold_amt()
						.getStringValue());
				if (!staticaccount.getThreshold_amt()
						.getStringValue()
						.matches("^\\d{1,15}+(\\.\\d{0,3})?$"))
				{
					Map<String, String> errorMap = new HashMap<String, String>();
					errorMap.put(
							staticaccount.getThreshold_amt().getStringValue(),
								Localization.getGTPString(
										DefaultResourceProvider.LANGUAGE,
											"INVALID_THRESHOLD_AMOUNT"));
					errorMsgList.put(headerColumnIndexMap.get("threshold_amt").toString(), errorMap);
					isValid = false;
				}
			}
			catch (NumberFormatException e)
			{
				// Not a valid Number
				Map<String, String> errorMap = new HashMap<String, String>();
				errorMap.put(staticaccount.getThreshold_amt().getStringValue(), "Not a number");
				errorMsgList.put(headerColumnIndexMap.get("threshold_amt").toString(), errorMap);
			}

		}

		// END - Threshold Amount
		int i = 1;
		// Start : Is beneficiary already exists
		String beneficiaryId = staticaccount.getBeneficiary_id() == null ? ""
				: staticaccount.getBeneficiary_id().getStringValue();
		if (StringUtils.isEmpty(beneficiaryId))
		{
			isValid = false;
			Map<String, String> errorMap = new HashMap<String, String>();
			errorMap.put("Empty", Localization.getGTPString(
					DefaultResourceProvider.LANGUAGE,
						"INVALID_BENEFICIARY_NAME"));

			errorMsgList.put(headerColumnIndexMap.get("beneficiary_id").toString(), errorMap);

			if (LOG.isDebugEnabled())
			{
				LOG.debug("beneficiaryId is empty" + isValid);

			}
		}
		else
		{
			if (!CIBBeneficiaryUploadUtils.isBeneficiaryIdExists(staticaccount))
			{
				staticaccount.populateId();
			}

		}
		// End of standard validations

		// Start - Mdandatory validations
		// START - account number validation

		// Beneficiary name validation
		String counterPartyName = staticaccount.getCounterparty_name() == null ? ""
				: staticaccount.getCounterparty_name().getStringValue();
		if (!DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS.contains(staticaccount.getProduct_type()
				.getStringValue())
				&& !counterPartyName.matches(DefaultResourceProvider.BENEFICIARY_VALIDATION_REGEX))
		{
			Map<String, String> errorMap = new HashMap<String, String>();
			if (counterPartyName.isEmpty())
			{
				errorMap.put("Empty", Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_COUNTERPARTY_NAME"));
			}
			else
			{
				errorMap.put(counterPartyName, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_COUNTERPARTY_NAME"));
			}

			errorMsgList.put(headerColumnIndexMap.get("counterparty_name").toString(), errorMap);

			isValid = false;

			if (LOG.isDebugEnabled())
			{
				LOG.debug("counterparty  is empty" + isValid);

			}
		}

		String beneficiary_Id = staticaccount.getBeneficiary_id() == null ? ""
				: staticaccount.getBeneficiary_id().getStringValue();

		if (!DefaultResourceProvider.BENEFICIARY_VALIDATION_EXCLUDED_PRODUCTS.contains(staticaccount.getProduct_type()
				.getStringValue()))
		{
			Map<String, String> errorMap = new HashMap<String, String>();
			if (!beneficiary_Id.isEmpty() && !beneficiary_Id.matches(DefaultResourceProvider.BENEFICIARY_VALIDATION_REGEX))
			{
				errorMap.put(beneficiary_Id, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_BENEFICIARY_NAME"));
				errorMsgList.put(headerColumnIndexMap.get("beneficiary_id").toString(), errorMap);
				isValid = false;
			}
			if (LOG.isDebugEnabled())
			{
				LOG.debug("counterparty  is empty" + isValid);

			}
		}

		// Address Line 1 Validation (Jira ID MPS-31230)

		String addressLine1 = staticaccount.getAddress_line_1() == null ? ""
				: staticaccount.getAddress_line_1().getStringValue();
		CodeField prodTypeCode = staticaccount.getProduct_type();
		if (("DD").equals(prodTypeCode.toString()) && StringUtils.isEmpty(addressLine1))
		{
			Map<String, String> errormap = new HashMap<String, String>();

			errormap.put("Empty", Localization.getGTPString(
					DefaultResourceProvider.LANGUAGE,
						"INVALID_BENEFICIARY_ADDRESS"));

			errorMsgList.put(headerColumnIndexMap.get("address_line_1").toString(), errormap);

			isValid = false;
			if (LOG.isDebugEnabled())
			{
				LOG.debug("Address Line 1 is Empty" + isValid);

			}
		}

		// Product Type shouldn't be null
		String productType = staticaccount.getProduct_type() == null ? ""
				: staticaccount.getProduct_type().getStringValue();
		if (StringUtils.isEmpty(productType))
		{
			Map<String, String> errormap = new HashMap<String, String>();

			errormap.put("Empty", Localization.getGTPString(
					DefaultResourceProvider.LANGUAGE,
						"Invalid_Product_Type"));

			errorMsgList.put(headerColumnIndexMap.get("Product_type").toString(), errormap);
			isValid = false;
			if (LOG.isDebugEnabled())
			{
				LOG.debug("Product type  is empty" + isValid);

			}
		}

		// Account is not applicable only for PIDD/PICO so for other types account value shouldn't be
		// empty
		AccountField accountField = staticaccount.getAccount_no();
		String acctnum = staticaccount.getAccount_no() == null ? "" : staticaccount.getAccount_no()
				.getStringValue();
		if (StringUtils.isNotEmpty(productType)
				&& (!("DD").equals(productType) && ((accountField == null) || ((accountField != null) && StringUtils.isEmpty(accountField.getStringValue())))))
		{

			isValid = false;

			Map<String, String> errormap = new HashMap<String, String>();

			errormap.put("Empty", Localization.getGTPString(
					DefaultResourceProvider.LANGUAGE,
						"INVALID_ACCOUNT_NUMBER"));

			errorMsgList.put(headerColumnIndexMap.get("account_no").toString(), errormap);

			if (LOG.isDebugEnabled())
			{
				LOG.debug("account number  is empty" + isValid);

			}

		}
		// Currency is not applicable only for PIDD/PICO so for other types account value shouldn't be
		// empty
		CurrencyField currencyField = staticaccount.getCur_code();
		String acctcurr = (staticaccount.getCur_code() == null || StringUtils.isEmpty(staticaccount.getCur_code()
				.toString())) ? "Empty" : staticaccount.getCur_code().getStringValue();
			if (StringUtils.isNotEmpty(productType)
				&& (!("DD").equals(productType) && ((currencyField == null) || ((currencyField != null) && StringUtils.isEmpty(currencyField.getStringValue())))))
			{

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put(acctcurr, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_ACCOUNT_CURRENCY"));

				errorMsgList.put(headerColumnIndexMap.get("account_cur_code").toString(), errormap);

				isValid = false;
				if (LOG.isDebugEnabled())
				{
					LOG.debug("currency  is empty" + isValid);

				}
			}
			else
			{
			if ((!("DD").equals(productType)) && (!CIBBeneficiaryUploadUtils.ValidateCurrencyCode(staticaccount.getCur_code()
								.getStringValue())))
				{
					isValid = false;
					Map<String, String> errormap = new HashMap<String, String>();

					errormap.put(acctcurr, MessageFormat.format(Localization.getGTPString(
							DefaultResourceProvider.LANGUAGE,
								"BULK_BENF_UPLOAD_MANDATORY_FIELD"), new String[]
					{ Localization.getGTPString("en", "XSL_INVALID_CURRENCY") }));

					errorMsgList.put(headerColumnIndexMap.get("account_cur_code").toString(), errormap);
					if (LOG.isDebugEnabled())
					{
						LOG.debug("Not a valid  currency" + isValid);

					}
				}
			}
		String emailId1 = staticaccount.getEmail_1() == null ? "" : staticaccount.getEmail_1()
				.getStringValue();

		String emailId2 = staticaccount.getEmail_2() == null ? "" : staticaccount.getEmail_2()
				.getStringValue();

		String emailId = "";
		// START Email_Id Validation
		if ((StringUtils.isNotEmpty(emailId1)))
		{

			emailId = emailId1;
			if (!Utils.ValidateEmailId(emailId))
			{

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put(emailId1, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INAVLID_EMAIL_FORMAT"));

				errorMsgList.put(headerColumnIndexMap.get("email_1").toString(), errormap);

				isValid = false;
				if (LOG.isDebugEnabled())
				{
					LOG.debug("Not a valid  email" + isValid);

				}
			}

		}
		if (StringUtils.isNotEmpty(emailId2))
		{
			emailId = emailId2;
			if (!Utils.ValidateEmailId(emailId))
			{

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put(emailId2, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INAVLID_EMAIL_FORMAT"));

				errorMsgList.put(headerColumnIndexMap.get("email_2").toString(), errormap);
				isValid = false;
				if (LOG.isDebugEnabled())
				{
					LOG.debug("Not a valid  email" + isValid);

				}
			}
		}
		// FAX Validation
		String faxNumber = staticaccount.getFax() == null ? "" : staticaccount.getFax().getStringValue();
		if (StringUtils.isNotEmpty(faxNumber))
		{
			String FAX_REGEX = "(^\\+?\\-?[0-9 \\-]*$)";
			if (!faxNumber.matches(FAX_REGEX))
			{

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put(faxNumber, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_FAX_FORMAT"));

				errorMsgList.put(headerColumnIndexMap.get("fax").toString(), errormap);

				isValid = false;
				if (LOG.isDebugEnabled())
				{
					LOG.debug("Not a valid  fax" + isValid);

				}
			}
		}

		// FAX Validation
		String phoneNumber = staticaccount.getPhone() == null ? "" : staticaccount.getPhone()
				.getStringValue();
		if (StringUtils.isNotEmpty(phoneNumber))
		{
			String PHONE_REGEX = "(^\\+?\\-?[0-9 \\-]*$)";
			if (!phoneNumber.matches(PHONE_REGEX))
			{

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put(phoneNumber, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_PHONE_FORMAT"));

				errorMsgList.put(headerColumnIndexMap.get("phone").toString(), errormap);

				isValid = false;
				if (LOG.isDebugEnabled())
				{
					LOG.debug("Not a valid  phone number" + isValid);

				}
			}
		}
		// Bank and Branch Code validation in case of Domestic Transfer
		if (productType.equals(BusinessCodes.N047_DOMESTIC_TRANSFER))
		{
			String branchCode = staticaccount.getBrch_code() == null ? "" : staticaccount.getBrch_code()
					.getStringValue();
			String bankCode = staticaccount.getBank_code() == null ? "" : staticaccount.getBank_code()
					.getStringValue();
			if (StringUtils.isEmpty(branchCode) || StringUtils.isEmpty(bankCode))
			{
				isValid = false;

				if (StringUtils.isEmpty(branchCode))
				{
					Map<String, String> errormap = new HashMap<String, String>();

					errormap.put("Empty", Localization.getGTPString(
							DefaultResourceProvider.LANGUAGE,
								"INVALID_BRANCH_CODE"));

					errorMsgList.put(headerColumnIndexMap.get("brch_code").toString(), errormap);

				}
				else
				{
					Map<String, String> errormap = new HashMap<String, String>();

					errormap.put("Empty", Localization.getGTPString(
							DefaultResourceProvider.LANGUAGE,
								"INVALID_BANK_CODE"));

					errorMsgList.put(headerColumnIndexMap.get("bank_code").toString(), errormap);

				}

				if (LOG.isDebugEnabled())
				{
					LOG.debug("branch code or bank code is empty" + isValid);

				}

			}
			else
			{

				if (!CIBBeneficiaryUploadUtils.ValidateBankandBranchCode(staticaccount))
				{
					isValid = false;
					Map<String, String> errormap = new HashMap<String, String>();

					errormap.put(branchCode + '-' + bankCode, Localization.getGTPString(
							DefaultResourceProvider.LANGUAGE,
								"INVALID_BANK_BRANCH_CODE"));

					errorMsgList.put(headerColumnIndexMap.get("bank_code").toString(), errormap);
					if (LOG.isDebugEnabled())
					{
						LOG.debug("Not a valid  bank and branch code" + isValid);

					}
				}
			}
		}

		// intermediary Bic Code Validation in case of MT 103
		if (productType.equals(BusinessCodes.N047_MT103))
		{
			ObjectData objdata = staticaccount.getObjectData();
			/*String beneAddress = objdata.getField("intermediary_bank_address_line_1") == null ? ""
					: objdata.getField("intermediary_bank_address_line_1").getStringValue();
			if (StringUtils.isEmpty(beneAddress))
			{
				isValid = false;

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put("Empty", Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_BENEFICIARY_ADDRESS"));

				errorMsgList.put(headerColumnIndexMap.get("intermediary_bank_address_line_1").toString(), errormap);

			}*/

			String bicCode = objdata.getField("intermediary_bank_swift_bic_code") == null ? ""
					: objdata.getField("intermediary_bank_swift_bic_code").getStringValue();

			/*if (StringUtils.isEmpty(bicCode))
			{

				String bankName = objdata.getField("intermediary_bank_name") == null ? ""
						: objdata.getField("intermediary_bank_name").getStringValue();
				String bankAddress = objdata.getField("intermediary_bank_address_line_1") == null ? ""
						: objdata.getField("intermediary_bank_address_line_1").getStringValue();
				String country = objdata.getField("intermediary_bank_country") == null ? "" 
						: objdata.getField("intermediary_bank_country").getStringValue();
				
				// If bic code is empty make sure bankName and address and country are specified
				if (StringUtils.isEmpty(bankName)
						|| StringUtils.isEmpty(bankAddress)
							|| StringUtils.isEmpty(country))
				{
					isValid = false;

					if (StringUtils.isEmpty(bankName))
					{
						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("Empty", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_BANK_NAME"));

						errorMsgList.put(headerColumnIndexMap.get("intermediary_bank_name").toString(), errormap);

					}
					if (StringUtils.isEmpty(bankAddress))
					{
						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("Empty", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_BANK_ADDRESS"));

						errorMsgList.put(
								headerColumnIndexMap.get("intermediary_bank_address_line_1").toString(),
									errormap);

					}

					if (StringUtils.isEmpty(country))
					{
						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("Empty", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_COUNTRY"));
						errorMsgList.put(headerColumnIndexMap.get("intermediary_bank_country").toString(), errormap);

					}

					if (LOG.isDebugEnabled())
					{
						LOG.debug("Not a valid  bank name |bank address |country" + isValid);

					}
				}
				else
				{
					if (!CIBBeneficiaryUploadUtils.ValidateIntermediateCountryCode(staticaccount))
					{

						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("invaliddata", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_COUNTRY_CODE"));

						errorMsgList.put(headerColumnIndexMap.get("intermediary_bank_country").toString(), errormap);

						isValid = false;

						if (LOG.isDebugEnabled())
						{
							LOG.debug("Not a valid  country code" + isValid);

						}
					}

				}
			}
			else if ((StringUtils.isNotEmpty(bicCode)) && (!CIBBeneficiaryUploadUtils.ValidateSwiftCode(staticaccount)))*/
			if ((StringUtils.isNotEmpty(bicCode)) && (!CIBBeneficiaryUploadUtils.ValidateIntermediateBankSwiftCode(staticaccount)))
			{

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put("invaliddata", Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_BIC_CODE"));

				errorMsgList.put(headerColumnIndexMap.get("bank_iso_code").toString(), errormap);
				isValid = false;

				if (LOG.isDebugEnabled())
				{
					LOG.debug("Not a valid  bic code" + isValid);

				}
			}

		}

		// Bic Code Validation in case of MT 103
		if (productType.equals(BusinessCodes.N047_MT103))
		{

			String beneAddress = staticaccount.getAddress_line_1() == null ? ""
					: staticaccount.getAddress_line_1().getStringValue();
			if (StringUtils.isEmpty(beneAddress))
			{
				isValid = false;

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put("Empty", Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_BENEFICIARY_ADDRESS"));

				errorMsgList.put(headerColumnIndexMap.get("address_line_1").toString(), errormap);

			}

			String bicCode = staticaccount.getBank_iso_code() == null ? ""
					: staticaccount.getBank_iso_code().getStringValue();

			if (StringUtils.isEmpty(bicCode))
			{

				String bankName = staticaccount.getBank_name() == null ? ""
						: staticaccount.getBank_name().getStringValue();
				String bankAddress = staticaccount.getBank_address_line_1() == null ? ""
						: staticaccount.getBank_address_line_1().getStringValue();
				String country = staticaccount.getCountry() == null ? "" : staticaccount.getCountry()
						.getStringValue();
				// If bic code is empty make sure bankName and address and country are specified
				if (StringUtils.isEmpty(bankName)
						|| StringUtils.isEmpty(bankAddress)
							|| StringUtils.isEmpty(country))
				{
					isValid = false;

					if (StringUtils.isEmpty(bankName))
					{
						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("Empty", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_BANK_NAME"));

						errorMsgList.put(headerColumnIndexMap.get("bank_name").toString(), errormap);

					}
					if (StringUtils.isEmpty(bankAddress))
					{
						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("Empty", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_BANK_ADDRESS"));

						errorMsgList.put(
								headerColumnIndexMap.get("bank_address_line_1").toString(),
									errormap);

					}
					if (StringUtils.isEmpty(country))
					{
						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("Empty", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_COUNTRY"));
						errorMsgList.put(headerColumnIndexMap.get("country").toString(), errormap);

					}

					if (LOG.isDebugEnabled())
					{
						LOG.debug("Not a valid  bank name |bank address |country" + isValid);

					}

				}
				else
				{
					if (!CIBBeneficiaryUploadUtils.ValidateCountryCode(staticaccount))
					{

						Map<String, String> errormap = new HashMap<String, String>();

						errormap.put("invaliddata", Localization.getGTPString(
								DefaultResourceProvider.LANGUAGE,
									"INVALID_COUNTRY_CODE"));

						errorMsgList.put(headerColumnIndexMap.get("country").toString(), errormap);

						isValid = false;

						if (LOG.isDebugEnabled())
						{
							LOG.debug("Not a valid  country code" + isValid);

						}
					}

				}
			}
			else if ((StringUtils.isNotEmpty(bicCode)) && (!CIBBeneficiaryUploadUtils.ValidateSwiftCode(staticaccount)))
			{

				Map<String, String> errormap = new HashMap<String, String>();

				errormap.put("invaliddata", Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_BIC_CODE"));

				errorMsgList.put(headerColumnIndexMap.get("bank_iso_code").toString(), errormap);
				isValid = false;

				if (LOG.isDebugEnabled())
				{
					LOG.debug("Not a valid  bic code" + isValid);

				}
			}

		}
		// IBAN Validations
		String allowedIBANproducts = DefaultResourceProvider.BENEFICIARY_IBAN_VALIDATION_INCLUDED_PRODUCTS;
		boolean isIBANIncludedProduct = false;
		if (!StringUtils.isEmpty(allowedIBANproducts))
		{
			isIBANIncludedProduct = allowedIBANproducts.contains(productType);
		}
		if (isIBANIncludedProduct)
		{
			String account = staticaccount.getAccount_no() == null ? "" : staticaccount.getAccount_no()
					.toString();
			String country = staticaccount.getCountry() == null ? "" : staticaccount.getCountry()
					.getStringValue();
			String currency = staticaccount.getCur_code() == null ? "" : staticaccount.getCur_code()
					.getStringValue();
			String branchCode = DefaultResourceProvider.BRANCH_CODE;
			Map<String, String> errormap = new HashMap<String, String>();

			if (!Utils.isIBAN(account, branchCode, country, currency))
			{
				errormap.put(account, Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"INVALID_IBAN_ACCOUNT_NUMBER"));

				errorMsgList.put(headerColumnIndexMap.get("account_no").toString(), errormap);
				isValid = false;
			}
		}
		// check for permission

		if (BusinessCodes.N117_DD.equals(subProductCode))
		{
			boolean havePermission = false;
			try
			{
				havePermission = checkProductPermission(isValid, staticaccount,  BusinessCodes.N047_PIDD, holderFile) || checkProductPermission(isValid, staticaccount,  BusinessCodes.N047_PICO, holderFile);
				if (!havePermission)
				{
					isValid = false;
					Map<String, String> errorMap = new HashMap<String, String>();
					errorMap.put(
							staticaccount.getCustomer_bank().getValue(),
								Localization.getGTPString(DefaultResourceProvider.LANGUAGE, "DOES_NOT_HAVE_PERMISSION"));
					errorMsgList.put(headerColumnIndexMap.get("customer_bank").toString(), errorMap);
				}
			}
			catch (GTPException e)
			{
				// TODO Auto-generated catch block
				LOG.error(e.getMessage(), e);
				isValid = false;
				Map<String, String> errorMap = new HashMap<String, String>();
				errorMap.put(staticaccount.getCustomer_bank().getValue(), Localization.getGTPString(
						DefaultResourceProvider.LANGUAGE,
							"DOES_NOT_HAVE_PERMISSION"));
				errorMsgList.put(headerColumnIndexMap.get("customer_bank").toString(), errorMap);
			}
		}
		else
		{
			isValid = checkProductPermission(isValid, staticaccount, subProductCode, holderFile);
		}

		return isValid;

	}

	private boolean checkForLinkedEntityAndBank(GTPCompany userCompany, StaticAccount staticaccount)
	{
		boolean validEntity = false, validBank = false;
		List<String> listOfLinkedBanks = null;
		Map<String, List<String>> entityAndBankMap = GTPSecurityCheck.getEntityAndCustomerBanksByCompanyInMap(userCompany.getAbbv_name());
		String uploadedEntity = staticaccount.getEntity().getValue();
		if (uploadedEntity.equals(ParameterKey.KEY_WILDCARD))
		{
			validEntity = true;
			// iterate to check valid bank when entity is * and product is not MT101
			listOfLinkedBanks = GTPSecurityCheck.getCustomerBanksInList(userCompany.getAbbv_name());
			for (String bank : listOfLinkedBanks)
			{
				if (bank.equals(staticaccount.getCustomer_bank().getValue()))
				{
					validBank = true;
					break;
				}
			}
		}

		// iterate over entities to check for valid entity and associated bank
		else
		{
			for (String entity : entityAndBankMap.keySet())
			{
				if (entity.equals(uploadedEntity))
				{
					validEntity = true;
					listOfLinkedBanks = entityAndBankMap.get(entity);
				}
				if (listOfLinkedBanks != null)
				{
					for (String bank : listOfLinkedBanks)
					{
						if (bank.equals(staticaccount.getCustomer_bank().getValue()))
						{
							validBank = true;
							break;
						}
					}
				}

			}
		}
		return validEntity && validBank;
	}


	private boolean checkProductPermission(boolean isValid, StaticAccount staticaccount, String subProductCode,BeneficiaryFileUploadHolder holderFile) throws GTPException
	{
		boolean valid = false, hasBankPermission = true, hasEntityPermission, hasComapnyPermission;
		GTPCompany userCompany = GTPSecurity.getCompany(holderFile.getBeneficiaryUpload().getCompany_id().getValue());
		Entity companyEntity1 = Entity.retrieveFromAbbvName(staticaccount.getEntity()
				.getStringValue(), staticaccount.getCompany_id().getStringValue());
		String companyType = GTPSecurity.getCompany(userCompany.getOwner_id()).getType();
		String entityPermission = GTPSecurityCheck
				.getProductPermission(BusinessCodes.N001_FT, subProductCode, true);

		hasComapnyPermission =  GTPSecurityCheck.hasCompanyProductPermission(userCompany, BusinessCodes.N001_FT, subProductCode);
		if(companyType!=null && BusinessCodes.N010_BANK_GROUP.equals(companyType) && !(BusinessCodes.N047_MT103.equals(subProductCode)))
		{
			GTPCompany bank = GTPSecurity.getCompany(staticaccount.getCustomer_bank().getValue());
			hasBankPermission = GTPSecurityCheck.hasCompanyProductPermission(bank, BusinessCodes.N001_FT, subProductCode);
		}

		hasEntityPermission = GTPSecurityCheck.hasPermission(companyEntity1, entityPermission);

		if(!(staticaccount.getEntity().getValue() == ParameterKey.KEY_WILDCARD) && !(staticaccount.getCustomer_bank().getValue() == ParameterKey.KEY_WILDCARD))
		{
			valid = (hasComapnyPermission && hasEntityPermission && hasBankPermission);
		}
		else if((staticaccount.getEntity().getValue() == ParameterKey.KEY_WILDCARD) && (staticaccount.getCustomer_bank().getValue() != ParameterKey.KEY_WILDCARD))
		{
			valid = hasComapnyPermission && hasBankPermission;
		}
		else if((staticaccount.getEntity().getValue() != ParameterKey.KEY_WILDCARD) && (staticaccount.getCustomer_bank().getValue() == ParameterKey.KEY_WILDCARD))
		{
			if (BusinessCodes.N047_MT103.equals(subProductCode))
			{
				valid = hasEntityPermission && hasComapnyPermission;
			}
			else
			{
				valid = hasEntityPermission && hasComapnyPermission && hasBankPermission;
			} 
		}
		else
		{
			valid = hasComapnyPermission;
		}
		return isValid && valid;

	}

	private String getXMLforStaticAccount(Map<String, Integer> headerColumnIndexMap, String[] row)
			throws Exception
	{

		StringBuilder xmlString = new StringBuilder();
		xmlString.append("<static_account>");
		for (String key : headerColumnIndexMap.keySet())
		{

			xmlString.append("<").append(key.trim()).append(">");
			xmlString.append(row[headerColumnIndexMap.get(key)]);
			xmlString.append("</").append(key.trim()).append(">");

		}
		xmlString.append("</static_account>");
		if (LOG.isDebugEnabled())
		{

			LOG.debug("Xml " + xmlString.toString());
		}

		return xmlString.toString();

	}

	/**
	 * This method returns a map of headers for all Products
	 */
	protected Map<String, Set<String>> getHeaderMapForAllProducts()
	{
		Map<String, Set<String>> headerMap = new HashMap<String, Set<String>>();
		headerMap.put(BusinessCodes.N117_TPT, getTPTHeaderList());
		headerMap.put(BusinessCodes.N117_DOM, getDOMHeaderList());
		headerMap.put(BusinessCodes.N117_MT103, getMT103HeaderList());
		headerMap.put(BusinessCodes.N117_DD, getDDHeaderList());
		headerMap.put(BusinessCodes.N117_MUPS, getMUPSHeaderList());
		headerMap.put(BusinessCodes.N117_MEPS, getMEPSHeaderList());
		headerMap.put(BusinessCodes.N117_RTGS, getRTGSHeaderList());

		return headerMap;
	}
	
	protected Set<String> getRTGSHeaderList()
	{
		Set<String> mepsset = new HashSet<String>();
		// Adding the common fields
		mepsset.addAll(getCommonFields());
		mepsset.add(ADDRESS_LINE_1);
		mepsset.add(ADDRESS_LINE_2);
		mepsset.add(ADDRESS_LINE_3);
		mepsset.add(DOM);
		mepsset.add(ACCOUNT_NO);
		mepsset.add(ACCOUNT_CUR_CODE);
		mepsset.add(BANK_ISO_CODE);
		mepsset.add(BANK_NAME);
		mepsset.add(BANK_ADDRESS_LINE_1);
		mepsset.add(BANK_ADDRESS_LINE_2);
		mepsset.add(BANK_DOM);
		mepsset.add(BRANCH_ADDRESS);
		mepsset.add(BRANCH_ADDRESS_LINE_1);
		mepsset.add(BRANCH_ADDRESS_LINE_2);
		mepsset.add(BRANCH_DOM);
		mepsset.add(THRESHOLD_CUR_CODE);
		mepsset.add(THRESHOLD_AMT);
		mepsset.add(BENE_COUNTRY);
		mepsset.add(INTERMEDIARY_BANK_SWIFT_BIC_CODE);
		mepsset.add(INTERMEDIARY_BANK_NAME);
		mepsset.add(INTERMEDIARY_BANK_ADDRESS_LINE_1);
		mepsset.add(INTERMEDIARY_BANK_ADDRESS_LINE_2);
		mepsset.add(INTERMEDIARY_BANK_DOM);
		mepsset.add(INTERMEDIARY_BANK_COUNTRY);
		return mepsset;
	}	
	
	protected Set<String> getMEPSHeaderList()
	{
		Set<String> mepsset = new HashSet<String>();
		// Adding the common fields
		mepsset.addAll(getCommonFields());
		mepsset.add(ADDRESS_LINE_1);
		mepsset.add(ADDRESS_LINE_2);
		mepsset.add(ADDRESS_LINE_3);
		mepsset.add(DOM);
		mepsset.add(ACCOUNT_NO);
		mepsset.add(ACCOUNT_CUR_CODE);
		mepsset.add(BANK_ISO_CODE);
		mepsset.add(BANK_NAME);
		mepsset.add(BANK_ADDRESS_LINE_1);
		mepsset.add(BANK_ADDRESS_LINE_2);
		mepsset.add(BANK_DOM);
		mepsset.add(BRANCH_ADDRESS);
		mepsset.add(BRANCH_ADDRESS_LINE_1);
		mepsset.add(BRANCH_ADDRESS_LINE_2);
		mepsset.add(BRANCH_DOM);
		mepsset.add(THRESHOLD_CUR_CODE);
		mepsset.add(THRESHOLD_AMT);
		mepsset.add(BENE_COUNTRY);
		mepsset.add(INTERMEDIARY_BANK_SWIFT_BIC_CODE);
		mepsset.add(INTERMEDIARY_BANK_NAME);
		mepsset.add(INTERMEDIARY_BANK_ADDRESS_LINE_1);
		mepsset.add(INTERMEDIARY_BANK_ADDRESS_LINE_2);
		mepsset.add(INTERMEDIARY_BANK_DOM);
		mepsset.add(INTERMEDIARY_BANK_COUNTRY);
		return mepsset;
	}
	protected Set<String> getMUPSHeaderList() {
		Set<String> mupsset = new HashSet<String>();
		// Adding the common fields
		mupsset.addAll(getCommonFields());
		mupsset.add(ACCOUNT_NO);
		mupsset.add(ACCOUNT_CUR_CODE);
		mupsset.add(IFSC_CODE);
		mupsset.add(BANK_NAME);
		mupsset.add(BANK_ADDRESS_LINE_1);
		mupsset.add(BANK_ADDRESS_LINE_2);
		mupsset.add(BANK_CITY);
		mupsset.add(THRESHOLD_CUR_CODE);
		mupsset.add(THRESHOLD_AMT);
		mupsset.add(BENEFICIARY_ADDRESS);
		mupsset.add(BENEFICIARY_COUNTRY);
		mupsset.add(POSTAL_CODE);
		return mupsset;
	}
	/**
	 * This method returns the list of headers for TPT
	 */
	protected Set<String> getTPTHeaderList()

	{
		Set<String> tptset = new HashSet<String>();
		tptset.addAll(getCommonFields());
		tptset.add("address_line_1");
		tptset.add("account_no");
		tptset.add("account_cur_code");
		tptset.add("threshold_cur_code");
		tptset.add("threshold_amt");
		tptset.add("mailing_address_line_1");
		tptset.add("mailing_address_line_2");
		tptset.add("mailing_address_line_3");
		tptset.add("mailing_address_line_4");
		tptset.add("mailing_address_line_4");
		tptset.add("mailing_address_line_5");
		tptset.add("beneficiary_country");
		tptset.add("postal_code");

		return tptset;

	}

	/**
	 * This method returns the list of headers for DOM
	 */
	protected Set<String> getDOMHeaderList()
	{

		Set<String> domset = new HashSet<String>();
		// Adding the common fields
		domset.addAll(getCommonFields());
		domset.add("address_line_1");
		domset.add("account_no");
		domset.add("account_cur_code");
		domset.add("bank_code");
		domset.add("brch_code");
		domset.add("threshold_cur_code");
		domset.add("threshold_amt");
		domset.add("mailing_address_line_1");
		domset.add("mailing_address_line_2");
		domset.add("mailing_address_line_3");
		domset.add("mailing_address_line_4");
		domset.add("mailing_address_line_4");
		domset.add("mailing_address_line_5");
		domset.add("beneficiary_country");
		domset.add("postal_code");
		domset.add("sy_iban_no_mt202");
		//domset.add("clearing_system");
		

		return domset;

	}

	/**
	 * This method returns the list of headers for MT103
	 */
	protected Set<String> getMT103HeaderList()
	{

		Set<String> mt103set = new HashSet<String>();
		// Adding the common fields
		mt103set.addAll(getCommonFields());
		mt103set.add("address_line_1");
		mt103set.add("address_line_2");
		mt103set.add("address_line_3");
		mt103set.add("dom");
		mt103set.add("account_no");
		mt103set.add("account_cur_code");
		mt103set.add("bank_iso_code");
		mt103set.add("bank_name");
		mt103set.add("bank_address_line_1");
		mt103set.add("bank_address_line_2");
		mt103set.add("bank_dom");
		mt103set.add("branch_address");
		mt103set.add("branch_address_line_1");
		mt103set.add("branch_address_line_2");
		mt103set.add("branch_dom");
		mt103set.add("threshold_cur_code");
		mt103set.add("threshold_amt");
		mt103set.add("country");
		mt103set.add("clearing_system");
		mt103set.add("sy_iban_no_mt202");
		mt103set.add("beneficiary_clearing_system_id");
		mt103set.add("intermediary_bank_swift_bic_code");
		mt103set.add("clearing_system_id");
		mt103set.add("intermediary_bank_name");
		mt103set.add("intermediary_bank_address_line_1");
		mt103set.add("intermediary_bank_address_line_2");
		mt103set.add("intermediary_bank_dom");
		mt103set.add("intermediary_bank_country");
		mt103set.add("account_with_beneficiary_bank");

		return mt103set;

	}

	/**
	 * This method returns the list of headers for PICO/PIDD
	 */
	protected Set<String> getDDHeaderList()
	{

		Set<String> ddset = new HashSet<String>();

		// Adding the common fields
		ddset.addAll(getCommonFields());

		ddset.add("counterparty_name_2");
		ddset.add("counterparty_name_3");
		ddset.add("address_line_1");
		ddset.add("address_line_2");
		ddset.add("address_line_3");
		ddset.add("dom");
		ddset.add("bene_details_country");
		ddset.add("bene_details_postal_code");
		ddset.add("mailing_address_line_1");
		ddset.add("mailing_address_line_2");
		ddset.add("mailing_address_line_3");
		ddset.add("mailing_address_line_4");
		ddset.add("mailing_address_line_4");
		ddset.add("mailing_address_line_5");
		ddset.add("beneficiary_country");
		ddset.add("postal_code");
		ddset.add("threshold_cur_code");
		ddset.add("threshold_amt");
		return ddset;

	}

	/**
	 * This method contains the common header fields with respect to all the payment types
	 * 
	 * @return
	 */
	protected Set<String> getCommonFields()
	{

		Set<String> commonFields = new HashSet<String>();
		commonFields.add("entity");
		commonFields.add("customer_bank");
		commonFields.add("product_type");
		commonFields.add("active_flag");
		commonFields.add("counterparty_name");
		commonFields.add("beneficiary_id");
		commonFields.add("payee_ref");
		commonFields.add("cust_ref");
		commonFields.add("email_1");
		commonFields.add("email_2");
		commonFields.add("fax");
		commonFields.add("phone");
		commonFields.add("mailing_name");
		commonFields.add("description");
		commonFields.add("pre_approved");

		return commonFields;

	}

}