/*
 * An XML document type.
 * Localname: ExecuteCardBillingTransactionRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/cardpayment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.cardpayment.impl;
/**
 * A document containing one ExecuteCardBillingTransactionRequest(@http://www.cibeg.com/esb/financial/services/v5.0/cardpayment) element.
 *
 * This is a complex type.
 */
public class ExecuteCardBillingTransactionRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCardBillingTransactionRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECARDBILLINGTRANSACTIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/cardpayment", "ExecuteCardBillingTransactionRequest");
    
    
    /**
     * Gets the "ExecuteCardBillingTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq getExecuteCardBillingTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq)get_store().find_element_user(EXECUTECARDBILLINGTRANSACTIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteCardBillingTransactionRequest" element
     */
    public void setExecuteCardBillingTransactionRequest(com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq executeCardBillingTransactionRequest)
    {
        generatedSetterHelperImpl(executeCardBillingTransactionRequest, EXECUTECARDBILLINGTRANSACTIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteCardBillingTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq addNewExecuteCardBillingTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRq)get_store().add_element_user(EXECUTECARDBILLINGTRANSACTIONREQUEST$0);
            return target;
        }
    }
}
