/*
 * XML Type:  FeeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.FeeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments.impl;
/**
 * An XML FeeType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public class FeeTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.payments.FeeType
{
    
    public FeeTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FEETYPE$0 = 
        new javax.xml.namespace.QName("", "FeeType");
    private static final javax.xml.namespace.QName CURAMT$2 = 
        new javax.xml.namespace.QName("", "CurAmt");
    private static final javax.xml.namespace.QName RATE$4 = 
        new javax.xml.namespace.QName("", "Rate");
    private static final javax.xml.namespace.QName MINCURAMT$6 = 
        new javax.xml.namespace.QName("", "MinCurAmt");
    private static final javax.xml.namespace.QName MAXCURAMT$8 = 
        new javax.xml.namespace.QName("", "MaxCurAmt");
    private static final javax.xml.namespace.QName FEEPLAN$10 = 
        new javax.xml.namespace.QName("", "FeePlan");
    private static final javax.xml.namespace.QName WAIVEFEEIND$12 = 
        new javax.xml.namespace.QName("", "WaiveFeeInd");
    private static final javax.xml.namespace.QName ACCTNUM$14 = 
        new javax.xml.namespace.QName("", "AcctNum");
    
    
    /**
     * Gets the "FeeType" element
     */
    public java.lang.String getFeeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEETYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FeeType" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.FeeTypeOpenEnumType xgetFeeType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FeeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FeeTypeOpenEnumType)get_store().find_element_user(FEETYPE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "FeeType" element
     */
    public void setFeeType(java.lang.String feeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEETYPE$0);
            }
            target.setStringValue(feeType);
        }
    }
    
    /**
     * Sets (as xml) the "FeeType" element
     */
    public void xsetFeeType(com.cibeg.www.esb.common.v2_0.enums.FeeTypeOpenEnumType feeType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.FeeTypeOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.FeeTypeOpenEnumType)get_store().find_element_user(FEETYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.FeeTypeOpenEnumType)get_store().add_element_user(FEETYPE$0);
            }
            target.set(feeType);
        }
    }
    
    /**
     * Gets the "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$2, 0);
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
    public void setCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType curAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(CURAMT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$2);
            }
            target.set(curAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(CURAMT$2);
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
     * Gets the "Rate" element
     */
    public java.math.BigDecimal getRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$4, 0);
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
    public org.apache.xmlbeans.XmlDecimal xgetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(RATE$4, 0);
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
            return get_store().count_elements(RATE$4) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATE$4);
            }
            target.setBigDecimalValue(rate);
        }
    }
    
    /**
     * Sets (as xml) the "Rate" element
     */
    public void xsetRate(org.apache.xmlbeans.XmlDecimal rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(RATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(RATE$4);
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
            get_store().remove_element(RATE$4, 0);
        }
    }
    
    /**
     * Gets the "MinCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getMinCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(MINCURAMT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MinCurAmt" element
     */
    public boolean isSetMinCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MINCURAMT$6) != 0;
        }
    }
    
    /**
     * Sets the "MinCurAmt" element
     */
    public void setMinCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType minCurAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(MINCURAMT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(MINCURAMT$6);
            }
            target.set(minCurAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "MinCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewMinCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(MINCURAMT$6);
            return target;
        }
    }
    
    /**
     * Unsets the "MinCurAmt" element
     */
    public void unsetMinCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MINCURAMT$6, 0);
        }
    }
    
    /**
     * Gets the "MaxCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getMaxCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(MAXCURAMT$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MaxCurAmt" element
     */
    public boolean isSetMaxCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAXCURAMT$8) != 0;
        }
    }
    
    /**
     * Sets the "MaxCurAmt" element
     */
    public void setMaxCurAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType maxCurAmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().find_element_user(MAXCURAMT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(MAXCURAMT$8);
            }
            target.set(maxCurAmt);
        }
    }
    
    /**
     * Appends and returns a new empty "MaxCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewMaxCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType)get_store().add_element_user(MAXCURAMT$8);
            return target;
        }
    }
    
    /**
     * Unsets the "MaxCurAmt" element
     */
    public void unsetMaxCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAXCURAMT$8, 0);
        }
    }
    
    /**
     * Gets the "FeePlan" element
     */
    public java.lang.String getFeePlan()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEEPLAN$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FeePlan" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.C80Type xgetFeePlan()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(FEEPLAN$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "FeePlan" element
     */
    public boolean isSetFeePlan()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FEEPLAN$10) != 0;
        }
    }
    
    /**
     * Sets the "FeePlan" element
     */
    public void setFeePlan(java.lang.String feePlan)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FEEPLAN$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FEEPLAN$10);
            }
            target.setStringValue(feePlan);
        }
    }
    
    /**
     * Sets (as xml) the "FeePlan" element
     */
    public void xsetFeePlan(com.cibeg.www.esb.common.v2_0.simpletypes.C80Type feePlan)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.C80Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().find_element_user(FEEPLAN$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.C80Type)get_store().add_element_user(FEEPLAN$10);
            }
            target.set(feePlan);
        }
    }
    
    /**
     * Unsets the "FeePlan" element
     */
    public void unsetFeePlan()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FEEPLAN$10, 0);
        }
    }
    
    /**
     * Gets the "WaiveFeeInd" element
     */
    public boolean getWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAIVEFEEIND$12, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "WaiveFeeInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(WAIVEFEEIND$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "WaiveFeeInd" element
     */
    public boolean isSetWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(WAIVEFEEIND$12) != 0;
        }
    }
    
    /**
     * Sets the "WaiveFeeInd" element
     */
    public void setWaiveFeeInd(boolean waiveFeeInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(WAIVEFEEIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(WAIVEFEEIND$12);
            }
            target.setBooleanValue(waiveFeeInd);
        }
    }
    
    /**
     * Sets (as xml) the "WaiveFeeInd" element
     */
    public void xsetWaiveFeeInd(org.apache.xmlbeans.XmlBoolean waiveFeeInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(WAIVEFEEIND$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(WAIVEFEEIND$12);
            }
            target.set(waiveFeeInd);
        }
    }
    
    /**
     * Unsets the "WaiveFeeInd" element
     */
    public void unsetWaiveFeeInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(WAIVEFEEIND$12, 0);
        }
    }
    
    /**
     * Gets the "AcctNum" element
     */
    public java.lang.String getAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "AcctNum" element
     */
    public boolean isSetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTNUM$14) != 0;
        }
    }
    
    /**
     * Sets the "AcctNum" element
     */
    public void setAcctNum(java.lang.String acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACCTNUM$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACCTNUM$14);
            }
            target.setStringValue(acctNum);
        }
    }
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    public void xsetAcctNum(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType acctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().find_element_user(ACCTNUM$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType)get_store().add_element_user(ACCTNUM$14);
            }
            target.set(acctNum);
        }
    }
    
    /**
     * Unsets the "AcctNum" element
     */
    public void unsetAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTNUM$14, 0);
        }
    }
}
