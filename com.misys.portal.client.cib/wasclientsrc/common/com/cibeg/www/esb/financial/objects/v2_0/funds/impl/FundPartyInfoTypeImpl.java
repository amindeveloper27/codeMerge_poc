/*
 * XML Type:  FundPartyInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.FundPartyInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds.impl;
/**
 * An XML FundPartyInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public class FundPartyInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.funds.FundPartyInfoType
{
    
    public FundPartyInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYINFODETAILS$0 = 
        new javax.xml.namespace.QName("", "PartyInfoDetails");
    
    
    /**
     * Gets the "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType getPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFODETAILS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PartyInfoDetails" element
     */
    public void setPartyInfoDetails(com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType partyInfoDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFODETAILS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().add_element_user(PARTYINFODETAILS$0);
            }
            target.set(partyInfoDetails);
        }
    }
    
    /**
     * Appends and returns a new empty "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType addNewPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().add_element_user(PARTYINFODETAILS$0);
            return target;
        }
    }
}
