/*
 * An XML document type.
 * Localname: RetrieveCardsFulfilmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one RetrieveCardsFulfilmentRequest(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCardsFulfilmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.RetrieveCardsFulfilmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCardsFulfilmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECARDSFULFILMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "RetrieveCardsFulfilmentRequest");
    
    
    /**
     * Gets the "RetrieveCardsFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType getRetrieveCardsFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().find_element_user(RETRIEVECARDSFULFILMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCardsFulfilmentRequest" element
     */
    public void setRetrieveCardsFulfilmentRequest(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType retrieveCardsFulfilmentRequest)
    {
        generatedSetterHelperImpl(retrieveCardsFulfilmentRequest, RETRIEVECARDSFULFILMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCardsFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType addNewRetrieveCardsFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().add_element_user(RETRIEVECARDSFULFILMENTREQUEST$0);
            return target;
        }
    }
}
