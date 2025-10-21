/*
 * XML Type:  BasicMessageHeaderType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header;


/**
 * An XML BasicMessageHeaderType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public interface BasicMessageHeaderType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(BasicMessageHeaderType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("basicmessageheadertype7666type");
    
    /**
     * Gets the "RqUID" element
     */
    java.lang.String getRqUID();
    
    /**
     * Gets (as xml) the "RqUID" element
     */
    org.apache.xmlbeans.XmlString xgetRqUID();
    
    /**
     * Sets the "RqUID" element
     */
    void setRqUID(java.lang.String rqUID);
    
    /**
     * Sets (as xml) the "RqUID" element
     */
    void xsetRqUID(org.apache.xmlbeans.XmlString rqUID);
    
    /**
     * Gets the "RqDtTm" element
     */
    java.util.Calendar getRqDtTm();
    
    /**
     * Gets (as xml) the "RqDtTm" element
     */
    org.apache.xmlbeans.XmlDateTime xgetRqDtTm();
    
    /**
     * True if has "RqDtTm" element
     */
    boolean isSetRqDtTm();
    
    /**
     * Sets the "RqDtTm" element
     */
    void setRqDtTm(java.util.Calendar rqDtTm);
    
    /**
     * Sets (as xml) the "RqDtTm" element
     */
    void xsetRqDtTm(org.apache.xmlbeans.XmlDateTime rqDtTm);
    
    /**
     * Unsets the "RqDtTm" element
     */
    void unsetRqDtTm();
    
    /**
     * Gets the "RsDtTm" element
     */
    java.util.Calendar getRsDtTm();
    
    /**
     * Gets (as xml) the "RsDtTm" element
     */
    org.apache.xmlbeans.XmlDateTime xgetRsDtTm();
    
    /**
     * True if has "RsDtTm" element
     */
    boolean isSetRsDtTm();
    
    /**
     * Sets the "RsDtTm" element
     */
    void setRsDtTm(java.util.Calendar rsDtTm);
    
    /**
     * Sets (as xml) the "RsDtTm" element
     */
    void xsetRsDtTm(org.apache.xmlbeans.XmlDateTime rsDtTm);
    
    /**
     * Unsets the "RsDtTm" element
     */
    void unsetRsDtTm();
    
    /**
     * Gets the "MsgRqHdr" element
     */
    com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType getMsgRqHdr();
    
    /**
     * True if has "MsgRqHdr" element
     */
    boolean isSetMsgRqHdr();
    
    /**
     * Sets the "MsgRqHdr" element
     */
    void setMsgRqHdr(com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType msgRqHdr);
    
    /**
     * Appends and returns a new empty "MsgRqHdr" element
     */
    com.cibeg.www.esb.common.v1_0.header.MessageRequestDetailsType addNewMsgRqHdr();
    
    /**
     * Unsets the "MsgRqHdr" element
     */
    void unsetMsgRqHdr();
    
    /**
     * Gets the "MsgRsHdr" element
     */
    com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType getMsgRsHdr();
    
    /**
     * True if has "MsgRsHdr" element
     */
    boolean isSetMsgRsHdr();
    
    /**
     * Sets the "MsgRsHdr" element
     */
    void setMsgRsHdr(com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType msgRsHdr);
    
    /**
     * Appends and returns a new empty "MsgRsHdr" element
     */
    com.cibeg.www.esb.common.v1_0.header.MessageResponseDetailsType addNewMsgRsHdr();
    
    /**
     * Unsets the "MsgRsHdr" element
     */
    void unsetMsgRsHdr();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType newInstance() {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v1_0.header.BasicMessageHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
