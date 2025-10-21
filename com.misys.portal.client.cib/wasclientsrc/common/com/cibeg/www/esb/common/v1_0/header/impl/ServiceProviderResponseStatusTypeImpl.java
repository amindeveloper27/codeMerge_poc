/*
 * XML Type:  ServiceProviderResponseStatusType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header.impl;
/**
 * An XML ServiceProviderResponseStatusType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public class ServiceProviderResponseStatusTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.common.v1_0.header.ServiceProviderResponseStatusType
{
    private static final long serialVersionUID = 1L;
    
    public ServiceProviderResponseStatusTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SVCPROVIDERID$0 = 
        new javax.xml.namespace.QName("", "SvcProviderId");
    private static final javax.xml.namespace.QName ERRORSTATUS$2 = 
        new javax.xml.namespace.QName("", "ErrorStatus");
    private static final javax.xml.namespace.QName ERRORMSG$4 = 
        new javax.xml.namespace.QName("", "ErrorMsg");
    
    
    /**
     * Gets the "SvcProviderId" element
     */
    public java.lang.String getSvcProviderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCPROVIDERID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SvcProviderId" element
     */
    public org.apache.xmlbeans.XmlString xgetSvcProviderId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVCPROVIDERID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "SvcProviderId" element
     */
    public void setSvcProviderId(java.lang.String svcProviderId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SVCPROVIDERID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SVCPROVIDERID$0);
            }
            target.setStringValue(svcProviderId);
        }
    }
    
    /**
     * Sets (as xml) the "SvcProviderId" element
     */
    public void xsetSvcProviderId(org.apache.xmlbeans.XmlString svcProviderId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SVCPROVIDERID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SVCPROVIDERID$0);
            }
            target.set(svcProviderId);
        }
    }
    
    /**
     * Gets the "ErrorStatus" element
     */
    public java.lang.String getErrorStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRORSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ErrorStatus" element
     */
    public org.apache.xmlbeans.XmlString xgetErrorStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ERRORSTATUS$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "ErrorStatus" element
     */
    public boolean isSetErrorStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ERRORSTATUS$2) != 0;
        }
    }
    
    /**
     * Sets the "ErrorStatus" element
     */
    public void setErrorStatus(java.lang.String errorStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRORSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ERRORSTATUS$2);
            }
            target.setStringValue(errorStatus);
        }
    }
    
    /**
     * Sets (as xml) the "ErrorStatus" element
     */
    public void xsetErrorStatus(org.apache.xmlbeans.XmlString errorStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ERRORSTATUS$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ERRORSTATUS$2);
            }
            target.set(errorStatus);
        }
    }
    
    /**
     * Unsets the "ErrorStatus" element
     */
    public void unsetErrorStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ERRORSTATUS$2, 0);
        }
    }
    
    /**
     * Gets the "ErrorMsg" element
     */
    public java.lang.String getErrorMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRORMSG$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ErrorMsg" element
     */
    public org.apache.xmlbeans.XmlString xgetErrorMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ERRORMSG$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "ErrorMsg" element
     */
    public boolean isSetErrorMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ERRORMSG$4) != 0;
        }
    }
    
    /**
     * Sets the "ErrorMsg" element
     */
    public void setErrorMsg(java.lang.String errorMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ERRORMSG$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ERRORMSG$4);
            }
            target.setStringValue(errorMsg);
        }
    }
    
    /**
     * Sets (as xml) the "ErrorMsg" element
     */
    public void xsetErrorMsg(org.apache.xmlbeans.XmlString errorMsg)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ERRORMSG$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ERRORMSG$4);
            }
            target.set(errorMsg);
        }
    }
    
    /**
     * Unsets the "ErrorMsg" element
     */
    public void unsetErrorMsg()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ERRORMSG$4, 0);
        }
    }
}
