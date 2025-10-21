package com.misys.portal.cib.systemfeatures.customer.portlets;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.ecs.ClearElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.BR;
import org.apache.turbine.util.RunData;
import org.w3c.dom.Document;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.misys.portal.common.bulk.field.CodeField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ErrorCodes;
import com.misys.portal.common.resources.Parameters;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.tools.LargeParameterData;
import com.misys.portal.common.tools.LargeParameterDataSet;
import com.misys.portal.common.tools.LargeParameterHandler;
import com.misys.portal.common.tools.LargeParameterKey;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tools.ValidationUtils;
import com.misys.portal.common.tools.XMLUtils;
import com.misys.portal.common.tracer.AuditItem;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.tracer.GTPSecurityException;
import com.misys.portal.common.tracer.GenericAuditContext;
import com.misys.portal.common.validation.GTPBusinessValidationException;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.security.authentication.AuthenticationUtil;
import com.misys.portal.services.security.authentication.GTPAuthentication;
import com.misys.portal.services.security.authentication.GTPAuthenticationService;
import java.sql.Timestamp;
import java.util.Arrays;
import com.finastra.openapi.common.OpenAPIUtil;
import com.misys.portal.alert.common.CompanyAlert;
import com.misys.portal.alert.common.CompanyAlertFile;
import com.misys.portal.alert.common.CompanyAlertKeyValue;
import com.finastra.openapi.common.OpenAPIUtil;
import com.misys.portal.common.actions.AdhocCounterprtyUtil;
import com.misys.portal.common.tools.UXUtils;
import com.misys.portal.systemfeatures.entity.EntityFile;


