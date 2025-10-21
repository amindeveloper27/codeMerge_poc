/*
 * XML Type:  LoanAppType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML LoanAppType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class LoanAppTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppType
{
    private static final long serialVersionUID = 1L;
    
    public LoanAppTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANAPPINFO$0 = 
        new javax.xml.namespace.QName("", "LoanAppInfo");
    private static final javax.xml.namespace.QName PERSONPARTYINFO$2 = 
        new javax.xml.namespace.QName("", "PersonPartyInfo");
    
    
    /**
     * Gets the "LoanAppInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType getLoanAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType)get_store().find_element_user(LOANAPPINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "LoanAppInfo" element
     */
    public void setLoanAppInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType loanAppInfo)
    {
        generatedSetterHelperImpl(loanAppInfo, LOANAPPINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LoanAppInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType addNewLoanAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType)get_store().add_element_user(LOANAPPINFO$0);
            return target;
        }
    }
    
    /**
     * Gets the "PersonPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType getPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType)get_store().find_element_user(PERSONPARTYINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PersonPartyInfo" element
     */
    public void setPersonPartyInfo(com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType personPartyInfo)
    {
        generatedSetterHelperImpl(personPartyInfo, PERSONPARTYINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType addNewPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType)get_store().add_element_user(PERSONPARTYINFO$2);
            return target;
        }
    }
}
