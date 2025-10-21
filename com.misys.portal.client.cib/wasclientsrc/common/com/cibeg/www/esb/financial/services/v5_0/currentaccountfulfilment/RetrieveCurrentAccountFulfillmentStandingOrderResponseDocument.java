/*
 * An XML document type.
 * Localname: RetrieveCurrentAccountFulfillmentStandingOrderResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment;


/**
 * A document containing one RetrieveCurrentAccountFulfillmentStandingOrderResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public interface RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA1F2F46D92D91088900AEE9E60C709A8").resolveHandle("retrievecurrentaccountfulfillmentstandingorderresponse1171doctype");
    
    /**
     * Gets the "RetrieveCurrentAccountFulfillmentStandingOrderResponse" element
     */
    com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType getRetrieveCurrentAccountFulfillmentStandingOrderResponse();
    
    /**
     * Sets the "RetrieveCurrentAccountFulfillmentStandingOrderResponse" element
     */
    void setRetrieveCurrentAccountFulfillmentStandingOrderResponse(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType retrieveCurrentAccountFulfillmentStandingOrderResponse);
    
    /**
     * Appends and returns a new empty "RetrieveCurrentAccountFulfillmentStandingOrderResponse" element
     */
    com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveRecurPmtRsType addNewRetrieveCurrentAccountFulfillmentStandingOrderResponse();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RetrieveCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
