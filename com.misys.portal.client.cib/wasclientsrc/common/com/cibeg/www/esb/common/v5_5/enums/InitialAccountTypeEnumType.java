/*
 * XML Type:  initialAccountTypeEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.5/enums
 * Java type: com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_5.enums;


/**
 * An XML initialAccountTypeEnumType(@http://www.cibeg.com/esb/common/v5.5/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType.
 */
public interface InitialAccountTypeEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialAccountTypeEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("initialaccounttypeenumtype60e4type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum DDA = Enum.forString("DDA");
    static final Enum SDA = Enum.forString("SDA");
    static final Enum CCA = Enum.forString("CCA");
    static final Enum EQU = Enum.forString("EQU");
    static final Enum ILA = Enum.forString("ILA");
    static final Enum CLA = Enum.forString("CLA");
    static final Enum CDA = Enum.forString("CDA");
    static final Enum LOC = Enum.forString("LOC");
    static final Enum MLA = Enum.forString("MLA");
    static final Enum MMA = Enum.forString("MMA");
    static final Enum CMA = Enum.forString("CMA");
    static final Enum INV = Enum.forString("INV");
    static final Enum IRA = Enum.forString("IRA");
    static final Enum PBA = Enum.forString("PBA");
    static final Enum GLA = Enum.forString("GLA");
    static final Enum IRL = Enum.forString("IRL");
    static final Enum PPA = Enum.forString("PPA");
    static final Enum RWD = Enum.forString("RWD");
    static final Enum INTERNAL = Enum.forString("INTERNAL,");
    static final Enum CORPORATE = Enum.forString("CORPORATE");
    static final Enum INDIVIDUAL = Enum.forString("INDIVIDUAL.");
    
    static final int INT_DDA = Enum.INT_DDA;
    static final int INT_SDA = Enum.INT_SDA;
    static final int INT_CCA = Enum.INT_CCA;
    static final int INT_EQU = Enum.INT_EQU;
    static final int INT_ILA = Enum.INT_ILA;
    static final int INT_CLA = Enum.INT_CLA;
    static final int INT_CDA = Enum.INT_CDA;
    static final int INT_LOC = Enum.INT_LOC;
    static final int INT_MLA = Enum.INT_MLA;
    static final int INT_MMA = Enum.INT_MMA;
    static final int INT_CMA = Enum.INT_CMA;
    static final int INT_INV = Enum.INT_INV;
    static final int INT_IRA = Enum.INT_IRA;
    static final int INT_PBA = Enum.INT_PBA;
    static final int INT_GLA = Enum.INT_GLA;
    static final int INT_IRL = Enum.INT_IRL;
    static final int INT_PPA = Enum.INT_PPA;
    static final int INT_RWD = Enum.INT_RWD;
    static final int INT_INTERNAL = Enum.INT_INTERNAL;
    static final int INT_CORPORATE = Enum.INT_CORPORATE;
    static final int INT_INDIVIDUAL = Enum.INT_INDIVIDUAL;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_DDA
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
        
        static final int INT_DDA = 1;
        static final int INT_SDA = 2;
        static final int INT_CCA = 3;
        static final int INT_EQU = 4;
        static final int INT_ILA = 5;
        static final int INT_CLA = 6;
        static final int INT_CDA = 7;
        static final int INT_LOC = 8;
        static final int INT_MLA = 9;
        static final int INT_MMA = 10;
        static final int INT_CMA = 11;
        static final int INT_INV = 12;
        static final int INT_IRA = 13;
        static final int INT_PBA = 14;
        static final int INT_GLA = 15;
        static final int INT_IRL = 16;
        static final int INT_PPA = 17;
        static final int INT_RWD = 18;
        static final int INT_INTERNAL = 19;
        static final int INT_CORPORATE = 20;
        static final int INT_INDIVIDUAL = 21;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("DDA", INT_DDA),
                new Enum("SDA", INT_SDA),
                new Enum("CCA", INT_CCA),
                new Enum("EQU", INT_EQU),
                new Enum("ILA", INT_ILA),
                new Enum("CLA", INT_CLA),
                new Enum("CDA", INT_CDA),
                new Enum("LOC", INT_LOC),
                new Enum("MLA", INT_MLA),
                new Enum("MMA", INT_MMA),
                new Enum("CMA", INT_CMA),
                new Enum("INV", INT_INV),
                new Enum("IRA", INT_IRA),
                new Enum("PBA", INT_PBA),
                new Enum("GLA", INT_GLA),
                new Enum("IRL", INT_IRL),
                new Enum("PPA", INT_PPA),
                new Enum("RWD", INT_RWD),
                new Enum("INTERNAL,", INT_INTERNAL),
                new Enum("CORPORATE", INT_CORPORATE),
                new Enum("INDIVIDUAL.", INT_INDIVIDUAL),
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
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_5.enums.InitialAccountTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
