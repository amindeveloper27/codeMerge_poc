/*
 * XML Type:  RetrieveMutualFundAdministrativeDetailsRstType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.funds.impl;
/**
 * An XML RetrieveMutualFundAdministrativeDetailsRstType(@http://www.cibeg.com/esb/financial/objects/v5.0/Funds).
 *
 * This is a complex type.
 */
public class RetrieveMutualFundAdministrativeDetailsRstTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMutualFundAdministrativeDetailsRstTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName FUNDLIST$0 = 
        new javax.xml.namespace.QName("", "FundList");
    
    
    /**
     * Gets the "FundList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType getFundList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType)get_store().find_element_user(FUNDLIST$0, 0);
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
    public void setFundList(com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType fundList)
    {
        generatedSetterHelperImpl(fundList, FUNDLIST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FundList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType addNewFundList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsListType)get_store().add_element_user(FUNDLIST$0);
            return target;
        }
    }
}
