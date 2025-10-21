/*
 * XML Type:  ProductSelKeysType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping;


/**
 * An XML ProductSelKeysType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public interface ProductSelKeysType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProductSelKeysType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s15E6BE27B049C7007FE064DB9C6C5B5E").resolveHandle("productselkeystypeecb2type");
    
    /**
     * Gets the "ProductPartyIdent" element
     */
    java.lang.String getProductPartyIdent();
    
    /**
     * Gets (as xml) the "ProductPartyIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetProductPartyIdent();
    
    /**
     * Sets the "ProductPartyIdent" element
     */
    void setProductPartyIdent(java.lang.String productPartyIdent);
    
    /**
     * Sets (as xml) the "ProductPartyIdent" element
     */
    void xsetProductPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type productPartyIdent);
    
    /**
     * Gets the "ProductIdent" element
     */
    java.lang.String getProductIdent();
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetProductIdent();
    
    /**
     * Sets the "ProductIdent" element
     */
    void setProductIdent(java.lang.String productIdent);
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    void xsetProductIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type productIdent);
    
    /**
     * Gets the "ProductType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType.Enum getProductType();
    
    /**
     * Gets (as xml) the "ProductType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType xgetProductType();
    
    /**
     * Sets the "ProductType" element
     */
    void setProductType(com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType.Enum productType);
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    void xsetProductType(com.cibeg.www.esb.common.v5_5.enums.ProductTypesEnumType productType);
    
    /**
     * Gets the "FromDt" element
     */
    java.util.Calendar getFromDt();
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetFromDt();
    
    /**
     * True if has "FromDt" element
     */
    boolean isSetFromDt();
    
    /**
     * Sets the "FromDt" element
     */
    void setFromDt(java.util.Calendar fromDt);
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    void xsetFromDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType fromDt);
    
    /**
     * Unsets the "FromDt" element
     */
    void unsetFromDt();
    
    /**
     * Gets the "ToDt" element
     */
    java.util.Calendar getToDt();
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetToDt();
    
    /**
     * True if has "ToDt" element
     */
    boolean isSetToDt();
    
    /**
     * Sets the "ToDt" element
     */
    void setToDt(java.util.Calendar toDt);
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    void xsetToDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType toDt);
    
    /**
     * Unsets the "ToDt" element
     */
    void unsetToDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.ProductSelKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
