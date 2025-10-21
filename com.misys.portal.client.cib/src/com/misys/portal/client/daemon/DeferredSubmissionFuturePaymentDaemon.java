package com.misys.portal.client.daemon;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.common.resources.BusinessCodes;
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
import com.misys.portal.product.util.TransactionProduct;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.instanceid.Instance;
import com.misys.portal.services.instanceid.InstanceListener;
import com.misys.portal.util.db.adapter.DBAdapter;

/**
 * Daemon in charge of sending a submitted transaction through the interfaces at the defined issue date.
 */
public class DeferredSubmissionFuturePaymentDaemon implements Daemon, InstanceListener
{
	private static final Logger LOG = LoggerFactory.getLogger(DeferredSubmissionFuturePaymentDaemon.class);
			
	private static final String LOG_PREFIX = "Deferred Submission daemon: ";

	private int status = Daemon.STATUS_NOT_PROCESSED;

	private int result = Daemon.RESULT_UNKNOWN;

	private DaemonConfig config = null;

	private DaemonEntry entry = null;

	/**
	 * Get this daemon's configuration.
	 */
	public DaemonConfig getDaemonConfig()
	{
		return this.config;
	}

	/**
	 * Get the entry for this daemon.
	 */
	public DaemonEntry getDaemonEntry()
	{
		return this.entry;
	}

	/**
	 * @see Daemon.getMessage()
	 */
	public String getMessage()
	{
		return null;
	}

	/**
	 * @see Daemon.getResult()
	 */
	public int getResult()
	{
		return this.result;
	}

	/**
	 * Return the status for this Daemon
	 * 
	 * @see Daemon.STATUS_NOT_PROCESSED
	 * @see Daemon.STATUS_PROCESSED
	 * @see Daemon.STATUS_PROCESSING
	 */
	public int getStatus()
	{
		return this.status;
	}

	/**
	 * Initialize this daemon providing configuration data.
	 */
	public void init(DaemonConfig configArg, DaemonEntry entryArg)
	{
		this.config = configArg;
		this.entry = entryArg;
	}

	/*
	* (non-Javadoc)
	* @see com.misys.portal.services.instanceid.InstanceListener#instanceChange(boolean)
	*/
	public void instanceChange(boolean bMaster)
	{
		LOG.info("Instance change message recieved in Deferred Submission Future Payment Daemon:" + Boolean.valueOf(bMaster));
		// this only from illustration purpose. This event is applicable only for continues running
		// daemon.
		// this process will check is master instance initially itself .
	}

	public void invokeInterface() throws Exception
	{
		// Go thru the keys to see which ones match XX.interfaces,
		// where XX is the product. This will indicate the products
		// we want to process, and which interfaces to call.
		Set<String> keys = getDaemonConfig().getKeys();
		ArrayList<String> resultKeys = new ArrayList<String>();
		for (String key : keys)
		{
			if (key.matches("[A-Z][A-Z]\\.interfaces"))
			{
				resultKeys.add(key);
			}
		}

		// now go thru each product, calling the interfaces
		for (String interfaceProperty : resultKeys)
		{
			String productCode = interfaceProperty.substring(0, 2);
			String interfaceNameList = getDaemonConfig().getParameter(interfaceProperty);
			String dateFieldName = getDaemonConfig().getParameter(productCode + ".date.field");
			if ((dateFieldName == null) || "".equals(dateFieldName.trim()))
			{
				dateFieldName = "iss_date"; // default to iss_date
			}
			String[] interfaceNames = StringUtils.split(interfaceNameList, ',');
			List<TransactionProductFile> transactionFiles = retrieveTransactions(
					productCode,
						dateFieldName);
			for (TransactionProductFile transactionFile : transactionFiles)
			{
				if (triggerInterfaces(interfaceNames, transactionFile))
				{
					updateTransaction(transactionFile, BusinessCodes.N015_SENT_TO_BANK , BusinessCodes.N004_CONTROLLED);
				}
				else
				{
					updateTransaction(transactionFile, BusinessCodes.N015_SENDING_FAILED , BusinessCodes.N004_CONTROLLED);
				}
			}
		}

	}

	/**
	 * Go over all the documents on the system and if refresh them if necessary.
	 */
	public void run()
	{
		try
		{
			// check that is master instance
			if (!Instance.isMasterInstance())
			{
				// slave instance. not running the CleanOrphanAttachmentDaemon
				LOG.info( "slave instance. not running the DeferredSubmissionDaemon. leaving the daemon.");

				return;
			}
			this.setStatus(Daemon.STATUS_PROCESSING);
			invokeInterface();
			this.setResult(Daemon.RESULT_SUCCESS);
		}
		catch (Exception e)
		{
			new GTPException(null, LOG_PREFIX + "Exception", e);
			this.setResult(Daemon.RESULT_FAILED);

		}
		finally
		{
			this.setStatus(Daemon.STATUS_PROCESSED);
		}
	}

