/*
 * XML Type:  RetrieveMutualFundNavRespType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.funds.RetrieveMutualFundNavRespType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.funds.impl;
/**
 * An XML RetrieveMutualFundNavRespType(@http://www.cibeg.com/esb/financial/objects/v5.5/Funds).
 *
 * This is a complex type.
 */
public class RetrieveMutualFundNavRespTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.funds.RetrieveMutualFundNavRespType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMutualFundNavRespTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDCODE$0 = 
        new javax.xml.namespace.QName("", "FundCode");
    private static final javax.xml.namespace.QName CURRCODE$2 = 
        new javax.xml.namespace.QName("", "CurrCode");
    private static final javax.xml.namespace.QName FUNDTITLE$4 = 
        new javax.xml.namespace.QName("", "FundTitle");
    private static final javax.xml.namespace.QName NAV$6 = 
        new javax.xml.namespace.QName("", "Nav");
    private static final javax.xml.namespace.QName NAVDATE$8 = 
        new javax.xml.namespace.QName("", "NavDate");
    private static final javax.xml.namespace.QName STATUSREC$10 = 
        new javax.xml.namespace.QName("", "StatusRec");
    private static final javax.xml.namespace.QName MUTUALFUNDNAVLIST$12 = 
        new javax.xml.namespace.QName("", "MutualFundNavList");
    
    
    /**
     * Gets the "FundCode" element
     */
    public java.lang.String getFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FundCode" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "FundCode" element
     */
    public boolean isSetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDCODE$0) != 0;
        }
    }
    
    /**
     * Sets the "FundCode" element
     */
    public void setFundCode(java.lang.String fundCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDCODE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDCODE$0);
            }
            target.setStringValue(fundCode);
        }
    }
    
    /**
     * Sets (as xml) the "FundCode" element
     */
    public void xsetFundCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type fundCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(FUNDCODE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(FUNDCODE$0);
            }
            target.set(fundCode);
        }
    }
    
    /**
     * Unsets the "FundCode" element
     */
    public void unsetFundCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDCODE$0, 0);
        }
    }
    
    /**
     * Gets the "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().find_element_user(CURRCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurrCode" element
     */
    public boolean isSetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURRCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "CurrCode" element
     */
    public void setCurrCode(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType currCode)
    {
        generatedSetterHelperImpl(currCode, CURRCODE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType)get_store().add_element_user(CURRCODE$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CurrCode" element
     */
    public void unsetCurrCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURRCODE$2, 0);
        }
    }
    
    /**
     * Gets the "FundTitle" element
     */
    public java.lang.String getFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTITLE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FundTitle" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(FUNDTITLE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "FundTitle" element
     */
    public boolean isSetFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDTITLE$4) != 0;
        }
    }
    
    /**
     * Sets the "FundTitle" element
     */
    public void setFundTitle(java.lang.String fundTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNDTITLE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNDTITLE$4);
            }
            target.setStringValue(fundTitle);
        }
    }
    
    /**
     * Sets (as xml) the "FundTitle" element
     */
    public void xsetFundTitle(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type fundTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().find_element_user(FUNDTITLE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type)get_store().add_element_user(FUNDTITLE$4);
            }
            target.set(fundTitle);
        }
    }
    
    /**
     * Unsets the "FundTitle" element
     */
    public void unsetFundTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDTITLE$4, 0);
        }
    }
    
    /**
     * Gets the "Nav" element
     */
    public java.math.BigDecimal getNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Nav" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NAV$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "Nav" element
     */
    public boolean isSetNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAV$6) != 0;
        }
    }
    
    /**
     * Sets the "Nav" element
     */
    public void setNav(java.math.BigDecimal nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAV$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAV$6);
            }
            target.setBigDecimalValue(nav);
        }
    }
    
    /**
     * Sets (as xml) the "Nav" element
     */
    public void xsetNav(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type nav)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(NAV$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(NAV$6);
            }
            target.set(nav);
        }
    }
    
    /**
     * Unsets the "Nav" element
     */
    public void unsetNav()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAV$6, 0);
        }
    }
    
    /**
     * Gets the "NavDate" element
     */
    public java.util.Calendar getNavDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAVDATE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "NavDate" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetNavDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(NAVDATE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "NavDate" element
     */
    public boolean isSetNavDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAVDATE$8) != 0;
        }
    }
    
    /**
     * Sets the "NavDate" element
     */
    public void setNavDate(java.util.Calendar navDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAVDATE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAVDATE$8);
            }
            target.setCalendarValue(navDate);
        }
    }
    
    /**
     * Sets (as xml) the "NavDate" element
     */
    public void xsetNavDate(com.cibeg.www.esb.common.v5_5.simpletypes.DateType navDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(NAVDATE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(NAVDATE$8);
            }
            target.set(navDate);
        }
    }
    
    /**
     * Unsets the "NavDate" element
     */
    public void unsetNavDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAVDATE$8, 0);
        }
    }
    
    /**
     * Gets the "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.StatusRecType getStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.StatusRecType)get_store().find_element_user(STATUSREC$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "StatusRec" element
     */
    public boolean isSetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSREC$10) != 0;
        }
    }
    
    /**
     * Sets the "StatusRec" element
     */
    public void setStatusRec(com.cibeg.www.esb.financial.objects.v5_5.commontypes.StatusRecType statusRec)
    {
        generatedSetterHelperImpl(statusRec, STATUSREC$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.StatusRecType addNewStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.StatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.StatusRecType)get_store().add_element_user(STATUSREC$10);
            return target;
        }
    }
    
    /**
     * Unsets the "StatusRec" element
     */
    public void unsetStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSREC$10, 0);
        }
    }
    
    /**
     * Gets the "MutualFundNavList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType getMutualFundNavList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType)get_store().find_element_user(MUTUALFUNDNAVLIST$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MutualFundNavList" element
     */
    public boolean isSetMutualFundNavList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MUTUALFUNDNAVLIST$12) != 0;
        }
    }
    
    /**
     * Sets the "MutualFundNavList" element
     */
    public void setMutualFundNavList(com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType mutualFundNavList)
    {
        generatedSetterHelperImpl(mutualFundNavList, MUTUALFUNDNAVLIST$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MutualFundNavList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType addNewMutualFundNavList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType)get_store().add_element_user(MUTUALFUNDNAVLIST$12);
            return target;
        }
    }
    
    /**
     * Unsets the "MutualFundNavList" element
     */
    public void unsetMutualFundNavList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MUTUALFUNDNAVLIST$12, 0);
        }
    }
}
