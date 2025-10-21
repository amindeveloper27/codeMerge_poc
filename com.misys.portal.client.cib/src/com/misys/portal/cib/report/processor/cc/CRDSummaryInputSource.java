package com.misys.portal.cib.report.processor.cc;

import java.io.IOException;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.turbine.om.security.User;
import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType;
import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.AmountCField;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.report.processor.InputSource;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
public class CRDSummaryInputSource implements InputSource
{
	private ListDef listDef;

	private RunData data;

	private boolean isFirst = true;

	private int currentRecordIndex;

	private static final Logger LOG = LoggerFactory.getLogger(CRDSummaryInputSource.class);

	private List<CRDSummaryViewListBean> alertCollectionList = new ArrayList<CRDSummaryViewListBean>();

	static String className = "MFAccountViewListInputSource - ";
	
	com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentStub cardStub = null;
	
	private static final String URL_STRING = JetspeedResources.getString("CC_CARD_FULFILMENT");

	private static final String CC_ACCOUNT_TYPE = "06";
	private boolean IsReadNextRecord = true;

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
		LOG.info( "read method");
		if (isFirst)
		{
			try {
				populateData();
			} catch (Exception e) {				
				LOG.info("Error Message on function Populate" + e.getMessage());
				//throw new IOException("Error Reding Record");
				this.listDef.setMessage("Error During Retiving Account Detail From WebService");
			}
			// setEntityName(this.data.getParameters().get("entity"));
			isFirst = false;
			LOG.info(className + "is First");
		}
		Record record = null;
		boolean scriptResult = true, firstRec = true;
		LOG.info( "size of the alertCollectionList " + alertCollectionList.size());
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

			String card_number = alertCollectionList.get(currentRecordIndex).getCardNumber();
			StringCField cardNumber = new StringCField(card_number);
			cardNumber.setName("card_number");

			String card_holder = alertCollectionList.get(currentRecordIndex).getCardHolder();
			StringCField cardHolder = new StringCField(card_holder);
			cardHolder.setName("card_holder");

			String Description = "";
			if (!card_holder.contains("Error"))
			{
				Description = card_number +" " + card_holder;
			}
			else
			{
				Description = card_number;
			}
			StringCField DescriptionField = new StringCField(Description);
			cardHolder.setName("description");

			String currency = alertCollectionList.get(currentRecordIndex).getCurrency();

			String avail_balance = alertCollectionList.get(currentRecordIndex).getAvailBalance();
			AmountCField availBalance = new AmountCField(ConvertTools.stringAmountToBigDecimal(avail_balance, this.data), currency);
			availBalance.setName("avail_balance");

			String avail_limit = alertCollectionList.get(currentRecordIndex).getAvailLimit();
			AmountCField availLimit = new AmountCField(ConvertTools.stringAmountToBigDecimal(avail_limit, this.data), currency);
			availLimit.setName("avail_limit");

			StringCField  currency_field = new  StringCField(currency);
			currency_field.setName("currency");
			
			String accountID = alertCollectionList.get(currentRecordIndex).getAccountID();
			StringCField  accountIDfield = new  StringCField(accountID);
			accountIDfield.setName("account_id");
			
			String entity = alertCollectionList.get(currentRecordIndex).getEntity();
			StringCField  entityField = new  StringCField(entity);
			entityField.setName("Entity");


			@SuppressWarnings("unchecked")
			ArrayList<Column> columnList = (ArrayList<Column>) this.listDef.getColumns();

			record = new Record();
			record.add(columnList.get(0), cardNumber);
			record.add(columnList.get(1), cardHolder);
			record.add(columnList.get(2), DescriptionField);
			record.add(columnList.get(3), availBalance);
			record.add(columnList.get(4), availLimit);
			record.add(columnList.get(5), currency_field);
			record.add(columnList.get(6), accountIDfield);
			record.add(columnList.get(7), accountIDfield);
			record.add(columnList.get(8), accountIDfield);
			record.add(columnList.get(9), accountIDfield);
			record.add(columnList.get(10), accountIDfield);
			record.add(columnList.get(11), entityField);
			
			++this.currentRecordIndex;
			LOG.info("Transaction inside read metho");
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

		LOG.info( "Entered into populate method");

