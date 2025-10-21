/*
 * An XML document type.
 * Localname: getFromMQResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetFromMQResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getFromMQResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetFromMQResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFromMQResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetFromMQResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETFROMMQRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getFromMQResponse");
    
    
    /**
     * Gets the "getFromMQResponse" element
     */
    public org.tempuri.GetFromMQResponseDocument.GetFromMQResponse getGetFromMQResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFromMQResponseDocument.GetFromMQResponse target = null;
            target = (org.tempuri.GetFromMQResponseDocument.GetFromMQResponse)get_store().find_element_user(GETFROMMQRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getFromMQResponse" element
     */
    public void setGetFromMQResponse(org.tempuri.GetFromMQResponseDocument.GetFromMQResponse getFromMQResponse)
    {
        generatedSetterHelperImpl(getFromMQResponse, GETFROMMQRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getFromMQResponse" element
     */
    public org.tempuri.GetFromMQResponseDocument.GetFromMQResponse addNewGetFromMQResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetFromMQResponseDocument.GetFromMQResponse target = null;
            target = (org.tempuri.GetFromMQResponseDocument.GetFromMQResponse)get_store().add_element_user(GETFROMMQRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML getFromMQResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetFromMQResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetFromMQResponseDocument.GetFromMQResponse
    {
        private static final long serialVersionUID = 1L;
        
        public GetFromMQResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName GETFROMMQRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "getFromMQResult");
        
        
        /**
         * Gets the "getFromMQResult" element
         */
        public java.lang.String getGetFromMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETFROMMQRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "getFromMQResult" element
         */
        public org.apache.xmlbeans.XmlString xgetGetFromMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GETFROMMQRESULT$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "getFromMQResult" element
         */
        public boolean isSetGetFromMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GETFROMMQRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "getFromMQResult" element
         */
        public void setGetFromMQResult(java.lang.String getFromMQResult)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETFROMMQRESULT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GETFROMMQRESULT$0);
                }
                target.setStringValue(getFromMQResult);
            }
        }
        
        /**
         * Sets (as xml) the "getFromMQResult" element
         */
        public void xsetGetFromMQResult(org.apache.xmlbeans.XmlString getFromMQResult)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GETFROMMQRESULT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GETFROMMQRESULT$0);
                }
                target.set(getFromMQResult);
            }
        }
        
        /**
         * Unsets the "getFromMQResult" element
         */
        public void unsetGetFromMQResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GETFROMMQRESULT$0, 0);
            }
        }
    }
}
