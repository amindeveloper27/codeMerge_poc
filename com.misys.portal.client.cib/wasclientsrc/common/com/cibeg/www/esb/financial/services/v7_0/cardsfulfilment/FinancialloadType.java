/*
 * XML Type:  FinancialloadType
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment;


/**
 * An XML FinancialloadType(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface FinancialloadType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FinancialloadType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("financialloadtype7faatype");
    
    /**
     * Gets the "Action" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ActionType getAction();
    
    /**
     * Sets the "Action" element
     */
    void setAction(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ActionType action);
    
    /**
     * Appends and returns a new empty "Action" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.ActionType addNewAction();
    
    /**
     * Gets the "LoadInfo" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.LoadInfoType getLoadInfo();
    
    /**
     * Sets the "LoadInfo" element
     */
    void setLoadInfo(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.LoadInfoType loadInfo);
    
    /**
     * Appends and returns a new empty "LoadInfo" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.LoadInfoType addNewLoadInfo();
    
    /**
     * Gets the "ExternalRefCode" element
     */
    java.lang.String getExternalRefCode();
    
    /**
     * Gets (as xml) the "ExternalRefCode" element
     */
    org.apache.xmlbeans.XmlString xgetExternalRefCode();
    
    /**
     * Sets the "ExternalRefCode" element
     */
    void setExternalRefCode(java.lang.String externalRefCode);
    
    /**
     * Sets (as xml) the "ExternalRefCode" element
     */
    void xsetExternalRefCode(org.apache.xmlbeans.XmlString externalRefCode);
    
    /**
     * Gets the "ValueDate" element
     */
    java.util.Calendar getValueDate();
    
    /**
     * Gets (as xml) the "ValueDate" element
     */
    org.apache.xmlbeans.XmlDate xgetValueDate();
    
    /**
     * True if has "ValueDate" element
     */
    boolean isSetValueDate();
    
    /**
     * Sets the "ValueDate" element
     */
    void setValueDate(java.util.Calendar valueDate);
    
    /**
     * Sets (as xml) the "ValueDate" element
     */
    void xsetValueDate(org.apache.xmlbeans.XmlDate valueDate);
    
    /**
     * Unsets the "ValueDate" element
     */
    void unsetValueDate();
    
    /**
     * Gets the "CardAccountDetails" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountDetailsType getCardAccountDetails();
    
    /**
     * Sets the "CardAccountDetails" element
     */
    void setCardAccountDetails(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountDetailsType cardAccountDetails);
    
    /**
     * Appends and returns a new empty "CardAccountDetails" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CardAccountDetailsType addNewCardAccountDetails();
    
    /**
     * Gets the "DateTimeDetails" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.DateTimeDetailsType getDateTimeDetails();
    
    /**
     * True if has "DateTimeDetails" element
     */
    boolean isSetDateTimeDetails();
    
    /**
     * Sets the "DateTimeDetails" element
     */
    void setDateTimeDetails(com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.DateTimeDetailsType dateTimeDetails);
    
    /**
     * Appends and returns a new empty "DateTimeDetails" element
     */
    com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.DateTimeDetailsType addNewDateTimeDetails();
    
    /**
     * Unsets the "DateTimeDetails" element
     */
    void unsetDateTimeDetails();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType newInstance() {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.FinancialloadType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
