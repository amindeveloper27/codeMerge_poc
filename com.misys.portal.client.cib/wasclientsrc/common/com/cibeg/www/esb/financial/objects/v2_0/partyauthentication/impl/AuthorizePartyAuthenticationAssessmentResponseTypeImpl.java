/*
 * XML Type:  AuthorizePartyAuthenticationAssessmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.impl;
/**
 * An XML AuthorizePartyAuthenticationAssessmentResponseType(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication).
 *
 * This is a complex type.
 */
public class AuthorizePartyAuthenticationAssessmentResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType
{
    
    public AuthorizePartyAuthenticationAssessmentResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName STATUS$0 = 
        new javax.xml.namespace.QName("", "Status");
    
    
    /**
     * Gets the "Status" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype getStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype)get_store().find_element_user(STATUS$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Status" element
     */
    public boolean isSetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STATUS$0) != 0;
        }
    }
    
    /**
     * Sets the "Status" element
     */
    public void setStatus(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype status)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype)get_store().find_element_user(STATUS$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype)get_store().add_element_user(STATUS$0);
            }
            target.set(status);
        }
    }
    
    /**
     * Appends and returns a new empty "Status" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype addNewStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.Statustype)get_store().add_element_user(STATUS$0);
            return target;
        }
    }
    
    /**
     * Unsets the "Status" element
     */
    public void unsetStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STATUS$0, 0);
        }
    }
}
