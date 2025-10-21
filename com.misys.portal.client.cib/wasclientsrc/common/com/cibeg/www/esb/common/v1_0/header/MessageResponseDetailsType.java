/*
 * XML Type:  MessageResponseDetailsType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header;


/**
 * An XML MessageResponseDetailsType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public interface MessageResponseDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MessageResponseDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("messageresponsedetailstype51batype");
    
    /**
     * Gets the "AsyncRqUID" element
     */
    java.lang.String getAsyncRqUID();
    
    /**
     * Gets (as xml) the "AsyncRqUID" element
     */
    org.apache.xmlbeans.XmlString xgetAsyncRqUID();
    
    /**
     * True if has "AsyncRqUID" element
     */
    boolean isSetAsyncRqUID();
    
    /**
     * Sets the "AsyncRqUID" element
     */
    void setAsyncRqUID(java.lang.String asyncRqUID);
    
    /**
     * Sets (as xml) the "AsyncRqUID" element
     */
    void xsetAsyncRqUID(org.apache.xmlbeans.XmlString asyncRqUID);
    
    /**
     * Unsets the "AsyncRqUID" element
     */
    void unsetAsyncRqUID();
    
    /**
     * Gets the "SvcIdent" element
     */
    com.cibeg.www.esb.common.v1_0.header.ServiceIdentType getSvcIdent();
    
    /**
     * Sets the "SvcIdent" element
     */
    void setSvcIdent(com.cibeg.www.esb.common.v1_0.header.ServiceIdentType svcIdent);
    
    /**
     * Appends and returns a new empty "SvcIdent" element
     */
    com.cibeg.www.esb.common.v1_0.header.ServiceIdentType addNewSvcIdent();
    
    /**
     * Gets the "ConsumerId" element
     */
    java.lang.String getConsumerId();
    
    /**
     * Gets (as xml) the "ConsumerId" element
     */
    org.apache.xmlbeans.XmlString xgetConsumerId();
    
    /**
     * Sets the "ConsumerId" element
     */
    void setConsumerId(java.lang.String consumerId);
    
    /**
     * Sets (as xml) the "ConsumerId" element
     */
    void xsetConsumerId(org.apache.xmlbeans.XmlString consumerId);
    
    /**
     * Gets the "ConsumerChId" element
     */
    java.lang.String getConsumerChId();
    
    /**
     * Gets (as xml) the "ConsumerChId" element
     */
    org.apache.xmlbeans.XmlString xgetConsumerChId();
    
    /**
     * True if has "ConsumerChId" element
     */
    boolean isSetConsumerChId();
    
    /**
     * Sets the "ConsumerChId" element
     */
    void setConsumerChId(java.lang.String consumerChId);
    
    /**
     * Sets (as xml) the "ConsumerChId" element
     */
    void xsetConsumerChId(org.apache.xmlbeans.XmlString consumerChId);
    
    /**
     * Unsets the "ConsumerChId" element
     */
    void unsetConsumerChId();
    
    /**
     * Gets the "ContextRqHdr" element
     */
    com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType getContextRqHdr();
    
    /**
     * Sets the "ContextRqHdr" element
     */
    void setContextRqHdr(com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType contextRqHdr);
    
    /**
     * Appends and returns a new empty "ContextRqHdr" element
     */
    com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType addNewContextRqHdr();
    
    /**
     * Gets the "RsStatus" element
     */
    com.cibeg.www.esb.common.v1_0.header.ResponseStatusType getRsStatus();
    
    /**
     * Sets the "RsStatus" element
     */
    void setRsStatus(com.cibeg.www.esb.common.v1_0.header.ResponseStatusType rsStatus);
    
    /**
     * Appends and returns a new empty "RsStatus" element
     */
    com.cibeg.www.esb.common.v1_0.header.ResponseStatusType addNewRsStatus();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType newInstance() {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
