/*
 * XML Type:  initialInterestFrequencyEnumType
 * Namespace: http://www.cibeg.com/esb/common/v7.0/enums
 * Java type: com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v7_0.enums;


/**
 * An XML initialInterestFrequencyEnumType(@http://www.cibeg.com/esb/common/v7.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType.
 */
public interface InitialInterestFrequencyEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialInterestFrequencyEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("initialinterestfrequencyenumtype7236type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ANNUALLY = Enum.forString("Annually");
    static final Enum BI_MONTHLY = Enum.forString("BiMonthly");
    static final Enum BIWEEKLY = Enum.forString("Biweekly");
    static final Enum DAILY = Enum.forString("Daily");
    static final Enum END_OF_MONTH = Enum.forString("EndOfMonth");
    static final Enum FOUR_WEEKS = Enum.forString("FourWeeks");
    static final Enum MONTHLY = Enum.forString("Monthly");
    static final Enum QUARTERLY = Enum.forString("Quarterly");
    static final Enum SEMI_ANNUALLY = Enum.forString("SemiAnnually");
    static final Enum TWICE_MONTHLY = Enum.forString("TwiceMonthly");
    static final Enum WEEKLY = Enum.forString("Weekly");
    
    static final int INT_ANNUALLY = Enum.INT_ANNUALLY;
    static final int INT_BI_MONTHLY = Enum.INT_BI_MONTHLY;
    static final int INT_BIWEEKLY = Enum.INT_BIWEEKLY;
    static final int INT_DAILY = Enum.INT_DAILY;
    static final int INT_END_OF_MONTH = Enum.INT_END_OF_MONTH;
    static final int INT_FOUR_WEEKS = Enum.INT_FOUR_WEEKS;
    static final int INT_MONTHLY = Enum.INT_MONTHLY;
    static final int INT_QUARTERLY = Enum.INT_QUARTERLY;
    static final int INT_SEMI_ANNUALLY = Enum.INT_SEMI_ANNUALLY;
    static final int INT_TWICE_MONTHLY = Enum.INT_TWICE_MONTHLY;
    static final int INT_WEEKLY = Enum.INT_WEEKLY;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ANNUALLY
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
        
        static final int INT_ANNUALLY = 1;
        static final int INT_BI_MONTHLY = 2;
        static final int INT_BIWEEKLY = 3;
        static final int INT_DAILY = 4;
        static final int INT_END_OF_MONTH = 5;
        static final int INT_FOUR_WEEKS = 6;
        static final int INT_MONTHLY = 7;
        static final int INT_QUARTERLY = 8;
        static final int INT_SEMI_ANNUALLY = 9;
        static final int INT_TWICE_MONTHLY = 10;
        static final int INT_WEEKLY = 11;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Annually", INT_ANNUALLY),
                new Enum("BiMonthly", INT_BI_MONTHLY),
                new Enum("Biweekly", INT_BIWEEKLY),
                new Enum("Daily", INT_DAILY),
                new Enum("EndOfMonth", INT_END_OF_MONTH),
                new Enum("FourWeeks", INT_FOUR_WEEKS),
                new Enum("Monthly", INT_MONTHLY),
                new Enum("Quarterly", INT_QUARTERLY),
                new Enum("SemiAnnually", INT_SEMI_ANNUALLY),
                new Enum("TwiceMonthly", INT_TWICE_MONTHLY),
                new Enum("Weekly", INT_WEEKLY),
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
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType newInstance() {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialInterestFrequencyEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
