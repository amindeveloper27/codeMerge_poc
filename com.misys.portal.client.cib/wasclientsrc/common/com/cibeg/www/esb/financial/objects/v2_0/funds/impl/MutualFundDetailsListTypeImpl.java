/*
 * XML Type:  MutualFundDetailsListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds.impl;
/**
 * An XML MutualFundDetailsListType(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public class MutualFundDetailsListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType
{
    
    public MutualFundDetailsListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDDETAILS$0 = 
        new javax.xml.namespace.QName("", "FundDetails");
    
    
    /**
     * Gets array of all "FundDetails" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType[] getFundDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FUNDDETAILS$0, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType[] result = new com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "FundDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType getFundDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType)get_store().find_element_user(FUNDDETAILS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FundDetails" element
     */
    public int sizeOfFundDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDDETAILS$0);
        }
    }
    
    /**
     * Sets array of all "FundDetails" element
     */
    public void setFundDetailsArray(com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType[] fundDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fundDetailsArray, FUNDDETAILS$0);
        }
    }
    
    /**
     * Sets ith "FundDetails" element
     */
    public void setFundDetailsArray(int i, com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType fundDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType)get_store().find_element_user(FUNDDETAILS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(fundDetails);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FundDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType insertNewFundDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType)get_store().insert_element_user(FUNDDETAILS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FundDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType addNewFundDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsType)get_store().add_element_user(FUNDDETAILS$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "FundDetails" element
     */
    public void removeFundDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDDETAILS$0, i);
        }
    }
}
