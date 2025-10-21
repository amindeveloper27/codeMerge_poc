package com.misys.portal.cib.common.actions;

import java.io.IOException;
import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.util.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.apache.turbine.Turbine;
import org.apache.turbine.services.intake.model.DoubleField;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import com.misys.portal.cib.common.actions.MFCommonFunctions;
import com.misys.portal.common.bulk.field.DateField;
import com.misys.portal.common.bulk.field.IdField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.core.project.TimeDate;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.DateCField;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.report.processor.InputSource;
import com.misys.portal.security.GTPUser;

public class ClientMutualFundInputSourceStatment implements InputSource
{
	private boolean paginated;

	private ListDef listDef;

	private RunData data;

	private boolean isFirst = true;

	private String entityName;

	private int currentRecordIndex;
	
	private static final Logger LOG = LoggerFactory.getLogger(ClientMutualFundInputSourceStatment.class);
			
	private List<MFAccountStatmentListBean> alertCollectionList = new ArrayList<MFAccountStatmentListBean>();

	public String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
	
	private String MF_SUMMERY_NO_RECORD_DISPLAY = "mf.funds.home.summary.record.display";
	private String DISPLAY_NO_RECORD = JetspeedResources.getString(MF_SUMMERY_NO_RECORD_DISPLAY);

