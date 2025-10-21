package com.misys.portal.cib.openaccount.product.baseline.portlet;

import java.io.StringReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang3.StringUtils;
import org.apache.ecs.ClearElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.A;
import org.apache.ecs.html.BR;
import org.apache.ecs.html.Center;
import org.apache.ecs.html.Font;
import org.apache.ecs.html.IMG;
import org.apache.ecs.html.Input;
import org.apache.ecs.html.P;
import org.apache.ecs.html.TBody;
import org.apache.ecs.html.TD;
import org.apache.ecs.html.TR;
import org.apache.ecs.html.Table;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.security.DataBackendException;
import org.apache.turbine.util.security.TurbineSecurityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.client.services.BulkTemplate.ValidateBulkUploadTemplate;
import com.misys.portal.common.binder.AnchorBuilder;
import com.misys.portal.common.binder.RequestParameter;
import com.misys.portal.common.binder.RequestParametersSet;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.portlets.ActionPortlet;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.BusinessCodes;
import com.misys.portal.common.resources.ColorResourceProvider;
import com.misys.portal.common.resources.ImageResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tools.ConvertTools;
import com.misys.portal.common.tools.SecurityUtils;
import com.misys.portal.common.tools.Utils;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.common.widgets.dijit.form.Form;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.openaccount.product.baseline.portlet.BaselineUploadTemplatePortlet;
import com.misys.portal.openaccount.product.baseline.util.upload.common.UploadTemplate;
import com.misys.portal.report.ListDef;
import com.misys.portal.security.GTPUser;
import com.misys.portal.security.crypto.Crypto;
import com.misys.portal.security.crypto.CryptoUtility;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;

/**
 * This class contains the code for all the Baseline upload template screens (portlets).
 */
public class CIBBaselineUploadTemplatePortlet extends BaselineUploadTemplatePortlet
{

	private static final Logger LOG = LoggerFactory.getLogger(CIBBaselineUploadTemplatePortlet.class);

	/**
	 * The HTTP parameter used to transmit the Baseline upload template name.
	 */
	private static final String PARAMETER_UTEMPLATE_NAME = "upload_template_name";
	
	private static final String INVOICE_TYPE = "invoice_type";

	private static final String PAYMENT_TEMPALTE = "FP";
	
	private static final String CASHIER_ORDER_TEMPALTE = "FR";
	
	private static final String DEMAND_DRAFT_TEMPALTE = "FU";
	
