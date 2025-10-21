/*
 * XML Type:  TransactionListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML TransactionListType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class TransactionListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.TransactionListType
{
    private static final long serialVersionUID = 1L;
    
    public TransactionListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PERIOD$0 = 
        new javax.xml.namespace.QName("", "Period");
    private static final javax.xml.namespace.QName MERCHNAME$2 = 
        new javax.xml.namespace.QName("", "MerchName");
    private static final javax.xml.namespace.QName ORIGINALAMT$4 = 
        new javax.xml.namespace.QName("", "OriginalAmt");
    private static final javax.xml.namespace.QName INSTALMENTAMT$6 = 
        new javax.xml.namespace.QName("", "InstalmentAmt");
    private static final javax.xml.namespace.QName TRANSACTIONDT$8 = 
        new javax.xml.namespace.QName("", "TransactionDt");
    private static final javax.xml.namespace.QName REMAININGAMT$10 = 
        new javax.xml.namespace.QName("", "RemainingAmt");
    private static final javax.xml.namespace.QName INTERESTRATE$12 = 
        new javax.xml.namespace.QName("", "InterestRate");
    private static final javax.xml.namespace.QName CAMPAIGNAGREEIDENT$14 = 
        new javax.xml.namespace.QName("", "CampaignAgreeIdent");
    private static final javax.xml.namespace.QName OPENDT$16 = 
        new javax.xml.namespace.QName("", "OpenDt");
    private static final javax.xml.namespace.QName INSTALMENTSCOUNT$18 = 
        new javax.xml.namespace.QName("", "InstalmentsCount");
    private static final javax.xml.namespace.QName REMAININGINSTCOUNT$20 = 
        new javax.xml.namespace.QName("", "RemainingInstCount");
    private static final javax.xml.namespace.QName CURRENCY$22 = 
        new javax.xml.namespace.QName("", "Currency");
    private static final javax.xml.namespace.QName CAMPAIGNSTATUS$24 = 
        new javax.xml.namespace.QName("", "CampaignStatus");
    private static final javax.xml.namespace.QName TENOR$26 = 
        new javax.xml.namespace.QName("", "Tenor");
    private static final javax.xml.namespace.QName CURRENTBALANCE$28 = 
        new javax.xml.namespace.QName("", "CurrentBalance");
    
    
    /**
     * Gets the "Period" element
     */
    public java.lang.String getPeriod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERIOD$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Period" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetPeriod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(PERIOD$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Period" element
     */
    public boolean isSetPeriod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERIOD$0) != 0;
        }
    }
    
    /**
     * Sets the "Period" element
     */
    public void setPeriod(java.lang.String period)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PERIOD$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PERIOD$0);
            }
            target.setStringValue(period);
        }
    }
    
    /**
     * Sets (as xml) the "Period" element
     */
    public void xsetPeriod(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type period)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().find_element_user(PERIOD$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type)get_store().add_element_user(PERIOD$0);
            }
            target.set(period);
        }
    }
    
    /**
     * Unsets the "Period" element
     */
    public void unsetPeriod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERIOD$0, 0);
        }
    }
    
    /**
     * Gets the "MerchName" element
     */
    public java.lang.String getMerchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MerchName" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC32Type xgetMerchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC32Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC32Type)get_store().find_element_user(MERCHNAME$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "MerchName" element
     */
    public boolean isSetMerchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MERCHNAME$2) != 0;
        }
    }
    
    /**
     * Sets the "MerchName" element
     */
    public void setMerchName(java.lang.String merchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MERCHNAME$2);
            }
            target.setStringValue(merchName);
        }
    }
    
    /**
     * Sets (as xml) the "MerchName" element
     */
    public void xsetMerchName(com.cibeg.www.esb.common.v6_0.simpletypes.NC32Type merchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC32Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC32Type)get_store().find_element_user(MERCHNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC32Type)get_store().add_element_user(MERCHNAME$2);
            }
            target.set(merchName);
        }
    }
    
    /**
     * Unsets the "MerchName" element
     */
    public void unsetMerchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MERCHNAME$2, 0);
        }
    }
    
    /**
     * Gets the "OriginalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getOriginalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(ORIGINALAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OriginalAmt" element
     */
    public boolean isSetOriginalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORIGINALAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "OriginalAmt" element
     */
    public void setOriginalAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType originalAmt)
    {
        generatedSetterHelperImpl(originalAmt, ORIGINALAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OriginalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewOriginalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(ORIGINALAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "OriginalAmt" element
     */
    public void unsetOriginalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORIGINALAMT$4, 0);
        }
    }
    
    /**
     * Gets the "InstalmentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType getInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType)get_store().find_element_user(INSTALMENTAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InstalmentAmt" element
     */
    public boolean isSetInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENTAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentAmt" element
     */
    public void setInstalmentAmt(com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType instalmentAmt)
    {
        generatedSetterHelperImpl(instalmentAmt, INSTALMENTAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InstalmentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType addNewInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType)get_store().add_element_user(INSTALMENTAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "InstalmentAmt" element
     */
    public void unsetInstalmentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENTAMT$6, 0);
        }
    }
    
    /**
     * Gets the "TransactionDt" element
     */
    public java.util.Calendar getTransactionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransactionDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetTransactionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(TRANSACTIONDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "TransactionDt" element
     */
    public boolean isSetTransactionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRANSACTIONDT$8) != 0;
        }
    }
    
    /**
     * Sets the "TransactionDt" element
     */
    public void setTransactionDt(java.util.Calendar transactionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSACTIONDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSACTIONDT$8);
            }
            target.setCalendarValue(transactionDt);
        }
    }
    
    /**
     * Sets (as xml) the "TransactionDt" element
     */
    public void xsetTransactionDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType transactionDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(TRANSACTIONDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(TRANSACTIONDT$8);
            }
            target.set(transactionDt);
        }
    }
    
    /**
     * Unsets the "TransactionDt" element
     */
    public void unsetTransactionDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRANSACTIONDT$8, 0);
        }
    }
    
    /**
     * Gets the "RemainingAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType getRemainingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType)get_store().find_element_user(REMAININGAMT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RemainingAmt" element
     */
    public boolean isSetRemainingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REMAININGAMT$10) != 0;
        }
    }
    
    /**
     * Sets the "RemainingAmt" element
     */
    public void setRemainingAmt(com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType remainingAmt)
    {
        generatedSetterHelperImpl(remainingAmt, REMAININGAMT$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RemainingAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType addNewRemainingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType)get_store().add_element_user(REMAININGAMT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "RemainingAmt" element
     */
    public void unsetRemainingAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REMAININGAMT$10, 0);
        }
    }
    
    /**
     * Gets the "InterestRate" element
     */
    public java.lang.String getInterestRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTRATE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type xgetInterestRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type)get_store().find_element_user(INTERESTRATE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "InterestRate" element
     */
    public boolean isSetInterestRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERESTRATE$12) != 0;
        }
    }
    
    /**
     * Sets the "InterestRate" element
     */
    public void setInterestRate(java.lang.String interestRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTRATE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTRATE$12);
            }
            target.setStringValue(interestRate);
        }
    }
    
    /**
     * Sets (as xml) the "InterestRate" element
     */
    public void xsetInterestRate(com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type interestRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type)get_store().find_element_user(INTERESTRATE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type)get_store().add_element_user(INTERESTRATE$12);
            }
            target.set(interestRate);
        }
    }
    
    /**
     * Unsets the "InterestRate" element
     */
    public void unsetInterestRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERESTRATE$12, 0);
        }
    }
    
    /**
     * Gets the "CampaignAgreeIdent" element
     */
    public java.lang.String getCampaignAgreeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNAGREEIDENT$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CampaignAgreeIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetCampaignAgreeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(CAMPAIGNAGREEIDENT$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CampaignAgreeIdent" element
     */
    public boolean isSetCampaignAgreeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAMPAIGNAGREEIDENT$14) != 0;
        }
    }
    
    /**
     * Sets the "CampaignAgreeIdent" element
     */
    public void setCampaignAgreeIdent(java.lang.String campaignAgreeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNAGREEIDENT$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAMPAIGNAGREEIDENT$14);
            }
            target.setStringValue(campaignAgreeIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CampaignAgreeIdent" element
     */
    public void xsetCampaignAgreeIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type campaignAgreeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(CAMPAIGNAGREEIDENT$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(CAMPAIGNAGREEIDENT$14);
            }
            target.set(campaignAgreeIdent);
        }
    }
    
    /**
     * Unsets the "CampaignAgreeIdent" element
     */
    public void unsetCampaignAgreeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAMPAIGNAGREEIDENT$14, 0);
        }
    }
    
    /**
     * Gets the "OpenDt" element
     */
    public java.util.Calendar getOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpenDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(OPENDT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "OpenDt" element
     */
    public boolean isSetOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPENDT$16) != 0;
        }
    }
    
    /**
     * Sets the "OpenDt" element
     */
    public void setOpenDt(java.util.Calendar openDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPENDT$16);
            }
            target.setCalendarValue(openDt);
        }
    }
    
    /**
     * Sets (as xml) the "OpenDt" element
     */
    public void xsetOpenDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType openDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(OPENDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(OPENDT$16);
            }
            target.set(openDt);
        }
    }
    
    /**
     * Unsets the "OpenDt" element
     */
    public void unsetOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPENDT$16, 0);
        }
    }
    
    /**
     * Gets the "InstalmentsCount" element
     */
    public java.lang.String getInstalmentsCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTSCOUNT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstalmentsCount" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetInstalmentsCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(INSTALMENTSCOUNT$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "InstalmentsCount" element
     */
    public boolean isSetInstalmentsCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENTSCOUNT$18) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentsCount" element
     */
    public void setInstalmentsCount(java.lang.String instalmentsCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTSCOUNT$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALMENTSCOUNT$18);
            }
            target.setStringValue(instalmentsCount);
        }
    }
    
    /**
     * Sets (as xml) the "InstalmentsCount" element
     */
    public void xsetInstalmentsCount(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type instalmentsCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(INSTALMENTSCOUNT$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(INSTALMENTSCOUNT$18);
            }
            target.set(instalmentsCount);
        }
    }
    
    /**
     * Unsets the "InstalmentsCount" element
     */
    public void unsetInstalmentsCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENTSCOUNT$18, 0);
        }
    }
    
    /**
     * Gets the "RemainingInstCount" element
     */
    public java.lang.String getRemainingInstCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMAININGINSTCOUNT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RemainingInstCount" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetRemainingInstCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(REMAININGINSTCOUNT$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "RemainingInstCount" element
     */
    public boolean isSetRemainingInstCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REMAININGINSTCOUNT$20) != 0;
        }
    }
    
    /**
     * Sets the "RemainingInstCount" element
     */
    public void setRemainingInstCount(java.lang.String remainingInstCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMAININGINSTCOUNT$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REMAININGINSTCOUNT$20);
            }
            target.setStringValue(remainingInstCount);
        }
    }
    
    /**
     * Sets (as xml) the "RemainingInstCount" element
     */
    public void xsetRemainingInstCount(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type remainingInstCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().find_element_user(REMAININGINSTCOUNT$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type)get_store().add_element_user(REMAININGINSTCOUNT$20);
            }
            target.set(remainingInstCount);
        }
    }
    
    /**
     * Unsets the "RemainingInstCount" element
     */
    public void unsetRemainingInstCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REMAININGINSTCOUNT$20, 0);
        }
    }
    
    /**
     * Gets the "Currency" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType getCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().find_element_user(CURRENCY$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Currency" element
     */
    public boolean isSetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRENCY$22) != 0;
        }
    }
    
    /**
     * Sets the "Currency" element
     */
    public void setCurrency(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType currency)
    {
        generatedSetterHelperImpl(currency, CURRENCY$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Currency" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType addNewCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType)get_store().add_element_user(CURRENCY$22);
            return target;
        }
    }
    
    /**
     * Unsets the "Currency" element
     */
    public void unsetCurrency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRENCY$22, 0);
        }
    }
    
    /**
     * Gets the "CampaignStatus" element
     */
    public java.lang.String getCampaignStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNSTATUS$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CampaignStatus" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC1Type xgetCampaignStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC1Type)get_store().find_element_user(CAMPAIGNSTATUS$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "CampaignStatus" element
     */
    public boolean isSetCampaignStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAMPAIGNSTATUS$24) != 0;
        }
    }
    
    /**
     * Sets the "CampaignStatus" element
     */
    public void setCampaignStatus(java.lang.String campaignStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNSTATUS$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAMPAIGNSTATUS$24);
            }
            target.setStringValue(campaignStatus);
        }
    }
    
    /**
     * Sets (as xml) the "CampaignStatus" element
     */
    public void xsetCampaignStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC1Type campaignStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC1Type)get_store().find_element_user(CAMPAIGNSTATUS$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC1Type)get_store().add_element_user(CAMPAIGNSTATUS$24);
            }
            target.set(campaignStatus);
        }
    }
    
    /**
     * Unsets the "CampaignStatus" element
     */
    public void unsetCampaignStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAMPAIGNSTATUS$24, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TENOR$26, 0);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(TENOR$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "Tenor" element
     */
    public boolean isSetTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TENOR$26) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TENOR$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TENOR$26);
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
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(TENOR$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(TENOR$26);
            }
            target.set(tenor);
        }
    }
    
    /**
     * Unsets the "Tenor" element
     */
    public void unsetTenor()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TENOR$26, 0);
        }
    }
    
    /**
     * Gets the "CurrentBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(CURRENTBALANCE$28, 0);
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
    public void setCurrentBalance(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType currentBalance)
    {
        generatedSetterHelperImpl(currentBalance, CURRENTBALANCE$28, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurrentBalance" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurrentBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(CURRENTBALANCE$28);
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
}
