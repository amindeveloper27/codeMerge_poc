/*
 * XML Type:  CardSubAccountType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML CardSubAccountType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface CardSubAccountType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardSubAccountType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardsubaccounttypebdbatype");
    
    /**
     * Gets the "GroupAccount" element
     */
    java.lang.String getGroupAccount();
    
    /**
     * Gets (as xml) the "GroupAccount" element
     */
    org.apache.xmlbeans.XmlString xgetGroupAccount();
    
    /**
     * True if has "GroupAccount" element
     */
    boolean isSetGroupAccount();
    
    /**
     * Sets the "GroupAccount" element
     */
    void setGroupAccount(java.lang.String groupAccount);
    
    /**
     * Sets (as xml) the "GroupAccount" element
     */
    void xsetGroupAccount(org.apache.xmlbeans.XmlString groupAccount);
    
    /**
     * Unsets the "GroupAccount" element
     */
    void unsetGroupAccount();
    
    /**
     * Gets the "SubAccount" element
     */
    java.lang.String getSubAccount();
    
    /**
     * Gets (as xml) the "SubAccount" element
     */
    org.apache.xmlbeans.XmlString xgetSubAccount();
    
    /**
     * True if has "SubAccount" element
     */
    boolean isSetSubAccount();
    
    /**
     * Sets the "SubAccount" element
     */
    void setSubAccount(java.lang.String subAccount);
    
    /**
     * Sets (as xml) the "SubAccount" element
     */
    void xsetSubAccount(org.apache.xmlbeans.XmlString subAccount);
    
    /**
     * Unsets the "SubAccount" element
     */
    void unsetSubAccount();
    
    /**
     * Gets the "Priority" element
     */
    java.lang.String getPriority();
    
    /**
     * Gets (as xml) the "Priority" element
     */
    org.apache.xmlbeans.XmlString xgetPriority();
    
    /**
     * True if has "Priority" element
     */
    boolean isSetPriority();
    
    /**
     * Sets the "Priority" element
     */
    void setPriority(java.lang.String priority);
    
    /**
     * Sets (as xml) the "Priority" element
     */
    void xsetPriority(org.apache.xmlbeans.XmlString priority);
    
    /**
     * Unsets the "Priority" element
     */
    void unsetPriority();
    
    /**
     * Gets the "Balance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getBalance();
    
    /**
     * True if has "Balance" element
     */
    boolean isSetBalance();
    
    /**
     * Sets the "Balance" element
     */
    void setBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType balance);
    
    /**
     * Appends and returns a new empty "Balance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewBalance();
    
    /**
     * Unsets the "Balance" element
     */
    void unsetBalance();
    
    /**
     * Gets the "IsDebit" element
     */
    java.lang.String getIsDebit();
    
    /**
     * Gets (as xml) the "IsDebit" element
     */
    org.apache.xmlbeans.XmlString xgetIsDebit();
    
    /**
     * True if has "IsDebit" element
     */
    boolean isSetIsDebit();
    
    /**
     * Sets the "IsDebit" element
     */
    void setIsDebit(java.lang.String isDebit);
    
    /**
     * Sets (as xml) the "IsDebit" element
     */
    void xsetIsDebit(org.apache.xmlbeans.XmlString isDebit);
    
    /**
     * Unsets the "IsDebit" element
     */
    void unsetIsDebit();
    
    /**
     * Gets the "IsCredit" element
     */
    java.lang.String getIsCredit();
    
    /**
     * Gets (as xml) the "IsCredit" element
     */
    org.apache.xmlbeans.XmlString xgetIsCredit();
    
    /**
     * True if has "IsCredit" element
     */
    boolean isSetIsCredit();
    
    /**
     * Sets the "IsCredit" element
     */
    void setIsCredit(java.lang.String isCredit);
    
    /**
     * Sets (as xml) the "IsCredit" element
     */
    void xsetIsCredit(org.apache.xmlbeans.XmlString isCredit);
    
    /**
     * Unsets the "IsCredit" element
     */
    void unsetIsCredit();
    
    /**
     * Gets the "TransactionGroup" element
     */
    java.lang.String getTransactionGroup();
    
    /**
     * Gets (as xml) the "TransactionGroup" element
     */
    org.apache.xmlbeans.XmlString xgetTransactionGroup();
    
    /**
     * True if has "TransactionGroup" element
     */
    boolean isSetTransactionGroup();
    
    /**
     * Sets the "TransactionGroup" element
     */
    void setTransactionGroup(java.lang.String transactionGroup);
    
    /**
     * Sets (as xml) the "TransactionGroup" element
     */
    void xsetTransactionGroup(org.apache.xmlbeans.XmlString transactionGroup);
    
    /**
     * Unsets the "TransactionGroup" element
     */
    void unsetTransactionGroup();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardSubAccountType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
