/*
 * An XML document type.
 * Localname: CardIdent
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardIdentDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * A document containing one CardIdent(@http://www.cibeg.com/esb/financial/objects/v6.0/cards) element.
 *
 * This is a complex type.
 */
public class CardIdentDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardIdentDocument
{
    private static final long serialVersionUID = 1L;
    
    public CardIdentDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/cards", "CardIdent");
    
    
    /**
     * Gets the "CardIdent" element
     */
    public java.lang.String getCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardIdent" element
     */
    public void setCardIdent(java.lang.String cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$0);
            }
            target.setStringValue(cardIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    public void xsetCardIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$0);
            }
            target.set(cardIdent);
        }
    }
}
