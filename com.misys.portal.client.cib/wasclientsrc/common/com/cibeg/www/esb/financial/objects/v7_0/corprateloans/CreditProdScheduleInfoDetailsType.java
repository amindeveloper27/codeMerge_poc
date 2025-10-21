/*
 * XML Type:  CreditProdScheduleInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.corprateloans;


/**
 * An XML CreditProdScheduleInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v7.0/corprateloans).
 *
 * This is a complex type.
 */
public interface CreditProdScheduleInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CreditProdScheduleInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("creditprodscheduleinfodetailstype52eetype");
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetPartyIdent();
    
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
    void xsetPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "ProductIdent" element
     */
    java.lang.String getProductIdent();
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetProductIdent();
    
    /**
     * True if has "ProductIdent" element
     */
    boolean isSetProductIdent();
    
    /**
     * Sets the "ProductIdent" element
     */
    void setProductIdent(java.lang.String productIdent);
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    void xsetProductIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type productIdent);
    
    /**
     * Unsets the "ProductIdent" element
     */
    void unsetProductIdent();
    
    /**
     * Gets the "MaturityDt" element
     */
    java.util.Calendar getMaturityDt();
    
    /**
     * Gets (as xml) the "MaturityDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetMaturityDt();
    
    /**
     * True if has "MaturityDt" element
     */
    boolean isSetMaturityDt();
    
    /**
     * Sets the "MaturityDt" element
     */
    void setMaturityDt(java.util.Calendar maturityDt);
    
    /**
     * Sets (as xml) the "MaturityDt" element
     */
    void xsetMaturityDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType maturityDt);
    
    /**
     * Unsets the "MaturityDt" element
     */
    void unsetMaturityDt();
    
    /**
     * Gets the "DueDt" element
     */
    java.util.Calendar getDueDt();
    
    /**
     * Gets (as xml) the "DueDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDueDt();
    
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
    void xsetDueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dueDt);
    
    /**
     * Unsets the "DueDt" element
     */
    void unsetDueDt();
    
    /**
     * Gets the "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType getInterest();
    
    /**
     * True if has "Interest" element
     */
    boolean isSetInterest();
    
    /**
     * Sets the "Interest" element
     */
    void setInterest(com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType interest);
    
    /**
     * Appends and returns a new empty "Interest" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.AccountInterestType addNewInterest();
    
    /**
     * Unsets the "Interest" element
     */
    void unsetInterest();
    
    /**
     * Gets the "LoanType" element
     */
    java.lang.String getLoanType();
    
    /**
     * Gets (as xml) the "LoanType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetLoanType();
    
    /**
     * True if has "LoanType" element
     */
    boolean isSetLoanType();
    
    /**
     * Sets the "LoanType" element
     */
    void setLoanType(java.lang.String loanType);
    
    /**
     * Sets (as xml) the "LoanType" element
     */
    void xsetLoanType(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type loanType);
    
    /**
     * Unsets the "LoanType" element
     */
    void unsetLoanType();
    
    /**
     * Gets the "LoanStatus" element
     */
    java.lang.String getLoanStatus();
    
    /**
     * Gets (as xml) the "LoanStatus" element
     */
    org.apache.xmlbeans.XmlString xgetLoanStatus();
    
    /**
     * True if has "LoanStatus" element
     */
    boolean isSetLoanStatus();
    
    /**
     * Sets the "LoanStatus" element
     */
    void setLoanStatus(java.lang.String loanStatus);
    
    /**
     * Sets (as xml) the "LoanStatus" element
     */
    void xsetLoanStatus(org.apache.xmlbeans.XmlString loanStatus);
    
    /**
     * Unsets the "LoanStatus" element
     */
    void unsetLoanStatus();
    
    /**
     * Gets the "OverDueStatus" element
     */
    java.lang.String getOverDueStatus();
    
    /**
     * Gets (as xml) the "OverDueStatus" element
     */
    org.apache.xmlbeans.XmlString xgetOverDueStatus();
    
    /**
     * True if has "OverDueStatus" element
     */
    boolean isSetOverDueStatus();
    
    /**
     * Sets the "OverDueStatus" element
     */
    void setOverDueStatus(java.lang.String overDueStatus);
    
    /**
     * Sets (as xml) the "OverDueStatus" element
     */
    void xsetOverDueStatus(org.apache.xmlbeans.XmlString overDueStatus);
    
    /**
     * Unsets the "OverDueStatus" element
     */
    void unsetOverDueStatus();
    
    /**
     * Gets array of all "CreditProdBal" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType[] getCreditProdBalArray();
    
    /**
     * Gets ith "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType getCreditProdBalArray(int i);
    
    /**
     * Returns number of "CreditProdBal" element
     */
    int sizeOfCreditProdBalArray();
    
    /**
     * Sets array of all "CreditProdBal" element
     */
    void setCreditProdBalArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType[] creditProdBalArray);
    
    /**
     * Sets ith "CreditProdBal" element
     */
    void setCreditProdBalArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType creditProdBal);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType insertNewCreditProdBal(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CreditProdBal" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CreditProdBalType addNewCreditProdBal();
    
    /**
     * Removes the ith "CreditProdBal" element
     */
    void removeCreditProdBal(int i);
    
    /**
     * Gets the "JointHolderIdent" element
     */
    java.lang.String getJointHolderIdent();
    
    /**
     * Gets (as xml) the "JointHolderIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetJointHolderIdent();
    
    /**
     * True if has "JointHolderIdent" element
     */
    boolean isSetJointHolderIdent();
    
    /**
     * Sets the "JointHolderIdent" element
     */
    void setJointHolderIdent(java.lang.String jointHolderIdent);
    
    /**
     * Sets (as xml) the "JointHolderIdent" element
     */
    void xsetJointHolderIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type jointHolderIdent);
    
    /**
     * Unsets the "JointHolderIdent" element
     */
    void unsetJointHolderIdent();
    
    /**
     * Gets array of all "Instalment" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType[] getInstalmentArray();
    
    /**
     * Gets ith "Instalment" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType getInstalmentArray(int i);
    
    /**
     * Returns number of "Instalment" element
     */
    int sizeOfInstalmentArray();
    
    /**
     * Sets array of all "Instalment" element
     */
    void setInstalmentArray(com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType[] instalmentArray);
    
    /**
     * Sets ith "Instalment" element
     */
    void setInstalmentArray(int i, com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType instalment);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Instalment" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType insertNewInstalment(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Instalment" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.InstalmentType addNewInstalment();
    
    /**
     * Removes the ith "Instalment" element
     */
    void removeInstalment(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.corprateloans.CreditProdScheduleInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
