/*
 * An XML document type.
 * Localname: UpdateCurrentAccountFulfillmentStandingOrderResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one UpdateCurrentAccountFulfillmentStandingOrderResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class UpdateCurrentAccountFulfillmentStandingOrderResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateCurrentAccountFulfillmentStandingOrderResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "UpdateCurrentAccountFulfillmentStandingOrderResponse");
    
    
    /**
     * Gets the "UpdateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType getUpdateCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType)get_store().find_element_user(UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UpdateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public void setUpdateCurrentAccountFulfillmentStandingOrderResponse(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType updateCurrentAccountFulfillmentStandingOrderResponse)
    {
        generatedSetterHelperImpl(updateCurrentAccountFulfillmentStandingOrderResponse, UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UpdateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType addNewUpdateCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType)get_store().add_element_user(UPDATECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0);
            return target;
        }
    }
}
