/*
 * XML Type:  MutualFundDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.funds;


/**
 * An XML MutualFundDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.0/Funds).
 *
 * This is a complex type.
 */
public interface MutualFundDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MutualFundDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("mutualfunddetailstypecfddtype");
    
    /**
     * Gets the "FundCode" element
     */
    java.lang.String getFundCode();
    
    /**
     * Gets (as xml) the "FundCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetFundCode();
    
    /**
     * Sets the "FundCode" element
     */
    void setFundCode(java.lang.String fundCode);
    
    /**
     * Sets (as xml) the "FundCode" element
     */
    void xsetFundCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type fundCode);
    
    /**
     * Gets the "FundTitle" element
     */
    java.lang.String getFundTitle();
    
    /**
     * Gets (as xml) the "FundTitle" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetFundTitle();
    
    /**
     * True if has "FundTitle" element
     */
    boolean isSetFundTitle();
    
    /**
     * Sets the "FundTitle" element
     */
    void setFundTitle(java.lang.String fundTitle);
    
    /**
     * Sets (as xml) the "FundTitle" element
     */
    void xsetFundTitle(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type fundTitle);
    
    /**
     * Unsets the "FundTitle" element
     */
    void unsetFundTitle();
    
    /**
     * Gets the "FundType" element
     */
    java.lang.String getFundType();
    
    /**
     * Gets (as xml) the "FundType" element
     */
    org.apache.xmlbeans.XmlString xgetFundType();
    
    /**
     * True if has "FundType" element
     */
    boolean isSetFundType();
    
    /**
     * Sets the "FundType" element
     */
    void setFundType(java.lang.String fundType);
    
    /**
     * Sets (as xml) the "FundType" element
     */
    void xsetFundType(org.apache.xmlbeans.XmlString fundType);
    
    /**
     * Unsets the "FundType" element
     */
    void unsetFundType();
    
    /**
     * Gets the "SubADMinFee" element
     */
    java.math.BigDecimal getSubADMinFee();
    
    /**
     * Gets (as xml) the "SubADMinFee" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.ND165Type xgetSubADMinFee();
    
    /**
     * True if has "SubADMinFee" element
     */
    boolean isSetSubADMinFee();
    
    /**
     * Sets the "SubADMinFee" element
     */
    void setSubADMinFee(java.math.BigDecimal subADMinFee);
    
    /**
     * Sets (as xml) the "SubADMinFee" element
     */
    void xsetSubADMinFee(com.cibeg.www.esb.common.v5_0.simpletypes.ND165Type subADMinFee);
    
    /**
     * Unsets the "SubADMinFee" element
     */
    void unsetSubADMinFee();
    
    /**
     * Gets the "RedADMinFee" element
     */
    java.math.BigDecimal getRedADMinFee();
    
    /**
     * Gets (as xml) the "RedADMinFee" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.ND165Type xgetRedADMinFee();
    
    /**
     * True if has "RedADMinFee" element
     */
    boolean isSetRedADMinFee();
    
    /**
     * Sets the "RedADMinFee" element
     */
    void setRedADMinFee(java.math.BigDecimal redADMinFee);
    
    /**
     * Sets (as xml) the "RedADMinFee" element
     */
    void xsetRedADMinFee(com.cibeg.www.esb.common.v5_0.simpletypes.ND165Type redADMinFee);
    
    /**
     * Unsets the "RedADMinFee" element
     */
    void unsetRedADMinFee();
    
    /**
     * Gets the "MinUnits" element
     */
    java.lang.String getMinUnits();
    
    /**
     * Gets (as xml) the "MinUnits" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.N9Type xgetMinUnits();
    
    /**
     * True if has "MinUnits" element
     */
    boolean isSetMinUnits();
    
    /**
     * Sets the "MinUnits" element
     */
    void setMinUnits(java.lang.String minUnits);
    
    /**
     * Sets (as xml) the "MinUnits" element
     */
    void xsetMinUnits(com.cibeg.www.esb.common.v5_0.simpletypes.N9Type minUnits);
    
    /**
     * Unsets the "MinUnits" element
     */
    void unsetMinUnits();
    
    /**
     * Gets the "IsBuy" element
     */
    boolean getIsBuy();
    
    /**
     * Gets (as xml) the "IsBuy" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIsBuy();
    
    /**
     * True if has "IsBuy" element
     */
    boolean isSetIsBuy();
    
    /**
     * Sets the "IsBuy" element
     */
    void setIsBuy(boolean isBuy);
    
    /**
     * Sets (as xml) the "IsBuy" element
     */
    void xsetIsBuy(org.apache.xmlbeans.XmlBoolean isBuy);
    
    /**
     * Unsets the "IsBuy" element
     */
    void unsetIsBuy();
    
    /**
     * Gets the "IsSell" element
     */
    boolean getIsSell();
    
    /**
     * Gets (as xml) the "IsSell" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIsSell();
    
    /**
     * True if has "IsSell" element
     */
    boolean isSetIsSell();
    
    /**
     * Sets the "IsSell" element
     */
    void setIsSell(boolean isSell);
    
    /**
     * Sets (as xml) the "IsSell" element
     */
    void xsetIsSell(org.apache.xmlbeans.XmlBoolean isSell);
    
    /**
     * Unsets the "IsSell" element
     */
    void unsetIsSell();
    
    /**
     * Gets the "BuyValueDate" element
     */
    boolean getBuyValueDate();
    
    /**
     * Gets (as xml) the "BuyValueDate" element
     */
    org.apache.xmlbeans.XmlBoolean xgetBuyValueDate();
    
    /**
     * True if has "BuyValueDate" element
     */
    boolean isSetBuyValueDate();
    
    /**
     * Sets the "BuyValueDate" element
     */
    void setBuyValueDate(boolean buyValueDate);
    
    /**
     * Sets (as xml) the "BuyValueDate" element
     */
    void xsetBuyValueDate(org.apache.xmlbeans.XmlBoolean buyValueDate);
    
    /**
     * Unsets the "BuyValueDate" element
     */
    void unsetBuyValueDate();
    
    /**
     * Gets the "SellValueDate" element
     */
    boolean getSellValueDate();
    
    /**
     * Gets (as xml) the "SellValueDate" element
     */
    org.apache.xmlbeans.XmlBoolean xgetSellValueDate();
    
    /**
     * True if has "SellValueDate" element
     */
    boolean isSetSellValueDate();
    
    /**
     * Sets the "SellValueDate" element
     */
    void setSellValueDate(boolean sellValueDate);
    
    /**
     * Sets (as xml) the "SellValueDate" element
     */
    void xsetSellValueDate(org.apache.xmlbeans.XmlBoolean sellValueDate);
    
    /**
     * Unsets the "SellValueDate" element
     */
    void unsetSellValueDate();
    
    /**
     * Gets the "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.StatusRecType getStatusRec();
    
    /**
     * True if has "StatusRec" element
     */
    boolean isSetStatusRec();
    
    /**
     * Sets the "StatusRec" element
     */
    void setStatusRec(com.cibeg.www.esb.financial.objects.v5_0.commontypes.StatusRecType statusRec);
    
    /**
     * Appends and returns a new empty "StatusRec" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.StatusRecType addNewStatusRec();
    
    /**
     * Unsets the "StatusRec" element
     */
    void unsetStatusRec();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.funds.MutualFundDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
