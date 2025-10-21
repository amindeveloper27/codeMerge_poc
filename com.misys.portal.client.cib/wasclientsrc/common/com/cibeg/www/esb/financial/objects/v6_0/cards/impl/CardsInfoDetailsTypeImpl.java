/*
 * XML Type:  CardsInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML CardsInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class CardsInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CardsInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "CardPartyIdent");
    private static final javax.xml.namespace.QName CARDIDENT$2 = 
        new javax.xml.namespace.QName("", "CardIdent");
    private static final javax.xml.namespace.QName BRAND$4 = 
        new javax.xml.namespace.QName("", "Brand");
    private static final javax.xml.namespace.QName OWNERPARTY$6 = 
        new javax.xml.namespace.QName("", "OwnerParty");
    private static final javax.xml.namespace.QName CARDHOLDERNAME$8 = 
        new javax.xml.namespace.QName("", "CardHolderName");
    private static final javax.xml.namespace.QName EMBOSSNAME$10 = 
        new javax.xml.namespace.QName("", "EmbossName");
    private static final javax.xml.namespace.QName AFFINITYNAME$12 = 
        new javax.xml.namespace.QName("", "AffinityName");
    private static final javax.xml.namespace.QName ACCTNUM$14 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName SMSNOTIFYPHONE$16 = 
        new javax.xml.namespace.QName("", "SMSNotifyPhone");
    private static final javax.xml.namespace.QName CARDCUR$18 = 
        new javax.xml.namespace.QName("", "CardCur");
    private static final javax.xml.namespace.QName RELATEDACCOUNTS$20 = 
        new javax.xml.namespace.QName("", "RelatedAccounts");
    private static final javax.xml.namespace.QName CARDSTATUS$22 = 
        new javax.xml.namespace.QName("", "CardStatus");
    private static final javax.xml.namespace.QName CARDSTATUSDESC$24 = 
        new javax.xml.namespace.QName("", "CardStatusDesc");
    private static final javax.xml.namespace.QName STOPCODE$26 = 
        new javax.xml.namespace.QName("", "StopCode");
    private static final javax.xml.namespace.QName CARDPIN$28 = 
        new javax.xml.namespace.QName("", "CardPIN");
    private static final javax.xml.namespace.QName CARDCATEGORY$30 = 
        new javax.xml.namespace.QName("", "CardCategory");
    private static final javax.xml.namespace.QName CARDBRANCH$32 = 
        new javax.xml.namespace.QName("", "CardBranch");
    private static final javax.xml.namespace.QName ISSUEDT$34 = 
        new javax.xml.namespace.QName("", "IssueDt");
    private static final javax.xml.namespace.QName EXPDT$36 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName NEXTISSUEDT$38 = 
        new javax.xml.namespace.QName("", "NextIssueDt");
    private static final javax.xml.namespace.QName AUTOREISSUE$40 = 
        new javax.xml.namespace.QName("", "AutoReissue");
    private static final javax.xml.namespace.QName AUTOREPLACEMENT$42 = 
        new javax.xml.namespace.QName("", "AutoReplacement");
    private static final javax.xml.namespace.QName REPLACEMENTDT$44 = 
        new javax.xml.namespace.QName("", "ReplacementDt");
    private static final javax.xml.namespace.QName NONREISSUERSN$46 = 
        new javax.xml.namespace.QName("", "NonReissueRsn");
    private static final javax.xml.namespace.QName ACTIVATIONIND$48 = 
        new javax.xml.namespace.QName("", "ActivationInd");
    private static final javax.xml.namespace.QName ACTIVATIONMETH$50 = 
        new javax.xml.namespace.QName("", "ActivationMeth");
    private static final javax.xml.namespace.QName ACTIVATIONDT$52 = 
        new javax.xml.namespace.QName("", "ActivationDt");
    private static final javax.xml.namespace.QName CARDTRNLIMIT$54 = 
        new javax.xml.namespace.QName("", "CardTrnLimit");
    private static final javax.xml.namespace.QName TOTALLIMIT$56 = 
        new javax.xml.namespace.QName("", "TotalLimit");
    private static final javax.xml.namespace.QName AVAILCRED$58 = 
        new javax.xml.namespace.QName("", "AvailCred");
    private static final javax.xml.namespace.QName TOTALCASHLIMIT$60 = 
        new javax.xml.namespace.QName("", "TotalCashLimit");
    private static final javax.xml.namespace.QName AVAILCASH$62 = 
        new javax.xml.namespace.QName("", "AvailCash");
    private static final javax.xml.namespace.QName CARDBAL$64 = 
        new javax.xml.namespace.QName("", "CardBal");
    private static final javax.xml.namespace.QName NEXTPAYMENTDUEDT$66 = 
        new javax.xml.namespace.QName("", "nextPaymentDueDt");
    private static final javax.xml.namespace.QName LASTSTATEMENTBALANCE$68 = 
        new javax.xml.namespace.QName("", "LastStatementBalance");
    private static final javax.xml.namespace.QName CARDTYPE$70 = 
        new javax.xml.namespace.QName("", "CardType");
    private static final javax.xml.namespace.QName LASTTRNDT$72 = 
        new javax.xml.namespace.QName("", "LastTrnDt");
    private static final javax.xml.namespace.QName DUEAMT$74 = 
        new javax.xml.namespace.QName("", "DueAmt");
    private static final javax.xml.namespace.QName INSTALLMENTPERCENT$76 = 
        new javax.xml.namespace.QName("", "InstallmentPercent");
    private static final javax.xml.namespace.QName CARDPRODTYPE$78 = 
        new javax.xml.namespace.QName("", "CardProdType");
    private static final javax.xml.namespace.QName CHARGEDT$80 = 
        new javax.xml.namespace.QName("", "ChargeDt");
    private static final javax.xml.namespace.QName BIRTHDT$82 = 
        new javax.xml.namespace.QName("", "BirthDt");
    private static final javax.xml.namespace.QName LEGALIDENT$84 = 
        new javax.xml.namespace.QName("", "LegalIdent");
    private static final javax.xml.namespace.QName MAILINGADDR$86 = 
        new javax.xml.namespace.QName("", "MailingAddr");
    private static final javax.xml.namespace.QName RESIDENCEADDR$88 = 
        new javax.xml.namespace.QName("", "ResidenceAddr");
    private static final javax.xml.namespace.QName CONTACTINFO$90 = 
        new javax.xml.namespace.QName("", "ContactInfo");
    private static final javax.xml.namespace.QName CARDNUMMASK$92 = 
        new javax.xml.namespace.QName("", "CardNumMask");
    private static final javax.xml.namespace.QName NEWCARDUSE$94 = 
        new javax.xml.namespace.QName("", "NewCardUse");
    private static final javax.xml.namespace.QName REMAININGDUEAMT$96 = 
        new javax.xml.namespace.QName("", "RemainingDueAmt");
    private static final javax.xml.namespace.QName LASTPAYMENTINFO$98 = 
        new javax.xml.namespace.QName("", "LastPaymentInfo");
    private static final javax.xml.namespace.QName APPLICATIONORIGIN$100 = 
        new javax.xml.namespace.QName("", "ApplicationOrigin");
    private static final javax.xml.namespace.QName ARREARSAMT$102 = 
        new javax.xml.namespace.QName("", "ArrearsAmt");
    private static final javax.xml.namespace.QName AGREEMENTSTATUS$104 = 
        new javax.xml.namespace.QName("", "AgreementStatus");
    private static final javax.xml.namespace.QName CLOSINGDT$106 = 
        new javax.xml.namespace.QName("", "ClosingDt");
    private static final javax.xml.namespace.QName GROUPACCT$108 = 
        new javax.xml.namespace.QName("", "GroupAcct");
    
    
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
    public org.apache.xmlbeans.XmlString xgetCardPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDPARTYIDENT$0, 0);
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
    public void xsetCardPartyIdent(org.apache.xmlbeans.XmlString cardPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDPARTYIDENT$0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC30Type xgetCardIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC30Type)get_store().find_element_user(CARDIDENT$2, 0);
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
            return get_store().count_elements(CARDIDENT$2) != 0;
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
    public void xsetCardIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC30Type cardIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC30Type)get_store().find_element_user(CARDIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC30Type)get_store().add_element_user(CARDIDENT$2);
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
            get_store().remove_element(CARDIDENT$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRAND$4, 0);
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
    public com.cibeg.www.esb.common.v6_0.enums.CardBrandOpenEnumType xgetBrand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardBrandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardBrandOpenEnumType)get_store().find_element_user(BRAND$4, 0);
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
            return get_store().count_elements(BRAND$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRAND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRAND$4);
            }
            target.setStringValue(brand);
        }
    }
    
    /**
     * Sets (as xml) the "Brand" element
     */
    public void xsetBrand(com.cibeg.www.esb.common.v6_0.enums.CardBrandOpenEnumType brand)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardBrandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardBrandOpenEnumType)get_store().find_element_user(BRAND$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.CardBrandOpenEnumType)get_store().add_element_user(BRAND$4);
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
            get_store().remove_element(BRAND$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$6, 0);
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
    public com.cibeg.www.esb.common.v6_0.enums.CardOwnerPartyOpenEnumType xgetOwnerParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$6, 0);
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
            return get_store().count_elements(OWNERPARTY$6) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OWNERPARTY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OWNERPARTY$6);
            }
            target.setStringValue(ownerParty);
        }
    }
    
    /**
     * Sets (as xml) the "OwnerParty" element
     */
    public void xsetOwnerParty(com.cibeg.www.esb.common.v6_0.enums.CardOwnerPartyOpenEnumType ownerParty)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardOwnerPartyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardOwnerPartyOpenEnumType)get_store().find_element_user(OWNERPARTY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.CardOwnerPartyOpenEnumType)get_store().add_element_user(OWNERPARTY$6);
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
            get_store().remove_element(OWNERPARTY$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$8, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetCardHolderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(CARDHOLDERNAME$8, 0);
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
            return get_store().count_elements(CARDHOLDERNAME$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDHOLDERNAME$8);
            }
            target.setStringValue(cardHolderName);
        }
    }
    
    /**
     * Sets (as xml) the "CardHolderName" element
     */
    public void xsetCardHolderName(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type cardHolderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(CARDHOLDERNAME$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(CARDHOLDERNAME$8);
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
            get_store().remove_element(CARDHOLDERNAME$8, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$10, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetEmbossName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(EMBOSSNAME$10, 0);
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
            return get_store().count_elements(EMBOSSNAME$10) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMBOSSNAME$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMBOSSNAME$10);
            }
            target.setStringValue(embossName);
        }
    }
    
    /**
     * Sets (as xml) the "EmbossName" element
     */
    public void xsetEmbossName(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type embossName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(EMBOSSNAME$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(EMBOSSNAME$10);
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
            get_store().remove_element(EMBOSSNAME$10, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AFFINITYNAME$12, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetAffinityName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(AFFINITYNAME$12, 0);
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
            return get_store().count_elements(AFFINITYNAME$12) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AFFINITYNAME$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AFFINITYNAME$12);
            }
            target.setStringValue(affinityName);
        }
    }
    
    /**
     * Sets (as xml) the "AffinityName" element
     */
    public void xsetAffinityName(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type affinityName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(AFFINITYNAME$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(AFFINITYNAME$12);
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
            get_store().remove_element(AFFINITYNAME$12, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$14, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$14, 0);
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
            return get_store().count_elements(ACCTNUM$14) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$14);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$14);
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
            get_store().remove_element(ACCTNUM$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSNOTIFYPHONE$16, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type xgetSMSNotifyPhone()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(SMSNOTIFYPHONE$16, 0);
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
            return get_store().count_elements(SMSNOTIFYPHONE$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SMSNOTIFYPHONE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SMSNOTIFYPHONE$16);
            }
            target.setStringValue(smsNotifyPhone);
        }
    }
    
    /**
     * Sets (as xml) the "SMSNotifyPhone" element
     */
    public void xsetSMSNotifyPhone(com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type smsNotifyPhone)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(SMSNOTIFYPHONE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().add_element_user(SMSNOTIFYPHONE$16);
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
            get_store().remove_element(SMSNOTIFYPHONE$16, 0);
        }
    }
    
    /**
     * Gets the "CardCur" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType getCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().find_element_user(CARDCUR$18, 0);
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
            return get_store().count_elements(CARDCUR$18) != 0;
        }
    }
    
    /**
     * Sets the "CardCur" element
     */
    public void setCardCur(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType cardCur)
    {
        generatedSetterHelperImpl(cardCur, CARDCUR$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardCur" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType addNewCardCur()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().add_element_user(CARDCUR$18);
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
            get_store().remove_element(CARDCUR$18, 0);
        }
    }
    
    /**
     * Gets array of all "RelatedAccounts" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails[] getRelatedAccountsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATEDACCOUNTS$20, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails[] result = new com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RelatedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails getRelatedAccountsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails)get_store().find_element_user(RELATEDACCOUNTS$20, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RelatedAccounts" element
     */
    public int sizeOfRelatedAccountsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATEDACCOUNTS$20);
        }
    }
    
    /**
     * Sets array of all "RelatedAccounts" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRelatedAccountsArray(com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails[] relatedAccountsArray)
    {
        check_orphaned();
        arraySetterHelper(relatedAccountsArray, RELATEDACCOUNTS$20);
    }
    
    /**
     * Sets ith "RelatedAccounts" element
     */
    public void setRelatedAccountsArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails relatedAccounts)
    {
        generatedSetterHelperImpl(relatedAccounts, RELATEDACCOUNTS$20, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails insertNewRelatedAccounts(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails)get_store().insert_element_user(RELATEDACCOUNTS$20, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails addNewRelatedAccounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardAccountDetails)get_store().add_element_user(RELATEDACCOUNTS$20);
            return target;
        }
    }
    
    /**
     * Removes the ith "RelatedAccounts" element
     */
    public void removeRelatedAccounts(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATEDACCOUNTS$20, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUS$22, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetCardStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(CARDSTATUS$22, 0);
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
            return get_store().count_elements(CARDSTATUS$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUS$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUS$22);
            }
            target.setStringValue(cardStatus);
        }
    }
    
    /**
     * Sets (as xml) the "CardStatus" element
     */
    public void xsetCardStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type cardStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(CARDSTATUS$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(CARDSTATUS$22);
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
            get_store().remove_element(CARDSTATUS$22, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSDESC$24, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSTATUSDESC$24, 0);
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
            return get_store().count_elements(CARDSTATUSDESC$24) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDSTATUSDESC$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDSTATUSDESC$24);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CARDSTATUSDESC$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CARDSTATUSDESC$24);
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
            get_store().remove_element(CARDSTATUSDESC$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$26, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetStopCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(STOPCODE$26, 0);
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
            return get_store().count_elements(STOPCODE$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STOPCODE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STOPCODE$26);
            }
            target.setStringValue(stopCode);
        }
    }
    
    /**
     * Sets (as xml) the "StopCode" element
     */
    public void xsetStopCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type stopCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(STOPCODE$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(STOPCODE$26);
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
            get_store().remove_element(STOPCODE$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPIN$28, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetCardPIN()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CARDPIN$28, 0);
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
            return get_store().count_elements(CARDPIN$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPIN$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPIN$28);
            }
            target.setStringValue(cardPIN);
        }
    }
    
    /**
     * Sets (as xml) the "CardPIN" element
     */
    public void xsetCardPIN(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type cardPIN)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().find_element_user(CARDPIN$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type)get_store().add_element_user(CARDPIN$28);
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
            get_store().remove_element(CARDPIN$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDCATEGORY$30, 0);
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
    public com.cibeg.www.esb.common.v6_0.enums.CardCategoryOpenEnumType xgetCardCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardCategoryOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardCategoryOpenEnumType)get_store().find_element_user(CARDCATEGORY$30, 0);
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
            return get_store().count_elements(CARDCATEGORY$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDCATEGORY$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDCATEGORY$30);
            }
            target.setStringValue(cardCategory);
        }
    }
    
    /**
     * Sets (as xml) the "CardCategory" element
     */
    public void xsetCardCategory(com.cibeg.www.esb.common.v6_0.enums.CardCategoryOpenEnumType cardCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CardCategoryOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CardCategoryOpenEnumType)get_store().find_element_user(CARDCATEGORY$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.CardCategoryOpenEnumType)get_store().add_element_user(CARDCATEGORY$30);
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
            get_store().remove_element(CARDCATEGORY$30, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDBRANCH$32, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardBranch()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDBRANCH$32, 0);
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
            return get_store().count_elements(CARDBRANCH$32) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDBRANCH$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDBRANCH$32);
            }
            target.setStringValue(cardBranch);
        }
    }
    
    /**
     * Sets (as xml) the "CardBranch" element
     */
    public void xsetCardBranch(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardBranch)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CARDBRANCH$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CARDBRANCH$32);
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
            get_store().remove_element(CARDBRANCH$32, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$34, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$34, 0);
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
            return get_store().count_elements(ISSUEDT$34) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUEDT$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUEDT$34);
            }
            target.setCalendarValue(issueDt);
        }
    }
    
    /**
     * Sets (as xml) the "IssueDt" element
     */
    public void xsetIssueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType issueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ISSUEDT$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(ISSUEDT$34);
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
            get_store().remove_element(ISSUEDT$34, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$36, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$36, 0);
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
            return get_store().count_elements(EXPDT$36) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$36);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$36);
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
            get_store().remove_element(EXPDT$36, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTISSUEDT$38, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetNextIssueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(NEXTISSUEDT$38, 0);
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
            return get_store().count_elements(NEXTISSUEDT$38) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTISSUEDT$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTISSUEDT$38);
            }
            target.setCalendarValue(nextIssueDt);
        }
    }
    
    /**
     * Sets (as xml) the "NextIssueDt" element
     */
    public void xsetNextIssueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType nextIssueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(NEXTISSUEDT$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(NEXTISSUEDT$38);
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
            get_store().remove_element(NEXTISSUEDT$38, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREISSUE$40, 0);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREISSUE$40, 0);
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
            return get_store().count_elements(AUTOREISSUE$40) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREISSUE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOREISSUE$40);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREISSUE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(AUTOREISSUE$40);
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
            get_store().remove_element(AUTOREISSUE$40, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREPLACEMENT$42, 0);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREPLACEMENT$42, 0);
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
            return get_store().count_elements(AUTOREPLACEMENT$42) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTOREPLACEMENT$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTOREPLACEMENT$42);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(AUTOREPLACEMENT$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(AUTOREPLACEMENT$42);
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
            get_store().remove_element(AUTOREPLACEMENT$42, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEMENTDT$44, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetReplacementDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(REPLACEMENTDT$44, 0);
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
            return get_store().count_elements(REPLACEMENTDT$44) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REPLACEMENTDT$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REPLACEMENTDT$44);
            }
            target.setCalendarValue(replacementDt);
        }
    }
    
    /**
     * Sets (as xml) the "ReplacementDt" element
     */
    public void xsetReplacementDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType replacementDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(REPLACEMENTDT$44, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(REPLACEMENTDT$44);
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
            get_store().remove_element(REPLACEMENTDT$44, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONREISSUERSN$46, 0);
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
    public com.cibeg.www.esb.common.v6_0.enums.NonReissueRsnOpenEnumType xgetNonReissueRsn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.NonReissueRsnOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.NonReissueRsnOpenEnumType)get_store().find_element_user(NONREISSUERSN$46, 0);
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
            return get_store().count_elements(NONREISSUERSN$46) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NONREISSUERSN$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NONREISSUERSN$46);
            }
            target.setStringValue(nonReissueRsn);
        }
    }
    
    /**
     * Sets (as xml) the "NonReissueRsn" element
     */
    public void xsetNonReissueRsn(com.cibeg.www.esb.common.v6_0.enums.NonReissueRsnOpenEnumType nonReissueRsn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.NonReissueRsnOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.NonReissueRsnOpenEnumType)get_store().find_element_user(NONREISSUERSN$46, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.NonReissueRsnOpenEnumType)get_store().add_element_user(NONREISSUERSN$46);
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
            get_store().remove_element(NONREISSUERSN$46, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$48, 0);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$48, 0);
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
            return get_store().count_elements(ACTIVATIONIND$48) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONIND$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONIND$48);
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
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ACTIVATIONIND$48, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ACTIVATIONIND$48);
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
            get_store().remove_element(ACTIVATIONIND$48, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONMETH$50, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type xgetActivationMeth()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(ACTIVATIONMETH$50, 0);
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
            return get_store().count_elements(ACTIVATIONMETH$50) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONMETH$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONMETH$50);
            }
            target.setStringValue(activationMeth);
        }
    }
    
    /**
     * Sets (as xml) the "ActivationMeth" element
     */
    public void xsetActivationMeth(com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type activationMeth)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().find_element_user(ACTIVATIONMETH$50, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type)get_store().add_element_user(ACTIVATIONMETH$50);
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
            get_store().remove_element(ACTIVATIONMETH$50, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$52, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$52, 0);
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
            return get_store().count_elements(ACTIVATIONDT$52) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVATIONDT$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVATIONDT$52);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(ACTIVATIONDT$52, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(ACTIVATIONDT$52);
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
            get_store().remove_element(ACTIVATIONDT$52, 0);
        }
    }
    
    /**
     * Gets array of all "CardTrnLimit" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] getCardTrnLimitArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDTRNLIMIT$54, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit getCardTrnLimitArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().find_element_user(CARDTRNLIMIT$54, i);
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
            return get_store().count_elements(CARDTRNLIMIT$54);
        }
    }
    
    /**
     * Sets array of all "CardTrnLimit" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCardTrnLimitArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] cardTrnLimitArray)
    {
        check_orphaned();
        arraySetterHelper(cardTrnLimitArray, CARDTRNLIMIT$54);
    }
    
    /**
     * Sets ith "CardTrnLimit" element
     */
    public void setCardTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit cardTrnLimit)
    {
        generatedSetterHelperImpl(cardTrnLimit, CARDTRNLIMIT$54, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit insertNewCardTrnLimit(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().insert_element_user(CARDTRNLIMIT$54, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit addNewCardTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit)get_store().add_element_user(CARDTRNLIMIT$54);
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
            get_store().remove_element(CARDTRNLIMIT$54, i);
        }
    }
    
    /**
     * Gets the "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(TOTALLIMIT$56, 0);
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
            return get_store().count_elements(TOTALLIMIT$56) != 0;
        }
    }
    
    /**
     * Sets the "TotalLimit" element
     */
    public void setTotalLimit(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType totalLimit)
    {
        generatedSetterHelperImpl(totalLimit, TOTALLIMIT$56, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewTotalLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(TOTALLIMIT$56);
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
            get_store().remove_element(TOTALLIMIT$56, 0);
        }
    }
    
    /**
     * Gets the "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCRED$58, 0);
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
            return get_store().count_elements(AVAILCRED$58) != 0;
        }
    }
    
    /**
     * Sets the "AvailCred" element
     */
    public void setAvailCred(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType availCred)
    {
        generatedSetterHelperImpl(availCred, AVAILCRED$58, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailCred" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewAvailCred()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCRED$58);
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
            get_store().remove_element(AVAILCRED$58, 0);
        }
    }
    
    /**
     * Gets the "TotalCashLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(TOTALCASHLIMIT$60, 0);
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
            return get_store().count_elements(TOTALCASHLIMIT$60) != 0;
        }
    }
    
    /**
     * Sets the "TotalCashLimit" element
     */
    public void setTotalCashLimit(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType totalCashLimit)
    {
        generatedSetterHelperImpl(totalCashLimit, TOTALCASHLIMIT$60, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalCashLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewTotalCashLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(TOTALCASHLIMIT$60);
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
            get_store().remove_element(TOTALCASHLIMIT$60, 0);
        }
    }
    
    /**
     * Gets the "AvailCash" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(AVAILCASH$62, 0);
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
            return get_store().count_elements(AVAILCASH$62) != 0;
        }
    }
    
    /**
     * Sets the "AvailCash" element
     */
    public void setAvailCash(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType availCash)
    {
        generatedSetterHelperImpl(availCash, AVAILCASH$62, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AvailCash" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewAvailCash()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(AVAILCASH$62);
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
            get_store().remove_element(AVAILCASH$62, 0);
        }
    }
    
    /**
     * Gets array of all "CardBal" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[] getCardBalArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CARDBAL$64, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType getCardBalArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().find_element_user(CARDBAL$64, i);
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
            return get_store().count_elements(CARDBAL$64);
        }
    }
    
    /**
     * Sets array of all "CardBal" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCardBalArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType[] cardBalArray)
    {
        check_orphaned();
        arraySetterHelper(cardBalArray, CARDBAL$64);
    }
    
    /**
     * Sets ith "CardBal" element
     */
    public void setCardBalArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType cardBal)
    {
        generatedSetterHelperImpl(cardBal, CARDBAL$64, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType insertNewCardBal(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().insert_element_user(CARDBAL$64, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CardBal" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType addNewCardBal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().add_element_user(CARDBAL$64);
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
            get_store().remove_element(CARDBAL$64, i);
        }
    }
    
    /**
     * Gets the "nextPaymentDueDt" element
     */
    public java.util.Calendar getNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTPAYMENTDUEDT$66, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "nextPaymentDueDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(NEXTPAYMENTDUEDT$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "nextPaymentDueDt" element
     */
    public boolean isSetNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEXTPAYMENTDUEDT$66) != 0;
        }
    }
    
    /**
     * Sets the "nextPaymentDueDt" element
     */
    public void setNextPaymentDueDt(java.util.Calendar nextPaymentDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEXTPAYMENTDUEDT$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEXTPAYMENTDUEDT$66);
            }
            target.setCalendarValue(nextPaymentDueDt);
        }
    }
    
    /**
     * Sets (as xml) the "nextPaymentDueDt" element
     */
    public void xsetNextPaymentDueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType nextPaymentDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(NEXTPAYMENTDUEDT$66, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(NEXTPAYMENTDUEDT$66);
            }
            target.set(nextPaymentDueDt);
        }
    }
    
    /**
     * Unsets the "nextPaymentDueDt" element
     */
    public void unsetNextPaymentDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEXTPAYMENTDUEDT$66, 0);
        }
    }
    
    /**
     * Gets the "LastStatementBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType getLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().find_element_user(LASTSTATEMENTBALANCE$68, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LastStatementBalance" element
     */
    public boolean isSetLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTSTATEMENTBALANCE$68) != 0;
        }
    }
    
    /**
     * Sets the "LastStatementBalance" element
     */
    public void setLastStatementBalance(com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType lastStatementBalance)
    {
        generatedSetterHelperImpl(lastStatementBalance, LASTSTATEMENTBALANCE$68, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LastStatementBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType addNewLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.BalanceType)get_store().add_element_user(LASTSTATEMENTBALANCE$68);
            return target;
        }
    }
    
    /**
     * Unsets the "LastStatementBalance" element
     */
    public void unsetLastStatementBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTSTATEMENTBALANCE$68, 0);
        }
    }
    
    /**
     * Gets the "CardType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType.Enum getCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$70, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType xgetCardType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$70, 0);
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
            return get_store().count_elements(CARDTYPE$70) != 0;
        }
    }
    
    /**
     * Sets the "CardType" element
     */
    public void setCardType(com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType.Enum cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDTYPE$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDTYPE$70);
            }
            target.setEnumValue(cardType);
        }
    }
    
    /**
     * Sets (as xml) the "CardType" element
     */
    public void xsetCardType(com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType cardType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType)get_store().find_element_user(CARDTYPE$70, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType)get_store().add_element_user(CARDTYPE$70);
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
            get_store().remove_element(CARDTYPE$70, 0);
        }
    }
    
    /**
     * Gets the "LastTrnDt" element
     */
    public java.util.Calendar getLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRNDT$72, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "LastTrnDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTTRNDT$72, 0);
            return target;
        }
    }
    
    /**
     * True if has "LastTrnDt" element
     */
    public boolean isSetLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTTRNDT$72) != 0;
        }
    }
    
    /**
     * Sets the "LastTrnDt" element
     */
    public void setLastTrnDt(java.util.Calendar lastTrnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTTRNDT$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTTRNDT$72);
            }
            target.setCalendarValue(lastTrnDt);
        }
    }
    
    /**
     * Sets (as xml) the "LastTrnDt" element
     */
    public void xsetLastTrnDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType lastTrnDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(LASTTRNDT$72, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(LASTTRNDT$72);
            }
            target.set(lastTrnDt);
        }
    }
    
    /**
     * Unsets the "LastTrnDt" element
     */
    public void unsetLastTrnDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTTRNDT$72, 0);
        }
    }
    
    /**
     * Gets the "DueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(DUEAMT$74, 0);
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
            return get_store().count_elements(DUEAMT$74) != 0;
        }
    }
    
    /**
     * Sets the "DueAmt" element
     */
    public void setDueAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType dueAmt)
    {
        generatedSetterHelperImpl(dueAmt, DUEAMT$74, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "DueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(DUEAMT$74);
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
            get_store().remove_element(DUEAMT$74, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALLMENTPERCENT$76, 0);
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
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INSTALLMENTPERCENT$76, 0);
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
            return get_store().count_elements(INSTALLMENTPERCENT$76) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALLMENTPERCENT$76, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALLMENTPERCENT$76);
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
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INSTALLMENTPERCENT$76, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(INSTALLMENTPERCENT$76);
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
            get_store().remove_element(INSTALLMENTPERCENT$76, 0);
        }
    }
    
    /**
     * Gets the "CardProdType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType.Enum getCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPRODTYPE$78, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardProdType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType xgetCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType)get_store().find_element_user(CARDPRODTYPE$78, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardProdType" element
     */
    public boolean isSetCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDPRODTYPE$78) != 0;
        }
    }
    
    /**
     * Sets the "CardProdType" element
     */
    public void setCardProdType(com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType.Enum cardProdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDPRODTYPE$78, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDPRODTYPE$78);
            }
            target.setEnumValue(cardProdType);
        }
    }
    
    /**
     * Sets (as xml) the "CardProdType" element
     */
    public void xsetCardProdType(com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType cardProdType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType)get_store().find_element_user(CARDPRODTYPE$78, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType)get_store().add_element_user(CARDPRODTYPE$78);
            }
            target.set(cardProdType);
        }
    }
    
    /**
     * Unsets the "CardProdType" element
     */
    public void unsetCardProdType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDPRODTYPE$78, 0);
        }
    }
    
    /**
     * Gets the "ChargeDt" element
     */
    public java.util.Calendar getChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDT$80, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CHARGEDT$80, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeDt" element
     */
    public boolean isSetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGEDT$80) != 0;
        }
    }
    
    /**
     * Sets the "ChargeDt" element
     */
    public void setChargeDt(java.util.Calendar chargeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGEDT$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGEDT$80);
            }
            target.setCalendarValue(chargeDt);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeDt" element
     */
    public void xsetChargeDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType chargeDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CHARGEDT$80, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(CHARGEDT$80);
            }
            target.set(chargeDt);
        }
    }
    
    /**
     * Unsets the "ChargeDt" element
     */
    public void unsetChargeDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGEDT$80, 0);
        }
    }
    
    /**
     * Gets the "BirthDt" element
     */
    public java.util.Calendar getBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$82, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "BirthDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$82, 0);
            return target;
        }
    }
    
    /**
     * True if has "BirthDt" element
     */
    public boolean isSetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BIRTHDT$82) != 0;
        }
    }
    
    /**
     * Sets the "BirthDt" element
     */
    public void setBirthDt(java.util.Calendar birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BIRTHDT$82, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BIRTHDT$82);
            }
            target.setCalendarValue(birthDt);
        }
    }
    
    /**
     * Sets (as xml) the "BirthDt" element
     */
    public void xsetBirthDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType birthDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(BIRTHDT$82, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(BIRTHDT$82);
            }
            target.set(birthDt);
        }
    }
    
    /**
     * Unsets the "BirthDt" element
     */
    public void unsetBirthDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BIRTHDT$82, 0);
        }
    }
    
    /**
     * Gets the "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENT$84, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdent" element
     */
    public boolean isSetLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENT$84) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdent" element
     */
    public void setLegalIdent(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType legalIdent)
    {
        generatedSetterHelperImpl(legalIdent, LEGALIDENT$84, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENT$84);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdent" element
     */
    public void unsetLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENT$84, 0);
        }
    }
    
    /**
     * Gets the "MailingAddr" element
     */
    public java.lang.String getMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILINGADDR$86, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MailingAddr" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(MAILINGADDR$86, 0);
            return target;
        }
    }
    
    /**
     * True if has "MailingAddr" element
     */
    public boolean isSetMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAILINGADDR$86) != 0;
        }
    }
    
    /**
     * Sets the "MailingAddr" element
     */
    public void setMailingAddr(java.lang.String mailingAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAILINGADDR$86, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAILINGADDR$86);
            }
            target.setStringValue(mailingAddr);
        }
    }
    
    /**
     * Sets (as xml) the "MailingAddr" element
     */
    public void xsetMailingAddr(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type mailingAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(MAILINGADDR$86, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(MAILINGADDR$86);
            }
            target.set(mailingAddr);
        }
    }
    
    /**
     * Unsets the "MailingAddr" element
     */
    public void unsetMailingAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAILINGADDR$86, 0);
        }
    }
    
    /**
     * Gets the "ResidenceAddr" element
     */
    public java.lang.String getResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCEADDR$88, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ResidenceAddr" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(RESIDENCEADDR$88, 0);
            return target;
        }
    }
    
    /**
     * True if has "ResidenceAddr" element
     */
    public boolean isSetResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESIDENCEADDR$88) != 0;
        }
    }
    
    /**
     * Sets the "ResidenceAddr" element
     */
    public void setResidenceAddr(java.lang.String residenceAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCEADDR$88, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCEADDR$88);
            }
            target.setStringValue(residenceAddr);
        }
    }
    
    /**
     * Sets (as xml) the "ResidenceAddr" element
     */
    public void xsetResidenceAddr(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type residenceAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(RESIDENCEADDR$88, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(RESIDENCEADDR$88);
            }
            target.set(residenceAddr);
        }
    }
    
    /**
     * Unsets the "ResidenceAddr" element
     */
    public void unsetResidenceAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESIDENCEADDR$88, 0);
        }
    }
    
    /**
     * Gets array of all "ContactInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] getContactInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CONTACTINFO$90, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ContactInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType getContactInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().find_element_user(CONTACTINFO$90, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ContactInfo" element
     */
    public int sizeOfContactInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTINFO$90);
        }
    }
    
    /**
     * Sets array of all "ContactInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setContactInfoArray(com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] contactInfoArray)
    {
        check_orphaned();
        arraySetterHelper(contactInfoArray, CONTACTINFO$90);
    }
    
    /**
     * Sets ith "ContactInfo" element
     */
    public void setContactInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType contactInfo)
    {
        generatedSetterHelperImpl(contactInfo, CONTACTINFO$90, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ContactInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType insertNewContactInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().insert_element_user(CONTACTINFO$90, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ContactInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType addNewContactInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().add_element_user(CONTACTINFO$90);
            return target;
        }
    }
    
    /**
     * Removes the ith "ContactInfo" element
     */
    public void removeContactInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTINFO$90, i);
        }
    }
    
    /**
     * Gets the "CardNumMask" element
     */
    public java.lang.String getCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDNUMMASK$92, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardNumMask" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CARDNUMMASK$92, 0);
            return target;
        }
    }
    
    /**
     * True if has "CardNumMask" element
     */
    public boolean isSetCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDNUMMASK$92) != 0;
        }
    }
    
    /**
     * Sets the "CardNumMask" element
     */
    public void setCardNumMask(java.lang.String cardNumMask)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDNUMMASK$92, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDNUMMASK$92);
            }
            target.setStringValue(cardNumMask);
        }
    }
    
    /**
     * Sets (as xml) the "CardNumMask" element
     */
    public void xsetCardNumMask(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type cardNumMask)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(CARDNUMMASK$92, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(CARDNUMMASK$92);
            }
            target.set(cardNumMask);
        }
    }
    
    /**
     * Unsets the "CardNumMask" element
     */
    public void unsetCardNumMask()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDNUMMASK$92, 0);
        }
    }
    
    /**
     * Gets the "NewCardUse" element
     */
    public boolean getNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCARDUSE$94, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "NewCardUse" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEWCARDUSE$94, 0);
            return target;
        }
    }
    
    /**
     * True if has "NewCardUse" element
     */
    public boolean isSetNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEWCARDUSE$94) != 0;
        }
    }
    
    /**
     * Sets the "NewCardUse" element
     */
    public void setNewCardUse(boolean newCardUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWCARDUSE$94, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWCARDUSE$94);
            }
            target.setBooleanValue(newCardUse);
        }
    }
    
    /**
     * Sets (as xml) the "NewCardUse" element
     */
    public void xsetNewCardUse(org.apache.xmlbeans.XmlBoolean newCardUse)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEWCARDUSE$94, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(NEWCARDUSE$94);
            }
            target.set(newCardUse);
        }
    }
    
    /**
     * Unsets the "NewCardUse" element
     */
    public void unsetNewCardUse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEWCARDUSE$94, 0);
        }
    }
    
    /**
     * Gets the "RemainingDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(REMAININGDUEAMT$96, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RemainingDueAmt" element
     */
    public boolean isSetRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REMAININGDUEAMT$96) != 0;
        }
    }
    
    /**
     * Sets the "RemainingDueAmt" element
     */
    public void setRemainingDueAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType remainingDueAmt)
    {
        generatedSetterHelperImpl(remainingDueAmt, REMAININGDUEAMT$96, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RemainingDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(REMAININGDUEAMT$96);
            return target;
        }
    }
    
    /**
     * Unsets the "RemainingDueAmt" element
     */
    public void unsetRemainingDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REMAININGDUEAMT$96, 0);
        }
    }
    
    /**
     * Gets the "LastPaymentInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.LastPaymentInfoType getLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.LastPaymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.LastPaymentInfoType)get_store().find_element_user(LASTPAYMENTINFO$98, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LastPaymentInfo" element
     */
    public boolean isSetLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LASTPAYMENTINFO$98) != 0;
        }
    }
    
    /**
     * Sets the "LastPaymentInfo" element
     */
    public void setLastPaymentInfo(com.cibeg.www.esb.financial.objects.v6_0.cards.LastPaymentInfoType lastPaymentInfo)
    {
        generatedSetterHelperImpl(lastPaymentInfo, LASTPAYMENTINFO$98, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LastPaymentInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.LastPaymentInfoType addNewLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.LastPaymentInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.LastPaymentInfoType)get_store().add_element_user(LASTPAYMENTINFO$98);
            return target;
        }
    }
    
    /**
     * Unsets the "LastPaymentInfo" element
     */
    public void unsetLastPaymentInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LASTPAYMENTINFO$98, 0);
        }
    }
    
    /**
     * Gets the "ApplicationOrigin" element
     */
    public java.lang.String getApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONORIGIN$100, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplicationOrigin" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(APPLICATIONORIGIN$100, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplicationOrigin" element
     */
    public boolean isSetApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLICATIONORIGIN$100) != 0;
        }
    }
    
    /**
     * Sets the "ApplicationOrigin" element
     */
    public void setApplicationOrigin(java.lang.String applicationOrigin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLICATIONORIGIN$100, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLICATIONORIGIN$100);
            }
            target.setStringValue(applicationOrigin);
        }
    }
    
    /**
     * Sets (as xml) the "ApplicationOrigin" element
     */
    public void xsetApplicationOrigin(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type applicationOrigin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().find_element_user(APPLICATIONORIGIN$100, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type)get_store().add_element_user(APPLICATIONORIGIN$100);
            }
            target.set(applicationOrigin);
        }
    }
    
    /**
     * Unsets the "ApplicationOrigin" element
     */
    public void unsetApplicationOrigin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLICATIONORIGIN$100, 0);
        }
    }
    
    /**
     * Gets the "ArrearsAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(ARREARSAMT$102, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ArrearsAmt" element
     */
    public boolean isSetArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ARREARSAMT$102) != 0;
        }
    }
    
    /**
     * Sets the "ArrearsAmt" element
     */
    public void setArrearsAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType arrearsAmt)
    {
        generatedSetterHelperImpl(arrearsAmt, ARREARSAMT$102, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ArrearsAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(ARREARSAMT$102);
            return target;
        }
    }
    
    /**
     * Unsets the "ArrearsAmt" element
     */
    public void unsetArrearsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ARREARSAMT$102, 0);
        }
    }
    
    /**
     * Gets the "AgreementStatus" element
     */
    public java.lang.String getAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUS$104, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AgreementStatus" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(AGREEMENTSTATUS$104, 0);
            return target;
        }
    }
    
    /**
     * True if has "AgreementStatus" element
     */
    public boolean isSetAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AGREEMENTSTATUS$104) != 0;
        }
    }
    
    /**
     * Sets the "AgreementStatus" element
     */
    public void setAgreementStatus(java.lang.String agreementStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AGREEMENTSTATUS$104, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AGREEMENTSTATUS$104);
            }
            target.setStringValue(agreementStatus);
        }
    }
    
    /**
     * Sets (as xml) the "AgreementStatus" element
     */
    public void xsetAgreementStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type agreementStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(AGREEMENTSTATUS$104, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(AGREEMENTSTATUS$104);
            }
            target.set(agreementStatus);
        }
    }
    
    /**
     * Unsets the "AgreementStatus" element
     */
    public void unsetAgreementStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AGREEMENTSTATUS$104, 0);
        }
    }
    
    /**
     * Gets the "ClosingDt" element
     */
    public java.util.Calendar getClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSINGDT$106, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClosingDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CLOSINGDT$106, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClosingDt" element
     */
    public boolean isSetClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLOSINGDT$106) != 0;
        }
    }
    
    /**
     * Sets the "ClosingDt" element
     */
    public void setClosingDt(java.util.Calendar closingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLOSINGDT$106, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLOSINGDT$106);
            }
            target.setCalendarValue(closingDt);
        }
    }
    
    /**
     * Sets (as xml) the "ClosingDt" element
     */
    public void xsetClosingDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType closingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(CLOSINGDT$106, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(CLOSINGDT$106);
            }
            target.set(closingDt);
        }
    }
    
    /**
     * Unsets the "ClosingDt" element
     */
    public void unsetClosingDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLOSINGDT$106, 0);
        }
    }
    
    /**
     * Gets the "GroupAcct" element
     */
    public java.lang.String getGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GROUPACCT$108, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "GroupAcct" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(GROUPACCT$108, 0);
            return target;
        }
    }
    
    /**
     * True if has "GroupAcct" element
     */
    public boolean isSetGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GROUPACCT$108) != 0;
        }
    }
    
    /**
     * Sets the "GroupAcct" element
     */
    public void setGroupAcct(java.lang.String groupAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GROUPACCT$108, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GROUPACCT$108);
            }
            target.setStringValue(groupAcct);
        }
    }
    
    /**
     * Sets (as xml) the "GroupAcct" element
     */
    public void xsetGroupAcct(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type groupAcct)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().find_element_user(GROUPACCT$108, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type)get_store().add_element_user(GROUPACCT$108);
            }
            target.set(groupAcct);
        }
    }
    
    /**
     * Unsets the "GroupAcct" element
     */
    public void unsetGroupAcct()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GROUPACCT$108, 0);
        }
    }
    /**
     * An XML CardProdType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType$CardProdType.
     */
    public static class CardProdTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.cards.CardsInfoDetailsType.CardProdType
    {
        private static final long serialVersionUID = 1L;
        
        public CardProdTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected CardProdTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
