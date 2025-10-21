/*
 * XML Type:  RetrieveLegalNegativePartyResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RetrieveLegalNegativePartyResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML RetrieveLegalNegativePartyResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class RetrieveLegalNegativePartyResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.RetrieveLegalNegativePartyResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveLegalNegativePartyResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYINFO$0 = 
        new javax.xml.namespace.QName("", "PartyInfo");
    
    
    /**
     * Gets array of all "PartyInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal[] getPartyInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYINFO$0, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal getPartyInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal)get_store().find_element_user(PARTYINFO$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartyInfo" element
     */
    public int sizeOfPartyInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYINFO$0);
        }
    }
    
    /**
     * Sets array of all "PartyInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPartyInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal[] partyInfoArray)
    {
        check_orphaned();
        arraySetterHelper(partyInfoArray, PARTYINFO$0);
    }
    
    /**
     * Sets ith "PartyInfo" element
     */
    public void setPartyInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal partyInfo)
    {
        generatedSetterHelperImpl(partyInfo, PARTYINFO$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal insertNewPartyInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal)get_store().insert_element_user(PARTYINFO$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal addNewPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoLegal)get_store().add_element_user(PARTYINFO$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "PartyInfo" element
     */
    public void removePartyInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYINFO$0, i);
        }
    }
}
