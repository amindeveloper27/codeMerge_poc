/*
 * An XML document type.
 * Localname: RetrieveRemittanceAdviceResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction
 * Java type: com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.impl;
/**
 * A document containing one RetrieveRemittanceAdviceResponse(@http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction) element.
 *
 * This is a complex type.
 */
public class RetrieveRemittanceAdviceResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.remittancetransaction.RetrieveRemittanceAdviceResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveRemittanceAdviceResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEREMITTANCEADVICERESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/remittancetransaction", "RetrieveRemittanceAdviceResponse");
    
    
    /**
     * Gets the "RetrieveRemittanceAdviceResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType getRetrieveRemittanceAdviceResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType)get_store().find_element_user(RETRIEVEREMITTANCEADVICERESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveRemittanceAdviceResponse" element
     */
    public void setRetrieveRemittanceAdviceResponse(com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType retrieveRemittanceAdviceResponse)
    {
        generatedSetterHelperImpl(retrieveRemittanceAdviceResponse, RETRIEVEREMITTANCEADVICERESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveRemittanceAdviceResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType addNewRetrieveRemittanceAdviceResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.remittances.RemittanceAdviceRsType)get_store().add_element_user(RETRIEVEREMITTANCEADVICERESPONSE$0);
            return target;
        }
    }
}