		GTPUser user = (GTPUser) data.getUser();	
	
		if(this.data.getParameters().get("action") == null)
		{
			return;
		}
		List<String> strCustData =  new ArrayList<String>();
		String accountType = null;
		Boolean firstCheck = true;
		accountType = this.data.getParameters().get("account_type2");
		if(accountType != null){
				firstCheck = false;
		}			
		if(firstCheck == true){
			accountType = CC_ACCOUNT_TYPE;
		}
		if((accountType != null  && accountType.equals(CC_ACCOUNT_TYPE)) || accountType.equals("*")){
			strCustData = getCustomerAccount(user.getCompanyId());
		}else{
			strCustData = null;
		}
				
		
		for (int j=0; j < strCustData.size();j++)
		{
			List<List<String>> strCRDAccount = new ArrayList<List<String>>();	
			LOG.info((String) strCustData.get(j));
			String strCustRef=  (String) strCustData.get(j);
			if(strCustRef == null)continue;
			try
			{
				strCRDAccount = getCustomerAccountBalances(strCustRef);
			}
			catch (Exception e) {
				LOG.info( "Failed to call the Webservice :" + e.toString());						
				throw new Exception("Failed to get Customer Transactions - Some unknow exception happened ");
			}		
	
			if (j %2== 0)
			{
				for (int k=0; k < strCRDAccount.size();k++)
				{
					CRDSummaryViewListBean auditAlerts = new CRDSummaryViewListBean();							
					String strCardNumber=(String) strCRDAccount.get(k).get(0);
					String strCardHolder=(String) strCRDAccount.get(k).get(1);
					String strAvailBalance=(String) strCRDAccount.get(k).get(2);
					String strAvailLimit=(String) strCRDAccount.get(k).get(3);
					String strCurrency = (String) strCRDAccount.get(k).get(4);
					String accountID = (String) strCRDAccount.get(k).get(5);
					String entity = (String) strCRDAccount.get(k).get(6);
					auditAlerts.setCardNumber(strCardNumber);
					auditAlerts.setCardHolder(strCardHolder);
					auditAlerts.setAvailBalance(strAvailBalance);
					auditAlerts.setAvailLimit(strAvailLimit);		
					auditAlerts.setCurrency(strCurrency);
					auditAlerts.setAccountID(accountID);
					auditAlerts.setEntity(entity);
					alertCollectionList.add(auditAlerts);
				}
			}
			else
			{
				for (int k=0; k < strCRDAccount.size();k++)
				{
					CRDSummaryViewListBean auditAlerts1 = new CRDSummaryViewListBean();							
					String strCardNumber=(String) strCRDAccount.get(k).get(0);
					String strCardHolder=(String) strCRDAccount.get(k).get(1);
					String strAvailBalance=(String) strCRDAccount.get(k).get(2);
					String strAvailLimit=(String) strCRDAccount.get(k).get(3);
					String strCurrency = (String) strCRDAccount.get(k).get(4);
					String accountID = (String) strCRDAccount.get(k).get(5);
					String entity = (String) strCRDAccount.get(k).get(6);

					
					auditAlerts1.setCardNumber(strCardNumber);
					auditAlerts1.setCardHolder(strCardHolder);
					auditAlerts1.setAvailBalance(strAvailBalance);
					auditAlerts1.setAvailLimit(strAvailLimit);			
					auditAlerts1.setCurrency(strCurrency);
					auditAlerts1.setAccountID(accountID);
					auditAlerts1.setEntity(entity);
					alertCollectionList.add(auditAlerts1);
				}	
			}
		}
	}
	public List<String> getCustomerAccount(int intCompID)
	{
		User userID = data.getUser();
		int userii = userID.getId();
		Timestamp currentDate = new Timestamp(System.currentTimeMillis());		
		LOG.info( "getCustomerAccount Function Initiated" + currentDate );
		Connection con = null;
		Statement stmt;
		List<String> custreferences = new ArrayList<String>();
		try {			
			String strSelectSQL ="SELECT DISTINCT(GA.ACCOUNT_ID), GCA.ENTITY_ID FROM GTP_ACCOUNT " +
					"GA LEFT JOIN GTP_USER_ACCOUNT GCA ON GA.ACCOUNT_ID = GCA.ACCOUNT_ID WHERE GA.ACCOUNT_TYPE = 06 AND GCA.USER_ID =" + userii;
			con = PoolBrokerService.getConnection();
			stmt = con.createStatement();
			ResultSet rset = stmt.executeQuery(strSelectSQL.toString());
			while (rset.next())
			{
				String AccountID = "";
				String EntityId = "";
				custreferences.add(rset.getString(1) + "," + ConvertTools.filterNull(rset.getString(2)));	
			}
			PoolBrokerService.releaseConnection((Connection)con);
		} 
		
		catch (Exception e) {	
		LOG.error(e.getMessage());
		}
		LOG.info( "getCustomerAccount Function Return the Result the Record Count is " +  custreferences.size() );
		return custreferences;
		
	}
	
	
	public List<List<String>> getCustomerAccountBalances(String CustRefID) throws Exception
	{

//		List<String> accountList = getCustomerAccountList(CustRefID);
		//List <String> strTranList = new ArrayList();
		final List<List<String>> strTranList = new ArrayList<List<String>>();
		
//		for (int i=0;i<accountList.size();i++)
//		{
//			String partyIdent = null;
//			String cardIdent = null;
			List<String> funds = getCRDDetails(CustRefID);
			if(funds != null){
				LOG.info(funds.toString());
				strTranList.add(new ArrayList<String>(funds));
				
			}
				
//		}
		return strTranList;
	}
	
	
		public List<String> getCRDDetails(String AccountDetail) throws Exception{
		
		List<String> fundsDetails = new ArrayList<String>();
		String[] DetailArr = AccountDetail.split(",", 2);
		String accountID = DetailArr[0];
		String EntityID = DetailArr[1];
		String card_number = null;
		String card_holder = null;
		String avail_balance = null;
		String avail_limit = null;
		String entity = null;
		if(!EntityID.equals(""))
			entity = getEntityID(EntityID);
		else
			entity = "";
		

		if(IsReadNextRecord == true)
		{
			com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument cardinfoDoc = com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument.Factory.newInstance();										
			CardSelKeysType retrieveCardsFulfilmentRequest = CardSelKeysType.Factory.newInstance();
			com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument ccResponseDoc = null;		
			String cardIdent = getIdentNo(accountID);
			String cardPartyIdent = getCardPartyIdent(accountID);
			retrieveCardsFulfilmentRequest.setCardIdent(cardIdent);
			retrieveCardsFulfilmentRequest.setCardPartyIdent(cardPartyIdent);
			com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum cardType = com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum.forString("CreditCard");
			retrieveCardsFulfilmentRequest.setCardType(cardType);
			com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
			WebServiceUtil.fillMsgHeader(msgHdr1);
			cardinfoDoc.setRetrieveCardsFulfilmentRequest(retrieveCardsFulfilmentRequest);
			LOG.info("FK => msgHdr1 = \n"+ msgHdr1);
			LOG.info("FK => cardinfoDoc = \n" + cardinfoDoc);					
	
			cardStub = new com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentStub(URL_STRING);
			try
			{
				
				
				ccResponseDoc = cardStub.cardsfulfilment(cardinfoDoc,msgHdr1);
				com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType fundDetails = ccResponseDoc.getRetrieveCardsFulfilmentResponse();			
	//			09-09-2016", "BUY","OSOL FUND","123456" + i,"abcd1234","50","10","500"
				card_number = getMaskedCCNumber(accountID);
				card_holder = fundDetails.getCardHolderName();
				avail_balance= amountCurrency(fundDetails.getAvailCash(), "AMT");
				avail_limit = 	amountCurrency(fundDetails.getTotalLimit(), "AMT");
				
				fundsDetails.add(0, card_number);
				fundsDetails.add(1,card_holder);			
				fundsDetails.add(2, avail_balance);
				fundsDetails.add(3, avail_limit);
				fundsDetails.add(4,"EGP");
				fundsDetails.add(5,accountID);
				fundsDetails.add(6,entity);
	
			}
			catch (RemoteException e)
			{
				LOG.error(e.toString());
				card_number = getMaskedCCNumber(accountID);
				fundsDetails.add(0, card_number);
				fundsDetails.add(1,"Error on Retrieving Data");			
				fundsDetails.add(2, "0");
				fundsDetails.add(3, "0");
				fundsDetails.add(4,"EGP");
				fundsDetails.add(5,accountID);
				fundsDetails.add(6,entity);
				if(e.getMessage().equals("Read timed out"))
				{
					IsReadNextRecord = false;
				}
				//throw new IOException();
			}
		}
		else
		{
			card_number = getMaskedCCNumber(accountID);
			fundsDetails.add(0, card_number);
			fundsDetails.add(1,"Error on Retrieving Data");			
			fundsDetails.add(2, "0");
			fundsDetails.add(3, "0");
			fundsDetails.add(4,"EGP");
			fundsDetails.add(5,accountID);
			fundsDetails.add(6,entity);
			
		}
		return fundsDetails;
	}

	public String amountCurrency(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType CurAmtType, String parameter){
			String value = null;
			if(parameter.equals("AMT")){
				value = CurAmtType.getAmt().toString();	
			}else if (parameter.equals("CUR")) {
				value = CurAmtType.getCurCode().getCurCodeValue();
			}
			
			return value;
	}
		
	
	private String getCardPartyIdent(String accountNo)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try
		{
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement("select string_value from gtp_account_objectdata where account_id = ? and name = 'bo_owner_number'");
			stmt.setString(1, accountNo);
			
			rs = stmt.executeQuery();
			while (rs.next())
			{
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " is not unique.");
			}
			if (count == 0)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " not found.");
			}
			else
			{
				return accountId;
			}
		}
		catch (Exception exception)
		{
			
		}
		finally
		{
			if(rs!= null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					GTPException.log("Error in closing resultset",e);
				}
			}
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}
		return accountId;
	}
	
	private String getMaskedCCNumber(String accountID)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountNo = null;
		try
		{
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement("select account_no from gtp_account where account_id = ?");
			stmt.setString(1, accountID);
			
			rs = stmt.executeQuery();
			while (rs.next())
			{
				accountNo = rs.getString(1);
				count++;
			}

			if (count > 1)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountID)
							+ " is not unique.");
			}
			if (count == 0)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountID)
							+ " not found.");
			}
			else
			{
				return accountNo;
			}
		}
		catch (Exception exception)
		{
			
		}
		finally
		{
			if(rs!= null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					GTPException.log("Error in closing resultset",e);
				}
			}
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}
		return accountNo;
	}
	
	public static String getEntityID(String EntityId) throws Exception{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try
		{
			int count = 0;
			con = PoolBrokerService.getConnection();
			//stmt = con.prepareStatement("select distinct(e.abbv_name) from gtp_entity e LEFT JOIN  gtp_user_account a on e.entity_id = a.entity_id where a.account_id = ?");
			stmt = con.prepareStatement("select e.abbv_name from gtp_entity e Where entity_id = ?");
			stmt.setString(1, EntityId);
			
				rs = stmt.executeQuery();
				if(rs.next())
				{
					accountId = rs.getString(1);
					count++;
				}else{
					count =1;
					accountId = "";
				}
			
			
			

			if (count > 1)
			{
				throw new GTPException(null, "Entity "
						+ Obfuscation.obfuscate(EntityId)
							+ " is not unique.");
			}
			if (count == 0)
			{
				throw new GTPException(null, "Entity "
						+ Obfuscation.obfuscate(EntityId)
							+ " not found.");
			}
			else
			{
				return accountId;
			}
		}
		catch (Exception exception)
		{
			throw exception;
		}
		finally
		{
			if(rs!= null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					GTPException.log("Error in closing resultset",e);
				}
			}
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}
	}
	
	public static String getIdentNo(String accountNo) throws Exception
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try
		{
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement("select string_value from gtp_account_objectdata where account_id = ? and name = 'bo_card_id'");
			stmt.setString(1, accountNo);
			
			rs = stmt.executeQuery();
			while (rs.next())
			{
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " is not unique.");
			}
			if (count == 0)
			{
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo)
							+ " not found.");
			}
			else
			{
				return accountId;
			}
		}
		catch (Exception exception)
		{
			throw exception;
		}
		finally
		{
			if(rs!= null)
			{
				try {
					rs.close();
				} catch (SQLException e) {
					GTPException.log("Error in closing resultset",e);
				}
			}
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}

	}
}