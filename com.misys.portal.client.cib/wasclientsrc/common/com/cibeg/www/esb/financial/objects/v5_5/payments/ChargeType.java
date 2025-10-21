/*
 * XML Type:  ChargeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments;


/**
 * An XML ChargeType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public interface ChargeType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ChargeType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("chargetypedefctype");
    
    /**
     * Gets the "ChargeRegulation" element
     */
    java.lang.String getChargeRegulation();
    
    /**
     * Gets (as xml) the "ChargeRegulation" element
     */
    com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType xgetChargeRegulation();
    
    /**
     * True if has "ChargeRegulation" element
     */
    boolean isSetChargeRegulation();
    
    /**
     * Sets the "ChargeRegulation" element
     */
    void setChargeRegulation(java.lang.String chargeRegulation);
    
    /**
     * Sets (as xml) the "ChargeRegulation" element
     */
    void xsetChargeRegulation(com.cibeg.www.esb.common.v5_5.enums.ChargeRegulationOpenEnumType chargeRegulation);
    
    /**
     * Unsets the "ChargeRegulation" element
     */
    void unsetChargeRegulation();
    
    /**
     * Gets array of all "ChargeType" elements
     */
    java.lang.String[] getChargeTypeArray();
    
    /**
     * Gets ith "ChargeType" element
     */
    java.lang.String getChargeTypeArray(int i);
    
    /**
     * Gets (as xml) array of all "ChargeType" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] xgetChargeTypeArray();
    
    /**
     * Gets (as xml) ith "ChargeType" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type xgetChargeTypeArray(int i);
    
    /**
     * Returns number of "ChargeType" element
     */
    int sizeOfChargeTypeArray();
    
    /**
     * Sets array of all "ChargeType" element
     */
    void setChargeTypeArray(java.lang.String[] chargeTypeArray);
    
    /**
     * Sets ith "ChargeType" element
     */
    void setChargeTypeArray(int i, java.lang.String chargeType);
    
    /**
     * Sets (as xml) array of all "ChargeType" element
     */
    void xsetChargeTypeArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] chargeTypeArray);
    
    /**
     * Sets (as xml) ith "ChargeType" element
     */
    void xsetChargeTypeArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type chargeType);
    
    /**
     * Inserts the value as the ith "ChargeType" element
     */
    void insertChargeType(int i, java.lang.String chargeType);
    
    /**
     * Appends the value as the last "ChargeType" element
     */
    void addChargeType(java.lang.String chargeType);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChargeType" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type insertNewChargeType(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChargeType" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type addNewChargeType();
    
    /**
     * Removes the ith "ChargeType" element
     */
    void removeChargeType(int i);
    
    /**
     * Gets the "ChargeSource" element
     */
    java.lang.String getChargeSource();
    
    /**
     * Gets (as xml) the "ChargeSource" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetChargeSource();
    
    /**
     * True if has "ChargeSource" element
     */
    boolean isSetChargeSource();
    
    /**
     * Sets the "ChargeSource" element
     */
    void setChargeSource(java.lang.String chargeSource);
    
    /**
     * Sets (as xml) the "ChargeSource" element
     */
    void xsetChargeSource(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type chargeSource);
    
    /**
     * Unsets the "ChargeSource" element
     */
    void unsetChargeSource();
    
    /**
     * Gets array of all "ChargeAmt" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[] getChargeAmtArray();
    
    /**
     * Gets ith "ChargeAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getChargeAmtArray(int i);
    
    /**
     * Returns number of "ChargeAmt" element
     */
    int sizeOfChargeAmtArray();
    
    /**
     * Sets array of all "ChargeAmt" element
     */
    void setChargeAmtArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType[] chargeAmtArray);
    
    /**
     * Sets ith "ChargeAmt" element
     */
    void setChargeAmtArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType chargeAmt);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChargeAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType insertNewChargeAmt(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChargeAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewChargeAmt();
    
    /**
     * Removes the ith "ChargeAmt" element
     */
    void removeChargeAmt(int i);
    
    /**
     * Gets the "ChargeFor" element
     */
    java.lang.String getChargeFor();
    
    /**
     * Gets (as xml) the "ChargeFor" element
     */
    org.apache.xmlbeans.XmlString xgetChargeFor();
    
    /**
     * True if has "ChargeFor" element
     */
    boolean isSetChargeFor();
    
    /**
     * Sets the "ChargeFor" element
     */
    void setChargeFor(java.lang.String chargeFor);
    
    /**
     * Sets (as xml) the "ChargeFor" element
     */
    void xsetChargeFor(org.apache.xmlbeans.XmlString chargeFor);
    
    /**
     * Unsets the "ChargeFor" element
     */
    void unsetChargeFor();
    
    /**
     * Gets array of all "ChargeCode" elements
     */
    java.lang.String[] getChargeCodeArray();
    
    /**
     * Gets ith "ChargeCode" element
     */
    java.lang.String getChargeCodeArray(int i);
    
    /**
     * Gets (as xml) array of all "ChargeCode" elements
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] xgetChargeCodeArray();
    
    /**
     * Gets (as xml) ith "ChargeCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type xgetChargeCodeArray(int i);
    
    /**
     * Returns number of "ChargeCode" element
     */
    int sizeOfChargeCodeArray();
    
    /**
     * Sets array of all "ChargeCode" element
     */
    void setChargeCodeArray(java.lang.String[] chargeCodeArray);
    
    /**
     * Sets ith "ChargeCode" element
     */
    void setChargeCodeArray(int i, java.lang.String chargeCode);
    
    /**
     * Sets (as xml) array of all "ChargeCode" element
     */
    void xsetChargeCodeArray(com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type[] chargeCodeArray);
    
    /**
     * Sets (as xml) ith "ChargeCode" element
     */
    void xsetChargeCodeArray(int i, com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type chargeCode);
    
    /**
     * Inserts the value as the ith "ChargeCode" element
     */
    void insertChargeCode(int i, java.lang.String chargeCode);
    
    /**
     * Appends the value as the last "ChargeCode" element
     */
    void addChargeCode(java.lang.String chargeCode);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "ChargeCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type insertNewChargeCode(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "ChargeCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC40Type addNewChargeCode();
    
    /**
     * Removes the ith "ChargeCode" element
     */
    void removeChargeCode(int i);
    
    /**
     * Gets the "ChargeCommission" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeCommissionType getChargeCommission();
    
    /**
     * True if has "ChargeCommission" element
     */
    boolean isSetChargeCommission();
    
    /**
     * Sets the "ChargeCommission" element
     */
    void setChargeCommission(com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeCommissionType chargeCommission);
    
    /**
     * Appends and returns a new empty "ChargeCommission" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeCommissionType addNewChargeCommission();
    
    /**
     * Unsets the "ChargeCommission" element
     */
    void unsetChargeCommission();
    
    /**
     * Gets the "ChargeDt" element
     */
    java.util.Calendar getChargeDt();
    
    /**
     * Gets (as xml) the "ChargeDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetChargeDt();
    
    /**
     * True if has "ChargeDt" element
     */
    boolean isSetChargeDt();
    
    /**
     * Sets the "ChargeDt" element
     */
    void setChargeDt(java.util.Calendar chargeDt);
    
    /**
     * Sets (as xml) the "ChargeDt" element
     */
    void xsetChargeDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType chargeDt);
    
    /**
     * Unsets the "ChargeDt" element
     */
    void unsetChargeDt();
    
    /**
     * Gets the "ChargeBookDt" element
     */
    java.util.Calendar getChargeBookDt();
    
    /**
     * Gets (as xml) the "ChargeBookDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetChargeBookDt();
    
    /**
     * True if has "ChargeBookDt" element
     */
    boolean isSetChargeBookDt();
    
    /**
     * Sets the "ChargeBookDt" element
     */
    void setChargeBookDt(java.util.Calendar chargeBookDt);
    
    /**
     * Sets (as xml) the "ChargeBookDt" element
     */
    void xsetChargeBookDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType chargeBookDt);
    
    /**
     * Unsets the "ChargeBookDt" element
     */
    void unsetChargeBookDt();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetDueDt();
    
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
    void xsetDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * Gets the "ChargeCapInd" element
     */
    boolean getChargeCapInd();
    
    /**
     * Gets (as xml) the "ChargeCapInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetChargeCapInd();
    
    /**
     * True if has "ChargeCapInd" element
     */
    boolean isSetChargeCapInd();
    
    /**
     * Sets the "ChargeCapInd" element
     */
    void setChargeCapInd(boolean chargeCapInd);
    
    /**
     * Sets (as xml) the "ChargeCapInd" element
     */
    void xsetChargeCapInd(org.apache.xmlbeans.XmlBoolean chargeCapInd);
    
    /**
     * Unsets the "ChargeCapInd" element
     */
    void unsetChargeCapInd();
    
    /**
     * Gets the "ChargeDebitAcct" element
     */
    java.lang.String getChargeDebitAcct();
    
    /**
     * Gets (as xml) the "ChargeDebitAcct" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetChargeDebitAcct();
    
    /**
     * True if has "ChargeDebitAcct" element
     */
    boolean isSetChargeDebitAcct();
    
    /**
     * Sets the "ChargeDebitAcct" element
     */
    void setChargeDebitAcct(java.lang.String chargeDebitAcct);
    
    /**
     * Sets (as xml) the "ChargeDebitAcct" element
     */
    void xsetChargeDebitAcct(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType chargeDebitAcct);
    
    /**
     * Unsets the "ChargeDebitAcct" element
     */
    void unsetChargeDebitAcct();
    
    /**
     * Gets the "ChargeFreq" element
     */
    java.lang.String getChargeFreq();
    
    /**
     * Gets (as xml) the "ChargeFreq" element
     */
    com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType xgetChargeFreq();
    
    /**
     * True if has "ChargeFreq" element
     */
    boolean isSetChargeFreq();
    
    /**
     * Sets the "ChargeFreq" element
     */
    void setChargeFreq(java.lang.String chargeFreq);
    
    /**
     * Sets (as xml) the "ChargeFreq" element
     */
    void xsetChargeFreq(com.cibeg.www.esb.common.v5_5.enums.FreqOpenEnumType chargeFreq);
    
    /**
     * Unsets the "ChargeFreq" element
     */
    void unsetChargeFreq();
    
    /**
     * Gets the "ChargeCalcBase" element
     */
    java.lang.String getChargeCalcBase();
    
    /**
     * Gets (as xml) the "ChargeCalcBase" element
     */
    com.cibeg.www.esb.common.v5_5.enums.ChargeCalcBaseOpenEnum xgetChargeCalcBase();
    
    /**
     * True if has "ChargeCalcBase" element
     */
    boolean isSetChargeCalcBase();
    
    /**
     * Sets the "ChargeCalcBase" element
     */
    void setChargeCalcBase(java.lang.String chargeCalcBase);
    
    /**
     * Sets (as xml) the "ChargeCalcBase" element
     */
    void xsetChargeCalcBase(com.cibeg.www.esb.common.v5_5.enums.ChargeCalcBaseOpenEnum chargeCalcBase);
    
    /**
     * Unsets the "ChargeCalcBase" element
     */
    void unsetChargeCalcBase();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.ChargeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
