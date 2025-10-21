package com.misys.portal.cib.interfaces.components;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Date;

import org.apache.commons.lang.StringUtils;

import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.CompanyNotFoundException;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.util.MasterProductFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.services.db.PoolBrokerService;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Splits the Bulk into FTs
 * 
 * @author veenajym
 *
 */
public class ClientBulkStatusProcessor extends AbstractObjectProducer implements ObjectConsumer
{
	
	private final static Log LOG = LogFactory.getLog(ClientBulkStatusProcessor.class);
	
	public static final String SQL_BK_UPDATE_STAT_CODES = " UPDATE "
			+ TechnicalResourceProvider.TABLE_PRODUCT_BK_TNX
				+ " SET tnx_stat_code = ?  , prod_stat_code = ?, sub_tnx_stat_code =? ,bo_inp_dttm =?,bo_release_dttm =? WHERE ref_id = ? AND tnx_id = ? ";
	
	public static final String SQL_BK_UPDATE_BO_COMMENT = " UPDATE "
			+ TechnicalResourceProvider.TABLE_PRODUCT_NARRATIVE_TNX
				+ " SET TEXT = ?  where ref_id = ? and type_code = ? ";

	
	public void handle(Object object) throws InterfaceException
	{
		LOG.info(ClientBulkStatusProcessor.class+ "Inside handle() method");
		try
		{
			if (object instanceof FundTransferFile)
			{
				
				FundTransferFile ftFile =(FundTransferFile)object;				
			    if( StringUtils.isNotEmpty(ftFile.getFundTransfer().getBulk_ref_id().getValue()) && StringUtils.isNotEmpty(ftFile.getFundTransfer().getBulk_tnx_id().getValue()))
			    		{			    	      
			    	           String bulkRef=ftFile.getFundTransfer().getBulk_ref_id().getValue();
			    	           String bulktnxRef=ftFile.getFundTransfer().getBulk_tnx_id().getValue();
		    	        	   BulkFile fileFromDB = new BulkFile();
		    	        	   fileFromDB.setChildTnxLoaded(true);
							   fileFromDB.retrieveFileFromTnx(bulkRef, bulktnxRef);
		    	        	   setStatus(fileFromDB);	
		    	        	   fire(fileFromDB);
			    		}
					    else
					    {
					    	 //Dont triger a component
		    	        	  return;
					    }
					
			}
			else
			{
				 //Dont triger a component
	        	  return;
			}
		}
		catch (Exception e)
		{
			
			GTPException.log("An error occurred while reading bulkfile:" + ClientBulkStatusProcessor.class, e);
			throw new InterfaceException(e);
		}
	
		
	}
	public static void updateBKstatus(BulkFile bulkFile , String bo_comment) throws GTPException
	{
		updateBKstatus(bulkFile);
		updateBKstatus(bulkFile.getBulk().getRef_id().getValue(),bo_comment);
	}

