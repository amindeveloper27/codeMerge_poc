/*
 * XML Type:  initialAccountTypeSourceEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.0/enums
 * Java type: com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_0.enums;


/**
 * An XML initialAccountTypeSourceEnumType(@http://www.cibeg.com/esb/common/v5.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType.
 */
public interface InitialAccountTypeSourceEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialAccountTypeSourceEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("initialaccounttypesourceenumtype4184type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum APACS = Enum.forString("APACS");
    static final Enum IFX = Enum.forString("IFX");
    static final Enum ISO_15022 = Enum.forString("ISO15022");
    static final Enum ISO_20022 = Enum.forString("ISO20022");
    static final Enum ISO_8583_1993 = Enum.forString("ISO8583:1993");
    static final Enum ISO_8583_2003 = Enum.forString("ISO8583:2003");
    static final Enum OFX = Enum.forString("OFX");
    
    static final int INT_APACS = Enum.INT_APACS;
    static final int INT_IFX = Enum.INT_IFX;
    static final int INT_ISO_15022 = Enum.INT_ISO_15022;
    static final int INT_ISO_20022 = Enum.INT_ISO_20022;
    static final int INT_ISO_8583_1993 = Enum.INT_ISO_8583_1993;
    static final int INT_ISO_8583_2003 = Enum.INT_ISO_8583_2003;
    static final int INT_OFX = Enum.INT_OFX;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_APACS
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
        
        static final int INT_APACS = 1;
        static final int INT_IFX = 2;
        static final int INT_ISO_15022 = 3;
        static final int INT_ISO_20022 = 4;
        static final int INT_ISO_8583_1993 = 5;
        static final int INT_ISO_8583_2003 = 6;
        static final int INT_OFX = 7;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("APACS", INT_APACS),
                new Enum("IFX", INT_IFX),
                new Enum("ISO15022", INT_ISO_15022),
                new Enum("ISO20022", INT_ISO_20022),
                new Enum("ISO8583:1993", INT_ISO_8583_1993),
                new Enum("ISO8583:2003", INT_ISO_8583_2003),
                new Enum("OFX", INT_OFX),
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
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialAccountTypeSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
