/*
 * XML Type:  RetrievePartyRegistrationResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.RetrievePartyRegistrationResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML RetrievePartyRegistrationResponseType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class RetrievePartyRegistrationResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.RetrievePartyRegistrationResponseType
{
    
    public RetrievePartyRegistrationResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYINFODETAILS$0 = 
        new javax.xml.namespace.QName("", "PartyInfoDetails");
    
    
    /**
     * Gets array of all "PartyInfoDetails" elements
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType[] getPartyInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYINFODETAILS$0, targetList);
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType[] result = new com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType getPartyInfoDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFODETAILS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartyInfoDetails" element
     */
    public int sizeOfPartyInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYINFODETAILS$0);
        }
    }
    
    /**
     * Sets array of all "PartyInfoDetails" element
     */
    public void setPartyInfoDetailsArray(com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType[] partyInfoDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyInfoDetailsArray, PARTYINFODETAILS$0);
        }
    }
    
    /**
     * Sets ith "PartyInfoDetails" element
     */
    public void setPartyInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType partyInfoDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFODETAILS$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(partyInfoDetails);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType insertNewPartyInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType)get_store().insert_element_user(PARTYINFODETAILS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyInfoDetails" element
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
    
    /**
     * Removes the ith "PartyInfoDetails" element
     */
    public void removePartyInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYINFODETAILS$0, i);
        }
    }
}
