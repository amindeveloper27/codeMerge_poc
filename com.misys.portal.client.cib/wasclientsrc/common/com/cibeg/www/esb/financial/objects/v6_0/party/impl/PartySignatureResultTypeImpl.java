/*
 * XML Type:  PartySignatureResultType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureResultType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML PartySignatureResultType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class PartySignatureResultTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureResultType
{
    private static final long serialVersionUID = 1L;
    
    public PartySignatureResultTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYSIGNATURE$0 = 
        new javax.xml.namespace.QName("", "PartySignature");
    
    
    /**
     * Gets array of all "PartySignature" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType[] getPartySignatureArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYSIGNATURE$0, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PartySignature" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType getPartySignatureArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType)get_store().find_element_user(PARTYSIGNATURE$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartySignature" element
     */
    public int sizeOfPartySignatureArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYSIGNATURE$0);
        }
    }
    
    /**
     * Sets array of all "PartySignature" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPartySignatureArray(com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType[] partySignatureArray)
    {
        check_orphaned();
        arraySetterHelper(partySignatureArray, PARTYSIGNATURE$0);
    }
    
    /**
     * Sets ith "PartySignature" element
     */
    public void setPartySignatureArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType partySignature)
    {
        generatedSetterHelperImpl(partySignature, PARTYSIGNATURE$0, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartySignature" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType insertNewPartySignature(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType)get_store().insert_element_user(PARTYSIGNATURE$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartySignature" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType addNewPartySignature()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PartySignatureListType)get_store().add_element_user(PARTYSIGNATURE$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "PartySignature" element
     */
    public void removePartySignature(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYSIGNATURE$0, i);
        }
    }
}
