package com.misys.portal.cib.common.actions;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.StringTokenizer;

import org.apache.axis2.AxisFault;
import org.apache.commons.lang.time.DateUtils;
import org.apache.turbine.Turbine;
import com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument;
import com.cibeg.www.esb.common.v1_0.header.ServiceIdentType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes;
import com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes;
import com.cibeg.www.esb.financial.objects.v5_0.funds.FundsInfoDetailsType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType;
import com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType;
import com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType;
import com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType;
import com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType;
import com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType;
import com.cibeg.www.esb.financial.objects.v5_5.funds.impl.RetrievePartyFundsFulfilmentRequestTypeImpl;
import com.cibeg.www.esb.financial.objects.v5_5.transactions.MutualFundTransactionType;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument;
import com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument;
import com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentRedemptionRequestDocument;
import com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentRedemptionResponseDocument;
import com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument;
import com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionResponseDocument;
import com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentRequestDocument;
import com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument;
import com.cibeg.www.esb.financial.services.v5_5.positionkeeping.MutualFundSelKeysType;
import com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestDocument;
import com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType;
import com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrativeStub;
import com.cibeg.www.mutualfundsfulfilment.ESB_FundsFulfilmentStub;
import com.cibeg.www.positionkeeping.ESB_PositionKeepingStub;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cib.common.utility.ESBFundAdmin11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.cib.report.processor.cc.CreditCardMovementWebService;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.Log;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.util.db.adapter.DBAdapter;

import java.util.Date;

