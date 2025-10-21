/*
 * XML Type:  PaymentOrigAmtListype
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtListype
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML PaymentOrigAmtListype(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class PaymentOrigAmtListypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtListype
{
    private static final long serialVersionUID = 1L;
    
    public PaymentOrigAmtListypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PAYMENTORIGAMT$0 = 
        new javax.xml.namespace.QName("", "PaymentOrigAmt");
    
    
    /**
     * Gets array of all "PaymentOrigAmt" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType[] getPaymentOrigAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PAYMENTORIGAMT$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType[] result = new com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PaymentOrigAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType getPaymentOrigAmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType)get_store().find_element_user(PAYMENTORIGAMT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PaymentOrigAmt" element
     */
    public int sizeOfPaymentOrigAmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENTORIGAMT$0);
        }
    }
    
    /**
     * Sets array of all "PaymentOrigAmt" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPaymentOrigAmtArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType[] paymentOrigAmtArray)
    {
        check_orphaned();
        arraySetterHelper(paymentOrigAmtArray, PAYMENTORIGAMT$0);
    }
    
    /**
     * Sets ith "PaymentOrigAmt" element
     */
    public void setPaymentOrigAmtArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType paymentOrigAmt)
    {
        generatedSetterHelperImpl(paymentOrigAmt, PAYMENTORIGAMT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PaymentOrigAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType insertNewPaymentOrigAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType)get_store().insert_element_user(PAYMENTORIGAMT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PaymentOrigAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType addNewPaymentOrigAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PaymentOrigAmtType)get_store().add_element_user(PAYMENTORIGAMT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "PaymentOrigAmt" element
     */
    public void removePaymentOrigAmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENTORIGAMT$0, i);
        }
    }
}
