/*
 * XML Type:  MutualFundNavListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.funds.impl;
/**
 * An XML MutualFundNavListType(@http://www.cibeg.com/esb/financial/objects/v5.5/Funds).
 *
 * This is a complex type.
 */
public class MutualFundNavListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.funds.MutualFundNavListType
{
    private static final long serialVersionUID = 1L;
    
    public MutualFundNavListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDNAVDETAIL$0 = 
        new javax.xml.namespace.QName("", "FundNavDetail");
    
    
    /**
     * Gets array of all "FundNavDetail" elements
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType[] getFundNavDetailArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FUNDNAVDETAIL$0, targetList);
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType[] result = new com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "FundNavDetail" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType getFundNavDetailArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType)get_store().find_element_user(FUNDNAVDETAIL$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FundNavDetail" element
     */
    public int sizeOfFundNavDetailArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FUNDNAVDETAIL$0);
        }
    }
    
    /**
     * Sets array of all "FundNavDetail" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setFundNavDetailArray(com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType[] fundNavDetailArray)
    {
        check_orphaned();
        arraySetterHelper(fundNavDetailArray, FUNDNAVDETAIL$0);
    }
    
    /**
     * Sets ith "FundNavDetail" element
     */
    public void setFundNavDetailArray(int i, com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType fundNavDetail)
    {
        generatedSetterHelperImpl(fundNavDetail, FUNDNAVDETAIL$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FundNavDetail" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType insertNewFundNavDetail(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType)get_store().insert_element_user(FUNDNAVDETAIL$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FundNavDetail" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType addNewFundNavDetail()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundNavDetailType)get_store().add_element_user(FUNDNAVDETAIL$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "FundNavDetail" element
     */
    public void removeFundNavDetail(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FUNDNAVDETAIL$0, i);
        }
    }
}
