package com.misys.portal.common.ajax.actions;

import org.apache.turbine.util.RunData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.tempuri.AdviseDetailsObj;
import org.tempuri.GetAdviceDetailsDocument;
import org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails;
import org.tempuri.GetAdviceDetailsResponseDocument;

import com.cibeg.www.crdr_advise.FundsStub;
import com.cibeg.www.esb.common.v2_0.enums.TransferAdviceTypeEnum.Enum;
import com.cibeg.www.esb.financial.objects.v2_0.remittances.AdviceInfoType;
import com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType;
import com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRsType;
import com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceRequestDocument;
import com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument;
import com.cibeg.www.swiftconfirmation.ESB_RemittanceTransactionStub;
import com.misys.portal.cib.common.utility.ESBRemittanceTransaction11;
import com.misys.portal.cib.common.utility.Funds11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.core.util.JetspeedResources;

/**
 * Ajax action to get the additional posting details if the details exists
 */

public class GetAdviseAndSwiftAction extends AjaxAction
{
	private static final Logger LOG = LoggerFactory.getLogger(GetAdviseAndSwiftAction.class);

	String URL_SWIFT_CONFIRMATION = JetspeedResources.getString("SWIFT_CONFIRMATION_URL");

	String URL_DR_CR_ADVICE = JetspeedResources.getString("DR_CR_ADVICE_URL");

