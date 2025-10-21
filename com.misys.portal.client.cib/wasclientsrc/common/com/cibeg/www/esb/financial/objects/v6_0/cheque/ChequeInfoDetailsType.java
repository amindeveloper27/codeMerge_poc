/*
 * XML Type:  ChequeInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque;


/**
 * An XML ChequeInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public interface ChequeInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChequeInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE310AE07A2EC5AF4821E2391BCDFECB1").resolveHandle("chequeinfodetailstypec767type");
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetTrnRef();
    
    /**
     * True if has "TrnRef" element
     */
    boolean isSetTrnRef();
    
    /**
     * Sets the "TrnRef" element
     */
    void setTrnRef(java.lang.String trnRef);
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    void xsetTrnRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type trnRef);
    
    /**
     * Unsets the "TrnRef" element
     */
    void unsetTrnRef();
    
    /**
     * Gets the "ChkNum" element
     */
    java.lang.String getChkNum();
    
    /**
     * Gets (as xml) the "ChkNum" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetChkNum();
    
    /**
     * True if has "ChkNum" element
     */
    boolean isSetChkNum();
    
    /**
     * Sets the "ChkNum" element
     */
    void setChkNum(java.lang.String chkNum);
    
    /**
     * Sets (as xml) the "ChkNum" element
     */
    void xsetChkNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type chkNum);
    
    /**
     * Unsets the "ChkNum" element
     */
    void unsetChkNum();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "LoanableAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getLoanableAmt();
    
    /**
     * True if has "LoanableAmt" element
     */
    boolean isSetLoanableAmt();
    
    /**
     * Sets the "LoanableAmt" element
     */
    void setLoanableAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType loanableAmt);
    
    /**
     * Appends and returns a new empty "LoanableAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewLoanableAmt();
    
    /**
     * Unsets the "LoanableAmt" element
     */
    void unsetLoanableAmt();
    
    /**
     * Gets the "AvailAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getAvailAmt();
    
    /**
     * True if has "AvailAmt" element
     */
    boolean isSetAvailAmt();
    
    /**
     * Sets the "AvailAmt" element
     */
    void setAvailAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType availAmt);
    
    /**
     * Appends and returns a new empty "AvailAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewAvailAmt();
    
    /**
     * Unsets the "AvailAmt" element
     */
    void unsetAvailAmt();
    
    /**
     * Gets the "ChkRef" element
     */
    java.lang.String getChkRef();
    
    /**
     * Gets (as xml) the "ChkRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetChkRef();
    
    /**
     * True if has "ChkRef" element
     */
    boolean isSetChkRef();
    
    /**
     * Sets the "ChkRef" element
     */
    void setChkRef(java.lang.String chkRef);
    
    /**
     * Sets (as xml) the "ChkRef" element
     */
    void xsetChkRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type chkRef);
    
    /**
     * Unsets the "ChkRef" element
     */
    void unsetChkRef();
    
    /**
     * Gets the "RefTrx" element
     */
    java.lang.String getRefTrx();
    
    /**
     * Gets (as xml) the "RefTrx" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type xgetRefTrx();
    
    /**
     * True if has "RefTrx" element
     */
    boolean isSetRefTrx();
    
    /**
     * Sets the "RefTrx" element
     */
    void setRefTrx(java.lang.String refTrx);
    
    /**
     * Sets (as xml) the "RefTrx" element
     */
    void xsetRefTrx(com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type refTrx);
    
    /**
     * Unsets the "RefTrx" element
     */
    void unsetRefTrx();
    
    /**
     * Gets the "Comission" element
     */
    java.math.BigDecimal getComission();
    
    /**
     * Gets (as xml) the "Comission" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetComission();
    
    /**
     * True if has "Comission" element
     */
    boolean isSetComission();
    
    /**
     * Sets the "Comission" element
     */
    void setComission(java.math.BigDecimal comission);
    
    /**
     * Sets (as xml) the "Comission" element
     */
    void xsetComission(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type comission);
    
    /**
     * Unsets the "Comission" element
     */
    void unsetComission();
    
    /**
     * Gets the "MailCharge" element
     */
    java.math.BigDecimal getMailCharge();
    
    /**
     * Gets (as xml) the "MailCharge" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetMailCharge();
    
    /**
     * True if has "MailCharge" element
     */
    boolean isSetMailCharge();
    
    /**
     * Sets the "MailCharge" element
     */
    void setMailCharge(java.math.BigDecimal mailCharge);
    
    /**
     * Sets (as xml) the "MailCharge" element
     */
    void xsetMailCharge(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type mailCharge);
    
    /**
     * Unsets the "MailCharge" element
     */
    void unsetMailCharge();
    
    /**
     * Gets the "BankIdent" element
     */
    java.lang.String getBankIdent();
    
    /**
     * Gets (as xml) the "BankIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetBankIdent();
    
    /**
     * True if has "BankIdent" element
     */
    boolean isSetBankIdent();
    
    /**
     * Sets the "BankIdent" element
     */
    void setBankIdent(java.lang.String bankIdent);
    
    /**
     * Sets (as xml) the "BankIdent" element
     */
    void xsetBankIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type bankIdent);
    
    /**
     * Unsets the "BankIdent" element
     */
    void unsetBankIdent();
    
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
     * Gets the "MaturityDt" element
     */
    java.util.Calendar getMaturityDt();
    
    /**
     * Gets (as xml) the "MaturityDt" element
     */
    org.apache.xmlbeans.XmlDate xgetMaturityDt();
    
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
    void xsetMaturityDt(org.apache.xmlbeans.XmlDate maturityDt);
    
    /**
     * Unsets the "MaturityDt" element
     */
    void unsetMaturityDt();
    
    /**
     * Gets the "OrigDt" element
     */
    java.util.Calendar getOrigDt();
    
    /**
     * Gets (as xml) the "OrigDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetOrigDt();
    
    /**
     * True if has "OrigDt" element
     */
    boolean isSetOrigDt();
    
    /**
     * Sets the "OrigDt" element
     */
    void setOrigDt(java.util.Calendar origDt);
    
    /**
     * Sets (as xml) the "OrigDt" element
     */
    void xsetOrigDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType origDt);
    
    /**
     * Unsets the "OrigDt" element
     */
    void unsetOrigDt();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDueDt();
    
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
    void xsetDueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * Gets the "InputDt" element
     */
    java.util.Calendar getInputDt();
    
    /**
     * Gets (as xml) the "InputDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetInputDt();
    
    /**
     * True if has "InputDt" element
     */
    boolean isSetInputDt();
    
    /**
     * Sets the "InputDt" element
     */
    void setInputDt(java.util.Calendar inputDt);
    
    /**
     * Sets (as xml) the "InputDt" element
     */
    void xsetInputDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType inputDt);
    
    /**
     * Unsets the "InputDt" element
     */
    void unsetInputDt();
    
    /**
     * Gets the "CreditorData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType getCreditorData();
    
    /**
     * True if has "CreditorData" element
     */
    boolean isSetCreditorData();
    
    /**
     * Sets the "CreditorData" element
     */
    void setCreditorData(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType creditorData);
    
    /**
     * Appends and returns a new empty "CreditorData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkCreditorDataType addNewCreditorData();
    
    /**
     * Unsets the "CreditorData" element
     */
    void unsetCreditorData();
    
    /**
     * Gets the "EntrySrc" element
     */
    java.lang.String getEntrySrc();
    
    /**
     * Gets (as xml) the "EntrySrc" element
     */
    org.apache.xmlbeans.XmlString xgetEntrySrc();
    
    /**
     * True if has "EntrySrc" element
     */
    boolean isSetEntrySrc();
    
    /**
     * Sets the "EntrySrc" element
     */
    void setEntrySrc(java.lang.String entrySrc);
    
    /**
     * Sets (as xml) the "EntrySrc" element
     */
    void xsetEntrySrc(org.apache.xmlbeans.XmlString entrySrc);
    
    /**
     * Unsets the "EntrySrc" element
     */
    void unsetEntrySrc();
    
    /**
     * Gets the "ReturnedChk" element
     */
    boolean getReturnedChk();
    
    /**
     * Gets (as xml) the "ReturnedChk" element
     */
    org.apache.xmlbeans.XmlBoolean xgetReturnedChk();
    
    /**
     * True if has "ReturnedChk" element
     */
    boolean isSetReturnedChk();
    
    /**
     * Sets the "ReturnedChk" element
     */
    void setReturnedChk(boolean returnedChk);
    
    /**
     * Sets (as xml) the "ReturnedChk" element
     */
    void xsetReturnedChk(org.apache.xmlbeans.XmlBoolean returnedChk);
    
    /**
     * Unsets the "ReturnedChk" element
     */
    void unsetReturnedChk();
    
    /**
     * Gets the "ReturnedDt" element
     */
    java.util.Calendar getReturnedDt();
    
    /**
     * Gets (as xml) the "ReturnedDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetReturnedDt();
    
    /**
     * True if has "ReturnedDt" element
     */
    boolean isSetReturnedDt();
    
    /**
     * Sets the "ReturnedDt" element
     */
    void setReturnedDt(java.util.Calendar returnedDt);
    
    /**
     * Sets (as xml) the "ReturnedDt" element
     */
    void xsetReturnedDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType returnedDt);
    
    /**
     * Unsets the "ReturnedDt" element
     */
    void unsetReturnedDt();
    
    /**
     * Gets the "ReturnReason" element
     */
    java.lang.String getReturnReason();
    
    /**
     * Gets (as xml) the "ReturnReason" element
     */
    org.apache.xmlbeans.XmlString xgetReturnReason();
    
    /**
     * True if has "ReturnReason" element
     */
    boolean isSetReturnReason();
    
    /**
     * Sets the "ReturnReason" element
     */
    void setReturnReason(java.lang.String returnReason);
    
    /**
     * Sets (as xml) the "ReturnReason" element
     */
    void xsetReturnReason(org.apache.xmlbeans.XmlString returnReason);
    
    /**
     * Unsets the "ReturnReason" element
     */
    void unsetReturnReason();
    
    /**
     * Gets the "ProductType" element
     */
    java.lang.String getProductType();
    
    /**
     * Gets (as xml) the "ProductType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType xgetProductType();
    
    /**
     * True if has "ProductType" element
     */
    boolean isSetProductType();
    
    /**
     * Sets the "ProductType" element
     */
    void setProductType(java.lang.String productType);
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    void xsetProductType(com.cibeg.www.esb.common.v6_0.enums.ChequeProductTypeEnumType productType);
    
    /**
     * Unsets the "ProductType" element
     */
    void unsetProductType();
    
    /**
     * Gets the "ChkBatchData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType getChkBatchData();
    
    /**
     * True if has "ChkBatchData" element
     */
    boolean isSetChkBatchData();
    
    /**
     * Sets the "ChkBatchData" element
     */
    void setChkBatchData(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType chkBatchData);
    
    /**
     * Appends and returns a new empty "ChkBatchData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkBatchDataType addNewChkBatchData();
    
    /**
     * Unsets the "ChkBatchData" element
     */
    void unsetChkBatchData();
    
    /**
     * Gets the "ChkSettlement" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType getChkSettlement();
    
    /**
     * True if has "ChkSettlement" element
     */
    boolean isSetChkSettlement();
    
    /**
     * Sets the "ChkSettlement" element
     */
    void setChkSettlement(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType chkSettlement);
    
    /**
     * Appends and returns a new empty "ChkSettlement" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkSettlementType addNewChkSettlement();
    
    /**
     * Unsets the "ChkSettlement" element
     */
    void unsetChkSettlement();
    
    /**
     * Gets the "Immediate" element
     */
    boolean getImmediate();
    
    /**
     * Gets (as xml) the "Immediate" element
     */
    org.apache.xmlbeans.XmlBoolean xgetImmediate();
    
    /**
     * True if has "Immediate" element
     */
    boolean isSetImmediate();
    
    /**
     * Sets the "Immediate" element
     */
    void setImmediate(boolean immediate);
    
    /**
     * Sets (as xml) the "Immediate" element
     */
    void xsetImmediate(org.apache.xmlbeans.XmlBoolean immediate);
    
    /**
     * Unsets the "Immediate" element
     */
    void unsetImmediate();
    
    /**
     * Gets the "Cash" element
     */
    boolean getCash();
    
    /**
     * Gets (as xml) the "Cash" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCash();
    
    /**
     * True if has "Cash" element
     */
    boolean isSetCash();
    
    /**
     * Sets the "Cash" element
     */
    void setCash(boolean cash);
    
    /**
     * Sets (as xml) the "Cash" element
     */
    void xsetCash(org.apache.xmlbeans.XmlBoolean cash);
    
    /**
     * Unsets the "Cash" element
     */
    void unsetCash();
    
    /**
     * Gets the "Margin" element
     */
    java.lang.String getMargin();
    
    /**
     * Gets (as xml) the "Margin" element
     */
    org.apache.xmlbeans.XmlString xgetMargin();
    
    /**
     * True if has "Margin" element
     */
    boolean isSetMargin();
    
    /**
     * Sets the "Margin" element
     */
    void setMargin(java.lang.String margin);
    
    /**
     * Sets (as xml) the "Margin" element
     */
    void xsetMargin(org.apache.xmlbeans.XmlString margin);
    
    /**
     * Unsets the "Margin" element
     */
    void unsetMargin();
    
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
    com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[] xgetMemoArray();
    
    /**
     * Gets (as xml) ith "Memo" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetMemoArray(int i);
    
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
    void xsetMemoArray(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type[] memoArray);
    
    /**
     * Sets (as xml) ith "Memo" element
     */
    void xsetMemoArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.C255Type memo);
    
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
    com.cibeg.www.esb.common.v6_0.simpletypes.C255Type insertNewMemo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Memo" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C255Type addNewMemo();
    
    /**
     * Removes the ith "Memo" element
     */
    void removeMemo(int i);
    
    /**
     * Gets array of all "TrnLimit" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] getTrnLimitArray();
    
    /**
     * Gets ith "TrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit getTrnLimitArray(int i);
    
    /**
     * Returns number of "TrnLimit" element
     */
    int sizeOfTrnLimitArray();
    
    /**
     * Sets array of all "TrnLimit" element
     */
    void setTrnLimitArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit[] trnLimitArray);
    
    /**
     * Sets ith "TrnLimit" element
     */
    void setTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit trnLimit);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit insertNewTrnLimit(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TransactionLimit addNewTrnLimit();
    
    /**
     * Removes the ith "TrnLimit" element
     */
    void removeTrnLimit(int i);
    
    /**
     * Gets array of all "Charges" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] getChargesArray();
    
    /**
     * Gets ith "Charges" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getChargesArray(int i);
    
    /**
     * Returns number of "Charges" element
     */
    int sizeOfChargesArray();
    
    /**
     * Sets array of all "Charges" element
     */
    void setChargesArray(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType[] chargesArray);
    
    /**
     * Sets ith "Charges" element
     */
    void setChargesArray(int i, com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charges);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Charges" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType insertNewCharges(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Charges" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharges();
    
    /**
     * Removes the ith "Charges" element
     */
    void removeCharges(int i);
    
    /**
     * Gets array of all "RelationshipMgr" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] getRelationshipMgrArray();
    
    /**
     * Gets ith "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType getRelationshipMgrArray(int i);
    
    /**
     * Returns number of "RelationshipMgr" element
     */
    int sizeOfRelationshipMgrArray();
    
    /**
     * Sets array of all "RelationshipMgr" element
     */
    void setRelationshipMgrArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType[] relationshipMgrArray);
    
    /**
     * Sets ith "RelationshipMgr" element
     */
    void setRelationshipMgrArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType relationshipMgr);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType insertNewRelationshipMgr(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelationshipMgr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RelationshipMgrType addNewRelationshipMgr();
    
    /**
     * Removes the ith "RelationshipMgr" element
     */
    void removeRelationshipMgr(int i);
    
    /**
     * Gets the "DraweeIdent" element
     */
    java.lang.String getDraweeIdent();
    
    /**
     * Gets (as xml) the "DraweeIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetDraweeIdent();
    
    /**
     * True if has "DraweeIdent" element
     */
    boolean isSetDraweeIdent();
    
    /**
     * Sets the "DraweeIdent" element
     */
    void setDraweeIdent(java.lang.String draweeIdent);
    
    /**
     * Sets (as xml) the "DraweeIdent" element
     */
    void xsetDraweeIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type draweeIdent);
    
    /**
     * Unsets the "DraweeIdent" element
     */
    void unsetDraweeIdent();
    
    /**
     * Gets the "DraweeName" element
     */
    java.lang.String getDraweeName();
    
    /**
     * Gets (as xml) the "DraweeName" element
     */
    org.apache.xmlbeans.XmlString xgetDraweeName();
    
    /**
     * True if has "DraweeName" element
     */
    boolean isSetDraweeName();
    
    /**
     * Sets the "DraweeName" element
     */
    void setDraweeName(java.lang.String draweeName);
    
    /**
     * Sets (as xml) the "DraweeName" element
     */
    void xsetDraweeName(org.apache.xmlbeans.XmlString draweeName);
    
    /**
     * Unsets the "DraweeName" element
     */
    void unsetDraweeName();
    
    /**
     * Gets the "DraweeBankIdent" element
     */
    java.lang.String getDraweeBankIdent();
    
    /**
     * Gets (as xml) the "DraweeBankIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetDraweeBankIdent();
    
    /**
     * True if has "DraweeBankIdent" element
     */
    boolean isSetDraweeBankIdent();
    
    /**
     * Sets the "DraweeBankIdent" element
     */
    void setDraweeBankIdent(java.lang.String draweeBankIdent);
    
    /**
     * Sets (as xml) the "DraweeBankIdent" element
     */
    void xsetDraweeBankIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type draweeBankIdent);
    
    /**
     * Unsets the "DraweeBankIdent" element
     */
    void unsetDraweeBankIdent();
    
    /**
     * Gets the "DraweeBankName" element
     */
    java.lang.String getDraweeBankName();
    
    /**
     * Gets (as xml) the "DraweeBankName" element
     */
    org.apache.xmlbeans.XmlString xgetDraweeBankName();
    
    /**
     * True if has "DraweeBankName" element
     */
    boolean isSetDraweeBankName();
    
    /**
     * Sets the "DraweeBankName" element
     */
    void setDraweeBankName(java.lang.String draweeBankName);
    
    /**
     * Sets (as xml) the "DraweeBankName" element
     */
    void xsetDraweeBankName(org.apache.xmlbeans.XmlString draweeBankName);
    
    /**
     * Unsets the "DraweeBankName" element
     */
    void unsetDraweeBankName();
    
    /**
     * Gets the "ReservedAmount" element
     */
    java.lang.String getReservedAmount();
    
    /**
     * Gets (as xml) the "ReservedAmount" element
     */
    org.apache.xmlbeans.XmlString xgetReservedAmount();
    
    /**
     * True if has "ReservedAmount" element
     */
    boolean isSetReservedAmount();
    
    /**
     * Sets the "ReservedAmount" element
     */
    void setReservedAmount(java.lang.String reservedAmount);
    
    /**
     * Sets (as xml) the "ReservedAmount" element
     */
    void xsetReservedAmount(org.apache.xmlbeans.XmlString reservedAmount);
    
    /**
     * Unsets the "ReservedAmount" element
     */
    void unsetReservedAmount();
    
    /**
     * Gets the "OriginalAmount" element
     */
    java.lang.String getOriginalAmount();
    
    /**
     * Gets (as xml) the "OriginalAmount" element
     */
    org.apache.xmlbeans.XmlString xgetOriginalAmount();
    
    /**
     * True if has "OriginalAmount" element
     */
    boolean isSetOriginalAmount();
    
    /**
     * Sets the "OriginalAmount" element
     */
    void setOriginalAmount(java.lang.String originalAmount);
    
    /**
     * Sets (as xml) the "OriginalAmount" element
     */
    void xsetOriginalAmount(org.apache.xmlbeans.XmlString originalAmount);
    
    /**
     * Unsets the "OriginalAmount" element
     */
    void unsetOriginalAmount();
    
    /**
     * Gets the "CollectionDate" element
     */
    java.util.Calendar getCollectionDate();
    
    /**
     * Gets (as xml) the "CollectionDate" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetCollectionDate();
    
    /**
     * True if has "CollectionDate" element
     */
    boolean isSetCollectionDate();
    
    /**
     * Sets the "CollectionDate" element
     */
    void setCollectionDate(java.util.Calendar collectionDate);
    
    /**
     * Sets (as xml) the "CollectionDate" element
     */
    void xsetCollectionDate(com.cibeg.www.esb.common.v6_0.simpletypes.DateType collectionDate);
    
    /**
     * Unsets the "CollectionDate" element
     */
    void unsetCollectionDate();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.ChequeInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
