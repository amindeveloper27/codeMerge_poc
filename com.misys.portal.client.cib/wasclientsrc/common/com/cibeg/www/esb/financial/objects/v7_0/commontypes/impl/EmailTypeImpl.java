/*
 * XML Type:  EmailType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.EmailType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML EmailType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class EmailTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.EmailType
{
    private static final long serialVersionUID = 1L;
    
    public EmailTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EMAILTYPE$0 = 
        new javax.xml.namespace.QName("", "EmailType");
    private static final javax.xml.namespace.QName EMAILADDR$2 = 
        new javax.xml.namespace.QName("", "EmailAddr");
    
    
    /**
     * Gets the "EmailType" element
     */
    public java.lang.String getEmailType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmailType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.EmailTypesEnumType xgetEmailType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.EmailTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.EmailTypesEnumType)get_store().find_element_user(EMAILTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "EmailType" element
     */
    public boolean isSetEmailType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EMAILTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "EmailType" element
     */
    public void setEmailType(java.lang.String emailType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAILTYPE$0);
            }
            target.setStringValue(emailType);
        }
    }
    
    /**
     * Sets (as xml) the "EmailType" element
     */
    public void xsetEmailType(com.cibeg.www.esb.common.v7_0.enums.EmailTypesEnumType emailType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.EmailTypesEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.EmailTypesEnumType)get_store().find_element_user(EMAILTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.EmailTypesEnumType)get_store().add_element_user(EMAILTYPE$0);
            }
            target.set(emailType);
        }
    }
    
    /**
     * Unsets the "EmailType" element
     */
    public void unsetEmailType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EMAILTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "EmailAddr" element
     */
    public java.lang.String getEmailAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDR$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "EmailAddr" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC128Type xgetEmailAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC128Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC128Type)get_store().find_element_user(EMAILADDR$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "EmailAddr" element
     */
    public void setEmailAddr(java.lang.String emailAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EMAILADDR$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EMAILADDR$2);
            }
            target.setStringValue(emailAddr);
        }
    }
    
    /**
     * Sets (as xml) the "EmailAddr" element
     */
    public void xsetEmailAddr(com.cibeg.www.esb.common.v7_0.simpletypes.NC128Type emailAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC128Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC128Type)get_store().find_element_user(EMAILADDR$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC128Type)get_store().add_element_user(EMAILADDR$2);
            }
            target.set(emailAddr);
        }
    }
}
