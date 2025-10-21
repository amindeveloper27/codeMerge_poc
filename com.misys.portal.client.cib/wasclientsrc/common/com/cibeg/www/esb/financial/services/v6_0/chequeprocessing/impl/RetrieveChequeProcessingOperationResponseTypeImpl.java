/*
 * XML Type:  RetrieveChequeProcessingOperationResponseType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing
 * Java type: com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.impl;
/**
 * An XML RetrieveChequeProcessingOperationResponseType(@http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing).
 *
 * This is a complex type.
 */
public class RetrieveChequeProcessingOperationResponseTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.RetrieveChequeProcessingOperationResponseType
{
    private static final long serialVersionUID = 1L;
    
    public RetrieveChequeProcessingOperationResponseTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName CHEQUESLIST$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "ChequesList");
    private static final javax.xml.namespace.QName PARTYCHEQUEINFO$2 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/services/v6.0/chequeprocessing", "PartyChequeInfo");
    
    
    /**
     * Gets the "ChequesList" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType getChequesList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType)get_store().find_element_user(CHEQUESLIST$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ChequesList" element
     */
    public boolean isSetChequesList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHEQUESLIST$0) != 0;
        }
    }
    
    /**
     * Sets the "ChequesList" element
     */
    public void setChequesList(com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType chequesList)
    {
        generatedSetterHelperImpl(chequesList, CHEQUESLIST$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ChequesList" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType addNewChequesList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.ChequesListType)get_store().add_element_user(CHEQUESLIST$0);
            return target;
        }
    }
    
    /**
     * Unsets the "ChequesList" element
     */
    public void unsetChequesList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHEQUESLIST$0, 0);
        }
    }
    
    /**
     * Gets the "PartyChequeInfo" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType getPartyChequeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType)get_store().find_element_user(PARTYCHEQUEINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyChequeInfo" element
     */
    public boolean isSetPartyChequeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYCHEQUEINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "PartyChequeInfo" element
     */
    public void setPartyChequeInfo(com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType partyChequeInfo)
    {
        generatedSetterHelperImpl(partyChequeInfo, PARTYCHEQUEINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyChequeInfo" element
     */
    public com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType addNewPartyChequeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType target = null;
            target = (com.cibeg.www.esb.financial.services.v6_0.chequeprocessing.PartyChequeInfoType)get_store().add_element_user(PARTYCHEQUEINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyChequeInfo" element
     */
    public void unsetPartyChequeInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYCHEQUEINFO$2, 0);
        }
    }
}
