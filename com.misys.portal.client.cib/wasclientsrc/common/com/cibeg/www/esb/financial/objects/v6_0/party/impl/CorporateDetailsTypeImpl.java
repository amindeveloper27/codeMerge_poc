/*
 * XML Type:  CorporateDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML CorporateDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class CorporateDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public CorporateDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYINFO$0 = 
        new javax.xml.namespace.QName("", "PartyInfo");
    private static final javax.xml.namespace.QName CORPORATEINFO$2 = 
        new javax.xml.namespace.QName("", "CorporateInfo");
    private static final javax.xml.namespace.QName FINANCIALSINFO$4 = 
        new javax.xml.namespace.QName("", "FinancialsInfo");
    
    
    /**
     * Gets the "PartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType getPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType)get_store().find_element_user(PARTYINFO$0, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyInfo" element
     */
    public boolean isSetPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYINFO$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyInfo" element
     */
    public void setPartyInfo(com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType partyInfo)
    {
        generatedSetterHelperImpl(partyInfo, PARTYINFO$0, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType addNewPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType)get_store().add_element_user(PARTYINFO$0);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyInfo" element
     */
    public void unsetPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYINFO$0, 0);
        }
    }
    
    /**
     * Gets the "CorporateInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateInfoType getCorporateInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateInfoType)get_store().find_element_user(CORPORATEINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CorporateInfo" element
     */
    public boolean isSetCorporateInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPORATEINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "CorporateInfo" element
     */
    public void setCorporateInfo(com.cibeg.www.esb.financial.objects.v6_0.party.CorporateInfoType corporateInfo)
    {
        generatedSetterHelperImpl(corporateInfo, CORPORATEINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorporateInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateInfoType addNewCorporateInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateInfoType)get_store().add_element_user(CORPORATEINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "CorporateInfo" element
     */
    public void unsetCorporateInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPORATEINFO$2, 0);
        }
    }
    
    /**
     * Gets the "FinancialsInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType getFinancialsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType)get_store().find_element_user(FINANCIALSINFO$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FinancialsInfo" element
     */
    public boolean isSetFinancialsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINANCIALSINFO$4) != 0;
        }
    }
    
    /**
     * Sets the "FinancialsInfo" element
     */
    public void setFinancialsInfo(com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType financialsInfo)
    {
        generatedSetterHelperImpl(financialsInfo, FINANCIALSINFO$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FinancialsInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType addNewFinancialsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateFinancialsInfoType)get_store().add_element_user(FINANCIALSINFO$4);
            return target;
        }
    }
    
    /**
     * Unsets the "FinancialsInfo" element
     */
    public void unsetFinancialsInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINANCIALSINFO$4, 0);
        }
    }
}
