/*
 * XML Type:  CustomerLegalActionListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML CustomerLegalActionListType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerLegalActionListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionListType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerLegalActionListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CUSTOMERLEGALACTIONCAT$0 = 
        new javax.xml.namespace.QName("", "CustomerLegalActionCat");
    
    
    /**
     * Gets array of all "CustomerLegalActionCat" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType[] getCustomerLegalActionCatArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CUSTOMERLEGALACTIONCAT$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType[] result = new com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CustomerLegalActionCat" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType getCustomerLegalActionCatArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType)get_store().find_element_user(CUSTOMERLEGALACTIONCAT$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CustomerLegalActionCat" element
     */
    public int sizeOfCustomerLegalActionCatArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERLEGALACTIONCAT$0);
        }
    }
    
    /**
     * Sets array of all "CustomerLegalActionCat" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCustomerLegalActionCatArray(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType[] customerLegalActionCatArray)
    {
        check_orphaned();
        arraySetterHelper(customerLegalActionCatArray, CUSTOMERLEGALACTIONCAT$0);
    }
    
    /**
     * Sets ith "CustomerLegalActionCat" element
     */
    public void setCustomerLegalActionCatArray(int i, com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType customerLegalActionCat)
    {
        generatedSetterHelperImpl(customerLegalActionCat, CUSTOMERLEGALACTIONCAT$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CustomerLegalActionCat" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType insertNewCustomerLegalActionCat(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType)get_store().insert_element_user(CUSTOMERLEGALACTIONCAT$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CustomerLegalActionCat" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType addNewCustomerLegalActionCat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerLegalActionCatType)get_store().add_element_user(CUSTOMERLEGALACTIONCAT$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CustomerLegalActionCat" element
     */
    public void removeCustomerLegalActionCat(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERLEGALACTIONCAT$0, i);
        }
    }
}
