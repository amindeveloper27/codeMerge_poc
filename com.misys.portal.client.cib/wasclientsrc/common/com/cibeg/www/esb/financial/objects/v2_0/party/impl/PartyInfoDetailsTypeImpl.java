/*
 * XML Type:  PartyInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party.impl;
/**
 * An XML PartyInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public class PartyInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v2_0.party.PartyInfoDetailsType
{
    
    public PartyInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v2.0/commontypes", "PartyIdent");
    private static final javax.xml.namespace.QName MNEMONIC$2 = 
        new javax.xml.namespace.QName("", "Mnemonic");
    private static final javax.xml.namespace.QName OPMODE$4 = 
        new javax.xml.namespace.QName("", "OpMode");
    private static final javax.xml.namespace.QName OPENINGDT$6 = 
        new javax.xml.namespace.QName("", "OpeningDt");
    private static final javax.xml.namespace.QName PARTYSTATUS$8 = 
        new javax.xml.namespace.QName("", "PartyStatus");
    private static final javax.xml.namespace.QName BANKRUPTCYIND$10 = 
        new javax.xml.namespace.QName("", "BankruptcyInd");
    private static final javax.xml.namespace.QName LEGALIDENTITY$12 = 
        new javax.xml.namespace.QName("", "LegalIdentity");
    private static final javax.xml.namespace.QName PARTYPREF$14 = 
        new javax.xml.namespace.QName("", "PartyPref");
    private static final javax.xml.namespace.QName FINANCIALDATA$16 = 
        new javax.xml.namespace.QName("", "FinancialData");
    private static final javax.xml.namespace.QName OTHERFININST$18 = 
        new javax.xml.namespace.QName("", "OtherFinInst");
    private static final javax.xml.namespace.QName SERVICELEVEL$20 = 
        new javax.xml.namespace.QName("", "ServiceLevel");
    private static final javax.xml.namespace.QName PERSONDATA$22 = 
        new javax.xml.namespace.QName("", "PersonData");
    private static final javax.xml.namespace.QName BRANCHID$24 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName BRANCHCODE$26 = 
        new javax.xml.namespace.QName("", "BranchCode");
    private static final javax.xml.namespace.QName TARGET$28 = 
        new javax.xml.namespace.QName("", "Target");
    private static final javax.xml.namespace.QName PARTYSECTOR$30 = 
        new javax.xml.namespace.QName("", "PartySector");
    private static final javax.xml.namespace.QName PARTYINDUSTRY$32 = 
        new javax.xml.namespace.QName("", "PartyIndustry");
    private static final javax.xml.namespace.QName CHARGABLEACCTNUM$34 = 
        new javax.xml.namespace.QName("", "ChargableAcctNum");
    private static final javax.xml.namespace.QName RELATIONSHIPMGR$36 = 
        new javax.xml.namespace.QName("", "RelationshipMgr");
    private static final javax.xml.namespace.QName ORGPARTYDATA$38 = 
        new javax.xml.namespace.QName("", "OrgPartyData");
    private static final javax.xml.namespace.QName PARTYTYPE$40 = 
        new javax.xml.namespace.QName("", "PartyType");
    private static final javax.xml.namespace.QName TIFLAG$42 = 
        new javax.xml.namespace.QName("", "TIFlag");
    private static final javax.xml.namespace.QName FBCCIND$44 = 
        new javax.xml.namespace.QName("", "FBCCInd");
    private static final javax.xml.namespace.QName FBCCCREATIONIND$46 = 
        new javax.xml.namespace.QName("", "FBCCCreationInd");
    
    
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
    public com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            return target;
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
    public void xsetPartyIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
            }
            target.set(partyIdent);
        }
    }
    
    /**
     * Gets the "Mnemonic" element
     */
    public java.lang.String getMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MNEMONIC$2, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Mnemonic" element
     */
    public org.apache.xmlbeans.XmlString xgetMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MNEMONIC$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "Mnemonic" element
     */
    public boolean isSetMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MNEMONIC$2) != 0;
        }
    }
    
    /**
     * Sets the "Mnemonic" element
     */
    public void setMnemonic(java.lang.String mnemonic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MNEMONIC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MNEMONIC$2);
            }
            target.setStringValue(mnemonic);
        }
    }
    
    /**
     * Sets (as xml) the "Mnemonic" element
     */
    public void xsetMnemonic(org.apache.xmlbeans.XmlString mnemonic)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(MNEMONIC$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(MNEMONIC$2);
            }
            target.set(mnemonic);
        }
    }
    
    /**
     * Unsets the "Mnemonic" element
     */
    public void unsetMnemonic()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MNEMONIC$2, 0);
        }
    }
    
    /**
     * Gets the "OpMode" element
     */
    public java.lang.String getOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPMODE$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpMode" element
     */
    public org.apache.xmlbeans.XmlString xgetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OPMODE$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "OpMode" element
     */
    public boolean isSetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPMODE$4) != 0;
        }
    }
    
    /**
     * Sets the "OpMode" element
     */
    public void setOpMode(java.lang.String opMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPMODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPMODE$4);
            }
            target.setStringValue(opMode);
        }
    }
    
    /**
     * Sets (as xml) the "OpMode" element
     */
    public void xsetOpMode(org.apache.xmlbeans.XmlString opMode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OPMODE$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OPMODE$4);
            }
            target.set(opMode);
        }
    }
    
    /**
     * Unsets the "OpMode" element
     */
    public void unsetOpMode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPMODE$4, 0);
        }
    }
    
    /**
     * Gets the "OpeningDt" element
     */
    public java.util.Calendar getOpeningDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENINGDT$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "OpeningDt" element
     */
    public com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetOpeningDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(OPENINGDT$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "OpeningDt" element
     */
    public boolean isSetOpeningDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OPENINGDT$6) != 0;
        }
    }
    
    /**
     * Sets the "OpeningDt" element
     */
    public void setOpeningDt(java.util.Calendar openingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OPENINGDT$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OPENINGDT$6);
            }
            target.setCalendarValue(openingDt);
        }
    }
    
    /**
     * Sets (as xml) the "OpeningDt" element
     */
    public void xsetOpeningDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType openingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().find_element_user(OPENINGDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.simpletypes.DateType)get_store().add_element_user(OPENINGDT$6);
            }
            target.set(openingDt);
        }
    }
    
    /**
     * Unsets the "OpeningDt" element
     */
    public void unsetOpeningDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OPENINGDT$6, 0);
        }
    }
    
    /**
     * Gets the "PartyStatus" element
     */
    public java.lang.String getPartyStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSTATUS$8, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyStatus" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.PartyStatusEnumType xgetPartyStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PartyStatusEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PartyStatusEnumType)get_store().find_element_user(PARTYSTATUS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyStatus" element
     */
    public boolean isSetPartyStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYSTATUS$8) != 0;
        }
    }
    
    /**
     * Sets the "PartyStatus" element
     */
    public void setPartyStatus(java.lang.String partyStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSTATUS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYSTATUS$8);
            }
            target.setStringValue(partyStatus);
        }
    }
    
    /**
     * Sets (as xml) the "PartyStatus" element
     */
    public void xsetPartyStatus(com.cibeg.www.esb.common.v2_0.enums.PartyStatusEnumType partyStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PartyStatusEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PartyStatusEnumType)get_store().find_element_user(PARTYSTATUS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.PartyStatusEnumType)get_store().add_element_user(PARTYSTATUS$8);
            }
            target.set(partyStatus);
        }
    }
    
    /**
     * Unsets the "PartyStatus" element
     */
    public void unsetPartyStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYSTATUS$8, 0);
        }
    }
    
    /**
     * Gets the "BankruptcyInd" element
     */
    public boolean getBankruptcyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKRUPTCYIND$10, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankruptcyInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetBankruptcyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BANKRUPTCYIND$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankruptcyInd" element
     */
    public boolean isSetBankruptcyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKRUPTCYIND$10) != 0;
        }
    }
    
    /**
     * Sets the "BankruptcyInd" element
     */
    public void setBankruptcyInd(boolean bankruptcyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKRUPTCYIND$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKRUPTCYIND$10);
            }
            target.setBooleanValue(bankruptcyInd);
        }
    }
    
    /**
     * Sets (as xml) the "BankruptcyInd" element
     */
    public void xsetBankruptcyInd(org.apache.xmlbeans.XmlBoolean bankruptcyInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BANKRUPTCYIND$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(BANKRUPTCYIND$10);
            }
            target.set(bankruptcyInd);
        }
    }
    
    /**
     * Unsets the "BankruptcyInd" element
     */
    public void unsetBankruptcyInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKRUPTCYIND$10, 0);
        }
    }
    
    /**
     * Gets the "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType getLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTITY$12, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "LegalIdentity" element
     */
    public boolean isSetLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTITY$12) != 0;
        }
    }
    
    /**
     * Sets the "LegalIdentity" element
     */
    public void setLegalIdentity(com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType legalIdentity)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTITY$12, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTITY$12);
            }
            target.set(legalIdentity);
        }
    }
    
    /**
     * Appends and returns a new empty "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType addNewLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTITY$12);
            return target;
        }
    }
    
    /**
     * Unsets the "LegalIdentity" element
     */
    public void unsetLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTITY$12, 0);
        }
    }
    
    /**
     * Gets the "PartyPref" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType getPartyPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType)get_store().find_element_user(PARTYPREF$14, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyPref" element
     */
    public boolean isSetPartyPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYPREF$14) != 0;
        }
    }
    
    /**
     * Sets the "PartyPref" element
     */
    public void setPartyPref(com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType partyPref)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType)get_store().find_element_user(PARTYPREF$14, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType)get_store().add_element_user(PARTYPREF$14);
            }
            target.set(partyPref);
        }
    }
    
    /**
     * Appends and returns a new empty "PartyPref" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType addNewPartyPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PartyPrefType)get_store().add_element_user(PARTYPREF$14);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyPref" element
     */
    public void unsetPartyPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYPREF$14, 0);
        }
    }
    
    /**
     * Gets the "FinancialData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType getFinancialData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType)get_store().find_element_user(FINANCIALDATA$16, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FinancialData" element
     */
    public boolean isSetFinancialData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FINANCIALDATA$16) != 0;
        }
    }
    
    /**
     * Sets the "FinancialData" element
     */
    public void setFinancialData(com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType financialData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType)get_store().find_element_user(FINANCIALDATA$16, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType)get_store().add_element_user(FINANCIALDATA$16);
            }
            target.set(financialData);
        }
    }
    
    /**
     * Appends and returns a new empty "FinancialData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType addNewFinancialData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType)get_store().add_element_user(FINANCIALDATA$16);
            return target;
        }
    }
    
    /**
     * Unsets the "FinancialData" element
     */
    public void unsetFinancialData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FINANCIALDATA$16, 0);
        }
    }
    
    /**
     * Gets the "OtherFinInst" element
     */
    public java.lang.String getOtherFinInst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERFININST$18, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OtherFinInst" element
     */
    public org.apache.xmlbeans.XmlString xgetOtherFinInst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OTHERFININST$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "OtherFinInst" element
     */
    public boolean isSetOtherFinInst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHERFININST$18) != 0;
        }
    }
    
    /**
     * Sets the "OtherFinInst" element
     */
    public void setOtherFinInst(java.lang.String otherFinInst)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTHERFININST$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTHERFININST$18);
            }
            target.setStringValue(otherFinInst);
        }
    }
    
    /**
     * Sets (as xml) the "OtherFinInst" element
     */
    public void xsetOtherFinInst(org.apache.xmlbeans.XmlString otherFinInst)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(OTHERFININST$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(OTHERFININST$18);
            }
            target.set(otherFinInst);
        }
    }
    
    /**
     * Unsets the "OtherFinInst" element
     */
    public void unsetOtherFinInst()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHERFININST$18, 0);
        }
    }
    
    /**
     * Gets the "ServiceLevel" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType.Enum getServiceLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICELEVEL$20, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ServiceLevel" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType xgetServiceLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType)get_store().find_element_user(SERVICELEVEL$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "ServiceLevel" element
     */
    public boolean isSetServiceLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SERVICELEVEL$20) != 0;
        }
    }
    
    /**
     * Sets the "ServiceLevel" element
     */
    public void setServiceLevel(com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType.Enum serviceLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICELEVEL$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SERVICELEVEL$20);
            }
            target.setEnumValue(serviceLevel);
        }
    }
    
    /**
     * Sets (as xml) the "ServiceLevel" element
     */
    public void xsetServiceLevel(com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType serviceLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType)get_store().find_element_user(SERVICELEVEL$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.ServiceLevelEnumType)get_store().add_element_user(SERVICELEVEL$20);
            }
            target.set(serviceLevel);
        }
    }
    
    /**
     * Unsets the "ServiceLevel" element
     */
    public void unsetServiceLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SERVICELEVEL$20, 0);
        }
    }
    
    /**
     * Gets the "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType getPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType)get_store().find_element_user(PERSONDATA$22, 0);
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
            return get_store().count_elements(PERSONDATA$22) != 0;
        }
    }
    
    /**
     * Sets the "PersonData" element
     */
    public void setPersonData(com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType personData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType)get_store().find_element_user(PERSONDATA$22, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType)get_store().add_element_user(PERSONDATA$22);
            }
            target.set(personData);
        }
    }
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType addNewPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.PersonDataType)get_store().add_element_user(PERSONDATA$22);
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
            get_store().remove_element(PERSONDATA$22, 0);
        }
    }
    
    /**
     * Gets the "BranchId" element
     */
    public java.lang.String getBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$24, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHID$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchId" element
     */
    public boolean isSetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHID$24) != 0;
        }
    }
    
    /**
     * Sets the "BranchId" element
     */
    public void setBranchId(java.lang.String branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$24);
            }
            target.setStringValue(branchId);
        }
    }
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    public void xsetBranchId(org.apache.xmlbeans.XmlString branchId)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHID$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHID$24);
            }
            target.set(branchId);
        }
    }
    
    /**
     * Unsets the "BranchId" element
     */
    public void unsetBranchId()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHID$24, 0);
        }
    }
    
    /**
     * Gets the "BranchCode" element
     */
    public java.lang.String getBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BranchCode" element
     */
    public org.apache.xmlbeans.XmlString xgetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "BranchCode" element
     */
    public boolean isSetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BRANCHCODE$26) != 0;
        }
    }
    
    /**
     * Sets the "BranchCode" element
     */
    public void setBranchCode(java.lang.String branchCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHCODE$26);
            }
            target.setStringValue(branchCode);
        }
    }
    
    /**
     * Sets (as xml) the "BranchCode" element
     */
    public void xsetBranchCode(org.apache.xmlbeans.XmlString branchCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHCODE$26);
            }
            target.set(branchCode);
        }
    }
    
    /**
     * Unsets the "BranchCode" element
     */
    public void unsetBranchCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BRANCHCODE$26, 0);
        }
    }
    
    /**
     * Gets the "Target" element
     */
    public java.lang.String getTarget()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TARGET$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Target" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.TargetEnumType xgetTarget()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TargetEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TargetEnumType)get_store().find_element_user(TARGET$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "Target" element
     */
    public boolean isSetTarget()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TARGET$28) != 0;
        }
    }
    
    /**
     * Sets the "Target" element
     */
    public void setTarget(java.lang.String targetValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TARGET$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TARGET$28);
            }
            target.setStringValue(targetValue);
        }
    }
    
    /**
     * Sets (as xml) the "Target" element
     */
    public void xsetTarget(com.cibeg.www.esb.common.v2_0.enums.TargetEnumType targetValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.TargetEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.TargetEnumType)get_store().find_element_user(TARGET$28, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.TargetEnumType)get_store().add_element_user(TARGET$28);
            }
            target.set(targetValue);
        }
    }
    
    /**
     * Unsets the "Target" element
     */
    public void unsetTarget()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TARGET$28, 0);
        }
    }
    
    /**
     * Gets the "PartySector" element
     */
    public java.lang.String getPartySector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSECTOR$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartySector" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.PartySectorEnumType xgetPartySector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PartySectorEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PartySectorEnumType)get_store().find_element_user(PARTYSECTOR$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartySector" element
     */
    public boolean isSetPartySector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYSECTOR$30) != 0;
        }
    }
    
    /**
     * Sets the "PartySector" element
     */
    public void setPartySector(java.lang.String partySector)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSECTOR$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYSECTOR$30);
            }
            target.setStringValue(partySector);
        }
    }
    
    /**
     * Sets (as xml) the "PartySector" element
     */
    public void xsetPartySector(com.cibeg.www.esb.common.v2_0.enums.PartySectorEnumType partySector)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PartySectorEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PartySectorEnumType)get_store().find_element_user(PARTYSECTOR$30, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.PartySectorEnumType)get_store().add_element_user(PARTYSECTOR$30);
            }
            target.set(partySector);
        }
    }
    
    /**
     * Unsets the "PartySector" element
     */
    public void unsetPartySector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYSECTOR$30, 0);
        }
    }
    
    /**
     * Gets the "PartyIndustry" element
     */
    public java.lang.String getPartyIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYINDUSTRY$32, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyIndustry" element
     */
    public com.cibeg.www.esb.common.v2_0.enums.PartyIndustryEnumType xgetPartyIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PartyIndustryEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PartyIndustryEnumType)get_store().find_element_user(PARTYINDUSTRY$32, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyIndustry" element
     */
    public boolean isSetPartyIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYINDUSTRY$32) != 0;
        }
    }
    
    /**
     * Sets the "PartyIndustry" element
     */
    public void setPartyIndustry(java.lang.String partyIndustry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYINDUSTRY$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYINDUSTRY$32);
            }
            target.setStringValue(partyIndustry);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIndustry" element
     */
    public void xsetPartyIndustry(com.cibeg.www.esb.common.v2_0.enums.PartyIndustryEnumType partyIndustry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v2_0.enums.PartyIndustryEnumType target = null;
            target = (com.cibeg.www.esb.common.v2_0.enums.PartyIndustryEnumType)get_store().find_element_user(PARTYINDUSTRY$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v2_0.enums.PartyIndustryEnumType)get_store().add_element_user(PARTYINDUSTRY$32);
            }
            target.set(partyIndustry);
        }
    }
    
    /**
     * Unsets the "PartyIndustry" element
     */
    public void unsetPartyIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYINDUSTRY$32, 0);
        }
    }
    
    /**
     * Gets the "ChargableAcctNum" element
     */
    public java.lang.String getChargableAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGABLEACCTNUM$34, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChargableAcctNum" element
     */
    public org.apache.xmlbeans.XmlString xgetChargableAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGABLEACCTNUM$34, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChargableAcctNum" element
     */
    public boolean isSetChargableAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHARGABLEACCTNUM$34) != 0;
        }
    }
    
    /**
     * Sets the "ChargableAcctNum" element
     */
    public void setChargableAcctNum(java.lang.String chargableAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGABLEACCTNUM$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGABLEACCTNUM$34);
            }
            target.setStringValue(chargableAcctNum);
        }
    }
    
    /**
     * Sets (as xml) the "ChargableAcctNum" element
     */
    public void xsetChargableAcctNum(org.apache.xmlbeans.XmlString chargableAcctNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGABLEACCTNUM$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGABLEACCTNUM$34);
            }
            target.set(chargableAcctNum);
        }
    }
    
    /**
     * Unsets the "ChargableAcctNum" element
     */
    public void unsetChargableAcctNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHARGABLEACCTNUM$34, 0);
        }
    }
    
    /**
     * Gets the "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType getRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType)get_store().find_element_user(RELATIONSHIPMGR$36, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "RelationshipMgr" element
     */
    public boolean isSetRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RELATIONSHIPMGR$36) != 0;
        }
    }
    
    /**
     * Sets the "RelationshipMgr" element
     */
    public void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType relationshipMgr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType)get_store().find_element_user(RELATIONSHIPMGR$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType)get_store().add_element_user(RELATIONSHIPMGR$36);
            }
            target.set(relationshipMgr);
        }
    }
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType addNewRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.commontypes.RelationshipMgrType)get_store().add_element_user(RELATIONSHIPMGR$36);
            return target;
        }
    }
    
    /**
     * Unsets the "RelationshipMgr" element
     */
    public void unsetRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RELATIONSHIPMGR$36, 0);
        }
    }
    
    /**
     * Gets the "OrgPartyData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType getOrgPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType)get_store().find_element_user(ORGPARTYDATA$38, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "OrgPartyData" element
     */
    public boolean isSetOrgPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ORGPARTYDATA$38) != 0;
        }
    }
    
    /**
     * Sets the "OrgPartyData" element
     */
    public void setOrgPartyData(com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType orgPartyData)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType)get_store().find_element_user(ORGPARTYDATA$38, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType)get_store().add_element_user(ORGPARTYDATA$38);
            }
            target.set(orgPartyData);
        }
    }
    
    /**
     * Appends and returns a new empty "OrgPartyData" element
     */
    public com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType addNewOrgPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType)get_store().add_element_user(ORGPARTYDATA$38);
            return target;
        }
    }
    
    /**
     * Unsets the "OrgPartyData" element
     */
    public void unsetOrgPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ORGPARTYDATA$38, 0);
        }
    }
    
    /**
     * Gets the "PartyType" element
     */
    public java.lang.String getPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$40, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyType" element
     */
    public org.apache.xmlbeans.XmlString xgetPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYTYPE$40, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyType" element
     */
    public boolean isSetPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYTYPE$40) != 0;
        }
    }
    
    /**
     * Sets the "PartyType" element
     */
    public void setPartyType(java.lang.String partyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYTYPE$40);
            }
            target.setStringValue(partyType);
        }
    }
    
    /**
     * Sets (as xml) the "PartyType" element
     */
    public void xsetPartyType(org.apache.xmlbeans.XmlString partyType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYTYPE$40, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYTYPE$40);
            }
            target.set(partyType);
        }
    }
    
    /**
     * Unsets the "PartyType" element
     */
    public void unsetPartyType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYTYPE$40, 0);
        }
    }
    
    /**
     * Gets the "TIFlag" element
     */
    public java.lang.String getTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$42, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "TIFlag" element
     */
    public org.apache.xmlbeans.XmlString xgetTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$42, 0);
            return target;
        }
    }
    
    /**
     * True if has "TIFlag" element
     */
    public boolean isSetTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TIFLAG$42) != 0;
        }
    }
    
    /**
     * Sets the "TIFlag" element
     */
    public void setTIFlag(java.lang.String tiFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIFLAG$42);
            }
            target.setStringValue(tiFlag);
        }
    }
    
    /**
     * Sets (as xml) the "TIFlag" element
     */
    public void xsetTIFlag(org.apache.xmlbeans.XmlString tiFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$42, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TIFLAG$42);
            }
            target.set(tiFlag);
        }
    }
    
    /**
     * Unsets the "TIFlag" element
     */
    public void unsetTIFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TIFLAG$42, 0);
        }
    }
    
    /**
     * Gets the "FBCCInd" element
     */
    public java.lang.String getFBCCInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCIND$44, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FBCCInd" element
     */
    public org.apache.xmlbeans.XmlString xgetFBCCInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCIND$44, 0);
            return target;
        }
    }
    
    /**
     * True if has "FBCCInd" element
     */
    public boolean isSetFBCCInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FBCCIND$44) != 0;
        }
    }
    
    /**
     * Sets the "FBCCInd" element
     */
    public void setFBCCInd(java.lang.String fbccInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCIND$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FBCCIND$44);
            }
            target.setStringValue(fbccInd);
        }
    }
    
    /**
     * Sets (as xml) the "FBCCInd" element
     */
    public void xsetFBCCInd(org.apache.xmlbeans.XmlString fbccInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCIND$44, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FBCCIND$44);
            }
            target.set(fbccInd);
        }
    }
    
    /**
     * Unsets the "FBCCInd" element
     */
    public void unsetFBCCInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FBCCIND$44, 0);
        }
    }
    
    /**
     * Gets the "FBCCCreationInd" element
     */
    public java.lang.String getFBCCCreationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCCREATIONIND$46, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FBCCCreationInd" element
     */
    public org.apache.xmlbeans.XmlString xgetFBCCCreationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCCREATIONIND$46, 0);
            return target;
        }
    }
    
    /**
     * True if has "FBCCCreationInd" element
     */
    public boolean isSetFBCCCreationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FBCCCREATIONIND$46) != 0;
        }
    }
    
    /**
     * Sets the "FBCCCreationInd" element
     */
    public void setFBCCCreationInd(java.lang.String fbccCreationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCCREATIONIND$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FBCCCREATIONIND$46);
            }
            target.setStringValue(fbccCreationInd);
        }
    }
    
    /**
     * Sets (as xml) the "FBCCCreationInd" element
     */
    public void xsetFBCCCreationInd(org.apache.xmlbeans.XmlString fbccCreationInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCCREATIONIND$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FBCCCREATIONIND$46);
            }
            target.set(fbccCreationInd);
        }
    }
    
    /**
     * Unsets the "FBCCCreationInd" element
     */
    public void unsetFBCCCreationInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FBCCCREATIONIND$46, 0);
        }
    }
}
