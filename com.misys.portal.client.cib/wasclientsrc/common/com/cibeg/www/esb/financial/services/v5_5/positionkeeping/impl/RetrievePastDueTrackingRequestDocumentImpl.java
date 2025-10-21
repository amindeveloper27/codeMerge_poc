/*
 * An XML document type.
 * Localname: RetrievePastDueTrackingRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrievePastDueTrackingRequest(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrievePastDueTrackingRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePastDueTrackingRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEPASTDUETRACKINGREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrievePastDueTrackingRequest");
    
    
    /**
     * Gets the "RetrievePastDueTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType getRetrievePastDueTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType)get_store().find_element_user(RETRIEVEPASTDUETRACKINGREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrievePastDueTrackingRequest" element
     */
    public void setRetrievePastDueTrackingRequest(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType retrievePastDueTrackingRequest)
    {
        generatedSetterHelperImpl(retrievePastDueTrackingRequest, RETRIEVEPASTDUETRACKINGREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrievePastDueTrackingRequest" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType addNewRetrievePastDueTrackingRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrievePastDueTrackingRequestType)get_store().add_element_user(RETRIEVEPASTDUETRACKINGREQUEST$0);
            return target;
        }
    }
}
