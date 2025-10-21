/*
 * An XML document type.
 * Localname: RetrievePastDueTrackingResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrievePastDueTrackingResponse(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrievePastDueTrackingResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePastDueTrackingResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEPASTDUETRACKINGRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrievePastDueTrackingResponse");
    
    
    /**
     * Gets the "RetrievePastDueTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType getRetrievePastDueTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType)get_store().find_element_user(RETRIEVEPASTDUETRACKINGRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrievePastDueTrackingResponse" element
     */
    public void setRetrievePastDueTrackingResponse(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType retrievePastDueTrackingResponse)
    {
        generatedSetterHelperImpl(retrievePastDueTrackingResponse, RETRIEVEPASTDUETRACKINGRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrievePastDueTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType addNewRetrievePastDueTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingResponseType)get_store().add_element_user(RETRIEVEPASTDUETRACKINGRESPONSE$0);
            return target;
        }
    }
}
