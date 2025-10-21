/*
 * XML Type:  IntermediaryBankType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.remittances;


/**
 * An XML IntermediaryBankType(@http://www.cibeg.com/esb/financial/objects/v2.0/remittances).
 *
 * This is a complex type.
 */
public interface IntermediaryBankType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(IntermediaryBankType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sDF872781B3DBA97D538428F91B02A57B").resolveHandle("intermediarybanktype54d5type");
    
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
     * Gets the "IntermediaryAcctNum" element
     */
    java.lang.String getIntermediaryAcctNum();
    
    /**
     * Gets (as xml) the "IntermediaryAcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetIntermediaryAcctNum();
    
    /**
     * True if has "IntermediaryAcctNum" element
     */
    boolean isSetIntermediaryAcctNum();
    
    /**
     * Sets the "IntermediaryAcctNum" element
     */
    void setIntermediaryAcctNum(java.lang.String intermediaryAcctNum);
    
    /**
     * Sets (as xml) the "IntermediaryAcctNum" element
     */
    void xsetIntermediaryAcctNum(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType intermediaryAcctNum);
    
    /**
     * Unsets the "IntermediaryAcctNum" element
     */
    void unsetIntermediaryAcctNum();
    
    /**
     * Gets the "ClearingType" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType getClearingType();
    
    /**
     * True if has "ClearingType" element
     */
    boolean isSetClearingType();
    
    /**
     * Sets the "ClearingType" element
     */
    void setClearingType(com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType clearingType);
    
    /**
     * Appends and returns a new empty "ClearingType" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.payments.ClearingType addNewClearingType();
    
    /**
     * Unsets the "ClearingType" element
     */
    void unsetClearingType();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.remittances.IntermediaryBankType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
