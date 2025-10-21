/*
 * XML Type:  TerminateChequeProcessingOperationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque;


/**
 * An XML TerminateChequeProcessingOperationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public interface TerminateChequeProcessingOperationRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TerminateChequeProcessingOperationRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE310AE07A2EC5AF4821E2391BCDFECB1").resolveHandle("terminatechequeprocessingoperationrequesttype751dtype");
    
    /**
     * Gets the "AcctKeys" element
     */
    java.lang.String getAcctKeys();
    
    /**
     * Gets (as xml) the "AcctKeys" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C12Type xgetAcctKeys();
    
    /**
     * Sets the "AcctKeys" element
     */
    void setAcctKeys(java.lang.String acctKeys);
    
    /**
     * Sets (as xml) the "AcctKeys" element
     */
    void xsetAcctKeys(com.cibeg.www.esb.common.v6_0.simpletypes.C12Type acctKeys);
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent();
    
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
    void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "ChkCurr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType getChkCurr();
    
    /**
     * True if has "ChkCurr" element
     */
    boolean isSetChkCurr();
    
    /**
     * Sets the "ChkCurr" element
     */
    void setChkCurr(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType chkCurr);
    
    /**
     * Appends and returns a new empty "ChkCurr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurrencyType addNewChkCurr();
    
    /**
     * Unsets the "ChkCurr" element
     */
    void unsetChkCurr();
    
    /**
     * Gets array of all "StopChkInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType[] getStopChkInfoArray();
    
    /**
     * Gets ith "StopChkInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType getStopChkInfoArray(int i);
    
    /**
     * Returns number of "StopChkInfo" element
     */
    int sizeOfStopChkInfoArray();
    
    /**
     * Sets array of all "StopChkInfo" element
     */
    void setStopChkInfoArray(com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType[] stopChkInfoArray);
    
    /**
     * Sets ith "StopChkInfo" element
     */
    void setStopChkInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType stopChkInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "StopChkInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType insertNewStopChkInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "StopChkInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType addNewStopChkInfo();
    
    /**
     * Removes the ith "StopChkInfo" element
     */
    void removeStopChkInfo(int i);
    
    /**
     * Gets the "SendNoticeInd" element
     */
    boolean getSendNoticeInd();
    
    /**
     * Gets (as xml) the "SendNoticeInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSendNoticeInd();
    
    /**
     * True if has "SendNoticeInd" element
     */
    boolean isSetSendNoticeInd();
    
    /**
     * Sets the "SendNoticeInd" element
     */
    void setSendNoticeInd(boolean sendNoticeInd);
    
    /**
     * Sets (as xml) the "SendNoticeInd" element
     */
    void xsetSendNoticeInd(org.apache.xmlbeans.XmlBoolean sendNoticeInd);
    
    /**
     * Unsets the "SendNoticeInd" element
     */
    void unsetSendNoticeInd();
    
    /**
     * Gets the "ExpiryDt" element
     */
    java.util.Calendar getExpiryDt();
    
    /**
     * Gets (as xml) the "ExpiryDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetExpiryDt();
    
    /**
     * True if has "ExpiryDt" element
     */
    boolean isSetExpiryDt();
    
    /**
     * Sets the "ExpiryDt" element
     */
    void setExpiryDt(java.util.Calendar expiryDt);
    
    /**
     * Sets (as xml) the "ExpiryDt" element
     */
    void xsetExpiryDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType expiryDt);
    
    /**
     * Unsets the "ExpiryDt" element
     */
    void unsetExpiryDt();
    
    /**
     * Gets array of all "ModChkInfo" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType[] getModChkInfoArray();
    
    /**
     * Gets ith "ModChkInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType getModChkInfoArray(int i);
    
    /**
     * Returns number of "ModChkInfo" element
     */
    int sizeOfModChkInfoArray();
    
    /**
     * Sets array of all "ModChkInfo" element
     */
    void setModChkInfoArray(com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType[] modChkInfoArray);
    
    /**
     * Sets ith "ModChkInfo" element
     */
    void setModChkInfoArray(int i, com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType modChkInfo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ModChkInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType insertNewModChkInfo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ModChkInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ModChkInfoType addNewModChkInfo();
    
    /**
     * Removes the ith "ModChkInfo" element
     */
    void removeModChkInfo(int i);
    
    /**
     * Gets the "DraweeAcctNum" element
     */
    java.lang.String getDraweeAcctNum();
    
    /**
     * Gets (as xml) the "DraweeAcctNum" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetDraweeAcctNum();
    
    /**
     * True if has "DraweeAcctNum" element
     */
    boolean isSetDraweeAcctNum();
    
    /**
     * Sets the "DraweeAcctNum" element
     */
    void setDraweeAcctNum(java.lang.String draweeAcctNum);
    
    /**
     * Sets (as xml) the "DraweeAcctNum" element
     */
    void xsetDraweeAcctNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type draweeAcctNum);
    
    /**
     * Unsets the "DraweeAcctNum" element
     */
    void unsetDraweeAcctNum();
    
    /**
     * Gets array of all "DraweeBank" elements
     */
    java.lang.String[] getDraweeBankArray();
    
    /**
     * Gets ith "DraweeBank" element
     */
    java.lang.String getDraweeBankArray(int i);
    
    /**
     * Gets (as xml) array of all "DraweeBank" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type[] xgetDraweeBankArray();
    
    /**
     * Gets (as xml) ith "DraweeBank" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetDraweeBankArray(int i);
    
    /**
     * Returns number of "DraweeBank" element
     */
    int sizeOfDraweeBankArray();
    
    /**
     * Sets array of all "DraweeBank" element
     */
    void setDraweeBankArray(java.lang.String[] draweeBankArray);
    
    /**
     * Sets ith "DraweeBank" element
     */
    void setDraweeBankArray(int i, java.lang.String draweeBank);
    
    /**
     * Sets (as xml) array of all "DraweeBank" element
     */
    void xsetDraweeBankArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type[] draweeBankArray);
    
    /**
     * Sets (as xml) ith "DraweeBank" element
     */
    void xsetDraweeBankArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type draweeBank);
    
    /**
     * Inserts the value as the ith "DraweeBank" element
     */
    void insertDraweeBank(int i, java.lang.String draweeBank);
    
    /**
     * Appends the value as the last "DraweeBank" element
     */
    void addDraweeBank(java.lang.String draweeBank);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "DraweeBank" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type insertNewDraweeBank(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "DraweeBank" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type addNewDraweeBank();
    
    /**
     * Removes the ith "DraweeBank" element
     */
    void removeDraweeBank(int i);
    
    /**
     * Gets the "DeliveryRef" element
     */
    java.lang.String getDeliveryRef();
    
    /**
     * Gets (as xml) the "DeliveryRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type xgetDeliveryRef();
    
    /**
     * True if has "DeliveryRef" element
     */
    boolean isSetDeliveryRef();
    
    /**
     * Sets the "DeliveryRef" element
     */
    void setDeliveryRef(java.lang.String deliveryRef);
    
    /**
     * Sets (as xml) the "DeliveryRef" element
     */
    void xsetDeliveryRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC42Type deliveryRef);
    
    /**
     * Unsets the "DeliveryRef" element
     */
    void unsetDeliveryRef();
    
    /**
     * Gets the "Msgtype" element
     */
    java.lang.String getMsgtype();
    
    /**
     * Gets (as xml) the "Msgtype" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type xgetMsgtype();
    
    /**
     * True if has "Msgtype" element
     */
    boolean isSetMsgtype();
    
    /**
     * Sets the "Msgtype" element
     */
    void setMsgtype(java.lang.String msgtype);
    
    /**
     * Sets (as xml) the "Msgtype" element
     */
    void xsetMsgtype(com.cibeg.www.esb.common.v6_0.simpletypes.NC5Type msgtype);
    
    /**
     * Unsets the "Msgtype" element
     */
    void unsetMsgtype();
    
    /**
     * Gets array of all "SwiftMsg" elements
     */
    java.lang.String[] getSwiftMsgArray();
    
    /**
     * Gets ith "SwiftMsg" element
     */
    java.lang.String getSwiftMsgArray(int i);
    
    /**
     * Gets (as xml) array of all "SwiftMsg" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetSwiftMsgArray();
    
    /**
     * Gets (as xml) ith "SwiftMsg" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetSwiftMsgArray(int i);
    
    /**
     * Returns number of "SwiftMsg" element
     */
    int sizeOfSwiftMsgArray();
    
    /**
     * Sets array of all "SwiftMsg" element
     */
    void setSwiftMsgArray(java.lang.String[] swiftMsgArray);
    
    /**
     * Sets ith "SwiftMsg" element
     */
    void setSwiftMsgArray(int i, java.lang.String swiftMsg);
    
    /**
     * Sets (as xml) array of all "SwiftMsg" element
     */
    void xsetSwiftMsgArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] swiftMsgArray);
    
    /**
     * Sets (as xml) ith "SwiftMsg" element
     */
    void xsetSwiftMsgArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type swiftMsg);
    
    /**
     * Inserts the value as the ith "SwiftMsg" element
     */
    void insertSwiftMsg(int i, java.lang.String swiftMsg);
    
    /**
     * Appends the value as the last "SwiftMsg" element
     */
    void addSwiftMsg(java.lang.String swiftMsg);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SwiftMsg" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewSwiftMsg(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SwiftMsg" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewSwiftMsg();
    
    /**
     * Removes the ith "SwiftMsg" element
     */
    void removeSwiftMsg(int i);
    
    /**
     * Gets array of all "ProcessError" elements
     */
    java.lang.String[] getProcessErrorArray();
    
    /**
     * Gets ith "ProcessError" element
     */
    java.lang.String getProcessErrorArray(int i);
    
    /**
     * Gets (as xml) array of all "ProcessError" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetProcessErrorArray();
    
    /**
     * Gets (as xml) ith "ProcessError" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetProcessErrorArray(int i);
    
    /**
     * Returns number of "ProcessError" element
     */
    int sizeOfProcessErrorArray();
    
    /**
     * Sets array of all "ProcessError" element
     */
    void setProcessErrorArray(java.lang.String[] processErrorArray);
    
    /**
     * Sets ith "ProcessError" element
     */
    void setProcessErrorArray(int i, java.lang.String processError);
    
    /**
     * Sets (as xml) array of all "ProcessError" element
     */
    void xsetProcessErrorArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] processErrorArray);
    
    /**
     * Sets (as xml) ith "ProcessError" element
     */
    void xsetProcessErrorArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type processError);
    
    /**
     * Inserts the value as the ith "ProcessError" element
     */
    void insertProcessError(int i, java.lang.String processError);
    
    /**
     * Appends the value as the last "ProcessError" element
     */
    void addProcessError(java.lang.String processError);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ProcessError" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewProcessError(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ProcessError" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewProcessError();
    
    /**
     * Removes the ith "ProcessError" element
     */
    void removeProcessError(int i);
    
    /**
     * Gets the "SortCode" element
     */
    java.lang.String getSortCode();
    
    /**
     * Gets (as xml) the "SortCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetSortCode();
    
    /**
     * True if has "SortCode" element
     */
    boolean isSetSortCode();
    
    /**
     * Sets the "SortCode" element
     */
    void setSortCode(java.lang.String sortCode);
    
    /**
     * Sets (as xml) the "SortCode" element
     */
    void xsetSortCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type sortCode);
    
    /**
     * Unsets the "SortCode" element
     */
    void unsetSortCode();
    
    /**
     * Gets the "MandateRef" element
     */
    java.lang.String getMandateRef();
    
    /**
     * Gets (as xml) the "MandateRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetMandateRef();
    
    /**
     * True if has "MandateRef" element
     */
    boolean isSetMandateRef();
    
    /**
     * Sets the "MandateRef" element
     */
    void setMandateRef(java.lang.String mandateRef);
    
    /**
     * Sets (as xml) the "MandateRef" element
     */
    void xsetMandateRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type mandateRef);
    
    /**
     * Unsets the "MandateRef" element
     */
    void unsetMandateRef();
    
    /**
     * Gets the "StopType" element
     */
    java.lang.String getStopType();
    
    /**
     * Gets (as xml) the "StopType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetStopType();
    
    /**
     * True if has "StopType" element
     */
    boolean isSetStopType();
    
    /**
     * Sets the "StopType" element
     */
    void setStopType(java.lang.String stopType);
    
    /**
     * Sets (as xml) the "StopType" element
     */
    void xsetStopType(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type stopType);
    
    /**
     * Unsets the "StopType" element
     */
    void unsetStopType();
    
    /**
     * Gets the "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls();
    
    /**
     * Sets the "Controls" element
     */
    void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls);
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls();
    
    /**
     * Gets the "Action" element
     */
    java.lang.String getAction();
    
    /**
     * Gets (as xml) the "Action" element
     */
    com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType xgetAction();
    
    /**
     * Sets the "Action" element
     */
    void setAction(java.lang.String action);
    
    /**
     * Sets (as xml) the "Action" element
     */
    void xsetAction(com.cibeg.www.esb.common.v6_0.enums.FunctionActionTypeTypeOpenEnumType action);
    
    /**
     * Gets the "IssueDt" element
     */
    java.util.Calendar getIssueDt();
    
    /**
     * Gets (as xml) the "IssueDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetIssueDt();
    
    /**
     * True if has "IssueDt" element
     */
    boolean isSetIssueDt();
    
    /**
     * Sets the "IssueDt" element
     */
    void setIssueDt(java.util.Calendar issueDt);
    
    /**
     * Sets (as xml) the "IssueDt" element
     */
    void xsetIssueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType issueDt);
    
    /**
     * Unsets the "IssueDt" element
     */
    void unsetIssueDt();
    
    /**
     * Gets the "Memo" element
     */
    java.lang.String getMemo();
    
    /**
     * Gets (as xml) the "Memo" element
     */
    org.apache.xmlbeans.XmlString xgetMemo();
    
    /**
     * True if has "Memo" element
     */
    boolean isSetMemo();
    
    /**
     * Sets the "Memo" element
     */
    void setMemo(java.lang.String memo);
    
    /**
     * Sets (as xml) the "Memo" element
     */
    void xsetMemo(org.apache.xmlbeans.XmlString memo);
    
    /**
     * Unsets the "Memo" element
     */
    void unsetMemo();
    
    /**
     * Gets the "Answers" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType getAnswers();
    
    /**
     * Sets the "Answers" element
     */
    void setAnswers(com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType answers);
    
    /**
     * Appends and returns a new empty "Answers" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.AnswersType addNewAnswers();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.TerminateChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
