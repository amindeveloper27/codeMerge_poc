package com.misys.portal.product.util;

import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.Timestamp;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang.StringEscapeUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.Div;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Option;
import org.apache.ecs.html.Script;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.services.upload.TurbineUpload;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.finastra.fcc.security.MaskingUtils;
import com.finastra.openapi.common.OpenAPIUtil;
import com.misys.portal.common.bulk.field.BulkFieldFactory;
import com.misys.portal.common.bulk.field.XMLTextField;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.DefaultResourceProvider;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.PermissionsResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.security.GTPSecurityCheck;
import com.misys.portal.common.services.Audit;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.AuthorisationUtils;
import com.misys.portal.common.tools.CollaborationUtils;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.ParameterData;
import com.misys.portal.common.tools.ParameterKey;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.DojoUtils;
import com.misys.portal.common.widgets.FormFieldRow;
import com.misys.portal.common.widgets.dijit.form.FilteringSelect;
import com.misys.portal.common.xmltools.FOTools;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.product.common.Bank;
import com.misys.portal.product.common.Narrative;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPCompany;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.security.crypto.CryptoUtility;
import com.misys.portal.security.util.GTPAccessControlList;
import com.misys.portal.services.resources.PortalResources;
import com.misys.portal.services.rundata.GTPRunData;
import com.misys.portal.tsu.common.MasterTSUMessageFile;
import com.misys.portal.tsu.common.TSUMessageFile;
import com.misys.portal.webservices.apis.config.RestAPIConstants;

public class ProductTool
{

	private static final Logger LOG = LoggerFactory.getLogger(ProductTool.class);
	private static final String ORIGINAL_XML = "original_xml";

	/**
	 * Returns a JSON representation of the businessArea, Product, Subproduct tree.
	 *
	 * @param data the current runData
	 * @param acl An alternative ACL list (if the the product list should be built with the permissions
	 *            of another customer)
	 * @param isCompany indicates if should use the company permissions to build the list (as opposed to
	 *            user permissions)
	 * @param companyType represents whether the authorisation is being added for customer or
	 *            bank/bankgroup
	 * @return
	 * @throws JSONException
	 */
	public static JSONArray availableProductsListAsJSON(RunData data, GTPAccessControlList acl,
			boolean isCompany, String companyType) throws JSONException
	{
		GTPUser user = (GTPUser) data.getUser();
		GTPAccessControlList internalACL;
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		if (acl == null)
		{
			internalACL = isCompany ? ((GTPRunData) data).getCompanyAcl()
					: ((GTPRunData) data).getUserAcl();
		}
		else
		{
			internalACL = acl;
		}
		boolean isCustomer = GTPSecurity.isCustomer(data);
		boolean isBank = GTPSecurity.isBank(data);
		String permission;
		String subproductPermission;
		// Add all the available products for the StyleSheet
		List<String> allProducts = ProductFactory.getAvailableProductsList();
		JSONArray availableProductsArray = new JSONArray();
		GTPCompany customerCompany = null;
		String companyName = data.getParameters().getString(TechnicalResourceProvider.COMPANY);
		JSONObject productJSON = null;
		if (isBank
				&& BindingCodesResourceProvider.OPTION_CUSTOMER_AUTHORISATION_MAINTENANCE_MC
						.equals(option)
					&& StringUtils.isNotBlank(companyName))
		{
			try
			{
				customerCompany = GTPSecurity.getCompany(companyName);
				if (GTPSecurityCheck.hasCompanyProductPermission(customerCompany, BusinessCodes.N001_LN))
				{
					productJSON = new JSONObject();
					productJSON.put("product_code", BusinessCodes.N001_LN);
					productJSON.put(
							"label",
								Localization
										.getDecode(user.getLanguage(), "N001", BusinessCodes.N001_LN));
					availableProductsArray.put(productJSON);
				}
			}
			catch (GTPException e)
			{
				LOG.warn("Error while fetching the Company", e);
			}
		}
		for (String productCode : allProducts)
		{
			permission = GTPSecurityCheck.getProductPermission(productCode, isCustomer);
			if (internalACL.hasPermission(permission, PermissionsResourceProvider.GTP_DEFAULT_GROUP)
					&& (!(BusinessCodes.N001_FX.equals(productCode) && isBank)
							|| BindingCodesResourceProvider.OPTION_CUSTOMER_AUTHORISATION_MAINTENANCE_MC
									.equals(option)))
			{
				productJSON = new JSONObject();
				productJSON.put("product_code", productCode);
				productJSON
						.put("label", Localization.getDecode(user.getLanguage(), "N001", productCode));
				JSONArray subProductArray = new JSONArray();
				List<String> subProducts = ProductFactory.getSubProductCode(productCode);
				for (String subProductCode : subProducts)
				{
					JSONObject subProductObject;
					if ((!(BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL.equals(subProductCode)
							&& isBank)
							&& !(BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL.equals(subProductCode)
									&& isBank)
								&& !(BusinessCodes.N047_TREASURY_TERM_DEPOSIT.equals(subProductCode)
										&& isBank))
							|| BindingCodesResourceProvider.OPTION_CUSTOMER_AUTHORISATION_MAINTENANCE_MC
									.equals(option))
					{
						subproductPermission = GTPSecurityCheck
								.getProductPermission(productCode, subProductCode, isCustomer);
						if (internalACL.hasPermission(subproductPermission)
								&& GTPSecurityCheck.hasProductPermission(
										internalACL,
											isCustomer ? BusinessCodes.N051_CUSTOMER
													: BusinessCodes.N051_BANK,
											productCode,
											subProductCode,
											PermissionsResourceProvider.GTP_DEFAULT_GROUP))
						{
							subProductObject = new JSONObject();
							subProductObject.put("sub_product_code", subProductCode);
							subProductObject.put(
									"label",
										Localization
												.getDecode(user.getLanguage(), "N047", subProductCode));
							subProductArray.put(subProductObject);
						}
					}
				}
				if (subProductArray.length() > 0)
				{
					productJSON.put("sub_product_array", subProductArray);
				}
				availableProductsArray.put(productJSON);
			}
		}
		return availableProductsArray;
	}

