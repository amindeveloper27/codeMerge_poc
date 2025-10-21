/*
 * XML Type:  RateChangeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML RateChangeType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class RateChangeTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType
{
    private static final long serialVersionUID = 1L;
    
    public RateChangeTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RATECHANGEFREQ$0 = 
        new javax.xml.namespace.QName("", "RateChangeFreq");
    private static final javax.xml.namespace.QName RATECHANGELIMIT$2 = 
        new javax.xml.namespace.QName("", "RateChangeLimit");
    private static final javax.xml.namespace.QName RATECHANGEVAR$4 = 
        new javax.xml.namespace.QName("", "RateChangeVar");
    private static final javax.xml.namespace.QName BACKDATEALLOWIND$6 = 
        new javax.xml.namespace.QName("", "BackDateAllowInd");
    
    
    /**
     * Gets the "RateChangeFreq" element
     */
    public java.lang.String getRateChangeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATECHANGEFREQ$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RateChangeFreq" element
     */
    public com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType xgetRateChangeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType)get_store().find_element_user(RATECHANGEFREQ$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "RateChangeFreq" element
     */
    public boolean isSetRateChangeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATECHANGEFREQ$0) != 0;
        }
    }
    
    /**
     * Sets the "RateChangeFreq" element
     */
    public void setRateChangeFreq(java.lang.String rateChangeFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATECHANGEFREQ$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATECHANGEFREQ$0);
            }
            target.setStringValue(rateChangeFreq);
        }
    }
    
    /**
     * Sets (as xml) the "RateChangeFreq" element
     */
    public void xsetRateChangeFreq(com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType rateChangeFreq)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType target = null;
            target = (com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType)get_store().find_element_user(RATECHANGEFREQ$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType)get_store().add_element_user(RATECHANGEFREQ$0);
            }
            target.set(rateChangeFreq);
        }
    }
    
    /**
     * Unsets the "RateChangeFreq" element
     */
    public void unsetRateChangeFreq()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATECHANGEFREQ$0, 0);
        }
    }
    
    /**
     * Gets the "RateChangeLimit" element
     */
    public long getRateChangeLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATECHANGELIMIT$2, 0);
            if (target == null)
            {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    /**
     * Gets (as xml) the "RateChangeLimit" element
     */
    public org.apache.xmlbeans.XmlLong xgetRateChangeLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RATECHANGELIMIT$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RateChangeLimit" element
     */
    public boolean isSetRateChangeLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATECHANGELIMIT$2) != 0;
        }
    }
    
    /**
     * Sets the "RateChangeLimit" element
     */
    public void setRateChangeLimit(long rateChangeLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATECHANGELIMIT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATECHANGELIMIT$2);
            }
            target.setLongValue(rateChangeLimit);
        }
    }
    
    /**
     * Sets (as xml) the "RateChangeLimit" element
     */
    public void xsetRateChangeLimit(org.apache.xmlbeans.XmlLong rateChangeLimit)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlLong target = null;
            target = (org.apache.xmlbeans.XmlLong)get_store().find_element_user(RATECHANGELIMIT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlLong)get_store().add_element_user(RATECHANGELIMIT$2);
            }
            target.set(rateChangeLimit);
        }
    }
    
    /**
     * Unsets the "RateChangeLimit" element
     */
    public void unsetRateChangeLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATECHANGELIMIT$2, 0);
        }
    }
    
    /**
     * Gets the "RateChangeVar" element
     */
    public java.math.BigDecimal getRateChangeVar()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATECHANGEVAR$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "RateChangeVar" element
     */
    public com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type xgetRateChangeVar()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type)get_store().find_element_user(RATECHANGEVAR$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "RateChangeVar" element
     */
    public boolean isSetRateChangeVar()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATECHANGEVAR$4) != 0;
        }
    }
    
    /**
     * Sets the "RateChangeVar" element
     */
    public void setRateChangeVar(java.math.BigDecimal rateChangeVar)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATECHANGEVAR$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATECHANGEVAR$4);
            }
            target.setBigDecimalValue(rateChangeVar);
        }
    }
    
    /**
     * Sets (as xml) the "RateChangeVar" element
     */
    public void xsetRateChangeVar(com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type rateChangeVar)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type target = null;
            target = (com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type)get_store().find_element_user(RATECHANGEVAR$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type)get_store().add_element_user(RATECHANGEVAR$4);
            }
            target.set(rateChangeVar);
        }
    }
    
    /**
     * Unsets the "RateChangeVar" element
     */
    public void unsetRateChangeVar()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATECHANGEVAR$4, 0);
        }
    }
    
    /**
     * Gets the "BackDateAllowInd" element
     */
    public boolean getBackDateAllowInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BACKDATEALLOWIND$6, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "BackDateAllowInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetBackDateAllowInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BACKDATEALLOWIND$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "BackDateAllowInd" element
     */
    public boolean isSetBackDateAllowInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BACKDATEALLOWIND$6) != 0;
        }
    }
    
    /**
     * Sets the "BackDateAllowInd" element
     */
    public void setBackDateAllowInd(boolean backDateAllowInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BACKDATEALLOWIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BACKDATEALLOWIND$6);
            }
            target.setBooleanValue(backDateAllowInd);
        }
    }
    
    /**
     * Sets (as xml) the "BackDateAllowInd" element
     */
    public void xsetBackDateAllowInd(org.apache.xmlbeans.XmlBoolean backDateAllowInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BACKDATEALLOWIND$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(BACKDATEALLOWIND$6);
            }
            target.set(backDateAllowInd);
        }
    }
    
    /**
     * Unsets the "BackDateAllowInd" element
     */
    public void unsetBackDateAllowInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BACKDATEALLOWIND$6, 0);
        }
    }
}
