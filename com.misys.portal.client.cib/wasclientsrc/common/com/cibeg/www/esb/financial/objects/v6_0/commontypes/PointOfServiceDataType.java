/*
 * XML Type:  PointOfServiceDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes;


/**
 * An XML PointOfServiceDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public interface PointOfServiceDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(PointOfServiceDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("pointofservicedatatypebebftype");
    
    /**
     * Gets the "POSCapabilities" element
     */
    java.lang.String getPOSCapabilities();
    
    /**
     * Gets (as xml) the "POSCapabilities" element
     */
    org.apache.xmlbeans.XmlString xgetPOSCapabilities();
    
    /**
     * True if has "POSCapabilities" element
     */
    boolean isSetPOSCapabilities();
    
    /**
     * Sets the "POSCapabilities" element
     */
    void setPOSCapabilities(java.lang.String posCapabilities);
    
    /**
     * Sets (as xml) the "POSCapabilities" element
     */
    void xsetPOSCapabilities(org.apache.xmlbeans.XmlString posCapabilities);
    
    /**
     * Unsets the "POSCapabilities" element
     */
    void unsetPOSCapabilities();
    
    /**
     * Gets array of all "POSAgent" elements
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType[] getPOSAgentArray();
    
    /**
     * Gets ith "POSAgent" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType getPOSAgentArray(int i);
    
    /**
     * Returns number of "POSAgent" element
     */
    int sizeOfPOSAgentArray();
    
    /**
     * Sets array of all "POSAgent" element
     */
    void setPOSAgentArray(com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType[] posAgentArray);
    
    /**
     * Sets ith "POSAgent" element
     */
    void setPOSAgentArray(int i, com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType posAgent);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "POSAgent" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType insertNewPOSAgent(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "POSAgent" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.POSAgentType addNewPOSAgent();
    
    /**
     * Removes the ith "POSAgent" element
     */
    void removePOSAgent(int i);
    
    /**
     * Gets the "IdentCharacterData" element
     */
    java.lang.String getIdentCharacterData();
    
    /**
     * Gets (as xml) the "IdentCharacterData" element
     */
    org.apache.xmlbeans.XmlString xgetIdentCharacterData();
    
    /**
     * True if has "IdentCharacterData" element
     */
    boolean isSetIdentCharacterData();
    
    /**
     * Sets the "IdentCharacterData" element
     */
    void setIdentCharacterData(java.lang.String identCharacterData);
    
    /**
     * Sets (as xml) the "IdentCharacterData" element
     */
    void xsetIdentCharacterData(org.apache.xmlbeans.XmlString identCharacterData);
    
    /**
     * Unsets the "IdentCharacterData" element
     */
    void unsetIdentCharacterData();
    
    /**
     * Gets the "POSLocation" element
     */
    java.lang.String getPOSLocation();
    
    /**
     * Gets (as xml) the "POSLocation" element
     */
    org.apache.xmlbeans.XmlString xgetPOSLocation();
    
    /**
     * True if has "POSLocation" element
     */
    boolean isSetPOSLocation();
    
    /**
     * Sets the "POSLocation" element
     */
    void setPOSLocation(java.lang.String posLocation);
    
    /**
     * Sets (as xml) the "POSLocation" element
     */
    void xsetPOSLocation(org.apache.xmlbeans.XmlString posLocation);
    
    /**
     * Unsets the "POSLocation" element
     */
    void unsetPOSLocation();
    
    /**
     * Gets the "POSEntryMode" element
     */
    java.lang.String getPOSEntryMode();
    
    /**
     * Gets (as xml) the "POSEntryMode" element
     */
    org.apache.xmlbeans.XmlString xgetPOSEntryMode();
    
    /**
     * True if has "POSEntryMode" element
     */
    boolean isSetPOSEntryMode();
    
    /**
     * Sets the "POSEntryMode" element
     */
    void setPOSEntryMode(java.lang.String posEntryMode);
    
    /**
     * Sets (as xml) the "POSEntryMode" element
     */
    void xsetPOSEntryMode(org.apache.xmlbeans.XmlString posEntryMode);
    
    /**
     * Unsets the "POSEntryMode" element
     */
    void unsetPOSEntryMode();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.PointOfServiceDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
