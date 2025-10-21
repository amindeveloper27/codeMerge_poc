/*
 * XML Type:  ExecuteLoanFulfillmentRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/loans
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.loans;


/**
 * An XML ExecuteLoanFulfillmentRequestType(@http://www.cibeg.com/esb/financial/objects/v5.5/loans).
 *
 * This is a complex type.
 */
public interface ExecuteLoanFulfillmentRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ExecuteLoanFulfillmentRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("executeloanfulfillmentrequesttype2964type");
    
    /**
     * Gets the "TrnId" element
     */
    java.lang.String getTrnId();
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type xgetTrnId();
    
    /**
     * True if has "TrnId" element
     */
    boolean isSetTrnId();
    
    /**
     * Sets the "TrnId" element
     */
    void setTrnId(java.lang.String trnId);
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    void xsetTrnId(com.cibeg.www.esb.common.v5_5.simpletypes.NC50Type trnId);
    
    /**
     * Unsets the "TrnId" element
     */
    void unsetTrnId();
    
    /**
     * Gets the "CreditProdInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType getCreditProdInfoDetails();
    
    /**
     * Sets the "CreditProdInfoDetails" element
     */
    void setCreditProdInfoDetails(com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType creditProdInfoDetails);
    
    /**
     * Appends and returns a new empty "CreditProdInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.loans.CreditProdInfoDetailsType addNewCreditProdInfoDetails();
    
    /**
     * Gets the "ScheduleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType getScheduleInfo();
    
    /**
     * True if has "ScheduleInfo" element
     */
    boolean isSetScheduleInfo();
    
    /**
     * Sets the "ScheduleInfo" element
     */
    void setScheduleInfo(com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType scheduleInfo);
    
    /**
     * Appends and returns a new empty "ScheduleInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.LoanScheduleType addNewScheduleInfo();
    
    /**
     * Unsets the "ScheduleInfo" element
     */
    void unsetScheduleInfo();
    
    /**
     * Gets the "TopupFlag" element
     */
    java.lang.String getTopupFlag();
    
    /**
     * Gets (as xml) the "TopupFlag" element
     */
    org.apache.xmlbeans.XmlString xgetTopupFlag();
    
    /**
     * True if has "TopupFlag" element
     */
    boolean isSetTopupFlag();
    
    /**
     * Sets the "TopupFlag" element
     */
    void setTopupFlag(java.lang.String topupFlag);
    
    /**
     * Sets (as xml) the "TopupFlag" element
     */
    void xsetTopupFlag(org.apache.xmlbeans.XmlString topupFlag);
    
    /**
     * Unsets the "TopupFlag" element
     */
    void unsetTopupFlag();
    
    /**
     * Gets the "TopupInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType getTopupInfo();
    
    /**
     * True if has "TopupInfo" element
     */
    boolean isSetTopupInfo();
    
    /**
     * Sets the "TopupInfo" element
     */
    void setTopupInfo(com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType topupInfo);
    
    /**
     * Appends and returns a new empty "TopupInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.loans.TopupInfoType addNewTopupInfo();
    
    /**
     * Unsets the "TopupInfo" element
     */
    void unsetTopupInfo();
    
    /**
     * Gets the "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType getControls();
    
    /**
     * True if has "Controls" element
     */
    boolean isSetControls();
    
    /**
     * Sets the "Controls" element
     */
    void setControls(com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType controls);
    
    /**
     * Appends and returns a new empty "Controls" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.payments.ControlsType addNewControls();
    
    /**
     * Unsets the "Controls" element
     */
    void unsetControls();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.loans.ExecuteLoanFulfillmentRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