	/**
	 * Returns a hierarchical XML representation of the businessArea, Product, Subproduct tree.
	 * 
	 * @param data the current runData
	 * @param acl An alternative ACL list (if the the product list should be built with the permissions
	 *            of another customer)
	 * @param isCompany indicates if should use the company permissions to build the list (as opposed to
	 *            user permissions)
	 * @param companyType represents whether the authorisation is being added for customer or
	 *            bank/bankgroup
	 * @return
	 */
	public static String availableProductsListAsXML(RunData data, GTPAccessControlList acl,
			boolean isCompany, String companyType)
	{
		GTPAccessControlList internalACL;
		String option = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		if (acl == null)
		{
			internalACL = isCompany ? ((GTPRunData) data).getCompanyAcl()
					: ((GTPRunData) data).getUserAcl();
		}
		else
		{
			internalACL = acl;
		}
		boolean isCustomer = GTPSecurity.isCustomer(data);
		boolean isBank = GTPSecurity.isBank(data);
		String subproductPermission;

		// Add all the available products for the StyleSheet
		StringBuilder availableProducts = new StringBuilder();
		List<String> allProducts = ProductFactory.getAvailableProductsList();
		if(DefaultResourceProvider.CASH_UNIFICATION)
		{
			for(int i=0; i < allProducts.size(); i++)
			{
				if(BusinessCodes.N001_TD.equals(allProducts.get(i)))
				{
					allProducts.remove(i);
				}
			}
		}
		availableProducts.append("<products><product><product_code>ALL</product_code></product>");

		// MPS-32074 : Customer Maintenance-Authorisation should get for Loan product
		GTPCompany customerCompany = null;
		String companyName = data.getParameters().getString(TechnicalResourceProvider.COMPANY);
		if (isBank
				&& BindingCodesResourceProvider.OPTION_CUSTOMER_AUTHORISATION_MAINTENANCE_MC
						.equals(option)
					&& StringUtils.isNotBlank(companyName)
					&& !allProducts.contains(BusinessCodes.N001_LN))
		{
			try
			{
				customerCompany = GTPSecurity.getCompany(companyName);
				if (GTPSecurityCheck.hasCompanyProductPermission(customerCompany, BusinessCodes.N001_LN))
				{
					availableProducts.append("<product><product_code>")
							.append(BusinessCodes.N001_LN)
							.append("</product_code></product>");
				}
			}
			catch (GTPException e)
			{
				LOG.warn("Error while fetching the Company", e);
			}
		}
		for (String productCode : allProducts)
		{
			boolean hasPermission = GTPSecurityCheck.hasProductPermission(internalACL, companyType, productCode, null,PermissionsResourceProvider.GTP_DEFAULT_GROUP);
			if (hasPermission && (!(BusinessCodes.N001_FX.equals(productCode) && isBank)
							|| BindingCodesResourceProvider.OPTION_CUSTOMER_AUTHORISATION_MAINTENANCE_MC
									.equals(option)))			
			{
				availableProducts.append("<product>");
				availableProducts.append("<product_code>");
				availableProducts.append(productCode);
				availableProducts.append("</product_code>");
				List<String> subProducts = ProductFactory.getSubProductCode(productCode);
				for (String subProductCode : subProducts)
				{
					if ((!(BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL.equals(subProductCode) && isBank)
							&& !(BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL.equals(subProductCode) && isBank) && !(BusinessCodes.N047_TREASURY_TERM_DEPOSIT.equals(subProductCode) && isBank)
							&& !(BusinessCodes.N047_CTCHP.equals(subProductCode)) && !(BusinessCodes.N047_BKUPL.equals(subProductCode) && isBank)
							&& !(BusinessCodes.N047_ULOAD.equals(subProductCode) && isBank)) 
							&& !DefaultResourceProvider.CASH_UNIFICATION
							|| BindingCodesResourceProvider.OPTION_CUSTOMER_AUTHORISATION_MAINTENANCE_MC.equals(option))
					{
						subproductPermission = GTPSecurityCheck
								.getProductPermission(productCode, subProductCode, isCustomer);
						if (internalACL.hasPermission(subproductPermission)
								&& GTPSecurityCheck.hasProductPermission(
										internalACL,
											isCustomer ? BusinessCodes.N051_CUSTOMER
													: BusinessCodes.N051_BANK,
											productCode,
											subProductCode,
											PermissionsResourceProvider.GTP_DEFAULT_GROUP))
						{
							availableProducts.append("<sub_product_code>");
							availableProducts.append(subProductCode);
							availableProducts.append("</sub_product_code>");
						}
					}
					else if(Utils.isCashUnificationEnabled(productCode, subProductCode) && DefaultResourceProvider.CASH_UNIFICATION)
					{
							subproductPermission = GTPSecurityCheck
									.getProductPermission(productCode, subProductCode, isCustomer);
							if (internalACL.hasPermission(subproductPermission)
									&& GTPSecurityCheck.hasProductPermission(
											internalACL,
												isCustomer ? BusinessCodes.N051_CUSTOMER
														: BusinessCodes.N051_BANK,
												productCode,
												subProductCode,
												PermissionsResourceProvider.GTP_DEFAULT_GROUP))
							{
								availableProducts.append("<sub_product_code>");
								availableProducts.append(subProductCode);
								availableProducts.append("</sub_product_code>");
							}
					}
				}
				// If the authorisation is being added for customer then only add the information related
				// to tnx_type_code and sub_tnx_type_code otherwise not applicable
				if (StringUtils.isNotEmpty(companyType)
						&& BusinessCodes.N010_CUSTOMER.equals(companyType))
				{
					// Retrieving the Sub Transaction Type Codes from Configuration
					Map<String, List<String>> subTnxTypes = AuthorisationUtils
							.getSubTnxTypeCodes(productCode);
					if (!subTnxTypes.isEmpty())
					{
						availableProducts.append("<tnx_type>");
						for (Entry<String, List<String>> typeCodeSubTnxTypes : subTnxTypes.entrySet())
						{
							availableProducts.append("<tnx_type_code>");
							availableProducts.append(typeCodeSubTnxTypes.getKey());
							availableProducts.append("</tnx_type_code>");
							List<String> subTnxTypesList = typeCodeSubTnxTypes.getValue();
							for (String subTnxType : subTnxTypesList)
							{
								availableProducts.append("<sub_tnx_type_code>");
								availableProducts.append(subTnxType);
								availableProducts.append("</sub_tnx_type_code>");
							}
						}
						availableProducts.append("</tnx_type>");
					}
				}
				availableProducts.append("</product>");
			}
		}
		availableProducts.append("</products>");
		return availableProducts.toString();
	}

