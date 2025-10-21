/*
 * XML Type:  PartyInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party;


/**
 * An XML PartyInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public interface PartyInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("partyinfodetailstype1baetype");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetPartyIdent();
    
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
    void xsetPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type partyIdent);
    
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
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetOpeningDt();
    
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
    void xsetOpeningDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType openingDt);
    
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
    com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType xgetPartyStatus();
    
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
    void xsetPartyStatus(com.cibeg.www.esb.common.v7_0.enums.PartyStatusEnumType partyStatus);
    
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
     * Gets array of all "LegalIdentity" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType[] getLegalIdentityArray();
    
    /**
     * Gets ith "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType getLegalIdentityArray(int i);
    
    /**
     * Returns number of "LegalIdentity" element
     */
    int sizeOfLegalIdentityArray();
    
    /**
     * Sets array of all "LegalIdentity" element
     */
    void setLegalIdentityArray(com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType[] legalIdentityArray);
    
    /**
     * Sets ith "LegalIdentity" element
     */
    void setLegalIdentityArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType legalIdentity);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType insertNewLegalIdentity(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.LegalIdentityType addNewLegalIdentity();
    
    /**
     * Removes the ith "LegalIdentity" element
     */
    void removeLegalIdentity(int i);
    
    /**
     * Gets the "PartyPref" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType getPartyPref();
    
    /**
     * True if has "PartyPref" element
     */
    boolean isSetPartyPref();
    
    /**
     * Sets the "PartyPref" element
     */
    void setPartyPref(com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType partyPref);
    
    /**
     * Appends and returns a new empty "PartyPref" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyPrefType addNewPartyPref();
    
    /**
     * Unsets the "PartyPref" element
     */
    void unsetPartyPref();
    
    /**
     * Gets the "FinancialData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType getFinancialData();
    
    /**
     * True if has "FinancialData" element
     */
    boolean isSetFinancialData();
    
    /**
     * Sets the "FinancialData" element
     */
    void setFinancialData(com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType financialData);
    
    /**
     * Appends and returns a new empty "FinancialData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.FinancialDataType addNewFinancialData();
    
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
    com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType.Enum getServiceLevel();
    
    /**
     * Gets (as xml) the "ServiceLevel" element
     */
    com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType xgetServiceLevel();
    
    /**
     * True if has "ServiceLevel" element
     */
    boolean isSetServiceLevel();
    
    /**
     * Sets the "ServiceLevel" element
     */
    void setServiceLevel(com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType.Enum serviceLevel);
    
    /**
     * Sets (as xml) the "ServiceLevel" element
     */
    void xsetServiceLevel(com.cibeg.www.esb.common.v7_0.enums.ServiceLevelEnumType serviceLevel);
    
    /**
     * Unsets the "ServiceLevel" element
     */
    void unsetServiceLevel();
    
    /**
     * Gets the "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType getPersonData();
    
    /**
     * True if has "PersonData" element
     */
    boolean isSetPersonData();
    
    /**
     * Sets the "PersonData" element
     */
    void setPersonData(com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType personData);
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType addNewPersonData();
    
    /**
     * Unsets the "PersonData" element
     */
    void unsetPersonData();
    
    /**
     * Gets array of all "PreferredChannel" elements
     */
    java.lang.String[] getPreferredChannelArray();
    
    /**
     * Gets ith "PreferredChannel" element
     */
    java.lang.String getPreferredChannelArray(int i);
    
    /**
     * Gets (as xml) array of all "PreferredChannel" elements
     */
    com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType[] xgetPreferredChannelArray();
    
    /**
     * Gets (as xml) ith "PreferredChannel" element
     */
    com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType xgetPreferredChannelArray(int i);
    
    /**
     * Returns number of "PreferredChannel" element
     */
    int sizeOfPreferredChannelArray();
    
    /**
     * Sets array of all "PreferredChannel" element
     */
    void setPreferredChannelArray(java.lang.String[] preferredChannelArray);
    
    /**
     * Sets ith "PreferredChannel" element
     */
    void setPreferredChannelArray(int i, java.lang.String preferredChannel);
    
    /**
     * Sets (as xml) array of all "PreferredChannel" element
     */
    void xsetPreferredChannelArray(com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType[] preferredChannelArray);
    
    /**
     * Sets (as xml) ith "PreferredChannel" element
     */
    void xsetPreferredChannelArray(int i, com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType preferredChannel);
    
    /**
     * Inserts the value as the ith "PreferredChannel" element
     */
    void insertPreferredChannel(int i, java.lang.String preferredChannel);
    
    /**
     * Appends the value as the last "PreferredChannel" element
     */
    void addPreferredChannel(java.lang.String preferredChannel);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PreferredChannel" element
     */
    com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType insertNewPreferredChannel(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PreferredChannel" element
     */
    com.cibeg.www.esb.common.v7_0.enums.PreferredChannelEnumType addNewPreferredChannel();
    
    /**
     * Removes the ith "PreferredChannel" element
     */
    void removePreferredChannel(int i);
    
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
    com.cibeg.www.esb.common.v7_0.enums.TargetEnumType xgetTarget();
    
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
    void xsetTarget(com.cibeg.www.esb.common.v7_0.enums.TargetEnumType target);
    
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
    com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType xgetPartySector();
    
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
    void xsetPartySector(com.cibeg.www.esb.common.v7_0.enums.PartySectorEnumType partySector);
    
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
    com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType xgetPartyIndustry();
    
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
    void xsetPartyIndustry(com.cibeg.www.esb.common.v7_0.enums.PartyIndustryEnumType partyIndustry);
    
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
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType getRelationshipMgr();
    
    /**
     * True if has "RelationshipMgr" element
     */
    boolean isSetRelationshipMgr();
    
    /**
     * Sets the "RelationshipMgr" element
     */
    void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType relationshipMgr);
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType addNewRelationshipMgr();
    
    /**
     * Unsets the "RelationshipMgr" element
     */
    void unsetRelationshipMgr();
    
    /**
     * Gets array of all "OtherRelationshipMgr" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType[] getOtherRelationshipMgrArray();
    
    /**
     * Gets ith "OtherRelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType getOtherRelationshipMgrArray(int i);
    
    /**
     * Returns number of "OtherRelationshipMgr" element
     */
    int sizeOfOtherRelationshipMgrArray();
    
    /**
     * Sets array of all "OtherRelationshipMgr" element
     */
    void setOtherRelationshipMgrArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType[] otherRelationshipMgrArray);
    
    /**
     * Sets ith "OtherRelationshipMgr" element
     */
    void setOtherRelationshipMgrArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType otherRelationshipMgr);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OtherRelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType insertNewOtherRelationshipMgr(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OtherRelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RelationshipMgrType addNewOtherRelationshipMgr();
    
    /**
     * Removes the ith "OtherRelationshipMgr" element
     */
    void removeOtherRelationshipMgr(int i);
    
    /**
     * Gets the "OrgPartyData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType getOrgPartyData();
    
    /**
     * True if has "OrgPartyData" element
     */
    boolean isSetOrgPartyData();
    
    /**
     * Sets the "OrgPartyData" element
     */
    void setOrgPartyData(com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType orgPartyData);
    
    /**
     * Appends and returns a new empty "OrgPartyData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.OrgPartyDataType addNewOrgPartyData();
    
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
     * Gets array of all "TaxIdent" elements
     */
    java.lang.String[] getTaxIdentArray();
    
    /**
     * Gets ith "TaxIdent" element
     */
    java.lang.String getTaxIdentArray(int i);
    
    /**
     * Gets (as xml) array of all "TaxIdent" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[] xgetTaxIdentArray();
    
    /**
     * Gets (as xml) ith "TaxIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetTaxIdentArray(int i);
    
    /**
     * Returns number of "TaxIdent" element
     */
    int sizeOfTaxIdentArray();
    
    /**
     * Sets array of all "TaxIdent" element
     */
    void setTaxIdentArray(java.lang.String[] taxIdentArray);
    
    /**
     * Sets ith "TaxIdent" element
     */
    void setTaxIdentArray(int i, java.lang.String taxIdent);
    
    /**
     * Sets (as xml) array of all "TaxIdent" element
     */
    void xsetTaxIdentArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type[] taxIdentArray);
    
    /**
     * Sets (as xml) ith "TaxIdent" element
     */
    void xsetTaxIdentArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type taxIdent);
    
    /**
     * Inserts the value as the ith "TaxIdent" element
     */
    void insertTaxIdent(int i, java.lang.String taxIdent);
    
    /**
     * Appends the value as the last "TaxIdent" element
     */
    void addTaxIdent(java.lang.String taxIdent);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TaxIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type insertNewTaxIdent(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TaxIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type addNewTaxIdent();
    
    /**
     * Removes the ith "TaxIdent" element
     */
    void removeTaxIdent(int i);
    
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
     * Gets array of all "RelatedParty" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType[] getRelatedPartyArray();
    
    /**
     * Gets ith "RelatedParty" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType getRelatedPartyArray(int i);
    
    /**
     * Returns number of "RelatedParty" element
     */
    int sizeOfRelatedPartyArray();
    
    /**
     * Sets array of all "RelatedParty" element
     */
    void setRelatedPartyArray(com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType[] relatedPartyArray);
    
    /**
     * Sets ith "RelatedParty" element
     */
    void setRelatedPartyArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType relatedParty);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedParty" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType insertNewRelatedParty(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedParty" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.RelatedPartyType addNewRelatedParty();
    
    /**
     * Removes the ith "RelatedParty" element
     */
    void removeRelatedParty(int i);
    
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
    com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType xgetOccupationalStat();
    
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
    void xsetOccupationalStat(com.cibeg.www.esb.common.v7_0.enums.OccupationalStatEnumType occupationalStat);
    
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
    com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType getReferenceList();
    
    /**
     * True if has "ReferenceList" element
     */
    boolean isSetReferenceList();
    
    /**
     * Sets the "ReferenceList" element
     */
    void setReferenceList(com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType referenceList);
    
    /**
     * Appends and returns a new empty "ReferenceList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ReferenceListType addNewReferenceList();
    
    /**
     * Unsets the "ReferenceList" element
     */
    void unsetReferenceList();
    
    /**
     * Gets the "PartySegment" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType getPartySegment();
    
    /**
     * True if has "PartySegment" element
     */
    boolean isSetPartySegment();
    
    /**
     * Sets the "PartySegment" element
     */
    void setPartySegment(com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType partySegment);
    
    /**
     * Appends and returns a new empty "PartySegment" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartySegmentType addNewPartySegment();
    
    /**
     * Unsets the "PartySegment" element
     */
    void unsetPartySegment();
    
    /**
     * Gets the "PartyMIDASIdent" element
     */
    java.lang.String getPartyMIDASIdent();
    
    /**
     * Gets (as xml) the "PartyMIDASIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetPartyMIDASIdent();
    
    /**
     * True if has "PartyMIDASIdent" element
     */
    boolean isSetPartyMIDASIdent();
    
    /**
     * Sets the "PartyMIDASIdent" element
     */
    void setPartyMIDASIdent(java.lang.String partyMIDASIdent);
    
    /**
     * Sets (as xml) the "PartyMIDASIdent" element
     */
    void xsetPartyMIDASIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type partyMIDASIdent);
    
    /**
     * Unsets the "PartyMIDASIdent" element
     */
    void unsetPartyMIDASIdent();
    
    /**
     * Gets the "RetailPartyGroup" element
     */
    java.lang.String getRetailPartyGroup();
    
    /**
     * Gets (as xml) the "RetailPartyGroup" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type xgetRetailPartyGroup();
    
    /**
     * True if has "RetailPartyGroup" element
     */
    boolean isSetRetailPartyGroup();
    
    /**
     * Sets the "RetailPartyGroup" element
     */
    void setRetailPartyGroup(java.lang.String retailPartyGroup);
    
    /**
     * Sets (as xml) the "RetailPartyGroup" element
     */
    void xsetRetailPartyGroup(com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type retailPartyGroup);
    
    /**
     * Unsets the "RetailPartyGroup" element
     */
    void unsetRetailPartyGroup();
    
    /**
     * Gets array of all "JoinPartyInfoDetails" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType[] getJoinPartyInfoDetailsArray();
    
    /**
     * Gets ith "JoinPartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType getJoinPartyInfoDetailsArray(int i);
    
    /**
     * Returns number of "JoinPartyInfoDetails" element
     */
    int sizeOfJoinPartyInfoDetailsArray();
    
    /**
     * Sets array of all "JoinPartyInfoDetails" element
     */
    void setJoinPartyInfoDetailsArray(com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType[] joinPartyInfoDetailsArray);
    
    /**
     * Sets ith "JoinPartyInfoDetails" element
     */
    void setJoinPartyInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType joinPartyInfoDetails);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "JoinPartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType insertNewJoinPartyInfoDetails(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "JoinPartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.JoinPartyInfoDetailsType addNewJoinPartyInfoDetails();
    
    /**
     * Removes the ith "JoinPartyInfoDetails" element
     */
    void removeJoinPartyInfoDetails(int i);
    
    /**
     * Gets array of all "Signatory" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType[] getSignatoryArray();
    
    /**
     * Gets ith "Signatory" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType getSignatoryArray(int i);
    
    /**
     * Returns number of "Signatory" element
     */
    int sizeOfSignatoryArray();
    
    /**
     * Sets array of all "Signatory" element
     */
    void setSignatoryArray(com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType[] signatoryArray);
    
    /**
     * Sets ith "Signatory" element
     */
    void setSignatoryArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType signatory);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Signatory" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType insertNewSignatory(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Signatory" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SignatoryType addNewSignatory();
    
    /**
     * Removes the ith "Signatory" element
     */
    void removeSignatory(int i);
    
    /**
     * Gets the "DependentNum" element
     */
    java.lang.String getDependentNum();
    
    /**
     * Gets (as xml) the "DependentNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetDependentNum();
    
    /**
     * True if has "DependentNum" element
     */
    boolean isSetDependentNum();
    
    /**
     * Sets the "DependentNum" element
     */
    void setDependentNum(java.lang.String dependentNum);
    
    /**
     * Sets (as xml) the "DependentNum" element
     */
    void xsetDependentNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type dependentNum);
    
    /**
     * Unsets the "DependentNum" element
     */
    void unsetDependentNum();
    
    /**
     * Gets array of all "PartyInterest" elements
     */
    java.lang.String[] getPartyInterestArray();
    
    /**
     * Gets ith "PartyInterest" element
     */
    java.lang.String getPartyInterestArray(int i);
    
    /**
     * Gets (as xml) array of all "PartyInterest" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetPartyInterestArray();
    
    /**
     * Gets (as xml) ith "PartyInterest" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPartyInterestArray(int i);
    
    /**
     * Returns number of "PartyInterest" element
     */
    int sizeOfPartyInterestArray();
    
    /**
     * Sets array of all "PartyInterest" element
     */
    void setPartyInterestArray(java.lang.String[] partyInterestArray);
    
    /**
     * Sets ith "PartyInterest" element
     */
    void setPartyInterestArray(int i, java.lang.String partyInterest);
    
    /**
     * Sets (as xml) array of all "PartyInterest" element
     */
    void xsetPartyInterestArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] partyInterestArray);
    
    /**
     * Sets (as xml) ith "PartyInterest" element
     */
    void xsetPartyInterestArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type partyInterest);
    
    /**
     * Inserts the value as the ith "PartyInterest" element
     */
    void insertPartyInterest(int i, java.lang.String partyInterest);
    
    /**
     * Appends the value as the last "PartyInterest" element
     */
    void addPartyInterest(java.lang.String partyInterest);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyInterest" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewPartyInterest(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyInterest" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewPartyInterest();
    
    /**
     * Removes the ith "PartyInterest" element
     */
    void removePartyInterest(int i);
    
    /**
     * Gets array of all "PartyFurtherDetails" elements
     */
    java.lang.String[] getPartyFurtherDetailsArray();
    
    /**
     * Gets ith "PartyFurtherDetails" element
     */
    java.lang.String getPartyFurtherDetailsArray(int i);
    
    /**
     * Gets (as xml) array of all "PartyFurtherDetails" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetPartyFurtherDetailsArray();
    
    /**
     * Gets (as xml) ith "PartyFurtherDetails" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPartyFurtherDetailsArray(int i);
    
    /**
     * Returns number of "PartyFurtherDetails" element
     */
    int sizeOfPartyFurtherDetailsArray();
    
    /**
     * Sets array of all "PartyFurtherDetails" element
     */
    void setPartyFurtherDetailsArray(java.lang.String[] partyFurtherDetailsArray);
    
    /**
     * Sets ith "PartyFurtherDetails" element
     */
    void setPartyFurtherDetailsArray(int i, java.lang.String partyFurtherDetails);
    
    /**
     * Sets (as xml) array of all "PartyFurtherDetails" element
     */
    void xsetPartyFurtherDetailsArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] partyFurtherDetailsArray);
    
    /**
     * Sets (as xml) ith "PartyFurtherDetails" element
     */
    void xsetPartyFurtherDetailsArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type partyFurtherDetails);
    
    /**
     * Inserts the value as the ith "PartyFurtherDetails" element
     */
    void insertPartyFurtherDetails(int i, java.lang.String partyFurtherDetails);
    
    /**
     * Appends the value as the last "PartyFurtherDetails" element
     */
    void addPartyFurtherDetails(java.lang.String partyFurtherDetails);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyFurtherDetails" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewPartyFurtherDetails(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyFurtherDetails" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewPartyFurtherDetails();
    
    /**
     * Removes the ith "PartyFurtherDetails" element
     */
    void removePartyFurtherDetails(int i);
    
    /**
     * Gets array of all "PastTimes" elements
     */
    java.lang.String[] getPastTimesArray();
    
    /**
     * Gets ith "PastTimes" element
     */
    java.lang.String getPastTimesArray(int i);
    
    /**
     * Gets (as xml) array of all "PastTimes" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] xgetPastTimesArray();
    
    /**
     * Gets (as xml) ith "PastTimes" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPastTimesArray(int i);
    
    /**
     * Returns number of "PastTimes" element
     */
    int sizeOfPastTimesArray();
    
    /**
     * Sets array of all "PastTimes" element
     */
    void setPastTimesArray(java.lang.String[] pastTimesArray);
    
    /**
     * Sets ith "PastTimes" element
     */
    void setPastTimesArray(int i, java.lang.String pastTimes);
    
    /**
     * Sets (as xml) array of all "PastTimes" element
     */
    void xsetPastTimesArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type[] pastTimesArray);
    
    /**
     * Sets (as xml) ith "PastTimes" element
     */
    void xsetPastTimesArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type pastTimes);
    
    /**
     * Inserts the value as the ith "PastTimes" element
     */
    void insertPastTimes(int i, java.lang.String pastTimes);
    
    /**
     * Appends the value as the last "PastTimes" element
     */
    void addPastTimes(java.lang.String pastTimes);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PastTimes" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type insertNewPastTimes(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PastTimes" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type addNewPastTimes();
    
    /**
     * Removes the ith "PastTimes" element
     */
    void removePastTimes(int i);
    
    /**
     * Gets the "KYCDocInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType getKYCDocInfo();
    
    /**
     * True if has "KYCDocInfo" element
     */
    boolean isSetKYCDocInfo();
    
    /**
     * Sets the "KYCDocInfo" element
     */
    void setKYCDocInfo(com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType kycDocInfo);
    
    /**
     * Appends and returns a new empty "KYCDocInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.KYCDocInfoType addNewKYCDocInfo();
    
    /**
     * Unsets the "KYCDocInfo" element
     */
    void unsetKYCDocInfo();
    
    /**
     * Gets the "IssueCheqInd" element
     */
    boolean getIssueCheqInd();
    
    /**
     * Gets (as xml) the "IssueCheqInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIssueCheqInd();
    
    /**
     * True if has "IssueCheqInd" element
     */
    boolean isSetIssueCheqInd();
    
    /**
     * Sets the "IssueCheqInd" element
     */
    void setIssueCheqInd(boolean issueCheqInd);
    
    /**
     * Sets (as xml) the "IssueCheqInd" element
     */
    void xsetIssueCheqInd(org.apache.xmlbeans.XmlBoolean issueCheqInd);
    
    /**
     * Unsets the "IssueCheqInd" element
     */
    void unsetIssueCheqInd();
    
    /**
     * Gets array of all "VisibilityInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType[] getVisibilityInfoArray();
    
    /**
     * Gets ith "VisibilityInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType getVisibilityInfoArray(int i);
    
    /**
     * Returns number of "VisibilityInfo" element
     */
    int sizeOfVisibilityInfoArray();
    
    /**
     * Sets array of all "VisibilityInfo" element
     */
    void setVisibilityInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType[] visibilityInfoArray);
    
    /**
     * Sets ith "VisibilityInfo" element
     */
    void setVisibilityInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType visibilityInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "VisibilityInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType insertNewVisibilityInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "VisibilityInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.VisibilityInfoType addNewVisibilityInfo();
    
    /**
     * Removes the ith "VisibilityInfo" element
     */
    void removeVisibilityInfo(int i);
    
    /**
     * Gets array of all "VisibilityFormerType" elements
     */
    java.lang.String[] getVisibilityFormerTypeArray();
    
    /**
     * Gets ith "VisibilityFormerType" element
     */
    java.lang.String getVisibilityFormerTypeArray(int i);
    
    /**
     * Gets (as xml) array of all "VisibilityFormerType" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] xgetVisibilityFormerTypeArray();
    
    /**
     * Gets (as xml) ith "VisibilityFormerType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetVisibilityFormerTypeArray(int i);
    
    /**
     * Returns number of "VisibilityFormerType" element
     */
    int sizeOfVisibilityFormerTypeArray();
    
    /**
     * Sets array of all "VisibilityFormerType" element
     */
    void setVisibilityFormerTypeArray(java.lang.String[] visibilityFormerTypeArray);
    
    /**
     * Sets ith "VisibilityFormerType" element
     */
    void setVisibilityFormerTypeArray(int i, java.lang.String visibilityFormerType);
    
    /**
     * Sets (as xml) array of all "VisibilityFormerType" element
     */
    void xsetVisibilityFormerTypeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] visibilityFormerTypeArray);
    
    /**
     * Sets (as xml) ith "VisibilityFormerType" element
     */
    void xsetVisibilityFormerTypeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type visibilityFormerType);
    
    /**
     * Inserts the value as the ith "VisibilityFormerType" element
     */
    void insertVisibilityFormerType(int i, java.lang.String visibilityFormerType);
    
    /**
     * Appends the value as the last "VisibilityFormerType" element
     */
    void addVisibilityFormerType(java.lang.String visibilityFormerType);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "VisibilityFormerType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type insertNewVisibilityFormerType(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "VisibilityFormerType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type addNewVisibilityFormerType();
    
    /**
     * Removes the ith "VisibilityFormerType" element
     */
    void removeVisibilityFormerType(int i);
    
    /**
     * Gets the "UpdateCRMInd" element
     */
    boolean getUpdateCRMInd();
    
    /**
     * Gets (as xml) the "UpdateCRMInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetUpdateCRMInd();
    
    /**
     * True if has "UpdateCRMInd" element
     */
    boolean isSetUpdateCRMInd();
    
    /**
     * Sets the "UpdateCRMInd" element
     */
    void setUpdateCRMInd(boolean updateCRMInd);
    
    /**
     * Sets (as xml) the "UpdateCRMInd" element
     */
    void xsetUpdateCRMInd(org.apache.xmlbeans.XmlBoolean updateCRMInd);
    
    /**
     * Unsets the "UpdateCRMInd" element
     */
    void unsetUpdateCRMInd();
    
    /**
     * Gets the "ParentID" element
     */
    java.lang.String getParentID();
    
    /**
     * Gets (as xml) the "ParentID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetParentID();
    
    /**
     * True if has "ParentID" element
     */
    boolean isSetParentID();
    
    /**
     * Sets the "ParentID" element
     */
    void setParentID(java.lang.String parentID);
    
    /**
     * Sets (as xml) the "ParentID" element
     */
    void xsetParentID(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type parentID);
    
    /**
     * Unsets the "ParentID" element
     */
    void unsetParentID();
    
    /**
     * Gets the "SwiftID" element
     */
    java.lang.String getSwiftID();
    
    /**
     * Gets (as xml) the "SwiftID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetSwiftID();
    
    /**
     * True if has "SwiftID" element
     */
    boolean isSetSwiftID();
    
    /**
     * Sets the "SwiftID" element
     */
    void setSwiftID(java.lang.String swiftID);
    
    /**
     * Sets (as xml) the "SwiftID" element
     */
    void xsetSwiftID(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type swiftID);
    
    /**
     * Unsets the "SwiftID" element
     */
    void unsetSwiftID();
    
    /**
     * Gets the "BankFlag" element
     */
    boolean getBankFlag();
    
    /**
     * Gets (as xml) the "BankFlag" element
     */
    org.apache.xmlbeans.XmlBoolean xgetBankFlag();
    
    /**
     * True if has "BankFlag" element
     */
    boolean isSetBankFlag();
    
    /**
     * Sets the "BankFlag" element
     */
    void setBankFlag(boolean bankFlag);
    
    /**
     * Sets (as xml) the "BankFlag" element
     */
    void xsetBankFlag(org.apache.xmlbeans.XmlBoolean bankFlag);
    
    /**
     * Unsets the "BankFlag" element
     */
    void unsetBankFlag();
    
    /**
     * Gets the "AltNo" element
     */
    java.lang.String getAltNo();
    
    /**
     * Gets (as xml) the "AltNo" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetAltNo();
    
    /**
     * True if has "AltNo" element
     */
    boolean isSetAltNo();
    
    /**
     * Sets the "AltNo" element
     */
    void setAltNo(java.lang.String altNo);
    
    /**
     * Sets (as xml) the "AltNo" element
     */
    void xsetAltNo(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type altNo);
    
    /**
     * Unsets the "AltNo" element
     */
    void unsetAltNo();
    
    /**
     * Gets array of all "CodeWords" elements
     */
    java.lang.String[] getCodeWordsArray();
    
    /**
     * Gets ith "CodeWords" element
     */
    java.lang.String getCodeWordsArray(int i);
    
    /**
     * Gets (as xml) array of all "CodeWords" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] xgetCodeWordsArray();
    
    /**
     * Gets (as xml) ith "CodeWords" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCodeWordsArray(int i);
    
    /**
     * Returns number of "CodeWords" element
     */
    int sizeOfCodeWordsArray();
    
    /**
     * Sets array of all "CodeWords" element
     */
    void setCodeWordsArray(java.lang.String[] codeWordsArray);
    
    /**
     * Sets ith "CodeWords" element
     */
    void setCodeWordsArray(int i, java.lang.String codeWords);
    
    /**
     * Sets (as xml) array of all "CodeWords" element
     */
    void xsetCodeWordsArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type[] codeWordsArray);
    
    /**
     * Sets (as xml) ith "CodeWords" element
     */
    void xsetCodeWordsArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type codeWords);
    
    /**
     * Inserts the value as the ith "CodeWords" element
     */
    void insertCodeWords(int i, java.lang.String codeWords);
    
    /**
     * Appends the value as the last "CodeWords" element
     */
    void addCodeWords(java.lang.String codeWords);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CodeWords" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type insertNewCodeWords(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CodeWords" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type addNewCodeWords();
    
    /**
     * Removes the ith "CodeWords" element
     */
    void removeCodeWords(int i);
    
    /**
     * Gets the "ChildGender" element
     */
    java.lang.String getChildGender();
    
    /**
     * Gets (as xml) the "ChildGender" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetChildGender();
    
    /**
     * True if has "ChildGender" element
     */
    boolean isSetChildGender();
    
    /**
     * Sets the "ChildGender" element
     */
    void setChildGender(java.lang.String childGender);
    
    /**
     * Sets (as xml) the "ChildGender" element
     */
    void xsetChildGender(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type childGender);
    
    /**
     * Unsets the "ChildGender" element
     */
    void unsetChildGender();
    
    /**
     * Gets the "ChildTitle" element
     */
    java.lang.String getChildTitle();
    
    /**
     * Gets (as xml) the "ChildTitle" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetChildTitle();
    
    /**
     * True if has "ChildTitle" element
     */
    boolean isSetChildTitle();
    
    /**
     * Sets the "ChildTitle" element
     */
    void setChildTitle(java.lang.String childTitle);
    
    /**
     * Sets (as xml) the "ChildTitle" element
     */
    void xsetChildTitle(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type childTitle);
    
    /**
     * Unsets the "ChildTitle" element
     */
    void unsetChildTitle();
    
    /**
     * Gets the "FTGroup" element
     */
    java.lang.String getFTGroup();
    
    /**
     * Gets (as xml) the "FTGroup" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetFTGroup();
    
    /**
     * True if has "FTGroup" element
     */
    boolean isSetFTGroup();
    
    /**
     * Sets the "FTGroup" element
     */
    void setFTGroup(java.lang.String ftGroup);
    
    /**
     * Sets (as xml) the "FTGroup" element
     */
    void xsetFTGroup(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type ftGroup);
    
    /**
     * Unsets the "FTGroup" element
     */
    void unsetFTGroup();
    
    /**
     * Gets the "PartyLiability" element
     */
    java.lang.String getPartyLiability();
    
    /**
     * Gets (as xml) the "PartyLiability" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetPartyLiability();
    
    /**
     * True if has "PartyLiability" element
     */
    boolean isSetPartyLiability();
    
    /**
     * Sets the "PartyLiability" element
     */
    void setPartyLiability(java.lang.String partyLiability);
    
    /**
     * Sets (as xml) the "PartyLiability" element
     */
    void xsetPartyLiability(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type partyLiability);
    
    /**
     * Unsets the "PartyLiability" element
     */
    void unsetPartyLiability();
    
    /**
     * Gets the "CustPrps" element
     */
    java.lang.String getCustPrps();
    
    /**
     * Gets (as xml) the "CustPrps" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCustPrps();
    
    /**
     * True if has "CustPrps" element
     */
    boolean isSetCustPrps();
    
    /**
     * Sets the "CustPrps" element
     */
    void setCustPrps(java.lang.String custPrps);
    
    /**
     * Sets (as xml) the "CustPrps" element
     */
    void xsetCustPrps(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type custPrps);
    
    /**
     * Unsets the "CustPrps" element
     */
    void unsetCustPrps();
    
    /**
     * Gets array of all "FatcaStatus" elements
     */
    java.lang.String[] getFatcaStatusArray();
    
    /**
     * Gets ith "FatcaStatus" element
     */
    java.lang.String getFatcaStatusArray(int i);
    
    /**
     * Gets (as xml) array of all "FatcaStatus" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type[] xgetFatcaStatusArray();
    
    /**
     * Gets (as xml) ith "FatcaStatus" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type xgetFatcaStatusArray(int i);
    
    /**
     * Returns number of "FatcaStatus" element
     */
    int sizeOfFatcaStatusArray();
    
    /**
     * Sets array of all "FatcaStatus" element
     */
    void setFatcaStatusArray(java.lang.String[] fatcaStatusArray);
    
    /**
     * Sets ith "FatcaStatus" element
     */
    void setFatcaStatusArray(int i, java.lang.String fatcaStatus);
    
    /**
     * Sets (as xml) array of all "FatcaStatus" element
     */
    void xsetFatcaStatusArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type[] fatcaStatusArray);
    
    /**
     * Sets (as xml) ith "FatcaStatus" element
     */
    void xsetFatcaStatusArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type fatcaStatus);
    
    /**
     * Inserts the value as the ith "FatcaStatus" element
     */
    void insertFatcaStatus(int i, java.lang.String fatcaStatus);
    
    /**
     * Appends the value as the last "FatcaStatus" element
     */
    void addFatcaStatus(java.lang.String fatcaStatus);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FatcaStatus" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type insertNewFatcaStatus(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FatcaStatus" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC7Type addNewFatcaStatus();
    
    /**
     * Removes the ith "FatcaStatus" element
     */
    void removeFatcaStatus(int i);
    
    /**
     * Gets the "USSTO" element
     */
    boolean getUSSTO();
    
    /**
     * Gets (as xml) the "USSTO" element
     */
    org.apache.xmlbeans.XmlBoolean xgetUSSTO();
    
    /**
     * True if has "USSTO" element
     */
    boolean isSetUSSTO();
    
    /**
     * Sets the "USSTO" element
     */
    void setUSSTO(boolean ussto);
    
    /**
     * Sets (as xml) the "USSTO" element
     */
    void xsetUSSTO(org.apache.xmlbeans.XmlBoolean ussto);
    
    /**
     * Unsets the "USSTO" element
     */
    void unsetUSSTO();
    
    /**
     * Gets the "IncCountry" element
     */
    java.lang.String getIncCountry();
    
    /**
     * Gets (as xml) the "IncCountry" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetIncCountry();
    
    /**
     * True if has "IncCountry" element
     */
    boolean isSetIncCountry();
    
    /**
     * Sets the "IncCountry" element
     */
    void setIncCountry(java.lang.String incCountry);
    
    /**
     * Sets (as xml) the "IncCountry" element
     */
    void xsetIncCountry(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type incCountry);
    
    /**
     * Unsets the "IncCountry" element
     */
    void unsetIncCountry();
    
    /**
     * Gets the "DBAName" element
     */
    java.lang.String getDBAName();
    
    /**
     * Gets (as xml) the "DBAName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetDBAName();
    
    /**
     * True if has "DBAName" element
     */
    boolean isSetDBAName();
    
    /**
     * Sets the "DBAName" element
     */
    void setDBAName(java.lang.String dbaName);
    
    /**
     * Sets (as xml) the "DBAName" element
     */
    void xsetDBAName(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type dbaName);
    
    /**
     * Unsets the "DBAName" element
     */
    void unsetDBAName();
    
    /**
     * Gets the "EntityType" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType.Enum getEntityType();
    
    /**
     * Gets (as xml) the "EntityType" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType xgetEntityType();
    
    /**
     * True if has "EntityType" element
     */
    boolean isSetEntityType();
    
    /**
     * Sets the "EntityType" element
     */
    void setEntityType(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType.Enum entityType);
    
    /**
     * Sets (as xml) the "EntityType" element
     */
    void xsetEntityType(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType entityType);
    
    /**
     * Unsets the "EntityType" element
     */
    void unsetEntityType();
    
    /**
     * Gets the "PartyRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType getPartyRemarks();
    
    /**
     * True if has "PartyRemarks" element
     */
    boolean isSetPartyRemarks();
    
    /**
     * Sets the "PartyRemarks" element
     */
    void setPartyRemarks(com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType partyRemarks);
    
    /**
     * Appends and returns a new empty "PartyRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType addNewPartyRemarks();
    
    /**
     * Unsets the "PartyRemarks" element
     */
    void unsetPartyRemarks();
    
    /**
     * Gets the "PartyOpenDt" element
     */
    java.util.Calendar getPartyOpenDt();
    
    /**
     * Gets (as xml) the "PartyOpenDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetPartyOpenDt();
    
    /**
     * True if has "PartyOpenDt" element
     */
    boolean isSetPartyOpenDt();
    
    /**
     * Sets the "PartyOpenDt" element
     */
    void setPartyOpenDt(java.util.Calendar partyOpenDt);
    
    /**
     * Sets (as xml) the "PartyOpenDt" element
     */
    void xsetPartyOpenDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType partyOpenDt);
    
    /**
     * Unsets the "PartyOpenDt" element
     */
    void unsetPartyOpenDt();
    
    /**
     * Gets the "BlindIlliterateInd" element
     */
    java.lang.String getBlindIlliterateInd();
    
    /**
     * Gets (as xml) the "BlindIlliterateInd" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type xgetBlindIlliterateInd();
    
    /**
     * True if has "BlindIlliterateInd" element
     */
    boolean isSetBlindIlliterateInd();
    
    /**
     * Sets the "BlindIlliterateInd" element
     */
    void setBlindIlliterateInd(java.lang.String blindIlliterateInd);
    
    /**
     * Sets (as xml) the "BlindIlliterateInd" element
     */
    void xsetBlindIlliterateInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type blindIlliterateInd);
    
    /**
     * Unsets the "BlindIlliterateInd" element
     */
    void unsetBlindIlliterateInd();
    
    /**
     * Gets array of all "PartyRating" elements
     */
    java.lang.String[] getPartyRatingArray();
    
    /**
     * Gets ith "PartyRating" element
     */
    java.lang.String getPartyRatingArray(int i);
    
    /**
     * Gets (as xml) array of all "PartyRating" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] xgetPartyRatingArray();
    
    /**
     * Gets (as xml) ith "PartyRating" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetPartyRatingArray(int i);
    
    /**
     * Returns number of "PartyRating" element
     */
    int sizeOfPartyRatingArray();
    
    /**
     * Sets array of all "PartyRating" element
     */
    void setPartyRatingArray(java.lang.String[] partyRatingArray);
    
    /**
     * Sets ith "PartyRating" element
     */
    void setPartyRatingArray(int i, java.lang.String partyRating);
    
    /**
     * Sets (as xml) array of all "PartyRating" element
     */
    void xsetPartyRatingArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type[] partyRatingArray);
    
    /**
     * Sets (as xml) ith "PartyRating" element
     */
    void xsetPartyRatingArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type partyRating);
    
    /**
     * Inserts the value as the ith "PartyRating" element
     */
    void insertPartyRating(int i, java.lang.String partyRating);
    
    /**
     * Appends the value as the last "PartyRating" element
     */
    void addPartyRating(java.lang.String partyRating);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyRating" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type insertNewPartyRating(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyRating" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type addNewPartyRating();
    
    /**
     * Removes the ith "PartyRating" element
     */
    void removePartyRating(int i);
    
    /**
     * Gets the "CBERef" element
     */
    java.lang.String getCBERef();
    
    /**
     * Gets (as xml) the "CBERef" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCBERef();
    
    /**
     * True if has "CBERef" element
     */
    boolean isSetCBERef();
    
    /**
     * Sets the "CBERef" element
     */
    void setCBERef(java.lang.String cbeRef);
    
    /**
     * Sets (as xml) the "CBERef" element
     */
    void xsetCBERef(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type cbeRef);
    
    /**
     * Unsets the "CBERef" element
     */
    void unsetCBERef();
    
    /**
     * Gets the "PartyTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit getPartyTrnLimit();
    
    /**
     * True if has "PartyTrnLimit" element
     */
    boolean isSetPartyTrnLimit();
    
    /**
     * Sets the "PartyTrnLimit" element
     */
    void setPartyTrnLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit partyTrnLimit);
    
    /**
     * Appends and returns a new empty "PartyTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit addNewPartyTrnLimit();
    
    /**
     * Unsets the "PartyTrnLimit" element
     */
    void unsetPartyTrnLimit();
    
    /**
     * Gets the "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit getAcctTrnLimit();
    
    /**
     * True if has "AcctTrnLimit" element
     */
    boolean isSetAcctTrnLimit();
    
    /**
     * Sets the "AcctTrnLimit" element
     */
    void setAcctTrnLimit(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit acctTrnLimit);
    
    /**
     * Appends and returns a new empty "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimit addNewAcctTrnLimit();
    
    /**
     * Unsets the "AcctTrnLimit" element
     */
    void unsetAcctTrnLimit();
    
    /**
     * Gets the "MailAddr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType getMailAddr();
    
    /**
     * True if has "MailAddr" element
     */
    boolean isSetMailAddr();
    
    /**
     * Sets the "MailAddr" element
     */
    void setMailAddr(com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType mailAddr);
    
    /**
     * Appends and returns a new empty "MailAddr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.MailAddrType addNewMailAddr();
    
    /**
     * Unsets the "MailAddr" element
     */
    void unsetMailAddr();
    
    /**
     * Gets array of all "ResidenceInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType[] getResidenceInfoArray();
    
    /**
     * Gets ith "ResidenceInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType getResidenceInfoArray(int i);
    
    /**
     * Returns number of "ResidenceInfo" element
     */
    int sizeOfResidenceInfoArray();
    
    /**
     * Sets array of all "ResidenceInfo" element
     */
    void setResidenceInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType[] residenceInfoArray);
    
    /**
     * Sets ith "ResidenceInfo" element
     */
    void setResidenceInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType residenceInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ResidenceInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType insertNewResidenceInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ResidenceInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ResidenceInfoType addNewResidenceInfo();
    
    /**
     * Removes the ith "ResidenceInfo" element
     */
    void removeResidenceInfo(int i);
    
    /**
     * Gets the "ParentInd" element
     */
    java.lang.String getParentInd();
    
    /**
     * Gets (as xml) the "ParentInd" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type xgetParentInd();
    
    /**
     * True if has "ParentInd" element
     */
    boolean isSetParentInd();
    
    /**
     * Sets the "ParentInd" element
     */
    void setParentInd(java.lang.String parentInd);
    
    /**
     * Sets (as xml) the "ParentInd" element
     */
    void xsetParentInd(com.cibeg.www.esb.common.v7_0.simpletypes.NC2Type parentInd);
    
    /**
     * Unsets the "ParentInd" element
     */
    void unsetParentInd();
    
    /**
     * Gets the "GreenCardInd" element
     */
    boolean getGreenCardInd();
    
    /**
     * Gets (as xml) the "GreenCardInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetGreenCardInd();
    
    /**
     * True if has "GreenCardInd" element
     */
    boolean isSetGreenCardInd();
    
    /**
     * Sets the "GreenCardInd" element
     */
    void setGreenCardInd(boolean greenCardInd);
    
    /**
     * Sets (as xml) the "GreenCardInd" element
     */
    void xsetGreenCardInd(org.apache.xmlbeans.XmlBoolean greenCardInd);
    
    /**
     * Unsets the "GreenCardInd" element
     */
    void unsetGreenCardInd();
    
    /**
     * Gets the "FatcaPartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType getFatcaPartyInfo();
    
    /**
     * True if has "FatcaPartyInfo" element
     */
    boolean isSetFatcaPartyInfo();
    
    /**
     * Sets the "FatcaPartyInfo" element
     */
    void setFatcaPartyInfo(com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType fatcaPartyInfo);
    
    /**
     * Appends and returns a new empty "FatcaPartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPartyInfoDetailsType addNewFatcaPartyInfo();
    
    /**
     * Unsets the "FatcaPartyInfo" element
     */
    void unsetFatcaPartyInfo();
    
    /**
     * Gets array of all "PartyPOAFatcaInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType[] getPartyPOAFatcaInfoArray();
    
    /**
     * Gets ith "PartyPOAFatcaInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType getPartyPOAFatcaInfoArray(int i);
    
    /**
     * Returns number of "PartyPOAFatcaInfo" element
     */
    int sizeOfPartyPOAFatcaInfoArray();
    
    /**
     * Sets array of all "PartyPOAFatcaInfo" element
     */
    void setPartyPOAFatcaInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType[] partyPOAFatcaInfoArray);
    
    /**
     * Sets ith "PartyPOAFatcaInfo" element
     */
    void setPartyPOAFatcaInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType partyPOAFatcaInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyPOAFatcaInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType insertNewPartyPOAFatcaInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyPOAFatcaInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType addNewPartyPOAFatcaInfo();
    
    /**
     * Removes the ith "PartyPOAFatcaInfo" element
     */
    void removePartyPOAFatcaInfo(int i);
    
    /**
     * Gets the "StaffRelation" element
     */
    java.lang.String getStaffRelation();
    
    /**
     * Gets (as xml) the "StaffRelation" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetStaffRelation();
    
    /**
     * True if has "StaffRelation" element
     */
    boolean isSetStaffRelation();
    
    /**
     * Sets the "StaffRelation" element
     */
    void setStaffRelation(java.lang.String staffRelation);
    
    /**
     * Sets (as xml) the "StaffRelation" element
     */
    void xsetStaffRelation(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type staffRelation);
    
    /**
     * Unsets the "StaffRelation" element
     */
    void unsetStaffRelation();
    
    /**
     * Gets array of all "ReverseRelationCode" elements
     */
    java.lang.String[] getReverseRelationCodeArray();
    
    /**
     * Gets ith "ReverseRelationCode" element
     */
    java.lang.String getReverseRelationCodeArray(int i);
    
    /**
     * Gets (as xml) array of all "ReverseRelationCode" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type[] xgetReverseRelationCodeArray();
    
    /**
     * Gets (as xml) ith "ReverseRelationCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetReverseRelationCodeArray(int i);
    
    /**
     * Returns number of "ReverseRelationCode" element
     */
    int sizeOfReverseRelationCodeArray();
    
    /**
     * Sets array of all "ReverseRelationCode" element
     */
    void setReverseRelationCodeArray(java.lang.String[] reverseRelationCodeArray);
    
    /**
     * Sets ith "ReverseRelationCode" element
     */
    void setReverseRelationCodeArray(int i, java.lang.String reverseRelationCode);
    
    /**
     * Sets (as xml) array of all "ReverseRelationCode" element
     */
    void xsetReverseRelationCodeArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type[] reverseRelationCodeArray);
    
    /**
     * Sets (as xml) ith "ReverseRelationCode" element
     */
    void xsetReverseRelationCodeArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type reverseRelationCode);
    
    /**
     * Inserts the value as the ith "ReverseRelationCode" element
     */
    void insertReverseRelationCode(int i, java.lang.String reverseRelationCode);
    
    /**
     * Appends the value as the last "ReverseRelationCode" element
     */
    void addReverseRelationCode(java.lang.String reverseRelationCode);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ReverseRelationCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type insertNewReverseRelationCode(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ReverseRelationCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type addNewReverseRelationCode();
    
    /**
     * Removes the ith "ReverseRelationCode" element
     */
    void removeReverseRelationCode(int i);
    
    /**
     * Gets the "CRInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType getCRInfo();
    
    /**
     * True if has "CRInfo" element
     */
    boolean isSetCRInfo();
    
    /**
     * Sets the "CRInfo" element
     */
    void setCRInfo(com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType crInfo);
    
    /**
     * Appends and returns a new empty "CRInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CRInfoType addNewCRInfo();
    
    /**
     * Unsets the "CRInfo" element
     */
    void unsetCRInfo();
    
    /**
     * Gets the "InsuranceMemo1" element
     */
    java.lang.String getInsuranceMemo1();
    
    /**
     * Gets (as xml) the "InsuranceMemo1" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetInsuranceMemo1();
    
    /**
     * True if has "InsuranceMemo1" element
     */
    boolean isSetInsuranceMemo1();
    
    /**
     * Sets the "InsuranceMemo1" element
     */
    void setInsuranceMemo1(java.lang.String insuranceMemo1);
    
    /**
     * Sets (as xml) the "InsuranceMemo1" element
     */
    void xsetInsuranceMemo1(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type insuranceMemo1);
    
    /**
     * Unsets the "InsuranceMemo1" element
     */
    void unsetInsuranceMemo1();
    
    /**
     * Gets the "InsuranceMemo2" element
     */
    java.lang.String getInsuranceMemo2();
    
    /**
     * Gets (as xml) the "InsuranceMemo2" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetInsuranceMemo2();
    
    /**
     * True if has "InsuranceMemo2" element
     */
    boolean isSetInsuranceMemo2();
    
    /**
     * Sets the "InsuranceMemo2" element
     */
    void setInsuranceMemo2(java.lang.String insuranceMemo2);
    
    /**
     * Sets (as xml) the "InsuranceMemo2" element
     */
    void xsetInsuranceMemo2(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type insuranceMemo2);
    
    /**
     * Unsets the "InsuranceMemo2" element
     */
    void unsetInsuranceMemo2();
    
    /**
     * Gets the "SignPartnerInd" element
     */
    boolean getSignPartnerInd();
    
    /**
     * Gets (as xml) the "SignPartnerInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSignPartnerInd();
    
    /**
     * True if has "SignPartnerInd" element
     */
    boolean isSetSignPartnerInd();
    
    /**
     * Sets the "SignPartnerInd" element
     */
    void setSignPartnerInd(boolean signPartnerInd);
    
    /**
     * Sets (as xml) the "SignPartnerInd" element
     */
    void xsetSignPartnerInd(org.apache.xmlbeans.XmlBoolean signPartnerInd);
    
    /**
     * Unsets the "SignPartnerInd" element
     */
    void unsetSignPartnerInd();
    
    /**
     * Gets the "CIBRiskLevel" element
     */
    java.lang.String getCIBRiskLevel();
    
    /**
     * Gets (as xml) the "CIBRiskLevel" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetCIBRiskLevel();
    
    /**
     * True if has "CIBRiskLevel" element
     */
    boolean isSetCIBRiskLevel();
    
    /**
     * Sets the "CIBRiskLevel" element
     */
    void setCIBRiskLevel(java.lang.String cibRiskLevel);
    
    /**
     * Sets (as xml) the "CIBRiskLevel" element
     */
    void xsetCIBRiskLevel(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type cibRiskLevel);
    
    /**
     * Unsets the "CIBRiskLevel" element
     */
    void unsetCIBRiskLevel();
    
    /**
     * Gets the "PoliticalExposed" element
     */
    java.lang.String getPoliticalExposed();
    
    /**
     * Gets (as xml) the "PoliticalExposed" element
     */
    org.apache.xmlbeans.XmlString xgetPoliticalExposed();
    
    /**
     * True if has "PoliticalExposed" element
     */
    boolean isSetPoliticalExposed();
    
    /**
     * Sets the "PoliticalExposed" element
     */
    void setPoliticalExposed(java.lang.String politicalExposed);
    
    /**
     * Sets (as xml) the "PoliticalExposed" element
     */
    void xsetPoliticalExposed(org.apache.xmlbeans.XmlString politicalExposed);
    
    /**
     * Unsets the "PoliticalExposed" element
     */
    void unsetPoliticalExposed();
    
    /**
     * Gets array of all "SubscriptionInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType[] getSubscriptionInfoArray();
    
    /**
     * Gets ith "SubscriptionInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType getSubscriptionInfoArray(int i);
    
    /**
     * Returns number of "SubscriptionInfo" element
     */
    int sizeOfSubscriptionInfoArray();
    
    /**
     * Sets array of all "SubscriptionInfo" element
     */
    void setSubscriptionInfoArray(com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType[] subscriptionInfoArray);
    
    /**
     * Sets ith "SubscriptionInfo" element
     */
    void setSubscriptionInfoArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType subscriptionInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SubscriptionInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType insertNewSubscriptionInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SubscriptionInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.SubscriptionInfoType addNewSubscriptionInfo();
    
    /**
     * Removes the ith "SubscriptionInfo" element
     */
    void removeSubscriptionInfo(int i);
    
    /**
     * Gets the "ComplexOwnership" element
     */
    java.lang.String getComplexOwnership();
    
    /**
     * Gets (as xml) the "ComplexOwnership" element
     */
    org.apache.xmlbeans.XmlString xgetComplexOwnership();
    
    /**
     * True if has "ComplexOwnership" element
     */
    boolean isSetComplexOwnership();
    
    /**
     * Sets the "ComplexOwnership" element
     */
    void setComplexOwnership(java.lang.String complexOwnership);
    
    /**
     * Sets (as xml) the "ComplexOwnership" element
     */
    void xsetComplexOwnership(org.apache.xmlbeans.XmlString complexOwnership);
    
    /**
     * Unsets the "ComplexOwnership" element
     */
    void unsetComplexOwnership();
    
    /**
     * Gets the "CorporatePartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType getCorporatePartyInfo();
    
    /**
     * True if has "CorporatePartyInfo" element
     */
    boolean isSetCorporatePartyInfo();
    
    /**
     * Sets the "CorporatePartyInfo" element
     */
    void setCorporatePartyInfo(com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType corporatePartyInfo);
    
    /**
     * Appends and returns a new empty "CorporatePartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CorporatePartyExtraInfoType addNewCorporatePartyInfo();
    
    /**
     * Unsets the "CorporatePartyInfo" element
     */
    void unsetCorporatePartyInfo();
    
    /**
     * Gets the "Action" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action.Enum getAction();
    
    /**
     * Gets (as xml) the "Action" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action xgetAction();
    
    /**
     * True if has "Action" element
     */
    boolean isSetAction();
    
    /**
     * Sets the "Action" element
     */
    void setAction(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action.Enum action);
    
    /**
     * Sets (as xml) the "Action" element
     */
    void xsetAction(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action action);
    
    /**
     * Unsets the "Action" element
     */
    void unsetAction();
    
    /**
     * Gets the "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType getControls();
    
    /**
     * True if has "Controls" element
     */
    boolean isSetControls();
    
    /**
     * Sets the "Controls" element
     */
    void setControls(com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType controls);
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType addNewControls();
    
    /**
     * Unsets the "Controls" element
     */
    void unsetControls();
    
    /**
     * An XML EntityType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType$EntityType.
     */
    public interface EntityType extends com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EntityType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("entitytype3be5elemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum ACTIVE = Enum.forString("ACTIVE");
        static final Enum PASSIVE = Enum.forString("PASSIVE");
        static final Enum FINANCIAL_INSTITUTION = Enum.forString("Financial Institution");
        
        static final int INT_ACTIVE = Enum.INT_ACTIVE;
        static final int INT_PASSIVE = Enum.INT_PASSIVE;
        static final int INT_FINANCIAL_INSTITUTION = Enum.INT_FINANCIAL_INSTITUTION;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType$EntityType.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_ACTIVE
         * Enum.forString(s); // returns the enum value for a string
         * Enum.forInt(i); // returns the enum value for an int
         * </pre>
         * Enumeration objects are immutable singleton objects that
         * can be compared using == object equality. They have no
         * public constructor. See the constants defined within this
         * class for all the valid values.
         */
        static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
        {
            /**
             * Returns the enum value for a string, or null if none.
             */
            public static Enum forString(java.lang.String s)
                { return (Enum)table.forString(s); }
            /**
             * Returns the enum value corresponding to an int, or null if none.
             */
            public static Enum forInt(int i)
                { return (Enum)table.forInt(i); }
            
            private Enum(java.lang.String s, int i)
                { super(s, i); }
            
            static final int INT_ACTIVE = 1;
            static final int INT_PASSIVE = 2;
            static final int INT_FINANCIAL_INSTITUTION = 3;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("ACTIVE", INT_ACTIVE),
                    new Enum("PASSIVE", INT_PASSIVE),
                    new Enum("Financial Institution", INT_FINANCIAL_INSTITUTION),
                }
            );
            private static final long serialVersionUID = 1L;
            private java.lang.Object readResolve() { return forInt(intValue()); } 
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.EntityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML Action(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType$Action.
     */
    public interface Action extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(Action.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("action7c0celemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum INDV = Enum.forString("INDV");
        static final Enum CORP = Enum.forString("CORP");
        
        static final int INT_INDV = Enum.INT_INDV;
        static final int INT_CORP = Enum.INT_CORP;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType$Action.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_INDV
         * Enum.forString(s); // returns the enum value for a string
         * Enum.forInt(i); // returns the enum value for an int
         * </pre>
         * Enumeration objects are immutable singleton objects that
         * can be compared using == object equality. They have no
         * public constructor. See the constants defined within this
         * class for all the valid values.
         */
        static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
        {
            /**
             * Returns the enum value for a string, or null if none.
             */
            public static Enum forString(java.lang.String s)
                { return (Enum)table.forString(s); }
            /**
             * Returns the enum value corresponding to an int, or null if none.
             */
            public static Enum forInt(int i)
                { return (Enum)table.forInt(i); }
            
            private Enum(java.lang.String s, int i)
                { super(s, i); }
            
            static final int INT_INDV = 1;
            static final int INT_CORP = 2;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("INDV", INT_INDV),
                    new Enum("CORP", INT_CORP),
                }
            );
            private static final long serialVersionUID = 1L;
            private java.lang.Object readResolve() { return forInt(intValue()); } 
        }
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType.Action) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
