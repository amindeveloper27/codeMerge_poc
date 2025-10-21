/*
 * An XML document type.
 * Localname: ExecuteFundsFulfillmentRedemptionRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentRedemptionRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one ExecuteFundsFulfillmentRedemptionRequest(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class ExecuteFundsFulfillmentRedemptionRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentRedemptionRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteFundsFulfillmentRedemptionRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTEFUNDSFULFILLMENTREDEMPTIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "ExecuteFundsFulfillmentRedemptionRequest");
    
    
    /**
     * Gets the "ExecuteFundsFulfillmentRedemptionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType getExecuteFundsFulfillmentRedemptionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType)get_store().find_element_user(EXECUTEFUNDSFULFILLMENTREDEMPTIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteFundsFulfillmentRedemptionRequest" element
     */
    public void setExecuteFundsFulfillmentRedemptionRequest(com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType executeFundsFulfillmentRedemptionRequest)
    {
        generatedSetterHelperImpl(executeFundsFulfillmentRedemptionRequest, EXECUTEFUNDSFULFILLMENTREDEMPTIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteFundsFulfillmentRedemptionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType addNewExecuteFundsFulfillmentRedemptionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType)get_store().add_element_user(EXECUTEFUNDSFULFILLMENTREDEMPTIONREQUEST$0);
            return target;
        }
    }
}
