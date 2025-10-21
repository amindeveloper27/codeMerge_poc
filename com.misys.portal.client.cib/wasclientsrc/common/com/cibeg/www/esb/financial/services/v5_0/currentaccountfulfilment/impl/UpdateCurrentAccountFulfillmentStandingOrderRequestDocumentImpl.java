/*
 * An XML document type.
 * Localname: UpdateCurrentAccountFulfillmentStandingOrderRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one UpdateCurrentAccountFulfillmentStandingOrderRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class UpdateCurrentAccountFulfillmentStandingOrderRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateCurrentAccountFulfillmentStandingOrderRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "UpdateCurrentAccountFulfillmentStandingOrderRequest");
    
    
    /**
     * Gets the "UpdateCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestType getUpdateCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestType)get_store().find_element_user(UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UpdateCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public void setUpdateCurrentAccountFulfillmentStandingOrderRequest(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestType updateCurrentAccountFulfillmentStandingOrderRequest)
    {
        generatedSetterHelperImpl(updateCurrentAccountFulfillmentStandingOrderRequest, UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UpdateCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestType addNewUpdateCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderRequestType)get_store().add_element_user(UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0);
            return target;
        }
    }
}
