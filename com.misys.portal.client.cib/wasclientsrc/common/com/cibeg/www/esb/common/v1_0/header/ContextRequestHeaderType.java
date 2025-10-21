/*
 * XML Type:  ContextRequestHeaderType
 * Namespace: http://www.cibeg.com/esb/common/v1.0/header
 * Java type: com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.common.v1_0.header;


/**
 * An XML ContextRequestHeaderType(@http://www.cibeg.com/esb/common/v1.0/header).
 *
 * This is a complex type.
 */
public interface ContextRequestHeaderType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ContextRequestHeaderType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("contextrequestheadertypec2cdtype");
    
    /**
     * Gets the "RqMode" element
     */
    java.lang.String getRqMode();
    
    /**
     * Gets (as xml) the "RqMode" element
     */
    org.apache.xmlbeans.XmlString xgetRqMode();
    
    /**
     * Sets the "RqMode" element
     */
    void setRqMode(java.lang.String rqMode);
    
    /**
     * Sets (as xml) the "RqMode" element
     */
    void xsetRqMode(org.apache.xmlbeans.XmlString rqMode);
    
    /**
     * Gets the "OpMode" element
     */
    java.lang.String getOpMode();
    
    /**
     * Gets (as xml) the "OpMode" element
     */
    org.apache.xmlbeans.XmlString xgetOpMode();
    
    /**
     * True if has "OpMode" element
     */
    boolean isSetOpMode();
    
    /**
     * Sets the "OpMode" element
     */
    void setOpMode(java.lang.String opMode);
    
    /**
     * Sets (as xml) the "OpMode" element
     */
    void xsetOpMode(org.apache.xmlbeans.XmlString opMode);
    
    /**
     * Unsets the "OpMode" element
     */
    void unsetOpMode();
    
    /**
     * Gets the "LangPref" element
     */
    java.lang.String getLangPref();
    
    /**
     * Gets (as xml) the "LangPref" element
     */
    com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref xgetLangPref();
    
    /**
     * True if has "LangPref" element
     */
    boolean isSetLangPref();
    
    /**
     * Sets the "LangPref" element
     */
    void setLangPref(java.lang.String langPref);
    
    /**
     * Sets (as xml) the "LangPref" element
     */
    void xsetLangPref(com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref langPref);
    
    /**
     * Unsets the "LangPref" element
     */
    void unsetLangPref();
    
    /**
     * Gets the "IsRetry" element
     */
    boolean getIsRetry();
    
    /**
     * Gets (as xml) the "IsRetry" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIsRetry();
    
    /**
     * True if has "IsRetry" element
     */
    boolean isSetIsRetry();
    
    /**
     * Sets the "IsRetry" element
     */
    void setIsRetry(boolean isRetry);
    
    /**
     * Sets (as xml) the "IsRetry" element
     */
    void xsetIsRetry(org.apache.xmlbeans.XmlBoolean isRetry);
    
    /**
     * Unsets the "IsRetry" element
     */
    void unsetIsRetry();
    
    /**
     * Gets the "applyRetry" element
     */
    boolean getApplyRetry();
    
    /**
     * Gets (as xml) the "applyRetry" element
     */
    org.apache.xmlbeans.XmlBoolean xgetApplyRetry();
    
    /**
     * True if has "applyRetry" element
     */
    boolean isSetApplyRetry();
    
    /**
     * Sets the "applyRetry" element
     */
    void setApplyRetry(boolean applyRetry);
    
    /**
     * Sets (as xml) the "applyRetry" element
     */
    void xsetApplyRetry(org.apache.xmlbeans.XmlBoolean applyRetry);
    
    /**
     * Unsets the "applyRetry" element
     */
    void unsetApplyRetry();
    
    /**
     * Gets the "retryCount" element
     */
    java.lang.String getRetryCount();
    
    /**
     * Gets (as xml) the "retryCount" element
     */
    com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount xgetRetryCount();
    
    /**
     * True if has "retryCount" element
     */
    boolean isSetRetryCount();
    
    /**
     * Sets the "retryCount" element
     */
    void setRetryCount(java.lang.String retryCount);
    
    /**
     * Sets (as xml) the "retryCount" element
     */
    void xsetRetryCount(com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount retryCount);
    
    /**
     * Unsets the "retryCount" element
     */
    void unsetRetryCount();
    
    /**
     * An XML LangPref(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType$LangPref.
     */
    public interface LangPref extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LangPref.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("langprefa050elemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref newInstance() {
              return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.LangPref) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * An XML retryCount(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType$RetryCount.
     */
    public interface RetryCount extends org.apache.xmlbeans.XmlString
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetryCount.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("retrycountcf9aelemtype");
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount newValue(java.lang.Object obj) {
              return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount) type.newValue( obj ); }
            
            public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount newInstance() {
              return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType.RetryCount) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType newInstance() {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.common.v1_0.header.ContextRequestHeaderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
