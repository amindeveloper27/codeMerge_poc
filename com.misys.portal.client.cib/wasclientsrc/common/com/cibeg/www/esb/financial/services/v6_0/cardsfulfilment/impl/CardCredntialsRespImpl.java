/*
 * XML Type:  CardCredntialsResp
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML CardCredntialsResp(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class CardCredntialsRespImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp
{
    private static final long serialVersionUID = 1L;
    
    public CardCredntialsRespImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDSELKEY$0 = 
        new javax.xml.namespace.QName("", "CardSelKey");
    
    
    /**
     * Gets the "CardSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType getCardSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType)get_store().find_element_user(CARDSELKEY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CardSelKey" element
     */
    public void setCardSelKey(com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType cardSelKey)
    {
        generatedSetterHelperImpl(cardSelKey, CARDSELKEY$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardSelKey" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType addNewCardSelKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType)get_store().add_element_user(CARDSELKEY$0);
            return target;
        }
    }
}
