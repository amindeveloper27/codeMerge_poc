/*
 * XML Type:  AthStatus
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.transactions.AthStatus
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.transactions.impl;
/**
 * An XML AthStatus(@http://www.cibeg.com/esb/financial/objects/v5.5/transactions).
 *
 * This is a complex type.
 */
public class AthStatusImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.transactions.AthStatus
{
    private static final long serialVersionUID = 1L;
    
    public AthStatusImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STATUSMODBY$0 = 
        new javax.xml.namespace.QName("", "StatusModBy");
    
    
    /**
     * Gets the "StatusModBy" element
     */
    public java.lang.String getStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSMODBY$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusModBy" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.StatusModByEnumType xgetStatusModBy()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.StatusModByEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.StatusModByEnumType)get_store().find_element_user(STATUSMODBY$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "StatusModBy" element
     */
    public void setStatusModBy(java.lang.String statusModBy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSMODBY$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSMODBY$0);
            }
            target.setStringValue(statusModBy);
        }
    }
    
    /**
     * Sets (as xml) the "StatusModBy" element
     */
    public void xsetStatusModBy(com.cibeg.www.esb.common.v5_5.enums.StatusModByEnumType statusModBy)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.StatusModByEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.StatusModByEnumType)get_store().find_element_user(STATUSMODBY$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.StatusModByEnumType)get_store().add_element_user(STATUSMODBY$0);
            }
            target.set(statusModBy);
        }
    }
}
