/*
 * An XML document type.
 * Localname: EvaluatePartyAuthenticationAssessmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one EvaluatePartyAuthenticationAssessmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class EvaluatePartyAuthenticationAssessmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public EvaluatePartyAuthenticationAssessmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EVALUATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "EvaluatePartyAuthenticationAssessmentResponse");
    
    
    /**
     * Gets the "EvaluatePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType getEvaluatePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType)get_store().find_element_user(EVALUATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "EvaluatePartyAuthenticationAssessmentResponse" element
     */
    public void setEvaluatePartyAuthenticationAssessmentResponse(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType evaluatePartyAuthenticationAssessmentResponse)
    {
        generatedSetterHelperImpl(evaluatePartyAuthenticationAssessmentResponse, EVALUATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "EvaluatePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType addNewEvaluatePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentResponseType)get_store().add_element_user(EVALUATEPARTYAUTHENTICATIONASSESSMENTRESPONSE$0);
            return target;
        }
    }
}
