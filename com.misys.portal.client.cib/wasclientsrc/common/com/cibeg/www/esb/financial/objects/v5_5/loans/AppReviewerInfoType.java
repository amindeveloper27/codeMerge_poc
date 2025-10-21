/*
 * XML Type:  AppReviewerInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans;


/**
 * An XML AppReviewerInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public interface AppReviewerInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AppReviewerInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("appreviewerinfotype1782type");
    
    /**
     * Gets the "PreScrIdent" element
     */
    java.lang.String getPreScrIdent();
    
    /**
     * Gets (as xml) the "PreScrIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetPreScrIdent();
    
    /**
     * True if has "PreScrIdent" element
     */
    boolean isSetPreScrIdent();
    
    /**
     * Sets the "PreScrIdent" element
     */
    void setPreScrIdent(java.lang.String preScrIdent);
    
    /**
     * Sets (as xml) the "PreScrIdent" element
     */
    void xsetPreScrIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type preScrIdent);
    
    /**
     * Unsets the "PreScrIdent" element
     */
    void unsetPreScrIdent();
    
    /**
     * Gets the "CreditRevIdent" element
     */
    java.lang.String getCreditRevIdent();
    
    /**
     * Gets (as xml) the "CreditRevIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetCreditRevIdent();
    
    /**
     * True if has "CreditRevIdent" element
     */
    boolean isSetCreditRevIdent();
    
    /**
     * Sets the "CreditRevIdent" element
     */
    void setCreditRevIdent(java.lang.String creditRevIdent);
    
    /**
     * Sets (as xml) the "CreditRevIdent" element
     */
    void xsetCreditRevIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type creditRevIdent);
    
    /**
     * Unsets the "CreditRevIdent" element
     */
    void unsetCreditRevIdent();
    
    /**
     * Gets the "Oth1" element
     */
    java.lang.String getOth1();
    
    /**
     * Gets (as xml) the "Oth1" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetOth1();
    
    /**
     * True if has "Oth1" element
     */
    boolean isSetOth1();
    
    /**
     * Sets the "Oth1" element
     */
    void setOth1(java.lang.String oth1);
    
    /**
     * Sets (as xml) the "Oth1" element
     */
    void xsetOth1(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type oth1);
    
    /**
     * Unsets the "Oth1" element
     */
    void unsetOth1();
    
    /**
     * Gets the "Oth2" element
     */
    java.lang.String getOth2();
    
    /**
     * Gets (as xml) the "Oth2" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetOth2();
    
    /**
     * True if has "Oth2" element
     */
    boolean isSetOth2();
    
    /**
     * Sets the "Oth2" element
     */
    void setOth2(java.lang.String oth2);
    
    /**
     * Sets (as xml) the "Oth2" element
     */
    void xsetOth2(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type oth2);
    
    /**
     * Unsets the "Oth2" element
     */
    void unsetOth2();
    
    /**
     * Gets the "Oth3" element
     */
    java.lang.String getOth3();
    
    /**
     * Gets (as xml) the "Oth3" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetOth3();
    
    /**
     * True if has "Oth3" element
     */
    boolean isSetOth3();
    
    /**
     * Sets the "Oth3" element
     */
    void setOth3(java.lang.String oth3);
    
    /**
     * Sets (as xml) the "Oth3" element
     */
    void xsetOth3(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type oth3);
    
    /**
     * Unsets the "Oth3" element
     */
    void unsetOth3();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.AppReviewerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
