/*
 * XML Type:  MultNameType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party;


/**
 * An XML MultNameType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public interface MultNameType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MultNameType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("multnametype4559type");
    
    /**
     * Gets the "NameLang" element
     */
    com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum getNameLang();
    
    /**
     * Gets (as xml) the "NameLang" element
     */
    com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType xgetNameLang();
    
    /**
     * True if has "NameLang" element
     */
    boolean isSetNameLang();
    
    /**
     * Sets the "NameLang" element
     */
    void setNameLang(com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum nameLang);
    
    /**
     * Sets (as xml) the "NameLang" element
     */
    void xsetNameLang(com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType nameLang);
    
    /**
     * Unsets the "NameLang" element
     */
    void unsetNameLang();
    
    /**
     * Gets the "Name1" element
     */
    java.lang.String getName1();
    
    /**
     * Gets (as xml) the "Name1" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName1();
    
    /**
     * True if has "Name1" element
     */
    boolean isSetName1();
    
    /**
     * Sets the "Name1" element
     */
    void setName1(java.lang.String name1);
    
    /**
     * Sets (as xml) the "Name1" element
     */
    void xsetName1(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name1);
    
    /**
     * Unsets the "Name1" element
     */
    void unsetName1();
    
    /**
     * Gets the "Name2" element
     */
    java.lang.String getName2();
    
    /**
     * Gets (as xml) the "Name2" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName2();
    
    /**
     * True if has "Name2" element
     */
    boolean isSetName2();
    
    /**
     * Sets the "Name2" element
     */
    void setName2(java.lang.String name2);
    
    /**
     * Sets (as xml) the "Name2" element
     */
    void xsetName2(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name2);
    
    /**
     * Unsets the "Name2" element
     */
    void unsetName2();
    
    /**
     * Gets the "Name3" element
     */
    java.lang.String getName3();
    
    /**
     * Gets (as xml) the "Name3" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName3();
    
    /**
     * True if has "Name3" element
     */
    boolean isSetName3();
    
    /**
     * Sets the "Name3" element
     */
    void setName3(java.lang.String name3);
    
    /**
     * Sets (as xml) the "Name3" element
     */
    void xsetName3(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name3);
    
    /**
     * Unsets the "Name3" element
     */
    void unsetName3();
    
    /**
     * Gets the "Name4" element
     */
    java.lang.String getName4();
    
    /**
     * Gets (as xml) the "Name4" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetName4();
    
    /**
     * True if has "Name4" element
     */
    boolean isSetName4();
    
    /**
     * Sets the "Name4" element
     */
    void setName4(java.lang.String name4);
    
    /**
     * Sets (as xml) the "Name4" element
     */
    void xsetName4(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type name4);
    
    /**
     * Unsets the "Name4" element
     */
    void unsetName4();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
