/*
 * XML Type:  AccountInterestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes;


/**
 * An XML AccountInterestType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public interface AccountInterestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AccountInterestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("accountinteresttype0b0btype");
    
    /**
     * Gets the "IntFreq" element
     */
    java.lang.String getIntFreq();
    
    /**
     * Gets (as xml) the "IntFreq" element
     */
    com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType xgetIntFreq();
    
    /**
     * True if has "IntFreq" element
     */
    boolean isSetIntFreq();
    
    /**
     * Sets the "IntFreq" element
     */
    void setIntFreq(java.lang.String intFreq);
    
    /**
     * Sets (as xml) the "IntFreq" element
     */
    void xsetIntFreq(com.cibeg.www.esb.common.v5_0.enums.InterestFrequencyOpenEnumType intFreq);
    
    /**
     * Unsets the "IntFreq" element
     */
    void unsetIntFreq();
    
    /**
     * Gets array of all "IntRate" elements
     */
    java.math.BigDecimal[] getIntRateArray();
    
    /**
     * Gets ith "IntRate" element
     */
    java.math.BigDecimal getIntRateArray(int i);
    
    /**
     * Gets (as xml) array of all "IntRate" elements
     */
    org.apache.xmlbeans.XmlDecimal[] xgetIntRateArray();
    
    /**
     * Gets (as xml) ith "IntRate" element
     */
    org.apache.xmlbeans.XmlDecimal xgetIntRateArray(int i);
    
    /**
     * Returns number of "IntRate" element
     */
    int sizeOfIntRateArray();
    
    /**
     * Sets array of all "IntRate" element
     */
    void setIntRateArray(java.math.BigDecimal[] intRateArray);
    
    /**
     * Sets ith "IntRate" element
     */
    void setIntRateArray(int i, java.math.BigDecimal intRate);
    
    /**
     * Sets (as xml) array of all "IntRate" element
     */
    void xsetIntRateArray(org.apache.xmlbeans.XmlDecimal[] intRateArray);
    
    /**
     * Sets (as xml) ith "IntRate" element
     */
    void xsetIntRateArray(int i, org.apache.xmlbeans.XmlDecimal intRate);
    
    /**
     * Inserts the value as the ith "IntRate" element
     */
    void insertIntRate(int i, java.math.BigDecimal intRate);
    
    /**
     * Appends the value as the last "IntRate" element
     */
    void addIntRate(java.math.BigDecimal intRate);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "IntRate" element
     */
    org.apache.xmlbeans.XmlDecimal insertNewIntRate(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "IntRate" element
     */
    org.apache.xmlbeans.XmlDecimal addNewIntRate();
    
    /**
     * Removes the ith "IntRate" element
     */
    void removeIntRate(int i);
    
    /**
     * Gets the "NewIntRate" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.NewIntRateType getNewIntRate();
    
    /**
     * True if has "NewIntRate" element
     */
    boolean isSetNewIntRate();
    
    /**
     * Sets the "NewIntRate" element
     */
    void setNewIntRate(com.cibeg.www.esb.financial.objects.v5_0.commontypes.NewIntRateType newIntRate);
    
    /**
     * Appends and returns a new empty "NewIntRate" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.NewIntRateType addNewNewIntRate();
    
    /**
     * Unsets the "NewIntRate" element
     */
    void unsetNewIntRate();
    
    /**
     * Gets the "IntRateType" element
     */
    java.lang.String getIntRateType();
    
    /**
     * Gets (as xml) the "IntRateType" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC20Type xgetIntRateType();
    
    /**
     * True if has "IntRateType" element
     */
    boolean isSetIntRateType();
    
    /**
     * Sets the "IntRateType" element
     */
    void setIntRateType(java.lang.String intRateType);
    
    /**
     * Sets (as xml) the "IntRateType" element
     */
    void xsetIntRateType(com.cibeg.www.esb.common.v5_0.simpletypes.NC20Type intRateType);
    
    /**
     * Unsets the "IntRateType" element
     */
    void unsetIntRateType();
    
    /**
     * Gets the "IntBasis" element
     */
    java.lang.String getIntBasis();
    
    /**
     * Gets (as xml) the "IntBasis" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C15Type xgetIntBasis();
    
    /**
     * True if has "IntBasis" element
     */
    boolean isSetIntBasis();
    
    /**
     * Sets the "IntBasis" element
     */
    void setIntBasis(java.lang.String intBasis);
    
    /**
     * Sets (as xml) the "IntBasis" element
     */
    void xsetIntBasis(com.cibeg.www.esb.common.v5_0.simpletypes.C15Type intBasis);
    
    /**
     * Unsets the "IntBasis" element
     */
    void unsetIntBasis();
    
    /**
     * Gets the "IntAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getIntAmt();
    
    /**
     * True if has "IntAmt" element
     */
    boolean isSetIntAmt();
    
    /**
     * Sets the "IntAmt" element
     */
    void setIntAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType intAmt);
    
    /**
     * Appends and returns a new empty "IntAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewIntAmt();
    
    /**
     * Unsets the "IntAmt" element
     */
    void unsetIntAmt();
    
    /**
     * Gets the "IntDueDt" element
     */
    java.util.Calendar getIntDueDt();
    
    /**
     * Gets (as xml) the "IntDueDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetIntDueDt();
    
    /**
     * True if has "IntDueDt" element
     */
    boolean isSetIntDueDt();
    
    /**
     * Sets the "IntDueDt" element
     */
    void setIntDueDt(java.util.Calendar intDueDt);
    
    /**
     * Sets (as xml) the "IntDueDt" element
     */
    void xsetIntDueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType intDueDt);
    
    /**
     * Unsets the "IntDueDt" element
     */
    void unsetIntDueDt();
    
    /**
     * Gets the "IntPayMethod" element
     */
    java.lang.String getIntPayMethod();
    
    /**
     * Gets (as xml) the "IntPayMethod" element
     */
    com.cibeg.www.esb.common.v5_0.enums.IntPayMethodOpenEnum xgetIntPayMethod();
    
    /**
     * True if has "IntPayMethod" element
     */
    boolean isSetIntPayMethod();
    
    /**
     * Sets the "IntPayMethod" element
     */
    void setIntPayMethod(java.lang.String intPayMethod);
    
    /**
     * Sets (as xml) the "IntPayMethod" element
     */
    void xsetIntPayMethod(com.cibeg.www.esb.common.v5_0.enums.IntPayMethodOpenEnum intPayMethod);
    
    /**
     * Unsets the "IntPayMethod" element
     */
    void unsetIntPayMethod();
    
    /**
     * Gets the "IntCollMethod" element
     */
    java.lang.String getIntCollMethod();
    
    /**
     * Gets (as xml) the "IntCollMethod" element
     */
    com.cibeg.www.esb.common.v5_0.enums.InterestCollectionMethodOpenEnumType xgetIntCollMethod();
    
    /**
     * True if has "IntCollMethod" element
     */
    boolean isSetIntCollMethod();
    
    /**
     * Sets the "IntCollMethod" element
     */
    void setIntCollMethod(java.lang.String intCollMethod);
    
    /**
     * Sets (as xml) the "IntCollMethod" element
     */
    void xsetIntCollMethod(com.cibeg.www.esb.common.v5_0.enums.InterestCollectionMethodOpenEnumType intCollMethod);
    
    /**
     * Unsets the "IntCollMethod" element
     */
    void unsetIntCollMethod();
    
    /**
     * Gets the "IntKey" element
     */
    java.lang.String getIntKey();
    
    /**
     * Gets (as xml) the "IntKey" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C15Type xgetIntKey();
    
    /**
     * True if has "IntKey" element
     */
    boolean isSetIntKey();
    
    /**
     * Sets the "IntKey" element
     */
    void setIntKey(java.lang.String intKey);
    
    /**
     * Sets (as xml) the "IntKey" element
     */
    void xsetIntKey(com.cibeg.www.esb.common.v5_0.simpletypes.C15Type intKey);
    
    /**
     * Unsets the "IntKey" element
     */
    void unsetIntKey();
    
    /**
     * Gets the "IntSpread" element
     */
    java.lang.String getIntSpread();
    
    /**
     * Gets (as xml) the "IntSpread" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C15Type xgetIntSpread();
    
    /**
     * True if has "IntSpread" element
     */
    boolean isSetIntSpread();
    
    /**
     * Sets the "IntSpread" element
     */
    void setIntSpread(java.lang.String intSpread);
    
    /**
     * Sets (as xml) the "IntSpread" element
     */
    void xsetIntSpread(com.cibeg.www.esb.common.v5_0.simpletypes.C15Type intSpread);
    
    /**
     * Unsets the "IntSpread" element
     */
    void unsetIntSpread();
    
    /**
     * Gets the "NewIntSpread" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.NewIntSpreadType getNewIntSpread();
    
    /**
     * True if has "NewIntSpread" element
     */
    boolean isSetNewIntSpread();
    
    /**
     * Sets the "NewIntSpread" element
     */
    void setNewIntSpread(com.cibeg.www.esb.financial.objects.v5_0.commontypes.NewIntSpreadType newIntSpread);
    
    /**
     * Appends and returns a new empty "NewIntSpread" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.NewIntSpreadType addNewNewIntSpread();
    
    /**
     * Unsets the "NewIntSpread" element
     */
    void unsetNewIntSpread();
    
    /**
     * Gets the "PenaltySpread" element
     */
    java.lang.String getPenaltySpread();
    
    /**
     * Gets (as xml) the "PenaltySpread" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C15Type xgetPenaltySpread();
    
    /**
     * True if has "PenaltySpread" element
     */
    boolean isSetPenaltySpread();
    
    /**
     * Sets the "PenaltySpread" element
     */
    void setPenaltySpread(java.lang.String penaltySpread);
    
    /**
     * Sets (as xml) the "PenaltySpread" element
     */
    void xsetPenaltySpread(com.cibeg.www.esb.common.v5_0.simpletypes.C15Type penaltySpread);
    
    /**
     * Unsets the "PenaltySpread" element
     */
    void unsetPenaltySpread();
    
    /**
     * Gets the "PenaltyRate" element
     */
    java.math.BigDecimal getPenaltyRate();
    
    /**
     * Gets (as xml) the "PenaltyRate" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type xgetPenaltyRate();
    
    /**
     * True if has "PenaltyRate" element
     */
    boolean isSetPenaltyRate();
    
    /**
     * Sets the "PenaltyRate" element
     */
    void setPenaltyRate(java.math.BigDecimal penaltyRate);
    
    /**
     * Sets (as xml) the "PenaltyRate" element
     */
    void xsetPenaltyRate(com.cibeg.www.esb.common.v5_0.simpletypes.ND143Type penaltyRate);
    
    /**
     * Unsets the "PenaltyRate" element
     */
    void unsetPenaltyRate();
    
    /**
     * Gets the "AccrualMethod" element
     */
    java.lang.String getAccrualMethod();
    
    /**
     * Gets (as xml) the "AccrualMethod" element
     */
    com.cibeg.www.esb.common.v5_0.enums.AccrualMethodEnumType xgetAccrualMethod();
    
    /**
     * True if has "AccrualMethod" element
     */
    boolean isSetAccrualMethod();
    
    /**
     * Sets the "AccrualMethod" element
     */
    void setAccrualMethod(java.lang.String accrualMethod);
    
    /**
     * Sets (as xml) the "AccrualMethod" element
     */
    void xsetAccrualMethod(com.cibeg.www.esb.common.v5_0.enums.AccrualMethodEnumType accrualMethod);
    
    /**
     * Unsets the "AccrualMethod" element
     */
    void unsetAccrualMethod();
    
    /**
     * Gets the "YieldMethodInd" element
     */
    boolean getYieldMethodInd();
    
    /**
     * Gets (as xml) the "YieldMethodInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetYieldMethodInd();
    
    /**
     * True if has "YieldMethodInd" element
     */
    boolean isSetYieldMethodInd();
    
    /**
     * Sets the "YieldMethodInd" element
     */
    void setYieldMethodInd(boolean yieldMethodInd);
    
    /**
     * Sets (as xml) the "YieldMethodInd" element
     */
    void xsetYieldMethodInd(org.apache.xmlbeans.XmlBoolean yieldMethodInd);
    
    /**
     * Unsets the "YieldMethodInd" element
     */
    void unsetYieldMethodInd();
    
    /**
     * Gets the "DefaultRateInd" element
     */
    boolean getDefaultRateInd();
    
    /**
     * Gets (as xml) the "DefaultRateInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetDefaultRateInd();
    
    /**
     * True if has "DefaultRateInd" element
     */
    boolean isSetDefaultRateInd();
    
    /**
     * Sets the "DefaultRateInd" element
     */
    void setDefaultRateInd(boolean defaultRateInd);
    
    /**
     * Sets (as xml) the "DefaultRateInd" element
     */
    void xsetDefaultRateInd(org.apache.xmlbeans.XmlBoolean defaultRateInd);
    
    /**
     * Unsets the "DefaultRateInd" element
     */
    void unsetDefaultRateInd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
