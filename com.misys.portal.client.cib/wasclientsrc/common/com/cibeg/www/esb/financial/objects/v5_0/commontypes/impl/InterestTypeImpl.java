/*
 * XML Type:  InterestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.InterestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML InterestType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class InterestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.InterestType
{
    private static final long serialVersionUID = 1L;
    
    public InterestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INTFREQ$0 = 
        new javax.xml.namespace.QName("", "IntFreq");
    private static final javax.xml.namespace.QName INTRATETYPE$2 = 
        new javax.xml.namespace.QName("", "IntRateType");
    private static final javax.xml.namespace.QName INTRATE$4 = 
        new javax.xml.namespace.QName("", "IntRate");
    
    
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
    public com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType xgetIntFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType)get_store().find_element_user(INTFREQ$0, 0);
            return target;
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
    public void xsetIntFreq(com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType intFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType)get_store().find_element_user(INTFREQ$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType)get_store().add_element_user(INTFREQ$0);
            }
            target.set(intFreq);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATETYPE$2, 0);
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
    public com.cibeg.www.esb.common.v5_0.simpletypes.C15Type xgetIntRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C15Type)get_store().find_element_user(INTRATETYPE$2, 0);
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
            return get_store().count_elements(INTRATETYPE$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATETYPE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATETYPE$2);
            }
            target.setStringValue(intRateType);
        }
    }
    
    /**
     * Sets (as xml) the "IntRateType" element
     */
    public void xsetIntRateType(com.cibeg.www.esb.common.v5_0.simpletypes.C15Type intRateType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.C15Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.C15Type)get_store().find_element_user(INTRATETYPE$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.C15Type)get_store().add_element_user(INTRATETYPE$2);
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
            get_store().remove_element(INTRATETYPE$2, 0);
        }
    }
    
    /**
     * Gets the "IntRate" element
     */
    public java.math.BigDecimal getIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetIntRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "IntRate" element
     */
    public void setIntRate(java.math.BigDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTRATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTRATE$4);
            }
            target.setBigDecimalValue(intRate);
        }
    }
    
    /**
     * Sets (as xml) the "IntRate" element
     */
    public void xsetIntRate(org.apache.xmlbeans.XmlDecimal intRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(INTRATE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(INTRATE$4);
            }
            target.set(intRate);
        }
    }
}
