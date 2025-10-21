/*
 * An XML document type.
 * Localname: EvaluatePartyAuthenticationAssessmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one EvaluatePartyAuthenticationAssessmentRequest(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class EvaluatePartyAuthenticationAssessmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public EvaluatePartyAuthenticationAssessmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EVALUATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "EvaluatePartyAuthenticationAssessmentRequest");
    
    
    /**
     * Gets the "EvaluatePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType getEvaluatePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType)get_store().find_element_user(EVALUATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "EvaluatePartyAuthenticationAssessmentRequest" element
     */
    public void setEvaluatePartyAuthenticationAssessmentRequest(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType evaluatePartyAuthenticationAssessmentRequest)
    {
        generatedSetterHelperImpl(evaluatePartyAuthenticationAssessmentRequest, EVALUATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "EvaluatePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType addNewEvaluatePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType)get_store().add_element_user(EVALUATEPARTYAUTHENTICATIONASSESSMENTREQUEST$0);
            return target;
        }
    }
}
