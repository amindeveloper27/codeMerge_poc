package com.misys.portal.cib.common.actions;

import org.apache.axis2.AxisFault;
import org.apache.turbine.Turbine;
import org.apache.turbine.util.RunData;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import java.io.IOException;
import java.rmi.RemoteException;

public class GetMFFundList extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(GetMFFundList.class);
	
	private static final String LOG_INFO_FLAG = "LOG_INFO_FLAG";

	private static final String WS_SERVICE_ADMIN_URL = "WS_SERVICE_ADMIN_URL";

	private static final String ALL = "ALL";

	private static final String LIST_ID = "ID";

	private static final String LIST_NAME = "name";

	private static final String FAIL_LIST_ID = "REQUEST_FAILED";

	private static final String FAIL_LIST_NAME = "Web Service Request Failed";

	private static final String MF_FUND_LIST_WS_CALL = "mutual.fund.list.ws.call";

	private static final String MF_FUND_LIST_ID = "mutual.fund.list.id";

	private static final String MF_FUND_LIST_NAME = "mutual.fund.list.title";

	private static final String CONFIG_ER_LIST_ID = "CONFIG_ERROR";

	private static final String CONFIG_ER_LIST_NAME = "Fund List Configration Error";

	public void doPerform(RunData data) throws IOException, JSONException
	{
		LOG.info("GetMFFundList - Class Initiated");
		JSONArray resultJSON = new JSONArray();

		boolean WebServiceCall = Turbine.getConfiguration().getBoolean(MF_FUND_LIST_WS_CALL);

		try
		{
			if (WebServiceCall)
			{
				GetFundListFromWebService(data, resultJSON);
			}
			else
			{
				GetFundListFromConfigration(data, resultJSON);
			}
			data.getResponse().setHeader(
					"Cache-Control",
						"max-age=0,no-cache,no-store,post-check=0,pre-check=0");
			data.getResponse().setHeader("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
			data.getTemplateInfo().setTemp(
					TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE_CONTENT_TYPE,
						"application/json; charset=utf-8");
			data.getTemplateInfo().setTemp(
					TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
						resultJSON.toString().getBytes("UTF-8"));
		}
		catch (IOException e)
		{
			LOG.info(e.getMessage());
		}

	}

	public void GetFundListFromConfigration(RunData data, JSONArray resultJSON) throws IOException, JSONException
	{
		String[] FundListID = Turbine.getConfiguration().getStringArray(MF_FUND_LIST_ID);
		String[] FundListDescription = Turbine.getConfiguration().getStringArray(MF_FUND_LIST_NAME);

		if (FundListID.length != FundListDescription.length)
		{
			JSONObject itemsJSONArray = new JSONObject();
			itemsJSONArray.put(LIST_ID, CONFIG_ER_LIST_ID);
			itemsJSONArray.put(LIST_NAME, CONFIG_ER_LIST_NAME);
			resultJSON.put(itemsJSONArray);
		}
		else
		{

			for (int i = 0; i < FundListID.length; i++)
			{
				JSONObject itemsJSONArray = new JSONObject();
				itemsJSONArray.put(LIST_ID, FundListID[i]);
				itemsJSONArray.put(LIST_NAME, FundListDescription[i]);
				resultJSON.put(itemsJSONArray);
			}
		}

	}

	public void GetFundListFromWebService(RunData data, JSONArray resultJSON) throws IOException, JSONException
	{
		LOG.info("GetFundListFromWebService - Method Initiated");
		String LogInfoFlag = Turbine.getConfiguration().getString(LOG_INFO_FLAG);
		String strURL = Turbine.getConfiguration().getString(WS_SERVICE_ADMIN_URL);

		com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument rmfdtladmReqDoc = com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument rmfdtladmResDoc = com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType rmfdtladmReqType = com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType.Factory.newInstance();
		com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType rmfdtladmResType = com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType.Factory.newInstance();
		rmfdtladmReqType.setFundCode(ALL);
		MsgHdrDocument msgHdrDoc = MsgHdrDocument.Factory.newInstance();
		WebServiceUtil.fillMsgHeader(msgHdrDoc);

		com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrativeStub mfstub = null;
		com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType mfdt = com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType.Factory.newInstance();
		try
		{
			mfstub = new com.cibeg.www.mutualfundsadministrative.ESB_FundsAdministrativeStub(strURL);
			rmfdtladmReqDoc.setRetrieveMutualFundDetailsAdministrativeRequest(rmfdtladmReqType);
			if (LogInfoFlag.equalsIgnoreCase("1"))
			{
				LOG.info("Header "
						+ msgHdrDoc.toString()
							+ "\n"
							+ rmfdtladmReqDoc.toString());
			}
			rmfdtladmResDoc = mfstub.retrievemutualfunddetailsadministrative(rmfdtladmReqDoc, msgHdrDoc);
			rmfdtladmResType = rmfdtladmResDoc.getRetrieveMutualFundDetailsAdministrativeResponse();
			mfdt = rmfdtladmResType.getFundList();

		}
		catch (AxisFault e)
		{
			LOG.info("Axis Fault GetMFFundList" + e.getMessage());
			JSONObject itemsJSONArray = new JSONObject();
			itemsJSONArray.put(LIST_ID, FAIL_LIST_ID);
			itemsJSONArray.put(LIST_NAME, FAIL_LIST_NAME);
			resultJSON.put(itemsJSONArray);
		}
		catch (RemoteException e)
		{
			LOG.info("Remote exception GetMFFundList" + e.getMessage());
			throw new IOException("Remote Exception");
		}
		catch (NoClassDefFoundError er)
		{
			LOG.info("ClassdefFoundError GetFundWorkingDay" + er.getMessage());
			throw new IOException("Exception GetFundWorkingDay");
		}

		// mfFundList = (List<String>) rmfdtladmResType;
		JSONArray MFListArray = new JSONArray();
		String strCustNo = null;
		if (LogInfoFlag.equalsIgnoreCase("1"))
		{
			LOG.info("GetMFFundList" + rmfdtladmResType.toString());
		}
		try
		{
			try
			{
				if (LogInfoFlag.equalsIgnoreCase("1"))
				{
					LOG.info("GetMFFundList - Before the Loop for FundList");
				}

				// while (rmfdtladmResType.getFundCode().toString() !=null)
				for (int i = 0; i < mfdt.getFundDetailsArray().length; i++)
				{
					JSONObject itemsJSONArray = new JSONObject();
					itemsJSONArray.put(LIST_ID, mfdt.getFundDetailsArray(i).getFundCode().toString());
					itemsJSONArray.put(LIST_NAME, mfdt.getFundDetailsArray(i).getFundTitle().toString());
					resultJSON.put(itemsJSONArray);
				}
				if (LogInfoFlag.equalsIgnoreCase("1"))
				{
					LOG.info("GetMFFundList - After the Loop for MF Fund List");
				}
			}
			catch (JSONException e)
			{
				LOG.info(e.getMessage());
			}
			LOG.info("Function doperform of class GetUnitPrice is  finished");
		}
		catch (Exception e)
		{
			LOG.info("Unhandled Exception" + e.getMessage());
		}
	}

}