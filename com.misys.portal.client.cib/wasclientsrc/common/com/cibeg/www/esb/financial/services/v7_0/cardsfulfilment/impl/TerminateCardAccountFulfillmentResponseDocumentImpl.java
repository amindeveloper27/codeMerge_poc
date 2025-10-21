/*
 * An XML document type.
 * Localname: TerminateCardAccountFulfillmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.impl;
/**
 * A document containing one TerminateCardAccountFulfillmentResponse(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment) element.
 *
 * This is a complex type.
 */
public class TerminateCardAccountFulfillmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountFulfillmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public TerminateCardAccountFulfillmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TERMINATECARDACCOUNTFULFILLMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment", "TerminateCardAccountFulfillmentResponse");
    
    
    /**
     * Gets the "TerminateCardAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountRsType getTerminateCardAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountRsType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountRsType)get_store().find_element_user(TERMINATECARDACCOUNTFULFILLMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TerminateCardAccountFulfillmentResponse" element
     */
    public void setTerminateCardAccountFulfillmentResponse(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountRsType terminateCardAccountFulfillmentResponse)
    {
        generatedSetterHelperImpl(terminateCardAccountFulfillmentResponse, TERMINATECARDACCOUNTFULFILLMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TerminateCardAccountFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountRsType addNewTerminateCardAccountFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountRsType target = null;
            target = (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.TerminateCardAccountRsType)get_store().add_element_user(TERMINATECARDACCOUNTFULFILLMENTRESPONSE$0);
            return target;
        }
    }
}
