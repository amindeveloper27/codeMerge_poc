/*
 * An XML document type.
 * Localname: RetrieveCurrentAccountFulfillmentStandingOrderRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RetrieveCurrentAccountFulfillmentStandingOrderRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCurrentAccountFulfillmentStandingOrderRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCurrentAccountFulfillmentStandingOrderRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RetrieveCurrentAccountFulfillmentStandingOrderRequest");
    
    
    /**
     * Gets the "RetrieveCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType getRetrieveCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType)get_store().find_element_user(RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public void setRetrieveCurrentAccountFulfillmentStandingOrderRequest(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType retrieveCurrentAccountFulfillmentStandingOrderRequest)
    {
        generatedSetterHelperImpl(retrieveCurrentAccountFulfillmentStandingOrderRequest, RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType addNewRetrieveCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRqType)get_store().add_element_user(RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0);
            return target;
        }
    }
}
