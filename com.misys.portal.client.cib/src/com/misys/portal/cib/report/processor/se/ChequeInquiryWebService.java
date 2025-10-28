package com.misys.portal.cib.report.processor.se;

//this is webservice implementation class
import java.math.BigDecimal;
import java.math.BigInteger;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.chequeprocessing.ESB_ChequeProcessingStub;
import com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType;
import com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType;
import com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType;
import com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType;
import com.cibeg.www.esb.financial.objects.v6_0.payments.PmtAcctInfoType;
import com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType;
import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cib.common.utility.ESBChequeProcessing11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.services.db.PoolBrokerService;

public class ChequeInquiryWebService
{
	private static final Logger LOG = LoggerFactory.getLogger(ChequeInquiryWebService.class);

	static String className = "ChequeInquiryWebService - ";

	com.cibeg.www.positionkeeping.ESB_PositionKeepingStub cardStub = null;

	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

	private static final String URL_STRING = JetspeedResources.getString("ccmovment.webservice.url");


	public List<List<String>> getPostDatedCheque(String accountNumber, String chequeDateEntryFrom,
			String chequeDateEntryTo, String chequeDate, String chequeNumberFrom, String chequeNumberTo,
			String customerNumber, String returnCheque, String referenceNumber, String maturityDateFrom,
			String maturityDateTo) throws Exception
	{
		final List<List<String>> strTranList = new ArrayList<List<String>>();
		List<List<String>> chequeDetails = new ArrayList<List<String>>();

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String query = "select cheque_number,cheque_date,input_date,maturity_date,cheque_status, accuont_number,cheque_amount,cheque_currency, input_date, customer_number, refrence_number, branch_code, branch_name, customer_name, cheque_amount, drawee_bank, drawee_b_name, drawee_code_no, drawee_code_name, cheque_tenor, cheque_tenor_by_maturity, transaction_number, entry_branch, batch_number, batch_date, product_type, collection_type, contingent_acc, account_currency,  presenter_bank, presenter_name, cash, remark1, entry_source, drawee_account, withdrawn, exchange_rate, exmd, settlement_type, settlement_disc, remark2  from gtp_cheque_data where accuont_number = '"
					+ accountNumber + "'";

			if (chequeNumberFrom.equals("") || chequeNumberTo.equals(""))
			{
				query += " and cheque_number like '%' ";
			}
			else
			{
				query += " and cheque_number >= "
						+ chequeNumberFrom
							+ " and cheque_number <= "
							+ chequeNumberTo;
			}
			if (chequeDate.equals(""))
			{
				query += " and cheque_date like '%' ";
			}
			else
			{
				try
				{
					if(chequeDate.contains("-"))
					{
						chequeDate = convertWebServiceyyyyMMddToddMMyyyy(chequeDate);
	
					}
					chequeDate = convertddMMyyyyToyyyyMMdd(chequeDate);
				}
				catch (Exception e)
				{
					LOG.error(e.toString());
				}
				query += " and cheque_date = " + chequeDate;
			}

			if (chequeDateEntryFrom.equals("") || chequeDateEntryTo.equals(""))
			{
				query += " and input_date like '%' ";
			}
			else
			{
				if(chequeDateEntryFrom.contains("-"))
				{
					chequeDateEntryFrom = convertWebServiceyyyyMMddToddMMyyyy(chequeDateEntryFrom);

				}
				
				chequeDateEntryFrom = convertddMMyyyyToyyyyMMdd(chequeDateEntryFrom);
				if(chequeDateEntryTo.contains("-"))
				{
					chequeDateEntryTo = convertWebServiceyyyyMMddToddMMyyyy(chequeDateEntryTo);

				}
				
				chequeDateEntryTo = convertddMMyyyyToyyyyMMdd(chequeDateEntryTo);
				query += " and input_date >= "
						+ chequeDateEntryFrom
							+ " and input_date <= "
							+ chequeDateEntryTo;
			}
			if (maturityDateFrom.equals("") || maturityDateTo.equals(""))
			{
				query += " and maturity_date like '%' ";
			}
			else
			{
				if(maturityDateFrom.contains("-"))
				{
					maturityDateFrom = convertWebServiceyyyyMMddToddMMyyyy(maturityDateFrom);

				}
				maturityDateFrom = convertddMMyyyyToyyyyMMdd(maturityDateFrom);
				
				if(maturityDateTo.contains("-"))
				{
					maturityDateTo = convertWebServiceyyyyMMddToddMMyyyy(maturityDateTo);

				}
				
				maturityDateTo = convertddMMyyyyToyyyyMMdd(maturityDateTo);
				query += " and maturity_date >= "
						+ maturityDateFrom
							+ " and maturity_date <= "
							+ maturityDateTo;
			}

			if (!referenceNumber.equals(""))
			{
				if(referenceNumber.contains("*")){
					referenceNumber = referenceNumber.replace("*", "%");
					query += " and refrence_number LIKE '" + referenceNumber + "'";
				}else{
					query += " and refrence_number = '" + referenceNumber + "'";	
				}
				
			}

			if (!customerNumber.equals(""))
			{
				query += " and customer_number = '" + customerNumber + "'";
			}

			query += " order by TO_NUMBER(cheque_number)";
			LOG.info("query : "+query );
			stmt = con.prepareStatement(query);
			// if (chequeNumberFlag)
			// {
			// stmt.setString(1, chequeNumberFrom);
			// stmt.setString(2, chequeNumberTo);
			// }
			try
			{
				rs = stmt.executeQuery();
			}
			catch (Exception e)
			{
				LOG.error(e.toString());
			}

			while (rs.next())
			{
				List<String> chequerecord = new ArrayList<String>();
				chequerecord.add(0,rs.getString(1)); // Cheque Number
				chequerecord.add(1,convertyyyyMMddToddMMyyyy(rs.getString(2))); // Cheque Date
				chequerecord.add(2,convertyyyyMMddToddMMyyyy(rs.getString(9))); // Input Date
				chequerecord.add(3,""); // Value Date
				chequerecord.add(4,rs.getString(5)); // Status
				chequerecord.add(5,rs.getString(6)); // AccountNumber
				chequerecord.add(6,rs.getString(8)); // Currency
				chequerecord.add(7,rs.getString(7)); // Amount
				chequerecord.add(8,rs.getString(10)); // Customer Number
				chequerecord.add(9,rs.getString(11)); // Reference Number
				chequerecord.add(10,convertyyyyMMddToddMMyyyy(rs.getString(4))); // Maturity Date
				chequerecord.add(11,""); // Immediate
				chequerecord.add(12,""); // Return Flag Y/N
				chequerecord.add(13,""); // Return Reason
				chequerecord.add(14,rs.getString(12)); // Branch Code
				chequerecord.add(15,rs.getString(13)); // Branch Name
				chequerecord.add(16,rs.getString(14)); // Customer Name
				chequerecord.add(17,rs.getString(15)); // Cheque Amount
				chequerecord.add(18,rs.getString(16)); // Drawee Bank
				chequerecord.add(19,rs.getString(17)); // Drawee Bank Name
				chequerecord.add(20,rs.getString(18)); // Drawee Code No
				chequerecord.add(21,rs.getString(19)); // Drawee Code Name
				chequerecord.add(22,rs.getString(20)); // Cheque Tenor
				chequerecord.add(23,rs.getString(21)); // Cheque Tenor Maturity
				chequerecord.add(24,rs.getString(22)); // Tnx No
				chequerecord.add(25,rs.getString(23)); // Entry Brch
				chequerecord.add(26,rs.getString(24)); // Batch No
				chequerecord.add(27,rs.getString(25)); // Batch Date
				chequerecord.add(28,rs.getString(26)); // Product Type
				chequerecord.add(29,rs.getString(27)); // Collection Type
				chequerecord.add(30,rs.getString(28)); // Cont. Account
				chequerecord.add(31,rs.getString(29)); // Account Ccy
				chequerecord.add(32,rs.getString(30)); // Presenter Bank
				chequerecord.add(33,rs.getString(31)); // Presenter Name
				chequerecord.add(34,rs.getString(32)); // Cash
				chequerecord.add(35,rs.getString(33)); // Remark 1
				chequerecord.add(36,rs.getString(34)); // Entry Source
				chequerecord.add(37,rs.getString(35)); // Drawee Account
				chequerecord.add(38,rs.getString(36)); // Withdrawn
				chequerecord.add(39,rs.getString(37)); // Exchange Rate
				chequerecord.add(40,rs.getString(38)); // EXMD
				chequerecord.add(41,rs.getString(39)); // Settlement Type
				chequerecord.add(42,rs.getString(40)); // Settlement Disc
				chequerecord.add(43,rs.getString(41)); // Remark 2
//				chequerecord.add(44,"");
				chequeDetails.add(new ArrayList<String>(chequerecord));
			}
			//rs.close();

		}
		catch (Exception exception)
		{
			LOG.info(exception.getMessage());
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
		if (chequeDetails != null)
		{
			strTranList.addAll(chequeDetails);
		}
		return strTranList;
	}

