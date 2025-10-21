/*
 * An XML document type.
 * Localname: AmendfundTransferMT202210Response
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.AmendfundTransferMT202210ResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one AmendfundTransferMT202210Response(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class AmendfundTransferMT202210ResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AmendfundTransferMT202210ResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public AmendfundTransferMT202210ResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMENDFUNDTRANSFERMT202210RESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "AmendfundTransferMT202210Response");
    
    
    /**
     * Gets the "AmendfundTransferMT202210Response" element
     */
    public org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response getAmendfundTransferMT202210Response()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response target = null;
            target = (org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response)get_store().find_element_user(AMENDFUNDTRANSFERMT202210RESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AmendfundTransferMT202210Response" element
     */
    public void setAmendfundTransferMT202210Response(org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response amendfundTransferMT202210Response)
    {
        generatedSetterHelperImpl(amendfundTransferMT202210Response, AMENDFUNDTRANSFERMT202210RESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AmendfundTransferMT202210Response" element
     */
    public org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response addNewAmendfundTransferMT202210Response()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response target = null;
            target = (org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response)get_store().add_element_user(AMENDFUNDTRANSFERMT202210RESPONSE$0);
            return target;
        }
    }
    /**
     * An XML AmendfundTransferMT202210Response(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class AmendfundTransferMT202210ResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.AmendfundTransferMT202210ResponseDocument.AmendfundTransferMT202210Response
    {
        private static final long serialVersionUID = 1L;
        
        public AmendfundTransferMT202210ResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName AMENDFUNDTRANSFERMT202210RESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "AmendfundTransferMT202210Result");
        
        
        /**
         * Gets the "AmendfundTransferMT202210Result" element
         */
        public org.tempuri.FundTransferOBJ getAmendfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(AMENDFUNDTRANSFERMT202210RESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "AmendfundTransferMT202210Result" element
         */
        public boolean isSetAmendfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(AMENDFUNDTRANSFERMT202210RESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "AmendfundTransferMT202210Result" element
         */
        public void setAmendfundTransferMT202210Result(org.tempuri.FundTransferOBJ amendfundTransferMT202210Result)
        {
            generatedSetterHelperImpl(amendfundTransferMT202210Result, AMENDFUNDTRANSFERMT202210RESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "AmendfundTransferMT202210Result" element
         */
        public org.tempuri.FundTransferOBJ addNewAmendfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(AMENDFUNDTRANSFERMT202210RESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "AmendfundTransferMT202210Result" element
         */
        public void unsetAmendfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(AMENDFUNDTRANSFERMT202210RESULT$0, 0);
            }
        }
    }
}
