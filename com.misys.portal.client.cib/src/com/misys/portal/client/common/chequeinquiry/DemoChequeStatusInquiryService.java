package com.misys.portal.client.common.chequeinquiry;

import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;

import org.apache.axis2.AxisFault;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.Turbine;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineBaseService;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONObject;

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
import com.misys.portal.common.chequeinquiry.ChequeStatusInquiryService;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * Cheque Status Inquiry service.<br>
 * Provide status on the cheque
 * Demo Cheque status inquiry service
 */
public class DemoChequeStatusInquiryService extends TurbineBaseService implements
		ChequeStatusInquiryService
 {

	private static final String CHEQUE_TYPE = "cheque_type";

	private static final String CHECK_STATUS = "CheckStatus";

	private static final String ENTITY2 = "entity";

	private static final String CHEQUE_NO = "cheque_no";

	private static final Logger LOG = LoggerFactory.getLogger(DemoChequeStatusInquiryService.class);
	
	private static final String FILE_URL = "/cash/dummychequestatus.xml";
	
	private static final String NULL = "NULL";

	private static final String PRINT_CHEQUE = "PRINT_CHEQUE";

	private static final String CURRENCY_CHEQUE = "CURRENCY_CHEQUE";

	private static final String IMMEDIATE_CHEQUE = "IMMEDIATE_CHEQUE";

	private static final String RETURN_CHEQUE = "RETURN_CHEQUE";

	private static final String CHQ_AMOUNT = "CHQ_AMOUNT";

	private static final String ACCOUNT_NO = "ACCOUNT_NO";

	private static final String CHEQUE_STATUS = "CHEQUE_STATUS";

	private static final String MAT_DATE = "MAT_DATE";

	private static final String TRANS_DATE = "TRANS_DATE";

	private static final String CHQ_DATE = "CHQ_DATE";

	private static final String CHEQUE_NUMBER = "CHEQUE_NUMBER";

	private static final String POST_DATED = "01";
	
	private static final String COLLECTED = "03";
	
	private static final String UNDER_COLLECTION = "02";
	
	

	private static final String URL_STRING = JetspeedResources.getString("cheque.webservice.url");
	
	private String getChequeType(String ChequeType){
		String name = null;
		if(ChequeType.equals(UNDER_COLLECTION)){
			name = "Under Collection";
		}else if(ChequeType.equals(COLLECTED)){
			name = "Collected";
		}else if(ChequeType.equals(COLLECTED)){
			name = "Collected";
		}
		
		return name;
	}

	public JSONObject getChqstatus(RunData data) throws Exception {
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		Timestamp transDate = Utils.getUserDate(user.getTimeZone());
		String dateToValue = ConvertTools.timestampToDateString(transDate, language);
			BigDecimal chqNumFrom = new BigDecimal(data.getParameters().getString("chqNumFrom"));
		BigDecimal chqNumTo = new BigDecimal(data.getParameters().getString("chqNumTo"));
		String accountNumber = data.getParameters().getString("acctNumber");
		String chqType = data.getParameters().getString("chqType");

		
		JSONArray result = new JSONArray();
		JSONObject chqstatusJson = new JSONObject();
		ESBChequeProcessing11 chqstub = null;
		if (chqstub == null)
		{
				try
			{

				chqstub = new ESBChequeProcessing11(URL_STRING);
			}
			catch (AxisFault e)
			{
				LOG.error("FK Cheque Inquiry Stub ERROR = " + e.toString());
			}
			chqstub._getServiceClient()
					.getOptions()
					.setTimeOutInMilliSeconds(
							(Turbine.getConfiguration().getInt("ws.client.timeout.inseconds", 60) * 1000));
		}
		
		
		if(chqType.equals(COLLECTED) || chqType.equals(UNDER_COLLECTION)){			 
					
//			Init Request 
			com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationRequestDocument chqRequestDoc = com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationRequestDocument.Factory.newInstance();	
//			accountNumber = "100007241636";
			
//			Init Response Document
			com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseDocument chqResponseDoc = null;
//			Init Response Type
			com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType chqResponseType = null;
			
//			Init Request
			com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType chqReqType = com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType.Factory.newInstance();
			chqReqType.setAcctNum(accountNumber);
			chqReqType.setChkStatus(getChequeType(chqType));
			
			String partyIdent = retrieveBo_Customer_No(accountNumber);
//			String partyIdent = "1000000046";
			chqReqType.setPartyIdent(partyIdent);			
			chqRequestDoc.setRetrieveChequeProcessingOperationRequest(chqReqType);
			
			//Init Header Request
			com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();			
			WebServiceUtil.fillMsgHeader(msgHdr);
			
			try
			{
				
				LOG.info("FK Cheque Inquiry Header"+msgHdr.toString());
				LOG.info("FK Cheque Inquiry Doc"+chqRequestDoc.toString());
				try
				{
					chqResponseDoc = chqstub.chequeprocessing(chqRequestDoc, msgHdr);
				}
				catch (RemoteException e)
				{
					LOG.info(e.toString());
				}
				
				
				chqResponseType = chqResponseDoc.getRetrieveChequeProcessingOperationResponse();
							
				ChequesListType chequeList =  chqResponseType.getChequesList();
				ChequeInfoDetailsType[] chequeInfoDetails = chequeList.getChequeInfoDetailsArray();
			JSONObject accObj = new JSONObject();
			
				int test = chequeInfoDetails.length;
				for(int i = 0; i < chequeInfoDetails.length;i++){
					accObj = new JSONObject();
					BigDecimal chequeNumber = new BigDecimal(chequeInfoDetails[i].getChkNum());
					ChkCreditorDataType creditorData = chequeInfoDetails[i].getCreditorData();
					PmtAcctInfoType accountInformation = creditorData.getAcctInfo();
					String chqAccountNumber = accountInformation.getAcctNum();
					CurAmtType chqAmountType = chequeInfoDetails[i].getCurAmt();
					BigDecimal chequeAmout = chqAmountType.getAmt();
					CurrencyType chequeCurrencyType = chqAmountType.getCurCode();
					String chequeCurrency = chequeCurrencyType.getCurCodeValue();
					Boolean returnCheque = chequeInfoDetails[i].getReturnedChk();
					String returnChequeFlag = null; 
					if(returnCheque){
						returnChequeFlag = "Y";
					}else{
						returnChequeFlag = "N";
					}
					Boolean immediateCheque = chequeInfoDetails[i].getImmediate();
					String immediateChequeFlag = null; 
					if(immediateCheque){
						immediateChequeFlag = "Y";
					}else{
						immediateChequeFlag = "N";
					}
					
					
					if(chequeNumber.compareTo(chqNumTo) == chequeNumber.compareTo(chqNumFrom)){
						
						accObj.put(CHEQUE_NUMBER,chequeNumber.toString());
						accObj.put(CHQ_DATE,chequeInfoDetails[i].getOrigDt());
						accObj.put(TRANS_DATE, chequeInfoDetails[i].getInputDt());			
						accObj.put(MAT_DATE, chequeInfoDetails[i].getDueDt());
						accObj.put(CHEQUE_STATUS, getChequeType(chqType));
						accObj.put(ACCOUNT_NO, chqAccountNumber);
						accObj.put(CHQ_AMOUNT, chequeAmout.toString());
						accObj.put(RETURN_CHEQUE, returnChequeFlag);
						accObj.put(IMMEDIATE_CHEQUE, immediateChequeFlag);
						accObj.put(CURRENCY_CHEQUE, chequeCurrency);
						accObj.put(PRINT_CHEQUE,NULL);
						result.put(accObj);
						
					}
				}
				
			}
			catch (Exception e)
			{	
			LOG.error("FK Error Cheque Inquiry ="+e.toString());
			}
			
			
			
			
		}else if(chqType.equals(POST_DATED)){									
			Connection con = null;
			Statement stmt = null;
			ResultSet rset = null;
					
			StringBuilder query = new StringBuilder();
			
			query.append("SELECT * FROM GTP_CHEQUE_DATA WHERE CHEQUE_NUMBER <= "+chqNumTo+" AND CHEQUE_NUMBER >= "+chqNumFrom);
			query.append(" AND ACCUONT_NUMBER = "+accountNumber);		
			
			
			try
			{
				con = PoolBrokerService.getConnection();
			}
			catch (Exception e)
			{
					LOG.error("Cheque Inquiry Select Query Error = "+e.toString());
			}
			stmt = con.createStatement(
					ResultSet.TYPE_SCROLL_INSENSITIVE,
						ResultSet.CONCUR_READ_ONLY);
			rset = stmt.executeQuery(query.toString());
			

			while(rset.next())
			{
				JSONObject accObj = new JSONObject();
							
				accObj.put(CHEQUE_NUMBER,rset.getString(10));
				accObj.put(CHQ_DATE,rset.getString(6));
				accObj.put(TRANS_DATE, rset.getString(5));			
				accObj.put(MAT_DATE, rset.getString(17));
				accObj.put(CHEQUE_STATUS, rset.getString(16));
				accObj.put(ACCOUNT_NO, rset.getString(28));
				accObj.put(CHQ_AMOUNT, rset.getString(7));
				accObj.put(RETURN_CHEQUE, NULL);
				accObj.put(IMMEDIATE_CHEQUE, NULL);
				accObj.put(CURRENCY_CHEQUE, rset.getString(9));
				accObj.put(PRINT_CHEQUE,NULL);

			result.put(accObj);
			}
		}
		chqstatusJson.put("items", result);

		return chqstatusJson;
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
			stmt = con.prepareStatement("select a.account_id from "
					+ TechnicalResourceProvider.TABLE_ACCOUNT
						+ " a join "
						+ TechnicalResourceProvider.TABLE_ENTITY_ACCOUNT
						+ " ea on ea.account_id = a.account_id join "
						+ TechnicalResourceProvider.TABLE_ENTITY
						+ " e on e.entity_id = ea.entity_id where a.account_no = ?");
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
			Utils.closeResources(con, stmt, rs);
		}
	}

	public static JSONObject getChqstatusListdef(RunData data, String xmlFileData) throws Exception {
		String fileContent = "";
		String[] chqNoArray = null;
		String chqNumFrom = data.getParameters().getString("cheque_no@from");
		String chqNo = data.getParameters().getString("cheque_no");
		String chqNumbers = data.getParameters().getString("cheque_no@multiple");
		if (chqNumbers != null) {
			chqNoArray = chqNumbers.split("[\\|\\s]+");
		}
		LOG.info("Cheque Number From filter -> {}", chqNumFrom);
		Integer checkFrom = null;
		Integer chqNumber = null;
		if (chqNumFrom != null && !chqNumFrom.isEmpty()) {
			checkFrom = Integer.parseInt(chqNumFrom);
		}
		if (chqNo != null && !chqNo.isEmpty()) {
			chqNumber = Integer.parseInt(chqNo);
		}
		String chqNumTo = data.getParameters().getString("cheque_no@to");
		LOG.info("Cheque Number To filter -> {}", chqNumTo);
		Integer checkTo = null;
		if (chqNumTo != null && !chqNumTo.isEmpty()) {
			checkTo = Integer.parseInt(chqNumTo);
		}
		String accountNo = StringUtils.isNotBlank(data.getParameters().getString(ACCOUNT_NO))
				? data.getParameters().getString(ACCOUNT_NO)
				: "";
		LOG.info("Account Number filter -> {} ", chqNumTo);
		String entity = StringUtils.isNotBlank(data.getParameters().getString(ENTITY2))
				? data.getParameters().getString(ENTITY2)
				: "";
		LOG.info("Entity filter -> {} ", entity);
		String chequeType = StringUtils.isNotBlank(data.getParameters().getString(CHEQUE_TYPE))
				? data.getParameters().getString(CHEQUE_TYPE)
				: "";
		LOG.info("Cheque Type filter -> {} ", chequeType);
		InputStream fis = DemoChequeStatusInquiryService.class.getResourceAsStream(FILE_URL);
		try {
			if (fis != null && xmlFileData == null) {
				fileContent = IOUtils.toString(fis, StandardCharsets.UTF_8);
			} else if (xmlFileData != null && !xmlFileData.isEmpty()) {
				fileContent = xmlFileData;
			}
		} catch (IOException e) {
			LOG.error("Error in reading chequestatus.xml", e);
		} finally {
			try {
				IOUtils.close(fis);
			} catch (IOException e) {
				LOG.error("Error in closing InputStream", e);
			}
		}

		JSONObject fileResponse = XML.toJSONObject(fileContent);
		JSONArray records = fileResponse.getJSONObject(CHECK_STATUS).getJSONArray("cheque");
		JSONArray jSONArray = new JSONArray();
		JSONObject response = new JSONObject();
		if (checkFrom != null && checkTo != null && accountNo != null && entity.isEmpty()) {
			filterChequeNoRange(checkFrom, checkTo, accountNo, records, jSONArray);
		}
		if (chqNumber != null && accountNo != null && entity.isEmpty()) {
			filterChequeNumber(chqNumber, accountNo, records, jSONArray);
		}
		if (chqNoArray != null && chqNoArray.length >= 1 && accountNo != null && entity.isEmpty()) {
			filterChequeNumberSequence(accountNo, chqNoArray, records, jSONArray);
		}
		if (checkFrom != null && checkTo != null && accountNo != null && entity != null) {
			filterChequeNoRangeWithEntity(checkFrom, checkTo, accountNo, entity, records, jSONArray);
		}
		if (chqNumber != null && accountNo != null && entity != null) {
			filterChequeNumberWithEntity(chqNumber, accountNo, entity, records, jSONArray);
		}
		if (chqNoArray != null && chqNoArray.length >= 1 && accountNo != null) {
			filterChequeNumberSequenceWithEntity(accountNo, chqNoArray, entity, records, jSONArray);
		}
		if (accountNo != null && entity != null && chequeType != null && StringUtils.isNotEmpty(chequeType)) {
			jSONArray = filterEntityAccNoAndAccType(accountNo, entity, chequeType, jSONArray);
		}
		response.put(CHECK_STATUS, new JSONObject());
		response.getJSONObject(CHECK_STATUS).put("cheque", jSONArray);
		return response;
	}
	
	private static void filterChequeNumberSequenceWithEntity(String accountNo, String[] chqNoArray, String entity, JSONArray records,
			JSONArray jSONArray) {
		boolean flag;
		for (int j = 0; j < chqNoArray.length; j++) {
			for (int i = 0; i < records.length(); i++) {
				flag = false;
				JSONObject jsonObj = (JSONObject) records.get(i);
				if (chqNoArray[j] != null) {
					int chqNo = Integer.parseInt(chqNoArray[j]) ;
					if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) == chqNo) {
						if (jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo)
								&& jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
							flag = true;
						}
					}
				}
				if (flag) {
					jSONArray.put(jsonObj);
				}
			}
	}
	}
	
	private static void filterChequeNumberSequence(String accountNo, String[] chqNoArray, JSONArray records,
			JSONArray jSONArray) {
		boolean flag;
		for (int j = 0; j < chqNoArray.length; j++) {
			for (int i = 0; i < records.length(); i++) {
				flag = false;
				JSONObject jsonObj = (JSONObject) records.get(i);
				if (chqNoArray[j] != null) {
					int chqNo = Integer.parseInt(chqNoArray[j]) ;
					if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) == chqNo) {
						if (jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo)) {
							flag = true;
						}
					}
				}
				if (flag) {
					jSONArray.put(jsonObj);
				}
			}
	}
	}
	
	private static void filterChequeNumber(Integer checkNumber, String accountNo, JSONArray records,
			JSONArray jSONArray) {
		boolean flag;
		for (int i = 0; i < records.length(); i++) {
			flag = false;
			JSONObject jsonObj = (JSONObject) records.get(i);
			if (checkNumber != null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) == checkNumber) {
					if (jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo)) {
						flag = true;
					}
				}
			}
			if (flag) {
				jSONArray.put(jsonObj);
			}
		}
	}
	
	private static void filterChequeNumberWithEntity(Integer checkNumber, String accountNo, String entity, JSONArray records,
			JSONArray jSONArray) {
		boolean flag;
		for (int i = 0; i < records.length(); i++) {
			flag = false;
			JSONObject jsonObj = (JSONObject) records.get(i);
			if (checkNumber != null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) == checkNumber) {
					if (jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo) &&
							jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
						flag = true;
					}
				}
			}
			if (flag) {
				jSONArray.put(jsonObj);
			}
		}
	}

	private static void filterChequeNoRange(Integer checkFrom, Integer checkTo, String accountNo, JSONArray records,
			JSONArray jSONArray) {
		boolean flag;
		for (int i = 0; i < records.length(); i++) {
			flag = false;
			JSONObject jsonObj = (JSONObject) records.get(i);
			if (checkFrom != null && checkTo != null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) >= checkFrom
						&& Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) <= checkTo &&
						(jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo))) {
					flag = true;
				}
			} else if (checkFrom != null && checkTo == null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) >= checkFrom &&
						(jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo))) {
					flag = true;
				}
			} else if (checkTo != null && checkFrom == null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) <= checkTo &&
						(jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo))) {
					flag = true;
				}
			}

			if (flag) {
				jSONArray.put(jsonObj);
			}
		}
	}

	private static void filterChequeNoRangeWithEntity(Integer checkFrom, Integer checkTo, String accountNo, String entity, JSONArray records,
			JSONArray jSONArray) {
		boolean flag;
		for (int i = 0; i < records.length(); i++) {
			flag = false;
			JSONObject jsonObj = (JSONObject) records.get(i);
			if (checkFrom != null && checkTo != null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) >= checkFrom
						&& Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) <= checkTo &&
						(jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo))
						&& jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
					flag = true;
				}
			} else if (checkFrom != null && checkTo == null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) >= checkFrom &&
						(jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo))
						&& jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
					flag = true;
				}
			} else if (checkTo != null && checkFrom == null) {
				if (jsonObj.has(CHEQUE_NO) && Integer.parseInt(jsonObj.get(CHEQUE_NO).toString()) <= checkTo &&
						(jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo))
						&& jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
					flag = true;
				}
			}

			if (flag) {
				jSONArray.put(jsonObj);
			}
		}
	}

	private static JSONArray filterEntityAccNoAndAccType(String accountNo, String entity, String chequeType,
			JSONArray jSONArray) {
		JSONArray jSONArrayUpdated = new JSONArray();
		boolean flag1;
		for (int i = 0; i < jSONArray.length(); i++) {
			flag1 = false;
			JSONObject jsonObj = (JSONObject) jSONArray.get(i);
			if (entity.isEmpty() && accountNo.isEmpty() && chequeType.isEmpty()) {
				flag1 = true;
			}
			if (!entity.isEmpty() && !accountNo.isEmpty() && !chequeType.isEmpty()) {
				if (jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity) && jsonObj.has(ACCOUNT_NO)
						&& jsonObj.get(ACCOUNT_NO).toString().equals(accountNo) && jsonObj.has(CHEQUE_TYPE)
						&& jsonObj.get(CHEQUE_TYPE).equals(chequeType)) {
					flag1 = true;
				}
			}
			if (!accountNo.isEmpty() && entity.isEmpty() && chequeType.isEmpty()) {
				if (jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo)) {
					flag1 = true;
				}
			}
			flag1 = filterData(accountNo, entity, chequeType, flag1, jsonObj);
			

			if (flag1) {
				jSONArrayUpdated.put(jsonObj);
			}
		}
		return jSONArrayUpdated;
	}

	private static boolean filterData(String accountNo, String entity, String chequeType, boolean flag1,
			JSONObject jsonObj) {
		boolean tempFlag = flag1;
		if (!chequeType.isEmpty() && entity.isEmpty() && accountNo.isEmpty()) {
			if (jsonObj.has(CHEQUE_TYPE) && jsonObj.get(CHEQUE_TYPE).equals(chequeType)) {
				tempFlag = true;
			}
		}

		if (!entity.isEmpty() && chequeType.isEmpty() && accountNo.isEmpty()) {
			if (jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
				tempFlag = true;
			}
		}

		if (!accountNo.isEmpty() && !entity.isEmpty() && chequeType.isEmpty()) {
			if (jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo)
					&& jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
				tempFlag = true;
			}
		}
		
		if (!chequeType.isEmpty()  && !entity.isEmpty() && accountNo.isEmpty()) {
			if (jsonObj.has(CHEQUE_TYPE) && jsonObj.get(CHEQUE_TYPE).equals(chequeType)
					&& jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
				tempFlag = true;
			}
		}
		
		if (!chequeType.isEmpty()  && !accountNo.isEmpty() && entity.isEmpty()) {
			if (jsonObj.has(ACCOUNT_NO) && jsonObj.get(ACCOUNT_NO).toString().equals(accountNo)
					&& jsonObj.has(ENTITY2) && jsonObj.get(ENTITY2).toString().equals(entity)) {
				tempFlag = true;
			}
		}
		return tempFlag;
	}

}
