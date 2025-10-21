/*
 * XML Type:  PastDuePmtDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments;


/**
 * An XML PastDuePmtDataType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public interface PastDuePmtDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PastDuePmtDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("pastduepmtdatatype4d76type");
    
    /**
     * Gets the "FromAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType getFromAcctRef();
    
    /**
     * Sets the "FromAcctRef" element
     */
    void setFromAcctRef(com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType fromAcctRef);
    
    /**
     * Appends and returns a new empty "FromAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.account.AccountRefType addNewFromAcctRef();
    
    /**
     * Gets array of all "Payment" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType[] getPaymentArray();
    
    /**
     * Gets ith "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType getPaymentArray(int i);
    
    /**
     * Returns number of "Payment" element
     */
    int sizeOfPaymentArray();
    
    /**
     * Sets array of all "Payment" element
     */
    void setPaymentArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType[] paymentArray);
    
    /**
     * Sets ith "Payment" element
     */
    void setPaymentArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType payment);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType insertNewPayment(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.PastDuePaymentType addNewPayment();
    
    /**
     * Removes the ith "Payment" element
     */
    void removePayment(int i);
    
    /**
     * Gets the "TotalOverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getTotalOverDueAmt();
    
    /**
     * True if has "TotalOverDueAmt" element
     */
    boolean isSetTotalOverDueAmt();
    
    /**
     * Sets the "TotalOverDueAmt" element
     */
    void setTotalOverDueAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType totalOverDueAmt);
    
    /**
     * Appends and returns a new empty "TotalOverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewTotalOverDueAmt();
    
    /**
     * Unsets the "TotalOverDueAmt" element
     */
    void unsetTotalOverDueAmt();
    
    /**
     * Gets the "TotalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getTotalAmt();
    
    /**
     * Sets the "TotalAmt" element
     */
    void setTotalAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType totalAmt);
    
    /**
     * Appends and returns a new empty "TotalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewTotalAmt();
    
    /**
     * Gets the "PostedDt" element
     */
    java.util.Calendar getPostedDt();
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetPostedDt();
    
    /**
     * True if has "PostedDt" element
     */
    boolean isSetPostedDt();
    
    /**
     * Sets the "PostedDt" element
     */
    void setPostedDt(java.util.Calendar postedDt);
    
    /**
     * Sets (as xml) the "PostedDt" element
     */
    void xsetPostedDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType postedDt);
    
    /**
     * Unsets the "PostedDt" element
     */
    void unsetPostedDt();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetDueDt();
    
    /**
     * Sets the "DueDt" element
     */
    void setDueDt(java.util.Calendar dueDt);
    
    /**
     * Sets (as xml) the "DueDt" element
     */
    void xsetDueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType dueDt);
    
    /**
     * Gets the "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeType getCharge();
    
    /**
     * True if has "Charge" element
     */
    boolean isSetCharge();
    
    /**
     * Sets the "Charge" element
     */
    void setCharge(com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeType charge);
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.ChargeType addNewCharge();
    
    /**
     * Unsets the "Charge" element
     */
    void unsetCharge();
    
    /**
     * Gets the "ClearPenaltyInd" element
     */
    boolean getClearPenaltyInd();
    
    /**
     * Gets (as xml) the "ClearPenaltyInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetClearPenaltyInd();
    
    /**
     * True if has "ClearPenaltyInd" element
     */
    boolean isSetClearPenaltyInd();
    
    /**
     * Sets the "ClearPenaltyInd" element
     */
    void setClearPenaltyInd(boolean clearPenaltyInd);
    
    /**
     * Sets (as xml) the "ClearPenaltyInd" element
     */
    void xsetClearPenaltyInd(org.apache.xmlbeans.XmlBoolean clearPenaltyInd);
    
    /**
     * Unsets the "ClearPenaltyInd" element
     */
    void unsetClearPenaltyInd();
    
    /**
     * Gets the "ClearPenaltySprintInd" element
     */
    boolean getClearPenaltySprintInd();
    
    /**
     * Gets (as xml) the "ClearPenaltySprintInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetClearPenaltySprintInd();
    
    /**
     * True if has "ClearPenaltySprintInd" element
     */
    boolean isSetClearPenaltySprintInd();
    
    /**
     * Sets the "ClearPenaltySprintInd" element
     */
    void setClearPenaltySprintInd(boolean clearPenaltySprintInd);
    
    /**
     * Sets (as xml) the "ClearPenaltySprintInd" element
     */
    void xsetClearPenaltySprintInd(org.apache.xmlbeans.XmlBoolean clearPenaltySprintInd);
    
    /**
     * Unsets the "ClearPenaltySprintInd" element
     */
    void unsetClearPenaltySprintInd();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
