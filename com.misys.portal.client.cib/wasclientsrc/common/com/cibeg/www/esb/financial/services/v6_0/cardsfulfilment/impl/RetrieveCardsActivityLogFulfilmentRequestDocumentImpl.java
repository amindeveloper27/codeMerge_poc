/*
 * An XML document type.
 * Localname: RetrieveCardsActivityLogFulfilmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one RetrieveCardsActivityLogFulfilmentRequest(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCardsActivityLogFulfilmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCardsActivityLogFulfilmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECARDSACTIVITYLOGFULFILMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "RetrieveCardsActivityLogFulfilmentRequest");
    
    
    /**
     * Gets the "RetrieveCardsActivityLogFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivitySelkeysType getRetrieveCardsActivityLogFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivitySelkeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivitySelkeysType)get_store().find_element_user(RETRIEVECARDSACTIVITYLOGFULFILMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCardsActivityLogFulfilmentRequest" element
     */
    public void setRetrieveCardsActivityLogFulfilmentRequest(com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivitySelkeysType retrieveCardsActivityLogFulfilmentRequest)
    {
        generatedSetterHelperImpl(retrieveCardsActivityLogFulfilmentRequest, RETRIEVECARDSACTIVITYLOGFULFILMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCardsActivityLogFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivitySelkeysType addNewRetrieveCardsActivityLogFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivitySelkeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivitySelkeysType)get_store().add_element_user(RETRIEVECARDSACTIVITYLOGFULFILMENTREQUEST$0);
            return target;
        }
    }
}
