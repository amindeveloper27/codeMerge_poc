/*
 * XML Type:  InitiateLoanAppFulfillmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans;


/**
 * An XML InitiateLoanAppFulfillmentResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public interface InitiateLoanAppFulfillmentResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitiateLoanAppFulfillmentResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("initiateloanappfulfillmentresponsetype75c3type");
    
    /**
     * Gets the "LoanOrigIdent" element
     */
    java.lang.String getLoanOrigIdent();
    
    /**
     * Gets (as xml) the "LoanOrigIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetLoanOrigIdent();
    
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
    void xsetLoanOrigIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type loanOrigIdent);
    
    /**
     * Unsets the "LoanOrigIdent" element
     */
    void unsetLoanOrigIdent();
    
    /**
     * Gets the "LoanAppRef" element
     */
    java.lang.String getLoanAppRef();
    
    /**
     * Gets (as xml) the "LoanAppRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetLoanAppRef();
    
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
    void xsetLoanAppRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type loanAppRef);
    
    /**
     * Unsets the "LoanAppRef" element
     */
    void unsetLoanAppRef();
    
    /**
     * Gets the "CreditAssesIdent" element
     */
    java.lang.String getCreditAssesIdent();
    
    /**
     * Gets (as xml) the "CreditAssesIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCreditAssesIdent();
    
    /**
     * True if has "CreditAssesIdent" element
     */
    boolean isSetCreditAssesIdent();
    
    /**
     * Sets the "CreditAssesIdent" element
     */
    void setCreditAssesIdent(java.lang.String creditAssesIdent);
    
    /**
     * Sets (as xml) the "CreditAssesIdent" element
     */
    void xsetCreditAssesIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type creditAssesIdent);
    
    /**
     * Unsets the "CreditAssesIdent" element
     */
    void unsetCreditAssesIdent();
    
    /**
     * Gets the "Decision" element
     */
    java.lang.String getDecision();
    
    /**
     * Gets (as xml) the "Decision" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetDecision();
    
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
    void xsetDecision(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type decision);
    
    /**
     * Unsets the "Decision" element
     */
    void unsetDecision();
    
    /**
     * Gets the "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType getStatusRec();
    
    /**
     * True if has "StatusRec" element
     */
    boolean isSetStatusRec();
    
    /**
     * Sets the "StatusRec" element
     */
    void setStatusRec(com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType statusRec);
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType addNewStatusRec();
    
    /**
     * Unsets the "StatusRec" element
     */
    void unsetStatusRec();
    
    /**
     * Gets array of all "OverrideException" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] getOverrideExceptionArray();
    
    /**
     * Gets ith "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType getOverrideExceptionArray(int i);
    
    /**
     * Returns number of "OverrideException" element
     */
    int sizeOfOverrideExceptionArray();
    
    /**
     * Sets array of all "OverrideException" element
     */
    void setOverrideExceptionArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType[] overrideExceptionArray);
    
    /**
     * Sets ith "OverrideException" element
     */
    void setOverrideExceptionArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType overrideException);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType insertNewOverrideException(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.OverrideExceptionType addNewOverrideException();
    
    /**
     * Removes the ith "OverrideException" element
     */
    void removeOverrideException(int i);
    
    /**
     * Gets the "OFSReturn" element
     */
    java.lang.String getOFSReturn();
    
    /**
     * Gets (as xml) the "OFSReturn" element
     */
    org.apache.xmlbeans.XmlString xgetOFSReturn();
    
    /**
     * True if has "OFSReturn" element
     */
    boolean isSetOFSReturn();
    
    /**
     * Sets the "OFSReturn" element
     */
    void setOFSReturn(java.lang.String ofsReturn);
    
    /**
     * Sets (as xml) the "OFSReturn" element
     */
    void xsetOFSReturn(org.apache.xmlbeans.XmlString ofsReturn);
    
    /**
     * Unsets the "OFSReturn" element
     */
    void unsetOFSReturn();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.InitiateLoanAppFulfillmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
