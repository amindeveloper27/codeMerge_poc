/*
 * XML Type:  BusinessDaysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.corprateloans;


/**
 * An XML BusinessDaysType(@http://www.cibeg.com/esb/financial/objects/v5.5/corprateloans).
 *
 * This is a complex type.
 */
public interface BusinessDaysType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BusinessDaysType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("businessdaystypecbcdtype");
    
    /**
     * Gets array of all "CountryCode" elements
     */
    java.lang.String[] getCountryCodeArray();
    
    /**
     * Gets ith "CountryCode" element
     */
    java.lang.String getCountryCodeArray(int i);
    
    /**
     * Gets (as xml) array of all "CountryCode" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type[] xgetCountryCodeArray();
    
    /**
     * Gets (as xml) ith "CountryCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetCountryCodeArray(int i);
    
    /**
     * Returns number of "CountryCode" element
     */
    int sizeOfCountryCodeArray();
    
    /**
     * Sets array of all "CountryCode" element
     */
    void setCountryCodeArray(java.lang.String[] countryCodeArray);
    
    /**
     * Sets ith "CountryCode" element
     */
    void setCountryCodeArray(int i, java.lang.String countryCode);
    
    /**
     * Sets (as xml) array of all "CountryCode" element
     */
    void xsetCountryCodeArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type[] countryCodeArray);
    
    /**
     * Sets (as xml) ith "CountryCode" element
     */
    void xsetCountryCodeArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type countryCode);
    
    /**
     * Inserts the value as the ith "CountryCode" element
     */
    void insertCountryCode(int i, java.lang.String countryCode);
    
    /**
     * Appends the value as the last "CountryCode" element
     */
    void addCountryCode(java.lang.String countryCode);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CountryCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type insertNewCountryCode(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CountryCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type addNewCountryCode();
    
    /**
     * Removes the ith "CountryCode" element
     */
    void removeCountryCode(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.corprateloans.BusinessDaysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
