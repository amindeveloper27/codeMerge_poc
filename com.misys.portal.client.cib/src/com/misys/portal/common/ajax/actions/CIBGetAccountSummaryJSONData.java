package com.misys.portal.common.ajax.actions;

import org.apache.turbine.util.RunData;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.report.ClassPathInputSource;
import com.misys.portal.report.ListDef;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Gets JSON data from the list framework.
 */
public class CIBGetAccountSummaryJSONData extends AjaxAction
{
	private static final String ENTITY = "entity";

	private static final Logger LOG = LoggerFactory.getLogger(CIBGetAccountSummaryJSONData.class);

	@Override
	public void doPerform(RunData rundata) throws Exception
	{
		// output the parameters
		LOG.debug(rundata.getParameters().toString());
		// read parameters the listdef
		String listdefParValue = rundata.getParameters().getString("listdef");

		if(rundata.getParameters().get(ENTITY) != null && rundata.getParameters().get(ENTITY).equals("*"))
		{
			rundata.getParameters().remove(ENTITY);
		}
		
		/**
		 * owner_type2 is not coming from screen(rundata) the first time screen loaded. so below added the filter for account
		 */
		if(listdefParValue!=null && listdefParValue.contains("accountSummaryExternal") && !rundata.getParameters().getString("account_type2").equals("*")
				&& rundata.getParameters().getString("owner_type2")==null)
		{
			if( rundata.getParameters().getString("account_type2").equals("255"))
		    {
			    rundata.getParameters().setString("owner_type2", "05");
			}
			else
			{
				 rundata.getParameters().setString("owner_type2", "01");
			}
		}
		rundata.getParameters().getString("viewerType");
		// how many records to read
		String count = rundata.getParameters().getString("count");
		// starting index
		String start = rundata.getParameters().getString("start");
		// sorting index
		String sort = rundata.getParameters().getString("sort");
		// TODO: still used?
		rundata.getParameters().add("page", start);
		ListDef list = new ListDef(new ClassPathInputSource(listdefParValue));
		list.setViewerType("com.misys.portal.report.viewer.ViewerJSONAccountSummary");
		if (sort != null)
		{
			list.setDefaultSort(
					sort.startsWith("-") ? sort.substring(1) : sort,
						sort.startsWith("-") ? ListDef.ORDER_TYPE_DESCENDING
								: ListDef.ORDER_TYPE_ASCENDING);
		}
		if (count != null)
		{
			list.pageSize = Integer.parseInt(count) + 1;
		}
		Object result = list.execute(rundata);
		// AJAX responses should never be cached by the browser
		rundata.getResponse()
				.setHeader("Cache-Control", "max-age=0,no-cache,no-store,post-check=0,pre-check=0");
		rundata.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
		rundata.getTemplateInfo()
				.setTemp(
						TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
							"application/json; charset=utf-8");
		rundata.getTemplateInfo()
				.setTemp(
						TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
							result.toString().getBytes("UTF-8"));
	}
}
