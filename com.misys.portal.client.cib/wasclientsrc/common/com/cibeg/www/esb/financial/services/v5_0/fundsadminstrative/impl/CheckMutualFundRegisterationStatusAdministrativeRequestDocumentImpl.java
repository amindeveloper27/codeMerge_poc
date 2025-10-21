/*
 * An XML document type.
 * Localname: CheckMutualFundRegisterationStatusAdministrativeRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one CheckMutualFundRegisterationStatusAdministrativeRequest(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class CheckMutualFundRegisterationStatusAdministrativeRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.CheckMutualFundRegisterationStatusAdministrativeRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public CheckMutualFundRegisterationStatusAdministrativeRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVEREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "CheckMutualFundRegisterationStatusAdministrativeRequest");
    
    
    /**
     * Gets the "CheckMutualFundRegisterationStatusAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType getCheckMutualFundRegisterationStatusAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType)get_store().find_element_user(CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVEREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CheckMutualFundRegisterationStatusAdministrativeRequest" element
     */
    public void setCheckMutualFundRegisterationStatusAdministrativeRequest(com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType checkMutualFundRegisterationStatusAdministrativeRequest)
    {
        generatedSetterHelperImpl(checkMutualFundRegisterationStatusAdministrativeRequest, CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVEREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CheckMutualFundRegisterationStatusAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType addNewCheckMutualFundRegisterationStatusAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.CheckFundRegStatusRqType)get_store().add_element_user(CHECKMUTUALFUNDREGISTERATIONSTATUSADMINISTRATIVEREQUEST$0);
            return target;
        }
    }
}
