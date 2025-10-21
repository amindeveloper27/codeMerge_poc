/*
 * XML Type:  IntRateDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account.impl;
/**
 * An XML IntRateDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public class IntRateDataTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.account.IntRateDataType
{
    private static final long serialVersionUID = 1L;
    
    public IntRateDataTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RATEMATRIXTIER$0 = 
        new javax.xml.namespace.QName("", "RateMatrixTier");
    private static final javax.xml.namespace.QName LOWCURAMT$2 = 
        new javax.xml.namespace.QName("", "LowCurAmt");
    private static final javax.xml.namespace.QName LOWWAIVEIND$4 = 
        new javax.xml.namespace.QName("", "LowWaiveInd");
    private static final javax.xml.namespace.QName INTRATECATEGORY$6 = 
        new javax.xml.namespace.QName("", "IntRateCategory");
    private static final javax.xml.namespace.QName DESC$8 = 
        new javax.xml.namespace.QName("", "Desc");
    private static final javax.xml.namespace.QName BASEDONCODE$10 = 
        new javax.xml.namespace.QName("", "BasedOnCode");
    private static final javax.xml.namespace.QName BASEDONVALUE$12 = 
        new javax.xml.namespace.QName("", "BasedOnValue");
    private static final javax.xml.namespace.QName ACCRUALFREQUENCY$14 = 
        new javax.xml.namespace.QName("", "AccrualFrequency");
    private static final javax.xml.namespace.QName ACCRUALMETHOD$16 = 
        new javax.xml.namespace.QName("", "AccrualMethod");
    private static final javax.xml.namespace.QName DAILYACCRUAL$18 = 
        new javax.xml.namespace.QName("", "DailyAccrual");
    private static final javax.xml.namespace.QName CAPFREQUENCY$20 = 
        new javax.xml.namespace.QName("", "CapFrequency");
    private static final javax.xml.namespace.QName INTRATETYPE$22 = 
        new javax.xml.namespace.QName("", "IntRateType");
    private static final javax.xml.namespace.QName COMPOUNDIND$24 = 
        new javax.xml.namespace.QName("", "CompoundInd");
    private static final javax.xml.namespace.QName EFFDT$26 = 
        new javax.xml.namespace.QName("", "EffDt");
    private static final javax.xml.namespace.QName EXPDT$28 = 
        new javax.xml.namespace.QName("", "ExpDt");
    private static final javax.xml.namespace.QName TIERAMTTYPE$30 = 
        new javax.xml.namespace.QName("", "TierAmtType");
    private static final javax.xml.namespace.QName TAXCODE$32 = 
        new javax.xml.namespace.QName("", "TaxCode");
    private static final javax.xml.namespace.QName CHARGECODE$34 = 
        new javax.xml.namespace.QName("", "ChargeCode");
    private static final javax.xml.namespace.QName BALTYPE$36 = 
        new javax.xml.namespace.QName("", "BalType");
    private static final javax.xml.namespace.QName CALCTYPE$38 = 
        new javax.xml.namespace.QName("", "CalcType");
    
    
    /**
     * Gets array of all "RateMatrixTier" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType[] getRateMatrixTierArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RATEMATRIXTIER$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType[] result = new com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RateMatrixTier" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType getRateMatrixTierArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType)get_store().find_element_user(RATEMATRIXTIER$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RateMatrixTier" element
     */
    public int sizeOfRateMatrixTierArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATEMATRIXTIER$0);
        }
    }
    
    /**
     * Sets array of all "RateMatrixTier" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRateMatrixTierArray(com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType[] rateMatrixTierArray)
    {
        check_orphaned();
        arraySetterHelper(rateMatrixTierArray, RATEMATRIXTIER$0);
    }
    
    /**
     * Sets ith "RateMatrixTier" element
     */
    public void setRateMatrixTierArray(int i, com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType rateMatrixTier)
    {
        generatedSetterHelperImpl(rateMatrixTier, RATEMATRIXTIER$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RateMatrixTier" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType insertNewRateMatrixTier(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType)get_store().insert_element_user(RATEMATRIXTIER$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RateMatrixTier" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType addNewRateMatrixTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType)get_store().add_element_user(RATEMATRIXTIER$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "RateMatrixTier" element
     */
    public void removeRateMatrixTier(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATEMATRIXTIER$0, i);
        }
    }
    
    /**
     * Gets the "LowCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getLowCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(LOWCURAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LowCurAmt" element
     */
    public boolean isSetLowCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOWCURAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "LowCurAmt" element
     */
    public void setLowCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType lowCurAmt)
    {
        generatedSetterHelperImpl(lowCurAmt, LOWCURAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LowCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewLowCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(LOWCURAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LowCurAmt" element
     */
    public void unsetLowCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOWCURAMT$2, 0);
        }
    }
    
    /**
     * Gets the "LowWaiveInd" element
     */
    public boolean getLowWaiveInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOWWAIVEIND$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "LowWaiveInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetLowWaiveInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LOWWAIVEIND$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "LowWaiveInd" element
     */
    public boolean isSetLowWaiveInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOWWAIVEIND$4) != 0;
        }
    }
    
    /**
     * Sets the "LowWaiveInd" element
     */
    public void setLowWaiveInd(boolean lowWaiveInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOWWAIVEIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOWWAIVEIND$4);
            }
            target.setBooleanValue(lowWaiveInd);
        }
    }
    
    /**
     * Sets (as xml) the "LowWaiveInd" element
     */
    public void xsetLowWaiveInd(org.apache.xmlbeans.XmlBoolean lowWaiveInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LOWWAIVEIND$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(LOWWAIVEIND$4);
            }
            target.set(lowWaiveInd);
        }
    }
    
    /**
     * Unsets the "LowWaiveInd" element
     */
    public void unsetLowWaiveInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOWWAIVEIND$4, 0);
        }
    }
    
    /**
     * Gets the "IntRateCategory" element
     */
    public java.lang.String getIntRateCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATECATEGORY$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntRateCategory" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetIntRateCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(INTRATECATEGORY$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntRateCategory" element
     */
    public boolean isSetIntRateCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTRATECATEGORY$6) != 0;
        }
    }
    
    /**
     * Sets the "IntRateCategory" element
     */
    public void setIntRateCategory(java.lang.String intRateCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATECATEGORY$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATECATEGORY$6);
            }
            target.setStringValue(intRateCategory);
        }
    }
    
    /**
     * Sets (as xml) the "IntRateCategory" element
     */
    public void xsetIntRateCategory(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type intRateCategory)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(INTRATECATEGORY$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(INTRATECATEGORY$6);
            }
            target.set(intRateCategory);
        }
    }
    
    /**
     * Unsets the "IntRateCategory" element
     */
    public void unsetIntRateCategory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTRATECATEGORY$6, 0);
        }
    }
    
    /**
     * Gets the "Desc" element
     */
    public java.lang.String getDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Desc" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(DESC$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Desc" element
     */
    public boolean isSetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DESC$8) != 0;
        }
    }
    
    /**
     * Sets the "Desc" element
     */
    public void setDesc(java.lang.String desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DESC$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DESC$8);
            }
            target.setStringValue(desc);
        }
    }
    
    /**
     * Sets (as xml) the "Desc" element
     */
    public void xsetDesc(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type desc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(DESC$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(DESC$8);
            }
            target.set(desc);
        }
    }
    
    /**
     * Unsets the "Desc" element
     */
    public void unsetDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DESC$8, 0);
        }
    }
    
    /**
     * Gets the "BasedOnCode" element
     */
    public java.lang.String getBasedOnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDONCODE$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BasedOnCode" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.BasedOnCodeOpenEnumType xgetBasedOnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.BasedOnCodeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.BasedOnCodeOpenEnumType)get_store().find_element_user(BASEDONCODE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BasedOnCode" element
     */
    public boolean isSetBasedOnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BASEDONCODE$10) != 0;
        }
    }
    
    /**
     * Sets the "BasedOnCode" element
     */
    public void setBasedOnCode(java.lang.String basedOnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDONCODE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BASEDONCODE$10);
            }
            target.setStringValue(basedOnCode);
        }
    }
    
    /**
     * Sets (as xml) the "BasedOnCode" element
     */
    public void xsetBasedOnCode(com.cibeg.www.esb.common.v6_0.enums.BasedOnCodeOpenEnumType basedOnCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.BasedOnCodeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.BasedOnCodeOpenEnumType)get_store().find_element_user(BASEDONCODE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.BasedOnCodeOpenEnumType)get_store().add_element_user(BASEDONCODE$10);
            }
            target.set(basedOnCode);
        }
    }
    
    /**
     * Unsets the "BasedOnCode" element
     */
    public void unsetBasedOnCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BASEDONCODE$10, 0);
        }
    }
    
    /**
     * Gets the "BasedOnValue" element
     */
    public java.math.BigDecimal getBasedOnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDONVALUE$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "BasedOnValue" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetBasedOnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(BASEDONVALUE$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "BasedOnValue" element
     */
    public boolean isSetBasedOnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BASEDONVALUE$12) != 0;
        }
    }
    
    /**
     * Sets the "BasedOnValue" element
     */
    public void setBasedOnValue(java.math.BigDecimal basedOnValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BASEDONVALUE$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BASEDONVALUE$12);
            }
            target.setBigDecimalValue(basedOnValue);
        }
    }
    
    /**
     * Sets (as xml) the "BasedOnValue" element
     */
    public void xsetBasedOnValue(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type basedOnValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().find_element_user(BASEDONVALUE$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type)get_store().add_element_user(BASEDONVALUE$12);
            }
            target.set(basedOnValue);
        }
    }
    
    /**
     * Unsets the "BasedOnValue" element
     */
    public void unsetBasedOnValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BASEDONVALUE$12, 0);
        }
    }
    
    /**
     * Gets the "AccrualFrequency" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType getAccrualFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType)get_store().find_element_user(ACCRUALFREQUENCY$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AccrualFrequency" element
     */
    public boolean isSetAccrualFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCRUALFREQUENCY$14) != 0;
        }
    }
    
    /**
     * Sets the "AccrualFrequency" element
     */
    public void setAccrualFrequency(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType accrualFrequency)
    {
        generatedSetterHelperImpl(accrualFrequency, ACCRUALFREQUENCY$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AccrualFrequency" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType addNewAccrualFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType)get_store().add_element_user(ACCRUALFREQUENCY$14);
            return target;
        }
    }
    
    /**
     * Unsets the "AccrualFrequency" element
     */
    public void unsetAccrualFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCRUALFREQUENCY$14, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCRUALMETHOD$16, 0);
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
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetAccrualMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(ACCRUALMETHOD$16, 0);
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
            return get_store().count_elements(ACCRUALMETHOD$16) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCRUALMETHOD$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCRUALMETHOD$16);
            }
            target.setStringValue(accrualMethod);
        }
    }
    
    /**
     * Sets (as xml) the "AccrualMethod" element
     */
    public void xsetAccrualMethod(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type accrualMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(ACCRUALMETHOD$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(ACCRUALMETHOD$16);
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
            get_store().remove_element(ACCRUALMETHOD$16, 0);
        }
    }
    
    /**
     * Gets the "DailyAccrual" element
     */
    public java.lang.String getDailyAccrual()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAILYACCRUAL$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DailyAccrual" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType xgetDailyAccrual()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType)get_store().find_element_user(DAILYACCRUAL$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "DailyAccrual" element
     */
    public boolean isSetDailyAccrual()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DAILYACCRUAL$18) != 0;
        }
    }
    
    /**
     * Sets the "DailyAccrual" element
     */
    public void setDailyAccrual(java.lang.String dailyAccrual)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DAILYACCRUAL$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DAILYACCRUAL$18);
            }
            target.setStringValue(dailyAccrual);
        }
    }
    
    /**
     * Sets (as xml) the "DailyAccrual" element
     */
    public void xsetDailyAccrual(com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType dailyAccrual)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType)get_store().find_element_user(DAILYACCRUAL$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType)get_store().add_element_user(DAILYACCRUAL$18);
            }
            target.set(dailyAccrual);
        }
    }
    
    /**
     * Unsets the "DailyAccrual" element
     */
    public void unsetDailyAccrual()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DAILYACCRUAL$18, 0);
        }
    }
    
    /**
     * Gets the "CapFrequency" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType getCapFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType)get_store().find_element_user(CAPFREQUENCY$20, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CapFrequency" element
     */
    public boolean isSetCapFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CAPFREQUENCY$20) != 0;
        }
    }
    
    /**
     * Sets the "CapFrequency" element
     */
    public void setCapFrequency(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType capFrequency)
    {
        generatedSetterHelperImpl(capFrequency, CAPFREQUENCY$20, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CapFrequency" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType addNewCapFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecurRuleType)get_store().add_element_user(CAPFREQUENCY$20);
            return target;
        }
    }
    
    /**
     * Unsets the "CapFrequency" element
     */
    public void unsetCapFrequency()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CAPFREQUENCY$20, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATETYPE$22, 0);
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
    public com.cibeg.www.esb.common.v6_0.enums.IntRateTypeOpenEnumType xgetIntRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.IntRateTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.IntRateTypeOpenEnumType)get_store().find_element_user(INTRATETYPE$22, 0);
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
            return get_store().count_elements(INTRATETYPE$22) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATETYPE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATETYPE$22);
            }
            target.setStringValue(intRateType);
        }
    }
    
    /**
     * Sets (as xml) the "IntRateType" element
     */
    public void xsetIntRateType(com.cibeg.www.esb.common.v6_0.enums.IntRateTypeOpenEnumType intRateType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.IntRateTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.IntRateTypeOpenEnumType)get_store().find_element_user(INTRATETYPE$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.IntRateTypeOpenEnumType)get_store().add_element_user(INTRATETYPE$22);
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
            get_store().remove_element(INTRATETYPE$22, 0);
        }
    }
    
    /**
     * Gets the "CompoundInd" element
     */
    public boolean getCompoundInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPOUNDIND$24, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompoundInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCompoundInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPOUNDIND$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompoundInd" element
     */
    public boolean isSetCompoundInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPOUNDIND$24) != 0;
        }
    }
    
    /**
     * Sets the "CompoundInd" element
     */
    public void setCompoundInd(boolean compoundInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPOUNDIND$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPOUNDIND$24);
            }
            target.setBooleanValue(compoundInd);
        }
    }
    
    /**
     * Sets (as xml) the "CompoundInd" element
     */
    public void xsetCompoundInd(org.apache.xmlbeans.XmlBoolean compoundInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPOUNDIND$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(COMPOUNDIND$24);
            }
            target.set(compoundInd);
        }
    }
    
    /**
     * Unsets the "CompoundInd" element
     */
    public void unsetCompoundInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPOUNDIND$24, 0);
        }
    }
    
    /**
     * Gets the "EffDt" element
     */
    public java.util.Calendar getEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(EFFDT$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "EffDt" element
     */
    public boolean isSetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EFFDT$26) != 0;
        }
    }
    
    /**
     * Sets the "EffDt" element
     */
    public void setEffDt(java.util.Calendar effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EFFDT$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EFFDT$26);
            }
            target.setCalendarValue(effDt);
        }
    }
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    public void xsetEffDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType effDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().find_element_user(EFFDT$26, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.DateType)get_store().add_element_user(EFFDT$26);
            }
            target.set(effDt);
        }
    }
    
    /**
     * Unsets the "EffDt" element
     */
    public void unsetEffDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EFFDT$26, 0);
        }
    }
    
    /**
     * Gets the "ExpDt" element
     */
    public java.lang.String getExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType xgetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExpDt" element
     */
    public boolean isSetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXPDT$28) != 0;
        }
    }
    
    /**
     * Sets the "ExpDt" element
     */
    public void setExpDt(java.lang.String expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXPDT$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXPDT$28);
            }
            target.setStringValue(expDt);
        }
    }
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    public void xsetExpDt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType expDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().find_element_user(EXPDT$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.ExpiryDateType)get_store().add_element_user(EXPDT$28);
            }
            target.set(expDt);
        }
    }
    
    /**
     * Unsets the "ExpDt" element
     */
    public void unsetExpDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXPDT$28, 0);
        }
    }
    
    /**
     * Gets the "TierAmtType" element
     */
    public java.lang.String getTierAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIERAMTTYPE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TierAmtType" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetTierAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(TIERAMTTYPE$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "TierAmtType" element
     */
    public boolean isSetTierAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIERAMTTYPE$30) != 0;
        }
    }
    
    /**
     * Sets the "TierAmtType" element
     */
    public void setTierAmtType(java.lang.String tierAmtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIERAMTTYPE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIERAMTTYPE$30);
            }
            target.setStringValue(tierAmtType);
        }
    }
    
    /**
     * Sets (as xml) the "TierAmtType" element
     */
    public void xsetTierAmtType(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type tierAmtType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().find_element_user(TIERAMTTYPE$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.C80Type)get_store().add_element_user(TIERAMTTYPE$30);
            }
            target.set(tierAmtType);
        }
    }
    
    /**
     * Unsets the "TierAmtType" element
     */
    public void unsetTierAmtType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIERAMTTYPE$30, 0);
        }
    }
    
    /**
     * Gets the "TaxCode" element
     */
    public java.lang.String getTaxCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXCODE$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TaxCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type xgetTaxCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type)get_store().find_element_user(TAXCODE$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "TaxCode" element
     */
    public boolean isSetTaxCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXCODE$32) != 0;
        }
    }
    
    /**
     * Sets the "TaxCode" element
     */
    public void setTaxCode(java.lang.String taxCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXCODE$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXCODE$32);
            }
            target.setStringValue(taxCode);
        }
    }
    
    /**
     * Sets (as xml) the "TaxCode" element
     */
    public void xsetTaxCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type taxCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type)get_store().find_element_user(TAXCODE$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type)get_store().add_element_user(TAXCODE$32);
            }
            target.set(taxCode);
        }
    }
    
    /**
     * Unsets the "TaxCode" element
     */
    public void unsetTaxCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXCODE$32, 0);
        }
    }
    
    /**
     * Gets the "ChargeCode" element
     */
    public java.lang.String getChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECODE$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargeCode" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(CHARGECODE$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargeCode" element
     */
    public boolean isSetChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGECODE$34) != 0;
        }
    }
    
    /**
     * Sets the "ChargeCode" element
     */
    public void setChargeCode(java.lang.String chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGECODE$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGECODE$34);
            }
            target.setStringValue(chargeCode);
        }
    }
    
    /**
     * Sets (as xml) the "ChargeCode" element
     */
    public void xsetChargeCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type chargeCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().find_element_user(CHARGECODE$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type)get_store().add_element_user(CHARGECODE$34);
            }
            target.set(chargeCode);
        }
    }
    
    /**
     * Unsets the "ChargeCode" element
     */
    public void unsetChargeCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGECODE$34, 0);
        }
    }
    
    /**
     * Gets the "BalType" element
     */
    public java.lang.String getBalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALTYPE$36, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BalType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.InterestBalanceTypeEnumType xgetBalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.InterestBalanceTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.InterestBalanceTypeEnumType)get_store().find_element_user(BALTYPE$36, 0);
            return target;
        }
    }
    
    /**
     * True if has "BalType" element
     */
    public boolean isSetBalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BALTYPE$36) != 0;
        }
    }
    
    /**
     * Sets the "BalType" element
     */
    public void setBalType(java.lang.String balType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BALTYPE$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BALTYPE$36);
            }
            target.setStringValue(balType);
        }
    }
    
    /**
     * Sets (as xml) the "BalType" element
     */
    public void xsetBalType(com.cibeg.www.esb.common.v6_0.enums.InterestBalanceTypeEnumType balType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.InterestBalanceTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.InterestBalanceTypeEnumType)get_store().find_element_user(BALTYPE$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.InterestBalanceTypeEnumType)get_store().add_element_user(BALTYPE$36);
            }
            target.set(balType);
        }
    }
    
    /**
     * Unsets the "BalType" element
     */
    public void unsetBalType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BALTYPE$36, 0);
        }
    }
    
    /**
     * Gets the "CalcType" element
     */
    public java.lang.String getCalcType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCTYPE$38, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CalcType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.CalculationTypeEnumType xgetCalcType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CalculationTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CalculationTypeEnumType)get_store().find_element_user(CALCTYPE$38, 0);
            return target;
        }
    }
    
    /**
     * True if has "CalcType" element
     */
    public boolean isSetCalcType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CALCTYPE$38) != 0;
        }
    }
    
    /**
     * Sets the "CalcType" element
     */
    public void setCalcType(java.lang.String calcType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCTYPE$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CALCTYPE$38);
            }
            target.setStringValue(calcType);
        }
    }
    
    /**
     * Sets (as xml) the "CalcType" element
     */
    public void xsetCalcType(com.cibeg.www.esb.common.v6_0.enums.CalculationTypeEnumType calcType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.CalculationTypeEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.CalculationTypeEnumType)get_store().find_element_user(CALCTYPE$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.CalculationTypeEnumType)get_store().add_element_user(CALCTYPE$38);
            }
            target.set(calcType);
        }
    }
    
    /**
     * Unsets the "CalcType" element
     */
    public void unsetCalcType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CALCTYPE$38, 0);
        }
    }
}
