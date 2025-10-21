/*
 * XML Type:  PastDuePaymentType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.commontypes;


/**
 * An XML PastDuePaymentType(@http://www.cibeg.com/esb/financial/objects/v5.5/commontypes).
 *
 * This is a complex type.
 */
public interface PastDuePaymentType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PastDuePaymentType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("pastduepaymenttype52aftype");
    
    /**
     * Gets the "PaymentDueDt" element
     */
    java.util.Calendar getPaymentDueDt();
    
    /**
     * Gets (as xml) the "PaymentDueDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetPaymentDueDt();
    
    /**
     * True if has "PaymentDueDt" element
     */
    boolean isSetPaymentDueDt();
    
    /**
     * Sets the "PaymentDueDt" element
     */
    void setPaymentDueDt(java.util.Calendar paymentDueDt);
    
    /**
     * Sets (as xml) the "PaymentDueDt" element
     */
    void xsetPaymentDueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType paymentDueDt);
    
    /**
     * Unsets the "PaymentDueDt" element
     */
    void unsetPaymentDueDt();
    
    /**
     * Gets the "PaymentAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPaymentAmt();
    
    /**
     * True if has "PaymentAmt" element
     */
    boolean isSetPaymentAmt();
    
    /**
     * Sets the "PaymentAmt" element
     */
    void setPaymentAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType paymentAmt);
    
    /**
     * Appends and returns a new empty "PaymentAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPaymentAmt();
    
    /**
     * Unsets the "PaymentAmt" element
     */
    void unsetPaymentAmt();
    
    /**
     * Gets the "PaymentAmtTax" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getPaymentAmtTax();
    
    /**
     * True if has "PaymentAmtTax" element
     */
    boolean isSetPaymentAmtTax();
    
    /**
     * Sets the "PaymentAmtTax" element
     */
    void setPaymentAmtTax(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType paymentAmtTax);
    
    /**
     * Appends and returns a new empty "PaymentAmtTax" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewPaymentAmtTax();
    
    /**
     * Unsets the "PaymentAmtTax" element
     */
    void unsetPaymentAmtTax();
    
    /**
     * Gets the "OutstandingAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType getOutstandingAmt();
    
    /**
     * True if has "OutstandingAmt" element
     */
    boolean isSetOutstandingAmt();
    
    /**
     * Sets the "OutstandingAmt" element
     */
    void setOutstandingAmt(com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType outstandingAmt);
    
    /**
     * Appends and returns a new empty "OutstandingAmt" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.CurAmtType addNewOutstandingAmt();
    
    /**
     * Unsets the "OutstandingAmt" element
     */
    void unsetOutstandingAmt();
    
    /**
     * Gets the "RepaidStatus" element
     */
    java.lang.String getRepaidStatus();
    
    /**
     * Gets (as xml) the "RepaidStatus" element
     */
    org.apache.xmlbeans.XmlString xgetRepaidStatus();
    
    /**
     * True if has "RepaidStatus" element
     */
    boolean isSetRepaidStatus();
    
    /**
     * Sets the "RepaidStatus" element
     */
    void setRepaidStatus(java.lang.String repaidStatus);
    
    /**
     * Sets (as xml) the "RepaidStatus" element
     */
    void xsetRepaidStatus(org.apache.xmlbeans.XmlString repaidStatus);
    
    /**
     * Unsets the "RepaidStatus" element
     */
    void unsetRepaidStatus();
    
    /**
     * Gets the "PaymentType" element
     */
    java.lang.String getPaymentType();
    
    /**
     * Gets (as xml) the "PaymentType" element
     */
    org.apache.xmlbeans.XmlString xgetPaymentType();
    
    /**
     * True if has "PaymentType" element
     */
    boolean isSetPaymentType();
    
    /**
     * Sets the "PaymentType" element
     */
    void setPaymentType(java.lang.String paymentType);
    
    /**
     * Sets (as xml) the "PaymentType" element
     */
    void xsetPaymentType(org.apache.xmlbeans.XmlString paymentType);
    
    /**
     * Unsets the "PaymentType" element
     */
    void unsetPaymentType();
    
    /**
     * Gets the "PaymentOrigAmtList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOrigAmtListype getPaymentOrigAmtList();
    
    /**
     * True if has "PaymentOrigAmtList" element
     */
    boolean isSetPaymentOrigAmtList();
    
    /**
     * Sets the "PaymentOrigAmtList" element
     */
    void setPaymentOrigAmtList(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOrigAmtListype paymentOrigAmtList);
    
    /**
     * Appends and returns a new empty "PaymentOrigAmtList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOrigAmtListype addNewPaymentOrigAmtList();
    
    /**
     * Unsets the "PaymentOrigAmtList" element
     */
    void unsetPaymentOrigAmtList();
    
    /**
     * Gets the "OutstandingAmtList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOSAmtListype getOutstandingAmtList();
    
    /**
     * True if has "OutstandingAmtList" element
     */
    boolean isSetOutstandingAmtList();
    
    /**
     * Sets the "OutstandingAmtList" element
     */
    void setOutstandingAmtList(com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOSAmtListype outstandingAmtList);
    
    /**
     * Appends and returns a new empty "OutstandingAmtList" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.PaymentOSAmtListype addNewOutstandingAmtList();
    
    /**
     * Unsets the "OutstandingAmtList" element
     */
    void unsetOutstandingAmtList();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.commontypes.PastDuePaymentType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
