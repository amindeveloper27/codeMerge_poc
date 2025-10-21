/*
 * XML Type:  PaymentOrigAmtType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOrigAmtType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes.impl;
/**
 * An XML PaymentOrigAmtType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public class PaymentOrigAmtTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOrigAmtType
{
    private static final long serialVersionUID = 1L;
    
    public PaymentOrigAmtTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PAYMENTTYPE$0 = 
        new javax.xml.namespace.QName("", "PaymentType");
    private static final javax.xml.namespace.QName PAYMENTAMT$2 = 
        new javax.xml.namespace.QName("", "PaymentAmt");
    
    
    /**
     * Gets the "PaymentType" element
     */
    public java.lang.String getPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTTYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PaymentType" element
     */
    public org.apache.xmlbeans.XmlString xgetPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTTYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PaymentType" element
     */
    public boolean isSetPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTTYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "PaymentType" element
     */
    public void setPaymentType(java.lang.String paymentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PAYMENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PAYMENTTYPE$0);
            }
            target.setStringValue(paymentType);
        }
    }
    
    /**
     * Sets (as xml) the "PaymentType" element
     */
    public void xsetPaymentType(org.apache.xmlbeans.XmlString paymentType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PAYMENTTYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PAYMENTTYPE$0);
            }
            target.set(paymentType);
        }
    }
    
    /**
     * Unsets the "PaymentType" element
     */
    public void unsetPaymentType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTTYPE$0, 0);
        }
    }
    
    /**
     * Gets the "PaymentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().find_element_user(PAYMENTAMT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PaymentAmt" element
     */
    public boolean isSetPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTAMT$2) != 0;
        }
    }
    
    /**
     * Sets the "PaymentAmt" element
     */
    public void setPaymentAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType paymentAmt)
    {
        generatedSetterHelperImpl(paymentAmt, PAYMENTAMT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PaymentAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType)get_store().add_element_user(PAYMENTAMT$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PaymentAmt" element
     */
    public void unsetPaymentAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTAMT$2, 0);
        }
    }
}
