/*
 * An XML document type.
 * Localname: ValidateMutualFundWorkingDayAdministrativeRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one ValidateMutualFundWorkingDayAdministrativeRequest(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class ValidateMutualFundWorkingDayAdministrativeRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public ValidateMutualFundWorkingDayAdministrativeRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVEREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "ValidateMutualFundWorkingDayAdministrativeRequest");
    
    
    /**
     * Gets the "ValidateMutualFundWorkingDayAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes getValidateMutualFundWorkingDayAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes)get_store().find_element_user(VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVEREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "ValidateMutualFundWorkingDayAdministrativeRequest" element
     */
    public void setValidateMutualFundWorkingDayAdministrativeRequest(com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes validateMutualFundWorkingDayAdministrativeRequest)
    {
        generatedSetterHelperImpl(validateMutualFundWorkingDayAdministrativeRequest, VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVEREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ValidateMutualFundWorkingDayAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes addNewValidateMutualFundWorkingDayAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayReqTypes)get_store().add_element_user(VALIDATEMUTUALFUNDWORKINGDAYADMINISTRATIVEREQUEST$0);
            return target;
        }
    }
}
