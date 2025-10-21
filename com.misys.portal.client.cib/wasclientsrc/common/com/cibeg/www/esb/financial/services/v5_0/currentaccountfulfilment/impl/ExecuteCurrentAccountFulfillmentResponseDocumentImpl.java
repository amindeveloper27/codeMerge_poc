/*
 * An XML document type.
 * Localname: ExecuteCurrentAccountFulfillmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.ExecuteCurrentAccountFulfillmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one ExecuteCurrentAccountFulfillmentResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteCurrentAccountFulfillmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.ExecuteCurrentAccountFulfillmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCurrentAccountFulfillmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECURRENTACCOUNTFULFILLMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "ExecuteCurrentAccountFulfillmentResponse");
    
    
    /**
     * Gets the "ExecuteCurrentAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentResponseType getExecuteCurrentAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentResponseType)get_store().find_element_user(EXECUTECURRENTACCOUNTFULFILLMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteCurrentAccountFulfillmentResponse" element
     */
    public void setExecuteCurrentAccountFulfillmentResponse(com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentResponseType executeCurrentAccountFulfillmentResponse)
    {
        generatedSetterHelperImpl(executeCurrentAccountFulfillmentResponse, EXECUTECURRENTACCOUNTFULFILLMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteCurrentAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentResponseType addNewExecuteCurrentAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.ExecuteCurrentAccountFulfillmentResponseType)get_store().add_element_user(EXECUTECURRENTACCOUNTFULFILLMENTRESPONSE$0);
            return target;
        }
    }
}
