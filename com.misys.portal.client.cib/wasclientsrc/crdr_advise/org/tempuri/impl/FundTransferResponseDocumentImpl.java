/*
 * An XML document type.
 * Localname: fundTransferResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.FundTransferResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one fundTransferResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class FundTransferResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.FundTransferResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public FundTransferResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDTRANSFERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "fundTransferResponse");
    
    
    /**
     * Gets the "fundTransferResponse" element
     */
    public org.tempuri.FundTransferResponseDocument.FundTransferResponse getFundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferResponseDocument.FundTransferResponse target = null;
            target = (org.tempuri.FundTransferResponseDocument.FundTransferResponse)get_store().find_element_user(FUNDTRANSFERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "fundTransferResponse" element
     */
    public void setFundTransferResponse(org.tempuri.FundTransferResponseDocument.FundTransferResponse fundTransferResponse)
    {
        generatedSetterHelperImpl(fundTransferResponse, FUNDTRANSFERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "fundTransferResponse" element
     */
    public org.tempuri.FundTransferResponseDocument.FundTransferResponse addNewFundTransferResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferResponseDocument.FundTransferResponse target = null;
            target = (org.tempuri.FundTransferResponseDocument.FundTransferResponse)get_store().add_element_user(FUNDTRANSFERRESPONSE$0);
            return target;
        }
    }
    /**
     * An XML fundTransferResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class FundTransferResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.FundTransferResponseDocument.FundTransferResponse
    {
        private static final long serialVersionUID = 1L;
        
        public FundTransferResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName FUNDTRANSFERRESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "fundTransferResult");
        
        
        /**
         * Gets the "fundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ getFundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(FUNDTRANSFERRESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "fundTransferResult" element
         */
        public boolean isSetFundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FUNDTRANSFERRESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "fundTransferResult" element
         */
        public void setFundTransferResult(org.tempuri.FundTransferOBJ fundTransferResult)
        {
            generatedSetterHelperImpl(fundTransferResult, FUNDTRANSFERRESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "fundTransferResult" element
         */
        public org.tempuri.FundTransferOBJ addNewFundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(FUNDTRANSFERRESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "fundTransferResult" element
         */
        public void unsetFundTransferResult()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FUNDTRANSFERRESULT$0, 0);
            }
        }
    }
}
