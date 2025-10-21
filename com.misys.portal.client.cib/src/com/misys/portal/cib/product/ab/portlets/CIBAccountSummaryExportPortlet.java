package com.misys.portal.cib.product.ab.portlets;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.html.Font;
import org.apache.ecs.html.TD;
import org.apache.ecs.html.TR;
import org.apache.ecs.html.Table;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ColorResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.ExportListTable;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.project.util.DateUtils;
import com.misys.portal.product.ab.portlets.AccountSummaryExportPortlet;
import com.misys.portal.product.util.ProductTool;
import com.misys.portal.security.GTPUser;

/**
 * This portlet is used to generate the combined result in cvs/pdf/xls/fixed length format for multiple
 * listdefs. No result is returned by this portlet. It is only responsible for the execution of the
 * listdefs. Note: This portlet must be the last portlet in the psml file for Account Summary
 */
public class CIBAccountSummaryExportPortlet extends AccountSummaryExportPortlet
{

	private static final Logger LOG = LoggerFactory.getLogger(AccountSummaryExportPortlet.class);

	private static final String ACCOUNT_SUMMARY_CSV_FILENAME = "AccountSummary.csv";
	
	private static final String ACCOUNT_SUMMARY_XLS_FILENAME = "AccountSummary.xls";

	private static final String FILENAME = "accountSummary";

	public ConcreteElement getContent(RunData data)
	{
		try
		{
			if (data.getParameters().getString("export_list") != null)
			{
				if (data.getParameters().getString("export_list").equalsIgnoreCase("pdf"))
				{
					buildPDFSummary(data);
				}

				if (data.getParameters().getString("export_list").equalsIgnoreCase("csv"))
				{
					buildCSVSummary(data);
				}
				if (data.getParameters().getString("export_list").equalsIgnoreCase("xls"))
				{
					buildXLSSummary(data);
				}
			}
		}
		catch (Exception e)
		{
			LOG.debug("Could not export the summary", e);
		}
		return null;
	}

	/**
	 * Creates a DIV for the jsonArray of account summary
	 * 
	 * @param language
	 * @param jarray
	 * @param span
	 * @return
	 * @throws GTPException
	 * @throws JSONException
	 */
	private void addAccountList(Table table, String language, JSONArray jarray, int span, String title)
			throws GTPException, JSONException
	{
		// Div accountSummary = new Div();
		ArrayList<String> columnHeaders = new ArrayList<String>();
		ArrayList<String> columnValues = new ArrayList<String>();
		JSONArray tableData;
		if (jarray != null)
		{
			tableData = (jarray.getJSONArray(0));
			// Populate column headers
			JSONArray tableFormat = (jarray.getJSONArray(1));
			for (int i = 0; i < tableFormat.length(); i++)
			{
				JSONObject column = (JSONObject) tableFormat.get(i);
				columnHeaders.add(column.getString("column_label"));
				columnValues.add(column.getString("column_name"));
			}
			addToTable(table, tableData, language, columnHeaders, columnValues, span, title);
		}
	}

