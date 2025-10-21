/*
 * XML Type:  DebitCardsPositiontype
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML DebitCardsPositiontype(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class DebitCardsPositiontypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype
{
    private static final long serialVersionUID = 1L;
    
    public DebitCardsPositiontypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/cards", "CardIdent");
    private static final javax.xml.namespace.QName CARDHOLDERNAME$2 = 
        new javax.xml.namespace.QName("", "CardHoldername");
    private static final javax.xml.namespace.QName CARDTYPE$4 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName EXPDT$6 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName ACTIVATIONDT$8 = 
        new javax.xml.namespace.QName("", "ActivationDt");
    private static final javax.xml.namespace.QName ACTIVATIONUSR$10 = 
        new javax.xml.namespace.QName("", "ActivationUsr");
    private static final javax.xml.namespace.QName ACTIVATIONIND$12 = 
        new javax.xml.namespace.QName("", "ActivationInd");
    private static final javax.xml.namespace.QName MASKEDCARDNUM$14 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/cards", "MaskedCardNum");
    private static final javax.xml.namespace.QName CARDSATUS$16 = 
        new javax.xml.namespace.QName("", "CardSatus");
    private static final javax.xml.namespace.QName CURCODE$18 = 
        new javax.xml.namespace.QName("", "CurCode");
    
    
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
    
    /**
     * Gets the "CardHoldername" element
     */
    public java.lang.String getCardHoldername()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardHoldername" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetCardHoldername()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CARDHOLDERNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardHoldername" element
     */
    public boolean isSetCardHoldername()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDHOLDERNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "CardHoldername" element
     */
    public void setCardHoldername(java.lang.String cardHoldername)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDHOLDERNAME$2);
            }
            target.setStringValue(cardHoldername);
        }
    }
    
    /**
     * Sets (as xml) the "CardHoldername" element
     */
    public void xsetCardHoldername(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type cardHoldername)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CARDHOLDERNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(CARDHOLDERNAME$2);
            }
            target.set(cardHoldername);
        }
    }
    
    /**
     * Unsets the "CardHoldername" element
     */
    public void unsetCardHoldername()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDHOLDERNAME$2, 0);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType.Enum getCardType()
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
            return (com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType)get_store().find_element_user(CARDTYPE$4, 0);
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
            return get_store().count_elements(CARDTYPE$4) != 0;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType.Enum cardType)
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
    public void xsetCardType(com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType)get_store().find_element_user(CARDTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType)get_store().add_element_user(CARDTYPE$4);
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
            get_store().remove_element(CARDTYPE$4, 0);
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
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$6, 0);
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
    public void xsetExpDt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$6);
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
     * Gets the "ActivationDt" element
     */
    public java.util.Calendar getActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationDt" element
     */
    public boolean isSetActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONDT$8) != 0;
        }
    }
    
    /**
     * Sets the "ActivationDt" element
     */
    public void setActivationDt(java.util.Calendar activationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONDT$8);
            }
            target.setCalendarValue(activationDt);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationDt" element
     */
    public void xsetActivationDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType activationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(ACTIVATIONDT$8);
            }
            target.set(activationDt);
        }
    }
    
    /**
     * Unsets the "ActivationDt" element
     */
    public void unsetActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONDT$8, 0);
        }
    }
    
    /**
     * Gets the "ActivationUsr" element
     */
    public java.lang.String getActivationUsr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONUSR$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationUsr" element
     */
    public org.apache.xmlbeans.XmlString xgetActivationUsr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVATIONUSR$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationUsr" element
     */
    public boolean isSetActivationUsr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONUSR$10) != 0;
        }
    }
    
    /**
     * Sets the "ActivationUsr" element
     */
    public void setActivationUsr(java.lang.String activationUsr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONUSR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONUSR$10);
            }
            target.setStringValue(activationUsr);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationUsr" element
     */
    public void xsetActivationUsr(org.apache.xmlbeans.XmlString activationUsr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVATIONUSR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIVATIONUSR$10);
            }
            target.set(activationUsr);
        }
    }
    
    /**
     * Unsets the "ActivationUsr" element
     */
    public void unsetActivationUsr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONUSR$10, 0);
        }
    }
    
    /**
     * Gets the "ActivationInd" element
     */
    public java.lang.String getActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationInd" element
     */
    public org.apache.xmlbeans.XmlString xgetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVATIONIND$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationInd" element
     */
    public boolean isSetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONIND$12) != 0;
        }
    }
    
    /**
     * Sets the "ActivationInd" element
     */
    public void setActivationInd(java.lang.String activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONIND$12);
            }
            target.setStringValue(activationInd);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationInd" element
     */
    public void xsetActivationInd(org.apache.xmlbeans.XmlString activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVATIONIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIVATIONIND$12);
            }
            target.set(activationInd);
        }
    }
    
    /**
     * Unsets the "ActivationInd" element
     */
    public void unsetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONIND$12, 0);
        }
    }
    
    /**
     * Gets the "MaskedCardNum" element
     */
    public java.lang.String getMaskedCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MASKEDCARDNUM$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaskedCardNum" element
     */
    public org.apache.xmlbeans.XmlString xgetMaskedCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MASKEDCARDNUM$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaskedCardNum" element
     */
    public boolean isSetMaskedCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MASKEDCARDNUM$14) != 0;
        }
    }
    
    /**
     * Sets the "MaskedCardNum" element
     */
    public void setMaskedCardNum(java.lang.String maskedCardNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MASKEDCARDNUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MASKEDCARDNUM$14);
            }
            target.setStringValue(maskedCardNum);
        }
    }
    
    /**
     * Sets (as xml) the "MaskedCardNum" element
     */
    public void xsetMaskedCardNum(org.apache.xmlbeans.XmlString maskedCardNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MASKEDCARDNUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MASKEDCARDNUM$14);
            }
            target.set(maskedCardNum);
        }
    }
    
    /**
     * Unsets the "MaskedCardNum" element
     */
    public void unsetMaskedCardNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MASKEDCARDNUM$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSATUS$16, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSATUS$16, 0);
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
            return get_store().count_elements(CARDSATUS$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSATUS$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSATUS$16);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSATUS$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDSATUS$16);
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
            get_store().remove_element(CARDSATUS$16, 0);
        }
    }
    
    /**
     * Gets the "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().find_element_user(CURCODE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurCode" element
     */
    public boolean isSetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURCODE$18) != 0;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType curCode)
    {
        generatedSetterHelperImpl(curCode, CURCODE$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType addNewCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().add_element_user(CURCODE$18);
            return target;
        }
    }
    
    /**
     * Unsets the "CurCode" element
     */
    public void unsetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURCODE$18, 0);
        }
    }
    /**
     * An XML CardType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype$CardType.
     */
    public static class CardTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.cards.DebitCardsPositiontype.CardType
    {
        private static final long serialVersionUID = 1L;
        
        public CardTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
