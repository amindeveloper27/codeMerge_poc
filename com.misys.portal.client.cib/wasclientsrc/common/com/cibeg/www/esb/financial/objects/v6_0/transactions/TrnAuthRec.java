/*
 * XML Type:  TrnAuthRec
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.transactions;


/**
 * An XML TrnAuthRec(@http://www.cibeg.com/esb/financial/objects/v6.0/transactions).
 *
 * This is a complex type.
 */
public interface TrnAuthRec extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TrnAuthRec.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("trnauthrec69betype");
    
    /**
     * Gets the "AuthId" element
     */
    java.lang.String getAuthId();
    
    /**
     * Gets (as xml) the "AuthId" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetAuthId();
    
    /**
     * True if has "AuthId" element
     */
    boolean isSetAuthId();
    
    /**
     * Sets the "AuthId" element
     */
    void setAuthId(java.lang.String authId);
    
    /**
     * Sets (as xml) the "AuthId" element
     */
    void xsetAuthId(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type authId);
    
    /**
     * Unsets the "AuthId" element
     */
    void unsetAuthId();
    
    /**
     * Gets the "AuthDt" element
     */
    java.util.Calendar getAuthDt();
    
    /**
     * Gets (as xml) the "AuthDt" element
     */
    org.apache.xmlbeans.XmlDate xgetAuthDt();
    
    /**
     * True if has "AuthDt" element
     */
    boolean isSetAuthDt();
    
    /**
     * Sets the "AuthDt" element
     */
    void setAuthDt(java.util.Calendar authDt);
    
    /**
     * Sets (as xml) the "AuthDt" element
     */
    void xsetAuthDt(org.apache.xmlbeans.XmlDate authDt);
    
    /**
     * Unsets the "AuthDt" element
     */
    void unsetAuthDt();
    
    /**
     * Gets the "AuthCode" element
     */
    java.lang.String getAuthCode();
    
    /**
     * Gets (as xml) the "AuthCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetAuthCode();
    
    /**
     * True if has "AuthCode" element
     */
    boolean isSetAuthCode();
    
    /**
     * Sets the "AuthCode" element
     */
    void setAuthCode(java.lang.String authCode);
    
    /**
     * Sets (as xml) the "AuthCode" element
     */
    void xsetAuthCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type authCode);
    
    /**
     * Unsets the "AuthCode" element
     */
    void unsetAuthCode();
    
    /**
     * Gets the "AuthorizationStatus" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType getAuthorizationStatus();
    
    /**
     * True if has "AuthorizationStatus" element
     */
    boolean isSetAuthorizationStatus();
    
    /**
     * Sets the "AuthorizationStatus" element
     */
    void setAuthorizationStatus(com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType authorizationStatus);
    
    /**
     * Appends and returns a new empty "AuthorizationStatus" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType addNewAuthorizationStatus();
    
    /**
     * Unsets the "AuthorizationStatus" element
     */
    void unsetAuthorizationStatus();
    
    /**
     * Gets the "AuthGroup" element
     */
    java.lang.String getAuthGroup();
    
    /**
     * Gets (as xml) the "AuthGroup" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetAuthGroup();
    
    /**
     * True if has "AuthGroup" element
     */
    boolean isSetAuthGroup();
    
    /**
     * Sets the "AuthGroup" element
     */
    void setAuthGroup(java.lang.String authGroup);
    
    /**
     * Sets (as xml) the "AuthGroup" element
     */
    void xsetAuthGroup(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type authGroup);
    
    /**
     * Unsets the "AuthGroup" element
     */
    void unsetAuthGroup();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.TrnAuthRec) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
