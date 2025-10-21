/*
 * XML Type:  RetrieveMutualFundAdministrativeDetailsRstType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundAdministrativeDetailsRstType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds.impl;
/**
 * An XML RetrieveMutualFundAdministrativeDetailsRstType(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public class RetrieveMutualFundAdministrativeDetailsRstTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundAdministrativeDetailsRstType
{
    
    public RetrieveMutualFundAdministrativeDetailsRstTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDLIST$0 = 
        new javax.xml.namespace.QName("", "FundList");
    
    
    /**
     * Gets the "FundList" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType getFundList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType)get_store().find_element_user(FUNDLIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "FundList" element
     */
    public void setFundList(com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType fundList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType)get_store().find_element_user(FUNDLIST$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType)get_store().add_element_user(FUNDLIST$0);
            }
            target.set(fundList);
        }
    }
    
    /**
     * Appends and returns a new empty "FundList" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType addNewFundList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.funds.MutualFundDetailsListType)get_store().add_element_user(FUNDLIST$0);
            return target;
        }
    }
}
