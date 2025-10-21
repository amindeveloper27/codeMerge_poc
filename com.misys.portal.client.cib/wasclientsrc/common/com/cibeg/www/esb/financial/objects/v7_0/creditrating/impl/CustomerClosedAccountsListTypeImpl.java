/*
 * XML Type:  CustomerClosedAccountsListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating.impl;
/**
 * An XML CustomerClosedAccountsListType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerClosedAccountsListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerClosedAccountsListType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerClosedAccountsListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CLOSEDACCOUNTS$0 = 
        new javax.xml.namespace.QName("", "ClosedAccounts");
    
    
    /**
     * Gets array of all "ClosedAccounts" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[] getClosedAccountsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CLOSEDACCOUNTS$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[] result = new com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ClosedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType getClosedAccountsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType)get_store().find_element_user(CLOSEDACCOUNTS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ClosedAccounts" element
     */
    public int sizeOfClosedAccountsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CLOSEDACCOUNTS$0);
        }
    }
    
    /**
     * Sets array of all "ClosedAccounts" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setClosedAccountsArray(com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType[] closedAccountsArray)
    {
        check_orphaned();
        arraySetterHelper(closedAccountsArray, CLOSEDACCOUNTS$0);
    }
    
    /**
     * Sets ith "ClosedAccounts" element
     */
    public void setClosedAccountsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType closedAccounts)
    {
        generatedSetterHelperImpl(closedAccounts, CLOSEDACCOUNTS$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ClosedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType insertNewClosedAccounts(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType)get_store().insert_element_user(CLOSEDACCOUNTS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ClosedAccounts" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType addNewClosedAccounts()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.creditrating.CustomerCreditFacilityDetailsType)get_store().add_element_user(CLOSEDACCOUNTS$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "ClosedAccounts" element
     */
    public void removeClosedAccounts(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CLOSEDACCOUNTS$0, i);
        }
    }
}
