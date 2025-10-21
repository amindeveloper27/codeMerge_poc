/*
 * XML Type:  ExecuteLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.corprateloans.ExecuteLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.corprateloans.impl;
/**
 * An XML ExecuteLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans).
 *
 * This is a complex type.
 */
public class ExecuteLoanFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.corprateloans.ExecuteLoanFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteLoanFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNID$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "TrnId");
    private static final javax.xml.namespace.QName CREDITPRODINFO$2 = 
        new javax.xml.namespace.QName("", "CreditProdInfo");
    private static final javax.xml.namespace.QName SCHEDULEINFO$4 = 
        new javax.xml.namespace.QName("", "ScheduleInfo");
    private static final javax.xml.namespace.QName APPLYOVERRIDESIND$6 = 
        new javax.xml.namespace.QName("", "ApplyOverridesInd");
    private static final javax.xml.namespace.QName INTERBANKDTLS$8 = 
        new javax.xml.namespace.QName("", "InterBankDtls");
    private static final javax.xml.namespace.QName CONTROLDATA$10 = 
        new javax.xml.namespace.QName("", "ControlData");
    
    
    /**
     * Gets the "TrnId" element
     */
    public java.lang.String getTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnId" element
     */
    public void setTrnId(java.lang.String trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNID$0);
            }
            target.setStringValue(trnId);
        }
    }
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    public void xsetTrnId(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(TRNID$0);
            }
            target.set(trnId);
        }
    }
    
    /**
     * Gets the "CreditProdInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType getCreditProdInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType)get_store().find_element_user(CREDITPRODINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CreditProdInfo" element
     */
    public void setCreditProdInfo(com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType creditProdInfo)
    {
        generatedSetterHelperImpl(creditProdInfo, CREDITPRODINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditProdInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType addNewCreditProdInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.CreditProdInfoDetailsType)get_store().add_element_user(CREDITPRODINFO$2);
            return target;
        }
    }
    
    /**
     * Gets the "ScheduleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType getScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType)get_store().find_element_user(SCHEDULEINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ScheduleInfo" element
     */
    public boolean isSetScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SCHEDULEINFO$4) != 0;
        }
    }
    
    /**
     * Sets the "ScheduleInfo" element
     */
    public void setScheduleInfo(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType scheduleInfo)
    {
        generatedSetterHelperImpl(scheduleInfo, SCHEDULEINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ScheduleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType addNewScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanScheduleType)get_store().add_element_user(SCHEDULEINFO$4);
            return target;
        }
    }
    
    /**
     * Unsets the "ScheduleInfo" element
     */
    public void unsetScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SCHEDULEINFO$4, 0);
        }
    }
    
    /**
     * Gets the "ApplyOverridesInd" element
     */
    public boolean getApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ApplyOverridesInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ApplyOverridesInd" element
     */
    public boolean isSetApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(APPLYOVERRIDESIND$6) != 0;
        }
    }
    
    /**
     * Sets the "ApplyOverridesInd" element
     */
    public void setApplyOverridesInd(boolean applyOverridesInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(APPLYOVERRIDESIND$6);
            }
            target.setBooleanValue(applyOverridesInd);
        }
    }
    
    /**
     * Sets (as xml) the "ApplyOverridesInd" element
     */
    public void xsetApplyOverridesInd(org.apache.xmlbeans.XmlBoolean applyOverridesInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(APPLYOVERRIDESIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(APPLYOVERRIDESIND$6);
            }
            target.set(applyOverridesInd);
        }
    }
    
    /**
     * Unsets the "ApplyOverridesInd" element
     */
    public void unsetApplyOverridesInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(APPLYOVERRIDESIND$6, 0);
        }
    }
    
    /**
     * Gets the "InterBankDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType getInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().find_element_user(INTERBANKDTLS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InterBankDtls" element
     */
    public boolean isSetInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERBANKDTLS$8) != 0;
        }
    }
    
    /**
     * Sets the "InterBankDtls" element
     */
    public void setInterBankDtls(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType interBankDtls)
    {
        generatedSetterHelperImpl(interBankDtls, INTERBANKDTLS$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InterBankDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType addNewInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().add_element_user(INTERBANKDTLS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "InterBankDtls" element
     */
    public void unsetInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERBANKDTLS$8, 0);
        }
    }
    
    /**
     * Gets the "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType getControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType)get_store().find_element_user(CONTROLDATA$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ControlData" element
     */
    public boolean isSetControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLDATA$10) != 0;
        }
    }
    
    /**
     * Sets the "ControlData" element
     */
    public void setControlData(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType controlData)
    {
        generatedSetterHelperImpl(controlData, CONTROLDATA$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ControlData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType addNewControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType)get_store().add_element_user(CONTROLDATA$10);
            return target;
        }
    }
    
    /**
     * Unsets the "ControlData" element
     */
    public void unsetControlData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLDATA$10, 0);
        }
    }
}
