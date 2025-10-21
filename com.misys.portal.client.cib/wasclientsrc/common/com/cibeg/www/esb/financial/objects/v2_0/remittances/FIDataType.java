/*
 * XML Type:  FIDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances;


/**
 * An XML FIDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public interface FIDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FIDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sDF872781B3DBA97D538428F91B02A57B").resolveHandle("fidatatyped757type");
    
    /**
     * Gets the "Country" element
     */
    java.lang.String getCountry();
    
    /**
     * Gets (as xml) the "Country" element
     */
    org.apache.xmlbeans.XmlString xgetCountry();
    
    /**
     * True if has "Country" element
     */
    boolean isSetCountry();
    
    /**
     * Sets the "Country" element
     */
    void setCountry(java.lang.String country);
    
    /**
     * Sets (as xml) the "Country" element
     */
    void xsetCountry(org.apache.xmlbeans.XmlString country);
    
    /**
     * Unsets the "Country" element
     */
    void unsetCountry();
    
    /**
     * Gets the "BankCode" element
     */
    java.lang.String getBankCode();
    
    /**
     * Gets (as xml) the "BankCode" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type xgetBankCode();
    
    /**
     * True if has "BankCode" element
     */
    boolean isSetBankCode();
    
    /**
     * Sets the "BankCode" element
     */
    void setBankCode(java.lang.String bankCode);
    
    /**
     * Sets (as xml) the "BankCode" element
     */
    void xsetBankCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type bankCode);
    
    /**
     * Unsets the "BankCode" element
     */
    void unsetBankCode();
    
    /**
     * Gets the "BankName" element
     */
    java.lang.String getBankName();
    
    /**
     * Gets (as xml) the "BankName" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetBankName();
    
    /**
     * True if has "BankName" element
     */
    boolean isSetBankName();
    
    /**
     * Sets the "BankName" element
     */
    void setBankName(java.lang.String bankName);
    
    /**
     * Sets (as xml) the "BankName" element
     */
    void xsetBankName(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type bankName);
    
    /**
     * Unsets the "BankName" element
     */
    void unsetBankName();
    
    /**
     * Gets the "BranchCode" element
     */
    java.lang.String getBranchCode();
    
    /**
     * Gets (as xml) the "BranchCode" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type xgetBranchCode();
    
    /**
     * True if has "BranchCode" element
     */
    boolean isSetBranchCode();
    
    /**
     * Sets the "BranchCode" element
     */
    void setBranchCode(java.lang.String branchCode);
    
    /**
     * Sets (as xml) the "BranchCode" element
     */
    void xsetBranchCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC22Type branchCode);
    
    /**
     * Unsets the "BranchCode" element
     */
    void unsetBranchCode();
    
    /**
     * Gets the "BranchName" element
     */
    java.lang.String getBranchName();
    
    /**
     * Gets (as xml) the "BranchName" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.C40Type xgetBranchName();
    
    /**
     * True if has "BranchName" element
     */
    boolean isSetBranchName();
    
    /**
     * Sets the "BranchName" element
     */
    void setBranchName(java.lang.String branchName);
    
    /**
     * Sets (as xml) the "BranchName" element
     */
    void xsetBranchName(com.cibeg.www.esb.common.v2_0.simpletypes.C40Type branchName);
    
    /**
     * Unsets the "BranchName" element
     */
    void unsetBranchName();
    
    /**
     * Gets the "PostAddr" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType getPostAddr();
    
    /**
     * True if has "PostAddr" element
     */
    boolean isSetPostAddr();
    
    /**
     * Sets the "PostAddr" element
     */
    void setPostAddr(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType postAddr);
    
    /**
     * Appends and returns a new empty "PostAddr" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.PostAddrType addNewPostAddr();
    
    /**
     * Unsets the "PostAddr" element
     */
    void unsetPostAddr();
    
    /**
     * Gets the "BIC" element
     */
    java.lang.String getBIC();
    
    /**
     * Gets (as xml) the "BIC" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type xgetBIC();
    
    /**
     * Sets the "BIC" element
     */
    void setBIC(java.lang.String bic);
    
    /**
     * Sets (as xml) the "BIC" element
     */
    void xsetBIC(com.cibeg.www.esb.common.v2_0.simpletypes.NC811Type bic);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
