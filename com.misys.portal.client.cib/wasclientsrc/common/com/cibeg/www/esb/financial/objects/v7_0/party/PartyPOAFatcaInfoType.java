/*
 * XML Type:  PartyPOAFatcaInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party;


/**
 * An XML PartyPOAFatcaInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public interface PartyPOAFatcaInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PartyPOAFatcaInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("partypoafatcainfotype7bf7type");
    
    /**
     * Gets the "POAPartyIdent" element
     */
    java.lang.String getPOAPartyIdent();
    
    /**
     * Gets (as xml) the "POAPartyIdent" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.commontypes.PartyIdentType xgetPOAPartyIdent();
    
    /**
     * True if has "POAPartyIdent" element
     */
    boolean isSetPOAPartyIdent();
    
    /**
     * Sets the "POAPartyIdent" element
     */
    void setPOAPartyIdent(java.lang.String poaPartyIdent);
    
    /**
     * Sets (as xml) the "POAPartyIdent" element
     */
    void xsetPOAPartyIdent(com.cibeg.www.esb.financial.objects.v7_0.commontypes.PartyIdentType poaPartyIdent);
    
    /**
     * Unsets the "POAPartyIdent" element
     */
    void unsetPOAPartyIdent();
    
    /**
     * Gets the "FatcaPrimInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPrimInfoType getFatcaPrimInfo();
    
    /**
     * True if has "FatcaPrimInfo" element
     */
    boolean isSetFatcaPrimInfo();
    
    /**
     * Sets the "FatcaPrimInfo" element
     */
    void setFatcaPrimInfo(com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPrimInfoType fatcaPrimInfo);
    
    /**
     * Appends and returns a new empty "FatcaPrimInfo" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.FatcaPrimInfoType addNewFatcaPrimInfo();
    
    /**
     * Unsets the "FatcaPrimInfo" element
     */
    void unsetFatcaPrimInfo();
    
    /**
     * Gets the "USAIdent" element
     */
    boolean getUSAIdent();
    
    /**
     * Gets (as xml) the "USAIdent" element
     */
    org.apache.xmlbeans.XmlBoolean xgetUSAIdent();
    
    /**
     * True if has "USAIdent" element
     */
    boolean isSetUSAIdent();
    
    /**
     * Sets the "USAIdent" element
     */
    void setUSAIdent(boolean usaIdent);
    
    /**
     * Sets (as xml) the "USAIdent" element
     */
    void xsetUSAIdent(org.apache.xmlbeans.XmlBoolean usaIdent);
    
    /**
     * Unsets the "USAIdent" element
     */
    void unsetUSAIdent();
    
    /**
     * Gets the "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType getPersonData();
    
    /**
     * True if has "PersonData" element
     */
    boolean isSetPersonData();
    
    /**
     * Sets the "PersonData" element
     */
    void setPersonData(com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType personData);
    
    /**
     * Appends and returns a new empty "PersonData" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.party.PersonDataType addNewPersonData();
    
    /**
     * Unsets the "PersonData" element
     */
    void unsetPersonData();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.PartyPOAFatcaInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
