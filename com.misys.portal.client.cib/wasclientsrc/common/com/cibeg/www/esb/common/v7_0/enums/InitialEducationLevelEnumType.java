/*
 * XML Type:  initialEducationLevelEnumType
 * Namespace: http://www.cibeg.com/esb/common/v7.0/enums
 * Java type: com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v7_0.enums;


/**
 * An XML initialEducationLevelEnumType(@http://www.cibeg.com/esb/common/v7.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType.
 */
public interface InitialEducationLevelEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialEducationLevelEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("initialeducationlevelenumtype5db6type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum DIPLOMA = Enum.forString("Diploma");
    static final Enum HIGH_SCHOOL = Enum.forString("High School");
    static final Enum MASTERS = Enum.forString("Masters");
    static final Enum MILITARY_ACADEMY = Enum.forString("Military Academy");
    static final Enum NAVY_ACADEMY = Enum.forString("Navy Academy");
    static final Enum NO_HIGH_SCHOOL = Enum.forString("No High School");
    static final Enum PH_D = Enum.forString("Ph.d.");
    static final Enum POLICE_ACADEMY = Enum.forString("Police Academy");
    static final Enum UNIVERSITY = Enum.forString("University");
    
    static final int INT_DIPLOMA = Enum.INT_DIPLOMA;
    static final int INT_HIGH_SCHOOL = Enum.INT_HIGH_SCHOOL;
    static final int INT_MASTERS = Enum.INT_MASTERS;
    static final int INT_MILITARY_ACADEMY = Enum.INT_MILITARY_ACADEMY;
    static final int INT_NAVY_ACADEMY = Enum.INT_NAVY_ACADEMY;
    static final int INT_NO_HIGH_SCHOOL = Enum.INT_NO_HIGH_SCHOOL;
    static final int INT_PH_D = Enum.INT_PH_D;
    static final int INT_POLICE_ACADEMY = Enum.INT_POLICE_ACADEMY;
    static final int INT_UNIVERSITY = Enum.INT_UNIVERSITY;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_DIPLOMA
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
        
        static final int INT_DIPLOMA = 1;
        static final int INT_HIGH_SCHOOL = 2;
        static final int INT_MASTERS = 3;
        static final int INT_MILITARY_ACADEMY = 4;
        static final int INT_NAVY_ACADEMY = 5;
        static final int INT_NO_HIGH_SCHOOL = 6;
        static final int INT_PH_D = 7;
        static final int INT_POLICE_ACADEMY = 8;
        static final int INT_UNIVERSITY = 9;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Diploma", INT_DIPLOMA),
                new Enum("High School", INT_HIGH_SCHOOL),
                new Enum("Masters", INT_MASTERS),
                new Enum("Military Academy", INT_MILITARY_ACADEMY),
                new Enum("Navy Academy", INT_NAVY_ACADEMY),
                new Enum("No High School", INT_NO_HIGH_SCHOOL),
                new Enum("Ph.d.", INT_PH_D),
                new Enum("Police Academy", INT_POLICE_ACADEMY),
                new Enum("University", INT_UNIVERSITY),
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
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType newInstance() {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialEducationLevelEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
