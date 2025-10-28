package com.misys.portal.cib.common.actions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.tempuri.AdviseDetailsObj;
import org.tempuri.GetAdviceDetailsDocument;
import org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails;
import org.tempuri.GetAdviceDetailsResponseDocument;

import com.cibeg.www.crdr_advise.FundsStub;
import com.misys.portal.cib.common.utility.Funds11;
import com.misys.portal.cib.common.utility.WebServiceUtil;
import com.misys.portal.core.util.JetspeedResources;
import com.misys.portal.security.GTPUser;

/**
 * Ajax action to get the additional posting details if the details exists
 */

public class GetAdviseAndSwiftConfirmation {
	private static final Logger LOG = LoggerFactory.getLogger(GetAdviseAndSwiftConfirmation.class);

	String URL_SWIFT_CONFIRMATION = JetspeedResources.getString("SWIFT_CONFIRMATION_URL");

	String URL_DR_CR_ADVICE = JetspeedResources.getString("DR_CR_ADVICE_URL");

	boolean adviceMockEnabled = JetspeedResources.getBoolean("advice.mock.enabled", false);

	public String GetAdviseAndSwiftConfirmationXml(String ref_id, String Advice_Type, GTPUser user) throws Exception {
		String response = null;
		// Remove the prefix which is added in AdditionalPostingDetailsAction.java
		String transferId = ref_id.replaceFirst("BG", "");
		String type = Advice_Type;
		if (adviceMockEnabled) {
			String adviceDRCR = "Dear Customer,\r\n" + "\r\n"
					+ "			We are pleased to inform you that your account has been credited with the following transaction:\r\n"
					+ "\r\n" + "			Account Number: 18196230201111\r\n"
					+ "			Transaction Reference: FT25081211211\r\n" + "			Amount Credited: 25,000\r\n"
					+ "			Currency: EGP\r\n" + "			Value Date: 24 September 2025\r\n"
					+ "			Remitter Name: CIB\r\n" + "			Purpose of Payment: Monthly Disbursement\r\n"
					+ "			Please verify the transaction and contact us if you have any questions.";

			String swiftMessage = ":20:STARTREF12345\r\n" + ":25:DE12345678901234567890\r\n" + ":28C:00001/001\r\n"
					+ ":60F:C230901EUR12345,67\r\n" + ":61:2309020902D123,45NTRFNONREF//123456789\r\n"
					+ ":86:/TRCD/123456789/REMI/Invoice 45678\r\n" + ":61:2309030903C678,90NTRFNONREF//987654321\r\n"
					+ ":86:/TRCD/987654321/REMI/Payment received\r\n" + ":62F:C230903EUR13001,12";

			if (type.equals("dr") || type.equals("cr")) {
				return adviceDRCR;
			} else {
				return swiftMessage;
			}
		} else {
			try {
				if (type.equals("dr")) {

					Funds11 DrAdv = new Funds11(URL_DR_CR_ADVICE);
					GetAdviceDetails DrAdvDet = GetAdviceDetails.Factory.newInstance();
					GetAdviceDetailsDocument DrAdvDetDoc = GetAdviceDetailsDocument.Factory.newInstance();
					GetAdviceDetailsResponseDocument DrAdvDetResDoc = GetAdviceDetailsResponseDocument.Factory
							.newInstance();
					// AdvDet.setSRVCID("");
					// AdvDet.setCHNLCODE("P2P");
					// AdvDet.setMSGID("GE.HEADER.ID");
					// AdvDet.setTOKENID("1");
					DrAdvDet.setADVICETYPE("DSlip");
					DrAdvDet.setCONTRACTID(transferId);
					DrAdvDetDoc.setGetAdviceDetails(DrAdvDet);
					LOG.info("Type = " + type + " \n Request Body = " + DrAdvDetDoc.toString());
					DrAdvDetResDoc = DrAdv.getAdviceDetails(DrAdvDetDoc);
					LOG.info("Type = " + type + " \n Response Body = " + DrAdvDetResDoc.toString());
					AdviseDetailsObj DrAdObj = DrAdvDetResDoc.getGetAdviceDetailsResponse().getGetAdviceDetailsResult();
					// response = AdObj.getADVICEDETAILS().toString();
					StringBuilder sb = new StringBuilder();
					try {
						if (DrAdObj != null && !DrAdObj.toString().equals("")) {
							String[] DrAdvDetailArr = DrAdObj.getADVICEDETAILS().toString().split("\\|");
							String AdvDetail = "";
							for (int i = 0; i < DrAdvDetailArr.length; i++) {
								if (!DrAdvDetailArr[i].trim().equals(""))
									AdvDetail = AdvDetail
//											+ "<row><value>"
											+ DrAdvDetailArr[i];
//												+ "</value></row>";
							}
//							sb.append("<advice_tnx>");
//							sb.append("<advice>");
							sb.append(AdvDetail);
//							sb.append("</advice>");
//							sb.append("</advice_tnx>");
							response = sb.toString();
						} else {
//							sb.append("<advice_tnx>");
//							sb.append("<advice><row><value>");
							sb.append("Debit Advice not Found");
//							sb.append("</value></row></advice>");
//							sb.append("</advice_tnx>");
							response = sb.toString();
						}
					} catch (Exception e) {
//						sb.append("<advice_tnx>");
//						sb.append("<advice><row><value>");
						sb.append("Error: Debit Advice not Found - " + e.toString());
//						sb.append("</value></row></advice>");
//						sb.append("</advice_tnx>");
						response = sb.toString();
					}
					// response = "DR Advise Web Service Call where ref_id = "+transferId;

				} else if (type.equals("cr")) {
					Funds11 CrAdv = new Funds11(URL_DR_CR_ADVICE);
					GetAdviceDetails CrAdvDet = GetAdviceDetails.Factory.newInstance();
					GetAdviceDetailsDocument CrAdvDetDoc = GetAdviceDetailsDocument.Factory.newInstance();
					GetAdviceDetailsResponseDocument CrAdvDetResDoc = GetAdviceDetailsResponseDocument.Factory
							.newInstance();
					// AdvDet.setSRVCID("");
					// AdvDet.setCHNLCODE("ex.P2P");
					// AdvDet.setMSGID("GE.HEADER.ID");
					// AdvDet.setTOKENID("1");
					CrAdvDet.setADVICETYPE("CSlip");
					CrAdvDet.setCONTRACTID(transferId);
					CrAdvDetDoc.setGetAdviceDetails(CrAdvDet);
					CrAdvDetResDoc = CrAdv.getAdviceDetails(CrAdvDetDoc);
					LOG.info("Type = " + type + " \n Request Body = " + CrAdvDetDoc.toString());
					AdviseDetailsObj CrAdObj = CrAdvDetResDoc.getGetAdviceDetailsResponse().getGetAdviceDetailsResult();
					LOG.info("Type = " + type + " \n Response Body = " + CrAdObj.toString());
					// response = AdObj.getADVICEDETAILS().toString();
					StringBuilder sb = new StringBuilder();
					try {
						if (CrAdObj != null && !CrAdObj.toString().equals("")) {
							String[] CrAdvDetailArr = CrAdObj.getADVICEDETAILS().toString().split("\\|");
							String AdvDetail = "";
							for (int i = 0; i < CrAdvDetailArr.length; i++) {
								if (!CrAdvDetailArr[i].trim().equals(""))
									AdvDetail = AdvDetail
//											+ "<row><value>"
											+ CrAdvDetailArr[i];
//												+ "</value></row>";
							}
//							sb.append("<advice_tnx>");
//							sb.append("<advice>");
							sb.append(AdvDetail);
//							sb.append("</advice>");
//							sb.append("</advice_tnx>");
							response = sb.toString();
						} else {
//							sb.append("<advice_tnx>");
//							sb.append("<advice><row><value>");
							sb.append("Credit Advice not Found");
//							sb.append("</value></row></advice>");
//							sb.append("</advice_tnx>");
							response = sb.toString();
						}
					} catch (Exception e) {
//						sb.append("<advice_tnx>");
//						sb.append("<advice><row><value>");
						sb.append("Error: Credit Advice not Found - " + e.toString());
//						sb.append("</value></row></advice>");
//						sb.append("</advice_tnx>");
						response = sb.toString();
					}
					// response = "Credit Advise Web Service Call where ref_id = "+transferId;
				} else if (type.equals("sw")) {
					com.cibeg.www.swiftconfirmation.ESB_RemittanceTransactionStub remetStub = null;
					remetStub = new com.cibeg.www.swiftconfirmation.ESB_RemittanceTransactionStub(
							URL_SWIFT_CONFIRMATION);
					com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceRequestDocument reqDoc = com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceRequestDocument.Factory
							.newInstance();
					com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument resDoc = com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument.Factory
							.newInstance();
					com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType retrieveRemittanceAdviceRequest = com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType.Factory
							.newInstance();
					retrieveRemittanceAdviceRequest.setTransferId(transferId);
					com.cibeg.www.esb.common.v5_0.enums.TransferAdviceTypeEnum.Enum adviseType = com.cibeg.www.esb.common.v5_0.enums.TransferAdviceTypeEnum.Enum
							.forString("MT103");
					retrieveRemittanceAdviceRequest.setAdviceType(adviseType);
					reqDoc.setRetrieveRemittanceAdviceRequest(retrieveRemittanceAdviceRequest);
					com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory
							.newInstance();
					WebServiceUtil.fillMsgHeader(msgHdr1);
					LOG.info(reqDoc.toString());
					resDoc = remetStub.remittanceadvice(reqDoc, msgHdr1);
					LOG.info(resDoc.toString());
					com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType responseSwift = resDoc
							.getRetrieveRemittanceAdviceResponse();
					com.cibeg.www.esb.financial.objects.v5_0.remittances.AdviceInfoType adviceInfo = responseSwift
							.getAdviceInfo();
					StringBuilder sb = new StringBuilder();
					String swiftMsg = null;
					try {
						if (adviceInfo != null && !adviceInfo.getSWIFTMsg().toString().equals("")) {
							swiftMsg = adviceInfo.getSWIFTMsg().toString();
							String[] CrAdvDetailArr = adviceInfo.getSWIFTMsg().toString().replaceAll("\n", "\\|")
									.split("\\|");
							String AdvDetail = "";
							for (int i = 0; i < CrAdvDetailArr.length; i++) {
								if (!CrAdvDetailArr[i].trim().equals(""))
									AdvDetail = AdvDetail
//											+ "<row><value>"
											+ CrAdvDetailArr[i];
//												+ "</value></row>";
							}
//							sb.append("<advice_tnx>");
//							sb.append("<advice>");
							sb.append(AdvDetail);
//							sb.append("</advice>");
//							sb.append("</advice_tnx>");
						} else {

//							sb.append("<advice_tnx>");
//							sb.append("<advice><row><value>");
							sb.append("swift Confirmation Advice not Found");
//							sb.append("</value></row></advice>");
//							sb.append("</advice_tnx>");
						}
					} catch (Exception e) {
//						sb.append("<advice_tnx>");
//						sb.append("<advice><row><value>");
						sb.append("Error: swift Confirmation Advice not Found - " + e.toString());
//						sb.append("</value></row></advice>");
//						sb.append("</advice_tnx>");
					}

					response = sb.toString();

				}
			} catch (Exception e) {
				LOG.debug("GetAdviseAndSwiftConfirmation -> Error in Getting the Advice And Swift Confirmation", e);
				StringBuilder sb = new StringBuilder();
//				sb.append("<advice_tnx>");
//				sb.append("<advice><row><value>");
				sb.append("Error Occred While Retrive the Advice : " + e.getMessage());
//				sb.append("</value></row></advice>");
//				sb.append("</advice_tnx>");
				response = sb.toString();
			}
		}

		return response;

	}

