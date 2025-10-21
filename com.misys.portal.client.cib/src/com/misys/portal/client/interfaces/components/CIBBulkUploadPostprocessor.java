package com.misys.portal.client.interfaces.components;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.UnknownEntityException;
import org.json.JSONException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.ft.common.FundTransfer;
import com.misys.portal.cash.product.ft.common.FundTransferFile;
import com.misys.portal.client.common.tools.ClientUtils;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.BulkReference;
import com.misys.portal.common.bulk.BulkReferencesSet;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.ObjectData;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.currency.CurrencyData;
import com.misys.portal.common.currency.RateNotFoundException;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.interfaces.core.Environment;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.interfaces.incoming.BulkUploadHolder;
import com.misys.portal.interfaces.services.bulk.upload.BulkFileUploadValidationService;
import com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService;
import com.misys.portal.product.bk.common.Bulk;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.bk.error.BulkErrorLevel;
import com.misys.portal.product.bk.util.BulkUtils;
import com.misys.portal.product.bk.validation.ErrorHandler;
import com.misys.portal.product.common.Counterparty;
import com.misys.portal.product.common.ProductError;
import com.misys.portal.product.common.ValidationStep;
import com.misys.portal.product.se.common.SecureEmail;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.generator.ReferenceIdGenerator;
import com.misys.portal.product.util.generator.TransactionIdGenerator;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.systemfeatures.common.StaticAccount;

/**
 * This class is used to receive the bulk holder and get the SE file from environment and then update the
 * SE file into the bulk holder. Updated bulk holder will be passed as an input to the next component
 *
 */
public class CIBBulkUploadPostprocessor extends AbstractObjectProducer 
{

	protected static final Logger LOG = LoggerFactory.getLogger(CIBBulkUploadPostprocessor.class);

	private static final String INTERFACE_PRODUCT_ENVIRONMENT = "product";

	private static final String PAB_FLAG = "pab_flag";
	
	private static final String V00013 = "V00013";

	private static final String SQL_BANK_DATA_FORM_BANK_AND_BRANCH = "select name, bank_name, city, country, address, postCode, bank_code, branch, bic from "
			+ TechnicalResourceProvider.TABLE_BANK_DATA
				+ " where type = '02' and bank_code = ?  and branch = ? ";

	private static final String SQL_INTER_BANK_DATA = "select name, bank_name, city, country, address, postCode, bank_code, branch, bic from "
			+ TechnicalResourceProvider.TABLE_BANK_DATA
				+ " where type = '01' and bic = ? ";

	private static final String SQL_BANK_BRANCH_DATA = "select branch_address_line_1, branch_address_line_2, branch_dom from "
			+ TechnicalResourceProvider.TABLE_MASTER_ACCOUNT
				+ " where account_no = ?  and company_id = ?  and product_type=? and counterparty_name=?";

	private static final String FLEXIFORMAT = "FLEXI";
	
	private static final String USER_ACCOUNT_VALID_DEBIT_FLAG = "SELECT CONTEXT_VALUE FROM "
			+ TechnicalResourceProvider.TABLE_USER_ACCOUNT
				+ " WHERE CONTEXT_VALUE = ?"
				+ " AND USER_ID = ?"
				+ " AND ACCOUNT_ID IN (SELECT ACCOUNT_ID FROM "
				+ TechnicalResourceProvider.TABLE_ACCOUNT
				+ " WHERE GTP_ACCOUNT.ACCOUNT_NO = ?) and CONTEXT_KEY='product' ";
	
