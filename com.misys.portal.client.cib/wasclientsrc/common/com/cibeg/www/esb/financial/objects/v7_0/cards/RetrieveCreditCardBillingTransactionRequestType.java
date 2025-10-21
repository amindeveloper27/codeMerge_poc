/*
 * XML Type:  RetrieveCreditCardBillingTransactionRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML RetrieveCreditCardBillingTransactionRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface RetrieveCreditCardBillingTransactionRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveCreditCardBillingTransactionRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("retrievecreditcardbillingtransactionrequesttype33f2type");
    
    /**
     * Gets the "CardPartyIdent" element
     */
    java.lang.String getCardPartyIdent();
    
    /**
     * Gets (as xml) the "CardPartyIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type xgetCardPartyIdent();
    
    /**
     * Sets the "CardPartyIdent" element
     */
    void setCardPartyIdent(java.lang.String cardPartyIdent);
    
    /**
     * Sets (as xml) the "CardPartyIdent" element
     */
    void xsetCardPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC11Type cardPartyIdent);
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * True if has "CardIdent" element
     */
    boolean isSetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardIdent);
    
    /**
     * Unsets the "CardIdent" element
     */
    void unsetCardIdent();
    
    /**
     * Gets the "CardGroupAcctIdent" element
     */
    java.lang.String getCardGroupAcctIdent();
    
    /**
     * Gets (as xml) the "CardGroupAcctIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardGroupAcctIdent();
    
    /**
     * True if has "CardGroupAcctIdent" element
     */
    boolean isSetCardGroupAcctIdent();
    
    /**
     * Sets the "CardGroupAcctIdent" element
     */
    void setCardGroupAcctIdent(java.lang.String cardGroupAcctIdent);
    
    /**
     * Sets (as xml) the "CardGroupAcctIdent" element
     */
    void xsetCardGroupAcctIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardGroupAcctIdent);
    
    /**
     * Unsets the "CardGroupAcctIdent" element
     */
    void unsetCardGroupAcctIdent();
    
    /**
     * Gets the "CardSubAcctIdent" element
     */
    java.lang.String getCardSubAcctIdent();
    
    /**
     * Gets (as xml) the "CardSubAcctIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetCardSubAcctIdent();
    
    /**
     * True if has "CardSubAcctIdent" element
     */
    boolean isSetCardSubAcctIdent();
    
    /**
     * Sets the "CardSubAcctIdent" element
     */
    void setCardSubAcctIdent(java.lang.String cardSubAcctIdent);
    
    /**
     * Sets (as xml) the "CardSubAcctIdent" element
     */
    void xsetCardSubAcctIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type cardSubAcctIdent);
    
    /**
     * Unsets the "CardSubAcctIdent" element
     */
    void unsetCardSubAcctIdent();
    
    /**
     * Gets the "ReportType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType.Enum getReportType();
    
    /**
     * Gets (as xml) the "ReportType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType xgetReportType();
    
    /**
     * Sets the "ReportType" element
     */
    void setReportType(com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType.Enum reportType);
    
    /**
     * Sets (as xml) the "ReportType" element
     */
    void xsetReportType(com.cibeg.www.esb.common.v7_0.enums.CreditCardBillingReportTypeEnumType reportType);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.RetrieveCreditCardBillingTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
