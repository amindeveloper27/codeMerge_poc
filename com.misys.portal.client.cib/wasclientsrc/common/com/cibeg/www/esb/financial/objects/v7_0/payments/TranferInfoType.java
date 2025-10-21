/*
 * XML Type:  TranferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.payments;


/**
 * An XML TranferInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/payments).
 *
 * This is a complex type.
 */
public interface TranferInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TranferInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("tranferinfotypecd6ftype");
    
    /**
     * Gets the "ToAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType getToAcctRef();
    
    /**
     * Sets the "ToAcctRef" element
     */
    void setToAcctRef(com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType toAcctRef);
    
    /**
     * Appends and returns a new empty "ToAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType addNewToAcctRef();
    
    /**
     * Gets the "FromAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType getFromAcctRef();
    
    /**
     * Sets the "FromAcctRef" element
     */
    void setFromAcctRef(com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType fromAcctRef);
    
    /**
     * Appends and returns a new empty "FromAcctRef" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.account.AccountRefType addNewFromAcctRef();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Gets the "AmtType" element
     */
    java.lang.String getAmtType();
    
    /**
     * Gets (as xml) the "AmtType" element
     */
    org.apache.xmlbeans.XmlString xgetAmtType();
    
    /**
     * True if has "AmtType" element
     */
    boolean isSetAmtType();
    
    /**
     * Sets the "AmtType" element
     */
    void setAmtType(java.lang.String amtType);
    
    /**
     * Sets (as xml) the "AmtType" element
     */
    void xsetAmtType(org.apache.xmlbeans.XmlString amtType);
    
    /**
     * Unsets the "AmtType" element
     */
    void unsetAmtType();
    
    /**
     * Gets the "PostedDt" element
     */
    java.util.Calendar getPostedDt();
    
    /**
     * Gets (as xml) the "PostedDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetPostedDt();
    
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
    void xsetPostedDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType postedDt);
    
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
     * Gets the "Branch" element
     */
    java.lang.String getBranch();
    
    /**
     * Gets (as xml) the "Branch" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetBranch();
    
    /**
     * True if has "Branch" element
     */
    boolean isSetBranch();
    
    /**
     * Sets the "Branch" element
     */
    void setBranch(java.lang.String branch);
    
    /**
     * Sets (as xml) the "Branch" element
     */
    void xsetBranch(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type branch);
    
    /**
     * Unsets the "Branch" element
     */
    void unsetBranch();
    
    /**
     * Gets the "PmtInstruction" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType getPmtInstruction();
    
    /**
     * True if has "PmtInstruction" element
     */
    boolean isSetPmtInstruction();
    
    /**
     * Sets the "PmtInstruction" element
     */
    void setPmtInstruction(com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType pmtInstruction);
    
    /**
     * Appends and returns a new empty "PmtInstruction" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.PmtInstructionType addNewPmtInstruction();
    
    /**
     * Unsets the "PmtInstruction" element
     */
    void unsetPmtInstruction();
    
    /**
     * Gets the "ProfitCenter" element
     */
    java.lang.String getProfitCenter();
    
    /**
     * Gets (as xml) the "ProfitCenter" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type xgetProfitCenter();
    
    /**
     * True if has "ProfitCenter" element
     */
    boolean isSetProfitCenter();
    
    /**
     * Sets the "ProfitCenter" element
     */
    void setProfitCenter(java.lang.String profitCenter);
    
    /**
     * Sets (as xml) the "ProfitCenter" element
     */
    void xsetProfitCenter(com.cibeg.www.esb.common.v7_0.simpletypes.NC255Type profitCenter);
    
    /**
     * Unsets the "ProfitCenter" element
     */
    void unsetProfitCenter();
    
    /**
     * Gets the "Category" element
     */
    java.lang.String getCategory();
    
    /**
     * Gets (as xml) the "Category" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetCategory();
    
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
    void xsetCategory(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type category);
    
    /**
     * Unsets the "Category" element
     */
    void unsetCategory();
    
    /**
     * Gets the "UTIL" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType getUTIL();
    
    /**
     * True if has "UTIL" element
     */
    boolean isSetUTIL();
    
    /**
     * Sets the "UTIL" element
     */
    void setUTIL(com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType util);
    
    /**
     * Appends and returns a new empty "UTIL" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.UTILType addNewUTIL();
    
    /**
     * Unsets the "UTIL" element
     */
    void unsetUTIL();
    
    /**
     * Gets the "BillRef" element
     */
    java.lang.String getBillRef();
    
    /**
     * Gets (as xml) the "BillRef" element
     */
    org.apache.xmlbeans.XmlString xgetBillRef();
    
    /**
     * True if has "BillRef" element
     */
    boolean isSetBillRef();
    
    /**
     * Sets the "BillRef" element
     */
    void setBillRef(java.lang.String billRef);
    
    /**
     * Sets (as xml) the "BillRef" element
     */
    void xsetBillRef(org.apache.xmlbeans.XmlString billRef);
    
    /**
     * Unsets the "BillRef" element
     */
    void unsetBillRef();
    
    /**
     * Gets the "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType getCharge();
    
    /**
     * True if has "Charge" element
     */
    boolean isSetCharge();
    
    /**
     * Sets the "Charge" element
     */
    void setCharge(com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType charge);
    
    /**
     * Appends and returns a new empty "Charge" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ChargeType addNewCharge();
    
    /**
     * Unsets the "Charge" element
     */
    void unsetCharge();
    
    /**
     * Gets the "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType getControls();
    
    /**
     * True if has "Controls" element
     */
    boolean isSetControls();
    
    /**
     * Sets the "Controls" element
     */
    void setControls(com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType controls);
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.ControlsType addNewControls();
    
    /**
     * Unsets the "Controls" element
     */
    void unsetControls();
    
    /**
     * Gets the "CustomerRate" element
     */
    java.lang.String getCustomerRate();
    
    /**
     * Gets (as xml) the "CustomerRate" element
     */
    org.apache.xmlbeans.XmlString xgetCustomerRate();
    
    /**
     * True if has "CustomerRate" element
     */
    boolean isSetCustomerRate();
    
    /**
     * Sets the "CustomerRate" element
     */
    void setCustomerRate(java.lang.String customerRate);
    
    /**
     * Sets (as xml) the "CustomerRate" element
     */
    void xsetCustomerRate(org.apache.xmlbeans.XmlString customerRate);
    
    /**
     * Unsets the "CustomerRate" element
     */
    void unsetCustomerRate();
    
    /**
     * Gets the "CBEDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails getCBEDetails();
    
    /**
     * True if has "CBEDetails" element
     */
    boolean isSetCBEDetails();
    
    /**
     * Sets the "CBEDetails" element
     */
    void setCBEDetails(com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails cbeDetails);
    
    /**
     * Appends and returns a new empty "CBEDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails addNewCBEDetails();
    
    /**
     * Unsets the "CBEDetails" element
     */
    void unsetCBEDetails();
    
    /**
     * An XML CBEDetails(@).
     *
     * This is a complex type.
     */
    public interface CBEDetails extends org.apache.xmlbeans.XmlObject
    {
        public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
            org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CBEDetails.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("cbedetails0847elemtype");
        
        /**
         * Gets the "OldCode" element
         */
        java.lang.String getOldCode();
        
        /**
         * Gets (as xml) the "OldCode" element
         */
        org.apache.xmlbeans.XmlString xgetOldCode();
        
        /**
         * True if has "OldCode" element
         */
        boolean isSetOldCode();
        
        /**
         * Sets the "OldCode" element
         */
        void setOldCode(java.lang.String oldCode);
        
        /**
         * Sets (as xml) the "OldCode" element
         */
        void xsetOldCode(org.apache.xmlbeans.XmlString oldCode);
        
        /**
         * Unsets the "OldCode" element
         */
        void unsetOldCode();
        
        /**
         * Gets the "NewCode" element
         */
        java.lang.String getNewCode();
        
        /**
         * Gets (as xml) the "NewCode" element
         */
        org.apache.xmlbeans.XmlString xgetNewCode();
        
        /**
         * True if has "NewCode" element
         */
        boolean isSetNewCode();
        
        /**
         * Sets the "NewCode" element
         */
        void setNewCode(java.lang.String newCode);
        
        /**
         * Sets (as xml) the "NewCode" element
         */
        void xsetNewCode(org.apache.xmlbeans.XmlString newCode);
        
        /**
         * Unsets the "NewCode" element
         */
        void unsetNewCode();
        
        /**
         * Gets the "SellCode" element
         */
        java.lang.String getSellCode();
        
        /**
         * Gets (as xml) the "SellCode" element
         */
        org.apache.xmlbeans.XmlString xgetSellCode();
        
        /**
         * True if has "SellCode" element
         */
        boolean isSetSellCode();
        
        /**
         * Sets the "SellCode" element
         */
        void setSellCode(java.lang.String sellCode);
        
        /**
         * Sets (as xml) the "SellCode" element
         */
        void xsetSellCode(org.apache.xmlbeans.XmlString sellCode);
        
        /**
         * Unsets the "SellCode" element
         */
        void unsetSellCode();
        
        /**
         * Gets the "Description" element
         */
        java.lang.String getDescription();
        
        /**
         * Gets (as xml) the "Description" element
         */
        org.apache.xmlbeans.XmlString xgetDescription();
        
        /**
         * True if has "Description" element
         */
        boolean isSetDescription();
        
        /**
         * Sets the "Description" element
         */
        void setDescription(java.lang.String description);
        
        /**
         * Sets (as xml) the "Description" element
         */
        void xsetDescription(org.apache.xmlbeans.XmlString description);
        
        /**
         * Unsets the "Description" element
         */
        void unsetDescription();
        
        /**
         * A factory class with static methods for creating instances
         * of this type.
         */
        
        public static final class Factory
        {
            public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails newInstance() {
              return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
            
            public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails newInstance(org.apache.xmlbeans.XmlOptions options) {
              return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType.CBEDetails) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
            
            private Factory() { } // No instance of this class allowed
        }
    }
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.payments.TranferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
