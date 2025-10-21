package com.misys.portal.product.ic.common;

import static com.misys.portal.common.resources.TechnicalResourceProvider.AUDIT_LINE_ITEMS;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import org.apache.commons.lang.StringUtils;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import com.misys.portal.cib.product.ic.common.TemplateImportCollectionFile;

import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.GTPDocumentParser;
import com.misys.portal.common.bulk.field.IdField;
import com.misys.portal.common.bulk.field.ReferenceIdField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.TransactionIdField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.product.common.Attachment;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.Charge;
import com.misys.portal.product.common.CrossReference;
import com.misys.portal.product.common.Document;
import com.misys.portal.product.common.MasterCharge;
import com.misys.portal.product.common.MasterDocument;
import com.misys.portal.product.common.MasterPaymentTenor;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.common.PaymentTenor;
import com.misys.portal.product.common.StructuredAddress;
import com.misys.portal.product.ls.common.MasterProductLicenseLink;
import com.misys.portal.product.ls.common.ProductLicenseLink;
import com.misys.portal.product.util.FileVisitor;
import com.misys.portal.product.util.TransactionProduct;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.TransactionProductUtil;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.product.validator.ICValidatorService;
import com.misys.portal.product.validator.NCTransactionFileValidatorFactory;
import com.misys.portal.product.validator.NCTransactionProductFileValidatorService;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;


/**
 * Description of a Import Collection File = Import Collection + banks (3), narrative (1), attachments
 * (n) and documents (n). Creation date: (16/12/2000 16:08:21)
 *
 * @author: Matthieu
 */
public class ImportCollectionFile extends com.misys.portal.product.util.TransactionProductFile
{
	// main values
	private ImportCollection importCollection = new ImportCollection();
	
    private StructuredAddress drawer_address = new StructuredAddress();
	
	private StructuredAddress drawee_address = new StructuredAddress();

	// banks
	private Bank remitting_bank = new Bank();

	private Bank collecting_bank = new Bank();

	private Bank presenting_bank = new Bank();

	// Linked Licenses
	private List<ProductLicenseLink> listOfLicenses = new ArrayList<ProductLicenseLink>();

	// narrative
	private Narrative narrative_description_goods = new Narrative();

	private Narrative narrative_additional_instructions = new Narrative();

	private Narrative bo_comment = new Narrative();

	private Narrative free_format_text = new Narrative();

	private Narrative return_comments = new Narrative();

	// documents
	private ArrayList listOfDocuments = new ArrayList();
	
	// payment Tenor list
    private ArrayList<PaymentTenor> listOfPaymentTenors = new ArrayList<PaymentTenor>();
	
	
	
	private static final String SQL_DELETE_CROSS_REFERENCE_TNX = "DELETE FROM "
			+ TechnicalResourceProvider.TABLE_PRODUCT_CROSS_REFERENCE_TNX
				+ " WHERE  ((ref_id = ? and tnx_id = ? and product_code = ?)  or (child_ref_id = ? and child_tnx_id = ? and child_product_code = ?)) and type_code not in('"
				+ BusinessCodes.N043_ACTION_REQUIRED
				+ "','"
				+ BusinessCodes.N043_ACCEPTANCE_OF
				+ "','"
				+ BusinessCodes.N043_RESUBMISSION_FROM
				+ "')";

	/**
	 * Import Collection File constructor comment.
	 */
	public ImportCollectionFile()
	{
		super();
		getProduct_code().setValue(BusinessCodes.N001_IC);
	}
	
	/**
	 * Creates an Import Collection File from a Master Collection File without user: no default values
	 */
	public ImportCollectionFile(MasterImportCollectionFile masterFile) throws GTPException
	{
		this();

		// main object
		this.importCollection = new ImportCollection(masterFile.getMasterImportCollection());

		// get banks from the Master Import Collection File
		this.remitting_bank = new Bank(masterFile.getRemitting_bank());
		this.collecting_bank = new Bank(masterFile.getCollecting_bank());
		this.presenting_bank = new Bank(masterFile.getPresenting_bank());

		// narrative
		this.narrative_description_goods = new Narrative(masterFile.getNarrative_description_goods());
		this.narrative_additional_instructions = new Narrative(
				masterFile.getNarrative_additional_instructions());
		this.bo_comment = new Narrative();
		this.free_format_text = new Narrative();

		// documents
		ArrayList masterDocuments = masterFile.getListOfDocuments();
		for (Iterator ite = masterDocuments.iterator(); ite.hasNext();)
		{
			this.listOfDocuments.add(new Document((MasterDocument) ite.next()));
		}
		// Linked License
		for (Iterator ite = masterFile.getListOfLicenses().iterator(); ite.hasNext();)
		{
			ProductLicenseLink lsLink = new ProductLicenseLink((MasterProductLicenseLink) ite.next());
			getListOfLicenses().add(lsLink);
		}

		MasterCharge masterCharge;
		for (Iterator ite = masterFile.getListOfCharges().iterator(); ite.hasNext();)
		{
			masterCharge = (MasterCharge) ite.next();
			getListOfCharges().add(new Charge(masterCharge));
		}

		/*
		 * for (Iterator ite = masterFile.getCrossReferences().iterator(); ite.hasNext();) {
		 * CrossReference tnx = new CrossReference((MasterCrossReference)ite.next());
		 * getCrossReferences().add(tnx); }
		 */
	}

	
	/**
	 * Creates an Import Collection File from a Master Collection File without user: no default values
	 */
	public ImportCollectionFile(TemplateImportCollectionFile templateFile) throws GTPException
	{
		super(templateFile);

		getProduct_code().setValue(BusinessCodes.N001_IC);
		// main object
		this.importCollection = new ImportCollection(templateFile.getImportCollection());

		// get banks from the Master Import Collection File
		this.remitting_bank = new Bank(templateFile.getRemitting_bank());
		this.collecting_bank = new Bank(templateFile.getCollecting_bank());
		this.presenting_bank = new Bank(templateFile.getPresenting_bank());

		// narrative
		this.narrative_description_goods = new Narrative(templateFile.getNarrative_description_goods());
		this.narrative_additional_instructions = new Narrative(
				templateFile.getNarrative_additional_instructions());
		this.bo_comment = new Narrative();
		this.free_format_text = new Narrative();

		// documents

		for (Iterator ite = templateFile.getListOfDocuments().iterator(); ite.hasNext();)
		{
			this.listOfDocuments.add(new Document((MasterDocument) ite.next()));
		}
		

	

	}

