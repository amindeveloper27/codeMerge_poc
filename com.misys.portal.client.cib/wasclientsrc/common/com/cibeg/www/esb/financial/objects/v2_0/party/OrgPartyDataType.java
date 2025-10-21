/*
 * XML Type:  OrgPartyDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v2.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v2_0.party;


/**
 * An XML OrgPartyDataType(@http://www.cibeg.com/esb/financial/objects/v2.0/party).
 *
 * This is a complex type.
 */
public interface OrgPartyDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(OrgPartyDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2BCB3512C06F8173D55064216F086076").resolveHandle("orgpartydatatype99e7type");
    
    /**
     * Gets the "OrgRegNo" element
     */
    java.lang.String getOrgRegNo();
    
    /**
     * Gets (as xml) the "OrgRegNo" element
     */
    com.cibeg.www.esb.common.v2_0.simpletypes.C20Type xgetOrgRegNo();
    
    /**
     * True if has "OrgRegNo" element
     */
    boolean isSetOrgRegNo();
    
    /**
     * Sets the "OrgRegNo" element
     */
    void setOrgRegNo(java.lang.String orgRegNo);
    
    /**
     * Sets (as xml) the "OrgRegNo" element
     */
    void xsetOrgRegNo(com.cibeg.www.esb.common.v2_0.simpletypes.C20Type orgRegNo);
    
    /**
     * Unsets the "OrgRegNo" element
     */
    void unsetOrgRegNo();
    
    /**
     * Gets the "OrgRegIssueDt" element
     */
    java.lang.String getOrgRegIssueDt();
    
    /**
     * Gets (as xml) the "OrgRegIssueDt" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType xgetOrgRegIssueDt();
    
    /**
     * True if has "OrgRegIssueDt" element
     */
    boolean isSetOrgRegIssueDt();
    
    /**
     * Sets the "OrgRegIssueDt" element
     */
    void setOrgRegIssueDt(java.lang.String orgRegIssueDt);
    
    /**
     * Sets (as xml) the "OrgRegIssueDt" element
     */
    void xsetOrgRegIssueDt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType orgRegIssueDt);
    
    /**
     * Unsets the "OrgRegIssueDt" element
     */
    void unsetOrgRegIssueDt();
    
    /**
     * Gets the "OrgRegExpDt" element
     */
    java.lang.String getOrgRegExpDt();
    
    /**
     * Gets (as xml) the "OrgRegExpDt" element
     */
    com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType xgetOrgRegExpDt();
    
    /**
     * True if has "OrgRegExpDt" element
     */
    boolean isSetOrgRegExpDt();
    
    /**
     * Sets the "OrgRegExpDt" element
     */
    void setOrgRegExpDt(java.lang.String orgRegExpDt);
    
    /**
     * Sets (as xml) the "OrgRegExpDt" element
     */
    void xsetOrgRegExpDt(com.cibeg.www.esb.financial.objects.v2_0.commontypes.ExpiryDateType orgRegExpDt);
    
    /**
     * Unsets the "OrgRegExpDt" element
     */
    void unsetOrgRegExpDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v2_0.party.OrgPartyDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
