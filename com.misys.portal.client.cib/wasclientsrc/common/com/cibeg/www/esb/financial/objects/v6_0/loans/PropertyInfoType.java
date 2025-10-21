/*
 * XML Type:  PropertyInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.loans;


/**
 * An XML PropertyInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/loans).
 *
 * This is a complex type.
 */
public interface PropertyInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PropertyInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("propertyinfotype58bftype");
    
    /**
     * Gets the "PropertyAddr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType getPropertyAddr();
    
    /**
     * True if has "PropertyAddr" element
     */
    boolean isSetPropertyAddr();
    
    /**
     * Sets the "PropertyAddr" element
     */
    void setPropertyAddr(com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType propertyAddr);
    
    /**
     * Appends and returns a new empty "PropertyAddr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.MultAddrType addNewPropertyAddr();
    
    /**
     * Unsets the "PropertyAddr" element
     */
    void unsetPropertyAddr();
    
    /**
     * Gets the "SellingInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.SellingInfoType getSellingInfo();
    
    /**
     * True if has "SellingInfo" element
     */
    boolean isSetSellingInfo();
    
    /**
     * Sets the "SellingInfo" element
     */
    void setSellingInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.SellingInfoType sellingInfo);
    
    /**
     * Appends and returns a new empty "SellingInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.SellingInfoType addNewSellingInfo();
    
    /**
     * Unsets the "SellingInfo" element
     */
    void unsetSellingInfo();
    
    /**
     * Gets the "PropertyType" element
     */
    java.lang.String getPropertyType();
    
    /**
     * Gets (as xml) the "PropertyType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type xgetPropertyType();
    
    /**
     * True if has "PropertyType" element
     */
    boolean isSetPropertyType();
    
    /**
     * Sets the "PropertyType" element
     */
    void setPropertyType(java.lang.String propertyType);
    
    /**
     * Sets (as xml) the "PropertyType" element
     */
    void xsetPropertyType(com.cibeg.www.esb.common.v6_0.simpletypes.NC25Type propertyType);
    
    /**
     * Unsets the "PropertyType" element
     */
    void unsetPropertyType();
    
    /**
     * Gets the "PropertyUnitType" element
     */
    java.lang.String getPropertyUnitType();
    
    /**
     * Gets (as xml) the "PropertyUnitType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetPropertyUnitType();
    
    /**
     * True if has "PropertyUnitType" element
     */
    boolean isSetPropertyUnitType();
    
    /**
     * Sets the "PropertyUnitType" element
     */
    void setPropertyUnitType(java.lang.String propertyUnitType);
    
    /**
     * Sets (as xml) the "PropertyUnitType" element
     */
    void xsetPropertyUnitType(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type propertyUnitType);
    
    /**
     * Unsets the "PropertyUnitType" element
     */
    void unsetPropertyUnitType();
    
    /**
     * Gets the "ConstructionStatus" element
     */
    java.lang.String getConstructionStatus();
    
    /**
     * Gets (as xml) the "ConstructionStatus" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type xgetConstructionStatus();
    
    /**
     * True if has "ConstructionStatus" element
     */
    boolean isSetConstructionStatus();
    
    /**
     * Sets the "ConstructionStatus" element
     */
    void setConstructionStatus(java.lang.String constructionStatus);
    
    /**
     * Sets (as xml) the "ConstructionStatus" element
     */
    void xsetConstructionStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC20Type constructionStatus);
    
    /**
     * Unsets the "ConstructionStatus" element
     */
    void unsetConstructionStatus();
    
    /**
     * Gets the "UtilitiesStatus" element
     */
    java.lang.String getUtilitiesStatus();
    
    /**
     * Gets (as xml) the "UtilitiesStatus" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetUtilitiesStatus();
    
    /**
     * True if has "UtilitiesStatus" element
     */
    boolean isSetUtilitiesStatus();
    
    /**
     * Sets the "UtilitiesStatus" element
     */
    void setUtilitiesStatus(java.lang.String utilitiesStatus);
    
    /**
     * Sets (as xml) the "UtilitiesStatus" element
     */
    void xsetUtilitiesStatus(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type utilitiesStatus);
    
    /**
     * Unsets the "UtilitiesStatus" element
     */
    void unsetUtilitiesStatus();
    
    /**
     * Gets the "SellerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.SellerInfoType getSellerInfo();
    
    /**
     * True if has "SellerInfo" element
     */
    boolean isSetSellerInfo();
    
    /**
     * Sets the "SellerInfo" element
     */
    void setSellerInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.SellerInfoType sellerInfo);
    
    /**
     * Appends and returns a new empty "SellerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.SellerInfoType addNewSellerInfo();
    
    /**
     * Unsets the "SellerInfo" element
     */
    void unsetSellerInfo();
    
    /**
     * Gets the "PropertyAppraisalInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType getPropertyAppraisalInfo();
    
    /**
     * True if has "PropertyAppraisalInfo" element
     */
    boolean isSetPropertyAppraisalInfo();
    
    /**
     * Sets the "PropertyAppraisalInfo" element
     */
    void setPropertyAppraisalInfo(com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType propertyAppraisalInfo);
    
    /**
     * Appends and returns a new empty "PropertyAppraisalInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyAppraisalInfoType addNewPropertyAppraisalInfo();
    
    /**
     * Unsets the "PropertyAppraisalInfo" element
     */
    void unsetPropertyAppraisalInfo();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.loans.PropertyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
