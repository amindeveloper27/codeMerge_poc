package com.misys.portal.cib.product.ic.portlets;

import java.util.HashMap;
import java.util.Iterator;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.TurbineSecurityException;

import com.misys.portal.cib.product.ic.common.TemplateImportCollectionFile;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ReauthTool;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tools.StaticDataUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.GTPMessage;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.CrossReference;
import com.misys.portal.product.ic.common.ImportCollectionFile;
import com.misys.portal.product.ic.common.MasterImportCollectionFile;
import com.misys.portal.product.services.ProductInitializerService;
import com.misys.portal.product.util.ProductTool;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.product.util.generator.TransactionIdGenerator;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.security.crypto.CryptoUtility;
import com.misys.portal.services.security.authentication.GTPAuthentication;
import com.misys.portal.services.security.authentication.GTPAuthenticationService;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
/**
 * This portlet is in charge of representing an Import Collection.
 * This portlet allows as well the processing of operations on a Import Collection
 * such as a saving, a validation or a submission.
 *
 */
public class ImportCollectionPortlet extends com.misys.portal.product.ic.portlets.ImportCollectionPortlet{

	/**
	* The Method creates a new IC form scratch.
	* @return org.apache.ecs.ElementContainer
	* @param data org.apache.turbine.util.RunData
	*/
	
