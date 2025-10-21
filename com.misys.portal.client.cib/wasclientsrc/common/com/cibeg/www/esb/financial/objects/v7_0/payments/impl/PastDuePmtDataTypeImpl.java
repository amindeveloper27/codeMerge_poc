/*
 * XML Type:  PastDuePmtDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments.impl;
/**
 * An XML PastDuePmtDataType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public class PastDuePmtDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.payments.PastDuePmtDataType
{
    private static final long serialVersionUID = 1L;
    
    public PastDuePmtDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FROMACCTREF$0 = 
        new javax.xml.namespace.QName("", "FromAcctRef");
    private static final javax.xml.namespace.QName PAYMENT$2 = 
        new javax.xml.namespace.QName("", "Payment");
    private static final javax.xml.namespace.QName TOTALOVERDUEAMT$4 = 
        new javax.xml.namespace.QName("", "TotalOverDueAmt");
    private static final javax.xml.namespace.QName TOTALAMT$6 = 
        new javax.xml.namespace.QName("", "TotalAmt");
    private static final javax.xml.namespace.QName POSTEDDT$8 = 
        new javax.xml.namespace.QName("", "PostedDt");
    private static final javax.xml.namespace.QName DUEDT$10 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName CHARGE$12 = 
        new javax.xml.namespace.QName("", "Charge");
    private static final javax.xml.namespace.QName CLEARPENALTYIND$14 = 
        new javax.xml.namespace.QName("", "ClearPenaltyInd");
    private static final javax.xml.namespace.QName CLEARPENALTYSPRINTIND$16 = 
        new javax.xml.namespace.QName("", "ClearPenaltySprintInd");
    
    
    /**
     * Gets the "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType getFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType)get_store().find_element_user(FROMACCTREF$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FromAcctRef" element
     */
    public void setFromAcctRef(com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType fromAcctRef)
    {
        generatedSetterHelperImpl(fromAcctRef, FROMACCTREF$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType addNewFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType)get_store().add_element_user(FROMACCTREF$0);
            return target;
        }
    }
    
    /**
     * Gets array of all "Payment" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType[] getPaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PAYMENT$2, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType getPaymentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType)get_store().find_element_user(PAYMENT$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Payment" element
     */
    public int sizeOfPaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENT$2);
        }
    }
    
    /**
     * Sets array of all "Payment" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPaymentArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType[] paymentArray)
    {
        check_orphaned();
        arraySetterHelper(paymentArray, PAYMENT$2);
    }
    
    /**
     * Sets ith "Payment" element
     */
    public void setPaymentArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType payment)
    {
        generatedSetterHelperImpl(payment, PAYMENT$2, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType insertNewPayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType)get_store().insert_element_user(PAYMENT$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType addNewPayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.PastDuePaymentType)get_store().add_element_user(PAYMENT$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "Payment" element
     */
    public void removePayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENT$2, i);
        }
    }
    
    /**
     * Gets the "TotalOverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALOVERDUEAMT$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "TotalOverDueAmt" element
     */
    public boolean isSetTotalOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TOTALOVERDUEAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "TotalOverDueAmt" element
     */
    public void setTotalOverDueAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalOverDueAmt)
    {
        generatedSetterHelperImpl(totalOverDueAmt, TOTALOVERDUEAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalOverDueAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALOVERDUEAMT$4);
            return target;
        }
    }
    
    /**
     * Unsets the "TotalOverDueAmt" element
     */
    public void unsetTotalOverDueAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TOTALOVERDUEAMT$4, 0);
        }
    }
    
    /**
     * Gets the "TotalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(TOTALAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TotalAmt" element
     */
    public void setTotalAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType totalAmt)
    {
        generatedSetterHelperImpl(totalAmt, TOTALAMT$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TotalAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewTotalAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(TOTALAMT$6);
            return target;
        }
    }
    
    /**
     * Gets the "PostedDt" element
     */
    public java.util.Calendar getPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostedDt" element
     */
    public boolean isSetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTEDDT$8) != 0;
        }
    }
    
    /**
     * Sets the "PostedDt" element
     */
    public void setPostedDt(java.util.Calendar postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTEDDT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTEDDT$8);
            }
            target.setCalendarValue(postedDt);
        }
    }
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    public void xsetPostedDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType postedDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(POSTEDDT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(POSTEDDT$8);
            }
            target.set(postedDt);
        }
    }
    
    /**
     * Unsets the "PostedDt" element
     */
    public void unsetPostedDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTEDDT$8, 0);
        }
    }
    
    /**
     * Gets the "DueDt" element
     */
    public java.util.Calendar getDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
            return target;
        }
    }
    
    /**
     * Sets the "DueDt" element
     */
    public void setDueDt(java.util.Calendar dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$10);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DUEDT$10);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Gets the "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType getCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType)get_store().find_element_user(CHARGE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Charge" element
     */
    public boolean isSetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGE$12) != 0;
        }
    }
    
    /**
     * Sets the "Charge" element
     */
    public void setCharge(com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType)get_store().add_element_user(CHARGE$12);
            return target;
        }
    }
    
    /**
     * Unsets the "Charge" element
     */
    public void unsetCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGE$12, 0);
        }
    }
    
    /**
     * Gets the "ClearPenaltyInd" element
     */
    public boolean getClearPenaltyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLEARPENALTYIND$14, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClearPenaltyInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetClearPenaltyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CLEARPENALTYIND$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClearPenaltyInd" element
     */
    public boolean isSetClearPenaltyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLEARPENALTYIND$14) != 0;
        }
    }
    
    /**
     * Sets the "ClearPenaltyInd" element
     */
    public void setClearPenaltyInd(boolean clearPenaltyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLEARPENALTYIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLEARPENALTYIND$14);
            }
            target.setBooleanValue(clearPenaltyInd);
        }
    }
    
    /**
     * Sets (as xml) the "ClearPenaltyInd" element
     */
    public void xsetClearPenaltyInd(org.apache.xmlbeans.XmlBoolean clearPenaltyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CLEARPENALTYIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CLEARPENALTYIND$14);
            }
            target.set(clearPenaltyInd);
        }
    }
    
    /**
     * Unsets the "ClearPenaltyInd" element
     */
    public void unsetClearPenaltyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLEARPENALTYIND$14, 0);
        }
    }
    
    /**
     * Gets the "ClearPenaltySprintInd" element
     */
    public boolean getClearPenaltySprintInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLEARPENALTYSPRINTIND$16, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ClearPenaltySprintInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetClearPenaltySprintInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CLEARPENALTYSPRINTIND$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "ClearPenaltySprintInd" element
     */
    public boolean isSetClearPenaltySprintInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLEARPENALTYSPRINTIND$16) != 0;
        }
    }
    
    /**
     * Sets the "ClearPenaltySprintInd" element
     */
    public void setClearPenaltySprintInd(boolean clearPenaltySprintInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CLEARPENALTYSPRINTIND$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CLEARPENALTYSPRINTIND$16);
            }
            target.setBooleanValue(clearPenaltySprintInd);
        }
    }
    
    /**
     * Sets (as xml) the "ClearPenaltySprintInd" element
     */
    public void xsetClearPenaltySprintInd(org.apache.xmlbeans.XmlBoolean clearPenaltySprintInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CLEARPENALTYSPRINTIND$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CLEARPENALTYSPRINTIND$16);
            }
            target.set(clearPenaltySprintInd);
        }
    }
    
    /**
     * Unsets the "ClearPenaltySprintInd" element
     */
    public void unsetClearPenaltySprintInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLEARPENALTYSPRINTIND$16, 0);
        }
    }
}
