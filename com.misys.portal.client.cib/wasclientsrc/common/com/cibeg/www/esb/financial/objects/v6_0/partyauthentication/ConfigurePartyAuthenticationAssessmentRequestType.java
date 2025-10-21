/*
 * XML Type:  ConfigurePartyAuthenticationAssessmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication;


/**
 * An XML ConfigurePartyAuthenticationAssessmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public interface ConfigurePartyAuthenticationAssessmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ConfigurePartyAuthenticationAssessmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("configurepartyauthenticationassessmentrequesttyped61atype");
    
    /**
     * Gets the "PartyID" element
     */
    java.lang.String getPartyID();
    
    /**
     * Gets (as xml) the "PartyID" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID xgetPartyID();
    
    /**
     * True if has "PartyID" element
     */
    boolean isSetPartyID();
    
    /**
     * Sets the "PartyID" element
     */
    void setPartyID(java.lang.String partyID);
    
    /**
     * Sets (as xml) the "PartyID" element
     */
    void xsetPartyID(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID partyID);
    
    /**
     * Unsets the "PartyID" element
     */
    void unsetPartyID();
    
    /**
     * Gets the "SerialNumber" element
     */
    java.lang.String getSerialNumber();
    
    /**
     * Gets (as xml) the "SerialNumber" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber xgetSerialNumber();
    
    /**
     * True if has "SerialNumber" element
     */
    boolean isSetSerialNumber();
    
    /**
     * Sets the "SerialNumber" element
     */
    void setSerialNumber(java.lang.String serialNumber);
    
    /**
     * Sets (as xml) the "SerialNumber" element
     */
    void xsetSerialNumber(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber serialNumber);
    
    /**
     * Unsets the "SerialNumber" element
     */
    void unsetSerialNumber();
    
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
     * Gets the "SubjectPswd" element
     */
    java.lang.String getSubjectPswd();
    
    /**
     * Gets (as xml) the "SubjectPswd" element
     */
    org.apache.xmlbeans.XmlString xgetSubjectPswd();
    
    /**
     * True if has "SubjectPswd" element
     */
    boolean isSetSubjectPswd();
    
    /**
     * Sets the "SubjectPswd" element
     */
    void setSubjectPswd(java.lang.String subjectPswd);
    
    /**
     * Sets (as xml) the "SubjectPswd" element
     */
    void xsetSubjectPswd(org.apache.xmlbeans.XmlString subjectPswd);
    
    /**
     * Unsets the "SubjectPswd" element
     */
    void unsetSubjectPswd();
    
    /**
     * Gets the "SubjectPassCode" element
     */
    java.lang.String getSubjectPassCode();
    
    /**
     * Gets (as xml) the "SubjectPassCode" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode xgetSubjectPassCode();
    
    /**
     * True if has "SubjectPassCode" element
     */
    boolean isSetSubjectPassCode();
    
    /**
     * Sets the "SubjectPassCode" element
     */
    void setSubjectPassCode(java.lang.String subjectPassCode);
    
    /**
     * Sets (as xml) the "SubjectPassCode" element
     */
    void xsetSubjectPassCode(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode subjectPassCode);
    
    /**
     * Unsets the "SubjectPassCode" element
     */
    void unsetSubjectPassCode();
    
    /**
     * Gets the "PartyChannelData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType getPartyChannelData();
    
    /**
     * True if has "PartyChannelData" element
     */
    boolean isSetPartyChannelData();
    
    /**
     * Sets the "PartyChannelData" element
     */
    void setPartyChannelData(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType partyChannelData);
    
    /**
     * Appends and returns a new empty "PartyChannelData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.PartyChannelDataType addNewPartyChannelData();
    
    /**
     * Unsets the "PartyChannelData" element
     */
    void unsetPartyChannelData();
    
    /**
     * An XML PartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType$PartyID.
     */
    public interface PartyID extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyID.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyid59f7elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.PartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML SerialNumber(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType$SerialNumber.
     */
    public interface SerialNumber extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SerialNumber.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("serialnumberb023elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SerialNumber) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML SubjectPassCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType$SubjectPassCode.
     */
    public interface SubjectPassCode extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SubjectPassCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("subjectpasscode4b60elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType.SubjectPassCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.ConfigurePartyAuthenticationAssessmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
