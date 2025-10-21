/*
 * XML Type:  SecTokenLoginTyp
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.partyauthentication;


/**
 * An XML SecTokenLoginTyp(@http://www.cibeg.com/esb/financial/objects/v6.0/partyauthentication).
 *
 * This is a complex type.
 */
public interface SecTokenLoginTyp extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SecTokenLoginTyp.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("sectokenlogintyp9f47type");
    
    /**
     * Gets the "PartyID" element
     */
    java.lang.String getPartyID();
    
    /**
     * Gets (as xml) the "PartyID" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID xgetPartyID();
    
    /**
     * Sets the "PartyID" element
     */
    void setPartyID(java.lang.String partyID);
    
    /**
     * Sets (as xml) the "PartyID" element
     */
    void xsetPartyID(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID partyID);
    
    /**
     * Gets the "SubjectPswd" element
     */
    java.lang.String getSubjectPswd();
    
    /**
     * Gets (as xml) the "SubjectPswd" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd xgetSubjectPswd();
    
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
    void xsetSubjectPswd(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd subjectPswd);
    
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
    com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode xgetSubjectPassCode();
    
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
    void xsetSubjectPassCode(com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode subjectPassCode);
    
    /**
     * Unsets the "SubjectPassCode" element
     */
    void unsetSubjectPassCode();
    
    /**
     * An XML PartyID(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp$PartyID.
     */
    public interface PartyID extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyID.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("partyid77caelemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.PartyID) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML SubjectPswd(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp$SubjectPswd.
     */
    public interface SubjectPswd extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SubjectPswd.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("subjectpswd7c8felemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPswd) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML SubjectPassCode(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp$SubjectPassCode.
     */
    public interface SubjectPassCode extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SubjectPassCode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("subjectpasscoded141elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp.SubjectPassCode) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.partyauthentication.SecTokenLoginTyp) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
