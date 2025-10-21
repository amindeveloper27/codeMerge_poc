/*
 * An XML document type.
 * Localname: RetrieveAccountStatementTrackingRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrieveAccountStatementTrackingRequest(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrieveAccountStatementTrackingRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveAccountStatementTrackingRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEACCOUNTSTATEMENTTRACKINGREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrieveAccountStatementTrackingRequest");
    
    
    /**
     * Gets the "RetrieveAccountStatementTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType getRetrieveAccountStatementTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType)get_store().find_element_user(RETRIEVEACCOUNTSTATEMENTTRACKINGREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveAccountStatementTrackingRequest" element
     */
    public void setRetrieveAccountStatementTrackingRequest(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType retrieveAccountStatementTrackingRequest)
    {
        generatedSetterHelperImpl(retrieveAccountStatementTrackingRequest, RETRIEVEACCOUNTSTATEMENTTRACKINGREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveAccountStatementTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType addNewRetrieveAccountStatementTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType)get_store().add_element_user(RETRIEVEACCOUNTSTATEMENTTRACKINGREQUEST$0);
            return target;
        }
    }
}
