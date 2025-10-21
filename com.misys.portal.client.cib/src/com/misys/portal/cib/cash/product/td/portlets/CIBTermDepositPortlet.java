package com.misys.portal.cib.cash.product.td.portlets;

import java.sql.Timestamp;
import java.text.MessageFormat;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Div;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.TurbineSecurityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cash.product.ab.common.Account;
import com.misys.portal.cash.product.td.common.TermDeposit;
import com.misys.portal.cash.product.td.common.TermDepositFile;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.IntegerField;
import com.misys.portal.common.bulk.field.StringField;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.currency.UnknownCurrencyException;
import com.misys.portal.common.interestrates.TDInterestRateInquiry;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPAuthorisation;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.AccountUtils;
import com.misys.portal.common.tools.ReauthTool;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.GTPMessage;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.entity.common.Entity;
import com.misys.portal.product.services.ProductInitializerService;
import com.misys.portal.product.td.util.TermDepositUtils;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.services.security.authentication.GTPAuthentication;
import com.misys.portal.services.security.authentication.GTPAuthenticationService;
import com.misys.portal.systemfeatures.common.UserAccountTools;
import com.misys.portal.webservices.apis.config.RestAPIConstants;
import com.misys.portal.cash.product.td.portlets.TermDepositPortlet;

public class CIBTermDepositPortlet extends TermDepositPortlet {

	private static final Logger LOG = LoggerFactory.getLogger(CIBTermDepositPortlet.class);

	private static final String INTEREST_RATES_URL = "fixed.deposit.interest.link";

	private static final String AUTO_FORWARD_SUBMIT = "AUTO_FORWARD_SUBMIT";

	private static final String PRESENT_DATE_MATURITY_REJECTED = "PRESENT_DATE_MATURITY_DATE_INVALID_REJECTED";

	/**
	 * Save a FX as Draft Creation date: (09/12/2000 03:17:06)
	 */

	public ConcreteElement saveTD(RunData data) {
		String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();

		// Get the document data
		String xmlString;
		// Decrypt the data if cryptography enabled
		try {
			xmlString = Crypto.decrypt(data);
		} catch (DataBackendException de) {
			return new GTPException(de).toECS(language, RETRIEVE_ERROR_MSG);
		} catch (TurbineSecurityException te) {
			return new GTPException(te).toECS(language, RETRIEVE_ERROR_MSG);
		}

		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String tnxTypeCode = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);

		TermDepositFile theFile = null;
		try {
			// Instantiate the File
			theFile = new TermDepositFile(xmlString, user.getLanguage());
			theFile.populateAttachments(data.getParameters().get("attids"));
			try {
				if (theFile.getTnx_stat_code().toString().equals(BusinessCodes.N004_UNCONTROLLED)
						&& theFile.getSub_tnx_stat_code().toString().equals(BusinessCodes.N015_POST_DATED)) {
					// theProduct.getProd_stat_code().setValue(BusinessCodes.N005_INPROGRESS);
					theFile.getRelease_dttm().setValue(null);
					theFile.getRelease_user_id().setValue(null);
				}
			} catch (Exception e) {
				LOG.info("Future Payment Error : " + e.toString());
			}

			theFile.getSub_product_code().setValue(BusinessCodes.N047_CASH_TERM_DEPOSIT);

			// Changes for file attachment - InfoTech March 4 2017
			theFile.populateAttachments(data.getParameters().get("attids"));

			// Set the company id and the company abbreviated name
			theFile.getCompany_id().setValue(new Integer(user.getCompanyId()));
			theFile.getCompany_name().setValue(user.getCompany_abbv_name());

			// Makes the default init
			ProductInitializerService initService = (ProductInitializerService) TurbineServices.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);
			String stylesheet = initService.getStyleSheet(data, user, theFile);

			try {
				GTPSecurityCheck.validateFile(data, theFile);
			} catch (GTPBusinessValidationException e) {
				// Populate error message from the exception
				ElementContainer root = new ElementContainer();
				root.addElement(e.getMessageFromKey(user.getLanguage()));
				return root;
			}

