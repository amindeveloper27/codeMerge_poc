package com.misys.portal.cib.product.ic.common;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import com.misys.portal.cib.common.resources.CIBTechnicalResourceProvider;
import com.misys.portal.common.bulk.BulkObject;
import com.misys.portal.common.bulk.GTPDocumentParser;
import com.misys.portal.common.bulk.field.IdField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.Document;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.common.TemplateBank;
import com.misys.portal.product.common.TemplateDocument;
import com.misys.portal.product.common.TemplateNarrative;
import com.misys.portal.product.ic.common.ImportCollection;
import com.misys.portal.product.ic.common.ImportCollectionFile;
import com.misys.portal.product.util.FileVisitor;
import com.misys.portal.product.util.TemplateFile;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;

/**
 * Template Export Collection Creation date: (16/12/2000 16:08:21)
 *
 * @author: Matthieu
 */
public class TemplateImportCollectionFile extends TemplateFile
{

	// main values
	private TemplateImportCollection importCollection = new TemplateImportCollection();

	// remitting bank
	private TemplateBank remitting_bank = new TemplateBank();

	// other banks
	private TemplateBank collecting_bank = new TemplateBank();

	private TemplateBank presenting_bank = new TemplateBank();

	private TemplateBank correspondent_bank = new TemplateBank();

	// narratives
	private TemplateNarrative narrative_description_goods = new TemplateNarrative();

	private TemplateNarrative narrative_additional_instructions = new TemplateNarrative();

	// documents
	private ArrayList listOfDocuments = new ArrayList();

	/**
	 * IC File constructor comment.
	 */
	public TemplateImportCollectionFile()
	{
		super();

		getProduct_code().setValue(BusinessCodes.N001_IC);
	}

	/**
	 * This method is in charge of instantiating all Export Collection related bulk objects from the
	 * incoming document. Creation date: (12/12/2000 19:46:49)
	 */
	public TemplateImportCollectionFile(String xmlString, String companyType, String language)
			throws GTPException
	{
		this();

		Map bulkObjects;
		try
		{
			bulkObjects = GTPDocumentParser.getBulkObjects(
					xmlString,
						PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_IC_TEMPLATE_SAVE_URL),
						language);
		}
		catch (Exception ioe)
		{
			throw new GTPException(ioe);
		}

		List importCollectionSet;
		List bankSet;
		List narrativeSet;
		List documentSet;

		// main object
		if ((importCollectionSet = (List) bulkObjects.get(CIBTechnicalResourceProvider.CLASS_TEMPLATE_IC)) != null)
		{
			this.importCollection = (TemplateImportCollection) importCollectionSet.iterator().next();
		}

		// Product code (new from scratch)
		getProduct_code().setValue(BusinessCodes.N001_IC);

		// banks
		bankSet = (List) bulkObjects.get(TechnicalResourceProvider.CLASS_TEMPLATE_BANK);
		Iterator iteratorBank = bankSet.iterator();

		for (int i = 0; i < bankSet.size(); i++)
		{
			TemplateBank tmpBank = new TemplateBank();
			tmpBank = (TemplateBank) iteratorBank.next();
			tmpBank.setProduct_code(this.importCollection.getProduct_code());
			tmpBank.setSub_product_code(this.importCollection.getSub_product_code());
			if (tmpBank.getRole_code().getValue().equals(BusinessCodes.N008_REMITTING_BANK))
			{
				this.remitting_bank = tmpBank;
				this.remitting_bank.setBrch_code(this.importCollection.getBrch_code());
				this.remitting_bank.setTemplate_id(this.importCollection.getTemplate_id());
			}
			else if (tmpBank.getRole_code().getValue().equals(BusinessCodes.N008_COLLECTING_BANK))
			{
				this.collecting_bank = tmpBank;
				this.collecting_bank.setBrch_code(this.importCollection.getBrch_code());
				this.collecting_bank.setTemplate_id(this.importCollection.getTemplate_id());
			}
			else if (tmpBank.getRole_code().getValue().equals((BusinessCodes.N008_PRESENTING_BANK)))
			{
				this.presenting_bank = tmpBank;
				this.presenting_bank.setBrch_code(this.importCollection.getBrch_code());
				this.presenting_bank.setTemplate_id(this.importCollection.getTemplate_id());
			}
			else if (tmpBank.getRole_code().getValue().equals((BusinessCodes.N008_CORRESPONDENT_BANK)))
			{
				this.correspondent_bank = tmpBank;
				this.correspondent_bank.setBrch_code(this.importCollection.getBrch_code());
				this.correspondent_bank.setTemplate_id(this.importCollection.getTemplate_id());
			}

		}

