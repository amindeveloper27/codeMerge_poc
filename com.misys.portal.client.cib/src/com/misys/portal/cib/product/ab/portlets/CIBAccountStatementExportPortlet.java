package com.misys.portal.cib.product.ab.portlets;
import java.util.ArrayList;

import java.util.Hashtable;
import java.util.List;

import org.apache.ecs.ConcreteElement;
import org.apache.ecs.html.Table;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ab.common.UserAccountSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.ExportListTable;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.components.swift.ISWIFTConstants;
import com.misys.portal.interfaces.components.swift.ClientSWIFTMT940Generator;
import com.misys.portal.product.ab.portlets.AccountStatementExportPortlet;
import com.misys.portal.product.util.ProductTool;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;

/**
 * This portlet is used to generate the combined result in cvs/pdf/xsl/fixed length format for multiple
 * listdefs. No result is returned by this portlet. It is only responsible for the execution of the
 * listdefs. Note: This portlet must be the last portlet in the psml file for Account Statement
 */
public class CIBAccountStatementExportPortlet extends AccountStatementExportPortlet
{
	private static final String ACCOUNT_SUMMARY_CSV_FILENAME = "AccountStatement.csv";

	private static final String ACCOUNT_SUMMARY_XLS_FILENAME = "AccountStatement.xls";

	private static final String FILENAME = "accountStatement";

	private static final String MT940_FORMAT = "940";
	
	private static final Logger LOG = LoggerFactory.getLogger(AccountStatementExportPortlet.class);

