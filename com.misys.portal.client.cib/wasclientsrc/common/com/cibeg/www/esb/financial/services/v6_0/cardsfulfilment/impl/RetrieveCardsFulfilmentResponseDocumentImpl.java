/*
 * An XML document type.
 * Localname: RetrieveCardsFulfilmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one RetrieveCardsFulfilmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCardsFulfilmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.RetrieveCardsFulfilmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCardsFulfilmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECARDSFULFILMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "RetrieveCardsFulfilmentResponse");
    
    
    /**
     * Gets the "RetrieveCardsFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType getRetrieveCardsFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType)get_store().find_element_user(RETRIEVECARDSFULFILMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCardsFulfilmentResponse" element
     */
    public void setRetrieveCardsFulfilmentResponse(com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType retrieveCardsFulfilmentResponse)
    {
        generatedSetterHelperImpl(retrieveCardsFulfilmentResponse, RETRIEVECARDSFULFILMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCardsFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType addNewRetrieveCardsFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType)get_store().add_element_user(RETRIEVECARDSFULFILMENTRESPONSE$0);
            return target;
        }
    }
}
