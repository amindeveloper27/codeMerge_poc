/*
 * An XML document type.
 * Localname: LoanProductType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.LoanProductTypeDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans.impl;
/**
 * A document containing one LoanProductType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans) element.
 *
 * This is a complex type.
 */
public class LoanProductTypeDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.corprateloans.LoanProductTypeDocument
{
    private static final long serialVersionUID = 1L;
    
    public LoanProductTypeDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANPRODUCTTYPE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans", "LoanProductType");
    
    
    /**
     * Gets the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes.Enum getLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes xgetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LoanProductType" element
     */
    public void setLoanProductType(com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes.Enum loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPRODUCTTYPE$0);
            }
            target.setEnumValue(loanProductType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    public void xsetLoanProductType(com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().find_element_user(LOANPRODUCTTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanProductTypes)get_store().add_element_user(LOANPRODUCTTYPE$0);
            }
            target.set(loanProductType);
        }
    }
}
