/*
 * XML Type:  RetrieveAccountStatementTrackingRequestType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping
 * Java type: com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_5.positionkeeping;


/**
 * An XML RetrieveAccountStatementTrackingRequestType(@http://www.cibeg.com/esb/financial/services/v5.5/positionkeeping).
 *
 * This is a complex type.
 */
public interface RetrieveAccountStatementTrackingRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrieveAccountStatementTrackingRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s15E6BE27B049C7007FE064DB9C6C5B5E").resolveHandle("retrieveaccountstatementtrackingrequesttype7769type");
    
    /**
     * Gets the "AcctNum" element
     */
    java.lang.String getAcctNum();
    
    /**
     * Gets (as xml) the "AcctNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type xgetAcctNum();
    
    /**
     * Sets the "AcctNum" element
     */
    void setAcctNum(java.lang.String acctNum);
    
    /**
     * Sets (as xml) the "AcctNum" element
     */
    void xsetAcctNum(com.cibeg.www.esb.common.v5_5.simpletypes.NC36Type acctNum);
    
    /**
     * Gets the "FromDt" element
     */
    java.util.Calendar getFromDt();
    
    /**
     * Gets (as xml) the "FromDt" element
     */
    org.apache.xmlbeans.XmlDate xgetFromDt();
    
    /**
     * True if has "FromDt" element
     */
    boolean isSetFromDt();
    
    /**
     * Sets the "FromDt" element
     */
    void setFromDt(java.util.Calendar fromDt);
    
    /**
     * Sets (as xml) the "FromDt" element
     */
    void xsetFromDt(org.apache.xmlbeans.XmlDate fromDt);
    
    /**
     * Unsets the "FromDt" element
     */
    void unsetFromDt();
    
    /**
     * Gets the "ToDt" element
     */
    java.util.Calendar getToDt();
    
    /**
     * Gets (as xml) the "ToDt" element
     */
    org.apache.xmlbeans.XmlDate xgetToDt();
    
    /**
     * True if has "ToDt" element
     */
    boolean isSetToDt();
    
    /**
     * Sets the "ToDt" element
     */
    void setToDt(java.util.Calendar toDt);
    
    /**
     * Sets (as xml) the "ToDt" element
     */
    void xsetToDt(org.apache.xmlbeans.XmlDate toDt);
    
    /**
     * Unsets the "ToDt" element
     */
    void unsetToDt();
    
    /**
     * Gets the "IsOnlineMode" element
     */
    boolean getIsOnlineMode();
    
    /**
     * Gets (as xml) the "IsOnlineMode" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIsOnlineMode();
    
    /**
     * True if has "IsOnlineMode" element
     */
    boolean isSetIsOnlineMode();
    
    /**
     * Sets the "IsOnlineMode" element
     */
    void setIsOnlineMode(boolean isOnlineMode);
    
    /**
     * Sets (as xml) the "IsOnlineMode" element
     */
    void xsetIsOnlineMode(org.apache.xmlbeans.XmlBoolean isOnlineMode);
    
    /**
     * Unsets the "IsOnlineMode" element
     */
    void unsetIsOnlineMode();
    
    /**
     * Gets the "RecCtrlIn" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType getRecCtrlIn();
    
    /**
     * True if has "RecCtrlIn" element
     */
    boolean isSetRecCtrlIn();
    
    /**
     * Sets the "RecCtrlIn" element
     */
    void setRecCtrlIn(com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType recCtrlIn);
    
    /**
     * Appends and returns a new empty "RecCtrlIn" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.commontypes.RecCtrlInType addNewRecCtrlIn();
    
    /**
     * Unsets the "RecCtrlIn" element
     */
    void unsetRecCtrlIn();
    
    /**
     * Gets the "StatementNum" element
     */
    java.lang.String getStatementNum();
    
    /**
     * Gets (as xml) the "StatementNum" element
     */
    org.apache.xmlbeans.XmlString xgetStatementNum();
    
    /**
     * True if has "StatementNum" element
     */
    boolean isSetStatementNum();
    
    /**
     * Sets the "StatementNum" element
     */
    void setStatementNum(java.lang.String statementNum);
    
    /**
     * Sets (as xml) the "StatementNum" element
     */
    void xsetStatementNum(org.apache.xmlbeans.XmlString statementNum);
    
    /**
     * Unsets the "StatementNum" element
     */
    void unsetStatementNum();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_5.positionkeeping.RetrieveAccountStatementTrackingRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
