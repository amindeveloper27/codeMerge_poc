/*
 * An XML document type.
 * Localname: ConfigureCardCredntialsResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.impl;
/**
 * A document containing one ConfigureCardCredntialsResponse(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class ConfigureCardCredntialsResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ConfigureCardCredntialsResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ConfigureCardCredntialsResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CONFIGURECARDCREDNTIALSRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment", "ConfigureCardCredntialsResponse");
    
    
    /**
     * Gets the "ConfigureCardCredntialsResponse" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp getConfigureCardCredntialsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp)get_store().find_element_user(CONFIGURECARDCREDNTIALSRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ConfigureCardCredntialsResponse" element
     */
    public void setConfigureCardCredntialsResponse(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp configureCardCredntialsResponse)
    {
        generatedSetterHelperImpl(configureCardCredntialsResponse, CONFIGURECARDCREDNTIALSRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ConfigureCardCredntialsResponse" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp addNewConfigureCardCredntialsResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardCredntialsResp)get_store().add_element_user(CONFIGURECARDCREDNTIALSRESPONSE$0);
            return target;
        }
    }
}