public class CIBCustomerSystemFeaturesPortlet extends
com.misys.portal.systemfeatures.customer.portlets.CustomerSystemFeaturesPortlet {
	private static final String CALENDAR_PARAMETER = "Calendar_parameter";
	private static final Log LOG = LogFactory.getLog(CIBCustomerSystemFeaturesPortlet.class);
	
	private static final String BALANCE_ALERT = "Balance Alert";

	private static final String BALANCE_PARAMETER = "Balance_parameter";

	private static final String BALANCE_ALERT_LABEL = "Balance_Alert_Label";
	private static final String CALENDAR_LABEL = "Calendar_Label";

		// Populate tnx to the interfaces framework
		// data.getTemplateInfo().setTemp(TechnicalResourceProvider.INTERFACE_DATA_SOURCE,
		// beneficiary);
		public ElementContainer saveCashAlert(RunData data)
		{
			LOG.info("Inside saveCashAlert method -- Starts");
			GTPUser user = (GTPUser) data.getUser();
			String language = user.getLanguage();
			String option = data.getParameters().get(TechnicalResourceProvider.OPTION_CODE);
			String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE, null);
			Object[] args =
			{ Localization.getGTPString(language, FEATURES_ALERT),
					Localization.getGTPString(language, "FEATURES_ACTION_SAVE") };
			String paramId = "";
			if (BindingCodesResourceProvider.OPTION_ALERT_BALANCE_MAINTENANCE.equals(option))
			{
				paramId = Parameters.BALANCE_ALERT;
			}
			else if (BindingCodesResourceProvider.OPTION_ALERT_TRANSACTION_MAINTENANCE.equals(option))
			{
				paramId = Parameters.TRANSACTION_ALERT;
			}
			//
			// Input validation
			//
			// Check that all the required parameters are passed to identify the
			// user.
			// User loginid stored under the feature_id field

			String xmlString = data.getParameters().getString(TechnicalResourceProvider.DOCUMENT_DATA, null);

			//
			// Step 0 : validation the company belongs to us.
			//
			try
			{
				String reAuthOperation = BindingCodesResourceProvider.OPERATION_DRAFT_FEATURES
						.equals(operation) ? GTPAuthenticationService.ACTION_SAVE_TNX
								: GTPAuthenticationService.ACTION_SUBMIT_TNX;
				// re-Authenticate the transaction : This should be done before any
				// functional
				// validations and other technical validations			
				if (GTPSecurityCheck.isReauthenticationEnabled(true))
				{ // ReAuthenticate

					String reAuthType = GTPSecurityCheck.getReAuthType(
							user,
								reAuthOperation,
								getReAuthConfigParamsSubmissionAlert(BusinessCodes.N002_NEW, operation));

					if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType))
					{
						GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(
								data,
									user,
									GTPSecurity.getReAuthCredentials(data),
									reAuthType);

						if (!authentication.isAuthenticated())
						{
							return AuthenticationUtil.returnFailedReauthenticationContent(language);
						}

					}

				}			
				// Parse the XML document: this automatically processes and save the
				// permissions
				Map dic = new HashMap();
				dic.put("parm_id", paramId);
				dic.put("company_id", String.valueOf(user.getCompanyId()));
				dic.put("company_abbv_name", user.getCompany_abbv_name());
				LargeParameterHandler parameterHandler = new LargeParameterHandler();
				parameterHandler.processParameter(
						xmlString,
							language,
							URLAliasesResourceProvider.STYLESHEET_ALERT_CASH_SAVE_URL,
							dic);
				LargeParameterDataSet parameters = parameterHandler.getParmeterDataSet();

				// Begin Transaction
				PoolBrokerService.beginTransaction();

				// Remove previous entries
				LargeParameterKey keys = new LargeParameterKey();
				keys.setParm_id(paramId);
				keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
				keys.setCompany_id(user.getCompanyId());
				LargeParameterDataSet list = new LargeParameterDataSet(keys);

				for (Iterator iterator = list.iterator(); iterator.hasNext();)
				{
					LargeParameterData tmpData = (LargeParameterData) iterator.next();
					LargeParameterData.delete(tmpData.getKeys());
				}

				// Store the parameter data
				for (Iterator iter = parameters.iterator(); iter.hasNext();)
				{
					LargeParameterData element = (LargeParameterData) iter.next();
					// validate the entity and company abbrv name
					String entityAbbvName = element.getKeys().getKey("KEY_6");
					//CIB customisation Starts
					if(entityAbbvName.equals("**"))
					{
						entityAbbvName = "*";
					}
					//CIB customisation Ends
					String companyId = element.getKeys().getCompany_id();
					if (!companyId.equals(String.valueOf(user.getCompanyId())))
					{
						throw new GTPSecurityException(
								"Action not authorized, company Id doesnot match with logged in user company Id"
										+ companyId);
					}
					if (!GTPSecurityCheck.isEntityBelongsToCompany(entityAbbvName, companyId))
					{
						throw new GTPBusinessValidationException("Entity with abbv name "
								+ entityAbbvName
									+ " doesnot belong to company  with id"
									+ companyId, "ENTITY_DOES_NOT_BELONG_TO_COMPANY");
					}
					element.save();
					Audit.updateContext(
							data,
								getBalanceAlertAuditItem(
										language,
											String.valueOf(user.getCompanyId()),
											element));
				}
				Audit.updateContext(
						data,
							GenericAuditContext.getGenericAuditContext(
									Localization.getGTPString(language, BALANCE_PARAMETER),
										String.valueOf(user.getCompany_abbv_name()),
										BALANCE_ALERT,
										BusinessCodes.N087_ALERT,
										data),
							BusinessCodes.N019_ACKNOWLEGMENT,
							true);
				// Commit Transaction
				PoolBrokerService.commitTransaction();
				ElementContainer root = new ElementContainer();
				// All done.
				root.addElement(MessageFormat.format(
						Localization.getGTPString(language, FEATURES_ACTION_OK),
							args));

				LOG.info("Inside saveCashAlert method -- Ends");
				return new ElementContainer(new ClearElement(root.toString()).addElement(new BR()));
			}
			catch (Exception e)
			{
				try
				{
					// Rollback Transaction
					PoolBrokerService.rollbackTransaction();
				}
				catch (Exception ee)
				{
					new GTPException(data, ee.toString());
				}
				return new GTPException(data, "Customer System Features, Save Submission Alerts", e).toECS(
						language,
							FEATURES_ACTION_KO,
							args);
			}
		}
		public ElementContainer saveCalendarAlert(RunData data)
		{

			GTPUser user = (GTPUser) data.getUser();
			String language = user.getLanguage();
			String operation = data.getParameters()
					.getString(TechnicalResourceProvider.OPERATION_CODE, null);
			Object[] args =
			{ Localization.getGTPString(language, FEATURES_ALERT),
					Localization.getGTPString(language, "FEATURES_ACTION_SAVE") };
			// Input validation Check that all the required parameters are passed to identify the user. User
			// loginid stored under the feature_id field
			String xmlString = data.getParameters().getString(TechnicalResourceProvider.DOCUMENT_DATA, null);
			String companyName, companyType = null;
			companyName = user.getCompany();
			companyType = user.getCompanyType();
			GTPCompany updatedCompany;
			try
			{
				updatedCompany = GTPSecurity.getCompany(companyName, companyType);
			}
			catch (Exception e)
			{
				return new GTPException(data, "CSF, Save Calendar Alert", e)
						.toECS(language, MSG_FEATURES_IDENTIFY_KO, args);
			}
			// Step 0 : validation the company belongs to us.
			try
			{
				
				String reAuthOperation = BindingCodesResourceProvider.OPERATION_DRAFT_FEATURES
						.equals(operation) ? GTPAuthenticationService.ACTION_SAVE_TNX
								: GTPAuthenticationService.ACTION_SUBMIT_TNX;
				// re-Authenticate the transaction : This should be done before any functional validations
				// and other technical validations
				if (GTPSecurityCheck.isReauthenticationEnabled(true))
				{
					// ReAuthenticate
					String reAuthType = GTPSecurityCheck.getReAuthType(
							user,
								reAuthOperation,
								getReAuthConfigParamsCalenderAlert(BusinessCodes.N002_NEW, operation));
					if (!GTPAuthenticationService.REAUTH_NO.equals(reAuthType))
					{
						GTPAuthentication authentication = GTPSecurityCheck.reauthenticate(
								data,
									user,
									GTPSecurity.getReAuthCredentials(data),
									reAuthType);
						if (!authentication.isAuthenticated())
						{
							return AuthenticationUtil.returnFailedReauthenticationContent(language);
						}
					}
				}
				// Parse the XML document: this automatically processes and save the permissions
				Map dic = new HashMap();
				dic.put("parm_id", Parameters.CALENDAR_ALERT);
				dic.put("company_id", String.valueOf(user.getCompanyId()));
				dic.put("company_abbv_name", user.getCompany_abbv_name());
				LargeParameterHandler parameterHandler = new LargeParameterHandler();
				parameterHandler.processParameter(
						xmlString,
							language,
							URLAliasesResourceProvider.STYLESHEET_ALERT_SAVE_URL,
							dic);
				LargeParameterDataSet parameters = parameterHandler.getParmeterDataSet();
				// Begin Transaction
				PoolBrokerService.beginTransaction();
				// Remove previous entries
				LargeParameterKey keys = new LargeParameterKey();
				keys.setParm_id(Parameters.CALENDAR_ALERT);
				keys.setBrch_code(DefaultResourceProvider.BRANCH_CODE);
				keys.setCompany_id(user.getCompanyId());
				LargeParameterDataSet list = new LargeParameterDataSet(keys);
				for (Iterator iterator = list.iterator(); iterator.hasNext();)
				{
					LargeParameterData tmpData = (LargeParameterData) iterator.next();
					LargeParameterData.delete(tmpData.getKeys());
				}
				// Store the parameter data
				int count = 1;
				for (Iterator iter = parameters.iterator(); iter.hasNext();)
				{
					LargeParameterData element = (LargeParameterData) iter.next();
					// validate the entity and company abbrv name
					String entityAbbvName = element.getKeys().getKey("KEY_6");
					String companyId = element.getKeys().getCompany_id();
					String companyAbbvName = element.getKeys().getKey("KEY_9");
					if (!companyId.equals(String.valueOf(user.getCompanyId())))
					{
						throw new GTPSecurityException(
								"Action not authorized, company Id doesnot match with logged in user company Id"
										+ companyId);
					}
					if (!companyAbbvName.equals(user.getCompany_abbv_name()))
					{
						throw new GTPBusinessValidationException(
								"Company abbv name doesnot match with logged in user company name"
										+ companyAbbvName,
								"COMPANY_DOES_NOT_BELONG_TO_COMPANY");
					}
					if (!GTPSecurityCheck.isEntityBelongsToCompany(entityAbbvName, companyId))
					{
						throw new GTPBusinessValidationException("Entity with abbv name "
								+ entityAbbvName
									+ " doesnot belong to company  with id"
									+ companyId,
								"ENTITY_DOES_NOT_BELONG_TO_COMPANY");
					}
					if (element.getKeys().getKey("KEY_4").equals("*"))
					{
						if ("01".equals(element.getKeys().getKey("KEY_1"))
								&& !Utils.ValidateEmailMultipleId(
										element.getData().get(0).get(LargeParameterData.PARAMETER_DATA_1)))
						{
							throw new GTPBusinessValidationException("The email address is not valid.",
									ErrorCodes.CFB_ERROR_14);
						}
						else if ("02".equals(element.getKeys().getKey("KEY_1"))
								&& !ValidationUtils.validatePhoneNumber(
										element.getData().get(0).get(LargeParameterData.PARAMETER_DATA_1)))
						{
							throw new GTPBusinessValidationException("The telex is not valid.",
									ErrorCodes.CFB_ERROR_12);
						}
					}
					String productCode = element.getKeys().getKey("KEY_2");
					CodeField prodField = new CodeField("N001");
					prodField.setValue(productCode);
					element.save();
					Audit.updateContext(
							data,
								getCalendarAlertAuditItem(
										language,
											String.valueOf(user.getCompanyId()),
											element,String.valueOf(count)));
					count++;
				}
				StringBuilder parentContext = new StringBuilder();
				parentContext.append("Calendar Alert")
						.append("\n")
						.append("Company Abbreviated Name : ")
						.append(updatedCompany.getAbbv_name())
						.append("\n")
						.append("Company Name : ")
						.append(updatedCompany.getName())
						.append("\n")
						.append("Company Address :")
						.append(updatedCompany.getAddress_line_1())
						.append("\n")
						.append("        ")
						.append(updatedCompany.getAddress_line_2())
						.append("\n");
				// Audit
				Audit.updateContext(
						data,
							GenericAuditContext.getGenericAuditContext(
									Localization.getGTPString(language, CALENDAR_PARAMETER),
										String.valueOf(user.getCompany_abbv_name()),
										parentContext.toString(),
										BusinessCodes.N087_ALERT,
										data),
							BusinessCodes.N019_ACKNOWLEGMENT,
							true);
				// Commit Transaction
				PoolBrokerService.commitTransaction();
				ElementContainer root = new ElementContainer();
				// All done.
				root.addElement(
						MessageFormat.format(Localization.getGTPString(language, FEATURES_ACTION_OK), args));
				return new ElementContainer(new ClearElement(root.toString()).addElement(new BR()));
			}
			catch (GTPSecurityException e)
			{
				throw new GTPSecurityException("Company Id doesnot match with logged in user company Id", e);
			}
			catch (Exception e)
			{
				try
				{
					// Rollback Transaction
					PoolBrokerService.rollbackTransaction();
				}
				catch (Exception ee)
				{
					new GTPException(data, ee.toString());
				}
				return new GTPException(data, "Customer System Features, Save Calendar Alerts", e)
						.toECS(language, FEATURES_ACTION_KO, args);
			}
		
		}
		private AuditItem getCalendarAlertAuditItem(String language, String companyId,
				LargeParameterData element, String count)
		{
			StringBuilder buffer = new StringBuilder("parm_id: " + element.getKeys().getParm_id() + "\n");
			buffer.append("Product: ")
					.append(
							Localization.getDecode(
									language,
										"N001",
										element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_2)))
					.append("\n");
			buffer.append("Date: ")
					.append(element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_3))
					.append("\n");
			String customerAbbvName = null;
			customerAbbvName = element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_11);
			if (customerAbbvName != null)
			{
				buffer.append("Customer Abbv Name: ").append(customerAbbvName).append("\n");
			}
			String issuerAbbvName = null;
			issuerAbbvName = element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_3);
			if (issuerAbbvName != null)
			{
				buffer.append("Issuer Abbv Name: ").append(issuerAbbvName).append("\n");
			}
			String offSet = element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_7);
			offSet = offSet.equalsIgnoreCase(ParameterData.DATA_NOT_SET) ? "" : offSet;
			buffer.append("Offset(nb days): ").append(offSet).append("\n");
			String offSetSign = element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_8);
			if ("0".equals(offSetSign))
			{
				buffer.append("Offset : ").append("Before").append("\n");
			}
			else if ("1".equals(offSetSign))
			{
				buffer.append("Offset : ").append("After").append("\n");
			}
			String recepient = element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_4);
			if ("INPUT_USER".equals(recepient))
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "INP_USER"))
						.append("\n");
			}
			else if ("CONTROL_USER".equals(recepient))
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "CTL_USER"))
						.append("\n");
			}
			else if ("RELEASE_USER".equals(recepient))
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "RLS_USER"))
						.append("\n");
			}
			else if ("BO_INPUT_USER".equals(recepient))
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "INP_USER"))
						.append("\n");
			}
			else if ("BO_CONTROL_USER".equals(recepient))
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "CTL_USER"))
						.append("\n");
			}
			else if ("BO_RELEASE_USER".equals(recepient))
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "RLS_USER"))
						.append("\n");
			}
			else if ("BO_ENTITY_CONTACT".equals(recepient))
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "CONTACT_PERSON"))
						.append("\n");
			}
			else
			{
				buffer.append("Recepient: ")
						.append(Localization.getGTPString(language, "CUSTOM_USER"))
						.append("\n");
				ArrayList<HashMap<String, String>> data1 = (ArrayList) element.getData();
				for (Iterator<HashMap<String, String>> iter = data1.iterator(); iter.hasNext();)
				{
					HashMap<String, String> dataValue = iter.next();
					buffer.append("Email address: ")
							.append(dataValue.get(LargeParameterData.PARAMETER_DATA_1))
							.append("\n");
				}
			}
			return GenericAuditContext.getGenericAuditContext(
					Localization.getGTPString(language, CALENDAR_LABEL)+count,
						element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_9),
						buffer.toString(),
						BusinessCodes.N087_ALERT,
						null);
		}
		private AuditItem getBalanceAlertAuditItem(String language, String companyId,
				LargeParameterData element)
		{

			StringBuilder buffer = new StringBuilder("parm_id: " + element.getKeys().getParm_id() + "\n");
			
			String customerAbbvName = null;

			customerAbbvName = element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_7);

			if (customerAbbvName != null)
			{
				buffer.append("Customer Abbv Name: ").append(customerAbbvName).append("\n");
			}

			buffer.append("Email address: ")
					.append(element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_8))
					.append("\n");
			
			String accountNo = null;

			accountNo = element.getKeys().getKey(LargeParameterKey.PARAMETER_KEY_10);

			if (accountNo != null)
			{
				buffer.append("Account Number: ").append(accountNo).append("\n");
			}

			return GenericAuditContext.getGenericAuditContext(
					Localization.getGTPString(language, BALANCE_ALERT_LABEL),
						customerAbbvName,
						buffer.toString(),
						BusinessCodes.N087_ALERT,
						null);
		}
		
		/*
		 * This method is created to return the Audit Item to be displayed in the
		 * context with the Alert Template Information
		 */
		/**
		 * Submission of Alert.
		 *
		 * @param data org.apache.turbine.util.RunData
		 * @return org.apache.ecs.ElementContainer
		 * @throws GTPException 
		 */
		
}
