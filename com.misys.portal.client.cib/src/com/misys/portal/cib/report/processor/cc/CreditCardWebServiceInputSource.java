package com.misys.portal.cib.report.processor.cc;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;

import org.apache.commons.beanutils.BeanPropertyValueEqualsPredicate;
import org.apache.commons.collections.CollectionUtils;
import org.apache.turbine.util.RunData;
import org.apache.xpath.XPathAPI;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType;
import com.misys.portal.report.Column;
import com.misys.portal.report.ListDef;
import com.misys.portal.report.Record;
import com.misys.portal.report.field.AmountCField;
import com.misys.portal.report.field.SimpleField;
import com.misys.portal.report.field.StringCField;
import com.misys.portal.report.processor.InputSource;

public class CreditCardWebServiceInputSource implements InputSource
{
    public ListDef listDef;
    public RunData runData;
	com.cibeg.www.cardfulfilment.ESB_CardsFulfilmentStub cardStub = null;
    Record record;
    private boolean paginated;
    private int currentRecordIndex;
    
    private boolean isFirst = true;
    
    private NodeList productHistory = null;
    
    int i = 0;
    //The constructor, whenever the constructor called it will call the populate data
//    public CreditCardWebServiceInputSource() throws Exception
//    {
//    	
//		populateData();
//	}
    public void close() throws IOException {
        // TODO Auto-generated method stub
        
    }
    public boolean isOrdered() {
        // TODO Auto-generated method stub
        return false;
    }
    public boolean isPaginated() {
        // TODO Auto-generated method stub
        return false;
    }
    public Record read() throws IOException {
        //i++;
    	try
		{
			populateData();
		}
		catch (Exception e)
		{
			// TODO: handle exception
		}
        if (this.listDef.isHuge() || i >=this.listDef.numberOfRows-1 )
        {
            return null;
        }
        
        try
        {
			//If the current record is out of the active page, return null
	 		if (this.paginated && (this.listDef.pageSize != 0))
            {
                if (this.currentRecordIndex >= (this.listDef.pageOffset + this.listDef.pageSize))
                {
                    ++this.currentRecordIndex;
                    return null;
                }
            }
            //if the record is first then populate the data to productHistory NodeList
            if (isFirst)
            {
                populateData();
                //.setEntityName(this.runData.getParameters().get("entity"));
                isFirst = false;
            }
//            Record record = null;
            boolean scriptResult = true, firstRec = true;
            //Set the page count
                if (!firstRec && !scriptResult)
                {
                    this.listDef.numberOfRows -= 1;
                    this.listDef.pageCount = (this.listDef.numberOfRows / this.listDef.pageSize)
                            + ((currentRecordIndex % this.listDef.pageSize) > 0 ? 1 : 0);
                }
                firstRec = false;
                record = new Record();
                Node product = null;
                @SuppressWarnings("unchecked")
				//get the columns list
				ArrayList<Column> columnList = (ArrayList<Column>) this.listDef.getColumns();
				//get each item from the product history
//				product =  productHistory.item(i);
				//Add ref_id values to the column 
				addStringColumnToRecord(columnList, record, "ref_id", "0000000000");
                //Add beneficiary_name values to the beneficiary_name column 
                addStringColumnToRecord(columnList, record, "beneficiary_name", "FURQAN");
				//Add beneficiary_name values to the beneficiary_name column 
				addStringColumnToRecord(columnList, record, "cur_code", "EGP");
               
                //Add amount values to the amount column 
                addAmountColumnToRecord(
                        columnList,
                            record,
                            "tnx_amt",
                            new BigDecimal(99),"USD");//                            curCodeValue);
			   //Add appl_date values to the appl_date column 
				addStringColumnToRecord(columnList, record, "appl_date", "20-22-2222");
            	i++;
                return record;
        }
        catch (Exception e)
        {
    
            throw new IOException("Error while reading a record: " + e.getMessage());
        }
    }
    
