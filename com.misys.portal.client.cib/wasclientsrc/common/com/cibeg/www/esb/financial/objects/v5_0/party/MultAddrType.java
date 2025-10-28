/*
 * XML Type:  MultAddrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party;


/**
 * An XML MultAddrType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public interface MultAddrType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MultAddrType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("multaddrtypebb3ftype");
    
    /**
     * Gets the "AddrType" element
     */
    java.lang.String getAddrType();
    
    /**
     * Gets (as xml) the "AddrType" element
     */
    com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType xgetAddrType();
    
    /**
     * True if has "AddrType" element
     */
    boolean isSetAddrType();
    
    /**
     * Sets the "AddrType" element
     */
    void setAddrType(java.lang.String addrType);
    
    /**
     * Sets (as xml) the "AddrType" element
     */
    void xsetAddrType(com.cibeg.www.esb.common.v5_0.enums.AddrTypesEnumType addrType);
    
    /**
     * Unsets the "AddrType" element
     */
    void unsetAddrType();
    
    /**
     * Gets the "AddrLang" element
     */
    com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum getAddrLang();
    
    /**
     * Gets (as xml) the "AddrLang" element
     */
    com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType xgetAddrLang();
    
    /**
     * True if has "AddrLang" element
     */
    boolean isSetAddrLang();
    
    /**
     * Sets the "AddrLang" element
     */
    void setAddrLang(com.cibeg.www.esb.common.v5_0.enums.InitialAddrLangEnumType.Enum addrLang);
    
    /**
     * Sets (as xml) the "AddrLang" element
     */
    void xsetAddrLang(com.cibeg.www.esb.common.v5_0.enums.AddrLangEnumType addrLang);
    
    /**
     * Unsets the "AddrLang" element
     */
    void unsetAddrLang();
    
    /**
     * Gets the "District" element
     */
    java.lang.String getDistrict();
    
    /**
     * Gets (as xml) the "District" element
     */
    org.apache.xmlbeans.XmlString xgetDistrict();
    
    /**
     * True if has "District" element
     */
    boolean isSetDistrict();
    
    /**
     * Sets the "District" element
     */
    void setDistrict(java.lang.String district);
    
    /**
     * Sets (as xml) the "District" element
     */
    void xsetDistrict(org.apache.xmlbeans.XmlString district);
    
    /**
     * Unsets the "District" element
     */
    void unsetDistrict();
    
    /**
     * Gets the "City" element
     */
    java.lang.String getCity();
    
    /**
     * Gets (as xml) the "City" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetCity();
    
    /**
     * True if has "City" element
     */
    boolean isSetCity();
    
    /**
     * Sets the "City" element
     */
    void setCity(java.lang.String city);
    
    /**
     * Sets (as xml) the "City" element
     */
    void xsetCity(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type city);
    
    /**
     * Unsets the "City" element
     */
    void unsetCity();
    
    /**
     * Gets the "ApartmentNumber" element
     */
    java.lang.String getApartmentNumber();
    
    /**
     * Gets (as xml) the "ApartmentNumber" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C40Type xgetApartmentNumber();
    
    /**
     * True if has "ApartmentNumber" element
     */
    boolean isSetApartmentNumber();
    
    /**
     * Sets the "ApartmentNumber" element
     */
    void setApartmentNumber(java.lang.String apartmentNumber);
    
    /**
     * Sets (as xml) the "ApartmentNumber" element
     */
    void xsetApartmentNumber(com.cibeg.www.esb.common.v5_0.simpletypes.C40Type apartmentNumber);
    
    /**
     * Unsets the "ApartmentNumber" element
     */
    void unsetApartmentNumber();
    
    /**
     * Gets the "NearestLandmark" element
     */
    java.lang.String getNearestLandmark();
    
    /**
     * Gets (as xml) the "NearestLandmark" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetNearestLandmark();
    
    /**
     * True if has "NearestLandmark" element
     */
    boolean isSetNearestLandmark();
    
    /**
     * Sets the "NearestLandmark" element
     */
    void setNearestLandmark(java.lang.String nearestLandmark);
    
    /**
     * Sets (as xml) the "NearestLandmark" element
     */
    void xsetNearestLandmark(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type nearestLandmark);
    
    /**
     * Unsets the "NearestLandmark" element
     */
    void unsetNearestLandmark();
    
    /**
     * Gets the "TimeAtAddr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType getTimeAtAddr();
    
    /**
     * True if has "TimeAtAddr" element
     */
    boolean isSetTimeAtAddr();
    
    /**
     * Sets the "TimeAtAddr" element
     */
    void setTimeAtAddr(com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType timeAtAddr);
    
    /**
     * Appends and returns a new empty "TimeAtAddr" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.TimeFrameType addNewTimeAtAddr();
    
    /**
     * Unsets the "TimeAtAddr" element
     */
    void unsetTimeAtAddr();
    
    /**
     * Gets the "Addr1" element
     */
    java.lang.String getAddr1();
    
    /**
     * Gets (as xml) the "Addr1" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr1();
    
    /**
     * True if has "Addr1" element
     */
    boolean isSetAddr1();
    
    /**
     * Sets the "Addr1" element
     */
    void setAddr1(java.lang.String addr1);
    
    /**
     * Sets (as xml) the "Addr1" element
     */
    void xsetAddr1(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr1);
    
    /**
     * Unsets the "Addr1" element
     */
    void unsetAddr1();
    
    /**
     * Gets the "Addr2" element
     */
    java.lang.String getAddr2();
    
    /**
     * Gets (as xml) the "Addr2" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr2();
    
    /**
     * True if has "Addr2" element
     */
    boolean isSetAddr2();
    
    /**
     * Sets the "Addr2" element
     */
    void setAddr2(java.lang.String addr2);
    
    /**
     * Sets (as xml) the "Addr2" element
     */
    void xsetAddr2(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr2);
    
    /**
     * Unsets the "Addr2" element
     */
    void unsetAddr2();
    
    /**
     * Gets the "Addr3" element
     */
    java.lang.String getAddr3();
    
    /**
     * Gets (as xml) the "Addr3" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr3();
    
    /**
     * True if has "Addr3" element
     */
    boolean isSetAddr3();
    
    /**
     * Sets the "Addr3" element
     */
    void setAddr3(java.lang.String addr3);
    
    /**
     * Sets (as xml) the "Addr3" element
     */
    void xsetAddr3(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr3);
    
    /**
     * Unsets the "Addr3" element
     */
    void unsetAddr3();
    
    /**
     * Gets the "Addr4" element
     */
    java.lang.String getAddr4();
    
    /**
     * Gets (as xml) the "Addr4" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr4();
    
    /**
     * True if has "Addr4" element
     */
    boolean isSetAddr4();
    
    /**
     * Sets the "Addr4" element
     */
    void setAddr4(java.lang.String addr4);
    
    /**
     * Sets (as xml) the "Addr4" element
     */
    void xsetAddr4(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr4);
    
    /**
     * Unsets the "Addr4" element
     */
    void unsetAddr4();
    
    /**
     * Gets the "Addr5" element
     */
    java.lang.String getAddr5();
    
    /**
     * Gets (as xml) the "Addr5" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C35Type xgetAddr5();
    
    /**
     * True if has "Addr5" element
     */
    boolean isSetAddr5();
    
    /**
     * Sets the "Addr5" element
     */
    void setAddr5(java.lang.String addr5);
    
    /**
     * Sets (as xml) the "Addr5" element
     */
    void xsetAddr5(com.cibeg.www.esb.common.v5_0.simpletypes.C35Type addr5);
    
    /**
     * Unsets the "Addr5" element
     */
    void unsetAddr5();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.MultAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
