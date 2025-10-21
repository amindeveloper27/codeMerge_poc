/*
 * XML Type:  RateMatrixTierType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account;


/**
 * An XML RateMatrixTierType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public interface RateMatrixTierType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RateMatrixTierType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("ratematrixtiertypef629type");
    
    /**
     * Gets the "Tier" element
     */
    java.lang.String getTier();
    
    /**
     * Gets (as xml) the "Tier" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C32Type xgetTier();
    
    /**
     * True if has "Tier" element
     */
    boolean isSetTier();
    
    /**
     * Sets the "Tier" element
     */
    void setTier(java.lang.String tier);
    
    /**
     * Sets (as xml) the "Tier" element
     */
    void xsetTier(com.cibeg.www.esb.common.v6_0.simpletypes.C32Type tier);
    
    /**
     * Unsets the "Tier" element
     */
    void unsetTier();
    
    /**
     * Gets the "HighCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getHighCurAmt();
    
    /**
     * True if has "HighCurAmt" element
     */
    boolean isSetHighCurAmt();
    
    /**
     * Sets the "HighCurAmt" element
     */
    void setHighCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType highCurAmt);
    
    /**
     * Appends and returns a new empty "HighCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewHighCurAmt();
    
    /**
     * Unsets the "HighCurAmt" element
     */
    void unsetHighCurAmt();
    
    /**
     * Gets the "Term" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType getTerm();
    
    /**
     * True if has "Term" element
     */
    boolean isSetTerm();
    
    /**
     * Sets the "Term" element
     */
    void setTerm(com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType term);
    
    /**
     * Appends and returns a new empty "Term" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.TermType addNewTerm();
    
    /**
     * Unsets the "Term" element
     */
    void unsetTerm();
    
    /**
     * Gets the "Rate" element
     */
    java.math.BigDecimal getRate();
    
    /**
     * Gets (as xml) the "Rate" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetRate();
    
    /**
     * Sets the "Rate" element
     */
    void setRate(java.math.BigDecimal rate);
    
    /**
     * Sets (as xml) the "Rate" element
     */
    void xsetRate(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type rate);
    
    /**
     * Gets the "Margin" element
     */
    java.math.BigDecimal getMargin();
    
    /**
     * Gets (as xml) the "Margin" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetMargin();
    
    /**
     * True if has "Margin" element
     */
    boolean isSetMargin();
    
    /**
     * Sets the "Margin" element
     */
    void setMargin(java.math.BigDecimal margin);
    
    /**
     * Sets (as xml) the "Margin" element
     */
    void xsetMargin(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type margin);
    
    /**
     * Unsets the "Margin" element
     */
    void unsetMargin();
    
    /**
     * Gets the "MarginOperand" element
     */
    java.lang.String getMarginOperand();
    
    /**
     * Gets (as xml) the "MarginOperand" element
     */
    com.cibeg.www.esb.common.v6_0.enums.MarginOperandOpenEnumType xgetMarginOperand();
    
    /**
     * True if has "MarginOperand" element
     */
    boolean isSetMarginOperand();
    
    /**
     * Sets the "MarginOperand" element
     */
    void setMarginOperand(java.lang.String marginOperand);
    
    /**
     * Sets (as xml) the "MarginOperand" element
     */
    void xsetMarginOperand(com.cibeg.www.esb.common.v6_0.enums.MarginOperandOpenEnumType marginOperand);
    
    /**
     * Unsets the "MarginOperand" element
     */
    void unsetMarginOperand();
    
    /**
     * Gets the "IntAPY" element
     */
    java.math.BigDecimal getIntAPY();
    
    /**
     * Gets (as xml) the "IntAPY" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetIntAPY();
    
    /**
     * True if has "IntAPY" element
     */
    boolean isSetIntAPY();
    
    /**
     * Sets the "IntAPY" element
     */
    void setIntAPY(java.math.BigDecimal intAPY);
    
    /**
     * Sets (as xml) the "IntAPY" element
     */
    void xsetIntAPY(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type intAPY);
    
    /**
     * Unsets the "IntAPY" element
     */
    void unsetIntAPY();
    
    /**
     * Gets the "IntAPR" element
     */
    java.math.BigDecimal getIntAPR();
    
    /**
     * Gets (as xml) the "IntAPR" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetIntAPR();
    
    /**
     * True if has "IntAPR" element
     */
    boolean isSetIntAPR();
    
    /**
     * Sets the "IntAPR" element
     */
    void setIntAPR(java.math.BigDecimal intAPR);
    
    /**
     * Sets (as xml) the "IntAPR" element
     */
    void xsetIntAPR(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type intAPR);
    
    /**
     * Unsets the "IntAPR" element
     */
    void unsetIntAPR();
    
    /**
     * Gets the "IntBase" element
     */
    java.lang.String getIntBase();
    
    /**
     * Gets (as xml) the "IntBase" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetIntBase();
    
    /**
     * True if has "IntBase" element
     */
    boolean isSetIntBase();
    
    /**
     * Sets the "IntBase" element
     */
    void setIntBase(java.lang.String intBase);
    
    /**
     * Sets (as xml) the "IntBase" element
     */
    void xsetIntBase(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type intBase);
    
    /**
     * Unsets the "IntBase" element
     */
    void unsetIntBase();
    
    /**
     * Gets the "MaxRate" element
     */
    java.math.BigDecimal getMaxRate();
    
    /**
     * Gets (as xml) the "MaxRate" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetMaxRate();
    
    /**
     * True if has "MaxRate" element
     */
    boolean isSetMaxRate();
    
    /**
     * Sets the "MaxRate" element
     */
    void setMaxRate(java.math.BigDecimal maxRate);
    
    /**
     * Sets (as xml) the "MaxRate" element
     */
    void xsetMaxRate(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type maxRate);
    
    /**
     * Unsets the "MaxRate" element
     */
    void unsetMaxRate();
    
    /**
     * Gets the "MinRate" element
     */
    java.math.BigDecimal getMinRate();
    
    /**
     * Gets (as xml) the "MinRate" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type xgetMinRate();
    
    /**
     * True if has "MinRate" element
     */
    boolean isSetMinRate();
    
    /**
     * Sets the "MinRate" element
     */
    void setMinRate(java.math.BigDecimal minRate);
    
    /**
     * Sets (as xml) the "MinRate" element
     */
    void xsetMinRate(com.cibeg.www.esb.common.v6_0.simpletypes.ND143Type minRate);
    
    /**
     * Unsets the "MinRate" element
     */
    void unsetMinRate();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.RateMatrixTierType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