	public List<List<String>> getChequeFromWebService(String cheque_number_from, String cheque_type,
			String accountNumber, String partyIdent, String cheque_number_to, String input_date_from,
			String input_date_to, String return_cheque, String cheque_date, String value_date,
			String reference_number, String customer_number) throws Exception
	{
		final List<List<String>> strTranList = new ArrayList<List<String>>();

		List<List<String>> funds = getChequeArrayFromWebService(
				partyIdent,
					accountNumber,
					cheque_type,
					cheque_number_from,
					cheque_number_to,
					input_date_from,
					input_date_to,
					return_cheque,
					cheque_date,
					value_date,
					reference_number,
					customer_number);
		if (funds != null)
		{
			strTranList.addAll(funds);
		}
		return strTranList;
	}

	public String convertyyyyMMddToddMMyyyy(String stringDate) throws ParseException
	{
		SimpleDateFormat dt = new SimpleDateFormat("yyyyMMdd");
		Date date = dt.parse(stringDate);
		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
		return dt1.format(date);
	}

	public String convertWebServiceyyyyMMddToddMMyyyy(String stringDate) throws ParseException
	{
		SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd");
		Date date = dt.parse(stringDate);
		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");
		return dt1.format(date);
	}

	public String convertddMMyyyyToyyyyMMdd(String stringDate) throws ParseException
	{
		SimpleDateFormat dt = new SimpleDateFormat("dd/MM/yyyy");
		Date date = dt.parse(stringDate);
		SimpleDateFormat dt1 = new SimpleDateFormat("yyyyMMdd");
		return dt1.format(date);
	}

