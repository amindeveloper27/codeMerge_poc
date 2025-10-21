/*
 * An XML document type.
 * Localname: ConfigurePartyAuthenticationAssessmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one ConfigurePartyAuthenticationAssessmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class ConfigurePartyAuthenticationAssessmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ConfigurePartyAuthenticationAssessmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONFIGUREPARTYAUTHENTICATIONASSESSMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "ConfigurePartyAuthenticationAssessmentResponse");
    
    
    /**
     * Gets the "ConfigurePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseType getConfigurePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseType)get_store().find_element_user(CONFIGUREPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ConfigurePartyAuthenticationAssessmentResponse" element
     */
    public void setConfigurePartyAuthenticationAssessmentResponse(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseType configurePartyAuthenticationAssessmentResponse)
    {
        generatedSetterHelperImpl(configurePartyAuthenticationAssessmentResponse, CONFIGUREPARTYAUTHENTICATIONASSESSMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ConfigurePartyAuthenticationAssessmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseType addNewConfigurePartyAuthenticationAssessmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentResponseType)get_store().add_element_user(CONFIGUREPARTYAUTHENTICATIONASSESSMENTRESPONSE$0);
            return target;
        }
    }
}
