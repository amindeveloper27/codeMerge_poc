/*
 * An XML document type.
 * Localname: RetrievePartyFundsFulfilmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.impl;
/**
 * A document containing one RetrievePartyFundsFulfilmentResponse(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public class RetrievePartyFundsFulfilmentResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.RetrievePartyFundsFulfilmentResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrievePartyFundsFulfilmentResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEPARTYFUNDSFULFILMENTRESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment", "RetrievePartyFundsFulfilmentResponse");
    
    
    /**
     * Gets the "RetrievePartyFundsFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType getRetrievePartyFundsFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType)get_store().find_element_user(RETRIEVEPARTYFUNDSFULFILMENTRESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrievePartyFundsFulfilmentResponse" element
     */
    public void setRetrievePartyFundsFulfilmentResponse(com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType retrievePartyFundsFulfilmentResponse)
    {
        generatedSetterHelperImpl(retrievePartyFundsFulfilmentResponse, RETRIEVEPARTYFUNDSFULFILMENTRESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrievePartyFundsFulfilmentResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType addNewRetrievePartyFundsFulfilmentResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType)get_store().add_element_user(RETRIEVEPARTYFUNDSFULFILMENTRESPONSE$0);
            return target;
        }
    }
}
