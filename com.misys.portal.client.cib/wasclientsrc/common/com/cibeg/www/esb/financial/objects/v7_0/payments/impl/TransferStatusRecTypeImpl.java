/*
 * XML Type:  TransferStatusRecType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusRecType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML TransferStatusRecType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class TransferStatusRecTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusRecType
{
    private static final long serialVersionUID = 1L;
    
    public TransferStatusRecTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRANSFERID$0 = 
        new javax.xml.namespace.QName("", "TransferId");
    private static final javax.xml.namespace.QName TRANSFERSTATUS$2 = 
        new javax.xml.namespace.QName("", "TransferStatus");
    private static final javax.xml.namespace.QName OFSRETURN$4 = 
        new javax.xml.namespace.QName("", "OFSReturn");
    private static final javax.xml.namespace.QName OVERRIDERETURN$6 = 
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$0, 0);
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
    public void xsetTransferId(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(TRANSFERID$0);
            }
            target.set(transferId);
        }
    }
    
    /**
     * Gets the "TransferStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusType getTransferStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusType)get_store().find_element_user(TRANSFERSTATUS$2, 0);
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
    public void setTransferStatus(com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusType transferStatus)
    {
        generatedSetterHelperImpl(transferStatus, TRANSFERSTATUS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TransferStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusType addNewTransferStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.TransferStatusType)get_store().add_element_user(TRANSFERSTATUS$2);
            return target;
        }
    }
    
    /**
     * Gets the "OFSReturn" element
     */
    public java.lang.String getOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFSRETURN$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OFSReturn" element
     */
    public org.apache.xmlbeans.XmlString xgetOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OFSRETURN$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "OFSReturn" element
     */
    public boolean isSetOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OFSRETURN$4) != 0;
        }
    }
    
    /**
     * Sets the "OFSReturn" element
     */
    public void setOFSReturn(java.lang.String ofsReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OFSRETURN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OFSRETURN$4);
            }
            target.setStringValue(ofsReturn);
        }
    }
    
    /**
     * Sets (as xml) the "OFSReturn" element
     */
    public void xsetOFSReturn(org.apache.xmlbeans.XmlString ofsReturn)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OFSRETURN$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OFSRETURN$4);
            }
            target.set(ofsReturn);
        }
    }
    
    /**
     * Unsets the "OFSReturn" element
     */
    public void unsetOFSReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OFSRETURN$4, 0);
        }
    }
    
    /**
     * Gets the "OverrideReturn" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType getOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType)get_store().find_element_user(OVERRIDERETURN$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OverrideReturn" element
     */
    public boolean isSetOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDERETURN$6) != 0;
        }
    }
    
    /**
     * Sets the "OverrideReturn" element
     */
    public void setOverrideReturn(com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType overrideReturn)
    {
        generatedSetterHelperImpl(overrideReturn, OVERRIDERETURN$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OverrideReturn" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType addNewOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType)get_store().add_element_user(OVERRIDERETURN$6);
            return target;
        }
    }
    
    /**
     * Unsets the "OverrideReturn" element
     */
    public void unsetOverrideReturn()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDERETURN$6, 0);
        }
    }
}
