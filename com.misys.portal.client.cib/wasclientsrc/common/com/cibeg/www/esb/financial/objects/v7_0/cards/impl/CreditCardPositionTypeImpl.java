/*
 * XML Type:  CreditCardPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML CreditCardPositionType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class CreditCardPositionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType
{
    private static final long serialVersionUID = 1L;
    
    public CreditCardPositionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/cards", "CardIdent");
    private static final javax.xml.namespace.QName SEMAIDENT$2 = 
        new javax.xml.namespace.QName("", "SemaIdent");
    private static final javax.xml.namespace.QName CARDHOLDERNAME$4 = 
        new javax.xml.namespace.QName("", "CardHolderName");
    private static final javax.xml.namespace.QName EXPDT$6 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName CARDSATUS$8 = 
        new javax.xml.namespace.QName("", "CardSatus");
    private static final javax.xml.namespace.QName CARDSTATUSDESC$10 = 
        new javax.xml.namespace.QName("", "CardStatusDesc");
    private static final javax.xml.namespace.QName TOTALLIMIT$12 = 
        new javax.xml.namespace.QName("", "TotalLimit");
    private static final javax.xml.namespace.QName OWNERPARTY$14 = 
        new javax.xml.namespace.QName("", "OwnerParty");
    private static final javax.xml.namespace.QName CARDTYPE$16 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName CREDACCT$18 = 
        new javax.xml.namespace.QName("", "CredAcct");
    private static final javax.xml.namespace.QName AVAILCRED$20 = 
        new javax.xml.namespace.QName("", "AvailCred");
    private static final javax.xml.namespace.QName CARDBAL$22 = 
        new javax.xml.namespace.QName("", "CardBal");
    private static final javax.xml.namespace.QName MASKEDCARDNUM$24 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/cards", "MaskedCardNum");
    private static final javax.xml.namespace.QName CARDKEY$26 = 
        new javax.xml.namespace.QName("", "CardKey");
    private static final javax.xml.namespace.QName CURRENTBALANCE$28 = 
        new javax.xml.namespace.QName("", "CurrentBalance");
    private static final javax.xml.namespace.QName DCFLAG$30 = 
        new javax.xml.namespace.QName("", "DCFlag");
    private static final javax.xml.namespace.QName AUTHORISEDBALANCE$32 = 
        new javax.xml.namespace.QName("", "AuthorisedBalance");
    private static final javax.xml.namespace.QName EMBOSSINGNAME$34 = 
        new javax.xml.namespace.QName("", "EmbossingName");
    private static final javax.xml.namespace.QName DIRECTDEBITACCOUNT$36 = 
        new javax.xml.namespace.QName("", "DirectDebitAccount");
    private static final javax.xml.namespace.QName DIRECTDEBITPERCENTAGE$38 = 
        new javax.xml.namespace.QName("", "DirectDebitPercentage");
    
    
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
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
    public void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(CARDIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(CARDIDENT$0);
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
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent xgetSemaIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent)get_store().find_element_user(SEMAIDENT$2, 0);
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
    public void xsetSemaIdent(com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent semaIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent)get_store().find_element_user(SEMAIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent)get_store().add_element_user(SEMAIDENT$2);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type xgetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(CARDHOLDERNAME$4, 0);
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
    public void xsetCardHolderName(com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().find_element_user(CARDHOLDERNAME$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC100Type)get_store().add_element_user(CARDHOLDERNAME$4);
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
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$6, 0);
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
    public void xsetExpDt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$6);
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
     * Gets the "CardStatusDesc" element
     */
    public java.lang.String getCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSDESC$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardStatusDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSTATUSDESC$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardStatusDesc" element
     */
    public boolean isSetCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSTATUSDESC$10) != 0;
        }
    }
    
    /**
     * Sets the "CardStatusDesc" element
     */
    public void setCardStatusDesc(java.lang.String cardStatusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSDESC$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUSDESC$10);
            }
            target.setStringValue(cardStatusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "CardStatusDesc" element
     */
    public void xsetCardStatusDesc(org.apache.xmlbeans.XmlString cardStatusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSTATUSDESC$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDSTATUSDESC$10);
            }
            target.set(cardStatusDesc);
        }
    }
    
    /**
     * Unsets the "CardStatusDesc" element
     */
    public void unsetCardStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSTATUSDESC$10, 0);
        }
    }
    
    /**
     * Gets the "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALLIMIT$12, 0);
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
            return get_store().count_elements(TOTALLIMIT$12) != 0;
        }
    }
    
    /**
     * Sets the "TotalLimit" element
     */
    public void setTotalLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalLimit)
    {
        generatedSetterHelperImpl(totalLimit, TOTALLIMIT$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALLIMIT$12);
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
            get_store().remove_element(TOTALLIMIT$12, 0);
        }
    }
    
    /**
     * Gets the "OwnerParty" element
     */
    public java.lang.String getOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OwnerParty" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType xgetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "OwnerParty" element
     */
    public boolean isSetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OWNERPARTY$14) != 0;
        }
    }
    
    /**
     * Sets the "OwnerParty" element
     */
    public void setOwnerParty(java.lang.String ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OWNERPARTY$14);
            }
            target.setStringValue(ownerParty);
        }
    }
    
    /**
     * Sets (as xml) the "OwnerParty" element
     */
    public void xsetOwnerParty(com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CardOwnerPartyOpenEnumType)get_store().add_element_user(OWNERPARTY$14);
            }
            target.set(ownerParty);
        }
    }
    
    /**
     * Unsets the "OwnerParty" element
     */
    public void unsetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OWNERPARTY$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$16, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType)get_store().find_element_user(CARDTYPE$16, 0);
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
            return get_store().count_elements(CARDTYPE$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$16);
            }
            target.setStringValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType)get_store().find_element_user(CARDTYPE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CardListTypeEnumType)get_store().add_element_user(CARDTYPE$16);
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
            get_store().remove_element(CARDTYPE$16, 0);
        }
    }
    
    /**
     * Gets the "CredAcct" element
     */
    public java.lang.String getCredAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDACCT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CredAcct" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCredAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CREDACCT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "CredAcct" element
     */
    public boolean isSetCredAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDACCT$18) != 0;
        }
    }
    
    /**
     * Sets the "CredAcct" element
     */
    public void setCredAcct(java.lang.String credAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CREDACCT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CREDACCT$18);
            }
            target.setStringValue(credAcct);
        }
    }
    
    /**
     * Sets (as xml) the "CredAcct" element
     */
    public void xsetCredAcct(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type credAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CREDACCT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(CREDACCT$18);
            }
            target.set(credAcct);
        }
    }
    
    /**
     * Unsets the "CredAcct" element
     */
    public void unsetCredAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDACCT$18, 0);
        }
    }
    
    /**
     * Gets the "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCRED$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailCred" element
     */
    public boolean isSetAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILCRED$20) != 0;
        }
    }
    
    /**
     * Sets the "AvailCred" element
     */
    public void setAvailCred(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType availCred)
    {
        generatedSetterHelperImpl(availCred, AVAILCRED$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCRED$20);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailCred" element
     */
    public void unsetAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILCRED$20, 0);
        }
    }
    
    /**
     * Gets array of all "CardBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] getCardBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDBAL$22, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getCardBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().find_element_user(CARDBAL$22, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardBal" element
     */
    public int sizeOfCardBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDBAL$22);
        }
    }
    
    /**
     * Sets array of all "CardBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCardBalArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] cardBalArray)
    {
        check_orphaned();
        arraySetterHelper(cardBalArray, CARDBAL$22);
    }
    
    /**
     * Sets ith "CardBal" element
     */
    public void setCardBalArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType cardBal)
    {
        generatedSetterHelperImpl(cardBal, CARDBAL$22, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType insertNewCardBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().insert_element_user(CARDBAL$22, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewCardBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType)get_store().add_element_user(CARDBAL$22);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardBal" element
     */
    public void removeCardBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDBAL$22, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MASKEDCARDNUM$24, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MASKEDCARDNUM$24, 0);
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
            return get_store().count_elements(MASKEDCARDNUM$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MASKEDCARDNUM$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MASKEDCARDNUM$24);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MASKEDCARDNUM$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MASKEDCARDNUM$24);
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
            get_store().remove_element(MASKEDCARDNUM$24, 0);
        }
    }
    
    /**
     * Gets the "CardKey" element
     */
    public java.lang.String getCardKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDKEY$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardKey" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type xgetCardKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type)get_store().find_element_user(CARDKEY$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardKey" element
     */
    public boolean isSetCardKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDKEY$26) != 0;
        }
    }
    
    /**
     * Sets the "CardKey" element
     */
    public void setCardKey(java.lang.String cardKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDKEY$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDKEY$26);
            }
            target.setStringValue(cardKey);
        }
    }
    
    /**
     * Sets (as xml) the "CardKey" element
     */
    public void xsetCardKey(com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type cardKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type)get_store().find_element_user(CARDKEY$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC18Type)get_store().add_element_user(CARDKEY$26);
            }
            target.set(cardKey);
        }
    }
    
    /**
     * Unsets the "CardKey" element
     */
    public void unsetCardKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDKEY$26, 0);
        }
    }
    
    /**
     * Gets the "CurrentBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(CURRENTBALANCE$28, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurrentBalance" element
     */
    public boolean isSetCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENTBALANCE$28) != 0;
        }
    }
    
    /**
     * Sets the "CurrentBalance" element
     */
    public void setCurrentBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType currentBalance)
    {
        generatedSetterHelperImpl(currentBalance, CURRENTBALANCE$28, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurrentBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(CURRENTBALANCE$28);
            return target;
        }
    }
    
    /**
     * Unsets the "CurrentBalance" element
     */
    public void unsetCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENTBALANCE$28, 0);
        }
    }
    
    /**
     * Gets the "DCFlag" element
     */
    public java.lang.String getDCFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCFLAG$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DCFlag" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetDCFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(DCFLAG$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "DCFlag" element
     */
    public boolean isSetDCFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DCFLAG$30) != 0;
        }
    }
    
    /**
     * Sets the "DCFlag" element
     */
    public void setDCFlag(java.lang.String dcFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DCFLAG$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DCFLAG$30);
            }
            target.setStringValue(dcFlag);
        }
    }
    
    /**
     * Sets (as xml) the "DCFlag" element
     */
    public void xsetDCFlag(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type dcFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(DCFLAG$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(DCFLAG$30);
            }
            target.set(dcFlag);
        }
    }
    
    /**
     * Unsets the "DCFlag" element
     */
    public void unsetDCFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DCFLAG$30, 0);
        }
    }
    
    /**
     * Gets the "AuthorisedBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getAuthorisedBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(AUTHORISEDBALANCE$32, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AuthorisedBalance" element
     */
    public boolean isSetAuthorisedBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHORISEDBALANCE$32) != 0;
        }
    }
    
    /**
     * Sets the "AuthorisedBalance" element
     */
    public void setAuthorisedBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType authorisedBalance)
    {
        generatedSetterHelperImpl(authorisedBalance, AUTHORISEDBALANCE$32, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AuthorisedBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewAuthorisedBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(AUTHORISEDBALANCE$32);
            return target;
        }
    }
    
    /**
     * Unsets the "AuthorisedBalance" element
     */
    public void unsetAuthorisedBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHORISEDBALANCE$32, 0);
        }
    }
    
    /**
     * Gets the "EmbossingName" element
     */
    public java.lang.String getEmbossingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSINGNAME$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmbossingName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetEmbossingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(EMBOSSINGNAME$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmbossingName" element
     */
    public boolean isSetEmbossingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMBOSSINGNAME$34) != 0;
        }
    }
    
    /**
     * Sets the "EmbossingName" element
     */
    public void setEmbossingName(java.lang.String embossingName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSINGNAME$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSINGNAME$34);
            }
            target.setStringValue(embossingName);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossingName" element
     */
    public void xsetEmbossingName(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type embossingName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().find_element_user(EMBOSSINGNAME$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type)get_store().add_element_user(EMBOSSINGNAME$34);
            }
            target.set(embossingName);
        }
    }
    
    /**
     * Unsets the "EmbossingName" element
     */
    public void unsetEmbossingName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMBOSSINGNAME$34, 0);
        }
    }
    
    /**
     * Gets the "DirectDebitAccount" element
     */
    public java.lang.String getDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITACCOUNT$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DirectDebitAccount" element
     */
    public org.apache.xmlbeans.XmlString xgetDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITACCOUNT$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "DirectDebitAccount" element
     */
    public boolean isSetDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DIRECTDEBITACCOUNT$36) != 0;
        }
    }
    
    /**
     * Sets the "DirectDebitAccount" element
     */
    public void setDirectDebitAccount(java.lang.String directDebitAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITACCOUNT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIRECTDEBITACCOUNT$36);
            }
            target.setStringValue(directDebitAccount);
        }
    }
    
    /**
     * Sets (as xml) the "DirectDebitAccount" element
     */
    public void xsetDirectDebitAccount(org.apache.xmlbeans.XmlString directDebitAccount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITACCOUNT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DIRECTDEBITACCOUNT$36);
            }
            target.set(directDebitAccount);
        }
    }
    
    /**
     * Unsets the "DirectDebitAccount" element
     */
    public void unsetDirectDebitAccount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DIRECTDEBITACCOUNT$36, 0);
        }
    }
    
    /**
     * Gets the "DirectDebitPercentage" element
     */
    public java.lang.String getDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITPERCENTAGE$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DirectDebitPercentage" element
     */
    public org.apache.xmlbeans.XmlString xgetDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITPERCENTAGE$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "DirectDebitPercentage" element
     */
    public boolean isSetDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DIRECTDEBITPERCENTAGE$38) != 0;
        }
    }
    
    /**
     * Sets the "DirectDebitPercentage" element
     */
    public void setDirectDebitPercentage(java.lang.String directDebitPercentage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIRECTDEBITPERCENTAGE$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIRECTDEBITPERCENTAGE$38);
            }
            target.setStringValue(directDebitPercentage);
        }
    }
    
    /**
     * Sets (as xml) the "DirectDebitPercentage" element
     */
    public void xsetDirectDebitPercentage(org.apache.xmlbeans.XmlString directDebitPercentage)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DIRECTDEBITPERCENTAGE$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DIRECTDEBITPERCENTAGE$38);
            }
            target.set(directDebitPercentage);
        }
    }
    
    /**
     * Unsets the "DirectDebitPercentage" element
     */
    public void unsetDirectDebitPercentage()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DIRECTDEBITPERCENTAGE$38, 0);
        }
    }
    /**
     * An XML SemaIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType$SemaIdent.
     */
    public static class SemaIdentImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.cards.CreditCardPositionType.SemaIdent
    {
        private static final long serialVersionUID = 1L;
        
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
