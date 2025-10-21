package com.misys.portal.client.report.viewer;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.Label;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.Script;
import org.apache.ecs.html.TR;
import org.apache.ecs.html.Table;
import org.apache.ecs.xhtml.span;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONString;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.CodeData;
import com.misys.portal.common.tools.ListElement;
import com.misys.portal.common.tools.ListElementSet;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DataStore;
import com.misys.portal.common.widgets.dijit.form.DojoButton;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.widgets.dojox.data.QueryReadStore;
import com.misys.portal.common.widgets.dojox.grid.TopicListenerDataGrid;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.report.AmountRangeParameter;
import com.misys.portal.report.Batch;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Parameter;
import com.misys.portal.report.ParameterType;
import com.misys.portal.report.RangeParameter;
import com.misys.portal.report.processor.Columns;
import com.misys.portal.report.processor.List;
import com.misys.portal.report.processor.ProcessorNode;

import com.misys.portal.report.viewer.ViewerDojo;

public class ViewerDojoDisableSorting extends ViewerDojo{
	
	private static final Logger LOG = LoggerFactory.getLogger(ViewerDojoDisableSorting.class);

	/**
	 * This is class to generate a non quoted string in JSON
	 */
	protected class NonQuotedString implements JSONString
	{

		private final String value;

		NonQuotedString(String value)
		{
			this.value = value;
		}

		public String toJSONString()
		{
			return this.value;
		}
	}
	
