/*
 * An XML document type.
 * Localname: ExecuteCardsFulfilmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one ExecuteCardsFulfilmentRequest(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteCardsFulfilmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCardsFulfilmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECARDSFULFILMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "ExecuteCardsFulfilmentRequest");
    
    
    /**
     * Gets the "ExecuteCardsFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType getExecuteCardsFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType)get_store().find_element_user(EXECUTECARDSFULFILMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteCardsFulfilmentRequest" element
     */
    public void setExecuteCardsFulfilmentRequest(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType executeCardsFulfilmentRequest)
    {
        generatedSetterHelperImpl(executeCardsFulfilmentRequest, EXECUTECARDSFULFILMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteCardsFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType addNewExecuteCardsFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentRequestType)get_store().add_element_user(EXECUTECARDSFULFILMENTREQUEST$0);
            return target;
        }
    }
}
