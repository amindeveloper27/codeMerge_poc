/*
 * An XML document type.
 * Localname: RetrieveAccountStatementTrackingResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping.impl;
/**
 * A document containing one RetrieveAccountStatementTrackingResponse(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping) element.
 *
 * This is a complex type.
 */
public class RetrieveAccountStatementTrackingResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveAccountStatementTrackingResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEACCOUNTSTATEMENTTRACKINGRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping", "RetrieveAccountStatementTrackingResponse");
    
    
    /**
     * Gets the "RetrieveAccountStatementTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType getRetrieveAccountStatementTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType)get_store().find_element_user(RETRIEVEACCOUNTSTATEMENTTRACKINGRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveAccountStatementTrackingResponse" element
     */
    public void setRetrieveAccountStatementTrackingResponse(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType retrieveAccountStatementTrackingResponse)
    {
        generatedSetterHelperImpl(retrieveAccountStatementTrackingResponse, RETRIEVEACCOUNTSTATEMENTTRACKINGRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveAccountStatementTrackingResponse" element
     */
    public com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType addNewRetrieveAccountStatementTrackingResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingResponseType)get_store().add_element_user(RETRIEVEACCOUNTSTATEMENTTRACKINGRESPONSE$0);
            return target;
        }
    }
}
