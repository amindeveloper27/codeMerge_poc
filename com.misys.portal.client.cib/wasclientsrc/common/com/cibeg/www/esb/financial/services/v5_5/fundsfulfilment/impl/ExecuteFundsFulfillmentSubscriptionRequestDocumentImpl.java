/*
 * An XML document type.
 * Localname: ExecuteFundsFulfillmentSubscriptionRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one ExecuteFundsFulfillmentSubscriptionRequest(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteFundsFulfillmentSubscriptionRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteFundsFulfillmentSubscriptionRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "ExecuteFundsFulfillmentSubscriptionRequest");
    
    
    /**
     * Gets the "ExecuteFundsFulfillmentSubscriptionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType getExecuteFundsFulfillmentSubscriptionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType)get_store().find_element_user(EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteFundsFulfillmentSubscriptionRequest" element
     */
    public void setExecuteFundsFulfillmentSubscriptionRequest(com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType executeFundsFulfillmentSubscriptionRequest)
    {
        generatedSetterHelperImpl(executeFundsFulfillmentSubscriptionRequest, EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteFundsFulfillmentSubscriptionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType addNewExecuteFundsFulfillmentSubscriptionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType)get_store().add_element_user(EXECUTEFUNDSFULFILLMENTSUBSCRIPTIONREQUEST$0);
            return target;
        }
    }
}
