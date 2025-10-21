package com.misys.portal.cib.common.actions;

// this is webservice implementation class
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cib.common.actions.MFCommonFunctions;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.report.processor.InputSource;

public class MFAccountViewListInputSource implements InputSource
{
	private ListDef listDef;

	private RunData data;

	private boolean isFirst = true;

	private String entityName;

	private int currentRecordIndex;

	private static final Logger LOG = LoggerFactory.getLogger(MFAccountViewListInputSource.class);
	
	private List<MFAccountViewListBean> alertCollectionList = new ArrayList<MFAccountViewListBean>();

	public void close() throws IOException
	{

	}

	public boolean isOrdered()
	{

		return false;
	}

	public boolean isPaginated()
	{

		return false;
	}

	public Record read() throws IOException
	{
		LOG.info("read method");
		if (isFirst)
		{
			try {
				populateData();
			} catch (Exception e) {				
				LOG.info("Error Message on function Populate" + e.getMessage());
			}
			// setEntityName(this.data.getParameters().get("entity"));
			isFirst = false;
			LOG.info("is First");
		}
		Record record = null;
		boolean scriptResult = true, firstRec = true;
		LOG.info("size of the alertCollectionList " + alertCollectionList.size());
		if ((this.alertCollectionList != null)
				&& (this.currentRecordIndex < this.alertCollectionList.size()))
		{
			if (!firstRec && !scriptResult)
			{
				this.listDef.numberOfRows -= 1;
				this.listDef.pageCount = (this.listDef.numberOfRows / this.listDef.pageSize)
						+ ((currentRecordIndex % this.listDef.pageSize) > 0 ? 1 : 0);
			}
			firstRec = false;
			LOG.info("currentRecordIndex" + currentRecordIndex);

			String fund_type = alertCollectionList.get(currentRecordIndex).getFund_type();
			StringCField fundtype = new StringCField(fund_type);
			fundtype.setName("Fund_type");

			String Customer_Number = alertCollectionList.get(currentRecordIndex).getCustomer_Number();
			StringCField CustomerNumber = new StringCField(Customer_Number);
			CustomerNumber.setName("Customer_Number");

			String Quantity = alertCollectionList.get(currentRecordIndex).getQuantity();
			StringCField fldQuantity = new StringCField(Quantity);
			fldQuantity.setName("Quantity");

			String NAV_Value = alertCollectionList.get(currentRecordIndex).getNAV_Value();
			StringCField NAVValue = new StringCField(NAV_Value);
			NAVValue.setName("NAV_Value");

			String Total_Value = alertCollectionList.get(currentRecordIndex).getTotal_Value();
			StringCField  TotalValue = new  StringCField(Total_Value);
			TotalValue.setName("Total_Value");

			ArrayList<Column> columnList = (ArrayList<Column>) this.listDef.getColumns();

			record = new Record();

			record.add(columnList.get(0), fundtype);
			record.add(columnList.get(1), CustomerNumber);
			record.add(columnList.get(2), fldQuantity);
			record.add(columnList.get(3), NAVValue);
			record.add(columnList.get(4), TotalValue);
			
			++this.currentRecordIndex;
			LOG.info( "Transaction inside read metho");
		}
		return record;
	}

	public void setListdef(ListDef listDef)
	{
		this.listDef = listDef;

	}

	public void setRundata(RunData data)
	{
		this.data = data;

	}

	private void populateData() throws Exception
	{

		LOG.info("Entered into populate method");

		MFCommonFunctions mcf = new MFCommonFunctions();
		
		String customerNumber = data.getParameters().getString("cust_number_mf");
		String mutualFund = data.getParameters().getString("mutual_fund_mf");
		//Return when user open this option Mutual Fund Statment
		if (customerNumber == null || mutualFund == null ) 
			return;

		List strCustData =  new ArrayList();
		List strFundData =  new ArrayList();
		
		if(customerNumber != null && !customerNumber.trim().equals(""))
		{
			strCustData.add(customerNumber);
		}
		else
		{
			strCustData = mcf.getCustomerList(data);
		}
		
		if(mutualFund != null && !mutualFund.trim().equals(""))
		{
			strFundData.add(mutualFund);
		}
		else
		{
			strFundData = mcf.GetFundListFromConfigration();
		}
		
		for (int j=0; j < strCustData.size();j++)
		{
			List<List<String>> strMFTransactions = new ArrayList();	
			LOG.info((String) strCustData.get(j));
			String strCustRef=  (String) strCustData.get(j);
			if(strCustRef == null)continue;
			try
			{
				strMFTransactions = (List) mcf.getCustomerTransactions(strCustRef,strFundData);
			}
			catch (Exception e) {
				LOG.info("Failed to call the Webservice :" + e.toString());						
				throw new Exception("Failed to get Customer Transactions - Some unknow exception happened ");
			}		
	
			if (j %2== 0)
			{
			for (int k=0; k < strMFTransactions.size();k++)
			{
				MFAccountViewListBean auditAlerts = new MFAccountViewListBean();							
				String strFundType=(String) strMFTransactions.get(k).get(0);
				String strCustNo=(String) strMFTransactions.get(k).get(1);
				String strQTY=(String) strMFTransactions.get(k).get(4);
				String strNAV=(String) strMFTransactions.get(k).get(5);
				String strTotVal = (String) strMFTransactions.get(k).get(6);				
				auditAlerts.setFund_type(strFundType);
				auditAlerts.setCustomer_Number(strCustNo);
				auditAlerts.setQuantity(strQTY);
				auditAlerts.setNAV_Value(strNAV);
				auditAlerts.setTotal_Value(strTotVal);
				alertCollectionList.add(auditAlerts);
			}
			}
			else
			{
				for (int k=0; k < strMFTransactions.size();k++)
				{
					MFAccountViewListBean auditAlerts1 = new MFAccountViewListBean();
					String strFundType=(String) strMFTransactions.get(k).get(0);
					String strCustNo=(String) strMFTransactions.get(k).get(1);
					String strQTY=(String) strMFTransactions.get(k).get(4);
					String strNAV=(String) strMFTransactions.get(k).get(5);
					String strTotVal = (String) strMFTransactions.get(k).get(6);				
					auditAlerts1.setFund_type(strFundType);
					auditAlerts1.setCustomer_Number(strCustNo);
					auditAlerts1.setQuantity(strQTY);
					auditAlerts1.setNAV_Value(strNAV);
					auditAlerts1.setTotal_Value(strTotVal);
					alertCollectionList.add(auditAlerts1);
				}	
			}
		}
	}

}