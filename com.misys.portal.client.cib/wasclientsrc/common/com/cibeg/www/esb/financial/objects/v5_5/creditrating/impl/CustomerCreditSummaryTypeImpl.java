/*
 * XML Type:  CustomerCreditSummaryType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating.impl;
/**
 * An XML CustomerCreditSummaryType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public class CustomerCreditSummaryTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerCreditSummaryTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACTIVELOANS$0 = 
        new javax.xml.namespace.QName("", "ActiveLoans");
    private static final javax.xml.namespace.QName MEMBERSCOUNT$2 = 
        new javax.xml.namespace.QName("", "MembersCount");
    private static final javax.xml.namespace.QName TOTLIMITS$4 = 
        new javax.xml.namespace.QName("", "TotLimits");
    private static final javax.xml.namespace.QName TOTBALANCE$6 = 
        new javax.xml.namespace.QName("", "TotBalance");
    private static final javax.xml.namespace.QName DISCHEQUENUM$8 = 
        new javax.xml.namespace.QName("", "DisChequeNum");
    private static final javax.xml.namespace.QName DISHONOUREDDT$10 = 
        new javax.xml.namespace.QName("", "DishonouredDt");
    
    
    /**
     * Gets the "ActiveLoans" element
     */
    public java.lang.String getActiveLoans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVELOANS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ActiveLoans" element
     */
    public org.apache.xmlbeans.XmlString xgetActiveLoans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVELOANS$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ActiveLoans" element
     */
    public boolean isSetActiveLoans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTIVELOANS$0) != 0;
        }
    }
    
    /**
     * Sets the "ActiveLoans" element
     */
    public void setActiveLoans(java.lang.String activeLoans)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTIVELOANS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTIVELOANS$0);
            }
            target.setStringValue(activeLoans);
        }
    }
    
    /**
     * Sets (as xml) the "ActiveLoans" element
     */
    public void xsetActiveLoans(org.apache.xmlbeans.XmlString activeLoans)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACTIVELOANS$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACTIVELOANS$0);
            }
            target.set(activeLoans);
        }
    }
    
    /**
     * Unsets the "ActiveLoans" element
     */
    public void unsetActiveLoans()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTIVELOANS$0, 0);
        }
    }
    
    /**
     * Gets the "MembersCount" element
     */
    public java.lang.String getMembersCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERSCOUNT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MembersCount" element
     */
    public org.apache.xmlbeans.XmlString xgetMembersCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MEMBERSCOUNT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "MembersCount" element
     */
    public boolean isSetMembersCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MEMBERSCOUNT$2) != 0;
        }
    }
    
    /**
     * Sets the "MembersCount" element
     */
    public void setMembersCount(java.lang.String membersCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MEMBERSCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MEMBERSCOUNT$2);
            }
            target.setStringValue(membersCount);
        }
    }
    
    /**
     * Sets (as xml) the "MembersCount" element
     */
    public void xsetMembersCount(org.apache.xmlbeans.XmlString membersCount)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MEMBERSCOUNT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MEMBERSCOUNT$2);
            }
            target.set(membersCount);
        }
    }
    
    /**
     * Unsets the "MembersCount" element
     */
    public void unsetMembersCount()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MEMBERSCOUNT$2, 0);
        }
    }
    
    /**
     * Gets the "TotLimits" element
     */
    public java.lang.String getTotLimits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTLIMITS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotLimits" element
     */
    public org.apache.xmlbeans.XmlString xgetTotLimits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOTLIMITS$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotLimits" element
     */
    public boolean isSetTotLimits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTLIMITS$4) != 0;
        }
    }
    
    /**
     * Sets the "TotLimits" element
     */
    public void setTotLimits(java.lang.String totLimits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTLIMITS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTLIMITS$4);
            }
            target.setStringValue(totLimits);
        }
    }
    
    /**
     * Sets (as xml) the "TotLimits" element
     */
    public void xsetTotLimits(org.apache.xmlbeans.XmlString totLimits)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOTLIMITS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TOTLIMITS$4);
            }
            target.set(totLimits);
        }
    }
    
    /**
     * Unsets the "TotLimits" element
     */
    public void unsetTotLimits()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTLIMITS$4, 0);
        }
    }
    
    /**
     * Gets the "TotBalance" element
     */
    public java.lang.String getTotBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTBALANCE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TotBalance" element
     */
    public org.apache.xmlbeans.XmlString xgetTotBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOTBALANCE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TotBalance" element
     */
    public boolean isSetTotBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTBALANCE$6) != 0;
        }
    }
    
    /**
     * Sets the "TotBalance" element
     */
    public void setTotBalance(java.lang.String totBalance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTBALANCE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTBALANCE$6);
            }
            target.setStringValue(totBalance);
        }
    }
    
    /**
     * Sets (as xml) the "TotBalance" element
     */
    public void xsetTotBalance(org.apache.xmlbeans.XmlString totBalance)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOTBALANCE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TOTBALANCE$6);
            }
            target.set(totBalance);
        }
    }
    
    /**
     * Unsets the "TotBalance" element
     */
    public void unsetTotBalance()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTBALANCE$6, 0);
        }
    }
    
    /**
     * Gets the "DisChequeNum" element
     */
    public java.lang.String getDisChequeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISCHEQUENUM$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DisChequeNum" element
     */
    public org.apache.xmlbeans.XmlString xgetDisChequeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISCHEQUENUM$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "DisChequeNum" element
     */
    public boolean isSetDisChequeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISCHEQUENUM$8) != 0;
        }
    }
    
    /**
     * Sets the "DisChequeNum" element
     */
    public void setDisChequeNum(java.lang.String disChequeNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISCHEQUENUM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISCHEQUENUM$8);
            }
            target.setStringValue(disChequeNum);
        }
    }
    
    /**
     * Sets (as xml) the "DisChequeNum" element
     */
    public void xsetDisChequeNum(org.apache.xmlbeans.XmlString disChequeNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISCHEQUENUM$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DISCHEQUENUM$8);
            }
            target.set(disChequeNum);
        }
    }
    
    /**
     * Unsets the "DisChequeNum" element
     */
    public void unsetDisChequeNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISCHEQUENUM$8, 0);
        }
    }
    
    /**
     * Gets the "DishonouredDt" element
     */
    public java.lang.String getDishonouredDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISHONOUREDDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DishonouredDt" element
     */
    public org.apache.xmlbeans.XmlString xgetDishonouredDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISHONOUREDDT$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "DishonouredDt" element
     */
    public boolean isSetDishonouredDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DISHONOUREDDT$10) != 0;
        }
    }
    
    /**
     * Sets the "DishonouredDt" element
     */
    public void setDishonouredDt(java.lang.String dishonouredDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DISHONOUREDDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DISHONOUREDDT$10);
            }
            target.setStringValue(dishonouredDt);
        }
    }
    
    /**
     * Sets (as xml) the "DishonouredDt" element
     */
    public void xsetDishonouredDt(org.apache.xmlbeans.XmlString dishonouredDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(DISHONOUREDDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(DISHONOUREDDT$10);
            }
            target.set(dishonouredDt);
        }
    }
    
    /**
     * Unsets the "DishonouredDt" element
     */
    public void unsetDishonouredDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DISHONOUREDDT$10, 0);
        }
    }
}
