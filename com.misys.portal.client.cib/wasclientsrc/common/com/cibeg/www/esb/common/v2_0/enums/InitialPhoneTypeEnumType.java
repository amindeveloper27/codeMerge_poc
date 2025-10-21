/*
 * XML Type:  initialPhoneTypeEnumType
 * Namespace: http://www.cibeg.com/esb/common/v2.0/enums
 * Java type: com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v2_0.enums;


/**
 * An XML initialPhoneTypeEnumType(@http://www.cibeg.com/esb/common/v2.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType.
 */
public interface InitialPhoneTypeEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialPhoneTypeEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s9EF7521F06E64C94C70486983E70A409").resolveHandle("initialphonetypeenumtype0dfbtype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum DAY_PHONE = Enum.forString("DayPhone");
    static final Enum EVE_PHONE = Enum.forString("EvePhone");
    static final Enum DAY_FAX = Enum.forString("DayFax");
    static final Enum EVE_FAX = Enum.forString("EveFax");
    static final Enum MOBILE = Enum.forString("Mobile");
    static final Enum HOME = Enum.forString("Home");
    static final Enum MSG = Enum.forString("Msg");
    static final Enum WORK = Enum.forString("Work");
    static final Enum FAX = Enum.forString("Fax");
    static final Enum PAGER = Enum.forString("Pager");
    
    static final int INT_DAY_PHONE = Enum.INT_DAY_PHONE;
    static final int INT_EVE_PHONE = Enum.INT_EVE_PHONE;
    static final int INT_DAY_FAX = Enum.INT_DAY_FAX;
    static final int INT_EVE_FAX = Enum.INT_EVE_FAX;
    static final int INT_MOBILE = Enum.INT_MOBILE;
    static final int INT_HOME = Enum.INT_HOME;
    static final int INT_MSG = Enum.INT_MSG;
    static final int INT_WORK = Enum.INT_WORK;
    static final int INT_FAX = Enum.INT_FAX;
    static final int INT_PAGER = Enum.INT_PAGER;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_DAY_PHONE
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
        
        static final int INT_DAY_PHONE = 1;
        static final int INT_EVE_PHONE = 2;
        static final int INT_DAY_FAX = 3;
        static final int INT_EVE_FAX = 4;
        static final int INT_MOBILE = 5;
        static final int INT_HOME = 6;
        static final int INT_MSG = 7;
        static final int INT_WORK = 8;
        static final int INT_FAX = 9;
        static final int INT_PAGER = 10;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("DayPhone", INT_DAY_PHONE),
                new Enum("EvePhone", INT_EVE_PHONE),
                new Enum("DayFax", INT_DAY_FAX),
                new Enum("EveFax", INT_EVE_FAX),
                new Enum("Mobile", INT_MOBILE),
                new Enum("Home", INT_HOME),
                new Enum("Msg", INT_MSG),
                new Enum("Work", INT_WORK),
                new Enum("Fax", INT_FAX),
                new Enum("Pager", INT_PAGER),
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
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType newInstance() {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialPhoneTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
