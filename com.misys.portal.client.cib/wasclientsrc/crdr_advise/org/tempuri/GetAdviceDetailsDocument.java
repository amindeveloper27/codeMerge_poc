/*
 * An XML document type.
 * Localname: getAdviceDetails
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.GetAdviceDetailsDocument
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * A document containing one getAdviceDetails(@http://tempuri.org/) element.
 *
 * This is a complex type.
 */
public interface GetAdviceDetailsDocument extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetAdviceDetailsDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("getadvicedetails0c20doctype");
    
    /**
     * Gets the "getAdviceDetails" element
     */
    org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails getGetAdviceDetails();
    
    /**
     * Sets the "getAdviceDetails" element
     */
    void setGetAdviceDetails(org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails getAdviceDetails);
    
    /**
     * Appends and returns a new empty "getAdviceDetails" element
     */
    org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails addNewGetAdviceDetails();
    
    /**
     * An XML getAdviceDetails(@http://tempuri.org/).
     *
     * This is a complex type.
     */
    public interface GetAdviceDetails extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GetAdviceDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("getadvicedetails1f10elemtype");
        
        /**
         * Gets the "SRVC_ID" element
         */
        java.lang.String getSRVCID();
        
        /**
         * Gets (as xml) the "SRVC_ID" element
         */
        org.apache.xmlbeans.XmlString xgetSRVCID();
        
        /**
         * True if has "SRVC_ID" element
         */
        boolean isSetSRVCID();
        
        /**
         * Sets the "SRVC_ID" element
         */
        void setSRVCID(java.lang.String srvcid);
        
        /**
         * Sets (as xml) the "SRVC_ID" element
         */
        void xsetSRVCID(org.apache.xmlbeans.XmlString srvcid);
        
        /**
         * Unsets the "SRVC_ID" element
         */
        void unsetSRVCID();
        
        /**
         * Gets the "CHNL_CODE" element
         */
        java.lang.String getCHNLCODE();
        
        /**
         * Gets (as xml) the "CHNL_CODE" element
         */
        org.apache.xmlbeans.XmlString xgetCHNLCODE();
        
        /**
         * True if has "CHNL_CODE" element
         */
        boolean isSetCHNLCODE();
        
        /**
         * Sets the "CHNL_CODE" element
         */
        void setCHNLCODE(java.lang.String chnlcode);
        
        /**
         * Sets (as xml) the "CHNL_CODE" element
         */
        void xsetCHNLCODE(org.apache.xmlbeans.XmlString chnlcode);
        
        /**
         * Unsets the "CHNL_CODE" element
         */
        void unsetCHNLCODE();
        
        /**
         * Gets the "MSG_ID" element
         */
        java.lang.String getMSGID();
        
        /**
         * Gets (as xml) the "MSG_ID" element
         */
        org.apache.xmlbeans.XmlString xgetMSGID();
        
        /**
         * True if has "MSG_ID" element
         */
        boolean isSetMSGID();
        
        /**
         * Sets the "MSG_ID" element
         */
        void setMSGID(java.lang.String msgid);
        
        /**
         * Sets (as xml) the "MSG_ID" element
         */
        void xsetMSGID(org.apache.xmlbeans.XmlString msgid);
        
        /**
         * Unsets the "MSG_ID" element
         */
        void unsetMSGID();
        
        /**
         * Gets the "TOKEN_ID" element
         */
        java.lang.String getTOKENID();
        
        /**
         * Gets (as xml) the "TOKEN_ID" element
         */
        org.apache.xmlbeans.XmlString xgetTOKENID();
        
        /**
         * True if has "TOKEN_ID" element
         */
        boolean isSetTOKENID();
        
        /**
         * Sets the "TOKEN_ID" element
         */
        void setTOKENID(java.lang.String tokenid);
        
        /**
         * Sets (as xml) the "TOKEN_ID" element
         */
        void xsetTOKENID(org.apache.xmlbeans.XmlString tokenid);
        
        /**
         * Unsets the "TOKEN_ID" element
         */
        void unsetTOKENID();
        
        /**
         * Gets the "CONTRACT_ID" element
         */
        java.lang.String getCONTRACTID();
        
        /**
         * Gets (as xml) the "CONTRACT_ID" element
         */
        org.apache.xmlbeans.XmlString xgetCONTRACTID();
        
        /**
         * True if has "CONTRACT_ID" element
         */
        boolean isSetCONTRACTID();
        
        /**
         * Sets the "CONTRACT_ID" element
         */
        void setCONTRACTID(java.lang.String contractid);
        
        /**
         * Sets (as xml) the "CONTRACT_ID" element
         */
        void xsetCONTRACTID(org.apache.xmlbeans.XmlString contractid);
        
        /**
         * Unsets the "CONTRACT_ID" element
         */
        void unsetCONTRACTID();
        
        /**
         * Gets the "ADVICE_TYPE" element
         */
        java.lang.String getADVICETYPE();
        
        /**
         * Gets (as xml) the "ADVICE_TYPE" element
         */
        org.apache.xmlbeans.XmlString xgetADVICETYPE();
        
        /**
         * True if has "ADVICE_TYPE" element
         */
        boolean isSetADVICETYPE();
        
        /**
         * Sets the "ADVICE_TYPE" element
         */
        void setADVICETYPE(java.lang.String advicetype);
        
        /**
         * Sets (as xml) the "ADVICE_TYPE" element
         */
        void xsetADVICETYPE(org.apache.xmlbeans.XmlString advicetype);
        
        /**
         * Unsets the "ADVICE_TYPE" element
         */
        void unsetADVICETYPE();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails newInstance() {
              return (org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (org.tempuri.GetAdviceDetailsDocument.GetAdviceDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.GetAdviceDetailsDocument newInstance() {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.GetAdviceDetailsDocument parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.GetAdviceDetailsDocument parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.GetAdviceDetailsDocument parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.GetAdviceDetailsDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.GetAdviceDetailsDocument parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.GetAdviceDetailsDocument) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
