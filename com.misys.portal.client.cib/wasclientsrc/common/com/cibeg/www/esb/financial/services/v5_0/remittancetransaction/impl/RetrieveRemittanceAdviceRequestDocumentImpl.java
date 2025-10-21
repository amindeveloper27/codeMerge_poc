/*
 * An XML document type.
 * Localname: RetrieveRemittanceAdviceRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction
 * Java type: com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.impl;
/**
 * A document containing one RetrieveRemittanceAdviceRequest(@http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction) element.
 *
 * This is a complex type.
 */
public class RetrieveRemittanceAdviceRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveRemittanceAdviceRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEREMITTANCEADVICEREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction", "RetrieveRemittanceAdviceRequest");
    
    
    /**
     * Gets the "RetrieveRemittanceAdviceRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType getRetrieveRemittanceAdviceRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType)get_store().find_element_user(RETRIEVEREMITTANCEADVICEREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveRemittanceAdviceRequest" element
     */
    public void setRetrieveRemittanceAdviceRequest(com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType retrieveRemittanceAdviceRequest)
    {
        generatedSetterHelperImpl(retrieveRemittanceAdviceRequest, RETRIEVEREMITTANCEADVICEREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveRemittanceAdviceRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType addNewRetrieveRemittanceAdviceRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRqType)get_store().add_element_user(RETRIEVEREMITTANCEADVICEREQUEST$0);
            return target;
        }
    }
}
