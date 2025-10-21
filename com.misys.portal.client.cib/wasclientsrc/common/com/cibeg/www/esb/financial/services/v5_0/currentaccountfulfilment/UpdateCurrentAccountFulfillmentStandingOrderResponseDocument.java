/*
 * An XML document type.
 * Localname: UpdateCurrentAccountFulfillmentStandingOrderResponse
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment;


/**
 * A document containing one UpdateCurrentAccountFulfillmentStandingOrderResponse(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment) element.
 *
 * This is a complex type.
 */
public interface UpdateCurrentAccountFulfillmentStandingOrderResponseDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateCurrentAccountFulfillmentStandingOrderResponseDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA1F2F46D92D91088900AEE9E60C709A8").resolveHandle("updatecurrentaccountfulfillmentstandingorderresponse693edoctype");
    
    /**
     * Gets the "UpdateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType getUpdateCurrentAccountFulfillmentStandingOrderResponse();
    
    /**
     * Sets the "UpdateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    void setUpdateCurrentAccountFulfillmentStandingOrderResponse(com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType updateCurrentAccountFulfillmentStandingOrderResponse);
    
    /**
     * Appends and returns a new empty "UpdateCurrentAccountFulfillmentStandingOrderResponse" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.RecurPmtResponseType addNewUpdateCurrentAccountFulfillmentStandingOrderResponse();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.UpdateCurrentAccountFulfillmentStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
