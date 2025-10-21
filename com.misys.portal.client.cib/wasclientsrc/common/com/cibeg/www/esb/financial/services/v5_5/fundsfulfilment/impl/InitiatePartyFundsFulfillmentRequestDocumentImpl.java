/*
 * An XML document type.
 * Localname: InitiatePartyFundsFulfillmentRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.InitiatePartyFundsFulfillmentRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one InitiatePartyFundsFulfillmentRequest(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiatePartyFundsFulfillmentRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.InitiatePartyFundsFulfillmentRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiatePartyFundsFulfillmentRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATEPARTYFUNDSFULFILLMENTREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "InitiatePartyFundsFulfillmentRequest");
    
    
    /**
     * Gets the "InitiatePartyFundsFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyInfoType getInitiatePartyFundsFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyInfoType)get_store().find_element_user(INITIATEPARTYFUNDSFULFILLMENTREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiatePartyFundsFulfillmentRequest" element
     */
    public void setInitiatePartyFundsFulfillmentRequest(com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyInfoType initiatePartyFundsFulfillmentRequest)
    {
        generatedSetterHelperImpl(initiatePartyFundsFulfillmentRequest, INITIATEPARTYFUNDSFULFILLMENTREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiatePartyFundsFulfillmentRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyInfoType addNewInitiatePartyFundsFulfillmentRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyInfoType)get_store().add_element_user(INITIATEPARTYFUNDSFULFILLMENTREQUEST$0);
            return target;
        }
    }
}
