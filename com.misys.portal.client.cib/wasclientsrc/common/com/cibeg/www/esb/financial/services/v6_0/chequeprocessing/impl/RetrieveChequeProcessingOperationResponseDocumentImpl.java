/*
 * An XML document type.
 * Localname: RetrieveChequeProcessingOperationResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing
 * Java type: com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.impl;
/**
 * A document containing one RetrieveChequeProcessingOperationResponse(@http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing) element.
 *
 * This is a complex type.
 */
public class RetrieveChequeProcessingOperationResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveChequeProcessingOperationResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVECHEQUEPROCESSINGOPERATIONRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "RetrieveChequeProcessingOperationResponse");
    
    
    /**
     * Gets the "RetrieveChequeProcessingOperationResponse" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType getRetrieveChequeProcessingOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType)get_store().find_element_user(RETRIEVECHEQUEPROCESSINGOPERATIONRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveChequeProcessingOperationResponse" element
     */
    public void setRetrieveChequeProcessingOperationResponse(com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType retrieveChequeProcessingOperationResponse)
    {
        generatedSetterHelperImpl(retrieveChequeProcessingOperationResponse, RETRIEVECHEQUEPROCESSINGOPERATIONRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveChequeProcessingOperationResponse" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType addNewRetrieveChequeProcessingOperationResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType)get_store().add_element_user(RETRIEVECHEQUEPROCESSINGOPERATIONRESPONSE$0);
            return target;
        }
    }
}
