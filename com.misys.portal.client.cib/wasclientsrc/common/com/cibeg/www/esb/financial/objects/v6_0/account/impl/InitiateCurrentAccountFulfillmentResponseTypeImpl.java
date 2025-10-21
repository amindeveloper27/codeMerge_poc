/*
 * XML Type:  InitiateCurrentAccountFulfillmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.InitiateCurrentAccountFulfillmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML InitiateCurrentAccountFulfillmentResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class InitiateCurrentAccountFulfillmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.InitiateCurrentAccountFulfillmentResponseType
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCurrentAccountFulfillmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "AcctNum");
    private static final javax.xml.namespace.QName ALTERNATEACCOUTNUM$2 = 
        new javax.xml.namespace.QName("", "AlternateAccoutNum");
    
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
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
            return get_store().count_elements(ACCTNUM$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(ACCTNUM$0);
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
            get_store().remove_element(ACCTNUM$0, 0);
        }
    }
    
    /**
     * Gets the "AlternateAccoutNum" element
     */
    public java.lang.String getAlternateAccoutNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTERNATEACCOUTNUM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AlternateAccoutNum" element
     */
    public org.apache.xmlbeans.XmlString xgetAlternateAccoutNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ALTERNATEACCOUTNUM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AlternateAccoutNum" element
     */
    public boolean isSetAlternateAccoutNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ALTERNATEACCOUTNUM$2) != 0;
        }
    }
    
    /**
     * Sets the "AlternateAccoutNum" element
     */
    public void setAlternateAccoutNum(java.lang.String alternateAccoutNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTERNATEACCOUTNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ALTERNATEACCOUTNUM$2);
            }
            target.setStringValue(alternateAccoutNum);
        }
    }
    
    /**
     * Sets (as xml) the "AlternateAccoutNum" element
     */
    public void xsetAlternateAccoutNum(org.apache.xmlbeans.XmlString alternateAccoutNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ALTERNATEACCOUTNUM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ALTERNATEACCOUTNUM$2);
            }
            target.set(alternateAccoutNum);
        }
    }
    
    /**
     * Unsets the "AlternateAccoutNum" element
     */
    public void unsetAlternateAccoutNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ALTERNATEACCOUTNUM$2, 0);
        }
    }
}
