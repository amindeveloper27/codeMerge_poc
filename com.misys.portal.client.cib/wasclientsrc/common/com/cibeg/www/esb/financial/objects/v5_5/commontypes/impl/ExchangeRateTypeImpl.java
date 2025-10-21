/*
 * XML Type:  ExchangeRateType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.ExchangeRateType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML ExchangeRateType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class ExchangeRateTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.ExchangeRateType
{
    private static final long serialVersionUID = 1L;
    
    public ExchangeRateTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXCHRATE$0 = 
        new javax.xml.namespace.QName("", "ExchRate");
    
    
    /**
     * Gets the "ExchRate" element
     */
    public java.math.BigDecimal getExchRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXCHRATE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExchRate" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetExchRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(EXCHRATE$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ExchRate" element
     */
    public void setExchRate(java.math.BigDecimal exchRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXCHRATE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXCHRATE$0);
            }
            target.setBigDecimalValue(exchRate);
        }
    }
    
    /**
     * Sets (as xml) the "ExchRate" element
     */
    public void xsetExchRate(org.apache.xmlbeans.XmlDecimal exchRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(EXCHRATE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(EXCHRATE$0);
            }
            target.set(exchRate);
        }
    }
}
