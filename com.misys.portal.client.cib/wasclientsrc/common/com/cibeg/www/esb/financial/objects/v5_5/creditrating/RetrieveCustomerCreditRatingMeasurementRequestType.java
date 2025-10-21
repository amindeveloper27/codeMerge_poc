/*
 * XML Type:  RetrieveCustomerCreditRatingMeasurementRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating;


/**
 * An XML RetrieveCustomerCreditRatingMeasurementRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public interface RetrieveCustomerCreditRatingMeasurementRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveCustomerCreditRatingMeasurementRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("retrievecustomercreditratingmeasurementrequesttype5916type");
    
    /**
     * Gets the "ReportSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType getReportSelKeys();
    
    /**
     * Sets the "ReportSelKeys" element
     */
    void setReportSelKeys(com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType reportSelKeys);
    
    /**
     * Appends and returns a new empty "ReportSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.creditrating.ReportSelKeysType addNewReportSelKeys();
    
    /**
     * Gets the "ProductApplInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType getProductApplInfo();
    
    /**
     * Sets the "ProductApplInfo" element
     */
    void setProductApplInfo(com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType productApplInfo);
    
    /**
     * Appends and returns a new empty "ProductApplInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.creditrating.ProductApplInfoType addNewProductApplInfo();
    
    /**
     * Gets the "CustomerSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType getCustomerSelKeys();
    
    /**
     * Sets the "CustomerSelKeys" element
     */
    void setCustomerSelKeys(com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType customerSelKeys);
    
    /**
     * Appends and returns a new empty "CustomerSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerSelKeysType addNewCustomerSelKeys();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.RetrieveCustomerCreditRatingMeasurementRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
