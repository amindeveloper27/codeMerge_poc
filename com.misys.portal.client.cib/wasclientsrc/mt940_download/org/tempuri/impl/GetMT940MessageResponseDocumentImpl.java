/*
 * An XML document type.
 * Localname: GetMT940MessageResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetMT940MessageResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one GetMT940MessageResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetMT940MessageResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetMT940MessageResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetMT940MessageResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETMT940MESSAGERESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "GetMT940MessageResponse");
    
    
    /**
     * Gets the "GetMT940MessageResponse" element
     */
    public org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse getGetMT940MessageResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse target = null;
            target = (org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse)get_store().find_element_user(GETMT940MESSAGERESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "GetMT940MessageResponse" element
     */
    public void setGetMT940MessageResponse(org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse getMT940MessageResponse)
    {
        generatedSetterHelperImpl(getMT940MessageResponse, GETMT940MESSAGERESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "GetMT940MessageResponse" element
     */
    public org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse addNewGetMT940MessageResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse target = null;
            target = (org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse)get_store().add_element_user(GETMT940MESSAGERESPONSE$0);
            return target;
        }
    }
    /**
     * An XML GetMT940MessageResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetMT940MessageResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetMT940MessageResponseDocument.GetMT940MessageResponse
    {
        private static final long serialVersionUID = 1L;
        
        public GetMT940MessageResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName GETMT940MESSAGERESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "GetMT940MessageResult");
        
        
        /**
         * Gets the "GetMT940MessageResult" element
         */
        public java.lang.String getGetMT940MessageResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETMT940MESSAGERESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "GetMT940MessageResult" element
         */
        public org.apache.xmlbeans.XmlString xgetGetMT940MessageResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GETMT940MESSAGERESULT$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "GetMT940MessageResult" element
         */
        public boolean isSetGetMT940MessageResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GETMT940MESSAGERESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "GetMT940MessageResult" element
         */
        public void setGetMT940MessageResult(java.lang.String getMT940MessageResult)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GETMT940MESSAGERESULT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GETMT940MESSAGERESULT$0);
                }
                target.setStringValue(getMT940MessageResult);
            }
        }
        
        /**
         * Sets (as xml) the "GetMT940MessageResult" element
         */
        public void xsetGetMT940MessageResult(org.apache.xmlbeans.XmlString getMT940MessageResult)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(GETMT940MESSAGERESULT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(GETMT940MESSAGERESULT$0);
                }
                target.set(getMT940MessageResult);
            }
        }
        
        /**
         * Unsets the "GetMT940MessageResult" element
         */
        public void unsetGetMT940MessageResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GETMT940MESSAGERESULT$0, 0);
            }
        }
    }
}
