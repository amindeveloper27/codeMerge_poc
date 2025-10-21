/*
 * XML Type:  UpdatePartyRegistrationRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML UpdatePartyRegistrationRequestType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface UpdatePartyRegistrationRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(UpdatePartyRegistrationRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("updatepartyregistrationrequesttypeb6f8type");
    
    /**
     * Gets array of all "PartyAction" elements
     */
    java.lang.String[] getPartyActionArray();
    
    /**
     * Gets ith "PartyAction" element
     */
    java.lang.String getPartyActionArray(int i);
    
    /**
     * Gets (as xml) array of all "PartyAction" elements
     */
    com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType[] xgetPartyActionArray();
    
    /**
     * Gets (as xml) ith "PartyAction" element
     */
    com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType xgetPartyActionArray(int i);
    
    /**
     * Returns number of "PartyAction" element
     */
    int sizeOfPartyActionArray();
    
    /**
     * Sets array of all "PartyAction" element
     */
    void setPartyActionArray(java.lang.String[] partyActionArray);
    
    /**
     * Sets ith "PartyAction" element
     */
    void setPartyActionArray(int i, java.lang.String partyAction);
    
    /**
     * Sets (as xml) array of all "PartyAction" element
     */
    void xsetPartyActionArray(com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType[] partyActionArray);
    
    /**
     * Sets (as xml) ith "PartyAction" element
     */
    void xsetPartyActionArray(int i, com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType partyAction);
    
    /**
     * Inserts the value as the ith "PartyAction" element
     */
    void insertPartyAction(int i, java.lang.String partyAction);
    
    /**
     * Appends the value as the last "PartyAction" element
     */
    void addPartyAction(java.lang.String partyAction);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyAction" element
     */
    com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType insertNewPartyAction(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyAction" element
     */
    com.cibeg.www.esb.common.v6_0.enums.PartyActionEnumType addNewPartyAction();
    
    /**
     * Removes the ith "PartyAction" element
     */
    void removePartyAction(int i);
    
    /**
     * Gets the "PersonPartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType getPersonPartyInfo();
    
    /**
     * True if has "PersonPartyInfo" element
     */
    boolean isSetPersonPartyInfo();
    
    /**
     * Sets the "PersonPartyInfo" element
     */
    void setPersonPartyInfo(com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType personPartyInfo);
    
    /**
     * Appends and returns a new empty "PersonPartyInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.PartyInfoDetailsType addNewPersonPartyInfo();
    
    /**
     * Unsets the "PersonPartyInfo" element
     */
    void unsetPersonPartyInfo();
    
    /**
     * Gets the "CorporateDetailsInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType getCorporateDetailsInfo();
    
    /**
     * True if has "CorporateDetailsInfo" element
     */
    boolean isSetCorporateDetailsInfo();
    
    /**
     * Sets the "CorporateDetailsInfo" element
     */
    void setCorporateDetailsInfo(com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType corporateDetailsInfo);
    
    /**
     * Appends and returns a new empty "CorporateDetailsInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.party.CorporateDetailsInfoType addNewCorporateDetailsInfo();
    
    /**
     * Unsets the "CorporateDetailsInfo" element
     */
    void unsetCorporateDetailsInfo();
    
    /**
     * Gets the "ExtRef" element
     */
    java.lang.String getExtRef();
    
    /**
     * Gets (as xml) the "ExtRef" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type xgetExtRef();
    
    /**
     * True if has "ExtRef" element
     */
    boolean isSetExtRef();
    
    /**
     * Sets the "ExtRef" element
     */
    void setExtRef(java.lang.String extRef);
    
    /**
     * Sets (as xml) the "ExtRef" element
     */
    void xsetExtRef(com.cibeg.www.esb.common.v6_0.simpletypes.NC50Type extRef);
    
    /**
     * Unsets the "ExtRef" element
     */
    void unsetExtRef();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.UpdatePartyRegistrationRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
