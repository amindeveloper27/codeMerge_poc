/*
 * An XML document type.
 * Localname: RetrieveAccountDelegatesRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveAccountDelegatesRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * A document containing one RetrieveAccountDelegatesRequest(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrieveAccountDelegatesRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveAccountDelegatesRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveAccountDelegatesRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEACCOUNTDELEGATESREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment", "RetrieveAccountDelegatesRequest");
    
    
    /**
     * Gets the "RetrieveAccountDelegatesRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeSelKeysType getRetrieveAccountDelegatesRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeSelKeysType)get_store().find_element_user(RETRIEVEACCOUNTDELEGATESREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveAccountDelegatesRequest" element
     */
    public void setRetrieveAccountDelegatesRequest(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeSelKeysType retrieveAccountDelegatesRequest)
    {
        generatedSetterHelperImpl(retrieveAccountDelegatesRequest, RETRIEVEACCOUNTDELEGATESREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveAccountDelegatesRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeSelKeysType addNewRetrieveAccountDelegatesRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeSelKeysType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeSelKeysType)get_store().add_element_user(RETRIEVEACCOUNTDELEGATESREQUEST$0);
            return target;
        }
    }
}
