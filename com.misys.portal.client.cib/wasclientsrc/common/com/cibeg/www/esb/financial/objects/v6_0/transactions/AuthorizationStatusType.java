/*
 * XML Type:  AuthorizationStatusType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/transactions
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.transactions;


/**
 * An XML AuthorizationStatusType(@http://www.cibeg.com/esb/financial/objects/v6.0/transactions).
 *
 * This is a complex type.
 */
public interface AuthorizationStatusType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AuthorizationStatusType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("authorizationstatustype91e3type");
    
    /**
     * Gets the "AthStatusCode" element
     */
    java.lang.String getAthStatusCode();
    
    /**
     * Gets (as xml) the "AthStatusCode" element
     */
    com.cibeg.www.esb.common.v6_0.enums.AuthorizationStatusOpenEnumType xgetAthStatusCode();
    
    /**
     * True if has "AthStatusCode" element
     */
    boolean isSetAthStatusCode();
    
    /**
     * Sets the "AthStatusCode" element
     */
    void setAthStatusCode(java.lang.String athStatusCode);
    
    /**
     * Sets (as xml) the "AthStatusCode" element
     */
    void xsetAthStatusCode(com.cibeg.www.esb.common.v6_0.enums.AuthorizationStatusOpenEnumType athStatusCode);
    
    /**
     * Unsets the "AthStatusCode" element
     */
    void unsetAthStatusCode();
    
    /**
     * Gets the "StatusDesc" element
     */
    java.lang.String getStatusDesc();
    
    /**
     * Gets (as xml) the "StatusDesc" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C255Type xgetStatusDesc();
    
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
    void xsetStatusDesc(com.cibeg.www.esb.common.v6_0.simpletypes.C255Type statusDesc);
    
    /**
     * Unsets the "StatusDesc" element
     */
    void unsetStatusDesc();
    
    /**
     * Gets the "EffDt" element
     */
    java.util.Calendar getEffDt();
    
    /**
     * Gets (as xml) the "EffDt" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType xgetEffDt();
    
    /**
     * True if has "EffDt" element
     */
    boolean isSetEffDt();
    
    /**
     * Sets the "EffDt" element
     */
    void setEffDt(java.util.Calendar effDt);
    
    /**
     * Sets (as xml) the "EffDt" element
     */
    void xsetEffDt(com.cibeg.www.esb.common.v6_0.simpletypes.DateTimeType effDt);
    
    /**
     * Unsets the "EffDt" element
     */
    void unsetEffDt();
    
    /**
     * Gets the "ApprovalIdent" element
     */
    java.lang.String getApprovalIdent();
    
    /**
     * Gets (as xml) the "ApprovalIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetApprovalIdent();
    
    /**
     * True if has "ApprovalIdent" element
     */
    boolean isSetApprovalIdent();
    
    /**
     * Sets the "ApprovalIdent" element
     */
    void setApprovalIdent(java.lang.String approvalIdent);
    
    /**
     * Sets (as xml) the "ApprovalIdent" element
     */
    void xsetApprovalIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type approvalIdent);
    
    /**
     * Unsets the "ApprovalIdent" element
     */
    void unsetApprovalIdent();
    
    /**
     * Gets the "StatusModBy" element
     */
    java.lang.String getStatusModBy();
    
    /**
     * Gets (as xml) the "StatusModBy" element
     */
    com.cibeg.www.esb.common.v6_0.enums.AuthorizationStatusModefeidByOpenEnumType xgetStatusModBy();
    
    /**
     * True if has "StatusModBy" element
     */
    boolean isSetStatusModBy();
    
    /**
     * Sets the "StatusModBy" element
     */
    void setStatusModBy(java.lang.String statusModBy);
    
    /**
     * Sets (as xml) the "StatusModBy" element
     */
    void xsetStatusModBy(com.cibeg.www.esb.common.v6_0.enums.AuthorizationStatusModefeidByOpenEnumType statusModBy);
    
    /**
     * Unsets the "StatusModBy" element
     */
    void unsetStatusModBy();
    
    /**
     * Gets the "AthResponse" element
     */
    java.lang.String getAthResponse();
    
    /**
     * Gets (as xml) the "AthResponse" element
     */
    com.cibeg.www.esb.common.v6_0.enums.AuthorizationResponseOpenEnumType xgetAthResponse();
    
    /**
     * True if has "AthResponse" element
     */
    boolean isSetAthResponse();
    
    /**
     * Sets the "AthResponse" element
     */
    void setAthResponse(java.lang.String athResponse);
    
    /**
     * Sets (as xml) the "AthResponse" element
     */
    void xsetAthResponse(com.cibeg.www.esb.common.v6_0.enums.AuthorizationResponseOpenEnumType athResponse);
    
    /**
     * Unsets the "AthResponse" element
     */
    void unsetAthResponse();
    
    /**
     * Gets array of all "DeclineReason" elements
     */
    java.lang.String[] getDeclineReasonArray();
    
    /**
     * Gets ith "DeclineReason" element
     */
    java.lang.String getDeclineReasonArray(int i);
    
    /**
     * Gets (as xml) array of all "DeclineReason" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type[] xgetDeclineReasonArray();
    
    /**
     * Gets (as xml) ith "DeclineReason" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetDeclineReasonArray(int i);
    
    /**
     * Returns number of "DeclineReason" element
     */
    int sizeOfDeclineReasonArray();
    
    /**
     * Sets array of all "DeclineReason" element
     */
    void setDeclineReasonArray(java.lang.String[] declineReasonArray);
    
    /**
     * Sets ith "DeclineReason" element
     */
    void setDeclineReasonArray(int i, java.lang.String declineReason);
    
    /**
     * Sets (as xml) array of all "DeclineReason" element
     */
    void xsetDeclineReasonArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type[] declineReasonArray);
    
    /**
     * Sets (as xml) ith "DeclineReason" element
     */
    void xsetDeclineReasonArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type declineReason);
    
    /**
     * Inserts the value as the ith "DeclineReason" element
     */
    void insertDeclineReason(int i, java.lang.String declineReason);
    
    /**
     * Appends the value as the last "DeclineReason" element
     */
    void addDeclineReason(java.lang.String declineReason);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "DeclineReason" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type insertNewDeclineReason(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "DeclineReason" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type addNewDeclineReason();
    
    /**
     * Removes the ith "DeclineReason" element
     */
    void removeDeclineReason(int i);
    
    /**
     * Gets the "AthClearingStat" element
     */
    java.lang.String getAthClearingStat();
    
    /**
     * Gets (as xml) the "AthClearingStat" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.C40Type xgetAthClearingStat();
    
    /**
     * True if has "AthClearingStat" element
     */
    boolean isSetAthClearingStat();
    
    /**
     * Sets the "AthClearingStat" element
     */
    void setAthClearingStat(java.lang.String athClearingStat);
    
    /**
     * Sets (as xml) the "AthClearingStat" element
     */
    void xsetAthClearingStat(com.cibeg.www.esb.common.v6_0.simpletypes.C40Type athClearingStat);
    
    /**
     * Unsets the "AthClearingStat" element
     */
    void unsetAthClearingStat();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.transactions.AuthorizationStatusType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
