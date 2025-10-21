/*
 * An XML document type.
 * Localname: UpdateCurrentAccountFulfillmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one UpdateCurrentAccountFulfillmentRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class UpdateCurrentAccountFulfillmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateCurrentAccountFulfillmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATECURRENTACCOUNTFULFILLMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "UpdateCurrentAccountFulfillmentRequest");
    
    
    /**
     * Gets the "UpdateCurrentAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentRequestType getUpdateCurrentAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentRequestType)get_store().find_element_user(UPDATECURRENTACCOUNTFULFILLMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UpdateCurrentAccountFulfillmentRequest" element
     */
    public void setUpdateCurrentAccountFulfillmentRequest(com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentRequestType updateCurrentAccountFulfillmentRequest)
    {
        generatedSetterHelperImpl(updateCurrentAccountFulfillmentRequest, UPDATECURRENTACCOUNTFULFILLMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UpdateCurrentAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentRequestType addNewUpdateCurrentAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentRequestType)get_store().add_element_user(UPDATECURRENTACCOUNTFULFILLMENTREQUEST$0);
            return target;
        }
    }
}
