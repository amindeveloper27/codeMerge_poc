package com.misys.portal.cib.interfaces.daemon;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.localization.Localization;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.daemon.Daemon;
import com.misys.portal.core.daemon.DaemonConfig;
import com.misys.portal.core.daemon.DaemonEntry;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.interfaces.core.Environment;
import com.misys.portal.interfaces.core.Interface;
import com.misys.portal.interfaces.services.Interfaces;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.util.TransactionProduct;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.instanceid.Instance;
import com.misys.portal.services.instanceid.InstanceListener;
import com.misys.portal.util.db.adapter.DBAdapter;

/**
 * When a FT sent to T24 don't responding in 30 to 60 minutes, most probablly
 * there is a techicial erro rhappens. to update the FT as rejected and with
 * information as technical error and ask custoemr to check with bank offline.
 * 
 * 
 */
public class AutoRejectionDelayedFTDaemon implements Daemon, InstanceListener {

	private static final Logger LOG = LoggerFactory.getLogger(AutoRejectionDelayedFTDaemon.class);

	private int status = Daemon.STATUS_NOT_PROCESSED;

	private int result = Daemon.RESULT_UNKNOWN;

	private DaemonConfig config = null;

	private DaemonEntry entry = null;

	/**
	 * Get this daemon's configuration.
	 */
	public DaemonConfig getDaemonConfig() {
		return this.config;
	}

	/**
	 * Get the entry for this daemon.
	 */
	public DaemonEntry getDaemonEntry() {
		return this.entry;
	}

	/**
	 * @see Daemon.getMessage()
	 */
	public String getMessage() {
		return null;
	}

	/**
	 * @see Daemon.getResult()
	 */
	public int getResult() {
		return this.result;
	}

	/**
	 * Return the status for this Daemon
	 *
	 * @see Daemon.STATUS_NOT_PROCESSED
	 * @see Daemon.STATUS_PROCESSED
	 * @see Daemon.STATUS_PROCESSING
	 */
	public int getStatus() {
		return this.status;
	}

