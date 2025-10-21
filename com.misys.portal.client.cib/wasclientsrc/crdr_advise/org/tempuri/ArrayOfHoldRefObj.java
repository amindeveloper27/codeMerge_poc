/*
 * XML Type:  ArrayOfHoldRefObj
 * Namespace: http://tempuri.org/
 * Java type: org.tempuri.ArrayOfHoldRefObj
 *
 * Automatically generated - do not modify.
 */
package org.tempuri;


/**
 * An XML ArrayOfHoldRefObj(@http://tempuri.org/).
 *
 * This is a complex type.
 */
public interface ArrayOfHoldRefObj extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(ArrayOfHoldRefObj.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s8894FF79876D27121B8873DEF7AC2C63").resolveHandle("arrayofholdrefobjae7dtype");
    
    /**
     * Gets array of all "holdRefObj" elements
     */
    org.tempuri.HoldRefObj[] getHoldRefObjArray();
    
    /**
     * Gets ith "holdRefObj" element
     */
    org.tempuri.HoldRefObj getHoldRefObjArray(int i);
    
    /**
     * Tests for nil ith "holdRefObj" element
     */
    boolean isNilHoldRefObjArray(int i);
    
    /**
     * Returns number of "holdRefObj" element
     */
    int sizeOfHoldRefObjArray();
    
    /**
     * Sets array of all "holdRefObj" element
     */
    void setHoldRefObjArray(org.tempuri.HoldRefObj[] holdRefObjArray);
    
    /**
     * Sets ith "holdRefObj" element
     */
    void setHoldRefObjArray(int i, org.tempuri.HoldRefObj holdRefObj);
    
    /**
     * Nils the ith "holdRefObj" element
     */
    void setNilHoldRefObjArray(int i);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "holdRefObj" element
     */
    org.tempuri.HoldRefObj insertNewHoldRefObj(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "holdRefObj" element
     */
    org.tempuri.HoldRefObj addNewHoldRefObj();
    
    /**
     * Removes the ith "holdRefObj" element
     */
    void removeHoldRefObj(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static org.tempuri.ArrayOfHoldRefObj newInstance() {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static org.tempuri.ArrayOfHoldRefObj parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static org.tempuri.ArrayOfHoldRefObj parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static org.tempuri.ArrayOfHoldRefObj parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.ArrayOfHoldRefObj parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.tempuri.ArrayOfHoldRefObj parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (org.tempuri.ArrayOfHoldRefObj) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
