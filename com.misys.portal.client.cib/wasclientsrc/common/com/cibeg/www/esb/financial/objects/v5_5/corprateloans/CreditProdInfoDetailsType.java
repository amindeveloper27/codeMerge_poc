/*
 * XML Type:  CreditProdInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans;


/**
 * An XML CreditProdInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public interface CreditProdInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditProdInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("creditprodinfodetailstypede88type");
    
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
     * Gets the "LoanProductType" element
     */
    java.lang.String getLoanProductType();
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum xgetLoanProductType();
    
    /**
     * True if has "LoanProductType" element
     */
    boolean isSetLoanProductType();
    
    /**
     * Sets the "LoanProductType" element
     */
    void setLoanProductType(java.lang.String loanProductType);
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    void xsetLoanProductType(com.cibeg.www.esb.common.v5_5.enums.LoanProductTypeOpenEnum loanProductType);
    
    /**
     * Unsets the "LoanProductType" element
     */
    void unsetLoanProductType();
    
    /**
     * Gets the "LoanProductTypeDesc" element
     */
    java.lang.String getLoanProductTypeDesc();
    
    /**
     * Gets (as xml) the "LoanProductTypeDesc" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetLoanProductTypeDesc();
    
    /**
     * True if has "LoanProductTypeDesc" element
     */
    boolean isSetLoanProductTypeDesc();
    
    /**
     * Sets the "LoanProductTypeDesc" element
     */
    void setLoanProductTypeDesc(java.lang.String loanProductTypeDesc);
    
    /**
     * Sets (as xml) the "LoanProductTypeDesc" element
     */
    void xsetLoanProductTypeDesc(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type loanProductTypeDesc);
    
    /**
     * Unsets the "LoanProductTypeDesc" element
     */
    void unsetLoanProductTypeDesc();
    
    /**
     * Gets the "Status" element
     */
    java.lang.String getStatus();
    
    /**
     * Gets (as xml) the "Status" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetStatus();
    
    /**
     * True if has "Status" element
     */
    boolean isSetStatus();
    
    /**
     * Sets the "Status" element
     */
    void setStatus(java.lang.String status);
    
    /**
     * Sets (as xml) the "Status" element
     */
    void xsetStatus(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type status);
    
    /**
     * Unsets the "Status" element
     */
    void unsetStatus();
    
    /**
     * Gets the "OverDueStatus" element
     */
    java.lang.String getOverDueStatus();
    
    /**
     * Gets (as xml) the "OverDueStatus" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C255Type xgetOverDueStatus();
    
    /**
     * True if has "OverDueStatus" element
     */
    boolean isSetOverDueStatus();
    
    /**
     * Sets the "OverDueStatus" element
     */
    void setOverDueStatus(java.lang.String overDueStatus);
    
    /**
     * Sets (as xml) the "OverDueStatus" element
     */
    void xsetOverDueStatus(com.cibeg.www.esb.common.v5_5.simpletypes.C255Type overDueStatus);
    
    /**
     * Unsets the "OverDueStatus" element
     */
    void unsetOverDueStatus();
    
    /**
     * Gets the "DrawDnAcct" element
     */
    java.lang.String getDrawDnAcct();
    
    /**
     * Gets (as xml) the "DrawDnAcct" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetDrawDnAcct();
    
    /**
     * True if has "DrawDnAcct" element
     */
    boolean isSetDrawDnAcct();
    
    /**
     * Sets the "DrawDnAcct" element
     */
    void setDrawDnAcct(java.lang.String drawDnAcct);
    
    /**
     * Sets (as xml) the "DrawDnAcct" element
     */
    void xsetDrawDnAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type drawDnAcct);
    
    /**
     * Unsets the "DrawDnAcct" element
     */
    void unsetDrawDnAcct();
    
    /**
     * Gets the "MaturityDt" element
     */
    java.util.Calendar getMaturityDt();
    
    /**
     * Gets (as xml) the "MaturityDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetMaturityDt();
    
    /**
     * True if has "MaturityDt" element
     */
    boolean isSetMaturityDt();
    
    /**
     * Sets the "MaturityDt" element
     */
    void setMaturityDt(java.util.Calendar maturityDt);
    
    /**
     * Sets (as xml) the "MaturityDt" element
     */
    void xsetMaturityDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType maturityDt);
    
    /**
     * Unsets the "MaturityDt" element
     */
    void unsetMaturityDt();
    
    /**
     * Gets array of all "OriginationDt" elements
     */
    java.util.Calendar[] getOriginationDtArray();
    
    /**
     * Gets ith "OriginationDt" element
     */
    java.util.Calendar getOriginationDtArray(int i);
    
    /**
     * Gets (as xml) array of all "OriginationDt" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] xgetOriginationDtArray();
    
    /**
     * Gets (as xml) ith "OriginationDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetOriginationDtArray(int i);
    
    /**
     * Returns number of "OriginationDt" element
     */
    int sizeOfOriginationDtArray();
    
    /**
     * Sets array of all "OriginationDt" element
     */
    void setOriginationDtArray(java.util.Calendar[] originationDtArray);
    
    /**
     * Sets ith "OriginationDt" element
     */
    void setOriginationDtArray(int i, java.util.Calendar originationDt);
    
    /**
     * Sets (as xml) array of all "OriginationDt" element
     */
    void xsetOriginationDtArray(com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] originationDtArray);
    
    /**
     * Sets (as xml) ith "OriginationDt" element
     */
    void xsetOriginationDtArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.DateType originationDt);
    
    /**
     * Inserts the value as the ith "OriginationDt" element
     */
    void insertOriginationDt(int i, java.util.Calendar originationDt);
    
    /**
     * Appends the value as the last "OriginationDt" element
     */
    void addOriginationDt(java.util.Calendar originationDt);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OriginationDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType insertNewOriginationDt(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OriginationDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType addNewOriginationDt();
    
    /**
     * Removes the ith "OriginationDt" element
     */
    void removeOriginationDt(int i);
    
    /**
     * Gets the "AgreementDt" element
     */
    java.util.Calendar getAgreementDt();
    
    /**
     * Gets (as xml) the "AgreementDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetAgreementDt();
    
    /**
     * True if has "AgreementDt" element
     */
    boolean isSetAgreementDt();
    
    /**
     * Sets the "AgreementDt" element
     */
    void setAgreementDt(java.util.Calendar agreementDt);
    
    /**
     * Sets (as xml) the "AgreementDt" element
     */
    void xsetAgreementDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType agreementDt);
    
    /**
     * Unsets the "AgreementDt" element
     */
    void unsetAgreementDt();
    
    /**
     * Gets the "Freq" element
     */
    java.lang.String getFreq();
    
    /**
     * Gets (as xml) the "Freq" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType xgetFreq();
    
    /**
     * True if has "Freq" element
     */
    boolean isSetFreq();
    
    /**
     * Sets the "Freq" element
     */
    void setFreq(java.lang.String freq);
    
    /**
     * Sets (as xml) the "Freq" element
     */
    void xsetFreq(com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType freq);
    
    /**
     * Unsets the "Freq" element
     */
    void unsetFreq();
    
    /**
     * Gets the "AnnuityPmtMethod" element
     */
    com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType.Enum getAnnuityPmtMethod();
    
    /**
     * Gets (as xml) the "AnnuityPmtMethod" element
     */
    com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType xgetAnnuityPmtMethod();
    
    /**
     * True if has "AnnuityPmtMethod" element
     */
    boolean isSetAnnuityPmtMethod();
    
    /**
     * Sets the "AnnuityPmtMethod" element
     */
    void setAnnuityPmtMethod(com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType.Enum annuityPmtMethod);
    
    /**
     * Sets (as xml) the "AnnuityPmtMethod" element
     */
    void xsetAnnuityPmtMethod(com.cibeg.www.esb.common.v5_5.enums.AnnuityPmtMethodEnumType annuityPmtMethod);
    
    /**
     * Unsets the "AnnuityPmtMethod" element
     */
    void unsetAnnuityPmtMethod();
    
    /**
     * Gets the "TotalPmtCount" element
     */
    long getTotalPmtCount();
    
    /**
     * Gets (as xml) the "TotalPmtCount" element
     */
    org.apache.xmlbeans.XmlLong xgetTotalPmtCount();
    
    /**
     * True if has "TotalPmtCount" element
     */
    boolean isSetTotalPmtCount();
    
    /**
     * Sets the "TotalPmtCount" element
     */
    void setTotalPmtCount(long totalPmtCount);
    
    /**
     * Sets (as xml) the "TotalPmtCount" element
     */
    void xsetTotalPmtCount(org.apache.xmlbeans.XmlLong totalPmtCount);
    
    /**
     * Unsets the "TotalPmtCount" element
     */
    void unsetTotalPmtCount();
    
    /**
     * Gets the "PurposeDesc" element
     */
    java.lang.String getPurposeDesc();
    
    /**
     * Gets (as xml) the "PurposeDesc" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetPurposeDesc();
    
    /**
     * True if has "PurposeDesc" element
     */
    boolean isSetPurposeDesc();
    
    /**
     * Sets the "PurposeDesc" element
     */
    void setPurposeDesc(java.lang.String purposeDesc);
    
    /**
     * Sets (as xml) the "PurposeDesc" element
     */
    void xsetPurposeDesc(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type purposeDesc);
    
    /**
     * Unsets the "PurposeDesc" element
     */
    void unsetPurposeDesc();
    
    /**
     * Gets the "CollateralDesc" element
     */
    java.lang.String getCollateralDesc();
    
    /**
     * Gets (as xml) the "CollateralDesc" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetCollateralDesc();
    
    /**
     * True if has "CollateralDesc" element
     */
    boolean isSetCollateralDesc();
    
    /**
     * Sets the "CollateralDesc" element
     */
    void setCollateralDesc(java.lang.String collateralDesc);
    
    /**
     * Sets (as xml) the "CollateralDesc" element
     */
    void xsetCollateralDesc(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type collateralDesc);
    
    /**
     * Unsets the "CollateralDesc" element
     */
    void unsetCollateralDesc();
    
    /**
     * Gets the "RegPmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getRegPmt();
    
    /**
     * True if has "RegPmt" element
     */
    boolean isSetRegPmt();
    
    /**
     * Sets the "RegPmt" element
     */
    void setRegPmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType regPmt);
    
    /**
     * Appends and returns a new empty "RegPmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewRegPmt();
    
    /**
     * Unsets the "RegPmt" element
     */
    void unsetRegPmt();
    
    /**
     * Gets the "Scheduled" element
     */
    boolean getScheduled();
    
    /**
     * Gets (as xml) the "Scheduled" element
     */
    org.apache.xmlbeans.XmlBoolean xgetScheduled();
    
    /**
     * True if has "Scheduled" element
     */
    boolean isSetScheduled();
    
    /**
     * Sets the "Scheduled" element
     */
    void setScheduled(boolean scheduled);
    
    /**
     * Sets (as xml) the "Scheduled" element
     */
    void xsetScheduled(org.apache.xmlbeans.XmlBoolean scheduled);
    
    /**
     * Unsets the "Scheduled" element
     */
    void unsetScheduled();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDueDt();
    
    /**
     * True if has "DueDt" element
     */
    boolean isSetDueDt();
    
    /**
     * Sets the "DueDt" element
     */
    void setDueDt(java.util.Calendar dueDt);
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    void xsetDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * Gets the "DrawDnDueDt" element
     */
    java.util.Calendar getDrawDnDueDt();
    
    /**
     * Gets (as xml) the "DrawDnDueDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDrawDnDueDt();
    
    /**
     * True if has "DrawDnDueDt" element
     */
    boolean isSetDrawDnDueDt();
    
    /**
     * Sets the "DrawDnDueDt" element
     */
    void setDrawDnDueDt(java.util.Calendar drawDnDueDt);
    
    /**
     * Sets (as xml) the "DrawDnDueDt" element
     */
    void xsetDrawDnDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType drawDnDueDt);
    
    /**
     * Unsets the "DrawDnDueDt" element
     */
    void unsetDrawDnDueDt();
    
    /**
     * Gets the "NextPmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getNextPmt();
    
    /**
     * True if has "NextPmt" element
     */
    boolean isSetNextPmt();
    
    /**
     * Sets the "NextPmt" element
     */
    void setNextPmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType nextPmt);
    
    /**
     * Appends and returns a new empty "NextPmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewNextPmt();
    
    /**
     * Unsets the "NextPmt" element
     */
    void unsetNextPmt();
    
    /**
     * Gets the "PastDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPastDueAmt();
    
    /**
     * True if has "PastDueAmt" element
     */
    boolean isSetPastDueAmt();
    
    /**
     * Sets the "PastDueAmt" element
     */
    void setPastDueAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType pastDueAmt);
    
    /**
     * Appends and returns a new empty "PastDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPastDueAmt();
    
    /**
     * Unsets the "PastDueAmt" element
     */
    void unsetPastDueAmt();
    
    /**
     * Gets the "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOverDueAmt();
    
    /**
     * True if has "OverDueAmt" element
     */
    boolean isSetOverDueAmt();
    
    /**
     * Sets the "OverDueAmt" element
     */
    void setOverDueAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType overDueAmt);
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOverDueAmt();
    
    /**
     * Unsets the "OverDueAmt" element
     */
    void unsetOverDueAmt();
    
    /**
     * Gets array of all "CreditProdBal" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] getCreditProdBalArray();
    
    /**
     * Gets ith "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType getCreditProdBalArray(int i);
    
    /**
     * Returns number of "CreditProdBal" element
     */
    int sizeOfCreditProdBalArray();
    
    /**
     * Sets array of all "CreditProdBal" element
     */
    void setCreditProdBalArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType[] creditProdBalArray);
    
    /**
     * Sets ith "CreditProdBal" element
     */
    void setCreditProdBalArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType creditProdBal);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType insertNewCreditProdBal(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CreditProdBalType addNewCreditProdBal();
    
    /**
     * Removes the ith "CreditProdBal" element
     */
    void removeCreditProdBal(int i);
    
    /**
     * Gets the "PrepayPenalty" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPrepayPenalty();
    
    /**
     * True if has "PrepayPenalty" element
     */
    boolean isSetPrepayPenalty();
    
    /**
     * Sets the "PrepayPenalty" element
     */
    void setPrepayPenalty(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType prepayPenalty);
    
    /**
     * Appends and returns a new empty "PrepayPenalty" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPrepayPenalty();
    
    /**
     * Unsets the "PrepayPenalty" element
     */
    void unsetPrepayPenalty();
    
    /**
     * Gets the "LOCLoanData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType getLOCLoanData();
    
    /**
     * True if has "LOCLoanData" element
     */
    boolean isSetLOCLoanData();
    
    /**
     * Sets the "LOCLoanData" element
     */
    void setLOCLoanData(com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType locLoanData);
    
    /**
     * Appends and returns a new empty "LOCLoanData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.LOCLoanDataType addNewLOCLoanData();
    
    /**
     * Unsets the "LOCLoanData" element
     */
    void unsetLOCLoanData();
    
    /**
     * Gets the "BaseDtKey" element
     */
    java.lang.String getBaseDtKey();
    
    /**
     * Gets (as xml) the "BaseDtKey" element
     */
    com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum xgetBaseDtKey();
    
    /**
     * True if has "BaseDtKey" element
     */
    boolean isSetBaseDtKey();
    
    /**
     * Sets the "BaseDtKey" element
     */
    void setBaseDtKey(java.lang.String baseDtKey);
    
    /**
     * Sets (as xml) the "BaseDtKey" element
     */
    void xsetBaseDtKey(com.cibeg.www.esb.common.v5_5.enums.LoanBaseDateKeyOpenEnum baseDtKey);
    
    /**
     * Unsets the "BaseDtKey" element
     */
    void unsetBaseDtKey();
    
    /**
     * Gets the "SchedGenMethod" element
     */
    java.lang.String getSchedGenMethod();
    
    /**
     * Gets (as xml) the "SchedGenMethod" element
     */
    com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum xgetSchedGenMethod();
    
    /**
     * True if has "SchedGenMethod" element
     */
    boolean isSetSchedGenMethod();
    
    /**
     * Sets the "SchedGenMethod" element
     */
    void setSchedGenMethod(java.lang.String schedGenMethod);
    
    /**
     * Sets (as xml) the "SchedGenMethod" element
     */
    void xsetSchedGenMethod(com.cibeg.www.esb.common.v5_5.enums.InterestCommForwardBackwardKeyOpenEnum schedGenMethod);
    
    /**
     * Unsets the "SchedGenMethod" element
     */
    void unsetSchedGenMethod();
    
    /**
     * Gets the "WriteOffReason" element
     */
    java.lang.String getWriteOffReason();
    
    /**
     * Gets (as xml) the "WriteOffReason" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetWriteOffReason();
    
    /**
     * True if has "WriteOffReason" element
     */
    boolean isSetWriteOffReason();
    
    /**
     * Sets the "WriteOffReason" element
     */
    void setWriteOffReason(java.lang.String writeOffReason);
    
    /**
     * Sets (as xml) the "WriteOffReason" element
     */
    void xsetWriteOffReason(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type writeOffReason);
    
    /**
     * Unsets the "WriteOffReason" element
     */
    void unsetWriteOffReason();
    
    /**
     * Gets the "WriteOffRespParty" element
     */
    java.lang.String getWriteOffRespParty();
    
    /**
     * Gets (as xml) the "WriteOffRespParty" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C80Type xgetWriteOffRespParty();
    
    /**
     * True if has "WriteOffRespParty" element
     */
    boolean isSetWriteOffRespParty();
    
    /**
     * Sets the "WriteOffRespParty" element
     */
    void setWriteOffRespParty(java.lang.String writeOffRespParty);
    
    /**
     * Sets (as xml) the "WriteOffRespParty" element
     */
    void xsetWriteOffRespParty(com.cibeg.www.esb.common.v5_5.simpletypes.C80Type writeOffRespParty);
    
    /**
     * Unsets the "WriteOffRespParty" element
     */
    void unsetWriteOffRespParty();
    
    /**
     * Gets the "AppRefNum" element
     */
    java.lang.String getAppRefNum();
    
    /**
     * Gets (as xml) the "AppRefNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C35Type xgetAppRefNum();
    
    /**
     * True if has "AppRefNum" element
     */
    boolean isSetAppRefNum();
    
    /**
     * Sets the "AppRefNum" element
     */
    void setAppRefNum(java.lang.String appRefNum);
    
    /**
     * Sets (as xml) the "AppRefNum" element
     */
    void xsetAppRefNum(com.cibeg.www.esb.common.v5_5.simpletypes.C35Type appRefNum);
    
    /**
     * Unsets the "AppRefNum" element
     */
    void unsetAppRefNum();
    
    /**
     * Gets array of all "AppOrigDt" elements
     */
    java.util.Calendar[] getAppOrigDtArray();
    
    /**
     * Gets ith "AppOrigDt" element
     */
    java.util.Calendar getAppOrigDtArray(int i);
    
    /**
     * Gets (as xml) array of all "AppOrigDt" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] xgetAppOrigDtArray();
    
    /**
     * Gets (as xml) ith "AppOrigDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetAppOrigDtArray(int i);
    
    /**
     * Returns number of "AppOrigDt" element
     */
    int sizeOfAppOrigDtArray();
    
    /**
     * Sets array of all "AppOrigDt" element
     */
    void setAppOrigDtArray(java.util.Calendar[] appOrigDtArray);
    
    /**
     * Sets ith "AppOrigDt" element
     */
    void setAppOrigDtArray(int i, java.util.Calendar appOrigDt);
    
    /**
     * Sets (as xml) array of all "AppOrigDt" element
     */
    void xsetAppOrigDtArray(com.cibeg.www.esb.common.v5_5.simpletypes.DateType[] appOrigDtArray);
    
    /**
     * Sets (as xml) ith "AppOrigDt" element
     */
    void xsetAppOrigDtArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.DateType appOrigDt);
    
    /**
     * Inserts the value as the ith "AppOrigDt" element
     */
    void insertAppOrigDt(int i, java.util.Calendar appOrigDt);
    
    /**
     * Appends the value as the last "AppOrigDt" element
     */
    void addAppOrigDt(java.util.Calendar appOrigDt);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AppOrigDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType insertNewAppOrigDt(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AppOrigDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType addNewAppOrigDt();
    
    /**
     * Removes the ith "AppOrigDt" element
     */
    void removeAppOrigDt(int i);
    
    /**
     * Gets the "Category" element
     */
    java.lang.String getCategory();
    
    /**
     * Gets (as xml) the "Category" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetCategory();
    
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
    void xsetCategory(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type category);
    
    /**
     * Unsets the "Category" element
     */
    void unsetCategory();
    
    /**
     * Gets the "CreditAssessIdent" element
     */
    java.lang.String getCreditAssessIdent();
    
    /**
     * Gets (as xml) the "CreditAssessIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetCreditAssessIdent();
    
    /**
     * True if has "CreditAssessIdent" element
     */
    boolean isSetCreditAssessIdent();
    
    /**
     * Sets the "CreditAssessIdent" element
     */
    void setCreditAssessIdent(java.lang.String creditAssessIdent);
    
    /**
     * Sets (as xml) the "CreditAssessIdent" element
     */
    void xsetCreditAssessIdent(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type creditAssessIdent);
    
    /**
     * Unsets the "CreditAssessIdent" element
     */
    void unsetCreditAssessIdent();
    
    /**
     * Gets the "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurrCode();
    
    /**
     * True if has "CurrCode" element
     */
    boolean isSetCurrCode();
    
    /**
     * Sets the "CurrCode" element
     */
    void setCurrCode(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType currCode);
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurrCode();
    
    /**
     * Unsets the "CurrCode" element
     */
    void unsetCurrCode();
    
    /**
     * Gets the "LoanType" element
     */
    java.lang.String getLoanType();
    
    /**
     * Gets (as xml) the "LoanType" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetLoanType();
    
    /**
     * True if has "LoanType" element
     */
    boolean isSetLoanType();
    
    /**
     * Sets the "LoanType" element
     */
    void setLoanType(java.lang.String loanType);
    
    /**
     * Sets (as xml) the "LoanType" element
     */
    void xsetLoanType(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type loanType);
    
    /**
     * Unsets the "LoanType" element
     */
    void unsetLoanType();
    
    /**
     * Gets the "LoanSubType" element
     */
    java.lang.String getLoanSubType();
    
    /**
     * Gets (as xml) the "LoanSubType" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetLoanSubType();
    
    /**
     * True if has "LoanSubType" element
     */
    boolean isSetLoanSubType();
    
    /**
     * Sets the "LoanSubType" element
     */
    void setLoanSubType(java.lang.String loanSubType);
    
    /**
     * Sets (as xml) the "LoanSubType" element
     */
    void xsetLoanSubType(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type loanSubType);
    
    /**
     * Unsets the "LoanSubType" element
     */
    void unsetLoanSubType();
    
    /**
     * Gets the "LoanSpread" element
     */
    java.math.BigDecimal getLoanSpread();
    
    /**
     * Gets (as xml) the "LoanSpread" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetLoanSpread();
    
    /**
     * True if has "LoanSpread" element
     */
    boolean isSetLoanSpread();
    
    /**
     * Sets the "LoanSpread" element
     */
    void setLoanSpread(java.math.BigDecimal loanSpread);
    
    /**
     * Sets (as xml) the "LoanSpread" element
     */
    void xsetLoanSpread(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type loanSpread);
    
    /**
     * Unsets the "LoanSpread" element
     */
    void unsetLoanSpread();
    
    /**
     * Gets the "PrincipalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPrincipalAmt();
    
    /**
     * True if has "PrincipalAmt" element
     */
    boolean isSetPrincipalAmt();
    
    /**
     * Sets the "PrincipalAmt" element
     */
    void setPrincipalAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType principalAmt);
    
    /**
     * Appends and returns a new empty "PrincipalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPrincipalAmt();
    
    /**
     * Unsets the "PrincipalAmt" element
     */
    void unsetPrincipalAmt();
    
    /**
     * Gets the "AmendedPrincipalAmtInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType getAmendedPrincipalAmtInfo();
    
    /**
     * True if has "AmendedPrincipalAmtInfo" element
     */
    boolean isSetAmendedPrincipalAmtInfo();
    
    /**
     * Sets the "AmendedPrincipalAmtInfo" element
     */
    void setAmendedPrincipalAmtInfo(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType amendedPrincipalAmtInfo);
    
    /**
     * Appends and returns a new empty "AmendedPrincipalAmtInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.AmendedPrincipleAmtInfoType addNewAmendedPrincipalAmtInfo();
    
    /**
     * Unsets the "AmendedPrincipalAmtInfo" element
     */
    void unsetAmendedPrincipalAmtInfo();
    
    /**
     * Gets the "BusinessDays" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType getBusinessDays();
    
    /**
     * True if has "BusinessDays" element
     */
    boolean isSetBusinessDays();
    
    /**
     * Sets the "BusinessDays" element
     */
    void setBusinessDays(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType businessDays);
    
    /**
     * Appends and returns a new empty "BusinessDays" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType addNewBusinessDays();
    
    /**
     * Unsets the "BusinessDays" element
     */
    void unsetBusinessDays();
    
    /**
     * Gets the "Term" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType getTerm();
    
    /**
     * True if has "Term" element
     */
    boolean isSetTerm();
    
    /**
     * Sets the "Term" element
     */
    void setTerm(com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType term);
    
    /**
     * Appends and returns a new empty "Term" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.TermType addNewTerm();
    
    /**
     * Unsets the "Term" element
     */
    void unsetTerm();
    
    /**
     * Gets the "GraceMonths" element
     */
    long getGraceMonths();
    
    /**
     * Gets (as xml) the "GraceMonths" element
     */
    org.apache.xmlbeans.XmlLong xgetGraceMonths();
    
    /**
     * True if has "GraceMonths" element
     */
    boolean isSetGraceMonths();
    
    /**
     * Sets the "GraceMonths" element
     */
    void setGraceMonths(long graceMonths);
    
    /**
     * Sets (as xml) the "GraceMonths" element
     */
    void xsetGraceMonths(org.apache.xmlbeans.XmlLong graceMonths);
    
    /**
     * Unsets the "GraceMonths" element
     */
    void unsetGraceMonths();
    
    /**
     * Gets the "AutoSchedInd" element
     */
    boolean getAutoSchedInd();
    
    /**
     * Gets (as xml) the "AutoSchedInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetAutoSchedInd();
    
    /**
     * True if has "AutoSchedInd" element
     */
    boolean isSetAutoSchedInd();
    
    /**
     * Sets the "AutoSchedInd" element
     */
    void setAutoSchedInd(boolean autoSchedInd);
    
    /**
     * Sets (as xml) the "AutoSchedInd" element
     */
    void xsetAutoSchedInd(org.apache.xmlbeans.XmlBoolean autoSchedInd);
    
    /**
     * Unsets the "AutoSchedInd" element
     */
    void unsetAutoSchedInd();
    
    /**
     * Gets the "DefineSchedInd" element
     */
    boolean getDefineSchedInd();
    
    /**
     * Gets (as xml) the "DefineSchedInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetDefineSchedInd();
    
    /**
     * True if has "DefineSchedInd" element
     */
    boolean isSetDefineSchedInd();
    
    /**
     * Sets the "DefineSchedInd" element
     */
    void setDefineSchedInd(boolean defineSchedInd);
    
    /**
     * Sets (as xml) the "DefineSchedInd" element
     */
    void xsetDefineSchedInd(org.apache.xmlbeans.XmlBoolean defineSchedInd);
    
    /**
     * Unsets the "DefineSchedInd" element
     */
    void unsetDefineSchedInd();
    
    /**
     * Gets the "InsuranceInd" element
     */
    boolean getInsuranceInd();
    
    /**
     * Gets (as xml) the "InsuranceInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetInsuranceInd();
    
    /**
     * True if has "InsuranceInd" element
     */
    boolean isSetInsuranceInd();
    
    /**
     * Sets the "InsuranceInd" element
     */
    void setInsuranceInd(boolean insuranceInd);
    
    /**
     * Sets (as xml) the "InsuranceInd" element
     */
    void xsetInsuranceInd(org.apache.xmlbeans.XmlBoolean insuranceInd);
    
    /**
     * Unsets the "InsuranceInd" element
     */
    void unsetInsuranceInd();
    
    /**
     * Gets the "CapitalizedIntInd" element
     */
    boolean getCapitalizedIntInd();
    
    /**
     * Gets (as xml) the "CapitalizedIntInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCapitalizedIntInd();
    
    /**
     * True if has "CapitalizedIntInd" element
     */
    boolean isSetCapitalizedIntInd();
    
    /**
     * Sets the "CapitalizedIntInd" element
     */
    void setCapitalizedIntInd(boolean capitalizedIntInd);
    
    /**
     * Sets (as xml) the "CapitalizedIntInd" element
     */
    void xsetCapitalizedIntInd(org.apache.xmlbeans.XmlBoolean capitalizedIntInd);
    
    /**
     * Unsets the "CapitalizedIntInd" element
     */
    void unsetCapitalizedIntInd();
    
    /**
     * Gets the "CapitalizedIntRepayInd" element
     */
    boolean getCapitalizedIntRepayInd();
    
    /**
     * Gets (as xml) the "CapitalizedIntRepayInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCapitalizedIntRepayInd();
    
    /**
     * True if has "CapitalizedIntRepayInd" element
     */
    boolean isSetCapitalizedIntRepayInd();
    
    /**
     * Sets the "CapitalizedIntRepayInd" element
     */
    void setCapitalizedIntRepayInd(boolean capitalizedIntRepayInd);
    
    /**
     * Sets (as xml) the "CapitalizedIntRepayInd" element
     */
    void xsetCapitalizedIntRepayInd(org.apache.xmlbeans.XmlBoolean capitalizedIntRepayInd);
    
    /**
     * Unsets the "CapitalizedIntRepayInd" element
     */
    void unsetCapitalizedIntRepayInd();
    
    /**
     * Gets the "SecuredInd" element
     */
    boolean getSecuredInd();
    
    /**
     * Gets (as xml) the "SecuredInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSecuredInd();
    
    /**
     * True if has "SecuredInd" element
     */
    boolean isSetSecuredInd();
    
    /**
     * Sets the "SecuredInd" element
     */
    void setSecuredInd(boolean securedInd);
    
    /**
     * Sets (as xml) the "SecuredInd" element
     */
    void xsetSecuredInd(org.apache.xmlbeans.XmlBoolean securedInd);
    
    /**
     * Unsets the "SecuredInd" element
     */
    void unsetSecuredInd();
    
    /**
     * Gets the "SendPaymentsInd" element
     */
    boolean getSendPaymentsInd();
    
    /**
     * Gets (as xml) the "SendPaymentsInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSendPaymentsInd();
    
    /**
     * True if has "SendPaymentsInd" element
     */
    boolean isSetSendPaymentsInd();
    
    /**
     * Sets the "SendPaymentsInd" element
     */
    void setSendPaymentsInd(boolean sendPaymentsInd);
    
    /**
     * Sets (as xml) the "SendPaymentsInd" element
     */
    void xsetSendPaymentsInd(org.apache.xmlbeans.XmlBoolean sendPaymentsInd);
    
    /**
     * Unsets the "SendPaymentsInd" element
     */
    void unsetSendPaymentsInd();
    
    /**
     * Gets the "IssueAdviceInd" element
     */
    boolean getIssueAdviceInd();
    
    /**
     * Gets (as xml) the "IssueAdviceInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIssueAdviceInd();
    
    /**
     * True if has "IssueAdviceInd" element
     */
    boolean isSetIssueAdviceInd();
    
    /**
     * Sets the "IssueAdviceInd" element
     */
    void setIssueAdviceInd(boolean issueAdviceInd);
    
    /**
     * Sets (as xml) the "IssueAdviceInd" element
     */
    void xsetIssueAdviceInd(org.apache.xmlbeans.XmlBoolean issueAdviceInd);
    
    /**
     * Unsets the "IssueAdviceInd" element
     */
    void unsetIssueAdviceInd();
    
    /**
     * Gets the "ReturnIntInd" element
     */
    boolean getReturnIntInd();
    
    /**
     * Gets (as xml) the "ReturnIntInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetReturnIntInd();
    
    /**
     * True if has "ReturnIntInd" element
     */
    boolean isSetReturnIntInd();
    
    /**
     * Sets the "ReturnIntInd" element
     */
    void setReturnIntInd(boolean returnIntInd);
    
    /**
     * Sets (as xml) the "ReturnIntInd" element
     */
    void xsetReturnIntInd(org.apache.xmlbeans.XmlBoolean returnIntInd);
    
    /**
     * Unsets the "ReturnIntInd" element
     */
    void unsetReturnIntInd();
    
    /**
     * Gets the "OldLoanRefList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType getOldLoanRefList();
    
    /**
     * True if has "OldLoanRefList" element
     */
    boolean isSetOldLoanRefList();
    
    /**
     * Sets the "OldLoanRefList" element
     */
    void setOldLoanRefList(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType oldLoanRefList);
    
    /**
     * Appends and returns a new empty "OldLoanRefList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.OldLoanRefListType addNewOldLoanRefList();
    
    /**
     * Unsets the "OldLoanRefList" element
     */
    void unsetOldLoanRefList();
    
    /**
     * Gets the "OldLoanIdent" element
     */
    java.lang.String getOldLoanIdent();
    
    /**
     * Gets (as xml) the "OldLoanIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetOldLoanIdent();
    
    /**
     * True if has "OldLoanIdent" element
     */
    boolean isSetOldLoanIdent();
    
    /**
     * Sets the "OldLoanIdent" element
     */
    void setOldLoanIdent(java.lang.String oldLoanIdent);
    
    /**
     * Sets (as xml) the "OldLoanIdent" element
     */
    void xsetOldLoanIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type oldLoanIdent);
    
    /**
     * Unsets the "OldLoanIdent" element
     */
    void unsetOldLoanIdent();
    
    /**
     * Gets array of all "CrossRefList" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType[] getCrossRefListArray();
    
    /**
     * Gets ith "CrossRefList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType getCrossRefListArray(int i);
    
    /**
     * Returns number of "CrossRefList" element
     */
    int sizeOfCrossRefListArray();
    
    /**
     * Sets array of all "CrossRefList" element
     */
    void setCrossRefListArray(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType[] crossRefListArray);
    
    /**
     * Sets ith "CrossRefList" element
     */
    void setCrossRefListArray(int i, com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType crossRefList);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CrossRefList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType insertNewCrossRefList(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CrossRefList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CrossRefListType addNewCrossRefList();
    
    /**
     * Removes the ith "CrossRefList" element
     */
    void removeCrossRefList(int i);
    
    /**
     * Gets the "EmployerCode" element
     */
    java.lang.String getEmployerCode();
    
    /**
     * Gets (as xml) the "EmployerCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetEmployerCode();
    
    /**
     * True if has "EmployerCode" element
     */
    boolean isSetEmployerCode();
    
    /**
     * Sets the "EmployerCode" element
     */
    void setEmployerCode(java.lang.String employerCode);
    
    /**
     * Sets (as xml) the "EmployerCode" element
     */
    void xsetEmployerCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type employerCode);
    
    /**
     * Unsets the "EmployerCode" element
     */
    void unsetEmployerCode();
    
    /**
     * Gets the "BankRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType getBankRemarks();
    
    /**
     * True if has "BankRemarks" element
     */
    boolean isSetBankRemarks();
    
    /**
     * Sets the "BankRemarks" element
     */
    void setBankRemarks(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType bankRemarks);
    
    /**
     * Appends and returns a new empty "BankRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankRemarksType addNewBankRemarks();
    
    /**
     * Unsets the "BankRemarks" element
     */
    void unsetBankRemarks();
    
    /**
     * Gets the "PartyRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType getPartyRemarks();
    
    /**
     * True if has "PartyRemarks" element
     */
    boolean isSetPartyRemarks();
    
    /**
     * Sets the "PartyRemarks" element
     */
    void setPartyRemarks(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType partyRemarks);
    
    /**
     * Appends and returns a new empty "PartyRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.PartyRemarksType addNewPartyRemarks();
    
    /**
     * Unsets the "PartyRemarks" element
     */
    void unsetPartyRemarks();
    
    /**
     * Gets the "PartyRefNum" element
     */
    java.lang.String getPartyRefNum();
    
    /**
     * Gets (as xml) the "PartyRefNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetPartyRefNum();
    
    /**
     * True if has "PartyRefNum" element
     */
    boolean isSetPartyRefNum();
    
    /**
     * Sets the "PartyRefNum" element
     */
    void setPartyRefNum(java.lang.String partyRefNum);
    
    /**
     * Sets (as xml) the "PartyRefNum" element
     */
    void xsetPartyRefNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type partyRefNum);
    
    /**
     * Unsets the "PartyRefNum" element
     */
    void unsetPartyRefNum();
    
    /**
     * Gets the "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType getRelationshipMgr();
    
    /**
     * True if has "RelationshipMgr" element
     */
    boolean isSetRelationshipMgr();
    
    /**
     * Sets the "RelationshipMgr" element
     */
    void setRelationshipMgr(com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType relationshipMgr);
    
    /**
     * Appends and returns a new empty "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.RelationshipMgrType addNewRelationshipMgr();
    
    /**
     * Unsets the "RelationshipMgr" element
     */
    void unsetRelationshipMgr();
    
    /**
     * Gets the "SalesOfficerIdent" element
     */
    java.lang.String getSalesOfficerIdent();
    
    /**
     * Gets (as xml) the "SalesOfficerIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetSalesOfficerIdent();
    
    /**
     * True if has "SalesOfficerIdent" element
     */
    boolean isSetSalesOfficerIdent();
    
    /**
     * Sets the "SalesOfficerIdent" element
     */
    void setSalesOfficerIdent(java.lang.String salesOfficerIdent);
    
    /**
     * Sets (as xml) the "SalesOfficerIdent" element
     */
    void xsetSalesOfficerIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type salesOfficerIdent);
    
    /**
     * Unsets the "SalesOfficerIdent" element
     */
    void unsetSalesOfficerIdent();
    
    /**
     * Gets the "FacilityIdent" element
     */
    java.lang.String getFacilityIdent();
    
    /**
     * Gets (as xml) the "FacilityIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFacilityIdent();
    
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
    void xsetFacilityIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type facilityIdent);
    
    /**
     * Unsets the "FacilityIdent" element
     */
    void unsetFacilityIdent();
    
    /**
     * Gets the "CountryRiskCode" element
     */
    java.lang.String getCountryRiskCode();
    
    /**
     * Gets (as xml) the "CountryRiskCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C40Type xgetCountryRiskCode();
    
    /**
     * True if has "CountryRiskCode" element
     */
    boolean isSetCountryRiskCode();
    
    /**
     * Sets the "CountryRiskCode" element
     */
    void setCountryRiskCode(java.lang.String countryRiskCode);
    
    /**
     * Sets (as xml) the "CountryRiskCode" element
     */
    void xsetCountryRiskCode(com.cibeg.www.esb.common.v5_5.simpletypes.C40Type countryRiskCode);
    
    /**
     * Unsets the "CountryRiskCode" element
     */
    void unsetCountryRiskCode();
    
    /**
     * Gets the "LegalActionInd" element
     */
    boolean getLegalActionInd();
    
    /**
     * Gets (as xml) the "LegalActionInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetLegalActionInd();
    
    /**
     * True if has "LegalActionInd" element
     */
    boolean isSetLegalActionInd();
    
    /**
     * Sets the "LegalActionInd" element
     */
    void setLegalActionInd(boolean legalActionInd);
    
    /**
     * Sets (as xml) the "LegalActionInd" element
     */
    void xsetLegalActionInd(org.apache.xmlbeans.XmlBoolean legalActionInd);
    
    /**
     * Unsets the "LegalActionInd" element
     */
    void unsetLegalActionInd();
    
    /**
     * Gets the "LegalIssueInd" element
     */
    boolean getLegalIssueInd();
    
    /**
     * Gets (as xml) the "LegalIssueInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetLegalIssueInd();
    
    /**
     * True if has "LegalIssueInd" element
     */
    boolean isSetLegalIssueInd();
    
    /**
     * Sets the "LegalIssueInd" element
     */
    void setLegalIssueInd(boolean legalIssueInd);
    
    /**
     * Sets (as xml) the "LegalIssueInd" element
     */
    void xsetLegalIssueInd(org.apache.xmlbeans.XmlBoolean legalIssueInd);
    
    /**
     * Unsets the "LegalIssueInd" element
     */
    void unsetLegalIssueInd();
    
    /**
     * Gets the "OrgFacilityIdent" element
     */
    java.lang.String getOrgFacilityIdent();
    
    /**
     * Gets (as xml) the "OrgFacilityIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetOrgFacilityIdent();
    
    /**
     * True if has "OrgFacilityIdent" element
     */
    boolean isSetOrgFacilityIdent();
    
    /**
     * Sets the "OrgFacilityIdent" element
     */
    void setOrgFacilityIdent(java.lang.String orgFacilityIdent);
    
    /**
     * Sets (as xml) the "OrgFacilityIdent" element
     */
    void xsetOrgFacilityIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type orgFacilityIdent);
    
    /**
     * Unsets the "OrgFacilityIdent" element
     */
    void unsetOrgFacilityIdent();
    
    /**
     * Gets the "GuarPartyIdent" element
     */
    java.lang.String getGuarPartyIdent();
    
    /**
     * Gets (as xml) the "GuarPartyIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetGuarPartyIdent();
    
    /**
     * True if has "GuarPartyIdent" element
     */
    boolean isSetGuarPartyIdent();
    
    /**
     * Sets the "GuarPartyIdent" element
     */
    void setGuarPartyIdent(java.lang.String guarPartyIdent);
    
    /**
     * Sets (as xml) the "GuarPartyIdent" element
     */
    void xsetGuarPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type guarPartyIdent);
    
    /**
     * Unsets the "GuarPartyIdent" element
     */
    void unsetGuarPartyIdent();
    
    /**
     * Gets the "RoundingRuleIdent" element
     */
    java.lang.String getRoundingRuleIdent();
    
    /**
     * Gets (as xml) the "RoundingRuleIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetRoundingRuleIdent();
    
    /**
     * True if has "RoundingRuleIdent" element
     */
    boolean isSetRoundingRuleIdent();
    
    /**
     * Sets the "RoundingRuleIdent" element
     */
    void setRoundingRuleIdent(java.lang.String roundingRuleIdent);
    
    /**
     * Sets (as xml) the "RoundingRuleIdent" element
     */
    void xsetRoundingRuleIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type roundingRuleIdent);
    
    /**
     * Unsets the "RoundingRuleIdent" element
     */
    void unsetRoundingRuleIdent();
    
    /**
     * Gets the "BeneficiaryBankData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType getBeneficiaryBankData();
    
    /**
     * True if has "BeneficiaryBankData" element
     */
    boolean isSetBeneficiaryBankData();
    
    /**
     * Sets the "BeneficiaryBankData" element
     */
    void setBeneficiaryBankData(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType beneficiaryBankData);
    
    /**
     * Appends and returns a new empty "BeneficiaryBankData" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BeneficiaryBankDataType addNewBeneficiaryBankData();
    
    /**
     * Unsets the "BeneficiaryBankData" element
     */
    void unsetBeneficiaryBankData();
    
    /**
     * Gets the "BankToBankInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType getBankToBankInfo();
    
    /**
     * True if has "BankToBankInfo" element
     */
    boolean isSetBankToBankInfo();
    
    /**
     * Sets the "BankToBankInfo" element
     */
    void setBankToBankInfo(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType bankToBankInfo);
    
    /**
     * Appends and returns a new empty "BankToBankInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BankToBankInfoType addNewBankToBankInfo();
    
    /**
     * Unsets the "BankToBankInfo" element
     */
    void unsetBankToBankInfo();
    
    /**
     * Gets the "PrincLiqAcct" element
     */
    java.lang.String getPrincLiqAcct();
    
    /**
     * Gets (as xml) the "PrincLiqAcct" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPrincLiqAcct();
    
    /**
     * True if has "PrincLiqAcct" element
     */
    boolean isSetPrincLiqAcct();
    
    /**
     * Sets the "PrincLiqAcct" element
     */
    void setPrincLiqAcct(java.lang.String princLiqAcct);
    
    /**
     * Sets (as xml) the "PrincLiqAcct" element
     */
    void xsetPrincLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type princLiqAcct);
    
    /**
     * Unsets the "PrincLiqAcct" element
     */
    void unsetPrincLiqAcct();
    
    /**
     * Gets the "InterestLiqAcct" element
     */
    java.lang.String getInterestLiqAcct();
    
    /**
     * Gets (as xml) the "InterestLiqAcct" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetInterestLiqAcct();
    
    /**
     * True if has "InterestLiqAcct" element
     */
    boolean isSetInterestLiqAcct();
    
    /**
     * Sets the "InterestLiqAcct" element
     */
    void setInterestLiqAcct(java.lang.String interestLiqAcct);
    
    /**
     * Sets (as xml) the "InterestLiqAcct" element
     */
    void xsetInterestLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type interestLiqAcct);
    
    /**
     * Unsets the "InterestLiqAcct" element
     */
    void unsetInterestLiqAcct();
    
    /**
     * Gets the "ChargeLiqAcct" element
     */
    java.lang.String getChargeLiqAcct();
    
    /**
     * Gets (as xml) the "ChargeLiqAcct" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetChargeLiqAcct();
    
    /**
     * True if has "ChargeLiqAcct" element
     */
    boolean isSetChargeLiqAcct();
    
    /**
     * Sets the "ChargeLiqAcct" element
     */
    void setChargeLiqAcct(java.lang.String chargeLiqAcct);
    
    /**
     * Sets (as xml) the "ChargeLiqAcct" element
     */
    void xsetChargeLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type chargeLiqAcct);
    
    /**
     * Unsets the "ChargeLiqAcct" element
     */
    void unsetChargeLiqAcct();
    
    /**
     * Gets the "CommLiqAcct" element
     */
    java.lang.String getCommLiqAcct();
    
    /**
     * Gets (as xml) the "CommLiqAcct" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetCommLiqAcct();
    
    /**
     * True if has "CommLiqAcct" element
     */
    boolean isSetCommLiqAcct();
    
    /**
     * Sets the "CommLiqAcct" element
     */
    void setCommLiqAcct(java.lang.String commLiqAcct);
    
    /**
     * Sets (as xml) the "CommLiqAcct" element
     */
    void xsetCommLiqAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type commLiqAcct);
    
    /**
     * Unsets the "CommLiqAcct" element
     */
    void unsetCommLiqAcct();
    
    /**
     * Gets the "FeeAcct" element
     */
    java.lang.String getFeeAcct();
    
    /**
     * Gets (as xml) the "FeeAcct" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFeeAcct();
    
    /**
     * True if has "FeeAcct" element
     */
    boolean isSetFeeAcct();
    
    /**
     * Sets the "FeeAcct" element
     */
    void setFeeAcct(java.lang.String feeAcct);
    
    /**
     * Sets (as xml) the "FeeAcct" element
     */
    void xsetFeeAcct(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type feeAcct);
    
    /**
     * Unsets the "FeeAcct" element
     */
    void unsetFeeAcct();
    
    /**
     * Gets the "LiqMode" element
     */
    com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType.Enum getLiqMode();
    
    /**
     * Gets (as xml) the "LiqMode" element
     */
    com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType xgetLiqMode();
    
    /**
     * True if has "LiqMode" element
     */
    boolean isSetLiqMode();
    
    /**
     * Sets the "LiqMode" element
     */
    void setLiqMode(com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType.Enum liqMode);
    
    /**
     * Sets (as xml) the "LiqMode" element
     */
    void xsetLiqMode(com.cibeg.www.esb.common.v5_5.enums.InitialLiquidationModeOpenEnumType liqMode);
    
    /**
     * Unsets the "LiqMode" element
     */
    void unsetLiqMode();
    
    /**
     * Gets the "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType getInterest();
    
    /**
     * True if has "Interest" element
     */
    boolean isSetInterest();
    
    /**
     * Sets the "Interest" element
     */
    void setInterest(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType interest);
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AccountInterestType addNewInterest();
    
    /**
     * Unsets the "Interest" element
     */
    void unsetInterest();
    
    /**
     * Gets array of all "Charge" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] getChargeArray();
    
    /**
     * Gets ith "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType getChargeArray(int i);
    
    /**
     * Returns number of "Charge" element
     */
    int sizeOfChargeArray();
    
    /**
     * Sets array of all "Charge" element
     */
    void setChargeArray(com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType[] chargeArray);
    
    /**
     * Sets ith "Charge" element
     */
    void setChargeArray(int i, com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType charge);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType insertNewCharge(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType addNewCharge();
    
    /**
     * Removes the ith "Charge" element
     */
    void removeCharge(int i);
    
    /**
     * Gets the "Commission" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType getCommission();
    
    /**
     * True if has "Commission" element
     */
    boolean isSetCommission();
    
    /**
     * Sets the "Commission" element
     */
    void setCommission(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType commission);
    
    /**
     * Appends and returns a new empty "Commission" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CommissionType addNewCommission();
    
    /**
     * Unsets the "Commission" element
     */
    void unsetCommission();
    
    /**
     * Gets the "CreditProdScheduleInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType getCreditProdScheduleInfoDetails();
    
    /**
     * True if has "CreditProdScheduleInfoDetails" element
     */
    boolean isSetCreditProdScheduleInfoDetails();
    
    /**
     * Sets the "CreditProdScheduleInfoDetails" element
     */
    void setCreditProdScheduleInfoDetails(com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType creditProdScheduleInfoDetails);
    
    /**
     * Appends and returns a new empty "CreditProdScheduleInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdScheduleInfoDetailsType addNewCreditProdScheduleInfoDetails();
    
    /**
     * Unsets the "CreditProdScheduleInfoDetails" element
     */
    void unsetCreditProdScheduleInfoDetails();
    
    /**
     * Gets the "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType getAthStatus();
    
    /**
     * True if has "AthStatus" element
     */
    boolean isSetAthStatus();
    
    /**
     * Sets the "AthStatus" element
     */
    void setAthStatus(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType athStatus);
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AuthorizationStatusType addNewAthStatus();
    
    /**
     * Unsets the "AthStatus" element
     */
    void unsetAthStatus();
    
    /**
     * Gets the "PiRateInd" element
     */
    boolean getPiRateInd();
    
    /**
     * Gets (as xml) the "PiRateInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetPiRateInd();
    
    /**
     * True if has "PiRateInd" element
     */
    boolean isSetPiRateInd();
    
    /**
     * Sets the "PiRateInd" element
     */
    void setPiRateInd(boolean piRateInd);
    
    /**
     * Sets (as xml) the "PiRateInd" element
     */
    void xsetPiRateInd(org.apache.xmlbeans.XmlBoolean piRateInd);
    
    /**
     * Unsets the "PiRateInd" element
     */
    void unsetPiRateInd();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetBranchId();
    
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
    void xsetBranchId(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * Gets the "BuyerCode" element
     */
    java.lang.String getBuyerCode();
    
    /**
     * Gets (as xml) the "BuyerCode" element
     */
    org.apache.xmlbeans.XmlString xgetBuyerCode();
    
    /**
     * True if has "BuyerCode" element
     */
    boolean isSetBuyerCode();
    
    /**
     * Sets the "BuyerCode" element
     */
    void setBuyerCode(java.lang.String buyerCode);
    
    /**
     * Sets (as xml) the "BuyerCode" element
     */
    void xsetBuyerCode(org.apache.xmlbeans.XmlString buyerCode);
    
    /**
     * Unsets the "BuyerCode" element
     */
    void unsetBuyerCode();
    
    /**
     * Gets the "SupportAmt" element
     */
    java.lang.String getSupportAmt();
    
    /**
     * Gets (as xml) the "SupportAmt" element
     */
    org.apache.xmlbeans.XmlString xgetSupportAmt();
    
    /**
     * True if has "SupportAmt" element
     */
    boolean isSetSupportAmt();
    
    /**
     * Sets the "SupportAmt" element
     */
    void setSupportAmt(java.lang.String supportAmt);
    
    /**
     * Sets (as xml) the "SupportAmt" element
     */
    void xsetSupportAmt(org.apache.xmlbeans.XmlString supportAmt);
    
    /**
     * Unsets the "SupportAmt" element
     */
    void unsetSupportAmt();
    
    /**
     * Gets the "SupportTenor" element
     */
    java.lang.String getSupportTenor();
    
    /**
     * Gets (as xml) the "SupportTenor" element
     */
    org.apache.xmlbeans.XmlString xgetSupportTenor();
    
    /**
     * True if has "SupportTenor" element
     */
    boolean isSetSupportTenor();
    
    /**
     * Sets the "SupportTenor" element
     */
    void setSupportTenor(java.lang.String supportTenor);
    
    /**
     * Sets (as xml) the "SupportTenor" element
     */
    void xsetSupportTenor(org.apache.xmlbeans.XmlString supportTenor);
    
    /**
     * Unsets the "SupportTenor" element
     */
    void unsetSupportTenor();
    
    /**
     * Gets the "InterestOffAcct" element
     */
    java.lang.String getInterestOffAcct();
    
    /**
     * Gets (as xml) the "InterestOffAcct" element
     */
    org.apache.xmlbeans.XmlString xgetInterestOffAcct();
    
    /**
     * True if has "InterestOffAcct" element
     */
    boolean isSetInterestOffAcct();
    
    /**
     * Sets the "InterestOffAcct" element
     */
    void setInterestOffAcct(java.lang.String interestOffAcct);
    
    /**
     * Sets (as xml) the "InterestOffAcct" element
     */
    void xsetInterestOffAcct(org.apache.xmlbeans.XmlString interestOffAcct);
    
    /**
     * Unsets the "InterestOffAcct" element
     */
    void unsetInterestOffAcct();
    
    /**
     * Gets the "PrincipleOffAcct" element
     */
    java.lang.String getPrincipleOffAcct();
    
    /**
     * Gets (as xml) the "PrincipleOffAcct" element
     */
    org.apache.xmlbeans.XmlString xgetPrincipleOffAcct();
    
    /**
     * True if has "PrincipleOffAcct" element
     */
    boolean isSetPrincipleOffAcct();
    
    /**
     * Sets the "PrincipleOffAcct" element
     */
    void setPrincipleOffAcct(java.lang.String principleOffAcct);
    
    /**
     * Sets (as xml) the "PrincipleOffAcct" element
     */
    void xsetPrincipleOffAcct(org.apache.xmlbeans.XmlString principleOffAcct);
    
    /**
     * Unsets the "PrincipleOffAcct" element
     */
    void unsetPrincipleOffAcct();
    
    /**
     * Gets the "ChannelInfo" element
     */
    java.lang.String getChannelInfo();
    
    /**
     * Gets (as xml) the "ChannelInfo" element
     */
    org.apache.xmlbeans.XmlString xgetChannelInfo();
    
    /**
     * True if has "ChannelInfo" element
     */
    boolean isSetChannelInfo();
    
    /**
     * Sets the "ChannelInfo" element
     */
    void setChannelInfo(java.lang.String channelInfo);
    
    /**
     * Sets (as xml) the "ChannelInfo" element
     */
    void xsetChannelInfo(org.apache.xmlbeans.XmlString channelInfo);
    
    /**
     * Unsets the "ChannelInfo" element
     */
    void unsetChannelInfo();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.CreditProdInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