	public static int updateBKstatus(BulkFile bulkFile ) throws GTPException
	{
		String bankName = bulkFile.getIssuing_bank().getAbbv_name().toString();
		GTPCompany bank;
		Date date = null;

		try
		{
			bank = GTPSecurity.getCompany(bankName);
			date = Utils.getUserDateTime(bank.getTimeZone());
		}
		catch (CompanyNotFoundException e)
		{
			LOG.error("Company doesn't exist", e);
		}
		catch (GTPException e)
		{
			LOG.error("Company doesn't exist", e);
		}
		
		Connection con = null;
		PreparedStatement preparedStmt = null;
		try
		{
			con = PoolBrokerService.getConnection();
			preparedStmt = con.prepareStatement(SQL_BK_UPDATE_STAT_CODES);

			preparedStmt.setString(1, bulkFile.getBulk().getTnx_stat_code().getValue());
			preparedStmt.setString(2, bulkFile.getBulk().getProd_stat_code().getValue());
			preparedStmt.setString(3, bulkFile.getBulk().getSub_tnx_stat_code().getValue());			
			preparedStmt.setTimestamp(4, (Timestamp) (date!=null?new Timestamp(date.getTime()):""));
			preparedStmt.setTimestamp(5, (Timestamp) (date!=null?new Timestamp(date.getTime()):""));
			preparedStmt.setString(6, bulkFile.getBulk().getRef_id().getValue());
			preparedStmt.setString(7, bulkFile.getBulk().getTnx_id().getValue());
			int result = preparedStmt.executeUpdate();

			return result;
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt);
		}

	}
	public static int updateBKstatus( String bulkref, String bo_comment) throws GTPException
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		try
		{
			con = PoolBrokerService.getConnection();
			preparedStmt = con.prepareStatement(SQL_BK_UPDATE_BO_COMMENT);

			preparedStmt.setString(1, bo_comment);
			preparedStmt.setString(2, bulkref);
			preparedStmt.setString(3, BusinessCodes.N009_NARRATIVE_BO_COMMENT);			

			int result = preparedStmt.executeUpdate();

			return result;
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt);
		}

	}
	


	
	/**
	 * set transaction status
	 * @throws GTPException 
	 * @throws InterfaceException 
	 * 
	 * Take below logic:
	 * 1. If not all transaction got approved or rejected, don't change the status.
	 * 2. If all transaction got approved or reject do below:
	 * 	2.1 If all transaction got approved, update BK status to New , add comments 'Approved'
	 * 	2.2 If all transaction got reject, update BK status to Rejected add comments 'Rejected'
	 * 	2.3 If mixed, update BK status to Partical Approved add comments 'Partical Approved' 
	 */
	private void setStatus(BulkFile bkFile) throws GTPException, InterfaceException {
		
		int approved_num = 0; // count approved FT transactions
		
		int rejected_num = 0; // count rejected FT transactions
		
		int total_num = 0; // count total FT transactions
		
		for (TransactionProductFile ftFile : bkFile.getProduct_file_set()) {
			 if (BusinessCodes.N005_REJECTED.equals(ftFile
					.getProd_stat_code().getStringValue())) {
				LOG.debug(ClientBulkStatusProcessor.class+
						"FT Transaction " + ftFile.getRef_id()
								+ " which in Bulk " + bkFile.getRef_id()
								+ "is rejected by backoffice!");
				rejected_num++;
			}
			 if (BusinessCodes.N005_NEW.equals(ftFile
						.getProd_stat_code().getStringValue())) {
					LOG.debug(ClientBulkStatusProcessor.class+
							"FT Transaction " + ftFile.getRef_id()
									+ " which in Bulk " + bkFile.getRef_id()
									+ "is approved by backoffice!");
					approved_num++;
				}
			 
		}

		total_num = bkFile.getProduct_file_set().size();
		LOG.info(ClientBulkStatusProcessor.class+
				"Bulk transaction " + bkFile.getRef_id() + " totaly have "
						+ bkFile.getProduct_file_set().size()
						+ " FT transactions.");
		
		LOG.info(ClientBulkStatusProcessor.class+
				"Bulk transaction " + bkFile.getRef_id() + " totaly have "
						+ approved_num
						+ " FT transactions which not processed by backoffice.");
		LOG.info(ClientBulkStatusProcessor.class+
				"Bulk transaction " + bkFile.getRef_id() + " totaly have "
						+ rejected_num
						+ " FT transactions which rejected by backoffice.");
		
		if( (approved_num + rejected_num) == total_num)
		{
			if(approved_num == total_num)	// apply logic 2.1
			{
				LOG.info(ClientBulkStatusProcessor.class+ "Change bulk transaction "
						+ bkFile.getRef_id() + " status to be N015_IN_PROCESS for "
						+ approved_num
						+ " FT transactions are not processed by backoffice.");
				setDate(bkFile);
				bkFile.getProd_stat_code().setValue(BusinessCodes.N005_NEW);
				bkFile.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
				saveFile(bkFile , "Approved");
			}
			else if( rejected_num == total_num)	// apply logic 2.2
			{
				LOG.info(ClientBulkStatusProcessor.class+ "Change bulk transaction "
						+ bkFile.getRef_id() + " status to be N005_REJECTED for "
						+ approved_num
						+ " FT transactions are not processed by backoffice.");
				bkFile.getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);
				bkFile.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
				updateBKstatus(bkFile , "Rejected");
			}
			else // apply logic 2.3
			{
				LOG.info(ClientBulkStatusProcessor.class+ "Change bulk transaction "
						+ bkFile.getRef_id() + " status to be N015_IN_PROCESS for "
						+ approved_num
						+ " FT transactions are not processed by backoffice.");
				bkFile.getProd_stat_code().setValue(BusinessCodes.N005_PART_APPROVED);
				bkFile.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
				updateBKstatus(bkFile , "Partial Approved");
			}
		}
	
	}
	

	private void saveFile(BulkFile bkFile, String message) throws InterfaceException
	{
		
		String bankName = bkFile.getIssuing_bank().getAbbv_name().toString();
		GTPCompany bank;
		Date date = null;
		
		if(!message.isEmpty())
		{
			// Populating the Narrative Bo_Comment
			bkFile.getBo_comment().getBrch_code()
					.setValue(bkFile.getBrch_code().getValue());
			bkFile.getBo_comment().getTnx_id()
					.setValue(bkFile.getTnx_id().getValue());
			bkFile.getBo_comment().getRef_id()
					.setValue(bkFile.getRef_id().getValue());
			bkFile.getBo_comment().getCompany_id()
					.setValue(bkFile.getCompany_id().getValue());
			bkFile.getBo_comment().getType_code()
					.setValue(BusinessCodes.N009_NARRATIVE_BO_COMMENT);
			bkFile.getBo_comment()
			.getText()
			.setValue(
					message);
		}
		

		if (LOG.isDebugEnabled())
		{
			LOG.debug("Attempt to save the file (ref_id/tnx_id/bo_ref_id/cust_ref_id): "
					+ bkFile.getRef_id()
						+ '/'
						+ bkFile.getTnx_id()
						+ '/'
						+ bkFile.getBo_ref_id()
						+ '/'
						+ bkFile.getCust_ref_id());
		}

		try
		{
			bank = GTPSecurity.getCompany(bankName);
			date = Utils.getUserDateTime(bank.getTimeZone());
			
			Timestamp currentDate = new Timestamp(date.getTime());
			bkFile.getTransactionProduct()
					.getBo_release_dttm()
						.setValue(new Timestamp(currentDate.getTime()));
			bkFile.getTransactionProduct()
					.getBo_inp_dttm()
					.setValue(new Timestamp(currentDate.getTime()));
			bkFile.setChildTnxLoaded(false);
			bkFile.getProduct_file_set(true);
			bkFile.setApprovedChildFTRecordsToBulk();
			// Save transaction
			bkFile.save();

			
			String operation = null;
			boolean isBank = false, isSigned = false;

			
			 if (BusinessCodes.N004_ACKNOWLEDGED.equals(bkFile.getTnx_stat_code().getValue()))
			{
				operation = BindingCodesResourceProvider.OPERATION_SUBMIT;
				isBank = true;
				isSigned = true;
			}
			
			

			if (bkFile.canCreateMaster(operation, isBank, isSigned))
			{
	 	 	 	    // Create a master File
	 	 		   	MasterProductFile masterFile = ProductFactory.newMasterProductFile(bkFile);		 	 		   	
	 	 		   	// Save Master File
	 	 		   	masterFile.save();
			}
		}
		catch (Exception e)
		{
			LOG.error(
					"Save File, Unable to Save Transaction:" + bkFile.getRef_id() + '/' + bkFile.getTnx_id(),
						e);
			throw new InterfaceException(e);
		}
	
		
	}
	private void setDate(BulkFile bkFile) {
		String bankName = bkFile.getIssuing_bank().getAbbv_name().toString();
		GTPCompany bank;
		Date date = null;

		try
		{
			bank = GTPSecurity.getCompany(bankName);
			date = Utils.getUserDateTime(bank.getTimeZone());
		}
		catch (CompanyNotFoundException e)
		{
			LOG.error("Company doesn't exist", e);
		}
		catch (GTPException e)
		{
			LOG.error("Company doesn't exist", e);
		}
		
		Timestamp currentDate = (Timestamp) (date!=null?new Timestamp(date.getTime()):"");
		bkFile.getTransactionProduct().getBo_release_dttm().setValue(
				new Timestamp(currentDate.getTime()));
		bkFile.getTransactionProduct().getBo_inp_dttm().setValue(
				new Timestamp(currentDate.getTime()));
	}

}
