/*
 * XML Type:  CardInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML CardInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface CardInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CardInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cardinfotype7a1btype");
    
    /**
     * Gets array of all "RelatedAcct" elements
     */
    java.lang.String[] getRelatedAcctArray();
    
    /**
     * Gets ith "RelatedAcct" element
     */
    java.lang.String getRelatedAcctArray(int i);
    
    /**
     * Gets (as xml) array of all "RelatedAcct" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[] xgetRelatedAcctArray();
    
    /**
     * Gets (as xml) ith "RelatedAcct" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType xgetRelatedAcctArray(int i);
    
    /**
     * Returns number of "RelatedAcct" element
     */
    int sizeOfRelatedAcctArray();
    
    /**
     * Sets array of all "RelatedAcct" element
     */
    void setRelatedAcctArray(java.lang.String[] relatedAcctArray);
    
    /**
     * Sets ith "RelatedAcct" element
     */
    void setRelatedAcctArray(int i, java.lang.String relatedAcct);
    
    /**
     * Sets (as xml) array of all "RelatedAcct" element
     */
    void xsetRelatedAcctArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType[] relatedAcctArray);
    
    /**
     * Sets (as xml) ith "RelatedAcct" element
     */
    void xsetRelatedAcctArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType relatedAcct);
    
    /**
     * Inserts the value as the ith "RelatedAcct" element
     */
    void insertRelatedAcct(int i, java.lang.String relatedAcct);
    
    /**
     * Appends the value as the last "RelatedAcct" element
     */
    void addRelatedAcct(java.lang.String relatedAcct);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RelatedAcct" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType insertNewRelatedAcct(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RelatedAcct" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AcctNumType addNewRelatedAcct();
    
    /**
     * Removes the ith "RelatedAcct" element
     */
    void removeRelatedAcct(int i);
    
    /**
     * Gets the "RelatedStatus" element
     */
    java.lang.String getRelatedStatus();
    
    /**
     * Gets (as xml) the "RelatedStatus" element
     */
    org.apache.xmlbeans.XmlString xgetRelatedStatus();
    
    /**
     * True if has "RelatedStatus" element
     */
    boolean isSetRelatedStatus();
    
    /**
     * Sets the "RelatedStatus" element
     */
    void setRelatedStatus(java.lang.String relatedStatus);
    
    /**
     * Sets (as xml) the "RelatedStatus" element
     */
    void xsetRelatedStatus(org.apache.xmlbeans.XmlString relatedStatus);
    
    /**
     * Unsets the "RelatedStatus" element
     */
    void unsetRelatedStatus();
    
    /**
     * Gets the "CardStatusMod" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRqType getCardStatusMod();
    
    /**
     * True if has "CardStatusMod" element
     */
    boolean isSetCardStatusMod();
    
    /**
     * Sets the "CardStatusMod" element
     */
    void setCardStatusMod(com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRqType cardStatusMod);
    
    /**
     * Appends and returns a new empty "CardStatusMod" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardStatusModAddRqType addNewCardStatusMod();
    
    /**
     * Unsets the "CardStatusMod" element
     */
    void unsetCardStatusMod();
    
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
     * Gets the "AcctType" element
     */
    java.lang.String getAcctType();
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.AccountTypeOpenEnumType xgetAcctType();
    
    /**
     * True if has "AcctType" element
     */
    boolean isSetAcctType();
    
    /**
     * Sets the "AcctType" element
     */
    void setAcctType(java.lang.String acctType);
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    void xsetAcctType(com.cibeg.www.esb.common.v7_0.enums.AccountTypeOpenEnumType acctType);
    
    /**
     * Unsets the "AcctType" element
     */
    void unsetAcctType();
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetBranchId();
    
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
    void xsetBranchId(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * Gets the "CurCode" element
     */
    java.lang.String getCurCode();
    
    /**
     * Gets (as xml) the "CurCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.CurrencyCodeValueType xgetCurCode();
    
    /**
     * True if has "CurCode" element
     */
    boolean isSetCurCode();
    
    /**
     * Sets the "CurCode" element
     */
    void setCurCode(java.lang.String curCode);
    
    /**
     * Sets (as xml) the "CurCode" element
     */
    void xsetCurCode(com.cibeg.www.esb.common.v7_0.simpletypes.CurrencyCodeValueType curCode);
    
    /**
     * Unsets the "CurCode" element
     */
    void unsetCurCode();
    
    /**
     * Gets array of all "AccountList" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.NewType2[] getAccountListArray();
    
    /**
     * Gets ith "AccountList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.NewType2 getAccountListArray(int i);
    
    /**
     * Returns number of "AccountList" element
     */
    int sizeOfAccountListArray();
    
    /**
     * Sets array of all "AccountList" element
     */
    void setAccountListArray(com.cibeg.www.esb.financial.objects.v7_0.cards.NewType2[] accountListArray);
    
    /**
     * Sets ith "AccountList" element
     */
    void setAccountListArray(int i, com.cibeg.www.esb.financial.objects.v7_0.cards.NewType2 accountList);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "AccountList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.NewType2 insertNewAccountList(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "AccountList" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.NewType2 addNewAccountList();
    
    /**
     * Removes the ith "AccountList" element
     */
    void removeAccountList(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.CardInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