	public List<List<String>> getChequeArrayFromWebService(String partyIdent, String accountNumber,
			String chequeType, String cheque_number_from, String cheque_number_to,
			String input_date_from, String input_date_to, String returnCheque, String chequeDate,
			String valueDate, String referenceNumber, String customerNumber) throws Exception
	{

		List<List<String>> getWebServiceCheque = new ArrayList<List<String>>();
		ESBChequeProcessing11 chqstub = null;
		chqstub = new ESBChequeProcessing11(URL_STRING);
		com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationRequestDocument chqRequestDoc = com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationRequestDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseDocument chqResponseDoc = null;
		com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType chqResponseType = null;
		com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType chqReqType = com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType.Factory.newInstance();
		// accountNumber = "100019667418";
		//accountNumber = "100007241636";
		chqReqType.setAcctNum(accountNumber);
		chqReqType.setChkStatus(chequeType);
		// chqReqType.setChkStatus("Collected");
		// String partyIdent = retrieveBo_Customer_No(accountNumber);
		// partyIdent = "1000254757";
		
		//partyIdent = "1000000046";
		chqReqType.setPartyIdent(partyIdent);
		chqRequestDoc.setRetrieveChequeProcessingOperationRequest(chqReqType);
		com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdr);
		LOG.info("Cheque Inquiry Doc" + chqRequestDoc.toString());
		try
		{
			chqResponseDoc = chqstub.chequeprocessing(chqRequestDoc, msgHdr);
		}
		catch (RemoteException e)
		{
			LOG.error( e.toString());
			return null;
		}

		chqResponseType = chqResponseDoc.getRetrieveChequeProcessingOperationResponse();

		ChequesListType chequeList = chqResponseType.getChequesList();
		ChequeInfoDetailsType[] chequeInfoDetails = chequeList.getChequeInfoDetailsArray();

