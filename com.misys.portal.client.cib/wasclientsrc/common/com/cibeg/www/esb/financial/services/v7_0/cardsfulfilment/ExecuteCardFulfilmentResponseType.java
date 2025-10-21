/*
 * XML Type:  ExecuteCardFulfilmentResponseType
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment;


/**
 * An XML ExecuteCardFulfilmentResponseType(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface ExecuteCardFulfilmentResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExecuteCardFulfilmentResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("executecardfulfilmentresponsetype2b09type");
    
    /**
     * Gets the "Action" element
     */
    java.lang.String getAction();
    
    /**
     * Gets (as xml) the "Action" element
     */
    org.apache.xmlbeans.XmlString xgetAction();
    
    /**
     * True if has "Action" element
     */
    boolean isSetAction();
    
    /**
     * Sets the "Action" element
     */
    void setAction(java.lang.String action);
    
    /**
     * Sets (as xml) the "Action" element
     */
    void xsetAction(org.apache.xmlbeans.XmlString action);
    
    /**
     * Unsets the "Action" element
     */
    void unsetAction();
    
    /**
     * Gets the "ExternalRefCode" element
     */
    java.lang.String getExternalRefCode();
    
    /**
     * Gets (as xml) the "ExternalRefCode" element
     */
    org.apache.xmlbeans.XmlString xgetExternalRefCode();
    
    /**
     * True if has "ExternalRefCode" element
     */
    boolean isSetExternalRefCode();
    
    /**
     * Sets the "ExternalRefCode" element
     */
    void setExternalRefCode(java.lang.String externalRefCode);
    
    /**
     * Sets (as xml) the "ExternalRefCode" element
     */
    void xsetExternalRefCode(org.apache.xmlbeans.XmlString externalRefCode);
    
    /**
     * Unsets the "ExternalRefCode" element
     */
    void unsetExternalRefCode();
    
    /**
     * Gets the "SourceAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType getSourceAccount();
    
    /**
     * True if has "SourceAccount" element
     */
    boolean isSetSourceAccount();
    
    /**
     * Sets the "SourceAccount" element
     */
    void setSourceAccount(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType sourceAccount);
    
    /**
     * Appends and returns a new empty "SourceAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType addNewSourceAccount();
    
    /**
     * Unsets the "SourceAccount" element
     */
    void unsetSourceAccount();
    
    /**
     * Gets the "DestinationAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType getDestinationAccount();
    
    /**
     * True if has "DestinationAccount" element
     */
    boolean isSetDestinationAccount();
    
    /**
     * Sets the "DestinationAccount" element
     */
    void setDestinationAccount(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType destinationAccount);
    
    /**
     * Appends and returns a new empty "DestinationAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType addNewDestinationAccount();
    
    /**
     * Unsets the "DestinationAccount" element
     */
    void unsetDestinationAccount();
    
    /**
     * Gets the "ExternalAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType getExternalAccount();
    
    /**
     * True if has "ExternalAccount" element
     */
    boolean isSetExternalAccount();
    
    /**
     * Sets the "ExternalAccount" element
     */
    void setExternalAccount(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType externalAccount);
    
    /**
     * Appends and returns a new empty "ExternalAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType addNewExternalAccount();
    
    /**
     * Unsets the "ExternalAccount" element
     */
    void unsetExternalAccount();
    
    /**
     * Gets the "CardAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType getCardAccount();
    
    /**
     * True if has "CardAccount" element
     */
    boolean isSetCardAccount();
    
    /**
     * Sets the "CardAccount" element
     */
    void setCardAccount(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType cardAccount);
    
    /**
     * Appends and returns a new empty "CardAccount" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountType addNewCardAccount();
    
    /**
     * Unsets the "CardAccount" element
     */
    void unsetCardAccount();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType newInstance() {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ExecuteCardFulfilmentResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
