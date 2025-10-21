/*
 * An XML document type.
 * Localname: otfundTransferMT202210Response
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.OtfundTransferMT202210ResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one otfundTransferMT202210Response(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class OtfundTransferMT202210ResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtfundTransferMT202210ResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public OtfundTransferMT202210ResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OTFUNDTRANSFERMT202210RESPONSE$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "otfundTransferMT202210Response");
    
    
    /**
     * Gets the "otfundTransferMT202210Response" element
     */
    public org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response getOtfundTransferMT202210Response()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response target = null;
            target = (org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response)get_store().find_element_user(OTFUNDTRANSFERMT202210RESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "otfundTransferMT202210Response" element
     */
    public void setOtfundTransferMT202210Response(org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response otfundTransferMT202210Response)
    {
        generatedSetterHelperImpl(otfundTransferMT202210Response, OTFUNDTRANSFERMT202210RESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "otfundTransferMT202210Response" element
     */
    public org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response addNewOtfundTransferMT202210Response()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response target = null;
            target = (org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response)get_store().add_element_user(OTFUNDTRANSFERMT202210RESPONSE$0);
            return target;
        }
    }
    /**
     * An XML otfundTransferMT202210Response(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public static class OtfundTransferMT202210ResponseImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response
    {
        private static final long serialVersionUID = 1L;
        
        public OtfundTransferMT202210ResponseImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OTFUNDTRANSFERMT202210RESULT$0 = 
            new javax.xml.namespace.QName("http://tempuri.org/", "otfundTransferMT202210Result");
        
        
        /**
         * Gets the "otfundTransferMT202210Result" element
         */
        public org.tempuri.FundTransferOBJ getOtfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(OTFUNDTRANSFERMT202210RESULT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "otfundTransferMT202210Result" element
         */
        public boolean isSetOtfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(OTFUNDTRANSFERMT202210RESULT$0) != 0;
            }
        }
        
        /**
         * Sets the "otfundTransferMT202210Result" element
         */
        public void setOtfundTransferMT202210Result(org.tempuri.FundTransferOBJ otfundTransferMT202210Result)
        {
            generatedSetterHelperImpl(otfundTransferMT202210Result, OTFUNDTRANSFERMT202210RESULT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "otfundTransferMT202210Result" element
         */
        public org.tempuri.FundTransferOBJ addNewOtfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.tempuri.FundTransferOBJ target = null;
                target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(OTFUNDTRANSFERMT202210RESULT$0);
                return target;
            }
        }
        
        /**
         * Unsets the "otfundTransferMT202210Result" element
         */
        public void unsetOtfundTransferMT202210Result()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(OTFUNDTRANSFERMT202210RESULT$0, 0);
            }
        }
    }
}
