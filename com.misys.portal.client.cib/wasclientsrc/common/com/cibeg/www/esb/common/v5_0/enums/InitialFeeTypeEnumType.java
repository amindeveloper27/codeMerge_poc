/*
 * XML Type:  initialFeeTypeEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.0/enums
 * Java type: com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_0.enums;


/**
 * An XML initialFeeTypeEnumType(@http://www.cibeg.com/esb/common/v5.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType.
 */
public interface InitialFeeTypeEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialFeeTypeEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("initialfeetypeenumtypeeca6type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum FOR_EX = Enum.forString("ForEx");
    static final Enum STOP_CHK = Enum.forString("StopChk");
    static final Enum LATE = Enum.forString("Late");
    static final Enum TRANSACTION = Enum.forString("Transaction");
    static final Enum INTERCHANGE = Enum.forString("Interchange");
    static final Enum SURCHARGE = Enum.forString("Surcharge");
    static final Enum MEMBERSHIP = Enum.forString("Membership");
    static final Enum OVERLIMIT = Enum.forString("Overlimit");
    static final Enum LOST_STOLEN = Enum.forString("LostStolen");
    static final Enum CARD_REPLACEMENT = Enum.forString("CardReplacement");
    static final Enum RETURNED_PAYMENT = Enum.forString("ReturnedPayment");
    static final Enum STATEMENT = Enum.forString("Statement");
    static final Enum CASH_ADV_FEE = Enum.forString("CashAdvFee");
    static final Enum PURCHASE = Enum.forString("Purchase");
    static final Enum LOAD_FEE = Enum.forString("LoadFee");
    static final Enum INACTIVITY = Enum.forString("Inactivity");
    static final Enum ACTIVATION = Enum.forString("Activation");
    static final Enum BALANCE_INQUIRY = Enum.forString("BalanceInquiry");
    static final Enum TOTAL_FEE = Enum.forString("TotalFee");
    static final Enum COURIER_FEES = Enum.forString("CourierFees");
    static final Enum CHEQUE_BOOK_CHARGES = Enum.forString("ChequeBookCharges");
    
    static final int INT_FOR_EX = Enum.INT_FOR_EX;
    static final int INT_STOP_CHK = Enum.INT_STOP_CHK;
    static final int INT_LATE = Enum.INT_LATE;
    static final int INT_TRANSACTION = Enum.INT_TRANSACTION;
    static final int INT_INTERCHANGE = Enum.INT_INTERCHANGE;
    static final int INT_SURCHARGE = Enum.INT_SURCHARGE;
    static final int INT_MEMBERSHIP = Enum.INT_MEMBERSHIP;
    static final int INT_OVERLIMIT = Enum.INT_OVERLIMIT;
    static final int INT_LOST_STOLEN = Enum.INT_LOST_STOLEN;
    static final int INT_CARD_REPLACEMENT = Enum.INT_CARD_REPLACEMENT;
    static final int INT_RETURNED_PAYMENT = Enum.INT_RETURNED_PAYMENT;
    static final int INT_STATEMENT = Enum.INT_STATEMENT;
    static final int INT_CASH_ADV_FEE = Enum.INT_CASH_ADV_FEE;
    static final int INT_PURCHASE = Enum.INT_PURCHASE;
    static final int INT_LOAD_FEE = Enum.INT_LOAD_FEE;
    static final int INT_INACTIVITY = Enum.INT_INACTIVITY;
    static final int INT_ACTIVATION = Enum.INT_ACTIVATION;
    static final int INT_BALANCE_INQUIRY = Enum.INT_BALANCE_INQUIRY;
    static final int INT_TOTAL_FEE = Enum.INT_TOTAL_FEE;
    static final int INT_COURIER_FEES = Enum.INT_COURIER_FEES;
    static final int INT_CHEQUE_BOOK_CHARGES = Enum.INT_CHEQUE_BOOK_CHARGES;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_FOR_EX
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
        
        static final int INT_FOR_EX = 1;
        static final int INT_STOP_CHK = 2;
        static final int INT_LATE = 3;
        static final int INT_TRANSACTION = 4;
        static final int INT_INTERCHANGE = 5;
        static final int INT_SURCHARGE = 6;
        static final int INT_MEMBERSHIP = 7;
        static final int INT_OVERLIMIT = 8;
        static final int INT_LOST_STOLEN = 9;
        static final int INT_CARD_REPLACEMENT = 10;
        static final int INT_RETURNED_PAYMENT = 11;
        static final int INT_STATEMENT = 12;
        static final int INT_CASH_ADV_FEE = 13;
        static final int INT_PURCHASE = 14;
        static final int INT_LOAD_FEE = 15;
        static final int INT_INACTIVITY = 16;
        static final int INT_ACTIVATION = 17;
        static final int INT_BALANCE_INQUIRY = 18;
        static final int INT_TOTAL_FEE = 19;
        static final int INT_COURIER_FEES = 20;
        static final int INT_CHEQUE_BOOK_CHARGES = 21;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("ForEx", INT_FOR_EX),
                new Enum("StopChk", INT_STOP_CHK),
                new Enum("Late", INT_LATE),
                new Enum("Transaction", INT_TRANSACTION),
                new Enum("Interchange", INT_INTERCHANGE),
                new Enum("Surcharge", INT_SURCHARGE),
                new Enum("Membership", INT_MEMBERSHIP),
                new Enum("Overlimit", INT_OVERLIMIT),
                new Enum("LostStolen", INT_LOST_STOLEN),
                new Enum("CardReplacement", INT_CARD_REPLACEMENT),
                new Enum("ReturnedPayment", INT_RETURNED_PAYMENT),
                new Enum("Statement", INT_STATEMENT),
                new Enum("CashAdvFee", INT_CASH_ADV_FEE),
                new Enum("Purchase", INT_PURCHASE),
                new Enum("LoadFee", INT_LOAD_FEE),
                new Enum("Inactivity", INT_INACTIVITY),
                new Enum("Activation", INT_ACTIVATION),
                new Enum("BalanceInquiry", INT_BALANCE_INQUIRY),
                new Enum("TotalFee", INT_TOTAL_FEE),
                new Enum("CourierFees", INT_COURIER_FEES),
                new Enum("ChequeBookCharges", INT_CHEQUE_BOOK_CHARGES),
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
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialFeeTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
