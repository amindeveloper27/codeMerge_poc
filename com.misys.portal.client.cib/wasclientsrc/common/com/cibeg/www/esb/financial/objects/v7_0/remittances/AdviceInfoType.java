/*
 * XML Type:  AdviceInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.remittances;


/**
 * An XML AdviceInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/remittances).
 *
 * This is a complex type.
 */
public interface AdviceInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AdviceInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("adviceinfotype48f5type");
    
    /**
     * Gets the "Branch" element
     */
    java.lang.String getBranch();
    
    /**
     * Gets (as xml) the "Branch" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.C40Type xgetBranch();
    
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
    void xsetBranch(com.cibeg.www.esb.common.v7_0.simpletypes.C40Type branch);
    
    /**
     * Unsets the "Branch" element
     */
    void unsetBranch();
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetTrnRef();
    
    /**
     * True if has "TrnRef" element
     */
    boolean isSetTrnRef();
    
    /**
     * Sets the "TrnRef" element
     */
    void setTrnRef(java.lang.String trnRef);
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    void xsetTrnRef(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type trnRef);
    
    /**
     * Unsets the "TrnRef" element
     */
    void unsetTrnRef();
    
    /**
     * Gets the "BookDt" element
     */
    java.util.Calendar getBookDt();
    
    /**
     * Gets (as xml) the "BookDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetBookDt();
    
    /**
     * True if has "BookDt" element
     */
    boolean isSetBookDt();
    
    /**
     * Sets the "BookDt" element
     */
    void setBookDt(java.util.Calendar bookDt);
    
    /**
     * Sets (as xml) the "BookDt" element
     */
    void xsetBookDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType bookDt);
    
    /**
     * Unsets the "BookDt" element
     */
    void unsetBookDt();
    
    /**
     * Gets the "ValueDt" element
     */
    java.util.Calendar getValueDt();
    
    /**
     * Gets (as xml) the "ValueDt" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetValueDt();
    
    /**
     * True if has "ValueDt" element
     */
    boolean isSetValueDt();
    
    /**
     * Sets the "ValueDt" element
     */
    void setValueDt(java.util.Calendar valueDt);
    
    /**
     * Sets (as xml) the "ValueDt" element
     */
    void xsetValueDt(com.cibeg.www.esb.common.v7_0.simpletypes.DateType valueDt);
    
    /**
     * Unsets the "ValueDt" element
     */
    void unsetValueDt();
    
    /**
     * Gets the "CustPayee" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.remittances.CustPayeeInfoType getCustPayee();
    
    /**
     * True if has "CustPayee" element
     */
    boolean isSetCustPayee();
    
    /**
     * Sets the "CustPayee" element
     */
    void setCustPayee(com.cibeg.www.esb.financial.objects.v7_0.remittances.CustPayeeInfoType custPayee);
    
    /**
     * Appends and returns a new empty "CustPayee" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.remittances.CustPayeeInfoType addNewCustPayee();
    
    /**
     * Unsets the "CustPayee" element
     */
    void unsetCustPayee();
    
    /**
     * Gets the "FeeChargeAlloc" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.FeeChargeAllocType getFeeChargeAlloc();
    
    /**
     * True if has "FeeChargeAlloc" element
     */
    boolean isSetFeeChargeAlloc();
    
    /**
     * Sets the "FeeChargeAlloc" element
     */
    void setFeeChargeAlloc(com.cibeg.www.esb.financial.objects.v7_0.payments.FeeChargeAllocType feeChargeAlloc);
    
    /**
     * Appends and returns a new empty "FeeChargeAlloc" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.payments.FeeChargeAllocType addNewFeeChargeAlloc();
    
    /**
     * Unsets the "FeeChargeAlloc" element
     */
    void unsetFeeChargeAlloc();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets array of all "SWIFTMsg" elements
     */
    java.lang.String[] getSWIFTMsgArray();
    
    /**
     * Gets ith "SWIFTMsg" element
     */
    java.lang.String getSWIFTMsgArray(int i);
    
    /**
     * Gets (as xml) array of all "SWIFTMsg" elements
     */
    org.apache.xmlbeans.XmlString[] xgetSWIFTMsgArray();
    
    /**
     * Gets (as xml) ith "SWIFTMsg" element
     */
    org.apache.xmlbeans.XmlString xgetSWIFTMsgArray(int i);
    
    /**
     * Returns number of "SWIFTMsg" element
     */
    int sizeOfSWIFTMsgArray();
    
    /**
     * Sets array of all "SWIFTMsg" element
     */
    void setSWIFTMsgArray(java.lang.String[] swiftMsgArray);
    
    /**
     * Sets ith "SWIFTMsg" element
     */
    void setSWIFTMsgArray(int i, java.lang.String swiftMsg);
    
    /**
     * Sets (as xml) array of all "SWIFTMsg" element
     */
    void xsetSWIFTMsgArray(org.apache.xmlbeans.XmlString[] swiftMsgArray);
    
    /**
     * Sets (as xml) ith "SWIFTMsg" element
     */
    void xsetSWIFTMsgArray(int i, org.apache.xmlbeans.XmlString swiftMsg);
    
    /**
     * Inserts the value as the ith "SWIFTMsg" element
     */
    void insertSWIFTMsg(int i, java.lang.String swiftMsg);
    
    /**
     * Appends the value as the last "SWIFTMsg" element
     */
    void addSWIFTMsg(java.lang.String swiftMsg);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SWIFTMsg" element
     */
    org.apache.xmlbeans.XmlString insertNewSWIFTMsg(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SWIFTMsg" element
     */
    org.apache.xmlbeans.XmlString addNewSWIFTMsg();
    
    /**
     * Removes the ith "SWIFTMsg" element
     */
    void removeSWIFTMsg(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.remittances.AdviceInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
