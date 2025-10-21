/*
 * XML Type:  RetrievePartyRegistrationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML RetrievePartyRegistrationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class RetrievePartyRegistrationRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePartyRegistrationRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALSELKEYS$0 = 
        new javax.xml.namespace.QName("", "LegalSelKeys");
    private static final javax.xml.namespace.QName ACCTSELKEYS$2 = 
        new javax.xml.namespace.QName("", "AcctSelKeys");
    private static final javax.xml.namespace.QName PERSONALSELKEYS$4 = 
        new javax.xml.namespace.QName("", "PersonalSelKeys");
    private static final javax.xml.namespace.QName CONTACTSELKEYS$6 = 
        new javax.xml.namespace.QName("", "ContactSelKeys");
    private static final javax.xml.namespace.QName PARTYIDENT$8 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v6.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName PARTYACTION$10 = 
        new javax.xml.namespace.QName("", "PartyAction");
    private static final javax.xml.namespace.QName ACTION$12 = 
        new javax.xml.namespace.QName("", "Action");
    
    
    /**
     * Gets the "LegalSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes getLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().find_element_user(LEGALSELKEYS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalSelKeys" element
     */
    public boolean isSetLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALSELKEYS$0) != 0;
        }
    }
    
    /**
     * Sets the "LegalSelKeys" element
     */
    public void setLegalSelKeys(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes legalSelKeys)
    {
        generatedSetterHelperImpl(legalSelKeys, LEGALSELKEYS$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes addNewLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().add_element_user(LEGALSELKEYS$0);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalSelKeys" element
     */
    public void unsetLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALSELKEYS$0, 0);
        }
    }
    
    /**
     * Gets the "AcctSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType getAcctSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType)get_store().find_element_user(ACCTSELKEYS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctSelKeys" element
     */
    public boolean isSetAcctSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTSELKEYS$2) != 0;
        }
    }
    
    /**
     * Sets the "AcctSelKeys" element
     */
    public void setAcctSelKeys(com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType acctSelKeys)
    {
        generatedSetterHelperImpl(acctSelKeys, ACCTSELKEYS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType addNewAcctSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType)get_store().add_element_user(ACCTSELKEYS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctSelKeys" element
     */
    public void unsetAcctSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTSELKEYS$2, 0);
        }
    }
    
    /**
     * Gets the "PersonalSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PersonalSelKeysType getPersonalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PersonalSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PersonalSelKeysType)get_store().find_element_user(PERSONALSELKEYS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PersonalSelKeys" element
     */
    public boolean isSetPersonalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERSONALSELKEYS$4) != 0;
        }
    }
    
    /**
     * Sets the "PersonalSelKeys" element
     */
    public void setPersonalSelKeys(com.cibeg.www.esb.financial.objects.v6_0.party.PersonalSelKeysType personalSelKeys)
    {
        generatedSetterHelperImpl(personalSelKeys, PERSONALSELKEYS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonalSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.PersonalSelKeysType addNewPersonalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.PersonalSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.PersonalSelKeysType)get_store().add_element_user(PERSONALSELKEYS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "PersonalSelKeys" element
     */
    public void unsetPersonalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERSONALSELKEYS$4, 0);
        }
    }
    
    /**
     * Gets the "ContactSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ContactSelKeysType getContactSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.ContactSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.ContactSelKeysType)get_store().find_element_user(CONTACTSELKEYS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ContactSelKeys" element
     */
    public boolean isSetContactSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACTSELKEYS$6) != 0;
        }
    }
    
    /**
     * Sets the "ContactSelKeys" element
     */
    public void setContactSelKeys(com.cibeg.www.esb.financial.objects.v6_0.party.ContactSelKeysType contactSelKeys)
    {
        generatedSetterHelperImpl(contactSelKeys, CONTACTSELKEYS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ContactSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.ContactSelKeysType addNewContactSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.ContactSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.ContactSelKeysType)get_store().add_element_user(CONTACTSELKEYS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "ContactSelKeys" element
     */
    public void unsetContactSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACTSELKEYS$6, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$8, 0);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$8, 0);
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
            return get_store().count_elements(PARTYIDENT$8) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$8);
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
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$8);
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
            get_store().remove_element(PARTYIDENT$8, 0);
        }
    }
    
    /**
     * Gets the "PartyAction" element
     */
    public java.lang.String getPartyAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYACTION$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyAction" element
     */
    public com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType xgetPartyAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType)get_store().find_element_user(PARTYACTION$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyAction" element
     */
    public boolean isSetPartyAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYACTION$10) != 0;
        }
    }
    
    /**
     * Sets the "PartyAction" element
     */
    public void setPartyAction(java.lang.String partyAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYACTION$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYACTION$10);
            }
            target.setStringValue(partyAction);
        }
    }
    
    /**
     * Sets (as xml) the "PartyAction" element
     */
    public void xsetPartyAction(com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType partyAction)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType target = null;
            target = (com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType)get_store().find_element_user(PARTYACTION$10, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType)get_store().add_element_user(PARTYACTION$10);
            }
            target.set(partyAction);
        }
    }
    
    /**
     * Unsets the "PartyAction" element
     */
    public void unsetPartyAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYACTION$10, 0);
        }
    }
    
    /**
     * Gets the "Action" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action.Enum getAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$12, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Action" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action xgetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action)get_store().find_element_user(ACTION$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "Action" element
     */
    public boolean isSetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTION$12) != 0;
        }
    }
    
    /**
     * Sets the "Action" element
     */
    public void setAction(com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action.Enum action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTION$12);
            }
            target.setEnumValue(action);
        }
    }
    
    /**
     * Sets (as xml) the "Action" element
     */
    public void xsetAction(com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action)get_store().find_element_user(ACTION$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action)get_store().add_element_user(ACTION$12);
            }
            target.set(action);
        }
    }
    
    /**
     * Unsets the "Action" element
     */
    public void unsetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTION$12, 0);
        }
    }
    /**
     * An XML Action(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType$Action.
     */
    public static class ActionImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.party.RetrievePartyRegistrationRequestType.Action
    {
        private static final long serialVersionUID = 1L;
        
        public ActionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected ActionImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
