/*
 * XML Type:  CorporatePartyInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML CorporatePartyInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface CorporatePartyInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(CorporatePartyInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("corporatepartyinfotype360etype");
    
    /**
     * Gets the "CustomerName" element
     */
    java.lang.String getCustomerName();
    
    /**
     * Gets (as xml) the "CustomerName" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type xgetCustomerName();
    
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
    void xsetCustomerName(com.cibeg.www.esb.common.v6_0.simpletypes.NC128Type customerName);
    
    /**
     * Unsets the "CustomerName" element
     */
    void unsetCustomerName();
    
    /**
     * Gets the "CustomerRiskRating" element
     */
    java.lang.String getCustomerRiskRating();
    
    /**
     * Gets (as xml) the "CustomerRiskRating" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetCustomerRiskRating();
    
    /**
     * True if has "CustomerRiskRating" element
     */
    boolean isSetCustomerRiskRating();
    
    /**
     * Sets the "CustomerRiskRating" element
     */
    void setCustomerRiskRating(java.lang.String customerRiskRating);
    
    /**
     * Sets (as xml) the "CustomerRiskRating" element
     */
    void xsetCustomerRiskRating(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type customerRiskRating);
    
    /**
     * Unsets the "CustomerRiskRating" element
     */
    void unsetCustomerRiskRating();
    
    /**
     * Gets the "CBEReferenceCode" element
     */
    java.lang.String getCBEReferenceCode();
    
    /**
     * Gets (as xml) the "CBEReferenceCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetCBEReferenceCode();
    
    /**
     * True if has "CBEReferenceCode" element
     */
    boolean isSetCBEReferenceCode();
    
    /**
     * Sets the "CBEReferenceCode" element
     */
    void setCBEReferenceCode(java.lang.String cbeReferenceCode);
    
    /**
     * Sets (as xml) the "CBEReferenceCode" element
     */
    void xsetCBEReferenceCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type cbeReferenceCode);
    
    /**
     * Unsets the "CBEReferenceCode" element
     */
    void unsetCBEReferenceCode();
    
    /**
     * Gets the "BorrowerIdentifier" element
     */
    java.lang.String getBorrowerIdentifier();
    
    /**
     * Gets (as xml) the "BorrowerIdentifier" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type xgetBorrowerIdentifier();
    
    /**
     * True if has "BorrowerIdentifier" element
     */
    boolean isSetBorrowerIdentifier();
    
    /**
     * Sets the "BorrowerIdentifier" element
     */
    void setBorrowerIdentifier(java.lang.String borrowerIdentifier);
    
    /**
     * Sets (as xml) the "BorrowerIdentifier" element
     */
    void xsetBorrowerIdentifier(com.cibeg.www.esb.common.v6_0.simpletypes.NC100Type borrowerIdentifier);
    
    /**
     * Unsets the "BorrowerIdentifier" element
     */
    void unsetBorrowerIdentifier();
    
    /**
     * Gets array of all "PhoneListDtls" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] getPhoneListDtlsArray();
    
    /**
     * Gets ith "PhoneListDtls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType getPhoneListDtlsArray(int i);
    
    /**
     * Returns number of "PhoneListDtls" element
     */
    int sizeOfPhoneListDtlsArray();
    
    /**
     * Sets array of all "PhoneListDtls" element
     */
    void setPhoneListDtlsArray(com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType[] phoneListDtlsArray);
    
    /**
     * Sets ith "PhoneListDtls" element
     */
    void setPhoneListDtlsArray(int i, com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType phoneListDtls);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PhoneListDtls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType insertNewPhoneListDtls(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PhoneListDtls" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.PhoneListType addNewPhoneListDtls();
    
    /**
     * Removes the ith "PhoneListDtls" element
     */
    void removePhoneListDtls(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.CorporatePartyInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