	public static Narrative getFreeFormatText(String xmlString, TransactionProductFile theFile)
	{
		String freeFormatText = Utils.extractXmlTagValue(xmlString, "free_format_text");
		if (StringUtils.isNotEmpty(freeFormatText))
		{
			LOG.info("Set Values of Free Format Comment");
			Narrative freeFormatComment = new Narrative();
			freeFormatComment.getBrch_code().setValue(theFile.getBrch_code().getValue());
			freeFormatComment.getCompany_id().setValue(theFile.getCompany_id().getValue());
			freeFormatComment.getRef_id().setValue(theFile.getRef_id().getValue());
			freeFormatComment.getTnx_id().setValue(theFile.getTnx_id().getValue());
			freeFormatComment.getType_code().setValue(BusinessCodes.N009_NARRATIVE_FREE_FORMAT_TEXT);
			freeFormatComment.getText().setValue(freeFormatText);
			return freeFormatComment;
		}
		return null;
	}

	public static Narrative getReturnComments(String xmlString, TransactionProductFile theFile)
	{
		String returnComments = Utils
				.extractXmlTagValue(xmlString, TechnicalResourceProvider.RETURN_COMMENTS);
		if (StringUtils.isNotEmpty(returnComments))
		{
			Narrative retCom = new Narrative();
			retCom.getBrch_code().setValue(theFile.getBrch_code().getValue());
			retCom.getCompany_id().setValue(theFile.getCompany_id().getValue());
			retCom.getRef_id().setValue(theFile.getRef_id().getValue());
			retCom.getTnx_id().setValue(theFile.getTnx_id().getValue());
			retCom.getType_code().setValue(BusinessCodes.N009_NARRATIVE_RETURN_COMMENTS);
			retCom.getText().setValue(StringEscapeUtils.unescapeHtml((ConvertTools.formatReturnComments(returnComments))));
			return retCom;
		}
		return null;
	}

	/**
	 * Method to construct a server message
	 * 
	 * @param id
	 * @param message
	 * @return ElementContainer
	 */
	public static ElementContainer getServerMessage(String id, String message)
	{
		ElementContainer serverMessage = new ElementContainer();
		Div div = new Div();
		div.setID(id);
		div.setClass("serverMessage");
		div.addElement(message);
		A anchorClose = new A();
		anchorClose.setOnClick("misys.animate('fadeOut'," + id + ");");
		IMG closeImage = new IMG(ImageResourceProvider.getImage("CLOSE_BUTTON_HOVER")).setBorder(0);
		anchorClose.addElement(closeImage);
		Div crossDiv = new Div();
		crossDiv.setStyle("float:right;");
		crossDiv.addElement(anchorClose);
		div.addElement(crossDiv);
		serverMessage.addElement(div);
		return serverMessage;
	}

