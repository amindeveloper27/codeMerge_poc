/*
 * XML Type:  RemittanceTransactionRsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.remittances.RemittanceTransactionRsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.remittances.impl;
/**
 * An XML RemittanceTransactionRsType(@http://www.cibeg.com/esb/financial/objects/v5.5/remittances).
 *
 * This is a complex type.
 */
public class RemittanceTransactionRsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.remittances.RemittanceTransactionRsType
{
    private static final long serialVersionUID = 1L;
    
    public RemittanceTransactionRsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRANSFERSTATUSREC$0 = 
        new javax.xml.namespace.QName("", "TransferStatusRec");
    
    
    /**
     * Gets the "TransferStatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.TransferStatusRecType getTransferStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.TransferStatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.TransferStatusRecType)get_store().find_element_user(TRANSFERSTATUSREC$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TransferStatusRec" element
     */
    public void setTransferStatusRec(com.cibeg.www.esb.financial.objects.v5_5.payments.TransferStatusRecType transferStatusRec)
    {
        generatedSetterHelperImpl(transferStatusRec, TRANSFERSTATUSREC$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TransferStatusRec" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.TransferStatusRecType addNewTransferStatusRec()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.TransferStatusRecType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.TransferStatusRecType)get_store().add_element_user(TRANSFERSTATUSREC$0);
            return target;
        }
    }
}
