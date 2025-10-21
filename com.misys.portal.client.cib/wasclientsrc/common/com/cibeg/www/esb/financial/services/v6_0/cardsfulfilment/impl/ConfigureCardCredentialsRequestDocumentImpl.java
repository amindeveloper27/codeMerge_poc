/*
 * An XML document type.
 * Localname: ConfigureCardCredentialsRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one ConfigureCardCredentialsRequest(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class ConfigureCardCredentialsRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ConfigureCardCredentialsRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ConfigureCardCredentialsRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONFIGURECARDCREDENTIALSREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "ConfigureCardCredentialsRequest");
    
    
    /**
     * Gets the "ConfigureCardCredentialsRequest" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials getConfigureCardCredentialsRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials)get_store().find_element_user(CONFIGURECARDCREDENTIALSREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ConfigureCardCredentialsRequest" element
     */
    public void setConfigureCardCredentialsRequest(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials configureCardCredentialsRequest)
    {
        generatedSetterHelperImpl(configureCardCredentialsRequest, CONFIGURECARDCREDENTIALSREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ConfigureCardCredentialsRequest" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials addNewConfigureCardCredentialsRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntials)get_store().add_element_user(CONFIGURECARDCREDENTIALSREQUEST$0);
            return target;
        }
    }
}
