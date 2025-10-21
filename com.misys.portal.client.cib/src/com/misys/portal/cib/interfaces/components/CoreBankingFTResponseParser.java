package com.misys.portal.cib.interfaces.components;

import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import com.misys.portal.interfaces.core.InitializationException;
import com.misys.portal.interfaces.core.InterfaceException;
import com.misys.portal.interfaces.core.event.AbstractObjectProducer;
import com.misys.portal.interfaces.core.event.SAXConsumer;

/**
 * to process the FT xml message to java object. 
 * @author wuhualiu
 *
 */
public class CoreBankingFTResponseParser extends AbstractObjectProducer implements SAXConsumer {
	// Sample XML
	// <?xml version="1.0" encoding="UTF-8" ?>
	// <t24_ft_status_details>
	// <t24RefNo>FT220001212310</t24RefNo>
	// <record_status>INPROGRESS</record_status>
	// <reject_reason>Invalid Recon Reference</reject_reason>
	// <fcc_ref_id>FT2211000000000014</fcc_ref_id>
	// </t24_ft_status_details>

	private StringBuffer element;

	private boolean isElement;

	private static final String REJECT_REASON = "reject_reason";

	private static final String FCC_REFERENCE_ID = "fcc_ref_id";

	private static final String T24_REF_NO = "t24RefNo";

	private static final String TRANSACTION_STATUS_DETAILS = "t24_ft_status_details";

	private static final String RECORD_STATUS = "record_status";

	String t24RefNo = "";

	String recordStatus = "";

	String backOfficeComment = "";

	String fccReferenceId = "";

	public void startDocument() throws SAXException {
		this.isElement = true;

		// this.element.setLength(0);

	}

	public void endDocument() throws SAXException {
		try {

			CoreBankingFTResponse coreBankingFTResponse = new CoreBankingFTResponse();

			coreBankingFTResponse.setRecordStatus(recordStatus);
			coreBankingFTResponse.setRejectReason(backOfficeComment);
			coreBankingFTResponse.setT24RefNo(t24RefNo);
			coreBankingFTResponse.setFccReferenceId(fccReferenceId);

			fire(coreBankingFTResponse);

		} catch (InterfaceException e) {
			throw new SAXException(e);
		}

	}

	public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
		this.element = new StringBuffer();
		this.isElement = true;

	}

	public void endElement(String uri, String localName, String qName) throws SAXException {
		if (qName.equalsIgnoreCase(TRANSACTION_STATUS_DETAILS)) {

		} else if (qName.equalsIgnoreCase(RECORD_STATUS)) {

			this.recordStatus = this.element.toString();
		} else if (qName.equalsIgnoreCase(T24_REF_NO)) {
			this.t24RefNo = this.element.toString();
		} else if (qName.equalsIgnoreCase(FCC_REFERENCE_ID)) {
			this.fccReferenceId = this.element.toString();
		} else if (qName.equalsIgnoreCase(REJECT_REASON)) {
			this.backOfficeComment = this.element.toString();
		}

	}

	public void characters(char[] ch, int start, int length) throws SAXException {
		if (this.isElement) {
			this.element.append(new String(ch, start, length));
		}

	}

	public void init() throws InitializationException {
		// TODO Auto-generated method stub

	}

	public void ignorableWhitespace(char[] ch, int start, int length) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void startPrefixMapping(String prefix, String uri) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void endPrefixMapping(String prefix) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void setDocumentLocator(Locator locator) {
		// TODO Auto-generated method stub

	}

	public void processingInstruction(String target, String data) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void skippedEntity(String name) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void notationDecl(String name, String publicId, String systemId) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void unparsedEntityDecl(String name, String publicId, String systemId, String notationName)
			throws SAXException {
		// TODO Auto-generated method stub

	}

	public void warning(SAXParseException exception) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void error(SAXParseException exception) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void fatalError(SAXParseException exception) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void startDTD(String name, String publicId, String systemId) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void endDTD() throws SAXException {
		// TODO Auto-generated method stub

	}

	public void startEntity(String name) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void endEntity(String name) throws SAXException {
		// TODO Auto-generated method stub

	}

	public void startCDATA() throws SAXException {
		// TODO Auto-generated method stub

	}

	public void endCDATA() throws SAXException {
		// TODO Auto-generated method stub

	}

	public void comment(char[] ch, int start, int length) throws SAXException {
		// TODO Auto-generated method stub

	}

}
