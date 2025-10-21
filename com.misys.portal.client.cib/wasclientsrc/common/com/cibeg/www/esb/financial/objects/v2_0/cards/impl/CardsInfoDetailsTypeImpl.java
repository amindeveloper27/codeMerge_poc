/*
 * XML Type:  CardsInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.cards.impl;
/**
 * An XML CardsInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v2.0/cards).
 *
 * This is a complex type.
 */
public class CardsInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType
{
    
    public CardsInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "CardPartyIdent");
    private static final javax.xml.namespace.QName BRAND$2 = 
        new javax.xml.namespace.QName("", "Brand");
    private static final javax.xml.namespace.QName OWNERPARTY$4 = 
        new javax.xml.namespace.QName("", "OwnerParty");
    private static final javax.xml.namespace.QName CARDHOLDERNAME$6 = 
        new javax.xml.namespace.QName("", "CardHolderName");
    private static final javax.xml.namespace.QName EMBOSSNAME$8 = 
        new javax.xml.namespace.QName("", "EmbossName");
    private static final javax.xml.namespace.QName AFFINITYNAME$10 = 
        new javax.xml.namespace.QName("", "AffinityName");
    private static final javax.xml.namespace.QName ACCTNUM$12 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName SMSNOTIFYPHONE$14 = 
        new javax.xml.namespace.QName("", "SMSNotifyPhone");
    private static final javax.xml.namespace.QName CARDCUR$16 = 
        new javax.xml.namespace.QName("", "CardCur");
    private static final javax.xml.namespace.QName CARDSTATUS$18 = 
        new javax.xml.namespace.QName("", "CardStatus");
    private static final javax.xml.namespace.QName STOPCODE$20 = 
        new javax.xml.namespace.QName("", "StopCode");
    private static final javax.xml.namespace.QName CARDPIN$22 = 
        new javax.xml.namespace.QName("", "CardPIN");
    private static final javax.xml.namespace.QName CARDCATEGORY$24 = 
        new javax.xml.namespace.QName("", "CardCategory");
    private static final javax.xml.namespace.QName CARDBRANCH$26 = 
        new javax.xml.namespace.QName("", "CardBranch");
    private static final javax.xml.namespace.QName ISSUEDT$28 = 
        new javax.xml.namespace.QName("", "IssueDt");
    private static final javax.xml.namespace.QName EXPDT$30 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName NEXTISSUEDT$32 = 
        new javax.xml.namespace.QName("", "NextIssueDt");
    private static final javax.xml.namespace.QName AUTOREISSUE$34 = 
        new javax.xml.namespace.QName("", "AutoReissue");
    private static final javax.xml.namespace.QName AUTOREPLACEMENT$36 = 
        new javax.xml.namespace.QName("", "AutoReplacement");
    private static final javax.xml.namespace.QName REPLACEMENTDT$38 = 
        new javax.xml.namespace.QName("", "ReplacementDt");
    private static final javax.xml.namespace.QName NONREISSUERSN$40 = 
        new javax.xml.namespace.QName("", "NonReissueRsn");
    private static final javax.xml.namespace.QName ACTIVATIONIND$42 = 
        new javax.xml.namespace.QName("", "ActivationInd");
    private static final javax.xml.namespace.QName ACTIVATIONMETH$44 = 
        new javax.xml.namespace.QName("", "ActivationMeth");
    private static final javax.xml.namespace.QName ACTIVATIONDT$46 = 
        new javax.xml.namespace.QName("", "ActivationDt");
    private static final javax.xml.namespace.QName CARDTRNLIMIT$48 = 
        new javax.xml.namespace.QName("", "CardTrnLimit");
    private static final javax.xml.namespace.QName TOTALLIMIT$50 = 
        new javax.xml.namespace.QName("", "TotalLimit");
    private static final javax.xml.namespace.QName AVAILCRED$52 = 
        new javax.xml.namespace.QName("", "AvailCred");
    private static final javax.xml.namespace.QName TOTALCASHLIMIT$54 = 
        new javax.xml.namespace.QName("", "TotalCashLimit");
    private static final javax.xml.namespace.QName AVAILCASH$56 = 
        new javax.xml.namespace.QName("", "AvailCash");
    private static final javax.xml.namespace.QName CARDBAL$58 = 
        new javax.xml.namespace.QName("", "CardBal");
    private static final javax.xml.namespace.QName DUEAMT$60 = 
        new javax.xml.namespace.QName("", "DueAmt");
    private static final javax.xml.namespace.QName INSTALLMENTPERCENT$62 = 
        new javax.xml.namespace.QName("", "InstallmentPercent");
    
    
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
    public com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent xgetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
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
    public void xsetCardPartyIdent(com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent)get_store().add_element_user(CARDPARTYIDENT$0);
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
     * Gets the "Brand" element
     */
    public java.lang.String getBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRAND$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Brand" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.CardBrandOpenEnumType xgetBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CardBrandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CardBrandOpenEnumType)get_store().find_element_user(BRAND$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Brand" element
     */
    public boolean isSetBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRAND$2) != 0;
        }
    }
    
    /**
     * Sets the "Brand" element
     */
    public void setBrand(java.lang.String brand)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRAND$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRAND$2);
            }
            target.setStringValue(brand);
        }
    }
    
    /**
     * Sets (as xml) the "Brand" element
     */
    public void xsetBrand(com.cibeg.www.esb.common.v2_0.enums.CardBrandOpenEnumType brand)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CardBrandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CardBrandOpenEnumType)get_store().find_element_user(BRAND$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.CardBrandOpenEnumType)get_store().add_element_user(BRAND$2);
            }
            target.set(brand);
        }
    }
    
    /**
     * Unsets the "Brand" element
     */
    public void unsetBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRAND$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$4, 0);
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
    public com.cibeg.www.esb.common.v2_0.enums.CardOwnerPartyOpenEnumType xgetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$4, 0);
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
            return get_store().count_elements(OWNERPARTY$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OWNERPARTY$4);
            }
            target.setStringValue(ownerParty);
        }
    }
    
    /**
     * Sets (as xml) the "OwnerParty" element
     */
    public void xsetOwnerParty(com.cibeg.www.esb.common.v2_0.enums.CardOwnerPartyOpenEnumType ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.CardOwnerPartyOpenEnumType)get_store().add_element_user(OWNERPARTY$4);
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
            get_store().remove_element(OWNERPARTY$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$6, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.C80Type xgetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(CARDHOLDERNAME$6, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDHOLDERNAME$6);
            }
            target.setStringValue(cardHolderName);
        }
    }
    
    /**
     * Sets (as xml) the "CardHolderName" element
     */
    public void xsetCardHolderName(com.cibeg.www.esb.common.v2_0.simpletypes.C80Type cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(CARDHOLDERNAME$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().add_element_user(CARDHOLDERNAME$6);
            }
            target.set(cardHolderName);
        }
    }
    
    /**
     * Gets the "EmbossName" element
     */
    public java.lang.String getEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmbossName" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C80Type xgetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(EMBOSSNAME$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmbossName" element
     */
    public boolean isSetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMBOSSNAME$8) != 0;
        }
    }
    
    /**
     * Sets the "EmbossName" element
     */
    public void setEmbossName(java.lang.String embossName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSNAME$8);
            }
            target.setStringValue(embossName);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossName" element
     */
    public void xsetEmbossName(com.cibeg.www.esb.common.v2_0.simpletypes.C80Type embossName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(EMBOSSNAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().add_element_user(EMBOSSNAME$8);
            }
            target.set(embossName);
        }
    }
    
    /**
     * Unsets the "EmbossName" element
     */
    public void unsetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMBOSSNAME$8, 0);
        }
    }
    
    /**
     * Gets the "AffinityName" element
     */
    public java.lang.String getAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AFFINITYNAME$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AffinityName" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C80Type xgetAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(AFFINITYNAME$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "AffinityName" element
     */
    public boolean isSetAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AFFINITYNAME$10) != 0;
        }
    }
    
    /**
     * Sets the "AffinityName" element
     */
    public void setAffinityName(java.lang.String affinityName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AFFINITYNAME$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AFFINITYNAME$10);
            }
            target.setStringValue(affinityName);
        }
    }
    
    /**
     * Sets (as xml) the "AffinityName" element
     */
    public void xsetAffinityName(com.cibeg.www.esb.common.v2_0.simpletypes.C80Type affinityName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(AFFINITYNAME$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().add_element_user(AFFINITYNAME$10);
            }
            target.set(affinityName);
        }
    }
    
    /**
     * Unsets the "AffinityName" element
     */
    public void unsetAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AFFINITYNAME$10, 0);
        }
    }
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C12Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctNum" element
     */
    public boolean isSetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTNUM$12) != 0;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$12);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v2_0.simpletypes.C12Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C12Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().find_element_user(ACCTNUM$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C12Type)get_store().add_element_user(ACCTNUM$12);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Unsets the "AcctNum" element
     */
    public void unsetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTNUM$12, 0);
        }
    }
    
    /**
     * Gets the "SMSNotifyPhone" element
     */
    public java.lang.String getSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSNOTIFYPHONE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SMSNotifyPhone" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type xgetSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().find_element_user(SMSNOTIFYPHONE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "SMSNotifyPhone" element
     */
    public boolean isSetSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SMSNOTIFYPHONE$14) != 0;
        }
    }
    
    /**
     * Sets the "SMSNotifyPhone" element
     */
    public void setSMSNotifyPhone(java.lang.String smsNotifyPhone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSNOTIFYPHONE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SMSNOTIFYPHONE$14);
            }
            target.setStringValue(smsNotifyPhone);
        }
    }
    
    /**
     * Sets (as xml) the "SMSNotifyPhone" element
     */
    public void xsetSMSNotifyPhone(com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type smsNotifyPhone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().find_element_user(SMSNOTIFYPHONE$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().add_element_user(SMSNOTIFYPHONE$14);
            }
            target.set(smsNotifyPhone);
        }
    }
    
    /**
     * Unsets the "SMSNotifyPhone" element
     */
    public void unsetSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SMSNOTIFYPHONE$14, 0);
        }
    }
    
    /**
     * Gets the "CardCur" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType getCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().find_element_user(CARDCUR$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardCur" element
     */
    public boolean isSetCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDCUR$16) != 0;
        }
    }
    
    /**
     * Sets the "CardCur" element
     */
    public void setCardCur(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType cardCur)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().find_element_user(CARDCUR$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().add_element_user(CARDCUR$16);
            }
            target.set(cardCur);
        }
    }
    
    /**
     * Appends and returns a new empty "CardCur" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType addNewCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType)get_store().add_element_user(CARDCUR$16);
            return target;
        }
    }
    
    /**
     * Unsets the "CardCur" element
     */
    public void unsetCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDCUR$16, 0);
        }
    }
    
    /**
     * Gets the "CardStatus" element
     */
    public java.lang.String getCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUS$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardStatus" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type xgetCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type)get_store().find_element_user(CARDSTATUS$18, 0);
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
            return get_store().count_elements(CARDSTATUS$18) != 0;
        }
    }
    
    /**
     * Sets the "CardStatus" element
     */
    public void setCardStatus(java.lang.String cardStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUS$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUS$18);
            }
            target.setStringValue(cardStatus);
        }
    }
    
    /**
     * Sets (as xml) the "CardStatus" element
     */
    public void xsetCardStatus(com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type cardStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type)get_store().find_element_user(CARDSTATUS$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type)get_store().add_element_user(CARDSTATUS$18);
            }
            target.set(cardStatus);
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
            get_store().remove_element(CARDSTATUS$18, 0);
        }
    }
    
    /**
     * Gets the "StopCode" element
     */
    public java.lang.String getStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StopCode" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type xgetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type)get_store().find_element_user(STOPCODE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "StopCode" element
     */
    public boolean isSetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STOPCODE$20) != 0;
        }
    }
    
    /**
     * Sets the "StopCode" element
     */
    public void setStopCode(java.lang.String stopCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPCODE$20);
            }
            target.setStringValue(stopCode);
        }
    }
    
    /**
     * Sets (as xml) the "StopCode" element
     */
    public void xsetStopCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type stopCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type)get_store().find_element_user(STOPCODE$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC3Type)get_store().add_element_user(STOPCODE$20);
            }
            target.set(stopCode);
        }
    }
    
    /**
     * Unsets the "StopCode" element
     */
    public void unsetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STOPCODE$20, 0);
        }
    }
    
    /**
     * Gets the "CardPIN" element
     */
    public java.lang.String getCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPIN$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardPIN" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type xgetCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type)get_store().find_element_user(CARDPIN$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardPIN" element
     */
    public boolean isSetCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDPIN$22) != 0;
        }
    }
    
    /**
     * Sets the "CardPIN" element
     */
    public void setCardPIN(java.lang.String cardPIN)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPIN$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPIN$22);
            }
            target.setStringValue(cardPIN);
        }
    }
    
    /**
     * Sets (as xml) the "CardPIN" element
     */
    public void xsetCardPIN(com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type cardPIN)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type)get_store().find_element_user(CARDPIN$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC100Type)get_store().add_element_user(CARDPIN$22);
            }
            target.set(cardPIN);
        }
    }
    
    /**
     * Unsets the "CardPIN" element
     */
    public void unsetCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDPIN$22, 0);
        }
    }
    
    /**
     * Gets the "CardCategory" element
     */
    public java.lang.String getCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDCATEGORY$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardCategory" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.CardCategoryOpenEnumType xgetCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CardCategoryOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CardCategoryOpenEnumType)get_store().find_element_user(CARDCATEGORY$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardCategory" element
     */
    public boolean isSetCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDCATEGORY$24) != 0;
        }
    }
    
    /**
     * Sets the "CardCategory" element
     */
    public void setCardCategory(java.lang.String cardCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDCATEGORY$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDCATEGORY$24);
            }
            target.setStringValue(cardCategory);
        }
    }
    
    /**
     * Sets (as xml) the "CardCategory" element
     */
    public void xsetCardCategory(com.cibeg.www.esb.common.v2_0.enums.CardCategoryOpenEnumType cardCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.CardCategoryOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.CardCategoryOpenEnumType)get_store().find_element_user(CARDCATEGORY$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.CardCategoryOpenEnumType)get_store().add_element_user(CARDCATEGORY$24);
            }
            target.set(cardCategory);
        }
    }
    
    /**
     * Unsets the "CardCategory" element
     */
    public void unsetCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDCATEGORY$24, 0);
        }
    }
    
    /**
     * Gets the "CardBranch" element
     */
    public java.lang.String getCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDBRANCH$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardBranch" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDBRANCH$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardBranch" element
     */
    public boolean isSetCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDBRANCH$26) != 0;
        }
    }
    
    /**
     * Sets the "CardBranch" element
     */
    public void setCardBranch(java.lang.String cardBranch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDBRANCH$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDBRANCH$26);
            }
            target.setStringValue(cardBranch);
        }
    }
    
    /**
     * Sets (as xml) the "CardBranch" element
     */
    public void xsetCardBranch(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type cardBranch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(CARDBRANCH$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(CARDBRANCH$26);
            }
            target.set(cardBranch);
        }
    }
    
    /**
     * Unsets the "CardBranch" element
     */
    public void unsetCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDBRANCH$26, 0);
        }
    }
    
    /**
     * Gets the "IssueDt" element
     */
    public java.util.Calendar getIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssueDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssueDt" element
     */
    public boolean isSetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUEDT$28) != 0;
        }
    }
    
    /**
     * Sets the "IssueDt" element
     */
    public void setIssueDt(java.util.Calendar issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEDT$28);
            }
            target.setCalendarValue(issueDt);
        }
    }
    
    /**
     * Sets (as xml) the "IssueDt" element
     */
    public void xsetIssueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(ISSUEDT$28);
            }
            target.set(issueDt);
        }
    }
    
    /**
     * Unsets the "IssueDt" element
     */
    public void unsetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUEDT$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$30, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$30, 0);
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
            return get_store().count_elements(EXPDT$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$30);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$30);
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
            get_store().remove_element(EXPDT$30, 0);
        }
    }
    
    /**
     * Gets the "NextIssueDt" element
     */
    public java.util.Calendar getNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTISSUEDT$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NextIssueDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(NEXTISSUEDT$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "NextIssueDt" element
     */
    public boolean isSetNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTISSUEDT$32) != 0;
        }
    }
    
    /**
     * Sets the "NextIssueDt" element
     */
    public void setNextIssueDt(java.util.Calendar nextIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTISSUEDT$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTISSUEDT$32);
            }
            target.setCalendarValue(nextIssueDt);
        }
    }
    
    /**
     * Sets (as xml) the "NextIssueDt" element
     */
    public void xsetNextIssueDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType nextIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(NEXTISSUEDT$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(NEXTISSUEDT$32);
            }
            target.set(nextIssueDt);
        }
    }
    
    /**
     * Unsets the "NextIssueDt" element
     */
    public void unsetNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTISSUEDT$32, 0);
        }
    }
    
    /**
     * Gets the "AutoReissue" element
     */
    public boolean getAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREISSUE$34, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AutoReissue" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREISSUE$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "AutoReissue" element
     */
    public boolean isSetAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTOREISSUE$34) != 0;
        }
    }
    
    /**
     * Sets the "AutoReissue" element
     */
    public void setAutoReissue(boolean autoReissue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREISSUE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOREISSUE$34);
            }
            target.setBooleanValue(autoReissue);
        }
    }
    
    /**
     * Sets (as xml) the "AutoReissue" element
     */
    public void xsetAutoReissue(org.apache.xmlbeans.XmlBoolean autoReissue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREISSUE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(AUTOREISSUE$34);
            }
            target.set(autoReissue);
        }
    }
    
    /**
     * Unsets the "AutoReissue" element
     */
    public void unsetAutoReissue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTOREISSUE$34, 0);
        }
    }
    
    /**
     * Gets the "AutoReplacement" element
     */
    public boolean getAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREPLACEMENT$36, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "AutoReplacement" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREPLACEMENT$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "AutoReplacement" element
     */
    public boolean isSetAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTOREPLACEMENT$36) != 0;
        }
    }
    
    /**
     * Sets the "AutoReplacement" element
     */
    public void setAutoReplacement(boolean autoReplacement)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREPLACEMENT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOREPLACEMENT$36);
            }
            target.setBooleanValue(autoReplacement);
        }
    }
    
    /**
     * Sets (as xml) the "AutoReplacement" element
     */
    public void xsetAutoReplacement(org.apache.xmlbeans.XmlBoolean autoReplacement)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREPLACEMENT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(AUTOREPLACEMENT$36);
            }
            target.set(autoReplacement);
        }
    }
    
    /**
     * Unsets the "AutoReplacement" element
     */
    public void unsetAutoReplacement()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTOREPLACEMENT$36, 0);
        }
    }
    
    /**
     * Gets the "ReplacementDt" element
     */
    public java.util.Calendar getReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEMENTDT$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReplacementDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(REPLACEMENTDT$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReplacementDt" element
     */
    public boolean isSetReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REPLACEMENTDT$38) != 0;
        }
    }
    
    /**
     * Sets the "ReplacementDt" element
     */
    public void setReplacementDt(java.util.Calendar replacementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEMENTDT$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPLACEMENTDT$38);
            }
            target.setCalendarValue(replacementDt);
        }
    }
    
    /**
     * Sets (as xml) the "ReplacementDt" element
     */
    public void xsetReplacementDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType replacementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(REPLACEMENTDT$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(REPLACEMENTDT$38);
            }
            target.set(replacementDt);
        }
    }
    
    /**
     * Unsets the "ReplacementDt" element
     */
    public void unsetReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REPLACEMENTDT$38, 0);
        }
    }
    
    /**
     * Gets the "NonReissueRsn" element
     */
    public java.lang.String getNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONREISSUERSN$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NonReissueRsn" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.NonReissueRsnOpenEnumType xgetNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.NonReissueRsnOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.NonReissueRsnOpenEnumType)get_store().find_element_user(NONREISSUERSN$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "NonReissueRsn" element
     */
    public boolean isSetNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NONREISSUERSN$40) != 0;
        }
    }
    
    /**
     * Sets the "NonReissueRsn" element
     */
    public void setNonReissueRsn(java.lang.String nonReissueRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONREISSUERSN$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NONREISSUERSN$40);
            }
            target.setStringValue(nonReissueRsn);
        }
    }
    
    /**
     * Sets (as xml) the "NonReissueRsn" element
     */
    public void xsetNonReissueRsn(com.cibeg.www.esb.common.v2_0.enums.NonReissueRsnOpenEnumType nonReissueRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.NonReissueRsnOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.NonReissueRsnOpenEnumType)get_store().find_element_user(NONREISSUERSN$40, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.NonReissueRsnOpenEnumType)get_store().add_element_user(NONREISSUERSN$40);
            }
            target.set(nonReissueRsn);
        }
    }
    
    /**
     * Unsets the "NonReissueRsn" element
     */
    public void unsetNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NONREISSUERSN$40, 0);
        }
    }
    
    /**
     * Gets the "ActivationInd" element
     */
    public boolean getActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$42, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetActivationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$42, 0);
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
            return get_store().count_elements(ACTIVATIONIND$42) != 0;
        }
    }
    
    /**
     * Sets the "ActivationInd" element
     */
    public void setActivationInd(boolean activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONIND$42);
            }
            target.setBooleanValue(activationInd);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationInd" element
     */
    public void xsetActivationInd(org.apache.xmlbeans.XmlBoolean activationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ACTIVATIONIND$42);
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
            get_store().remove_element(ACTIVATIONIND$42, 0);
        }
    }
    
    /**
     * Gets the "ActivationMeth" element
     */
    public java.lang.String getActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONMETH$44, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActivationMeth" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type xgetActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().find_element_user(ACTIVATIONMETH$44, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActivationMeth" element
     */
    public boolean isSetActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVATIONMETH$44) != 0;
        }
    }
    
    /**
     * Sets the "ActivationMeth" element
     */
    public void setActivationMeth(java.lang.String activationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONMETH$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONMETH$44);
            }
            target.setStringValue(activationMeth);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationMeth" element
     */
    public void xsetActivationMeth(com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type activationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().find_element_user(ACTIVATIONMETH$44, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC25Type)get_store().add_element_user(ACTIVATIONMETH$44);
            }
            target.set(activationMeth);
        }
    }
    
    /**
     * Unsets the "ActivationMeth" element
     */
    public void unsetActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVATIONMETH$44, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$46, 0);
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetActivationDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$46, 0);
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
            return get_store().count_elements(ACTIVATIONDT$46) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONDT$46);
            }
            target.setCalendarValue(activationDt);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationDt" element
     */
    public void xsetActivationDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType activationDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$46, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(ACTIVATIONDT$46);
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
            get_store().remove_element(ACTIVATIONDT$46, 0);
        }
    }
    
    /**
     * Gets array of all "CardTrnLimit" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit[] getCardTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDTRNLIMIT$48, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit[] result = new com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit getCardTrnLimitArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit)get_store().find_element_user(CARDTRNLIMIT$48, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CardTrnLimit" element
     */
    public int sizeOfCardTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDTRNLIMIT$48);
        }
    }
    
    /**
     * Sets array of all "CardTrnLimit" element
     */
    public void setCardTrnLimitArray(com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit[] cardTrnLimitArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cardTrnLimitArray, CARDTRNLIMIT$48);
        }
    }
    
    /**
     * Sets ith "CardTrnLimit" element
     */
    public void setCardTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit cardTrnLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit)get_store().find_element_user(CARDTRNLIMIT$48, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(cardTrnLimit);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit insertNewCardTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit)get_store().insert_element_user(CARDTRNLIMIT$48, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit addNewCardTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.TransactionLimit)get_store().add_element_user(CARDTRNLIMIT$48);
            return target;
        }
    }
    
    /**
     * Removes the ith "CardTrnLimit" element
     */
    public void removeCardTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDTRNLIMIT$48, i);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALLIMIT$50, 0);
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
            return get_store().count_elements(TOTALLIMIT$50) != 0;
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALLIMIT$50, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALLIMIT$50);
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
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALLIMIT$50);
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
            get_store().remove_element(TOTALLIMIT$50, 0);
        }
    }
    
    /**
     * Gets the "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCRED$52, 0);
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
            return get_store().count_elements(AVAILCRED$52) != 0;
        }
    }
    
    /**
     * Sets the "AvailCred" element
     */
    public void setAvailCred(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType availCred)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCRED$52, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCRED$52);
            }
            target.set(availCred);
        }
    }
    
    /**
     * Appends and returns a new empty "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCRED$52);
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
            get_store().remove_element(AVAILCRED$52, 0);
        }
    }
    
    /**
     * Gets the "TotalCashLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALCASHLIMIT$54, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalCashLimit" element
     */
    public boolean isSetTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALCASHLIMIT$54) != 0;
        }
    }
    
    /**
     * Sets the "TotalCashLimit" element
     */
    public void setTotalCashLimit(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType totalCashLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(TOTALCASHLIMIT$54, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALCASHLIMIT$54);
            }
            target.set(totalCashLimit);
        }
    }
    
    /**
     * Appends and returns a new empty "TotalCashLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(TOTALCASHLIMIT$54);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalCashLimit" element
     */
    public void unsetTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALCASHLIMIT$54, 0);
        }
    }
    
    /**
     * Gets the "AvailCash" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCASH$56, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AvailCash" element
     */
    public boolean isSetAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AVAILCASH$56) != 0;
        }
    }
    
    /**
     * Sets the "AvailCash" element
     */
    public void setAvailCash(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType availCash)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCASH$56, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCASH$56);
            }
            target.set(availCash);
        }
    }
    
    /**
     * Appends and returns a new empty "AvailCash" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCASH$56);
            return target;
        }
    }
    
    /**
     * Unsets the "AvailCash" element
     */
    public void unsetAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AVAILCASH$56, 0);
        }
    }
    
    /**
     * Gets array of all "CardBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType[] getCardBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDBAL$58, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType getCardBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().find_element_user(CARDBAL$58, i);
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
            return get_store().count_elements(CARDBAL$58);
        }
    }
    
    /**
     * Sets array of all "CardBal" element
     */
    public void setCardBalArray(com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType[] cardBalArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(cardBalArray, CARDBAL$58);
        }
    }
    
    /**
     * Sets ith "CardBal" element
     */
    public void setCardBalArray(int i, com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType cardBal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().find_element_user(CARDBAL$58, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(cardBal);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType insertNewCardBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().insert_element_user(CARDBAL$58, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType addNewCardBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType)get_store().add_element_user(CARDBAL$58);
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
            get_store().remove_element(CARDBAL$58, i);
        }
    }
    
    /**
     * Gets the "DueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(DUEAMT$60, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "DueAmt" element
     */
    public boolean isSetDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEAMT$60) != 0;
        }
    }
    
    /**
     * Sets the "DueAmt" element
     */
    public void setDueAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType dueAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(DUEAMT$60, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(DUEAMT$60);
            }
            target.set(dueAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "DueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(DUEAMT$60);
            return target;
        }
    }
    
    /**
     * Unsets the "DueAmt" element
     */
    public void unsetDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEAMT$60, 0);
        }
    }
    
    /**
     * Gets the "InstallmentPercent" element
     */
    public java.math.BigDecimal getInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALLMENTPERCENT$62, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstallmentPercent" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INSTALLMENTPERCENT$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstallmentPercent" element
     */
    public boolean isSetInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALLMENTPERCENT$62) != 0;
        }
    }
    
    /**
     * Sets the "InstallmentPercent" element
     */
    public void setInstallmentPercent(java.math.BigDecimal installmentPercent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALLMENTPERCENT$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALLMENTPERCENT$62);
            }
            target.setBigDecimalValue(installmentPercent);
        }
    }
    
    /**
     * Sets (as xml) the "InstallmentPercent" element
     */
    public void xsetInstallmentPercent(org.apache.xmlbeans.XmlDecimal installmentPercent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INSTALLMENTPERCENT$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(INSTALLMENTPERCENT$62);
            }
            target.set(installmentPercent);
        }
    }
    
    /**
     * Unsets the "InstallmentPercent" element
     */
    public void unsetInstallmentPercent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALLMENTPERCENT$62, 0);
        }
    }
    /**
     * An XML CardPartyIdent(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType$CardPartyIdent.
     */
    public static class CardPartyIdentImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.financial.objects.v2_0.cards.CardsInfoDetailsType.CardPartyIdent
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
