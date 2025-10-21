/*
 * XML Type:  RelatedPartyType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML RelatedPartyType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class RelatedPartyTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType
{
    private static final long serialVersionUID = 1L;
    
    public RelatedPartyTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName RELATEDPARTYCODE$2 = 
        new javax.xml.namespace.QName("", "RelatedPartyCode");
    private static final javax.xml.namespace.QName RELATIONEXTRAINFO$4 = 
        new javax.xml.namespace.QName("", "RelationExtraInfo");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyIdent" element
     */
    public boolean isSetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Unsets the "PartyIdent" element
     */
    public void unsetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "RelatedPartyCode" element
     */
    public java.lang.String getRelatedPartyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDPARTYCODE$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RelatedPartyCode" element
     */
    public org.apache.xmlbeans.XmlString xgetRelatedPartyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RELATEDPARTYCODE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "RelatedPartyCode" element
     */
    public boolean isSetRelatedPartyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATEDPARTYCODE$2) != 0;
        }
    }
    
    /**
     * Sets the "RelatedPartyCode" element
     */
    public void setRelatedPartyCode(java.lang.String relatedPartyCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RELATEDPARTYCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RELATEDPARTYCODE$2);
            }
            target.setStringValue(relatedPartyCode);
        }
    }
    
    /**
     * Sets (as xml) the "RelatedPartyCode" element
     */
    public void xsetRelatedPartyCode(org.apache.xmlbeans.XmlString relatedPartyCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RELATEDPARTYCODE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RELATEDPARTYCODE$2);
            }
            target.set(relatedPartyCode);
        }
    }
    
    /**
     * Unsets the "RelatedPartyCode" element
     */
    public void unsetRelatedPartyCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATEDPARTYCODE$2, 0);
        }
    }
    
    /**
     * Gets array of all "RelationExtraInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType[] getRelationExtraInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATIONEXTRAINFO$4, targetList);
            com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RelationExtraInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType getRelationExtraInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType)get_store().find_element_user(RELATIONEXTRAINFO$4, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "RelationExtraInfo" element
     */
    public int sizeOfRelationExtraInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONEXTRAINFO$4);
        }
    }
    
    /**
     * Sets array of all "RelationExtraInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRelationExtraInfoArray(com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType[] relationExtraInfoArray)
    {
        check_orphaned();
        arraySetterHelper(relationExtraInfoArray, RELATIONEXTRAINFO$4);
    }
    
    /**
     * Sets ith "RelationExtraInfo" element
     */
    public void setRelationExtraInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType relationExtraInfo)
    {
        generatedSetterHelperImpl(relationExtraInfo, RELATIONEXTRAINFO$4, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelationExtraInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType insertNewRelationExtraInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType)get_store().insert_element_user(RELATIONEXTRAINFO$4, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelationExtraInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType addNewRelationExtraInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RelationExtraInfoType)get_store().add_element_user(RELATIONEXTRAINFO$4);
            return target;
        }
    }
    
    /**
     * Removes the ith "RelationExtraInfo" element
     */
    public void removeRelationExtraInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONEXTRAINFO$4, i);
        }
    }
}
