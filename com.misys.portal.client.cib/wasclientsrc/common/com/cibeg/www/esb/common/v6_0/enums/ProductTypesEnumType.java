/*
 * XML Type:  ProductTypesEnumType
 * Namespace: http://www.cibeg.com/esb/common/v6.0/enums
 * Java type: com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v6_0.enums;


/**
 * An XML ProductTypesEnumType(@http://www.cibeg.com/esb/common/v6.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType.
 */
public interface ProductTypesEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProductTypesEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("producttypesenumtype9db9type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum CASA = Enum.forString("CASA");
    static final Enum LOAN = Enum.forString("LOAN");
    static final Enum CERT_DEPOSIT = Enum.forString("CertDeposit");
    static final Enum TIME_DEPOSIT = Enum.forString("TimeDeposit");
    static final Enum MORTGAGE = Enum.forString("Mortgage");
    static final Enum CREDIT_CARD = Enum.forString("CreditCard");
    static final Enum DEBIT_CARD = Enum.forString("DebitCard");
    static final Enum FUNDS = Enum.forString("Funds");
    static final Enum CARDS = Enum.forString("Cards");
    static final Enum LM = Enum.forString("LM");
    static final Enum DEPOSIT = Enum.forString("Deposit");
    static final Enum ALL = Enum.forString("ALL");
    static final Enum PREPAID = Enum.forString("Prepaid");
    static final Enum SYNDICATE_LOAN = Enum.forString("SyndicateLoan");
    static final Enum ALL_LOANS = Enum.forString("ALL-Loans");
    
    static final int INT_CASA = Enum.INT_CASA;
    static final int INT_LOAN = Enum.INT_LOAN;
    static final int INT_CERT_DEPOSIT = Enum.INT_CERT_DEPOSIT;
    static final int INT_TIME_DEPOSIT = Enum.INT_TIME_DEPOSIT;
    static final int INT_MORTGAGE = Enum.INT_MORTGAGE;
    static final int INT_CREDIT_CARD = Enum.INT_CREDIT_CARD;
    static final int INT_DEBIT_CARD = Enum.INT_DEBIT_CARD;
    static final int INT_FUNDS = Enum.INT_FUNDS;
    static final int INT_CARDS = Enum.INT_CARDS;
    static final int INT_LM = Enum.INT_LM;
    static final int INT_DEPOSIT = Enum.INT_DEPOSIT;
    static final int INT_ALL = Enum.INT_ALL;
    static final int INT_PREPAID = Enum.INT_PREPAID;
    static final int INT_SYNDICATE_LOAN = Enum.INT_SYNDICATE_LOAN;
    static final int INT_ALL_LOANS = Enum.INT_ALL_LOANS;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_CASA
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
        
        static final int INT_CASA = 1;
        static final int INT_LOAN = 2;
        static final int INT_CERT_DEPOSIT = 3;
        static final int INT_TIME_DEPOSIT = 4;
        static final int INT_MORTGAGE = 5;
        static final int INT_CREDIT_CARD = 6;
        static final int INT_DEBIT_CARD = 7;
        static final int INT_FUNDS = 8;
        static final int INT_CARDS = 9;
        static final int INT_LM = 10;
        static final int INT_DEPOSIT = 11;
        static final int INT_ALL = 12;
        static final int INT_PREPAID = 13;
        static final int INT_SYNDICATE_LOAN = 14;
        static final int INT_ALL_LOANS = 15;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("CASA", INT_CASA),
                new Enum("LOAN", INT_LOAN),
                new Enum("CertDeposit", INT_CERT_DEPOSIT),
                new Enum("TimeDeposit", INT_TIME_DEPOSIT),
                new Enum("Mortgage", INT_MORTGAGE),
                new Enum("CreditCard", INT_CREDIT_CARD),
                new Enum("DebitCard", INT_DEBIT_CARD),
                new Enum("Funds", INT_FUNDS),
                new Enum("Cards", INT_CARDS),
                new Enum("LM", INT_LM),
                new Enum("Deposit", INT_DEPOSIT),
                new Enum("ALL", INT_ALL),
                new Enum("Prepaid", INT_PREPAID),
                new Enum("SyndicateLoan", INT_SYNDICATE_LOAN),
                new Enum("ALL-Loans", INT_ALL_LOANS),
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
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType newInstance() {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v6_0.enums.ProductTypesEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