    private void populateData() throws Exception {
        try {
        	DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
    		DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

    		// root elements
    		Document doc = docBuilder.newDocument();
    		Element rootElement = doc.createElement("company");
    		doc.appendChild(rootElement);

    		// staff elements
    		Element staff = doc.createElement("Staff");
    		rootElement.appendChild(staff);

    		// set attribute to staff element
    		Attr attr = doc.createAttribute("id");
    		attr.setValue("1");
    		staff.setAttributeNode(attr);

    		// shorten way
    		// staff.setAttribute("id", "1");

    		// firstname elements
    		Element firstname = doc.createElement("firstname");
    		firstname.appendChild(doc.createTextNode("yong"));
    		staff.appendChild(firstname);

    		// lastname elements
    		Element lastname = doc.createElement("lastname");
    		lastname.appendChild(doc.createTextNode("mook kim"));
    		staff.appendChild(lastname);

    		// nickname elements
    		Element nickname = doc.createElement("nickname");
    		nickname.appendChild(doc.createTextNode("mkyong"));
    		staff.appendChild(nickname);

    		// salary elements
    		Element salary = doc.createElement("salary");
    		salary.appendChild(doc.createTextNode("100000"));
    		staff.appendChild(salary);

    		// write the content into xml file
    		TransformerFactory transformerFactory = TransformerFactory.newInstance();
    		Transformer transformer = transformerFactory.newTransformer();
    		DOMSource source = new DOMSource(doc);
//        	if (cardStub == null)
//    		{
//    			try
//    			{
//    				cardStub = new ESB_CardsFulfilmentStub(URL_STRING);
//    			}
//    			catch (AxisFault e)
//    			{
//    				// TODO Auto-generated catch block
//    				e.printStackTrace();
//    			}
//    			cardStub._getServiceClient()
//    					.getOptions()
//    					.setTimeOutInMilliSeconds(
//    							(Turbine.getConfiguration().getInt("ws.client.timeout.inseconds", 60) * 1000));
//    		}
//			
//			com.cibeg.www.esb.financial.services.v2_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument cardinfoDoc = com.cibeg.www.esb.financial.services.v2_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument.Factory.newInstance();										
//			com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType retrieveCardsFulfilmentRequest = com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.Factory.newInstance();
//			com.cibeg.www.esb.financial.services.v2_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument ccResponseDoc = null;		
//			String cardIdent = "5267171201735212";
//			retrieveCardsFulfilmentRequest.setCardIdent(cardIdent);
//			String cardPartyIdent = "00000175751";
//			retrieveCardsFulfilmentRequest.setCardPartyIdent(cardPartyIdent);
//			Enum cardType = com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType.Enum.forString("CreditCard");
//			retrieveCardsFulfilmentRequest.setCardType(cardType);
//			com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1 = com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument.Factory.newInstance();
//			WebServiceUtil.fillMsgHeader(msgHdr1);
//			cardinfoDoc.setRetrieveCardsFulfilmentRequest(retrieveCardsFulfilmentRequest);
//			LOG("FK => msgHdr1 = \n"+ msgHdr1);
//			LOG("FK => cardinfoDoc = \n" + cardinfoDoc);					
//			LOG("FK => cardStub = \n" + cardStub.toString());
//			ccResponseDoc = cardStub.cardsfulfilment(
//					cardinfoDoc,
//						msgHdr1);
//			LOG(ccResponseDoc.toString());
//			CardsInfoDetailsType ccResponseDetails = ccResponseDoc.getRetrieveCardsFulfilmentResponse();
//			String available = amountCurrency(ccResponseDetails.getAvailCash(), "AMT");
//			String cardHolderName = ccResponseDetails.getCardHolderName();
//            
////            data1.setStartDate(startDate);
////            data1.setEndDate(endDate);
////            doc.setGetHistoricalData(data1);
//			
//			//response received from the web service
////			String response = stub.getHistoricalData(doc).toString();
//            // parse response
//            
////            String fk = responseInput;
//            String test = available+","+cardHolderName+",EGP";
//            productHistory = "OK";
    		String test = null;
//            DocumentBuilder docBuilder1 = DocumentBuilderFactory.newInstance()
//                    .newDocumentBuilder();
//            org.xml.sax.InputSource inputSource = new org.xml.sax.InputSource( new StringReader( test ) );
//            Object ccResponseDetails = null;
//			org.xml.sax.InputSource source1 = new org.xml.sax.InputSource(ccResponseDetails .toString());
            Document document = null;
            try
			{
            	document = docBuilder.parse(source.toString());
            	document.getDocumentElement().normalize();
			}
			catch (Exception e2)
			{
				// TODO: handle exception
			}
            
            
			//set the node list to the productHistory NodeList 
			this.productHistory = XPathAPI.selectNodeList(document,
                    "//xml-fragment/return");
        }
        catch(Exception e)
        {
//			throw e;
 		}       
        
    }
    
    public String amountCurrency(CurAmtType CurAmtType, String parameter){
		String value = null;
		if(parameter.equals("AMT")){
			value = CurAmtType.getAmt().toString();	
		}else if (parameter.equals("CUR")) {
			value = CurAmtType.getCurCode().getCurCodeValue();
		}
		
		return value;
	}
	
	//This method is will add the amount column to record object
	private void addAmountColumnToRecord(ArrayList<Column> columnList, Record record, String fieldName,
            BigDecimal value, String currencyCode)
    {
        AmountCField field = new AmountCField(value, currencyCode);
        field.setName(fieldName);
        addColumnToRecord(columnList, record, field);
    }
    
    //This method will add String column to record
    private void addStringColumnToRecord(ArrayList<Column> columnList, Record record, String fieldName,
            String value)
    {
        StringCField field = new StringCField(value);
        field.setName(fieldName);
        addColumnToRecord(columnList, record, field);
    }
    
    private void addColumnToRecord(ArrayList<Column> columnList, Record record, SimpleField value)
    {
        String columnName = value.getName();
        BeanPropertyValueEqualsPredicate predicate = new BeanPropertyValueEqualsPredicate("name",
                columnName);
        Column column = (Column) CollectionUtils.find(columnList, predicate);
        if (column != null)
        {
            record.add(column, value);
        }
    }
    public void setListdef(ListDef listDef) {
        this.listDef = listDef;
//        this.listDef.numberOfRows = 1;
//        if(record.equals(null)){
//        	try
//			{
//				populateData();
//			}
//			catch (Exception e)
//			{
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//        }
        
    }
    public void setRundata(RunData runData) {
        this.runData = runData;
        
    }
	
	
}
