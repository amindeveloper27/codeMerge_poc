/*
 * XML Type:  InitiateCreditCardProgramTransactionRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML InitiateCreditCardProgramTransactionRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface InitiateCreditCardProgramTransactionRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitiateCreditCardProgramTransactionRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("initiatecreditcardprogramtransactionrequesttype513etype");
    
    /**
     * Gets the "CardSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType getCardSelKeys();
    
    /**
     * Sets the "CardSelKeys" element
     */
    void setCardSelKeys(com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType cardSelKeys);
    
    /**
     * Appends and returns a new empty "CardSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.CardSelKeysType addNewCardSelKeys();
    
    /**
     * Gets the "CardIdentifier" element
     */
    com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType.Enum getCardIdentifier();
    
    /**
     * Gets (as xml) the "CardIdentifier" element
     */
    com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType xgetCardIdentifier();
    
    /**
     * Sets the "CardIdentifier" element
     */
    void setCardIdentifier(com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType.Enum cardIdentifier);
    
    /**
     * Sets (as xml) the "CardIdentifier" element
     */
    void xsetCardIdentifier(com.cibeg.www.esb.common.v7_0.enums.InitialCardTypeEnumType cardIdentifier);
    
    /**
     * Gets the "EPPtype" element
     */
    com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType.Enum getEPPtype();
    
    /**
     * Gets (as xml) the "EPPtype" element
     */
    com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType xgetEPPtype();
    
    /**
     * Sets the "EPPtype" element
     */
    void setEPPtype(com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType.Enum epPtype);
    
    /**
     * Sets (as xml) the "EPPtype" element
     */
    void xsetEPPtype(com.cibeg.www.esb.common.v7_0.enums.EppTypeEnumType epPtype);
    
    /**
     * Gets the "TrnInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo getTrnInfo();
    
    /**
     * Sets the "TrnInfo" element
     */
    void setTrnInfo(com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo trnInfo);
    
    /**
     * Appends and returns a new empty "TrnInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.TrnInfo addNewTrnInfo();
    
    /**
     * Gets the "CampaignID" element
     */
    java.lang.String getCampaignID();
    
    /**
     * Gets (as xml) the "CampaignID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetCampaignID();
    
    /**
     * Sets the "CampaignID" element
     */
    void setCampaignID(java.lang.String campaignID);
    
    /**
     * Sets (as xml) the "CampaignID" element
     */
    void xsetCampaignID(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type campaignID);
    
    /**
     * Gets the "Tenor" element
     */
    long getTenor();
    
    /**
     * Gets (as xml) the "Tenor" element
     */
    org.apache.xmlbeans.XmlLong xgetTenor();
    
    /**
     * Sets the "Tenor" element
     */
    void setTenor(long tenor);
    
    /**
     * Sets (as xml) the "Tenor" element
     */
    void xsetTenor(org.apache.xmlbeans.XmlLong tenor);
    
    /**
     * Gets the "BalanceAmt" element
     */
    java.math.BigDecimal getBalanceAmt();
    
    /**
     * Gets (as xml) the "BalanceAmt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type xgetBalanceAmt();
    
    /**
     * True if has "BalanceAmt" element
     */
    boolean isSetBalanceAmt();
    
    /**
     * Sets the "BalanceAmt" element
     */
    void setBalanceAmt(java.math.BigDecimal balanceAmt);
    
    /**
     * Sets (as xml) the "BalanceAmt" element
     */
    void xsetBalanceAmt(com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type balanceAmt);
    
    /**
     * Unsets the "BalanceAmt" element
     */
    void unsetBalanceAmt();
    
    /**
     * Gets the "TrnID" element
     */
    java.lang.String getTrnID();
    
    /**
     * Gets (as xml) the "TrnID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type xgetTrnID();
    
    /**
     * True if has "TrnID" element
     */
    boolean isSetTrnID();
    
    /**
     * Sets the "TrnID" element
     */
    void setTrnID(java.lang.String trnID);
    
    /**
     * Sets (as xml) the "TrnID" element
     */
    void xsetTrnID(com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type trnID);
    
    /**
     * Unsets the "TrnID" element
     */
    void unsetTrnID();
    
    /**
     * Gets the "MerchID" element
     */
    java.lang.String getMerchID();
    
    /**
     * Gets (as xml) the "MerchID" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetMerchID();
    
    /**
     * Sets the "MerchID" element
     */
    void setMerchID(java.lang.String merchID);
    
    /**
     * Sets (as xml) the "MerchID" element
     */
    void xsetMerchID(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type merchID);
    
    /**
     * Gets the "InstalmentsAmt" element
     */
    java.math.BigDecimal getInstalmentsAmt();
    
    /**
     * Gets (as xml) the "InstalmentsAmt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type xgetInstalmentsAmt();
    
    /**
     * True if has "InstalmentsAmt" element
     */
    boolean isSetInstalmentsAmt();
    
    /**
     * Sets the "InstalmentsAmt" element
     */
    void setInstalmentsAmt(java.math.BigDecimal instalmentsAmt);
    
    /**
     * Sets (as xml) the "InstalmentsAmt" element
     */
    void xsetInstalmentsAmt(com.cibeg.www.esb.common.v7_0.simpletypes.ND165Type instalmentsAmt);
    
    /**
     * Unsets the "InstalmentsAmt" element
     */
    void unsetInstalmentsAmt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.InitiateCreditCardProgramTransactionRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
