/*
 * XML Type:  CardAccountDetails
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML CardAccountDetails(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface CardAccountDetails extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardAccountDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardaccountdetailsa1e8type");
    
    /**
     * Gets the "AccountNumber" element
     */
    java.lang.String getAccountNumber();
    
    /**
     * Gets (as xml) the "AccountNumber" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetAccountNumber();
    
    /**
     * Sets the "AccountNumber" element
     */
    void setAccountNumber(java.lang.String accountNumber);
    
    /**
     * Sets (as xml) the "AccountNumber" element
     */
    void xsetAccountNumber(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType accountNumber);
    
    /**
     * Gets the "AccountTitle" element
     */
    java.lang.String getAccountTitle();
    
    /**
     * Gets (as xml) the "AccountTitle" element
     */
    org.apache.xmlbeans.XmlString xgetAccountTitle();
    
    /**
     * True if has "AccountTitle" element
     */
    boolean isSetAccountTitle();
    
    /**
     * Sets the "AccountTitle" element
     */
    void setAccountTitle(java.lang.String accountTitle);
    
    /**
     * Sets (as xml) the "AccountTitle" element
     */
    void xsetAccountTitle(org.apache.xmlbeans.XmlString accountTitle);
    
    /**
     * Unsets the "AccountTitle" element
     */
    void unsetAccountTitle();
    
    /**
     * Gets the "IsDefault" element
     */
    boolean getIsDefault();
    
    /**
     * Gets (as xml) the "IsDefault" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIsDefault();
    
    /**
     * True if has "IsDefault" element
     */
    boolean isSetIsDefault();
    
    /**
     * Sets the "IsDefault" element
     */
    void setIsDefault(boolean isDefault);
    
    /**
     * Sets (as xml) the "IsDefault" element
     */
    void xsetIsDefault(org.apache.xmlbeans.XmlBoolean isDefault);
    
    /**
     * Unsets the "IsDefault" element
     */
    void unsetIsDefault();
    
    /**
     * Gets the "Currency" element
     */
    java.lang.String getCurrency();
    
    /**
     * Gets (as xml) the "Currency" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.CurrencyCodeValueType xgetCurrency();
    
    /**
     * True if has "Currency" element
     */
    boolean isSetCurrency();
    
    /**
     * Sets the "Currency" element
     */
    void setCurrency(java.lang.String currency);
    
    /**
     * Sets (as xml) the "Currency" element
     */
    void xsetCurrency(com.cibeg.www.esb.common.v7_0.simpletypes.CurrencyCodeValueType currency);
    
    /**
     * Unsets the "Currency" element
     */
    void unsetCurrency();
    
    /**
     * Gets the "AccountType" element
     */
    java.lang.String getAccountType();
    
    /**
     * Gets (as xml) the "AccountType" element
     */
    org.apache.xmlbeans.XmlString xgetAccountType();
    
    /**
     * True if has "AccountType" element
     */
    boolean isSetAccountType();
    
    /**
     * Sets the "AccountType" element
     */
    void setAccountType(java.lang.String accountType);
    
    /**
     * Sets (as xml) the "AccountType" element
     */
    void xsetAccountType(org.apache.xmlbeans.XmlString accountType);
    
    /**
     * Unsets the "AccountType" element
     */
    void unsetAccountType();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardAccountDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