	public String GetAdviseAndSwiftConfirmationXmlPreview(String ref_id, String Advice_Type, GTPUser user)
			throws Exception {
		String response = null;
		// Remove the prefix which is added in AdditionalPostingDetailsAction.java
		String transferId = ref_id.replaceFirst("BG", "");
		String type = Advice_Type;

		try {
			if (type.equals("dr")) {

				Funds11 DrAdv = new Funds11(URL_DR_CR_ADVICE);
				GetAdviceDetails DrAdvDet = GetAdviceDetails.Factory.newInstance();
				GetAdviceDetailsDocument DrAdvDetDoc = GetAdviceDetailsDocument.Factory.newInstance();
				GetAdviceDetailsResponseDocument DrAdvDetResDoc = GetAdviceDetailsResponseDocument.Factory
						.newInstance();
				// AdvDet.setSRVCID("");
				// AdvDet.setCHNLCODE("P2P");
				// AdvDet.setMSGID("GE.HEADER.ID");
				// AdvDet.setTOKENID("1");
				DrAdvDet.setADVICETYPE("DSlip");
				DrAdvDet.setCONTRACTID(transferId);
				DrAdvDetDoc.setGetAdviceDetails(DrAdvDet);
				LOG.info("Type = " + type + " \n Request Body = " + DrAdvDetDoc.toString());
				DrAdvDetResDoc = DrAdv.getAdviceDetails(DrAdvDetDoc);
				LOG.info("Type = " + type + " \n Response Body = " + DrAdvDetResDoc.toString());
				AdviseDetailsObj DrAdObj = DrAdvDetResDoc.getGetAdviceDetailsResponse().getGetAdviceDetailsResult();
				// response = AdObj.getADVICEDETAILS().toString();
				StringBuilder sb = new StringBuilder();
				try {
					if (DrAdObj != null && !DrAdObj.toString().equals("")) {
						String[] DrAdvDetailArr = DrAdObj.getADVICEDETAILS().toString().split("\\|");
						String AdvDetail = "";
						for (int i = 0; i < DrAdvDetailArr.length; i++) {
							if (!DrAdvDetailArr[i].trim().equals(""))
								AdvDetail = AdvDetail + DrAdvDetailArr[i] + "\n";
						}
						sb.append("<advise>");
						sb.append("<pre>");
						sb.append(AdvDetail);
						sb.append("</pre>");
						sb.append("</advise>");
						response = sb.toString();
					} else {
						sb.append("<advise>");
						sb.append("<pre>");
						sb.append("Error Occred While Retrive the Advice : !!!!");
						sb.append("</pre>");
						sb.append("</advise>");
						response = sb.toString();
					}
				} catch (Exception e) {
					sb.append("<advise>");
					sb.append("<pre>");
					sb.append("Error Occred While Retrive the Advice : !!!!" + e.toString());
					sb.append("</pre>");
					sb.append("</advise>");
					response = sb.toString();
				}
				// response = "DR Advise Web Service Call where ref_id = "+transferId;

			} else if (type.equals("cr")) {
				Funds11 CrAdv = new Funds11(URL_DR_CR_ADVICE);
				GetAdviceDetails CrAdvDet = GetAdviceDetails.Factory.newInstance();
				GetAdviceDetailsDocument CrAdvDetDoc = GetAdviceDetailsDocument.Factory.newInstance();
				GetAdviceDetailsResponseDocument CrAdvDetResDoc = GetAdviceDetailsResponseDocument.Factory
						.newInstance();
				// AdvDet.setSRVCID("");
				// AdvDet.setCHNLCODE("ex.P2P");
				// AdvDet.setMSGID("GE.HEADER.ID");
				// AdvDet.setTOKENID("1");
				CrAdvDet.setADVICETYPE("CSlip");
				CrAdvDet.setCONTRACTID(transferId);
				CrAdvDetDoc.setGetAdviceDetails(CrAdvDet);
				LOG.info("Type = " + type + " \n Request Body = " + CrAdvDetDoc.toString());
				CrAdvDetResDoc = CrAdv.getAdviceDetails(CrAdvDetDoc);
				LOG.info("Type = " + type + " \n Response Body = " + CrAdvDetResDoc.toString());
				AdviseDetailsObj CrAdObj = CrAdvDetResDoc.getGetAdviceDetailsResponse().getGetAdviceDetailsResult();
				// response = AdObj.getADVICEDETAILS().toString();
				StringBuilder sb = new StringBuilder();
				try {
					if (CrAdObj != null && !CrAdObj.toString().equals("")) {
						String[] CrAdvDetailArr = CrAdObj.getADVICEDETAILS().toString().split("\\|");
						String AdvDetail = "";
						for (int i = 0; i < CrAdvDetailArr.length; i++) {
							if (!CrAdvDetailArr[i].trim().equals(""))
								AdvDetail = AdvDetail + CrAdvDetailArr[i] + "\n";
						}
						sb.append("<advise>");
						sb.append("<pre>");
						sb.append(AdvDetail);
						sb.append("</pre>");
						sb.append("</advise>");
						response = sb.toString();
					} else {
						sb.append("<advise>");
						sb.append("<pre>");
						sb.append("Error Occred While Retrive the Advice : !!!!");
						sb.append("</pre>");
						sb.append("</advise>");
						response = sb.toString();
					}
				} catch (Exception e) {
					sb.append("<advise>");
					sb.append("<pre>");
					sb.append("Error Occred While Retrive the Advice : !!!!" + e.toString());
					sb.append("</pre>");
					sb.append("</advise>");
					response = sb.toString();
				}
				// response = "Credit Advise Web Service Call where ref_id = "+transferId;
			} else if (type.equals("sw")) {
				com.cibeg.www.swiftconfirmation.ESB_RemittanceTransactionStub remetStub = null;
				remetStub = new com.cibeg.www.swiftconfirmation.ESB_RemittanceTransactionStub(URL_SWIFT_CONFIRMATION);
				com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceRequestDocument reqDoc = com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceRequestDocument.Factory
						.newInstance();
				com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument resDoc = com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument.Factory
						.newInstance();
				com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType retrieveRemittanceAdviceRequest = com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType.Factory
						.newInstance();
				retrieveRemittanceAdviceRequest.setTransferId(transferId);
				com.cibeg.www.esb.common.v5_0.enums.TransferAdviceTypeEnum.Enum adviseType = com.cibeg.www.esb.common.v5_0.enums.TransferAdviceTypeEnum.Enum
						.forString("MT103");
				retrieveRemittanceAdviceRequest.setAdviceType(adviseType);
				reqDoc.setRetrieveRemittanceAdviceRequest(retrieveRemittanceAdviceRequest);
				com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory
						.newInstance();
				WebServiceUtil.fillMsgHeader(msgHdr1);
				LOG.info(reqDoc.toString());
				resDoc = remetStub.remittanceadvice(reqDoc, msgHdr1);
				LOG.info(resDoc.toString());
				com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType responseSwift = resDoc
						.getRetrieveRemittanceAdviceResponse();
				com.cibeg.www.esb.financial.objects.v5_0.remittances.AdviceInfoType adviceInfo = responseSwift
						.getAdviceInfo();
				StringBuilder sb = new StringBuilder();
				try {
					if (adviceInfo != null && !adviceInfo.getSWIFTMsg().toString().equals("")) {
						sb.append("<advise>");
						sb.append("<pre>");
						sb.append(adviceInfo.getSWIFTMsg());
						sb.append("</pre>");
						sb.append("</advise>");
					} else {
						sb.append("<advise>");
						sb.append("<pre>");
						sb.append("Error Occred While Retrive the Advice : !!!!");
						sb.append("</pre>");
						sb.append("</advise>");
					}
				} catch (Exception e) {
					sb.append("<advise>");
					sb.append("<pre>");
					sb.append("Error Occred While Retrive the Advice : !!!!" + e.toString());
					sb.append("</pre>");
					sb.append("</advise>");
				}
				response = sb.toString();

			}
		} catch (Exception e) {
			LOG.debug("GetAdviseAndSwiftConfirmation -> Error in Getting the Advice And Swift Confirmation", e);
			StringBuilder sb = new StringBuilder();
			sb.append("<advise>");
			sb.append("<pre>");
			sb.append("Error Occred While Retrive the Advice : " + e.getMessage());
			sb.append("</pre>");
			sb.append("</advise>");
			response = sb.toString();
		}

		return response;

	}

}