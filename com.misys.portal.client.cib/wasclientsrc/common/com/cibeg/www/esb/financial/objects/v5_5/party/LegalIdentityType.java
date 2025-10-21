/*
 * XML Type:  LegalIdentityType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML LegalIdentityType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface LegalIdentityType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LegalIdentityType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("legalidentitytypec668type");
    
    /**
     * Gets the "LegalIdentType" element
     */
    java.lang.String getLegalIdentType();
    
    /**
     * Gets (as xml) the "LegalIdentType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType xgetLegalIdentType();
    
    /**
     * Sets the "LegalIdentType" element
     */
    void setLegalIdentType(java.lang.String legalIdentType);
    
    /**
     * Sets (as xml) the "LegalIdentType" element
     */
    void xsetLegalIdentType(com.cibeg.www.esb.common.v5_5.enums.LegalSelKeysEnumType legalIdentType);
    
    /**
     * Gets the "LegalIdentValue" element
     */
    java.lang.String getLegalIdentValue();
    
    /**
     * Gets (as xml) the "LegalIdentValue" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.C35Type xgetLegalIdentValue();
    
    /**
     * Sets the "LegalIdentValue" element
     */
    void setLegalIdentValue(java.lang.String legalIdentValue);
    
    /**
     * Sets (as xml) the "LegalIdentValue" element
     */
    void xsetLegalIdentValue(com.cibeg.www.esb.common.v5_5.simpletypes.C35Type legalIdentValue);
    
    /**
     * Gets the "LegalIdentIssueDt" element
     */
    java.util.Calendar getLegalIdentIssueDt();
    
    /**
     * Gets (as xml) the "LegalIdentIssueDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetLegalIdentIssueDt();
    
    /**
     * True if has "LegalIdentIssueDt" element
     */
    boolean isSetLegalIdentIssueDt();
    
    /**
     * Sets the "LegalIdentIssueDt" element
     */
    void setLegalIdentIssueDt(java.util.Calendar legalIdentIssueDt);
    
    /**
     * Sets (as xml) the "LegalIdentIssueDt" element
     */
    void xsetLegalIdentIssueDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType legalIdentIssueDt);
    
    /**
     * Unsets the "LegalIdentIssueDt" element
     */
    void unsetLegalIdentIssueDt();
    
    /**
     * Gets the "LegalIdentExpDt" element
     */
    java.util.Calendar getLegalIdentExpDt();
    
    /**
     * Gets (as xml) the "LegalIdentExpDt" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.DateType xgetLegalIdentExpDt();
    
    /**
     * True if has "LegalIdentExpDt" element
     */
    boolean isSetLegalIdentExpDt();
    
    /**
     * Sets the "LegalIdentExpDt" element
     */
    void setLegalIdentExpDt(java.util.Calendar legalIdentExpDt);
    
    /**
     * Sets (as xml) the "LegalIdentExpDt" element
     */
    void xsetLegalIdentExpDt(com.cibeg.www.esb.common.v5_5.simpletypes.DateType legalIdentExpDt);
    
    /**
     * Unsets the "LegalIdentExpDt" element
     */
    void unsetLegalIdentExpDt();
    
    /**
     * Gets the "NameOnCard" element
     */
    java.lang.String getNameOnCard();
    
    /**
     * Gets (as xml) the "NameOnCard" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type xgetNameOnCard();
    
    /**
     * True if has "NameOnCard" element
     */
    boolean isSetNameOnCard();
    
    /**
     * Sets the "NameOnCard" element
     */
    void setNameOnCard(java.lang.String nameOnCard);
    
    /**
     * Sets (as xml) the "NameOnCard" element
     */
    void xsetNameOnCard(com.cibeg.www.esb.common.v5_5.simpletypes.NC100Type nameOnCard);
    
    /**
     * Unsets the "NameOnCard" element
     */
    void unsetNameOnCard();
    
    /**
     * Gets the "LegalIdentIssueAuthority" element
     */
    java.lang.String getLegalIdentIssueAuthority();
    
    /**
     * Gets (as xml) the "LegalIdentIssueAuthority" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetLegalIdentIssueAuthority();
    
    /**
     * True if has "LegalIdentIssueAuthority" element
     */
    boolean isSetLegalIdentIssueAuthority();
    
    /**
     * Sets the "LegalIdentIssueAuthority" element
     */
    void setLegalIdentIssueAuthority(java.lang.String legalIdentIssueAuthority);
    
    /**
     * Sets (as xml) the "LegalIdentIssueAuthority" element
     */
    void xsetLegalIdentIssueAuthority(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type legalIdentIssueAuthority);
    
    /**
     * Unsets the "LegalIdentIssueAuthority" element
     */
    void unsetLegalIdentIssueAuthority();
    
    /**
     * Gets the "RefugeeIDFlag" element
     */
    java.lang.String getRefugeeIDFlag();
    
    /**
     * Gets (as xml) the "RefugeeIDFlag" element
     */
    org.apache.xmlbeans.XmlString xgetRefugeeIDFlag();
    
    /**
     * True if has "RefugeeIDFlag" element
     */
    boolean isSetRefugeeIDFlag();
    
    /**
     * Sets the "RefugeeIDFlag" element
     */
    void setRefugeeIDFlag(java.lang.String refugeeIDFlag);
    
    /**
     * Sets (as xml) the "RefugeeIDFlag" element
     */
    void xsetRefugeeIDFlag(org.apache.xmlbeans.XmlString refugeeIDFlag);
    
    /**
     * Unsets the "RefugeeIDFlag" element
     */
    void unsetRefugeeIDFlag();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.LegalIdentityType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
