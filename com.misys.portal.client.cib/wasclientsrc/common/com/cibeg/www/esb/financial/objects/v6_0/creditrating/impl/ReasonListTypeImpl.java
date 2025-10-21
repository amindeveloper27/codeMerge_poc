/*
 * XML Type:  ReasonListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML ReasonListType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class ReasonListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonListType
{
    private static final long serialVersionUID = 1L;
    
    public ReasonListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REASON$0 = 
        new javax.xml.namespace.QName("", "Reason");
    
    
    /**
     * Gets array of all "Reason" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType[] getReasonArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REASON$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType[] result = new com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Reason" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType getReasonArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType)get_store().find_element_user(REASON$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Reason" element
     */
    public int sizeOfReasonArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REASON$0);
        }
    }
    
    /**
     * Sets array of all "Reason" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setReasonArray(com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType[] reasonArray)
    {
        check_orphaned();
        arraySetterHelper(reasonArray, REASON$0);
    }
    
    /**
     * Sets ith "Reason" element
     */
    public void setReasonArray(int i, com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType reason)
    {
        generatedSetterHelperImpl(reason, REASON$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Reason" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType insertNewReason(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType)get_store().insert_element_user(REASON$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Reason" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType addNewReason()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.ReasonType)get_store().add_element_user(REASON$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "Reason" element
     */
    public void removeReason(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REASON$0, i);
        }
    }
}
