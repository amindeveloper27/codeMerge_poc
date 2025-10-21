/*
 * An XML document type.
 * Localname: ExecuteFundsFulfillmentRedemptionResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentRedemptionResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one ExecuteFundsFulfillmentRedemptionResponse(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteFundsFulfillmentRedemptionResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentRedemptionResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteFundsFulfillmentRedemptionResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTEFUNDSFULFILLMENTREDEMPTIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "ExecuteFundsFulfillmentRedemptionResponse");
    
    
    /**
     * Gets the "ExecuteFundsFulfillmentRedemptionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType getExecuteFundsFulfillmentRedemptionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType)get_store().find_element_user(EXECUTEFUNDSFULFILLMENTREDEMPTIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteFundsFulfillmentRedemptionResponse" element
     */
    public void setExecuteFundsFulfillmentRedemptionResponse(com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType executeFundsFulfillmentRedemptionResponse)
    {
        generatedSetterHelperImpl(executeFundsFulfillmentRedemptionResponse, EXECUTEFUNDSFULFILLMENTREDEMPTIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteFundsFulfillmentRedemptionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType addNewExecuteFundsFulfillmentRedemptionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType)get_store().add_element_user(EXECUTEFUNDSFULFILLMENTREDEMPTIONRESPONSE$0);
            return target;
        }
    }
}
