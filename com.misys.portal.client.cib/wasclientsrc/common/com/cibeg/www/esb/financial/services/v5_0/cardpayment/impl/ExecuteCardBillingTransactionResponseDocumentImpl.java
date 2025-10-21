/*
 * An XML document type.
 * Localname: ExecuteCardBillingTransactionResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/cardpayment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.cardpayment.impl;
/**
 * A document containing one ExecuteCardBillingTransactionResponse(@http://www.cibeg.com/esb/financial/services/v5.0/cardpayment) element.
 *
 * This is a complex type.
 */
public class ExecuteCardBillingTransactionResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.cardpayment.ExecuteCardBillingTransactionResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteCardBillingTransactionResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTECARDBILLINGTRANSACTIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/cardpayment", "ExecuteCardBillingTransactionResponse");
    
    
    /**
     * Gets the "ExecuteCardBillingTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs getExecuteCardBillingTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs)get_store().find_element_user(EXECUTECARDBILLINGTRANSACTIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteCardBillingTransactionResponse" element
     */
    public void setExecuteCardBillingTransactionResponse(com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs executeCardBillingTransactionResponse)
    {
        generatedSetterHelperImpl(executeCardBillingTransactionResponse, EXECUTECARDBILLINGTRANSACTIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteCardBillingTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs addNewExecuteCardBillingTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.cards.CardSettlementRs)get_store().add_element_user(EXECUTECARDBILLINGTRANSACTIONRESPONSE$0);
            return target;
        }
    }
}
