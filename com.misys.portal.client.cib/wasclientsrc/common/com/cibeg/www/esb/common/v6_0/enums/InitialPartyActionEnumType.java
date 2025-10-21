/*
 * XML Type:  initialPartyActionEnumType
 * Namespace: http://www.cibeg.com/esb/common/v6.0/enums
 * Java type: com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v6_0.enums;


/**
 * An XML initialPartyActionEnumType(@http://www.cibeg.com/esb/common/v6.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType.
 */
public interface InitialPartyActionEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialPartyActionEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("initialpartyactionenumtype9bcbtype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum PARTY_INFO = Enum.forString("PartyInfo");
    static final Enum CORPORATE_EXTRA_INFO = Enum.forString("CorporateExtraInfo");
    static final Enum PARTY_EXTRA_INFO = Enum.forString("PartyExtraInfo");
    static final Enum PARTY_FATCA = Enum.forString("PartyFatca");
    static final Enum PARTY_POA_FATCA = Enum.forString("PartyPOAFatca");
    static final Enum PARTY_OFFICER_CODE = Enum.forString("PartyOfficerCode");
    
    static final int INT_PARTY_INFO = Enum.INT_PARTY_INFO;
    static final int INT_CORPORATE_EXTRA_INFO = Enum.INT_CORPORATE_EXTRA_INFO;
    static final int INT_PARTY_EXTRA_INFO = Enum.INT_PARTY_EXTRA_INFO;
    static final int INT_PARTY_FATCA = Enum.INT_PARTY_FATCA;
    static final int INT_PARTY_POA_FATCA = Enum.INT_PARTY_POA_FATCA;
    static final int INT_PARTY_OFFICER_CODE = Enum.INT_PARTY_OFFICER_CODE;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_PARTY_INFO
     * Enum.forString(s); // returns the enum value for a string
     * Enum.forInt(i); // returns the enum value for an int
     * </pre>
     * Enumeration objects are immutable singleton objects that
     * can be compared using == object equality. They have no
     * public constructor. See the constants defined within this
     * class for all the valid values.
     */
    static final class Enum extends org.apache.xmlbeans.StringEnumAbstractBase
    {
        /**
         * Returns the enum value for a string, or null if none.
         */
        public static Enum forString(java.lang.String s)
            { return (Enum)table.forString(s); }
        /**
         * Returns the enum value corresponding to an int, or null if none.
         */
        public static Enum forInt(int i)
            { return (Enum)table.forInt(i); }
        
        private Enum(java.lang.String s, int i)
            { super(s, i); }
        
        static final int INT_PARTY_INFO = 1;
        static final int INT_CORPORATE_EXTRA_INFO = 2;
        static final int INT_PARTY_EXTRA_INFO = 3;
        static final int INT_PARTY_FATCA = 4;
        static final int INT_PARTY_POA_FATCA = 5;
        static final int INT_PARTY_OFFICER_CODE = 6;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("PartyInfo", INT_PARTY_INFO),
                new Enum("CorporateExtraInfo", INT_CORPORATE_EXTRA_INFO),
                new Enum("PartyExtraInfo", INT_PARTY_EXTRA_INFO),
                new Enum("PartyFatca", INT_PARTY_FATCA),
                new Enum("PartyPOAFatca", INT_PARTY_POA_FATCA),
                new Enum("PartyOfficerCode", INT_PARTY_OFFICER_CODE),
            }
        );
        private static final long serialVersionUID = 1L;
        private java.lang.Object readResolve() { return forInt(intValue()); } 
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType newInstance() {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialPartyActionEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
