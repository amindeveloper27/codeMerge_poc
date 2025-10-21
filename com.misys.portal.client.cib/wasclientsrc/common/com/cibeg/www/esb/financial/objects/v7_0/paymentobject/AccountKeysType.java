/*
 * XML Type:  AccountKeysType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/paymentObject
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.paymentobject;


/**
 * An XML AccountKeysType(@http://www.cibeg.com/esb/financial/objects/v7.0/paymentObject).
 *
 * This is a complex type.
 */
public interface AccountKeysType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountKeysType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("accountkeystype6d8etype");
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type acctNum);
    
    /**
     * Gets the "AcctType" element
     */
    java.lang.String getAcctType();
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetAcctType();
    
    /**
     * Sets the "AcctType" element
     */
    void setAcctType(java.lang.String acctType);
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    void xsetAcctType(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType acctType);
    
    /**
     * Gets the "BranchIdent" element
     */
    java.lang.String getBranchIdent();
    
    /**
     * Gets (as xml) the "BranchIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type xgetBranchIdent();
    
    /**
     * Sets the "BranchIdent" element
     */
    void setBranchIdent(java.lang.String branchIdent);
    
    /**
     * Sets (as xml) the "BranchIdent" element
     */
    void xsetBranchIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC22Type branchIdent);
    
    /**
     * Gets the "BBAN" element
     */
    java.lang.String getBBAN();
    
    /**
     * Gets (as xml) the "BBAN" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type xgetBBAN();
    
    /**
     * Sets the "BBAN" element
     */
    void setBBAN(java.lang.String bban);
    
    /**
     * Sets (as xml) the "BBAN" element
     */
    void xsetBBAN(com.cibeg.www.esb.common.v7_0.simpletypes.NC30Type bban);
    
    /**
     * Gets the "IBAN" element
     */
    java.lang.String getIBAN();
    
    /**
     * Gets (as xml) the "IBAN" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetIBAN();
    
    /**
     * Sets the "IBAN" element
     */
    void setIBAN(java.lang.String iban);
    
    /**
     * Sets (as xml) the "IBAN" element
     */
    void xsetIBAN(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type iban);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.paymentobject.AccountKeysType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
