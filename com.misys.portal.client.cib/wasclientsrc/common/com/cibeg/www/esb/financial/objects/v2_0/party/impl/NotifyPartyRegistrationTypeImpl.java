/*
 * XML Type:  NotifyPartyRegistrationType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.NotifyPartyRegistrationType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML NotifyPartyRegistrationType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class NotifyPartyRegistrationTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.NotifyPartyRegistrationType
{
    
    public NotifyPartyRegistrationTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYINFORMATION$0 = 
        new javax.xml.namespace.QName("", "PartyInformation");
    
    
    /**
     * Gets the "PartyInformation" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType getPartyInformation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFORMATION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PartyInformation" element
     */
    public void setPartyInformation(com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType partyInformation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFORMATION$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().add_element_user(PARTYINFORMATION$0);
            }
            target.set(partyInformation);
        }
    }
    
    /**
     * Appends and returns a new empty "PartyInformation" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType addNewPartyInformation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().add_element_user(PARTYINFORMATION$0);
            return target;
        }
    }
}
