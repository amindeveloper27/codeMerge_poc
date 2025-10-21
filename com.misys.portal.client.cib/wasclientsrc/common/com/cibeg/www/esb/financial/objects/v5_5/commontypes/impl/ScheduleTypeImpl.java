/*
 * XML Type:  ScheduleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML ScheduleType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class ScheduleTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.ScheduleType
{
    private static final long serialVersionUID = 1L;
    
    public ScheduleTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TYPE$0 = 
        new javax.xml.namespace.QName("", "Type");
    private static final javax.xml.namespace.QName DATE$2 = 
        new javax.xml.namespace.QName("", "Date");
    private static final javax.xml.namespace.QName CURAMT$4 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName DIARYACTION$6 = 
        new javax.xml.namespace.QName("", "DiaryAction");
    private static final javax.xml.namespace.QName RATE$8 = 
        new javax.xml.namespace.QName("", "Rate");
    private static final javax.xml.namespace.QName NUM$10 = 
        new javax.xml.namespace.QName("", "Num");
    private static final javax.xml.namespace.QName FREQ$12 = 
        new javax.xml.namespace.QName("", "Freq");
    private static final javax.xml.namespace.QName CAPITALIZEDINTIND$14 = 
        new javax.xml.namespace.QName("", "CapitalizedIntInd");
    private static final javax.xml.namespace.QName CHARGE$16 = 
        new javax.xml.namespace.QName("", "Charge");
    
    
    /**
     * Gets the "Type" element
     */
    public java.lang.String getType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Type" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum xgetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum)get_store().find_element_user(TYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Type" element
     */
    public boolean isSetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "Type" element
     */
    public void setType(java.lang.String type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TYPE$0);
            }
            target.setStringValue(type);
        }
    }
    
    /**
     * Sets (as xml) the "Type" element
     */
    public void xsetType(com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum type)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum)get_store().find_element_user(TYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.ScheduleTypeOpenEnum)get_store().add_element_user(TYPE$0);
            }
            target.set(type);
        }
    }
    
    /**
     * Unsets the "Type" element
     */
    public void unsetType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TYPE$0, 0);
        }
    }
    
    /**
     * Gets the "Date" element
     */
    public java.util.Calendar getDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "Date" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DATE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Date" element
     */
    public boolean isSetDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DATE$2) != 0;
        }
    }
    
    /**
     * Sets the "Date" element
     */
    public void setDate(java.util.Calendar date)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DATE$2);
            }
            target.setCalendarValue(date);
        }
    }
    
    /**
     * Sets (as xml) the "Date" element
     */
    public void xsetDate(com.cibeg.www.esb.common.v5_5.simpletypes.DateType date)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(DATE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(DATE$2);
            }
            target.set(date);
        }
    }
    
    /**
     * Unsets the "Date" element
     */
    public void unsetDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DATE$2, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(CURAMT$4, 0);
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
            return get_store().count_elements(CURAMT$4) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(CURAMT$4);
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
            get_store().remove_element(CURAMT$4, 0);
        }
    }
    
    /**
     * Gets the "DiaryAction" element
     */
    public java.lang.String getDiaryAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIARYACTION$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DiaryAction" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetDiaryAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DIARYACTION$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "DiaryAction" element
     */
    public boolean isSetDiaryAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DIARYACTION$6) != 0;
        }
    }
    
    /**
     * Sets the "DiaryAction" element
     */
    public void setDiaryAction(java.lang.String diaryAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DIARYACTION$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DIARYACTION$6);
            }
            target.setStringValue(diaryAction);
        }
    }
    
    /**
     * Sets (as xml) the "DiaryAction" element
     */
    public void xsetDiaryAction(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type diaryAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().find_element_user(DIARYACTION$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type)get_store().add_element_user(DIARYACTION$6);
            }
            target.set(diaryAction);
        }
    }
    
    /**
     * Unsets the "DiaryAction" element
     */
    public void unsetDiaryAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DIARYACTION$6, 0);
        }
    }
    
    /**
     * Gets the "Rate" element
     */
    public java.math.BigDecimal getRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Rate" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(RATE$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Rate" element
     */
    public boolean isSetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATE$8) != 0;
        }
    }
    
    /**
     * Sets the "Rate" element
     */
    public void setRate(java.math.BigDecimal rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATE$8);
            }
            target.setBigDecimalValue(rate);
        }
    }
    
    /**
     * Sets (as xml) the "Rate" element
     */
    public void xsetRate(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(RATE$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(RATE$8);
            }
            target.set(rate);
        }
    }
    
    /**
     * Unsets the "Rate" element
     */
    public void unsetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATE$8, 0);
        }
    }
    
    /**
     * Gets the "Num" element
     */
    public java.lang.String getNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUM$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Num" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(NUM$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "Num" element
     */
    public boolean isSetNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NUM$10) != 0;
        }
    }
    
    /**
     * Sets the "Num" element
     */
    public void setNum(java.lang.String num)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUM$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUM$10);
            }
            target.setStringValue(num);
        }
    }
    
    /**
     * Sets (as xml) the "Num" element
     */
    public void xsetNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type num)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().find_element_user(NUM$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type)get_store().add_element_user(NUM$10);
            }
            target.set(num);
        }
    }
    
    /**
     * Unsets the "Num" element
     */
    public void unsetNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NUM$10, 0);
        }
    }
    
    /**
     * Gets the "Freq" element
     */
    public java.lang.String getFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Freq" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType xgetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType)get_store().find_element_user(FREQ$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Freq" element
     */
    public boolean isSetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FREQ$12) != 0;
        }
    }
    
    /**
     * Sets the "Freq" element
     */
    public void setFreq(java.lang.String freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FREQ$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FREQ$12);
            }
            target.setStringValue(freq);
        }
    }
    
    /**
     * Sets (as xml) the "Freq" element
     */
    public void xsetFreq(com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType freq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType)get_store().find_element_user(FREQ$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.FreqType)get_store().add_element_user(FREQ$12);
            }
            target.set(freq);
        }
    }
    
    /**
     * Unsets the "Freq" element
     */
    public void unsetFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FREQ$12, 0);
        }
    }
    
    /**
     * Gets the "CapitalizedIntInd" element
     */
    public boolean getCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAPITALIZEDINTIND$14, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CapitalizedIntInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CAPITALIZEDINTIND$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CapitalizedIntInd" element
     */
    public boolean isSetCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAPITALIZEDINTIND$14) != 0;
        }
    }
    
    /**
     * Sets the "CapitalizedIntInd" element
     */
    public void setCapitalizedIntInd(boolean capitalizedIntInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CAPITALIZEDINTIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CAPITALIZEDINTIND$14);
            }
            target.setBooleanValue(capitalizedIntInd);
        }
    }
    
    /**
     * Sets (as xml) the "CapitalizedIntInd" element
     */
    public void xsetCapitalizedIntInd(org.apache.xmlbeans.XmlBoolean capitalizedIntInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(CAPITALIZEDINTIND$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(CAPITALIZEDINTIND$14);
            }
            target.set(capitalizedIntInd);
        }
    }
    
    /**
     * Unsets the "CapitalizedIntInd" element
     */
    public void unsetCapitalizedIntInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAPITALIZEDINTIND$14, 0);
        }
    }
    
    /**
     * Gets the "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType getCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().find_element_user(CHARGE$16, 0);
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
            return get_store().count_elements(CHARGE$16) != 0;
        }
    }
    
    /**
     * Sets the "Charge" element
     */
    public void setCharge(com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType charge)
    {
        generatedSetterHelperImpl(charge, CHARGE$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType addNewCharge()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType)get_store().add_element_user(CHARGE$16);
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
            get_store().remove_element(CHARGE$16, 0);
        }
    }
}
