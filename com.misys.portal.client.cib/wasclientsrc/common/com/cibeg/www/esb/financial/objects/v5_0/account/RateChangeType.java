/*
 * XML Type:  RateChangeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account;


/**
 * An XML RateChangeType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public interface RateChangeType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RateChangeType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("ratechangetypea4d5type");
    
    /**
     * Gets the "RateChangeFreq" element
     */
    java.lang.String getRateChangeFreq();
    
    /**
     * Gets (as xml) the "RateChangeFreq" element
     */
    com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType xgetRateChangeFreq();
    
    /**
     * True if has "RateChangeFreq" element
     */
    boolean isSetRateChangeFreq();
    
    /**
     * Sets the "RateChangeFreq" element
     */
    void setRateChangeFreq(java.lang.String rateChangeFreq);
    
    /**
     * Sets (as xml) the "RateChangeFreq" element
     */
    void xsetRateChangeFreq(com.cibeg.www.esb.common.v5_0.enums.RateChangeFreqOpenEnumType rateChangeFreq);
    
    /**
     * Unsets the "RateChangeFreq" element
     */
    void unsetRateChangeFreq();
    
    /**
     * Gets the "RateChangeLimit" element
     */
    long getRateChangeLimit();
    
    /**
     * Gets (as xml) the "RateChangeLimit" element
     */
    org.apache.xmlbeans.XmlLong xgetRateChangeLimit();
    
    /**
     * True if has "RateChangeLimit" element
     */
    boolean isSetRateChangeLimit();
    
    /**
     * Sets the "RateChangeLimit" element
     */
    void setRateChangeLimit(long rateChangeLimit);
    
    /**
     * Sets (as xml) the "RateChangeLimit" element
     */
    void xsetRateChangeLimit(org.apache.xmlbeans.XmlLong rateChangeLimit);
    
    /**
     * Unsets the "RateChangeLimit" element
     */
    void unsetRateChangeLimit();
    
    /**
     * Gets the "RateChangeVar" element
     */
    java.math.BigDecimal getRateChangeVar();
    
    /**
     * Gets (as xml) the "RateChangeVar" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type xgetRateChangeVar();
    
    /**
     * True if has "RateChangeVar" element
     */
    boolean isSetRateChangeVar();
    
    /**
     * Sets the "RateChangeVar" element
     */
    void setRateChangeVar(java.math.BigDecimal rateChangeVar);
    
    /**
     * Sets (as xml) the "RateChangeVar" element
     */
    void xsetRateChangeVar(com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type rateChangeVar);
    
    /**
     * Unsets the "RateChangeVar" element
     */
    void unsetRateChangeVar();
    
    /**
     * Gets the "BackDateAllowInd" element
     */
    boolean getBackDateAllowInd();
    
    /**
     * Gets (as xml) the "BackDateAllowInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetBackDateAllowInd();
    
    /**
     * True if has "BackDateAllowInd" element
     */
    boolean isSetBackDateAllowInd();
    
    /**
     * Sets the "BackDateAllowInd" element
     */
    void setBackDateAllowInd(boolean backDateAllowInd);
    
    /**
     * Sets (as xml) the "BackDateAllowInd" element
     */
    void xsetBackDateAllowInd(org.apache.xmlbeans.XmlBoolean backDateAllowInd);
    
    /**
     * Unsets the "BackDateAllowInd" element
     */
    void unsetBackDateAllowInd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
