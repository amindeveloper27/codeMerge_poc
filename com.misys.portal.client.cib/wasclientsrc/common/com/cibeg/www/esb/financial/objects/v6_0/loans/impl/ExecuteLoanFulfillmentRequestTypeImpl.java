/*
 * XML Type:  ExecuteLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.ExecuteLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML ExecuteLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class ExecuteLoanFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.ExecuteLoanFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteLoanFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNID$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "TrnId");
    private static final javax.xml.namespace.QName CREDITPRODINFODETAILS$2 = 
        new javax.xml.namespace.QName("", "CreditProdInfoDetails");
    private static final javax.xml.namespace.QName SCHEDULEINFO$4 = 
        new javax.xml.namespace.QName("", "ScheduleInfo");
    private static final javax.xml.namespace.QName INTERBANKDTLS$6 = 
        new javax.xml.namespace.QName("", "InterBankDtls");
    private static final javax.xml.namespace.QName CONTROLS$8 = 
        new javax.xml.namespace.QName("", "Controls");
    
    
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
     * True if has "TrnId" element
     */
    public boolean isSetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNID$0) != 0;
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
     * Unsets the "TrnId" element
     */
    public void unsetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNID$0, 0);
        }
    }
    
    /**
     * Gets the "CreditProdInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType getCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType)get_store().find_element_user(CREDITPRODINFODETAILS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CreditProdInfoDetails" element
     */
    public void setCreditProdInfoDetails(com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType creditProdInfoDetails)
    {
        generatedSetterHelperImpl(creditProdInfoDetails, CREDITPRODINFODETAILS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditProdInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType addNewCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType)get_store().add_element_user(CREDITPRODINFODETAILS$2);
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
     * Gets the "InterBankDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType getInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().find_element_user(INTERBANKDTLS$6, 0);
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
            return get_store().count_elements(INTERBANKDTLS$6) != 0;
        }
    }
    
    /**
     * Sets the "InterBankDtls" element
     */
    public void setInterBankDtls(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType interBankDtls)
    {
        generatedSetterHelperImpl(interBankDtls, INTERBANKDTLS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().add_element_user(INTERBANKDTLS$6);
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
            get_store().remove_element(INTERBANKDTLS$6, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$8) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$8, 0);
        }
    }
}
