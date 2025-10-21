/*
 * An XML document type.
 * Localname: otAmendfundTransferResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.OtAmendfundTransferResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one otAmendfundTransferResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class OtAmendfundTransferResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtAmendfundTransferResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public OtAmendfundTransferResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OTAMENDFUNDTRANSFERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "otAmendfundTransferResponse");
    
    
    /**
     * Gets the "otAmendfundTransferResponse" element
     */
    public org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse getOtAmendfundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse target = null;
            target = (org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse)get_store().find_element_user(OTAMENDFUNDTRANSFERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "otAmendfundTransferResponse" element
     */
    public void setOtAmendfundTransferResponse(org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse otAmendfundTransferResponse)
    {
        generatedSetterHelperImpl(otAmendfundTransferResponse, OTAMENDFUNDTRANSFERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "otAmendfundTransferResponse" element
     */
    public org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse addNewOtAmendfundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse target = null;
            target = (org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse)get_store().add_element_user(OTAMENDFUNDTRANSFERRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML otAmendfundTransferResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class OtAmendfundTransferResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtAmendfundTransferResponseDocument.OtAmendfundTransferResponse
    {
        private static final long serialVersionUID = 1L;
        
        public OtAmendfundTransferResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OTAMENDFUNDTRANSFERRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "otAmendfundTransferResult");
        
        
        /**
         * Gets the "otAmendfundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ getOtAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(OTAMENDFUNDTRANSFERRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "otAmendfundTransferResult" element
         */
        public boolean isSetOtAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(OTAMENDFUNDTRANSFERRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "otAmendfundTransferResult" element
         */
        public void setOtAmendfundTransferResult(org.tempuri.FundTransferOBJ otAmendfundTransferResult)
        {
            generatedSetterHelperImpl(otAmendfundTransferResult, OTAMENDFUNDTRANSFERRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "otAmendfundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ addNewOtAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(OTAMENDFUNDTRANSFERRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "otAmendfundTransferResult" element
         */
        public void unsetOtAmendfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(OTAMENDFUNDTRANSFERRESULT$0, 0);
            }
        }
    }
}
