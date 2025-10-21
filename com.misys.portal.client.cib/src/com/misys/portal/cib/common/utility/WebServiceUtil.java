package com.misys.portal.cib.common.utility;

import java.security.SecureRandom;
import java.util.Calendar;
import java.util.Iterator;

import org.apache.axiom.om.OMAttribute;
import org.apache.axiom.om.OMElement;
import org.apache.axiom.om.OMNode;
import org.apache.axiom.soap.SOAPEnvelope;
import org.apache.axiom.soap.SOAPHeaderBlock;
import org.apache.axis2.client.Stub;

import com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType;
import com.cibeg.www.esb.common.v1_0.header.ServiceIdentType;
//import com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType;
//import com.cibeg.www.esb.common.v1_0.header.ServiceIdentType;
import com.misys.portal.core.util.JetspeedResources;

/**
 * Generic Web Service specific Util class.
 *
 */
public class WebServiceUtil extends Stub
{

	public static final String SVCNAME = JetspeedResources.getString("webservice.svcname");
	public static final String CONSUMERID = JetspeedResources.getString("webservice.consumerid");
	public static final String RQMODE = JetspeedResources.getString("webservice.rqmode");
	public static final String CONSUMERCHID = JetspeedResources.getString("webservice.consumerchid");
	public static final String LANGPREF = JetspeedResources.getString("webservice.langpref");
	public static final String OPMODE = JetspeedResources.getString("webservice.opmode");
	public static final Boolean ISRETRY = JetspeedResources.getBoolean("webservice.isretry");
	public static final Boolean APPLYRETRY = JetspeedResources.getBoolean("webservice.applyretry");
	public static final String RETRYCOUNT = JetspeedResources.getString("webservice.retrycount");
	public static final String RQUID = JetspeedResources.getString("webservice.rquid");
	public static final String RQUIDCC = JetspeedResources.getString("webservice.requid.cc");
	
	@Override
    protected void addHeader(OMElement omElementToadd, SOAPEnvelope envelop, boolean mustUnderstand) {
        SOAPHeaderBlock soapHeaderBlock = envelop.getHeader().addHeaderBlock(omElementToadd.getLocalName(), omElementToadd.getNamespace());
//        soapHeaderBlock.setMustUnderstand(mustUnderstand);
        OMNode omNode = null;
        Iterator iter = omElementToadd.getChildren();
        while (iter.hasNext()) {
            omNode = (OMNode)iter.next();
            iter.remove();
            soapHeaderBlock.addChild(omNode);
        }
        OMAttribute omatribute = null;
        Iterator iter2 = omElementToadd.getAllAttributes();
        while (iter2.hasNext()) {
            omatribute = (OMAttribute)iter2.next();
            soapHeaderBlock.addAttribute(omatribute);
        }
    }

	
	
	
	
	/*
	 * Construct SOAPHeader.
	 */
	public static void fillMsgHeader(com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1) 
	{
		// Init Headers
		
		com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType msgHdr = com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType.Factory.newInstance();
		ServiceIdentType svcIdent = ServiceIdentType.Factory.newInstance();
		Calendar rqDtTm = Calendar.getInstance();
		rqDtTm.setTime(Calendar.getInstance().getTime());		
		msgHdr.setRqDtTm(rqDtTm);
		
		
		//int random = (int )(Math.random() * 10000 + 99999);
		int random = new SecureRandom().nextInt(99999) + 99999;

		String reqUID = RQUID+random;
		msgHdr.setRqUID(reqUID);
		
		//msgHdr.setRqUID(RQUID);

		com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType msgRqHdr = com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType.Factory.newInstance();
		String asyncRqUID = msgHdr.getRqUID();
		msgRqHdr.setAsyncRqUID(asyncRqUID);
		
		if(CONSUMERID != null){
			msgRqHdr.setConsumerId(CONSUMERID);	
		}
		
		
		
		svcIdent.setSvcName(SVCNAME);
		msgRqHdr.setSvcIdent(svcIdent);
		
		
		ContextRequestHeaderType contextRqHdr = ContextRequestHeaderType.Factory.newInstance();
		if(RQMODE !=null){
			contextRqHdr.setRqMode(RQMODE);	
		}		
		msgRqHdr.setContextRqHdr(contextRqHdr);
		msgHdr.setMsgRqHdr(msgRqHdr);
		msgHdr1.setMsgHdr(msgHdr);	
		
		
	}
	public static void fillMsgHeaderCC(com.cibeg.www.esb.common.v1_0.header.MsgHdrDocument msgHdr1, String refID) 
	{
		// Init Headers
		
		com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType msgHdr = com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType.Factory.newInstance();
		ServiceIdentType svcIdent = ServiceIdentType.Factory.newInstance();
		Calendar rqDtTm = Calendar.getInstance();
		rqDtTm.setTime(Calendar.getInstance().getTime());		
		msgHdr.setRqDtTm(rqDtTm);
		
		//int random = (int )(Math.random() * 10000 + 99999);
		int random = new SecureRandom().nextInt(99999) + 99999;

		String reqUID = RQUIDCC+refID+random;
		msgHdr.setRqUID(reqUID);

		com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType msgRqHdr = com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType.Factory.newInstance();
		String asyncRqUID = msgHdr.getRqUID();
		msgRqHdr.setAsyncRqUID(asyncRqUID);
		
		if(CONSUMERID != null){
			msgRqHdr.setConsumerId(CONSUMERID);	
		}
		
		
		
		svcIdent.setSvcName(SVCNAME);
		msgRqHdr.setSvcIdent(svcIdent);
		
		
		ContextRequestHeaderType contextRqHdr = ContextRequestHeaderType.Factory.newInstance();
		if(RQMODE != null){
			contextRqHdr.setRqMode(RQMODE);	
		}		
		msgRqHdr.setContextRqHdr(contextRqHdr);
		msgHdr.setMsgRqHdr(msgRqHdr);
		msgHdr1.setMsgHdr(msgHdr);	
		
		
	}
}
