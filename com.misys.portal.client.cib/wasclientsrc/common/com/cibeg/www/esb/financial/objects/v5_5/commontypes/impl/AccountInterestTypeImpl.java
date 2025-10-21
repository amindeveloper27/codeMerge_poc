/*
 * XML Type:  AccountInterestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML AccountInterestType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class AccountInterestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType
{
    private static final long serialVersionUID = 1L;
    
    public AccountInterestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INTFREQ$0 = 
        new javax.xml.namespace.QName("", "IntFreq");
    private static final javax.xml.namespace.QName INTRATE$2 = 
        new javax.xml.namespace.QName("", "IntRate");
    private static final javax.xml.namespace.QName NEWINTRATE$4 = 
        new javax.xml.namespace.QName("", "NewIntRate");
    private static final javax.xml.namespace.QName INTRATETYPE$6 = 
        new javax.xml.namespace.QName("", "IntRateType");
    private static final javax.xml.namespace.QName INTBASIS$8 = 
        new javax.xml.namespace.QName("", "IntBasis");
    private static final javax.xml.namespace.QName INTAMT$10 = 
        new javax.xml.namespace.QName("", "IntAmt");
    private static final javax.xml.namespace.QName INTDUEDT$12 = 
        new javax.xml.namespace.QName("", "IntDueDt");
    private static final javax.xml.namespace.QName INTPAYMETHOD$14 = 
        new javax.xml.namespace.QName("", "IntPayMethod");
    private static final javax.xml.namespace.QName INTCOLLMETHOD$16 = 
        new javax.xml.namespace.QName("", "IntCollMethod");
    private static final javax.xml.namespace.QName INTKEY$18 = 
        new javax.xml.namespace.QName("", "IntKey");
    private static final javax.xml.namespace.QName INTSPREAD$20 = 
        new javax.xml.namespace.QName("", "IntSpread");
    private static final javax.xml.namespace.QName NEWINTSPREAD$22 = 
        new javax.xml.namespace.QName("", "NewIntSpread");
    private static final javax.xml.namespace.QName PENALTYSPREAD$24 = 
        new javax.xml.namespace.QName("", "PenaltySpread");
    private static final javax.xml.namespace.QName PENALTYRATE$26 = 
        new javax.xml.namespace.QName("", "PenaltyRate");
    private static final javax.xml.namespace.QName ACCRUALMETHOD$28 = 
        new javax.xml.namespace.QName("", "AccrualMethod");
    private static final javax.xml.namespace.QName YIELDMETHODIND$30 = 
        new javax.xml.namespace.QName("", "YieldMethodInd");
    private static final javax.xml.namespace.QName DEFAULTRATEIND$32 = 
        new javax.xml.namespace.QName("", "DefaultRateInd");
    
    
    /**
     * Gets the "IntFreq" element
     */
    public java.lang.String getIntFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTFREQ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntFreq" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.InterestFrequencyOpenEnumType xgetIntFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InterestFrequencyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InterestFrequencyOpenEnumType)get_store().find_element_user(INTFREQ$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntFreq" element
     */
    public boolean isSetIntFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTFREQ$0) != 0;
        }
    }
    
    /**
     * Sets the "IntFreq" element
     */
    public void setIntFreq(java.lang.String intFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTFREQ$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTFREQ$0);
            }
            target.setStringValue(intFreq);
        }
    }
    
    /**
     * Sets (as xml) the "IntFreq" element
     */
    public void xsetIntFreq(com.cibeg.www.esb.common.v5_5.enums.InterestFrequencyOpenEnumType intFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InterestFrequencyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InterestFrequencyOpenEnumType)get_store().find_element_user(INTFREQ$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.InterestFrequencyOpenEnumType)get_store().add_element_user(INTFREQ$0);
            }
            target.set(intFreq);
        }
    }
    
    /**
     * Unsets the "IntFreq" element
     */
    public void unsetIntFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTFREQ$0, 0);
        }
    }
    
    /**
     * Gets array of all "IntRate" elements
     */
    public java.math.BigDecimal[] getIntRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTRATE$2, targetList);
            java.math.BigDecimal[] result = new java.math.BigDecimal[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getBigDecimalValue();
            return result;
        }
    }
    
    /**
     * Gets ith "IntRate" element
     */
    public java.math.BigDecimal getIntRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "IntRate" elements
     */
    public org.apache.xmlbeans.XmlDecimal[] xgetIntRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(INTRATE$2, targetList);
            org.apache.xmlbeans.XmlDecimal[] result = new org.apache.xmlbeans.XmlDecimal[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetIntRateArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "IntRate" element
     */
    public int sizeOfIntRateArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRATE$2);
        }
    }
    
    /**
     * Sets array of all "IntRate" element
     */
    public void setIntRateArray(java.math.BigDecimal[] intRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(intRateArray, INTRATE$2);
        }
    }
    
    /**
     * Sets ith "IntRate" element
     */
    public void setIntRateArray(int i, java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Sets (as xml) array of all "IntRate" element
     */
    public void xsetIntRateArray(org.apache.xmlbeans.XmlDecimal[]intRateArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(intRateArray, INTRATE$2);
        }
    }
    
    /**
     * Sets (as xml) ith "IntRate" element
     */
    public void xsetIntRateArray(int i, org.apache.xmlbeans.XmlDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(intRate);
        }
    }
    
    /**
     * Inserts the value as the ith "IntRate" element
     */
    public void insertIntRate(int i, java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(INTRATE$2, i);
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Appends the value as the last "IntRate" element
     */
    public void addIntRate(java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATE$2);
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal insertNewIntRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().insert_element_user(INTRATE$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal addNewIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(INTRATE$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "IntRate" element
     */
    public void removeIntRate(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRATE$2, i);
        }
    }
    
    /**
     * Gets the "NewIntRate" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntRateType getNewIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntRateType)get_store().find_element_user(NEWINTRATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NewIntRate" element
     */
    public boolean isSetNewIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEWINTRATE$4) != 0;
        }
    }
    
    /**
     * Sets the "NewIntRate" element
     */
    public void setNewIntRate(com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntRateType newIntRate)
    {
        generatedSetterHelperImpl(newIntRate, NEWINTRATE$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NewIntRate" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntRateType addNewNewIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntRateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntRateType)get_store().add_element_user(NEWINTRATE$4);
            return target;
        }
    }
    
    /**
     * Unsets the "NewIntRate" element
     */
    public void unsetNewIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEWINTRATE$4, 0);
        }
    }
    
    /**
     * Gets the "IntRateType" element
     */
    public java.lang.String getIntRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATETYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntRateType" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetIntRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(INTRATETYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntRateType" element
     */
    public boolean isSetIntRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRATETYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "IntRateType" element
     */
    public void setIntRateType(java.lang.String intRateType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATETYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATETYPE$6);
            }
            target.setStringValue(intRateType);
        }
    }
    
    /**
     * Sets (as xml) the "IntRateType" element
     */
    public void xsetIntRateType(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type intRateType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().find_element_user(INTRATETYPE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type)get_store().add_element_user(INTRATETYPE$6);
            }
            target.set(intRateType);
        }
    }
    
    /**
     * Unsets the "IntRateType" element
     */
    public void unsetIntRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRATETYPE$6, 0);
        }
    }
    
    /**
     * Gets the "IntBasis" element
     */
    public java.lang.String getIntBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTBASIS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntBasis" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C15Type xgetIntBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(INTBASIS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntBasis" element
     */
    public boolean isSetIntBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTBASIS$8) != 0;
        }
    }
    
    /**
     * Sets the "IntBasis" element
     */
    public void setIntBasis(java.lang.String intBasis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTBASIS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTBASIS$8);
            }
            target.setStringValue(intBasis);
        }
    }
    
    /**
     * Sets (as xml) the "IntBasis" element
     */
    public void xsetIntBasis(com.cibeg.www.esb.common.v5_5.simpletypes.C15Type intBasis)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(INTBASIS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().add_element_user(INTBASIS$8);
            }
            target.set(intBasis);
        }
    }
    
    /**
     * Unsets the "IntBasis" element
     */
    public void unsetIntBasis()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTBASIS$8, 0);
        }
    }
    
    /**
     * Gets the "IntAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getIntAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(INTAMT$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IntAmt" element
     */
    public boolean isSetIntAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTAMT$10) != 0;
        }
    }
    
    /**
     * Sets the "IntAmt" element
     */
    public void setIntAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType intAmt)
    {
        generatedSetterHelperImpl(intAmt, INTAMT$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "IntAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewIntAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(INTAMT$10);
            return target;
        }
    }
    
    /**
     * Unsets the "IntAmt" element
     */
    public void unsetIntAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTAMT$10, 0);
        }
    }
    
    /**
     * Gets the "IntDueDt" element
     */
    public java.util.Calendar getIntDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTDUEDT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntDueDt" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetIntDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(INTDUEDT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntDueDt" element
     */
    public boolean isSetIntDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTDUEDT$12) != 0;
        }
    }
    
    /**
     * Sets the "IntDueDt" element
     */
    public void setIntDueDt(java.util.Calendar intDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTDUEDT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTDUEDT$12);
            }
            target.setCalendarValue(intDueDt);
        }
    }
    
    /**
     * Sets (as xml) the "IntDueDt" element
     */
    public void xsetIntDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType intDueDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().find_element_user(INTDUEDT$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.DateType)get_store().add_element_user(INTDUEDT$12);
            }
            target.set(intDueDt);
        }
    }
    
    /**
     * Unsets the "IntDueDt" element
     */
    public void unsetIntDueDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTDUEDT$12, 0);
        }
    }
    
    /**
     * Gets the "IntPayMethod" element
     */
    public java.lang.String getIntPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTPAYMETHOD$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntPayMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.IntPayMethodOpenEnum xgetIntPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.IntPayMethodOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.IntPayMethodOpenEnum)get_store().find_element_user(INTPAYMETHOD$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntPayMethod" element
     */
    public boolean isSetIntPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTPAYMETHOD$14) != 0;
        }
    }
    
    /**
     * Sets the "IntPayMethod" element
     */
    public void setIntPayMethod(java.lang.String intPayMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTPAYMETHOD$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTPAYMETHOD$14);
            }
            target.setStringValue(intPayMethod);
        }
    }
    
    /**
     * Sets (as xml) the "IntPayMethod" element
     */
    public void xsetIntPayMethod(com.cibeg.www.esb.common.v5_5.enums.IntPayMethodOpenEnum intPayMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.IntPayMethodOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.IntPayMethodOpenEnum)get_store().find_element_user(INTPAYMETHOD$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.IntPayMethodOpenEnum)get_store().add_element_user(INTPAYMETHOD$14);
            }
            target.set(intPayMethod);
        }
    }
    
    /**
     * Unsets the "IntPayMethod" element
     */
    public void unsetIntPayMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTPAYMETHOD$14, 0);
        }
    }
    
    /**
     * Gets the "IntCollMethod" element
     */
    public java.lang.String getIntCollMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTCOLLMETHOD$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntCollMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.InterestCollectionMethodOpenEnumType xgetIntCollMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InterestCollectionMethodOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InterestCollectionMethodOpenEnumType)get_store().find_element_user(INTCOLLMETHOD$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntCollMethod" element
     */
    public boolean isSetIntCollMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTCOLLMETHOD$16) != 0;
        }
    }
    
    /**
     * Sets the "IntCollMethod" element
     */
    public void setIntCollMethod(java.lang.String intCollMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTCOLLMETHOD$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTCOLLMETHOD$16);
            }
            target.setStringValue(intCollMethod);
        }
    }
    
    /**
     * Sets (as xml) the "IntCollMethod" element
     */
    public void xsetIntCollMethod(com.cibeg.www.esb.common.v5_5.enums.InterestCollectionMethodOpenEnumType intCollMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.InterestCollectionMethodOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.InterestCollectionMethodOpenEnumType)get_store().find_element_user(INTCOLLMETHOD$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.InterestCollectionMethodOpenEnumType)get_store().add_element_user(INTCOLLMETHOD$16);
            }
            target.set(intCollMethod);
        }
    }
    
    /**
     * Unsets the "IntCollMethod" element
     */
    public void unsetIntCollMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTCOLLMETHOD$16, 0);
        }
    }
    
    /**
     * Gets the "IntKey" element
     */
    public java.lang.String getIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTKEY$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntKey" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C15Type xgetIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(INTKEY$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntKey" element
     */
    public boolean isSetIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTKEY$18) != 0;
        }
    }
    
    /**
     * Sets the "IntKey" element
     */
    public void setIntKey(java.lang.String intKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTKEY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTKEY$18);
            }
            target.setStringValue(intKey);
        }
    }
    
    /**
     * Sets (as xml) the "IntKey" element
     */
    public void xsetIntKey(com.cibeg.www.esb.common.v5_5.simpletypes.C15Type intKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(INTKEY$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().add_element_user(INTKEY$18);
            }
            target.set(intKey);
        }
    }
    
    /**
     * Unsets the "IntKey" element
     */
    public void unsetIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTKEY$18, 0);
        }
    }
    
    /**
     * Gets the "IntSpread" element
     */
    public java.lang.String getIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTSPREAD$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntSpread" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C15Type xgetIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(INTSPREAD$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntSpread" element
     */
    public boolean isSetIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTSPREAD$20) != 0;
        }
    }
    
    /**
     * Sets the "IntSpread" element
     */
    public void setIntSpread(java.lang.String intSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTSPREAD$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTSPREAD$20);
            }
            target.setStringValue(intSpread);
        }
    }
    
    /**
     * Sets (as xml) the "IntSpread" element
     */
    public void xsetIntSpread(com.cibeg.www.esb.common.v5_5.simpletypes.C15Type intSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(INTSPREAD$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().add_element_user(INTSPREAD$20);
            }
            target.set(intSpread);
        }
    }
    
    /**
     * Unsets the "IntSpread" element
     */
    public void unsetIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTSPREAD$20, 0);
        }
    }
    
    /**
     * Gets the "NewIntSpread" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntSpreadType getNewIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntSpreadType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntSpreadType)get_store().find_element_user(NEWINTSPREAD$22, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "NewIntSpread" element
     */
    public boolean isSetNewIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEWINTSPREAD$22) != 0;
        }
    }
    
    /**
     * Sets the "NewIntSpread" element
     */
    public void setNewIntSpread(com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntSpreadType newIntSpread)
    {
        generatedSetterHelperImpl(newIntSpread, NEWINTSPREAD$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NewIntSpread" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntSpreadType addNewNewIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntSpreadType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.NewIntSpreadType)get_store().add_element_user(NEWINTSPREAD$22);
            return target;
        }
    }
    
    /**
     * Unsets the "NewIntSpread" element
     */
    public void unsetNewIntSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEWINTSPREAD$22, 0);
        }
    }
    
    /**
     * Gets the "PenaltySpread" element
     */
    public java.lang.String getPenaltySpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENALTYSPREAD$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PenaltySpread" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.C15Type xgetPenaltySpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(PENALTYSPREAD$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "PenaltySpread" element
     */
    public boolean isSetPenaltySpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PENALTYSPREAD$24) != 0;
        }
    }
    
    /**
     * Sets the "PenaltySpread" element
     */
    public void setPenaltySpread(java.lang.String penaltySpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENALTYSPREAD$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PENALTYSPREAD$24);
            }
            target.setStringValue(penaltySpread);
        }
    }
    
    /**
     * Sets (as xml) the "PenaltySpread" element
     */
    public void xsetPenaltySpread(com.cibeg.www.esb.common.v5_5.simpletypes.C15Type penaltySpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().find_element_user(PENALTYSPREAD$24, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.C15Type)get_store().add_element_user(PENALTYSPREAD$24);
            }
            target.set(penaltySpread);
        }
    }
    
    /**
     * Unsets the "PenaltySpread" element
     */
    public void unsetPenaltySpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PENALTYSPREAD$24, 0);
        }
    }
    
    /**
     * Gets the "PenaltyRate" element
     */
    public java.math.BigDecimal getPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENALTYRATE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "PenaltyRate" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(PENALTYRATE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "PenaltyRate" element
     */
    public boolean isSetPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PENALTYRATE$26) != 0;
        }
    }
    
    /**
     * Sets the "PenaltyRate" element
     */
    public void setPenaltyRate(java.math.BigDecimal penaltyRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PENALTYRATE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PENALTYRATE$26);
            }
            target.setBigDecimalValue(penaltyRate);
        }
    }
    
    /**
     * Sets (as xml) the "PenaltyRate" element
     */
    public void xsetPenaltyRate(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type penaltyRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().find_element_user(PENALTYRATE$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type)get_store().add_element_user(PENALTYRATE$26);
            }
            target.set(penaltyRate);
        }
    }
    
    /**
     * Unsets the "PenaltyRate" element
     */
    public void unsetPenaltyRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PENALTYRATE$26, 0);
        }
    }
    
    /**
     * Gets the "AccrualMethod" element
     */
    public java.lang.String getAccrualMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCRUALMETHOD$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AccrualMethod" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.AccrualMethodEnumType xgetAccrualMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AccrualMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AccrualMethodEnumType)get_store().find_element_user(ACCRUALMETHOD$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "AccrualMethod" element
     */
    public boolean isSetAccrualMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCRUALMETHOD$28) != 0;
        }
    }
    
    /**
     * Sets the "AccrualMethod" element
     */
    public void setAccrualMethod(java.lang.String accrualMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCRUALMETHOD$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCRUALMETHOD$28);
            }
            target.setStringValue(accrualMethod);
        }
    }
    
    /**
     * Sets (as xml) the "AccrualMethod" element
     */
    public void xsetAccrualMethod(com.cibeg.www.esb.common.v5_5.enums.AccrualMethodEnumType accrualMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.AccrualMethodEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.AccrualMethodEnumType)get_store().find_element_user(ACCRUALMETHOD$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.AccrualMethodEnumType)get_store().add_element_user(ACCRUALMETHOD$28);
            }
            target.set(accrualMethod);
        }
    }
    
    /**
     * Unsets the "AccrualMethod" element
     */
    public void unsetAccrualMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCRUALMETHOD$28, 0);
        }
    }
    
    /**
     * Gets the "YieldMethodInd" element
     */
    public boolean getYieldMethodInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(YIELDMETHODIND$30, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "YieldMethodInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetYieldMethodInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(YIELDMETHODIND$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "YieldMethodInd" element
     */
    public boolean isSetYieldMethodInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(YIELDMETHODIND$30) != 0;
        }
    }
    
    /**
     * Sets the "YieldMethodInd" element
     */
    public void setYieldMethodInd(boolean yieldMethodInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(YIELDMETHODIND$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(YIELDMETHODIND$30);
            }
            target.setBooleanValue(yieldMethodInd);
        }
    }
    
    /**
     * Sets (as xml) the "YieldMethodInd" element
     */
    public void xsetYieldMethodInd(org.apache.xmlbeans.XmlBoolean yieldMethodInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(YIELDMETHODIND$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(YIELDMETHODIND$30);
            }
            target.set(yieldMethodInd);
        }
    }
    
    /**
     * Unsets the "YieldMethodInd" element
     */
    public void unsetYieldMethodInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(YIELDMETHODIND$30, 0);
        }
    }
    
    /**
     * Gets the "DefaultRateInd" element
     */
    public boolean getDefaultRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEFAULTRATEIND$32, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "DefaultRateInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetDefaultRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(DEFAULTRATEIND$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "DefaultRateInd" element
     */
    public boolean isSetDefaultRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEFAULTRATEIND$32) != 0;
        }
    }
    
    /**
     * Sets the "DefaultRateInd" element
     */
    public void setDefaultRateInd(boolean defaultRateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEFAULTRATEIND$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEFAULTRATEIND$32);
            }
            target.setBooleanValue(defaultRateInd);
        }
    }
    
    /**
     * Sets (as xml) the "DefaultRateInd" element
     */
    public void xsetDefaultRateInd(org.apache.xmlbeans.XmlBoolean defaultRateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(DEFAULTRATEIND$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(DEFAULTRATEIND$32);
            }
            target.set(defaultRateInd);
        }
    }
    
    /**
     * Unsets the "DefaultRateInd" element
     */
    public void unsetDefaultRateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEFAULTRATEIND$32, 0);
        }
    }
}
