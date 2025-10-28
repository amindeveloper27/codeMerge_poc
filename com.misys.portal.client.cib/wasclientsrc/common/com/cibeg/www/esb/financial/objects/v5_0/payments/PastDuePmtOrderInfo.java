/*
 * XML Type:  PastDuePmtOrderInfo
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/payments
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.payments;


/**
 * An XML PastDuePmtOrderInfo(@http://www.cibeg.com/esb/financial/objects/v5.0/payments).
 *
 * This is a complex type.
 */
public interface PastDuePmtOrderInfo extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PastDuePmtOrderInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("pastduepmtorderinfoc55atype");
    
    /**
     * Gets the "ProductIdent" element
     */
    java.lang.String getProductIdent();
    
    /**
     * Gets (as xml) the "ProductIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetProductIdent();
    
    /**
     * Sets the "ProductIdent" element
     */
    void setProductIdent(java.lang.String productIdent);
    
    /**
     * Sets (as xml) the "ProductIdent" element
     */
    void xsetProductIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type productIdent);
    
    /**
     * Gets the "TrnId" element
     */
    java.lang.String getTrnId();
    
    /**
     * Gets (as xml) the "TrnId" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC50Type xgetTrnId();
    
    /**
     * Sets the "TrnId" element
     */
    void setTrnId(java.lang.String trnId);
    
    /**
     * Sets (as xml) the "TrnId" element
     */
    void xsetTrnId(com.cibeg.www.esb.common.v5_0.simpletypes.NC50Type trnId);
    
    /**
     * Gets the "PastDuePmtData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType getPastDuePmtData();
    
    /**
     * True if has "PastDuePmtData" element
     */
    boolean isSetPastDuePmtData();
    
    /**
     * Sets the "PastDuePmtData" element
     */
    void setPastDuePmtData(com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType pastDuePmtData);
    
    /**
     * Appends and returns a new empty "PastDuePmtData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtDataType addNewPastDuePmtData();
    
    /**
     * Unsets the "PastDuePmtData" element
     */
    void unsetPastDuePmtData();
    
    /**
     * Gets the "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AuthorizationStatusType getAthStatus();
    
    /**
     * True if has "AthStatus" element
     */
    boolean isSetAthStatus();
    
    /**
     * Sets the "AthStatus" element
     */
    void setAthStatus(com.cibeg.www.esb.financial.objects.v5_0.commontypes.AuthorizationStatusType athStatus);
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.AuthorizationStatusType addNewAthStatus();
    
    /**
     * Unsets the "AthStatus" element
     */
    void unsetAthStatus();
    
    /**
     * Gets the "ControlData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecordControlDataType getControlData();
    
    /**
     * True if has "ControlData" element
     */
    boolean isSetControlData();
    
    /**
     * Sets the "ControlData" element
     */
    void setControlData(com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecordControlDataType controlData);
    
    /**
     * Appends and returns a new empty "ControlData" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.RecordControlDataType addNewControlData();
    
    /**
     * Unsets the "ControlData" element
     */
    void unsetControlData();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.payments.PastDuePmtOrderInfo) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
