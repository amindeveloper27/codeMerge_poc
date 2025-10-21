/*
 * XML Type:  CustomerNegativeListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML CustomerNegativeListType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerNegativeListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerNegativeListType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerNegativeListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NEGATIVELIST$0 = 
        new javax.xml.namespace.QName("", "NegativeList");
    
    
    /**
     * Gets array of all "NegativeList" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType[] getNegativeListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(NEGATIVELIST$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType[] result = new com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "NegativeList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType getNegativeListArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType)get_store().find_element_user(NEGATIVELIST$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "NegativeList" element
     */
    public int sizeOfNegativeListArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEGATIVELIST$0);
        }
    }
    
    /**
     * Sets array of all "NegativeList" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setNegativeListArray(com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType[] negativeListArray)
    {
        check_orphaned();
        arraySetterHelper(negativeListArray, NEGATIVELIST$0);
    }
    
    /**
     * Sets ith "NegativeList" element
     */
    public void setNegativeListArray(int i, com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType negativeList)
    {
        generatedSetterHelperImpl(negativeList, NEGATIVELIST$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "NegativeList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType insertNewNegativeList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType)get_store().insert_element_user(NEGATIVELIST$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "NegativeList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType addNewNegativeList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.NegativeListType)get_store().add_element_user(NEGATIVELIST$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "NegativeList" element
     */
    public void removeNegativeList(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEGATIVELIST$0, i);
        }
    }
}
