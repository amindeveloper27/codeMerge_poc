/*
 * XML Type:  initialScheduleTypeOpenEnum
 * Namespace: http://www.cibeg.com/esb/common/v6.0/enums
 * Java type: com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v6_0.enums;


/**
 * An XML initialScheduleTypeOpenEnum(@http://www.cibeg.com/esb/common/v6.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum.
 */
public interface InitialScheduleTypeOpenEnum extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialScheduleTypeOpenEnum.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("initialscheduletypeopenenum6790type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum A = Enum.forString("A");
    static final Enum P = Enum.forString("P");
    static final Enum I = Enum.forString("I");
    static final Enum C = Enum.forString("C");
    static final Enum M = Enum.forString("M");
    static final Enum D = Enum.forString("D");
    static final Enum F = Enum.forString("F");
    static final Enum N = Enum.forString("N");
    static final Enum K = Enum.forString("K");
    static final Enum R = Enum.forString("R");
    static final Enum PC = Enum.forString("PC");
    static final Enum PCI = Enum.forString("PCI");
    static final Enum PI = Enum.forString("PI");
    static final Enum PIC = Enum.forString("PIC");
    static final Enum IC = Enum.forString("IC");
    static final Enum ICF = Enum.forString("ICF");
    static final Enum ICP = Enum.forString("ICP");
    static final Enum IF = Enum.forString("IF");
    static final Enum IFC = Enum.forString("IFC");
    static final Enum IP = Enum.forString("IP");
    static final Enum IPC = Enum.forString("IPC");
    static final Enum CF = Enum.forString("CF");
    static final Enum CFI = Enum.forString("CFI");
    static final Enum CI = Enum.forString("CI");
    static final Enum CIF = Enum.forString("CIF");
    static final Enum CIP = Enum.forString("CIP");
    static final Enum CP = Enum.forString("CP");
    static final Enum CPI = Enum.forString("CPI");
    static final Enum FC = Enum.forString("FC");
    static final Enum FCI = Enum.forString("FCI");
    static final Enum FI = Enum.forString("FI");
    static final Enum FIC = Enum.forString("FIC");
    static final Enum NF = Enum.forString("NF");
    static final Enum PF = Enum.forString("PF");
    static final Enum PIN = Enum.forString("PIN");
    static final Enum B = Enum.forString("B");
    
    static final int INT_A = Enum.INT_A;
    static final int INT_P = Enum.INT_P;
    static final int INT_I = Enum.INT_I;
    static final int INT_C = Enum.INT_C;
    static final int INT_M = Enum.INT_M;
    static final int INT_D = Enum.INT_D;
    static final int INT_F = Enum.INT_F;
    static final int INT_N = Enum.INT_N;
    static final int INT_K = Enum.INT_K;
    static final int INT_R = Enum.INT_R;
    static final int INT_PC = Enum.INT_PC;
    static final int INT_PCI = Enum.INT_PCI;
    static final int INT_PI = Enum.INT_PI;
    static final int INT_PIC = Enum.INT_PIC;
    static final int INT_IC = Enum.INT_IC;
    static final int INT_ICF = Enum.INT_ICF;
    static final int INT_ICP = Enum.INT_ICP;
    static final int INT_IF = Enum.INT_IF;
    static final int INT_IFC = Enum.INT_IFC;
    static final int INT_IP = Enum.INT_IP;
    static final int INT_IPC = Enum.INT_IPC;
    static final int INT_CF = Enum.INT_CF;
    static final int INT_CFI = Enum.INT_CFI;
    static final int INT_CI = Enum.INT_CI;
    static final int INT_CIF = Enum.INT_CIF;
    static final int INT_CIP = Enum.INT_CIP;
    static final int INT_CP = Enum.INT_CP;
    static final int INT_CPI = Enum.INT_CPI;
    static final int INT_FC = Enum.INT_FC;
    static final int INT_FCI = Enum.INT_FCI;
    static final int INT_FI = Enum.INT_FI;
    static final int INT_FIC = Enum.INT_FIC;
    static final int INT_NF = Enum.INT_NF;
    static final int INT_PF = Enum.INT_PF;
    static final int INT_PIN = Enum.INT_PIN;
    static final int INT_B = Enum.INT_B;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_A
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
        
        static final int INT_A = 1;
        static final int INT_P = 2;
        static final int INT_I = 3;
        static final int INT_C = 4;
        static final int INT_M = 5;
        static final int INT_D = 6;
        static final int INT_F = 7;
        static final int INT_N = 8;
        static final int INT_K = 9;
        static final int INT_R = 10;
        static final int INT_PC = 11;
        static final int INT_PCI = 12;
        static final int INT_PI = 13;
        static final int INT_PIC = 14;
        static final int INT_IC = 15;
        static final int INT_ICF = 16;
        static final int INT_ICP = 17;
        static final int INT_IF = 18;
        static final int INT_IFC = 19;
        static final int INT_IP = 20;
        static final int INT_IPC = 21;
        static final int INT_CF = 22;
        static final int INT_CFI = 23;
        static final int INT_CI = 24;
        static final int INT_CIF = 25;
        static final int INT_CIP = 26;
        static final int INT_CP = 27;
        static final int INT_CPI = 28;
        static final int INT_FC = 29;
        static final int INT_FCI = 30;
        static final int INT_FI = 31;
        static final int INT_FIC = 32;
        static final int INT_NF = 33;
        static final int INT_PF = 34;
        static final int INT_PIN = 35;
        static final int INT_B = 36;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("A", INT_A),
                new Enum("P", INT_P),
                new Enum("I", INT_I),
                new Enum("C", INT_C),
                new Enum("M", INT_M),
                new Enum("D", INT_D),
                new Enum("F", INT_F),
                new Enum("N", INT_N),
                new Enum("K", INT_K),
                new Enum("R", INT_R),
                new Enum("PC", INT_PC),
                new Enum("PCI", INT_PCI),
                new Enum("PI", INT_PI),
                new Enum("PIC", INT_PIC),
                new Enum("IC", INT_IC),
                new Enum("ICF", INT_ICF),
                new Enum("ICP", INT_ICP),
                new Enum("IF", INT_IF),
                new Enum("IFC", INT_IFC),
                new Enum("IP", INT_IP),
                new Enum("IPC", INT_IPC),
                new Enum("CF", INT_CF),
                new Enum("CFI", INT_CFI),
                new Enum("CI", INT_CI),
                new Enum("CIF", INT_CIF),
                new Enum("CIP", INT_CIP),
                new Enum("CP", INT_CP),
                new Enum("CPI", INT_CPI),
                new Enum("FC", INT_FC),
                new Enum("FCI", INT_FCI),
                new Enum("FI", INT_FI),
                new Enum("FIC", INT_FIC),
                new Enum("NF", INT_NF),
                new Enum("PF", INT_PF),
                new Enum("PIN", INT_PIN),
                new Enum("B", INT_B),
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
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum newInstance() {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialScheduleTypeOpenEnum) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
