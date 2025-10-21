/*
 * XML Type:  PartyPOAFatcaInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.PartyPOAFatcaInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party.impl;
/**
 * An XML PartyPOAFatcaInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public class PartyPOAFatcaInfoTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v5_5.party.PartyPOAFatcaInfoType
{
    private static final long serialVersionUID = 1L;
    
    public PartyPOAFatcaInfoTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName POAPARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "POAPartyIdent");
    private static final javax.xml.namespace.QName FATCAPRIMINFO$2 = 
        new javax.xml.namespace.QName("", "FatcaPrimInfo");
    private static final javax.xml.namespace.QName USAIDENT$4 = 
        new javax.xml.namespace.QName("", "USAIdent");
    private static final javax.xml.namespace.QName PERSONDATA$6 = 
        new javax.xml.namespace.QName("", "PersonData");
    
    
    /**
     * Gets the "POAPartyIdent" element
     */
    public java.lang.String getPOAPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POAPARTYIDENT$0, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "POAPartyIdent" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType xgetPOAPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType)get_store().find_element_user(POAPARTYIDENT$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "POAPartyIdent" element
     */
    public boolean isSetPOAPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POAPARTYIDENT$0) != 0;
        }
    }
    
    /**
     * Sets the "POAPartyIdent" element
     */
    public void setPOAPartyIdent(java.lang.String poaPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POAPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POAPARTYIDENT$0);
            }
            target.setStringValue(poaPartyIdent);
        }
    }
    
    /**
     * Sets (as xml) the "POAPartyIdent" element
     */
    public void xsetPOAPartyIdent(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType poaPartyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType)get_store().find_element_user(POAPARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PartyIdentType)get_store().add_element_user(POAPARTYIDENT$0);
            }
            target.set(poaPartyIdent);
        }
    }
    
    /**
     * Unsets the "POAPartyIdent" element
     */
    public void unsetPOAPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POAPARTYIDENT$0, 0);
        }
    }
    
    /**
     * Gets the "FatcaPrimInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType getFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType)get_store().find_element_user(FATCAPRIMINFO$2, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FatcaPrimInfo" element
     */
    public boolean isSetFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FATCAPRIMINFO$2) != 0;
        }
    }
    
    /**
     * Sets the "FatcaPrimInfo" element
     */
    public void setFatcaPrimInfo(com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType fatcaPrimInfo)
    {
        generatedSetterHelperImpl(fatcaPrimInfo, FATCAPRIMINFO$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FatcaPrimInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType addNewFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType)get_store().add_element_user(FATCAPRIMINFO$2);
            return target;
        }
    }
    
    /**
     * Unsets the "FatcaPrimInfo" element
     */
    public void unsetFatcaPrimInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FATCAPRIMINFO$2, 0);
        }
    }
    
    /**
     * Gets the "USAIdent" element
     */
    public boolean getUSAIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USAIDENT$4, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "USAIdent" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetUSAIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(USAIDENT$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "USAIdent" element
     */
    public boolean isSetUSAIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(USAIDENT$4) != 0;
        }
    }
    
    /**
     * Sets the "USAIdent" element
     */
    public void setUSAIdent(boolean usaIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USAIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USAIDENT$4);
            }
            target.setBooleanValue(usaIdent);
        }
    }
    
    /**
     * Sets (as xml) the "USAIdent" element
     */
    public void xsetUSAIdent(org.apache.xmlbeans.XmlBoolean usaIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(USAIDENT$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(USAIDENT$4);
            }
            target.set(usaIdent);
        }
    }
    
    /**
     * Unsets the "USAIdent" element
     */
    public void unsetUSAIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(USAIDENT$4, 0);
        }
    }
    
    /**
     * Gets the "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.PersonDataType getPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PersonDataType)get_store().find_element_user(PERSONDATA$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PersonData" element
     */
    public boolean isSetPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PERSONDATA$6) != 0;
        }
    }
    
    /**
     * Sets the "PersonData" element
     */
    public void setPersonData(com.cibeg.www.esb.financial.objects.v5_5.party.PersonDataType personData)
    {
        generatedSetterHelperImpl(personData, PERSONDATA$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v5_5.party.PersonDataType addNewPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v5_5.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v5_5.party.PersonDataType)get_store().add_element_user(PERSONDATA$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PersonData" element
     */
    public void unsetPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PERSONDATA$6, 0);
        }
    }
}
