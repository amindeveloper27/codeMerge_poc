/*
 * An XML document type.
 * Localname: ExecuteFundsFulfillmentSubscriptionResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one ExecuteFundsFulfillmentSubscriptionResponse(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteFundsFulfillmentSubscriptionResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteFundsFulfillmentSubscriptionResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "ExecuteFundsFulfillmentSubscriptionResponse");
    
    
    /**
     * Gets the "ExecuteFundsFulfillmentSubscriptionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType getExecuteFundsFulfillmentSubscriptionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType)get_store().find_element_user(EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteFundsFulfillmentSubscriptionResponse" element
     */
    public void setExecuteFundsFulfillmentSubscriptionResponse(com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType executeFundsFulfillmentSubscriptionResponse)
    {
        generatedSetterHelperImpl(executeFundsFulfillmentSubscriptionResponse, EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteFundsFulfillmentSubscriptionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType addNewExecuteFundsFulfillmentSubscriptionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderResponseType)get_store().add_element_user(EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONRESPONSE$0);
            return target;
        }
    }
}
