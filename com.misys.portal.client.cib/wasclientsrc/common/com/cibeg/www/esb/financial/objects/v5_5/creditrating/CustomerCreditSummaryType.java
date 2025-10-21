/*
 * XML Type:  CustomerCreditSummaryType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.creditrating;


/**
 * An XML CustomerCreditSummaryType(@http://www.cibeg.com/esb/financial/objects/v5.5/creditrating).
 *
 * This is a complex type.
 */
public interface CustomerCreditSummaryType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CustomerCreditSummaryType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("customercreditsummarytype417ctype");
    
    /**
     * Gets the "ActiveLoans" element
     */
    java.lang.String getActiveLoans();
    
    /**
     * Gets (as xml) the "ActiveLoans" element
     */
    org.apache.xmlbeans.XmlString xgetActiveLoans();
    
    /**
     * True if has "ActiveLoans" element
     */
    boolean isSetActiveLoans();
    
    /**
     * Sets the "ActiveLoans" element
     */
    void setActiveLoans(java.lang.String activeLoans);
    
    /**
     * Sets (as xml) the "ActiveLoans" element
     */
    void xsetActiveLoans(org.apache.xmlbeans.XmlString activeLoans);
    
    /**
     * Unsets the "ActiveLoans" element
     */
    void unsetActiveLoans();
    
    /**
     * Gets the "MembersCount" element
     */
    java.lang.String getMembersCount();
    
    /**
     * Gets (as xml) the "MembersCount" element
     */
    org.apache.xmlbeans.XmlString xgetMembersCount();
    
    /**
     * True if has "MembersCount" element
     */
    boolean isSetMembersCount();
    
    /**
     * Sets the "MembersCount" element
     */
    void setMembersCount(java.lang.String membersCount);
    
    /**
     * Sets (as xml) the "MembersCount" element
     */
    void xsetMembersCount(org.apache.xmlbeans.XmlString membersCount);
    
    /**
     * Unsets the "MembersCount" element
     */
    void unsetMembersCount();
    
    /**
     * Gets the "TotLimits" element
     */
    java.lang.String getTotLimits();
    
    /**
     * Gets (as xml) the "TotLimits" element
     */
    org.apache.xmlbeans.XmlString xgetTotLimits();
    
    /**
     * True if has "TotLimits" element
     */
    boolean isSetTotLimits();
    
    /**
     * Sets the "TotLimits" element
     */
    void setTotLimits(java.lang.String totLimits);
    
    /**
     * Sets (as xml) the "TotLimits" element
     */
    void xsetTotLimits(org.apache.xmlbeans.XmlString totLimits);
    
    /**
     * Unsets the "TotLimits" element
     */
    void unsetTotLimits();
    
    /**
     * Gets the "TotBalance" element
     */
    java.lang.String getTotBalance();
    
    /**
     * Gets (as xml) the "TotBalance" element
     */
    org.apache.xmlbeans.XmlString xgetTotBalance();
    
    /**
     * True if has "TotBalance" element
     */
    boolean isSetTotBalance();
    
    /**
     * Sets the "TotBalance" element
     */
    void setTotBalance(java.lang.String totBalance);
    
    /**
     * Sets (as xml) the "TotBalance" element
     */
    void xsetTotBalance(org.apache.xmlbeans.XmlString totBalance);
    
    /**
     * Unsets the "TotBalance" element
     */
    void unsetTotBalance();
    
    /**
     * Gets the "DisChequeNum" element
     */
    java.lang.String getDisChequeNum();
    
    /**
     * Gets (as xml) the "DisChequeNum" element
     */
    org.apache.xmlbeans.XmlString xgetDisChequeNum();
    
    /**
     * True if has "DisChequeNum" element
     */
    boolean isSetDisChequeNum();
    
    /**
     * Sets the "DisChequeNum" element
     */
    void setDisChequeNum(java.lang.String disChequeNum);
    
    /**
     * Sets (as xml) the "DisChequeNum" element
     */
    void xsetDisChequeNum(org.apache.xmlbeans.XmlString disChequeNum);
    
    /**
     * Unsets the "DisChequeNum" element
     */
    void unsetDisChequeNum();
    
    /**
     * Gets the "DishonouredDt" element
     */
    java.lang.String getDishonouredDt();
    
    /**
     * Gets (as xml) the "DishonouredDt" element
     */
    org.apache.xmlbeans.XmlString xgetDishonouredDt();
    
    /**
     * True if has "DishonouredDt" element
     */
    boolean isSetDishonouredDt();
    
    /**
     * Sets the "DishonouredDt" element
     */
    void setDishonouredDt(java.lang.String dishonouredDt);
    
    /**
     * Sets (as xml) the "DishonouredDt" element
     */
    void xsetDishonouredDt(org.apache.xmlbeans.XmlString dishonouredDt);
    
    /**
     * Unsets the "DishonouredDt" element
     */
    void unsetDishonouredDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.creditrating.CustomerCreditSummaryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
