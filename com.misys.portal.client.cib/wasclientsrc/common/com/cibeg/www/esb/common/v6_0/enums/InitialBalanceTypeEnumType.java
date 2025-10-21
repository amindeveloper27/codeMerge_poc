/*
 * XML Type:  initialBalanceTypeEnumType
 * Namespace: http://www.cibeg.com/esb/common/v6.0/enums
 * Java type: com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v6_0.enums;


/**
 * An XML initialBalanceTypeEnumType(@http://www.cibeg.com/esb/common/v6.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType.
 */
public interface InitialBalanceTypeEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialBalanceTypeEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("initialbalancetypeenumtypeea11type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum LEDGER = Enum.forString("Ledger");
    static final Enum OPENING_LEDGER = Enum.forString("OpeningLedger");
    static final Enum CLOSING_LEDGER = Enum.forString("ClosingLedger");
    static final Enum MIN_LEDGER = Enum.forString("MinLedger");
    static final Enum AVG_LEDGER = Enum.forString("AvgLedger");
    static final Enum AVAIL = Enum.forString("Avail");
    static final Enum CURRENT = Enum.forString("Current");
    static final Enum OUTSTANDING = Enum.forString("Outstanding");
    static final Enum OPENING_OUTSTANDING = Enum.forString("OpeningOutstanding");
    static final Enum CLOSING_OUTSTANDING = Enum.forString("ClosingOutstanding");
    static final Enum PRINCIPAL = Enum.forString("Principal");
    static final Enum ESCROW = Enum.forString("Escrow");
    static final Enum AVAIL_CREDIT = Enum.forString("AvailCredit");
    static final Enum CREDIT_LIMIT = Enum.forString("CreditLimit");
    static final Enum PAYOFF_AMT = Enum.forString("PayoffAmt");
    static final Enum CREDIT_HELD = Enum.forString("CreditHeld");
    static final Enum DEBIT_HELD = Enum.forString("DebitHeld");
    static final Enum TOTAL_HELD = Enum.forString("TotalHeld");
    static final Enum RWD_REG = Enum.forString("RwdReg");
    static final Enum RWD_BONUS = Enum.forString("RwdBonus");
    
    static final int INT_LEDGER = Enum.INT_LEDGER;
    static final int INT_OPENING_LEDGER = Enum.INT_OPENING_LEDGER;
    static final int INT_CLOSING_LEDGER = Enum.INT_CLOSING_LEDGER;
    static final int INT_MIN_LEDGER = Enum.INT_MIN_LEDGER;
    static final int INT_AVG_LEDGER = Enum.INT_AVG_LEDGER;
    static final int INT_AVAIL = Enum.INT_AVAIL;
    static final int INT_CURRENT = Enum.INT_CURRENT;
    static final int INT_OUTSTANDING = Enum.INT_OUTSTANDING;
    static final int INT_OPENING_OUTSTANDING = Enum.INT_OPENING_OUTSTANDING;
    static final int INT_CLOSING_OUTSTANDING = Enum.INT_CLOSING_OUTSTANDING;
    static final int INT_PRINCIPAL = Enum.INT_PRINCIPAL;
    static final int INT_ESCROW = Enum.INT_ESCROW;
    static final int INT_AVAIL_CREDIT = Enum.INT_AVAIL_CREDIT;
    static final int INT_CREDIT_LIMIT = Enum.INT_CREDIT_LIMIT;
    static final int INT_PAYOFF_AMT = Enum.INT_PAYOFF_AMT;
    static final int INT_CREDIT_HELD = Enum.INT_CREDIT_HELD;
    static final int INT_DEBIT_HELD = Enum.INT_DEBIT_HELD;
    static final int INT_TOTAL_HELD = Enum.INT_TOTAL_HELD;
    static final int INT_RWD_REG = Enum.INT_RWD_REG;
    static final int INT_RWD_BONUS = Enum.INT_RWD_BONUS;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_LEDGER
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
        
        static final int INT_LEDGER = 1;
        static final int INT_OPENING_LEDGER = 2;
        static final int INT_CLOSING_LEDGER = 3;
        static final int INT_MIN_LEDGER = 4;
        static final int INT_AVG_LEDGER = 5;
        static final int INT_AVAIL = 6;
        static final int INT_CURRENT = 7;
        static final int INT_OUTSTANDING = 8;
        static final int INT_OPENING_OUTSTANDING = 9;
        static final int INT_CLOSING_OUTSTANDING = 10;
        static final int INT_PRINCIPAL = 11;
        static final int INT_ESCROW = 12;
        static final int INT_AVAIL_CREDIT = 13;
        static final int INT_CREDIT_LIMIT = 14;
        static final int INT_PAYOFF_AMT = 15;
        static final int INT_CREDIT_HELD = 16;
        static final int INT_DEBIT_HELD = 17;
        static final int INT_TOTAL_HELD = 18;
        static final int INT_RWD_REG = 19;
        static final int INT_RWD_BONUS = 20;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Ledger", INT_LEDGER),
                new Enum("OpeningLedger", INT_OPENING_LEDGER),
                new Enum("ClosingLedger", INT_CLOSING_LEDGER),
                new Enum("MinLedger", INT_MIN_LEDGER),
                new Enum("AvgLedger", INT_AVG_LEDGER),
                new Enum("Avail", INT_AVAIL),
                new Enum("Current", INT_CURRENT),
                new Enum("Outstanding", INT_OUTSTANDING),
                new Enum("OpeningOutstanding", INT_OPENING_OUTSTANDING),
                new Enum("ClosingOutstanding", INT_CLOSING_OUTSTANDING),
                new Enum("Principal", INT_PRINCIPAL),
                new Enum("Escrow", INT_ESCROW),
                new Enum("AvailCredit", INT_AVAIL_CREDIT),
                new Enum("CreditLimit", INT_CREDIT_LIMIT),
                new Enum("PayoffAmt", INT_PAYOFF_AMT),
                new Enum("CreditHeld", INT_CREDIT_HELD),
                new Enum("DebitHeld", INT_DEBIT_HELD),
                new Enum("TotalHeld", INT_TOTAL_HELD),
                new Enum("RwdReg", INT_RWD_REG),
                new Enum("RwdBonus", INT_RWD_BONUS),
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
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType newInstance() {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.InitialBalanceTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
