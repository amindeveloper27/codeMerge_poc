/*
 * XML Type:  TerminalTransferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.payments;


/**
 * An XML TerminalTransferInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/payments).
 *
 * This is a complex type.
 */
public interface TerminalTransferInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TerminalTransferInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("terminaltransferinfotype80fftype");
    
    /**
     * Gets the "TrnRef" element
     */
    java.lang.String getTrnRef();
    
    /**
     * Gets (as xml) the "TrnRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C25Type xgetTrnRef();
    
    /**
     * Sets the "TrnRef" element
     */
    void setTrnRef(java.lang.String trnRef);
    
    /**
     * Sets (as xml) the "TrnRef" element
     */
    void xsetTrnRef(com.cibeg.www.esb.common.v6_0.simpletypes.C25Type trnRef);
    
    /**
     * Gets the "TrnSeqNo" element
     */
    java.lang.String getTrnSeqNo();
    
    /**
     * Gets (as xml) the "TrnSeqNo" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetTrnSeqNo();
    
    /**
     * True if has "TrnSeqNo" element
     */
    boolean isSetTrnSeqNo();
    
    /**
     * Sets the "TrnSeqNo" element
     */
    void setTrnSeqNo(java.lang.String trnSeqNo);
    
    /**
     * Sets (as xml) the "TrnSeqNo" element
     */
    void xsetTrnSeqNo(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type trnSeqNo);
    
    /**
     * Unsets the "TrnSeqNo" element
     */
    void unsetTrnSeqNo();
    
    /**
     * Gets the "TrnKey" element
     */
    java.lang.String getTrnKey();
    
    /**
     * Gets (as xml) the "TrnKey" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type xgetTrnKey();
    
    /**
     * True if has "TrnKey" element
     */
    boolean isSetTrnKey();
    
    /**
     * Sets the "TrnKey" element
     */
    void setTrnKey(java.lang.String trnKey);
    
    /**
     * Sets (as xml) the "TrnKey" element
     */
    void xsetTrnKey(com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type trnKey);
    
    /**
     * Unsets the "TrnKey" element
     */
    void unsetTrnKey();
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * True if has "CardIdent" element
     */
    boolean isSetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardIdent);
    
    /**
     * Unsets the "CardIdent" element
     */
    void unsetCardIdent();
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType xgetTrnType();
    
    /**
     * True if has "TrnType" element
     */
    boolean isSetTrnType();
    
    /**
     * Sets the "TrnType" element
     */
    void setTrnType(java.lang.String trnType);
    
    /**
     * Sets (as xml) the "TrnType" element
     */
    void xsetTrnType(com.cibeg.www.esb.common.v6_0.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * Gets the "TransferType" element
     */
    java.lang.String getTransferType();
    
    /**
     * Gets (as xml) the "TransferType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type xgetTransferType();
    
    /**
     * True if has "TransferType" element
     */
    boolean isSetTransferType();
    
    /**
     * Sets the "TransferType" element
     */
    void setTransferType(java.lang.String transferType);
    
    /**
     * Sets (as xml) the "TransferType" element
     */
    void xsetTransferType(com.cibeg.www.esb.common.v6_0.simpletypes.NC11Type transferType);
    
    /**
     * Unsets the "TransferType" element
     */
    void unsetTransferType();
    
    /**
     * Gets the "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getCurAmt();
    
    /**
     * True if has "CurAmt" element
     */
    boolean isSetCurAmt();
    
    /**
     * Sets the "CurAmt" element
     */
    void setCurAmt(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType curAmt);
    
    /**
     * Appends and returns a new empty "CurAmt" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewCurAmt();
    
    /**
     * Unsets the "CurAmt" element
     */
    void unsetCurAmt();
    
    /**
     * Gets the "DebitCredit" element
     */
    com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType.Enum getDebitCredit();
    
    /**
     * Gets (as xml) the "DebitCredit" element
     */
    com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType xgetDebitCredit();
    
    /**
     * True if has "DebitCredit" element
     */
    boolean isSetDebitCredit();
    
    /**
     * Sets the "DebitCredit" element
     */
    void setDebitCredit(com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType.Enum debitCredit);
    
    /**
     * Sets (as xml) the "DebitCredit" element
     */
    void xsetDebitCredit(com.cibeg.www.esb.common.v6_0.enums.DebitCreditEnumType debitCredit);
    
    /**
     * Unsets the "DebitCredit" element
     */
    void unsetDebitCredit();
    
    /**
     * Gets the "AvailBal" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getAvailBal();
    
    /**
     * True if has "AvailBal" element
     */
    boolean isSetAvailBal();
    
    /**
     * Sets the "AvailBal" element
     */
    void setAvailBal(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType availBal);
    
    /**
     * Appends and returns a new empty "AvailBal" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewAvailBal();
    
    /**
     * Unsets the "AvailBal" element
     */
    void unsetAvailBal();
    
    /**
     * Gets the "AthCode" element
     */
    java.lang.String getAthCode();
    
    /**
     * Gets (as xml) the "AthCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetAthCode();
    
    /**
     * True if has "AthCode" element
     */
    boolean isSetAthCode();
    
    /**
     * Sets the "AthCode" element
     */
    void setAthCode(java.lang.String athCode);
    
    /**
     * Sets (as xml) the "AthCode" element
     */
    void xsetAthCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type athCode);
    
    /**
     * Unsets the "AthCode" element
     */
    void unsetAthCode();
    
    /**
     * Gets the "NumOfUpdates" element
     */
    long getNumOfUpdates();
    
    /**
     * Gets (as xml) the "NumOfUpdates" element
     */
    org.apache.xmlbeans.XmlLong xgetNumOfUpdates();
    
    /**
     * True if has "NumOfUpdates" element
     */
    boolean isSetNumOfUpdates();
    
    /**
     * Sets the "NumOfUpdates" element
     */
    void setNumOfUpdates(long numOfUpdates);
    
    /**
     * Sets (as xml) the "NumOfUpdates" element
     */
    void xsetNumOfUpdates(org.apache.xmlbeans.XmlLong numOfUpdates);
    
    /**
     * Unsets the "NumOfUpdates" element
     */
    void unsetNumOfUpdates();
    
    /**
     * Gets the "NetworkTrnData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType getNetworkTrnData();
    
    /**
     * True if has "NetworkTrnData" element
     */
    boolean isSetNetworkTrnData();
    
    /**
     * Sets the "NetworkTrnData" element
     */
    void setNetworkTrnData(com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType networkTrnData);
    
    /**
     * Appends and returns a new empty "NetworkTrnData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.transactions.NetworkTrnDataType addNewNetworkTrnData();
    
    /**
     * Unsets the "NetworkTrnData" element
     */
    void unsetNetworkTrnData();
    
    /**
     * Gets array of all "PointOfServiceData" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType[] getPointOfServiceDataArray();
    
    /**
     * Gets ith "PointOfServiceData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType getPointOfServiceDataArray(int i);
    
    /**
     * Returns number of "PointOfServiceData" element
     */
    int sizeOfPointOfServiceDataArray();
    
    /**
     * Sets array of all "PointOfServiceData" element
     */
    void setPointOfServiceDataArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType[] pointOfServiceDataArray);
    
    /**
     * Sets ith "PointOfServiceData" element
     */
    void setPointOfServiceDataArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType pointOfServiceData);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PointOfServiceData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType insertNewPointOfServiceData(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PointOfServiceData" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType addNewPointOfServiceData();
    
    /**
     * Removes the ith "PointOfServiceData" element
     */
    void removePointOfServiceData(int i);
    
    /**
     * Gets the "BranchId" element
     */
    java.lang.String getBranchId();
    
    /**
     * Gets (as xml) the "BranchId" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.BranchIdType xgetBranchId();
    
    /**
     * True if has "BranchId" element
     */
    boolean isSetBranchId();
    
    /**
     * Sets the "BranchId" element
     */
    void setBranchId(java.lang.String branchId);
    
    /**
     * Sets (as xml) the "BranchId" element
     */
    void xsetBranchId(com.cibeg.www.esb.financial.objects.v6_0.commontypes.BranchIdType branchId);
    
    /**
     * Unsets the "BranchId" element
     */
    void unsetBranchId();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.payments.TerminalTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
