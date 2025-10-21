/*
 * XML Type:  RequestPartyMeasurementRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party.impl;
/**
 * An XML RequestPartyMeasurementRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public class RequestPartyMeasurementRequestTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType
{
    private static final long serialVersionUID = 1L;
    
    public RequestPartyMeasurementRequestTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("", "PartyIdent");
    private static final javax.xml.namespace.QName PARTYSEMA$2 = 
        new javax.xml.namespace.QName("", "PartySema");
    private static final javax.xml.namespace.QName LEGALIDENTIFIER$4 = 
        new javax.xml.namespace.QName("", "LegalIdentifier");
    private static final javax.xml.namespace.QName PARTYINFODETAILS$6 = 
        new javax.xml.namespace.QName("", "PartyInfoDetails");
    private static final javax.xml.namespace.QName PARTYWORKDETAILS$8 = 
        new javax.xml.namespace.QName("", "PartyWorkDetails");
    private static final javax.xml.namespace.QName PARTYASSETS$10 = 
        new javax.xml.namespace.QName("", "PartyAssets");
    private static final javax.xml.namespace.QName PARTYRISKDATA$12 = 
        new javax.xml.namespace.QName("", "PartyRiskData");
    private static final javax.xml.namespace.QName REFNO$14 = 
        new javax.xml.namespace.QName("", "RefNo");
    private static final javax.xml.namespace.QName NEWTOBANK$16 = 
        new javax.xml.namespace.QName("", "NewToBank");
    
    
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
    public org.apache.xmlbeans.XmlString xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYIDENT$0, 0);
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
    public void xsetPartyIdent(org.apache.xmlbeans.XmlString partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYIDENT$0);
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
     * Gets the "PartySema" element
     */
    public java.lang.String getPartySema()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSEMA$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartySema" element
     */
    public org.apache.xmlbeans.XmlString xgetPartySema()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYSEMA$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartySema" element
     */
    public boolean isSetPartySema()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYSEMA$2) != 0;
        }
    }
    
    /**
     * Sets the "PartySema" element
     */
    public void setPartySema(java.lang.String partySema)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSEMA$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYSEMA$2);
            }
            target.setStringValue(partySema);
        }
    }
    
    /**
     * Sets (as xml) the "PartySema" element
     */
    public void xsetPartySema(org.apache.xmlbeans.XmlString partySema)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYSEMA$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYSEMA$2);
            }
            target.set(partySema);
        }
    }
    
    /**
     * Unsets the "PartySema" element
     */
    public void unsetPartySema()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYSEMA$2, 0);
        }
    }
    
    /**
     * Gets the "LegalIdentifier" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getLegalIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTIFIER$4, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentifier" element
     */
    public boolean isSetLegalIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTIFIER$4) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentifier" element
     */
    public void setLegalIdentifier(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType legalIdentifier)
    {
        generatedSetterHelperImpl(legalIdentifier, LEGALIDENTIFIER$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "LegalIdentifier" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewLegalIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTIFIER$4);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdentifier" element
     */
    public void unsetLegalIdentifier()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTIFIER$4, 0);
        }
    }
    
    /**
     * Gets the "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails getPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails)get_store().find_element_user(PARTYINFODETAILS$6, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyInfoDetails" element
     */
    public boolean isSetPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYINFODETAILS$6) != 0;
        }
    }
    
    /**
     * Sets the "PartyInfoDetails" element
     */
    public void setPartyInfoDetails(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails partyInfoDetails)
    {
        generatedSetterHelperImpl(partyInfoDetails, PARTYINFODETAILS$6, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails addNewPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails)get_store().add_element_user(PARTYINFODETAILS$6);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyInfoDetails" element
     */
    public void unsetPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYINFODETAILS$6, 0);
        }
    }
    
    /**
     * Gets the "PartyWorkDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails getPartyWorkDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails)get_store().find_element_user(PARTYWORKDETAILS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyWorkDetails" element
     */
    public boolean isSetPartyWorkDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYWORKDETAILS$8) != 0;
        }
    }
    
    /**
     * Sets the "PartyWorkDetails" element
     */
    public void setPartyWorkDetails(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails partyWorkDetails)
    {
        generatedSetterHelperImpl(partyWorkDetails, PARTYWORKDETAILS$8, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyWorkDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails addNewPartyWorkDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails)get_store().add_element_user(PARTYWORKDETAILS$8);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyWorkDetails" element
     */
    public void unsetPartyWorkDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYWORKDETAILS$8, 0);
        }
    }
    
    /**
     * Gets the "PartyAssets" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets getPartyAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets)get_store().find_element_user(PARTYASSETS$10, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyAssets" element
     */
    public boolean isSetPartyAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYASSETS$10) != 0;
        }
    }
    
    /**
     * Sets the "PartyAssets" element
     */
    public void setPartyAssets(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets partyAssets)
    {
        generatedSetterHelperImpl(partyAssets, PARTYASSETS$10, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyAssets" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets addNewPartyAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets)get_store().add_element_user(PARTYASSETS$10);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyAssets" element
     */
    public void unsetPartyAssets()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYASSETS$10, 0);
        }
    }
    
    /**
     * Gets the "PartyRiskData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData getPartyRiskData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData)get_store().find_element_user(PARTYRISKDATA$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyRiskData" element
     */
    public boolean isSetPartyRiskData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYRISKDATA$12) != 0;
        }
    }
    
    /**
     * Sets the "PartyRiskData" element
     */
    public void setPartyRiskData(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData partyRiskData)
    {
        generatedSetterHelperImpl(partyRiskData, PARTYRISKDATA$12, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyRiskData" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData addNewPartyRiskData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData)get_store().add_element_user(PARTYRISKDATA$12);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyRiskData" element
     */
    public void unsetPartyRiskData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYRISKDATA$12, 0);
        }
    }
    
    /**
     * Gets the "RefNo" element
     */
    public java.lang.String getRefNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RefNo" element
     */
    public org.apache.xmlbeans.XmlString xgetRefNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REFNO$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "RefNo" element
     */
    public boolean isSetRefNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFNO$14) != 0;
        }
    }
    
    /**
     * Sets the "RefNo" element
     */
    public void setRefNo(java.lang.String refNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REFNO$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REFNO$14);
            }
            target.setStringValue(refNo);
        }
    }
    
    /**
     * Sets (as xml) the "RefNo" element
     */
    public void xsetRefNo(org.apache.xmlbeans.XmlString refNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(REFNO$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(REFNO$14);
            }
            target.set(refNo);
        }
    }
    
    /**
     * Unsets the "RefNo" element
     */
    public void unsetRefNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFNO$14, 0);
        }
    }
    
    /**
     * Gets the "NewToBank" element
     */
    public boolean getNewToBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWTOBANK$16, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "NewToBank" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetNewToBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEWTOBANK$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "NewToBank" element
     */
    public boolean isSetNewToBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEWTOBANK$16) != 0;
        }
    }
    
    /**
     * Sets the "NewToBank" element
     */
    public void setNewToBank(boolean newToBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEWTOBANK$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEWTOBANK$16);
            }
            target.setBooleanValue(newToBank);
        }
    }
    
    /**
     * Sets (as xml) the "NewToBank" element
     */
    public void xsetNewToBank(org.apache.xmlbeans.XmlBoolean newToBank)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEWTOBANK$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(NEWTOBANK$16);
            }
            target.set(newToBank);
        }
    }
    
    /**
     * Unsets the "NewToBank" element
     */
    public void unsetNewToBank()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEWTOBANK$16, 0);
        }
    }
    /**
     * An XML PartyInfoDetails(@).
     *
     * This is a complex type.
     */
    public static class PartyInfoDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails
    {
        private static final long serialVersionUID = 1L;
        
        public PartyInfoDetailsImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName OPENDT$0 = 
            new javax.xml.namespace.QName("", "OpenDt");
        private static final javax.xml.namespace.QName PHONE$2 = 
            new javax.xml.namespace.QName("", "Phone");
        private static final javax.xml.namespace.QName RESIDENCE$4 = 
            new javax.xml.namespace.QName("", "Residence");
        private static final javax.xml.namespace.QName NATIONALITY$6 = 
            new javax.xml.namespace.QName("", "Nationality");
        private static final javax.xml.namespace.QName LASTKYCUPDATE$8 = 
            new javax.xml.namespace.QName("", "LastKYCUpdate");
        private static final javax.xml.namespace.QName ADVERSEMEDIA$10 = 
            new javax.xml.namespace.QName("", "adverseMedia");
        private static final javax.xml.namespace.QName SECTOR$12 = 
            new javax.xml.namespace.QName("", "Sector");
        private static final javax.xml.namespace.QName INDUSTRY$14 = 
            new javax.xml.namespace.QName("", "Industry");
        private static final javax.xml.namespace.QName RELATEDPARTY$16 = 
            new javax.xml.namespace.QName("", "RelatedParty");
        private static final javax.xml.namespace.QName COMPLEXOWNER$18 = 
            new javax.xml.namespace.QName("", "ComplexOwner");
        private static final javax.xml.namespace.QName PUBLICFIGURE$20 = 
            new javax.xml.namespace.QName("", "PublicFigure");
        private static final javax.xml.namespace.QName FIFTHACTIVITYCODE$22 = 
            new javax.xml.namespace.QName("", "FifthActivityCode");
        private static final javax.xml.namespace.QName ANOTHERCOUNTRYRESIDENCE$24 = 
            new javax.xml.namespace.QName("", "AnotherCountryResidence");
        
        
        /**
         * Gets the "OpenDt" element
         */
        public java.util.Calendar getOpenDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "OpenDt" element
         */
        public org.apache.xmlbeans.XmlDate xgetOpenDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(OPENDT$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "OpenDt" element
         */
        public boolean isSetOpenDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(OPENDT$0) != 0;
            }
        }
        
        /**
         * Sets the "OpenDt" element
         */
        public void setOpenDt(java.util.Calendar openDt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENDT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPENDT$0);
                }
                target.setCalendarValue(openDt);
            }
        }
        
        /**
         * Sets (as xml) the "OpenDt" element
         */
        public void xsetOpenDt(org.apache.xmlbeans.XmlDate openDt)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(OPENDT$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(OPENDT$0);
                }
                target.set(openDt);
            }
        }
        
        /**
         * Unsets the "OpenDt" element
         */
        public void unsetOpenDt()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(OPENDT$0, 0);
            }
        }
        
        /**
         * Gets the "Phone" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType getPhone()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().find_element_user(PHONE$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "Phone" element
         */
        public boolean isSetPhone()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PHONE$2) != 0;
            }
        }
        
        /**
         * Sets the "Phone" element
         */
        public void setPhone(com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType phone)
        {
            generatedSetterHelperImpl(phone, PHONE$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "Phone" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType addNewPhone()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType)get_store().add_element_user(PHONE$2);
                return target;
            }
        }
        
        /**
         * Unsets the "Phone" element
         */
        public void unsetPhone()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PHONE$2, 0);
            }
        }
        
        /**
         * Gets the "Residence" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence getResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence)get_store().find_element_user(RESIDENCE$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "Residence" element
         */
        public boolean isSetResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RESIDENCE$4) != 0;
            }
        }
        
        /**
         * Sets the "Residence" element
         */
        public void setResidence(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence residence)
        {
            generatedSetterHelperImpl(residence, RESIDENCE$4, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "Residence" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence addNewResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence)get_store().add_element_user(RESIDENCE$4);
                return target;
            }
        }
        
        /**
         * Unsets the "Residence" element
         */
        public void unsetResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RESIDENCE$4, 0);
            }
        }
        
        /**
         * Gets array of all "Nationality" elements
         */
        public java.lang.String[] getNationalityArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(NATIONALITY$6, targetList);
                java.lang.String[] result = new java.lang.String[targetList.size()];
                for (int i = 0, len = targetList.size() ; i < len ; i++)
                    result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                return result;
            }
        }
        
        /**
         * Gets ith "Nationality" element
         */
        public java.lang.String getNationalityArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$6, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) array of all "Nationality" elements
         */
        public org.apache.xmlbeans.XmlString[] xgetNationalityArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(NATIONALITY$6, targetList);
                org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets (as xml) ith "Nationality" element
         */
        public org.apache.xmlbeans.XmlString xgetNationalityArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$6, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "Nationality" element
         */
        public int sizeOfNationalityArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NATIONALITY$6);
            }
        }
        
        /**
         * Sets array of all "Nationality" element
         */
        public void setNationalityArray(java.lang.String[] nationalityArray)
        {
            synchronized (monitor())
            {
                check_orphaned();
                arraySetterHelper(nationalityArray, NATIONALITY$6);
            }
        }
        
        /**
         * Sets ith "Nationality" element
         */
        public void setNationalityArray(int i, java.lang.String nationality)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NATIONALITY$6, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                target.setStringValue(nationality);
            }
        }
        
        /**
         * Sets (as xml) array of all "Nationality" element
         */
        public void xsetNationalityArray(org.apache.xmlbeans.XmlString[]nationalityArray)
        {
            synchronized (monitor())
            {
                check_orphaned();
                arraySetterHelper(nationalityArray, NATIONALITY$6);
            }
        }
        
        /**
         * Sets (as xml) ith "Nationality" element
         */
        public void xsetNationalityArray(int i, org.apache.xmlbeans.XmlString nationality)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NATIONALITY$6, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                target.set(nationality);
            }
        }
        
        /**
         * Inserts the value as the ith "Nationality" element
         */
        public void insertNationality(int i, java.lang.String nationality)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = 
                    (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(NATIONALITY$6, i);
                target.setStringValue(nationality);
            }
        }
        
        /**
         * Appends the value as the last "Nationality" element
         */
        public void addNationality(java.lang.String nationality)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NATIONALITY$6);
                target.setStringValue(nationality);
            }
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "Nationality" element
         */
        public org.apache.xmlbeans.XmlString insertNewNationality(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(NATIONALITY$6, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "Nationality" element
         */
        public org.apache.xmlbeans.XmlString addNewNationality()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NATIONALITY$6);
                return target;
            }
        }
        
        /**
         * Removes the ith "Nationality" element
         */
        public void removeNationality(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NATIONALITY$6, i);
            }
        }
        
        /**
         * Gets the "LastKYCUpdate" element
         */
        public java.util.Calendar getLastKYCUpdate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTKYCUPDATE$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getCalendarValue();
            }
        }
        
        /**
         * Gets (as xml) the "LastKYCUpdate" element
         */
        public org.apache.xmlbeans.XmlDate xgetLastKYCUpdate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(LASTKYCUPDATE$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "LastKYCUpdate" element
         */
        public boolean isSetLastKYCUpdate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(LASTKYCUPDATE$8) != 0;
            }
        }
        
        /**
         * Sets the "LastKYCUpdate" element
         */
        public void setLastKYCUpdate(java.util.Calendar lastKYCUpdate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LASTKYCUPDATE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LASTKYCUPDATE$8);
                }
                target.setCalendarValue(lastKYCUpdate);
            }
        }
        
        /**
         * Sets (as xml) the "LastKYCUpdate" element
         */
        public void xsetLastKYCUpdate(org.apache.xmlbeans.XmlDate lastKYCUpdate)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlDate target = null;
                target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(LASTKYCUPDATE$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(LASTKYCUPDATE$8);
                }
                target.set(lastKYCUpdate);
            }
        }
        
        /**
         * Unsets the "LastKYCUpdate" element
         */
        public void unsetLastKYCUpdate()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(LASTKYCUPDATE$8, 0);
            }
        }
        
        /**
         * Gets the "adverseMedia" element
         */
        public java.lang.String getAdverseMedia()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADVERSEMEDIA$10, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "adverseMedia" element
         */
        public org.apache.xmlbeans.XmlString xgetAdverseMedia()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADVERSEMEDIA$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "adverseMedia" element
         */
        public boolean isSetAdverseMedia()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ADVERSEMEDIA$10) != 0;
            }
        }
        
        /**
         * Sets the "adverseMedia" element
         */
        public void setAdverseMedia(java.lang.String adverseMedia)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADVERSEMEDIA$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADVERSEMEDIA$10);
                }
                target.setStringValue(adverseMedia);
            }
        }
        
        /**
         * Sets (as xml) the "adverseMedia" element
         */
        public void xsetAdverseMedia(org.apache.xmlbeans.XmlString adverseMedia)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ADVERSEMEDIA$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ADVERSEMEDIA$10);
                }
                target.set(adverseMedia);
            }
        }
        
        /**
         * Unsets the "adverseMedia" element
         */
        public void unsetAdverseMedia()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ADVERSEMEDIA$10, 0);
            }
        }
        
        /**
         * Gets the "Sector" element
         */
        public java.lang.String getSector()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECTOR$12, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "Sector" element
         */
        public org.apache.xmlbeans.XmlString xgetSector()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SECTOR$12, 0);
                return target;
            }
        }
        
        /**
         * True if has "Sector" element
         */
        public boolean isSetSector()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SECTOR$12) != 0;
            }
        }
        
        /**
         * Sets the "Sector" element
         */
        public void setSector(java.lang.String sector)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SECTOR$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SECTOR$12);
                }
                target.setStringValue(sector);
            }
        }
        
        /**
         * Sets (as xml) the "Sector" element
         */
        public void xsetSector(org.apache.xmlbeans.XmlString sector)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SECTOR$12, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SECTOR$12);
                }
                target.set(sector);
            }
        }
        
        /**
         * Unsets the "Sector" element
         */
        public void unsetSector()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SECTOR$12, 0);
            }
        }
        
        /**
         * Gets the "Industry" element
         */
        public java.lang.String getIndustry()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INDUSTRY$14, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "Industry" element
         */
        public org.apache.xmlbeans.XmlString xgetIndustry()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INDUSTRY$14, 0);
                return target;
            }
        }
        
        /**
         * True if has "Industry" element
         */
        public boolean isSetIndustry()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(INDUSTRY$14) != 0;
            }
        }
        
        /**
         * Sets the "Industry" element
         */
        public void setIndustry(java.lang.String industry)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INDUSTRY$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INDUSTRY$14);
                }
                target.setStringValue(industry);
            }
        }
        
        /**
         * Sets (as xml) the "Industry" element
         */
        public void xsetIndustry(org.apache.xmlbeans.XmlString industry)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(INDUSTRY$14, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(INDUSTRY$14);
                }
                target.set(industry);
            }
        }
        
        /**
         * Unsets the "Industry" element
         */
        public void unsetIndustry()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(INDUSTRY$14, 0);
            }
        }
        
        /**
         * Gets array of all "RelatedParty" elements
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType[] getRelatedPartyArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                java.util.List targetList = new java.util.ArrayList();
                get_store().find_all_element_users(RELATEDPARTY$16, targetList);
                com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType[] result = new com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }
        
        /**
         * Gets ith "RelatedParty" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType getRelatedPartyArray(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType)get_store().find_element_user(RELATEDPARTY$16, i);
                if (target == null)
                {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        /**
         * Returns number of "RelatedParty" element
         */
        public int sizeOfRelatedPartyArray()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RELATEDPARTY$16);
            }
        }
        
        /**
         * Sets array of all "RelatedParty" element  WARNING: This method is not atomicaly synchronized.
         */
        public void setRelatedPartyArray(com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType[] relatedPartyArray)
        {
            check_orphaned();
            arraySetterHelper(relatedPartyArray, RELATEDPARTY$16);
        }
        
        /**
         * Sets ith "RelatedParty" element
         */
        public void setRelatedPartyArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType relatedParty)
        {
            generatedSetterHelperImpl(relatedParty, RELATEDPARTY$16, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
        }
        
        /**
         * Inserts and returns a new empty value (as xml) as the ith "RelatedParty" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType insertNewRelatedParty(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType)get_store().insert_element_user(RELATEDPARTY$16, i);
                return target;
            }
        }
        
        /**
         * Appends and returns a new empty value (as xml) as the last "RelatedParty" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType addNewRelatedParty()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RelatedPartyType)get_store().add_element_user(RELATEDPARTY$16);
                return target;
            }
        }
        
        /**
         * Removes the ith "RelatedParty" element
         */
        public void removeRelatedParty(int i)
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RELATEDPARTY$16, i);
            }
        }
        
        /**
         * Gets the "ComplexOwner" element
         */
        public java.lang.String getComplexOwner()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLEXOWNER$18, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "ComplexOwner" element
         */
        public org.apache.xmlbeans.XmlString xgetComplexOwner()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPLEXOWNER$18, 0);
                return target;
            }
        }
        
        /**
         * True if has "ComplexOwner" element
         */
        public boolean isSetComplexOwner()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(COMPLEXOWNER$18) != 0;
            }
        }
        
        /**
         * Sets the "ComplexOwner" element
         */
        public void setComplexOwner(java.lang.String complexOwner)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLEXOWNER$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPLEXOWNER$18);
                }
                target.setStringValue(complexOwner);
            }
        }
        
        /**
         * Sets (as xml) the "ComplexOwner" element
         */
        public void xsetComplexOwner(org.apache.xmlbeans.XmlString complexOwner)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPLEXOWNER$18, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMPLEXOWNER$18);
                }
                target.set(complexOwner);
            }
        }
        
        /**
         * Unsets the "ComplexOwner" element
         */
        public void unsetComplexOwner()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(COMPLEXOWNER$18, 0);
            }
        }
        
        /**
         * Gets the "PublicFigure" element
         */
        public boolean getPublicFigure()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICFIGURE$20, 0);
                if (target == null)
                {
                    return false;
                }
                return target.getBooleanValue();
            }
        }
        
        /**
         * Gets (as xml) the "PublicFigure" element
         */
        public org.apache.xmlbeans.XmlBoolean xgetPublicFigure()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PUBLICFIGURE$20, 0);
                return target;
            }
        }
        
        /**
         * True if has "PublicFigure" element
         */
        public boolean isSetPublicFigure()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PUBLICFIGURE$20) != 0;
            }
        }
        
        /**
         * Sets the "PublicFigure" element
         */
        public void setPublicFigure(boolean publicFigure)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PUBLICFIGURE$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PUBLICFIGURE$20);
                }
                target.setBooleanValue(publicFigure);
            }
        }
        
        /**
         * Sets (as xml) the "PublicFigure" element
         */
        public void xsetPublicFigure(org.apache.xmlbeans.XmlBoolean publicFigure)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PUBLICFIGURE$20, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(PUBLICFIGURE$20);
                }
                target.set(publicFigure);
            }
        }
        
        /**
         * Unsets the "PublicFigure" element
         */
        public void unsetPublicFigure()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PUBLICFIGURE$20, 0);
            }
        }
        
        /**
         * Gets the "FifthActivityCode" element
         */
        public java.lang.String getFifthActivityCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIFTHACTIVITYCODE$22, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "FifthActivityCode" element
         */
        public org.apache.xmlbeans.XmlString xgetFifthActivityCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIFTHACTIVITYCODE$22, 0);
                return target;
            }
        }
        
        /**
         * True if has "FifthActivityCode" element
         */
        public boolean isSetFifthActivityCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(FIFTHACTIVITYCODE$22) != 0;
            }
        }
        
        /**
         * Sets the "FifthActivityCode" element
         */
        public void setFifthActivityCode(java.lang.String fifthActivityCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FIFTHACTIVITYCODE$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FIFTHACTIVITYCODE$22);
                }
                target.setStringValue(fifthActivityCode);
            }
        }
        
        /**
         * Sets (as xml) the "FifthActivityCode" element
         */
        public void xsetFifthActivityCode(org.apache.xmlbeans.XmlString fifthActivityCode)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FIFTHACTIVITYCODE$22, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FIFTHACTIVITYCODE$22);
                }
                target.set(fifthActivityCode);
            }
        }
        
        /**
         * Unsets the "FifthActivityCode" element
         */
        public void unsetFifthActivityCode()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(FIFTHACTIVITYCODE$22, 0);
            }
        }
        
        /**
         * Gets the "AnotherCountryResidence" element
         */
        public boolean getAnotherCountryResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$24, 0);
                if (target == null)
                {
                    return false;
                }
                return target.getBooleanValue();
            }
        }
        
        /**
         * Gets (as xml) the "AnotherCountryResidence" element
         */
        public org.apache.xmlbeans.XmlBoolean xgetAnotherCountryResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$24, 0);
                return target;
            }
        }
        
        /**
         * True if has "AnotherCountryResidence" element
         */
        public boolean isSetAnotherCountryResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ANOTHERCOUNTRYRESIDENCE$24) != 0;
            }
        }
        
        /**
         * Sets the "AnotherCountryResidence" element
         */
        public void setAnotherCountryResidence(boolean anotherCountryResidence)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ANOTHERCOUNTRYRESIDENCE$24);
                }
                target.setBooleanValue(anotherCountryResidence);
            }
        }
        
        /**
         * Sets (as xml) the "AnotherCountryResidence" element
         */
        public void xsetAnotherCountryResidence(org.apache.xmlbeans.XmlBoolean anotherCountryResidence)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ANOTHERCOUNTRYRESIDENCE$24, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ANOTHERCOUNTRYRESIDENCE$24);
                }
                target.set(anotherCountryResidence);
            }
        }
        
        /**
         * Unsets the "AnotherCountryResidence" element
         */
        public void unsetAnotherCountryResidence()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ANOTHERCOUNTRYRESIDENCE$24, 0);
            }
        }
        /**
         * An XML Residence(@).
         *
         * This is a complex type.
         */
        public static class ResidenceImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyInfoDetails.Residence
        {
            private static final long serialVersionUID = 1L;
            
            public ResidenceImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName RESIDENCECOUNTRY$0 = 
                new javax.xml.namespace.QName("", "ResidenceCountry");
            private static final javax.xml.namespace.QName CITY$2 = 
                new javax.xml.namespace.QName("", "City");
            
            
            /**
             * Gets the "ResidenceCountry" element
             */
            public java.lang.String getResidenceCountry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$0, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "ResidenceCountry" element
             */
            public org.apache.xmlbeans.XmlString xgetResidenceCountry()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$0, 0);
                    return target;
                }
            }
            
            /**
             * Sets the "ResidenceCountry" element
             */
            public void setResidenceCountry(java.lang.String residenceCountry)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RESIDENCECOUNTRY$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RESIDENCECOUNTRY$0);
                    }
                    target.setStringValue(residenceCountry);
                }
            }
            
            /**
             * Sets (as xml) the "ResidenceCountry" element
             */
            public void xsetResidenceCountry(org.apache.xmlbeans.XmlString residenceCountry)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RESIDENCECOUNTRY$0, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RESIDENCECOUNTRY$0);
                    }
                    target.set(residenceCountry);
                }
            }
            
            /**
             * Gets the "City" element
             */
            public java.lang.String getCity()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$2, 0);
                    if (target == null)
                    {
                      return null;
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) the "City" element
             */
            public org.apache.xmlbeans.XmlString xgetCity()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CITY$2, 0);
                    return target;
                }
            }
            
            /**
             * Sets the "City" element
             */
            public void setCity(java.lang.String city)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CITY$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CITY$2);
                    }
                    target.setStringValue(city);
                }
            }
            
            /**
             * Sets (as xml) the "City" element
             */
            public void xsetCity(org.apache.xmlbeans.XmlString city)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CITY$2, 0);
                    if (target == null)
                    {
                      target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CITY$2);
                    }
                    target.set(city);
                }
            }
        }
    }
    /**
     * An XML PartyWorkDetails(@).
     *
     * This is a complex type.
     */
    public static class PartyWorkDetailsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyWorkDetails
    {
        private static final long serialVersionUID = 1L;
        
        public PartyWorkDetailsImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName PROFESSION$0 = 
            new javax.xml.namespace.QName("", "Profession");
        private static final javax.xml.namespace.QName STATUS$2 = 
            new javax.xml.namespace.QName("", "Status");
        
        
        /**
         * Gets the "Profession" element
         */
        public java.lang.String getProfession()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFESSION$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "Profession" element
         */
        public org.apache.xmlbeans.XmlString xgetProfession()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFESSION$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "Profession" element
         */
        public boolean isSetProfession()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PROFESSION$0) != 0;
            }
        }
        
        /**
         * Sets the "Profession" element
         */
        public void setProfession(java.lang.String profession)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PROFESSION$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PROFESSION$0);
                }
                target.setStringValue(profession);
            }
        }
        
        /**
         * Sets (as xml) the "Profession" element
         */
        public void xsetProfession(org.apache.xmlbeans.XmlString profession)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PROFESSION$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PROFESSION$0);
                }
                target.set(profession);
            }
        }
        
        /**
         * Unsets the "Profession" element
         */
        public void unsetProfession()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PROFESSION$0, 0);
            }
        }
        
        /**
         * Gets the "Status" element
         */
        public java.lang.String getStatus()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUS$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "Status" element
         */
        public org.apache.xmlbeans.XmlString xgetStatus()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATUS$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "Status" element
         */
        public boolean isSetStatus()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(STATUS$2) != 0;
            }
        }
        
        /**
         * Sets the "Status" element
         */
        public void setStatus(java.lang.String status)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STATUS$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STATUS$2);
                }
                target.setStringValue(status);
            }
        }
        
        /**
         * Sets (as xml) the "Status" element
         */
        public void xsetStatus(org.apache.xmlbeans.XmlString status)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(STATUS$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(STATUS$2);
                }
                target.set(status);
            }
        }
        
        /**
         * Unsets the "Status" element
         */
        public void unsetStatus()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(STATUS$2, 0);
            }
        }
    }
    /**
     * An XML PartyAssets(@).
     *
     * This is a complex type.
     */
    public static class PartyAssetsImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets
    {
        private static final long serialVersionUID = 1L;
        
        public PartyAssetsImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName TOTALAUM$0 = 
            new javax.xml.namespace.QName("", "TotalAUM");
        private static final javax.xml.namespace.QName PRODUCTLIST$2 = 
            new javax.xml.namespace.QName("", "ProductList");
        
        
        /**
         * Gets the "TotalAUM" element
         */
        public java.lang.String getTotalAUM()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALAUM$0, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "TotalAUM" element
         */
        public org.apache.xmlbeans.XmlString xgetTotalAUM()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOTALAUM$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "TotalAUM" element
         */
        public boolean isSetTotalAUM()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(TOTALAUM$0) != 0;
            }
        }
        
        /**
         * Sets the "TotalAUM" element
         */
        public void setTotalAUM(java.lang.String totalAUM)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TOTALAUM$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TOTALAUM$0);
                }
                target.setStringValue(totalAUM);
            }
        }
        
        /**
         * Sets (as xml) the "TotalAUM" element
         */
        public void xsetTotalAUM(org.apache.xmlbeans.XmlString totalAUM)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TOTALAUM$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TOTALAUM$0);
                }
                target.set(totalAUM);
            }
        }
        
        /**
         * Unsets the "TotalAUM" element
         */
        public void unsetTotalAUM()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(TOTALAUM$0, 0);
            }
        }
        
        /**
         * Gets the "ProductList" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList getProductList()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList)get_store().find_element_user(PRODUCTLIST$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target;
            }
        }
        
        /**
         * True if has "ProductList" element
         */
        public boolean isSetProductList()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PRODUCTLIST$2) != 0;
            }
        }
        
        /**
         * Sets the "ProductList" element
         */
        public void setProductList(com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList productList)
        {
            generatedSetterHelperImpl(productList, PRODUCTLIST$2, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
        }
        
        /**
         * Appends and returns a new empty "ProductList" element
         */
        public com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList addNewProductList()
        {
            synchronized (monitor())
            {
                check_orphaned();
                com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList target = null;
                target = (com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList)get_store().add_element_user(PRODUCTLIST$2);
                return target;
            }
        }
        
        /**
         * Unsets the "ProductList" element
         */
        public void unsetProductList()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PRODUCTLIST$2, 0);
            }
        }
        /**
         * An XML ProductList(@).
         *
         * This is a complex type.
         */
        public static class ProductListImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyAssets.ProductList
        {
            private static final long serialVersionUID = 1L;
            
            public ProductListImpl(org.apache.xmlbeans.SchemaType sType)
            {
                super(sType);
            }
            
            private static final javax.xml.namespace.QName PRODUCT$0 = 
                new javax.xml.namespace.QName("", "Product");
            
            
            /**
             * Gets array of all "Product" elements
             */
            public java.lang.String[] getProductArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(PRODUCT$0, targetList);
                    java.lang.String[] result = new java.lang.String[targetList.size()];
                    for (int i = 0, len = targetList.size() ; i < len ; i++)
                        result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
                    return result;
                }
            }
            
            /**
             * Gets ith "Product" element
             */
            public java.lang.String getProductArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCT$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target.getStringValue();
                }
            }
            
            /**
             * Gets (as xml) array of all "Product" elements
             */
            public org.apache.xmlbeans.XmlString[] xgetProductArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    java.util.List targetList = new java.util.ArrayList();
                    get_store().find_all_element_users(PRODUCT$0, targetList);
                    org.apache.xmlbeans.XmlString[] result = new org.apache.xmlbeans.XmlString[targetList.size()];
                    targetList.toArray(result);
                    return result;
                }
            }
            
            /**
             * Gets (as xml) ith "Product" element
             */
            public org.apache.xmlbeans.XmlString xgetProductArray(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRODUCT$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    return target;
                }
            }
            
            /**
             * Returns number of "Product" element
             */
            public int sizeOfProductArray()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    return get_store().count_elements(PRODUCT$0);
                }
            }
            
            /**
             * Sets array of all "Product" element
             */
            public void setProductArray(java.lang.String[] productArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(productArray, PRODUCT$0);
                }
            }
            
            /**
             * Sets ith "Product" element
             */
            public void setProductArray(int i, java.lang.String product)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PRODUCT$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.setStringValue(product);
                }
            }
            
            /**
             * Sets (as xml) array of all "Product" element
             */
            public void xsetProductArray(org.apache.xmlbeans.XmlString[]productArray)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    arraySetterHelper(productArray, PRODUCT$0);
                }
            }
            
            /**
             * Sets (as xml) ith "Product" element
             */
            public void xsetProductArray(int i, org.apache.xmlbeans.XmlString product)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PRODUCT$0, i);
                    if (target == null)
                    {
                      throw new IndexOutOfBoundsException();
                    }
                    target.set(product);
                }
            }
            
            /**
             * Inserts the value as the ith "Product" element
             */
            public void insertProduct(int i, java.lang.String product)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = 
                      (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PRODUCT$0, i);
                    target.setStringValue(product);
                }
            }
            
            /**
             * Appends the value as the last "Product" element
             */
            public void addProduct(java.lang.String product)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.SimpleValue target = null;
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PRODUCT$0);
                    target.setStringValue(product);
                }
            }
            
            /**
             * Inserts and returns a new empty value (as xml) as the ith "Product" element
             */
            public org.apache.xmlbeans.XmlString insertNewProduct(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().insert_element_user(PRODUCT$0, i);
                    return target;
                }
            }
            
            /**
             * Appends and returns a new empty value (as xml) as the last "Product" element
             */
            public org.apache.xmlbeans.XmlString addNewProduct()
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    org.apache.xmlbeans.XmlString target = null;
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PRODUCT$0);
                    return target;
                }
            }
            
            /**
             * Removes the ith "Product" element
             */
            public void removeProduct(int i)
            {
                synchronized (monitor())
                {
                    check_orphaned();
                    get_store().remove_element(PRODUCT$0, i);
                }
            }
        }
    }
    /**
     * An XML PartyRiskData(@).
     *
     * This is a complex type.
     */
    public static class PartyRiskDataImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.party.RequestPartyMeasurementRequestType.PartyRiskData
    {
        private static final long serialVersionUID = 1L;
        
        public PartyRiskDataImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType);
        }
        
        private static final javax.xml.namespace.QName BLACKLISTED$0 = 
            new javax.xml.namespace.QName("", "BlackListed");
        private static final javax.xml.namespace.QName ENFORCMENTHIT$2 = 
            new javax.xml.namespace.QName("", "EnforcmentHit");
        private static final javax.xml.namespace.QName NUMSUSPECIOUSACT$4 = 
            new javax.xml.namespace.QName("", "NumSuspeciousAct");
        private static final javax.xml.namespace.QName RISKRATING$6 = 
            new javax.xml.namespace.QName("", "RiskRating");
        private static final javax.xml.namespace.QName PEP$8 = 
            new javax.xml.namespace.QName("", "PEP");
        private static final javax.xml.namespace.QName SANCTIONED$10 = 
            new javax.xml.namespace.QName("", "Sanctioned");
        
        
        /**
         * Gets the "BlackListed" element
         */
        public boolean getBlackListed()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLACKLISTED$0, 0);
                if (target == null)
                {
                    return false;
                }
                return target.getBooleanValue();
            }
        }
        
        /**
         * Gets (as xml) the "BlackListed" element
         */
        public org.apache.xmlbeans.XmlBoolean xgetBlackListed()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BLACKLISTED$0, 0);
                return target;
            }
        }
        
        /**
         * True if has "BlackListed" element
         */
        public boolean isSetBlackListed()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(BLACKLISTED$0) != 0;
            }
        }
        
        /**
         * Sets the "BlackListed" element
         */
        public void setBlackListed(boolean blackListed)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLACKLISTED$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLACKLISTED$0);
                }
                target.setBooleanValue(blackListed);
            }
        }
        
        /**
         * Sets (as xml) the "BlackListed" element
         */
        public void xsetBlackListed(org.apache.xmlbeans.XmlBoolean blackListed)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BLACKLISTED$0, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(BLACKLISTED$0);
                }
                target.set(blackListed);
            }
        }
        
        /**
         * Unsets the "BlackListed" element
         */
        public void unsetBlackListed()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(BLACKLISTED$0, 0);
            }
        }
        
        /**
         * Gets the "EnforcmentHit" element
         */
        public java.lang.String getEnforcmentHit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENFORCMENTHIT$2, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "EnforcmentHit" element
         */
        public org.apache.xmlbeans.XmlString xgetEnforcmentHit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENFORCMENTHIT$2, 0);
                return target;
            }
        }
        
        /**
         * True if has "EnforcmentHit" element
         */
        public boolean isSetEnforcmentHit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(ENFORCMENTHIT$2) != 0;
            }
        }
        
        /**
         * Sets the "EnforcmentHit" element
         */
        public void setEnforcmentHit(java.lang.String enforcmentHit)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENFORCMENTHIT$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENFORCMENTHIT$2);
                }
                target.setStringValue(enforcmentHit);
            }
        }
        
        /**
         * Sets (as xml) the "EnforcmentHit" element
         */
        public void xsetEnforcmentHit(org.apache.xmlbeans.XmlString enforcmentHit)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(ENFORCMENTHIT$2, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(ENFORCMENTHIT$2);
                }
                target.set(enforcmentHit);
            }
        }
        
        /**
         * Unsets the "EnforcmentHit" element
         */
        public void unsetEnforcmentHit()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(ENFORCMENTHIT$2, 0);
            }
        }
        
        /**
         * Gets the "NumSuspeciousAct" element
         */
        public java.lang.String getNumSuspeciousAct()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMSUSPECIOUSACT$4, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "NumSuspeciousAct" element
         */
        public org.apache.xmlbeans.XmlString xgetNumSuspeciousAct()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMSUSPECIOUSACT$4, 0);
                return target;
            }
        }
        
        /**
         * True if has "NumSuspeciousAct" element
         */
        public boolean isSetNumSuspeciousAct()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(NUMSUSPECIOUSACT$4) != 0;
            }
        }
        
        /**
         * Sets the "NumSuspeciousAct" element
         */
        public void setNumSuspeciousAct(java.lang.String numSuspeciousAct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NUMSUSPECIOUSACT$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NUMSUSPECIOUSACT$4);
                }
                target.setStringValue(numSuspeciousAct);
            }
        }
        
        /**
         * Sets (as xml) the "NumSuspeciousAct" element
         */
        public void xsetNumSuspeciousAct(org.apache.xmlbeans.XmlString numSuspeciousAct)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NUMSUSPECIOUSACT$4, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NUMSUSPECIOUSACT$4);
                }
                target.set(numSuspeciousAct);
            }
        }
        
        /**
         * Unsets the "NumSuspeciousAct" element
         */
        public void unsetNumSuspeciousAct()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(NUMSUSPECIOUSACT$4, 0);
            }
        }
        
        /**
         * Gets the "RiskRating" element
         */
        public java.lang.String getRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKRATING$6, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "RiskRating" element
         */
        public org.apache.xmlbeans.XmlString xgetRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKRATING$6, 0);
                return target;
            }
        }
        
        /**
         * True if has "RiskRating" element
         */
        public boolean isSetRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(RISKRATING$6) != 0;
            }
        }
        
        /**
         * Sets the "RiskRating" element
         */
        public void setRiskRating(java.lang.String riskRating)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RISKRATING$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RISKRATING$6);
                }
                target.setStringValue(riskRating);
            }
        }
        
        /**
         * Sets (as xml) the "RiskRating" element
         */
        public void xsetRiskRating(org.apache.xmlbeans.XmlString riskRating)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(RISKRATING$6, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(RISKRATING$6);
                }
                target.set(riskRating);
            }
        }
        
        /**
         * Unsets the "RiskRating" element
         */
        public void unsetRiskRating()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(RISKRATING$6, 0);
            }
        }
        
        /**
         * Gets the "PEP" element
         */
        public java.lang.String getPEP()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PEP$8, 0);
                if (target == null)
                {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        /**
         * Gets (as xml) the "PEP" element
         */
        public org.apache.xmlbeans.XmlString xgetPEP()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PEP$8, 0);
                return target;
            }
        }
        
        /**
         * True if has "PEP" element
         */
        public boolean isSetPEP()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(PEP$8) != 0;
            }
        }
        
        /**
         * Sets the "PEP" element
         */
        public void setPEP(java.lang.String pep)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PEP$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PEP$8);
                }
                target.setStringValue(pep);
            }
        }
        
        /**
         * Sets (as xml) the "PEP" element
         */
        public void xsetPEP(org.apache.xmlbeans.XmlString pep)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlString target = null;
                target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PEP$8, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PEP$8);
                }
                target.set(pep);
            }
        }
        
        /**
         * Unsets the "PEP" element
         */
        public void unsetPEP()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(PEP$8, 0);
            }
        }
        
        /**
         * Gets the "Sanctioned" element
         */
        public boolean getSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONED$10, 0);
                if (target == null)
                {
                    return false;
                }
                return target.getBooleanValue();
            }
        }
        
        /**
         * Gets (as xml) the "Sanctioned" element
         */
        public org.apache.xmlbeans.XmlBoolean xgetSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SANCTIONED$10, 0);
                return target;
            }
        }
        
        /**
         * True if has "Sanctioned" element
         */
        public boolean isSetSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                return get_store().count_elements(SANCTIONED$10) != 0;
            }
        }
        
        /**
         * Sets the "Sanctioned" element
         */
        public void setSanctioned(boolean sanctioned)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.SimpleValue target = null;
                target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SANCTIONED$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SANCTIONED$10);
                }
                target.setBooleanValue(sanctioned);
            }
        }
        
        /**
         * Sets (as xml) the "Sanctioned" element
         */
        public void xsetSanctioned(org.apache.xmlbeans.XmlBoolean sanctioned)
        {
            synchronized (monitor())
            {
                check_orphaned();
                org.apache.xmlbeans.XmlBoolean target = null;
                target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SANCTIONED$10, 0);
                if (target == null)
                {
                    target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SANCTIONED$10);
                }
                target.set(sanctioned);
            }
        }
        
        /**
         * Unsets the "Sanctioned" element
         */
        public void unsetSanctioned()
        {
            synchronized (monitor())
            {
                check_orphaned();
                get_store().remove_element(SANCTIONED$10, 0);
            }
        }
    }
}
