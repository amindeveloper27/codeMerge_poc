/*
 * XML Type:  initialOccupationalStatEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.5/enums
 * Java type: com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_5.enums;


/**
 * An XML initialOccupationalStatEnumType(@http://www.cibeg.com/esb/common/v5.5/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType.
 */
public interface InitialOccupationalStatEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialOccupationalStatEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("initialoccupationalstatenumtype1e8btype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum CHILD = Enum.forString("Child");
    static final Enum STUDENT = Enum.forString("Student");
    static final Enum STUDENT_POST_GRADUATE = Enum.forString("Student Post Graduate");
    static final Enum SELF_EMPLOYED = Enum.forString("Self-Employed");
    static final Enum EMPLOYED = Enum.forString("Employed");
    static final Enum RETIRED = Enum.forString("Retired");
    static final Enum PERMANENT_EMPLOYER = Enum.forString("Permanent Employer");
    static final Enum UNEMPLOYED = Enum.forString("Unemployed");
    static final Enum HIRED = Enum.forString("Hired");
    static final Enum CONTRACTED = Enum.forString("Contracted");
    static final Enum GOVERNMENT_SERVICE = Enum.forString("Government Service");
    static final Enum HOUSEWIFE = Enum.forString("Housewife");
    static final Enum OTHER = Enum.forString("Other");
    
    static final int INT_CHILD = Enum.INT_CHILD;
    static final int INT_STUDENT = Enum.INT_STUDENT;
    static final int INT_STUDENT_POST_GRADUATE = Enum.INT_STUDENT_POST_GRADUATE;
    static final int INT_SELF_EMPLOYED = Enum.INT_SELF_EMPLOYED;
    static final int INT_EMPLOYED = Enum.INT_EMPLOYED;
    static final int INT_RETIRED = Enum.INT_RETIRED;
    static final int INT_PERMANENT_EMPLOYER = Enum.INT_PERMANENT_EMPLOYER;
    static final int INT_UNEMPLOYED = Enum.INT_UNEMPLOYED;
    static final int INT_HIRED = Enum.INT_HIRED;
    static final int INT_CONTRACTED = Enum.INT_CONTRACTED;
    static final int INT_GOVERNMENT_SERVICE = Enum.INT_GOVERNMENT_SERVICE;
    static final int INT_HOUSEWIFE = Enum.INT_HOUSEWIFE;
    static final int INT_OTHER = Enum.INT_OTHER;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_CHILD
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
        
        static final int INT_CHILD = 1;
        static final int INT_STUDENT = 2;
        static final int INT_STUDENT_POST_GRADUATE = 3;
        static final int INT_SELF_EMPLOYED = 4;
        static final int INT_EMPLOYED = 5;
        static final int INT_RETIRED = 6;
        static final int INT_PERMANENT_EMPLOYER = 7;
        static final int INT_UNEMPLOYED = 8;
        static final int INT_HIRED = 9;
        static final int INT_CONTRACTED = 10;
        static final int INT_GOVERNMENT_SERVICE = 11;
        static final int INT_HOUSEWIFE = 12;
        static final int INT_OTHER = 13;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Child", INT_CHILD),
                new Enum("Student", INT_STUDENT),
                new Enum("Student Post Graduate", INT_STUDENT_POST_GRADUATE),
                new Enum("Self-Employed", INT_SELF_EMPLOYED),
                new Enum("Employed", INT_EMPLOYED),
                new Enum("Retired", INT_RETIRED),
                new Enum("Permanent Employer", INT_PERMANENT_EMPLOYER),
                new Enum("Unemployed", INT_UNEMPLOYED),
                new Enum("Hired", INT_HIRED),
                new Enum("Contracted", INT_CONTRACTED),
                new Enum("Government Service", INT_GOVERNMENT_SERVICE),
                new Enum("Housewife", INT_HOUSEWIFE),
                new Enum("Other", INT_OTHER),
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
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialOccupationalStatEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
