/*
 * An XML document type.
 * Localname: TerminateCurrentAccountFulfillmentStandingOrderRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one TerminateCurrentAccountFulfillmentStandingOrderRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class TerminateCurrentAccountFulfillmentStandingOrderRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCurrentAccountFulfillmentStandingOrderRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "TerminateCurrentAccountFulfillmentStandingOrderRequest");
    
    
    /**
     * Gets the "TerminateCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType getTerminateCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType)get_store().find_element_user(TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TerminateCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public void setTerminateCurrentAccountFulfillmentStandingOrderRequest(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType terminateCurrentAccountFulfillmentStandingOrderRequest)
    {
        generatedSetterHelperImpl(terminateCurrentAccountFulfillmentStandingOrderRequest, TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TerminateCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType addNewTerminateCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderRequestType)get_store().add_element_user(TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0);
            return target;
        }
    }
}