		for (int i = 0; i < chequeInfoDetails.length; i++)
		{
			Boolean chequeNumberRangeFlagCondition = false, accountNumberFlagCondition = false, returnChequeFlagCondition = false, inputDateRangeFlagCondition = false, chequeDateFlagCondition = false, valueDateFlagCondition = false, customerNumberFlagCondition = false, referenceNumberFlagCondition = false;
			BigDecimal cheque_number_ws = new BigDecimal(chequeInfoDetails[i].getChkNum());
			
			String cheque_date_ws = convertWebServiceyyyyMMddToddMMyyyy(chequeInfoDetails[i].getOrigDt()
					.toString());
			String value_date_ws = convertWebServiceyyyyMMddToddMMyyyy(chequeInfoDetails[i].getDueDt()
					.toString());
			String input_date_ws = convertWebServiceyyyyMMddToddMMyyyy(chequeInfoDetails[i].getInputDt()
					.toString());
			CurAmtType chqAmountType = chequeInfoDetails[i].getCurAmt();
			BigDecimal chequeAmout = chqAmountType.getAmt();
			CurrencyType chequeCurrencyType = chqAmountType.getCurCode();
			String chequeCurrency = chequeCurrencyType.getCurCodeValue();
			Boolean returnCheque_ws = chequeInfoDetails[i].getReturnedChk();
			String referenceNumber_ws = chequeInfoDetails[i].getChkRef();
			ChkCreditorDataType creditorData = chequeInfoDetails[i].getCreditorData();
			PmtAcctInfoType accountInfo = creditorData.getAcctInfo();
			String partyIdent_ws = creditorData.getPartyIdent();
			String accountNumber_ws = accountInfo.getAcctNum();
			String returnReason_ws = chequeInfoDetails[i].getReturnReason();
			String branchCode = null;
			String branchName = null;
			String customerName = chequeInfoDetails[i].getCreditorData().getPartyName(); //@CUSN
			String draweeBank = null;
			String draweeBankName = null;
			String draweeCode = null;
			String draweeCodeName = null;
			String chequeTenor = null;
			String chequeTenorMaturity = null;
			String tnxNo = referenceNumber_ws;
			String entryBranch = null; 
			long batchNo = chequeInfoDetails[i].getChkBatchData().getBatchNum();;
			String batchDate = convertWebServiceyyyyMMddToddMMyyyy(chequeInfoDetails[i].getChkBatchData().getBatchDt().toString());
			String productType = chequeInfoDetails[i].getProductType();
			String collectionType  = null;
			String contAccount = chequeInfoDetails[i].getCreditorData().getAcctInfo().getAcctNum();
			CurrencyType contAccountCCY = chequeInfoDetails[i].getCreditorData().getAcctInfo().getCurCode();
			String accountCCY = contAccountCCY.getCurCodeValue().toString();
			String presenterBank = null;
			String presenterBankName = null;
			boolean cash = chequeInfoDetails[i].getCash();
			String remarks[] = chequeInfoDetails[i].getMemoArray();
			String remark1 = null, remark2 = null;
			if(remarks.length > 0){
				remark1 = remarks[0];
				remark2 = remarks[1];
			}
			String entrySource = chequeInfoDetails[i].getEntrySrc();
			String draweeAccount = null;
			String withDrawn = null;
			String exchangeRate = null;
			String EXMD = null;
			String settlementType = chequeInfoDetails[i].getChkSettlement().getSettlementType();
			String settlementDisc = chequeInfoDetails[i].getChkSettlement().getMemo();
			
			

			String returnChequeFlag = null;
			if (returnCheque_ws)
			{
				returnChequeFlag = "Y";
			}
			else
			{
				returnChequeFlag = "N";
			}
			Boolean immediateCheque = chequeInfoDetails[i].getImmediate();
			String immediateChequeFlag = null;
			if (immediateCheque)
			{
				immediateChequeFlag = "Y";
			}
			else
			{
				immediateChequeFlag = "N";
			}

			BigDecimal cheque_number_from_p = null, cheque_number_to_p = null;
			int compareChequeFrom = 9, compareChequeTo = 9;
			// Cheque Number Range
			if (!cheque_number_from.equals(""))
			{
				cheque_number_from_p = BigDecimal.valueOf(Long.parseLong(cheque_number_from));
				compareChequeFrom = cheque_number_from_p.compareTo(cheque_number_ws);
			}

			if (!cheque_number_to.equals(""))
			{
				cheque_number_to_p = BigDecimal.valueOf(Long.parseLong(cheque_number_to));
				compareChequeTo = cheque_number_to_p.compareTo(cheque_number_ws);
			}

			if (cheque_number_from.equals("") || cheque_number_to.equals(""))
			{
				chequeNumberRangeFlagCondition = true;
			}
			returnCheque = returnCheque.trim();
			if (returnCheque.equals(returnChequeFlag) || returnCheque.equals(""))
			{
				returnChequeFlagCondition = true;
			}

			if (((compareChequeFrom == -1 || compareChequeFrom == 0) && (compareChequeTo == 1 || compareChequeTo == 0)))
			{
				chequeNumberRangeFlagCondition = true;

			}

			boolean inputFromAfter = false;
			boolean inputFromEqual = false;
			boolean inputToBefore = false;
			boolean inputToEqual = false;
			boolean chequeEqual = false;
			boolean valueEqual = false;
			SimpleDateFormat wsdlDateFormat = new SimpleDateFormat("dd/MM/yyyy");

			// Input Date Range Start
			if ((!input_date_from.equals("")) && (!input_date_to.equals("")))
			{
				Date inputDateFromFilter = new Date();
				SimpleDateFormat dateFormat = null;
				if (input_date_from.contains("-"))
				{
					dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				}
				else
				{
					dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				}
				inputDateFromFilter = dateFormat.parse(input_date_from);
				Date inputDateWebService = new Date();
				inputDateWebService = wsdlDateFormat.parse(input_date_ws);
				inputFromAfter = inputDateWebService.after(inputDateFromFilter);
				inputFromEqual = inputDateFromFilter.equals(inputDateWebService);

				Date inputDateToFilter = new Date();
				if (input_date_to.contains("-"))
				{
					dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				}
				else
				{
					dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				}
				inputDateToFilter = dateFormat.parse(input_date_to);
				inputToBefore = inputDateWebService.before(inputDateToFilter);
				inputToEqual = inputDateToFilter.equals(inputDateWebService);
			}

			if (((inputFromAfter || inputFromEqual) && (inputToBefore || inputToEqual))
					|| ((input_date_from.equals("") || input_date_to.equals(""))))
			{
				inputDateRangeFlagCondition = true;
			}

			if (!chequeDate.equals(""))
			{
				Date chequeDateFilter = new Date();
				SimpleDateFormat dateFormat = null;
				if (chequeDate.contains("-"))
				{
					dateFormat = new SimpleDateFormat("yyyy-MM-dd");
				}
				else
				{
					dateFormat = new SimpleDateFormat("dd/MM/yyyy");
				}
				chequeDateFilter = dateFormat.parse(chequeDate);
				Date chequeDateWebService = new Date();
				chequeDateWebService = wsdlDateFormat.parse(cheque_date_ws);
				chequeEqual = chequeDateFilter.equals(chequeDateWebService);
			}
			if ((chequeEqual || (chequeDate.equals(""))))
			{
				chequeDateFlagCondition = true;
			}

			if (!valueDate.equals(""))
			{

				Date valueDateFilter = new Date();
				SimpleDateFormat valueDateFormat = null;
				if (valueDate.contains("-"))
				{
					valueDateFormat = new SimpleDateFormat("yyyy-MM-dd");
				}
				else
				{
					valueDateFormat = new SimpleDateFormat("dd/MM/yyyy");
				}
				valueDateFilter = valueDateFormat.parse(valueDate);
				Date valueDateWebService = new Date();
				valueDateWebService = wsdlDateFormat.parse(value_date_ws);
				valueEqual = valueDateFilter.equals(valueDateWebService);
			}

			if (valueEqual || (valueDate.equals("")))
			{
				valueDateFlagCondition = true;
			}

			if (customerNumber.equals("") || customerNumber.equals(partyIdent_ws))
			{
				customerNumberFlagCondition = true;
			}

			if (referenceNumber.equals("") || (referenceNumber.equals(referenceNumber_ws)))
			{
				referenceNumberFlagCondition = true;
			}
			if(!referenceNumberFlagCondition){
				if(referenceNumber.contains("*")){
					String refLike = referenceNumber;
					refLike = refLike.replace("*", "");
					if(referenceNumber_ws.contains(refLike)){
						referenceNumberFlagCondition = true;
					}
				}
			}
			if (accountNumber.equals("") || accountNumber.equals(accountNumber_ws))
			{
				accountNumberFlagCondition = true;
			}

			// Input Date Range End

			if (chequeNumberRangeFlagCondition
					&& returnChequeFlagCondition
						&& inputDateRangeFlagCondition
						&& chequeDateFlagCondition
						&& valueDateFlagCondition
						&& customerNumberFlagCondition
						&& referenceNumberFlagCondition
						&& accountNumberFlagCondition)
			{
				List<String> chequerecord = new ArrayList<String>();
				chequerecord.add(0,cheque_number_ws.toString()); // Cheque Number
				chequerecord.add(1,cheque_date_ws); // Cheque Date
				chequerecord.add(2,input_date_ws); // Input Date
				chequerecord.add(3,value_date_ws); // Value Date
				chequerecord.add(4,""); // Status
				chequerecord.add(5,accountNumber_ws); // Account Number
				chequerecord.add(6,chequeCurrency); // Currency
				chequerecord.add(7,chequeAmout.toString()); // Amount
				chequerecord.add(8,partyIdent_ws); // Customer Number
				chequerecord.add(9,referenceNumber_ws); // Reference Number
				chequerecord.add(10,""); // Maturity Date
				chequerecord.add(11,immediateChequeFlag); // Immediate
				chequerecord.add(12,returnChequeFlag); // Retrun Cheque Y/n
				chequerecord.add(13,returnReason_ws); // Reason
//				chequerecord.add(14,""); // Printout
				
				chequerecord.add(14,branchCode); // Branch Code
				chequerecord.add(15,branchName); // Branch Name
				chequerecord.add(16,customerName); // Customer Name
				chequerecord.add(17,chequeAmout.toString()); // Cheque Amount
				chequerecord.add(18,draweeBank); // Drawee Bank
				chequerecord.add(19,draweeBankName); // Drawee Bank Name
				chequerecord.add(20,draweeCode); // Drawee Code No
				chequerecord.add(21,draweeCodeName); // Drawee Code Name
				chequerecord.add(22,chequeTenor); // Cheque Tenor
				chequerecord.add(23,chequeTenorMaturity); // Cheque Tenor Maturity
				chequerecord.add(24,tnxNo); // Tnx No
				chequerecord.add(25,entryBranch); // Entry Brch
				chequerecord.add(26,Long.toString(batchNo)); // Batch No
				chequerecord.add(27,batchDate); // Batch Date
				chequerecord.add(28,productType); // Product Type
				chequerecord.add(29,collectionType); // Collection Type
				chequerecord.add(30,contAccount); // Cont. Account
				chequerecord.add(31,accountCCY); // Account Ccy
				chequerecord.add(32,presenterBank); // Presenter Bank
				chequerecord.add(33,presenterBankName); // Presenter Name
				chequerecord.add(34,Boolean.toString(cash)); // Cash
				chequerecord.add(35,remark1); // Remark 1
				chequerecord.add(36,entrySource); // Entry Source
				chequerecord.add(37,draweeAccount); // Drawee Account
				chequerecord.add(38,withDrawn); // Withdrawn
				chequerecord.add(39,exchangeRate); // Exchange Rate
				chequerecord.add(40,EXMD); // EXMD
				chequerecord.add(41,settlementType); // Settlement Type
				chequerecord.add(42,settlementDisc); // Settlement Disc
				chequerecord.add(43,remark2); // Remark 2
				
				getWebServiceCheque.add(new ArrayList<String>(chequerecord));
			}

		}

