/*
 * XML Type:  RecurRuleType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments;


/**
 * An XML RecurRuleType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public interface RecurRuleType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RecurRuleType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sDF872781B3DBA97D538428F91B02A57B").resolveHandle("recurruletypecf41type");
    
    /**
     * Gets the "RecurType" element
     */
    java.lang.String getRecurType();
    
    /**
     * Gets (as xml) the "RecurType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum xgetRecurType();
    
    /**
     * True if has "RecurType" element
     */
    boolean isSetRecurType();
    
    /**
     * Sets the "RecurType" element
     */
    void setRecurType(java.lang.String recurType);
    
    /**
     * Sets (as xml) the "RecurType" element
     */
    void xsetRecurType(com.cibeg.www.esb.common.v2_0.enums.RecurTypeOpenEnum recurType);
    
    /**
     * Unsets the "RecurType" element
     */
    void unsetRecurType();
    
    /**
     * Gets the "RecureInterval" element
     */
    long getRecureInterval();
    
    /**
     * Gets (as xml) the "RecureInterval" element
     */
    org.apache.xmlbeans.XmlLong xgetRecureInterval();
    
    /**
     * True if has "RecureInterval" element
     */
    boolean isSetRecureInterval();
    
    /**
     * Sets the "RecureInterval" element
     */
    void setRecureInterval(long recureInterval);
    
    /**
     * Sets (as xml) the "RecureInterval" element
     */
    void xsetRecureInterval(org.apache.xmlbeans.XmlLong recureInterval);
    
    /**
     * Unsets the "RecureInterval" element
     */
    void unsetRecureInterval();
    
    /**
     * Gets the "RecurStartDate" element
     */
    java.util.Calendar getRecurStartDate();
    
    /**
     * Gets (as xml) the "RecurStartDate" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetRecurStartDate();
    
    /**
     * True if has "RecurStartDate" element
     */
    boolean isSetRecurStartDate();
    
    /**
     * Sets the "RecurStartDate" element
     */
    void setRecurStartDate(java.util.Calendar recurStartDate);
    
    /**
     * Sets (as xml) the "RecurStartDate" element
     */
    void xsetRecurStartDate(com.cibeg.www.esb.common.v2_0.simpletypes.DateType recurStartDate);
    
    /**
     * Unsets the "RecurStartDate" element
     */
    void unsetRecurStartDate();
    
    /**
     * Gets the "RecurEndDate" element
     */
    java.util.Calendar getRecurEndDate();
    
    /**
     * Gets (as xml) the "RecurEndDate" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetRecurEndDate();
    
    /**
     * Sets the "RecurEndDate" element
     */
    void setRecurEndDate(java.util.Calendar recurEndDate);
    
    /**
     * Sets (as xml) the "RecurEndDate" element
     */
    void xsetRecurEndDate(com.cibeg.www.esb.common.v2_0.simpletypes.DateType recurEndDate);
    
    /**
     * Gets the "Occurrences" element
     */
    long getOccurrences();
    
    /**
     * Gets (as xml) the "Occurrences" element
     */
    org.apache.xmlbeans.XmlLong xgetOccurrences();
    
    /**
     * True if has "Occurrences" element
     */
    boolean isSetOccurrences();
    
    /**
     * Sets the "Occurrences" element
     */
    void setOccurrences(long occurrences);
    
    /**
     * Sets (as xml) the "Occurrences" element
     */
    void xsetOccurrences(org.apache.xmlbeans.XmlLong occurrences);
    
    /**
     * Unsets the "Occurrences" element
     */
    void unsetOccurrences();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.RecurRuleType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
