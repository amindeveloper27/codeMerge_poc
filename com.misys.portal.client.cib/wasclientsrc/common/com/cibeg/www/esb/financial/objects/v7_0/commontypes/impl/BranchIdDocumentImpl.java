/*
 * An XML document type.
 * Localname: BranchId
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.BranchIdDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * A document containing one BranchId(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes) element.
 *
 * This is a complex type.
 */
public class BranchIdDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.BranchIdDocument
{
    private static final long serialVersionUID = 1L;
    
    public BranchIdDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName BRANCHID$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "BranchId");
    
    
    /**
     * Gets the "BranchId" element
     */
    public java.lang.String getBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C36Type xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C36Type)get_store().find_element_user(BRANCHID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "BranchId" element
     */
    public void setBranchId(java.lang.String branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$0);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(com.cibeg.www.esb.common.v7_0.simpletypes.C36Type branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C36Type)get_store().find_element_user(BRANCHID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C36Type)get_store().add_element_user(BRANCHID$0);
            }
            target.set(branchId);
        }
    }
}
