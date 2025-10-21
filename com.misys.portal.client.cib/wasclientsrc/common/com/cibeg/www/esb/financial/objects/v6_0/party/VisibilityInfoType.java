/*
 * XML Type:  VisibilityInfoType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/party
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.party;


/**
 * An XML VisibilityInfoType(@http://www.cibeg.com/esb/financial/objects/v6.0/party).
 *
 * This is a complex type.
 */
public interface VisibilityInfoType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(VisibilityInfoType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("visibilityinfotype145ftype");
    
    /**
     * Gets the "Type" element
     */
    java.lang.String getType();
    
    /**
     * Gets (as xml) the "Type" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type xgetType();
    
    /**
     * True if has "Type" element
     */
    boolean isSetType();
    
    /**
     * Sets the "Type" element
     */
    void setType(java.lang.String type);
    
    /**
     * Sets (as xml) the "Type" element
     */
    void xsetType(com.cibeg.www.esb.common.v6_0.simpletypes.NC10Type type);
    
    /**
     * Unsets the "Type" element
     */
    void unsetType();
    
    /**
     * Gets array of all "Remarks" elements
     */
    java.lang.String[] getRemarksArray();
    
    /**
     * Gets ith "Remarks" element
     */
    java.lang.String getRemarksArray(int i);
    
    /**
     * Gets (as xml) array of all "Remarks" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetRemarksArray();
    
    /**
     * Gets (as xml) ith "Remarks" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetRemarksArray(int i);
    
    /**
     * Returns number of "Remarks" element
     */
    int sizeOfRemarksArray();
    
    /**
     * Sets array of all "Remarks" element
     */
    void setRemarksArray(java.lang.String[] remarksArray);
    
    /**
     * Sets ith "Remarks" element
     */
    void setRemarksArray(int i, java.lang.String remarks);
    
    /**
     * Sets (as xml) array of all "Remarks" element
     */
    void xsetRemarksArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] remarksArray);
    
    /**
     * Sets (as xml) ith "Remarks" element
     */
    void xsetRemarksArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type remarks);
    
    /**
     * Inserts the value as the ith "Remarks" element
     */
    void insertRemarks(int i, java.lang.String remarks);
    
    /**
     * Appends the value as the last "Remarks" element
     */
    void addRemarks(java.lang.String remarks);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "Remarks" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewRemarks(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "Remarks" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewRemarks();
    
    /**
     * Removes the ith "Remarks" element
     */
    void removeRemarks(int i);
    
    /**
     * Gets the "InernalReview" element
     */
    java.lang.String getInernalReview();
    
    /**
     * Gets (as xml) the "InernalReview" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetInernalReview();
    
    /**
     * True if has "InernalReview" element
     */
    boolean isSetInernalReview();
    
    /**
     * Sets the "InernalReview" element
     */
    void setInernalReview(java.lang.String inernalReview);
    
    /**
     * Sets (as xml) the "InernalReview" element
     */
    void xsetInernalReview(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type inernalReview);
    
    /**
     * Unsets the "InernalReview" element
     */
    void unsetInernalReview();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.party.VisibilityInfoType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
