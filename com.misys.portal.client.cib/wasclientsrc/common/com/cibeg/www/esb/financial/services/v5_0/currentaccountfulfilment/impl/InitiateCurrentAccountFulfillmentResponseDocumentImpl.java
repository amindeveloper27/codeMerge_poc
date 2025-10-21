/*
 * An XML document type.
 * Localname: InitiateCurrentAccountFulfillmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.InitiateCurrentAccountFulfillmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one InitiateCurrentAccountFulfillmentResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiateCurrentAccountFulfillmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.InitiateCurrentAccountFulfillmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiateCurrentAccountFulfillmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATECURRENTACCOUNTFULFILLMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "InitiateCurrentAccountFulfillmentResponse");
    
    
    /**
     * Gets the "InitiateCurrentAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentResponseType getInitiateCurrentAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentResponseType)get_store().find_element_user(INITIATECURRENTACCOUNTFULFILLMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiateCurrentAccountFulfillmentResponse" element
     */
    public void setInitiateCurrentAccountFulfillmentResponse(com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentResponseType initiateCurrentAccountFulfillmentResponse)
    {
        generatedSetterHelperImpl(initiateCurrentAccountFulfillmentResponse, INITIATECURRENTACCOUNTFULFILLMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiateCurrentAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentResponseType addNewInitiateCurrentAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.InitiateCurrentAccountFulfillmentResponseType)get_store().add_element_user(INITIATECURRENTACCOUNTFULFILLMENTRESPONSE$0);
            return target;
        }
    }
}
