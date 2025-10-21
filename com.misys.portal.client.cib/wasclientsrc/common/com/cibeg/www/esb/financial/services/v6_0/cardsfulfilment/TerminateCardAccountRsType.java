/*
 * XML Type:  TerminateCardAccountRsType
 * Namespace: http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment;


/**
 * An XML TerminateCardAccountRsType(@http://www.cibeg.com/esb/financial/services/v6.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface TerminateCardAccountRsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TerminateCardAccountRsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("terminatecardaccountrstypeede9type");
    
    /**
     * Gets the "ReferenceId" element
     */
    java.lang.String getReferenceId();
    
    /**
     * Gets (as xml) the "ReferenceId" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type xgetReferenceId();
    
    /**
     * True if has "ReferenceId" element
     */
    boolean isSetReferenceId();
    
    /**
     * Sets the "ReferenceId" element
     */
    void setReferenceId(java.lang.String referenceId);
    
    /**
     * Sets (as xml) the "ReferenceId" element
     */
    void xsetReferenceId(com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type referenceId);
    
    /**
     * Unsets the "ReferenceId" element
     */
    void unsetReferenceId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType newInstance() {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v6_0.cardsfulfilment.TerminateCardAccountRsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
