/*
 * XML Type:  PastDueInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping;


/**
 * An XML PastDueInfoType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public interface PastDueInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PastDueInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s15E6BE27B049C7007FE064DB9C6C5B5E").resolveHandle("pastdueinfotypea233type");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPartyIdent();
    
    /**
     * True if has "PartyIdent" element
     */
    boolean isSetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "PastDueIdent" element
     */
    java.lang.String getPastDueIdent();
    
    /**
     * Gets (as xml) the "PastDueIdent" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetPastDueIdent();
    
    /**
     * True if has "PastDueIdent" element
     */
    boolean isSetPastDueIdent();
    
    /**
     * Sets the "PastDueIdent" element
     */
    void setPastDueIdent(java.lang.String pastDueIdent);
    
    /**
     * Sets (as xml) the "PastDueIdent" element
     */
    void xsetPastDueIdent(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type pastDueIdent);
    
    /**
     * Unsets the "PastDueIdent" element
     */
    void unsetPastDueIdent();
    
    /**
     * Gets the "Currency" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType getCurrency();
    
    /**
     * True if has "Currency" element
     */
    boolean isSetCurrency();
    
    /**
     * Sets the "Currency" element
     */
    void setCurrency(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType currency);
    
    /**
     * Appends and returns a new empty "Currency" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurrencyType addNewCurrency();
    
    /**
     * Unsets the "Currency" element
     */
    void unsetCurrency();
    
    /**
     * Gets the "Category" element
     */
    java.lang.String getCategory();
    
    /**
     * Gets (as xml) the "Category" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type xgetCategory();
    
    /**
     * True if has "Category" element
     */
    boolean isSetCategory();
    
    /**
     * Sets the "Category" element
     */
    void setCategory(java.lang.String category);
    
    /**
     * Sets (as xml) the "Category" element
     */
    void xsetCategory(com.cibeg.www.esb.common.v5_5.simpletypes.NC5Type category);
    
    /**
     * Unsets the "Category" element
     */
    void unsetCategory();
    
    /**
     * Gets the "Status" element
     */
    java.lang.String getStatus();
    
    /**
     * Gets (as xml) the "Status" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetStatus();
    
    /**
     * True if has "Status" element
     */
    boolean isSetStatus();
    
    /**
     * Sets the "Status" element
     */
    void setStatus(java.lang.String status);
    
    /**
     * Sets (as xml) the "Status" element
     */
    void xsetStatus(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type status);
    
    /**
     * Unsets the "Status" element
     */
    void unsetStatus();
    
    /**
     * Gets array of all "TotalOverDueList" elements
     */
    com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType[] getTotalOverDueListArray();
    
    /**
     * Gets ith "TotalOverDueList" element
     */
    com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType getTotalOverDueListArray(int i);
    
    /**
     * Returns number of "TotalOverDueList" element
     */
    int sizeOfTotalOverDueListArray();
    
    /**
     * Sets array of all "TotalOverDueList" element
     */
    void setTotalOverDueListArray(com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType[] totalOverDueListArray);
    
    /**
     * Sets ith "TotalOverDueList" element
     */
    void setTotalOverDueListArray(int i, com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType totalOverDueList);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "TotalOverDueList" element
     */
    com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType insertNewTotalOverDueList(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "TotalOverDueList" element
     */
    com.cibeg.www.esb.financial.services.v5_5.positionkeeping.OverDuePaymentType addNewTotalOverDueList();
    
    /**
     * Removes the ith "TotalOverDueList" element
     */
    void removeTotalOverDueList(int i);
    
    /**
     * Gets array of all "Payment" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] getPaymentArray();
    
    /**
     * Gets ith "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType getPaymentArray(int i);
    
    /**
     * Returns number of "Payment" element
     */
    int sizeOfPaymentArray();
    
    /**
     * Sets array of all "Payment" element
     */
    void setPaymentArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] paymentArray);
    
    /**
     * Sets ith "Payment" element
     */
    void setPaymentArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType payment);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType insertNewPayment(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType addNewPayment();
    
    /**
     * Removes the ith "Payment" element
     */
    void removePayment(int i);
    
    /**
     * Gets the "PenaltyRate" element
     */
    java.math.BigDecimal getPenaltyRate();
    
    /**
     * Gets (as xml) the "PenaltyRate" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type xgetPenaltyRate();
    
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
    void xsetPenaltyRate(com.cibeg.www.esb.common.v5_5.simpletypes.ND186Type penaltyRate);
    
    /**
     * Unsets the "PenaltyRate" element
     */
    void unsetPenaltyRate();
    
    /**
     * Gets the "RepayAcct" element
     */
    java.lang.String getRepayAcct();
    
    /**
     * Gets (as xml) the "RepayAcct" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType xgetRepayAcct();
    
    /**
     * True if has "RepayAcct" element
     */
    boolean isSetRepayAcct();
    
    /**
     * Sets the "RepayAcct" element
     */
    void setRepayAcct(java.lang.String repayAcct);
    
    /**
     * Sets (as xml) the "RepayAcct" element
     */
    void xsetRepayAcct(com.cibeg.www.esb.financial.objects.v5_5.commontypes.AcctNumType repayAcct);
    
    /**
     * Unsets the "RepayAcct" element
     */
    void unsetRepayAcct();
    
    /**
     * Gets the "LimitAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getLimitAmt();
    
    /**
     * True if has "LimitAmt" element
     */
    boolean isSetLimitAmt();
    
    /**
     * Sets the "LimitAmt" element
     */
    void setLimitAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType limitAmt);
    
    /**
     * Appends and returns a new empty "LimitAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewLimitAmt();
    
    /**
     * Unsets the "LimitAmt" element
     */
    void unsetLimitAmt();
    
    /**
     * Gets the "FinDueDt" element
     */
    java.util.Calendar getFinDueDt();
    
    /**
     * Gets (as xml) the "FinDueDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetFinDueDt();
    
    /**
     * True if has "FinDueDt" element
     */
    boolean isSetFinDueDt();
    
    /**
     * Sets the "FinDueDt" element
     */
    void setFinDueDt(java.util.Calendar finDueDt);
    
    /**
     * Sets (as xml) the "FinDueDt" element
     */
    void xsetFinDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType finDueDt);
    
    /**
     * Unsets the "FinDueDt" element
     */
    void unsetFinDueDt();
    
    /**
     * Gets the "RepayAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getRepayAmt();
    
    /**
     * True if has "RepayAmt" element
     */
    boolean isSetRepayAmt();
    
    /**
     * Sets the "RepayAmt" element
     */
    void setRepayAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType repayAmt);
    
    /**
     * Appends and returns a new empty "RepayAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewRepayAmt();
    
    /**
     * Unsets the "RepayAmt" element
     */
    void unsetRepayAmt();
    
    /**
     * Gets the "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOverDueAmt();
    
    /**
     * True if has "OverDueAmt" element
     */
    boolean isSetOverDueAmt();
    
    /**
     * Sets the "OverDueAmt" element
     */
    void setOverDueAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType overDueAmt);
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOverDueAmt();
    
    /**
     * Unsets the "OverDueAmt" element
     */
    void unsetOverDueAmt();
    
    /**
     * Gets the "OverDueTax" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOverDueTax();
    
    /**
     * True if has "OverDueTax" element
     */
    boolean isSetOverDueTax();
    
    /**
     * Sets the "OverDueTax" element
     */
    void setOverDueTax(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType overDueTax);
    
    /**
     * Appends and returns a new empty "OverDueTax" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOverDueTax();
    
    /**
     * Unsets the "OverDueTax" element
     */
    void unsetOverDueTax();
    
    /**
     * Gets the "StartDt" element
     */
    java.util.Calendar getStartDt();
    
    /**
     * Gets (as xml) the "StartDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetStartDt();
    
    /**
     * True if has "StartDt" element
     */
    boolean isSetStartDt();
    
    /**
     * Sets the "StartDt" element
     */
    void setStartDt(java.util.Calendar startDt);
    
    /**
     * Sets (as xml) the "StartDt" element
     */
    void xsetStartDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType startDt);
    
    /**
     * Unsets the "StartDt" element
     */
    void unsetStartDt();
    
    /**
     * Gets the "OrgLimitRef" element
     */
    java.lang.String getOrgLimitRef();
    
    /**
     * Gets (as xml) the "OrgLimitRef" element
     */
    org.apache.xmlbeans.XmlString xgetOrgLimitRef();
    
    /**
     * True if has "OrgLimitRef" element
     */
    boolean isSetOrgLimitRef();
    
    /**
     * Sets the "OrgLimitRef" element
     */
    void setOrgLimitRef(java.lang.String orgLimitRef);
    
    /**
     * Sets (as xml) the "OrgLimitRef" element
     */
    void xsetOrgLimitRef(org.apache.xmlbeans.XmlString orgLimitRef);
    
    /**
     * Unsets the "OrgLimitRef" element
     */
    void unsetOrgLimitRef();
    
    /**
     * Gets the "LimitRef" element
     */
    java.lang.String getLimitRef();
    
    /**
     * Gets (as xml) the "LimitRef" element
     */
    org.apache.xmlbeans.XmlString xgetLimitRef();
    
    /**
     * True if has "LimitRef" element
     */
    boolean isSetLimitRef();
    
    /**
     * Sets the "LimitRef" element
     */
    void setLimitRef(java.lang.String limitRef);
    
    /**
     * Sets (as xml) the "LimitRef" element
     */
    void xsetLimitRef(org.apache.xmlbeans.XmlString limitRef);
    
    /**
     * Unsets the "LimitRef" element
     */
    void unsetLimitRef();
    
    /**
     * Gets the "LoanSubtype" element
     */
    java.lang.String getLoanSubtype();
    
    /**
     * Gets (as xml) the "LoanSubtype" element
     */
    org.apache.xmlbeans.XmlString xgetLoanSubtype();
    
    /**
     * True if has "LoanSubtype" element
     */
    boolean isSetLoanSubtype();
    
    /**
     * Sets the "LoanSubtype" element
     */
    void setLoanSubtype(java.lang.String loanSubtype);
    
    /**
     * Sets (as xml) the "LoanSubtype" element
     */
    void xsetLoanSubtype(org.apache.xmlbeans.XmlString loanSubtype);
    
    /**
     * Unsets the "LoanSubtype" element
     */
    void unsetLoanSubtype();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.PastDueInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
