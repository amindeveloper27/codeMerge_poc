/*
 * An XML document type.
 * Localname: getFromMQ
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetFromMQDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getFromMQ(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetFromMQDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFromMQDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetFromMQDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETFROMMQ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getFromMQ");
    
    
    /**
     * Gets the "getFromMQ" element
     */
    public org.tempuri.GetFromMQDocument.GetFromMQ getGetFromMQ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFromMQDocument.GetFromMQ target = null;
            target = (org.tempuri.GetFromMQDocument.GetFromMQ)get_store().find_element_user(GETFROMMQ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getFromMQ" element
     */
    public void setGetFromMQ(org.tempuri.GetFromMQDocument.GetFromMQ getFromMQ)
    {
        generatedSetterHelperImpl(getFromMQ, GETFROMMQ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getFromMQ" element
     */
    public org.tempuri.GetFromMQDocument.GetFromMQ addNewGetFromMQ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFromMQDocument.GetFromMQ target = null;
            target = (org.tempuri.GetFromMQDocument.GetFromMQ)get_store().add_element_user(GETFROMMQ$0);
            return target;
        }
    }
    /**
     * An XML getFromMQ(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetFromMQImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFromMQDocument.GetFromMQ
    {
        private static final long serialVersionUID = 1L;
        
        public GetFromMQImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName MSGIDENTIFIER$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "msgIdentifier");
        
        
        /**
         * Gets the "msgIdentifier" element
         */
        public java.lang.String getMsgIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGIDENTIFIER$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "msgIdentifier" element
         */
        public org.apache.xmlbeans.XmlString xgetMsgIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MSGIDENTIFIER$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "msgIdentifier" element
         */
        public boolean isSetMsgIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(MSGIDENTIFIER$0) != 0;
            }
        }
        
        /**
         * Sets the "msgIdentifier" element
         */
        public void setMsgIdentifier(java.lang.String msgIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MSGIDENTIFIER$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MSGIDENTIFIER$0);
                }
                target.setStringValue(msgIdentifier);
            }
        }
        
        /**
         * Sets (as xml) the "msgIdentifier" element
         */
        public void xsetMsgIdentifier(org.apache.xmlbeans.XmlString msgIdentifier)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MSGIDENTIFIER$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MSGIDENTIFIER$0);
                }
                target.set(msgIdentifier);
            }
        }
        
        /**
         * Unsets the "msgIdentifier" element
         */
        public void unsetMsgIdentifier()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(MSGIDENTIFIER$0, 0);
            }
        }
    }
}
