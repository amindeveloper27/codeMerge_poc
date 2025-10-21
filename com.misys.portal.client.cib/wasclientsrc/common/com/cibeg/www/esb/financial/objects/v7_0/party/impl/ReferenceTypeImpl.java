/*
 * XML Type:  ReferenceType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML ReferenceType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class ReferenceTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceType
{
    private static final long serialVersionUID = 1L;
    
    public ReferenceTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NAME$0 = 
        new javax.xml.namespace.QName("", "Name");
    private static final javax.xml.namespace.QName CONTACT$2 = 
        new javax.xml.namespace.QName("", "Contact");
    
    
    /**
     * Gets the "Name" element
     */
    public java.lang.String getName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Name" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.C35Type xgetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().find_element_user(NAME$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "Name" element
     */
    public boolean isSetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NAME$0) != 0;
        }
    }
    
    /**
     * Sets the "Name" element
     */
    public void setName(java.lang.String name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    /**
     * Sets (as xml) the "Name" element
     */
    public void xsetName(com.cibeg.www.esb.common.v7_0.simpletypes.C35Type name)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.C35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().find_element_user(NAME$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.C35Type)get_store().add_element_user(NAME$0);
            }
            target.set(name);
        }
    }
    
    /**
     * Unsets the "Name" element
     */
    public void unsetName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NAME$0, 0);
        }
    }
    
    /**
     * Gets the "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType getContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().find_element_user(CONTACT$2, 0);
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
            return get_store().count_elements(CONTACT$2) != 0;
        }
    }
    
    /**
     * Sets the "Contact" element
     */
    public void setContact(com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType contact)
    {
        generatedSetterHelperImpl(contact, CONTACT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Contact" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType addNewContact()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PhoneListType)get_store().add_element_user(CONTACT$2);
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
            get_store().remove_element(CONTACT$2, 0);
        }
    }
}