	/**
	 * @param theFile
	 * @param data
	 * @param stylesheetURL
	 * @return
	 * @throws GTPException
	 */
	public static ElementContainer parseToECS(ProductFile theFile, RunData data, String stylesheetURL)
			throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		Map dic = new HashMap();
		try
		{
			BigDecimal maxSize = new BigDecimal(TurbineUpload.getSizeMax())
					.divide(new BigDecimal("1048576"), 2, BigDecimal.ROUND_HALF_UP);
			Object[] args =
			{ maxSize };
			String aMessage = MessageFormat.format(
					Localization.getGTPString(
					((GTPUser) data.getUser()).getLanguage(),
								"XSL_INSTRUCTIONS_WARNING_SIZE_UPLOAD"),
						args);
			dic.put("maxUploadSizeMessage", aMessage);

			String productCode = theFile.getProduct().getProduct_code().getStringValue();
			String subProductCode = theFile.getProduct().getSub_product_code() == null ? ""
					: theFile.getProduct().getSub_product_code().getStringValue();
			dic.put(
					"collaborationmode",
						CollaborationUtils
								.getProductCollaborationMode(data, productCode, subProductCode));
			SecurityUtils.populateDictionaryWithClientSideEncryptionKeys(
					data,
						dic,
						((GTPUser) data.getUser()).getLanguage());
			dic.put(
					TechnicalResourceProvider.IS_MULTIBANK,
						GTPSecurity.isGroupCustomer(user) ? BusinessCodes.N034_YES
								: BusinessCodes.N034_NO);
		}
		catch (Exception e)
		{
			LOG.warn("Unable to compute max upload size.", e);
		}
		return parseToECS(theFile, data, stylesheetURL, dic);
	}

	/**
	 * @param theFile
	 * @param data
	 * @param stylesheetURL
	 * @param dic
	 * @return
	 * @throws GTPException
	 */
	public static ElementContainer parseToECS(ProductFile theFile, RunData data, String stylesheetURL,
			Map dic) throws GTPException
	{
		if (stylesheetURL == null)
		{
			throw new GTPException(data, "parse to ECS, stylesheet is null");
		}

		try
		{
			// security token
			SecurityUtils.generateSecurityToken(theFile, data);

			dic.put("rundata", data);
			String option = data.getParameters().getString("option");
			option = option == null ? "" : option;
			dic.put("option", option);

			String productCode = theFile.getProduct_code().getStringValue();
			String subProductCode = StringUtils.isEmpty(theFile.getSub_product_code().getStringValue())
					? ""
					: theFile.getSub_product_code().getStringValue();

			// Special scenario 1: No collaboration in Reporting Popup Screen
			if (data.getParameters()
					.getString(TechnicalResourceProvider.SCREEN)
					.equals(TechnicalResourceProvider.REPORTING_POPUP_SCREEN))
			{
				dic.put("collaborationmode", CollaborationUtils.COLLABMODE_NONE);
			}
			// Special scenario 2: During Bulk initiation from scratch, collaboration is enabled
			// initially. Once the Bulk sub-product code is determined based on drop-down selections,
			// the collaboration window will be displayed / hidden based on config param
			else if (productCode.equals(BusinessCodes.N001_BK)
					&& TechnicalResourceProvider.SCRATCH.equals(option))
			{
				dic.put("collaborationmode", CollaborationUtils.COLLABMODE_USER);
			}
			else if (productCode.equals(BusinessCodes.N001_BG)  
					&&	DefaultResourceProvider.isSwift2019Enabled()
					&& (BindingCodesResourceProvider.OPTION_SCRATCH_GUARANTEE.equals(option) ||
						BindingCodesResourceProvider.OPTION_SCRATCH_STANDBY.equals(option)))
			{
				dic.put("iu_flag", "true");
			}
			else // Special scenario 2: During Bulk initiation from scratch, collaboration is enabled
				// initially. Once the Bulk sub-product code is determined based on drop-down
				// selections, the collaboration window will be displayed / hidden based on config
				// param Default scenario: Collaboration mode depends on config param
			{
				dic.put(
						"collaborationmode",
							CollaborationUtils
									.getProductCollaborationMode(data, productCode, subProductCode));
			}
			// E2EE of transaction data, hook for encryption parameters
			if (Crypto.isTransactionE2EEEnabled()) 
			{
				CryptoUtility.populateTransactionCryptoParams(data, dic);
			}
			dic.put("errorPopupMode", Utils.getErrorPopupDisplayMode(data, productCode, subProductCode));
			if (subProductCode.equals(BusinessCodes.N047_TRADE_INTERNAL_TRANSFER)
					|| subProductCode.equals(BusinessCodes.N047_TRADE_OUTGOING_TRANSFER))
			{
				dic.put(
						"orderingAccountReadOnly",
							JetspeedResources
									.getBoolean(JetspeedResources.TRADE_FT_ORDERINGACCOUNT_READONLY));
			}
			// Don't generate RSA keys for Re-pricing pop-up. This will break re-authentication
			if (!TechnicalResourceProvider.ADD_NEW_REPRICING_LN.equals(option))
			{
				SecurityUtils.populateDictionaryWithClientSideEncryptionKeys(
						data,
							dic,
							((GTPUser) data.getUser()).getLanguage());
			}
			if(DefaultResourceProvider.ENABLE_STRUCTURED_ADDRESS) 
			{
			structuredAddressMandatory(dic);
			}
			String xml = theFile
					.toXML(((GTPUser) data.getUser()).getLanguage());
			String xmlFile=escapeHTML(xml);
			if(BindingCodesResourceProvider.OPTION_SNAPSHOT.equals(option) 
					&& (BusinessCodes.N001_LN.equals(productCode) || (BusinessCodes.N001_BK.equals(productCode) && BusinessCodes.N047_BK_LOAN_REPRICING.equals(subProductCode))) 
					&& xmlFile.contains(ORIGINAL_XML))
			{
				XMLTextField originalXmlField = (XMLTextField)theFile.getProduct().getObjectData().getField(ORIGINAL_XML);
				xmlFile = originalXmlField != null ? originalXmlField.getValue() : xmlFile ;
			}
			
			//Masking Start
			
			String content = getMaskedXml(data, stylesheetURL, dic, productCode, xmlFile);
			//Masking End
			
			
			// return result
			ElementContainer ec = new ElementContainer(new ClearElement(content));
			String channel = data.getParameters().getString("channel");
			if (channel != null && channel.equals(RestAPIConstants.REST_API_CHANNEL))
			{
				ec.addAttribute("restAPIxml", theFile.toXML(((GTPUser) data.getUser()).getLanguage()));
			}
			boolean isBusinessValidationError = false;
			isBusinessValidationError = Boolean.valueOf(data.getParameters().getString("isBusinessValidationError"));
			if(isBusinessValidationError)
			{
				Audit.audit(data, BusinessCodes.N019_BUSINESS_VALIDATION_ERROR);
				Audit.saveContext(data);

			}
			else
			{
				// @todo: ack to audit object Raja: always make sure the file is the master audititem

			Audit.updateContext(data, theFile, BusinessCodes.N019_ACKNOWLEGMENT, true);
			}
			return ec;
		}
		catch (Exception e)
		{
			String xmlResult = (theFile == null ? "??"
					: theFile.toXML(((GTPUser) data.getUser()).getLanguage()));

			throw new GTPException(data, "Build Form Error -" + xmlResult, e);
		}
	}

	/**
	 * @param data
	 * @param stylesheetURL
	 * @param dic
	 * @param productCode
	 * @param xmlFile
	 * @return
	 * @throws GTPException
	 * @throws Exception
	 * @throws IOException
	 */
	public static String getMaskedXml(RunData data, String stylesheetURL, Map dic, String productCode,
			  String xmlFile) throws GTPException, Exception, IOException {

			  String content = "";
			  if (DefaultResourceProvider.ENABLE_PII_MASKING) {
			    ParameterKey keys = new ParameterKey();
			    ParameterParser params = data.getParameters();

			    List <ParameterData> paramDataList = OpenAPIUtil.getMaskingParamData(keys, (GTPRunData) data, params);

			    if (productCode.equalsIgnoreCase(params.getString(RestAPIConstants.PRODUCTCODE)) && paramDataList != null && !paramDataList.isEmpty()) {
			      List <String> piidataList = new ArrayList<>();
			      List <String> emailDataList = new ArrayList<>();
			      for (ParameterData paramData: paramDataList) {
			        String dataValue = paramData.getKeys().getKey((ParameterKey.PARAMETER_KEY_3));
			        Hashtable <String, String> parameters = paramData.getData();
			        if (parameters != null && !parameters.isEmpty()) {
			          if (dataValue.equalsIgnoreCase(TechnicalResourceProvider.PII_MASKING_FIELD)) {
			            for (String key: parameters.keySet()) {
			                piidataList.add(parameters.get(key));
			            }
			          } else if (dataValue.equalsIgnoreCase(TechnicalResourceProvider.EMAIL_MASKING_FIELD)) {
			            for (String key: parameters.keySet()) {
			                emailDataList.add(parameters.get(key));
			            }
			          }
			        }
			      }
			      String maskedXml = MaskingUtils.maskPIIDataFromXml(xmlFile, piidataList, emailDataList);
			      content = ((XSLTService) TurbineServices.getInstance()
			        .getService(XSLTService.SERVICE_NAME)).transform(
			        new StreamSource(new StringReader(maskedXml)),
			        PortalResources.getResource(stylesheetURL),
			        dic);

			    } else {
			      content = ((XSLTService) TurbineServices.getInstance()
			        .getService(XSLTService.SERVICE_NAME)).transform(
			        new StreamSource(new StringReader(xmlFile)),
			        PortalResources.getResource(stylesheetURL),
			        dic);
			    }
			  } else {
			    content = ((XSLTService) TurbineServices.getInstance().getService(XSLTService.SERVICE_NAME))
			      .transform(
			        new StreamSource(new StringReader(xmlFile)),
			        PortalResources.getResource(stylesheetURL),
			        dic);
			  }
			  return content;
			}
	
	private static void structuredAddressMandatory(Map dic) {
		// TODO Auto-generated method stub
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("streetName")) {
		dic.put("streetNameMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("townName")) {
		dic.put("townNameMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("postCode")) {
		dic.put("postCodeMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("districtName")) {
		dic.put("districtNameMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("department")) {
		dic.put("departmentMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("subDepartment")) {
		dic.put("subDepartmentMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("buildingNumber")) {
		dic.put("buildingNumberMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("buildingName")) {
		dic.put("buildingNameMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("floor")) {
		dic.put("floorMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("postBox")) {
		dic.put("postBoxMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("room")) {
		dic.put("roomMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("townLocation")) {
		dic.put("townLocationMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("countrySubDiv")) {
		dic.put("countrySubDivMandatory", BusinessCodes.N034_YES);
		}
		if (DefaultResourceProvider.CORE_MX_MANDATORY_FIELDS.contains("country")) {
		dic.put("countryMandatory", BusinessCodes.N034_YES);
		}
	}

	private static String escapeHTML(String xml) {
		String xmlFile = xml.replaceAll("&nbsp;","");
		return xmlFile;
	}
	
	/**
	 * @param theFile
	 * @param data
	 * @param stylesheetURL
	 * @return
	 * @throws GTPException
	 */
	public static ElementContainer parseToECS(TemplateFile theFile, RunData data, String stylesheetURL)
			throws GTPException
	{
		return parseToECS(theFile, data, stylesheetURL, new Hashtable());
	}

	/**
	 * @return ElementContainer
	 * @param data RunData
	 */
	public static ElementContainer parseToECS(TemplateFile theFile, RunData data, String stylesheetURL,
			Map dic)
	{
		try
		{
			// security token
			SecurityUtils.generateSecurityToken(theFile, data);

			dic.put("rundata", data);
			SecurityUtils.populateDictionaryWithClientSideEncryptionKeys(
					data,
						dic,
						((GTPUser) data.getUser()).getLanguage());
			// parse file
			
			// E2EE of transaction data, hook for encryption parameters
			if (Crypto.isTransactionE2EEEnabled()) 
			{
				CryptoUtility.populateTransactionCryptoParams(data, dic);
			}
			String content = ((XSLTService) TurbineServices.getInstance()
					.getService(XSLTService.SERVICE_NAME))
							.transform(
					new StreamSource(new StringReader(
							theFile.toXML(((GTPUser) data.getUser()).getLanguage()))),
						PortalResources.getResource(stylesheetURL),
						dic);

			// @todo: ack to audit object
			Audit.updateContext(data, theFile);

			// return result
			return new ElementContainer(new ClearElement(content));

		}
		catch (Exception e)
		{
			String language = ((GTPUser) data.getUser()).getLanguage();
			String xmlResult = (theFile == null ? "??"
					: theFile.toXML(((GTPUser) data.getUser()).getLanguage()));
			GTPException gtpException = new GTPException(data, "Build Template Form Error -" + xmlResult,
					e);
			return gtpException.toECS(language, "ERROR_MSG_GLOGAL_FORM");
		}
	}

	public static void PDFProductDoBuild(RunData data, ProductFile file, String option,
			OutputStream outputStream) throws GTPException
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String product_code = file.getProduct_code().getValue();
		String ref_id = file.getRef_id().getValue();
		String sub_product_code = file.getSub_product_code().getValue();
		Map parameters = new HashMap();
		boolean isSnapshot = false;
		if(BindingCodesResourceProvider.OPTION_SNAPSHOT_PDF.equals(option)){
			option = BindingCodesResourceProvider.OPTION_PRODUCT_PDF_FULL;
			isSnapshot = true;
		}
		if(BindingCodesResourceProvider.OPTION_LOAN_REVIEW_PDF.equals(option)){
			option = BindingCodesResourceProvider.OPTION_PRODUCT_PDF_FULL;
			parameters.put("reviewandprint", true);
		}
		// Update bank if it belongs to the GTP Company table !!!
		String bankName = file.getMain_bank_abbv_name().getValue();
		try
		{
			// Default bank type to BANK
			GTPCompany company = Utils.retrieveCompanyData(bankName);
			if ((company != null) && (company.getIdAsInt() != -1))
			{
				Bank tempBank = new Bank(company);
				if (file instanceof TransactionProductFile)
				{
					((TransactionProductFile) file).getMain_bank().completeWith(tempBank);
				}
				else if (file instanceof MasterProductFile)
				{
					((MasterProductFile) file).getMain_bank().completeWith(tempBank);
				}
			}
		}
		catch (GTPException exc)
		{
			LOG.warn("LOGWARN: Error in PDFProductDoBuild. Exception: ", exc);
			// ignore, bank may not be a company.
			if (LOG.isDebugEnabled())
			{
				LOG.debug("Error in PDFProductDoBuild. Exception: " + exc);
			}
		}

		data.getResponse().setHeader("Accept-Ranges", "bytes");
		data.getResponse().setContentType("application/pdf");
		data.getResponse().setHeader("Content-disposition", "attachment; filename=" + ref_id + ".pdf");
		String time = ConvertTools.timestampToDateTimeString(new Timestamp(System.currentTimeMillis()))
				.substring(0, 8);
		time = time.substring(6) + "/" + time.substring(4, 6) + "/" + time.substring(0, 4);
		parameters.put("systemDate", time);
		parameters.put("base_url", Utils.getImageFolderBaseUrl());
		parameters.put("pdf_logo_url", DefaultResourceProvider.LOGO_IMAGE_PDF);
		parameters.put("rundata", data);
		parameters.put("option", option);
		if(isSnapshot){
			parameters.put("optionCode", BindingCodesResourceProvider.OPTION_SNAPSHOT_PDF);	
		}
		parameters.put(
				TechnicalResourceProvider.IS_MULTIBANK,
					GTPSecurity.isGroupCustomer(user) ? BusinessCodes.N034_YES : BusinessCodes.N034_NO);
		String xsl_fo = null;
		try
		{
			String stylesheetURL;
			// Case of discrepant : generate details and choose the right place to insert result
			// according to the mode
			if (file instanceof TransactionProductFile)
			{
				TransactionProductFile father = ((TransactionProductFile) file)
						.getActionRequiredRequest(BusinessCodes.N042_CLEAN_RESPONSE);
				if (father != null)
				{
					XMLTextField field = (XMLTextField) BulkFieldFactory
							.newAdditionalField(BulkFieldFactory.TYPE_XML_TEXT);
					field.setValue(Utils.cutXMLHeader(father.toXML(language)));
					field.setName("org_discrepant_file");
					file.getPresentationFields().addField("org_discrepant_file", field);
				}
			}
			try
			{
				if (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_FULL.equals(option)
						|| BindingCodesResourceProvider.OPTION_PRODUCT_PDF_DETAILS.equals(option))
				{
					stylesheetURL =	URLAliasesResourceProvider.FO_FOLDER_URL
							+ '/'
								+ bankName
								+ "_"
								+ product_code
								+ "_export_pdf.xsl";
				}
				else if (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_SUMMARY.equals(option))
				{
					stylesheetURL = URLAliasesResourceProvider.FO_FOLDER_URL
							+ '/'
								+ bankName
								+ "_export_pdf_summary.xsl";
				}
				else
				{
					throw new Exception("Unknown option: " + option);
				}
				String fileXml = file.toXML(language);
				
				if(isSnapshot && fileXml.contains(ORIGINAL_XML))
				{
					XMLTextField originalXmlField = (XMLTextField)file.getProduct().getObjectData().getField(ORIGINAL_XML);
					fileXml = originalXmlField.getValue();
				}

				xsl_fo = ((XSLTService) TurbineServices.getInstance()
						.getService(XSLTService.SERVICE_NAME)).transform(
								new StreamSource(new StringReader(fileXml)),
								 PortalResources.getResource(stylesheetURL),
							parameters);
			}
			catch (Exception e)
			{
				if (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_FULL.equals(option)
						|| BindingCodesResourceProvider.OPTION_PRODUCT_PDF_DETAILS.equals(option))
				{
					if (StringUtils.isNotBlank(product_code)
							&& BusinessCodes.N001_SE.equals(product_code)
								&& StringUtils.isNotBlank(sub_product_code)
								&& BusinessCodes.N047_DT.equals(sub_product_code))
					{
						stylesheetURL = URLAliasesResourceProvider.getURLFromCode(
										"STYLESHEET_"
												+ product_code
													+ "_"
													+ sub_product_code
													+ "_FO_URL");
					}
					else if (StringUtils.isNotBlank(product_code)
							&& BusinessCodes.N001_BK.equals(product_code)
								&& StringUtils.isNotBlank(sub_product_code)
								&& BusinessCodes.N047_BK_LOAN_REPRICING.equals(sub_product_code))
					{
						stylesheetURL = URLAliasesResourceProvider.getURLFromCode(
										"STYLESHEET_"
												+ product_code
													+ "_"
													+ sub_product_code
													+ "_FO_URL");
					}
					else if (StringUtils.equals(BusinessCodes.N001_TM, product_code))
					{
						if (file instanceof TSUMessageFile)
						{
							TSUMessageFile tmaFile = (TSUMessageFile) file;
							stylesheetURL = URLAliasesResourceProvider.getURLFromCode(
											"STYLESHEET_TSU_V2_TSMT_"
													+ tmaFile.getTSUMessage().getMessage_type()
														+ "_FO_URL");
						}
						else
						{
							MasterTSUMessageFile tmaFile = (MasterTSUMessageFile) file;
							stylesheetURL =	URLAliasesResourceProvider.getURLFromCode(
											"STYLESHEET_TSU_V2_TSMT_"
													+ tmaFile.getTSUMessage().getMessage_type()
														+ "_FO_URL");
						}
					}
					else
					{
						stylesheetURL = 
								URLAliasesResourceProvider
								.getURLFromCode("STYLESHEET_" + product_code + "_FO_URL");
					}
				}
				else if (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_SUMMARY.equals(option))
				{
					if (StringUtils.equals(BusinessCodes.N001_TM, product_code))
					{
						if (file instanceof TSUMessageFile)
						{
							TSUMessageFile tmaFile = (TSUMessageFile) file;
							stylesheetURL = URLAliasesResourceProvider.getURLFromCode(
											"STYLESHEET_TSU_V2_TSMT_"
													+ tmaFile.getTSUMessage().getMessage_type()
														+ "_FO_URL");
						}
						else
						{
							MasterTSUMessageFile tmaFile = (MasterTSUMessageFile) file;
							stylesheetURL =	URLAliasesResourceProvider.getURLFromCode(
											"STYLESHEET_TSU_V2_TSMT_"
													+ tmaFile.getTSUMessage().getMessage_type()
														+ "_FO_URL");
						}
					}
					else
					{
						stylesheetURL = URLAliasesResourceProvider.STYLESHEET_PDF_SUMMARY_URL;
					}
				}
				else
				{
					throw new Exception("Unknown option: " + option, e);
				}
				String fileXml = file.toXML(language);
				
				if(isSnapshot && fileXml.contains(ORIGINAL_XML))
				{
					XMLTextField originalXmlField = (XMLTextField)file.getProduct().getObjectData().getField(ORIGINAL_XML);
					fileXml = originalXmlField.getValue();
				}
				
				xsl_fo = getMaskedXml(data, stylesheetURL, parameters, product_code, fileXml);
			}	
		}
		catch (Exception e)
		{
			throw new GTPException(data, "Product "
							+ product_code
								+ ", PDF Generation, unable to process product, check CLASSPATH and JAXP configuration",
					e);
		}

		FOTools.buildPDFfromFO(xsl_fo, outputStream);
	}

	/**
	 * PDF builder for a product for a pre defined style sheet, unlike deducing the style sheet name from
	 * options
	 * 
	 * @param data - Run data
	 * @param xmlBuffer - xml should has to be transformed in to pdf
	 * @param styleSheet - style sheet used for transformation
	 * @param outputStream
	 * @throws GTPException
	 */

	public static void PDFProductDoBuild(RunData data, String xmlBuffer, String styleSheet,
			OutputStream outputStream, String fileName) throws GTPException
	{
		String xsl_fo = null;
		try
		{

			data.getResponse().setHeader("Accept-Ranges", "bytes");
			data.getResponse().setContentType("application/pdf");
			data.getResponse()
					.setHeader("Content-disposition", "attachment; filename=" + fileName + ".pdf");
			Map parameters = new HashMap();
			String time = ConvertTools
					.timestampToDateTimeString(new Timestamp(System.currentTimeMillis()))
					.substring(0, 8);
			time = time.substring(6) + "/" + time.substring(4, 6) + "/" + time.substring(0, 4);
			parameters.put("systemDate", time);
			parameters.put("base_url", Utils.getImageFolderBaseUrl());
			parameters.put("pdf_logo_url", DefaultResourceProvider.LOGO_IMAGE_PDF);
			parameters.put("rundata", data);
			URL stylesheetURL = PortalResources.getResource(styleSheet);
			xsl_fo = ((XSLTService) TurbineServices.getInstance().getService(XSLTService.SERVICE_NAME))
					.transform(new StreamSource(xmlBuffer), stylesheetURL, parameters);
		}
		catch (Exception e)
		{
			throw new GTPException(data,
					" PDF Generation, unable to process product, check CLASSPATH and JAXP configuration, processing style sheet"
							+ styleSheet,
					e);
		}
		FOTools.buildPDFfromFO(xsl_fo, outputStream);

	}

	/**
	 * @param data The {@link RunData}.
	 * @param linkedListScript The {@link ElementContainer}.
	 * @param acl The {@link GTPAccessControlList}.
	 * @param isCompany {@code true} if the method used for a company.
	 * @return The list of form fields.
	 */
	public static List<FormFieldRow> productSubProductLinkedSelects(RunData data,
			ElementContainer linkedListScript, GTPAccessControlList acl, boolean isCompany)
	{
		return productSubProductLinkedSelects(data, linkedListScript, acl, null, isCompany);
	}

	/**
	 * This method returns an array list of three FormFieldRow objects containing three linked
	 * FilteringSelects with the business area, product and subproduct. It verifies the permission for
	 * the products using the provided RunData
	 * 
	 * @param data the current RunData
	 * @param scriptContainer an ElementContainer to be placed in the page with the supporting javascript
	 *            for the FilteringSelects
	 * @param isCompany a flag indicating whether we should use the company or the user access list to
	 *            match for permissions.
	 * @param company The {@link GTPCompany}.
	 * @return
	 */
	public static List<FormFieldRow> productSubProductLinkedSelects(RunData data,
			ElementContainer scriptContainer, GTPAccessControlList acl, String companyTypeOfACL,
			boolean isCompany)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		boolean isBank = GTPSecurity.isBank(data);
		String optionParam = data.getParameters().getString(TechnicalResourceProvider.OPTION_CODE);
		GTPAccessControlList internalACL;
		String companyType;
		if (acl == null)
		{
			internalACL = isCompany ? ((GTPRunData) data).getCompanyAcl()
					: ((GTPRunData) data).getUserAcl();
		}
		else
		{
			internalACL = acl;
		}
		if (null == companyTypeOfACL)
		{
			companyType = user.getCompanyType();
		}
		else
		{
			companyType = companyTypeOfACL;
		}
		List<FormFieldRow> result = new ArrayList<FormFieldRow>(3);
		// Products
		FormFieldRow productsRow = new FormFieldRow("product_code",
				Localization.getGTPString(language, "PRODUCTCODE_LABEL"));
		FilteringSelect productCode = new FilteringSelect("product_code");
		// default option for product code
		Option defaultOption = new Option(BusinessCodes.N001_WILDCARD);
		defaultOption.addElement(BusinessCodes.N001_WILDCARD);
		productCode.addElement(defaultOption);

		productCode.addAttribute("maxlength", "35");
		productsRow.addElement(productCode);
		result.add(productsRow);

		// Sub Products
		FormFieldRow subProductsRow = new FormFieldRow("sub_product_code",
				Localization.getGTPString(language, "SUBPRODUCTCODE_LABEL"));
		FilteringSelect subProductCode = new FilteringSelect("sub_product_code");
		subProductCode.addAttribute("maxlength", "35");
		subProductsRow.addElement(subProductCode);
		Option defaultOptionSubProduct = new Option(BusinessCodes.N001_WILDCARD);
		defaultOptionSubProduct.addElement(BusinessCodes.N001_WILDCARD);
		subProductCode.addElement(defaultOption);
		result.add(subProductsRow);

		try
		{
			// build a product by area data structure (areasProductArray)
			JSONObject productAll = new JSONObject();
			productAll.put("value", BusinessCodes.N001_WILDCARD);
			productAll.put("name", BusinessCodes.N001_WILDCARD);

			List<String> products = ProductFactory.getAvailableProductsList();
			JSONArray productsArray = new JSONArray();
			for (String currentProductCode : products)
			{
				if (!(currentProductCode.equals(BusinessCodes.N001_FX) && isBank)
						|| BindingCodesResourceProvider.OPTION_CUSTOMER_AUTHORISATION_MAINTENANCE_MC.equals(optionParam))
				{
					String permission = GTPSecurityCheck
							.getProductPermission(currentProductCode,isCompany);
					if (internalACL
							.hasPermission(permission, PermissionsResourceProvider.GTP_DEFAULT_GROUP))
					{
						JSONObject productJSON = new JSONObject();
						productJSON.put("value", currentProductCode);
						
						if(BusinessCodes.N001_BG.equals(currentProductCode) && DefaultResourceProvider.isSwift2019Enabled()) 
						{
							productJSON.put(
									"name",
										Localization.getDecode(language, "N001", BusinessCodes.N001_IU));
						}
						else if(BusinessCodes.N001_BR.equals(currentProductCode) && DefaultResourceProvider.isSwift2019Enabled()) 
						{
							productJSON.put(
									"name",
										Localization.getDecode(language, "N001", BusinessCodes.N001_RU));
						}
						else 
						{
							productJSON.put(
									"name",
										Localization.getDecode(language, "N001", currentProductCode));
						}
						
						productsArray.put(productJSON);
						Option option = new Option(currentProductCode);
						option.addElement(Localization.getDecode(language, "N001", currentProductCode));
						productCode.addElement(option);
					}
				}
			}
			// Add the product wild card
			productsArray.put(productAll);
			// build a sub product by product by area data structure (areaProductSubProductArray)
			JSONObject subProductAll = new JSONObject();
			subProductAll.put("value", BusinessCodes.N047_WILDCARD);
			subProductAll.put("name", BusinessCodes.N047_WILDCARD);
			JSONObject productJSON = new JSONObject();
			for (String currentProductCode : products)
			{
				String permission = GTPSecurityCheck.getProductPermission(currentProductCode, isCompany);
				if (internalACL.hasPermission(permission, PermissionsResourceProvider.GTP_DEFAULT_GROUP))
				{
					List<String> subProductCodes = ProductFactory.getSubProductCode(currentProductCode);
					JSONArray subProductsArray = new JSONArray();
					for (String currentSubProductCode : subProductCodes)
					{
						if (!(currentSubProductCode.equals(BusinessCodes.N047_TREASURY_TRANSFER_INTERNAL) && isBank)
								&& !(currentSubProductCode.equals(BusinessCodes.N047_TREASURY_PAYMENT_EXTERNAL) && isBank)
									&& !(currentSubProductCode.equals(BusinessCodes.N047_TREASURY_TERM_DEPOSIT) && isBank)
									&& !(currentSubProductCode.equals(BusinessCodes. N047_CTCHP))
									&& !(currentSubProductCode.equals(BusinessCodes. N047_BKUPL) && isBank)
									&& !(currentSubProductCode.equals(BusinessCodes. N047_ULOAD) && isBank))
						{
							if (GTPSecurityCheck.hasProductPermission(
									internalACL,
										companyType,
										currentProductCode,
									currentSubProductCode,
									PermissionsResourceProvider.GTP_DEFAULT_GROUP))
							{
								JSONObject subProductJSON = new JSONObject();
								subProductJSON.put("value", currentSubProductCode);
								subProductJSON.put(
										"name",
											Localization
													.getDecode(language, "N047", currentSubProductCode));
								subProductsArray.put(subProductJSON);
							}
						}

					}
					
					
					// Add the subproduct wild card to each product
					subProductsArray.put(subProductAll);
					productJSON.put(currentProductCode, subProductsArray);
				}

			}
			// Add the product wild card to each area
			productJSON.put("ALL", new JSONArray().put(subProductAll));

			String mixinFunction = "dojo.ready(function(){"
					+ "misys._config = misys._config || {};"
						+ "dojo.mixin(misys._config, {"
						+ " ProductsCollection : "
						+ productsArray.toString(4)
						+ ",SubProductsCollection : "
						+ productJSON.toString(4)
						+ "});});";

			String[] dojoPackages =
			{ "misys.binding.system.linked_product_select" };
			Script script = DojoUtils.createImportScript(dojoPackages);
			script.addElement(mixinFunction);
			scriptContainer.addElement(script);
        }
		catch (JSONException jse)
		{
			if (LOG.isDebugEnabled())
			{
				LOG.debug("JSON Exception in productSubProductLinkedSelects. Exception: " + jse);
			}
		}

		return result;
	}

	/**
	 * ProductFile constructor comment.
	 */
	public ProductTool()
	{
		super();
	}
}
