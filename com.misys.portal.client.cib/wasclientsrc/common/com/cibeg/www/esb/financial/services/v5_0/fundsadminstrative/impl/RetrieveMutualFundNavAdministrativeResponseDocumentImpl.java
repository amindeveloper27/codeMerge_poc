/*
 * An XML document type.
 * Localname: RetrieveMutualFundNavAdministrativeResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one RetrieveMutualFundNavAdministrativeResponse(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class RetrieveMutualFundNavAdministrativeResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMutualFundNavAdministrativeResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEMUTUALFUNDNAVADMINISTRATIVERESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "RetrieveMutualFundNavAdministrativeResponse");
    
    
    /**
     * Gets the "RetrieveMutualFundNavAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType getRetrieveMutualFundNavAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType)get_store().find_element_user(RETRIEVEMUTUALFUNDNAVADMINISTRATIVERESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveMutualFundNavAdministrativeResponse" element
     */
    public void setRetrieveMutualFundNavAdministrativeResponse(com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType retrieveMutualFundNavAdministrativeResponse)
    {
        generatedSetterHelperImpl(retrieveMutualFundNavAdministrativeResponse, RETRIEVEMUTUALFUNDNAVADMINISTRATIVERESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveMutualFundNavAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType addNewRetrieveMutualFundNavAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRespType)get_store().add_element_user(RETRIEVEMUTUALFUNDNAVADMINISTRATIVERESPONSE$0);
            return target;
        }
    }
}
