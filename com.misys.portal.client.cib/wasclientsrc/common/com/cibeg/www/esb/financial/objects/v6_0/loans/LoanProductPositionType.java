/*
 * XML Type:  LoanProductPositionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans;


/**
 * An XML LoanProductPositionType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public interface LoanProductPositionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LoanProductPositionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("loanproductpositiontype58d2type");
    
    /**
     * Gets the "LoanProductType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes.Enum getLoanProductType();
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes xgetLoanProductType();
    
    /**
     * Sets the "LoanProductType" element
     */
    void setLoanProductType(com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes.Enum loanProductType);
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    void xsetLoanProductType(com.cibeg.www.esb.common.v6_0.enums.LoanProductTypes loanProductType);
    
    /**
     * Gets the "ProductIdent" element
     */
    java.lang.String getProductIdent();
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetProductIdent();
    
    /**
     * Sets the "ProductIdent" element
     */
    void setProductIdent(java.lang.String productIdent);
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    void xsetProductIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type productIdent);
    
    /**
     * Gets the "MaturityDt" element
     */
    java.util.Calendar getMaturityDt();
    
    /**
     * Gets (as xml) the "MaturityDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetMaturityDt();
    
    /**
     * Sets the "MaturityDt" element
     */
    void setMaturityDt(java.util.Calendar maturityDt);
    
    /**
     * Sets (as xml) the "MaturityDt" element
     */
    void xsetMaturityDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType maturityDt);
    
    /**
     * Gets the "LoanAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getLoanAmt();
    
    /**
     * True if has "LoanAmt" element
     */
    boolean isSetLoanAmt();
    
    /**
     * Sets the "LoanAmt" element
     */
    void setLoanAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType loanAmt);
    
    /**
     * Appends and returns a new empty "LoanAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewLoanAmt();
    
    /**
     * Unsets the "LoanAmt" element
     */
    void unsetLoanAmt();
    
    /**
     * Gets the "NextPmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getNextPmt();
    
    /**
     * True if has "NextPmt" element
     */
    boolean isSetNextPmt();
    
    /**
     * Sets the "NextPmt" element
     */
    void setNextPmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType nextPmt);
    
    /**
     * Appends and returns a new empty "NextPmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewNextPmt();
    
    /**
     * Unsets the "NextPmt" element
     */
    void unsetNextPmt();
    
    /**
     * Gets the "OutstandingAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getOutstandingAmt();
    
    /**
     * True if has "OutstandingAmt" element
     */
    boolean isSetOutstandingAmt();
    
    /**
     * Sets the "OutstandingAmt" element
     */
    void setOutstandingAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType outstandingAmt);
    
    /**
     * Appends and returns a new empty "OutstandingAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewOutstandingAmt();
    
    /**
     * Unsets the "OutstandingAmt" element
     */
    void unsetOutstandingAmt();
    
    /**
     * Gets the "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getOverDueAmt();
    
    /**
     * True if has "OverDueAmt" element
     */
    boolean isSetOverDueAmt();
    
    /**
     * Sets the "OverDueAmt" element
     */
    void setOverDueAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType overDueAmt);
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewOverDueAmt();
    
    /**
     * Unsets the "OverDueAmt" element
     */
    void unsetOverDueAmt();
    
    /**
     * Gets the "PastDueIdent" element
     */
    java.lang.String getPastDueIdent();
    
    /**
     * Gets (as xml) the "PastDueIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetPastDueIdent();
    
    /**
     * True if has "PastDueIdent" element
     */
    boolean isSetPastDueIdent();
    
    /**
     * Sets the "PastDueIdent" element
     */
    void setPastDueIdent(java.lang.String pastDueIdent);
    
    /**
     * Sets (as xml) the "PastDueIdent" element
     */
    void xsetPastDueIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type pastDueIdent);
    
    /**
     * Unsets the "PastDueIdent" element
     */
    void unsetPastDueIdent();
    
    /**
     * Gets the "PostingRestriction" element
     */
    java.lang.String getPostingRestriction();
    
    /**
     * Gets (as xml) the "PostingRestriction" element
     */
    org.apache.xmlbeans.XmlString xgetPostingRestriction();
    
    /**
     * True if has "PostingRestriction" element
     */
    boolean isSetPostingRestriction();
    
    /**
     * Sets the "PostingRestriction" element
     */
    void setPostingRestriction(java.lang.String postingRestriction);
    
    /**
     * Sets (as xml) the "PostingRestriction" element
     */
    void xsetPostingRestriction(org.apache.xmlbeans.XmlString postingRestriction);
    
    /**
     * Unsets the "PostingRestriction" element
     */
    void unsetPostingRestriction();
    
    /**
     * Gets the "InterestRate" element
     */
    java.math.BigDecimal getInterestRate();
    
    /**
     * Gets (as xml) the "InterestRate" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND167Type2 xgetInterestRate();
    
    /**
     * True if has "InterestRate" element
     */
    boolean isSetInterestRate();
    
    /**
     * Sets the "InterestRate" element
     */
    void setInterestRate(java.math.BigDecimal interestRate);
    
    /**
     * Sets (as xml) the "InterestRate" element
     */
    void xsetInterestRate(com.cibeg.www.esb.common.v6_0.simpletypes.ND167Type2 interestRate);
    
    /**
     * Unsets the "InterestRate" element
     */
    void unsetInterestRate();
    
    /**
     * Gets the "Tenor" element
     */
    java.lang.String getTenor();
    
    /**
     * Gets (as xml) the "Tenor" element
     */
    org.apache.xmlbeans.XmlString xgetTenor();
    
    /**
     * True if has "Tenor" element
     */
    boolean isSetTenor();
    
    /**
     * Sets the "Tenor" element
     */
    void setTenor(java.lang.String tenor);
    
    /**
     * Sets (as xml) the "Tenor" element
     */
    void xsetTenor(org.apache.xmlbeans.XmlString tenor);
    
    /**
     * Unsets the "Tenor" element
     */
    void unsetTenor();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.LoanProductPositionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
