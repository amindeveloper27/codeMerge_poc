/*
 * XML Type:  OverDuePaymentType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * An XML OverDuePaymentType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public class OverDuePaymentTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType
{
    private static final long serialVersionUID = 1L;
    
    public OverDuePaymentTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OVERDUEPAYMENT$0 = 
        new javax.xml.namespace.QName("", "OverDuePayment");
    
    
    /**
     * Gets array of all "OverDuePayment" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] getOverDuePaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OVERDUEPAYMENT$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] result = new com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OverDuePayment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType getOverDuePaymentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType)get_store().find_element_user(OVERDUEPAYMENT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OverDuePayment" element
     */
    public int sizeOfOverDuePaymentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OVERDUEPAYMENT$0);
        }
    }
    
    /**
     * Sets array of all "OverDuePayment" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setOverDuePaymentArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] overDuePaymentArray)
    {
        check_orphaned();
        arraySetterHelper(overDuePaymentArray, OVERDUEPAYMENT$0);
    }
    
    /**
     * Sets ith "OverDuePayment" element
     */
    public void setOverDuePaymentArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType overDuePayment)
    {
        generatedSetterHelperImpl(overDuePayment, OVERDUEPAYMENT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OverDuePayment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType insertNewOverDuePayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType)get_store().insert_element_user(OVERDUEPAYMENT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OverDuePayment" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType addNewOverDuePayment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType)get_store().add_element_user(OVERDUEPAYMENT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "OverDuePayment" element
     */
    public void removeOverDuePayment(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OVERDUEPAYMENT$0, i);
        }
    }
}
