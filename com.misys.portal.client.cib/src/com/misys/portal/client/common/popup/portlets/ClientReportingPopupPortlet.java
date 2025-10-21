/*
 * Copyright (c) 2000-2012 Misys.  All rights reserved.
 *
 * Author: Cedric Vaniez
 * Created on 9 feb. 2004
 *
 */

package com.misys.portal.client.common.popup.portlets;

import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Hashtable;

import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang.StringUtils;

import org.apache.ecs.ConcreteElement;
import org.apache.ecs.ElementContainer;
import org.apache.ecs.html.Button;
import org.apache.ecs.html.Div;
import org.apache.turbine.services.InstantiationException;
import org.apache.turbine.services.TurbineServices;
import org.apache.turbine.util.RunData;
import org.apache.turbine.util.parser.ParameterParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.misys.portal.cib.report.processor.se.ChequeInquiryRecordxml;
import com.misys.portal.cib.common.actions.GetAdviseAndSwiftConfirmation;
import com.misys.portal.common.localization.Localization;
import com.misys.portal.common.resources.BindingCodesResourceProvider;
import com.misys.portal.common.resources.TechnicalResourceProvider;
import com.misys.portal.common.resources.URLAliasesResourceProvider;
import com.misys.portal.common.services.XSLTService;
import com.misys.portal.common.tracer.GTPException;
import com.misys.portal.product.util.MasterProductFile;
import com.misys.portal.product.util.ProductTool;
import com.misys.portal.product.util.TransactionProductFile;
import com.misys.portal.product.util.builder.ProductFactory;
import com.misys.portal.security.GTPSecurity;
import com.misys.portal.security.GTPUser;
import com.misys.portal.services.db.PoolBrokerService;
import com.misys.portal.services.resources.PortalResources;

/**
 * This portlet builds all popup screen contents.
 */