			if (GTPSecurityCheck.isReauthenticationEnabled(true)) {
				String reAuthType = GTPSecurityCheck.getReAuthType(user, GTPAuthenticationService.ACTION_SAVE_TNX,
						ReauthTool.getReAuthConfigParams(theFile, tnxTypeCode));

				if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType)) {
					GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(data, user,
							GTPSecurity.getReAuthCredentials(data, theFile), reAuthType);

					if (!authentication.isAuthenticated()) {
						// Setup theFile
						if (theFile.getTnx_type_code().getValue() == null) {
							theFile.getTnx_type_code().setValue(
									data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE));
						}

						theFile.getTnx_stat_code().setValue(BusinessCodes.N004_UNCONTROLLED);

						// Initialization
						initService.initialize(data, user, theFile);

						return getFailedReauthenticationContent(data, theFile, stylesheet,
								authentication.getMessage().toString());
					}

				}
			}

			// save as incomplete draft
			if (channel != null && channel.equals(RestAPIConstants.OPEN_API_CHANNEL)
					&& StringUtils.isNotBlank(theFile.getTermDeposit().getSub_tnx_stat_code().toString())) {
				theFile.getTermDeposit().getSub_tnx_stat_code()
						.setValue(theFile.getTermDeposit().getSub_tnx_stat_code().toString());
			} else {
				theFile.getTermDeposit().getSub_tnx_stat_code().setValue(BusinessCodes.N015_DRAFT);
			}

			// Save the ProductFile into the database
			theFile.saveFile(new GTPAuthorisation(true), BusinessCodes.N001_TD,
					BindingCodesResourceProvider.OPERATION_SAVE, mode, tnxTypeCode, user);

			// Populate tnx to the interfaces framework
			data.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE, theFile);

			// Output message
			return new GTPMessage(data, theFile, BusinessCodes.N019_ACKNOWLEGMENT);
		} catch (GTPBusinessValidationException e) {
			return new GTPMessage(user.getLanguage(), e.getMessageKey(), e.getMessageArgs());
		} catch (GTPException gtpException) {
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		}

	}

	/**
	 * Submit a FX. The method checks user's rights and if user isn't authorised the
	 * transaction is saved as uncontrolled else it's send to the bank. The FX is
	 * exported to a disk file (depending on configuration). Creation date:
	 * (09/12/2000 03:17:06)
	 * 
	 * @throws GTPBusinessValidationException
	 * @throws TurbineSecurityException
	 */

	public ConcreteElement submitTD(RunData data) throws GTPBusinessValidationException, TurbineSecurityException {

		String channel = data.getParameters().getString(RestAPIConstants.REST_API_CHANNEL_CONSTANT);
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();

		// Get the document data
		String xmlString;
		// Decrypt the data if cryptography enabled
		try {
			xmlString = Crypto.decrypt(data);
		} catch (DataBackendException de) {
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
				throw de;
			}
			return new GTPException(de).toECS(language, RETRIEVE_ERROR_MSG);
		} catch (TurbineSecurityException te) {
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
				throw te;
			}
			return new GTPException(te).toECS(language, RETRIEVE_ERROR_MSG);
		}

		String mode = data.getParameters().getString(TechnicalResourceProvider.MODE_CODE);
		String tnxTypeCode = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE);

		TermDepositFile theFile = null;
		try {
			// Validating TD Interest token
			if (BusinessCodes.N002_NEW.equals(tnxTypeCode)
					&& !BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode)) {
				// Interest Token validation
				if (TDInterestRateInquiry.isTDInterestRateInquiryEnabled()) {
					int interestRateStart = xmlString.lastIndexOf("<interest>");
					int from = interestRateStart + "<interest>".length();
					int interestRateEnd = xmlString.indexOf("</interest>");
					String interestRateValue = xmlString.substring(from, interestRateEnd);

					int contractRateStart = xmlString.lastIndexOf("<CtrRate>");
					int fromIndex = contractRateStart + "<CtrRate>".length();
					int contractRateEnd = xmlString.indexOf("</CtrRate>");
					String contractRateValue = xmlString.substring(fromIndex, contractRateEnd);

					String interestToken = data.getParameters().getString("interestToken");
					if ((interestRateValue != null) && (interestRateValue.length() > 0)
							&& ((interestToken != null) && !interestToken.equals(""))
							&& (((contractRateValue != null) && (contractRateValue.length() > 0)))) {
						try {
							SecurityUtils.checkSecurityToken(
									interestRateValue + contractRateValue + user.getCompany_abbv_name(), data,
									interestToken);
						} catch (GTPException e) {
							if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
								throw e;
							}
							return e.toECS(user.getLanguage(), "TOKEN_KO");
						}
					} else {
						if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
							data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS,
									BusinessCodes.N019_TECHNICAL_ERROR);
						}
						return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
					}
				}
			}
			// Validating TD FX token
			if (BusinessCodes.N002_NEW.equals(tnxTypeCode)
					&& !BindingCodesResourceProvider.MODE_UNSIGNED.equals(mode)) {
				// ExchangeRate Token validation
				if (xmlString.contains("<fx_exchange_rate>")) {
					int interestRateStart = xmlString.lastIndexOf("<fx_exchange_rate>");
					int from = interestRateStart + "<fx_exchange_rate>".length();
					int interestRateEnd = xmlString.indexOf("</fx_exchange_rate>");
					String interestRateValue = xmlString.substring(from, interestRateEnd);

					String interestToken = data.getParameters().getString("fxinteresttoken");
					if ((interestRateValue != null) && (interestRateValue.length() > 0)
							&& ((interestToken != null) && !interestToken.equals(""))) {
						try {
							SecurityUtils.checkSecurityToken(interestRateValue + user.getCompany_abbv_name(), data,
									interestToken);
						} catch (GTPException e) {
							if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
								throw new GTPBusinessValidationException("Should not submit the same transaction.");
							}
							return e.toECS(user.getLanguage(), "TOKEN_KO");
						}
					}
				}
			}

			// Build main file
			theFile = (TermDepositFile) ProductFactory.newTransactionProductFile(BusinessCodes.N001_TD, xmlString,
					language, mode);

			try {
				if (theFile.getTnx_stat_code().toString().equals(BusinessCodes.N004_UNCONTROLLED)
						&& theFile.getSub_tnx_stat_code().toString().equals(BusinessCodes.N015_POST_DATED)) {
					// theProduct.getProd_stat_code().setValue(BusinessCodes.N005_INPROGRESS);
					theFile.getRelease_dttm().setValue(null);
					theFile.getRelease_user_id().setValue(null);
				}
			} catch (Exception e) {
				LOG.info("Future Payment Error : " + e.toString());
			}

			theFile.getTermDeposit().getSub_product_code().setValue(BusinessCodes.N047_CASH_TERM_DEPOSIT);

			theFile.populateAttachments(data.getParameters().get("attids"));
			// Validate file
			try {
				if (!BusinessCodes.N002_INQUIRE.equals(tnxTypeCode)) {
					GTPSecurityCheck.validateFile(data, theFile);
				}
			} catch (GTPBusinessValidationException e) {
				// Populate error message from the exception
				ElementContainer root = new ElementContainer();
				root.addElement(e.getMessageFromKey(user.getLanguage()));
				if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
					throw e;
				}
				return root;
			}

			Entity entity = Entity.retrieveFromAbbvName(theFile.getEntity().getStringValue(),
					((Integer) user.getCompanyId()).toString());
			List<String> availableAccounts = AccountUtils.getAvailableAccounts(user.getAccounts(),
					BusinessCodes.N001_TD, BusinessCodes.N047_CASH_TERM_DEPOSIT, entity);
			if ((theFile.getProduct().getObjectData().getField("credit_act_no") != null)
					&& StringUtils
							.isNotBlank(theFile.getProduct().getObjectData().getField("credit_act_no").getStringValue())
					&& !availableAccounts.contains(

							theFile.getProduct().getObjectData().getField("credit_act_no").getStringValue())) {
				if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
					String actionStatus = Localization.getGTPString(language, "ERROR_MSG_CREDIT_ACCOUNT_NO_ACCESS");
					data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, actionStatus);
				}
				return new ElementContainer(
						new ClearElement(Localization.getGTPString(language, "ERROR_MSG_CREDIT_ACCOUNT_NO_ACCESS")));
			}
			// Makes the default init
			ProductInitializerService initService = (ProductInitializerService) TurbineServices.getInstance()
					.getService(ProductInitializerService.SERVICE_NAME);
			String stylesheet = initService.getStyleSheet(data, user, theFile);

			// Set the company id and the company abbreviated name
			theFile.getCompany_id().setValue(new Integer(user.getCompanyId()));
			theFile.getCompany_name().setValue(user.getCompany_abbv_name());
			if (TDInterestRateInquiry.isTDInterestRateInquiryEnabled()) {
				theFile.getTermDeposit().getTotal_with_interest().setValue(theFile.getTermDeposit().getInterest()
						.getValue().add(theFile.getTermDeposit().getAmt().getValue()));
			}

			// input user changes if mode is the transaction is being submitted from draft
			if (BindingCodesResourceProvider.MODE_DRAFT.equals(mode)) {
				theFile.getInp_user_id().setValue(user.getId());
				theFile.getInp_dttm().setValue(new Timestamp(System.currentTimeMillis()));
			}
			if (!(RestAPIConstants.OPEN_API_CHANNEL.equals(channel)
					|| RestAPIConstants.REST_API_CHANNEL.equals(channel))) {
				theFile.getTermDeposit().setTd_amt(theFile.getTermDeposit().getTnx_amt());
			}

			// Check if the user has enough privileges to release the file and
			// release it in that case after setting additional fields
			GTPAuthorisation authorised = theFile.signProductFile(data, mode, tnxTypeCode);

			// re-Authenticate the transaction : This should be done before any functional
			// validations and other technical validations
			if (GTPSecurityCheck.isReauthenticationEnabled(authorised.isAuthorised())) {
				String reAuthType = GTPSecurityCheck.getReAuthType(user, GTPAuthenticationService.ACTION_SUBMIT_TNX,
						ReauthTool.getReAuthConfigParams(theFile, tnxTypeCode));

				if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType)) {
					GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(data, user,
							GTPSecurity.getReAuthCredentials(data, theFile), reAuthType);

					if (!authentication.isAuthenticated()) {
						String referenceId = data.getParameters().getString(TechnicalResourceProvider.REFERENCE_ID);
						String tnxId = data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_ID);
						TermDepositFile fileFromDB = new TermDepositFile();
						fileFromDB.retrieveFileFromTnx(referenceId, tnxId);
						if (!fileFromDB.getReturn_comments().isEmpty()) {
							theFile.setReturn_comments(fileFromDB.getReturn_comments());
						}
						if (theFile.getTnx_type_code().getValue() == null) {
							theFile.getTnx_type_code().setValue(
									data.getParameters().getString(TechnicalResourceProvider.TRANSACTION_TYPE_CODE));
						}
						addPresentationFields(data, theFile);

						initService.initialize(data, user, theFile);

						if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
							data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, authentication.getMessage());
						}
						return getFailedReauthenticationContent(data, theFile, stylesheet,
								authentication.getMessage().toString());
					} else {
						// Nothing to do. continue...
					}

				}

			}

			String valueDate = theFile.getTermDeposit().getValue_date().getStringValue();
			if (BusinessCodes.N002_NEW.equals(tnxTypeCode) && ((valueDate != null) && (valueDate.length() > 0))) {
				boolean valid = theFile.isValueDateValid(theFile, data);
				if (!valid) {

					theFile.saveFile(new GTPAuthorisation(false), BusinessCodes.N001_TD,
							BindingCodesResourceProvider.OPERATION_REJECT, mode, tnxTypeCode, user);

					// Output message
					Object[] args = { theFile.getTermDeposit().getValue_date().getValue(),
							theFile.getTermDeposit().getAppl_date().getValue(), theFile.getRef_id().getValue() };

					if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
						String actionStatus = MessageFormat.format(
								Localization.getGTPString(language, "VALUE_DATE_GREATER_OR_EQUAL_APPLICATION_DATE"),
								args);
						data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, actionStatus);

					}
					return new ElementContainer(new ClearElement(MessageFormat
							.format(Localization.getFormattedString(((GTPUser) data.getUser()).getLanguage(),
									"VALUE_DATE_GREATER_OR_EQUAL_APPLICATION_DATE", args), "")));
				}
			} else if (BusinessCodes.N002_AMEND.equals(tnxTypeCode) || BusinessCodes.N002_INQUIRE.equals(tnxTypeCode)) {
				// Validating the present date against the no.of days before maturity date
				// configured to
				// allow the update/withdrawal
				// If its invalid making the entry as rejected
				if ((theFile.getTermDeposit().getMaturity_date().getValue() != null)
						&& (!theFile.isPresentDateBeforeMaturityDate(data))) {
					theFile.getTnx_stat_code().setValue(BusinessCodes.N004_FINANCIAL_REJECT);
					theFile.getSub_tnx_stat_code().setValue(BusinessCodes.N015_REJECTED);
					Timestamp currentDate = new Timestamp(System.currentTimeMillis());
					theFile.getRelease_user_id().setValue(user.getId());
					theFile.getRelease_dttm().setValue(currentDate);
					theFile.getProd_stat_code().setValue(BusinessCodes.N005_REJECTED);
					theFile.getProduct().saveIntoDB();
					String updateLabel = Localization.getGTPString(user.getLanguage(), "TD_UPDATE_LABEL");
					String withdrawalLabel = Localization.getGTPString(user.getLanguage(), "TD_WITHDRAWAL_LABEL");
					String label = (BusinessCodes.N002_AMEND.equals(tnxTypeCode) ? updateLabel : withdrawalLabel);
					Object[] args = { label, theFile.getNoOfDaysBeforeMaturityDate(data) };

					if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
						String actionStatus = MessageFormat
								.format(Localization.getGTPString(language, PRESENT_DATE_MATURITY_REJECTED), args);
						data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, actionStatus);

					}
					// Output message
					return new ElementContainer(new ClearElement(MessageFormat.format(
							Localization.getFormattedString(language, PRESENT_DATE_MATURITY_REJECTED, args), "")));
				}
			}

			// Auto Forward Dates
			if ((valueDate != null) && !(valueDate.isEmpty())) {

				GTPMessage error = autoForwardDate(theFile, data);

				if (error != null) {
					if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
						data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS,
								BusinessCodes.N019_TECHNICAL_ERROR);
					}
					return error;
				}
			}

			// Save File. Update technical values.
			theFile.saveFile(authorised, BusinessCodes.N001_TD, BindingCodesResourceProvider.OPERATION_SUBMIT, mode,
					tnxTypeCode, user);

			// Add information required for outgoing XML
			addInterfaceFields(theFile, data);

			// Populate tnx to the interfaces framework
			data.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE, theFile);

			if (authorised.isAuthorised()) {
				// Update Audit
				Audit.audit(data, BusinessCodes.N019_SIGN_AUTHORISATION);
				// Build confirmation message
				if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
					data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS,
							BusinessCodes.N019_SIGN_AUTHORISATION);
				}
				return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_AUTHORISATION);
			} else if (authorised.hasStatus(BusinessCodes.N078_DAILY_LIMIT_EXCEEDED)) {
				GTPMessage message = new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
				ElementContainer ec = new ElementContainer(message);
				ec.addElement(
						new Div().addElement(Localization.getGTPString(user.getLanguage(), "DAILY_LIMIT_EXCEEDED")));
				// Update Audit
				Audit.audit(data, BusinessCodes.N019_SIGN_FAILURE);
				if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
					data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS,
							BusinessCodes.N078_DAILY_LIMIT_EXCEEDED);
				}
				return ec;
			} else if (authorised.hasStatus(BusinessCodes.N078_AUTHORISER_IS_INPUTTER)) {
				GTPMessage message = new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
				ElementContainer ec = new ElementContainer(message);
				ec.addElement(new Div()
						.addElement(Localization.getGTPString(user.getLanguage(), "NO_AUTHORISE_OWN_TRANSACTION")));
				// Update Audit
				Audit.audit(data, BusinessCodes.N019_SIGN_FAILURE);
				if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
					data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, BusinessCodes.N019_SIGN_FAILURE);
				}
				return ec;
			} else {
				// Update Audit
				Audit.audit(data, BusinessCodes.N019_SIGN_FAILURE);
				if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
					data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, BusinessCodes.N019_SIGN_FAILURE);
				}
				return new GTPMessage(data, theFile, BusinessCodes.N019_SIGN_FAILURE);
			}
		} catch (GTPBusinessValidationException e) {
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
				throw e;
			}
			return new GTPMessage(user.getLanguage(), e.getMessageKey(), e.getMessageArgs());
		} catch (GTPException gtpException) {
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
				data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, BusinessCodes.N019_TECHNICAL_ERROR);
			}
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		} catch (Exception ex) {
			if (RestAPIConstants.OPEN_API_CHANNEL.equals(channel)) {
				data.getTemplateInfo().setTemp(RestAPIConstants.ACTION_STATUS, BusinessCodes.N019_TECHNICAL_ERROR);
			}
			return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
		}

	}

	/**
	 * Add additional information required as presentation field to the transaction
	 * product file
	 *
	 * @param data
	 * @param user
	 * @param scratchFile
	 * @throws GTPException
	 */
	private void addPresentationFields(RunData data, TransactionProductFile scratchFile) throws GTPException {
		GTPUser user = (GTPUser) data.getUser();
		String interestRatesUrl = JetspeedResources.getString(INTEREST_RATES_URL);
		StringBuilder dummyInterestRatesUrl = new StringBuilder(interestRatesUrl);
		dummyInterestRatesUrl.insert(dummyInterestRatesUrl.length() - 5, "_" + user.getLanguage());
		interestRatesUrl = dummyInterestRatesUrl.toString();
		scratchFile.getSub_product_code().getStringValue();
		// put entity parameters
		IntegerField field = (IntegerField) BulkFieldFactory.newAdditionalField(BulkFieldFactory.TYPE_INTEGER);
		field.setValue(new Integer((user.getEntities(BusinessCodes.N001_TD).size())));
		field.setName(XML_ENTITIES_NODE);
		scratchFile.getPresentationFields().addField(XML_ENTITIES_NODE, field);
		// scratchFile.getPresentationFields().addField("td_section_type", new
		// StringField("01"));

		scratchFile.preparePresentationFields(data);

		XMLTextField interestRatesXML = (XMLTextField) BulkFieldFactory
				.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
		interestRatesXML.setValue(interestRatesUrl);
		interestRatesXML.setName("interest_rates_url");
		scratchFile.getPresentationFields().addField("interest_rates_url", interestRatesXML);
		// FX Param Data XML Construction
	}

	/**
	 * Auto forwarding the date as per business dates
	 *
	 * @param data
	 * @param theFile
	 * @returns GTPMessage
	 */
	private GTPMessage autoForwardDate(TermDepositFile theFile, RunData data)
			throws UnknownCurrencyException, Exception {
		if (AUTO_FORWARD_SUBMIT.equals(data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE))) {
			TermDepositUtils.autoForwardTheDatesAndSetPostDatedFlag(theFile, data, true);
			// Need not to audit the autoforward at this place as this is
			// being audited inside the
			// method.
		} else {
			if (!TermDepositUtils.validateHolidayCutOffAndSetPostDatedFlag(theFile, data, true)) {
				return new GTPMessage(data, theFile, BusinessCodes.N019_TECHNICAL_ERROR);
			}
		}
		return null;
	}

	/**
	 * Adds additional fields required for interface processing
	 *
	 * @param theFile TransactionProductFile
	 * @param data    RunData instance
	 */
	private void addInterfaceFields(TransactionProductFile theFile, RunData data) {
		GTPUser user = (GTPUser) data.getUser();
		// Passing applicant account number bank_account_type value in outing XML
		TermDeposit termDeposit = (TermDeposit) theFile.getProduct();
		Account account = UserAccountTools.getAccount(termDeposit.getApplicant_act_no().getValue(),
				theFile.getEntity().getValue(), user);
		if ((account != null) && (account.getObjectData().getField(UserAccountTools.BANK_ACCOUNT_TYPE) != null)) {
			theFile.getProduct().getObjectData().addField("bo_account_type",
					account.getObjectData().getField(UserAccountTools.BANK_ACCOUNT_TYPE));
		}
		// Passing placement account number bank account product type value in outing
		// XML
		StringField placementAccountField = (StringField) theFile.getProduct().getObjectData()
				.getField("placement_act_no");
		if ((placementAccountField != null) && (placementAccountField.getValue() != null)) {
			account = UserAccountTools.getAccount(placementAccountField.getValue(), theFile.getEntity().getValue(),
					user);
			if ((account != null)
					&& (account.getObjectData().getField(UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE) != null)) {
				theFile.getProduct().getObjectData().addField("bank_placement_account_product_type",
						account.getObjectData().getField(UserAccountTools.BANK_ACCOUNT_PRODUCT_TYPE));
			}
		}
	}

}
