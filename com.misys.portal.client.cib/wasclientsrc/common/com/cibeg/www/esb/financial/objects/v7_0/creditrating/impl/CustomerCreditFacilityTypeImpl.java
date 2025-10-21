/*
 * XML Type:  CustomerCreditFacilityType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML CustomerCreditFacilityType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerCreditFacilityTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerCreditFacilityTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CREDITDETAILSLIST$0 = 
        new javax.xml.namespace.QName("", "CreditDetailsList");
    
    
    /**
     * Gets the "CreditDetailsList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType getCreditDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType)get_store().find_element_user(CREDITDETAILSLIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditDetailsList" element
     */
    public boolean isSetCreditDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITDETAILSLIST$0) != 0;
        }
    }
    
    /**
     * Sets the "CreditDetailsList" element
     */
    public void setCreditDetailsList(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType creditDetailsList)
    {
        generatedSetterHelperImpl(creditDetailsList, CREDITDETAILSLIST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditDetailsList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType addNewCreditDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CreditDetailsListType)get_store().add_element_user(CREDITDETAILSLIST$0);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditDetailsList" element
     */
    public void unsetCreditDetailsList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITDETAILSLIST$0, 0);
        }
    }
}
