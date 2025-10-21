/*
 * XML Type:  CollateralInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/loans
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.loans;


/**
 * An XML CollateralInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/loans).
 *
 * This is a complex type.
 */
public interface CollateralInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CollateralInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("collateralinfotypee662type");
    
    /**
     * Gets the "CollateralAddr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType getCollateralAddr();
    
    /**
     * True if has "CollateralAddr" element
     */
    boolean isSetCollateralAddr();
    
    /**
     * Sets the "CollateralAddr" element
     */
    void setCollateralAddr(com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType collateralAddr);
    
    /**
     * Appends and returns a new empty "CollateralAddr" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.MultAddrType addNewCollateralAddr();
    
    /**
     * Unsets the "CollateralAddr" element
     */
    void unsetCollateralAddr();
    
    /**
     * Gets the "CollateralType" element
     */
    java.lang.String getCollateralType();
    
    /**
     * Gets (as xml) the "CollateralType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type xgetCollateralType();
    
    /**
     * True if has "CollateralType" element
     */
    boolean isSetCollateralType();
    
    /**
     * Sets the "CollateralType" element
     */
    void setCollateralType(java.lang.String collateralType);
    
    /**
     * Sets (as xml) the "CollateralType" element
     */
    void xsetCollateralType(com.cibeg.www.esb.common.v7_0.simpletypes.NC25Type collateralType);
    
    /**
     * Unsets the "CollateralType" element
     */
    void unsetCollateralType();
    
    /**
     * Gets the "CollateralUnitType" element
     */
    java.lang.String getCollateralUnitType();
    
    /**
     * Gets (as xml) the "CollateralUnitType" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetCollateralUnitType();
    
    /**
     * True if has "CollateralUnitType" element
     */
    boolean isSetCollateralUnitType();
    
    /**
     * Sets the "CollateralUnitType" element
     */
    void setCollateralUnitType(java.lang.String collateralUnitType);
    
    /**
     * Sets (as xml) the "CollateralUnitType" element
     */
    void xsetCollateralUnitType(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type collateralUnitType);
    
    /**
     * Unsets the "CollateralUnitType" element
     */
    void unsetCollateralUnitType();
    
    /**
     * Gets the "ConstructionStatus" element
     */
    java.lang.String getConstructionStatus();
    
    /**
     * Gets (as xml) the "ConstructionStatus" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetConstructionStatus();
    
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
    void xsetConstructionStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type constructionStatus);
    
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
    com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type xgetUtilitiesStatus();
    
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
    void xsetUtilitiesStatus(com.cibeg.www.esb.common.v7_0.simpletypes.NC10Type utilitiesStatus);
    
    /**
     * Unsets the "UtilitiesStatus" element
     */
    void unsetUtilitiesStatus();
    
    /**
     * Gets the "OwnerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.OwnerInfoType getOwnerInfo();
    
    /**
     * True if has "OwnerInfo" element
     */
    boolean isSetOwnerInfo();
    
    /**
     * Sets the "OwnerInfo" element
     */
    void setOwnerInfo(com.cibeg.www.esb.financial.objects.v7_0.loans.OwnerInfoType ownerInfo);
    
    /**
     * Appends and returns a new empty "OwnerInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.OwnerInfoType addNewOwnerInfo();
    
    /**
     * Unsets the "OwnerInfo" element
     */
    void unsetOwnerInfo();
    
    /**
     * Gets the "DevCode" element
     */
    java.lang.String getDevCode();
    
    /**
     * Gets (as xml) the "DevCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetDevCode();
    
    /**
     * True if has "DevCode" element
     */
    boolean isSetDevCode();
    
    /**
     * Sets the "DevCode" element
     */
    void setDevCode(java.lang.String devCode);
    
    /**
     * Sets (as xml) the "DevCode" element
     */
    void xsetDevCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type devCode);
    
    /**
     * Unsets the "DevCode" element
     */
    void unsetDevCode();
    
    /**
     * Gets the "CompCode" element
     */
    java.lang.String getCompCode();
    
    /**
     * Gets (as xml) the "CompCode" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type xgetCompCode();
    
    /**
     * True if has "CompCode" element
     */
    boolean isSetCompCode();
    
    /**
     * Sets the "CompCode" element
     */
    void setCompCode(java.lang.String compCode);
    
    /**
     * Sets (as xml) the "CompCode" element
     */
    void xsetCompCode(com.cibeg.www.esb.common.v7_0.simpletypes.NC4Type compCode);
    
    /**
     * Unsets the "CompCode" element
     */
    void unsetCompCode();
    
    /**
     * Gets the "PropertyAppraisalInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PropertyAppraisalInfoType getPropertyAppraisalInfo();
    
    /**
     * True if has "PropertyAppraisalInfo" element
     */
    boolean isSetPropertyAppraisalInfo();
    
    /**
     * Sets the "PropertyAppraisalInfo" element
     */
    void setPropertyAppraisalInfo(com.cibeg.www.esb.financial.objects.v7_0.loans.PropertyAppraisalInfoType propertyAppraisalInfo);
    
    /**
     * Appends and returns a new empty "PropertyAppraisalInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PropertyAppraisalInfoType addNewPropertyAppraisalInfo();
    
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
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.loans.CollateralInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
