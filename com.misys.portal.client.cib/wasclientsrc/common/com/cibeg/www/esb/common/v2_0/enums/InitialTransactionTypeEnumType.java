/*
 * XML Type:  initialTransactionTypeEnumType
 * Namespace: http://www.cibeg.com/esb/common/v2.0/enums
 * Java type: com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v2_0.enums;


/**
 * An XML initialTransactionTypeEnumType(@http://www.cibeg.com/esb/common/v2.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType.
 */
public interface InitialTransactionTypeEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialTransactionTypeEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s9EF7521F06E64C94C70486983E70A409").resolveHandle("initialtransactiontypeenumtypeaa4btype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ADJUSTMENT = Enum.forString("Adjustment");
    static final Enum ADVANCE = Enum.forString("Advance");
    static final Enum CREDIT = Enum.forString("Credit");
    static final Enum DEBIT = Enum.forString("Debit");
    static final Enum DEPOSIT = Enum.forString("Deposit");
    static final Enum CARDLESS_DEPOSIT = Enum.forString("Cardless-Deposit");
    static final Enum DISPURSE = Enum.forString("Dispurse");
    static final Enum DIVIDEND = Enum.forString("Dividend");
    static final Enum FEE = Enum.forString("Fee");
    static final Enum INTEREST = Enum.forString("Interest");
    static final Enum PAYMENT = Enum.forString("Payment");
    static final Enum PURCHASE = Enum.forString("Purchase");
    static final Enum REDEEM = Enum.forString("Redeem");
    static final Enum RETURN = Enum.forString("Return");
    static final Enum SELL = Enum.forString("Sell");
    static final Enum TAX = Enum.forString("Tax");
    static final Enum TRANSFER = Enum.forString("Transfer");
    static final Enum WITHDRAWAL = Enum.forString("Withdrawal");
    static final Enum VOID = Enum.forString("Void");
    static final Enum BUY = Enum.forString("Buy");
    static final Enum HOLD = Enum.forString("Hold");
    static final Enum VALUE = Enum.forString("value");
    static final Enum POSTING = Enum.forString("Posting");
    
    static final int INT_ADJUSTMENT = Enum.INT_ADJUSTMENT;
    static final int INT_ADVANCE = Enum.INT_ADVANCE;
    static final int INT_CREDIT = Enum.INT_CREDIT;
    static final int INT_DEBIT = Enum.INT_DEBIT;
    static final int INT_DEPOSIT = Enum.INT_DEPOSIT;
    static final int INT_CARDLESS_DEPOSIT = Enum.INT_CARDLESS_DEPOSIT;
    static final int INT_DISPURSE = Enum.INT_DISPURSE;
    static final int INT_DIVIDEND = Enum.INT_DIVIDEND;
    static final int INT_FEE = Enum.INT_FEE;
    static final int INT_INTEREST = Enum.INT_INTEREST;
    static final int INT_PAYMENT = Enum.INT_PAYMENT;
    static final int INT_PURCHASE = Enum.INT_PURCHASE;
    static final int INT_REDEEM = Enum.INT_REDEEM;
    static final int INT_RETURN = Enum.INT_RETURN;
    static final int INT_SELL = Enum.INT_SELL;
    static final int INT_TAX = Enum.INT_TAX;
    static final int INT_TRANSFER = Enum.INT_TRANSFER;
    static final int INT_WITHDRAWAL = Enum.INT_WITHDRAWAL;
    static final int INT_VOID = Enum.INT_VOID;
    static final int INT_BUY = Enum.INT_BUY;
    static final int INT_HOLD = Enum.INT_HOLD;
    static final int INT_VALUE = Enum.INT_VALUE;
    static final int INT_POSTING = Enum.INT_POSTING;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ADJUSTMENT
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
        
        static final int INT_ADJUSTMENT = 1;
        static final int INT_ADVANCE = 2;
        static final int INT_CREDIT = 3;
        static final int INT_DEBIT = 4;
        static final int INT_DEPOSIT = 5;
        static final int INT_CARDLESS_DEPOSIT = 6;
        static final int INT_DISPURSE = 7;
        static final int INT_DIVIDEND = 8;
        static final int INT_FEE = 9;
        static final int INT_INTEREST = 10;
        static final int INT_PAYMENT = 11;
        static final int INT_PURCHASE = 12;
        static final int INT_REDEEM = 13;
        static final int INT_RETURN = 14;
        static final int INT_SELL = 15;
        static final int INT_TAX = 16;
        static final int INT_TRANSFER = 17;
        static final int INT_WITHDRAWAL = 18;
        static final int INT_VOID = 19;
        static final int INT_BUY = 20;
        static final int INT_HOLD = 21;
        static final int INT_VALUE = 22;
        static final int INT_POSTING = 23;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Adjustment", INT_ADJUSTMENT),
                new Enum("Advance", INT_ADVANCE),
                new Enum("Credit", INT_CREDIT),
                new Enum("Debit", INT_DEBIT),
                new Enum("Deposit", INT_DEPOSIT),
                new Enum("Cardless-Deposit", INT_CARDLESS_DEPOSIT),
                new Enum("Dispurse", INT_DISPURSE),
                new Enum("Dividend", INT_DIVIDEND),
                new Enum("Fee", INT_FEE),
                new Enum("Interest", INT_INTEREST),
                new Enum("Payment", INT_PAYMENT),
                new Enum("Purchase", INT_PURCHASE),
                new Enum("Redeem", INT_REDEEM),
                new Enum("Return", INT_RETURN),
                new Enum("Sell", INT_SELL),
                new Enum("Tax", INT_TAX),
                new Enum("Transfer", INT_TRANSFER),
                new Enum("Withdrawal", INT_WITHDRAWAL),
                new Enum("Void", INT_VOID),
                new Enum("Buy", INT_BUY),
                new Enum("Hold", INT_HOLD),
                new Enum("value", INT_VALUE),
                new Enum("Posting", INT_POSTING),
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
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType newInstance() {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v2_0.enums.InitialTransactionTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
