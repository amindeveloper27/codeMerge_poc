/*
 * XML Type:  ExecuteLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML ExecuteLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class ExecuteLoanFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteLoanFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNID$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "TrnId");
    private static final javax.xml.namespace.QName CREDITPRODINFODETAILS$2 = 
        new javax.xml.namespace.QName("", "CreditProdInfoDetails");
    private static final javax.xml.namespace.QName SCHEDULEINFO$4 = 
        new javax.xml.namespace.QName("", "ScheduleInfo");
    private static final javax.xml.namespace.QName TOPUPFLAG$6 = 
        new javax.xml.namespace.QName("", "TopupFlag");
    private static final javax.xml.namespace.QName TOPUPINFO$8 = 
        new javax.xml.namespace.QName("", "TopupInfo");
    private static final javax.xml.namespace.QName CONTROLS$10 = 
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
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
    public void xsetTrnId(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().add_element_user(TRNID$0);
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
    public com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType getCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType)get_store().find_element_user(CREDITPRODINFODETAILS$2, 0);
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
    public void setCreditProdInfoDetails(com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType creditProdInfoDetails)
    {
        generatedSetterHelperImpl(creditProdInfoDetails, CREDITPRODINFODETAILS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditProdInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType addNewCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType)get_store().add_element_user(CREDITPRODINFODETAILS$2);
            return target;
        }
    }
    
    /**
     * Gets the "ScheduleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType getScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType)get_store().find_element_user(SCHEDULEINFO$4, 0);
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
    public void setScheduleInfo(com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType scheduleInfo)
    {
        generatedSetterHelperImpl(scheduleInfo, SCHEDULEINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ScheduleInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType addNewScheduleInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType)get_store().add_element_user(SCHEDULEINFO$4);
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
     * Gets the "TopupFlag" element
     */
    public java.lang.String getTopupFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOPUPFLAG$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TopupFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetTopupFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOPUPFLAG$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "TopupFlag" element
     */
    public boolean isSetTopupFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOPUPFLAG$6) != 0;
        }
    }
    
    /**
     * Sets the "TopupFlag" element
     */
    public void setTopupFlag(java.lang.String topupFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOPUPFLAG$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOPUPFLAG$6);
            }
            target.setStringValue(topupFlag);
        }
    }
    
    /**
     * Sets (as xml) the "TopupFlag" element
     */
    public void xsetTopupFlag(org.apache.xmlbeans.XmlString topupFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOPUPFLAG$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TOPUPFLAG$6);
            }
            target.set(topupFlag);
        }
    }
    
    /**
     * Unsets the "TopupFlag" element
     */
    public void unsetTopupFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOPUPFLAG$6, 0);
        }
    }
    
    /**
     * Gets the "TopupInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType getTopupInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType)get_store().find_element_user(TOPUPINFO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TopupInfo" element
     */
    public boolean isSetTopupInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOPUPINFO$8) != 0;
        }
    }
    
    /**
     * Sets the "TopupInfo" element
     */
    public void setTopupInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType topupInfo)
    {
        generatedSetterHelperImpl(topupInfo, TOPUPINFO$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TopupInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType addNewTopupInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType)get_store().add_element_user(TOPUPINFO$8);
            return target;
        }
    }
    
    /**
     * Unsets the "TopupInfo" element
     */
    public void unsetTopupInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOPUPINFO$8, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType)get_store().find_element_user(CONTROLS$10, 0);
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
            return get_store().count_elements(CONTROLS$10) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType)get_store().add_element_user(CONTROLS$10);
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
            get_store().remove_element(CONTROLS$10, 0);
        }
    }
}
