/*
 * XML Type:  PmtOrderInfo
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.PmtOrderInfo
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML PmtOrderInfo(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class PmtOrderInfoImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.PmtOrderInfo
{
    
    public PmtOrderInfoImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRANSFERINFO$0 = 
        new javax.xml.namespace.QName("", "TransferInfo");
    private static final javax.xml.namespace.QName TRNINFO$2 = 
        new javax.xml.namespace.QName("", "TrnInfo");
    private static final javax.xml.namespace.QName FEECHARGEALLOC$4 = 
        new javax.xml.namespace.QName("", "FeeChargeAlloc");
    
    
    /**
     * Gets the "TransferInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType getTransferInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().find_element_user(TRANSFERINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TransferInfo" element
     */
    public void setTransferInfo(com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType transferInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().find_element_user(TRANSFERINFO$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().add_element_user(TRANSFERINFO$0);
            }
            target.set(transferInfo);
        }
    }
    
    /**
     * Appends and returns a new empty "TransferInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType addNewTransferInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().add_element_user(TRANSFERINFO$0);
            return target;
        }
    }
    
    /**
     * Gets the "TrnInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType getTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType)get_store().find_element_user(TRNINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TrnInfo" element
     */
    public boolean isSetTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "TrnInfo" element
     */
    public void setTrnInfo(com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType trnInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType)get_store().find_element_user(TRNINFO$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType)get_store().add_element_user(TRNINFO$2);
            }
            target.set(trnInfo);
        }
    }
    
    /**
     * Appends and returns a new empty "TrnInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType addNewTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.transactions.TrnInfoType)get_store().add_element_user(TRNINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "TrnInfo" element
     */
    public void unsetTrnInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNINFO$2, 0);
        }
    }
    
    /**
     * Gets the "FeeChargeAlloc" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType getFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().find_element_user(FEECHARGEALLOC$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FeeChargeAlloc" element
     */
    public boolean isSetFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FEECHARGEALLOC$4) != 0;
        }
    }
    
    /**
     * Sets the "FeeChargeAlloc" element
     */
    public void setFeeChargeAlloc(com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType feeChargeAlloc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().find_element_user(FEECHARGEALLOC$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().add_element_user(FEECHARGEALLOC$4);
            }
            target.set(feeChargeAlloc);
        }
    }
    
    /**
     * Appends and returns a new empty "FeeChargeAlloc" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType addNewFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.FeeChargeAllocType)get_store().add_element_user(FEECHARGEALLOC$4);
            return target;
        }
    }
    
    /**
     * Unsets the "FeeChargeAlloc" element
     */
    public void unsetFeeChargeAlloc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FEECHARGEALLOC$4, 0);
        }
    }
}