	/**
	 * Initialize this daemon providing configuration data.
	 */
	public void init(DaemonConfig configArg, DaemonEntry entryArg) {
		this.config = configArg;
		this.entry = entryArg;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.misys.portal.services.instanceid.InstanceListener#instanceChange(boolean)
	 */
	public void instanceChange(boolean bMaster) {
		LOG.info("Instance change message recieved :" + Boolean.valueOf(bMaster));
		// this only from illustration purpose. This event is applicable only for
		// continues running
		// daemon.
		// this process will check is master instance initially itself .
	}

	/**
	 * Retrieves the configuration data and invokes the configured interface(s).
	 *
	 * @throws Exception
	 */
	public void invokeInterface() throws Exception {
		// Go thru the keys to see which ones match XX.interfaces, where XX is the
		// product. This will
		// indicate the products we want to process, and which interfaces to call.
		Set<String> keys = getDaemonConfig().getKeys();
		List<String> resultKeys = new ArrayList<String>();
		for (String key : keys) {
			if (key.matches("[A-Z][A-Z]\\.interfaces")) {
				resultKeys.add(key);
			}
		}
		// now go thru each product, calling the interfaces
		for (String interfaceProperty : resultKeys) {
			String productCode = interfaceProperty.substring(0, 2);
			String interfaceNameList = getDaemonConfig().getParameter(interfaceProperty);
			String dateFieldName = getDaemonConfig().getParameter(productCode + ".date.field");

			// This property is to check if bulk Child FTs should be ignored during Single
			// FT processing.

			String[] interfaceNames = StringUtils.split(interfaceNameList, ',');
			List<TransactionProductFile> transactionFiles = retrieveTransactions(productCode, dateFieldName);
			if (!transactionFiles.isEmpty()) {
				for (TransactionProductFile transactionFile : transactionFiles) {

					if (triggerInterfaces(interfaceNames, transactionFile)) {

						autoRejectionFT(transactionFile);
					} else if (StringUtils
							.isBlank(transactionFile.getTransactionProduct().getBulk_ref_id().getStringValue())) {

						autoRejectionFT(transactionFile);
					}
				}
			}
		}
	}

	/**
	 * Go over all the documents on the system and if refresh them if necessary.
	 */
	public void run() {
		try {
			// check that is master instance
			if (!Instance.isMasterInstance()) {
				LOG.info("Slave instance. not running the DeferredSubmissionDaemon. leaving the daemon.");
				return;
			}
			this.setStatus(Daemon.STATUS_PROCESSING);
			invokeInterface();
			this.setResult(Daemon.RESULT_SUCCESS);
		} catch (Exception e) {
			LOG.error("Exception" + e.getMessage(), e);
			this.setResult(Daemon.RESULT_FAILED);
		} finally {
			this.setStatus(Daemon.STATUS_PROCESSED);
		}
	}

	/**
	 * @see Daemon.setResult(int result)
	 */
	public void setResult(int result) {
		this.result = result;
	}

	/**
	 * Set the status for this Daemon
	 *
	 * @see STATUS_NOT_PROCESSED
	 * @see STATUS_PROCESSED
	 * @see STATUS_PROCESSING
	 */
	public void setStatus(int status) {
		this.status = status;
	}

	/**
	 * Retrieve the transactions from product tables which are eligible for auto
	 * rejection
	 * 
	 * only for FTI
	 *
	 * @param product_code
	 * @param dateFieldName
	 * @param ignoreChildFT
	 * @return {@link List}<{@link TransactionProductFile}>
	 * @throws GTPException
	 */
	protected List<TransactionProductFile> retrieveTransactions(String product_code, String dateFieldName)
			throws GTPException {
		List<TransactionProductFile> transactionFiles = new ArrayList<TransactionProductFile>();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;

		String refId = null;
		String tnxId = null;

		StringBuilder query = new StringBuilder();
		try {

			// Get a connection
			con = PoolBrokerService.getConnection();
			DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
			// not work for future payment...
			Date releaseDTTM2Compare = new Date(System.currentTimeMillis()
					- JetspeedResources.getInt("auto.ft.rejection.wait.in.minutes", 30) * 60 * 1000); // current time -
																										// x default to
																										// be 30.
																										// mins

			// Create query string
			// should avoid future dated payment
			query.append("SELECT REF_ID, TNX_ID, ");
			query.append("SUB_PRODUCT_CODE, ");
			query.append("APPL_DATE FROM GTP_PRODUCT_");
			query.append(product_code);
			query.append("_TNX WHERE TNX_STAT_CODE = ? AND sub_tnx_stat_code != '06' AND "); // the future dated logic is not
																						// from product point of view,
																						// but there is a custom code
																						// changed the sub tnx stat code
																						// to '06'...

			// check the RELEASE_DTTM

			query.append(dbAdapter.toDate(dateFieldName));
			query.append(" <= ? AND ");

			query.append(" sub_tnx_stat_code = ? AND ");
			query.append("PROD_STAT_CODE IS NULL "); // cannot compare as we're not changing it when sending to the
														// other systems.

			// FT in bulk is not applicable here.
			query.append(" AND BULK_REF_ID is null ");

			stmt = con.prepareStatement(dbAdapter.getQueryWithOuterJoins(query.toString()));
			stmt.setString(1, BusinessCodes.N001_02); // only pending transactions, if an in progress response is
														// already received, let's keep wait.

			stmt.setDate(2, releaseDTTM2Compare);
			stmt.setString(3, BusinessCodes.N015_SENT); // as we're sending FT via interface layer (not the deferred
														// submission daemon), still it's N015_SENT.

			rset = stmt.executeQuery();
			TransactionProductFile productFile = null;
			while (rset.next()) {
				refId = rset.getString(1);
				tnxId = rset.getString(2);

				productFile = ProductFactory.newTransactionProductFile(product_code);
				productFile.retrieveFileFromTnx(refId, tnxId);
				transactionFiles.add(productFile);

			}
		} catch (Exception e) {
			if (query.length() <= 0) {
				query.append("No Statement");
			}
			LOG.error(" Exception while retrieving pending transactions. Query: " + query.toString(), e);
			throw new GTPException(null, "Exception while retrieving pending transactions. Query: " + query.toString(),
					e);
		} finally {
			Utils.closeResources(con, stmt, rset);
		}
		return transactionFiles;
	}

	/**
	 * Trigger the configured interfaces.
	 * 
	 * still trigger the interface as it's may require alert the customer as
	 * technical error and refuse...
	 *
	 * @param interfaceNames
	 * @param file
	 * @return {@link Boolean}
	 */
	protected boolean triggerInterfaces(String[] interfaceNames, TransactionProductFile file) {
		boolean returnValue = false;
		try {
			GTPUser user = Utils.retrieveUserData(file.getCtl_user_id().getValue().intValue());
			for (String interfaceName : interfaceNames) {
				Interface intface = Interfaces.getInterface(interfaceName.trim());
				Environment environment = intface.getEnvironment();
				environment.setEntry("language", JetspeedResources.getString("locale.default.language"));
				environment.setEntry(TechnicalResourceProvider.INTERFACE_USER_ENVIRONMENT, user);
				intface.run(file);
				if (LOG.isDebugEnabled()) {
					LOG.debug(" Transaction " + file.getRef_id() + " sent to the interfaces.");
				}
			}
			returnValue = true;
		} catch (Exception e) {
			LOG.error(" Failed to send transaction " + file.getRef_id() + " to the interfaces.", e);
		}
		return returnValue;
	}

	/**
	 * Update the product transactions with Deferred submission status.
	 * 
	 * this approach is not correct, should update database table directly...
	 *
	 * @param transactionFile
	 * @param subTnxStatCode
	 * @throws GTPException
	 */
	protected void autoRejectionFT(TransactionProductFile transactionFile) throws GTPException {

		try {
			TransactionProduct tnxProduct = transactionFile.getTransactionProduct();
			tnxProduct.getSub_tnx_stat_code().setValue(BusinessCodes.N015_SENDING_FAILED);
			tnxProduct.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
			tnxProduct.getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);

			transactionFile.setBo_comment(constructAutoRejectComment(transactionFile));

		} catch (Exception e) {

			LOG.error(" Error while updating pending transaction: " + transactionFile.getRef_id() + "tnx_id"
					+ transactionFile.getTnx_id(), e);
			throw new GTPException(null, " Error while updating pending transaction: " + transactionFile.getRef_id()
					+ "tnx_id" + transactionFile.getTnx_id(), e);
		}

	}

	// To store the reject status in GTP_PRODUCT_NARRATIVE_TNX table.

	protected Narrative constructAutoRejectComment(TransactionProductFile transactionProductFile) {

		Narrative autoRejectionComments = new Narrative();
		autoRejectionComments.getBrch_code().setValue(DefaultResourceProvider.BRANCH_CODE);
		autoRejectionComments.getCompany_id().setValue(transactionProductFile.getCompany_id().getValue());
		autoRejectionComments.getRef_id().setValue(transactionProductFile.getRef_id().getStringValue());
		autoRejectionComments.getTnx_id().setValue(transactionProductFile.getTnx_id().getStringValue());

		transactionProductFile.getBo_comment().getText().setValue(Localization.getString("FT_AUTO_REJECTION_REASON",
				JetspeedResources.getString("locale.default.language")));
		transactionProductFile.getBo_comment().getType_code().setValue(BusinessCodes.N009_NARRATIVE_BO_COMMENT);

		return autoRejectionComments;
	}

}
