/*
 * XML Type:  PmtInstructionType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments;


/**
 * An XML PmtInstructionType(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public interface PmtInstructionType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PmtInstructionType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s5EA23382FB7455A704FEE7A54B3FCE66").resolveHandle("pmtinstructiontype9dfetype");
    
    /**
     * Gets the "PmtMethod" element
     */
    java.lang.String getPmtMethod();
    
    /**
     * Gets (as xml) the "PmtMethod" element
     */
    com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType xgetPmtMethod();
    
    /**
     * True if has "PmtMethod" element
     */
    boolean isSetPmtMethod();
    
    /**
     * Sets the "PmtMethod" element
     */
    void setPmtMethod(java.lang.String pmtMethod);
    
    /**
     * Sets (as xml) the "PmtMethod" element
     */
    void xsetPmtMethod(com.cibeg.www.esb.common.v5_0.enums.PmtMethodEnumOpenType pmtMethod);
    
    /**
     * Unsets the "PmtMethod" element
     */
    void unsetPmtMethod();
    
    /**
     * Gets the "IntermediaryBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType getIntermediaryBank();
    
    /**
     * True if has "IntermediaryBank" element
     */
    boolean isSetIntermediaryBank();
    
    /**
     * Sets the "IntermediaryBank" element
     */
    void setIntermediaryBank(com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType intermediaryBank);
    
    /**
     * Appends and returns a new empty "IntermediaryBank" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.remittances.IntermediaryBankType addNewIntermediaryBank();
    
    /**
     * Unsets the "IntermediaryBank" element
     */
    void unsetIntermediaryBank();
    
    /**
     * Gets the "OrderingCustomerBank" element
     */
    java.lang.String getOrderingCustomerBank();
    
    /**
     * Gets (as xml) the "OrderingCustomerBank" element
     */
    org.apache.xmlbeans.XmlString xgetOrderingCustomerBank();
    
    /**
     * True if has "OrderingCustomerBank" element
     */
    boolean isSetOrderingCustomerBank();
    
    /**
     * Sets the "OrderingCustomerBank" element
     */
    void setOrderingCustomerBank(java.lang.String orderingCustomerBank);
    
    /**
     * Sets (as xml) the "OrderingCustomerBank" element
     */
    void xsetOrderingCustomerBank(org.apache.xmlbeans.XmlString orderingCustomerBank);
    
    /**
     * Unsets the "OrderingCustomerBank" element
     */
    void unsetOrderingCustomerBank();
    
    /**
     * Gets the "OrderingCustomerAcctNum" element
     */
    java.lang.String getOrderingCustomerAcctNum();
    
    /**
     * Gets (as xml) the "OrderingCustomerAcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType xgetOrderingCustomerAcctNum();
    
    /**
     * True if has "OrderingCustomerAcctNum" element
     */
    boolean isSetOrderingCustomerAcctNum();
    
    /**
     * Sets the "OrderingCustomerAcctNum" element
     */
    void setOrderingCustomerAcctNum(java.lang.String orderingCustomerAcctNum);
    
    /**
     * Sets (as xml) the "OrderingCustomerAcctNum" element
     */
    void xsetOrderingCustomerAcctNum(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AcctNumType orderingCustomerAcctNum);
    
    /**
     * Unsets the "OrderingCustomerAcctNum" element
     */
    void unsetOrderingCustomerAcctNum();
    
    /**
     * Gets the "PmtDetails" element
     */
    java.lang.String getPmtDetails();
    
    /**
     * Gets (as xml) the "PmtDetails" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetPmtDetails();
    
    /**
     * True if has "PmtDetails" element
     */
    boolean isSetPmtDetails();
    
    /**
     * Sets the "PmtDetails" element
     */
    void setPmtDetails(java.lang.String pmtDetails);
    
    /**
     * Sets (as xml) the "PmtDetails" element
     */
    void xsetPmtDetails(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type pmtDetails);
    
    /**
     * Unsets the "PmtDetails" element
     */
    void unsetPmtDetails();
    
    /**
     * Gets the "BankToBankOutInstruction" element
     */
    java.lang.String getBankToBankOutInstruction();
    
    /**
     * Gets (as xml) the "BankToBankOutInstruction" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetBankToBankOutInstruction();
    
    /**
     * True if has "BankToBankOutInstruction" element
     */
    boolean isSetBankToBankOutInstruction();
    
    /**
     * Sets the "BankToBankOutInstruction" element
     */
    void setBankToBankOutInstruction(java.lang.String bankToBankOutInstruction);
    
    /**
     * Sets (as xml) the "BankToBankOutInstruction" element
     */
    void xsetBankToBankOutInstruction(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type bankToBankOutInstruction);
    
    /**
     * Unsets the "BankToBankOutInstruction" element
     */
    void unsetBankToBankOutInstruction();
    
    /**
     * Gets the "CreditAcctNum" element
     */
    java.lang.String getCreditAcctNum();
    
    /**
     * Gets (as xml) the "CreditAcctNum" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetCreditAcctNum();
    
    /**
     * True if has "CreditAcctNum" element
     */
    boolean isSetCreditAcctNum();
    
    /**
     * Sets the "CreditAcctNum" element
     */
    void setCreditAcctNum(java.lang.String creditAcctNum);
    
    /**
     * Sets (as xml) the "CreditAcctNum" element
     */
    void xsetCreditAcctNum(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type creditAcctNum);
    
    /**
     * Unsets the "CreditAcctNum" element
     */
    void unsetCreditAcctNum();
    
    /**
     * Gets the "CustomerSpread" element
     */
    java.lang.String getCustomerSpread();
    
    /**
     * Gets (as xml) the "CustomerSpread" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetCustomerSpread();
    
    /**
     * True if has "CustomerSpread" element
     */
    boolean isSetCustomerSpread();
    
    /**
     * Sets the "CustomerSpread" element
     */
    void setCustomerSpread(java.lang.String customerSpread);
    
    /**
     * Sets (as xml) the "CustomerSpread" element
     */
    void xsetCustomerSpread(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type customerSpread);
    
    /**
     * Unsets the "CustomerSpread" element
     */
    void unsetCustomerSpread();
    
    /**
     * Gets the "FreeMarketCode" element
     */
    java.lang.String getFreeMarketCode();
    
    /**
     * Gets (as xml) the "FreeMarketCode" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetFreeMarketCode();
    
    /**
     * True if has "FreeMarketCode" element
     */
    boolean isSetFreeMarketCode();
    
    /**
     * Sets the "FreeMarketCode" element
     */
    void setFreeMarketCode(java.lang.String freeMarketCode);
    
    /**
     * Sets (as xml) the "FreeMarketCode" element
     */
    void xsetFreeMarketCode(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type freeMarketCode);
    
    /**
     * Unsets the "FreeMarketCode" element
     */
    void unsetFreeMarketCode();
    
    /**
     * Gets the "Remarks" element
     */
    java.lang.String getRemarks();
    
    /**
     * Gets (as xml) the "Remarks" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetRemarks();
    
    /**
     * True if has "Remarks" element
     */
    boolean isSetRemarks();
    
    /**
     * Sets the "Remarks" element
     */
    void setRemarks(java.lang.String remarks);
    
    /**
     * Sets (as xml) the "Remarks" element
     */
    void xsetRemarks(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type remarks);
    
    /**
     * Unsets the "Remarks" element
     */
    void unsetRemarks();
    
    /**
     * Gets the "Memo" element
     */
    java.lang.String getMemo();
    
    /**
     * Gets (as xml) the "Memo" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetMemo();
    
    /**
     * True if has "Memo" element
     */
    boolean isSetMemo();
    
    /**
     * Sets the "Memo" element
     */
    void setMemo(java.lang.String memo);
    
    /**
     * Sets (as xml) the "Memo" element
     */
    void xsetMemo(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type memo);
    
    /**
     * Unsets the "Memo" element
     */
    void unsetMemo();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtInstructionType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
