/*
 * An XML document type.
 * Localname: ExecuteFundsFulfillmentSubscriptionRequest
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment;


/**
 * A document containing one ExecuteFundsFulfillmentSubscriptionRequest(@http://www.cibeg.com/esb/financial/services/v5.5/fundsfulfilment) element.
 *
 * This is a complex type.
 */
public interface ExecuteFundsFulfillmentSubscriptionRequestDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExecuteFundsFulfillmentSubscriptionRequestDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("executefundsfulfillmentsubscriptionrequestedf2doctype");
    
    /**
     * Gets the "ExecuteFundsFulfillmentSubscriptionRequest" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType getExecuteFundsFulfillmentSubscriptionRequest();
    
    /**
     * Sets the "ExecuteFundsFulfillmentSubscriptionRequest" element
     */
    void setExecuteFundsFulfillmentSubscriptionRequest(com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType executeFundsFulfillmentSubscriptionRequest);
    
    /**
     * Appends and returns a new empty "ExecuteFundsFulfillmentSubscriptionRequest" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.funds.FundOrderInfoType addNewExecuteFundsFulfillmentSubscriptionRequest();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.fundsfulfilment.ExecuteFundsFulfillmentSubscriptionRequestDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
