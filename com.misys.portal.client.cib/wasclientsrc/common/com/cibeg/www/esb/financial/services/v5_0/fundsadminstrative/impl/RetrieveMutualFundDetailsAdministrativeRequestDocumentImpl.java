/*
 * An XML document type.
 * Localname: RetrieveMutualFundDetailsAdministrativeRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one RetrieveMutualFundDetailsAdministrativeRequest(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class RetrieveMutualFundDetailsAdministrativeRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundDetailsAdministrativeRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMutualFundDetailsAdministrativeRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVEREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "RetrieveMutualFundDetailsAdministrativeRequest");
    
    
    /**
     * Gets the "RetrieveMutualFundDetailsAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType getRetrieveMutualFundDetailsAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType)get_store().find_element_user(RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVEREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveMutualFundDetailsAdministrativeRequest" element
     */
    public void setRetrieveMutualFundDetailsAdministrativeRequest(com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType retrieveMutualFundDetailsAdministrativeRequest)
    {
        generatedSetterHelperImpl(retrieveMutualFundDetailsAdministrativeRequest, RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVEREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveMutualFundDetailsAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType addNewRetrieveMutualFundDetailsAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundAdministrativeDetailsRqstType)get_store().add_element_user(RETRIEVEMUTUALFUNDDETAILSADMINISTRATIVEREQUEST$0);
            return target;
        }
    }
}
