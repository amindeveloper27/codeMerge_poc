/*
 * An XML document type.
 * Localname: RetrieveAccountDelegatesResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveAccountDelegatesResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RetrieveAccountDelegatesResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveAccountDelegatesResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveAccountDelegatesResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveAccountDelegatesResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEACCOUNTDELEGATESRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RetrieveAccountDelegatesResponse");
    
    
    /**
     * Gets the "RetrieveAccountDelegatesResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType getRetrieveAccountDelegatesResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType)get_store().find_element_user(RETRIEVEACCOUNTDELEGATESRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveAccountDelegatesResponse" element
     */
    public void setRetrieveAccountDelegatesResponse(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType retrieveAccountDelegatesResponse)
    {
        generatedSetterHelperImpl(retrieveAccountDelegatesResponse, RETRIEVEACCOUNTDELEGATESRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveAccountDelegatesResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType addNewRetrieveAccountDelegatesResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType)get_store().add_element_user(RETRIEVEACCOUNTDELEGATESRESPONSE$0);
            return target;
        }
    }
}
