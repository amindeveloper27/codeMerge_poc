/*
 * An XML document type.
 * Localname: otfundTransferResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.OtfundTransferResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one otfundTransferResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class OtfundTransferResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtfundTransferResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public OtfundTransferResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OTFUNDTRANSFERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "otfundTransferResponse");
    
    
    /**
     * Gets the "otfundTransferResponse" element
     */
    public org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse getOtfundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse target = null;
            target = (org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse)get_store().find_element_user(OTFUNDTRANSFERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "otfundTransferResponse" element
     */
    public void setOtfundTransferResponse(org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse otfundTransferResponse)
    {
        generatedSetterHelperImpl(otfundTransferResponse, OTFUNDTRANSFERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "otfundTransferResponse" element
     */
    public org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse addNewOtfundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse target = null;
            target = (org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse)get_store().add_element_user(OTFUNDTRANSFERRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML otfundTransferResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class OtfundTransferResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtfundTransferResponseDocument.OtfundTransferResponse
    {
        private static final long serialVersionUID = 1L;
        
        public OtfundTransferResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OTFUNDTRANSFERRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "otfundTransferResult");
        
        
        /**
         * Gets the "otfundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ getOtfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(OTFUNDTRANSFERRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "otfundTransferResult" element
         */
        public boolean isSetOtfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(OTFUNDTRANSFERRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "otfundTransferResult" element
         */
        public void setOtfundTransferResult(org.tempuri.FundTransferOBJ otfundTransferResult)
        {
            generatedSetterHelperImpl(otfundTransferResult, OTFUNDTRANSFERRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "otfundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ addNewOtfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(OTFUNDTRANSFERRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "otfundTransferResult" element
         */
        public void unsetOtfundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(OTFUNDTRANSFERRESULT$0, 0);
            }
        }
    }
}
