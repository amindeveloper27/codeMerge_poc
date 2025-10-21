/*
 * XML Type:  MessageResponseDetailsType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header.impl;
/**
 * An XML MessageResponseDetailsType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public class MessageResponseDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public MessageResponseDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ASYNCRQUID$0 = 
        new javax.xml.namespace.QName("", "AsyncRqUID");
    private static final javax.xml.namespace.QName SVCIDENT$2 = 
        new javax.xml.namespace.QName("", "SvcIdent");
    private static final javax.xml.namespace.QName CONSUMERID$4 = 
        new javax.xml.namespace.QName("", "ConsumerId");
    private static final javax.xml.namespace.QName CONSUMERCHID$6 = 
        new javax.xml.namespace.QName("", "ConsumerChId");
    private static final javax.xml.namespace.QName CONTEXTRQHDR$8 = 
        new javax.xml.namespace.QName("", "ContextRqHdr");
    private static final javax.xml.namespace.QName RSSTATUS$10 = 
        new javax.xml.namespace.QName("", "RsStatus");
    
    
    /**
     * Gets the "AsyncRqUID" element
     */
    public java.lang.String getAsyncRqUID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASYNCRQUID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AsyncRqUID" element
     */
    public org.apache.xmlbeans.XmlString xgetAsyncRqUID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASYNCRQUID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "AsyncRqUID" element
     */
    public boolean isSetAsyncRqUID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ASYNCRQUID$0) != 0;
        }
    }
    
    /**
     * Sets the "AsyncRqUID" element
     */
    public void setAsyncRqUID(java.lang.String asyncRqUID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ASYNCRQUID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ASYNCRQUID$0);
            }
            target.setStringValue(asyncRqUID);
        }
    }
    
    /**
     * Sets (as xml) the "AsyncRqUID" element
     */
    public void xsetAsyncRqUID(org.apache.xmlbeans.XmlString asyncRqUID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ASYNCRQUID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ASYNCRQUID$0);
            }
            target.set(asyncRqUID);
        }
    }
    
    /**
     * Unsets the "AsyncRqUID" element
     */
    public void unsetAsyncRqUID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ASYNCRQUID$0, 0);
        }
    }
    
    /**
     * Gets the "SvcIdent" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ServiceIdentType getSvcIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ServiceIdentType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ServiceIdentType)get_store().find_element_user(SVCIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "SvcIdent" element
     */
    public void setSvcIdent(com.cibeg.www.esb.common.v1_0.header.ServiceIdentType svcIdent)
    {
        generatedSetterHelperImpl(svcIdent, SVCIDENT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "SvcIdent" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ServiceIdentType addNewSvcIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ServiceIdentType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ServiceIdentType)get_store().add_element_user(SVCIDENT$2);
            return target;
        }
    }
    
    /**
     * Gets the "ConsumerId" element
     */
    public java.lang.String getConsumerId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSUMERID$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConsumerId" element
     */
    public org.apache.xmlbeans.XmlString xgetConsumerId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONSUMERID$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ConsumerId" element
     */
    public void setConsumerId(java.lang.String consumerId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSUMERID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONSUMERID$4);
            }
            target.setStringValue(consumerId);
        }
    }
    
    /**
     * Sets (as xml) the "ConsumerId" element
     */
    public void xsetConsumerId(org.apache.xmlbeans.XmlString consumerId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONSUMERID$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONSUMERID$4);
            }
            target.set(consumerId);
        }
    }
    
    /**
     * Gets the "ConsumerChId" element
     */
    public java.lang.String getConsumerChId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSUMERCHID$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ConsumerChId" element
     */
    public org.apache.xmlbeans.XmlString xgetConsumerChId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONSUMERCHID$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ConsumerChId" element
     */
    public boolean isSetConsumerChId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONSUMERCHID$6) != 0;
        }
    }
    
    /**
     * Sets the "ConsumerChId" element
     */
    public void setConsumerChId(java.lang.String consumerChId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONSUMERCHID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONSUMERCHID$6);
            }
            target.setStringValue(consumerChId);
        }
    }
    
    /**
     * Sets (as xml) the "ConsumerChId" element
     */
    public void xsetConsumerChId(org.apache.xmlbeans.XmlString consumerChId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONSUMERCHID$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONSUMERCHID$6);
            }
            target.set(consumerChId);
        }
    }
    
    /**
     * Unsets the "ConsumerChId" element
     */
    public void unsetConsumerChId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONSUMERCHID$6, 0);
        }
    }
    
    /**
     * Gets the "ContextRqHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType getContextRqHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType)get_store().find_element_user(CONTEXTRQHDR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ContextRqHdr" element
     */
    public void setContextRqHdr(com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType contextRqHdr)
    {
        generatedSetterHelperImpl(contextRqHdr, CONTEXTRQHDR$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ContextRqHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType addNewContextRqHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType)get_store().add_element_user(CONTEXTRQHDR$8);
            return target;
        }
    }
    
    /**
     * Gets the "RsStatus" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ResponseStatusType getRsStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ResponseStatusType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ResponseStatusType)get_store().find_element_user(RSSTATUS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RsStatus" element
     */
    public void setRsStatus(com.cibeg.www.esb.common.v1_0.header.ResponseStatusType rsStatus)
    {
        generatedSetterHelperImpl(rsStatus, RSSTATUS$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RsStatus" element
     */
    public com.cibeg.www.esb.common.v1_0.header.ResponseStatusType addNewRsStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.ResponseStatusType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.ResponseStatusType)get_store().add_element_user(RSSTATUS$10);
            return target;
        }
    }
}
