/*
 * XML Type:  UpdateLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans;


/**
 * An XML UpdateLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public interface UpdateLoanFulfillmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateLoanFulfillmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("updateloanfulfillmentrequesttype43e6type");
    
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
     * Gets the "TrnId" element
     */
    java.lang.String getTrnId();
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetTrnId();
    
    /**
     * Sets the "TrnId" element
     */
    void setTrnId(java.lang.String trnId);
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    void xsetTrnId(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type trnId);
    
    /**
     * Gets the "LoanProductType" element
     */
    java.lang.String getLoanProductType();
    
    /**
     * Gets (as xml) the "LoanProductType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum xgetLoanProductType();
    
    /**
     * Sets the "LoanProductType" element
     */
    void setLoanProductType(java.lang.String loanProductType);
    
    /**
     * Sets (as xml) the "LoanProductType" element
     */
    void xsetLoanProductType(com.cibeg.www.esb.common.v6_0.enums.LoanProductTypeOpenEnum loanProductType);
    
    /**
     * Gets the "CreditProdInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType getCreditProdInfoDetails();
    
    /**
     * True if has "CreditProdInfoDetails" element
     */
    boolean isSetCreditProdInfoDetails();
    
    /**
     * Sets the "CreditProdInfoDetails" element
     */
    void setCreditProdInfoDetails(com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType creditProdInfoDetails);
    
    /**
     * Appends and returns a new empty "CreditProdInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.CreditProdInfoDetailsType addNewCreditProdInfoDetails();
    
    /**
     * Unsets the "CreditProdInfoDetails" element
     */
    void unsetCreditProdInfoDetails();
    
    /**
     * Gets the "BranchNo" element
     */
    java.lang.String getBranchNo();
    
    /**
     * Gets (as xml) the "BranchNo" element
     */
    org.apache.xmlbeans.XmlString xgetBranchNo();
    
    /**
     * True if has "BranchNo" element
     */
    boolean isSetBranchNo();
    
    /**
     * Sets the "BranchNo" element
     */
    void setBranchNo(java.lang.String branchNo);
    
    /**
     * Sets (as xml) the "BranchNo" element
     */
    void xsetBranchNo(org.apache.xmlbeans.XmlString branchNo);
    
    /**
     * Unsets the "BranchNo" element
     */
    void unsetBranchNo();
    
    /**
     * Gets the "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType getAthStatus();
    
    /**
     * True if has "AthStatus" element
     */
    boolean isSetAthStatus();
    
    /**
     * Sets the "AthStatus" element
     */
    void setAthStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType athStatus);
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.AuthorizationStatusType addNewAthStatus();
    
    /**
     * Unsets the "AthStatus" element
     */
    void unsetAthStatus();
    
    /**
     * Gets the "InterBankDtls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType getInterBankDtls();
    
    /**
     * True if has "InterBankDtls" element
     */
    boolean isSetInterBankDtls();
    
    /**
     * Sets the "InterBankDtls" element
     */
    void setInterBankDtls(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType interBankDtls);
    
    /**
     * Appends and returns a new empty "InterBankDtls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType addNewInterBankDtls();
    
    /**
     * Unsets the "InterBankDtls" element
     */
    void unsetInterBankDtls();
    
    /**
     * Gets the "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls();
    
    /**
     * True if has "Controls" element
     */
    boolean isSetControls();
    
    /**
     * Sets the "Controls" element
     */
    void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls);
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls();
    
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
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.UpdateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
