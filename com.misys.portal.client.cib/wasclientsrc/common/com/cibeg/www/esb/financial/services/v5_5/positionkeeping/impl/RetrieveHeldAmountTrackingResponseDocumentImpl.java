/*
 * An XML document type.
 * Localname: RetrieveHeldAmountTrackingResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrieveHeldAmountTrackingResponse(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrieveHeldAmountTrackingResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveHeldAmountTrackingResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEHELDAMOUNTTRACKINGRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrieveHeldAmountTrackingResponse");
    
    
    /**
     * Gets the "RetrieveHeldAmountTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType getRetrieveHeldAmountTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType)get_store().find_element_user(RETRIEVEHELDAMOUNTTRACKINGRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveHeldAmountTrackingResponse" element
     */
    public void setRetrieveHeldAmountTrackingResponse(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType retrieveHeldAmountTrackingResponse)
    {
        generatedSetterHelperImpl(retrieveHeldAmountTrackingResponse, RETRIEVEHELDAMOUNTTRACKINGRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveHeldAmountTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType addNewRetrieveHeldAmountTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingResponseType)get_store().add_element_user(RETRIEVEHELDAMOUNTTRACKINGRESPONSE$0);
            return target;
        }
    }
}
