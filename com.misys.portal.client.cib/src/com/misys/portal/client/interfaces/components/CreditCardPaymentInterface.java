package com.misys.portal.client.interfaces.components;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.apache.axis2.AxisFault;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.turbine.Turbine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.cibeg.www.cardpayment.ESB_CardPaymentStub;
import com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq;
import com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs;
import com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType;
import com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType;
import com.misys.portal.cash.common.services.Obfuscation;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.cib.common.actions.CReturnVal;
import com.misys.portal.cib.common.utility.ESBCardPayment11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.common.bulk.field.CodeField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.TextField;
import com.misys.portal.common.bulk.field.TimeField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.services.db.PoolBrokerService;

/**
 * A GTP interface framework compatible Producer�component.<br>
 * It modifies the envionment with the different product values read before the
 * component.<br>
 * The component is specific to the back office module.
 * 
 * @see com.misys.portal.interfaces.xml.incoming.GTPOutPutProcessor
 */
public class CreditCardPaymentInterface extends AbstractObjectProducer
		implements ObjectConsumer {
	
	protected static final Logger LOG = LoggerFactory.getLogger(CreditCardPaymentInterface.class);
	
	public static final String SUCCESS_RESPONSE = "SUCCESS";
	
	public static final String FAILED_RESPONSE = "FAILED";
	
	public static final String LogInfoFlag = Turbine.getConfiguration()
			.getString("LOG_INFO_FLAG");
	
	private static final String URL_STRING = JetspeedResources
			.getString("ccpayment.webservice.url");
	
	private static final String isMockEnabled = JetspeedResources
			.getString("mock.api.enabled");

	public void handle(Object object) throws InterfaceException {

		TransactionProductFile product;
		if (object instanceof TransactionProductFile) {
			product = (TransactionProductFile) object;
		} else {
			// fire(object);
			return;
		}
		creditCardPayment(product);

		fire(product);
	}

	private void UpdateFields(TransactionProductFile tpFile, String response,
			String returnVal, String returnOthVal) {
		UpdateFields(tpFile, response, returnVal);
		if (!returnOthVal.isEmpty()) {
			tpFile.getBo_ref_id().setValue(returnOthVal);
			;
		}

	}

	public void UpdateFields(TransactionProductFile tpFile, String strStatus,
			String message) {
		UpdateFields(tpFile, strStatus);
		if (!message.isEmpty()) {
			// Populating the Narrative Bo_Comment
			tpFile.getBo_comment().getBrch_code()
					.setValue(tpFile.getBrch_code().getValue());
			tpFile.getBo_comment().getTnx_id()
					.setValue(tpFile.getTnx_id().getValue());
			tpFile.getBo_comment().getRef_id()
					.setValue(tpFile.getRef_id().getValue());
			tpFile.getBo_comment().getCompany_id()
					.setValue(tpFile.getCompany_id().getValue());
			tpFile.getBo_comment().getType_code()
					.setValue(BusinessCodes.N009_NARRATIVE_BO_COMMENT);
			tpFile.getBo_comment().getText().setValue(message);
		}
	}

	public void UpdateFields(TransactionProductFile tpFile, String strStatus) {
		if (LogInfoFlag.equalsIgnoreCase("1")) {
			LOG.info("Update Field Function Called");
			LOG.info("strStatus Value="
							+ tpFile.toString());
		}
		FundTransferFile theFile = (FundTransferFile) tpFile;
		if (strStatus.equalsIgnoreCase(SUCCESS_RESPONSE) || isMockEnabled.equals("true")) {
			Timestamp currentDate = new Timestamp(System.currentTimeMillis());
			tpFile.getBo_inp_dttm().setValue(currentDate);
			tpFile.getBo_release_dttm().setValue(currentDate);
			theFile.getFundTransfer().getTnx_stat_code()
					.setValue(BusinessCodes.N004_ACKNOWLEDGED);
			theFile.getFundTransfer().getProd_stat_code()
					.setValue(BusinessCodes.N005_INPROGRESS);
			theFile.getFundTransfer().getSub_tnx_stat_code()
					.setValue(BusinessCodes.N015_SENT);
			TimeField tf = new TimeField(new Timestamp(
					System.currentTimeMillis()));
			theFile.getFundTransfer().setBo_inp_dttm(tf);
			theFile.getFundTransfer().setBo_release_dttm(tf);
			theFile.getFundTransfer().getRelease_dttm().setValue(currentDate);
			theFile.getFundTransfer()
					.getRelease_user_id()
					.setValue(
							theFile.getFundTransfer().getInp_user_id()
									.getValue());
			theFile.getFundTransfer().getTnx_val_date().setValue(currentDate);
			if (LogInfoFlag.equalsIgnoreCase("1")) {
				LOG.info("Update CC Payment status to Pending");

			}
		} else {
			Timestamp currentDate = new Timestamp(System.currentTimeMillis());
			tpFile.getBo_inp_dttm().setValue(currentDate);
			tpFile.getBo_release_dttm().setValue(currentDate);
			theFile.getFundTransfer().getTnx_stat_code()
					.setValue(BusinessCodes.N004_ACKNOWLEDGED);
			theFile.getFundTransfer().getSub_tnx_stat_code()
					.setValue(BusinessCodes.N015_SENT);
			theFile.getFundTransfer().getProd_stat_code()
					.setValue(BusinessCodes.N005_REJECTED);

			if (LogInfoFlag.equalsIgnoreCase("1")) {
				LOG.info("Update CC Payment status to Reject");

			}
		}
	}

	public void creditCardPayment(TransactionProductFile tpFile) {
		CReturnVal crv = new CReturnVal();
		try {
			crv = creditCardWC(tpFile);
		} catch (Exception e) {
			if (LogInfoFlag.equalsIgnoreCase("1")) {
				LOG.info("Error while credit card payment " + e.toString());
				crv.setRetStaus(false);
				crv.setErrorMessage(e.getMessage());
			}
		}

		if (!crv.getRetStatus()) {
			if (LogInfoFlag.equalsIgnoreCase("1")) {
				LOG.info("Failed in the Webservice, will update the transaction status to failed.");
			}
			UpdateFields(tpFile, FAILED_RESPONSE, crv.getErrorMessage());
		} else {
			if (LogInfoFlag.equalsIgnoreCase("1")) {
				LOG.info("Success in the webservice, will update the transaction satus to success");
			}
			UpdateFields(tpFile, SUCCESS_RESPONSE, crv.getReturnVal(),
					crv.getReturnOthVal());
		}
	}

	public CReturnVal creditCardWC(TransactionProductFile tpFile)
			throws Exception {
		FundTransferFile theFile = (FundTransferFile) tpFile;
		String refID = theFile.getRef_id().getValue();
		CReturnVal crv = new CReturnVal();
		ESBCardPayment11 paymentStub = null;
		if (paymentStub == null) {
			try {

				paymentStub = new ESBCardPayment11(URL_STRING);
			} catch (AxisFault e) {
				LOG.error("FK Credit Card Payment Stub ERROR = " + e.toString());
			}
		}
		com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory
				.newInstance();
		WebServiceUtil.fillMsgHeaderCC(msgHdr, refID);

		com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionRequestDocument reqDoc = com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionRequestDocument.Factory
				.newInstance();
		com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionResponseDocument resDoc = com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionResponseDocument.Factory
				.newInstance();
		CardSettlementRq executeCardBillingTransactionRequest = null;
		try {
			executeCardBillingTransactionRequest = CardSettlementRq.Factory
					.newInstance();
		} catch (Exception e) {
			LOG.error(e.toString());
		}

		CardSettlementRs response = CardSettlementRs.Factory.newInstance();
		String acctNum = theFile.getAccount().getValue();
		List<Counterparty> counterParty = theFile.getListOfCounterparties();
		Counterparty c_id = counterParty.get(0);
		String accountNo = c_id.getCounterparty_act_no().getValue();
		Integer companyId = theFile.getCompany_id().getValue();
		String accountID = ""; 
		StringField accountIdField = (StringField)theFile.getFundTransfer().getObjectData().getField("beneficiary_account_id");
		if(accountIdField != null){
			accountID = accountIdField.getStringValue(); 
		}
		/**
		if(StringUtils.isEmpty(accountID)) {
		accountID = getAccountIDFromCounterParty(accountNo, companyId);
		}**/
		executeCardBillingTransactionRequest.setAcctNum(acctNum);

		String cardIdent = getCardPartyIdent(accountID);
		String partyIdent = getIdentNo(accountID);
		executeCardBillingTransactionRequest.setCardIdent(partyIdent);
		executeCardBillingTransactionRequest.setCardPartyIdent(cardIdent);
		String cardBrand = getBrand(accountID);
		executeCardBillingTransactionRequest.setCardBrand(cardBrand);
		CurAmtType settlementAmt = CurAmtType.Factory.newInstance();
		CurrencyType curCode = CurrencyType.Factory.newInstance();
		curCode.setCurCodeValue(theFile.getFundTransfer().getCur_code()
				.getValue());
		settlementAmt.setCurCode(curCode);
		BigDecimal amt = theFile.getFundTransfer().getAmt().getValue();
		settlementAmt.setAmt(amt);
		String FT_Payment_Detail = "";

		if (theFile.getFundTransfer().getObjectData()
				.getField("payment_details_ft") != null) {
			FT_Payment_Detail = theFile.getFundTransfer().getObjectData()
					.getField("payment_details_ft").getStringValue();
		}

		executeCardBillingTransactionRequest.setMemo(FT_Payment_Detail);

		executeCardBillingTransactionRequest.setSettlementAmt(settlementAmt);
		reqDoc.setExecuteCardBillingTransactionRequest(executeCardBillingTransactionRequest);
		LOG.info("Credit Card Payment Req Header" + msgHdr);
		LOG.info("Credit Card Payment Req Body" + reqDoc);
		try {
			resDoc = paymentStub.cardpayment(reqDoc, msgHdr);
			response = resDoc.getExecuteCardBillingTransactionResponse();
			crv.setRetStaus(true);
			crv.setReturnVal("Pending");
			crv.setReturnOthVal(response.getSettlementIdent());
			LOG.info("Credit Card Payment Response:" + response.toString());
		} catch (AxisFault e1) {
			LOG.error("Web Service Call Failed: " + e1.toString());
			crv.setRetStaus(false);
			crv.setErrorMessage(e1.getMessage());
		}
		return crv;
	}

	public void init() {

	}

	private String getCardPartyIdent(String accountNo) throws Exception {
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try {
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con
					.prepareStatement("select string_value from gtp_account_objectdata where account_id = ? and name = 'bo_owner_number'");
			stmt.setString(1, accountNo);

			rs = stmt.executeQuery();
			while (rs.next()) {
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1) {
				throw new GTPException(null, "Account is not unique."
				// + Obfuscation.obfuscate(accountNo)
				// + ""
				);
			}
			if (count == 0) {
				throw new GTPException(null, "Invalid Credit Card Data.");
			} else {
				return accountId;
			}
		} catch (Exception exception) {
			throw exception;
		} finally {
			Utils.closeResources(con, stmt, rs);
		}
	}

	/**
	 * we have the user the account id to get the real credit card number
	 * behind. because credit card account number is masked and there can be
	 * same account number in the same reference.
	 * 
	 * NO NEED TO CALL THIS METHOD AS THE ACCOUNT ID WILL BE STORED IN THE FT'S OBJEDTDATA TABLE. 
	 * 
	 * @param accountNo
	 * @param companyId
	 * @param account_id
	 * @return
	 * @throws Exception
	 */
	public static String getAccountIDFromCounterParty(String accountNo,
			Integer companyId) throws Exception {
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try {
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con
					.prepareStatement("select ac.ACCOUNT_ID,ac.BO_CUST_NUMBER from gtp_account ac,gtp_customer_reference cr where ac.bo_cust_number = cr.REFERENCE and ac.account_no = ? and cr.CUSTOMER_ID = ? ");
			stmt.setString(1, accountNo);
			stmt.setInt(2, companyId);
			

			rs = stmt.executeQuery();
			while (rs.next()) {
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1) {
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo) + " is not unique.");
			}
			if (count == 0) {
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo) + " not found.");
			} else {
				return accountId;
			}
		} catch (Exception exception) {
			throw exception;
		} finally {			
			Utils.closeResources(con, stmt, rs);
		}

	}

	public static String getBrand(String accountNo) throws Exception {
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try {
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con
					.prepareStatement("select string_value from gtp_account_objectdata where account_id = ? and name = 'cc_card_type'");
			stmt.setString(1, accountNo);

			rs = stmt.executeQuery();
			while (rs.next()) {
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1) {
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo) + " is not unique.");
			}
			if (count == 0) {
				throw new GTPException(null, "Account "
						+ Obfuscation.obfuscate(accountNo) + " not found.");
			} else {
				return accountId;
			}
		} catch (Exception exception) {
			throw exception;
		} finally {
			Utils.closeResources(con, stmt, rs);
		}

	}

	public static String getIdentNo(String accountNo) throws Exception {
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		String accountId = null;
		try {
			int count = 0;
			con = PoolBrokerService.getConnection();
			stmt = con
					.prepareStatement("select string_value from gtp_account_objectdata where account_id = ? and name = 'bo_card_id'");
			stmt.setString(1, accountNo);

			rs = stmt.executeQuery();
			while (rs.next()) {
				accountId = rs.getString(1);
				count++;
			}

			if (count > 1) {
				throw new GTPException(null, "Account select is not unique."
				// + Obfuscation.obfuscate(accountNo)
				// + " "
				);
			}
			if (count == 0) {
				throw new GTPException(null, "Invalid Credit Card Data."
				// + Obfuscation.obfuscate(accountNo)
				// + " not found."
				);
			} else {
				return accountId;
			}
		} catch (Exception exception) {
			throw exception;
		} finally {
			Utils.closeResources(con, stmt, rs);
		}

	}

}
