/*
 * XML Type:  FeeType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments;


/**
 * An XML FeeType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public interface FeeType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FeeType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("feetyped781type");
    
    /**
     * Gets the "FeeType" element
     */
    java.lang.String getFeeType();
    
    /**
     * Gets (as xml) the "FeeType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.FeeTypeOpenEnumType xgetFeeType();
    
    /**
     * Sets the "FeeType" element
     */
    void setFeeType(java.lang.String feeType);
    
    /**
     * Sets (as xml) the "FeeType" element
     */
    void xsetFeeType(com.cibeg.www.esb.common.v5_0.enums.FeeTypeOpenEnumType feeType);
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "Rate" element
     */
    java.math.BigDecimal getRate();
    
    /**
     * Gets (as xml) the "Rate" element
     */
    org.apache.xmlbeans.XmlDecimal xgetRate();
    
    /**
     * True if has "Rate" element
     */
    boolean isSetRate();
    
    /**
     * Sets the "Rate" element
     */
    void setRate(java.math.BigDecimal rate);
    
    /**
     * Sets (as xml) the "Rate" element
     */
    void xsetRate(org.apache.xmlbeans.XmlDecimal rate);
    
    /**
     * Unsets the "Rate" element
     */
    void unsetRate();
    
    /**
     * Gets the "MinCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getMinCurAmt();
    
    /**
     * True if has "MinCurAmt" element
     */
    boolean isSetMinCurAmt();
    
    /**
     * Sets the "MinCurAmt" element
     */
    void setMinCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType minCurAmt);
    
    /**
     * Appends and returns a new empty "MinCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewMinCurAmt();
    
    /**
     * Unsets the "MinCurAmt" element
     */
    void unsetMinCurAmt();
    
    /**
     * Gets the "MaxCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getMaxCurAmt();
    
    /**
     * True if has "MaxCurAmt" element
     */
    boolean isSetMaxCurAmt();
    
    /**
     * Sets the "MaxCurAmt" element
     */
    void setMaxCurAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType maxCurAmt);
    
    /**
     * Appends and returns a new empty "MaxCurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewMaxCurAmt();
    
    /**
     * Unsets the "MaxCurAmt" element
     */
    void unsetMaxCurAmt();
    
    /**
     * Gets the "FeePlan" element
     */
    java.lang.String getFeePlan();
    
    /**
     * Gets (as xml) the "FeePlan" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C80Type xgetFeePlan();
    
    /**
     * True if has "FeePlan" element
     */
    boolean isSetFeePlan();
    
    /**
     * Sets the "FeePlan" element
     */
    void setFeePlan(java.lang.String feePlan);
    
    /**
     * Sets (as xml) the "FeePlan" element
     */
    void xsetFeePlan(com.cibeg.www.esb.common.v5_0.simpletypes.C80Type feePlan);
    
    /**
     * Unsets the "FeePlan" element
     */
    void unsetFeePlan();
    
    /**
     * Gets the "WaiveFeeInd" element
     */
    boolean getWaiveFeeInd();
    
    /**
     * Gets (as xml) the "WaiveFeeInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetWaiveFeeInd();
    
    /**
     * True if has "WaiveFeeInd" element
     */
    boolean isSetWaiveFeeInd();
    
    /**
     * Sets the "WaiveFeeInd" element
     */
    void setWaiveFeeInd(boolean waiveFeeInd);
    
    /**
     * Sets (as xml) the "WaiveFeeInd" element
     */
    void xsetWaiveFeeInd(org.apache.xmlbeans.XmlBoolean waiveFeeInd);
    
    /**
     * Unsets the "WaiveFeeInd" element
     */
    void unsetWaiveFeeInd();
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType xgetAcctNum();
    
    /**
     * True if has "AcctNum" element
     */
    boolean isSetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType acctNum);
    
    /**
     * Unsets the "AcctNum" element
     */
    void unsetAcctNum();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.FeeType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
