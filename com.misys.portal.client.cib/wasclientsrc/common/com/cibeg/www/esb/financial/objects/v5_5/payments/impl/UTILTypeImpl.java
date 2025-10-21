/*
 * XML Type:  UTILType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.UTILType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments.impl;
/**
 * An XML UTILType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public class UTILTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.payments.UTILType
{
    private static final long serialVersionUID = 1L;
    
    public UTILTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UTILCOMPANY$0 = 
        new javax.xml.namespace.QName("", "UTIL_Company");
    private static final javax.xml.namespace.QName UTILACC$2 = 
        new javax.xml.namespace.QName("", "UTIL_Acc");
    
    
    /**
     * Gets the "UTIL_Company" element
     */
    public java.lang.String getUTILCompany()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILCOMPANY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "UTIL_Company" element
     */
    public org.apache.xmlbeans.XmlString xgetUTILCompany()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILCOMPANY$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "UTIL_Company" element
     */
    public boolean isSetUTILCompany()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UTILCOMPANY$0) != 0;
        }
    }
    
    /**
     * Sets the "UTIL_Company" element
     */
    public void setUTILCompany(java.lang.String utilCompany)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILCOMPANY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UTILCOMPANY$0);
            }
            target.setStringValue(utilCompany);
        }
    }
    
    /**
     * Sets (as xml) the "UTIL_Company" element
     */
    public void xsetUTILCompany(org.apache.xmlbeans.XmlString utilCompany)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILCOMPANY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(UTILCOMPANY$0);
            }
            target.set(utilCompany);
        }
    }
    
    /**
     * Unsets the "UTIL_Company" element
     */
    public void unsetUTILCompany()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UTILCOMPANY$0, 0);
        }
    }
    
    /**
     * Gets the "UTIL_Acc" element
     */
    public java.lang.String getUTILAcc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILACC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "UTIL_Acc" element
     */
    public org.apache.xmlbeans.XmlString xgetUTILAcc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILACC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "UTIL_Acc" element
     */
    public boolean isSetUTILAcc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UTILACC$2) != 0;
        }
    }
    
    /**
     * Sets the "UTIL_Acc" element
     */
    public void setUTILAcc(java.lang.String utilAcc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UTILACC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UTILACC$2);
            }
            target.setStringValue(utilAcc);
        }
    }
    
    /**
     * Sets (as xml) the "UTIL_Acc" element
     */
    public void xsetUTILAcc(org.apache.xmlbeans.XmlString utilAcc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(UTILACC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(UTILACC$2);
            }
            target.set(utilAcc);
        }
    }
    
    /**
     * Unsets the "UTIL_Acc" element
     */
    public void unsetUTILAcc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UTILACC$2, 0);
        }
    }
}
