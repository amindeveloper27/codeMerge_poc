/*
 * XML Type:  AccountTransactionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.transactions;


/**
 * An XML AccountTransactionType(@http://www.cibeg.com/esb/financial/objects/v5.0/transactions).
 *
 * This is a complex type.
 */
public interface AccountTransactionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountTransactionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("accounttransactiontype5eectype");
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C25Type xgetTrnRef();
    
    /**
     * Sets the "TrnRef" element
     */
    void setTrnRef(java.lang.String trnRef);
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    void xsetTrnRef(com.cibeg.www.esb.common.v5_0.simpletypes.C25Type trnRef);
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetPartyIdent();
    
    /**
     * True if has "PartyIdent" element
     */
    boolean isSetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType xgetTrnType();
    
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
    void xsetTrnType(com.cibeg.www.esb.common.v5_0.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * Gets the "TrnCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getTrnCurAmt();
    
    /**
     * Sets the "TrnCurAmt" element
     */
    void setTrnCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType trnCurAmt);
    
    /**
     * Appends and returns a new empty "TrnCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewTrnCurAmt();
    
    /**
     * Gets the "ValueDt" element
     */
    java.util.Calendar getValueDt();
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetValueDt();
    
    /**
     * True if has "ValueDt" element
     */
    boolean isSetValueDt();
    
    /**
     * Sets the "ValueDt" element
     */
    void setValueDt(java.util.Calendar valueDt);
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    void xsetValueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType valueDt);
    
    /**
     * Unsets the "ValueDt" element
     */
    void unsetValueDt();
    
    /**
     * Gets the "BookDT" element
     */
    java.util.Calendar getBookDT();
    
    /**
     * Gets (as xml) the "BookDT" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetBookDT();
    
    /**
     * True if has "BookDT" element
     */
    boolean isSetBookDT();
    
    /**
     * Sets the "BookDT" element
     */
    void setBookDT(java.util.Calendar bookDT);
    
    /**
     * Sets (as xml) the "BookDT" element
     */
    void xsetBookDT(com.cibeg.www.esb.common.v5_0.simpletypes.DateType bookDT);
    
    /**
     * Unsets the "BookDT" element
     */
    void unsetBookDT();
    
    /**
     * Gets the "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType getAcctBal();
    
    /**
     * True if has "AcctBal" element
     */
    boolean isSetAcctBal();
    
    /**
     * Sets the "AcctBal" element
     */
    void setAcctBal(com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType acctBal);
    
    /**
     * Appends and returns a new empty "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.BalanceType addNewAcctBal();
    
    /**
     * Unsets the "AcctBal" element
     */
    void unsetAcctBal();
    
    /**
     * Gets the "Memo" element
     */
    java.lang.String getMemo();
    
    /**
     * Gets (as xml) the "Memo" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetMemo();
    
    /**
     * True if has "Memo" element
     */
    boolean isSetMemo();
    
    /**
     * Sets the "Memo" element
     */
    void setMemo(java.lang.String memo);
    
    /**
     * Sets (as xml) the "Memo" element
     */
    void xsetMemo(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type memo);
    
    /**
     * Unsets the "Memo" element
     */
    void unsetMemo();
    
    /**
     * Gets the "TrnDtTm" element
     */
    java.util.Calendar getTrnDtTm();
    
    /**
     * Gets (as xml) the "TrnDtTm" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType xgetTrnDtTm();
    
    /**
     * True if has "TrnDtTm" element
     */
    boolean isSetTrnDtTm();
    
    /**
     * Sets the "TrnDtTm" element
     */
    void setTrnDtTm(java.util.Calendar trnDtTm);
    
    /**
     * Sets (as xml) the "TrnDtTm" element
     */
    void xsetTrnDtTm(com.cibeg.www.esb.common.v5_0.simpletypes.DateTimeType trnDtTm);
    
    /**
     * Unsets the "TrnDtTm" element
     */
    void unsetTrnDtTm();
    
    /**
     * Gets the "PointOfServiceData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType getPointOfServiceData();
    
    /**
     * True if has "PointOfServiceData" element
     */
    boolean isSetPointOfServiceData();
    
    /**
     * Sets the "PointOfServiceData" element
     */
    void setPointOfServiceData(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType pointOfServiceData);
    
    /**
     * Appends and returns a new empty "PointOfServiceData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.PointOfServiceDataType addNewPointOfServiceData();
    
    /**
     * Unsets the "PointOfServiceData" element
     */
    void unsetPointOfServiceData();
    
    /**
     * Gets the "EquivCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.EquivCurAmt getEquivCurAmt();
    
    /**
     * True if has "EquivCurAmt" element
     */
    boolean isSetEquivCurAmt();
    
    /**
     * Sets the "EquivCurAmt" element
     */
    void setEquivCurAmt(com.cibeg.www.esb.financial.objects.v5_0.account.EquivCurAmt equivCurAmt);
    
    /**
     * Appends and returns a new empty "EquivCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.EquivCurAmt addNewEquivCurAmt();
    
    /**
     * Unsets the "EquivCurAmt" element
     */
    void unsetEquivCurAmt();
    
    /**
     * Gets the "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.transactions.AthStatus getAthStatus();
    
    /**
     * True if has "AthStatus" element
     */
    boolean isSetAthStatus();
    
    /**
     * Sets the "AthStatus" element
     */
    void setAthStatus(com.cibeg.www.esb.financial.objects.v5_0.transactions.AthStatus athStatus);
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.transactions.AthStatus addNewAthStatus();
    
    /**
     * Unsets the "AthStatus" element
     */
    void unsetAthStatus();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.transactions.AccountTransactionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
