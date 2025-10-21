/*
 * XML Type:  PersonDataTyp
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.impl;
/**
 * An XML PersonDataTyp(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication).
 *
 * This is a complex type.
 */
public class PersonDataTypImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp
{
    
    public PersonDataTypImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONTACT$0 = 
        new javax.xml.namespace.QName("", "Contact");
    
    
    /**
     * Gets the "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp getContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp)get_store().find_element_user(CONTACT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Contact" element
     */
    public void setContact(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp contact)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp)get_store().find_element_user(CONTACT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp)get_store().add_element_user(CONTACT$0);
            }
            target.set(contact);
        }
    }
    
    /**
     * Appends and returns a new empty "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp addNewContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.ContactTyp)get_store().add_element_user(CONTACT$0);
            return target;
        }
    }
}
