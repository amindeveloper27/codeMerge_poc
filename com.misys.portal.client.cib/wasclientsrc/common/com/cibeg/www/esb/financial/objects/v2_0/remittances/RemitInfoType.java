/*
 * XML Type:  RemitInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances;


/**
 * An XML RemitInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public interface RemitInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RemitInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sDF872781B3DBA97D538428F91B02A57B").resolveHandle("remitinfotype7dcbtype");
    
    /**
     * Gets the "CreditorData" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType getCreditorData();
    
    /**
     * True if has "CreditorData" element
     */
    boolean isSetCreditorData();
    
    /**
     * Sets the "CreditorData" element
     */
    void setCreditorData(com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType creditorData);
    
    /**
     * Appends and returns a new empty "CreditorData" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.CreditorDataType addNewCreditorData();
    
    /**
     * Unsets the "CreditorData" element
     */
    void unsetCreditorData();
    
    /**
     * Gets the "TransferInfo" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType getTransferInfo();
    
    /**
     * Sets the "TransferInfo" element
     */
    void setTransferInfo(com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType transferInfo);
    
    /**
     * Appends and returns a new empty "TransferInfo" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.TranferInfoType addNewTransferInfo();
    
    /**
     * Gets the "PmtInstruction" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType getPmtInstruction();
    
    /**
     * True if has "PmtInstruction" element
     */
    boolean isSetPmtInstruction();
    
    /**
     * Sets the "PmtInstruction" element
     */
    void setPmtInstruction(com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType pmtInstruction);
    
    /**
     * Appends and returns a new empty "PmtInstruction" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.PmtInstructionType addNewPmtInstruction();
    
    /**
     * Unsets the "PmtInstruction" element
     */
    void unsetPmtInstruction();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.RemitInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
