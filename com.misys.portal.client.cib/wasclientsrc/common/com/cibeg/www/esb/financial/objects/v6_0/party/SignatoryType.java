/*
 * XML Type:  SignatoryType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML SignatoryType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface SignatoryType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(SignatoryType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("signatorytype9b93type");
    
    /**
     * Gets the "SignatoryPosition" element
     */
    int getSignatoryPosition();
    
    /**
     * Gets (as xml) the "SignatoryPosition" element
     */
    org.apache.xmlbeans.XmlInt xgetSignatoryPosition();
    
    /**
     * True if has "SignatoryPosition" element
     */
    boolean isSetSignatoryPosition();
    
    /**
     * Sets the "SignatoryPosition" element
     */
    void setSignatoryPosition(int signatoryPosition);
    
    /**
     * Sets (as xml) the "SignatoryPosition" element
     */
    void xsetSignatoryPosition(org.apache.xmlbeans.XmlInt signatoryPosition);
    
    /**
     * Unsets the "SignatoryPosition" element
     */
    void unsetSignatoryPosition();
    
    /**
     * Gets the "FullName" element
     */
    java.lang.String getFullName();
    
    /**
     * Gets (as xml) the "FullName" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC60Type xgetFullName();
    
    /**
     * True if has "FullName" element
     */
    boolean isSetFullName();
    
    /**
     * Sets the "FullName" element
     */
    void setFullName(java.lang.String fullName);
    
    /**
     * Sets (as xml) the "FullName" element
     */
    void xsetFullName(com.cibeg.www.esb.common.v6_0.simpletypes.NC60Type fullName);
    
    /**
     * Unsets the "FullName" element
     */
    void unsetFullName();
    
    /**
     * Gets the "CustInd" element
     */
    boolean getCustInd();
    
    /**
     * Gets (as xml) the "CustInd" element
     */
    org.apache.xmlbeans.XmlBoolean xgetCustInd();
    
    /**
     * True if has "CustInd" element
     */
    boolean isSetCustInd();
    
    /**
     * Sets the "CustInd" element
     */
    void setCustInd(boolean custInd);
    
    /**
     * Sets (as xml) the "CustInd" element
     */
    void xsetCustInd(org.apache.xmlbeans.XmlBoolean custInd);
    
    /**
     * Unsets the "CustInd" element
     */
    void unsetCustInd();
    
    /**
     * Gets the "Nationality" element
     */
    java.lang.String getNationality();
    
    /**
     * Gets (as xml) the "Nationality" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type xgetNationality();
    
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
    void xsetNationality(com.cibeg.www.esb.common.v6_0.simpletypes.NC9Type nationality);
    
    /**
     * Unsets the "Nationality" element
     */
    void unsetNationality();
    
    /**
     * Gets the "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType getLegalIdentity();
    
    /**
     * True if has "LegalIdentity" element
     */
    boolean isSetLegalIdentity();
    
    /**
     * Sets the "LegalIdentity" element
     */
    void setLegalIdentity(com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType legalIdentity);
    
    /**
     * Appends and returns a new empty "LegalIdentity" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.LegalIdentityType addNewLegalIdentity();
    
    /**
     * Unsets the "LegalIdentity" element
     */
    void unsetLegalIdentity();
    
    /**
     * Gets the "AttorneyType" element
     */
    java.lang.String getAttorneyType();
    
    /**
     * Gets (as xml) the "AttorneyType" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetAttorneyType();
    
    /**
     * True if has "AttorneyType" element
     */
    boolean isSetAttorneyType();
    
    /**
     * Sets the "AttorneyType" element
     */
    void setAttorneyType(java.lang.String attorneyType);
    
    /**
     * Sets (as xml) the "AttorneyType" element
     */
    void xsetAttorneyType(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type attorneyType);
    
    /**
     * Unsets the "AttorneyType" element
     */
    void unsetAttorneyType();
    
    /**
     * Gets the "Relation" element
     */
    java.lang.String getRelation();
    
    /**
     * Gets (as xml) the "Relation" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetRelation();
    
    /**
     * True if has "Relation" element
     */
    boolean isSetRelation();
    
    /**
     * Sets the "Relation" element
     */
    void setRelation(java.lang.String relation);
    
    /**
     * Sets (as xml) the "Relation" element
     */
    void xsetRelation(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type relation);
    
    /**
     * Unsets the "Relation" element
     */
    void unsetRelation();
    
    /**
     * Gets the "Phone" element
     */
    java.lang.String getPhone();
    
    /**
     * Gets (as xml) the "Phone" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type xgetPhone();
    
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
    void xsetPhone(com.cibeg.www.esb.common.v6_0.simpletypes.NC12Type phone);
    
    /**
     * Unsets the "Phone" element
     */
    void unsetPhone();
    
    /**
     * Gets the "PhoneCode" element
     */
    java.lang.String getPhoneCode();
    
    /**
     * Gets (as xml) the "PhoneCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type xgetPhoneCode();
    
    /**
     * True if has "PhoneCode" element
     */
    boolean isSetPhoneCode();
    
    /**
     * Sets the "PhoneCode" element
     */
    void setPhoneCode(java.lang.String phoneCode);
    
    /**
     * Sets (as xml) the "PhoneCode" element
     */
    void xsetPhoneCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC4Type phoneCode);
    
    /**
     * Unsets the "PhoneCode" element
     */
    void unsetPhoneCode();
    
    /**
     * Gets the "Address" element
     */
    java.lang.String getAddress();
    
    /**
     * Gets (as xml) the "Address" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetAddress();
    
    /**
     * True if has "Address" element
     */
    boolean isSetAddress();
    
    /**
     * Sets the "Address" element
     */
    void setAddress(java.lang.String address);
    
    /**
     * Sets (as xml) the "Address" element
     */
    void xsetAddress(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type address);
    
    /**
     * Unsets the "Address" element
     */
    void unsetAddress();
    
    /**
     * Gets the "PersoneCountry" element
     */
    java.lang.String getPersoneCountry();
    
    /**
     * Gets (as xml) the "PersoneCountry" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type xgetPersoneCountry();
    
    /**
     * True if has "PersoneCountry" element
     */
    boolean isSetPersoneCountry();
    
    /**
     * Sets the "PersoneCountry" element
     */
    void setPersoneCountry(java.lang.String personeCountry);
    
    /**
     * Sets (as xml) the "PersoneCountry" element
     */
    void xsetPersoneCountry(com.cibeg.www.esb.common.v6_0.simpletypes.NC2Type personeCountry);
    
    /**
     * Unsets the "PersoneCountry" element
     */
    void unsetPersoneCountry();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.SignatoryType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
