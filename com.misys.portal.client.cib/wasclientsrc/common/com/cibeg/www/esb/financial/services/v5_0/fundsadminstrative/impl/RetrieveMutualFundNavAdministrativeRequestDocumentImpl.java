/*
 * An XML document type.
 * Localname: RetrieveMutualFundNavAdministrativeRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.impl;
/**
 * A document containing one RetrieveMutualFundNavAdministrativeRequest(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public class RetrieveMutualFundNavAdministrativeRequestDocumentImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.RetrieveMutualFundNavAdministrativeRequestDocument
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveMutualFundNavAdministrativeRequestDocumentImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RETRIEVEMUTUALFUNDNAVADMINISTRATIVEREQUEST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative", "RetrieveMutualFundNavAdministrativeRequest");
    
    
    /**
     * Gets the "RetrieveMutualFundNavAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType getRetrieveMutualFundNavAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType)get_store().find_element_user(RETRIEVEMUTUALFUNDNAVADMINISTRATIVEREQUEST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "RetrieveMutualFundNavAdministrativeRequest" element
     */
    public void setRetrieveMutualFundNavAdministrativeRequest(com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType retrieveMutualFundNavAdministrativeRequest)
    {
        generatedSetterHelperImpl(retrieveMutualFundNavAdministrativeRequest, RETRIEVEMUTUALFUNDNAVADMINISTRATIVEREQUEST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RetrieveMutualFundNavAdministrativeRequest" element
     */
    public com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType addNewRetrieveMutualFundNavAdministrativeRequest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_0.funds.RetrieveMutualFundNavRqstType)get_store().add_element_user(RETRIEVEMUTUALFUNDNAVADMINISTRATIVEREQUEST$0);
            return target;
        }
    }
}
