/*
 * XML Type:  AccountInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account;


/**
 * An XML AccountInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public interface AccountInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("accountinfodetailstype67ectype");
    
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
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetAcctNum();
    
    /**
     * True if has "AcctNum" element
     */
    boolean isSetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type acctNum);
    
    /**
     * Unsets the "AcctNum" element
     */
    void unsetAcctNum();
    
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
     * Gets the "OpenDt" element
     */
    java.util.Calendar getOpenDt();
    
    /**
     * Gets (as xml) the "OpenDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetOpenDt();
    
    /**
     * True if has "OpenDt" element
     */
    boolean isSetOpenDt();
    
    /**
     * Sets the "OpenDt" element
     */
    void setOpenDt(java.util.Calendar openDt);
    
    /**
     * Sets (as xml) the "OpenDt" element
     */
    void xsetOpenDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType openDt);
    
    /**
     * Unsets the "OpenDt" element
     */
    void unsetOpenDt();
    
    /**
     * Gets the "CurCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType getCurCode();
    
    /**
     * True if has "CurCode" element
     */
    boolean isSetCurCode();
    
    /**
     * Sets the "CurCode" element
     */
    void setCurCode(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType curCode);
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType addNewCurCode();
    
    /**
     * Unsets the "CurCode" element
     */
    void unsetCurCode();
    
    /**
     * Gets array of all "AcctTitle" elements
     */
    java.lang.String[] getAcctTitleArray();
    
    /**
     * Gets ith "AcctTitle" element
     */
    java.lang.String getAcctTitleArray(int i);
    
    /**
     * Gets (as xml) array of all "AcctTitle" elements
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C255Type[] xgetAcctTitleArray();
    
    /**
     * Gets (as xml) ith "AcctTitle" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C255Type xgetAcctTitleArray(int i);
    
    /**
     * Returns number of "AcctTitle" element
     */
    int sizeOfAcctTitleArray();
    
    /**
     * Sets array of all "AcctTitle" element
     */
    void setAcctTitleArray(java.lang.String[] acctTitleArray);
    
    /**
     * Sets ith "AcctTitle" element
     */
    void setAcctTitleArray(int i, java.lang.String acctTitle);
    
    /**
     * Sets (as xml) array of all "AcctTitle" element
     */
    void xsetAcctTitleArray(com.cibeg.www.esb.common.v5_0.simpletypes.C255Type[] acctTitleArray);
    
    /**
     * Sets (as xml) ith "AcctTitle" element
     */
    void xsetAcctTitleArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.C255Type acctTitle);
    
    /**
     * Inserts the value as the ith "AcctTitle" element
     */
    void insertAcctTitle(int i, java.lang.String acctTitle);
    
    /**
     * Appends the value as the last "AcctTitle" element
     */
    void addAcctTitle(java.lang.String acctTitle);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTitle" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C255Type insertNewAcctTitle(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTitle" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C255Type addNewAcctTitle();
    
    /**
     * Removes the ith "AcctTitle" element
     */
    void removeAcctTitle(int i);
    
    /**
     * Gets the "AcctShortTitle" element
     */
    java.lang.String getAcctShortTitle();
    
    /**
     * Gets (as xml) the "AcctShortTitle" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C42Type xgetAcctShortTitle();
    
    /**
     * True if has "AcctShortTitle" element
     */
    boolean isSetAcctShortTitle();
    
    /**
     * Sets the "AcctShortTitle" element
     */
    void setAcctShortTitle(java.lang.String acctShortTitle);
    
    /**
     * Sets (as xml) the "AcctShortTitle" element
     */
    void xsetAcctShortTitle(com.cibeg.www.esb.common.v5_0.simpletypes.C42Type acctShortTitle);
    
    /**
     * Unsets the "AcctShortTitle" element
     */
    void unsetAcctShortTitle();
    
    /**
     * Gets the "AcctCat" element
     */
    java.lang.String getAcctCat();
    
    /**
     * Gets (as xml) the "AcctCat" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type xgetAcctCat();
    
    /**
     * True if has "AcctCat" element
     */
    boolean isSetAcctCat();
    
    /**
     * Sets the "AcctCat" element
     */
    void setAcctCat(java.lang.String acctCat);
    
    /**
     * Sets (as xml) the "AcctCat" element
     */
    void xsetAcctCat(com.cibeg.www.esb.common.v5_0.simpletypes.NC45Type acctCat);
    
    /**
     * Unsets the "AcctCat" element
     */
    void unsetAcctCat();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetBranchId();
    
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
    void xsetBranchId(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * Gets the "ProductIdent" element
     */
    java.lang.String getProductIdent();
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C42Type xgetProductIdent();
    
    /**
     * True if has "ProductIdent" element
     */
    boolean isSetProductIdent();
    
    /**
     * Sets the "ProductIdent" element
     */
    void setProductIdent(java.lang.String productIdent);
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    void xsetProductIdent(com.cibeg.www.esb.common.v5_0.simpletypes.C42Type productIdent);
    
    /**
     * Unsets the "ProductIdent" element
     */
    void unsetProductIdent();
    
    /**
     * Gets the "AcctType" element
     */
    java.lang.String getAcctType();
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType xgetAcctType();
    
    /**
     * True if has "AcctType" element
     */
    boolean isSetAcctType();
    
    /**
     * Sets the "AcctType" element
     */
    void setAcctType(java.lang.String acctType);
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    void xsetAcctType(com.cibeg.www.esb.common.v5_0.enums.AccountTypeOpenEnumType acctType);
    
    /**
     * Unsets the "AcctType" element
     */
    void unsetAcctType();
    
    /**
     * Gets the "AcctTypeDesc" element
     */
    java.lang.String getAcctTypeDesc();
    
    /**
     * Gets (as xml) the "AcctTypeDesc" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C255Type xgetAcctTypeDesc();
    
    /**
     * True if has "AcctTypeDesc" element
     */
    boolean isSetAcctTypeDesc();
    
    /**
     * Sets the "AcctTypeDesc" element
     */
    void setAcctTypeDesc(java.lang.String acctTypeDesc);
    
    /**
     * Sets (as xml) the "AcctTypeDesc" element
     */
    void xsetAcctTypeDesc(com.cibeg.www.esb.common.v5_0.simpletypes.C255Type acctTypeDesc);
    
    /**
     * Unsets the "AcctTypeDesc" element
     */
    void unsetAcctTypeDesc();
    
    /**
     * Gets array of all "AcctBal" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType[] getAcctBalArray();
    
    /**
     * Gets ith "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType getAcctBalArray(int i);
    
    /**
     * Returns number of "AcctBal" element
     */
    int sizeOfAcctBalArray();
    
    /**
     * Sets array of all "AcctBal" element
     */
    void setAcctBalArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType[] acctBalArray);
    
    /**
     * Sets ith "AcctBal" element
     */
    void setAcctBalArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType acctBal);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType insertNewAcctBal(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType addNewAcctBal();
    
    /**
     * Removes the ith "AcctBal" element
     */
    void removeAcctBal(int i);
    
    /**
     * Gets the "AcctTaxType" element
     */
    java.lang.String getAcctTaxType();
    
    /**
     * Gets (as xml) the "AcctTaxType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType xgetAcctTaxType();
    
    /**
     * True if has "AcctTaxType" element
     */
    boolean isSetAcctTaxType();
    
    /**
     * Sets the "AcctTaxType" element
     */
    void setAcctTaxType(java.lang.String acctTaxType);
    
    /**
     * Sets (as xml) the "AcctTaxType" element
     */
    void xsetAcctTaxType(com.cibeg.www.esb.common.v5_0.enums.AccountTaxOpenEnumType acctTaxType);
    
    /**
     * Unsets the "AcctTaxType" element
     */
    void unsetAcctTaxType();
    
    /**
     * Gets the "AcctStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType getAcctStatus();
    
    /**
     * True if has "AcctStatus" element
     */
    boolean isSetAcctStatus();
    
    /**
     * Sets the "AcctStatus" element
     */
    void setAcctStatus(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType acctStatus);
    
    /**
     * Appends and returns a new empty "AcctStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountStatusType addNewAcctStatus();
    
    /**
     * Unsets the "AcctStatus" element
     */
    void unsetAcctStatus();
    
    /**
     * Gets array of all "AcctTrnLimit" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit[] getAcctTrnLimitArray();
    
    /**
     * Gets ith "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit getAcctTrnLimitArray(int i);
    
    /**
     * Returns number of "AcctTrnLimit" element
     */
    int sizeOfAcctTrnLimitArray();
    
    /**
     * Sets array of all "AcctTrnLimit" element
     */
    void setAcctTrnLimitArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit[] acctTrnLimitArray);
    
    /**
     * Sets ith "AcctTrnLimit" element
     */
    void setAcctTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit acctTrnLimit);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit insertNewAcctTrnLimit(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TransactionLimit addNewAcctTrnLimit();
    
    /**
     * Removes the ith "AcctTrnLimit" element
     */
    void removeAcctTrnLimit(int i);
    
    /**
     * Gets the "Ownership" element
     */
    java.lang.String getOwnership();
    
    /**
     * Gets (as xml) the "Ownership" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C42Type xgetOwnership();
    
    /**
     * True if has "Ownership" element
     */
    boolean isSetOwnership();
    
    /**
     * Sets the "Ownership" element
     */
    void setOwnership(java.lang.String ownership);
    
    /**
     * Sets (as xml) the "Ownership" element
     */
    void xsetOwnership(com.cibeg.www.esb.common.v5_0.simpletypes.C42Type ownership);
    
    /**
     * Unsets the "Ownership" element
     */
    void unsetOwnership();
    
    /**
     * Gets array of all "Interest" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType[] getInterestArray();
    
    /**
     * Gets ith "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType getInterestArray(int i);
    
    /**
     * Returns number of "Interest" element
     */
    int sizeOfInterestArray();
    
    /**
     * Sets array of all "Interest" element
     */
    void setInterestArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType[] interestArray);
    
    /**
     * Sets ith "Interest" element
     */
    void setInterestArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType interest);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType insertNewInterest(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType addNewInterest();
    
    /**
     * Removes the ith "Interest" element
     */
    void removeInterest(int i);
    
    /**
     * Gets the "StmtTimeFrame" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType getStmtTimeFrame();
    
    /**
     * True if has "StmtTimeFrame" element
     */
    boolean isSetStmtTimeFrame();
    
    /**
     * Sets the "StmtTimeFrame" element
     */
    void setStmtTimeFrame(com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType stmtTimeFrame);
    
    /**
     * Appends and returns a new empty "StmtTimeFrame" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.StmtTimeFrameType addNewStmtTimeFrame();
    
    /**
     * Unsets the "StmtTimeFrame" element
     */
    void unsetStmtTimeFrame();
    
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
     * Gets the "LastTrxDt" element
     */
    java.util.Calendar getLastTrxDt();
    
    /**
     * Gets (as xml) the "LastTrxDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetLastTrxDt();
    
    /**
     * True if has "LastTrxDt" element
     */
    boolean isSetLastTrxDt();
    
    /**
     * Sets the "LastTrxDt" element
     */
    void setLastTrxDt(java.util.Calendar lastTrxDt);
    
    /**
     * Sets (as xml) the "LastTrxDt" element
     */
    void xsetLastTrxDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType lastTrxDt);
    
    /**
     * Unsets the "LastTrxDt" element
     */
    void unsetLastTrxDt();
    
    /**
     * Gets the "StlmtAcct" element
     */
    java.lang.String getStlmtAcct();
    
    /**
     * Gets (as xml) the "StlmtAcct" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetStlmtAcct();
    
    /**
     * True if has "StlmtAcct" element
     */
    boolean isSetStlmtAcct();
    
    /**
     * Sets the "StlmtAcct" element
     */
    void setStlmtAcct(java.lang.String stlmtAcct);
    
    /**
     * Sets (as xml) the "StlmtAcct" element
     */
    void xsetStlmtAcct(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type stlmtAcct);
    
    /**
     * Unsets the "StlmtAcct" element
     */
    void unsetStlmtAcct();
    
    /**
     * Gets the "CONTINGENT" element
     */
    java.lang.String getCONTINGENT();
    
    /**
     * Gets (as xml) the "CONTINGENT" element
     */
    org.apache.xmlbeans.XmlString xgetCONTINGENT();
    
    /**
     * True if has "CONTINGENT" element
     */
    boolean isSetCONTINGENT();
    
    /**
     * Sets the "CONTINGENT" element
     */
    void setCONTINGENT(java.lang.String contingent);
    
    /**
     * Sets (as xml) the "CONTINGENT" element
     */
    void xsetCONTINGENT(org.apache.xmlbeans.XmlString contingent);
    
    /**
     * Unsets the "CONTINGENT" element
     */
    void unsetCONTINGENT();
    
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
     * Gets the "FacilityIdent" element
     */
    java.lang.String getFacilityIdent();
    
    /**
     * Gets (as xml) the "FacilityIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetFacilityIdent();
    
    /**
     * True if has "FacilityIdent" element
     */
    boolean isSetFacilityIdent();
    
    /**
     * Sets the "FacilityIdent" element
     */
    void setFacilityIdent(java.lang.String facilityIdent);
    
    /**
     * Sets (as xml) the "FacilityIdent" element
     */
    void xsetFacilityIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type facilityIdent);
    
    /**
     * Unsets the "FacilityIdent" element
     */
    void unsetFacilityIdent();
    
    /**
     * Gets the "NostroAcctList" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType getNostroAcctList();
    
    /**
     * True if has "NostroAcctList" element
     */
    boolean isSetNostroAcctList();
    
    /**
     * Sets the "NostroAcctList" element
     */
    void setNostroAcctList(com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType nostroAcctList);
    
    /**
     * Appends and returns a new empty "NostroAcctList" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.NostroAcctListType addNewNostroAcctList();
    
    /**
     * Unsets the "NostroAcctList" element
     */
    void unsetNostroAcctList();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.AccountInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
