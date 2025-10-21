/*
 * XML Type:  ChargeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments;


/**
 * An XML ChargeType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public interface ChargeType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChargeType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sDF872781B3DBA97D538428F91B02A57B").resolveHandle("chargetypeb944type");
    
    /**
     * Gets the "ChargeType" element
     */
    java.lang.String getChargeType();
    
    /**
     * Gets (as xml) the "ChargeType" element
     */
    org.apache.xmlbeans.XmlString xgetChargeType();
    
    /**
     * True if has "ChargeType" element
     */
    boolean isSetChargeType();
    
    /**
     * Sets the "ChargeType" element
     */
    void setChargeType(java.lang.String chargeType);
    
    /**
     * Sets (as xml) the "ChargeType" element
     */
    void xsetChargeType(org.apache.xmlbeans.XmlString chargeType);
    
    /**
     * Unsets the "ChargeType" element
     */
    void unsetChargeType();
    
    /**
     * Gets the "ChargeAmt" element
     */
    java.lang.String getChargeAmt();
    
    /**
     * Gets (as xml) the "ChargeAmt" element
     */
    org.apache.xmlbeans.XmlString xgetChargeAmt();
    
    /**
     * True if has "ChargeAmt" element
     */
    boolean isSetChargeAmt();
    
    /**
     * Sets the "ChargeAmt" element
     */
    void setChargeAmt(java.lang.String chargeAmt);
    
    /**
     * Sets (as xml) the "ChargeAmt" element
     */
    void xsetChargeAmt(org.apache.xmlbeans.XmlString chargeAmt);
    
    /**
     * Unsets the "ChargeAmt" element
     */
    void unsetChargeAmt();
    
    /**
     * Gets the "ChargeFor" element
     */
    java.lang.String getChargeFor();
    
    /**
     * Gets (as xml) the "ChargeFor" element
     */
    org.apache.xmlbeans.XmlString xgetChargeFor();
    
    /**
     * True if has "ChargeFor" element
     */
    boolean isSetChargeFor();
    
    /**
     * Sets the "ChargeFor" element
     */
    void setChargeFor(java.lang.String chargeFor);
    
    /**
     * Sets (as xml) the "ChargeFor" element
     */
    void xsetChargeFor(org.apache.xmlbeans.XmlString chargeFor);
    
    /**
     * Unsets the "ChargeFor" element
     */
    void unsetChargeFor();
    
    /**
     * Gets the "ChargeCode" element
     */
    java.lang.String getChargeCode();
    
    /**
     * Gets (as xml) the "ChargeCode" element
     */
    org.apache.xmlbeans.XmlString xgetChargeCode();
    
    /**
     * True if has "ChargeCode" element
     */
    boolean isSetChargeCode();
    
    /**
     * Sets the "ChargeCode" element
     */
    void setChargeCode(java.lang.String chargeCode);
    
    /**
     * Sets (as xml) the "ChargeCode" element
     */
    void xsetChargeCode(org.apache.xmlbeans.XmlString chargeCode);
    
    /**
     * Unsets the "ChargeCode" element
     */
    void unsetChargeCode();
    
    /**
     * Gets the "ChargeComission" element
     */
    java.lang.String getChargeComission();
    
    /**
     * Gets (as xml) the "ChargeComission" element
     */
    org.apache.xmlbeans.XmlString xgetChargeComission();
    
    /**
     * True if has "ChargeComission" element
     */
    boolean isSetChargeComission();
    
    /**
     * Sets the "ChargeComission" element
     */
    void setChargeComission(java.lang.String chargeComission);
    
    /**
     * Sets (as xml) the "ChargeComission" element
     */
    void xsetChargeComission(org.apache.xmlbeans.XmlString chargeComission);
    
    /**
     * Unsets the "ChargeComission" element
     */
    void unsetChargeComission();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
