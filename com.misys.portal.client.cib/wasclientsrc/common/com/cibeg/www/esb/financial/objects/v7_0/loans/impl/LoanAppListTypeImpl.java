/*
 * XML Type:  LoanAppListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans.impl;
/**
 * An XML LoanAppListType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public class LoanAppListTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppListType
{
    private static final long serialVersionUID = 1L;
    
    public LoanAppListTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANAPP$0 = 
        new javax.xml.namespace.QName("", "LoanApp");
    
    
    /**
     * Gets array of all "LoanApp" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType[] getLoanAppArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LOANAPP$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType[] result = new com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "LoanApp" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType getLoanAppArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType)get_store().find_element_user(LOANAPP$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "LoanApp" element
     */
    public int sizeOfLoanAppArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANAPP$0);
        }
    }
    
    /**
     * Sets array of all "LoanApp" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setLoanAppArray(com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType[] loanAppArray)
    {
        check_orphaned();
        arraySetterHelper(loanAppArray, LOANAPP$0);
    }
    
    /**
     * Sets ith "LoanApp" element
     */
    public void setLoanAppArray(int i, com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType loanApp)
    {
        generatedSetterHelperImpl(loanApp, LOANAPP$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LoanApp" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType insertNewLoanApp(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType)get_store().insert_element_user(LOANAPP$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LoanApp" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType addNewLoanApp()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppType)get_store().add_element_user(LOANAPP$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "LoanApp" element
     */
    public void removeLoanApp(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANAPP$0, i);
        }
    }
}
