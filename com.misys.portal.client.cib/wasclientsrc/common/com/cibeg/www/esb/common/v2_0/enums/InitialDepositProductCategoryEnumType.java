/*
 * XML Type:  initialDepositProductCategoryEnumType
 * Namespace: http://www.cibeg.com/esb/common/v2.0/enums
 * Java type: com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v2_0.enums;


/**
 * An XML initialDepositProductCategoryEnumType(@http://www.cibeg.com/esb/common/v2.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType.
 */
public interface InitialDepositProductCategoryEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialDepositProductCategoryEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s9EF7521F06E64C94C70486983E70A409").resolveHandle("initialdepositproductcategoryenumtypea6fetype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum INDIVIDUAL = Enum.forString("Individual");
    static final Enum VIP = Enum.forString("VIP");
    static final Enum STAFF = Enum.forString("Staff");
    static final Enum OTHER_STAFF = Enum.forString("Other Staff");
    static final Enum CORPORATE = Enum.forString("Corporate");
    static final Enum BUSINESS = Enum.forString("Business");
    
    static final int INT_INDIVIDUAL = Enum.INT_INDIVIDUAL;
    static final int INT_VIP = Enum.INT_VIP;
    static final int INT_STAFF = Enum.INT_STAFF;
    static final int INT_OTHER_STAFF = Enum.INT_OTHER_STAFF;
    static final int INT_CORPORATE = Enum.INT_CORPORATE;
    static final int INT_BUSINESS = Enum.INT_BUSINESS;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_INDIVIDUAL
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
        
        static final int INT_INDIVIDUAL = 1;
        static final int INT_VIP = 2;
        static final int INT_STAFF = 3;
        static final int INT_OTHER_STAFF = 4;
        static final int INT_CORPORATE = 5;
        static final int INT_BUSINESS = 6;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Individual", INT_INDIVIDUAL),
                new Enum("VIP", INT_VIP),
                new Enum("Staff", INT_STAFF),
                new Enum("Other Staff", INT_OTHER_STAFF),
                new Enum("Corporate", INT_CORPORATE),
                new Enum("Business", INT_BUSINESS),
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
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType newInstance() {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialDepositProductCategoryEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
