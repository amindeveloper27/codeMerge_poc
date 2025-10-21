/*
 * XML Type:  initialIncotermsOpenEnum
 * Namespace: http://www.cibeg.com/esb/common/v5.5/enums
 * Java type: com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_5.enums;


/**
 * An XML initialIncotermsOpenEnum(@http://www.cibeg.com/esb/common/v5.5/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum.
 */
public interface InitialIncotermsOpenEnum extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialIncotermsOpenEnum.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("initialincotermsopenenum59e5type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum EXW = Enum.forString("EXW");
    static final Enum FCA = Enum.forString("FCA");
    static final Enum FAS = Enum.forString("FAS");
    static final Enum FOB = Enum.forString("FOB");
    static final Enum CFR = Enum.forString("CFR");
    static final Enum CIF = Enum.forString("CIF");
    static final Enum CPT = Enum.forString("CPT");
    static final Enum CIP = Enum.forString("CIP");
    static final Enum DAF = Enum.forString("DAF");
    static final Enum DES = Enum.forString("DES");
    static final Enum DEQ = Enum.forString("DEQ");
    static final Enum DDU = Enum.forString("DDU");
    static final Enum DDP = Enum.forString("DDP");
    
    static final int INT_EXW = Enum.INT_EXW;
    static final int INT_FCA = Enum.INT_FCA;
    static final int INT_FAS = Enum.INT_FAS;
    static final int INT_FOB = Enum.INT_FOB;
    static final int INT_CFR = Enum.INT_CFR;
    static final int INT_CIF = Enum.INT_CIF;
    static final int INT_CPT = Enum.INT_CPT;
    static final int INT_CIP = Enum.INT_CIP;
    static final int INT_DAF = Enum.INT_DAF;
    static final int INT_DES = Enum.INT_DES;
    static final int INT_DEQ = Enum.INT_DEQ;
    static final int INT_DDU = Enum.INT_DDU;
    static final int INT_DDP = Enum.INT_DDP;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_EXW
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
        
        static final int INT_EXW = 1;
        static final int INT_FCA = 2;
        static final int INT_FAS = 3;
        static final int INT_FOB = 4;
        static final int INT_CFR = 5;
        static final int INT_CIF = 6;
        static final int INT_CPT = 7;
        static final int INT_CIP = 8;
        static final int INT_DAF = 9;
        static final int INT_DES = 10;
        static final int INT_DEQ = 11;
        static final int INT_DDU = 12;
        static final int INT_DDP = 13;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("EXW", INT_EXW),
                new Enum("FCA", INT_FCA),
                new Enum("FAS", INT_FAS),
                new Enum("FOB", INT_FOB),
                new Enum("CFR", INT_CFR),
                new Enum("CIF", INT_CIF),
                new Enum("CPT", INT_CPT),
                new Enum("CIP", INT_CIP),
                new Enum("DAF", INT_DAF),
                new Enum("DES", INT_DES),
                new Enum("DEQ", INT_DEQ),
                new Enum("DDU", INT_DDU),
                new Enum("DDP", INT_DDP),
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
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum newInstance() {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialIncotermsOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
