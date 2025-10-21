/*
 * An XML document type.
 * Localname: UpdateCurrentAccountFulfillmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one UpdateCurrentAccountFulfillmentResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class UpdateCurrentAccountFulfillmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public UpdateCurrentAccountFulfillmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName UPDATECURRENTACCOUNTFULFILLMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "UpdateCurrentAccountFulfillmentResponse");
    
    
    /**
     * Gets the "UpdateCurrentAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentResponseType getUpdateCurrentAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentResponseType)get_store().find_element_user(UPDATECURRENTACCOUNTFULFILLMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "UpdateCurrentAccountFulfillmentResponse" element
     */
    public void setUpdateCurrentAccountFulfillmentResponse(com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentResponseType updateCurrentAccountFulfillmentResponse)
    {
        generatedSetterHelperImpl(updateCurrentAccountFulfillmentResponse, UPDATECURRENTACCOUNTFULFILLMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "UpdateCurrentAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentResponseType addNewUpdateCurrentAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.UpdateCurrentAccountFulfillmentResponseType)get_store().add_element_user(UPDATECURRENTACCOUNTFULFILLMENTRESPONSE$0);
            return target;
        }
    }
}
