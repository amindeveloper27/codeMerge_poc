/*
 * XML Type:  TerminateCardAccountRsType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * An XML TerminateCardAccountRsType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class TerminateCardAccountRsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCardAccountRsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REFERENCEID$0 = 
        new javax.xml.namespace.QName("", "ReferenceId");
    
    
    /**
     * Gets the "ReferenceId" element
     */
    public java.lang.String getReferenceId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCEID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ReferenceId" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type xgetReferenceId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().find_element_user(REFERENCEID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "ReferenceId" element
     */
    public boolean isSetReferenceId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFERENCEID$0) != 0;
        }
    }
    
    /**
     * Sets the "ReferenceId" element
     */
    public void setReferenceId(java.lang.String referenceId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFERENCEID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFERENCEID$0);
            }
            target.setStringValue(referenceId);
        }
    }
    
    /**
     * Sets (as xml) the "ReferenceId" element
     */
    public void xsetReferenceId(com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type referenceId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().find_element_user(REFERENCEID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type)get_store().add_element_user(REFERENCEID$0);
            }
            target.set(referenceId);
        }
    }
    
    /**
     * Unsets the "ReferenceId" element
     */
    public void unsetReferenceId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFERENCEID$0, 0);
        }
    }
}
