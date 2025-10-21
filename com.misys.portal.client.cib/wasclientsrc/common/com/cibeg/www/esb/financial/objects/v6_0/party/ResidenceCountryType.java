/*
 * XML Type:  ResidenceCountryType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML ResidenceCountryType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface ResidenceCountryType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ResidenceCountryType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("residencecountrytype90eftype");
    
    /**
     * Gets the "CountryCodeSource" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource.Enum getCountryCodeSource();
    
    /**
     * Gets (as xml) the "CountryCodeSource" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource xgetCountryCodeSource();
    
    /**
     * True if has "CountryCodeSource" element
     */
    boolean isSetCountryCodeSource();
    
    /**
     * Sets the "CountryCodeSource" element
     */
    void setCountryCodeSource(com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource.Enum countryCodeSource);
    
    /**
     * Sets (as xml) the "CountryCodeSource" element
     */
    void xsetCountryCodeSource(com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource countryCodeSource);
    
    /**
     * Unsets the "CountryCodeSource" element
     */
    void unsetCountryCodeSource();
    
    /**
     * Gets the "CountryCodeValue" element
     */
    java.lang.String getCountryCodeValue();
    
    /**
     * Gets (as xml) the "CountryCodeValue" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C2Type xgetCountryCodeValue();
    
    /**
     * Sets the "CountryCodeValue" element
     */
    void setCountryCodeValue(java.lang.String countryCodeValue);
    
    /**
     * Sets (as xml) the "CountryCodeValue" element
     */
    void xsetCountryCodeValue(com.cibeg.www.esb.common.v6_0.simpletypes.C2Type countryCodeValue);
    
    /**
     * An XML CountryCodeSource(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType$CountryCodeSource.
     */
    public interface CountryCodeSource extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CountryCodeSource.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("countrycodesourcea435elemtype");
        
        org.apache.xmlbeans.StringEnumAbstractBase enumValue();
        void set(org.apache.xmlbeans.StringEnumAbstractBase e);
        
        static final Enum FIPS_10 = Enum.forString("FIPS-10");
        static final Enum ISO_3166_ALPHA_2 = Enum.forString("ISO3166-Alpha-2");
        static final Enum ISO_3166_ALPHA_3 = Enum.forString("ISO3166-Alpha-3");
        static final Enum ISO_3166_NUMERIC = Enum.forString("ISO3166-Numeric");
        static final Enum ITU_E_164 = Enum.forString("ITU-E.164");
        static final Enum STANAG_1059 = Enum.forString("STANAG-1059");
        
        static final int INT_FIPS_10 = Enum.INT_FIPS_10;
        static final int INT_ISO_3166_ALPHA_2 = Enum.INT_ISO_3166_ALPHA_2;
        static final int INT_ISO_3166_ALPHA_3 = Enum.INT_ISO_3166_ALPHA_3;
        static final int INT_ISO_3166_NUMERIC = Enum.INT_ISO_3166_NUMERIC;
        static final int INT_ITU_E_164 = Enum.INT_ITU_E_164;
        static final int INT_STANAG_1059 = Enum.INT_STANAG_1059;
        
        /**
         * Enumeration value class for com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType$CountryCodeSource.
         * These enum values can be used as follows:
         * <pre>
         * enum.toString(); // returns the string value of the enum
         * enum.intValue(); // returns an int value, useful for switches
         * // e.g., case Enum.INT_FIPS_10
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
            
            static final int INT_FIPS_10 = 1;
            static final int INT_ISO_3166_ALPHA_2 = 2;
            static final int INT_ISO_3166_ALPHA_3 = 3;
            static final int INT_ISO_3166_NUMERIC = 4;
            static final int INT_ITU_E_164 = 5;
            static final int INT_STANAG_1059 = 6;
            
            public static final org.apache.xmlbeans.StringEnumAbstractBase.Table table =
                new org.apache.xmlbeans.StringEnumAbstractBase.Table
            (
                new Enum[]
                {
                    new Enum("FIPS-10", INT_FIPS_10),
                    new Enum("ISO3166-Alpha-2", INT_ISO_3166_ALPHA_2),
                    new Enum("ISO3166-Alpha-3", INT_ISO_3166_ALPHA_3),
                    new Enum("ISO3166-Numeric", INT_ISO_3166_NUMERIC),
                    new Enum("ITU-E.164", INT_ITU_E_164),
                    new Enum("STANAG-1059", INT_STANAG_1059),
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
            public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource newInstance() {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType.CountryCodeSource) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.ResidenceCountryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
