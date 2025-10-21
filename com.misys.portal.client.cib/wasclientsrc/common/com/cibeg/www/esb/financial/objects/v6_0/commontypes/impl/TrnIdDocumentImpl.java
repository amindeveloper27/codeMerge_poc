/*
 * An XML document type.
 * Localname: TrnId
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnIdDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * A document containing one TrnId(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes) element.
 *
 * This is a complex type.
 */
public class TrnIdDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.TrnIdDocument
{
    private static final long serialVersionUID = 1L;
    
    public TrnIdDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNID$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "TrnId");
    
    
    /**
     * Gets the "TrnId" element
     */
    public java.lang.String getTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnId" element
     */
    public void setTrnId(java.lang.String trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNID$0);
            }
            target.setStringValue(trnId);
        }
    }
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    public void xsetTrnId(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(TRNID$0);
            }
            target.set(trnId);
        }
    }
}
