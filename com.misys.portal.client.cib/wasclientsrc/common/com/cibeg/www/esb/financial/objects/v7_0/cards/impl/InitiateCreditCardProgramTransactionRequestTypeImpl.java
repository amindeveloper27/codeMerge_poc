/*
 * XML Type:  InitiateCreditCardProgramTransactionRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML InitiateCreditCardProgramTransactionRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class InitiateCreditCardProgramTransactionRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCreditCardProgramTransactionRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CARDSELKEYS$0 = 
        new javax.xml.namespace.QName("", "CardSelKeys");
    private static final javax.xml.namespace.QName CARDIDENTIFIER$2 = 
        new javax.xml.namespace.QName("", "CardIdentifier");
    private static final javax.xml.namespace.QName EPPTYPE$4 = 
        new javax.xml.namespace.QName("", "EPPtype");
    private static final javax.xml.namespace.QName TRNINFO$6 = 
        new javax.xml.namespace.QName("", "TrnInfo");
    private static final javax.xml.namespace.QName CAMPAIGNID$8 = 
        new javax.xml.namespace.QName("", "CampaignID");
    private static final javax.xml.namespace.QName TENOR$10 = 
        new javax.xml.namespace.QName("", "Tenor");
    private static final javax.xml.namespace.QName BALANCEAMT$12 = 
        new javax.xml.namespace.QName("", "BalanceAmt");
    private static final javax.xml.namespace.QName TRNID$14 = 
        new javax.xml.namespace.QName("", "TrnID");
    private static final javax.xml.namespace.QName MERCHID$16 = 
        new javax.xml.namespace.QName("", "MerchID");
    private static final javax.xml.namespace.QName INSTALMENTSAMT$18 = 
        new javax.xml.namespace.QName("", "InstalmentsAmt");
    
    
    /**
     * Gets the "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType getCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().find_element_user(CARDSELKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CardSelKeys" element
     */
    public void setCardSelKeys(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType cardSelKeys)
    {
        generatedSetterHelperImpl(cardSelKeys, CARDSELKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType addNewCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType)get_store().add_element_user(CARDSELKEYS$0);
            return target;
        }
    }
    
    /**
     * Gets the "CardIdentifier" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType.Enum getCardIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "CardIdentifier" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType xgetCardIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CardIdentifier" element
     */
    public void setCardIdentifier(com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType.Enum cardIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CARDIDENTIFIER$2);
            }
            target.setEnumValue(cardIdentifier);
        }
    }
    
    /**
     * Sets (as xml) the "CardIdentifier" element
     */
    public void xsetCardIdentifier(com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType cardIdentifier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType)get_store().find_element_user(CARDIDENTIFIER$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType)get_store().add_element_user(CARDIDENTIFIER$2);
            }
            target.set(cardIdentifier);
        }
    }
    
    /**
     * Gets the "EPPtype" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType.Enum getEPPtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EPPTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "EPPtype" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType xgetEPPtype()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType)get_store().find_element_user(EPPTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "EPPtype" element
     */
    public void setEPPtype(com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType.Enum epPtype)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EPPTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EPPTYPE$4);
            }
            target.setEnumValue(epPtype);
        }
    }
    
    /**
     * Sets (as xml) the "EPPtype" element
     */
    public void xsetEPPtype(com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType epPtype)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType)get_store().find_element_user(EPPTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType)get_store().add_element_user(EPPTYPE$4);
            }
            target.set(epPtype);
        }
    }
    
    /**
     * Gets the "TrnInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo getTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo)get_store().find_element_user(TRNINFO$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TrnInfo" element
     */
    public void setTrnInfo(com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo trnInfo)
    {
        generatedSetterHelperImpl(trnInfo, TRNINFO$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TrnInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo addNewTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo)get_store().add_element_user(TRNINFO$6);
            return target;
        }
    }
    
    /**
     * Gets the "CampaignID" element
     */
    public java.lang.String getCampaignID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNID$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CampaignID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCampaignID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CAMPAIGNID$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CampaignID" element
     */
    public void setCampaignID(java.lang.String campaignID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNID$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAMPAIGNID$8);
            }
            target.setStringValue(campaignID);
        }
    }
    
    /**
     * Sets (as xml) the "CampaignID" element
     */
    public void xsetCampaignID(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type campaignID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CAMPAIGNID$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(CAMPAIGNID$8);
            }
            target.set(campaignID);
        }
    }
    
    /**
     * Gets the "Tenor" element
     */
    public long getTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TENOR$10, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "Tenor" element
     */
    public org.apache.xmlbeans.XmlLong xgetTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(TENOR$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Tenor" element
     */
    public void setTenor(long tenor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TENOR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TENOR$10);
            }
            target.setLongValue(tenor);
        }
    }
    
    /**
     * Sets (as xml) the "Tenor" element
     */
    public void xsetTenor(org.apache.xmlbeans.XmlLong tenor)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(TENOR$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(TENOR$10);
            }
            target.set(tenor);
        }
    }
    
    /**
     * Gets the "BalanceAmt" element
     */
    public java.math.BigDecimal getBalanceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCEAMT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "BalanceAmt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type xgetBalanceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type)get_store().find_element_user(BALANCEAMT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BalanceAmt" element
     */
    public boolean isSetBalanceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALANCEAMT$12) != 0;
        }
    }
    
    /**
     * Sets the "BalanceAmt" element
     */
    public void setBalanceAmt(java.math.BigDecimal balanceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALANCEAMT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALANCEAMT$12);
            }
            target.setBigDecimalValue(balanceAmt);
        }
    }
    
    /**
     * Sets (as xml) the "BalanceAmt" element
     */
    public void xsetBalanceAmt(com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type balanceAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type)get_store().find_element_user(BALANCEAMT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type)get_store().add_element_user(BALANCEAMT$12);
            }
            target.set(balanceAmt);
        }
    }
    
    /**
     * Unsets the "BalanceAmt" element
     */
    public void unsetBalanceAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALANCEAMT$12, 0);
        }
    }
    
    /**
     * Gets the "TrnID" element
     */
    public java.lang.String getTrnID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type xgetTrnID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type)get_store().find_element_user(TRNID$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnID" element
     */
    public boolean isSetTrnID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNID$14) != 0;
        }
    }
    
    /**
     * Sets the "TrnID" element
     */
    public void setTrnID(java.lang.String trnID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNID$14);
            }
            target.setStringValue(trnID);
        }
    }
    
    /**
     * Sets (as xml) the "TrnID" element
     */
    public void xsetTrnID(com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type trnID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type)get_store().find_element_user(TRNID$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type)get_store().add_element_user(TRNID$14);
            }
            target.set(trnID);
        }
    }
    
    /**
     * Unsets the "TrnID" element
     */
    public void unsetTrnID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNID$14, 0);
        }
    }
    
    /**
     * Gets the "MerchID" element
     */
    public java.lang.String getMerchID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHID$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MerchID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetMerchID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(MERCHID$16, 0);
            return target;
        }
    }
    
    /**
     * Sets the "MerchID" element
     */
    public void setMerchID(java.lang.String merchID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHID$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MERCHID$16);
            }
            target.setStringValue(merchID);
        }
    }
    
    /**
     * Sets (as xml) the "MerchID" element
     */
    public void xsetMerchID(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type merchID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(MERCHID$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(MERCHID$16);
            }
            target.set(merchID);
        }
    }
    
    /**
     * Gets the "InstalmentsAmt" element
     */
    public java.math.BigDecimal getInstalmentsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTSAMT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstalmentsAmt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type xgetInstalmentsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type)get_store().find_element_user(INSTALMENTSAMT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstalmentsAmt" element
     */
    public boolean isSetInstalmentsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENTSAMT$18) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentsAmt" element
     */
    public void setInstalmentsAmt(java.math.BigDecimal instalmentsAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTSAMT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALMENTSAMT$18);
            }
            target.setBigDecimalValue(instalmentsAmt);
        }
    }
    
    /**
     * Sets (as xml) the "InstalmentsAmt" element
     */
    public void xsetInstalmentsAmt(com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type instalmentsAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type)get_store().find_element_user(INSTALMENTSAMT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type)get_store().add_element_user(INSTALMENTSAMT$18);
            }
            target.set(instalmentsAmt);
        }
    }
    
    /**
     * Unsets the "InstalmentsAmt" element
     */
    public void unsetInstalmentsAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENTSAMT$18, 0);
        }
    }
}
