/*
 * XML Type:  CardSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cards.impl;
/**
 * An XML CardSelKeysType(@http://www.cibeg.com/esb/financial/objects/v2.0/cards).
 *
 * This is a complex type.
 */
public class CardSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType
{
    
    public CardSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "CardPartyIdent");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName CARDTYPE$4 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName FROMDT$6 = 
        new javax.xml.namespace.QName("", "FromDt");
    private static final javax.xml.namespace.QName TODT$8 = 
        new javax.xml.namespace.QName("", "ToDt");
    
    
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
    public com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent xgetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            return target;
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
    public void xsetCardPartyIdent(com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent)get_store().add_element_user(CARDPARTYIDENT$0);
            }
            target.set(cardPartyIdent);
        }
    }
    
    /**
     * Gets the "CardIdent" element
     */
    public java.lang.String getCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$2, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENT$2);
            }
            target.setStringValue(cardIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    public void xsetCardIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$2);
            }
            target.set(cardIdent);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType.Enum getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType.Enum cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$4);
            }
            target.setEnumValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.ProductTypesEnumType)get_store().add_element_user(CARDTYPE$4);
            }
            target.set(cardType);
        }
    }
    
    /**
     * Gets the "FromDt" element
     */
    public java.util.Calendar getFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(FROMDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "FromDt" element
     */
    public boolean isSetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FROMDT$6) != 0;
        }
    }
    
    /**
     * Sets the "FromDt" element
     */
    public void setFromDt(java.util.Calendar fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FROMDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FROMDT$6);
            }
            target.setCalendarValue(fromDt);
        }
    }
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    public void xsetFromDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType fromDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(FROMDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(FROMDT$6);
            }
            target.set(fromDt);
        }
    }
    
    /**
     * Unsets the "FromDt" element
     */
    public void unsetFromDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FROMDT$6, 0);
        }
    }
    
    /**
     * Gets the "ToDt" element
     */
    public java.util.Calendar getToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(TODT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ToDt" element
     */
    public boolean isSetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TODT$8) != 0;
        }
    }
    
    /**
     * Sets the "ToDt" element
     */
    public void setToDt(java.util.Calendar toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TODT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TODT$8);
            }
            target.setCalendarValue(toDt);
        }
    }
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    public void xsetToDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType toDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(TODT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(TODT$8);
            }
            target.set(toDt);
        }
    }
    
    /**
     * Unsets the "ToDt" element
     */
    public void unsetToDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TODT$8, 0);
        }
    }
    /**
     * An XML CardPartyIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType$CardPartyIdent.
     */
    public static class CardPartyIdentImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v2_0.cards.CardSelKeysType.CardPartyIdent
    {
        
        public CardPartyIdentImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardPartyIdentImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
