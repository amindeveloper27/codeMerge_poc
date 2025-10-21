/*
 * An XML document type.
 * Localname: ValidateMutualFundWorkingDayAdministrativeResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one ValidateMutualFundWorkingDayAdministrativeResponse(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class ValidateMutualFundWorkingDayAdministrativeResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public ValidateMutualFundWorkingDayAdministrativeResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVERESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "ValidateMutualFundWorkingDayAdministrativeResponse");
    
    
    /**
     * Gets the "ValidateMutualFundWorkingDayAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes getValidateMutualFundWorkingDayAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes)get_store().find_element_user(VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVERESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ValidateMutualFundWorkingDayAdministrativeResponse" element
     */
    public void setValidateMutualFundWorkingDayAdministrativeResponse(com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes validateMutualFundWorkingDayAdministrativeResponse)
    {
        generatedSetterHelperImpl(validateMutualFundWorkingDayAdministrativeResponse, VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVERESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ValidateMutualFundWorkingDayAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes addNewValidateMutualFundWorkingDayAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes)get_store().add_element_user(VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVERESPONSE$0);
            return target;
        }
    }
}
