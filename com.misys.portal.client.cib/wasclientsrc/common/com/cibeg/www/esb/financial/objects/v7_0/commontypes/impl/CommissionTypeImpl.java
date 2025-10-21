/*
 * XML Type:  CommissionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.commontypes.impl;
/**
 * An XML CommissionType(@http://www.cibeg.com/esb/financial/objects/v7.0/commontypes).
 *
 * This is a complex type.
 */
public class CommissionTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionType
{
    private static final long serialVersionUID = 1L;
    
    public CommissionTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CURAMT$0 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName COMMISSIONTYPE$2 = 
        new javax.xml.namespace.QName("", "CommissionType");
    private static final javax.xml.namespace.QName COMMISSIONRATE$4 = 
        new javax.xml.namespace.QName("", "CommissionRate");
    private static final javax.xml.namespace.QName NEWCOMMISSIONRATE$6 = 
        new javax.xml.namespace.QName("", "NewCommissionRate");
    private static final javax.xml.namespace.QName COMMISSIONWAIVER$8 = 
        new javax.xml.namespace.QName("", "CommissionWaiver");
    private static final javax.xml.namespace.QName COMMISSIONPAYMETHOD$10 = 
        new javax.xml.namespace.QName("", "CommissionPayMethod");
    private static final javax.xml.namespace.QName COMMISSIONCALCMETHOD$12 = 
        new javax.xml.namespace.QName("", "CommissionCalcMethod");
    private static final javax.xml.namespace.QName COMMISSIONFREQ$14 = 
        new javax.xml.namespace.QName("", "CommissionFreq");
    private static final javax.xml.namespace.QName DUEDT$16 = 
        new javax.xml.namespace.QName("", "DueDt");
    
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$0, 0);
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
            return get_store().count_elements(CURAMT$0) != 0;
        }
    }
    
    /**
     * Sets the "CurAmt" element
     */
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType curAmt)
    {
        generatedSetterHelperImpl(curAmt, CURAMT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$0);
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
            get_store().remove_element(CURAMT$0, 0);
        }
    }
    
    /**
     * Gets the "CommissionType" element
     */
    public java.lang.String getCommissionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionType" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CommissionTypeOpenEnumType xgetCommissionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CommissionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CommissionTypeOpenEnumType)get_store().find_element_user(COMMISSIONTYPE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionType" element
     */
    public boolean isSetCommissionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONTYPE$2) != 0;
        }
    }
    
    /**
     * Sets the "CommissionType" element
     */
    public void setCommissionType(java.lang.String commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONTYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONTYPE$2);
            }
            target.setStringValue(commissionType);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionType" element
     */
    public void xsetCommissionType(com.cibeg.www.esb.common.v7_0.enums.CommissionTypeOpenEnumType commissionType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CommissionTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CommissionTypeOpenEnumType)get_store().find_element_user(COMMISSIONTYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CommissionTypeOpenEnumType)get_store().add_element_user(COMMISSIONTYPE$2);
            }
            target.set(commissionType);
        }
    }
    
    /**
     * Unsets the "CommissionType" element
     */
    public void unsetCommissionType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONTYPE$2, 0);
        }
    }
    
    /**
     * Gets array of all "CommissionRate" elements
     */
    public java.math.BigDecimal[] getCommissionRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONRATE$4, targetList);
            java.math.BigDecimal[] result = new java.math.BigDecimal[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigDecimalValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CommissionRate" element
     */
    public java.math.BigDecimal getCommissionRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CommissionRate" elements
     */
    public org.apache.xmlbeans.XmlDecimal[] xgetCommissionRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(COMMISSIONRATE$4, targetList);
            org.apache.xmlbeans.XmlDecimal[] result = new org.apache.xmlbeans.XmlDecimal[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CommissionRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetCommissionRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(COMMISSIONRATE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CommissionRate" element
     */
    public int sizeOfCommissionRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONRATE$4);
        }
    }
    
    /**
     * Sets array of all "CommissionRate" element
     */
    public void setCommissionRateArray(java.math.BigDecimal[] commissionRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionRateArray, COMMISSIONRATE$4);
        }
    }
    
    /**
     * Sets ith "CommissionRate" element
     */
    public void setCommissionRateArray(int i, java.math.BigDecimal commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONRATE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setBigDecimalValue(commissionRate);
        }
    }
    
    /**
     * Sets (as xml) array of all "CommissionRate" element
     */
    public void xsetCommissionRateArray(org.apache.xmlbeans.XmlDecimal[]commissionRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(commissionRateArray, COMMISSIONRATE$4);
        }
    }
    
    /**
     * Sets (as xml) ith "CommissionRate" element
     */
    public void xsetCommissionRateArray(int i, org.apache.xmlbeans.XmlDecimal commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(COMMISSIONRATE$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(commissionRate);
        }
    }
    
    /**
     * Inserts the value as the ith "CommissionRate" element
     */
    public void insertCommissionRate(int i, java.math.BigDecimal commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(COMMISSIONRATE$4, i);
            target.setBigDecimalValue(commissionRate);
        }
    }
    
    /**
     * Appends the value as the last "CommissionRate" element
     */
    public void addCommissionRate(java.math.BigDecimal commissionRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONRATE$4);
            target.setBigDecimalValue(commissionRate);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionRate" element
     */
    public org.apache.xmlbeans.XmlDecimal insertNewCommissionRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().insert_element_user(COMMISSIONRATE$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionRate" element
     */
    public org.apache.xmlbeans.XmlDecimal addNewCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(COMMISSIONRATE$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "CommissionRate" element
     */
    public void removeCommissionRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONRATE$4, i);
        }
    }
    
    /**
     * Gets the "NewCommissionRate" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewCommissionRateType getNewCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewCommissionRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewCommissionRateType)get_store().find_element_user(NEWCOMMISSIONRATE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NewCommissionRate" element
     */
    public boolean isSetNewCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEWCOMMISSIONRATE$6) != 0;
        }
    }
    
    /**
     * Sets the "NewCommissionRate" element
     */
    public void setNewCommissionRate(com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewCommissionRateType newCommissionRate)
    {
        generatedSetterHelperImpl(newCommissionRate, NEWCOMMISSIONRATE$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NewCommissionRate" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewCommissionRateType addNewNewCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewCommissionRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.NewCommissionRateType)get_store().add_element_user(NEWCOMMISSIONRATE$6);
            return target;
        }
    }
    
    /**
     * Unsets the "NewCommissionRate" element
     */
    public void unsetNewCommissionRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEWCOMMISSIONRATE$6, 0);
        }
    }
    
    /**
     * Gets the "CommissionWaiver" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionWaiverType getCommissionWaiver()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionWaiverType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionWaiverType)get_store().find_element_user(COMMISSIONWAIVER$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CommissionWaiver" element
     */
    public boolean isSetCommissionWaiver()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONWAIVER$8) != 0;
        }
    }
    
    /**
     * Sets the "CommissionWaiver" element
     */
    public void setCommissionWaiver(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionWaiverType commissionWaiver)
    {
        generatedSetterHelperImpl(commissionWaiver, COMMISSIONWAIVER$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CommissionWaiver" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionWaiverType addNewCommissionWaiver()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionWaiverType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CommissionWaiverType)get_store().add_element_user(COMMISSIONWAIVER$8);
            return target;
        }
    }
    
    /**
     * Unsets the "CommissionWaiver" element
     */
    public void unsetCommissionWaiver()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONWAIVER$8, 0);
        }
    }
    
    /**
     * Gets the "CommissionPayMethod" element
     */
    public java.lang.String getCommissionPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONPAYMETHOD$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionPayMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.CommissionPayMethodEnumType xgetCommissionPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CommissionPayMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CommissionPayMethodEnumType)get_store().find_element_user(COMMISSIONPAYMETHOD$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionPayMethod" element
     */
    public boolean isSetCommissionPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONPAYMETHOD$10) != 0;
        }
    }
    
    /**
     * Sets the "CommissionPayMethod" element
     */
    public void setCommissionPayMethod(java.lang.String commissionPayMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONPAYMETHOD$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONPAYMETHOD$10);
            }
            target.setStringValue(commissionPayMethod);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionPayMethod" element
     */
    public void xsetCommissionPayMethod(com.cibeg.www.esb.common.v7_0.enums.CommissionPayMethodEnumType commissionPayMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.CommissionPayMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.CommissionPayMethodEnumType)get_store().find_element_user(COMMISSIONPAYMETHOD$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.CommissionPayMethodEnumType)get_store().add_element_user(COMMISSIONPAYMETHOD$10);
            }
            target.set(commissionPayMethod);
        }
    }
    
    /**
     * Unsets the "CommissionPayMethod" element
     */
    public void unsetCommissionPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONPAYMETHOD$10, 0);
        }
    }
    
    /**
     * Gets the "CommissionCalcMethod" element
     */
    public java.lang.String getCommissionCalcMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCALCMETHOD$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionCalcMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType xgetCommissionCalcMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType)get_store().find_element_user(COMMISSIONCALCMETHOD$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionCalcMethod" element
     */
    public boolean isSetCommissionCalcMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONCALCMETHOD$12) != 0;
        }
    }
    
    /**
     * Sets the "CommissionCalcMethod" element
     */
    public void setCommissionCalcMethod(java.lang.String commissionCalcMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONCALCMETHOD$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONCALCMETHOD$12);
            }
            target.setStringValue(commissionCalcMethod);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionCalcMethod" element
     */
    public void xsetCommissionCalcMethod(com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType commissionCalcMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType)get_store().find_element_user(COMMISSIONCALCMETHOD$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType)get_store().add_element_user(COMMISSIONCALCMETHOD$12);
            }
            target.set(commissionCalcMethod);
        }
    }
    
    /**
     * Unsets the "CommissionCalcMethod" element
     */
    public void unsetCommissionCalcMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONCALCMETHOD$12, 0);
        }
    }
    
    /**
     * Gets the "CommissionFreq" element
     */
    public java.lang.String getCommissionFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONFREQ$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CommissionFreq" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.InterestFrequencyOpenEnumType xgetCommissionFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.InterestFrequencyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.InterestFrequencyOpenEnumType)get_store().find_element_user(COMMISSIONFREQ$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "CommissionFreq" element
     */
    public boolean isSetCommissionFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMMISSIONFREQ$14) != 0;
        }
    }
    
    /**
     * Sets the "CommissionFreq" element
     */
    public void setCommissionFreq(java.lang.String commissionFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMMISSIONFREQ$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMMISSIONFREQ$14);
            }
            target.setStringValue(commissionFreq);
        }
    }
    
    /**
     * Sets (as xml) the "CommissionFreq" element
     */
    public void xsetCommissionFreq(com.cibeg.www.esb.common.v7_0.enums.InterestFrequencyOpenEnumType commissionFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.InterestFrequencyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.InterestFrequencyOpenEnumType)get_store().find_element_user(COMMISSIONFREQ$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.InterestFrequencyOpenEnumType)get_store().add_element_user(COMMISSIONFREQ$14);
            }
            target.set(commissionFreq);
        }
    }
    
    /**
     * Unsets the "CommissionFreq" element
     */
    public void unsetCommissionFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMMISSIONFREQ$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$16, 0);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "DueDt" element
     */
    public boolean isSetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DUEDT$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DUEDT$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DUEDT$16);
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
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(DUEDT$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(DUEDT$16);
            }
            target.set(dueDt);
        }
    }
    
    /**
     * Unsets the "DueDt" element
     */
    public void unsetDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DUEDT$16, 0);
        }
    }
}
