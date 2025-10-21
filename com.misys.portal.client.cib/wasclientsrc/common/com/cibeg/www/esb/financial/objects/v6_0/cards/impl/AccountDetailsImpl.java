/*
 * XML Type:  AccountDetails
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.AccountDetails
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards.impl;
/**
 * An XML AccountDetails(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public class AccountDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.cards.AccountDetails
{
    private static final long serialVersionUID = 1L;
    
    public AccountDetailsImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCOUNTNUMBER$0 = 
        new javax.xml.namespace.QName("", "AccountNumber");
    private static final javax.xml.namespace.QName ACCOUNTTITLE$2 = 
        new javax.xml.namespace.QName("", "AccountTitle");
    private static final javax.xml.namespace.QName RELATEDSTATUS$4 = 
        new javax.xml.namespace.QName("", "RelatedStatus");
    private static final javax.xml.namespace.QName CURCODE$6 = 
        new javax.xml.namespace.QName("", "CurCode");
    private static final javax.xml.namespace.QName ACCOUNTTYPE$8 = 
        new javax.xml.namespace.QName("", "AccountType");
    
    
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
     * True if has "AccountTitle" element
     */
    public boolean isSetAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTTITLE$2) != 0;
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
     * Unsets the "AccountTitle" element
     */
    public void unsetAccountTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTTITLE$2, 0);
        }
    }
    
    /**
     * Gets the "RelatedStatus" element
     */
    public java.lang.String getRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDSTATUS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RelatedStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RELATEDSTATUS$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RelatedStatus" element
     */
    public boolean isSetRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATEDSTATUS$4) != 0;
        }
    }
    
    /**
     * Sets the "RelatedStatus" element
     */
    public void setRelatedStatus(java.lang.String relatedStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDSTATUS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDSTATUS$4);
            }
            target.setStringValue(relatedStatus);
        }
    }
    
    /**
     * Sets (as xml) the "RelatedStatus" element
     */
    public void xsetRelatedStatus(org.apache.xmlbeans.XmlString relatedStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RELATEDSTATUS$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RELATEDSTATUS$4);
            }
            target.set(relatedStatus);
        }
    }
    
    /**
     * Unsets the "RelatedStatus" element
     */
    public void unsetRelatedStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATEDSTATUS$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$6, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType xgetCurCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODE$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURCODE$6);
            }
            target.setStringValue(curCode);
        }
    }
    
    /**
     * Sets (as xml) the "CurCode" element
     */
    public void xsetCurCode(com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType curCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().find_element_user(CURCODE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType)get_store().add_element_user(CURCODE$6);
            }
            target.set(curCode);
        }
    }
    
    /**
     * Gets the "AccountType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType1 getAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType1 target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.NewType1)get_store().find_element_user(ACCOUNTTYPE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AccountType" element
     */
    public boolean isSetAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCOUNTTYPE$8) != 0;
        }
    }
    
    /**
     * Sets the "AccountType" element
     */
    public void setAccountType(com.cibeg.www.esb.financial.objects.v6_0.cards.NewType1 accountType)
    {
        generatedSetterHelperImpl(accountType, ACCOUNTTYPE$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AccountType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.NewType1 addNewAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.NewType1 target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.NewType1)get_store().add_element_user(ACCOUNTTYPE$8);
            return target;
        }
    }
    
    /**
     * Unsets the "AccountType" element
     */
    public void unsetAccountType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCOUNTTYPE$8, 0);
        }
    }
}
