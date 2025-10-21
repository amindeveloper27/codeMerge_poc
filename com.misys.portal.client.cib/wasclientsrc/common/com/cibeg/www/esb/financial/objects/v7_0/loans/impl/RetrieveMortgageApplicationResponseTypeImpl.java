/*
 * XML Type:  RetrieveMortgageApplicationResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.RetrieveMortgageApplicationResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans.impl;
/**
 * An XML RetrieveMortgageApplicationResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public class RetrieveMortgageApplicationResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.loans.RetrieveMortgageApplicationResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMortgageApplicationResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName MORTGAGEAPPINFO$0 = 
        new javax.xml.namespace.QName("", "MortgageAppInfo");
    private static final javax.xml.namespace.QName PARTYINFODETAILS$2 = 
        new javax.xml.namespace.QName("", "PartyInfoDetails");
    
    
    /**
     * Gets the "MortgageAppInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.MortgageAppInfoType getMortgageAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.MortgageAppInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.MortgageAppInfoType)get_store().find_element_user(MORTGAGEAPPINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MortgageAppInfo" element
     */
    public boolean isSetMortgageAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MORTGAGEAPPINFO$0) != 0;
        }
    }
    
    /**
     * Sets the "MortgageAppInfo" element
     */
    public void setMortgageAppInfo(com.cibeg.www.esb.financial.objects.v7_0.loans.MortgageAppInfoType mortgageAppInfo)
    {
        generatedSetterHelperImpl(mortgageAppInfo, MORTGAGEAPPINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MortgageAppInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.MortgageAppInfoType addNewMortgageAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.MortgageAppInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.MortgageAppInfoType)get_store().add_element_user(MORTGAGEAPPINFO$0);
            return target;
        }
    }
    
    /**
     * Unsets the "MortgageAppInfo" element
     */
    public void unsetMortgageAppInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MORTGAGEAPPINFO$0, 0);
        }
    }
    
    /**
     * Gets the "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType getPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFODETAILS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyInfoDetails" element
     */
    public boolean isSetPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYINFODETAILS$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyInfoDetails" element
     */
    public void setPartyInfoDetails(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType partyInfoDetails)
    {
        generatedSetterHelperImpl(partyInfoDetails, PARTYINFODETAILS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType addNewPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType)get_store().add_element_user(PARTYINFODETAILS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyInfoDetails" element
     */
    public void unsetPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYINFODETAILS$2, 0);
        }
    }
}
