/*
 * An XML document type.
 * Localname: RetrieveFinancialPositionTrackingResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrieveFinancialPositionTrackingResponse(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrieveFinancialPositionTrackingResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveFinancialPositionTrackingResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEFINANCIALPOSITIONTRACKINGRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrieveFinancialPositionTrackingResponse");
    
    
    /**
     * Gets the "RetrieveFinancialPositionTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType getRetrieveFinancialPositionTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType)get_store().find_element_user(RETRIEVEFINANCIALPOSITIONTRACKINGRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveFinancialPositionTrackingResponse" element
     */
    public void setRetrieveFinancialPositionTrackingResponse(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType retrieveFinancialPositionTrackingResponse)
    {
        generatedSetterHelperImpl(retrieveFinancialPositionTrackingResponse, RETRIEVEFINANCIALPOSITIONTRACKINGRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveFinancialPositionTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType addNewRetrieveFinancialPositionTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveFinancialPositionTrackingResponseType)get_store().add_element_user(RETRIEVEFINANCIALPOSITIONTRACKINGRESPONSE$0);
            return target;
        }
    }
}
