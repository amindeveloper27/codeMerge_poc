/*
 * XML Type:  CommissionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes;


/**
 * An XML CommissionType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public interface CommissionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CommissionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("commissiontypef2b2type");
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "CommissionType" element
     */
    java.lang.String getCommissionType();
    
    /**
     * Gets (as xml) the "CommissionType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.CommissionTypeOpenEnumType xgetCommissionType();
    
    /**
     * True if has "CommissionType" element
     */
    boolean isSetCommissionType();
    
    /**
     * Sets the "CommissionType" element
     */
    void setCommissionType(java.lang.String commissionType);
    
    /**
     * Sets (as xml) the "CommissionType" element
     */
    void xsetCommissionType(com.cibeg.www.esb.common.v6_0.enums.CommissionTypeOpenEnumType commissionType);
    
    /**
     * Unsets the "CommissionType" element
     */
    void unsetCommissionType();
    
    /**
     * Gets array of all "CommissionRate" elements
     */
    java.math.BigDecimal[] getCommissionRateArray();
    
    /**
     * Gets ith "CommissionRate" element
     */
    java.math.BigDecimal getCommissionRateArray(int i);
    
    /**
     * Gets (as xml) array of all "CommissionRate" elements
     */
    org.apache.xmlbeans.XmlDecimal[] xgetCommissionRateArray();
    
    /**
     * Gets (as xml) ith "CommissionRate" element
     */
    org.apache.xmlbeans.XmlDecimal xgetCommissionRateArray(int i);
    
    /**
     * Returns number of "CommissionRate" element
     */
    int sizeOfCommissionRateArray();
    
    /**
     * Sets array of all "CommissionRate" element
     */
    void setCommissionRateArray(java.math.BigDecimal[] commissionRateArray);
    
    /**
     * Sets ith "CommissionRate" element
     */
    void setCommissionRateArray(int i, java.math.BigDecimal commissionRate);
    
    /**
     * Sets (as xml) array of all "CommissionRate" element
     */
    void xsetCommissionRateArray(org.apache.xmlbeans.XmlDecimal[] commissionRateArray);
    
    /**
     * Sets (as xml) ith "CommissionRate" element
     */
    void xsetCommissionRateArray(int i, org.apache.xmlbeans.XmlDecimal commissionRate);
    
    /**
     * Inserts the value as the ith "CommissionRate" element
     */
    void insertCommissionRate(int i, java.math.BigDecimal commissionRate);
    
    /**
     * Appends the value as the last "CommissionRate" element
     */
    void addCommissionRate(java.math.BigDecimal commissionRate);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CommissionRate" element
     */
    org.apache.xmlbeans.XmlDecimal insertNewCommissionRate(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CommissionRate" element
     */
    org.apache.xmlbeans.XmlDecimal addNewCommissionRate();
    
    /**
     * Removes the ith "CommissionRate" element
     */
    void removeCommissionRate(int i);
    
    /**
     * Gets the "NewCommissionRate" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.NewCommissionRateType getNewCommissionRate();
    
    /**
     * True if has "NewCommissionRate" element
     */
    boolean isSetNewCommissionRate();
    
    /**
     * Sets the "NewCommissionRate" element
     */
    void setNewCommissionRate(com.cibeg.www.esb.financial.objects.v6_0.commontypes.NewCommissionRateType newCommissionRate);
    
    /**
     * Appends and returns a new empty "NewCommissionRate" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.NewCommissionRateType addNewNewCommissionRate();
    
    /**
     * Unsets the "NewCommissionRate" element
     */
    void unsetNewCommissionRate();
    
    /**
     * Gets the "CommissionWaiver" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionWaiverType getCommissionWaiver();
    
    /**
     * True if has "CommissionWaiver" element
     */
    boolean isSetCommissionWaiver();
    
    /**
     * Sets the "CommissionWaiver" element
     */
    void setCommissionWaiver(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionWaiverType commissionWaiver);
    
    /**
     * Appends and returns a new empty "CommissionWaiver" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionWaiverType addNewCommissionWaiver();
    
    /**
     * Unsets the "CommissionWaiver" element
     */
    void unsetCommissionWaiver();
    
    /**
     * Gets the "CommissionPayMethod" element
     */
    java.lang.String getCommissionPayMethod();
    
    /**
     * Gets (as xml) the "CommissionPayMethod" element
     */
    com.cibeg.www.esb.common.v6_0.enums.CommissionPayMethodEnumType xgetCommissionPayMethod();
    
    /**
     * True if has "CommissionPayMethod" element
     */
    boolean isSetCommissionPayMethod();
    
    /**
     * Sets the "CommissionPayMethod" element
     */
    void setCommissionPayMethod(java.lang.String commissionPayMethod);
    
    /**
     * Sets (as xml) the "CommissionPayMethod" element
     */
    void xsetCommissionPayMethod(com.cibeg.www.esb.common.v6_0.enums.CommissionPayMethodEnumType commissionPayMethod);
    
    /**
     * Unsets the "CommissionPayMethod" element
     */
    void unsetCommissionPayMethod();
    
    /**
     * Gets the "CommissionCalcMethod" element
     */
    java.lang.String getCommissionCalcMethod();
    
    /**
     * Gets (as xml) the "CommissionCalcMethod" element
     */
    com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType xgetCommissionCalcMethod();
    
    /**
     * True if has "CommissionCalcMethod" element
     */
    boolean isSetCommissionCalcMethod();
    
    /**
     * Sets the "CommissionCalcMethod" element
     */
    void setCommissionCalcMethod(java.lang.String commissionCalcMethod);
    
    /**
     * Sets (as xml) the "CommissionCalcMethod" element
     */
    void xsetCommissionCalcMethod(com.cibeg.www.esb.common.v6_0.enums.DailyAccrualOpenEnumType commissionCalcMethod);
    
    /**
     * Unsets the "CommissionCalcMethod" element
     */
    void unsetCommissionCalcMethod();
    
    /**
     * Gets the "CommissionFreq" element
     */
    java.lang.String getCommissionFreq();
    
    /**
     * Gets (as xml) the "CommissionFreq" element
     */
    com.cibeg.www.esb.common.v6_0.enums.InterestFrequencyOpenEnumType xgetCommissionFreq();
    
    /**
     * True if has "CommissionFreq" element
     */
    boolean isSetCommissionFreq();
    
    /**
     * Sets the "CommissionFreq" element
     */
    void setCommissionFreq(java.lang.String commissionFreq);
    
    /**
     * Sets (as xml) the "CommissionFreq" element
     */
    void xsetCommissionFreq(com.cibeg.www.esb.common.v6_0.enums.InterestFrequencyOpenEnumType commissionFreq);
    
    /**
     * Unsets the "CommissionFreq" element
     */
    void unsetCommissionFreq();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetDueDt();
    
    /**
     * True if has "DueDt" element
     */
    boolean isSetDueDt();
    
    /**
     * Sets the "DueDt" element
     */
    void setDueDt(java.util.Calendar dueDt);
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    void xsetDueDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.CommissionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
