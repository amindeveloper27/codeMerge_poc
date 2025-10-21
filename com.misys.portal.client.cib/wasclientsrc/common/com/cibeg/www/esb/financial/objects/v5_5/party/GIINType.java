/*
 * XML Type:  GIINType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.GIINType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML GIINType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface GIINType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(GIINType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("giintype78aatype");
    
    /**
     * Gets the "GIINIdent" element
     */
    java.lang.String getGIINIdent();
    
    /**
     * Gets (as xml) the "GIINIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetGIINIdent();
    
    /**
     * True if has "GIINIdent" element
     */
    boolean isSetGIINIdent();
    
    /**
     * Sets the "GIINIdent" element
     */
    void setGIINIdent(java.lang.String giinIdent);
    
    /**
     * Sets (as xml) the "GIINIdent" element
     */
    void xsetGIINIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type giinIdent);
    
    /**
     * Unsets the "GIINIdent" element
     */
    void unsetGIINIdent();
    
    /**
     * Gets the "GIINStatus" element
     */
    java.lang.String getGIINStatus();
    
    /**
     * Gets (as xml) the "GIINStatus" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetGIINStatus();
    
    /**
     * True if has "GIINStatus" element
     */
    boolean isSetGIINStatus();
    
    /**
     * Sets the "GIINStatus" element
     */
    void setGIINStatus(java.lang.String giinStatus);
    
    /**
     * Sets (as xml) the "GIINStatus" element
     */
    void xsetGIINStatus(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type giinStatus);
    
    /**
     * Unsets the "GIINStatus" element
     */
    void unsetGIINStatus();
    
    /**
     * Gets the "GINStatusDt" element
     */
    java.util.Calendar getGINStatusDt();
    
    /**
     * Gets (as xml) the "GINStatusDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetGINStatusDt();
    
    /**
     * True if has "GINStatusDt" element
     */
    boolean isSetGINStatusDt();
    
    /**
     * Sets the "GINStatusDt" element
     */
    void setGINStatusDt(java.util.Calendar ginStatusDt);
    
    /**
     * Sets (as xml) the "GINStatusDt" element
     */
    void xsetGINStatusDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType ginStatusDt);
    
    /**
     * Unsets the "GINStatusDt" element
     */
    void unsetGINStatusDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.GIINType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.GIINType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