		return getWebServiceCheque;
	}

	public BigDecimal amountCurrency(CurAmtType CurAmtType, String parameter)
	{
		BigDecimal value = null;
		if (parameter.equals("AMT"))
		{
			value = CurAmtType.getAmt();
		}
		return value;
	}

	public static String retrieveBo_Customer_No(String accountNo) throws Exception
	{
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try
		{
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con.prepareStatement("select distinct a.bo_cust_number from "
					+ TechnicalResourceProvider.TABLE_ACCOUNT
						+ " a  where a.account_no = ? and (a.bo_cust_number is not null) ");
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

	public List<List<String>> getPostDatedChequeSingleRecord(String accountNumber, String chequeNumber) throws Exception
	{
		final List<List<String>> strTranList = new ArrayList<List<String>>();
		List<List<String>> chequeDetails = new ArrayList<List<String>>();

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String query = "select cheque_number,cheque_date,input_date,maturity_date,cheque_status, accuont_number,cheque_amount,cheque_currency, input_date, customer_number, refrence_number, branch_code, branch_name, customer_name, cheque_amount, drawee_bank, drawee_b_name, drawee_code_no, drawee_code_name, cheque_tenor, cheque_tenor_by_maturity, transaction_number, entry_branch, batch_number, batch_date, product_type, collection_type, contingent_acc, account_currency,  presenter_bank, presenter_name, cash, remark1, entry_source, drawee_account, withdrawn, exchange_rate, exmd, settlement_type, settlement_disc, remark2 from gtp_cheque_data "
						 + "where accuont_number = ? and cheque_number = ?";

			LOG.info( query);
			stmt = con.prepareStatement(query);
			 stmt.setString(1, accountNumber);
			 stmt.setString(2, chequeNumber);

			try
			{
				rs = stmt.executeQuery();
			}
			catch (Exception e)
			{
				LOG.error(e.toString());
			}

			while (rs.next())
			{
				List<String> chequerecord = new ArrayList<String>();
				chequerecord.add(0,rs.getString(1)); // Cheque Number
				chequerecord.add(1,convertyyyyMMddToddMMyyyy(rs.getString(2))); // Cheque Date
				chequerecord.add(2,convertyyyyMMddToddMMyyyy(rs.getString(9))); // Input Date
				chequerecord.add(3,""); // Value Date
				chequerecord.add(4,rs.getString(5)); // Status
				chequerecord.add(5,rs.getString(6)); // AccountNumber
				chequerecord.add(6,rs.getString(8)); // Currency
				chequerecord.add(7,rs.getString(7)); // Amount
				chequerecord.add(8,rs.getString(10)); // Customer Number
				chequerecord.add(9,rs.getString(11)); // Reference Number
				chequerecord.add(10,convertyyyyMMddToddMMyyyy(rs.getString(4))); // Maturity Date
				chequerecord.add(11,""); // Immediate
				chequerecord.add(12,""); // Return Flag Y/N
				chequerecord.add(13,""); // Return Reason
//				chequerecord.add(14,""); // Printout
				chequerecord.add(14,rs.getString(12)); // Branch Code
				chequerecord.add(15,rs.getString(13)); // Branch Name
				chequerecord.add(16,rs.getString(14)); // Customer Name
				chequerecord.add(17,rs.getString(15)); // Cheque Amount
				chequerecord.add(18,rs.getString(16)); // Drawee Bank
				chequerecord.add(19,rs.getString(17)); // Drawee Bank Name
				chequerecord.add(20,rs.getString(18)); // Drawee Code No
				chequerecord.add(21,rs.getString(19)); // Drawee Code Name
				chequerecord.add(22,rs.getString(20)); // Cheque Tenor
				chequerecord.add(23,rs.getString(21)); // Cheque Tenor Maturity
				chequerecord.add(24,rs.getString(22)); // Tnx No
				chequerecord.add(25,rs.getString(23)); // Entry Brch
				chequerecord.add(26,rs.getString(24)); // Batch No
				chequerecord.add(27,rs.getString(25)); // Batch Date
				chequerecord.add(28,rs.getString(26)); // Product Type
				chequerecord.add(29,rs.getString(27)); // Collection Type
				chequerecord.add(30,rs.getString(28)); // Cont. Account
				chequerecord.add(31,rs.getString(29)); // Account Ccy
				chequerecord.add(32,rs.getString(30)); // Presenter Bank
				chequerecord.add(33,rs.getString(31)); // Presenter Name
				chequerecord.add(34,rs.getString(32)); // Cash
				chequerecord.add(35,rs.getString(33)); // Remark 1
				chequerecord.add(36,rs.getString(34)); // Entry Source
				chequerecord.add(37,rs.getString(35)); // Drawee Account
				chequerecord.add(38,rs.getString(36)); // Withdrawn
				chequerecord.add(39,rs.getString(37)); // Exchange Rate
				chequerecord.add(40,rs.getString(38)); // EXMD
				chequerecord.add(41,rs.getString(39)); // Settlement Type
				chequerecord.add(42,rs.getString(40)); // Settlement Disc
				chequerecord.add(43,rs.getString(41)); // Remark 2

				chequeDetails.add(new ArrayList<String>(chequerecord));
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
		if (chequeDetails != null)
		{
			strTranList.addAll(chequeDetails);
		}
		return strTranList;
	}

	public List<List<String>> NewgetPostDatedChequeSingleRecord_New(String accountNumber, String chequeNumber) throws Exception
	{
		final List<List<String>> strTranList = new ArrayList<List<String>>();
		List<List<String>> chequeDetails = new ArrayList<List<String>>();

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try
		{
			con = PoolBrokerService.getConnection();
			String query = "SELECT CHEQUE_NUMBER, PRODUCT_TYPE, DRAWEE_BANK, PRESENTER_BANK, DRAWEE_B_NAME, CHEQUE_CURRENCY, CHEQUE_AMOUNT, COLLECTION_TYPE, "
						 + " CHEQUE_DATE, CHEQUE_STATUS, '' as VALUE_DATE, CASH, TRANSACTION_NUMBER, REFRENCE_NUMBER, BATCH_NUMBER, SETTLEMENT_TYPE, ACCUONT_NUMBER, "
						 + "CONTINGENT_ACC, REMARK1, REMARK2 FROM GTP_CHEQUE_DATA WHERE ACCUONT_NUMBER = ? and CUSTOMER_NUMBER = ?";

			LOG.info(query);
			stmt = con.prepareStatement(query);
			 stmt.setString(1, accountNumber);
			 stmt.setString(2, chequeNumber);

			try
			{
				rs = stmt.executeQuery();
			}
			catch (Exception e)
			{
				LOG.error(e.toString());
			}

			while (rs.next())
			{
				List<String> chequerecord = new ArrayList<String>();
				chequerecord.add(1,rs.getString(1)); // CHEQUE_NUMBER
				chequerecord.add(2,rs.getString(1)); // PRODUCT_TYPE
				chequerecord.add(3,rs.getString(1)); // DRAWEE_BANK
				chequerecord.add(4,rs.getString(1)); // PRESENTER_BANK
				chequerecord.add(5,rs.getString(1)); // DRAWEE_B_NAME
				chequerecord.add(6,rs.getString(1)); // CHEQUE_CURRENCY
				chequerecord.add(7,rs.getString(1)); // CHEQUE_AMOUNT
				chequerecord.add(8,rs.getString(1)); // COLLECTION_TYPE
				chequerecord.add(2,convertyyyyMMddToddMMyyyy(rs.getString(2))); // CHEQUE_DATE
				chequerecord.add(10,rs.getString(1)); // CHEQUE_STATUS
				chequerecord.add(11,rs.getString(1)); // VALUE_DATE
				chequerecord.add(12,rs.getString(1)); // CASH
				chequerecord.add(13,rs.getString(5)); // TRANSACTION_NUMBER
				chequerecord.add(14,rs.getString(6)); // REFRENCE_NUMBER
				chequerecord.add(15,rs.getString(8)); // BATCH_NUMBER
				chequerecord.add(16,rs.getString(7)); // SETTLEMENT_TYPE
				chequerecord.add(17,rs.getString(10)); // ACCUONT_NUMBER
				chequerecord.add(18,rs.getString(11)); // CONTINGENT_ACC
				chequerecord.add(19,rs.getString(11)); // REMARK1
				chequerecord.add(20,rs.getString(11)); // REMARK2

				chequeDetails.add(new ArrayList<String>(chequerecord));
			}

		}
		catch (Exception exception)
		{
			GTPException.log("Error in NewgetPostDatedChequeSingleRecord_New", exception);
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
		if (chequeDetails != null)
		{
			strTranList.addAll(chequeDetails);
		}
		return strTranList;
	}

}