import org.apache.turbine.util.RunData;
import org.apache.xmlbeans.XmlObject;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MFCommonFunctions {

	private static final Logger LOG = LoggerFactory.getLogger(MFCommonFunctions.class);
			
	public String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
	public String strServiceID = Turbine.getConfiguration().getString("MF_SERVICE_ID");
	public String strServiceProvider = Turbine.getConfiguration().getString("MF_SERVICE_PROVIDER");
	public	String strChannelID = Turbine.getConfiguration().getString("MF_CHANNEL_ID");
	public String strConsumerID = Turbine.getConfiguration().getString("MF_CONSUMER_ID");
	public String strRqMode=Turbine.getConfiguration().getString("MF_WEB_REQ_MODE");
	public String strOp = Turbine.getConfiguration().getString("MF_WEB_OPE_MODE");
	String strLang=Turbine.getConfiguration().getString("MF_WEB_LANGUAGE");
	public String isRetry = Turbine.getConfiguration().getString("MF_WEB_RETRY");
	public boolean blnRetry=false;
	public String applyRetry = Turbine.getConfiguration().getString("MF_WEB_APPLY_RETRY");
	public boolean blnapplyRetry=false;
	public String RetryCount = Turbine.getConfiguration().getString("MF_WEB_RETRY_COUNT");
	public ServiceIdentType sit =ServiceIdentType.Factory.newInstance() ;
	private static final String REGISTRATION_RESPONSE="0000";
	private static final String SUCCESS_RESPONSE = "0000"; 
	private static final String REQUEST_MODE_SYNC = "SYNC";
	public String strURLAdmin =Turbine.getConfiguration().getString("WS_SERVICE_ADMIN_URL"); 
	public String strURLFulfilment =Turbine.getConfiguration().getString("WS_SERVICE_FULFIMENT_URL");

	private static final String URL_STRING = JetspeedResources.getString("ccmovment.webservice.url");
	
	
	private static final String MF_FUND_LIST_WS_CALL = "mutual.fund.list.ws.call";

	private static final String MF_FUND_LIST_ID = "mutual.fund.list.id";

	private static final String MF_FUND_LIST_NAME = "mutual.fund.list.title";

	boolean WebServiceCall = Turbine.getConfiguration().getBoolean(MF_FUND_LIST_WS_CALL);

	public List getCustomerList(RunData data)
	{
		Timestamp currentDate = new Timestamp(System.currentTimeMillis());		
		LOG.info( "getCustomerList Function Initiated" + currentDate );
		GTPUser user = (GTPUser) data.getUser();
		String intCompanyId = String.valueOf(user.getCompanyId());
		String ENTITY_ABV_NAME = data.getParameters().getString("entity_abbv_name");
		String UserId = String.valueOf(user.getId());
		String[] args = null;
		
		String strCustList=null;
		Connection con = null;
		PreparedStatement pstmt;
		String strSelectSQL = "";
		List<String> custreferences = new ArrayList();
		try {			
			if(ENTITY_ABV_NAME != null && !ENTITY_ABV_NAME.equals("*"))
			{
				if(!ENTITY_ABV_NAME.equals(""))
				{
					strSelectSQL= "SELECT DISTINCT(CR.REFERENCE) as REFERENCE FROM GTP_CUSTOMER_REFERENCE CR INNER JOIN GTP_ENTITY_REFERENCE ER ON CR.REFERENCE = ER.REFERENCE INNER JOIN GTP_ENTITY E ON E.ENTITY_ID = ER.ENTITY_ID INNER JOIN GTP_USER_ENTITY UE ON E.ENTITY_ID = UE.ENTITY_ID WHERE CR.CUSTOMER_ID = ? AND E.ABBV_NAME = ? And UE.USER_ID = ?";
					args= new String[3];
					args[0] = intCompanyId;
					args[1] = ENTITY_ABV_NAME;
					args[2] = UserId;
				}
				else
				{
					if(Utils.getUserEntities(data).size()>0)
					{
						strSelectSQL= "SELECT DISTINCT(CR.REFERENCE) as REFERENCE FROM GTP_CUSTOMER_REFERENCE CR INNER JOIN GTP_ENTITY_REFERENCE ER ON CR.REFERENCE = ER.REFERENCE INNER JOIN GTP_ENTITY E ON E.ENTITY_ID = ER.ENTITY_ID INNER JOIN GTP_USER_ENTITY UE ON E.ENTITY_ID = UE.ENTITY_ID WHERE CR.CUSTOMER_ID = ? And UE.USER_ID = ?";
						args= new String[2];
						args[0] = intCompanyId;
						args[1] = UserId;
						
					}
					else
					{
						strSelectSQL= "SELECT DISTINCT(REFERENCE) as REFERENCE from GTP_CUSTOMER_REFERENCE WHERE CUSTOMER_ID = ?";
						args= new String[1];
						args[0] = intCompanyId;
					}
				}
			}
			else
			{
				if(Utils.getUserEntities(data).size()>0)
				{
					strSelectSQL= "SELECT DISTINCT(CR.REFERENCE) as REFERENCE FROM GTP_CUSTOMER_REFERENCE CR INNER JOIN GTP_ENTITY_REFERENCE ER ON CR.REFERENCE = ER.REFERENCE INNER JOIN GTP_ENTITY E ON E.ENTITY_ID = ER.ENTITY_ID INNER JOIN GTP_USER_ENTITY UE ON E.ENTITY_ID = UE.ENTITY_ID WHERE CR.CUSTOMER_ID = ? And UE.USER_ID = ?";
					args= new String[2];
					args[0] = intCompanyId;
					args[1] = UserId;
					
				}
				else
				{
					strSelectSQL= "SELECT DISTINCT(REFERENCE) as REFERENCE from GTP_CUSTOMER_REFERENCE WHERE CUSTOMER_ID = ?";
					args= new String[1];
					args[0] = intCompanyId;
				}
			}

			con = PoolBrokerService.getConnection();
			pstmt = con.prepareStatement(strSelectSQL.toString());
			if(args.length == 1)
			{
				pstmt.setInt(1, Integer.parseInt(args[0]));
			}
			else if(args.length == 2)
			{
				pstmt.setInt(1, Integer.parseInt(args[0]));
				pstmt.setString(2, args[1]);
			}
			else if(args.length == 3)
			{
				pstmt.setInt(1, Integer.parseInt(args[0]));
				pstmt.setString(2, args[1]);
				pstmt.setString(3, args[2]);
			}

			ResultSet rset = pstmt.executeQuery();
			while (rset.next())
			{
				custreferences.add(rset.getString(1));	
			}
			PoolBrokerService.releaseConnection((Connection)con);
		} 
		
		catch (Exception e) {	
		Log.error(MFCommonFunctions.class,e.getMessage());
		}
		LOG.info( "getCustomerList Function Return the Result the Record Count is " +  custreferences.size() );
		return custreferences;
		
	}
	public CReturnVal getFundWorkingDay(String strFundType,String bs, String strlang) throws Exception
	{
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
		Log.info(MFCommonFunctions.class , "getFundWorkingDay Function Called");
		}
		boolean blnres = false;
		CReturnVal crv = new CReturnVal();		
		ValidateMutualFundWorkingDayAdministrativeRequestDocument fundRequestDoc =ValidateMutualFundWorkingDayAdministrativeRequestDocument.Factory.newInstance();
		ValidateMutualFundWorkingDayAdministrativeResponseDocument fundResponseDoc = ValidateMutualFundWorkingDayAdministrativeResponseDocument.Factory.newInstance();
		MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdrDoc);
		FundWorkingDayReqTypes wdreqTypes = FundWorkingDayReqTypes.Factory.newInstance();
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info( "Fund Type is " + strFundType);
		}
		if(bs.equals("BUY")){
			wdreqTypes.setTrnType("B");	
		}else{
			wdreqTypes.setTrnType("S");
		}
		wdreqTypes.setFundCode(strFundType);
		
		ESBFundAdmin11 mfstub=null;
		try {
			mfstub = new ESBFundAdmin11(strURLAdmin);
			try {
				
				fundRequestDoc.setValidateMutualFundWorkingDayAdministrativeRequest(wdreqTypes);
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("GetFundWorkingDay Header\n" + msgHdrDoc.toString());
					LOG.info(fundRequestDoc.toString()+"\n");
				}
//				mfstub. ._getServiceClient().getOptions().setProperty(org.apache.axis2.Constants.Configuration., Boolean.TRUE);
				fundResponseDoc= mfstub.validatemutualfundworkingdayadminstrative(fundRequestDoc, msgHdrDoc);
				FundWorkingDayRsTypes fundResponse = fundResponseDoc.getValidateMutualFundWorkingDayAdministrativeResponse();
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("GetFundWorkingDay - Reponse Value " + fundResponse.getIsWorking() );
				}
				if (fundResponse.getIsWorking() == true)
				{
					if (LogInfoFlag.equalsIgnoreCase("1")){
						LOG.info("GetFundWorkingDay - True Reponse " + fundResponse.getIsWorking() );	
					}
					crv.setReturnVal("true");
				}
				else
				{
					if (LogInfoFlag.equalsIgnoreCase("1")){
						LOG.info("GetFundWorkingDay - Else Condition " + fundResponse.getIsWorking() );
					}
					crv.setReturnVal("false");
				}
				
			} 
			catch (RemoteException e) {
				crv.setErrorMessage(e.getMessage());
				LOG.error("Remote exception" + e.getMessage());				
							
				throw new Exception("Remote Exception");
			}
		} catch (AxisFault e) {
			crv.setErrorMessage(e.getMessage());	
			LOG.error("Axis Fault GetFundWorkingDay" +  e.getMessage());
			throw new Exception("Axis Fault Exception");				
		}
		catch (NoClassDefFoundError er)
		{
			crv.setErrorMessage(er.getMessage());
			LOG.info("ClassdefFoundError GetFundWorkingDay" + er.getMessage());
			throw new Exception("Exception GetFundWorkingDay");
		}
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("Function getFundWorkingDay Completed");
		}
		return crv;
	}
	public CReturnVal getFundNAV(String strFundType, String strlang) throws Exception
	{
		CReturnVal crv = new CReturnVal();
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info( "getFundNAV Function Called");
		}
		RetrieveMutualFundNavAdministrativeRequestDocument retriveNAVReq = RetrieveMutualFundNavAdministrativeRequestDocument.Factory.newInstance(); 
		RetrieveMutualFundNavAdministrativeResponseDocument retriveNAVRes= RetrieveMutualFundNavAdministrativeResponseDocument.Factory.newInstance(); 
		RetrieveMutualFundNavRqstType NAVReqType = RetrieveMutualFundNavRqstType.Factory.newInstance();
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("Fund Type is " + strFundType);
		}		
		
		Date date = new Date();
		String currentDt= new SimpleDateFormat("yyyy-MM-dd").format(date);
		DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		Calendar postedDt  = Calendar.getInstance();
		postedDt.setTime(df.parse(currentDt));
		postedDt.clear(Calendar.ZONE_OFFSET);

		NAVReqType.setFundCode(strFundType);
		NAVReqType.setPostedDt(postedDt);
		if (LogInfoFlag.equalsIgnoreCase("1")){
			Log.info(MFCommonFunctions.class , "Fund Request " + NAVReqType.toString());
			}
		ESB_FundsAdministrativeStub mfstub;
		try {
			mfstub = new ESB_FundsAdministrativeStub(strURLAdmin);
			retriveNAVReq.setRetrieveMutualFundNavAdministrativeRequest(NAVReqType);
			MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance() ;
			WebServiceUtil.fillMsgHeader(msgHdrDoc);
			try {
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("getFundNav - Header " + msgHdrDoc.toString());
					LOG.info("getFundNav - Body " + retriveNAVReq.toString());
				}
				retriveNAVRes=mfstub.retrievemutualfundnavadministrative(retriveNAVReq, msgHdrDoc);
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("getFundNav - RetrieveMutualFundNAVAdministrativeAdministraive on Response");
				}
				RetrieveMutualFundNavRespType NAVResType = retriveNAVRes.getRetrieveMutualFundNavAdministrativeResponse();
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("getFundNav - RetrieveMutualFundNAVResponseType -" + NAVResType.toString());
				}
				try
				{
					crv.setReturnVal(NAVResType.getNav().toString());	

				}
				catch (Exception e)
				{
					LOG.info( e.getMessage());
				}
				try
				{
					crv.returnval = NAVResType.getNav().toString();
				
				}
				catch (Exception e)
				{
					LOG.info(e.getMessage());
				}				
			} catch (RemoteException e) {
				crv.setErrorMessage(e.getMessage());
				LOG.info( e.getMessage());
				throw new Exception("Remote Exception");
			}
		} catch (AxisFault e) {
			crv.setErrorMessage(e.getMessage());
			LOG.info( e.getMessage());
			throw new Exception("Axis Fault Exception");			
		}
		catch (NoClassDefFoundError er)
		{
			crv.setErrorMessage(er.getMessage());
			LOG.info("ClassdefFoundError getFundNav" + er.getMessage());
			throw new Exception("Exception getFundNav");
		}
		return crv;
	}
	public CReturnVal getCustomerRegistrationStatus(String custRefID, String strlang) throws Exception
	{
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("getCustomerRegistrationStatus Function Initiated");
		}
		CReturnVal crv = new CReturnVal();
		CheckMutualFundRegisterationStatusAdministrativeRequestDocument regStatusReq = CheckMutualFundRegisterationStatusAdministrativeRequestDocument.Factory.newInstance();
		CheckMutualFundRegisterationStatusAdministrativeResponseDocument regStatusRes= CheckMutualFundRegisterationStatusAdministrativeResponseDocument.Factory.newInstance();  
		CheckFundRegStatusRqType regStatusTypeReq =CheckFundRegStatusRqType.Factory.newInstance();
		regStatusTypeReq.setPartyIdent(custRefID);
		ESB_FundsAdministrativeStub mfStub;
		try {
			mfStub = new ESB_FundsAdministrativeStub(strURLAdmin);
			regStatusReq.setCheckMutualFundRegisterationStatusAdministrativeRequest(regStatusTypeReq);
			MsgHdrDocument msgHdrDoc= MsgHdrDocument.Factory.newInstance();
			WebServiceUtil.fillMsgHeader(msgHdrDoc);
			if (LogInfoFlag.equalsIgnoreCase("1")){
				LOG.info("getCustomerRegistrationStatus - Header " + msgHdrDoc.toString());
			}
			try {
				crv.setReturnVal(custRefID);
				regStatusRes = mfStub.checkmutualfundregisterationstatusadminstrative(regStatusReq, msgHdrDoc);
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("getCustomerRegistrationStatus -  Checkmutualfundregistrationstatusadministrative");
				}
				CheckFundRegStatusResType RegStatusTypeRes =regStatusRes.getCheckMutualFundRegisterationStatusAdministrativeResponse();
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("getCustomerRegistrationStatus- Response Values" + RegStatusTypeRes.toString());
				}
				String regStatus = RegStatusTypeRes.getStatusRec().getStatusDesc();
				if (regStatus.equalsIgnoreCase(REGISTRATION_RESPONSE) && RegStatusTypeRes.getPartyIdent().toString() != null)
				{
					crv.setRetStaus(true);					
					if (LogInfoFlag.equalsIgnoreCase("1")){
						LOG.info("getCustomerRegistrationStatus Registration Status Response IF");
					}
				}
				else
				{
					crv.setRetStaus(false);
					if (LogInfoFlag.equalsIgnoreCase("1")){
						LOG.info("getCustomerRegistrationStatus- Registration Status Response ELSE");
					}
				}
				}
			catch (RemoteException e) {
				crv.setErrorMessage(e.getMessage());
				LOG.error("Remote Exception getCustomerRegistrationStatus" + e.getMessage());
				throw new Exception("Axis Fault Exception getCustomerRegistrationStatus");
			}
			} catch (AxisFault e) {
				crv.setErrorMessage(e.getMessage());
				LOG.error("Axis Fault Exception getCustomerRegistrationStatus" + e.getMessage());
				throw new Exception("Axis Fault Exception getCustomerRegistrationStatus");								
			}
		catch (NoClassDefFoundError er)
		{
			crv.setErrorMessage(er.getMessage());
			LOG.info("ClassdefFoundError getCustomerRegistrationStatus"+ er.getMessage());
			throw new Exception("Exception getCustomerRegistrationStatus");
		}
		return crv;
	}
	public CReturnVal getCustomerFundsInformation(String strCustRefId, String strFundCode,String strlang) throws Exception
	{
		CReturnVal fundInfo = new CReturnVal();
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("getCustomerFundsInformation Function Initiated");
		}
		try
		{
		ESB_FundsAdministrativeStub customerInfoStub = null;
		RetrieveMutualFundAdministrativeDetailsRqstType rpffreqType = RetrieveMutualFundAdministrativeDetailsRqstType.Factory.newInstance();
		RetrieveMutualFundDetailsAdministrativeRequestDocument rpffReq = RetrieveMutualFundDetailsAdministrativeRequestDocument.Factory.newInstance();
		//RetrievePartyFundsFulfilmentRequestDocument rpffReq = RetrievePartyFundsFulfilmentRequestDocument.Factory.newInstance();
		RetrievePartyFundsFulfilmentResponseDocument rpffRes = RetrievePartyFundsFulfilmentResponseDocument.Factory.newInstance();
		RetrieveMutualFundDetailsAdministrativeResponseDocument fidetails = RetrieveMutualFundDetailsAdministrativeResponseDocument.Factory.newInstance();
		RetrieveMutualFundAdministrativeDetailsRstType mfadtlResType = RetrieveMutualFundAdministrativeDetailsRstType.Factory.newInstance();
		CReturnVal crv = new CReturnVal();
		//rpffreqType.setPartyIdent(strCustRefId);
		rpffreqType.setFundCode(strFundCode);
		//rpffReq.setRetrieveMutualFundDetailsAdministrativeRequest();
		rpffReq.setRetrieveMutualFundDetailsAdministrativeRequest(rpffreqType);
		MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdrDoc);
						if (LogInfoFlag.equalsIgnoreCase("1")){
							LOG.info("getCustomerFundsInformation- Header " + msgHdrDoc.toString());
						}
						customerInfoStub = new ESB_FundsAdministrativeStub(strURLAdmin); 
				fidetails= customerInfoStub.retrievemutualfunddetailsadministrative(rpffReq, msgHdrDoc);
			mfadtlResType= fidetails.getRetrieveMutualFundDetailsAdministrativeResponse();
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("getCustomerFundsInformation- RetrieveMutualFundDetaolsAdministrative- " + fidetails.toString());
			}				
			MutualFundDetailsListType mfdlt = MutualFundDetailsListType.Factory.newInstance();
			mfdlt = mfadtlResType.getFundList();			
			String minUnits = null;			 
			minUnits = mfdlt.getFundDetailsArray(0).getMinUnits();
			fundInfo.setReturnVal(minUnits);
			fundInfo.setErrorMessage(null);
		}catch (AxisFault e) {
			LOG.info("Failed to get Units Hold, Axis Exception :" + e.toString());			
			throw new Exception("Failed to Get Units Hold, Axis Exception ");	
		} catch (RemoteException e) {
			LOG.info("Failed to get Units Hold - Remote Exception" + e.getMessage());
			fundInfo.setErrorMessage(e.getMessage());
			throw new Exception("Failed to get Units Hold, Remote Exception ");
			}
			catch (Exception e) {
				LOG.info( "Failed to call the Webservice :" + e.toString());						
				throw new Exception("Failed to get the Units Hold - Some unknow exception happened ");
			}
		catch (NoClassDefFoundError er)
		{
			LOG.info( "ClassdefFoundError getCustomerFundsInformation"+ er.getMessage());
			throw new Exception("Exception getFundNav");
		}
		return fundInfo;
	}
	public CReturnVal SellMFTransaction(TransactionProductFile tpFile) throws Exception
	{
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("SellMFTransaction Function Initiated");
		}
		FundTransferFile theFile = (FundTransferFile) tpFile; 
		BigDecimal dnetBal;
		BigDecimal iUnits=null;
		BigDecimal dUnitPrice=null;
		CReturnVal crv = new CReturnVal();
		ExecuteFundsFulfillmentRedemptionRequestDocument ffrReq= ExecuteFundsFulfillmentRedemptionRequestDocument.Factory.newInstance();
		ExecuteFundsFulfillmentRedemptionResponseDocument ffrRes = ExecuteFundsFulfillmentRedemptionResponseDocument.Factory.newInstance();
		FundOrderInfoType foit = FundOrderInfoType.Factory.newInstance();
		FundOrderResponseType fort = FundOrderResponseType.Factory.newInstance();
		foit.setPartyIdent(theFile.getFundTransfer().getCust_ref_id().getStringValue());
		foit.setAcctNum(theFile.getAccount().getValue());
		foit.setAcctType("3");
		foit.setFundCode(theFile.getFundTransfer().getObjectData().getField("fund_mf").getStringValue());
		//foit.setFundType("O"); //Fund Type is O-for Online, F-Future, H-Hamaya
		foit.setFundType(GetFundType(theFile.getFundTransfer().getObjectData().getField("fund_mf").getStringValue()));
		foit.setNumUnits(theFile.getFundTransfer().getObjectData().getField("total_number").getStringValue());
		iUnits = new BigDecimal(theFile.getFundTransfer().getObjectData().getField("total_number").getValue().toString());
		dUnitPrice= new BigDecimal(theFile.getFundTransfer().getObjectData().getField("unit_price").getValue().toString());
		dnetBal = iUnits.multiply(dUnitPrice);
		
		foit.setNetBal(dnetBal);
		foit.setAcctType("3");
		ffrReq.setExecuteFundsFulfillmentRedemptionRequest(foit);
		ESB_FundsFulfilmentStub mfStub = null;
		try {
			 mfStub = new ESB_FundsFulfilmentStub(strURLFulfilment);
			 MsgHdrDocument msgHdrDoc =MsgHdrDocument.Factory.newInstance();
			 WebServiceUtil.fillMsgHeader(msgHdrDoc);
				try
				{
					LOG.info("Header and Body for Funds Sell"+msgHdrDoc+ffrReq);
					ffrRes = mfStub.fundsfulfilmentredemption(ffrReq, msgHdrDoc);
					fort= ffrRes.getExecuteFundsFulfillmentRedemptionResponse();
					if (fort.getOrderIdent() !=null)
					{
						crv.setRetStaus(true);
						crv.setReturnVal(fort.getOrderIdent());
						crv.setReturnOthVal(fort.getTrnRef());
						if (LogInfoFlag.equalsIgnoreCase("1")){
							LOG.info("SellMFTransaction Execute FundFulfillmentRedemptionresponse IF ");
						}
					}
					else
					{
						crv.setRetStaus(false);
						crv.setReturnVal("");
						crv.setErrorMessage("No Order Number Returned");
						if (LogInfoFlag.equalsIgnoreCase("1")){
							LOG.info("SellMFTransaction Execute FundFulfillmentRedemptionresponse Else");
						}
					}
				}
				catch (AxisFault e)
				{
					crv.setRetStaus(false);
					crv.setErrorMessage(e.getMessage());
					if (LogInfoFlag.equalsIgnoreCase("1")){
						LOG.info("SellMFTransaction - FundsFulfilmentredemption Error = "+e.toString());
					}
				}
			 	
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("SellMFTransaction - FundsFulfilmentredemption");
				}
				
			if (LogInfoFlag.equalsIgnoreCase("1")){
						LOG.info("SellMFTransaction - Header" + msgHdrDoc.toString());
				}				
		} catch (AxisFault e1) {
			LOG.info("Axis Fault Exception SellMFTransaction" + e1.getMessage());
			crv.setRetStaus(false);
			crv.setErrorMessage(e1.getMessage());
		} catch (RemoteException e) 
		{
			crv.setRetStaus(false);
			crv.setErrorMessage("Connection Error");
			LOG.info( "Remote Exception SellMFTransaction " + e.getMessage());							
		}
		catch (Exception e) {
			crv.setRetStaus(false);
			crv.setErrorMessage("Technical Error");
			LOG.info( "Failed to call the Webservice : SellMFTransaction" + e.toString());						
			}
		catch (NoClassDefFoundError er)
		{
			crv.setRetStaus(false);
			crv.setErrorMessage("Technical Error");
			LOG.info( "ClassdefFoundError SellMFTransaction"+ er.getMessage());
		}
		return crv;		
	}
	/*
	 * O for Osoul FUND only (FUND Code 2) 
	 * the rest you should send the FUND type as F
	 * */
	public String GetFundType(String fundCode)
	{
		String fundType = "";
		if ( fundCode.equals("2"))
		{
			fundType = "O";
		}
		else
		{
			fundType = "F";
		}
		return fundType;
	}
	
	public CReturnVal BuyMFTransaction(TransactionProductFile tpFile)  
	{
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("BuyMFTransaction Function Called");
		}
		FundTransferFile  theFile= (FundTransferFile)tpFile;
		CReturnVal strFundResponse = new CReturnVal();		
		ExecuteFundsFulfillmentSubscriptionRequestDocument ffsReq = ExecuteFundsFulfillmentSubscriptionRequestDocument.Factory.newInstance();
		ExecuteFundsFulfillmentSubscriptionResponseDocument ffsRes = ExecuteFundsFulfillmentSubscriptionResponseDocument.Factory.newInstance();
		FundOrderInfoType fit = FundOrderInfoType.Factory.newInstance();
		FundOrderResponseType fot = FundOrderResponseType.Factory.newInstance();			
		fit.setPartyIdent(theFile.getFundTransfer().getCust_ref_id().getStringValue());
		fit.setAcctNum(theFile.getAccount().getValue());
		fit.setAcctType("3");
		fit.setFundCode(theFile.getFundTransfer().getObjectData().getField("fund_mf").getStringValue());	
		//fit.setFundType("O"); //Fund Type is O-for Online, F-Future, H-Hamaya 
		fit.setFundType(GetFundType(theFile.getFundTransfer().getObjectData().getField("fund_mf").getStringValue()));
		fit.setNumUnits(theFile.getFundTransfer().getObjectData().getField("total_number").getStringValue());
		fit.setNetBal(theFile.getFundTransfer().getAmt().getValue());
		ffsReq.setExecuteFundsFulfillmentSubscriptionRequest(fit);
		try
		{			
			ESB_FundsFulfilmentStub mfStub = new ESB_FundsFulfilmentStub(strURLFulfilment);
			MsgHdrDocument msgHdrDocBuy = MsgHdrDocument.Factory.newInstance();
			WebServiceUtil.fillMsgHeader(msgHdrDocBuy);
			LOG.info("Header and Body"+msgHdrDocBuy.toString()+ffsReq.toString());
			ffsRes=mfStub.fundsfulfilmentsubscription(ffsReq, msgHdrDocBuy);
			if (LogInfoFlag.equalsIgnoreCase("1")){
				LOG.info( "FundsFulfilmentSubscription Call");
			}								
			fot=ffsRes.getExecuteFundsFulfillmentSubscriptionResponse();
			if (fot.getOrderIdent() !=null)
			{
				strFundResponse.setRetStaus(true);
				strFundResponse.setReturnVal(fot.getOrderIdent());
				strFundResponse.setReturnOthVal(fot.getTrnRef());
				//strFundResponse.add(0, null);
				//strFundResponse.add(1,fot.getTrnRef());
				//strFundResponse.add(2,fot.getOrderIdent());
	//			strFundResponse.add(3,fot.getStatusRec().toString());
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info( "FundsFulfilmentSubscription-" + ffsRes.toString());
				}
			}
			else
			{
				strFundResponse.setRetStaus(false);
				strFundResponse.setErrorMessage("No Order Number Returned");

			}
		}
		catch (AxisFault e1) {
		LOG.info("Axis Fault Exception BuyMFTransaction" + e1.getMessage());
		strFundResponse.setRetStaus(false);
		strFundResponse.setErrorMessage(e1.getMessage());
	}
		catch (RemoteException e) 
			{
				strFundResponse.setRetStaus(false);
				strFundResponse.setErrorMessage("Connection Error");
				LOG.info("Remote Exception BuyMFTransaction" + e.getMessage());
			}
		catch (NoClassDefFoundError er)
		{				
			strFundResponse.setRetStaus(false);
			strFundResponse.setErrorMessage("No Class Def Error");
			LOG.info( "ClassdefFoundError BuyMFTransaction" + er.getMessage());
		}
		return strFundResponse;		
	}

	public List<String> GetFundListFromConfigration()
	{
		List <String> strFundList = new ArrayList();
		String[] FundListID = Turbine.getConfiguration().getStringArray(MF_FUND_LIST_ID);
		String[] FundListDescription = Turbine.getConfiguration().getStringArray(MF_FUND_LIST_NAME);

		if (FundListID.length == FundListDescription.length)
		{
			for (int i = 0; i < FundListID.length; i++)
			{
				strFundList.add(FundListID[i]);
			}
		}
		
		return strFundList;
	}
	public List<String> getCustomerFundList(String CustRefID) throws Exception
	{
		List <String> strFundList = new ArrayList();
		RetrieveMutualFundDetailsAdministrativeRequestDocument rmfdtladmReqDoc = RetrieveMutualFundDetailsAdministrativeRequestDocument.Factory.newInstance();
		RetrieveMutualFundDetailsAdministrativeResponseDocument rmfdtladmResDoc = RetrieveMutualFundDetailsAdministrativeResponseDocument.Factory.newInstance();
				RetrieveMutualFundAdministrativeDetailsRqstType rmfdtladmReqType = RetrieveMutualFundAdministrativeDetailsRqstType.Factory.newInstance();
				RetrieveMutualFundAdministrativeDetailsRstType rmfdtladmResType = RetrieveMutualFundAdministrativeDetailsRstType.Factory.newInstance();
				rmfdtladmReqType.setFundCode("ALL");
				MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance();
				WebServiceUtil.fillMsgHeader(msgHdrDoc);
				if (LogInfoFlag.equalsIgnoreCase("1")){
					Log.info(MFCommonFunctions.class , "Header " + msgHdrDoc.toString());
					
				}
				ESB_FundsAdministrativeStub mfstub=null;
				try {
					mfstub = new ESB_FundsAdministrativeStub(strURLAdmin);
					rmfdtladmReqDoc.setRetrieveMutualFundDetailsAdministrativeRequest(rmfdtladmReqType);
					if (LogInfoFlag.equalsIgnoreCase("1")){
						Log.info(MFCommonFunctions.class , "Header Request Document" + rmfdtladmReqDoc.toString());
						
					}
					rmfdtladmResDoc = mfstub.retrievemutualfunddetailsadministrative(rmfdtladmReqDoc, msgHdrDoc);
					if (LogInfoFlag.equalsIgnoreCase("1")){
						Log.info(MFCommonFunctions.class , "Webservice Response Document" + rmfdtladmResDoc.toString());
					}
					rmfdtladmResType =rmfdtladmResDoc.getRetrieveMutualFundDetailsAdministrativeResponse(); 
					MutualFundDetailsListType mfdt =rmfdtladmResType.getFundList();
					if (LogInfoFlag.equalsIgnoreCase("1")){
						LOG.info( "getCustomerFundList" + rmfdtladmResType.toString());
						}		
					for (int i =0; i < mfdt.getFundDetailsArray().length;i++ )
					{
						strFundList.add(mfdt.getFundDetailsArray(i).getFundCode().toString());
					}
				} catch (AxisFault e) {
					LOG.info( "Axis Fault Exception getCustomerFundList" + e.getMessage());
					throw new Exception ("Axis Fault Exception");
				}
				 catch (RemoteException e1) {
					LOG.info( "Remote Exception Fault Exception getCustomerFundList" + e1.getMessage());
					throw new Exception ("Remote Exception");
				}
				catch (Exception e3) {
					LOG.info( "Exception getCustomerFundList" + e3.getMessage());
					throw new Exception("Exception getCustomerFundList");
				}
				catch (NoClassDefFoundError er)
				{
					LOG.info( "ClassdefFoundError getCustomerFundList" + er.getMessage());
					throw new Exception("Exception getCustomerFundList");
				}
		return strFundList;
	}
	public String getFundTitle(String strfundCode) throws Exception
	{
		if (LogInfoFlag.equalsIgnoreCase("1")){
			LOG.info("getFundTitle Function Called");
		}
		String strfundTitle=null;
		MutualFundDetailsListType mfdlt = MutualFundDetailsListType.Factory.newInstance();
		RetrieveMutualFundDetailsAdministrativeRequestDocument mfdaReq = RetrieveMutualFundDetailsAdministrativeRequestDocument.Factory.newInstance();
		RetrieveMutualFundDetailsAdministrativeResponseDocument mfdaRes = RetrieveMutualFundDetailsAdministrativeResponseDocument.Factory.newInstance();
		RetrieveMutualFundAdministrativeDetailsRqstType mfadTypeReq = RetrieveMutualFundAdministrativeDetailsRqstType.Factory.newInstance();
		RetrieveMutualFundAdministrativeDetailsRstType mfadTypeRes = RetrieveMutualFundAdministrativeDetailsRstType.Factory.newInstance();
		FundsInfoDetailsType fidt = FundsInfoDetailsType.Factory.newInstance();
//		MutualFundDetailsType mfadTypeRes = MutualFundDetailsType.Factory.newInstance();
		mfadTypeReq.setFundCode(strfundCode);
		mfdaReq.setRetrieveMutualFundDetailsAdministrativeRequest(mfadTypeReq);
		ESB_FundsAdministrativeStub mfstub=null;
		try {
			mfstub = new ESB_FundsAdministrativeStub(strURLAdmin);
			MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance();
			WebServiceUtil.fillMsgHeader(msgHdrDoc);
			if (LogInfoFlag.equalsIgnoreCase("1")){
				LOG.info("Header - " + msgHdrDoc.toString());
			}
			try {
				mfdaRes =mfstub.retrievemutualfunddetailsadministrative( mfdaReq ,msgHdrDoc);
				mfadTypeRes = mfdaRes.getRetrieveMutualFundDetailsAdministrativeResponse(); 
				//strfundTitle =mfadTypeRes.getFundList();
				mfdlt =mfadTypeRes.getFundList();
				if(!strfundCode.equalsIgnoreCase("All"))
				{
					strfundTitle = mfdlt.getFundDetailsArray()[0].getFundTitle();
				}
				else
				{
					strfundTitle = mfdlt.getFundDetailsArray(1).getFundTitle();
				}
				
				if (LogInfoFlag.equalsIgnoreCase("1")){
					LOG.info("FundTitle - " + strfundTitle);
				}
			} catch (RemoteException e) {
				LOG.info("Remote Exception getFundTitle" + e.getMessage());
				throw new Exception("Remote Exception");
			}
		} catch (AxisFault e) {
			LOG.info("Axis Fault:getFundTitle" + e.getMessage());
			throw new Exception("Axis Exception ");
		}		
		catch (NoClassDefFoundError er)
		{
			LOG.info( "ClassdefFoundError getFundTitle" + er.getMessage());
			throw new Exception("Exception getFundTitle");
		}
		return strfundTitle;
	}
	// This function is not used ... It is previously set to show the hardcoded values
	public List<String> getFundValue(String strFund)
	{
		List <String> strFundsData = new ArrayList();
		if (strFund.equalsIgnoreCase("Fund1"))
		{
			strFundsData.add(0, "100");
			strFundsData.add(1, "22.5");
		}
		else if (strFund.equalsIgnoreCase("Fund2"))
		{
			strFundsData.add(0, "800");
			strFundsData.add(1, "10");
		}
			return strFundsData;		
	}
	// The Webservice to implement for this function is not yet available. Development is pending - 27-Oct-2016
	public List<List<String>> getCustomerTransactions(String CustRefID) throws Exception
	{
		String strlang = "en";
		final List<List<String>> strTranList = new ArrayList<List<String>>();

		List<String> fundList = new ArrayList();
		if (WebServiceCall)
		{
			fundList=	getCustomerFundList(CustRefID);
		}
		else
		{
			fundList = GetFundListFromConfigration();
		}

		return getCustomerTransactions(CustRefID,fundList);
	}
	
	// The Webservice to implement for this function is not yet available. Development is pending - 27-Oct-2016
	public List<List<String>> getCustomerTransactions(String CustRefID , List<String> fundList ) throws Exception
	{
		String strlang = "en";
		final List<List<String>> strTranList = new ArrayList<List<String>>();

		//List <String> strTranList = new ArrayList();
		
		for (int i=0;i<fundList.size();i++)
		{
//			String funds = getCustomerFundsInformation(CustRefID, fundList.get(i), strlang);
			if (fundList.get(i) != null)
			{
				List<String> funds = getFundByCustomerAndFundCodes(CustRefID, fundList.get(i));
				if(funds != null){
					LOG.info(funds.toString());
//					strTranList.add(funds);
					strTranList.add(new ArrayList<String>(funds));
					
				}
			}
				
			
		}
//		strTranList.add(0, element);
		return strTranList;
	}
	
	
	public List<String> getFundByCustomerAndFundCodes(String customerID, String fundCode) throws AxisFault{
		
		List<String> fundsDetails = new ArrayList<String>();		 
		String fundType = null;
		String fundcurrcode = null;
		String NumUnits = null;
		String NAV = null;
		String CurrentBal = null;
		String HoldUnits = null;
		String HoldAmt = null;
		String NetBal = null;

		MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdrDoc);
		com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentRequestDocument requestDoc = com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentRequestDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument responseDoc = com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument.Factory.newInstance();
		com.cibeg.www.mutualfundsfulfilment.ESB_FundsFulfilmentStub stub = null;
		stub = new com.cibeg.www.mutualfundsfulfilment.ESB_FundsFulfilmentStub(strURLFulfilment);
		RetrievePartyFundsFulfilmentRequestType retrievePartyFundsFulfilmentRequest = RetrievePartyFundsFulfilmentRequestType.Factory.newInstance();
		retrievePartyFundsFulfilmentRequest.setFundCode(fundCode);
		retrievePartyFundsFulfilmentRequest.setPartyIdent(customerID);
		requestDoc.setRetrievePartyFundsFulfilmentRequest(retrievePartyFundsFulfilmentRequest );
		
		try
		{
			responseDoc =  stub.fundsfulfilment(requestDoc, msgHdrDoc);
			com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType fundDetails = responseDoc.getRetrievePartyFundsFulfilmentResponse();			
//			09-09-2016", "BUY","OSOL FUND","123456" + i,"abcd1234","50","10","500"
			fundType = fundDetails.getFundTitle();
			fundcurrcode  = fundDetails.getCurrCode().getCurCodeValue();
			NumUnits = fundDetails.getNumUnits().toString();
			NAV = fundDetails.getNav().toString();
			CurrentBal = fundDetails.getCurrentBal().toString();
			HoldUnits = fundDetails.getHoldUnits().toString();
			HoldAmt = fundDetails.getHoldAmt().toString();
			NetBal = fundDetails.getNetBal().toString();	
			
			fundsDetails.add(0,fundType);
			fundsDetails.add(1,customerID);
			fundsDetails.add(2,fundcurrcode);			
			fundsDetails.add(3,fundcurrcode);			
			fundsDetails.add(4,NumUnits);			
			fundsDetails.add(5,NAV);
			fundsDetails.add(6,CurrentBal);
			fundsDetails.add(7,HoldUnits);
			fundsDetails.add(8,HoldAmt);
			fundsDetails.add(9,NetBal);
//			fundsDetails = transDate.toString()+","+mode.toString()+","+fundType.toString()+","+customerID+","+orderNumber.toString()+","+quantity.toString()+","+NAV.toString()+","+totalValue.toString();
//			String test = "09-09-2016", "BUY","OSOL FUND","123456" + i,"abcd1234","50","10","500";
		}
		catch (RemoteException e)
		{
			LOG.info( "No Funds for "+customerID+ "with Fund Code = "+fundCode);
			fundsDetails = null;
		}
		
		return fundsDetails;
	}
	
	
	public String getUnitPriceOnSell(String fund_mf,String bs) throws IOException{

		String LogInfoFlag = Turbine.getConfiguration().getString("LOG_INFO_FLAG");
		if (LogInfoFlag.equalsIgnoreCase("1")){
			Log.info(GetUnitPrice.class, "GetUnitPrice - Class Initiated");
		}
		MFCommonFunctions mfc = new MFCommonFunctions();
		CReturnVal crv;
		try {
			crv = mfc.getFundWorkingDay(fund_mf,bs,"en");
		} catch (Exception e1) {
			Log.info(GetUnitPrice.class, "IO Exception GetUnitPrice");
			throw new IOException("IO Exception");
		}
		String errorMsg = null;
		String MFType_UP = null;		
		try
		{	
			if (crv.errormessage !=null)
			{
				errorMsg = crv.errormessage;
			}
			else
			{
				if (crv.returnval.equalsIgnoreCase("false"))
					{
					if (LogInfoFlag.equalsIgnoreCase("1")){	
						LOG.info( "Selected Fund" + fund_mf + " is not available on the mentioned date ");
					}	
					}
				else
				{
					if (LogInfoFlag.equalsIgnoreCase("1")){	
						LOG.info("Selected Fund" + fund_mf + " is available on the mentioned date ");
						}	
				try {
					crv= mfc.getFundNAV(fund_mf, "en");
				} catch (Exception e) {
					LOG.info("GetFundNAV" + e.getMessage());
					throw new IOException("Exception GetFundNAV");
				}
				if (crv.errormessage != null)
				{
					errorMsg= crv.errormessage;
					if (LogInfoFlag.equalsIgnoreCase("1")){	
						LOG.info(errorMsg);
					}
				}
				else{
					MFType_UP = crv.returnval;
					}
				}
			}
			if (LogInfoFlag.equalsIgnoreCase("1")){
				LOG.info( "-------------Return Values GetUnitPriceOnSell -------" );			
				LOG.info( "MFType_UP=" + MFType_UP);
				LOG.info( "error_MSG=" + errorMsg);
				LOG.info( "-------------Return Values GetUnitPriceOnSell -------" );
				}		  
					
		}
		
		catch (IOException e)
		{
			LOG.error( e.getMessage());
			errorMsg = e.getMessage();
		} 
		return MFType_UP;
	}

	public void getMutualFundStatment(String CustomerReference, String fundcode, String refid, String transMode,
			String OrderNumber, String Quantity, String transactionAmount, String fromDate, String toDate, List<MFAccountStatmentListBean> MFTxnCollectionList) throws Exception
	{
		transMode = transMode == null ? "" : transMode;
		String regex = "^0*";
		com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestDocument MFMovementDoc = com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType retrieveFinancialPositionTrackingRequest = com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseDocument MFMovementRes = com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseDocument.Factory.newInstance();
		MutualFundSelKeysType MFSelKeys = MutualFundSelKeysType.Factory.newInstance();
		ESB_PositionKeepingStub MFStub = null;

		Log.info(CreditCardMovementWebService.class, "Customer Reference = " + CustomerReference);

		MFSelKeys.setPartyIdent(CustomerReference);
		MFSelKeys.setFundCode(fundcode);
		retrieveFinancialPositionTrackingRequest.setMutualFundSelKeys(MFSelKeys);
		MFMovementDoc.setRetrieveFinancialPositionTrackingRequest(retrieveFinancialPositionTrackingRequest);
		com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdr1);
		LOG("FK => msgHdr1 = \n" + msgHdr1);
		LOG("FK => MFinfoDoc = \n" + MFMovementDoc);
		//

		MFStub = new ESB_PositionKeepingStub(URL_STRING);
		
		try
		{

			MFMovementRes = MFStub.financialposition(MFMovementDoc, msgHdr1);
			LOG.info("Mutual Fund Movement Response" + MFMovementRes);
			RetrieveFinancialPositionTrackingResponseType fundDetails = MFMovementRes.getRetrieveFinancialPositionTrackingResponse();
			MutualFundTransactionType[] movementArray = fundDetails.getMutualFundMovementListArray();
			int recor = movementArray.length;
			for (int movement = 0; movement < recor; movement++)
			{
				MutualFundTransactionType record = movementArray[movement];
				
				String transID = "";
				String StlmtAcct = record.getStlmtAcct();
				String mf_Order_Number = record.getTrnRef().replaceAll(regex, "");// This is Ordering number, use this value to fetch the MF ref ID
				String transactionDate = record.getTrnDt().toString();
				String boTransactionID = ""; //record.getTransferId() == null ? "": record.getTransferId().toString();//record.getTransferId().toString(); // This is BO reference ID. display in the screen. it's a new field.
				String tranType = record.getTrnType();
				CurAmtType txnAmount = record.getTrnBal().getCurAmt();
				String BranchID = record.getBranchId();
				Long FundQTY = Long.parseLong(record.getFundUnits());
				BigDecimal NAVPrice = record.getNav();
				TransactionProductFile MFTnx = retrieveTransactions(mf_Order_Number.replaceAll(regex, ""));
				
				if(MFTnx != null)
				{
					transID = MFTnx.getProduct().getRef_id().getValue(); //transID.replaceAll(regex, "");
				}
				else
				{
					transID = "";
				}
				StringTokenizer strToken = new StringTokenizer(transactionDate, "T");
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				String dateString = strToken.nextToken();
				Date date = null;
				try
				{
					date = sdf.parse(dateString);
					sdf.applyPattern("dd-MM-yyyy");
					transactionDate = sdf.format(date);
				}
				catch (ParseException e)
				{
					Log.error(CreditCardMovementWebService.class, "Date Parse Error" + e.toString());
				}

				BigDecimal amount = amountCurrency(txnAmount, "AMT");
				
				Boolean amountCheck = false, dateCheck = false;

				Date fromDateFilter = new Date();
				Date toDateFilter = new Date();
				boolean fromDateCheck = false;
				boolean toDateCheck = false;
				SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
				
				if (fromDate != null  && !fromDate.equals(""))
				{
					fromDateFilter = dateFormat.parse(fromDate);
					sdf.applyPattern("dd-MM-yyyy");
					fromDateFilter.after(date);
					fromDateCheck = fromDateFilter.before(date);
				}
				else
				{
					fromDateCheck = true;
				}
				if (toDate != null  && !toDate.equals(""))
				{
					toDateFilter = dateFormat.parse(toDate);
					sdf.applyPattern("dd-MM-yyyy");
					toDateCheck = toDateFilter.after(date);
				}
				else
				{
					toDateCheck = true;
				}
				if ((fromDateCheck && toDateCheck))
				{
					dateCheck = true;
				}

				if (dateCheck
							&& (transactionAmount.equals(amount.toString()) || transactionAmount.equals(""))
							&& (transMode.equals(tranType) || transMode.equals(""))
							&& (Quantity.equals(FundQTY.toString()) || Quantity.equals(""))
							&& (OrderNumber.equals(mf_Order_Number) || OrderNumber.equals(""))
							&& (refid.equals(transID) || refid.equals("") || refid.equals("*")))
				{
					MFAccountStatmentListBean fundsDetails = new MFAccountStatmentListBean();
					fundsDetails.setTnx_date(transactionDate.toString());
					fundsDetails.setTnx_Ref_ID(transID);
					fundsDetails.setMode(tranType);
					fundsDetails.setOrder_Number(mf_Order_Number);
					fundsDetails.setCustomer_Number(CustomerReference);
					fundsDetails.setQuantity(FundQTY.toString());
					fundsDetails.setNAV_Value(NAVPrice.toString());
					fundsDetails.setTotal_Value(amount.toString());
					fundsDetails.setbo_ref_id(boTransactionID);

					MFTxnCollectionList.add(fundsDetails);
				}

			}
		}
		catch (RemoteException e)
		{
			LOG.error(
						"Mutual Fund Movement Web Service Failed" + e.toString());
		}
		catch (Exception e)
		{
			LOG.error(
						"Mutual Fund Movement Web Service Failed" + e.toString());
		}

	}
	private void LOG(String string)
	{
		LOG.info( string);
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

	private TransactionProductFile retrieveTransactions(String RefernaceID)
			throws GTPException
	{
		String LOG_PREFIX = "MF Common Functions retrieveTransactions: ";
		TransactionProductFile productFile = null;
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuffer query = new StringBuffer();

		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
			Date filterDate = new Date(DateUtils.truncate(new java.util.Date(), Calendar.DATE).getTime());

			// Create query string
			query.append("SELECT ft.REF_ID, ft.TNX_ID FROM ");
			query.append(TechnicalResourceProvider.TABLE_PRODUCT_FT_TNX + " ft ");
			query.append("INNER JOIN " + TechnicalResourceProvider.TABLE_OBJECTDATA_TNX + "  ftobj ");
			query.append("on ft.REF_ID = ftobj.REF_ID ");
			query.append("WHERE ftobj.NAME = 'mf_order_number' And ");
			query.append("ftobj.STRING_VALUE = ? ");
			stmt = con.prepareStatement(dbAdapter.getQueryWithOuterJoins(query.toString()));
			stmt.setString(1, RefernaceID);
			rset = stmt.executeQuery();

			while (rset.next())
			{
				String refId = rset.getString(1);
				String tnxId = rset.getString(2);
				productFile = ProductFactory.newTransactionProductFile(BusinessCodes.N001_FT);
				productFile.retrieveFileFromTnx(refId, tnxId);
			}
		}
		catch (Exception e)
		{
			if (query.length() <= 0)
			{
				query.append("No Statement");
			}
			LOG.error(LOG_PREFIX + " Exception while retrieving pending transactions. Query: " + query.toString(), e);
			throw new GTPException(null, LOG_PREFIX
					+ " Exception while retrieving pending transactions. Query: "
						+ query.toString(), e);
		}
		finally
		{
			try
			{
				if (rset != null)
				{
					try
					{
						rset.close();
					}
					catch (Exception e)
					{
						LOG.error(LOG_PREFIX + " Couldn't close the ResultSet ", e);
					}
				}
				if (stmt != null)
				{
					try
					{
						stmt.close();
					}
					catch (Exception e)
					{
						LOG.error(LOG_PREFIX +" Couldn't close the Statement ", e);
					}
				}
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception e)
			{
				LOG.error(LOG_PREFIX +" Exception while releasing connection ", e);
			}
		}
		return productFile;
	}

	public List<String> getMFUnitByCustomerNoAndFundCodes(String customerID, String fundCode) throws AxisFault{
		
		List<String> fundsDetails = new ArrayList<String>();		 
		String fundType = null;
		String fundcurrcode = null;
		String NumUnits = null;
		String NAV = null;
		String CurrentBal = null;
		String HoldUnits = null;
		String HoldAmt = null;
		String NetBal = null;
		String AvailUnits = null;

		MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdrDoc);
		
		RetrievePartyFundsFulfilmentRequestDocument requestDoc = RetrievePartyFundsFulfilmentRequestDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument responseDoc = com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument.Factory.newInstance();
		ESB_FundsFulfilmentStub stub = null;
		stub = new ESB_FundsFulfilmentStub(strURLFulfilment);
		RetrievePartyFundsFulfilmentRequestTypeImpl retrievePartyFundsFulfilmentRequest = (RetrievePartyFundsFulfilmentRequestTypeImpl) RetrievePartyFundsFulfilmentRequestType.Factory.newInstance();
		retrievePartyFundsFulfilmentRequest.setPartyIdent(customerID);
		retrievePartyFundsFulfilmentRequest.setFundCode(fundCode);
		requestDoc.setRetrievePartyFundsFulfilmentRequest(retrievePartyFundsFulfilmentRequest );
		
		try
		{
			responseDoc =  stub.fundsfulfilment(requestDoc, msgHdrDoc);
			com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType fundDetails = responseDoc.getRetrievePartyFundsFulfilmentResponse();			
//			09-09-2016", "BUY","OSOL FUND","123456" + i,"abcd1234","50","10","500"
			fundType = fundDetails.getFundTitle();
			fundcurrcode  = fundDetails.getCurrCode().getCurCodeValue();
			NumUnits = fundDetails.getNumUnits().toString();
			NAV = fundDetails.getNav().toString();
			CurrentBal = fundDetails.getCurrentBal().toString();
			HoldUnits = fundDetails.getHoldUnits().toString();
			HoldAmt = fundDetails.getHoldAmt().toString();
			NetBal = fundDetails.getNetBal().toString();	
			AvailUnits = fundDetails.getAvailUnits().toString();
			
			fundsDetails.add(0,fundType);
			fundsDetails.add(1,customerID);
			fundsDetails.add(2,fundcurrcode);			
			fundsDetails.add(3,fundcurrcode);			
			fundsDetails.add(4,NumUnits);			
			fundsDetails.add(5,NAV);
			fundsDetails.add(6,CurrentBal);
			fundsDetails.add(7,HoldUnits);
			fundsDetails.add(8,HoldAmt);
			fundsDetails.add(9,NetBal);
			fundsDetails.add(10,AvailUnits);
//			fundsDetails = transDate.toString()+","+mode.toString()+","+fundType.toString()+","+customerID+","+orderNumber.toString()+","+quantity.toString()+","+NAV.toString()+","+totalValue.toString();
//			String test = "09-09-2016", "BUY","OSOL FUND","123456" + i,"abcd1234","50","10","500";
		}
		catch (RemoteException e)
		{
 			LOG.info( "Result For "+customerID+ " with Fund Code = "+fundCode+" is (" + e.getMessage() + ")" );
			fundsDetails.add(0,"Error");
			fundsDetails.add(1,e.getMessage());
			//fundsDetails = null;
		}
		
		return fundsDetails;
	}

}
