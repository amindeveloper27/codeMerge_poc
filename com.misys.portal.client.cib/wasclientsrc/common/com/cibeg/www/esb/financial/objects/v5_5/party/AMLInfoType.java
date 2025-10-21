/*
 * XML Type:  AMLInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML AMLInfoType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface AMLInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AMLInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("amlinfotype20dftype");
    
    /**
     * Gets the "AMLCheck" element
     */
    java.lang.String getAMLCheck();
    
    /**
     * Gets (as xml) the "AMLCheck" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type xgetAMLCheck();
    
    /**
     * True if has "AMLCheck" element
     */
    boolean isSetAMLCheck();
    
    /**
     * Sets the "AMLCheck" element
     */
    void setAMLCheck(java.lang.String amlCheck);
    
    /**
     * Sets (as xml) the "AMLCheck" element
     */
    void xsetAMLCheck(com.cibeg.www.esb.common.v5_5.simpletypes.NC4Type amlCheck);
    
    /**
     * Unsets the "AMLCheck" element
     */
    void unsetAMLCheck();
    
    /**
     * Gets the "AmlResult" element
     */
    java.lang.String getAmlResult();
    
    /**
     * Gets (as xml) the "AmlResult" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetAmlResult();
    
    /**
     * True if has "AmlResult" element
     */
    boolean isSetAmlResult();
    
    /**
     * Sets the "AmlResult" element
     */
    void setAmlResult(java.lang.String amlResult);
    
    /**
     * Sets (as xml) the "AmlResult" element
     */
    void xsetAmlResult(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type amlResult);
    
    /**
     * Unsets the "AmlResult" element
     */
    void unsetAmlResult();
    
    /**
     * Gets the "AMLResultDt" element
     */
    java.util.Calendar getAMLResultDt();
    
    /**
     * Gets (as xml) the "AMLResultDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetAMLResultDt();
    
    /**
     * True if has "AMLResultDt" element
     */
    boolean isSetAMLResultDt();
    
    /**
     * Sets the "AMLResultDt" element
     */
    void setAMLResultDt(java.util.Calendar amlResultDt);
    
    /**
     * Sets (as xml) the "AMLResultDt" element
     */
    void xsetAMLResultDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType amlResultDt);
    
    /**
     * Unsets the "AMLResultDt" element
     */
    void unsetAMLResultDt();
    
    /**
     * Gets the "BankDept" element
     */
    java.lang.String getBankDept();
    
    /**
     * Gets (as xml) the "BankDept" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetBankDept();
    
    /**
     * True if has "BankDept" element
     */
    boolean isSetBankDept();
    
    /**
     * Sets the "BankDept" element
     */
    void setBankDept(java.lang.String bankDept);
    
    /**
     * Sets (as xml) the "BankDept" element
     */
    void xsetBankDept(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type bankDept);
    
    /**
     * Unsets the "BankDept" element
     */
    void unsetBankDept();
    
    /**
     * Gets the "OrginatBranch" element
     */
    java.lang.String getOrginatBranch();
    
    /**
     * Gets (as xml) the "OrginatBranch" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetOrginatBranch();
    
    /**
     * True if has "OrginatBranch" element
     */
    boolean isSetOrginatBranch();
    
    /**
     * Sets the "OrginatBranch" element
     */
    void setOrginatBranch(java.lang.String orginatBranch);
    
    /**
     * Sets (as xml) the "OrginatBranch" element
     */
    void xsetOrginatBranch(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type orginatBranch);
    
    /**
     * Unsets the "OrginatBranch" element
     */
    void unsetOrginatBranch();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.AMLInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
