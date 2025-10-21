/*
 * XML Type:  AcctLegalRepresentativeInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment;


/**
 * An XML AcctLegalRepresentativeInfoType(@http://www.cibeg.com/esb/financial/services/v5.0/currentaccountfulfilment).
 *
 * This is a complex type.
 */
public interface AcctLegalRepresentativeInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(AcctLegalRepresentativeInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sA1F2F46D92D91088900AEE9E60C709A8").resolveHandle("acctlegalrepresentativeinfotypeed45type");
    
    /**
     * Gets the "RepresentativeIdent" element
     */
    java.lang.String getRepresentativeIdent();
    
    /**
     * Gets (as xml) the "RepresentativeIdent" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type xgetRepresentativeIdent();
    
    /**
     * Sets the "RepresentativeIdent" element
     */
    void setRepresentativeIdent(java.lang.String representativeIdent);
    
    /**
     * Sets (as xml) the "RepresentativeIdent" element
     */
    void xsetRepresentativeIdent(com.cibeg.www.esb.common.v5_0.simpletypes.NC36Type representativeIdent);
    
    /**
     * Gets the "RepresentativeName" element
     */
    java.lang.String getRepresentativeName();
    
    /**
     * Gets (as xml) the "RepresentativeName" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type xgetRepresentativeName();
    
    /**
     * True if has "RepresentativeName" element
     */
    boolean isSetRepresentativeName();
    
    /**
     * Sets the "RepresentativeName" element
     */
    void setRepresentativeName(java.lang.String representativeName);
    
    /**
     * Sets (as xml) the "RepresentativeName" element
     */
    void xsetRepresentativeName(com.cibeg.www.esb.common.v5_0.simpletypes.NC255Type representativeName);
    
    /**
     * Unsets the "RepresentativeName" element
     */
    void unsetRepresentativeName();
    
    /**
     * Gets the "RepresentativeType" element
     */
    com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType getRepresentativeType();
    
    /**
     * True if has "RepresentativeType" element
     */
    boolean isSetRepresentativeType();
    
    /**
     * Sets the "RepresentativeType" element
     */
    void setRepresentativeType(com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType representativeType);
    
    /**
     * Appends and returns a new empty "RepresentativeType" element
     */
    com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.RepresentativeTypeType addNewRepresentativeType();
    
    /**
     * Unsets the "RepresentativeType" element
     */
    void unsetRepresentativeType();
    
    /**
     * Gets the "LegalIdent" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes getLegalIdent();
    
    /**
     * True if has "LegalIdent" element
     */
    boolean isSetLegalIdent();
    
    /**
     * Sets the "LegalIdent" element
     */
    void setLegalIdent(com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes legalIdent);
    
    /**
     * Appends and returns a new empty "LegalIdent" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.LegalSelKeyTypes addNewLegalIdent();
    
    /**
     * Unsets the "LegalIdent" element
     */
    void unsetLegalIdent();
    
    /**
     * Gets the "IssueDt" element
     */
    java.util.Calendar getIssueDt();
    
    /**
     * Gets (as xml) the "IssueDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetIssueDt();
    
    /**
     * True if has "IssueDt" element
     */
    boolean isSetIssueDt();
    
    /**
     * Sets the "IssueDt" element
     */
    void setIssueDt(java.util.Calendar issueDt);
    
    /**
     * Sets (as xml) the "IssueDt" element
     */
    void xsetIssueDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType issueDt);
    
    /**
     * Unsets the "IssueDt" element
     */
    void unsetIssueDt();
    
    /**
     * Gets the "ExpDt" element
     */
    java.util.Calendar getExpDt();
    
    /**
     * Gets (as xml) the "ExpDt" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.DateType xgetExpDt();
    
    /**
     * True if has "ExpDt" element
     */
    boolean isSetExpDt();
    
    /**
     * Sets the "ExpDt" element
     */
    void setExpDt(java.util.Calendar expDt);
    
    /**
     * Sets (as xml) the "ExpDt" element
     */
    void xsetExpDt(com.cibeg.www.esb.common.v5_0.simpletypes.DateType expDt);
    
    /**
     * Unsets the "ExpDt" element
     */
    void unsetExpDt();
    
    /**
     * Gets the "Duration" element
     */
    java.lang.String getDuration();
    
    /**
     * Gets (as xml) the "Duration" element
     */
    com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType xgetDuration();
    
    /**
     * True if has "Duration" element
     */
    boolean isSetDuration();
    
    /**
     * Sets the "Duration" element
     */
    void setDuration(java.lang.String duration);
    
    /**
     * Sets (as xml) the "Duration" element
     */
    void xsetDuration(com.cibeg.www.esb.common.v5_0.enums.DelegateDurationOpenEnumType duration);
    
    /**
     * Unsets the "Duration" element
     */
    void unsetDuration();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType newInstance() {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v5_0.currentaccountfulfilment.AcctLegalRepresentativeInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
