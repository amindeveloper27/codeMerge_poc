/*
 * XML Type:  EvaluatePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication;


/**
 * An XML EvaluatePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public interface EvaluatePartyAuthenticationAssessmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(EvaluatePartyAuthenticationAssessmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("evaluatepartyauthenticationassessmentrequesttype8e3ftype");
    
    /**
     * Gets the "SecTokenLogin" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp getSecTokenLogin();
    
    /**
     * Sets the "SecTokenLogin" element
     */
    void setSecTokenLogin(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp secTokenLogin);
    
    /**
     * Appends and returns a new empty "SecTokenLogin" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp addNewSecTokenLogin();
    
    /**
     * Gets the "Domain" element
     */
    java.lang.String getDomain();
    
    /**
     * Gets (as xml) the "Domain" element
     */
    org.apache.xmlbeans.XmlString xgetDomain();
    
    /**
     * Sets the "Domain" element
     */
    void setDomain(java.lang.String domain);
    
    /**
     * Sets (as xml) the "Domain" element
     */
    void xsetDomain(org.apache.xmlbeans.XmlString domain);
    
    /**
     * Gets the "OU" element
     */
    java.lang.String getOU();
    
    /**
     * Gets (as xml) the "OU" element
     */
    org.apache.xmlbeans.XmlString xgetOU();
    
    /**
     * Sets the "OU" element
     */
    void setOU(java.lang.String ou);
    
    /**
     * Sets (as xml) the "OU" element
     */
    void xsetOU(org.apache.xmlbeans.XmlString ou);
    
    /**
     * Gets the "TokenType" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType.Enum getTokenType();
    
    /**
     * Gets (as xml) the "TokenType" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType xgetTokenType();
    
    /**
     * True if has "TokenType" element
     */
    boolean isSetTokenType();
    
    /**
     * Sets the "TokenType" element
     */
    void setTokenType(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType.Enum tokenType);
    
    /**
     * Sets (as xml) the "TokenType" element
     */
    void xsetTokenType(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.OTPTypeType tokenType);
    
    /**
     * Unsets the "TokenType" element
     */
    void unsetTokenType();
    
    /**
     * Gets the "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp getPersonData();
    
    /**
     * True if has "PersonData" element
     */
    boolean isSetPersonData();
    
    /**
     * Sets the "PersonData" element
     */
    void setPersonData(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp personData);
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PersonDataTyp addNewPersonData();
    
    /**
     * Unsets the "PersonData" element
     */
    void unsetPersonData();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.EvaluatePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
