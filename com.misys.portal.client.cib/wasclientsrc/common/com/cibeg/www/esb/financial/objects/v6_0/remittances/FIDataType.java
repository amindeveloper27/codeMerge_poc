/*
 * XML Type:  FIDataType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/remittances
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.remittances;


/**
 * An XML FIDataType(@http://www.cibeg.com/esb/financial/objects/v6.0/remittances).
 *
 * This is a complex type.
 */
public interface FIDataType extends org.apache.xmlbeans.XmlObject
{
    public static final org.apache.xmlbeans.SchemaType type = (org.apache.xmlbeans.SchemaType)
        org.apache.xmlbeans.XmlBeans.typeSystemForClassLoader(FIDataType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.s2B11A0E1AFC32DDAF7D31C8827145873").resolveHandle("fidatatype805btype");
    
    /**
     * Gets the "FIIdentType" element
     */
    java.lang.String getFIIdentType();
    
    /**
     * Gets (as xml) the "FIIdentType" element
     */
    org.apache.xmlbeans.XmlString xgetFIIdentType();
    
    /**
     * Sets the "FIIdentType" element
     */
    void setFIIdentType(java.lang.String fiIdentType);
    
    /**
     * Sets (as xml) the "FIIdentType" element
     */
    void xsetFIIdentType(org.apache.xmlbeans.XmlString fiIdentType);
    
    /**
     * Gets array of all "FIIdent" elements
     */
    java.lang.String[] getFIIdentArray();
    
    /**
     * Gets ith "FIIdent" element
     */
    java.lang.String getFIIdentArray(int i);
    
    /**
     * Gets (as xml) array of all "FIIdent" elements
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] xgetFIIdentArray();
    
    /**
     * Gets (as xml) ith "FIIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type xgetFIIdentArray(int i);
    
    /**
     * Returns number of "FIIdent" element
     */
    int sizeOfFIIdentArray();
    
    /**
     * Sets array of all "FIIdent" element
     */
    void setFIIdentArray(java.lang.String[] fiIdentArray);
    
    /**
     * Sets ith "FIIdent" element
     */
    void setFIIdentArray(int i, java.lang.String fiIdent);
    
    /**
     * Sets (as xml) array of all "FIIdent" element
     */
    void xsetFIIdentArray(com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type[] fiIdentArray);
    
    /**
     * Sets (as xml) ith "FIIdent" element
     */
    void xsetFIIdentArray(int i, com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type fiIdent);
    
    /**
     * Inserts the value as the ith "FIIdent" element
     */
    void insertFIIdent(int i, java.lang.String fiIdent);
    
    /**
     * Appends the value as the last "FIIdent" element
     */
    void addFIIdent(java.lang.String fiIdent);
    
    /**
     * Inserts and returns a new empty value (as xml) as the ith "FIIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type insertNewFIIdent(int i);
    
    /**
     * Appends and returns a new empty value (as xml) as the last "FIIdent" element
     */
    com.cibeg.www.esb.common.v6_0.simpletypes.NC35Type addNewFIIdent();
    
    /**
     * Removes the ith "FIIdent" element
     */
    void removeFIIdent(int i);
    
    /**
     * Gets the "Name" element
     */
    java.lang.String getName();
    
    /**
     * Gets (as xml) the "Name" element
     */
    org.apache.xmlbeans.XmlString xgetName();
    
    /**
     * True if has "Name" element
     */
    boolean isSetName();
    
    /**
     * Sets the "Name" element
     */
    void setName(java.lang.String name);
    
    /**
     * Sets (as xml) the "Name" element
     */
    void xsetName(org.apache.xmlbeans.XmlString name);
    
    /**
     * Unsets the "Name" element
     */
    void unsetName();
    
    /**
     * Gets the "BranchIdent" element
     */
    java.lang.String getBranchIdent();
    
    /**
     * Gets (as xml) the "BranchIdent" element
     */
    org.apache.xmlbeans.XmlString xgetBranchIdent();
    
    /**
     * True if has "BranchIdent" element
     */
    boolean isSetBranchIdent();
    
    /**
     * Sets the "BranchIdent" element
     */
    void setBranchIdent(java.lang.String branchIdent);
    
    /**
     * Sets (as xml) the "BranchIdent" element
     */
    void xsetBranchIdent(org.apache.xmlbeans.XmlString branchIdent);
    
    /**
     * Unsets the "BranchIdent" element
     */
    void unsetBranchIdent();
    
    /**
     * Gets the "BranchName" element
     */
    java.lang.String getBranchName();
    
    /**
     * Gets (as xml) the "BranchName" element
     */
    org.apache.xmlbeans.XmlString xgetBranchName();
    
    /**
     * True if has "BranchName" element
     */
    boolean isSetBranchName();
    
    /**
     * Sets the "BranchName" element
     */
    void setBranchName(java.lang.String branchName);
    
    /**
     * Sets (as xml) the "BranchName" element
     */
    void xsetBranchName(org.apache.xmlbeans.XmlString branchName);
    
    /**
     * Unsets the "BranchName" element
     */
    void unsetBranchName();
    
    /**
     * Gets the "PostAddr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PostAddrType getPostAddr();
    
    /**
     * True if has "PostAddr" element
     */
    boolean isSetPostAddr();
    
    /**
     * Sets the "PostAddr" element
     */
    void setPostAddr(com.cibeg.www.esb.financial.objects.v6_0.commontypes.PostAddrType postAddr);
    
    /**
     * Appends and returns a new empty "PostAddr" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.commontypes.PostAddrType addNewPostAddr();
    
    /**
     * Unsets the "PostAddr" element
     */
    void unsetPostAddr();
    
    /**
     * Gets the "AcctInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.remittances.FTDataAcctInfoType getAcctInfo();
    
    /**
     * True if has "AcctInfo" element
     */
    boolean isSetAcctInfo();
    
    /**
     * Sets the "AcctInfo" element
     */
    void setAcctInfo(com.cibeg.www.esb.financial.objects.v6_0.remittances.FTDataAcctInfoType acctInfo);
    
    /**
     * Appends and returns a new empty "AcctInfo" element
     */
    com.cibeg.www.esb.financial.objects.v6_0.remittances.FTDataAcctInfoType addNewAcctInfo();
    
    /**
     * Unsets the "AcctInfo" element
     */
    void unsetAcctInfo();
    
    /**
     * A factory class with static methods for creating instances
     * of this type.
     */
    
    public static final class Factory
    {
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType newInstance() {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType newInstance(org.apache.xmlbeans.XmlOptions options) {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newInstance( type, options ); }
        
        /** @param xmlAsString the string value to parse */
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.lang.String xmlAsString) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.lang.String xmlAsString, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xmlAsString, type, options ); }
        
