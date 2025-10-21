/*
 * An XML document type.
 * Localname: AmendfundTransferResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.AmendfundTransferResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one AmendfundTransferResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class AmendfundTransferResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AmendfundTransferResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public AmendfundTransferResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMENDFUNDTRANSFERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "AmendfundTransferResponse");
    
    
    /**
     * Gets the "AmendfundTransferResponse" element
     */
    public org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse getAmendfundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse target = null;
            target = (org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse)get_store().find_element_user(AMENDFUNDTRANSFERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AmendfundTransferResponse" element
     */
    public void setAmendfundTransferResponse(org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse amendfundTransferResponse)
    {
        generatedSetterHelperImpl(amendfundTransferResponse, AMENDFUNDTRANSFERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AmendfundTransferResponse" element
     */
    public org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse addNewAmendfundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse target = null;
            target = (org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse)get_store().add_element_user(AMENDFUNDTRANSFERRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML AmendfundTransferResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class AmendfundTransferResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AmendfundTransferResponseDocument.AmendfundTransferResponse
    {
        private static final long serialVersionUID = 1L;
        
        public AmendfundTransferResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName AMENDFUNDTRANSFERRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AmendfundTransferResult");
        
        
        /**
         * Gets the "AmendfundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ getAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(AMENDFUNDTRANSFERRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "AmendfundTransferResult" element
         */
        public boolean isSetAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(AMENDFUNDTRANSFERRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "AmendfundTransferResult" element
         */
        public void setAmendfundTransferResult(org.tempuri.FundTransferOBJ amendfundTransferResult)
        {
            generatedSetterHelperImpl(amendfundTransferResult, AMENDFUNDTRANSFERRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "AmendfundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ addNewAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(AMENDFUNDTRANSFERRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "AmendfundTransferResult" element
         */
        public void unsetAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(AMENDFUNDTRANSFERRESULT$0, 0);
            }
        }
    }
}
