/*
 * XML Type:  IncomeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.IncomeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML IncomeType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class IncomeTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.IncomeType
{
    private static final long serialVersionUID = 1L;
    
    public IncomeTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName SOURCE$0 = 
        new javax.xml.namespace.QName("", "Source");
    private static final javax.xml.namespace.QName PAYMENTMETHOD$2 = 
        new javax.xml.namespace.QName("", "PaymentMethod");
    
    
    /**
     * Gets the "Source" element
     */
    public java.lang.String getSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SOURCE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Source" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(SOURCE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Source" element
     */
    public boolean isSetSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SOURCE$0) != 0;
        }
    }
    
    /**
     * Sets the "Source" element
     */
    public void setSource(java.lang.String source)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SOURCE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SOURCE$0);
            }
            target.setStringValue(source);
        }
    }
    
    /**
     * Sets (as xml) the "Source" element
     */
    public void xsetSource(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type source)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(SOURCE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(SOURCE$0);
            }
            target.set(source);
        }
    }
    
    /**
     * Unsets the "Source" element
     */
    public void unsetSource()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SOURCE$0, 0);
        }
    }
    
    /**
     * Gets the "PaymentMethod" element
     */
    public java.lang.String getPaymentMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTMETHOD$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaymentMethod" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type xgetPaymentMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().find_element_user(PAYMENTMETHOD$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaymentMethod" element
     */
    public boolean isSetPaymentMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTMETHOD$2) != 0;
        }
    }
    
    /**
     * Sets the "PaymentMethod" element
     */
    public void setPaymentMethod(java.lang.String paymentMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTMETHOD$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTMETHOD$2);
            }
            target.setStringValue(paymentMethod);
        }
    }
    
    /**
     * Sets (as xml) the "PaymentMethod" element
     */
    public void xsetPaymentMethod(com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type paymentMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().find_element_user(PAYMENTMETHOD$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().add_element_user(PAYMENTMETHOD$2);
            }
            target.set(paymentMethod);
        }
    }
    
    /**
     * Unsets the "PaymentMethod" element
     */
    public void unsetPaymentMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTMETHOD$2, 0);
        }
    }
}
