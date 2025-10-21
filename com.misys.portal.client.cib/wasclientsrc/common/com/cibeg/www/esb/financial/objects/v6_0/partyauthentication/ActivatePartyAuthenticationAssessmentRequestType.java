/*
 * XML Type:  ActivatePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication;


/**
 * An XML ActivatePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public interface ActivatePartyAuthenticationAssessmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ActivatePartyAuthenticationAssessmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("activatepartyauthenticationassessmentrequesttype4799type");
    
    /**
     * Gets the "PartyId" element
     */
    java.lang.String getPartyId();
    
    /**
     * Gets (as xml) the "PartyId" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId xgetPartyId();
    
    /**
     * Sets the "PartyId" element
     */
    void setPartyId(java.lang.String partyId);
    
    /**
     * Sets (as xml) the "PartyId" element
     */
    void xsetPartyId(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId partyId);
    
    /**
     * Gets the "DERIVATIONCODE" element
     */
    java.lang.String getDERIVATIONCODE();
    
    /**
     * Gets (as xml) the "DERIVATIONCODE" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE xgetDERIVATIONCODE();
    
    /**
     * Sets the "DERIVATIONCODE" element
     */
    void setDERIVATIONCODE(java.lang.String derivationcode);
    
    /**
     * Sets (as xml) the "DERIVATIONCODE" element
     */
    void xsetDERIVATIONCODE(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE derivationcode);
    
    /**
     * Gets the "Domain" element
     */
    java.lang.String getDomain();
    
    /**
     * Gets (as xml) the "Domain" element
     */
    org.apache.xmlbeans.XmlString xgetDomain();
    
    /**
     * True if has "Domain" element
     */
    boolean isSetDomain();
    
    /**
     * Sets the "Domain" element
     */
    void setDomain(java.lang.String domain);
    
    /**
     * Sets (as xml) the "Domain" element
     */
    void xsetDomain(org.apache.xmlbeans.XmlString domain);
    
    /**
     * Unsets the "Domain" element
     */
    void unsetDomain();
    
    /**
     * Gets the "OU" element
     */
    java.lang.String getOU();
    
    /**
     * Gets (as xml) the "OU" element
     */
    org.apache.xmlbeans.XmlString xgetOU();
    
    /**
     * True if has "OU" element
     */
    boolean isSetOU();
    
    /**
     * Sets the "OU" element
     */
    void setOU(java.lang.String ou);
    
    /**
     * Sets (as xml) the "OU" element
     */
    void xsetOU(org.apache.xmlbeans.XmlString ou);
    
    /**
     * Unsets the "OU" element
     */
    void unsetOU();
    
    /**
     * An XML PartyId(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType$PartyId.
     */
    public interface PartyId extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyId.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyidaffcelemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.PartyId) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML DERIVATIONCODE(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType$DERIVATIONCODE.
     */
    public interface DERIVATIONCODE extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(DERIVATIONCODE.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("derivationcodeade9elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType.DERIVATIONCODE) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ActivatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
