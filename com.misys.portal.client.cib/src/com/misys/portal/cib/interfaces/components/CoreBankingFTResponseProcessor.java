package com.misys.portal.cib.interfaces.components;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.services.db.PoolBrokerService;

public class CoreBankingFTResponseProcessor extends AbstractObjectProducer implements ObjectConsumer {

	private static final Log LOG = LogFactory.getLog(CoreBankingFTResponseProcessor.class);

	public void handle(Object object) throws InterfaceException {

		if (object instanceof CoreBankingFTResponse) {
			try {
				CoreBankingFTResponse model = (CoreBankingFTResponse) object;
				if (StringUtils.startsWithIgnoreCase(model.getFccReferenceId(), BusinessCodes.N001_FT)) {
					process(object);
				}
			} catch (Exception e) {
				LOG.error("Exception ", e);
			}
		} else {
			LOG.info("Object is not an instanceof CoreBankingFTResponse or FT");
			fire(object);
		}

	}

	// To store the reject status in GTP_PRODUCT_NARRATIVE_TNX table.

	public static Narrative constructBOComment(FundTransferFile fundTransfer) {

		Narrative backofficeComment = new Narrative();
		backofficeComment.getBrch_code().setValue(DefaultResourceProvider.BRANCH_CODE);
		backofficeComment.getCompany_id().setValue(fundTransfer.getCompany_id().getValue());
		backofficeComment.getRef_id().setValue(fundTransfer.getRef_id().getStringValue());
		backofficeComment.getTnx_id().setValue(fundTransfer.getTnx_id().getStringValue());

		return backofficeComment;
	}

	/**
	 * to process the response
	 * 
	 * @param object
	 * @throws Exception
	 */
	public void process(Object object) throws Exception {
		CoreBankingFTResponse coreBankingFTResponse = (CoreBankingFTResponse) object;

		FundTransferFile file = new FundTransferFile();

		String referenceId = coreBankingFTResponse.getFccReferenceId();
		String tnxId = retrieveTnxIdFromRefId(referenceId, BusinessCodes.N001_FT, BusinessCodes.N002_NEW);
		if (StringUtils.isEmpty(tnxId)) {
			LOG.error("not be able to locate pending and in progress transaction for the FT reference: " + referenceId);
			throw new GTPException(
					"not be able to allocate pending and in progress transaction with the reference id. ");
		}

		String recordStatus = coreBankingFTResponse.getRecordStatus();
		String rejectReason = coreBankingFTResponse.getRejectReason();
		String t24RefNo = coreBankingFTResponse.getT24RefNo();

		try {
			file.retrieveFileFromTnx(referenceId, tnxId);

			// to avoid overriding
			if (StringUtils.isNotEmpty(t24RefNo)) {
				file.getBo_ref_id().setValue(t24RefNo);
			}

			if (recordStatus
					.equalsIgnoreCase(JetspeedResources.getString("notify.transaction.status.approved", "APPROVED"))) {

				if (rejectReason != null && !rejectReason.isEmpty()) {
					file.setBo_comment(constructBOComment(file));
					file.getBo_comment().getText().setValue(rejectReason.trim());
					file.getBo_comment().getType_code().setValue(BusinessCodes.N009_NARRATIVE_BO_COMMENT);
				} else {
					LOG.info(" Reject reason is empty for ref_id: " + referenceId + " and t24RefNo: " + t24RefNo);
				}
				file.getProd_stat_code().setValue(BusinessCodes.N005_NEW);
				file.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);

			} else if (recordStatus
					.equalsIgnoreCase(JetspeedResources.getString("notify.transaction.status.rejected", "REJECTED"))) {
				if (rejectReason != null && !rejectReason.isEmpty()) {
					file.setBo_comment(constructBOComment(file));
					file.getBo_comment().getText().setValue(rejectReason.trim());
					file.getBo_comment().getType_code().setValue(BusinessCodes.N009_NARRATIVE_BO_COMMENT);
				} else {
					LOG.info(" Reject reason is empty for ref_id: " + referenceId + " and t24RefNo: " + t24RefNo);
				}

				file.getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);
				file.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
				// file.getSub_tnx_stat_code().setValue(BusinessCodes.N015_SENT);
			} else if (recordStatus.equalsIgnoreCase(
					JetspeedResources.getString("notify.transaction.status.inprogress", "INPROGRESS"))) {

				if (rejectReason != null && !rejectReason.isEmpty()) {
					file.setBo_comment(constructBOComment(file));
					file.getBo_comment().getText().setValue(rejectReason.trim());
					file.getBo_comment().getType_code().setValue(BusinessCodes.N009_NARRATIVE_BO_COMMENT);
				} else {
					LOG.info(" Reject reason is empty for ref_id: " + referenceId + " and t24RefNo: " + t24RefNo);
				}
				file.getProd_stat_code().setValue(BusinessCodes.N005_INPROGRESS);
				file.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
				// file.getSub_tnx_stat_code().setValue(BusinessCodes.N015_SENT);
			} else {

				LOG.info(" Processing status " + recordStatus + "not handled " + referenceId);
				// for those only update the attachment, don't send to the next component.
				// case 01965203
				return;
			}

			updateBoDateTime(file);
			fire(file);

		} catch (GTPException e) {
			LOG.error("Exception ", e);
		}

	}

	/**
	 * to set the bo time of the transaction.
	 * 
	 * @param file
	 */
	public static void updateBoDateTime(TransactionProductFile file) {
		file.getTransactionProduct().getBo_release_dttm().setValue(new Timestamp(System.currentTimeMillis()));
		file.getTransactionProduct().getBo_inp_dttm().setValue(new Timestamp(System.currentTimeMillis()));
		file.getBo_release_dttm().setValue(new Timestamp(System.currentTimeMillis()));
		file.getBo_inp_dttm().setValue(new Timestamp(System.currentTimeMillis()));
	}

	/**
	 * to retrieve the tnx id using the core methods.
	 * 
	 * @param ref_id
	 * @param product_code
	 * @param tnx_type_code
	 * @return
	 * @throws Exception
	 */
	protected String retrieveTnxIdFromRefId(String ref_id, String product_code, String tnx_type_code)
			throws Exception {
		Connection connection = PoolBrokerService.getConnection();
		PreparedStatement statement = null;
		ResultSet resultSet = null;

		try {
			// let's just get the last one.
			StringBuilder query = new StringBuilder();
			query.append("select max(P.TNX_ID) from ")
					.append(ProductFactory.getTransactionTableName(product_code.toUpperCase()))
					.append(" P where P.REF_ID = ?").append(" and P.TNX_TYPE_CODE= ?");
			statement = connection.prepareStatement(query.toString());
			List<Object> bindvalues = new ArrayList<Object>();
			bindvalues.add(ref_id);
			bindvalues.add(tnx_type_code);

			Utils.bindValueToPreparedStatement(statement, bindvalues);
			resultSet = statement.executeQuery();
			String result = null;
			if (resultSet.next()) {
				result = resultSet.getString(1);

			}

			return result;
		} catch (Exception e) {
			LOG.error(e.toString(), e);
			throw e;
		} finally {
			Utils.closeResources(connection, statement, resultSet);
		}

	}

}
