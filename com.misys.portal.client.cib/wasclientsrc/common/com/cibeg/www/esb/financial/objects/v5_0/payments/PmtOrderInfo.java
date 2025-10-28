/*
 * XML Type:  PmtOrderInfo
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments;


/**
 * An XML PmtOrderInfo(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public interface PmtOrderInfo extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PmtOrderInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("pmtorderinfoa2catype");
    
    /**
     * Gets the "TransferInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType getTransferInfo();
    
    /**
     * Sets the "TransferInfo" element
     */
    void setTransferInfo(com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType transferInfo);
    
    /**
     * Appends and returns a new empty "TransferInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.TranferInfoType addNewTransferInfo();
    
    /**
     * Gets the "TrnInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.transactions.TrnInfoType getTrnInfo();
    
    /**
     * True if has "TrnInfo" element
     */
    boolean isSetTrnInfo();
    
    /**
     * Sets the "TrnInfo" element
     */
    void setTrnInfo(com.cibeg.www.esb.financial.objects.v5_0.transactions.TrnInfoType trnInfo);
    
    /**
     * Appends and returns a new empty "TrnInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.transactions.TrnInfoType addNewTrnInfo();
    
    /**
     * Unsets the "TrnInfo" element
     */
    void unsetTrnInfo();
    
    /**
     * Gets the "FeeChargeAlloc" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.FeeChargeAllocType getFeeChargeAlloc();
    
    /**
     * True if has "FeeChargeAlloc" element
     */
    boolean isSetFeeChargeAlloc();
    
    /**
     * Sets the "FeeChargeAlloc" element
     */
    void setFeeChargeAlloc(com.cibeg.www.esb.financial.objects.v5_0.payments.FeeChargeAllocType feeChargeAlloc);
    
    /**
     * Appends and returns a new empty "FeeChargeAlloc" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.FeeChargeAllocType addNewFeeChargeAlloc();
    
    /**
     * Unsets the "FeeChargeAlloc" element
     */
    void unsetFeeChargeAlloc();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
