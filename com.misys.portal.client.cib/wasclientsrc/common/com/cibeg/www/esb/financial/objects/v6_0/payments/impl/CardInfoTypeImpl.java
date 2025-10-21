/*
 * XML Type:  CardInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments.impl;
/**
 * An XML CardInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public class CardInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.payments.CardInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CardInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "CardPartyIdent");
    private static final javax.xml.namespace.QName SEMAIDENT$2 = 
        new javax.xml.namespace.QName("", "SemaIdent");
    private static final javax.xml.namespace.QName CARDNUM$4 = 
        new javax.xml.namespace.QName("", "CardNum");
    private static final javax.xml.namespace.QName CARDTYPE$6 = 
        new javax.xml.namespace.QName("", "CardType");
    
    
    /**
     * Gets the "CardPartyIdent" element
     */
    public java.lang.String getCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardPartyIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardPartyIdent" element
     */
    public boolean isSetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDPARTYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "CardPartyIdent" element
     */
    public void setCardPartyIdent(java.lang.String cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPARTYIDENT$0);
            }
            target.setStringValue(cardPartyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardPartyIdent" element
     */
    public void xsetCardPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().add_element_user(CARDPARTYIDENT$0);
            }
            target.set(cardPartyIdent);
        }
    }
    
    /**
     * Unsets the "CardPartyIdent" element
     */
    public void unsetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDPARTYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "SemaIdent" element
     */
    public java.lang.String getSemaIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEMAIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SemaIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetSemaIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(SEMAIDENT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "SemaIdent" element
     */
    public boolean isSetSemaIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SEMAIDENT$2) != 0;
        }
    }
    
    /**
     * Sets the "SemaIdent" element
     */
    public void setSemaIdent(java.lang.String semaIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SEMAIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SEMAIDENT$2);
            }
            target.setStringValue(semaIdent);
        }
    }
    
    /**
     * Sets (as xml) the "SemaIdent" element
     */
    public void xsetSemaIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type semaIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(SEMAIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(SEMAIDENT$2);
            }
            target.set(semaIdent);
        }
    }
    
    /**
     * Unsets the "SemaIdent" element
     */
    public void unsetSemaIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SEMAIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "CardNum" element
     */
    public java.lang.String getCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDNUM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardNum" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDNUM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardNum" element
     */
    public boolean isSetCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDNUM$4) != 0;
        }
    }
    
    /**
     * Sets the "CardNum" element
     */
    public void setCardNum(java.lang.String cardNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDNUM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDNUM$4);
            }
            target.setStringValue(cardNum);
        }
    }
    
    /**
     * Sets (as xml) the "CardNum" element
     */
    public void xsetCardNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDNUM$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CARDNUM$4);
            }
            target.set(cardNum);
        }
    }
    
    /**
     * Unsets the "CardNum" element
     */
    public void unsetCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDNUM$4, 0);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public java.lang.String getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.CardTypeEnumType xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardTypeEnumType)get_store().find_element_user(CARDTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardType" element
     */
    public boolean isSetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(java.lang.String cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$6);
            }
            target.setStringValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v6_0.enums.CardTypeEnumType cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardTypeEnumType)get_store().find_element_user(CARDTYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.CardTypeEnumType)get_store().add_element_user(CARDTYPE$6);
            }
            target.set(cardType);
        }
    }
    
    /**
     * Unsets the "CardType" element
     */
    public void unsetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDTYPE$6, 0);
        }
    }
}
