/*
 * XML Type:  ContactSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.ContactSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML ContactSelKeysType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class ContactSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.ContactSelKeysType
{
    
    public ContactSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PHONELIST$0 = 
        new javax.xml.namespace.QName("", "PhoneList");
    
    
    /**
     * Gets the "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType getPhoneList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().find_element_user(PHONELIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PhoneList" element
     */
    public void setPhoneList(com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType phoneList)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().find_element_user(PHONELIST$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().add_element_user(PHONELIST$0);
            }
            target.set(phoneList);
        }
    }
    
    /**
     * Appends and returns a new empty "PhoneList" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType addNewPhoneList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PhoneListType)get_store().add_element_user(PHONELIST$0);
            return target;
        }
    }
}
