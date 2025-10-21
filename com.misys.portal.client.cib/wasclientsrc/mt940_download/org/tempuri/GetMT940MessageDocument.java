/*
 * An XML document type.
 * Localname: GetMT940Message
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetMT940MessageDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * A document containing one GetMT940Message(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public interface GetMT940MessageDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetMT940MessageDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s303427C8790BD93F6A9B53B4FDE14FA0").resolveHandle("getmt940messagef409doctype");
    
    /**
     * Gets the "GetMT940Message" element
     */
    org.tempuri.GetMT940MessageDocument.GetMT940Message getGetMT940Message();
    
    /**
     * Sets the "GetMT940Message" element
     */
    void setGetMT940Message(org.tempuri.GetMT940MessageDocument.GetMT940Message getMT940Message);
    
    /**
     * Appends and returns a new empty "GetMT940Message" element
     */
    org.tempuri.GetMT940MessageDocument.GetMT940Message addNewGetMT940Message();
    
    /**
     * An XML GetMT940Message(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public interface GetMT940Message extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetMT940Message.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s303427C8790BD93F6A9B53B4FDE14FA0").resolveHandle("getmt940messagee524elemtype");
        
        /**
         * Gets the "accountNo" element
         */
        java.lang.String getAccountNo();
        
        /**
         * Gets (as xml) the "accountNo" element
         */
        org.apache.xmlbeans.XmlString xgetAccountNo();
        
        /**
         * True if has "accountNo" element
         */
        boolean isSetAccountNo();
        
        /**
         * Sets the "accountNo" element
         */
        void setAccountNo(java.lang.String accountNo);
        
        /**
         * Sets (as xml) the "accountNo" element
         */
        void xsetAccountNo(org.apache.xmlbeans.XmlString accountNo);
        
        /**
         * Unsets the "accountNo" element
         */
        void unsetAccountNo();
        
        /**
         * Gets the "DateFrom" element
         */
        java.lang.String getDateFrom();
        
        /**
         * Gets (as xml) the "DateFrom" element
         */
        org.apache.xmlbeans.XmlString xgetDateFrom();
        
        /**
         * True if has "DateFrom" element
         */
        boolean isSetDateFrom();
        
        /**
         * Sets the "DateFrom" element
         */
        void setDateFrom(java.lang.String dateFrom);
        
        /**
         * Sets (as xml) the "DateFrom" element
         */
        void xsetDateFrom(org.apache.xmlbeans.XmlString dateFrom);
        
        /**
         * Unsets the "DateFrom" element
         */
        void unsetDateFrom();
        
        /**
         * Gets the "DateTo" element
         */
        java.lang.String getDateTo();
        
        /**
         * Gets (as xml) the "DateTo" element
         */
        org.apache.xmlbeans.XmlString xgetDateTo();
        
        /**
         * True if has "DateTo" element
         */
        boolean isSetDateTo();
        
        /**
         * Sets the "DateTo" element
         */
        void setDateTo(java.lang.String dateTo);
        
        /**
         * Sets (as xml) the "DateTo" element
         */
        void xsetDateTo(org.apache.xmlbeans.XmlString dateTo);
        
        /**
         * Unsets the "DateTo" element
         */
        void unsetDateTo();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static org.tempuri.GetMT940MessageDocument.GetMT940Message newInstance() {
              return (org.tempuri.GetMT940MessageDocument.GetMT940Message) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static org.tempuri.GetMT940MessageDocument.GetMT940Message newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (org.tempuri.GetMT940MessageDocument.GetMT940Message) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.GetMT940MessageDocument newInstance() {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.GetMT940MessageDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.GetMT940MessageDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.GetMT940MessageDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.GetMT940MessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.GetMT940MessageDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.GetMT940MessageDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