	int i = 0;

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
		return true;
	}

	public Record read() throws IOException
	{
		if (this.listDef.isHuge() || i > this.listDef.numberOfRows)
        {
            return null;
        }

		LOG.info( "read method");
		if (isFirst)
		{
			try {
				populateData();
			} catch (Exception e) {
				LOG.info("Failed to execute populate Data :" + e.toString());
			}
			// setEntityName(this.data.getParameters().get("entity"));
			isFirst = false;
			LOG.info( "is First");
		}
		Record record = null;
		//boolean scriptResult = true, firstRec = true;
		LOG.info("size of the alertCollectionList " + alertCollectionList.size());
		if ((this.alertCollectionList != null)
				&& (this.currentRecordIndex < this.alertCollectionList.size()))
		{
			/*if (!firstRec && !scriptResult)
			{
				this.listDef.numberOfRows -= 1;
				this.listDef.pageCount = (this.listDef.numberOfRows / this.listDef.pageSize)
						+ ((currentRecordIndex % this.listDef.pageSize) > 0 ? 1 : 0);
			}
			firstRec = false;
			*/
			
			if ((this.isPaginated()) && (this.listDef.pageSize != 0))
			{
				if(currentRecordIndex < this.listDef.pageOffset)
				{
					currentRecordIndex = this.listDef.pageOffset;
				}
				else if(this.currentRecordIndex >= (listDef.pageOffset + this.listDef.pageSize))
				{
					++this.currentRecordIndex;
					return null;
				}
			}
					
			LOG.info("currentRecordIndex" + currentRecordIndex);
			String transaction_date = alertCollectionList.get(currentRecordIndex).getTnx_date();
			String[] tnx_date_arr = transaction_date.split("-");
			transaction_date =  tnx_date_arr[0] + "/" + tnx_date_arr[1] + "/" + tnx_date_arr[2];

			Date tnx_date = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
			sdf = new SimpleDateFormat("dd/mm/yyyy");
			try
			{
				tnx_date = sdf.parse(transaction_date);
				sdf.applyPattern("dd-mm-yyyy");
				transaction_date = sdf.format(tnx_date);
			}
			catch (ParseException e)
			{
				//tnx_date = ((Date)TimeDate(Integer.parseInt(tnx_date_arr[2]), Integer.parseInt(tnx_date_arr[2]), Integer.parseInt(tnx_date_arr[2])));
			}

			DateCField transasctionDate = new DateCField(tnx_date);
			//StringCField transasctionDate = new StringCField(transaction_date);
			transasctionDate.setName("tnx_val_date");
			//transasctionDate.setValue(ConvertTools.stringDateToTimestamp(transasctionDate));

			String tnx_id = alertCollectionList.get(currentRecordIndex).getTnx_Ref_ID();
			StringCField Ref_ID = new StringCField(tnx_id);
			Ref_ID.setName("ref_id");

			String mf_mode = alertCollectionList.get(currentRecordIndex).get_Mode();
			StringCField mfmode = new StringCField(mf_mode);
			mfmode.setName("mf_mode");

			String order_number = alertCollectionList.get(currentRecordIndex).getOrder_Number();
			StringCField orderNumber = new StringCField(order_number);
			orderNumber.setName("order_number");

			String Customer_Number = alertCollectionList.get(currentRecordIndex).getCustomer_Number();
			StringCField CustomerNumber = new StringCField(Customer_Number);
			CustomerNumber.setName("cust_ref_id");

			String Quantity = alertCollectionList.get(currentRecordIndex).getQuantity();
			StringCField fldQuantity = new StringCField(Quantity);
			fldQuantity.setName("quantity_mf");

			String NAV_Value = alertCollectionList.get(currentRecordIndex).getNAV_Value();
			StringCField NAVValue = new StringCField(NAV_Value);
			NAVValue.setName("NAV_mf");

			String Total_Value = alertCollectionList.get(currentRecordIndex).getTotal_Value();
			StringCField  TotalValue = new  StringCField(Total_Value);
			TotalValue.setName("total_value");
			
			String BO_Ref_ID = alertCollectionList.get(currentRecordIndex).getbo_ref_id();
			StringCField  fldBO_Ref_ID = new  StringCField(BO_Ref_ID);
			fldBO_Ref_ID.setName("bo_ref_id");

			ArrayList<Column> columnList = (ArrayList<Column>) this.listDef.getColumns();

			
			record = new Record();

			record.add(columnList.get(0), transasctionDate);
			record.add(columnList.get(1), Ref_ID);
			record.add(columnList.get(2), mfmode);
			record.add(columnList.get(3), orderNumber);
			record.add(columnList.get(4), fldBO_Ref_ID);
			record.add(columnList.get(5), CustomerNumber);
			record.add(columnList.get(6), fldQuantity);
			record.add(columnList.get(7), NAVValue);
			record.add(columnList.get(8), TotalValue);
			++this.currentRecordIndex;
			LOG.info( "Transaction inside read metho");

		}
		i++;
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
		this.listDef.numberOfRows = this.alertCollectionList.size();

	}

	public void setRundata(RunData data)
	{
		this.data = data;

	}

	private void populateData() throws Exception
	{
		LOG.info("Entered into populate method");
		MFCommonFunctions mcf = new MFCommonFunctions();
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String currentCompanyType = user.getCompanyType();
		String Option = "AUDIT_ACTION";
		String entity = data.getParameters().getString("entity") == null ? "" : data.getParameters().getString("entity").trim();
		String customerNumber = data.getParameters().getString("cust_ref_id").trim();
		String ref_id = data.getParameters().getString("ref_id").trim();
		String mf_mode = data.getParameters().getString("mf_mode").trim();
		String order_number = data.getParameters().getString("order_number").trim();
		String Quantity = data.getParameters().getString("total_number").trim();
		String tnx_amount = data.getParameters().getString("mf_amount").trim();
		String fromDate = data.getParameters().getString("create_date").trim();
		String toDate = data.getParameters().getString("create_date2").trim();
		
		//Return when user open this option Mutual Fund Statment
		if (customerNumber == null) 
			return;
		
		Date date, date1;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");

		if (fromDate != null && !fromDate.equals(""))
		{
			if (fromDate.contains("%2F"))
			{
				fromDate = fromDate.replace("%2F", "/");
			}
			date = sdf.parse(fromDate);
			sdf.applyPattern("dd-mm-yyyy");
			fromDate = sdf.format(date);
		}
		
		if(toDate != null  && !toDate.equals(""))
		{
			if (toDate.contains("%2F"))
			{
				toDate = toDate.replace("%2F", "/");
			}
			sdf = new SimpleDateFormat("dd/mm/yyyy");
			date1 = sdf.parse(toDate);
			sdf.applyPattern("dd-mm-yyyy");
			toDate = sdf.format(date1);
		}


		
		List strCustData =  new ArrayList();
		
		if(customerNumber != null && !customerNumber.equals(""))
		{
			strCustData.add(customerNumber);
		}
		else
		{
			strCustData = mcf.getCustomerList(data);
		}
		
		List StrCustFundData =  new ArrayList();
		//List strFundDetails = new ArrayList();
		for (int j=0; j < strCustData.size();j++)
		{
			LOG.info((String) strCustData.get(j));
			String strCustRef=  (String) strCustData.get(j);
			try
			{
				StrCustFundData= (List) mcf.getCustomerFundList(strCustRef);
			}
			catch (Exception e) {
				LOG.info("Failed to call the Webservice :" + e.toString());						
				throw new Exception("Failed to get customer fund list - Some unknow exception happened ");				
			}		
	
			//if (j %2== 0)
			//{
				for (int k=0; k < StrCustFundData.size();k++)
				{
					Quantity = Quantity == null ? "" : Quantity;
					tnx_amount = tnx_amount == null ? "" : tnx_amount;
					String strFundType = (String) StrCustFundData.get(k);
					mcf.getMutualFundStatment(strCustRef, strFundType, ref_id, mf_mode, order_number, Quantity, tnx_amount, fromDate, toDate, alertCollectionList);
				}
				this.listDef.numberOfRows = this.alertCollectionList.size();
				//this.listDef.pageOffset =this.alertCollectionList.size();
		}
	}
	
	public String getNiceDateYYYYMMDD(String userTimezone)
	{
		String timezone = (userTimezone != null) ? userTimezone : DefaultResourceProvider.TIMEZONE;
		Calendar theCalendar = Calendar.getInstance(TimeZone.getTimeZone(timezone), new Locale(
				DefaultResourceProvider.LANGUAGE, ""));

		String day = "" + theCalendar.get(Calendar.DAY_OF_MONTH);
		if (theCalendar.get(Calendar.DAY_OF_MONTH) < 10)
		{
			day = "0" + day;
		}

		String month = "" + (theCalendar.get(Calendar.MONTH) + 1);
		if ((theCalendar.get(Calendar.MONTH) + 1) < 10)
		{
			month = "0" + month;
		}

		String year = Integer.toString(theCalendar.get(Calendar.YEAR));

		StringBuilder buffer = new StringBuilder().append(year).append(month).append(day);

		return buffer.toString();
	}
}