/*
 * An XML document type.
 * Localname: ExecuteRemittanceTransactionRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction
 * Java type: com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.ExecuteRemittanceTransactionRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.impl;
/**
 * A document containing one ExecuteRemittanceTransactionRequest(@http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction) element.
 *
 * This is a complex type.
 */
public class ExecuteRemittanceTransactionRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.ExecuteRemittanceTransactionRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ExecuteRemittanceTransactionRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName EXECUTEREMITTANCETRANSACTIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction", "ExecuteRemittanceTransactionRequest");
    
    
    /**
     * Gets the "ExecuteRemittanceTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType getExecuteRemittanceTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType)get_store().find_element_user(EXECUTEREMITTANCETRANSACTIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ExecuteRemittanceTransactionRequest" element
     */
    public void setExecuteRemittanceTransactionRequest(com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType executeRemittanceTransactionRequest)
    {
        generatedSetterHelperImpl(executeRemittanceTransactionRequest, EXECUTEREMITTANCETRANSACTIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ExecuteRemittanceTransactionRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType addNewExecuteRemittanceTransactionRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceTransactionRqType)get_store().add_element_user(EXECUTEREMITTANCETRANSACTIONREQUEST$0);
            return target;
        }
    }
}
