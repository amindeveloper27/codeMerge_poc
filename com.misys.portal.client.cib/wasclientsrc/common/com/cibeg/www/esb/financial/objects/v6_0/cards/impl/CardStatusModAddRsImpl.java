/*
 * XML Type:  CardStatusModAddRs
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML CardStatusModAddRs(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CardStatusModAddRsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusModAddRs
{
    private static final long serialVersionUID = 1L;
    
    public CardStatusModAddRsImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDIDENT$0 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName CARDREF$2 = 
        new javax.xml.namespace.QName("", "CardRef");
    private static final javax.xml.namespace.QName CARDSTATUS$4 = 
        new javax.xml.namespace.QName("", "CardStatus");
    
    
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
     * True if has "CardIdent" element
     */
    public boolean isSetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDIDENT$0) != 0;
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
    
    /**
     * Unsets the "CardIdent" element
     */
    public void unsetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "CardRef" element
     */
    public java.lang.String getCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDREF$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDREF$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardRef" element
     */
    public boolean isSetCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDREF$2) != 0;
        }
    }
    
    /**
     * Sets the "CardRef" element
     */
    public void setCardRef(java.lang.String cardRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDREF$2);
            }
            target.setStringValue(cardRef);
        }
    }
    
    /**
     * Sets (as xml) the "CardRef" element
     */
    public void xsetCardRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CARDREF$2);
            }
            target.set(cardRef);
        }
    }
    
    /**
     * Unsets the "CardRef" element
     */
    public void unsetCardRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDREF$2, 0);
        }
    }
    
    /**
     * Gets the "CardStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusType getCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusType)get_store().find_element_user(CARDSTATUS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardStatus" element
     */
    public boolean isSetCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSTATUS$4) != 0;
        }
    }
    
    /**
     * Sets the "CardStatus" element
     */
    public void setCardStatus(com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusType cardStatus)
    {
        generatedSetterHelperImpl(cardStatus, CARDSTATUS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusType addNewCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardStatusType)get_store().add_element_user(CARDSTATUS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CardStatus" element
     */
    public void unsetCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSTATUS$4, 0);
        }
    }
}
