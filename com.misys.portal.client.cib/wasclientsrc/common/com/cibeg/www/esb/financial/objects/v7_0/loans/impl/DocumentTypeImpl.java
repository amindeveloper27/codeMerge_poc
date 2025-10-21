/*
 * XML Type:  DocumentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans.impl;
/**
 * An XML DocumentType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public class DocumentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.loans.DocumentType
{
    private static final long serialVersionUID = 1L;
    
    public DocumentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName DOCUMENTIDENT$0 = 
        new javax.xml.namespace.QName("", "DocumentIdent");
    
    
    /**
     * Gets the "DocumentIdent" element
     */
    public java.lang.String getDocumentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DocumentIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type xgetDocumentIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DocumentIdent" element
     */
    public void setDocumentIdent(java.lang.String documentIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DOCUMENTIDENT$0);
            }
            target.setStringValue(documentIdent);
        }
    }
    
    /**
     * Sets (as xml) the "DocumentIdent" element
     */
    public void xsetDocumentIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type documentIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().find_element_user(DOCUMENTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().add_element_user(DOCUMENTIDENT$0);
            }
            target.set(documentIdent);
        }
    }
}
