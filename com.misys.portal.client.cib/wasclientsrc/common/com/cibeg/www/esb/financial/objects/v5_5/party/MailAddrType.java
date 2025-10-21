/*
 * XML Type:  MailAddrType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.5/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_5.party;


/**
 * An XML MailAddrType(@http://www.cibeg.com/esb/financial/objects/v5.5/party).
 *
 * This is a complex type.
 */
public interface MailAddrType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(MailAddrType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sF9BD7EE40E464D4B68B112811027DCEA").resolveHandle("mailaddrtype55cbtype");
    
    /**
     * Gets array of all "Address" elements
     */
    java.lang.String[] getAddressArray();
    
    /**
     * Gets ith "Address" element
     */
    java.lang.String getAddressArray(int i);
    
    /**
     * Gets (as xml) array of all "Address" elements
     */
    org.apache.xmlbeans.XmlString[] xgetAddressArray();
    
    /**
     * Gets (as xml) ith "Address" element
     */
    org.apache.xmlbeans.XmlString xgetAddressArray(int i);
    
    /**
     * Returns number of "Address" element
     */
    int sizeOfAddressArray();
    
    /**
     * Sets array of all "Address" element
     */
    void setAddressArray(java.lang.String[] addressArray);
    
    /**
     * Sets ith "Address" element
     */
    void setAddressArray(int i, java.lang.String address);
    
    /**
     * Sets (as xml) array of all "Address" element
     */
    void xsetAddressArray(org.apache.xmlbeans.XmlString[] addressArray);
    
    /**
     * Sets (as xml) ith "Address" element
     */
    void xsetAddressArray(int i, org.apache.xmlbeans.XmlString address);
    
    /**
     * Inserts the value as the ith "Address" element
     */
    void insertAddress(int i, java.lang.String address);
    
    /**
     * Appends the value as the last "Address" element
     */
    void addAddress(java.lang.String address);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Address" element
     */
    org.apache.xmlbeans.XmlString insertNewAddress(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Address" element
     */
    org.apache.xmlbeans.XmlString addNewAddress();
    
    /**
     * Removes the ith "Address" element
     */
    void removeAddress(int i);
    
    /**
     * Gets the "District" element
     */
    java.lang.String getDistrict();
    
    /**
     * Gets (as xml) the "District" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type xgetDistrict();
    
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
    void xsetDistrict(com.cibeg.www.esb.common.v5_5.simpletypes.NC3Type district);
    
    /**
     * Unsets the "District" element
     */
    void unsetDistrict();
    
    /**
     * Gets the "Country" element
     */
    java.lang.String getCountry();
    
    /**
     * Gets (as xml) the "Country" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type xgetCountry();
    
    /**
     * True if has "Country" element
     */
    boolean isSetCountry();
    
    /**
     * Sets the "Country" element
     */
    void setCountry(java.lang.String country);
    
    /**
     * Sets (as xml) the "Country" element
     */
    void xsetCountry(com.cibeg.www.esb.common.v5_5.simpletypes.NC9Type country);
    
    /**
     * Unsets the "Country" element
     */
    void unsetCountry();
    
    /**
     * Gets the "ZIP" element
     */
    java.lang.String getZIP();
    
    /**
     * Gets (as xml) the "ZIP" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type xgetZIP();
    
    /**
     * True if has "ZIP" element
     */
    boolean isSetZIP();
    
    /**
     * Sets the "ZIP" element
     */
    void setZIP(java.lang.String zip);
    
    /**
     * Sets (as xml) the "ZIP" element
     */
    void xsetZIP(com.cibeg.www.esb.common.v5_5.simpletypes.NC30Type zip);
    
    /**
     * Unsets the "ZIP" element
     */
    void unsetZIP();
    
    /**
     * Gets the "City" element
     */
    java.lang.String getCity();
    
    /**
     * Gets (as xml) the "City" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type xgetCity();
    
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
    void xsetCity(com.cibeg.www.esb.common.v5_5.simpletypes.NC60Type city);
    
    /**
     * Unsets the "City" element
     */
    void unsetCity();
    
    /**
     * Gets array of all "Email" elements
     */
    java.lang.String[] getEmailArray();
    
    /**
     * Gets ith "Email" element
     */
    java.lang.String getEmailArray(int i);
    
    /**
     * Gets (as xml) array of all "Email" elements
     */
    org.apache.xmlbeans.XmlString[] xgetEmailArray();
    
    /**
     * Gets (as xml) ith "Email" element
     */
    org.apache.xmlbeans.XmlString xgetEmailArray(int i);
    
    /**
     * Returns number of "Email" element
     */
    int sizeOfEmailArray();
    
    /**
     * Sets array of all "Email" element
     */
    void setEmailArray(java.lang.String[] emailArray);
    
    /**
     * Sets ith "Email" element
     */
    void setEmailArray(int i, java.lang.String email);
    
    /**
     * Sets (as xml) array of all "Email" element
     */
    void xsetEmailArray(org.apache.xmlbeans.XmlString[] emailArray);
    
    /**
     * Sets (as xml) ith "Email" element
     */
    void xsetEmailArray(int i, org.apache.xmlbeans.XmlString email);
    
    /**
     * Inserts the value as the ith "Email" element
     */
    void insertEmail(int i, java.lang.String email);
    
    /**
     * Appends the value as the last "Email" element
     */
    void addEmail(java.lang.String email);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Email" element
     */
    org.apache.xmlbeans.XmlString insertNewEmail(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Email" element
     */
    org.apache.xmlbeans.XmlString addNewEmail();
    
    /**
     * Removes the ith "Email" element
     */
    void removeEmail(int i);
    
    /**
     * Gets the "Phone" element
     */
    java.lang.String getPhone();
    
    /**
     * Gets (as xml) the "Phone" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type xgetPhone();
    
    /**
     * True if has "Phone" element
     */
    boolean isSetPhone();
    
    /**
     * Sets the "Phone" element
     */
    void setPhone(java.lang.String phone);
    
    /**
     * Sets (as xml) the "Phone" element
     */
    void xsetPhone(com.cibeg.www.esb.common.v5_5.simpletypes.NC35Type phone);
    
    /**
     * Unsets the "Phone" element
     */
    void unsetPhone();
    
    /**
     * Gets the "Fax" element
     */
    java.lang.String getFax();
    
    /**
     * Gets (as xml) the "Fax" element
     */
    com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type xgetFax();
    
    /**
     * True if has "Fax" element
     */
    boolean isSetFax();
    
    /**
     * Sets the "Fax" element
     */
    void setFax(java.lang.String fax);
    
    /**
     * Sets (as xml) the "Fax" element
     */
    void xsetFax(com.cibeg.www.esb.common.v5_5.simpletypes.NC20Type fax);
    
    /**
     * Unsets the "Fax" element
     */
    void unsetFax();
    
    /**
     * Gets array of all "Memo" elements
     */
    java.lang.String[] getMemoArray();
    
    /**
     * Gets ith "Memo" element
     */
    java.lang.String getMemoArray(int i);
    
    /**
     * Gets (as xml) array of all "Memo" elements
     */
    org.apache.xmlbeans.XmlString[] xgetMemoArray();
    
    /**
     * Gets (as xml) ith "Memo" element
     */
    org.apache.xmlbeans.XmlString xgetMemoArray(int i);
    
    /**
     * Returns number of "Memo" element
     */
    int sizeOfMemoArray();
    
    /**
     * Sets array of all "Memo" element
     */
    void setMemoArray(java.lang.String[] memoArray);
    
    /**
     * Sets ith "Memo" element
     */
    void setMemoArray(int i, java.lang.String memo);
    
    /**
     * Sets (as xml) array of all "Memo" element
     */
    void xsetMemoArray(org.apache.xmlbeans.XmlString[] memoArray);
    
    /**
     * Sets (as xml) ith "Memo" element
     */
    void xsetMemoArray(int i, org.apache.xmlbeans.XmlString memo);
    
    /**
     * Inserts the value as the ith "Memo" element
     */
    void insertMemo(int i, java.lang.String memo);
    
    /**
     * Appends the value as the last "Memo" element
     */
    void addMemo(java.lang.String memo);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Memo" element
     */
    org.apache.xmlbeans.XmlString insertNewMemo(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Memo" element
     */
    org.apache.xmlbeans.XmlString addNewMemo();
    
    /**
     * Removes the ith "Memo" element
     */
    void removeMemo(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_5.party.MailAddrType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
