/*
 * XML Type:  ProductApplInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.creditrating;


/**
 * An XML ProductApplInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/creditrating).
 *
 * This is a complex type.
 */
public interface ProductApplInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProductApplInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("productapplinfotypece66type");
    
    /**
     * Gets the "ProductType" element
     */
    java.lang.String getProductType();
    
    /**
     * Gets (as xml) the "ProductType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetProductType();
    
    /**
     * Sets the "ProductType" element
     */
    void setProductType(java.lang.String productType);
    
    /**
     * Sets (as xml) the "ProductType" element
     */
    void xsetProductType(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type productType);
    
    /**
     * Gets the "ApplicationNum" element
     */
    java.lang.String getApplicationNum();
    
    /**
     * Gets (as xml) the "ApplicationNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC16Type xgetApplicationNum();
    
    /**
     * Sets the "ApplicationNum" element
     */
    void setApplicationNum(java.lang.String applicationNum);
    
    /**
     * Sets (as xml) the "ApplicationNum" element
     */
    void xsetApplicationNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC16Type applicationNum);
    
    /**
     * Gets the "ApplicationDt" element
     */
    java.util.Calendar getApplicationDt();
    
    /**
     * Gets (as xml) the "ApplicationDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetApplicationDt();
    
    /**
     * True if has "ApplicationDt" element
     */
    boolean isSetApplicationDt();
    
    /**
     * Sets the "ApplicationDt" element
     */
    void setApplicationDt(java.util.Calendar applicationDt);
    
    /**
     * Sets (as xml) the "ApplicationDt" element
     */
    void xsetApplicationDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType applicationDt);
    
    /**
     * Unsets the "ApplicationDt" element
     */
    void unsetApplicationDt();
    
    /**
     * Gets the "ApplicationAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getApplicationAmt();
    
    /**
     * True if has "ApplicationAmt" element
     */
    boolean isSetApplicationAmt();
    
    /**
     * Sets the "ApplicationAmt" element
     */
    void setApplicationAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType applicationAmt);
    
    /**
     * Appends and returns a new empty "ApplicationAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewApplicationAmt();
    
    /**
     * Unsets the "ApplicationAmt" element
     */
    void unsetApplicationAmt();
    
    /**
     * Gets the "LoanAccNum" element
     */
    java.lang.String getLoanAccNum();
    
    /**
     * Gets (as xml) the "LoanAccNum" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetLoanAccNum();
    
    /**
     * True if has "LoanAccNum" element
     */
    boolean isSetLoanAccNum();
    
    /**
     * Sets the "LoanAccNum" element
     */
    void setLoanAccNum(java.lang.String loanAccNum);
    
    /**
     * Sets (as xml) the "LoanAccNum" element
     */
    void xsetLoanAccNum(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type loanAccNum);
    
    /**
     * Unsets the "LoanAccNum" element
     */
    void unsetLoanAccNum();
    
    /**
     * Gets the "BankName" element
     */
    java.lang.String getBankName();
    
    /**
     * Gets (as xml) the "BankName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetBankName();
    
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
    void xsetBankName(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type bankName);
    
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
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetBranchCode();
    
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
    void xsetBranchCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type branchCode);
    
    /**
     * Unsets the "BranchCode" element
     */
    void unsetBranchCode();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.creditrating.ProductApplInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
