package com.misys.portal.cib.report.viewer;

import java.util.Iterator;
import java.util.Map;

import org.apache.ecs.Element;
import org.apache.ecs.html.A;
import org.apache.ecs.html.IMG;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.common.services.AdditionalPostingDetails;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.report.Action;
import com.misys.portal.report.Record;
import com.misys.portal.report.processor.ProcessorNode;
import com.misys.portal.report.viewer.ViewerJSONAccountStatement;

/**
 * 
 * This file is customizated due to limitation of MT940 statement search.
 * If the statement contains '\n', system need replace the '\n' with '<br>' 
 *  
 */
public class CIBViewerJSONAccountStatement extends ViewerJSONAccountStatement
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBViewerJSONAccountStatement.class);

	String currentTransactionRefId = null;

	JSONArray exportItemsFormat = new JSONArray();

	public CIBViewerJSONAccountStatement()
	{}

	/**
	 * Overridden the visit method to show the additional posting details icon if additional details
	 * exists
	 */
	@Override
	public Object visit(Action node)
	{
		Element insideAnchor = new IMG(ImageResourceProvider.getImage(node.getImage())).setBorder(0)
				.setTitle(Localization.getGTPString(this.language, node.getAlt()));
		String response = "";
		// Helper
		Map nodeParameters = node.getParameters();
		boolean isAdditionalDetailsAvailable = false;
		try
		{
			isAdditionalDetailsAvailable = AdditionalPostingDetails
					.isAdditionalDetailsAvailable(nodeParameters);
		}
		catch (Exception e)
		{
			new GTPException("Error in intializing the service");
		}
		if (isAdditionalDetailsAvailable)
		{
			if (node.getImage().equals("DETAILS"))
			{
				if (nodeParameters.containsKey("SCREEN"))
				{
					nodeParameters.remove("SCREEN");
				}
				// verify based on parameter values is the details available for the record call the
				// common function
				StringBuilder href = new StringBuilder();
				href.append("javascript:misys.openAdditionalPostingDetails(");
				int i = 0;
				
				if(nodeParameters.containsKey("borefid"))
				{
					href.append("'");
					href.append(nodeParameters.get("borefid").toString());
					href.append("'");
				}
				else
				{
					href.append("''");
				}

				href.append(",");

				if(nodeParameters.containsKey("LINE_ID"))
				{
					href.append("'");
					href.append(nodeParameters.get("LINE_ID").toString());
					href.append("'");
				}
				else
				{
					href.append("''");
				}

				/*
				for (Object postvalue : nodeParameters.values())
				{
					href.append("'");
					href.append((String) postvalue);
					href.append("'");
					if (i < (nodeParameters.size() - 1))
					{
						href.append(",");
					}
					i++;
				}*/

				href.append(")");
				A link = new A();
				link.setHref(href.toString()).addElement(insideAnchor).toString();
				return link.toString();
			}
		}
		return response;
	}

	@Override

	public Object visit(Record node)
	{
		JSONObject item = new JSONObject();
		this.currentTransactionRefId = null;
		try
		{
			for (Iterator ite = node.iterator(); ite.hasNext();)
			{
				Map cell = (Map) ((ProcessorNode) ite.next()).accept(this);
				for (Iterator ite2 = cell.entrySet().iterator(); ite2.hasNext();)
				{
					Map.Entry entry = (Map.Entry) ite2.next();
					item.put(entry.getKey().toString(), entry.getValue());
				}
			}
			// Set group id and row type row type: 1 = regular data line
			item.put(ROW_TYPE, 1);
			item.put("_group_id", this.groupId);
			if (node.getOnSelectionChangedScript() != null)
			{
				item.put("onSelectionChangedScript", node.getOnSelectionChangedScript());
			}
			try
			{
				// in case of export we retain the actual description
				item.put(
						"Description",
							item.has("line@description") == true ? item.get("line@description") : "");
				String newDescription = "";
				//CIB Customization, replace the \n to line break.
				newDescription = item.getString("Description").replace("\\n", "<br>");

				
				//CIB Customization, don't merge the below information to description fields.
				//newDescription = item.getString("Description");
				// array of all elements that will form the description : info to customer, cust_ref_id,
				// bo_ref_id, cheque number, teller id, references 1,2,3,4,5.

				/*
				ArrayList<String> descriptionElements = new ArrayList<String>();
				descriptionElements.add(
						item.has("line@cust_ref_id") == false ? "" : item.getString("line@cust_ref_id"));
				// if there exists a valid reference to a transaction in the portal,
				if (this.currentTransactionRefId != null)
				{
					// computes the URL according to the listdef parameters
					TurbineURI uri = new TurbineURI(EngineContext.getServerData());
					uri.addQueryData("operation", "LIST_INQUIRY");
					uri.addQueryData("referenceid", this.currentTransactionRefId);
					uri.addQueryData("option", "HISTORY");
					if (source.equals(REF_ID))
					{
						// to list inquiry screen
						uri.setScreen("FundTransferScreen");
						uri.addQueryData("productcode", this.currentTransactionRefId.substring(0, 2));
					}
					else
					{
						// to advices and notification screen
						uri.addQueryData("productcode", "SE");
					}
					String generateHRef = "<br><a href=" + uri.getRelativeLink() + ">";
					generateHRef = generateHRef.concat(item.getString("line@bo_ref_id"));
					generateHRef = generateHRef.concat("</a>");
					newDescription = newDescription + generateHRef;
				}
				else
				{
					descriptionElements.add(
							item.has("line@bo_ref_id") == false ? "" : item.getString("line@bo_ref_id"));
				}
				descriptionElements.add(
						item.has("line@supplementary_details") == false ? ""
								: item.getString("line@supplementary_details"));
				descriptionElements.add(
						item.has("line@cheque_number") == false ? ""
								: item.getString("line@cheque_number"));
				descriptionElements.add(
						item.has("line@branch_teller") == false ? ""
								: item.getString("line@branch_teller"));
				descriptionElements.add(
						item.has("line@reference_1") == false ? "" : item.getString("line@reference_1"));
				descriptionElements.add(
						item.has("line@reference_2") == false ? "" : item.getString("line@reference_2"));
				descriptionElements.add(
						item.has("line@reference_3") == false ? "" : item.getString("line@reference_3"));
				descriptionElements.add(
						item.has("line@reference_4") == false ? "" : item.getString("line@reference_4"));
				descriptionElements.add(
						item.has("line@reference_5") == false ? "" : item.getString("line@reference_5"));
				for (String element : descriptionElements)
				{
					if (!element.equals("null") && !"".equals(element))
					{
						newDescription = newDescription.concat(" " + element);
						newDescription = newDescription.concat("<br>");
					}
				}
				if (newDescription.endsWith("<br>"))
				{
					newDescription = newDescription.substring(0, newDescription.length() - 4);
				}
				*/
				item.put("line@description", newDescription);
			}
			catch (JSONException e)
			{
				LOG.debug("Could not find description");
			}
		}
		catch (JSONException e)
		{
			GTPException gtpException = new GTPException(this.runData, "JSonException", e);
			return gtpException.toECS(this.language, "ERROR_MSG_GLOBAL_SUBMIT");
		}
		return item;
	}

}