	/**
	 * Builds the CSV output format for the account summary screen
	 * 
	 * @param data
	 */
	private void buildCSVSummary(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String displayDate;
		Table table = new Table();

		try
		{
			int noOfAccountTypes = CIBGenericAccountSummaryListPortlet.accountTypeList.size();
			// this is to define an order for the exported csv sections. The known sections come first,
			// ordered as below.
			HashMap<String, String> orderMap = new HashMap<String, String>(noOfAccountTypes);
			HashMap<String, String> titleMap = new HashMap<String, String>(noOfAccountTypes);

			for (int link = 1; link <= noOfAccountTypes; link++)
			{
				int tempLink = link * 10;
				orderMap.put(CIBGenericAccountSummaryListPortlet.accountTypeList.get(link - 1), String.valueOf(tempLink));
				titleMap.put(	String.valueOf(tempLink), "PORTLET_"
						+ CIBGenericAccountSummaryListPortlet.accountTypeList.get(link - 1));
			}

			// Account Summary Date Info
			displayDate = DateUtils.getTimezoneDate(data);
			TR tr1 = new TR();
			tr1.addElement(new TD().setAlign("left")
					.setNoWrap(true)
					.addElement(
							new Font().addElement(
									"&nbsp;"
											+ Localization.getFormattedString(
													language,
														"ACCOUNT_SUMMARY_INFORMATION",
														new Object[]
														{ displayDate }) + "&nbsp;")
									.addElement("&nbsp;")
									.setStyle("font-size: 10pt")));
			table.addElement(tr1);

			// unknown sections (new portlets?) come after
			int count = 60;
			TreeMap<String, JSONArray> newSortedMap = new TreeMap<String, JSONArray>();
			Set<String> keys = data.getUser().getTempStorage().keySet();
			for (String currentKey : keys)
			{
				if (currentKey.startsWith("in_memory_export."))
				{
					JSONArray jarray = (JSONArray) (data.getUser().getTempStorage().get(currentKey));
					if (jarray != null)
					{
						String suffix = StringUtils.split(currentKey, '.')[1];
						if (orderMap.containsKey(suffix))
						{
							newSortedMap.put(orderMap.get(suffix), jarray);
						}
						else
						{
							newSortedMap.put(Integer.toString(count++), jarray);
						}
					}
				}
			}

			// another pass in the sortedmap
			Set<String> sortedKeys = newSortedMap.keySet();
			for (String key : sortedKeys)
			{
				JSONArray jarray = newSortedMap.get(key);
				String title = titleMap.get(key);
				addAccountList(table, language, jarray, 2, title);
			}

			data.getTemplateInfo().setTemp(
					TechnicalResourceProvider.EXPORT_FILE_NAME,
						ACCOUNT_SUMMARY_CSV_FILENAME);

			ExportListTable.exportTable(data, table, BusinessCodes.N031_EXPORT_CSV);
		}
		catch (JSONException e)
		{
			LOG.debug("JSONException : Could not export CSV summary", e);
		}
		catch (GTPException e)
		{
			LOG.debug("Could not export CSV summary", e);
		}
	}
	
	
	private void buildXLSSummary(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String displayDate;
		Table table = new Table();

		try
		{
			int noOfAccountTypes = CIBGenericAccountSummaryListPortlet.accountTypeList.size();
			// this is to define an order for the exported csv sections. The known sections come first,
			// ordered as below.
			HashMap<String, String> orderMap = new HashMap<String, String>(noOfAccountTypes);
			HashMap<String, String> titleMap = new HashMap<String, String>(noOfAccountTypes);

			for (int link = 1; link <= noOfAccountTypes; link++)
			{
				int tempLink = link * 10;
				orderMap.put(CIBGenericAccountSummaryListPortlet.accountTypeList.get(link - 1), tempLink
						+ "");
				titleMap.put(tempLink + "", "PORTLET_"
						+ CIBGenericAccountSummaryListPortlet.accountTypeList.get(link - 1));
			}

			// Account Summary Date Info
			displayDate = DateUtils.getTimezoneDate(data);
			TR tr1 = new TR();
			tr1.addElement(new TD().setAlign("left")
					.setNoWrap(true)
					.addElement(
							new Font().addElement(
									"&nbsp;"
											+ Localization.getFormattedString(
													language,
														"ACCOUNT_SUMMARY_INFORMATION",
														new Object[]
														{ displayDate }) + "&nbsp;")
									.addElement("&nbsp;")
									.setStyle("font-size: 10pt")));
			table.addElement(tr1);

			// unknown sections (new portlets?) come after
			int count = 60;
			TreeMap<String, JSONArray> newSortedMap = new TreeMap<String, JSONArray>();
			Set<String> keys = data.getUser().getTempStorage().keySet();
			for (String currentKey : keys)
			{
				if (currentKey.startsWith("in_memory_export."))
				{
					JSONArray jarray = (JSONArray) (data.getUser().getTempStorage().get(currentKey));
					if (jarray != null)
					{
						String suffix = StringUtils.split(currentKey, '.')[1];
						if (orderMap.containsKey(suffix))
						{
							newSortedMap.put(orderMap.get(suffix), jarray);
						}
						else
						{
							newSortedMap.put(Integer.toString(count++), jarray);
						}
					}
				}
			}

			// another pass in the sortedmap
			Set<String> sortedKeys = newSortedMap.keySet();
			for (String key : sortedKeys)
			{
				JSONArray jarray = newSortedMap.get(key);
				String title = titleMap.get(key);
				addAccountList(table, language, jarray, 2, title);
			}

			data.getTemplateInfo().setTemp(
					TechnicalResourceProvider.EXPORT_FILE_NAME,
					ACCOUNT_SUMMARY_XLS_FILENAME);

			ExportListTable.exportTable(data, table, BusinessCodes.N031_EXPORT_CSV);
		}
		catch (JSONException e)
		{
			LOG.debug("JSONException : Could not export CSV summary", e);
		}
		catch (GTPException e)
		{
			LOG.debug( "Could not export CSV summary", e);
		}
	}


