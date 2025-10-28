package com.misys.portal.cib.common.utility;


import java.util.Iterator;

import org.apache.axiom.om.OMAttribute;
import org.apache.axiom.om.OMElement;
import org.apache.axiom.om.OMNode;
import org.apache.axiom.soap.SOAPEnvelope;
import org.apache.axiom.soap.SOAPHeaderBlock;
import org.apache.axis2.AxisFault;
import org.jfree.util.Log;



import com.cibeg.www.vasco.PartyAuthenticationAssessmentServiceStub;



public class PartyAuthenticationAssessmentService11 extends PartyAuthenticationAssessmentServiceStub {

	public PartyAuthenticationAssessmentService11(String strURLAdmin) throws AxisFault {
		super(strURLAdmin);
		// TODO Auto-generated constructor stub
	}

	protected void addHeader(OMElement omElementToadd, SOAPEnvelope envelop, boolean mustUnderstand) {
		SOAPHeaderBlock soapHeaderBlock = envelop.getHeader().addHeaderBlock(omElementToadd.getLocalName(),
				omElementToadd.getNamespace());

// My fix.
		Log.info("Must Understand---->"+mustUnderstand);
		if (mustUnderstand) {
			soapHeaderBlock.setMustUnderstand(mustUnderstand);
		}

		OMNode omNode = null;
		for (Iterator<OMNode> iter = omElementToadd.getChildren(); iter.hasNext(); ) {
			omNode = (OMNode) iter.next();
			iter.remove();
			soapHeaderBlock.addChild(omNode);
		}
		
		OMAttribute omatribute = null;
	    for (Iterator<OMAttribute> iterator = omElementToadd.getAllAttributes(); iterator.hasNext(); ) {
	      omatribute = iterator.next();
	      soapHeaderBlock.addAttribute(omatribute);
	    }
			

		
	}
	
	

}