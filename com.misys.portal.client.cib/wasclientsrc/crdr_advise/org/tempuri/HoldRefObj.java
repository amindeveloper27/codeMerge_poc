/*
 * XML Type:  holdRefObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.HoldRefObj
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * An XML holdRefObj(@http://tempuri.org/).
 *
 * This is a complex type.
 */
public interface HoldRefObj extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(HoldRefObj.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("holdrefobj7ddftype");
    
    /**
     * Gets the "HOLD_REF" element
     */
    java.lang.String getHOLDREF();
    
    /**
     * Gets (as xml) the "HOLD_REF" element
     */
    org.apache.xmlbeans.XmlString xgetHOLDREF();
    
    /**
     * True if has "HOLD_REF" element
     */
    boolean isSetHOLDREF();
    
    /**
     * Sets the "HOLD_REF" element
     */
    void setHOLDREF(java.lang.String holdref);
    
    /**
     * Sets (as xml) the "HOLD_REF" element
     */
    void xsetHOLDREF(org.apache.xmlbeans.XmlString holdref);
    
    /**
     * Unsets the "HOLD_REF" element
     */
    void unsetHOLDREF();
    
    /**
     * Gets the "DESCRIPTION" element
     */
    java.lang.String getDESCRIPTION();
    
    /**
     * Gets (as xml) the "DESCRIPTION" element
     */
    org.apache.xmlbeans.XmlString xgetDESCRIPTION();
    
    /**
     * True if has "DESCRIPTION" element
     */
    boolean isSetDESCRIPTION();
    
    /**
     * Sets the "DESCRIPTION" element
     */
    void setDESCRIPTION(java.lang.String description);
    
    /**
     * Sets (as xml) the "DESCRIPTION" element
     */
    void xsetDESCRIPTION(org.apache.xmlbeans.XmlString description);
    
    /**
     * Unsets the "DESCRIPTION" element
     */
    void unsetDESCRIPTION();
    
    /**
     * Gets the "EXPIRY_DATE" element
     */
    java.lang.String getEXPIRYDATE();
    
    /**
     * Gets (as xml) the "EXPIRY_DATE" element
     */
    org.apache.xmlbeans.XmlString xgetEXPIRYDATE();
    
    /**
     * True if has "EXPIRY_DATE" element
     */
    boolean isSetEXPIRYDATE();
    
    /**
     * Sets the "EXPIRY_DATE" element
     */
    void setEXPIRYDATE(java.lang.String expirydate);
    
    /**
     * Sets (as xml) the "EXPIRY_DATE" element
     */
    void xsetEXPIRYDATE(org.apache.xmlbeans.XmlString expirydate);
    
    /**
     * Unsets the "EXPIRY_DATE" element
     */
    void unsetEXPIRYDATE();
    
    /**
     * Gets the "LOCKED_AMOUNT" element
     */
    java.lang.String getLOCKEDAMOUNT();
    
    /**
     * Gets (as xml) the "LOCKED_AMOUNT" element
     */
    org.apache.xmlbeans.XmlString xgetLOCKEDAMOUNT();
    
    /**
     * True if has "LOCKED_AMOUNT" element
     */
    boolean isSetLOCKEDAMOUNT();
    
    /**
     * Sets the "LOCKED_AMOUNT" element
     */
    void setLOCKEDAMOUNT(java.lang.String lockedamount);
    
    /**
     * Sets (as xml) the "LOCKED_AMOUNT" element
     */
    void xsetLOCKEDAMOUNT(org.apache.xmlbeans.XmlString lockedamount);
    
    /**
     * Unsets the "LOCKED_AMOUNT" element
     */
    void unsetLOCKEDAMOUNT();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.HoldRefObj newInstance() {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.HoldRefObj newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.HoldRefObj parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.HoldRefObj parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.HoldRefObj parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.HoldRefObj parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.HoldRefObj parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.HoldRefObj parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.HoldRefObj parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.HoldRefObj parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.HoldRefObj parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.HoldRefObj parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.HoldRefObj parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.HoldRefObj parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.HoldRefObj parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.HoldRefObj parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.HoldRefObj parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.HoldRefObj parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.HoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
