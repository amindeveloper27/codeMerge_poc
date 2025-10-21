/*
 * XML Type:  ExecuteCardFulfilmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment;


/**
 * An XML ExecuteCardFulfilmentRequestType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface ExecuteCardFulfilmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExecuteCardFulfilmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("executecardfulfilmentrequesttypee106type");
    
    /**
     * Gets the "Financialload" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.FinancialloadType getFinancialload();
    
    /**
     * True if has "Financialload" element
     */
    boolean isSetFinancialload();
    
    /**
     * Sets the "Financialload" element
     */
    void setFinancialload(com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.FinancialloadType financialload);
    
    /**
     * Appends and returns a new empty "Financialload" element
     */
    com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.FinancialloadType addNewFinancialload();
    
    /**
     * Unsets the "Financialload" element
     */
    void unsetFinancialload();
    
    /**
     * Gets the "CardType" element
     */
    java.lang.String getCardType();
    
    /**
     * Gets (as xml) the "CardType" element
     */
    org.apache.xmlbeans.XmlString xgetCardType();
    
    /**
     * Sets the "CardType" element
     */
    void setCardType(java.lang.String cardType);
    
    /**
     * Sets (as xml) the "CardType" element
     */
    void xsetCardType(org.apache.xmlbeans.XmlString cardType);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.ExecuteCardFulfilmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
