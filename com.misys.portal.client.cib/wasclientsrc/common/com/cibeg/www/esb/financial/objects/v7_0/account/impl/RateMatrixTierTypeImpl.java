/*
 * XML Type:  RateMatrixTierType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.account.impl;
/**
 * An XML RateMatrixTierType(@http://www.cibeg.com/esb/financial/objects/v7.0/Account).
 *
 * This is a complex type.
 */
public class RateMatrixTierTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType
{
    private static final long serialVersionUID = 1L;
    
    public RateMatrixTierTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TIER$0 = 
        new javax.xml.namespace.QName("", "Tier");
    private static final javax.xml.namespace.QName HIGHCURAMT$2 = 
        new javax.xml.namespace.QName("", "HighCurAmt");
    private static final javax.xml.namespace.QName TERM$4 = 
        new javax.xml.namespace.QName("", "Term");
    private static final javax.xml.namespace.QName RATE$6 = 
        new javax.xml.namespace.QName("", "Rate");
    private static final javax.xml.namespace.QName MARGIN$8 = 
        new javax.xml.namespace.QName("", "Margin");
    private static final javax.xml.namespace.QName MARGINOPERAND$10 = 
        new javax.xml.namespace.QName("", "MarginOperand");
    private static final javax.xml.namespace.QName INTAPY$12 = 
        new javax.xml.namespace.QName("", "IntAPY");
    private static final javax.xml.namespace.QName INTAPR$14 = 
        new javax.xml.namespace.QName("", "IntAPR");
    private static final javax.xml.namespace.QName INTBASE$16 = 
        new javax.xml.namespace.QName("", "IntBase");
    private static final javax.xml.namespace.QName MAXRATE$18 = 
        new javax.xml.namespace.QName("", "MaxRate");
    private static final javax.xml.namespace.QName MINRATE$20 = 
        new javax.xml.namespace.QName("", "MinRate");
    
    
    /**
     * Gets the "Tier" element
     */
    public java.lang.String getTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIER$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Tier" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C32Type xgetTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C32Type)get_store().find_element_user(TIER$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Tier" element
     */
    public boolean isSetTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIER$0) != 0;
        }
    }
    
    /**
     * Sets the "Tier" element
     */
    public void setTier(java.lang.String tier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIER$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIER$0);
            }
            target.setStringValue(tier);
        }
    }
    
    /**
     * Sets (as xml) the "Tier" element
     */
    public void xsetTier(com.cibeg.www.esb.common.v7_0.simpletypes.C32Type tier)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C32Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C32Type)get_store().find_element_user(TIER$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C32Type)get_store().add_element_user(TIER$0);
            }
            target.set(tier);
        }
    }
    
    /**
     * Unsets the "Tier" element
     */
    public void unsetTier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIER$0, 0);
        }
    }
    
    /**
     * Gets the "HighCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getHighCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().find_element_user(HIGHCURAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "HighCurAmt" element
     */
    public boolean isSetHighCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(HIGHCURAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "HighCurAmt" element
     */
    public void setHighCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType highCurAmt)
    {
        generatedSetterHelperImpl(highCurAmt, HIGHCURAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "HighCurAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewHighCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType)get_store().add_element_user(HIGHCURAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "HighCurAmt" element
     */
    public void unsetHighCurAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(HIGHCURAMT$2, 0);
        }
    }
    
    /**
     * Gets the "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TermType getTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TermType)get_store().find_element_user(TERM$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Term" element
     */
    public boolean isSetTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TERM$4) != 0;
        }
    }
    
    /**
     * Sets the "Term" element
     */
    public void setTerm(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TermType term)
    {
        generatedSetterHelperImpl(term, TERM$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Term" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TermType addNewTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TermType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TermType)get_store().add_element_user(TERM$4);
            return target;
        }
    }
    
    /**
     * Unsets the "Term" element
     */
    public void unsetTerm()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TERM$4, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$6, 0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(RATE$6, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATE$6);
            }
            target.setBigDecimalValue(rate);
        }
    }
    
    /**
     * Sets (as xml) the "Rate" element
     */
    public void xsetRate(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type rate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(RATE$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().add_element_user(RATE$6);
            }
            target.set(rate);
        }
    }
    
    /**
     * Gets the "Margin" element
     */
    public java.math.BigDecimal getMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARGIN$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Margin" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(MARGIN$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "Margin" element
     */
    public boolean isSetMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MARGIN$8) != 0;
        }
    }
    
    /**
     * Sets the "Margin" element
     */
    public void setMargin(java.math.BigDecimal margin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARGIN$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARGIN$8);
            }
            target.setBigDecimalValue(margin);
        }
    }
    
    /**
     * Sets (as xml) the "Margin" element
     */
    public void xsetMargin(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type margin)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(MARGIN$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().add_element_user(MARGIN$8);
            }
            target.set(margin);
        }
    }
    
    /**
     * Unsets the "Margin" element
     */
    public void unsetMargin()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MARGIN$8, 0);
        }
    }
    
    /**
     * Gets the "MarginOperand" element
     */
    public java.lang.String getMarginOperand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARGINOPERAND$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "MarginOperand" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.MarginOperandOpenEnumType xgetMarginOperand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.MarginOperandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.MarginOperandOpenEnumType)get_store().find_element_user(MARGINOPERAND$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "MarginOperand" element
     */
    public boolean isSetMarginOperand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MARGINOPERAND$10) != 0;
        }
    }
    
    /**
     * Sets the "MarginOperand" element
     */
    public void setMarginOperand(java.lang.String marginOperand)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MARGINOPERAND$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MARGINOPERAND$10);
            }
            target.setStringValue(marginOperand);
        }
    }
    
    /**
     * Sets (as xml) the "MarginOperand" element
     */
    public void xsetMarginOperand(com.cibeg.www.esb.common.v7_0.enums.MarginOperandOpenEnumType marginOperand)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.MarginOperandOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.MarginOperandOpenEnumType)get_store().find_element_user(MARGINOPERAND$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.MarginOperandOpenEnumType)get_store().add_element_user(MARGINOPERAND$10);
            }
            target.set(marginOperand);
        }
    }
    
    /**
     * Unsets the "MarginOperand" element
     */
    public void unsetMarginOperand()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MARGINOPERAND$10, 0);
        }
    }
    
    /**
     * Gets the "IntAPY" element
     */
    public java.math.BigDecimal getIntAPY()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTAPY$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntAPY" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetIntAPY()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(INTAPY$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntAPY" element
     */
    public boolean isSetIntAPY()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTAPY$12) != 0;
        }
    }
    
    /**
     * Sets the "IntAPY" element
     */
    public void setIntAPY(java.math.BigDecimal intAPY)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTAPY$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTAPY$12);
            }
            target.setBigDecimalValue(intAPY);
        }
    }
    
    /**
     * Sets (as xml) the "IntAPY" element
     */
    public void xsetIntAPY(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type intAPY)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(INTAPY$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().add_element_user(INTAPY$12);
            }
            target.set(intAPY);
        }
    }
    
    /**
     * Unsets the "IntAPY" element
     */
    public void unsetIntAPY()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTAPY$12, 0);
        }
    }
    
    /**
     * Gets the "IntAPR" element
     */
    public java.math.BigDecimal getIntAPR()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTAPR$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntAPR" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetIntAPR()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(INTAPR$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntAPR" element
     */
    public boolean isSetIntAPR()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTAPR$14) != 0;
        }
    }
    
    /**
     * Sets the "IntAPR" element
     */
    public void setIntAPR(java.math.BigDecimal intAPR)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTAPR$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTAPR$14);
            }
            target.setBigDecimalValue(intAPR);
        }
    }
    
    /**
     * Sets (as xml) the "IntAPR" element
     */
    public void xsetIntAPR(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type intAPR)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(INTAPR$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().add_element_user(INTAPR$14);
            }
            target.set(intAPR);
        }
    }
    
    /**
     * Unsets the "IntAPR" element
     */
    public void unsetIntAPR()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTAPR$14, 0);
        }
    }
    
    /**
     * Gets the "IntBase" element
     */
    public java.lang.String getIntBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTBASE$16, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntBase" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetIntBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(INTBASE$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntBase" element
     */
    public boolean isSetIntBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTBASE$16) != 0;
        }
    }
    
    /**
     * Sets the "IntBase" element
     */
    public void setIntBase(java.lang.String intBase)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTBASE$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTBASE$16);
            }
            target.setStringValue(intBase);
        }
    }
    
    /**
     * Sets (as xml) the "IntBase" element
     */
    public void xsetIntBase(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type intBase)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(INTBASE$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().add_element_user(INTBASE$16);
            }
            target.set(intBase);
        }
    }
    
    /**
     * Unsets the "IntBase" element
     */
    public void unsetIntBase()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTBASE$16, 0);
        }
    }
    
    /**
     * Gets the "MaxRate" element
     */
    public java.math.BigDecimal getMaxRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXRATE$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "MaxRate" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetMaxRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(MAXRATE$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "MaxRate" element
     */
    public boolean isSetMaxRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAXRATE$18) != 0;
        }
    }
    
    /**
     * Sets the "MaxRate" element
     */
    public void setMaxRate(java.math.BigDecimal maxRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MAXRATE$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MAXRATE$18);
            }
            target.setBigDecimalValue(maxRate);
        }
    }
    
    /**
     * Sets (as xml) the "MaxRate" element
     */
    public void xsetMaxRate(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type maxRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(MAXRATE$18, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().add_element_user(MAXRATE$18);
            }
            target.set(maxRate);
        }
    }
    
    /**
     * Unsets the "MaxRate" element
     */
    public void unsetMaxRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAXRATE$18, 0);
        }
    }
    
    /**
     * Gets the "MinRate" element
     */
    public java.math.BigDecimal getMinRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MINRATE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "MinRate" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetMinRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(MINRATE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "MinRate" element
     */
    public boolean isSetMinRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MINRATE$20) != 0;
        }
    }
    
    /**
     * Sets the "MinRate" element
     */
    public void setMinRate(java.math.BigDecimal minRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MINRATE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MINRATE$20);
            }
            target.setBigDecimalValue(minRate);
        }
    }
    
    /**
     * Sets (as xml) the "MinRate" element
     */
    public void xsetMinRate(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type minRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().find_element_user(MINRATE$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type)get_store().add_element_user(MINRATE$20);
            }
            target.set(minRate);
        }
    }
    
    /**
     * Unsets the "MinRate" element
     */
    public void unsetMinRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MINRATE$20, 0);
        }
    }
}
