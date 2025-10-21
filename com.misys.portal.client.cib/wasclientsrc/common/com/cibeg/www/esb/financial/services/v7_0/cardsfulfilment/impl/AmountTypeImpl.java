/*
 * XML Type:  AmountType
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * An XML AmountType(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public class AmountTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.AmountType
{
    private static final long serialVersionUID = 1L;
    
    public AmountTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AMT$0 = 
        new javax.xml.namespace.QName("", "Amt");
    private static final javax.xml.namespace.QName CURCODEVALUE$2 = 
        new javax.xml.namespace.QName("", "CurCodeValue");
    
    
    /**
     * Gets the "Amt" element
     */
    public java.math.BigDecimal getAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Amt" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(AMT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "Amt" element
     */
    public void setAmt(java.math.BigDecimal amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AMT$0);
            }
            target.setBigDecimalValue(amt);
        }
    }
    
    /**
     * Sets (as xml) the "Amt" element
     */
    public void xsetAmt(org.apache.xmlbeans.XmlDecimal amt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(AMT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(AMT$0);
            }
            target.set(amt);
        }
    }
    
    /**
     * Gets the "CurCodeValue" element
     */
    public java.lang.String getCurCodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODEVALUE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CurCodeValue" element
     */
    public org.apache.xmlbeans.XmlString xgetCurCodeValue()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURCODEVALUE$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "CurCodeValue" element
     */
    public void setCurCodeValue(java.lang.String curCodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CURCODEVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CURCODEVALUE$2);
            }
            target.setStringValue(curCodeValue);
        }
    }
    
    /**
     * Sets (as xml) the "CurCodeValue" element
     */
    public void xsetCurCodeValue(org.apache.xmlbeans.XmlString curCodeValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CURCODEVALUE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CURCODEVALUE$2);
            }
            target.set(curCodeValue);
        }
    }
}
