/*
 * XML Type:  initialDecisionReasonEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.0/enums
 * Java type: com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_0.enums;


/**
 * An XML initialDecisionReasonEnumType(@http://www.cibeg.com/esb/common/v5.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType.
 */
public interface InitialDecisionReasonEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialDecisionReasonEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("initialdecisionreasonenumtype0cb0type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum RCC = Enum.forString("RCC");
    static final Enum CIS = Enum.forString("CIS");
    static final Enum SHR = Enum.forString("SHR");
    static final Enum RBP = Enum.forString("RBP");
    static final Enum SSC = Enum.forString("SSC");
    static final Enum RTB = Enum.forString("RTB");
    static final Enum CWM = Enum.forString("CWM");
    static final Enum CDU = Enum.forString("CDU");
    static final Enum RIN = Enum.forString("RIN");
    static final Enum RYB = Enum.forString("RYB");
    static final Enum SFI = Enum.forString("SFI");
    static final Enum SSV = Enum.forString("SSV");
    static final Enum RPC = Enum.forString("RPC");
    static final Enum ANO = Enum.forString("ANO");
    static final Enum RWA = Enum.forString("RWA");
    static final Enum DHL = Enum.forString("DHL");
    
    static final int INT_RCC = Enum.INT_RCC;
    static final int INT_CIS = Enum.INT_CIS;
    static final int INT_SHR = Enum.INT_SHR;
    static final int INT_RBP = Enum.INT_RBP;
    static final int INT_SSC = Enum.INT_SSC;
    static final int INT_RTB = Enum.INT_RTB;
    static final int INT_CWM = Enum.INT_CWM;
    static final int INT_CDU = Enum.INT_CDU;
    static final int INT_RIN = Enum.INT_RIN;
    static final int INT_RYB = Enum.INT_RYB;
    static final int INT_SFI = Enum.INT_SFI;
    static final int INT_SSV = Enum.INT_SSV;
    static final int INT_RPC = Enum.INT_RPC;
    static final int INT_ANO = Enum.INT_ANO;
    static final int INT_RWA = Enum.INT_RWA;
    static final int INT_DHL = Enum.INT_DHL;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_RCC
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
        
        static final int INT_RCC = 1;
        static final int INT_CIS = 2;
        static final int INT_SHR = 3;
        static final int INT_RBP = 4;
        static final int INT_SSC = 5;
        static final int INT_RTB = 6;
        static final int INT_CWM = 7;
        static final int INT_CDU = 8;
        static final int INT_RIN = 9;
        static final int INT_RYB = 10;
        static final int INT_SFI = 11;
        static final int INT_SSV = 12;
        static final int INT_RPC = 13;
        static final int INT_ANO = 14;
        static final int INT_RWA = 15;
        static final int INT_DHL = 16;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("RCC", INT_RCC),
                new Enum("CIS", INT_CIS),
                new Enum("SHR", INT_SHR),
                new Enum("RBP", INT_RBP),
                new Enum("SSC", INT_SSC),
                new Enum("RTB", INT_RTB),
                new Enum("CWM", INT_CWM),
                new Enum("CDU", INT_CDU),
                new Enum("RIN", INT_RIN),
                new Enum("RYB", INT_RYB),
                new Enum("SFI", INT_SFI),
                new Enum("SSV", INT_SSV),
                new Enum("RPC", INT_RPC),
                new Enum("ANO", INT_ANO),
                new Enum("RWA", INT_RWA),
                new Enum("DHL", INT_DHL),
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
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialDecisionReasonEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
