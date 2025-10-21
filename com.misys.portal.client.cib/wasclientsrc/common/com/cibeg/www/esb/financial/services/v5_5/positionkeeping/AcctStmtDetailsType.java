/*
 * XML Type:  AcctStmtDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping;


/**
 * An XML AcctStmtDetailsType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public interface AcctStmtDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AcctStmtDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s15E6BE27B049C7007FE064DB9C6C5B5E").resolveHandle("acctstmtdetailstype491ctype");
    
    /**
     * Gets the "TrnId" element
     */
    java.lang.String getTrnId();
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    org.apache.xmlbeans.XmlString xgetTrnId();
    
    /**
     * True if has "TrnId" element
     */
    boolean isSetTrnId();
    
    /**
     * Sets the "TrnId" element
     */
    void setTrnId(java.lang.String trnId);
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    void xsetTrnId(org.apache.xmlbeans.XmlString trnId);
    
    /**
     * Unsets the "TrnId" element
     */
    void unsetTrnId();
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAcctNum();
    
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
    void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type acctNum);
    
    /**
     * Unsets the "AcctNum" element
     */
    void unsetAcctNum();
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPartyIdent();
    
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
    void xsetPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets array of all "TrnCurAmt" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[] getTrnCurAmtArray();
    
    /**
     * Gets ith "TrnCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getTrnCurAmtArray(int i);
    
    /**
     * Returns number of "TrnCurAmt" element
     */
    int sizeOfTrnCurAmtArray();
    
    /**
     * Sets array of all "TrnCurAmt" element
     */
    void setTrnCurAmtArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[] trnCurAmtArray);
    
    /**
     * Sets ith "TrnCurAmt" element
     */
    void setTrnCurAmtArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType trnCurAmt);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TrnCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType insertNewTrnCurAmt(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TrnCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewTrnCurAmt();
    
    /**
     * Removes the ith "TrnCurAmt" element
     */
    void removeTrnCurAmt(int i);
    
    /**
     * Gets the "ExposureDt" element
     */
    java.util.Calendar getExposureDt();
    
    /**
     * Gets (as xml) the "ExposureDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetExposureDt();
    
    /**
     * True if has "ExposureDt" element
     */
    boolean isSetExposureDt();
    
    /**
     * Sets the "ExposureDt" element
     */
    void setExposureDt(java.util.Calendar exposureDt);
    
    /**
     * Sets (as xml) the "ExposureDt" element
     */
    void xsetExposureDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType exposureDt);
    
    /**
     * Unsets the "ExposureDt" element
     */
    void unsetExposureDt();
    
    /**
     * Gets the "ValueDt" element
     */
    java.util.Calendar getValueDt();
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetValueDt();
    
    /**
     * True if has "ValueDt" element
     */
    boolean isSetValueDt();
    
    /**
     * Sets the "ValueDt" element
     */
    void setValueDt(java.util.Calendar valueDt);
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    void xsetValueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType valueDt);
    
    /**
     * Unsets the "ValueDt" element
     */
    void unsetValueDt();
    
    /**
     * Gets the "BookingDt" element
     */
    java.util.Calendar getBookingDt();
    
    /**
     * Gets (as xml) the "BookingDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetBookingDt();
    
    /**
     * True if has "BookingDt" element
     */
    boolean isSetBookingDt();
    
    /**
     * Sets the "BookingDt" element
     */
    void setBookingDt(java.util.Calendar bookingDt);
    
    /**
     * Sets (as xml) the "BookingDt" element
     */
    void xsetBookingDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType bookingDt);
    
    /**
     * Unsets the "BookingDt" element
     */
    void unsetBookingDt();
    
    /**
     * Gets the "ProcessDt" element
     */
    java.util.Calendar getProcessDt();
    
    /**
     * Gets (as xml) the "ProcessDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetProcessDt();
    
    /**
     * True if has "ProcessDt" element
     */
    boolean isSetProcessDt();
    
    /**
     * Sets the "ProcessDt" element
     */
    void setProcessDt(java.util.Calendar processDt);
    
    /**
     * Sets (as xml) the "ProcessDt" element
     */
    void xsetProcessDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType processDt);
    
    /**
     * Unsets the "ProcessDt" element
     */
    void unsetProcessDt();
    
    /**
     * Gets array of all "StatementNo" elements
     */
    java.lang.String[] getStatementNoArray();
    
    /**
     * Gets ith "StatementNo" element
     */
    java.lang.String getStatementNoArray(int i);
    
    /**
     * Gets (as xml) array of all "StatementNo" elements
     */
    org.apache.xmlbeans.XmlString[] xgetStatementNoArray();
    
    /**
     * Gets (as xml) ith "StatementNo" element
     */
    org.apache.xmlbeans.XmlString xgetStatementNoArray(int i);
    
    /**
     * Returns number of "StatementNo" element
     */
    int sizeOfStatementNoArray();
    
    /**
     * Sets array of all "StatementNo" element
     */
    void setStatementNoArray(java.lang.String[] statementNoArray);
    
    /**
     * Sets ith "StatementNo" element
     */
    void setStatementNoArray(int i, java.lang.String statementNo);
    
    /**
     * Sets (as xml) array of all "StatementNo" element
     */
    void xsetStatementNoArray(org.apache.xmlbeans.XmlString[] statementNoArray);
    
    /**
     * Sets (as xml) ith "StatementNo" element
     */
    void xsetStatementNoArray(int i, org.apache.xmlbeans.XmlString statementNo);
    
    /**
     * Inserts the value as the ith "StatementNo" element
     */
    void insertStatementNo(int i, java.lang.String statementNo);
    
    /**
     * Appends the value as the last "StatementNo" element
     */
    void addStatementNo(java.lang.String statementNo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "StatementNo" element
     */
    org.apache.xmlbeans.XmlString insertNewStatementNo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "StatementNo" element
     */
    org.apache.xmlbeans.XmlString addNewStatementNo();
    
    /**
     * Removes the ith "StatementNo" element
     */
    void removeStatementNo(int i);
    
    /**
     * Gets the "TrnCode" element
     */
    java.lang.String getTrnCode();
    
    /**
     * Gets (as xml) the "TrnCode" element
     */
    org.apache.xmlbeans.XmlString xgetTrnCode();
    
    /**
     * True if has "TrnCode" element
     */
    boolean isSetTrnCode();
    
    /**
     * Sets the "TrnCode" element
     */
    void setTrnCode(java.lang.String trnCode);
    
    /**
     * Sets (as xml) the "TrnCode" element
     */
    void xsetTrnCode(org.apache.xmlbeans.XmlString trnCode);
    
    /**
     * Unsets the "TrnCode" element
     */
    void unsetTrnCode();
    
    /**
     * Gets the "Branch" element
     */
    java.lang.String getBranch();
    
    /**
     * Gets (as xml) the "Branch" element
     */
    org.apache.xmlbeans.XmlString xgetBranch();
    
    /**
     * True if has "Branch" element
     */
    boolean isSetBranch();
    
    /**
     * Sets the "Branch" element
     */
    void setBranch(java.lang.String branch);
    
    /**
     * Sets (as xml) the "Branch" element
     */
    void xsetBranch(org.apache.xmlbeans.XmlString branch);
    
    /**
     * Unsets the "Branch" element
     */
    void unsetBranch();
    
    /**
     * Gets the "Department" element
     */
    java.lang.String getDepartment();
    
    /**
     * Gets (as xml) the "Department" element
     */
    org.apache.xmlbeans.XmlString xgetDepartment();
    
    /**
     * True if has "Department" element
     */
    boolean isSetDepartment();
    
    /**
     * Sets the "Department" element
     */
    void setDepartment(java.lang.String department);
    
    /**
     * Sets (as xml) the "Department" element
     */
    void xsetDepartment(org.apache.xmlbeans.XmlString department);
    
    /**
     * Unsets the "Department" element
     */
    void unsetDepartment();
    
    /**
     * Gets the "Officer" element
     */
    java.lang.String getOfficer();
    
    /**
     * Gets (as xml) the "Officer" element
     */
    org.apache.xmlbeans.XmlString xgetOfficer();
    
    /**
     * True if has "Officer" element
     */
    boolean isSetOfficer();
    
    /**
     * Sets the "Officer" element
     */
    void setOfficer(java.lang.String officer);
    
    /**
     * Sets (as xml) the "Officer" element
     */
    void xsetOfficer(org.apache.xmlbeans.XmlString officer);
    
    /**
     * Unsets the "Officer" element
     */
    void unsetOfficer();
    
    /**
     * Gets the "Category" element
     */
    java.lang.String getCategory();
    
    /**
     * Gets (as xml) the "Category" element
     */
    org.apache.xmlbeans.XmlString xgetCategory();
    
    /**
     * True if has "Category" element
     */
    boolean isSetCategory();
    
    /**
     * Sets the "Category" element
     */
    void setCategory(java.lang.String category);
    
    /**
     * Sets (as xml) the "Category" element
     */
    void xsetCategory(org.apache.xmlbeans.XmlString category);
    
    /**
     * Unsets the "Category" element
     */
    void unsetCategory();
    
    /**
     * Gets the "PositionType" element
     */
    java.lang.String getPositionType();
    
    /**
     * Gets (as xml) the "PositionType" element
     */
    org.apache.xmlbeans.XmlString xgetPositionType();
    
    /**
     * True if has "PositionType" element
     */
    boolean isSetPositionType();
    
    /**
     * Sets the "PositionType" element
     */
    void setPositionType(java.lang.String positionType);
    
    /**
     * Sets (as xml) the "PositionType" element
     */
    void xsetPositionType(org.apache.xmlbeans.XmlString positionType);
    
    /**
     * Unsets the "PositionType" element
     */
    void unsetPositionType();
    
    /**
     * Gets the "OurReference" element
     */
    java.lang.String getOurReference();
    
    /**
     * Gets (as xml) the "OurReference" element
     */
    org.apache.xmlbeans.XmlString xgetOurReference();
    
    /**
     * True if has "OurReference" element
     */
    boolean isSetOurReference();
    
    /**
     * Sets the "OurReference" element
     */
    void setOurReference(java.lang.String ourReference);
    
    /**
     * Sets (as xml) the "OurReference" element
     */
    void xsetOurReference(org.apache.xmlbeans.XmlString ourReference);
    
    /**
     * Unsets the "OurReference" element
     */
    void unsetOurReference();
    
    /**
     * Gets the "CCYMarket" element
     */
    java.lang.String getCCYMarket();
    
    /**
     * Gets (as xml) the "CCYMarket" element
     */
    org.apache.xmlbeans.XmlString xgetCCYMarket();
    
    /**
     * True if has "CCYMarket" element
     */
    boolean isSetCCYMarket();
    
    /**
     * Sets the "CCYMarket" element
     */
    void setCCYMarket(java.lang.String ccyMarket);
    
    /**
     * Sets (as xml) the "CCYMarket" element
     */
    void xsetCCYMarket(org.apache.xmlbeans.XmlString ccyMarket);
    
    /**
     * Unsets the "CCYMarket" element
     */
    void unsetCCYMarket();
    
    /**
     * Gets the "OrgCCYMarket" element
     */
    java.lang.String getOrgCCYMarket();
    
    /**
     * Gets (as xml) the "OrgCCYMarket" element
     */
    org.apache.xmlbeans.XmlString xgetOrgCCYMarket();
    
    /**
     * True if has "OrgCCYMarket" element
     */
    boolean isSetOrgCCYMarket();
    
    /**
     * Sets the "OrgCCYMarket" element
     */
    void setOrgCCYMarket(java.lang.String orgCCYMarket);
    
    /**
     * Sets (as xml) the "OrgCCYMarket" element
     */
    void xsetOrgCCYMarket(org.apache.xmlbeans.XmlString orgCCYMarket);
    
    /**
     * Unsets the "OrgCCYMarket" element
     */
    void unsetOrgCCYMarket();
    
    /**
     * Gets the "SystemId" element
     */
    java.lang.String getSystemId();
    
    /**
     * Gets (as xml) the "SystemId" element
     */
    org.apache.xmlbeans.XmlString xgetSystemId();
    
    /**
     * True if has "SystemId" element
     */
    boolean isSetSystemId();
    
    /**
     * Sets the "SystemId" element
     */
    void setSystemId(java.lang.String systemId);
    
    /**
     * Sets (as xml) the "SystemId" element
     */
    void xsetSystemId(org.apache.xmlbeans.XmlString systemId);
    
    /**
     * Unsets the "SystemId" element
     */
    void unsetSystemId();
    
    /**
     * Gets array of all "Override" elements
     */
    java.lang.String[] getOverrideArray();
    
    /**
     * Gets ith "Override" element
     */
    java.lang.String getOverrideArray(int i);
    
    /**
     * Gets (as xml) array of all "Override" elements
     */
    org.apache.xmlbeans.XmlString[] xgetOverrideArray();
    
    /**
     * Gets (as xml) ith "Override" element
     */
    org.apache.xmlbeans.XmlString xgetOverrideArray(int i);
    
    /**
     * Returns number of "Override" element
     */
    int sizeOfOverrideArray();
    
    /**
     * Sets array of all "Override" element
     */
    void setOverrideArray(java.lang.String[] overrideArray);
    
    /**
     * Sets ith "Override" element
     */
    void setOverrideArray(int i, java.lang.String override);
    
    /**
     * Sets (as xml) array of all "Override" element
     */
    void xsetOverrideArray(org.apache.xmlbeans.XmlString[] overrideArray);
    
    /**
     * Sets (as xml) ith "Override" element
     */
    void xsetOverrideArray(int i, org.apache.xmlbeans.XmlString override);
    
    /**
     * Inserts the value as the ith "Override" element
     */
    void insertOverride(int i, java.lang.String override);
    
    /**
     * Appends the value as the last "Override" element
     */
    void addOverride(java.lang.String override);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Override" element
     */
    org.apache.xmlbeans.XmlString insertNewOverride(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Override" element
     */
    org.apache.xmlbeans.XmlString addNewOverride();
    
    /**
     * Removes the ith "Override" element
     */
    void removeOverride(int i);
    
    /**
     * Gets the "CRFType" element
     */
    java.lang.String getCRFType();
    
    /**
     * Gets (as xml) the "CRFType" element
     */
    org.apache.xmlbeans.XmlString xgetCRFType();
    
    /**
     * True if has "CRFType" element
     */
    boolean isSetCRFType();
    
    /**
     * Sets the "CRFType" element
     */
    void setCRFType(java.lang.String crfType);
    
    /**
     * Sets (as xml) the "CRFType" element
     */
    void xsetCRFType(org.apache.xmlbeans.XmlString crfType);
    
    /**
     * Unsets the "CRFType" element
     */
    void unsetCRFType();
    
    /**
     * Gets the "ConsolKey" element
     */
    java.lang.String getConsolKey();
    
    /**
     * Gets (as xml) the "ConsolKey" element
     */
    org.apache.xmlbeans.XmlString xgetConsolKey();
    
    /**
     * True if has "ConsolKey" element
     */
    boolean isSetConsolKey();
    
    /**
     * Sets the "ConsolKey" element
     */
    void setConsolKey(java.lang.String consolKey);
    
    /**
     * Sets (as xml) the "ConsolKey" element
     */
    void xsetConsolKey(org.apache.xmlbeans.XmlString consolKey);
    
    /**
     * Unsets the "ConsolKey" element
     */
    void unsetConsolKey();
    
    /**
     * Gets array of all "TDGLDetails" elements
     */
    java.lang.String[] getTDGLDetailsArray();
    
    /**
     * Gets ith "TDGLDetails" element
     */
    java.lang.String getTDGLDetailsArray(int i);
    
    /**
     * Gets (as xml) array of all "TDGLDetails" elements
     */
    org.apache.xmlbeans.XmlString[] xgetTDGLDetailsArray();
    
    /**
     * Gets (as xml) ith "TDGLDetails" element
     */
    org.apache.xmlbeans.XmlString xgetTDGLDetailsArray(int i);
    
    /**
     * Returns number of "TDGLDetails" element
     */
    int sizeOfTDGLDetailsArray();
    
    /**
     * Sets array of all "TDGLDetails" element
     */
    void setTDGLDetailsArray(java.lang.String[] tdglDetailsArray);
    
    /**
     * Sets ith "TDGLDetails" element
     */
    void setTDGLDetailsArray(int i, java.lang.String tdglDetails);
    
    /**
     * Sets (as xml) array of all "TDGLDetails" element
     */
    void xsetTDGLDetailsArray(org.apache.xmlbeans.XmlString[] tdglDetailsArray);
    
    /**
     * Sets (as xml) ith "TDGLDetails" element
     */
    void xsetTDGLDetailsArray(int i, org.apache.xmlbeans.XmlString tdglDetails);
    
    /**
     * Inserts the value as the ith "TDGLDetails" element
     */
    void insertTDGLDetails(int i, java.lang.String tdglDetails);
    
    /**
     * Appends the value as the last "TDGLDetails" element
     */
    void addTDGLDetails(java.lang.String tdglDetails);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TDGLDetails" element
     */
    org.apache.xmlbeans.XmlString insertNewTDGLDetails(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TDGLDetails" element
     */
    org.apache.xmlbeans.XmlString addNewTDGLDetails();
    
    /**
     * Removes the ith "TDGLDetails" element
     */
    void removeTDGLDetails(int i);
    
    /**
     * Gets the "PostingType" element
     */
    java.lang.String getPostingType();
    
    /**
     * Gets (as xml) the "PostingType" element
     */
    org.apache.xmlbeans.XmlString xgetPostingType();
    
    /**
     * True if has "PostingType" element
     */
    boolean isSetPostingType();
    
    /**
     * Sets the "PostingType" element
     */
    void setPostingType(java.lang.String postingType);
    
    /**
     * Sets (as xml) the "PostingType" element
     */
    void xsetPostingType(org.apache.xmlbeans.XmlString postingType);
    
    /**
     * Unsets the "PostingType" element
     */
    void unsetPostingType();
    
    /**
     * Gets the "NetParam" element
     */
    java.lang.String getNetParam();
    
    /**
     * Gets (as xml) the "NetParam" element
     */
    org.apache.xmlbeans.XmlString xgetNetParam();
    
    /**
     * True if has "NetParam" element
     */
    boolean isSetNetParam();
    
    /**
     * Sets the "NetParam" element
     */
    void setNetParam(java.lang.String netParam);
    
    /**
     * Sets (as xml) the "NetParam" element
     */
    void xsetNetParam(org.apache.xmlbeans.XmlString netParam);
    
    /**
     * Unsets the "NetParam" element
     */
    void unsetNetParam();
    
    /**
     * Gets array of all "Narrative" elements
     */
    java.lang.String[] getNarrativeArray();
    
    /**
     * Gets ith "Narrative" element
     */
    java.lang.String getNarrativeArray(int i);
    
    /**
     * Gets (as xml) array of all "Narrative" elements
     */
    org.apache.xmlbeans.XmlString[] xgetNarrativeArray();
    
    /**
     * Gets (as xml) ith "Narrative" element
     */
    org.apache.xmlbeans.XmlString xgetNarrativeArray(int i);
    
    /**
     * Returns number of "Narrative" element
     */
    int sizeOfNarrativeArray();
    
    /**
     * Sets array of all "Narrative" element
     */
    void setNarrativeArray(java.lang.String[] narrativeArray);
    
    /**
     * Sets ith "Narrative" element
     */
    void setNarrativeArray(int i, java.lang.String narrative);
    
    /**
     * Sets (as xml) array of all "Narrative" element
     */
    void xsetNarrativeArray(org.apache.xmlbeans.XmlString[] narrativeArray);
    
    /**
     * Sets (as xml) ith "Narrative" element
     */
    void xsetNarrativeArray(int i, org.apache.xmlbeans.XmlString narrative);
    
    /**
     * Inserts the value as the ith "Narrative" element
     */
    void insertNarrative(int i, java.lang.String narrative);
    
    /**
     * Appends the value as the last "Narrative" element
     */
    void addNarrative(java.lang.String narrative);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Narrative" element
     */
    org.apache.xmlbeans.XmlString insertNewNarrative(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Narrative" element
     */
    org.apache.xmlbeans.XmlString addNewNarrative();
    
    /**
     * Removes the ith "Narrative" element
     */
    void removeNarrative(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.AcctStmtDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
