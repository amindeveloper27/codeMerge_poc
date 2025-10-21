/*
 * XML Type:  EquivCurAmt
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.EquivCurAmt
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account.impl;
/**
 * An XML EquivCurAmt(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public class EquivCurAmtImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.account.EquivCurAmt
{
    private static final long serialVersionUID = 1L;
    
    public EquivCurAmtImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXCHANGERATE$0 = 
        new javax.xml.namespace.QName("", "ExchangeRate");
    
    
    /**
     * Gets the "ExchangeRate" element
     */
    public java.math.BigDecimal getExchangeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXCHANGERATE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExchangeRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetExchangeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(EXCHANGERATE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ExchangeRate" element
     */
    public void setExchangeRate(java.math.BigDecimal exchangeRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXCHANGERATE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXCHANGERATE$0);
            }
            target.setBigDecimalValue(exchangeRate);
        }
    }
    
    /**
     * Sets (as xml) the "ExchangeRate" element
     */
    public void xsetExchangeRate(org.apache.xmlbeans.XmlDecimal exchangeRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(EXCHANGERATE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(EXCHANGERATE$0);
            }
            target.set(exchangeRate);
        }
    }
}
