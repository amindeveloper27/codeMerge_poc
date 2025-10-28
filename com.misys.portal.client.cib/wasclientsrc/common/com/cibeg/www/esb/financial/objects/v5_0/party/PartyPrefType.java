/*
 * XML Type:  PartyPrefType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v5.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v5_0.party;


/**
 * An XML PartyPrefType(@http://www.cibeg.com/esb/financial/objects/v5.0/party).
 *
 * This is a complex type.
 */
public interface PartyPrefType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyPrefType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s3513C10E69830E5AB20D359DEB465866").resolveHandle("partypreftypec6b5type");
    
    /**
     * Gets the "Language" element
     */
    java.lang.String getLanguage();
    
    /**
     * Gets (as xml) the "Language" element
     */
    org.apache.xmlbeans.XmlString xgetLanguage();
    
    /**
     * True if has "Language" element
     */
    boolean isSetLanguage();
    
    /**
     * Sets the "Language" element
     */
    void setLanguage(java.lang.String language);
    
    /**
     * Sets (as xml) the "Language" element
     */
    void xsetLanguage(org.apache.xmlbeans.XmlString language);
    
    /**
     * Unsets the "Language" element
     */
    void unsetLanguage();
    
    /**
     * Gets the "CommunicationMethod" element
     */
    java.lang.String getCommunicationMethod();
    
    /**
     * Gets (as xml) the "CommunicationMethod" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type xgetCommunicationMethod();
    
    /**
     * True if has "CommunicationMethod" element
     */
    boolean isSetCommunicationMethod();
    
    /**
     * Sets the "CommunicationMethod" element
     */
    void setCommunicationMethod(java.lang.String communicationMethod);
    
    /**
     * Sets (as xml) the "CommunicationMethod" element
     */
    void xsetCommunicationMethod(com.cibeg.www.esb.common.v5_0.simpletypes.NC35Type communicationMethod);
    
    /**
     * Unsets the "CommunicationMethod" element
     */
    void unsetCommunicationMethod();
    
    /**
     * Gets array of all "SolicitCommunicationMeth" elements
     */
    java.lang.String[] getSolicitCommunicationMethArray();
    
    /**
     * Gets ith "SolicitCommunicationMeth" element
     */
    java.lang.String getSolicitCommunicationMethArray(int i);
    
    /**
     * Gets (as xml) array of all "SolicitCommunicationMeth" elements
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C20Type[] xgetSolicitCommunicationMethArray();
    
    /**
     * Gets (as xml) ith "SolicitCommunicationMeth" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C20Type xgetSolicitCommunicationMethArray(int i);
    
    /**
     * Returns number of "SolicitCommunicationMeth" element
     */
    int sizeOfSolicitCommunicationMethArray();
    
    /**
     * Sets array of all "SolicitCommunicationMeth" element
     */
    void setSolicitCommunicationMethArray(java.lang.String[] solicitCommunicationMethArray);
    
    /**
     * Sets ith "SolicitCommunicationMeth" element
     */
    void setSolicitCommunicationMethArray(int i, java.lang.String solicitCommunicationMeth);
    
    /**
     * Sets (as xml) array of all "SolicitCommunicationMeth" element
     */
    void xsetSolicitCommunicationMethArray(com.cibeg.www.esb.common.v5_0.simpletypes.C20Type[] solicitCommunicationMethArray);
    
    /**
     * Sets (as xml) ith "SolicitCommunicationMeth" element
     */
    void xsetSolicitCommunicationMethArray(int i, com.cibeg.www.esb.common.v5_0.simpletypes.C20Type solicitCommunicationMeth);
    
    /**
     * Inserts the value as the ith "SolicitCommunicationMeth" element
     */
    void insertSolicitCommunicationMeth(int i, java.lang.String solicitCommunicationMeth);
    
    /**
     * Appends the value as the last "SolicitCommunicationMeth" element
     */
    void addSolicitCommunicationMeth(java.lang.String solicitCommunicationMeth);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "SolicitCommunicationMeth" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C20Type insertNewSolicitCommunicationMeth(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "SolicitCommunicationMeth" element
     */
    com.cibeg.www.esb.common.v5_0.simpletypes.C20Type addNewSolicitCommunicationMeth();
    
    /**
     * Removes the ith "SolicitCommunicationMeth" element
     */
    void removeSolicitCommunicationMeth(int i);
    
    /**
     * Gets the "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType getCurrCode();
    
    /**
     * True if has "CurrCode" element
     */
    boolean isSetCurrCode();
    
    /**
     * Sets the "CurrCode" element
     */
    void setCurrCode(com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType currCode);
    
    /**
     * Appends and returns a new empty "CurrCode" element
     */
    com.cibeg.www.esb.financial.objects.v5_0.commontypes.CurrencyType addNewCurrCode();
    
    /**
     * Unsets the "CurrCode" element
     */
    void unsetCurrCode();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v5_0.party.PartyPrefType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
