/*
 * XML Type:  RetrieveChequeProcessingOperationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque;


/**
 * An XML RetrieveChequeProcessingOperationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public interface RetrieveChequeProcessingOperationRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveChequeProcessingOperationRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE310AE07A2EC5AF4821E2391BCDFECB1").resolveHandle("retrievechequeprocessingoperationrequesttypea930type");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetAcctNum();
    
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
    void xsetAcctNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type acctNum);
    
    /**
     * Unsets the "AcctNum" element
     */
    void unsetAcctNum();
    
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
     * Gets the "DraweeBankIdent" element
     */
    java.lang.String getDraweeBankIdent();
    
    /**
     * Gets (as xml) the "DraweeBankIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetDraweeBankIdent();
    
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
    void xsetDraweeBankIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type draweeBankIdent);
    
    /**
     * Unsets the "DraweeBankIdent" element
     */
    void unsetDraweeBankIdent();
    
    /**
     * Gets the "DraweeIdent" element
     */
    java.lang.String getDraweeIdent();
    
    /**
     * Gets (as xml) the "DraweeIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetDraweeIdent();
    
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
    void xsetDraweeIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type draweeIdent);
    
    /**
     * Unsets the "DraweeIdent" element
     */
    void unsetDraweeIdent();
    
    /**
     * Gets the "ChkStatus" element
     */
    java.lang.String getChkStatus();
    
    /**
     * Gets (as xml) the "ChkStatus" element
     */
    com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType xgetChkStatus();
    
    /**
     * True if has "ChkStatus" element
     */
    boolean isSetChkStatus();
    
    /**
     * Sets the "ChkStatus" element
     */
    void setChkStatus(java.lang.String chkStatus);
    
    /**
     * Sets (as xml) the "ChkStatus" element
     */
    void xsetChkStatus(com.cibeg.www.esb.common.v6_0.enums.ChequeTypeOpenEnumType chkStatus);
    
    /**
     * Unsets the "ChkStatus" element
     */
    void unsetChkStatus();
    
    /**
     * Gets the "ChkCurCode" element
     */
    java.lang.String getChkCurCode();
    
    /**
     * Gets (as xml) the "ChkCurCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType xgetChkCurCode();
    
    /**
     * True if has "ChkCurCode" element
     */
    boolean isSetChkCurCode();
    
    /**
     * Sets the "ChkCurCode" element
     */
    void setChkCurCode(java.lang.String chkCurCode);
    
    /**
     * Sets (as xml) the "ChkCurCode" element
     */
    void xsetChkCurCode(com.cibeg.www.esb.common.v6_0.simpletypes.CurrencyCodeValueType chkCurCode);
    
    /**
     * Unsets the "ChkCurCode" element
     */
    void unsetChkCurCode();
    
    /**
     * Gets the "MaturityDt" element
     */
    java.util.Calendar getMaturityDt();
    
    /**
     * Gets (as xml) the "MaturityDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetMaturityDt();
    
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
    void xsetMaturityDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType maturityDt);
    
    /**
     * Unsets the "MaturityDt" element
     */
    void unsetMaturityDt();
    
    /**
     * Gets the "LoanableAmountOnly" element
     */
    java.lang.String getLoanableAmountOnly();
    
    /**
     * Gets (as xml) the "LoanableAmountOnly" element
     */
    org.apache.xmlbeans.XmlString xgetLoanableAmountOnly();
    
    /**
     * True if has "LoanableAmountOnly" element
     */
    boolean isSetLoanableAmountOnly();
    
    /**
     * Sets the "LoanableAmountOnly" element
     */
    void setLoanableAmountOnly(java.lang.String loanableAmountOnly);
    
    /**
     * Sets (as xml) the "LoanableAmountOnly" element
     */
    void xsetLoanableAmountOnly(org.apache.xmlbeans.XmlString loanableAmountOnly);
    
    /**
     * Unsets the "LoanableAmountOnly" element
     */
    void unsetLoanableAmountOnly();
    
    /**
     * Gets the "PaymentAmt" element
     */
    java.math.BigDecimal getPaymentAmt();
    
    /**
     * Gets (as xml) the "PaymentAmt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type xgetPaymentAmt();
    
    /**
     * True if has "PaymentAmt" element
     */
    boolean isSetPaymentAmt();
    
    /**
     * Sets the "PaymentAmt" element
     */
    void setPaymentAmt(java.math.BigDecimal paymentAmt);
    
    /**
     * Sets (as xml) the "PaymentAmt" element
     */
    void xsetPaymentAmt(com.cibeg.www.esb.common.v6_0.simpletypes.ND222Type paymentAmt);
    
    /**
     * Unsets the "PaymentAmt" element
     */
    void unsetPaymentAmt();
    
    /**
     * Gets the "SelectionInd" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType.Enum getSelectionInd();
    
    /**
     * Gets (as xml) the "SelectionInd" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType xgetSelectionInd();
    
    /**
     * True if has "SelectionInd" element
     */
    boolean isSetSelectionInd();
    
    /**
     * Sets the "SelectionInd" element
     */
    void setSelectionInd(com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType.Enum selectionInd);
    
    /**
     * Sets (as xml) the "SelectionInd" element
     */
    void xsetSelectionInd(com.cibeg.www.esb.financial.objects.v6_0.cheque.SelectionIndEnumType selectionInd);
    
    /**
     * Unsets the "SelectionInd" element
     */
    void unsetSelectionInd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.RetrieveChequeProcessingOperationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
