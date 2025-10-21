/*
 * XML Type:  PartyInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party.impl;
/**
 * An XML PartyInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public class PartyInfoDetailsTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType
{
    private static final long serialVersionUID = 1L;
    
    public PartyInfoDetailsTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName PARTYIDENT$0 = 
        new javax.xml.namespace.QName("http://www.cibeg.com/esb/financial/objects/v7.0/commontypes", "PartyIdent");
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
    private static final javax.xml.namespace.QName PREFERREDCHANNEL$24 = 
        new javax.xml.namespace.QName("", "PreferredChannel");
    private static final javax.xml.namespace.QName POSTADDR$26 = 
        new javax.xml.namespace.QName("", "PostAddr");
    private static final javax.xml.namespace.QName BRANCHID$28 = 
        new javax.xml.namespace.QName("", "BranchId");
    private static final javax.xml.namespace.QName BRANCHCODE$30 = 
        new javax.xml.namespace.QName("", "BranchCode");
    private static final javax.xml.namespace.QName TARGET$32 = 
        new javax.xml.namespace.QName("", "Target");
    private static final javax.xml.namespace.QName PARTYSECTOR$34 = 
        new javax.xml.namespace.QName("", "PartySector");
    private static final javax.xml.namespace.QName PARTYINDUSTRY$36 = 
        new javax.xml.namespace.QName("", "PartyIndustry");
    private static final javax.xml.namespace.QName CHARGABLEACCTNUM$38 = 
        new javax.xml.namespace.QName("", "ChargableAcctNum");
    private static final javax.xml.namespace.QName RELATIONSHIPMGR$40 = 
        new javax.xml.namespace.QName("", "RelationshipMgr");
    private static final javax.xml.namespace.QName OTHERRELATIONSHIPMGR$42 = 
        new javax.xml.namespace.QName("", "OtherRelationshipMgr");
    private static final javax.xml.namespace.QName ORGPARTYDATA$44 = 
        new javax.xml.namespace.QName("", "OrgPartyData");
    private static final javax.xml.namespace.QName PARTYTYPE$46 = 
        new javax.xml.namespace.QName("", "PartyType");
    private static final javax.xml.namespace.QName TAXIDENT$48 = 
        new javax.xml.namespace.QName("", "TaxIdent");
    private static final javax.xml.namespace.QName SERVICEAGRREMENTIND$50 = 
        new javax.xml.namespace.QName("", "ServiceAgrrementInd");
    private static final javax.xml.namespace.QName OTPAGGREMENTIND$52 = 
        new javax.xml.namespace.QName("", "OTPAggrementInd");
    private static final javax.xml.namespace.QName RELATEDPARTY$54 = 
        new javax.xml.namespace.QName("", "RelatedParty");
    private static final javax.xml.namespace.QName TIFLAG$56 = 
        new javax.xml.namespace.QName("", "TIFlag");
    private static final javax.xml.namespace.QName FBCCIND$58 = 
        new javax.xml.namespace.QName("", "FBCCInd");
    private static final javax.xml.namespace.QName FBCCCREATIONIND$60 = 
        new javax.xml.namespace.QName("", "FBCCCreationInd");
    private static final javax.xml.namespace.QName COMPANYLETTERCHK$62 = 
        new javax.xml.namespace.QName("", "CompanyLetterChk");
    private static final javax.xml.namespace.QName COMPLIANCEAPPROVALIND$64 = 
        new javax.xml.namespace.QName("", "ComplianceApprovalInd");
    private static final javax.xml.namespace.QName NEGATIVELISTCHK$66 = 
        new javax.xml.namespace.QName("", "NegativeListChk");
    private static final javax.xml.namespace.QName SPECIALNATUREACCIND$68 = 
        new javax.xml.namespace.QName("", "SpecialNatureAccInd");
    private static final javax.xml.namespace.QName OCCUPATIONALSTAT$70 = 
        new javax.xml.namespace.QName("", "OccupationalStat");
    private static final javax.xml.namespace.QName LOANIND$72 = 
        new javax.xml.namespace.QName("", "LoanInd");
    private static final javax.xml.namespace.QName REFERENCELIST$74 = 
        new javax.xml.namespace.QName("", "ReferenceList");
    private static final javax.xml.namespace.QName PARTYSEGMENT$76 = 
        new javax.xml.namespace.QName("", "PartySegment");
    private static final javax.xml.namespace.QName PARTYMIDASIDENT$78 = 
        new javax.xml.namespace.QName("", "PartyMIDASIdent");
    private static final javax.xml.namespace.QName RETAILPARTYGROUP$80 = 
        new javax.xml.namespace.QName("", "RetailPartyGroup");
    private static final javax.xml.namespace.QName JOINPARTYINFODETAILS$82 = 
        new javax.xml.namespace.QName("", "JoinPartyInfoDetails");
    private static final javax.xml.namespace.QName SIGNATORY$84 = 
        new javax.xml.namespace.QName("", "Signatory");
    private static final javax.xml.namespace.QName DEPENDENTNUM$86 = 
        new javax.xml.namespace.QName("", "DependentNum");
    private static final javax.xml.namespace.QName PARTYINTEREST$88 = 
        new javax.xml.namespace.QName("", "PartyInterest");
    private static final javax.xml.namespace.QName PARTYFURTHERDETAILS$90 = 
        new javax.xml.namespace.QName("", "PartyFurtherDetails");
    private static final javax.xml.namespace.QName PASTTIMES$92 = 
        new javax.xml.namespace.QName("", "PastTimes");
    private static final javax.xml.namespace.QName KYCDOCINFO$94 = 
        new javax.xml.namespace.QName("", "KYCDocInfo");
    private static final javax.xml.namespace.QName ISSUECHEQIND$96 = 
        new javax.xml.namespace.QName("", "IssueCheqInd");
    private static final javax.xml.namespace.QName VISIBILITYINFO$98 = 
        new javax.xml.namespace.QName("", "VisibilityInfo");
    private static final javax.xml.namespace.QName VISIBILITYFORMERTYPE$100 = 
        new javax.xml.namespace.QName("", "VisibilityFormerType");
    private static final javax.xml.namespace.QName UPDATECRMIND$102 = 
        new javax.xml.namespace.QName("", "UpdateCRMInd");
    private static final javax.xml.namespace.QName PARENTID$104 = 
        new javax.xml.namespace.QName("", "ParentID");
    private static final javax.xml.namespace.QName SWIFTID$106 = 
        new javax.xml.namespace.QName("", "SwiftID");
    private static final javax.xml.namespace.QName BANKFLAG$108 = 
        new javax.xml.namespace.QName("", "BankFlag");
    private static final javax.xml.namespace.QName ALTNO$110 = 
        new javax.xml.namespace.QName("", "AltNo");
    private static final javax.xml.namespace.QName CODEWORDS$112 = 
        new javax.xml.namespace.QName("", "CodeWords");
    private static final javax.xml.namespace.QName CHILDGENDER$114 = 
        new javax.xml.namespace.QName("", "ChildGender");
    private static final javax.xml.namespace.QName CHILDTITLE$116 = 
        new javax.xml.namespace.QName("", "ChildTitle");
    private static final javax.xml.namespace.QName FTGROUP$118 = 
        new javax.xml.namespace.QName("", "FTGroup");
    private static final javax.xml.namespace.QName PARTYLIABILITY$120 = 
        new javax.xml.namespace.QName("", "PartyLiability");
    private static final javax.xml.namespace.QName CUSTPRPS$122 = 
        new javax.xml.namespace.QName("", "CustPrps");
    private static final javax.xml.namespace.QName FATCASTATUS$124 = 
        new javax.xml.namespace.QName("", "FatcaStatus");
    private static final javax.xml.namespace.QName USSTO$126 = 
        new javax.xml.namespace.QName("", "USSTO");
    private static final javax.xml.namespace.QName INCCOUNTRY$128 = 
        new javax.xml.namespace.QName("", "IncCountry");
    private static final javax.xml.namespace.QName DBANAME$130 = 
        new javax.xml.namespace.QName("", "DBAName");
    private static final javax.xml.namespace.QName ENTITYTYPE$132 = 
        new javax.xml.namespace.QName("", "EntityType");
    private static final javax.xml.namespace.QName PARTYREMARKS$134 = 
        new javax.xml.namespace.QName("", "PartyRemarks");
    private static final javax.xml.namespace.QName PARTYOPENDT$136 = 
        new javax.xml.namespace.QName("", "PartyOpenDt");
    private static final javax.xml.namespace.QName BLINDILLITERATEIND$138 = 
        new javax.xml.namespace.QName("", "BlindIlliterateInd");
    private static final javax.xml.namespace.QName PARTYRATING$140 = 
        new javax.xml.namespace.QName("", "PartyRating");
    private static final javax.xml.namespace.QName CBEREF$142 = 
        new javax.xml.namespace.QName("", "CBERef");
    private static final javax.xml.namespace.QName PARTYTRNLIMIT$144 = 
        new javax.xml.namespace.QName("", "PartyTrnLimit");
    private static final javax.xml.namespace.QName ACCTTRNLIMIT$146 = 
        new javax.xml.namespace.QName("", "AcctTrnLimit");
    private static final javax.xml.namespace.QName MAILADDR$148 = 
        new javax.xml.namespace.QName("", "MailAddr");
    private static final javax.xml.namespace.QName RESIDENCEINFO$150 = 
        new javax.xml.namespace.QName("", "ResidenceInfo");
    private static final javax.xml.namespace.QName PARENTIND$152 = 
        new javax.xml.namespace.QName("", "ParentInd");
    private static final javax.xml.namespace.QName GREENCARDIND$154 = 
        new javax.xml.namespace.QName("", "GreenCardInd");
    private static final javax.xml.namespace.QName FATCAPARTYINFO$156 = 
        new javax.xml.namespace.QName("", "FatcaPartyInfo");
    private static final javax.xml.namespace.QName PARTYPOAFATCAINFO$158 = 
        new javax.xml.namespace.QName("", "PartyPOAFatcaInfo");
    private static final javax.xml.namespace.QName STAFFRELATION$160 = 
        new javax.xml.namespace.QName("", "StaffRelation");
    private static final javax.xml.namespace.QName REVERSERELATIONCODE$162 = 
        new javax.xml.namespace.QName("", "ReverseRelationCode");
    private static final javax.xml.namespace.QName CRINFO$164 = 
        new javax.xml.namespace.QName("", "CRInfo");
    private static final javax.xml.namespace.QName INSURANCEMEMO1$166 = 
        new javax.xml.namespace.QName("", "InsuranceMemo1");
    private static final javax.xml.namespace.QName INSURANCEMEMO2$168 = 
        new javax.xml.namespace.QName("", "InsuranceMemo2");
    private static final javax.xml.namespace.QName SIGNPARTNERIND$170 = 
        new javax.xml.namespace.QName("", "SignPartnerInd");
    private static final javax.xml.namespace.QName CIBRISKLEVEL$172 = 
        new javax.xml.namespace.QName("", "CIBRiskLevel");
    private static final javax.xml.namespace.QName POLITICALEXPOSED$174 = 
        new javax.xml.namespace.QName("", "PoliticalExposed");
    private static final javax.xml.namespace.QName SUBSCRIPTIONINFO$176 = 
        new javax.xml.namespace.QName("", "SubscriptionInfo");
    private static final javax.xml.namespace.QName COMPLEXOWNERSHIP$178 = 
        new javax.xml.namespace.QName("", "ComplexOwnership");
    private static final javax.xml.namespace.QName CORPORATEPARTYINFO$180 = 
        new javax.xml.namespace.QName("", "CorporatePartyInfo");
    private static final javax.xml.namespace.QName ACTION$182 = 
        new javax.xml.namespace.QName("", "Action");
    private static final javax.xml.namespace.QName CONTROLS$184 = 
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetPartyIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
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
    public void xsetPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type partyIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().find_element_user(PARTYIDENT$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type)get_store().add_element_user(PARTYIDENT$0);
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
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetOpeningDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(OPENINGDT$6, 0);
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
    public void xsetOpeningDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType openingDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(OPENINGDT$6, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(OPENINGDT$6);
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
    public com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType xgetPartyStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType)get_store().find_element_user(PARTYSTATUS$8, 0);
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
    public void xsetPartyStatus(com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType partyStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType)get_store().find_element_user(PARTYSTATUS$8, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType)get_store().add_element_user(PARTYSTATUS$8);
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
     * Gets array of all "LegalIdentity" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType[] getLegalIdentityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(LEGALIDENTITY$12, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType getLegalIdentityArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().find_element_user(LEGALIDENTITY$12, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "LegalIdentity" element
     */
    public int sizeOfLegalIdentityArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LEGALIDENTITY$12);
        }
    }
    
    /**
     * Sets array of all "LegalIdentity" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setLegalIdentityArray(com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType[] legalIdentityArray)
    {
        check_orphaned();
        arraySetterHelper(legalIdentityArray, LEGALIDENTITY$12);
    }
    
    /**
     * Sets ith "LegalIdentity" element
     */
    public void setLegalIdentityArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType legalIdentity)
    {
        generatedSetterHelperImpl(legalIdentity, LEGALIDENTITY$12, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType insertNewLegalIdentity(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().insert_element_user(LEGALIDENTITY$12, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalIdentity" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType addNewLegalIdentity()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType)get_store().add_element_user(LEGALIDENTITY$12);
            return target;
        }
    }
    
    /**
     * Removes the ith "LegalIdentity" element
     */
    public void removeLegalIdentity(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LEGALIDENTITY$12, i);
        }
    }
    
    /**
     * Gets the "PartyPref" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType getPartyPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType)get_store().find_element_user(PARTYPREF$14, 0);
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
    public void setPartyPref(com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType partyPref)
    {
        generatedSetterHelperImpl(partyPref, PARTYPREF$14, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyPref" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType addNewPartyPref()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType)get_store().add_element_user(PARTYPREF$14);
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
    public com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType getFinancialData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType)get_store().find_element_user(FINANCIALDATA$16, 0);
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
    public void setFinancialData(com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType financialData)
    {
        generatedSetterHelperImpl(financialData, FINANCIALDATA$16, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FinancialData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType addNewFinancialData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType)get_store().add_element_user(FINANCIALDATA$16);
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
    public com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType.Enum getServiceLevel()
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
            return (com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "ServiceLevel" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType xgetServiceLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType)get_store().find_element_user(SERVICELEVEL$20, 0);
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
    public void setServiceLevel(com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType.Enum serviceLevel)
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
    public void xsetServiceLevel(com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType serviceLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType)get_store().find_element_user(SERVICELEVEL$20, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType)get_store().add_element_user(SERVICELEVEL$20);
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
    public com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType getPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType)get_store().find_element_user(PERSONDATA$22, 0);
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
    public void setPersonData(com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType personData)
    {
        generatedSetterHelperImpl(personData, PERSONDATA$22, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType addNewPersonData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType)get_store().add_element_user(PERSONDATA$22);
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
     * Gets array of all "PreferredChannel" elements
     */
    public java.lang.String[] getPreferredChannelArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PREFERREDCHANNEL$24, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PreferredChannel" element
     */
    public java.lang.String getPreferredChannelArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERREDCHANNEL$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PreferredChannel" elements
     */
    public com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType[] xgetPreferredChannelArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PREFERREDCHANNEL$24, targetList);
            com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType[] result = new com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PreferredChannel" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType xgetPreferredChannelArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType)get_store().find_element_user(PREFERREDCHANNEL$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PreferredChannel" element
     */
    public int sizeOfPreferredChannelArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PREFERREDCHANNEL$24);
        }
    }
    
    /**
     * Sets array of all "PreferredChannel" element
     */
    public void setPreferredChannelArray(java.lang.String[] preferredChannelArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(preferredChannelArray, PREFERREDCHANNEL$24);
        }
    }
    
    /**
     * Sets ith "PreferredChannel" element
     */
    public void setPreferredChannelArray(int i, java.lang.String preferredChannel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PREFERREDCHANNEL$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(preferredChannel);
        }
    }
    
    /**
     * Sets (as xml) array of all "PreferredChannel" element
     */
    public void xsetPreferredChannelArray(com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType[]preferredChannelArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(preferredChannelArray, PREFERREDCHANNEL$24);
        }
    }
    
    /**
     * Sets (as xml) ith "PreferredChannel" element
     */
    public void xsetPreferredChannelArray(int i, com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType preferredChannel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType)get_store().find_element_user(PREFERREDCHANNEL$24, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(preferredChannel);
        }
    }
    
    /**
     * Inserts the value as the ith "PreferredChannel" element
     */
    public void insertPreferredChannel(int i, java.lang.String preferredChannel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PREFERREDCHANNEL$24, i);
            target.setStringValue(preferredChannel);
        }
    }
    
    /**
     * Appends the value as the last "PreferredChannel" element
     */
    public void addPreferredChannel(java.lang.String preferredChannel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PREFERREDCHANNEL$24);
            target.setStringValue(preferredChannel);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PreferredChannel" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType insertNewPreferredChannel(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType)get_store().insert_element_user(PREFERREDCHANNEL$24, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PreferredChannel" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType addNewPreferredChannel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType)get_store().add_element_user(PREFERREDCHANNEL$24);
            return target;
        }
    }
    
    /**
     * Removes the ith "PreferredChannel" element
     */
    public void removePreferredChannel(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PREFERREDCHANNEL$24, i);
        }
    }
    
    /**
     * Gets the "PostAddr" element
     */
    public java.lang.String getPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTADDR$26, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PostAddr" element
     */
    public org.apache.xmlbeans.XmlString xgetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSTADDR$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "PostAddr" element
     */
    public boolean isSetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POSTADDR$26) != 0;
        }
    }
    
    /**
     * Sets the "PostAddr" element
     */
    public void setPostAddr(java.lang.String postAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POSTADDR$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POSTADDR$26);
            }
            target.setStringValue(postAddr);
        }
    }
    
    /**
     * Sets (as xml) the "PostAddr" element
     */
    public void xsetPostAddr(org.apache.xmlbeans.XmlString postAddr)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POSTADDR$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(POSTADDR$26);
            }
            target.set(postAddr);
        }
    }
    
    /**
     * Unsets the "PostAddr" element
     */
    public void unsetPostAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POSTADDR$26, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$28, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHID$28, 0);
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
            return get_store().count_elements(BRANCHID$28) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHID$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHID$28);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHID$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHID$28);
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
            get_store().remove_element(BRANCHID$28, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$30, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$30, 0);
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
            return get_store().count_elements(BRANCHCODE$30) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BRANCHCODE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BRANCHCODE$30);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(BRANCHCODE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(BRANCHCODE$30);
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
            get_store().remove_element(BRANCHCODE$30, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TARGET$32, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.TargetEnumType xgetTarget()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TargetEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TargetEnumType)get_store().find_element_user(TARGET$32, 0);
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
            return get_store().count_elements(TARGET$32) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TARGET$32, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TARGET$32);
            }
            target.setStringValue(targetValue);
        }
    }
    
    /**
     * Sets (as xml) the "Target" element
     */
    public void xsetTarget(com.cibeg.www.esb.common.v7_0.enums.TargetEnumType targetValue)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.TargetEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.TargetEnumType)get_store().find_element_user(TARGET$32, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.TargetEnumType)get_store().add_element_user(TARGET$32);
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
            get_store().remove_element(TARGET$32, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSECTOR$34, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType xgetPartySector()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType)get_store().find_element_user(PARTYSECTOR$34, 0);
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
            return get_store().count_elements(PARTYSECTOR$34) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYSECTOR$34, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYSECTOR$34);
            }
            target.setStringValue(partySector);
        }
    }
    
    /**
     * Sets (as xml) the "PartySector" element
     */
    public void xsetPartySector(com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType partySector)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType)get_store().find_element_user(PARTYSECTOR$34, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType)get_store().add_element_user(PARTYSECTOR$34);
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
            get_store().remove_element(PARTYSECTOR$34, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYINDUSTRY$36, 0);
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
    public com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType xgetPartyIndustry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType)get_store().find_element_user(PARTYINDUSTRY$36, 0);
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
            return get_store().count_elements(PARTYINDUSTRY$36) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYINDUSTRY$36, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYINDUSTRY$36);
            }
            target.setStringValue(partyIndustry);
        }
    }
    
    /**
     * Sets (as xml) the "PartyIndustry" element
     */
    public void xsetPartyIndustry(com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType partyIndustry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType)get_store().find_element_user(PARTYINDUSTRY$36, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType)get_store().add_element_user(PARTYINDUSTRY$36);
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
            get_store().remove_element(PARTYINDUSTRY$36, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGABLEACCTNUM$38, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGABLEACCTNUM$38, 0);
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
            return get_store().count_elements(CHARGABLEACCTNUM$38) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHARGABLEACCTNUM$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHARGABLEACCTNUM$38);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CHARGABLEACCTNUM$38, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CHARGABLEACCTNUM$38);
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
            get_store().remove_element(CHARGABLEACCTNUM$38, 0);
        }
    }
    
    /**
     * Gets the "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType getRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType)get_store().find_element_user(RELATIONSHIPMGR$40, 0);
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
            return get_store().count_elements(RELATIONSHIPMGR$40) != 0;
        }
    }
    
    /**
     * Sets the "RelationshipMgr" element
     */
    public void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType relationshipMgr)
    {
        generatedSetterHelperImpl(relationshipMgr, RELATIONSHIPMGR$40, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType addNewRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType)get_store().add_element_user(RELATIONSHIPMGR$40);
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
            get_store().remove_element(RELATIONSHIPMGR$40, 0);
        }
    }
    
    /**
     * Gets array of all "OtherRelationshipMgr" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType[] getOtherRelationshipMgrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(OTHERRELATIONSHIPMGR$42, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType[] result = new com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "OtherRelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType getOtherRelationshipMgrArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType)get_store().find_element_user(OTHERRELATIONSHIPMGR$42, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "OtherRelationshipMgr" element
     */
    public int sizeOfOtherRelationshipMgrArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTHERRELATIONSHIPMGR$42);
        }
    }
    
    /**
     * Sets array of all "OtherRelationshipMgr" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setOtherRelationshipMgrArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType[] otherRelationshipMgrArray)
    {
        check_orphaned();
        arraySetterHelper(otherRelationshipMgrArray, OTHERRELATIONSHIPMGR$42);
    }
    
    /**
     * Sets ith "OtherRelationshipMgr" element
     */
    public void setOtherRelationshipMgrArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType otherRelationshipMgr)
    {
        generatedSetterHelperImpl(otherRelationshipMgr, OTHERRELATIONSHIPMGR$42, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OtherRelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType insertNewOtherRelationshipMgr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType)get_store().insert_element_user(OTHERRELATIONSHIPMGR$42, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OtherRelationshipMgr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType addNewOtherRelationshipMgr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType)get_store().add_element_user(OTHERRELATIONSHIPMGR$42);
            return target;
        }
    }
    
    /**
     * Removes the ith "OtherRelationshipMgr" element
     */
    public void removeOtherRelationshipMgr(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTHERRELATIONSHIPMGR$42, i);
        }
    }
    
    /**
     * Gets the "OrgPartyData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType getOrgPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType)get_store().find_element_user(ORGPARTYDATA$44, 0);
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
            return get_store().count_elements(ORGPARTYDATA$44) != 0;
        }
    }
    
    /**
     * Sets the "OrgPartyData" element
     */
    public void setOrgPartyData(com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType orgPartyData)
    {
        generatedSetterHelperImpl(orgPartyData, ORGPARTYDATA$44, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "OrgPartyData" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType addNewOrgPartyData()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType)get_store().add_element_user(ORGPARTYDATA$44);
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
            get_store().remove_element(ORGPARTYDATA$44, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$46, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYTYPE$46, 0);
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
            return get_store().count_elements(PARTYTYPE$46) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYTYPE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYTYPE$46);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(PARTYTYPE$46, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(PARTYTYPE$46);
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
            get_store().remove_element(PARTYTYPE$46, 0);
        }
    }
    
    /**
     * Gets array of all "TaxIdent" elements
     */
    public java.lang.String[] getTaxIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TAXIDENT$48, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "TaxIdent" element
     */
    public java.lang.String getTaxIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENT$48, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "TaxIdent" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[] xgetTaxIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(TAXIDENT$48, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "TaxIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetTaxIdentArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(TAXIDENT$48, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "TaxIdent" element
     */
    public int sizeOfTaxIdentArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(TAXIDENT$48);
        }
    }
    
    /**
     * Sets array of all "TaxIdent" element
     */
    public void setTaxIdentArray(java.lang.String[] taxIdentArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(taxIdentArray, TAXIDENT$48);
        }
    }
    
    /**
     * Sets ith "TaxIdent" element
     */
    public void setTaxIdentArray(int i, java.lang.String taxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TAXIDENT$48, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(taxIdent);
        }
    }
    
    /**
     * Sets (as xml) array of all "TaxIdent" element
     */
    public void xsetTaxIdentArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[]taxIdentArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(taxIdentArray, TAXIDENT$48);
        }
    }
    
    /**
     * Sets (as xml) ith "TaxIdent" element
     */
    public void xsetTaxIdentArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type taxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(TAXIDENT$48, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(taxIdent);
        }
    }
    
    /**
     * Inserts the value as the ith "TaxIdent" element
     */
    public void insertTaxIdent(int i, java.lang.String taxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(TAXIDENT$48, i);
            target.setStringValue(taxIdent);
        }
    }
    
    /**
     * Appends the value as the last "TaxIdent" element
     */
    public void addTaxIdent(java.lang.String taxIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TAXIDENT$48);
            target.setStringValue(taxIdent);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TaxIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type insertNewTaxIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().insert_element_user(TAXIDENT$48, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TaxIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type addNewTaxIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().add_element_user(TAXIDENT$48);
            return target;
        }
    }
    
    /**
     * Removes the ith "TaxIdent" element
     */
    public void removeTaxIdent(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(TAXIDENT$48, i);
        }
    }
    
    /**
     * Gets the "ServiceAgrrementInd" element
     */
    public boolean getServiceAgrrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICEAGRREMENTIND$50, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ServiceAgrrementInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetServiceAgrrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SERVICEAGRREMENTIND$50, 0);
            return target;
        }
    }
    
    /**
     * True if has "ServiceAgrrementInd" element
     */
    public boolean isSetServiceAgrrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SERVICEAGRREMENTIND$50) != 0;
        }
    }
    
    /**
     * Sets the "ServiceAgrrementInd" element
     */
    public void setServiceAgrrementInd(boolean serviceAgrrementInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SERVICEAGRREMENTIND$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SERVICEAGRREMENTIND$50);
            }
            target.setBooleanValue(serviceAgrrementInd);
        }
    }
    
    /**
     * Sets (as xml) the "ServiceAgrrementInd" element
     */
    public void xsetServiceAgrrementInd(org.apache.xmlbeans.XmlBoolean serviceAgrrementInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SERVICEAGRREMENTIND$50, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SERVICEAGRREMENTIND$50);
            }
            target.set(serviceAgrrementInd);
        }
    }
    
    /**
     * Unsets the "ServiceAgrrementInd" element
     */
    public void unsetServiceAgrrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SERVICEAGRREMENTIND$50, 0);
        }
    }
    
    /**
     * Gets the "OTPAggrementInd" element
     */
    public boolean getOTPAggrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTPAGGREMENTIND$52, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "OTPAggrementInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetOTPAggrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(OTPAGGREMENTIND$52, 0);
            return target;
        }
    }
    
    /**
     * True if has "OTPAggrementInd" element
     */
    public boolean isSetOTPAggrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OTPAGGREMENTIND$52) != 0;
        }
    }
    
    /**
     * Sets the "OTPAggrementInd" element
     */
    public void setOTPAggrementInd(boolean otpAggrementInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OTPAGGREMENTIND$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OTPAGGREMENTIND$52);
            }
            target.setBooleanValue(otpAggrementInd);
        }
    }
    
    /**
     * Sets (as xml) the "OTPAggrementInd" element
     */
    public void xsetOTPAggrementInd(org.apache.xmlbeans.XmlBoolean otpAggrementInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(OTPAGGREMENTIND$52, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(OTPAGGREMENTIND$52);
            }
            target.set(otpAggrementInd);
        }
    }
    
    /**
     * Unsets the "OTPAggrementInd" element
     */
    public void unsetOTPAggrementInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OTPAGGREMENTIND$52, 0);
        }
    }
    
    /**
     * Gets array of all "RelatedParty" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType[] getRelatedPartyArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RELATEDPARTY$54, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "RelatedParty" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType getRelatedPartyArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType)get_store().find_element_user(RELATEDPARTY$54, i);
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
            return get_store().count_elements(RELATEDPARTY$54);
        }
    }
    
    /**
     * Sets array of all "RelatedParty" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setRelatedPartyArray(com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType[] relatedPartyArray)
    {
        check_orphaned();
        arraySetterHelper(relatedPartyArray, RELATEDPARTY$54);
    }
    
    /**
     * Sets ith "RelatedParty" element
     */
    public void setRelatedPartyArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType relatedParty)
    {
        generatedSetterHelperImpl(relatedParty, RELATEDPARTY$54, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedParty" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType insertNewRelatedParty(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType)get_store().insert_element_user(RELATEDPARTY$54, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedParty" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType addNewRelatedParty()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType)get_store().add_element_user(RELATEDPARTY$54);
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
            get_store().remove_element(RELATEDPARTY$54, i);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$56, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$56, 0);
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
            return get_store().count_elements(TIFLAG$56) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(TIFLAG$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(TIFLAG$56);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(TIFLAG$56, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(TIFLAG$56);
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
            get_store().remove_element(TIFLAG$56, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCIND$58, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCIND$58, 0);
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
            return get_store().count_elements(FBCCIND$58) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCIND$58, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FBCCIND$58);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCIND$58, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FBCCIND$58);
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
            get_store().remove_element(FBCCIND$58, 0);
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCCREATIONIND$60, 0);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCCREATIONIND$60, 0);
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
            return get_store().count_elements(FBCCCREATIONIND$60) != 0;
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
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FBCCCREATIONIND$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FBCCCREATIONIND$60);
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
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FBCCCREATIONIND$60, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FBCCCREATIONIND$60);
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
            get_store().remove_element(FBCCCREATIONIND$60, 0);
        }
    }
    
    /**
     * Gets the "CompanyLetterChk" element
     */
    public boolean getCompanyLetterChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYLETTERCHK$62, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "CompanyLetterChk" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetCompanyLetterChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPANYLETTERCHK$62, 0);
            return target;
        }
    }
    
    /**
     * True if has "CompanyLetterChk" element
     */
    public boolean isSetCompanyLetterChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPANYLETTERCHK$62) != 0;
        }
    }
    
    /**
     * Sets the "CompanyLetterChk" element
     */
    public void setCompanyLetterChk(boolean companyLetterChk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPANYLETTERCHK$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPANYLETTERCHK$62);
            }
            target.setBooleanValue(companyLetterChk);
        }
    }
    
    /**
     * Sets (as xml) the "CompanyLetterChk" element
     */
    public void xsetCompanyLetterChk(org.apache.xmlbeans.XmlBoolean companyLetterChk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPANYLETTERCHK$62, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(COMPANYLETTERCHK$62);
            }
            target.set(companyLetterChk);
        }
    }
    
    /**
     * Unsets the "CompanyLetterChk" element
     */
    public void unsetCompanyLetterChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPANYLETTERCHK$62, 0);
        }
    }
    
    /**
     * Gets the "ComplianceApprovalInd" element
     */
    public boolean getComplianceApprovalInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLIANCEAPPROVALIND$64, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "ComplianceApprovalInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetComplianceApprovalInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPLIANCEAPPROVALIND$64, 0);
            return target;
        }
    }
    
    /**
     * True if has "ComplianceApprovalInd" element
     */
    public boolean isSetComplianceApprovalInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPLIANCEAPPROVALIND$64) != 0;
        }
    }
    
    /**
     * Sets the "ComplianceApprovalInd" element
     */
    public void setComplianceApprovalInd(boolean complianceApprovalInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLIANCEAPPROVALIND$64, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPLIANCEAPPROVALIND$64);
            }
            target.setBooleanValue(complianceApprovalInd);
        }
    }
    
    /**
     * Sets (as xml) the "ComplianceApprovalInd" element
     */
    public void xsetComplianceApprovalInd(org.apache.xmlbeans.XmlBoolean complianceApprovalInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(COMPLIANCEAPPROVALIND$64, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(COMPLIANCEAPPROVALIND$64);
            }
            target.set(complianceApprovalInd);
        }
    }
    
    /**
     * Unsets the "ComplianceApprovalInd" element
     */
    public void unsetComplianceApprovalInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPLIANCEAPPROVALIND$64, 0);
        }
    }
    
    /**
     * Gets the "NegativeListChk" element
     */
    public boolean getNegativeListChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEGATIVELISTCHK$66, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "NegativeListChk" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetNegativeListChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEGATIVELISTCHK$66, 0);
            return target;
        }
    }
    
    /**
     * True if has "NegativeListChk" element
     */
    public boolean isSetNegativeListChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEGATIVELISTCHK$66) != 0;
        }
    }
    
    /**
     * Sets the "NegativeListChk" element
     */
    public void setNegativeListChk(boolean negativeListChk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEGATIVELISTCHK$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEGATIVELISTCHK$66);
            }
            target.setBooleanValue(negativeListChk);
        }
    }
    
    /**
     * Sets (as xml) the "NegativeListChk" element
     */
    public void xsetNegativeListChk(org.apache.xmlbeans.XmlBoolean negativeListChk)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(NEGATIVELISTCHK$66, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(NEGATIVELISTCHK$66);
            }
            target.set(negativeListChk);
        }
    }
    
    /**
     * Unsets the "NegativeListChk" element
     */
    public void unsetNegativeListChk()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEGATIVELISTCHK$66, 0);
        }
    }
    
    /**
     * Gets the "SpecialNatureAccInd" element
     */
    public boolean getSpecialNatureAccInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALNATUREACCIND$68, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SpecialNatureAccInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSpecialNatureAccInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SPECIALNATUREACCIND$68, 0);
            return target;
        }
    }
    
    /**
     * True if has "SpecialNatureAccInd" element
     */
    public boolean isSetSpecialNatureAccInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPECIALNATUREACCIND$68) != 0;
        }
    }
    
    /**
     * Sets the "SpecialNatureAccInd" element
     */
    public void setSpecialNatureAccInd(boolean specialNatureAccInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPECIALNATUREACCIND$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SPECIALNATUREACCIND$68);
            }
            target.setBooleanValue(specialNatureAccInd);
        }
    }
    
    /**
     * Sets (as xml) the "SpecialNatureAccInd" element
     */
    public void xsetSpecialNatureAccInd(org.apache.xmlbeans.XmlBoolean specialNatureAccInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SPECIALNATUREACCIND$68, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SPECIALNATUREACCIND$68);
            }
            target.set(specialNatureAccInd);
        }
    }
    
    /**
     * Unsets the "SpecialNatureAccInd" element
     */
    public void unsetSpecialNatureAccInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPECIALNATUREACCIND$68, 0);
        }
    }
    
    /**
     * Gets the "OccupationalStat" element
     */
    public java.lang.String getOccupationalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATIONALSTAT$70, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "OccupationalStat" element
     */
    public com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType xgetOccupationalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType)get_store().find_element_user(OCCUPATIONALSTAT$70, 0);
            return target;
        }
    }
    
    /**
     * True if has "OccupationalStat" element
     */
    public boolean isSetOccupationalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(OCCUPATIONALSTAT$70) != 0;
        }
    }
    
    /**
     * Sets the "OccupationalStat" element
     */
    public void setOccupationalStat(java.lang.String occupationalStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(OCCUPATIONALSTAT$70, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(OCCUPATIONALSTAT$70);
            }
            target.setStringValue(occupationalStat);
        }
    }
    
    /**
     * Sets (as xml) the "OccupationalStat" element
     */
    public void xsetOccupationalStat(com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType occupationalStat)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType target = null;
            target = (com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType)get_store().find_element_user(OCCUPATIONALSTAT$70, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType)get_store().add_element_user(OCCUPATIONALSTAT$70);
            }
            target.set(occupationalStat);
        }
    }
    
    /**
     * Unsets the "OccupationalStat" element
     */
    public void unsetOccupationalStat()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(OCCUPATIONALSTAT$70, 0);
        }
    }
    
    /**
     * Gets the "LoanInd" element
     */
    public boolean getLoanInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANIND$72, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "LoanInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetLoanInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LOANIND$72, 0);
            return target;
        }
    }
    
    /**
     * True if has "LoanInd" element
     */
    public boolean isSetLoanInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOANIND$72) != 0;
        }
    }
    
    /**
     * Sets the "LoanInd" element
     */
    public void setLoanInd(boolean loanInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOANIND$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOANIND$72);
            }
            target.setBooleanValue(loanInd);
        }
    }
    
    /**
     * Sets (as xml) the "LoanInd" element
     */
    public void xsetLoanInd(org.apache.xmlbeans.XmlBoolean loanInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(LOANIND$72, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(LOANIND$72);
            }
            target.set(loanInd);
        }
    }
    
    /**
     * Unsets the "LoanInd" element
     */
    public void unsetLoanInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOANIND$72, 0);
        }
    }
    
    /**
     * Gets the "ReferenceList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType getReferenceList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType)get_store().find_element_user(REFERENCELIST$74, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "ReferenceList" element
     */
    public boolean isSetReferenceList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REFERENCELIST$74) != 0;
        }
    }
    
    /**
     * Sets the "ReferenceList" element
     */
    public void setReferenceList(com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType referenceList)
    {
        generatedSetterHelperImpl(referenceList, REFERENCELIST$74, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "ReferenceList" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType addNewReferenceList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType)get_store().add_element_user(REFERENCELIST$74);
            return target;
        }
    }
    
    /**
     * Unsets the "ReferenceList" element
     */
    public void unsetReferenceList()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REFERENCELIST$74, 0);
        }
    }
    
    /**
     * Gets the "PartySegment" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType getPartySegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType)get_store().find_element_user(PARTYSEGMENT$76, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartySegment" element
     */
    public boolean isSetPartySegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYSEGMENT$76) != 0;
        }
    }
    
    /**
     * Sets the "PartySegment" element
     */
    public void setPartySegment(com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType partySegment)
    {
        generatedSetterHelperImpl(partySegment, PARTYSEGMENT$76, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartySegment" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType addNewPartySegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType)get_store().add_element_user(PARTYSEGMENT$76);
            return target;
        }
    }
    
    /**
     * Unsets the "PartySegment" element
     */
    public void unsetPartySegment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYSEGMENT$76, 0);
        }
    }
    
    /**
     * Gets the "PartyMIDASIdent" element
     */
    public java.lang.String getPartyMIDASIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYMIDASIDENT$78, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyMIDASIdent" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetPartyMIDASIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(PARTYMIDASIDENT$78, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyMIDASIdent" element
     */
    public boolean isSetPartyMIDASIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYMIDASIDENT$78) != 0;
        }
    }
    
    /**
     * Sets the "PartyMIDASIdent" element
     */
    public void setPartyMIDASIdent(java.lang.String partyMIDASIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYMIDASIDENT$78, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYMIDASIDENT$78);
            }
            target.setStringValue(partyMIDASIdent);
        }
    }
    
    /**
     * Sets (as xml) the "PartyMIDASIdent" element
     */
    public void xsetPartyMIDASIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type partyMIDASIdent)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(PARTYMIDASIDENT$78, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(PARTYMIDASIDENT$78);
            }
            target.set(partyMIDASIdent);
        }
    }
    
    /**
     * Unsets the "PartyMIDASIdent" element
     */
    public void unsetPartyMIDASIdent()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYMIDASIDENT$78, 0);
        }
    }
    
    /**
     * Gets the "RetailPartyGroup" element
     */
    public java.lang.String getRetailPartyGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETAILPARTYGROUP$80, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "RetailPartyGroup" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type xgetRetailPartyGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type)get_store().find_element_user(RETAILPARTYGROUP$80, 0);
            return target;
        }
    }
    
    /**
     * True if has "RetailPartyGroup" element
     */
    public boolean isSetRetailPartyGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RETAILPARTYGROUP$80) != 0;
        }
    }
    
    /**
     * Sets the "RetailPartyGroup" element
     */
    public void setRetailPartyGroup(java.lang.String retailPartyGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RETAILPARTYGROUP$80, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RETAILPARTYGROUP$80);
            }
            target.setStringValue(retailPartyGroup);
        }
    }
    
    /**
     * Sets (as xml) the "RetailPartyGroup" element
     */
    public void xsetRetailPartyGroup(com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type retailPartyGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type)get_store().find_element_user(RETAILPARTYGROUP$80, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type)get_store().add_element_user(RETAILPARTYGROUP$80);
            }
            target.set(retailPartyGroup);
        }
    }
    
    /**
     * Unsets the "RetailPartyGroup" element
     */
    public void unsetRetailPartyGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RETAILPARTYGROUP$80, 0);
        }
    }
    
    /**
     * Gets array of all "JoinPartyInfoDetails" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType[] getJoinPartyInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(JOINPARTYINFODETAILS$82, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "JoinPartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType getJoinPartyInfoDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType)get_store().find_element_user(JOINPARTYINFODETAILS$82, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "JoinPartyInfoDetails" element
     */
    public int sizeOfJoinPartyInfoDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(JOINPARTYINFODETAILS$82);
        }
    }
    
    /**
     * Sets array of all "JoinPartyInfoDetails" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setJoinPartyInfoDetailsArray(com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType[] joinPartyInfoDetailsArray)
    {
        check_orphaned();
        arraySetterHelper(joinPartyInfoDetailsArray, JOINPARTYINFODETAILS$82);
    }
    
    /**
     * Sets ith "JoinPartyInfoDetails" element
     */
    public void setJoinPartyInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType joinPartyInfoDetails)
    {
        generatedSetterHelperImpl(joinPartyInfoDetails, JOINPARTYINFODETAILS$82, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "JoinPartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType insertNewJoinPartyInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType)get_store().insert_element_user(JOINPARTYINFODETAILS$82, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "JoinPartyInfoDetails" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType addNewJoinPartyInfoDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType)get_store().add_element_user(JOINPARTYINFODETAILS$82);
            return target;
        }
    }
    
    /**
     * Removes the ith "JoinPartyInfoDetails" element
     */
    public void removeJoinPartyInfoDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(JOINPARTYINFODETAILS$82, i);
        }
    }
    
    /**
     * Gets array of all "Signatory" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType[] getSignatoryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SIGNATORY$84, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "Signatory" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType getSignatoryArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType)get_store().find_element_user(SIGNATORY$84, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "Signatory" element
     */
    public int sizeOfSignatoryArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SIGNATORY$84);
        }
    }
    
    /**
     * Sets array of all "Signatory" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setSignatoryArray(com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType[] signatoryArray)
    {
        check_orphaned();
        arraySetterHelper(signatoryArray, SIGNATORY$84);
    }
    
    /**
     * Sets ith "Signatory" element
     */
    public void setSignatoryArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType signatory)
    {
        generatedSetterHelperImpl(signatory, SIGNATORY$84, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Signatory" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType insertNewSignatory(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType)get_store().insert_element_user(SIGNATORY$84, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Signatory" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType addNewSignatory()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType)get_store().add_element_user(SIGNATORY$84);
            return target;
        }
    }
    
    /**
     * Removes the ith "Signatory" element
     */
    public void removeSignatory(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SIGNATORY$84, i);
        }
    }
    
    /**
     * Gets the "DependentNum" element
     */
    public java.lang.String getDependentNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPENDENTNUM$86, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DependentNum" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetDependentNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(DEPENDENTNUM$86, 0);
            return target;
        }
    }
    
    /**
     * True if has "DependentNum" element
     */
    public boolean isSetDependentNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DEPENDENTNUM$86) != 0;
        }
    }
    
    /**
     * Sets the "DependentNum" element
     */
    public void setDependentNum(java.lang.String dependentNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DEPENDENTNUM$86, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DEPENDENTNUM$86);
            }
            target.setStringValue(dependentNum);
        }
    }
    
    /**
     * Sets (as xml) the "DependentNum" element
     */
    public void xsetDependentNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type dependentNum)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(DEPENDENTNUM$86, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(DEPENDENTNUM$86);
            }
            target.set(dependentNum);
        }
    }
    
    /**
     * Unsets the "DependentNum" element
     */
    public void unsetDependentNum()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DEPENDENTNUM$86, 0);
        }
    }
    
    /**
     * Gets array of all "PartyInterest" elements
     */
    public java.lang.String[] getPartyInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYINTEREST$88, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PartyInterest" element
     */
    public java.lang.String getPartyInterestArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYINTEREST$88, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PartyInterest" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetPartyInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYINTEREST$88, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PartyInterest" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPartyInterestArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PARTYINTEREST$88, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartyInterest" element
     */
    public int sizeOfPartyInterestArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYINTEREST$88);
        }
    }
    
    /**
     * Sets array of all "PartyInterest" element
     */
    public void setPartyInterestArray(java.lang.String[] partyInterestArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyInterestArray, PARTYINTEREST$88);
        }
    }
    
    /**
     * Sets ith "PartyInterest" element
     */
    public void setPartyInterestArray(int i, java.lang.String partyInterest)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYINTEREST$88, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(partyInterest);
        }
    }
    
    /**
     * Sets (as xml) array of all "PartyInterest" element
     */
    public void xsetPartyInterestArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]partyInterestArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyInterestArray, PARTYINTEREST$88);
        }
    }
    
    /**
     * Sets (as xml) ith "PartyInterest" element
     */
    public void xsetPartyInterestArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type partyInterest)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PARTYINTEREST$88, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(partyInterest);
        }
    }
    
    /**
     * Inserts the value as the ith "PartyInterest" element
     */
    public void insertPartyInterest(int i, java.lang.String partyInterest)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PARTYINTEREST$88, i);
            target.setStringValue(partyInterest);
        }
    }
    
    /**
     * Appends the value as the last "PartyInterest" element
     */
    public void addPartyInterest(java.lang.String partyInterest)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYINTEREST$88);
            target.setStringValue(partyInterest);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyInterest" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewPartyInterest(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(PARTYINTEREST$88, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyInterest" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewPartyInterest()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(PARTYINTEREST$88);
            return target;
        }
    }
    
    /**
     * Removes the ith "PartyInterest" element
     */
    public void removePartyInterest(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYINTEREST$88, i);
        }
    }
    
    /**
     * Gets array of all "PartyFurtherDetails" elements
     */
    public java.lang.String[] getPartyFurtherDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYFURTHERDETAILS$90, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PartyFurtherDetails" element
     */
    public java.lang.String getPartyFurtherDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFURTHERDETAILS$90, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PartyFurtherDetails" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetPartyFurtherDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYFURTHERDETAILS$90, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PartyFurtherDetails" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPartyFurtherDetailsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PARTYFURTHERDETAILS$90, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartyFurtherDetails" element
     */
    public int sizeOfPartyFurtherDetailsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYFURTHERDETAILS$90);
        }
    }
    
    /**
     * Sets array of all "PartyFurtherDetails" element
     */
    public void setPartyFurtherDetailsArray(java.lang.String[] partyFurtherDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyFurtherDetailsArray, PARTYFURTHERDETAILS$90);
        }
    }
    
    /**
     * Sets ith "PartyFurtherDetails" element
     */
    public void setPartyFurtherDetailsArray(int i, java.lang.String partyFurtherDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYFURTHERDETAILS$90, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(partyFurtherDetails);
        }
    }
    
    /**
     * Sets (as xml) array of all "PartyFurtherDetails" element
     */
    public void xsetPartyFurtherDetailsArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]partyFurtherDetailsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyFurtherDetailsArray, PARTYFURTHERDETAILS$90);
        }
    }
    
    /**
     * Sets (as xml) ith "PartyFurtherDetails" element
     */
    public void xsetPartyFurtherDetailsArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type partyFurtherDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PARTYFURTHERDETAILS$90, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(partyFurtherDetails);
        }
    }
    
    /**
     * Inserts the value as the ith "PartyFurtherDetails" element
     */
    public void insertPartyFurtherDetails(int i, java.lang.String partyFurtherDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PARTYFURTHERDETAILS$90, i);
            target.setStringValue(partyFurtherDetails);
        }
    }
    
    /**
     * Appends the value as the last "PartyFurtherDetails" element
     */
    public void addPartyFurtherDetails(java.lang.String partyFurtherDetails)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYFURTHERDETAILS$90);
            target.setStringValue(partyFurtherDetails);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyFurtherDetails" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewPartyFurtherDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(PARTYFURTHERDETAILS$90, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyFurtherDetails" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewPartyFurtherDetails()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(PARTYFURTHERDETAILS$90);
            return target;
        }
    }
    
    /**
     * Removes the ith "PartyFurtherDetails" element
     */
    public void removePartyFurtherDetails(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYFURTHERDETAILS$90, i);
        }
    }
    
    /**
     * Gets array of all "PastTimes" elements
     */
    public java.lang.String[] getPastTimesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PASTTIMES$92, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PastTimes" element
     */
    public java.lang.String getPastTimesArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASTTIMES$92, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PastTimes" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetPastTimesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PASTTIMES$92, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PastTimes" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPastTimesArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PASTTIMES$92, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PastTimes" element
     */
    public int sizeOfPastTimesArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PASTTIMES$92);
        }
    }
    
    /**
     * Sets array of all "PastTimes" element
     */
    public void setPastTimesArray(java.lang.String[] pastTimesArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pastTimesArray, PASTTIMES$92);
        }
    }
    
    /**
     * Sets ith "PastTimes" element
     */
    public void setPastTimesArray(int i, java.lang.String pastTimes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PASTTIMES$92, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(pastTimes);
        }
    }
    
    /**
     * Sets (as xml) array of all "PastTimes" element
     */
    public void xsetPastTimesArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[]pastTimesArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(pastTimesArray, PASTTIMES$92);
        }
    }
    
    /**
     * Sets (as xml) ith "PastTimes" element
     */
    public void xsetPastTimesArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type pastTimes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(PASTTIMES$92, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(pastTimes);
        }
    }
    
    /**
     * Inserts the value as the ith "PastTimes" element
     */
    public void insertPastTimes(int i, java.lang.String pastTimes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PASTTIMES$92, i);
            target.setStringValue(pastTimes);
        }
    }
    
    /**
     * Appends the value as the last "PastTimes" element
     */
    public void addPastTimes(java.lang.String pastTimes)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PASTTIMES$92);
            target.setStringValue(pastTimes);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PastTimes" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewPastTimes(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().insert_element_user(PASTTIMES$92, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PastTimes" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewPastTimes()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(PASTTIMES$92);
            return target;
        }
    }
    
    /**
     * Removes the ith "PastTimes" element
     */
    public void removePastTimes(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PASTTIMES$92, i);
        }
    }
    
    /**
     * Gets the "KYCDocInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType getKYCDocInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType)get_store().find_element_user(KYCDOCINFO$94, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "KYCDocInfo" element
     */
    public boolean isSetKYCDocInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(KYCDOCINFO$94) != 0;
        }
    }
    
    /**
     * Sets the "KYCDocInfo" element
     */
    public void setKYCDocInfo(com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType kycDocInfo)
    {
        generatedSetterHelperImpl(kycDocInfo, KYCDOCINFO$94, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "KYCDocInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType addNewKYCDocInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType)get_store().add_element_user(KYCDOCINFO$94);
            return target;
        }
    }
    
    /**
     * Unsets the "KYCDocInfo" element
     */
    public void unsetKYCDocInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(KYCDOCINFO$94, 0);
        }
    }
    
    /**
     * Gets the "IssueCheqInd" element
     */
    public boolean getIssueCheqInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUECHEQIND$96, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "IssueCheqInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetIssueCheqInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSUECHEQIND$96, 0);
            return target;
        }
    }
    
    /**
     * True if has "IssueCheqInd" element
     */
    public boolean isSetIssueCheqInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ISSUECHEQIND$96) != 0;
        }
    }
    
    /**
     * Sets the "IssueCheqInd" element
     */
    public void setIssueCheqInd(boolean issueCheqInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ISSUECHEQIND$96, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ISSUECHEQIND$96);
            }
            target.setBooleanValue(issueCheqInd);
        }
    }
    
    /**
     * Sets (as xml) the "IssueCheqInd" element
     */
    public void xsetIssueCheqInd(org.apache.xmlbeans.XmlBoolean issueCheqInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(ISSUECHEQIND$96, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(ISSUECHEQIND$96);
            }
            target.set(issueCheqInd);
        }
    }
    
    /**
     * Unsets the "IssueCheqInd" element
     */
    public void unsetIssueCheqInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ISSUECHEQIND$96, 0);
        }
    }
    
    /**
     * Gets array of all "VisibilityInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType[] getVisibilityInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(VISIBILITYINFO$98, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "VisibilityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType getVisibilityInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType)get_store().find_element_user(VISIBILITYINFO$98, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "VisibilityInfo" element
     */
    public int sizeOfVisibilityInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VISIBILITYINFO$98);
        }
    }
    
    /**
     * Sets array of all "VisibilityInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setVisibilityInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType[] visibilityInfoArray)
    {
        check_orphaned();
        arraySetterHelper(visibilityInfoArray, VISIBILITYINFO$98);
    }
    
    /**
     * Sets ith "VisibilityInfo" element
     */
    public void setVisibilityInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType visibilityInfo)
    {
        generatedSetterHelperImpl(visibilityInfo, VISIBILITYINFO$98, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "VisibilityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType insertNewVisibilityInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType)get_store().insert_element_user(VISIBILITYINFO$98, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "VisibilityInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType addNewVisibilityInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType)get_store().add_element_user(VISIBILITYINFO$98);
            return target;
        }
    }
    
    /**
     * Removes the ith "VisibilityInfo" element
     */
    public void removeVisibilityInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VISIBILITYINFO$98, i);
        }
    }
    
    /**
     * Gets array of all "VisibilityFormerType" elements
     */
    public java.lang.String[] getVisibilityFormerTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(VISIBILITYFORMERTYPE$100, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "VisibilityFormerType" element
     */
    public java.lang.String getVisibilityFormerTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VISIBILITYFORMERTYPE$100, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "VisibilityFormerType" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] xgetVisibilityFormerTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(VISIBILITYFORMERTYPE$100, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "VisibilityFormerType" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetVisibilityFormerTypeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(VISIBILITYFORMERTYPE$100, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "VisibilityFormerType" element
     */
    public int sizeOfVisibilityFormerTypeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(VISIBILITYFORMERTYPE$100);
        }
    }
    
    /**
     * Sets array of all "VisibilityFormerType" element
     */
    public void setVisibilityFormerTypeArray(java.lang.String[] visibilityFormerTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(visibilityFormerTypeArray, VISIBILITYFORMERTYPE$100);
        }
    }
    
    /**
     * Sets ith "VisibilityFormerType" element
     */
    public void setVisibilityFormerTypeArray(int i, java.lang.String visibilityFormerType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(VISIBILITYFORMERTYPE$100, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(visibilityFormerType);
        }
    }
    
    /**
     * Sets (as xml) array of all "VisibilityFormerType" element
     */
    public void xsetVisibilityFormerTypeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[]visibilityFormerTypeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(visibilityFormerTypeArray, VISIBILITYFORMERTYPE$100);
        }
    }
    
    /**
     * Sets (as xml) ith "VisibilityFormerType" element
     */
    public void xsetVisibilityFormerTypeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type visibilityFormerType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(VISIBILITYFORMERTYPE$100, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(visibilityFormerType);
        }
    }
    
    /**
     * Inserts the value as the ith "VisibilityFormerType" element
     */
    public void insertVisibilityFormerType(int i, java.lang.String visibilityFormerType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(VISIBILITYFORMERTYPE$100, i);
            target.setStringValue(visibilityFormerType);
        }
    }
    
    /**
     * Appends the value as the last "VisibilityFormerType" element
     */
    public void addVisibilityFormerType(java.lang.String visibilityFormerType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(VISIBILITYFORMERTYPE$100);
            target.setStringValue(visibilityFormerType);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "VisibilityFormerType" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type insertNewVisibilityFormerType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().insert_element_user(VISIBILITYFORMERTYPE$100, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "VisibilityFormerType" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type addNewVisibilityFormerType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(VISIBILITYFORMERTYPE$100);
            return target;
        }
    }
    
    /**
     * Removes the ith "VisibilityFormerType" element
     */
    public void removeVisibilityFormerType(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(VISIBILITYFORMERTYPE$100, i);
        }
    }
    
    /**
     * Gets the "UpdateCRMInd" element
     */
    public boolean getUpdateCRMInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UPDATECRMIND$102, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "UpdateCRMInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetUpdateCRMInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(UPDATECRMIND$102, 0);
            return target;
        }
    }
    
    /**
     * True if has "UpdateCRMInd" element
     */
    public boolean isSetUpdateCRMInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(UPDATECRMIND$102) != 0;
        }
    }
    
    /**
     * Sets the "UpdateCRMInd" element
     */
    public void setUpdateCRMInd(boolean updateCRMInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(UPDATECRMIND$102, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(UPDATECRMIND$102);
            }
            target.setBooleanValue(updateCRMInd);
        }
    }
    
    /**
     * Sets (as xml) the "UpdateCRMInd" element
     */
    public void xsetUpdateCRMInd(org.apache.xmlbeans.XmlBoolean updateCRMInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(UPDATECRMIND$102, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(UPDATECRMIND$102);
            }
            target.set(updateCRMInd);
        }
    }
    
    /**
     * Unsets the "UpdateCRMInd" element
     */
    public void unsetUpdateCRMInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(UPDATECRMIND$102, 0);
        }
    }
    
    /**
     * Gets the "ParentID" element
     */
    public java.lang.String getParentID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTID$104, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ParentID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetParentID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(PARENTID$104, 0);
            return target;
        }
    }
    
    /**
     * True if has "ParentID" element
     */
    public boolean isSetParentID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARENTID$104) != 0;
        }
    }
    
    /**
     * Sets the "ParentID" element
     */
    public void setParentID(java.lang.String parentID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTID$104, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARENTID$104);
            }
            target.setStringValue(parentID);
        }
    }
    
    /**
     * Sets (as xml) the "ParentID" element
     */
    public void xsetParentID(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type parentID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(PARENTID$104, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(PARENTID$104);
            }
            target.set(parentID);
        }
    }
    
    /**
     * Unsets the "ParentID" element
     */
    public void unsetParentID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARENTID$104, 0);
        }
    }
    
    /**
     * Gets the "SwiftID" element
     */
    public java.lang.String getSwiftID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTID$106, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SwiftID" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetSwiftID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(SWIFTID$106, 0);
            return target;
        }
    }
    
    /**
     * True if has "SwiftID" element
     */
    public boolean isSetSwiftID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SWIFTID$106) != 0;
        }
    }
    
    /**
     * Sets the "SwiftID" element
     */
    public void setSwiftID(java.lang.String swiftID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SWIFTID$106, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SWIFTID$106);
            }
            target.setStringValue(swiftID);
        }
    }
    
    /**
     * Sets (as xml) the "SwiftID" element
     */
    public void xsetSwiftID(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type swiftID)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(SWIFTID$106, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().add_element_user(SWIFTID$106);
            }
            target.set(swiftID);
        }
    }
    
    /**
     * Unsets the "SwiftID" element
     */
    public void unsetSwiftID()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SWIFTID$106, 0);
        }
    }
    
    /**
     * Gets the "BankFlag" element
     */
    public boolean getBankFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKFLAG$108, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "BankFlag" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetBankFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BANKFLAG$108, 0);
            return target;
        }
    }
    
    /**
     * True if has "BankFlag" element
     */
    public boolean isSetBankFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BANKFLAG$108) != 0;
        }
    }
    
    /**
     * Sets the "BankFlag" element
     */
    public void setBankFlag(boolean bankFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BANKFLAG$108, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BANKFLAG$108);
            }
            target.setBooleanValue(bankFlag);
        }
    }
    
    /**
     * Sets (as xml) the "BankFlag" element
     */
    public void xsetBankFlag(org.apache.xmlbeans.XmlBoolean bankFlag)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(BANKFLAG$108, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(BANKFLAG$108);
            }
            target.set(bankFlag);
        }
    }
    
    /**
     * Unsets the "BankFlag" element
     */
    public void unsetBankFlag()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BANKFLAG$108, 0);
        }
    }
    
    /**
     * Gets the "AltNo" element
     */
    public java.lang.String getAltNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTNO$110, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "AltNo" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetAltNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(ALTNO$110, 0);
            return target;
        }
    }
    
    /**
     * True if has "AltNo" element
     */
    public boolean isSetAltNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ALTNO$110) != 0;
        }
    }
    
    /**
     * Sets the "AltNo" element
     */
    public void setAltNo(java.lang.String altNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ALTNO$110, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ALTNO$110);
            }
            target.setStringValue(altNo);
        }
    }
    
    /**
     * Sets (as xml) the "AltNo" element
     */
    public void xsetAltNo(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type altNo)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().find_element_user(ALTNO$110, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type)get_store().add_element_user(ALTNO$110);
            }
            target.set(altNo);
        }
    }
    
    /**
     * Unsets the "AltNo" element
     */
    public void unsetAltNo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ALTNO$110, 0);
        }
    }
    
    /**
     * Gets array of all "CodeWords" elements
     */
    public java.lang.String[] getCodeWordsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CODEWORDS$112, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "CodeWords" element
     */
    public java.lang.String getCodeWordsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CODEWORDS$112, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "CodeWords" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] xgetCodeWordsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(CODEWORDS$112, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "CodeWords" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCodeWordsArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CODEWORDS$112, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "CodeWords" element
     */
    public int sizeOfCodeWordsArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CODEWORDS$112);
        }
    }
    
    /**
     * Sets array of all "CodeWords" element
     */
    public void setCodeWordsArray(java.lang.String[] codeWordsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(codeWordsArray, CODEWORDS$112);
        }
    }
    
    /**
     * Sets ith "CodeWords" element
     */
    public void setCodeWordsArray(int i, java.lang.String codeWords)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CODEWORDS$112, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(codeWords);
        }
    }
    
    /**
     * Sets (as xml) array of all "CodeWords" element
     */
    public void xsetCodeWordsArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[]codeWordsArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(codeWordsArray, CODEWORDS$112);
        }
    }
    
    /**
     * Sets (as xml) ith "CodeWords" element
     */
    public void xsetCodeWordsArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type codeWords)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CODEWORDS$112, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(codeWords);
        }
    }
    
    /**
     * Inserts the value as the ith "CodeWords" element
     */
    public void insertCodeWords(int i, java.lang.String codeWords)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(CODEWORDS$112, i);
            target.setStringValue(codeWords);
        }
    }
    
    /**
     * Appends the value as the last "CodeWords" element
     */
    public void addCodeWords(java.lang.String codeWords)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CODEWORDS$112);
            target.setStringValue(codeWords);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CodeWords" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type insertNewCodeWords(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().insert_element_user(CODEWORDS$112, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CodeWords" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type addNewCodeWords()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(CODEWORDS$112);
            return target;
        }
    }
    
    /**
     * Removes the ith "CodeWords" element
     */
    public void removeCodeWords(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CODEWORDS$112, i);
        }
    }
    
    /**
     * Gets the "ChildGender" element
     */
    public java.lang.String getChildGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHILDGENDER$114, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChildGender" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetChildGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(CHILDGENDER$114, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChildGender" element
     */
    public boolean isSetChildGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHILDGENDER$114) != 0;
        }
    }
    
    /**
     * Sets the "ChildGender" element
     */
    public void setChildGender(java.lang.String childGender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHILDGENDER$114, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHILDGENDER$114);
            }
            target.setStringValue(childGender);
        }
    }
    
    /**
     * Sets (as xml) the "ChildGender" element
     */
    public void xsetChildGender(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type childGender)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().find_element_user(CHILDGENDER$114, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type)get_store().add_element_user(CHILDGENDER$114);
            }
            target.set(childGender);
        }
    }
    
    /**
     * Unsets the "ChildGender" element
     */
    public void unsetChildGender()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHILDGENDER$114, 0);
        }
    }
    
    /**
     * Gets the "ChildTitle" element
     */
    public java.lang.String getChildTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHILDTITLE$116, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ChildTitle" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetChildTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(CHILDTITLE$116, 0);
            return target;
        }
    }
    
    /**
     * True if has "ChildTitle" element
     */
    public boolean isSetChildTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CHILDTITLE$116) != 0;
        }
    }
    
    /**
     * Sets the "ChildTitle" element
     */
    public void setChildTitle(java.lang.String childTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CHILDTITLE$116, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CHILDTITLE$116);
            }
            target.setStringValue(childTitle);
        }
    }
    
    /**
     * Sets (as xml) the "ChildTitle" element
     */
    public void xsetChildTitle(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type childTitle)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().find_element_user(CHILDTITLE$116, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type)get_store().add_element_user(CHILDTITLE$116);
            }
            target.set(childTitle);
        }
    }
    
    /**
     * Unsets the "ChildTitle" element
     */
    public void unsetChildTitle()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CHILDTITLE$116, 0);
        }
    }
    
    /**
     * Gets the "FTGroup" element
     */
    public java.lang.String getFTGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FTGROUP$118, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FTGroup" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetFTGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(FTGROUP$118, 0);
            return target;
        }
    }
    
    /**
     * True if has "FTGroup" element
     */
    public boolean isSetFTGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FTGROUP$118) != 0;
        }
    }
    
    /**
     * Sets the "FTGroup" element
     */
    public void setFTGroup(java.lang.String ftGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FTGROUP$118, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FTGROUP$118);
            }
            target.setStringValue(ftGroup);
        }
    }
    
    /**
     * Sets (as xml) the "FTGroup" element
     */
    public void xsetFTGroup(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type ftGroup)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(FTGROUP$118, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(FTGROUP$118);
            }
            target.set(ftGroup);
        }
    }
    
    /**
     * Unsets the "FTGroup" element
     */
    public void unsetFTGroup()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FTGROUP$118, 0);
        }
    }
    
    /**
     * Gets the "PartyLiability" element
     */
    public java.lang.String getPartyLiability()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYLIABILITY$120, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyLiability" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetPartyLiability()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(PARTYLIABILITY$120, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyLiability" element
     */
    public boolean isSetPartyLiability()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYLIABILITY$120) != 0;
        }
    }
    
    /**
     * Sets the "PartyLiability" element
     */
    public void setPartyLiability(java.lang.String partyLiability)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYLIABILITY$120, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYLIABILITY$120);
            }
            target.setStringValue(partyLiability);
        }
    }
    
    /**
     * Sets (as xml) the "PartyLiability" element
     */
    public void xsetPartyLiability(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type partyLiability)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(PARTYLIABILITY$120, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(PARTYLIABILITY$120);
            }
            target.set(partyLiability);
        }
    }
    
    /**
     * Unsets the "PartyLiability" element
     */
    public void unsetPartyLiability()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYLIABILITY$120, 0);
        }
    }
    
    /**
     * Gets the "CustPrps" element
     */
    public java.lang.String getCustPrps()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTPRPS$122, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CustPrps" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCustPrps()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CUSTPRPS$122, 0);
            return target;
        }
    }
    
    /**
     * True if has "CustPrps" element
     */
    public boolean isSetCustPrps()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CUSTPRPS$122) != 0;
        }
    }
    
    /**
     * Sets the "CustPrps" element
     */
    public void setCustPrps(java.lang.String custPrps)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CUSTPRPS$122, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CUSTPRPS$122);
            }
            target.setStringValue(custPrps);
        }
    }
    
    /**
     * Sets (as xml) the "CustPrps" element
     */
    public void xsetCustPrps(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type custPrps)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(CUSTPRPS$122, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(CUSTPRPS$122);
            }
            target.set(custPrps);
        }
    }
    
    /**
     * Unsets the "CustPrps" element
     */
    public void unsetCustPrps()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CUSTPRPS$122, 0);
        }
    }
    
    /**
     * Gets array of all "FatcaStatus" elements
     */
    public java.lang.String[] getFatcaStatusArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FATCASTATUS$124, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "FatcaStatus" element
     */
    public java.lang.String getFatcaStatusArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FATCASTATUS$124, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "FatcaStatus" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type[] xgetFatcaStatusArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(FATCASTATUS$124, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "FatcaStatus" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type xgetFatcaStatusArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().find_element_user(FATCASTATUS$124, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "FatcaStatus" element
     */
    public int sizeOfFatcaStatusArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FATCASTATUS$124);
        }
    }
    
    /**
     * Sets array of all "FatcaStatus" element
     */
    public void setFatcaStatusArray(java.lang.String[] fatcaStatusArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fatcaStatusArray, FATCASTATUS$124);
        }
    }
    
    /**
     * Sets ith "FatcaStatus" element
     */
    public void setFatcaStatusArray(int i, java.lang.String fatcaStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FATCASTATUS$124, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fatcaStatus);
        }
    }
    
    /**
     * Sets (as xml) array of all "FatcaStatus" element
     */
    public void xsetFatcaStatusArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type[]fatcaStatusArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(fatcaStatusArray, FATCASTATUS$124);
        }
    }
    
    /**
     * Sets (as xml) ith "FatcaStatus" element
     */
    public void xsetFatcaStatusArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type fatcaStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().find_element_user(FATCASTATUS$124, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(fatcaStatus);
        }
    }
    
    /**
     * Inserts the value as the ith "FatcaStatus" element
     */
    public void insertFatcaStatus(int i, java.lang.String fatcaStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(FATCASTATUS$124, i);
            target.setStringValue(fatcaStatus);
        }
    }
    
    /**
     * Appends the value as the last "FatcaStatus" element
     */
    public void addFatcaStatus(java.lang.String fatcaStatus)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FATCASTATUS$124);
            target.setStringValue(fatcaStatus);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FatcaStatus" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type insertNewFatcaStatus(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().insert_element_user(FATCASTATUS$124, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FatcaStatus" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type addNewFatcaStatus()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type)get_store().add_element_user(FATCASTATUS$124);
            return target;
        }
    }
    
    /**
     * Removes the ith "FatcaStatus" element
     */
    public void removeFatcaStatus(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FATCASTATUS$124, i);
        }
    }
    
    /**
     * Gets the "USSTO" element
     */
    public boolean getUSSTO()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USSTO$126, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "USSTO" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetUSSTO()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(USSTO$126, 0);
            return target;
        }
    }
    
    /**
     * True if has "USSTO" element
     */
    public boolean isSetUSSTO()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(USSTO$126) != 0;
        }
    }
    
    /**
     * Sets the "USSTO" element
     */
    public void setUSSTO(boolean ussto)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(USSTO$126, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(USSTO$126);
            }
            target.setBooleanValue(ussto);
        }
    }
    
    /**
     * Sets (as xml) the "USSTO" element
     */
    public void xsetUSSTO(org.apache.xmlbeans.XmlBoolean ussto)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(USSTO$126, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(USSTO$126);
            }
            target.set(ussto);
        }
    }
    
    /**
     * Unsets the "USSTO" element
     */
    public void unsetUSSTO()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(USSTO$126, 0);
        }
    }
    
    /**
     * Gets the "IncCountry" element
     */
    public java.lang.String getIncCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCCOUNTRY$128, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "IncCountry" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetIncCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(INCCOUNTRY$128, 0);
            return target;
        }
    }
    
    /**
     * True if has "IncCountry" element
     */
    public boolean isSetIncCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INCCOUNTRY$128) != 0;
        }
    }
    
    /**
     * Sets the "IncCountry" element
     */
    public void setIncCountry(java.lang.String incCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INCCOUNTRY$128, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INCCOUNTRY$128);
            }
            target.setStringValue(incCountry);
        }
    }
    
    /**
     * Sets (as xml) the "IncCountry" element
     */
    public void xsetIncCountry(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type incCountry)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(INCCOUNTRY$128, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(INCCOUNTRY$128);
            }
            target.set(incCountry);
        }
    }
    
    /**
     * Unsets the "IncCountry" element
     */
    public void unsetIncCountry()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INCCOUNTRY$128, 0);
        }
    }
    
    /**
     * Gets the "DBAName" element
     */
    public java.lang.String getDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DBANAME$130, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "DBAName" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(DBANAME$130, 0);
            return target;
        }
    }
    
    /**
     * True if has "DBAName" element
     */
    public boolean isSetDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DBANAME$130) != 0;
        }
    }
    
    /**
     * Sets the "DBAName" element
     */
    public void setDBAName(java.lang.String dbaName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DBANAME$130, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DBANAME$130);
            }
            target.setStringValue(dbaName);
        }
    }
    
    /**
     * Sets (as xml) the "DBAName" element
     */
    public void xsetDBAName(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type dbaName)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().find_element_user(DBANAME$130, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type)get_store().add_element_user(DBANAME$130);
            }
            target.set(dbaName);
        }
    }
    
    /**
     * Unsets the "DBAName" element
     */
    public void unsetDBAName()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DBANAME$130, 0);
        }
    }
    
    /**
     * Gets the "EntityType" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType.Enum getEntityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTITYTYPE$132, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "EntityType" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType xgetEntityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType)get_store().find_element_user(ENTITYTYPE$132, 0);
            return target;
        }
    }
    
    /**
     * True if has "EntityType" element
     */
    public boolean isSetEntityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ENTITYTYPE$132) != 0;
        }
    }
    
    /**
     * Sets the "EntityType" element
     */
    public void setEntityType(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType.Enum entityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ENTITYTYPE$132, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ENTITYTYPE$132);
            }
            target.setEnumValue(entityType);
        }
    }
    
    /**
     * Sets (as xml) the "EntityType" element
     */
    public void xsetEntityType(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType entityType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType)get_store().find_element_user(ENTITYTYPE$132, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType)get_store().add_element_user(ENTITYTYPE$132);
            }
            target.set(entityType);
        }
    }
    
    /**
     * Unsets the "EntityType" element
     */
    public void unsetEntityType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ENTITYTYPE$132, 0);
        }
    }
    
    /**
     * Gets the "PartyRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType getPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType)get_store().find_element_user(PARTYREMARKS$134, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyRemarks" element
     */
    public boolean isSetPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYREMARKS$134) != 0;
        }
    }
    
    /**
     * Sets the "PartyRemarks" element
     */
    public void setPartyRemarks(com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType partyRemarks)
    {
        generatedSetterHelperImpl(partyRemarks, PARTYREMARKS$134, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyRemarks" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType addNewPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType)get_store().add_element_user(PARTYREMARKS$134);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyRemarks" element
     */
    public void unsetPartyRemarks()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYREMARKS$134, 0);
        }
    }
    
    /**
     * Gets the "PartyOpenDt" element
     */
    public java.util.Calendar getPartyOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYOPENDT$136, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "PartyOpenDt" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetPartyOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(PARTYOPENDT$136, 0);
            return target;
        }
    }
    
    /**
     * True if has "PartyOpenDt" element
     */
    public boolean isSetPartyOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYOPENDT$136) != 0;
        }
    }
    
    /**
     * Sets the "PartyOpenDt" element
     */
    public void setPartyOpenDt(java.util.Calendar partyOpenDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYOPENDT$136, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYOPENDT$136);
            }
            target.setCalendarValue(partyOpenDt);
        }
    }
    
    /**
     * Sets (as xml) the "PartyOpenDt" element
     */
    public void xsetPartyOpenDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType partyOpenDt)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.DateType target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().find_element_user(PARTYOPENDT$136, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.DateType)get_store().add_element_user(PARTYOPENDT$136);
            }
            target.set(partyOpenDt);
        }
    }
    
    /**
     * Unsets the "PartyOpenDt" element
     */
    public void unsetPartyOpenDt()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYOPENDT$136, 0);
        }
    }
    
    /**
     * Gets the "BlindIlliterateInd" element
     */
    public java.lang.String getBlindIlliterateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLINDILLITERATEIND$138, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "BlindIlliterateInd" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type xgetBlindIlliterateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().find_element_user(BLINDILLITERATEIND$138, 0);
            return target;
        }
    }
    
    /**
     * True if has "BlindIlliterateInd" element
     */
    public boolean isSetBlindIlliterateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(BLINDILLITERATEIND$138) != 0;
        }
    }
    
    /**
     * Sets the "BlindIlliterateInd" element
     */
    public void setBlindIlliterateInd(java.lang.String blindIlliterateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(BLINDILLITERATEIND$138, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(BLINDILLITERATEIND$138);
            }
            target.setStringValue(blindIlliterateInd);
        }
    }
    
    /**
     * Sets (as xml) the "BlindIlliterateInd" element
     */
    public void xsetBlindIlliterateInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type blindIlliterateInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().find_element_user(BLINDILLITERATEIND$138, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type)get_store().add_element_user(BLINDILLITERATEIND$138);
            }
            target.set(blindIlliterateInd);
        }
    }
    
    /**
     * Unsets the "BlindIlliterateInd" element
     */
    public void unsetBlindIlliterateInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(BLINDILLITERATEIND$138, 0);
        }
    }
    
    /**
     * Gets array of all "PartyRating" elements
     */
    public java.lang.String[] getPartyRatingArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYRATING$140, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "PartyRating" element
     */
    public java.lang.String getPartyRatingArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYRATING$140, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "PartyRating" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] xgetPartyRatingArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYRATING$140, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "PartyRating" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetPartyRatingArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(PARTYRATING$140, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartyRating" element
     */
    public int sizeOfPartyRatingArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYRATING$140);
        }
    }
    
    /**
     * Sets array of all "PartyRating" element
     */
    public void setPartyRatingArray(java.lang.String[] partyRatingArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyRatingArray, PARTYRATING$140);
        }
    }
    
    /**
     * Sets ith "PartyRating" element
     */
    public void setPartyRatingArray(int i, java.lang.String partyRating)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARTYRATING$140, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(partyRating);
        }
    }
    
    /**
     * Sets (as xml) array of all "PartyRating" element
     */
    public void xsetPartyRatingArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[]partyRatingArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(partyRatingArray, PARTYRATING$140);
        }
    }
    
    /**
     * Sets (as xml) ith "PartyRating" element
     */
    public void xsetPartyRatingArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type partyRating)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().find_element_user(PARTYRATING$140, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(partyRating);
        }
    }
    
    /**
     * Inserts the value as the ith "PartyRating" element
     */
    public void insertPartyRating(int i, java.lang.String partyRating)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(PARTYRATING$140, i);
            target.setStringValue(partyRating);
        }
    }
    
    /**
     * Appends the value as the last "PartyRating" element
     */
    public void addPartyRating(java.lang.String partyRating)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARTYRATING$140);
            target.setStringValue(partyRating);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyRating" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type insertNewPartyRating(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().insert_element_user(PARTYRATING$140, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyRating" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type addNewPartyRating()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type)get_store().add_element_user(PARTYRATING$140);
            return target;
        }
    }
    
    /**
     * Removes the ith "PartyRating" element
     */
    public void removePartyRating(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYRATING$140, i);
        }
    }
    
    /**
     * Gets the "CBERef" element
     */
    public java.lang.String getCBERef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CBEREF$142, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CBERef" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCBERef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CBEREF$142, 0);
            return target;
        }
    }
    
    /**
     * True if has "CBERef" element
     */
    public boolean isSetCBERef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CBEREF$142) != 0;
        }
    }
    
    /**
     * Sets the "CBERef" element
     */
    public void setCBERef(java.lang.String cbeRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CBEREF$142, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CBEREF$142);
            }
            target.setStringValue(cbeRef);
        }
    }
    
    /**
     * Sets (as xml) the "CBERef" element
     */
    public void xsetCBERef(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type cbeRef)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().find_element_user(CBEREF$142, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type)get_store().add_element_user(CBEREF$142);
            }
            target.set(cbeRef);
        }
    }
    
    /**
     * Unsets the "CBERef" element
     */
    public void unsetCBERef()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CBEREF$142, 0);
        }
    }
    
    /**
     * Gets the "PartyTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit getPartyTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit)get_store().find_element_user(PARTYTRNLIMIT$144, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "PartyTrnLimit" element
     */
    public boolean isSetPartyTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYTRNLIMIT$144) != 0;
        }
    }
    
    /**
     * Sets the "PartyTrnLimit" element
     */
    public void setPartyTrnLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit partyTrnLimit)
    {
        generatedSetterHelperImpl(partyTrnLimit, PARTYTRNLIMIT$144, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "PartyTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit addNewPartyTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit)get_store().add_element_user(PARTYTRNLIMIT$144);
            return target;
        }
    }
    
    /**
     * Unsets the "PartyTrnLimit" element
     */
    public void unsetPartyTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYTRNLIMIT$144, 0);
        }
    }
    
    /**
     * Gets the "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit getAcctTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit)get_store().find_element_user(ACCTTRNLIMIT$146, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "AcctTrnLimit" element
     */
    public boolean isSetAcctTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACCTTRNLIMIT$146) != 0;
        }
    }
    
    /**
     * Sets the "AcctTrnLimit" element
     */
    public void setAcctTrnLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit acctTrnLimit)
    {
        generatedSetterHelperImpl(acctTrnLimit, ACCTTRNLIMIT$146, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "AcctTrnLimit" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit addNewAcctTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit)get_store().add_element_user(ACCTTRNLIMIT$146);
            return target;
        }
    }
    
    /**
     * Unsets the "AcctTrnLimit" element
     */
    public void unsetAcctTrnLimit()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACCTTRNLIMIT$146, 0);
        }
    }
    
    /**
     * Gets the "MailAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType getMailAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType)get_store().find_element_user(MAILADDR$148, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "MailAddr" element
     */
    public boolean isSetMailAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MAILADDR$148) != 0;
        }
    }
    
    /**
     * Sets the "MailAddr" element
     */
    public void setMailAddr(com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType mailAddr)
    {
        generatedSetterHelperImpl(mailAddr, MAILADDR$148, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "MailAddr" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType addNewMailAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType)get_store().add_element_user(MAILADDR$148);
            return target;
        }
    }
    
    /**
     * Unsets the "MailAddr" element
     */
    public void unsetMailAddr()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MAILADDR$148, 0);
        }
    }
    
    /**
     * Gets array of all "ResidenceInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType[] getResidenceInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(RESIDENCEINFO$150, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "ResidenceInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType getResidenceInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType)get_store().find_element_user(RESIDENCEINFO$150, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ResidenceInfo" element
     */
    public int sizeOfResidenceInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RESIDENCEINFO$150);
        }
    }
    
    /**
     * Sets array of all "ResidenceInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setResidenceInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType[] residenceInfoArray)
    {
        check_orphaned();
        arraySetterHelper(residenceInfoArray, RESIDENCEINFO$150);
    }
    
    /**
     * Sets ith "ResidenceInfo" element
     */
    public void setResidenceInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType residenceInfo)
    {
        generatedSetterHelperImpl(residenceInfo, RESIDENCEINFO$150, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ResidenceInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType insertNewResidenceInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType)get_store().insert_element_user(RESIDENCEINFO$150, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ResidenceInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType addNewResidenceInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType)get_store().add_element_user(RESIDENCEINFO$150);
            return target;
        }
    }
    
    /**
     * Removes the ith "ResidenceInfo" element
     */
    public void removeResidenceInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RESIDENCEINFO$150, i);
        }
    }
    
    /**
     * Gets the "ParentInd" element
     */
    public java.lang.String getParentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTIND$152, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ParentInd" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetParentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(PARENTIND$152, 0);
            return target;
        }
    }
    
    /**
     * True if has "ParentInd" element
     */
    public boolean isSetParentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARENTIND$152) != 0;
        }
    }
    
    /**
     * Sets the "ParentInd" element
     */
    public void setParentInd(java.lang.String parentInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PARENTIND$152, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PARENTIND$152);
            }
            target.setStringValue(parentInd);
        }
    }
    
    /**
     * Sets (as xml) the "ParentInd" element
     */
    public void xsetParentInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type parentInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().find_element_user(PARENTIND$152, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type)get_store().add_element_user(PARENTIND$152);
            }
            target.set(parentInd);
        }
    }
    
    /**
     * Unsets the "ParentInd" element
     */
    public void unsetParentInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARENTIND$152, 0);
        }
    }
    
    /**
     * Gets the "GreenCardInd" element
     */
    public boolean getGreenCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GREENCARDIND$154, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "GreenCardInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetGreenCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(GREENCARDIND$154, 0);
            return target;
        }
    }
    
    /**
     * True if has "GreenCardInd" element
     */
    public boolean isSetGreenCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(GREENCARDIND$154) != 0;
        }
    }
    
    /**
     * Sets the "GreenCardInd" element
     */
    public void setGreenCardInd(boolean greenCardInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(GREENCARDIND$154, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(GREENCARDIND$154);
            }
            target.setBooleanValue(greenCardInd);
        }
    }
    
    /**
     * Sets (as xml) the "GreenCardInd" element
     */
    public void xsetGreenCardInd(org.apache.xmlbeans.XmlBoolean greenCardInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(GREENCARDIND$154, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(GREENCARDIND$154);
            }
            target.set(greenCardInd);
        }
    }
    
    /**
     * Unsets the "GreenCardInd" element
     */
    public void unsetGreenCardInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(GREENCARDIND$154, 0);
        }
    }
    
    /**
     * Gets the "FatcaPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType getFatcaPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType)get_store().find_element_user(FATCAPARTYINFO$156, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "FatcaPartyInfo" element
     */
    public boolean isSetFatcaPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FATCAPARTYINFO$156) != 0;
        }
    }
    
    /**
     * Sets the "FatcaPartyInfo" element
     */
    public void setFatcaPartyInfo(com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType fatcaPartyInfo)
    {
        generatedSetterHelperImpl(fatcaPartyInfo, FATCAPARTYINFO$156, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "FatcaPartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType addNewFatcaPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType)get_store().add_element_user(FATCAPARTYINFO$156);
            return target;
        }
    }
    
    /**
     * Unsets the "FatcaPartyInfo" element
     */
    public void unsetFatcaPartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FATCAPARTYINFO$156, 0);
        }
    }
    
    /**
     * Gets array of all "PartyPOAFatcaInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType[] getPartyPOAFatcaInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(PARTYPOAFATCAINFO$158, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "PartyPOAFatcaInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType getPartyPOAFatcaInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType)get_store().find_element_user(PARTYPOAFATCAINFO$158, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "PartyPOAFatcaInfo" element
     */
    public int sizeOfPartyPOAFatcaInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PARTYPOAFATCAINFO$158);
        }
    }
    
    /**
     * Sets array of all "PartyPOAFatcaInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setPartyPOAFatcaInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType[] partyPOAFatcaInfoArray)
    {
        check_orphaned();
        arraySetterHelper(partyPOAFatcaInfoArray, PARTYPOAFATCAINFO$158);
    }
    
    /**
     * Sets ith "PartyPOAFatcaInfo" element
     */
    public void setPartyPOAFatcaInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType partyPOAFatcaInfo)
    {
        generatedSetterHelperImpl(partyPOAFatcaInfo, PARTYPOAFATCAINFO$158, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyPOAFatcaInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType insertNewPartyPOAFatcaInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType)get_store().insert_element_user(PARTYPOAFATCAINFO$158, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyPOAFatcaInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType addNewPartyPOAFatcaInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType)get_store().add_element_user(PARTYPOAFATCAINFO$158);
            return target;
        }
    }
    
    /**
     * Removes the ith "PartyPOAFatcaInfo" element
     */
    public void removePartyPOAFatcaInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PARTYPOAFATCAINFO$158, i);
        }
    }
    
    /**
     * Gets the "StaffRelation" element
     */
    public java.lang.String getStaffRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STAFFRELATION$160, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "StaffRelation" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetStaffRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(STAFFRELATION$160, 0);
            return target;
        }
    }
    
    /**
     * True if has "StaffRelation" element
     */
    public boolean isSetStaffRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(STAFFRELATION$160) != 0;
        }
    }
    
    /**
     * Sets the "StaffRelation" element
     */
    public void setStaffRelation(java.lang.String staffRelation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(STAFFRELATION$160, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(STAFFRELATION$160);
            }
            target.setStringValue(staffRelation);
        }
    }
    
    /**
     * Sets (as xml) the "StaffRelation" element
     */
    public void xsetStaffRelation(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type staffRelation)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(STAFFRELATION$160, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(STAFFRELATION$160);
            }
            target.set(staffRelation);
        }
    }
    
    /**
     * Unsets the "StaffRelation" element
     */
    public void unsetStaffRelation()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(STAFFRELATION$160, 0);
        }
    }
    
    /**
     * Gets array of all "ReverseRelationCode" elements
     */
    public java.lang.String[] getReverseRelationCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REVERSERELATIONCODE$162, targetList);
            java.lang.String[] result = new java.lang.String[targetList.size()];
            for (int i = 0, len = targetList.size() ; i < len ; i++)
                result[i] = ((org.apache.xmlbeans.SimpleValue)targetList.get(i)).getStringValue();
            return result;
        }
    }
    
    /**
     * Gets ith "ReverseRelationCode" element
     */
    public java.lang.String getReverseRelationCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REVERSERELATIONCODE$162, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) array of all "ReverseRelationCode" elements
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type[] xgetReverseRelationCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(REVERSERELATIONCODE$162, targetList);
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type[] result = new com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets (as xml) ith "ReverseRelationCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetReverseRelationCodeArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(REVERSERELATIONCODE$162, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "ReverseRelationCode" element
     */
    public int sizeOfReverseRelationCodeArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(REVERSERELATIONCODE$162);
        }
    }
    
    /**
     * Sets array of all "ReverseRelationCode" element
     */
    public void setReverseRelationCodeArray(java.lang.String[] reverseRelationCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(reverseRelationCodeArray, REVERSERELATIONCODE$162);
        }
    }
    
    /**
     * Sets ith "ReverseRelationCode" element
     */
    public void setReverseRelationCodeArray(int i, java.lang.String reverseRelationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(REVERSERELATIONCODE$162, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(reverseRelationCode);
        }
    }
    
    /**
     * Sets (as xml) array of all "ReverseRelationCode" element
     */
    public void xsetReverseRelationCodeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type[]reverseRelationCodeArray)
    {
        synchronized (monitor())
        {
            check_orphaned();
            arraySetterHelper(reverseRelationCodeArray, REVERSERELATIONCODE$162);
        }
    }
    
    /**
     * Sets (as xml) ith "ReverseRelationCode" element
     */
    public void xsetReverseRelationCodeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type reverseRelationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().find_element_user(REVERSERELATIONCODE$162, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            target.set(reverseRelationCode);
        }
    }
    
    /**
     * Inserts the value as the ith "ReverseRelationCode" element
     */
    public void insertReverseRelationCode(int i, java.lang.String reverseRelationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = 
                (org.apache.xmlbeans.SimpleValue)get_store().insert_element_user(REVERSERELATIONCODE$162, i);
            target.setStringValue(reverseRelationCode);
        }
    }
    
    /**
     * Appends the value as the last "ReverseRelationCode" element
     */
    public void addReverseRelationCode(java.lang.String reverseRelationCode)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(REVERSERELATIONCODE$162);
            target.setStringValue(reverseRelationCode);
        }
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ReverseRelationCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type insertNewReverseRelationCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().insert_element_user(REVERSERELATIONCODE$162, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ReverseRelationCode" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type addNewReverseRelationCode()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type)get_store().add_element_user(REVERSERELATIONCODE$162);
            return target;
        }
    }
    
    /**
     * Removes the ith "ReverseRelationCode" element
     */
    public void removeReverseRelationCode(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(REVERSERELATIONCODE$162, i);
        }
    }
    
    /**
     * Gets the "CRInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType getCRInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType)get_store().find_element_user(CRINFO$164, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CRInfo" element
     */
    public boolean isSetCRInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CRINFO$164) != 0;
        }
    }
    
    /**
     * Sets the "CRInfo" element
     */
    public void setCRInfo(com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType crInfo)
    {
        generatedSetterHelperImpl(crInfo, CRINFO$164, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CRInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType addNewCRInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType)get_store().add_element_user(CRINFO$164);
            return target;
        }
    }
    
    /**
     * Unsets the "CRInfo" element
     */
    public void unsetCRInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CRINFO$164, 0);
        }
    }
    
    /**
     * Gets the "InsuranceMemo1" element
     */
    public java.lang.String getInsuranceMemo1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURANCEMEMO1$166, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InsuranceMemo1" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetInsuranceMemo1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(INSURANCEMEMO1$166, 0);
            return target;
        }
    }
    
    /**
     * True if has "InsuranceMemo1" element
     */
    public boolean isSetInsuranceMemo1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSURANCEMEMO1$166) != 0;
        }
    }
    
    /**
     * Sets the "InsuranceMemo1" element
     */
    public void setInsuranceMemo1(java.lang.String insuranceMemo1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURANCEMEMO1$166, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSURANCEMEMO1$166);
            }
            target.setStringValue(insuranceMemo1);
        }
    }
    
    /**
     * Sets (as xml) the "InsuranceMemo1" element
     */
    public void xsetInsuranceMemo1(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type insuranceMemo1)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(INSURANCEMEMO1$166, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(INSURANCEMEMO1$166);
            }
            target.set(insuranceMemo1);
        }
    }
    
    /**
     * Unsets the "InsuranceMemo1" element
     */
    public void unsetInsuranceMemo1()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSURANCEMEMO1$166, 0);
        }
    }
    
    /**
     * Gets the "InsuranceMemo2" element
     */
    public java.lang.String getInsuranceMemo2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURANCEMEMO2$168, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "InsuranceMemo2" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetInsuranceMemo2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(INSURANCEMEMO2$168, 0);
            return target;
        }
    }
    
    /**
     * True if has "InsuranceMemo2" element
     */
    public boolean isSetInsuranceMemo2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INSURANCEMEMO2$168) != 0;
        }
    }
    
    /**
     * Sets the "InsuranceMemo2" element
     */
    public void setInsuranceMemo2(java.lang.String insuranceMemo2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INSURANCEMEMO2$168, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INSURANCEMEMO2$168);
            }
            target.setStringValue(insuranceMemo2);
        }
    }
    
    /**
     * Sets (as xml) the "InsuranceMemo2" element
     */
    public void xsetInsuranceMemo2(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type insuranceMemo2)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(INSURANCEMEMO2$168, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(INSURANCEMEMO2$168);
            }
            target.set(insuranceMemo2);
        }
    }
    
    /**
     * Unsets the "InsuranceMemo2" element
     */
    public void unsetInsuranceMemo2()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INSURANCEMEMO2$168, 0);
        }
    }
    
    /**
     * Gets the "SignPartnerInd" element
     */
    public boolean getSignPartnerInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNPARTNERIND$170, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "SignPartnerInd" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetSignPartnerInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SIGNPARTNERIND$170, 0);
            return target;
        }
    }
    
    /**
     * True if has "SignPartnerInd" element
     */
    public boolean isSetSignPartnerInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SIGNPARTNERIND$170) != 0;
        }
    }
    
    /**
     * Sets the "SignPartnerInd" element
     */
    public void setSignPartnerInd(boolean signPartnerInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SIGNPARTNERIND$170, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SIGNPARTNERIND$170);
            }
            target.setBooleanValue(signPartnerInd);
        }
    }
    
    /**
     * Sets (as xml) the "SignPartnerInd" element
     */
    public void xsetSignPartnerInd(org.apache.xmlbeans.XmlBoolean signPartnerInd)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(SIGNPARTNERIND$170, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(SIGNPARTNERIND$170);
            }
            target.set(signPartnerInd);
        }
    }
    
    /**
     * Unsets the "SignPartnerInd" element
     */
    public void unsetSignPartnerInd()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SIGNPARTNERIND$170, 0);
        }
    }
    
    /**
     * Gets the "CIBRiskLevel" element
     */
    public java.lang.String getCIBRiskLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CIBRISKLEVEL$172, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CIBRiskLevel" element
     */
    public com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetCIBRiskLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(CIBRISKLEVEL$172, 0);
            return target;
        }
    }
    
    /**
     * True if has "CIBRiskLevel" element
     */
    public boolean isSetCIBRiskLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CIBRISKLEVEL$172) != 0;
        }
    }
    
    /**
     * Sets the "CIBRiskLevel" element
     */
    public void setCIBRiskLevel(java.lang.String cibRiskLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CIBRISKLEVEL$172, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CIBRISKLEVEL$172);
            }
            target.setStringValue(cibRiskLevel);
        }
    }
    
    /**
     * Sets (as xml) the "CIBRiskLevel" element
     */
    public void xsetCIBRiskLevel(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type cibRiskLevel)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type target = null;
            target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().find_element_user(CIBRISKLEVEL$172, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type)get_store().add_element_user(CIBRISKLEVEL$172);
            }
            target.set(cibRiskLevel);
        }
    }
    
    /**
     * Unsets the "CIBRiskLevel" element
     */
    public void unsetCIBRiskLevel()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CIBRISKLEVEL$172, 0);
        }
    }
    
    /**
     * Gets the "PoliticalExposed" element
     */
    public java.lang.String getPoliticalExposed()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POLITICALEXPOSED$174, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "PoliticalExposed" element
     */
    public org.apache.xmlbeans.XmlString xgetPoliticalExposed()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POLITICALEXPOSED$174, 0);
            return target;
        }
    }
    
    /**
     * True if has "PoliticalExposed" element
     */
    public boolean isSetPoliticalExposed()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(POLITICALEXPOSED$174) != 0;
        }
    }
    
    /**
     * Sets the "PoliticalExposed" element
     */
    public void setPoliticalExposed(java.lang.String politicalExposed)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(POLITICALEXPOSED$174, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(POLITICALEXPOSED$174);
            }
            target.setStringValue(politicalExposed);
        }
    }
    
    /**
     * Sets (as xml) the "PoliticalExposed" element
     */
    public void xsetPoliticalExposed(org.apache.xmlbeans.XmlString politicalExposed)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(POLITICALEXPOSED$174, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(POLITICALEXPOSED$174);
            }
            target.set(politicalExposed);
        }
    }
    
    /**
     * Unsets the "PoliticalExposed" element
     */
    public void unsetPoliticalExposed()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(POLITICALEXPOSED$174, 0);
        }
    }
    
    /**
     * Gets array of all "SubscriptionInfo" elements
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType[] getSubscriptionInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            java.util.List targetList = new java.util.ArrayList();
            get_store().find_all_element_users(SUBSCRIPTIONINFO$176, targetList);
            com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType[] result = new com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType[targetList.size()];
            targetList.toArray(result);
            return result;
        }
    }
    
    /**
     * Gets ith "SubscriptionInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType getSubscriptionInfoArray(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType)get_store().find_element_user(SUBSCRIPTIONINFO$176, i);
            if (target == null)
            {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    /**
     * Returns number of "SubscriptionInfo" element
     */
    public int sizeOfSubscriptionInfoArray()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SUBSCRIPTIONINFO$176);
        }
    }
    
    /**
     * Sets array of all "SubscriptionInfo" element  WARNING: This method is not atomicaly synchronized.
     */
    public void setSubscriptionInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType[] subscriptionInfoArray)
    {
        check_orphaned();
        arraySetterHelper(subscriptionInfoArray, SUBSCRIPTIONINFO$176);
    }
    
    /**
     * Sets ith "SubscriptionInfo" element
     */
    public void setSubscriptionInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType subscriptionInfo)
    {
        generatedSetterHelperImpl(subscriptionInfo, SUBSCRIPTIONINFO$176, i, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_ARRAYITEM);
    }
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SubscriptionInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType insertNewSubscriptionInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType)get_store().insert_element_user(SUBSCRIPTIONINFO$176, i);
            return target;
        }
    }
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SubscriptionInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType addNewSubscriptionInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType)get_store().add_element_user(SUBSCRIPTIONINFO$176);
            return target;
        }
    }
    
    /**
     * Removes the ith "SubscriptionInfo" element
     */
    public void removeSubscriptionInfo(int i)
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SUBSCRIPTIONINFO$176, i);
        }
    }
    
    /**
     * Gets the "ComplexOwnership" element
     */
    public java.lang.String getComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLEXOWNERSHIP$178, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "ComplexOwnership" element
     */
    public org.apache.xmlbeans.XmlString xgetComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPLEXOWNERSHIP$178, 0);
            return target;
        }
    }
    
    /**
     * True if has "ComplexOwnership" element
     */
    public boolean isSetComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(COMPLEXOWNERSHIP$178) != 0;
        }
    }
    
    /**
     * Sets the "ComplexOwnership" element
     */
    public void setComplexOwnership(java.lang.String complexOwnership)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(COMPLEXOWNERSHIP$178, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(COMPLEXOWNERSHIP$178);
            }
            target.setStringValue(complexOwnership);
        }
    }
    
    /**
     * Sets (as xml) the "ComplexOwnership" element
     */
    public void xsetComplexOwnership(org.apache.xmlbeans.XmlString complexOwnership)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(COMPLEXOWNERSHIP$178, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(COMPLEXOWNERSHIP$178);
            }
            target.set(complexOwnership);
        }
    }
    
    /**
     * Unsets the "ComplexOwnership" element
     */
    public void unsetComplexOwnership()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(COMPLEXOWNERSHIP$178, 0);
        }
    }
    
    /**
     * Gets the "CorporatePartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType getCorporatePartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType)get_store().find_element_user(CORPORATEPARTYINFO$180, 0);
            if (target == null)
            {
                return null;
            }
            return target;
        }
    }
    
    /**
     * True if has "CorporatePartyInfo" element
     */
    public boolean isSetCorporatePartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CORPORATEPARTYINFO$180) != 0;
        }
    }
    
    /**
     * Sets the "CorporatePartyInfo" element
     */
    public void setCorporatePartyInfo(com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType corporatePartyInfo)
    {
        generatedSetterHelperImpl(corporatePartyInfo, CORPORATEPARTYINFO$180, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "CorporatePartyInfo" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType addNewCorporatePartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType)get_store().add_element_user(CORPORATEPARTYINFO$180);
            return target;
        }
    }
    
    /**
     * Unsets the "CorporatePartyInfo" element
     */
    public void unsetCorporatePartyInfo()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CORPORATEPARTYINFO$180, 0);
        }
    }
    
    /**
     * Gets the "Action" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action.Enum getAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$182, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "Action" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action xgetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action)get_store().find_element_user(ACTION$182, 0);
            return target;
        }
    }
    
    /**
     * True if has "Action" element
     */
    public boolean isSetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ACTION$182) != 0;
        }
    }
    
    /**
     * Sets the "Action" element
     */
    public void setAction(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action.Enum action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ACTION$182, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ACTION$182);
            }
            target.setEnumValue(action);
        }
    }
    
    /**
     * Sets (as xml) the "Action" element
     */
    public void xsetAction(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action action)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action)get_store().find_element_user(ACTION$182, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action)get_store().add_element_user(ACTION$182);
            }
            target.set(action);
        }
    }
    
    /**
     * Unsets the "Action" element
     */
    public void unsetAction()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ACTION$182, 0);
        }
    }
    
    /**
     * Gets the "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType getControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType)get_store().find_element_user(CONTROLS$184, 0);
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
            return get_store().count_elements(CONTROLS$184) != 0;
        }
    }
    
    /**
     * Sets the "Controls" element
     */
    public void setControls(com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType controls)
    {
        generatedSetterHelperImpl(controls, CONTROLS$184, 0, org.apache.xmlbeans.impl.values.XmlObjectBase.KIND_SETTERHELPER_SINGLETON);
    }
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    public com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType addNewControls()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType target = null;
            target = (com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType)get_store().add_element_user(CONTROLS$184);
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
            get_store().remove_element(CONTROLS$184, 0);
        }
    }
    /**
     * An XML EntityType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType$EntityType.
     */
    public static class EntityTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType
    {
        private static final long serialVersionUID = 1L;
        
        public EntityTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected EntityTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
    /**
     * An XML Action(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType$Action.
     */
    public static class ActionImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action
    {
        private static final long serialVersionUID = 1L;
        
        public ActionImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected ActionImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
