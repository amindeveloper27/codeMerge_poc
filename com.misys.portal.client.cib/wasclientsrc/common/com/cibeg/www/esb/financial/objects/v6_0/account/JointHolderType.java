/*
 * XML Type:  JointHolderType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/Account
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.account;


/**
 * An XML JointHolderType(@http://www.cibeg.com/esb/financial/objects/v6.0/Account).
 *
 * This is a complex type.
 */
public interface JointHolderType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(JointHolderType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("jointholdertypefa4atype");
    
    /**
     * Gets the "JointHolderIdent" element
     */
    java.lang.String getJointHolderIdent();
    
    /**
     * Gets (as xml) the "JointHolderIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type xgetJointHolderIdent();
    
    /**
     * True if has "JointHolderIdent" element
     */
    boolean isSetJointHolderIdent();
    
    /**
     * Sets the "JointHolderIdent" element
     */
    void setJointHolderIdent(java.lang.String jointHolderIdent);
    
    /**
     * Sets (as xml) the "JointHolderIdent" element
     */
    void xsetJointHolderIdent(com.cibeg.www.esb.common.v6_0.simpletypes.NC36Type jointHolderIdent);
    
    /**
     * Unsets the "JointHolderIdent" element
     */
    void unsetJointHolderIdent();
    
    /**
     * Gets the "RelCode" element
     */
    java.lang.String getRelCode();
    
    /**
     * Gets (as xml) the "RelCode" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type xgetRelCode();
    
    /**
     * True if has "RelCode" element
     */
    boolean isSetRelCode();
    
    /**
     * Sets the "RelCode" element
     */
    void setRelCode(java.lang.String relCode);
    
    /**
     * Sets (as xml) the "RelCode" element
     */
    void xsetRelCode(com.cibeg.www.esb.common.v6_0.simpletypes.NC3Type relCode);
    
    /**
     * Unsets the "RelCode" element
     */
    void unsetRelCode();
    
    /**
     * Gets array of all "JointNotes" elements
     */
    java.lang.String[] getJointNotesArray();
    
    /**
     * Gets ith "JointNotes" element
     */
    java.lang.String getJointNotesArray(int i);
    
    /**
     * Gets (as xml) array of all "JointNotes" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetJointNotesArray();
    
    /**
     * Gets (as xml) ith "JointNotes" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetJointNotesArray(int i);
    
    /**
     * Returns number of "JointNotes" element
     */
    int sizeOfJointNotesArray();
    
    /**
     * Sets array of all "JointNotes" element
     */
    void setJointNotesArray(java.lang.String[] jointNotesArray);
    
    /**
     * Sets ith "JointNotes" element
     */
    void setJointNotesArray(int i, java.lang.String jointNotes);
    
    /**
     * Sets (as xml) array of all "JointNotes" element
     */
    void xsetJointNotesArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] jointNotesArray);
    
    /**
     * Sets (as xml) ith "JointNotes" element
     */
    void xsetJointNotesArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type jointNotes);
    
    /**
     * Inserts the value as the ith "JointNotes" element
     */
    void insertJointNotes(int i, java.lang.String jointNotes);
    
    /**
     * Appends the value as the last "JointNotes" element
     */
    void addJointNotes(java.lang.String jointNotes);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "JointNotes" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewJointNotes(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "JointNotes" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewJointNotes();
    
    /**
     * Removes the ith "JointNotes" element
     */
    void removeJointNotes(int i);
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.account.JointHolderType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
