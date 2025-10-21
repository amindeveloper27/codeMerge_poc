/*
 * An XML document type.
 * Localname: UpdateCardFulfilmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one UpdateCardFulfilmentRequest(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class UpdateCardFulfilmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.UpdateCardFulfilmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateCardFulfilmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATECARDFULFILMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "UpdateCardFulfilmentRequest");
    
    
    /**
     * Gets the "UpdateCardFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRq getUpdateCardFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRq target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRq)get_store().find_element_user(UPDATECARDFULFILMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UpdateCardFulfilmentRequest" element
     */
    public void setUpdateCardFulfilmentRequest(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRq updateCardFulfilmentRequest)
    {
        generatedSetterHelperImpl(updateCardFulfilmentRequest, UPDATECARDFULFILMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UpdateCardFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRq addNewUpdateCardFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRq target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRq)get_store().add_element_user(UPDATECARDFULFILMENTREQUEST$0);
            return target;
        }
    }
}
