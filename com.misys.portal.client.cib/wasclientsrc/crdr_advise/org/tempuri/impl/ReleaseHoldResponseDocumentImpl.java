/*
 * An XML document type.
 * Localname: releaseHoldResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.ReleaseHoldResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one releaseHoldResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class ReleaseHoldResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.ReleaseHoldResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ReleaseHoldResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RELEASEHOLDRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "releaseHoldResponse");
    
    
    /**
     * Gets the "releaseHoldResponse" element
     */
    public org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse getReleaseHoldResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse target = null;
            target = (org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse)get_store().find_element_user(RELEASEHOLDRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "releaseHoldResponse" element
     */
    public void setReleaseHoldResponse(org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse releaseHoldResponse)
    {
        generatedSetterHelperImpl(releaseHoldResponse, RELEASEHOLDRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "releaseHoldResponse" element
     */
    public org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse addNewReleaseHoldResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse target = null;
            target = (org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse)get_store().add_element_user(RELEASEHOLDRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML releaseHoldResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class ReleaseHoldResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.ReleaseHoldResponseDocument.ReleaseHoldResponse
    {
        private static final long serialVersionUID = 1L;
        
        public ReleaseHoldResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName RELEASEHOLDRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "releaseHoldResult");
        
        
        /**
         * Gets the "releaseHoldResult" element
         */
        public org.tempuri.ReleaseholdObj getReleaseHoldResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.ReleaseholdObj target = null;
                target = (org.tempuri.ReleaseholdObj)get_store().find_element_user(RELEASEHOLDRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "releaseHoldResult" element
         */
        public boolean isSetReleaseHoldResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RELEASEHOLDRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "releaseHoldResult" element
         */
        public void setReleaseHoldResult(org.tempuri.ReleaseholdObj releaseHoldResult)
        {
            generatedSetterHelperImpl(releaseHoldResult, RELEASEHOLDRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "releaseHoldResult" element
         */
        public org.tempuri.ReleaseholdObj addNewReleaseHoldResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.ReleaseholdObj target = null;
                target = (org.tempuri.ReleaseholdObj)get_store().add_element_user(RELEASEHOLDRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "releaseHoldResult" element
         */
        public void unsetReleaseHoldResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RELEASEHOLDRESULT$0, 0);
            }
        }
    }
}
