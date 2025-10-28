package com.misys.portal.cib.report.processor.cc;

//this is webservice implementation class
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.commons.lang.StringUtils;

import com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType;
import com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType;
import com.cibeg.www.esb.financial.objects.v2_0.transactions.CardTransactionType;
import com.cibeg.www.esb.financial.services.v5_5.positionkeeping.CardSelKeysType;
import com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType;
import com.cibeg.www.positionkeeping.ESB_PositionKeepingStub;
import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cib.common.utility.ESBPositionKeeping11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.report.processor.InputSource;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

public class CreditCardMovementWebService implements InputSource
{
	private boolean paginated;

	private ListDef listDef;

	private RunData data;

	private boolean isFirst = true;

	private String entityName;

	private int currentRecordIndex;

	private static final Logger LOG = LoggerFactory.getLogger(CreditCardMovementWebService.class);

	private List<CRDAccountViewListBean> alertCollectionList = new ArrayList<CRDAccountViewListBean>();

	static String className = "CreditCardMovementWebService - ";

	com.cibeg.www.positionkeeping.ESB_PositionKeepingStub cardStub = null;

	private static final String URL_STRING = JetspeedResources.getString("ccmovment.webservice.url");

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
			try
			{
				populateData();
			}
			catch (Exception e)
			{
				LOG.error(
							"Error Message on function Populate" + e.getMessage());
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

			String transaction_date = alertCollectionList.get(currentRecordIndex).getTransactionDate();
			StringCField transactionDate = new StringCField(transaction_date);
			transactionDate.setName("transaction_date");

			String transaction_id = alertCollectionList.get(currentRecordIndex).getTransactionID();
			StringCField transactionID = new StringCField(transaction_id);
			transactionID.setName("transaction_id");

			String description = alertCollectionList.get(currentRecordIndex).getDescription();
			StringCField descriptionField = new StringCField(description);
			descriptionField.setName("description");

			String withdrawal = alertCollectionList.get(currentRecordIndex).getWithDrawal();
			StringCField withdrawalField = new StringCField(withdrawal);
			withdrawalField.setName("withdrawal");

			String deposit = alertCollectionList.get(currentRecordIndex).getdeposit();
			StringCField depositField = new StringCField(deposit);
			depositField.setName("deposit");

			ArrayList<Column> columnList = (ArrayList<Column>) this.listDef.getColumns();

			record = new Record();

			record.add(columnList.get(0), transactionDate);
			record.add(columnList.get(1), transactionID);
			record.add(columnList.get(2), descriptionField);
			record.add(columnList.get(3), withdrawalField);
			record.add(columnList.get(4), depositField);

			++this.currentRecordIndex;
		}
		LOG.info("Transaction inside read metho");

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
		if(this.data.getParameters().get("action") == null)
		{
			return;
		}

		// GTPUser user = (GTPUser) data.getUser();
		String accountIdEntered, description, transactionType = null;
		BigDecimal transactionAmountFrom = new BigDecimal(0);
		BigDecimal transactionAmountTo = new BigDecimal(999999999);

		String transAmtFrom = "";
		String transAmtTo = "";
		String fromDate = this.data.getParameters().get("create_date").toString();
		String toDate = this.data.getParameters().get("create_date2").toString();
		if (fromDate.contains("%2F"))
		{
			fromDate = fromDate.replace("%2F", "/");
		}
		if (toDate.contains("%2F"))
		{
			toDate = toDate.replace("%2F", "/");
		}
		SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
		Date date, date1;
		date = sdf.parse(fromDate);
		sdf.applyPattern("dd-mm-yyyy");
		fromDate = sdf.format(date);
		sdf = new SimpleDateFormat("dd/mm/yyyy");
		date1 = sdf.parse(toDate);
		sdf.applyPattern("dd-mm-yyyy");
		toDate = sdf.format(date1);

		try
		{
			transAmtFrom = this.data.getParameters().get("transaction_amt_from").toString();
		}
		catch (Exception e)
		{

		}
		try
		{
			transAmtTo = this.data.getParameters().get("transaction_amt_to").toString();
		}
		catch (Exception e)
		{

		}
		if (!transAmtFrom.equals(""))
		{
			transactionAmountFrom = new BigDecimal(this.data.getParameters()
					.get("transaction_amt_from")
					.toString());
		}
		if (!transAmtTo.equals(""))
		{
			transactionAmountTo = new BigDecimal(this.data.getParameters()
					.get("transaction_amt_to")
					.toString());
		}

		description = this.data.getParameters().get("description");
		transactionType = this.data.getParameters().get("trantype");
		accountIdEntered = this.data.getParameters().get("account_id");

