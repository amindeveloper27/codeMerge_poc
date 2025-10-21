/*
 * XML Type:  RetrieveCreditCardBillingTransactionResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards;


/**
 * An XML RetrieveCreditCardBillingTransactionResponseType(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public interface RetrieveCreditCardBillingTransactionResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveCreditCardBillingTransactionResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("retrievecreditcardbillingtransactionresponsetypec4a5type");
    
    /**
     * Gets the "PmtPlanInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cards.PmttPlanInfoType getPmtPlanInfo();
    
    /**
     * True if has "PmtPlanInfo" element
     */
    boolean isSetPmtPlanInfo();
    
    /**
     * Sets the "PmtPlanInfo" element
     */
    void setPmtPlanInfo(com.cibeg.www.esb.financial.objects.v6_0.cards.PmttPlanInfoType pmtPlanInfo);
    
    /**
     * Appends and returns a new empty "PmtPlanInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cards.PmttPlanInfoType addNewPmtPlanInfo();
    
    /**
     * Unsets the "PmtPlanInfo" element
     */
    void unsetPmtPlanInfo();
    
    /**
     * Gets the "InstalmentList" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentListType getInstalmentList();
    
    /**
     * True if has "InstalmentList" element
     */
    boolean isSetInstalmentList();
    
    /**
     * Sets the "InstalmentList" element
     */
    void setInstalmentList(com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentListType instalmentList);
    
    /**
     * Appends and returns a new empty "InstalmentList" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cards.InstalmentListType addNewInstalmentList();
    
    /**
     * Unsets the "InstalmentList" element
     */
    void unsetInstalmentList();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.RetrieveCreditCardBillingTransactionResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
