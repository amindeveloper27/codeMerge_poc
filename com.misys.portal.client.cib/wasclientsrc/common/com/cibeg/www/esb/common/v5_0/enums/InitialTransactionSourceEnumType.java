/*
 * XML Type:  initialTransactionSourceEnumType
 * Namespace: http://www.cibeg.com/esb/common/v5.0/enums
 * Java type: com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v5_0.enums;


/**
 * An XML initialTransactionSourceEnumType(@http://www.cibeg.com/esb/common/v5.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType.
 */
public interface InitialTransactionSourceEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialTransactionSourceEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("initialtransactionsourceenumtypee98dtype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ACH = Enum.forString("ACH");
    static final Enum ALL = Enum.forString("All");
    static final Enum ATM = Enum.forString("ATM");
    static final Enum HOME_BANK = Enum.forString("HomeBank");
    static final Enum POS = Enum.forString("POS");
    static final Enum TELLER = Enum.forString("Teller");
    static final Enum VRU = Enum.forString("VRU");
    
    static final int INT_ACH = Enum.INT_ACH;
    static final int INT_ALL = Enum.INT_ALL;
    static final int INT_ATM = Enum.INT_ATM;
    static final int INT_HOME_BANK = Enum.INT_HOME_BANK;
    static final int INT_POS = Enum.INT_POS;
    static final int INT_TELLER = Enum.INT_TELLER;
    static final int INT_VRU = Enum.INT_VRU;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ACH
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
        
        static final int INT_ACH = 1;
        static final int INT_ALL = 2;
        static final int INT_ATM = 3;
        static final int INT_HOME_BANK = 4;
        static final int INT_POS = 5;
        static final int INT_TELLER = 6;
        static final int INT_VRU = 7;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("ACH", INT_ACH),
                new Enum("All", INT_ALL),
                new Enum("ATM", INT_ATM),
                new Enum("HomeBank", INT_HOME_BANK),
                new Enum("POS", INT_POS),
                new Enum("Teller", INT_TELLER),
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
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType newInstance() {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v5_0.enums.InitialTransactionSourceEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
