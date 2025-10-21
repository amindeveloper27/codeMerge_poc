package com.misys.portal.cib.interfaces.components;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.client.product.util.ClientSchemaBasedXMLVisitor;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.field.BulkField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.dms.DMSAttachmentService;
import com.misys.portal.interfaces.core.InitializationException;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractByteProducer;
import com.misys.portal.interfaces.core.event.ObjectConsumer;
import com.misys.portal.interfaces.services.Interfaces;
import com.misys.portal.product.bk.common.BulkFile;
import com.misys.portal.product.common.Attachment;
import com.misys.portal.product.common.AttachmentStatus;
import com.misys.portal.product.common.CrossReference;
import com.misys.portal.product.common.MasterBank;
import com.misys.portal.product.el.common.ExportLetterOfCreditFile;
import com.misys.portal.product.se.common.SecureEmailFile;
import com.misys.portal.product.services.StopoverService;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.util.db.adapter.DBAdapter;

/**
 * This component retrieves a GTP TransactionProduct File and output its XML representation and as many
 * binary files as attachments.
 */
public class CIBOutgoingProcessor extends AbstractByteProducer implements ObjectConsumer
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBOutgoingProcessor.class);

	private static final String TNX_ID = "tnx_id";

	private static final String PRODUT_CODE = "produt_code";

	private static final String REF_ID = "ref_id";

	private static final String BANK_NAME = "bank_name";

	private static final String BANK = "bank";

	/*
	 *
	 */
	private class ProxyOutputStream extends OutputStream
	{

		private InterfaceException exception = null;

		InterfaceException getException()
		{
			return this.exception;
		}

		/*
		 * Fire every int being passed.
		 */
		@Override
		public void write(int b) throws IOException
		{
			if (this.exception == null)
			{
				try
				{
					fire(b & 0xff);
				}
				catch (InterfaceException e)
				{
					this.exception = e;
				}
			}
		}
	}

	private static final String DIRECTORY_PROPERTY = "directory";

	// private static final String DIRECTORY_MAIBANK_PROPERTY = "directory.mainbank"; private static
	// final String DIRECTORY_PRODUCTCODE_PROPERTY = "directory.productcode";
	private static final String FILENAME_ENVIRONMENT_PROPERTY = "filename";

	// Environment Variables to setup file's types
	private static final String FILETYPE_ENVIRONMENT_PROPERTY = "filetype";

	private static final String FILETYPE_PRODUCT_XML = "product_xml";

	private static final String FILETYPE_PRODUCT_ATTACHMENT = "product_attachment";

	private static final String EXPORT_FILE_INTO_THE_DIRECTORY = "export.attachments";

	private static final String EMBED_FILE_CONTENT_INTO_THE_XML = "embed.attachments";

	private static final String FILETYPE_BULK_XML = "staticdata_xml";

	private String directory;

	private boolean dirMainbank, dirProductcode;

	private TransactionProductFile product;

	private boolean embedContentIntoTheXML = false;

	private String mainBankAbbvName;

	private boolean exportFileIntoDirectory = false;

	/**
	 * This method try to create a XML transaction file
	 */
	private void createXMLFile(String bankName, String prodCode, String refId, String tnxId)
			throws Exception
	{
		File file = new File(getAbsoluteOutputDirectory(bankName, prodCode),
				refId + '_' + tnxId + ".xml");
		getEnvironment().setEntry(FILENAME_ENVIRONMENT_PROPERTY, file);
		// replace previous file's type
		getEnvironment().setEntry(FILETYPE_ENVIRONMENT_PROPERTY, FILETYPE_PRODUCT_XML);
		// getEnvironment().setEntry(BANK_NAME, bankName); replace previous file's type
		getEnvironment().setEntry(REF_ID, refId);
		getEnvironment().setEntry(PRODUT_CODE, prodCode);
		getEnvironment().setEntry(TNX_ID, tnxId);
		getEnvironment().setEntry("company_id", this.product.getCompany_id().getValue());
		getEnvironment().setEntry("company_name", this.product.getCompany_name().getValue());
		getEnvironment().setEntry("BRCH_CODE", this.product.getBrch_code());
		// String xml = this.product.toExportedXML( getAbsoluteOutputDirectory(this.mainBankAbbvName,
		// prodCode).getAbsolutePath(), this.exportContent); Visitor Pattern Implementation
		// Visitor Pattern Implementation
		//SchemaBasedXMLVisitor visitor = new SchemaBasedXMLVisitor();
		ClientSchemaBasedXMLVisitor visitor = new ClientSchemaBasedXMLVisitor();
		visitor.setEmbedAttachments(this.embedContentIntoTheXML);
		visitor.setExportPath(
				getAbsoluteOutputDirectory(this.mainBankAbbvName, prodCode).getAbsolutePath());
		this.product.accept(visitor);
		String xml = visitor.toString();
		if (LOG.isDebugEnabled())
		{
			LOG.debug(
					"About to create the file: "
							+ file
								+ " with encoding "
								+ Interfaces.getEncoding()
								+ " and content: "
								+ xml);
		}
		byte[] bytes = xml.getBytes(Interfaces.getEncoding());
		for (int j = 0; j < bytes.length; j++)
		{
			fire(bytes[j]);
		}
		fire(-1);
	}

	private void fireAttachmentContent(InputStream instream, String prodCode, String refId, String tnxId,
			String bankName, String fileName, String attachmentId) throws Exception
	{
		File file = new File(getAbsoluteOutputDirectory(bankName, prodCode),
				getRealAttachmentFileName(refId, tnxId, attachmentId, fileName));
		getEnvironment().setEntry(FILENAME_ENVIRONMENT_PROPERTY, file);
		// replace previous file's type
		getEnvironment().setEntry(FILETYPE_ENVIRONMENT_PROPERTY, FILETYPE_PRODUCT_ATTACHMENT);
		if (LOG.isDebugEnabled())
		{
			LOG.debug("About to create the attachment file: " + file);
		}
		int byt;
		while ((byt = instream.read()) != -1)
		{
			fire(byt);
		}
		fire(-1);
	}

	/**
	 * @return the absolute interface outgoing directory name
	 */
	private File getAbsoluteOutputDirectory(String bankName, String prodCode) throws Exception
	{
		if (directory != null && dirMainbank && dirProductcode)
		{
			return new File(new File(directory, bankName), prodCode);
		}
		else if (directory != null && dirMainbank)
		{
			return new File(directory, bankName);
		}
		else if (directory != null && dirProductcode)
		{
			return new File(directory, prodCode);
		}
		else if (directory != null)
		{
			return new File(directory);
		}
		return new File(new File(bankName), prodCode);
	}

	/**
	 * @return the absolute interface outgoing directory name
	 */
	private String getRealAttachmentFileName(String refId, String tnxId, String attachmentId,
			String fileName) throws Exception
	{
		String attachmentsFileName = Attachment.realName(fileName);
		return refId
				+ "_"
					+ tnxId
					+ "_"
					+ ((attachmentId == null) ? "" : attachmentId)
					+ "_"
					+ attachmentsFileName;
	}

	/*
	 * @see ObjectConsumer#handle(Object)
	 */
	public void handle(Object object) throws InterfaceException
	{
		GTPUser user = (GTPUser) getEnvironment()
				.getEntry(TechnicalResourceProvider.INTERFACE_USER_ENVIRONMENT);
		getEnvironment().setEntry("exportAttachmentToDir", exportFileIntoDirectory);
		if (object instanceof TransactionProductFile)
		{
			this.product = (TransactionProductFile) object;
			// if instance of bulk do the retrieval For performance reason call this here as async
			// process will handle to retrieve all the child transaction data and out put the xml
			if (this.product instanceof BulkFile)
			{
				String refId = this.product.getRef_id().getStringValue();
				String tnxId = this.product.getTnx_id().getStringValue();
				try
				{
					String applicantRef = ((BulkFile) this.product).getBulk()
							.getApplicant_reference()
							.toString();
					((BulkFile) this.product).setChildTnxLoaded(false);
					((BulkFile) this.product).retrieveFileFromTnx(refId, tnxId);
					((BulkFile) this.product).getBulk().getApplicant_reference().setValue(applicantRef);
					if(!this.product.getCrossReferences().isEmpty()) {
			
						setSecureEmailBulkUpload();
						}
				}
				catch (GTPException e)
				{
					LOG.error("Failed to retrieve child bulk transactions");
					throw new InitializationException("Failed to retrieve child bulk transactions", e);
				}
			}
		
		else if(this.product instanceof ExportLetterOfCreditFile)
		{	handleNarrativeForELC(this.product);
		}	
			if (LOG.isDebugEnabled())
			{
				LOG.debug("About to export the product: " + this.product);
			}
			// Eventually retrieve the main bank from previous record (used??)
			this.mainBankAbbvName = this.product.getMain_bank().getAbbv_name().getValue();
			if (this.mainBankAbbvName == null)
			{
				MasterBank masterBank = new MasterBank();
				try
				{
					masterBank.retrieveBankFromProduct(
							this.product.getRef_id().getValue(),
								this.product.getMain_bank_role_code());
				}
				catch (GTPException e)
				{
					throw new InterfaceException("Unable to retrieve main bank from the product: "
							+ this.product.getRef_id(), e);
				}
				this.mainBankAbbvName = masterBank.getAbbv_name().getValue();
			}
			if (this.exportFileIntoDirectory)
			{
				// Create attachments
				if (LOG.isDebugEnabled())
				{
					LOG.debug("About to export attachments of the product: " + this.product);
				}
				String att_type;
				if (((user.getCompanyType()).equals(BusinessCodes.N010_BANK))
						|| (user.getCompanyType()).equals(BusinessCodes.N010_BANK_GROUP))
				{
					att_type = BusinessCodes.N011_BANK_ATTACHMENT;
				}
				else
				{
					att_type = BusinessCodes.N011_CLIENT_ATTACHMENT;
				}
				try
				{
					boolean isPopulated = true;
					// Check if file's content is into attachment or not
					if ((this.product.getListOfAttachments() == null)
							|| (this.product.getListOfAttachments().size() == 0))
					{
						isPopulated = false;
					}
					else
					{
						for (Iterator<Attachment> ite = this.product.getListOfAttachments()
								.iterator(); ite.hasNext();)
						{
							Attachment att = ite.next();
							if ((att.getFile_attachment() == null)
									|| (att.getFile_attachment().getValue() == null)
										|| (att.getFile_attachment().getValue().length == 0))
							{
								isPopulated = false;
								break;
							}
						}
					}
					// If attachments are not populated, get it into DB
					if (!isPopulated)
					{
						retrieveAttachmentsFromDB(this.mainBankAbbvName, this.product, att_type);
					}
					else if (this.product.getListOfAttachments() != null)
					{
						for (Iterator<Attachment> ite = this.product.getListOfAttachments()
								.iterator(); ite.hasNext();)
						{
							Attachment att = ite.next();
							if ((att.getFile_attachment() != null)
									&& (att.getFile_attachment().getValue() != null)
										&& (att.getFile_attachment().getValue().length != 0))
							{
								InputStream instream = new ByteArrayInputStream(
										att.getFile_attachment().getValue());
								fireAttachmentContent(
										instream,
											this.product.getProduct_code().getValue(),
											this.product.getRef_id().getValue(),
											this.product.getTnx_id().getValue(),
											this.product.getMain_bank().getAbbv_name().getValue(),
											att.getFile_name().getValue(),
											att.getAttachment_id().toString());
							}
						}
					}
				}
				catch (Exception e)
				{
					throw new InterfaceException("Unable to create binary file for the product: "
							+ this.product.getRef_id().getValue(), e);
				}
			}
			// Create xml
			if (LOG.isDebugEnabled())
			{
				LOG.debug("About to export product as XML: " + this.product);
			}
			try
			{
				createXMLFile(
						this.mainBankAbbvName,
							this.product.getProduct_code().getValue(),
							this.product.getRef_id().getValue(),
							this.product.getTnx_id().getValue());
			}
			catch (Exception e)
			{
				throw new InterfaceException("Unable to create xml file for the product: "
						+ this.product.getRef_id().getValue(), e);
			}
			if (LOG.isDebugEnabled())
			{
				LOG.debug(
						"The product as XML and its attachments have been successfully exported: "
								+ this.product);
			}
		}
		else if (object instanceof BulkObject)
		{
			BulkObject bulkObject = (BulkObject) object;
			File file = new File(
					getAbsoluteOutputDirectory((String) (getEnvironment().getEntry(BANK)), bulkObject),
					getKeyValue(bulkObject));
			getEnvironment().setEntry(FILENAME_ENVIRONMENT_PROPERTY, file);
			// replace previous file's type
			getEnvironment().setEntry(FILETYPE_ENVIRONMENT_PROPERTY, FILETYPE_BULK_XML);
			// Create xml
			if (LOG.isDebugEnabled())
			{
				LOG.debug("About to export bulkObject as XML: " + bulkObject);
			}
			try
			{
				String xml = bulkObject.toExportedXML();
				if (LOG.isDebugEnabled())
				{
					LOG.debug(
							"About to continue with encoding "
									+ Interfaces.getEncoding()
										+ " and content: "
										+ xml);
				}
				byte[] bytes = xml.getBytes(Interfaces.getEncoding());
				for (int j = 0; j < bytes.length; j++)
				{
					fire(bytes[j]);
				}
				fire(-1);
			}
			catch (Exception e)
			{
				throw new InterfaceException("Unable to create xml from bulkObject: " + bulkObject, e);
			}
			if (LOG.isDebugEnabled())
			{
				LOG.debug("The bulkObject has been successfully exported: " + bulkObject);
			}
		}
		else
		{
			String msg = "The object: " + object + " is not a portal transaction product or BulkObject.";
			LOG.error(msg);
			throw new InitializationException(msg);
		}
	}

	private File getAbsoluteOutputDirectory(String bankName, BulkObject bulkObject)
	{
		StringBuilder bulkObjectName = new StringBuilder(bulkObject.getClass().getName());
		// TODO add the code to include key value in file name.
		if (directory != null && dirMainbank && dirProductcode)
		{
			return new File(new File(directory, bankName), bulkObjectName.toString());
		}
		else if (directory != null && dirMainbank)
		{
			return new File(directory, bankName);
		}
		else if (directory != null && dirProductcode)
		{
			return new File(directory, bulkObjectName.toString());
		}
		else if (directory != null)
		{
			return new File(directory);
		}
		return new File(new File(bankName), bulkObjectName.toString());
	}

	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.interfaces.core.Component#init()
	 */
	@Override
	public void init()
	{
		this.directory = getConfiguration().getProperty(DIRECTORY_PROPERTY);
		this.exportFileIntoDirectory = getConfiguration()
				.getProperty(EXPORT_FILE_INTO_THE_DIRECTORY) != null
						? Boolean.valueOf(getConfiguration().getProperty(EXPORT_FILE_INTO_THE_DIRECTORY))
								.booleanValue()
						: false;
		this.embedContentIntoTheXML = getConfiguration()
				.getProperty(EMBED_FILE_CONTENT_INTO_THE_XML) != null
						? Boolean
								.valueOf(getConfiguration().getProperty(EMBED_FILE_CONTENT_INTO_THE_XML))
								.booleanValue()
						: false;
	}

	/**
	 * This method try to retrieve transaction file's attachments on DB
	 */
	private void retrieveAttachmentsFromDB(String bankName,
			TransactionProductFile transactionProductFile, String companyType) throws Exception
	{
		LOG.debug("OutgoingProcessor, start");
		List<Attachment> attachments = new ArrayList<Attachment>();
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet resultSet = null;
		List<Object> bindVariable = new ArrayList<Object>();
		String productCode = transactionProductFile.getProduct_code().getValue();
		Integer companyId = transactionProductFile.getCompany_id().getValue();
		String refId = transactionProductFile.getRef_id().getValue();
		String tnxId = transactionProductFile.getTnx_id().getValue();
		String brchCode = transactionProductFile.getBrch_code().getValue();
		StopoverService stopOverService = null;
		if (BusinessCodes.N001_LN.equals(transactionProductFile.getProduct_code().getValue())
				|| (BusinessCodes.N001_BK.equals(transactionProductFile.getProduct_code().getValue())
						&& BusinessCodes.N047_BK_LOAN_REPRICING
								.equals(transactionProductFile.getSub_product_code().getValue())))
		{
			stopOverService = (StopoverService) TurbineServices.getInstance()
					.getService(StopoverService.LOAN_SERVICE_NAME);
		}
		else
		{
			stopOverService = (StopoverService) TurbineServices.getInstance()
					.getService(StopoverService.SERVICE_NAME);
		}
		boolean needStop = stopOverService.isStopoverTransaction(transactionProductFile);
		if (LOG.isDebugEnabled())
		{
			LOG.debug(
					"Retrieve Attachments From DB, references: product Code="
							+ productCode
								+ ", company Id="
								+ companyId
								+ ", reference Id="
								+ refId
								+ ", transaction Id="
								+ tnxId
								+ ", branch Code="
								+ brchCode);
		}
		try
		{
			con = PoolBrokerService.getNewConnection();
			StringBuilder mdlString = new StringBuilder();
			mdlString.append("select ATTACHMENT_ID ")
					.append(" from ")
					.append(TechnicalResourceProvider.TABLE_ATTACHMENT)
					.append(" where ")
					.append("BRCH_CODE = ? and ")
					.append("COMPANY_ID = ? and ")
					.append("REF_ID = ? and ")
					.append("TNX_ID = ? and ");
			if (!needStop)
			{
				mdlString.append("TYPE = ? and ");
			}
			mdlString.append("(STATUS <> ? ").append(" or STATUS IS NULL )");
			if (LOG.isDebugEnabled())
			{
				LOG.debug("About to retrieve attachment id, query: " + mdlString.toString());
			}
			stmt = con.prepareStatement(mdlString.toString());
			bindVariable.add(brchCode);
			bindVariable.add(companyId);
			bindVariable.add(refId);
			bindVariable.add(tnxId);
			if (!needStop)
			{
				bindVariable.add(companyType);
			}
			bindVariable.add(AttachmentStatus.DELETED_PENDING);
			Utils.bindValueToPreparedStatement(stmt, bindVariable);
			resultSet = stmt.executeQuery();
			ArrayList<Integer> attachmentIds = new ArrayList<Integer>();
			while (resultSet.next())
			{
				attachmentIds.add(new Integer(resultSet.getInt(1)));
			}
			for (Iterator<Integer> ite = attachmentIds.iterator(); ite.hasNext();)
			{
				int attachmentId = ite.next().intValue();
				if (LOG.isDebugEnabled())
				{
					LOG.debug("About to retrieve attachment name for id: " + attachmentId);
				}
				PreparedStatement attachStmt = null;
				ResultSet attachResSet = null;
				List<Object> bindVar = new ArrayList<Object>();
				try
				{
					// A new connection is required here since we may rollback/commit for the sake of the
					// BLOB utilization.
					mdlString = new StringBuilder();
					mdlString.append("select FILE_ATTACHMENT, FILE_NAME, DOC_ID, DMS_ID, TYPE ")
							.append(" from ")
							.append(TechnicalResourceProvider.TABLE_ATTACHMENT)
							.append(" where ")
							.append("ATTACHMENT_ID = ? ");
					bindVar.add(attachmentId);
					attachStmt = con.prepareStatement(mdlString.toString());
					Utils.bindValueToPreparedStatement(attachStmt, bindVar);
					attachResSet = attachStmt.executeQuery();
					if (attachResSet.next())
					{
						// File name Retrieve the attachment
						String fileName = attachResSet.getString(2);
						if (LOG.isDebugEnabled())
						{
							LOG.debug("Attachment name : " + fileName);
						}
						// Get file
						DBAdapter dbAdapter = PoolBrokerService.getDBAdapter();
						String databaseAdaptor = dbAdapter.getName();
						DMSAttachmentService dmsService = (DMSAttachmentService) TurbineServices
								.getInstance()
								.getService(DMSAttachmentService.SERVICE_NAME);
						if ((!dmsService.isDMSEnabled() || (StringUtils.isEmpty(attachResSet.getString(3))
								&& StringUtils.isEmpty(attachResSet.getString(4))))
								&& !dmsService.isAttachmentAllowedtoDMS(attachResSet.getString(5)))
						{
							if ("DBOracle".equals(databaseAdaptor)
									|| "DBOracle8i".equals(databaseAdaptor) || "DBPostgreSQL".contentEquals(databaseAdaptor))
							{
								File file = new File(getAbsoluteOutputDirectory(bankName, productCode),
										refId + "_" + tnxId + "_" + attachmentId + "_" + fileName);
								getEnvironment().setEntry(FILENAME_ENVIRONMENT_PROPERTY, file);
								// replace previous file's type
								getEnvironment().setEntry(
										FILETYPE_ENVIRONMENT_PROPERTY,
											FILETYPE_PRODUCT_ATTACHMENT);
								if (LOG.isDebugEnabled())
								{
									LOG.debug("About to create the attachment file: " + file);
								}
								ProxyOutputStream proxyOut = new ProxyOutputStream();
								dbAdapter.retrieveBLOB(proxyOut, attachResSet, "FILE_ATTACHMENT");
								if (proxyOut.getException() != null)
								{
									throw new InterfaceException(
											"Outgoing Processor, retrieveAttachmentsFromDB, proxy Exception :",
											proxyOut.getException());
								}
								// File -1 to tells everything has been read
								fire(-1);
							}
							else
							{
								Blob blob = attachResSet.getBlob(1);
								InputStream instream = blob.getBinaryStream();
								fireAttachmentContent(
										instream,
											transactionProductFile.getProduct_code().getValue(),
											refId,
											tnxId,
											transactionProductFile.getMain_bank()
													.getAbbv_name()
													.getValue(),
											fileName,
											Integer.toString(attachmentId));
								// Close input stream
								instream.close();
								//
								// File -1 to tells everything has been read
							}
						}
					}
					if (LOG.isDebugEnabled())
					{
						LOG.debug("One attachment processed.");
					}
					Attachment attachment = new Attachment();
					attachment.retrieveAttachmentsFromTnx(refId, tnxId, Integer.toString(attachmentId));
					attachments.add(attachment);
				}
				catch (Exception e)
				{
					throw new InterfaceException(
							"Outgoing Processor, retrieveAttachmentsFromDB, read attachment.", e);
				}
				finally
				{
					Utils.closeResources(attachResSet);
					Utils.closeResources(attachStmt);
				}
			}
		}
		catch (Exception e)
		{
			throw new InterfaceException("Outgoing Processor, retrieveAttachmentsFromDB", e);
		}
		finally
		{
			Utils.closeResources(con, stmt, resultSet);
		}
		transactionProductFile.setListOfAttachments(attachments);
		if(LOG.isDebugEnabled())
		{
			LOG.debug("OutgoingProcessor, end");
		}
		LOG.info("OutgoingProcessor, end");
	}

	public String getKeyValue(BulkObject bulkObject)
	{
		// result
		StringBuilder keyValues = new StringBuilder();
		// loop
		Iterator referencesIterarator = bulkObject.getKeys().iterator();
		boolean isFirst = true;
		while (referencesIterarator.hasNext())
		{
			String bulkReference = (String) referencesIterarator.next();
			Object field;
			try
			{
				field = bulkObject.getClass().getField(bulkReference).get(bulkObject);
			}
			catch (NoSuchFieldException nsfe)
			{
				continue;
			}
			catch (IllegalAccessException iae)
			{
				continue;
			}
			if (!isFirst)
			{
				keyValues.append("-");
			}
			if ((field instanceof BulkField))
			{
				keyValues.append(field.toString());
			}
			isFirst = false;
		}
		return keyValues.toString();
	}
	
	protected void setSecureEmailBulkUpload() throws GTPException
	{
		String refId = "";
		String tnxId = "";
		BulkFile theFile = ((BulkFile) this.product);
		// iterate over cross reference
		for (@SuppressWarnings("rawtypes")
		Iterator itr = theFile.getCrossReferences().iterator(); itr.hasNext();)
		{
			CrossReference crossReference = (CrossReference) itr.next();
			// get the reference and transaction id
			refId = crossReference.getRef_id().getStringValue();
			tnxId = crossReference.getTnx_id().getStringValue();
		}
		SecureEmailFile bulkFileUploadFile = new SecureEmailFile();
		if (!"".equals(refId) && !"".equals(tnxId))
		{
			// retrieve the bulk file upload file
			bulkFileUploadFile.retrieveFileFromTnx(refId, tnxId);
			theFile.setBulkFileUploadFile(bulkFileUploadFile);
		}
	}
	
	private void handleNarrativeForELC(TransactionProductFile product){
		String narrativeGoods = ((ExportLetterOfCreditFile) product).getNarrative_goods().getText().getValue();
		String narrativeDocuments = ((ExportLetterOfCreditFile) product).getNarrative_documents_required().getText().getValue();
		String narrativeAdditional = ((ExportLetterOfCreditFile) product).getNarrative_additional_instructions().getText().getValue();
		String narrativeSpecial = ((ExportLetterOfCreditFile) product).getNarrative_special_beneficiary().getText().getValue();
		if(StringUtils.isNotBlank(narrativeGoods) && (narrativeGoods.startsWith("<issuance>") || narrativeGoods.startsWith("<amendments>"))) {
		    String narrative_goods = StringUtils.substringBetween(narrativeGoods, "<text>", "</text>");
		    ((ExportLetterOfCreditFile) product).getNarrative_goods().getText().setValue(narrative_goods);
		}
		if(StringUtils.isNotBlank(narrativeDocuments) && (narrativeDocuments.startsWith("<issuance>") || narrativeDocuments.startsWith("<amendments>"))) {
			String narrative_Documents = StringUtils.substringBetween(narrativeDocuments, "<text>", "</text>");
			((ExportLetterOfCreditFile) product).getNarrative_documents_required().getText().setValue(narrative_Documents);
		}
		if(StringUtils.isNotBlank(narrativeAdditional) && (narrativeAdditional.startsWith("<issuance>") || narrativeAdditional.startsWith("<amendments>"))) {
			String narrative_Additional = StringUtils.substringBetween(narrativeAdditional, "<text>", "</text>");
			((ExportLetterOfCreditFile) product).getNarrative_additional_instructions().getText().setValue(narrative_Additional);
		}
		if(StringUtils.isNotBlank(narrativeSpecial) && (narrativeSpecial.startsWith("<issuance>") || narrativeSpecial.startsWith("<amendments>"))) {
			String narrative_Special = StringUtils.substringBetween(narrativeSpecial, "<text>", "</text>");
			((ExportLetterOfCreditFile) product).getNarrative_special_beneficiary().getText().setValue(narrative_Special);
		}
	}
}
