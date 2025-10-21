/*
 * An XML document type.
 * Localname: AuthorizePartyAuthenticationAssessmentResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.partyauthentication;


/**
 * A document containing one AuthorizePartyAuthenticationAssessmentResponse(@http://www.cibeg.com/esb/financial/services/v6.0/partyauthentication) element.
 *
 * This is a complex type.
 */
public interface AuthorizePartyAuthenticationAssessmentResponseDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AuthorizePartyAuthenticationAssessmentResponseDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("authorizepartyauthenticationassessmentresponse3729doctype");
    
    /**
     * Gets the "AuthorizePartyAuthenticationAssessmentResponse" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType getAuthorizePartyAuthenticationAssessmentResponse();
    
    /**
     * Sets the "AuthorizePartyAuthenticationAssessmentResponse" element
     */
    void setAuthorizePartyAuthenticationAssessmentResponse(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType authorizePartyAuthenticationAssessmentResponse);
    
    /**
     * Appends and returns a new empty "AuthorizePartyAuthenticationAssessmentResponse" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseType addNewAuthorizePartyAuthenticationAssessmentResponse();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument newInstance() {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.partyauthentication.AuthorizePartyAuthenticationAssessmentResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
