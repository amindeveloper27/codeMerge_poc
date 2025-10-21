/*
 * XML Type:  FinancialDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party;


/**
 * An XML FinancialDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public interface FinancialDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FinancialDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2BCB3512C06F8173D55064216F086076").resolveHandle("financialdatatype735ctype");
    
    /**
     * Gets the "FinancialType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType.Enum getFinancialType();
    
    /**
     * Gets (as xml) the "FinancialType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType xgetFinancialType();
    
    /**
     * True if has "FinancialType" element
     */
    boolean isSetFinancialType();
    
    /**
     * Sets the "FinancialType" element
     */
    void setFinancialType(com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType.Enum financialType);
    
    /**
     * Sets (as xml) the "FinancialType" element
     */
    void xsetFinancialType(com.cibeg.www.esb.common.v2_0.enums.FinancialTypeEnumType financialType);
    
    /**
     * Unsets the "FinancialType" element
     */
    void unsetFinancialType();
    
    /**
     * Gets the "FinancialSubType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType.Enum getFinancialSubType();
    
    /**
     * Gets (as xml) the "FinancialSubType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType xgetFinancialSubType();
    
    /**
     * True if has "FinancialSubType" element
     */
    boolean isSetFinancialSubType();
    
    /**
     * Sets the "FinancialSubType" element
     */
    void setFinancialSubType(com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType.Enum financialSubType);
    
    /**
     * Sets (as xml) the "FinancialSubType" element
     */
    void xsetFinancialSubType(com.cibeg.www.esb.common.v2_0.enums.FinancialSubTypeEnumType financialSubType);
    
    /**
     * Unsets the "FinancialSubType" element
     */
    void unsetFinancialSubType();
    
    /**
     * Gets the "Freq" element
     */
    java.lang.String getFreq();
    
    /**
     * Gets (as xml) the "Freq" element
     */
    com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType xgetFreq();
    
    /**
     * True if has "Freq" element
     */
    boolean isSetFreq();
    
    /**
     * Sets the "Freq" element
     */
    void setFreq(java.lang.String freq);
    
    /**
     * Sets (as xml) the "Freq" element
     */
    void xsetFreq(com.cibeg.www.esb.common.v2_0.enums.FreqOpenEnumType freq);
    
    /**
     * Unsets the "Freq" element
     */
    void unsetFreq();
    
    /**
     * Gets the "FinancialAmt" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType getFinancialAmt();
    
    /**
     * True if has "FinancialAmt" element
     */
    boolean isSetFinancialAmt();
    
    /**
     * Sets the "FinancialAmt" element
     */
    void setFinancialAmt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType financialAmt);
    
    /**
     * Appends and returns a new empty "FinancialAmt" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.CurAmtType addNewFinancialAmt();
    
    /**
     * Unsets the "FinancialAmt" element
     */
    void unsetFinancialAmt();
    
    /**
     * Gets the "UpDt" element
     */
    java.util.Calendar getUpDt();
    
    /**
     * Gets (as xml) the "UpDt" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.DateType xgetUpDt();
    
    /**
     * True if has "UpDt" element
     */
    boolean isSetUpDt();
    
    /**
     * Sets the "UpDt" element
     */
    void setUpDt(java.util.Calendar upDt);
    
    /**
     * Sets (as xml) the "UpDt" element
     */
    void xsetUpDt(com.cibeg.www.esb.common.v2_0.simpletypes.DateType upDt);
    
    /**
     * Unsets the "UpDt" element
     */
    void unsetUpDt();
    
    /**
     * Gets the "Desc" element
     */
    java.lang.String getDesc();
    
    /**
     * Gets (as xml) the "Desc" element
     */
    org.apache.xmlbeans.XmlString xgetDesc();
    
    /**
     * True if has "Desc" element
     */
    boolean isSetDesc();
    
    /**
     * Sets the "Desc" element
     */
    void setDesc(java.lang.String desc);
    
    /**
     * Sets (as xml) the "Desc" element
     */
    void xsetDesc(org.apache.xmlbeans.XmlString desc);
    
    /**
     * Unsets the "Desc" element
     */
    void unsetDesc();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.FinancialDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
