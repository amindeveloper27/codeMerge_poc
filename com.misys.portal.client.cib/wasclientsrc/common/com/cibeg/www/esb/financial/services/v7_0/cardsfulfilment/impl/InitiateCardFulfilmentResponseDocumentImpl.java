/*
 * An XML document type.
 * Localname: InitiateCardFulfilmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one InitiateCardFulfilmentResponse(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiateCardFulfilmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.InitiateCardFulfilmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCardFulfilmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATECARDFULFILMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "InitiateCardFulfilmentResponse");
    
    
    /**
     * Gets the "InitiateCardFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardResponse getInitiateCardFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardResponse target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardResponse)get_store().find_element_user(INITIATECARDFULFILMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiateCardFulfilmentResponse" element
     */
    public void setInitiateCardFulfilmentResponse(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardResponse initiateCardFulfilmentResponse)
    {
        generatedSetterHelperImpl(initiateCardFulfilmentResponse, INITIATECARDFULFILMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiateCardFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardResponse addNewInitiateCardFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardResponse target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.IssueCardResponse)get_store().add_element_user(INITIATECARDFULFILMENTRESPONSE$0);
            return target;
        }
    }
}
