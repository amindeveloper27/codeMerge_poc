/*
 * An XML document type.
 * Localname: createStandingOrderResponse
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.CreateStandingOrderResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * A document containing one createStandingOrderResponse(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public interface CreateStandingOrderResponseDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreateStandingOrderResponseDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("createstandingorderresponsef1c1doctype");
    
    /**
     * Gets the "createStandingOrderResponse" element
     */
    org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse getCreateStandingOrderResponse();
    
    /**
     * Sets the "createStandingOrderResponse" element
     */
    void setCreateStandingOrderResponse(org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse createStandingOrderResponse);
    
    /**
     * Appends and returns a new empty "createStandingOrderResponse" element
     */
    org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse addNewCreateStandingOrderResponse();
    
    /**
     * An XML createStandingOrderResponse(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public interface CreateStandingOrderResponse extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreateStandingOrderResponse.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("createstandingorderresponsea494elemtype");
        
        /**
         * Gets the "createStandingOrderResult" element
         */
        org.tempuri.StandingOrderOBJ getCreateStandingOrderResult();
        
        /**
         * True if has "createStandingOrderResult" element
         */
        boolean isSetCreateStandingOrderResult();
        
        /**
         * Sets the "createStandingOrderResult" element
         */
        void setCreateStandingOrderResult(org.tempuri.StandingOrderOBJ createStandingOrderResult);
        
        /**
         * Appends and returns a new empty "createStandingOrderResult" element
         */
        org.tempuri.StandingOrderOBJ addNewCreateStandingOrderResult();
        
        /**
         * Unsets the "createStandingOrderResult" element
         */
        void unsetCreateStandingOrderResult();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse newInstance() {
              return (org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (org.tempuri.CreateStandingOrderResponseDocument.CreateStandingOrderResponse) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.CreateStandingOrderResponseDocument newInstance() {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.CreateStandingOrderResponseDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.CreateStandingOrderResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.CreateStandingOrderResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.CreateStandingOrderResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
