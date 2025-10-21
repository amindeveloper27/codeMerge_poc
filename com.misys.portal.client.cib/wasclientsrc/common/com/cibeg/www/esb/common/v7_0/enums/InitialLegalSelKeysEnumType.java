/*
 * XML Type:  initialLegalSelKeysEnumType
 * Namespace: http://www.cibeg.com/esb/common/v7.0/enums
 * Java type: com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v7_0.enums;


/**
 * An XML initialLegalSelKeysEnumType(@http://www.cibeg.com/esb/common/v7.0/enums).
 *
 * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType.
 */
public interface InitialLegalSelKeysEnumType extends org.apache.xmlbeans.XmlString
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitialLegalSelKeysEnumType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("initiallegalselkeysenumtype329dtype");
    
    org.apache.xmlbeans.StringEnumAbstractBase enumValue();
    void set(org.apache.xmlbeans.StringEnumAbstractBase e);
    
    static final Enum ALN_REGN_NB = Enum.forString("AlnRegnNb");
    static final Enum BEI = Enum.forString("BEI");
    static final Enum BIC = Enum.forString("BIC");
    static final Enum BIRTH_CERTIFICATE = Enum.forString("BirthCertificate");
    static final Enum BK_PTY_ID = Enum.forString("BkPtyId");
    static final Enum DRVRS_LIC_NB = Enum.forString("DrvrsLicNb");
    static final Enum DUNS = Enum.forString("DUNS");
    static final Enum EANGLN = Enum.forString("EANGLN");
    static final Enum HEALTH_CARD = Enum.forString("HealthCard");
    static final Enum IBEI = Enum.forString("IBEI");
    static final Enum IDNTY_CARD_NB = Enum.forString("IdntyCardNb");
    static final Enum MERCHANT_ID = Enum.forString("MerchantId");
    static final Enum MILITARY = Enum.forString("Military");
    static final Enum MPLYR_ID_NB = Enum.forString("MplyrIdNb");
    static final Enum NINO = Enum.forString("NINO");
    static final Enum NRA_BUSINESS = Enum.forString("NRABusiness");
    static final Enum NRA_PERSONAL = Enum.forString("NRAPersonal");
    static final Enum OTHER = Enum.forString("Other");
    static final Enum PASSBOOK = Enum.forString("Passbook");
    static final Enum PERMANENT_RESIDENCE = Enum.forString("PermanentResidence");
    static final Enum PRTRY_ID = Enum.forString("PrtryId");
    static final Enum PSPT_NB = Enum.forString("PsptNb");
    static final Enum RETIREMENT = Enum.forString("Retirement");
    static final Enum SCL_SCTY_NB = Enum.forString("SclSctyNb");
    static final Enum TAX_ID_NB = Enum.forString("TaxIdNb");
    static final Enum USCHU = Enum.forString("USCHU");
    static final Enum VOTER_REGISTRATION = Enum.forString("VoterRegistration");
    
    static final int INT_ALN_REGN_NB = Enum.INT_ALN_REGN_NB;
    static final int INT_BEI = Enum.INT_BEI;
    static final int INT_BIC = Enum.INT_BIC;
    static final int INT_BIRTH_CERTIFICATE = Enum.INT_BIRTH_CERTIFICATE;
    static final int INT_BK_PTY_ID = Enum.INT_BK_PTY_ID;
    static final int INT_DRVRS_LIC_NB = Enum.INT_DRVRS_LIC_NB;
    static final int INT_DUNS = Enum.INT_DUNS;
    static final int INT_EANGLN = Enum.INT_EANGLN;
    static final int INT_HEALTH_CARD = Enum.INT_HEALTH_CARD;
    static final int INT_IBEI = Enum.INT_IBEI;
    static final int INT_IDNTY_CARD_NB = Enum.INT_IDNTY_CARD_NB;
    static final int INT_MERCHANT_ID = Enum.INT_MERCHANT_ID;
    static final int INT_MILITARY = Enum.INT_MILITARY;
    static final int INT_MPLYR_ID_NB = Enum.INT_MPLYR_ID_NB;
    static final int INT_NINO = Enum.INT_NINO;
    static final int INT_NRA_BUSINESS = Enum.INT_NRA_BUSINESS;
    static final int INT_NRA_PERSONAL = Enum.INT_NRA_PERSONAL;
    static final int INT_OTHER = Enum.INT_OTHER;
    static final int INT_PASSBOOK = Enum.INT_PASSBOOK;
    static final int INT_PERMANENT_RESIDENCE = Enum.INT_PERMANENT_RESIDENCE;
    static final int INT_PRTRY_ID = Enum.INT_PRTRY_ID;
    static final int INT_PSPT_NB = Enum.INT_PSPT_NB;
    static final int INT_RETIREMENT = Enum.INT_RETIREMENT;
    static final int INT_SCL_SCTY_NB = Enum.INT_SCL_SCTY_NB;
    static final int INT_TAX_ID_NB = Enum.INT_TAX_ID_NB;
    static final int INT_USCHU = Enum.INT_USCHU;
    static final int INT_VOTER_REGISTRATION = Enum.INT_VOTER_REGISTRATION;
    
    /**
     * Enumeration value class for com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType.
     * These enum values can be used as follows:
     * <pre>
     * enum.toString(); // returns the string value of the enum
     * enum.intValue(); // returns an int value, useful for switches
     * // e.g., case Enum.INT_ALN_REGN_NB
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
        
        static final int INT_ALN_REGN_NB = 1;
        static final int INT_BEI = 2;
        static final int INT_BIC = 3;
        static final int INT_BIRTH_CERTIFICATE = 4;
        static final int INT_BK_PTY_ID = 5;
        static final int INT_DRVRS_LIC_NB = 6;
        static final int INT_DUNS = 7;
        static final int INT_EANGLN = 8;
        static final int INT_HEALTH_CARD = 9;
        static final int INT_IBEI = 10;
        static final int INT_IDNTY_CARD_NB = 11;
        static final int INT_MERCHANT_ID = 12;
        static final int INT_MILITARY = 13;
        static final int INT_MPLYR_ID_NB = 14;
        static final int INT_NINO = 15;
        static final int INT_NRA_BUSINESS = 16;
        static final int INT_NRA_PERSONAL = 17;
        static final int INT_OTHER = 18;
        static final int INT_PASSBOOK = 19;
        static final int INT_PERMANENT_RESIDENCE = 20;
        static final int INT_PRTRY_ID = 21;
        static final int INT_PSPT_NB = 22;
        static final int INT_RETIREMENT = 23;
        static final int INT_SCL_SCTY_NB = 24;
        static final int INT_TAX_ID_NB = 25;
        static final int INT_USCHU = 26;
        static final int INT_VOTER_REGISTRATION = 27;
        
        public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
            new org.apache.xmlbeans.StringEnumAbstractBase.Table
        (
            new Enum[]
            {
                new Enum("AlnRegnNb", INT_ALN_REGN_NB),
                new Enum("BEI", INT_BEI),
                new Enum("BIC", INT_BIC),
                new Enum("BirthCertificate", INT_BIRTH_CERTIFICATE),
                new Enum("BkPtyId", INT_BK_PTY_ID),
                new Enum("DrvrsLicNb", INT_DRVRS_LIC_NB),
                new Enum("DUNS", INT_DUNS),
                new Enum("EANGLN", INT_EANGLN),
                new Enum("HealthCard", INT_HEALTH_CARD),
                new Enum("IBEI", INT_IBEI),
                new Enum("IdntyCardNb", INT_IDNTY_CARD_NB),
                new Enum("MerchantId", INT_MERCHANT_ID),
                new Enum("Military", INT_MILITARY),
                new Enum("MplyrIdNb", INT_MPLYR_ID_NB),
                new Enum("NINO", INT_NINO),
                new Enum("NRABusiness", INT_NRA_BUSINESS),
                new Enum("NRAPersonal", INT_NRA_PERSONAL),
                new Enum("Other", INT_OTHER),
                new Enum("Passbook", INT_PASSBOOK),
                new Enum("PermanentResidence", INT_PERMANENT_RESIDENCE),
                new Enum("PrtryId", INT_PRTRY_ID),
                new Enum("PsptNb", INT_PSPT_NB),
                new Enum("Retirement", INT_RETIREMENT),
                new Enum("SclSctyNb", INT_SCL_SCTY_NB),
                new Enum("TaxIdNb", INT_TAX_ID_NB),
                new Enum("USCHU", INT_USCHU),
                new Enum("VoterRegistration", INT_VOTER_REGISTRATION),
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
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType newValue(java.lang.Object obj) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) type.newValue( obj ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType newInstance() {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v7_0.enums.InitialLegalSelKeysEnumType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
