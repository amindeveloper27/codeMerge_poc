/*
 * An XML document type.
 * Localname: getHoldListResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetHoldListResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one getHoldListResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class GetHoldListResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetHoldListResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public GetHoldListResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName GETHOLDLISTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "getHoldListResponse");
    
    
    /**
     * Gets the "getHoldListResponse" element
     */
    public org.tempuri.GetHoldListResponseDocument.GetHoldListResponse getGetHoldListResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetHoldListResponseDocument.GetHoldListResponse target = null;
            target = (org.tempuri.GetHoldListResponseDocument.GetHoldListResponse)get_store().find_element_user(GETHOLDLISTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "getHoldListResponse" element
     */
    public void setGetHoldListResponse(org.tempuri.GetHoldListResponseDocument.GetHoldListResponse getHoldListResponse)
    {
        generatedSetterHelperImpl(getHoldListResponse, GETHOLDLISTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "getHoldListResponse" element
     */
    public org.tempuri.GetHoldListResponseDocument.GetHoldListResponse addNewGetHoldListResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.GetHoldListResponseDocument.GetHoldListResponse target = null;
            target = (org.tempuri.GetHoldListResponseDocument.GetHoldListResponse)get_store().add_element_user(GETHOLDLISTRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML getHoldListResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class GetHoldListResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.GetHoldListResponseDocument.GetHoldListResponse
    {
        private static final long serialVersionUID = 1L;
        
        public GetHoldListResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName GETHOLDLISTRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "getHoldListResult");
        
        
        /**
         * Gets the "getHoldListResult" element
         */
        public org.tempuri.HoldRefList getGetHoldListResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.HoldRefList target = null;
                target = (org.tempuri.HoldRefList)get_store().find_element_user(GETHOLDLISTRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "getHoldListResult" element
         */
        public boolean isSetGetHoldListResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(GETHOLDLISTRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "getHoldListResult" element
         */
        public void setGetHoldListResult(org.tempuri.HoldRefList getHoldListResult)
        {
            generatedSetterHelperImpl(getHoldListResult, GETHOLDLISTRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "getHoldListResult" element
         */
        public org.tempuri.HoldRefList addNewGetHoldListResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.HoldRefList target = null;
                target = (org.tempuri.HoldRefList)get_store().add_element_user(GETHOLDLISTRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "getHoldListResult" element
         */
        public void unsetGetHoldListResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(GETHOLDLISTRESULT$0, 0);
            }
        }
    }
}
