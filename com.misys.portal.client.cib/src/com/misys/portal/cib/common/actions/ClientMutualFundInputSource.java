package com.misys.portal.cib.common.actions;

import java.io.IOException;
import java.rmi.RemoteException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.turbine.Turbine;
import org.apache.turbine.services.intake.model.DoubleField;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import com.misys.portal.cib.common.actions.MFCommonFunctions;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.IdField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.report.processor.InputSource;
import com.misys.portal.security.GTPUser;

public class ClientMutualFundInputSource implements InputSource
{
	private static final Logger LOG = LoggerFactory.getLogger(ClientMutualFundInputSource.class);
			
	private boolean paginated;

	private ListDef listDef;

	private RunData data;

	private boolean isFirst = true;

	private String entityName;

	private int currentRecordIndex;

	static Class<ClientMutualFundInputSource> logger = ClientMutualFundInputSource.class;

	//private List<ClientMFBean> alertCollectionList = new ArrayList<ClientMFBean>();
	private List<MFAccountViewListBean> alertCollectionList = new ArrayList<MFAccountViewListBean>();

	static String className = "ClientMutualFundInputSource - ";
	public String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
	
	private String MF_SUMMERY_NO_RECORD_DISPLAY = "mf.funds.home.summary.record.display";
	private String DISPLAY_NO_RECORD = JetspeedResources.getString(MF_SUMMERY_NO_RECORD_DISPLAY);


	public void close() throws IOException
	{
		// TODO Auto-generated method stub

	}

	public boolean isOrdered()
	{
		// TODO Auto-generated method stub
		return false;
	}

	public boolean isPaginated()
	{
		// TODO Auto-generated method stub
		return false;
	}

	public Record read() throws IOException
	{
		LOG.info( "read method");
		if (isFirst)
		{
			try {
				populateData();
			} catch (Exception e) {				
				LOG.info("Error Message on function Populate" + e.getMessage());
			}
			// setEntityName(this.data.getParameters().get("entity"));
			isFirst = false;
			LOG.info(".. is First");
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
			LOG.info("Transaction inside read metho");
		}
		return record;
	}

	private void setEntityName(String string)
	{
		GTPUser user = (GTPUser) this.data.getUser();
		if (entityName != null)
		{
			this.entityName = entityName;
		}
		else if (user.hasEntities() && user.getEntities().size() == 1)
		{
			this.entityName = user.getEntities().get(0).toString();
		}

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
		if(!this.data.getParameters().get("action").equals("GetJSONData"))
		{
			return;
		}
		MFCommonFunctions mcf = new MFCommonFunctions();
		GTPUser user = (GTPUser) data.getUser();	
		
		List strCustData =  new ArrayList();
		
		strCustData = mcf.getCustomerList(data);
		
		int displayrecord = 0 ;
		if (DISPLAY_NO_RECORD != null && !DISPLAY_NO_RECORD.equals(""))
		{
			displayrecord = Integer.parseInt(DISPLAY_NO_RECORD);
		}
		else
		{
			displayrecord = -1;
		}
		int recordcount = 0;
		
		for (int j=0; j < strCustData.size();j++)
		{
			List<List<String>> strMFTransactions = new ArrayList();	
			LOG.info((String) strCustData.get(j));
			String strCustRef=  (String) strCustData.get(j);
			if(strCustRef == null)continue;
			try
			{
				strMFTransactions = (List) mcf.getCustomerTransactions(strCustRef);
			}
			catch (Exception e) {
				LOG.info("Failed to call the Webservice :" + e.toString());						
				throw new Exception("Failed to get Customer Transactions - Some unknow exception happened ");
			}		
	
			if (j %2== 0)
			{
				for (int k=0; k < strMFTransactions.size()-1;k++)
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
					if ((displayrecord >= recordcount || displayrecord == -1) && Long.parseLong(strQTY) > 0)
					{
						recordcount++;
						alertCollectionList.add(auditAlerts);
					}

					if(displayrecord ==recordcount)
					{
						k = strMFTransactions.size();
					}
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
					if ((displayrecord >= recordcount || displayrecord == -1) && Long.parseLong(strQTY) > 0)
					{
						recordcount++;
						alertCollectionList.add(auditAlerts1);
					}
				
					if(displayrecord ==recordcount)
					{
						k = strMFTransactions.size();
					}
				}	
			}
			
			if(displayrecord ==recordcount)
			{
				j = strCustData.size();
			}
		}
	}

}