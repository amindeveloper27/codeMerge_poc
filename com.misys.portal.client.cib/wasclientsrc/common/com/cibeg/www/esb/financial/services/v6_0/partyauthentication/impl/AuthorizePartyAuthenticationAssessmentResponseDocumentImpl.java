/*
 * An XML document type.
 * Localname: AuthorizePartyAuthenticationAssessmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one AuthorizePartyAuthenticationAssessmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class AuthorizePartyAuthenticationAssessmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public AuthorizePartyAuthenticationAssessmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName AUTHORIZEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "AuthorizePartyAuthenticationAssessmentResponse");
    
    
    /**
     * Gets the "AuthorizePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType getAuthorizePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType)get_store().find_element_user(AUTHORIZEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "AuthorizePartyAuthenticationAssessmentResponse" element
     */
    public void setAuthorizePartyAuthenticationAssessmentResponse(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType authorizePartyAuthenticationAssessmentResponse)
    {
        generatedSetterHelperImpl(authorizePartyAuthenticationAssessmentResponse, AUTHORIZEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AuthorizePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType addNewAuthorizePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType)get_store().add_element_user(AUTHORIZEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0);
            return target;
        }
    }
}
