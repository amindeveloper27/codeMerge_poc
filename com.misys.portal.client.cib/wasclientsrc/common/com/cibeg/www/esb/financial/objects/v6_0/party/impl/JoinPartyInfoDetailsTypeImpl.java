/*
 * XML Type:  JoinPartyInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.JoinPartyInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML JoinPartyInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class JoinPartyInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.JoinPartyInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public JoinPartyInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYPOSITION$0 = 
        new javax.xml.namespace.QName("", "PartyPosition");
    private static final javax.xml.namespace.QName PARTYIDENT$2 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName PERSONDATA$4 = 
        new javax.xml.namespace.QName("", "PersonData");
    
    
    /**
     * Gets the "PartyPosition" element
     */
    public int getPartyPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYPOSITION$0, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyPosition" element
     */
    public org.apache.xmlbeans.XmlInt xgetPartyPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(PARTYPOSITION$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyPosition" element
     */
    public boolean isSetPartyPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYPOSITION$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyPosition" element
     */
    public void setPartyPosition(int partyPosition)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYPOSITION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYPOSITION$0);
            }
            target.setIntValue(partyPosition);
        }
    }
    
    /**
     * Sets (as xml) the "PartyPosition" element
     */
    public void xsetPartyPosition(org.apache.xmlbeans.XmlInt partyPosition)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(PARTYPOSITION$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(PARTYPOSITION$0);
            }
            target.set(partyPosition);
        }
    }
    
    /**
     * Unsets the "PartyPosition" element
     */
    public void unsetPartyPosition()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYPOSITION$0, 0);
        }
    }
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$2, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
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
            return get_store().count_elements(PARTYIDENT$2) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$2);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$2);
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
            get_store().remove_element(PARTYIDENT$2, 0);
        }
    }
    
    /**
     * Gets the "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType getPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType)get_store().find_element_user(PERSONDATA$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PersonData" element
     */
    public void setPersonData(com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType personData)
    {
        generatedSetterHelperImpl(personData, PERSONDATA$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType addNewPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PersonDataType)get_store().add_element_user(PERSONDATA$4);
            return target;
        }
    }
}
