/*
 * An XML document type.
 * Localname: holdAccountResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldAccountResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one holdAccountResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class HoldAccountResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldAccountResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public HoldAccountResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName HOLDACCOUNTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "holdAccountResponse");
    
    
    /**
     * Gets the "holdAccountResponse" element
     */
    public org.tempuri.HoldAccountResponseDocument.HoldAccountResponse getHoldAccountResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldAccountResponseDocument.HoldAccountResponse target = null;
            target = (org.tempuri.HoldAccountResponseDocument.HoldAccountResponse)get_store().find_element_user(HOLDACCOUNTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "holdAccountResponse" element
     */
    public void setHoldAccountResponse(org.tempuri.HoldAccountResponseDocument.HoldAccountResponse holdAccountResponse)
    {
        generatedSetterHelperImpl(holdAccountResponse, HOLDACCOUNTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "holdAccountResponse" element
     */
    public org.tempuri.HoldAccountResponseDocument.HoldAccountResponse addNewHoldAccountResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.HoldAccountResponseDocument.HoldAccountResponse target = null;
            target = (org.tempuri.HoldAccountResponseDocument.HoldAccountResponse)get_store().add_element_user(HOLDACCOUNTRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML holdAccountResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class HoldAccountResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.HoldAccountResponseDocument.HoldAccountResponse
    {
        private static final long serialVersionUID = 1L;
        
        public HoldAccountResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName HOLDACCOUNTRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "holdAccountResult");
        
        
        /**
         * Gets the "holdAccountResult" element
         */
        public org.tempuri.HoldObj getHoldAccountResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.HoldObj target = null;
                target = (org.tempuri.HoldObj)get_store().find_element_user(HOLDACCOUNTRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "holdAccountResult" element
         */
        public boolean isSetHoldAccountResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(HOLDACCOUNTRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "holdAccountResult" element
         */
        public void setHoldAccountResult(org.tempuri.HoldObj holdAccountResult)
        {
            generatedSetterHelperImpl(holdAccountResult, HOLDACCOUNTRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "holdAccountResult" element
         */
        public org.tempuri.HoldObj addNewHoldAccountResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.HoldObj target = null;
                target = (org.tempuri.HoldObj)get_store().add_element_user(HOLDACCOUNTRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "holdAccountResult" element
         */
        public void unsetHoldAccountResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(HOLDACCOUNTRESULT$0, 0);
            }
        }
    }
}
