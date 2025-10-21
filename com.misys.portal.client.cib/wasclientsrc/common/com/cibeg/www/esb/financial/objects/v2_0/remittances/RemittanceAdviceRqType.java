/*
 * XML Type:  RemittanceAdviceRqType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances;


/**
 * An XML RemittanceAdviceRqType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public interface RemittanceAdviceRqType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RemittanceAdviceRqType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sDF872781B3DBA97D538428F91B02A57B").resolveHandle("remittanceadvicerqtypefdfftype");
    
    /**
     * Gets the "TransferId" element
     */
    java.lang.String getTransferId();
    
    /**
     * Gets (as xml) the "TransferId" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetTransferId();
    
    /**
     * True if has "TransferId" element
     */
    boolean isSetTransferId();
    
    /**
     * Sets the "TransferId" element
     */
    void setTransferId(java.lang.String transferId);
    
    /**
     * Sets (as xml) the "TransferId" element
     */
    void xsetTransferId(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type transferId);
    
    /**
     * Unsets the "TransferId" element
     */
    void unsetTransferId();
    
    /**
     * Gets the "TellerRef" element
     */
    java.lang.String getTellerRef();
    
    /**
     * Gets (as xml) the "TellerRef" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetTellerRef();
    
    /**
     * True if has "TellerRef" element
     */
    boolean isSetTellerRef();
    
    /**
     * Sets the "TellerRef" element
     */
    void setTellerRef(java.lang.String tellerRef);
    
    /**
     * Sets (as xml) the "TellerRef" element
     */
    void xsetTellerRef(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type tellerRef);
    
    /**
     * Unsets the "TellerRef" element
     */
    void unsetTellerRef();
    
    /**
     * Gets the "AdviceType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.TransferAdviceTypeEnum.Enum getAdviceType();
    
    /**
     * Gets (as xml) the "AdviceType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.TransferAdviceTypeEnum xgetAdviceType();
    
    /**
     * Sets the "AdviceType" element
     */
    void setAdviceType(com.cibeg.www.esb.common.v2_0.enums.TransferAdviceTypeEnum.Enum adviceType);
    
    /**
     * Sets (as xml) the "AdviceType" element
     */
    void xsetAdviceType(com.cibeg.www.esb.common.v2_0.enums.TransferAdviceTypeEnum adviceType);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemittanceAdviceRqType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
