/*
 * An XML document type.
 * Localname: InitiateCardFulfilmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one InitiateCardFulfilmentRequest(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiateCardFulfilmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.InitiateCardFulfilmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCardFulfilmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATECARDFULFILMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "InitiateCardFulfilmentRequest");
    
    
    /**
     * Gets the "InitiateCardFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardInfo getInitiateCardFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardInfo target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardInfo)get_store().find_element_user(INITIATECARDFULFILMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiateCardFulfilmentRequest" element
     */
    public void setInitiateCardFulfilmentRequest(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardInfo initiateCardFulfilmentRequest)
    {
        generatedSetterHelperImpl(initiateCardFulfilmentRequest, INITIATECARDFULFILMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiateCardFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardInfo addNewInitiateCardFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardInfo target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.IssueCardInfo)get_store().add_element_user(INITIATECARDFULFILMENTREQUEST$0);
            return target;
        }
    }
}
