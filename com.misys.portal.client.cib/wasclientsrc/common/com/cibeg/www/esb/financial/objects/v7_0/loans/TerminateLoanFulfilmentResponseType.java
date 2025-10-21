/*
 * XML Type:  TerminateLoanFulfilmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans;


/**
 * An XML TerminateLoanFulfilmentResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public interface TerminateLoanFulfilmentResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TerminateLoanFulfilmentResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("terminateloanfulfilmentresponsetypeac27type");
    
    /**
     * Gets the "ProductIdent" element
     */
    java.lang.String getProductIdent();
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetProductIdent();
    
    /**
     * True if has "ProductIdent" element
     */
    boolean isSetProductIdent();
    
    /**
     * Sets the "ProductIdent" element
     */
    void setProductIdent(java.lang.String productIdent);
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    void xsetProductIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type productIdent);
    
    /**
     * Unsets the "ProductIdent" element
     */
    void unsetProductIdent();
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetTrnRef();
    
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
    void xsetTrnRef(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type trnRef);
    
    /**
     * Unsets the "TrnRef" element
     */
    void unsetTrnRef();
    
    /**
     * Gets the "StatusDesc" element
     */
    java.lang.String getStatusDesc();
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    org.apache.xmlbeans.XmlString xgetStatusDesc();
    
    /**
     * True if has "StatusDesc" element
     */
    boolean isSetStatusDesc();
    
    /**
     * Sets the "StatusDesc" element
     */
    void setStatusDesc(java.lang.String statusDesc);
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    void xsetStatusDesc(org.apache.xmlbeans.XmlString statusDesc);
    
    /**
     * Unsets the "StatusDesc" element
     */
    void unsetStatusDesc();
    
    /**
     * Gets the "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType getOverrideException();
    
    /**
     * True if has "OverrideException" element
     */
    boolean isSetOverrideException();
    
    /**
     * Sets the "OverrideException" element
     */
    void setOverrideException(com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType overrideException);
    
    /**
     * Appends and returns a new empty "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.OverrideExceptionType addNewOverrideException();
    
    /**
     * Unsets the "OverrideException" element
     */
    void unsetOverrideException();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.TerminateLoanFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
