/*
 * XML Type:  TerminateCorprateLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.corprateloans;


/**
 * An XML TerminateCorprateLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/corprateloans).
 *
 * This is a complex type.
 */
public interface TerminateCorprateLoanFulfillmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TerminateCorprateLoanFulfillmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("terminatecorprateloanfulfillmentrequesttype10actype");
    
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
     * Gets the "ApplyOverridesInd" element
     */
    boolean getApplyOverridesInd();
    
    /**
     * Gets (as xml) the "ApplyOverridesInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetApplyOverridesInd();
    
    /**
     * True if has "ApplyOverridesInd" element
     */
    boolean isSetApplyOverridesInd();
    
    /**
     * Sets the "ApplyOverridesInd" element
     */
    void setApplyOverridesInd(boolean applyOverridesInd);
    
    /**
     * Sets (as xml) the "ApplyOverridesInd" element
     */
    void xsetApplyOverridesInd(org.apache.xmlbeans.XmlBoolean applyOverridesInd);
    
    /**
     * Unsets the "ApplyOverridesInd" element
     */
    void unsetApplyOverridesInd();
    
    /**
     * Gets the "PayoffInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType getPayoffInfo();
    
    /**
     * True if has "PayoffInfo" element
     */
    boolean isSetPayoffInfo();
    
    /**
     * Sets the "PayoffInfo" element
     */
    void setPayoffInfo(com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType payoffInfo);
    
    /**
     * Appends and returns a new empty "PayoffInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.corprateloans.PayoffInfoType addNewPayoffInfo();
    
    /**
     * Unsets the "PayoffInfo" element
     */
    void unsetPayoffInfo();
    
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
     * Gets the "ControlData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType getControlData();
    
    /**
     * True if has "ControlData" element
     */
    boolean isSetControlData();
    
    /**
     * Sets the "ControlData" element
     */
    void setControlData(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType controlData);
    
    /**
     * Appends and returns a new empty "ControlData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecordControlDataType addNewControlData();
    
    /**
     * Unsets the "ControlData" element
     */
    void unsetControlData();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.corprateloans.TerminateCorprateLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
