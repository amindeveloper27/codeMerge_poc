/*
 * XML Type:  RegisterPartyRegistrationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.RegisterPartyRegistrationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML RegisterPartyRegistrationRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class RegisterPartyRegistrationRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.RegisterPartyRegistrationRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RegisterPartyRegistrationRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PERSONPARTYINFO$0 = 
        new javax.xml.namespace.QName("", "PersonPartyInfo");
    private static final javax.xml.namespace.QName EXTREF$2 = 
        new javax.xml.namespace.QName("", "ExtRef");
    
    
    /**
     * Gets the "PersonPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType getPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType)get_store().find_element_user(PERSONPARTYINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "PersonPartyInfo" element
     */
    public void setPersonPartyInfo(com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType personPartyInfo)
    {
        generatedSetterHelperImpl(personPartyInfo, PERSONPARTYINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType addNewPersonPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType)get_store().add_element_user(PERSONPARTYINFO$0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$2, 0);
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
    public com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetExtRef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(EXTREF$2, 0);
            return target;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(EXTREF$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(EXTREF$2);
            }
            target.setStringValue(extRef);
        }
    }
    
    /**
     * Sets (as xml) the "ExtRef" element
     */
    public void xsetExtRef(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type extRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type target = null;
            target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().find_element_user(EXTREF$2, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type)get_store().add_element_user(EXTREF$2);
            }
            target.set(extRef);
        }
    }
}