        /** @param file the file from which to load an xml document */
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.io.File file) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.io.File file, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( file, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.net.URL u) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.net.URL u, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( u, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.io.InputStream is) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.io.InputStream is, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( is, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.io.Reader r) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(java.io.Reader r, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, java.io.IOException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( r, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(javax.xml.stream.XMLStreamReader sr) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(javax.xml.stream.XMLStreamReader sr, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( sr, type, options ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(org.w3c.dom.Node node) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, null ); }
        
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(org.w3c.dom.Node node, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( node, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType parse(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return (com.cibeg.www.esb.financial.objects.v6_0.remittances.FIDataType) org.apache.xmlbeans.XmlBeans.getContextTypeLoader().parse( xis, type, options ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, null ); }
        
        /** @deprecated {@link org.apache.xmlbeans.xml.stream.XMLInputStream} */
        public static org.apache.xmlbeans.xml.stream.XMLInputStream newValidatingXMLInputStream(org.apache.xmlbeans.xml.stream.XMLInputStream xis, org.apache.xmlbeans.XmlOptions options) throws org.apache.xmlbeans.XmlException, org.apache.xmlbeans.xml.stream.XMLStreamException {
          return org.apache.xmlbeans.XmlBeans.getContextTypeLoader().newValidatingXMLInputStream( xis, type, options ); }
        
        private Factory() { } // No instance of this class allowed
    }
}
