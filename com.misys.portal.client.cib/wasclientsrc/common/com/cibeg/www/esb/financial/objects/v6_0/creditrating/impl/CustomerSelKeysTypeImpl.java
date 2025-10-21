/*
 * XML Type:  CustomerSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating.impl;
/**
 * An XML CustomerSelKeysType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public class CustomerSelKeysTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.creditrating.CustomerSelKeysType
{
    private static final long serialVersionUID = 1L;
    
    public CustomerSelKeysTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PERSONNAME$0 = 
        new javax.xml.namespace.QName("", "PersonName");
    private static final javax.xml.namespace.QName LEGALIDENT$2 = 
        new javax.xml.namespace.QName("", "LegalIdent");
    private static final javax.xml.namespace.QName SURROGATE$4 = 
        new javax.xml.namespace.QName("", "Surrogate");
    private static final javax.xml.namespace.QName ADDRESS$6 = 
        new javax.xml.namespace.QName("", "Address");
    
    
    /**
     * Gets the "PersonName" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.PersonNameType getPersonName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.PersonNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.PersonNameType)get_store().find_element_user(PERSONNAME$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PersonName" element
     */
    public void setPersonName(com.cibeg.www.esb.financial.objects.v6_0.creditrating.PersonNameType personName)
    {
        generatedSetterHelperImpl(personName, PERSONNAME$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonName" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.PersonNameType addNewPersonName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.PersonNameType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.PersonNameType)get_store().add_element_user(PERSONNAME$0);
            return target;
        }
    }
    
    /**
     * Gets the "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType getLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType)get_store().find_element_user(LEGALIDENT$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "LegalIdent" element
     */
    public void setLegalIdent(com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType legalIdent)
    {
        generatedSetterHelperImpl(legalIdent, LEGALIDENT$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType addNewLegalIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentType)get_store().add_element_user(LEGALIDENT$2);
            return target;
        }
    }
    
    /**
     * Gets the "Surrogate" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateType getSurrogate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateType)get_store().find_element_user(SURROGATE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "Surrogate" element
     */
    public void setSurrogate(com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateType surrogate)
    {
        generatedSetterHelperImpl(surrogate, SURROGATE$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Surrogate" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateType addNewSurrogate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateType)get_store().add_element_user(SURROGATE$4);
            return target;
        }
    }
    
    /**
     * Gets the "Address" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType getAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType)get_store().find_element_user(ADDRESS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Address" element
     */
    public boolean isSetAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADDRESS$6) != 0;
        }
    }
    
    /**
     * Sets the "Address" element
     */
    public void setAddress(com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType address)
    {
        generatedSetterHelperImpl(address, ADDRESS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Address" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType addNewAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.creditrating.AddressType)get_store().add_element_user(ADDRESS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Address" element
     */
    public void unsetAddress()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADDRESS$6, 0);
        }
    }
}
