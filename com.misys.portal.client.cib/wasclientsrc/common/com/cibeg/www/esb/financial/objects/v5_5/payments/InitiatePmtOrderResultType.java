/*
 * XML Type:  initiatePmtOrderResultType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.payments;


/**
 * An XML initiatePmtOrderResultType(@http://www.cibeg.com/esb/financial/objects/v5.5/payments).
 *
 * This is a complex type.
 */
public interface InitiatePmtOrderResultType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(InitiatePmtOrderResultType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("initiatepmtorderresulttype1d03type");
    
    /**
     * Gets array of all "Payment" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] getPaymentArray();
    
    /**
     * Gets ith "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType getPaymentArray(int i);
    
    /**
     * Returns number of "Payment" element
     */
    int sizeOfPaymentArray();
    
    /**
     * Sets array of all "Payment" element
     */
    void setPaymentArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType[] paymentArray);
    
    /**
     * Sets ith "Payment" element
     */
    void setPaymentArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType payment);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType insertNewPayment(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Payment" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType addNewPayment();
    
    /**
     * Removes the ith "Payment" element
     */
    void removePayment(int i);
    
    /**
     * Gets the "StatusDesc" element
     */
    java.lang.String getStatusDesc();
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    org.apache.xmlbeans.XmlString xgetStatusDesc();
    
    /**
     * True if has "StatusDesc" element
     */
    boolean isSetStatusDesc();
    
    /**
     * Sets the "StatusDesc" element
     */
    void setStatusDesc(java.lang.String statusDesc);
    
    /**
     * Sets (as xml) the "StatusDesc" element
     */
    void xsetStatusDesc(org.apache.xmlbeans.XmlString statusDesc);
    
    /**
     * Unsets the "StatusDesc" element
     */
    void unsetStatusDesc();
    
    /**
     * Gets array of all "OverrideException" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.OverrideExceptionType[] getOverrideExceptionArray();
    
    /**
     * Gets ith "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.OverrideExceptionType getOverrideExceptionArray(int i);
    
    /**
     * Returns number of "OverrideException" element
     */
    int sizeOfOverrideExceptionArray();
    
    /**
     * Sets array of all "OverrideException" element
     */
    void setOverrideExceptionArray(com.cibeg.www.esb.financial.objects.v5_5.commontypes.OverrideExceptionType[] overrideExceptionArray);
    
    /**
     * Sets ith "OverrideException" element
     */
    void setOverrideExceptionArray(int i, com.cibeg.www.esb.financial.objects.v5_5.commontypes.OverrideExceptionType overrideException);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.OverrideExceptionType insertNewOverrideException(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "OverrideException" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.OverrideExceptionType addNewOverrideException();
    
    /**
     * Removes the ith "OverrideException" element
     */
    void removeOverrideException(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.payments.InitiatePmtOrderResultType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
