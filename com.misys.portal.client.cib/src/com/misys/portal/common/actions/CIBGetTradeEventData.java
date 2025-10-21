package com.misys.portal.common.actions;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.ecs.html.A;
import org.apache.ecs.html.IMG;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.apache.turbine.util.uri.TurbineURI;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.calendar.portlets.TradeEventsPortlet;
import com.misys.portal.cib.calendar.portlets.CIBTradeEventsPortlet;
import com.misys.portal.common.ajax.actions.AjaxAction;
import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.core.util.EngineContext;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.rundata.GTPRunData;

/**
 * Get the content required to load the corresponding events grid
 **/
public class CIBGetTradeEventData extends GetTradeEventData
{

	private static final Logger LOG = LoggerFactory.getLogger(GetTradeEventData.class);

	private static final String NULL = "null";

	/**
	 * Initial method on AJAX call
	 */
	@Override
	public void doPerform(RunData data) throws GTPException
	{
		ParameterParser params = data.getParameters();
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE);
		String jsonString = "";
		if ("pending".equals(option))
		{
			jsonString = getPending(data, params);
		}
		if ("recentNotification".equals(option))
		{
			jsonString = getRecentNotification(data, params);
		}
		try
		{
			data.getTemplateInfo()
					.setTemp(
							TechnicalResourceProvider.XML_HTTP_REQUEST_RESPONSE,
								jsonString.getBytes("UTF-8"));
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
	}

