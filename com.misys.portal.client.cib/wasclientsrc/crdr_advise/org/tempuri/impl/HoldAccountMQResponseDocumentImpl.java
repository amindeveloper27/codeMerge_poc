/*
 * An XML document type.
 * Localname: holdAccountMQResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldAccountMQResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one holdAccountMQResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class HoldAccountMQResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldAccountMQResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public HoldAccountMQResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDACCOUNTMQRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "holdAccountMQResponse");
    
    
    /**
     * Gets the "holdAccountMQResponse" element
     */
    public org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse getHoldAccountMQResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse target = null;
            target = (org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse)get_store().find_element_user(HOLDACCOUNTMQRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "holdAccountMQResponse" element
     */
    public void setHoldAccountMQResponse(org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse holdAccountMQResponse)
    {
        generatedSetterHelperImpl(holdAccountMQResponse, HOLDACCOUNTMQRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "holdAccountMQResponse" element
     */
    public org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse addNewHoldAccountMQResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse target = null;
            target = (org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse)get_store().add_element_user(HOLDACCOUNTMQRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML holdAccountMQResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class HoldAccountMQResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldAccountMQResponseDocument.HoldAccountMQResponse
    {
        private static final long serialVersionUID = 1L;
        
        public HoldAccountMQResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName HOLDACCOUNTMQRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "holdAccountMQResult");
        
        
        /**
         * Gets the "holdAccountMQResult" element
         */
        public java.lang.String getHoldAccountMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDACCOUNTMQRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "holdAccountMQResult" element
         */
        public org.apache.xmlbeans.XmlString xgetHoldAccountMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOLDACCOUNTMQRESULT$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "holdAccountMQResult" element
         */
        public boolean isSetHoldAccountMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(HOLDACCOUNTMQRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "holdAccountMQResult" element
         */
        public void setHoldAccountMQResult(java.lang.String holdAccountMQResult)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(HOLDACCOUNTMQRESULT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(HOLDACCOUNTMQRESULT$0);
                }
                target.setStringValue(holdAccountMQResult);
            }
        }
        
        /**
         * Sets (as xml) the "holdAccountMQResult" element
         */
        public void xsetHoldAccountMQResult(org.apache.xmlbeans.XmlString holdAccountMQResult)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(HOLDACCOUNTMQRESULT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(HOLDACCOUNTMQRESULT$0);
                }
                target.set(holdAccountMQResult);
            }
        }
        
        /**
         * Unsets the "holdAccountMQResult" element
         */
        public void unsetHoldAccountMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(HOLDACCOUNTMQRESULT$0, 0);
            }
        }
    }
}
