package com.misys.portal.product.ab.portlets;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.axis2.AxisFault;
import org.jfree.util.Log;

import com.cibeg.www.esb.financial.objects.v7_0.cards.CardsInfoDetailsType;
import com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType;
import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.services.db.PoolBrokerService;

public class AccountDetailsWebService
{
	
	private static final Object CURRENCY_CHECK = "CUR";

	private static final Object AMOUNT_CHECK = "AMT";

	public void initialize()
	{}
	
	public String getData(String accountNo, String parameter) throws Exception{
		String result = null;
		String urlString = JetspeedResources.getString("CC_CARD_FULFILMENT");
		com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentStub cardStub = null;
		com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument cardinfoDoc = com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument.Factory.newInstance();
		com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType retrieveCardsFulfilmentRequest = com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType.Factory.newInstance();
		com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument ccResponseDoc = null;
		String cardIdent = getIdentNo(accountNo);
		String cardPartyIdent = getCardPartyIdent(accountNo);
		try
		{
			cardStub = new com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentStub(urlString);
		}
		catch (AxisFault e)
		{
			Log.error("Stub Call Failed");
		}
		try
		{
			com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum ccCardType = com.cibeg.www.esb.common.v7_0.enums.ProductTypesEnumType.Enum.forString("CreditCard");
			retrieveCardsFulfilmentRequest.setCardIdent(cardIdent);
			retrieveCardsFulfilmentRequest.setCardPartyIdent(cardPartyIdent);
			retrieveCardsFulfilmentRequest.setCardType(ccCardType);
			com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
			WebServiceUtil.fillMsgHeader(msgHdr1);
			cardinfoDoc.setRetrieveCardsFulfilmentRequest(retrieveCardsFulfilmentRequest);
			Log.info("FK => msgHdr1 = \n" + msgHdr1);
			Log.info("FK => cardinfoDoc = \n" + cardinfoDoc);
			Log.info("FK => cardStub = \n" + cardStub.toString());
			ccResponseDoc = cardStub.cardsfulfilment(cardinfoDoc, msgHdr1);
			Log.info(ccResponseDoc.toString());
			CardsInfoDetailsType ccResponseDetails = ccResponseDoc.getRetrieveCardsFulfilmentResponse();
			if(parameter.equals("primary_ps")){
				result = ccResponseDetails.getOwnerParty();
			}
			if(parameter.equals("expiry_date")){
				result =  ccResponseDetails.getExpDt();
			}
			if(parameter.equals("total_limit")){
				CurAmtType amountType = ccResponseDetails.getTotalLimit();
				result = amountType.getAmt().toString();
			}
			if(parameter.equals("credit_left")){
				result = amountCurrency(ccResponseDetails.getAvailCred(), "AMT");
			}
			
			
		}
		catch (RemoteException e)
		{
			Log.error("FKERROR => Credit Card Details = " + e.toString());
		}
		return result;
	}
	
	public String amountCurrency(CurAmtType CurAmtType, String parameter)
	{
		String value = null;
		if (parameter.equals(AMOUNT_CHECK))
		{
			value = CurAmtType.getAmt().toString();
		}
		else if (parameter.equals(CURRENCY_CHECK))
		{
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
			Utils.closeResources(con, stmt, rs);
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
			Utils.closeResources(con, stmt, rs);
		}

	}

}
