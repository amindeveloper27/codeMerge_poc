/*
 * An XML document type.
 * Localname: RetrievePartyFundsFulfilmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one RetrievePartyFundsFulfilmentRequest(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrievePartyFundsFulfilmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePartyFundsFulfilmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEPARTYFUNDSFULFILMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "RetrievePartyFundsFulfilmentRequest");
    
    
    /**
     * Gets the "RetrievePartyFundsFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType getRetrievePartyFundsFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType)get_store().find_element_user(RETRIEVEPARTYFUNDSFULFILMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrievePartyFundsFulfilmentRequest" element
     */
    public void setRetrievePartyFundsFulfilmentRequest(com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType retrievePartyFundsFulfilmentRequest)
    {
        generatedSetterHelperImpl(retrievePartyFundsFulfilmentRequest, RETRIEVEPARTYFUNDSFULFILMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrievePartyFundsFulfilmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType addNewRetrievePartyFundsFulfilmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.RetrievePartyFundsFulfilmentRequestType)get_store().add_element_user(RETRIEVEPARTYFUNDSFULFILMENTREQUEST$0);
            return target;
        }
    }
}
