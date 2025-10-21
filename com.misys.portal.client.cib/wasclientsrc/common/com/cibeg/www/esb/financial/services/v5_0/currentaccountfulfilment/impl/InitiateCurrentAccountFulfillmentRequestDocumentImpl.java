/*
 * An XML document type.
 * Localname: InitiateCurrentAccountFulfillmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.InitiateCurrentAccountFulfillmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one InitiateCurrentAccountFulfillmentRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiateCurrentAccountFulfillmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.InitiateCurrentAccountFulfillmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCurrentAccountFulfillmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATECURRENTACCOUNTFULFILLMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "InitiateCurrentAccountFulfillmentRequest");
    
    
    /**
     * Gets the "InitiateCurrentAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType getInitiateCurrentAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType)get_store().find_element_user(INITIATECURRENTACCOUNTFULFILLMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiateCurrentAccountFulfillmentRequest" element
     */
    public void setInitiateCurrentAccountFulfillmentRequest(com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType initiateCurrentAccountFulfillmentRequest)
    {
        generatedSetterHelperImpl(initiateCurrentAccountFulfillmentRequest, INITIATECURRENTACCOUNTFULFILLMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiateCurrentAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType addNewInitiateCurrentAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentRequestType)get_store().add_element_user(INITIATECURRENTACCOUNTFULFILLMENTREQUEST$0);
            return target;
        }
    }
}
