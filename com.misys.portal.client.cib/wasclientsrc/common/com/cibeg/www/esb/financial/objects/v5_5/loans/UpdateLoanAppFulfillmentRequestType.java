/*
 * XML Type:  UpdateLoanAppFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans;


/**
 * An XML UpdateLoanAppFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public interface UpdateLoanAppFulfillmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateLoanAppFulfillmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("updateloanappfulfillmentrequesttype2f27type");
    
    /**
     * Gets the "LoanOrigIdent" element
     */
    java.lang.String getLoanOrigIdent();
    
    /**
     * Gets (as xml) the "LoanOrigIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetLoanOrigIdent();
    
    /**
     * Sets the "LoanOrigIdent" element
     */
    void setLoanOrigIdent(java.lang.String loanOrigIdent);
    
    /**
     * Sets (as xml) the "LoanOrigIdent" element
     */
    void xsetLoanOrigIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type loanOrigIdent);
    
    /**
     * Gets the "TrnId" element
     */
    java.lang.String getTrnId();
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetTrnId();
    
    /**
     * Sets the "TrnId" element
     */
    void setTrnId(java.lang.String trnId);
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    void xsetTrnId(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type trnId);
    
    /**
     * Gets the "PersonPartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType getPersonPartyInfo();
    
    /**
     * True if has "PersonPartyInfo" element
     */
    boolean isSetPersonPartyInfo();
    
    /**
     * Sets the "PersonPartyInfo" element
     */
    void setPersonPartyInfo(com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType personPartyInfo);
    
    /**
     * Appends and returns a new empty "PersonPartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.PartyInfoDetailsType addNewPersonPartyInfo();
    
    /**
     * Unsets the "PersonPartyInfo" element
     */
    void unsetPersonPartyInfo();
    
    /**
     * Gets the "LoanAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType getLoanAppInfo();
    
    /**
     * True if has "LoanAppInfo" element
     */
    boolean isSetLoanAppInfo();
    
    /**
     * Sets the "LoanAppInfo" element
     */
    void setLoanAppInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType loanAppInfo);
    
    /**
     * Appends and returns a new empty "LoanAppInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.loans.LoanAppInfoType addNewLoanAppInfo();
    
    /**
     * Unsets the "LoanAppInfo" element
     */
    void unsetLoanAppInfo();
    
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
     * Gets the "AuthProductType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType.Enum getAuthProductType();
    
    /**
     * Gets (as xml) the "AuthProductType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType xgetAuthProductType();
    
    /**
     * True if has "AuthProductType" element
     */
    boolean isSetAuthProductType();
    
    /**
     * Sets the "AuthProductType" element
     */
    void setAuthProductType(com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType.Enum authProductType);
    
    /**
     * Sets (as xml) the "AuthProductType" element
     */
    void xsetAuthProductType(com.cibeg.www.esb.common.v5_5.enums.LoanApplicationProductType authProductType);
    
    /**
     * Unsets the "AuthProductType" element
     */
    void unsetAuthProductType();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.UpdateLoanAppFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
