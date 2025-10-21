/*
 * XML Type:  CreditDetailsListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML CreditDetailsListType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class CreditDetailsListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType
{
    private static final long serialVersionUID = 1L;
    
    public CreditDetailsListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREDITDETAILS$0 = 
        new javax.xml.namespace.QName("", "CreditDetails");
    
    
    /**
     * Gets array of all "CreditDetails" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[] getCreditDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CREDITDETAILS$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[] result = new com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CreditDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType getCreditDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType)get_store().find_element_user(CREDITDETAILS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CreditDetails" element
     */
    public int sizeOfCreditDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITDETAILS$0);
        }
    }
    
    /**
     * Sets array of all "CreditDetails" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCreditDetailsArray(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[] creditDetailsArray)
    {
        check_orphaned();
        arraySetterHelper(creditDetailsArray, CREDITDETAILS$0);
    }
    
    /**
     * Sets ith "CreditDetails" element
     */
    public void setCreditDetailsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType creditDetails)
    {
        generatedSetterHelperImpl(creditDetails, CREDITDETAILS$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CreditDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType insertNewCreditDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType)get_store().insert_element_user(CREDITDETAILS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CreditDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType addNewCreditDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType)get_store().add_element_user(CREDITDETAILS$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "CreditDetails" element
     */
    public void removeCreditDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITDETAILS$0, i);
        }
    }
}
