/*
 * XML Type:  TerminateCurrentAccountFulfillmentStandingOrderRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * An XML TerminateCurrentAccountFulfillmentStandingOrderRequestType(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment).
 *
 * This is a complex type.
 */
public class TerminateCurrentAccountFulfillmentStandingOrderRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCurrentAccountFulfillmentStandingOrderRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURPMTID$0 = 
        new javax.xml.namespace.QName("", "RecurPmtId");
    private static final javax.xml.namespace.QName RECURPMTINFO$2 = 
        new javax.xml.namespace.QName("", "RecurPmtInfo");
    private static final javax.xml.namespace.QName FIDATA$4 = 
        new javax.xml.namespace.QName("", "FIData");
    private static final javax.xml.namespace.QName RECURMODEL$6 = 
        new javax.xml.namespace.QName("", "RecurModel");
    
    
    /**
     * Gets the "RecurPmtId" element
     */
    public java.lang.String getRecurPmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RecurPmtId" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.C40Type xgetRecurPmtId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().find_element_user(RECURPMTID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "RecurPmtId" element
     */
    public void setRecurPmtId(java.lang.String recurPmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RECURPMTID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RECURPMTID$0);
            }
            target.setStringValue(recurPmtId);
        }
    }
    
    /**
     * Sets (as xml) the "RecurPmtId" element
     */
    public void xsetRecurPmtId(com.cibeg.www.esb.common.v5_0.simpletypes.C40Type recurPmtId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C40Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().find_element_user(RECURPMTID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C40Type)get_store().add_element_user(RECURPMTID$0);
            }
            target.set(recurPmtId);
        }
    }
    
    /**
     * Gets the "RecurPmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType getRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType)get_store().find_element_user(RECURPMTINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RecurPmtInfo" element
     */
    public boolean isSetRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURPMTINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "RecurPmtInfo" element
     */
    public void setRecurPmtInfo(com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType recurPmtInfo)
    {
        generatedSetterHelperImpl(recurPmtInfo, RECURPMTINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecurPmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType addNewRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType)get_store().add_element_user(RECURPMTINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "RecurPmtInfo" element
     */
    public void unsetRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURPMTINFO$2, 0);
        }
    }
    
    /**
     * Gets the "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType getFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType)get_store().find_element_user(FIDATA$4, 0);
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
            return get_store().count_elements(FIDATA$4) != 0;
        }
    }
    
    /**
     * Sets the "FIData" element
     */
    public void setFIData(com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType fiData)
    {
        generatedSetterHelperImpl(fiData, FIDATA$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType addNewFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.FIDataType)get_store().add_element_user(FIDATA$4);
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
            get_store().remove_element(FIDATA$4, 0);
        }
    }
    
    /**
     * Gets the "RecurModel" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType getRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType)get_store().find_element_user(RECURMODEL$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RecurModel" element
     */
    public boolean isSetRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RECURMODEL$6) != 0;
        }
    }
    
    /**
     * Sets the "RecurModel" element
     */
    public void setRecurModel(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType recurModel)
    {
        generatedSetterHelperImpl(recurModel, RECURMODEL$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecurModel" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType addNewRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurModelType)get_store().add_element_user(RECURMODEL$6);
            return target;
        }
    }
    
    /**
     * Unsets the "RecurModel" element
     */
    public void unsetRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RECURMODEL$6, 0);
        }
    }
}
