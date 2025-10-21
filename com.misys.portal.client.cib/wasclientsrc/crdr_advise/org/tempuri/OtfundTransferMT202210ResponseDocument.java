/*
 * An XML document type.
 * Localname: otfundTransferMT202210Response
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.OtfundTransferMT202210ResponseDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * A document containing one otfundTransferMT202210Response(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public interface OtfundTransferMT202210ResponseDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OtfundTransferMT202210ResponseDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("otfundtransfermt202210response2986doctype");
    
    /**
     * Gets the "otfundTransferMT202210Response" element
     */
    org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response getOtfundTransferMT202210Response();
    
    /**
     * Sets the "otfundTransferMT202210Response" element
     */
    void setOtfundTransferMT202210Response(org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response otfundTransferMT202210Response);
    
    /**
     * Appends and returns a new empty "otfundTransferMT202210Response" element
     */
    org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response addNewOtfundTransferMT202210Response();
    
    /**
     * An XML otfundTransferMT202210Response(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public interface OtfundTransferMT202210Response extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OtfundTransferMT202210Response.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("otfundtransfermt202210responseba10elemtype");
        
        /**
         * Gets the "otfundTransferMT202210Result" element
         */
        org.tempuri.FundTransferOBJ getOtfundTransferMT202210Result();
        
        /**
         * True if has "otfundTransferMT202210Result" element
         */
        boolean isSetOtfundTransferMT202210Result();
        
        /**
         * Sets the "otfundTransferMT202210Result" element
         */
        void setOtfundTransferMT202210Result(org.tempuri.FundTransferOBJ otfundTransferMT202210Result);
        
        /**
         * Appends and returns a new empty "otfundTransferMT202210Result" element
         */
        org.tempuri.FundTransferOBJ addNewOtfundTransferMT202210Result();
        
        /**
         * Unsets the "otfundTransferMT202210Result" element
         */
        void unsetOtfundTransferMT202210Result();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response newInstance() {
              return (org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (org.tempuri.OtfundTransferMT202210ResponseDocument.OtfundTransferMT202210Response) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.OtfundTransferMT202210ResponseDocument newInstance() {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.OtfundTransferMT202210ResponseDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.OtfundTransferMT202210ResponseDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
