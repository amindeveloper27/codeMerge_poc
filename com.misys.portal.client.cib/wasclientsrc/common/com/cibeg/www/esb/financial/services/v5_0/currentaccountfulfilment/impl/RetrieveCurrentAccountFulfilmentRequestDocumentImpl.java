/*
 * An XML document type.
 * Localname: RetrieveCurrentAccountFulfilmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RetrieveCurrentAccountFulfilmentRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCurrentAccountFulfilmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCurrentAccountFulfilmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECURRENTACCOUNTFULFILMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RetrieveCurrentAccountFulfilmentRequest");
    
    
    /**
     * Gets the "RetrieveCurrentAccountFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType getRetrieveCurrentAccountFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType)get_store().find_element_user(RETRIEVECURRENTACCOUNTFULFILMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCurrentAccountFulfilmentRequest" element
     */
    public void setRetrieveCurrentAccountFulfilmentRequest(com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType retrieveCurrentAccountFulfilmentRequest)
    {
        generatedSetterHelperImpl(retrieveCurrentAccountFulfilmentRequest, RETRIEVECURRENTACCOUNTFULFILMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCurrentAccountFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType addNewRetrieveCurrentAccountFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountSelKeysType)get_store().add_element_user(RETRIEVECURRENTACCOUNTFULFILMENTREQUEST$0);
            return target;
        }
    }
}
