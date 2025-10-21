/*
 * XML Type:  initialDailyAccrualOpenEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.0/enums
 * Java type: com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_0.enums;


/**
 * An XML initialDailyAccrualOpenEnumType(@http://www.cibeg.com/esb/common/v5.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType.
 */
public interface InitialDailyAccrualOpenEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialDailyAccrualOpenEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("initialdailyaccrualopenenumtype67f0type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ACTUAL_365 = Enum.forString("Actual365");
    static final Enum ACTUAL_366 = Enum.forString("Actual366");
    static final Enum STANDARD_360 = Enum.forString("Standard360");
    static final Enum A = Enum.forString("A");
    static final Enum B = Enum.forString("B");
    static final Enum C = Enum.forString("C");
    static final Enum D = Enum.forString("D");
    static final Enum E = Enum.forString("E");
    static final Enum F = Enum.forString("F");
    static final Enum S = Enum.forString("S");
    static final Enum A_1 = Enum.forString("A1");
    static final Enum A_2 = Enum.forString("A2");
    static final Enum F_1 = Enum.forString("F1");
    static final Enum F_2 = Enum.forString("F2");
    static final Enum GENERAL = Enum.forString("GENERAL");
    static final Enum NONE = Enum.forString("NONE");
    
    static final int INT_ACTUAL_365 = Enum.INT_ACTUAL_365;
    static final int INT_ACTUAL_366 = Enum.INT_ACTUAL_366;
    static final int INT_STANDARD_360 = Enum.INT_STANDARD_360;
    static final int INT_A = Enum.INT_A;
    static final int INT_B = Enum.INT_B;
    static final int INT_C = Enum.INT_C;
    static final int INT_D = Enum.INT_D;
    static final int INT_E = Enum.INT_E;
    static final int INT_F = Enum.INT_F;
    static final int INT_S = Enum.INT_S;
    static final int INT_A_1 = Enum.INT_A_1;
    static final int INT_A_2 = Enum.INT_A_2;
    static final int INT_F_1 = Enum.INT_F_1;
    static final int INT_F_2 = Enum.INT_F_2;
    static final int INT_GENERAL = Enum.INT_GENERAL;
    static final int INT_NONE = Enum.INT_NONE;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ACTUAL_365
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
        
        static final int INT_ACTUAL_365 = 1;
        static final int INT_ACTUAL_366 = 2;
        static final int INT_STANDARD_360 = 3;
        static final int INT_A = 4;
        static final int INT_B = 5;
        static final int INT_C = 6;
        static final int INT_D = 7;
        static final int INT_E = 8;
        static final int INT_F = 9;
        static final int INT_S = 10;
        static final int INT_A_1 = 11;
        static final int INT_A_2 = 12;
        static final int INT_F_1 = 13;
        static final int INT_F_2 = 14;
        static final int INT_GENERAL = 15;
        static final int INT_NONE = 16;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Actual365", INT_ACTUAL_365),
                new Enum("Actual366", INT_ACTUAL_366),
                new Enum("Standard360", INT_STANDARD_360),
                new Enum("A", INT_A),
                new Enum("B", INT_B),
                new Enum("C", INT_C),
                new Enum("D", INT_D),
                new Enum("E", INT_E),
                new Enum("F", INT_F),
                new Enum("S", INT_S),
                new Enum("A1", INT_A_1),
                new Enum("A2", INT_A_2),
                new Enum("F1", INT_F_1),
                new Enum("F2", INT_F_2),
                new Enum("GENERAL", INT_GENERAL),
                new Enum("NONE", INT_NONE),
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
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDailyAccrualOpenEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
