/*
 * XML Type:  RetrieveCreditCardBillingTransactionResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards.impl;
/**
 * An XML RetrieveCreditCardBillingTransactionResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public class RetrieveCreditCardBillingTransactionResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCreditCardBillingTransactionResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PMTPLANINFO$0 = 
        new javax.xml.namespace.QName("", "PmtPlanInfo");
    private static final javax.xml.namespace.QName INSTALMENTLIST$2 = 
        new javax.xml.namespace.QName("", "InstalmentList");
    
    
    /**
     * Gets the "PmtPlanInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.PmttPlanInfoType getPmtPlanInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.PmttPlanInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.PmttPlanInfoType)get_store().find_element_user(PMTPLANINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PmtPlanInfo" element
     */
    public boolean isSetPmtPlanInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PMTPLANINFO$0) != 0;
        }
    }
    
    /**
     * Sets the "PmtPlanInfo" element
     */
    public void setPmtPlanInfo(com.cibeg.www.esb.financial.objects.v7_0.cards.PmttPlanInfoType pmtPlanInfo)
    {
        generatedSetterHelperImpl(pmtPlanInfo, PMTPLANINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PmtPlanInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.PmttPlanInfoType addNewPmtPlanInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.PmttPlanInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.PmttPlanInfoType)get_store().add_element_user(PMTPLANINFO$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PmtPlanInfo" element
     */
    public void unsetPmtPlanInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PMTPLANINFO$0, 0);
        }
    }
    
    /**
     * Gets the "InstalmentList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentListType getInstalmentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentListType)get_store().find_element_user(INSTALMENTLIST$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InstalmentList" element
     */
    public boolean isSetInstalmentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSTALMENTLIST$2) != 0;
        }
    }
    
    /**
     * Sets the "InstalmentList" element
     */
    public void setInstalmentList(com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentListType instalmentList)
    {
        generatedSetterHelperImpl(instalmentList, INSTALMENTLIST$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InstalmentList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentListType addNewInstalmentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentListType)get_store().add_element_user(INSTALMENTLIST$2);
            return target;
        }
    }
    
    /**
     * Unsets the "InstalmentList" element
     */
    public void unsetInstalmentList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSTALMENTLIST$2, 0);
        }
    }
}
