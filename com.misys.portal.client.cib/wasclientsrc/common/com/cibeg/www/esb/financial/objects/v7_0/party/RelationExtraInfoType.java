/*
 * XML Type:  RelationExtraInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v7.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v7_0.party;


/**
 * An XML RelationExtraInfoType(@http://www.cibeg.com/esb/financial/objects/v7.0/party).
 *
 * This is a complex type.
 */
public interface RelationExtraInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(RelationExtraInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2DE684BACA81AD4FE40F6532C1DADBCE").resolveHandle("relationextrainfotype1490type");
    
    /**
     * Gets the "DeliveryOption" element
     */
    java.lang.String getDeliveryOption();
    
    /**
     * Gets (as xml) the "DeliveryOption" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type xgetDeliveryOption();
    
    /**
     * True if has "DeliveryOption" element
     */
    boolean isSetDeliveryOption();
    
    /**
     * Sets the "DeliveryOption" element
     */
    void setDeliveryOption(java.lang.String deliveryOption);
    
    /**
     * Sets (as xml) the "DeliveryOption" element
     */
    void xsetDeliveryOption(com.cibeg.www.esb.common.v7_0.simpletypes.NC8Type deliveryOption);
    
    /**
     * Unsets the "DeliveryOption" element
     */
    void unsetDeliveryOption();
    
    /**
     * Gets the "PartyRole" element
     */
    java.lang.String getPartyRole();
    
    /**
     * Gets (as xml) the "PartyRole" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type xgetPartyRole();
    
    /**
     * True if has "PartyRole" element
     */
    boolean isSetPartyRole();
    
    /**
     * Sets the "PartyRole" element
     */
    void setPartyRole(java.lang.String partyRole);
    
    /**
     * Sets (as xml) the "PartyRole" element
     */
    void xsetPartyRole(com.cibeg.www.esb.common.v7_0.simpletypes.NC20Type partyRole);
    
    /**
     * Unsets the "PartyRole" element
     */
    void unsetPartyRole();
    
    /**
     * Gets the "PartyRoleInfo" element
     */
    java.lang.String getPartyRoleInfo();
    
    /**
     * Gets (as xml) the "PartyRoleInfo" element
     */
    com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type xgetPartyRoleInfo();
    
    /**
     * True if has "PartyRoleInfo" element
     */
    boolean isSetPartyRoleInfo();
    
    /**
     * Sets the "PartyRoleInfo" element
     */
    void setPartyRoleInfo(java.lang.String partyRoleInfo);
    
    /**
     * Sets (as xml) the "PartyRoleInfo" element
     */
    void xsetPartyRoleInfo(com.cibeg.www.esb.common.v7_0.simpletypes.NC35Type partyRoleInfo);
    
    /**
     * Unsets the "PartyRoleInfo" element
     */
    void unsetPartyRoleInfo();
    
    /**
     * Gets the "PartyRoleRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType getPartyRoleRemarks();
    
    /**
     * True if has "PartyRoleRemarks" element
     */
    boolean isSetPartyRoleRemarks();
    
    /**
     * Sets the "PartyRoleRemarks" element
     */
    void setPartyRoleRemarks(com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType partyRoleRemarks);
    
    /**
     * Appends and returns a new empty "PartyRoleRemarks" element
     */
    com.cibeg.www.esb.financial.objects.v7_0.loans.PartyRemarksType addNewPartyRoleRemarks();
    
    /**
     * Unsets the "PartyRoleRemarks" element
     */
    void unsetPartyRoleRemarks();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v7_0.party.RelationExtraInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