	/**
	 * Creates a Baseline upload template form from an existing record.
	 *
	 * @param data the current run data
	 * @return the HTML form
	 */
	public ElementContainer createTemplateFromExisting(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		try
		{
			// Get the record ID from the URL
			String recordId = data.getParameters().getString(TechnicalResourceProvider.FEATURE_ID);
			// Copy the previous instance
			UploadTemplate uploadTemplate = new UploadTemplate();
			uploadTemplate.retrieveTemplateFromDB(user.getCompanyId(), recordId);
			uploadTemplate.getUpload_template_id().setValue(UploadTemplate.nextId());
			uploadTemplate.getName().setValue(EMPTY_STRING);
			uploadTemplate.getDescription().setValue(EMPTY_STRING);
			Map dic = new HashMap();
			dic.put(SCREEN_STRING, data.getScreen());
			dic.put(
					PRODUCTCODE_STRING,
						data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE));
			dic.put(RUNDATA, data);
			dic.put(
					TechnicalResourceProvider.SECURITY_TOKEN,
						SecurityUtils.generateSecurityToken(
								user.getCompany_abbv_name() + user.getIdAsString(),
									data));
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);
			try
			{
				// Create the HTML form
				//Change for Bulk Upload Template of Payment For CIB
				String content = "";
				String ProductCode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE); 
				if( ProductCode.equals(BusinessCodes.N001_BK))
				{
					content = ((XSLTService) TurbineServices.getInstance().getService(
							XSLTService.SERVICE_NAME)).transform(
							new StreamSource(new StringReader(
									uploadTemplate.toXML(((GTPUser) data.getUser()).getLanguage()))),
								PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_TEMPLATE_URL),
								dic);
					
				}
				else
				{
					content = ((XSLTService) TurbineServices.getInstance().getService(
						XSLTService.SERVICE_NAME)).transform(
						new StreamSource(new StringReader(uploadTemplate.toXML(user.getLanguage()))),
							PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_BASELINE_UPLOAD_TEMPLATE_URL),
							dic);
				}
				//End Change for Bulk Upload Template of Payment For CIB
				return new ElementContainer(new ClearElement(content));
			}
			catch (Exception e)
			{
				throw new GTPException(data, null, e);
			}
		}
		catch (GTPException gtpException)
		{
			LOG.error(Localization.getGTPString(language, RETRIEVE_ERROR_MSG), gtpException);
			return gtpException.toECS(language, RETRIEVE_ERROR_MSG);
		}
	}

	/**
	 * Creates a form to create a new Baseline upload template from scratch.
	 *
	 * @param data the current run data
	 * @return the HTML form
	 */
	public ElementContainer createTemplateFromScratch(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String operationCode = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		try
		{
			try
			{
				// parse file
				UploadTemplate uploadTemplate = UploadTemplate.getDefaultInstance();
				Map dic = new HashMap();
				dic.put(SCREEN_STRING, data.getScreen());
				dic.put(PRODUCTCODE_STRING,data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE));
				dic.put(RUNDATA, data);
				dic.put(TechnicalResourceProvider.SECURITY_TOKEN,
							SecurityUtils.generateSecurityToken(
									user.getCompany_abbv_name() + user.getIdAsString(),
										data));
				// E2EE of transaction data
				CryptoUtility.populateTransactionCryptoParams(data, dic);
				//Change for Bulk Upload Template of Payment For CIB
				String content = "";
				String ProductCode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE); 
				if( ProductCode.equals(BusinessCodes.N001_BK))
				{
					String TEMPLATE_TYPE = data.getParameters().getString(TechnicalResourceProvider.OPTION_KEY).split("_")[1];
					uploadTemplate.getProduct_code().setValue(TEMPLATE_TYPE); //getObjectData().getField("product_group").setValue(TEMPLATE_TYPE, user.getLanguage());
					content = ((XSLTService) TurbineServices.getInstance().getService(
							XSLTService.SERVICE_NAME)).transform(
							new StreamSource(new StringReader(
									uploadTemplate.toXML(((GTPUser) data.getUser()).getLanguage()))),
								PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_TEMPLATE_URL),
								dic);
					
				}
				if (BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_SIMPLIFIED_IN
						.equals(operationCode))
				{
					dic.put(INVOICE_TYPE, BusinessCodes.N047_SIMPLIFIED_INVOICE);
					content = ((XSLTService) TurbineServices.getInstance()
							.getService(XSLTService.SERVICE_NAME)).transform(
									new StreamSource(new StringReader(uploadTemplate.toXML(language))),
										PortalResources.getResource(
												URLAliasesResourceProvider.STYLESHEET_SIMPLIFIED_INVOICE_UPLOAD_TEMPLATE_URL),
										dic);
				}
				else if (BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_SIMPLIFIED_IP
						.equals(operationCode))
				{
					dic.put(INVOICE_TYPE, BusinessCodes.N047_SIMPLIFIED_INVOICE);
					content = ((XSLTService) TurbineServices.getInstance()
							.getService(XSLTService.SERVICE_NAME)).transform(
									new StreamSource(new StringReader(uploadTemplate.toXML(language))),
										PortalResources.getResource(
												URLAliasesResourceProvider.STYLESHEET_SIMPLIFIED_INVOICE_PAYABLE_UPLOAD_TEMPLATE_URL),
										dic);
				}
				else if (BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_IP
						.equals(operationCode) || BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_IN.equals(operationCode))
				{
					dic.put(INVOICE_TYPE, BusinessCodes.N047_ISO_INVOICE);
					content = ((XSLTService) TurbineServices.getInstance()
							.getService(XSLTService.SERVICE_NAME)).transform(
									new StreamSource(new StringReader(uploadTemplate.toXML(language))),
										PortalResources.getResource(
												URLAliasesResourceProvider.STYLESHEET_BASELINE_UPLOAD_TEMPLATE_URL),
										dic);
				}
				else if (BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_PO
						.equals(operationCode))
				{
					content = ((XSLTService) TurbineServices.getInstance()
							.getService(XSLTService.SERVICE_NAME)).transform(
									new StreamSource(new StringReader(uploadTemplate.toXML(language))),
										PortalResources.getResource(
												URLAliasesResourceProvider.STYLESHEET_BASELINE_UPLOAD_TEMPLATE_URL),
									dic);
				}
				return new ElementContainer(new ClearElement(content));
			}
			catch (Exception e)
			{
				throw new GTPException(data, null, e);
			}
		}
		catch (GTPException gtpException)
		{
			LOG.error(Localization.getGTPString(language, RETRIEVE_ERROR_MSG), gtpException);
			return gtpException.toECS(language, RETRIEVE_ERROR_MSG);
		}
	}

	/**
	 * Deletes a Baseline upload template.
	 *
	 * @param data the current run data
	 * @return the HTML form
	 */
	public ElementContainer deleteTemplate(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = new ElementContainer();
		Object[] args =
		{ Localization.getGTPString(language, FEATURES_UPLOAD_FORMAT),
				Localization.getGTPString(language, FEATURES_ACTION_DELETE) };
		String id = data.getParameters().getString(TechnicalResourceProvider.FEATURE_ID);
		try
		{
			UploadTemplate uploadTemplate = new UploadTemplate();
			uploadTemplate.retrieveTemplateFromDB(user.getCompanyId(), id);
			uploadTemplate.delete();
		}
		catch (GTPException gtpe)
		{
			String rootCauseMsg = MessageFormat
					.format(Localization.getGTPString(language, FEATURES_ACTION_KO), args);
			LOG.error(rootCauseMsg, gtpe);
			root.addElement(rootCauseMsg);
			return new ElementContainer(new ClearElement(root.toString()));
		}
		// All done.
		root.addElement(
				MessageFormat.format(Localization.getGTPString(language, FEATURES_ACTION_OK), args));
		return new ElementContainer(new ClearElement(root.toString()));
	}

	/**
	 * Creates a form to maintain an existing Baseline upload template.
	 *
	 * @param data the current run data
	 * @return the HTML form
	 */
	public ElementContainer maintainTemplate(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		final String language = user.getLanguage();
		String content = null;
		// Get the record ID from the URL
		String recordId = data.getParameters().getString(TechnicalResourceProvider.FEATURE_ID);
		String productCode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE);
		String operationCode = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		ElementContainer elmtContainer = new ElementContainer();
		try
		{
			// Load the data
			UploadTemplate uploadTemplate = new UploadTemplate();
			uploadTemplate.retrieveTemplateFromDB(user.getCompanyId(), recordId);

			try
			{
				//Change for Bulk Upload Template of Payment For CIB
				String mproductcode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE);
				//uploadTemplate.getProduct_code().setValue(data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE).split("_")[1]);
				if (uploadTemplate.getProduct_code().getValue().equals(PAYMENT_TEMPALTE) || 
						uploadTemplate.getProduct_code().getValue().equals(CASHIER_ORDER_TEMPALTE) || 
						uploadTemplate.getProduct_code().getValue().equals(DEMAND_DRAFT_TEMPALTE))
				{
					String mDesc = uploadTemplate.getDescription().getValue();
					mDesc = mDesc + uploadTemplate.getProduct_code().getValue();
					uploadTemplate.getDescription().setValue(mDesc);
					//mproductcode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE);
					//uploadTemplate.getProduct_code().setValue(BusinessCodes.N001_BK);
				}
				//End Change for Bulk Upload Template of Payment For CIB

			Map dic = new HashMap();
			dic.put(SCREEN_STRING, data.getScreen());
			dic.put(
					PRODUCTCODE_STRING,
						data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE));
			dic.put(RUNDATA, data);
			dic.put(
					TechnicalResourceProvider.SECURITY_TOKEN,
						SecurityUtils.generateSecurityToken(
								user.getCompany_abbv_name() + user.getIdAsString(),
									data));
			dic.put("currentOpe", "edit");
			// E2EE of transaction data
			CryptoUtility.populateTransactionCryptoParams(data, dic);
			// Create the HTML form
				////Change for Bulk Upload Template of Payment For CIB
				//String ProductCode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE); 
				if(mproductcode.equals(BusinessCodes.N001_BK))
				{
					content = ((XSLTService) TurbineServices.getInstance().getService(
							XSLTService.SERVICE_NAME)).transform(
							new StreamSource(new StringReader(
									uploadTemplate.toXML(((GTPUser) data.getUser()).getLanguage()))),
								PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_BK_UPLOAD_TEMPLATE_AMEND_URL),
								dic);
					
				}
				else
				{
					content = ((XSLTService) TurbineServices.getInstance().getService(
						XSLTService.SERVICE_NAME)).transform(
						new StreamSource(new StringReader(
								uploadTemplate.toXML(((GTPUser) data.getUser()).getLanguage()))),
							PortalResources.getResource(URLAliasesResourceProvider.STYLESHEET_BASELINE_UPLOAD_TEMPLATE_URL),
							dic);
				}
				//End Change for Bulk Upload Template of Payment For CIB
				return new ElementContainer(new ClearElement(content));

			}
			catch (GTPException gtpException)
			{
				LOG.error(Localization.getGTPString(language, RETRIEVE_ERROR_MSG), gtpException);
				elmtContainer = gtpException.toECS(language, RETRIEVE_ERROR_MSG);
			}
		}
		catch (Exception e)
		{
			LOG.error(e.getMessage(), e);
		}
		return elmtContainer;
	}

	/**
	 * Creates a list of Baseline upload templates for maintenance.
	 *
	 * @param data the current run data
	 * @return the HTML form
	 */
	public ElementContainer maintainTemplateList(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		// The main element which will be returned to the caller
		ElementContainer root = new ElementContainer();
		// The form for the search criteria
		Form searchForm = null;
		Table searchTable = null;
		// The table containing the list of values and their headers
		Table topTable = null;
		Table listTable = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		StringBuilder query = new StringBuilder();
		String language = user.getLanguage();
		String orderCol = data.getParameters().getString(TechnicalResourceProvider.ORDER_COLUMN);
		String orderType = data.getParameters().getString(TechnicalResourceProvider.ORDER_TYPE);
		String searchName = data.getParameters().getString(PARAMETER_UTEMPLATE_NAME);
		String operation = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		boolean isOperationTemplateIP =  StringUtils.equals(BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_IP , operation);
		boolean isOperationTemplatePO =  StringUtils.equals(BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_MAINTAIN_PO , operation);
		String templateProductCode = isOperationTemplateIP ? BusinessCodes.N001_IP : BusinessCodes.N001_IN;
		String productCode = isOperationTemplatePO ? BusinessCodes.N001_PO : templateProductCode ;
		
		// SEARCH FORM ----------- We first build the table which will contain the search form input
		// fields:
		searchTable = new Table().setCellSpacing(CELLSPACING_0)
				.setCellPadding(CELLPADDING_0)
				.setBorder(BORDER_0);
		if (JetspeedResources.getBoolean(ListDef.SHOW_HINT, true))
		{
			searchTable.addElement(new TR().addElement(new TD().addElement(NBSP)))
					.addElement(
							new TR().addElement(
									new TD().setColSpan(2)
											.addElement(
													new Font()
															.addElement(
																	Localization.getGTPString(
																			language,
																				"LIST_HELP_SDATA"))
															.setStyle(FONT_SIZE_8))));
		}
		searchTable.addElement(new TR().addElement(new TD().addElement(NBSP)))
				.addElement(
						new TR().addElement(
								new TD().setNoWrap(true)
										.addElement(
												Localization.getGTPString(language, FILE_FORMAT_NAME)
														+ ":&nbsp;"))
								.addElement(
										new TD().addElement(
												new Input().setName(PARAMETER_UTEMPLATE_NAME)
														.setValue(
																searchName != null
																		? SecurityUtils
																				.encodeHTML(searchName)
																		: EMPTY_STRING))))
				.addElement(new TR().addElement(new TD().addElement(NBSP)))
				.addElement(
						new TR().addElement(
								new TD().setColSpan(2)
										.addElement(
												new Input().setName(SUBMIT)
														.setType("SUBMIT")
														.setValue(
																Localization.getGTPString(
																		language,
																			ACTION_USER_SEARCH)))));
		searchForm = completeForm(data, new ElementContainer(searchTable));
		// RESULT LIST ----------- And we build the list
		try
		{
			// Get a connection
			con = PoolBrokerService.getConnection();
			// Prepare the list of Banks
			topTable = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_0)
					.setCellSpacing(CELLSPACING_0)
					.setBorder(BORDER_0)
					.setWidth("100%");
			listTable = new Table().setBgColor(COLOR_BORDER_LIST)
					.setCellPadding(CELLPADDING_3)
					.setCellSpacing("1")
					.setBorder(BORDER_0)
					.setWidth("100%");
			TBody list = new TBody();
			// Define the anchors of each line
			final IMG imageUp = new IMG(ImageResourceProvider.getImage(IMG_UP)).setBorder(0);
			imageUp.setTitle(Localization.getGTPString(language, "SORT_ASC"));
			final IMG imageDown = new IMG(ImageResourceProvider.getImage(IMG_DOWN)).setBorder(0);
			imageDown.setTitle(Localization.getGTPString(language, "SORT_DESC"));
			A anchorNameAsc = buildAnchorSort(EMPTY_STRING, data, "2", "asc").addElement(imageUp);
			A anchorNameDesc = buildAnchorSort(EMPTY_STRING, data, "2", "desc").addElement(imageDown);
			A anchorDescriptionAsc = buildAnchorSort(EMPTY_STRING, data, "3", "asc").addElement(imageUp);
			A anchorDescriptionDesc = buildAnchorSort(EMPTY_STRING, data, "3", "desc")
					.addElement(imageDown);
			A anchorFlagExecutableAsc = buildAnchorSort(EMPTY_STRING, data, "4", "asc")
					.addElement(imageUp);
			A anchorFlagExecutableDesc = buildAnchorSort(EMPTY_STRING, data, "4", "desc")
					.addElement(imageDown);
			list.addElement(
					new TR().setBgColor(COLOR_ROW_LIST_TITLE)
							.addElement(
									new TD().setAlign(TD_ALIGN_MIDDLE)
											.setWidth("30%")
											.setNoWrap(true)
											.addElement(anchorNameAsc)
											.addElement(
													new Font()
															.addElement(
																	NBSP
																			+ Localization.getGTPString(
																					language,
																						FILE_FORMAT_NAME)
																				+ NBSP)
															.setStyle(FONT_SIZE_8))
											.addElement(anchorNameDesc))
							.addElement(
									new TD().setAlign(TD_ALIGN_MIDDLE)
											.setWidth("65%")
											.setNoWrap(true)
											.addElement(anchorDescriptionAsc)
											.addElement(
													new Font().addElement(
															NBSP
																	+ Localization.getGTPString(
																			language,
																				"FILE_FORMAT_DESCRIPTION")
																		+ NBSP)
															.setStyle(FONT_SIZE_8))
											.addElement(anchorDescriptionDesc))
							.addElement(
									new TD().setAlign(TD_ALIGN_MIDDLE)
											.setWidth("65%")
											.setNoWrap(true)
											.addElement(anchorFlagExecutableAsc)
											.addElement(
													new Font().addElement(
															NBSP
																	+ Localization.getGTPString(
																			language,
																				"FILE_FORMAT_RELEASED_FLAG")
																		+ NBSP)
															.setStyle(FONT_SIZE_8))
											.addElement(anchorFlagExecutableDesc))
							.addElement(
									new TD().setAlign(TD_ALIGN_MIDDLE)
											.setWidth("5%")
											.setNoWrap(true)
											.addElement(NBSP)));
			// Create query string
			query = new StringBuilder();
			// select
			query.append("select upload_template_id, name, description, executable");
			query.append(" from gtp_baseline_upload_template ");
			query.append(" where company_id = ? ");
			query.append(" and product_code = ? ");
			
			java.util.List<Object> bindvalues = new ArrayList<Object>();
			bindvalues.add(user.getCompanyId());
			bindvalues.add(productCode);
			// We check if there are some additional parameters (inherited from the search form)
			if ((searchName != null) && !(EMPTY_STRING.equals(searchName)))
			{
				query.append(" and UPPER(name) like ? ");
				//query.append(
				//		ConvertTools.prepareStringForQuery(searchName.replace('*', '%').toUpperCase()));
				//query.append("%' ");
				bindvalues.add(ConvertTools.prepareStringForQuery(searchName.replace('*', '%').toUpperCase()) + "%");
			}
			// Add the order by statement based on the parameters
			if ((orderCol != null) && !(EMPTY_STRING.equals(orderCol)))
			{
				query.append(" order by ");
				query.append(orderCol);
			}
			if ((orderType != null) && !(EMPTY_STRING.equals(orderType)))
			{
				query.append(" ");
				query.append(orderType);
			}
			pstmt = con.prepareStatement(query.toString());
			Utils.bindValueToPreparedStatement(pstmt, bindvalues);
			rset = pstmt.executeQuery();
			int modulo = 0;
			while (rset.next())
			{
				String templateId = rset.getString(1);
				String name = rset.getString(2);
				String description = rset.getString(3);
				String executable = rset.getString(4);
				String color = (modulo == 0 ? ColorResourceProvider.getBackGroundList1()
						: ColorResourceProvider.getBackGroundList2());
				modulo = modulo == 0 ? 1 : 0;
				// build action's URLs open
				IMG aModify = new IMG(ImageResourceProvider.getImage(IMG_EDIT)).setBorder(0);
				aModify.setTitle(Localization.getGTPString(language, ACTION_USER_MODIFY));
				RequestParametersSet paramsSet = (new RequestParametersSet())
						.add(new RequestParameter(TechnicalResourceProvider.OPERATION_CODE, operation))
						.add(new RequestParameter(TechnicalResourceProvider.FEATURE_ID, SecurityUtils.encodeHTML(templateId)))
						.add(new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE, productCode));
				A anchorModify = AnchorBuilder.newPOSTAnchor(aModify, data.getScreen(), paramsSet);
				// delete
				IMG aDelete = new IMG(ImageResourceProvider.getImage(IMG_TRASH)).setBorder(0);
				aModify.setTitle(Localization.getGTPString(language, ACTION_USER_DELETE));
				paramsSet = new RequestParametersSet();
				paramsSet.add(
						new RequestParameter(TechnicalResourceProvider.OPERATION_CODE,
								BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_DELETE));
				paramsSet.add(new RequestParameter(TechnicalResourceProvider.FEATURE_ID, templateId));
				paramsSet.add(new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE, productCode));
				A anchorDelete = new A()
						.setHref(
								"javascript:misys.confirmDelete('"
										+ ConvertTools.filterString(name)
											+ "',"
											+ AnchorBuilder.newPOSTArguments(data.getScreen(), paramsSet)
											+ ')')
						.addElement(aDelete);
				// copy
				IMG aCopy = new IMG(ImageResourceProvider.getImage("COPY")).setBorder(0);
				aCopy.setTitle(Localization.getGTPString(language, ACTION_USER_COPY));
				RequestParametersSet paramsSetcopy = (new RequestParametersSet())
						.add(new RequestParameter(TechnicalResourceProvider.OPERATION_CODE, operation))
						.add(new RequestParameter(TechnicalResourceProvider.FEATURE_ID, templateId))
						.add(
								new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
										BindingCodesResourceProvider.OPTION_EXISTING))
						.add(new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE, productCode));
				A anchorCopy = AnchorBuilder.newPOSTAnchor(aCopy, data.getScreen(), paramsSetcopy);
				list.addElement(
						new TR().setBgColor(color)
								.addElement(
										new TD().setAlign(TD_ALIGN_LEFT)
												.setNoWrap(true)
												.addElement(
														new Font()
																.addElement(
																		name != null
																				? SecurityUtils
																						.encodeHTML(name)
																				: NBSP)
																.setStyle(FONT_SIZE_8)))
								.addElement(
										new TD().setAlign(TD_ALIGN_LEFT)
												.setNoWrap(true)
												.addElement(
														new Font().addElement(
																description != null
																		? SecurityUtils
																				.encodeHTML(description)
																		: NBSP)
																.setStyle(FONT_SIZE_8)))
								.addElement(
										new TD().setAlign(TD_ALIGN_MIDDLE)
												.setNoWrap(true)
												.addElement(
														new Font().addElement(
																Localization.getDecode(
																		language,
																			"N034",
																			executable)))
												.setStyle(FONT_SIZE_8)))
						.addElement(
								new TD().setAlign(TD_ALIGN_MIDDLE)
										.setNoWrap(true)
										.setWidth("1%")
										.addElement(anchorModify)
										.addElement(anchorDelete)
										.addElement(anchorCopy));
			}
			listTable.addElement(list);
			// We encapsulate the table in the surrounding table to have the cross-browser framing effect
			topTable.addElement(
					new TBody().addElement(new TR().addElement(new TD().addElement(listTable))));
			// We add the search form
			root.addElement(searchForm);
			root.addElement(new P());
			rset.close();
			pstmt.close();
			pstmt = null;
		}
		catch (Exception e)
		{
			query = (query.length() == 0 ? query.append("??") : query);
			String error = "Change upload parameters (" + query.toString() + ").";
			LOG.error(error, e);
			return new GTPException(data, error, e).toECS(language, LIST_ERROR_MSG);
		}
		finally
		{
			Utils.closeResources(con, pstmt, rset);
		}
		// And top the table
		root.addElement(topTable);
		// And finally the add anchor
		RequestParametersSet paramsAddSet = (new RequestParametersSet())
				.add(new RequestParameter(TechnicalResourceProvider.OPERATION_CODE, operation))
				.add(
						new RequestParameter(TechnicalResourceProvider.OPTION_CODE,
								BindingCodesResourceProvider.OPTION_SCRATCH))
				.add(new RequestParameter(TechnicalResourceProvider.PRODUCT_CODE, productCode));
		IMG aAdd = new IMG(ImageResourceProvider.getImage(FORMPLUS)).setBorder(0);
		aAdd.setTitle(Localization.getGTPString(language, ACTION_USER_ADD));
		aAdd.addElement(new BR()).addElement(Localization.getGTPString(language, ACTION_USER_ADD));
		A anchorAdd = AnchorBuilder.newGETAnchor(aAdd, data.getScreen(), paramsAddSet);
		root.addElement(new P().addElement(new Center(anchorAdd)));
		return root;
	}

	/**
	 * Saves a Baseline upload template.
	 *
	 * @param data the current run data
	 * @return the HTML form
	 */
	public ElementContainer saveTemplate(RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		String operationCode = data.getParameters().getString(TechnicalResourceProvider.OPERATION_CODE);
		String productCode = data.getParameters().getString(TechnicalResourceProvider.PRODUCT_CODE);
		ElementContainer root;
		root = new ElementContainer();
		Object[] args =
		{ Localization.getGTPString(language, "FEATURES_UPLOAD_FORMAT"),
				Localization.getGTPString(language, "FEATURES_ACTION_SAVE") };
		// Get the document data
		String xmlString;
		// Decrypt the data if cryptography enabled
		try
		{
			xmlString = Crypto.decrypt(data);
		}
		catch (DataBackendException de)
		{
			LOG.error(Localization.getGTPString(language, RETRIEVE_ERROR_MSG), de);
			return new GTPException(de).toECS(user.getLanguage(), RETRIEVE_ERROR_MSG);
		}
		catch (TurbineSecurityException te)
		{
			LOG.error(Localization.getGTPString(language, RETRIEVE_ERROR_MSG), te);
			return new GTPException(te).toECS(user.getLanguage(), RETRIEVE_ERROR_MSG);
		}
		try
		{
			UploadTemplate uploadTemplate = UploadTemplate.getFromXMLInstance(xmlString);
			uploadTemplate.getCompany_id().setValue(Integer.valueOf(((GTPUser) data.getUser()).getCompanyId()));
	                // Customisation Start
			if (uploadTemplate.getProduct_code().getValue().equals(PAYMENT_TEMPALTE) || 
					uploadTemplate.getProduct_code().getValue().equals(CASHIER_ORDER_TEMPALTE) || 
					uploadTemplate.getProduct_code().getValue().equals(DEMAND_DRAFT_TEMPALTE))
			{
				if(ValidateBulkUploadTemplate.ValidateTemplateBulkUpload(uploadTemplate.getDefinition().getStringValue(), uploadTemplate.getProduct_code().getStringValue())== false)
				{
					
					root.addElement(MessageFormat.format(
							Localization.getGTPString(language, "FEATURES_ACTION_KO_FORMAT"),
								args));

					return new ElementContainer(new ClearElement(root.toString()));
				}
			}
			else if (BusinessCodes.N001_IN.equals(productCode)
					&& BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_SAVE.equals(operationCode))
			{
				uploadTemplate.getInvoice_type().setValue(BusinessCodes.N047_ISO_INVOICE);
			}
			else if (BusinessCodes.N001_IP.equals(productCode)
					&& BindingCodesResourceProvider.OPERATION_UPLOAD_TEMPLATE_SAVE.equals(operationCode))
			{
				uploadTemplate.getInvoice_type().setValue(BusinessCodes.N047_ISO_INVOICE);
			}
			else if (BusinessCodes.N001_IN.equals(productCode)
					&& BindingCodesResourceProvider.OPERATION_SIMPLIFIED_IN_UPLOAD_TEMPLATE_SAVE
							.equals(operationCode))
			{
				uploadTemplate.getInvoice_type().setValue(BusinessCodes.N047_SIMPLIFIED_INVOICE);
			}
			else if (BusinessCodes.N001_IP.equals(productCode)
					&& BindingCodesResourceProvider.OPERATION_SIMPLIFIED_IP_UPLOAD_TEMPLATE_SAVE
							.equals(operationCode))
			{
				uploadTemplate.getInvoice_type().setValue(BusinessCodes.N047_SIMPLIFIED_INVOICE);
			}
			else
			{
				uploadTemplate.getInvoice_type().setValue(null);
			}
			//Customisation end
			uploadTemplate.save();
		}
		catch (Exception e)
		{
			String rootCauseMsg = MessageFormat
					.format(Localization.getGTPString(language, "FEATURES_ACTION_KO"), args);
			LOG.error(rootCauseMsg, e);
			// Exception.
			root.addElement(rootCauseMsg);
			return new ElementContainer(new ClearElement(root.toString()));
		}
		// All done.
		root.addElement(
				MessageFormat.format(Localization.getGTPString(language, "FEATURES_ACTION_OK"), args));
		return new ElementContainer(new ClearElement(root.toString()));
	}
}
