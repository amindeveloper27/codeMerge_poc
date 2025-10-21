/*
 * XML Type:  FundOrderInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/Funds
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.funds;


/**
 * An XML FundOrderInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/Funds).
 *
 * This is a complex type.
 */
public interface FundOrderInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FundOrderInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2BCB3512C06F8173D55064216F086076").resolveHandle("fundorderinfotype51a8type");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType xgetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType partyIdent);
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType acctNum);
    
    /**
     * Gets the "AcctType" element
     */
    java.lang.String getAcctType();
    
    /**
     * Gets (as xml) the "AcctType" element
     */
    org.apache.xmlbeans.XmlString xgetAcctType();
    
    /**
     * Sets the "AcctType" element
     */
    void setAcctType(java.lang.String acctType);
    
    /**
     * Sets (as xml) the "AcctType" element
     */
    void xsetAcctType(org.apache.xmlbeans.XmlString acctType);
    
    /**
     * Gets the "FundCode" element
     */
    java.lang.String getFundCode();
    
    /**
     * Gets (as xml) the "FundCode" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type xgetFundCode();
    
    /**
     * Sets the "FundCode" element
     */
    void setFundCode(java.lang.String fundCode);
    
    /**
     * Sets (as xml) the "FundCode" element
     */
    void xsetFundCode(com.cibeg.www.esb.common.v2_0.simpletypes.NC36Type fundCode);
    
    /**
     * Gets the "FundType" element
     */
    java.lang.String getFundType();
    
    /**
     * Gets (as xml) the "FundType" element
     */
    org.apache.xmlbeans.XmlString xgetFundType();
    
    /**
     * Sets the "FundType" element
     */
    void setFundType(java.lang.String fundType);
    
    /**
     * Sets (as xml) the "FundType" element
     */
    void xsetFundType(org.apache.xmlbeans.XmlString fundType);
    
    /**
     * Gets the "NumUnits" element
     */
    java.lang.String getNumUnits();
    
    /**
     * Gets (as xml) the "NumUnits" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.N9Type xgetNumUnits();
    
    /**
     * Sets the "NumUnits" element
     */
    void setNumUnits(java.lang.String numUnits);
    
    /**
     * Sets (as xml) the "NumUnits" element
     */
    void xsetNumUnits(com.cibeg.www.esb.common.v2_0.simpletypes.N9Type numUnits);
    
    /**
     * Gets the "NetBal" element
     */
    java.math.BigDecimal getNetBal();
    
    /**
     * Gets (as xml) the "NetBal" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type xgetNetBal();
    
    /**
     * Sets the "NetBal" element
     */
    void setNetBal(java.math.BigDecimal netBal);
    
    /**
     * Sets (as xml) the "NetBal" element
     */
    void xsetNetBal(com.cibeg.www.esb.common.v2_0.simpletypes.ND143Type netBal);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.funds.FundOrderInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
