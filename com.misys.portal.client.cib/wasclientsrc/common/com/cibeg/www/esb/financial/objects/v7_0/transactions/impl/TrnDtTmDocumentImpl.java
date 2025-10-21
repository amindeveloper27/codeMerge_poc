/*
 * An XML document type.
 * Localname: TrnDtTm
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.transactions.TrnDtTmDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.transactions.impl;
/**
 * A document containing one TrnDtTm(@http://www.cibeg.com/esb/financial/objects/v7.0/transactions) element.
 *
 * This is a complex type.
 */
public class TrnDtTmDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.transactions.TrnDtTmDocument
{
    private static final long serialVersionUID = 1L;
    
    public TrnDtTmDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNDTTM$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/transactions", "TrnDtTm");
    
    
    /**
     * Gets the "TrnDtTm" element
     */
    public java.util.Calendar getTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnDtTm" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType xgetTrnDtTm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnDtTm" element
     */
    public void setTrnDtTm(java.util.Calendar trnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNDTTM$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNDTTM$0);
            }
            target.setCalendarValue(trnDtTm);
        }
    }
    
    /**
     * Sets (as xml) the "TrnDtTm" element
     */
    public void xsetTrnDtTm(com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType trnDtTm)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType)get_store().find_element_user(TRNDTTM$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType)get_store().add_element_user(TRNDTTM$0);
            }
            target.set(trnDtTm);
        }
    }
}
