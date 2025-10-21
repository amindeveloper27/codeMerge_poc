/*
 * An XML document type.
 * Localname: AuthorizePartyAuthenticationAssessmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one AuthorizePartyAuthenticationAssessmentRequest(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class AuthorizePartyAuthenticationAssessmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public AuthorizePartyAuthenticationAssessmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AUTHORIZEPARTYAUTHENTICATIONASSESSMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "AuthorizePartyAuthenticationAssessmentRequest");
    
    
    /**
     * Gets the "AuthorizePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType getAuthorizePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType)get_store().find_element_user(AUTHORIZEPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AuthorizePartyAuthenticationAssessmentRequest" element
     */
    public void setAuthorizePartyAuthenticationAssessmentRequest(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType authorizePartyAuthenticationAssessmentRequest)
    {
        generatedSetterHelperImpl(authorizePartyAuthenticationAssessmentRequest, AUTHORIZEPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AuthorizePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType addNewAuthorizePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType)get_store().add_element_user(AUTHORIZEPARTYAUTHENTICATIONASSESSMENTREQUEST$0);
            return target;
        }
    }
}
