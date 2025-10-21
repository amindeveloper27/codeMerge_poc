/*
 * An XML document type.
 * Localname: NotifyPartyRegistration
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * A document containing one NotifyPartyRegistration(@http://www.cibeg.com/esb/financial/objects/v5.5/party) element.
 *
 * This is a complex type.
 */
public class NotifyPartyRegistrationDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationDocument
{
    private static final long serialVersionUID = 1L;
    
    public NotifyPartyRegistrationDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName NOTIFYPARTYREGISTRATION$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v5.5/party", "NotifyPartyRegistration");
    
    
    /**
     * Gets the "NotifyPartyRegistration" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationType getNotifyPartyRegistration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationType)get_store().find_element_user(NOTIFYPARTYREGISTRATION$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "NotifyPartyRegistration" element
     */
    public void setNotifyPartyRegistration(com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationType notifyPartyRegistration)
    {
        generatedSetterHelperImpl(notifyPartyRegistration, NOTIFYPARTYREGISTRATION$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "NotifyPartyRegistration" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationType addNewNotifyPartyRegistration()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.NotifyPartyRegistrationType)get_store().add_element_user(NOTIFYPARTYREGISTRATION$0);
            return target;
        }
    }
}
