/*
 * XML Type:  CorporateDetailsInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML CorporateDetailsInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class CorporateDetailsInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType
{
    private static final long serialVersionUID = 1L;
    
    public CorporateDetailsInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName LEGALSELKEYS$2 = 
        new javax.xml.namespace.QName("", "LegalSelKeys");
    private static final javax.xml.namespace.QName CORPORATEDETAILS$4 = 
        new javax.xml.namespace.QName("", "CorporateDetails");
    private static final javax.xml.namespace.QName CONTROLS$6 = 
        new javax.xml.namespace.QName("", "Controls");
    
    
    /**
     * Gets the "PartyIdent" element
     */
    public java.lang.String getPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    public com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyIdent" element
     */
    public boolean isSetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "PartyIdent" element
     */
    public void setPartyIdent(java.lang.String partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYIDENT$0);
            }
            target.setStringValue(partyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    public void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Unsets the "PartyIdent" element
     */
    public void unsetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "LegalSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes getLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().find_element_user(LEGALSELKEYS$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalSelKeys" element
     */
    public boolean isSetLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALSELKEYS$2) != 0;
        }
    }
    
    /**
     * Sets the "LegalSelKeys" element
     */
    public void setLegalSelKeys(com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes legalSelKeys)
    {
        generatedSetterHelperImpl(legalSelKeys, LEGALSELKEYS$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalSelKeys" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes addNewLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes)get_store().add_element_user(LEGALSELKEYS$2);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalSelKeys" element
     */
    public void unsetLegalSelKeys()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALSELKEYS$2, 0);
        }
    }
    
    /**
     * Gets the "CorporateDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType getCorporateDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType)get_store().find_element_user(CORPORATEDETAILS$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * Sets the "CorporateDetails" element
     */
    public void setCorporateDetails(com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType corporateDetails)
    {
        generatedSetterHelperImpl(corporateDetails, CORPORATEDETAILS$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorporateDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType addNewCorporateDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsType)get_store().add_element_user(CORPORATEDETAILS$4);
            return target;
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().find_element_user(CONTROLS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "Controls" element
     */
    public boolean isSetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONTROLS$6) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType)get_store().add_element_user(CONTROLS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "Controls" element
     */
    public void unsetControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONTROLS$6, 0);
        }
    }
}
