/*
 * XML Type:  SubmitPaymentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.paymentobject.SubmitPaymentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.paymentobject.impl;
/**
 * An XML SubmitPaymentRequestType(@http://www.cibeg.com/esb/financial/objects/v2.0/paymentObject).
 *
 * This is a complex type.
 */
public class SubmitPaymentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.paymentobject.SubmitPaymentRequestType
{
    
    public SubmitPaymentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PMT$0 = 
        new javax.xml.namespace.QName("", "Pmt");
    
    
    /**
     * Gets the "Pmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType getPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType)get_store().find_element_user(PMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Pmt" element
     */
    public void setPmt(com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType pmt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType)get_store().find_element_user(PMT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType)get_store().add_element_user(PMT$0);
            }
            target.set(pmt);
        }
    }
    
    /**
     * Appends and returns a new empty "Pmt" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType addNewPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.paymentobject.PmtType)get_store().add_element_user(PMT$0);
            return target;
        }
    }
}
