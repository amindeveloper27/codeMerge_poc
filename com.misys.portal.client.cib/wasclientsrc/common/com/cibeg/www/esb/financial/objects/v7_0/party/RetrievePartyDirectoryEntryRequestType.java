/*
 * XML Type:  retrievePartyDirectoryEntryRequestType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party;


/**
 * An XML retrievePartyDirectoryEntryRequestType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public interface RetrievePartyDirectoryEntryRequestType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RetrievePartyDirectoryEntryRequestType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("retrievepartydirectoryentryrequesttype8cc0type");
    
    /**
     * Gets the "LegalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.LegalSelKeyTypes getLegalSelKeys();
    
    /**
     * True if has "LegalSelKeys" element
     */
    boolean isSetLegalSelKeys();
    
    /**
     * Sets the "LegalSelKeys" element
     */
    void setLegalSelKeys(com.cibeg.www.esb.financial.objects.v7_0.commontypes.LegalSelKeyTypes legalSelKeys);
    
    /**
     * Appends and returns a new empty "LegalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.LegalSelKeyTypes addNewLegalSelKeys();
    
    /**
     * Unsets the "LegalSelKeys" element
     */
    void unsetLegalSelKeys();
    
    /**
     * Gets the "AcctSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.AcctSelKeysType getAcctSelKeys();
    
    /**
     * True if has "AcctSelKeys" element
     */
    boolean isSetAcctSelKeys();
    
    /**
     * Sets the "AcctSelKeys" element
     */
    void setAcctSelKeys(com.cibeg.www.esb.financial.objects.v7_0.party.AcctSelKeysType acctSelKeys);
    
    /**
     * Appends and returns a new empty "AcctSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.AcctSelKeysType addNewAcctSelKeys();
    
    /**
     * Unsets the "AcctSelKeys" element
     */
    void unsetAcctSelKeys();
    
    /**
     * Gets the "PersonalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType getPersonalSelKeys();
    
    /**
     * True if has "PersonalSelKeys" element
     */
    boolean isSetPersonalSelKeys();
    
    /**
     * Sets the "PersonalSelKeys" element
     */
    void setPersonalSelKeys(com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType personalSelKeys);
    
    /**
     * Appends and returns a new empty "PersonalSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonalSelKeysType addNewPersonalSelKeys();
    
    /**
     * Unsets the "PersonalSelKeys" element
     */
    void unsetPersonalSelKeys();
    
    /**
     * Gets the "ContactSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ContactSelKeysType getContactSelKeys();
    
    /**
     * True if has "ContactSelKeys" element
     */
    boolean isSetContactSelKeys();
    
    /**
     * Sets the "ContactSelKeys" element
     */
    void setContactSelKeys(com.cibeg.www.esb.financial.objects.v7_0.party.ContactSelKeysType contactSelKeys);
    
    /**
     * Appends and returns a new empty "ContactSelKeys" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.ContactSelKeysType addNewContactSelKeys();
    
    /**
     * Unsets the "ContactSelKeys" element
     */
    void unsetContactSelKeys();
    
    /**
     * Gets the "PartyIdent" element
     */
    java.lang.String getPartyIdent();
    
    /**
     * Gets (as xml) the "PartyIdent" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type xgetPartyIdent();
    
    /**
     * True if has "PartyIdent" element
     */
    boolean isSetPartyIdent();
    
    /**
     * Sets the "PartyIdent" element
     */
    void setPartyIdent(java.lang.String partyIdent);
    
    /**
     * Sets (as xml) the "PartyIdent" element
     */
    void xsetPartyIdent(com.cibeg.www.esb.common.v7_0.simpletypes.NC36Type partyIdent);
    
    /**
     * Unsets the "PartyIdent" element
     */
    void unsetPartyIdent();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RetrievePartyDirectoryEntryRequestType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