	public ElementContainer initiateICFromScratch(RunData data)
	{
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);

		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String referenceId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);

		try
		{
			// Master object
			ImportCollectionFile scratchFile = new ImportCollectionFile();
			// Set default values such as reference id, tnx_id, place of exp, ...
			scratchFile.defaultValues(data, BusinessCodes.N001_IC);

			ProductInitializerService initService = (ProductInitializerService) TurbineServices.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);
			initService.initialize(data, user, scratchFile);

			// Set list of issuing banks
			scratchFile.initializeListOfMainBanks(data);

			IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			field.setValue(new Integer((user.getEntities(BusinessCodes.N001_IC).size())));
			field.setName(XML_ENTITIES_NODE);

			// put entity parameters
			scratchFile.getPresentationFields().addField(XML_ENTITIES_NODE,field);

			// Choose right stylesheet
			String stylesheet = null;
			if (BindingCodesResourceProvider.OPTION_SCRATCH.equals(option))
			{
				scratchFile.getImportCollection().getIc_type_code().setValue(BusinessCodes.N021_DIRECT_COLLECTION);
				scratchFile.getImportCollection().getTnx_type_code().setValue(BusinessCodes.N002_NEW);
				//scratchFile.getImportCollection().getSub_tnx_type_code().setValue(BusinessCodes.N003_NEW_FREE_FORMAT);//"N003_FACILITY");
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL;
				//stylesheet = "STYLESHEET_IC_CREATE_CUST_URL";
			}
			
			
			HashMap dic = new HashMap();
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);

			// Return result
			return ProductTool.parseToECS(scratchFile, data, stylesheet, dic);
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(((GTPUser)data.getUser()).getLanguage(), RETRIEVE_ERROR_MSG);
		}
	}
	
	public ElementContainer initiateICFromTemplate(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String templateId = data.getParameters().getString(TechnicalResourceProvider.TEMPLATE_ID);
		String productCode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE);
		String subProductCode = data.getParameters().getString(
				TechnicalResourceProvider.SUB_PRODUCT_CODE);

		// master object
		TemplateImportCollectionFile templateFile = new TemplateImportCollectionFile();

		try
		{
			templateFile.retrieveFileFromTemplate(
					templateId,
						((GTPUser) data.getUser()).getCompanyId(),
						productCode,
						subProductCode);

			// destination file
			com.misys.portal.product.ic.common.ImportCollectionFile newFile = templateFile.getTemplateImportCollectionFile(templateFile);
			
			newFile.defaultValues(data, BusinessCodes.N001_IC);

			ProductInitializerService initService = (ProductInitializerService) TurbineServices.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);
			initService.initialize(data, user,newFile);

			newFile.initializeListOfMainBanks(data);
			
			StaticDataUtils.buildIncoTermYearAndValues(newFile, data);

			//newFile.setMain_bank(new Bank(templateFile.getMain_bank()));

			// put entity parameters
			IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			field.setValue(new Integer(
					(((GTPUser) data.getUser()).getEntities(BusinessCodes.N001_EC).size())));
			field.setName(XML_ENTITIES_NODE);
			newFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);

			HashMap dic = new HashMap();
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);

			return ProductTool.parseToECS(
					newFile,
						data,
						URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL,
						dic);
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(((GTPUser) data.getUser()).getLanguage(), "ERROR_MSG_GLOGAL_FORM");
		}
	}

	/**
	* The Method opens a draft IC form 
	* @return org.apache.ecs.ElementContainer
	* @param data org.apache.turbine.util.RunData
	*/
	public ElementContainer openPendingIC(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();

		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String referenceId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID);
		//SPECIFIC CIB
		String tnxType 		= data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);

		ImportCollectionFile pendingFile = new ImportCollectionFile();
		final HashMap dic = new HashMap();

		try
		{
			// retrieve pendinf file
			pendingFile.retrieveFileFromTnx(referenceId, tnxId);
			//SPECIFIC CIB : START
			String stylesheet = null;
			if (BindingCodesResourceProvider.MODE_DRAFT.equals(mode))
			{	
				dic.put("displaymode", "edit");
				dic.put("collaborationmode", "none");
				dic.put("mode", BindingCodesResourceProvider.MODE_DRAFT);

				if (BusinessCodes.N002_NEW.equals(tnxType))
				{
					pendingFile.initializeListOfMainBanks(data);

					// put entity parameters
					IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
					field.setValue(new Integer(
							(((GTPUser) data.getUser()).getEntities(BusinessCodes.N001_IC).size())));

					ProductInitializerService initService = (ProductInitializerService) TurbineServices.getInstance()
							.getService(ProductInitializerService.SERVICE_NAME);
					initService.initialize(data, user,pendingFile);

					field.setName(XML_ENTITIES_NODE);

					pendingFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);

					stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL ; //"STYLESHEET_IC_CREATE_URL"
				}
				else
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_MESSAGE_URL ; // "STYLESHEET_IC_MESSAGE_URL";
				}
			}
			else
			{
				// Set the displaymode to view, to switch the XSLT to view mode
				dic.put("displaymode", "view");
				dic.put("collaborationmode", "counterparty");
				dic.put("mode", BindingCodesResourceProvider.MODE_UNSIGNED);
				if (BusinessCodes.N002_NEW.equals(tnxType))
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL ; //"STYLESHEET_IC_CREATE_REP_URL";
				}
				else
				{
					stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_MESSAGE_URL ;//"STYLESHEET_IC_MESSAGE_REP_URL";
				}
			}
	StaticDataUtils.buildIncoTermYearAndValues(pendingFile, data);
			CryptoUtility.populateTransactionCryptoParams(data, dic);

			pendingFile.buildEncryptedApplicantReferenceIntoRequest();
			//SPECIFIC CIB : END
		
			return ProductTool.parseToECS(pendingFile, data, stylesheet,dic);
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(language, RETRIEVE_ERROR_MSG);
		}
	}

	
	public ConcreteElement saveTemplateIC(RunData data)  throws TurbineSecurityException, GTPException
	{

		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String tnxTypeCode = data.getParameters().getString(
				TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);

		String refId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID);
		// Get the document data
		String xmlString;
		// Decrypt the data if cryptography enabled
		try
		{
			xmlString = Crypto.decrypt(data);
		}
		catch (DataBackendException de)
		{
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
				throw de;
			}
			return new GTPException(de).toECS(language, RETRIEVE_ERROR_MSG);
		}
		catch (TurbineSecurityException te)
		{
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
				throw te;
			}
			return new GTPException(te).toECS(language, RETRIEVE_ERROR_MSG);
		}

		data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);

		// Arguments for user message.
		TemplateImportCollectionFile theFile = null;

		// Get bulk object
		try
		{
			theFile = new TemplateImportCollectionFile(xmlString, user.getCompanyType(),
					user.getLanguage());

			// Retrieve the template details in case of updating the description in order to keep the
			// existing details
			String templateDesc = theFile.getTemplate_description().getStringValue();
			if (StringUtils.isEmpty(refId) && StringUtils.isEmpty(tnxId))
			{
				theFile.retrieveFileFromTemplate(
						theFile.getImportCollection().getTemplate_id().getStringValue(),
							((GTPUser) data.getUser()).getCompanyId(),
							BusinessCodes.N001_IC,
							TechnicalResourceProvider.WILDCARD);

				theFile.getTemplate_description().setValue(templateDesc);
			}
			else if (!RestAPIConstants.OPEN_API_CHANNEL.equals(channel))
			{
				TemplateImportCollectionFile tpf = new TemplateImportCollectionFile();
				tpf.retrieveFileFromTemplate(
						theFile.getImportCollection().getTemplate_id().getStringValue(),
							((GTPUser) data.getUser()).getCompanyId(),
							BusinessCodes.N001_IC,
							TechnicalResourceProvider.WILDCARD);
				if ((tpf.getTemplate_description() != null)
						&& StringUtils.isNotEmpty(tpf.getTemplate_description().getStringValue()))
				{
					theFile.getTemplate_description().setValue(
							tpf.getTemplate_description().getStringValue());
				}
			}
			// FIXME call GTPSecurityCheck.checkTemplateContext
			// Security checks based on token
			// SecurityUtils.checkSecurityToken(theFile, data);

			//
			// Eventually get back the documents from the existing DB record
			// We do so by testing a flag telling if we are only updating the
			// template
			// (as opposed to the initial template creation from the EC form)
			StringField fromTemplateField = (StringField) theFile.getImportCollection()
					.getObjectData()
					.getField("update_template");

			if ((fromTemplateField != null)
					&& (BusinessCodes.N034_YES.equals(fromTemplateField.getValue())))
			{
				theFile.initializeListOfDocuments(
						theFile.getTemplate_id().getValue(),
							theFile.getCompany_id().getValue().intValue());
			}

			// Check if the user should re-authenticate
			if (GTPSecurityCheck.isReauthenticationEnabled(true))
			{
				String reAuthType = GTPSecurityCheck.getReAuthType(
						user,
							GTPAuthenticationService.ACTION_TEMPLATE,
							ReauthTool.getReAuthConfigParams(theFile, tnxTypeCode));

				if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType))
				{

					GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(
							data,
								user,
								GTPSecurity.getReAuthCredentials(data, theFile),
								reAuthType);

					if (!authentication.isAuthenticated())
					{
						// destination file
						//ImportCollectionFile newFile = new ImportCollectionFile(theFile);
						ImportCollectionFile newFile = new ImportCollectionFile();
						
						newFile.initializeListOfMainBanks(data);
						newFile.defaultValues(data, BusinessCodes.N001_IC);

						// Makes the default init
						ProductInitializerService initService = (ProductInitializerService) TurbineServices.getInstance()
								.getService(ProductInitializerService.SERVICE_NAME);
						String stylesheet = initService.getStyleSheet(data, user, newFile);

						// put entity parameters
						IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
						field.setValue(new Integer((user.getEntities(BusinessCodes.N001_IC).size())));
						field.setName(XML_ENTITIES_NODE);
						newFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
						if(RestAPIConstants.OPEN_API_CHANNEL.equals(data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT))&& !BusinessCodes.N019_JURISDICTION_FAILURE.equals(data.getTemplateInfo().getTemp(RestAPIConstants.MESSAGE)))
						{
							data.getTemplateInfo().setTemp(RestAPIConstants.MESSAGE, BusinessCodes.N019_REAUTHENTICATION_FAILURE);
							return null;
						}
						return getFailedReauthenticationContent(
								data,
									newFile,
									stylesheet,
									authentication.getMessage().toString());
					}

				}
			}
			// Most of the trade products doesn't have sub products, so setting the value to wild
			// card.This is due to the changes done to the template bulk object to allow same template
			// name
			// for different sub products in cash
			theFile.getSub_product_code().setValue(TechnicalResourceProvider.WILDCARD);

			// Save into database
			theFile.saveFile(BusinessCodes.N001_IC, user.getCompanyType(), user.getCompanyId());
			return new GTPMessage(data, theFile, BusinessCodes.N019_ACKNOWLEGMENT);
		}
		catch (GTPBusinessValidationException e)
		{
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
				throw e;
			}
			return new GTPMessage(language, e.getMessageKey(), e.getMessageArgs());
		}
		catch (GTPException gtpException)
		{
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)){
				throw gtpException;
			}
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		}

	

	}
	
	/**
	 * The Method creates a new IC form (initiation/message) based on a existing IC.
	 * 
	 * @return org.apache.ecs.ElementContainer
	 * @param data org.apache.turbine.util.RunData
	 */
	public ElementContainer openExistingIC(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();

		String referenceId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		String tnxType = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);

		try
		{
			// master object file
			MasterImportCollectionFile masterFile = new MasterImportCollectionFile();

			// retrieve values from existing IC file
			masterFile.retrieveFileFromExisting(referenceId);

			// new Export Collection File
			ImportCollectionFile newFile = new ImportCollectionFile(masterFile);

			// set new default values (tnx_id)
			newFile.getTnx_id().setValue(TransactionIdGenerator.generate());

			if (BindingCodesResourceProvider.OPTION_ACTION_REQUIRED.equals(option))
			{
				// Parent tnx id and not current tnxId!
				String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID);
				TransactionProductFile father = ProductFactory.newTransactionProductFile(newFile.getProduct_code()
						.getValue());
				father.retrieveFileFromTnx(referenceId, tnxId);

				for (Iterator ite = father.getCrossReferences().iterator(); ite.hasNext();)
				{
					CrossReference crossReference = (CrossReference) ite.next();
					if (BusinessCodes.N043_ACTION_REQUIRED.equals(crossReference.getType_code()
							.getValue()) && crossReference.getChild_tnx_id().isNull())
					{
						crossReference.setChild_tnx_id(newFile.getTnx_id());
						newFile.getCrossReferences().add(crossReference);
						break;
					}
				}
			}
			// reset some values
			newFile.getImportCollection().getFee_act_no().setValue(null);
			newFile.getImportCollection().getPrincipal_act_no().setValue(null);
			StaticDataUtils.buildIncoTermYearAndValues(newFile, data);
			// set specific values
			if (BusinessCodes.N002_NEW.equals(tnxType))
			{
				// tnxId is generate again
				newFile.defaultValues(data, BusinessCodes.N001_IC);

				ProductInitializerService initService = (ProductInitializerService) TurbineServices.getInstance()
						.getService(ProductInitializerService.SERVICE_NAME);
				initService.initialize(data, user, newFile);
				
				newFile.initializeListOfMainBanks(data);
				newFile.setMain_bank(new Bank(masterFile.getMain_bank()));

				// Empty previous bank references
				newFile.getCollecting_bank().getReference().setValue(null);
				newFile.getCollecting_bank().getIso_code().setValue(null);

//				newFile.getCorrespondent_bank().getReference().setValue(null);
//				newFile.getCorrespondent_bank().getIso_code().setValue(null);

				newFile.getRemitting_bank().getReference().setValue(null);
				newFile.getRemitting_bank().getIso_code().setValue(null);

				newFile.getPresenting_bank().getReference().setValue(null);
				newFile.getPresenting_bank().getIso_code().setValue(null);

				// Removing the linked licenses
				newFile.getListOfLicenses().clear();

				// Removing the attached documents
				newFile.getListOfDocuments().clear();

				IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
				field.setValue(new Integer(
						(((GTPUser) data.getUser()).getEntities(BusinessCodes.N001_IC).size())));
				field.setName(XML_ENTITIES_NODE);
				newFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);

			}
			// else nothing at present for IC amendement
			// nothing for free message

			// choose right stylesheet
			String stylesheet = null;
			if (BusinessCodes.N002_NEW.equals(tnxType))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL;
			}
			else if (BusinessCodes.N002_AMEND.equals(tnxType))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL; //STYLESHEET_EC_AMEND_URL;
			}
			else if (BusinessCodes.N002_INQUIRE.equals(tnxType))
			{
				stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_MESSAGE_URL;
			}
			// else throw new GTPException();

			HashMap dic = new HashMap();
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);

			data.getParameters().add(TechnicalResourceProvider.REFERENCE_ID, newFile.getImportCollection().getRef_id().getStringValue());
			// parse file
			return ProductTool.parseToECS(newFile, data, stylesheet, dic);
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(language, RETRIEVE_ERROR_MSG);
		}
	}

	public ElementContainer openRejectedIC(RunData data)
	{
		String referenceId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
		String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID);
		// String tnxType =
		// data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);
		// String mode =
		// data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);

		try
		{
			// Rejected object file
			ImportCollectionFile rejectedFile = new ImportCollectionFile();

			// Retrieve rejected file
			rejectedFile.retrieveFileFromTnx(referenceId, tnxId);

			// New Letter of Credit File
			ImportCollectionFile newFile = new ImportCollectionFile();

			// Transfert values from rejected to new file
			newFile.completeWith(rejectedFile);

			// Default values
			newFile.defaultValues(data, BusinessCodes.N001_IC);

			newFile.getAppl_date().setValue(Utils.getUserDate(((GTPUser) data.getUser()).getTimeZone()));

			// if new, suggest a list of main bank.
			newFile.initializeListOfMainBanks(data);

			IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
			field.setValue(new Integer(
					(((GTPUser) data.getUser()).getEntities(BusinessCodes.N001_IC).size())));
			field.setName(XML_ENTITIES_NODE);
			newFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);

			// Choose the right stylesheet
			String stylesheet = URLAliasesResourceProvider.STYLESHEET_IC_CREATE_URL;

			HashMap dic = new HashMap();
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);

			// Return result
			return ProductTool.parseToECS(newFile, data, stylesheet, dic);
		}
		catch (GTPException gtpException)
		{
			return gtpException.toECS(((GTPUser) data.getUser()).getLanguage(), RETRIEVE_ERROR_MSG);
		}
	}

}
