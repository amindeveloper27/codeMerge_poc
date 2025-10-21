/*
 * XML Type:  TransferStatusType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.TransferStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML TransferStatusType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class TransferStatusTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.TransferStatusType
{
    private static final long serialVersionUID = 1L;
    
    public TransferStatusTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STATUSDESC$0 = 
        new javax.xml.namespace.QName("", "StatusDesc");
    
    
    /**
     * Gets the "StatusDesc" element
     */
    public java.lang.String getStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C255Type xgetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "StatusDesc" element
     */
    public void setStatusDesc(java.lang.String statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSDESC$0);
            }
            target.setStringValue(statusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    public void xsetStatusDesc(com.cibeg.www.esb.common.v5_0.simpletypes.C255Type statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().find_element_user(STATUSDESC$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C255Type)get_store().add_element_user(STATUSDESC$0);
            }
            target.set(statusDesc);
        }
    }
}
