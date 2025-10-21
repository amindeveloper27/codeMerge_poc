/*
 * An XML document type.
 * Localname: RetrieveCardsActivityLogFulfilmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one RetrieveCardsActivityLogFulfilmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCardsActivityLogFulfilmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCardsActivityLogFulfilmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCardsActivityLogFulfilmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECARDSACTIVITYLOGFULFILMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "RetrieveCardsActivityLogFulfilmentResponse");
    
    
    /**
     * Gets the "RetrieveCardsActivityLogFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType getRetrieveCardsActivityLogFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType)get_store().find_element_user(RETRIEVECARDSACTIVITYLOGFULFILMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCardsActivityLogFulfilmentResponse" element
     */
    public void setRetrieveCardsActivityLogFulfilmentResponse(com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType retrieveCardsActivityLogFulfilmentResponse)
    {
        generatedSetterHelperImpl(retrieveCardsActivityLogFulfilmentResponse, RETRIEVECARDSACTIVITYLOGFULFILMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCardsActivityLogFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType addNewRetrieveCardsActivityLogFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsActivityInfoType)get_store().add_element_user(RETRIEVECARDSACTIVITYLOGFULFILMENTRESPONSE$0);
            return target;
        }
    }
}
