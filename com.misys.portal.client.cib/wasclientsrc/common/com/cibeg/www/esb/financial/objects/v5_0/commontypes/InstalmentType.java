/*
 * XML Type:  InstalmentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.commontypes;


/**
 * An XML InstalmentType(@http://www.cibeg.com/esb/financial/objects/v5.0/commontypes).
 *
 * This is a complex type.
 */
public interface InstalmentType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InstalmentType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("instalmenttype1955type");
    
    /**
     * Gets the "NumberOfInstalment" element
     */
    java.math.BigInteger getNumberOfInstalment();
    
    /**
     * Gets (as xml) the "NumberOfInstalment" element
     */
    org.apache.xmlbeans.XmlInteger xgetNumberOfInstalment();
    
    /**
     * True if has "NumberOfInstalment" element
     */
    boolean isSetNumberOfInstalment();
    
    /**
     * Sets the "NumberOfInstalment" element
     */
    void setNumberOfInstalment(java.math.BigInteger numberOfInstalment);
    
    /**
     * Sets (as xml) the "NumberOfInstalment" element
     */
    void xsetNumberOfInstalment(org.apache.xmlbeans.XmlInteger numberOfInstalment);
    
    /**
     * Unsets the "NumberOfInstalment" element
     */
    void unsetNumberOfInstalment();
    
    /**
     * Gets the "Freq" element
     */
    java.lang.String getFreq();
    
    /**
     * Gets (as xml) the "Freq" element
     */
    com.cibeg.www.esb.common.v5_0.enums.FreqOpenEnumType xgetFreq();
    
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
    void xsetFreq(com.cibeg.www.esb.common.v5_0.enums.FreqOpenEnumType freq);
    
    /**
     * Unsets the "Freq" element
     */
    void unsetFreq();
    
    /**
     * Gets the "StartDt" element
     */
    java.util.Calendar getStartDt();
    
    /**
     * Gets (as xml) the "StartDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetStartDt();
    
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
    void xsetStartDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType startDt);
    
    /**
     * Unsets the "StartDt" element
     */
    void unsetStartDt();
    
    /**
     * Gets the "EndDt" element
     */
    java.util.Calendar getEndDt();
    
    /**
     * Gets (as xml) the "EndDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetEndDt();
    
    /**
     * True if has "EndDt" element
     */
    boolean isSetEndDt();
    
    /**
     * Sets the "EndDt" element
     */
    void setEndDt(java.util.Calendar endDt);
    
    /**
     * Sets (as xml) the "EndDt" element
     */
    void xsetEndDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType endDt);
    
    /**
     * Unsets the "EndDt" element
     */
    void unsetEndDt();
    
    /**
     * Gets the "CalculateInstalmentInd" element
     */
    boolean getCalculateInstalmentInd();
    
    /**
     * Gets (as xml) the "CalculateInstalmentInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCalculateInstalmentInd();
    
    /**
     * True if has "CalculateInstalmentInd" element
     */
    boolean isSetCalculateInstalmentInd();
    
    /**
     * Sets the "CalculateInstalmentInd" element
     */
    void setCalculateInstalmentInd(boolean calculateInstalmentInd);
    
    /**
     * Sets (as xml) the "CalculateInstalmentInd" element
     */
    void xsetCalculateInstalmentInd(org.apache.xmlbeans.XmlBoolean calculateInstalmentInd);
    
    /**
     * Unsets the "CalculateInstalmentInd" element
     */
    void unsetCalculateInstalmentInd();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetDueDt();
    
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
    void xsetDueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * Gets the "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getOverDueAmt();
    
    /**
     * True if has "OverDueAmt" element
     */
    boolean isSetOverDueAmt();
    
    /**
     * Sets the "OverDueAmt" element
     */
    void setOverDueAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType overDueAmt);
    
    /**
     * Appends and returns a new empty "OverDueAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewOverDueAmt();
    
    /**
     * Unsets the "OverDueAmt" element
     */
    void unsetOverDueAmt();
    
    /**
     * Gets the "TotalPmtAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getTotalPmtAmt();
    
    /**
     * True if has "TotalPmtAmt" element
     */
    boolean isSetTotalPmtAmt();
    
    /**
     * Sets the "TotalPmtAmt" element
     */
    void setTotalPmtAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType totalPmtAmt);
    
    /**
     * Appends and returns a new empty "TotalPmtAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewTotalPmtAmt();
    
    /**
     * Unsets the "TotalPmtAmt" element
     */
    void unsetTotalPmtAmt();
    
    /**
     * Gets the "PrincipalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getPrincipalAmt();
    
    /**
     * True if has "PrincipalAmt" element
     */
    boolean isSetPrincipalAmt();
    
    /**
     * Sets the "PrincipalAmt" element
     */
    void setPrincipalAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType principalAmt);
    
    /**
     * Appends and returns a new empty "PrincipalAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewPrincipalAmt();
    
    /**
     * Unsets the "PrincipalAmt" element
     */
    void unsetPrincipalAmt();
    
    /**
     * Gets the "InterestAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getInterestAmt();
    
    /**
     * True if has "InterestAmt" element
     */
    boolean isSetInterestAmt();
    
    /**
     * Sets the "InterestAmt" element
     */
    void setInterestAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType interestAmt);
    
    /**
     * Appends and returns a new empty "InterestAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewInterestAmt();
    
    /**
     * Unsets the "InterestAmt" element
     */
    void unsetInterestAmt();
    
    /**
     * Gets the "FeesAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType getFeesAmt();
    
    /**
     * True if has "FeesAmt" element
     */
    boolean isSetFeesAmt();
    
    /**
     * Sets the "FeesAmt" element
     */
    void setFeesAmt(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType feesAmt);
    
    /**
     * Appends and returns a new empty "FeesAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurAmtType addNewFeesAmt();
    
    /**
     * Unsets the "FeesAmt" element
     */
    void unsetFeesAmt();
    
    /**
     * Gets array of all "CreditProdBal" elements
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CreditProdBalType[] getCreditProdBalArray();
    
    /**
     * Gets ith "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CreditProdBalType getCreditProdBalArray(int i);
    
    /**
     * Returns number of "CreditProdBal" element
     */
    int sizeOfCreditProdBalArray();
    
    /**
     * Sets array of all "CreditProdBal" element
     */
    void setCreditProdBalArray(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CreditProdBalType[] creditProdBalArray);
    
    /**
     * Sets ith "CreditProdBal" element
     */
    void setCreditProdBalArray(int i, com.cibeg.www.esb.financial.objects.v5_0.commontypes.CreditProdBalType creditProdBal);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CreditProdBalType insertNewCreditProdBal(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CreditProdBalType addNewCreditProdBal();
    
    /**
     * Removes the ith "CreditProdBal" element
     */
    void removeCreditProdBal(int i);
    
    /**
     * Gets the "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType getInterest();
    
    /**
     * True if has "Interest" element
     */
    boolean isSetInterest();
    
    /**
     * Sets the "Interest" element
     */
    void setInterest(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType interest);
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AccountInterestType addNewInterest();
    
    /**
     * Unsets the "Interest" element
     */
    void unsetInterest();
    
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
     * Gets the "Commission" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CommissionType getCommission();
    
    /**
     * True if has "Commission" element
     */
    boolean isSetCommission();
    
    /**
     * Sets the "Commission" element
     */
    void setCommission(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CommissionType commission);
    
    /**
     * Appends and returns a new empty "Commission" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CommissionType addNewCommission();
    
    /**
     * Unsets the "Commission" element
     */
    void unsetCommission();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.commontypes.InstalmentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
