/*
 * XML Type:  initiatePmtOrderResultType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.InitiatePmtOrderResultType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments.impl;
/**
 * An XML initiatePmtOrderResultType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public class InitiatePmtOrderResultTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.payments.InitiatePmtOrderResultType
{
    private static final long serialVersionUID = 1L;
    
    public InitiatePmtOrderResultTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PAYMENT$0 = 
        new javax.xml.namespace.QName("", "Payment");
    private static final javax.xml.namespace.QName STATUSDESC$2 = 
        new javax.xml.namespace.QName("", "StatusDesc");
    private static final javax.xml.namespace.QName OVERRIDEEXCEPTION$4 = 
        new javax.xml.namespace.QName("", "OverrideException");
    
    
    /**
     * Gets array of all "Payment" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType[] getPaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PAYMENT$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType getPaymentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType)get_store().find_element_user(PAYMENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Payment" element
     */
    public int sizeOfPaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PAYMENT$0);
        }
    }
    
    /**
     * Sets array of all "Payment" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPaymentArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType[] paymentArray)
    {
        check_orphaned();
        arraySetterHelper(paymentArray, PAYMENT$0);
    }
    
    /**
     * Sets ith "Payment" element
     */
    public void setPaymentArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType payment)
    {
        generatedSetterHelperImpl(payment, PAYMENT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType insertNewPayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType)get_store().insert_element_user(PAYMENT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Payment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType addNewPayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType)get_store().add_element_user(PAYMENT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Payment" element
     */
    public void removePayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PAYMENT$0, i);
        }
    }
    
    /**
     * Gets the "StatusDesc" element
     */
    public java.lang.String getStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    public org.apache.xmlbeans.XmlString xgetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATUSDESC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "StatusDesc" element
     */
    public boolean isSetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUSDESC$2) != 0;
        }
    }
    
    /**
     * Sets the "StatusDesc" element
     */
    public void setStatusDesc(java.lang.String statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUSDESC$2);
            }
            target.setStringValue(statusDesc);
        }
    }
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    public void xsetStatusDesc(org.apache.xmlbeans.XmlString statusDesc)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATUSDESC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STATUSDESC$2);
            }
            target.set(statusDesc);
        }
    }
    
    /**
     * Unsets the "StatusDesc" element
     */
    public void unsetStatusDesc()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUSDESC$2, 0);
        }
    }
    
    /**
     * Gets array of all "OverrideException" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType[] getOverrideExceptionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OVERRIDEEXCEPTION$4, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType getOverrideExceptionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType)get_store().find_element_user(OVERRIDEEXCEPTION$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OverrideException" element
     */
    public int sizeOfOverrideExceptionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERRIDEEXCEPTION$4);
        }
    }
    
    /**
     * Sets array of all "OverrideException" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setOverrideExceptionArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType[] overrideExceptionArray)
    {
        check_orphaned();
        arraySetterHelper(overrideExceptionArray, OVERRIDEEXCEPTION$4);
    }
    
    /**
     * Sets ith "OverrideException" element
     */
    public void setOverrideExceptionArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType overrideException)
    {
        generatedSetterHelperImpl(overrideException, OVERRIDEEXCEPTION$4, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType insertNewOverrideException(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType)get_store().insert_element_user(OVERRIDEEXCEPTION$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OverrideException" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType addNewOverrideException()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.OverrideExceptionType)get_store().add_element_user(OVERRIDEEXCEPTION$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "OverrideException" element
     */
    public void removeOverrideException(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERRIDEEXCEPTION$4, i);
        }
    }
}
