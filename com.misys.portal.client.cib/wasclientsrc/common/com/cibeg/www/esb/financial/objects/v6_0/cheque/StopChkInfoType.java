/*
 * XML Type:  StopChkInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cheque
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cheque;


/**
 * An XML StopChkInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/cheque).
 *
 * This is a complex type.
 */
public interface StopChkInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(StopChkInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE310AE07A2EC5AF4821E2391BCDFECB1").resolveHandle("stopchkinfotype1b88type");
    
    /**
     * Gets the "ChkNum" element
     */
    java.lang.String getChkNum();
    
    /**
     * Gets (as xml) the "ChkNum" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetChkNum();
    
    /**
     * True if has "ChkNum" element
     */
    boolean isSetChkNum();
    
    /**
     * Sets the "ChkNum" element
     */
    void setChkNum(java.lang.String chkNum);
    
    /**
     * Sets (as xml) the "ChkNum" element
     */
    void xsetChkNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type chkNum);
    
    /**
     * Unsets the "ChkNum" element
     */
    void unsetChkNum();
    
    /**
     * Gets the "ChkNumRange" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType getChkNumRange();
    
    /**
     * True if has "ChkNumRange" element
     */
    boolean isSetChkNumRange();
    
    /**
     * Sets the "ChkNumRange" element
     */
    void setChkNumRange(com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType chkNumRange);
    
    /**
     * Appends and returns a new empty "ChkNumRange" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.cheque.ChkNumRangeType addNewChkNumRange();
    
    /**
     * Unsets the "ChkNumRange" element
     */
    void unsetChkNumRange();
    
    /**
     * Gets the "BeneficiaryName" element
     */
    java.lang.String getBeneficiaryName();
    
    /**
     * Gets (as xml) the "BeneficiaryName" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C40Type xgetBeneficiaryName();
    
    /**
     * True if has "BeneficiaryName" element
     */
    boolean isSetBeneficiaryName();
    
    /**
     * Sets the "BeneficiaryName" element
     */
    void setBeneficiaryName(java.lang.String beneficiaryName);
    
    /**
     * Sets (as xml) the "BeneficiaryName" element
     */
    void xsetBeneficiaryName(com.cibeg.www.esb.common.v6_0.simpletypes.C40Type beneficiaryName);
    
    /**
     * Unsets the "BeneficiaryName" element
     */
    void unsetBeneficiaryName();
    
    /**
     * Gets the "Desc" element
     */
    java.lang.String getDesc();
    
    /**
     * Gets (as xml) the "Desc" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C80Type xgetDesc();
    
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
    void xsetDesc(com.cibeg.www.esb.common.v6_0.simpletypes.C80Type desc);
    
    /**
     * Unsets the "Desc" element
     */
    void unsetDesc();
    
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
     * Gets the "CurAmtFrom" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmtFrom();
    
    /**
     * True if has "CurAmtFrom" element
     */
    boolean isSetCurAmtFrom();
    
    /**
     * Sets the "CurAmtFrom" element
     */
    void setCurAmtFrom(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmtFrom);
    
    /**
     * Appends and returns a new empty "CurAmtFrom" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmtFrom();
    
    /**
     * Unsets the "CurAmtFrom" element
     */
    void unsetCurAmtFrom();
    
    /**
     * Gets the "CurAmtTo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmtTo();
    
    /**
     * True if has "CurAmtTo" element
     */
    boolean isSetCurAmtTo();
    
    /**
     * Sets the "CurAmtTo" element
     */
    void setCurAmtTo(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmtTo);
    
    /**
     * Appends and returns a new empty "CurAmtTo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmtTo();
    
    /**
     * Unsets the "CurAmtTo" element
     */
    void unsetCurAmtTo();
    
    /**
     * Gets the "ChequeType" element
     */
    java.lang.String getChequeType();
    
    /**
     * Gets (as xml) the "ChequeType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetChequeType();
    
    /**
     * True if has "ChequeType" element
     */
    boolean isSetChequeType();
    
    /**
     * Sets the "ChequeType" element
     */
    void setChequeType(java.lang.String chequeType);
    
    /**
     * Sets (as xml) the "ChequeType" element
     */
    void xsetChequeType(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type chequeType);
    
    /**
     * Unsets the "ChequeType" element
     */
    void unsetChequeType();
    
    /**
     * Gets the "PaymentStopType" element
     */
    java.lang.String getPaymentStopType();
    
    /**
     * Gets (as xml) the "PaymentStopType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type xgetPaymentStopType();
    
    /**
     * True if has "PaymentStopType" element
     */
    boolean isSetPaymentStopType();
    
    /**
     * Sets the "PaymentStopType" element
     */
    void setPaymentStopType(java.lang.String paymentStopType);
    
    /**
     * Sets (as xml) the "PaymentStopType" element
     */
    void xsetPaymentStopType(com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type paymentStopType);
    
    /**
     * Unsets the "PaymentStopType" element
     */
    void unsetPaymentStopType();
    
    /**
     * Gets the "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType getCharge();
    
    /**
     * True if has "Charge" element
     */
    boolean isSetCharge();
    
    /**
     * Sets the "Charge" element
     */
    void setCharge(com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType charge);
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ChargeType addNewCharge();
    
    /**
     * Unsets the "Charge" element
     */
    void unsetCharge();
    
    /**
     * Gets the "StopEndInd" element
     */
    boolean getStopEndInd();
    
    /**
     * Gets (as xml) the "StopEndInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetStopEndInd();
    
    /**
     * True if has "StopEndInd" element
     */
    boolean isSetStopEndInd();
    
    /**
     * Sets the "StopEndInd" element
     */
    void setStopEndInd(boolean stopEndInd);
    
    /**
     * Sets (as xml) the "StopEndInd" element
     */
    void xsetStopEndInd(org.apache.xmlbeans.XmlBoolean stopEndInd);
    
    /**
     * Unsets the "StopEndInd" element
     */
    void unsetStopEndInd();
    
    /**
     * Gets the "RaiseActivity" element
     */
    boolean getRaiseActivity();
    
    /**
     * Gets (as xml) the "RaiseActivity" element
     */
    org.apache.xmlbeans.XmlBoolean xgetRaiseActivity();
    
    /**
     * True if has "RaiseActivity" element
     */
    boolean isSetRaiseActivity();
    
    /**
     * Sets the "RaiseActivity" element
     */
    void setRaiseActivity(boolean raiseActivity);
    
    /**
     * Sets (as xml) the "RaiseActivity" element
     */
    void xsetRaiseActivity(org.apache.xmlbeans.XmlBoolean raiseActivity);
    
    /**
     * Unsets the "RaiseActivity" element
     */
    void unsetRaiseActivity();
    
    /**
     * Gets the "StopDt" element
     */
    java.util.Calendar getStopDt();
    
    /**
     * Gets (as xml) the "StopDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetStopDt();
    
    /**
     * True if has "StopDt" element
     */
    boolean isSetStopDt();
    
    /**
     * Sets the "StopDt" element
     */
    void setStopDt(java.util.Calendar stopDt);
    
    /**
     * Sets (as xml) the "StopDt" element
     */
    void xsetStopDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType stopDt);
    
    /**
     * Unsets the "StopDt" element
     */
    void unsetStopDt();
    
    /**
     * Gets the "ApplyDt" element
     */
    java.util.Calendar getApplyDt();
    
    /**
     * Gets (as xml) the "ApplyDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetApplyDt();
    
    /**
     * True if has "ApplyDt" element
     */
    boolean isSetApplyDt();
    
    /**
     * Sets the "ApplyDt" element
     */
    void setApplyDt(java.util.Calendar applyDt);
    
    /**
     * Sets (as xml) the "ApplyDt" element
     */
    void xsetApplyDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType applyDt);
    
    /**
     * Unsets the "ApplyDt" element
     */
    void unsetApplyDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cheque.StopChkInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
