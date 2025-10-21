/*
 * XML Type:  TranferInfoDetailType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments;


/**
 * An XML TranferInfoDetailType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public interface TranferInfoDetailType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TranferInfoDetailType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("tranferinfodetailtype8c5etype");
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType xgetTrnType();
    
    /**
     * True if has "TrnType" element
     */
    boolean isSetTrnType();
    
    /**
     * Sets the "TrnType" element
     */
    void setTrnType(java.lang.String trnType);
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    void xsetTrnType(com.cibeg.www.esb.common.v7_0.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * Gets the "DebitDt" element
     */
    java.util.Calendar getDebitDt();
    
    /**
     * Gets (as xml) the "DebitDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDebitDt();
    
    /**
     * True if has "DebitDt" element
     */
    boolean isSetDebitDt();
    
    /**
     * Sets the "DebitDt" element
     */
    void setDebitDt(java.util.Calendar debitDt);
    
    /**
     * Sets (as xml) the "DebitDt" element
     */
    void xsetDebitDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType debitDt);
    
    /**
     * Unsets the "DebitDt" element
     */
    void unsetDebitDt();
    
    /**
     * Gets the "DebitInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.DebitInfoType getDebitInfo();
    
    /**
     * Sets the "DebitInfo" element
     */
    void setDebitInfo(com.cibeg.www.esb.financial.objects.v7_0.payments.DebitInfoType debitInfo);
    
    /**
     * Appends and returns a new empty "DebitInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.DebitInfoType addNewDebitInfo();
    
    /**
     * Gets the "CreditInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.CreditInfoType getCreditInfo();
    
    /**
     * Sets the "CreditInfo" element
     */
    void setCreditInfo(com.cibeg.www.esb.financial.objects.v7_0.payments.CreditInfoType creditInfo);
    
    /**
     * Appends and returns a new empty "CreditInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.CreditInfoType addNewCreditInfo();
    
    /**
     * Gets the "CreditDt" element
     */
    java.util.Calendar getCreditDt();
    
    /**
     * Gets (as xml) the "CreditDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetCreditDt();
    
    /**
     * True if has "CreditDt" element
     */
    boolean isSetCreditDt();
    
    /**
     * Sets the "CreditDt" element
     */
    void setCreditDt(java.util.Calendar creditDt);
    
    /**
     * Sets (as xml) the "CreditDt" element
     */
    void xsetCreditDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType creditDt);
    
    /**
     * Unsets the "CreditDt" element
     */
    void unsetCreditDt();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDueDt();
    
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
    void xsetDueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * Gets the "CurrencyNo" element
     */
    java.lang.String getCurrencyNo();
    
    /**
     * Gets (as xml) the "CurrencyNo" element
     */
    org.apache.xmlbeans.XmlString xgetCurrencyNo();
    
    /**
     * True if has "CurrencyNo" element
     */
    boolean isSetCurrencyNo();
    
    /**
     * Sets the "CurrencyNo" element
     */
    void setCurrencyNo(java.lang.String currencyNo);
    
    /**
     * Sets (as xml) the "CurrencyNo" element
     */
    void xsetCurrencyNo(org.apache.xmlbeans.XmlString currencyNo);
    
    /**
     * Unsets the "CurrencyNo" element
     */
    void unsetCurrencyNo();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "AmtType" element
     */
    java.lang.String getAmtType();
    
    /**
     * Gets (as xml) the "AmtType" element
     */
    org.apache.xmlbeans.XmlString xgetAmtType();
    
    /**
     * True if has "AmtType" element
     */
    boolean isSetAmtType();
    
    /**
     * Sets the "AmtType" element
     */
    void setAmtType(java.lang.String amtType);
    
    /**
     * Sets (as xml) the "AmtType" element
     */
    void xsetAmtType(org.apache.xmlbeans.XmlString amtType);
    
    /**
     * Unsets the "AmtType" element
     */
    void unsetAmtType();
    
    /**
     * Gets the "NumOfUpdates" element
     */
    java.lang.String getNumOfUpdates();
    
    /**
     * Gets (as xml) the "NumOfUpdates" element
     */
    org.apache.xmlbeans.XmlString xgetNumOfUpdates();
    
    /**
     * True if has "NumOfUpdates" element
     */
    boolean isSetNumOfUpdates();
    
    /**
     * Sets the "NumOfUpdates" element
     */
    void setNumOfUpdates(java.lang.String numOfUpdates);
    
    /**
     * Sets (as xml) the "NumOfUpdates" element
     */
    void xsetNumOfUpdates(org.apache.xmlbeans.XmlString numOfUpdates);
    
    /**
     * Unsets the "NumOfUpdates" element
     */
    void unsetNumOfUpdates();
    
    /**
     * Gets the "PostedDt" element
     */
    java.util.Calendar getPostedDt();
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetPostedDt();
    
    /**
     * True if has "PostedDt" element
     */
    boolean isSetPostedDt();
    
    /**
     * Sets the "PostedDt" element
     */
    void setPostedDt(java.util.Calendar postedDt);
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    void xsetPostedDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType postedDt);
    
    /**
     * Unsets the "PostedDt" element
     */
    void unsetPostedDt();
    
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
     * Gets the "PmtInstruction" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType getPmtInstruction();
    
    /**
     * True if has "PmtInstruction" element
     */
    boolean isSetPmtInstruction();
    
    /**
     * Sets the "PmtInstruction" element
     */
    void setPmtInstruction(com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType pmtInstruction);
    
    /**
     * Appends and returns a new empty "PmtInstruction" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType addNewPmtInstruction();
    
    /**
     * Unsets the "PmtInstruction" element
     */
    void unsetPmtInstruction();
    
    /**
     * Gets the "ProfitCenter" element
     */
    java.lang.String getProfitCenter();
    
    /**
     * Gets (as xml) the "ProfitCenter" element
     */
    org.apache.xmlbeans.XmlString xgetProfitCenter();
    
    /**
     * True if has "ProfitCenter" element
     */
    boolean isSetProfitCenter();
    
    /**
     * Sets the "ProfitCenter" element
     */
    void setProfitCenter(java.lang.String profitCenter);
    
    /**
     * Sets (as xml) the "ProfitCenter" element
     */
    void xsetProfitCenter(org.apache.xmlbeans.XmlString profitCenter);
    
    /**
     * Unsets the "ProfitCenter" element
     */
    void unsetProfitCenter();
    
    /**
     * Gets the "Category" element
     */
    java.lang.String getCategory();
    
    /**
     * Gets (as xml) the "Category" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetCategory();
    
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
    void xsetCategory(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type category);
    
    /**
     * Unsets the "Category" element
     */
    void unsetCategory();
    
    /**
     * Gets the "UTIL" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType getUTIL();
    
    /**
     * True if has "UTIL" element
     */
    boolean isSetUTIL();
    
    /**
     * Sets the "UTIL" element
     */
    void setUTIL(com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType util);
    
    /**
     * Appends and returns a new empty "UTIL" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType addNewUTIL();
    
    /**
     * Unsets the "UTIL" element
     */
    void unsetUTIL();
    
    /**
     * Gets the "BillRef" element
     */
    java.lang.String getBillRef();
    
    /**
     * Gets (as xml) the "BillRef" element
     */
    org.apache.xmlbeans.XmlString xgetBillRef();
    
    /**
     * True if has "BillRef" element
     */
    boolean isSetBillRef();
    
    /**
     * Sets the "BillRef" element
     */
    void setBillRef(java.lang.String billRef);
    
    /**
     * Sets (as xml) the "BillRef" element
     */
    void xsetBillRef(org.apache.xmlbeans.XmlString billRef);
    
    /**
     * Unsets the "BillRef" element
     */
    void unsetBillRef();
    
    /**
     * Gets the "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType getCharge();
    
    /**
     * True if has "Charge" element
     */
    boolean isSetCharge();
    
    /**
     * Sets the "Charge" element
     */
    void setCharge(com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType charge);
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType addNewCharge();
    
    /**
     * Unsets the "Charge" element
     */
    void unsetCharge();
    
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
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoDetailType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