	/*
	 * @see com.misys.portal.report.viewer.Viewer#visit(final List)
	 */
	public Object visit(final List node)
	{
		Div result = new Div();
		// 2. Create the layout structure
		String structureId = "gridLayout" + this.id;
		Script script = new Script();
		script.setType(JAVA_SCRIPT);
		script.removeAttribute("language");
		// Create the grid layout
		JSONObject layout = new JSONObject();
		try
		{
			/*
			 * If the list is grouped, generate one more sub row to create a group separator that will
			 * contain group summary and aggregates
			 */
			if (this.listDef.isGrouped())
			{
				// connect on onBeforeRow (see misys/grid/_base.js) to later hide/show sub rows depending
				// on the _row_type attributes included in the JSON items
				layout.put("onBeforeRow", new NonQuotedString("misys.grid.beforeRow"));
				for (Iterator ite = node.iterator(); ite.hasNext();)
				{
					// must cast children to find the columns definition
					ProcessorNode childNode = (ProcessorNode) ite.next();
					if (childNode instanceof Columns)
					{
						childNode.accept(this);
					}
				}
				// if the list displays at least one column
				if (this.columnsLayout != null)
				{
					// add data layout (1st sub row) to the grid
					layout.append("cells", this.columnsLayout);
					// generate one more layout (2nd sub row) to display the group summary
					JSONArray groupLayout = new JSONArray();
					JSONObject groupSummary = new JSONObject();
					groupSummary.put("field", "group-0");
					groupSummary.put("classes", "dojoxGridGroupCell");
					// important to make colSpan algorithm working
					groupSummary.put("colSpan", 1);
					// groupColumn.put("hidden", "true"); change _base.js to un-hide row AND columns
					groupSummary.put(
							"formatter",
								new NonQuotedString("misys.grid.formatGroupsAndAggregates"));
					if (this.listDef.getRootGroup().getAlign() != null)
					{
						groupSummary.put(
								"styles",
									"text-align:" + this.listDef.getRootGroup().getAlign() + ';');
					}
					groupLayout.put(groupSummary);
					// if group has aggregate(s), layout will change if they are displayed in specific
					// columns or in the group summary
					if (this.listDef.getRootGroup().isAggregated())
					{
						// initialize sub row layout with all columns to later span columns together all
						// null entries will be spanned together at the end
						JSONObject[] subrow = new JSONObject[this.nbColumnsDisplayed];
						subrow[0] = groupSummary;
						// for each aggregate, find in which column it is displayed and add it to the
						// subrow
						for (int i = 0; i < this.listDef.getRootGroup().getAggregates().size(); i++)
						{
							Column aggregate = (Column) this.listDef.getRootGroup()
									.getAggregates()
									.get(i);
							String name = aggregate.getName();
							if (name != null)
							{
								// find in which column this aggregate is displayed
								JSONObject aggregateJSON = null;
								for (int j = 0; (j < this.nbColumnsDisplayed)
										&& (aggregateJSON == null); j++)
								{
									JSONObject col = (JSONObject) this.columnsLayout.get(j);
									if (name.equals(col.getString("field")))
									{
										aggregateJSON = new JSONObject();
										if (aggregate.align != null)
										{
											aggregateJSON.put(
													"styles",
														"text-align:" + aggregate.align + ';');
										}
										subrow[j] = aggregateJSON;
									}
								}
							}
						}
						// span columns together, subrow may initially look like this: [ groupSummary,
						// null, null, aggregate1, null, aggregate2, null, null] after spanning, it will
						// look like: [ groupSummary (colSpan=3), aggregate1, emptyColumn, aggregate2,
						// emptyColumn (colSpan=2)] the group summary can be spanned
						JSONObject spannableCol = subrow[0];
						int colIndex = 1;
						for (int i = 1; i < this.nbColumnsDisplayed; i++)
						{
							// the column does not contain anything
							if (subrow[i] == null)
							{
								// span it with the previous spannable column or create a new one
								if (spannableCol != null)
								{
									// span it with the previous one
									if (spannableCol.has("colSpan"))
									{
										spannableCol.put("colSpan", spannableCol.getInt("colSpan") + 1);
									}
									else
									{
										spannableCol.put("colSpan", 1);
									}
								}
								else // create an empty column
								{
									spannableCol = new JSONObject();
									subrow[i] = spannableCol;
									subrow[i].put("field", "group-" + colIndex++);
									subrow[i].put("classes", "dojoxGridGroupCell");
									subrow[i].put("colSpan", 1);
									// groupColumn.put("hidden", "true"); change _base.js to un-hide row
									// AND columns
									subrow[i].put(
											"formatter",
												new NonQuotedString(
														"misys.grid.formatGroupsAndAggregates"));
									groupLayout.put(subrow[i]);
								}
							}
							else // the column contains an aggregate
							{
								spannableCol = null;
								subrow[i].put("field", "group-" + colIndex++);
								subrow[i].put("classes", "dojoxGridGroupCell");
								// groupColumn.put("hidden", "true"); change _base.js to un-hide row AND
								// columns
								subrow[i].put(
										"formatter",
											new NonQuotedString("misys.grid.formatGroupsAndAggregates"));
								groupLayout.put(subrow[i]);
							}
						}
					}
					else
					{
						// No aggregates, span all columns and display the summary
						groupSummary.put("colSpan", this.nbColumnsDisplayed);
					}
					layout.append("cells", groupLayout);
				}
			}
			else
			{
				for (Iterator ite = node.iterator(); ite.hasNext();)
				{
					Object child = ((ProcessorNode) ite.next()).accept(this);
					if (child != null)
					{
						layout.append("cells", child);
					}
				}
			}
			// add one more layout if aggregates exist
			if (this.listDef.isAggregated() && (this.listDef.getAggregates().size() > 0))
			{
				// connect on onBeforeRow (see misys/grid/_base.js) to later hide/show sub rows depending
				// on the _row_type attributes included in the JSON items
				layout.put("onBeforeRow", new NonQuotedString("misys.grid.beforeRow"));
				JSONArray aggregateLayout = new JSONArray();
				JSONObject aggregateSummary = new JSONObject();
				aggregateSummary.put("field", "aggregate-0");
				aggregateSummary.put("classes", "dojoxGridAggregateCell");
				// important to make colSpan algorithm working
				aggregateSummary.put("colSpan", 1);
				// groupColumn.put("hidden", "true"); change _base.js to un-hide row AND columns
				aggregateSummary
						.put("formatter", new NonQuotedString("misys.grid.formatGroupsAndAggregates"));
				aggregateSummary.put("styles", "text-align: right;");
				aggregateLayout.put(aggregateSummary);
				// initialize sub row layout with all columns to later span columns together all null
				// entries will be spanned together at the end
				JSONObject[] subrow = new JSONObject[this.nbColumnsDisplayed];
				subrow[0] = aggregateSummary;
				// for each aggregate, find in which column it is displayed and add it to the subrow
				for (int i = 0; i < this.listDef.getAggregates().size(); i++)
				{
					Column aggregate = (Column) this.listDef.getAggregates().get(i);
					String name = aggregate.getName();
					if (name != null)
					{
						// find in which column this aggregate is displayed
						JSONObject aggregateJSON = null;
						for (int j = 0; (j < this.nbColumnsDisplayed) && (aggregateJSON == null); j++)
						{
							JSONObject col = (JSONObject) this.columnsLayout.get(j);
							if (name.equals(col.getString("field")))
							{
								aggregateJSON = new JSONObject();
								if (aggregate.align != null)
								{
									aggregateJSON.put("styles", "text-align:" + aggregate.align + ';');
								}
								subrow[j] = aggregateJSON;
							}
						}
					}
				}
				// span columns together, subrow may initially look like this: [ groupSummary, null,
				// null, aggregate1, null, aggregate2, null, null] after spanning, it will look like: [
				// groupSummary (colSpan=3), aggregate1, emptyColumn, aggregate2, emptyColumn
				// (colSpan=2)] the group summary can be spanned
				JSONObject spannableCol = subrow[0];
				int colIndex = 1;
				for (int i = 1; i < this.nbColumnsDisplayed; i++)
				{
					// the column does not contain anything
					if (subrow[i] == null)
					{
						// span it with the previous spannable column or create a new one
						if (spannableCol != null)
						{
							// span it with the previous one
							if (spannableCol.has("colSpan"))
							{
								spannableCol.put("colSpan", spannableCol.getInt("colSpan") + 1);
							}
							else
							{
								spannableCol.put("colSpan", 1);
							}
						}
						else // create an empty column
						{
							spannableCol = new JSONObject();
							subrow[i] = spannableCol;
							subrow[i].put("field", "aggregate-" + colIndex++);
							subrow[i].put("classes", "dojoxGridAggregateCell");
							subrow[i].put("colSpan", 1);
							// groupColumn.put("hidden", "true"); change _base.js to un-hide row AND
							// columns
							subrow[i].put(
									"formatter",
										new NonQuotedString("misys.grid.formatGroupsAndAggregates"));
							aggregateLayout.put(subrow[i]);
						}
					}
					else // the column contains an aggregate
					{
						spannableCol = null;
						subrow[i].put("field", "aggregate-" + colIndex++);
						subrow[i].put("classes", "dojoxGridAggregateCell");
						// groupColumn.put("hidden", "true"); change _base.js to un-hide row AND columns
						subrow[i].put(
								"formatter",
									new NonQuotedString("misys.grid.formatGroupsAndAggregates"));
						aggregateLayout.put(subrow[i]);
					}
				}
				layout.append("cells", aggregateLayout);
			}
		}
		catch (final JSONException e)
		{
			LOG.error("Error occured", e);
		}
		// generate the grid layout TODO: use HTML instead
		StringBuilder scriptLayout = new StringBuilder();
		scriptLayout.append("var ")
				.append(structureId)
				.append(";dojo.ready(function(){ " + structureId + "= ");
		scriptLayout.append(layout.toString());
		scriptLayout.append("});");
		script.addElement(scriptLayout.toString());
		result.addElement(script);
		// 3. Prepare the custom attributes
		Map customAttributes = new HashMap();
		customAttributes.put(
				"loadingMessage",
					Localization.getString(this.language, "TABLE_LOADING_RECORDS_LIST"));
		customAttributes.put("noDataMessage", Localization.getString(this.language, "TABLE_NO_DATA"));
		customAttributes.put("canSort", "misys.grid.noSortOnAllColumns");
		if (this.listDef.pageSize > 0)
		{
			customAttributes.put("rowsPerPage", "" + this.listDef.pageSize + "");
		}
		if (this.listDef.isCharted())
		{
			customAttributes.put("class", "grid ischarted ");
		}
		if (this.listDef.hasBatches() && this.listDef.hasBatchesPermission())
		{
			customAttributes.put("selectionMode", "multiple");
		}
		else if ((this.listDef.getSelectionMode() != null)
				&& !"".equals(this.listDef.getSelectionMode()))
		{
			customAttributes.put("selectionMode", this.listDef.getSelectionMode());
			customAttributes.put("onSelectionChanged", "misys.grid.onSelection");
		}
		if (this.listDef.getOnSelectionClearedScript() != null)
		{
			customAttributes.put("onSelectionClearedScript", this.listDef.getOnSelectionClearedScript());
		}
		// 3. Prepare the DataStore
		DataStore store = null;
		String reportId = this.listDef.getReportId();
		String templateId = this.listDef.getTemplateId();
		if ((templateId != null) && !"".equals(templateId))
		{
			store = new QueryReadStore("store" + this.id,
					EngineContext.getContextPath()
							+ EngineContext.getServletPath()
								+ "/screen/AjaxScreen/action/GetJSONData?templateId="
								+ templateId);
		}
		else if ((reportId != null) && !"".equals(reportId))
		{
			store = new QueryReadStore("store" + this.id,
					EngineContext.getContextPath()
							+ EngineContext.getServletPath()
								+ "/screen/AjaxScreen/action/GetJSONData?reportId="
								+ reportId);
		}
		else
		{
			StringBuilder parameters = new StringBuilder();
			parameters.append('{');
			for (Iterator ite = this.listDef.getParameters().keySet().iterator(); ite.hasNext();)
			{
				String key = (String) ite.next();
				try
				{
					String value = URLEncoder.encode(
							((Parameter) this.listDef.getParameters().get(key)).getValue(),
								"UTF-8");
					if ((value != null) && (value.length() > 0))
					{
						if (parameters.length() > 1)
						{
							parameters.append(',');
						}
						parameters.append(key).append(":'").append(value).append('\'');
					}
					if (((Parameter) this.listDef.getParameters().get(key)).getType()
							.equalsIgnoreCase(ParameterType.RANGE))
					{
						String value2 = URLEncoder.encode(
								((RangeParameter) this.listDef.getParameters().get(key)).getValue2(),
									"UTF-8");
						if ((value2 != null) && (value2.length() > 0))
						{
							if (parameters.length() > 1)
							{
								parameters.append(',');
							}
							parameters.append(key + '2').append(":'").append(value2).append('\'');
						}
					}
					if (((Parameter) this.listDef.getParameters().get(key)).getType()
							.equalsIgnoreCase(ParameterType.AMOUNT_RANGE))
					{
						String value2 = URLEncoder.encode(
								((AmountRangeParameter) this.listDef.getParameters().get(key))
										.getValue2(),
									"UTF-8");
						if ((value2 != null) && (value2.length() > 0))
						{
							if (parameters.length() > 1)
							{
								parameters.append(',');
							}
							parameters.append(key + '2').append(":'").append(value2).append('\'');
						}
					}
				}
				catch (UnsupportedEncodingException e)
				{
					LOG.error("Error occured", e);
				}
			}
			parameters.append('}');
			customAttributes.put(
					"plugins",
						"{misysIndirectSelection: {headerSelector: 'true',width: '30px',styles: 'text-align: center;'}, "
								+ "paginationEnhanced: {pageSizes: ['10','25','50','100'],description: true,sizeSwitch: true,"
									+ "pageStepper: true,gotoButton: true,maxPageStep: 7,position: ' top '}}");
			if (this.listDef.crossPageSelection)
			{
				customAttributes.put("keepSelection", "true");
			}
			customAttributes.put("query", parameters.toString());
			String url = EngineContext.getContextPath()
					+ EngineContext.getServletPath()
						+ "/screen/AjaxScreen/action/GetJSONData?listdef="
						+ this.listDef.getSource();
			store = new QueryReadStore("store" + this.id, url);
		}
		// 4. Create Grid
		TopicListenerDataGrid grid = new TopicListenerDataGrid("grid" + this.id, store, structureId,
				customAttributes);
		if (this.listDef.isHugeMode())
		{
			Div hugeDiv = new Div();
			hugeDiv.setID("hugeDiv");
			hugeDiv.addElement(grid);
			hugeDiv.setStyle("display:none;");
			result.addElement(hugeDiv);
		}
		else
		{
			result.addElement(grid);
		}
		// add currency rates.
		if (!this.listDef.equivalentRates.isEmpty())
		{
			Table currenciesTable = createCurrenciesTable();
			result.addElement(currenciesTable);
		}
		// Add the batch buttons
		if (this.listDef.hasBatches() && this.listDef.hasBatchesPermission())
		{
			TR actionRow = new TR();
			for (Iterator ite = this.listDef.getBatches().iterator(); ite.hasNext();)
			{
				Batch theBatch = (Batch) ite.next();
				if (theBatch.hasPermission())
				{
					Div actions = new Div();
					actions.setClass("widgetContainer widgetButtonContainer");
					String overrideJavascript = theBatch.getJavascript();
					if (theBatch.getType().equals(ListDef.BATCH_MODE_SUBMIT))
					{
						DojoButton addButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_SUBMIT"));
						String javascript = "misys.grid.confirmSubmitRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunSubmission')";
						addButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							addButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(addButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_RESUBMIT))
					{
						DojoButton addButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_RESUBMIT"));
						String javascript = "misys.grid.confirmSubmitRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunReSubmission')";
						addButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							addButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(addButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_RESEND))
					{
						DojoButton addButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_RESEND"));
						String javascript = "misys.grid.confirmResendRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunReSend')";
						addButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							addButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(addButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_DELETE))
					{
						DojoButton deleteButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_DELETE_SELECTED"));
						String javascript = "misys.grid.confirmDeleteRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunDelete')";
						deleteButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							deleteButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(deleteButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_CANCEL))
					{
						DojoButton cancelButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_CANCEL_SELECTED"));
						String javascript = "misys.grid.confirmCancelRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunCancel')";
						cancelButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							cancelButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(cancelButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_CANCEL_DISABLED))
					{
						DojoButton cancelDisableButton = new DojoButton(Localization
								.getGTPString(this.language, "ACTION_USER_CANCEL_DISABLED_SELECTED"));
						/*
						 * String javascript = "misys.grid.confirmCancelRecords(dijit.byId('" + "grid" +
						 * this.id + "'), '/screen/AjaxScreen/action/RunCancel')";
						 */
						cancelDisableButton.addAttribute("disabled", true);
						if (theBatch.getWidgetId() != null)
						{
							cancelDisableButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(cancelDisableButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_PROCESS))
					{
						DojoButton processButton = new DojoButton(Localization
								.getGTPString(this.language, "ACTION_USER_PROCESS_SELECTED"));
						/*
						 * String javascript = "misys.grid.confirmCancelRecords(dijit.byId('" + "grid" +
						 * this.id + "'), '/screen/AjaxScreen/action/RunCancel')";
						 */
						processButton.addAttribute("disabled", true);
						if (theBatch.getWidgetId() != null)
						{
							processButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(processButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_BATCH))
					{
						DojoButton addButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_BATCH"));
						String javascript = "misys.grid.processBatchingOfRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunBatch')";
						addButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							addButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(addButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_REPRICING))
					{
						Div inner = new Div();
						Label repice = new Label();
						repice.setClass("inlineComponent");
						repice.addElement(
								Localization.getGTPString(
										this.user.getLanguage(),
											"USER_ACTION_REPRICING_OPTION"));
						inner.addElement(repice);
						span sp = new span();
						sp.addElement(repice);
						inner.addElement(repice);
						// Dropdown with repricing options
						FilteringSelect parameterSelector = new FilteringSelect("repriceOption");
						try
						{
							// get the list of option w.r.t code C073
							ListElementSet elementset = CodeData.getCodeData("C075", this.language);
							for (Iterator<ListElement> iter = elementset.getListElementVector()
									.iterator(); iter.hasNext();)
							{
								ListElement le = iter.next();
								String codeVal = le.getData("code_val").toString();
								String longDescrition = le.getData("long_desc").toString();
								Option repricingOptions = new Option().addElement(longDescrition);
								repricingOptions.setValue(codeVal);
								parameterSelector.addElement(repricingOptions);
								inner.addElement(parameterSelector);
							}
						}
						catch (GTPException e)
						{
							LOG.error("Couldn't get repricing options", e);
						}
						// this button triggers the new action with loans which are going to get
						// repriced.
						DojoButton repricingButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_REPRICE"));
						String javascript = "misys.processRepricingOfRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'))";
						repricingButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							repricingButton.setID(theBatch.getWidgetId());
						}
						// this button cancel the current transaction.
						DojoButton repricingCancelButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_REPRICE_CANCEL"));
						javascript = "misys._cancelSubmit()";
						repricingCancelButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							repricingCancelButton.setID(theBatch.getWidgetId());
						}
						inner.addElement(repricingButton);
						inner.addElement(repricingCancelButton);
						actions.addElement(inner);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_PRINT))
					{
						DojoButton printButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_USER_PRINT"));
						String javascript = "misys.grid.printRecords()";
						printButton.addAttribute(
								"onClick",
									"misys.grid.printRecords(dijit.byId('"
											+ "grid"
												+ this.id
												+ "'), '/screen/AjaxScreen/action/RunPrint')");
						if (theBatch.getWidgetId() != null)
						{
							printButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(printButton);
					}
					else if ((theBatch.getIconPath() != null) && (theBatch.getLocalizationKey() != null))
					{
						String javascript = overrideJavascript != null ? overrideJavascript
								: "misys.grid.processRecords()";
						DojoButton addButton = new DojoButton(
								Localization.getGTPString(this.language, theBatch.getLocalizationKey()));
						addButton.addAttribute("onClick", javascript);
						if (theBatch.getWidgetId() != null)
						{
							addButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(addButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_FORWARD))
					{
						DojoButton forwardButton = new DojoButton(Localization
								.getGTPString(this.language, "ACTION_USER_FORWARD_SELECTED"));
						String javascript = "misys.grid.confirmForwardRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunForward')";
						forwardButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							forwardButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(forwardButton);
					}
					else if (theBatch.getType().equals(ListDef.BATCH_MODE_MIGRATE))
					{
						DojoButton addButton = new DojoButton(
								Localization.getGTPString(this.language, "ACTION_MIGRATE"));
						String javascript = "misys.grid.confirmSubmitRecords(dijit.byId('"
								+ "grid"
									+ this.id
									+ "'), '/screen/AjaxScreen/action/RunMigrationTransaction')";
						addButton.addAttribute(
								"onClick",
									overrideJavascript != null ? overrideJavascript : javascript);
						if (theBatch.getWidgetId() != null)
						{
							addButton.setID(theBatch.getWidgetId());
						}
						actions.addElement(addButton);
					}					
					actionRow.addElement(actions);
				}
			}
			Div resultRow = (Div) new Div().setID("batchContainer");
			result.addElement(resultRow);
			result.addElement(actionRow);
		}
		if (this.runData.getScreen().equals(TechnicalResourceProvider.TD_TRTD_SCREEN)
				&& BindingCodesResourceProvider.OPERATION_LIST_INQUIRY.equals(
						this.runData.getParameters()
								.getString(TechnicalResourceProvider.OPERATION_CODE)))
		{
			Div bottom = new Div();
			bottom.setClass("apyVerbiage");
			Label passwdLabel = new Label();
			passwdLabel.setID("apy_verbiage");
			passwdLabel
					.addAttribute("value", Localization.getGTPString(this.language, "XSL_APYVERBIAGE"));
			passwdLabel.setTagText(Localization.getGTPString(this.language, "XSL_APYVERBIAGE"));
			bottom.addElement(passwdLabel);
			result.addElement(bottom);
		}
		return result.toString();
	}

}
