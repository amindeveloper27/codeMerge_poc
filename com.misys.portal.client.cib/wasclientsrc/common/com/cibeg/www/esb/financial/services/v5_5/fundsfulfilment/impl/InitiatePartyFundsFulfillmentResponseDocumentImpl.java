/*
 * An XML document type.
 * Localname: InitiatePartyFundsFulfillmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.InitiatePartyFundsFulfillmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one InitiatePartyFundsFulfillmentResponse(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class InitiatePartyFundsFulfillmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.InitiatePartyFundsFulfillmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public InitiatePartyFundsFulfillmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName INITIATEPARTYFUNDSFULFILLMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "InitiatePartyFundsFulfillmentResponse");
    
    
    /**
     * Gets the "InitiatePartyFundsFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyResponseType getInitiatePartyFundsFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyResponseType)get_store().find_element_user(INITIATEPARTYFUNDSFULFILLMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "InitiatePartyFundsFulfillmentResponse" element
     */
    public void setInitiatePartyFundsFulfillmentResponse(com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyResponseType initiatePartyFundsFulfillmentResponse)
    {
        generatedSetterHelperImpl(initiatePartyFundsFulfillmentResponse, INITIATEPARTYFUNDSFULFILLMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "InitiatePartyFundsFulfillmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyResponseType addNewInitiatePartyFundsFulfillmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundPartyResponseType)get_store().add_element_user(INITIATEPARTYFUNDSFULFILLMENTRESPONSE$0);
            return target;
        }
    }
}
