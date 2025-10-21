/*
 * XML Type:  UpdateFundTransferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML UpdateFundTransferInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class UpdateFundTransferInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType
{
    private static final long serialVersionUID = 1L;
    
    public UpdateFundTransferInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRANSFERID$0 = 
        new javax.xml.namespace.QName("", "TransferId");
    private static final javax.xml.namespace.QName FUNCID$2 = 
        new javax.xml.namespace.QName("", "FuncId");
    
    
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetTransferId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$0, 0);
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
    public void xsetTransferId(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type transferId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().find_element_user(TRANSFERID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type)get_store().add_element_user(TRANSFERID$0);
            }
            target.set(transferId);
        }
    }
    
    /**
     * Gets the "FuncId" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId.Enum getFuncId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCID$2, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "FuncId" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId xgetFuncId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId)get_store().find_element_user(FUNCID$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FuncId" element
     */
    public void setFuncId(com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId.Enum funcId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FUNCID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FUNCID$2);
            }
            target.setEnumValue(funcId);
        }
    }
    
    /**
     * Sets (as xml) the "FuncId" element
     */
    public void xsetFuncId(com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId funcId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId)get_store().find_element_user(FUNCID$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId)get_store().add_element_user(FUNCID$2);
            }
            target.set(funcId);
        }
    }
    /**
     * An XML FuncId(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType$FuncId.
     */
    public static class FuncIdImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v5_0.payments.UpdateFundTransferInfoType.FuncId
    {
        private static final long serialVersionUID = 1L;
        
        public FuncIdImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected FuncIdImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
