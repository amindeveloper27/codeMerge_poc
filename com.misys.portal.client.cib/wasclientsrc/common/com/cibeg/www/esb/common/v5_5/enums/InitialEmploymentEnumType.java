/*
 * XML Type:  initialEmploymentEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.5/enums
 * Java type: com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_5.enums;


/**
 * An XML initialEmploymentEnumType(@http://www.cibeg.com/esb/common/v5.5/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType.
 */
public interface InitialEmploymentEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialEmploymentEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("initialemploymentenumtype6d49type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum CASUAL = Enum.forString("Casual");
    static final Enum CONTRACT = Enum.forString("Contract");
    static final Enum FULL = Enum.forString("Full");
    static final Enum PART_TIME = Enum.forString("PartTime");
    static final Enum ST_3 = Enum.forString("ST3");
    static final Enum UNE = Enum.forString("UNE");
    static final Enum CCL = Enum.forString("CCL");
    static final Enum RTR = Enum.forString("RTR");
    static final Enum SE_1 = Enum.forString("SE1");
    static final Enum SE_2 = Enum.forString("SE2");
    static final Enum SEU = Enum.forString("SEU");
    static final Enum ST_1 = Enum.forString("ST1");
    static final Enum ST_2 = Enum.forString("ST2");
    static final Enum STS = Enum.forString("STS");
    static final Enum STU = Enum.forString("STU");
    static final Enum FL = Enum.forString("FL");
    static final Enum PRF = Enum.forString("PRF");
    static final Enum SE_3 = Enum.forString("SE3");
    static final Enum STC = Enum.forString("STC");
    static final Enum STF = Enum.forString("STF");
    static final Enum SEC = Enum.forString("SEC");
    
    static final int INT_CASUAL = Enum.INT_CASUAL;
    static final int INT_CONTRACT = Enum.INT_CONTRACT;
    static final int INT_FULL = Enum.INT_FULL;
    static final int INT_PART_TIME = Enum.INT_PART_TIME;
    static final int INT_ST_3 = Enum.INT_ST_3;
    static final int INT_UNE = Enum.INT_UNE;
    static final int INT_CCL = Enum.INT_CCL;
    static final int INT_RTR = Enum.INT_RTR;
    static final int INT_SE_1 = Enum.INT_SE_1;
    static final int INT_SE_2 = Enum.INT_SE_2;
    static final int INT_SEU = Enum.INT_SEU;
    static final int INT_ST_1 = Enum.INT_ST_1;
    static final int INT_ST_2 = Enum.INT_ST_2;
    static final int INT_STS = Enum.INT_STS;
    static final int INT_STU = Enum.INT_STU;
    static final int INT_FL = Enum.INT_FL;
    static final int INT_PRF = Enum.INT_PRF;
    static final int INT_SE_3 = Enum.INT_SE_3;
    static final int INT_STC = Enum.INT_STC;
    static final int INT_STF = Enum.INT_STF;
    static final int INT_SEC = Enum.INT_SEC;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_CASUAL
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
        
        static final int INT_CASUAL = 1;
        static final int INT_CONTRACT = 2;
        static final int INT_FULL = 3;
        static final int INT_PART_TIME = 4;
        static final int INT_ST_3 = 5;
        static final int INT_UNE = 6;
        static final int INT_CCL = 7;
        static final int INT_RTR = 8;
        static final int INT_SE_1 = 9;
        static final int INT_SE_2 = 10;
        static final int INT_SEU = 11;
        static final int INT_ST_1 = 12;
        static final int INT_ST_2 = 13;
        static final int INT_STS = 14;
        static final int INT_STU = 15;
        static final int INT_FL = 16;
        static final int INT_PRF = 17;
        static final int INT_SE_3 = 18;
        static final int INT_STC = 19;
        static final int INT_STF = 20;
        static final int INT_SEC = 21;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Casual", INT_CASUAL),
                new Enum("Contract", INT_CONTRACT),
                new Enum("Full", INT_FULL),
                new Enum("PartTime", INT_PART_TIME),
                new Enum("ST3", INT_ST_3),
                new Enum("UNE", INT_UNE),
                new Enum("CCL", INT_CCL),
                new Enum("RTR", INT_RTR),
                new Enum("SE1", INT_SE_1),
                new Enum("SE2", INT_SE_2),
                new Enum("SEU", INT_SEU),
                new Enum("ST1", INT_ST_1),
                new Enum("ST2", INT_ST_2),
                new Enum("STS", INT_STS),
                new Enum("STU", INT_STU),
                new Enum("FL", INT_FL),
                new Enum("PRF", INT_PRF),
                new Enum("SE3", INT_SE_3),
                new Enum("STC", INT_STC),
                new Enum("STF", INT_STF),
                new Enum("SEC", INT_SEC),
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
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialEmploymentEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
