/*
 * XML Type:  CardAccountType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment;


/**
 * An XML CardAccountType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface CardAccountType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardAccountType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("cardaccounttype84dbtype");
    
    /**
     * Gets the "LoadAmount" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getLoadAmount();
    
    /**
     * True if has "LoadAmount" element
     */
    boolean isSetLoadAmount();
    
    /**
     * Sets the "LoadAmount" element
     */
    void setLoadAmount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType loadAmount);
    
    /**
     * Appends and returns a new empty "LoadAmount" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewLoadAmount();
    
    /**
     * Unsets the "LoadAmount" element
     */
    void unsetLoadAmount();
    
    /**
     * Gets the "BillingAmount" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getBillingAmount();
    
    /**
     * True if has "BillingAmount" element
     */
    boolean isSetBillingAmount();
    
    /**
     * Sets the "BillingAmount" element
     */
    void setBillingAmount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType billingAmount);
    
    /**
     * Appends and returns a new empty "BillingAmount" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewBillingAmount();
    
    /**
     * Unsets the "BillingAmount" element
     */
    void unsetBillingAmount();
    
    /**
     * Gets the "Commission" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getCommission();
    
    /**
     * True if has "Commission" element
     */
    boolean isSetCommission();
    
    /**
     * Sets the "Commission" element
     */
    void setCommission(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType commission);
    
    /**
     * Appends and returns a new empty "Commission" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewCommission();
    
    /**
     * Unsets the "Commission" element
     */
    void unsetCommission();
    
    /**
     * Gets the "ForexRate" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getForexRate();
    
    /**
     * True if has "ForexRate" element
     */
    boolean isSetForexRate();
    
    /**
     * Sets the "ForexRate" element
     */
    void setForexRate(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType forexRate);
    
    /**
     * Appends and returns a new empty "ForexRate" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewForexRate();
    
    /**
     * Unsets the "ForexRate" element
     */
    void unsetForexRate();
    
    /**
     * Gets the "AvailableBalance" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getAvailableBalance();
    
    /**
     * True if has "AvailableBalance" element
     */
    boolean isSetAvailableBalance();
    
    /**
     * Sets the "AvailableBalance" element
     */
    void setAvailableBalance(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType availableBalance);
    
    /**
     * Appends and returns a new empty "AvailableBalance" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewAvailableBalance();
    
    /**
     * Unsets the "AvailableBalance" element
     */
    void unsetAvailableBalance();
    
    /**
     * Gets the "BlockedAmount" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType getBlockedAmount();
    
    /**
     * True if has "BlockedAmount" element
     */
    boolean isSetBlockedAmount();
    
    /**
     * Sets the "BlockedAmount" element
     */
    void setBlockedAmount(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType blockedAmount);
    
    /**
     * Appends and returns a new empty "BlockedAmount" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.AmountType addNewBlockedAmount();
    
    /**
     * Unsets the "BlockedAmount" element
     */
    void unsetBlockedAmount();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType newInstance() {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.CardAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
