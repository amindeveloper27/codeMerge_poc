/*
 * An XML document type.
 * Localname: ActivatePartyAuthenticationAssessmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one ActivatePartyAuthenticationAssessmentRequest(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class ActivatePartyAuthenticationAssessmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ActivatePartyAuthenticationAssessmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACTIVATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "ActivatePartyAuthenticationAssessmentRequest");
    
    
    /**
     * Gets the "ActivatePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType getActivatePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType)get_store().find_element_user(ACTIVATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ActivatePartyAuthenticationAssessmentRequest" element
     */
    public void setActivatePartyAuthenticationAssessmentRequest(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType activatePartyAuthenticationAssessmentRequest)
    {
        generatedSetterHelperImpl(activatePartyAuthenticationAssessmentRequest, ACTIVATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ActivatePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType addNewActivatePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType)get_store().add_element_user(ACTIVATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0);
            return target;
        }
    }
}
