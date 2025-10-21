/*
 * An XML document type.
 * Localname: ValidateMutualFundWorkingDayAdministrativeResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative
 * Java type: com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative;


/**
 * A document containing one ValidateMutualFundWorkingDayAdministrativeResponse(@http://www.cibeg.com/esb/financial/services/v5.0/fundsadminstrative) element.
 *
 * This is a complex type.
 */
public interface ValidateMutualFundWorkingDayAdministrativeResponseDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ValidateMutualFundWorkingDayAdministrativeResponseDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("validatemutualfundworkingdayadministrativeresponse303cdoctype");
    
    /**
     * Gets the "ValidateMutualFundWorkingDayAdministrativeResponse" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes getValidateMutualFundWorkingDayAdministrativeResponse();
    
    /**
     * Sets the "ValidateMutualFundWorkingDayAdministrativeResponse" element
     */
    void setValidateMutualFundWorkingDayAdministrativeResponse(com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes validateMutualFundWorkingDayAdministrativeResponse);
    
    /**
     * Appends and returns a new empty "ValidateMutualFundWorkingDayAdministrativeResponse" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.funds.FundWorkingDayRsTypes addNewValidateMutualFundWorkingDayAdministrativeResponse();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.fundsadminstrative.ValidateMutualFundWorkingDayAdministrativeResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
