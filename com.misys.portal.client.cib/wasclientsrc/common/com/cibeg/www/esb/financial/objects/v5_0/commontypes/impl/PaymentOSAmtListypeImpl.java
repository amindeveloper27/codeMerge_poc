/*
 * XML Type:  PaymentOSAmtListype
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes.impl;
/**
 * An XML PaymentOSAmtListype(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public class PaymentOSAmtListypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtListype
{
    private static final long serialVersionUID = 1L;
    
    public PaymentOSAmtListypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName OUTSTANDINGPMT$0 = 
        new javax.xml.namespace.QName("", "OutstandingPmt");
    
    
    /**
     * Gets array of all "OutstandingPmt" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType[] getOutstandingPmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OUTSTANDINGPMT$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType[] result = new com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OutstandingPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType getOutstandingPmtArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType)get_store().find_element_user(OUTSTANDINGPMT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OutstandingPmt" element
     */
    public int sizeOfOutstandingPmtArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OUTSTANDINGPMT$0);
        }
    }
    
    /**
     * Sets array of all "OutstandingPmt" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setOutstandingPmtArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType[] outstandingPmtArray)
    {
        check_orphaned();
        arraySetterHelper(outstandingPmtArray, OUTSTANDINGPMT$0);
    }
    
    /**
     * Sets ith "OutstandingPmt" element
     */
    public void setOutstandingPmtArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType outstandingPmt)
    {
        generatedSetterHelperImpl(outstandingPmt, OUTSTANDINGPMT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OutstandingPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType insertNewOutstandingPmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType)get_store().insert_element_user(OUTSTANDINGPMT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OutstandingPmt" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType addNewOutstandingPmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.commontypes.PaymentOSAmtType)get_store().add_element_user(OUTSTANDINGPMT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "OutstandingPmt" element
     */
    public void removeOutstandingPmt(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OUTSTANDINGPMT$0, i);
        }
    }
}
