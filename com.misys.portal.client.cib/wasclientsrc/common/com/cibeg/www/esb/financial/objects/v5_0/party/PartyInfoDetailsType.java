/*
 * XML Type:  PartyInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party;


/**
 * An XML PartyInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public interface PartyInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("partyinfodetailstype3dactype");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetPartyIdent();
    
    /**
     * True if has "PartyIdent" element
     */
    boolean isSetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "Mnemonic" element
     */
    java.lang.String getMnemonic();
    
    /**
     * Gets (as xml) the "Mnemonic" element
     */
    org.apache.xmlbeans.XmlString xgetMnemonic();
    
    /**
     * True if has "Mnemonic" element
     */
    boolean isSetMnemonic();
    
    /**
     * Sets the "Mnemonic" element
     */
    void setMnemonic(java.lang.String mnemonic);
    
    /**
     * Sets (as xml) the "Mnemonic" element
     */
    void xsetMnemonic(org.apache.xmlbeans.XmlString mnemonic);
    
    /**
     * Unsets the "Mnemonic" element
     */
    void unsetMnemonic();
    
    /**
     * Gets the "OpMode" element
     */
    java.lang.String getOpMode();
    
    /**
     * Gets (as xml) the "OpMode" element
     */
    org.apache.xmlbeans.XmlString xgetOpMode();
    
    /**
     * True if has "OpMode" element
     */
    boolean isSetOpMode();
    
    /**
     * Sets the "OpMode" element
     */
    void setOpMode(java.lang.String opMode);
    
    /**
     * Sets (as xml) the "OpMode" element
     */
    void xsetOpMode(org.apache.xmlbeans.XmlString opMode);
    
    /**
     * Unsets the "OpMode" element
     */
    void unsetOpMode();
    
    /**
     * Gets the "OpeningDt" element
     */
    java.util.Calendar getOpeningDt();
    
    /**
     * Gets (as xml) the "OpeningDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetOpeningDt();
    
    /**
     * True if has "OpeningDt" element
     */
    boolean isSetOpeningDt();
    
    /**
     * Sets the "OpeningDt" element
     */
    void setOpeningDt(java.util.Calendar openingDt);
    
    /**
     * Sets (as xml) the "OpeningDt" element
     */
    void xsetOpeningDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType openingDt);
    
    /**
     * Unsets the "OpeningDt" element
     */
    void unsetOpeningDt();
    
    /**
     * Gets the "PartyStatus" element
     */
    java.lang.String getPartyStatus();
    
    /**
     * Gets (as xml) the "PartyStatus" element
     */
    com.cibeg.www.esb.common.v5_0.enums.PartyStatusEnumType xgetPartyStatus();
    
    /**
     * True if has "PartyStatus" element
     */
    boolean isSetPartyStatus();
    
    /**
     * Sets the "PartyStatus" element
     */
    void setPartyStatus(java.lang.String partyStatus);
    
    /**
     * Sets (as xml) the "PartyStatus" element
     */
    void xsetPartyStatus(com.cibeg.www.esb.common.v5_0.enums.PartyStatusEnumType partyStatus);
    
    /**
     * Unsets the "PartyStatus" element
     */
    void unsetPartyStatus();
    
    /**
     * Gets the "BankruptcyInd" element
     */
    boolean getBankruptcyInd();
    
    /**
     * Gets (as xml) the "BankruptcyInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetBankruptcyInd();
    
    /**
     * True if has "BankruptcyInd" element
     */
    boolean isSetBankruptcyInd();
    
    /**
     * Sets the "BankruptcyInd" element
     */
    void setBankruptcyInd(boolean bankruptcyInd);
    
    /**
     * Sets (as xml) the "BankruptcyInd" element
     */
    void xsetBankruptcyInd(org.apache.xmlbeans.XmlBoolean bankruptcyInd);
    
    /**
     * Unsets the "BankruptcyInd" element
     */
    void unsetBankruptcyInd();
    
    /**
     * Gets the "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.LegalIdentityType getLegalIdentity();
    
    /**
     * True if has "LegalIdentity" element
     */
    boolean isSetLegalIdentity();
    
    /**
     * Sets the "LegalIdentity" element
     */
    void setLegalIdentity(com.cibeg.www.esb.financial.objects.v5_0.party.LegalIdentityType legalIdentity);
    
    /**
     * Appends and returns a new empty "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.LegalIdentityType addNewLegalIdentity();
    
    /**
     * Unsets the "LegalIdentity" element
     */
    void unsetLegalIdentity();
    
    /**
     * Gets the "PartyPref" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType getPartyPref();
    
    /**
     * True if has "PartyPref" element
     */
    boolean isSetPartyPref();
    
    /**
     * Sets the "PartyPref" element
     */
    void setPartyPref(com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType partyPref);
    
    /**
     * Appends and returns a new empty "PartyPref" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType addNewPartyPref();
    
    /**
     * Unsets the "PartyPref" element
     */
    void unsetPartyPref();
    
    /**
     * Gets the "FinancialData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.FinancialDataType getFinancialData();
    
    /**
     * True if has "FinancialData" element
     */
    boolean isSetFinancialData();
    
    /**
     * Sets the "FinancialData" element
     */
    void setFinancialData(com.cibeg.www.esb.financial.objects.v5_0.party.FinancialDataType financialData);
    
    /**
     * Appends and returns a new empty "FinancialData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.FinancialDataType addNewFinancialData();
    
    /**
     * Unsets the "FinancialData" element
     */
    void unsetFinancialData();
    
    /**
     * Gets the "OtherFinInst" element
     */
    java.lang.String getOtherFinInst();
    
    /**
     * Gets (as xml) the "OtherFinInst" element
     */
    org.apache.xmlbeans.XmlString xgetOtherFinInst();
    
    /**
     * True if has "OtherFinInst" element
     */
    boolean isSetOtherFinInst();
    
    /**
     * Sets the "OtherFinInst" element
     */
    void setOtherFinInst(java.lang.String otherFinInst);
    
    /**
     * Sets (as xml) the "OtherFinInst" element
     */
    void xsetOtherFinInst(org.apache.xmlbeans.XmlString otherFinInst);
    
    /**
     * Unsets the "OtherFinInst" element
     */
    void unsetOtherFinInst();
    
    /**
     * Gets the "ServiceLevel" element
     */
    com.cibeg.www.esb.common.v5_0.enums.ServiceLevelEnumType.Enum getServiceLevel();
    
    /**
     * Gets (as xml) the "ServiceLevel" element
     */
    com.cibeg.www.esb.common.v5_0.enums.ServiceLevelEnumType xgetServiceLevel();
    
    /**
     * True if has "ServiceLevel" element
     */
    boolean isSetServiceLevel();
    
    /**
     * Sets the "ServiceLevel" element
     */
    void setServiceLevel(com.cibeg.www.esb.common.v5_0.enums.ServiceLevelEnumType.Enum serviceLevel);
    
    /**
     * Sets (as xml) the "ServiceLevel" element
     */
    void xsetServiceLevel(com.cibeg.www.esb.common.v5_0.enums.ServiceLevelEnumType serviceLevel);
    
    /**
     * Unsets the "ServiceLevel" element
     */
    void unsetServiceLevel();
    
    /**
     * Gets the "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType getPersonData();
    
    /**
     * True if has "PersonData" element
     */
    boolean isSetPersonData();
    
    /**
     * Sets the "PersonData" element
     */
    void setPersonData(com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType personData);
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PersonDataType addNewPersonData();
    
    /**
     * Unsets the "PersonData" element
     */
    void unsetPersonData();
    
    /**
     * Gets the "PreferredChannel" element
     */
    com.cibeg.www.esb.common.v5_0.enums.PreferredChannelEnumType.Enum getPreferredChannel();
    
    /**
     * Gets (as xml) the "PreferredChannel" element
     */
    com.cibeg.www.esb.common.v5_0.enums.PreferredChannelEnumType xgetPreferredChannel();
    
    /**
     * True if has "PreferredChannel" element
     */
    boolean isSetPreferredChannel();
    
    /**
     * Sets the "PreferredChannel" element
     */
    void setPreferredChannel(com.cibeg.www.esb.common.v5_0.enums.PreferredChannelEnumType.Enum preferredChannel);
    
    /**
     * Sets (as xml) the "PreferredChannel" element
     */
    void xsetPreferredChannel(com.cibeg.www.esb.common.v5_0.enums.PreferredChannelEnumType preferredChannel);
    
    /**
     * Unsets the "PreferredChannel" element
     */
    void unsetPreferredChannel();
    
    /**
     * Gets the "PostAddr" element
     */
    java.lang.String getPostAddr();
    
    /**
     * Gets (as xml) the "PostAddr" element
     */
    org.apache.xmlbeans.XmlString xgetPostAddr();
    
    /**
     * True if has "PostAddr" element
     */
    boolean isSetPostAddr();
    
    /**
     * Sets the "PostAddr" element
     */
    void setPostAddr(java.lang.String postAddr);
    
    /**
     * Sets (as xml) the "PostAddr" element
     */
    void xsetPostAddr(org.apache.xmlbeans.XmlString postAddr);
    
    /**
     * Unsets the "PostAddr" element
     */
    void unsetPostAddr();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    org.apache.xmlbeans.XmlString xgetBranchId();
    
    /**
     * True if has "BranchId" element
     */
    boolean isSetBranchId();
    
    /**
     * Sets the "BranchId" element
     */
    void setBranchId(java.lang.String branchId);
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    void xsetBranchId(org.apache.xmlbeans.XmlString branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * Gets the "BranchCode" element
     */
    java.lang.String getBranchCode();
    
    /**
     * Gets (as xml) the "BranchCode" element
     */
    org.apache.xmlbeans.XmlString xgetBranchCode();
    
    /**
     * True if has "BranchCode" element
     */
    boolean isSetBranchCode();
    
    /**
     * Sets the "BranchCode" element
     */
    void setBranchCode(java.lang.String branchCode);
    
    /**
     * Sets (as xml) the "BranchCode" element
     */
    void xsetBranchCode(org.apache.xmlbeans.XmlString branchCode);
    
    /**
     * Unsets the "BranchCode" element
     */
    void unsetBranchCode();
    
    /**
     * Gets the "Target" element
     */
    java.lang.String getTarget();
    
    /**
     * Gets (as xml) the "Target" element
     */
    com.cibeg.www.esb.common.v5_0.enums.TargetEnumType xgetTarget();
    
    /**
     * True if has "Target" element
     */
    boolean isSetTarget();
    
    /**
     * Sets the "Target" element
     */
    void setTarget(java.lang.String target);
    
    /**
     * Sets (as xml) the "Target" element
     */
    void xsetTarget(com.cibeg.www.esb.common.v5_0.enums.TargetEnumType target);
    
    /**
     * Unsets the "Target" element
     */
    void unsetTarget();
    
    /**
     * Gets the "PartySector" element
     */
    java.lang.String getPartySector();
    
    /**
     * Gets (as xml) the "PartySector" element
     */
    com.cibeg.www.esb.common.v5_0.enums.PartySectorEnumType xgetPartySector();
    
    /**
     * True if has "PartySector" element
     */
    boolean isSetPartySector();
    
    /**
     * Sets the "PartySector" element
     */
    void setPartySector(java.lang.String partySector);
    
    /**
     * Sets (as xml) the "PartySector" element
     */
    void xsetPartySector(com.cibeg.www.esb.common.v5_0.enums.PartySectorEnumType partySector);
    
    /**
     * Unsets the "PartySector" element
     */
    void unsetPartySector();
    
    /**
     * Gets the "PartyIndustry" element
     */
    java.lang.String getPartyIndustry();
    
    /**
     * Gets (as xml) the "PartyIndustry" element
     */
    com.cibeg.www.esb.common.v5_0.enums.PartyIndustryEnumType xgetPartyIndustry();
    
    /**
     * True if has "PartyIndustry" element
     */
    boolean isSetPartyIndustry();
    
    /**
     * Sets the "PartyIndustry" element
     */
    void setPartyIndustry(java.lang.String partyIndustry);
    
    /**
     * Sets (as xml) the "PartyIndustry" element
     */
    void xsetPartyIndustry(com.cibeg.www.esb.common.v5_0.enums.PartyIndustryEnumType partyIndustry);
    
    /**
     * Unsets the "PartyIndustry" element
     */
    void unsetPartyIndustry();
    
    /**
     * Gets the "ChargableAcctNum" element
     */
    java.lang.String getChargableAcctNum();
    
    /**
     * Gets (as xml) the "ChargableAcctNum" element
     */
    org.apache.xmlbeans.XmlString xgetChargableAcctNum();
    
    /**
     * True if has "ChargableAcctNum" element
     */
    boolean isSetChargableAcctNum();
    
    /**
     * Sets the "ChargableAcctNum" element
     */
    void setChargableAcctNum(java.lang.String chargableAcctNum);
    
    /**
     * Sets (as xml) the "ChargableAcctNum" element
     */
    void xsetChargableAcctNum(org.apache.xmlbeans.XmlString chargableAcctNum);
    
    /**
     * Unsets the "ChargableAcctNum" element
     */
    void unsetChargableAcctNum();
    
    /**
     * Gets the "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType getRelationshipMgr();
    
    /**
     * True if has "RelationshipMgr" element
     */
    boolean isSetRelationshipMgr();
    
    /**
     * Sets the "RelationshipMgr" element
     */
    void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType relationshipMgr);
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType addNewRelationshipMgr();
    
    /**
     * Unsets the "RelationshipMgr" element
     */
    void unsetRelationshipMgr();
    
    /**
     * Gets the "OtherRelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType getOtherRelationshipMgr();
    
    /**
     * True if has "OtherRelationshipMgr" element
     */
    boolean isSetOtherRelationshipMgr();
    
    /**
     * Sets the "OtherRelationshipMgr" element
     */
    void setOtherRelationshipMgr(com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType otherRelationshipMgr);
    
    /**
     * Appends and returns a new empty "OtherRelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.RelationshipMgrType addNewOtherRelationshipMgr();
    
    /**
     * Unsets the "OtherRelationshipMgr" element
     */
    void unsetOtherRelationshipMgr();
    
    /**
     * Gets the "OrgPartyData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.OrgPartyDataType getOrgPartyData();
    
    /**
     * True if has "OrgPartyData" element
     */
    boolean isSetOrgPartyData();
    
    /**
     * Sets the "OrgPartyData" element
     */
    void setOrgPartyData(com.cibeg.www.esb.financial.objects.v5_0.party.OrgPartyDataType orgPartyData);
    
    /**
     * Appends and returns a new empty "OrgPartyData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.OrgPartyDataType addNewOrgPartyData();
    
    /**
     * Unsets the "OrgPartyData" element
     */
    void unsetOrgPartyData();
    
    /**
     * Gets the "PartyType" element
     */
    java.lang.String getPartyType();
    
    /**
     * Gets (as xml) the "PartyType" element
     */
    org.apache.xmlbeans.XmlString xgetPartyType();
    
    /**
     * True if has "PartyType" element
     */
    boolean isSetPartyType();
    
    /**
     * Sets the "PartyType" element
     */
    void setPartyType(java.lang.String partyType);
    
    /**
     * Sets (as xml) the "PartyType" element
     */
    void xsetPartyType(org.apache.xmlbeans.XmlString partyType);
    
    /**
     * Unsets the "PartyType" element
     */
    void unsetPartyType();
    
    /**
     * Gets the "TaxIdent" element
     */
    java.lang.String getTaxIdent();
    
    /**
     * Gets (as xml) the "TaxIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type xgetTaxIdent();
    
    /**
     * True if has "TaxIdent" element
     */
    boolean isSetTaxIdent();
    
    /**
     * Sets the "TaxIdent" element
     */
    void setTaxIdent(java.lang.String taxIdent);
    
    /**
     * Sets (as xml) the "TaxIdent" element
     */
    void xsetTaxIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type taxIdent);
    
    /**
     * Unsets the "TaxIdent" element
     */
    void unsetTaxIdent();
    
    /**
     * Gets the "ServiceAgrrementInd" element
     */
    boolean getServiceAgrrementInd();
    
    /**
     * Gets (as xml) the "ServiceAgrrementInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetServiceAgrrementInd();
    
    /**
     * True if has "ServiceAgrrementInd" element
     */
    boolean isSetServiceAgrrementInd();
    
    /**
     * Sets the "ServiceAgrrementInd" element
     */
    void setServiceAgrrementInd(boolean serviceAgrrementInd);
    
    /**
     * Sets (as xml) the "ServiceAgrrementInd" element
     */
    void xsetServiceAgrrementInd(org.apache.xmlbeans.XmlBoolean serviceAgrrementInd);
    
    /**
     * Unsets the "ServiceAgrrementInd" element
     */
    void unsetServiceAgrrementInd();
    
    /**
     * Gets the "OTPAggrementInd" element
     */
    boolean getOTPAggrementInd();
    
    /**
     * Gets (as xml) the "OTPAggrementInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetOTPAggrementInd();
    
    /**
     * True if has "OTPAggrementInd" element
     */
    boolean isSetOTPAggrementInd();
    
    /**
     * Sets the "OTPAggrementInd" element
     */
    void setOTPAggrementInd(boolean otpAggrementInd);
    
    /**
     * Sets (as xml) the "OTPAggrementInd" element
     */
    void xsetOTPAggrementInd(org.apache.xmlbeans.XmlBoolean otpAggrementInd);
    
    /**
     * Unsets the "OTPAggrementInd" element
     */
    void unsetOTPAggrementInd();
    
    /**
     * Gets the "RelatedParty" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.RelatedPartyType getRelatedParty();
    
    /**
     * True if has "RelatedParty" element
     */
    boolean isSetRelatedParty();
    
    /**
     * Sets the "RelatedParty" element
     */
    void setRelatedParty(com.cibeg.www.esb.financial.objects.v5_0.party.RelatedPartyType relatedParty);
    
    /**
     * Appends and returns a new empty "RelatedParty" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.RelatedPartyType addNewRelatedParty();
    
    /**
     * Unsets the "RelatedParty" element
     */
    void unsetRelatedParty();
    
    /**
     * Gets the "TIFlag" element
     */
    java.lang.String getTIFlag();
    
    /**
     * Gets (as xml) the "TIFlag" element
     */
    org.apache.xmlbeans.XmlString xgetTIFlag();
    
    /**
     * True if has "TIFlag" element
     */
    boolean isSetTIFlag();
    
    /**
     * Sets the "TIFlag" element
     */
    void setTIFlag(java.lang.String tiFlag);
    
    /**
     * Sets (as xml) the "TIFlag" element
     */
    void xsetTIFlag(org.apache.xmlbeans.XmlString tiFlag);
    
    /**
     * Unsets the "TIFlag" element
     */
    void unsetTIFlag();
    
    /**
     * Gets the "FBCCInd" element
     */
    java.lang.String getFBCCInd();
    
    /**
     * Gets (as xml) the "FBCCInd" element
     */
    org.apache.xmlbeans.XmlString xgetFBCCInd();
    
    /**
     * True if has "FBCCInd" element
     */
    boolean isSetFBCCInd();
    
    /**
     * Sets the "FBCCInd" element
     */
    void setFBCCInd(java.lang.String fbccInd);
    
    /**
     * Sets (as xml) the "FBCCInd" element
     */
    void xsetFBCCInd(org.apache.xmlbeans.XmlString fbccInd);
    
    /**
     * Unsets the "FBCCInd" element
     */
    void unsetFBCCInd();
    
    /**
     * Gets the "FBCCCreationInd" element
     */
    java.lang.String getFBCCCreationInd();
    
    /**
     * Gets (as xml) the "FBCCCreationInd" element
     */
    org.apache.xmlbeans.XmlString xgetFBCCCreationInd();
    
    /**
     * True if has "FBCCCreationInd" element
     */
    boolean isSetFBCCCreationInd();
    
    /**
     * Sets the "FBCCCreationInd" element
     */
    void setFBCCCreationInd(java.lang.String fbccCreationInd);
    
    /**
     * Sets (as xml) the "FBCCCreationInd" element
     */
    void xsetFBCCCreationInd(org.apache.xmlbeans.XmlString fbccCreationInd);
    
    /**
     * Unsets the "FBCCCreationInd" element
     */
    void unsetFBCCCreationInd();
    
    /**
     * Gets the "CompanyLetterChk" element
     */
    boolean getCompanyLetterChk();
    
    /**
     * Gets (as xml) the "CompanyLetterChk" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCompanyLetterChk();
    
    /**
     * True if has "CompanyLetterChk" element
     */
    boolean isSetCompanyLetterChk();
    
    /**
     * Sets the "CompanyLetterChk" element
     */
    void setCompanyLetterChk(boolean companyLetterChk);
    
    /**
     * Sets (as xml) the "CompanyLetterChk" element
     */
    void xsetCompanyLetterChk(org.apache.xmlbeans.XmlBoolean companyLetterChk);
    
    /**
     * Unsets the "CompanyLetterChk" element
     */
    void unsetCompanyLetterChk();
    
    /**
     * Gets the "ComplianceApprovalInd" element
     */
    boolean getComplianceApprovalInd();
    
    /**
     * Gets (as xml) the "ComplianceApprovalInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetComplianceApprovalInd();
    
    /**
     * True if has "ComplianceApprovalInd" element
     */
    boolean isSetComplianceApprovalInd();
    
    /**
     * Sets the "ComplianceApprovalInd" element
     */
    void setComplianceApprovalInd(boolean complianceApprovalInd);
    
    /**
     * Sets (as xml) the "ComplianceApprovalInd" element
     */
    void xsetComplianceApprovalInd(org.apache.xmlbeans.XmlBoolean complianceApprovalInd);
    
    /**
     * Unsets the "ComplianceApprovalInd" element
     */
    void unsetComplianceApprovalInd();
    
    /**
     * Gets the "NegativeListChk" element
     */
    boolean getNegativeListChk();
    
    /**
     * Gets (as xml) the "NegativeListChk" element
     */
    org.apache.xmlbeans.XmlBoolean xgetNegativeListChk();
    
    /**
     * True if has "NegativeListChk" element
     */
    boolean isSetNegativeListChk();
    
    /**
     * Sets the "NegativeListChk" element
     */
    void setNegativeListChk(boolean negativeListChk);
    
    /**
     * Sets (as xml) the "NegativeListChk" element
     */
    void xsetNegativeListChk(org.apache.xmlbeans.XmlBoolean negativeListChk);
    
    /**
     * Unsets the "NegativeListChk" element
     */
    void unsetNegativeListChk();
    
    /**
     * Gets the "SpecialNatureAccInd" element
     */
    boolean getSpecialNatureAccInd();
    
    /**
     * Gets (as xml) the "SpecialNatureAccInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSpecialNatureAccInd();
    
    /**
     * True if has "SpecialNatureAccInd" element
     */
    boolean isSetSpecialNatureAccInd();
    
    /**
     * Sets the "SpecialNatureAccInd" element
     */
    void setSpecialNatureAccInd(boolean specialNatureAccInd);
    
    /**
     * Sets (as xml) the "SpecialNatureAccInd" element
     */
    void xsetSpecialNatureAccInd(org.apache.xmlbeans.XmlBoolean specialNatureAccInd);
    
    /**
     * Unsets the "SpecialNatureAccInd" element
     */
    void unsetSpecialNatureAccInd();
    
    /**
     * Gets the "OccupationalStat" element
     */
    java.lang.String getOccupationalStat();
    
    /**
     * Gets (as xml) the "OccupationalStat" element
     */
    com.cibeg.www.esb.common.v5_0.enums.OccupationalStatEnumType xgetOccupationalStat();
    
    /**
     * True if has "OccupationalStat" element
     */
    boolean isSetOccupationalStat();
    
    /**
     * Sets the "OccupationalStat" element
     */
    void setOccupationalStat(java.lang.String occupationalStat);
    
    /**
     * Sets (as xml) the "OccupationalStat" element
     */
    void xsetOccupationalStat(com.cibeg.www.esb.common.v5_0.enums.OccupationalStatEnumType occupationalStat);
    
    /**
     * Unsets the "OccupationalStat" element
     */
    void unsetOccupationalStat();
    
    /**
     * Gets the "LoanInd" element
     */
    boolean getLoanInd();
    
    /**
     * Gets (as xml) the "LoanInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetLoanInd();
    
    /**
     * True if has "LoanInd" element
     */
    boolean isSetLoanInd();
    
    /**
     * Sets the "LoanInd" element
     */
    void setLoanInd(boolean loanInd);
    
    /**
     * Sets (as xml) the "LoanInd" element
     */
    void xsetLoanInd(org.apache.xmlbeans.XmlBoolean loanInd);
    
    /**
     * Unsets the "LoanInd" element
     */
    void unsetLoanInd();
    
    /**
     * Gets the "ReferenceList" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.ReferenceListType getReferenceList();
    
    /**
     * True if has "ReferenceList" element
     */
    boolean isSetReferenceList();
    
    /**
     * Sets the "ReferenceList" element
     */
    void setReferenceList(com.cibeg.www.esb.financial.objects.v5_0.party.ReferenceListType referenceList);
    
    /**
     * Appends and returns a new empty "ReferenceList" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.ReferenceListType addNewReferenceList();
    
    /**
     * Unsets the "ReferenceList" element
     */
    void unsetReferenceList();
    
    /**
     * Gets the "PartySegment" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PartySegmentType getPartySegment();
    
    /**
     * True if has "PartySegment" element
     */
    boolean isSetPartySegment();
    
    /**
     * Sets the "PartySegment" element
     */
    void setPartySegment(com.cibeg.www.esb.financial.objects.v5_0.party.PartySegmentType partySegment);
    
    /**
     * Appends and returns a new empty "PartySegment" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.party.PartySegmentType addNewPartySegment();
    
    /**
     * Unsets the "PartySegment" element
     */
    void unsetPartySegment();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
