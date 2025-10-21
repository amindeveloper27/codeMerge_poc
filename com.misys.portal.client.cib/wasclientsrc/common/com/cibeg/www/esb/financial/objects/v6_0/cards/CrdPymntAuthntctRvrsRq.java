/*
 * XML Type:  CrdPymntAuthntctRvrsRq
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/cards
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.cards;


/**
 * An XML CrdPymntAuthntctRvrsRq(@http://www.cibeg.com/esb/financial/objects/v6.0/cards).
 *
 * This is a complex type.
 */
public interface CrdPymntAuthntctRvrsRq extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CrdPymntAuthntctRvrsRq.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("crdpymntauthntctrvrsrq365atype");
    
    /**
     * Gets the "CardIdent" element
     */
    java.lang.String getCardIdent();
    
    /**
     * Gets (as xml) the "CardIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCardIdent();
    
    /**
     * Sets the "CardIdent" element
     */
    void setCardIdent(java.lang.String cardIdent);
    
    /**
     * Sets (as xml) the "CardIdent" element
     */
    void xsetCardIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cardIdent);
    
    /**
     * Gets the "FeesAmount" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getFeesAmount();
    
    /**
     * Sets the "FeesAmount" element
     */
    void setFeesAmount(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType feesAmount);
    
    /**
     * Appends and returns a new empty "FeesAmount" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewFeesAmount();
    
    /**
     * Gets the "TransactionAmount" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType getTransactionAmount();
    
    /**
     * Sets the "TransactionAmount" element
     */
    void setTransactionAmount(com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType transactionAmount);
    
    /**
     * Appends and returns a new empty "TransactionAmount" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.CurAmtType addNewTransactionAmount();
    
    /**
     * Gets the "SystemTraceAuditNo" element
     */
    java.lang.String getSystemTraceAuditNo();
    
    /**
     * Gets (as xml) the "SystemTraceAuditNo" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetSystemTraceAuditNo();
    
    /**
     * Sets the "SystemTraceAuditNo" element
     */
    void setSystemTraceAuditNo(java.lang.String systemTraceAuditNo);
    
    /**
     * Sets (as xml) the "SystemTraceAuditNo" element
     */
    void xsetSystemTraceAuditNo(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type systemTraceAuditNo);
    
    /**
     * Gets the "CardAcceptorTerminalId" element
     */
    java.lang.String getCardAcceptorTerminalId();
    
    /**
     * Gets (as xml) the "CardAcceptorTerminalId" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC8Type xgetCardAcceptorTerminalId();
    
    /**
     * Sets the "CardAcceptorTerminalId" element
     */
    void setCardAcceptorTerminalId(java.lang.String cardAcceptorTerminalId);
    
    /**
     * Sets (as xml) the "CardAcceptorTerminalId" element
     */
    void xsetCardAcceptorTerminalId(com.cibeg.www.esb.common.v6_0.simpletypes.NC8Type cardAcceptorTerminalId);
    
    /**
     * Gets the "CardAcceptorIdentificationCode" element
     */
    java.lang.String getCardAcceptorIdentificationCode();
    
    /**
     * Gets (as xml) the "CardAcceptorIdentificationCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type xgetCardAcceptorIdentificationCode();
    
    /**
     * Sets the "CardAcceptorIdentificationCode" element
     */
    void setCardAcceptorIdentificationCode(java.lang.String cardAcceptorIdentificationCode);
    
    /**
     * Sets (as xml) the "CardAcceptorIdentificationCode" element
     */
    void xsetCardAcceptorIdentificationCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC15Type cardAcceptorIdentificationCode);
    
    /**
     * Gets the "PersonalIdentificationNumberData" element
     */
    java.lang.String getPersonalIdentificationNumberData();
    
    /**
     * Gets (as xml) the "PersonalIdentificationNumberData" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC8Type xgetPersonalIdentificationNumberData();
    
    /**
     * Sets the "PersonalIdentificationNumberData" element
     */
    void setPersonalIdentificationNumberData(java.lang.String personalIdentificationNumberData);
    
    /**
     * Sets (as xml) the "PersonalIdentificationNumberData" element
     */
    void xsetPersonalIdentificationNumberData(com.cibeg.www.esb.common.v6_0.simpletypes.NC8Type personalIdentificationNumberData);
    
    /**
     * Gets the "AuthenticationID" element
     */
    java.lang.String getAuthenticationID();
    
    /**
     * Gets (as xml) the "AuthenticationID" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type xgetAuthenticationID();
    
    /**
     * True if has "AuthenticationID" element
     */
    boolean isSetAuthenticationID();
    
    /**
     * Sets the "AuthenticationID" element
     */
    void setAuthenticationID(java.lang.String authenticationID);
    
    /**
     * Sets (as xml) the "AuthenticationID" element
     */
    void xsetAuthenticationID(com.cibeg.www.esb.common.v6_0.simpletypes.NC6Type authenticationID);
    
    /**
     * Unsets the "AuthenticationID" element
     */
    void unsetAuthenticationID();
    
    /**
     * Gets the "AuthenticationDate" element
     */
    java.lang.String getAuthenticationDate();
    
    /**
     * Gets (as xml) the "AuthenticationDate" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC8Type xgetAuthenticationDate();
    
    /**
     * Sets the "AuthenticationDate" element
     */
    void setAuthenticationDate(java.lang.String authenticationDate);
    
    /**
     * Sets (as xml) the "AuthenticationDate" element
     */
    void xsetAuthenticationDate(com.cibeg.www.esb.common.v6_0.simpletypes.NC8Type authenticationDate);
    
    /**
     * Gets the "OrgRef" element
     */
    java.lang.String getOrgRef();
    
    /**
     * Gets (as xml) the "OrgRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetOrgRef();
    
    /**
     * True if has "OrgRef" element
     */
    boolean isSetOrgRef();
    
    /**
     * Sets the "OrgRef" element
     */
    void setOrgRef(java.lang.String orgRef);
    
    /**
     * Sets (as xml) the "OrgRef" element
     */
    void xsetOrgRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type orgRef);
    
    /**
     * Unsets the "OrgRef" element
     */
    void unsetOrgRef();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.cards.CrdPymntAuthntctRvrsRq) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
