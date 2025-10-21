/*
 * XML Type:  CardTransactionLimit
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes;


/**
 * An XML CardTransactionLimit(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public interface CardTransactionLimit extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardTransactionLimit.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("cardtransactionlimit721etype");
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType xgetTrnType();
    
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
    void xsetTrnType(com.cibeg.www.esb.common.v5_5.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * Gets the "TrnSrc" element
     */
    java.lang.String getTrnSrc();
    
    /**
     * Gets (as xml) the "TrnSrc" element
     */
    com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType xgetTrnSrc();
    
    /**
     * True if has "TrnSrc" element
     */
    boolean isSetTrnSrc();
    
    /**
     * Sets the "TrnSrc" element
     */
    void setTrnSrc(java.lang.String trnSrc);
    
    /**
     * Sets (as xml) the "TrnSrc" element
     */
    void xsetTrnSrc(com.cibeg.www.esb.common.v5_5.enums.TransactionSourceOpenEnumType trnSrc);
    
    /**
     * Unsets the "TrnSrc" element
     */
    void unsetTrnSrc();
    
    /**
     * Gets the "TrnSubType" element
     */
    java.lang.String getTrnSubType();
    
    /**
     * Gets (as xml) the "TrnSubType" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type xgetTrnSubType();
    
    /**
     * Sets the "TrnSubType" element
     */
    void setTrnSubType(java.lang.String trnSubType);
    
    /**
     * Sets (as xml) the "TrnSubType" element
     */
    void xsetTrnSubType(com.cibeg.www.esb.common.v5_5.simpletypes.NC15Type trnSubType);
    
    /**
     * Gets the "AcctTrnUse" element
     */
    com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType.Enum getAcctTrnUse();
    
    /**
     * Gets (as xml) the "AcctTrnUse" element
     */
    com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType xgetAcctTrnUse();
    
    /**
     * Sets the "AcctTrnUse" element
     */
    void setAcctTrnUse(com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType.Enum acctTrnUse);
    
    /**
     * Sets (as xml) the "AcctTrnUse" element
     */
    void xsetAcctTrnUse(com.cibeg.www.esb.common.v5_5.enums.AccountTransactionUseEnumType acctTrnUse);
    
    /**
     * Gets the "LimitType" element
     */
    java.lang.String getLimitType();
    
    /**
     * Gets (as xml) the "LimitType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType xgetLimitType();
    
    /**
     * True if has "LimitType" element
     */
    boolean isSetLimitType();
    
    /**
     * Sets the "LimitType" element
     */
    void setLimitType(java.lang.String limitType);
    
    /**
     * Sets (as xml) the "LimitType" element
     */
    void xsetLimitType(com.cibeg.www.esb.common.v5_5.enums.LimitTypeOpenEnumType limitType);
    
    /**
     * Unsets the "LimitType" element
     */
    void unsetLimitType();
    
    /**
     * Gets the "CurAmt" element
     */
    java.lang.String getCurAmt();
    
    /**
     * Gets (as xml) the "CurAmt" element
     */
    org.apache.xmlbeans.XmlString xgetCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(java.lang.String curAmt);
    
    /**
     * Sets (as xml) the "CurAmt" element
     */
    void xsetCurAmt(org.apache.xmlbeans.XmlString curAmt);
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "LimitCount" element
     */
    long getLimitCount();
    
    /**
     * Gets (as xml) the "LimitCount" element
     */
    org.apache.xmlbeans.XmlLong xgetLimitCount();
    
    /**
     * True if has "LimitCount" element
     */
    boolean isSetLimitCount();
    
    /**
     * Sets the "LimitCount" element
     */
    void setLimitCount(long limitCount);
    
    /**
     * Sets (as xml) the "LimitCount" element
     */
    void xsetLimitCount(org.apache.xmlbeans.XmlLong limitCount);
    
    /**
     * Unsets the "LimitCount" element
     */
    void unsetLimitCount();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.CardTransactionLimit) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