	public void doPerform(RunData data) throws Exception
	{
		String response = null;
		String transferId = data.getParameters().getString("ref_id");
		String type = data.getParameters().getString("type");
		
		try
		{
			if (type.equals("dradvise") || type.equals(new String("111")))
			{

				Funds11 DrAdv = new Funds11(URL_DR_CR_ADVICE);
				GetAdviceDetails DrAdvDet = GetAdviceDetails.Factory.newInstance();
				GetAdviceDetailsDocument DrAdvDetDoc = GetAdviceDetailsDocument.Factory.newInstance();
				GetAdviceDetailsResponseDocument DrAdvDetResDoc = GetAdviceDetailsResponseDocument.Factory.newInstance();
				// AdvDet.setSRVCID("");
				// AdvDet.setCHNLCODE("P2P");
				// AdvDet.setMSGID("GE.HEADER.ID");
				// AdvDet.setTOKENID("1");
				DrAdvDet.setADVICETYPE("DSlip");
				DrAdvDet.setCONTRACTID(transferId);
				DrAdvDetDoc.setGetAdviceDetails(DrAdvDet);
				LOG.info( "Type = "+type+ " \n Request Body = " +DrAdvDetDoc.toString());
				DrAdvDetResDoc = DrAdv.getAdviceDetails(DrAdvDetDoc);
				LOG.info( "Type = "+type+ " \n Response Body = " +DrAdvDetResDoc.toString());
				AdviseDetailsObj DrAdObj = DrAdvDetResDoc.getGetAdviceDetailsResponse()
						.getGetAdviceDetailsResult();
				// response = AdObj.getADVICEDETAILS().toString();
				StringBuilder sb = new StringBuilder();
				if (DrAdObj != null && !DrAdObj.toString().equals(""))
				{
					// sb.append("<button dojoType=\"dijit.form.Button\" type=\"button\" onClick=\"misys.popup.showSummary('export', 'FULL', '"
					// + transferId + "','" + type + "','FT');\">Download PDF</button>");
					String[] DrAdvDetailArr = DrAdObj.getADVICEDETAILS().toString().split("\\|");
					String AdvDetail = "";
					for (int i = 0; i < DrAdvDetailArr.length; i++)
					{
						if (!DrAdvDetailArr[i].trim().equals(""))
							AdvDetail = AdvDetail + DrAdvDetailArr[i] + "\n";
					}
					sb.append("<advise>");
					sb.append("<pre>");
					sb.append(AdvDetail);
					sb.append("</pre>");
					sb.append("</advise>");
					response = sb.toString();
				}
				else
				{
					sb.append("<advise>");
					sb.append("<pre>");
					sb.append("Debit Advice not Found");
					sb.append("</pre>");
					sb.append("</advise>");
					response = sb.toString();
				}
				// response = "DR Advise Web Service Call where ref_id = "+transferId;

			}
			else if (type.equals("cradvise")|| type.equals(new String("222")))
			{
				FundsStub CrAdv = new FundsStub(URL_DR_CR_ADVICE);
				GetAdviceDetails CrAdvDet = GetAdviceDetails.Factory.newInstance();
				GetAdviceDetailsDocument CrAdvDetDoc = GetAdviceDetailsDocument.Factory.newInstance();
				GetAdviceDetailsResponseDocument CrAdvDetResDoc = GetAdviceDetailsResponseDocument.Factory.newInstance();
				// AdvDet.setSRVCID("");
				// AdvDet.setCHNLCODE("ex.P2P");
				// AdvDet.setMSGID("GE.HEADER.ID");
				// AdvDet.setTOKENID("1");
				CrAdvDet.setADVICETYPE("CSlip");
				CrAdvDet.setCONTRACTID(transferId);
				CrAdvDetDoc.setGetAdviceDetails(CrAdvDet);
				LOG.info( "Type = "+type+ " \n Request Body = " +CrAdvDetDoc.toString());
				CrAdvDetResDoc = CrAdv.getAdviceDetails(CrAdvDetDoc);
				AdviseDetailsObj CrAdObj = CrAdvDetResDoc.getGetAdviceDetailsResponse()
						.getGetAdviceDetailsResult();
				// response = AdObj.getADVICEDETAILS().toString();
				StringBuilder sb = new StringBuilder();
				if (CrAdObj != null && !CrAdObj.toString().equals(""))
				{
					// sb.append("<button dojoType=\"dijit.form.Button\" type=\"button\" onClick=\"misys.popup.showSummary('export', 'FULL', '"
					// + transferId + "','" + type + "','FT');\">Download PDF</button>");
					// sb.append("<span class=\"dijit dijitReset dijitInline dijitButton\" dir=\"ltr\" widgetid=\"dijit_form_Button_1\"><span class=\"dijitReset dijitInline dijitButtonNode\" dojoattachevent=\"ondijitclick:_onButtonClick\"><span class=\"dijitReset dijitStretch dijitButtonContents\" dojoattachpoint=\"titleNode,focusNode\" role=\"button\" aria-labelledby=\"dijit_form_Button_1_label\" id=\"dijit_form_Button_1\" tabindex=\"0\"><span class=\"dijitReset dijitInline dijitIcon\" dojoattachpoint=\"iconNode\"></span><span class=\"dijitReset dijitToggleButtonIconChar\"></span><span class=\"dijitReset dijitInline dijitButtonText\" id=\"dijit_form_Button_1_label\" dojoattachpoint=\"containerNode\">Print</span></span></span><input type=\"button\" value=\"\" class=\"dijitOffScreen\" tabindex=\"-1\" dojoattachpoint=\"valueNode\"></span>");

					String[] CrAdvDetailArr = CrAdObj.getADVICEDETAILS().toString().split("\\|");
					String AdvDetail = "";
					for (int i = 0; i < CrAdvDetailArr.length; i++)
					{
						if (!CrAdvDetailArr[i].trim().equals(""))
							AdvDetail = AdvDetail + CrAdvDetailArr[i] + "\n";
					}
					sb.append("<pre>");
					sb.append(AdvDetail);
					sb.append("</pre>");
					response = sb.toString();
				}
				else
				{
					sb.append("<pre>");
					sb.append("Credit Advice not Found");
					sb.append("</pre>");
					response = sb.toString();
				}
				// response = "Credit Advise Web Service Call where ref_id = "+transferId;
			}
			else if (type.equals("swift_confirmation")|| type.equals(new String("333")))
			{
				ESBRemittanceTransaction11 remetStub = null;
				remetStub = new ESBRemittanceTransaction11(URL_SWIFT_CONFIRMATION);
				RetrieveRemittanceAdviceRequestDocument reqDoc = RetrieveRemittanceAdviceRequestDocument.Factory.newInstance();
				RetrieveRemittanceAdviceResponseDocument resDoc = RetrieveRemittanceAdviceResponseDocument.Factory.newInstance();
				com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType retrieveRemittanceAdviceRequest = com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType.Factory.newInstance();
				retrieveRemittanceAdviceRequest.setTransferId(transferId);
				com.cibeg.www.esb.common.v5_0.enums.TransferAdviceTypeEnum.Enum adviseType = com.cibeg.www.esb.common.v5_0.enums.TransferAdviceTypeEnum.Enum.forString("MT103");
				retrieveRemittanceAdviceRequest.setAdviceType(adviseType);
				reqDoc.setRetrieveRemittanceAdviceRequest(retrieveRemittanceAdviceRequest);
				com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
				WebServiceUtil.fillMsgHeader(msgHdr1);
				LOG.info( reqDoc.toString());
				resDoc = remetStub.remittanceadvice(reqDoc, msgHdr1);
				LOG.info( resDoc.toString());
				com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType responseSwift = resDoc.getRetrieveRemittanceAdviceResponse();
				com.cibeg.www.esb.financial.objects.v5_0.remittances.AdviceInfoType adviceInfo = responseSwift.getAdviceInfo();
				StringBuilder sb = new StringBuilder();
				if (adviceInfo != null && !adviceInfo.getSWIFTMsg().toString().equals(""))
				{
					// sb.append("<button dojoType=\"dijit.form.Button\" type=\"button\" onClick=\"misys.popup.showSummary('export', 'FULL', '"
					// + transferId + "','" + type + "','FT');\">Download PDF</button>");
					sb.append("<pre>");
					sb.append(adviceInfo.getSWIFTMsg());
					sb.append("</pre>");
				}
				else
				{
					sb.append("swift Confirmation Advice not Found");
				}
				response = sb.toString();

			}
		}
		catch (Exception e)
		{
			LOG.debug("GetAdviseAndSwiftAction Ajax -> Error in Getting the Additional posting details",
						e);
			StringBuilder sb = new StringBuilder();
//			sb.append("<button dojoType=\"dijit.form.Button\" type=\"button\" onClick=\"misys.popup.showSummary('export', 'FULL', '"
//					+ transferId
//						+ "','"
//						+ type
//						+ "','FT');\">Download PDF</button>");
//			sb.append("<button dojoType=\"dijit.form.Button\" type=\"button\" onClick=\"misys.popup.showSummary('preview', 'FULL', '"
//					+ transferId
//						+ "','"
//						+ type
//						+ "','FT');\">Print</button>");
			// sb.append("<span class=\"dijit dijitReset dijitInline dijitButton\" dir=\"ltr\" widgetid=\"dijit_form_Button_1\"><span class=\"dijitReset dijitInline dijitButtonNode\" dojoattachevent=\"ondijitclick:_onButtonClick\"><span class=\"dijitReset dijitStretch dijitButtonContents\" dojoattachpoint=\"titleNode,focusNode\" role=\"button\" aria-labelledby=\"dijit_form_Button_1_label\" id=\"dijit_form_Button_1\" tabindex=\"0\"><span class=\"dijitReset dijitInline dijitIcon\" dojoattachpoint=\"iconNode\"></span><span class=\"dijitReset dijitToggleButtonIconChar\"></span><span class=\"dijitReset dijitInline dijitButtonText\" id=\"dijit_form_Button_1_label\" dojoattachpoint=\"containerNode\">Print</span></span></span><input type=\"button\" value=\"\" class=\"dijitOffScreen\" tabindex=\"-1\" dojoattachpoint=\"valueNode\"></span>");
			sb.append("<advise>");
			sb.append("<pre>");
			sb.append("Error Occred While Retrive the Advice : " + e.getMessage());
			sb.append("</pre>");
			sb.append("</advise>");
			response = sb.toString();
		}

		setResponse(data, response, RESPONSE_MIME_TYPE_HTML, true);

	}

}
