/*
 * An XML document type.
 * Localname: RetrieveCurrentAccountFulfillmentStandingOrderResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RetrieveCurrentAccountFulfillmentStandingOrderResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCurrentAccountFulfillmentStandingOrderResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCurrentAccountFulfillmentStandingOrderResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RetrieveCurrentAccountFulfillmentStandingOrderResponse");
    
    
    /**
     * Gets the "RetrieveCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType getRetrieveCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType)get_store().find_element_user(RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public void setRetrieveCurrentAccountFulfillmentStandingOrderResponse(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType retrieveCurrentAccountFulfillmentStandingOrderResponse)
    {
        generatedSetterHelperImpl(retrieveCurrentAccountFulfillmentStandingOrderResponse, RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCurrentAccountFulfillmentStandingOrderResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType addNewRetrieveCurrentAccountFulfillmentStandingOrderResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType)get_store().add_element_user(RETRIEVECURRENTACCOUNTFULFILLMENTSTANDINGORDERRESPONSE$0);
            return target;
        }
    }
}
