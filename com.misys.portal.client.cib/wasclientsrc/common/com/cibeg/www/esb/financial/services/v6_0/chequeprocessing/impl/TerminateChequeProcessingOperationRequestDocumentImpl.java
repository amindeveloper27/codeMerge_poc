/*
 * An XML document type.
 * Localname: TerminateChequeProcessingOperationRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing
 * Java type: com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.TerminateChequeProcessingOperationRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.impl;
/**
 * A document containing one TerminateChequeProcessingOperationRequest(@http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing) element.
 *
 * This is a complex type.
 */
public class TerminateChequeProcessingOperationRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.TerminateChequeProcessingOperationRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public TerminateChequeProcessingOperationRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName TERMINATECHEQUEPROCESSINGOPERATIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "TerminateChequeProcessingOperationRequest");
    
    
    /**
     * Gets the "TerminateChequeProcessingOperationRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType getTerminateChequeProcessingOperationRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType)get_store().find_element_user(TERMINATECHEQUEPROCESSINGOPERATIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "TerminateChequeProcessingOperationRequest" element
     */
    public void setTerminateChequeProcessingOperationRequest(com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType terminateChequeProcessingOperationRequest)
    {
        generatedSetterHelperImpl(terminateChequeProcessingOperationRequest, TERMINATECHEQUEPROCESSINGOPERATIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "TerminateChequeProcessingOperationRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType addNewTerminateChequeProcessingOperationRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType)get_store().add_element_user(TERMINATECHEQUEPROCESSINGOPERATIONREQUEST$0);
            return target;
        }
    }
}