	/**
	 * Creates an Import Collection File with all related bulk objects from the incoming document.
	 * Creation date: (01/08/2001 19:46:49)
	 */
	public ImportCollectionFile(String xmlString, String language) throws GTPException
	{
		this();

		Map bulkObjects;
		try
		{
			bulkObjects = GTPDocumentParser.getBulkObjects(
					xmlString,
						PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_IC_SAVE_URL),
						language);
		}
		catch (IOException ioe)
		{
			throw new GTPException(ioe);
		}
		fillFileWith(bulkObjects);

		retrieveListOfValidationSteps(this.getRef_id().getValue(), this.getTnx_id().getValue());
	}

	/**
	 * @param Visitor Design Pattern
	 */
	@Override
	public void accept(FileVisitor visitor)
	{
		visitor.visit(this);
	}

	/**
	 * Set the remitting bank with the current user's (bank) company. remitting bank is now set when file
	 * is save in middle office portlet. So defaultICFile() completes remitting bank with current user.
	 *
	 * @param org.apache.turbine.om.security.User
	 */
	public void defaultICFile(GTPUser user) throws GTPException
	{
		// set the remitting bank with the current user's (bank) company.

		// remitting bank is now set when file is save in middle office portlet.
		// So defaultICFile() completes remitting bank with current user.
		// int companyId = user.getCompanyId();

		this.presenting_bank = new Bank(user.getCompanyId());
		this.presenting_bank.setRef_id(this.importCollection.getRef_id());
		this.presenting_bank.setTnx_id(this.importCollection.getTnx_id());
		this.presenting_bank.getRole_code().setValue(BusinessCodes.N008_PRESENTING_BANK);
		this.presenting_bank.setCompany_id(this.importCollection.getCompany_id());
	}

	/**
	 * Delete Import Collection file: import collection, banks (3), narrative (1), attachments (5) and
	 * documents (n). Check tnx_id. Creation date: (05/01/2001 00:29:05)
	 */
	@Override
	public void delete() throws GTPException
	{
		// delete main object
		this.importCollection.deletePrevious();
		
		this.drawee_address.deletePrevious();
		this.drawer_address.deletePrevious();

		// delete previous remitting bank
		this.remitting_bank.deletePrevious();

		// delete previous collecting bank
		this.collecting_bank.deletePrevious();

		// delete previous presenting bank
		this.presenting_bank.deletePrevious();

		// delete narrative
		this.narrative_description_goods.deletePrevious();
		this.narrative_additional_instructions.deletePrevious();
		this.bo_comment.deletePrevious();
		this.free_format_text.deletePrevious();
		this.return_comments.deletePrevious();

		// delete documents
		Document tmpDocument;
		for (Iterator ite = getListOfDocuments().iterator(); ite.hasNext();)
		{
			tmpDocument = (Document) ite.next();
			tmpDocument.deletePrevious();
		}

		for (Iterator ite = this.getListOfLicenses().iterator(); ite.hasNext();)
		{
			ProductLicenseLink lsLink = (ProductLicenseLink) ite.next();
			lsLink.deletePrevious();
		}
		// super
		super.delete();
	}

	/**
	 * Delete the previous cross references
	 */
	@Override
	public void deletePreviousCrossReferences() throws GTPException
	{
		Connection con = null;
		PreparedStatement preparedStmt = null;
		StringBuilder statement = null;

		try
		{
			con = PoolBrokerService.getConnection();
			statement = new StringBuilder();
			preparedStmt = con.prepareStatement(SQL_DELETE_CROSS_REFERENCE_TNX);
			preparedStmt.setString(1, getRef_id().getValue());
			preparedStmt.setString(2, getTnx_id().getValue());
			preparedStmt.setString(3, getProduct_code().getValue());
			preparedStmt.setString(4, getRef_id().getValue());
			preparedStmt.setString(5, getTnx_id().getValue());
			preparedStmt.setString(6, getProduct_code().getValue());
			preparedStmt.executeUpdate();
			preparedStmt.close();

			statement.setLength(0);
			if (!BusinessCodes.N005_FULL_SIGHT_PAID.equals(this.getProd_stat_code().getValue()))
			{
				statement.append("update ")
						.append(TechnicalResourceProvider.TABLE_PRODUCT_CROSS_REFERENCE_TNX)
						// set
						.append(" set CHILD_TNX_ID=null ")
						// where
						.append(" where ")
						.append(" ((ref_id = ? and tnx_id = ? and product_code = ?) ")
						.append(
								" or (child_ref_id = ? and child_tnx_id = ? and child_product_code = ?)) ")
						.append("and type_code ='")
						.append(BusinessCodes.N043_ACTION_REQUIRED)
						.append("'");
				preparedStmt = con.prepareStatement(statement.toString());
				preparedStmt.setString(1, getRef_id().getValue());
				preparedStmt.setString(2, getTnx_id().getValue());
				preparedStmt.setString(3, getProduct_code().getValue());
				preparedStmt.setString(4, getRef_id().getValue());
				preparedStmt.setString(5, getTnx_id().getValue());
				preparedStmt.setString(6, getProduct_code().getValue());
				preparedStmt.executeUpdate();
			}
			for (Iterator ite = getCrossReferences().iterator(); ite.hasNext();)
			{
				CrossReference reference = (CrossReference) ite.next();
			  if(reference.getChild_tnx_id() != null && reference.getChild_tnx_id().getValue() != null &&
					  reference.getChild_tnx_id().getValue().equals(getTnx_id().getValue())){
					TransactionProductFile parentTnx = ProductFactory
							.newTransactionProductFile(getTransactionProduct().getProduct_code().getValue());
					parentTnx.retrieveFileFromTnx(reference.getRef_id().getValue(), reference.getTnx_id().getValue());
					parentTnx.getTransactionProduct().getObjectData().removeField("child_tnx_stat_code");
					parentTnx.getTransactionProduct().saveIntoDB();
				}
				
			}
		}
		catch (Exception e)
		{
			throw new GTPException("unable to deletePreviousCrossReferences", e);
		}
		finally
		{
			Utils.closeResources(con, preparedStmt);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.misys.portal.product.util.TransactionProductFile#initialize(java.util.Map)
	 */
	@Override
	public void fillFileWith(Map bulkObjects) throws GTPException
	{
		// Main object
		if (bulkObjects.containsKey(TechnicalResourceProvider.CLASS_PRODUCT_IC_TNX))
		{
			this.importCollection = (ImportCollection) ((List) bulkObjects
					.get(TechnicalResourceProvider.CLASS_PRODUCT_IC_TNX)).iterator().next();
		}

		// Product code (new from scratch)
		getProduct_code().setValue(BusinessCodes.N001_IC);

		// Banks
		Bank tmpBank;
		for (Iterator ite = ((List) bulkObjects.get(TechnicalResourceProvider.CLASS_PRODUCT_BANK_TNX))
				.iterator(); ite.hasNext();)
		{
			tmpBank = (Bank) ite.next();
			tmpBank.setBrch_code(this.importCollection.getBrch_code());
			tmpBank.setRef_id(this.importCollection.getRef_id());

			if (tmpBank.getRole_code().getValue().equals(BusinessCodes.N008_REMITTING_BANK))
			{
				this.remitting_bank = tmpBank;
			}
			else if (tmpBank.getRole_code().getValue().equals(BusinessCodes.N008_COLLECTING_BANK))
			{
				this.collecting_bank = tmpBank;
			}
			else if (tmpBank.getRole_code().getValue().equals((BusinessCodes.N008_PRESENTING_BANK)))
			{
				this.presenting_bank = tmpBank;
			}
		}

		// License Link
		if (bulkObjects.containsKey(TechnicalResourceProvider.CLASS_PRODUCT_LS_LINK))
		{
			// List of LC Linked Licenses
			ProductLicenseLink lsLink;
			for (Iterator itr = ((List) bulkObjects.get(TechnicalResourceProvider.CLASS_PRODUCT_LS_LINK))
					.iterator(); itr.hasNext();)
			{
				lsLink = (ProductLicenseLink) itr.next();
				lsLink.setRef_id(getImportCollection().getRef_id());
				lsLink.setBrch_code(getImportCollection().getBrch_code());
				lsLink.setCompany_id(getImportCollection().getCompany_id());
				getListOfLicenses().add(lsLink);
			}
		}
	   
	   //payment tenor details	
	   this.fillPaymentTenorDetails(bulkObjects);
		
		// Narratives
		Narrative tmpNarrative;
		List narrativesSet = (List) bulkObjects
				.get(TechnicalResourceProvider.CLASS_PRODUCT_NARRATIVE_TNX);
		for (Iterator ite = narrativesSet.iterator(); ite.hasNext();)
		{
			tmpNarrative = (Narrative) ite.next();
			tmpNarrative.setBrch_code(this.importCollection.getBrch_code());
			tmpNarrative.setRef_id(this.importCollection.getRef_id());

			if (tmpNarrative.getType_code()
					.getValue()
					.equals(BusinessCodes.N009_NARRATIVE_DESCRIPTION_GOODS))
			{
				this.narrative_description_goods = tmpNarrative;
			}
			else if (tmpNarrative.getType_code()
					.getValue()
					.equals(BusinessCodes.N009_NARRATIVE_ADDITIONAL_INSTRUCTIONS))
			{
				this.narrative_additional_instructions = tmpNarrative;
			}
			else if (tmpNarrative.getType_code()
					.getValue()
					.equals(BusinessCodes.N009_NARRATIVE_BO_COMMENT))
			{
				this.bo_comment = tmpNarrative;
			}
			else if (tmpNarrative.getType_code()
					.getValue()
					.equals(BusinessCodes.N009_NARRATIVE_FREE_FORMAT_TEXT))
			{
				this.free_format_text = tmpNarrative;
			}
			else if (BusinessCodes.N009_NARRATIVE_RETURN_COMMENTS
					.equals(tmpNarrative.getType_code().getValue()))
			{
				this.return_comments = tmpNarrative;
			}
		}
		StructuredAddress address;
		for (Iterator ite = ((List) bulkObjects.get(TechnicalResourceProvider.CLASS_PRODUCT_STRUCTURED_ADDRESS_TNX))
				.iterator(); ite.hasNext();)
		{
			address = (StructuredAddress) ite.next();
			address.setBrch_code(this.importCollection.getBrch_code());
			address.setRef_id(this.importCollection.getRef_id());
			if (BusinessCodes.N120_DRAWEE.equals(address.getType().getStringValue()))
			{
				this.drawee_address = address;
			}
			else if (BusinessCodes.N120_DRAWER.equals(address.getType().getStringValue()))
			{
				this.drawer_address = address;
			}
			
			
		}
		// Documents
		if (bulkObjects.get(TechnicalResourceProvider.CLASS_PRODUCT_DOCUMENT_TNX) != null)
		{
			Document tmpDocument;
			for (Iterator ite = ((List) bulkObjects
					.get(TechnicalResourceProvider.CLASS_PRODUCT_DOCUMENT_TNX)).iterator(); ite
							.hasNext();)
			{
				tmpDocument = (Document) ite.next();
				tmpDocument.setBrch_code(this.importCollection.getBrch_code());
				tmpDocument.setRef_id(this.importCollection.getRef_id());

				this.listOfDocuments.add(tmpDocument);
			}
		}

		// super
		super.fillFileWith(bulkObjects);
	}
	
	private void fillPaymentTenorDetails(Map bulkObjects) {
		
		if (bulkObjects.containsKey(TechnicalResourceProvider.CLASS_PRODUCT_PAYMENT_TENOR_TNX))
		{
			PaymentTenor paymentTenor;
			for (Iterator itr = ((List) bulkObjects.get(TechnicalResourceProvider.CLASS_PRODUCT_PAYMENT_TENOR_TNX))
					.iterator(); itr.hasNext();)
			{
				paymentTenor = (PaymentTenor) itr.next();
				paymentTenor.setBrch_code(getImportCollection().getBrch_code());
				paymentTenor.setCompany_id(getImportCollection().getCompany_id());
				paymentTenor.setRef_id(getImportCollection().getRef_id());
                paymentTenor.setTnx_id(getImportCollection().getTnx_id());
				getListOfPaymentTenors().add(paymentTenor);
			}
		}	

	}

	@Override
	public Narrative getBo_comment()
	{
		return this.bo_comment;
	}

	/**
	 * @return com.misys.portal.product.common.Bank
	 */
	public com.misys.portal.product.common.Bank getCollecting_bank()
	{
		return this.collecting_bank;
	}

	@Override
	public Narrative getFree_format_text()
	{
		return this.free_format_text;
	}

	/**
	 * @return com.misys.portal.product.ec.common.ImportCollection
	 */
	public ImportCollection getImportCollection()
	{
		return this.importCollection;
	}

	/**
	 * @return java.util.ArrayList
	 */
	public java.util.ArrayList getListOfDocuments()
	{
		return this.listOfDocuments;
	}

	/**
	 * @return get the List of licenses
	 */
	public List<ProductLicenseLink> getListOfLicenses()
	{
		return this.listOfLicenses;
	}

	/**
	 * @return Bank
	 */
	@Override
	public Bank getMain_bank()
	{
		return this.presenting_bank;
	}

	/**
	 * @return java.lang.String
	 */
	@Override
	public java.lang.String getMain_bank_role_code()
	{
		return BusinessCodes.N008_PRESENTING_BANK;
	}

	/**
	 * @return com.misys.portal.product.lc.common.LetterOfCredit
	 */
	public Narrative getNarrative_additional_instructions()
	{
		return this.narrative_additional_instructions;
	}

	/**
	 * @return com.misys.portal.product.lc.common.LetterOfCredit
	 */
	public Narrative getNarrative_description_goods()
	{
		return this.narrative_description_goods;
	}

	/**
	 * @return com.misys.portal.product.common.Bank
	 */
	public com.misys.portal.product.common.Bank getPresenting_bank()
	{
		return this.presenting_bank;
	}

	/**
	 * @author: C�dric
	 * @return com.misys.portal.product.common.Bank
	 */
	public com.misys.portal.product.common.Bank getRemitting_bank()
	{
		return this.remitting_bank;
	}

	@Override
	public Narrative getReturn_comments()
	{
		return this.return_comments;
	}

	@Override
	public TransactionProduct getTransactionProduct()
	{
		return getImportCollection();
	}
	
	public ArrayList<PaymentTenor> getListOfPaymentTenors()
	{
		return listOfPaymentTenors;
	}

	public void setListOfPaymentTenors(ArrayList<PaymentTenor> listOfPaymentTenors)
	{
		this.listOfPaymentTenors = listOfPaymentTenors;
	}

	/**
	 * Initialize the list of documents attached to the current IC File. Creation date: (01/08/2001
	 * 16:44:58)
	 */
	public void initializeListOfDocuments(String referenceId, String tnxId) throws GTPException
	{

		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();

		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();

			// Create query string
			query.append("Select document_id from ")
					.append(TechnicalResourceProvider.TABLE_PRODUCT_DOCUMENT_TNX)
					.append(" where ref_id = ? ")
					.append("   and tnx_id = ? ")
					.append(" order by 1");

			stmt = con.prepareStatement(query.toString());
			stmt.setString(1, referenceId);
			stmt.setString(2, tnxId);
			rset = stmt.executeQuery();

			while (rset.next())
			{
				int documentId = rset.getInt(1);
				Document tempDocument = new Document();
				tempDocument.retrieveDocumentFromProductTnx(referenceId, tnxId, documentId);
				this.listOfDocuments.add(tempDocument);
			}

		}
		catch (Exception e)
		{

			if (query.length() == 0)
			{
				query = new StringBuilder("No Statement");
			}

			throw new GTPException(null, "InitializeListOfDocuments -" + query.toString(), e);
		}
		finally
		{

			Utils.closeResources(con, stmt, rset);
		}

	}

	/**
	 * Insert the method's description here. Creation date: (07/09/2001 17:53:20)
	 *
	 * @param data org.apache.turbine.util.RunData
	 * @param refId java.lang.String
	 * @param tnxId java.lang.String
	 * @param listOfMainBanks boolean
	 */
	@Override
	public void retrieveFileFromTnx(java.lang.String refId, java.lang.String tnxId)
			throws com.misys.portal.common.tracer.GTPException
	{
		// set main values
		this.importCollection.retrieveFromTnx(refId, tnxId);

		// set banks
		List<BulkObject> bankList = this.retrieveAllBanksFromProduct(refId,tnxId);
		for (BulkObject bulkObject : bankList) {
			Bank bank = (Bank) bulkObject;
			switch (bank.getRole_code().getValue()) {
			case BusinessCodes.N008_REMITTING_BANK:
				this.setRemitting_bank(bank);
				break;
			case BusinessCodes.N008_COLLECTING_BANK:
				this.setCollecting_bank(bank);
				break;
			case BusinessCodes.N008_PRESENTING_BANK:
				this.setPresenting_bank(bank);
				break;
			}
		}
		
		// set narrative
		List<BulkObject> narrativeList = this.retrieveAllNarrativesFromExisting(refId, tnxId);
		// set Master narratives
		for (BulkObject bulkObject : narrativeList) {
			Narrative narrative = (Narrative) bulkObject;
			switch (narrative.getType_code().getValue()) {
				case BusinessCodes.N009_NARRATIVE_DESCRIPTION_GOODS:
					this.setNarrative_description_goods(narrative);
					break;
				case BusinessCodes.N009_NARRATIVE_BO_COMMENT:
					this.setBo_comment(narrative);
					break;
				case BusinessCodes.N009_NARRATIVE_ADDITIONAL_INSTRUCTIONS:
					this.setNarrative_additional_instructions(narrative);
					break;
				case BusinessCodes.N009_NARRATIVE_FREE_FORMAT_TEXT:
					this.setFree_format_text(narrative);
					break;
				case BusinessCodes.N009_NARRATIVE_RETURN_COMMENTS:
					this.setReturn_comments(narrative);
					break;
			}
		}
		
		List<BulkObject> addressList = this.retrieveAllStructuredAddressFromProduct(refId,tnxId);
		for (BulkObject bulkObject : addressList) {
			StructuredAddress address = (StructuredAddress) bulkObject;
			switch (address.getType().getValue()) {
			case BusinessCodes.N120_DRAWEE:
				this.setDrawee_address(address);
				break;
			case BusinessCodes.N120_DRAWER:
				this.setDrawer_address(address);
				break;
			
			}
		}
		// set documents record
		initializeListOfDocuments(refId, tnxId);

		List references = Utils.getLinkedLicenses(refId, tnxId);
		for (Iterator itr = references.iterator(); itr.hasNext();)
		{
			List ref = (List) itr.next();
			String ref_id = (String) ref.get(0);
			String tnx_id = (String) ref.get(1);
			String ls_ref_id = (String) ref.get(2);
			ProductLicenseLink lsLink = new ProductLicenseLink();
			lsLink.retrieveFromDB(ref_id, tnx_id, ls_ref_id);
			getListOfLicenses().add(lsLink);
		}
		
		//payment tenor details
		List paymentTenors = getPaymentTenorList(getRef_id().getValue(), getTnx_id().getValue());
		for (Iterator ite = paymentTenors.iterator(); ite.hasNext();)
		{
			List paymentTenor = (List) ite.next();
			String ref_Id = (String) paymentTenor.get(0);
			String tnxI_d = (String) paymentTenor.get(1);
			String paymentTenorId = (String) paymentTenor.get(2);
			PaymentTenor currentItem = new PaymentTenor();
			currentItem.retrieveFromDB(ref_Id, tnxI_d, paymentTenorId);
			getListOfPaymentTenors().add(currentItem);
		}

		// super
		super.retrieveFileFromTnx(refId, tnxId);
	}

	/**
	 * Save Import Collection file: import collection, banks (3), narrative (1), attachments (5) and
	 * documents (n). Check tnx_id. Creation date: (05/01/2001 00:29:05)
	 */
	@Override
	public void save() throws GTPException
	{
		if ((!DefaultResourceProvider.CUSTOMER_INITIATE_IC_ALLOW ||
			(DefaultResourceProvider.CUSTOMER_INITIATE_IC_ALLOW && null != this.importCollection.getSub_tnx_type_code().getValue())) 
			&& StringUtils.isNotEmpty(this.importCollection.getAction_req_code().getValue()) && this.getCrossReferences().size() == 0)
		{
			// add new cross ref
			CrossReference newCrossRef = new CrossReference();
			newCrossRef.getBrch_code().setValue(this.getBrch_code().getValue());
			newCrossRef.getRef_id().setValue(this.getRef_id().getValue());
			newCrossRef.getTnx_id().setValue(this.getTnx_id().getValue());
			newCrossRef.getProduct_code().setValue(this.getProduct_code().getValue());
			newCrossRef.getChild_ref_id().setValue(this.getRef_id().getValue());
			newCrossRef.getChild_product_code().setValue(this.getProduct_code().getValue());
			newCrossRef.getType_code().setValue(BusinessCodes.N043_ACTION_REQUIRED);
			// newCrossRef.getChild_tnx_id().setValue(this.getTnx_id().getValue());
			this.getCrossReferences().add(newCrossRef);
		}
		// super
		super.save();

		// propagate the tnx-id to each file's object
		TransactionIdField tnxId = getTnx_id();
		ReferenceIdField refId = getRef_id();
		StringField brchCode = getBrch_code();
		IdField companyId = getCompany_id();

		// banks
		this.remitting_bank.setTnx_id(tnxId);
		this.collecting_bank.setTnx_id(tnxId);
		this.presenting_bank.setTnx_id(tnxId);

		// narrative
		this.narrative_description_goods.setTnx_id(tnxId);
		this.narrative_additional_instructions.setTnx_id(tnxId);
		this.bo_comment.setTnx_id(tnxId);
		this.free_format_text.setTnx_id(tnxId);
		this.return_comments.setTnx_id(tnxId);
		this.return_comments.setRef_id(refId);
		this.return_comments.setBrch_code(brchCode);
		this.return_comments.setCompany_id(companyId);

		// save main object
		this.importCollection.saveIntoDB();
		
		this.drawee_address.setTnx_id(tnxId);
		this.drawee_address.setRef_id(refId);
		this.drawee_address.setBrch_code(brchCode);
		this.drawee_address.setCompany_id(companyId);
		
		this.drawer_address.setTnx_id(tnxId);
		this.drawer_address.setRef_id(refId);
		this.drawer_address.setBrch_code(brchCode);
		this.drawer_address.setCompany_id(companyId);
		if(DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS)
		{
		this.drawee_address.saveIntoDB();
		this.drawer_address.saveIntoDB();
		}

		// save previous remitting bank
		this.remitting_bank.saveIntoDB();

		// save previous collecting bank
		this.collecting_bank.saveIntoDB();

		// save previous presenting bank
		this.presenting_bank.saveIntoDB();

		// save narrative
		this.narrative_description_goods.saveIntoDB();
		this.narrative_additional_instructions.saveIntoDB();
		this.bo_comment.saveIntoDB();
		this.free_format_text.saveIntoDB();
		this.return_comments.saveIntoDB();

		// save documents
		deleteDocuments();
		List<Attachment> attachList = getListOfAttachments();
		Document tmpDocument;
		for (Iterator ite = getListOfDocuments().iterator(); ite.hasNext();)
		{
			tmpDocument = (Document) ite.next();
			tmpDocument.setTnx_id(tnxId);
			for (Attachment a : attachList)
			{
				if (a.getFile_name()
						.getValue()
						.equals(tmpDocument.getMapped_attachment_name().getValue()))
				{
					tmpDocument.setMapped_attachment_id(a.getAttachment_id());
				}
			}
			tmpDocument.saveIntoDB();
		}

		deleteLicensesFromList(getRef_id().getValue(), getTnx_id().getValue());
		// save List of Licenses
		for (Iterator ite = getListOfLicenses().iterator(); ite.hasNext();)
		{
			ProductLicenseLink lsLink = (ProductLicenseLink) ite.next();
			lsLink.setTnx_id(getImportCollection().getTnx_id());
			lsLink.setRef_id(refId);
			lsLink.setCompany_id(companyId);
			lsLink.saveIntoDB();
		}
		/**
		 * This has been added to copy the payment details from master.
		 * When acknowledgement is received from TI for Reporting and Message events,
		 * the payment tenor details are not part of the response and need to be copied form master.
		 */
		if(getListOfPaymentTenors().isEmpty() && (!BusinessCodes.N002_NEW.equals(getTnx_type_code().getValue()) &&
				!BusinessCodes.N002_AMEND.equals(getTnx_type_code().getValue()))) {
			TransactionProductUtil.copyPaymentTenor(this, getTnx_type_code().getValue());
		}
		deletePaymentTenorDetails();
		savePaymentTenorDetails();
	}
	
	private void savePaymentTenorDetails() throws GTPException {
		for (Iterator ite = getListOfPaymentTenors().iterator(); ite.hasNext();)
		{
			PaymentTenor paymentTenor = (PaymentTenor) ite.next();
			paymentTenor.setTnx_id(getImportCollection().getTnx_id());
			paymentTenor.setRef_id(getImportCollection().getRef_id());
			paymentTenor.setCompany_id(getImportCollection().getCompany_id());
			paymentTenor.saveIntoDB();
		}
	}

	/**
	 * Redefine the common treatment to add insert the maturity date into the calendar.
	 *
	 * @see com.misys.portal.product.util.TransactionProductFile.saveFile (RunData data, GTPAuthorisation
	 *      authorised, String productCode, String operation, String mode, String tnxTypeCode)
	 */
	/*
	 * public void saveFile(GTPAuthorisation authorised, String productCode, String operation, String
	 * mode, String tnxTypeCode, GTPUser user) throws GTPException { // Execute common treatments
	 * super.saveFile(authorised, productCode, operation, mode, tnxTypeCode, user); // Insert maturity
	 * date into the calendar if ((GTPAuthorisation.LEVEL_AUTHORIZED == authorised.getLevel()) &&
	 * BindingCodesResourceProvider.OPERATION_SUBMIT.equals(operation) &&
	 * (BusinessCodes.N005_ACCEPTED.equals(this.getProd_stat_code().getValue()) ||
	 * BusinessCodes.N005_PART_SIGHT_PAID.equals(this.getProd_stat_code() .getValue()) ||
	 * (BusinessCodes.N005_FULL_SIGHT_PAID.equals(this.getProd_stat_code() .getValue()) &&
	 * (BusinessCodes.N010_BANK.equals(user.getCompanyType()) ||
	 * BusinessCodes.N010_BANK_GROUP.equals(user.getCompanyType()))))) { Event event = new Event();
	 * event.setBrch_code(new StringField(DefaultResourceProvider.BRANCH_CODE)); // the event belongs to
	 * the client! event.setCompany_id(this.getCompany_id()); // the event is public event.setType(new
	 * StringField(BusinessCodes.N016_MATURITY)); // Trade references event.setRef_id(this.getRef_id());
	 * event.setTnx_id(this.getTnx_id()); event.setProduct_code(this.getProduct_code());
	 * event.setEntity(this.getEntity()); // Event type is MATURITY => store localization keys
	 * event.setTitle(new StringField("MATURITY_DATE")); event.setDescription(new
	 * StringField("MATURITY_DATE_EVENT_MESSAGE")); // Event main date DateField maturityDate =
	 * this.getImportCollection().maturity_date; // Save event only if maturity date isn't null if
	 * ((maturityDate != null) && !maturityDate.isNull()) { event.setEvt_date(maturityDate);
	 * event.save(); } } }
	 */

	@Override
	public void setBo_comment(Narrative bo_comment)
	{
		this.bo_comment = bo_comment;
	}

	/**
	 * @param newCollecting_bank com.misys.portal.product.common.Bank
	 */
	public void setCollecting_bank(com.misys.portal.product.common.Bank newCollecting_bank)
	{
		this.collecting_bank = newCollecting_bank;
	}

	@Override
	public void setFree_format_text(Narrative free_format_text)
	{
		this.free_format_text = free_format_text;
	}

	/**
	 * @param newImportCollection com.misys.portal.product.ec.common.ImportCollection
	 */
	public void setImportCollection(ImportCollection newImportCollection)
	{
		this.importCollection = newImportCollection;
	}

	/**
	 * @param newListOfDocuments java.util.ArrayList
	 */
	public void setListOfDocuments(java.util.ArrayList newListOfDocuments)
	{
		this.listOfDocuments = newListOfDocuments;
	}

	/**
	 * @param a list Of ProductLicenses
	 */
	public void setListOfLicenses(List<ProductLicenseLink> listOfLicenses)
	{
		this.listOfLicenses = listOfLicenses;
	}

	/**
	 * @param ArrayList
	 */
	@Override
	public void setMain_bank(Bank bank)
	{
		this.presenting_bank = bank;
	}

	/**
	 * @return com.misys.portal.product.lc.common.LetterOfCredit
	 */
	public void setNarrative_additional_instructions(Narrative newNarrative_additional_instructions)
	{
		this.narrative_additional_instructions = newNarrative_additional_instructions;
	}

	/**
	 * @return com.misys.portal.product.lc.common.LetterOfCredit
	 */
	public void setNarrative_description_goods(Narrative newNarrative_description_goods)
	{
		this.narrative_description_goods = newNarrative_description_goods;
	}

	/**
	 * @param newPresenting_bank com.misys.portal.product.common.Bank
	 */
	public void setPresenting_bank(com.misys.portal.product.common.Bank newPresenting_bank)
	{
		this.presenting_bank = newPresenting_bank;
	}

	/**
	 * @author: C�dric
	 * @param newRemitting_bank com.misys.portal.product.common.Bank
	 */
	public void setRemitting_bank(com.misys.portal.product.common.Bank newRemitting_bank)
	{
		this.remitting_bank = newRemitting_bank;
	}

	@Override
	public void setReturn_comments(Narrative return_comments)
	{
		this.return_comments = return_comments;
	}

	@Override
	public void setTransactionProduct(TransactionProduct transactionProduct)
	{
		setImportCollection((ImportCollection) transactionProduct);
	}

	/**
	 * This method returns an XML expression of the complete IC file. Creation date: (16/12/2000
	 * 16:56:39)
	 *
	 * @return java.lang.String
	 */
	//	@Override
//	public String toXML(String language)
//	{
//		// header
//		StringBuilder xmlString = new StringBuilder();
//		xmlString.append(TechnicalResourceProvider.XML_HEADER);
//
//		// start record
//		xmlString.append("<ic_tnx_record>");
//
//		xmlString.append(this.importCollection.toXML(language));
//
//		// banks
//		xmlString.append("<remitting_bank>")
//				.append(this.remitting_bank.toXML(language))
//				.append("</remitting_bank>");
//
//		xmlString.append("<collecting_bank>")
//				.append(this.collecting_bank.toXML(language))
//				.append("</collecting_bank>");
//
//		xmlString.append("<presenting_bank>")
//				.append(this.presenting_bank.toXML(language))
//				.append("</presenting_bank>");
//
//		// narrative
//		xmlString.append("<narrative_description_goods>")
//				.append(this.narrative_description_goods.toXML(language))
//				.append("</narrative_description_goods>");
//		xmlString.append("<narrative_additional_instructions>")
//				.append(this.narrative_additional_instructions.toXML(language))
//				.append("</narrative_additional_instructions>");
//		xmlString.append("<bo_comment>").append(this.bo_comment.toXML(language)).append("</bo_comment>");
//		xmlString.append("<free_format_text>")
//				.append(this.free_format_text.toXML(language))
//				.append("</free_format_text>");
//
//		xmlString.append("<return_comments>")
//				.append(this.return_comments.toXML(language))
//				.append("</return_comments>");
//
//		// linked licenses
//		xmlString.append("<linked_licenses>");
//		for (Iterator ite = getListOfLicenses().iterator(); ite.hasNext();)
//		{
//			xmlString.append("<license>");
//			xmlString.append(((ProductLicenseLink) ite.next()).toXML(language));
//			xmlString.append("</license>");
//		}
//		xmlString.append("</linked_licenses>");
//
//		// documents record
//		xmlString.append("<documents>");
//		for (Iterator ite = this.listOfDocuments.iterator(); ite.hasNext();)
//		{
//			Document tempDocument = (Document) ite.next();
//			xmlString.append("<document>").append(tempDocument.toXML(language)).append("</document>");
//		}
//		xmlString.append("</documents>");
//
//		// super
//		xmlString.append(super.toXML(language));
//
//		// set end record
//		xmlString.append("</ic_tnx_record>");
//
//		return xmlString.toString();
//	}

	public String toXML(String language)
	{
		// header
		StringBuilder xmlString = new StringBuilder();
		xmlString.append(TechnicalResourceProvider.XML_HEADER);

		// start record
		xmlString.append("<ic_tnx_record>");

		xmlString.append(this.importCollection.toXML(language));

		if(DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS) {
			xmlString.append("<drawee_address_present>");
			xmlString.append(this.drawee_address.dataPresent());
			xmlString.append("</drawee_address_present>");
			xmlString.append("<drawee_address>")
			.append(this.drawee_address.toXML(language))
			.append("</drawee_address>");
			xmlString.append("<drawer_address_present>");
			xmlString.append(this.drawer_address.dataPresent());
			xmlString.append("</drawer_address_present>");
			xmlString.append("<drawer_address>")
			.append(this.drawer_address.toXML(language))
			.append("</drawer_address>");
			xmlString.append("<remitting_bank_address_present>");
			xmlString.append(this.remitting_bank.dataPresent());
			xmlString.append("</remitting_bank_address_present>");
			xmlString.append("<collecting_bank_address_present>");
			xmlString.append(this.collecting_bank.dataPresent());
			xmlString.append("</collecting_bank_address_present>");
		}
		// set the list of remitting banks.
		
		xmlString.append("<remitting_bank>")
				.append(this.remitting_bank.toXML(language))
				.append("</remitting_bank>");
					// other banks

		xmlString.append("<collecting_bank>")
				.append(this.collecting_bank.toXML(language))
				.append("</collecting_bank>");

		xmlString.append("<presenting_bank>")
				.append(this.presenting_bank.toXML(language))
				.append("</presenting_bank>");
				//		xmlString.append("<correspondent_bank>")
//				.append(this.correspondent_bank.toXML(language))
//				.append("</correspondent_bank>");

		// narrative
		xmlString.append("<narrative_description_goods>")
				.append(this.narrative_description_goods.toXML(language))
				.append("</narrative_description_goods>");
		xmlString.append("<narrative_additional_instructions>")
				.append(this.narrative_additional_instructions.toXML(language))
				.append("</narrative_additional_instructions>");
		xmlString.append("<bo_comment>").append(this.bo_comment.toXML(language)).append("</bo_comment>");
		xmlString.append("<free_format_text>")
				.append(this.free_format_text.toXML(language))
				.append("</free_format_text>");

		xmlString.append("<return_comments>")
				.append(this.return_comments.toXML(language))
				.append("</return_comments>");
				//		xmlString.append("<amd_details>")
//				.append(this.amd_details.toXML(language))
//				.append("</amd_details>");

		// linked licenses
		xmlString.append("<linked_licenses>");
		for (Iterator ite = getListOfLicenses().iterator(); ite.hasNext();)
		{
			xmlString.append("<license>");
			xmlString.append(((ProductLicenseLink) ite.next()).toXML(language));
			xmlString.append("</license>");
		}
		xmlString.append("</linked_licenses>");
		
		// payment tenor details
		xmlString.append("<payment_tenors>");
	    for (Iterator iPaymentTenor = this.listOfPaymentTenors.iterator(); iPaymentTenor.hasNext();) {
			 PaymentTenor tempPayment = (PaymentTenor) iPaymentTenor.next();
			    	    xmlString.append("<payment_tenor>");
						xmlString.append(tempPayment.toXML(language));
						xmlString.append("</payment_tenor>");
					}
		xmlString.append("</payment_tenors>");

		// documents record
		Iterator iDocument = this.listOfDocuments.iterator();
		xmlString.append("<documents>");
		while (iDocument.hasNext())
		{
				Document tempDocument = (Document) iDocument.next();
			tempDocument.document_id = new IdField(this.listOfDocuments.indexOf(tempDocument));
			xmlString.append("<document>").append(tempDocument.toXML(language)).append("</document>");
		}
		xmlString.append("</documents>");

		// super
		xmlString.append(super.toXML(language));

		// set end record
		xmlString.append("</ic_tnx_record>");

		return xmlString.toString();
	}

	/**
	 * Validate the import collection transaction product file
	 */
	@Override
	public void validate() throws GTPBusinessValidationException
	{
		// Do non customizable validations
		NCTransactionProductFileValidatorService nonCustServiceImpl = NCTransactionFileValidatorFactory
				.getNCProductValidatorInstance(BusinessCodes.N001_IC);
		nonCustServiceImpl.validate(this);

		// Do customizable validations
		ICValidatorService icValidatorService = (ICValidatorService) TurbineServices.getInstance()
				.getService(ICValidatorService.SERVICE_NAME);
		icValidatorService.validate(this);
	}

	/**
	 * Validate the import collection transaction product file with context
	 */
	@Override
	public void validateContext(Map<String, Object> context) throws GTPBusinessValidationException
	{
		// Do non customizable validations
		NCTransactionProductFileValidatorService nonCustServiceImpl = NCTransactionFileValidatorFactory
				.getNCProductValidatorInstance(BusinessCodes.N001_IC);
		nonCustServiceImpl.validateContext(this, context);

		// Do customizable validations
		ICValidatorService icValidatorService = (ICValidatorService) TurbineServices.getInstance()
				.getService(ICValidatorService.SERVICE_NAME);
		icValidatorService.validateContext(this, context);
	}

	//
	// Delete the documents attached
	//
	private void deleteDocuments() throws GTPException
	{

		Connection con = null;
		PreparedStatement pstmt = null;
		StringBuilder mdlStatement = null;

		try
		{
			con = PoolBrokerService.getConnection();

			mdlStatement = new StringBuilder();
			mdlStatement.append("delete from ")
					.append(TechnicalResourceProvider.TABLE_PRODUCT_DOCUMENT_TNX)
					.append(" where ")
					.append("REF_ID = ? ")
					.append(" and ")
					.append(" TNX_ID = ? ");
			pstmt = con.prepareStatement(mdlStatement.toString());
			pstmt.setString(1, getRef_id().getValue());
			pstmt.setString(2, getTnx_id().getValue());
			pstmt.executeUpdate();

		}
		catch (Exception e)
		{

			if (mdlStatement == null)
			{
				mdlStatement = new StringBuilder("No Statement");
			}

			throw new GTPException("deleteDocuments - " + mdlStatement.toString(), e);
		}
		finally
		{
			Utils.closeResources(con, pstmt);
		}

	}

	public StructuredAddress getDrawer_address() {
		return drawer_address;
	}

	public void setDrawer_address(StructuredAddress drawer_address) {
		this.drawer_address = drawer_address;
	}

	public StructuredAddress getDrawee_address() {
		return drawee_address;
	}

	public void setDrawee_address(StructuredAddress drawee_address) {
		this.drawee_address = drawee_address;
	}

	@Override
	public String getAuditText(RunData data)
	{
		StringBuilder text = new StringBuilder();
		text.append(super.getAuditText(data));
	
		text.append(this.drawee_address.getAuditText(data));
		text.append(this.drawer_address.getAuditText(data));
		
		IntStream.range(0, this.listOfPaymentTenors.size())
        .forEach(i -> {
            String auditText = this.listOfPaymentTenors.get(i).getAuditText(data);
            if (i == 0) {
                text.append(auditText);
            } else {
                text.append(AUDIT_LINE_ITEMS);
                text.append(auditText);
                text.append(AUDIT_LINE_ITEMS);
            }
        });
		
		return text.toString();
	}
}