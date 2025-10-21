/*
 * XML Type:  PayoffInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PayoffInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans.impl;
/**
 * An XML PayoffInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public class PayoffInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PayoffInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PayoffInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FROMACCTREF$0 = 
        new javax.xml.namespace.QName("", "FromAcctRef");
    private static final javax.xml.namespace.QName CURAMT$2 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName DUEDT$4 = 
        new javax.xml.namespace.QName("", "DueDt");
    private static final javax.xml.namespace.QName PARTIALPAYOFFIND$6 = 
        new javax.xml.namespace.QName("", "PartialPayoffInd");
    private static final javax.xml.namespace.QName SCHEDULEINFO$8 = 
        new javax.xml.namespace.QName("", "ScheduleInfo");
    
    
    /**
     * Gets the "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType getFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType)get_store().find_element_user(FROMACCTREF$0, 0);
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
    public void setFromAcctRef(com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType fromAcctRef)
    {
        generatedSetterHelperImpl(fromAcctRef, FROMACCTREF$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FromAcctRef" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType addNewFromAcctRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.account.AccountRefType)get_store().add_element_user(FROMACCTREF$0);
            return target;
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(CURAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CurAmt" element
     */
    public boolean isSetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CURAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(CURAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CurAmt" element
     */
    public void unsetCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CURAMT$2, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$4, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DUEDT$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$4);
            }
            target.setCalendarValue(dueDt);
        }
    }
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    public void xsetDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType dueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DUEDT$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(DUEDT$4);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Gets the "PartialPayoffInd" element
     */
    public boolean getPartialPayoffInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTIALPAYOFFIND$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartialPayoffInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetPartialPayoffInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PARTIALPAYOFFIND$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartialPayoffInd" element
     */
    public boolean isSetPartialPayoffInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTIALPAYOFFIND$6) != 0;
        }
    }
    
    /**
     * Sets the "PartialPayoffInd" element
     */
    public void setPartialPayoffInd(boolean partialPayoffInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTIALPAYOFFIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTIALPAYOFFIND$6);
            }
            target.setBooleanValue(partialPayoffInd);
        }
    }
    
    /**
     * Sets (as xml) the "PartialPayoffInd" element
     */
    public void xsetPartialPayoffInd(org.apache.xmlbeans.XmlBoolean partialPayoffInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PARTIALPAYOFFIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(PARTIALPAYOFFIND$6);
            }
            target.set(partialPayoffInd);
        }
    }
    
    /**
     * Unsets the "PartialPayoffInd" element
     */
    public void unsetPartialPayoffInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTIALPAYOFFIND$6, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType)get_store().find_element_user(SCHEDULEINFO$8, 0);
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
            return get_store().count_elements(SCHEDULEINFO$8) != 0;
        }
    }
    
    /**
     * Sets the "ScheduleInfo" element
     */
    public void setScheduleInfo(com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType scheduleInfo)
    {
        generatedSetterHelperImpl(scheduleInfo, SCHEDULEINFO$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType)get_store().add_element_user(SCHEDULEINFO$8);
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
            get_store().remove_element(SCHEDULEINFO$8, 0);
        }
    }
}