	/**
	 * @see Daemon.setResult(int result)
	 */
	public void setResult(int result)
	{
		this.result = result;
	}

	/**
	 * Set the status for this Daemon
	 * 
	 * @see STATUS_NOT_PROCESSED
	 * @see STATUS_PROCESSED
	 * @see STATUS_PROCESSING
	 */
	public void setStatus(int status)
	{
		this.status = status;
	}

	private void debug(String message)
	{
		LOG.debug(LOG_PREFIX + message);
	}

	private void error(String message, Exception e)
	{
		LOG.error(LOG_PREFIX + message, e);
	}

	private List<TransactionProductFile> retrieveTransactions(String product_code, String dateFieldName)
			throws GTPException
	{
		ArrayList<TransactionProductFile> transactionFiles = new ArrayList();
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
			query.append("SELECT REF_ID, TNX_ID FROM GTP_PRODUCT_");
			query.append(product_code);
			query.append("_TNX WHERE TNX_STAT_CODE = ? AND ");
			query.append(dbAdapter.toDate(dateFieldName));
			query.append(" <= ? AND SUB_TNX_STAT_CODE = ? ");
			stmt = con.prepareStatement(dbAdapter.getQueryWithOuterJoins(query.toString()));
			stmt.setString(1, BusinessCodes.N004_UNCONTROLLED);
			stmt.setDate(2, filterDate);
			stmt.setString(3, BusinessCodes.N015_POST_DATED); // Receive the Post Dated Transaction only
			rset = stmt.executeQuery();

			TransactionProductFile productFile = null;

			while (rset.next())
			{
				String refId = rset.getString(1);
				String tnxId = rset.getString(2);
				productFile = ProductFactory.newTransactionProductFile(product_code);
				productFile.retrieveFileFromTnx(refId, tnxId);
				transactionFiles.add(productFile);
			}
		}
		catch (Exception e)
		{
			if (query.length() <= 0)
			{
				query.append("No Statement");
			}
			error(" Exception while retrieving pending transactions. Query: " + query.toString(), e);
			throw new GTPException(null, LOG_PREFIX
					+ " Exception while retrieving pending transactions. Query: "
						+ query.toString(), e);
		}
		finally
		{
			Utils.closeResources(con, stmt, rset);
		}
		return transactionFiles;
	}

	private boolean triggerInterfaces(String[] interfaceNames, TransactionProductFile file)
	{
		GTPUser user;
		try
		{
			user = Utils.retrieveUserData(file.getCtl_user_id().getValue().intValue());
			for (String interfaceName : interfaceNames)
			{
				Interface intface = Interfaces.getInterface(interfaceName.trim());
				Environment environment = intface.getEnvironment();
				environment.setEntry("language", JetspeedResources.getString("locale.default.language"));
				environment.setEntry(TechnicalResourceProvider.INTERFACE_USER_ENVIRONMENT, user);

				intface.run(file);
				if (LOG.isDebugEnabled())
				{
					debug(" Transaction " + file.getRef_id() + " sent to the interfaces.");
				}
			}
			return true;
		}
		catch (Exception e)
		{
			error(" Failed to send transaction " + file.getRef_id() + " to the interfaces.", e);
			return false;
		}
	}

	// When update the Future payment transactions status, update the tnxStatusCode from 02 to 03
	// Otherwise the future payment transaction is posted to bank , but still display in Edit/Pending Transaction screen.
	private void updateTransaction(TransactionProductFile transactionFile, String subTnxStatCode, String tnxStatusCode)
			throws GTPException
	{
		try
		{
			PoolBrokerService.beginTransaction();
			TransactionProduct tnxProduct = transactionFile.getTransactionProduct();
			tnxProduct.getSub_tnx_stat_code().setValue(subTnxStatCode);
			tnxProduct.getTnx_stat_code().setValue(tnxStatusCode);
			tnxProduct.saveIntoDB();
			PoolBrokerService.commitTransaction();
		}
		catch (Exception e)
		{
			try
			{
				PoolBrokerService.rollbackTransaction();
			}
			catch (Exception ee)
			{
				error(" Error while updating pending transaction: " + transactionFile.getRef_id(), ee);
				throw new GTPException(null, LOG_PREFIX
						+ " Error while updating pending transaction: "
							+ transactionFile.getRef_id(), ee);
			}
		}
	}
	
}
