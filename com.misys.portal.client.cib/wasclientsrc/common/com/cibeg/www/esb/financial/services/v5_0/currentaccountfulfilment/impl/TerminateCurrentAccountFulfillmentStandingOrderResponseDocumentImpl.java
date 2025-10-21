/*
 * An XML document type.
 * Localname: TerminateCurrentAccountFulfillmentStandingOrderResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one TerminateCurrentAccountFulfillmentStandingOrderResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class TerminateCurrentAccountFulfillmentStandingOrderResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.TerminateCurrentAccountFulfillmentStandingOrderResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCurrentAccountFulfillmentStandingOrderResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "TerminateCurrentAccountFulfillmentStandingOrderResponse");
    
    
    /**
     * Gets the "TerminateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType getTerminateCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType)get_store().find_element_user(TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TerminateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public void setTerminateCurrentAccountFulfillmentStandingOrderResponse(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType terminateCurrentAccountFulfillmentStandingOrderResponse)
    {
        generatedSetterHelperImpl(terminateCurrentAccountFulfillmentStandingOrderResponse, TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TerminateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType addNewTerminateCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType)get_store().add_element_user(TERMINATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0);
            return target;
        }
    }
}
