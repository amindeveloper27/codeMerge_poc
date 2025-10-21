/*
 * XML Type:  NostroAcctInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML NostroAcctInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class NostroAcctInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctInfoType
{
    private static final long serialVersionUID = 1L;
    
    public NostroAcctInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACCTNUM$0 = 
        new javax.xml.namespace.QName("", "AcctNum");
    private static final javax.xml.namespace.QName ACCTTITLE$2 = 
        new javax.xml.namespace.QName("", "AcctTitle");
    
    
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
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
            return target;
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
    public void xsetAcctNum(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType)get_store().add_element_user(ACCTNUM$0);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Gets the "AcctTitle" element
     */
    public java.lang.String getAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctTitle" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(ACCTTITLE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctTitle" element
     */
    public boolean isSetAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTITLE$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctTitle" element
     */
    public void setAcctTitle(java.lang.String acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTTITLE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTTITLE$2);
            }
            target.setStringValue(acctTitle);
        }
    }
    
    /**
     * Sets (as xml) the "AcctTitle" element
     */
    public void xsetAcctTitle(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type acctTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().find_element_user(ACCTTITLE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type)get_store().add_element_user(ACCTTITLE$2);
            }
            target.set(acctTitle);
        }
    }
    
    /**
     * Unsets the "AcctTitle" element
     */
    public void unsetAcctTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTITLE$2, 0);
        }
    }
}
