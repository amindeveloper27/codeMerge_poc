/*
 * XML Type:  TransactionListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.cards;


/**
 * An XML TransactionListType(@http://www.cibeg.com/esb/financial/objects/v7.0/cards).
 *
 * This is a complex type.
 */
public interface TransactionListType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TransactionListType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("transactionlisttypeb8a7type");
    
    /**
     * Gets the "Period" element
     */
    java.lang.String getPeriod();
    
    /**
     * Gets (as xml) the "Period" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type xgetPeriod();
    
    /**
     * True if has "Period" element
     */
    boolean isSetPeriod();
    
    /**
     * Sets the "Period" element
     */
    void setPeriod(java.lang.String period);
    
    /**
     * Sets (as xml) the "Period" element
     */
    void xsetPeriod(com.cibeg.www.esb.common.v7_0.simpletypes.NC6Type period);
    
    /**
     * Unsets the "Period" element
     */
    void unsetPeriod();
    
    /**
     * Gets the "MerchName" element
     */
    java.lang.String getMerchName();
    
    /**
     * Gets (as xml) the "MerchName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC32Type xgetMerchName();
    
    /**
     * True if has "MerchName" element
     */
    boolean isSetMerchName();
    
    /**
     * Sets the "MerchName" element
     */
    void setMerchName(java.lang.String merchName);
    
    /**
     * Sets (as xml) the "MerchName" element
     */
    void xsetMerchName(com.cibeg.www.esb.common.v7_0.simpletypes.NC32Type merchName);
    
    /**
     * Unsets the "MerchName" element
     */
    void unsetMerchName();
    
    /**
     * Gets the "OriginalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getOriginalAmt();
    
    /**
     * True if has "OriginalAmt" element
     */
    boolean isSetOriginalAmt();
    
    /**
     * Sets the "OriginalAmt" element
     */
    void setOriginalAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType originalAmt);
    
    /**
     * Appends and returns a new empty "OriginalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewOriginalAmt();
    
    /**
     * Unsets the "OriginalAmt" element
     */
    void unsetOriginalAmt();
    
    /**
     * Gets the "InstalmentAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentAmtType getInstalmentAmt();
    
    /**
     * True if has "InstalmentAmt" element
     */
    boolean isSetInstalmentAmt();
    
    /**
     * Sets the "InstalmentAmt" element
     */
    void setInstalmentAmt(com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentAmtType instalmentAmt);
    
    /**
     * Appends and returns a new empty "InstalmentAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.InstalmentAmtType addNewInstalmentAmt();
    
    /**
     * Unsets the "InstalmentAmt" element
     */
    void unsetInstalmentAmt();
    
    /**
     * Gets the "TransactionDt" element
     */
    java.util.Calendar getTransactionDt();
    
    /**
     * Gets (as xml) the "TransactionDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetTransactionDt();
    
    /**
     * True if has "TransactionDt" element
     */
    boolean isSetTransactionDt();
    
    /**
     * Sets the "TransactionDt" element
     */
    void setTransactionDt(java.util.Calendar transactionDt);
    
    /**
     * Sets (as xml) the "TransactionDt" element
     */
    void xsetTransactionDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType transactionDt);
    
    /**
     * Unsets the "TransactionDt" element
     */
    void unsetTransactionDt();
    
    /**
     * Gets the "RemainingAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.RemainingAmtType getRemainingAmt();
    
    /**
     * True if has "RemainingAmt" element
     */
    boolean isSetRemainingAmt();
    
    /**
     * Sets the "RemainingAmt" element
     */
    void setRemainingAmt(com.cibeg.www.esb.financial.objects.v7_0.cards.RemainingAmtType remainingAmt);
    
    /**
     * Appends and returns a new empty "RemainingAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.cards.RemainingAmtType addNewRemainingAmt();
    
    /**
     * Unsets the "RemainingAmt" element
     */
    void unsetRemainingAmt();
    
    /**
     * Gets the "InterestRate" element
     */
    java.lang.String getInterestRate();
    
    /**
     * Gets (as xml) the "InterestRate" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type xgetInterestRate();
    
    /**
     * True if has "InterestRate" element
     */
    boolean isSetInterestRate();
    
    /**
     * Sets the "InterestRate" element
     */
    void setInterestRate(java.lang.String interestRate);
    
    /**
     * Sets (as xml) the "InterestRate" element
     */
    void xsetInterestRate(com.cibeg.www.esb.common.v7_0.simpletypes.NC9Type interestRate);
    
    /**
     * Unsets the "InterestRate" element
     */
    void unsetInterestRate();
    
    /**
     * Gets the "CampaignAgreeIdent" element
     */
    java.lang.String getCampaignAgreeIdent();
    
    /**
     * Gets (as xml) the "CampaignAgreeIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetCampaignAgreeIdent();
    
    /**
     * True if has "CampaignAgreeIdent" element
     */
    boolean isSetCampaignAgreeIdent();
    
    /**
     * Sets the "CampaignAgreeIdent" element
     */
    void setCampaignAgreeIdent(java.lang.String campaignAgreeIdent);
    
    /**
     * Sets (as xml) the "CampaignAgreeIdent" element
     */
    void xsetCampaignAgreeIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type campaignAgreeIdent);
    
    /**
     * Unsets the "CampaignAgreeIdent" element
     */
    void unsetCampaignAgreeIdent();
    
    /**
     * Gets the "OpenDt" element
     */
    java.util.Calendar getOpenDt();
    
    /**
     * Gets (as xml) the "OpenDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetOpenDt();
    
    /**
     * True if has "OpenDt" element
     */
    boolean isSetOpenDt();
    
    /**
     * Sets the "OpenDt" element
     */
    void setOpenDt(java.util.Calendar openDt);
    
    /**
     * Sets (as xml) the "OpenDt" element
     */
    void xsetOpenDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType openDt);
    
    /**
     * Unsets the "OpenDt" element
     */
    void unsetOpenDt();
    
    /**
     * Gets the "InstalmentsCount" element
     */
    java.lang.String getInstalmentsCount();
    
    /**
     * Gets (as xml) the "InstalmentsCount" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetInstalmentsCount();
    
    /**
     * True if has "InstalmentsCount" element
     */
    boolean isSetInstalmentsCount();
    
    /**
     * Sets the "InstalmentsCount" element
     */
    void setInstalmentsCount(java.lang.String instalmentsCount);
    
    /**
     * Sets (as xml) the "InstalmentsCount" element
     */
    void xsetInstalmentsCount(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type instalmentsCount);
    
    /**
     * Unsets the "InstalmentsCount" element
     */
    void unsetInstalmentsCount();
    
    /**
     * Gets the "RemainingInstCount" element
     */
    java.lang.String getRemainingInstCount();
    
    /**
     * Gets (as xml) the "RemainingInstCount" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type xgetRemainingInstCount();
    
    /**
     * True if has "RemainingInstCount" element
     */
    boolean isSetRemainingInstCount();
    
    /**
     * Sets the "RemainingInstCount" element
     */
    void setRemainingInstCount(java.lang.String remainingInstCount);
    
    /**
     * Sets (as xml) the "RemainingInstCount" element
     */
    void xsetRemainingInstCount(com.cibeg.www.esb.common.v7_0.simpletypes.NC3Type remainingInstCount);
    
    /**
     * Unsets the "RemainingInstCount" element
     */
    void unsetRemainingInstCount();
    
    /**
     * Gets the "Currency" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType getCurrency();
    
    /**
     * True if has "Currency" element
     */
    boolean isSetCurrency();
    
    /**
     * Sets the "Currency" element
     */
    void setCurrency(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType currency);
    
    /**
     * Appends and returns a new empty "Currency" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurrencyType addNewCurrency();
    
    /**
     * Unsets the "Currency" element
     */
    void unsetCurrency();
    
    /**
     * Gets the "CampaignStatus" element
     */
    java.lang.String getCampaignStatus();
    
    /**
     * Gets (as xml) the "CampaignStatus" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type xgetCampaignStatus();
    
    /**
     * True if has "CampaignStatus" element
     */
    boolean isSetCampaignStatus();
    
    /**
     * Sets the "CampaignStatus" element
     */
    void setCampaignStatus(java.lang.String campaignStatus);
    
    /**
     * Sets (as xml) the "CampaignStatus" element
     */
    void xsetCampaignStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC1Type campaignStatus);
    
    /**
     * Unsets the "CampaignStatus" element
     */
    void unsetCampaignStatus();
    
    /**
     * Gets the "Tenor" element
     */
    long getTenor();
    
    /**
     * Gets (as xml) the "Tenor" element
     */
    org.apache.xmlbeans.XmlLong xgetTenor();
    
    /**
     * True if has "Tenor" element
     */
    boolean isSetTenor();
    
    /**
     * Sets the "Tenor" element
     */
    void setTenor(long tenor);
    
    /**
     * Sets (as xml) the "Tenor" element
     */
    void xsetTenor(org.apache.xmlbeans.XmlLong tenor);
    
    /**
     * Unsets the "Tenor" element
     */
    void unsetTenor();
    
    /**
     * Gets the "CurrentBalance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurrentBalance();
    
    /**
     * True if has "CurrentBalance" element
     */
    boolean isSetCurrentBalance();
    
    /**
     * Sets the "CurrentBalance" element
     */
    void setCurrentBalance(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType currentBalance);
    
    /**
     * Appends and returns a new empty "CurrentBalance" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurrentBalance();
    
    /**
     * Unsets the "CurrentBalance" element
     */
    void unsetCurrentBalance();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.cards.TransactionListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
