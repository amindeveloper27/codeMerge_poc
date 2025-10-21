/*
 * XML Type:  UpdateLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans.impl;
/**
 * An XML UpdateLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public class UpdateLoanFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public UpdateLoanFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PRODUCTIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "ProductIdent");
    private static final javax.xml.namespace.QName TRNID$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "TrnId");
    private static final javax.xml.namespace.QName LOANPRODUCTTYPE$4 = 
        new javax.xml.namespace.QName("", "LoanProductType");
    private static final javax.xml.namespace.QName CREDITPRODINFODETAILS$6 = 
        new javax.xml.namespace.QName("", "CreditProdInfoDetails");
    private static final javax.xml.namespace.QName BRANCHNO$8 = 
        new javax.xml.namespace.QName("", "BranchNo");
    private static final javax.xml.namespace.QName ATHSTATUS$10 = 
        new javax.xml.namespace.QName("", "AthStatus");
    private static final javax.xml.namespace.QName INTERBANKDTLS$12 = 
        new javax.xml.namespace.QName("", "InterBankDtls");
    private static final javax.xml.namespace.QName CONTROLS$14 = 
        new javax.xml.namespace.QName("", "Controls");
    
    
    /**
     * Gets the "ProductIdent" element
     */
    public java.lang.String getProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetProductIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "ProductIdent" element
     */
    public void setProductIdent(java.lang.String productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.setStringValue(productIdent);
        }
    }
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    public void xsetProductIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type productIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PRODUCTIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PRODUCTIDENT$0);
            }
            target.set(productIdent);
        }
    }
    
    /**
     * Gets the "TrnId" element
     */
    public java.lang.String getTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
            return target;
        }
    }
    
    /**
     * Sets the "TrnId" element
     */
    public void setTrnId(java.lang.String trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNID$2);
            }
            target.setStringValue(trnId);
        }
    }
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    public void xsetTrnId(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(TRNID$2);
            }
            target.set(trnId);
        }
    }
    
    /**
     * Gets the "LoanProductType" element
     */
    public java.lang.String getLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum xgetLoanProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LoanProductType" element
     */
    public void setLoanProductType(java.lang.String loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANPRODUCTTYPE$4);
            }
            target.setStringValue(loanProductType);
        }
    }
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    public void xsetLoanProductType(com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum loanProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum)get_store().find_element_user(LOANPRODUCTTYPE$4, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum)get_store().add_element_user(LOANPRODUCTTYPE$4);
            }
            target.set(loanProductType);
        }
    }
    
    /**
     * Gets the "CreditProdInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType getCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType)get_store().find_element_user(CREDITPRODINFODETAILS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CreditProdInfoDetails" element
     */
    public boolean isSetCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CREDITPRODINFODETAILS$6) != 0;
        }
    }
    
    /**
     * Sets the "CreditProdInfoDetails" element
     */
    public void setCreditProdInfoDetails(com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType creditProdInfoDetails)
    {
        generatedSetterHelperImpl(creditProdInfoDetails, CREDITPRODINFODETAILS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CreditProdInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType addNewCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType)get_store().add_element_user(CREDITPRODINFODETAILS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "CreditProdInfoDetails" element
     */
    public void unsetCreditProdInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CREDITPRODINFODETAILS$6, 0);
        }
    }
    
    /**
     * Gets the "BranchNo" element
     */
    public java.lang.String getBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchNo" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchNo" element
     */
    public boolean isSetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHNO$8) != 0;
        }
    }
    
    /**
     * Sets the "BranchNo" element
     */
    public void setBranchNo(java.lang.String branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHNO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHNO$8);
            }
            target.setStringValue(branchNo);
        }
    }
    
    /**
     * Sets (as xml) the "BranchNo" element
     */
    public void xsetBranchNo(org.apache.xmlbeans.XmlString branchNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHNO$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHNO$8);
            }
            target.set(branchNo);
        }
    }
    
    /**
     * Unsets the "BranchNo" element
     */
    public void unsetBranchNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHNO$8, 0);
        }
    }
    
    /**
     * Gets the "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType getAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType)get_store().find_element_user(ATHSTATUS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AthStatus" element
     */
    public boolean isSetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ATHSTATUS$10) != 0;
        }
    }
    
    /**
     * Sets the "AthStatus" element
     */
    public void setAthStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType athStatus)
    {
        generatedSetterHelperImpl(athStatus, ATHSTATUS$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType addNewAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType)get_store().add_element_user(ATHSTATUS$10);
            return target;
        }
    }
    
    /**
     * Unsets the "AthStatus" element
     */
    public void unsetAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ATHSTATUS$10, 0);
        }
    }
    
    /**
     * Gets the "InterBankDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType getInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().find_element_user(INTERBANKDTLS$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "InterBankDtls" element
     */
    public boolean isSetInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTERBANKDTLS$12) != 0;
        }
    }
    
    /**
     * Sets the "InterBankDtls" element
     */
    public void setInterBankDtls(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType interBankDtls)
    {
        generatedSetterHelperImpl(interBankDtls, INTERBANKDTLS$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InterBankDtls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType addNewInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType)get_store().add_element_user(INTERBANKDTLS$12);
            return target;
        }
    }
    
    /**
     * Unsets the "InterBankDtls" element
     */
    public void unsetInterBankDtls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTERBANKDTLS$12, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$14) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$14);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$14, 0);
        }
    }
}
