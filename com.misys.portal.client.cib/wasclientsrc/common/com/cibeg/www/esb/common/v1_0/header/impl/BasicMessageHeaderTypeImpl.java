/*
 * XML Type:  BasicMessageHeaderType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header.impl;
/**
 * An XML BasicMessageHeaderType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public class BasicMessageHeaderTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType
{
    private static final long serialVersionUID = 1L;
    
    public BasicMessageHeaderTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RQUID$0 = 
        new javax.xml.namespace.QName("", "RqUID");
    private static final javax.xml.namespace.QName RQDTTM$2 = 
        new javax.xml.namespace.QName("", "RqDtTm");
    private static final javax.xml.namespace.QName RSDTTM$4 = 
        new javax.xml.namespace.QName("", "RsDtTm");
    private static final javax.xml.namespace.QName MSGRQHDR$6 = 
        new javax.xml.namespace.QName("", "MsgRqHdr");
    private static final javax.xml.namespace.QName MSGRSHDR$8 = 
        new javax.xml.namespace.QName("", "MsgRsHdr");
    
    
    /**
     * Gets the "RqUID" element
     */
    public java.lang.String getRqUID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RQUID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RqUID" element
     */
    public org.apache.xmlbeans.XmlString xgetRqUID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RQUID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RqUID" element
     */
    public void setRqUID(java.lang.String rqUID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RQUID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RQUID$0);
            }
            target.setStringValue(rqUID);
        }
    }
    
    /**
     * Sets (as xml) the "RqUID" element
     */
    public void xsetRqUID(org.apache.xmlbeans.XmlString rqUID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RQUID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RQUID$0);
            }
            target.set(rqUID);
        }
    }
    
    /**
     * Gets the "RqDtTm" element
     */
    public java.util.Calendar getRqDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RQDTTM$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "RqDtTm" element
     */
    public org.apache.xmlbeans.XmlDateTime xgetRqDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(RQDTTM$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RqDtTm" element
     */
    public boolean isSetRqDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RQDTTM$2) != 0;
        }
    }
    
    /**
     * Sets the "RqDtTm" element
     */
    public void setRqDtTm(java.util.Calendar rqDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RQDTTM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RQDTTM$2);
            }
            target.setCalendarValue(rqDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "RqDtTm" element
     */
    public void xsetRqDtTm(org.apache.xmlbeans.XmlDateTime rqDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(RQDTTM$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDateTime)get_store().add_element_user(RQDTTM$2);
            }
            target.set(rqDtTm);
        }
    }
    
    /**
     * Unsets the "RqDtTm" element
     */
    public void unsetRqDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RQDTTM$2, 0);
        }
    }
    
    /**
     * Gets the "RsDtTm" element
     */
    public java.util.Calendar getRsDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RSDTTM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "RsDtTm" element
     */
    public org.apache.xmlbeans.XmlDateTime xgetRsDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(RSDTTM$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RsDtTm" element
     */
    public boolean isSetRsDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RSDTTM$4) != 0;
        }
    }
    
    /**
     * Sets the "RsDtTm" element
     */
    public void setRsDtTm(java.util.Calendar rsDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RSDTTM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RSDTTM$4);
            }
            target.setCalendarValue(rsDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "RsDtTm" element
     */
    public void xsetRsDtTm(org.apache.xmlbeans.XmlDateTime rsDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDateTime target = null;
            target = (org.apache.xmlbeans.XmlDateTime)get_store().find_element_user(RSDTTM$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDateTime)get_store().add_element_user(RSDTTM$4);
            }
            target.set(rsDtTm);
        }
    }
    
    /**
     * Unsets the "RsDtTm" element
     */
    public void unsetRsDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RSDTTM$4, 0);
        }
    }
    
    /**
     * Gets the "MsgRqHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType getMsgRqHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType)get_store().find_element_user(MSGRQHDR$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgRqHdr" element
     */
    public boolean isSetMsgRqHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGRQHDR$6) != 0;
        }
    }
    
    /**
     * Sets the "MsgRqHdr" element
     */
    public void setMsgRqHdr(com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType msgRqHdr)
    {
        generatedSetterHelperImpl(msgRqHdr, MSGRQHDR$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MsgRqHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType addNewMsgRqHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType)get_store().add_element_user(MSGRQHDR$6);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgRqHdr" element
     */
    public void unsetMsgRqHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGRQHDR$6, 0);
        }
    }
    
    /**
     * Gets the "MsgRsHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType getMsgRsHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType)get_store().find_element_user(MSGRSHDR$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MsgRsHdr" element
     */
    public boolean isSetMsgRsHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MSGRSHDR$8) != 0;
        }
    }
    
    /**
     * Sets the "MsgRsHdr" element
     */
    public void setMsgRsHdr(com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType msgRsHdr)
    {
        generatedSetterHelperImpl(msgRsHdr, MSGRSHDR$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MsgRsHdr" element
     */
    public com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType addNewMsgRsHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType target = null;
            target = (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType)get_store().add_element_user(MSGRSHDR$8);
            return target;
        }
    }
    
    /**
     * Unsets the "MsgRsHdr" element
     */
    public void unsetMsgRsHdr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MSGRSHDR$8, 0);
        }
    }
}
