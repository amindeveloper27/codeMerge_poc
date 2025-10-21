/*
 * XML Type:  PhoneListType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML PhoneListType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface PhoneListType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PhoneListType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("phonelisttypec23dtype");
    
    /**
     * Gets the "CountryCode" element
     */
    java.lang.String getCountryCode();
    
    /**
     * Gets (as xml) the "CountryCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.CountryCodeType xgetCountryCode();
    
    /**
     * True if has "CountryCode" element
     */
    boolean isSetCountryCode();
    
    /**
     * Sets the "CountryCode" element
     */
    void setCountryCode(java.lang.String countryCode);
    
    /**
     * Sets (as xml) the "CountryCode" element
     */
    void xsetCountryCode(com.cibeg.www.esb.common.v5_5.simpletypes.CountryCodeType countryCode);
    
    /**
     * Unsets the "CountryCode" element
     */
    void unsetCountryCode();
    
    /**
     * Gets the "CityCode" element
     */
    java.lang.String getCityCode();
    
    /**
     * Gets (as xml) the "CityCode" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.CityCodeType xgetCityCode();
    
    /**
     * True if has "CityCode" element
     */
    boolean isSetCityCode();
    
    /**
     * Sets the "CityCode" element
     */
    void setCityCode(java.lang.String cityCode);
    
    /**
     * Sets (as xml) the "CityCode" element
     */
    void xsetCityCode(com.cibeg.www.esb.common.v5_5.simpletypes.CityCodeType cityCode);
    
    /**
     * Unsets the "CityCode" element
     */
    void unsetCityCode();
    
    /**
     * Gets the "ExtNum" element
     */
    java.lang.String getExtNum();
    
    /**
     * Gets (as xml) the "ExtNum" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.ExtNumType xgetExtNum();
    
    /**
     * True if has "ExtNum" element
     */
    boolean isSetExtNum();
    
    /**
     * Sets the "ExtNum" element
     */
    void setExtNum(java.lang.String extNum);
    
    /**
     * Sets (as xml) the "ExtNum" element
     */
    void xsetExtNum(com.cibeg.www.esb.common.v5_5.simpletypes.ExtNumType extNum);
    
    /**
     * Unsets the "ExtNum" element
     */
    void unsetExtNum();
    
    /**
     * Gets the "FullNameEn" element
     */
    java.lang.String getFullNameEn();
    
    /**
     * Gets (as xml) the "FullNameEn" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.FullNameEnType xgetFullNameEn();
    
    /**
     * True if has "FullNameEn" element
     */
    boolean isSetFullNameEn();
    
    /**
     * Sets the "FullNameEn" element
     */
    void setFullNameEn(java.lang.String fullNameEn);
    
    /**
     * Sets (as xml) the "FullNameEn" element
     */
    void xsetFullNameEn(com.cibeg.www.esb.common.v5_5.simpletypes.FullNameEnType fullNameEn);
    
    /**
     * Unsets the "FullNameEn" element
     */
    void unsetFullNameEn();
    
    /**
     * Gets the "ContactValue" element
     */
    java.lang.String getContactValue();
    
    /**
     * Gets (as xml) the "ContactValue" element
     */
    org.apache.xmlbeans.XmlString xgetContactValue();
    
    /**
     * True if has "ContactValue" element
     */
    boolean isSetContactValue();
    
    /**
     * Sets the "ContactValue" element
     */
    void setContactValue(java.lang.String contactValue);
    
    /**
     * Sets (as xml) the "ContactValue" element
     */
    void xsetContactValue(org.apache.xmlbeans.XmlString contactValue);
    
    /**
     * Unsets the "ContactValue" element
     */
    void unsetContactValue();
    
    /**
     * Gets the "ContactType" element
     */
    java.lang.String getContactType();
    
    /**
     * Gets (as xml) the "ContactType" element
     */
    com.cibeg.www.esb.common.v5_5.enums.ContactTypeOpenEnumType xgetContactType();
    
    /**
     * True if has "ContactType" element
     */
    boolean isSetContactType();
    
    /**
     * Sets the "ContactType" element
     */
    void setContactType(java.lang.String contactType);
    
    /**
     * Sets (as xml) the "ContactType" element
     */
    void xsetContactType(com.cibeg.www.esb.common.v5_5.enums.ContactTypeOpenEnumType contactType);
    
    /**
     * Unsets the "ContactType" element
     */
    void unsetContactType();
    
    /**
     * Gets the "IsPrimary" element
     */
    boolean getIsPrimary();
    
    /**
     * Gets (as xml) the "IsPrimary" element
     */
    org.apache.xmlbeans.XmlBoolean xgetIsPrimary();
    
    /**
     * True if has "IsPrimary" element
     */
    boolean isSetIsPrimary();
    
    /**
     * Sets the "IsPrimary" element
     */
    void setIsPrimary(boolean isPrimary);
    
    /**
     * Sets (as xml) the "IsPrimary" element
     */
    void xsetIsPrimary(org.apache.xmlbeans.XmlBoolean isPrimary);
    
    /**
     * Unsets the "IsPrimary" element
     */
    void unsetIsPrimary();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.PhoneListType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
