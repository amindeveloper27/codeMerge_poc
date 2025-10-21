/*
 * An XML document type.
 * Localname: RetrieveCurrentAccountFulfilmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RetrieveCurrentAccountFulfilmentResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveCurrentAccountFulfilmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfilmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveCurrentAccountFulfilmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECURRENTACCOUNTFULFILMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RetrieveCurrentAccountFulfilmentResponse");
    
    
    /**
     * Gets the "RetrieveCurrentAccountFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType getRetrieveCurrentAccountFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType)get_store().find_element_user(RETRIEVECURRENTACCOUNTFULFILMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveCurrentAccountFulfilmentResponse" element
     */
    public void setRetrieveCurrentAccountFulfilmentResponse(com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType retrieveCurrentAccountFulfilmentResponse)
    {
        generatedSetterHelperImpl(retrieveCurrentAccountFulfilmentResponse, RETRIEVECURRENTACCOUNTFULFILMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveCurrentAccountFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType addNewRetrieveCurrentAccountFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType)get_store().add_element_user(RETRIEVECURRENTACCOUNTFULFILMENTRESPONSE$0);
            return target;
        }
    }
}
