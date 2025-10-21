/*
 * XML Type:  LoanAppInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans;


/**
 * An XML LoanAppInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public interface LoanAppInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LoanAppInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("loanappinfotypeeb4atype");
    
    /**
     * Gets the "PersonalLoanAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PersonalLoanAppInfoType getPersonalLoanAppInfo();
    
    /**
     * True if has "PersonalLoanAppInfo" element
     */
    boolean isSetPersonalLoanAppInfo();
    
    /**
     * Sets the "PersonalLoanAppInfo" element
     */
    void setPersonalLoanAppInfo(com.cibeg.www.esb.financial.objects.v7_0.loans.PersonalLoanAppInfoType personalLoanAppInfo);
    
    /**
     * Appends and returns a new empty "PersonalLoanAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PersonalLoanAppInfoType addNewPersonalLoanAppInfo();
    
    /**
     * Unsets the "PersonalLoanAppInfo" element
     */
    void unsetPersonalLoanAppInfo();
    
    /**
     * Gets the "CreditCardAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.CreditCardAppInfoType getCreditCardAppInfo();
    
    /**
     * True if has "CreditCardAppInfo" element
     */
    boolean isSetCreditCardAppInfo();
    
    /**
     * Sets the "CreditCardAppInfo" element
     */
    void setCreditCardAppInfo(com.cibeg.www.esb.financial.objects.v7_0.loans.CreditCardAppInfoType creditCardAppInfo);
    
    /**
     * Appends and returns a new empty "CreditCardAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.CreditCardAppInfoType addNewCreditCardAppInfo();
    
    /**
     * Unsets the "CreditCardAppInfo" element
     */
    void unsetCreditCardAppInfo();
    
    /**
     * Gets the "AutoLoanAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.AutoLoanAppInfoType getAutoLoanAppInfo();
    
    /**
     * True if has "AutoLoanAppInfo" element
     */
    boolean isSetAutoLoanAppInfo();
    
    /**
     * Sets the "AutoLoanAppInfo" element
     */
    void setAutoLoanAppInfo(com.cibeg.www.esb.financial.objects.v7_0.loans.AutoLoanAppInfoType autoLoanAppInfo);
    
    /**
     * Appends and returns a new empty "AutoLoanAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.AutoLoanAppInfoType addNewAutoLoanAppInfo();
    
    /**
     * Unsets the "AutoLoanAppInfo" element
     */
    void unsetAutoLoanAppInfo();
    
    /**
     * Gets the "ProductType" element
     */
    java.lang.String getProductType();
    
    /**
     * Gets (as xml) the "ProductType" element
     */
    org.apache.xmlbeans.XmlString xgetProductType();
    
    /**
     * Sets the "ProductType" element
     */
    void setProductType(java.lang.String productType);
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    void xsetProductType(org.apache.xmlbeans.XmlString productType);
    
    /**
     * Gets the "AppSourceCode" element
     */
    java.lang.String getAppSourceCode();
    
    /**
     * Gets (as xml) the "AppSourceCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetAppSourceCode();
    
    /**
     * True if has "AppSourceCode" element
     */
    boolean isSetAppSourceCode();
    
    /**
     * Sets the "AppSourceCode" element
     */
    void setAppSourceCode(java.lang.String appSourceCode);
    
    /**
     * Sets (as xml) the "AppSourceCode" element
     */
    void xsetAppSourceCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type appSourceCode);
    
    /**
     * Unsets the "AppSourceCode" element
     */
    void unsetAppSourceCode();
    
    /**
     * Gets the "AFUAppReceivedDt" element
     */
    java.util.Calendar getAFUAppReceivedDt();
    
    /**
     * Gets (as xml) the "AFUAppReceivedDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetAFUAppReceivedDt();
    
    /**
     * True if has "AFUAppReceivedDt" element
     */
    boolean isSetAFUAppReceivedDt();
    
    /**
     * Sets the "AFUAppReceivedDt" element
     */
    void setAFUAppReceivedDt(java.util.Calendar afuAppReceivedDt);
    
    /**
     * Sets (as xml) the "AFUAppReceivedDt" element
     */
    void xsetAFUAppReceivedDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType afuAppReceivedDt);
    
    /**
     * Unsets the "AFUAppReceivedDt" element
     */
    void unsetAFUAppReceivedDt();
    
    /**
     * Gets the "SalesReceivedDt" element
     */
    java.util.Calendar getSalesReceivedDt();
    
    /**
     * Gets (as xml) the "SalesReceivedDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetSalesReceivedDt();
    
    /**
     * True if has "SalesReceivedDt" element
     */
    boolean isSetSalesReceivedDt();
    
    /**
     * Sets the "SalesReceivedDt" element
     */
    void setSalesReceivedDt(java.util.Calendar salesReceivedDt);
    
    /**
     * Sets (as xml) the "SalesReceivedDt" element
     */
    void xsetSalesReceivedDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType salesReceivedDt);
    
    /**
     * Unsets the "SalesReceivedDt" element
     */
    void unsetSalesReceivedDt();
    
    /**
     * Gets the "ProgramCode" element
     */
    java.lang.String getProgramCode();
    
    /**
     * Gets (as xml) the "ProgramCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetProgramCode();
    
    /**
     * True if has "ProgramCode" element
     */
    boolean isSetProgramCode();
    
    /**
     * Sets the "ProgramCode" element
     */
    void setProgramCode(java.lang.String programCode);
    
    /**
     * Sets (as xml) the "ProgramCode" element
     */
    void xsetProgramCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type programCode);
    
    /**
     * Unsets the "ProgramCode" element
     */
    void unsetProgramCode();
    
    /**
     * Gets the "ProgramName" element
     */
    java.lang.String getProgramName();
    
    /**
     * Gets (as xml) the "ProgramName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type xgetProgramName();
    
    /**
     * True if has "ProgramName" element
     */
    boolean isSetProgramName();
    
    /**
     * Sets the "ProgramName" element
     */
    void setProgramName(java.lang.String programName);
    
    /**
     * Sets (as xml) the "ProgramName" element
     */
    void xsetProgramName(com.cibeg.www.esb.common.v7_0.simpletypes.NC50Type programName);
    
    /**
     * Unsets the "ProgramName" element
     */
    void unsetProgramName();
    
    /**
     * Gets the "SalesAgentCode" element
     */
    java.lang.String getSalesAgentCode();
    
    /**
     * Gets (as xml) the "SalesAgentCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetSalesAgentCode();
    
    /**
     * True if has "SalesAgentCode" element
     */
    boolean isSetSalesAgentCode();
    
    /**
     * Sets the "SalesAgentCode" element
     */
    void setSalesAgentCode(java.lang.String salesAgentCode);
    
    /**
     * Sets (as xml) the "SalesAgentCode" element
     */
    void xsetSalesAgentCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type salesAgentCode);
    
    /**
     * Unsets the "SalesAgentCode" element
     */
    void unsetSalesAgentCode();
    
    /**
     * Gets the "DirectDebitPercent" element
     */
    java.math.BigDecimal getDirectDebitPercent();
    
    /**
     * Gets (as xml) the "DirectDebitPercent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetDirectDebitPercent();
    
    /**
     * True if has "DirectDebitPercent" element
     */
    boolean isSetDirectDebitPercent();
    
    /**
     * Sets the "DirectDebitPercent" element
     */
    void setDirectDebitPercent(java.math.BigDecimal directDebitPercent);
    
    /**
     * Sets (as xml) the "DirectDebitPercent" element
     */
    void xsetDirectDebitPercent(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type directDebitPercent);
    
    /**
     * Unsets the "DirectDebitPercent" element
     */
    void unsetDirectDebitPercent();
    
    /**
     * Gets the "CardPartyIdent" element
     */
    java.lang.String getCardPartyIdent();
    
    /**
     * Gets (as xml) the "CardPartyIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type xgetCardPartyIdent();
    
    /**
     * True if has "CardPartyIdent" element
     */
    boolean isSetCardPartyIdent();
    
    /**
     * Sets the "CardPartyIdent" element
     */
    void setCardPartyIdent(java.lang.String cardPartyIdent);
    
    /**
     * Sets (as xml) the "CardPartyIdent" element
     */
    void xsetCardPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC15Type cardPartyIdent);
    
    /**
     * Unsets the "CardPartyIdent" element
     */
    void unsetCardPartyIdent();
    
    /**
     * Gets the "RiskCategoryCode" element
     */
    java.lang.String getRiskCategoryCode();
    
    /**
     * Gets (as xml) the "RiskCategoryCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type xgetRiskCategoryCode();
    
    /**
     * True if has "RiskCategoryCode" element
     */
    boolean isSetRiskCategoryCode();
    
    /**
     * Sets the "RiskCategoryCode" element
     */
    void setRiskCategoryCode(java.lang.String riskCategoryCode);
    
    /**
     * Sets (as xml) the "RiskCategoryCode" element
     */
    void xsetRiskCategoryCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC40Type riskCategoryCode);
    
    /**
     * Unsets the "RiskCategoryCode" element
     */
    void unsetRiskCategoryCode();
    
    /**
     * Gets the "RecievedDocuments" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.RecievedDocsType getRecievedDocuments();
    
    /**
     * True if has "RecievedDocuments" element
     */
    boolean isSetRecievedDocuments();
    
    /**
     * Sets the "RecievedDocuments" element
     */
    void setRecievedDocuments(com.cibeg.www.esb.financial.objects.v7_0.loans.RecievedDocsType recievedDocuments);
    
    /**
     * Appends and returns a new empty "RecievedDocuments" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.RecievedDocsType addNewRecievedDocuments();
    
    /**
     * Unsets the "RecievedDocuments" element
     */
    void unsetRecievedDocuments();
    
    /**
     * Gets the "ApplSalvageDt" element
     */
    java.util.Calendar getApplSalvageDt();
    
    /**
     * Gets (as xml) the "ApplSalvageDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetApplSalvageDt();
    
    /**
     * True if has "ApplSalvageDt" element
     */
    boolean isSetApplSalvageDt();
    
    /**
     * Sets the "ApplSalvageDt" element
     */
    void setApplSalvageDt(java.util.Calendar applSalvageDt);
    
    /**
     * Sets (as xml) the "ApplSalvageDt" element
     */
    void xsetApplSalvageDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType applSalvageDt);
    
    /**
     * Unsets the "ApplSalvageDt" element
     */
    void unsetApplSalvageDt();
    
    /**
     * Gets the "ApplReviseDt" element
     */
    java.util.Calendar getApplReviseDt();
    
    /**
     * Gets (as xml) the "ApplReviseDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetApplReviseDt();
    
    /**
     * True if has "ApplReviseDt" element
     */
    boolean isSetApplReviseDt();
    
    /**
     * Sets the "ApplReviseDt" element
     */
    void setApplReviseDt(java.util.Calendar applReviseDt);
    
    /**
     * Sets (as xml) the "ApplReviseDt" element
     */
    void xsetApplReviseDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType applReviseDt);
    
    /**
     * Unsets the "ApplReviseDt" element
     */
    void unsetApplReviseDt();
    
    /**
     * Gets the "CreditExposure" element
     */
    java.lang.String getCreditExposure();
    
    /**
     * Gets (as xml) the "CreditExposure" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCreditExposure();
    
    /**
     * True if has "CreditExposure" element
     */
    boolean isSetCreditExposure();
    
    /**
     * Sets the "CreditExposure" element
     */
    void setCreditExposure(java.lang.String creditExposure);
    
    /**
     * Sets (as xml) the "CreditExposure" element
     */
    void xsetCreditExposure(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type creditExposure);
    
    /**
     * Unsets the "CreditExposure" element
     */
    void unsetCreditExposure();
    
    /**
     * Gets the "AppReviewerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.AppReviewerInfoType getAppReviewerInfo();
    
    /**
     * True if has "AppReviewerInfo" element
     */
    boolean isSetAppReviewerInfo();
    
    /**
     * Sets the "AppReviewerInfo" element
     */
    void setAppReviewerInfo(com.cibeg.www.esb.financial.objects.v7_0.loans.AppReviewerInfoType appReviewerInfo);
    
    /**
     * Appends and returns a new empty "AppReviewerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.AppReviewerInfoType addNewAppReviewerInfo();
    
    /**
     * Unsets the "AppReviewerInfo" element
     */
    void unsetAppReviewerInfo();
    
    /**
     * Gets the "ApplicantType" element
     */
    java.lang.String getApplicantType();
    
    /**
     * Gets (as xml) the "ApplicantType" element
     */
    org.apache.xmlbeans.XmlString xgetApplicantType();
    
    /**
     * True if has "ApplicantType" element
     */
    boolean isSetApplicantType();
    
    /**
     * Sets the "ApplicantType" element
     */
    void setApplicantType(java.lang.String applicantType);
    
    /**
     * Sets (as xml) the "ApplicantType" element
     */
    void xsetApplicantType(org.apache.xmlbeans.XmlString applicantType);
    
    /**
     * Unsets the "ApplicantType" element
     */
    void unsetApplicantType();
    
    /**
     * Gets the "LoanSubType" element
     */
    java.lang.String getLoanSubType();
    
    /**
     * Gets (as xml) the "LoanSubType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetLoanSubType();
    
    /**
     * Sets the "LoanSubType" element
     */
    void setLoanSubType(java.lang.String loanSubType);
    
    /**
     * Sets (as xml) the "LoanSubType" element
     */
    void xsetLoanSubType(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type loanSubType);
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetBranchId();
    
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
    void xsetBranchId(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * Gets the "OpenDt" element
     */
    java.util.Calendar getOpenDt();
    
    /**
     * Gets (as xml) the "OpenDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetOpenDt();
    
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
    void xsetOpenDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType openDt);
    
    /**
     * Unsets the "OpenDt" element
     */
    void unsetOpenDt();
    
    /**
     * Gets the "ExpDt" element
     */
    java.lang.String getExpDt();
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType xgetExpDt();
    
    /**
     * True if has "ExpDt" element
     */
    boolean isSetExpDt();
    
    /**
     * Sets the "ExpDt" element
     */
    void setExpDt(java.lang.String expDt);
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    void xsetExpDt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType expDt);
    
    /**
     * Unsets the "ExpDt" element
     */
    void unsetExpDt();
    
    /**
     * Gets the "TotalCardsLimit" element
     */
    java.lang.String getTotalCardsLimit();
    
    /**
     * Gets (as xml) the "TotalCardsLimit" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetTotalCardsLimit();
    
    /**
     * True if has "TotalCardsLimit" element
     */
    boolean isSetTotalCardsLimit();
    
    /**
     * Sets the "TotalCardsLimit" element
     */
    void setTotalCardsLimit(java.lang.String totalCardsLimit);
    
    /**
     * Sets (as xml) the "TotalCardsLimit" element
     */
    void xsetTotalCardsLimit(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type totalCardsLimit);
    
    /**
     * Unsets the "TotalCardsLimit" element
     */
    void unsetTotalCardsLimit();
    
    /**
     * Gets the "MinPmtCode" element
     */
    java.lang.String getMinPmtCode();
    
    /**
     * Gets (as xml) the "MinPmtCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetMinPmtCode();
    
    /**
     * True if has "MinPmtCode" element
     */
    boolean isSetMinPmtCode();
    
    /**
     * Sets the "MinPmtCode" element
     */
    void setMinPmtCode(java.lang.String minPmtCode);
    
    /**
     * Sets (as xml) the "MinPmtCode" element
     */
    void xsetMinPmtCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type minPmtCode);
    
    /**
     * Unsets the "MinPmtCode" element
     */
    void unsetMinPmtCode();
    
    /**
     * Gets the "TotalLoansEMI" element
     */
    java.math.BigDecimal getTotalLoansEMI();
    
    /**
     * Gets (as xml) the "TotalLoansEMI" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.ND202Type xgetTotalLoansEMI();
    
    /**
     * True if has "TotalLoansEMI" element
     */
    boolean isSetTotalLoansEMI();
    
    /**
     * Sets the "TotalLoansEMI" element
     */
    void setTotalLoansEMI(java.math.BigDecimal totalLoansEMI);
    
    /**
     * Sets (as xml) the "TotalLoansEMI" element
     */
    void xsetTotalLoansEMI(com.cibeg.www.esb.common.v7_0.simpletypes.ND202Type totalLoansEMI);
    
    /**
     * Unsets the "TotalLoansEMI" element
     */
    void unsetTotalLoansEMI();
    
    /**
     * Gets the "OtherFaciEMI" element
     */
    java.math.BigDecimal getOtherFaciEMI();
    
    /**
     * Gets (as xml) the "OtherFaciEMI" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.ND202Type xgetOtherFaciEMI();
    
    /**
     * True if has "OtherFaciEMI" element
     */
    boolean isSetOtherFaciEMI();
    
    /**
     * Sets the "OtherFaciEMI" element
     */
    void setOtherFaciEMI(java.math.BigDecimal otherFaciEMI);
    
    /**
     * Sets (as xml) the "OtherFaciEMI" element
     */
    void xsetOtherFaciEMI(com.cibeg.www.esb.common.v7_0.simpletypes.ND202Type otherFaciEMI);
    
    /**
     * Unsets the "OtherFaciEMI" element
     */
    void unsetOtherFaciEMI();
    
    /**
     * Gets the "CreditLine" element
     */
    java.lang.String getCreditLine();
    
    /**
     * Gets (as xml) the "CreditLine" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCreditLine();
    
    /**
     * True if has "CreditLine" element
     */
    boolean isSetCreditLine();
    
    /**
     * Sets the "CreditLine" element
     */
    void setCreditLine(java.lang.String creditLine);
    
    /**
     * Sets (as xml) the "CreditLine" element
     */
    void xsetCreditLine(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type creditLine);
    
    /**
     * Unsets the "CreditLine" element
     */
    void unsetCreditLine();
    
    /**
     * Gets the "CalcDBRInd" element
     */
    boolean getCalcDBRInd();
    
    /**
     * Gets (as xml) the "CalcDBRInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCalcDBRInd();
    
    /**
     * True if has "CalcDBRInd" element
     */
    boolean isSetCalcDBRInd();
    
    /**
     * Sets the "CalcDBRInd" element
     */
    void setCalcDBRInd(boolean calcDBRInd);
    
    /**
     * Sets (as xml) the "CalcDBRInd" element
     */
    void xsetCalcDBRInd(org.apache.xmlbeans.XmlBoolean calcDBRInd);
    
    /**
     * Unsets the "CalcDBRInd" element
     */
    void unsetCalcDBRInd();
    
    /**
     * Gets the "AnnualChequesInd" element
     */
    boolean getAnnualChequesInd();
    
    /**
     * Gets (as xml) the "AnnualChequesInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetAnnualChequesInd();
    
    /**
     * True if has "AnnualChequesInd" element
     */
    boolean isSetAnnualChequesInd();
    
    /**
     * Sets the "AnnualChequesInd" element
     */
    void setAnnualChequesInd(boolean annualChequesInd);
    
    /**
     * Sets (as xml) the "AnnualChequesInd" element
     */
    void xsetAnnualChequesInd(org.apache.xmlbeans.XmlBoolean annualChequesInd);
    
    /**
     * Unsets the "AnnualChequesInd" element
     */
    void unsetAnnualChequesInd();
    
    /**
     * Gets array of all "Memo" elements
     */
    java.lang.String[] getMemoArray();
    
    /**
     * Gets ith "Memo" element
     */
    java.lang.String getMemoArray(int i);
    
    /**
     * Gets (as xml) array of all "Memo" elements
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC65Type[] xgetMemoArray();
    
    /**
     * Gets (as xml) ith "Memo" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC65Type xgetMemoArray(int i);
    
    /**
     * Returns number of "Memo" element
     */
    int sizeOfMemoArray();
    
    /**
     * Sets array of all "Memo" element
     */
    void setMemoArray(java.lang.String[] memoArray);
    
    /**
     * Sets ith "Memo" element
     */
    void setMemoArray(int i, java.lang.String memo);
    
    /**
     * Sets (as xml) array of all "Memo" element
     */
    void xsetMemoArray(com.cibeg.www.esb.common.v7_0.simpletypes.NC65Type[] memoArray);
    
    /**
     * Sets (as xml) ith "Memo" element
     */
    void xsetMemoArray(int i, com.cibeg.www.esb.common.v7_0.simpletypes.NC65Type memo);
    
    /**
     * Inserts the value as the ith "Memo" element
     */
    void insertMemo(int i, java.lang.String memo);
    
    /**
     * Appends the value as the last "Memo" element
     */
    void addMemo(java.lang.String memo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Memo" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC65Type insertNewMemo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Memo" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC65Type addNewMemo();
    
    /**
     * Removes the ith "Memo" element
     */
    void removeMemo(int i);
    
    /**
     * Gets the "Decision" element
     */
    java.lang.String getDecision();
    
    /**
     * Gets (as xml) the "Decision" element
     */
    com.cibeg.www.esb.common.v7_0.enums.DecisionEnumType xgetDecision();
    
    /**
     * True if has "Decision" element
     */
    boolean isSetDecision();
    
    /**
     * Sets the "Decision" element
     */
    void setDecision(java.lang.String decision);
    
    /**
     * Sets (as xml) the "Decision" element
     */
    void xsetDecision(com.cibeg.www.esb.common.v7_0.enums.DecisionEnumType decision);
    
    /**
     * Unsets the "Decision" element
     */
    void unsetDecision();
    
    /**
     * Gets the "DecisionReason" element
     */
    java.lang.String getDecisionReason();
    
    /**
     * Gets (as xml) the "DecisionReason" element
     */
    com.cibeg.www.esb.common.v7_0.enums.DecisionReasonEnumType xgetDecisionReason();
    
    /**
     * True if has "DecisionReason" element
     */
    boolean isSetDecisionReason();
    
    /**
     * Sets the "DecisionReason" element
     */
    void setDecisionReason(java.lang.String decisionReason);
    
    /**
     * Sets (as xml) the "DecisionReason" element
     */
    void xsetDecisionReason(com.cibeg.www.esb.common.v7_0.enums.DecisionReasonEnumType decisionReason);
    
    /**
     * Unsets the "DecisionReason" element
     */
    void unsetDecisionReason();
    
    /**
     * Gets the "IscorechkInd" element
     */
    boolean getIscorechkInd();
    
    /**
     * Gets (as xml) the "IscorechkInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIscorechkInd();
    
    /**
     * True if has "IscorechkInd" element
     */
    boolean isSetIscorechkInd();
    
    /**
     * Sets the "IscorechkInd" element
     */
    void setIscorechkInd(boolean iscorechkInd);
    
    /**
     * Sets (as xml) the "IscorechkInd" element
     */
    void xsetIscorechkInd(org.apache.xmlbeans.XmlBoolean iscorechkInd);
    
    /**
     * Unsets the "IscorechkInd" element
     */
    void unsetIscorechkInd();
    
    /**
     * Gets the "InternalVerifyInd" element
     */
    boolean getInternalVerifyInd();
    
    /**
     * Gets (as xml) the "InternalVerifyInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetInternalVerifyInd();
    
    /**
     * True if has "InternalVerifyInd" element
     */
    boolean isSetInternalVerifyInd();
    
    /**
     * Sets the "InternalVerifyInd" element
     */
    void setInternalVerifyInd(boolean internalVerifyInd);
    
    /**
     * Sets (as xml) the "InternalVerifyInd" element
     */
    void xsetInternalVerifyInd(org.apache.xmlbeans.XmlBoolean internalVerifyInd);
    
    /**
     * Unsets the "InternalVerifyInd" element
     */
    void unsetInternalVerifyInd();
    
    /**
     * Gets the "ExternalVerifyInd" element
     */
    boolean getExternalVerifyInd();
    
    /**
     * Gets (as xml) the "ExternalVerifyInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetExternalVerifyInd();
    
    /**
     * True if has "ExternalVerifyInd" element
     */
    boolean isSetExternalVerifyInd();
    
    /**
     * Sets the "ExternalVerifyInd" element
     */
    void setExternalVerifyInd(boolean externalVerifyInd);
    
    /**
     * Sets (as xml) the "ExternalVerifyInd" element
     */
    void xsetExternalVerifyInd(org.apache.xmlbeans.XmlBoolean externalVerifyInd);
    
    /**
     * Unsets the "ExternalVerifyInd" element
     */
    void unsetExternalVerifyInd();
    
    /**
     * Gets the "CreditReviewInd" element
     */
    boolean getCreditReviewInd();
    
    /**
     * Gets (as xml) the "CreditReviewInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCreditReviewInd();
    
    /**
     * True if has "CreditReviewInd" element
     */
    boolean isSetCreditReviewInd();
    
    /**
     * Sets the "CreditReviewInd" element
     */
    void setCreditReviewInd(boolean creditReviewInd);
    
    /**
     * Sets (as xml) the "CreditReviewInd" element
     */
    void xsetCreditReviewInd(org.apache.xmlbeans.XmlBoolean creditReviewInd);
    
    /**
     * Unsets the "CreditReviewInd" element
     */
    void unsetCreditReviewInd();
    
    /**
     * Gets the "SystemName" element
     */
    java.lang.String getSystemName();
    
    /**
     * Gets (as xml) the "SystemName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetSystemName();
    
    /**
     * True if has "SystemName" element
     */
    boolean isSetSystemName();
    
    /**
     * Sets the "SystemName" element
     */
    void setSystemName(java.lang.String systemName);
    
    /**
     * Sets (as xml) the "SystemName" element
     */
    void xsetSystemName(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type systemName);
    
    /**
     * Unsets the "SystemName" element
     */
    void unsetSystemName();
    
    /**
     * Gets the "MinCardRepayAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getMinCardRepayAmt();
    
    /**
     * True if has "MinCardRepayAmt" element
     */
    boolean isSetMinCardRepayAmt();
    
    /**
     * Sets the "MinCardRepayAmt" element
     */
    void setMinCardRepayAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType minCardRepayAmt);
    
    /**
     * Appends and returns a new empty "MinCardRepayAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewMinCardRepayAmt();
    
    /**
     * Unsets the "MinCardRepayAmt" element
     */
    void unsetMinCardRepayAmt();
    
    /**
     * Gets the "LoanAppRef" element
     */
    java.lang.String getLoanAppRef();
    
    /**
     * Gets (as xml) the "LoanAppRef" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetLoanAppRef();
    
    /**
     * True if has "LoanAppRef" element
     */
    boolean isSetLoanAppRef();
    
    /**
     * Sets the "LoanAppRef" element
     */
    void setLoanAppRef(java.lang.String loanAppRef);
    
    /**
     * Sets (as xml) the "LoanAppRef" element
     */
    void xsetLoanAppRef(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type loanAppRef);
    
    /**
     * Unsets the "LoanAppRef" element
     */
    void unsetLoanAppRef();
    
    /**
     * Gets the "FileRecordNum" element
     */
    java.lang.String getFileRecordNum();
    
    /**
     * Gets (as xml) the "FileRecordNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetFileRecordNum();
    
    /**
     * True if has "FileRecordNum" element
     */
    boolean isSetFileRecordNum();
    
    /**
     * Sets the "FileRecordNum" element
     */
    void setFileRecordNum(java.lang.String fileRecordNum);
    
    /**
     * Sets (as xml) the "FileRecordNum" element
     */
    void xsetFileRecordNum(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type fileRecordNum);
    
    /**
     * Unsets the "FileRecordNum" element
     */
    void unsetFileRecordNum();
    
    /**
     * Gets the "AppReceivingDt" element
     */
    java.util.Calendar getAppReceivingDt();
    
    /**
     * Gets (as xml) the "AppReceivingDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetAppReceivingDt();
    
    /**
     * True if has "AppReceivingDt" element
     */
    boolean isSetAppReceivingDt();
    
    /**
     * Sets the "AppReceivingDt" element
     */
    void setAppReceivingDt(java.util.Calendar appReceivingDt);
    
    /**
     * Sets (as xml) the "AppReceivingDt" element
     */
    void xsetAppReceivingDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType appReceivingDt);
    
    /**
     * Unsets the "AppReceivingDt" element
     */
    void unsetAppReceivingDt();
    
    /**
     * Gets the "AppDecisionDt" element
     */
    java.util.Calendar getAppDecisionDt();
    
    /**
     * Gets (as xml) the "AppDecisionDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType xgetAppDecisionDt();
    
    /**
     * True if has "AppDecisionDt" element
     */
    boolean isSetAppDecisionDt();
    
    /**
     * Sets the "AppDecisionDt" element
     */
    void setAppDecisionDt(java.util.Calendar appDecisionDt);
    
    /**
     * Sets (as xml) the "AppDecisionDt" element
     */
    void xsetAppDecisionDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateTimeType appDecisionDt);
    
    /**
     * Unsets the "AppDecisionDt" element
     */
    void unsetAppDecisionDt();
    
    /**
     * Gets the "EmployerCode" element
     */
    java.lang.String getEmployerCode();
    
    /**
     * Gets (as xml) the "EmployerCode" element
     */
    org.apache.xmlbeans.XmlString xgetEmployerCode();
    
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
    void xsetEmployerCode(org.apache.xmlbeans.XmlString employerCode);
    
    /**
     * Unsets the "EmployerCode" element
     */
    void unsetEmployerCode();
    
    /**
     * Gets the "FacilityIdent" element
     */
    java.lang.String getFacilityIdent();
    
    /**
     * Gets (as xml) the "FacilityIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetFacilityIdent();
    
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
    void xsetFacilityIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type facilityIdent);
    
    /**
     * Unsets the "FacilityIdent" element
     */
    void unsetFacilityIdent();
    
    /**
     * Gets the "CreditAssessIdent" element
     */
    java.lang.String getCreditAssessIdent();
    
    /**
     * Gets (as xml) the "CreditAssessIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetCreditAssessIdent();
    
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
    void xsetCreditAssessIdent(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type creditAssessIdent);
    
    /**
     * Unsets the "CreditAssessIdent" element
     */
    void unsetCreditAssessIdent();
    
    /**
     * Gets the "DealSlipID" element
     */
    java.lang.String getDealSlipID();
    
    /**
     * Gets (as xml) the "DealSlipID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type xgetDealSlipID();
    
    /**
     * True if has "DealSlipID" element
     */
    boolean isSetDealSlipID();
    
    /**
     * Sets the "DealSlipID" element
     */
    void setDealSlipID(java.lang.String dealSlipID);
    
    /**
     * Sets (as xml) the "DealSlipID" element
     */
    void xsetDealSlipID(com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type dealSlipID);
    
    /**
     * Unsets the "DealSlipID" element
     */
    void unsetDealSlipID();
    
    /**
     * Gets the "AvailDBR" element
     */
    java.lang.String getAvailDBR();
    
    /**
     * Gets (as xml) the "AvailDBR" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetAvailDBR();
    
    /**
     * True if has "AvailDBR" element
     */
    boolean isSetAvailDBR();
    
    /**
     * Sets the "AvailDBR" element
     */
    void setAvailDBR(java.lang.String availDBR);
    
    /**
     * Sets (as xml) the "AvailDBR" element
     */
    void xsetAvailDBR(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type availDBR);
    
    /**
     * Unsets the "AvailDBR" element
     */
    void unsetAvailDBR();
    
    /**
     * Gets the "LoanOrigIdent" element
     */
    java.lang.String getLoanOrigIdent();
    
    /**
     * Gets (as xml) the "LoanOrigIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetLoanOrigIdent();
    
    /**
     * True if has "LoanOrigIdent" element
     */
    boolean isSetLoanOrigIdent();
    
    /**
     * Sets the "LoanOrigIdent" element
     */
    void setLoanOrigIdent(java.lang.String loanOrigIdent);
    
    /**
     * Sets (as xml) the "LoanOrigIdent" element
     */
    void xsetLoanOrigIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type loanOrigIdent);
    
    /**
     * Unsets the "LoanOrigIdent" element
     */
    void unsetLoanOrigIdent();
    
    /**
     * Gets the "AppRefNum" element
     */
    java.lang.String getAppRefNum();
    
    /**
     * Gets (as xml) the "AppRefNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C35Type xgetAppRefNum();
    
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
    void xsetAppRefNum(com.cibeg.www.esb.common.v7_0.simpletypes.C35Type appRefNum);
    
    /**
     * Unsets the "AppRefNum" element
     */
    void unsetAppRefNum();
    
    /**
     * Gets the "LoanAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getLoanAmt();
    
    /**
     * True if has "LoanAmt" element
     */
    boolean isSetLoanAmt();
    
    /**
     * Sets the "LoanAmt" element
     */
    void setLoanAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType loanAmt);
    
    /**
     * Appends and returns a new empty "LoanAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewLoanAmt();
    
    /**
     * Unsets the "LoanAmt" element
     */
    void unsetLoanAmt();
    
    /**
     * Gets the "RepayAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getRepayAmt();
    
    /**
     * True if has "RepayAmt" element
     */
    boolean isSetRepayAmt();
    
    /**
     * Sets the "RepayAmt" element
     */
    void setRepayAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType repayAmt);
    
    /**
     * Appends and returns a new empty "RepayAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewRepayAmt();
    
    /**
     * Unsets the "RepayAmt" element
     */
    void unsetRepayAmt();
    
    /**
     * Gets the "LoanPurpose" element
     */
    java.lang.String getLoanPurpose();
    
    /**
     * Gets (as xml) the "LoanPurpose" element
     */
    org.apache.xmlbeans.XmlString xgetLoanPurpose();
    
    /**
     * True if has "LoanPurpose" element
     */
    boolean isSetLoanPurpose();
    
    /**
     * Sets the "LoanPurpose" element
     */
    void setLoanPurpose(java.lang.String loanPurpose);
    
    /**
     * Sets (as xml) the "LoanPurpose" element
     */
    void xsetLoanPurpose(org.apache.xmlbeans.XmlString loanPurpose);
    
    /**
     * Unsets the "LoanPurpose" element
     */
    void unsetLoanPurpose();
    
    /**
     * Gets the "LoanIdent" element
     */
    java.lang.String getLoanIdent();
    
    /**
     * Gets (as xml) the "LoanIdent" element
     */
    org.apache.xmlbeans.XmlString xgetLoanIdent();
    
    /**
     * True if has "LoanIdent" element
     */
    boolean isSetLoanIdent();
    
    /**
     * Sets the "LoanIdent" element
     */
    void setLoanIdent(java.lang.String loanIdent);
    
    /**
     * Sets (as xml) the "LoanIdent" element
     */
    void xsetLoanIdent(org.apache.xmlbeans.XmlString loanIdent);
    
    /**
     * Unsets the "LoanIdent" element
     */
    void unsetLoanIdent();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.LoanAppInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
