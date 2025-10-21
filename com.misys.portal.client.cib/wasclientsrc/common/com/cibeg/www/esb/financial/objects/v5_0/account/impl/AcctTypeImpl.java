/*
 * XML Type:  AcctType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.AcctType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML AcctType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class AcctTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.AcctType
{
    private static final long serialVersionUID = 1L;
    
    public AcctTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTTYPEVALUE$0 = 
        new javax.xml.namespace.QName("", "AcctTypeValue");
    private static final javax.xml.namespace.QName ACCTTYPESOURCE$2 = 
        new javax.xml.namespace.QName("", "AcctTypeSource");
    
    
    /**
     * Gets the "AcctTypeValue" element
     */
    public java.lang.String getAcctTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPEVALUE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctTypeValue" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType xgetAcctTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPEVALUE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctTypeValue" element
     */
    public boolean isSetAcctTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTYPEVALUE$0) != 0;
        }
    }
    
    /**
     * Sets the "AcctTypeValue" element
     */
    public void setAcctTypeValue(java.lang.String acctTypeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPEVALUE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPEVALUE$0);
            }
            target.setStringValue(acctTypeValue);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTypeValue" element
     */
    public void xsetAcctTypeValue(com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType acctTypeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType)get_store().find_element_user(ACCTTYPEVALUE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType)get_store().add_element_user(ACCTTYPEVALUE$0);
            }
            target.set(acctTypeValue);
        }
    }
    
    /**
     * Unsets the "AcctTypeValue" element
     */
    public void unsetAcctTypeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTYPEVALUE$0, 0);
        }
    }
    
    /**
     * Gets the "AcctTypeSource" element
     */
    public java.lang.String getAcctTypeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPESOURCE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctTypeSource" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.AccountTypeSourceOpenEnumType xgetAcctTypeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTypeSourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeSourceOpenEnumType)get_store().find_element_user(ACCTTYPESOURCE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctTypeSource" element
     */
    public boolean isSetAcctTypeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTYPESOURCE$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctTypeSource" element
     */
    public void setAcctTypeSource(java.lang.String acctTypeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTYPESOURCE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTYPESOURCE$2);
            }
            target.setStringValue(acctTypeSource);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTypeSource" element
     */
    public void xsetAcctTypeSource(com.cibeg.www.esb.common.v5_0.enums.AccountTypeSourceOpenEnumType acctTypeSource)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.AccountTypeSourceOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeSourceOpenEnumType)get_store().find_element_user(ACCTTYPESOURCE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.AccountTypeSourceOpenEnumType)get_store().add_element_user(ACCTTYPESOURCE$2);
            }
            target.set(acctTypeSource);
        }
    }
    
    /**
     * Unsets the "AcctTypeSource" element
     */
    public void unsetAcctTypeSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTYPESOURCE$2, 0);
        }
    }
}
