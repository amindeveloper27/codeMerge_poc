/*
 * XML Type:  AccountInterestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.commontypes;


/**
 * An XML AccountInterestType(@http://www.cibeg.com/esb/financial/objects/v2.0/commontypes).
 *
 * This is a complex type.
 */
public interface AccountInterestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountInterestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s9EF7521F06E64C94C70486983E70A409").resolveHandle("accountinteresttypecc48type");
    
    /**
     * Gets the "IntFreq" element
     */
    java.lang.String getIntFreq();
    
    /**
     * Gets (as xml) the "IntFreq" element
     */
    com.cibeg.www.esb.common.v2_0.enums.InterestFrequencyOpenEnumType xgetIntFreq();
    
    /**
     * True if has "IntFreq" element
     */
    boolean isSetIntFreq();
    
    /**
     * Sets the "IntFreq" element
     */
    void setIntFreq(java.lang.String intFreq);
    
    /**
     * Sets (as xml) the "IntFreq" element
     */
    void xsetIntFreq(com.cibeg.www.esb.common.v2_0.enums.InterestFrequencyOpenEnumType intFreq);
    
    /**
     * Unsets the "IntFreq" element
     */
    void unsetIntFreq();
    
    /**
     * Gets the "IntRate" element
     */
    java.math.BigDecimal getIntRate();
    
    /**
     * Gets (as xml) the "IntRate" element
     */
    org.apache.xmlbeans.XmlDecimal xgetIntRate();
    
    /**
     * True if has "IntRate" element
     */
    boolean isSetIntRate();
    
    /**
     * Sets the "IntRate" element
     */
    void setIntRate(java.math.BigDecimal intRate);
    
    /**
     * Sets (as xml) the "IntRate" element
     */
    void xsetIntRate(org.apache.xmlbeans.XmlDecimal intRate);
    
    /**
     * Unsets the "IntRate" element
     */
    void unsetIntRate();
    
    /**
     * Gets the "IntRateType" element
     */
    java.lang.String getIntRateType();
    
    /**
     * Gets (as xml) the "IntRateType" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.C15Type xgetIntRateType();
    
    /**
     * True if has "IntRateType" element
     */
    boolean isSetIntRateType();
    
    /**
     * Sets the "IntRateType" element
     */
    void setIntRateType(java.lang.String intRateType);
    
    /**
     * Sets (as xml) the "IntRateType" element
     */
    void xsetIntRateType(com.cibeg.www.esb.common.v2_0.simpletypes.C15Type intRateType);
    
    /**
     * Unsets the "IntRateType" element
     */
    void unsetIntRateType();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