		if (accountIdEntered != null)
		{
			ArrayList<String> strCRDAccount = new ArrayList<String>();
			try
			{
				strCRDAccount = getCustomerAccountBalances(
						accountIdEntered,
							transactionAmountFrom,
							transactionAmountTo,
							description,
							transactionType,
							fromDate,
							toDate);
			}
			catch (Exception e)
			{
				LOG.error("Failed to call the Webservice :" + e.toString());

			}
			// 140-5 = 135
			for (int k = 0; k < strCRDAccount.size(); k += 5)
			{
				CRDAccountViewListBean auditAlerts = new CRDAccountViewListBean();

				String strTransactionDate = (String) strCRDAccount.get(k);
				String strTransactionID = (String) strCRDAccount.get(k + 1);
				String strDescription = (String) strCRDAccount.get(k + 2);
				String strWithDrawal = (String) strCRDAccount.get(k + 3);
				String strDeposit = (String) strCRDAccount.get(k + 4);
				auditAlerts.setTransactionDate(strTransactionDate);
				auditAlerts.setTransactionID(strTransactionID);
				auditAlerts.setDescription(strDescription);
				auditAlerts.setWithDrawal(strWithDrawal);
				auditAlerts.setdeposit(strDeposit);
				alertCollectionList.add(auditAlerts);
			}
		}
	}

	public List getCustomerAccount(int intCompID)
	{
		Timestamp currentDate = new Timestamp(System.currentTimeMillis());
		Connection con = null;
		Statement stmt;
		List<String> custreferences = new ArrayList();
		try
		{
			String strSelectSQL = "SELECT GA.ACCOUNT_ID  FROM GTP_ACCOUNT "
					+ "GA LEFT JOIN GTP_CUSTOMER_ACCOUNT GCA ON GA.ACCOUNT_ID = GCA.ACCOUNT_ID WHERE GA.ACCOUNT_TYPE = 06 AND GCA.CUSTOMER_ID ="
						+ intCompID;
			con = PoolBrokerService.getConnection();
			stmt = con.createStatement();
			ResultSet rset = stmt.executeQuery(strSelectSQL.toString());
			while (rset.next())
			{
				custreferences.add(rset.getString(1));
			}
			PoolBrokerService.releaseConnection((Connection) con);
		}

		catch (Exception e)
		{
			LOG.error(e.getMessage());
		}
		return custreferences;

	}

	public ArrayList<String> getCustomerAccountBalances(String CustRefID,
			BigDecimal transactionAmountFrom, BigDecimal transactionAmountTo, String description,
			String transactionType, String fromDate, String toDate) throws Exception
	{
		final ArrayList<String> strTranList = new ArrayList<String>();
		ArrayList<String> funds = getCRDDetails(
				CustRefID,
					transactionAmountFrom,
					transactionAmountTo,
					description,
					transactionType,
					fromDate,
					toDate);
		if (funds != null)
		{
			strTranList.addAll(funds);
		}
		return strTranList;
	}

	public ArrayList<String> getCRDDetails(String accountID, BigDecimal transactionAmountFrom,
			BigDecimal transactionAmountTo, String descP, String transTypeP, String fromDate,
			String toDate) throws Exception
	{

		ArrayList<String> fundsDetails = new ArrayList<String>();
		com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestDocument cardMovementDoc = com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType retrieveFinancialPositionTrackingRequest = com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseDocument cardMovementRes = com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseDocument.Factory.newInstance();
		CardSelKeysType cardSelKeys = CardSelKeysType.Factory.newInstance();
		LOG.info("Account ID = " + accountID);
		String cardIdent = getIdentNo(accountID);
		String cardPartyIdent = getCardPartyIdent(accountID);
		cardSelKeys.setCardIdent(cardIdent);
		cardSelKeys.setCardPartyIdent(cardPartyIdent);
		ProductTypesEnumType.Enum cardType = ProductTypesEnumType.Enum.forString("CreditCard");
		cardSelKeys.setCardType(cardType);
		retrieveFinancialPositionTrackingRequest.setCardSelKeys(cardSelKeys);
		cardMovementDoc.setRetrieveFinancialPositionTrackingRequest(retrieveFinancialPositionTrackingRequest);
		com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdr1);
		LOG.info("FK => msgHdr1 = \n" + msgHdr1);
		LOG.info("FK => cardinfoDoc = \n" + cardMovementDoc);
		//

		cardStub = new ESBPositionKeeping11(URL_STRING);
		try
		{

			cardMovementRes = cardStub.financialposition(cardMovementDoc, msgHdr1);
			LOG.info("Credit Card Movement Response" + cardMovementRes);
			RetrieveFinancialPositionTrackingResponseType fundDetails = cardMovementRes.getRetrieveFinancialPositionTrackingResponse();
			com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType[] movementArray = fundDetails.getCardMovementListArray();
			int recor = movementArray.length;
			for (int movement = 0; movement < recor; movement++)
			{
				com.cibeg.www.esb.financial.objects.v5_5.transactions.CardTransactionType record = movementArray[movement];
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				String transactionDate = null;
				Date date = null;
				try {
					transactionDate = record.getTrnDtTm().toString();
					StringTokenizer strToken = new StringTokenizer(transactionDate, "T");
					
					String dateString = strToken.nextToken();
					
					try
					{
						date = sdf.parse(dateString);
						sdf.applyPattern("dd-MM-yyyy");
						transactionDate = sdf.format(date);
					}
					catch (ParseException e)
					{
						LOG.error("Date Parse Error" + e.toString());
					}	
				}catch (Exception e)
				{
					GTPUser userM = (GTPUser) this.data.getUser();
					transactionDate = ConvertTools.currentDateToDateString(userM.getLanguage());
					LOG.error("transactionDate is null < " +record.getTrnDtTm() + " > "+ e.toString());
				}	
				

				String transID = record.getTrnRef();
				String transDesc = record.getMemo();
				String withDrawal = record.getTrnType();
				com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType curAmount = record.getCurAmt();
				BigDecimal amount = amountCurrency(curAmount, "AMT");
				String debit = null;
				String credit = null;
				if (withDrawal.equals("DR"))
				{
					withDrawal = "Debit";
					debit = amount.toString();
				}
				else
				{
					withDrawal = "Credit";
					credit = amount.toString();
				}
				Boolean descCheck = false, amountCheck = false, dateCheck = false;

				if (transTypeP.equals("01"))
				{
					transTypeP = "Debit";
				}
				else if (transTypeP.equals("02"))
				{
					transTypeP = "Credit";
				}
				else if (transTypeP.equals("03"))
				{
					transTypeP = "*";
				}
				if (StringUtils.isEmpty(descP))
				{
					descCheck = true;
				}
				else
				{
					descP = URLDecoder.decode(descP);

					if(descP.contains("*")){
						String descPLike = descP;
						descPLike = descPLike.replace("*", "");
						if(transDesc.contains(descPLike)){
							descCheck = true;
						}
					}
					
					if (descP == null || descP.equals(transDesc))
					{
						descCheck = true;
					}
					else
					{
					}
				}

				Date fromDateFilter = new Date();
				SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
				fromDateFilter = dateFormat.parse(fromDate);
				sdf.applyPattern("dd-MM-yyyy");
				fromDateFilter.after(date);

				Date toDateFilter = new Date();
				toDateFilter = dateFormat.parse(toDate);
				sdf.applyPattern("dd-MM-yyyy");
				boolean fromDateCheck = fromDateFilter.before(date);
				boolean toDateCheck = toDateFilter.after(date);
				boolean fromDateEqual = fromDateFilter.equals(date);
				boolean toDateEqual = toDateFilter.equals(date);
				// boolean equalDateCheck = fromDateFilter.equals(date) || toDateFilter.equals(date);
				if ((fromDateCheck  || fromDateEqual) && (toDateCheck || toDateEqual))
				{
					dateCheck = true;
				}
				int from = amount.compareTo(transactionAmountFrom);
				int to = amount.compareTo(transactionAmountTo);
				if (((from == 1 || from == 0) && (to == -1 || to == 0)) || amount == null)
				{
					amountCheck = true;
				}
				if (descCheck
						&& dateCheck
							&& amountCheck
							&& (transTypeP.equals(withDrawal) || transTypeP.equals("*")))
				{
					fundsDetails.add(transactionDate.toString());
					fundsDetails.add(transID);
					fundsDetails.add(transDesc);
					fundsDetails.add(debit);
					fundsDetails.add(credit);
				}

			}
		}
		catch (RemoteException e)
		{
			LOG.error(
						"Credit Card Movement Web Service Failed" + e.toString());
			Date ErrDate =  new Date();
			GTPUser user = (GTPUser) this.data.getUser();
			if(e.getMessage().equals("Read timed out"))
			{
				fundsDetails.add(ConvertTools.currentDateToDateString(user.getLanguage()));
				fundsDetails.add("-");
				fundsDetails.add("Error on Retrieving Data");
				fundsDetails.add("0");
				fundsDetails.add("0");
			}
			//throw new IOException();
		}

		return fundsDetails;
	}

	public BigDecimal amountCurrency(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType CurAmtType, String parameter)
	{
		BigDecimal value = null;
		if (parameter.equals("AMT"))
		{
			value = CurAmtType.getAmt();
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