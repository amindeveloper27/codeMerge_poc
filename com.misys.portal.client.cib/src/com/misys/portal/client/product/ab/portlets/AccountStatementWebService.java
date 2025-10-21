package com.misys.portal.client.product.ab.portlets;

import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.Log;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.SimpleField;

public class AccountStatementWebService
{

	public static String getAdvise(Record record, String columnName)
	{
		String value = null;
		SimpleField crAdvise = record.getColumnValue(columnName);
		String data = crAdvise.toString();
		if(data!=null){							
//			value = "<span class=\"dradvise\" id=\""+crAdvise+"\">Debit Advise</span>";
			value = ConvertTools.normalizeHTML(value);			
			value = "Debit Advise";
			Log.info(AccountStatementWebService.class, value);
		}
		Log.info(AccountStatementWebService.class, record.toString());
		return value;
	}
	
	
}
