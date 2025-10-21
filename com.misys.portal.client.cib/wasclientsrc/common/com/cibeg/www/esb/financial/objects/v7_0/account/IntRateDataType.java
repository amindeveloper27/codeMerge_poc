/*
 * XML Type:  IntRateDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.account;


/**
 * An XML IntRateDataType(@http://www.cibeg.com/esb/financial/objects/v7.0/Account).
 *
 * This is a complex type.
 */
public interface IntRateDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(IntRateDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("intratedatatype696etype");
    
    /**
     * Gets array of all "RateMatrixTier" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType[] getRateMatrixTierArray();
    
    /**
     * Gets ith "RateMatrixTier" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType getRateMatrixTierArray(int i);
    
    /**
     * Returns number of "RateMatrixTier" element
     */
    int sizeOfRateMatrixTierArray();
    
    /**
     * Sets array of all "RateMatrixTier" element
     */
    void setRateMatrixTierArray(com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType[] rateMatrixTierArray);
    
    /**
     * Sets ith "RateMatrixTier" element
     */
    void setRateMatrixTierArray(int i, com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType rateMatrixTier);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "RateMatrixTier" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType insertNewRateMatrixTier(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "RateMatrixTier" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.RateMatrixTierType addNewRateMatrixTier();
    
    /**
     * Removes the ith "RateMatrixTier" element
     */
    void removeRateMatrixTier(int i);
    
    /**
     * Gets the "LowCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getLowCurAmt();
    
    /**
     * True if has "LowCurAmt" element
     */
    boolean isSetLowCurAmt();
    
    /**
     * Sets the "LowCurAmt" element
     */
    void setLowCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType lowCurAmt);
    
    /**
     * Appends and returns a new empty "LowCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewLowCurAmt();
    
    /**
     * Unsets the "LowCurAmt" element
     */
    void unsetLowCurAmt();
    
    /**
     * Gets the "LowWaiveInd" element
     */
    boolean getLowWaiveInd();
    
    /**
     * Gets (as xml) the "LowWaiveInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetLowWaiveInd();
    
    /**
     * True if has "LowWaiveInd" element
     */
    boolean isSetLowWaiveInd();
    
    /**
     * Sets the "LowWaiveInd" element
     */
    void setLowWaiveInd(boolean lowWaiveInd);
    
    /**
     * Sets (as xml) the "LowWaiveInd" element
     */
    void xsetLowWaiveInd(org.apache.xmlbeans.XmlBoolean lowWaiveInd);
    
    /**
     * Unsets the "LowWaiveInd" element
     */
    void unsetLowWaiveInd();
    
    /**
     * Gets the "IntRateCategory" element
     */
    java.lang.String getIntRateCategory();
    
    /**
     * Gets (as xml) the "IntRateCategory" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetIntRateCategory();
    
    /**
     * True if has "IntRateCategory" element
     */
    boolean isSetIntRateCategory();
    
    /**
     * Sets the "IntRateCategory" element
     */
    void setIntRateCategory(java.lang.String intRateCategory);
    
    /**
     * Sets (as xml) the "IntRateCategory" element
     */
    void xsetIntRateCategory(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type intRateCategory);
    
    /**
     * Unsets the "IntRateCategory" element
     */
    void unsetIntRateCategory();
    
    /**
     * Gets the "Desc" element
     */
    java.lang.String getDesc();
    
    /**
     * Gets (as xml) the "Desc" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetDesc();
    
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
    void xsetDesc(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type desc);
    
    /**
     * Unsets the "Desc" element
     */
    void unsetDesc();
    
    /**
     * Gets the "BasedOnCode" element
     */
    java.lang.String getBasedOnCode();
    
    /**
     * Gets (as xml) the "BasedOnCode" element
     */
    com.cibeg.www.esb.common.v7_0.enums.BasedOnCodeOpenEnumType xgetBasedOnCode();
    
    /**
     * True if has "BasedOnCode" element
     */
    boolean isSetBasedOnCode();
    
    /**
     * Sets the "BasedOnCode" element
     */
    void setBasedOnCode(java.lang.String basedOnCode);
    
    /**
     * Sets (as xml) the "BasedOnCode" element
     */
    void xsetBasedOnCode(com.cibeg.www.esb.common.v7_0.enums.BasedOnCodeOpenEnumType basedOnCode);
    
    /**
     * Unsets the "BasedOnCode" element
     */
    void unsetBasedOnCode();
    
    /**
     * Gets the "BasedOnValue" element
     */
    java.math.BigDecimal getBasedOnValue();
    
    /**
     * Gets (as xml) the "BasedOnValue" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type xgetBasedOnValue();
    
    /**
     * True if has "BasedOnValue" element
     */
    boolean isSetBasedOnValue();
    
    /**
     * Sets the "BasedOnValue" element
     */
    void setBasedOnValue(java.math.BigDecimal basedOnValue);
    
    /**
     * Sets (as xml) the "BasedOnValue" element
     */
    void xsetBasedOnValue(com.cibeg.www.esb.common.v7_0.simpletypes.ND143Type basedOnValue);
    
    /**
     * Unsets the "BasedOnValue" element
     */
    void unsetBasedOnValue();
    
    /**
     * Gets the "AccrualFrequency" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType getAccrualFrequency();
    
    /**
     * True if has "AccrualFrequency" element
     */
    boolean isSetAccrualFrequency();
    
    /**
     * Sets the "AccrualFrequency" element
     */
    void setAccrualFrequency(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType accrualFrequency);
    
    /**
     * Appends and returns a new empty "AccrualFrequency" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType addNewAccrualFrequency();
    
    /**
     * Unsets the "AccrualFrequency" element
     */
    void unsetAccrualFrequency();
    
    /**
     * Gets the "AccrualMethod" element
     */
    java.lang.String getAccrualMethod();
    
    /**
     * Gets (as xml) the "AccrualMethod" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetAccrualMethod();
    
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
    void xsetAccrualMethod(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type accrualMethod);
    
    /**
     * Unsets the "AccrualMethod" element
     */
    void unsetAccrualMethod();
    
    /**
     * Gets the "DailyAccrual" element
     */
    java.lang.String getDailyAccrual();
    
    /**
     * Gets (as xml) the "DailyAccrual" element
     */
    com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType xgetDailyAccrual();
    
    /**
     * True if has "DailyAccrual" element
     */
    boolean isSetDailyAccrual();
    
    /**
     * Sets the "DailyAccrual" element
     */
    void setDailyAccrual(java.lang.String dailyAccrual);
    
    /**
     * Sets (as xml) the "DailyAccrual" element
     */
    void xsetDailyAccrual(com.cibeg.www.esb.common.v7_0.enums.DailyAccrualOpenEnumType dailyAccrual);
    
    /**
     * Unsets the "DailyAccrual" element
     */
    void unsetDailyAccrual();
    
    /**
     * Gets the "CapFrequency" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType getCapFrequency();
    
    /**
     * True if has "CapFrequency" element
     */
    boolean isSetCapFrequency();
    
    /**
     * Sets the "CapFrequency" element
     */
    void setCapFrequency(com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType capFrequency);
    
    /**
     * Appends and returns a new empty "CapFrequency" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.RecurRuleType addNewCapFrequency();
    
    /**
     * Unsets the "CapFrequency" element
     */
    void unsetCapFrequency();
    
    /**
     * Gets the "IntRateType" element
     */
    java.lang.String getIntRateType();
    
    /**
     * Gets (as xml) the "IntRateType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.IntRateTypeOpenEnumType xgetIntRateType();
    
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
    void xsetIntRateType(com.cibeg.www.esb.common.v7_0.enums.IntRateTypeOpenEnumType intRateType);
    
    /**
     * Unsets the "IntRateType" element
     */
    void unsetIntRateType();
    
    /**
     * Gets the "CompoundInd" element
     */
    boolean getCompoundInd();
    
    /**
     * Gets (as xml) the "CompoundInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCompoundInd();
    
    /**
     * True if has "CompoundInd" element
     */
    boolean isSetCompoundInd();
    
    /**
     * Sets the "CompoundInd" element
     */
    void setCompoundInd(boolean compoundInd);
    
    /**
     * Sets (as xml) the "CompoundInd" element
     */
    void xsetCompoundInd(org.apache.xmlbeans.XmlBoolean compoundInd);
    
    /**
     * Unsets the "CompoundInd" element
     */
    void unsetCompoundInd();
    
    /**
     * Gets the "EffDt" element
     */
    java.util.Calendar getEffDt();
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetEffDt();
    
    /**
     * True if has "EffDt" element
     */
    boolean isSetEffDt();
    
    /**
     * Sets the "EffDt" element
     */
    void setEffDt(java.util.Calendar effDt);
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    void xsetEffDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType effDt);
    
    /**
     * Unsets the "EffDt" element
     */
    void unsetEffDt();
    
    /**
     * Gets the "ExpDt" element
     */
    java.lang.String getExpDt();
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType xgetExpDt();
    
    /**
     * True if has "ExpDt" element
     */
    boolean isSetExpDt();
    
    /**
     * Sets the "ExpDt" element
     */
    void setExpDt(java.lang.String expDt);
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    void xsetExpDt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.ExpiryDateType expDt);
    
    /**
     * Unsets the "ExpDt" element
     */
    void unsetExpDt();
    
    /**
     * Gets the "TierAmtType" element
     */
    java.lang.String getTierAmtType();
    
    /**
     * Gets (as xml) the "TierAmtType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C80Type xgetTierAmtType();
    
    /**
     * True if has "TierAmtType" element
     */
    boolean isSetTierAmtType();
    
    /**
     * Sets the "TierAmtType" element
     */
    void setTierAmtType(java.lang.String tierAmtType);
    
    /**
     * Sets (as xml) the "TierAmtType" element
     */
    void xsetTierAmtType(com.cibeg.www.esb.common.v7_0.simpletypes.C80Type tierAmtType);
    
    /**
     * Unsets the "TierAmtType" element
     */
    void unsetTierAmtType();
    
    /**
     * Gets the "TaxCode" element
     */
    java.lang.String getTaxCode();
    
    /**
     * Gets (as xml) the "TaxCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type xgetTaxCode();
    
    /**
     * True if has "TaxCode" element
     */
    boolean isSetTaxCode();
    
    /**
     * Sets the "TaxCode" element
     */
    void setTaxCode(java.lang.String taxCode);
    
    /**
     * Sets (as xml) the "TaxCode" element
     */
    void xsetTaxCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC12Type taxCode);
    
    /**
     * Unsets the "TaxCode" element
     */
    void unsetTaxCode();
    
    /**
     * Gets the "ChargeCode" element
     */
    java.lang.String getChargeCode();
    
    /**
     * Gets (as xml) the "ChargeCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetChargeCode();
    
    /**
     * True if has "ChargeCode" element
     */
    boolean isSetChargeCode();
    
    /**
     * Sets the "ChargeCode" element
     */
    void setChargeCode(java.lang.String chargeCode);
    
    /**
     * Sets (as xml) the "ChargeCode" element
     */
    void xsetChargeCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type chargeCode);
    
    /**
     * Unsets the "ChargeCode" element
     */
    void unsetChargeCode();
    
    /**
     * Gets the "BalType" element
     */
    java.lang.String getBalType();
    
    /**
     * Gets (as xml) the "BalType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.InterestBalanceTypeEnumType xgetBalType();
    
    /**
     * True if has "BalType" element
     */
    boolean isSetBalType();
    
    /**
     * Sets the "BalType" element
     */
    void setBalType(java.lang.String balType);
    
    /**
     * Sets (as xml) the "BalType" element
     */
    void xsetBalType(com.cibeg.www.esb.common.v7_0.enums.InterestBalanceTypeEnumType balType);
    
    /**
     * Unsets the "BalType" element
     */
    void unsetBalType();
    
    /**
     * Gets the "CalcType" element
     */
    java.lang.String getCalcType();
    
    /**
     * Gets (as xml) the "CalcType" element
     */
    com.cibeg.www.esb.common.v7_0.enums.CalculationTypeEnumType xgetCalcType();
    
    /**
     * True if has "CalcType" element
     */
    boolean isSetCalcType();
    
    /**
     * Sets the "CalcType" element
     */
    void setCalcType(java.lang.String calcType);
    
    /**
     * Sets (as xml) the "CalcType" element
     */
    void xsetCalcType(com.cibeg.www.esb.common.v7_0.enums.CalculationTypeEnumType calcType);
    
    /**
     * Unsets the "CalcType" element
     */
    void unsetCalcType();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.account.IntRateDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