	public ConcreteElement getContent(RunData data)
	{
		try
		{
			GTPUser user = (GTPUser) data.getUser();
			Hashtable storage = user.getTempStorage();
			String searchEntity = data.getParameters().get("entity");
			String SearchAcctId = data.getParameters().getString("account_id");
			Entity entity = user.getEntity(searchEntity);
			String exportOption = data.getParameters().getString("export_list");
			String ownerType = data.getParameters().get("owner_type");
			String bicCode = data.getParameters().getString("bic_code");
			boolean isExternal = false;

			// Check view statement property of the user account
			UserAccountSet userAccounts = user.getAccounts();
			for (Account acc : userAccounts.getAccounts().values())
			{
				if ((acc.getAccount_id().getValue() != null)
						&& ((acc.getAccount_id().getStringValue()).equals(SearchAcctId))
							&& acc.getOwner_type().getValue().equals(ownerType)
							&& ("".equals(bicCode) ? true : bicCode.equals(acc.getIso_code().getValue())))
				{
					List<String> viewStmt = userAccounts.getAccountProperties(
							acc.getAccount_id().getValue(),
								entity == null ? null : entity.getEntity_id().getValue(),
								UserAccountSet.ViewSTMT);
					if ((viewStmt.size() > 0) && !viewStmt.get(0).equals(BusinessCodes.N034_YES))
					{
						return null;
					}
					if (acc.getOwner_type().getValue().equals("05"))
					{
						isExternal = true;
					}
				}
			}

			// construct xml to be processed by xsl-fo to generate pdf output
			StringBuffer xmlToBeProcessed = new StringBuffer();
			xmlToBeProcessed.append("<jsonArray>");

			// this json array is an array of json arrays. hence iterate
			JSONArray statements = (JSONArray) (storage.get("in_memory_statement_export"));
			JSONArray details = (JSONArray) (storage.get("in_memory_details_export"));
			JSONArray statementMovements = (JSONArray) (storage.get("in_memory_external_movements"));

			JSONObject jsonBankDetails = null;
			jsonBankDetails = new JSONObject();			

			// For External Accounts
			GTPCompany myBankDetails = GTPSecurity.getCompany(user.getOwnerBankAbbvname().toString());
			jsonBankDetails.put("name", myBankDetails.getName());
			jsonBankDetails.put("address_line_1", myBankDetails.getAddress_line_1());
			jsonBankDetails.put("address_line_2", myBankDetails.getAddress_line_2());
			jsonBankDetails.put("email", myBankDetails.getEmail());
			jsonBankDetails.put("fax", myBankDetails.getFax());
			jsonBankDetails.put("dom", myBankDetails.getDom());
			jsonBankDetails.put("iso_code", myBankDetails.getIso_code());
			jsonBankDetails.put("phone", myBankDetails.getPhone());
			jsonBankDetails.put("telex", myBankDetails.getTelex());
			data.getUser().getTempStorage().put("bank_details", new JSONArray().put(jsonBankDetails));

			JSONArray bankDetails = (JSONArray) (storage.get("bank_details"));

			if ((exportOption != null) && exportOption.equalsIgnoreCase("pdf"))
			{
				// if no statements or if the number of statements exceed the pdf statement limit
				if ((statements == null)
						|| (statements.getJSONArray(0).length() > JetspeedResources.getInt(JetspeedResources.ACCOUNT_STATEMENT_PDF_RECORD_LIMIT)))
				{

					return null;
				}
				// Account Details
				if (details != null)
				{
					String details_title = (String) storage.get("account_details_title");
					if (details_title != null)
					{
						xmlToBeProcessed.append("<account_details_title>"
								+ details_title
									+ "</account_details_title>");
					}
					String acct_details_table_data_pdf = org.json.XML.toString(details);
					xmlToBeProcessed.append("<acct_details_table_data_pdf>");
					xmlToBeProcessed.append(acct_details_table_data_pdf);
					xmlToBeProcessed.append("</acct_details_table_data_pdf>");
				}

				// Account Statement Movements
				if (statementMovements != null)
				{
					String account_statement_movements_title = (String) storage.get("account_statement_movements_title");
					xmlToBeProcessed.append("<account_statement_movements_title>");
					xmlToBeProcessed.append(account_statement_movements_title);
					xmlToBeProcessed.append("</account_statement_movements_title>");
					try
					{
						JSONArray tableData = (statementMovements.getJSONArray(0));
						String acct_statement_movements_data_pdf = org.json.XML.toString(tableData);
						JSONArray tableFormat = (statementMovements.getJSONArray(1));
						String acct_statement_movements_format_pdf = org.json.XML.toString(tableFormat);
						xmlToBeProcessed.append("<acct_statement_movements_data_pdf>");
						xmlToBeProcessed.append(acct_statement_movements_data_pdf);
						xmlToBeProcessed.append("</acct_statement_movements_data_pdf><acct_statement_movements_format_pdf>");
						xmlToBeProcessed.append(acct_statement_movements_format_pdf);
						xmlToBeProcessed.append("</acct_statement_movements_format_pdf>");
					}
					catch (Exception e)
					{
						String msg = "Statement movements do not exist for the selected account or were not available in memory: "
								+ SearchAcctId;
						LOG.error( msg, e);
						throw new GTPException(msg, e);
					}
				}

				// Bank Details
				if (bankDetails != null)
				{
					String bank_details = org.json.XML.toString(bankDetails);
					xmlToBeProcessed.append("<bank_details>");
					xmlToBeProcessed.append(bank_details);
					xmlToBeProcessed.append("</bank_details>");
				}
				// Account Statement
				String statement_title = (String) storage.get("account_statement_title");
				xmlToBeProcessed.append("<account_statement_title>");
				xmlToBeProcessed.append(statement_title);
				xmlToBeProcessed.append("</account_statement_title>");
				JSONArray tableData = statements.getJSONArray(0);
				String acct_statement_table_data_pdf = org.json.XML.toString(tableData);
				JSONArray tableFormat = statements.getJSONArray(1);
				String acct_statement_table_format_pdf = org.json.XML.toString(tableFormat);
				if ((acct_statement_table_data_pdf != null) && (acct_statement_table_format_pdf != null))
				{
					xmlToBeProcessed.append("<acct_statement_table_data_pdf>");
					xmlToBeProcessed.append(acct_statement_table_data_pdf);
					xmlToBeProcessed.append("</acct_statement_table_data_pdf><acct_statement_table_format_pdf>");
					xmlToBeProcessed.append(acct_statement_table_format_pdf);
					xmlToBeProcessed.append("</acct_statement_table_format_pdf>");
				}
				xmlToBeProcessed.append("</jsonArray>");

				// Replace all occurrences of &nbsp; in the string
				xmlToBeProcessed = new StringBuffer(xmlToBeProcessed.toString().replace("&nbsp;", " "));

				ProductTool.PDFProductDoBuild(
						data,
							xmlToBeProcessed.toString(),
							URLAliasesResourceProvider.STYLESHEET_ACCOUNT_STATEMENT_FO_URL,
							data.getResponse().getOutputStream(),
							FILENAME);

			}
			// CSV
			if ((statements != null)
					&& (exportOption != null)
						&& (exportOption.equalsIgnoreCase("csv") || exportOption.equalsIgnoreCase("xls")))
			{
				ArrayList header1 = new ArrayList<String>();
				ArrayList header2 = new ArrayList<String>();
				if ((details != null)
						&& (data.getParameters().getString("export_list").equalsIgnoreCase("csv") || data.getParameters()
								.getString("export_list")
								.equalsIgnoreCase("xls")))
				{
					JSONObject jsonDetails = details.getJSONObject(0);
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "ENTITY");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "ACCOUNT_NO");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "ACCOUNT_TYPE");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "STATUS");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "ACCOUNT_CURRENCY");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "ACCOUNT_NAME");
					addCSVHeadersFromParameters(header1, header2, data, "create_date");
					addCSVHeadersFromParameters(header1, header2, data, "create_date2");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "LEDGER_BALANCE");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "ACTUAL_BALANCE");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "AVAILABLE_BALANCE");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "RESERVED_BALANCE");
					/*addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "CLEARED_BALANCE");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "WORKING_BALANCE");
					addCSVHeadersFromJSON(header1, header2, data, jsonDetails, "UNCLEARED_BALANCE");*/
					String BLANK = "";
					header1.add(BLANK);
					header1.add(BLANK);
				}
				// Columns (special requirement)
				ArrayList<String> columnHeaders = new ArrayList<String>();
				ArrayList<String> columnNames = new ArrayList<String>();
				ArrayList<String> columnHeadersForExternal = new ArrayList<String>();
				ArrayList<String> columnNamesForExternal = new ArrayList<String>();
				JSONArray statementsArray = new JSONArray();
				// The following columns are hidden here for mobi,
				// but might be available with other back office systems
				// columnHeaders.add("AccountNumber");
				// columnHeaders.add("Timestamp");
				// columnHeaders.add("InfoToOwner");
				// columnHeaders.add("ChequeNumber");
				// columnHeaders.add("TellerId");
				// columnHeaders.add("Reference4");
				// columnHeaders.add("Reference5");

				/*	columnHeaders.add("TransactionDate");
					columnHeaders.add("ValueDate");
					columnHeaders.add("CustomerReference");
					columnHeaders.add("BankReference");
					columnHeaders.add("Reference1");
					columnHeaders.add("Reference2");
					columnHeaders.add("Reference3");
					columnHeaders.add("Deposit");
					columnHeaders.add("Withdrawal");
					if ((data.getParameters().getString("AmountRange").equals(""))
							&& (data.getParameters().getString("AmountRange2").equals("")))
					{
						columnHeaders.add("Balance");
					}*/

				// Populate column headers
				JSONArray tableFormat = (statements.getJSONArray(1));
				for (int i = 0; i < tableFormat.length(); i++)
				{
					JSONObject column = (JSONObject) tableFormat.get(i);
					columnHeaders.add(column.getString("column_label"));
					columnNames.add(column.getString("column_name"));
				}

				if (isExternal)
				{
					if (statementMovements != null)
					{
						JSONArray tableFormatForExternal = (statementMovements.getJSONArray(1));
						for (int i = 0; i < tableFormatForExternal.length(); i++)
						{
							JSONObject column = (JSONObject) tableFormatForExternal.get(i);
							columnHeadersForExternal.add(column.getString("column_label"));
							columnNamesForExternal.add(column.getString("column_name"));
						}

						statementsArray = statementMovements.getJSONArray(0);
					}
				}

				JSONArray tableData = statements.getJSONArray(0);

				Table table = toTable(
						data,
							tableData,
							user.getLanguage(),
							columnHeaders,
							columnNames,
							header1,
							header2,
							statementsArray,
							columnHeadersForExternal,
							columnNamesForExternal,
							isExternal);

				// Set export file name parameter to rundata
				if (data.getParameters().getString("export_list").equalsIgnoreCase("csv"))
				{
					data.getTemplateInfo().setTemp(
							TechnicalResourceProvider.EXPORT_FILE_NAME,
								ACCOUNT_SUMMARY_CSV_FILENAME);

					ExportListTable.exportTable(data, table, BusinessCodes.N031_EXPORT_CSV);
				}
				else
				{
					data.getResponse().setContentType("application/vnd.ms-excel");
					data.getResponse().setHeader(
							"Content-Disposition",
								"attachment; filename=AccountStatement.xls");
					data.getTemplateInfo().setTemp(
							TechnicalResourceProvider.EXPORT_FILE_NAME,
								ACCOUNT_SUMMARY_XLS_FILENAME);

					ExportListTable.exportTable(data, table, BusinessCodes.N031_EXPORT_CSV);
				}

			}
			else if ((statements != null)
					&& (exportOption != null)
						&& exportOption.equalsIgnoreCase("swift"))
			{
				// Account Details
				if (details != null)
				{
					String details_title = (String) storage.get("account_details_title");
					if (details_title != null)
					{
						xmlToBeProcessed.append("<account_details_title>"
								+ details_title
									+ "</account_details_title>");
					}
					String acct_details_table_data = org.json.XML.toString(details);
					xmlToBeProcessed.append("<acct_details_table_data>");
					xmlToBeProcessed.append(acct_details_table_data);
					xmlToBeProcessed.append("</acct_details_table_data>");
				}

				// Account Statement Movements
				if (statementMovements != null)
				{
					String account_statement_movements_title = (String) storage.get("account_statement_movements_title");
					xmlToBeProcessed.append("<account_statement_movements_title>");
					xmlToBeProcessed.append(account_statement_movements_title);
					xmlToBeProcessed.append("</account_statement_movements_title>");
					try
					{
						JSONArray tableData = (statementMovements.getJSONArray(0));
						String acct_statement_movements_data = org.json.XML.toString(tableData);
						xmlToBeProcessed.append("<acct_statement_movements_data>");
						xmlToBeProcessed.append(acct_statement_movements_data);
						xmlToBeProcessed.append("</acct_statement_movements_data>");
					}
					catch (Exception e)
					{
						String msg = "Statement movements do not exist for the selected account or were not available in memory: "
								+ SearchAcctId;
						LOG.error(msg, e);
						throw new GTPException(msg, e);
					}
				}

				// Account Statement
				String statement_title = (String) storage.get("account_statement_title");
				xmlToBeProcessed.append("<account_statement_title>");
				xmlToBeProcessed.append(statement_title);
				xmlToBeProcessed.append("</account_statement_title>");
				JSONArray tableData = statements.getJSONArray(0);
				String acct_statement_table_data = org.json.XML.toString(tableData);

				if (acct_statement_table_data != null)
				{
					xmlToBeProcessed.append("<acct_statement_table_data>");
					xmlToBeProcessed.append(acct_statement_table_data);
					xmlToBeProcessed.append("</acct_statement_table_data>");
				}
				xmlToBeProcessed.append("</jsonArray>");

				// Replace all occurrences of &nbsp; in the string
				xmlToBeProcessed = new StringBuffer(xmlToBeProcessed.toString().replace("&nbsp;", " "));
				ClientSWIFTMT940Generator mt940generator = new ClientSWIFTMT940Generator();
				String msg = null;

				msg = mt940generator.createMessageExternal(
						xmlToBeProcessed.toString(),
							MT940_FORMAT,
							ISWIFTConstants.SWIFT);

				javax.servlet.ServletOutputStream outputStream = data.getResponse().getOutputStream();
				byte[] bom = "\ufeff".getBytes(DefaultResourceProvider.DEFAULT_ENCODING);
				byte[] bytes = msg.getBytes(DefaultResourceProvider.DEFAULT_ENCODING);
				boolean usesBOM = DefaultResourceProvider.DEFAULT_ENCODING.equalsIgnoreCase("UTF-8");
				int contentLength = 0;
				if (usesBOM)
				{
					contentLength = contentLength + bom.length;
				}
				contentLength = contentLength + bytes.length;

				data.getResponse().setContentLength(contentLength);

				if (usesBOM)
				{
					outputStream.write(bom);
				}
				outputStream.write(bytes);
				data.getResponse().setContentType("text/plain");
				data.getResponse().setHeader("Content-disposition", "attachment;");

				// Code copied from GTPDownloadScreen
				data.getResponse().setHeader("Accept-Ranges", "bytes");

				data.getResponse().setHeader(
						"Content-Disposition",
							"attachment;filename=AccountStatements.txt");
				data.getResponse().setContentType("application/octet-stream");

				data.declareDirectResponse();
			}

			removeFromTempStorage(storage, "in_memory_statement_export");
			removeFromTempStorage(storage, "account_statement_title");
			removeFromTempStorage(storage, "in_memory_details_export");
			removeFromTempStorage(storage, "account_details_title");
			removeFromTempStorage(storage, "in_memory_external_movements");
			removeFromTempStorage(storage, "account_statement_movements_title");
		}
		catch (Exception e)
		{
			LOG.error("Could not export the summary, parameters might be missing", e);
		}
		return null;
	}

	private void addCSVHeadersFromJSON(ArrayList<String> headersHeaders, ArrayList<String> headerValues,
			RunData data, JSONObject details, String key) throws JSONException
	{
		if (details.has(key))
		{
			GTPUser user = (GTPUser) data.getUser();
			headersHeaders.add(Localization.getGTPString(user.getLanguage(), "csv_" + key));
			String value = (String) details.get(key);
			headerValues.add(value == null ? "" : value);
		}
	}

	private void addCSVHeadersFromParameters(ArrayList<String> headersHeaders,
			ArrayList<String> headerValues, RunData data, String key)
	{
		GTPUser user = (GTPUser) data.getUser();
		headersHeaders.add(Localization.getGTPString(user.getLanguage(), "csv_" + key));
		String value = data.getParameters().getString(key);
		headerValues.add(value == null ? "" : value);
	}

	private void removeFromTempStorage(Hashtable storage, String parameterName)
	{
		// remove all temporary data
		try
		{
			storage.remove(parameterName);
		}
		catch (Exception e)
		{
			LOG.error("Could not remove parameter from memory: " + parameterName, e);
		}
	}

}