	/**
	 * Builds the PDF output format for the account summary screen
	 * 
	 * @param data
	 */
	private void buildPDFSummary(RunData data)
	{
		StringBuffer xmlToBeProcessed = new StringBuffer();
		xmlToBeProcessed.append("<jsonArray>");
		String displayDate;
		try
		{
			displayDate = DateUtils.getTimezoneDate(data);
			xmlToBeProcessed.append("<acct_summary_info><title>");
			xmlToBeProcessed.append(displayDate);
			xmlToBeProcessed.append("</title></acct_summary_info>");
			Set<String> keys = data.getUser().getTempStorage().keySet();
			for (String currentKey : keys)
			{
				if (currentKey.startsWith("in_memory_export."))
				{
					JSONArray jarray = (JSONArray) (data.getUser().getTempStorage().get(currentKey));
					// the prefix of the XML is actually the suffix for the key
					String[] keySplit = StringUtils.split(currentKey, '.');
					String prefixForXML = keySplit[1];
					if (jarray != null)
					{
						JSONArray tableData = (jarray.getJSONArray(0));
						String acct_summary_table_data_pdf = org.json.XML.toString(tableData);
						JSONArray tableFormat = (jarray.getJSONArray(1));
						String acct_summary_table_format_pdf = org.json.XML.toString(tableFormat);

						// PDF
						if ((acct_summary_table_data_pdf != null)
								&& (acct_summary_table_format_pdf != null))
						{
							xmlToBeProcessed.append("<" + prefixForXML + ">");
							xmlToBeProcessed.append("<table_data_pdf>");
							xmlToBeProcessed.append(acct_summary_table_data_pdf);
							xmlToBeProcessed.append("</table_data_pdf>");
							xmlToBeProcessed.append("<table_format_pdf>");
							xmlToBeProcessed.append(acct_summary_table_format_pdf);
							xmlToBeProcessed.append("</table_format_pdf>");
							xmlToBeProcessed.append("</" + prefixForXML + ">");
						}
					}
				}
			}
		}
		catch (JSONException e)
		{
			LOG.debug("JSONException : Could not export PDF summary for Accounts.."+ e);
		}
		catch (GTPException e1)
		{
			LOG.debug("Error while converting Date into User's timezone specific date.."+e1);
		}
		xmlToBeProcessed.append("</jsonArray>");

		try
		{
			ProductTool.PDFProductDoBuild(
					data,
						xmlToBeProcessed.toString(),
						URLAliasesResourceProvider.STYLESHEET_ACCOUNT_SUMMARY_FO_URL,
						data.getResponse().getOutputStream(),
						FILENAME);
		}
		catch (Exception e)
		{
			LOG.error(e.toString());
		}
	}
}