		// narrative
		narrativeSet = (List) bulkObjects.get(TechnicalResourceProvider.CLASS_TEMPLATE_NARRATIVE);
		Iterator iteratorNarrative = narrativeSet.iterator();

		for (int j = 0; j < narrativeSet.size(); j++)
		{
			TemplateNarrative tmpNarrative = new TemplateNarrative();
			tmpNarrative = (TemplateNarrative) iteratorNarrative.next();
			tmpNarrative.setProduct_code(this.importCollection
					.getProduct_code());
			tmpNarrative.setSub_product_code(this.importCollection
					.getSub_product_code());
			if (tmpNarrative.getType_code().getValue().equals(
					BusinessCodes.N009_NARRATIVE_ADDITIONAL_INSTRUCTIONS))
			{
				this.narrative_additional_instructions = tmpNarrative;
			}
			else if (tmpNarrative.getType_code()
					.getValue()
					.equals(BusinessCodes.N009_NARRATIVE_DESCRIPTION_GOODS))
			{
				this.narrative_description_goods = tmpNarrative;
			}
		}

		this.narrative_description_goods.setBrch_code(this.importCollection.getBrch_code());
		this.narrative_description_goods.setTemplate_id(this.importCollection.getTemplate_id());
		this.narrative_additional_instructions.setBrch_code(this.importCollection.getBrch_code());
		this.narrative_additional_instructions.setTemplate_id(this.importCollection.getTemplate_id());

