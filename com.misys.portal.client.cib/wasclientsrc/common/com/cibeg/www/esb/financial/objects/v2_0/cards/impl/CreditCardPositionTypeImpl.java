/*
 * XML Type:  CreditCardPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cards.impl;
/**
 * An XML CreditCardPositionType(@http://www.cibeg.com/esb/financial/objects/v2.0/cards).
 *
 * This is a complex type.
 */
public class CreditCardPositionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType
{
    
    public CreditCardPositionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/cards", "CardIdent");
    private static final javax.xml.namespace.QName SEMAIDENT$2 = 
        new javax.xml.namespace.QName("", "SemaIdent");
    private static final javax.xml.namespace.QName CARDHOLDERNAME$4 = 
        new javax.xml.namespace.QName("", "CardHolderName");
    private static final javax.xml.namespace.QName EXPDT$6 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName CARDSATUS$8 = 
        new javax.xml.namespace.QName("", "CardSatus");
    private static final javax.xml.namespace.QName TOTALLIMIT$10 = 
        new javax.xml.namespace.QName("", "TotalLimit");
    
    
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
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
    public void xsetCardIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$0);
            }
            target.set(cardIdent);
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
    public com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent xgetSemaIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent)get_store().find_element_user(SEMAIDENT$2, 0);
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
    public void xsetSemaIdent(com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent semaIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent)get_store().find_element_user(SEMAIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent)get_store().add_element_user(SEMAIDENT$2);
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
     * Gets the "CardHolderName" element
     */
    public java.lang.String getCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardHolderName" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type xgetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type)get_store().find_element_user(CARDHOLDERNAME$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardHolderName" element
     */
    public boolean isSetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDHOLDERNAME$4) != 0;
        }
    }
    
    /**
     * Sets the "CardHolderName" element
     */
    public void setCardHolderName(java.lang.String cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDHOLDERNAME$4);
            }
            target.setStringValue(cardHolderName);
        }
    }
    
    /**
     * Sets (as xml) the "CardHolderName" element
     */
    public void xsetCardHolderName(com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type)get_store().find_element_user(CARDHOLDERNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type)get_store().add_element_user(CARDHOLDERNAME$4);
            }
            target.set(cardHolderName);
        }
    }
    
    /**
     * Unsets the "CardHolderName" element
     */
    public void unsetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDHOLDERNAME$4, 0);
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.lang.String getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpDt" element
     */
    public boolean isSetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPDT$6) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.lang.String expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$6);
            }
            target.setStringValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$6);
            }
            target.set(expDt);
        }
    }
    
    /**
     * Unsets the "ExpDt" element
     */
    public void unsetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPDT$6, 0);
        }
    }
    
    /**
     * Gets the "CardSatus" element
     */
    public java.lang.String getCardSatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardSatus" element
     */
    public org.apache.xmlbeans.XmlString xgetCardSatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSATUS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardSatus" element
     */
    public boolean isSetCardSatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "CardSatus" element
     */
    public void setCardSatus(java.lang.String cardSatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSATUS$8);
            }
            target.setStringValue(cardSatus);
        }
    }
    
    /**
     * Sets (as xml) the "CardSatus" element
     */
    public void xsetCardSatus(org.apache.xmlbeans.XmlString cardSatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDSATUS$8);
            }
            target.set(cardSatus);
        }
    }
    
    /**
     * Unsets the "CardSatus" element
     */
    public void unsetCardSatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSATUS$8, 0);
        }
    }
    
    /**
     * Gets the "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALLIMIT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalLimit" element
     */
    public boolean isSetTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALLIMIT$10) != 0;
        }
    }
    
    /**
     * Sets the "TotalLimit" element
     */
    public void setTotalLimit(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType totalLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALLIMIT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALLIMIT$10);
            }
            target.set(totalLimit);
        }
    }
    
    /**
     * Appends and returns a new empty "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALLIMIT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalLimit" element
     */
    public void unsetTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALLIMIT$10, 0);
        }
    }
    /**
     * An XML SemaIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType$SemaIdent.
     */
    public static class SemaIdentImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v2_0.cards.CreditCardPositionType.SemaIdent
    {
        
        public SemaIdentImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected SemaIdentImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
