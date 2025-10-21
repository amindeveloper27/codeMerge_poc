/*
 * XML Type:  RetrieveMutualFundNavRespType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds;


/**
 * An XML RetrieveMutualFundNavRespType(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public interface RetrieveMutualFundNavRespType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveMutualFundNavRespType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2BCB3512C06F8173D55064216F086076").resolveHandle("retrievemutualfundnavresptype8c0ftype");
    
    /**
     * Gets the "FundCode" element
     */
    java.lang.String getFundCode();
    
    /**
     * Gets (as xml) the "FundCode" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetFundCode();
    
    /**
     * Sets the "FundCode" element
     */
    void setFundCode(java.lang.String fundCode);
    
    /**
     * Sets (as xml) the "FundCode" element
     */
    void xsetFundCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type fundCode);
    
    /**
     * Gets the "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType getCurrCode();
    
    /**
     * True if has "CurrCode" element
     */
    boolean isSetCurrCode();
    
    /**
     * Sets the "CurrCode" element
     */
    void setCurrCode(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType currCode);
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurrencyType addNewCurrCode();
    
    /**
     * Unsets the "CurrCode" element
     */
    void unsetCurrCode();
    
    /**
     * Gets the "FundTitle" element
     */
    java.lang.String getFundTitle();
    
    /**
     * Gets (as xml) the "FundTitle" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type xgetFundTitle();
    
    /**
     * True if has "FundTitle" element
     */
    boolean isSetFundTitle();
    
    /**
     * Sets the "FundTitle" element
     */
    void setFundTitle(java.lang.String fundTitle);
    
    /**
     * Sets (as xml) the "FundTitle" element
     */
    void xsetFundTitle(com.cibeg.www.esb.common.v2_0.simpletypes.NC255Type fundTitle);
    
    /**
     * Unsets the "FundTitle" element
     */
    void unsetFundTitle();
    
    /**
     * Gets the "Nav" element
     */
    java.math.BigDecimal getNav();
    
    /**
     * Gets (as xml) the "Nav" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type xgetNav();
    
    /**
     * Sets the "Nav" element
     */
    void setNav(java.math.BigDecimal nav);
    
    /**
     * Sets (as xml) the "Nav" element
     */
    void xsetNav(com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type nav);
    
    /**
     * Gets the "NavDate" element
     */
    java.util.Calendar getNavDate();
    
    /**
     * Gets (as xml) the "NavDate" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetNavDate();
    
    /**
     * Sets the "NavDate" element
     */
    void setNavDate(java.util.Calendar navDate);
    
    /**
     * Sets (as xml) the "NavDate" element
     */
    void xsetNavDate(com.cibeg.www.esb.common.v2_0.simpletypes.DateType navDate);
    
    /**
     * Gets the "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType getStatusRec();
    
    /**
     * True if has "StatusRec" element
     */
    boolean isSetStatusRec();
    
    /**
     * Sets the "StatusRec" element
     */
    void setStatusRec(com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType statusRec);
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.StatusRecType addNewStatusRec();
    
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
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.RetrieveMutualFundNavRespType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
