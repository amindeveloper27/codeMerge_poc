/*
 * XML Type:  RetrieveEnterpriseCommunicationRepresentativeRsType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveEnterpriseCommunicationRepresentativeRsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.impl;
/**
 * An XML RetrieveEnterpriseCommunicationRepresentativeRsType(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment).
 *
 * This is a complex type.
 */
public class RetrieveEnterpriseCommunicationRepresentativeRsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveEnterpriseCommunicationRepresentativeRsType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveEnterpriseCommunicationRepresentativeRsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName LEGALREPRESENTATIVESLIST$0 = 
        new javax.xml.namespace.QName("", "LegalRepresentativesList");
    
    
    /**
     * Gets the "LegalRepresentativesList" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType getLegalRepresentativesList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType)get_store().find_element_user(LEGALREPRESENTATIVESLIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "LegalRepresentativesList" element
     */
    public void setLegalRepresentativesList(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType legalRepresentativesList)
    {
        generatedSetterHelperImpl(legalRepresentativesList, LEGALREPRESENTATIVESLIST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalRepresentativesList" element
     */
    public com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType addNewLegalRepresentativesList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType target = null;
            target = (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeListType)get_store().add_element_user(LEGALREPRESENTATIVESLIST$0);
            return target;
        }
    }
}
