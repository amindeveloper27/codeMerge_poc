/*
 * XML Type:  UpdatePartyRegistrationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML UpdatePartyRegistrationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class UpdatePartyRegistrationRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType
{
    private static final long serialVersionUID = 1L;
    
    public UpdatePartyRegistrationRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYACTION$0 = 
        new javax.xml.namespace.QName("", "PartyAction");
    private static final javax.xml.namespace.QName PERSONPARTYINFO$2 = 
        new javax.xml.namespace.QName("", "PersonPartyInfo");
    private static final javax.xml.namespace.QName CORPORATEDETAILSINFO$4 = 
        new javax.xml.namespace.QName("", "CorporateDetailsInfo");
    private static final javax.xml.namespace.QName EXTREF$6 = 
        new javax.xml.namespace.QName("", "ExtRef");
    
    
    /**
     * Gets array of all "PartyAction" elements
     */
    public java.lang.String[] getPartyActionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYACTION$0, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PartyAction" element
     */
    public java.lang.String getPartyActionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYACTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PartyAction" elements
     */
    public com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType[] xgetPartyActionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYACTION$0, targetList);
            com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType[] result = new com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PartyAction" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType xgetPartyActionArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType)get_store().find_element_user(PARTYACTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartyAction" element
     */
    public int sizeOfPartyActionArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYACTION$0);
        }
    }
    
    /**
     * Sets array of all "PartyAction" element
     */
    public void setPartyActionArray(java.lang.String[] partyActionArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyActionArray, PARTYACTION$0);
        }
    }
    
    /**
     * Sets ith "PartyAction" element
     */
    public void setPartyActionArray(int i, java.lang.String partyAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYACTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(partyAction);
        }
    }
    
    /**
     * Sets (as xml) array of all "PartyAction" element
     */
    public void xsetPartyActionArray(com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType[]partyActionArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyActionArray, PARTYACTION$0);
        }
    }
    
    /**
     * Sets (as xml) ith "PartyAction" element
     */
    public void xsetPartyActionArray(int i, com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType partyAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType)get_store().find_element_user(PARTYACTION$0, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(partyAction);
        }
    }
    
    /**
     * Inserts the value as the ith "PartyAction" element
     */
    public void insertPartyAction(int i, java.lang.String partyAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PARTYACTION$0, i);
            target.setStringValue(partyAction);
        }
    }
    
    /**
     * Appends the value as the last "PartyAction" element
     */
    public void addPartyAction(java.lang.String partyAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYACTION$0);
            target.setStringValue(partyAction);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyAction" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType insertNewPartyAction(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType)get_store().insert_element_user(PARTYACTION$0, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyAction" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType addNewPartyAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType)get_store().add_element_user(PARTYACTION$0);
            return target;
        }
    }
    
    /**
     * Removes the ith "PartyAction" element
     */
    public void removePartyAction(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYACTION$0, i);
        }
    }
    
    /**
     * Gets the "PersonPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType getPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType)get_store().find_element_user(PERSONPARTYINFO$2, 0);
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
            return get_store().count_elements(PERSONPARTYINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "PersonPartyInfo" element
     */
    public void setPersonPartyInfo(com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType personPartyInfo)
    {
        generatedSetterHelperImpl(personPartyInfo, PERSONPARTYINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType addNewPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType)get_store().add_element_user(PERSONPARTYINFO$2);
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
            get_store().remove_element(PERSONPARTYINFO$2, 0);
        }
    }
    
    /**
     * Gets the "CorporateDetailsInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType getCorporateDetailsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType)get_store().find_element_user(CORPORATEDETAILSINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CorporateDetailsInfo" element
     */
    public boolean isSetCorporateDetailsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPORATEDETAILSINFO$4) != 0;
        }
    }
    
    /**
     * Sets the "CorporateDetailsInfo" element
     */
    public void setCorporateDetailsInfo(com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType corporateDetailsInfo)
    {
        generatedSetterHelperImpl(corporateDetailsInfo, CORPORATEDETAILSINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorporateDetailsInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType addNewCorporateDetailsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType)get_store().add_element_user(CORPORATEDETAILSINFO$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CorporateDetailsInfo" element
     */
    public void unsetCorporateDetailsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPORATEDETAILSINFO$4, 0);
        }
    }
    
    /**
     * Gets the "ExtRef" element
     */
    public java.lang.String getExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ExtRef" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(EXTREF$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "ExtRef" element
     */
    public boolean isSetExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(EXTREF$6) != 0;
        }
    }
    
    /**
     * Sets the "ExtRef" element
     */
    public void setExtRef(java.lang.String extRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTREF$6);
            }
            target.setStringValue(extRef);
        }
    }
    
    /**
     * Sets (as xml) the "ExtRef" element
     */
    public void xsetExtRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type extRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().find_element_user(EXTREF$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type)get_store().add_element_user(EXTREF$6);
            }
            target.set(extRef);
        }
    }
    
    /**
     * Unsets the "ExtRef" element
     */
    public void unsetExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(EXTREF$6, 0);
        }
    }
}
