/*
 * XML Type:  MatchedRecordsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/creditrating
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.creditrating;


/**
 * An XML MatchedRecordsType(@http://www.cibeg.com/esb/financial/objects/v6.0/creditrating).
 *
 * This is a complex type.
 */
public interface MatchedRecordsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MatchedRecordsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("matchedrecordstypec45ftype");
    
    /**
     * Gets the "Name" element
     */
    java.lang.String getName();
    
    /**
     * Gets (as xml) the "Name" element
     */
    org.apache.xmlbeans.XmlString xgetName();
    
    /**
     * Sets the "Name" element
     */
    void setName(java.lang.String name);
    
    /**
     * Sets (as xml) the "Name" element
     */
    void xsetName(org.apache.xmlbeans.XmlString name);
    
    /**
     * Gets the "ConfidenceScore" element
     */
    java.lang.String getConfidenceScore();
    
    /**
     * Gets (as xml) the "ConfidenceScore" element
     */
    org.apache.xmlbeans.XmlString xgetConfidenceScore();
    
    /**
     * Sets the "ConfidenceScore" element
     */
    void setConfidenceScore(java.lang.String confidenceScore);
    
    /**
     * Sets (as xml) the "ConfidenceScore" element
     */
    void xsetConfidenceScore(org.apache.xmlbeans.XmlString confidenceScore);
    
    /**
     * Gets the "LegalIdentList" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentListType getLegalIdentList();
    
    /**
     * True if has "LegalIdentList" element
     */
    boolean isSetLegalIdentList();
    
    /**
     * Sets the "LegalIdentList" element
     */
    void setLegalIdentList(com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentListType legalIdentList);
    
    /**
     * Appends and returns a new empty "LegalIdentList" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.creditrating.LegalIdentListType addNewLegalIdentList();
    
    /**
     * Unsets the "LegalIdentList" element
     */
    void unsetLegalIdentList();
    
    /**
     * Gets the "SurrogateList" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateListType getSurrogateList();
    
    /**
     * True if has "SurrogateList" element
     */
    boolean isSetSurrogateList();
    
    /**
     * Sets the "SurrogateList" element
     */
    void setSurrogateList(com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateListType surrogateList);
    
    /**
     * Appends and returns a new empty "SurrogateList" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.creditrating.SurrogateListType addNewSurrogateList();
    
    /**
     * Unsets the "SurrogateList" element
     */
    void unsetSurrogateList();
    
    /**
     * Gets the "ApplicationNum" element
     */
    java.lang.String getApplicationNum();
    
    /**
     * Gets (as xml) the "ApplicationNum" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type xgetApplicationNum();
    
    /**
     * True if has "ApplicationNum" element
     */
    boolean isSetApplicationNum();
    
    /**
     * Sets the "ApplicationNum" element
     */
    void setApplicationNum(java.lang.String applicationNum);
    
    /**
     * Sets (as xml) the "ApplicationNum" element
     */
    void xsetApplicationNum(com.cibeg.www.esb.common.v6_0.simpletypes.NC16Type applicationNum);
    
    /**
     * Unsets the "ApplicationNum" element
     */
    void unsetApplicationNum();
    
    /**
     * Gets the "ApplicationDt" element
     */
    java.lang.String getApplicationDt();
    
    /**
     * Gets (as xml) the "ApplicationDt" element
     */
    org.apache.xmlbeans.XmlString xgetApplicationDt();
    
    /**
     * True if has "ApplicationDt" element
     */
    boolean isSetApplicationDt();
    
    /**
     * Sets the "ApplicationDt" element
     */
    void setApplicationDt(java.lang.String applicationDt);
    
    /**
     * Sets (as xml) the "ApplicationDt" element
     */
    void xsetApplicationDt(org.apache.xmlbeans.XmlString applicationDt);
    
    /**
     * Unsets the "ApplicationDt" element
     */
    void unsetApplicationDt();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.creditrating.MatchedRecordsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
