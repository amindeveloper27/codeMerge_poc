/*
 * An XML document type.
 * Localname: ExecuteCurrentAccountFulfillmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.ExecuteCurrentAccountFulfillmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one ExecuteCurrentAccountFulfillmentRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteCurrentAccountFulfillmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.ExecuteCurrentAccountFulfillmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCurrentAccountFulfillmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECURRENTACCOUNTFULFILLMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "ExecuteCurrentAccountFulfillmentRequest");
    
    
    /**
     * Gets the "ExecuteCurrentAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType getExecuteCurrentAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType)get_store().find_element_user(EXECUTECURRENTACCOUNTFULFILLMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteCurrentAccountFulfillmentRequest" element
     */
    public void setExecuteCurrentAccountFulfillmentRequest(com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType executeCurrentAccountFulfillmentRequest)
    {
        generatedSetterHelperImpl(executeCurrentAccountFulfillmentRequest, EXECUTECURRENTACCOUNTFULFILLMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteCurrentAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType addNewExecuteCurrentAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentRequestType)get_store().add_element_user(EXECUTECURRENTACCOUNTFULFILLMENTREQUEST$0);
            return target;
        }
    }
}
