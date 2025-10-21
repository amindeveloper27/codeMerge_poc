/*
 * XML Type:  UpdateCurrentAccountFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/Account
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.account;


/**
 * An XML UpdateCurrentAccountFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/Account).
 *
 * This is a complex type.
 */
public interface UpdateCurrentAccountFulfillmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdateCurrentAccountFulfillmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("updatecurrentaccountfulfillmentrequesttypefff8type");
    
    /**
     * Gets the "AcctInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.account.AccountInfoDetailsType getAcctInfo();
    
    /**
     * Sets the "AcctInfo" element
     */
    void setAcctInfo(com.cibeg.www.esb.financial.objects.v5_5.account.AccountInfoDetailsType acctInfo);
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.account.AccountInfoDetailsType addNewAcctInfo();
    
    /**
     * Gets the "ExtRef" element
     */
    java.lang.String getExtRef();
    
    /**
     * Gets (as xml) the "ExtRef" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetExtRef();
    
    /**
     * Sets the "ExtRef" element
     */
    void setExtRef(java.lang.String extRef);
    
    /**
     * Sets (as xml) the "ExtRef" element
     */
    void xsetExtRef(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type extRef);
    
    /**
     * Gets the "IssueDebitCardInd" element
     */
    boolean getIssueDebitCardInd();
    
    /**
     * Gets (as xml) the "IssueDebitCardInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIssueDebitCardInd();
    
    /**
     * True if has "IssueDebitCardInd" element
     */
    boolean isSetIssueDebitCardInd();
    
    /**
     * Sets the "IssueDebitCardInd" element
     */
    void setIssueDebitCardInd(boolean issueDebitCardInd);
    
    /**
     * Sets (as xml) the "IssueDebitCardInd" element
     */
    void xsetIssueDebitCardInd(org.apache.xmlbeans.XmlBoolean issueDebitCardInd);
    
    /**
     * Unsets the "IssueDebitCardInd" element
     */
    void unsetIssueDebitCardInd();
    
    /**
     * Gets the "Action" element
     */
    com.cibeg.www.esb.common.v5_5.enums.AccountActionTypeEnumType.Enum getAction();
    
    /**
     * Gets (as xml) the "Action" element
     */
    com.cibeg.www.esb.common.v5_5.enums.AccountActionTypeEnumType xgetAction();
    
    /**
     * Sets the "Action" element
     */
    void setAction(com.cibeg.www.esb.common.v5_5.enums.AccountActionTypeEnumType.Enum action);
    
    /**
     * Sets (as xml) the "Action" element
     */
    void xsetAction(com.cibeg.www.esb.common.v5_5.enums.AccountActionTypeEnumType action);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.account.UpdateCurrentAccountFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
