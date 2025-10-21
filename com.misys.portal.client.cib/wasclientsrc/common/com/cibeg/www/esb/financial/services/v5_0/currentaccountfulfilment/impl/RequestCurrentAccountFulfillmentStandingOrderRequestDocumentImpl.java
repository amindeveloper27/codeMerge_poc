/*
 * An XML document type.
 * Localname: RequestCurrentAccountFulfillmentStandingOrderRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RequestCurrentAccountFulfillmentStandingOrderRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RequestCurrentAccountFulfillmentStandingOrderRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RequestCurrentAccountFulfillmentStandingOrderRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RequestCurrentAccountFulfillmentStandingOrderRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RequestCurrentAccountFulfillmentStandingOrderRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RequestCurrentAccountFulfillmentStandingOrderRequest");
    
    
    /**
     * Gets the "RequestCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtInfoType getRequestCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtInfoType)get_store().find_element_user(REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RequestCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public void setRequestCurrentAccountFulfillmentStandingOrderRequest(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtInfoType requestCurrentAccountFulfillmentStandingOrderRequest)
    {
        generatedSetterHelperImpl(requestCurrentAccountFulfillmentStandingOrderRequest, REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RequestCurrentAccountFulfillmentStandingOrderRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtInfoType addNewRequestCurrentAccountFulfillmentStandingOrderRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtInfoType)get_store().add_element_user(REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERREQUEST$0);
            return target;
        }
    }
}
