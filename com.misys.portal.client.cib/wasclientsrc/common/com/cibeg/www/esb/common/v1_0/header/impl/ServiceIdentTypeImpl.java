/*
 * XML Type:  ServiceIdentType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.ServiceIdentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header.impl;
/**
 * An XML ServiceIdentType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public class ServiceIdentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.common.v1_0.header.ServiceIdentType
{
    private static final long serialVersionUID = 1L;
    
    public ServiceIdentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SVCPROVIDERNAME$0 = 
        new javax.xml.namespace.QName("", "SvcProviderName");
    private static final javax.xml.namespace.QName SVCNAME$2 = 
        new javax.xml.namespace.QName("", "SvcName");
    
    
    /**
     * Gets the "SvcProviderName" element
     */
    public java.lang.String getSvcProviderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCPROVIDERNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SvcProviderName" element
     */
    public org.apache.xmlbeans.XmlString xgetSvcProviderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVCPROVIDERNAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "SvcProviderName" element
     */
    public boolean isSetSvcProviderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SVCPROVIDERNAME$0) != 0;
        }
    }
    
    /**
     * Sets the "SvcProviderName" element
     */
    public void setSvcProviderName(java.lang.String svcProviderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCPROVIDERNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SVCPROVIDERNAME$0);
            }
            target.setStringValue(svcProviderName);
        }
    }
    
    /**
     * Sets (as xml) the "SvcProviderName" element
     */
    public void xsetSvcProviderName(org.apache.xmlbeans.XmlString svcProviderName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVCPROVIDERNAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SVCPROVIDERNAME$0);
            }
            target.set(svcProviderName);
        }
    }
    
    /**
     * Unsets the "SvcProviderName" element
     */
    public void unsetSvcProviderName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SVCPROVIDERNAME$0, 0);
        }
    }
    
    /**
     * Gets the "SvcName" element
     */
    public java.lang.String getSvcName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCNAME$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SvcName" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName xgetSvcName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName)get_store().find_element_user(SVCNAME$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SvcName" element
     */
    public void setSvcName(java.lang.String svcName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCNAME$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SVCNAME$2);
            }
            target.setStringValue(svcName);
        }
    }
    
    /**
     * Sets (as xml) the "SvcName" element
     */
    public void xsetSvcName(com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName svcName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName)get_store().find_element_user(SVCNAME$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName)get_store().add_element_user(SVCNAME$2);
            }
            target.set(svcName);
        }
    }
    /**
     * An XML SvcName(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v1_0.header.ServiceIdentType$SvcName.
     */
    public static class SvcNameImpl extends org.apache.xmlbeans.impl.values.JavaStringHolderEx implements com.cibeg.www.esb.common.v1_0.header.ServiceIdentType.SvcName
    {
        private static final long serialVersionUID = 1L;
        
        public SvcNameImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected SvcNameImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
