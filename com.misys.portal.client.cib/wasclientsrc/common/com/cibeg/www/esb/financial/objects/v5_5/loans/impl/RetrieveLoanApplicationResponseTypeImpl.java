/*
 * XML Type:  RetrieveLoanApplicationResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.RetrieveLoanApplicationResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML RetrieveLoanApplicationResponseType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class RetrieveLoanApplicationResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.RetrieveLoanApplicationResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveLoanApplicationResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANAPPINFOLIST$0 = 
        new javax.xml.namespace.QName("", "LoanAppInfoList");
    
    
    /**
     * Gets the "LoanAppInfoList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppListType getLoanAppInfoList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppListType)get_store().find_element_user(LOANAPPINFOLIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "LoanAppInfoList" element
     */
    public void setLoanAppInfoList(com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppListType loanAppInfoList)
    {
        generatedSetterHelperImpl(loanAppInfoList, LOANAPPINFOLIST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanAppInfoList" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppListType addNewLoanAppInfoList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppListType)get_store().add_element_user(LOANAPPINFOLIST$0);
            return target;
        }
    }
}
