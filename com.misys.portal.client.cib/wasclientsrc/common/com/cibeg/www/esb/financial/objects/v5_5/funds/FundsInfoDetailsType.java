/*
 * XML Type:  FundsInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.funds;


/**
 * An XML FundsInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.5/Funds).
 *
 * This is a complex type.
 */
public interface FundsInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FundsInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("fundsinfodetailstype96d1type");
    
    /**
     * Gets the "FundCode" element
     */
    java.lang.String getFundCode();
    
    /**
     * Gets (as xml) the "FundCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetFundCode();
    
    /**
     * True if has "FundCode" element
     */
    boolean isSetFundCode();
    
    /**
     * Sets the "FundCode" element
     */
    void setFundCode(java.lang.String fundCode);
    
    /**
     * Sets (as xml) the "FundCode" element
     */
    void xsetFundCode(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type fundCode);
    
    /**
     * Unsets the "FundCode" element
     */
    void unsetFundCode();
    
    /**
     * Gets the "FundTitle" element
     */
    java.lang.String getFundTitle();
    
    /**
     * Gets (as xml) the "FundTitle" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type xgetFundTitle();
    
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
    void xsetFundTitle(com.cibeg.www.esb.common.v5_5.simpletypes.NC255Type fundTitle);
    
    /**
     * Unsets the "FundTitle" element
     */
    void unsetFundTitle();
    
    /**
     * Gets the "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurrCode();
    
    /**
     * True if has "CurrCode" element
     */
    boolean isSetCurrCode();
    
    /**
     * Sets the "CurrCode" element
     */
    void setCurrCode(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType currCode);
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurrCode();
    
    /**
     * Unsets the "CurrCode" element
     */
    void unsetCurrCode();
    
    /**
     * Gets the "NumUnits" element
     */
    java.lang.String getNumUnits();
    
    /**
     * Gets (as xml) the "NumUnits" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetNumUnits();
    
    /**
     * Sets the "NumUnits" element
     */
    void setNumUnits(java.lang.String numUnits);
    
    /**
     * Sets (as xml) the "NumUnits" element
     */
    void xsetNumUnits(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type numUnits);
    
    /**
     * Gets the "Nav" element
     */
    java.math.BigDecimal getNav();
    
    /**
     * Gets (as xml) the "Nav" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetNav();
    
    /**
     * Sets the "Nav" element
     */
    void setNav(java.math.BigDecimal nav);
    
    /**
     * Sets (as xml) the "Nav" element
     */
    void xsetNav(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type nav);
    
    /**
     * Gets the "CurrentBal" element
     */
    java.math.BigDecimal getCurrentBal();
    
    /**
     * Gets (as xml) the "CurrentBal" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetCurrentBal();
    
    /**
     * True if has "CurrentBal" element
     */
    boolean isSetCurrentBal();
    
    /**
     * Sets the "CurrentBal" element
     */
    void setCurrentBal(java.math.BigDecimal currentBal);
    
    /**
     * Sets (as xml) the "CurrentBal" element
     */
    void xsetCurrentBal(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type currentBal);
    
    /**
     * Unsets the "CurrentBal" element
     */
    void unsetCurrentBal();
    
    /**
     * Gets the "HoldUnits" element
     */
    java.lang.String getHoldUnits();
    
    /**
     * Gets (as xml) the "HoldUnits" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetHoldUnits();
    
    /**
     * True if has "HoldUnits" element
     */
    boolean isSetHoldUnits();
    
    /**
     * Sets the "HoldUnits" element
     */
    void setHoldUnits(java.lang.String holdUnits);
    
    /**
     * Sets (as xml) the "HoldUnits" element
     */
    void xsetHoldUnits(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type holdUnits);
    
    /**
     * Unsets the "HoldUnits" element
     */
    void unsetHoldUnits();
    
    /**
     * Gets the "HoldAmt" element
     */
    java.math.BigDecimal getHoldAmt();
    
    /**
     * Gets (as xml) the "HoldAmt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetHoldAmt();
    
    /**
     * True if has "HoldAmt" element
     */
    boolean isSetHoldAmt();
    
    /**
     * Sets the "HoldAmt" element
     */
    void setHoldAmt(java.math.BigDecimal holdAmt);
    
    /**
     * Sets (as xml) the "HoldAmt" element
     */
    void xsetHoldAmt(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type holdAmt);
    
    /**
     * Unsets the "HoldAmt" element
     */
    void unsetHoldAmt();
    
    /**
     * Gets the "NetBal" element
     */
    java.math.BigDecimal getNetBal();
    
    /**
     * Gets (as xml) the "NetBal" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type xgetNetBal();
    
    /**
     * True if has "NetBal" element
     */
    boolean isSetNetBal();
    
    /**
     * Sets the "NetBal" element
     */
    void setNetBal(java.math.BigDecimal netBal);
    
    /**
     * Sets (as xml) the "NetBal" element
     */
    void xsetNetBal(com.cibeg.www.esb.common.v5_5.simpletypes.ND143Type netBal);
    
    /**
     * Unsets the "NetBal" element
     */
    void unsetNetBal();
    
    /**
     * Gets the "AvailUnits" element
     */
    java.lang.String getAvailUnits();
    
    /**
     * Gets (as xml) the "AvailUnits" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type xgetAvailUnits();
    
    /**
     * True if has "AvailUnits" element
     */
    boolean isSetAvailUnits();
    
    /**
     * Sets the "AvailUnits" element
     */
    void setAvailUnits(java.lang.String availUnits);
    
    /**
     * Sets (as xml) the "AvailUnits" element
     */
    void xsetAvailUnits(com.cibeg.www.esb.common.v5_5.simpletypes.NC16Type availUnits);
    
    /**
     * Unsets the "AvailUnits" element
     */
    void unsetAvailUnits();
    
    /**
     * Gets the "HoldExpDt" element
     */
    java.util.Calendar getHoldExpDt();
    
    /**
     * Gets (as xml) the "HoldExpDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetHoldExpDt();
    
    /**
     * True if has "HoldExpDt" element
     */
    boolean isSetHoldExpDt();
    
    /**
     * Sets the "HoldExpDt" element
     */
    void setHoldExpDt(java.util.Calendar holdExpDt);
    
    /**
     * Sets (as xml) the "HoldExpDt" element
     */
    void xsetHoldExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType holdExpDt);
    
    /**
     * Unsets the "HoldExpDt" element
     */
    void unsetHoldExpDt();
    
    /**
     * Gets the "FundFees" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType getFundFees();
    
    /**
     * True if has "FundFees" element
     */
    boolean isSetFundFees();
    
    /**
     * Sets the "FundFees" element
     */
    void setFundFees(com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType fundFees);
    
    /**
     * Appends and returns a new empty "FundFees" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.FeeType addNewFundFees();
    
    /**
     * Unsets the "FundFees" element
     */
    void unsetFundFees();
    
    /**
     * Gets array of all "FundsList" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType[] getFundsListArray();
    
    /**
     * Gets ith "FundsList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType getFundsListArray(int i);
    
    /**
     * Returns number of "FundsList" element
     */
    int sizeOfFundsListArray();
    
    /**
     * Sets array of all "FundsList" element
     */
    void setFundsListArray(com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType[] fundsListArray);
    
    /**
     * Sets ith "FundsList" element
     */
    void setFundsListArray(int i, com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType fundsList);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FundsList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType insertNewFundsList(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FundsList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType addNewFundsList();
    
    /**
     * Removes the ith "FundsList" element
     */
    void removeFundsList(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.funds.FundsInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
