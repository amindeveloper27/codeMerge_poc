/*
 * An XML document type.
 * Localname: fundTransferOBJ
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.FundTransferOBJDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri.impl;
/**
 * A document containing one fundTransferOBJ(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public class FundTransferOBJDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements org.tempuri.FundTransferOBJDocument
{
    private static final long serialVersionUID = 1L;
    
    public FundTransferOBJDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDTRANSFEROBJ$0 = 
        new javax.xml.namespace.QName("http://tempuri.org/", "fundTransferOBJ");
    
    
    /**
     * Gets the "fundTransferOBJ" element
     */
    public org.tempuri.FundTransferOBJ getFundTransferOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferOBJ target = null;
            target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(FUNDTRANSFEROBJ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Tests for nil "fundTransferOBJ" element
     */
    public boolean isNilFundTransferOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferOBJ target = null;
            target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(FUNDTRANSFEROBJ$0, 0);
            if (target == null) return false;
            return target.isNil();
        }
    }
    
    /**
     * Sets the "fundTransferOBJ" element
     */
    public void setFundTransferOBJ(org.tempuri.FundTransferOBJ fundTransferOBJ)
    {
        generatedSetterHelperImpl(fundTransferOBJ, FUNDTRANSFEROBJ$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "fundTransferOBJ" element
     */
    public org.tempuri.FundTransferOBJ addNewFundTransferOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferOBJ target = null;
            target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(FUNDTRANSFEROBJ$0);
            return target;
        }
    }
    
    /**
     * Nils the "fundTransferOBJ" element
     */
    public void setNilFundTransferOBJ()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.tempuri.FundTransferOBJ target = null;
            target = (org.tempuri.FundTransferOBJ)get_store().find_element_user(FUNDTRANSFEROBJ$0, 0);
            if (target == null)
            {
                target = (org.tempuri.FundTransferOBJ)get_store().add_element_user(FUNDTRANSFEROBJ$0);
            }
            target.setNil();
        }
    }
}
