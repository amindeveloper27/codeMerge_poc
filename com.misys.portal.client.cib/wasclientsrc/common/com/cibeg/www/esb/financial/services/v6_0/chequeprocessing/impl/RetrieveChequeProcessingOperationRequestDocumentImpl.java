/*
 * An XML document type.
 * Localname: RetrieveChequeProcessingOperationRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing
 * Java type: com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.impl;
/**
 * A document containing one RetrieveChequeProcessingOperationRequest(@http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing) element.
 *
 * This is a complex type.
 */
public class RetrieveChequeProcessingOperationRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveChequeProcessingOperationRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECHEQUEPROCESSINGOPERATIONREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "RetrieveChequeProcessingOperationRequest");
    
    
    /**
     * Gets the "RetrieveChequeProcessingOperationRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType getRetrieveChequeProcessingOperationRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType)get_store().find_element_user(RETRIEVECHEQUEPROCESSINGOPERATIONREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveChequeProcessingOperationRequest" element
     */
    public void setRetrieveChequeProcessingOperationRequest(com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType retrieveChequeProcessingOperationRequest)
    {
        generatedSetterHelperImpl(retrieveChequeProcessingOperationRequest, RETRIEVECHEQUEPROCESSINGOPERATIONREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveChequeProcessingOperationRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType addNewRetrieveChequeProcessingOperationRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType)get_store().add_element_user(RETRIEVECHEQUEPROCESSINGOPERATIONREQUEST$0);
            return target;
        }
    }
}
