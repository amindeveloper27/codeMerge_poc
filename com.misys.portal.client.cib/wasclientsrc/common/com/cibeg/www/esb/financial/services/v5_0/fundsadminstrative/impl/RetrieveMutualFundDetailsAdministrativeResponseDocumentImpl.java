/*
 * An XML document type.
 * Localname: RetrieveMutualFundDetailsAdministrativeResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one RetrieveMutualFundDetailsAdministrativeResponse(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class RetrieveMutualFundDetailsAdministrativeResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMutualFundDetailsAdministrativeResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVERESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "RetrieveMutualFundDetailsAdministrativeResponse");
    
    
    /**
     * Gets the "RetrieveMutualFundDetailsAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType getRetrieveMutualFundDetailsAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType)get_store().find_element_user(RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVERESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveMutualFundDetailsAdministrativeResponse" element
     */
    public void setRetrieveMutualFundDetailsAdministrativeResponse(com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType retrieveMutualFundDetailsAdministrativeResponse)
    {
        generatedSetterHelperImpl(retrieveMutualFundDetailsAdministrativeResponse, RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVERESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveMutualFundDetailsAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType addNewRetrieveMutualFundDetailsAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRstType)get_store().add_element_user(RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVERESPONSE$0);
            return target;
        }
    }
}