public class ClientReportingPopupPortlet extends
		com.misys.portal.common.popup.portlets.ReportingPopupPortlet
{
	private static final Logger LOG = LoggerFactory.getLogger(ClientReportingPopupPortlet.class);

	public ConcreteElement getContent(final RunData data)
	{
		GTPUser user = (GTPUser) data.getUser();
		ParameterParser params = data.getParameters();

		String productCode = params.getString(TechnicalResourceProvider.PRODUCT_CODE);
		String refId = params.getString(TechnicalResourceProvider.REFERENCE_ID);
		String tnxId = params.getString(TechnicalResourceProvider.TRANSACTION_ID);
		String titleCode = params.getString(TechnicalResourceProvider.TITLE_CODE);
		String option = params.getString(TechnicalResourceProvider.OPTION_CODE);
		String type = "";
		if("EXPORT_PDF_FULL".equals(option))
		{
			if("111".equals(tnxId))
			{
				type = "dr";
			}
			else if("222".equals(tnxId))
			{
				type = "cr";
			}
			else if("333".equals(tnxId))
			{
				type = "sw";
			}
		}
		if(tnxId == null)
		{
			tnxId = "";
		}
		
		if(tnxId.contains("_COCQI"))
		{
			ChequeInquiryRecordxml chqinq = new ChequeInquiryRecordxml();
			
			String chq_no = refId.split("_")[1];
			String ac_no = tnxId.split("_")[0];
			String chq_type = tnxId.split("_")[2];
			
			String chqxml = "";
			
			chqxml = chqinq.GetChequeInquiryRecordXML(chq_no, ac_no, chq_type);
			
			
			LOG.info( refId);

			if (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_FULL.equals(option)
					|| (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_DETAILS.equals(option))
						|| (BindingCodesResourceProvider.OPTION_PRODUCT_PDF_SUMMARY.equals(option)))
			{
				String fileName = "Cheque_" + ac_no + "_" + chq_no;
				String stylesheetURL = URLAliasesResourceProvider.STYLESHEET_CHEQUE_INQ_FO_URL;
				try
				{
					GeneratePDFFile(data, chqxml, stylesheetURL, fileName);
				}
				catch (IOException e)
				{
					try
					{
						throw new GTPException(data, "ReportingPopup, unable to retrieve output stream", e);
					}
					catch (GTPException e1)
					{
						return null;
					}
				}
				data.declareDirectResponse();
				return null;
			}
			else
			{
				String stylesheetURL = URLAliasesResourceProvider.STYLESHEET_CHEQUE_INQ_URL;
				return GenerateReportingPopup(data, chqxml, stylesheetURL, refId, tnxId);
			}
		}
		else if (refId.contains("_cr")
				|| refId.contains("_dr")
					|| refId.contains("_sw"))
		{
			GetAdviseAndSwiftConfirmation AdviceToXml = new GetAdviseAndSwiftConfirmation();

			String stylesheetURL = URLAliasesResourceProvider.STYLESHEET_AC_STMT_ADVICE_URL;
			LOG.info(refId);

			String refID = refId.split("_")[0];
			String adviseType = refId.split("_")[1];
			String xml = null;
			try
			{
				xml = AdviceToXml.GetAdviseAndSwiftConfirmationXmlPreview(refID, adviseType, user);

			}
			catch (Exception e1)
			{
				LOG.error( e1.getMessage().toString());
			}


			return GenerateReportingPopup(data, xml, stylesheetURL, refID, tnxId);

		}
		else if (StringUtils.isNotEmpty(type) && ("cr".equals(type)
				|| "dr".equals(type)
					|| "sw".equals(type)))
		{
			GetAdviseAndSwiftConfirmation AdviceToXml = new GetAdviseAndSwiftConfirmation();

			try
			{
				String xmlBuffer;
				String styleSheet = URLAliasesResourceProvider.STYLESHEET_AC_STMT_ADVICE_FO_URL;
				String fileName = tnxId + "_" + refId;
				try
				{
					xmlBuffer = AdviceToXml.GetAdviseAndSwiftConfirmationXml(refId, type, user);
				}
				catch (Exception e)
				{
					try
					{
						throw new GTPException(data, "ReportingPopup, unable to retrieve output stream",
								e);
					}
					catch (GTPException e1)
					{
						return null;
					}
				}
				
				GeneratePDFFile(data, xmlBuffer, styleSheet, fileName);
			}
			catch (IOException e)
			{
				try
				{
					throw new GTPException(data, "ReportingPopup, unable to retrieve output stream", e);
				}
				catch (GTPException e1)
				{
					return null;
				}
			}

			data.declareDirectResponse();
			return null;

		}
		else
		{
			if ((tnxId == null) || ("".equals(tnxId)))
			{
				TransactionProductFile clienttnxFile = null;
				try
				{
					clienttnxFile = ProductFactory.newTransactionProductFile(productCode);
					MasterProductFile clientmasterFile = ProductFactory.newMasterProductFile(productCode);
					clientmasterFile.retrieveFileFromExisting(refId);
					String Query = "";
					/*Query = "SELECT a.tnx_id FROM " + clienttnxFile.getProduct().getDatabaseTableName().toString() + " a WHERE ((a.ref_id = '" + refId + "' AND a.product_code = '" + productCode + "')) " + 
								   "AND (a.product_code = '" + productCode + "') AND (a.company_id = " + user.getCompanyId() + ") AND (a.tnx_stat_code NOT IN ('05', '06') OR (a.inp_dttm IS NOT NULL AND a.tnx_stat_code IN ('05', '06'))) AND " +
								   "(a.entity = " + clientmasterFile.getProduct().getEntity().getValue().toString() + ") AND (a.tnx_stat_code = '04' OR a.prod_stat_code = '18') AND (a.tnx_stat_code <> '11')";
					*/
					// Query = "SELECT a.tnx_id FROM " +
					// clienttnxFile.getProduct().getDatabaseTableName().toString() +
					// " a WHERE ((a.ref_id = ? AND a.product_code = ?)) " +
					// "AND (a.product_code = ?) AND (a.company_id = ?) AND (a.tnx_stat_code NOT IN ('05', '06') OR (a.inp_dttm IS NOT NULL AND a.tnx_stat_code IN ('05', '06'))) AND "
					// +
					// "(a.entity = ?) AND (a.tnx_stat_code = '04' OR a.prod_stat_code = '18') AND (a.tnx_stat_code <> '11')";
	
					// Changes by FK
					
					if(GTPSecurity.isBank(data))
					{
						Query = "SELECT a.tnx_id FROM "
								+ clienttnxFile.getProduct().getDatabaseTableName().toString()
									+ " a WHERE ((a.ref_id = ? AND a.product_code = ?)) "
									+ "AND (a.product_code = ?) AND (a.tnx_stat_code NOT IN ('05', '06') OR (a.inp_dttm IS NOT NULL AND a.tnx_stat_code IN ('05', '06'))) AND "
									+ " (a.tnx_stat_code = '04' OR a.prod_stat_code = '18') AND (a.tnx_stat_code <> '11')";
					}
					else
					{
						Query = "SELECT a.tnx_id FROM "
								+ clienttnxFile.getProduct().getDatabaseTableName().toString()
									+ " a WHERE ((a.ref_id = ? AND a.product_code = ?)) "
									+ "AND (a.product_code = ?) AND (a.company_id = ?) AND (a.tnx_stat_code NOT IN ('05', '06') OR (a.inp_dttm IS NOT NULL AND a.tnx_stat_code IN ('05', '06'))) AND "
									+ " (a.tnx_stat_code = '04' OR a.prod_stat_code = '18') AND (a.tnx_stat_code <> '11')";

					}
					Connection con = PoolBrokerService.getConnection();
	
					PreparedStatement pstmt = con.prepareStatement(Query.toString());
					pstmt.setString(1, refId);
					pstmt.setString(2, productCode);
					pstmt.setString(3, productCode);
					if(!GTPSecurity.isBank(data))
					{
						pstmt.setInt(4, user.getCompanyId());
					}
						// pstmt.setString(5, clientmasterFile.getProduct().getEntity().getValue().toString());
	
					ResultSet rset = pstmt.executeQuery();
					if (rset.next())
					{
						tnxId = rset.getString(1);
						params.add(TechnicalResourceProvider.TRANSACTION_ID, tnxId);
					}
	
					PoolBrokerService.releaseConnection((Connection) con);
	
				}
				catch (GTPException gtpException)
				{
					LOG.debug( gtpException.getMessage());
				}
				catch (Exception e)
				{
					LOG.debug( e.getMessage());
				}
			}
	
			return super.getContent(data);
		}
	}

	private void GeneratePDFFile(RunData data, String xmlBuffer, String styleSheet, String fileName) throws IOException 
	{
		
		try
		{
			OutputStream httpOutput = data.getResponse().getOutputStream();
			ProductTool.PDFProductDoBuild(data, xmlBuffer, styleSheet, httpOutput, fileName);
		}
		catch (GTPException e)
		{
			LOG.debug( " GeneratePDFResponse Method " + e.getMessage());
		}
		
	}
	
	private ConcreteElement GenerateReportingPopup(RunData data, String xmlfile, String stylesheetURL, String refIDoption, String txnidoption)
	{
		GTPUser user = (GTPUser) data.getUser();
		String language = user.getLanguage();
		ElementContainer root = new ElementContainer();
		Div tnxSummaryDiv = new Div();
		tnxSummaryDiv.setID("tnxSummary");
		
		// tnxSummaryDiv.addElement(ProductTool.parseToECS(productFile, data, stylesheet, dic));
		// parse file
		String content = null;
		try
		{
			content = ((XSLTService) TurbineServices.getInstance().getService(
					XSLTService.SERVICE_NAME)).transform(
					new StreamSource(new StringReader(xmlfile)),
						PortalResources.getResource(stylesheetURL),
						new Hashtable());
		}
		catch (InstantiationException e)
		{
			LOG.error( e.getMessage().toString());
		}
		catch (IOException e)
		{
			LOG.error( e.getMessage().toString());
		}
		catch (Exception e)
		{
			LOG.error( e.getMessage().toString());
		}
		tnxSummaryDiv.addElement(content);

		// TR tableRow = new TR();
		Div toolsDiv = new Div();
		toolsDiv.setClass("menu widgetContainer");
		// sb.append("<button dojoType=\"dijit.form.Button\" type=\"button\" onClick=\"misys.popup.showSummary('export', 'FULL', '"
		// + transferId + "','" + type + "','FT');\">Download PDF</button>");
		String onclick = "misys.popup.showSummary('export', 'FULL', '"
				+ refIDoption
					+ "','"
					+ txnidoption
					+ "','FT')";

		Button exportTransactionButton = new Button();
		exportTransactionButton.addAttribute("dojoType", "dijit.form.Button");
		exportTransactionButton.addAttribute("onclick", onclick);

		exportTransactionButton.addElement(Localization.getGTPString(language, "ACTION_USER_PDF"));
		toolsDiv.addElement(exportTransactionButton);

		Button printButton = new Button();
		printButton.addAttribute("dojoType", "dijit.form.Button");
		printButton.addAttribute("onclick", "javascript:misys.popup.showSummary('print')");
		printButton.addElement(Localization.getGTPString(language, "ACTION_USER_PRINT"));
		toolsDiv.addElement(printButton);

		Button closeButton = new Button();
		closeButton.addAttribute("dojoType", "dijit.form.Button");
		closeButton.addAttribute("onclick", "javascript:misys.popup.showSummary('close')");
		closeButton.addElement(Localization.getGTPString(language, "ACTION_USER_CLOSE"));
		toolsDiv.addElement(closeButton);

		Div mainDiv = new Div();
		mainDiv.setID("mainDiv");
		mainDiv.addElement(toolsDiv);

		// Copy the main part of the page as prepared above with the
		// mainTD object
		mainDiv.addElement(tnxSummaryDiv);

		// root.addElement(topTable);
		root.addElement(mainDiv);

		return root;
	}
}
