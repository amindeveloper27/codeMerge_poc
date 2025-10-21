/*
 * An XML document type.
 * Localname: TerminateChequeProcessingOperationResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing
 * Java type: com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.TerminateChequeProcessingOperationResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.impl;
/**
 * A document containing one TerminateChequeProcessingOperationResponse(@http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing) element.
 *
 * This is a complex type.
 */
public class TerminateChequeProcessingOperationResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.TerminateChequeProcessingOperationResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public TerminateChequeProcessingOperationResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TERMINATECHEQUEPROCESSINGOPERATIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "TerminateChequeProcessingOperationResponse");
    
    
    /**
     * Gets the "TerminateChequeProcessingOperationResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType getTerminateChequeProcessingOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType)get_store().find_element_user(TERMINATECHEQUEPROCESSINGOPERATIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TerminateChequeProcessingOperationResponse" element
     */
    public void setTerminateChequeProcessingOperationResponse(com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType terminateChequeProcessingOperationResponse)
    {
        generatedSetterHelperImpl(terminateChequeProcessingOperationResponse, TERMINATECHEQUEPROCESSINGOPERATIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TerminateChequeProcessingOperationResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType addNewTerminateChequeProcessingOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationResponseType)get_store().add_element_user(TERMINATECHEQUEPROCESSINGOPERATIONRESPONSE$0);
            return target;
        }
    }
}
