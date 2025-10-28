/*
 * XML Type:  FundOrderResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.funds;


/**
 * An XML FundOrderResponseType(@http://www.cibeg.com/esb/financial/objects/v5.0/Funds).
 *
 * This is a complex type.
 */
public interface FundOrderResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FundOrderResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("fundorderresponsetype807etype");
    
    /**
     * Gets the "OrderIdent" element
     */
    java.lang.String getOrderIdent();
    
    /**
     * Gets (as xml) the "OrderIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetOrderIdent();
    
    /**
     * Sets the "OrderIdent" element
     */
    void setOrderIdent(java.lang.String orderIdent);
    
    /**
     * Sets (as xml) the "OrderIdent" element
     */
    void xsetOrderIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type orderIdent);
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C25Type xgetTrnRef();
    
    /**
     * True if has "TrnRef" element
     */
    boolean isSetTrnRef();
    
    /**
     * Sets the "TrnRef" element
     */
    void setTrnRef(java.lang.String trnRef);
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    void xsetTrnRef(com.cibeg.www.esb.common.v5_0.simpletypes.C25Type trnRef);
    
    /**
     * Unsets the "TrnRef" element
     */
    void unsetTrnRef();
    
    /**
     * Gets the "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.StatusRecType getStatusRec();
    
    /**
     * True if has "StatusRec" element
     */
    boolean isSetStatusRec();
    
    /**
     * Sets the "StatusRec" element
     */
    void setStatusRec(com.cibeg.www.esb.financial.objects.v5_0.commontypes.StatusRecType statusRec);
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.StatusRecType addNewStatusRec();
    
    /**
     * Unsets the "StatusRec" element
     */
    void unsetStatusRec();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.FundOrderResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
