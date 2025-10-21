/*
 * XML Type:  LegalSelKeyTypes
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes;


/**
 * An XML LegalSelKeyTypes(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public interface LegalSelKeyTypes extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LegalSelKeyTypes.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("legalselkeytypesd808type");
    
    /**
     * Gets the "LegalIdentType" element
     */
    java.lang.String getLegalIdentType();
    
    /**
     * Gets (as xml) the "LegalIdentType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType xgetLegalIdentType();
    
    /**
     * Sets the "LegalIdentType" element
     */
    void setLegalIdentType(java.lang.String legalIdentType);
    
    /**
     * Sets (as xml) the "LegalIdentType" element
     */
    void xsetLegalIdentType(com.cibeg.www.esb.common.v6_0.enums.LegalSelKeysEnumType legalIdentType);
    
    /**
     * Gets the "LegalIdentValue" element
     */
    java.lang.String getLegalIdentValue();
    
    /**
     * Gets (as xml) the "LegalIdentValue" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetLegalIdentValue();
    
    /**
     * Sets the "LegalIdentValue" element
     */
    void setLegalIdentValue(java.lang.String legalIdentValue);
    
    /**
     * Sets (as xml) the "LegalIdentValue" element
     */
    void xsetLegalIdentValue(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type legalIdentValue);
    
    /**
     * Gets the "FromDt" element
     */
    java.util.Calendar getFromDt();
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetFromDt();
    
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
    void xsetFromDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType fromDt);
    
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
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetToDt();
    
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
    void xsetToDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType toDt);
    
    /**
     * Unsets the "ToDt" element
     */
    void unsetToDt();
    
    /**
     * Gets the "RecCtrlIn" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType getRecCtrlIn();
    
    /**
     * True if has "RecCtrlIn" element
     */
    boolean isSetRecCtrlIn();
    
    /**
     * Sets the "RecCtrlIn" element
     */
    void setRecCtrlIn(com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType recCtrlIn);
    
    /**
     * Appends and returns a new empty "RecCtrlIn" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.RecCtrlInType addNewRecCtrlIn();
    
    /**
     * Unsets the "RecCtrlIn" element
     */
    void unsetRecCtrlIn();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LegalSelKeyTypes) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
