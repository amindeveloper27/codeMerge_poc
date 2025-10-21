/*
 * XML Type:  RetrievePartyRegistrationResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML RetrievePartyRegistrationResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class RetrievePartyRegistrationResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePartyRegistrationResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYINFODETAILS$0 = 
        new javax.xml.namespace.QName("", "PartyInfoDetails");
    private static final javax.xml.namespace.QName CORPORATEINFODETAILS$2 = 
        new javax.xml.namespace.QName("", "CorporateInfoDetails");
    
    
    /**
     * Gets array of all "PartyInfoDetails" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType[] getPartyInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYINFODETAILS$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType getPartyInfoDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType)get_store().find_element_user(PARTYINFODETAILS$0, i);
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
     * Sets array of all "PartyInfoDetails" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPartyInfoDetailsArray(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType[] partyInfoDetailsArray)
    {
        check_orphaned();
        arraySetterHelper(partyInfoDetailsArray, PARTYINFODETAILS$0);
    }
    
    /**
     * Sets ith "PartyInfoDetails" element
     */
    public void setPartyInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType partyInfoDetails)
    {
        generatedSetterHelperImpl(partyInfoDetails, PARTYINFODETAILS$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType insertNewPartyInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType)get_store().insert_element_user(PARTYINFODETAILS$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType addNewPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType)get_store().add_element_user(PARTYINFODETAILS$0);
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
    
    /**
     * Gets array of all "CorporateInfoDetails" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType[] getCorporateInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CORPORATEINFODETAILS$2, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "CorporateInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType getCorporateInfoDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType)get_store().find_element_user(CORPORATEINFODETAILS$2, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CorporateInfoDetails" element
     */
    public int sizeOfCorporateInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPORATEINFODETAILS$2);
        }
    }
    
    /**
     * Sets array of all "CorporateInfoDetails" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setCorporateInfoDetailsArray(com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType[] corporateInfoDetailsArray)
    {
        check_orphaned();
        arraySetterHelper(corporateInfoDetailsArray, CORPORATEINFODETAILS$2);
    }
    
    /**
     * Sets ith "CorporateInfoDetails" element
     */
    public void setCorporateInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType corporateInfoDetails)
    {
        generatedSetterHelperImpl(corporateInfoDetails, CORPORATEINFODETAILS$2, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CorporateInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType insertNewCorporateInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType)get_store().insert_element_user(CORPORATEINFODETAILS$2, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CorporateInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType addNewCorporateInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType)get_store().add_element_user(CORPORATEINFODETAILS$2);
            return target;
        }
    }
    
    /**
     * Removes the ith "CorporateInfoDetails" element
     */
    public void removeCorporateInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPORATEINFODETAILS$2, i);
        }
    }
}
