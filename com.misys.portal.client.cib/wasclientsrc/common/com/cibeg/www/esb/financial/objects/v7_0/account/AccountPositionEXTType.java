/*
 * XML Type:  AccountPositionEXTType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.account;


/**
 * An XML AccountPositionEXTType(@http://www.cibeg.com/esb/financial/objects/v7.0/Account).
 *
 * This is a complex type.
 */
public interface AccountPositionEXTType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountPositionEXTType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("accountpositionexttypee1f2type");
    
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
     * Gets the "AcctIBAN" element
     */
    java.lang.String getAcctIBAN();
    
    /**
     * Gets (as xml) the "AcctIBAN" element
     */
    org.apache.xmlbeans.XmlString xgetAcctIBAN();
    
    /**
     * True if has "AcctIBAN" element
     */
    boolean isSetAcctIBAN();
    
    /**
     * Sets the "AcctIBAN" element
     */
    void setAcctIBAN(java.lang.String acctIBAN);
    
    /**
     * Sets (as xml) the "AcctIBAN" element
     */
    void xsetAcctIBAN(org.apache.xmlbeans.XmlString acctIBAN);
    
    /**
     * Unsets the "AcctIBAN" element
     */
    void unsetAcctIBAN();
    
    /**
     * Gets the "AcctStatus" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType getAcctStatus();
    
    /**
     * True if has "AcctStatus" element
     */
    boolean isSetAcctStatus();
    
    /**
     * Sets the "AcctStatus" element
     */
    void setAcctStatus(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType acctStatus);
    
    /**
     * Appends and returns a new empty "AcctStatus" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountStatusType addNewAcctStatus();
    
    /**
     * Unsets the "AcctStatus" element
     */
    void unsetAcctStatus();
    
    /**
     * Gets the "AcctTitle" element
     */
    java.lang.String getAcctTitle();
    
    /**
     * Gets (as xml) the "AcctTitle" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetAcctTitle();
    
    /**
     * True if has "AcctTitle" element
     */
    boolean isSetAcctTitle();
    
    /**
     * Sets the "AcctTitle" element
     */
    void setAcctTitle(java.lang.String acctTitle);
    
    /**
     * Sets (as xml) the "AcctTitle" element
     */
    void xsetAcctTitle(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type acctTitle);
    
    /**
     * Unsets the "AcctTitle" element
     */
    void unsetAcctTitle();
    
    /**
     * Gets the "AcctCat" element
     */
    java.lang.String getAcctCat();
    
    /**
     * Gets (as xml) the "AcctCat" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type xgetAcctCat();
    
    /**
     * True if has "AcctCat" element
     */
    boolean isSetAcctCat();
    
    /**
     * Sets the "AcctCat" element
     */
    void setAcctCat(java.lang.String acctCat);
    
    /**
     * Sets (as xml) the "AcctCat" element
     */
    void xsetAcctCat(com.cibeg.www.esb.common.v7_0.simpletypes.NC45Type acctCat);
    
    /**
     * Unsets the "AcctCat" element
     */
    void unsetAcctCat();
    
    /**
     * Gets the "CurCode" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType getCurCode();
    
    /**
     * Sets the "CurCode" element
     */
    void setCurCode(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType curCode);
    
    /**
     * Appends and returns a new empty "CurCode" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType addNewCurCode();
    
    /**
     * Gets array of all "AcctBal" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] getAcctBalArray();
    
    /**
     * Gets ith "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType getAcctBalArray(int i);
    
    /**
     * Returns number of "AcctBal" element
     */
    int sizeOfAcctBalArray();
    
    /**
     * Sets array of all "AcctBal" element
     */
    void setAcctBalArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType[] acctBalArray);
    
    /**
     * Sets ith "AcctBal" element
     */
    void setAcctBalArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType acctBal);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType insertNewAcctBal(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.BalanceType addNewAcctBal();
    
    /**
     * Removes the ith "AcctBal" element
     */
    void removeAcctBal(int i);
    
    /**
     * Gets array of all "AcctTrnLimit" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT[] getAcctTrnLimitArray();
    
    /**
     * Gets ith "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT getAcctTrnLimitArray(int i);
    
    /**
     * Returns number of "AcctTrnLimit" element
     */
    int sizeOfAcctTrnLimitArray();
    
    /**
     * Sets array of all "AcctTrnLimit" element
     */
    void setAcctTrnLimitArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT[] acctTrnLimitArray);
    
    /**
     * Sets ith "AcctTrnLimit" element
     */
    void setAcctTrnLimitArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT acctTrnLimit);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT insertNewAcctTrnLimit(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AcctTrnLimit" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.TransactionLimitEXT addNewAcctTrnLimit();
    
    /**
     * Removes the ith "AcctTrnLimit" element
     */
    void removeAcctTrnLimit(int i);
    
    /**
     * Gets array of all "Interest" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType[] getInterestArray();
    
    /**
     * Gets ith "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType getInterestArray(int i);
    
    /**
     * Returns number of "Interest" element
     */
    int sizeOfInterestArray();
    
    /**
     * Sets array of all "Interest" element
     */
    void setInterestArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType[] interestArray);
    
    /**
     * Sets ith "Interest" element
     */
    void setInterestArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType interest);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType insertNewInterest(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType addNewInterest();
    
    /**
     * Removes the ith "Interest" element
     */
    void removeInterest(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.AccountPositionEXTType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
