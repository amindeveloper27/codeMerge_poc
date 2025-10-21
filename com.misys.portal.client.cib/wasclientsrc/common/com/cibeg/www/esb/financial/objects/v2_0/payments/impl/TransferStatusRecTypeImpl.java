/*
 * XML Type:  TransferStatusRecType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusRecType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML TransferStatusRecType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class TransferStatusRecTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusRecType
{
    
    public TransferStatusRecTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRANSFERID$0 = 
        new javax.xml.namespace.QName("", "TransferId");
    private static final javax.xml.namespace.QName TRANSFERSTATUS$2 = 
        new javax.xml.namespace.QName("", "TransferStatus");
    private static final javax.xml.namespace.QName OVERRIDERETURN$4 = 
        new javax.xml.namespace.QName("", "OverrideReturn");
    
    
    /**
     * Gets the "TransferId" element
     */
    public java.lang.String getTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TransferId" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C36Type xgetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C36Type)get_store().find_element_user(TRANSFERID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TransferId" element
     */
    public void setTransferId(java.lang.String transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRANSFERID$0);
            }
            target.setStringValue(transferId);
        }
    }
    
    /**
     * Sets (as xml) the "TransferId" element
     */
    public void xsetTransferId(com.cibeg.www.esb.common.v2_0.simpletypes.C36Type transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C36Type)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C36Type)get_store().add_element_user(TRANSFERID$0);
            }
            target.set(transferId);
        }
    }
    
    /**
     * Gets the "TransferStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType getTransferStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType)get_store().find_element_user(TRANSFERSTATUS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TransferStatus" element
     */
    public void setTransferStatus(com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType transferStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType)get_store().find_element_user(TRANSFERSTATUS$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType)get_store().add_element_user(TRANSFERSTATUS$2);
            }
            target.set(transferStatus);
        }
    }
    
    /**
     * Appends and returns a new empty "TransferStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType addNewTransferStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TransferStatusType)get_store().add_element_user(TRANSFERSTATUS$2);
            return target;
        }
    }
    
    /**
     * Gets the "OverrideReturn" element
     */
    public java.lang.String getOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDERETURN$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OverrideReturn" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C255Type xgetOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(OVERRIDERETURN$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "OverrideReturn" element
     */
    public void setOverrideReturn(java.lang.String overrideReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OVERRIDERETURN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OVERRIDERETURN$4);
            }
            target.setStringValue(overrideReturn);
        }
    }
    
    /**
     * Sets (as xml) the "OverrideReturn" element
     */
    public void xsetOverrideReturn(com.cibeg.www.esb.common.v2_0.simpletypes.C255Type overrideReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C255Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().find_element_user(OVERRIDERETURN$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C255Type)get_store().add_element_user(OVERRIDERETURN$4);
            }
            target.set(overrideReturn);
        }
    }
}
