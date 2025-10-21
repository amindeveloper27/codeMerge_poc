/*
 * XML Type:  FatcaPartyInfoDetailsType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML FatcaPartyInfoDetailsType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface FatcaPartyInfoDetailsType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FatcaPartyInfoDetailsType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("fatcapartyinfodetailstypead96type");
    
    /**
     * Gets the "FatcaPrimInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType getFatcaPrimInfo();
    
    /**
     * True if has "FatcaPrimInfo" element
     */
    boolean isSetFatcaPrimInfo();
    
    /**
     * Sets the "FatcaPrimInfo" element
     */
    void setFatcaPrimInfo(com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType fatcaPrimInfo);
    
    /**
     * Appends and returns a new empty "FatcaPrimInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPrimInfoType addNewFatcaPrimInfo();
    
    /**
     * Unsets the "FatcaPrimInfo" element
     */
    void unsetFatcaPrimInfo();
    
    /**
     * Gets the "FatcaExtraInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.FatcaExtraInfoType getFatcaExtraInfo();
    
    /**
     * True if has "FatcaExtraInfo" element
     */
    boolean isSetFatcaExtraInfo();
    
    /**
     * Sets the "FatcaExtraInfo" element
     */
    void setFatcaExtraInfo(com.cibeg.www.esb.financial.objects.v5_5.party.FatcaExtraInfoType fatcaExtraInfo);
    
    /**
     * Appends and returns a new empty "FatcaExtraInfo" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.FatcaExtraInfoType addNewFatcaExtraInfo();
    
    /**
     * Unsets the "FatcaExtraInfo" element
     */
    void unsetFatcaExtraInfo();
    
    /**
     * Gets the "OrgExemptCategory" element
     */
    java.lang.String getOrgExemptCategory();
    
    /**
     * Gets (as xml) the "OrgExemptCategory" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetOrgExemptCategory();
    
    /**
     * True if has "OrgExemptCategory" element
     */
    boolean isSetOrgExemptCategory();
    
    /**
     * Sets the "OrgExemptCategory" element
     */
    void setOrgExemptCategory(java.lang.String orgExemptCategory);
    
    /**
     * Sets (as xml) the "OrgExemptCategory" element
     */
    void xsetOrgExemptCategory(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type orgExemptCategory);
    
    /**
     * Unsets the "OrgExemptCategory" element
     */
    void unsetOrgExemptCategory();
    
    /**
     * Gets the "OrgCategory" element
     */
    java.lang.String getOrgCategory();
    
    /**
     * Gets (as xml) the "OrgCategory" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type xgetOrgCategory();
    
    /**
     * True if has "OrgCategory" element
     */
    boolean isSetOrgCategory();
    
    /**
     * Sets the "OrgCategory" element
     */
    void setOrgCategory(java.lang.String orgCategory);
    
    /**
     * Sets (as xml) the "OrgCategory" element
     */
    void xsetOrgCategory(com.cibeg.www.esb.common.v5_5.simpletypes.NC10Type orgCategory);
    
    /**
     * Unsets the "OrgCategory" element
     */
    void unsetOrgCategory();
    
    /**
     * Gets the "GIIN" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.GIINType getGIIN();
    
    /**
     * True if has "GIIN" element
     */
    boolean isSetGIIN();
    
    /**
     * Sets the "GIIN" element
     */
    void setGIIN(com.cibeg.www.esb.financial.objects.v5_5.party.GIINType giin);
    
    /**
     * Appends and returns a new empty "GIIN" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.GIINType addNewGIIN();
    
    /**
     * Unsets the "GIIN" element
     */
    void unsetGIIN();
    
    /**
     * Gets array of all "StockHolder" elements
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType[] getStockHolderArray();
    
    /**
     * Gets ith "StockHolder" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType getStockHolderArray(int i);
    
    /**
     * Returns number of "StockHolder" element
     */
    int sizeOfStockHolderArray();
    
    /**
     * Sets array of all "StockHolder" element
     */
    void setStockHolderArray(com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType[] stockHolderArray);
    
    /**
     * Sets ith "StockHolder" element
     */
    void setStockHolderArray(int i, com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType stockHolder);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "StockHolder" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType insertNewStockHolder(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "StockHolder" element
     */
    com.cibeg.www.esb.financial.objects.v5_5.party.StockHolderType addNewStockHolder();
    
    /**
     * Removes the ith "StockHolder" element
     */
    void removeStockHolder(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.FatcaPartyInfoDetailsType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
