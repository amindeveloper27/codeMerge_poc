/*
 * XML Type:  ProdIntRateInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.account;


/**
 * An XML ProdIntRateInfoType(@http://www.cibeg.com/esb/financial/objects/v5.0/Account).
 *
 * This is a complex type.
 */
public interface ProdIntRateInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ProdIntRateInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("prodintrateinfotype0419type");
    
    /**
     * Gets the "ProductIdent" element
     */
    java.lang.String getProductIdent();
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetProductIdent();
    
    /**
     * Sets the "ProductIdent" element
     */
    void setProductIdent(java.lang.String productIdent);
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    void xsetProductIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type productIdent);
    
    /**
     * Gets the "AcctType" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.AcctType getAcctType();
    
    /**
     * True if has "AcctType" element
     */
    boolean isSetAcctType();
    
    /**
     * Sets the "AcctType" element
     */
    void setAcctType(com.cibeg.www.esb.financial.objects.v5_0.account.AcctType acctType);
    
    /**
     * Appends and returns a new empty "AcctType" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.AcctType addNewAcctType();
    
    /**
     * Unsets the "AcctType" element
     */
    void unsetAcctType();
    
    /**
     * Gets the "InterestType" element
     */
    java.lang.String getInterestType();
    
    /**
     * Gets (as xml) the "InterestType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.InterestTypeEnumType xgetInterestType();
    
    /**
     * True if has "InterestType" element
     */
    boolean isSetInterestType();
    
    /**
     * Sets the "InterestType" element
     */
    void setInterestType(java.lang.String interestType);
    
    /**
     * Sets (as xml) the "InterestType" element
     */
    void xsetInterestType(com.cibeg.www.esb.common.v5_0.enums.InterestTypeEnumType interestType);
    
    /**
     * Unsets the "InterestType" element
     */
    void unsetInterestType();
    
    /**
     * Gets the "Term" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TermType getTerm();
    
    /**
     * True if has "Term" element
     */
    boolean isSetTerm();
    
    /**
     * Sets the "Term" element
     */
    void setTerm(com.cibeg.www.esb.financial.objects.v5_0.commontypes.TermType term);
    
    /**
     * Appends and returns a new empty "Term" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TermType addNewTerm();
    
    /**
     * Unsets the "Term" element
     */
    void unsetTerm();
    
    /**
     * Gets array of all "IntRateData" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.IntRateDataType[] getIntRateDataArray();
    
    /**
     * Gets ith "IntRateData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.IntRateDataType getIntRateDataArray(int i);
    
    /**
     * Returns number of "IntRateData" element
     */
    int sizeOfIntRateDataArray();
    
    /**
     * Sets array of all "IntRateData" element
     */
    void setIntRateDataArray(com.cibeg.www.esb.financial.objects.v5_0.account.IntRateDataType[] intRateDataArray);
    
    /**
     * Sets ith "IntRateData" element
     */
    void setIntRateDataArray(int i, com.cibeg.www.esb.financial.objects.v5_0.account.IntRateDataType intRateData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntRateData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.IntRateDataType insertNewIntRateData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntRateData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.IntRateDataType addNewIntRateData();
    
    /**
     * Removes the ith "IntRateData" element
     */
    void removeIntRateData(int i);
    
    /**
     * Gets the "RateChange" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType getRateChange();
    
    /**
     * True if has "RateChange" element
     */
    boolean isSetRateChange();
    
    /**
     * Sets the "RateChange" element
     */
    void setRateChange(com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType rateChange);
    
    /**
     * Appends and returns a new empty "RateChange" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.RateChangeType addNewRateChange();
    
    /**
     * Unsets the "RateChange" element
     */
    void unsetRateChange();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC9Type xgetBranchId();
    
    /**
     * True if has "BranchId" element
     */
    boolean isSetBranchId();
    
    /**
     * Sets the "BranchId" element
     */
    void setBranchId(java.lang.String branchId);
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    void xsetBranchId(com.cibeg.www.esb.common.v5_0.simpletypes.NC9Type branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.account.ProdIntRateInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
