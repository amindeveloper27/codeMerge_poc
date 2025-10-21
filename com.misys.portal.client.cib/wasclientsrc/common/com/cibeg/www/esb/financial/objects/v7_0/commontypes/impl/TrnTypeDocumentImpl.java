/*
 * An XML document type.
 * Localname: TrnType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.TrnTypeDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * A document containing one TrnType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes) element.
 *
 * This is a complex type.
 */
public class TrnTypeDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.TrnTypeDocument
{
    private static final long serialVersionUID = 1L;
    
    public TrnTypeDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNTYPE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "TrnType");
    
    
    /**
     * Gets the "TrnType" element
     */
    public java.lang.String getTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType xgetTrnType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnType" element
     */
    public void setTrnType(java.lang.String trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNTYPE$0);
            }
            target.setStringValue(trnType);
        }
    }
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    public void xsetTrnType(com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType trnType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType)get_store().find_element_user(TRNTYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType)get_store().add_element_user(TRNTYPE$0);
            }
            target.set(trnType);
        }
    }
}
