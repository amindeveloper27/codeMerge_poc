/*
 * XML Type:  ReqRecurTransferInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.payments;


/**
 * An XML ReqRecurTransferInfoType(@http://www.cibeg.com/esb/financial/objects/v2.0/payments).
 *
 * This is a complex type.
 */
public interface ReqRecurTransferInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ReqRecurTransferInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sDF872781B3DBA97D538428F91B02A57B").resolveHandle("reqrecurtransferinfotype0230type");
    
    /**
     * Gets the "DebitAcct" element
     */
    java.lang.String getDebitAcct();
    
    /**
     * Gets (as xml) the "DebitAcct" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetDebitAcct();
    
    /**
     * True if has "DebitAcct" element
     */
    boolean isSetDebitAcct();
    
    /**
     * Sets the "DebitAcct" element
     */
    void setDebitAcct(java.lang.String debitAcct);
    
    /**
     * Sets (as xml) the "DebitAcct" element
     */
    void xsetDebitAcct(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType debitAcct);
    
    /**
     * Unsets the "DebitAcct" element
     */
    void unsetDebitAcct();
    
    /**
     * Gets the "CreditAcct" element
     */
    java.lang.String getCreditAcct();
    
    /**
     * Gets (as xml) the "CreditAcct" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType xgetCreditAcct();
    
    /**
     * True if has "CreditAcct" element
     */
    boolean isSetCreditAcct();
    
    /**
     * Sets the "CreditAcct" element
     */
    void setCreditAcct(java.lang.String creditAcct);
    
    /**
     * Sets (as xml) the "CreditAcct" element
     */
    void xsetCreditAcct(com.cibeg.www.esb.financial.objects.v2_0.commontypes.AcctNumType creditAcct);
    
    /**
     * Unsets the "CreditAcct" element
     */
    void unsetCreditAcct();
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType xgetPartyIdent();
    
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
    void xsetPartyIdent(com.cibeg.www.esb.financial.objects.v2_0.commontypes.PartyIdentType partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * Gets the "TransferId" element
     */
    java.lang.String getTransferId();
    
    /**
     * Gets (as xml) the "TransferId" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.C36Type xgetTransferId();
    
    /**
     * True if has "TransferId" element
     */
    boolean isSetTransferId();
    
    /**
     * Sets the "TransferId" element
     */
    void setTransferId(java.lang.String transferId);
    
    /**
     * Sets (as xml) the "TransferId" element
     */
    void xsetTransferId(com.cibeg.www.esb.common.v2_0.simpletypes.C36Type transferId);
    
    /**
     * Unsets the "TransferId" element
     */
    void unsetTransferId();
    
    /**
     * Gets the "TrnType" element
     */
    java.lang.String getTrnType();
    
    /**
     * Gets (as xml) the "TrnType" element
     */
    com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType xgetTrnType();
    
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
    void xsetTrnType(com.cibeg.www.esb.common.v2_0.enums.TransactionTypeOpenEnumType trnType);
    
    /**
     * Unsets the "TrnType" element
     */
    void unsetTrnType();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.payments.ReqRecurTransferInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
