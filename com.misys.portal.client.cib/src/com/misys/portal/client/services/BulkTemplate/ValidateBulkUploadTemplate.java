package com.misys.portal.client.services.BulkTemplate;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.sun.xml.bind.StringInputStream;

public class ValidateBulkUploadTemplate
{
	private static final Logger LOG = LoggerFactory.getLogger(ValidateBulkUploadTemplate.class);

	private static final String PAYMENT_TEMPALTE = "FP";
	private static final String CASHIER_ORDER_TEMPALTE = "FR";
	private static final String DEMAND_DRAFT_TEMPALTE = "FU";

	//Columns that is user in Bulk Upload Template Payment
	private final static String[] TemplateColumnsFP = new String[]
		{"bulk.sub_product_code",
		"bulk.applicant_act_no",
		"bulk.bk_cur_code",
		"bulk.value_date",
		"bulk.cust_ref_id",
		"narrative_additional_instructions.text",
		"listOfCounterparties.counterparty_act_no",
		"fundTransfer.tnx_amt",
		"fundTransfer.cust_ref_id",
		"listOfCounterparties.counterparty_reference",
		"listOfCounterparties.cpty_bank_code",
		"fundTransfer.transfer_purpose",
		"fundTransfer.objectData.fieldsCollector.charge_option",
		"fundTransfer.objectData.fieldsCollector.payment_details_to_beneficiary",
		"fundTransfer.objectData.fieldsCollector.payment_details_ft",
		"fundTransfer.objectData.fieldsCollector.notify_beneficiary_email",
		"listOfCounterparties.counterparty_address_line_1",
		"listOfCounterparties.counterparty_address_line_2",
		"listOfCounterparties.counterparty_country",
		"listOfCounterparties.counterparty_dom",
		"listOfCounterparties.counterparty_name",
		"fundTransfer.objectData.fieldsCollector.clearing_system",
		"fundTransfer.objectData.fieldsCollector.sy_iban_no_mt202",
		"listOfCounterparties.cpty_bank_swift_bic_code",
		"listOfCounterparties.cpty_bank_name",
		"listOfCounterparties.cpty_bank_address_line_1",
		"listOfCounterparties.cpty_bank_address_line_2",
		"listOfCounterparties.cpty_bank_dom",
		"listOfCounterparties.cpty_bank_country",
		"fundTransfer.objectData.fieldsCollector.branch_address_flag",
		"listOfCounterparties.cpty_bank_branch_address_line_1",
		"listOfCounterparties.cpty_bank_branch_address_line_2",
		"listOfCounterparties.cpty_bank_branch_dom",
		"fundTransfer.objectData.fieldsCollector.intermediary_bank_name",
		"fundTransfer.objectData.fieldsCollector.intermediary_bank_address_line_1",
		"fundTransfer.objectData.fieldsCollector.intermediary_bank_address_line_2",
		"fundTransfer.objectData.fieldsCollector.intermediary_bank_dom",
		"fundTransfer.objectData.fieldsCollector.intermediary_bank_country",
		"fundTransfer.objectData.fieldsCollector.intermediary_bank_swift_bic_code"
		};
	
	//Columns that is user in Bulk Upload Template Cashier Order
	private final static String[] TemplateColumnsFR = new String[]
		{"bulk.sub_product_code",
		"bulk.applicant_act_no",
		"bulk.bk_cur_code",
		"bulk.value_date",
		"bulk.cust_ref_id",
		"narrative_additional_instructions.text",
		"fundTransfer.tnx_amt",
		"fundTransfer.cust_ref_id",
		"fundTransfer.adv_send_mode",
		"fundTransfer.objectData.fieldsCollector.beneficiary_address_line_4",
		"fundTransfer.objectData.fieldsCollector.beneficiary_name_2",
		"fundTransfer.objectData.fieldsCollector.beneficiary_name_3",
		"fundTransfer.objectData.fieldsCollector.beneficiary_postal_code",
		"fundTransfer.objectData.fieldsCollector.collecting_bank_code",
		"fundTransfer.objectData.fieldsCollector.collecting_branch_code",
		"fundTransfer.objectData.fieldsCollector.collectors_id",
		"fundTransfer.objectData.fieldsCollector.collectors_name",
		"listOfCounterparties.counterparty_address_line_1",
		"listOfCounterparties.counterparty_address_line_2",
		"listOfCounterparties.counterparty_country",
		"listOfCounterparties.counterparty_dom",
		"listOfCounterparties.counterparty_name"
		};	
	
	//Columns that is user in Bulk Upload Template Demand Draft
	private final static String[] TemplateColumnsFU = new String[]
		{"bulk.sub_product_code",
		"bulk.applicant_act_no",
		"bulk.bk_cur_code",
		"bulk.value_date",
		"bulk.cust_ref_id",
		"narrative_additional_instructions.text",
		"fundTransfer.tnx_amt",
		"fundTransfer.cust_ref_id",
		"fundTransfer.adv_send_mode",
		"fundTransfer.objectData.fieldsCollector.beneficiary_address_line_4",
		"fundTransfer.objectData.fieldsCollector.beneficiary_name_2",
		"fundTransfer.objectData.fieldsCollector.beneficiary_name_3",
		"fundTransfer.objectData.fieldsCollector.beneficiary_postal_code",
		"fundTransfer.objectData.fieldsCollector.collecting_bank_code",
		"fundTransfer.objectData.fieldsCollector.collecting_branch_code",
		"fundTransfer.objectData.fieldsCollector.collectors_id",
		"fundTransfer.objectData.fieldsCollector.collectors_name",
		"fundTransfer.objectData.fieldsCollector.drawn_on_country",
		"listOfCounterparties.counterparty_address_line_1",
		"listOfCounterparties.counterparty_address_line_2",
		"listOfCounterparties.counterparty_country",
		"listOfCounterparties.counterparty_dom",
		"listOfCounterparties.counterparty_name"
		};	
	
	public static boolean ValidateTemplateBulkUpload(String xml, String TemplateType)
	{
		xml = "<data>" + xml + "</data>";
		
		try
		{
			Set<String> TemplateColumns = null;
			
			
			if(TemplateType.equals(PAYMENT_TEMPALTE))
			{
				TemplateColumns = new HashSet<String>(Arrays.asList(TemplateColumnsFP));
			}
			else if(TemplateType.equals(CASHIER_ORDER_TEMPALTE))
			{
				TemplateColumns = new HashSet<String>(Arrays.asList(TemplateColumnsFR));
			}
			else if(TemplateType.equals(DEMAND_DRAFT_TEMPALTE))
			{
				TemplateColumns = new HashSet<String>(Arrays.asList(TemplateColumnsFU));
			}
			else
			{
				return false;
			}
			
			javax.xml.parsers.DocumentBuilderFactory dbFactory = javax.xml.parsers.DocumentBuilderFactory.newInstance();
		
			javax.xml.parsers.DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			 
			Document doc = dBuilder.parse(new StringInputStream(xml));
			
			NodeList message = doc.getDocumentElement().getElementsByTagName("column");

			for (int i = 0; i < message.getLength(); i++)
			{
				Node data = message.item(i);

				if (data.getNodeType() == Node.ELEMENT_NODE)
				{
					Element e = (Element) data;
					
					String colName = e.getElementsByTagName("name").item(0).getTextContent();
	
					if(!TemplateColumns.contains(colName))
					{
						return false;
					}

				}				
			}			
		}
		catch (Exception e)
		{
			LOG.error("ValidateBulkUploadTemplate :" + e.getMessage());
			return false;
		}

		return true;
	}
}
