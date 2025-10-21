/*
 * XML Type:  RetrievePartyRegistrationResponseType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party;


/**
 * An XML RetrievePartyRegistrationResponseType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public interface RetrievePartyRegistrationResponseType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrievePartyRegistrationResponseType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("retrievepartyregistrationresponsetype6d12type");
    
    /**
     * Gets array of all "PartyInfoDetails" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType[] getPartyInfoDetailsArray();
    
    /**
     * Gets ith "PartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType getPartyInfoDetailsArray(int i);
    
    /**
     * Returns number of "PartyInfoDetails" element
     */
    int sizeOfPartyInfoDetailsArray();
    
    /**
     * Sets array of all "PartyInfoDetails" element
     */
    void setPartyInfoDetailsArray(com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType[] partyInfoDetailsArray);
    
    /**
     * Sets ith "PartyInfoDetails" element
     */
    void setPartyInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType partyInfoDetails);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "PartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType insertNewPartyInfoDetails(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "PartyInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PartyInfoDetailsType addNewPartyInfoDetails();
    
    /**
     * Removes the ith "PartyInfoDetails" element
     */
    void removePartyInfoDetails(int i);
    
    /**
     * Gets array of all "CorporateInfoDetails" elements
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType[] getCorporateInfoDetailsArray();
    
    /**
     * Gets ith "CorporateInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType getCorporateInfoDetailsArray(int i);
    
    /**
     * Returns number of "CorporateInfoDetails" element
     */
    int sizeOfCorporateInfoDetailsArray();
    
    /**
     * Sets array of all "CorporateInfoDetails" element
     */
    void setCorporateInfoDetailsArray(com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType[] corporateInfoDetailsArray);
    
    /**
     * Sets ith "CorporateInfoDetails" element
     */
    void setCorporateInfoDetailsArray(int i, com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType corporateInfoDetails);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "CorporateInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType insertNewCorporateInfoDetails(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "CorporateInfoDetails" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.CorporateDetailsType addNewCorporateInfoDetails();
    
    /**
     * Removes the ith "CorporateInfoDetails" element
     */
    void removeCorporateInfoDetails(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyRegistrationResponseType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
