/*
 * An XML document type.
 * Localname: ActivatePartyAuthenticationAssessmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one ActivatePartyAuthenticationAssessmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class ActivatePartyAuthenticationAssessmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ActivatePartyAuthenticationAssessmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName ACTIVATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "ActivatePartyAuthenticationAssessmentResponse");
    
    
    /**
     * Gets the "ActivatePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseType getActivatePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseType)get_store().find_element_user(ACTIVATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ActivatePartyAuthenticationAssessmentResponse" element
     */
    public void setActivatePartyAuthenticationAssessmentResponse(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseType activatePartyAuthenticationAssessmentResponse)
    {
        generatedSetterHelperImpl(activatePartyAuthenticationAssessmentResponse, ACTIVATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ActivatePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseType addNewActivatePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentResponseType)get_store().add_element_user(ACTIVATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0);
            return target;
        }
    }
}
