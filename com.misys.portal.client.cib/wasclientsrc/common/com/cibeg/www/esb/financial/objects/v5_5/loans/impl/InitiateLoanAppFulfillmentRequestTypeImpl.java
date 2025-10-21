/*
 * XML Type:  InitiateLoanAppFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.InitiateLoanAppFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML InitiateLoanAppFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class InitiateLoanAppFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.InitiateLoanAppFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public InitiateLoanAppFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TRNID$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "TrnId");
    private static final javax.xml.namespace.QName PERSONPARTYINFO$2 = 
        new javax.xml.namespace.QName("", "PersonPartyInfo");
    private static final javax.xml.namespace.QName LOANAPPINFO$4 = 
        new javax.xml.namespace.QName("", "LoanAppInfo");
    
    
    /**
     * Gets the "TrnId" element
     */
    public java.lang.String getTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "TrnId" element
     */
    public boolean isSetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TRNID$0) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TRNID$0);
            }
            target.setStringValue(trnId);
        }
    }
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    public void xsetTrnId(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(TRNID$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().add_element_user(TRNID$0);
            }
            target.set(trnId);
        }
    }
    
    /**
     * Unsets the "TrnId" element
     */
    public void unsetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TRNID$0, 0);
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
    
    /**
     * Gets the "LoanAppInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType getLoanAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType)get_store().find_element_user(LOANAPPINFO$4, 0);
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
        generatedSetterHelperImpl(loanAppInfo, LOANAPPINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType)get_store().add_element_user(LOANAPPINFO$4);
            return target;
        }
    }
}
