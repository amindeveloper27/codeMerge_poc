/*
 * XML Type:  CustomerInfoType
 * Namespace: http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment
 * Java type: com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment;


/**
 * An XML CustomerInfoType(@http://www.cibeg.com/esb/financial/services/v7.0/cardsfulfilment).
 *
 * This is a complex type.
 */
public interface CustomerInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CustomerInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("customerinfotypeb75btype");
    
    /**
     * Gets the "Title" element
     */
    java.lang.String getTitle();
    
    /**
     * Gets (as xml) the "Title" element
     */
    org.apache.xmlbeans.XmlString xgetTitle();
    
    /**
     * True if has "Title" element
     */
    boolean isSetTitle();
    
    /**
     * Sets the "Title" element
     */
    void setTitle(java.lang.String title);
    
    /**
     * Sets (as xml) the "Title" element
     */
    void xsetTitle(org.apache.xmlbeans.XmlString title);
    
    /**
     * Unsets the "Title" element
     */
    void unsetTitle();
    
    /**
     * Gets the "CustomerName" element
     */
    java.lang.String getCustomerName();
    
    /**
     * Gets (as xml) the "CustomerName" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCustomerName();
    
    /**
     * True if has "CustomerName" element
     */
    boolean isSetCustomerName();
    
    /**
     * Sets the "CustomerName" element
     */
    void setCustomerName(java.lang.String customerName);
    
    /**
     * Sets (as xml) the "CustomerName" element
     */
    void xsetCustomerName(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type customerName);
    
    /**
     * Unsets the "CustomerName" element
     */
    void unsetCustomerName();
    
    /**
     * Gets the "LastName" element
     */
    java.lang.String getLastName();
    
    /**
     * Gets (as xml) the "LastName" element
     */
    org.apache.xmlbeans.XmlString xgetLastName();
    
    /**
     * True if has "LastName" element
     */
    boolean isSetLastName();
    
    /**
     * Sets the "LastName" element
     */
    void setLastName(java.lang.String lastName);
    
    /**
     * Sets (as xml) the "LastName" element
     */
    void xsetLastName(org.apache.xmlbeans.XmlString lastName);
    
    /**
     * Unsets the "LastName" element
     */
    void unsetLastName();
    
    /**
     * Gets the "Nationality" element
     */
    java.lang.String getNationality();
    
    /**
     * Gets (as xml) the "Nationality" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetNationality();
    
    /**
     * True if has "Nationality" element
     */
    boolean isSetNationality();
    
    /**
     * Sets the "Nationality" element
     */
    void setNationality(java.lang.String nationality);
    
    /**
     * Sets (as xml) the "Nationality" element
     */
    void xsetNationality(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type nationality);
    
    /**
     * Unsets the "Nationality" element
     */
    void unsetNationality();
    
    /**
     * Gets the "FirstAddress" element
     */
    java.lang.String getFirstAddress();
    
    /**
     * Gets (as xml) the "FirstAddress" element
     */
    org.apache.xmlbeans.XmlString xgetFirstAddress();
    
    /**
     * True if has "FirstAddress" element
     */
    boolean isSetFirstAddress();
    
    /**
     * Sets the "FirstAddress" element
     */
    void setFirstAddress(java.lang.String firstAddress);
    
    /**
     * Sets (as xml) the "FirstAddress" element
     */
    void xsetFirstAddress(org.apache.xmlbeans.XmlString firstAddress);
    
    /**
     * Unsets the "FirstAddress" element
     */
    void unsetFirstAddress();
    
    /**
     * Gets the "City" element
     */
    java.lang.String getCity();
    
    /**
     * Gets (as xml) the "City" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCity();
    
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
    void xsetCity(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type city);
    
    /**
     * Unsets the "City" element
     */
    void unsetCity();
    
    /**
     * Gets the "SecondAddress" element
     */
    java.lang.String getSecondAddress();
    
    /**
     * Gets (as xml) the "SecondAddress" element
     */
    org.apache.xmlbeans.XmlString xgetSecondAddress();
    
    /**
     * True if has "SecondAddress" element
     */
    boolean isSetSecondAddress();
    
    /**
     * Sets the "SecondAddress" element
     */
    void setSecondAddress(java.lang.String secondAddress);
    
    /**
     * Sets (as xml) the "SecondAddress" element
     */
    void xsetSecondAddress(org.apache.xmlbeans.XmlString secondAddress);
    
    /**
     * Unsets the "SecondAddress" element
     */
    void unsetSecondAddress();
    
    /**
     * Gets the "DateOfBirth" element
     */
    java.util.Calendar getDateOfBirth();
    
    /**
     * Gets (as xml) the "DateOfBirth" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.DateType xgetDateOfBirth();
    
    /**
     * True if has "DateOfBirth" element
     */
    boolean isSetDateOfBirth();
    
    /**
     * Sets the "DateOfBirth" element
     */
    void setDateOfBirth(java.util.Calendar dateOfBirth);
    
    /**
     * Sets (as xml) the "DateOfBirth" element
     */
    void xsetDateOfBirth(com.cibeg.www.esb.common.v7_0.simpletypes.DateType dateOfBirth);
    
    /**
     * Unsets the "DateOfBirth" element
     */
    void unsetDateOfBirth();
    
    /**
     * Gets the "PlaceOfBirth" element
     */
    java.lang.String getPlaceOfBirth();
    
    /**
     * Gets (as xml) the "PlaceOfBirth" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPlaceOfBirth();
    
    /**
     * True if has "PlaceOfBirth" element
     */
    boolean isSetPlaceOfBirth();
    
    /**
     * Sets the "PlaceOfBirth" element
     */
    void setPlaceOfBirth(java.lang.String placeOfBirth);
    
    /**
     * Sets (as xml) the "PlaceOfBirth" element
     */
    void xsetPlaceOfBirth(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type placeOfBirth);
    
    /**
     * Unsets the "PlaceOfBirth" element
     */
    void unsetPlaceOfBirth();
    
    /**
     * Gets the "Gender" element
     */
    java.lang.String getGender();
    
    /**
     * Gets (as xml) the "Gender" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetGender();
    
    /**
     * True if has "Gender" element
     */
    boolean isSetGender();
    
    /**
     * Sets the "Gender" element
     */
    void setGender(java.lang.String gender);
    
    /**
     * Sets (as xml) the "Gender" element
     */
    void xsetGender(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type gender);
    
    /**
     * Unsets the "Gender" element
     */
    void unsetGender();
    
    /**
     * Gets the "MobileNumber" element
     */
    java.lang.String getMobileNumber();
    
    /**
     * Gets (as xml) the "MobileNumber" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetMobileNumber();
    
    /**
     * True if has "MobileNumber" element
     */
    boolean isSetMobileNumber();
    
    /**
     * Sets the "MobileNumber" element
     */
    void setMobileNumber(java.lang.String mobileNumber);
    
    /**
     * Sets (as xml) the "MobileNumber" element
     */
    void xsetMobileNumber(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type mobileNumber);
    
    /**
     * Unsets the "MobileNumber" element
     */
    void unsetMobileNumber();
    
    /**
     * Gets the "PhoneNumber" element
     */
    java.lang.String getPhoneNumber();
    
    /**
     * Gets (as xml) the "PhoneNumber" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetPhoneNumber();
    
    /**
     * True if has "PhoneNumber" element
     */
    boolean isSetPhoneNumber();
    
    /**
     * Sets the "PhoneNumber" element
     */
    void setPhoneNumber(java.lang.String phoneNumber);
    
    /**
     * Sets (as xml) the "PhoneNumber" element
     */
    void xsetPhoneNumber(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type phoneNumber);
    
    /**
     * Unsets the "PhoneNumber" element
     */
    void unsetPhoneNumber();
    
    /**
     * Gets the "Occupation" element
     */
    java.lang.String getOccupation();
    
    /**
     * Gets (as xml) the "Occupation" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetOccupation();
    
    /**
     * True if has "Occupation" element
     */
    boolean isSetOccupation();
    
    /**
     * Sets the "Occupation" element
     */
    void setOccupation(java.lang.String occupation);
    
    /**
     * Sets (as xml) the "Occupation" element
     */
    void xsetOccupation(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type occupation);
    
    /**
     * Unsets the "Occupation" element
     */
    void unsetOccupation();
    
    /**
     * Gets the "Email" element
     */
    java.lang.String getEmail();
    
    /**
     * Gets (as xml) the "Email" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetEmail();
    
    /**
     * True if has "Email" element
     */
    boolean isSetEmail();
    
    /**
     * Sets the "Email" element
     */
    void setEmail(java.lang.String email);
    
    /**
     * Sets (as xml) the "Email" element
     */
    void xsetEmail(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type email);
    
    /**
     * Unsets the "Email" element
     */
    void unsetEmail();
    
    /**
     * Gets the "CurrentJob" element
     */
    java.lang.String getCurrentJob();
    
    /**
     * Gets (as xml) the "CurrentJob" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetCurrentJob();
    
    /**
     * True if has "CurrentJob" element
     */
    boolean isSetCurrentJob();
    
    /**
     * Sets the "CurrentJob" element
     */
    void setCurrentJob(java.lang.String currentJob);
    
    /**
     * Sets (as xml) the "CurrentJob" element
     */
    void xsetCurrentJob(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type currentJob);
    
    /**
     * Unsets the "CurrentJob" element
     */
    void unsetCurrentJob();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType newInstance() {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.services.v7_0.cardsfulfilment.CustomerInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
