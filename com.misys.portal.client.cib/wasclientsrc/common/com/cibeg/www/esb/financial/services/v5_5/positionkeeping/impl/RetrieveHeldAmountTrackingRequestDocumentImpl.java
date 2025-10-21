/*
 * An XML document type.
 * Localname: RetrieveHeldAmountTrackingRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrieveHeldAmountTrackingRequest(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrieveHeldAmountTrackingRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveHeldAmountTrackingRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEHELDAMOUNTTRACKINGREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrieveHeldAmountTrackingRequest");
    
    
    /**
     * Gets the "RetrieveHeldAmountTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType getRetrieveHeldAmountTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType)get_store().find_element_user(RETRIEVEHELDAMOUNTTRACKINGREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveHeldAmountTrackingRequest" element
     */
    public void setRetrieveHeldAmountTrackingRequest(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType retrieveHeldAmountTrackingRequest)
    {
        generatedSetterHelperImpl(retrieveHeldAmountTrackingRequest, RETRIEVEHELDAMOUNTTRACKINGREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveHeldAmountTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType addNewRetrieveHeldAmountTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveHeldAmountTrackingRequestType)get_store().add_element_user(RETRIEVEHELDAMOUNTTRACKINGREQUEST$0);
            return target;
        }
    }
}
