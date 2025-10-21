/*
 * An XML document type.
 * Localname: TerminateCardAccountFulfillmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one TerminateCardAccountFulfillmentRequest(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class TerminateCardAccountFulfillmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCardAccountFulfillmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TERMINATECARDACCOUNTFULFILLMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "TerminateCardAccountFulfillmentRequest");
    
    
    /**
     * Gets the "TerminateCardAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAcctInfoType getTerminateCardAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAcctInfoType)get_store().find_element_user(TERMINATECARDACCOUNTFULFILLMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TerminateCardAccountFulfillmentRequest" element
     */
    public void setTerminateCardAccountFulfillmentRequest(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAcctInfoType terminateCardAccountFulfillmentRequest)
    {
        generatedSetterHelperImpl(terminateCardAccountFulfillmentRequest, TERMINATECARDACCOUNTFULFILLMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TerminateCardAccountFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAcctInfoType addNewTerminateCardAccountFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAcctInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAcctInfoType)get_store().add_element_user(TERMINATECARDACCOUNTFULFILLMENTREQUEST$0);
            return target;
        }
    }
}
