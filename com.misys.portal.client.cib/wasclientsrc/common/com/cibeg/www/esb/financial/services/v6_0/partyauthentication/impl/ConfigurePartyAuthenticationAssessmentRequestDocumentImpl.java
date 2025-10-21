/*
 * An XML document type.
 * Localname: ConfigurePartyAuthenticationAssessmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication.impl;
/**
 * A document containing one ConfigurePartyAuthenticationAssessmentRequest(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public class ConfigurePartyAuthenticationAssessmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ConfigurePartyAuthenticationAssessmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONFIGUREPARTYAUTHENTICATIONASSESSMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication", "ConfigurePartyAuthenticationAssessmentRequest");
    
    
    /**
     * Gets the "ConfigurePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType getConfigurePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType)get_store().find_element_user(CONFIGUREPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ConfigurePartyAuthenticationAssessmentRequest" element
     */
    public void setConfigurePartyAuthenticationAssessmentRequest(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType configurePartyAuthenticationAssessmentRequest)
    {
        generatedSetterHelperImpl(configurePartyAuthenticationAssessmentRequest, CONFIGUREPARTYAUTHENTICATIONASSESSMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ConfigurePartyAuthenticationAssessmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType addNewConfigurePartyAuthenticationAssessmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType)get_store().add_element_user(CONFIGUREPARTYAUTHENTICATIONASSESSMENTREQUEST$0);
            return target;
        }
    }
}
