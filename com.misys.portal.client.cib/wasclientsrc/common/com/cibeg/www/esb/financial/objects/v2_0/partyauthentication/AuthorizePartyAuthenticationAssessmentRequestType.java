/*
 * XML Type:  AuthorizePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.partyauthentication;


/**
 * An XML AuthorizePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v2.0/partyauthentication).
 *
 * This is a complex type.
 */
public interface AuthorizePartyAuthenticationAssessmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AuthorizePartyAuthenticationAssessmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5E36BBE3A8AB9E88699868F0E7E184A3").resolveHandle("authorizepartyauthenticationassessmentrequesttype4599type");
    
    /**
     * Gets the "PrimaryPartyID" element
     */
    java.lang.String getPrimaryPartyID();
    
    /**
     * Gets (as xml) the "PrimaryPartyID" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID xgetPrimaryPartyID();
    
    /**
     * Sets the "PrimaryPartyID" element
     */
    void setPrimaryPartyID(java.lang.String primaryPartyID);
    
    /**
     * Sets (as xml) the "PrimaryPartyID" element
     */
    void xsetPrimaryPartyID(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID primaryPartyID);
    
    /**
     * Gets the "DOMAIN" element
     */
    java.lang.String getDOMAIN();
    
    /**
     * Gets (as xml) the "DOMAIN" element
     */
    org.apache.xmlbeans.XmlString xgetDOMAIN();
    
    /**
     * Sets the "DOMAIN" element
     */
    void setDOMAIN(java.lang.String domain);
    
    /**
     * Sets (as xml) the "DOMAIN" element
     */
    void xsetDOMAIN(org.apache.xmlbeans.XmlString domain);
    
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
     * Gets the "ChannelPartyID" element
     */
    java.lang.String getChannelPartyID();
    
    /**
     * Gets (as xml) the "ChannelPartyID" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID xgetChannelPartyID();
    
    /**
     * Sets the "ChannelPartyID" element
     */
    void setChannelPartyID(java.lang.String channelPartyID);
    
    /**
     * Sets (as xml) the "ChannelPartyID" element
     */
    void xsetChannelPartyID(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID channelPartyID);
    
    /**
     * Gets the "SubjectPassCode" element
     */
    java.lang.String getSubjectPassCode();
    
    /**
     * Gets (as xml) the "SubjectPassCode" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode xgetSubjectPassCode();
    
    /**
     * Sets the "SubjectPassCode" element
     */
    void setSubjectPassCode(java.lang.String subjectPassCode);
    
    /**
     * Sets (as xml) the "SubjectPassCode" element
     */
    void xsetSubjectPassCode(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode subjectPassCode);
    
    /**
     * Gets the "PersonalData" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp getPersonalData();
    
    /**
     * Sets the "PersonalData" element
     */
    void setPersonalData(com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp personalData);
    
    /**
     * Appends and returns a new empty "PersonalData" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.PersonDataTyp addNewPersonalData();
    
    /**
     * An XML PrimaryPartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType$PrimaryPartyID.
     */
    public interface PrimaryPartyID extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PrimaryPartyID.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5E36BBE3A8AB9E88699868F0E7E184A3").resolveHandle("primarypartyid7f64elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID newInstance() {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.PrimaryPartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML ChannelPartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType$ChannelPartyID.
     */
    public interface ChannelPartyID extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChannelPartyID.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5E36BBE3A8AB9E88699868F0E7E184A3").resolveHandle("channelpartyidbc43elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID newInstance() {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.ChannelPartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML SubjectPassCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType$SubjectPassCode.
     */
    public interface SubjectPassCode extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SubjectPassCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5E36BBE3A8AB9E88699868F0E7E184A3").resolveHandle("subjectpasscodebadfelemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode newInstance() {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType.SubjectPassCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.partyauthentication.AuthorizePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
