/*
 * An XML document type.
 * Localname: ExecuteCardsFulfilmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one ExecuteCardsFulfilmentResponse(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteCardsFulfilmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardsFulfilmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCardsFulfilmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECARDSFULFILMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "ExecuteCardsFulfilmentResponse");
    
    
    /**
     * Gets the "ExecuteCardsFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType getExecuteCardsFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType)get_store().find_element_user(EXECUTECARDSFULFILMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteCardsFulfilmentResponse" element
     */
    public void setExecuteCardsFulfilmentResponse(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType executeCardsFulfilmentResponse)
    {
        generatedSetterHelperImpl(executeCardsFulfilmentResponse, EXECUTECARDSFULFILMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteCardsFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType addNewExecuteCardsFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType)get_store().add_element_user(EXECUTECARDSFULFILMENTRESPONSE$0);
            return target;
        }
    }
}