		// documents
		documentSet = (List) bulkObjects.get(TechnicalResourceProvider.CLASS_TEMPLATE_DOCUMENT);
		if (documentSet != null)
		{
			Iterator iteratorDocument = documentSet.iterator();

			for (int j = 0; j < documentSet.size(); j++)
			{
				this.listOfDocuments.add(iteratorDocument.next());
			}
		}
	}

	@Override
	public void accept(FileVisitor visitor)
	{
		// TODO Auto-generated method stub

	}

	/**
	 * Delete a template IC File Creation date: (17/01/2001 13:15:57)
	 */
	public void delete() throws GTPException
	{
		// delete each element of template's file

		// main object
		getImportCollection().deletePrevious();

		// banks
		getRemitting_bank().deletePrevious();
		getCollecting_bank().deletePrevious();
		getPresenting_bank().deletePrevious();

		// narrative
		getNarrative_description_goods().deletePrevious();
		getNarrative_additional_instructions().deletePrevious();

		// documents
		for (Iterator ite = this.listOfDocuments.iterator(); ite.hasNext();)
		{
			((TemplateDocument) ite.next()).deletePrevious();
		}

		// super
		super.delete();
	}

	//
	// Delete the documents attached
	//
	private void deleteDocuments() throws GTPException
	{
		Connection con = null;
		Statement stmt = null;
		StringBuffer mdlStatement = null;

		try
		{
			con = PoolBrokerService.getConnection();

			mdlStatement = new StringBuffer();
			mdlStatement.append("delete from ")
					.append(TechnicalResourceProvider.TABLE_TEMPLATE_DOCUMENT)
					.append(" where ")
					.append("TEMPLATE_ID = '")
					.append(getTemplate_id().getValue())
					.append("'");

			stmt = con.createStatement();
			stmt.executeUpdate(mdlStatement.toString());

		}
		catch (Exception e)
		{

			if (mdlStatement == null)
			{
				mdlStatement = new StringBuffer("No Statement");
			}

			throw new GTPException("deleteDocuments - " + mdlStatement.toString(), e);
		}
		finally
		{
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}

	}

	@Override
	public void fillFromTnx(TransactionProductFile tnxFile)
	{
		// TODO Implement this method if the transaction needs to be added to a bulk
	}

	/**
	 * @return com.misys.portal.product.common.TemplateBank
	 */
	public com.misys.portal.product.common.TemplateBank getCollecting_bank()
	{
		return this.collecting_bank;
	}

	/**
	 * @return com.misys.portal.product.common.TemplateBank
	 */
	public com.misys.portal.product.common.TemplateBank getCorrespondent_bank()
	{
		return this.correspondent_bank;
	}

	/**
	 * @return com.misys.portal.cib.product.ic.common.TemplateImportCollection
	 */
	public TemplateImportCollection getImportCollection()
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

	public TemplateBank getMain_bank()
	{
		return getRemitting_bank();
	}

	/**
	 * @return java.lang.String
	 */
	public java.lang.String getMain_bank_role_code()
	{
		return BusinessCodes.N008_REMITTING_BANK;
	}

	/**
	 * @return com.misys.portal.product.common.TemplateNarrative
	 */
	public com.misys.portal.product.common.TemplateNarrative getNarrative_additional_instructions()
	{
		return this.narrative_additional_instructions;
	}

	public com.misys.portal.product.common.TemplateNarrative getNarrative_description_goods()
	{
		return this.narrative_description_goods;
	}

	/**
	 * @return com.misys.portal.product.common.TemplateBank
	 */
	public com.misys.portal.product.common.TemplateBank getPresenting_bank()
	{
		return this.presenting_bank;
	}

	/**
	 * @return com.misys.portal.product.common.TemplateBank
	 */
	public com.misys.portal.product.common.TemplateBank getRemitting_bank()
	{
		return this.remitting_bank;
	}

	/**
	 * @return com.misys.portal.common.bulk.Product
	 */
	public com.misys.portal.product.util.Template getTemplate()
	{
		return getImportCollection();
	}

	/**
	 * Initialize the list of documents attached to the current Template IC File. Creation date:
	 * (16/12/2000 16:44:58)
	 */
	public void initializeListOfDocuments(String templateId, int companyId) throws GTPException
	{
		Connection con = null;
		Statement stmt = null;
		ResultSet rset = null;

		StringBuffer query = new StringBuffer();

		try
		{
			// get a connection to the db
			con = PoolBrokerService.getConnection();

			// Create query string
			// select
			query.append("select document_id ")
			// from
					.append(" from ")
					.append(TechnicalResourceProvider.TABLE_TEMPLATE_DOCUMENT)
					.append(" where template_id= '")
					.append(ConvertTools.prepareStringForQuery(templateId))
					.append("'");

			// execute the query
			stmt = con.createStatement();
			rset = stmt.executeQuery(query.toString());

			while (rset.next())
			{
				int documentId = rset.getInt(1);
				TemplateDocument tempDocument = new TemplateDocument();
				tempDocument.retrieveDocumentFromTemplate(templateId, companyId, documentId);
				this.listOfDocuments.add(tempDocument);
			}

			rset.close();


		}
		catch (Exception e)
		{

				if (query.length() == 0)
				{
					query = new StringBuffer("No Statement");
				}

			throw new GTPException(null, "InitializeListOfDocuments -" + query.toString(), e);
		}
		finally
		{
			if (stmt != null)
			{
				try
				{
					stmt.close();
				}
				catch (Exception exc)
				{
					GTPException.log("Error in closing resource", exc);
				}
			}
			try
			{
				PoolBrokerService.releaseConnection(con);
			}
			catch (Exception exc)
			{
				GTPException.log("Error in closing resource", exc);
			}
		}

	}

	/**
	 * Retrieve a Template IC File from DB. Creation date: (16/12/2000 16:25:44)
	 */
	public void retrieveFileFromTemplate(String templateId, int companyId, String productCode,
			String subProductCode) throws GTPException
	{
		// set main values
		this.importCollection = new TemplateImportCollection();
		this.importCollection.retrieveFromTemplate(templateId, companyId, productCode, subProductCode);

		// remitting bank
		this.remitting_bank.retrieveBankFromTemplate(
				templateId,
					companyId,
					BusinessCodes.N008_REMITTING_BANK,
					productCode,
					subProductCode);

		// set other banks
		this.collecting_bank.retrieveBankFromTemplate(
				templateId,
					companyId,
					BusinessCodes.N008_COLLECTING_BANK,
					productCode,
					subProductCode);

		this.presenting_bank.retrieveBankFromTemplate(
				templateId,
					companyId,
					BusinessCodes.N008_PRESENTING_BANK,
					productCode,
					subProductCode);

		this.correspondent_bank.retrieveBankFromTemplate(
				templateId,
					companyId,
					BusinessCodes.N008_CORRESPONDENT_BANK,
					productCode,
					subProductCode);

		// set narrative
		this.narrative_description_goods.retrieveNarrativeFromTemplate(
				templateId,
					companyId,
					BusinessCodes.N009_NARRATIVE_DESCRIPTION_GOODS,
					productCode,
					subProductCode);
		this.narrative_additional_instructions.retrieveNarrativeFromTemplate(
				templateId,
					companyId,
					BusinessCodes.N009_NARRATIVE_ADDITIONAL_INSTRUCTIONS,
					productCode,
					subProductCode);

		// set documents
		initializeListOfDocuments(this.importCollection.getTemplate_id().getValue(), companyId);

		// super
		super.retrieveFileFromTemplate(templateId, companyId, productCode, subProductCode);
	}

	/**
	 * Save Template Export Collection File: template export collection, banks (3), narratives (1),
	 * documents. Check template id. Creation date: (05/01/2001 00:29:05)
	 */
	public void save() throws GTPException
	{
		StringField templateId = this.importCollection.getTemplate_id();
		IdField company_id = this.importCollection.getCompany_id();

		// transfer template_id, company_id
		this.remitting_bank.setTemplate_id(templateId);
		this.remitting_bank.setCompany_id(company_id);

		this.collecting_bank.setTemplate_id(templateId);
		this.collecting_bank.setCompany_id(company_id);

		this.presenting_bank.setTemplate_id(templateId);
		this.presenting_bank.saveIntoDB();

		this.correspondent_bank.setTemplate_id(templateId);
		this.correspondent_bank.saveIntoDB();

		this.narrative_description_goods.setTemplate_id(templateId);
		this.narrative_description_goods.setCompany_id(company_id);

		this.narrative_additional_instructions.setTemplate_id(templateId);
		this.narrative_additional_instructions.setCompany_id(company_id);

		// Save
		this.importCollection.saveIntoDB();

		this.collecting_bank.saveIntoDB();
		this.presenting_bank.saveIntoDB();
		this.correspondent_bank.saveIntoDB();
		this.remitting_bank.saveIntoDB();

		this.narrative_description_goods.saveIntoDB();
		this.narrative_additional_instructions.saveIntoDB();

		// save documents
		deleteDocuments();
		TemplateDocument tmpDocument;
		for (Iterator ite = this.listOfDocuments.iterator(); ite.hasNext();)
		{
			tmpDocument = (TemplateDocument) ite.next();
			tmpDocument.setTemplate_id(templateId);
			tmpDocument.saveIntoDB();
		}

		// super
		super.save();
	}

	/**
	 * @param newCollecting_bank com.misys.portal.product.common.TemplateBank
	 */
	public void setCollecting_bank(com.misys.portal.product.common.TemplateBank newCollecting_bank)
	{
		this.collecting_bank = newCollecting_bank;
	}

	/**
	 * @param newCollecting_bank com.misys.portal.product.common.TemplateBank
	 */
	public void setCorrespondent_bank(com.misys.portal.product.common.TemplateBank newCorrespondent_bank)
	{
		this.correspondent_bank = newCorrespondent_bank;
	}

	/**
	 * @param newExportCollection com.misys.portal.cib.product.ic.common.TemplateImportCollection
	 */
	public void setExportCollection(TemplateImportCollection newExportCollection)
	{
		this.importCollection = newExportCollection;
	}

	/**
	 * @param newListOfDocuments java.util.ArrayList
	 */
	public void setListOfDocuments(java.util.ArrayList newListOfDocuments)
	{
		this.listOfDocuments = newListOfDocuments;
	}

	public void setMain_bank(TemplateBank mainBank)
	{
		setRemitting_bank(mainBank);
	}

	/**
	 * @param newNarrative_additional_instructions com.misys.portal.product.common.TemplateNarrative
	 */
	public void setNarrative_additional_instructions(
			com.misys.portal.product.common.TemplateNarrative newNarrative_additional_instructions)
	{
		this.narrative_additional_instructions = newNarrative_additional_instructions;
	}

	public void setNarrative_description_goods(
			com.misys.portal.product.common.TemplateNarrative newNarrative_description_goods)
	{
		this.narrative_description_goods = newNarrative_description_goods;
	}

	/**
	 * @param newPresenting_bank com.misys.portal.product.common.TemplateBank
	 */
	public void setPresenting_bank(com.misys.portal.product.common.TemplateBank newPresenting_bank)
	{
		this.presenting_bank = newPresenting_bank;
	}

	/**
	 * @param newRemitting_bank com.misys.portal.product.common.TemplateBank
	 */
	public void setRemitting_bank(com.misys.portal.product.common.TemplateBank newRemitting_bank)
	{
		this.remitting_bank = newRemitting_bank;
	}

	/**
	 * @param product com.misys.portal.product.util.Template
	 */
	public void setTemplate(com.misys.portal.product.util.Template product)
	{
		setExportCollection((TemplateImportCollection) product);
	}

	/**
	 * @return java.lang.String
	 */
	public String toXML(String language)
	{

		// header
		StringBuffer xmlString = new StringBuffer();
		xmlString.append(TechnicalResourceProvider.XML_HEADER);
		xmlString.append("<ic_tnx_record>");

		// begin record
		xmlString.append(this.importCollection.toXML(language));

		// remitting bank
		xmlString.append("<remitting_bank>").append(this.remitting_bank.toXML(language)).append(
				"</remitting_bank>");

		// other banks
		xmlString.append("<collecting_bank>").append(this.collecting_bank.toXML(language)).append(
				"</collecting_bank>");

		xmlString.append("<presenting_bank>").append(this.presenting_bank.toXML(language)).append(
				"</presenting_bank>");

		xmlString.append("<correspondent_bank>").append(this.correspondent_bank.toXML(language)).append(
				"</correspondent_bank>");

		// narrative
		xmlString.append("<narrative_description_goods>")
				.append(this.narrative_description_goods.toXML(language))
				.append("</narrative_description_goods>");
		xmlString.append("<narrative_additional_instructions>").append(
				this.narrative_additional_instructions.toXML(language)).append(
				"</narrative_additional_instructions>");

		// documents
		xmlString.append("<documents>");
		for (int i = 0; i < this.listOfDocuments.size(); i++)
		{
			TemplateDocument tmpDocument = (TemplateDocument) this.listOfDocuments.get(i);
			if (tmpDocument.isValid())
			{
				xmlString.append("<document>").append(tmpDocument.toXML(language)).append("</document>");
			}

		}
		xmlString.append("</documents>");

		// super
		xmlString.append(super.toXML(language));

		// set end record
		xmlString.append("</ic_tnx_record>");

		return xmlString.toString();

	}
	
	/**
	 * MEthod to retrieve Import collection template
	 */
	public ImportCollectionFile getTemplateImportCollectionFile(TemplateImportCollectionFile templateFile) throws GTPException
	{
		ImportCollectionFile importCollectionFile = new ImportCollectionFile();
		importCollectionFile.setListOfTodoLists(templateFile.getListOfTodoLists());

		getProduct_code().setValue(BusinessCodes.N001_IC);
		
		// set fields with template
		if (templateFile != null)
		{	
			importCollectionFile.getImportCollection().completeWith(templateFile.getImportCollection());
		}
		// main object
		importCollectionFile.setRemitting_bank(new Bank(templateFile.getRemitting_bank()));
		
		importCollectionFile.setCollecting_bank(new Bank(templateFile.getCollecting_bank()));
		importCollectionFile.setPresenting_bank(new Bank(templateFile.getPresenting_bank()));
		
		// narrative
		importCollectionFile.setNarrative_description_goods(new Narrative(templateFile.getNarrative_description_goods()));
		importCollectionFile.setNarrative_additional_instructions(new Narrative(
				templateFile.getNarrative_additional_instructions()));
		importCollectionFile.setBo_comment(new Narrative());
		importCollectionFile.setFree_format_text(new Narrative());

		// documents
		for (Iterator ite = templateFile.getListOfDocuments().iterator(); ite.hasNext();)
		{
			importCollectionFile.getListOfDocuments().add(new Document((TemplateDocument) ite.next()));
		}
		
		return importCollectionFile;
	}
}