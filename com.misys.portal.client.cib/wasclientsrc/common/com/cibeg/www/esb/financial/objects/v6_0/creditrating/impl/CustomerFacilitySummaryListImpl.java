/*
 * XML Type:  CustomerFacilitySummaryList
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryList
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML CustomerFacilitySummaryList(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerFacilitySummaryListImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryList
{
    private static final long serialVersionUID = 1L;
    
    public CustomerFacilitySummaryListImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CUSTOMERFACILITYSUMMARY$0 = 
        new javax.xml.namespace.QName("", "CustomerFacilitySummary");
    
    
    /**
     * Gets array of all "CustomerFacilitySummary" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType[] getCustomerFacilitySummaryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CUSTOMERFACILITYSUMMARY$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType[] result = new com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CustomerFacilitySummary" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType getCustomerFacilitySummaryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType)get_store().find_element_user(CUSTOMERFACILITYSUMMARY$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CustomerFacilitySummary" element
     */
    public int sizeOfCustomerFacilitySummaryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTOMERFACILITYSUMMARY$0);
        }
    }
    
    /**
     * Sets array of all "CustomerFacilitySummary" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCustomerFacilitySummaryArray(com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType[] customerFacilitySummaryArray)
    {
        check_orphaned();
        arraySetterHelper(customerFacilitySummaryArray, CUSTOMERFACILITYSUMMARY$0);
    }
    
    /**
     * Sets ith "CustomerFacilitySummary" element
     */
    public void setCustomerFacilitySummaryArray(int i, com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType customerFacilitySummary)
    {
        generatedSetterHelperImpl(customerFacilitySummary, CUSTOMERFACILITYSUMMARY$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CustomerFacilitySummary" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType insertNewCustomerFacilitySummary(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType)get_store().insert_element_user(CUSTOMERFACILITYSUMMARY$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CustomerFacilitySummary" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType addNewCustomerFacilitySummary()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerFacilitySummaryType)get_store().add_element_user(CUSTOMERFACILITYSUMMARY$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CustomerFacilitySummary" element
     */
    public void removeCustomerFacilitySummary(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTOMERFACILITYSUMMARY$0, i);
        }
    }
}
