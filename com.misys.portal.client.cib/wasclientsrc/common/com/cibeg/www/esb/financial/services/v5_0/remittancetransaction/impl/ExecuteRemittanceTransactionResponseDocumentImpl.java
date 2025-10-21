/*
 * An XML document type.
 * Localname: ExecuteRemittanceTransactionResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction
 * Java type: com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.ExecuteRemittanceTransactionResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.impl;
/**
 * A document containing one ExecuteRemittanceTransactionResponse(@http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction) element.
 *
 * This is a complex type.
 */
public class ExecuteRemittanceTransactionResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.ExecuteRemittanceTransactionResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteRemittanceTransactionResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTEREMITTANCETRANSACTIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction", "ExecuteRemittanceTransactionResponse");
    
    
    /**
     * Gets the "ExecuteRemittanceTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRsType getExecuteRemittanceTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRsType)get_store().find_element_user(EXECUTEREMITTANCETRANSACTIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteRemittanceTransactionResponse" element
     */
    public void setExecuteRemittanceTransactionResponse(com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRsType executeRemittanceTransactionResponse)
    {
        generatedSetterHelperImpl(executeRemittanceTransactionResponse, EXECUTEREMITTANCETRANSACTIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteRemittanceTransactionResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRsType addNewExecuteRemittanceTransactionResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRsType)get_store().add_element_user(EXECUTEREMITTANCETRANSACTIONRESPONSE$0);
            return target;
        }
    }
}
