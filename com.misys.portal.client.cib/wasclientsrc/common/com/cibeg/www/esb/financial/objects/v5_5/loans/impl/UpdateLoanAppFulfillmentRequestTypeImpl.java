/*
 * XML Type:  UpdateLoanAppFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans.impl;
/**
 * An XML UpdateLoanAppFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public class UpdateLoanAppFulfillmentRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType
{
    private static final long serialVersionUID = 1L;
    
    public UpdateLoanAppFulfillmentRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LOANORIGIDENT$0 = 
        new javax.xml.namespace.QName("", "LoanOrigIdent");
    private static final javax.xml.namespace.QName TRNID$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/commontypes", "TrnId");
    private static final javax.xml.namespace.QName PERSONPARTYINFO$4 = 
        new javax.xml.namespace.QName("", "PersonPartyInfo");
    private static final javax.xml.namespace.QName LOANAPPINFO$6 = 
        new javax.xml.namespace.QName("", "LoanAppInfo");
    private static final javax.xml.namespace.QName ATHSTATUS$8 = 
        new javax.xml.namespace.QName("", "AthStatus");
    private static final javax.xml.namespace.QName AUTHPRODUCTTYPE$10 = 
        new javax.xml.namespace.QName("", "AuthProductType");
    
    
    /**
     * Gets the "LoanOrigIdent" element
     */
    public java.lang.String getLoanOrigIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANORIGIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanOrigIdent" element
     */
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetLoanOrigIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(LOANORIGIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * Sets the "LoanOrigIdent" element
     */
    public void setLoanOrigIdent(java.lang.String loanOrigIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANORIGIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANORIGIDENT$0);
            }
            target.setStringValue(loanOrigIdent);
        }
    }
    
    /**
     * Sets (as xml) the "LoanOrigIdent" element
     */
    public void xsetLoanOrigIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type loanOrigIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().find_element_user(LOANORIGIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type)get_store().add_element_user(LOANORIGIDENT$0);
            }
            target.set(loanOrigIdent);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetTrnId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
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
    public void xsetTrnId(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type trnId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(TRNID$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().add_element_user(TRNID$2);
            }
            target.set(trnId);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType)get_store().find_element_user(PERSONPARTYINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PersonPartyInfo" element
     */
    public boolean isSetPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERSONPARTYINFO$4) != 0;
        }
    }
    
    /**
     * Sets the "PersonPartyInfo" element
     */
    public void setPersonPartyInfo(com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType personPartyInfo)
    {
        generatedSetterHelperImpl(personPartyInfo, PERSONPARTYINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType)get_store().add_element_user(PERSONPARTYINFO$4);
            return target;
        }
    }
    
    /**
     * Unsets the "PersonPartyInfo" element
     */
    public void unsetPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERSONPARTYINFO$4, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType)get_store().find_element_user(LOANAPPINFO$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LoanAppInfo" element
     */
    public boolean isSetLoanAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANAPPINFO$6) != 0;
        }
    }
    
    /**
     * Sets the "LoanAppInfo" element
     */
    public void setLoanAppInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType loanAppInfo)
    {
        generatedSetterHelperImpl(loanAppInfo, LOANAPPINFO$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType)get_store().add_element_user(LOANAPPINFO$6);
            return target;
        }
    }
    
    /**
     * Unsets the "LoanAppInfo" element
     */
    public void unsetLoanAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANAPPINFO$6, 0);
        }
    }
    
    /**
     * Gets the "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType getAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType)get_store().find_element_user(ATHSTATUS$8, 0);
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
            return get_store().count_elements(ATHSTATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "AthStatus" element
     */
    public void setAthStatus(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType athStatus)
    {
        generatedSetterHelperImpl(athStatus, ATHSTATUS$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType addNewAthStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType)get_store().add_element_user(ATHSTATUS$8);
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
            get_store().remove_element(ATHSTATUS$8, 0);
        }
    }
    
    /**
     * Gets the "AuthProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType.Enum getAuthProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHPRODUCTTYPE$10, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "AuthProductType" element
     */
    public com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType xgetAuthProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType)get_store().find_element_user(AUTHPRODUCTTYPE$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "AuthProductType" element
     */
    public boolean isSetAuthProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(AUTHPRODUCTTYPE$10) != 0;
        }
    }
    
    /**
     * Sets the "AuthProductType" element
     */
    public void setAuthProductType(com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType.Enum authProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(AUTHPRODUCTTYPE$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(AUTHPRODUCTTYPE$10);
            }
            target.setEnumValue(authProductType);
        }
    }
    
    /**
     * Sets (as xml) the "AuthProductType" element
     */
    public void xsetAuthProductType(com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType authProductType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType target = null;
            target = (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType)get_store().find_element_user(AUTHPRODUCTTYPE$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType)get_store().add_element_user(AUTHPRODUCTTYPE$10);
            }
            target.set(authProductType);
        }
    }
    
    /**
     * Unsets the "AuthProductType" element
     */
    public void unsetAuthProductType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(AUTHPRODUCTTYPE$10, 0);
        }
    }
}