	private static final String INTERMEDIARY_BANK_SWIFT_BIC_CODE = "intermediary_bank_swift_bic_code";

//	public void handle(Object object) throws InterfaceException
//	{
//		LOG.debug(" Start of the processing");
//		BulkUploadHolder bkUploadHolder = null;
//		if (object instanceof BulkUploadHolder)
//		{
//			bkUploadHolder = (BulkUploadHolder) object;
//			Environment environment = getEnvironment();
//			SecureEmailFile file = (SecureEmailFile) environment.getEntry(INTERFACE_PRODUCT_ENVIRONMENT);
//			if (LOG.isDebugEnabled())
//			{
//				LOG.debug("Retrieved SE File object from Envivronment");
//			}
//			// Set SE file into Bulk Holder object
//			bkUploadHolder.setSeFile(file);
//			if (bkUploadHolder.getListOfTransactionProductFiles().size() > 0)
//			{
//				try
//				{
//					performAdditionalProcess(bkUploadHolder);
//				}
//				catch (GTPException e)
//				{
//					throw new InterfaceException(e);
//				}
//			}
//			else
//			{
//				// The bulk is empty, parsing failed
//				try
//				{
//					LOG.info(" the bulk could not be parsed, or contains no transactions -  End of the processing");
//					ErrorHandler.createError(file, "F0002", BulkErrorLevel.FILE_LEVEL_ERROR);
//					// update the file status as rejected as this cannot be repaired
//					file.getSecureEmail().getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);
//				}
//				catch (GTPException e)
//				{
//					throw new InterfaceException(e);
//				}
//			}
//		}
//		else
//		{
//			String msg = "CIBBulkUploadPostprocessor - The object: "
//					+ object
//						+ " is not a GTP transaction product.";
//			LOG.error(msg);
//			throw new InterfaceException(msg);
//		}
//		LOG.debug("End of the processing");
//		// Fire the Bulk Holder object as input to the next component to process further.
//		fire(bkUploadHolder);
//	}
//
//	/**
//	 * @param bkUploadHolder
//	 * @throws GTPException
//	 */
//	private void performAdditionalProcess(BulkUploadHolder bkUploadHolder) throws GTPException
//	{
//		LOG.info(" performAdditionalProcess -  Start of the processing");
//		SecureEmailFile seFile = bkUploadHolder.getSeFile();
//		Iterator<TransactionProductFile> itr = bkUploadHolder.getListOfTransactionProductFiles()
//				.iterator();
//		while (itr.hasNext())
//		{
//			BulkFile bkFile = (BulkFile) itr.next();
//			
//			populateBulkFields(bkFile, seFile);
//			// seFile.getTnx_val_date().setValue(bkFile.getBulk().getValue_date().getValue());
///*			if (!(seFile.getSecureEmail().getApplicant_act_no() != null && seFile.getSecureEmail()
//					.getAccount() != null))
//			{
//				populateSeFields(bkFile, seFile);
//			}*/
//
//		}
//		// TODO depends upon the type of error decide SE is accepted or rejected
//		if (seFile.getErrors().size() > 0)
//		{
//			LOG.info(" SE File got errors due to which bulks not getting created and marking SE as rejected");
//			seFile.getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);
//			seFile.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
//			// if the se file has error do not create the bulk
//			BulkUploadFileFormatService fomatService = (BulkUploadFileFormatService) TurbineServices
//					.getInstance()
//					.getService(
//							com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService.SERVICE_NAME);
//			if (!fomatService.getServiceFormat().equals(FLEXIFORMAT))
//			{
//				bkUploadHolder.getListOfTransactionProductFiles().clear();
//			}
//		}
//		else
//		{
//			if (bkUploadHolder.getListOfTransactionProductFiles().size() > 0
//					&& ((BulkFile) bkUploadHolder.getListOfTransactionProductFiles().get(0))
//							.getProduct_file_set()
//							.size() == 0)
//			{
//				LOG.info(" As there are not detailed transactions bulks are not getting created and marking SE as rejected");
//				ErrorHandler.createError(seFile, "T0110", BulkErrorLevel.TRANSACTION_LEVEL_ERROR);
//				seFile.getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);
//				seFile.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
//				// if the se file has error do not create the bulk
//				bkUploadHolder.getListOfTransactionProductFiles().clear();
//			}
//			else
//			{
//				LOG.info(" SE File Successfully processed.");
//				seFile.getProd_stat_code().setValue(BusinessCodes.N005_NEW);
//				seFile.getTnx_stat_code().setValue(BusinessCodes.N004_ACKNOWLEDGED);
//				// Once SE is successful, update its release date and time, bo release dttm since SE
//				// (Bulk Upload) is auto approval
//				Date date = new Date();
//				seFile.getRelease_dttm().setValue(new Timestamp(date.getTime()));
//				seFile.getBo_release_dttm().setValue(new Timestamp(date.getTime()));
//			}
//		}
//		LOG.info(" performAdditionalProcess -  End of the processing");
//	}
//
//	/**
//	 * Retrieve Bank Details based on BankCode and Branch
//	 *
//	 * @param Bankcode
//	 * @return
//	 * @throws JSONException
//	 */
//	private void populateBankDetailsByBankCodeAndBranch(Counterparty cpty, String bankCode,
//			String branch)
//	{
//		LOG.info(" populateBankDetailsByBankCodeAndBranch - Start.");
//		// get keys based on the values
//		Connection con = null;
//		PreparedStatement preparedStmt = null;
//		ResultSet rset = null;
//		try
//		{
//			// get a connection to the db
//			con = PoolBrokerService.getConnection();
//			String query = SQL_BANK_DATA_FORM_BANK_AND_BRANCH;
//			// execute
//			preparedStmt = con.prepareStatement(query);
//			preparedStmt.setString(1, bankCode);
//			preparedStmt.setString(2, branch);
//			rset = preparedStmt.executeQuery();
//			// get the key values
//			if (rset.next())
//			{
//				cpty.getCpty_branch_name().setValue(rset.getString(1));
//				cpty.getCpty_bank_name().setValue(rset.getString(2));
//				cpty.getCpty_branch_code().setValue(rset.getString(8));
//			}
//		}
//		catch (Exception e)
//		{
//			LOG.info(" populateBankDetailsByBankCodeAndBranch", e);
//		}
//		finally
//		{
//			Utils.closeResources(con, preparedStmt, rset);
//		}
//		LOG.info(" populateBankDetailsByBankCode - End.");
//	}
//
//	/**
//	 * Populates the BulkFile object with fields from the secure email
//	 *
//	 * @param bkFile The BulkFile to be populated
//	 * @param seFile the SecureEmailFile to get the data from
//	 * @throws GTPException
//	 */
//	private void populateBulkFields(BulkFile bkFile, SecureEmailFile seFile) throws GTPException
//	{
//		LOG.info("populateBulkFields -  Populating the bulk with data from the Secure Email");
//		SecureEmail se = seFile.getSecureEmail();
//		ObjectData seObjData = se.getObjectData();
//		Bulk bk = bkFile.getBulk();
//		ObjectData bkObjData = bk.getObjectData();
//		BulkUploadFileFormatService fomatService = (BulkUploadFileFormatService) TurbineServices
//				.getInstance()
//				.getService(
//						com.misys.portal.interfaces.services.bulk.upload.BulkUploadFileFormatService.SERVICE_NAME);
//		
//		if(fomatService.getServiceFormat().equals(FLEXIFORMAT))
//		{
//			StringField amendField = (StringField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_STRING);
//			amendField.setName("amendable");
//			amendField.setValue("N");
//			seFile.getSecureEmail().getObjectData().removeField("amendable");
//			seFile.getSecureEmail().getObjectData().addField("amendable", amendField);
//		}
//		// Generate and update the Bulk Ref id and tnx id
//		bkFile.getRef_id().setValue(ReferenceIdGenerator.generate(BusinessCodes.N001_BK));
//		bkFile.getTnx_id().setValue(TransactionIdGenerator.generate());
//		if (LOG.isInfoEnabled())
//		{
//			LOG.info(
//					"Bulk Errors size after setup the tnx id: "
//							+ (bkFile.getErrors() == null ? 0 : bkFile.getErrors().size()));
//		}
//		List<ValidationStep> SElistOfValidationSteps = seFile.getValidationSteps();
//		List<ValidationStep> BKlistOfValidationSteps = bkFile.getValidationSteps();
//		
//		BKlistOfValidationSteps = SElistOfValidationSteps;
//		
//		for (Iterator iValidationSteps = BKlistOfValidationSteps.iterator(); iValidationSteps.hasNext();)
//		{
//			ValidationStep tempVS = (ValidationStep) iValidationSteps.next();
//			if(tempVS.getStatus().getValue().equals("R"))
//			{
//				tempVS.getRef_id().setValue(bkFile.getRef_id().getValue());
//				tempVS.getProduct_code().setValue(bkFile.getProduct_code().getValue());
//				tempVS.getTnx_id().setValue(bkFile.getTnx_id().getValue());
//				bkFile.getValidationSteps().add(tempVS);
//			}
//		}
//		
//		// Copy values from the secure email
//		bkFile.getBrch_code().setValue(seFile.getBrch_code().getValue());
//		bkFile.getCompany_id().setValue(seFile.getCompany_id().getValue());
//		bkFile.getCompany_name().setValue(seFile.getCompany_name().getValue());
//		bkFile.getInp_user_id().setValue(seFile.getInp_user_id().getValue());
//		bkFile.getInp_dttm().setValue(seFile.getInp_dttm().getValue());
//		bkFile.getAppl_date().setValue(seFile.getAppl_date().getValue());
//		bk.getEntity().setValue(seFile.getEntity().getValue());
//		// setting the narrative details
//		bkFile.getNarrative_additional_instructions()
//				.getBrch_code()
//				.setValue(seFile.getBrch_code().getValue());
//		bkFile.getNarrative_additional_instructions()
//				.getRef_id()
//				.setValue(bkFile.getRef_id().getValue());
//		bkFile.getNarrative_additional_instructions()
//				.getType_code()
//				.setValue(BusinessCodes.N009_NARRATIVE_ADDITIONAL_INSTRUCTIONS);
//		if (LOG.isInfoEnabled())
//		{
//			LOG.info(
//					"Bulk Errors size after setup the entity: "
//							+ (bkFile.getErrors() == null ? 0 : bkFile.getErrors().size()));
//		}
//		// Updating Bulk Record with the Upload File Id by reading from SE file
//		bk.getUpload_file_id().setValue(seFile.getRef_id().getValue());
//		// For now the, bulk product and sub product code, the child products product and sub product
//		// codes are fixed to BK:ULDOM and FT:DOM respectively; Check if there's the need to generalize
//		// by configuring.
//		bkFile.getProduct_code().setValue(BusinessCodes.N001_BK);
//		if (StringUtils.isEmpty(bk.getChild_product_code().getStringValue()))
//		{
//			bk.getChild_product_code().setValue(BusinessCodes.N001_FT);
//		}
//		// * if (StringUtils.isEmpty(bk.getChild_sub_product_code().getStringValue())) { *
//		// bk.getChild_sub_product_code().setValue(BusinessCodes.N047_DOMESTIC_TRANSFER); } Updating Bulk
//		// Record with the Bulk/BK Type by reading from SE file
//		bk.getBk_type().setValue(seObjData.getField("product_group").getStringValue());
//		bk.getApplicant_name().setValue(seFile.getSecureEmail().getApplicant_name().getStringValue());
//		bk.getApplicant_address_line_1().setValue(seFile.getSecureEmail().getApplicant_address_line_1().getStringValue());
//		bk.getApplicant_address_line_2().setValue(seFile.getSecureEmail().getApplicant_address_line_2().getStringValue());
//		bk.getApplicant_dom().setValue(seFile.getSecureEmail().getApplicant_dom().getStringValue());
//	
//		if (LOG.isInfoEnabled())
//		{
//			LOG.info(
//					"Bulk Errors size after set the sub product code: "
//							+ (bkFile.getErrors() == null ? 0 : bkFile.getErrors().size()));
//		}
//		// Updating Bulk Record with applicant_act_no. If SE additional field is there means applicant
//		// act no will not be coming from uploaded file
//		if (StringUtils.isEmpty(bk.getApplicant_act_no().getValue())
//				&& seFile.getSecureEmail().getApplicant_act_no() != null
//					&& seFile.getSecureEmail().getAccount() != null)
//		{
//			String seAccount = seFile.getSecureEmail().getAccount().getValue();
//			bk.getApplicant_act_no().setValue(seAccount.trim());
//			// add orderingcustomername mapping
//			bk.getApplicant_name().setValue(seFile.getSecureEmail().getAccountName());
//		}
//		/**
//		 * need to populate bulk applicant account currency here. populate in the validation class is
//		 * late. By Wuhua.
//		 */
//		Account debitAccount = null;
//		/**
//		 * Debit Account applicant account country details and Invalid Debit Account errors are already
//		 * added in respective BulkUploadFileFormat services ( Flexi and Standard) No need to add error
//		 * to bulk here
//		 */
//		if (StringUtils.isNotEmpty(bk.getApplicant_act_no().getValue()))
//		{
//
//			String accountErrorCode = V00013;
//
//			if (BusinessCodes.N047_BK_UPLOAD_COLLECTION_DOM.equals(bk.getSub_product_code().getValue())) {
//				accountErrorCode = "V00014";
//			}
//			debitAccount = retrieveDebitAccount(seFile, bkFile);
//			if (debitAccount == null) {
//				if (bkObjData.getField("line_number") != null) {
//
//					// String ErrorDescription = "Invalid Debit Account No " +
//					// bkFile.getBulk().getApplicant_act_no().getValue();
//					String[] linenumber = bkObjData.getField("line_number").getStringValue().split("\n");
//					for (int li = 0; li < linenumber.length; li++) {
//						ErrorHandler.createError(bkFile, accountErrorCode, Integer.parseInt(linenumber[li]),
//								BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//					}
//				} else {
//					ErrorHandler.createError(bkFile, accountErrorCode, BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//				}
//			}
//
//			if (debitAccount != null) {
//				if (!(debitAccount.getBank_abbv_name().getStringValue()
//						.equalsIgnoreCase(seFile.getIssuing_bank().getAbbv_name().getStringValue()))) {
//					if (bkObjData.getField("line_number") != null) {
//						String[] linenumber = bkObjData.getField("line_number").getStringValue().split("\n");
//						for (int li = 0; li < linenumber.length; li++) {
//							ErrorHandler.createError(bkFile, accountErrorCode, Integer.parseInt(linenumber[li]),
//									BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//						}
//					} else {
//						ErrorHandler.createError(bkFile, accountErrorCode, BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//					}
//				} else {
//					bk.getApplicant_act_cur_code().setValue(debitAccount.getCur_code().getValue());
//					bk.getApplicant_reference().setValue(debitAccount.getBo_cust_number().getValue());
//					bk.getApplicant_act_name().setValue(debitAccount.getAcct_name().getValue());
//				}
//			}
//		}
//		
//		// check the input date 
//		
//		Timestamp timeStamp= bk.getValue_date().getValue() ; 
//		if(timeStamp != null)
//		{
//			Date valueDate = new Date(timeStamp.getTime());
//			
//			if(ClientUtils.checkGivenDateIsPastDate(valueDate))
//			{
//				if (bkObjData.getField("line_number") != null) {
//					String[] linenumber = bkObjData.getField("line_number").getStringValue().split("\n");
//					for (int li = 0; li < linenumber.length; li++) {
//						ErrorHandler.createError(bkFile, "V0005", Integer.parseInt(linenumber[li]),
//								BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//					}
//				} else {
//					ErrorHandler.createError(bkFile, "BK034", BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//				}
//			}
//		}
//		else
//		{
//			if (bkObjData.getField("line_number") != null) {
//				String[] linenumber = bkObjData.getField("line_number").getStringValue().split("\n");
//				for (int li = 0; li < linenumber.length; li++) {
//					ErrorHandler.createError(bkFile, "BK034", Integer.parseInt(linenumber[li]),
//							BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//				}
//			} else {
//				ErrorHandler.createError(bkFile, "BK034", BulkErrorLevel.VALIDATION_LEVEL_ERROR);
//			}
//		}
//		
//		if (LOG.isInfoEnabled())
//		{
//			LOG.info(
//					"Bulk Errors size after setup debit currency: "
//							+ (bkFile.getErrors() == null ? 0 : bkFile.getErrors().size()));
//		}
//		
//		
//		// * Updating Bulk Record with the Issuing Bank name and abbv_name from SE file
//		bkFile.getIssuing_Bank()
//				.getAbbv_name()
//				.setValue(seFile.getIssuing_bank().getAbbv_name().getValue());
//		bkFile.getIssuing_Bank().getName().setValue(seFile.getIssuing_bank().getName().getValue());
//		bkFile.getIssuing_bank()
//				.getBrch_code()
//				.setValue(seFile.getIssuing_bank().getBrch_code().getValue());
//		bkFile.getIssuing_bank()
//				.getCompany_id()
//				.setValue(seFile.getIssuing_bank().getCompany_id().getValue());
//		bkFile.getIssuing_bank().getRef_id().setValue(bkFile.getRef_id().getValue());
//		bkFile.getIssuing_bank().getTnx_id().setValue(bkFile.getTnx_id().getValue());
//		bkFile.getIssuing_bank()
//				.getRole_code()
//				.setValue(seFile.getIssuing_bank().getRole_code().getValue());
//		bkFile.getIssuing_bank().getIso_code()
//		  .setValue(seFile.getIssuing_bank().getIso_code().getValue());
//		// Updating Bulk Record Object data with Payroll type
//		bkObjData.addField("payroll_type", seObjData.getField("payroll_type"));
//		StringField bkTypefield = (StringField) BulkFieldFactory
//				.newAdditionalField(BulkFieldFactory.TYPE_STRING);
//		bkTypefield.setValue("U");
//		bkTypefield.setName("bulk_intiation_type");
//		bkFile.getBulk().getObjectData().addField("bulk_intiation_type", bkTypefield);
//		if (LOG.isInfoEnabled())
//		{
//			LOG.info(
//					"Bulk Errors size after setup the issuing bank: "
//							+ (bkFile.getErrors() == null ? 0 : bkFile.getErrors().size()));
//		}
//		for (ProductError error : bkFile.getErrors())
//		{
//			LOG.info("there are several bulk errors: " + bkFile.getErrors().size());
//			error.getRef_id().setValue(seFile.getRef_id().getValue());
//			error.getTnx_id().setValue(seFile.getTnx_id().getValue());
//			seFile.getErrors().add(error);
//		}
//		/**
//		 * MPG-883, assign correct currency to the bk transaction
//		 */
//
//		bk.getTnx_cur_code().setValue(bk.getBk_cur_code().getValue());
//		GTPUser user = null;
//		try
//		{
//			user = GTPSecurity.getUser(seFile.getInp_user_id().getValue().toString());
//		}
//		catch (DataBackendException e)
//		{
//			LOG.error(e.getMessage(), e);
//		}
//		catch (UnknownEntityException e)
//		{
//			LOG.error(e.getMessage(), e);
//		}
//		Entity entity = null;
//		if (user != null)
//		{
//			entity = Entity.retrieveFromAbbvName(
//					seFile.getEntity().getValue(),
//						bkFile.getCompany_id().getStringValue());
//		}
//		BigDecimal highestAmt = new BigDecimal(0);
//		BigDecimal totalAmt = new BigDecimal(0);
//		for (TransactionProductFile currentProductFile : bkFile.getProduct_file_set())
//		{
//			FundTransferFile ftFile = (FundTransferFile) currentProductFile;
//			if (debitAccount != null)
//			{
//				boolean pabFlag = BulkUtils.retrievePABForDebitAccount(
//						seFile.getInp_user_id().getStringValue(),
//							debitAccount.getAccount_id().getStringValue(),
//							entity.getEntity_id().getStringValue());
//				if (pabFlag)
//				{
//					ftFile.getPresentationFields()
//							.addField(PAB_FLAG, new StringField(BusinessCodes.N034_YES));
//				}
//				else
//				{
//					ftFile.getPresentationFields()
//							.addField(PAB_FLAG, new StringField(BusinessCodes.N034_NO));
//				}
//			}
//			populateFTFields(ftFile, bkFile);
//			BigDecimal ftAmt = ftFile.getTnx_amt().getValue();
//			BigDecimal convAmt = BigDecimal.ZERO;
//			try
//			{
//				convAmt = CurrencyData.convertAmount(ftAmt, ftFile.getFundTransfer().getFt_cur_code().getValue(), bkFile.getBulk().getBk_cur_code().getValue(), bkFile.getMain_bank_abbv_name().getStringValue());
//			}
//			catch (RateNotFoundException e)
//			{
//
//				LOG.error(
//						"Unable to convert "
//								+ ftAmt
//									+ "from "
//									+ ftFile.getFundTransfer().getFt_cur_code().getValue()
//									+ " to"
//									+ bkFile.getBulk().getBk_cur_code().getValue());
//			}
//			if (convAmt != null)
//			{
//				highestAmt = highestAmt.max(convAmt);
//				totalAmt = totalAmt.add(convAmt);
//			}
//		}
//		if (bkFile.getProduct_file_set().size() > 0)
//		{
//			BulkFileUploadValidationService validationService = (BulkFileUploadValidationService) TurbineServices
//					.getInstance()
//					.getService(
//							com.misys.portal.interfaces.services.bulk.upload.BulkFileUploadValidationService.SERVICE_NAME);
//			validationService.performValidationsPostProcessor(seFile, bkFile);
//		}
//		/*
//		 * if (fomatService.getServiceFormat().equals(FLEXIFORMAT)) { for (TransactionProductFile
//		 * currentProductFile : bkFile.getProduct_file_set()) { FundTransferFile file =
//		 * (FundTransferFile) currentProductFile; for (ProductError tnxerror :
//		 * currentProductFile.getErrors()) { ProductError error = new ProductError();
//		 * error.completeWith(tnxerror); error.getRef_id().setValue(seFile.getRef_id().getStringValue());
//		 * error.getTnx_id().setValue(seFile.getTnx_id().getStringValue());
//		 * error.getLine_number().setValue( Integer.valueOf(file.getFundTransfer() .getObjectData()
//		 * .getField("line_number") .getStringValue())); // copy the error to se
//		 * seFile.getErrors().add(error); } } // copy errors from bulk level as well - case of invalid
//		 * value date for (ProductError bkerror : bkFile.getErrors()) { ProductError error = new
//		 * ProductError(); error.completeWith(bkerror);
//		 * error.getRef_id().setValue(seFile.getRef_id().getStringValue());
//		 * error.getTnx_id().setValue(seFile.getTnx_id().getStringValue()); //
//		 * error.getError_id().setValue(ProductError.generateId()); // copy the error to se
//		 * seFile.getErrors().add(error); } }
//		 */
//		Integer entityId = null;
//		if (bk.getEntity().getValue() != null)
//		{
//			entityId = Utils
//					.getEntityIdFromEntityName(bk.getCompany_id().getValue(), bk.getEntity().getValue());
//		}
//		String pab = Utils.accountPABValue(
//				bk.getApplicant_act_no().getValue(),
//					entityId,
//					bkFile.getInp_user_id().getValue());
//		String pabFlag;
//		if ((pab != null) && StringUtils.equals(pab, BusinessCodes.N034_YES))
//		{
//			pabFlag = BusinessCodes.N034_YES;
//		}
//		else
//		{
//			pabFlag = BusinessCodes.N034_NO;
//		}
//		bkFile.getBulk().getObjectData().addField("applicant_act_pab", new StringField(pabFlag));
//		bk.getBk_highest_amt().setValue(highestAmt);
//		bk.getBk_total_amt().setValue(totalAmt);
//		bk.getTnx_amt().setValue(totalAmt);
//		// TODO verify is the bulk error contain errors . set status accordingly
//		bkFile.getTnx_stat_code().setValue(BusinessCodes.N004_UNCONTROLLED);
//		// Initialize the bulk as draft/new
//		bk.getSub_tnx_stat_code().setValue(BusinessCodes.N015_DRAFT);
//		bk.getTnx_type_code().setValue(BusinessCodes.N002_NEW);
//		LOG.info(" populateBulkFields -  End of the processing");
//	}
//
//	/**
//	 * Populates the FundTransferFile object with fields from the BulkFile
//	 *
//	 * @param ftFile The FundTransferFile to be populated
//	 * @param bkFile the BulkFile to get the data from
//	 * @throws GTPException
//	 */
//	protected void populateFTFields(FundTransferFile ftFile, BulkFile bkFile) throws GTPException
//	{
//		LOG.info("BulkUploadPostprocessor : populateFTFields -  Populating the Fund transfer with data from the Bulk");Bulk bk = bkFile.getBulk();
//		FundTransfer ft = ftFile.getFundTransfer();
//		
//		// Updating FT Record with the data from the bulk
//		ftFile.getBrch_code().setValue(bkFile.getBrch_code().getValue());
//		ftFile.getCompany_id().setValue(bkFile.getCompany_id().getValue());
//		ftFile.getEntity().setValue(bkFile.getEntity().getValue());
//		ftFile.getCompany_name().setValue(bkFile.getCompany_name().getValue());
//		ftFile.getInp_user_id().setValue(bkFile.getInp_user_id().getValue());
//		ftFile.getInp_dttm().setValue(bkFile.getInp_dttm().getValue());
//		ftFile.getAppl_date().setValue(bkFile.getAppl_date().getValue());
//		ftFile.getProduct_code().setValue(bkFile.getBulk().getChild_product_code().getValue());
//		ftFile.getSub_product_code().setValue(bk.getChild_sub_product_code().getValue());
//		ft.getApplicant_act_no().setValue(bk.getApplicant_act_no().getValue());
//		ft.getApplicant_act_cur_code().setValue(bk.getApplicant_act_cur_code().getValue());
//		ft.getApplicant_name().setValue(bk.getApplicant_name().getValue());
//		ft.getApplicant_act_name().setValue(bk.getApplicant_act_name().getValue());
//		ft.getApplicant_reference().setValue(bk.getApplicant_reference().getValue());
//		ft.getIss_date().setValue(bk.getValue_date().getValue());
//		ft.getTnx_cur_code().setValue(bk.getTnx_cur_code().getValue());
//		ft.getApplicant_abbv_name().setValue(bk.getApplicant_abbv_name().getValue());
//		ft.getApplicant_address_line_1().setValue(bk.getApplicant_address_line_1().getStringValue());
//		ft.getApplicant_address_line_2().setValue(bk.getApplicant_address_line_2().getStringValue());
//		ft.getApplicant_dom().setValue(bk.getApplicant_dom().getStringValue());
//		/*if(ft.getTnx_val_date().getValue() == null) {
//			ft.getTnx_val_date().setValue(bk.getValue_date().getValue());
//		}*/
//		ft.getSub_tnx_stat_code().setValue(bk.getSub_tnx_stat_code().getValue());
//		
//		// Updating FT Record with the tnx_type_code by reading from SE file
//		ftFile.getTnx_type_code().setValue(BusinessCodes.N002_IN_BULK);
//		ftFile.getTnx_stat_code().setValue(BusinessCodes.N004_INCOMPLETE);
//		ftFile.getRef_id().setValue(ReferenceIdGenerator.generate(BusinessCodes.N001_FT));
//		ftFile.getTnx_id().setValue(TransactionIdGenerator.generate());
//		ft.getFt_amt().setValue(ft.getTnx_amt().getValue());
//		
//		if(StringUtils.isNotEmpty(ftFile.getListOfCounterparties()
//				.get(0).getCounterparty_cur_code().getValue())) {
//			ft.getFt_cur_code().setValue(ftFile.getListOfCounterparties().get(0)
//					.getCounterparty_cur_code().getValue());
//		}else {
//			ft.getFt_cur_code().setValue(bk.getCur_code().getValue());
//		}
//		//Add clearing system in FT object Data in case of India Payments
//		String clearingCode = "clearing_code";
//		if (BusinessCodes.N047_INDIA_DOMESTIC_TRANSFER.equals(bk.getChild_sub_product_code().getStringValue()) 
//				&& bk.getObjectData().contains(clearingCode) && !StringUtils.isEmpty(bk.getObjectData().getField(clearingCode).getStringValue()))
//			{
//				ft.getObjectData().addField(clearingCode, new StringField(bk.getObjectData().getField(clearingCode).getStringValue()));
//			}
//		
//		
//		// Load the CounterParty bank details based on the cpty_bank_code FOR WPS, the counterparty
//		// doesn't need to exist in the list of beneficiaries
//		Counterparty cpty = ftFile.getListOfCounterparties().get(0);
//		StaticAccount beneficiaryAct = null;
//		
//		
//		/**
//		 * MPG-512 for Internal Transfer the counter party name should be populated as the account name,
//		 * otherwise, exception
//		 */
//		if (BusinessCodes.N047_INTERNAL_TRANSFER.equals(ftFile.getSub_product_code().getValue()))
//		{
//			try
//			{
//				LOG.info("Try to setup the counter party name for the FT");
//				String beneficiaryAccount = cpty.getCounterparty_act_no().getValue();
//				if (!StringUtils.isBlank(beneficiaryAccount))
//				{
//					Account creditAccount = new Account();
//					String accountId = Account.retrieveAccountIdFromNo(
//													beneficiaryAccount,
//														ftFile.getCompany_id().getValue(),
//														BusinessCodes.N081_CUSTOMER);
//					creditAccount.retrieve(accountId);
//					cpty.getBrch_code().setValue(ftFile.getBrch_code().getValue());
//					cpty.getCounterparty_amt().setValue(ft.getTnx_amt().getValue());
//					cpty.getCounterparty_type().setValue(BusinessCodes.N079_PAYMENT);
//					cpty.getCompany_id().setValue(bk.getCompany_id().getValue());
//					cpty.getCounterparty_cur_code().setValue(creditAccount.getCur_code().getValue());
//					
//					String beneficiaryName = creditAccount.getAcct_name().getValue();
//					if (beneficiaryName.length() > 35)
//					{
//						cpty.getCounterparty_name().setValue(beneficiaryName.substring(0, 35));
//					}
//					else
//					{
//						cpty.getCounterparty_name().setValue(beneficiaryName);
//
//					}
//				}
//			}
//			catch (Exception e)
//			{
//				LOG.error(
//						"account number:"
//								+ cpty.getCounterparty_act_no().getValue()
//									+ ", in company:"
//									+ ftFile.getCompany_id().getValue()
//									+ "not exist.");
//				GTPException.log(
//						"Exception when try to setup the counter party account for the INT."
//								+ ftFile.getRef_id().getValue(),
//							e);
//			}
//		}
//		else if (BusinessCodes.N047_BK_UPLOAD_COLLECTION_DOM.equals(bk.getSub_product_code().getValue()))
//		{
//			// As per review getting the data using bank code and branch but what should happen if the
//			// data is not there As we have another method also which populated the data using only the
//			// bank code and it does not throw any error if data is not there
//			populateBankDetailsByBankCodeAndBranch(
//					cpty,
//						cpty.getCpty_bank_code().getValue(),
//						cpty.getCpty_branch_code().getValue());
//			cpty.getBrch_code().setValue(ftFile.getBrch_code().getValue());
//			cpty.getCounterparty_amt().setValue(ft.getTnx_amt().getValue());
//			cpty.getCompany_id().setValue(bk.getCompany_id().getValue());
//			cpty.getCounterparty_cur_code().setValue(bk.getCur_code().getValue());
//		}
//		else
//		{
//			try
//			{
//				BulkReferencesSet refSet = new BulkReferencesSet();
//				refSet.add(new BulkReference("company_id", bk.getCompany_id().getStringValue()));
//				refSet.add(
//						new BulkReference("product_type",
//								bk.getChild_sub_product_code().getStringValue()));
//				refSet.add(
//						new BulkReference("account_no", cpty.getCounterparty_act_no().getStringValue()));
//				StaticAccount staticAccount = new StaticAccount();
//				List<BulkObject> accountList = staticAccount.permissiveRetrieveFromBulk(refSet);
//				BulkField notifyBenEmailfield = ft.getObjectData().getField("notify_beneficiary_email");
//				if (accountList != null && !accountList.isEmpty())
//				{
//					beneficiaryAct = (StaticAccount) accountList.get(0);
//					cpty.getCounterparty_cur_code().setValue(beneficiaryAct.getCur_code().getValue());
//					ftFile.getFundTransfer()
//							.getObjectData()
//							.addField(
//									"pre_approved",
//										new StringField(
//												beneficiaryAct.getAccount_id().getStringValue()));
//					ftFile.getFundTransfer()
//							.getObjectData()
//							.addField("pre_approved_status", beneficiaryAct.getPre_approved());
//					ftFile.getFundTransfer()
//							.getObjectData()
//							.addField("pre_approved_dttm", beneficiaryAct.getModified_dttm());
//					if (BusinessCodes.N047_MT103.equals(bk.getChild_sub_product_code().getStringValue()) ||
//							BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER.equals(bk.getChild_sub_product_code().getStringValue()) ||
//							BusinessCodes.N047_HK_RTGS.equals(bk.getChild_sub_product_code().getStringValue()))
//					{
//						Integer companyId = bk.getCompany_id().getValue();
//						String productType = bk.getChild_sub_product_code().getStringValue();
//						String counterpartyName = beneficiaryAct.getCounterparty_name().getValue();
//						String benId = beneficiaryAct.getBeneficiary_id().getValue();
//						if (beneficiaryAct.getAccount_no().getValue() != null)
//						{
//							if(beneficiaryAct.getObjectData().getField(INTERMEDIARY_BANK_SWIFT_BIC_CODE)!= null)
//							{
//								ft.getObjectData().addField(INTERMEDIARY_BANK_SWIFT_BIC_CODE, beneficiaryAct.getObjectData().getField(INTERMEDIARY_BANK_SWIFT_BIC_CODE));
//							}
//							String appliAcctNo = beneficiaryAct.getAccount_no().getValue();
//							populateBankBranchDetailsByApplicationAccountNo(
//									ft,
//										companyId,
//										appliAcctNo,
//										productType,
//										counterpartyName,
//										benId);
//						}
//					}
//				}
//				else
//				{
//					if (BusinessCodes.N047_MT103.equals(bk.getChild_sub_product_code().getStringValue())
//							|| BusinessCodes.N047_SINGAPORE_DOMESTIC_TRANSFER
//									.equals(bk.getChild_sub_product_code().getStringValue())
//									|| BusinessCodes.N047_HK_RTGS
//									.equals(bk.getChild_sub_product_code().getStringValue())									
//							&& null != ft.getObjectData().getField("branch_address_flag")
//								&& null != ftFile.getFundTransfer()
//										.getObjectData()
//										.getField("beneficiary_bank_branch_address_line_1"))
//					{
//						if (!ftFile.getFundTransfer()
//										.getObjectData()
//										.getField("beneficiary_bank_branch_address_line_1")
//										.toString()
//										.isEmpty())
//						{
//							String language = DefaultResourceProvider.LANGUAGE;
//							BulkField benBranchAddressFlag = ft.getObjectData()
//									.getField("branch_address_flag");
//							BulkField benBranchBankAddr1 = ft.getObjectData()
//									.getField("beneficiary_bank_branch_address_line_1");
//							BulkField benBranchBankAddr2 = ft.getObjectData()
//									.getField("beneficiary_bank_branch_address_line_2");
//							BulkField benBranchBankDom = ft.getObjectData()
//									.getField("beneficiary_bank_branch_dom");
//							if (!ftFile.getFundTransfer()
//									.getObjectData()
//									.getField("beneficiary_bank_branch_address_line_1")
//									.toString()
//									.isEmpty())
//							{
//								benBranchAddressFlag.setValue(BusinessCodes.N034_YES, language);
//							}
//							benBranchBankAddr1.setValue(
//									ftFile.getFundTransfer()
//											.getObjectData()
//											.getField("beneficiary_bank_branch_address_line_1")
//											.toString(),
//										language);
//							benBranchBankAddr2.setValue(
//									ftFile.getFundTransfer()
//											.getObjectData()
//											.getField("beneficiary_bank_branch_address_line_2")
//											.toString(),
//										language);
//							benBranchBankDom.setValue(
//									ftFile.getFundTransfer()
//											.getObjectData()
//											.getField("beneficiary_bank_branch_dom")
//											.toString(),
//										language);
//						}
//						else
//						{
//							if ((ft.getObjectData()
//									.getField("branch_address_flag")
//									.getStringValue()
//									.equals(BusinessCodes.N034_YES))
//									&& (ftFile.getFundTransfer()
//											.getObjectData()
//											.getField("beneficiary_bank_branch_address_line_1")
//											.toString()
//											.isEmpty()
//											|| !ftFile.getFundTransfer()
//													.getObjectData()
//													.getField("beneficiary_bank_branch_address_line_2")
//													.toString()
//													.isEmpty()
//												|| !ftFile.getFundTransfer()
//														.getObjectData()
//														.getField(
//																"beneficiary_bank_branch_address_line_3")
//														.toString()
//														.isEmpty()))
//							{
//								ErrorHandler.createError(
//										ftFile,
//											"BK084",
//											BulkErrorLevel.TRANSACTION_LEVEL_ERROR);
//							}
//							if ((ft.getObjectData()
//									.getField("branch_address_flag")
//									.getStringValue()
//									.equals(BusinessCodes.N034_NO))
//									&& (!ftFile.getFundTransfer()
//											.getObjectData()
//											.getField("beneficiary_bank_branch_address_line_1")
//											.toString()
//											.isEmpty()
//											|| !ftFile.getFundTransfer()
//													.getObjectData()
//													.getField("beneficiary_bank_branch_address_line_2")
//													.toString()
//													.isEmpty()
//												|| !ftFile.getFundTransfer()
//														.getObjectData()
//														.getField(
//																"beneficiary_bank_branch_address_line_3")
//														.toString()
//														.isEmpty()))
//							{
//								ErrorHandler.createError(
//										bkFile,
//											"BK084",
//											BulkErrorLevel.TRANSACTION_LEVEL_ERROR);
//							}
//						}
//					}
//				}
//				// Clearing Code
//				if (BusinessCodes.N047_MT103.equals(bk.getChild_sub_product_code().getStringValue()))
//				{
//					BulkField beneBankClearingCodeDesc = ft.getObjectData()
//							.getField("beneficiary_bank_clearing_code_desc");
//					BulkField beneBankClearingCode = ft.getObjectData()
//							.getField("beneficiary_bank_clearing_code");
//					BulkField interBankClearingCodeDesc = ft.getObjectData()
//							.getField("intermediary_bank_clearing_code_desc");
//					BulkField interBankClearingCode = ft.getObjectData()
//							.getField("intermediary_bank_clearing_code");
//					if (beneBankClearingCodeDesc != null)
//					{
//						beneBankClearingCodeDesc.setValue(
//								ft.getObjectData()
//										.getField("beneficiary_bank_clearing_code_desc")
//										.toString(),
//									DefaultResourceProvider.LANGUAGE);
//					}
//					if (beneBankClearingCode != null)
//					{
//						beneBankClearingCode.setValue(
//								ft.getObjectData().getField("beneficiary_bank_clearing_code").toString(),
//									DefaultResourceProvider.LANGUAGE);
//					}
//					if (interBankClearingCodeDesc != null)
//					{
//						interBankClearingCodeDesc.setValue(
//								ft.getObjectData()
//										.getField("intermediary_bank_clearing_code_desc")
//										.toString(),
//									DefaultResourceProvider.LANGUAGE);
//					}
//					if (interBankClearingCode != null)
//					{
//						interBankClearingCode.setValue(
//								ft.getObjectData()
//										.getField("intermediary_bank_clearing_code")
//										.toString(),
//									DefaultResourceProvider.LANGUAGE);
//					}
//				}
//				String beneficiaryEmail = null;
//				
//				if (beneficiaryAct != null) {
//
//					beneficiaryEmail = beneficiaryAct.getEmail_1().getValue();
//				    
//				    if (StringUtils.isBlank(beneficiaryEmail)) {
//				    	beneficiaryEmail = beneficiaryAct.getEmail_2().getValue();
//				    }
//				    
//					if (BusinessCodes.N047_MT103.equals(bk.getChild_sub_product_code().getStringValue())) {
//						ft.getObjectData().addField("bene_adv_email_no_send", new StringField(beneficiaryEmail));	
//					} else {
//						ft.getObjectData().addField("bene_email_1", new StringField(beneficiaryEmail));
//					}	
//					
//				}
//				if (null != ft.getObjectData().getField("notify_beneficiary")
//						&& BusinessCodes.N034_YES.equals(
//								ft.getObjectData().getField("notify_beneficiary").getStringValue()))
//				{
//					BulkField notifiyBeneMethodfield = ft.getObjectData()
//							.getField("notify_beneficiary_choice");
//					if (beneficiaryAct != null
//							&& notifiyBeneMethodfield != null
//								&& "default_email".equals(notifiyBeneMethodfield.getValue())
//								&& !StringUtils.isBlank(beneficiaryEmail))
//					{
//						ft.getObjectData()
//								.addField("notify_beneficiary_choice", new StringField("default_email"));
//						notifyBenEmailfield.setValue(
//								beneficiaryEmail,
//									DefaultResourceProvider.LANGUAGE);
//					}
//					else
//					{
//						if (notifyBenEmailfield != null
//								&& StringUtils.isBlank(notifyBenEmailfield.getStringValue()))
//						{//Changing the error code as it's handled in the validations part
//							LOG.error("Notification Email not specified");
//						}
//						else
//						{
//							ft.getObjectData()
//									.addField(
//											"notify_beneficiary_choice",
//												new StringField("alternative_email"));
//						}
//					}
//				}
//				else if (null != ft.getObjectData().getField("notify_beneficiary")
//						&& ((BusinessCodes.N034_NO).equals(
//								ft.getObjectData().getField("notify_beneficiary").getStringValue())
//								|| (StringUtils.isBlank(
//										ft.getObjectData()
//												.getField("notify_beneficiary")
//												.getStringValue()))))
//				{
//					notifyBenEmailfield.setValue("", DefaultResourceProvider.LANGUAGE);
//				}
//			}
//			catch (Exception e)
//			{
//				LOG.error(
//						"account number: "
//								+ cpty.getCounterparty_act_no().getValue()
//									+ ", in company: "
//									+ ftFile.getCompany_id().getValue()
//									+ " not exist.");
//				GTPException.log(
//						"Exception when trying to setup the counter party account for the MT103."
//								+ ftFile.getRef_id().getValue(),
//							e);
//			}
//		}
//		if (bk.getChild_sub_product_code().getStringValue().equals(BusinessCodes.N047_MT103))
//		{
//			try {
//			boolean isBicCodeExist = ft.getObjectData().contains(INTERMEDIARY_BANK_SWIFT_BIC_CODE);
//			if (isBicCodeExist)
//			{
//				String interBicCode = ft.getObjectData().getField(INTERMEDIARY_BANK_SWIFT_BIC_CODE).getStringValue();
//				if(!StringUtils.isBlank(interBicCode))
//				{
//					populateBankDetailsByIntermediatoryBankBicCode(ft, interBicCode);
//				}
//			}
//		} 	catch (Exception e)
//			{
//			LOG.error(
//					"Exception when trying to populate IntermediatoryBankBicCode in populateFTFields() for the MT103. "
//							+ ftFile.getRef_id().getValue() );
//			GTPException.log(
//					"Exception when trying to populate IntermediatoryBankBicCode in populateFTFields() for the MT103."
//							+ ftFile.getRef_id().getValue(),
//						e);
//		}
//		}		
//		// add for MPG522 multiple upload
//		if (BusinessCodes.N047_MT103.equals(bk.getChild_sub_product_code().getStringValue())
//				&& beneficiaryAct != null
//					&& cpty.getCounterparty_cur_code().getValue() != null)
//		{
//			cpty.getCounterparty_actiso_code()
//					.setValue(beneficiaryAct.getBank_iso_code().getStringValue());
//		}
//		// Update issuingbank details Updating Bulk Record with the Issuing Bank name and abbv_name from
//		// SE file
//	
//		ftFile.getIssuing_Bank()
//				.getAbbv_name()
//				.setValue(bkFile.getIssuing_bank().getAbbv_name().getValue());
//		ftFile.getIssuing_Bank().getName().setValue(bkFile.getIssuing_bank().getName().getValue());
//		ftFile.getIssuing_Bank()
//				.getBrch_code()
//				.setValue(bkFile.getIssuing_bank().getBrch_code().getValue());
//		ftFile.getIssuing_Bank()
//				.getCompany_id()
//				.setValue(bkFile.getIssuing_bank().getCompany_id().getValue());
//		ftFile.getIssuing_Bank().getRef_id().setValue(ftFile.getRef_id().getValue());
//		ftFile.getIssuing_Bank().getTnx_id().setValue(ftFile.getTnx_id().getValue());
//		ftFile.getIssuing_Bank()
//				.getRole_code()
//				.setValue(bkFile.getIssuing_bank().getRole_code().getValue());
//		ftFile.getIssuing_Bank().getIso_code()
//		  .setValue(bkFile.getIssuing_bank().getIso_code().getValue());
//	
//		if (ftFile.getErrors().size() > 0)
//		{
//			for (ProductError error : ftFile.getErrors())
//			{
//				error.getRef_id().setValue(ftFile.getRef_id().getStringValue());
//				error.getTnx_id().setValue(ftFile.getTnx_id().getStringValue());
//				// Update the Transaction failure reason with filed name and error value into FT Free
//				// format text
//				addFreeFormatText(ftFile, error.getError_value().getStringValue());
//			}
//			ftFile.getFundTransfer().getTnx_stat_code().setValue(BusinessCodes.N004_ERROR);
//		}
//		LOG.info(" populateFTFields -  End of the processing");
//	}
//
//	private void addFreeFormatText(FundTransferFile ftFile, String errorValue)
//	{
//		ftFile.getFree_format_text().getRef_id().setValue(ftFile.getRef_id().getStringValue());
//		ftFile.getFree_format_text().getTnx_id().setValue(ftFile.getTnx_id().getStringValue());
//		ftFile.getFree_format_text().getCompany_id().setValue(ftFile.getCompany_id().getValue());
//		ftFile.getFree_format_text().getBrch_code().setValue(ftFile.getBrch_code().getStringValue());
//		ftFile.getFree_format_text()
//				.getType_code()
//				.setValue(BusinessCodes.N009_NARRATIVE_FREE_FORMAT_TEXT);
//		ftFile.getFree_format_text().getText().setValue(errorValue);
//	}
//
//	/*
//	 * Retrieve the account based on the bk applicant account number and company id.
//	 */
//	protected static Account retrieveDebitAccount(SecureEmailFile seFile, BulkFile bkFile)
//	{
//		try
//		{
//			Account debitAccount = new Account();
//			String accountId = Account.retrieveAccountIdFromNo(
//					bkFile.getBulk().getApplicant_act_no().getValue().trim(),
//						seFile.getCompany_id().getValue(),
//						BusinessCodes.N081_CUSTOMER);
//			debitAccount.retrieve(accountId);
//			return debitAccount;
//		}
//		catch (Exception e)
//		{
//			LOG.error(e.getMessage(), e);
//			return null;
//		}
//	}
//
//	private void populateBankDetailsByIntermediatoryBankBicCode(FundTransfer ft, String interBicCode)
//	{
//		LOG.info(" populateBankDetails - Start.");
//		Connection con = null;
//		PreparedStatement preparedStmt = null;
//		ResultSet rset = null;
//		try
//		{	
//			String language = DefaultResourceProvider.LANGUAGE;
//			// get a connection to the db
//			con = PoolBrokerService.getConnection();
//			int bankSupportedSize = DefaultResourceProvider.ADDRESS_CASH_LENGTH;
//			BulkField interBankNameField = ft.getObjectData().getField("intermediary_bank_name");
//			BulkField interBankAddr1 = ft.getObjectData().getField("intermediary_bank_address_line_1");
//			BulkField interBankAddr2 = ft.getObjectData().getField("intermediary_bank_address_line_2");
//			interBankAddr2.setValue("", language);
//			BulkField interBankDom = ft.getObjectData().getField("intermediary_bank_dom");
//			BulkField interBankCountry = ft.getObjectData().getField("intermediary_bank_country");
//			String query = SQL_INTER_BANK_DATA;
//			// execute
//			preparedStmt = con.prepareStatement(query);
//			preparedStmt.setString(1, interBicCode);
//			rset = preparedStmt.executeQuery();
//			// get the key values
//			if (rset.next())
//			{
//				if (rset.getString(2) != null)
//				{
//					interBankNameField.setValue(rset.getString(2), language);
//				}				
//				if (rset.getString(5) != null)
//				{
//					interBankAddr1.setValue(rset.getString(5), language);
//				}
//				if (rset.getString(3) != null)
//				{
//					interBankDom.setValue(rset.getString(3), language);
//				}
//				if (rset.getString(4) != null)
//				{
//					interBankCountry.setValue(rset.getString(4), language);
//				}
//				if (interBankNameField.getStringValue() != null
//						&& interBankNameField.getStringValue().length() > bankSupportedSize) {
//
//					// If size of bank name > 35 , then address line1 = remaining part of bank name
//					// + addres line1
//					feildLengthValidation(interBankNameField, interBankAddr1, bankSupportedSize, language);
//
//					if (interBankAddr1.getStringValue().length() > bankSupportedSize) {
//
//						// If size of address line1 > 35 , then address line2 = remaining part of
//						// address line1 + address line2
//						feildLengthValidation(interBankAddr1, interBankAddr2, bankSupportedSize, language);
//
//					}
//					if (interBankAddr2.getStringValue().length() > bankSupportedSize) {
//
//						// If size of address line2 > 35 , then address line3 = remaining part of
//						// address line2 + address line3
//
//						feildLengthValidation(interBankAddr2, interBankDom, bankSupportedSize, language);
//
//					}
//					if (interBankDom.getStringValue().length() > bankSupportedSize) {
//						// If size of address line3 > 35 then rest value removed.
//						interBankDom.setValue(interBankDom.getStringValue().substring(0, bankSupportedSize), language);
//					}
//
//				}
//				
//			}
//			preparedStmt.close();
//			preparedStmt = null;
//		}
//		catch (Exception e)
//		{
//			GTPException.log("CIBBulkUploadPostprocessor - populateBankDetails", e);
//		}
//		finally
//		{
//			Utils.closeResources(con, preparedStmt, rset);
//			/*
//				 * try { if (preparedStmt != null) { try { preparedStmt.close(); }
//				 * catch (Exception ee) { new GTPException(null, ee.toString()); } }
//				 * PoolBrokerService.releaseConnection(con); } catch (Exception eee)
//				 * { GTPException.log("error in cleaning resource", eee); }
//				 */
//		}
//		LOG.info(" populateBankDetails - End.");
//	}
//	
//	private void feildLengthValidation(BulkField bulkFeild,BulkField bulkFeild1, int bankSupportedSize, String language) {
//		
//		String tempName = bulkFeild.getStringValue();
//		
//		//If size of bulkFeild > 35 , then bulkFeild1 = remaining part of bulkFeild + bulkFeild1
//		
//		bulkFeild.setValue(bulkFeild.getStringValue().substring(0, bankSupportedSize),language);
//		
//		bulkFeild1.setValue(tempName.substring(bankSupportedSize, (tempName.length()))
//				+ " "
//					+ bulkFeild1.getStringValue(),language);
//		
//	}
//
//	private void populateBankBranchDetailsByApplicationAccountNo(FundTransfer ft, Integer companyID,
//			String appliAcctNo, String productType, String cptyName, String benId)
//	{
//		LOG.info(" populateBranchDetails - Start.");
//		Connection con = null;
//		PreparedStatement preparedStmt = null;
//		ResultSet rset = null;
//		try
//		{
//			String language = DefaultResourceProvider.LANGUAGE;
//			// get a connection to the db
//			con = PoolBrokerService.getConnection();
//			BulkField benBranchAddressFlag = ft.getObjectData().getField("branch_address_flag");
//			BulkField benBranchBankAddr1 = ft.getObjectData()
//					.getField("beneficiary_bank_branch_address_line_1");
//			//Clearing the existing values , to be picked from db
//			benBranchBankAddr1.setValue("", language);
//			BulkField benBranchBankAddr2 = ft.getObjectData()
//					.getField("beneficiary_bank_branch_address_line_2");
//			benBranchBankAddr2.setValue("", language);
//			BulkField benBranchBankDom = ft.getObjectData().getField("beneficiary_bank_branch_dom");
//			benBranchBankDom.setValue("", language);
//			String query = SQL_BANK_BRANCH_DATA;
//			// execute
//			preparedStmt = con.prepareStatement(query);
//			preparedStmt.setString(1, appliAcctNo);
//			preparedStmt.setInt(2, companyID);
//			preparedStmt.setString(3, productType);
//			preparedStmt.setString(4, cptyName);
//			rset = preparedStmt.executeQuery();
//			// get the key values
//			if (rset.next())
//			{
//				if (rset.getString(1) != null 
//						&& 	!rset.getString(1).isEmpty())
//					{
//						benBranchAddressFlag.setValue(BusinessCodes.N034_YES, language);
//						benBranchBankAddr1.setValue(rset.getString(1), language);
//					}
//				
//				if (rset.getString(2) != null)
//				{
//					benBranchBankAddr2.setValue(rset.getString(2), language);
//				}
//				if (rset.getString(3) != null)
//				{
//					benBranchBankDom.setValue(rset.getString(3), language);
//				}
//			}
//		}
//		catch (Exception e)
//		{
//			GTPException.log("CIBBulkUploadPostprocessor - populateBranchDetails", e);
//		}
//		finally
//		{
//			Utils.closeResources(con, preparedStmt, rset);
//		}
//		LOG.info(" populateBranchDetails - End.");
//	}
//	
//	private void populateSeFields(BulkFile bkFile, SecureEmailFile seFile) throws GTPException
//	{
//		LOG.info(" populateSeFields -  Populating the bulk with data from the Secure Email");
//
//		SecureEmail se = seFile.getSecureEmail();
//		Bulk bk = bkFile.getBulk();
//
//		// Copy account details from bulk to secure email
//		if(null != bk.getApplicant_act_no().getValue()) { 
//			se.getApplicant_act_no().setValue(bk.getApplicant_act_no().getValue().trim());
//		}
//		se.getApplicant_name().setValue(bk.getApplicant_name().getValue());
//		se.getApplicant_reference().setValue(bk.getApplicant_reference().getValue());
//		se.getApplicant_act_name().setValue(bk.getApplicant_act_name().getValue());
//		se.getApplicant_address_line_1().setValue(bk.getApplicant_address_line_1().getValue());
//		se.getApplicant_address_line_2().setValue(bk.getApplicant_address_line_2().getValue());
//		se.getApplicant_country().setValue(bk.getApplicant_country().getValue());
//		se.getApplicant_dom().setValue(bk.getApplicant_dom().getValue());
//
//		LOG.info(" populateSeFields -  End of the processing");
//	}
//
//	protected StaticAccount retrieveCounterPartyByAccountNo(String accountNo, String companyid,
//			String productType, String bicCode)
//	{
//		BulkReferencesSet refSet = new BulkReferencesSet();
//		refSet.add(new BulkReference("company_id", companyid));
//		refSet.add(new BulkReference("account_no", accountNo));
//		refSet.add(new BulkReference("product_type", productType));
//		if (productType.equals(BusinessCodes.N047_MT103))
//		{
//			refSet.add(new BulkReference("bank_iso_code", bicCode));
//		}
//		StaticAccount staticAccount = new StaticAccount();
//		List<BulkObject> accounts;
//		try
//		{
//			accounts = staticAccount.permissiveRetrieveFromBulk(refSet);
//			if (accounts != null && accounts.size() > 0)
//			{
//				staticAccount = (StaticAccount) accounts.get(0);
//				if (// PAB only
//				!DefaultResourceProvider.NON_PAB_ALLOWED) // scenario
//				{
//					if ((staticAccount.getPre_approved() == null)
//							|| (StringUtils.isEmpty(staticAccount.getPre_approved().getStringValue()))
//								|| (staticAccount.getPre_approved().getStringValue().equals("N")))
//					{
//						LOG.error(
//								"Flexi Upload is only available for Pre Approved Beneficiary. "
//										+ staticAccount.getAccount_no().getValue()
//											+ " is a non Pre Approved Beneficiary.");
//						return null;
//					}
//					else
//					{
//						return staticAccount;
//					}
//				}
//				else
//				{
//					return staticAccount;
//				}
//			}
//		}
//		catch (GTPException e)
//		{
//			LOG.error("failed to get the static Account, exception is: " + e.getMessage());
//			GTPException.log(
//					"Exception in the BulkUploadCSVFlexiMode when try to query the static Account",
//						e);
//		}
//		return null;
//	}
//
//	public boolean isDebitAccountValid(String account, String subProductCode, String userid)
//	{
//		
//		Connection con = null;
//		PreparedStatement preparedStmt = null;
//		ResultSet rset = null;
//		boolean isDebitValid = false;
//		try
//		{
//			// get a connection to the db
//			con = PoolBrokerService.getConnection();
//			String query = USER_ACCOUNT_VALID_DEBIT_FLAG;
//			// execute
//			String contextKey= BusinessCodes.N001_FT+ ":"+subProductCode;
//			preparedStmt = con.prepareStatement(query);
//			preparedStmt.setString(1, contextKey);
//			preparedStmt.setString(2, userid);
//			preparedStmt.setString(3, account);
//			rset = preparedStmt.executeQuery();
//			// get the key values
//			if (rset.next())
//			{
//				isDebitValid = true;
//			}
//			preparedStmt.close();
//			preparedStmt = null;
//		}
//		catch (Exception e)
//		{
//			GTPException.log("BulkUtils - retrievePABForDebitAccount", e);
//		}
//		finally
//		{
//			Utils.closeResources(con, preparedStmt, rset);
//		}
//		return isDebitValid;
//	}
	
}
