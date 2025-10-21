/*
 * XML Type:  RecurTranferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.RecurTranferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML RecurTranferInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class RecurTranferInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.RecurTranferInfoType
{
    
    public RecurTranferInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURTRANSFERINFO$0 = 
        new javax.xml.namespace.QName("", "RecurTransferInfo");
    private static final javax.xml.namespace.QName FIDATA$2 = 
        new javax.xml.namespace.QName("", "FIData");
    private static final javax.xml.namespace.QName RECURMODEL$4 = 
        new javax.xml.namespace.QName("", "RecurModel");
    
    
    /**
     * Gets the "RecurTransferInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType getRecurTransferInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().find_element_user(RECURTRANSFERINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RecurTransferInfo" element
     */
    public void setRecurTransferInfo(com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType recurTransferInfo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().find_element_user(RECURTRANSFERINFO$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().add_element_user(RECURTRANSFERINFO$0);
            }
            target.set(recurTransferInfo);
        }
    }
    
    /**
     * Appends and returns a new empty "RecurTransferInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType addNewRecurTransferInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType)get_store().add_element_user(RECURTRANSFERINFO$0);
            return target;
        }
    }
    
    /**
     * Gets the "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType getFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().find_element_user(FIDATA$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FIData" element
     */
    public boolean isSetFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FIDATA$2) != 0;
        }
    }
    
    /**
     * Sets the "FIData" element
     */
    public void setFIData(com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType fiData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().find_element_user(FIDATA$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().add_element_user(FIDATA$2);
            }
            target.set(fiData);
        }
    }
    
    /**
     * Appends and returns a new empty "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType addNewFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType)get_store().add_element_user(FIDATA$2);
            return target;
        }
    }
    
    /**
     * Unsets the "FIData" element
     */
    public void unsetFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FIDATA$2, 0);
        }
    }
    
    /**
     * Gets the "RecurModel" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType getRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType)get_store().find_element_user(RECURMODEL$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RecurModel" element
     */
    public void setRecurModel(com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType recurModel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType)get_store().find_element_user(RECURMODEL$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType)get_store().add_element_user(RECURMODEL$4);
            }
            target.set(recurModel);
        }
    }
    
    /**
     * Appends and returns a new empty "RecurModel" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType addNewRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurModelType)get_store().add_element_user(RECURMODEL$4);
            return target;
        }
    }
}
