/*
 * XML Type:  initialTerminalTypeEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.0/enums
 * Java type: com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_0.enums;


/**
 * An XML initialTerminalTypeEnumType(@http://www.cibeg.com/esb/common/v5.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType.
 */
public interface InitialTerminalTypeEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialTerminalTypeEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("initialterminaltypeenumtypeff9atype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ADMIN_TERM = Enum.forString("AdminTerm");
    static final Enum ATM = Enum.forString("ATM");
    static final Enum POS = Enum.forString("POS");
    static final Enum CUSTOMER_DEVICE = Enum.forString("CustomerDevice");
    static final Enum ECR = Enum.forString("ECR");
    static final Enum DIAL_CASH = Enum.forString("DialCash");
    static final Enum TRAVELER_CHECK_DISPENSER = Enum.forString("TravelerCheckDispenser");
    static final Enum FUEL_PUMP = Enum.forString("FuelPump");
    static final Enum SCRIP_TERM = Enum.forString("ScripTerm");
    static final Enum COUPON_TERM = Enum.forString("CouponTerm");
    static final Enum TICKET_TERM = Enum.forString("TicketTerm");
    static final Enum POB_TERM = Enum.forString("POBTerm");
    static final Enum TELLER = Enum.forString("Teller");
    static final Enum UTILITY = Enum.forString("Utility");
    static final Enum VENDING = Enum.forString("Vending");
    static final Enum PAYMENT = Enum.forString("Payment");
    static final Enum VRU = Enum.forString("VRU");
    
    static final int INT_ADMIN_TERM = Enum.INT_ADMIN_TERM;
    static final int INT_ATM = Enum.INT_ATM;
    static final int INT_POS = Enum.INT_POS;
    static final int INT_CUSTOMER_DEVICE = Enum.INT_CUSTOMER_DEVICE;
    static final int INT_ECR = Enum.INT_ECR;
    static final int INT_DIAL_CASH = Enum.INT_DIAL_CASH;
    static final int INT_TRAVELER_CHECK_DISPENSER = Enum.INT_TRAVELER_CHECK_DISPENSER;
    static final int INT_FUEL_PUMP = Enum.INT_FUEL_PUMP;
    static final int INT_SCRIP_TERM = Enum.INT_SCRIP_TERM;
    static final int INT_COUPON_TERM = Enum.INT_COUPON_TERM;
    static final int INT_TICKET_TERM = Enum.INT_TICKET_TERM;
    static final int INT_POB_TERM = Enum.INT_POB_TERM;
    static final int INT_TELLER = Enum.INT_TELLER;
    static final int INT_UTILITY = Enum.INT_UTILITY;
    static final int INT_VENDING = Enum.INT_VENDING;
    static final int INT_PAYMENT = Enum.INT_PAYMENT;
    static final int INT_VRU = Enum.INT_VRU;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ADMIN_TERM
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
        
        static final int INT_ADMIN_TERM = 1;
        static final int INT_ATM = 2;
        static final int INT_POS = 3;
        static final int INT_CUSTOMER_DEVICE = 4;
        static final int INT_ECR = 5;
        static final int INT_DIAL_CASH = 6;
        static final int INT_TRAVELER_CHECK_DISPENSER = 7;
        static final int INT_FUEL_PUMP = 8;
        static final int INT_SCRIP_TERM = 9;
        static final int INT_COUPON_TERM = 10;
        static final int INT_TICKET_TERM = 11;
        static final int INT_POB_TERM = 12;
        static final int INT_TELLER = 13;
        static final int INT_UTILITY = 14;
        static final int INT_VENDING = 15;
        static final int INT_PAYMENT = 16;
        static final int INT_VRU = 17;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("AdminTerm", INT_ADMIN_TERM),
                new Enum("ATM", INT_ATM),
                new Enum("POS", INT_POS),
                new Enum("CustomerDevice", INT_CUSTOMER_DEVICE),
                new Enum("ECR", INT_ECR),
                new Enum("DialCash", INT_DIAL_CASH),
                new Enum("TravelerCheckDispenser", INT_TRAVELER_CHECK_DISPENSER),
                new Enum("FuelPump", INT_FUEL_PUMP),
                new Enum("ScripTerm", INT_SCRIP_TERM),
                new Enum("CouponTerm", INT_COUPON_TERM),
                new Enum("TicketTerm", INT_TICKET_TERM),
                new Enum("POBTerm", INT_POB_TERM),
                new Enum("Teller", INT_TELLER),
                new Enum("Utility", INT_UTILITY),
                new Enum("Vending", INT_VENDING),
                new Enum("Payment", INT_PAYMENT),
                new Enum("VRU", INT_VRU),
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
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTerminalTypeEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
