/*
 * An XML document type.
 * Localname: RequestCurrentAccountFulfillmentStandingOrderResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RequestCurrentAccountFulfillmentStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RequestCurrentAccountFulfillmentStandingOrderResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RequestCurrentAccountFulfillmentStandingOrderResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RequestCurrentAccountFulfillmentStandingOrderResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RequestCurrentAccountFulfillmentStandingOrderResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RequestCurrentAccountFulfillmentStandingOrderResponse");
    
    
    /**
     * Gets the "RequestCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType getRequestCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType)get_store().find_element_user(REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RequestCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public void setRequestCurrentAccountFulfillmentStandingOrderResponse(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType requestCurrentAccountFulfillmentStandingOrderResponse)
    {
        generatedSetterHelperImpl(requestCurrentAccountFulfillmentStandingOrderResponse, REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RequestCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType addNewRequestCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType)get_store().add_element_user(REQUESTCURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0);
            return target;
        }
    }
}
