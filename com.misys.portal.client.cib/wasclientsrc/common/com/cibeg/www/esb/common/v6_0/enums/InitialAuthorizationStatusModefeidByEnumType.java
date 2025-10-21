/*
 * XML Type:  initialAuthorizationStatusModefeidByEnumType
 * Namespace: http://www.cibeg.com/esb/common/v6.0/enums
 * Java type: com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v6_0.enums;


/**
 * An XML initialAuthorizationStatusModefeidByEnumType(@http://www.cibeg.com/esb/common/v6.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType.
 */
public interface InitialAuthorizationStatusModefeidByEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialAuthorizationStatusModefeidByEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("initialauthorizationstatusmodefeidbyenumtypef348type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum BPP = Enum.forString("BPP");
    static final Enum BPPSR = Enum.forString("BPPSR");
    static final Enum BSP = Enum.forString("BSP");
    static final Enum BSPSR = Enum.forString("BSPSR");
    static final Enum CPP = Enum.forString("CPP");
    static final Enum CPPSR = Enum.forString("CPPSR");
    static final Enum CSP = Enum.forString("CSP");
    static final Enum CSPSR = Enum.forString("CSPSR");
    static final Enum CUSTOMER = Enum.forString("Customer");
    static final Enum FI = Enum.forString("FI");
    static final Enum PSP = Enum.forString("PSP");
    
    static final int INT_BPP = Enum.INT_BPP;
    static final int INT_BPPSR = Enum.INT_BPPSR;
    static final int INT_BSP = Enum.INT_BSP;
    static final int INT_BSPSR = Enum.INT_BSPSR;
    static final int INT_CPP = Enum.INT_CPP;
    static final int INT_CPPSR = Enum.INT_CPPSR;
    static final int INT_CSP = Enum.INT_CSP;
    static final int INT_CSPSR = Enum.INT_CSPSR;
    static final int INT_CUSTOMER = Enum.INT_CUSTOMER;
    static final int INT_FI = Enum.INT_FI;
    static final int INT_PSP = Enum.INT_PSP;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_BPP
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
        
        static final int INT_BPP = 1;
        static final int INT_BPPSR = 2;
        static final int INT_BSP = 3;
        static final int INT_BSPSR = 4;
        static final int INT_CPP = 5;
        static final int INT_CPPSR = 6;
        static final int INT_CSP = 7;
        static final int INT_CSPSR = 8;
        static final int INT_CUSTOMER = 9;
        static final int INT_FI = 10;
        static final int INT_PSP = 11;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("BPP", INT_BPP),
                new Enum("BPPSR", INT_BPPSR),
                new Enum("BSP", INT_BSP),
                new Enum("BSPSR", INT_BSPSR),
                new Enum("CPP", INT_CPP),
                new Enum("CPPSR", INT_CPPSR),
                new Enum("CSP", INT_CSP),
                new Enum("CSPSR", INT_CSPSR),
                new Enum("Customer", INT_CUSTOMER),
                new Enum("FI", INT_FI),
                new Enum("PSP", INT_PSP),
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
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType newInstance() {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialAuthorizationStatusModefeidByEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
