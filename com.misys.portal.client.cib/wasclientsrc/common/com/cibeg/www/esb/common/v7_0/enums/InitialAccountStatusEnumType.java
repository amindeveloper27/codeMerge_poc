/*
 * XML Type:  initialAccountStatusEnumType
 * Namespace: http://www.cibeg.com/esb/common/v7.0/enums
 * Java type: com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v7_0.enums;


/**
 * An XML initialAccountStatusEnumType(@http://www.cibeg.com/esb/common/v7.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType.
 */
public interface InitialAccountStatusEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialAccountStatusEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("initialaccountstatusenumtyped769type");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ABANDONED = Enum.forString("Abandoned");
    static final Enum ACTIVE = Enum.forString("Active");
    static final Enum CHARGED_OFF = Enum.forString("ChargedOff");
    static final Enum CHARGE_OFF_IN_PROCESS = Enum.forString("ChargeOffInProcess");
    static final Enum CLOSED = Enum.forString("Closed");
    static final Enum CLOSING = Enum.forString("Closing");
    static final Enum DELINQUENT = Enum.forString("Delinquent");
    static final Enum DORMANT = Enum.forString("Dormant");
    static final Enum ESCHEAT = Enum.forString("Escheat");
    static final Enum FROZEN = Enum.forString("Frozen");
    static final Enum FUNDED = Enum.forString("Funded");
    static final Enum INACTIVE = Enum.forString("Inactive");
    static final Enum NOT_AVAIL = Enum.forString("NotAvail");
    static final Enum NOT_FUNDED = Enum.forString("NotFunded");
    static final Enum OPEN = Enum.forString("Open");
    static final Enum PAID_OFF = Enum.forString("PaidOff");
    static final Enum TERMINATED = Enum.forString("Terminated");
    static final Enum UNREEDEMED = Enum.forString("Unreedemed");
    
    static final int INT_ABANDONED = Enum.INT_ABANDONED;
    static final int INT_ACTIVE = Enum.INT_ACTIVE;
    static final int INT_CHARGED_OFF = Enum.INT_CHARGED_OFF;
    static final int INT_CHARGE_OFF_IN_PROCESS = Enum.INT_CHARGE_OFF_IN_PROCESS;
    static final int INT_CLOSED = Enum.INT_CLOSED;
    static final int INT_CLOSING = Enum.INT_CLOSING;
    static final int INT_DELINQUENT = Enum.INT_DELINQUENT;
    static final int INT_DORMANT = Enum.INT_DORMANT;
    static final int INT_ESCHEAT = Enum.INT_ESCHEAT;
    static final int INT_FROZEN = Enum.INT_FROZEN;
    static final int INT_FUNDED = Enum.INT_FUNDED;
    static final int INT_INACTIVE = Enum.INT_INACTIVE;
    static final int INT_NOT_AVAIL = Enum.INT_NOT_AVAIL;
    static final int INT_NOT_FUNDED = Enum.INT_NOT_FUNDED;
    static final int INT_OPEN = Enum.INT_OPEN;
    static final int INT_PAID_OFF = Enum.INT_PAID_OFF;
    static final int INT_TERMINATED = Enum.INT_TERMINATED;
    static final int INT_UNREEDEMED = Enum.INT_UNREEDEMED;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ABANDONED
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
        
        static final int INT_ABANDONED = 1;
        static final int INT_ACTIVE = 2;
        static final int INT_CHARGED_OFF = 3;
        static final int INT_CHARGE_OFF_IN_PROCESS = 4;
        static final int INT_CLOSED = 5;
        static final int INT_CLOSING = 6;
        static final int INT_DELINQUENT = 7;
        static final int INT_DORMANT = 8;
        static final int INT_ESCHEAT = 9;
        static final int INT_FROZEN = 10;
        static final int INT_FUNDED = 11;
        static final int INT_INACTIVE = 12;
        static final int INT_NOT_AVAIL = 13;
        static final int INT_NOT_FUNDED = 14;
        static final int INT_OPEN = 15;
        static final int INT_PAID_OFF = 16;
        static final int INT_TERMINATED = 17;
        static final int INT_UNREEDEMED = 18;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("Abandoned", INT_ABANDONED),
                new Enum("Active", INT_ACTIVE),
                new Enum("ChargedOff", INT_CHARGED_OFF),
                new Enum("ChargeOffInProcess", INT_CHARGE_OFF_IN_PROCESS),
                new Enum("Closed", INT_CLOSED),
                new Enum("Closing", INT_CLOSING),
                new Enum("Delinquent", INT_DELINQUENT),
                new Enum("Dormant", INT_DORMANT),
                new Enum("Escheat", INT_ESCHEAT),
                new Enum("Frozen", INT_FROZEN),
                new Enum("Funded", INT_FUNDED),
                new Enum("Inactive", INT_INACTIVE),
                new Enum("NotAvail", INT_NOT_AVAIL),
                new Enum("NotFunded", INT_NOT_FUNDED),
                new Enum("Open", INT_OPEN),
                new Enum("PaidOff", INT_PAID_OFF),
                new Enum("Terminated", INT_TERMINATED),
                new Enum("Unreedemed", INT_UNREEDEMED),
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
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType newInstance() {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialAccountStatusEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
