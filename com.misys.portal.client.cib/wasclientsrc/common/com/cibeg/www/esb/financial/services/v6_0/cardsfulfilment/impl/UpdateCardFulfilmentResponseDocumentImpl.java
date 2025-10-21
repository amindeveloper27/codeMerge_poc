/*
 * An XML document type.
 * Localname: UpdateCardFulfilmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one UpdateCardFulfilmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class UpdateCardFulfilmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.UpdateCardFulfilmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateCardFulfilmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATECARDFULFILMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "UpdateCardFulfilmentResponse");
    
    
    /**
     * Gets the "UpdateCardFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs getUpdateCardFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs)get_store().find_element_user(UPDATECARDFULFILMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UpdateCardFulfilmentResponse" element
     */
    public void setUpdateCardFulfilmentResponse(com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs updateCardFulfilmentResponse)
    {
        generatedSetterHelperImpl(updateCardFulfilmentResponse, UPDATECARDFULFILMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UpdateCardFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs addNewUpdateCardFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs)get_store().add_element_user(UPDATECARDFULFILMENTRESPONSE$0);
            return target;
        }
    }
}
