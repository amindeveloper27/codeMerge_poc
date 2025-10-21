/*
 * XML Type:  PartyChequeInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing
 * Java type: com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.impl;
/**
 * An XML PartyChequeInfoType(@http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing).
 *
 * This is a complex type.
 */
public class PartyChequeInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PartyChequeInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANABLEAMT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "LoanableAmt");
    
    
    /**
     * Gets the "LoanableAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().find_element_user(LOANABLEAMT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LoanableAmt" element
     */
    public boolean isSetLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANABLEAMT$0) != 0;
        }
    }
    
    /**
     * Sets the "LoanableAmt" element
     */
    public void setLoanableAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType loanableAmt)
    {
        generatedSetterHelperImpl(loanableAmt, LOANABLEAMT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanableAmt" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType)get_store().add_element_user(LOANABLEAMT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "LoanableAmt" element
     */
    public void unsetLoanableAmt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANABLEAMT$0, 0);
        }
    }
}
