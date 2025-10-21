/*
 * An XML document type.
 * Localname: RetrieveFinancialPositionTrackingRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrieveFinancialPositionTrackingRequest(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrieveFinancialPositionTrackingRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveFinancialPositionTrackingRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEFINANCIALPOSITIONTRACKINGREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrieveFinancialPositionTrackingRequest");
    
    
    /**
     * Gets the "RetrieveFinancialPositionTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType getRetrieveFinancialPositionTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType)get_store().find_element_user(RETRIEVEFINANCIALPOSITIONTRACKINGREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveFinancialPositionTrackingRequest" element
     */
    public void setRetrieveFinancialPositionTrackingRequest(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType retrieveFinancialPositionTrackingRequest)
    {
        generatedSetterHelperImpl(retrieveFinancialPositionTrackingRequest, RETRIEVEFINANCIALPOSITIONTRACKINGREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveFinancialPositionTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType addNewRetrieveFinancialPositionTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingRequestType)get_store().add_element_user(RETRIEVEFINANCIALPOSITIONTRACKINGREQUEST$0);
            return target;
        }
    }
}
