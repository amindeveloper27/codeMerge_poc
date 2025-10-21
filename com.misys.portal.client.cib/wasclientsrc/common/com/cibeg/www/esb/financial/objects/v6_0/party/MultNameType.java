/*
 * XML Type:  MultNameType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML MultNameType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface MultNameType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MultNameType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("multnametypeb45atype");
    
    /**
     * Gets the "NameLang" element
     */
    com.cibeg.www.esb.common.v6_0.enums.InitialAddrLangEnumType.Enum getNameLang();
    
    /**
     * Gets (as xml) the "NameLang" element
     */
    com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType xgetNameLang();
    
    /**
     * True if has "NameLang" element
     */
    boolean isSetNameLang();
    
    /**
     * Sets the "NameLang" element
     */
    void setNameLang(com.cibeg.www.esb.common.v6_0.enums.InitialAddrLangEnumType.Enum nameLang);
    
    /**
     * Sets (as xml) the "NameLang" element
     */
    void xsetNameLang(com.cibeg.www.esb.common.v6_0.enums.AddrLangEnumType nameLang);
    
    /**
     * Unsets the "NameLang" element
     */
    void unsetNameLang();
    
    /**
     * Gets array of all "Name1" elements
     */
    java.lang.String[] getName1Array();
    
    /**
     * Gets ith "Name1" element
     */
    java.lang.String getName1Array(int i);
    
    /**
     * Gets (as xml) array of all "Name1" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetName1Array();
    
    /**
     * Gets (as xml) ith "Name1" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetName1Array(int i);
    
    /**
     * Returns number of "Name1" element
     */
    int sizeOfName1Array();
    
    /**
     * Sets array of all "Name1" element
     */
    void setName1Array(java.lang.String[] name1Array);
    
    /**
     * Sets ith "Name1" element
     */
    void setName1Array(int i, java.lang.String name1);
    
    /**
     * Sets (as xml) array of all "Name1" element
     */
    void xsetName1Array(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] name1Array);
    
    /**
     * Sets (as xml) ith "Name1" element
     */
    void xsetName1Array(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type name1);
    
    /**
     * Inserts the value as the ith "Name1" element
     */
    void insertName1(int i, java.lang.String name1);
    
    /**
     * Appends the value as the last "Name1" element
     */
    void addName1(java.lang.String name1);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Name1" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewName1(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Name1" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewName1();
    
    /**
     * Removes the ith "Name1" element
     */
    void removeName1(int i);
    
    /**
     * Gets array of all "Name2" elements
     */
    java.lang.String[] getName2Array();
    
    /**
     * Gets ith "Name2" element
     */
    java.lang.String getName2Array(int i);
    
    /**
     * Gets (as xml) array of all "Name2" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] xgetName2Array();
    
    /**
     * Gets (as xml) ith "Name2" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type xgetName2Array(int i);
    
    /**
     * Returns number of "Name2" element
     */
    int sizeOfName2Array();
    
    /**
     * Sets array of all "Name2" element
     */
    void setName2Array(java.lang.String[] name2Array);
    
    /**
     * Sets ith "Name2" element
     */
    void setName2Array(int i, java.lang.String name2);
    
    /**
     * Sets (as xml) array of all "Name2" element
     */
    void xsetName2Array(com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type[] name2Array);
    
    /**
     * Sets (as xml) ith "Name2" element
     */
    void xsetName2Array(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type name2);
    
    /**
     * Inserts the value as the ith "Name2" element
     */
    void insertName2(int i, java.lang.String name2);
    
    /**
     * Appends the value as the last "Name2" element
     */
    void addName2(java.lang.String name2);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Name2" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type insertNewName2(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Name2" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC65Type addNewName2();
    
    /**
     * Removes the ith "Name2" element
     */
    void removeName2(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.MultNameType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
