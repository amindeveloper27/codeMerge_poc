/*
 * XML Type:  TerminateCurrentAccountFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account;


/**
 * An XML TerminateCurrentAccountFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public interface TerminateCurrentAccountFulfillmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(TerminateCurrentAccountFulfillmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("terminatecurrentaccountfulfillmentrequesttype601atype");
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType acctNum);
    
    /**
     * Gets the "ClosureDt" element
     */
    java.util.Calendar getClosureDt();
    
    /**
     * Gets (as xml) the "ClosureDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateType xgetClosureDt();
    
    /**
     * Sets the "ClosureDt" element
     */
    void setClosureDt(java.util.Calendar closureDt);
    
    /**
     * Sets (as xml) the "ClosureDt" element
     */
    void xsetClosureDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateType closureDt);
    
    /**
     * Gets the "StlmtAcct" element
     */
    java.lang.String getStlmtAcct();
    
    /**
     * Gets (as xml) the "StlmtAcct" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType xgetStlmtAcct();
    
    /**
     * True if has "StlmtAcct" element
     */
    boolean isSetStlmtAcct();
    
    /**
     * Sets the "StlmtAcct" element
     */
    void setStlmtAcct(java.lang.String stlmtAcct);
    
    /**
     * Sets (as xml) the "StlmtAcct" element
     */
    void xsetStlmtAcct(com.cibeg.www.esb.financial.objects.v6_0.commontypes.AcctNumType stlmtAcct);
    
    /**
     * Unsets the "StlmtAcct" element
     */
    void unsetStlmtAcct();
    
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
     * Gets the "CloseOnlineInd" element
     */
    boolean getCloseOnlineInd();
    
    /**
     * Gets (as xml) the "CloseOnlineInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCloseOnlineInd();
    
    /**
     * Sets the "CloseOnlineInd" element
     */
    void setCloseOnlineInd(boolean closeOnlineInd);
    
    /**
     * Sets (as xml) the "CloseOnlineInd" element
     */
    void xsetCloseOnlineInd(org.apache.xmlbeans.XmlBoolean closeOnlineInd);
    
    /**
     * Gets the "CloseMode" element
     */
    java.lang.String getCloseMode();
    
    /**
     * Gets (as xml) the "CloseMode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetCloseMode();
    
    /**
     * True if has "CloseMode" element
     */
    boolean isSetCloseMode();
    
    /**
     * Sets the "CloseMode" element
     */
    void setCloseMode(java.lang.String closeMode);
    
    /**
     * Sets (as xml) the "CloseMode" element
     */
    void xsetCloseMode(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type closeMode);
    
    /**
     * Unsets the "CloseMode" element
     */
    void unsetCloseMode();
    
    /**
     * Gets the "TransferBalAllowInd" element
     */
    boolean getTransferBalAllowInd();
    
    /**
     * Gets (as xml) the "TransferBalAllowInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetTransferBalAllowInd();
    
    /**
     * Sets the "TransferBalAllowInd" element
     */
    void setTransferBalAllowInd(boolean transferBalAllowInd);
    
    /**
     * Sets (as xml) the "TransferBalAllowInd" element
     */
    void xsetTransferBalAllowInd(org.apache.xmlbeans.XmlBoolean transferBalAllowInd);
    
    /**
     * Gets the "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType getControls();
    
    /**
     * True if has "Controls" element
     */
    boolean isSetControls();
    
    /**
     * Sets the "Controls" element
     */
    void setControls(com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType controls);
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.payments.ControlsType addNewControls();
    
    /**
     * Unsets the "Controls" element
     */
    void unsetControls();
    
    /**
     * Gets the "ExtRef" element
     */
    java.lang.String getExtRef();
    
    /**
     * Gets (as xml) the "ExtRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetExtRef();
    
    /**
     * Sets the "ExtRef" element
     */
    void setExtRef(java.lang.String extRef);
    
    /**
     * Sets (as xml) the "ExtRef" element
     */
    void xsetExtRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type extRef);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.TerminateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
