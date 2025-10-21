/*
 * XML Type:  PmttPlanInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.PmttPlanInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML PmttPlanInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class PmttPlanInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.PmttPlanInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PmttPlanInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MERCHNAME$0 = 
        new javax.xml.namespace.QName("", "MerchName");
    private static final javax.xml.namespace.QName CAMPAIGNAGREEIDENT$2 = 
        new javax.xml.namespace.QName("", "CampaignAgreeIdent");
    private static final javax.xml.namespace.QName OPENDT$4 = 
        new javax.xml.namespace.QName("", "OpenDt");
    private static final javax.xml.namespace.QName INTERESTRATE$6 = 
        new javax.xml.namespace.QName("", "InterestRate");
    private static final javax.xml.namespace.QName INSTALMENTSCOUNT$8 = 
        new javax.xml.namespace.QName("", "InstalmentsCount");
    private static final javax.xml.namespace.QName REMAININGINSTCOUNT$10 = 
        new javax.xml.namespace.QName("", "RemainingInstCount");
    private static final javax.xml.namespace.QName INSTALMENTAMT$12 = 
        new javax.xml.namespace.QName("", "InstalmentAmt");
    private static final javax.xml.namespace.QName ORIGINALAMT$14 = 
        new javax.xml.namespace.QName("", "OriginalAmt");
    private static final javax.xml.namespace.QName REMAININGAMT$16 = 
        new javax.xml.namespace.QName("", "RemainingAmt");
    private static final javax.xml.namespace.QName OVERDUEAMT$18 = 
        new javax.xml.namespace.QName("", "OverDueAmt");
    private static final javax.xml.namespace.QName TOTALPAIDAMT$20 = 
        new javax.xml.namespace.QName("", "TotalPaidAmt");
    
    
    /**
     * Gets the "MerchName" element
     */
    public java.lang.String getMerchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHNAME$0, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetMerchName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(MERCHNAME$0, 0);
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
            return get_store().count_elements(MERCHNAME$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MERCHNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MERCHNAME$0);
            }
            target.setStringValue(merchName);
        }
    }
    
    /**
     * Sets (as xml) the "MerchName" element
     */
    public void xsetMerchName(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type merchName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().find_element_user(MERCHNAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type)get_store().add_element_user(MERCHNAME$0);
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
            get_store().remove_element(MERCHNAME$0, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNAGREEIDENT$2, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCampaignAgreeIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CAMPAIGNAGREEIDENT$2, 0);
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
            return get_store().count_elements(CAMPAIGNAGREEIDENT$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAMPAIGNAGREEIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAMPAIGNAGREEIDENT$2);
            }
            target.setStringValue(campaignAgreeIdent);
        }
    }
    
    /**
     * Sets (as xml) the "CampaignAgreeIdent" element
     */
    public void xsetCampaignAgreeIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type campaignAgreeIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(CAMPAIGNAGREEIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(CAMPAIGNAGREEIDENT$2);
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
            get_store().remove_element(CAMPAIGNAGREEIDENT$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$4, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(OPENDT$4, 0);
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
            return get_store().count_elements(OPENDT$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPENDT$4);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(OPENDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(OPENDT$4);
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
            get_store().remove_element(OPENDT$4, 0);
        }
    }
    
    /**
     * Gets the "InterestRate" element
     */
    public java.math.BigDecimal getInterestRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTRATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "InterestRate" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetInterestRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(INTERESTRATE$6, 0);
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
            return get_store().count_elements(INTERESTRATE$6) != 0;
        }
    }
    
    /**
     * Sets the "InterestRate" element
     */
    public void setInterestRate(java.math.BigDecimal interestRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTERESTRATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTERESTRATE$6);
            }
            target.setBigDecimalValue(interestRate);
        }
    }
    
    /**
     * Sets (as xml) the "InterestRate" element
     */
    public void xsetInterestRate(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type interestRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(INTERESTRATE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(INTERESTRATE$6);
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
            get_store().remove_element(INTERESTRATE$6, 0);
        }
    }
    
    /**
     * Gets the "InstalmentsCount" element
     */
    public java.math.BigDecimal getInstalmentsCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTSCOUNT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "InstalmentsCount" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetInstalmentsCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(INSTALMENTSCOUNT$8, 0);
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
            return get_store().count_elements(INSTALMENTSCOUNT$8) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentsCount" element
     */
    public void setInstalmentsCount(java.math.BigDecimal instalmentsCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSTALMENTSCOUNT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSTALMENTSCOUNT$8);
            }
            target.setBigDecimalValue(instalmentsCount);
        }
    }
    
    /**
     * Sets (as xml) the "InstalmentsCount" element
     */
    public void xsetInstalmentsCount(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type instalmentsCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(INSTALMENTSCOUNT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(INSTALMENTSCOUNT$8);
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
            get_store().remove_element(INSTALMENTSCOUNT$8, 0);
        }
    }
    
    /**
     * Gets the "RemainingInstCount" element
     */
    public java.math.BigDecimal getRemainingInstCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMAININGINSTCOUNT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "RemainingInstCount" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetRemainingInstCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(REMAININGINSTCOUNT$10, 0);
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
            return get_store().count_elements(REMAININGINSTCOUNT$10) != 0;
        }
    }
    
    /**
     * Sets the "RemainingInstCount" element
     */
    public void setRemainingInstCount(java.math.BigDecimal remainingInstCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REMAININGINSTCOUNT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REMAININGINSTCOUNT$10);
            }
            target.setBigDecimalValue(remainingInstCount);
        }
    }
    
    /**
     * Sets (as xml) the "RemainingInstCount" element
     */
    public void xsetRemainingInstCount(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type remainingInstCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(REMAININGINSTCOUNT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(REMAININGINSTCOUNT$10);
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
            get_store().remove_element(REMAININGINSTCOUNT$10, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType)get_store().find_element_user(INSTALMENTAMT$12, 0);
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
            return get_store().count_elements(INSTALMENTAMT$12) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentAmt" element
     */
    public void setInstalmentAmt(com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType instalmentAmt)
    {
        generatedSetterHelperImpl(instalmentAmt, INSTALMENTAMT$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentAmtType)get_store().add_element_user(INSTALMENTAMT$12);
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
            get_store().remove_element(INSTALMENTAMT$12, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(ORIGINALAMT$14, 0);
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
            return get_store().count_elements(ORIGINALAMT$14) != 0;
        }
    }
    
    /**
     * Sets the "OriginalAmt" element
     */
    public void setOriginalAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType originalAmt)
    {
        generatedSetterHelperImpl(originalAmt, ORIGINALAMT$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(ORIGINALAMT$14);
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
            get_store().remove_element(ORIGINALAMT$14, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType)get_store().find_element_user(REMAININGAMT$16, 0);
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
            return get_store().count_elements(REMAININGAMT$16) != 0;
        }
    }
    
    /**
     * Sets the "RemainingAmt" element
     */
    public void setRemainingAmt(com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType remainingAmt)
    {
        generatedSetterHelperImpl(remainingAmt, REMAININGAMT$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.RemainingAmtType)get_store().add_element_user(REMAININGAMT$16);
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
            get_store().remove_element(REMAININGAMT$16, 0);
        }
    }
    
    /**
     * Gets the "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.OverDueAmtType getOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.OverDueAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.OverDueAmtType)get_store().find_element_user(OVERDUEAMT$18, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverDueAmt" element
     */
    public boolean isSetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUEAMT$18) != 0;
        }
    }
    
    /**
     * Sets the "OverDueAmt" element
     */
    public void setOverDueAmt(com.cibeg.www.esb.financial.objects.v6_0.cards.OverDueAmtType overDueAmt)
    {
        generatedSetterHelperImpl(overDueAmt, OVERDUEAMT$18, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.OverDueAmtType addNewOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.OverDueAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.OverDueAmtType)get_store().add_element_user(OVERDUEAMT$18);
            return target;
        }
    }
    
    /**
     * Unsets the "OverDueAmt" element
     */
    public void unsetOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUEAMT$18, 0);
        }
    }
    
    /**
     * Gets the "TotalPaidAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.TotalPaidAmtType getTotalPaidAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.TotalPaidAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.TotalPaidAmtType)get_store().find_element_user(TOTALPAIDAMT$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalPaidAmt" element
     */
    public boolean isSetTotalPaidAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALPAIDAMT$20) != 0;
        }
    }
    
    /**
     * Sets the "TotalPaidAmt" element
     */
    public void setTotalPaidAmt(com.cibeg.www.esb.financial.objects.v6_0.cards.TotalPaidAmtType totalPaidAmt)
    {
        generatedSetterHelperImpl(totalPaidAmt, TOTALPAIDAMT$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalPaidAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.TotalPaidAmtType addNewTotalPaidAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.TotalPaidAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.TotalPaidAmtType)get_store().add_element_user(TOTALPAIDAMT$20);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalPaidAmt" element
     */
    public void unsetTotalPaidAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALPAIDAMT$20, 0);
        }
    }
}
