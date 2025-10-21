/*
 * XML Type:  NewType3
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML NewType3(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class NewType3Impl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.NewType3
{
    private static final long serialVersionUID = 1L;
    
    public NewType3Impl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCOUNTNUMBER$0 = 
        new javax.xml.namespace.QName("", "AccountNumber");
    private static final javax.xml.namespace.QName ACCOUNTTITLE$2 = 
        new javax.xml.namespace.QName("", "AccountTitle");
    private static final javax.xml.namespace.QName CURCODE$4 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName ACCOUNTTYPE$6 = 
        new javax.xml.namespace.QName("", "AccountType");
    private static final javax.xml.namespace.QName BRANCHNO$8 = 
        new javax.xml.namespace.QName("", "BranchNo");
    
    
    /**
     * Gets the "AccountNumber" element
     */
    public java.lang.String getAccountNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountNumber" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetAccountNumber()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AccountNumber" element
     */
    public void setAccountNumber(java.lang.String accountNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTNUMBER$0);
            }
            target.setStringValue(accountNumber);
        }
    }
    
    /**
     * Sets (as xml) the "AccountNumber" element
     */
    public void xsetAccountNumber(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType accountNumber)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().find_element_user(ACCOUNTNUMBER$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType)get_store().add_element_user(ACCOUNTNUMBER$0);
            }
            target.set(accountNumber);
        }
    }
    
    /**
     * Gets the "AccountTitle" element
     */
    public java.lang.String getAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountTitle" element
     */
    public org.apache.xmlbeans.XmlString xgetAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AccountTitle" element
     */
    public void setAccountTitle(java.lang.String accountTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTTITLE$2);
            }
            target.setStringValue(accountTitle);
        }
    }
    
    /**
     * Sets (as xml) the "AccountTitle" element
     */
    public void xsetAccountTitle(org.apache.xmlbeans.XmlString accountTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTITLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTTITLE$2);
            }
            target.set(accountTitle);
        }
    }
    
    /**
     * Gets the "CurCode" element
     */
    public java.lang.String getCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurCode" element
     */
    public org.apache.xmlbeans.XmlString xgetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURCODE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CurCode" element
     */
    public void setCurCode(java.lang.String curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURCODE$4);
            }
            target.setStringValue(curCode);
        }
    }
    
    /**
     * Sets (as xml) the "CurCode" element
     */
    public void xsetCurCode(org.apache.xmlbeans.XmlString curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURCODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURCODE$4);
            }
            target.set(curCode);
        }
    }
    
    /**
     * Gets the "AccountType" element
     */
    public java.lang.String getAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccountType" element
     */
    public org.apache.xmlbeans.XmlString xgetAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * Sets the "AccountType" element
     */
    public void setAccountType(java.lang.String accountType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCOUNTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCOUNTTYPE$6);
            }
            target.setStringValue(accountType);
        }
    }
    
    /**
     * Sets (as xml) the "AccountType" element
     */
    public void xsetAccountType(org.apache.xmlbeans.XmlString accountType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ACCOUNTTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ACCOUNTTYPE$6);
            }
            target.set(accountType);
        }
    }
    
    /**
     * Gets the "BranchNo" element
     */
    public java.lang.String getBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchNo" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$8, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BranchNo" element
     */
    public void setBranchNo(java.lang.String branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNO$8);
            }
            target.setStringValue(branchNo);
        }
    }
    
    /**
     * Sets (as xml) the "BranchNo" element
     */
    public void xsetBranchNo(org.apache.xmlbeans.XmlString branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHNO$8);
            }
            target.set(branchNo);
        }
    }
}
