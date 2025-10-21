package com.misys.portal.cib.report.processor.se;

import java.util.ArrayList;
import java.util.List;

public class ChequeInquiryRecordxml
{

	ChequeInquiryWebService CHQ_WB_SVR = new ChequeInquiryWebService();

	public String GetChequeInquiryRecordXML(String ChequeNo, String AccountNo, String ChequeTypeCode)
	{
		String xml = "";
		String partyIdent = "";
		StringBuilder xmlsb = new StringBuilder();
		List<List<String>> ChequeArray = new ArrayList<List<String>>();
		try
		{
			if (!ChequeTypeCode.equals("PD"))
			{
				String ChequeType = "";
				if (ChequeTypeCode.equals("PD"))
				{
					ChequeType = "Post Dated";
				}
				else if (ChequeTypeCode.equals("UC"))
				{
					ChequeType = "Under Collection";
				}
				else if (ChequeTypeCode.equals("C"))
				{
					ChequeType = "Collected";
				}
				else if (ChequeTypeCode.equals("RC"))
				{
					ChequeType = "Returned";
				}
				else
				{
					ChequeType = "";
				}

				//partyIdent = "1000000046";
				partyIdent = CHQ_WB_SVR.retrieveBo_Customer_No(AccountNo);
				ChequeArray = CHQ_WB_SVR.getChequeFromWebService(
						ChequeNo,
							ChequeType,
							AccountNo,
							partyIdent,
							ChequeNo,
							"",
							"",
							"",
							"",
							"",
							"",
							"");
			}
			else
			{
				ChequeArray = CHQ_WB_SVR.getPostDatedChequeSingleRecord(AccountNo, ChequeNo);

			}
			xmlsb.append("<cheque_tnx>");
			for (int k = 0; k < ChequeArray.size(); k++)
			{
				xmlsb.append("<cheques>");
				xmlsb.append("<cheque_number>");
				xmlsb.append((String) ChequeArray.get(k).get(0)); // Cheque Number
				xmlsb.append("</cheque_number>");
				xmlsb.append("<cheque_date>");
				xmlsb.append((String) ChequeArray.get(k).get(1)); // Cheque Date
				xmlsb.append("</cheque_date>");
				xmlsb.append("<input_date>");
				xmlsb.append((String) ChequeArray.get(k).get(2)); // Input Date
				xmlsb.append("</input_date>");
				xmlsb.append("<value_date>");
				xmlsb.append((String) ChequeArray.get(k).get(3)); // Value Date
				xmlsb.append("</value_date>");
				xmlsb.append("<cheque_status>");
				xmlsb.append((String) ChequeArray.get(k).get(4)); // Status
				xmlsb.append("</cheque_status>");
				xmlsb.append("<account_number>");
				xmlsb.append((String) ChequeArray.get(k).get(5)); // AccountNumber
				xmlsb.append("</account_number>");
				xmlsb.append("<cheque_currency>");
				xmlsb.append((String) ChequeArray.get(k).get(6)); // Currency
				xmlsb.append("</cheque_currency>");
				xmlsb.append("<cheque_amount>");
				xmlsb.append((String) ChequeArray.get(k).get(7)); // Amount
				xmlsb.append("</cheque_amount>");
				xmlsb.append("<customer_number>");
				xmlsb.append((String) ChequeArray.get(k).get(8)); // Customer Number
				xmlsb.append("</customer_number>");
				xmlsb.append("<reference_number>");
				xmlsb.append((String) ChequeArray.get(k).get(9)); // Reference Number
				xmlsb.append("</reference_number>");
				xmlsb.append("<maturity_date>");
				xmlsb.append((String) ChequeArray.get(k).get(10)); // Maturity Date
				xmlsb.append("</maturity_date>");
				xmlsb.append("<immediate>");
				xmlsb.append((String) ChequeArray.get(k).get(11)); // Immediate
				xmlsb.append("</immediate>");
				xmlsb.append("<return_flag>");
				xmlsb.append((String) ChequeArray.get(k).get(12)); // Return Flag Y/N
				xmlsb.append("</return_flag>");
				xmlsb.append("<return_reason>");
				xmlsb.append((String) ChequeArray.get(k).get(13)); // Return Reason
				xmlsb.append("</return_reason>");
				xmlsb.append("<branchCode>");
				xmlsb.append((String) ChequeArray.get(k).get(14)); // Return Reason
				xmlsb.append("</branchCode>");
				xmlsb.append("<branchName>");
				xmlsb.append((String) ChequeArray.get(k).get(15)); // Return Reason
				xmlsb.append("</branchName>");
				xmlsb.append("<custName>");
				xmlsb.append((String) ChequeArray.get(k).get(16)); // Return Reason
				xmlsb.append("</custName>");
				xmlsb.append("<chqAmt>");
				xmlsb.append((String) ChequeArray.get(k).get(17)); // Return Reason
				xmlsb.append("</chqAmt>");
				xmlsb.append("<draweeBank>");
				xmlsb.append((String) ChequeArray.get(k).get(18)); // Return Reason
				xmlsb.append("</draweeBank>");
				xmlsb.append("<draweeBankName>");
				xmlsb.append((String) ChequeArray.get(k).get(19)); // Return Reason
				xmlsb.append("</draweeBankName>");
				xmlsb.append("<draweeCodeNo>");
				xmlsb.append((String) ChequeArray.get(k).get(20)); // Return Reason
				xmlsb.append("</draweeCodeNo>");
				xmlsb.append("<draweeCodeName>");
				xmlsb.append((String) ChequeArray.get(k).get(21)); // Return Reason
				xmlsb.append("</draweeCodeName>");
				xmlsb.append("<chqTenor>");
				xmlsb.append((String) ChequeArray.get(k).get(22)); // Return Reason
				xmlsb.append("</chqTenor>");
				xmlsb.append("<chqTenorMat>");
				xmlsb.append((String) ChequeArray.get(k).get(23)); // Return Reason
				xmlsb.append("</chqTenorMat>");
				xmlsb.append("<tnxNumber>");
				xmlsb.append((String) ChequeArray.get(k).get(24)); // Return Reason
				xmlsb.append("</tnxNumber>");
				xmlsb.append("<entryBranch>");
				xmlsb.append((String) ChequeArray.get(k).get(25)); // Return Reason
				xmlsb.append("</entryBranch>");
				xmlsb.append("<batchNumber>");
				xmlsb.append((String) ChequeArray.get(k).get(26)); // Return Reason
				xmlsb.append("</batchNumber>");
				xmlsb.append("<batchDate>");
				xmlsb.append((String) ChequeArray.get(k).get(27)); // Return Reason
				xmlsb.append("</batchDate>");
				xmlsb.append("<prodType>");
				xmlsb.append((String) ChequeArray.get(k).get(28)); // Return Reason
				xmlsb.append("</prodType>");
				xmlsb.append("<collType>");
				xmlsb.append((String) ChequeArray.get(k).get(29)); // Return Reason
				xmlsb.append("</collType>");
				xmlsb.append("<conAcct>");
				xmlsb.append((String) ChequeArray.get(k).get(30)); // Return Reason
				xmlsb.append("</conAcct>");
				xmlsb.append("<acctCcy>");
				xmlsb.append((String) ChequeArray.get(k).get(31)); // Return Reason
				xmlsb.append("</acctCcy>");
				xmlsb.append("<presentBank>");
				xmlsb.append((String) ChequeArray.get(k).get(32)); // Return Reason
				xmlsb.append("</presentBank>");
				xmlsb.append("<presentName>");
				xmlsb.append((String) ChequeArray.get(k).get(33)); // Return Reason
				xmlsb.append("</presentName>");
				xmlsb.append("<chqCash>");
				xmlsb.append((String) ChequeArray.get(k).get(34)); // Return Reason
				xmlsb.append("</chqCash>");
				xmlsb.append("<chqRemark1>");
				xmlsb.append((String) ChequeArray.get(k).get(35)); // Return Reason
				xmlsb.append("</chqRemark1>");
				xmlsb.append("<entrySrc>");
				xmlsb.append((String) ChequeArray.get(k).get(36)); // Return Reason
				xmlsb.append("</entrySrc>");
				xmlsb.append("<draweeAcct>");
				xmlsb.append((String) ChequeArray.get(k).get(37)); // Return Reason
				xmlsb.append("</draweeAcct>");
				xmlsb.append("<withDrawn>");
				xmlsb.append((String) ChequeArray.get(k).get(38)); // Return Reason
				xmlsb.append("</withDrawn>");
				xmlsb.append("<exchgRate>");
				xmlsb.append((String) ChequeArray.get(k).get(39)); // Return Reason
				xmlsb.append("</exchgRate>");
				xmlsb.append("<chqEXMD>");
				xmlsb.append((String) ChequeArray.get(k).get(40)); // Return Reason
				xmlsb.append("</chqEXMD>");
				xmlsb.append("<settleType>");
				xmlsb.append((String) ChequeArray.get(k).get(41)); // Return Reason
				xmlsb.append("</settleType>");
				xmlsb.append("<settleDesc>");
				xmlsb.append((String) ChequeArray.get(k).get(42)); // Return Reason
				xmlsb.append("</settleDesc>");
				xmlsb.append("<chqRemark2>");
				xmlsb.append((String) ChequeArray.get(k).get(43)); // Return Reason
				xmlsb.append("</chqRemark2>");

				xmlsb.append("</cheques>");
			}

			xmlsb.append("</cheque_tnx>");

			xml = xmlsb.toString();
		}
		catch (Exception e)
		{
			partyIdent = "Error";
		}

		return xml;
	}
}