	/**
	 * Method to get the pending transactions and format it to json
	 *
	 * @return {@link String} - in JSON format.
	 */
	protected String getPending(RunData data, ParameterParser params) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		user.getCompanyId();
		String language = user.getLanguage();
		int max_entries = params.getInt("max_entries");
		JSONObject jsonParentObject = new JSONObject();
		try
		{
			jsonParentObject.put("identifier", "REFERENCEID");
			jsonParentObject.put("label", "REFERENCEID");
			JSONArray jsonParentArray = new JSONArray();
			// retrieve pending transactions from DB
			CIBTradeEventsPortlet tradeEventsPortlet = new CIBTradeEventsPortlet();
			List pendingTransactionList = tradeEventsPortlet.queryPendingTransactions(data, max_entries);
			// If the result is not null
			if (pendingTransactionList != null)
			{
				// Iterate the ArrayList for each pending transaction
				Iterator iterator = pendingTransactionList.iterator();
				while (iterator.hasNext())
				{
					List eachPendingTransaction = (ArrayList) iterator.next();
					String referenceId = eachPendingTransaction.get(1).toString();
					String tnxId = eachPendingTransaction.get(4).toString();
					String tnx_type_code = eachPendingTransaction.get(3).toString();
					String product_code = eachPendingTransaction.get(2).toString();
					String sub_product_code = (String) eachPendingTransaction.get(10);
					String sub_tnx_type_code = (String) eachPendingTransaction.get(11);
					String tnxStatCode = eachPendingTransaction.get(6).toString();
					String subTnxStatCode;
					if ((eachPendingTransaction.get(12) != null) &&(!eachPendingTransaction.get(12).toString().isEmpty()))
					{
						subTnxStatCode = eachPendingTransaction.get(12).toString();
					}
					else
					{
						subTnxStatCode = "";
					}
					Timestamp inpDttm = (Timestamp) eachPendingTransaction.get(5);
					String tnx_cur_code = (eachPendingTransaction.get(7) != null)
							? eachPendingTransaction.get(7).toString()
							: "";
					String tnx_amt = ConvertTools.bigDecimalToAmountString(
							(BigDecimal) eachPendingTransaction.get(8),
								tnx_cur_code,
								language);
					String currentMode = BusinessCodes.N004_UNCONTROLLED.equals(tnxStatCode)
							? BindingCodesResourceProvider.MODE_UNSIGNED
							: BindingCodesResourceProvider.MODE_DRAFT;
					// build anchors making use of Subproduct code also in identifying the screen to take
					// care of SE can be used with other Products
					String screen = Utils.getScreenName(product_code, sub_product_code, tnxStatCode);
					String parentReferenceId = null;
					if (eachPendingTransaction.get(12) != null)
					{
						parentReferenceId = eachPendingTransaction.get(12).toString();
					}
					// MPS-25557: For Financing Request, the mode also matters for the option code
					RequestParametersSet referenceSet = (new RequestParametersSet()).add(
							new RequestParameter(TechnicalResourceProvider.REFERENCE_ID, referenceId))
							.add(new RequestParameter(TechnicalResourceProvider.TRANSACTION_ID, tnxId))
							.add(
									new RequestParameter(TechnicalResourceProvider.TRANSACTION_TYPE_CODE,
											tnx_type_code))
							.add(new RequestParameter(TechnicalResourceProvider.MODE_CODE, currentMode))
							.add(
									new RequestParameter(TechnicalResourceProvider.PARENT_REFERENCE_ID,
											parentReferenceId))
							.add(
									new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE,
											product_code));
					String option = Utils.getOptionValueForSubProductCode(
							product_code,
								sub_product_code,
								currentMode);
					if (NULL.equals(option))
					{
						option = Utils.getOptionValueForSubTnxTypeCode(
								product_code,
									sub_tnx_type_code,
									currentMode);
						referenceSet.add(
								new RequestParameter(TechnicalResourceProvider.OPTION_CODE, option));
					}
					else
					{
						referenceSet.add(
								new RequestParameter(TechnicalResourceProvider.OPTION_CODE, option));
					}
					String save_perm = "";
					String permissionValue = "";
					if (StringUtils.isNotBlank(product_code))
					{
						if (StringUtils.isNotBlank(sub_product_code)
								&& StringUtils.isNotBlank(tnx_type_code))
						{
							permissionValue = product_code.toLowerCase()
									+ "_"
										+ sub_product_code.toLowerCase()
										+ "_"
										+ tnx_type_code.toLowerCase()
										+ "_save";
							save_perm = PermissionsResourceProvider
									.getPermissionResource(permissionValue.toUpperCase());
						}
						if (StringUtils.isBlank(save_perm)
								&& StringUtils.isNotBlank(sub_product_code)
									&& StringUtils.isBlank(tnx_type_code))
						{
							permissionValue = product_code.toLowerCase()
									+ "_"
										+ sub_product_code.toLowerCase()
										+ "_save";
							save_perm = PermissionsResourceProvider
									.getPermissionResource(permissionValue.toUpperCase());
						}
						else if (StringUtils.isBlank(save_perm)
								&& StringUtils.isBlank(sub_product_code)
									&& StringUtils.isNotBlank(tnx_type_code))
						{
							permissionValue = product_code.toLowerCase()
									+ "_"
										+ tnx_type_code.toLowerCase()
										+ "_save";
							save_perm = PermissionsResourceProvider
									.getPermissionResource(permissionValue.toUpperCase());
						}
						if (StringUtils.isBlank(save_perm))
						{
							save_perm = product_code.toLowerCase() + "_save";
						}
					}
					boolean isBankUser = GTPSecurity.isBank(data);
					boolean userPermission = true;
					if (StringUtils.isNotBlank(save_perm) && !isBankUser)
					{
						userPermission = GTPSecurityCheck.hasPermission(
								((GTPRunData) data).getUserAcl(),
									save_perm,
									((GTPUser) data.getUser()).getEntities());
					}
					JSONObject jsonObj = new JSONObject();
					if (userPermission)
					{
						if(DefaultResourceProvider.isSwift2019Enabled() && DefaultResourceProvider.SWIFT_2019_PRODUCTS.contains(product_code) 
								&& ! (DefaultResourceProvider.ANGULAR_HOMEPAGE && !DefaultResourceProvider.ENABLE_UXADDON) )
					{
							TurbineURI uri = new TurbineURI(EngineContext.getServerData());
							if(BusinessCodes.N002_AMEND.equals(tnx_type_code) && sub_tnx_type_code != null && StringUtils.isNotEmpty(sub_tnx_type_code))
							{
								referenceSet.add(
										new RequestParameter(TechnicalResourceProvider.SUB_TRANSACTION_TYPE_CODE, sub_tnx_type_code));
							}
							RequestParameter requestParameter = null;
							Iterator paramsIterator = referenceSet.iterator();
							screen = Utils.getScreenName(product_code, "");
							uri.setScreen(screen);
							while (paramsIterator.hasNext()){
								requestParameter = (RequestParameter) paramsIterator.next();
								if(!NULL.equals(requestParameter.getValue()) && requestParameter.getValue() != null && StringUtils.isNotEmpty(requestParameter.getValue()))
								{
									uri.addQueryData(requestParameter.getName(), requestParameter.getValue());
								}
							}
							jsonObj.put("REFERENCEID", "<a href='" + uri +"'>"+referenceId+"<a>");
						}
						else
						{
							A anchorReference = AnchorBuilder.newPOSTAnchor(referenceId, screen, referenceSet);
							jsonObj.put("REFERENCEID", anchorReference);
						}
					}
					else
					{
						jsonObj.put("REFERENCEID", referenceId);
					}
					if (BusinessCodes.N001_LN.equals(product_code))
					{
						String LocalisedValue = "";
						if (BusinessCodes.N002_AMEND.equals(tnx_type_code))
						{
							LocalisedValue = Localization
									.getGTPString(language, "LISTDEF_PRODUCT_TYPE_INCREASE");
							jsonObj.put("TYPE", LocalisedValue);
						}
						else if (BusinessCodes.N002_INQUIRE.equals(tnx_type_code)
								&& BusinessCodes.N003_PAYMENT.equals(sub_tnx_type_code))
						{
							LocalisedValue = Localization
									.getGTPString(language, "LISTDEF_PRODUCT_TYPE_PAYMENT");
							jsonObj.put("TYPE", LocalisedValue);
						}
						else if (BusinessCodes.N002_NEW.equals(tnx_type_code)
								&& BusinessCodes.N003_REQUEST_FOR_REPRICING.equals(sub_tnx_type_code))
						{
							jsonObj.put(
									"TYPE",
										Localization.getDecode(language, "N002", tnx_type_code)
												.concat(" (")
												.concat(
														Localization.getDecode(
																language,
																	"N003",
																	sub_tnx_type_code))
												.concat(")"));
						}
						else
						{
							// Hidden,
							jsonObj.put("TYPE", Localization.getDecode(language, "N002", tnx_type_code));
						}
					}
					else
					{
						// not displayed Hidden,
						jsonObj.put("TYPE", Localization.getDecode(language, "N002", tnx_type_code));
						// not
						// displayed
					}
					// loan specific status values for borrower
					if ((BusinessCodes.N001_LN.equals(product_code))
							|| ((BusinessCodes.N001_BK.equals(product_code))
									&& (BusinessCodes.N047_BK_LOAN_REPRICING).equals(sub_product_code)))
					{
						String LocalisedValue = "";
						if ((BusinessCodes.N004_INCOMPLETE_BANK.equals(tnxStatCode))
								|| (BusinessCodes.N004_UNCONTROLLED_BANK.equals(tnxStatCode)))
						{
							LocalisedValue = Localization.getGTPString(
									language,
										"STATUS_CODE_LOAN_WAITING_FOR_APPROVAL_IN_MIDDLEOFFICE_IN_PORTAL");
							jsonObj.put("STATUS", LocalisedValue);
						}
						else if ((BusinessCodes.N015_DRAFT.equals(subTnxStatCode)
								&& ((BusinessCodes.N004_INCOMPLETE.equals(tnxStatCode))
										|| (BusinessCodes.N004_UNCONTROLLED).equals(tnxStatCode))))
						{
							LocalisedValue = Localization
									.getGTPString(language, "STATUS_CODE_LOAN_INCOMPLETE_IN_PORTAL");
							jsonObj.put("STATUS", LocalisedValue);
						}
						else if ((BusinessCodes.N004_CONTROLLED.equals(tnxStatCode)
								&& ((BusinessCodes.N015_IN_PROCESS.equals(subTnxStatCode))
										|| (BusinessCodes.N015_STOPOVER).equals(subTnxStatCode))))
						{
							LocalisedValue = Localization.getGTPString(
									language,
										"STATUS_CODE_LOAN_WAITING_FOR_APPROVAL_IN_MIDDLEOFFICE_IN_PORTAL");
							jsonObj.put("STATUS", LocalisedValue);
						}
						else if ((BusinessCodes.N015_RETURNED.equals(subTnxStatCode)
								&& ((BusinessCodes.N004_INCOMPLETE.equals(tnxStatCode))
										|| (BusinessCodes.N004_UNCONTROLLED).equals(tnxStatCode))))
						{
							LocalisedValue = Localization
									.getGTPString(language, "STATUS_CODE_LOAN_INCOMPLETE_IN_PORTAL");
							jsonObj.put("STATUS", LocalisedValue);
						}
						else if ((("").equals(subTnxStatCode)
								&& ((BusinessCodes.N004_INCOMPLETE.equals(tnxStatCode))
										|| (BusinessCodes.N004_UNCONTROLLED).equals(tnxStatCode))))
						{
							LocalisedValue = Localization
									.getGTPString(language, "STATUS_CODE_LOAN_INCOMPLETE_IN_PORTAL");
							jsonObj.put("STATUS", LocalisedValue);
						}
						else if ((BusinessCodes.N004_UNCONTROLLED.equals(tnxStatCode))
								&& (BusinessCodes.N015_PENDING_AUTHORISE.equals(subTnxStatCode)|| BusinessCodes.N015_PENDING_SEND.equals(subTnxStatCode)))
						{
							LocalisedValue = Localization.getGTPString(
									language,
										"STATUS_CODE_LOAN_WAITING_FOR_APPROVAL_IN_PORTAL");
							jsonObj.put("STATUS", LocalisedValue);
						}
						else
						{
							jsonObj.put("STATUS", Localization.getDecode(language, "N004", tnxStatCode));
						}
					}
					else
					{
						jsonObj.put("STATUS", Localization.getDecode(language, "N004", tnxStatCode));
					}
					jsonObj.put("CURRENCY", SecurityUtils.encodeHTML(tnx_cur_code));
					jsonObj.put("AMOUNT", tnx_amt);
					jsonObj.put("DATE", inpDttm == null ? "" : ConvertTools.normalizeXML(inpDttm, data));
					jsonParentArray.put(jsonObj);
				}
			}
			jsonParentObject.put("items", jsonParentArray);
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		return jsonParentObject.toString();
	}

	/**
	 * Method to get the Recent transactions notification and format it to JSON.
	 *
	 * @return {@link String} - in JSON format
	 */
	protected String getRecentNotification(RunData data, ParameterParser params) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		user.getCompanyId();
		String language = user.getLanguage();
		int max_entries = params.getInt("max_entries");
		JSONObject jsonParentObject = new JSONObject();
		try
		{
			jsonParentObject.put("identifier", "HIDDENID");
			jsonParentObject.put("label", "HIDDENID");
			JSONArray jsonParentArray = new JSONArray();
			int record = 0;
			TradeEventsPortlet tradeEventsPortlet = new TradeEventsPortlet();
			List recentNotificationList = tradeEventsPortlet.queryRecentNotifications(data, max_entries);
			
			if (recentNotificationList != null)
			{
				Iterator iterator = recentNotificationList.iterator();
				while (iterator.hasNext())
				{
					record++;
					List eachRecentNotification = (ArrayList) iterator.next();
					String referenceId = (String) eachRecentNotification.get(1);
					String boReferenceId = SecurityUtils.encodeHTML((String) eachRecentNotification.get(2));
					String tnxTypeCode = (String) eachRecentNotification.get(3);
					String productCode = (String) eachRecentNotification.get(5);
					String subProductCode = (String) eachRecentNotification.get(8);
					String subTnxTypeCode = (String) eachRecentNotification.get(9);
					Timestamp releaseDttm = (Timestamp) eachRecentNotification.get(7);
					String prodStatCode = (String) eachRecentNotification.get(4);					
					// making use of Subproduct code also in identifying the screen to take care of SE
					// can be used with other Products
					String screen = Utils.getScreenName(productCode, subProductCode);
					LOG.debug("The Screen Name is : " + screen);
					RequestParametersSet referenceSet = (new RequestParametersSet()).add(
							new RequestParameter(TechnicalResourceProvider.REFERENCE_ID, referenceId))
							.add(
									new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
											BindingCodesResourceProvider.OPTION_HISTORY))
							.add(
									new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE,
											productCode))
							.add(
									new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
											BindingCodesResourceProvider.OPERATION_LIST_INQUIRY))
											
							.add(new RequestParameter(TechnicalResourceProvider.REF_ID, referenceId))
							.add(
							new RequestParameter(TechnicalResourceProvider.SUB_PRODUCT_CODE,
									subProductCode));
					/*
					 * Adding subproductcode in request parameters for Bulk Repayment IP/IN and Bulk
					 * Financing IN/IP to open History View from Home Notification
					 */
					if (productCode.equals(BusinessCodes.N001_BK)
							&& (subProductCode.equals(BusinessCodes.N047_IP_BULK_REPAYMENT)
									|| subProductCode.equals(BusinessCodes.N047_IN_BULK_REPAYMENT)
										|| subProductCode.equals(BusinessCodes.N047_IP_BULK_FINANCING)
										|| subProductCode
												.equals(BusinessCodes.N047_IN_BULK_FINANCING)))
					{
						referenceSet.add(
								new RequestParameter(TechnicalResourceProvider.SUB_PRODUCT_CODE,
										subProductCode));
					}
					// images and alt texts
					IMG redTick = new IMG(ImageResourceProvider.getImage("REDTICK"))
							.setAlt(Localization.getGTPString(language, "XSL_PRODSTATCODE_01_REJECTED"));
					IMG greentick = new IMG(ImageResourceProvider.getImage("GREENTICK"))
							.setAlt(Localization.getGTPString(language, "XSL_PRODSTATCODE_APPROVED"));
					IMG questionMark = new IMG(ImageResourceProvider.getImage("QUESTIONMARK")).setAlt(
							Localization.getGTPString(language, "XSL_PRODSTATCODE_18_INPROGRESS"));
					IMG questionMarkProvisional = new IMG(ImageResourceProvider.getImage("QUESTIONMARK"))
							.setAlt(
									Localization
											.getGTPString(language, "XSL_PRODSTATCODE_98_PROVISIONAL"));
					
					boolean isIUProvisional = BusinessCodes.N005_PROVISIONAL.equals(prodStatCode) 
							|| (DefaultResourceProvider.isSwift2019Enabled() && BusinessCodes.N001_BG.equals(productCode) &&
									 (BusinessCodes.N005_WORDING_UNDER_REVIEW.equals(prodStatCode) || BusinessCodes.N005_FINAL_WORDING.equals(prodStatCode)));

					// Build status image
					IMG img;
					/*
					 * Add Rejected Status 
					 */
					if (BusinessCodes.N005_REJECTED.equals(prodStatCode) || 
							BusinessCodes.N005_LAST_RECURRING_TRANSFER_REJECTED.equals(prodStatCode) ||  
							BusinessCodes.N005_PRODUCT_REJECTED.equals(prodStatCode)|| 
							BusinessCodes.N005_INVOICE_REJECTED.equals(prodStatCode)|| 
							BusinessCodes.N005_POSTDATED_REJECTED.equals(prodStatCode)|| 
							BusinessCodes.N005_RECURRING_NOT_LAST_TRANSFER_REJECTED.equals(prodStatCode)|| 
							BusinessCodes.N005_CLAIM_REJECTED.equals(prodStatCode)|| 
							BusinessCodes.N005_BUSINESS_REJECTED.equals(prodStatCode)|| 
							BusinessCodes.N005_INVALID_CLAIM_REJECTED.equals(prodStatCode))
					{
						img = redTick;
					}
					else if (BusinessCodes.N005_INPROGRESS.equals(prodStatCode)|| 
							BusinessCodes.N005_POSTDATED_RECURRING_INPROGRESS.equals(prodStatCode)|| 
							BusinessCodes.N005_CLAIM_IN_PROGRESS.equals(prodStatCode))
					{
						img = questionMark;
					}
					else if (isIUProvisional)
					{
						img = questionMarkProvisional;
					}
					else
					{
						img = greentick;
					}
					JSONObject jsonObj = new JSONObject();
					if(DefaultResourceProvider.isSwift2019Enabled() && DefaultResourceProvider.SWIFT_2019_PRODUCTS.contains(productCode) 
							&& ! (DefaultResourceProvider.ANGULAR_HOMEPAGE && !DefaultResourceProvider.ENABLE_UXADDON))
					{
						TurbineURI uri = new TurbineURI(EngineContext.getServerData());
						RequestParameter requestParameter = null;
						Iterator paramsIterator = referenceSet.iterator();
						screen = Utils.getScreenName(productCode, "");
						uri.setScreen(screen);
						while (paramsIterator.hasNext()){
							requestParameter = (RequestParameter) paramsIterator.next();
							if(!NULL.equals(requestParameter.getValue()) && requestParameter.getValue() != null && StringUtils.isNotEmpty(requestParameter.getValue())
									&& !TechnicalResourceProvider.SUB_PRODUCT_CODE.equals(requestParameter.getName()))
							{
								uri.addQueryData(requestParameter.getName(), requestParameter.getValue());
							}
						}
						jsonObj.put("REFERENCEID", "<a href='" + uri +"'>"+referenceId+"<a>");
					}
					else
					{
						A anchorReference = AnchorBuilder.newPOSTAnchor(referenceId, screen, referenceSet);
						jsonObj.put("REFERENCEID", anchorReference);
					}
					jsonObj.put("BO_REFERENCEID", boReferenceId != null ? boReferenceId : "");
					if (BusinessCodes.N001_LN.equals(productCode))
					{
						if (BusinessCodes.N002_AMEND.equals(tnxTypeCode))
						{
							tnxTypeCode = Localization
									.getGTPString(language, "LISTDEF_PRODUCT_TYPE_INCREASE");
							jsonObj.put("TYPE", tnxTypeCode);
						}
						else if (BusinessCodes.N002_INQUIRE.equals(tnxTypeCode)
								&& BusinessCodes.N003_PAYMENT.equals(subTnxTypeCode))
						{
							tnxTypeCode = Localization
									.getGTPString(language, "LISTDEF_PRODUCT_TYPE_PAYMENT");
							jsonObj.put("TYPE", tnxTypeCode);
						}
						else if (BusinessCodes.N002_NEW.equals(tnxTypeCode)
								&& BusinessCodes.N003_REQUEST_FOR_REPRICING.equals(subTnxTypeCode))
						{
							jsonObj.put(
									"TYPE",
										Localization.getDecode(language, "N002", tnxTypeCode)
												.concat(" (")
												.concat(
														Localization.getDecode(
																language,
																	"N003",
																	subTnxTypeCode))
												.concat(")"));
						}
						else
						{
							// Hidden,
							jsonObj.put("TYPE", Localization.getDecode(language, "N002", tnxTypeCode));
						}
					}
					else
					{
						// not displayed Hidden,
						jsonObj.put("TYPE", Localization.getDecode(language, "N002", tnxTypeCode));
						// not
						// displayed
					}
					jsonObj.put(
							"DATE",
								releaseDttm == null ? ""
										: ConvertTools.normalizeXML(releaseDttm, data));
					jsonObj.put("STATUS", img);
					jsonObj.put("HIDDENID", referenceId + record);
					jsonParentArray.put(jsonObj);
				}
			}
			jsonParentObject.put("items", jsonParentArray);
		}
		catch (Exception e)
		{
			throw new GTPException(e.getMessage(), e);
		}
		return jsonParentObject.toString();
	}
}
