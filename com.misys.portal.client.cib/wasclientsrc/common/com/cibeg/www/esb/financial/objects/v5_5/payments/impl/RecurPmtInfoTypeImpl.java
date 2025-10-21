/*
 * XML Type:  RecurPmtInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.RecurPmtInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments.impl;
/**
 * An XML RecurPmtInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public class RecurPmtInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.payments.RecurPmtInfoType
{
    private static final long serialVersionUID = 1L;
    
    public RecurPmtInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RECURPMTINFO$0 = 
        new javax.xml.namespace.QName("", "RecurPmtInfo");
    private static final javax.xml.namespace.QName FIDATA$2 = 
        new javax.xml.namespace.QName("", "FIData");
    private static final javax.xml.namespace.QName RECURMODEL$4 = 
        new javax.xml.namespace.QName("", "RecurModel");
    
    
    /**
     * Gets the "RecurPmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType getRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType)get_store().find_element_user(RECURPMTINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RecurPmtInfo" element
     */
    public void setRecurPmtInfo(com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType recurPmtInfo)
    {
        generatedSetterHelperImpl(recurPmtInfo, RECURPMTINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecurPmtInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType addNewRecurPmtInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.TranferInfoType)get_store().add_element_user(RECURPMTINFO$0);
            return target;
        }
    }
    
    /**
     * Gets the "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.remittances.FIDataType getFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.remittances.FIDataType)get_store().find_element_user(FIDATA$2, 0);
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
    public void setFIData(com.cibeg.www.esb.financial.objects.v5_5.remittances.FIDataType fiData)
    {
        generatedSetterHelperImpl(fiData, FIDATA$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FIData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.remittances.FIDataType addNewFIData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.remittances.FIDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.remittances.FIDataType)get_store().add_element_user(FIDATA$2);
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
    public com.cibeg.www.esb.financial.objects.v5_5.payments.RecurModelType getRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.RecurModelType)get_store().find_element_user(RECURMODEL$4, 0);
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
    public void setRecurModel(com.cibeg.www.esb.financial.objects.v5_5.payments.RecurModelType recurModel)
    {
        generatedSetterHelperImpl(recurModel, RECURMODEL$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RecurModel" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.RecurModelType addNewRecurModel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.RecurModelType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.RecurModelType)get_store().add_element_user(RECURMODEL$4);
            return target;
        }
    }
}
