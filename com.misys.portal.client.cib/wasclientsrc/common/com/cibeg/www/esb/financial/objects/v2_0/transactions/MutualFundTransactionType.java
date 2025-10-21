/*
 * XML Type:  MutualFundTransactionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.transactions;


/**
 * An XML MutualFundTransactionType(@http://www.cibeg.com/esb/financial/objects/v2.0/transactions).
 *
 * This is a complex type.
 */
public interface MutualFundTransactionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MutualFundTransactionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s9EF7521F06E64C94C70486983E70A409").resolveHandle("mutualfundtransactiontype050dtype");
    
    /**
     * Gets the "StlmtAcct" element
     */
    java.lang.String getStlmtAcct();
    
    /**
     * Gets (as xml) the "StlmtAcct" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.C12Type xgetStlmtAcct();
    
    /**
     * Sets the "StlmtAcct" element
     */
    void setStlmtAcct(java.lang.String stlmtAcct);
    
    /**
     * Sets (as xml) the "StlmtAcct" element
     */
    void xsetStlmtAcct(com.cibeg.www.esb.common.v2_0.simpletypes.C12Type stlmtAcct);
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.C25Type xgetTrnRef();
    
    /**
     * True if has "TrnRef" element
     */
    boolean isSetTrnRef();
    
    /**
     * Sets the "TrnRef" element
     */
    void setTrnRef(java.lang.String trnRef);
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    void xsetTrnRef(com.cibeg.www.esb.common.v2_0.simpletypes.C25Type trnRef);
    
    /**
     * Unsets the "TrnRef" element
     */
    void unsetTrnRef();
    
    /**
     * Gets the "TrnDt" element
     */
    java.util.Calendar getTrnDt();
    
    /**
     * Gets (as xml) the "TrnDt" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetTrnDt();
    
    /**
     * Sets the "TrnDt" element
     */
    void setTrnDt(java.util.Calendar trnDt);
    
    /**
     * Sets (as xml) the "TrnDt" element
     */
    void xsetTrnDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType trnDt);
    
    /**
     * Gets the "TrnTm" element
     */
    java.util.Calendar getTrnTm();
    
    /**
     * Gets (as xml) the "TrnTm" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.TimeType xgetTrnTm();
    
    /**
     * True if has "TrnTm" element
     */
    boolean isSetTrnTm();
    
    /**
     * Sets the "TrnTm" element
     */
    void setTrnTm(java.util.Calendar trnTm);
    
    /**
     * Sets (as xml) the "TrnTm" element
     */
    void xsetTrnTm(com.cibeg.www.esb.common.v2_0.simpletypes.TimeType trnTm);
    
    /**
     * Unsets the "TrnTm" element
     */
    void unsetTrnTm();
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType xgetTrnType();
    
    /**
     * True if has "TrnType" element
     */
    boolean isSetTrnType();
    
    /**
     * Sets the "TrnType" element
     */
    void setTrnType(java.lang.String trnType);
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    void xsetTrnType(com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * Gets the "TrnBal" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType getTrnBal();
    
    /**
     * True if has "TrnBal" element
     */
    boolean isSetTrnBal();
    
    /**
     * Sets the "TrnBal" element
     */
    void setTrnBal(com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType trnBal);
    
    /**
     * Appends and returns a new empty "TrnBal" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.BalanceType addNewTrnBal();
    
    /**
     * Unsets the "TrnBal" element
     */
    void unsetTrnBal();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType xgetBranchId();
    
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
    void xsetBranchId(com.cibeg.www.esb.financial.objects.v2_0.commontypes.BranchIdType branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * Gets the "FundUnits" element
     */
    java.lang.String getFundUnits();
    
    /**
     * Gets (as xml) the "FundUnits" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.N9Type xgetFundUnits();
    
    /**
     * True if has "FundUnits" element
     */
    boolean isSetFundUnits();
    
    /**
     * Sets the "FundUnits" element
     */
    void setFundUnits(java.lang.String fundUnits);
    
    /**
     * Sets (as xml) the "FundUnits" element
     */
    void xsetFundUnits(com.cibeg.www.esb.common.v2_0.simpletypes.N9Type fundUnits);
    
    /**
     * Unsets the "FundUnits" element
     */
    void unsetFundUnits();
    
    /**
     * Gets the "Nav" element
     */
    java.math.BigDecimal getNav();
    
    /**
     * Gets (as xml) the "Nav" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type xgetNav();
    
    /**
     * True if has "Nav" element
     */
    boolean isSetNav();
    
    /**
     * Sets the "Nav" element
     */
    void setNav(java.math.BigDecimal nav);
    
    /**
     * Sets (as xml) the "Nav" element
     */
    void xsetNav(com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type nav);
    
    /**
     * Unsets the "Nav" element
     */
    void unsetNav();
    
    /**
     * Gets the "HoldIdent" element
     */
    java.lang.String getHoldIdent();
    
    /**
     * Gets (as xml) the "HoldIdent" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetHoldIdent();
    
    /**
     * True if has "HoldIdent" element
     */
    boolean isSetHoldIdent();
    
    /**
     * Sets the "HoldIdent" element
     */
    void setHoldIdent(java.lang.String holdIdent);
    
    /**
     * Sets (as xml) the "HoldIdent" element
     */
    void xsetHoldIdent(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type holdIdent);
    
    /**
     * Unsets the "HoldIdent" element
     */
    void unsetHoldIdent();
    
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
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.transactions.MutualFundTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
