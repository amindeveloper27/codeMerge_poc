/*
 * XML Type:  LoanAthType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes;


/**
 * An XML LoanAthType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public interface LoanAthType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(LoanAthType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("loanathtype0b5atype");
    
    /**
     * Gets the "PartyKeys" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType getPartyKeys();
    
    /**
     * True if has "PartyKeys" element
     */
    boolean isSetPartyKeys();
    
    /**
     * Sets the "PartyKeys" element
     */
    void setPartyKeys(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType partyKeys);
    
    /**
     * Appends and returns a new empty "PartyKeys" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PartyKeysType addNewPartyKeys();
    
    /**
     * Unsets the "PartyKeys" element
     */
    void unsetPartyKeys();
    
    /**
     * Gets the "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType getAthStatus();
    
    /**
     * True if has "AthStatus" element
     */
    boolean isSetAthStatus();
    
    /**
     * Sets the "AthStatus" element
     */
    void setAthStatus(com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType athStatus);
    
    /**
     * Appends and returns a new empty "AthStatus" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.StatusRecType addNewAthStatus();
    
    /**
     * Unsets the "AthStatus" element
     */
    void unsetAthStatus();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.LoanAthType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
