/*
 * XML Type:  PersonDataTyp
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.impl;
/**
 * An XML PersonDataTyp(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public class PersonDataTypImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp
{
    private static final long serialVersionUID = 1L;
    
    public PersonDataTypImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONTACT$0 = 
        new javax.xml.namespace.QName("", "Contact");
    private static final javax.xml.namespace.QName IDENTSELKEYS$2 = 
        new javax.xml.namespace.QName("", "IdentSelKeys");
    private static final javax.xml.namespace.QName CARDSELKEYS$4 = 
        new javax.xml.namespace.QName("", "CardSelKeys");
    private static final javax.xml.namespace.QName ACCTSELKEYS$6 = 
        new javax.xml.namespace.QName("", "AcctSelKeys");
    
    
    /**
     * Gets the "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ContactTyp getContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ContactTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ContactTyp)get_store().find_element_user(CONTACT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Contact" element
     */
    public boolean isSetContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTACT$0) != 0;
        }
    }
    
    /**
     * Sets the "Contact" element
     */
    public void setContact(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ContactTyp contact)
    {
        generatedSetterHelperImpl(contact, CONTACT$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ContactTyp addNewContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ContactTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ContactTyp)get_store().add_element_user(CONTACT$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Contact" element
     */
    public void unsetContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTACT$0, 0);
        }
    }
    
    /**
     * Gets the "IdentSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes getIdentSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().find_element_user(IDENTSELKEYS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "IdentSelKeys" element
     */
    public boolean isSetIdentSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(IDENTSELKEYS$2) != 0;
        }
    }
    
    /**
     * Sets the "IdentSelKeys" element
     */
    public void setIdentSelKeys(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes identSelKeys)
    {
        generatedSetterHelperImpl(identSelKeys, IDENTSELKEYS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "IdentSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes addNewIdentSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().add_element_user(IDENTSELKEYS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "IdentSelKeys" element
     */
    public void unsetIdentSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(IDENTSELKEYS$2, 0);
        }
    }
    
    /**
     * Gets the "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType getCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType)get_store().find_element_user(CARDSELKEYS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CardSelKeys" element
     */
    public boolean isSetCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CARDSELKEYS$4) != 0;
        }
    }
    
    /**
     * Sets the "CardSelKeys" element
     */
    public void setCardSelKeys(com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType cardSelKeys)
    {
        generatedSetterHelperImpl(cardSelKeys, CARDSELKEYS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CardSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType addNewCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cards.CardSelKeysType)get_store().add_element_user(CARDSELKEYS$4);
            return target;
        }
    }
    
    /**
     * Unsets the "CardSelKeys" element
     */
    public void unsetCardSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CARDSELKEYS$4, 0);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType)get_store().find_element_user(ACCTSELKEYS$6, 0);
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
            return get_store().count_elements(ACCTSELKEYS$6) != 0;
        }
    }
    
    /**
     * Sets the "AcctSelKeys" element
     */
    public void setAcctSelKeys(com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType acctSelKeys)
    {
        generatedSetterHelperImpl(acctSelKeys, ACCTSELKEYS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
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
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.AcctSelKeysType)get_store().add_element_user(ACCTSELKEYS$6);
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
            get_store().remove_element(ACCTSELKEYS$6, 0);
        }
    }
}
