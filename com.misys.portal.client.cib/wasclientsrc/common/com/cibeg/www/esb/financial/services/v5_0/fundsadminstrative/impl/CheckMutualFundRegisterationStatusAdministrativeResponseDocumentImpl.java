/*
 * An XML document type.
 * Localname: CheckMutualFundRegisterationStatusAdministrativeResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one CheckMutualFundRegisterationStatusAdministrativeResponse(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class CheckMutualFundRegisterationStatusAdministrativeResponseDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeResponseDocument
{
    private static final long serialVersionUID = 1L;
    
    public CheckMutualFundRegisterationStatusAdministrativeResponseDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVERESPONSE$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "CheckMutualFundRegisterationStatusAdministrativeResponse");
    
    
    /**
     * Gets the "CheckMutualFundRegisterationStatusAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType getCheckMutualFundRegisterationStatusAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType)get_store().find_element_user(CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVERESPONSE$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CheckMutualFundRegisterationStatusAdministrativeResponse" element
     */
    public void setCheckMutualFundRegisterationStatusAdministrativeResponse(com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType checkMutualFundRegisterationStatusAdministrativeResponse)
    {
        generatedSetterHelperImpl(checkMutualFundRegisterationStatusAdministrativeResponse, CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVERESPONSE$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CheckMutualFundRegisterationStatusAdministrativeResponse" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType addNewCheckMutualFundRegisterationStatusAdministrativeResponse()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusResType)get_store().add_element_user(CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVERESPONSE$0);
            return target;
        }
    }
}
